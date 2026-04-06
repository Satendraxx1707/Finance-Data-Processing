package com.satendra.dto;

import java.time.LocalDate;

import com.satendra.enums.Category;
import com.satendra.enums.RecordType;

import lombok.Data;



@Data

public class FinancialRecordResponseDTO  {
	

	    private Long id;
	    private Double amount;
	    private LocalDate date;
	    private String notes;

	    

		private RecordType type;

		 
		private Category category;

}
