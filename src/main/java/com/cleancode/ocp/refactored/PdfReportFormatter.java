package com.cleancode.ocp.refactored;

import java.util.List;

public class PdfReportFormatter implements ReportFormatter {

    @Override
    public String format(List<String> data) {
        return "PDF Report: " + String.join(", ", data);
    }
}
