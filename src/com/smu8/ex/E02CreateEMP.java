package com.smu8.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class E02CreateEMP {
    public static void main(String[] args) {
        String sql="INSERT INTO EMP (EMPNO,ENAME,JOB,SAL) VALUES (?,?,?,?)";

        try(Connection conn= DriverManager.getConnection(Scott.URL,Scott.USER,Scott.PASSWORD);
            PreparedStatement ps=conn.prepareStatement(sql);

        ) {
            ps.setInt(1,7777);
            ps.setString(2,"kanghyuck");
            ps.setString(3,"Engineer");
            ps.setInt(4,6500);
            int update=ps.executeUpdate();
            System.out.println("입력 완료 : "+update);
        } catch (SQLException e) {
            System.out.println("입력 실패");
            e.printStackTrace();
        }
    }
}
