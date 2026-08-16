package com.nit.models;

import com.nit.entity.DepartmentType;

import java.io.Serializable;
import java.time.LocalDateTime;

public record EmployeeResponseDTO(
        Long id,
        String firstName,
        String lastName,
        Integer age,
        String email,
        DepartmentType department,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    )implements Serializable {
}
