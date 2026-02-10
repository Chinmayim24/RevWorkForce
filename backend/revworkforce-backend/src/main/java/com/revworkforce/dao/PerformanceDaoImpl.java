package com.revworkforce.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.revworkforce.model.PerformanceReview;
import com.revworkforce.util.DBConnection;

public class PerformanceDaoImpl implements PerformanceDao {

    @Override
    public boolean submitSelfReview(PerformanceReview review) {

        String sql =
            "INSERT INTO PERFORMANCE_REVIEW " +
            "(REVIEW_ID, EMP_ID, SELF_REVIEW, REVIEW_DATE) " +
            "VALUES (PERF_SEQ.NEXTVAL, ?, ?, SYSDATE)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, review.getEmpId());
            ps.setString(2, review.getSelfReview());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<PerformanceReview> getReviewsForManager(int managerId) {

        List<PerformanceReview> list = new ArrayList<>();

        String sql =
            "SELECT pr.REVIEW_ID, pr.EMP_ID, pr.SELF_REVIEW " +
            "FROM PERFORMANCE_REVIEW pr " +
            "JOIN EMPLOYEE e ON pr.EMP_ID = e.EMP_ID " +
            "WHERE e.MANAGER_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PerformanceReview pr = new PerformanceReview();
                pr.setReviewId(rs.getInt("REVIEW_ID"));
                pr.setEmpId(rs.getInt("EMP_ID"));
                pr.setSelfReview(rs.getString("SELF_REVIEW"));
                list.add(pr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean addManagerFeedback(int reviewId, String feedback, int rating) {

        String sql =
            "UPDATE PERFORMANCE_REVIEW " +
            "SET MANAGER_FEEDBACK = ?, RATING = ? " +
            "WHERE REVIEW_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, feedback);
            ps.setInt(2, rating);
            ps.setInt(3, reviewId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
