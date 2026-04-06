package com.satendra.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.satendra.dto.DashboardSummaryDTO;
import com.satendra.dto.FinancialRecordRequestDTO;
import com.satendra.dto.FinancialRecordResponseDTO;
import com.satendra.entity.FinancialRecord;
import com.satendra.enums.Category;
import com.satendra.enums.RecordType;
import com.satendra.repository.FinancialRecordRepository;

import lombok.RequiredArgsConstructor;



@Service
public class FinancialRecordServiceImpl implements FinancialRecordService {
	
	
	  private final FinancialRecordRepository repository;
	
	
	  public FinancialRecordServiceImpl(FinancialRecordRepository repository) {
			 
			this.repository = repository;
		}
		
	
	
	
	
    // 01 create 
	@Override
	public FinancialRecordResponseDTO create(FinancialRecordRequestDTO dto) {
		FinancialRecord record = new FinancialRecord();

        record.setAmount(dto.getAmount());
        record.setDate(dto.getDate());
        record.setNotes(dto.getNotes());
        record.setType(dto.getType());
        record.setCategory(dto.getCategory());

        FinancialRecord savedRecord = repository.save(record);

        return mapToResponse(savedRecord);
	
	}
 
	
	
	 // 02 get all
	
	@Override
	public List<FinancialRecordResponseDTO> getAll() {
		
	         /* return repository.findAll()
	                .stream() // used stream api  -Java -8
	                .map(this::mapToResponse)
	                .collect(Collectors.toList()); */
		

			
			 List<FinancialRecord> records = repository.findAll();
		        List<FinancialRecordResponseDTO> responseList = new ArrayList<>();

		        for (FinancialRecord record : records) {
		            responseList.add(mapToResponse(record));
		        }

		        return responseList;
		
		
	}

	
	 	// 03 delete
	
	@Override
	public void delete(Long id) {
		repository.deleteById(id);

	}

	
	 // 04 - filter
	
	@Override
	public List<FinancialRecordResponseDTO> filter(String type, String category, LocalDate startDate,
			LocalDate endDate) {
		RecordType recordType = (type != null) ? RecordType.valueOf(type) : null;
	    Category recordCategory = (category != null) ? Category.valueOf(category) : null;

	    List<FinancialRecord> records;

	  

	    if (recordType != null) {
			records = repository.findByType(recordType);
		} else {
			records = repository.findAll(); // Default to all records if no type specified
		}
	 
	    
	    return records.stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	    
	}

    
	 // 05  getSummary
	@Override
	public DashboardSummaryDTO getSummary() {
		List<FinancialRecord> records = repository.findAll();

		double income = 0;
		double expense = 0;

		for (FinancialRecord r : records) {
			if (r.getType() == RecordType.INCOME) {
				income += r.getAmount();
			} else {
				expense += r.getAmount();
			}
		}

		DashboardSummaryDTO dto = new DashboardSummaryDTO();
		dto.setTotalIncome(income);
		dto.setTotalExpense(expense);
		dto.setNetBalance(income - expense);

		return dto;
	        
	}  
	     // 06  MAPPER
	        private FinancialRecordResponseDTO mapToResponse(FinancialRecord record) {
	    		// TODO Auto-generated method stub
	    		
	    		FinancialRecordResponseDTO dto = new FinancialRecordResponseDTO();

	            dto.setId(record.getId());
	            dto.setAmount(record.getAmount());
	            dto.setType(record.getType());
	            dto.setCategory(record.getCategory());
	            dto.setDate(record.getDate());
	            dto.setNotes(record.getNotes());

	            return dto;
	        }
	    }
	


