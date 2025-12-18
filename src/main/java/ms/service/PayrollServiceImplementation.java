package ms.service;
import ms.model.Payroll;
import ms.repository.PayrollRepository;
import org.springframework.stereotype.Service;

@Service
public class PayrollServiceImplementation implements PayrollService {

    private final PayrollRepository repo;

    public PayrollServiceImplementation(PayrollRepository repo) {
        this.repo = repo;
    }

    @Override
    public Payroll calculatePayroll(Payroll payroll) {

        double hra = payroll.getBasicPay() * 0.2;
        double pf = payroll.getBasicPay() * 0.12;
        double tax = payroll.getBasicPay() * 0.1;

        double net = payroll.getBasicPay() + hra - pf - tax;

        payroll.setHra(hra);
        payroll.setPf(pf);
        payroll.setTax(tax);
        payroll.setNetSalary(net);

        return repo.save(payroll);
    }
}

