package hu.robertszujo.seleniumproject;

import com.aventstack.extentreports.ExtentTest;
import hu.robertszujo.seleniumproject.constants.TestConstants;
import hu.robertszujo.seleniumproject.constants.TestContextConstants;
import hu.robertszujo.seleniumproject.models.LoanCalculatorModel;
import hu.robertszujo.seleniumproject.pages.LoanCalculatorPage;
import hu.robertszujo.seleniumproject.pages.components.CookiePopup;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LoanCalculatorTests extends BaseTestClass {

    private ExtentTest reporter;

    private LoanCalculatorModel testdata;

    // Page objects
    private LoanCalculatorPage loanCalculatorPage;
    private CookiePopup cookiePopup;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(ITestContext context, ITestResult result) {
        reporter = SuiteWideStorage.testReport.createTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        testdata = TestDataLoader.getTestData(result.getMethod().getMethodName(), SuiteWideStorage.allLoanCalculatortestdata);
        context.setAttribute(TestContextConstants.REPORTER, reporter);
        initializePageObjects();
    }

    public void initializePageObjects() {
        loanCalculatorPage = new LoanCalculatorPage(driver, reporter);
        cookiePopup = new CookiePopup(driver, reporter);
    }

    // *** Tests ***

    @Test(description = "Cookie popup should be displayed after page load")
    public void loadCalculatorPage_cookiePopupShouldBeDisplayed() {
        // Given + When
        driver.get(TestConstants.CALCULATOR_PAGE_URL);

        // Then
        Assertions.assertThat(cookiePopup.isCookiePopupDisplayedAfterWaiting())
                .as("Cookie popup should have displayed after page load")
                .isTrue();
        reporter.pass("Cookie popup was displayed successfully");
    }

    @Test(description = "Cookie popup should disappear after accepting cookies")
    public void acceptCookies_CookiePopupShouldDisappear() {
        //Given
        driver.get(TestConstants.CALCULATOR_PAGE_URL);
        cookiePopup.waitForCookiePopupToBeDisplayed();

        //When
        cookiePopup.clickOnCookieAcceptButton();

        //Then
        Assertions.assertThat(cookiePopup.hasCookiePopupDisappearedAfterWaiting())
                .as("Cookie popup should have disappeared")
                .isTrue();
        reporter.pass("Cookie popup has disappeared successfully");
    }
    
    @Test(description = "Calculator form should be displayed after page load & accepting cookies")
    public void loadPageAndAcceptCookies_CalculatorFormShouldBeDisplayed() {
        //Given + When
        loadPageAndAcceptCookies();
        
        //Then
        loanCalculatorPage.isCalculatorFormDisplayedAfterWaiting();
        reporter.pass("Loan calculator page was displayed successfully");
    }

    @Test(description = "Calculator with valid data should calculate and display form of available loan details")
    public void loanCalculatorFormValid_ShouldCalculateAndDisplayResult() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setPropertyValue(testdata.getPropertyValue());
        loanCalculatorPage.setAge(testdata.getAge());
        loanCalculatorPage.setSingleEarner(testdata.getSingleEarner());
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        loanCalculatorPage.setRepaymentAmount(testdata.getRepayments());
        loanCalculatorPage.setOverDraftCreditAmount(testdata.getOverdraftCreditLimit());
        loanCalculatorPage.ClickCalculate();
        //Then
        loanCalculatorPage.isCalculatedLoanFormDisplayedAfterWaiting();
        reporter.pass("Loan calculator returned the details of the calculation successfully");
    }



    //Error messages at input validation


    @Test(description = "Validation for less than minimum property value")
    public void propertyValueFieldIsSet_InvalidUnderMinimum() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setPropertyValue(testdata.getPropertyValue());
        triggerErrorLabels();
        //Then
        loanCalculatorPage.errorMessageTextContentEquals("Minimum 5 millió forint érékű ingatlan szükséges");
        reporter.pass("Error message correct for property value input validation");
    }

    @Test(description = "Validation for below minimum age")
    public void ageFieldIsSet_ShouldBeAbove18() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setAge(testdata.getAge());
        triggerErrorLabels();
        //Then
        loanCalculatorPage.errorMessageTextContentEquals("Hitelt kizárólag 18. életévüket betöltött személyek igényelhetnek.");
        reporter.pass("Error message correct for less than minimum age value");
    }

    @Test(description = "Validation for above maximum age")
    public void ageFieldIsSet_ShouldBeBelow65() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setAge(testdata.getAge());
        triggerErrorLabels();
        //Then
        loanCalculatorPage.errorMessageTextContentEquals("Sajnos jelenleg nem tudunk kalkulálni, kérjük add meg adataid és visszahívunk.");
        reporter.pass("Error message correct for above maximum age value");
    }

    @Test(description = "Validation for less than minimum household income when single earner is set")
    public void householdIncomeSingleEarnerFieldIsSet_InvalidUnderMinimumAmount() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        triggerErrorLabels();
        //Then
        loanCalculatorPage.errorMessageTextContentEquals("Minimum 193 000 ft jövedelem szükséges");
        reporter.pass("Error message correct for household income single earner input validation");
    }

    @Test(description = "Validation for less than minimum household income when multi earner is set")
    public void householdIncomeMultiEarnerFieldIsSet_InvalidUnderMinimumAmount() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setSingleEarner(testdata.getSingleEarner());
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        triggerErrorLabels();
        //Then
        loanCalculatorPage.errorMessageTextContentEquals("Minimum 290 000 ft jövedelem szükséges");
        reporter.pass("Error message correct for household income multi earner input validation");
    }

    @Test(description = "Validation for repayment ratio more than 50% of income")
    public void repaymentAmountRatioToIncomeBelow500k_ShouldBeMaximum50Percentage() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        loanCalculatorPage.setRepaymentAmount(testdata.getRepayments());
        triggerErrorLabels();
        //Then
        loanCalculatorPage.errorMessageTextContentEquals("A megadott jövedelemhez képest túl nagy a törlesztőrészlet.");
        reporter.pass("Error message correct for repayment ratio to household income above 50%");
    }

    @Test(description = "Validation for repayment ratio more than 60% of income")
    public void repaymentAmountRatioToIncomeAbove500k_ShouldBeMaximum60Percentage() {
        //Given
        loadPageAndAcceptCookies();
        //When
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        loanCalculatorPage.setRepaymentAmount(testdata.getRepayments());
        triggerErrorLabels();
        //Then
        loanCalculatorPage.errorMessageTextContentEquals("A megadott jövedelemhez képest túl nagy a törlesztőrészlet.");
        reporter.pass("Error message correct for repayment ratio to household income above 60%");
    }

    //Validate calculated loan details

    @Test(description = "Increasing property value increases max loan amount")
    public void propertyValueIncreased_ShouldIncreaseMaxLoan() {
        //Given
        loadPageAndAcceptCookies();
        loanCalculatorPage.setPropertyValue(testdata.getPropertyValue());
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        loanCalculatorPage.setAge(testdata.getAge());
        loanCalculatorPage.ClickCalculate();
        var maxloanbefore = loanCalculatorPage.getCalculatedMaximumLoanAmount();
        //When
        loanCalculatorPage.setPropertyValue(testdata.getPropertyValue() + 2000000) ;
        loanCalculatorPage.ClickCalculate();
        var maxloanafter = loanCalculatorPage.getCalculatedMaximumLoanAmount();
        //Then
        Assertions.assertThat(maxloanafter)
                .isLessThan(maxloanbefore);
        reporter.pass("Max loan amount increased by increasing property amount");
    }

    @Test(description = "Increasing household income value increases max loan amount")
    public void householdIncomeIncreased_ShouldIncreaseMaxLoan() {
        //Given
        loadPageAndAcceptCookies();
        loanCalculatorPage.setPropertyValue(testdata.getPropertyValue());
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        loanCalculatorPage.setAge(testdata.getAge());
        loanCalculatorPage.ClickCalculate();
        var maxloanbefore = loanCalculatorPage.getCalculatedMaximumLoanAmount();
        //When
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome()+600000);
        loanCalculatorPage.ClickCalculate();
        var maxloanafter = loanCalculatorPage.getCalculatedMaximumLoanAmount();
        //Then
        Assertions.assertThat(maxloanafter)
                .isLessThan(maxloanbefore);
        reporter.pass("Max loan amount increased by increasing household income");
    }

    @Test(description = "Increasing repayment income value decreases max loan amount")
    public void repaymentIncreased_ShouldDecreaseMaxLoan() {
        //Given
        loadPageAndAcceptCookies();
        loanCalculatorPage.setPropertyValue(testdata.getPropertyValue());
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        loanCalculatorPage.setAge(testdata.getAge());
        loanCalculatorPage.setRepaymentAmount(testdata.getRepayments());
        loanCalculatorPage.ClickCalculate();
        var maxloanbefore = loanCalculatorPage.getCalculatedMaximumLoanAmount();
        //When
        loanCalculatorPage.setRepaymentAmount(testdata.getRepayments() + 40000);
        loanCalculatorPage.ClickCalculate();
        var maxloanafter = loanCalculatorPage.getCalculatedMaximumLoanAmount();
        //Then
        Assertions.assertThat(maxloanbefore)
                .isLessThan(maxloanafter);
        reporter.pass("Max loan amount decreased by increasing monthly repayment");
    }

    @Test(description = "Increasing repayment income value decreases max loan amount")
    public void checkLoanInsuranceCheckbox_ShouldDecreaseTHM() {
        //Given
        loadPageAndAcceptCookies();
        loanCalculatorPage.setPropertyValue(testdata.getPropertyValue());
        loanCalculatorPage.setHouseholdIncomeAmount(testdata.getHouseholdIncome());
        loanCalculatorPage.setAge(testdata.getAge());
        loanCalculatorPage.ClickCalculate();
        var thmbefore = loanCalculatorPage.getTHM();
        //When
        loanCalculatorPage.checkLoanInsuranceCheckbox();
        loanCalculatorPage.ClickCalculate();
        var thmafter = loanCalculatorPage.getTHM();
        //Then
        Assertions.assertThat(thmafter)
                .isLessThan(thmbefore);
        reporter.pass("THM decreased by checking insurance checkbox");
    }

    // *** Helper methods ***
    
    private void loadPageAndAcceptCookies() {
        driver.get(TestConstants.CALCULATOR_PAGE_URL);
        cookiePopup.waitForCookiePopupToBeDisplayed();
        cookiePopup.clickOnCookieAcceptButton();
        cookiePopup.waitForCookiePopupToDisappear();
    }

    private void triggerErrorLabels() {
        actions.sendKeys(Keys.TAB).perform();
    }
}
