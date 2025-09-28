package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeservice;
	
	/*@GetMapping("/greet")
	public String greeting() {
		return "Welcome to Rest Api's.....";
	}*/
	
	
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee) {
		Employee savedEmployee=employeeservice.saveEmployeeData(employee);
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("info", "Data saved successfully")
				.body(savedEmployee);
		}
	
	
	@GetMapping("/getall")
	public ResponseEntity<List<Employee>> getallEmployee(){
		List<Employee> employees=employeeservice.getallEmployee();
		return ResponseEntity.status(HttpStatus.OK)
				.header("info","Data retrive successfully")
				.body(employees);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id")  Long id){
		Employee employee=employeeservice.getEmployeeById(id);
		return ResponseEntity.ok(employee);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable("id") Long id){
		employeeservice.deleteemployeeById(id);
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails){
		Employee employee=employeeservice.updateEmployeeById(id,updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
				.header("Info","Data Saved Successfully")
				.body(employee);
		
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateEmployeeById(@PathVariable("id") Long id, @RequestBody  Map<String,Object> updateEmployeeDetails){
		Employee employee=employeeservice.updateEmployee(id,updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
				.header("Info","Data Saved Successfully")
				.body(employee);
		
	}
	
	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> saveAllEmployees(@RequestBody @Valid List<Employee> employees){
		List<Employee> savedEmployees=employeeservice.saveEmployees(employees);
		return ResponseEntity.status(HttpStatus.CREATED)
				.header("Info", "date saved Succesfully")
				.body(savedEmployees);
	}
	
	@GetMapping("/count")
	public ResponseEntity<Long> getEmployees(){
		Long count=employeeservice.getEmployeeCount();
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "retrieved data succesfully")
				.body(count);
	}
	
	@DeleteMapping("/deleteAll")
	public ResponseEntity<Void> deleteEmployee(){
		employeeservice.deleteAllEmployees();
		return ResponseEntity.noContent().build();
	}
	

}
