package com.employee.analyzer;

import java.io.*;
import java.util.*;

public class CsvReader {
	
	private CsvReader() {
		
	}
	
    public static Map<Integer, Employee> readEmployees(String file, String delimiter) throws IOException {
        Map<Integer, Employee> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        	// Read the header
            String headerLine = br.readLine();
            String[] headers = headerLine.split(delimiter);

            // Map column name to index
            Map<String, Integer> indexMap = new HashMap<>();
            for (int i = 0; i < headers.length; i++) {
                indexMap.put(headers[i].trim().toLowerCase(), i);
            }
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(delimiter);
                
                String idString = parts[indexMap.get("id")].trim();
                int id = Integer.parseInt(idString);
                String first = parts[indexMap.get("firstname")].trim();
                String last = parts[indexMap.get("lastname")];
                String salaryStr = parts[indexMap.get("salary")].trim();
                double salary = Double.parseDouble(salaryStr);
                String manageridStr = parts[indexMap.get("managerid")].trim();
                Integer manager =
                        parts.length > 4 && !manageridStr.isBlank()
                                ? Integer.parseInt(manageridStr)
                                : null;

                map.put(id, new Employee(id, first, last, salary, manager));
            }
        }

        for (Employee e : map.values()) {
            if (e.getManagerId() != null) {
                Employee mgr = map.get(e.getManagerId());
                mgr.getDirectReports().add(e);
            }
        }

        return map;
    }
}
