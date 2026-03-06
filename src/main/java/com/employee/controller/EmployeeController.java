package com.employee.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.employee.dto.EmployeeDetails;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

/*http://localhost:8080/swagger-ui/index.html*/
@Tag(name = "Employee Controller", description = "Crud Operations Realted Employees")
@RestController
@CrossOrigin("*")
public class EmployeeController {
	@Operation(summary = "It is to insert the data",
			description = "It is to take the details of the employee for regsitration",
			responses = {
			@ApiResponse(responseCode = "200", description = "Customer Regsitration Successfull..") })

	@PostMapping("/reg")
	public void employeeRegsitration(@Valid @RequestBody EmployeeDetails employeeDetails) {
		System.out.println(employeeDetails);
	}

	@PutMapping("/update")
	public void updateEmployee() {
	}

	@Operation(summary = "It is for employee login", description = "It will take emailid and password for employee login", responses = {
			@ApiResponse(responseCode = "302", description = "Login Successfull"),
			@ApiResponse(responseCode = "404", description = "Invalid Details") }, parameters = {
					@Parameter(name = "emailid", description = "Employee Email id", example = "dinga@gmail.com", required = true),
					@Parameter(name = "password", description = "Employee Password", example = "1234", required = true) })

	@GetMapping("/getemployees")
	@ResponseStatus(code = HttpStatus.FOUND)
	public String getEmployeeDetails(String emailid, String password) {

		return "Login Successfull..";
	}

	@DeleteMapping("/deleteemployees/{emailid}")
	public void deleteEmployees(@PathVariable("emailid") String emailid) {

	}

}
