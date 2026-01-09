package com.atakanunlu.SpringDepartmant.dto;

import com.atakanunlu.SpringDepartmant.annotasion.DepartmentSalaryValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {

    private Long id;
    @NotBlank(message = "title boş olamaz.")
    @Size(min = 2 , max = 20 , message = "title ınız [2,20] kelimeden oluşmalı")
    private String title;

    @AssertTrue(message = "Her zaman aktif olmalı.")
    @JsonProperty("isActive")
    private boolean isActive;

    @PastOrPresent(message = "Gelecek tarih olamaz.")
    private LocalDate createdAt;

    @NotNull(message = "maaş girilmeli")
    @Min(value = 28075 ,message = "maaş en az asgari ücret olmalı.")
    @DepartmentSalaryValidation
    private Double salary;

}
