package com.voting.servlet;

import com.voting.dao.*;
import com.voting.model.*;
import com.voting.security.SecurityContext;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/user/choices/*")
public class ChoiceServlet extends HttpServlet {
    private QuestionDAO questionDAO = new QuestionDAO();
    private VoteDAO voteDAO = new VoteDAO();
    private ChoiceDAO choiceDAO = new ChoiceDAO();
    private VotingUserDAO votingUserDAO = new VotingUserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!SecurityContext.hasRole("USER")) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещён");
            return;
        }

        // Получаем текущего голосующего
        AppUser currentAppUser = SecurityContext.getCurrentUser();
        VotingUser currentVoter = votingUserDAO.getAll().stream()
                .filter(u -> u.getEmail().equals(currentAppUser.getUsername()))
                .findFirst()
                .orElse(null);
        if (currentVoter == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Ваш профиль голосующего не найден");
            return;
        }

        String pathInfo = req.getPathInfo();
        String voteIdParam = req.getParameter("voteId");

        // --- Случай 1: список активных голосований ---
        if (pathInfo == null && voteIdParam == null) {
            List<Vote> activeVotes = voteDAO.getAll().stream()
                    .filter(v -> "ACTIVE".equals(v.getStatus()) && !v.getDateFinish().isBefore(LocalDate.now()))
                    .toList();
            req.setAttribute("activeVotes", activeVotes);
            req.getRequestDispatcher("/WEB-INF/views/choice/votes.jsp").forward(req, resp);
            return;
        }

        // --- Случай 2: вопросы конкретного голосования ---
        if (voteIdParam != null) {
            Long voteId = Long.parseLong(voteIdParam);
            Vote vote = voteDAO.getById(voteId);
            if (vote == null || !"ACTIVE".equals(vote.getStatus()) || vote.getDateFinish().isBefore(LocalDate.now())) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Голосование недоступно");
                return;
            }
            List<Question> questions = questionDAO.getByVoteId(voteId);
            Map<Long, Boolean> votedMap = new HashMap<>();
            for (Question q : questions) {
                votedMap.put(q.getId(), choiceDAO.hasVoted(q.getId(), currentVoter.getId()));
            }
            req.setAttribute("vote", vote);
            req.setAttribute("questions", questions);
            req.setAttribute("votedMap", votedMap);
            req.getRequestDispatcher("/WEB-INF/views/choice/questions.jsp").forward(req, resp);
            return;
        }

        // --- Случай 3: форма голосования за конкретный вопрос ---
        if (pathInfo != null && pathInfo.equals("/vote")) {
            Long questionId = Long.parseLong(req.getParameter("questionId"));
            Question question = questionDAO.getById(questionId);
            if (question == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            Vote vote = voteDAO.getById(question.getVoteId());
            if (vote == null || !"ACTIVE".equals(vote.getStatus()) || vote.getDateFinish().isBefore(LocalDate.now())) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Голосование по этому вопросу недоступно");
                return;
            }

            if (choiceDAO.hasVoted(questionId, currentVoter.getId())) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Вы уже голосовали по этому вопросу");
                return;
            }

            req.setAttribute("question", question);
            req.getRequestDispatcher("/WEB-INF/views/choice/vote.jsp").forward(req, resp);
            return;
        }

        resp.sendError(HttpServletResponse.SC_NOT_FOUND);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!SecurityContext.hasRole("USER")) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещён");
            return;
        }

        String action = req.getPathInfo();
        if (action == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        if (action.equals("/save")) {
            saveChoice(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void saveChoice(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        AppUser currentAppUser = SecurityContext.getCurrentUser();
        VotingUser currentVoter = votingUserDAO.getAll().stream()
                .filter(u -> u.getEmail().equals(currentAppUser.getUsername()))
                .findFirst()
                .orElse(null);
        if (currentVoter == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Ваш профиль голосующего не найден");
            return;
        }

        Long questionId = Long.parseLong(req.getParameter("questionId"));
        String choiceText = req.getParameter("choiceUser");

        Question question = questionDAO.getById(questionId);
        if (question == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Вопрос не найден");
            return;
        }

        Vote vote = voteDAO.getById(question.getVoteId());
        if (vote == null || !"ACTIVE".equals(vote.getStatus()) || vote.getDateFinish().isBefore(LocalDate.now())) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Голосование по этому вопросу недоступно");
            return;
        }

        if (choiceDAO.hasVoted(questionId, currentVoter.getId())) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Вы уже голосовали по этому вопросу");
            return;
        }

        Choice choice = new Choice();
        choice.setQuestionId(questionId);
        choice.setUserId(currentVoter.getId());
        choice.setChoiceUser(choiceText);
        choiceDAO.save(choice);

        if ("NOT_VOTED".equals(currentVoter.getStatus())) {
            currentVoter.setStatus("VOTED");
            votingUserDAO.update(currentVoter);
        }

        resp.sendRedirect(req.getContextPath() + "/user/choices");
    }
}