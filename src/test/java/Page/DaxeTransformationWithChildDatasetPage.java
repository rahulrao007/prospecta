package Page;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class DaxeTransformationWithChildDatasetPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    CreationOfParentWithChild creationOfParentWithChild;

    public DaxeTransformationWithChildDatasetPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void select_Flow_Transformation_With_child() throws IOException, InterruptedException, Exception {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");
        search.sendKeys(Keys.BACK_SPACE);
        common.jsClick(materialMaster);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.pause(30);
        common.waitUntilElementToBeVisible(daxeChildTransformationFlow);
        common.log("Click on Transformation Child Daxe Flow");
        common.jsClick(daxeChildTransformationFlow);

        common.pause(30);

        common.waitUntilElementToBeVisible(materialTypeOneColumn);
    }

    public void fill_Data_Basis_Of_Daxe_Conditions(SoftAssert softAssert) throws IOException {
        common.log("Inside fill_daxe_data_on_transaction_screen");
        @SuppressWarnings("static-access")
        ArrayList<String> getMaterialType = common.getColumnDataComponentTestData("QAA-TC-736", "Material Type");
        common.pause(30);
        common.log("Select Material Type");
        common.log("Get Material type from Excel: " + getMaterialType.get(0));
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(7);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        common.pause(5);
        String materialTypeValue = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(materialTypeValue);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        // Site
        common.log("Select Site");
        common.waitUntilElementToBeVisible(siteField);
        common.pause(10);
        ArrayList<String> getSiteField = common.getColumnDataComponentTestData("QAA-TC-736", "Site");
        common.findElement(siteField).sendKeys(getSiteField.get(0));
        common.pause(15);
        common.findElement(siteField).sendKeys(Keys.DOWN);
        common.findElement(siteField).sendKeys(Keys.ENTER);
        String getValueOfSite = common.findElement(siteField).getAttribute("value");
        creationOfParentWithChild.setSite(getValueOfSite);
        common.log("Value under Site of Field is " + creationOfParentWithChild.getSite());
        common.pause(30);

        // Status
        common.log("Select Status Indicator");
        common.waitUntilElementToBeVisible(statusInpField);
        common.jsClick(statusInpField);
        common.pause(10);
        ArrayList<String> getStatusField = common.getColumnDataComponentTestData("QAA-TC-736", "Status");
        common.findElement(statusInpField).sendKeys(getStatusField.get(0));
        common.pause(15);
        common.findElement(statusInpField).sendKeys(Keys.DOWN);
        common.findElement(statusInpField).sendKeys(Keys.ENTER);
        String getValueOfStatus = common.findElement(statusInpField).getAttribute("value");
        creationOfParentWithChild.setStatus(getValueOfStatus);
        common.log("Value under Status of Field is " + creationOfParentWithChild.getStatus());
        common.pause(30);

        // Reported On
        common.waitUntilElementToBeVisible(reportedOnField);
        common.fieldClear(reportedOnField, "remove the value from reportedOnField");
        common.pause(10);
        common.jsClick(reportedOnField);
        common.findElementBy(reportedOnField, "Enter value in reported on type field").sendKeys("20/06/2023");
        common.pause(15);
        String getValueOfReportedOn = common.findElement(reportedOnField).getAttribute("value");
        creationOfParentWithChild.setReportedOn(getValueOfReportedOn);
        common.log("Value under reportedOn of Field is: " + creationOfParentWithChild.getReportedOn());

        // Generate Automation number
        common.log("Enter Automation Number");
        String automationNumberValue = common.generateRandomNumber(8);
        common.log("Automation Number value " + automationNumberValue);
        common.findElement(automationNumber).sendKeys(automationNumberValue);
        creationOfParentWithChild.setAutomationNumber(automationNumberValue);
        common.pause(10);
        // submit
        common.log("Click on submit button");
        common.jsClick(submitBtn);
        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display:  " + successStr);
        common.pause(30);

//        common.refreshPage();
//        common.pause(5);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified data tab");

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.pause(10);
        common.findElementBy(searchPlaceHolder,
                "Search new created record: " + creationOfParentWithChild.getAutomationNumber());
        common.type(searchPlaceHolder, creationOfParentWithChild.getAutomationNumber());
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.findElement(applySearch).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);
        String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
        common.log("First value of Material master table: " + strFirstValue);
        creationOfParentWithChild.setGetRecordNumber(strFirstValue);
        common.pause(10);
        View_process_log_changeg(softAssert);

    }

    private void View_process_log_changeg(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        String pLog = null;

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(5);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED");

            common.log("Click on view change");
            common.jsClick(completedViewChangesForInitiator);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);
            common.waitUntilElementToBeVisible(materialTypeBefore);
            // Material type before
            common.log("Verifying Material Type value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(materialTypeBefore).getText(), "",
                    "Before Material Type value  in form " + common.findElement(materialTypeBefore).getText());

            // Material type after
            common.log("Verifying Material Type value shown correct in forms After");
            softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),
                    creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                    "After Material Type value in form " + common.findElement(materialTypeAfter).getText());
            // before Site
            common.log("Verifying Site shown correct in forms Before");
            softAssert.assertEquals(common.findElement(siteBefore).getText(), "",
                    "Before Site in form " + common.findElement(siteBefore).getText());

            // after Site
            common.log("Verifying Site shown correct in forms After");
            softAssert.assertEquals(common.findElement(siteAfter).getText(), creationOfParentWithChild.getSite(),
                    "After Site in form " + common.findElement(siteAfter).getText());
            // before Status
            common.log("Verifying status shown correct in forms Before");
            softAssert.assertEquals(common.findElement(statusBefore).getText(), "",
                    "Before status in form " + common.findElement(statusBefore).getText());

            // after Status
            common.log("Verifying status shown correct in forms After");
            softAssert.assertEquals(common.findElement(statusAfter).getText(), creationOfParentWithChild.getStatus(),
                    "After status in form " + common.findElement(statusAfter).getText());

            // before ReportedOn
            common.log("Verifying reportedOn shown correct in forms Before");
            softAssert.assertEquals(common.findElement(reportedOnBefore).getText(), "",
                    "Before reportedOn in form " + common.findElement(reportedOnBefore).getText());

            // after ReportedOn
            common.log("Verifying reportedOn shown correct in forms After");
            softAssert.assertEquals(common.findElement(reportedOnAfter).getText(),
                    creationOfParentWithChild.getReportedOn(),
                    "After reportedOn in form " + common.findElement(reportedOnAfter).getText());
            common.pause(10);
            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }

    }

    public void verifcation_After_Daxe_Execution_At_Child_Dataset(SoftAssert softAssert) throws IOException {
        common.refreshPage();
        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        common.log("Click on Month Data from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Month Data");
        common.waitUntilElementToBeVisible(calendarMonth);
        common.findElementBy(calendarMonth, "Click on Month Data Tab").click();
        common.pause(10);
        String strAutomationNumber = "00001";
        common.findElementBy(searchPlaceHolder, "Search new created record: " + strAutomationNumber);
        common.type(searchPlaceHolder, strAutomationNumber);
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElement(applySearch).click();
        common.pause(10);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");
        common.waitUntilElementToBeVisible(dashboardFlow);
        common.findElementBy(dashboardFlow, "click on dashboardFlow").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);
        // June month increment data verify
        common.waitUntilElementToBeVisible(juneField);
        common.log("June value verification");
        String juneValueAfterIncrementForRec1 = common.findElement(juneField).getAttribute("value");
        softAssert.assertNotEquals(juneValueAfterIncrementForRec1, creationOfParentWithChild.getJuneRec1());
        common.log("value before daxe execution " + creationOfParentWithChild.getJuneRec1());
        common.log("value after daxe execution (Increment of this particular month(JUNE))---> "
                + juneValueAfterIncrementForRec1);
        common.pause(20);
        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "close summary page").click();
        common.pause(10);

        // second record verification value data for june month
        String strAutomationNumber2 = "00009";
        common.findElementBy(searchPlaceHolder, "Search new created record: " + strAutomationNumber2);
        common.type(searchPlaceHolder, strAutomationNumber2);
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElement(applySearch).click();
        common.pause(10);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");
        common.waitUntilElementToBeVisible(dashboardFlow);
        common.findElementBy(dashboardFlow, "click on dashboardFlow").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);
        // June month increment data verify
        common.waitUntilElementToBeVisible(juneField);
        common.log("June value verification");
        String juneValueAfterIncrementForRec2 = common.findElement(juneField).getAttribute("value");
        softAssert.assertNotEquals(juneValueAfterIncrementForRec2, creationOfParentWithChild.getJuneRec2());
        common.log("value before daxe execution " + creationOfParentWithChild.getJuneRec2());
        common.log("value after daxe execution (Increment of this particular month(JUNE))---> "
                + juneValueAfterIncrementForRec2);
        common.pause(20);
        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "close summary page").click();
        common.pause(10);
        common.pause(10);
        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "click on profile icon").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(signOut);
        common.findElementBy(signOut, "click on signout").click();
        common.pause(10);
    }

    public void verifcation_Before_Daxe_Execution_At_Child_Dataset() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.jsClick(dataTab);

        common.log("Click on Month Data from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Month Data");
        common.waitUntilElementToBeVisible(calendarMonth);
        common.findElementBy(calendarMonth, "Click on Month Data Tab").click();
        common.pause(10);

        // first record verification value data for june month
        String strAutomationNumber = "00001";
        common.findElementBy(searchPlaceHolder, "Search new created record: " + strAutomationNumber);
        common.type(searchPlaceHolder, strAutomationNumber);
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElement(applySearch).click();
        common.pause(10);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on Summary Icon");
        common.waitUntilElementToBeVisible(dashboardFlow);
        common.findElementBy(dashboardFlow, "Click on DashboardFlow").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);
        // June month value before daxe execution for First Record
        common.waitUntilElementToBeVisible(juneField);
        String juneValueAfterIncrementForRecord1 = common.findElement(juneField).getAttribute("value");
        common.pause(10);
        creationOfParentWithChild.setJuneRec1(juneValueAfterIncrementForRecord1);
        common.log("Value under June of Field is for record 1 " + creationOfParentWithChild.getJuneRec1());
        common.pause(10);
        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Close Summary page").click();
        common.pause(10);

        // second record verification value data for june month
        String strAutomationNumber2 = "00009";
        common.findElementBy(searchPlaceHolder, "Search new created record: " + strAutomationNumber2);
        common.type(searchPlaceHolder, strAutomationNumber2);
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.jsClick(applySearch);
        common.pause(10);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on Summary Icon");
        common.waitUntilElementToBeVisible(dashboardFlow);
        common.findElementBy(dashboardFlow, "Click on DashboardFlow").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);

        // June month value before daxe execution for Second Record
        common.waitUntilElementToBeVisible(juneField);
        String juneValueAfterIncrementForRecord2 = common.findElement(juneField).getAttribute("value");
        common.pause(10);
        creationOfParentWithChild.setJuneRec2(juneValueAfterIncrementForRecord2);
        common.log("Value under June of Field is for record 2 " + creationOfParentWithChild.getJuneRec2());
        common.pause(10);
        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Close Summary page").click();
        common.pause(10);
    }
}