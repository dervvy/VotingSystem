package com.service;

import com.voting.dao.VoteDAO;
import com.voting.model.Vote;
import com.voting.security.SecurityContext;
import java.util.List;

public class Service {
    private VoteDAO voteDAO = new VoteDAO();

    public List<Vote> getAll() {
        return voteDAO.getAll();
    }

    public void create(Vote vote) {
        if (!SecurityContext.hasRole("ADMIN")) {
            throw new SecurityException("Only ADMIN can create votes");
        }
        voteDAO.save(vote);
    }

    public void update(Vote vote) {
        if (!SecurityContext.hasRole("ADMIN")) {
            throw new SecurityException("Only ADMIN can update votes");
        }
        voteDAO.update(vote);
    }

    public void delete(Long id) {
        if (!SecurityContext.hasRole("ADMIN")) {
            throw new SecurityException("Only ADMIN can delete votes");
        }
        voteDAO.delete(id);
    }
}