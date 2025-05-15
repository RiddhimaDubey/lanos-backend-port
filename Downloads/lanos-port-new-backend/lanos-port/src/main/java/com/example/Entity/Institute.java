package com.example.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Data
@Getter
@Setter
@Entity
@Table(name = "institute")
public class Institute {
    @jakarta.persistence.Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @NotBlank(message = "Id is mandatory")
    private Long id;
    @NotBlank(message = "Institute-Name is mandatory")
    private String instituteName;
    @NotBlank(message = "Contact person name is mandatory")
    private String contactPersonName;
    @NotBlank(message = "Email address is mandatory")   
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", message = "Invalid email format")
    private String emailAddress;
    @NotBlank(message = "Phone number is mandatory")
    @Size(max = 10, message = "Phone number should not exceed 10 digits")
    private Long phoneNumber;
    @NotBlank(message = "Institution type is mandatory")
    private String institutionType;    
    @NotBlank(message= "Area of interest is mandatory")
    private String areaOfInterest;
    private String addInfo;

    public Institute() {
    }

    public Institute(Long id,String instituteName, String contactPersonName, String emailAddress, Long phoneNumber, String institutionType, String areaOfInterest, String addInfo) {
        this.id = id;
        this.instituteName = instituteName;
        this.contactPersonName = contactPersonName;
        this.emailAddress = emailAddress;
        this.phoneNumber = phoneNumber;
        this.institutionType = institutionType;
        this.areaOfInterest = areaOfInterest;
        this.addInfo = addInfo;
    }


}