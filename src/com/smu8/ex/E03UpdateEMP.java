package com.smu8.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class E03UpdateEMP {
    public static void main(String[] args) {
        String empsql="UPDATE EMP SET HIREDATE=?,MGR=? WHERE EMPNO=? ";
        try(
                Connection conn= DriverManager.getConnection(Scott.URL,Scott.USER,Scott.PASSWORD);
                PreparedStatement ps=conn.prepareStatement(empsql);
                ){
            ps.setString(1,"1995-09-20");
            ps.setInt(2,7839);
            ps.setInt(3,7777);
            int update= ps.executeUpdate();
            if(update>0){
                System.out.println("수정 성공: "+ update);
            }else{
                System.out.println("존재하지 않는 회원입니다.");
            }



        } catch (SQLException e) {
            System.out.println("수정 실패");
            e.printStackTrace();
        }
    }
}
