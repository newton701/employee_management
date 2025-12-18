package ms.controller;

import ms.model.LeaveRequest;
import ms.repository.LeaveRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave")
public class LeaveController {

    private final LeaveRepository repo;

    public LeaveController(LeaveRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    @PreAuthorize("hasRole('EMPLOYEE')")
    public LeaveRequest apply(@RequestBody LeaveRequest req) {
        req.setStatus("PENDING");
        return repo.save(req);
    }

    @GetMapping
    public List<LeaveRequest> getAll() {
        return repo.findAll();
    }
    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('HR')")
    public LeaveRequest approve(@PathVariable Long id) {
        LeaveRequest req = repo.findById(id).orElseThrow();
        req.setStatus("APPROVED");
        return repo.save(req);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}