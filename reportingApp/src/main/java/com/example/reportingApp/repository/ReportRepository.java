package com.example.reportingApp.repository;

import com.example.reportingApp.model.Report;
import com.example.reportingApp.model.ReportType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    boolean existsByReportTypeAndCreationDate(
            ReportType reportType,
            LocalDate creationDate
    );
    List<Report> findByReportType(ReportType reportType);
}
