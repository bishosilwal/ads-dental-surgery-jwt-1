package edu.miu.cs.cs489.lesson9.adswebapp.service;

import edu.miu.cs.cs489.lesson9.adswebapp.dto.DentistResponse;
import edu.miu.cs.cs489.lesson9.adswebapp.model.Dentist;
import edu.miu.cs.cs489.lesson9.adswebapp.repository.DentistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DentistService {

    @Autowired
    private DentistRepository dentistRepository;

    public List<Dentist> getAllDentists() {
        return dentistRepository.findAll();
    }

    public Optional<Dentist> getDentistById(Integer id) {
        return dentistRepository.findById(id);
    }

    public Optional<Dentist> getDentistByDentistNumber(String dentistNumber) {
        return dentistRepository.findByDentistNumber(dentistNumber);
    }

    public Dentist saveDentist(Dentist dentist) {
        return dentistRepository.save(dentist);
    }

    public void deleteDentist(Integer id) {
        dentistRepository.deleteById(id);
    }

    public DentistResponse convertToResponse(Dentist dentist) {
        return new DentistResponse(
            dentist.getDentistId(),
            dentist.getDentistNumber(),
            dentist.getFirstName(),
            dentist.getLastName(),
            dentist.getPhoneNumber(),
            dentist.getEmail(),
            dentist.getAddress() != null ? 
                new edu.miu.cs.cs489.lesson9.adswebapp.dto.AddressResponse(
                    dentist.getAddress().getAddressId(),
                    dentist.getAddress().getStreet(),
                    dentist.getAddress().getCity(),
                    dentist.getAddress().getState(),
                    dentist.getAddress().getZipCode()
                ) : null
        );
    }
}
