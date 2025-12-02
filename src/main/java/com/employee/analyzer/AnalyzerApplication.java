package com.employee.analyzer;

import java.io.IOException;
import java.util.Map;


public class AnalyzerApplication {

	public static void main(String[] args) {
//		if (args.length != 1) {
//            System.out.println("Usage: java -jar analyzer.jar <employees.csv>");
//            return;
//        }
		String localPath = "C:\\Users\\Lenovo\\Downloads\\empcsv1.csv";
		String path = (args.length > 0 && args[0] != null && !args[0].isEmpty()) ? args[0] : localPath;
		
		try {
			Map<Integer, Employee> employees = CsvReader.readEmployees(path,",");
			System.out.println("=== Salary Issues ===");
			
	        for (SalaryAnalysis.SalaryIssue s : SalaryAnalysis.analyzeSalaries(employees)) {
	            System.out.printf(
	                "%s is %s by %.2f%n",
	                s.manager.getName(),
	                s.underpaid ? "UNDERPAID" : "OVERPAID",
	                s.amount
	            );
	        }

	        System.out.println("\n=== Reporting Line Issues ===");
	        for (var entry : SalaryAnalysis.analyzeReportingLines(employees).entrySet()) {
	            Employee e = entry.getKey();
	            int excess = entry.getValue();
	            System.out.printf(
	                    "%s has reporting line too long by %d%n",
	                    e.getName(), excess
	            );
	        }
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

}
