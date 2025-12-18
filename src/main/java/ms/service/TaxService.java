package ms.service;

import ms.repository.TaxSlabRepository;
import org.springframework.stereotype.Service;

@Service
public class TaxService {

    private final TaxSlabRepository repo;

    public TaxService(TaxSlabRepository repo) {
        this.repo = repo;
    }

    public double calculateTax(double salary) {
        return repo.findAll().stream()
                .filter(s -> salary >= s.getMinIncome() && salary <= s.getMaxIncome())
                .findFirst()
                .map(s -> salary * s.getPercentage() / 100)
                .orElse(0.0);
    }
}
