package com.voting.dao;

import com.voting.model.Choice;
import com.voting.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object для работы с результатами голосования (выборы пользователей).
 */
public class ChoiceDAO {

    /**
     * Получить все результаты.
     */
	public List<Choice> getByUserId(Long userId) {
	    List<Choice> choices = new ArrayList<>();
	    String sql = "SELECT * FROM choice WHERE user_id = ? ORDER BY id";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setLong(1, userId);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                choices.add(mapRow(rs));
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return choices;
	}

    /**
     * Получить результат по ID.
     */
    public Choice getById(Long id) {
        String sql = "SELECT * FROM choice WHERE id = ?";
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
     * Получить результаты для конкретного вопроса.
     */
    public List<Choice> getByQuestionId(Long questionId) {
        List<Choice> choices = new ArrayList<>();
        String sql = "SELECT * FROM choice WHERE question_id = ? ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, questionId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    choices.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return choices;
    }

    /**
     * Получить результаты, сделанные конкретным пользователем.
     */


    /**
     * Получить выбор пользователя по паре (вопрос, пользователь).
     * Возвращает null, если такого выбора нет.
     */
    public Choice findByQuestionAndUser(Long questionId, Long userId) {
        String sql = "SELECT * FROM choice WHERE question_id = ? AND user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, questionId);
            ps.setLong(2, userId);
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
     * Проверить, голосовал ли пользователь на вопрос.
     */
    public boolean hasVoted(Long questionId, Long userId) {
        return findByQuestionAndUser(questionId, userId) != null;
    }

    /**
     * Сохранить новый выбор.
     */
    public void save(Choice choice) {
        String sql = "INSERT INTO choice (question_id, user_id, choice_user) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, choice.getQuestionId());
            ps.setLong(2, choice.getUserId());
            ps.setString(3, choice.getChoiceUser());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    choice.setId(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Обновить существующий выбор.
     */
    public void update(Choice choice) {
        String sql = "UPDATE choice SET choice_user = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, choice.getChoiceUser());
            ps.setLong(2, choice.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Удалить выбор по ID.
     */
    public void delete(Long id) {
        String sql = "DELETE FROM choice WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Удалить все выборы пользователя (при удалении пользователя).
     */
    public void deleteByUserId(Long userId) {
        String sql = "DELETE FROM choice WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Удалить все выборы на вопрос (при удалении вопроса).
     */
    public void deleteByQuestionId(Long questionId) {
        String sql = "DELETE FROM choice WHERE question_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, questionId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Преобразование строки ResultSet в объект Choice.
     */
    private Choice mapRow(ResultSet rs) throws SQLException {
        Choice choice = new Choice();
        choice.setId(rs.getLong("id"));
        choice.setQuestionId(rs.getLong("question_id"));
        choice.setUserId(rs.getLong("user_id"));
        choice.setChoiceUser(rs.getString("choice_user"));
        return choice;
    }
}