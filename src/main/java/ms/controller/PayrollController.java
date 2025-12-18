package ms.controller;
import ms.model.Payroll;
import ms.repository.PayrollRepository;
import ms.service.PayrollService;
import ms.service.PayslipService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {
    private final PayrollService service;
    private final PayrollRepository payrollRepository;
    private final PayslipService payslipService;

    public PayrollController(PayrollService service, PayrollRepository payrollRepository, PayslipService payslipService) {
        this.service = service;
        this.payrollRepository = payrollRepository;
        this.payslipService = payslipService;
    }

    @GetMapping("/payslip/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) throws Exception {
        Payroll payroll = payrollRepository.findById(id).orElseThrow();
        byte[] pdf = payslipService.generate(payroll);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=payslip.pdf")
                .body(pdf);
    }

    @PostMapping
    public Payroll calculate(@RequestBody Payroll payroll) {

        return service.calculatePayroll(payroll);
    }

}
