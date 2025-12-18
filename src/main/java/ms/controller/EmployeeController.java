package ms.controller;

import ms.model.Employee;
import ms.service.EmployeeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
//@CrossOrigin
public class EmployeeController {

    private final EmployeeService service;
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping (consumes = "application/json",
    produces = "application/json")

    //@PreAuthorize("hasRole('admin')")
    public Employee create(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }
    @GetMapping
    public List<Employee> getAll() {
        return service.getAllEmployees();
    }
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id,@RequestBody Employee employee) {
        return service.updateEmployee(id,employee);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteEmployee(id);
    }


}
