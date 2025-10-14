package edu.miu.cs.cs489.lesson9.adswebapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appointments")
public class Appointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer appointmentId;
    
    @NotNull(message = "Appointment Date and Time is required")
    private LocalDateTime appointmentDateTime;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dentist_id", nullable = false)
    private Dentist dentist;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "surgery_id", nullable = false)
    private Surgery surgery;
    
    public Appointment(LocalDateTime appointmentDateTime, Dentist dentist, Patient patient, Surgery surgery) {
        this.appointmentDateTime = appointmentDateTime;
        this.dentist = dentist;
        this.patient = patient;
        this.surgery = surgery;
    }
}
