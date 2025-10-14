package edu.miu.cs.cs489.lesson9.adswebapp.service;

import edu.miu.cs.cs489.lesson9.adswebapp.dto.PatientResponse;
import edu.miu.cs.cs489.lesson9.adswebapp.model.Patient;
import edu.miu.cs.cs489.lesson9.adswebapp.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> getPatientById(Integer id) {
        return patientRepository.findById(id);
    }

    public Optional<Patient> getPatientByPatientNumber(String patientNumber) {
        return patientRepository.findByPatientNumber(patientNumber);
    }

    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public void deletePatient(Integer id) {
        patientRepository.deleteById(id);
    }

    public PatientResponse convertToResponse(Patient patient) {
        return new PatientResponse(
            patient.getPatientId(),
            patient.getPatientNumber(),
            patient.getFirstName(),
            patient.getLastName(),
            patient.getPhoneNumber(),
            patient.getEmail(),
            patient.getDateOfBirth(),
            patient.getPrimaryAddress() != null ? 
                new edu.miu.cs.cs489.lesson9.adswebapp.dto.AddressResponse(
                    patient.getPrimaryAddress().getAddressId(),
                    patient.getPrimaryAddress().getStreet(),
                    patient.getPrimaryAddress().getCity(),
                    patient.getPrimaryAddress().getState(),
                    patient.getPrimaryAddress().getZipCode()
                ) : null
        );
    }
}
