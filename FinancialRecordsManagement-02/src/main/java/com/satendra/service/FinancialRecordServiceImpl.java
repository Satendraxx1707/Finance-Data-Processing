package com.satendra.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.satendra.dto.FinancialRecordRequestDTO;
import com.satendra.dto.FinancialRecordResponseDTO;
import com.satendra.entity.FinancialRecord;
import com.satendra.enums.Category;
import com.satendra.enums.RecordType;
import com.satendra.exception.ResourceNotFoundException;
import com.satendra.repository.FinancialRecordRepository;

@Service
public class FinancialRecordServiceImpl implements FinancialRecordService {

    private final FinancialRecordRepository repository;

    public FinancialRecordServiceImpl(FinancialRecordRepository repository) {
        this.repository = repository;
    }

    
    
    
    
    
    
    
    // CReate
    
    @Override
    public FinancialRecordResponseDTO create(FinancialRecordRequestDTO dto) {

        try {
            FinancialRecord record = new FinancialRecord();

            record.setAmount(dto.getAmount());
            record.setType(dto.getType());
            record.setCategory(dto.getCategory());
            record.setDate(dto.getDate());
            record.setNotes(dto.getNotes());

            FinancialRecord savedRecord = repository.save(record);

            return mapToResponse(savedRecord);

        } catch (Exception e) {
            throw new RuntimeException("Error while creating record: " + e.getMessage());
        }
    }
    
    
    
    

    // get by ID
    
    
    @Override
    public FinancialRecordResponseDTO getById(Long id) {

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));

        return mapToResponse(record);
    }

    
    
    
    // get all
    
    @Override
    public List<FinancialRecordResponseDTO> getAll() {

        try {
            List<FinancialRecord> records = repository.findAll();
            List<FinancialRecordResponseDTO> responseList = new ArrayList<>();

            for (FinancialRecord record : records) {
                responseList.add(mapToResponse(record));
            }

            return responseList;

        } catch (Exception e) {
            throw new RuntimeException("Error while fetching records: " + e.getMessage());
        }
    }

    
    
    
    // update  
    
    
    @Override
    public FinancialRecordResponseDTO update(Long id, FinancialRecordRequestDTO dto) {

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));

        try {
            record.setAmount(dto.getAmount());
            record.setType(dto.getType());
            record.setCategory(dto.getCategory());
            record.setDate(dto.getDate());
            record.setNotes(dto.getNotes());

            FinancialRecord updatedRecord = repository.save(record);

            return mapToResponse(updatedRecord);

        } catch (Exception e) {
            throw new RuntimeException("Error while updating record: " + e.getMessage());
        }
    }

    
    
    
    
    //  delete
    @Override
    public void delete(Long id) {

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));

        try {
            repository.delete(record);
        } catch (Exception e) {
            throw new RuntimeException("Error while deleting record: " + e.getMessage());
        }
    }

    
    
    
    // filter
    
    
    @Override
    public List<FinancialRecordResponseDTO> filter(String type, String category,
                                                   LocalDate startDate, LocalDate endDate) {

        try {
            RecordType recordType = (type != null) ? RecordType.valueOf(type) : null;
            Category recordCategory = (category != null) ? Category.valueOf(category) : null;

            List<FinancialRecord> records;

            if (recordType != null && recordCategory != null) {
                records = repository.findByTypeAndCategory(recordType, recordCategory);
                
            } else if (recordType != null) {
                records = repository.findByType(recordType);
                
            } else if (recordCategory != null) {
                records = repository.findByCategory(recordCategory);
                
            } else if (startDate != null && endDate != null) {
                records = repository.findByDateBetween(startDate, endDate);
                
            } else {
                records = repository.findAll();
            }

            
            
            
            
            List<FinancialRecordResponseDTO> responseList = new ArrayList<>();

            for (FinancialRecord record : records) {
                responseList.add(mapToResponse(record));
            }

            return responseList;
            
            

        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid filter value: " + e.getMessage());
        }
    }

    
    
    
    // mapper
    
    private FinancialRecordResponseDTO mapToResponse(FinancialRecord record) {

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