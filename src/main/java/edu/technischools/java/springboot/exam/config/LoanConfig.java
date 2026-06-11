package edu.technischools.java.springboot.exam.config;

// Prototype scope — each injection gets a fresh independent instance,
// so loan configurations don't bleed across different loan operations
public class LoanConfig {

  private int maxDays = 14;
  private double penaltyPerDay = 0.5;

  public int getMaxDays() { return maxDays; }
  public double getPenaltyPerDay() { return penaltyPerDay; }
  public void setMaxDays(int maxDays) { this.maxDays = maxDays; }
  public void setPenaltyPerDay(double penaltyPerDay) { this.penaltyPerDay = penaltyPerDay; }
}
