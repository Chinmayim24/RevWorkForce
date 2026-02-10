package com.revworkforce.controller;

import java.sql.Connection;
import com.revworkforce.util.DBConnection;

public class TestDBConnection {

    public static void main(String[] args) {

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("✅ Connection test SUCCESS");
        } else {
            System.out.println("❌ Connection test FAILED");
        }
    }
}
