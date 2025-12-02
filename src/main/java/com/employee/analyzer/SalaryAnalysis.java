package com.employee.analyzer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class SalaryAnalysis {
	
	private SalaryAnalysis() {
		
	}
	
	public static class SalaryIssue {
        public final Employee manager;
        public final double amount;
        public final boolean underpaid;

        public SalaryIssue(Employee m, double amount, boolean underpaid) {
            this.manager = m;
            this.amount = amount;
            this.underpaid = underpaid;
        }
    }

    public static List<SalaryIssue> analyzeSalaries(Map<Integer, Employee> employees) {
        List<SalaryIssue> issues = new ArrayList<>();

        for (Employee e : employees.values()) {
            List<Employee> subs = e.getDirectReports();
            if (subs.isEmpty()) continue;

            double avg = subs.stream().mapToDouble(Employee::getSalary).average().orElse(0);
            double minAllowed = avg * 1.2;
            double maxAllowed = avg * 1.5;

            if (e.getSalary() < minAllowed) {
                issues.add(new SalaryIssue(e, minAllowed - e.getSalary(), true));
            } else if (e.getSalary() > maxAllowed) {
                issues.add(new SalaryIssue(e, e.getSalary() - maxAllowed, false));
            }
        }

        return issues;
    }

    public static Map<Employee, Integer> analyzeReportingLines(Map<Integer, Employee> employees) {
        Map<Employee, Integer> tooLong = new HashMap<>();

        for (Employee e : employees.values()) {
            int depth = 0;
            Employee current = e;

            while (current.getManagerId() != null) {
                current = employees.get(current.getManagerId());
                depth++;
            }

            if (depth > 4) tooLong.put(e, depth - 4);
        }

        return tooLong;
    }

}
