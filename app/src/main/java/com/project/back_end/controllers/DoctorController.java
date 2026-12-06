
package com.project.back_end.controllers;

import com.project.back_end.services.DoctorService;
import com.project.back_end.services.TokenService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;
    private final TokenService tokenService;

    public DoctorController(
            DoctorService doctorService,
            TokenService tokenService) {
        this.doctorService = doctorService;
        this.tokenService = tokenService;
    }

    @GetMapping("/availability")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(
            @RequestHeader("Authorization") String authorization,
            @RequestParam String speciality,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
            LocalTime time) {

        Map<String, Object> response = new HashMap<>();

        String token = authorization.replace("Bearer ", "");

        if (!tokenService.validateToken(token)) {
            response.put("success", false);
            response.put("message", "Invalid or expired authentication token");

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }

        try {
            var doctors = doctorService.getAvailableDoctors(
                    speciality, date, time);

            response.put("success", true);
            response.put("message", "Doctor availability retrieved successfully");
            response.put("doctors", doctors);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Unable to retrieve doctor availability");

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }
}
