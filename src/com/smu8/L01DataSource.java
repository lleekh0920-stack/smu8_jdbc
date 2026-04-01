package com.smu8;
//jdbc 표준 라이브러리
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class L01DataSource {
    public static void main(String[] args) {
        // 자바로 데이터베이스에 접속 (접속객체, 데이터소스)
        //System.out.printf("안녕 자바");
        String url="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
        String username="scott";
        String password="tiger";
        try {
//            Class.forName("oracle.jdbc.OracleDriver"); // DriverManager 접속때 찾아서 사용할 드라이버를 지정
            Connection conn=DriverManager.getConnection(url,username,password);
            //DriverManger 드라이버 객체를 나중에 찾아서 사용하는 것 => 동적로딩(자기가 알아서 찾는다)
            System.out.println(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
