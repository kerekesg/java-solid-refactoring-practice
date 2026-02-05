package com.cleancode.ocp.refactored;

import java.util.List;

public class XmlReportFormatter implements ReportFormatter {

    @Override
    public String format(List<String> data) {
        return "<report>" + String.join("", data) + "</report>";
    }
}
