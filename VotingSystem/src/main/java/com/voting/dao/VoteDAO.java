package com.voting.dao;

import com.voting.model.Vote;
import com.voting.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VoteDAO {

    // Получить все голосования
    public List<Vote> getAll() {
        List<Vote> votes = new ArrayList<>();
        String sql = "SELECT * FROM vote ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                votes.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return votes;
    }

    // Получить по ID
    public Vote getById(Long id) {
        String sql = "SELECT * FROM vote WHERE id = ?";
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

    // Сохранить новое голосование
    public void save(Vote vote) {
        String sql = "INSERT INTO vote (title, date_start, date_finish, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, vote.getTitle());
            ps.setDate(2, Date.valueOf(vote.getDateStart()));
            ps.setDate(3, Date.valueOf(vote.getDateFinish()));
            ps.setString(4, vote.getStatus());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    vote.setId(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Обновить голосование
    public void update(Vote vote) {
        String sql = "UPDATE vote SET title = ?, date_start = ?, date_finish = ?, status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, vote.getTitle());
            ps.setDate(2, Date.valueOf(vote.getDateStart()));
            ps.setDate(3, Date.valueOf(vote.getDateFinish()));
            ps.setString(4, vote.getStatus());
            ps.setLong(5, vote.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Удалить голосование
    public void delete(Long id) {
        String sql = "DELETE FROM vote WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Вспомогательный метод для преобразования строки результата в объект
    private Vote mapRow(ResultSet rs) throws SQLException {
        Vote vote = new Vote();
        vote.setId(rs.getLong("id"));
        vote.setTitle(rs.getString("title"));
        vote.setDateStart(rs.getDate("date_start").toLocalDate());
        vote.setDateFinish(rs.getDate("date_finish").toLocalDate());
        vote.setStatus(rs.getString("status"));
        return vote;
    }
}