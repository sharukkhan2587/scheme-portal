package com.saruk.schemeportal;

import jakarta.persistence.*;

@Entity
public class SchemeApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicationId;

    private String name;
    private String email;
    private String schemeName;

    // NEW FIELDS
    private String phone;
    private String aadhaar;
    private String address;

    private String photoPath;
    private String signaturePath;

    private String status = "Pending";

    public SchemeApplication() {}

    public SchemeApplication(String name, String email, String schemeName) {
        this.name = name;
        this.email = email;
        this.schemeName = schemeName;
        this.status = "Pending";
    }

    // GETTERS

    public Long getId() {
        return id;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getSchemeName() {
        return schemeName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAadhaar() {
        return aadhaar;
    }

    public String getAddress() {
        return address;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public String getSignaturePath() {
        return signaturePath;
    }

    public String getStatus() {
        return status;
    }

    // SETTERS

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSchemeName(String schemeName) {
        this.schemeName = schemeName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAadhaar(String aadhaar) {
        this.aadhaar = aadhaar;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public void setSignaturePath(String signaturePath) {
        this.signaturePath = signaturePath;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}