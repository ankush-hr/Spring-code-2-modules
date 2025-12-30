package com.codingankush.modules2intro.dto;

import com.codingankush.modules2intro.annotation.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

    private Long id;
    //its required namee filed
//    @NotNull(message = "Required filed in Employee: name ")
    //its wants filed not empty and if it have one space its working
//    @NotEmpty(message = "Filed not be empty")
    @NotBlank(message = "Required filled not be null / blank")
    //its want name in the specifix range
    @Size(min = 3 , max = 10 , message = ("Size of filed is in the range: [>3 , <10]"))
    private String name;

    @NotBlank(message = "Email filled not be null / blank")
    @Email(message = "Email should be a valid email")
    private String email;

    @NotNull(message = "Age of employee cannot be null")
    @Max(value = 80 ,message = "Age of employee is not should be greater than 80")
    @Min(value = 18 ,message = "Age of employee is not should be less than 18")
    private Integer age;

    @NotBlank(message = "Role filled not be null / blank")
//    @Pattern(regexp = "^(ADMIN|USER)$" , message = "Role of employee can be USER or ADMIN ")
    @EmployeeRoleValidation(message = "Role of employee can be USER or ADMIN ")
    private String role; //Admin & user

    @NotNull(message = "Salary of employee cannot be null")
    @Positive(message = "Salary of employee can be positive")
    @Digits(integer = 6 , fraction = 2 , message = "Salary should be in this range pattern")
    @DecimalMin(value = "100.50")
    @DecimalMax(value = "10000.99")
    private Double salary;

    @PastOrPresent(message = "Date of joining of the employee cannot be in future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee should be true ")
    private Boolean isActive;
}

