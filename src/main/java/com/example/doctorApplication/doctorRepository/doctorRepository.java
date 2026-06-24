package com.example.doctorApplication.doctorRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.doctorApplication.doctorEntity.doctorEntity;

@Repository
public interface doctorRepository extends JpaRepository<doctorEntity, Integer>
{

}