package com.smu8.ex;

import java.sql.*;

public class E07DetailEmpDto   {
    // 사원 번호로 단건조회 후 결과를 L05EmpDto 로 파싱하세요.
    public static void main(String[] args) {
    String sql= "SELECT * FROM EMP WHERE EMPNO=?";
    E05EmpDto emp=null;

    try( Connection conn= DriverManager.getConnection(Scott.URL,Scott.USER,Scott.PASSWORD);
         PreparedStatement ps=conn.prepareStatement(sql);
        ) {
        int empno=8888;
        ps.setInt(1,empno);
        try(ResultSet rs=ps.executeQuery()){
            if(rs.next()){
                emp=new E05EmpDto();
                emp.setEmpno(rs.getInt("empno"));
                emp.setEname(rs.getString("ename"));
                emp.setJob(rs.getString("job"));

                emp.setMgr(rs.getObject("mgr",Integer.class));
                emp.setHiredate(rs.getDate("hiredate"));
                emp.setSal(rs.getDouble("sal"));

                emp.setComm(rs.getObject("comm", Double.class));
                emp.setDeptno(rs.getInt("deptno"));
            }
        }
        System.out.println(emp);
    } catch (SQLException e) {
        e.printStackTrace();
    }

    }
}
