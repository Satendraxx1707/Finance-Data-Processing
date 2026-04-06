package com.satendra.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.satendra.dto.DashboardSummaryDTO;
import com.satendra.dto.FinancialRecordRequestDTO;
import com.satendra.dto.FinancialRecordResponseDTO;
import com.satendra.service.FinancialRecordService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class FinancialRecordController {
	
	private final FinancialRecordService service;
    
	
	//01
    @PostMapping
    public FinancialRecordResponseDTO create(@RequestBody FinancialRecordRequestDTO dto) {
        return service.create(dto);
    }
    
    
    
  // 02 
    @GetMapping
    public List<FinancialRecordResponseDTO> getAll() {
        return service.getAll();
    }

    
    
    //03
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
  
    
     // 04 
    @GetMapping("/filter")
    public List<FinancialRecordResponseDTO> filter(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {

        return service.filter(type, category, startDate, endDate);
    }
    
    
 // 05  Get dAshboard summary
    
    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary() {
        return service.getSummary();
    }
}
	


