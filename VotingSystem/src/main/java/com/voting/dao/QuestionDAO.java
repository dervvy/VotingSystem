package com.voting.dao;

import com.voting.model.Question;
import com.voting.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object для работы с вопросами голосования.
 */
public class QuestionDAO {

    /**
     * Получить список всех вопросов.
     */
    public List<Question> getAll() {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM question ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                questions.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    /**
     * Получить вопросы по ID голосования.
     */
    public List<Question> getByVoteId(Long voteId) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM question WHERE vote_id = ? ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, voteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    questions.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    /**
     * Получить вопрос по ID.
     */
    public Question getById(Long id) {
        String sql = "SELECT * FROM question WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Сохранить новый вопрос.
     */
    public void save(Question question) {
        String sql = "INSERT INTO question (vote_id, content, date_vote) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, question.getVoteId());
            ps.setString(2, question.getContent());
            ps.setDate(3, Date.valueOf(question.getDateVote()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    question.setId(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Обновить существующий вопрос.
     */
    public void update(Question question) {
        String sql = "UPDATE question SET vote_id = ?, content = ?, date_vote = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, question.getVoteId());
            ps.setString(2, question.getContent());
            ps.setDate(3, Date.valueOf(question.getDateVote()));
            ps.setLong(4, question.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Удалить вопрос по ID.
     */
    public void delete(Long id) {
        String sql = "DELETE FROM question WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Преобразование строки ResultSet в объект Question.
     */
    private Question mapRow(ResultSet rs) throws SQLException {
        Question q = new Question();
        q.setId(rs.getLong("id"));
        q.setVoteId(rs.getLong("vote_id"));
        q.setContent(rs.getString("content"));
        q.setDateVote(rs.getDate("date_vote").toLocalDate());
        return q;
    }
}