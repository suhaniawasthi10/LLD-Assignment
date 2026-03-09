package com.example.reports;

/**
 * Proxy: controls access to RealReport.
 * 1. Protection — checks user role before allowing access
 * 2. Virtual — lazily creates RealReport only on first authorized access
 * 3. Caching — reuses the same RealReport instance on subsequent calls
 */
public class ReportProxy implements Report {

    private final String reportId;
    private final String title;
    private final String classification;
    private final AccessControl accessControl = new AccessControl();

    private RealReport cachedReport;  // null until first successful load

    public ReportProxy(String reportId, String title, String classification) {
        this.reportId = reportId;
        this.title = title;
        this.classification = classification;
    }

    @Override
    public void display(User user) {
        // 1. Protection: block unauthorized users
        if (!accessControl.canAccess(user, classification)) {
            System.out.println("ACCESS DENIED: " + user.getName()
                    + " (" + user.getRole() + ") cannot view "
                    + classification + " report [" + reportId + "]");
            return;
        }

        // 2. Lazy loading + 3. Caching: create RealReport only once
        if (cachedReport == null) {
            cachedReport = new RealReport(reportId, title, classification);
        }

        cachedReport.display(user);
    }
}
