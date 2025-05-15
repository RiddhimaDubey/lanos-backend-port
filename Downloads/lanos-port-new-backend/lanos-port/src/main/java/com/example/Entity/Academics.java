package com.example.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Data
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="academics")
public class Academics {
    @jakarta.persistence.Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)

    @NotBlank(message = "Id is mandatory")

    private Long Id;
    @NotBlank(message = "Institute name is mandatory")
    private String Institute_name;
    @NotBlank(message = "Contact person name is mandatory")
    private String Contact_person_name; 
    @NotBlank(message = "Email address is mandatory")
    @Size(max = 20, message = "Email address should not exceed 20 characters")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", message = "Invalid email format")
    private String Email_address;
    @NotBlank(message = "Phone number is mandatory")
    @Size(max = 10, message = "Phone number should not exceed 10 digits")    
    private Long Phone_number;
    @NotBlank(message = "Institute type is mandatory")
    private String Institute_type;
    @NotBlank(message = "City is mandatory")
    private String City;
    @NotBlank(message = "Institution size is mandatory")
    private Long Institution_size;
    @NotBlank(message = "Area of interest is mandatory")
    private String Area_of_interest;
    private String Add_info;

    public Academics(Long Id,String Institute_name ,String Contact_person_name, String email_address, Long phone_number, String Institute_type , String City ,Long Institution_size , String area_of_interest, String add_info) {
        this.Id = Id;
        this.Institute_name = Institute_name;
        this.Contact_person_name = Contact_person_name ;
        this.Email_address = email_address;
        this.Phone_number = phone_number;
        this.Institute_type = Institute_type;
        this.City = City;
        this.Institution_size = Institution_size;
        this.Area_of_interest = area_of_interest;
        this.Add_info = add_info;
    }
}