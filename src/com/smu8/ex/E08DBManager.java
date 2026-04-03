package com.smu8.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class E08DBManager {
    // 싱글톤으로 구현한 db 매니저
   //1. 커넥션 정보 설정
    private static String url="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
   private static String user="scott";
   private static String pw="tiger";

   //2.외부에서 생성자를 호출하지 못하도록 private 설정
   private E08DBManager(){}
   //3. 내부에서 생성한 객체
   private static final E08DBManager INSTANCE=new E08DBManager();

    //4. 객체를 반환하는 함수
   public static E08DBManager getInstance(){
       return  INSTANCE;
   }

    //5. 인스턴스가 호출할 커넥션을 반환하는 함수
    public  Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url,user,pw);
    }



}

