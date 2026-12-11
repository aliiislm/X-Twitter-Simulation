package com.example.xsimulation.Controller;

import com.example.xsimulation.Model.Report;
import com.example.xsimulation.Model.ReportSituation;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.ReportRepository;

public class ReportController {

    private Report reportInstance;

    public boolean submitReportForPosts(int reporterID, String reportMessage, int reportedPostID){

        reportInstance = new Report();
        reportInstance.setReporterID(reporterID);
        reportInstance.setReportMessage(reportMessage);
        reportInstance.setReportedPostID(reportedPostID);
        reportInstance.setReportedUserID(-1);
        IRepository<Report> repository = ReportRepository.getInstance();
        return repository.add(reportInstance);
    }

    public boolean submitReportForUsers(int reporterID, String reportMessage, int reportedUserID){

        reportInstance = new Report();
        reportInstance.setReportedUserID(reportedUserID);
        reportInstance.setReportMessage(reportMessage);
        reportInstance.setReporterID(reporterID);
        reportInstance.setReportedPostID(-1);
        reportInstance.setReportSituation(ReportSituation.WAITING);
        IRepository<Report> repository = ReportRepository.getInstance();
        return repository.add(reportInstance);
    }
}
