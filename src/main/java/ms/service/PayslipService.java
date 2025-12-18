package ms.service;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import ms.model.Payroll;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PayslipService {

    public byte[] generate(Payroll payroll) throws Exception {

        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        PdfWriter.getInstance(document, out);
        document.open();

        document.add(new Paragraph("PAYSLIP"));
        document.add(new Paragraph("Employee ID : " + payroll.getEmployeeId()));
        document.add(new Paragraph("Basic Pay  : " + payroll.getBasicPay()));
        document.add(new Paragraph("HRA        : " + payroll.getHra()));
        document.add(new Paragraph("PF         : " + payroll.getPf()));
        document.add(new Paragraph("Tax        : " + payroll.getTax()));
        document.add(new Paragraph("Net Salary : " + payroll.getNetSalary()));

        document.close();

        return out.toByteArray();
    }
}
