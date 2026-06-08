package Page;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import groovyjarjarantlr4.v4.parse.ANTLRParser.exceptionGroup_return;

import org.apache.poi.xssf.usermodel.XSSFSheet;

public class DescriptionRulePage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public DescriptionRulePage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    public void description_Rule_Create_Material(SoftAssert softAssert, String excelTab) throws IOException {
        common.pause(10);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();
        common.jsClick(materialMaster);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        common.pause(30);
        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.log("Click on Classification with class type Flow");
        common.jsClick(DescriptionRuleFlow);
        common.log("Clicked on flow ");

        common.pause(40);

        // Material type
        common.waitUntilElementToBeVisible(materialTypeOneColumn);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData(excelTab, "Material_type");
        common.findElement(materialTypeOneColumn).click();
        common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
        common.pause(10);
        common.jsClick(materialTypeOneColumn);
        common.pause(5);
        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            common.findElement(materialTypeOneColumn).sendKeys(Keys.CONTROL, "a");
            common.pause(5);
        } else {
            common.findElement(materialTypeOneColumn).sendKeys(Keys.META, "a");
            common.pause(5);
        }
        common.findElement(materialTypeOneColumn).sendKeys(Keys.DELETE);
        common.pause(5);
        common.jsClick(materialTypeOneColumn);
        common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
        common.pause(5);
        common.jsClick(sparePartOption);
        common.pause(10);
        String getValueOfMaterialType = common.findElement(materialTypeOneColumn).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());
        common.pause(10);

        // class
        @SuppressWarnings("static-access")
        ArrayList<String> getClassField = common.getColumnDataComponentTestData(excelTab, "Class");
        common.waitUntilElementToBeVisible(classField);
        common.log("Select Class");
        common.jsClick(classField);
        common.log("Select Class");
        common.waitUntilElementToBeVisible(dropValue);
        common.log("Get Class from Excel: " + getClassField.get(0));
        common.type(classField, getClassField.get(0));
        common.pause(30);
        common.jsClick(abrasiveBallOptionClass);
        common.pause(10);
        String getClassValue = common.findElement(classField).getAttribute("value");
        creationOfParentWithChild.setMaterialClass(getClassValue);
        common.log("Value under Basic Unit of measure Field is " + creationOfParentWithChild.getMaterialClass());

        // Long and short description
        common.pause(30);
        common.log("Description verification 1");
        ArrayList<String> getLongDesc = Common.getColumnDataComponentTestData(excelTab, "Long Description");
        ArrayList<String> getShortDesc = Common.getColumnDataComponentTestData(excelTab, "Short Description");
        verify_Long_And_Short_Description(getLongDesc.get(0), getShortDesc.get(0));
        common.pause(20);

        // color
        @SuppressWarnings("static-access")
        ArrayList<String> getAttColor = Common.getColumnDataComponentTestData(excelTab, "Color");
        common.log("Select Class attribute color");
        common.findElement(attColor).click();
        common.jsClick(attColor);
        common.log("Get Class attribute color from Excel: " + getAttColor.get(0));
        common.type(attColor, getAttColor.get(0));
        common.pause(5);
        common.findElement(attColor).sendKeys(Keys.DOWN);
        common.findElement(attColor).sendKeys(Keys.ENTER);
        common.pause(10);
        String getClassAttColor = common.findElement(attColor).getAttribute("value");
        creationOfParentWithChild.setAttributeColor(getClassAttColor);
        common.log("Value under Attribute Color Field is " + creationOfParentWithChild.getAttributeColor());

        // length
        @SuppressWarnings("static-access")
        ArrayList<String> getAttLength = Common.getColumnDataComponentTestData(excelTab, "Length");
        common.log("Select Class attribute Length");
        common.jsClick(attLength);
        common.log("Click on view dropdown icon");
        creationOfParentWithChild.setAttributeLength(getAttLength.get(0));
        common.log("Get Class attribute Length from Excel: " + getAttLength.get(0));
        common.findElement(attLength).sendKeys(getAttLength.get(0));
        common.pause(15);

        // Type
        @SuppressWarnings("static-access")
        ArrayList<String> getAttype = Common.getColumnDataComponentTestData(excelTab, "Type");
        common.log("Select Class attribute type");
        common.jsClick(attType);
        common.log("Get Class attribute type from Excel: " + getAttype.get(0));
        common.type(attType, getAttype.get(0));
        common.pause(15);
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
        common.jsClick(automationNumber);
        common.findElement(automationNumber).sendKeys(automationNumberValue);
        creationOfParentWithChild.setAutomationNumber(automationNumberValue);
        common.pause(5);

        // Base unit of measure
        common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
        common.fieldClear(basicUnitOfMeasureInputField, "Clearing Base unit of measure");
        ArrayList<String> getBasicUnitOfMeasureField = Common.getColumnDataComponentTestData(excelTab,
                "Base unit of measure");
        common.findElement(basicUnitOfMeasureInputField).sendKeys(getBasicUnitOfMeasureField.get(0));
        common.pause(15);
        common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        String getValueOfBasicUnitField = common.findElement(basicUnitOfMeasureInputField).getAttribute("value");
        creationOfParentWithChild.setBasicUnitOfMeasure(getValueOfBasicUnitField);
        common.log("Value under Basic Unit of measure Field is " + creationOfParentWithChild.getBasicUnitOfMeasure());
        common.pause(30);

        // price
        common.waitUntilElementToBeVisible(priceField);
        ArrayList<String> getPrice = Common.getColumnDataComponentTestData(excelTab, "Price");
        creationOfParentWithChild.setPrice(getPrice.get(0));
        common.findElement(priceField).sendKeys(creationOfParentWithChild.getPrice());
        common.log("Get Price Value: " + getPrice.get(0));
        String getPriceValue = common.findElement(priceField).getAttribute("value");
        common.log("Value under Price is " + getPriceValue);
        common.pause(20);

        // Industry Sector
        common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
        ArrayList<String> getIndustrySectorField = Common.getColumnDataComponentTestData(excelTab, "Industry_sector");
        common.findElement(industrySec).sendKeys(getIndustrySectorField.get(0));
        common.pause(20);
        common.findElement(industrySec).sendKeys(Keys.DOWN);
        common.findElement(industrySec).sendKeys(Keys.ENTER);
        String getValueOfIndusrysecField = common.findElement(industrySec).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndusrysecField);
        common.log("Value under Industry_sector Field is " + creationOfParentWithChild.getIndustrySector());
        common.pause(30);

        // Manufacture part number
        common.waitUntilElementToBeVisible(manufacturerPartNum);
        ArrayList<String> getManufact = Common.getColumnDataComponentTestData(excelTab, "Manufacture Part number");
        creationOfParentWithChild.setManufacturePartNumber(getManufact.get(0));
        common.jsClick(manufacturerPartNum);
        common.findElement(manufacturerPartNum).sendKeys(creationOfParentWithChild.getManufacturePartNumber());
        common.log("Get Manufacture part number Value: " + getManufact.get(0));
        String getManhufactValue = common.findElement(manufacturerPartNum).getAttribute("value");
        creationOfParentWithChild.setManufacturePartNumber(getManhufactValue);
        common.log("Value under Manufacture part number is " + getManhufactValue);
        common.pause(30);

        // Long and short description
        common.pause(20);
        common.log("Description verification 2");
        ArrayList<String> getLongDesc2 = Common.getColumnDataComponentTestData(excelTab, "Long Description");
        ArrayList<String> getShortDesc2 = Common.getColumnDataComponentTestData(excelTab, "Short Description");
        verify_Long_And_Short_Description(getLongDesc2.get(1), getShortDesc2.get(1));
        common.pause(20);

        // Material number reference
        common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
        common.jsClick(materialNumRef);
        ArrayList<String> getMaterialNumberReferenceField = Common.getColumnDataComponentTestData(excelTab,
                "Material number reference");
        common.findElement(materialNumRef).sendKeys(getMaterialNumberReferenceField.get(0));
        common.pause(25);
        common.findElement(materialNumRef).sendKeys(Keys.DOWN);
        common.findElement(materialNumRef).sendKeys(Keys.ENTER);
        String getValueOfmaterialNumRef = common.findElement(materialNumRef).getAttribute("value");
        creationOfParentWithChild.setMaterialNumberRef(getValueOfmaterialNumRef);
        common.log(
                "Value under Material number reference Field is " + creationOfParentWithChild.getMaterialNumberRef());
        common.pause(30);

        // Material group
        String getValueOfmaterialGroup = common.findElement(materialGroup).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(getValueOfmaterialGroup);
        common.log("Value under Material Group Field is " + creationOfParentWithChild.getMaterialGroup());

        // Unit of Weight
        String getValueOfUnitofWeight = common.findElement(unitOfWeightField).getAttribute("value");
        creationOfParentWithChild.setUnitOfWeight(getValueOfUnitofWeight);
        common.log("Value under Unit of Weight Field is " + creationOfParentWithChild.getUnitOfWeight());

        // Volume unit
        String getValueVolumeUnit = common.findElement(volumeUnitField).getAttribute("value");
        creationOfParentWithChild.setVolumeUnit(getValueVolumeUnit);
        common.log("Value under Volume unit Field is " + creationOfParentWithChild.getVolumeUnit());

    }

    public void submit_Record(SoftAssert softAssert) {
        // submit
        common.log("Click on submit button");
        common.jsClick(submitBtn);
        common.pause(40);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        dataTab.click();
        common.log("Verified Data tab");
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
        common.pause(10);
        common.waitUntilElementToBeVisible(applySearch);
        common.jsClick(applySearch);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);
        String strFirstValue = common.findElement(firstValueMaterialMaster).getText();

        common.log("First value of Material master table: " + strFirstValue);
        creationOfParentWithChild.setGetRecordNumber(strFirstValue);
        common.pause(10);
        view_Process_Log_Change(softAssert);
    }

    public void verify_Long_And_Short_Description(String longDescCurrentValue, String shortDescCurrentValue) {

        // Long description
        common.pause(40);
        common.waitUntilElementToBeVisible(longDesc);
        common.log("Long description value verification");
        String longDescValue = common.findElement(longDesc).getAttribute("value");
        creationOfParentWithChild.setLongDesc(longDescValue);
        // assertEquals(longDescValue, longDescCurrentValue);
        common.log("Long description value " + longDescValue);
        common.pause(20);

        // Short description
        common.waitUntilElementToBeVisible(shortDesc);
        common.log("Short description value verification");
        String shortDescValue = common.findElement(shortDesc).getAttribute("value");
        creationOfParentWithChild.setShortDesc(shortDescValue);
        // assertEquals(shortDescValue, shortDescCurrentValue);
        common.log("Short description value " + shortDescValue);

    }

    public void view_Process_Log_Change(SoftAssert softAssert) {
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

            common.jsClick(processLogTitle);

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);
            common.waitUntilElementToBeVisible(basicUnitOfMeasureBefore);

            common.log("Change log verification for data entered while creating record from initiator step");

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
            // Material Number Reference before
            if (common.isElementDisplayed(materialRefBefore)) {
                common.log("Verifying Material Number Reference value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(materialRefBefore).getText(), "",
                        "Before Material Number Reference value  in form "
                                + common.findElement(materialRefBefore).getText());

                // Material Number Reference after
                common.log("Verifying Material Number Reference value shown correct in forms After");
                softAssert.assertEquals(common.findElement(materialRefAfter).getText(),
                        creationOfParentWithChild.getMaterialNumberRef().split(" -- ")[0].trim(),
                        "After Material Number Reference value in form " + common.findElement(materialRefAfter).getText());
            }
            // Price before
            if (common.isElementDisplayed(priceBefore)) {
                common.log("Verifying Price value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(priceBefore).getText(), "",
                        "Before Price value  in form " + common.findElement(priceBefore).getText());

                // Price after
                common.log("Verifying Price value shown correct in forms After");
                softAssert.assertEquals(common.findElement(priceAfter).getText(),
                        creationOfParentWithChild.getPrice().split(" -- ")[0].trim(),
                        "After Price value in form " + common.findElement(priceAfter).getText());
            }
            // Manufacturer Part Number before
            if (common.isElementDisplayed(manufacturePartNumBefore)) {
                common.log("Verifying Manufacturer Part Number value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(manufacturePartNumBefore).getText(), "",
                        "Before Manufacturer Part Number value  in form "
                                + common.findElement(manufacturePartNumBefore).getText());

                // Manufacturer Part Number after
                common.log("Verifying Manufacturer Part Number value shown correct in forms After");
                softAssert.assertEquals(common.findElement(manufacturePartNumAfter).getText(),
                        creationOfParentWithChild.getManufacturePartNumber().split(" -- ")[0].trim(),
                        "After Manufacturer Part Number value in form "
                                + common.findElement(manufacturePartNumAfter).getText());
            }
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);

            // before color
            common.log("Verifying color shown correct in forms Before");
            softAssert.assertEquals(common.findElement(colorBefore).getText(), "-",
                    "Before color in form " + common.findElement(colorBefore).getText());

            // after color
            common.log("Verifying color shown correct in forms After");
            softAssert.assertEquals(common.findElement(colorAfter).getText(),
                    creationOfParentWithChild.getAttributeColor().split(" -- ")[0].trim(),
                    "After color in form " + common.findElement(colorAfter).getText());

            // before length
            common.log("Verifying length shown correct in forms Before");
            softAssert.assertEquals(common.findElement(lengthBefore).getText(), "-",
                    "Before length in form " + common.findElement(lengthBefore).getText());

            // after length
            common.log("Verifying length shown correct in forms After");
            softAssert.assertEquals(common.findElement(lengthAfter).getText(),
                    creationOfParentWithChild.getAttributeLength().split(" -- ")[0].trim(),
                    "After length in form " + common.findElement(lengthAfter).getText());

            // before type
            common.log("Verifying type shown correct in forms Before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(), "-",
                    "Before type in form " + common.findElement(typeBefore).getText());

            // after type
            common.log("Verifying type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(),
                    creationOfParentWithChild.getAttributeType().split(" -- ")[0].trim(),
                    "After type in form " + common.findElement(typeAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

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

    public void reviewer_Step_Verification(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);
        common.log("Approve option available");

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(40);

        common.waitUntilElementToBeVisible(materialTypeOneColumn);

        // Material
        ArrayList<String> getAtMaterial = Common.getColumnDataComponentTestData("QAA-TC-554", "material");
        common.log("Select Class attribute Material");
        common.jsClick(attMaterial);
        common.log("Select Class attribute Material");
        common.log("Get Class attribute Material from Excel: " + getAtMaterial);
        common.type(attMaterial, getAtMaterial.get(0));
        common.pause(30);
        common.findElement(attMaterial).sendKeys(Keys.DOWN);
        common.findElement(attMaterial).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttMaterial = common.findElement(attMaterial).getAttribute("value");
        creationOfParentWithChild.setAttributeMaterialChnglog(creationOfParentWithChild.getAttributeMaterial());
        creationOfParentWithChild.setAttributeMaterial(getClassAttMaterial);
        common.log("Value under Attribute material Field is " + creationOfParentWithChild.getAttributeMaterial());

        // Size
        ArrayList<String> getAtSize = Common.getColumnDataComponentTestData("QAA-TC-554", "size");
        common.log("Select Class attribute Size");
        common.jsClick(attSize);
        common.log("Get Class attribute Size from Excel: " + getAtSize.get(0));
        common.type(attSize, getAtSize.get(0));
        common.pause(30);
        common.findElement(attSize).sendKeys(Keys.DOWN);
        common.findElement(attSize).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttSize = common.findElement(attSize).getAttribute("value");
        creationOfParentWithChild.setAttributeSizeChnglog(creationOfParentWithChild.getAttributeSize());
        creationOfParentWithChild.setAttributeSize(getClassAttSize);
        common.log("Value under Attribute Size Field is " + creationOfParentWithChild.getAttributeSize());

        // update Type
        ArrayList<String> getAttypeUpdate = Common.getColumnDataComponentTestData("QAA-TC-554", "Type");
        common.log("Select Class attribute Type");
        common.log("Click on view dropdown icon");
        common.jsClick(attType);
        common.log("Get Class attribute Type from Excel: " + getAttypeUpdate.get(1));
        common.fieldClear(attType, "Clear the previous values");
        common.jsClick(attType);
        common.pause(2);
        common.type(attType, getAttypeUpdate.get(1));
        common.pause(20);
        common.findElement(attType).sendKeys(Keys.DOWN);
        common.findElement(attType).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttTypeUpdate = common.findElement(attType).getAttribute("value");
        creationOfParentWithChild.setAttributeTypeChnglog(creationOfParentWithChild.getAttributeType());
        creationOfParentWithChild.setAttributeType(getClassAttTypeUpdate);
        common.log("Value under Attribute type Field is " + creationOfParentWithChild.getAttributeType());

        // update Text
        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("QAA-TC-554", "Text");
        common.log("Select Class attribute Text");
        common.jsClick(attText);
        common.log("Click on view dropdown icon");
        common.log("Get Class attribute Text from Excel: " + getAttType.get(0));
        common.findElement(attText).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(attText, getAttType.get(0));
        common.pause(5);
        String getClassAttTextUpdate = common.findElement(attText).getAttribute("value");
        creationOfParentWithChild.setAttributeTextChnglog(creationOfParentWithChild.getAttributeText());
        creationOfParentWithChild.setAttributeText(getClassAttTextUpdate);
        common.log("Value under Attribute Text Field is " + creationOfParentWithChild.getAttributeText());

        // Long and short description
        common.pause(20);
        common.log("Description verification 3");
        ArrayList<String> getLongDesc3 = Common.getColumnDataComponentTestData("QAA-TC-554", "Long Description");
        ArrayList<String> getShortDesc3 = Common.getColumnDataComponentTestData("QAA-TC-554", "Short Description");
        verify_Long_And_Short_Description(getLongDesc3.get(2), getShortDesc3.get(2));
        common.pause(20);

        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
    }

    public void approver_Verification(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.jsClick(inboxMenu);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        view_Process_Logs_Rev(softAssert);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(40);

        // Text
        ArrayList<String> getAttText = Common.getColumnDataComponentTestData("QAA-TC-554", "Text");
        common.log("Select Class attribute Text");
        common.log("Click on view dropdown icon");
        common.scrollToElement(attText);
        common.jsClick(attText);
        common.log("Get Class attribute type from Excel: " + getAttText.get(1));
        common.jsClick(attText);
        common.findElement(attText).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(attText, getAttText.get(1));
        common.pause(5);
        String getClassAttTextUpdate = common.findElement(attText).getAttribute("value");
        creationOfParentWithChild.setAttributeTextChnglog(creationOfParentWithChild.getAttributeText());
        creationOfParentWithChild.setAttributeText(getClassAttTextUpdate);
        common.log("Value under Attribute Text Field is " + creationOfParentWithChild.getAttributeText());

        // Color
        ArrayList<String> getAttColor = Common.getColumnDataComponentTestData("QAA-TC-554", "Color");
        common.log("Select Class attribute Color");
        common.log("Click on view dropdown icon");
        common.jsClick(attColor);
        common.log("Get Class attribute Color from Excel: " + getAttColor.get(1));
        common.fieldClear(attColor, "Clear the previous values");
        common.jsClick(attColor);
        common.type(attColor, getAttColor.get(1));
        common.pause(5);
        common.findElement(attColor).sendKeys(Keys.DOWN);
        common.findElement(attColor).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttColorUpdate = common.findElement(attColor).getAttribute("value");
        creationOfParentWithChild.setAttributeColorChnglog(creationOfParentWithChild.getAttributeColor());
        creationOfParentWithChild.setAttributeColor(getClassAttColorUpdate);
        common.log("Value under Attribute color Field is " + creationOfParentWithChild.getAttributeColor());

        // Length
        ArrayList<String> getAttLength = Common.getColumnDataComponentTestData("QAA-TC-554", "Length");
        common.log("Select Class attribute Length");
        common.log("Click on view dropdown icon");
        common.jsClick(attLength);
        common.log("Get Class attribute Length from Excel: " + getAttLength.get(1));
        common.fieldClear(attLength, "Clear the previous values");
        common.pause(5);
        common.type(attLength, getAttLength.get(1));
        common.pause(5);
        String getClassAttLengthUpdate = common.findElement(attLength).getAttribute("value");
        creationOfParentWithChild.setAttributeLengthChnglog(creationOfParentWithChild.getAttributeLength());
        creationOfParentWithChild.setAttributeLength(getClassAttLengthUpdate);
        common.log("Value under Attribute Length Field is " + creationOfParentWithChild.getAttributeLength());

        // Industry sector
        ArrayList<String> getIndustrySec = Common.getColumnDataComponentTestData("QAA-TC-554", "Industry_sector");
        common.log("Click on view dropdown icon");
        common.jsClick(industrySec);
        common.log("Get industrySec from Excel: " + getIndustrySec.get(1));
        common.fieldClear(industrySec, "Clear the previous values");
        common.pause(5);
        common.type(industrySec, getIndustrySec.get(1));
        common.pause(20);
        common.findElement(industrySec).sendKeys(Keys.DOWN);
        common.findElement(industrySec).sendKeys(Keys.ENTER);
        common.pause(15);
        String getIndustrySecUpdate = common.findElement(industrySec).getAttribute("value");
        creationOfParentWithChild.setIndustrySectorChnglog(creationOfParentWithChild.getIndustrySector());
        creationOfParentWithChild.setIndustrySector(getIndustrySecUpdate);
        common.log("Value under industrySec Field is " + creationOfParentWithChild.getIndustrySector());

        // Manufacture part number
        ArrayList<String> getManuFact = Common.getColumnDataComponentTestData("QAA-TC-554", "Manufacture Part number");
        common.log("Select Manufacture Part number");
        common.log("Click on view dropdown icon");
        common.jsClick(manufacturerPartNum);
        common.log("Get Manufacture Part number from Excel: " + getManuFact.get(1));
        common.fieldClear(manufacturerPartNum, "Clear the previous values");
        common.pause(5);
        common.type(manufacturerPartNum, getManuFact.get(1));
        common.pause(5);
        String getManuFactUpdate = common.findElement(manufacturerPartNum).getAttribute("value");
        creationOfParentWithChild
                .setManufacturingPartNumberChnglog(creationOfParentWithChild.getManufacturePartNumber());
        creationOfParentWithChild.setManufacturePartNumber(getManuFactUpdate);
        common.log(
                "Value under Manufacture Part number Field is " + creationOfParentWithChild.getManufacturePartNumber());

        // Long and short description
        common.pause(20);
        common.log("Description verification 4");
        ArrayList<String> getLongDesc3 = Common.getColumnDataComponentTestData("QAA-TC-554", "Long Description");
        ArrayList<String> getShortDesc3 = Common.getColumnDataComponentTestData("QAA-TC-554", "Short Description");
        verify_Long_And_Short_Description(getLongDesc3.get(3), getShortDesc3.get(3));

        common.pause(20);

        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    public void view_Process_Logs_Rev(SoftAssert softAssert) {

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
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
            common.jsClick(processLogTitle);

            common.pause(10);
            if (!common.isElementDisplayed(statusReady)) {
                common.jsClick(processLogTitle);
                common.pause(10);
            }
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);

            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);

            common.log("Change log verification for data entered while approving record from reviewer step step");

            // before material
            common.log("Verifying material shown correct in forms Before");
            softAssert.assertEquals(common.findElement(materialBefore).getText(), "",
                    "Before material in form " + common.findElement(materialBefore).getText());

            // after material
            common.log("Verifying material shown correct in forms After");
            softAssert.assertEquals(common.findElement(materialAfter).getText(),
                    creationOfParentWithChild.getAttributeMaterial(),
                    "After material in form " + common.findElement(materialAfter).getText());

            // before text
            common.log("Verifying text shown correct in forms Before");
            softAssert.assertEquals(common.findElement(textBefore).getText(), "",
                    "Before text in form " + common.findElement(textBefore).getText());

            // after text
            common.log("Verifying text shown correct in forms After");
            softAssert.assertEquals(common.findElement(textAfter).getText(),
                    creationOfParentWithChild.getAttributeText(),
                    "After text in form " + common.findElement(textAfter).getText());

            // before size
            common.log("Verifying size shown correct in forms Before");
            softAssert.assertEquals(common.findElement(sizeBefore).getText(), "",
                    "Before size in form " + common.findElement(sizeBefore).getText());

            // after size
            common.log("Verifying size shown correct in forms After");
            softAssert.assertEquals(common.findElement(sizeAfter).getText(),
                    creationOfParentWithChild.getAttributeSize(),
                    "After size in form " + common.findElement(sizeAfter).getText());

            // before type
            common.log("Verifying type shown correct in forms Before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(),
                    creationOfParentWithChild.getAttributeTypeChnglog(),
                    "Before type in form " + common.findElement(typeBefore).getText());

            // after type
            common.log("Verifying type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(),
                    creationOfParentWithChild.getAttributeType(),
                    "After type in form " + common.findElement(typeAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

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

    public void view_Process_Logs_App(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(5);

        if (common.isElementDisplayed(formsAndRules)) {
            common.jsClick(dataTab);
        }

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();

        common.pause(10);
        common.findElementBy(searchPlaceHolder,
                "Search new created record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.jsClick(applySearch);

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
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

            common.jsClick(processLogTitle);

            common.pause(15);
            if (!common.isElementDisplayed(statusCom)) {
                common.jsClick(processLogTitle);
                common.pause(15);
            }
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);

            common.log("Change log verification for data entered while approving record from approver step");

            // Industry sector before
            if (common.isElementDisplayed(industrySectorBefore)) {
                common.log("Verifying Industry Sector value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(industrySectorBefore).getText(),
                        creationOfParentWithChild.getIndustrySectorChnglog(),
                        "Before Industry Sector value  in form " + common.findElement(industrySectorBefore).getText());

                // Industry sector after
                common.log("Verifying Industry Sector value shown correct in forms After");
                softAssert.assertEquals(common.findElement(industrySectorAfter).getText(),
                        creationOfParentWithChild.getIndustrySector().split("--")[0].trim(),
                        "After Industry Sector value in form " + common.findElement(industrySectorAfter).getText());
            }
            // Manufacturer Part Number before
            common.log("Verifying Manufacturer Part Number value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(manufacturePartNumBefore).getText(),
                    creationOfParentWithChild.getManufacturingPartNumberChnglog(),
                    "Before Manufacturer Part Number value  in form "
                            + common.findElement(manufacturePartNumBefore).getText());

            // Manufacturer Part Number after
            common.log("Verifying Manufacturer Part Number value shown correct in forms After");
            softAssert.assertEquals(common.findElement(manufacturePartNumAfter).getText(),
                    creationOfParentWithChild.getManufacturePartNumber().split("--")[0].trim(),
                    "After Manufacturer Part Number value in form "
                            + common.findElement(manufacturePartNumAfter).getText());

            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);
            common.pause(10);

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);

            // before text
            common.log("Verifying text shown correct in forms Before");
            softAssert.assertEquals(common.findElement(textBefore).getText(),
                    creationOfParentWithChild.getAttributeTextChnglog(),
                    "Before text in form " + common.findElement(textBefore).getText());

            // after text
            common.log("Verifying text shown correct in forms After");
            softAssert.assertEquals(common.findElement(textAfter).getText(),
                    creationOfParentWithChild.getAttributeText(),
                    "After text in form " + common.findElement(textAfter).getText());

            // before color
            common.log("Verifying color shown correct in forms Before");
            softAssert.assertEquals(common.findElement(colorBefore).getText(),
                    creationOfParentWithChild.getAttributeColorChnglog(),
                    "Before color in form " + common.findElement(colorBefore).getText());

            // after color
            common.log("Verifying color shown correct in forms After");
            softAssert.assertEquals(common.findElement(colorAfter).getText(),
                    creationOfParentWithChild.getAttributeColor(),
                    "After color in form " + common.findElement(colorAfter).getText());

            // before length
            common.log("Verifying length shown correct in forms Before");
            softAssert.assertEquals(common.findElement(lengthBefore).getText(),
                    creationOfParentWithChild.getAttributeLengthChnglog(),
                    "Before length in form " + common.findElement(lengthBefore).getText());

            // after length
            common.log("Verifying length shown correct in forms After");
            softAssert.assertEquals(common.findElement(lengthAfter).getText(),
                    creationOfParentWithChild.getAttributeLength(),
                    "After length in form " + common.findElement(lengthAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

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

    public void fill_Mapped_Data_To_generate_description_Dataset(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();
        common.jsClick(materialMaster);

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);

        // click on classification with class flow
        common.pause(20);
        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.log("Click on classification with class type flow");
        common.jsClick(DescriptionRuleFlow);

        // enter material type
        common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        common.fieldClear(materialType, "Clearing Material Type field as ERSA displaying by default");
        ArrayList<String> getMaterialType = getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-420",
                "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.waitUntilElementToBeVisible(cbauMaterialOption);
        common.jsClick(cbauMaterialOption);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        // Base unit of measure
        common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField);
        common.jsClick(baseUnitOfMeasureInputField);
        common.fieldClear(baseUnitOfMeasureInputField, "Clearing Base unit of measure field");
        ArrayList<String> getBaseUnitofMeasure = getBaseUnitofMeasure = common
                .getColumnDataComponentTestData("QAA-TC-420", "Base Unit of Measure");
        common.jsClick(baseUnitOfMeasureInputField);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(getBaseUnitofMeasure.get(0));
        common.pause(10);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        String getValueofBaseUnitofMeasure = common.findElement(baseUnitOfMeasureInputField).getAttribute("value");
        creationOfParentWithChild.setBasicUnitOfMeasure(getValueofBaseUnitofMeasure);
        common.log("value under base unit of measure is " + creationOfParentWithChild.getBasicUnitOfMeasure());

        // Price
        common.waitUntilElementToBeVisible(priceField);
        ArrayList<String> getPrice = common.getColumnDataComponentTestData("QAA-TC-420", "Price");
        //common.findElement(priceField).click();
        common.jsClick(priceField);

        common.findElement(priceField).sendKeys(getPrice.get(0));
        common.pause(10);
        String getValueofPrice = common.findElement(priceField).getAttribute("value");
        creationOfParentWithChild.setPrice(getValueofPrice);
        common.log("value under price is " + creationOfParentWithChild.getPrice());
        common.pause(10);

        // short description
        common.waitUntilElementToBeVisible(shortDescWithoutErsa);
        ArrayList<String> getShortDescription = common.getColumnDataComponentTestData("QAA-TC-420",
                "Short description");
        common.findElement(shortDescWithoutErsa).sendKeys(getShortDescription.get(0));
        common.pause(10);
        String getValueofshortDesc = common.findElement(shortDescWithoutErsa).getAttribute("value");
        creationOfParentWithChild.setShortDesc(getValueofshortDesc);
        common.log("value under short description is " + creationOfParentWithChild.getShortDesc());
        common.pause(10);

        // Long description
        common.waitUntilElementToBeVisible(longDesc);
        ArrayList<String> getLongDescription = common.getColumnDataComponentTestData("QAA-TC-420", "Long description");
        common.findElement(longDesc).sendKeys(getLongDescription.get(0));
        common.pause(10);
        String getValueofLongDescription = common.findElement(longDesc).getAttribute("value");
        creationOfParentWithChild.setLongDesc(getValueofLongDescription);
        common.log("value under Long description is " + creationOfParentWithChild.getLongDesc());

        // creating automation number for a record
        common.log("Enter Automation Number");
        String automationNumberValue = common.generateRandomNumber(8);
        common.log("Automation Number value " + automationNumberValue);
        common.findElement(automationNumber).sendKeys(automationNumberValue);
        creationOfParentWithChild.setAutomationNumber(automationNumberValue);
        common.pause(5);

        common.log("Click on Submit Button");
        common.jsClick(submitButton);
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified DataTab");

		/*common.waitUntilElementToBeVisible(dataTab);
		common.pause(20);
		common.findElementBy(dataTab, "Click on Data Tab").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(materialMaster);
		common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();
		common.pause(10);

		// checking process log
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

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "click on action icon for first value").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "click on view process log ").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(lblText);
		common.findElementBy(lblText, "click on open process log details").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(crossP);
		common.findElementBy(crossP, "click on cross icon of view process log").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(profileIcon);
		common.findElementBy(profileIcon, "click on profile icon").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(signOut);
		common.findElementBy(signOut, "click on signout").click();
		common.pause(10);*/
    }

    public void edit_Data_To_generate_description_Dataset(String recordNumber, SoftAssert softAssert) throws Exception {
        common.refreshPage();
        common.pause(20);

        //XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_560");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.jsClick(inboxMenu);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on first icon for inbox");

        // approve from reviewer step
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.jsClick(approveButtonReviewer);
        common.log("Click on Approver button");
        common.pause(10);

        verify_Data_before_approve_And_after_approve1_QAA_TC_558(softAssert);

        // change the price
        common.waitUntilElementToBeVisible(priceField);
        common.fieldClear(priceField, "remove the value from price field");
        common.waitUntilElementToBeVisible(priceField);
        ArrayList<String> getPrice = common.getColumnDataComponentTestData("QAA-TC-420", "Price");
        common.findElement(priceField).click();
        common.findElement(priceField).sendKeys(getPrice.get(1));
        common.pause(10);
        String getValueofPrice = common.findElement(priceField).getAttribute("value");
        creationOfParentWithChild.setPrice(getValueofPrice);
        common.log("value under price is " + creationOfParentWithChild.getPrice());

        // change short description
        common.waitUntilElementToBeVisible(shortDescWithoutErsa);
        common.fieldClear(shortDescWithoutErsa, "edit the short desc field");
        common.pause(10);
        common.waitUntilElementToBeVisible(shortDescWithoutErsa);
        ArrayList<String> getShortDescription = common.getColumnDataComponentTestData("QAA-TC-420",
                "Short description");
        common.findElement(shortDescWithoutErsa).sendKeys(getShortDescription.get(1));
        common.pause(10);
        String getValueofshortDesc = common.findElement(shortDescWithoutErsa).getAttribute("value");
        creationOfParentWithChild.setShortDesc(getValueofshortDesc);
        common.log("value under short description is " + creationOfParentWithChild.getShortDesc());
        common.pause(10);

        // change long description
        common.waitUntilElementToBeVisible(longDesc);
        common.fieldClear(longDesc, "edit the long desc field");
        common.pause(10);
        common.waitUntilElementToBeVisible(longDesc);
        ArrayList<String> getLongDescription = common.getColumnDataComponentTestData("QAA-TC-420", "Long description");
        common.findElement(longDesc).sendKeys(getLongDescription.get(1));
        common.pause(10);
        String getValueofLongDescription = common.findElement(longDesc).getAttribute("value");
        creationOfParentWithChild.setLongDesc(getValueofLongDescription);
        common.log("value under Long description is " + creationOfParentWithChild.getLongDesc());

        common.pause(30);

        common.jsClick(approveBtnReviewer);
        common.log("Click on approve button");
        common.waitUntilElementToBeInvisible(headerData);

        common.waitUntilElementToBeVisible(inProgressMenu);
        common.log("Click on In-progress menu");
        common.jsClick(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.pause(10);

        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(30);

        common.jsClick(firstRecordInbox);
        common.log("Click on the first record ");

        // verifying changes
        verify_Data_before_approve_And_after_approve1_QAA_TC_558(softAssert);
        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Click on Close Button").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        dataTab.click();

        common.waitUntilElementToBeVisible(materialMaster);
        common.log("Click on Material Master Data Tab");
        common.jsClick(materialMaster);
        common.pause(10);

        // process log check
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

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.pause(10);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on action icon for first value");
        common.pause(10);

        common.jsClick(viewPLog);
        common.log("Click on view process log ");
        common.pause(10);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            // check view changes
            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);

            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            // Price before
            common.log("Verifying Price value shown Empty in forms Before");
            common.pause(20);
            if (common.isElementDisplayed(priceBefore)) {
                softAssert.assertEquals(common.findElement(priceBefore).getText(), "",
                        "Before Price value  in form " + common.findElement(priceBefore).getText());

                // Price after
                common.log("Verifying Price value shown correct in forms After");
                common.pause(10);
                softAssert.assertEquals(common.findElement(priceAfter).getText(),
                        creationOfParentWithChild.getPrice().split("--")[0].trim(),
                        "After Price value in form " + common.findElement(priceAfter).getText());
            }
            common.log("Close View change page ");
            common.findElement(crossIconViewChangePage).click();

            common.waitUntilElementToBeVisible(lblText);
            common.findElementBy(lblText, "click on open process log details").click();
            common.pause(10);

            common.waitUntilElementToBeVisible(crossP);
            common.findElement(crossP).click();
            common.pause(10);

            common.waitUntilElementToBeVisible(profileIcon);
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(10);

            common.waitUntilElementToBeVisible(signOut);
            common.findElementBy(signOut, "Click on signout").click();
            common.pause(10);
        }
    }

    public void approve_Record_From_ApproverEnd(String recordNumber, SoftAssert softAssert) throws Exception {
        common.refreshPage();
        common.pause(20);

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_560");
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "click on first icon for inbox").click();
        common.pause(10);

        // approve from reviewer step

        common.waitUntilElementToBeVisible(approveButtonApprover);
        common.findElement(approveButtonApprover).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.findElement(approveButtonReviewer).click();
        common.pause(20);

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
        common.jsClick(actionIconForFirstValue);
        common.pause(20);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(20);

        common.waitUntilElementToBeVisible(processLogTitle);
        common.jsClick(processLogTitle);
        common.pause(20);
        common.waitUntilElementToBeVisible(closeProcesslogpage);
        common.findElement(closeProcesslogpage).click();

        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "click on profile icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(signOut);
        common.findElementBy(signOut, "click on signout").click();
        common.pause(10);
    }

    public void verify_record_at_initiator(SoftAssert softAssert) throws Exception {
        common.refreshPage();

        common.waitUntilElementToBeVisible(dataTab);
        common.pause(10);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();
        common.pause(10);

        /*
         * common.waitUntilElementToBeVisible(actionIconForFirstValue);
         * common.findElementBy(actionIconForFirstValue,
         * "Click on first value action icon").click(); common.pause(10);
         */

        verify_Summary(softAssert);

        /*
         * common.waitUntilElementToBeVisible(actionIconForFirstValue); String
         * strStatus = common.findElement(statusOfRecord).getText();
         * common.log("<b>Status of record is: " + strStatus + "</b>");
         * common.findElementBy(actionIconForFirstValue,
         * "click on action icon for first value").click(); common.pause(10);
         *
         * common.waitUntilElementToBeVisible(viewPLog);
         * common.findElementBy(viewPLog, "click on view process log ").click();
         * common.pause(10);
         *
         * common.waitUntilElementToBeVisible(lblText);
         * common.findElementBy(lblText,
         * "click on open process log details").click(); common.pause(10);
         *
         * common.waitUntilElementToBeVisible(crossP);
         * common.findElementBy(crossP,"click on cross icon of view process log"
         * ).click();
         */
        common.pause(10);

        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "click on profile icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(signOut);
        common.findElementBy(signOut, "click on signout").click();
        common.pause(10);
    }

    public void verify_Summary(SoftAssert softAssert) throws Exception {

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.findElementBy(DescriptionRuleFlow, "click on classification with class type").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(headerData);

        common.pause(10);

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Long Description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLongDesc(), longDesc.getAttribute("value"),
                "Long Description in form :  " + creationOfParentWithChild.getLongDesc());

        common.log("Verifying price shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getPrice(), priceField.getAttribute("value"),
                "price value in form :  " + creationOfParentWithChild.getPrice());

        common.log("Verifying Base Unit of measure in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getBasicUnitOfMeasure(),
                baseUnitOfMeasureInputField.getAttribute("value"),
                "Base Unit of Measure in form :  " + creationOfParentWithChild.getBasicUnitOfMeasure());

        common.log("Verifying short description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getShortDescWithoutErsa(),
                shortDescWithoutErsa.getAttribute("value"),
                "Volume of Unit in form :  " + creationOfParentWithChild.getVolumeUnit());

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "close summary page").click();

    }

    public void verify_Data_before_approve_And_after_approve(SoftAssert softAssert) throws Exception {

        /*
         * common.waitUntilElementToBeVisible(actionIconForFirstValue);
         * common.findElementBy(actionIconForFirstValue,
         * "Click on first value action icon").click(); common.pause(10);
         */

        /*
         * common.waitUntilElementToBeVisible(summaryButton);
         * common.jsClick(summaryButton); common.log("Click on summary Icon");
         */

        common.waitUntilElementToBeVisible(headerData);

        common.pause(10);

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Long Description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLongDesc(), longDesc.getAttribute("value"),
                "Long Description in form :  " + creationOfParentWithChild.getLongDesc());

        common.log("Verifying price shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getPrice(), priceField.getAttribute("value"),
                "price value in form :  " + creationOfParentWithChild.getPrice());

        common.log("Verifying Base Unit of measure in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getBasicUnitOfMeasure(),
                baseUnitOfMeasureInputField.getAttribute("value"),
                "Base Unit of Measure in form :  " + creationOfParentWithChild.getBasicUnitOfMeasure());

        common.log("Verifying short description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getShortDescWithoutErsa(),
                shortDescWithoutErsa.getAttribute("value"),
                "Volume of Unit in form :  " + creationOfParentWithChild.getVolumeUnit());

        common.log("Verifying Attribute brand shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getclassbrand(),
                classbrand.getAttribute("value"),
                "Attribute Brand in form :  " + creationOfParentWithChild.getclassbrand());

        common.log("Verifying Attribute Model shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getclassmodel(),
                classmodel.getAttribute("value"),
                "Attribute Model in form :  " + creationOfParentWithChild.getclassmodel());
    }

    public void verify_Description_Rule_Creation(SoftAssert softAssert) throws Exception {

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.jsClick(dataTab);

        if (!formsAndRules.isDisplayed()) {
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

        common.waitUntilElementToBeVisible(DescriptionRuleFlowIntegration);
        common.findElementBy(DescriptionRuleFlowIntegration, "Click on Description rule for Integration").click();

        common.pause(20);

        common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-560", "Material Type");
        common.pause(5);
        common.type(materialType, getMaterialType.get(0));
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        common.jsClick(materialGroup);
        ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA-TC-560", "Material Group");
        common.findElement(materialGroup).sendKeys(getMatrialGroup.get(0));
        common.pause(8);
        common.findElement(materialGroup).sendKeys(Keys.DOWN);
        common.findElement(materialGroup).sendKeys(Keys.ENTER);
        String getValueOfMaterialGroup = common.findElement(materialGroup).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

        common.fieldClear(baseUnitOfMeasureInputField, "Clear Base Unit of Measure field");
        common.jsClick(baseUnitOfMeasureInputField);
        ArrayList<String> getBaseUnitofMeasure = getBaseUnitofMeasure = common
                .getColumnDataComponentTestData("QAA-TC-560", "Base Unit of Measure");
        common.findElement(baseUnitOfMeasureInputField).click();
        common.findElement(baseUnitOfMeasureInputField).sendKeys(getBaseUnitofMeasure.get(0));
        common.pause(10);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        String getValueofBaseUnitofMeasure = common.findElement(baseUnitOfMeasureInputField).getAttribute("value");
        creationOfParentWithChild.setBasicUnitOfMeasure(getValueofBaseUnitofMeasure);
        common.log("value under base unit of measure is " + creationOfParentWithChild.getBasicUnitOfMeasure());

        common.waitUntilElementToBeVisible(automationNumber);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(classField);
        ArrayList<String> getclassField = Common.getColumnDataComponentTestData("QAA-TC-560", "Class");
        common.jsClick(classField);
        common.type(classField, getclassField.get(0));
        common.waitUntilElementToBeVisible(classValueSelect);
        common.jsClick(classValueSelect);
        common.pause(5);
        String getValueOfclassField = common.findElement(classField).getAttribute("value");
        creationOfParentWithChild.setclassField(getValueOfclassField);
        common.log("Value under Class is " + creationOfParentWithChild.getclassField());

        common.pause(5);
        common.waitUntilElementToBeVisible(classbrand);
        ArrayList<String> getclassbrand = Common.getColumnDataComponentTestData("QAA-TC-560", "Brand");
        common.jsClick(classbrand);
        common.findElement(classbrand).sendKeys(getclassbrand.get(0));
        common.pause(8);
        String getValueOfclassbrand = common.findElement(classbrand).getAttribute("value");
        creationOfParentWithChild.setclassbrand(getValueOfclassbrand);
        common.log("Value under Brand is " + creationOfParentWithChild.getclassbrand());

        common.waitUntilElementToBeVisible(industrySector);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-560", "Industry Sector");
        common.jsClick(industrySector);
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.pause(8);
        common.findElement(industrySector).sendKeys(Keys.DOWN);
        common.findElement(industrySector).sendKeys(Keys.ENTER);
        String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
        creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
        common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

        common.waitUntilElementToBeVisible(manufacturerPartNum);
        ArrayList<String> getManufacturerPartNumber = Common.getColumnDataComponentTestData("QAA-TC-560",
                "Manufacturer Part Number");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturerPartNumber.get(0));
        common.findElement(manufacturerPartNum).sendKeys(creationOfParentWithChild.getManufacturerPartNumber());
        String getValueOfManufacturerPartNumber = common.findElement(manufacturerPartNum).getAttribute("value");
        creationOfParentWithChild.setManufacturerPartNumber(getManufacturerPartNumber.get(0));
        common.log("Value under Manufacturer Part Number is " + getValueOfManufacturerPartNumber);

        common.waitUntilElementToBeVisible(priceField);
        ArrayList<String> getPrice = Common.getColumnDataComponentTestData("QAA-TC-560", "Price");
        creationOfParentWithChild.setPrice(getPrice.get(0));
        common.findElement(priceField).sendKeys(creationOfParentWithChild.getPrice());
        common.log("Get Price Value: " + getPrice.get(0));
        String getValueOfPrice = common.findElement(priceField).getAttribute("value");
        common.log("Value under Price is " + getValueOfPrice);

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.waitUntilElementToBeVisible(errorMessage);
        common.log("Showing mandatory error");
        List<WebElement> webElements = driver.findElements(By.xpath("//p[@class='small ng-star-inserted']"));

        int count = webElements.size();
        for (WebElement e : webElements) {
            common.log("Error: " + e.getText());
        }
        common.log("count of errors:" + count);

        common.log("Model Displayed: " + common.isElementDisplayed(MandatoryModel));

        common.pause(10);
        common.findElementBy(closeErrors, "Close error").click();

        common.waitUntilElementToBeVisible(classmodel);
        ArrayList<String> getclassmode = Common.getColumnDataComponentTestData("QAA-TC-560", "Model");
        common.findElement(classmodel).sendKeys(getclassmode.get(0));
        common.pause(8);
        String getValueOfclassmodel = common.findElement(classmodel).getAttribute("value");
        creationOfParentWithChild.setclassmodel(getValueOfclassmodel);
        common.log("Value under Model is " + creationOfParentWithChild.getclassmodel());

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

    }

    public void goToFunctionLocationSection() throws Exception {
        common.pause(25);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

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

    public String view_ProcessLog_For_That_Record(SoftAssert softAssert) throws Exception {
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

            common.jsClick(processLogTitle);

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);

            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            // Material Type
            common.log("Verifying Material Type value shown Empty in forms Before");

            // Material Type after
            common.log("Verifying Material Type value shown correct in forms After");
            common.pause(10);
            softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),
                    creationOfParentWithChild.getPrice().split("--")[0].trim(),
                    "After Material Type value in form " + common.findElement(materialTypeAfter).getText());

            if (common.isElementDisplayed(volumeUnitAfter)) {
                // Volume Unit
                common.log("Verifying Volume Unit value shown Empty in forms Before");

                // Volume Unit after
                common.log("Verifying Volume Unit value shown correct in forms After");
                common.pause(10);
                softAssert.assertEquals(common.findElement(volumeUnitAfter).getText(),
                        creationOfParentWithChild.getPrice().split("--")[0].trim(),
                        "After Volume Unit value in form " + common.findElement(volumeUnitAfter).getText());
            }
            // Unit Of Weight
            common.log("Verifying Unit of Weight value shown Empty in forms Before");

            // Unit of Weight after
            common.log("Verifying Unit of Weight value shown correct in forms After");
            common.pause(10);
            softAssert.assertEquals(common.findElement(UnitOfWeightAfter).getText(),
                    creationOfParentWithChild.getPrice().split("--")[0].trim(),
                    "After Unit of Weight value in form " + common.findElement(UnitOfWeightAfter).getText());

            // Price
            common.log("Verifying Price value shown Empty in forms Before");

            // Price after
            common.log("Verifying Price value shown correct in forms After");
            common.pause(10);
            softAssert.assertEquals(common.findElement(priceAfter).getText(),
                    creationOfParentWithChild.getPrice().split("--")[0].trim(),
                    "After Price value in form " + common.findElement(priceAfter).getText());

            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);

            /// before Brand
            /*
             * common.log("Verifying Brand shown correct in forms Before");
             * softAssert.assertEquals(common.findElement(brandbefore).getText()
             * , "", "Before Brand in form " +
             * common.findElement(brandbefore).getText());
             */
            // after Brand
            /*
             * common.log("Verifying Brand shown correct in forms After");
             * softAssert.assertEquals(common.findElement(brandafter).getText(),
             * creationOfParentWithChild.getBrandafter(), "After text in form "
             * + common.findElement(brandafter).getText());
             */
            /*
             * /// before Model
             * common.log("Verifying Model shown correct in forms Before");
             * softAssert.assertEquals(common.findElement(modelbefore).getText()
             * , "", "Before Model in form " +
             * common.findElement(modelbefore).getText());
             */
            // after Model
            /*
             * common.log("Verifying Model shown correct in forms After");
             * softAssert.assertEquals(common.findElement(modelafter).getText(),
             * creationOfParentWithChild.getModelafter(), "After color in form "
             * + common.findElement(modelafter).getText());
             */
            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            /*
             * common.findElementBy(crossIconViewChangePage,
             * "close view details page").click();
             */
            common.pause(10);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

            /*
             * common.log("Click on view email logs");
             *
             * common.findElement(viewEmailLogs).click();
             * common.waitUntilElementToBeVisible(viewDetailsHeader);
             *
             * List<WebElement> eleColumns =
             * driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
             * common.log("Columns in email logs page : >>"); for (WebElement e
             * : eleColumns) { common.log("Value is: " + e.getText()); //
             * common.log(e.getText()); } // common.pause(5);
             * common.log("Close View email logs page ");
             * common.jsClick(crossIconViewEmailLogs);
             */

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

        /*
         * common.log("Close View change page ");
         * common.jsClick(closeIcoForViewChange);
         *
         * common.waitUntilElementToBeVisible(lblText);
         * common.findElementBy(lblText,
         * "click on open process log details").click(); common.pause(10);
         *
         * common.waitUntilElementToBeVisible(crossP);
         * common.findElementBy(crossP,"click on cross icon of view process log"
         * ).click( ); common.pause(10);
         */

        return getUserRecord;
    }

    @SuppressWarnings("unused")
    public void verify_Approve_Record_ByReviewer_ForDescriptionRule(String recordNumber, SoftAssert softAssert)
            throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_560");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.pause(10);

        common.findElementBy(approveBtn, "Click on approve option");
        common.jsClick(approveBtn);
        common.pause(20);

        verify_Data_before_approve_And_after_approve(softAssert);

        /*
         * common.waitUntilElementToBeVisible(headerData);
         * common.findElementBy(headerData, "Verify Header data appear");
         * common.pause(5);
         *
         * common.waitUntilElementToBeVisible(materialType); String
         * actualMaterialTypeValue =
         * common.findElement(materialType).getAttribute("value"); String
         * expectedMaterialTypeValue =
         * sheet.getRow(1).getCell(0).getStringCellValue();
         * common.log("Verified Material Type value at reviewer side: " +
         * actualMaterialTypeValue);
         * assertTrue(actualMaterialTypeValue.contains(expectedMaterialTypeValue
         * ), "Material Type value mismatched");
         *
         * common.waitUntilElementToBeVisible(materialGroup); String
         * actualMaterialGroupValue =
         * common.findElement(materialGroup).getAttribute("value"); String
         * expectedMaterialGroupValue =
         * sheet.getRow(1).getCell(2).getStringCellValue();
         * common.log("Verified Material Group value at reviewer side: " +
         * actualMaterialGroupValue);
         * assertTrue(actualMaterialGroupValue.contains(
         * expectedMaterialGroupValue), "Material Group value mismatched");
         *
         * common.waitUntilElementToBeVisible(industrySector); String
         * actualIndustrySectorValue =
         * common.findElement(industrySector).getAttribute("value"); String
         * expectedIndustrySectorValue =
         * sheet.getRow(1).getCell(3).getStringCellValue();
         * common.log("Verified Material Group value at reviewer side: " +
         * actualIndustrySectorValue);
         * assertTrue(actualIndustrySectorValue.contains(
         * expectedMaterialGroupValue), "Industry Sector value mismatched");
         *
         * common.waitUntilElementToBeVisible(classField); String
         * actualClassValue =
         * common.findElement(classField).getAttribute("value"); String
         * expectedClassValue = sheet.getRow(1).getCell(6).getStringCellValue();
         * common.log("Verified Class value at reviewer side: " +
         * actualClassValue); assertTrue(actualIndustrySectorValue.contains(
         * expectedMaterialGroupValue), "Class value mismatched");
         *
         * common.waitUntilElementToBeVisible(classbrand); String
         * actualBrandValue =
         * common.findElement(classbrand).getAttribute("value"); String
         * expectedBrandValue = sheet.getRow(1).getCell(7).getStringCellValue();
         * common.log("Verified Brand value at reviewer side: " +
         * actualBrandValue);
         * assertTrue(actualBrandValue.contains(expectedBrandValue),
         * "Brand value mismatched");
         *
         * common.waitUntilElementToBeVisible(classmodel); String
         * actualModelValue =
         * common.findElement(classbrand).getAttribute("value"); String
         * expectedModelValue = sheet.getRow(1).getCell(8).getStringCellValue();
         * common.log("Verified Model value at reviewer side: " +
         * actualModelValue);
         * assertTrue(actualModelValue.contains(expectedModelValue),
         * "Model value mismatched");
         */

        common.findElementBy(approveButton, "Click on Approve Button").click();
        common.pause(10);
    }

    public void verify_Approve_Record_ByApprover_ForDescriptionRule(String recordNumber, SoftAssert softAssert)
            throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_560");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action menu for first row").click();
        common.pause(10);

        common.findElementBy(approveBtn, "Click on approve option");
        common.jsClick(approveBtn);
        common.pause(20);

        verify_Data_before_approve_And_after_approve(softAssert);

        common.findElementBy(approveButton, "Click on Approve Button").click();
        common.pause(10);
    }

    public void verify_Summary_At_Initiator(String recordNumber, SoftAssert softAssert) throws Exception {

        common.waitUntilElementToBeVisible(dataTab);
        common.startTime();
        common.pause(20);
        common.log("Click on Home Tab");
        common.jsClick(homeTab);
        common.jsClick(homeTab);
        common.pause(10);
        common.waitUntilElementToBeVisible(dataTab);
        common.log("Click on Data Tab");
        common.jsClick(dataTab);
        common.pause(10);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");
        common.pause(10);

        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.log("Click on view dropdown icon");
            common.jsClick(viewDropDownIcon);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.log("Click on Default view option");
            common.jsClick(defaultViewOption);
            common.pause(5);
        }
        common.waitUntilElementToBeVisible(searchPlaceHolder);

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.log("Enter Record number in search Box");
        common.type(searchPlaceHolder, recordNumber);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        /*
         * String strStatus = common.findElement(statusOfRecord).getText();
         * common.log("<b>Status of record is: " + strStatus + "</b>");
         */

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(DescriptionRuleFlowIntegration);
        common.jsClick(DescriptionRuleFlowIntegration);
        common.log("Click on Description rule for Integration");

        common.pause(50);

        verify_Data_before_approve_And_after_approve(softAssert);

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
        common.log("Click on Close Button");

    }

    public String getRecordNumberFromListPage() {
        String getUserRecord = getRecordNumber.getText();
        return getUserRecord;
    }

    public void edit_Descriptionrule_Integration() throws IOException {
        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(10);
        common.jsClick(dataTab);

        if (!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left side menus");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }

        common.pause(30);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Record Number is: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.jsClick(editOption);

        common.waitUntilElementToBeVisible(DescriptionRuleFlowIntegration);
        common.jsClick(DescriptionRuleFlowIntegration);
        common.log("Click on Description rule for Integration");

        common.pause(50);

        common.pause(150);
        common.waitForElementToBeClickable(driver, classbrand, 250);
        ArrayList<String> getclassbrand = Common.getColumnDataComponentTestData("QAA-TC-560", "Brand");
        common.fieldClear(classbrand, getclassbrand.get(0));
        common.pause(8);
        common.findElement(classbrand).sendKeys(getclassbrand.get(1));

        /*
         * common.waitUntilElementToBeVisible(classbrand); ArrayList<String>
         * getclassbrand = Common.getColumnDataComponentTestData("QAA-TC-560", "Brand");
         * common.findElement(classbrand).sendKeys(getclassbrand.get(0));
         * common.pause(8); String getValueOfclassbrand =
         * common.findElement(classbrand).getAttribute("value");
         * creationOfParentWithChild.setclassbrand(getValueOfclassbrand);
         * common.log("Value under Brand is " +
         * creationOfParentWithChild.getclassbrand());
         */
        common.waitForElementToBeClickable(driver, uSaveBtn, 250);
        common.log("Click on save button.");
        common.jsClick(uSaveBtn);

        common.pause(50);
    }

    public void verify_Edited_Record_Viewprocesslog(SoftAssert softAssert, Object getUserRecord) throws IOException {
        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Automation Number is: " + automationNumber);
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");

        common.pause(40);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            /*
             * common.jsClick(processLogTitle);common.pause(15); if
             * (common.isElementDisplayed(processLogTitle)) {
             * common.waitUntilElementToBeVisible(processLogTitle); String pLog1 =
             * common.findElement(processLogTitle).getText();
             * common.log("Process Log Title is : " + pLog1);
             */

            common.jsClick(processLogTitle);

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);

            /*
             * Boolean header = common.isElementDisplayed(headerData);
             * common.log("Title is Header data :  >>" + header);
             *
             * // Material Type
             * common.log("Verifying Material Type value shown Empty in forms Before");
             *
             * // Material Type after
             * common.log("Verifying Material Type value shown correct in forms After");
             * common.pause(10);
             * softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),
             * creationOfParentWithChild.getPrice().split("--")[0].trim(),
             * "After Material Type value in form " +
             * common.findElement(materialTypeAfter).getText());
             *
             *
             * // Volume Unit
             * common.log("Verifying Volume Unit value shown Empty in forms Before");
             *
             * // Volume Unit after
             * common.log("Verifying Volume Unit value shown correct in forms After");
             * common.pause(10);
             * softAssert.assertEquals(common.findElement(volumeUnitAfter).getText(),
             * creationOfParentWithChild.getPrice().split("--")[0].trim(),
             * "After Volume Unit value in form " +
             * common.findElement(volumeUnitAfter).getText());
             *
             * // Unit Of Weight
             * common.log("Verifying Volume Unit value shown Empty in forms Before");
             *
             * // Unit of Weight after
             * common.log("Verifying Unit of Weight value shown correct in forms After");
             * common.pause(10);
             * softAssert.assertEquals(common.findElement(UnitOfWeightAfter).getText(),
             * creationOfParentWithChild.getPrice().split("--")[0].trim(),
             * "After Unit of Weight value in form " +
             * common.findElement(UnitOfWeightAfter).getText());
             *
             * // Price common.log("Verifying Price value shown Empty in forms Before");
             *
             * // Price after
             * common.log("Verifying Price value shown correct in forms After");
             * common.pause(10);
             * softAssert.assertEquals(common.findElement(priceAfter).getText(),
             * creationOfParentWithChild.getPrice().split("--")[0].trim(),
             * "After Price value in form " + common.findElement(priceAfter).getText());
             */
            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(Attributeicon);
            common.log("Click to Extract Attribute data details");
            common.jsClick(Attributeicon);
            common.pause(15);

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            /*
             * common.findElementBy(crossIconViewChangePage,
             * "close view details page").click();
             */
            common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

            common.jsClick(closeIconForProcessLog);
            common.log("Close the process log popup");
            common.pause(10);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.jsClick(closeIconForProcessLog);
            common.log("Close the process log popup");
        }
    }

    public void verify_Edited_Record_Through_Approver(String recordNumber, SoftAssert softAssert) throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_560");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.pause(10);

        common.findElementBy(approveBtn, "Click on approve option");
        common.jsClick(approveBtn);
        common.pause(20);

        common.pause(50);
        common.waitForElementToBeClickable(driver, classmodel, 250);
        ArrayList<String> getclassmodel = Common.getColumnDataComponentTestData("QAA-TC-560", "Model");
        common.fieldClear(classmodel, getclassmodel.get(0));
        common.pause(8);
        common.findElement(classmodel).sendKeys(getclassmodel.get(1));
        common.pause(20);

        /*
         * verify_Data_before_approve_And_after_approve(softAssert);
         */


        // common.findElementBy(approveButton, "Click on Approve Button").click();
        common.jsClick(approveButton);
        common.pause(10);



        /*
         * common.waitUntilElementToBeVisible(errorMessage);
         * common.log("Showing mandatory error"); List<WebElement> webElements =
         * driver.findElements(By.xpath("//p[@class='small ng-star-inserted']"));
         *
         * int count = webElements.size(); for (WebElement e : webElements) {
         * common.log("Error: " + e.getText()); } common.log("count of errors:" +
         * count);
         *
         * common.log("Model Displayed: " + common.isElementDisplayed(MandatoryModel));
         *
         * common.pause(10); common.findElementBy(closeErrors, "Close error").click();
         *
         * common.waitUntilElementToBeVisible(classmodel); ArrayList<String>
         * getclassmode = Common.getColumnDataComponentTestData("QAA-TC-560", "Model");
         * common.findElement(classmodel).sendKeys(getclassmode.get(0));
         * common.pause(8); String getValueOfclassmodel =
         * common.findElement(classmodel).getAttribute("value");
         * creationOfParentWithChild.setclassmodel(getValueOfclassmodel);
         * common.log("Value under Model is " +
         * creationOfParentWithChild.getclassmodel());
         *
         * common.findElementBy(approveButton, "Click on Approve Button").click();
         * common.pause(5);
         *
         * }
         */
    }


    public void summary_Verification(SoftAssert softAssert) throws Exception {
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.jsClick(DescriptionRuleFlow);
        common.log("Click on Classification with class type Flow");

        common.pause(50);
        all_Field_Summary_Verification(softAssert);

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
        common.log("Click on Close Button");
    }

    public void all_Field_Summary_Verification(SoftAssert softAssert) throws Exception {

        common.waitUntilElementToBeVisible(headerData);

        common.pause(10);

        // Material Type
        common.log("Verifying Material Type shown correct in Summary form "
                + creationOfParentWithChild.getMaterialType());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        // Industry Sector
        common.log("Verifying Industry Sector shown correct in Summary form "
                + creationOfParentWithChild.getIndustrySector());
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySec.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

        // Manufacture part number
        common.log("Verifying Manufacture part number shown correct in Summary form "
                + creationOfParentWithChild.getManufacturerPartNumber());
        softAssert.assertEquals(creationOfParentWithChild.getManufacturePartNumber(),
                manufacturerPartNum.getAttribute("value"),
                "Manufacture part number in form :  " + creationOfParentWithChild.getManufacturerPartNumber());

        // Material group
        common.log("Verifying Material group shown correct in Summary form "
                + creationOfParentWithChild.getMaterialGroup());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroup.getAttribute("value"),
                "Material group in form :  " + creationOfParentWithChild.getMaterialGroup());

        // Unit of Weight
        common.log("Verifying Unit of Weight shown correct in Summary form "
                + creationOfParentWithChild.getUnitOfWeight());
        softAssert.assertEquals(creationOfParentWithChild.getUnitOfWeight(), unitOfWeightField.getAttribute("value"),
                "Unit of Weight in form :  " + creationOfParentWithChild.getUnitOfWeight());

        // Volume unit
        common.log("Verifying Volume unit shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getVolumeUnit(), volumeUnitField.getAttribute("value"),
                "Volume unit in form :  " + creationOfParentWithChild.getVolumeUnit());

        // Material number reference
        common.log("Verifying Material number reference shown correct in Summary form "
                + creationOfParentWithChild.getMaterialNumberRef());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialNumberRef(), materialNumRef.getAttribute("value"),
                "Material number reference in form :  " + creationOfParentWithChild.getMaterialNumberRef());

        // Long description
        common.log(
                "Verifying Long Description shown correct in Summary form " + creationOfParentWithChild.getLongDesc());
        softAssert.assertEquals(creationOfParentWithChild.getLongDesc(), longDesc.getAttribute("value"),
                "Long Description in form :  " + creationOfParentWithChild.getLongDesc());

        // Price
        common.log("Verifying price shown correct in Summary form " + creationOfParentWithChild.getPrice());
        softAssert.assertEquals(creationOfParentWithChild.getPrice(), priceField.getAttribute("value"),
                "price value in form :  " + creationOfParentWithChild.getPrice());

        // Base unit of measure
        common.log(
                "Verifying Base Unit of measure in Summary form " + creationOfParentWithChild.getBasicUnitOfMeasure());
        softAssert.assertEquals(creationOfParentWithChild.getBasicUnitOfMeasure(),
                baseUnitOfMeasureInputField.getAttribute("value"),
                "Base Unit of Measure in form :  " + creationOfParentWithChild.getBasicUnitOfMeasure());

        // Short description
        common.log("Verifying short description shown correct in Summary form "
                + creationOfParentWithChild.getShortDesc());
        softAssert.assertEquals(creationOfParentWithChild.getShortDesc(), shortDesc.getAttribute("value"),
                "Volume of Unit in form :  " + creationOfParentWithChild.getShortDesc());

        // Class
        common.log("Verifying Class shown correct in Summary form " + creationOfParentWithChild.getclassField());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialClass().toLowerCase(),
                classField.getAttribute("value"), "Class in form :  " + creationOfParentWithChild.getclassField());

        // Color
        common.log("Verifying Color shown correct in Summary form " + creationOfParentWithChild.getAttributeColor());
        softAssert.assertEquals(creationOfParentWithChild.getAttributeColor(), attColor.getAttribute("value"),
                "Color in form :  " + creationOfParentWithChild.getAttributeColor());

        // Length
        common.log("Verifying Length shown correct in Summary form " + creationOfParentWithChild.getAttributeLength());
        softAssert.assertEquals(creationOfParentWithChild.getAttributeLength(), attLength.getAttribute("value"),
                "Length in form :  " + creationOfParentWithChild.getAttributeLength());

        // Type
        common.log("Verifying Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeType(), attType.getAttribute("value"),
                "Type in form :  " + creationOfParentWithChild.getAttributeType());

        // Material
        common.log("Verifying Material shown correct in Summary form "
                + creationOfParentWithChild.getAttributeMaterial());
        softAssert.assertEquals(creationOfParentWithChild.getAttributeMaterial(), attMaterial.getAttribute("value"),
                "Material in form :  " + creationOfParentWithChild.getAttributeMaterial());

        // Size
        common.log("Verifying Size shown correct in Summary form " + creationOfParentWithChild.getAttributeSize());
        softAssert.assertEquals(creationOfParentWithChild.getAttributeSize(), attSize.getAttribute("value"),
                "Size in form :  " + creationOfParentWithChild.getAttributeSize());

        // Text
        common.log("Verifying Text shown correct in Summary form " + creationOfParentWithChild.getAttributeText());
        softAssert.assertEquals(creationOfParentWithChild.getAttributeText().toLowerCase(),
                attText.getAttribute("value").toLowerCase(),
                "Text in form :  " + creationOfParentWithChild.getAttributeText());

    }

    public void fill_Header_and_multiple_class_at_initiator_step() throws IOException, InterruptedException {
        common.log("Inside fill_multiple_class_on_transaction_screen");
        @SuppressWarnings("static-access")
        ArrayList<String> getMaterialType = common.getColumnDataComponentTestData("QAA-TC-557", "Material Type");
        common.pause(10);
        common.jsClick(materialType);
        common.fieldClear(materialType, "Clearing Material type field");
        common.log("Select Material Type");
        common.log("Get Material type from Excel: " + getMaterialType.get(0));
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.pause(7);
        common.findElement(materialType).sendKeys(Keys.DOWN);
        common.findElement(materialType).sendKeys(Keys.ENTER);
        common.pause(5);
        String materialTypeValue = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(materialTypeValue);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());
        @SuppressWarnings("static-access")
        ArrayList<String> getMaterialGroup = common.getColumnDataComponentTestData("QAA-TC-557", "Material Group");
        common.log("Select Material Group");
        common.fieldClear(materialGroup, "Clearing Material group field");
        common.findElementBy(materialGroup, "Click on view dropdown icon").click();
        common.log("Get Material Group from Excel: " + getMaterialGroup.get(0));
        common.type(materialGroup, getMaterialGroup.get(0));
        common.pause(20);
        common.findElement(materialGroup).sendKeys(Keys.DOWN);
        common.findElement(materialGroup).sendKeys(Keys.ENTER);
        common.pause(5);
        String materialGroupValue = common.findElement(materialGroup).getAttribute("value");
        creationOfParentWithChild.setMaterialGroup(materialGroupValue);
        common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());
        // Select multiple class
        common.log("Select Material Class");
        common.log("Click on view dropdown icon");
//        common.scrollToElement(materialClassDropDownButton);
//        common.jsClick(materialClassDropDownButton);

        common.log("Click on view dropdown icon");
        common.scrollToElement(classField);
        common.jsClick(classField);
        common.log("Dropdown abacus open");
        common.pause(5);
        common.waitUntilElementToBeVisible(abacus);
        common.jsClick(abacus);
        common.log("Select ABACUS class from Class dropdown");

        common.scrollToElement(classField);
        common.jsClick(classField);
        common.log("dropdown open");
        common.pause(5);
        common.waitUntilElementToBeVisible(ballBearingOption);
        common.jsClick(ballBearingOption);
        common.log("Class ball");

    }

    public void fill_characterstics_data_for_multiple_class() throws IOException, InterruptedException {
        @SuppressWarnings("static-access")
        ArrayList<String> getAttWidth = common.getColumnDataComponentTestData("QAA-TC-557", "Width");
        common.log("Select Class attribute width");
        common.log("Click on view dropdown icon");
        common.jsClick(attWidth);
        // creationOfParentWithChild.setInitialWidthValue(getAttWidth.get(0));
        common.pause(20);
        common.log("Get Class attribute width from Excel: " + getAttWidth.get(0));
        common.findElement(attWidth).sendKeys(getAttWidth.get(0));
        common.pause(15);
        String widthValue = common.findElement(attWidth).getAttribute("value");
        creationOfParentWithChild.setInitialWidthValue(widthValue);
        common.log("Value under Width is " + creationOfParentWithChild.getInitialWidthValue());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttType = common.getColumnDataComponentTestData("QAA-TC-557", "Type");
        common.log("Select Class attribute type");
        common.findElementBy(attTypeVal, "Click on view dropdown icon").click();
        // creationOfParentWithChild.setInitialTypeValue(getAttType.get(0));
        common.log("Get Class attribute type from Excel: " + getAttType.get(0));
        common.findElement(attTypeVal).sendKeys(getAttType.get(0));
        common.pause(15);
        String typeValue = common.findElement(attTypeVal).getAttribute("value");
        creationOfParentWithChild.setInitialTypeValue(typeValue);
        common.log("Value under Type is " + creationOfParentWithChild.getInitialTypeValue());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttrLength = common.getColumnDataComponentTestData("QAA-TC-557", "Length");
        common.log("Select Class attribute Length");
        common.jsClick(attrLength);
        common.pause(20);
        common.log("Get Class attribute Length from Excel: " + getAttrLength.get(0));
        common.findElement(attrLength).sendKeys(getAttrLength.get(0));
        common.pause(30);
        common.findElement(attrLength).sendKeys(Keys.DOWN);
        common.findElement(attrLength).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttrLength = common.findElement(attrLength).getAttribute("value");
        creationOfParentWithChild.setInitialLengthValue(getClassAttrLength);
        common.log("Value under Attribute Length Field is " + creationOfParentWithChild.getLength());
        common.pause(10);
        common.waitUntilElementToBeVisible(abacusExten);
        common.jsClick(abacusExten);
        common.log("Extension open");
        common.pause(20);
        @SuppressWarnings("static-access")
        ArrayList<String> getAttCertificate = common.getColumnDataComponentTestData("QAA-TC-557",
                "Certification/Standard");
        common.log("Select Class attribute CERTIFICATION STANDARD");
        common.jsClick(attCertification);
        common.log("Get Class attribute Certification Standard from Excel: " + getAttCertificate.get(0));
        common.type(attCertification, getAttCertificate.get(0));
        common.pause(20);
        common.findElement(attCertification).sendKeys(Keys.DOWN);
        common.findElement(attCertification).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttCerticate = common.findElement(attCertification).getAttribute("value");
        creationOfParentWithChild.setInitialCertificationValue(getClassAttCerticate);
        common.log("Value under Attribute Certification Field is " + creationOfParentWithChild.getCertification());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttNumberOfRows = common.getColumnDataComponentTestData("QAA-TC-557", "Number Of Rows");
        common.log("Select Class attribute Number Of Rows");
        common.pause(15);
        common.log("Get Class attribute Number Of Rows from Excel: " + getAttNumberOfRows.get(0));
        common.findElement(attNoOfRows).sendKeys(getAttNumberOfRows.get(0));
        common.pause(20);
        String noOfRowsValue = common.findElement(attNoOfRows).getAttribute("value");
        creationOfParentWithChild.setInitialNumOfRowsValue(noOfRowsValue);
        common.log("Value under Attribute Certification Field is " + creationOfParentWithChild.getNoOfRows());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttrype = common.getColumnDataComponentTestData("QAA-TC-557", "Types");
        common.log("Select Class attribute type");
//        common.scrollToElement(attrType);
        common.pause(30);
        common.log("Get Class attribute type from Excel: " + getAttrype.get(0));
        common.findElement(attrType).sendKeys(getAttrype.get(0));
        common.pause(10);
        common.jsClick(attrType);
        common.jsClick(attrType);
        common.pause(10);
//        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(firstOptionForAdditionalFeature);
        common.pause(10);
        String getClassAttrTypes = common.findElement(attrType).getAttribute("value");
        creationOfParentWithChild.setInitialTypeValues(getClassAttrTypes);
        common.log("Value under Attribute type Field is " + creationOfParentWithChild.getType());

        common.log("Select ADDITIONAL FEATURES from list");
        common.jsClick(additionalFeatureLabel);
//        additionalFeatureLabel.click();
        common.pause(10);
        common.moveToElement(attAddFeatures);
        common.jsClick(attAddFeatures);
        common.pause(10);
        common.waitUntilElementToBeVisible(firstOptionForAdditionalFeature);
        common.jsClick(firstOptionForAdditionalFeature);
        common.pause(5);
        attAddFeatures.clear();
        attAddFeatures.click();
        common.pause(5);
        common.waitUntilElementToBeVisible(firstOptionForAdditionalFeature);
        common.jsClick(firstOptionForAdditionalFeature);
//        attAddFeatures.sendKeys(Keys.DOWN);
//        common.pause(5);
//        attAddFeatures.sendKeys(Keys.ENTER);
        common.pause(5);

        common.waitUntilElementToBeVisible(priceField);
        ArrayList<String> getPrice = Common.getColumnDataComponentTestData("QAA-TC-557", "Price");
        common.log("Select Class attribute price");
        common.log("Click on Price field");
//        common.scrollToElement(priceField);
        common.jsClick(priceField);
        common.jsClick(priceField);
        common.log("Get Price Value: " + getPrice.get(0));
        common.findElement(priceField).sendKeys(getPrice.get(0));
        String getPriceValue = common.findElement(priceField).getAttribute("value");
        creationOfParentWithChild.setPrice(getPriceValue);
        common.log("Value under Price is " + getPriceValue);
        common.pause(20);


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
    }

    @SuppressWarnings("unused")
    public void verify_Data_and_edit_attributes_for_MultipleClass(String recordNumber, SoftAssert softAssert)
            throws Exception {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(40);
        common.waitUntilElementToBeVisible(materialTypeOneColumn);
        verify_Data_edit_Attributes_before_approve(softAssert);
        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    private void verify_Data_edit_Attributes_before_approve(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);
        common.log("Verifying Material Group shown correct in reviewer form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroup.getAttribute("value"),
                "Material Group in form :  " + creationOfParentWithChild.getMaterialGroup());
        common.log("Verifying Material Type shown correct in reviewer form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());
        common.log("Verifying price shown correct in reviewer form");
        softAssert.assertEquals(creationOfParentWithChild.getPrice(), priceField.getAttribute("value"),
                "price value in form :  " + creationOfParentWithChild.getPrice());
        // change the width
        common.waitUntilElementToBeVisible(attWidth);
        common.fieldClear(attWidth, "Remove the value from width attribute");
        common.pause(10);
        common.waitUntilElementToBeVisible(attWidth);
        ArrayList<String> getWidth = common.getColumnDataComponentTestData("QAA-TC-557", "Width");
        common.findElement(attWidth).click();
        common.findElement(attWidth).sendKeys(getWidth.get(1));
        common.pause(10);
        String getValueofWidth = common.findElement(attWidth).getAttribute("value");
        creationOfParentWithChild.setAttributeWidthChngLog(creationOfParentWithChild.getAttributeWidth());
        creationOfParentWithChild.setAttributeWidth(getValueofWidth);
        common.log("value under width is " + creationOfParentWithChild.getAttributeWidth());
        // change the type
        common.waitUntilElementToBeVisible(attTypeVal);
        common.fieldClear(attTypeVal, "remove the value from type attribute");
        common.pause(10);
        common.waitUntilElementToBeVisible(attTypeVal);
        ArrayList<String> getType = common.getColumnDataComponentTestData("QAA-TC-557", "Type");
        common.findElement(attTypeVal).click();
        common.findElement(attTypeVal).sendKeys(getType.get(1));
        common.pause(10);
        String getValueofType = common.findElement(attTypeVal).getAttribute("value");
        creationOfParentWithChild.setAttributeTypeChnglog(creationOfParentWithChild.getAttributeType());
        creationOfParentWithChild.setAttributeType(getValueofWidth);
        common.log("value under type is " + creationOfParentWithChild.getAttributeType());
        // add other attributes value
        @SuppressWarnings("static-access")
        ArrayList<String> getAttOuterDiameter = common.getColumnDataComponentTestData("QAA-TC-557", "Outer Diameter");
        common.log("Select Class attribute Outer diameter");
        common.findElementBy(attOuterdia, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialOuterDiaValue(getAttOuterDiameter.get(0));
        common.log("Get Class attribute Outer diameter from Excel: " + getAttOuterDiameter.get(0));
        common.findElement(attOuterdia).sendKeys(getAttOuterDiameter.get(0));
        common.pause(15);
        String getClassAttOutDia = common.findElement(attOuterdia).getAttribute("value");
        creationOfParentWithChild.setInitialOuterDiaValue(getClassAttOutDia);
        common.log("Value under Attribute Outer dia Field is " + creationOfParentWithChild.getInitialOuterDiaValue());
        @SuppressWarnings("static-access")
        ArrayList<String> getDesignation = common.getColumnDataComponentTestData("QAA-TC-557", "Designation");
        common.log("Select Class attribute Designation");
        common.findElementBy(attDesignation, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialDesignationValue(getDesignation.get(0));
        common.log("Get Class attribute Designation from Excel: " + getDesignation.get(0));
        common.findElement(attDesignation).sendKeys(getDesignation.get(0));
        common.pause(15);
        String getClassAttDesignation = common.findElement(attDesignation).getAttribute("value");
        creationOfParentWithChild.setInitialDesignationValue(getClassAttDesignation);
        common.log(
                "Value under Attribute Designation Field is " + creationOfParentWithChild.getInitialDesignationValue());
        common.waitUntilElementToBeVisible(abacusExten);
        common.findElement(abacusExten).click();
        common.log("extension open");
        common.pause(20);
        // change the certification
        common.waitUntilElementToBeVisible(attCertification);
        common.fieldClear(attCertification, "remove the value from certification attribute");
        common.pause(10);
        common.waitUntilElementToBeVisible(attCertification);
        ArrayList<String> getCertication = common.getColumnDataComponentTestData("QAA-TC-557",
                "Certification/Standard");
        common.findElement(attCertification).click();
        common.log("Get Class attribute Certification Standard from Excel: " + getCertication.get(1));
        common.type(attCertification, getCertication.get(1));
        common.pause(10);
        common.findElement(attCertification).sendKeys(Keys.DOWN);
        common.findElement(attCertification).sendKeys(Keys.ENTER);
        common.pause(15);
        String getValueofCertification = common.findElement(attCertification).getAttribute("value");
        creationOfParentWithChild
                .setAttributeCertificationChngLog(creationOfParentWithChild.getAttributeCertification());
        creationOfParentWithChild.setAttributeCertification(getValueofCertification);
        common.log(
                "Value under Attribute Designation Field is " + creationOfParentWithChild.getAttributeCertification());
        // change the number of rows
        common.waitUntilElementToBeVisible(attNoOfRows);
        common.fieldClear(attNoOfRows, "Remove the value from number of rows attribute");
        common.pause(10);
        common.waitUntilElementToBeVisible(attNoOfRows);
        ArrayList<String> getNoOfRows = common.getColumnDataComponentTestData("QAA-TC-557", "Number Of Rows");
        common.findElement(attNoOfRows).click();
        common.findElement(attNoOfRows).sendKeys(getNoOfRows.get(1));
        common.pause(10);
        String getValueofNoOfRows = common.findElement(attNoOfRows).getAttribute("value");
        creationOfParentWithChild.setAttributeNoOfRowsChnglog(creationOfParentWithChild.getAttributeNoOfRows());
        creationOfParentWithChild.setAttributeNoOfRows(getValueofNoOfRows);
        common.log("Value under Attribute Number Of rows Field is " + creationOfParentWithChild.getAttributeNoOfRows());
        // add abacus attributes
        @SuppressWarnings("static-access")
        ArrayList<String> getAttNumberOfDecks = common.getColumnDataComponentTestData("QAA-TC-557", "Number Of Decks");
        common.log("Select Class attribute Number Of Decks");
        creationOfParentWithChild.setInitialNumOfDecksValue(getAttNumberOfDecks.get(0));
        common.pause(20);
        common.log("Get Class attribute Number Of Decks from Excel: " + getAttNumberOfDecks.get(0));
        common.findElement(attNoOfDecks).sendKeys(getAttNumberOfDecks.get(0));
        common.pause(20);
        String getClassAttNoOfDecks = common.findElement(attNoOfDecks).getAttribute("value");
        creationOfParentWithChild.setInitialNumOfDecksValue(getClassAttNoOfDecks);
        common.log("Value under Attribute Number of Decks Field is " + creationOfParentWithChild.getNoOfDecks());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttDimensions = Common.getColumnDataComponentTestData("QAA-TC-557", "Dimensions");
        common.log("Select Class attribute Dimensions");
        common.findElement(attDimensions).click();
        common.log("Get Class attribute type from Excel: " + getAttDimensions.get(0));
        common.type(attDimensions, getAttDimensions.get(0));
        common.pause(30);
        common.findElement(attDimensions).sendKeys(Keys.DOWN);
        common.findElement(attDimensions).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttDimension = common.findElement(attDimensions).getAttribute("value");
        creationOfParentWithChild.setInitialDimensionsValue(getClassAttDimension);
        common.log("Value under Attribute Dimension Field is " + creationOfParentWithChild.getDimensions());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttHazardClass = Common.getColumnDataComponentTestData("QAA-TC-557", "Hazard Class");
        common.log("Select Class attribute Hazard Class");
        common.findElement(attHazardClass).click();
        common.log("Get Class attribute Hazard Class from Excel: " + getAttDimensions.get(0));
        common.type(attHazardClass, getAttHazardClass.get(0));
        common.pause(30);
        common.findElement(attHazardClass).sendKeys(Keys.DOWN);
        common.findElement(attHazardClass).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttHazardClass = common.findElement(attHazardClass).getAttribute("value");
        creationOfParentWithChild.setInitialHazardClassValue(getClassAttHazardClass);
        common.log("Value under Attribute Hazard Class Field is " + creationOfParentWithChild.getHazardClass());
    }

    public void verify_reviewer_data_and_add_on_approver(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        // verify rev process logs at approval step
        verify_process_logs_reviewer(softAssert);
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(40);
        // change the outer diameter
        common.waitUntilElementToBeVisible(attOuterdia);
        common.fieldClear(attOuterdia, "remove the value from OuterDia attribute");
        common.pause(10);
        common.waitUntilElementToBeVisible(attOuterdia);
        ArrayList<String> getOutDia = common.getColumnDataComponentTestData("QAA-TC-557", "Outer Diameter");
        common.findElement(attOuterdia).click();
        common.findElement(attOuterdia).sendKeys(getOutDia.get(1));
        common.pause(10);
        String getValueofOutDia = common.findElement(attOuterdia).getAttribute("value");
        creationOfParentWithChild.setAttributeOutDiaChngLog(creationOfParentWithChild.getAttributeOutDia());
        creationOfParentWithChild.setAttributeOutDia(getValueofOutDia);
        common.log("value under OutDiameter is " + creationOfParentWithChild.getAttributeOutDia());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttNoOfRows = common.getColumnDataComponentTestData("QAA-TC-557", "No of Rows");
        common.log("Select Class attribute NO OF ROWS");
        common.findElementBy(attNoOfRow, "Click on view dropdown icon").click();
        creationOfParentWithChild.setInitialNoOfRowsValue(getAttNoOfRows.get(0));
        common.log("Get Class attribute NO OF ROWS from Excel: " + getAttNoOfRows.get(0));
        common.findElement(attNoOfRow).sendKeys(getAttNoOfRows.get(0));
        common.pause(15);
        String getClassAttNoOfRows = common.findElement(attNoOfRow).getAttribute("value");
        creationOfParentWithChild.setInitialNoOfRowsValue(getClassAttNoOfRows);
        common.log("Value under Attribute No of rows Field is " + creationOfParentWithChild.getInitialNoOfRowsValue());
        @SuppressWarnings("static-access")
        ArrayList<String> getAttBoreDiameter = common.getColumnDataComponentTestData("QAA-TC-557", "Bore Diameter");
        common.log("Select Class attribute BORE DIAMETER");
        common.log("Click on view dropdown icon");
        common.jsClick(attBoreDia);
        common.pause(15);
        creationOfParentWithChild.setInitialBoreDiaValue(getAttBoreDiameter.get(0));
        common.log("Get Class attribute BORE DIAMETER from Excel: " + getAttBoreDiameter.get(0));
        common.findElement(attBoreDia).sendKeys(getAttBoreDiameter.get(0));
        common.pause(20);
        String getClassAttBoreDia = common.findElement(attBoreDia).getAttribute("value");
        creationOfParentWithChild.setInitialBoreDiaValue(getClassAttBoreDia);
        common.log("Value under Attribute Bore dia Field is " + creationOfParentWithChild.getInitialBoreDiaValue());
        common.waitUntilElementToBeVisible(abacusExten);
        common.findElement(abacusExten).click();
        common.log("Extension open");
        common.pause(20);
        // change the number of decks
        common.waitUntilElementToBeVisible(attNoOfDecks);
        common.fieldClear(attNoOfDecks, "Remove the value from number of decks attribute");
        common.pause(10);
        common.waitUntilElementToBeVisible(attNoOfDecks);
        ArrayList<String> getNoOfDecks = common.getColumnDataComponentTestData("QAA-TC-557", "Number Of Decks");
        common.findElement(attNoOfDecks).click();
        common.findElement(attNoOfDecks).sendKeys(getNoOfDecks.get(1));
        common.pause(10);
        String getValueofNoOfDecks = common.findElement(attNoOfDecks).getAttribute("value");
        creationOfParentWithChild.setAttributeNoOfDecksChnglog(creationOfParentWithChild.getAttributeNoOfDecks());
        creationOfParentWithChild.setAttributeNoOfDecks(getValueofNoOfDecks);
        common.log(
                "Value under Attribute Number Of Decks Field is " + creationOfParentWithChild.getAttributeNoOfDecks());
        @SuppressWarnings("static-access")
        ArrayList<String> getBeadMaterial = Common.getColumnDataComponentTestData("QAA-TC-557", "Bead Material");
        common.log("Select Class attribute Bead Material");
        common.findElement(attBeadMat).click();
        common.log("Get Class attribute Bead Material from Excel: " + getBeadMaterial.get(0));
        common.type(attBeadMat, getBeadMaterial.get(0));
        common.pause(30);
        common.findElement(attBeadMat).sendKeys(Keys.DOWN);
        common.findElement(attBeadMat).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttBeadMat = common.findElement(attBeadMat).getAttribute("value");
        creationOfParentWithChild.setInitialBeadMatValue(getClassAttBeadMat);
        common.log("Value under Attribute Bead Material Field is " + creationOfParentWithChild.getBeadMat());
        @SuppressWarnings("static-access")
        ArrayList<String> getFrameMaterial = Common.getColumnDataComponentTestData("QAA-TC-557", "Frame Material");
        common.log("Select Class attribute Frame Material");
        common.findElement(attFrameMat).click();
        common.log("Get Class attribute type from Excel: " + getFrameMaterial.get(0));
        common.type(attFrameMat, getFrameMaterial.get(0));
        common.pause(30);
        common.findElement(attFrameMat).sendKeys(Keys.DOWN);
        common.findElement(attFrameMat).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttFrameMat = common.findElement(attFrameMat).getAttribute("value");
        creationOfParentWithChild.setInitialFrameMatValue(getClassAttFrameMat);
        common.log("Value under Attribute Frame Material Field is " + creationOfParentWithChild.getFrameMat());
        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    public void verify_process_logs_reviewer(SoftAssert softAssert) {
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(15);
        if (common.isElementDisplayed(completedViewProcessLog)) {
            common.waitUntilElementToBeVisible(completedViewProcessLog);
            String pLog = common.findElement(completedViewProcessLog).getText();
            common.log("Process Log Title is : " + pLog);
            common.findElement(completedViewProcessLog).click();
            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");
            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            common.pause(25);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);
            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);
            // before width
            common.log("Verifying width shown correct in forms Before");
            softAssert.assertEquals(common.findElement(widthBefore).getText(),
                    creationOfParentWithChild.getAttributeWidthChnglog(),
                    "Before width in form " + common.findElement(widthBefore).getText());
            // after width
            common.log("Verifying width shown correct in forms after");
            softAssert.assertEquals(common.findElement(widthAfter).getText(),
                    creationOfParentWithChild.getAttributeWidth(),
                    "after width in form " + common.findElement(widthAfter).getText());
            // before type
            common.log("Verifying type shown correct in forms before");
            softAssert.assertEquals(common.findElement(typeBefore).getText(),
                    creationOfParentWithChild.getAttributeTypeChnglog(),
                    "after type in form " + common.findElement(typeBefore).getText());
            // after type
            common.log("Verifying type shown correct in forms After");
            softAssert.assertEquals(common.findElement(typeAfter).getText(),
                    creationOfParentWithChild.getAttributeType(),
                    "After type in form " + common.findElement(typeAfter).getText());
            // before OutDia
            common.log("Verifying outer Diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(outerDiaBefore).getText(), "",
                    "Before Outer Diameter in form " + common.findElement(outerDiaBefore).getText());
            // after OutDia
            common.log("Verifying Outer Diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(outerDiaAfter).getText(),
                    creationOfParentWithChild.getInitialOuterDiaValue(),
                    "After Outer Diameter in form " + common.findElement(outerDiaAfter).getText());
            common.pause(10);
            // before OutDia
            common.log("Verifying outer Diameter shown correct in forms Before");
            softAssert.assertEquals(common.findElement(outerDiaBefore).getText(), "",
                    "Before Outer Diameter in form " + common.findElement(outerDiaBefore).getText());
            // after OutDia
            common.log("Verifying Outer Diameter shown correct in forms After");
            softAssert.assertEquals(common.findElement(outerDiaAfter).getText(),
                    creationOfParentWithChild.getInitialOuterDiaValue(),
                    "After Outer Diameter in form " + common.findElement(outerDiaAfter).getText());
            common.pause(10);
            // before Designation
            common.log("Verifying Designation shown correct in forms Before");
            softAssert.assertEquals(common.findElement(designationBefore).getText(), "",
                    "Before designation in form " + common.findElement(designationBefore).getText());
            // after Designation
            common.log("Verifying Designation shown correct in forms After");
            softAssert.assertEquals(common.findElement(designationAfter).getText(),
                    creationOfParentWithChild.getInitialDesignationValue(),
                    "After Outer Diameter in form " + common.findElement(designationAfter).getText());
            common.pause(10);
            common.log("Close View details page ");
            common.jsClick(viewDetailes);
            common.pause(10);
            common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButtonAfterEdit);
            common.pause(20);

            // before Dimensions
            if (common.isElementDisplayed(dimensionBefore)) {
                common.log("Verifying Dimensions shown correct in forms Before");
                softAssert.assertEquals(common.findElement(dimensionBefore).getText(), "",
                        "Before dimensions in form " + common.findElement(dimensionBefore).getText());
                // after Dimensions
                common.log("Verifying Dimensions shown correct in forms After");
                softAssert.assertEquals(common.findElement(dimensionAfter).getText(),
                        creationOfParentWithChild.getDimensions(),
                        "After dimensions in form " + common.findElement(dimensionAfter).getText());
            }

            // before certification
            if (common.isElementDisplayed(certificationBefore)) {
                common.log("Verifying certification shown correct in forms Before");
                softAssert.assertEquals(common.findElement(certificationBefore).getText(),
                        creationOfParentWithChild.getAttributeCertificationChnglog(),
                        "Before certification in form " + common.findElement(certificationBefore).getText());
                // after certification
                common.log("Verifying certification shown correct in forms after");
                softAssert.assertEquals(common.findElement(certificationAfter).getText(),
                        creationOfParentWithChild.getAttributeCertification(),
                        "after certification in form " + common.findElement(certificationAfter).getText());
            }

            // before NumberOfdecks
            if (common.isElementDisplayed(numberOfDecksBefore)) {
                common.log("Verifying NoOfdecks shown correct in forms Before");
                softAssert.assertEquals(common.findElement(numberOfDecksBefore).getText(), "",
                        "Before NoOfdecks in form " + common.findElement(numberOfDecksBefore).getText());
                // after NumberOfdecks
                common.log("Verifying NoOfdecks shown correct in forms After");
                softAssert.assertEquals(common.findElement(numberOfDecksAfter).getText(),
                        creationOfParentWithChild.getNoOfDecks(),
                        "After NoOfdecks in form " + common.findElement(numberOfDecksAfter).getText());
            }

            // before numberOfRows
            if (common.isElementDisplayed(numberOfRowsBefore)) {
                common.log("Verifying noOfRows shown correct in forms Before");
                softAssert.assertEquals(common.findElement(numberOfRowsBefore).getText(),
                        creationOfParentWithChild.getAttributeNoOfRowsChnglog(),
                        "Before numberOfRows in form " + common.findElement(numberOfRowsBefore).getText());
                // after numberOfRows
                common.log("Verifying noOfRows shown correct in forms after");
                softAssert.assertEquals(common.findElement(numberOfRowsAfter).getText(),
                        creationOfParentWithChild.getAttributeNoOfRows(),
                        "after numberOfRows in form " + common.findElement(numberOfRowsAfter).getText());
            }

            // before Hazard
            if (common.isElementDisplayed(hazardClassBefore)) {
                common.log("Verifying hazardClass shown correct in forms Before");
                softAssert.assertEquals(common.findElement(hazardClassBefore).getText(), "",
                        "Before hazardClass in form " + common.findElement(hazardClassBefore).getText());
                // after Hazard
                common.log("Verifying hazardClass shown correct in forms After");
                softAssert.assertEquals(common.findElement(hazardClassAfter).getText(),
                        creationOfParentWithChild.getHazardClass(),
                        "After hazardClass in form " + common.findElement(hazardClassAfter).getText());
            }

            common.log("Close View details page ");
            common.jsClick(viewDetailes);
            common.pause(10);
            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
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
    }

    public void view_process_logs_app_for_multiple_class_attributes(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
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
        common.waitUntilElementToBeVisible(firstValueMaterialMaster);

        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(viewPLog);
        common.pause(10);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(30);
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);
            common.jsClick(processLogTitle);
            common.pause(5);
            String status = common.findElement(statusCompleted).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "COMPLETED");
            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);
            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);
            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);
            // before OuterDia
            common.log("Verifying OuterDia shown correct in forms Before");
            softAssert.assertEquals(common.findElement(outerDiaBefore).getText(),
                    creationOfParentWithChild.getAttributeOutDiaChnglog(),
                    "Before OuterDia in form " + common.findElement(outerDiaBefore).getText());
            // after OuterDia
            common.log("Verifying OuterDia shown correct in forms after");
            softAssert.assertEquals(common.findElement(outerDiaAfter).getText(),
                    creationOfParentWithChild.getAttributeOutDia(),
                    "after OuterDia in form " + common.findElement(outerDiaAfter).getText());
            // before BoreDia
            common.log("Verifying BoreDia shown correct in forms Before");
            softAssert.assertEquals(common.findElement(boreDiaBefore).getText(), "",
                    "Before BoreDia in form " + common.findElement(boreDiaBefore).getText());
            // after BoreDia
            common.log("Verifying BoreDia shown correct in forms After");
            softAssert.assertEquals(common.findElement(boreDiaAfter).getText(),
                    creationOfParentWithChild.getInitialBoreDiaValue(),
                    "After BoreDia in form " + common.findElement(boreDiaAfter).getText());
            // before NoOfRows
            common.log("Verifying noOfRows shown correct in forms Before");
            softAssert.assertEquals(common.findElement(noOfRowsBefore).getText(), "",
                    "Before noOfRows in form " + common.findElement(noOfRowsBefore).getText());
            // after NoOfRows
            common.log("Verifying noOfRows shown correct in forms After");
            softAssert.assertEquals(common.findElement(noOfRowsAfter).getText(),
                    creationOfParentWithChild.getInitialNoOfRowsValue(),
                    "After type in form " + common.findElement(noOfRowsAfter).getText());
            common.pause(10);
            common.log("Close View details page ");
            common.jsClick(viewDetailes);
            common.pause(10);
            common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButtonAfterEdit);
            common.pause(15);

            // before NumberOfDecks
            if (common.isElementDisplayed(numberOfDecksBefore)) {
                common.log("Verifying NumberOFDecks shown correct in forms Before");
                softAssert.assertEquals(common.findElement(numberOfDecksBefore).getText(),
                        creationOfParentWithChild.getAttributeNoOfDecksChnglog(),
                        "Before NumberOFDecks in form " + common.findElement(numberOfDecksBefore).getText());
                // after NumberOfDecks
                common.log("Verifying NumberOFDecks shown correct in forms after");
                softAssert.assertEquals(common.findElement(numberOfDecksAfter).getText(),
                        creationOfParentWithChild.getAttributeNoOfDecks(),
                        "after NumberOFDecks in form " + common.findElement(numberOfDecksAfter).getText());

            }

            // before BeadMat
            if (common.isElementDisplayed(BeadMatBefore)) {
                common.log("Verifying BeadMat shown correct in forms Before");
                softAssert.assertEquals(common.findElement(BeadMatBefore).getText(), "",
                        "Before BeadMat in form " + common.findElement(BeadMatBefore).getText());
                // after BeadMat
                common.log("Verifying BeadMat shown correct in forms After");
                softAssert.assertEquals(common.findElement(BeadMatAfter).getText(), creationOfParentWithChild.getBeadMat(),
                        "After BeadMat in form " + common.findElement(BeadMatAfter).getText());
            }

            // before FrameMat
            if (common.isElementDisplayed(FrameMatBefore)) {
                common.log("Verifying FrameMat shown correct in forms Before");
                softAssert.assertEquals(common.findElement(FrameMatBefore).getText(), "",
                        "Before FrameMat in form " + common.findElement(FrameMatBefore).getText());
                // after FrameMat
                common.log("Verifying FrameMat shown correct in forms After");
                softAssert.assertEquals(common.findElement(FrameMatAfter).getText(),
                        creationOfParentWithChild.getFrameMat(),
                        "After FrameMat in form " + common.findElement(FrameMatAfter).getText());
            }
            common.log("Close View details page ");
            common.jsClick(viewDetailes);
            common.pause(10);
            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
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
        verify_Summary_at_Final_stage(softAssert);
        common.pause(10);
        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "Click on profile icon").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(signOut);
        common.findElementBy(signOut, "Click on signout").click();
        common.pause(10);
    }

    private void verify_Summary_at_Final_stage(SoftAssert softAssert) {
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");
        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.findElementBy(DescriptionRuleFlow, "Click on classification with class type").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);
        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());
        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroup.getAttribute("value"),
                "Material Group in form :  " + creationOfParentWithChild.getMaterialGroup());
        common.log("Verifying price shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getPrice(), priceField.getAttribute("value"),
                "price value in form :  " + creationOfParentWithChild.getPrice());
        common.log("Verifying width shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeWidth(), attWidth.getAttribute("value"),
                "width value in form :  " + creationOfParentWithChild.getInitialWidthValue());
        common.log("Verifying Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeType(), attTypeVal.getAttribute("value"),
                " Type value in form :  " + creationOfParentWithChild.getInitialTypeValue());
        common.log("Verifying Length shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLength(), attrLength.getAttribute("value"),
                "Length in form :  " + creationOfParentWithChild.getLength());
        common.log("Verifying Outer Diameter shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeOutDia(), attOuterdia.getAttribute("value"),
                "Outer Diameter in form :  " + creationOfParentWithChild.getInitialOuterDiaValue());
        common.log("Verifying Designation shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getInitialDesignationValue(),
                attDesignation.getAttribute("value"),
                "Designation in form :  " + creationOfParentWithChild.getInitialDesignationValue());
        common.log("Verifying Bore Diameter shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getInitialBoreDiaValue(), attBoreDia.getAttribute("value"),
                "Bore Diameter in form :  " + creationOfParentWithChild.getInitialBoreDiaValue());
        common.log("Verifying No Of Rows shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeNoOfRows(), attNoOfRow.getAttribute("value"),
                "No Of Rows in form :  " + creationOfParentWithChild.getInitialNoOfRowsValue());
        common.waitUntilElementToBeVisible(abacusExten);
        common.findElement(abacusExten).click();
        common.log("Extension open");
        common.pause(20);

        common.log("Verifying Certification shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeCertification(),
                attCertification.getAttribute("value"),
                "Certification in form :  " + creationOfParentWithChild.getCertification());
        common.log("Verifying Number of rows shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeNoOfRows(), attNoOfRows.getAttribute("value"),
                "Number of rows in form :  " + creationOfParentWithChild.getNoOfRows());
        common.log("Verifying Number of Decks shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getAttributeNoOfDecks(), attNoOfDecks.getAttribute("value"),
                "Number of Decks in form :  " + creationOfParentWithChild.getNoOfDecks());
        common.log("Verifying Dimensions shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getDimensions(), attDimensions.getAttribute("value"),
                "Dimensions in form :  " + creationOfParentWithChild.getDimensions());
        common.log("Verifying Hazard Class shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getHazardClass(), attHazardClass.getAttribute("value"),
                "Hazard Class in form :  " + creationOfParentWithChild.getHazardClass());
        common.log("Verifying Bead Material shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getBeadMat(), attBeadMat.getAttribute("value"),
                "Bead Material in form :  " + creationOfParentWithChild.getBeadMat());
        common.log("Verifying Frame Material shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getFrameMat(), attFrameMat.getAttribute("value"),
                "Frame Material in form :  " + creationOfParentWithChild.getFrameMat());
        common.log("Verifying Types shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getType(), attrType.getAttribute("value"),
                "Types in form :  " + creationOfParentWithChild.getType());

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElementBy(summaryCloseButton, "Close summary page").click();
    }

    public void copy_Record(SoftAssert softAssert) throws Exception {
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(5);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.jsClick(dataTab);
        }

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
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

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(copyRecordButton);
        common.jsClick(copyRecordButton);
        common.log("Click on copy Icon");

        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.jsClick(DescriptionRuleFlow);
        common.log("Click on Classification with class type Flow");

        common.pause(80);
        common.waitUntilElementToBeVisible(copyButton);
        common.jsClick(copyButton);
        common.log("Click on copy Icon");

        common.pause(50);

        // update automation number
        common.log("Enter automation Number");
        common.findElementBy(automationNumber, "Click on automation Number").click();
        common.fieldClear(automationNumber, "Clear the previous values");
        common.pause(5);
        String automationNumberValue = common.generateRandomNumber(8);
        common.type(automationNumber, automationNumberValue);
        common.pause(5);
        creationOfParentWithChild.setAutomationNumber(automationNumberValue);

        common.log("Automation number - " + creationOfParentWithChild.getAutomationNumber());

        all_Field_Summary_Verification(softAssert);

        common.log("Click on submit button");
        common.jsClick(submitBtn);
        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display:  " + successStr);
        common.pause(30);

        common.refreshPage();
        common.pause(5);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");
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
        common.log("copy scenario");

        // view_Process_Log_Change(softAssert);

    }

    public void copy_Reviewer(SoftAssert softAssert) throws IOException, InterruptedException {

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        common.pause(10);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(10);

        // Text
        ArrayList<String> getAttText = Common.getColumnDataComponentTestData("QAA-TC-551", "Text");
        common.log("Select Class attribute Text");
        common.log("Click on view dropdown icon");
        common.scrollToElement(attText);
        common.jsClick(attText);
        common.pause(5);
        common.log("Get Class attribute type from Excel: " + getAttText.get(0));
        common.findElement(attText).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.DELETE);
        common.pause(5);
        common.log("Add attribute class");
        common.type(attText, getAttText.get(0));
        common.pause(10);
        common.findElement(industrySec).sendKeys(Keys.DOWN);
        common.findElement(industrySec).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttTextUpdate = attText.getAttribute("value");
        creationOfParentWithChild.setAttributeTextChnglog(creationOfParentWithChild.getAttributeText());
        creationOfParentWithChild.setAttributeText(getClassAttTextUpdate);
        common.log("Value under Attribute Text Field is " + creationOfParentWithChild.getAttributeText());

        common.pause(10);
        // Industry sector
        ArrayList<String> getIndustrySec = Common.getColumnDataComponentTestData("QAA-TC-551", "Industry_sector");
        common.log("Click on view dropdown icon");
        common.jsClick(industrySec);
        common.pause(10);
        common.log("Get industrySec from Excel: " + getIndustrySec.get(0));
        common.findElement(industrySec).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(industrySec).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(industrySec).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(industrySec, getIndustrySec.get(0));
        common.pause(20);
        common.findElement(industrySec).sendKeys(Keys.DOWN);
        common.findElement(industrySec).sendKeys(Keys.ENTER);
        common.pause(15);
        String getIndustrySecUpdate = common.findElement(industrySec).getAttribute("value");
        creationOfParentWithChild.setIndustrySectorChnglog(creationOfParentWithChild.getIndustrySector());
        creationOfParentWithChild.setIndustrySector(getIndustrySecUpdate);
        common.log("Value under industrySec Field is " + creationOfParentWithChild.getIndustrySector());

        // Material number reference
        ArrayList<String> getMaterialRef = Common.getColumnDataComponentTestData("QAA-TC-551",
                "Material number reference");
        common.log("Click on view dropdown icon");
        common.jsClick(materialNumRef);
        common.log("Get Material number reference from Excel: " + getMaterialRef.get(0));
        common.findElement(materialNumRef).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(materialNumRef).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(materialNumRef).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(materialNumRef, getMaterialRef.get(0));
        common.pause(20);
        common.findElement(materialNumRef).sendKeys(Keys.DOWN);
        common.findElement(materialNumRef).sendKeys(Keys.ENTER);
        common.pause(10);
        String getMaterialRefUpdate = common.findElement(materialNumRef).getAttribute("value");
        creationOfParentWithChild.setMaterialNumberRefChnglog(creationOfParentWithChild.getMaterialNumberRef());
        creationOfParentWithChild.setMaterialNumberRef(getMaterialRefUpdate);
        common.log(
                "Value under Material number reference Field is " + creationOfParentWithChild.getMaterialNumberRef());

        // Long and short description
        common.pause(10);

        common.log("copy - Description verification copy 1");
        ArrayList<String> getLongDesc = Common.getColumnDataComponentTestData("QAA-TC-551", "Long Description");
        ArrayList<String> getShortDesc = Common.getColumnDataComponentTestData("QAA-TC-551", "Short Description");
        verify_Long_And_Short_Description(getLongDesc.get(0), getShortDesc.get(0));

        common.pause(10);

        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();

    }

    public void copy_Approver(SoftAssert softAssert) {
        common.log("Copy --- approval --- before rejection");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        // verify changelog
        verify_Changes(softAssert);
        common.pause(20);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(approveBtn);
        common.findElementBy(approveBtn, "Approve option available").click();
        common.pause(20);

        common.log("Click on approve drop-down icon");
        common.waitUntilElementToBeVisible(approveDropDownIcon);
        common.jsClick(approveDropDownIcon);
        common.log("Selected");

        common.pause(5);
        common.waitUntilElementToBeVisible(sendForCorrectionOption);
        common.log("Click on Send For Correction Option");
        common.findElement(sendForCorrectionOption).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(rejectionCommentBox);
        common.findElementBy(rejectionCommentBox, "Enter rejection comment").sendKeys("Rejected new record");

        common.findElementBy(submitButtonRejectionFlow, "Click on Submit for rejection Flow").click();
        common.pause(30);

    }

    public void verify_Changes(SoftAssert softAssert) {
        common.log("Select view process log option");
        common.jsClick(viewPLog);
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(15);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.log("Click on Process log title");
            common.jsClick(processLogTitle);

            common.pause(15);
            if (!common.isElementDisplayed(statusReady)) {
                common.jsClick(processLogTitle);
                common.pause(15);
            }
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);
            common.waitUntilElementToBeVisible(industrySectorBefore);

            common.log("Change log verification for data entered while approving record from reviewer step");

            // Industry sector before
            common.log("Verifying Industry Sector value shown Empty in forms Before");
            softAssert.assertEquals(common.findElement(industrySectorBefore).getText(),
                    creationOfParentWithChild.getIndustrySectorChnglog(),
                    "Before Industry Sector value  in form " + common.findElement(industrySectorBefore).getText());

            // Industry sector after
            common.log("Verifying Industry Sector value shown correct in forms After");
            softAssert.assertEquals(common.findElement(industrySectorAfter).getText(),
                    creationOfParentWithChild.getIndustrySector().split("--")[0].trim(),
                    "After Industry Sector value in form " + common.findElement(industrySectorAfter).getText());

            common.pause(10);
            // Material Number Reference before
            if (common.isElementDisplayed(materialRefBefore)) {
                common.log("Verifying Material Number Reference value shown Empty in forms Before");
                softAssert.assertEquals(common.findElement(materialRefBefore).getText(),
                        creationOfParentWithChild.getMaterialNumberRefChnglog(),
                        "Before Material Number Reference value  in form "
                                + common.findElement(materialRefBefore).getText());

                // Material Number Reference after
                common.log("Verifying Material Number Reference value shown correct in forms After");
                softAssert.assertEquals(common.findElement(materialRefAfter).getText(),
                        creationOfParentWithChild.getMaterialNumberRef().split("--")[0].trim(),
                        "After Material Number Reference value in form " + common.findElement(materialRefAfter).getText());
            }
            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);

            // before text
            common.log("Verifying text shown correct in forms Before");
            softAssert.assertEquals(common.findElement(textBefore).getText(),
                    creationOfParentWithChild.getAttributeTextChnglog(),
                    "Before text in form " + common.findElement(textBefore).getText());

            // after text
            common.log("Verifying text shown correct in forms After");
            softAssert.assertEquals(common.findElement(textAfter).getText(),
                    creationOfParentWithChild.getAttributeText(),
                    "After text in form " + common.findElement(textAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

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

    public void approve_After_Rejection(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(myReqTab);
        common.findElementBy(myReqTab, "Click on myRequest menu").click();
        common.pause(10);
        common.jsClick(myReqTab);

        if (!myRrequestHeader.isDisplayed()) {
            common.findElementBy(myReqTab, "Click on MyRequest menu again").click();
        }

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        // approve
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(40);

        // update class
        ArrayList<String> getClassUpdate = Common.getColumnDataComponentTestData("QAA-TC-551", "Class");
        common.log("Select Class");
        common.jsClick(classField);
        common.log("Click on view dropdown icon");
        common.log("Get Class from Excel: " + getClassUpdate.get(0));
        common.findElement(classField).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(classField).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(classField).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(classField, getClassUpdate.get(0));
        common.pause(20);
        common.findElement(classField).sendKeys(Keys.DOWN);
        common.findElement(classField).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassValUpdate = common.findElement(classField).getAttribute("value");
        creationOfParentWithChild.setMaterialClass(getClassValUpdate);
        common.log("Class Field is " + creationOfParentWithChild.getMaterialClass());
        common.pause(20);

        common.log("copy - Description verification copy 2");
        ArrayList<String> getLongDesc2 = Common.getColumnDataComponentTestData("QAA-TC-551", "Long Description");
        ArrayList<String> getShortDesc2 = Common.getColumnDataComponentTestData("QAA-TC-551", "Short Description");
        verify_Long_And_Short_Description(getLongDesc2.get(1), getShortDesc2.get(1));

        // classAttWidth
        ArrayList<String> getclassAttWidth = Common.getColumnDataComponentTestData("QAA-TC-551", "Width");
        common.log("Select Class attribute width");
        common.log("Click on view dropdown icon");
        common.scrollToElement(classAttWidth);
        common.jsClick(classAttWidth);
        common.log("Get Class attribute width from Excel: " + getclassAttWidth.get(0));
        common.pause(5);
        common.type(classAttWidth, getclassAttWidth.get(0));
        common.pause(5);
        String getClassAttWidthUpdate = common.findElement(classAttWidth).getAttribute("value");
        creationOfParentWithChild.setWidthValue(getClassAttWidthUpdate);
        common.log("Value under Attribute width Field is " + creationOfParentWithChild.getWidthValue());

        // No of rows
        ArrayList<String> getclassAttNoOfRows = Common.getColumnDataComponentTestData("QAA-TC-551", "NO OF ROWS");
        common.log("Select Class attribute No of rows");
        common.jsClick(classAttNoOfRows);
        common.log("Click on view dropdown icon");
        common.log("Get Class attribute No of rows from Excel: " + getclassAttNoOfRows.get(0));
        common.pause(5);
        common.type(classAttNoOfRows, getclassAttNoOfRows.get(0));
        common.pause(5);
        String getClassAttNoOfRowsUpdate = common.findElement(classAttNoOfRows).getAttribute("value");
        creationOfParentWithChild.setNoOfRowsValue(getClassAttNoOfRowsUpdate);
        common.log("Value under Attribute No of rows Field is " + creationOfParentWithChild.getNoOfRowsValue());

        common.log("Copy - Description verification copy 3");
        ArrayList<String> getLongDesc3 = Common.getColumnDataComponentTestData("QAA-TC-551", "Long Description");
        ArrayList<String> getShortDesc3 = Common.getColumnDataComponentTestData("QAA-TC-551", "Short Description");
        verify_Long_And_Short_Description(getLongDesc3.get(2), getShortDesc3.get(2));

        // Length
        ArrayList<String> getclassAttLength = Common.getColumnDataComponentTestData("QAA-TC-551", "Length");
        common.log("Select Class attribute Length");
        common.jsClick(attNewLength);
        common.log("Click on view dropdown icon");
        common.log("Get Class attribute Length from Excel: " + getclassAttLength.get(0));
        common.pause(10);
        common.waitUntilElementToBeVisible(attributeAddNew);
        common.findElementBy(attributeAddNew, "Click on Add new ").click();
        common.pause(10);
        common.findElementBy(attCode, "Click on Code ").click();
        common.type(attCode, "10");
        common.pause(5);
        common.findElementBy(attValue, "Click on Value ").click();
        common.type(attValue, "10");
        common.findElement(attValue).sendKeys(Keys.ENTER);
        common.pause(5);
        common.findElementBy(Closetab, "Close attribute tab ").click();
        common.pause(5);
        common.type(attNewLength, getclassAttLength.get(0));
        common.pause(20);
        common.findElement(attNewLength).sendKeys(Keys.DOWN);
        common.findElement(attNewLength).sendKeys(Keys.ENTER);
        common.pause(10);
        String attributeLength = common.findElement(attNewLength).getAttribute("value");
        creationOfParentWithChild.setAttributeLength(attributeLength);
        common.pause(15);

        common.log("copy - Description verification copy 4");
        ArrayList<String> getLongDesc4 = Common.getColumnDataComponentTestData("QAA-TC-551", "Long Description");
        ArrayList<String> getShortDesc4 = Common.getColumnDataComponentTestData("QAA-TC-551", "Short Description");
        verify_Long_And_Short_Description(getLongDesc4.get(3), getShortDesc4.get(3));
        common.pause(10);

        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(10);

    }

    public void review_Rejection(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        // change log
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(15);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            common.pause(5);
            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);

            common.pause(15);
            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(viewClassLog);
            common.log("Click to Extarct Attribute data details");
            common.jsClick(viewClassLog);
            common.pause(15);

            // before Length
            common.log("Verifying Length shown correct in forms Before");
            softAssert.assertEquals(common.findElement(lengthBefore).getText(), "",
                    "Before Length in form " + common.findElement(lengthBefore).getText());

            // after Length
            common.log("Verifying Length shown correct in forms After");
            softAssert.assertEquals(common.findElement(lengthAfter).getText(),
                    creationOfParentWithChild.getAttributeLength(),
                    "After Length in form " + common.findElement(lengthAfter).getText());

            // before No of rows
            common.log("Verifying No of rows shown correct in forms Before");
            softAssert.assertEquals(common.findElement(noOfRowsBefore).getText(), "",
                    "Before No of rows in form " + common.findElement(noOfRowsBefore).getText());

            // after No of rows
            common.log("Verifying No of rows shown correct in forms After");
            softAssert.assertEquals(common.findElement(noOfRowsAfter).getText(),
                    creationOfParentWithChild.getNoOfRowsValue(),
                    "After No of rows in form " + common.findElement(noOfRowsAfter).getText());

            // before Width
            common.log("Verifying Width shown correct in forms Before");
            softAssert.assertEquals(common.findElement(widthBefore).getText(), "",
                    "Before Width in form " + common.findElement(widthBefore).getText());

            // after Width
            common.log("Verifying Width shown correct in forms After");
            softAssert.assertEquals(common.findElement(widthAfter).getText(), creationOfParentWithChild.getWidthValue(),
                    "After Width in form " + common.findElement(widthAfter).getText());

            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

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

        // approve
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(40);

        // Length
        common.log("Select Class attribute Length");
        common.findElementBy(attNewLength, "Click on view dropdown icon").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(attributeAddNew);
        common.findElementBy(attributeAddNew, "Click on Add new ").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(deleteAtt);
        common.findElementBy(deleteAtt, "Click on First attribute ").click();
        common.pause(10);
        common.findElementBy(deleteButton, "Click on delete ").click();
        common.pause(10);
        common.findElementBy(deleteYes, "Click on Yes ").click();
        common.pause(20);
        common.log("Click on close tab");
        common.findElementBy(Closetab, "Click on Yes ").click();
        common.log("Tab closed");

        common.pause(20);

        common.log("copy - Description verification copy 5");
        ArrayList<String> getLongDesc5 = Common.getColumnDataComponentTestData("QAA-TC-551", "Long Description");
        ArrayList<String> getShortDesc5 = Common.getColumnDataComponentTestData("QAA-TC-551", "Short Description");
        verify_Long_And_Short_Description(getLongDesc5.get(4), getShortDesc5.get(4));

        common.pause(5);
        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    public void final_Approval(SoftAssert softAssert, boolean step) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        // change log
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.pause(15);

        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            common.pause(15);
            if (!common.isElementDisplayed(statusReady)) {
                common.jsClick(processLogTitle);
                common.pause(15);
            }
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);

            common.log("Change log verification for data entered while approving record from reviewer step");

            if (step) {
                common.pause(15);
                common.log("Click on Classification Data header");
                common.jsClick(classificationDataHeader);

                common.waitUntilElementToBeVisible(viewClassLogView);
                common.log("Click to Extract Attribute data details");
                common.jsClick(viewClassLogView);
                common.pause(15);

                // before Length
                common.log("Verifying Length shown correct in forms Before");
                softAssert.assertEquals(common.findElement(lengthBefore).getText(),
                        creationOfParentWithChild.getAttributeLength(),
                        "Before Length in form " + common.findElement(lengthBefore).getText());

                // after Length
                common.log("Verifying Length shown correct in forms After");
                softAssert.assertEquals(common.findElement(lengthAfter).getText(), "",
                        "After Length in form " + common.findElement(lengthAfter).getText());

                common.log("Close View details page ");
                common.jsClick(crossIconViewEmailLogs);
                common.pause(5);

            }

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

        // approve
        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(10);

        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    public void summary_Verification_Final(SoftAssert softAssert) throws Exception {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();

        common.pause(10);
        common.findElementBy(searchPlaceHolder,
                "Search new created record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.log("Click on apply");
        common.waitUntilElementToBeVisible(applySearch);
        common.jsClick(applySearch);
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(DescriptionRuleFlow);
        common.jsClick(DescriptionRuleFlow);
        common.log("Click on Classification with class type Flow");

        common.pause(50);
        common.waitUntilElementToBeVisible(headerData);

        common.pause(10);

        // Material Type
        common.log("Verifying Material Type shown correct in Summary form "
                + creationOfParentWithChild.getMaterialType());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        // Industry Sector
        common.log("Verifying Industry Sector shown correct in Summary form "
                + creationOfParentWithChild.getIndustrySector());
        softAssert.assertEquals(creationOfParentWithChild.getIndustrySector(), industrySec.getAttribute("value"),
                "Industry Sector in form :  " + creationOfParentWithChild.getIndustrySector());

        // Manufacture part number
        common.log("Verifying Manufacture part number shown correct in Summary form "
                + creationOfParentWithChild.getManufacturerPartNumber());
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerPartNumber(),
                manufacturerPartNum.getAttribute("value"),
                "Manufacture part number in form :  " + creationOfParentWithChild.getManufacturerPartNumber());

        // Material group
        common.log("Verifying Material group shown correct in Summary form "
                + creationOfParentWithChild.getMaterialGroup());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialGroup(), materialGroup.getAttribute("value"),
                "Material group in form :  " + creationOfParentWithChild.getMaterialGroup());

        // Unit of Weight
        common.log("Verifying Unit of Weight shown correct in Summary form "
                + creationOfParentWithChild.getUnitOfWeight());
        softAssert.assertEquals(creationOfParentWithChild.getUnitOfWeight(), unitOfWeightField.getAttribute("value"),
                "Unit of Weight in form :  " + creationOfParentWithChild.getUnitOfWeight());

        // Volume unit
        common.log("Verifying Volume unit shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getVolumeUnit(), volumeUnitField.getAttribute("value"),
                "Volume unit in form :  " + creationOfParentWithChild.getVolumeUnit());

        // Material number reference
        common.log("Verifying Material number reference shown correct in Summary form "
                + creationOfParentWithChild.getMaterialNumberRef());
        softAssert.assertEquals(creationOfParentWithChild.getMaterialNumberRef(), materialNumRef.getAttribute("value"),
                "Material number reference in form :  " + creationOfParentWithChild.getMaterialNumberRef());

        // Long description
        common.log(
                "Verifying Long Description shown correct in Summary form " + creationOfParentWithChild.getLongDesc());
        softAssert.assertEquals(creationOfParentWithChild.getLongDesc(), longDesc.getAttribute("value"),
                "Long Description in form :  " + creationOfParentWithChild.getLongDesc());

        // Price
        common.log("Verifying price shown correct in Summary form " + creationOfParentWithChild.getPrice());
        softAssert.assertEquals(creationOfParentWithChild.getPrice(), priceField.getAttribute("value"),
                "price value in form :  " + creationOfParentWithChild.getPrice());

        // Base unit of measure
        common.log(
                "Verifying Base Unit of measure in Summary form " + creationOfParentWithChild.getBasicUnitOfMeasure());
        softAssert.assertEquals(creationOfParentWithChild.getBasicUnitOfMeasure(),
                baseUnitOfMeasureInputField.getAttribute("value"),
                "Base Unit of Measure in form :  " + creationOfParentWithChild.getBasicUnitOfMeasure());

        // Short description
        common.log("Verifying short description shown correct in Summary form "
                + creationOfParentWithChild.getShortDesc());
        softAssert.assertEquals(creationOfParentWithChild.getShortDesc(), shortDesc.getAttribute("value"),
                "Volum of Unit in form :  " + creationOfParentWithChild.getShortDesc());

        // Class
        common.log("Verifying Class shown correct in Summary form " + creationOfParentWithChild.getclassField());
        softAssert.assertEquals(creationOfParentWithChild.getclassField(), classField.getAttribute("value"),
                "Class in form :  " + creationOfParentWithChild.getclassField());

        // Length
        common.log("Verifying Length shown correct in Summary form " + creationOfParentWithChild.getAttributeLength());
        softAssert.assertEquals(creationOfParentWithChild.getAttributeLength(), attNewLength.getAttribute("value"),
                "Length in form :  " + creationOfParentWithChild.getAttributeLength());

        // Width
        common.log("Verifying Width shown correct in Summary form " + creationOfParentWithChild.getWidthValue());
        softAssert.assertEquals(creationOfParentWithChild.getWidthValue(), classAttWidth.getAttribute("value"),
                "Width in form :  " + creationOfParentWithChild.getWidthValue());

        // No of rows
        common.log(
                "Verifying No of rows shown correct in Summary form " + creationOfParentWithChild.getNoOfRowsValue());
        softAssert.assertEquals(creationOfParentWithChild.getNoOfRowsValue(), classAttNoOfRows.getAttribute("value"),
                "No of rows in form :  " + creationOfParentWithChild.getNoOfRowsValue());

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
        common.log("Click on Close Button");
    }

    public void create_Multilingual(SoftAssert softAssert) throws IOException {

        common.pause(15);
        common.waitUntilElementToBeVisible(jumpTo);
        common.findElementBy(jumpTo, "Click on Jump To List").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(gotoHeaderData);
        common.findElementBy(gotoHeaderData, "Click on Header data Under List").click();

        common.pause(10);
        // Text
        ArrayList<String> getAttText = Common.getColumnDataComponentTestData("QAA-TC-556", "Text");
        common.log("Select Class attribute Text");
        common.findElementBy(attText, "Click on view dropdown icon").click();
        common.log("Get Class attribute Text from Excel: " + getAttText.get(0));
        common.pause(15);
        common.type(attText, getAttText.get(0));
        common.pause(5);
        String getClassAttTextUpdate = common.findElement(attText).getAttribute("value");
        creationOfParentWithChild.setAttributeTextChnglog(creationOfParentWithChild.getAttributeText());
        creationOfParentWithChild.setAttributeText(getClassAttTextUpdate);
        common.log("Value under Attribute Text Field is " + creationOfParentWithChild.getAttributeText());

        // material
        ArrayList<String> getclassAttmaterial = Common.getColumnDataComponentTestData("QAA-TC-556", "material");
        common.log("Select Class attribute material");
        common.findElementBy(attMaterial, "Click on view dropdown icon").click();
        common.log("Get Class attribute material from Excel: " + getclassAttmaterial.get(1));

        common.pause(10);
        common.waitUntilElementToBeVisible(attributeAddNew);
        common.findElementBy(attributeAddNew, "Click on Add new ").click();
        common.pause(10);
        List<WebElement> displayedMaterialOrNot = driver.findElements(By.xpath("//p[normalize-space()='Plastic']"));
        common.log("displayedMaterialOrNot " + displayedMaterialOrNot);
        if (displayedMaterialOrNot.size() > 0) {
            common.waitUntilElementToBeVisible(deleteAtt);
            common.findElementBy(deleteAtt, "Click on First attribute ").click();
            common.pause(10);
            common.findElementBy(deleteButton, "Click on delete ").click();
            common.pause(10);
            common.findElementBy(deleteYes, "Click on Yes ").click();
            common.pause(20);
        }
        common.findElementBy(attCode, "Click on Code ").click();
        common.type(attCode, "Pl");
        common.pause(5);
        common.findElementBy(attValue, "Click on Value ").click();
        common.type(attValue, "Plastic");
        common.findElementBy(attAbr, "Click on Abbreviated Value ").click();
        common.type(attAbr, "Plas");
        common.findElement(attValue).sendKeys(Keys.ENTER);

        common.pause(15);
        driver.findElement(By.xpath("((//mat-icon[@role='img'][normalize-space()='angle-right'])[1])")).click();
        common.pause(15);

        Actions act = new Actions(driver);

        // German
        act.doubleClick(germanClick).perform();
        common.pause(20);
        common.log("German Value");
        common.findElement(languageText).sendKeys("Plastik");
        common.pause(10);

        // spanish
        act.doubleClick(spanishClick).perform();
        common.pause(20);
        common.log("Spanish Value");
        common.findElement(languageText).sendKeys("Plastica");
        common.pause(10);

        // swedish
        act.doubleClick(swedishClick).perform();
        common.pause(20);
        common.log("Swedish Value");
        common.findElement(languageText).sendKeys("plast");
        common.pause(10);

        // polish
        act.doubleClick(polishClick).perform();
        common.pause(20);
        common.log("Polish Value");
        common.findElement(languageText).sendKeys("Plastikowy");
        common.pause(10);

        common.pause(20);
        common.findElementBy(Closetab, "Close attribute tab ").click();

        common.pause(10);
        common.type(attMaterial, getclassAttmaterial.get(1));
        common.pause(20);
        common.findElement(attMaterial).sendKeys(Keys.DOWN);
        common.findElement(attMaterial).sendKeys(Keys.ENTER);
        common.pause(10);
        String attributeMaterial = common.findElement(attMaterial).getAttribute("value");
        creationOfParentWithChild.setAttributeMaterial(attributeMaterial);
        common.pause(15);

        // size
        ArrayList<String> getclassAttSize = Common.getColumnDataComponentTestData("QAA-TC-556", "size");
        common.log("Select Class attribute size");
        common.findElementBy(attSize, "Click on view dropdown icon").click();
        common.log("Get Class attribute size from Excel: " + getclassAttSize.get(0));
        common.pause(20);

        common.waitUntilElementToBeVisible(attributeAddNew);
        common.findElementBy(attributeAddNew, "Click on Add new ").click();
        common.pause(10);
        List<WebElement> displayedSizeOrNot = driver.findElements(By.xpath("//p[normalize-space()='Thirty']"));
        if (displayedSizeOrNot.size() > 0) {
            common.waitUntilElementToBeVisible(deleteAtt);
            common.findElementBy(deleteAtt, "Click on First attribute ").click();
            common.pause(10);
            common.findElementBy(deleteButton, "Click on delete ").click();
            common.pause(10);
            common.findElementBy(deleteYes, "Click on Yes ").click();
            common.pause(20);
        }
        common.findElementBy(attCode, "Click on Code ").click();
        common.type(attCode, "30");
        common.pause(5);
        common.findElementBy(attValue, "Click on Value ").click();
        common.type(attValue, "Thirty");
        common.findElementBy(attAbr, "Click on Abbreviated Value ").click();
        common.type(attAbr, "30");
        common.pause(5);
        common.findElement(attAbr).sendKeys(Keys.ENTER);
        common.pause(20);
        common.findElementBy(settingIconMultiLingual, "Click on Setting icon ").click();
        common.pause(5);
        common.findElementBy(toggleApplyToAllLang, "Click on toggle ").click();

        common.pause(10);
        common.jsClick(Closetab);
        common.log("tab close");

        common.pause(10);
        common.type(attSize, getclassAttSize.get(0));
        common.pause(20);
        common.findElement(attSize).sendKeys(Keys.DOWN);
        common.findElement(attSize).sendKeys(Keys.ENTER);
        common.pause(10);
        String attributeSize = common.findElement(attSize).getAttribute("value");
        creationOfParentWithChild.setAttributeSize(attributeSize);
        common.pause(15);

        // Long and short description
        common.pause(20);
        common.log("Description verification 3");
        ArrayList<String> getLongDesc3 = Common.getColumnDataComponentTestData("QAA-TC-556", "Long Description");
        ArrayList<String> getShortDesc3 = Common.getColumnDataComponentTestData("QAA-TC-556", "Short Description");
        verify_Long_And_Short_Description(getLongDesc3.get(2), getShortDesc3.get(2));
        common.pause(10);

        // multilingual
        common.jsClick(thumbToggel);
        common.pause(20);

        common.log("Multilingual data verification ");
        descverification_Multilingual("Description multilingual 1");
        common.pause(20);

    }

    public void descverification_Multilingual(String tabValue) throws IOException {
        String locatorValue = "";
        ArrayList<String> getShortLongDescGerman = Common.getColumnDataComponentTestData("QAA-TC-556", tabValue);

        for (int i = 1; i < 6; i++) {
            locatorValue = "(//div[@class='f-col mdo-field mdo-disabled'])[" + i + "]//input";
            common.log("locatorValue- " + locatorValue);
            String value = driver.findElement(By.xpath(locatorValue)).getAttribute("value");
            common.log("Actual- " + value);
//            assertEquals(value, getShortLongDescGerman.get(i));
            common.log("Actual- " + value);
            common.log("Expected- " + getShortLongDescGerman.get(i));

        }
        for (int i = 6; i < 11; i++) {
            locatorValue = "(//div[@class='f-col mdo-field mdo-disabled'])[" + i + "]//input | (//div[@class='f-col mdo-field mdo-disabled'])[" + i + "]//textarea";
            common.log("locatorValue- " + locatorValue);
            String value = driver.findElement(By.xpath(locatorValue)).getAttribute("value");
            common.log("Actual- " + value);
            assertEquals(value, getShortLongDescGerman.get(i));
            common.log("Actual- " + value);
            common.log("Expected- " + getShortLongDescGerman.get(i));
        }
    }

    public void reviewer_Multilingual(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(40);

        common.waitUntilElementToBeVisible(materialTypeOneColumn);

        // delete attribute value
        // material
        common.pause(20);
        common.log("Select Class attribute material");
        common.findElementBy(attMaterial, "Click on view dropdown icon").click();
        common.pause(10);
        common.log("material value " + creationOfParentWithChild.getAttributeMaterial());
        creationOfParentWithChild.setAttributeMaterialChnglog(creationOfParentWithChild.getAttributeMaterial());
        common.waitUntilElementToBeVisible(attributeAddNew);
        common.findElementBy(attributeAddNew, "Click on Add new ").click();
        common.pause(10);
        List<WebElement> displayedOrNot = driver.findElements(By.xpath("//p[normalize-space()='Plastic']"));
        if (displayedOrNot.size() > 0) {
            common.waitUntilElementToBeVisible(deleteAtt);
            common.findElementBy(deleteAtt, "Click on First attribute ").click();
            common.pause(10);
            common.findElementBy(deleteButton, "Click on delete ").click();
            common.pause(10);
            common.findElementBy(deleteYes, "Click on Yes ").click();
            common.pause(20);
            common.log("Click on close tab");
            common.findElementBy(Closetab, "Click on Yes ").click();
            common.log("Tab closed");
            ArrayList<String> getclassAttmaterial = Common.getColumnDataComponentTestData("QAA-TC-556", "material");
            common.log("Select Class attribute material");
            common.findElementBy(attMaterial, "Click on view dropdown icon").click();
            common.log("Get Class attribute material from Excel: " + getclassAttmaterial.get(2));
            common.pause(5);
            common.type(attMaterial, getclassAttmaterial.get(2));
            common.pause(20);
            common.findElement(attMaterial).sendKeys(Keys.DOWN);
            common.findElement(attMaterial).sendKeys(Keys.ENTER);
            common.pause(10);
            String attributeMaterial = common.findElement(attMaterial).getAttribute("value");

            creationOfParentWithChild.setAttributeMaterial(attributeMaterial);
            common.pause(15);
        } else {

            common.log("Click on close tab");
            common.findElementBy(Closetab, "Click on Yes ").click();
            common.log("Tab closed");
            ArrayList<String> getclassAttmaterial = Common.getColumnDataComponentTestData("QAA-TC-556", "material");
            common.log("Select Class attribute material");
            common.findElementBy(attMaterial, "Click on view dropdown icon").click();
            common.log("Get Class attribute material from Excel: " + getclassAttmaterial.get(2));
            common.pause(5);
            common.type(attMaterial, getclassAttmaterial.get(2));
            common.pause(20);
            common.findElement(attMaterial).sendKeys(Keys.DOWN);
            common.findElement(attMaterial).sendKeys(Keys.ENTER);
            common.pause(10);
            String attributeMaterial = common.findElement(attMaterial).getAttribute("value");
            creationOfParentWithChild.setAttributeMaterialChnglog(creationOfParentWithChild.getAttributeMaterial());
            creationOfParentWithChild.setAttributeMaterial(attributeMaterial);
            common.pause(15);

        }

        // size
        ArrayList<String> getclassAttSize = Common.getColumnDataComponentTestData("QAA-TC-556", "size");
        common.log("Select Class attribute size");
        common.findElementBy(attSize, "Click on view dropdown icon").click();
        common.log("size value " + creationOfParentWithChild.getAttributeSize());
        creationOfParentWithChild.setAttributeSizeChnglog(creationOfParentWithChild.getAttributeSize());
        common.log("Get Class attribute size from Excel: " + getclassAttSize.get(1));
        common.pause(10);
        common.waitUntilElementToBeVisible(attributeAddNew);
        common.findElementBy(attributeAddNew, "Click on Add new ").click();
        common.pause(10);
        List<WebElement> displayedOrNotSize = driver.findElements(By.xpath("//p[normalize-space()='Thirty']"));
        if (displayedOrNotSize.size() > 0) {
            common.waitUntilElementToBeVisible(deleteAtt);
            common.findElementBy(deleteAtt, "Click on First attribute ").click();
            common.pause(10);
            common.findElementBy(deleteButton, "Click on delete ").click();
            common.pause(10);
            common.findElementBy(deleteYes, "Click on Yes ").click();
            common.pause(20);
            common.log("Click on close tab");
            common.findElementBy(Closetab, "Click on Yes ").click();
            common.log("Tab closed");
            common.pause(10);
            common.type(attSize, getclassAttSize.get(1));
            common.pause(20);
            common.findElement(attSize).sendKeys(Keys.DOWN);
            common.findElement(attSize).sendKeys(Keys.ENTER);
            common.pause(10);
            String attributeSize = common.findElement(attSize).getAttribute("value");
            creationOfParentWithChild.setAttributeSizeChnglog(creationOfParentWithChild.getAttributeSize());
            creationOfParentWithChild.setAttributeSize(attributeSize);
            common.pause(15);
        } else {

            common.log("Click on close tab");
            common.findElementBy(Closetab, "Click on Yes ").click();
            common.log("Tab closed");
            common.pause(10);
            common.type(attSize, getclassAttSize.get(1));
            common.pause(20);
            common.findElement(attSize).sendKeys(Keys.DOWN);
            common.findElement(attSize).sendKeys(Keys.ENTER);
            common.pause(10);
            String attributeSize = common.findElement(attSize).getAttribute("value");
            creationOfParentWithChild.setAttributeSizeChnglog(creationOfParentWithChild.getAttributeSize());
            creationOfParentWithChild.setAttributeSize(attributeSize);
            common.pause(15);
        }

        // multilingual
        common.log("RevthumbToggel ");
        common.jsClick(RevthumbToggel);
        common.pause(40);

        common.log("Multilingual data verification ");
        descverification_Multilingual("Description multilingual 2");
        common.pause(20);

        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    public void approver_Multilingual(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        changelog_Multi(softAssert, false);

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.findElementBy(approveBtn, "Approve option available").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(jumpTo);
        common.findElementBy(jumpTo, "Click on Jump To List").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(gotoHeaderData);
        common.findElementBy(gotoHeaderData, "Click on Header data Under List").click();
        common.pause(20);

        // update Text
        ArrayList<String> getAttType = Common.getColumnDataComponentTestData("QAA-TC-556", "Text");
        common.log("Select Class attribute Text");
        common.waitUntilElementToBeVisible(attText);
        common.findElementBy(attText, "Click on view dropdown icon").click();
        common.log("Get Class attribute Text from Excel: " + getAttType.get(1));
        common.findElement(attText).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(attText).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(attText, getAttType.get(1));
        common.pause(5);
        String getClassAttTextUpdate = common.findElement(attText).getAttribute("value");
        creationOfParentWithChild.setAttributeTextChnglog(creationOfParentWithChild.getAttributeText());
        creationOfParentWithChild.setAttributeText(getClassAttTextUpdate);
        common.log("Value under Attribute Text Field is " + creationOfParentWithChild.getAttributeText());

        // Color
        ArrayList<String> getAttColor = Common.getColumnDataComponentTestData("QAA-TC-556", "Color");
        common.log("Select Class attribute Color");
        common.log("Click on view dropdown icon");
        common.jsClick(attColor);
        common.log("Get Class attribute Color from Excel: " + getAttColor.get(1));
        common.findElement(attColor).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(attColor).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(attColor).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(attColor, getAttColor.get(1));
        common.pause(20);
        common.findElement(attColor).sendKeys(Keys.DOWN);
        common.findElement(attColor).sendKeys(Keys.ENTER);
        common.pause(15);
        String getClassAttColorUpdate = common.findElement(attColor).getAttribute("value");
        creationOfParentWithChild.setAttributeColorChnglog(creationOfParentWithChild.getAttributeColor());
        creationOfParentWithChild.setAttributeColor(getClassAttColorUpdate);
        common.log("Value under Attribute color Field is " + creationOfParentWithChild.getAttributeColor());

        // Length
        ArrayList<String> getAttLength = Common.getColumnDataComponentTestData("QAA-TC-556", "Length");
        common.log("Select Class attribute Length");
        common.log("Click on view dropdown icon");
        common.jsClick(attLength);
        common.log("Get Class attribute Length from Excel: " + getAttLength.get(1));
        common.findElement(attLength).sendKeys(Keys.META, "a");
        common.pause(2);
        common.findElement(attLength).sendKeys(Keys.CONTROL, "a");
        common.pause(2);
        common.findElement(attLength).sendKeys(Keys.DELETE);
        common.pause(5);
        common.type(attLength, getAttLength.get(1));
        common.pause(5);
        String getClassAttLengthUpdate = common.findElement(attLength).getAttribute("value");
        creationOfParentWithChild.setAttributeLengthChnglog(creationOfParentWithChild.getAttributeLength());
        creationOfParentWithChild.setAttributeLength(getClassAttLengthUpdate);
        common.log("Value under Attribute Length Field is " + creationOfParentWithChild.getAttributeLength());

        // Long and short description
        common.pause(20);
        common.log("Description verification 4");
        ArrayList<String> getLongDesc4 = Common.getColumnDataComponentTestData("QAA-TC-556", "Long Description");
        ArrayList<String> getShortDesc4 = Common.getColumnDataComponentTestData("QAA-TC-556", "Short Description");
        verify_Long_And_Short_Description(getLongDesc4.get(3), getShortDesc4.get(3));
        common.pause(10);

        // Approve
        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.pause(40);
    }

    public void changelog_Multi(SoftAssert softAssert, boolean finalStep) {

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            common.pause(5);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status.toLowerCase(), "completed");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);
            // common.pause(15);
            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            common.pause(25);

            common.log("Click on Classification Data header");
            common.jsClick(classificationDataHeader);

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.log("Click to Extract Attribute data details");
            common.jsClick(extractClassificationdataButton);
            common.pause(15);

            common.log("Change log verification for data entered while approving record from reviewer step step");

            if (finalStep) {

                // before text
                common.log("Verifying text shown correct in forms Before approver "
                        + creationOfParentWithChild.getAttributeTextChnglog() + " field "
                        + common.findElement(textBefore).getText());
                softAssert.assertEquals(common.findElement(textBefore).getText().toLowerCase(),
                        creationOfParentWithChild.getAttributeTextChnglog().split("--")[0].trim().toLowerCase(),
                        "Before text in form " + common.findElement(textBefore).getText());

                // after text
                common.log("Verifying text shown correct in forms After approver "
                        + creationOfParentWithChild.getAttributeText() + " field "
                        + common.findElement(textAfter).getText());
                softAssert.assertEquals(common.findElement(textAfter).getText().toLowerCase(),
                        creationOfParentWithChild.getAttributeText().split("--")[0].trim().toLowerCase(),
                        "After text in form " + common.findElement(textAfter).getText());

                // before color
                common.log("Verifying color shown correct in forms Before approver ");
                softAssert.assertEquals(common.findElement(colorBefore).getText(),
                        creationOfParentWithChild.getAttributeColorChnglog().split("--")[0].trim(),
                        "Before color in form " + common.findElement(colorBefore).getText());

                // after color
                common.log("Verifying color shown correct in forms After approver ");
                softAssert.assertEquals(common.findElement(colorAfter).getText(),
                        creationOfParentWithChild.getAttributeColor().split("--")[0].trim(),
                        "After color in form " + common.findElement(colorAfter).getText());

                // before length
                common.log("Verifying length shown correct in forms Before approver ");
                softAssert.assertEquals(common.findElement(lengthBefore).getText(),
                        creationOfParentWithChild.getAttributeLengthChnglog().split("--")[0].trim(),
                        "Before length in form " + common.findElement(lengthBefore).getText());

                // after length
                common.log("Verifying length shown correct in forms After ");
                softAssert.assertEquals(common.findElement(lengthAfter).getText(),
                        creationOfParentWithChild.getAttributeLength().split("--")[0].trim(),
                        "After length in form " + common.findElement(lengthAfter).getText());
            } else {
                // before material
                common.log("Verifying material shown correct in forms Before reviewer ");
                softAssert.assertEquals(common.findElement(materialBefore).getText(), "Pl",
                        "Before material in form " + common.findElement(materialBefore).getText());

                // after material
                common.log("Verifying material shown correct in forms After reviewer ");
                softAssert.assertEquals(common.findElement(materialAfter).getText(),
                        creationOfParentWithChild.getAttributeMaterial().split("--")[0].trim(),
                        "After material in form " + common.findElement(materialAfter).getText());

                // before size
                common.log("Verifying size shown correct in forms Before reviewer ");
                softAssert.assertEquals(common.findElement(sizeBefore).getText(), "30",
                        "Before size in form " + common.findElement(sizeBefore).getText());

                // after size
                common.log("Verifying size shown correct in forms After reviewer ");
                softAssert.assertEquals(common.findElement(sizeAfter).getText(),
                        creationOfParentWithChild.getAttributeSize().split("--")[0].trim(),
                        "After size in form " + common.findElement(sizeAfter).getText());
            }

            common.pause(10);
            common.log("Close View details page ");
            common.jsClick(crossIconViewEmailLogs);
            common.pause(5);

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

    public void processLog_Final(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if (!formsAndRules.isDisplayed()) {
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
        common.pause(20);

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);
        common.pause(30);

        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");
        assertEquals(strStatus, "System", "status of record should be system");

        changelog_Multi(softAssert, true);
    }


    /*
     * Author: yogesh
     * for QAA-TC-558	Verify description generator manually
     */
    public void verify_Data_before_approve_And_after_approve1_QAA_TC_558(SoftAssert softAssert) throws Exception {

        /*
         * common.waitUntilElementToBeVisible(actionIconForFirstValue);
         * common.findElementBy(actionIconForFirstValue,
         * "Click on first value action icon").click(); common.pause(10);
         */

        /*
         * common.waitUntilElementToBeVisible(summaryButton);
         * common.jsClick(summaryButton); common.log("Click on summary Icon");
         */

        common.waitUntilElementToBeVisible(headerData);

        common.pause(10);

        common.log("Verifying Material Type shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getMaterialType(), materialType.getAttribute("value"),
                "Material Type in form :  " + creationOfParentWithChild.getMaterialType());

        common.log("Verifying Long Description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getLongDesc(), longDesc.getAttribute("value"),
                "Long Description in form :  " + creationOfParentWithChild.getLongDesc());

        common.log("Verifying price shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getPrice(), priceField.getAttribute("value"),
                "price value in form :  " + creationOfParentWithChild.getPrice());

        common.log("Verifying Base Unit of measure in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getBasicUnitOfMeasure(),
                baseUnitOfMeasureInputField.getAttribute("value"),
                "Base Unit of Measure in form :  " + creationOfParentWithChild.getBasicUnitOfMeasure());

        common.log("Verifying short description shown correct in Summary form");
        softAssert.assertEquals(creationOfParentWithChild.getShortDescWithoutErsa(),
                shortDescWithoutErsa.getAttribute("value"),
                "Volume of Unit in form :  " + creationOfParentWithChild.getVolumeUnit());


    }

    /*
     *
     * view process logs of a record created manually QAA-TC-558
     */
    public String view_ProcessLog_For_Record_Created_Manually(SoftAssert softAssert) throws Exception {
        common.pause(30);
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
        common.jsClick(actionIconForFirstValue);

        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(15);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            common.pause(5);
            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");

            common.log("Click on view change");
            common.jsClick(completedViewProcessLogViewChanges);

            Boolean header = common.isElementDisplayed(headerData);
            common.log("Title is Header data :  >>" + header);

            // Material Type
            common.log("Verifying Material Type value shown Empty in forms Before");

            // Material Type after
            common.log("Verifying Material Type value shown correct in forms After");
            common.pause(40);
            softAssert.assertEquals(common.findElementBy(materialTypeAfter, "get the text value of material type").getText(),
                    creationOfParentWithChild.getPrice().split("--")[0].trim(),
                    "After Material Type value in form " + common.findElement(materialTypeAfter).getText());

            if (common.isElementDisplayed(volumeUnitAfter)) {
                // Volume Unit
                common.log("Verifying Volume Unit value shown Empty in forms Before");

                // Volume Unit after
                common.log("Verifying Volume Unit value shown correct in forms After");
                common.pause(10);
                softAssert.assertEquals(common.findElement(volumeUnitAfter).getText(),
                        creationOfParentWithChild.getPrice().split("--")[0].trim(),
                        "After Volume Unit value in form " + common.findElement(volumeUnitAfter).getText());

                // Unit Of Weight
                common.log("Verifying Volume Unit value shown Empty in forms Before");
            }
            // Unit of Weight after
            common.log("Verifying Unit of Weight value shown correct in forms After");
            common.pause(10);
            softAssert.assertEquals(common.findElement(UnitOfWeightAfter).getText(),
                    creationOfParentWithChild.getPrice().split("--")[0].trim(),
                    "After Unit of Weight value in form " + common.findElement(UnitOfWeightAfter).getText());

            // Price
            common.log("Verifying Price value shown Empty in forms Before");

            // Price after
            common.log("Verifying Price value shown correct in forms After");
            common.pause(10);
            softAssert.assertEquals(common.findElement(priceAfter).getText(),
                    creationOfParentWithChild.getPrice().split("--")[0].trim(),
                    "After Price value in form " + common.findElement(priceAfter).getText());

            common.pause(15);
			/*common.log("Click on Classification Data header");
			common.jsClick(classificationDataHeader);

			common.waitUntilElementToBeVisible(extractClassificationdataButton);
			common.log("Click to Extract Attribute data details");
			common.jsClick(extractClassificationdataButton);
			common.pause(15);*/

            /// before Brand
            /*
             * common.log("Verifying Brand shown correct in forms Before");
             * softAssert.assertEquals(common.findElement(brandbefore).getText()
             * , "", "Before Brand in form " +
             * common.findElement(brandbefore).getText());
             */
            // after Brand
            /*
             * common.log("Verifying Brand shown correct in forms After");
             * softAssert.assertEquals(common.findElement(brandafter).getText(),
             * creationOfParentWithChild.getBrandafter(), "After text in form "
             * + common.findElement(brandafter).getText());
             */
            /*
             * /// before Model
             * common.log("Verifying Model shown correct in forms Before");
             * softAssert.assertEquals(common.findElement(modelbefore).getText()
             * , "", "Before Model in form " +
             * common.findElement(modelbefore).getText());
             */
            // after Model
            /*
             * common.log("Verifying Model shown correct in forms After");
             * softAssert.assertEquals(common.findElement(modelafter).getText(),
             * creationOfParentWithChild.getModelafter(), "After color in form "
             * + common.findElement(modelafter).getText());
             */
//			common.log("Close View details page ");
//			common.findElement(crossIconViewEmailLogs).click();
            /*
             * common.findElementBy(crossIconViewChangePage,
             * "close view details page").click();
             */
            common.pause(5);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);

            /*
             * common.log("Click on view email logs");
             *
             * common.findElement(viewEmailLogs).click();
             * common.waitUntilElementToBeVisible(viewDetailsHeader);
             *
             * List<WebElement> eleColumns =
             * driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
             * common.log("Columns in email logs page : >>"); for (WebElement e
             * : eleColumns) { common.log("Value is: " + e.getText()); //
             * common.log(e.getText()); } // common.pause(5);
             * common.log("Close View email logs page ");
             * common.jsClick(crossIconViewEmailLogs);
             */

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

        /*
         * common.log("Close View change page ");
         * common.jsClick(closeIcoForViewChange);
         *
         * common.waitUntilElementToBeVisible(lblText);
         * common.findElementBy(lblText,
         * "click on open process log details").click(); common.pause(10);
         *
         * common.waitUntilElementToBeVisible(crossP);
         * common.findElementBy(crossP,"click on cross icon of view process log"
         * ).click( ); common.pause(10);
         */

        return getUserRecord;
    }

}