package Page;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.PlatformObjectEntity;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.text.ParseException;

public class verifyCRLockingInDeltaSyncPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    LoginPage loginPage;
    private String strTodayDate;

    public verifyCRLockingInDeltaSyncPage(WebDriver driver) throws Exception {
        super(driver);
        SoftAssert softAssert = new SoftAssert();
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        loginPage = new LoginPage(driver);
    }

    public void clickOnProfileIcon() {
        common.waitUntilElementToBeVisible(profileIcon);
        common.log("Click on Profile icon");
        common.waitForElementToBeClickable(profileIcon, 20).click();
    }

    public void clickOnSettingsOption() {
        common.waitUntilElementToBeVisible(settingsProfile);
        common.log("Click on Settings option");
        common.waitForElementToBeClickable(settingsProfile, 20).click();
    }

    public void clickOnOrganizationMenu() {
        common.waitUntilElementToBeVisible(organizationProfile);
        common.log("Click on Organization menu");
        common.waitForElementToBeClickable(organizationProfile, 20).click();
    }

    public void clickOnDataManagementTab() {
        common.waitUntilElementToBeVisible(dataManagementProfile);
        common.log("Click on Data management tab");
        common.waitForElementToBeClickable(dataManagementProfile, 20).click();
    }

    public void searchForMaterialMaster() {
        common.waitUntilElementToBeVisible(searchProfile);
        common.log("Search Material master on search box");
        common.type(searchProfile, "Material master");
    }

    public void clickOnImportIcon() {
        common.waitUntilElementToBeVisible(importIconProfile);
        common.log("Click on Import icon for Material Master dataset");
        common.waitUntilElementToBeClickable(importIconProfile);
        common.jsClick(importIconProfile);
        //common.waitForElementToBeClickable(importIconProfile, 20).click();
        //common.pause(10);
    }

    public void clickOnNewImportButton() {
        common.waitUntilElementToBeVisible(newImportProfile);
        common.log("Click on New Import button");
        common.waitForElementToBeClickable(newImportProfile, 20).click();
    }

    public void selectManageSyncOption() {
        common.waitUntilElementToBeVisible(manageSyncOptionProfile);
        common.log("Select Manage sync option");
        common.waitForElementToBeClickable(manageSyncOptionProfile, 20).click();
    }

    public void clickDefineScope() {
        common.waitUntilElementToBeVisible(defineScopeProfile);
        common.log("Click on Define scope");
        common.waitForElementToBeClickable(defineScopeProfile, 20).click();
    }

    public void enterSyncName() throws ParseException {
        common.waitUntilElementToBeVisible(nameInputFieldProfile);
        String strTodayDate = common.currentDate();
        String strName = common.generateRandomChars(5);
        common.log("<b>Enter name of sync: " + strName + " " + strTodayDate + "</b>");
        common.type(nameInputFieldProfile, strName + " " + strTodayDate);
    }

    public void clickOnNextButton() throws InterruptedException {
        common.scrollToElement(nextButtonProfile);
        common.log("Click on Next");
        common.waitForElementToBeClickable(nextButtonProfile, 20).click();
    }

    public void handleAutoAppliedFilter() {
        common.waitUntilElementToBeVisible(plantFilterProfile);
        if (common.isElementDisplayed(plantSelectedProfile)) {
            common.log("Remove auto applied filter on define filter page");
            common.waitForElementToBeClickable(plantSelectedProfile, 20).click();
        }
    }

    public void clickOnNextInDefineFilterPage() throws InterruptedException {
        common.log("Click on Next in define filter page");
        common.scrollToElement(nextButtonProfile);
        common.waitForElementToBeClickable(nextButtonProfile, 20).click();
    }

    public void selectSyncNowOption() {
        common.waitUntilElementToBeVisible(syncNowRadioProfile);
        common.log("Click on Sync now radio button");
        common.waitForElementToBeClickable(syncNowRadioProfile, 20).click();
    }

    public void setSyncingDetails() {
        common.log("Click on Syncing details field");
        common.waitForElementToBeClickable(inputSyncingDetailsProfile, 20).click();
        String strDate = common.findElement(todayDateProfile).getText();

        int value = Integer.parseInt(strDate);
        int newValue = value - 1;
        String strNewDate = String.valueOf(newValue);

        if (strNewDate.equals("0")) {
            common.log("Click on previous month icon");
            common.waitForElementToBeClickable(prevMonthIconProfile, 20).click();
            common.waitUntilElementToBeVisible(date28Profile);
            common.log("Select 28th date from last month");
            common.waitForElementToBeClickable(date28Profile, 20).click();
        } else {
            WebElement elePrevDate = driver.findElement(By.xpath("//span[normalize-space()='" + newValue + "']"));
            common.log("Select previous date");
            common.waitForElementToBeClickable(elePrevDate, 20).click();
        }
    }

    public void confirmSync() {
        common.log("Click on Confirm button");
        common.waitForElementToBeClickable(confirmButtonProfile, 20);
        common.jsClick(confirmButtonProfile);
    }

    public void refreshAndRecheckSyncStatus() {
        common.refreshPage();
        common.waitForElementToBeClickable(closeUplodFromFileSideSheet, 30).click();
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(expandSyncProfile);
        common.log("Expand created sync details");
        expandSyncProfile.click();

        for (int counter = 1; counter <= 3; counter++) {
            String[] status = {"Total", "Failed", "Synced"};
            WebElement eleCount = driver.findElement(By.xpath("((//mat-accordion[@class='mat-accordion'])[2]//div//tbody[1]//tr//td[" + counter + "]//p)[1]"));
            common.log("<b>" + status[counter - 1] + " Record: " + eleCount.getText() + "</b>");
        }

        for (int counter = 0; counter <= 10; counter++) {
            common.waitUntilElementToBeVisible(statusOfRecordProfile);
            String strStatus = statusOfRecordProfile.getText();
            common.log("<b>Status of record: " + strStatus + "</b>");
            if (strStatus.equals("COMPLETED") || strStatus.equals("FAILED")) {
                common.log("Status is " + strStatus);
                break;
            } else {
                common.log("Refresh and re-check status");
                common.refreshPage();
                common.waitForLoad(driver);
                common.waitUntilElementToBeVisible(expandSyncProfile);
                common.waitForElementToBeClickable(expandSyncProfile, 20).click();
            }
        }
    }

    public void logSyncTime() throws ParseException {
        String strCurrentTime = common.current_Date_Time();
        common.log("Time of sync record: " + strCurrentTime);
    }

    public void closeImportAndSettingsPage() {
        common.log("Close import page");
        common.waitForElementToBeClickable(closeImportProfile, 20).click();

        common.waitUntilElementToBeVisible(closeSettingsProfile);
        common.log("Close Settings page");
        common.waitUntilElementToBeVisible(closeSettingsProfile);
        common.jsClick(closeSettingsProfile);
    }

    public void clickOnData() {
        common.waitForElementToBeClickable(dataTab, 20);
        common.jsClick(dataTab);
        common.log("Click on data tab");
        common.refreshPage();
    }

    public void editTheRecord() {
        for (int counter = 0; counter < 10; counter++) {
            try {
                common.refreshPage();
                common.pause(20);
                common.waitForElementToBeClickable(recordAtFourth, 40);
                common.jsClick(recordAtFourth);
                common.waitForElementToBeClickable(edit, 40).click();
                break;
            } catch (Exception e) {
                common.log("Attempt " + (counter + 1) + " failed: " + e.getMessage());
            }
        }
    }

    public void fillData() {
        common.waitUntilElementToBeClickable(flowForAutomation);
        common.jsClick(flowForAutomation);
        common.waitUntilElementToBeVisible(saveButtonFilterPopup);
        common.waitUntilElementToBeClickable(saveButtonFilterPopup).click();
        common.log("edit the record");
        common.waitUntilElementToBeInvisible(validationForEditRecord);

    }
    public void verifySoftAssert(SoftAssert softAssert) {
        softAssert.assertEquals(common.waitUntilElementToBeVisible(changeRequestLock).getText(), "An active change request exists for this dataset\n" +
                "As per the dataset settings only one change request can be initiated at a time. Please allow the current request to be completed and try again later.");
        common.waitUntilElementToBeVisible(recordAtFourth);
        common.waitUntilElementToBeClickable(recordAtFourth);
        common.jsClick(recordAtFourth);
    }
}



