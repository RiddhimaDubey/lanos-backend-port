package com.example.DTO;

public class InstituteDTO {
    private Long id;
    private String instituteName;
    private String contactPersonName;
    private String emailAddress;
    private Long phoneNumber;
    private String institutionType;
    private String areaOfInterest;
    private String addInfo;

    public InstituteDTO() {
    }

    public InstituteDTO(Long id, String instituteName, String contactPersonName, String emailAddress, Long phoneNumber, String institutionType, String areaOfInterest, String addInfo) {
        this.id = id;
        this.instituteName = instituteName;
        this.contactPersonName = contactPersonName;
        this.emailAddress = emailAddress;
        this.phoneNumber = phoneNumber;
        this.institutionType = institutionType;
        this.areaOfInterest = areaOfInterest;
        this.addInfo = addInfo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInstituteName() {
        return instituteName;
    }

    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }

    public String getContactPersonName() {
        return contactPersonName;
    }

    public void setContactPersonName(String contactPersonName) {
        this.contactPersonName = contactPersonName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getInstitutionType() {
        return institutionType;
    }

    public void setInstitutionType(String institutionType) {
        this.institutionType = institutionType;
    }

    public String getAreaOfInterest() {
        return areaOfInterest;
    }

    public void setAreaOfInterest(String areaOfInterest) {
        this.areaOfInterest = areaOfInterest;
    }

    public String getAddInfo() {
        return addInfo;
    }

    public void setAddInfo(String addInfo) {
        this.addInfo = addInfo;
    }
}
