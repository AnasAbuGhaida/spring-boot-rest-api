package ae.gov.dmt.demo.service;

import ae.gov.dmt.demo.entity.Employee;
import ae.gov.dmt.demo.exception.BusinessException;
import ae.gov.dmt.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee save(Employee employee) {
        repository.findByEmail(employee.getEmail())
                .ifPresent(e -> {
                    throw new BusinessException("Email already exists");
                });
        return repository.save(employee);
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }
}
