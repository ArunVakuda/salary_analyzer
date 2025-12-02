package com.employee.analyzer;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.Test;



class AnalyzerApplicationTests {

	@Test
    public void testSalaryAnalysis() {
        Employee manager = new Employee(1, "A", "M", 75, null);
        Employee emp1 = new Employee(2, "B", "S", 50, 1);
        Employee emp2 = new Employee(3, "C", "S", 50, 1);

        manager.addDirectReports(emp1);
        manager.addDirectReports(emp2);

        Map<Integer, Employee> map = Map.of(
            1, manager,
            2, emp1,
            3, emp2
        );

        var issues = SalaryAnalysis.analyzeSalaries(map);
        assertTrue(issues.isEmpty());
    }

    @Test
    public void testReportingLine() {
        Employee ceo = new Employee(1, "CEO", "X", 200, null);
        Employee a = new Employee(2, "A", "X", 100, 1);
        Employee b = new Employee(3, "B", "X", 100, 2);
        Employee c = new Employee(4, "C", "X", 100, 3);
        Employee d = new Employee(5, "D", "X", 100, 4);
        Employee e = new Employee(6, "E", "X", 100, 5);

        Map<Integer, Employee> map = Map.of(
            1, ceo,
            2, a,
            3, b,
            4, c,
            5, d,
            6, e
        );

        var issues = SalaryAnalysis.analyzeReportingLines(map);

        assertEquals(1, issues.get(e).intValue());
    }
}
