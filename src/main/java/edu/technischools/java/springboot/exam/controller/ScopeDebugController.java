package edu.technischools.java.springboot.exam.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import edu.technischools.java.springboot.exam.scope.AuditLogger;
import edu.technischools.java.springboot.exam.scope.LoanCart;

import java.util.LinkedHashMap;
import java.util.Map;

/*
 * Gotowy kontroler diagnostyczny – NIE modyfikuj.
 * Używaj go do weryfikacji czy Twoje adnotacje scope działają poprawnie.
 *
 * GET /debug/scope
 *   Zwraca instanceId koszyka sesji i dwóch niezależnych AuditLoggerów.
 *   Oczekiwany wynik po poprawnym uzupełnieniu zadań 8 i 9:
 *     - cart.instanceId: ten sam dla kolejnych żądań w tej samej sesji
 *     - logger1 != logger2 (różne instanceId)
 *     - sameLoggerInstance: false
 */
@RestController
@RequestMapping("/debug")
public class ScopeDebugController {

    private final LoanCart         loanCart;
    private final ApplicationContext ctx;

    public ScopeDebugController(LoanCart loanCart, ApplicationContext ctx) {
        this.loanCart = loanCart;
        this.ctx      = ctx;
    }

    @GetMapping("/scope")
    public ResponseEntity<Map<String, Object>> debugScope() {
        AuditLogger l1 = ctx.getBean(AuditLogger.class);
        AuditLogger l2 = ctx.getBean(AuditLogger.class);
        l1.log("test event");

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("cart.instanceId",    loanCart.instanceId());
        result.put("cart.titles",        loanCart.getTitles());
        result.put("logger1.instanceId", l1.instanceId());
        result.put("logger2.instanceId", l2.instanceId());
        result.put("sameLoggerInstance", l1 == l2);
        result.put("logger1.entries",    l1.getEntries());
        return ResponseEntity.ok(result);
    }
}
