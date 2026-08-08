package com.tuan.hospital.service;

import com.tuan.hospital.dto.request.PatientCreateDto;
import com.tuan.hospital.model.Patient;

public interface PatientService {

    Patient addPatient(PatientCreateDto dto);
}
