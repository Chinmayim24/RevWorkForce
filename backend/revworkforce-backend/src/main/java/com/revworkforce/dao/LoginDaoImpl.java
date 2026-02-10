package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revworkforce.util.DBConnection;

public class LoginDaoImpl implements LoginDao {

    private static final String LOGIN_SQL =
        "SELECT ROLE FROM EMPLOYEE WHERE EMP_ID = ? AND EMP_PASSWORD = ?";

    @Override
    public String validateLogin(int empId, String password) {

        String role = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(LOGIN_SQL)) {

            ps.setInt(1, empId);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                role = rs.getString("ROLE");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return role;
    }
}
