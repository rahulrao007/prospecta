package Page;

import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class WorkFlowEight extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;
    static long newInitatorSubmitPage = System.currentTimeMillis();
    static String getValueOfTextSizeAndDimensionChanged;
    static String getValueOfManufacturerChanged;
    static String sideHeaderText;

    public WorkFlowEight(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    /**
     * To Verify that function location is being created
     *
     * @throws IOException
     * @throws InterruptedException
     * @author Vishal
     */
    public void verify_Functional_Location_is_Created() throws IOException, InterruptedException {
        XSSFSheet sheet = common.getDataFromExcelSheet("WF8_FunctionalLocation");
        common.pause(40);
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        long dataPage = System.currentTimeMillis();
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(40);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        long dataPageLoad = System.currentTimeMillis();
        long totalTimeDataPageLoad = dataPageLoad - dataPage;

        System.out.println("Total Time for data tab load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeDataPageLoad) + " .");

        common.waitUntilElementToBeVisible(searchData);

        common.log("Search Functional Location");
        common.type(searchData, "Functional Location");
        common.waitUntilElementToBeVisible(buttonCreateFunctionLocation);
        common.jsClick(buttonCreateFunctionLocation);
        common.log("Click on Create Function Location");

        long newRecordPage = System.currentTimeMillis();
        common.waitUntilElementToBeVisible(buttonNewRecord);
        common.jsClick(buttonNewRecord);
        common.log("Click on New Record Button");
        long newRecordPageLoad = System.currentTimeMillis();
        long totalTimeNewRecordPageLoad = newRecordPageLoad - newRecordPage;

        System.out.println("Total Time for New Record to load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeNewRecordPageLoad) + " .");

        common.pause(40);
        common.waitUntilElementToBeVisible(buttonCreateFunctionalLocation);
        common.findElementBy(buttonCreateFunctionalLocation, "Click on Create Functional Location WF8").click();
        long newFLPage = System.currentTimeMillis();

        common.pause(50);
        common.waitUntilElementToBeVisible(textFunctionalLocationLabel);
        ArrayList<String> getFunctionalLocation = Common.getColumnData("WF8_FunctionalLocation",
                "Functional Location Label");
        long newFLPageLoad = System.currentTimeMillis();
        long totalTimeFLPageLoad = newFLPageLoad - newFLPage;
        System.out.println("Total Time for redirect to load Functional Location Label in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFLPageLoad) + " .");
        creationOfParentWithChild.setFunctionalLocation(getFunctionalLocation.get(0));
        common.findElement(textFunctionalLocationLabel).sendKeys(creationOfParentWithChild.getFunctionalLocation());
        common.log("Get Functional Location Label: " + getFunctionalLocation.get(0));
        String getValueOfFunctionalLocation = common.findElement(textFunctionalLocationLabel).getAttribute("value");
        common.log("Value under Functional Location Label " + getValueOfFunctionalLocation);

        common.waitUntilElementToBeVisible(defaultDateParentField);
        String defaultDate = defaultDateParentField.getAttribute("value");
        common.log("<b>Default Date Parent Field: " + defaultDate + "</b>");
        Assert.assertNotNull(defaultDate);

        common.waitUntilElementToBeVisible(textEditMask);
        ArrayList<String> getEditMask = Common.getColumnData("WF8_FunctionalLocation", "Edit Mask");
        creationOfParentWithChild.setEditMask(getEditMask.get(0));
        common.findElement(textEditMask).sendKeys(creationOfParentWithChild.getEditMask());
        common.pause(15);
        common.findElement(textEditMask).sendKeys(Keys.DOWN);
        common.findElement(textEditMask).sendKeys(Keys.ENTER);
        String getValueOfEditMask = common.findElement(textEditMask).getAttribute("value");
        common.log("Value under Edit Mask " + getValueOfEditMask);

        common.waitUntilElementToBeVisible(textLabellingSystem);
        ArrayList<String> gettextLabellingSystem = Common.getColumnData("WF8_FunctionalLocation", "Labelling System");
        common.findElement(textLabellingSystem).sendKeys(gettextLabellingSystem.get(0));
        common.findElementBy(textLabellingSystem, "Selected text Labelling field").click();
        common.pause(15);
        common.findElement(textLabellingSystem).sendKeys(Keys.DOWN);
        common.findElement(textLabellingSystem).sendKeys(Keys.ENTER);
        String getValueOfLabellingSystem = common.findElement(textLabellingSystem).getAttribute("value");
        creationOfParentWithChild.setLabellingSystem(getValueOfLabellingSystem);
        common.log("Value under Labelling System " + getValueOfLabellingSystem);

        common.waitUntilElementToBeVisible(textStructureIndicator);
        ArrayList<String> getTextStructureIndicator = Common.getColumnData("WF8_FunctionalLocation",
                "Structure Indicator");
        common.findElement(textStructureIndicator).sendKeys(getTextStructureIndicator.get(0));
        common.pause(15);
        common.findElement(textStructureIndicator).sendKeys(Keys.DOWN);
        common.findElement(textStructureIndicator).sendKeys(Keys.ENTER);
        String getValueOfStructureIndicator = common.findElement(textStructureIndicator).getAttribute("value");
        creationOfParentWithChild.setStructureIndicator(getValueOfStructureIndicator);
        common.log("Value under Structure Indicator " + creationOfParentWithChild.getStructureIndicator());

        common.findElement(textCategory).click();
        common.waitUntilElementToBeVisible(textCategory);
        ArrayList<String> getTextCategory = Common.getColumnData("WF8_FunctionalLocation", "Category");
        common.findElement(textCategory).sendKeys(getTextCategory.get(0));
        common.findElementBy(textCategory, "Selected Category").click();
        common.pause(15);
        common.findElement(textCategory).sendKeys(Keys.DOWN);
        common.findElement(textCategory).sendKeys(Keys.ENTER);
        String getValueOfTextCategory = common.findElement(textCategory).getAttribute("value");
        creationOfParentWithChild.setCategory(getValueOfTextCategory);
        common.log("Value under Category " + getValueOfTextCategory);

        common.waitUntilElementToBeVisible(textDiscription);
        ArrayList<String> getTextDiscription = Common.getColumnData("WF8_FunctionalLocation", "Description");
        common.fieldClear(textDiscription, sheet.getRow(1).getCell(4).getStringCellValue());
        common.pause(15);
        common.findElement(textDiscription).sendKeys(getTextDiscription.get(0));
        common.findElement(textDiscription).sendKeys("This is Test Data" + common.generateRandomNumber(2));
        String getValueOfTextDiscription = common.findElement(textDiscription).getAttribute("value");
        creationOfParentWithChild.setDiscription(getValueOfTextDiscription);
        common.log("Value under Description " + getValueOfTextDiscription);

        common.findElement(textUserStatus).click();
        common.waitUntilElementToBeVisible(textUserStatus);
        ArrayList<String> getTextUserStatus = Common.getColumnData("WF8_FunctionalLocation", "User status");
        common.findElement(textUserStatus).sendKeys(getTextUserStatus.get(0));
        common.findElementBy(textUserStatus, "Selected User Status").click();
        common.pause(15);
        common.findElement(textUserStatus).sendKeys(Keys.DOWN);
        common.findElement(textUserStatus).sendKeys(Keys.ENTER);
        String getValueOfTextUserStatus = common.findElement(textUserStatus).getAttribute("value");
        creationOfParentWithChild.setUserStatus(getValueOfTextUserStatus);
        common.log("Value under User Status " + getValueOfTextUserStatus);

        common.waitUntilElementToBeVisible(enterAutomationNumber);
        common.findElement(enterAutomationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(enterAutomationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(textSizeAndDimension);
        ArrayList<String> getTextSizeAndDimension = Common.getColumnData("WF8_FunctionalLocation", "Size / Dimensions");
        creationOfParentWithChild.setSizeAndDimension(getTextSizeAndDimension.get(0));
        common.findElement(textSizeAndDimension).sendKeys(creationOfParentWithChild.getSizeAndDimension());
        String getValueOfTextSizeAndDimension = common.findElement(textSizeAndDimension).getAttribute("value");
        common.log("Value under Size/Dimension " + getValueOfTextSizeAndDimension);

        common.waitUntilElementToBeVisible(selectDate);
        common.findElementBy(selectDate, "Selected Date Picker").click();
        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.waitUntilElementToBeVisible(selectDate);
        common.findElement(selectDate).sendKeys(timeStamp);
        common.log("Date selected is: " + timeStamp);
        common.jsClick(textManufacturerButton);

        common.pause(15);
        common.waitUntilElementToBeVisible(textManufacturer);
        ArrayList<String> getTextManufacturer = Common.getColumnData("WF8_FunctionalLocation", "Manufacturer");
        creationOfParentWithChild.setManufacturer(getTextManufacturer.get(0));
        common.findElement(textManufacturer).sendKeys(creationOfParentWithChild.getManufacturer());
        String getValueOfManufacturer = common.findElement(textManufacturer).getAttribute("value");
        common.log("Value of Manufacturer: " + getValueOfManufacturer);

        common.waitUntilElementToBeVisible(dropValueManufacturerCountry);
        common.jsClick(dropValueManufacturerCountry);
        common.waitUntilElementToBeVisible(textManufacturerCountry);
        ArrayList<String> getTextManufacturerCountry = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacture Country");
        common.findElement(textManufacturerCountry)
                .sendKeys(getTextManufacturerCountry.get(0).replace("(Australia)", "").trim());
        common.pause(15);
        common.findElement(textManufacturerCountry).sendKeys(Keys.DOWN);
        common.findElement(textManufacturerCountry).sendKeys(Keys.ENTER);
        String getValueOfTextManufacturerCountry = common.findElement(textManufacturerCountry).getAttribute("value");
        creationOfParentWithChild.setManufacturerCountry(getValueOfTextManufacturerCountry);
        common.log("Value of Manufacturer Country: " + getValueOfTextManufacturerCountry);

        common.waitUntilElementToBeVisible(textModelNumber);
        ArrayList<String> getTextModelNumber = Common.getColumnData("WF8_FunctionalLocation", "Model Number");
        common.findElement(textModelNumber)
                .sendKeys(getTextModelNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfModelNumber = common.findElement(textModelNumber).getAttribute("value");
        creationOfParentWithChild.setModelNumber(getValueOfModelNumber);
        common.log("Value of Model Number: " + getValueOfModelNumber);

        common.waitUntilElementToBeVisible(textContructionYear);
        ArrayList<String> getTextContructionYear = Common.getColumnData("WF8_FunctionalLocation", "Construction Year");
        creationOfParentWithChild.setContructionYear(getTextContructionYear.get(0));
        common.findElement(textContructionYear).sendKeys(creationOfParentWithChild.getContructionYear());
        String getValueOfContructionYear = common.findElement(textContructionYear).getAttribute("value");
        common.log("Value of Contruction Year: " + getValueOfContructionYear);

        common.waitUntilElementToBeVisible(textManufacturingSerialNumber);
        ArrayList<String> getTextManufacturingSerialNumber = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacturer Serial Number");
        common.findElement(textManufacturingSerialNumber)
                .sendKeys(getTextManufacturingSerialNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfManufacturingSerialNumber = common.findElement(textManufacturingSerialNumber)
                .getAttribute("value");
        creationOfParentWithChild.setManufacturerSerialNumber(getValueOfManufacturingSerialNumber);
        common.log("Value of Manufacturer serial Number: " + getValueOfManufacturingSerialNumber);

        common.waitUntilElementToBeVisible(textManufacturingPartNumber);
        ArrayList<String> getTextManufacturingPartNumber = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacturer Part Number");
        common.findElement(textManufacturingPartNumber)
                .sendKeys(getTextManufacturingPartNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfManufacturingPartNumber = common.findElement(textManufacturingPartNumber)
                .getAttribute("value");
        creationOfParentWithChild.setManufacturingPartNumber(getValueOfManufacturingPartNumber);
        common.log("Value of Manufacturer Part Number: " + getValueOfManufacturingPartNumber);

        common.waitUntilElementToBeVisible(textMaintanancePlant);
        ArrayList<String> getTextMaintenancePlant = Common.getColumnData("WF8_FunctionalLocation", "Maintenance Plant");
        common.findElement(textMaintanancePlant).sendKeys(getTextMaintenancePlant.get(0));
        common.pause(15);
        common.findElement(textMaintanancePlant).sendKeys(Keys.UP);
        common.findElement(textMaintanancePlant).sendKeys(Keys.ENTER);
        String getValueOfTextMaintenancePlant = common.findElement(textMaintanancePlant).getAttribute("value");
        creationOfParentWithChild.setMaintenancePlant(getValueOfTextMaintenancePlant);
        common.log("Value of Maintenance Plant: " + getValueOfTextMaintenancePlant);

        common.waitUntilElementToBeVisible(textLocation);
        ArrayList<String> getTextLocation = Common.getColumnData("WF8_FunctionalLocation", "Location");
        common.findElement(textLocation).sendKeys(getTextLocation.get(0));
        common.pause(15);
        common.findElement(textLocation).sendKeys(Keys.DOWN);
        common.findElement(textLocation).sendKeys(Keys.ENTER);
        String getValueOfTextLocation = common.findElement(textLocation).getAttribute("value");
        creationOfParentWithChild.setLocation(getValueOfTextLocation);
        common.log("Value of Location: " + getValueOfTextLocation);

        common.waitUntilElementToBeVisible(textPlantSection);
        ArrayList<String> getTextPlantSection = Common.getColumnData("WF8_FunctionalLocation", "Plant Section");
        common.findElement(textPlantSection).sendKeys(getTextPlantSection.get(0));
        common.pause(15);
        common.findElement(textPlantSection).sendKeys(Keys.DOWN);
        common.findElement(textPlantSection).sendKeys(Keys.ENTER);
        String getValueOfTextPlantSection = common.findElement(textPlantSection).getAttribute("value");
        creationOfParentWithChild.setPlantSection(getValueOfTextPlantSection);
        common.log("Value of Plant Section: " + getValueOfTextPlantSection);

        common.waitUntilElementToBeVisible(textABCIndicator);
        ArrayList<String> getTextABCIndicator = Common.getColumnData("WF8_FunctionalLocation", "ABC Indicator");
        common.findElement(textABCIndicator).sendKeys(getTextABCIndicator.get(0));
        common.pause(15);
        common.findElement(textABCIndicator).sendKeys(Keys.DOWN);
        common.findElement(textABCIndicator).sendKeys(Keys.ENTER);
        String getValueOfTextABCIndicator = common.findElement(textABCIndicator).getAttribute("value");
        creationOfParentWithChild.setaBCIndicator(getValueOfTextABCIndicator);
        common.log("Value of ABC Indicator: " + getValueOfTextABCIndicator);

        common.waitUntilElementToBeVisible(textSortField);
        ArrayList<String> getTextSortField = Common.getColumnData("WF8_FunctionalLocation", "Sort Field");
        common.findElement(textSortField).sendKeys(getTextSortField.get(0));
        common.pause(15);
        String getValueOfSortField = common.findElement(textSortField).getAttribute("value");
        creationOfParentWithChild.setSortField(getValueOfSortField);
        common.log("Value of Sort Field: " + getValueOfSortField);

        common.scrollPage();
        common.waitUntilElementToBeVisible(companyCodeFunctionalLocation);
        ArrayList<String> getCompanyCode = Common.getColumnData("WF8_FunctionalLocation", "Company Code");
        common.findElement(companyCodeFunctionalLocation).sendKeys(getCompanyCode.get(0));
        common.pause(15);
        common.findElement(companyCodeFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(companyCodeFunctionalLocation).sendKeys(Keys.ENTER);
        String companyCodeFunctionalLocationGetText = companyCodeFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setCompanyCode(companyCodeFunctionalLocationGetText);
        common.log("Value of Company Code: " + companyCodeFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(businessAreaFunctionalLocation);
        ArrayList<String> getBusinessArea = Common.getColumnData("WF8_FunctionalLocation", "Business Area");
        common.findElement(businessAreaFunctionalLocation).sendKeys(getBusinessArea.get(0));
        common.pause(15);
        common.findElement(businessAreaFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(businessAreaFunctionalLocation).sendKeys(Keys.ENTER);
        String businessAreaFunctionalLocationGetText = businessAreaFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setBusinessArea(businessAreaFunctionalLocationGetText);
        common.log("Value of Business Area: " + businessAreaFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(costCenterFunctionalLocation);
        ArrayList<String> getCostCenter = Common.getColumnData("WF8_FunctionalLocation", "Cost Center");
        common.findElement(costCenterFunctionalLocation).sendKeys(getCostCenter.get(0));
        common.pause(15);
        common.findElement(costCenterFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(costCenterFunctionalLocation).sendKeys(Keys.ENTER);
        String costCenterFunctionalLocationGetText = costCenterFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setCostCenter(costCenterFunctionalLocationGetText);
        common.log("Value of Cost Center: " + costCenterFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(planningPlantFunctionalLocation);
        ArrayList<String> getPlanningPlant = Common.getColumnData("WF8_FunctionalLocation", "Planning Plant");
        common.findElement(planningPlantFunctionalLocation).sendKeys(getPlanningPlant.get(0));
        common.pause(15);
        common.findElement(planningPlantFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(planningPlantFunctionalLocation).sendKeys(Keys.ENTER);
        String planningPlantFunctionalLocationGetText = planningPlantFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setPlanningPlant(planningPlantFunctionalLocationGetText);
        common.log("Value of Planning Plant: " + planningPlantFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(plannerGroupFunctionalLocation);
        ArrayList<String> getPlannerGroup = Common.getColumnData("WF8_FunctionalLocation", "Planner Group");
        common.findElement(plannerGroupFunctionalLocation).sendKeys(getPlannerGroup.get(0));
        common.pause(15);
        common.findElement(plannerGroupFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(plannerGroupFunctionalLocation).sendKeys(Keys.ENTER);
        String plannerGroupFunctionalLocationGetText = plannerGroupFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setPlannerGroup(plannerGroupFunctionalLocationGetText);
        common.log("Value of Planner Group: " + plannerGroupFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(equipmentInstallationAllowed);
        ArrayList<String> getEquipmentInstallationAllowed = Common.getColumnData("WF8_FunctionalLocation",
                "Equipment Installation Allowed");
        common.findElement(equipmentInstallationAllowed)
                .sendKeys(getEquipmentInstallationAllowed.get(0));
        common.pause(15);
        common.findElement(equipmentInstallationAllowed).sendKeys(Keys.UP);
        common.findElement(equipmentInstallationAllowed).sendKeys(Keys.ENTER);
        String equipmentInstallationAllowedGetText = equipmentInstallationAllowed.getAttribute("value");
        creationOfParentWithChild.setEquipmentInstallationAllowed(equipmentInstallationAllowedGetText);
        common.log("Value of Equipment Installation Allowed: " + equipmentInstallationAllowedGetText);

        common.waitUntilElementToBeVisible(singleEquipmentInstallationAllowed);
        ArrayList<String> getSingleEquipmentInstallation = Common.getColumnData("WF8_FunctionalLocation",
                "Single Equipment Installation");
        common.findElement(singleEquipmentInstallationAllowed)
                .sendKeys(getSingleEquipmentInstallation.get(0));
        common.pause(15);
        common.findElement(singleEquipmentInstallationAllowed).sendKeys(Keys.UP);
        common.findElement(singleEquipmentInstallationAllowed).sendKeys(Keys.ENTER);
        String singleEquipmentInstallationGetText = singleEquipmentInstallationAllowed.getAttribute("value");
        creationOfParentWithChild.setSingleEquipmentInstallation(singleEquipmentInstallationGetText);
        common.log("Value of Single Equipment Installation: " + singleEquipmentInstallationGetText);

        /**
         * @author Badal
         */
        common.pause(3);
        common.log("Click to plus Icon for address maintenance");
        common.waitUntilElementToBeVisible(clickPlusIcon);
        common.jsClick(clickPlusIcon);

        common.waitUntilElementToBeVisible(equipmentMasterHeader);
        common.jsClick(equipmentMasterHeader);

        long newAddressPage = System.currentTimeMillis();
        common.waitUntilElementToBeVisible(addressMaintenancetabHeader);
        common.jsClick(addressMaintenancetabHeader);

        common.waitUntilElementToBeVisible(getTextAddress);
        String addressNumber = getTextAddress.getText().replace("-", "").trim();
        creationOfParentWithChild.setGetTextAddressNumber(addressNumber);
        common.log("Address Number is: " + creationOfParentWithChild.getGetTextAddressNumber());

        common.pause(25);
        XSSFSheet sheetAdd = common.getDataFromExcelSheet("Workflow8_Address_Maintance");
        long newAddressPageLoad = System.currentTimeMillis();
        long totalTimeAddressPageLoad = newAddressPageLoad - newAddressPage;
        System.out.println("Total Time for redirect to load Address Page in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeAddressPageLoad) + " .");
        creationOfParentWithChild.setTextTitle(sheetAdd.getRow(1).getCell(0).getStringCellValue());
        common.log("Select Title: " + creationOfParentWithChild.getTextTitle());
        common.pause(8);
        common.findElement(textTitle).sendKeys(sheetAdd.getRow(1).getCell(0).getStringCellValue());
        common.pause(15);
        common.findElement(textTitle).sendKeys(Keys.DOWN);
        common.findElement(textTitle).sendKeys(Keys.ENTER);
        creationOfParentWithChild.setTextTitle(common.findElement(textTitle).getAttribute("value"));
        common.log("Selected Value for Title: " + creationOfParentWithChild.getTextTitle());

        creationOfParentWithChild.setTextName(sheetAdd.getRow(1).getCell(1).getStringCellValue());
        common.log("Enter Name: " + creationOfParentWithChild.getTextName());
        common.pause(15);
        common.findElement(textName).sendKeys(creationOfParentWithChild.getTextName());

        creationOfParentWithChild.setTextNameTwo(sheetAdd.getRow(1).getCell(2).getStringCellValue());
        common.log("Enter Name 2: " + creationOfParentWithChild.getTextNameTwo());
        common.pause(15);
        common.findElement(textNameTwo).sendKeys(creationOfParentWithChild.getTextNameTwo());

        creationOfParentWithChild.setTextHouseNumber(sheetAdd.getRow(1).getCell(3).getStringCellValue());
        common.log("Enter House Number: " + creationOfParentWithChild.getTextHouseNumber());
        common.findElement(textHouseNumber).sendKeys(creationOfParentWithChild.getTextHouseNumber());

        creationOfParentWithChild.setTextStreet(sheetAdd.getRow(1).getCell(4).getStringCellValue());
        common.log("Enter Street: " + creationOfParentWithChild.getTextStreet());
        common.findElement(textStreet).sendKeys(creationOfParentWithChild.getTextStreet());

        creationOfParentWithChild.setTextStreetTwo(sheetAdd.getRow(1).getCell(5).getStringCellValue());
        common.log("Enter Street 2: " + creationOfParentWithChild.getTextStreetTwo());
        common.findElement(textStreetTwo).sendKeys(creationOfParentWithChild.getTextStreetTwo());

        creationOfParentWithChild.setTextCity(sheetAdd.getRow(1).getCell(6).getStringCellValue());
        common.log("Enter City: " + creationOfParentWithChild.getTextCity());
        common.findElement(textCity).sendKeys(creationOfParentWithChild.getTextCity());

        creationOfParentWithChild.setTextCountryKey(sheetAdd.getRow(1).getCell(7).getStringCellValue());
        common.log("Select Country: " + creationOfParentWithChild.getTextCountryKey());
        common.findElement(textCountryKey).sendKeys(creationOfParentWithChild.getTextCountryKey());
        common.pause(15);
        common.findElement(textCountryKey).sendKeys(Keys.DOWN);
        common.findElement(textCountryKey).sendKeys(Keys.ENTER);
        creationOfParentWithChild.setTextCountryKey(common.findElement(textCountryKey).getAttribute("value"));
        common.log("Selected Value for Country Key: " + common.findElement(textCountryKey).getAttribute("value"));

        creationOfParentWithChild.setTextCityPostalCode(sheetAdd.getRow(1).getCell(8).getStringCellValue());
        common.log("Enter City Postal Code: " + creationOfParentWithChild.getTextCityPostalCode());
        common.findElement(textCityPostalCode).sendKeys(creationOfParentWithChild.getTextCityPostalCode());

        creationOfParentWithChild.setTextTelephoneNumber(sheetAdd.getRow(1).getCell(9).getStringCellValue());
        common.log("Enter Telephone Number: " + creationOfParentWithChild.getTextTelephoneNumber());
        common.findElement(textTelephoneNumber).sendKeys(creationOfParentWithChild.getTextTelephoneNumber());

        creationOfParentWithChild.setTextEmailId(sheetAdd.getRow(1).getCell(10).getStringCellValue());
        common.log("Enter Email Id: " + creationOfParentWithChild.getTextEmailId());
        common.findElement(textEmailId).sendKeys(creationOfParentWithChild.getTextEmailId());

        creationOfParentWithChild.setTextFaxNumber(sheetAdd.getRow(1).getCell(11).getStringCellValue());
        common.log("Enter Fax Number: " + creationOfParentWithChild.getTextFaxNumber());
        creationOfParentWithChild.setTextFaxNumber(textFaxNumber.getAttribute("value"));
        common.findElement(textFaxNumber).sendKeys(creationOfParentWithChild.getTextFaxNumber());

        /*
         * @author Nilesh
         */

        XSSFSheet sheetName = common.getDataFromExcelSheet("Workflow8_EquipmentMaster");
        creationOfParentWithChild.setEquipmentCategory(sheetName.getRow(1).getCell(0).getStringCellValue());
        creationOfParentWithChild.setDiscription(sheetName.getRow(1).getCell(1).getStringCellValue());
        creationOfParentWithChild.setValidFrom(sheetName.getRow(1).getCell(2).getStringCellValue());
        creationOfParentWithChild.setValidTo(sheetName.getRow(1).getCell(3).getStringCellValue());
        creationOfParentWithChild.setWeight(sheetName.getRow(1).getCell(4).getStringCellValue());
        creationOfParentWithChild.setSizeAndDimensionEquipmentMaster(sheetName.getRow(1).getCell(5).getStringCellValue());
        creationOfParentWithChild.setManufacturer(sheetName.getRow(1).getCell(6).getStringCellValue());
        creationOfParentWithChild.setManufacturerCountry(
                sheetName.getRow(1).getCell(7).getStringCellValue().replace("(Australia)", "").trim());
        creationOfParentWithChild.setConstructionYear(sheetName.getRow(1).getCell(9).getStringCellValue());
        creationOfParentWithChild.setManufacturerPartNumber(
                sheetName.getRow(1).getCell(10).getStringCellValue() + common.generateRandomNumber(4));
        creationOfParentWithChild.setGetManufacturerSerialNumberEquipmentMaster(
                sheetName.getRow(1).getCell(11).getStringCellValue() + common.generateRandomNumber(4));

        common.pause(40);
        common.waitUntilElementToBeVisible(equipmentMaster0Tab);
        common.log("Jump to Equipment master tab");
        common.findElement(equipmentMaster0Tab).click();
        long newEqMasterPage = System.currentTimeMillis();

        common.log("Click on create new button");
        common.waitUntilElementToBeVisible(createNewButtonEquipmentMaster);
        common.pause(40);
        long newEqMasterPageLoad = System.currentTimeMillis();
        long totalTimeEqMasterPageLoad = newEqMasterPageLoad - newEqMasterPage;
        System.out.println("Total Time for redirect to load Equipment master in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeEqMasterPageLoad) + " .");
        common.jsClick(createNewButtonEquipmentMaster);
        //common.findElement(createNewButtonEquipmentMaster).click();
        long newEqMasterOnePage = System.currentTimeMillis();

        common.pause(30);
        common.waitUntilElementToBeVisible(headerDataSideLabelEquipmentMaster);
        sideHeaderText = headerDataSideLabelEquipmentMaster.getText();
        common.log("Side Header Text selected is: " + sideHeaderText);

        common.waitUntilElementToBeVisible(defaultDateChildField);
        String defaultChildDate = defaultDateChildField.getAttribute("value");
        common.log("<b>Default Date Child Field: " + defaultChildDate + "</b>");
        Assert.assertNotNull(defaultChildDate);

        common.log("Add Equipment Category " + creationOfParentWithChild.getEquipmentCategory());
        common.waitUntilElementToBeVisible(equipmentCategoryEquipmentMaster);
        long newEqMasterOnePageLoad = System.currentTimeMillis();
        long totalTimeEqMasterOnePageLoad = newEqMasterOnePageLoad - newEqMasterOnePage;
        System.out.println("Total Time for redirect to load Equipment master page in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeEqMasterOnePageLoad) + " .");
        common.findElement(equipmentCategoryEquipmentMaster).sendKeys(creationOfParentWithChild.getEquipmentCategory());
        common.pause(15);
        common.findElement(equipmentCategoryEquipmentMaster).sendKeys(Keys.DOWN);
        common.findElement(equipmentCategoryEquipmentMaster).sendKeys(Keys.ENTER);
        String equipmentCategoryGetText = equipmentCategoryEquipmentMaster.getAttribute("value");
        creationOfParentWithChild.setEquipmentCategory(equipmentCategoryGetText);
        common.log("Equipment Category: " + equipmentCategoryGetText);

        common.pause(15);
        common.log("Add Description " + creationOfParentWithChild.getDiscription());
        common.waitUntilElementToBeVisible(descriptionEquipmentMaster);
        common.findElement(descriptionEquipmentMaster).sendKeys(creationOfParentWithChild.getDiscription());

        common.pause(15);
        common.log("Add Valid From " + creationOfParentWithChild.getValidFrom());
        common.waitUntilElementToBeVisible(validFromInputEquipmentMaster);
        common.findElement(validFromInputEquipmentMaster).sendKeys(creationOfParentWithChild.getValidFrom());

        common.pause(15);
        common.log("Add Valid To " + creationOfParentWithChild.getValidTo());
        common.waitUntilElementToBeVisible(validToInputEquipmentMaster);
        common.findElement(validToInputEquipmentMaster).sendKeys(creationOfParentWithChild.getValidTo());

        common.pause(15);
        common.log("Add Weight " + creationOfParentWithChild.getWeight());
        common.waitUntilElementToBeVisible(weightEquipmentMaster);
        common.findElement(weightEquipmentMaster).sendKeys(creationOfParentWithChild.getWeight());

        common.pause(15);
        common.log("Add Size/Dimension " + creationOfParentWithChild.getSizeAndDimensionEquipmentMaster());
        common.waitUntilElementToBeVisible(sizeDimensionEquipmentMaster);
        common.findElement(sizeDimensionEquipmentMaster).sendKeys(creationOfParentWithChild.getSizeAndDimensionEquipmentMaster());

        common.pause(15);
        common.log("Add Manufacturer " + creationOfParentWithChild.getManufacturer());
        common.waitUntilElementToBeVisible(manufacturerEquipmentMaster);
        common.findElement(manufacturerEquipmentMaster).sendKeys(creationOfParentWithChild.getManufacturer());

        common.pause(15);
        common.log("Add Manufacturer Country " + creationOfParentWithChild.getManufacturerCountry());
        common.waitUntilElementToBeVisible(manufacturerCountryEquipmentMaster);
        common.fieldClear(manufacturerCountryEquipmentMaster, "Clearing Manufacturer Country field");
        common.findElement(manufacturerCountryEquipmentMaster)
                .sendKeys(creationOfParentWithChild.getManufacturerCountry());
        common.pause(15);
        common.findElement(manufacturerCountryEquipmentMaster).sendKeys(Keys.DOWN);
        common.findElement(manufacturerCountryEquipmentMaster).sendKeys(Keys.ENTER);

        common.pause(15);
        creationOfParentWithChild.setManufacturerCountry(manufacturerCountryEquipmentMaster.getAttribute("value"));
        common.log("Manufacturer Country Equipment Master text is: " + creationOfParentWithChild.getManufacturerCountry());

        common.pause(15);
        common.log("Add Construction year: " + creationOfParentWithChild.getConstructionYear());
        common.waitUntilElementToBeVisible(constructionYearEquipmentMaster);
        common.findElement(constructionYearEquipmentMaster).sendKeys(creationOfParentWithChild.getConstructionYear());

        common.pause(15);
        common.log("Add Manufacturer serial no." + creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster());
        common.waitUntilElementToBeVisible(manufacturerSerialNoEquipmentMaster);
        common.findElement(manufacturerSerialNoEquipmentMaster)
                .sendKeys(creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster());

        common.pause(15);
        common.log("Add Manufacturer Part no." + creationOfParentWithChild.getManufacturerPartNumber());
        common.waitUntilElementToBeVisible(manufacturerPartNoEquipmentMaster);
        common.findElement(manufacturerPartNoEquipmentMaster)
                .sendKeys(creationOfParentWithChild.getManufacturerPartNumber());

        common.pause(8);
        common.log("click on submit button");
        common.jsClick(submitBtn);
        common.pause(20);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");
    }

    public void goToFunctionLocationSection() throws Exception {
        common.pause(20);
        long newInitatorSubmitPageLoad = System.currentTimeMillis();
        long totalTimeInitatorSubmitPageLoad = newInitatorSubmitPageLoad - newInitatorSubmitPage;
        System.out.println("Total Time for redirect to data tab after clicking on Submit button in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeInitatorSubmitPageLoad) + " .");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(20);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

//		if (!common.isElementDisplayed(defaultView)) {
//
//			common.waitUntilElementToBeVisible(viewDropDownIcon);
//			common.jsClick(viewDropDownIcon);
//			common.log("Click on view drop down Icon");
//
//			common.pause(50);
//			common.waitUntilElementToBeVisible(defaultViewOption);
//			common.jsClick(defaultViewOption);
//			common.log("Click on Default view option");
//		}
    }


    /**
     * Verify Functional Location Flow
     */
    public void view_Function_Location_Section_ProcessLog(SoftAssert softAssert) throws Exception {

        goToFunctionLocationSection();
        long newFLPage = System.currentTimeMillis();
//        common.refreshPage();
//        common.log("refresh done");

        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);

        common.log("Search the record through automation number: " + creationOfParentWithChild.getAutomationNumber());

        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.pause(20);
        long newFLPageLoad = System.currentTimeMillis();
        long totalTimeFLPageLoad = newFLPageLoad - newFLPage;
        System.out.println("Total Time for redirect to load Functional Location Label in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFLPageLoad) + " .");

        if (common.isDisplayed(automationNumberID)) {
            common.pause(10);
            common.waitUntilElementToBeVisible(automationNumberID);
            common.jsClick(automationNumberID);
        }

        common.pause(10);
        common.waitUntilElementToBeVisible(applyButton);
        common.log("Click on Apply");
        common.jsClick(applyButton);
        common.pause(30);
        common.waitUntilElementToBeVisible(firstRecord);

        String getUserRecord = getRecordNumber.getText();
        creationOfParentWithChild.setGetRecordNumber(getUserRecord);
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        long newFirstAction = System.currentTimeMillis();
        common.log("Click on first value action icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(viewPLog);
        long newFirstActionPageLoad = System.currentTimeMillis();
        long totalTimeFirstActionPageLoad = newFirstActionPageLoad - newFirstAction;
        System.out.println("Total Time for redirect to view process log in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFirstActionPageLoad) + " .");
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(30);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            assertTrue(status.equalsIgnoreCase("COMPLETED"));
            //softAssert.assertEquals(status, status.equalsIgnoreCase("COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(50);
            if (common.isElementDisplayed(headerData)) {
                Boolean header = common.findElement(headerData).isDisplayed();
                common.log("Title is Header data : " + header);
                common.pause(25);
            }

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(25);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.pause(50);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//thead[@role='rowgroup'])[1]//th"));
//			common.log("Columns in email logs page :");
//			for (WebElement e : eleColumns) {
//				common.pause(3);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(closeButtonViewEmailLogs);
//			common.pause(25);

            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(30);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }
    }

    public void view_process_logs_functional_location(SoftAssert softAssert) throws Exception {

        goToFunctionLocationSection();
        long newFLPage = System.currentTimeMillis();

        common.waitUntilElementToBeVisible(searchData);

        common.log("Search Functional Location");
        common.type(searchData, "Functional Location");
        common.waitUntilElementToBeVisible(buttonCreateFunctionLocation);
        common.jsClick(buttonCreateFunctionLocation);
        common.log("Click on Create Function Location");
        common.refreshPage();
        common.log("refresh done");

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Record Number : " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.pause(20);
        long newFLPageLoad = System.currentTimeMillis();
        long totalTimeFLPageLoad = newFLPageLoad - newFLPage;
        System.out.println("Total Time for redirect to load Functional Location Label in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFLPageLoad) + " .");

        if (common.isDisplayed(automationNumberID)) {
            common.pause(20);
            common.jsClick(automationNumberID);
        }
        common.waitForElementToBeClickable(driver, idOption, 20);
        common.jsClick(idOption);
        common.log("Select ID option");
        common.pause(20);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        long newFirstAction = System.currentTimeMillis();
        common.log("Click on first value action icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(viewPLog);
        long newFirstActionPageLoad = System.currentTimeMillis();
        long totalTimeFirstActionPageLoad = newFirstActionPageLoad - newFirstAction;
        System.out.println("Total Time for redirect to view process log in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFirstActionPageLoad) + " .");
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(20);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            assertTrue(status.equalsIgnoreCase("COMPLETED"));
            //softAssert.assertEquals(status, status.equalsIgnoreCase("COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(20);
            if (common.isElementDisplayed(headerData)) {
                Boolean header = common.findElement(headerData).isDisplayed();
                common.log("Title is Header data : " + header);
                common.pause(25);
            }

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(25);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.pause(50);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//thead[@role='rowgroup'])[1]//th"));
//			common.log("Columns in email logs page :");
//			for (WebElement e : eleColumns) {
//				common.pause(3);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(closeButtonViewEmailLogs);
//			common.pause(25);

            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(30);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Select Summary Option");

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonCreateFunctionalLocation);
        common.jsClick(buttonCreateFunctionalLocation);
        common.log("Click on Create Functional Location WF8 flow ");

        common.pause(20);

//        common.waitForElementToBeClickable(driver, functionalLocationOne, 250);
//		common.jsClick(functionalLocationOne);
        common.waitUntilElementToBeVisible(textLabellingSystem);

        common.log("Verifying Functional Location Label is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getFunctionalLocation(),
                Common.getColumnData("WF8_FunctionalLocation", "Functional Location Label").get(0),
                "Functional Location in form " + creationOfParentWithChild.getFunctionalLocation());

        common.log("Verifying Edit Mask is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEditMask(),
                Common.getColumnData("WF8_FunctionalLocation", "Edit Mask").get(0),
                "Edit Mask in form " + creationOfParentWithChild.getEditMask());

        common.pause(25);
        common.log("Verifying Labelling System is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLabellingSystem(), textLabellingSystem.getAttribute("value"),
                "Labelling System in form " + creationOfParentWithChild.getLabellingSystem());

        common.log("Verifying Structure Indicator is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getStructureIndicator(), textStructureIndicator.getAttribute("value"),
                "Structure Indicator in form " + creationOfParentWithChild.getStructureIndicator());

        common.log("Verifying Category is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCategory(), textCategory.getAttribute("value"),
                "Category in form " + creationOfParentWithChild.getCategory());

        common.log("Verifying Description is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                Common.getColumnData("WF8_FunctionalLocation", "Description").get(0),
                "Description in form " + creationOfParentWithChild.getDiscription());

        common.log("Verifying User Status is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getUserStatus(), textUserStatus.getAttribute("value"),
                "User status in form " + creationOfParentWithChild.getUserStatus());

        common.log("Verifying Size / Dimensions is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSizeAndDimension(),
                Common.getColumnData("WF8_FunctionalLocation", "Size / Dimensions").get(0),
                "Size / Dimensions in form " + creationOfParentWithChild.getSizeAndDimension());

        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.log("Verifying Date is shown correct in forms");
        softAssert.assertEquals(selectDate.getAttribute("value"), timeStamp,
                "Date shown in Form is " + selectDate.getAttribute("value"));

        common.log("Verifying Manufacturer is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturer(),
                Common.getColumnData("WF8_FunctionalLocation", "Manufacturer").get(0),
                "Manufacturer in form " + creationOfParentWithChild.getManufacturer());

        common.log("Verifying Manufacturer Country is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(), textManufacturerCountry.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Model Number is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getModelNumber(), textModelNumber.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Construction Year is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getConstructionYear(),
                Common.getColumnData("WF8_FunctionalLocation", "Construction Year").get(0),
                "Construction Year in form " + creationOfParentWithChild.getConstructionYear());

        common.log("Verifying Manufacturer serial no. shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerSerialNumber(),
                textManufacturingSerialNumber.getAttribute("value"),
                "Manufacturer serial no. in form " + creationOfParentWithChild.getManufacturerSerialNumber());

        common.log("Verifying Maintenance Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getMaintenancePlant(), textMaintanancePlant.getAttribute("value"),
                "Maintenance Plant in form " + creationOfParentWithChild.getMaintenancePlant());

        common.log("Verifying Location shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLocation(), textLocation.getAttribute("value"),
                "Location in form " + creationOfParentWithChild.getLocation());

        common.log("Verifying Plant section shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlantSection(), textPlantSection.getAttribute("value"),
                "Plant section in form " + creationOfParentWithChild.getPlantSection());

        common.log("Verifying ABC Indicator shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getaBCIndicator(), textABCIndicator.getAttribute("value"),
                "ABC Indicator in form " + creationOfParentWithChild.getaBCIndicator());

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(), textSortField.getAttribute("value"),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.pause(15);
        String addressVaue = plusIconAddressRecord.getAttribute("value");
        creationOfParentWithChild.setGetAddressRecord(addressVaue);

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(),
                Common.getColumnData("WF8_FunctionalLocation", "Sort Field").get(0),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.log("Verifying Company Code shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCompanyCode(), textCompanyCode.getAttribute("value"),
                "Company Code in form " + creationOfParentWithChild.getCompanyCode());

        common.log("Verifying Business Area shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getBusinessArea(), textBusinessArea.getAttribute("value"),
                "Business Area in form " + creationOfParentWithChild.getBusinessArea());

        common.log("Verifying Cost Center shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCostCenter(), textCostCenter.getAttribute("value"),
                "Cost Center in form " + creationOfParentWithChild.getCostCenter());

        common.log("Verifying Planning Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlanningPlant(), textPlanningPlant.getAttribute("value"),
                "Planning Plant in form " + creationOfParentWithChild.getPlanningPlant());

        common.log("Verifying Planner Group shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlannerGroup(), textPlanningGroup.getAttribute("value"),
                "Planner Group in form " + creationOfParentWithChild.getPlannerGroup());

        common.log("Verifying Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEquipmentInstallationAllowed(),
                textEquipmentInstallationAllowed.getAttribute("value"), "Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getEquipmentInstallationAllowed());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.log("Verifying superior functional location shown correct in forms" + creationOfParentWithChild.getGetRecordNumber());
        common.log("Verifying superior functional value " + supFunctionalLocation.getAttribute("value"));
        softAssert.assertEquals(creationOfParentWithChild.getGetRecordNumber(),
                supFunctionalLocation.getAttribute("value"),
                "superior functional location shown correct in forms"
                        + creationOfParentWithChild.getGetRecordNumber());

        common.log("Click on X icon");
        common.jsClick(closeBtn);

    }

    /**
     * Edit Functional Location Flow
     */
    public void verify_Functional_Location_Summary() throws Exception {
        common.pause(50);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(50);

        common.waitUntilElementToBeVisible(summaryOption);
        common.jsClick(summaryOption);
        long newFLPage = System.currentTimeMillis();
        common.log("Click on summary option");
        common.pause(10);

        common.waitUntilElementToBeVisible(buttonCreateFunctionalLocation);
        long newFLPageLoad = System.currentTimeMillis();
        long totalTimeFLPageLoad = newFLPageLoad - newFLPage;
        System.out.println("Total Time for redirect to create functional flow in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFLPageLoad) + " .");
        common.jsClick(buttonCreateFunctionalLocation);
        common.log("Click on Create Functional Flow");
    }

    /**
     * Approve Functional Location Flow
     */
    public void verify_Functional_Location_Approve() throws Exception {
        common.pause(50);
        common.log("Inbox");
        common.jsClick(inboxMenu);
        common.pause(10);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.pause(30);

        common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(approveBtnReviewer);
        common.jsClick(approveBtnReviewer);
        common.pause(10);
        common.log("Click on approve option");
    }

    public void verify_Functional_Location_Data(SoftAssert softAssert) throws Exception {
        verify_Functional_Location_Summary();
        common.pause(30);

        common.log("Verifying Functional Location Label is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getFunctionalLocation(),
                Common.getColumnData("WF8_FunctionalLocation", "Functional Location Label").get(0),
                "Functional Location in form " + creationOfParentWithChild.getFunctionalLocation());

        common.log("Verifying Edit Mask is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEditMask(),
                Common.getColumnData("WF8_FunctionalLocation", "Edit Mask").get(0),
                "Edit Mask in form " + creationOfParentWithChild.getEditMask());

        common.pause(25);
        common.log("Verifying Labelling System is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLabellingSystem(), textLabellingSystem.getAttribute("value"),
                "Labelling System in form " + creationOfParentWithChild.getLabellingSystem());

        common.log("Verifying Structure Indicator is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getStructureIndicator(), textStructureIndicator.getAttribute("value"),
                "Structure Indicator in form " + creationOfParentWithChild.getStructureIndicator());

        common.log("Verifying Category is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCategory(), textCategory.getAttribute("value"),
                "Category in form " + creationOfParentWithChild.getCategory());

        common.log("Verifying Description is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                Common.getColumnData("WF8_FunctionalLocation", "Description").get(0),
                "Description in form " + creationOfParentWithChild.getDiscription());

        common.log("Verifying User Status is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getUserStatus(), textUserStatus.getAttribute("value"),
                "User status in form " + creationOfParentWithChild.getUserStatus());

        common.log("Verifying Size / Dimensions is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSizeAndDimension(),
                Common.getColumnData("WF8_FunctionalLocation", "Size / Dimensions").get(0),
                "Size / Dimensions in form " + creationOfParentWithChild.getSizeAndDimension());

        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.log("Verifying Date is shown correct in forms");
        softAssert.assertEquals(selectDate.getAttribute("value"), timeStamp,
                "Date shown in Form is " + selectDate.getAttribute("value"));

        common.log("Verifying Manufacturer is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturer(),
                Common.getColumnData("WF8_FunctionalLocation", "Manufacturer").get(0),
                "Manufacturer in form " + creationOfParentWithChild.getManufacturer());

        common.log("Verifying Manufacturer Country is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(), textManufacturerCountry.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Model Number is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getModelNumber(), textModelNumber.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Construction Year is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getConstructionYear(),
                Common.getColumnData("WF8_FunctionalLocation", "Construction Year").get(0),
                "Construction Year in form " + creationOfParentWithChild.getConstructionYear());

        common.log("Verifying Manufacturer serial no. shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerSerialNumber(),
                textManufacturingSerialNumber.getAttribute("value"),
                "Manufacturer serial no. in form " + creationOfParentWithChild.getManufacturerSerialNumber());

        common.log("Verifying Maintenance Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getMaintenancePlant(), textMaintanancePlant.getAttribute("value"),
                "Maintenance Plant in form " + creationOfParentWithChild.getMaintenancePlant());

        common.log("Verifying Location shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLocation(), textLocation.getAttribute("value"),
                "Location in form " + creationOfParentWithChild.getLocation());

        common.log("Verifying Plant section shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlantSection(), textPlantSection.getAttribute("value"),
                "Plant section in form " + creationOfParentWithChild.getPlantSection());

        common.log("Verifying ABC Indicator shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getaBCIndicator(), textABCIndicator.getAttribute("value"),
                "ABC Indicator in form " + creationOfParentWithChild.getaBCIndicator());

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(), textSortField.getAttribute("value"),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.pause(15);
        String addressVaue = plusIconAddressRecord.getAttribute("value");
        creationOfParentWithChild.setGetAddressRecord(addressVaue);

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(),
                Common.getColumnData("WF8_FunctionalLocation", "Sort Field").get(0),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.log("Verifying Company Code shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCompanyCode(), textCompanyCode.getAttribute("value"),
                "Company Code in form " + creationOfParentWithChild.getCompanyCode());

        common.log("Verifying Business Area shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getBusinessArea(), textBusinessArea.getAttribute("value"),
                "Business Area in form " + creationOfParentWithChild.getBusinessArea());

        common.log("Verifying Cost Center shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCostCenter(), textCostCenter.getAttribute("value"),
                "Cost Center in form " + creationOfParentWithChild.getCostCenter());

        common.log("Verifying Planning Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlanningPlant(), textPlanningPlant.getAttribute("value"),
                "Planning Plant in form " + creationOfParentWithChild.getPlanningPlant());

        common.log("Verifying Planner Group shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlannerGroup(), textPlanningGroup.getAttribute("value"),
                "Planner Group in form " + creationOfParentWithChild.getPlannerGroup());

        common.log("Verifying Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEquipmentInstallationAllowed(),
                textEquipmentInstallationAllowed.getAttribute("value"), "Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getEquipmentInstallationAllowed());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        // Address Maintenance Verification
//		common.pause(3);
//		common.log("Click to eye Icon");
//		common.jsClick(clickEyeIcon);
//		common.waitUntilElementToBeVisible(addressMaintenancetabHeader);
//
//		common.pause(25);
//		common.log("Verifying title shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextTitle(), common.findElement(textTitle).getAttribute("value"),
//				"Title in form " + creationOfParentWithChild.getTextTitle());
//		
//		common.log("Verifying Name shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextName(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Name").get(0),
//				"Name in form " + creationOfParentWithChild.getTextName());
//
//		common.log("Verifying Name 2 shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextNameTwo(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Name 2").get(0),
//				"Name 2 in form " + creationOfParentWithChild.getTextNameTwo());
//
//		common.log("Verifying House No. shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextHouseNumber(),
//				Common.getColumnData("Workflow8_Address_Maintance", "House No").get(0),
//				"House No. in form " + creationOfParentWithChild.getTextHouseNumber());
//
//		common.log("Verifying Street shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextStreet(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Street").get(0),
//				"Street in form " + creationOfParentWithChild.getTextStreet());
//
//		common.log("Verifying Street 2 shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextStreetTwo(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Street 2").get(0),
//				"Street 2 in form " + creationOfParentWithChild.getTextStreetTwo());
//
//		common.log("Verifying City shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCity(),
//				Common.getColumnData("Workflow8_Address_Maintance", "City").get(0),
//				"City in form " + creationOfParentWithChild.getTextCity());
//
//		common.log("Verifying Country Key shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCountryKey(), textCountryKey.getAttribute("value"),
//				"Country Key in form " + creationOfParentWithChild.getTextCountryKey());
//
//		common.log("Verifying City Postal Code shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCityPostalCode(),
//				Common.getColumnData("Workflow8_Address_Maintance", "City Postal Code").get(0),
//				"City Postal Code in form " + creationOfParentWithChild.getTextCityPostalCode());
//
//		common.log("Verifying Email ID shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextEmailId(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Email ID").get(0),
//				"Email ID in form " + creationOfParentWithChild.getTextEmailId());
//
//		common.log("Verifying Fax Number shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextFaxNumber(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Fax Number").get(0),
//				"Fax Number in form " + creationOfParentWithChild.getTextFaxNumber());
//
//		common.log("Verifying Country Code shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCityPostalCode(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Country Code").get(0),
//				"Fax Number in form " + creationOfParentWithChild.getTextCityPostalCode());
//
//		common.log("Verifying Telephone number shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextTelephoneNumber(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Telephone Number").get(0),
//				"Telephone number in form " + creationOfParentWithChild.getTextTelephoneNumber());

        // Equipment Master Verification

        common.pause(30);
        common.waitUntilElementToBeVisible(equipmentMaster0Tab);
        common.findElement(equipmentMaster0Tab).click();

        common.pause(50);
        if (common.isElementDisplayed(headerDataSideLabelEquipmentMaster)) {
            common.waitUntilElementToBeVisible(headerDataSideLabelEquipmentMaster);
            common.log("Verifying Equipment Category shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getEquipmentCategory(),
                    equipmentCategoryEquipmentMaster.getAttribute("value"),
                    "Equipment Category in form " + creationOfParentWithChild.getEquipmentCategory());

            common.log("Verifying Description shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Description").get(0),
                    "Description in form " + creationOfParentWithChild.getDiscription());

            common.log("Verifying Valid From shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getValidFrom(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Valid From").get(0),
                    "Valid From in form " + creationOfParentWithChild.getValidFrom());

            common.log("Verifying Valid To shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getValidTo(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Valid To").get(0),
                    "Valid To in form " + creationOfParentWithChild.getValidTo());

            common.log("Verifying Weight shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getWeight(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Weight").get(0),
                    "Weight in form " + creationOfParentWithChild.getWeight());

            common.log("Verifying Size/Dimension shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getSizeAndDimensionEquipmentMaster(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Size / Dimensions").get(0),
                    "Size/Dimension in form " + creationOfParentWithChild.getSizeAndDimensionEquipmentMaster());

            common.log("Verifying Manufacturer shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturer(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Manufacturer").get(0),
                    "Manufacturer in form " + creationOfParentWithChild.getManufacturer());

            common.log("Verifying Manufacturer Country shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(),
                    manufacturerCountryEquipmentMaster.getAttribute("value"),
                    "Manufacturer Country in form " + creationOfParentWithChild.getManufacturer());

            common.log("Verifying Construction Year shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getContructionYear(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Construction Year").get(0),
                    "Construction Year in form " + creationOfParentWithChild.getContructionYear());

            common.log("Verifying Manufacturer Serial Number shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster(),
                    common.findElement(manufacturerSerialNoEquipmentMaster).getAttribute("value"),
                    "Manufacturer Serial Number in form " + creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster());

            common.log("Verifying Manufacturer Part no. shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturerPartNumber(),
                    common.findElement(manufacturerPartNoEquipmentMaster).getAttribute("value"),
                    "Manufacturer Part no. in form " + creationOfParentWithChild.getManufacturerPartNumber());
        }
        common.log("Click on X icon");
        common.jsClick(closeBtn);
    }

    public void verify_Functional_Location_Summary_After_Approver() throws Exception {

        common.pause(50);
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(searchData);
        common.log("Search Functional Location");
        common.type(searchData, "Functional Location");
        common.waitUntilElementToBeVisible(buttonCreateFunctionLocation);
        common.jsClick(buttonCreateFunctionLocation);
        common.log("Click on Function Location");

        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        long newFLPage = System.currentTimeMillis();
        common.log("Click on summary Icon");

        common.waitUntilElementToBeVisible(buttonCreateFunctionalLocation);
        long newFLPageLoad = System.currentTimeMillis();
        long totalTimeFLPageLoad = newFLPageLoad - newFLPage;
        System.out.println("Total Time for redirect to create functional flow in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFLPageLoad) + " .");
        common.jsClick(buttonCreateFunctionalLocation);
        common.log("Click on Create Functional Flow");
    }

    public void verify_Functional_Location_Data_After_Approver_Approves(SoftAssert softAssert) throws Exception {

        //verify_Functional_Location_Summary();
        common.pause(30);

        XSSFSheet sheetAdd = common.getDataFromExcelSheet("WF8_FunctionalLocation");

        common.log("Verifying Functional Location Label is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getFunctionalLocation(),
                Common.getColumnData("WF8_FunctionalLocation", "Functional Location Label").get(0),
                "Functional Location in form " + creationOfParentWithChild.getFunctionalLocation());

        common.log("Verifying Edit Mask is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEditMask(),
                Common.getColumnData("WF8_FunctionalLocation", "Edit Mask").get(0),
                "Edit Mask in form " + creationOfParentWithChild.getEditMask());

        common.pause(25);
        common.log("Verifying Labelling System is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLabellingSystem(), textLabellingSystem.getAttribute("value"),
                "Labelling System in form " + creationOfParentWithChild.getLabellingSystem());

        common.log("Verifying Structure Indicator is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getStructureIndicator(), textStructureIndicator.getAttribute("value"),
                "Structure Indicator in form " + creationOfParentWithChild.getStructureIndicator());

        common.log("Verifying Category is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCategory(), textCategory.getAttribute("value"),
                "Category in form " + creationOfParentWithChild.getCategory());

        common.log("Verifying Description is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                Common.getColumnData("WF8_FunctionalLocation", "Description").get(0),
                "Description in form " + creationOfParentWithChild.getDiscription());

        common.log("Verifying User Status is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getUserStatus(), textUserStatus.getAttribute("value"),
                "User status in form " + creationOfParentWithChild.getUserStatus());

        common.log("Verifying Size / Dimensions is shown correct in forms");
        softAssert.assertEquals(getValueOfTextSizeAndDimensionChanged, sheetAdd.getRow(2).getCell(7).getStringCellValue(),
                "Size / Dimensions in form " + getValueOfTextSizeAndDimensionChanged);

        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.log("Verifying Date is shown correct in forms");
        softAssert.assertEquals(selectDate.getAttribute("value"), timeStamp,
                "Date shown in Form is " + selectDate.getAttribute("value"));

        common.log("Verifying Manufacturer is shown correct in forms");
        softAssert.assertEquals(getValueOfManufacturerChanged, sheetAdd.getRow(2).getCell(9).getStringCellValue(),
                "Manufacturer in form " + getValueOfManufacturerChanged);

        common.log("Verifying Manufacturer Country is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(), textManufacturerCountry.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Model Number is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getModelNumber(), textModelNumber.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Construction Year is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getConstructionYear(),
                Common.getColumnData("WF8_FunctionalLocation", "Construction Year").get(0),
                "Construction Year in form " + creationOfParentWithChild.getConstructionYear());

        common.log("Verifying Manufacturer serial no. shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerSerialNumber(),
                textManufacturingSerialNumber.getAttribute("value"),
                "Manufacturer serial no. in form " + creationOfParentWithChild.getManufacturerSerialNumber());

        common.log("Verifying Maintenance Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getMaintenancePlant(), textMaintanancePlant.getAttribute("value"),
                "Maintenance Plant in form " + creationOfParentWithChild.getMaintenancePlant());

        common.log("Verifying Location shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLocation(), textLocation.getAttribute("value"),
                "Location in form " + creationOfParentWithChild.getLocation());

        common.log("Verifying Plant section shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlantSection(), textPlantSection.getAttribute("value"),
                "Plant section in form " + creationOfParentWithChild.getPlantSection());

        common.log("Verifying ABC Indicator shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getaBCIndicator(), textABCIndicator.getAttribute("value"),
                "ABC Indicator in form " + creationOfParentWithChild.getaBCIndicator());

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(), textSortField.getAttribute("value"),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.pause(15);
        String addressVaue = plusIconAddressRecord.getAttribute("value");
        creationOfParentWithChild.setGetAddressRecord(addressVaue);

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(),
                Common.getColumnData("WF8_FunctionalLocation", "Sort Field").get(0),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.log("Verifying Company Code shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCompanyCode(), textCompanyCode.getAttribute("value"),
                "Company Code in form " + creationOfParentWithChild.getCompanyCode());

        common.log("Verifying Business Area shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getBusinessArea(), textBusinessArea.getAttribute("value"),
                "Business Area in form " + creationOfParentWithChild.getBusinessArea());

        common.log("Verifying Cost Center shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCostCenter(), textCostCenter.getAttribute("value"),
                "Cost Center in form " + creationOfParentWithChild.getCostCenter());

        common.log("Verifying Planning Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlanningPlant(), textPlanningPlant.getAttribute("value"),
                "Planning Plant in form " + creationOfParentWithChild.getPlanningPlant());

        common.log("Verifying Planner Group shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlannerGroup(), textPlanningGroup.getAttribute("value"),
                "Planner Group in form " + creationOfParentWithChild.getPlannerGroup());

        common.log("Verifying Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEquipmentInstallationAllowed(),
                textEquipmentInstallationAllowed.getAttribute("value"), "Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getEquipmentInstallationAllowed());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.waitUntilElementToBeVisible(defaultDateParentField);
        String defaultParentDate = defaultDateParentField.getAttribute("value");
        common.log("<b>Default Date Parent Field: " + defaultParentDate + "</b>");
        Assert.assertNotNull(defaultParentDate);

        // Address Maintenance Verification
//		common.pause(3);
//		common.log("Click to eye Icon");
//		common.jsClick(clickEyeIcon);
//		common.waitUntilElementToBeVisible(addressMaintenancetabHeader);
//
//		common.pause(25);
//		common.log("Verifying title shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextTitle(), common.findElement(textTitle).getAttribute("value"),
//				"Title in form " + creationOfParentWithChild.getTextTitle());
//		
//		common.log("Verifying Name shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextName(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Name").get(0),
//				"Name in form " + creationOfParentWithChild.getTextName());
//
//		common.log("Verifying Name 2 shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextNameTwo(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Name 2").get(0),
//				"Name 2 in form " + creationOfParentWithChild.getTextNameTwo());
//
//		common.log("Verifying House No. shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextHouseNumber(),
//				Common.getColumnData("Workflow8_Address_Maintance", "House No").get(0),
//				"House No. in form " + creationOfParentWithChild.getTextHouseNumber());
//
//		common.log("Verifying Street shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextStreet(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Street").get(0),
//				"Street in form " + creationOfParentWithChild.getTextStreet());
//
//		common.log("Verifying Street 2 shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextStreetTwo(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Street 2").get(0),
//				"Street 2 in form " + creationOfParentWithChild.getTextStreetTwo());
//
//		common.log("Verifying City shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCity(),
//				Common.getColumnData("Workflow8_Address_Maintance", "City").get(0),
//				"City in form " + creationOfParentWithChild.getTextCity());
//
//		common.log("Verifying Country Key shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCountryKey(), textCountryKey.getAttribute("value"),
//				"Country Key in form " + creationOfParentWithChild.getTextCountryKey());
//
//		common.log("Verifying City Postal Code shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCityPostalCode(),
//				Common.getColumnData("Workflow8_Address_Maintance", "City Postal Code").get(0),
//				"City Postal Code in form " + creationOfParentWithChild.getTextCityPostalCode());
//
//		common.log("Verifying Email ID shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextEmailId(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Email ID").get(0),
//				"Email ID in form " + creationOfParentWithChild.getTextEmailId());
//
//		common.log("Verifying Fax Number shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextFaxNumber(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Fax Number").get(0),
//				"Fax Number in form " + creationOfParentWithChild.getTextFaxNumber());
//
//		common.log("Verifying Country Code shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextCityPostalCode(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Country Code").get(0),
//				"Fax Number in form " + creationOfParentWithChild.getTextCityPostalCode());
//
//		common.log("Verifying Telephone number shown correct in forms");
//		softAssert.assertEquals(creationOfParentWithChild.getTextTelephoneNumber(),
//				Common.getColumnData("Workflow8_Address_Maintance", "Telephone Number").get(0),
//				"Telephone number in form " + creationOfParentWithChild.getTextTelephoneNumber());

        // Equipment Master Verification

        common.pause(50);
        common.waitUntilElementToBeVisible(equipmentMaster0Tab);
        common.findElement(equipmentMaster0Tab).click();

        common.pause(70);
        if (common.isElementDisplayed(headerDataSideLabelEquipmentMaster)) {
            common.waitUntilElementToBeVisible(headerDataSideLabelEquipmentMaster);
            common.log("Verifying Equipment Category shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getEquipmentCategory(),
                    equipmentCategoryEquipmentMaster.getAttribute("value"),
                    "Equipment Category in form " + creationOfParentWithChild.getEquipmentCategory());

            common.log("Verifying Description shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Description").get(0),
                    "Description in form " + creationOfParentWithChild.getDiscription());

            common.log("Verifying Valid From shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getValidFrom(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Valid From").get(0),
                    "Valid From in form " + creationOfParentWithChild.getValidFrom());

            common.log("Verifying Valid To shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getValidTo(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Valid To").get(0),
                    "Valid To in form " + creationOfParentWithChild.getValidTo());

            common.log("Verifying Weight shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getWeight(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Weight").get(0),
                    "Weight in form " + creationOfParentWithChild.getWeight());

            common.log("Verifying Size/Dimension shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getSizeAndDimensionEquipmentMaster(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Size / Dimensions").get(0),
                    "Size/Dimension in form " + creationOfParentWithChild.getSizeAndDimensionEquipmentMaster());

            common.log("Verifying Manufacturer shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturer(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Manufacturer").get(0),
                    "Manufacturer in form " + creationOfParentWithChild.getManufacturer());

            common.log("Verifying Manufacturer Country shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(),
                    manufacturerCountryEquipmentMaster.getAttribute("value"),
                    "Manufacturer Country in form " + creationOfParentWithChild.getManufacturer());

            common.log("Verifying Construction Year shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getContructionYear(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Construction Year").get(0),
                    "Construction Year in form " + creationOfParentWithChild.getContructionYear());

            common.log("Verifying Manufacturer Serial Number shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster(),
                    common.findElement(manufacturerSerialNoEquipmentMaster).getAttribute("value"),
                    "Manufacturer Serial Number in form " + creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster());

            common.log("Verifying Manufacturer Part no. shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturerPartNumber(),
                    common.findElement(manufacturerPartNoEquipmentMaster).getAttribute("value"),
                    "Manufacturer Part no. in form " + creationOfParentWithChild.getManufacturerPartNumber());

            common.waitUntilElementToBeVisible(defaultDateChildField);
            String defaultChildDate = defaultDateChildField.getAttribute("value");
            common.log("<b>Default Date Child Field: " + defaultChildDate + "</b>");
            Assert.assertNotNull(defaultChildDate);
        }
        common.log("Click on X button");
        common.jsClick(closeBtn);

        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(10);
        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(20);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.jsClick(processLogTitle);

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, status.equalsIgnoreCase("COMPLETED"));
            common.pause(10);

            common.log("Close View process log page ");
            common.waitUntilElementToBeVisible(closeIconForProcessLog);
            common.jsClick(closeIconForProcessLog);
            common.pause(30);

        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }

    }

    public void verify_Address_Maintainance(SoftAssert softAssert) throws IOException {
        common.pause(30);

        common.log("Search Address Maintenance");
        common.type(searchData, "Address Maintenance");
        common.waitUntilElementToBeVisible(addressMaintenace);
        common.findElementBy(addressMaintenace, "Click on address Maintenance ").click();

//		if (!common.isElementDisplayed(defaultView)) {
//
//			common.waitUntilElementToBeVisible(viewDropDownIcon);
//			common.jsClick(viewDropDownIcon);
//			common.log("Click on view drop down Icon");
//
//			common.pause(50);
//			common.waitUntilElementToBeVisible(defaultViewOption);
//			common.jsClick(defaultViewOption);
//			common.log("Click on Default view option");
//		}

//		common.pause(50);
//		common.waitUntilElementToBeVisible(searchButton);
//		common.type(searchButton, creationOfParentWithChild.getGetAddressRecord());
//		common.pause(50);
//		
//		if(common.isDisplayed(addressMaintenanceId)) {
//			common.pause(35);
//			common.jsClick(addressMaintenanceId);
//		}
//		
//		common.pause(30);
//		//common.waitUntilElementToBeVisible(applyButton);
//		common.jsClick(applyButton);

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(30);
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);

        common.pause(30);
        common.waitUntilElementToBeVisible(buttonAddressMaintenance);
        common.jsClick(buttonAddressMaintenance);

        common.pause(80);
        common.log("Verifying title shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextTitle(), textTitle.getAttribute("value"),
                "Title in form " + creationOfParentWithChild.getTextTitle());

        common.log("Verifying Name shown correct in forms");
        String nameIs = creationOfParentWithChild.getTextName();
        common.log("Name in form is: " + nameIs);
        softAssert.assertEquals(nameIs,
                Common.getColumnData("Workflow8_Address_Maintance", "Name").get(0),
                "Name in form " + creationOfParentWithChild.getTextName());

        common.log("Verifying Name 2 shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextNameTwo(),
                Common.getColumnData("Workflow8_Address_Maintance", "Name 2").get(0),
                "Name 2 in form " + creationOfParentWithChild.getTextNameTwo());

        common.log("Verifying House No. shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextHouseNumber(),
                Common.getColumnData("Workflow8_Address_Maintance", "House No").get(0),
                "House No. in form " + creationOfParentWithChild.getTextHouseNumber());

        common.log("Verifying Street shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextStreet(),
                Common.getColumnData("Workflow8_Address_Maintance", "Street").get(0),
                "Street in form " + creationOfParentWithChild.getTextStreet());

        common.log("Verifying Street 2 shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextStreetTwo(),
                Common.getColumnData("Workflow8_Address_Maintance", "Street 2").get(0),
                "Street 2 in form " + creationOfParentWithChild.getTextStreetTwo());

        common.log("Verifying City shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextCity(),
                Common.getColumnData("Workflow8_Address_Maintance", "City").get(0),
                "City in form " + creationOfParentWithChild.getTextCity());

        common.log("Verifying Country Key shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextCountryKey(), textCountryKey.getAttribute("value"),
                "Country Key in form " + creationOfParentWithChild.getTextCountryKey());

        common.log("Verifying City Postal Code shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextCityPostalCode(),
                Common.getColumnData("Workflow8_Address_Maintance", "City Postal Code").get(0),
                "City Postal Code in form " + creationOfParentWithChild.getTextCityPostalCode());

        common.log("Verifying Email ID shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextEmailId(),
                Common.getColumnData("Workflow8_Address_Maintance", "Email ID").get(0),
                "Email ID in form " + creationOfParentWithChild.getTextEmailId());

        common.log("Verifying Fax Number shown correct in forms");
        softAssert.assertEquals(textFaxNumber.getAttribute("value"),
                Common.getColumnData("Workflow8_Address_Maintance", "Fax Number").get(0),
                "Fax Number in form " + textFaxNumber.getAttribute("value"));

        common.log("Verifying Country Code shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextCityPostalCode(),
                Common.getColumnData("Workflow8_Address_Maintance", "Country Code").get(0),
                "Fax Number in form " + creationOfParentWithChild.getTextCityPostalCode());

        common.log("Verifying Telephone number shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getTextTelephoneNumber(),
                Common.getColumnData("Workflow8_Address_Maintance", "Telephone Number").get(0),
                "Telephone number in form " + creationOfParentWithChild.getTextTelephoneNumber());

        common.log("Click on X button.");
        common.jsClick(closeBtn);
        common.pause(50);

    }

    /**
     * Verify Record under Reviewer
     */
    public void reject_Record_From_Reviewer() throws Exception {

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Go to Inbox");
        common.jsClick(inboxMenu);

        common.pause(30);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Search the record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());

        common.pause(30);
        if (common.isElementDisplayed(actionIconForInboxFirstValue)) {
            common.jsClick(actionIconForInboxFirstValue);
            common.log("Click on first value action icon");
            //common.jsClick(sendForCorrectionToStepButton);

            common.waitUntilElementToBeVisible(approveBtnReviewer);
            common.jsClick(approveBtnReviewer);
            common.pause(30);
            common.waitUntilElementToBeVisible(headerData);

            common.waitUntilElementToBeVisible(defaultDateParentField);
            String defaultParentDate = defaultDateParentField.getAttribute("value");
            common.log("<b>Default Date Parent Field: " + defaultParentDate + "</b>");
            Assert.assertNotNull(defaultParentDate);

            common.waitUntilElementToBeVisible(approveBtnDownArrow);
            common.log("Click on drop down Approve button");
            common.jsClick(approveBtnDownArrow);
            common.waitUntilElementToBeVisible(sendForCorrectionButton);
            common.log("Select send For Correction option");
            common.jsClick(sendForCorrectionButton);
            common.waitUntilElementToBeVisible(sendForCorrectionToStepButton);
            common.findElementBy(sendForCorrectionToStepButton, "Requestor");
            common.log("Selected requestor");

            //Commented this as it is new implementation If only isRejectable is configured, it will be in read-only mode
            //Uncommented again because story reverted
            common.type(sendForCorrectionToStepButton, "Requester");
            common.pause(15);
            common.findElement(sendForCorrectionToStepButton).sendKeys(Keys.DOWN);
            common.findElement(sendForCorrectionToStepButton).sendKeys(Keys.ENTER);

            common.waitUntilElementToBeVisible(enterTextForRejection);
            common.log("Enter text: please review the record");
            common.type(enterTextForRejection, "please review the record");
            common.waitUntilElementToBeVisible(submitButtonRejectionFlow);
            common.log("Click on send for correction");
            common.jsClick(submitButtonRejectionFlow);
            common.pause(40);
        } else {
            common.waitUntilElementToBeVisible(myReqTab);
            common.log("Go to My request tab");
            common.jsClick(myReqTab);

            common.pause(30);
            common.waitUntilElementToBeVisible(searchByRecordNumber);
            common.log("Search the record: " + creationOfParentWithChild.getGetRecordNumber());
            common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());

            common.pause(20);

            common.jsClick(firstIconMyRequestTab);
            common.log("Click on first value action icon");
            //common.jsClick(sendForCorrectionToStepButton);

            common.pause(10);
            common.jsClick(approveBtnReviewer);
            common.pause(30);
            common.waitUntilElementToBeVisible(headerData);

            common.waitUntilElementToBeVisible(defaultDateParentField);
            String defaultParentDate = defaultDateParentField.getAttribute("value");
            common.log("<b>Default Date Parent Field: " + defaultParentDate + "</b>");
            Assert.assertNotNull(defaultParentDate);

            common.waitUntilElementToBeVisible(approveBtnDownArrow);
            common.log("Click on drop down Approve button");
            common.jsClick(approveBtnDownArrow);
            common.waitUntilElementToBeVisible(sendForCorrectionButton);
            common.jsClick(sendForCorrectionButton);
            common.waitUntilElementToBeVisible(sendForCorrectionToStepButton);
            common.log("Select requester");
            common.type(sendForCorrectionToStepButton, "Requester");
            common.pause(15);
            common.findElement(sendForCorrectionToStepButton).sendKeys(Keys.DOWN);
            common.findElement(sendForCorrectionToStepButton).sendKeys(Keys.ENTER);
            common.waitUntilElementToBeVisible(enterTextForRejection);
            common.log("Enter text: please review the record");
            common.type(enterTextForRejection, "please review the record");
            common.waitUntilElementToBeVisible(submitButtonRejectionFlow);
            common.log("Click on send for correction");
            common.jsClick(submitButtonRejectionFlow);
            common.pause(40);
        }

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");
    }

    /**
     * Approve Child Record
     */
    public void approve_Child_Record_From_Initiator() throws Exception {
        common.log("Approve Child Record  from Initiator");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.pause(25);
        common.waitUntilElementToBeVisible(myReqTab);
        common.log("Search My Request");
        common.jsClick(myReqTab);
        common.jsClick(myReqTab);

        common.pause(25);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Search Record Number: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());

        common.pause(40);
//		Actions action = new Actions(driver);
        //action.moveToElement(actionIconForFirstValue).click().perform();
        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.jsClick(firstIconMyRequestTab);
        common.log("Click on first value action icon");
        common.pause(30);

        common.waitUntilElementToBeVisible(approveBtnReviewer);
        common.log("Click on approve button");
        common.jsClick(approveBtnReviewer);

        common.pause(50);
        XSSFSheet sheetAdd = common.getDataFromExcelSheet("WF8_FunctionalLocation");
        common.waitUntilElementToBeVisible(textSizeAndDimension);
        common.fieldClear(textSizeAndDimension, creationOfParentWithChild.getSizeAndDimension());
        common.type(textSizeAndDimension, sheetAdd.getRow(2).getCell(7).getStringCellValue());
        common.pause(5);
        getValueOfTextSizeAndDimensionChanged = common.findElement(textSizeAndDimension).getAttribute("value");
        common.log("Value changed under Size/Dimension " + getValueOfTextSizeAndDimensionChanged);

        common.waitUntilElementToBeVisible(defaultDateParentField);
        String defaultParentDate = defaultDateParentField.getAttribute("value");
        common.log("<b>Default Date Parent Field: " + defaultParentDate + "</b>");
        Assert.assertNotNull(defaultParentDate);

        common.scrollToElement(textManufacturer);
        common.pause(20);
        common.waitUntilElementToBeVisible(textManufacturer);
        // common.fieldClear(textManufacturer, creationOfParentWithChild.getManufacturer());
        textManufacturer.sendKeys(Keys.META, "a");
        textManufacturer.sendKeys(Keys.CONTROL, "a");
        common.pause(5);
        textManufacturer.sendKeys(Keys.DELETE);
        common.pause(10);
        common.type(textManufacturer, sheetAdd.getRow(2).getCell(9).getStringCellValue());
        common.pause(5);
        getValueOfManufacturerChanged = common.findElement(textManufacturer).getAttribute("value");
        common.log("Value changed for Manufacturer: " + getValueOfManufacturerChanged);

        common.pause(30);
        common.waitUntilElementToBeVisible(childRecordApproveInitiator);
        common.jsClick(childRecordApproveInitiator);
        common.log("Click on approve button");
        common.pause(70);

    }

    public void verify_Created_Record_In_Reviewer_Inbox_After_Correction() {
        common.pause(30);
        common.log("Verifying created Record  in Reviewer Inbox");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Click on Home Tab");
        common.jsClick(homeTab);

        common.pause(10);
        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Enter automation number in search record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());

        common.pause(20);
        if (common.isElementDisplayed(actionIconForInboxFirstValue)) {
            common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
            common.jsClick(actionIconForInboxFirstValue);
            common.log("Click on first value action icon");

            common.pause(10);
            common.waitUntilElementToBeVisible(approveBtnReviewer);
            common.jsClick(approveBtnReviewer);
            common.log("Select Approve option");
            common.pause(20);
            common.waitUntilElementToBeVisible(headerData);

            if (autoClaimToggle.isSelected()) {
                common.pause(20);
                common.log("Click on Auto claim toggle");
                common.jsClick(autoClaimToggle);
            }

            common.pause(20);
            common.jsClick(approverButton);
            common.log("Click on Approve button. ");
            common.pause(30);
        } else {
            common.pause(10);
            common.findElementBy(myReqTab, "Click on My Request menu").click();
            common.jsClick(myReqTab);
            common.startTime();
            common.pause(15);
            common.waitUntilElementToBeVisible(searchBoxInboxMenu);

            common.findElementBy(searchBoxInboxMenu, "Search new created record: " + creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
            common.pause(10);
            common.endTime("inbox records");
            common.waitUntilElementToBeVisible(firstIconMyRequestTab);

            common.log("Click on action menu for first row");
            common.findElement(firstIconMyRequestTab).click();

            common.log("Click on approve");
            common.waitUntilElementToBeVisible(approveBtn);
            common.jsClick(approveBtn);
            common.pause(5);

            common.waitUntilElementToBeVisible(headerData);
            common.findElementBy(headerData, "Verify Header data appear");
            common.waitForLoad(driver);

            if (common.isElementDisplayed(generalItemCatGroupInput)) {
                common.waitUntilElementToBeVisible(generalItemCatGroupInput);
                common.jsClick(generalItemCatGroupInput);
                common.pause(5);
                common.log("Enter value in General Item Category Group: 0004 -- Make to order/Assem.");
                common.type(generalItemCatGroupInput, "0004");
                common.pause(5);
                common.waitUntilElementToBeVisible(dropValue1);
                common.findElement(generalItemCatGroupInput).sendKeys(Keys.DOWN);
                common.findElement(generalItemCatGroupInput).sendKeys(Keys.ENTER);
                common.pause(10);
            }
//        common.waitUntilElementToBeVisible(enabledMaterialConfigured);
//        common.findElementBy(enabledMaterialConfigured, "Verify enabled material is configurable checkbox");

            common.waitUntilElementToBeVisible(approveButton);
            common.log("Click on Approve");
            common.jsClick(approveButton);
            common.pause(30);
        }

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("verified data tab");

    }

    public void verify_Created_Record_In_approver_Inbox(SoftAssert softAssert) throws Exception {
        common.pause(30);
        common.log("Verifying created Record  in approver Inbox");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Click on Home Tab");
        common.jsClick(homeTab);

        common.pause(30);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox");

        common.pause(30);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.log("Enter record number in search: " + creationOfParentWithChild.getGetRecordNumber());

//		common.pause(50);
//		common.waitUntilElementToBeVisible(actionIconForFirstValue);
//		common.jsClick(actionIconForFirstValue);
//		common.log("Click on first value action icon");
//
//		common.pause(50);
//		common.waitUntilElementToBeVisible(viewPLog);
//		common.findElementBy(viewPLog, "Select view process log option").click();
//		common.waitUntilElementToBeVisible(closeIconForProcessLog);
//
//		common.pause(50);
//		common.log("Click on view change");
//		common.jsClick(viewChangesRequestor);
//
//		common.pause(50);
//		common.waitUntilElementToBeVisible(headerData);
//		Boolean header = common.findElement(headerData).isDisplayed();
//		common.log("Title is Header data :  >>" + header);
//
//		common.pause(90);
//		common.log("Verifying discription in forms before");
//		ArrayList<String> getDiscription = Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", "Description");
//		softAssert.assertEquals(common.findElement(descriptionBefore).getText(),getDiscription.get(0),
//				"Before Discription in form " + common.findElement(descriptionBefore).getText());
//
//		common.log("Before Description was:"+ common.findElement(descriptionBefore).getText());
//
//		common.log("Verifying Discription in forms after");
//		softAssert.assertEquals(getDiscription.get(1),
//				common.findElement(descriptionAfter).getText(),
//				"Discription in form " + descriptionAfter.getText());
//
//		common.log("After Discription was:"+ common.findElement(descriptionAfter).getText());
//
//		common.log("Verifying Valid From shown correct in forms before");
//		ArrayList<String> getValidFrom = Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", "Valid From");
//		softAssert.assertEquals(common.findElement(validFromBefore).getText(),
//				getValidFrom.get(0),
//				"Before Valid from in form " + common.findElement(validFromBefore).getText());
//
//		common.log("Verifying Valid From shown correct in forms after");
//		softAssert.assertEquals(getValidFrom.get(1),
//				common.findElement(validToAfter).getText(),
//				"After Manufacturer in form " + common.findElement(validToAfter).getText());
//
//		common.log("After Valid from was:"+ common.findElement(validToAfter).getText());
//
//		common.log("Verifying manufacturer country shown correct in forms before");
//		ArrayList<String> getManufacturerCountry = Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", " Manufacture Country");
//		softAssert.assertEquals(common.findElement(manufacturerCountryBefore).getText(),getManufacturerCountry.get(0),
//				"Before manufacturer country in form " + common.findElement(manufacturerCountryBefore).getText());
//
//		common.log("Verifying manufacturer country  shown correct in forms after");
//		softAssert.assertEquals(getManufacturerCountry.get(1),
//				common.findElement(manufacturerCountryAfter).getText(),
//				"After manufacturer country in form " + common.findElement(manufacturerCountryAfter).getText());
//
//		common.log("After manufacturer country was:"+ common.findElement(manufacturerCountryAfter).getText());
//
//		common.log("Verifying construction year shown correct in forms before");
//		ArrayList<String> geConstructionYear= Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", "Construction Year");
//		softAssert.assertEquals(common.findElement(constructionYearBefore).getText(),geConstructionYear.get(0),
//				"Before construction year in form " + common.findElement(constructionYearBefore).getText());
//
//		common.log("Verifying construction yearshown correct in forms after");
//		softAssert.assertEquals(geConstructionYear.get(1),
//				common.findElement(constructionYearAfter).getText(),
//				"After construction year in form " + common.findElement(constructionYearAfter).getText());
//
//		common.log("After construction year was:"+ common.findElement(constructionYearAfter).getText());
//
//		common.log("Close View change page ");
//		common.jsClick(closeIcoForViewChange);

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
        common.jsClick(actionIconForInboxFirstValue);
        common.log("Click on first value action icon");

        if (!common.isElementDisplayed(defaultView)) {
            common.waitUntilElementToBeVisible(approveBtnReviewer);
            common.log("Click on approve button");
            common.jsClick(approveBtnReviewer);
        }
        common.pause(50);

        common.log("Click on Approve button");
        common.jsClick(approverButton);
        common.pause(50);
    }

    public void edit_equipmentMaster_ChildDataSet() throws IOException {
        common.waitForElementToBeClickable(driver, homeTab, 40);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(30);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(searchData);
        common.log("Search Functional Location");
        common.type(searchData, "Functional Location");
        common.pause(5);

        common.waitUntilElementToBeVisible(buttonCreateFunctionLocation);
        common.jsClick(buttonCreateFunctionLocation);
        common.log("Click on Create Function Location");
        common.pause(20);

//		if (!common.isElementDisplayed(defaultView)) {
//			common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
//			common.pause(10);
//			common.waitForElementToBeClickable(driver, defaultViewOption, 250);
//			common.findElementBy(defaultViewOption, "Click on Default view option").click();
//		}
        common.refreshPage();
        common.pause(20);
        common.refreshPage();
        common.pause(20);
        common.refreshPage();
        common.pause(20);

        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitUntilElementToBeVisible(searchButton);
        common.log("Search the record: " + creationOfParentWithChild.getGetRecordNumber());
        common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);

        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");
        common.pause(5);

        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.log("Click on edit option");
        common.jsClick(editOption);

        common.waitUntilElementToBeVisible(buttonCreateFunctionalLocation);
        common.jsClick(buttonCreateFunctionalLocation);
        common.log("Click on Create Functional Flow");

//		common.waitForElementToBeClickable(driver, equipmentMaster0Tab, 50);
//		common.findElement(equipmentMaster0Tab).click();

        common.pause(100);
        if (common.isElementDisplayed(headerDataSideLabelEquipmentMaster)) {
            common.waitUntilElementToBeVisible(headerDataSideLabelEquipmentMaster);
            sideHeaderText = headerDataSideLabelEquipmentMaster.getText().replace("-", "").trim();
            common.log("Side Header Text selected is: " + sideHeaderText);

            common.pause(50);
            ArrayList<String> getDiscription = Common.getColumnData("Workflow8_EquipmentMaster", "Description");
            common.fieldClear(descriptionEquipmentMaster, creationOfParentWithChild.getDiscription());
            common.pause(2);
            common.type(descriptionEquipmentMaster, getDiscription.get(1));
            common.log("Edited Description " + getDiscription.get(1));
            creationOfParentWithChild
                    .setDiscription(common.findElement(descriptionEquipmentMaster).getAttribute("value"));

            ArrayList<String> getValidFrom = Common.getColumnData("Workflow8_EquipmentMaster", "Valid From");
            common.fieldClear(validFromInputEquipmentMaster, creationOfParentWithChild.getValidFrom());
            common.pause(2);
            common.type(validFromInputEquipmentMaster, getValidFrom.get(1));
            common.log("Edited Input " + getValidFrom.get(1));
            creationOfParentWithChild
                    .setValidFrom(common.findElement(validFromInputEquipmentMaster).getAttribute("value"));

            ArrayList<String> getManufacturerCountry = Common.getColumnData("Workflow8_EquipmentMaster", " Manufacture Country");
            common.fieldClear(manufacturerCountryEquipmentMaster, creationOfParentWithChild.getManufactureCountry());
            common.pause(2);
            common.type(manufacturerCountryEquipmentMaster, getManufacturerCountry.get(1));
            common.pause(15);
            common.findElement(manufacturerCountryEquipmentMaster).sendKeys(Keys.DOWN);
            common.findElement(manufacturerCountryEquipmentMaster).sendKeys(Keys.ENTER);
            common.log("Edited Manufacturer country " + common.findElement(manufacturerCountryEquipmentMaster).getAttribute("value"));
            creationOfParentWithChild
                    .setManufacturerCountry(common.findElement(manufacturerCountryEquipmentMaster).getAttribute("value"));

            ArrayList<String> geConstructionYear = Common.getColumnData("Workflow8_EquipmentMaster", "Construction Year");
            common.fieldClear(constructionYearEquipmentMaster, creationOfParentWithChild.getConstructionYear());
            common.pause(2);
            common.type(constructionYearEquipmentMaster, geConstructionYear.get(1));
            common.log("Edited Construction Year " + geConstructionYear.get(1));
            creationOfParentWithChild
                    .setConstructionYear(common.findElement(constructionYearEquipmentMaster).getAttribute("value"));
        }
        common.waitForElementToBeClickable(driver, uSaveBtn, 50);
        common.jsClick(uSaveBtn);
        common.log("Click on save button");
    }


    public void verify_data_in_equipment_master(SoftAssert softAssert) throws IOException {
        common.refreshPage();
        common.pause(25);
//		if (common.isElementDisplayed(unexpectedAlert)) {
//			common.refreshPage();
//			common.pause(25);
//		}
//
//		if (common.isElementDisplayed(searchClose)) {
//			common.jsClick(searchClose);
//		}
//
//		common.waitForElementToBeClickable(driver, diw, 250);
//		common.jsClick(diw);
//
//		common.waitUntilElementToBeVisible(dataTab);
//		common.findElementBy(dataTab, "Click on Data tab").click();
//		common.pause(10);
//		common.jsClick(dataTab);
//
//		common.log("Click on Equipment master from left nav");
//		common.waitUntilElementToBeVisible(search);
//		common.pause(30);
//
//		common.type(search, "Equipment Master");
//		common.waitUntilElementToBeVisible(selectEquipmentMaster);
//		common.findElement(selectEquipmentMaster).click();
//		common.pause(30);
//
////		if (!common.isElementDisplayed(defaultView)) {
////			common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
////			common.pause(10);
////			common.waitUntilElementToBeVisible(defaultViewOption);
////			common.findElementBy(defaultViewOption, "Click on Default view option").click();
////			common.pause(15);
////		}
//
//		common.waitForElementToBeClickable(driver, searchButton, 50);
//		common.log("Record number is: "+sideHeaderText);
//		common.type(searchButton, sideHeaderText);
//
//		common.waitForElementToBeClickable(driver, apply, 50);
//		common.jsClick(apply);
//
        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary button.");

        common.waitForElementToBeClickable(driver, buttonCreateFunctionalLocation, 250);
        common.jsClick(buttonCreateFunctionalLocation);

        common.pause(80);
        common.log("Verifying Description shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                Common.getColumnData("Workflow8_EquipmentMaster", "Description").get(1),
                "Description in form " + creationOfParentWithChild.getDiscription());

        common.log("Verifying Valid From shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getValidFrom(),
                Common.getColumnData("Workflow8_EquipmentMaster", "Valid From").get(1),
                "Valid From in form " + creationOfParentWithChild.getValidFrom());

        common.log("Verifying Manufacturer Country shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(),
                manufacturerCountryEquipmentMaster.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturer());

        common.log("Verifying Construction Year shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getContructionYear(),
                Common.getColumnData("Workflow8_EquipmentMaster", "Construction Year").get(1),
                "Construction Year in form " + creationOfParentWithChild.getContructionYear());

        common.log("Verifying Manufacturer Serial Number shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster(),
                common.findElement(manufacturerSerialNoEquipmentMaster).getAttribute("value"),
                "Manufacturer Serial Number in form " + creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster());

//			common.log("Verifying Manufacturer Part no. shown correct in forms");
//			softAssert.assertEquals(creationOfParentWithChild.getManufacturerPartNumber(),
//					common.findElement(manufacturerPartNoEquipmentMaster).getAttribute("value"),
//					"Manufacturer Part no. in form " + creationOfParentWithChild.getManufacturerPartNumber());

        common.log("Click on X icon");
        common.jsClick(closeBtn);
    }

    public void verify_edited_record_in_viewprocesslog(SoftAssert softAssert) throws IOException {
        common.pause(250);
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(50);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(searchData);
        common.log("Search Functional Location");
        common.type(searchData, "Functional Location");

        common.waitUntilElementToBeVisible(buttonCreateFunctionLocation);
        common.jsClick(buttonCreateFunctionLocation);
        common.log("Click on Create Function Location");

        common.pause(50);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);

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

            common.jsClick(processLogTitle);

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            //assertEquals(status, "COMPLETED");
            softAssert.assertEquals(status, status.equalsIgnoreCase("COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);

            common.pause(90);
            common.log("Verifying discription in forms before");
            ArrayList<String> getDiscription = Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", "Description");
            softAssert.assertEquals(common.findElement(descriptionBefore).getText(), getDiscription.get(0),
                    "Before Discription in form " + common.findElement(descriptionBefore).getText());

            common.log("Before Description was:" + common.findElement(descriptionBefore).getText());

            common.log("Verifying Discription in forms after");
            softAssert.assertEquals(getDiscription.get(1),
                    common.findElement(descriptionAfter).getText(),
                    "Discription in form " + descriptionAfter.getText());

            common.log("After Discription was:" + common.findElement(descriptionAfter).getText());

            common.log("Verifying Valid From shown correct in forms before");
            ArrayList<String> getValidFrom = Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", "Valid From");
            softAssert.assertEquals(common.findElement(validFromBefore).getText(),
                    getValidFrom.get(0),
                    "Before Valid from in form " + common.findElement(validFromBefore).getText());

            common.log("Verifying Valid From shown correct in forms after");
            softAssert.assertEquals(getValidFrom.get(1),
                    common.findElement(validToAfter).getText(),
                    "After Manufacturer in form " + common.findElement(validToAfter).getText());

            common.log("After Valid from was:" + common.findElement(validToAfter).getText());

            common.log("Verifying manufacturer country shown correct in forms before");
            ArrayList<String> getManufacturerCountry = Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", " Manufacture Country");
            softAssert.assertEquals(common.findElement(manufacturerCountryBefore).getText(), getManufacturerCountry.get(0),
                    "Before manufacturer country in form " + common.findElement(manufacturerCountryBefore).getText());

            common.log("Verifying manufacturer country  shown correct in forms after");
            softAssert.assertEquals(getManufacturerCountry.get(1),
                    common.findElement(manufacturerCountryAfter).getText(),
                    "After manufacturer country in form " + common.findElement(manufacturerCountryAfter).getText());

            common.log("After manufacturer country was:" + common.findElement(manufacturerCountryAfter).getText());

            common.log("Verifying construction year shown correct in forms before");
            ArrayList<String> geConstructionYear = Common.getColumnDataComponentTestData("Workflow8_EquipmentMaster", "Construction Year");
            softAssert.assertEquals(common.findElement(constructionYearBefore).getText(), geConstructionYear.get(0),
                    "Before construction year in form " + common.findElement(constructionYearBefore).getText());

            common.log("Verifying construction yearshown correct in forms after");
            softAssert.assertEquals(geConstructionYear.get(1),
                    common.findElement(constructionYearAfter).getText(),
                    "After construction year in form " + common.findElement(constructionYearAfter).getText());

            common.log("After construction year was:" + common.findElement(constructionYearAfter).getText());

            common.waitUntilElementToBeVisible(closeIcoForViewChange);
            common.jsClick(closeIcoForViewChange);
            common.log("Select view process log option");

            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(20);

        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            common.pause(10);
        }
    }

    public void verify_approve_button_from_approver() {
        common.pause(150);
        common.log("Verifying created Record  in Reviewer Inbox");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Click on Home Tab");
        common.jsClick(homeTab);

        common.pause(50);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox");

        common.pause(50);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.log("Enter record number in search: " + creationOfParentWithChild.getGetRecordNumber());

        common.pause(50);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        if (!common.isElementDisplayed(defaultView)) {
            common.waitUntilElementToBeVisible(approveBtnReviewer);
            common.log("Click on approve button");
            common.jsClick(approveBtnReviewer);
        }

        common.pause(50);
        common.log("Click on Approve button");
        common.jsClick(approverButton);
        common.pause(90);
    }

    public void verify_functional_location_after_approver_approve_after_edit(SoftAssert softAssert) throws IOException {
        common.pause(30);

        XSSFSheet sheetAdd = common.getDataFromExcelSheet("WF8_FunctionalLocation");

        common.log("Verifying Functional Location Label is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getFunctionalLocation(),
                Common.getColumnData("WF8_FunctionalLocation", "Functional Location Label").get(0),
                "Functional Location in form " + creationOfParentWithChild.getFunctionalLocation());

        common.log("Verifying Edit Mask is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEditMask(),
                Common.getColumnData("WF8_FunctionalLocation", "Edit Mask").get(0),
                "Edit Mask in form " + creationOfParentWithChild.getEditMask());

        common.pause(25);
        common.log("Verifying Labelling System is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLabellingSystem(), textLabellingSystem.getAttribute("value"),
                "Labelling System in form " + creationOfParentWithChild.getLabellingSystem());

        common.log("Verifying Structure Indicator is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getStructureIndicator(), textStructureIndicator.getAttribute("value"),
                "Structure Indicator in form " + creationOfParentWithChild.getStructureIndicator());

        common.log("Verifying Category is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCategory(), textCategory.getAttribute("value"),
                "Category in form " + creationOfParentWithChild.getCategory());

        common.log("Verifying Description is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                Common.getColumnData("WF8_FunctionalLocation", "Description").get(0),
                "Description in form " + creationOfParentWithChild.getDiscription());

        common.log("Verifying User Status is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getUserStatus(), textUserStatus.getAttribute("value"),
                "User status in form " + creationOfParentWithChild.getUserStatus());

        common.log("Verifying Size / Dimensions is shown correct in forms");
        softAssert.assertEquals(getValueOfTextSizeAndDimensionChanged, sheetAdd.getRow(2).getCell(7).getStringCellValue(),
                "Size / Dimensions in form " + getValueOfTextSizeAndDimensionChanged);

        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.log("Verifying Date is shown correct in forms");
        softAssert.assertEquals(selectDate.getAttribute("value"), timeStamp,
                "Date shown in Form is " + selectDate.getAttribute("value"));

        common.log("Verifying Manufacturer is shown correct in forms");
        softAssert.assertEquals(getValueOfManufacturerChanged, sheetAdd.getRow(2).getCell(9).getStringCellValue(),
                "Manufacturer in form " + getValueOfManufacturerChanged);

        common.log("Verifying Manufacturer Country is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(), textManufacturerCountry.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Model Number is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getModelNumber(), textModelNumber.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Construction Year is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getConstructionYear(),
                Common.getColumnData("WF8_FunctionalLocation", "Construction Year").get(0),
                "Construction Year in form " + creationOfParentWithChild.getConstructionYear());

        common.log("Verifying Manufacturer serial no. shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerSerialNumber(),
                textManufacturingSerialNumber.getAttribute("value"),
                "Manufacturer serial no. in form " + creationOfParentWithChild.getManufacturerSerialNumber());

        common.log("Verifying Maintenance Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getMaintenancePlant(), textMaintanancePlant.getAttribute("value"),
                "Maintenance Plant in form " + creationOfParentWithChild.getMaintenancePlant());

        common.log("Verifying Location shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLocation(), textLocation.getAttribute("value"),
                "Location in form " + creationOfParentWithChild.getLocation());

        common.log("Verifying Plant section shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlantSection(), textPlantSection.getAttribute("value"),
                "Plant section in form " + creationOfParentWithChild.getPlantSection());

        common.log("Verifying ABC Indicator shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getaBCIndicator(), textABCIndicator.getAttribute("value"),
                "ABC Indicator in form " + creationOfParentWithChild.getaBCIndicator());

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(), textSortField.getAttribute("value"),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.pause(15);
        String addressVaue = plusIconAddressRecord.getAttribute("value");
        creationOfParentWithChild.setGetAddressRecord(addressVaue);

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(),
                Common.getColumnData("WF8_FunctionalLocation", "Sort Field").get(0),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.log("Verifying Company Code shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCompanyCode(), textCompanyCode.getAttribute("value"),
                "Company Code in form " + creationOfParentWithChild.getCompanyCode());

        common.log("Verifying Business Area shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getBusinessArea(), textBusinessArea.getAttribute("value"),
                "Business Area in form " + creationOfParentWithChild.getBusinessArea());

        common.log("Verifying Cost Center shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCostCenter(), textCostCenter.getAttribute("value"),
                "Cost Center in form " + creationOfParentWithChild.getCostCenter());

        common.log("Verifying Planning Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlanningPlant(), textPlanningPlant.getAttribute("value"),
                "Planning Plant in form " + creationOfParentWithChild.getPlanningPlant());

        common.log("Verifying Planner Group shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlannerGroup(), textPlanningGroup.getAttribute("value"),
                "Planner Group in form " + creationOfParentWithChild.getPlannerGroup());

        common.log("Verifying Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEquipmentInstallationAllowed(),
                textEquipmentInstallationAllowed.getAttribute("value"), "Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getEquipmentInstallationAllowed());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        // Equipment Master Verification

        common.pause(30);
        common.waitUntilElementToBeVisible(equipmentMaster0Tab);
        common.findElement(equipmentMaster0Tab).click();

        common.pause(70);
        if (common.isElementDisplayed(headerDataSideLabelEquipmentMaster)) {
            common.waitUntilElementToBeVisible(headerDataSideLabelEquipmentMaster);
            common.log("Verifying Equipment Category shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getEquipmentCategory(),
                    equipmentCategoryEquipmentMaster.getAttribute("value"),
                    "Equipment Category in form " + creationOfParentWithChild.getEquipmentCategory());

            common.log("Verifying Description shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Description").get(1),
                    "Description in form " + creationOfParentWithChild.getDiscription());

            common.log("Verifying Valid From shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getValidFrom(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Valid From").get(1),
                    "Valid From in form " + creationOfParentWithChild.getValidFrom());

            common.log("Verifying Valid To shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getValidTo(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Valid To").get(0),
                    "Valid To in form " + creationOfParentWithChild.getValidTo());

            common.log("Verifying Weight shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getWeight(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Weight").get(0),
                    "Weight in form " + creationOfParentWithChild.getWeight());

            common.log("Verifying Size/Dimension shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getSizeDimension(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Size / Dimensions").get(0),
                    "Size/Dimension in form " + creationOfParentWithChild.getSizeDimension());

            common.log("Verifying Manufacturer shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturer(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Manufacturer").get(0),
                    "Manufacturer in form " + creationOfParentWithChild.getManufacturer());

            common.log("Verifying Manufacturer Country shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(),
                    manufacturerCountryEquipmentMaster.getAttribute("value"),
                    "Manufacturer Country in form " + creationOfParentWithChild.getManufacturer());

            common.log("Verifying Construction Year shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getContructionYear(),
                    Common.getColumnData("Workflow8_EquipmentMaster", "Construction Year").get(1),
                    "Construction Year in form " + creationOfParentWithChild.getContructionYear());

            common.log("Verifying Manufacturer Serial Number shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster(),
                    common.findElement(manufacturerSerialNoEquipmentMaster).getAttribute("value"),
                    "Manufacturer Serial Number in form " + creationOfParentWithChild.getGetManufacturerSerialNumberEquipmentMaster());

            common.log("Verifying Manufacturer Part no. shown correct in forms");
            softAssert.assertEquals(creationOfParentWithChild.getManufacturerPartNumber(),
                    common.findElement(manufacturerPartNoEquipmentMaster).getAttribute("value"),
                    "Manufacturer Part no. in form " + creationOfParentWithChild.getManufacturerPartNumber());
        }
        common.log("Click on X button");
        common.jsClick(closeBtn);

        common.pause(30);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(30);
        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(40);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, status.equalsIgnoreCase("COMPLETED"));
            common.pause(30);

            common.log("Click on X button");
            common.jsClick(closeBtn);
            common.pause(5);

        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }

    }

    public void verify_Created_Record_In_approver_InboxIsCorrect(SoftAssert softAssert) throws Exception {
        common.pause(10);
        common.log("Verifying created Record  in Approver Inbox");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Click on Home Tab");
        common.jsClick(homeTab);

        common.pause(10);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox");

        common.pause(10);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.log("Enter record number in search: " + creationOfParentWithChild.getGetRecordNumber());

        common.pause(40);
        if (common.isElementDisplayed(actionIconForInboxFirstValue)) {
            common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
            common.jsClick(actionIconForInboxFirstValue);
            common.log("Click on first value action icon");
        } else {
            common.pause(10);
            common.findElementBy(myReqTab, "Click on My Request menu").click();
            common.jsClick(myReqTab);
            common.startTime();
            common.pause(15);
            common.waitUntilElementToBeVisible(searchBoxInboxMenu);

            common.findElementBy(searchBoxInboxMenu, "Search new created record: " + creationOfParentWithChild.getGetRecordNumber()).sendKeys(creationOfParentWithChild.getGetRecordNumber());
            common.pause(10);
            common.endTime("inbox records");
            common.waitUntilElementToBeVisible(firstIconMyRequestTab);

            common.log("Click on action menu for first row");
            common.jsClick(firstIconMyRequestTab);

        }

        common.pause(30);
        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.pause(30);
        common.log("Click on view change");
        common.jsClick(viewChangesRequestor);

        common.pause(30);
        common.waitUntilElementToBeVisible(headerData);
        Boolean header = common.findElement(headerData).isDisplayed();
        common.log("Title is Header data :  >>" + header);

        common.pause(50);
        common.log("Verifying Size/Dimension shown correct in forms before");
        ArrayList<String> getTextSizeAndDimension = Common.getColumnData("WF8_FunctionalLocation", "Size / Dimensions");
        softAssert.assertEquals(common.findElement(sizeDemensionBefore).getText(), getTextSizeAndDimension.get(0),
                "Before Size/Dimension in form " + common.findElement(sizeDemensionBefore).getText());

        common.log("Before Size/Dimension was:" + common.findElement(sizeDemensionBefore).getText());

        common.log("Verifying Size/Dimension shown correct in forms after");
        softAssert.assertEquals(creationOfParentWithChild.getSizeDimension(),
                common.findElement(sizeDemensionAfter).getText(),
                "Size/Dimension in form " + creationOfParentWithChild.getSizeDimension());

        common.log("After Size/Dimension was:" + common.findElement(sizeDemensionAfter).getText());

        common.log("Verifying Manufacturer shown correct in forms before: " + manufacturerBefore.getText());
        ArrayList<String> getTextManufacturer = Common.getColumnData("WF8_FunctionalLocation", "Manufacturer");
        softAssert.assertEquals(common.findElement(manufacturerBefore).getText(),
                getTextManufacturer.get(0),
                "Before Manufacturer in form " + common.findElement(manufacturerBefore).getText());

        common.log("Verifying Manufacturer shown correct in forms after: " + manufacturerAfter.getText());
        softAssert.assertEquals(creationOfParentWithChild.getManufacturer(),
                common.findElement(manufacturerAfter).getText(),
                "After Manufacturer in form " + common.findElement(manufacturerAfter).getText());

        //     common.log("After Size/Dimension was:" + common.findElement(manufacturerAfter).getText());

        common.log("Close View change page ");
        common.jsClick(closeIcoForViewChange);
        common.pause(10);
        common.log("Close process log page");
        common.jsClick(closeIconForProcessLog);

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
        common.jsClick(actionIconForInboxFirstValue);
        common.log("Click on first value action icon");

//        if (!common.isElementDisplayed(defaultView)) {
        common.waitUntilElementToBeVisible(approveBtnReviewer);
        common.log("Click on approve button");
        common.jsClick(approveBtnReviewer);
//        }
        common.waitUntilElementToBeVisible(headerData);

        common.waitUntilElementToBeVisible(defaultDateParentField);
        String defaultParentDate = defaultDateParentField.getAttribute("value");
        common.log("<b>Default Date Parent Field: " + defaultParentDate + "</b>");
        Assert.assertNotNull(defaultParentDate);

        common.log("Click on Approve button");
        common.jsClick(approverButton);
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");

    }

    public void create_functionalLocation_related_data_set(boolean ChildDataset) throws IOException {
        XSSFSheet sheet = common.getDataFromExcelSheet("WF8_FunctionalLocation");
        common.pause(70);
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        long dataPage = System.currentTimeMillis();
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(20);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        long dataPageLoad = System.currentTimeMillis();
        long totalTimeDataPageLoad = dataPageLoad - dataPage;

        System.out.println("Total Time for data tab load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeDataPageLoad) + " .");

        common.waitUntilElementToBeVisible(searchData);

        common.log("Search Functional Location");
        common.type(searchData, "Functional Location");
        common.waitUntilElementToBeVisible(buttonCreateFunctionLocation);
        common.jsClick(buttonCreateFunctionLocation);
        common.log("Click on Create Function Location");

        long newRecordPage = System.currentTimeMillis();
        common.waitUntilElementToBeVisible(buttonNewRecord);
        common.jsClick(buttonNewRecord);
        common.log("Click on New Record Button");
        long newRecordPageLoad = System.currentTimeMillis();
        long totalTimeNewRecordPageLoad = newRecordPageLoad - newRecordPage;

        System.out.println("Total Time for New Record to load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeNewRecordPageLoad) + " .");

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonCreateFunctionalLocation);
        common.findElementBy(buttonCreateFunctionalLocation, "Click on Create Functional Location").click();
        long newFLPage = System.currentTimeMillis();

        common.waitUntilElementToBeVisible(textLabellingSystem);
        ArrayList<String> gettextLabellingSystem = Common.getColumnData("WF8_FunctionalLocation", "Labelling System");
        common.findElement(textLabellingSystem).sendKeys(gettextLabellingSystem.get(0));
        common.findElementBy(textLabellingSystem, "Selected text Labelling field").click();
        common.jsClick(textLabellingSystem);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        String getValueOfLabellingSystem = common.findElement(textLabellingSystem).getAttribute("value");
        creationOfParentWithChild.setLabellingSystem(getValueOfLabellingSystem);
        common.log("Value under Labelling System " + getValueOfLabellingSystem);

        common.waitUntilElementToBeVisible(enterAutomationNumber);
        common.findElement(enterAutomationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(enterAutomationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

//		if(ChildDataset){
        common.pause(3);
        common.log("Click to plus Icon for Superior Functional Location");
        common.jsClick(SupClickPlusButton);
        long newAddressPage = System.currentTimeMillis();

//		}else{
//			common.log("Click on Functional location 1 tab");
//			common.waitForElementToBeClickable(driver, functionalLocationOne, 250);
//			common.jsClick(functionalLocationOne);
//
//			common.log("Click on create new button");
//			common.waitUntilElementToBeVisible(createNewButtonEquipmentMaster);
//			common.jsClick(createNewButtonEquipmentMaster);
//		}

        common.pause(10);
        common.waitUntilElementToBeVisible(textFunctionalLocationLabel);
        ArrayList<String> getFunctionalLocation = Common.getColumnData("WF8_FunctionalLocation",
                "Functional Location Label");
        long newFLPageLoad = System.currentTimeMillis();
        long totalTimeFLPageLoad = newFLPageLoad - newFLPage;
        System.out.println("Total Time for redirect to load Functional Location Label in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFLPageLoad) + " .");
        creationOfParentWithChild.setFunctionalLocation(getFunctionalLocation.get(0));
        common.findElement(textFunctionalLocationLabel).sendKeys(creationOfParentWithChild.getFunctionalLocation());
        common.log("Get Functional Location Label: " + getFunctionalLocation.get(0));
        String getValueOfFunctionalLocation = common.findElement(textFunctionalLocationLabel).getAttribute("value");
        common.log("Value under Functional Location Label " + getValueOfFunctionalLocation);

        common.waitUntilElementToBeVisible(textEditMask);
        ArrayList<String> getEditMask = Common.getColumnData("WF8_FunctionalLocation", "Edit Mask");
        creationOfParentWithChild.setEditMask(getEditMask.get(0));
        common.findElement(textEditMask).sendKeys(creationOfParentWithChild.getEditMask());
        common.pause(15);
        common.findElement(textEditMask).sendKeys(Keys.DOWN);
        common.findElement(textEditMask).sendKeys(Keys.ENTER);
        String getValueOfEditMask = common.findElement(textEditMask).getAttribute("value");
        common.log("Value under Edit Mask " + getValueOfEditMask);

        common.waitUntilElementToBeVisible(textLabellingSystem);
        ArrayList<String> gettextLabellingSystemIs = Common.getColumnData("WF8_FunctionalLocation", "Labelling System");
        common.type(textLabellingSystem, gettextLabellingSystemIs.get(0));
        common.log("Selected text Labelling field");
        common.pause(15);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        String getValueOfLabellingSystemIs = common.findElement(textLabellingSystem).getAttribute("value");
        creationOfParentWithChild.setLabellingSystem(getValueOfLabellingSystemIs);
        common.log("Value under Labelling System " + getValueOfLabellingSystemIs);

        common.waitUntilElementToBeVisible(textStructureIndicator);
        common.jsClick(textStructureIndicator);
        ArrayList<String> getTextStructureIndicator = Common.getColumnData("WF8_FunctionalLocation",
                "Structure Indicator");
        common.findElement(textStructureIndicator).sendKeys(getTextStructureIndicator.get(0));
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        String getValueOfStructureIndicator = common.findElement(textStructureIndicator).getAttribute("value");
        creationOfParentWithChild.setStructureIndicator(getValueOfStructureIndicator);
        common.log("Value under Structure Indicator " + creationOfParentWithChild.getStructureIndicator());

        common.findElement(textCategory).click();
        common.waitUntilElementToBeVisible(textCategory);
        ArrayList<String> getTextCategory = Common.getColumnData("WF8_FunctionalLocation", "Category");
        common.findElement(textCategory).sendKeys(getTextCategory.get(0));
        common.findElementBy(textCategory, "Selected Category").click();
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        String getValueOfTextCategory = common.findElement(textCategory).getAttribute("value");
        creationOfParentWithChild.setCategory(getValueOfTextCategory);
        common.log("Value under Category " + getValueOfTextCategory);

        common.waitUntilElementToBeVisible(textDiscription);
        ArrayList<String> getTextDiscription = Common.getColumnData("WF8_FunctionalLocation", "Description");
        common.fieldClear(textDiscription, sheet.getRow(1).getCell(4).getStringCellValue());
        common.pause(15);
        common.findElement(textDiscription).sendKeys(getTextDiscription.get(0));
        common.findElement(textDiscription).sendKeys("This is Test Data" + common.generateRandomNumber(2));
        String getValueOfTextDiscription = common.findElement(textDiscription).getAttribute("value");
        creationOfParentWithChild.setDiscription(getValueOfTextDiscription);
        common.log("Value under Description " + getValueOfTextDiscription);

        common.findElement(textUserStatus).click();
        common.waitUntilElementToBeVisible(textUserStatus);
        ArrayList<String> getTextUserStatus = Common.getColumnData("WF8_FunctionalLocation", "User status");
        common.findElement(textUserStatus).sendKeys(getTextUserStatus.get(0));
        common.findElementBy(textUserStatus, "Selected User Status").click();
        common.pause(15);
        common.findElement(textUserStatus).sendKeys(Keys.DOWN);
        common.findElement(textUserStatus).sendKeys(Keys.ENTER);
        String getValueOfTextUserStatus = common.findElement(textUserStatus).getAttribute("value");
        creationOfParentWithChild.setUserStatus(getValueOfTextUserStatus);
        common.log("Value under User Status " + getValueOfTextUserStatus);

        common.waitUntilElementToBeVisible(textSizeAndDimension);
        ArrayList<String> getTextSizeAndDimension = Common.getColumnData("WF8_FunctionalLocation", "Size / Dimensions");
        creationOfParentWithChild.setSizeAndDimension(getTextSizeAndDimension.get(0));
        common.findElement(textSizeAndDimension).sendKeys(creationOfParentWithChild.getSizeAndDimension());
        String getValueOfTextSizeAndDimension = common.findElement(textSizeAndDimension).getAttribute("value");
        common.log("Value under Size/Dimension " + getValueOfTextSizeAndDimension);

        common.waitUntilElementToBeVisible(selectDate);
        common.findElementBy(selectDate, "Selected Date Picker").click();
        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.waitUntilElementToBeVisible(selectDate);
        common.findElement(selectDate).sendKeys(timeStamp);
        common.log("Date selected is: " + timeStamp);
        common.jsClick(textManufacturerButton);

        common.pause(15);
        common.waitUntilElementToBeVisible(textManufacturer);
        ArrayList<String> getTextManufacturer = Common.getColumnData("WF8_FunctionalLocation", "Manufacturer");
        creationOfParentWithChild.setManufacturer(getTextManufacturer.get(0));
        common.findElement(textManufacturer).sendKeys(creationOfParentWithChild.getManufacturer());
        String getValueOfManufacturer = common.findElement(textManufacturer).getAttribute("value");
        common.log("Value of Manufacturer: " + getValueOfManufacturer);

        common.waitUntilElementToBeVisible(dropValueManufacturerCountry);
        common.jsClick(dropValueManufacturerCountry);
        common.waitUntilElementToBeVisible(textManufacturerCountry);
        ArrayList<String> getTextManufacturerCountry = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacture Country");
        common.findElement(textManufacturerCountry)
                .sendKeys(getTextManufacturerCountry.get(0).replace("(Australia)", "").trim());
        common.pause(15);
        common.findElement(textManufacturerCountry).sendKeys(Keys.DOWN);
        common.findElement(textManufacturerCountry).sendKeys(Keys.ENTER);
        String getValueOfTextManufacturerCountry = common.findElement(textManufacturerCountry).getAttribute("value");
        creationOfParentWithChild.setManufacturerCountry(getValueOfTextManufacturerCountry);
        common.log("Value of Manufacturer Country: " + getValueOfTextManufacturerCountry);

        common.waitUntilElementToBeVisible(textModelNumber);
        ArrayList<String> getTextModelNumber = Common.getColumnData("WF8_FunctionalLocation", "Model Number");
        common.findElement(textModelNumber)
                .sendKeys(getTextModelNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfModelNumber = common.findElement(textModelNumber).getAttribute("value");
        creationOfParentWithChild.setModelNumber(getValueOfModelNumber);
        common.log("Value of Model Number: " + getValueOfModelNumber);

        common.waitUntilElementToBeVisible(textContructionYear);
        ArrayList<String> getTextContructionYear = Common.getColumnData("WF8_FunctionalLocation", "Construction Year");
        creationOfParentWithChild.setContructionYear(getTextContructionYear.get(0));
        common.findElement(textContructionYear).sendKeys(creationOfParentWithChild.getContructionYear());
        String getValueOfContructionYear = common.findElement(textContructionYear).getAttribute("value");
        common.log("Value of Contruction Year: " + getValueOfContructionYear);

        common.waitUntilElementToBeVisible(textManufacturingSerialNumber);
        ArrayList<String> getTextManufacturingSerialNumber = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacturer Serial Number");
        common.findElement(textManufacturingSerialNumber)
                .sendKeys(getTextManufacturingSerialNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfManufacturingSerialNumber = common.findElement(textManufacturingSerialNumber)
                .getAttribute("value");
        creationOfParentWithChild.setManufacturerSerialNumber(getValueOfManufacturingSerialNumber);
        common.log("Value of Manufacturer serial Number: " + getValueOfManufacturingSerialNumber);

        common.waitUntilElementToBeVisible(textManufacturingPartNumber);
        ArrayList<String> getTextManufacturingPartNumber = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacturer Part Number");
        common.findElement(textManufacturingPartNumber)
                .sendKeys(getTextManufacturingPartNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfManufacturingPartNumber = common.findElement(textManufacturingPartNumber)
                .getAttribute("value");
        creationOfParentWithChild.setManufacturingPartNumber(getValueOfManufacturingPartNumber);
        common.log("Value of Manufacturer Part Number: " + getValueOfManufacturingPartNumber);

        common.waitUntilElementToBeVisible(textMaintanancePlant);
        ArrayList<String> getTextMaintenancePlant = Common.getColumnData("WF8_FunctionalLocation", "Maintenance Plant");
        common.findElement(textMaintanancePlant).sendKeys(getTextMaintenancePlant.get(0));
        common.pause(15);
        common.findElement(textMaintanancePlant).sendKeys(Keys.UP);
        common.findElement(textMaintanancePlant).sendKeys(Keys.ENTER);
        String getValueOfTextMaintenancePlant = common.findElement(textMaintanancePlant).getAttribute("value");
        creationOfParentWithChild.setMaintenancePlant(getValueOfTextMaintenancePlant);
        common.log("Value of Maintenance Plant: " + getValueOfTextMaintenancePlant);

        common.waitUntilElementToBeVisible(textLocation);
        ArrayList<String> getTextLocation = Common.getColumnData("WF8_FunctionalLocation", "Location");
        common.findElement(textLocation).sendKeys(getTextLocation.get(0));
        common.pause(15);
        common.findElement(textLocation).sendKeys(Keys.DOWN);
        common.findElement(textLocation).sendKeys(Keys.ENTER);
        String getValueOfTextLocation = common.findElement(textLocation).getAttribute("value");
        creationOfParentWithChild.setLocation(getValueOfTextLocation);
        common.log("Value of Location: " + getValueOfTextLocation);

        common.waitUntilElementToBeVisible(textPlantSection);
        ArrayList<String> getTextPlantSection = Common.getColumnData("WF8_FunctionalLocation", "Plant Section");
        common.findElement(textPlantSection).sendKeys(getTextPlantSection.get(0));
        common.pause(15);
        common.findElement(textPlantSection).sendKeys(Keys.DOWN);
        common.findElement(textPlantSection).sendKeys(Keys.ENTER);
        String getValueOfTextPlantSection = common.findElement(textPlantSection).getAttribute("value");
        creationOfParentWithChild.setPlantSection(getValueOfTextPlantSection);
        common.log("Value of Plant Section: " + getValueOfTextPlantSection);

        common.waitUntilElementToBeVisible(textABCIndicator);
        ArrayList<String> getTextABCIndicator = Common.getColumnData("WF8_FunctionalLocation", "ABC Indicator");
        common.findElement(textABCIndicator).sendKeys(getTextABCIndicator.get(0));
        common.pause(15);
        common.findElement(textABCIndicator).sendKeys(Keys.DOWN);
        common.findElement(textABCIndicator).sendKeys(Keys.ENTER);
        String getValueOfTextABCIndicator = common.findElement(textABCIndicator).getAttribute("value");
        creationOfParentWithChild.setaBCIndicator(getValueOfTextABCIndicator);
        common.log("Value of ABC Indicator: " + getValueOfTextABCIndicator);

        common.waitUntilElementToBeVisible(textSortField);
        ArrayList<String> getTextSortField = Common.getColumnData("WF8_FunctionalLocation", "Sort Field");
        common.findElement(textSortField).sendKeys(getTextSortField.get(0));
        common.pause(15);
        String getValueOfSortField = common.findElement(textSortField).getAttribute("value");
        creationOfParentWithChild.setSortField(getValueOfSortField);
        common.log("Value of Sort Field: " + getValueOfSortField);

//        common.scrollPage();
        common.waitUntilElementToBeVisible(companyCodeFunctionalLocation);
        ArrayList<String> getCompanyCode = Common.getColumnData("WF8_FunctionalLocation", "Company Code");
        common.findElement(companyCodeFunctionalLocation).sendKeys(getCompanyCode.get(0));
        common.pause(15);
        common.findElement(companyCodeFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(companyCodeFunctionalLocation).sendKeys(Keys.ENTER);
        String companyCodeFunctionalLocationGetText = companyCodeFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setCompanyCode(companyCodeFunctionalLocationGetText);
        common.log("Value of Company Code: " + companyCodeFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(businessAreaFunctionalLocation);
        ArrayList<String> getBusinessArea = Common.getColumnData("WF8_FunctionalLocation", "Business Area");
        common.findElement(businessAreaFunctionalLocation).sendKeys(getBusinessArea.get(0));
        common.pause(15);
        common.findElement(businessAreaFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(businessAreaFunctionalLocation).sendKeys(Keys.ENTER);
        String businessAreaFunctionalLocationGetText = businessAreaFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setBusinessArea(businessAreaFunctionalLocationGetText);
        common.log("Value of Business Area: " + businessAreaFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(costCenterFunctionalLocation);
        ArrayList<String> getCostCenter = Common.getColumnData("WF8_FunctionalLocation", "Cost Center");
        common.findElement(costCenterFunctionalLocation).sendKeys(getCostCenter.get(0));
        common.pause(15);
        common.findElement(costCenterFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(costCenterFunctionalLocation).sendKeys(Keys.ENTER);
        String costCenterFunctionalLocationGetText = costCenterFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setCostCenter(costCenterFunctionalLocationGetText);
        common.log("Value of Cost Center: " + costCenterFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(planningPlantFunctionalLocation);
        ArrayList<String> getPlanningPlant = Common.getColumnData("WF8_FunctionalLocation", "Planning Plant");
        common.findElement(planningPlantFunctionalLocation).sendKeys(getPlanningPlant.get(0));
        common.pause(15);
        common.findElement(planningPlantFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(planningPlantFunctionalLocation).sendKeys(Keys.ENTER);
        String planningPlantFunctionalLocationGetText = planningPlantFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setPlanningPlant(planningPlantFunctionalLocationGetText);
        common.log("Value of Planning Plant: " + planningPlantFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(plannerGroupFunctionalLocation);
        ArrayList<String> getPlannerGroup = Common.getColumnData("WF8_FunctionalLocation", "Planner Group");
        common.findElement(plannerGroupFunctionalLocation).sendKeys(getPlannerGroup.get(0));
        common.pause(15);
        common.findElement(plannerGroupFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(plannerGroupFunctionalLocation).sendKeys(Keys.ENTER);
        String plannerGroupFunctionalLocationGetText = plannerGroupFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setPlannerGroup(plannerGroupFunctionalLocationGetText);
        common.log("Value of Planner Group: " + plannerGroupFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(equipmentInstallationAllowed);
        ArrayList<String> getEquipmentInstallationAllowed = Common.getColumnData("WF8_FunctionalLocation",
                "Equipment Installation Allowed");
        common.findElement(equipmentInstallationAllowed)
                .sendKeys(getEquipmentInstallationAllowed.get(0));
        common.pause(15);
        common.findElement(equipmentInstallationAllowed).sendKeys(Keys.UP);
        common.findElement(equipmentInstallationAllowed).sendKeys(Keys.ENTER);
        String equipmentInstallationAllowedGetText = equipmentInstallationAllowed.getAttribute("value");
        creationOfParentWithChild.setEquipmentInstallationAllowed(equipmentInstallationAllowedGetText);
        common.log("Value of Equipment Installation Allowed: " + equipmentInstallationAllowedGetText);

        common.waitUntilElementToBeVisible(singleEquipmentInstallationAllowed);
        ArrayList<String> getSingleEquipmentInstallation = Common.getColumnData("WF8_FunctionalLocation",
                "Single Equipment Installation");
        common.findElement(singleEquipmentInstallationAllowed)
                .sendKeys(getSingleEquipmentInstallation.get(0));
        common.pause(15);
        common.findElement(singleEquipmentInstallationAllowed).sendKeys(Keys.UP);
        common.findElement(singleEquipmentInstallationAllowed).sendKeys(Keys.ENTER);
        String singleEquipmentInstallationGetText = singleEquipmentInstallationAllowed.getAttribute("value");
        creationOfParentWithChild.setSingleEquipmentInstallation(singleEquipmentInstallationGetText);
        common.log("Value of Single Equipment Installation: " + singleEquipmentInstallationGetText);

//        common.jsClick(functionalLocationTab1);
//        common.pause(5);
//        common.jsClick(superiorFunctionalLocationTab);

        common.pause(20);
        common.log("click on submit button");
        common.jsClick(submitBtn);
//        if (common.isElementDisplayed(successMessageToast)) {
//            String strSuccess = common.findElement(successMessageToast).getText();
//            common.log("Message display: " + strSuccess);
//        }
        common.pause(40);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitForElementToBeClickable(driver, dataTab, 20);
        dataTab.click();
        common.log("Data tab verified");
    }

    public void create_functionalLocation_Child_data_set() throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("WF8_FunctionalLocation");
        common.pause(70);
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        long dataPage = System.currentTimeMillis();
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();
        common.pause(50);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        long dataPageLoad = System.currentTimeMillis();
        long totalTimeDataPageLoad = dataPageLoad - dataPage;

        System.out.println("Total Time for data tab load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeDataPageLoad) + " .");

        common.waitUntilElementToBeVisible(searchData);

        common.log("Search Functional Location");
        common.type(searchData, "Functional Location");
        common.waitUntilElementToBeVisible(buttonCreateFunctionLocation);
        common.jsClick(buttonCreateFunctionLocation);
        common.log("Click on Create Function Location");

        long newRecordPage = System.currentTimeMillis();
        common.waitUntilElementToBeVisible(buttonNewRecord);
        common.jsClick(buttonNewRecord);
        common.log("Click on New Record Button");
        long newRecordPageLoad = System.currentTimeMillis();
        long totalTimeNewRecordPageLoad = newRecordPageLoad - newRecordPage;

        System.out.println("Total Time for New Record to load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeNewRecordPageLoad) + " .");

        common.pause(50);
        common.waitUntilElementToBeVisible(buttonCreateFunctionalLocation);
        common.findElementBy(buttonCreateFunctionalLocation, "Click on Create Functional Location").click();
        long newFLPage = System.currentTimeMillis();

        common.waitUntilElementToBeVisible(textLabellingSystem);
        ArrayList<String> gettextLabellingSystem = Common.getColumnData("WF8_FunctionalLocation", "Labelling System");
        common.findElement(textLabellingSystem).sendKeys(gettextLabellingSystem.get(0));
        common.findElementBy(textLabellingSystem, "Selected text Labelling field").click();
        common.pause(15);
        common.findElement(textLabellingSystem).sendKeys(Keys.DOWN);
        common.findElement(textLabellingSystem).sendKeys(Keys.ENTER);
        String getValueOfLabellingSystem = common.findElement(textLabellingSystem).getAttribute("value");
        creationOfParentWithChild.setLabellingSystem(getValueOfLabellingSystem);
        common.log("Value under Labelling System " + getValueOfLabellingSystem);

        common.waitUntilElementToBeVisible(enterAutomationNumber);
        common.findElement(enterAutomationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(enterAutomationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(driver, functionalLocationOne, 250);
        common.jsClick(functionalLocationOne);

        common.log("Click on create new button");
        common.waitUntilElementToBeVisible(createNewButtonEquipmentMaster);
        common.jsClick(createNewButtonEquipmentMaster);

        common.pause(150);
        common.waitUntilElementToBeVisible(textFunctionalLocationLabel);
        ArrayList<String> getFunctionalLocation = Common.getColumnData("WF8_FunctionalLocation",
                "Functional Location Label");
        long newFLPageLoad = System.currentTimeMillis();
        long totalTimeFLPageLoad = newFLPageLoad - newFLPage;
        System.out.println("Total Time for redirect to load Functional Location Label in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeFLPageLoad) + " .");
        creationOfParentWithChild.setFunctionalLocation(getFunctionalLocation.get(0));
        common.findElement(textFunctionalLocationLabel).sendKeys(creationOfParentWithChild.getFunctionalLocation());
        common.log("Get Functional Location Label: " + getFunctionalLocation.get(0));
        String getValueOfFunctionalLocation = common.findElement(textFunctionalLocationLabel).getAttribute("value");
        common.log("Value under Functional Location Label " + getValueOfFunctionalLocation);

        common.waitUntilElementToBeVisible(textEditMask);
        ArrayList<String> getEditMask = Common.getColumnData("WF8_FunctionalLocation", "Edit Mask");
        creationOfParentWithChild.setEditMask(getEditMask.get(0));
        common.findElement(textEditMask).sendKeys(creationOfParentWithChild.getEditMask());
        common.pause(15);
        common.findElement(textEditMask).sendKeys(Keys.DOWN);
        common.findElement(textEditMask).sendKeys(Keys.ENTER);
        String getValueOfEditMask = common.findElement(textEditMask).getAttribute("value");
        common.log("Value under Edit Mask " + getValueOfEditMask);

        common.waitUntilElementToBeVisible(textLabellingSystem);
        ArrayList<String> gettextLabellingSystemIs = Common.getColumnData("WF8_FunctionalLocation", "Labelling System");
        common.findElement(textLabellingSystem).sendKeys(gettextLabellingSystemIs.get(0));
        common.findElementBy(textLabellingSystem, "Selected text Labelling field").click();
        common.pause(15);
        common.findElement(textLabellingSystem).sendKeys(Keys.DOWN);
        common.findElement(textLabellingSystem).sendKeys(Keys.ENTER);
        String getValueOfLabellingSystemIs = common.findElement(textLabellingSystem).getAttribute("value");
        creationOfParentWithChild.setLabellingSystem(getValueOfLabellingSystemIs);
        common.log("Value under Labelling System " + getValueOfLabellingSystemIs);

        common.waitUntilElementToBeVisible(textStructureIndicator);
        ArrayList<String> getTextStructureIndicator = Common.getColumnData("WF8_FunctionalLocation",
                "Structure Indicator");
        common.findElement(textStructureIndicator).sendKeys(getTextStructureIndicator.get(0));
        common.pause(15);
        common.findElement(textStructureIndicator).sendKeys(Keys.DOWN);
        common.findElement(textStructureIndicator).sendKeys(Keys.ENTER);
        String getValueOfStructureIndicator = common.findElement(textStructureIndicator).getAttribute("value");
        creationOfParentWithChild.setStructureIndicator(getValueOfStructureIndicator);
        common.log("Value under Structure Indicator " + creationOfParentWithChild.getStructureIndicator());

        common.findElement(textCategory).click();
        common.waitUntilElementToBeVisible(textCategory);
        ArrayList<String> getTextCategory = Common.getColumnData("WF8_FunctionalLocation", "Category");
        common.findElement(textCategory).sendKeys(getTextCategory.get(0));
        common.findElementBy(textCategory, "Selected Category").click();
        common.pause(15);
        common.findElement(textCategory).sendKeys(Keys.DOWN);
        common.findElement(textCategory).sendKeys(Keys.ENTER);
        String getValueOfTextCategory = common.findElement(textCategory).getAttribute("value");
        creationOfParentWithChild.setCategory(getValueOfTextCategory);
        common.log("Value under Category " + getValueOfTextCategory);

        common.waitUntilElementToBeVisible(textDiscription);
        ArrayList<String> getTextDiscription = Common.getColumnData("WF8_FunctionalLocation", "Description");
        common.fieldClear(textDiscription, sheet.getRow(1).getCell(4).getStringCellValue());
        common.pause(15);
        common.findElement(textDiscription).sendKeys(getTextDiscription.get(0));
        common.findElement(textDiscription).sendKeys("This is Test Data" + common.generateRandomNumber(2));
        String getValueOfTextDiscription = common.findElement(textDiscription).getAttribute("value");
        creationOfParentWithChild.setDiscription(getValueOfTextDiscription);
        common.log("Value under Discription " + getValueOfTextDiscription);

        common.findElement(textUserStatus).click();
        common.waitUntilElementToBeVisible(textUserStatus);
        ArrayList<String> getTextUserStatus = Common.getColumnData("WF8_FunctionalLocation", "User status");
        common.findElement(textUserStatus).sendKeys(getTextUserStatus.get(0));
        common.findElementBy(textUserStatus, "Selected User Status").click();
        common.pause(15);
        common.findElement(textUserStatus).sendKeys(Keys.DOWN);
        common.findElement(textUserStatus).sendKeys(Keys.ENTER);
        String getValueOfTextUserStatus = common.findElement(textUserStatus).getAttribute("value");
        creationOfParentWithChild.setUserStatus(getValueOfTextUserStatus);
        common.log("Value under User Status " + getValueOfTextUserStatus);

        common.waitUntilElementToBeVisible(textSizeAndDimension);
        ArrayList<String> getTextSizeAndDimension = Common.getColumnData("WF8_FunctionalLocation", "Size / Dimensions");
        creationOfParentWithChild.setSizeAndDimension(getTextSizeAndDimension.get(0));
        common.findElement(textSizeAndDimension).sendKeys(creationOfParentWithChild.getSizeAndDimension());
        String getValueOfTextSizeAndDimension = common.findElement(textSizeAndDimension).getAttribute("value");
        common.log("Value under Size/Dimension " + getValueOfTextSizeAndDimension);

        common.waitUntilElementToBeVisible(selectDate);
        common.findElementBy(selectDate, "Selected Date Picker").click();
        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.waitUntilElementToBeVisible(selectDate);
        common.findElement(selectDate).sendKeys(timeStamp);
        common.log("Date selected is: " + timeStamp);
        common.jsClick(textManufacturerButton);

        common.pause(15);
        common.waitUntilElementToBeVisible(textManufacturer);
        ArrayList<String> getTextManufacturer = Common.getColumnData("WF8_FunctionalLocation", "Manufacturer");
        creationOfParentWithChild.setManufacturer(getTextManufacturer.get(0));
        common.findElement(textManufacturer).sendKeys(creationOfParentWithChild.getManufacturer());
        String getValueOfManufacturer = common.findElement(textManufacturer).getAttribute("value");
        common.log("Value of Manufacturer: " + getValueOfManufacturer);

        common.waitUntilElementToBeVisible(dropValueManufacturerCountry);
        common.jsClick(dropValueManufacturerCountry);
        common.waitUntilElementToBeVisible(textManufacturerCountry);
        ArrayList<String> getTextManufacturerCountry = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacture Country");
        common.findElement(textManufacturerCountry)
                .sendKeys(getTextManufacturerCountry.get(0).replace("(Australia)", "").trim());
        common.pause(15);
        common.findElement(textManufacturerCountry).sendKeys(Keys.DOWN);
        common.findElement(textManufacturerCountry).sendKeys(Keys.ENTER);
        String getValueOfTextManufacturerCountry = common.findElement(textManufacturerCountry).getAttribute("value");
        creationOfParentWithChild.setManufacturerCountry(getValueOfTextManufacturerCountry);
        common.log("Value of Manufacturer Country: " + getValueOfTextManufacturerCountry);

        common.waitUntilElementToBeVisible(textModelNumber);
        ArrayList<String> getTextModelNumber = Common.getColumnData("WF8_FunctionalLocation", "Model Number");
        common.findElement(textModelNumber)
                .sendKeys(getTextModelNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfModelNumber = common.findElement(textModelNumber).getAttribute("value");
        creationOfParentWithChild.setModelNumber(getValueOfModelNumber);
        common.log("Value of Model Number: " + getValueOfModelNumber);

        common.waitUntilElementToBeVisible(textContructionYear);
        ArrayList<String> getTextContructionYear = Common.getColumnData("WF8_FunctionalLocation", "Construction Year");
        creationOfParentWithChild.setContructionYear(getTextContructionYear.get(0));
        common.findElement(textContructionYear).sendKeys(creationOfParentWithChild.getContructionYear());
        String getValueOfContructionYear = common.findElement(textContructionYear).getAttribute("value");
        common.log("Value of Contruction Year: " + getValueOfContructionYear);

        common.waitUntilElementToBeVisible(textManufacturingSerialNumber);
        ArrayList<String> getTextManufacturingSerialNumber = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacturer Serial Number");
        common.findElement(textManufacturingSerialNumber)
                .sendKeys(getTextManufacturingSerialNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfManufacturingSerialNumber = common.findElement(textManufacturingSerialNumber)
                .getAttribute("value");
        creationOfParentWithChild.setManufacturerSerialNumber(getValueOfManufacturingSerialNumber);
        common.log("Value of Manufacturer serial Number: " + getValueOfManufacturingSerialNumber);

        common.waitUntilElementToBeVisible(textManufacturingPartNumber);
        ArrayList<String> getTextManufacturingPartNumber = Common.getColumnData("WF8_FunctionalLocation",
                "Manufacturer Part Number");
        common.findElement(textManufacturingPartNumber)
                .sendKeys(getTextManufacturingPartNumber.get(0) + common.generateRandomNumber(4));
        common.pause(15);
        String getValueOfManufacturingPartNumber = common.findElement(textManufacturingPartNumber)
                .getAttribute("value");
        creationOfParentWithChild.setManufacturingPartNumber(getValueOfManufacturingPartNumber);
        common.log("Value of Manufacturer Part Number: " + getValueOfManufacturingPartNumber);

        common.waitUntilElementToBeVisible(textMaintanancePlant);
        ArrayList<String> getTextMaintenancePlant = Common.getColumnData("WF8_FunctionalLocation", "Maintenance Plant");
        common.findElement(textMaintanancePlant).sendKeys(getTextMaintenancePlant.get(0));
        common.pause(15);
        common.findElement(textMaintanancePlant).sendKeys(Keys.UP);
        common.findElement(textMaintanancePlant).sendKeys(Keys.ENTER);
        String getValueOfTextMaintenancePlant = common.findElement(textMaintanancePlant).getAttribute("value");
        creationOfParentWithChild.setMaintenancePlant(getValueOfTextMaintenancePlant);
        common.log("Value of Maintenance Plant: " + getValueOfTextMaintenancePlant);

        common.waitUntilElementToBeVisible(textLocation);
        ArrayList<String> getTextLocation = Common.getColumnData("WF8_FunctionalLocation", "Location");
        common.findElement(textLocation).sendKeys(getTextLocation.get(0));
        common.pause(15);
        common.findElement(textLocation).sendKeys(Keys.DOWN);
        common.findElement(textLocation).sendKeys(Keys.ENTER);
        String getValueOfTextLocation = common.findElement(textLocation).getAttribute("value");
        creationOfParentWithChild.setLocation(getValueOfTextLocation);
        common.log("Value of Location: " + getValueOfTextLocation);

        common.waitUntilElementToBeVisible(textPlantSection);
        ArrayList<String> getTextPlantSection = Common.getColumnData("WF8_FunctionalLocation", "Plant Section");
        common.findElement(textPlantSection).sendKeys(getTextPlantSection.get(0));
        common.pause(15);
        common.findElement(textPlantSection).sendKeys(Keys.DOWN);
        common.findElement(textPlantSection).sendKeys(Keys.ENTER);
        String getValueOfTextPlantSection = common.findElement(textPlantSection).getAttribute("value");
        creationOfParentWithChild.setPlantSection(getValueOfTextPlantSection);
        common.log("Value of Plant Section: " + getValueOfTextPlantSection);

        common.waitUntilElementToBeVisible(textABCIndicator);
        ArrayList<String> getTextABCIndicator = Common.getColumnData("WF8_FunctionalLocation", "ABC Indicator");
        common.findElement(textABCIndicator).sendKeys(getTextABCIndicator.get(0));
        common.pause(15);
        common.findElement(textABCIndicator).sendKeys(Keys.DOWN);
        common.findElement(textABCIndicator).sendKeys(Keys.ENTER);
        String getValueOfTextABCIndicator = common.findElement(textABCIndicator).getAttribute("value");
        creationOfParentWithChild.setaBCIndicator(getValueOfTextABCIndicator);
        common.log("Value of ABC Indicator: " + getValueOfTextABCIndicator);

        common.waitUntilElementToBeVisible(textSortField);
        ArrayList<String> getTextSortField = Common.getColumnData("WF8_FunctionalLocation", "Sort Field");
        common.findElement(textSortField).sendKeys(getTextSortField.get(0));
        common.pause(15);
        String getValueOfSortField = common.findElement(textSortField).getAttribute("value");
        creationOfParentWithChild.setSortField(getValueOfSortField);
        common.log("Value of Sort Field: " + getValueOfSortField);

        common.scrollPage();
        common.waitUntilElementToBeVisible(companyCodeFunctionalLocation);
        ArrayList<String> getCompanyCode = Common.getColumnData("WF8_FunctionalLocation", "Company Code");
        common.findElement(companyCodeFunctionalLocation).sendKeys(getCompanyCode.get(0));
        common.pause(15);
        common.findElement(companyCodeFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(companyCodeFunctionalLocation).sendKeys(Keys.ENTER);
        String companyCodeFunctionalLocationGetText = companyCodeFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setCompanyCode(companyCodeFunctionalLocationGetText);
        common.log("Value of Company Code: " + companyCodeFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(businessAreaFunctionalLocation);
        ArrayList<String> getBusinessArea = Common.getColumnData("WF8_FunctionalLocation", "Business Area");
        common.findElement(businessAreaFunctionalLocation).sendKeys(getBusinessArea.get(0));
        common.pause(15);
        common.findElement(businessAreaFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(businessAreaFunctionalLocation).sendKeys(Keys.ENTER);
        String businessAreaFunctionalLocationGetText = businessAreaFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setBusinessArea(businessAreaFunctionalLocationGetText);
        common.log("Value of Business Area: " + businessAreaFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(costCenterFunctionalLocation);
        ArrayList<String> getCostCenter = Common.getColumnData("WF8_FunctionalLocation", "Cost Center");
        common.findElement(costCenterFunctionalLocation).sendKeys(getCostCenter.get(0));
        common.pause(15);
        common.findElement(costCenterFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(costCenterFunctionalLocation).sendKeys(Keys.ENTER);
        String costCenterFunctionalLocationGetText = costCenterFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setCostCenter(costCenterFunctionalLocationGetText);
        common.log("Value of Cost Center: " + costCenterFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(planningPlantFunctionalLocation);
        ArrayList<String> getPlanningPlant = Common.getColumnData("WF8_FunctionalLocation", "Planning Plant");
        common.findElement(planningPlantFunctionalLocation).sendKeys(getPlanningPlant.get(0));
        common.pause(15);
        common.findElement(planningPlantFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(planningPlantFunctionalLocation).sendKeys(Keys.ENTER);
        String planningPlantFunctionalLocationGetText = planningPlantFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setPlanningPlant(planningPlantFunctionalLocationGetText);
        common.log("Value of Planning Plant: " + planningPlantFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(plannerGroupFunctionalLocation);
        ArrayList<String> getPlannerGroup = Common.getColumnData("WF8_FunctionalLocation", "Planner Group");
        common.findElement(plannerGroupFunctionalLocation).sendKeys(getPlannerGroup.get(0));
        common.pause(15);
        common.findElement(plannerGroupFunctionalLocation).sendKeys(Keys.DOWN);
        common.findElement(plannerGroupFunctionalLocation).sendKeys(Keys.ENTER);
        String plannerGroupFunctionalLocationGetText = plannerGroupFunctionalLocation.getAttribute("value");
        creationOfParentWithChild.setPlannerGroup(plannerGroupFunctionalLocationGetText);
        common.log("Value of Planner Group: " + plannerGroupFunctionalLocationGetText);

        common.waitUntilElementToBeVisible(equipmentInstallationAllowed);
        ArrayList<String> getEquipmentInstallationAllowed = Common.getColumnData("WF8_FunctionalLocation",
                "Equipment Installation Allowed");
        common.findElement(equipmentInstallationAllowed)
                .sendKeys(getEquipmentInstallationAllowed.get(0));
        common.pause(15);
        common.findElement(equipmentInstallationAllowed).sendKeys(Keys.UP);
        common.findElement(equipmentInstallationAllowed).sendKeys(Keys.ENTER);
        String equipmentInstallationAllowedGetText = equipmentInstallationAllowed.getAttribute("value");
        creationOfParentWithChild.setEquipmentInstallationAllowed(equipmentInstallationAllowedGetText);
        common.log("Value of Equipment Installation Allowed: " + equipmentInstallationAllowedGetText);

        common.waitUntilElementToBeVisible(singleEquipmentInstallationAllowed);
        ArrayList<String> getSingleEquipmentInstallation = Common.getColumnData("WF8_FunctionalLocation",
                "Single Equipment Installation");
        common.findElement(singleEquipmentInstallationAllowed)
                .sendKeys(getSingleEquipmentInstallation.get(0));
        common.pause(15);
        common.findElement(singleEquipmentInstallationAllowed).sendKeys(Keys.UP);
        common.findElement(singleEquipmentInstallationAllowed).sendKeys(Keys.ENTER);
        String singleEquipmentInstallationGetText = singleEquipmentInstallationAllowed.getAttribute("value");
        creationOfParentWithChild.setSingleEquipmentInstallation(singleEquipmentInstallationGetText);
        common.log("Value of Single Equipment Installation: " + singleEquipmentInstallationGetText);

        common.pause(8);
        common.log("click on submit button");
        common.jsClick(submitBtn);
        common.pause(150);

    }

    public void verify_functional_location(SoftAssert softAssert) throws Exception {
        verify_Functional_Location_Approve();
        common.pause(30);

//		common.waitForElementToBeClickable(driver, functionalLocationOne, 50);
//		common.jsClick(functionalLocationOne);

        common.waitUntilElementToBeVisible(viewIcon);
        common.waitForElementToBeClickable(driver, viewIcon, 30);
        common.log("Click on view icon for added functional location");
        common.jsClick(viewIcon);
        common.pause(10);

        common.pause(50);
        common.log("Verifying Functional Location Label is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getFunctionalLocation(),
                Common.getColumnData("WF8_FunctionalLocation", "Functional Location Label").get(0),
                "Functional Location in form " + creationOfParentWithChild.getFunctionalLocation());

        common.log("Verifying Edit Mask is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEditMask(),
                Common.getColumnData("WF8_FunctionalLocation", "Edit Mask").get(0),
                "Edit Mask in form " + creationOfParentWithChild.getEditMask());

        common.pause(25);
        common.log("Verifying Labelling System is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLabellingSystem(), textLabellingSystem.getAttribute("value"),
                "Labelling System in form " + creationOfParentWithChild.getLabellingSystem());

        common.log("Verifying Structure Indicator is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getStructureIndicator(), textStructureIndicator.getAttribute("value"),
                "Structure Indicator in form " + creationOfParentWithChild.getStructureIndicator());

        common.log("Verifying Category is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCategory(), textCategory.getAttribute("value"),
                "Category in form " + creationOfParentWithChild.getCategory());

        common.log("Verifying Description is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getDiscription(),
                Common.getColumnData("WF8_FunctionalLocation", "Description").get(0),
                "Description in form " + creationOfParentWithChild.getDiscription());

        common.log("Verifying User Status is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getUserStatus(), textUserStatus.getAttribute("value"),
                "User status in form " + creationOfParentWithChild.getUserStatus());

        common.log("Verifying Size / Dimensions is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSizeAndDimension(),
                Common.getColumnData("WF8_FunctionalLocation", "Size / Dimensions").get(0),
                "Size / Dimensions in form " + creationOfParentWithChild.getSizeAndDimension());

        String timeStamp = new SimpleDateFormat("dd.MM.yyyy").format(Calendar.getInstance().getTime());
        common.log("Verifying Date is shown correct in forms");
        softAssert.assertEquals(selectDate.getAttribute("value"), timeStamp,
                "Date shown in Form is " + selectDate.getAttribute("value"));

        common.log("Verifying Manufacturer is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturer(),
                Common.getColumnData("WF8_FunctionalLocation", "Manufacturer").get(0),
                "Manufacturer in form " + creationOfParentWithChild.getManufacturer());

        common.log("Verifying Manufacturer Country is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerCountry(), textManufacturerCountry.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Model Number is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getModelNumber(), textModelNumber.getAttribute("value"),
                "Manufacturer Country in form " + creationOfParentWithChild.getManufacturerCountry());

        common.log("Verifying Construction Year is shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getConstructionYear(),
                Common.getColumnData("WF8_FunctionalLocation", "Construction Year").get(0),
                "Construction Year in form " + creationOfParentWithChild.getConstructionYear());

        common.log("Verifying Manufacturer serial no. shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getManufacturerSerialNumber(),
                textManufacturingSerialNumber.getAttribute("value"),
                "Manufacturer serial no. in form " + creationOfParentWithChild.getManufacturerSerialNumber());

        common.log("Verifying Maintenance Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getMaintenancePlant(), textMaintanancePlant.getAttribute("value"),
                "Maintenance Plant in form " + creationOfParentWithChild.getMaintenancePlant());

        common.log("Verifying Location shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getLocation(), textLocation.getAttribute("value"),
                "Location in form " + creationOfParentWithChild.getLocation());

        common.log("Verifying Plant section shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlantSection(), textPlantSection.getAttribute("value"),
                "Plant section in form " + creationOfParentWithChild.getPlantSection());

        common.log("Verifying ABC Indicator shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getaBCIndicator(), textABCIndicator.getAttribute("value"),
                "ABC Indicator in form " + creationOfParentWithChild.getaBCIndicator());

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(), textSortField.getAttribute("value"),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.pause(15);
        String addressVaue = plusIconAddressRecord.getAttribute("value");
        creationOfParentWithChild.setGetAddressRecord(addressVaue);

        common.log("Verifying Sort Field shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSortField(),
                Common.getColumnData("WF8_FunctionalLocation", "Sort Field").get(0),
                "Sort Field in form " + creationOfParentWithChild.getSortField());

        common.log("Verifying Company Code shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCompanyCode(), textCompanyCode.getAttribute("value"),
                "Company Code in form " + creationOfParentWithChild.getCompanyCode());

        common.log("Verifying Business Area shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getBusinessArea(), textBusinessArea.getAttribute("value"),
                "Business Area in form " + creationOfParentWithChild.getBusinessArea());

        common.log("Verifying Cost Center shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getCostCenter(), textCostCenter.getAttribute("value"),
                "Cost Center in form " + creationOfParentWithChild.getCostCenter());

        common.log("Verifying Planning Plant shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlanningPlant(), textPlanningPlant.getAttribute("value"),
                "Planning Plant in form " + creationOfParentWithChild.getPlanningPlant());

        common.log("Verifying Planner Group shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getPlannerGroup(), textPlanningGroup.getAttribute("value"),
                "Planner Group in form " + creationOfParentWithChild.getPlannerGroup());

        common.log("Verifying Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getEquipmentInstallationAllowed(),
                textEquipmentInstallationAllowed.getAttribute("value"), "Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getEquipmentInstallationAllowed());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.log("Verifying Single Equipment Installation Allowed shown correct in forms");
        softAssert.assertEquals(creationOfParentWithChild.getSingleEquipmentInstallation(),
                textSingleEquipmentInstallationAllowed.getAttribute("value"),
                "Single Equipment Installation Allowed in form "
                        + creationOfParentWithChild.getSingleEquipmentInstallation());

        common.waitUntilElementToBeVisible(approveButtonReviewer);
        common.log("Click on Approve Button");
        common.jsClick(approveButtonReviewer);
        common.waitUntilElementToBeVisible(homeTab);
        common.pause(10);
    }

    public void approve_record_from_approver_inbox() {
        common.pause(20);
        common.log("Verifying created Record  in approver Inbox");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.log("Click on Home Tab");
        common.jsClick(homeTab);

        common.pause(20);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox");

        common.pause(20);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
        common.log("Enter record number in search: " + creationOfParentWithChild.getGetRecordNumber());

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
        common.jsClick(actionIconForInboxFirstValue);
        common.log("Click on first value action icon");

        if (!common.isElementDisplayed(defaultView)) {
            common.waitUntilElementToBeVisible(approveBtnReviewer);
            common.log("Click on approve button");
            common.jsClick(approveBtnReviewer);
        }
        common.waitUntilElementToBeVisible(viewIcon);
        common.waitForElementToBeClickable(driver, viewIcon, 30);
        common.log("Click on view icon for added functional location");
        common.jsClick(viewIcon);
        common.pause(10);

        common.log("Click on Approve button");
        common.jsClick(approverButton);
        common.pause(20);
    }

}
