package com.codingankush.modules2intro.controllers;

import com.codingankush.modules2intro.dto.EmployeeDto;
import com.codingankush.modules2intro.exception.ResourceNotFoundException;
import com.codingankush.modules2intro.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;


@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {
//    @GetMapping("/hi")
//    public String home(String hii) {
//        return "Hello Ankush, Spring Boot is running!";
//    }


   public EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable(name = "employeeId") Long Id){
        Optional<EmployeeDto> employeeDto =employeeService.getEmployeeById(Id);
       return  employeeDto
               .map(employeeDto1 -> ResponseEntity.ok(employeeDto1))
               .orElseThrow(() -> new ResourceNotFoundException("Employee not found with this id: "+Id));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getname (@RequestParam(required = false, name = "inputAge") Integer age,
                                         @RequestParam(required = false ) String sortBy) {
        return  ResponseEntity.ok(employeeService.getname());
        //return "hi my age is "+ age + sortBy;

    }

    @PostMapping
    public ResponseEntity<EmployeeDto>  createNewNewEmployee(@RequestBody @Valid EmployeeDto inputEmployee ){
        EmployeeDto savedEmployee  =  employeeService.createNewNewEmployee(inputEmployee);
        return new ResponseEntity<>(savedEmployee , HttpStatus.CREATED);
    }

    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@RequestBody @Valid EmployeeDto employeeDto ,@PathVariable Long employeeId ){
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId , employeeDto));

    }

    @DeleteMapping(path = "/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long employeeId ){
//        return ResponseEntity.ok(employeeService.deleteEmployeeById(employeeId));
        boolean gotDeleted  = employeeService.deleteEmployeeById(employeeId);
        if (gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }


    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> updatePartialEmployeeById(@RequestBody Map<String, String> updates , @PathVariable Long employeeId ){
        EmployeeDto employeeDto =  employeeService.updatePartialEmployeeById(employeeId , updates);
        if(employeeDto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDto);
    }
}
