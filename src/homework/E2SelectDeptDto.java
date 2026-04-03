package homework;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class E2SelectDeptDto {
    public static void main(String[] args) {
    String sql= "SELECT * FROM DEPT";
    List<E1DeptDto> deptList=new ArrayList<>();
    try(Connection conn= DriverManager.getConnection(Scott.url,Scott.user,Scott.pw);
        Statement st=conn.createStatement();
        ResultSet rs=st.executeQuery(sql);) {
       while(rs.next()){
           E1DeptDto dto= new E1DeptDto();
           dto.setDeptno(rs.getInt("deptno"));
           dto.setDname(rs.getString("dname"));
           dto.setLoc(rs.getString("loc"));
            deptList.add(dto);
       }
        System.out.println(deptList);


    } catch (SQLException e) {
        e.printStackTrace();
    }

    }
}
