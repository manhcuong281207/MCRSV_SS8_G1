package com.example.doctorservice.controller;

import com.example.doctorservice.models.dto.DoctorRequestDTO;
import com.example.doctorservice.models.dto.DoctorResponseDTO;
import com.example.doctorservice.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    /**
     * GET /api/doctors
     * Lấy danh sách tất cả bác sĩ.
     */
    @GetMapping
    public ResponseEntity<List<DoctorResponseDTO>> getAllDoctors() {
        List<DoctorResponseDTO> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(doctors);
    }

    /**
     * POST /api/doctors
     * Thêm mới một bác sĩ.
     */
    @PostMapping
    public ResponseEntity<DoctorResponseDTO> createDoctor(
            @Valid @RequestBody DoctorRequestDTO requestDTO) {
        DoctorResponseDTO created = doctorService.createDoctor(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
