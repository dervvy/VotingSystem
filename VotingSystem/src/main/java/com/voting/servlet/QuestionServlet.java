package com.voting.servlet;

import com.voting.dao.QuestionDAO;
import com.voting.dao.VoteDAO;
import com.voting.model.Question;
import com.voting.model.Vote;
import com.voting.security.SecurityContext;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Сервлет для управления вопросами голосования.
 * Доступен только для администраторов.
 */
@WebServlet("/admin/questions/*")
public class QuestionServlet extends HttpServlet {
    private QuestionDAO questionDAO = new QuestionDAO();
    private VoteDAO voteDAO = new VoteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Проверка прав доступа
        if (!SecurityContext.hasRole("ADMIN")) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещён");
            return;
        }

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            // Список всех вопросов
            List<Question> questions = questionDAO.getAll();
            req.setAttribute("questions", questions);
            req.getRequestDispatcher("/WEB-INF/views/question/list.jsp").forward(req, resp);
        } else if (pathInfo.equals("/new")) {
            // Форма создания нового вопроса
            List<Vote> votes = voteDAO.getAll();
            req.setAttribute("votes", votes);
            req.getRequestDispatcher("/WEB-INF/views/question/edit.jsp").forward(req, resp);
        } else if (pathInfo.equals("/edit")) {
            // Форма редактирования
            Long id = Long.parseLong(req.getParameter("id"));
            Question question = questionDAO.getById(id);
            if (question == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            List<Vote> votes = voteDAO.getAll();
            req.setAttribute("question", question);
            req.setAttribute("votes", votes);
            req.getRequestDispatcher("/WEB-INF/views/question/edit.jsp").forward(req, resp);
        } else if (pathInfo.matches("/\\d+")) {
            // Просмотр вопроса
            Long id = Long.parseLong(pathInfo.substring(1));
            Question question = questionDAO.getById(id);
            if (question == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("question", question);
            req.getRequestDispatcher("/WEB-INF/views/question/view.jsp").forward(req, resp);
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
                saveQuestion(req, resp);
                break;
            case "/delete":
                deleteQuestion(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void saveQuestion(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        Long voteId = Long.parseLong(req.getParameter("voteId"));
        String content = req.getParameter("content");
        String dateVoteStr = req.getParameter("dateVote");

        Question question = new Question();
        question.setVoteId(voteId);
        question.setContent(content);
        question.setDateVote(LocalDate.parse(dateVoteStr, DateTimeFormatter.ISO_LOCAL_DATE));

        if (idParam == null || idParam.isEmpty()) {
            questionDAO.save(question);
        } else {
            question.setId(Long.parseLong(idParam));
            questionDAO.update(question);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/questions");
    }

    private void deleteQuestion(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        questionDAO.delete(id);
        resp.sendRedirect(req.getContextPath() + "/admin/questions");
    }
}