package edu.technischools.java.springboot.exam.config;

public class ISBNValidator {

  public boolean validate(String isbn) {
    if (isbn == null) return false;
    String digits = isbn.replace("-", "").replace(" ", "");
    return digits.length() == 10 || digits.length() == 13;
  }
}
