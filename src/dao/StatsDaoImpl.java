package dao;

import config.DbConfig;
import entities.Stat;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StatsDaoImpl implements StatsDao {
    private DbConfig db = new DbConfig();
    private ResultSet rs;

    private Stat mapRow(ResultSet rs) throws SQLException {
        Stat s = new Stat();
        s.setLabel(rs.getString("label"));
        s.setTotal(rs.getInt("total"));
        return s;
    }

    @Override
    public List<Stat> topBorrowedBooks(int limit) {
        List<Stat> stats = new ArrayList<>();
        String sql = "SELECT b.title AS label, COUNT(l.id) AS total " +
                "FROM book b " +
                "INNER JOIN loan l ON l.book_id = b.id " +
                "GROUP BY b.id, b.title " +
                "ORDER BY total DESC, b.title " +
                "LIMIT ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, limit);
            rs = db.executeSelect();
            while (rs.next()) {
                stats.add(mapRow(rs));
            }
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }

    @Override
    public List<Stat> loansByCategory() {
        List<Stat> stats = new ArrayList<>();
        String sql = "SELECT c.label AS label, COUNT(l.id) AS total " +
                "FROM category c " +
                "LEFT JOIN book b ON b.category_id = c.id " +
                "LEFT JOIN loan l ON l.book_id = b.id " +
                "GROUP BY c.id, c.label " +
                "ORDER BY total DESC, c.label";
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()) {
                stats.add(mapRow(rs));
            }
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }

    @Override
    public List<Stat> topStudents(int limit) {
        List<Stat> stats = new ArrayList<>();
        String sql = "SELECT CONCAT(s.first_name, ' ', s.last_name) AS label, COUNT(l.id) AS total " +
                "FROM student s " +
                "INNER JOIN loan l ON l.student_id = s.id " +
                "GROUP BY s.id, s.first_name, s.last_name " +
                "ORDER BY total DESC, s.last_name " +
                "LIMIT ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, limit);
            rs = db.executeSelect();
            while (rs.next()) {
                stats.add(mapRow(rs));
            }
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }

    @Override
    public double occupancyRate() {
        double rate = 0;
        String sql = "SELECT COALESCE(ROUND(100.0 * SUM(total_copies - available_copies) " +
                "/ NULLIF(SUM(total_copies), 0), 2), 0) AS rate " +
                "FROM book";
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            if (rs.next()) {
                rate = rs.getDouble("rate");
            }
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rate;
    }
}
