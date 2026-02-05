package com.cleancode.ocp.violation;

import java.util.List;

/**
 * VIOLATION: This class violates Open/Closed Principle
 * Adding new report formats requires modifying this class
 * 
 * EXERCISE: Refactor to use interfaces and polymorphism
 */
public class ReportGenerator {

    public String generateReport(String type, List<String> data) {
        switch (type) {
            case "PDF":
                return "PDF Report: " + String.join(", ", data);
            case "HTML":
                return "<html><body>" + String.join("<br>", data) + "</body></html>";
            case "XML":
                return "<report>" + String.join("", data) + "</report>";
            case "CSV":
                return String.join(",", data);
            default:
                throw new IllegalArgumentException("Unknown report type: " + type);
        }
    }

    public static void main(String[] args) {
        ReportGenerator generator = new ReportGenerator();
        List<String> data = List.of("Data 1", "Data 2", "Data 3");

        System.out.println(generator.generateReport("PDF", data));
        System.out.println(generator.generateReport("HTML", data));
    }
}
