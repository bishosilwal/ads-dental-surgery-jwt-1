package edu.miu.cs.cs489.lesson9.adswebapp.repository;

import edu.miu.cs.cs489.lesson9.adswebapp.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {
    
    Optional<Patient> findByPatientNumber(String patientNumber);
    
    Optional<Patient> findByEmail(String email);
    
    Boolean existsByPatientNumber(String patientNumber);
    
    Boolean existsByEmail(String email);
}
