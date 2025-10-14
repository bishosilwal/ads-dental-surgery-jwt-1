package edu.miu.cs.cs489.lesson9.adswebapp.repository;

import edu.miu.cs.cs489.lesson9.adswebapp.model.Surgery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SurgeryRepository extends JpaRepository<Surgery, Integer> {
    
    Optional<Surgery> findBySurgeryNumber(String surgeryNumber);
    
    Boolean existsBySurgeryNumber(String surgeryNumber);
}
