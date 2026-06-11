package edu.technischools.java.springboot.exam.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class LibraryConfig {

  @Bean
  public ISBNValidator isbnValidator() {
    return new ISBNValidator();
  }

  // Prototype: each getBean(LoanConfig.class) returns a new independent instance
  // so loan-specific settings (maxDays, penaltyPerDay) are never shared across loans
  @Bean
  @Scope("prototype")
  public LoanConfig loanConfig() {
    return new LoanConfig();
  }
}
