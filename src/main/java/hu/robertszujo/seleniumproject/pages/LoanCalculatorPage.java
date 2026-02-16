package hu.robertszujo.seleniumproject.pages;

import com.aventstack.extentreports.ExtentTest;
import hu.robertszujo.seleniumproject.utils.ElementActions;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import java.util.List;

public class LoanCalculatorPage extends BasePageObject {

    public LoanCalculatorPage(WebDriver driver, ExtentTest reporter) {
        super(driver, reporter);
    }

    // *** Elements ***

    @FindBy(css = "div[class='content_hitelmaximum']")
    private WebElement calculatorForm;

    @FindBy(xpath = "//input[@id='ingatlan_erteke']")
    private WebElement propertyValueInput;

    @FindBy(xpath = "//input[@id='meletkor']")
    private WebElement ageInput;

    @FindBy(xpath = "//input[@id='mjovedelem']")
    private WebElement householdIncomeInput;

    @FindBy(xpath = "//input[@name='kereso' and @id='egyedul']")
    private WebElement singleEarnerButton;

    @FindBy(xpath = "//input[@name='kereso' and @id='tobben']")
    private WebElement multiEarnerButton;

    @FindBy(xpath = "//input[@id='meglevo_torleszto']")
    private WebElement totalRepaymentsInput;

    @FindBy(xpath = "//input[@id='folyoszamla']")
    private WebElement overDraftCreditLimitInput;

    @FindBy(xpath = "//input[@id='jovairasm']")
    private WebElement monthlyCreditAmountInput;

    @FindBy(xpath = "//input[@id='kedvezmeny_biztositasm']")
    private WebElement repaymentInsuranceCheckBox;

    @FindBy(xpath = "//input[@type='button' and contains(@class,'mennyit_kaphatok')]")
    private WebElement startCalculatingButton;

    @FindBy(css = ".input_error_txt")
    private List<WebElement> inputErrors;


    @FindBy(xpath = "//div[@id='box_1']")
    private WebElement calculatedResultForm10years;

    @FindBy(xpath = "//span[@id='box_1_max_desktop']")
    private WebElement calculatedMaxLoanLabel;

    @FindBy(xpath = "//span[@id='box_1_max_desktop']")
    private WebElement calculatedTHMlabel;


    // *** Element methods ***

    public void waitForCalculatorFormToBeDisplayed() {
        reporter.info("Waiting for calculator form to be displayed");
        ElementActions.waitForElementToBeDisplayed(calculatorForm, driver);
    }

    public void waitForCalculatedResultFormToBeDisplayed() {
        reporter.info("Waiting for calculator form to be displayed");
        ElementActions.waitForElementToBeDisplayed(calculatedResultForm10years, driver);
    }

    public boolean isCalculatorFormDisplayedAfterWaiting() {
        try {
            waitForCalculatorFormToBeDisplayed();
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isCalculatedLoanFormDisplayedAfterWaiting() {
        try {
            waitForCalculatedResultFormToBeDisplayed();
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void errorMessageTextContentEquals(String expectedmsg) {
        String actualmsg = null;

        for (WebElement error : inputErrors) {
            if (error.isDisplayed()) {
                actualmsg = error.getText();
                break;
            }
        }
        if (actualmsg == null) {
            reporter.info("No error message was displayed on the page");
        } else {
            Assert.assertEquals(actualmsg, expectedmsg);
        }
    }

    public Integer getCalculatedMaximumLoanAmount() {
        String actualamount = ElementActions.getElementTextContent(calculatedMaxLoanLabel, driver);
        actualamount = actualamount.replaceAll("[^\\d]", "");
        return Integer.parseInt(actualamount);
    }
    public Double getTHM() {
        String actualamount = ElementActions.getElementTextContent(calculatedTHMlabel, driver);
        actualamount = actualamount.replace(",", ".");
        return Double.parseDouble(actualamount);
    }
    public void ClickCalculate() {

        ElementActions.click(startCalculatingButton,driver);
    }
    public void checkLoanInsuranceCheckbox(){
        ElementActions.click(repaymentInsuranceCheckBox,driver);
    }

    public void setPropertyValue(int value) {
        ElementActions.enterText(propertyValueInput,driver, String.valueOf(value));
    }
    public void setHouseholdIncomeAmount(int value) {
        ElementActions.enterText(householdIncomeInput,driver, String.valueOf(value));
    }
    public void setAge(int age) {

        ElementActions.enterText(ageInput,driver, String.valueOf(age));
    }
    public void setSingleEarner(boolean issingle) {
        if (issingle) {
            ElementActions.click(singleEarnerButton, driver);
        } else
        {
            ElementActions.click(multiEarnerButton, driver);
        }
    }
    public void setRepaymentAmount(int value) {
        ElementActions.enterText(totalRepaymentsInput,driver, String.valueOf(value));
    }
    public void setOverDraftCreditAmount(int value) {
        ElementActions.enterText(overDraftCreditLimitInput,driver, String.valueOf(value));
    }
    public void setMonthlyCreditAmount(int value) {
        ElementActions.enterText(monthlyCreditAmountInput,driver, String.valueOf(value));
    }

}
