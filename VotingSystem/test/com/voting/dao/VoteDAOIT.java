package com.voting.dao;

import com.voting.model.Vote;
import com.voting.util.DBConnection;
import com.voting.util.TestDatabaseInitializer;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VoteDAOIT {

    private VoteDAO voteDAO;

    @BeforeAll
    static void initDatabase() {
        DBConnection.setUseTestDb(true);
        TestDatabaseInitializer.init();
    }

    @BeforeEach
    void setUp() throws Exception {
        voteDAO = new VoteDAO();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("DELETE FROM vote");
        }
    }

    @Test
    void testSaveAndGetById() {
        Vote vote = new Vote();
        vote.setTitle("Integration Test");
        vote.setDateStart(LocalDate.now());
        vote.setDateFinish(LocalDate.now().plusDays(7));
        vote.setStatus("PLANNED");

        voteDAO.save(vote);
        assertNotNull(vote.getId());

        Vote found = voteDAO.getById(vote.getId());
        assertNotNull(found);
        assertEquals("Integration Test", found.getTitle());
    }

    @Test
    void testGetAll() {
        Vote v1 = new Vote(null, "Vote1", LocalDate.now(), LocalDate.now().plusDays(1), "PLANNED");
        Vote v2 = new Vote(null, "Vote2", LocalDate.now(), LocalDate.now().plusDays(2), "ACTIVE");
        voteDAO.save(v1);
        voteDAO.save(v2);

        List<Vote> all = voteDAO.getAll();
        assertEquals(2, all.size());
    }

    @Test
    void testUpdate() {
        Vote vote = new Vote(null, "Original", LocalDate.now(), LocalDate.now().plusDays(3), "PLANNED");
        voteDAO.save(vote);
        vote.setTitle("Updated");
        vote.setStatus("ACTIVE");
        voteDAO.update(vote);

        Vote updated = voteDAO.getById(vote.getId());
        assertEquals("Updated", updated.getTitle());
        assertEquals("ACTIVE", updated.getStatus());
    }

    @Test
    void testDelete() {
        Vote vote = new Vote(null, "To Delete", LocalDate.now(), LocalDate.now().plusDays(5), "PLANNED");
        voteDAO.save(vote);
        Long id = vote.getId();

        voteDAO.delete(id);
        assertNull(voteDAO.getById(id));
    }
}