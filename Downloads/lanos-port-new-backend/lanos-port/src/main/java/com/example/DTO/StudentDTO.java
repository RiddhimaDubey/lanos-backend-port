package com.example.DTO;

public class StudentDTO {
    private Long Id;
    private String Student_name;
    private String Email_address;
    private Long Phone_number;
    private String Educational_qualification;
    private String Course;
    private Long Year_of_passing;
    private String Area_of_interest;
    private String Add_info;

    public StudentDTO() {
    }

    public StudentDTO(Long Id, String Student_name, String Email_address, Long Phone_number, String Educational_qualification, String Course, Long Year_of_passing, String Area_of_interest, String Add_info) {
        this.Id = Id;
        this.Student_name = Student_name;
        this.Email_address = Email_address;
        this.Phone_number = Phone_number;
        this.Educational_qualification = Educational_qualification;
        this.Course = Course;
        this.Year_of_passing = Year_of_passing;
        this.Area_of_interest = Area_of_interest;
        this.Add_info = Add_info;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        this.Id = id;
    }

    public String getStudent_name() {
        return Student_name;
    }

    public void setStudent_name(String student_name) {
        this.Student_name = student_name;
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

    public String getEducational_qualification() {
        return Educational_qualification;
    }

    public void setEducational_qualification(String educational_qualification) {
        this.Educational_qualification = educational_qualification;
    }

    public String getCourse() {
        return Course;
    }

    public void setCourse(String course) {
        this.Course = course;
    }

    public Long getYear_of_passing() {
        return Year_of_passing;
    }

    public void setYear_of_passing(Long year_of_passing) {
        this.Year_of_passing = year_of_passing;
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
