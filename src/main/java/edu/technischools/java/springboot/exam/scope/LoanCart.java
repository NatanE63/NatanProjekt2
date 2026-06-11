package edu.technischools.java.springboot.exam.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
