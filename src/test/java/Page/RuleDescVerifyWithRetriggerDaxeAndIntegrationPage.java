package Page;

import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

import com.itextpdf.layout.element.Div;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;

import static org.testng.Assert.assertEquals;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RuleDescVerifyWithRetriggerDaxeAndIntegrationPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    CreationOfParentWithChild creationOfParentWithChild;

    public RuleDescVerifyWithRetriggerDaxeAndIntegrationPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void select_Rule_Verify_Flow_At_Initiator() throws IOException, InterruptedException, Exception {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.pause(30);
        common.waitUntilElementToBeVisible(ruleDescriptionFlow);
        common.log("Click on rule description Flow");
        common.jsClick(ruleDescriptionFlow);

        common.pause(30);

        common.waitUntilElementToBeVisible(materialType);
    }

    public void daxe_Failure_Executer(SoftAssert softAssert) throws IOException, InterruptedException {
        common.log("Inside fill_daxe_data_on_transaction_screen");
        @SuppressWarnings("static-access")
        ArrayList<String> getMaterialType = common.getColumnDataComponentTestData("QAA-TC-497", "Material Type");
        common.pause(30);
        common.log("Select Material Type");
        common.jsClick(materialType);
        common.fieldClear(materialType, "Clearing Material type field");
        common.log("Get Material type from Excel: " + getMaterialType.get(0));
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(7);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        common.pause(5);
        String materialTypeValue = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(materialTypeValue);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());
        // material group
        @SuppressWarnings("static-access")
        ArrayList<String> getMaterialGroup = common.getColumnDataComponentTestData("QAA-TC-497", "Material Group");
        common.pause(30);
        common.log("Select Material Group");
        common.log("Get Material Group from Excel: " + getMaterialGroup.get(0));
        common.type(materialGroup, getMaterialGroup.get(0));
        common.pause(10);
        common.findElement(materialGroup).sendKeys(Keys.DOWN);
        common.findElement(materialGroup).sendKeys(Keys.ENTER);
        common.pause(5);
        String materialGroupValue = common.findElement(materialGroup).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(materialGroupValue);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

        // class
        @SuppressWarnings("static-access")
        ArrayList<String> getClassField = common.getColumnDataComponentTestData("QAA-TC-497", "Class");
        common.log("Select Class");
        common.waitUntilElementToBeVisible(classField);
        common.scrollToElement(classField);
        common.jsClick(classField);
        common.jsClick(classField);
        common.log("Select Class");
        common.waitUntilElementToBeVisible(dropValue1);
        common.waitUntilElementToBeVisible(abrasiveBallOption);
        common.jsClick(abrasiveBallOption);
        common.log("class abrasive ball");
        String getClassValue = common.findElement(classField).getAttribute("value");
        creationOfParentWithChild.setMaterialClass(getClassValue);
        common.log("Value under Class Field is " + creationOfParentWithChild.getMaterialClass());

        // color
        @SuppressWarnings("static-access")
        ArrayList<String> getAttColor = common.getColumnDataComponentTestData("QAA-TC-497", "color");
        common.log("Select Class attribute color");
        common.findElement(attColor).click();
        common.log("Get Class attribute color from Excel: " + getAttColor.get(0));
        common.type(attColor, getAttColor.get(0));
        common.pause(10);
        common.findElement(attColor).sendKeys(Keys.DOWN);
        common.findElement(attColor).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttColor = common.findElement(attColor).getAttribute("value");
        creationOfParentWithChild.setAttributeColor(getClassAttColor);
        common.log("Value under Attribute Color Field is " + creationOfParentWithChild.getAttributeColor());

        // length
        @SuppressWarnings("static-access")
        ArrayList<String> getAttLength = common.getColumnDataComponentTestData("QAA-TC-497", "Length");
        common.log("Select Class attribute Length");
        common.findElementBy(attLength, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialTypeValue(getAttLength.get(0));
        common.log("Get Class attribute Length from Excel: " + getAttLength.get(0));
        common.findElement(attLength).sendKeys(getAttLength.get(0));
        common.pause(15);

        // Type
        @SuppressWarnings("static-access")
        ArrayList<String> getAttype = common.getColumnDataComponentTestData("QAA-TC-497", "Type");
        common.log("Select Class attribute type");
        common.findElement(attType).click();
        common.log("Get Class attribute type from Excel: " + getAttype.get(0));
        common.type(attType, getAttype.get(0));
        common.pause(10);
        common.findElement(attType).sendKeys(Keys.DOWN);
        common.findElement(attType).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttType = common.findElement(attType).getAttribute("value");
        creationOfParentWithChild.setAttributeType(getClassAttType);
        common.log("Value under Attribute type Field is " + creationOfParentWithChild.getAttributeType());

        // Automation Number
        common.log("Enter Automation Number");
        String automationNumberValue = common.generateRandomNumber(8);
        common.log("Automation Number value " + automationNumberValue);
        common.findElement(automationNumber).sendKeys(automationNumberValue);
        creationOfParentWithChild.setAutomationNumber(automationNumberValue);
        common.pause(5);

        // Base unit of measure
        common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
        common.fieldClear(basicUnitOfMeasureInputField,"Clearing basic Unit Of Measure Input Field");
        ArrayList<String> getBasicUnitOfMeasureField = common.getColumnDataComponentTestData("QAA-TC-497",
                "Base unit of measure");
        common.findElement(basicUnitOfMeasureInputField).sendKeys(getBasicUnitOfMeasureField.get(0));
        common.pause(10);
        common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        String getValueOfBasicUnitField = common.findElement(basicUnitOfMeasureInputField).getAttribute("value");
        creationOfParentWithChild.setBasicUnitOfMeasure(getValueOfBasicUnitField);
        common.log("Value under Basic Unit of measure Field is " + creationOfParentWithChild.getBasicUnitOfMeasure());
        common.pause(30);

        // Material Description
        common.waitUntilElementToBeVisible(materialDescReviewer);
        common.jsClick(materialDescReviewer);
        common.findElementBy(materialDescReviewer, "Enter value in Material description field").sendKeys("test");
        common.pause(15);

        // price
        common.waitUntilElementToBeVisible(priceField);
        ArrayList<String> getPrice = Common.getColumnDataComponentTestData("QAA-TC-497", "Price");
        common.log("Select Class attribute price");
        common.findElementBy(priceField, "Click on view dropdown icon").click();
        common.log("Get Price Value: " + getPrice.get(0));
        common.findElement(priceField).sendKeys(getPrice.get(0));
        String getPriceValue = common.findElement(priceField).getAttribute("value");
        creationOfParentWithChild.setPrice(getPriceValue);
        common.log("Value under Price is " + getPriceValue);
        common.pause(20);

        // No of GRP slip decimal field
        ArrayList<String> getNoOfGrSlip = common.getColumnDataComponentTestData("QAA-TC-442", "Number of GR slips1");
        creationOfParentWithChild.setNoOfGrSlip(getNoOfGrSlip.get(0));
        common.findElement(numberOfGrSlip).sendKeys(creationOfParentWithChild.getNoOfGrSlip());
        common.log("Get NoGrpSlip decimal number Value: " + getNoOfGrSlip.get(0));
        String getNoOfGrSlipValue = common.findElement(numberOfGrSlip).getAttribute("value");
        common.log("Value under NoOfGrSlip decimal field is " + getNoOfGrSlipValue);
        common.pause(30);

        // submit
        common.log("Click on submit button");
        common.jsClick(submitBtn);
        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display:  " + successStr);
        common.pause(10);
        common.refreshPage();
        common.pause(5);
        common.waitUntilElementToBeVisible(dataTab);
        common.pause(10);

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
        common.pause(10);
        common.findElement(applySearch).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);
        String strFirstValue = common.findElement(firstValueMaterialMaster).getText();

        common.log("First value of Material master table: " + strFirstValue);
        creationOfParentWithChild.setGetRecordNumber(strFirstValue);
        common.pause(10);
        View_process_log_changeg(softAssert);
    }

    private String View_process_log_changeg(SoftAssert softAssert) {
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
            String status = common.findElement(NA_Status).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "N.A");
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
        return pLog;

    }

    public void edit_Role_Description(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "Click on profile icon").click();
        common.waitUntilElementToBeVisible(settingsProfile);
        common.findElementBy(settingsProfile, "Click on Setting button").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(rolesAndPermissionProfile);
        common.findElementBy(rolesAndPermissionProfile, "Click on role and permission button").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(searchRoleAndPermission);
        common.type(searchRoleAndPermission, "497");
        common.pause(10);
        common.waitUntilElementToBeVisible(roleFirstIconValue);
        common.jsClick(roleFirstIconValue);
        common.log("Click on first value action icon");
        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.jsClick(editOption);
        common.pause(20);
        // Role name edit
        common.waitUntilElementToBeVisible(roleName);
        String roleCurrentDescription = roleName.getAttribute("value");
        common.log("roleCurrentDescription " + roleCurrentDescription);
        if (roleCurrentDescription.equals("Role Server 497")) {
            common.pause(40);
            common.fieldClear(roleName, "remove the value from roleName");
            common.pause(10);
            common.waitUntilElementToBeVisible(roleName);
            common.findElementBy(roleName, "Enter value in role description field").sendKeys("Role QA 497");
            common.pause(15);
            common.fieldClear(details, "remove the value from details");
            common.waitUntilElementToBeVisible(details);
            common.waitUntilElementToBeVisible(details);
            common.findElementBy(details, "Enter value in role details  field").sendKeys("Role QA 497");
            common.pause(10);
            common.waitUntilElementToBeVisible(saveButton);
            common.pause(5);
            common.findElementBy(saveButton, "Click on save button after change the role description").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(roleQa);
            common.pause(5);
            common.findElementBy(roleQa, "Verify role description after change the role description");
            common.pause(10);

        } else {
            common.pause(40);
            common.fieldClear(roleName, "remove the value from roleName");
            common.pause(10);
            common.waitUntilElementToBeVisible(roleName);
            common.findElementBy(roleName, "Enter value in role description field").sendKeys("Role Server 497");
            common.pause(15);
            common.fieldClear(details, "remove the value from details");
            common.waitUntilElementToBeVisible(details);
            common.findElementBy(details, "Enter value in role details  field").sendKeys("Role Server 497");
            common.pause(10);
            common.waitUntilElementToBeVisible(saveButton);
            common.pause(5);
            common.findElementBy(saveButton, "Click on save button after change the role description").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(roleServer);
            common.pause(5);
            common.findElementBy(roleServer, "Verify role description after change the role description");
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(closeSettingsProfile);
        common.log("Close Settings page");
        common.jsClick(closeSettingsProfile);
        common.pause(10);

    }

    public void add_Daxe_Correct_Form_On_Flow(SoftAssert softAssert) {
        common.log("Click on Flows");
        common.waitUntilElementToBeVisible(flowTab);
        common.waitUntilElementToBeClickable(flowTab);
        common.jsClick(flowTab);

        if(!createNewFlow.isDisplayed()) {
            common.findElementBy(flowTab, "Click on Flow tab again").click();
        }

        common.waitUntilElementToBeVisible(searchFlows);
        common.type(searchFlows, "Rule Description Flow");
        common.pause(10);
        common.waitUntilElementToBeVisible(ruleDescFlowClick);
        common.pause(5);
        common.jsClick(ruleDescFlowClick);
        common.log("Click on rule description flow");
        common.pause(15);
        common.waitUntilElementToBeVisible(daxeWorkItemModule);
        common.pause(5);
        common.findElementBy(daxeWorkItemModule, "Click on Daxe Workitem module").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(deleteDaxeIcon);
        common.pause(5);
        common.findElementBy(deleteDaxeIcon, "delete on Daxe Workitem module").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(confirmDeleteView);
        common.findElementBy(confirmDeleteView, "Click on Confirm button in Delete popup").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(daxeWorkItemModule);
        common.pause(5);
        common.findElementBy(daxeWorkItemModule, "Click on Daxe Workitem module").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(bottomArrowDropdown);
        common.pause(5);
        common.findElementBy(bottomArrowDropdown, "Click on bottom arrow dropdown").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(selectBussinessRulesForm);
        common.pause(5);
        common.findElementBy(selectBussinessRulesForm, "Click on business rules").click();
        common.pause(15);
        common.type(searchRule, "Daxe Correct Code");
        common.pause(15);
        common.findElementBy(selectButton, "select the correct code").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.pause(15);
        common.findElementBy(uSaveBtn, "save click").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();

    }

    public void add_Daxe_Error_Form_on_Flow(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(flowTab);
        common.waitUntilElementToBeClickable(flowTab);
        common.log("Click on Flows tab");
        common.findElement(flowTab).click();
        common.pause(2);
        common.jsClick(flowTab);
        common.pause(2);

        if(!createNewFlow.isDisplayed()) {
            common.findElementBy(flowTab, "Click on Flow tab again").click();
        }

        common.waitUntilElementToBeVisible(searchFlows);
        common.type(searchFlows, "Rule Description Flow");
        common.waitUntilElementToBeVisible(ruleDescFlowClick);
        common.pause(5);
        common.findElementBy(ruleDescFlowClick, "Click on rule description flow").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(daxeWorkItemModule);
        common.pause(5);
        common.findElementBy(daxeWorkItemModule, "Click on Daxe Workitem module").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(deleteDaxeIcon);
        common.pause(5);
        common.findElementBy(deleteDaxeIcon, "delete on Daxe Workitem module").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(confirmDeleteView);
        common.findElementBy(confirmDeleteView, "Click on Confirm button in Delete popup").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(daxeWorkItemModule);
        common.pause(5);
        common.findElementBy(daxeWorkItemModule, "Click on Daxe Workitem module").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(bottomArrowDropdown);
        common.pause(5);
        common.findElementBy(bottomArrowDropdown, "Click on bottom arrow dropdown").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(selectBussinessRulesForm);
        common.pause(5);
        common.findElementBy(selectBussinessRulesForm, "click on business rules").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(searchRule);
        common.pause(10);
        common.type(searchRule, "Daxe Error Code");
        common.pause(15);
        common.findElementBy(selectButton, "select the error code").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.pause(15);
        common.findElementBy(uSaveBtn, "save click").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();

    }

    // re-triggered from System error in case of DAXE failure
    public void retrigger_Daxe_Process_From_System_Folder(SoftAssert softAssert) {
        common.log("Click on Home tab");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.pause(5);

        common.log("Click on System Errors menu");
        common.waitUntilElementToBeVisible(systemErrorsTab);
        common.jsClick(systemErrorsTab);
        common.pause(5);
        common.jsClick(systemErrorsTab);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.jsClick(searchBoxInboxMenu);
        common.log("Search the record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.pause(20);
        common.waitUntilElementToBeVisible(retriggerIcon);
        common.findElementBy(retriggerIcon, "Retrigger daxe process").click();
        common.pause(10);
        if (common.isElementDisplayed(successRetrigger)) {
            String successMessage = common.findElement(successRetrigger).getText();
            common.log("Success message: " + successMessage);
        } else {
            common.log("Unable to re-trigger process");
        }
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();
        common.pause(10);
        common.findElementBy(searchPlaceHolder,
                "Search new created record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElement(applySearch).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            common.findElement(processLogTitle).getText();

            common.findElement(processLogTitle).click();

            common.pause(5);
            String status = common.findElement(statusCompleted).getText();
            common.log("Process Log Daxe Status is Complete after Retrigger : " + status);
            softAssert.assertEquals(status, "COMPLETED");
            common.pause(10);
            String integrationStatus = common.findElement(statusIntError).getText();
            common.log("Process Log Integration Status is : " + integrationStatus);
            softAssert.assertEquals(integrationStatus, "ERROR");
            common.pause(10);
            if (common.isElementDisplayed(viewIntegrationLogs)) {
                common.findElementBy(viewIntegrationLogs, "Click on View Integration Logs").click();
            }
            common.pause(10);
            common.findElement(industryErr).click();
            common.pause(10);
            common.log("close Integration Logs view");
            common.jsClick(closeIntegrationLogsView);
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

    // re-triggered from System error in case of Integration failure
    public void retrigger_Integration_Process_From_System_Folder(SoftAssert softAssert) throws IOException {
        common.log("Click on Home tab");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.pause(5);

        common.log("Click on System Errors menu");
        common.waitUntilElementToBeVisible(systemErrorsTab);
        common.jsClick(systemErrorsTab);
        common.pause(5);
        common.jsClick(systemErrorsTab);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search the record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
        common.findElement(actionIconForFirstValueReviewer).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(fixDataErrorTab);
        common.findElement(fixDataErrorTab).click();
        common.pause(10);
        common.findElement(fixDataErrorRecord).click();
        common.waitUntilElementToBeVisible(formsSearch);
        common.pause(10);
        common.type(formsSearch, "Material Initiator for class");
        common.pause(15);
        common.findElementBy(matInitiatorClsForm, "select the matInitiatorClsForm").click();
        common.waitForLoad(driver);

        common.waitUntilElementToBeVisible(headerData);

        // Industry Sector
        ArrayList<String> getIndustrySectorField = common.getColumnDataComponentTestData("QAA-TC-442",
                "Industry Sector");
        common.jsClick(industrySec);
        common.findElement(industrySec).sendKeys(getIndustrySectorField.get(0));
        common.pause(15);
        common.findElement(industrySec).sendKeys(Keys.DOWN);
        common.findElement(industrySec).sendKeys(Keys.ENTER);
        String getValueOfIndusrysecField = common.findElement(industrySec).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndusrysecField);
        common.log("Value under Industry_sector Field is " + creationOfParentWithChild.getIndustrySector());
        common.pause(30);
        // submit
        common.log("Click on save button");
        common.jsClick(saveButtonView);
        common.pause(10);
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data Tab");
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.pause(10);
        common.findElementBy(searchPlaceHolder,
                "Search new created record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElement(applySearch).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            common.findElement(processLogTitle).getText();

            common.findElement(processLogTitle).click();

            common.pause(5);
            String status = common.findElement(intStatustrRetrigger).getText();
            common.log("Process Log Integration Status is Complete after Retrigger : " + status);
            softAssert.assertEquals(status, "RE TRIGGER");
            common.pause(10);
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
        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "Click on profile icon").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(signOut);
        common.findElementBy(signOut, "Click on signout").click();
        common.pause(10);
    }

}
