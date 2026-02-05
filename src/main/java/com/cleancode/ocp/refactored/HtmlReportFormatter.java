package com.cleancode.ocp.refactored;

import java.util.List;

public class HtmlReportFormatter implements ReportFormatter {

    @Override
    public String format(List<String> data) {
        return "<html><body>" + String.join("<br>", data) + "</body></html>";
    }
}
