package com.satendra.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.satendra.dto.DashboardSummaryDTO;
import com.satendra.dto.FinancialRecordRequestDTO;
import com.satendra.dto.FinancialRecordResponseDTO;

@Service
public interface FinancialRecordService {
	
	 FinancialRecordResponseDTO create(FinancialRecordRequestDTO dto);



	    List<FinancialRecordResponseDTO> getAll();

	   
	    void delete(Long id);

	    List<FinancialRecordResponseDTO> filter(
	            String type,
	            String category,
	            LocalDate startDate,
	            LocalDate endDate
	    );	
	
	    DashboardSummaryDTO getSummary();
}
