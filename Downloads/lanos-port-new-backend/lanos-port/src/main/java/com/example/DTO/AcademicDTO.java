package com.example.DTO;

public class AcademicDTO {
    private Long Id;
    private String Institute_name;
    private String Contact_person_name; 
    private String Email_address;
    private Long Phone_number;
    private String Institute_type;
    private String City;
    private Long Institution_size;
    private String Area_of_interest;
    private String Add_info;

    public AcademicDTO() {
    }

    public AcademicDTO(Long Id, String Institute_name, String Contact_person_name, String Email_address, Long Phone_number, String Institute_type, String City, Long Institution_size, String Area_of_interest, String Add_info) {
        this.Id = Id;
        this.Institute_name = Institute_name;
        this.Contact_person_name = Contact_person_name;
        this.Email_address = Email_address;
        this.Phone_number = Phone_number;
        this.Institute_type = Institute_type;
        this.City = City;
        this.Institution_size = Institution_size;
        this.Area_of_interest = Area_of_interest;
        this.Add_info = Add_info;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        this.Id = id;
    }

    public String getInstitute_name() {
        return Institute_name;
    }

    public void setInstitute_name(String institute_name) {
        this.Institute_name = institute_name;
    }

    public String getContact_person_name() {
        return Contact_person_name;
    }

    public void setContact_person_name(String contact_person_name) {
        this.Contact_person_name = contact_person_name;
    }

    public String getEmail_address() {
        return Email_address;
    }

    public void setEmail_address(String email_address) {
        this.Email_address = email_address;
    }

    public Long getPhone_number() {
        return Phone_number;
    }

    public void setPhone_number(Long phone_number) {
        this.Phone_number = phone_number;
    }

    public String getInstitute_type() {
        return Institute_type;
    }

    public void setInstitute_type(String institute_type) {
        this.Institute_type = institute_type;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        this.City = city;
    }

    public Long getInstitution_size() {
        return Institution_size;
    }

    public void setInstitution_size(Long institution_size) {
        this.Institution_size = institution_size;
    }

    public String getArea_of_interest() {
        return Area_of_interest;
    }

    public void setArea_of_interest(String area_of_interest) {
        this.Area_of_interest = area_of_interest;
    }

    public String getAdd_info() {
        return Add_info;
    }

    public void setAdd_info(String add_info) {
        this.Add_info = add_info;
    }
}
