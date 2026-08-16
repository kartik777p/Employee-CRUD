package com.nit.service;

import com.nit.entity.Employee;
import com.nit.models.EmployeeRequestDTO;
import com.nit.models.EmployeeResponseDTO;
import com.nit.models.EmployeeUpdateDTO;

import java.util.List;

public interface IEmployeeService {

    //get all emps
    public List<EmployeeResponseDTO> getAllEmployees();

    //get emp by empId
    public EmployeeResponseDTO getEmployeeById(Long id);

    //save employee
    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO requestDTO);

    //update emp based on empId
    public EmployeeResponseDTO updateEmployeeBasedOnEmployeeId(EmployeeUpdateDTO updateDTO, Long id);

    //delete emp based empId
    public String  deleteEmployeeBasedOnEmployeeId(Long id);
}
