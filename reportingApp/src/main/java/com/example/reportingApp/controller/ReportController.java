package com.example.reportingApp.controller;

import com.example.reportingApp.dto.ReportRequest;
import com.example.reportingApp.dto.ReportResponse;
import com.example.reportingApp.model.ReportType;
import com.example.reportingApp.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
@Validated
public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping
    public ResponseEntity<ReportResponse> addReport(@RequestBody @Valid ReportRequest reportRequest) {
        ReportResponse response = reportService.create(reportRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ReportResponse>> getReports(@RequestParam(required = false) ReportType reportType) {
        List<ReportResponse> reports = reportService.getReports(reportType);
        return ResponseEntity.ok(reports);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReportHeader(@PathVariable Long id) {
        reportService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
