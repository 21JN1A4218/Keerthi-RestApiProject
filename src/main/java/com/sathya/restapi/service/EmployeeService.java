package com.sathya.restapi.service;
import java.util.List;
import java.util.Map;
import java.util.Optional; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.Exceptions.EmployeeNotFoundException;
import com.sathya.restapi.Exceptions.IllegalDeptArgumentException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;

	public Employee saveEmployeeData(Employee employee) {
		 //  Validate department (Hr, Developer, Tester)
        String dept = employee.getDept();
        if (!(dept.equals("Hr") || dept.equals("Developer") || dept.equals("Tester"))) {
            throw new IllegalDeptArgumentException("Dept is invalid");
        }

        //Department should start with a capital letter
        if (!Character.isUpperCase(dept.charAt(0))) {
            throw new IllegalDeptArgumentException("Department should start with a capital letter");
        }

        //  Validate gender (Male / Female / M / F)
        String gender = employee.getGender();
        if (!(gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")
                || gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F"))) {
            throw new IllegalDeptArgumentException("Gender is invalid");
        }
        
        double salary = employee.getSalary();
        if (salary > 30000) {
            double bonus = salary * 0.10;
            salary += bonus;
        }
        double pf = salary* 0.05;
        double tax = salary* 0.30;
        double finalSalary = salary- (pf + tax);

        employee.setSalary(finalSalary);
        employee.setPf(pf);
        employee.setTax(tax);
	        return employeeRepository.save(employee);	
	}

	
	
	//get the all the employee details method
	public List<Employee> getallEmployee() {
		List<Employee> employees=employeeRepository.findAll();
		return employees;	
	}

	
	
	//get the Employee details by specific id 
	public Employee getEmployeeById(Long id) {
	    Optional<Employee> optionalEmp = employeeRepository.findById(id);
	    return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not available"));
	}

	
	
	//delete the employee details by specific id
	public void deleteemployeeById(Long id) {
		if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
		}
		else {
			throw new EmployeeNotFoundException("no data  found");
		}
		
		
	}



	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		Optional<Employee> optionalEmployee=employeeRepository.findById(id);
		Employee existingEmployee=optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee not found " + id));
		existingEmployee.setName(updateEmployeeDetails.getName());
		existingEmployee.setSalary(updateEmployeeDetails.getSalary());
		existingEmployee.setDept(updateEmployeeDetails.getDept());
		existingEmployee.setGender(updateEmployeeDetails.getGender());
		return employeeRepository.save(existingEmployee);
	}



	public Employee updateEmployee(Long id, Map<String,Object> updateEmployeeDetails) {
		Optional<Employee> optionalEmployee=employeeRepository.findById(id);
		Employee existingEmp=optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee not found " + id));
		
		updateEmployeeDetails.forEach((k,v)->{
			switch(k) {
			case "name": existingEmp.setName((String)v);
			break;
			case "salary":existingEmp.setSalary((Double)v);
			break;
			case "gender":existingEmp.setGender((String)v);
			break;
			case "dept":existingEmp.setDept((String)v);
			}
		});
		return employeeRepository.save(existingEmp);
	}



	public List<Employee> saveEmployees(List<Employee> employees) {
		List<Employee> createdEmployees=employeeRepository.saveAll(employees);
		
		return createdEmployees;
	}



	public Long getEmployeeCount() {
		Long count=employeeRepository.count();
		return count;
	}



	public void deleteAllEmployees() {
		employeeRepository.deleteAll();
		
	}


}
