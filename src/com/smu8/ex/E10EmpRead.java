package com.smu8.ex;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class E10EmpRead {
    //DBManager 로 커넥션 호출
    //테이블을 record 로 파싱
    //select * from emp
    public static void main(String[] args) {
        //1. 구문준비
        String sql="SELECT * FROM EMP";
        //2. 결과를 담을 리스트 준비
        List<E09EmpRecord> empList= new ArrayList<>();
        //3. try-with-resource 로 자원 관리 (DBManager 활용)
        E08DBManager dbManager=E08DBManager.getInstance();

        try(Connection conn=dbManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
        ) {
            //4. ResultSet을 한 줄씩 읽으며 Record로 변환
            while(rs.next()){
                        E09EmpRecord emp=new E09EmpRecord(
                        rs.getInt("empno"),
                        rs.getString("ename"),
                        rs.getString("job"),
                        rs.getObject("mgr", Integer.class),
                        rs.getObject("hiredate", LocalDate.class),
                        rs.getObject("sal", Double.class),
                        rs.getObject("comm", Double.class),
                        rs.getInt("deptno")
                );
                        //5. 리스트에 추가
                        empList.add(emp);

            }
            //6. 결과출력
            empList.forEach(System.out::println);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
