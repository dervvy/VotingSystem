package com.voting.servlet;

import com.voting.dao.VoteDAO;
import com.voting.dao.QuestionDAO;
import com.voting.model.Vote;
import com.voting.model.Question;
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

@WebServlet("/admin/votes/*")
public class VoteServlet extends HttpServlet {
    private VoteDAO voteDAO = new VoteDAO();
    private QuestionDAO questionDAO = new QuestionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!SecurityContext.hasRole("ADMIN")) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            List<Vote> votes = voteDAO.getAll();
            req.setAttribute("votes", votes);
            req.getRequestDispatcher("/WEB-INF/views/vote/list.jsp").forward(req, resp);
        } else if (pathInfo.equals("/new")) {
            req.getRequestDispatcher("/WEB-INF/views/vote/edit.jsp").forward(req, resp);
        } else if (pathInfo.matches("/\\d+")) {
            Long id = Long.parseLong(pathInfo.substring(1));
            Vote vote = voteDAO.getById(id);
            if (vote == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            List<Question> questions = questionDAO.getByVoteId(id);
            req.setAttribute("vote", vote);
            req.setAttribute("questions", questions);
            req.getRequestDispatcher("/WEB-INF/views/vote/view.jsp").forward(req, resp);
        } else if (pathInfo.equals("/edit")) {
            Long id = Long.parseLong(req.getParameter("id"));
            Vote vote = voteDAO.getById(id);
            if (vote == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("vote", vote);
            req.getRequestDispatcher("/WEB-INF/views/vote/edit.jsp").forward(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!SecurityContext.hasRole("ADMIN")) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String action = req.getPathInfo();
        if (action == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        if (action.equals("/save")) {
            String idParam = req.getParameter("id");
            String title = req.getParameter("title");
            String dateStartStr = req.getParameter("dateStart");
            String dateFinishStr = req.getParameter("dateFinish");
            String status = req.getParameter("status");

            Vote vote = new Vote();
            vote.setTitle(title);
            vote.setDateStart(LocalDate.parse(dateStartStr, DateTimeFormatter.ISO_LOCAL_DATE));
            vote.setDateFinish(LocalDate.parse(dateFinishStr, DateTimeFormatter.ISO_LOCAL_DATE));
            vote.setStatus(status);

            if (idParam == null || idParam.isEmpty()) {
                voteDAO.save(vote);
            } else {
                vote.setId(Long.parseLong(idParam));
                voteDAO.update(vote);
            }
            resp.sendRedirect(req.getContextPath() + "/admin/votes");
        } else if (action.equals("/delete")) {
            Long id = Long.parseLong(req.getParameter("id"));
            voteDAO.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/votes");
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}