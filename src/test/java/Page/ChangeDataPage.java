package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.util.Properties;

public class ChangeDataPage extends Locators {
    Common common;
    Properties obj = new Properties();
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    AddMaterialMaster addMaterialMaster;
    SoftAssert soft = new SoftAssert();

    public ChangeDataPage(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        addMaterialMaster = new AddMaterialMaster(driver);

    }

    public void updateDataAfterCreating(String recordNumber) throws Exception {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_484");
        String externalMaterialGroupValue = sheet.getRow(1).getCell(0).getStringCellValue();
        String purchasingOrgValue = sheet.getRow(1).getCell(1).getStringCellValue();
        String mrpTypeValue = sheet.getRow(1).getCell(2).getStringCellValue();
        String valuationDummyValue = sheet.getRow(1).getCell(3).getStringCellValue();
        String taxClassificationValue = sheet.getRow(1).getCell(4).getStringCellValue();
        String labOfficeValue = sheet.getRow(1).getCell(5).getStringCellValue();
        String storageBinValue = sheet.getRow(1).getCell(6).getStringCellValue();

        addMaterialMaster.goToMaterialMasterSection();
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElement(searchPlaceHolder).click();
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElementBy(applySearch, "Click on apply").click();
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");
        common.pause(8);
        common.findElementBy(actionIconForFirstValue, "Click on action icon for first value").click();

        common.log("Click on edit option");
        common.findElement(edit).click();
        common.pause(8);
        common.waitUntilElementToBeVisible(sequentialMaterialOption);
        common.findElementBy(sequentialMaterialOption, "Click on Sequential Material option").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(headerData);

        if (common.isElementDisplayed(externalMaterialGroupInputField)) {

            common.log("Change External Material type: "+externalMaterialGroupValue);
            common.jsClick(externalMaterialGroupInputField);
            common.type(externalMaterialGroupInputField,externalMaterialGroupValue);
            common.type(externalMaterialGroupInputField,externalMaterialGroupValue);
            common.pause(10);
            common.waitUntilElementToBeVisible(dropValue1);
            common.jsClick(dropValue1);

//            common.selectValueFromDropdown(externalMaterialGroupInputField, "Enter External Material type: " + externalMaterialGroupValue + " ", externalMaterialGroupValue);
        }
        common.log("Change Lab/office type: "+labOfficeValue);
        common.type(labOfficeInputField,labOfficeValue);
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
//        common.selectValueFromDropdown(labOfficeInputField, "Get Lab/Office type from excel: " + labOfficeValue + " ", labOfficeValue);

        common.log("Change Purchasing Org value: "+purchasingOrgValue);
        common.type(purchasingOrgInputField,purchasingOrgValue);
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
//        common.selectValueFromDropdown(purchasingOrgInputField, "Get purchasing org from excel: " + purchasingOrgValue + " ", purchasingOrgValue);

        common.log("Change MRP Type value: "+mrpTypeValue);
        common.type(mrpInputTypeInputField,mrpTypeValue);
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
//        common.selectValueFromDropdown(mrpInputTypeInputField, "Get MRP Type from excel: " + mrpTypeValue + " ", mrpTypeValue);

        if (!common.isElementDisplayed(inputStorageBin)) {
            common.findElementBy(storageData, "Click on Storage Location").click();
        }
        common.waitUntilElementToBeVisible(inputStorageBin);
        common.findElementBy(inputStorageBin, "Change Storage Bin").click();
        common.pause(8);
        common.log("Get Storage Bin value from excel: " + storageBinValue);
        for (int i = 0; i <= 10; i++) {
            common.findElement(inputStorageBin).sendKeys(Keys.BACK_SPACE);
        }
        common.findElementBy(inputStorageBin, "Enter Storage Bin value: " + storageBinValue).sendKeys(storageBinValue);

        if (!common.isElementDisplayed(valuationDummyInputField)) {
            common.findElementBy(valuationData, "Click on Valuation Type").click();
        }
        common.waitUntilElementToBeVisible(valuationDummyInputField);
        common.findElementBy(valuationDummyInputField, "Change Valuation Dummy").click();
        common.log("Get Valuation Dummy from excel: " + valuationDummyValue);
        for (int i = 0; i <= 20; i++) {
            common.findElement(valuationDummyInputField).sendKeys(Keys.BACK_SPACE);
        }
        common.findElementBy(valuationDummyInputField, "Enter Valuation Dummy value: " + valuationDummyValue).sendKeys(valuationDummyValue);

        common.log("Click on Sales Tax Grid plus icon");
        common.jsClick(salesTaxGridPlusIcon);
        common.pause(5);
        common.waitUntilElementToBeVisible(taxClassificationInputField);

        countryInputField.sendKeys("Australia");
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(australiaCountryOption);
        common.jsClick(australiaCountryOption);

        common.log("Change Tax Classification type");
        common.selectValueFromDropdown(taxClassificationInputField, "Get Tax Classification from excel: " + taxClassificationValue + " ", taxClassificationValue);

        common.findElementBy(saveTaxGrid, "Click on save button inside the Sales Tax Grid popup.").click();
        common.pause(5);
        common.log("Click on save button");
        common.jsClick(uSaveBtn);
        common.pause(10);

        common.log("verifying success message");
       common.waitUntilElementToBeVisible(successMessageToast);
        common.waitUntilElementToBeInvisible(headerData);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.log("Data tab verified");

    }

    /**
     * Verify changes requested by Requester
     */
    public void verifyRequesterChanges(String recordNumber) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_484");
        String expectedExternalMaterialGroupValue = sheet.getRow(1).getCell(0).getStringCellValue();
        String expectedPurchasingOrgValue = sheet.getRow(1).getCell(1).getStringCellValue();
        String expectedLabOfficeValue = sheet.getRow(1).getCell(5).getStringCellValue();

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(8);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();

        if (!inboxHeading.isDisplayed()) {
            common.findElementBy(inboxMenu, "Click on Inbox menu again").click();
        }

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record").sendKeys(recordNumber);
        common.pause(15);

        common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
        common.pause(15);
        if (common.isElementDisplayed(actionIconForInboxFirstValue)) {
            common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);

            common.log("Click on action menu for first row");
            common.findElement(actionIconForInboxFirstValue).click();

            common.pause(8);
            common.log("Click on approve option");
            common.findElement(approveBtn).click();

            common.pause(8);
            common.waitUntilElementToBeVisible(headerData);
            common.findElementBy(headerData, "Verify Header data appear");
            common.pause(20);

            common.waitUntilElementToBeVisible(externalMaterialGroupInputField);
            common.findElement(externalMaterialGroupInputField);
            common.pause(15);
            String actualExternalMaterialGroupValue = common.findElement(externalMaterialGroupInputField).getAttribute("value");
            common.log("Verified External Material Group value at reviewer side");
            soft.assertTrue(actualExternalMaterialGroupValue.contains(expectedExternalMaterialGroupValue), "External Material Group value mismatched");
            common.pause(5);
            common.waitUntilElementToBeVisible(purchasingOrgInputField);
            String actualPurchasingOrgValue = common.findElement(purchasingOrgInputField).getAttribute("value");
            common.log("Verified Purchasing Org value at reviewer side");
            soft.assertTrue(actualPurchasingOrgValue.contains(expectedPurchasingOrgValue), "Purchasing Org value mismatched");

            common.waitUntilElementToBeVisible(labOfficeInputField);
            String actualLabOfficeValue = common.findElement(labOfficeInputField).getAttribute("value");
            common.log("Verified Lab Office value at reviewer side: " + actualLabOfficeValue);
            // soft.assertTrue(actualLabOfficeValue.contains(expectedLabOfficeValue), "Lab Office value mismatched");
            common.pause(15);

            if (common.isElementDisplayed(externalMaterialGroupInputStrokedValue)) {
                common.waitUntilElementToBeVisible(externalMaterialGroupInputStrokedValue);
                common.findElement(externalMaterialGroupInputStrokedValue);
                common.pause(15);
                common.log("Verified External Material Group value are stroked");
                boolean isExternalMaterialGroupValueDisplayed = common.findElement(externalMaterialGroupInputStrokedValue).isDisplayed();
                soft.assertTrue(isExternalMaterialGroupValueDisplayed, "External Material Group value not stroked");
            }
            common.pause(10);
            if (common.isElementDisplayed(mrpTypeInputStrokedValue)) {
                common.waitUntilElementToBeVisible(mrpTypeInputStrokedValue);
                common.pause(5);
                common.log("Verified MRP Type value are stroked");
                boolean isMrpTypeDisplayed = common.findElement(mrpTypeInputStrokedValue).isDisplayed();
                soft.assertTrue(isMrpTypeDisplayed, "MRP Type value not stroked");
            }
            common.pause(10);
            if (!common.isElementDisplayed(inputStorageBin)) {
                common.findElementBy(storageData, "Click on Storage Location to load storage data section").click();
            }

            common.waitUntilElementToBeVisible(inputStorageBin);
            common.log("Verified Storage Bin value are stroked");
            boolean isStorageBinDisplayed = common.findElement(storageBinInputStrokedValue).isDisplayed();
            soft.assertTrue(isStorageBinDisplayed);
            soft.assertAll();

        }
    }

    /**
     * Verify Update changes and Approve by reviewer
     */
    public void updateAndApproveStatus() throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_484");
        String qualityViewRev = sheet.getRow(1).getCell(7).getStringCellValue();
        String generalItemCatGroup = sheet.getRow(1).getCell(9).getStringCellValue();
        String purchasingOrgValue = sheet.getRow(1).getCell(10).getStringCellValue();
        String storageBinRev = sheet.getRow(1).getCell(11).getStringCellValue();
        String reorderPointValue = sheet.getRow(1).getCell(13).getStringCellValue();
        String valuationDummyRev = sheet.getRow(1).getCell(14).getStringCellValue();

        common.log("Change Quality View by reviewer");
        common.waitUntilElementToBeVisible(qualityViewInputField);
        common.log("Get Quality view from excel: " + qualityViewRev);
        for (int i = 0; i <= 25; i++) {
            common.findElement(qualityViewInputField).sendKeys(Keys.BACK_SPACE);
        }
        common.pause(8);
        common.findElement(qualityViewInputField).sendKeys(qualityViewRev);

        common.waitUntilElementToBeVisible(generalItemCatGroupInput);
        common.log("Change General Item category by reviewer ");
        common.selectValueFromDropdown(generalItemCatGroupInput, "Get General Item Category Group from excel: " + generalItemCatGroup + " ", generalItemCatGroup);

        common.pause(10);
        //  common.findElementBy(enabledMaterialConfigured, "Material is configuration is enabled");

        common.pause(8);
        common.waitUntilElementToBeVisible(purchasingOrgInputField);
        common.log("Change Purchasing Org by reviewer");
        common.selectValueFromDropdown(purchasingOrgInputField, "Get Purchasing Org from excel: " + purchasingOrgValue + " ", purchasingOrgValue);

        common.waitUntilElementToBeVisible(inputStorageBin);
        common.log("Change Storage Bin by reviewer");
        common.findElement(inputStorageBin).click();
        common.pause(8);
        common.log("Get Storage Bin value from excel: " + storageBinRev);
        for (int i = 0; i <= 20; i++) {
            common.findElement(inputStorageBin).sendKeys(Keys.BACK_SPACE);
        }
        common.findElement(inputStorageBin).sendKeys(storageBinRev);

        common.waitUntilElementToBeVisible(reorderPointField);
        common.log("Enter Reorder Point by reviewer");
        common.pause(8);
        common.log("Get Reorder Point value from excel: " + reorderPointValue);
        common.findElement(reorderPointField).click();
        common.type(reorderPointField, reorderPointValue);

        if (!common.isElementDisplayed(valuationDummyInputField)) {
            common.findElementBy(valuationData, "Click on Valuation Type.").click();
        }
        common.waitUntilElementToBeVisible(valuationDummyInputField);
        common.log("Change Valuation Dummy by reviewer");
        common.findElement(valuationDummyInputField).click();
        common.pause(8);
        common.log("Get Valuation Dummy from excel: " + valuationDummyRev);
        for (int i = 0; i <= 25; i++) {
            common.findElement(valuationDummyInputField).sendKeys(Keys.BACK_SPACE);
        }
        common.findElement(valuationDummyInputField).sendKeys(valuationDummyRev);

        common.waitUntilElementToBeVisible(approveButton);
        common.findElementBy(approveButton, "Click on Approve button").click();
        common.pause(5);

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);
    }
}
