package com.smu8.ex;

import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class E06SelectEmpListDto {
    // 사원 전체 조회 결과를 List<L05Empdto>로 파싱하세요.
    public static void main(String[] args) {

    String sql="SELECT * FROM EMP";
    List<E05EmpDto> empList= new ArrayList<>();
    try(Connection conn=DriverManager.getConnection(Scott.URL,Scott.USER,Scott.PASSWORD);
        Statement stmt=conn.createStatement();
        ResultSet rs=stmt.executeQuery(sql);
    ) {
        while(rs.next()){
            E05EmpDto emp=new E05EmpDto();
            emp.setEmpno(rs.getInt("empno"));
            emp.setEname(rs.getString("ename"));
            emp.setJob(rs.getString("job"));

            int mgrValue=rs.getInt("mgr");
            if(rs.wasNull()){
                emp.setMgr(null);
            } else{
             emp.setMgr(mgrValue);
            }


            emp.setHiredate(rs.getDate("hiredate"));
            emp.setSal(rs.getDouble("sal"));

            double commValue=rs.getDouble("comm");
            if(rs.wasNull()){
                emp.setComm(null);
            }else{
            emp.setComm(commValue);
            }

            emp.setDeptno(rs.getInt("deptno"));
            empList.add(emp);
        }
        System.out.println(empList);

    } catch (SQLException e) {
        e.printStackTrace();
    }

    }
}
