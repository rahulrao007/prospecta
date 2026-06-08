package Page;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class CheckCRLockingForParentChildInExcelPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    LoginPage loginPage;
    CreationOfParentWithChild creationOfParentWithChild;
    private String string;

    public CheckCRLockingForParentChildInExcelPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        loginPage = new LoginPage(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public String generateRecordWithOneViewFLow() throws Exception {


        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.getUniqueNumber_HHmmssddMMyyyy());

        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(classField, 10);
        ArrayList<String> getclassField = Common.getColumnDataComponentTestData("QAA-TC-560", "Class");
        common.jsClick(classField);
        common.type(classField, getclassField.get(0));
        common.waitUntilElementToBeVisible(classValueSelect);
        common.jsClick(classValueSelect);

        common.waitForElementToBeClickable(classbrand, 10);
        ArrayList<String> getclassbrand = Common.getColumnDataComponentTestData("QAA-TC-560", "Brand");
        common.jsClick(classbrand);
        common.findElement(classbrand).sendKeys(getclassbrand.get(0));

        common.waitForElementToBeClickable(classmodel, 10);
        ArrayList<String> getclassmode = Common.getColumnDataComponentTestData("QAA-TC-560", "Model");
        common.findElement(classmodel).sendKeys(getclassmode.get(0));
        common.pause(20);

        common.waitForElementToBeVisible(childRecordHers, 20).click();
        common.waitForElementToBeVisible(createNewButtonEquipmentMaster, 20).click();

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.waitUntilElementToBeVisible(recordCreationSuccessfully);
        common.waitUntilElementToBeInvisible(recordCreationSuccessfully);
        common.refreshPage();
        return getValueOfAutomationNumber;
    }

    public String getSapNumber()
    {
        common.waitUntilElementToBeVisible(sapNumberField);

        String getValueOfSAPNumber = common.findElement(sapNumberField).getAttribute("value");
        common.log("Value under SAP Number: " + getValueOfSAPNumber);

        common.waitForElementToBeClickable(crossIconS, 30).click();
        return getValueOfSAPNumber;
    }

    public String verifyProcessLog() {
        common.waitForElementToBeClickable(processdropdown, 40);
        common.jsClick(processdropdown);
        common.log("process log open");
        common.waitForElementToBeClickable(completedViewProcessLogViewChanges, 30).click();
        common.log("click on view changes in process logs");
        common.waitForElementToBeClickable(clickOnChildDatasetInProcessLog,30).click();
        String childRecord = common.waitUntilElementToBeVisible(childRecordInLogs).getText();
        common.waitForElementToBeClickable(crossIconViewChangePage,30).click();
        common.waitForElementToBeClickable(closeIconForProcessLog,30).click();
        return childRecord;
    }
    public void saveTheRecord() {
        common.waitForElementToBeClickable(hersFlow,40).click();
        common.waitForElementToBeClickable(uSaveBtn,40).click();

    }
    }


