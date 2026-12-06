
package com.project.back_end.services;

import com.project.back_end.models.Appointment;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    @PersistenceContext
    private EntityManager entityManager;

    // Book and save a new appointment
    @Transactional
    public Appointment bookAppointment(Appointment appointment) {

        if (appointment == null) {
            throw new IllegalArgumentException(
                "Appointment cannot be null"
            );
        }

        if (appointment.getDoctor() == null ||
            appointment.getPatient() == null) {
            throw new IllegalArgumentException(
                "Doctor and Patient are required"
            );
        }

        if (appointment.getAppointmentTime() == null) {
            throw new IllegalArgumentException(
                "Appointment time is required"
            );
        }

        entityManager.persist(appointment);

        return appointment;
    }

    // Retrieve all appointments for a doctor on a specific date
    @Transactional
    public List<Appointment> getAppointmentsForDoctorOnDate(
            Long doctorId, LocalDate date) {

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();

        return entityManager.createQuery(
                "SELECT a FROM Appointment a " +
                "WHERE a.doctor.doctorId = :doctorId " +
                "AND a.appointmentTime >= :startOfDay " +
                "AND a.appointmentTime < :endOfDay " +
                "ORDER BY a.appointmentTime",
                Appointment.class)
            .setParameter("doctorId", doctorId)
            .setParameter("startOfDay", startOfDay)
            .setParameter("endOfDay", endOfDay)
            .getResultList();
    }
}
