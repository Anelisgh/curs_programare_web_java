package com.example.reportingApp.mapper;
import org.mapstruct.Mapper;
import com.example.reportingApp.dto.ReportResponse;
import com.example.reportingApp.dto.ReportRequest;
import com.example.reportingApp.model.Report;

@Mapper(componentModel = "spring")
public interface ReportMapper {
    Report toEntity(ReportRequest reportRequest);
    ReportResponse toResponse(Report report);
}
