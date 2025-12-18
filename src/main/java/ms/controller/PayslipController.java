package ms.controller;

import ms.model.Payroll;
import ms.repository.PayrollRepository;
import ms.service.PayslipService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payslip")
public class PayslipController {

    private final PayrollRepository payrollRepository;
    private final PayslipService payslipService;

    public PayslipController(PayrollRepository payrollRepository,
                             PayslipService payslipService) {
        this.payrollRepository = payrollRepository;
        this.payslipService = payslipService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
    @GetMapping("/{id}")
    public ResponseEntity<byte[]> downloadPayslip(@PathVariable Long id) throws Exception {

        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));

        byte[] pdf = payslipService.generate(payroll);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=payslip_" + id + ".pdf")
                .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
                .body(pdf);
    }
}

