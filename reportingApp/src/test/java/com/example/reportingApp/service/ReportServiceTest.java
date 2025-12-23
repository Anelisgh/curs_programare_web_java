package com.example.reportingApp.service;
import com.example.reportingApp.dto.ReportRequest;
import com.example.reportingApp.dto.ReportResponse;
import com.example.reportingApp.exception.ReportAlreadyExistsException;
import com.example.reportingApp.exception.ReportNotFoundException;
import com.example.reportingApp.mapper.ReportMapper;
import com.example.reportingApp.model.Report;
import com.example.reportingApp.model.ReportType;
import com.example.reportingApp.repository.ReportRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReportServiceTest {

    @Mock
    private ReportRepository reportRepository;

    @Mock
    private ReportMapper reportMapper;

    @InjectMocks
    private ReportService reportService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create_shouldSaveReportSuccessfully() {
        // Arrange
        ReportRequest reportRequest = new ReportRequest("Test Report", ReportType.BALANCE_SHEET, LocalDate.now(), 1);
        Report report = new Report("Test Report", ReportType.BALANCE_SHEET, LocalDate.now(), 1);
        Report savedReport = new Report(1L, "Test Report", ReportType.BALANCE_SHEET, LocalDate.now(), 1);
        ReportResponse reportResponse = new ReportResponse(1L, "Test Report", ReportType.BALANCE_SHEET, LocalDate.now(), 1);

        when(reportMapper.toEntity(reportRequest)).thenReturn(report);
        when(reportRepository.existsByReportTypeAndCreationDate(ReportType.BALANCE_SHEET, report.getCreationDate())).thenReturn(false);
        when(reportRepository.save(report)).thenReturn(savedReport);
        when(reportMapper.toResponse(savedReport)).thenReturn(reportResponse);

        // Act
        ReportResponse result = reportService.create(reportRequest);

        // Assert
        assertEquals(reportResponse, result);
        verify(reportRepository).save(report);
    }

    @Test
    void create_shouldThrowExceptionWhenReportAlreadyExists() {
        // Arrange
        ReportRequest reportRequest = new ReportRequest("Test Report", ReportType.BALANCE_SHEET, LocalDate.now(), 1);
        Report report = new Report("Test Report", ReportType.BALANCE_SHEET, LocalDate.now(), 1);

        when(reportMapper.toEntity(reportRequest)).thenReturn(report);
        when(reportRepository.existsByReportTypeAndCreationDate(ReportType.BALANCE_SHEET, report.getCreationDate())).thenReturn(true);

        // Act & Assert
        assertThrows(ReportAlreadyExistsException.class, () -> reportService.create(reportRequest));
        verify(reportRepository, never()).save(any());
    }

    @Test
    void delete_shouldDeleteReportSuccessfully() {
        // Arrange
        Long reportId = 1L;
        Report report = new Report(reportId, "Test Report", ReportType.BALANCE_SHEET, LocalDate.now(), 1);

        when(reportRepository.findById(reportId)).thenReturn(Optional.of(report));

        // Act
        reportService.delete(reportId);

        // Assert
        verify(reportRepository).deleteById(reportId);
    }

    @Test
    void delete_shouldThrowExceptionWhenReportNotFound() {
        // Arrange
        Long reportId = 1L;

        when(reportRepository.findById(reportId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ReportNotFoundException.class, () -> reportService.delete(reportId));
        verify(reportRepository, never()).deleteById(any());
    }

    @Test
    void getReports_shouldReturnReportsByType() {
        // Arrange
        ReportType reportType = ReportType.BALANCE_SHEET;
        List<Report> reports = Arrays.asList(
                new Report(1L, "Report 1", reportType, LocalDate.now(), 1),
                new Report(2L, "Report 2", reportType, LocalDate.now(), 1)
        );
        List<ReportResponse> responses = Arrays.asList(
                new ReportResponse(1L, "Report 1", reportType, LocalDate.now(), 1),
                new ReportResponse(2L, "Report 2", reportType, LocalDate.now(), 1)
        );

        when(reportRepository.findByReportType(reportType)).thenReturn(reports);
        when(reportMapper.toResponse(any(Report.class))).thenReturn(responses.get(0), responses.get(1));

        // Act
        List<ReportResponse> result = reportService.getReports(reportType);

        // Assert
        assertEquals(2, result.size());
        verify(reportRepository).findByReportType(reportType);
    }

    @Test
    void getReports_shouldThrowExceptionWhenNoReportsFoundByType() {
        // Arrange
        ReportType reportType = ReportType.BALANCE_SHEET;

        when(reportRepository.findByReportType(reportType)).thenReturn(List.of());

        // Act & Assert
        assertThrows(ReportNotFoundException.class, () -> reportService.getReports(reportType));
    }

    @Test
    void getReports_shouldReturnAllReportsWhenTypeIsNull() {
        // Arrange
        List<Report> reports = Arrays.asList(
                new Report(1L, "Report 1", ReportType.BALANCE_SHEET, LocalDate.now(), 1),
                new Report(2L, "Report 2", ReportType.CASH_FLOW, LocalDate.now(), 1)
        );
        List<ReportResponse> responses = Arrays.asList(
                new ReportResponse(1L, "Report 1", ReportType.BALANCE_SHEET, LocalDate.now(), 1),
                new ReportResponse(2L, "Report 2", ReportType.CASH_FLOW, LocalDate.now(), 1)
        );

        when(reportRepository.findAll()).thenReturn(reports);
        when(reportMapper.toResponse(any(Report.class))).thenReturn(responses.get(0), responses.get(1));

        // Act
        List<ReportResponse> result = reportService.getReports(null);

        // Assert
        assertEquals(2, result.size());
        verify(reportRepository).findAll();
    }
}
