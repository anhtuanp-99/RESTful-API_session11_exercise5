package com.tuan.hospital.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PatientCreateDto {

    @NotBlank(message = "Họ tên không được để trống")
    private String name;

    @Min(value = 0, message = "Tuổi phải >= 0")
    private Integer age;

    @Column(length = 20)
    private String phone;
}
