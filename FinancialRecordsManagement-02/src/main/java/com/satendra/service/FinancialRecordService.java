package com.satendra.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.satendra.dto.FinancialRecordRequestDTO;
import com.satendra.dto.FinancialRecordResponseDTO;

@Service
public interface FinancialRecordService {
	
	 FinancialRecordResponseDTO create(FinancialRecordRequestDTO dto);

	    FinancialRecordResponseDTO getById(Long id);

	    List<FinancialRecordResponseDTO> getAll();

	    FinancialRecordResponseDTO update(Long id, FinancialRecordRequestDTO dto);

	    void delete(Long id);

	    List<FinancialRecordResponseDTO> filter(
	            String type,
	            String category,
	            LocalDate startDate,
	            LocalDate endDate
	    );	
	

}
