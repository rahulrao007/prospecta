package Page;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.security.Key;
import java.util.ArrayList;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class Workflow11 extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    public static String automationNumberValue;

    public Workflow11(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
    }

    public void verifyCreationProcessWithSystemTableChanges() throws IOException {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);
        common.jsClick(dataTab);

        common.waitUntilElementToBeVisible(search);
        common.type(search, "MRP Controller Auto Extension");
        common.pause(5);
        common.waitUntilElementToBeVisible(autoExtensionDataset);
        common.findElementBy(autoExtensionDataset, "Click on MRP Controller Auto Extension").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.pause(5);
        common.waitUntilElementToBeVisible(formList);
        common.findElementBy(mrpForm, "Click on MRP Controller option").click();

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(headerData);

        common.waitUntilElementToBeVisible(autChange);
        common.waitUntilElementToBeClickable(autChange);
        @SuppressWarnings("static-access")
        ArrayList<String> sheet = common.getColumnData("Sequential QA (decision + paral", "Aut change");

        common.log("Type Aut change");
        common.log("Get Aut change from Excel: " + sheet.get(0));
        common.type(autChange, sheet.get(0));
        common.pause(5);

        automationNumberValue = common.generateRandomNumber(8);
        common.findElementBy(automationNumberField, "Enter automation number: " + automationNumberValue)
                .sendKeys(automationNumberValue);

        common.pause(5);
        common.log("click on submit button");
        common.jsClick(submitBtn);
        common.pause(40);

//		common.waitUntilElementToBeVisible(successMessageToast);
//		String successStr = common.findElement(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        dataTab.click();
        common.log("Verifying Data tab available");

//		common.log("Refreshing page for visible latest created record");
//		common.refreshPage();

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.pause(10);
        common.type(searchPlaceHolder, automationNumberValue);
        common.pause(5);
        common.log("Search and lick on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(5);
        common.findElement(applySearch).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.jsClick(summaryOption);
        common.log("Select summary option");
        common.pause(5);

        common.jsClick(mrpForm);
        common.log("Select form");
        common.pause(15);

        common.log("Auto change value " + common.findElement(autChange).getAttribute("value"));
        String autChangeValue = common.findElement(autChange).getAttribute("value");
        assertEquals(autChangeValue, sheet.get(0));
        common.pause(10);
    }

    public void verify_change_process_with_System_table_changes() throws IOException {
        common.waitUntilElementToBeVisible(closeIcon);
        common.jsClick(closeIcon);
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(search);
        common.type(search, "MRP Controller Auto Extension");
        common.pause(5);
        common.waitUntilElementToBeVisible(autoExtensionDataset);
        common.findElementBy(autoExtensionDataset, "Click on MRP Controller Auto Extension").click();
        common.pause(10);
        @SuppressWarnings("static-access")
        ArrayList<String> sheet = common.getColumnData("Sequential QA (decision + paral", "Aut change");
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);
        common.findElementBy(edit, "Select Edit option").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(mrpForm);
        common.findElementBy(mrpForm, "Select form").click();
        common.pause(15);
        common.log("Select Aut change");
        common.waitUntilElementToBeVisible(autChange).click();
        common.log("Entered value from Excel is " + sheet.get(0));
        common.findElement(autChange).sendKeys(Keys.META, "a");
        common.findElement(autChange).sendKeys(Keys.CONTROL, "a");
        common.pause(5);
        common.findElement(autChange).sendKeys(Keys.BACK_SPACE);
        common.pause(5);
        common.type(autChange, sheet.get(0));
        common.pause(5);

        common.waitUntilElementToBeVisible(autChange);
        String autChangeValue = autChange.getAttribute("value");
        common.log("Aut Change Value is: " + autChangeValue);

        common.pause(5);
        common.log("click on save button");
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.jsClick(uSaveBtn);
        common.pause(3);

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display:  " + successStr);

        common.waitUntilElementToBeVisible(dataTab);
        common.log("Verifying Data tab available");

        common.log("Refreshing page for visible latest created record");
        common.refreshPage();
        common.pause(15);
        common.refreshPage();
        common.pause(10);

        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, automationNumberValue);
        common.pause(5);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElement(applySearch).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);
        common.jsClick(summaryOption);
        common.log("Select summary option");
        common.pause(5);
        common.jsClick(mrpForm);
        common.pause(15);

        assertEquals(autChangeValue, sheet.get(0));
        common.pause(10);
    }
}
