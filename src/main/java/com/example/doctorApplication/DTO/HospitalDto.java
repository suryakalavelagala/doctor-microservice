package com.example.doctorApplication.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class HospitalDto {
	private Integer hospitalId;
    private String hospitalName;
    public Integer getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getHospitalSpeciality() {
		return hospitalSpeciality;
	}
	public void setHospitalSpeciality(String hospitalSpeciality) {
		this.hospitalSpeciality = hospitalSpeciality;
	}
	public HospitalDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HospitalDto(Integer hospitalId, String hospitalName, String hospitalSpeciality) {
		super();
		this.hospitalId = hospitalId;
		this.hospitalName = hospitalName;
		this.hospitalSpeciality = hospitalSpeciality;
	}
	private String hospitalSpeciality;

}
