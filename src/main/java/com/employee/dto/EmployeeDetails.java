package com.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDetails {
	
	@NotBlank(message = "It should not Null")
	@Pattern(regexp = "^[A-Za-z]+$",message = "It Should containes only alphabets")
	private String name;
	@Email
	private String emailid;
	@Max(value = 9999999999l,message = "Invalid Number")@Min(value = 6000000000l,message = "Mobile Number Should start between 6 to 9")
	private long mobilenumber;
	@NotBlank(message = "It should not be Blank")
	@Pattern(regexp = "^(?i)(Male|Female|Others)")
	private String gender;
	@NotBlank
	private String address;
	//@Positive(message = "Salary Should be Greater than ZERO")
	@PositiveOrZero(message = "Salary Should be Greater than ZERO")
	private double salary;
	
	private int deptno;
	

}
