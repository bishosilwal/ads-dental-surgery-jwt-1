package edu.miu.cs.cs489.lesson9.adswebapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "surgeries")
public class Surgery {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer surgeryId;
    
    @NotBlank(message = "Surgery Number is required")
    @Column(unique = true, nullable = false)
    private String surgeryNumber;
    
    @NotBlank(message = "Surgery Name is required")
    private String surgeryName;
    
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "address_id", unique = true, nullable = true)
    private Address address;
    
    @OneToMany(mappedBy = "surgery")
    private List<Appointment> appointments;
    
    public Surgery(String surgeryNumber, String surgeryName, Address address) {
        this.surgeryNumber = surgeryNumber;
        this.surgeryName = surgeryName;
        this.address = address;
    }
}
