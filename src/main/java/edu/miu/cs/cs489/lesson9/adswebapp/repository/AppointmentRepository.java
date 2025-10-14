package edu.miu.cs.cs489.lesson9.adswebapp.repository;

import edu.miu.cs.cs489.lesson9.adswebapp.model.Appointment;
import edu.miu.cs.cs489.lesson9.adswebapp.model.Dentist;
import edu.miu.cs.cs489.lesson9.adswebapp.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    
    List<Appointment> findByDentist(Dentist dentist);
    
    List<Appointment> findByPatient(Patient patient);
    
    List<Appointment> findByAppointmentDateTimeBetween(LocalDateTime start, LocalDateTime end);
    
    List<Appointment> findByDentistAndAppointmentDateTimeBetween(Dentist dentist, LocalDateTime start, LocalDateTime end);
    
    List<Appointment> findByPatientAndAppointmentDateTimeBetween(Patient patient, LocalDateTime start, LocalDateTime end);
}
