package com.example.xsimulation.Controller;
import com.example.xsimulation.Exception.AuthenticationException;
import com.example.xsimulation.Exception.UserNotFoundException;
import com.example.xsimulation.Exception.WrongPasswordException;
import com.example.xsimulation.Model.Admin;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.Post;
import com.example.xsimulation.Model.Report;
import com.example.xsimulation.Model.ReportSituation;
import com.example.xsimulation.server.repository.PostRepository;
import com.example.xsimulation.server.repository.ReportRepository;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.UserRepository;

import java.util.List;

public class AdminController {
    Admin admin = Admin.getAdminInstance();

    public boolean adminLogin(String userOrEmail, String password) throws AuthenticationException {
        if(userOrEmail== null &&  password==null){
            throw new WrongPasswordException();
        }
        else {
            if (admin.getPassword().equals(password) && (admin.getUsername().equals(userOrEmail)
                    || admin.getEmail().equals(userOrEmail))) {
                    return true;
            }
        }
        return false;
    }

    public List<User> showUsers(){
        IRepository<User> repository = UserRepository.getInstance();
        return repository.findAll();
    }

    public String showUsersReport(Report report){
        StringBuilder reportInfo = new StringBuilder();
        reportInfo.append("Reporter's ID: " + report.getReporterID() + "   Report Message: " + report.getReportMessage());
        return reportInfo.toString();
    }

    public String showUserInfo(User user){
        return user.getUserInfo().toString();
    }

    public List<Post> showPosts(){
        IRepository<Post> repository = PostRepository.getInstance();
        return repository.findAll();
    }

    //a method to show the most popular posts based on likes

    //a method to show the most popular hashtags based on the most used

    public void confirmPostReport(Report report){

        report.setReportSituation(ReportSituation.CONFIRMED);
        IRepository<Report> reportsRepository = ReportRepository.getInstance();
        reportsRepository.update(report.getReportId(), report);
        IRepository<Post> repository = PostRepository.getInstance();
        for(Post post: repository.findAll()){
            if(post.getPostID()==(report.getReportedPostID())){
                post.setBlocked(true);
            }
        }
    }

    public void confirmUserReport(Report report){

        report.setReportSituation(ReportSituation.CONFIRMED);
        IRepository<Report> reportsRepository = ReportRepository.getInstance();
        reportsRepository.update(report.getReportId(), report);
        IRepository<User> repository = UserRepository.getInstance();
        for(User user: repository.findAll()){
            if(user.getId()==(report.getReportedUserID())){
                user.setBlocked(true);
            }
        }
    }

    public void rejectReport(Report report){
        IRepository<Report> repository = ReportRepository.getInstance();
        report.setReportSituation(ReportSituation.REJECTED);
        repository.update(report.getReportId(), report);
    }
}
