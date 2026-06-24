package com.example.doctorApplication.doctorEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "doctors")
public class doctorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer doctorId;
	
	@NotBlank
	@Size(
			min = 3, 
			max = 50, 
			message = "please enter min 3 "
					+ "characters and maximum 50 characters")
	private String doctorName;
	@Min(25)
	@Max(60)
	private int doctorAge;

	private int doctorSalary;
	
	
	
	@NotBlank
	private String doctorSpeciality;
	private int hospitalId;
	public doctorEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public doctorEntity(Integer doctorId,
			@NotBlank @Size(min = 3, max = 50, message = "please enter min 3 characters and maximum 50 characters") String doctorName,
			@Min(25) @Max(60) int doctorAge, int doctorSalary, @NotBlank String doctorSpeciality, int hospitalId) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.doctorAge = doctorAge;
		this.doctorSalary = doctorSalary;
		this.doctorSpeciality = doctorSpeciality;
		this.hospitalId = hospitalId;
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
	public int getDoctorSalary() {
		return doctorSalary;
	}
	public void setDoctorSalary(int doctorSalary) {
		this.doctorSalary = doctorSalary;
	}
	public String getDoctorSpeciality() {
		return doctorSpeciality;
	}
	public void setDoctorSpeciality(String doctorSpeciality) {
		this.doctorSpeciality = doctorSpeciality;
	}
	public int getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}
	
	
}
	