package hu.robertszujo.seleniumproject.utils;

import hu.robertszujo.seleniumproject.constants.ElementConstants;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementActions {

    public static void waitForElementToBeDisplayed(WebElement elementToBeDisplayed, WebDriver driver) {
        new WebDriverWait(driver, ElementConstants.MAX_WAIT_DURATION)
                .until(ExpectedConditions.visibilityOf(elementToBeDisplayed));
    }

    public static void waitForElementToDisappear(WebElement elementToDisappear, WebDriver driver) {
        new WebDriverWait(driver, ElementConstants.MAX_WAIT_DURATION)
                .until(ExpectedConditions.invisibilityOf(elementToDisappear));
    }

    public static String getElementTextContent(WebElement elementToRead, WebDriver driver) {
        waitForElementToBeDisplayed(elementToRead,driver);
        return elementToRead.getText();
    }

    public static void click(WebElement element, WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element
        );
        waitForElementToBeDisplayed(element,driver);
        element.click();
    }
    public static void enterText(WebElement element, WebDriver driver, String value) {
        waitForElementToBeDisplayed(element,driver);
        element.clear();
        element.sendKeys(value);
    }

}
