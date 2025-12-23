package com.example.reportingApp.dto;
import com.example.reportingApp.model.ReportType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class ReportRequest {
    @Size(max = 200)
    @NotNull
    private String title;
    @NotNull
    private ReportType reportType;
    @PastOrPresent
    @NotNull
    private LocalDate creationDate;
    @Positive
    @NotNull
    private int creationUser;

    public ReportRequest() {
    }

    public ReportRequest(String title, ReportType reportType, LocalDate creationDate, int creationUser) {
        this.title = title;
        this.reportType = reportType;
        this.creationDate = creationDate;
        this.creationUser = creationUser;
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
