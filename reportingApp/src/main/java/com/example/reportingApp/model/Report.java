package com.example.reportingApp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

@Entity
@Table(name = "report")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String title;
    @Enumerated(EnumType.STRING)
    private ReportType reportType;
    @Column(name = "creation_date", nullable = false)
    private LocalDate creationDate;
    @Column(name = "creation_user", nullable = false)
    @Positive
    private int creationUser;

    public Report() {

    }
    public Report(String title, ReportType reportType, LocalDate creationDate, int creationUser) {
        this.title = title;
        this.reportType = reportType;
        this.creationDate = creationDate;
        this.creationUser = creationUser;
    }
    public Report(long id, String title, ReportType reportType, LocalDate creationDate, int creationUser) {
        this.id = id;
        this.title = title;
        this.reportType = reportType;
        this.creationDate = creationDate;
        this.creationUser = creationUser;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    @Positive
    public int getCreationUser() {
        return creationUser;
    }

    public void setCreationUser(@Positive int creationUser) {
        this.creationUser = creationUser;
    }
}



