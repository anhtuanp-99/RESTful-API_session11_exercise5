package com.tuan.hospital.service.impl;

import com.tuan.hospital.dto.request.PatientCreateDto;
import com.tuan.hospital.model.Patient;
import com.tuan.hospital.repository.PatientRepository;
import com.tuan.hospital.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    @Transactional
    public Patient addPatient(PatientCreateDto dto) {

        log.info("Đang thêm bệnh nhân mới: {}", dto.getName());

        if (dto.getAge() > 120) {
            log.warn("Bệnh nhân '{}' có tuổi quá cao: {}", dto.getName(), dto.getAge());
        }

        Patient patient = Patient.builder()
                .name(dto.getName())
                .age(dto.getAge())
                .phone(dto.getPhone())
                .build();

        Patient saved = patientRepository.save(patient);

        log.info("Đã thêm bệnh nhân thành công, ID: {}", saved.getId());

        return saved;
    }
}
