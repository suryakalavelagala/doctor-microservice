package com.example.doctorApplication.DTO;

public class DoctorDto {

    private Integer doctorId;
    private String doctorName;
    private int doctorAge;
    private String doctorSpeciality;

    // No-Argument Constructor
    public DoctorDto() {

    }

    // Parameterized Constructor
    public DoctorDto(Integer doctorId, String doctorName, int doctorAge, String doctorSpeciality) {
        super();
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.doctorAge = doctorAge;
        this.doctorSpeciality = doctorSpeciality;
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public int getDoctorAge() {
        return doctorAge;
    }

    public void setDoctorAge(int doctorAge) {
        this.doctorAge = doctorAge;
    }

    public String getDoctorSpeciality() {
        return doctorSpeciality;
    }

    public void setDoctorSpeciality(String doctorSpeciality) {
        this.doctorSpeciality = doctorSpeciality;
    }
    System.out.println("DoctorDto [doctorId=" + doctorId + ", doctorName=" + doctorName + ", doctorAge=" + doctorAge
                + ", doctorSpeciality=" + doctorSpeciality + "]");}