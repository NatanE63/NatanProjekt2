package edu.technischools.java.springboot.exam.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/*
 * [ZADANIE 9 – 2 pkt]
 *
 * Logger zdarzeń tworzony na żądanie – każdy komponent który go wstrzyknie
 * powinien dostać WŁASNĄ, niezależną instancję (własna lista wpisów).
 *
 * Uzupełnij adnotacje tak, żeby Spring:
 *   - zarejestrował tę klasę jako serwis (komponent)
 *   - tworzył nową instancję przy KAŻDYM wstrzyknięciu / pobraniu z kontekstu
 *
 */
@Component
@Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class AuditLogger {

  private final List<String> entries = new ArrayList<>();
  private final String createdAt = LocalDateTime.now().toString();

  public void log(String event) {
    entries.add("[" + LocalDateTime.now() + "] " + event);
  }

  public List<String> getEntries() {
    return List.copyOf(entries);
  }

  public String instanceId() {
    return "@" + Integer.toHexString(System.identityHashCode(this));
  }

  public String getCreatedAt() {
    return createdAt;
  }
}

