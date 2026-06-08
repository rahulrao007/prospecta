package Page;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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
import net.openhft.chronicle.core.pool.ClassAliasPool;

public class DuplicateRule extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public DuplicateRule(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    private static String recordNumber = "";
    private String automationNumberValue = "";

    /**
     * verify That Exact Match Duplicacy Is Working For Material Creation
     *
     * @throws Exception
     */
    public void verify_The_Error_After_Filling_Duplicate_Value_and_Agian_Correct_That_Value(SoftAssert softAssert) throws Exception {

        common.log("Click on Data tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.pause(5);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(5);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.pause(5);
        common.waitUntilElementToBeVisible(flowList);

        common.waitUntilElementToBeVisible(duplicateCheck);
        common.log("Click on Duplicate check option");
        common.jsClick(duplicateCheck);
        common.pause(20);

        common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-476", "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(20);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        common.waitUntilElementToBeVisible(materialGroup);
        ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA-TC-476", "Material Group");
        common.findElement(materialGroup).sendKeys(getMatrialGroup.get(0));
        common.pause(8);
        common.findElement(materialGroup).sendKeys(Keys.DOWN);
        common.findElement(materialGroup).sendKeys(Keys.ENTER);
        String getValueOfMaterialGroup = common.findElement(materialGroup).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        ArrayList<String> getUnitOfWeightFieldInputField = Common.getColumnDataComponentTestData("QAA-TC-476", "Unit of weight");
        common.findElement(unitOfWeightFieldInputField).sendKeys(getUnitOfWeightFieldInputField.get(0));
        common.pause(20);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.DOWN);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.ENTER);
        String getValueOfUnitWeight = common.findElement(unitOfWeightFieldInputField).getAttribute("value");
        creationOfParentWithChild.setUnitOfWeight(getValueOfUnitWeight);
        common.log("Value under Unit of Weight is " + creationOfParentWithChild.getUnitOfWeight());

        common.waitUntilElementToBeVisible(volumeUnitField);
        ArrayList<String> getVolumeUnitField = Common.getColumnDataComponentTestData("QAA-TC-476", "Volume Unit");
        common.findElement(volumeUnitField).sendKeys(getVolumeUnitField.get(0));
        common.pause(8);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
        String getValueOfVolumUnit = common.findElement(volumeUnitField).getAttribute("value");
        creationOfParentWithChild.setVolumeUnit(getValueOfVolumUnit);
        common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());

        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(manufacturerField);
        ArrayList<String> getManufacturepartNumber = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Manufacturer Part Number");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturepartNumber.get(0));
        common.findElement(manufacturerField).sendKeys(creationOfParentWithChild.getManufacturerPartNumber());
        common.log("Get Long Description Value: " + getManufacturepartNumber.get(0));
        String getValueOfManufacturePartNumber = common.findElement(manufacturerField).getAttribute("value");
        common.log("Value under Manufacturer Part Number is " + getValueOfManufacturePartNumber);

        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-476", "Industry Sector");
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.pause(8);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

        fill_data_to_generate_long_Description();
        common.pause(15);

        String getValueOfLongDescription = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDescription(getValueOfLongDescription);
        System.out.println(getValueOfLongDescription);

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.pause(10);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Material Type header is found");
        common.findElementBy(headerMaterialType, "Material Type header is found");

        if (common.isElementDisplayed(headerLongDescription)) {
            common.log("Verify Long Description or Short Description header is found");
            common.findElementBy(headerLongDescription, "Long Description header is found");
            common.pause(10);
        }

        common.findElementBy(ignoreButton, "Click on ignore button").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(errorMessage);
        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        common.pause(10);
        fill_New_data_for__Record();

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.pause(20);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        dataTab.click();
        common.log("Data tab verified");

//        common.waitUntilElementToBeVisible(successMessageToast);
//        String strMessage = common.findElement(successMessageToast).getText();
//        common.log("message display: "+strMessage);
    }

    public void fill_data_to_generate_long_Description() throws IOException, InterruptedException {
        common.log("Inside fill_data_on_transaction_screen");

        common.scrollToElement(headerData);

        common.pause(5);

        @SuppressWarnings("static-access")
        ArrayList<String> getClassField = common.getColumnDataComponentTestData("QAA-TC-476", "Material Class");
        common.log("Select Class");
        common.waitUntilElementToBeVisible(classField);
        common.jsClick(classField);
        common.log("Click on view dropdown icon");
        common.waitUntilElementToBeVisible(dropValue1);
        common.log("Get Class from Excel: " + getClassField.get(0));
        common.type(classField, getClassField.get(0));
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        common.pause(5);

        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("QAA-TC-476", "Type");
        common.log("Select Class attribute type");
        common.log("Click on view dropdown icon");
        common.waitUntilElementToBeVisible(classAttType);
        common.jsClick(classAttType);
        common.pause(5);
        creationOfParentWithChild.setInitialTypeValue(getAttType.get(0));
        common.log("Get Class attribute type from Excel: " + getAttType.get(0));
        common.findElement(classAttType).sendKeys(getAttType.get(0));
        common.pause(15);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttOuterDiameter = common.getColumnDataComponentTestData("QAA-TC-476",
                "Outer Diameter");
        common.log("Select Class attribute Outer diameter");
        common.findElementBy(classAttOuterDiameter, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialOuterDiaValue(getAttOuterDiameter.get(0));
        common.log("Get Class attribute Outer diameter from Excel: " + getAttOuterDiameter.get(0));
        common.findElement(classAttOuterDiameter).sendKeys(getAttOuterDiameter.get(0));
        common.pause(15);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttWidth = common.getColumnDataComponentTestData("QAA-TC-476", "Width");
        common.log("Select Class attribute width");
        common.jsClick(classAttWidth);
        creationOfParentWithChild.setInitialWidthValue(getAttWidth.get(0));
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(0));
        common.findElement(classAttWidth).sendKeys(getAttWidth.get(0));
        common.pause(15);

        @SuppressWarnings("static-access")
        ArrayList<String> getDesignation = common.getColumnDataComponentTestData("QAA-TC-476", "Designation");
        common.log("Select Class attribute Designation");
        common.findElementBy(classAttDesignation, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialDesignationValue(getDesignation.get(0));
        common.log("Get Class attribute Designation from Excel: " + getDesignation.get(0));
        common.findElement(classAttDesignation).sendKeys(getDesignation.get(0));
        common.pause(15);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttNoOfRows = common.getColumnDataComponentTestData("QAA-TC-476", "No of Rows");
        common.log("Select Class attribute NO OF ROWS");
        common.findElementBy(classAttNoOfRows, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialNoOfRowsValue(getAttNoOfRows.get(0));
        common.log("Get Class attribute NO OF ROWS from Excel: " + getAttNoOfRows.get(0));
        common.findElement(classAttNoOfRows).sendKeys(getAttNoOfRows.get(0));
        common.pause(15);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttBoreDiameter = common.getColumnDataComponentTestData("QAA-TC-476", "Bore Diameter");
        common.log("Select Class attribute BORE DIAMETER");
        common.log("Click on view dropdown icon");
        common.jsClick(classAttBoreDiameter);
        common.pause(15);
        creationOfParentWithChild.setInitialBoreDiaValue(getAttBoreDiameter.get(0));
        common.log("Get Class attribute BORE DIAMETER from Excel: " + getAttBoreDiameter.get(0));
        common.findElement(classAttBoreDiameter).sendKeys(getAttBoreDiameter.get(0));
        common.pause(20);

    }

    public void fill_New_data_for__Record() throws IOException, InterruptedException {
        common.log("Inside fill_data_for_Copied_Record");

        String keysPressed = Keys.chord(Keys.CONTROL, Keys.BACK_SPACE);
        common.pause(5);

        common.log("Select Class attribute type");
        String typeValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setTypeValue(typeValue);
        common.jsClick(classAttType);
        common.log("Get Class attribute type from Excel: " + typeValue);
        common.findElement(classAttType).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttType, typeValue);
        common.pause(5);

        common.log("Select Class attribute Outer diameter");
        String outeDiaValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setOuterDiaValue(outeDiaValue);
        common.jsClick(classAttOuterDiameter);
        common.log("Get Class attribute Outer diameter from Excel: " + outeDiaValue);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttOuterDiameter, outeDiaValue);
        common.pause(5);

        common.log("Select Class attribute width");
        String widthValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setWidthValue(widthValue);
        common.jsClick(classAttWidth);
        common.log("Get Class attribute width from Excel: " + widthValue);
        common.findElement(classAttWidth).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttWidth, widthValue);
        common.pause(5);

        common.log("Select Class attribute designation");
        String designationValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setDesignationValue(designationValue);
        common.jsClick(classAttDesignation);
        common.pause(5);
        common.log("Get Class attribute designation from Excel: " + designationValue);
        common.findElement(classAttDesignation).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttDesignation, designationValue);
        common.pause(15);

        common.log("Select Class attribute NO OF ROWS");
        String noOfRowsValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setNoOfRowsValue(noOfRowsValue);
        common.scrollToElement(classAttNoOfRows);
        common.jsClick(classAttNoOfRows);
        common.jsClick(classAttNoOfRows);
        common.pause(10);
        common.log("Get Class attribute NO OF ROWS from Excel: " + noOfRowsValue);
        common.findElement(classAttNoOfRows).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttNoOfRows, noOfRowsValue);
        common.pause(20);

        common.log("Select Class attribute BORE DIAMETER");
        String boreDiaValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setBoreDiaValue(boreDiaValue);
        common.scrollToElement(classAttBoreDiameter);
        common.jsClick(classAttBoreDiameter);
        common.jsClick(classAttBoreDiameter);
        common.pause(15);
        common.log("Get Class attribute BORE DIAMETER from Excel: " + boreDiaValue);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttBoreDiameter, boreDiaValue);
        common.pause(30);

        common.log("Enter the value of manufacture pert number");
        common.jsClick(manufacturerField);
        String manufaturePartNo = common.generateRandomNumber(5);
        creationOfParentWithChild.setManufacturerPartNumber(manufaturePartNo);
        common.findElement(manufacturerField).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(manufacturerField, manufaturePartNo);

        common.pause(25);

        String getValueOfLongDescription = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDescription(getValueOfLongDescription);
        System.out.println(getValueOfLongDescription);

        common.pause(30);

    }

    public void fill_New_data_for_Record_in_Reviewer() throws IOException, InterruptedException {
        common.log("Inside fill_data_for_Copied_Record");

        String keysPressed = Keys.chord(Keys.CONTROL, Keys.BACK_SPACE);
        common.pause(5);

        common.log("Select Class attribute type");
        String typeValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setNewTypeValue(typeValue);
        common.pause(25);
        common.jsClick(classAttType);
        common.log("Get Class attribute type from Excel: " + typeValue);
        common.findElement(classAttType).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttType, typeValue);
        common.pause(5);

        common.log("Select Class attribute Outer diameter");
        String outeDiaValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setNewOuterDiaValue(outeDiaValue);
        common.jsClick(classAttOuterDiameter);
        common.log("Get Class attribute Outer diameter from Excel: " + outeDiaValue);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttOuterDiameter, outeDiaValue);
        common.pause(5);

        common.log("Select Class attribute width");
        String widthValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setNewWidthValue(widthValue);
        common.jsClick(classAttWidth);
        common.log("Get Class attribute width from Excel: " + widthValue);
        common.findElement(classAttWidth).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttWidth, widthValue);
        common.pause(5);

        common.log("Select Class attribute designation");
        String designationValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setNewDesignationValue(designationValue);
        common.jsClick(classAttDesignation);
        common.log("Get Class attribute designation from Excel: " + designationValue);
        common.findElement(classAttDesignation).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttDesignation, designationValue);
        common.pause(5);

        common.log("Select Class attribute NO OF ROWS");
        String noOfRowsValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setNewNoOfRowsValue(noOfRowsValue);
//        common.jsClick(classAttNoOfRows);
        common.scrollToElement(classAttNoOfRows);
        common.log("Get Class attribute NO OF ROWS from Excel: " + noOfRowsValue);
        common.jsClick(classAttNoOfRows);
        common.findElement(classAttNoOfRows).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttNoOfRows, noOfRowsValue);
        common.pause(20);

        common.log("Select Class attribute BORE DIAMETER");
        String boreDiaValue = common.generateRandomNumber(3);
        creationOfParentWithChild.setNewBoreDiaValue(boreDiaValue);
        common.scrollToElement(classAttBoreDiameter);
        common.jsClick(classAttBoreDiameter);
        common.jsClick(classAttBoreDiameter);
        common.pause(10);
        common.log("Get Class attribute BORE DIAMETER from Excel: " + boreDiaValue);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttBoreDiameter, boreDiaValue);
        common.pause(25);

        common.log("Enter the value of manufacture pert number");
        common.scrollToElement(manufacturerField);
        common.jsClick(manufacturerField);
        common.pause(5);
        String manufaturePartNo = common.generateRandomNumber(5);
        creationOfParentWithChild.setNewManufacturerPartNumber(manufaturePartNo);
        // common.findElement(manufacturerField).sendKeys(keysPressed);
        common.findElement(manufacturerField).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(manufacturerField, manufaturePartNo);

        common.pause(25);

        String getValueOfLongDescription = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDescription(getValueOfLongDescription);
        System.out.println(getValueOfLongDescription);

        common.pause(25);

    }

    public String view_ProcessLog_for_that_record(SoftAssert softAssert) throws Exception {

        goToFunctionLocationSection();

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(50);
        common.waitUntilElementToBeVisible(getRecordNumber);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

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
        return getUserRecord;
    }

    public void verify_Summary_at_Initiator(SoftAssert softAssert) throws Exception {
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(duplicateCheck);
        common.jsClick(duplicateCheck);
        common.log("Click on Duplicate Check Option");

        common.waitUntilElementToBeVisible(headerData);

        common.pause(40);

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialTypeOneColumn.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Material Group shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroupOneColumn.getAttribute("value"),
                "Material Group in form :  " + creationOfParentWithChild.getMaterialGroup());

        common.log("Verifying Industry Sector shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySector.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

        common.log("Verifying Long Description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLongDescription().trim(), longDescriptionAutoGenerated.getAttribute("value").trim(),
                "Long Description in form :  " + creationOfParentWithChild.getLongDescription());

        common.log("Verifying Manufacturer Part Number shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturePartNumber(), manufacturerPartNum.getAttribute("value").trim(),
                "Manufacturer Part Number in form :  " + creationOfParentWithChild.getManufacturePartNumber());

        common.log("Verifying Unit of Weight shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getUnitOfWeight(), unitOfWeightFieldInputField.getAttribute("value").trim(),
                "Unit of Weight in form :  " + creationOfParentWithChild.getUnitOfWeight());

        common.log("Verifying Volume of Unit shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getVolumeUnit(), volumeUnitField.getAttribute("value").trim(),
                "Volume of Unit in form :  " + creationOfParentWithChild.getVolumeUnit());

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Click on Close Button").click();
    }

    public void verify_Summary_at_Initiator_after_approval(SoftAssert softAssert) throws Exception {

        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(5);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.waitUntilElementToBeVisible(viewDropDownIcon);
            common.jsClick(viewDropDownIcon);
            common.log("Click on view drop down Icon");

            common.pause(20);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.log("<b>Enter Record number in search Box: " + creationOfParentWithChild.getGetRecordNumber() + "</b>");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(50);

        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");
        if (strStatus.equals("Error")) {
            common.findElementBy(clearSearchField, "Clear search field").click();
            common.pause(10);
            common.findElement(statusFilter).sendKeys("System");
            common.pause(5);
            common.waitUntilElementToBeVisible(actionIconForFirstValue);
        }

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(duplicateCheck);
        common.jsClick(duplicateCheck);
        common.log("Click on Duplicate Check Option");

        common.waitUntilElementToBeVisible(materialTypeOneColumn);

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialTypeOneColumn.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Material Group shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroupOneColumn.getAttribute("value"),
                "Material Group in form :  " + creationOfParentWithChild.getMaterialGroup());

        common.log("Verifying Industry Sector shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySector.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

        common.log("Verifying Long Description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLongDescription().trim(), longDescriptionAutoGenerated.getAttribute("value").trim(),
                "Long Description in form :  " + creationOfParentWithChild.getLongDescription());

        common.log("Verifying Manufacturer Part Number shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturePartNumber(), manufacturerPartNum.getAttribute("value").trim(),
                "Manufacturer Part Number in form :  " + creationOfParentWithChild.getManufacturePartNumber());

        common.log("Verifying Unit of Weight shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getUnitOfWeight(), unitOfWeightFieldInputField.getAttribute("value").trim(),
                "Unit of Weight in form :  " + creationOfParentWithChild.getUnitOfWeight());

        common.log("Verifying Volume of Unit shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getVolumeUnit(), volumeUnitField.getAttribute("value").trim(),
                "Volume of Unit in form :  " + creationOfParentWithChild.getVolumeUnit());
        common.pause(20);

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
        common.pause(20);

    }

    public void goToFunctionLocationSection() throws Exception {
        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.waitUntilElementToBeVisible(viewDropDownIcon);
            common.jsClick(viewDropDownIcon);
            common.log("Click on view drop down Icon");

            common.pause(20);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
        }
    }

    public void fill_duplicate_data_at_reviwer_step() throws IOException, InterruptedException {
        common.log("Inside fill_data_on_transaction_screen");

        String keysPressed = Keys.chord(Keys.CONTROL, Keys.BACK_SPACE);
        common.scrollToElement(headerData);

        common.pause(5);

        ArrayList<String> getAttOuterDiameter = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Outer Diameter");
        common.log("Select Class attribute Outer diameter");
        common.findElementBy(classAttOuterDiameter, "Click on view dropdown icon").click();
        common.log("Get Class attribute Outer diameter from Excel: " + getAttOuterDiameter.get(0));
        common.findElement(classAttOuterDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttOuterDiameter, getAttOuterDiameter.get(0));
        common.pause(5);

        ArrayList<String> getAttWidth = Common.getColumnDataComponentTestData("QAA-TC-476", "Width");
        common.log("Select Class attribute width");
        common.findElementBy(classAttWidth, "Click on view dropdown icon").click();
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(0));
        common.findElement(classAttWidth).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttWidth, getAttWidth.get(0));
        common.pause(5);

        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("QAA-TC-476", "Type");
        common.log("Select Class attribute type");
        common.findElementBy(classAttType, "Click on view dropdown icon").click();
        common.log("Get Class attribute type from Excel: " + getAttType.get(0));
        common.findElement(classAttType).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttType, getAttType.get(0));
        common.pause(5);

        ArrayList<String> getDesignation = Common.getColumnDataComponentTestData("QAA-TC-476", "Designation");
        common.log("Select Class attribute Designation");
        common.findElementBy(classAttDesignation, "Click on view dropdown icon").click();
        common.log("Get Class attribute Designation from Excel: " + getDesignation.get(0));
        common.findElement(classAttDesignation).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttDesignation, getDesignation.get(0));
        common.pause(5);

        ArrayList<String> getAttNoOfRows = Common.getColumnDataComponentTestData("QAA-TC-476", "No of Rows");
        common.log("Select Class attribute NO OF ROWS");
        common.findElementBy(classAttNoOfRows, "Click on view dropdown icon").click();
        common.log("Get Class attribute NO OF ROWS from Excel: " + getAttNoOfRows.get(0));
        common.findElement(classAttNoOfRows).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttNoOfRows, getAttNoOfRows.get(0));
        common.pause(5);

        ArrayList<String> getAttBoreDiameter = Common.getColumnDataComponentTestData("QAA-TC-476", "Bore Diameter");
        common.log("Select Class attribute BORE DIAMETER");
        common.findElementBy(classAttBoreDiameter, "Click on view dropdown icon").click();
        common.log("Get Class attribute BORE DIAMETER from Excel: " + getAttBoreDiameter.get(0));
        common.findElement(classAttBoreDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttBoreDiameter, getAttBoreDiameter.get(0));
        common.pause(20);

        common.waitUntilElementToBeVisible(manufacturerField);
        ArrayList<String> getManufacturepartNumber = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Manufacturer Part Number");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturepartNumber.get(0));
        common.findElement(manufacturerField).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElement(manufacturerField).sendKeys(creationOfParentWithChild.getManufacturerPartNumber());
        common.log("Get Long Description Value: " + getManufacturepartNumber.get(0));
        String getValueOfManufacturePartNumber = common.findElement(manufacturerField).getAttribute("value");
        common.log("Value under Manufacturer Part Number is " + getValueOfManufacturePartNumber);

        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    public void fill_data_on_transaction_screen_Duplicate_data() throws IOException {
        common.log("Inside fill_data_on_transaction_screen");

        @SuppressWarnings("static-access")
        ArrayList<String> getMaterialType = common.getColumnDataComponentTestData("Duplicate_rule", "Material Type");
        common.pause(30);
        common.log("Select Material Type");
        common.log("Get Material type from Excel: " + getMaterialType.get(0));
        common.findElement(materialType).sendKeys(getMaterialType.get(0));

        common.pause(7);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);

        common.pause(5);

        @SuppressWarnings("static-access")
        ArrayList<String> getClassField = common.getColumnDataComponentTestData("Duplicate_rule", "Material Class");
        common.log("Select Class");
        common.findElementBy(classField, "Click on view dropdown icon").click();
        common.waitUntilElementToBeVisible(dropValue);
        common.log("Get Class from Excel: " + getClassField.get(0));
        common.type(classField, getClassField.get(0));
        common.pause(10);
        common.findElement(classField).sendKeys(Keys.DOWN);
        common.findElement(classField).sendKeys(Keys.ENTER);
        common.pause(5);

        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("Duplicate_rule", "Type");
        common.log("Select Class attribute type");
        common.findElementBy(classAttType, "Click on view dropdown icon").click();
        common.log("Get Class attribute type from Excel: " + getAttType.get(0));
        common.findElement(classAttType).sendKeys(getAttType.get(0));
        common.pause(5);

        ArrayList<String> getAttWidth = Common.getColumnDataComponentTestData("Duplicate_rule", "Width");
        common.log("Select Class attribute width");
        common.findElementBy(classAttWidth, "Click on view dropdown icon").click();
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(0));
        common.findElement(classAttWidth).sendKeys(getAttWidth.get(0));
        common.pause(5);

        ArrayList<String> getAttOuterDiameter = Common.getColumnDataComponentTestData("Duplicate_rule",
                "Outer Diameter");
        common.log("Select Class attribute Outer diameter");
        common.findElementBy(classAttOuterDiameter, "Click on view dropdown icon").click();
        common.log("Get Class attribute Outer diameter from Excel: " + getAttOuterDiameter.get(0));
        common.findElement(classAttOuterDiameter).sendKeys(getAttOuterDiameter.get(0));
        common.pause(5);

        ArrayList<String> getAttNoOfRows = Common.getColumnDataComponentTestData("Duplicate_rule", "No of Rows");
        common.log("Select Class attribute NO OF ROWS");
        common.findElementBy(classAttNoOfRows, "Click on view dropdown icon").click();
        common.log("Get Class attribute NO OF ROWS from Excel: " + getAttNoOfRows.get(0));
        common.findElement(classAttNoOfRows).sendKeys(getAttNoOfRows.get(0));
        common.pause(5);

        ArrayList<String> getAttBoreDiameter = Common.getColumnDataComponentTestData("Duplicate_rule", "Bore Diameter");
        common.log("Select Class attribute BORE DIAMETER");
        common.findElementBy(classAttBoreDiameter, "Click on view dropdown icon").click();
        common.log("Get Class attribute BORE DIAMETER from Excel: " + getAttBoreDiameter.get(0));
        common.findElement(classAttBoreDiameter).sendKeys(getAttBoreDiameter.get(0));
        common.pause(20);

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(errorMessage);
        common.log("Rule applied");
        String errorStr = common.findElement(errorMessage).getText();
        common.log("Error showing: " + errorStr);
        common.log("Error showing: " + errorStr);

        common.findElementBy(duplicateCheckMatch, "Match column available");
        common.findElementBy(duplicateCheckObjectnumber, "Objectnumber column available");
        common.findElementBy(duplicateCheckMaterialType, "Material Type column available");
        common.findElementBy(duplicateCheckMaterialDesc, "Material Desc column available");
        common.findElementBy(ignoreButton, "Click on retry button").click();
        common.pause(10);

        clearAllFieldData();
        fill_data_on_transaction_screen_Non_Duplicate_data();

    }

    public void clearAllFieldData() {
        common.fieldClear(materialType, "");
        common.fieldClear(classField, "");
        common.pause(10);
    }

    public void fill_data_on_transaction_screen_Non_Duplicate_data() throws IOException {

        common.log("Inside fill_data_on_transaction_screen_Non_Duplicate_data");
        @SuppressWarnings("static-access")
        ArrayList<String> getMaterialType = common.getColumnDataComponentTestData("Duplicate_rule", "Material Type");
        common.log("Select Material Type");
        common.findElement(materialType).click();
        common.waitUntilElementToBeVisible(dropValue);
        common.log("Get Material type from Excel: " + getMaterialType.get(1));
        common.type(materialType, getMaterialType.get(1));
        common.pause(7);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);

        common.pause(5);
        @SuppressWarnings("static-access")
        ArrayList<String> getClassField = common.getColumnDataComponentTestData("Duplicate_rule", "Material Class");
        common.log("Select Class");
        common.findElement(classField).click();
        common.waitUntilElementToBeVisible(dropValue);
        common.log("Get Class from Excel: " + getClassField.get(1));
        common.type(classField, getClassField.get(1));
        common.pause(5);
        common.findElement(classField).sendKeys(Keys.DOWN);
        common.findElement(classField).sendKeys(Keys.ENTER);
        common.pause(5);

        common.log("Select Class attribute type");
        common.findElement(classAttType).click();
        common.log("Get Class attribute type from Excel: " + common.generateRandomNumber(9));
        common.findElement(classAttType).sendKeys(common.generateRandomNumber(9));
        common.pause(5);

        common.log("Select Class attribute width");
        common.findElement(classAttWidth).click();
        common.log("Get Class attribute width from Excel: " + common.generateRandomNumber(9));
        common.findElement(classAttWidth).sendKeys(common.generateRandomNumber(9));
        common.pause(5);

        common.log("Select Class attribute Outer diameter");
        common.findElement(classAttOuterDiameter).click();
        common.log("Get Class attribute Outer diameter from Excel: " + common.generateRandomNumber(9));
        common.findElement(classAttOuterDiameter).sendKeys(common.generateRandomNumber(9));
        common.pause(5);

        common.log("Select Class attribute NO OF ROWS");
        common.findElement(classAttNoOfRows).click();
        common.log("Get Class attribute NO OF ROWS from Excel: " + common.generateRandomNumber(9));
        common.findElement(classAttNoOfRows).sendKeys(common.generateRandomNumber(9));
        common.pause(5);

        common.log("Select Class attribute BORE DIAMETER");
        common.findElement(classAttBoreDiameter).click();
        common.log("Get Class attribute BORE DIAMETER from Excel: " + common.generateRandomNumber(9));
        common.findElement(classAttBoreDiameter).sendKeys(common.generateRandomNumber(9));
        common.pause(15);

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(20);

        common.log("Refreshing page for visible latest created record");
        common.pause(10);
        common.refreshPage();
        common.pause(10);

        common.waitUntilElementToBeVisible(dSearchBox);
        common.findElementBy(dSearchBox, "Click on search bar").click();
        common.pause(10);
        common.findElement(dSearchBox).sendKeys(automationNumberValue);
        common.waitUntilElementToBeVisible(apply);
        common.findElementBy(apply, "Click on apply").click();
        common.pause(10);
        WebElement firstRecord = driver.findElement(By.xpath("//tbody/tr[1]/td[3]//p"));
        recordNumber = common.findElement(firstRecord).getText();

        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(10);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(10);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            assertEquals(status, "COMPLETED");

            common.jsClick(closeIconForProcessLog);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
        }
        common.pause(5);
    }

    public void verify_That_Exact_Match_Duplicacy_Is_Working_For_Material_approval_In_Reviwer(String getUserRecord, SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.findElement(searchBoxInboxMenu).sendKeys(getUserRecord);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(15);

        fill_duplicate_data_at_reviwer_step();

        common.pause(25);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Duplicate Long description Found ");
        common.waitUntilElementToBeVisible(duplicateLongDescription);
        softAssert.assertEquals(common.findElement(duplicateLongDescription).getText().replaceAll("//s", " "), creationOfParentWithChild.getLongDescription(), "Duplicate record are not available");
        String DuplicateLongDescription = common.findElementBy(duplicateLongDescription, "Getting Duplicate Description").getText();
        common.log("Duplicate record is :  " + DuplicateLongDescription);

//		common.log("Verify Match header is found");
//		common.waitUntilElementToBeVisible(headerMatch);
//		softAssert.assertEquals(common.findElement(headerMatch).getText().trim(),"Match","Match Header is not available");
//
//		common.log("Verify Object Number header is found");
//		common.waitUntilElementToBeVisible(headerObjectNumber);
//		softAssert.assertEquals(common.findElement(headerObjectNumber).getText().trim(),"Object Number","Object Number Header is not available");
//
//		common.log("Verify Matrial Type header is found");
//		common.waitUntilElementToBeVisible(headerMaterialType);
//		softAssert.assertEquals(common.findElement(headerMaterialType).getText().trim(),"Material Type","Material type Header is not available");
//
//		common.log("Verify Long Description header is found");
//		common.waitUntilElementToBeVisible(headerLongDescription);
//		softAssert.assertEquals(common.findElement(headerLongDescription).getText().trim(),"Long Description","Long Description Header is not available");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Material Type header is found");
        common.findElementBy(headerMaterialType, "Material Type header is found");
        common.log("Verify Long Description header is found");
        common.findElementBy(headerLongDescription, "Long Description header is found");

        common.pause(10);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Click on Ignore button");
        common.jsClick(ignoreButton);
        common.pause(15);

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        fill_New_data_for_Record_in_Reviewer();

        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        dataTab.click();
        common.log("Data tab verified");
    }

    public void verify_Process_Logs_In_Reviewers_Account(String getUserRecord, SoftAssert softAssert) throws Exception {

        common.refreshPage();
        common.pause(10);
        common.log("Click on Home tab");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);

        common.log("Click on InProgress tab");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.waitUntilElementToBeClickable(inProgressMenu);
        common.jsClick(inProgressMenu);

        if(!inprogressHeadingWorkflow.isDisplayed()) {
            common.findElementBy(inProgressMenu, "Click on in-progress tab again").click();
        }

        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, getUserRecord);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.findElement(statusReady).isDisplayed()) {
                common.findElement(processLogTitle).click();
            }

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(30);
            if (common.isElementDisplayed(manufacturePartNumberBefore)) {
                common.waitUntilElementToBeVisible(manufacturePartNumberBefore);
                common.log("Verifying Manufacturer Part Number shown correct in forms Before");
                softAssert.assertEquals(common.findElement(manufacturePartNumberBefore).getText(), creationOfParentWithChild.getManufacturerPartNumber().toUpperCase(),
                        "Before Manufacturer Part Number in form " + common.findElement(manufacturePartNumberBefore).getText());

                common.log("Verifying Manufacturer Part Number shown correct in forms After");
                softAssert.assertEquals(common.findElement(manufacturePartNumberAfter).getText(), creationOfParentWithChild.getNewManufacturerPartNumber(),
                        "After Manufacturer Part Number in form " + common.findElement(manufacturePartNumberAfter).getText());
            }
            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);
            common.pause(10);

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            //common.findElement(extractClassificationdataButton).click();
            common.pause(15);

            common.waitUntilElementToBeVisible(outerDiaBefore);

            common.log("Verifying Outer Diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(outerDiaBefore).getText(), creationOfParentWithChild.getInitialOuterDiaValue(),
                    "Before Outer Diameter in form " + common.findElement(outerDiaBefore).getText());

            common.log("Verifying Outer Diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(outerDiaAfter).getText(), creationOfParentWithChild.getNewOuterDiaValue(),
                    "After Outer Diameter in form " + common.findElement(outerDiaAfter).getText());

            common.log("Verifying Type shown correct in forms Before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(), creationOfParentWithChild.getInitialTypeValue(),
                    "Before Type in form " + common.findElement(typeBefore).getText());

            common.log("Verifying Type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(), creationOfParentWithChild.getNewTypeValue(),
                    "After Type in form " + common.findElement(typeAfter).getText());

            common.log("Verifying Width shown correct in forms Before");
            softAssert.assertEquals(common.findElement(widthBefore).getText(), creationOfParentWithChild.getInitialWidthValue(),
                    "Before Width in form " + common.findElement(widthBefore).getText());

            common.log("Verifying Width shown correct in forms After");
            softAssert.assertEquals(common.findElement(widthAfter).getText(), creationOfParentWithChild.getNewWidthValue(),
                    "After Width in form " + common.findElement(widthAfter).getText());

            common.pause(8);
            common.log("Verifying Bore diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(boreDiaBefore).getText(), creationOfParentWithChild.getInitialBoreDiaValue(),
                    "Before Bore diameter in form " + common.findElement(boreDiaBefore).getText());

            common.log("Verifying Bore diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(boreDiaAfter).getText(), creationOfParentWithChild.getNewBoreDiaValue(),
                    "After Bore diameter in form " + common.findElement(boreDiaAfter).getText());

            common.log("Verifying Designation shown correct in forms Before");
            softAssert.assertEquals(common.findElement(designationBefore).getText(), creationOfParentWithChild.getInitialDesignationValue(),
                    "Before Designation in form " + common.findElement(designationBefore).getText());

            common.log("Verifying Designation shown correct in forms After");
            softAssert.assertEquals(common.findElement(designationAfter).getText(), creationOfParentWithChild.getNewDesignationValue(),
                    "After Designation in form " + common.findElement(designationAfter).getText());

            common.log("Verifying No of Rows shown correct in forms Before");
            softAssert.assertEquals(common.findElement(noOfRowsBefore).getText(), creationOfParentWithChild.getInitialNoOfRowsValue(),
                    "Before No of Rows in form " + common.findElement(noOfRowsBefore).getText());

            common.log("Verifying No of Rows shown correct in forms After");
            softAssert.assertEquals(common.findElement(noOfRowsAfter).getText(), creationOfParentWithChild.getNewNoOfRowsValue(),
                    "After No of Rows in form " + common.findElement(noOfRowsAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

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
            // common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void verify_Process_Logs_In_Reviewers_Account_Duplicate_Warning(String getUserRecord, SoftAssert softAssert) throws Exception {

        common.refreshPage();
        common.pause(10);
        common.log("Click on Home tab");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);

        common.log("Click on InProgress tab");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, getUserRecord);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.findElement(statusReady).isDisplayed()) {
                common.findElement(processLogTitle).click();
            }

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(25);
            common.waitUntilElementToBeVisible(manufacturePartNumberBefore);
            common.log("Verifying Manufacturer Part Number shown correct in forms Before");
            softAssert.assertEquals(common.findElement(manufacturePartNumberBefore).getText(), creationOfParentWithChild.getManufacturerPartNumber().toUpperCase(),
                    "Before Manufacturer Part Number in form " + common.findElement(manufacturePartNumberBefore).getText());

            common.log("Verifying Manufacturer Part Number shown correct in forms After");
            softAssert.assertEquals(common.findElement(manufacturePartNumberAfter).getText(), creationOfParentWithChild.getNewManufacturerPartNumber(),
                    "After Manufacturer Part Number in form " + common.findElement(manufacturePartNumberAfter).getText());

            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButtonAfterEdit);
            //common.findElement(extractClassificationdataButton).click();
            common.pause(15);

            common.waitUntilElementToBeVisible(outerDiaBefore);

            common.log("Verifying Outer Diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(outerDiaBefore).getText(), creationOfParentWithChild.getInitialOuterDiaValue(),
                    "Before Outer Diameter in form " + common.findElement(outerDiaBefore).getText());

            common.log("Verifying Outer Diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(outerDiaAfter).getText(), creationOfParentWithChild.getNewOuterDiaValue(),
                    "After Outer Diameter in form " + common.findElement(outerDiaAfter).getText());

            common.log("Verifying Type shown correct in forms Before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(), creationOfParentWithChild.getInitialTypeValue(),
                    "Before Type in form " + common.findElement(typeBefore).getText());

            common.log("Verifying Type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(), creationOfParentWithChild.getNewTypeValue(),
                    "After Type in form " + common.findElement(typeAfter).getText());

            common.log("Verifying Width shown correct in forms Before");
            softAssert.assertEquals(common.findElement(widthBefore).getText(), creationOfParentWithChild.getInitialWidthValue(),
                    "Before Width in form " + common.findElement(widthBefore).getText());

            common.log("Verifying Width shown correct in forms After");
            softAssert.assertEquals(common.findElement(widthAfter).getText(), creationOfParentWithChild.getNewWidthValue(),
                    "After Width in form " + common.findElement(widthAfter).getText());

            common.pause(8);
            common.log("Verifying Bore diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(boreDiaBefore).getText(), creationOfParentWithChild.getInitialBoreDiaValue(),
                    "Before Bore diameter in form " + common.findElement(boreDiaBefore).getText());

            common.log("Verifying Bore diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(boreDiaAfter).getText(), creationOfParentWithChild.getNewBoreDiaValue(),
                    "After Bore diameter in form " + common.findElement(boreDiaAfter).getText());

            common.log("Verifying Designation shown correct in forms Before");
            softAssert.assertEquals(common.findElement(designationBefore).getText(), creationOfParentWithChild.getInitialDesignationValue(),
                    "Before Designation in form " + common.findElement(designationBefore).getText());

            common.log("Verifying Designation shown correct in forms After");
            softAssert.assertEquals(common.findElement(designationAfter).getText(), creationOfParentWithChild.getNewDesignationValue(),
                    "After Designation in form " + common.findElement(designationAfter).getText());

            common.log("Verifying No of Rows shown correct in forms Before");
            softAssert.assertEquals(common.findElement(noOfRowsBefore).getText(), creationOfParentWithChild.getInitialNoOfRowsValue(),
                    "Before No of Rows in form " + common.findElement(noOfRowsBefore).getText());

            common.log("Verifying No of Rows shown correct in forms After");
            softAssert.assertEquals(common.findElement(noOfRowsAfter).getText(), creationOfParentWithChild.getNewNoOfRowsValue(),
                    "After No of Rows in form " + common.findElement(noOfRowsAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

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
            // common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void verify_Process_Logs_In_Reviewers_Account_After_Edit(String getUserRecord, SoftAssert softAssert) throws Exception {

        common.refreshPage();
        common.pause(10);
        common.log("Click on InProgress tab");
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.log("Enter the value in search bar");
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, getUserRecord);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.waitUntilElementToBeVisible(processLogTitle);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            if (!common.findElement(statusReady).isDisplayed()) {
                common.findElement(processLogTitle).click();
            }

            //			common.pause(5);
            String status = common.waitUntilElementToBeVisible(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED", "Process Log Status verification Failed");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(25);
            common.waitUntilElementToBeVisible(manufacturePartNumberBefore);
            common.log("Verifying Manufacturer Part Number shown correct in forms Before");
            softAssert.assertEquals(common.findElement(manufacturePartNumberBefore).getText(), creationOfParentWithChild.getManufacturerPartNumber().toUpperCase(),
                    "Before Manufacturer Part Number in form " + common.findElement(manufacturePartNumberBefore).getText());

            common.log("Verifying Manufacturer Part Number shown correct in forms After");
            softAssert.assertEquals(common.findElement(manufacturePartNumberAfter).getText(), creationOfParentWithChild.getNewManufacturerPartNumber(),
                    "After Manufacturer Part Number in form " + common.findElement(manufacturePartNumberAfter).getText());

            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButtonAfterEdit);
            //common.findElement(extractClassificationdataButton).click();
            common.pause(15);

            common.waitUntilElementToBeVisible(outerDiaBefore);

            common.log("Verifying Outer Diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(outerDiaBefore).getText(), creationOfParentWithChild.getInitialOuterDiaValue(),
                    "Before Outer Diameter in form " + common.findElement(outerDiaBefore).getText());

            common.log("Verifying Outer Diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(outerDiaAfter).getText(), creationOfParentWithChild.getNewOuterDiaValue(),
                    "After Outer Diameter in form " + common.findElement(outerDiaAfter).getText());

            common.log("Verifying Type shown correct in forms Before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(), creationOfParentWithChild.getInitialTypeValue(),
                    "Before Type in form " + common.findElement(typeBefore).getText());

            common.log("Verifying Type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(), creationOfParentWithChild.getNewTypeValue(),
                    "After Type in form " + common.findElement(typeAfter).getText());

            common.log("Verifying Width shown correct in forms Before");
            softAssert.assertEquals(common.findElement(widthBefore).getText(), creationOfParentWithChild.getInitialWidthValue(),
                    "Before Width in form " + common.findElement(widthBefore).getText());

            common.log("Verifying Width shown correct in forms After");
            softAssert.assertEquals(common.findElement(widthAfter).getText(), creationOfParentWithChild.getNewWidthValue(),
                    "After Width in form " + common.findElement(widthAfter).getText());

            common.pause(8);
            common.log("Verifying Bore diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(boreDiaBefore).getText(), creationOfParentWithChild.getInitialBoreDiaValue(),
                    "Before Bore diameter in form " + common.findElement(boreDiaBefore).getText());

            common.log("Verifying Bore diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(boreDiaAfter).getText(), creationOfParentWithChild.getNewBoreDiaValue(),
                    "After Bore diameter in form " + common.findElement(boreDiaAfter).getText());

            common.log("Verifying Designation shown correct in forms Before");
            softAssert.assertEquals(common.findElement(designationBefore).getText(), creationOfParentWithChild.getInitialDesignationValue(),
                    "Before Designation in form " + common.findElement(designationBefore).getText());

            common.log("Verifying Designation shown correct in forms After");
            softAssert.assertEquals(common.findElement(designationAfter).getText(), creationOfParentWithChild.getNewDesignationValue(),
                    "After Designation in form " + common.findElement(designationAfter).getText());

            common.log("Verifying No of Rows shown correct in forms Before");
            softAssert.assertEquals(common.findElement(noOfRowsBefore).getText(), creationOfParentWithChild.getInitialNoOfRowsValue(),
                    "Before No of Rows in form " + common.findElement(noOfRowsBefore).getText());

            common.log("Verifying No of Rows shown correct in forms After");
            softAssert.assertEquals(common.findElement(noOfRowsAfter).getText(), creationOfParentWithChild.getNewNoOfRowsValue(),
                    "After No of Rows in form " + common.findElement(noOfRowsAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(10);

            common.log("Click on view email logs");

            common.jsClick(viewEmailLogs);
            common.waitUntilElementToBeVisible(viewDetailsHeader);

            List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
            common.log("Columns in email logs page : >>");
            for (WebElement e : eleColumns) {
                common.log("Value is: " + e.getText());
                // common.log(e.getText());
            }
            // common.pause(5);
            common.log("Close View email logs page ");
            common.jsClick(crossIconViewEmailLogs);
            // common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            // common.pause(5);
        }
    }

    public void Exact_Match_Duplicacy_Material_Final_approval(String RecordNumber) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.jsClick(inboxMenu);

        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.findElement(searchBoxInboxMenu).sendKeys(RecordNumber);
        common.pause(25);

        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.log("Approve option available");
        common.jsClick(approveBtn);
        common.pause(20);
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(15);

        common.waitForElementToBeClickable(driver, approveButton, 150);
        common.jsClick(approveButton);
        common.log("Click on Approve Button");
        common.pause(50);

        common.log("verified Data tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
//		common.waitUntilElementToBeVisible(successMessageToast);
//		String successStr = common.findElement(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

    }

    //Duplicate rule for warning

    public void verify_The_Error_After_Filling_Duplicate_Value(SoftAssert softAssert) throws Exception {

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(5);
        common.jsClick(dataTab);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(5);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.pause(5);
        common.waitUntilElementToBeVisible(flowList);

        common.waitUntilElementToBeVisible(duplicateRuleWithWarning);
        common.findElementBy(duplicateRuleWithWarning, "Click on Duplicate Rule With Warning").click();

        common.pause(20);

        common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        common.waitUntilElementToBeVisible(dropValue1);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-476", "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(8);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        common.pause(20);

        common.waitUntilElementToBeVisible(materialGroup);
        ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA-TC-476", "Material Group");
        common.findElement(materialGroup).sendKeys(getMatrialGroup.get(0));
        common.pause(20);
        common.findElement(materialGroup).sendKeys(Keys.DOWN);
        common.findElement(materialGroup).sendKeys(Keys.ENTER);
        String getValueOfMaterialGroup = common.findElement(materialGroup).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        ArrayList<String> getUnitOfWeightFieldInputField = Common.getColumnDataComponentTestData("QAA-TC-476", "Unit of weight");
        common.findElement(unitOfWeightFieldInputField).sendKeys(getUnitOfWeightFieldInputField.get(0));
        common.pause(20);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.DOWN);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.ENTER);
        common.pause(8);
        String getValueOfUnitWeight = common.findElement(unitOfWeightFieldInputField).getAttribute("value");
        creationOfParentWithChild.setUnitOfWeight(getValueOfUnitWeight);
        common.log("Value under Unit of Weight is " + creationOfParentWithChild.getUnitOfWeight());

        common.waitUntilElementToBeVisible(volumeUnitField);
        ArrayList<String> getVolumeUnitField = Common.getColumnDataComponentTestData("QAA-TC-476", "Volume Unit");
        common.findElement(volumeUnitField).sendKeys(getVolumeUnitField.get(0));
        common.pause(8);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
        String getValueOfVolumUnit = common.findElement(volumeUnitField).getAttribute("value");
        creationOfParentWithChild.setVolumeUnit(getValueOfVolumUnit);
        common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());

        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(manufacturerField);
        ArrayList<String> getManufacturepartNumber = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Manufacturer Part Number");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturepartNumber.get(0));
        common.findElement(manufacturerField).sendKeys(creationOfParentWithChild.getManufacturerPartNumber());
        common.log("Get Long Description Value: " + getManufacturepartNumber.get(0));
        String getValueOfManufacturePartNumber = common.findElement(manufacturerField).getAttribute("value");
        common.log("Value under Manufacturer Part Number is " + getValueOfManufacturePartNumber);

        common.waitUntilElementToBeVisible(materialDescription);
        ArrayList<String> getmaterialDescription = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Material Description");
        creationOfParentWithChild.setMaterialDesc(getmaterialDescription.get(0));
        common.findElement(materialDescription).sendKeys(creationOfParentWithChild.getMaterialDesc());
        common.log("Get Long Description Value: " + getmaterialDescription.get(0));

        common.log("Value under material Description is " + getmaterialDescription.get(0));

        common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField);
        ArrayList<String> getbaseUnitOfMeasureInputField = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Base Unit of Measure");
        common.findElement(baseUnitOfMeasureInputField).sendKeys(getbaseUnitOfMeasureInputField.get(0));
        common.pause(20);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        String getValueOfbaseUnitOfMeasureInputField = common.findElement(baseUnitOfMeasureInputField)
                .getAttribute("value");
        creationOfParentWithChild.setbaseUnitOfMeasureInputField(getValueOfbaseUnitOfMeasureInputField);
        common.log("Value under Base Unit of Measure is " + creationOfParentWithChild.getbaseUnitOfMeasureInputField());

        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-476", "Industry Sector");
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.pause(20);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

        fill_data_to_generate_long_Description();
        common.pause(15);

        String getValueOfLongDescription = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDescription(getValueOfLongDescription);
        System.out.println(getValueOfLongDescription);

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.pause(25);

        common.waitUntilElementToBeVisible(continueButton);
        common.log("Verify that Continue button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(continueButton).isDisplayed(), "Continue Button is displayed");

        common.log("Verify Match header is found");
        common.waitUntilElementToBeVisible(headerMatch);
        softAssert.assertEquals(common.findElement(headerMatch).getText().trim(), "Match", "Match Header is not available");

        common.log("Verify Object Number header is found");
        common.waitUntilElementToBeVisible(headerObjectNumber);
        softAssert.assertEquals(common.findElement(headerObjectNumber).getText().trim(), "Object Number", "Object Number Header is not available");

        common.log("Verify Material Type header is found");
        common.waitUntilElementToBeVisible(headerMaterialType);
        softAssert.assertEquals(common.findElement(headerMaterialType).getText().trim(), "Material Type", "Material type Header is not available");

        common.log("Verify Long Description header is found");
        common.waitUntilElementToBeVisible(headerLongDescription);
        softAssert.assertEquals(common.findElement(headerLongDescription).getText().trim(), "Long Description", "Long Description Header is not available");

        common.pause(10);

        common.log("Click on Continue button");
        common.jsClick(continueButton);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);

    }

    public void verify_Warning_Message_In_reviewer_After_apporve(String getUserRecord, SoftAssert softAssert) throws IOException, InterruptedException {

        common.waitUntilElementToBeVisible(homeTab);
        common.waitForElementToBeClickable(driver, homeTab, 30);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);

        if(!inboxHeading.isDisplayed()) {
            common.findElementBy(inboxMenu, "Click on Inbox menu again").click();
        }

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar and search value: " + getUserRecord).click();
        common.findElement(searchBoxInboxMenu).sendKeys(getUserRecord);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(25);

        fill_New_data_for_Record_in_Reviewer();

        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);

        common.pause(50);

        if (common.isElementDisplayed(continueButton)) {
            common.waitUntilElementToBeVisible(continueButton);
            common.log("Verify that Continue button should present after click on Submit button");
            softAssert.assertTrue(common.findElement(continueButton).isDisplayed(), "Continue Button is displayed");

            common.log("Verify Match header is found");
            common.waitUntilElementToBeVisible(headerMatch);
            softAssert.assertEquals(common.findElement(headerMatch).getText().trim(), "Match", "Match Header is not available");

            common.log("Verify Object Number header is found");
            common.waitUntilElementToBeVisible(headerObjectNumber);
            softAssert.assertEquals(common.findElement(headerObjectNumber).getText().trim(), "Object Number", "Object Number Header is not available");

            common.log("Verify Material Type header is found");
            common.waitUntilElementToBeVisible(headerMaterialType);
            softAssert.assertEquals(common.findElement(headerMaterialType).getText().trim(), "Material Type", "Material type Header is not available");

            common.log("Verify Long Description header is found");
            common.waitUntilElementToBeVisible(headerLongDescription);
            softAssert.assertEquals(common.findElement(headerLongDescription).getText().trim(), "Long Description", "Long Description Header is not available");

            common.pause(10);

            common.log("Click on Continue button");
            common.jsClick(continueButton);
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");

    }

    public void verify_Warning_Message_in_Approval(String RecordNumber, SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.findElement(searchBoxInboxMenu).sendKeys(RecordNumber);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(approveBtn);
        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(15);

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.pause(25);

        common.waitUntilElementToBeVisible(continueButton);
        common.log("Verify that Continue button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(continueButton).isDisplayed(), "Continue Button is displayed");

        common.log("Verify Match header is found");
        common.waitUntilElementToBeVisible(headerMatch);
        softAssert.assertEquals(common.findElement(headerMatch).getText().trim(), "Match", "Match Header is not available");

        common.log("Verify Object Number header is found");
        common.waitUntilElementToBeVisible(headerObjectNumber);
        softAssert.assertEquals(common.findElement(headerObjectNumber).getText().trim(), "Object Number", "Object Number Header is not available");

        common.log("Verify Material Type header is found");
        common.waitUntilElementToBeVisible(headerMaterialType);
        softAssert.assertEquals(common.findElement(headerMaterialType).getText().trim(), "Material Type", "Material type Header is not available");

        common.log("Verify Long Description header is found");
        common.waitUntilElementToBeVisible(headerLongDescription);
        softAssert.assertEquals(common.findElement(headerLongDescription).getText().trim(), "Long Description", "Long Description Header is not available");

        common.pause(10);

        common.log("Click on Continue button");
        common.waitUntilElementToBeVisible(continueButton);
        common.jsClick(continueButton);

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display:  " + successStr);

    }

    public void verify_Summary_at_Initiator_after_approval_Warning(String recordNumber, SoftAssert softAssert) throws Exception {
        common.pause(10);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.log("Click on Data tab");
        common.jsClick(dataTab);
        common.pause(20);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }
        common.waitUntilElementToBeVisible(materialMaster);
        common.log("Select Material master dataset");
        common.jsClick(materialMaster);
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.log("Click on view dropdown icon");
            common.jsClick(viewDropDownIcon);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.log("Click on Default view option");
            common.jsClick(defaultViewOption);
            common.pause(5);
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Record number in search Box: " + recordNumber);
        common.type(searchButton, recordNumber);
        common.waitUntilElementToBeVisible(applyButton);
        common.log("Click on apply");
        common.jsClick(applyButton);
        common.pause(20);

        common.waitUntilElementToBeVisible(statusOfRecord);
        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(duplicateRuleWithWarning);
        common.jsClick(duplicateRuleWithWarning);
        common.log("Click on Duplicate Rule with warning");

        common.pause(50);
        common.waitUntilElementToBeVisible(materialTypeOneColumn);

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialTypeOneColumn.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Material Group shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroupOneColumn.getAttribute("value"),
                "Material Group in form :  " + creationOfParentWithChild.getMaterialGroup());

        common.log("Verifying Industry Sector shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySector.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

        common.log("Verifying Long Description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLongDescription().trim(), longDescriptionAutoGenerated.getAttribute("value").trim(),
                "Long Description in form :  " + creationOfParentWithChild.getLongDescription());

        common.log("Verifying Manufacturer Part Number shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getNewManufacturerPartNumber(), manufacturerPartNum.getAttribute("value").trim(),
                "Manufacturer Part Number in form :  " + creationOfParentWithChild.getNewManufacturerPartNumber());

        common.log("Verifying Unit of Weight shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getUnitOfWeight(), unitOfWeightFieldInputField.getAttribute("value").trim(),
                "Unit of Weight in form :  " + creationOfParentWithChild.getUnitOfWeight());

        common.log("Verifying Volume of Unit shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getVolumeUnit(), volumeUnitField.getAttribute("value").trim(),
                "Volume of Unit in form :  " + creationOfParentWithChild.getVolumeUnit());

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
    }

    public void verify_The_Error_After_Filling_Duplicate_Value_After_Edit(SoftAssert softAssert) throws Exception {

        String keysPressed = Keys.chord(Keys.CONTROL, Keys.BACK_SPACE);

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.jsClick(actionIconForFirstValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(edit);
        common.jsClick(edit);
        common.log("Click on Edit Button");

        common.log("Click on Duplicate rule for warning");
        common.waitUntilElementToBeVisible(duplicateRuleWithWarning);
        common.jsClick(duplicateRuleWithWarning);
        common.pause(40);
        common.waitUntilElementToBeVisible(headerData);

        fill_data_to_generate_long_Description_After_Edit();
        common.pause(15);

        common.waitUntilElementToBeVisible(manufacturerField);
        common.findElement(manufacturerField).click();
        common.log("Enter the value of manufacture part number");
        ArrayList<String> getManufacturepartNumber = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Manufacturer Part Number");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturepartNumber.get(0));
        common.findElement(manufacturerField).sendKeys(keysPressed);
        common.type(manufacturerField, getManufacturepartNumber.get(0));
        String getValueOfManufacturePartNumber = common.findElement(manufacturerField).getAttribute("value");
        common.log("Value under Manufacturer Part Number is " + getValueOfManufacturePartNumber);

        String getValueOfLongDescription = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDescription(getValueOfLongDescription);
        System.out.println(getValueOfLongDescription);

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on Save Button");
        common.jsClick(uSaveBtn);

        common.pause(125);

        common.waitUntilElementToBeVisible(continueButton);
        common.log("Verify that Continue button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(continueButton).isDisplayed(), "Continue Button is displayed");

        common.log("Verify Match header is found");
        common.waitUntilElementToBeVisible(headerMatch);
        softAssert.assertEquals(common.findElement(headerMatch).getText().trim(), "Match", "Match Header is not available");

        common.log("Verify Object Number header is found");
        common.waitUntilElementToBeVisible(headerObjectNumber);
        softAssert.assertEquals(common.findElement(headerObjectNumber).getText().trim(), "Object Number", "Object Number Header is not available");

        common.log("Verify Material Type header is found");
        common.waitUntilElementToBeVisible(headerMaterialType);
        softAssert.assertEquals(common.findElement(headerMaterialType).getText().trim(), "Material Type", "Material type Header is not available");

        common.log("Verify Long Description header is found");
        common.waitUntilElementToBeVisible(headerLongDescription);
        softAssert.assertEquals(common.findElement(headerLongDescription).getText().trim(), "Long Description", "Long Description Header is not available");

        common.pause(10);

        common.log("Click on Continue button");
        common.jsClick(continueButton);
        common.pause(40);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");

    }

    public void view_ProcessLog_for_that_record_After_Edit(SoftAssert softAssert) throws Exception {

        goToFunctionLocationSection();

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Automation number in search Box");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        if (!common.isElementDisplayed(recordFound)) {

            common.waitForElementToBeClickable(driver, idOption, 150);
            common.jsClick(idOption);
            common.log("Select ID option");
        }
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitleNew)) {
            common.waitUntilElementToBeVisible(processLogTitleNew);
            String pLog = common.findElement(processLogTitleNew).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitleNew);

            //			common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(25);
            common.waitUntilElementToBeVisible(manufacturePartNumberBefore);
            common.log("Verifying Manufacturer Part Number shown correct in forms Before");
            softAssert.assertEquals(common.findElement(manufacturePartNumberBefore).getText(), creationOfParentWithChild.getNewManufacturerPartNumber(),
                    "Before Manufacturer Part Number in form " + common.findElement(manufacturePartNumberBefore).getText());

            common.log("Verifying Manufacturer Part Number shown correct in forms After");
            softAssert.assertEquals(common.findElement(manufacturePartNumberAfter).getText(), creationOfParentWithChild.getManufacturerPartNumber(),
                    "After Manufacturer Part Number in form " + common.findElement(manufacturePartNumberAfter).getText());

            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButtonAfterEdit);
            common.pause(15);

            common.waitUntilElementToBeVisible(outerDiaBefore);

            common.log("Verifying Outer Diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(outerDiaBefore).getText(), creationOfParentWithChild.getNewOuterDiaValue(),
                    "Before Outer Diameter in form " + common.findElement(outerDiaBefore).getText());

            common.log("Verifying Outer Diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(outerDiaAfter).getText(), creationOfParentWithChild.getInitialOuterDiaValue(),
                    "After Outer Diameter in form " + common.findElement(outerDiaAfter).getText());

            common.log("Verifying Type shown correct in forms Before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(), creationOfParentWithChild.getNewTypeValue(),
                    "Before Type in form " + common.findElement(typeBefore).getText());

            common.log("Verifying Type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(), creationOfParentWithChild.getInitialTypeValue(),
                    "After Type in form " + common.findElement(typeAfter).getText());

            common.log("Verifying Width shown correct in forms Before");
            softAssert.assertEquals(common.findElement(widthBefore).getText(), creationOfParentWithChild.getNewWidthValue(),
                    "Before Width in form " + common.findElement(widthBefore).getText());

            common.log("Verifying Width shown correct in forms After");
            softAssert.assertEquals(common.findElement(widthAfter).getText(), creationOfParentWithChild.getInitialWidthValue(),
                    "After Width in form " + common.findElement(widthAfter).getText());

            common.log("Verifying Bore diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(boreDiaBefore).getText(), creationOfParentWithChild.getNewBoreDiaValue(),
                    "Before Bore diameter in form " + common.findElement(boreDiaBefore).getText());

            common.log("Verifying Bore diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(boreDiaAfter).getText(), creationOfParentWithChild.getInitialBoreDiaValue(),
                    "After Bore diameter in form " + common.findElement(boreDiaAfter).getText());

            common.log("Verifying Designation shown correct in forms Before");
            softAssert.assertEquals(common.findElement(designationBefore).getText(), creationOfParentWithChild.getNewDesignationValue(),
                    "Before Designation in form " + common.findElement(designationBefore).getText());

            common.log("Verifying Designation shown correct in forms After");
            softAssert.assertEquals(common.findElement(designationAfter).getText(), creationOfParentWithChild.getInitialDesignationValue(),
                    "After Designation in form " + common.findElement(designationAfter).getText());

            common.log("Verifying No of Rows shown correct in forms Before");
            softAssert.assertEquals(common.findElement(noOfRowsBefore).getText(), creationOfParentWithChild.getNewNoOfRowsValue(),
                    "Before No of Rows in form " + common.findElement(noOfRowsBefore).getText());

            common.log("Verifying No of Rows shown correct in forms After");
            softAssert.assertEquals(common.findElement(noOfRowsAfter).getText(), creationOfParentWithChild.getInitialNoOfRowsValue(),
                    "After No of Rows in form " + common.findElement(noOfRowsAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            // common.pause(5);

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
            // common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }

    }

    public void fill_data_to_generate_long_Description_After_Edit() throws IOException, InterruptedException {
        common.log("Inside fill_data_on_transaction_screen");

        common.scrollToElement(headerData);

        common.pause(5);

        String keysPressed = Keys.chord(Keys.CONTROL, Keys.BACK_SPACE);
        common.pause(5);

        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("QAA-TC-476", "Type");
        common.log("Select Class attribute type");
        common.findElementBy(classAttType, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialTypeValue(getAttType.get(0));
        common.log("Get Class attribute type from Excel: " + getAttType.get(0));
        common.findElement(classAttType).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElement(classAttType).sendKeys(getAttType.get(0));
        common.pause(10);

        ArrayList<String> getAttOuterDiameter = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Outer Diameter");
        common.log("Select Class attribute Outer diameter");
        common.findElementBy(classAttOuterDiameter, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialOuterDiaValue(getAttOuterDiameter.get(0));
        common.log("Get Class attribute Outer diameter from Excel: " + getAttOuterDiameter.get(0));
        common.findElement(classAttOuterDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttOuterDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElement(classAttOuterDiameter).sendKeys(getAttOuterDiameter.get(0));
        common.pause(10);

        ArrayList<String> getAttWidth = Common.getColumnDataComponentTestData("QAA-TC-476", "Width");
        common.log("Select Class attribute width");
        common.findElementBy(classAttWidth, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialWidthValue(getAttWidth.get(0));
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(0));
        common.findElement(classAttWidth).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElement(classAttWidth).sendKeys(getAttWidth.get(0));
        common.pause(10);

        ArrayList<String> getDesignation = Common.getColumnDataComponentTestData("QAA-TC-476", "Designation");
        common.log("Select Class attribute Designation");
        common.findElementBy(classAttDesignation, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialDesignationValue(getDesignation.get(0));
        common.log("Get Class attribute Designation from Excel: " + getDesignation.get(0));
        common.findElement(classAttDesignation).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttDesignation).sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElement(classAttDesignation).sendKeys(getDesignation.get(0));
        common.pause(10);

        ArrayList<String> getAttNoOfRows = Common.getColumnDataComponentTestData("QAA-TC-476", "No of Rows");
        common.log("Select Class attribute NO OF ROWS");
        common.findElementBy(classAttNoOfRows, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialNoOfRowsValue(getAttNoOfRows.get(0));
        common.log("Get Class attribute NO OF ROWS from Excel: " + getAttNoOfRows.get(0));
        common.findElement(classAttNoOfRows).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttNoOfRows).sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElement(classAttNoOfRows).sendKeys(getAttNoOfRows.get(0));
        common.pause(15);

        ArrayList<String> getAttBoreDiameter = Common.getColumnDataComponentTestData("QAA-TC-476", "Bore Diameter");
        common.log("Select Class attribute BORE DIAMETER");
        common.jsClick(classAttBoreDiameter);
        common.pause(10);
        creationOfParentWithChild.setInitialBoreDiaValue(getAttBoreDiameter.get(0));
        common.log("Get Class attribute BORE DIAMETER from Excel: " + getAttBoreDiameter.get(0));
        common.findElement(classAttBoreDiameter).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttBoreDiameter).sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElement(classAttBoreDiameter).sendKeys(getAttBoreDiameter.get(0));
        common.pause(40);

    }

    public void verify_The_Error_After_Filling_Duplicate_Value_After_Edit_in(SoftAssert softAssert) throws Exception {

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(edit);
        common.jsClick(edit);
        common.log("Click on Edit Button");
        common.pause(10);

        common.log("Click on Duplicate Check option");
        common.waitUntilElementToBeVisible(duplicateCheck);
        common.jsClick(duplicateCheck);
        common.pause(40);

        common.waitUntilElementToBeVisible(headerData);

        fill_data_to_generate_long_Description_After_Edit();
        common.pause(15);

        common.waitUntilElementToBeVisible(manufacturerField);
        ArrayList<String> getManufacturepartNumber = Common.getColumnDataComponentTestData("QAA-TC-476",
                "Manufacturer Part Number");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturepartNumber.get(0));
        common.findElement(manufacturerField).sendKeys(creationOfParentWithChild.getManufacturerPartNumber());
        common.log("Get Long Description Value: " + getManufacturepartNumber.get(0));
        String getValueOfManufacturePartNumber = common.findElement(manufacturerField).getAttribute("value");
        common.log("Value under Manufacturer Part Number is " + getValueOfManufacturePartNumber);

        String getValueOfLongDescription = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDescription(getValueOfLongDescription);
        System.out.println(getValueOfLongDescription);
        common.pause(30);

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on Save Button");
        common.jsClick(uSaveBtn);

        common.pause(30);

        common.log("wait for Ignore button");
        common.pause(10);
        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.waitUntilElementToBeVisible(headerMatch);
        softAssert.assertEquals(common.findElement(headerMatch).getText().trim(), "Match", "Match Header is not available");

        common.log("Verify Object Number header is found");
        common.waitUntilElementToBeVisible(headerObjectNumber);
        softAssert.assertEquals(common.findElement(headerObjectNumber).getText().trim(), "Object Number", "Object Number Header is not available");

        common.log("Verify Material Type header is found");
        common.waitUntilElementToBeVisible(headerMaterialType);
        softAssert.assertEquals(common.findElement(headerMaterialType).getText().trim(), "Material Type", "Material type Header is not available");

        common.log("Verify Long Description header is found");
        common.waitUntilElementToBeVisible(headerLongDescription);
        softAssert.assertEquals(common.findElement(headerLongDescription).getText().trim(), "Long Description", "Long Description Header is not available");

        common.pause(10);

        common.log("Verify Duplicate Long description Found ");
        common.waitUntilElementToBeVisible(duplicateLongDescription);
        softAssert.assertEquals(common.findElement(duplicateLongDescription).getText().replaceAll("//s", " "), creationOfParentWithChild.getLongDescription(), "Duplicate record are not available");
        String DuplicateLongDescription = common.findElementBy(duplicateLongDescription, "Getting Duplicate Description").getText();
        common.log("Duplicate record is :  " + DuplicateLongDescription);
        common.pause(20);

        common.jsClick(ignoreButton);
        common.log("Click on ignore button");
        common.pause(20);

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button").getText();
        common.log("Error message is :  " + strProcessLog);

        fill_New_data_for__Record();

        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on Save  Button");
        common.jsClick(uSaveBtn);
        common.pause(50);
        if (common.isElementDisplayed(duplicateRecordHeader)) {

            common.log("Duplicate records");
            common.jsClick(ignoreDuplicateRecord);
            common.log("Click on Ignore button");
            common.pause(20);
        } else {

            common.log("No duplicate records");
        }

    }

    public void view_ProcessLog_for_that_record_edit(SoftAssert softAssert) throws Exception {

        goToFunctionLocationSection();

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Record number in search Box");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.pause(20);

        if (!common.isElementDisplayed(recordFound)) {

            common.waitForElementToBeClickable(driver, idOption, 150);
            common.jsClick(idOption);
            common.log("Select ID option");
        }
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.jsClick(actionIconForFirstValue);
        common.pause(5);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitleNew)) {
            common.waitUntilElementToBeVisible(processLogTitleNew);
            String pLog = common.findElement(processLogTitleNew).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitleNew).click();

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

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

    public void ignore_Word_Creation(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.pause(5);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(5);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.pause(5);
        common.waitUntilElementToBeVisible(flowList);

        common.waitUntilElementToBeVisible(duplicateCheckIgnoreWord);
        common.log("Click on Duplicate rule with Ignore word option");
        common.jsClick(duplicateCheckIgnoreWord);
        common.pause(20);

        // Material type
        common.waitUntilElementToBeVisible(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA_TC_741", "Material Type");
        common.jsClick(materialType);
        common.pause(20);
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(20);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());
        common.pause(5);

        // Material Group
        common.waitUntilElementToBeVisible(materialGroup);
        ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA_TC_741", "Material Group");
        common.pause(20);
        common.findElement(materialGroup).sendKeys(getMatrialGroup.get(0));
        common.pause(8);
        common.findElement(materialGroup).sendKeys(Keys.DOWN);
        common.findElement(materialGroup).sendKeys(Keys.ENTER);
        String getValueOfMaterialGroup = common.findElement(materialGroup).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());
        common.pause(5);

        // Unit of weight
        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        ArrayList<String> getUnitOfWeightFieldInputField = Common.getColumnDataComponentTestData("QAA_TC_741",
                "Unit of weight");
        common.pause(20);
        common.findElement(unitOfWeightFieldInputField).sendKeys(getUnitOfWeightFieldInputField.get(0));
        common.pause(20);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.DOWN);
        common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.ENTER);
        String getValueOfUnitWeight = common.findElement(unitOfWeightFieldInputField).getAttribute("value");
        creationOfParentWithChild.setUnitOfWeight(getValueOfUnitWeight);
        common.log("Value under Unit of Weight is " + creationOfParentWithChild.getUnitOfWeight());
        common.pause(5);

        // volume unit
        common.waitUntilElementToBeVisible(volumeUnitField);
        ArrayList<String> getVolumeUnitField = Common.getColumnDataComponentTestData("QAA_TC_741", "Volume Unit");
        common.pause(20);
        common.findElement(volumeUnitField).sendKeys(getVolumeUnitField.get(0));
        common.pause(8);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
        String getValueOfVolumUnit = common.findElement(volumeUnitField).getAttribute("value");
        creationOfParentWithChild.setVolumeUnit(getValueOfVolumUnit);
        common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());
        common.pause(5);

        // Automation number
        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);
        common.pause(5);

        // Manufacturer part number
        common.waitUntilElementToBeVisible(manufacturerField);
        ArrayList<String> getManufacturepartNumber = Common.getColumnDataComponentTestData("QAA_TC_741",
                "Manufacturer Part Number");
        common.pause(20);
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturepartNumber.get(0));
        common.findElement(manufacturerField).sendKeys(creationOfParentWithChild.getManufacturerPartNumber());
        common.log("Get Long Description Value: " + getManufacturepartNumber.get(0));
        String getValueOfManufacturePartNumber = common.findElement(manufacturerField).getAttribute("value");
        common.log("Value under Manufacturer Part Number is " + getValueOfManufacturePartNumber);
        common.pause(5);

        // industry sector
        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA_TC_741", "Industry Sector");
        common.pause(20);
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.pause(8);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());
        common.pause(5);

        fill_Data_To_Generate_Long_Description_Ignore_Word();

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.pause(50);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Material Type header is found");
        common.findElementBy(headerMaterialType, "Material Type header is found");
        common.log("Verify Long Description or Short Description header is found");
        common.findElementBy(headerLongDescription, "Long Description header is found");
        common.findElementBy(duplicateFirstPerc, "100% duplicate percentage found");

        common.pause(10);

        common.jsClick(ignoreButton);
        common.log("Click on ignore button");
        common.pause(30);

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button")
                .getText();
        common.log("Error message is :  " + strProcessLog);

        fill_Data_To_Generate_Long_Description_Ignore_Word_Randomdata();

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.pause(40);

        common.waitUntilElementToBeVisible(continueButton);
        common.log("Verify that Continue button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(continueButton).isDisplayed(), "Continue Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Material Type header is found");
        common.findElementBy(headerMaterialType, "Material Type header is found");
        common.log("Verify Long Description or Short Description header is found");
        common.findElementBy(headerLongDescription, "Long Description header is found");
        common.findElementBy(duplicateWarningPerc, "50% duplicate percentage found");

        common.log("Click on Continue button");
        common.jsClick(continueButton);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        common.log("Data tab verified");

        verify_Process_logs(softAssert);

    }

    public void fill_Data_To_Generate_Long_Description_Ignore_Word() throws IOException, InterruptedException {
        common.log("Inside fill_data_on_transaction_screen");

        common.scrollToElement(headerData);

        common.pause(5);

        @SuppressWarnings("static-access")
        ArrayList<String> getClassField = common.getColumnDataComponentTestData("QAA_TC_741", "Material Class");
        common.log("Select Class");
        common.findElementBy(classField, "Click on view dropdown icon").click();
        common.waitUntilElementToBeVisible(dropValue);
        common.log("Get Class from Excel: " + getClassField.get(0));
        common.type(classField, getClassField.get(0));
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        common.pause(5);

        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("QAA_TC_741", "Type");
        common.log("Select Class attribute type");
        common.log("Click on view dropdown icon");
        common.waitUntilElementToBeVisible(classAttType);
        common.jsClick(classAttType);
        common.pause(5);
        creationOfParentWithChild.setInitialTypeValue(getAttType.get(0));
        common.log("Get Class attribute type from Excel: " + getAttType.get(0));
        common.findElement(classAttType).sendKeys(getAttType.get(0));
        common.pause(15);

        @SuppressWarnings("static-access")
        ArrayList<String> getAttWidth = common.getColumnDataComponentTestData("QAA_TC_741", "Width");
        common.log("Select Class attribute width");
        common.jsClick(classAttWidth);
        creationOfParentWithChild.setInitialWidthValue(getAttWidth.get(0));
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(0));
        common.findElement(classAttWidth).sendKeys(getAttWidth.get(0));
        common.pause(15);

    }

    public void fill_Data_To_Generate_Long_Description_Ignore_Word_Randomdata()
            throws IOException, InterruptedException {
        common.log("Inside fill_data_for_Copied_Record");

        String keysPressed = Keys.chord(Keys.CONTROL, Keys.BACK_SPACE);
        common.pause(5);

        common.log("Select Class attribute type");
        String typeValue = common.generateRandomNumber(6);
        creationOfParentWithChild.setInitialTypeValue(typeValue);
        common.jsClick(classAttType);
        common.log("Get Class attribute type from Excel: " + typeValue);
        common.findElement(classAttType).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttType, typeValue);
        common.pause(5);

        common.log("Select Class attribute width");
        String widthValue = common.generateRandomNumber(6);
        creationOfParentWithChild.setInitialWidthValue(widthValue);
        common.jsClick(classAttWidth);
        common.log("Get Class attribute width from Excel: " + widthValue);
        common.findElement(classAttWidth).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttWidth, widthValue);
        common.pause(5);

        common.log("Enter the value of manufacture part number");
        common.jsClick(manufacturerField);
        String manufaturePartNo = common.generateRandomNumber(5);
        creationOfParentWithChild.setManufacturerPartNumber(manufaturePartNo);
        common.findElement(manufacturerField).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(manufacturerField, manufaturePartNo);
        common.pause(25);

    }

    public void verify_Process_logs(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(50);
        common.waitUntilElementToBeVisible(getRecordNumber);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            // common.pause(5);

            common.pause(25);
            //common.waitUntilElementToBeVisible(manufacturePartNumberBefore);
            common.log("Verifying Manufacturer Part Number shown correct in forms Before");
            softAssert.assertEquals(common.findElement(manufacturePartNumberBefore).getText(), "",
                    "Before Manufacturer Part Number in form "
                            + common.findElement(manufacturePartNumberBefore).getText());

            common.log("Verifying Manufacturer Part Number shown correct in forms After");
            softAssert.assertEquals(common.findElement(manufacturePartNumberAfter).getText(),
                    creationOfParentWithChild.getManufacturerPartNumber(), "After Manufacturer Part Number in form "
                            + common.findElement(manufacturePartNumberAfter).getText());

            // Base unit of measure before
            if (common.isElementDisplayed(basicUnitOfMeasureBefore)) {
                common.log("Verifying Basic unit of measure value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(basicUnitOfMeasureBefore).getText(), "",
                        "Before Basic unit of measure value  in form "
                                + common.findElement(basicUnitOfMeasureBefore).getText());

                // Base unit of measure after
                common.log("Verifying Basic unit of measure value shown correct in forms After");
                softAssert.assertEquals(common.findElement(basicUnitOfMeasureAfter).getText(),
                        creationOfParentWithChild.getBasicUnitOfMeasure().split(" -- ")[0].trim(),
                        "After Basic unit of measure value in form "
                                + common.findElement(basicUnitOfMeasureAfter).getText());
            }
            // Industry sector before
            if (common.isElementDisplayed(industrySectorBefore)) {
                common.log("Verifying Industry Sector value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(industrySectorBefore).getText(), "",
                        "Before Industry Sector value  in form " + common.findElement(industrySectorBefore).getText());

                // Industry sector after
                common.log("Verifying Industry Sector value shown correct in forms After");
                softAssert.assertEquals(common.findElement(industrySectorAfter).getText(),
                        creationOfParentWithChild.getIndustrySector().split(" -- ")[0].trim(),
                        "After Industry Sector value in form " + common.findElement(industrySectorAfter).getText());
            }
            // Material group before
            if (common.isElementDisplayed(materialGroupBefore)) {
                common.log("Verifying Material Group value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(materialGroupBefore).getText(), "",
                        "Before Material Group value  in form " + common.findElement(materialGroupBefore).getText());

                // Material Group after
                common.log("Verifying Material Group value shown correct in forms After");
                softAssert.assertEquals(common.findElement(materialGroupAfter).getText(),
                        creationOfParentWithChild.getMaterialGroup().split(" -- ")[0].trim(),
                        "After Material Group value in form " + common.findElement(materialGroupAfter).getText());
            }
            // Material type before
            if (common.isElementDisplayed(materialTypeBefore)) {
                common.log("Verifying Material Type value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(materialTypeBefore).getText(), "",
                        "Before Material Type value  in form " + common.findElement(materialTypeBefore).getText());

                // Material type after
                common.log("Verifying Material Type value shown correct in forms After");
                softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),
                        creationOfParentWithChild.getMaterialType().split(" -- ")[0].trim(),
                        "After Material Type value in form " + common.findElement(materialTypeAfter).getText());
            }
            // Volume unit before
            if (common.isElementDisplayed(volumeUnitBefore)) {
                common.log("Verifying Volume unit value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(volumeUnitBefore).getText(), "",
                        "Before Volume unit value  in form " + common.findElement(volumeUnitBefore).getText());

                // Volume unit after
                common.log("Verifying Volume unit value shown correct in forms After");
                softAssert.assertEquals(common.findElement(volumeUnitAfter).getText(),
                        creationOfParentWithChild.getVolumeUnit().split(" -- ")[0].trim(),
                        "After Volume unit value in form " + common.findElement(volumeUnitAfter).getText());
            }
            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButtonAfterEdit);
            common.pause(15);

            common.log("Verifying Type shown correct in forms Before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(), "-",
                    "Before Type in form " + common.findElement(typeBefore).getText());

            common.log("Verifying Type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(),
                    creationOfParentWithChild.getInitialTypeValue(),
                    "After Type in form " + common.findElement(typeAfter).getText());

            common.log("Verifying Width shown correct in forms Before");
            softAssert.assertEquals(common.findElement(widthBefore).getText(), "-",
                    "Before Width in form " + common.findElement(widthBefore).getText());

            common.log("Verifying Width shown correct in forms After");
            softAssert.assertEquals(common.findElement(widthAfter).getText(),
                    creationOfParentWithChild.getInitialWidthValue(),
                    "After Width in form " + common.findElement(widthAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);

            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            // common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }
    }

    public void ignore_Word_Reviewer_Approver(SoftAssert softAssert) throws IOException, InterruptedException {

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(15);

        fill_Data_To_Generate_Short_Description_Ignore_Word_Reviewer();

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.pause(50);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Material Type header is found");
        common.findElementBy(headerMaterialType, "Material Type header is found");
        common.log("Verify Long Description or Short Description header is found");
        common.findElementBy(headerLongDescription, "Long Description header is found");
        common.findElementBy(duplicateSecondPerc, "98% duplicate percentage found");

        common.pause(10);

        common.findElementBy(ignoreButton, "Click on ignore button").click();
        common.pause(30);

        boolean value = common.isElementDisplayed(errorMessage);
        softAssert.assertFalse(value);
        String strProcessLog = common.findElementBy(errorMessage, "Getting Error message after click on ignore button")
                .getText();
        common.log("Error message is :  " + strProcessLog);

        clear_Field_Value();
        fill_Data_To_Generate_Long_Description_Ignore_Word_Randomdata();

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.pause(40);

        common.waitUntilElementToBeVisible(ignoreButton);
        common.log("Verify that Ignore button should present after click on Submit button");
        softAssert.assertTrue(common.findElement(ignoreButton).isDisplayed(), "Ignore Button is displayed");

        common.log("Verify Match header is found");
        common.findElementBy(headerMatch, "Match header is found");
        common.log("Verify Object Number header is found");
        common.findElementBy(headerObjectNumber, "Object Number header is found");
        common.log("Verify Material Type header is found");
        common.findElementBy(headerMaterialType, "Material Type header is found");
        common.log("Verify Long Description or Short Description header is found");
        common.findElementBy(headerLongDescription, "Long Description header is found");
        common.findElementBy(duplicateWarningPerc, "50% duplicate percentage found");

        common.pause(10);

        common.log("Click on Continue button");
        common.jsClick(continueButton);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        common.log("Data tab verified");

    }

    public void fill_Data_To_Generate_Short_Description_Ignore_Word_Reviewer()
            throws IOException, InterruptedException {
        common.log("Inside fill_data_for_Copied_Record");

        String keysPressed = Keys.chord(Keys.CONTROL, Keys.BACK_SPACE);
        common.pause(5);

        common.log("Select Class attribute type");
        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("QAA_TC_741", "Type");
        creationOfParentWithChild.setNewTypeValue(getAttType.get(1));
        common.jsClick(classAttType);
        common.log("Get Class attribute type from Excel: " + getAttType.get(1));
        common.findElement(classAttType).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttType, getAttType.get(1));
        common.pause(5);

        common.log("Select Class attribute width");
        ArrayList<String> getAttWidth = common.getColumnDataComponentTestData("QAA_TC_741", "Width");
        creationOfParentWithChild.setNewWidthValue(getAttWidth.get(1));
        common.jsClick(classAttWidth);
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(1));
        common.findElement(classAttWidth).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classAttWidth, getAttWidth.get(1));
        common.pause(5);

        common.log("Enter the value of manufacture part number");
        common.jsClick(manufacturerField);
        ArrayList<String> getManufacturepartNumber = Common.getColumnDataComponentTestData("QAA_TC_741",
                "Manufacturer Part Number");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturepartNumber.get(0));
        common.findElement(manufacturerField).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(manufacturerField, getManufacturepartNumber.get(0));
        common.pause(25);

    }

    public void clear_Field_Value() {
        common.findElement(classAttType).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttType).sendKeys(Keys.DELETE);

        common.findElement(classAttWidth).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classAttWidth).sendKeys(Keys.DELETE);

        common.findElement(manufacturerField).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(manufacturerField).sendKeys(Keys.DELETE);
    }

    public void summary_Verification_Ignore_Word(SoftAssert softAssert) {

        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(5);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.waitUntilElementToBeVisible(viewDropDownIcon);
            common.jsClick(viewDropDownIcon);
            common.log("Click on view drop down Icon");

            common.pause(20);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.log("<b>Enter Record number in search Box: " + creationOfParentWithChild.getGetRecordNumber() + "</b>");
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.pause(50);

        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");
        if (strStatus.equals("Error")) {
            common.findElementBy(clearSearchField, "Clear search field").click();
            common.pause(10);
            common.findElement(statusFilter).sendKeys("System");
            common.pause(5);
            common.waitUntilElementToBeVisible(actionIconForFirstValue);
        }

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(duplicateCheck);
        common.jsClick(duplicateCheck);
        common.log("Click on Duplicate Check Option");

        common.waitUntilElementToBeVisible(materialTypeOneColumn);

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(),
                materialTypeOneColumn.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Material Group shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(),
                materialGroupOneColumn.getAttribute("value"),
                "Material Group in form :  " + creationOfParentWithChild.getMaterialGroup());

        common.log("Verifying Industry Sector shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySector.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

        common.log("Verifying Manufacturer Part Number shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturePartNumber(),
                manufacturerPartNum.getAttribute("value").trim(),
                "Manufacturer Part Number in form :  " + creationOfParentWithChild.getManufacturePartNumber());

        common.log("Verifying Unit of Weight shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getUnitOfWeight(),
                unitOfWeightFieldInputField.getAttribute("value").trim(),
                "Unit of Weight in form :  " + creationOfParentWithChild.getUnitOfWeight());

        common.log("Verifying Volume of Unit shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getVolumeUnit(), volumeUnitField.getAttribute("value").trim(),
                "Volume of Unit in form :  " + creationOfParentWithChild.getVolumeUnit());
        common.pause(20);

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
        common.pause(20);

    }

}