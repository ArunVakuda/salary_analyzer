# Salary Analyzer

A simple Java SE console application that analyzes a company's
organizational structure based on employee data stored in a CSV file. It
performs two types of checks:

1.  **Manager salary validation**\
    Ensures each manager earns:
    -   **At least 20% more** than the *average salary of their direct
        subordinates*\
    -   **No more than 50% more** than that same average
2.  **Reporting-line depth validation**\
    Ensures no employee has **more than 4 managers** between themselves
    and the CEO.

The app reads a CSV file, processes the hierarchy, and prints the
results to the console.

## Project Structure

    big-company-analyzer/
     ├── pom.xml
     ├── src
         ├── main
         │    └── java/com/employee
         │          ├── Employee.java
         │          ├── CsvReader.java
         │          ├── SalaryAnalysis.java
         │          └── AnalyzerApplication.java
         └── test/java/com/employee
              └── AnalyzerApplicationTests.java

## CSV Format

    Id,firstName,lastName,salary,managerId

Example:

    123,Joe,Doe,60000,
    124,Martin,Chekov,45000,123
    125,Bob,Ronstad,47000,123
    300,Alice,Hasacat,50000,124
    305,Brett,Hardleaf,34000,300

## How to Run

### 1. Build the jar:

    mvn clean package

### 2. Run the application:

    java -jar target/analyzer-0.0.1.jar employees.csv

## Example Output

    === Salary Issues ===
    Martin Chekov is UNDERPAID by 2000.00
    Joe Doe is OVERPAID by 5000.00

    === Reporting Line Issues ===
    Brett Hardleaf has reporting line too long by 1

## Running Tests

    mvn test

## Requirements

-   Java 17+
-   Maven 3.6+
