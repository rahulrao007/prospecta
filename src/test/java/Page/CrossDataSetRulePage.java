package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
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
import org.testng.asserts.SoftAssert;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CrossDataSetRulePage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    CreationOfParentWithChild creationOfParentWithChild;

    public CrossDataSetRulePage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    public void fill_Mapped_Data_To_generate_Cross_data_set(SoftAssert softAssert) throws IOException, InterruptedException {
       common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(search);
        common.type(search,"Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.log("Click on Material Master Data Tab");
        common.jsClick(materialMaster);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.pause(30);
        common.waitUntilElementToBeVisible(crossDataSetRule);
        common.log("Click on Cross Dataset Rule");
        common.jsClick(crossDataSetRule);

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-415",
                "Material Type");
        common.jsClick(materialType);
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Select value for Material type");
//        common.findElement(materialType).sendKeys(getMaterialType.get(0));
//        common.type(materialType,getMaterialType.get(0));
        common.type(materialType, getMaterialType.get(0));
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        common.jsClick(materialGroup);
        materialGroup.sendKeys("mechanics");
        common.pause(10);
        common.waitUntilElementToBeVisible(mechanicOptionMaterialGroup);
        common.jsClick(mechanicOptionMaterialGroup);

        common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField);
        common.jsClick(baseUnitOfMeasureInputField);
        common.type(baseUnitOfMeasureInputField,"each");
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);

        common.jsClick(industrySec);
        industrySec.sendKeys("C");
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);

        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            common.findElement(materialType).sendKeys(Keys.CONTROL, "a");
            common.pause(5);
        } else {
            common.findElement(materialType).sendKeys(Keys.META, "a");
            common.pause(5);
        }
        common.findElement(materialType).sendKeys(Keys.DELETE);

        common.jsClick(materialType);
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(15);
        common.jsClick(sparePartOption);
        common.pause(10);

        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        common.log("Click on Expand Plant Data Button");
        common.waitUntilElementToBeVisible(expandPlantDataButton);
        common.jsClick(expandPlantDataButton);
        common.pause(10);

        common.waitForElementToBeClickable(driver, addplantData001, 100);
        common.log("Click on Plus icon to add Plant 0001");
        common.jsClick(addplantData001);
        common.pause(30);

        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(materialDescriptionFieldInput);
        common.findElement(materialDescriptionFieldInput).sendKeys("Mat desc");
        String getMaterialDescriptionFieldInput = common.findElement(materialDescriptionFieldInput).getAttribute("value");
        creationOfParentWithChild.setMaterialDesc(getMaterialDescriptionFieldInput);
        common.log("Value under Material description: " + getMaterialDescriptionFieldInput);

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        ArrayList<String> getUnitOfWeightFieldInputField = Common.getColumnDataComponentTestData("QAA-TC-415", "Unit of weight");
        common.jsClick(unitOfWeightFieldInputField);
        common.findElement(unitOfWeightFieldInputField).sendKeys(getUnitOfWeightFieldInputField.get(0));
        common.pause(8);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.DOWN);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.ENTER);
        String getValueOfUnitWeight = common.findElement(unitOfWeightFieldInputField).getAttribute("value");
        creationOfParentWithChild.setUnitOfWeight(getValueOfUnitWeight);
        common.log("Value under Unit of Weight is " + creationOfParentWithChild.getUnitOfWeight());

        common.waitUntilElementToBeVisible(authorizationGroup);
        ArrayList<String> getAuthorizationGroup = Common.getColumnDataComponentTestData("QAA-TC-415", "Authorization Group");
        common.findElement(authorizationGroup).sendKeys(getAuthorizationGroup.get(0));
        String getValueOfAuthorizationGroup = common.findElement(authorizationGroup).getAttribute("value");
        creationOfParentWithChild.setAuthorizationGroupValue(getValueOfAuthorizationGroup);
        common.log("Value under Authorization group: " + creationOfParentWithChild.getAuthorizationGroupValue());

        common.waitUntilElementToBeVisible(volumeUnitField);
        ArrayList<String> getVolumeUnitField = Common.getColumnDataComponentTestData("QAA-TC-415", "Volume Unit");
        common.jsClick(volumeUnitField);
        common.findElement(volumeUnitField).sendKeys(getVolumeUnitField.get(0));
        common.pause(8);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
        String getValueOfVolumeUnit = common.findElement(volumeUnitField).getAttribute("value");
        creationOfParentWithChild.setVolumeUnit(getValueOfVolumeUnit);
        common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());

        common.waitUntilElementToBeVisible(volumeField);
        ArrayList<String> getVolume = Common.getColumnDataComponentTestData("QAA-TC-415", "Volume");
        common.findElement(volumeField).sendKeys(getVolume.get(0));
        String getValueOfVolume = common.findElement(volumeField).getAttribute("value");
        creationOfParentWithChild.setVolume(getValueOfVolume);
        common.log("Value under Volume Field: " + creationOfParentWithChild.getVolume());
        common.pause(15);

        common.waitUntilElementToBeVisible(mrpControllerInputField);
        ArrayList<String> getMRPController = Common.getColumnDataComponentTestData("QAA-TC-415", "MRP Controller");
        common.findElement(mrpControllerInputField).sendKeys(getMRPController.get(0));
        common.pause(8);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(mrpControllerInputField).sendKeys(Keys.DOWN);
        common.findElement(mrpControllerInputField).sendKeys(Keys.ENTER);
        String getValueOfMrpController = common.findElement(mrpControllerInputField).getAttribute("value");
        creationOfParentWithChild.setMrpController(getValueOfMrpController);
        common.log("Value under MRP Controller Field is " + creationOfParentWithChild.getMrpController());
        common.pause(15);
        common.waitUntilElementToBeVisible(loadngGroupField);
        ArrayList<String> getLoadingGroup = Common.getColumnDataComponentTestData("QAA-TC-415", "Loading Group");
        common.findElement(loadngGroupField).sendKeys(getLoadingGroup.get(0));
        common.pause(8);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(loadngGroupField).sendKeys(Keys.DOWN);
        common.findElement(loadngGroupField).sendKeys(Keys.ENTER);
        String getValueOfLoadingGroup = common.findElement(loadngGroupField).getAttribute("value");
        creationOfParentWithChild.setLoadingGroup(getValueOfLoadingGroup);
        common.log("Value under Loading Group Field is " + creationOfParentWithChild.getLoadingGroup());
        common.pause(15);

        fill_data_to_generate_long_Description();
        common.pause(30);

        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        dataTab.click();
        common.log("Data tab verified");
    }

    public void edit_Mapped_Data_To_generate_Cross_data_set(SoftAssert softAssert) throws IOException, InterruptedException {
        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(edit);
        common.jsClick(edit);
        common.log("Click on Edit Button");

        common.waitUntilElementToBeVisible(crossDataSetRule);
        common.log("Click on Cross Dataset Rule");
        common.jsClick(crossDataSetRule);

        common.waitUntilElementToBeVisible(headerData);

        common.waitUntilElementToBeVisible(authorizationGroup);
        ArrayList<String> getAuthorizationGroup = Common.getColumnDataComponentTestData("QAA-TC-415", "Authorization Group");
        common.type(authorizationGroup, getAuthorizationGroup.get(1));
        String getValueOfAuthorizationGroup = common.findElement(authorizationGroup).getAttribute("value");
        creationOfParentWithChild.setAuthorizationGroupValue(getValueOfAuthorizationGroup);
        common.log("Value under Authorization group: " + creationOfParentWithChild.getAuthorizationGroupValue());

        common.waitUntilElementToBeVisible(volumeField);
        ArrayList<String> getVolume = Common.getColumnDataComponentTestData("QAA-TC-415", "Volume");
        common.type(volumeField, getVolume.get(1));
        String getValueOfVolume = common.findElement(volumeField).getAttribute("value");
        creationOfParentWithChild.setVolume(getValueOfVolume);
        common.log("Value under Volume Field: " + creationOfParentWithChild.getVolume());

        common.pause(15);
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on Save Button");
        common.jsClick(uSaveBtn);
        common.pause(50);
        common.waitUntilElementToBeVisible(dataTab);
        dataTab.click();
        common.log("Data tab verified");
    }

    public void fill_data_to_generate_long_Description() throws IOException, InterruptedException {
        common.log("Inside fill_data_on_transaction_screen");

        common.scrollToElement(headerData);
        common.pause(20);

        @SuppressWarnings("static-access")
        ArrayList<String> getClassField = common.getColumnDataComponentTestData("QAA-TC-415", "Material Class");
        common.log("Select Class");
        common.log("Click on view dropdown icon");
        common.jsClick(classField);
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue);
        common.log("Get Class from Excel: " + getClassField.get(0));
        common.pause(10);
        common.jsClick(bearingBallClass);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttType = common.getColumnDataComponentTestData("QAA-TC-415", "Type");
        common.log("Select Class attribute type");
        common.log("Click on view dropdown icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(classAttType);
        common.jsClick(classAttType);
        //  creationOfParentWithChild.setInitialTypeValue(getAttType.get(0));
        common.log("Get Class attribute type from Excel: " + getAttType.get(0));
        common.findElement(classAttType).sendKeys(getAttType.get(0));
        common.pause(20);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttOuterDiameter = common.getColumnDataComponentTestData("QAA-TC-415",
                "Outer Diameter");
        common.log("Select Class attribute Outer diameter");
        common.log("Click on view dropdown icon");
        common.jsClick(classAttOuterDiameter);
        creationOfParentWithChild.setInitialOuterDiaValue(getAttOuterDiameter.get(0));
        common.log("Get Class attribute Outer diameter from Excel: " + getAttOuterDiameter.get(0));
        common.findElement(classAttOuterDiameter).sendKeys(getAttOuterDiameter.get(0));
        common.pause(20);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttWidth = common.getColumnDataComponentTestData("QAA-TC-415", "Width");
        common.log("Select Class attribute width");
        common.log("Click on view dropdown icon");
        common.jsClick(classAttWidth);
        creationOfParentWithChild.setInitialWidthValue(getAttWidth.get(0));
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(0));
        common.findElement(classAttWidth).sendKeys(getAttWidth.get(0));
        common.pause(5);

        @SuppressWarnings("static-access")
        ArrayList<String> getDesignation = common.getColumnDataComponentTestData("QAA-TC-415", "Designation");
        common.log("Select Class attribute Designation");
        common.log("Click on view dropdown icon");
        common.jsClick(classAttDesignation);
        creationOfParentWithChild.setInitialDesignationValue(getDesignation.get(0));
        common.log("Get Class attribute Designation from Excel: " + getDesignation.get(0));
        common.findElement(classAttDesignation).sendKeys(getDesignation.get(0));
        common.pause(20);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttNoOfRows = common.getColumnDataComponentTestData("QAA-TC-415", "No of Rows");
        common.log("Select Class attribute NO OF ROWS");
        common.log("Click on view dropdown icon");
        common.jsClick(classAttNoOfRows);
        creationOfParentWithChild.setInitialNoOfRowsValue(getAttNoOfRows.get(0));
        common.log("Get Class attribute NO OF ROWS from Excel: " + getAttNoOfRows.get(0));
        common.findElement(classAttNoOfRows).sendKeys(getAttNoOfRows.get(0));
        common.pause(20);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttBoreDiameter = common.getColumnDataComponentTestData("QAA-TC-415", "Bore Diameter");
        common.log("Select Class attribute BORE DIAMETER");
        common.log("Click on view dropdown icon");
        common.jsClick(classAttBoreDiameter);
        creationOfParentWithChild.setInitialBoreDiaValue(getAttBoreDiameter.get(0));
        common.log("Get Class attribute BORE DIAMETER from Excel: " + getAttBoreDiameter.get(0));
        common.findElement(classAttBoreDiameter).sendKeys(getAttBoreDiameter.get(0));
        common.pause(20);
    }

    public void verify_Summary_at_Initiator_after_data_creation_in_Parent_record(SoftAssert softAssert) throws Exception {
        common.pause(10);
        common.log("Click on Data tab");
        common.jsClick(dataTab);
        common.pause(5);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Select Material master dataset");
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {

            common.jsClick(viewDropDownIcon);
            common.log("Click on view dropdown icon");
            common.pause(2);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Record number in search Box");
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);

        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");

        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.log("Click on Cross data set rule");
        common.waitUntilElementToBeVisible(crossDataSetRule);
        common.jsClick(crossDataSetRule);

        common.waitUntilElementToBeVisible(headerData);
        common.pause(40);

        common.waitUntilElementToBeVisible(materialType);
        common.findElement(materialType);
        common.log("Verifying Material Type Value shown correct in Summary form");
        softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                "Assertion Failed for Material Type value is Not matched in summary");

        common.waitUntilElementToBeVisible(unitOfWeightField);
        common.findElement(unitOfWeightField);
        common.log("Verifying Unit of Weight shown correct in Summary form");
        softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
                "Assertion Failed for Unit of Weight  due default value is Not matched in summary");

        common.log("Verifying Authorization group shown correct in Summary form");
        softAssert.assertEquals(enterAuthorizedGroup.getAttribute("value"), creationOfParentWithChild.getAuthorizationGroupValue(),
                "Assertion Failed for Authorization group due default value is Not matched in summary");

        common.waitUntilElementToBeVisible(volumeUnitField);
        common.findElement(volumeUnitField);
        common.log("Verifying Volume Unit shown correct in Summary form");
        softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
                "Assertion Failed for Volume Unit due default value is Not matched in summary");

        common.pause(15);
//        common.refreshPage();
        common.waitUntilElementToBeVisible(jumpTo);
        common.log("Click on Jump To List");
        common.jsClick(jumpTo);
        common.pause(30);

        if (!common.isElementDisplayed(mrpDataUnderList)) {
            common.refreshPage();
            common.pause(10);
            common.refreshPage();
            common.pause(50);
            common.waitUntilElementToBeVisible(jumpTo);
            common.waitUntilElementToBeClickable(jumpTo);
            common.log("Click on Jump To List");
            common.jsClick(jumpTo);
            common.pause(25);
        }

        common.waitUntilElementToBeVisible(mrpDataUnderList);
        common.jsClick(mrpDataUnderList);
        common.log("Click on MRP1 App Data Under List");
        common.pause(15);

        common.log("Verifying MRP controller shown correct in Summary form");
        softAssert.assertEquals(mrpControllerInputField.getAttribute("value"), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                "Assertion Failed for MRP controller due default value is Not matched in summary");

        common.log("Verifying Loading Group shown correct in Summary form");
        softAssert.assertEquals(loadngGroupField.getAttribute("value"), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                "Assertion Failed for Loading Group due default value is Not matched in summary");

        common.log("Verifying value of Volume shown correct in Summary form");
        softAssert.assertEquals(volumeField.getAttribute("value"), creationOfParentWithChild.getVolume(),
                "Assertion Failed for value of Volume due default value is Not matched in summary");

        verify_Summary_at_Initiator_after_data_creation_in_Child_record(softAssert);
    }

    public void verify_Summary_at_Initiator_after_data_creation_Completed_in_Parent_record(SoftAssert softAssert) throws Exception {
        common.pause(10);
        common.log("Click on Data tab");
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.pause(5);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Select Material master dataset");
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {

            common.jsClick(viewDropDownIcon);
            common.log("Click on view dropdown icon");
            common.pause(2);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Record number in search Box");
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);

        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");
        common.assertTwoValuesAreEqual(strStatus, "System");

        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.log("Click on Cross data set rule");
        common.waitUntilElementToBeVisible(crossDataSetRule);
        common.jsClick(crossDataSetRule);

        common.waitUntilElementToBeVisible(headerData);
        common.pause(40);

        common.log("Verifying Material Type Value shown correct in Summary form");
        softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                "Assertion Failed for Material Type value is Not matched in summary");

        common.log("Verifying Unit of Weight shown correct in Summary form");
        softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
                "Assertion Failed for Unit of Weight  due default value is Not matched in summary");

        common.log("Verifying Authorization group shown correct in Summary form");
        softAssert.assertEquals(enterAuthorizedGroup.getAttribute("value"), creationOfParentWithChild.getAuthorizationGroupValue(),
                "Assertion Failed for Authorization group due default value is Not matched in summary");

        common.log("Verifying Volume Unit shown correct in Summary form");
        softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
                "Assertion Failed for Volume Unit due default value is Not matched in summary");

        common.pause(15);
        common.refreshPage();
        common.pause(10);
        common.waitUntilElementToBeVisible(jumpTo);
        common.log("Click on Jump To List");
        common.jsClick(jumpTo);
        common.pause(30);

        if (!common.isElementDisplayed(mrpDataUnderList)) {
            common.refreshPage();
            common.pause(10);
            common.refreshPage();
            common.pause(50);
            common.waitUntilElementToBeVisible(jumpTo);
            common.log("Click on Jump To List");
            common.jsClick(jumpTo);
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(mrpDataUnderList);
        common.jsClick(mrpDataUnderList);
        common.log("Click on MRP1 App Data Under List");
        common.pause(15);

        common.log("Verifying MRP controller shown correct in Summary form");
        softAssert.assertEquals(mrpControllerInputField.getAttribute("value"), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                "Assertion Failed for MRP controller due default value is Not matched in summary");

        common.log("Verifying Loading Group shown correct in Summary form");
        softAssert.assertEquals(loadngGroupField.getAttribute("value"), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                "Assertion Failed for Loading Group due default value is Not matched in summary");

        common.log("Verifying value of Volume shown correct in Summary form");
        softAssert.assertEquals(volumeField.getAttribute("value"), creationOfParentWithChild.getVolume(),
                "Assertion Failed for value of Volume due default value is Not matched in summary");

        verify_Summary_at_Initiator_after_data_creation_in_Child_record(softAssert);
    }

    public void goToFunctionLocationSection() throws Exception {
        common.waitUntilElementToBeVisible(dataTab);
        common.startTime();
        common.refreshPage();
        common.pause(20);
        common.log("Click on Data Tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.pause(30);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.pause(10);
        common.jsClick(materialMaster);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        common.pause(5);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(5);
        }
    }

    public void verify_Summary_at_Initiator_after_data_creation_in_Child_record(SoftAssert softAssert) throws Exception {
        common.pause(10);

        if (common.isElementDisplayed(materialMaster1)) {
            common.log("Click on Material master 1 to see summary of child record");
            common.waitUntilElementToBeVisible(materialMaster1);
            common.jsClick(materialMaster1);

            common.waitUntilElementToBeVisible(headerData);
            common.pause(50);
            common.waitUntilElementToBeVisible(plant1HierarchyReviewer);
//            common.log("Expand plant data");
//            if (common.isElementDisplayed(expandSubPlant)) {
//                common.jsClick(expandSubPlant);
//                common.pause(10);
//                common.jsClick(plant1HierarchyReviewer);
//                common.pause(50);
//            }

            common.findElement(materialType);
            common.log("Verifying Material Type Value shown correct in Summary form");
            softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                    "Assertion Failed for Material Type value is Not matched in summary");

            common.findElement(unitOfWeightField);
            common.log("Verifying Unit of Weight shown correct in Summary form");
            softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
                    "Assertion Failed for Unit of Weight  due default value is Not matched in summary");

            common.log("Verifying Authorization group shown correct in Summary form");
            softAssert.assertEquals(enterAuthorizedGroup.getAttribute("value"), creationOfParentWithChild.getAuthorizationGroupValue(),
                    "Assertion Failed for Authorization group due default value is Not matched in summary");

            common.findElement(volumeUnitField);
            common.log("Verifying Volume Unit shown correct in Summary form");
            softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
                    "Assertion Failed for Volume Unit due default value is Not matched in summary");

            common.log("Verifying MRP controller shown correct in Summary form");
            common.waitUntilElementToBeVisible(mrpControllerInputField);
            common.jsClick(mrpControllerInputField);
            softAssert.assertEquals(mrpControllerInputField.getAttribute("value"), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                    "Assertion Failed for MRP controller due default value is Not matched in summary");

            common.log("Verifying Loading Group shown correct in Summary form");
            softAssert.assertEquals(loadngGroupField.getAttribute("value"), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                    "Assertion Failed for Loading Group due default value is Not matched in summary");

            common.log("Verifying value of Volume shown correct in Summary form");
            softAssert.assertEquals(volumeField.getAttribute("value"), creationOfParentWithChild.getVolume(),
                    "Assertion Failed for value of Volume due default value is Not matched in summary");

        }
        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.jsClick(summaryCloseButton);
        common.log("Click on Close Button");
        common.pause(15);
    }

    public void view_ProcessLog_for_Parent_record(SoftAssert softAssert) throws Exception {

        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Record number in search Box: "+creationOfParentWithChild.getAutomationNumber());
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(20);

        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(15);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(20);
            common.waitUntilElementToBeVisible(statusReady);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewChangesForInitiator);
            // common.pause(15);
            boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);
            common.waitUntilElementToBeVisible(materialTypeBefore);

            common.log("Verifying Authorization group value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(authorizationGroupBefore).getText(), "",
                    "Before Authorization group value  in form " + common.findElement(authorizationGroupBefore).getText());

            common.log("Verifying Authorization group  value shown correct in forms After");
            softAssert.assertEquals(common.findElement(authorizationGroupAfter).getText(), creationOfParentWithChild.getAuthorizationGroupValue(),
                    "After Authorization group value in form " + common.findElement(authorizationGroupAfter).getText());

            common.log("Verifying Material Type value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(materialTypeBefore).getText(), "",
                    "Before Material Type value  in form " + common.findElement(materialTypeBefore).getText());

            common.log("Verifying Material Type value shown correct in forms After");
            softAssert.assertEquals(common.findElement(materialTypeAfter).getText(), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                    "After Material Type value in form " + common.findElement(materialTypeAfter).getText());

            common.log("Verifying Unit of Weight value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(UnitOfWeightBefore).getText(), "",
                    "Before Unit of Weight value  in form " + common.findElement(UnitOfWeightBefore).getText());

            common.log("Verifying Unit of Weight value shown correct in forms After");
            softAssert.assertEquals(common.findElement(UnitOfWeightAfter).getText(), creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
                    "After Unit of Weight value in form " + common.findElement(UnitOfWeightAfter).getText());

            if (common.isElementDisplayed(volumeUnitBefore)) {
                common.log("Verifying Volume unit value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(volumeUnitBefore).getText(), "",
                        "Before Volume unit value  in form " + common.findElement(volumeUnitBefore).getText());
            }
            common.log("Verifying Volume unit value shown correct in forms After");
            softAssert.assertEquals(common.findElement(volumeUnitAfter).getText(), creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
                    "After Volume unit value in form " + common.findElement(volumeUnitAfter).getText());

            common.log("Verifying Volume value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(volumeBefore).getText(), "",
                    "Before Volume value  in form " + common.findElement(volumeBefore).getText());

            common.log("Verifying Volume  value shown correct in forms After");
            softAssert.assertEquals(common.findElement(volumeAfter).getText(), creationOfParentWithChild.getVolume(),
                    "After Volume value in form " + common.findElement(volumeAfter).getText());

            common.pause(15);
            common.log("Click to Expand Header Data");
            common.jsClick(expandHeaderData);

            common.pause(15);
            common.log("Click to Expand Plant Data");
            common.jsClick(expandPlantData);

            common.log("Click on plant 0001 to see changes");
            common.jsClick(plant0001OptionViewChanges);
            common.pause(15);

            common.waitUntilElementToBeVisible(mrpControllerBefore);

            common.log("Verifying MRP Controller  value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(mrpControllerBefore).getText(), "",
                    "Before MRP Controller  value  in form " + common.findElement(mrpControllerBefore).getText());

            common.log("Verifying MRP Controller value shown correct in forms After");
            softAssert.assertEquals(common.findElement(mrpControllerAfter).getText(), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                    "After MRP Controller  value in form " + common.findElement(mrpControllerAfter).getText());

            common.log("Verifying Loading Group value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(loadingGroupAfter).getText(), "",
                    "Before Loading Group value  in form " + common.findElement(loadingGroupAfter).getText());

            common.log("Verifying Loading Group value shown correct in forms After");
            softAssert.assertEquals(common.findElement(loadingGroupAfter).getText(), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                    "After Loading Group value in form " + common.findElement(loadingGroupAfter).getText());

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

//            common.log("Click on view email logs");
//
//            common.findElement(viewEmailLogs).click();
//            common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//            List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//            common.log("Columns in email logs page : >>");
//            for (WebElement e : eleColumns) {
//                common.log("Value is: " + e.getText());
//                // common.log(e.getText());
//            }
//            // common.pause(5);
//            common.log("Close View email logs page ");
//            common.jsClick(crossIconViewEmailLogs);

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

    public void approve_record_from_reviewer_and_Verify_data_for_child_record(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.jsClick(inboxMenu);

        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Enter value of Record Number in search bar: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.pause(50);

        if (common.isElementDisplayed(firstActionIconForInbox)) {
            common.waitUntilElementToBeVisible(firstActionIconForInbox);

            common.log("Click on action menu for first row");
            common.jsClick(firstActionIconForInbox);

            common.log("Click on approve");
            common.pause(10);
            common.jsClick(approveBtn);
            common.pause(10);
        }
        else {
            common.log("Click on My Requests menu");
            common.jsClick(myReqTab);

            common.waitUntilElementToBeVisible(searchByRecordNumber);
            common.log("Enter value of Record Number in search bar: " + creationOfParentWithChild.getGetRecordNumber());
            common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
            common.pause(30);

            common.log("Click on action menu for first row");
            common.jsClick(firstIconMyRequestTab);

            common.log("Click on approve");
            common.waitUntilElementToBeVisible(approveBtn);
            common.jsClick(approveBtn);
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(headerData);
        common.pause(40);

        common.log("Verifying Material Type Value shown correct for parent record in reviewer");
        softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                "Assertion Failed for Material Type value is Not matched in reviewer");

        common.log("Verifying Unit of Weight shown correct for parent record in reviewer");
        softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
                "Assertion Failed for Unit of Weight  due default value is Not matched in reviewer");

        common.log("Verifying Authorization group shown correct for parent record in reviewer");
        softAssert.assertEquals(enterAuthorizedGroup.getAttribute("value"), creationOfParentWithChild.getAuthorizationGroupValue(),
                "Assertion Failed for Authorization group due default value is Not matched in reviewer");

        common.log("Verifying Volume Unit shown correct for parent record in reviewer");
        softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
                "Assertion Failed for Volume Unit due default value is Not matched in reviewer");

        common.log("Verifying MRP controller shown correct for parent record in reviewer");
        softAssert.assertEquals(mrpControllerInputField.getAttribute("value"), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                "Assertion Failed for MRP controller due default value is Not matched in reviewer");

        common.log("Verifying Loading Group shown correct for parent record in reviewer");
        softAssert.assertEquals(loadngGroupField.getAttribute("value"), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                "Assertion Failed for Loading Group due default value is Not matched in reviewer");

        common.waitUntilElementToBeVisible(volumeField);
        ArrayList<String> getVolume = Common.getColumnDataComponentTestData("QAA-TC-415", "Volume");
        //common.findElement(volumeField).sendKeys(getVolume.get(1));
        common.type(volumeField, getVolume.get(1));
        String getValueOfVolume = common.findElement(volumeField).getAttribute("value");
        creationOfParentWithChild.setNewVolume(getValueOfVolume);
        common.log("Value under Volume Field: " + creationOfParentWithChild.getNewVolume());

        common.waitUntilElementToBeVisible(materialMaster1);
        common.jsClick(materialMaster1);
        common.log("Verify Data for child record");
        common.log("Click on Material master 1 to Verify data of child record");
        common.jsClick(materialMaster1);
        common.pause(20);

        common.waitUntilElementToBeVisible(headerData);

        if (!common.isElementDisplayed(expandSubPlant)) {
            common.jsClick(expandMainPlant);
        }
        common.log("Expanding the plant");
//            common.waitUntilElementToBeVisible(expandMainPlant);
//            common.jsClick(expandMainPlant);
        common.pause(10);
        common.waitUntilElementToBeVisible(expandSubPlant);
        common.jsClick(expandSubPlant);
        common.pause(20);
        common.waitUntilElementToBeVisible(plant1HierarchyReviewer);
        common.jsClick(plant1HierarchyReviewer);
        common.pause(10);

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        ArrayList<String> getUnitOfWeightFieldInputField = Common.getColumnDataComponentTestData("QAA-TC-415", "Unit of weight");
        common.findElement(unitOfWeightFieldInputField).sendKeys(getUnitOfWeightFieldInputField.get(0));
        common.pause(8);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.DOWN);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.ENTER);
        String getValueOfUnitWeight = common.findElement(unitOfWeightFieldInputField).getAttribute("value");
        creationOfParentWithChild.setUnitOfWeight(getValueOfUnitWeight);
        common.log("Value under Unit of Weight is " + creationOfParentWithChild.getUnitOfWeight());
        common.pause(15);

        if (common.isElementDisplayed(volumeUnitField)) {
            ArrayList<String> getVolumeUnitField = Common.getColumnDataComponentTestData("QAA-TC-415", "Volume Unit");
            common.jsClick(volumeUnitField);
            common.findElement(volumeUnitField).sendKeys(getVolumeUnitField.get(0));
            common.pause(8);
            common.waitUntilElementToBeVisible(dropValue1);
            common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
            common.pause(5);
            common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
            String getValueOfVolumeUnit = common.findElement(volumeUnitField).getAttribute("value");
            creationOfParentWithChild.setVolumeUnit(getValueOfVolumeUnit);
            common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());
        }

        common.log("Verifying Material Type Value shown correct for child record in reviewer");
        softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                "Assertion Failed for Material Type value is Not matched in reviewer");

        common.log("Verifying Authorization group shown correct for child record in reviewer");
        softAssert.assertEquals(enterAuthorizedGroup.getAttribute("value"), creationOfParentWithChild.getAuthorizationGroupValue(),
                "Assertion Failed for Authorization group due default value is Not matched in reviewer");

        common.log("Verifying MRP controller shown correct for child record in reviewer");
        common.pause(10);
        common.waitUntilElementToBeVisible(mrpControllerInputField);
        softAssert.assertEquals(mrpControllerInputField.getAttribute("value"), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                "Assertion Failed for MRP controller due default value is Not matched in reviewer");

        common.log("Verifying Loading Group shown correct for child record in reviewer");
        softAssert.assertEquals(loadngGroupField.getAttribute("value"), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                "Assertion Failed for Loading Group due default value is Not matched in reviewer");

        common.log("Verifying value of Volume shown correct for child record in reviewer");
        softAssert.assertEquals(volumeField.getAttribute("value"), creationOfParentWithChild.getVolume(),
                "Assertion Failed for value of Volume due default value is Not matched in reviewer");

        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(30);

        common.waitUntilElementToBeInvisible(headerData);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");
        common.pause(10);

    }

    public void viewMaterialMasterProcessLogInReviewer(SoftAssert softAssert) throws Exception {
        common.refreshPage();
        common.pause(10);
        common.log("Click on Home tab");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);

        common.log("Click on In Progress tab");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.jsClick(inProgressMenu);

        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.pause(8);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on first value action icon");
        common.jsClick(firstActionIconForInbox);

        common.waitUntilElementToBeVisible(viewPLog);
        common.log("Select view process log option");
        common.jsClick(viewPLog);
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.isElementDisplayed(statusReady)) {
                common.findElement(processLogTitle).click();
            }

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(viewChangesReviewer);
            // common.pause(15);
            boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(35);
            common.waitUntilElementToBeVisible(volumeBefore);

            common.log("Verifying Volume value shown Correct in forms Before in reviewer");
            softAssert.assertEquals(common.findElement(volumeBefore).getText(), creationOfParentWithChild.getVolume(),
                    "Before Volume value  in form in reviewer " + common.findElement(volumeBefore).getText());

            common.log("Verifying Volume value shown Empty in forms After in reviewer");
            softAssert.assertEquals(common.findElement(volumeAfter).getText(), creationOfParentWithChild.getNewVolume(),
                    "After Volume value in form in reviewer" + common.findElement(volumeAfter).getText());


            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

//            common.log("Click on view email logs");
//
//            common.findElement(viewEmailLogs).click();
//            common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//            List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//            common.log("Columns in email logs page : >>");
//            for (WebElement e : eleColumns) {
//                common.log("Value is: " + e.getText());
//                // common.log(e.getText());
//            }
//            // common.pause(5);
//            common.log("Close View email logs page ");
//            common.jsClick(crossIconViewEmailLogs);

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

    public void approve_record_from_Approver_and_Verify_data_for_child_record(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Click on Home tab");
        common.jsClick(homeTab);

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.jsClick(inboxMenu);
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Enter value of Record Number in search bar");
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve");
        common.pause(10);
        common.jsClick(approveBtn);
        common.pause(8);

        common.waitUntilElementToBeVisible(headerData);
        common.pause(40);

        common.log("Verifying Material Type Value shown correct for parent record in approver");
        softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                "Assertion Failed for Material Type value is Not matched in approver");

        common.log("Verifying Unit of Weight shown correct for parent record in approver");
        softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
                "Assertion Failed for Unit of Weight  due default value is Not matched in approver");

        common.log("Verifying Authorization group shown correct for parent record in approver");
        softAssert.assertEquals(enterAuthorizedGroup.getAttribute("value"), creationOfParentWithChild.getAuthorizationGroupValue(),
                "Assertion Failed for Authorization group due default value is Not matched in approver");

        common.log("Verifying Volume Unit shown correct for parent record in approver");
        softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
                "Assertion Failed for Volume Unit due default value is Not matched in approver");

        common.log("Verifying MRP controller shown correct for parent record in approver");
        softAssert.assertEquals(mrpControllerInputField.getAttribute("value"), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                "Assertion Failed for MRP controller due default value is Not matched in approver");

        common.log("Verifying Loading Group shown correct for parent record in approver");
        softAssert.assertEquals(loadngGroupField.getAttribute("value"), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                "Assertion Failed for Loading Group due default value is Not matched in approver");

        common.log("Verifying value of Volume shown correct for child record in approver");
        softAssert.assertEquals(volumeField.getAttribute("value"), creationOfParentWithChild.getNewVolume(),
                "Assertion Failed for value of Volume due default value is Not matched in approver");

        if (common.isElementDisplayed(materialMaster1)) {

            common.log("Verify Data for child record");
            common.log("Click on Material master 1 to Verify data of child record");
            common.waitUntilElementToBeVisible(materialMaster1);
            common.jsClick(materialMaster1);

            common.waitUntilElementToBeVisible(headerData);
            common.pause(40);

            common.log("Verifying Material Type Value shown correct for child record in approver");
            softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
                    "Assertion Failed for Material Type value is Not matched in approver");

            common.log("Verifying Unit of Weight shown correct for child record in approver");
            softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
                    "Assertion Failed for Unit of Weight  due default value is Not matched in approver");

            common.log("Verifying Authorization group shown correct for child record in approver");
            softAssert.assertEquals(enterAuthorizedGroup.getAttribute("value"), creationOfParentWithChild.getAuthorizationGroupValue(),
                    "Assertion Failed forAuthorization group due default value is Not matched in approver");

            common.log("Verifying Volume Unit shown correct for child record in approver");
            softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
                    "Assertion Failed for Volume Unit due default value is Not matched in approver");

            if (common.isElementDisplayed(mrpControllerInputField)) {
                common.log("Verifying MRP controller shown correct for child record in approver");
                softAssert.assertEquals(mrpControllerInputField.getAttribute("value"), creationOfParentWithChild.getMrpController().split("--")[0].trim(),
                        "Assertion Failed for MRP controller due default value is Not matched in approver");

                common.log("Verifying Loading Group shown correct for child record in approver");
                softAssert.assertEquals(loadngGroupField.getAttribute("value"), creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
                        "Assertion Failed for Loading Group due default value is Not matched in approver");
            }
            common.log("Verifying value of Volume shown correct for child record in approver");
            softAssert.assertEquals(volumeField.getAttribute("value"), creationOfParentWithChild.getNewVolume(),
                    "Assertion Failed for value of Volume due default value is Not matched in approver");
        }

        common.waitUntilElementToBeVisible(approveButton);
        common.log("Click on Approve Button");
        common.jsClick(approveButton);
        common.waitUntilElementToBeVisible(homeTab);
        common.pause(10);
    }
}
