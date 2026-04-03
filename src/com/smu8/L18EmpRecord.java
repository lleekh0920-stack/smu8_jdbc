package com.smu8;

import java.time.LocalDate;
// 생성자초기화 + toString + equals + get함수
public record L18EmpRecord(
        int empno,
        String ename,
        String job,
        Integer mgr,
        LocalDate hiredate,
        Double sal,
        Double comm,
        Integer deptno
) {
}
