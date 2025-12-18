package ms.controller;

import ms.model.Attendance;
import ms.repository.AttendanceRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@PreAuthorize("hasAnyRole('HR','ADMIN')")
public class AttendanceController {

    private final AttendanceRepository repo;

    public AttendanceController(AttendanceRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Attendance mark(@RequestBody Attendance attendance) {
        return repo.save(attendance);
    }
    @GetMapping
    public List<Attendance> getAll() {
        return repo.findAll();
    }


    @GetMapping("/{empId}")
    public List<Attendance> get(@PathVariable Long empId) {
        return repo.findByEmployeeId(empId);
    }
}

