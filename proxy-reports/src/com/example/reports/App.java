package com.example.reports;

/**
 * Demo: all access goes through ReportProxy.
 * - Unauthorized users are blocked
 * - Reports load lazily on first authorized access
 * - Second access reuses cached report (no disk load)
 */
public class App {

    public static void main(String[] args) {
        User student = new User("Jasleen", "STUDENT");
        User faculty = new User("Prof. Noor", "FACULTY");
        User admin = new User("Kshitij", "ADMIN");

        Report publicReport = new ReportProxy("R-101", "Orientation Plan", "PUBLIC");
        Report facultyReport = new ReportProxy("R-202", "Midterm Review", "FACULTY");
        Report adminReport = new ReportProxy("R-303", "Budget Audit", "ADMIN");

        ReportViewer viewer = new ReportViewer();

        System.out.println("=== CampusVault Demo ===");

        viewer.open(publicReport, student);    // allowed — PUBLIC
        System.out.println();

        viewer.open(facultyReport, student);   // DENIED — STUDENT can't see FACULTY
        System.out.println();

        viewer.open(facultyReport, faculty);   // allowed — FACULTY can see FACULTY
        System.out.println();

        viewer.open(adminReport, admin);       // allowed — first access, disk load happens
        System.out.println();

        viewer.open(adminReport, admin);       // allowed — cached, NO disk load
    }
}
