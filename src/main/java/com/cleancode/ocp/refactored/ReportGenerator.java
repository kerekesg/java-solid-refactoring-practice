package com.cleancode.ocp.refactored;

import java.util.List;

/**
 * REFACTORED: Now open for extension (new formatters) but closed for modification
 * Add new report formats by creating new ReportFormatter implementations
 */
public class ReportGenerator {
    private final ReportFormatter formatter;

    public ReportGenerator(ReportFormatter formatter) {
        this.formatter = formatter;
    }

    public String generateReport(List<String> data) {
        return formatter.format(data);
    }

    public static void main(String[] args) {
        List<String> data = List.of("Data 1", "Data 2", "Data 3");

        ReportGenerator pdfGenerator = new ReportGenerator(new PdfReportFormatter());
        System.out.println(pdfGenerator.generateReport(data));

        ReportGenerator htmlGenerator = new ReportGenerator(new HtmlReportFormatter());
        System.out.println(htmlGenerator.generateReport(data));

        ReportGenerator xmlGenerator = new ReportGenerator(new XmlReportFormatter());
        System.out.println(xmlGenerator.generateReport(data));
    }
}
