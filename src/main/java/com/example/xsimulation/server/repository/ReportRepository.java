package com.example.xsimulation.server.repository;

import com.example.xsimulation.Model.Report;
import com.example.xsimulation.Model.ReportSituation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportRepository implements IRepository<Report> {
    private String username;
    private String password;
    private String URL;
    private Connection connection;

    private static ReportRepository reportRepository;

    private ReportRepository() throws SQLException {
        this.URL = "jdbc:mysql://localhost/x_simulation";
        this.username = "root";
        this.password = "aliii86slm";
        this.connection = DriverManager.getConnection(URL, username, password);
    }

    public static ReportRepository getInstance() {
        try {
            if (reportRepository == null) {
                reportRepository = new ReportRepository();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return reportRepository;
    }

    @Override
    public boolean add(Report entity) {
        try {
            String cmd = "INSERT INTO reports(message, reporterId, reportedPostId, reportedUserId) VALUES(?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setString(1, entity.getReportMessage());
            statement.setInt(2, entity.getReporterID());
            statement.setInt(3, entity.getReportedPostID());
            statement.setInt(4, entity.getReportedPostID());
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean delete(int id) {
        try {
            String cmd = "DELETE FROM reports WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            statement.execute();
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean update(int id, Report entity) {
        try {
            String cmd = "UPDATE reports set message=?, reportedUserId=?, reportedPostId = ?, reportSituation=? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setString(1, entity.getReportMessage());
            statement.setInt(2, entity.getReportedUserID());
            statement.setInt(3, entity.getReportedPostID());
            statement.setString(4, entity.getReportSituation().toString());
        } catch (SQLException e) {
            return false;
        }
        return true;
    }

    @Override
    public List<Report> findAll() {
        List<Report> reports = new ArrayList<Report>();
        Report report;
        try {
            String cmd = "SELECT * FROM reports";
            PreparedStatement statement = connection.prepareStatement(cmd);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String reportMessage = resultSet.getString("message");
                int id = resultSet.getInt("id");
                int reporterId = resultSet.getInt("reporterId");
                int reportedPostId = resultSet.getInt("reportedPostId");
                int reportedUserId = resultSet.getInt("reportedUserId");
                String status = resultSet.getString("reportSituation");

                report = new Report();
                report.setReportId(id);
                report.setReportMessage(reportMessage);
                report.setReporterID(reporterId);
                report.setReportedPostID(reportedPostId);
                report.setReportedUserID(reportedUserId);
                report.setReportSituation(ReportSituation.valueOf(status));

                reports.add(report);
            }
        } catch (SQLException e) {
            return null;
        }
        return reports;
    }

    @Override
    public Report findById(int id) {
        Report report;
        try {
            String cmd = "SELECT * FROM reports WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(cmd);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            String reportMessage = resultSet.getString("message");
            int reporterId = resultSet.getInt("reporterId");
            int reportedPostId = resultSet.getInt("reportedPostId");
            int reportedUserId = resultSet.getInt("reportedUserId");
            String status = resultSet.getString("reportSituation");

            report = new Report();
            report.setReportId(id);
            report.setReportMessage(reportMessage);
            report.setReporterID(reporterId);
            report.setReportedPostID(reportedPostId);
            report.setReportedUserID(reportedUserId);
            report.setReportSituation(ReportSituation.valueOf(status));
        } catch (SQLException e) {
            return null;
        }
        return report;
    }
}
