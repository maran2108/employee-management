package employee_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import employee_management.dto.EmployeeRequest;
import employee_management.dto.EmployeeResponse;
import employee_management.entity.Employee;
import employee_management.exception.ResourceNotFoundException;
import employee_management.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

	private final EmployeeRepository repository;

	public EmployeeResponse create(EmployeeRequest request) {

		Employee employee = Employee.builder().name(request.getName()).email(request.getEmail())
				.department(request.getDepartment()).build();

		employee = repository.save(employee);

		return map(employee);
	}

	public List<EmployeeResponse> getAll() {

		return repository.findAll().stream().map(this::map).toList();
	}

	public EmployeeResponse getById(Long id) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		return map(employee);
	}

	public EmployeeResponse update(Long id, EmployeeRequest request) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		employee.setName(request.getName());

		employee.setEmail(request.getEmail());

		employee.setDepartment(request.getDepartment());

		repository.save(employee);

		return map(employee);
	}

	public void delete(Long id) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		repository.delete(employee);
	}

	private EmployeeResponse map(Employee employee) {

		return EmployeeResponse.builder().id(employee.getId()).name(employee.getName()).email(employee.getEmail())
				.department(employee.getDepartment()).build();
	}
}
