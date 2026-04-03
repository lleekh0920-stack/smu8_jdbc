package com.smu8.ex;

import java.time.LocalDate;

public record E09EmpRecord(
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
