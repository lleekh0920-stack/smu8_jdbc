package com.smu8.ex;

import java.math.BigDecimal;
import java.sql.*;

public class E01SelectEMP {
    public static void main(String[] args) {
        String empsql="SELECT * FROM EMP ";
        try(Connection conn= DriverManager.getConnection(Scott.URL,Scott.USER,Scott.PASSWORD);
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(empsql);
        ){
            while(rs.next()){
               int empno= rs.getInt("empno");
                String ename=rs.getString("ename");
                String job=rs.getString("job");
                Object mgr=rs.getObject("mgr");
                String hiredate=rs.getString("hiredate");
                Object sal=rs.getObject("sal");
                Object comm=rs.getObject("comm");
                int deptno=rs.getInt("deptno");
                System.out.println(empno+"|"+ename+"|"+job+"|"+mgr+"|"+hiredate+"|"+sal+"|"+comm+"|"+deptno);


            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
