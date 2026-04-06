package com.satendra.entity;

import java.time.LocalDate;

import com.satendra.enums.Category;
import com.satendra.enums.RecordType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor // must
@AllArgsConstructor

public class FinancialRecord {

	
	
	

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Double amount;
	    private LocalDate date;
	    private String notes;

        
	    
         @Enumerated(EnumType.STRING)
 	    private RecordType type;

 	    @Enumerated(EnumType.STRING)
 	    private Category category;
         
         
	}
	
	
	

