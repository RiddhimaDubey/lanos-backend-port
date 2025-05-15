package com.example.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
public class Student {
    @jakarta.persistence.Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @NotBlank(message = "Id is mandatory")
    private Long Id;
    @NotBlank(message = "Student name is mandatory")
    private String Student_name;
    @NotBlank(message = "Email address is mandatory")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", message = "Invalid email format")
    @jakarta.validation.constraints.Size(max = 20, message = "Email address should not exceed 20 characters")
    private String Email_address;
    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "^[0-9]{10}$", message = "Invalid phone number format")
    @Size(max = 10, message = "Phone number should not exceed 10 digits")
    private Long Phone_number;
    @NotBlank(message = "Educational qualification is mandatory")
    private String Educational_qualification;
    @NotBlank(message = "Course is mandatory")
    private String Course;
    @NotBlank(message = "Year of passing is mandatory")
    private Long Year_of_passing;
    @NotBlank(message = "Area of interest is mandatory")
    private String Area_of_interest;
    private String Add_info;

    public Student(Long Id, String student_name, String email_address, Long phone_number,String Educational_qualification, String Course,Long Year_of_passing, String area_of_interest, String add_info) {
        this.Id = Id;
        this.Student_name = student_name;
        this.Email_address = email_address;
        this.Phone_number = phone_number;
        this.Educational_qualification = Educational_qualification;
        this.Course = Course;
        this.Year_of_passing = Year_of_passing;
        this.Area_of_interest = area_of_interest;
        this.Add_info = add_info;
    }
    
}
