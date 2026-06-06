package springboot.hrmsystem.service;

import springboot.hrmsystem.model.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    List<EmployeeResponse> getAllEmployees();
}
