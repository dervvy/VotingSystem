package com.voting.service;

import com.voting.dao.VoteDAO;
import com.voting.model.Vote;
import com.voting.security.SecurityContext;
import java.util.List;

public class VoteService {
    private VoteDAO voteDAO = new VoteDAO();

    public List<Vote> getAll() {
        return voteDAO.getAll();
    }

    public Vote getById(Long id) {
        return voteDAO.getById(id);
    }

    public void create(Vote vote) {
        if (!SecurityContext.hasRole("ADMIN")) {
            throw new SecurityException("Access denied: only ADMIN can create votes");
        }
        voteDAO.save(vote);
    }

    public void update(Vote vote) {
        if (!SecurityContext.hasRole("ADMIN")) {
            throw new SecurityException("Access denied: only ADMIN can update votes");
        }
        voteDAO.update(vote);
    }

    public void delete(Long id) {
        if (!SecurityContext.hasRole("ADMIN")) {
            throw new SecurityException("Access denied: only ADMIN can delete votes");
        }
        voteDAO.delete(id);
    }
}