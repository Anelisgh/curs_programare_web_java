package com.example.reportingApp.service;

import com.example.reportingApp.dto.ReportRequest;
import com.example.reportingApp.dto.ReportResponse;
import com.example.reportingApp.exception.ReportAlreadyExistsException;
import com.example.reportingApp.exception.ReportNotFoundException;
import com.example.reportingApp.mapper.ReportMapper;
import com.example.reportingApp.repository.ReportRepository;
import org.springframework.stereotype.Service;
import com.example.reportingApp.model.*;
import com.example.reportingApp.model.Report;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReportService {
    private final ReportRepository reportRepository;
    private final ReportMapper reportMapper;

    public ReportService(ReportRepository reportRepository, ReportMapper reportMapper) {
        this.reportRepository = reportRepository;
        this.reportMapper = reportMapper;
    }

    public ReportResponse create(ReportRequest reportRequest){
        Report report = reportMapper.toEntity(reportRequest);
        if (report.getReportType() == ReportType.BALANCE_SHEET
            && reportRepository.existsByReportTypeAndCreationDate(
                    report.getReportType(),
                report.getCreationDate())){
            throw new ReportAlreadyExistsException("There is already a BALANCE_SHEET report for the specified date");
        }
        Report savedReport = reportRepository.save(report);
        return reportMapper.toResponse(savedReport);
    }

    public void delete(Long id) {
        Optional<Report> existingReport = reportRepository.findById(id);
        if (existingReport.isEmpty()) {
            throw new ReportNotFoundException("The report header does not exist");
        }
        reportRepository.deleteById(id);
    }

    public List<ReportResponse> getReports(ReportType reportType) {
        List<Report> reports;
        if (reportType != null) {
            reports = reportRepository.findByReportType(reportType);
            if (reports.isEmpty()) {
                throw new ReportNotFoundException("No reports found with type: " + reportType);
            }
        } else {
            reports = reportRepository.findAll();
        }
        return reports.stream()
                .map(reportMapper::toResponse)
                .collect(Collectors.toList());
    }
}
