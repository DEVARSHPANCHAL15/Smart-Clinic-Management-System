
package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import com.project.back_end.repo.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<String> getAvailableTimeSlots(Long doctorId, LocalDate date) {
        Optional<Doctor> doctorOptional = doctorRepository.findById(doctorId);

        if (doctorOptional.isEmpty()) {
            return List.of();
        }

        return doctorOptional.get().getAvailableTimes();
    }

    public Map<String, Object> validateDoctorLogin(String email, String password) {
        Map<String, Object> response = new HashMap<>();

        Optional<Doctor> doctorOptional = doctorRepository.findByEmail(email);

        if (doctorOptional.isPresent()
                && passwordEncoder.matches(password, doctorOptional.get().getPassword())) {

            response.put("success", true);
            response.put("message", "Doctor login successful");
            response.put("doctor", doctorOptional.get());

        } else {
            response.put("success", false);
            response.put("message", "Invalid email or password");
        }

        return response;
    }

    public List<Doctor> getAvailableDoctors(String speciality, LocalDate date,
                                           java.time.LocalTime time) {
        List<Doctor> doctors = doctorRepository.findBySpecializationIgnoreCase(speciality);

        if (time == null) {
            return doctors;
        }

        return doctors.stream()
                .filter(doctor -> doctor.getAvailableTimes() != null
                        && doctor.getAvailableTimes().contains(time.toString()))
                .toList();
    }
}
