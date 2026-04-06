package com.satendra.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.satendra.dto.FinancialRecordRequestDTO;
import com.satendra.dto.FinancialRecordResponseDTO;
import com.satendra.service.FinancialRecordService;

@RestController
@RequestMapping("/api/records")
public class FinancialRecordController {
	
	
	// CI
    private final FinancialRecordService service;
    
    
     public FinancialRecordController(FinancialRecordService service) {
      this.service = service;
   
     }
	
     // 01 Create
     
     @PostMapping
     public FinancialRecordResponseDTO create (@RequestBody FinancialRecordRequestDTO dto) {
     
       return service.create(dto);
         		
}

     
  // 02 Get By Id
     @GetMapping("/{id}")
     public FinancialRecordResponseDTO getById(@PathVariable Long id) {

         return service.getById(id);
     }
     
     
     
     
     

     // 03 get all
     
     @GetMapping
     public List<FinancialRecordResponseDTO> getAll() {

         return service.getAll();
     }



     
     
     
  // 04 Update
     @PutMapping("/{id}")
     public FinancialRecordResponseDTO update(
             @PathVariable Long id,
             @RequestBody FinancialRecordRequestDTO dto) {

         return service.update(id, dto);
     }

     
     
     
     
     
  // 05 DELETE
     @DeleteMapping("/{id}")
     public String delete(@PathVariable Long id) {

         service.delete(id);

         return "Record deleted successfully";
     

     }
     
     
  // 06 FILTER
     @GetMapping("/filter")
     public List<FinancialRecordResponseDTO> filter(

             @RequestParam(required = false) String type,
             @RequestParam(required = false) String category,

             @RequestParam(required = false)
             @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
             LocalDate startDate,

             @RequestParam(required = false)
             @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
             LocalDate endDate) {
     
     
     
     
     
     
     
     
     
     return service.filter(type, category, startDate, endDate);
     
     
     

}


}












