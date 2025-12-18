package ms.controller;

import ms.model.TaxSlab;
import ms.repository.TaxSlabRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tax")
public class TaxSlabController {

    private final TaxSlabRepository repo;

    public TaxSlabController(TaxSlabRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public TaxSlab create(@RequestBody TaxSlab slab) {
        return repo.save(slab);
    }

    @GetMapping
    public List<TaxSlab> getAll() {
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
