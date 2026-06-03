package employee_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee_management.dto.EmployeeRequest;
import employee_management.dto.EmployeeResponse;
import employee_management.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeService employeeService;

	@PostMapping
	public EmployeeResponse create(@Valid @RequestBody EmployeeRequest request) {

		return employeeService.create(request);
	}

	@GetMapping
	public List<EmployeeResponse> getAll() {

		return employeeService.getAll();
	}

	@GetMapping("/{id}")
	public EmployeeResponse getById(@PathVariable Long id) {

		return employeeService.getById(id);
	}

	@PutMapping("/{id}")
	public EmployeeResponse update(@PathVariable Long id, @Valid @RequestBody EmployeeRequest request) {

		return employeeService.update(id, request);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {

		employeeService.delete(id);
	}
}
