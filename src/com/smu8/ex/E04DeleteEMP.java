package com.smu8.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class E04DeleteEMP {
    public static void main(String[] args) {
        String Paysql="DELETE FROM PAY_HISTORY WHERE empno=?";
        String empsql="Delete from emp where empno=?";

        int empno=7876;
        try(Connection conn= DriverManager.getConnection(Scott.URL,Scott.USER,Scott.PASSWORD);
            PreparedStatement payps=conn.prepareStatement(Paysql);
            PreparedStatement empps=conn.prepareStatement(empsql);
        ) {
            conn.setAutoCommit(false);
            conn.commit();
           payps.setInt(1,empno);
           empps.setInt(1,empno);

           int insert=payps.executeUpdate();
            System.out.println("급여기록 삭제 :" + insert);

            empps.setInt(1,empno);
            insert=empps.executeUpdate();
            if(insert==0){
                System.out.println("존재하지 않는 사번입니다.");
            }else {
                System.out.println("삭제 성공");
            }
            conn.rollback();
        } catch (SQLException e) {
            System.out.println("삭제 실패");
            e.printStackTrace();
        }
    }
}
