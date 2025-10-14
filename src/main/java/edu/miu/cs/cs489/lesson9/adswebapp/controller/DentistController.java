package edu.miu.cs.cs489.lesson9.adswebapp.controller;

import edu.miu.cs.cs489.lesson9.adswebapp.dto.DentistResponse;
import edu.miu.cs.cs489.lesson9.adswebapp.model.Dentist;
import edu.miu.cs.cs489.lesson9.adswebapp.service.DentistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/dentist")
@CrossOrigin(origins = "*")
public class DentistController {

    @Autowired
    private DentistService dentistService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('DENTIST')")
    public ResponseEntity<List<Dentist>> getAllDentists() {
        List<Dentist> dentists = dentistService.getAllDentists();
        return ResponseEntity.ok(dentists);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DENTIST')")
    public ResponseEntity<Dentist> getDentistById(@PathVariable Integer id) {
        Optional<Dentist> dentist = dentistService.getDentistById(id);
        return dentist.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/number/{dentistNumber}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DENTIST')")
    public ResponseEntity<DentistResponse> getDentistByDentistNumber(@PathVariable String dentistNumber) {
        Optional<Dentist> dentist = dentistService.getDentistByDentistNumber(dentistNumber);
        return dentist.map(d -> ResponseEntity.ok(dentistService.convertToResponse(d)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Dentist> createDentist(@RequestBody Dentist dentist) {
        Dentist savedDentist = dentistService.saveDentist(dentist);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDentist);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DENTIST')")
    public ResponseEntity<Dentist> updateDentist(@PathVariable Integer id, @RequestBody Dentist dentist) {
        Optional<Dentist> existingDentist = dentistService.getDentistById(id);
        if (existingDentist.isPresent()) {
            dentist.setDentistId(id);
            Dentist updatedDentist = dentistService.saveDentist(dentist);
            return ResponseEntity.ok(updatedDentist);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteDentist(@PathVariable Integer id) {
        Optional<Dentist> dentist = dentistService.getDentistById(id);
        if (dentist.isPresent()) {
            dentistService.deleteDentist(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
