package edu.miu.cs.cs489.lesson9.adswebapp.config;

import edu.miu.cs.cs489.lesson9.adswebapp.model.*;
import edu.miu.cs.cs489.lesson9.adswebapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DentistRepository dentistRepository;

    @Autowired
    private SurgeryRepository surgeryRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (userRepository.count() > 0) {
            System.out.println("Data already exists. Skipping initialization.");
            return;
        }

        // Create Addresses
        Address address1 = new Address("123 Main St", "Fairfield", "IA", "52556");
        Address address2 = new Address("456 Oak Ave", "Fairfield", "IA", "52557");
        Address address3 = new Address("789 Pine St", "Fairfield", "IA", "52558");

        // Create Surgery first
        Surgery surgery = new Surgery("SURG001", "Fairfield Dental Surgery", address1);
        surgery = surgeryRepository.save(surgery);

        // Create Dentist with User
        User dentistUser = new User();
        dentistUser.setUsername("dentist1");
        dentistUser.setPassword(passwordEncoder.encode("dentist123"));
        dentistUser.setEmail("dr.smith@ads.com");
        dentistUser.setRole(Role.DENTIST);
        dentistUser.setEnabled(true);

        Dentist dentist = new Dentist("DENT001", "John", "Smith", "dr.smith@ads.com", "641-123-4567", address2);
        dentist.setUser(dentistUser);
        dentist = dentistRepository.save(dentist);

        // Create Patient with User
        User patientUser = new User();
        patientUser.setUsername("patient1");
        patientUser.setPassword(passwordEncoder.encode("patient123"));
        patientUser.setEmail("john.doe@email.com");
        patientUser.setRole(Role.PATIENT);
        patientUser.setEnabled(true);

        Patient patient = new Patient("PAT001", "John", "Doe", "john.doe@email.com", "641-987-6543",
                                    LocalDate.of(1990, 5, 15), address3);
        patient.setUser(patientUser);
        patient = patientRepository.save(patient);

        // Create Admin User (no associated entity)
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@ads.com");
        admin.setRole(Role.ADMIN);
        admin.setEnabled(true);
        userRepository.save(admin);

        System.out.println("Data initialization completed!");
        System.out.println("Admin credentials: admin / admin123");
        System.out.println("Dentist credentials: dentist1 / dentist123");
        System.out.println("Patient credentials: patient1 / patient123");
    }
}
