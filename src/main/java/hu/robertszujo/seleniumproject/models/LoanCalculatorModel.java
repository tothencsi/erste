package hu.robertszujo.seleniumproject.models;

public class LoanCalculatorModel {

    private Integer propertyValue;
    private Integer age;
    private Integer householdIncome;
    private Boolean singleEarner = true;
    private Integer repayments;
    private Integer overdraftCreditLimit;
    private Integer monthlyCreditAmount;

    public LoanCalculatorModel() {
    }

    public Integer getPropertyValue() { return propertyValue; }
    public Integer getAge() { return age; }
    public Integer getHouseholdIncome() { return householdIncome; }
    public Boolean getSingleEarner() { return singleEarner; }
    public Integer getRepayments() { return repayments; }
    public Integer getOverdraftCreditLimit() { return overdraftCreditLimit; }
    public Integer getMonthlyCreditAmount() { return monthlyCreditAmount; }
}
