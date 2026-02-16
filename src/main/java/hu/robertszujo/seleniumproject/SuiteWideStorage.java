package hu.robertszujo.seleniumproject;

import com.aventstack.extentreports.ExtentReports;
import hu.robertszujo.seleniumproject.models.LoanCalculatorModel;

import java.util.Map;

public class SuiteWideStorage {

    protected static ExtentReports testReport;
    protected static Map<String, LoanCalculatorModel> allLoanCalculatortestdata;
}
