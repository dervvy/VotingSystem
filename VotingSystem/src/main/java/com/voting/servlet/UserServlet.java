package com.voting.servlet;

import com.voting.dao.AppUserDAO;
import com.voting.dao.ChoiceDAO;
import com.voting.dao.QuestionDAO;
import com.voting.dao.VotingUserDAO;
import com.voting.model.AppUser;
import com.voting.model.Choice;
import com.voting.model.Question;
import com.voting.model.VotingUser;
import com.voting.security.SecurityContext;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/users/*")
public class UserServlet extends HttpServlet {
    private VotingUserDAO votingUserDAO = new VotingUserDAO();
    private AppUserDAO appUserDAO = new AppUserDAO();
    private ChoiceDAO choiceDAO = new ChoiceDAO();
    private QuestionDAO questionDAO = new QuestionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!SecurityContext.hasRole("ADMIN")) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещён");
            return;
        }

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            List<VotingUser> users = votingUserDAO.getAll();
            req.setAttribute("users", users);
            req.getRequestDispatcher("/WEB-INF/views/user/list.jsp").forward(req, resp);
        } else if (pathInfo.equals("/new")) {
            req.setAttribute("votingUser", new VotingUser());
            req.getRequestDispatcher("/WEB-INF/views/user/edit.jsp").forward(req, resp);
        } else if (pathInfo.equals("/edit")) {
            Long id = Long.parseLong(req.getParameter("id"));
            VotingUser user = votingUserDAO.getById(id);
            if (user == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("votingUser", user);
            req.getRequestDispatcher("/WEB-INF/views/user/edit.jsp").forward(req, resp);
        } else if (pathInfo.equals("/results")) {
            // Обработка запроса на просмотр результатов
            Long userId = Long.parseLong(req.getParameter("userId"));
            VotingUser user = votingUserDAO.getById(userId);
            if (user == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            List<Choice> choices = choiceDAO.getByUserId(userId);
            // Для каждого выбора получим текст вопроса
            Map<Long, String> questionContents = new HashMap<>();
            for (Choice choice : choices) {
                Question question = questionDAO.getById(choice.getQuestionId());
                if (question != null) {
                    questionContents.put(choice.getQuestionId(), question.getContent());
                }
            }
            req.setAttribute("votingUser", user);
            req.setAttribute("choices", choices);
            req.setAttribute("questionContents", questionContents);
            req.getRequestDispatcher("/WEB-INF/views/user/results.jsp").forward(req, resp);
        } else if (pathInfo.matches("/\\d+")) {
            Long id = Long.parseLong(pathInfo.substring(1));
            VotingUser user = votingUserDAO.getById(id);
            if (user == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("votingUser", user);
            req.getRequestDispatcher("/WEB-INF/views/user/view.jsp").forward(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!SecurityContext.hasRole("ADMIN")) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещён");
            return;
        }

        String action = req.getPathInfo();
        if (action == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        switch (action) {
            case "/save":
                saveUser(req, resp);
                break;
            case "/delete":
                deleteUser(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void saveUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        String lastName = req.getParameter("lastName");
        String firstName = req.getParameter("firstName");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String status = req.getParameter("status");
        String password = req.getParameter("password");

        // Валидация email на уникальность
        if (idParam == null || idParam.isEmpty()) {
            if (votingUserDAO.existsByEmail(email)) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Пользователь с таким email уже существует");
                return;
            }
            if (appUserDAO.existsByUsername(email)) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Логин уже используется");
                return;
            }
        }

        VotingUser votingUser = new VotingUser();
        votingUser.setLastName(lastName);
        votingUser.setFirstName(firstName);
        votingUser.setEmail(email);
        votingUser.setPhone(phone);
        votingUser.setStatus(status);

        if (idParam == null || idParam.isEmpty()) {
            // Новый пользователь
            votingUserDAO.save(votingUser);

            // Создаём запись в app_user с тем же email (логин) и паролем
            AppUser appUser = new AppUser();
            appUser.setUsername(email);
            appUser.setPassword(password);
            appUser.setRole("USER");
            appUserDAO.save(appUser);
        } else {
            // Обновление существующего
            votingUser.setId(Long.parseLong(idParam));
            votingUserDAO.update(votingUser);

            // Если передан новый пароль, обновляем app_user
            if (password != null && !password.trim().isEmpty()) {
                AppUser existingAppUser = appUserDAO.findByUsername(email);
                if (existingAppUser != null) {
                    existingAppUser.setPassword(password);
                    appUserDAO.update(existingAppUser);
                } else {
                    // На случай, если записи нет (восстановление)
                    AppUser newAppUser = new AppUser();
                    newAppUser.setUsername(email);
                    newAppUser.setPassword(password);
                    newAppUser.setRole("USER");
                    appUserDAO.save(newAppUser);
                }
            }
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }

    private void deleteUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        VotingUser votingUser = votingUserDAO.getById(id);
        if (votingUser != null) {
            // Удаляем запись из app_user, если она существует
            AppUser appUser = appUserDAO.findByUsername(votingUser.getEmail());
            if (appUser != null) {
                appUserDAO.delete(appUser.getId());
            }
            votingUserDAO.delete(id);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }
}