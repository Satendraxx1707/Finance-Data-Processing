package com.satendra.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.satendra.entity.FinancialRecord;
import com.satendra.enums.Category;
import com.satendra.enums.RecordType;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {
	
	
	
	// custom methods
	
	
	List<FinancialRecord> findByType(RecordType type);

    List<FinancialRecord> findByCategory(Category category);

    List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);

    List<FinancialRecord> findByTypeAndCategory(RecordType type, Category category);

	
}


