package springboot.hrmsystem.service.impl;

import org.springframework.stereotype.Service;
import springboot.hrmsystem.model.dto.response.EmployeeResponse;
import springboot.hrmsystem.model.entity.Employee;
import springboot.hrmsystem.repository.EmployeeRepository;
import springboot.hrmsystem.service.EmployeeService;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        List<Employee> mockEmployees = Arrays.asList(
                Employee.builder().id(1L).fullName("Nguyễn Công Hưởng").salary(5000.0).build(),
                Employee.builder().id(2L).fullName("Phạm Tuấn Bình").salary(5000.0).build(),
                Employee.builder().id(3L).fullName("Nguyễn Văn A").salary(3000.0).build()
        );

        return mockEmployees.stream()
                .map(emp -> EmployeeResponse.builder()
                        .id(emp.getId())
                        .fullName(emp.getFullName())
                        .salary(emp.getSalary())
                        .build())
                .collect(Collectors.toList());
    }
}
