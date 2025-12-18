package ms.audit;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    @After("@annotation(org.springframework.web.bind.annotation.PostMapping)")
    public void log() {
        String user = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("Action by: " + user);
    }
}

