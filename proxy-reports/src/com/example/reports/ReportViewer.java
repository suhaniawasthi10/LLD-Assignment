package com.example.reports;

/**
 * Client: works with the Report interface.
 * Doesn't know or care whether it's talking to a Proxy or a RealReport.
 */
public class ReportViewer {

    public void open(Report report, User user) {
        report.display(user);
    }
}
