package com.example.reportingApp.dto;

import com.example.reportingApp.model.ReportType;

import java.time.LocalDate;

public class ReportResponse {
    private String title;
    private ReportType reportType;
    private LocalDate creationDate;
    private int creationUser;

    public ReportResponse() {
    }

    public ReportResponse(String title, ReportType reportType, LocalDate creationDate, int creationUser) {
        this.title = title;
        this.reportType = reportType;
        this.creationDate = creationDate;
        this.creationUser = creationUser;
    }

    public ReportResponse(long l, String testReport, ReportType reportType, LocalDate now, int i) {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ReportType getReportType() {
        return reportType;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public int getCreationUser() {
        return creationUser;
    }

    public void setCreationUser(int creationUser) {
        this.creationUser = creationUser;
    }
}

