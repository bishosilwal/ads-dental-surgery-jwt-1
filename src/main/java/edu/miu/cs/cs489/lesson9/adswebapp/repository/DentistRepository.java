package edu.miu.cs.cs489.lesson9.adswebapp.repository;

import edu.miu.cs.cs489.lesson9.adswebapp.model.Dentist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DentistRepository extends JpaRepository<Dentist, Integer> {
    
    Optional<Dentist> findByDentistNumber(String dentistNumber);
    
    Optional<Dentist> findByEmail(String email);
    
    Boolean existsByDentistNumber(String dentistNumber);
    
    Boolean existsByEmail(String email);
}
