package edu.technischools.java.springboot.exam.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * [ZADANIE 8 – 3 pkt]
 *
 * Koszyk wypożyczeń bieżącej sesji HTTP.
 * Każdy użytkownik (sesja) powinien mieć WŁASNĄ instancję tego beana –
 * niezależną od innych sesji i trwającą przez cały czas trwania sesji.
 *
 * Uzupełnij adnotacje tak, żeby Spring:
 *   - zarejestrował tę klasę jako bean
 *   - tworzył nową instancję dla każdej sesji HTTP
 *
 */
@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class LoanCart {

  private final List<String> titles = new ArrayList<>();

  public void add(String title) {
    titles.add(title);
  }

  public List<String> getTitles() {
    return Collections.unmodifiableList(titles);
  }

  public int size() {
    return titles.size();
  }

  public void clear() {
    titles.clear();
  }

  public String instanceId() {
    return "@" + Integer.toHexString(System.identityHashCode(this));
  }
}
