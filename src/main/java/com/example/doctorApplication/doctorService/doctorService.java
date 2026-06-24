package com.example.doctorApplication.doctorService;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.doctorApplication.DTO.DoctorDto;
import com.example.doctorApplication.doctorEntity.doctorEntity;
import com.example.doctorApplication.doctorRepository.doctorRepository;
import org.springframework.web.client.RestTemplate;
import com.example.doctorApplication.DTO.HospitalDto;

@Service
public class doctorService {

    @Autowired
    doctorRepository doctorRepo;

    public String createDoctor(doctorEntity doctorDetails) {
        doctorDetails.setDoctorId(null);

        System.out.println("Before Save ID = " + doctorDetails.getDoctorId());

        doctorRepo.save(doctorDetails);

        return "Doctor Created Successfully";
    }

    public List<doctorEntity> readAllDoctors() {
        return doctorRepo.findAll();
    }

    public ArrayList<Object> readParticularDoctor(Integer id) {

        doctorEntity doctorInfo = doctorRepo.findById(id).get();

        int receivedHospitalID = doctorInfo.getHospitalId();

        RestTemplate template = new RestTemplate();

        HospitalDto hospitalDetails = template.getForEntity(
                "http://localhost:8084/hospital/" + receivedHospitalID,
                HospitalDto.class)
                .getBody();

        ArrayList<Object> allDetails = new ArrayList<>();

        allDetails.add(doctorInfo);
        allDetails.add(hospitalDetails);

        return allDetails;
    
//        DoctorDto dto = new DoctorDto();
//
//        dto.setDoctorId(doctorInfo.getDoctorId());
//        dto.setDoctorName(doctorInfo.getDoctorName());
//        dto.setDoctorAge(doctorInfo.getDoctorAge());
//        dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());
//
//        return dto;d
    	
    }

    public String deleteParticularDoctor(Integer doctorId) {
        doctorRepo.deleteById(doctorId);
        return "Doctor Deleted Successfully";
    }
}