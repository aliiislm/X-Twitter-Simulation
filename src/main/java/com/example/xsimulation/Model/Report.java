package com.example.xsimulation.Model;

public class Report {
    private  int reportId;

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    private int reporterID;
    private int reportedPostID;
    private int reportedUserID;
    private String reportMessage;
    private ReportSituation reportSituation;


    public int getReporterID() {
        return reporterID;
    }

    public void setReporterID(int reporterID) {
        this.reporterID = reporterID;
    }

    public int getReportedPostID() {
        return reportedPostID;
    }

    public void setReportedPostID(int reportedPostID) {
        this.reportedPostID = reportedPostID;
    }

    public int getReportedUserID() {
        return reportedUserID;
    }

    public void setReportedUserID(int reportedUserID) {
        this.reportedUserID = reportedUserID;
    }

    public String getReportMessage() {
        return reportMessage;
    }

    public void setReportMessage(String reportMessage) {
        this.reportMessage = reportMessage;
    }

    public ReportSituation getReportSituation() {
        return reportSituation;
    }

    public void setReportSituation(ReportSituation reportSituation) {
        this.reportSituation = reportSituation;
    }
}
