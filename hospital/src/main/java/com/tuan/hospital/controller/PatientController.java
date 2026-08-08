package com.tuan.hospital.controller;

import com.tuan.hospital.dto.request.PatientCreateDto;
import com.tuan.hospital.model.Patient;
import com.tuan.hospital.service.PatientService;
import com.tuan.hospital.service.TestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/test")
@RequiredArgsConstructor
@Slf4j
public class PatientController {

    private final PatientService patientService;
    private final TestService testService;

    /**
     * Endpoint gây lỗi chia cho 0 để test GlobalExceptionHandler + Logging.
     */
    @GetMapping("/error/{number}")
    public String testError(@PathVariable int number) {
        // Ghi log trước khi gây lỗi
        log.info("Nhận request test error với number: {}", number);
        int result = 100 / number; // Nếu number = 0 → ArithmeticException
        return "Kết quả: " + result;
    }

    @GetMapping("/log")
    public String testLog() {
        log.info(">>> Controller: Nhận request test log (INFO)");
        log.warn(">>> Controller: Cảnh báo test (WARN)");
        log.error(">>> Controller: Lỗi test (ERROR)");

        testService.testLogService();

        return "Check logs!";
    }

    @GetMapping("/error")
    public String testError() {
        try {
            int result = 100 / 0;
            return "Kết quả: " + result;
        } catch (Exception e) {
            log.error(">>> Controller: Lỗi chia cho 0", e);
            throw e;
        }
    }

    @PostMapping
    public ResponseEntity<Patient> addPatient(
            @Valid @RequestBody PatientCreateDto dto ) {
        log.info("Nhận request thêm bệnh nhân: {}", dto.getName());

        Patient saved = patientService.addPatient(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(saved);
    }
}
