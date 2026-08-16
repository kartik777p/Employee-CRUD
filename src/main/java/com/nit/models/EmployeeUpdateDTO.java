package com.nit.models;

import com.nit.entity.DepartmentType;

public record EmployeeUpdateDTO(
        String firstName,
        String lastName,
        Integer age,
        String email,
        DepartmentType department
) {
}
