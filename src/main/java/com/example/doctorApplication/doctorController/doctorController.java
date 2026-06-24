package com.example.doctorApplication.doctorController;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.doctorApplication.DTO.DoctorDto;
import com.example.doctorApplication.doctorEntity.doctorEntity;
import com.example.doctorApplication.doctorService.doctorService;

@RestController
@RequestMapping("/doctor")
public class doctorController {

    @Autowired
    doctorService doctorService;

    @PostMapping("/create")
    public String recieveData(@RequestBody doctorEntity doctorDetails) {

        System.out.println(doctorDetails.getDoctorId());
        System.out.println(doctorDetails.getDoctorName());
        System.out.println(doctorDetails.getDoctorAge());
        System.out.println(doctorDetails.getDoctorSpeciality());
        System.out.println(doctorDetails.getDoctorSalary());

        return doctorService.createDoctor(doctorDetails);
    }

    @GetMapping("/readall")
    public List<doctorEntity> readAllDoctors() {
        return doctorService.readAllDoctors();
    }

    @GetMapping("/read/{id}")
    public ArrayList<Object> readParticularDoctor(@PathVariable Integer id) {
        return doctorService.readParticularDoctor(id);
    }
    @DeleteMapping("/delete/{doctorId}")
    public String deleteParticularDoctor(@PathVariable Integer doctorId) {
        return doctorService.deleteParticularDoctor(doctorId);
    }
}