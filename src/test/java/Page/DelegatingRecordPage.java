package Page;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Enums.UserLoginRole;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import contracts.IObjectService;

public class DelegatingRecordPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public DelegatingRecordPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }


    public void verify_default_values_and_create_record(SoftAssert softAssert) throws InterruptedException, IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_437");

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);
        common.pause(10);

        common.waitUntilElementToBeVisible(flowSearchInputField);
        common.pause(10);
        common.findElementBy(flowSearchInputField, "Searching for Sequential Flow WF1").sendKeys("Sequential Flow WF1");
        common.pause(5);
        common.waitUntilElementToBeVisible(sequentialFlowWF1);
        common.jsClick(sequentialFlowWF1);

        common.pause(20);

        common.waitUntilElementToBeVisible(headerData);

        common.log("Firstly verifying Default values of some fields");

        common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField);
        common.scrollToElement(baseUnitOfMeasureInputField);
        String baseUnitValue = common.findElementBy(baseUnitOfMeasureInputField, "Base Unit of Measure").getAttribute("value").split(" -- ")[0].trim();

        String desiredValBaseUnit = sheet.getRow(1).getCell(12).getStringCellValue();
        common.log("Default Value: " + baseUnitValue);
        common.log("Desired Value: " + desiredValBaseUnit);
        softAssert.assertEquals(baseUnitValue, desiredValBaseUnit, "Verifying default value for Base Unit of Measure");
        creationOfParentWithChild.setbaseUnitOfMeasureInputField(baseUnitValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        common.scrollToElement(unitOfWeightFieldInputField);
        String unitOfWeightValue = common.findElementBy(unitOfWeightFieldInputField, "Unit of Weight").getAttribute("value").split(" -- ")[0].trim();

        String desiredValUnitOfWeight = sheet.getRow(1).getCell(13).getStringCellValue();
        common.log("Default Value: " + unitOfWeightValue);
        common.log("Desired Value: " + desiredValUnitOfWeight);
        softAssert.assertEquals(unitOfWeightValue, desiredValUnitOfWeight, "Verifying default value for Unit of Weight");
        creationOfParentWithChild.setUnitOfWeight(unitOfWeightValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(mrpTypeInputField);
        common.scrollToElement(mrpTypeInputField);
        String mrpTypeValue = common.findElementBy(mrpTypeInputField, "MRP Type").getAttribute("value").split(" -- ")[0].trim();

        String desiredValMRPType = sheet.getRow(1).getCell(14).getStringCellValue();
        common.log("Default Value: " + mrpTypeValue);
        common.log("Desired Value: " + desiredValMRPType);
        softAssert.assertEquals(mrpTypeValue, desiredValMRPType);
        creationOfParentWithChild.setMrpType(mrpTypeValue);
        common.pause(10);

        common.log("Now filling fields for completing record creation");
        common.pause(10);

        common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        creationOfParentWithChild.setMaterialType(sheet.getRow(1).getCell(0).getStringCellValue());
        common.selectValueFromDropdown(materialType, "Material Type", sheet.getRow(1).getCell(0).getStringCellValue());
        common.pause(10);

        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            common.findElement(materialType).sendKeys(Keys.CONTROL, "a");
            common.pause(5);
        } else {
            common.findElement(materialType).sendKeys(Keys.META, "a");
            common.pause(5);
        }
        common.findElement(materialType).sendKeys(Keys.DELETE);
        common.pause(5);
        common.jsClick(materialType);
        materialType.sendKeys(creationOfParentWithChild.getMaterialType());
        common.pause(10);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        common.waitUntilElementToBeVisible(materialGroup);
        common.selectValueFromDropdown(materialGroup, "Material Group", sheet.getRow(1).getCell(2).getStringCellValue());
        common.pause(10);
        creationOfParentWithChild.setMaterialGroup(common.findElement(materialGroup).getAttribute("value").split(" -- ")[0].trim());
        common.pause(10);

        common.waitUntilElementToBeVisible(industrySec);
        common.selectValueFromDropdown(industrySec, "Industry Sector", sheet.getRow(1).getCell(1).getStringCellValue());
        common.pause(20);
        creationOfParentWithChild.setIndustrySector(common.findElement(industrySec).getAttribute("value").split(" -- ")[0].trim());
        common.pause(10);

        common.waitUntilElementToBeVisible(classDescriptionInputField);
        common.jsClick(classDescriptionInputField);
        common.pause(10);
        common.log("Class Field in Description: " + sheet.getRow(1).getCell(3).getStringCellValue());
        common.pause(10);
        creationOfParentWithChild.setclassField(sheet.getRow(1).getCell(3).getStringCellValue());
        common.type(classDescriptionInputField, sheet.getRow(1).getCell(3).getStringCellValue());
        common.pause(10);
        common.waitUntilElementToBeVisible(bearingBallClassOption1);
        common.jsClick(bearingBallClassOption1);
        common.pause(20);

        common.waitUntilElementToBeVisible(classAttWidth);
        common.type(classAttWidth, sheet.getRow(1).getCell(6).getStringCellValue());
        creationOfParentWithChild.setAttributeWidth(sheet.getRow(1).getCell(6).getStringCellValue());
        common.pause(10);

        common.waitUntilElementToBeVisible(attType);
        common.type(attType, sheet.getRow(1).getCell(4).getStringCellValue());
        creationOfParentWithChild.setAttributeType(sheet.getRow(1).getCell(4).getStringCellValue());
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttOuterDiameter);
        common.type(classAttOuterDiameter, sheet.getRow(1).getCell(5).getStringCellValue());
        creationOfParentWithChild.setAttributeOutDia(sheet.getRow(1).getCell(5).getStringCellValue());
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttDesignation);
        common.type(classAttDesignation, sheet.getRow(1).getCell(7).getStringCellValue());
        creationOfParentWithChild.setDesignationValue(sheet.getRow(1).getCell(7).getStringCellValue());
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttNoOfRows);
        String rows = common.generateRandomNumber(2);
        common.type(classAttNoOfRows, rows);
        creationOfParentWithChild.setAttributeNoOfRows(rows);
        common.pause(10);

        common.waitUntilElementToBeVisible(classAttBoreDiameter);
        common.type(classAttBoreDiameter, sheet.getRow(1).getCell(9).getStringCellValue());
        creationOfParentWithChild.setBoreDiaValue(sheet.getRow(1).getCell(9).getStringCellValue());
        common.pause(10);

        common.waitUntilElementToBeVisible(attNewLength);
        common.findElement(attNewLength).sendKeys("22");
        common.pause(10);
        common.findElement(attNewLength).sendKeys(Keys.DOWN);
        common.findElement(attNewLength).sendKeys(Keys.ENTER);
        common.pause(10);
        creationOfParentWithChild.setAttributeLength(common.findElement(attNewLength).getAttribute("value").split(" -- ")[0].trim());
        common.pause(10);

        common.waitUntilElementToBeVisible(volumeUnitField);
        common.type(volumeUnitField, "1");
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
        common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
        creationOfParentWithChild.setVolumeUnit(common.findElement(volumeUnitField).getAttribute("value").split(" -- ")[0].trim());
        common.pause(10);

        String automateNum = common.generateRandomNumber(8);
        common.waitUntilElementToBeVisible(automationNumber);
        common.type(automationNumber, automateNum);
        creationOfParentWithChild.setAutomationNumber(automateNum);
        common.pause(10);

        common.waitUntilElementToBeVisible(reorderPointField);
        common.type(reorderPointField, "26");
        creationOfParentWithChild.setReorderPoint("26");
        common.pause(10);

        common.waitUntilElementToBeVisible(maximumStockLevel);
        common.type(maximumStockLevel, "30");
        creationOfParentWithChild.setMaximumStockLevel("30");
        common.pause(10);

        // Storage Data Tab: Need to be removed once issue is resolved
        common.waitUntilElementToBeVisible(storageData);
        common.jsClick(storageData);
        common.pause(15);
        common.jsClick(storageLocation);
        common.pause(10);

        common.waitUntilElementToBeVisible(jumpTo);
        common.jsClick(jumpTo);
        common.waitUntilElementToBeVisible(storageDataButtonInsideDropdown);
        common.jsClick(storageDataButtonInsideDropdown);

        common.waitUntilElementToBeVisible(storageDataSection);

        common.waitUntilElementToBeVisible(plantDataTreeIcon);
        common.log("Adding new Plant Hierarchy");
        common.jsClick(plantDataTreeIcon);
        common.pause(5);

        common.waitUntilElementToBeVisible(plant0002Plus);
        common.pause(5);
        common.findElementBy(plant0002Plus, "Selecting Plant 002").click();
        common.pause(20);

        common.waitUntilElementToBeVisible(reorderPoint);
        common.type(reorderPoint, "26");
        common.pause(10);

        common.waitUntilElementToBeVisible(maximumStockLevel);
        common.type(maximumStockLevel, "30");
        common.pause(10);

        // Storage Data Tab: Need to be removed once issue is resolved
        common.waitUntilElementToBeVisible(storageData);
        common.jsClick(storageData);
        common.pause(15);

        common.waitUntilElementToBeVisible(storageLocation);
        common.jsClick(storageLocation);
        common.pause(20);

        common.waitUntilElementToBeVisible(jumpTo);
        common.findElement(jumpTo).click();
        common.waitUntilElementToBeVisible(storageDataButtonInsideDropdown);
        common.findElement(storageDataButtonInsideDropdown).click();

        common.waitUntilElementToBeVisible(storageDataSection);

//		common.waitUntilElementToBeVisible(storageBin);
//		storageBin.click();
//		common.findElement(storageBin).sendKeys("Ini Bin");

        common.waitUntilElementToBeVisible(shortDesc);
        String shortD = common.findElement(shortDesc).getAttribute("value");
        creationOfParentWithChild.setShortDesc(shortD);
        common.log("Short Description Generated: " + shortD);

        common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);
        String longD = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        creationOfParentWithChild.setLongDesc(longD);
        common.log("Long Description Generated: " + longD);
        common.pause(5);

        common.log("Click on Submit button");
        common.jsClick(submitButton);
//		common.waitUntilElementToBeVisible(successMessageToast);
//		String successMsg = common.findElement(successMessageToast).getText();
//		common.log("Message displayed on submitting record: " + successMsg);
//		softAssert.assertEquals(successMsg, "Record creation request saved successfully");
        common.pause(40);

        common.waitUntilElementToBeInvisible(headerData);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Data tab verified");
        common.pause(10);

        common.log("Click on Material Master from left side");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");
        common.pause(10);
        search.sendKeys(Keys.BACK_SPACE);
        common.jsClick(materialMaster);

        if (!common.isDisplayed(defaultViewOption)) {
            common.findElementBy(viewDropDownIcon, "Click on Dropdown to select desired view").click();
            common.pause(10);
            common.findElementBy(defaultViewOption, "Select default view").click();
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(automateNum);
        common.pause(20);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply").click();
        common.pause(30);

        verify_Record_Data_Summary_Page(softAssert);

        common.pause(20);

    }

    public void claim_and_delegate_from_reviewer(SoftAssert softAssert, boolean isAuthorize) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home tab");

        if(!common.isElementDisplayed(homeTabHeading)){
            common.jsClick(homeTab);
            common.log("Click on Home tab again");
        }

        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.pause(10);

        if(!common.isElementDisplayed(inboxHeading)) {
            common.findElementBy(inboxMenu, "Click on Inbox menu again").click();
        }

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search the record: " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on ellipsis icon for first record");
        common.pause(10);
        common.log("Claiming the record");
        common.jsClick(claim);
        common.pause(5);

        common.waitUntilElementToBeVisible(successMessageToast);
        String claimMessage = common.findElement(successMessageToast).getText();
        softAssert.assertEquals(claimMessage, "The request has been claimed and moved to My requests folder");
        common.pause(10);

        common.waitUntilElementToBeVisible(myReqTab);
        common.jsClick(myReqTab);
        common.log("Go to My requests tab");

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Searching Claimed Record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.jsClick(firstIconMyRequestTab);
        common.pause(10);

        common.waitUntilElementToBeVisible(delegateOption);
        common.jsClick(delegateOption);
        common.log("Click on delegate option");

        common.log("Firstly, cancelling Delegate Request");
        common.waitUntilElementToBeVisible(cancelButtonDelegatePopup);
        common.jsClick(cancelButtonDelegatePopup);
        common.pause(10);

        common.waitForElementToBeClickable(driver, firstIconMyRequestTab, 5);
        common.jsClick(firstIconMyRequestTab);
        common.waitUntilElementToBeVisible(delegateOption);
        common.jsClick(delegateOption);
        common.log("Click on Delegate option");
        common.pause(10);

        common.waitUntilElementToBeVisible(selectUserDropdown);
        common.moveToElementAndClick(selectUserDropdown);
        if (isAuthorize) {
            common.findElement(selectUserDropdown).sendKeys("auto_869_testing_258@yopmail.com");
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
            common.type(selectUserDropdown,"auto_869_testing_258@yopmail.com");
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
        } else {
            common.findElement(selectUserDropdown).sendKeys("auto_698_testing_842@yopmail.com");
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
            common.type(selectUserDropdown,"auto_698_testing_842@yopmail.com");
            selectUserDropdown.sendKeys(Keys.BACK_SPACE);
        }
        common.pause(20);

        common.waitUntilElementToBeVisible(firstOptionSelectUserDropdown);
        common.jsClick(firstOptionSelectUserDropdown);
        common.pause(10);

        common.waitUntilElementToBeVisible(commentBox);
        common.findElement(commentBox).sendKeys("Please check this Record");
        common.pause(10);

        common.waitUntilElementToBeVisible(confirmButtonDelegatePopup);
        common.jsClick(confirmButtonDelegatePopup);
        common.log("Click on Confirm button");

        common.waitUntilElementToBeVisible(successMessageToast);
        String delegateSuccessMessage = common.findElement(successMessageToast).getText();
        common.log("Message Displayed on Delegating Record: " + delegateSuccessMessage);
        softAssert.assertEquals(delegateSuccessMessage, "Request has been successfully delegated");
        common.pause(10);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply").click();

        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.jsClick(viewProcessLogOption);
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitle);
        common.jsClick(processLogTitle);
        common.pause(10);

        common.waitUntilElementToBeVisible(currentTaskOwnerProcessLog);
        String owner = common.findElement(currentTaskOwnerProcessLog).getText();
        common.log("Task Owner after Delegating the Record: " + currentTaskOwnerProcessLog);
        if (isAuthorize) {
            softAssert.assertEquals(owner, "auto_869_testing_258@yopmail.com", "Verifying Task owner after Delegating Record");
        } else {
            softAssert.assertEquals(owner, "auto_698_testing_842@yopmail.com", "Verifying Task owner after Delegating Record");
        }

        if (common.findElement(statusReserved).isDisplayed()) {
            String status = common.findElement(statusReserved).getText();
            common.log("Current Status: " + status);
            softAssert.assertEquals(status, "RESERVED", "Verifying Status after Delegating Record");
        }

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.jsClick(closeIconForProcessLog);

        common.pause(10);

    }

    public void approve_Record_From_Reviewer_Step_With_Changes(SoftAssert softAssert, Boolean isChange, IObjectService objectServices) throws IOException {

        objectServices.loginPage().SignIn(UserLoginRole.REVIEWER4, tenant1Option);

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home tab");

        common.waitUntilElementToBeVisible(myReqTab);
        common.jsClick(myReqTab);
        common.jsClick(myReqTab);
        common.log("Go to My requests tab");
        common.pause(10);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search record: " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.log("Click on action icon for first record");
        common.jsClick(firstIconMyRequestTab);
        common.pause(20);

        if (!isChange) {
            common.waitUntilElementToBeVisible(unclaim);
            common.jsClick(unclaim);
            common.waitUntilElementToBeVisible(successMessageToast);
            String unclaimedMessage = common.findElement(successMessageToast).getText();
            common.log("Message shown when we unclaimed the record: " + unclaimedMessage);
            softAssert.assertEquals(unclaimedMessage, "The request has been unclaimed and moved to inbox folder");
            common.pause(10);

            common.waitUntilElementToBeVisible(inboxMenu);
            common.jsClick(inboxMenu);
            common.log("Go to Inbox menu");

            common.waitUntilElementToBeVisible(searchBoxInboxMenu);
            common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
            common.pause(10);

            common.waitUntilElementToBeVisible(firstActionIconForInbox);
            common.log("Click on first action icon for Inbox");
            common.jsClick(firstActionIconForInbox);
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.jsClick(viewProcessLogOption);
        common.log("Click on process log option");
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitle);
        common.jsClick(processLogTitle);
        if (isChange) {
            if (common.findElement(statusReserved).isDisplayed()) {
                String reservedStatus = common.findElement(statusReserved).getText();
                common.log("Current status of Task in Inbox: " + reservedStatus);
                softAssert.assertEquals(reservedStatus, "RESERVED");
                common.pause(10);
            }
        } else {
            if (common.findElement(statusReady).isDisplayed()) {
                String readyStatus = common.findElement(statusReady).getText();
                common.log("Current status of Task in Inbox: " + readyStatus);
                softAssert.assertEquals(readyStatus, "READY");
                common.pause(10);
            }
        }

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.jsClick(closeIconForProcessLog);
        common.log("Close the process logs");
        common.pause(20);

        if (common.isElementDisplayed(firstActionIconForInbox)) {
            common.findElement(firstActionIconForInbox).click();
            common.log("Click on action icon");
        } else {
            common.jsClick(firstIconMyRequestTab);
            common.log("Click on action icon");
        }
        common.pause(10);

        common.log("Click on approve option");
        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);
        common.log("Click on Approve button");

        common.waitUntilElementToBeVisible(headerData);
        common.log("Verify header data");
        common.pause(10);

        if (isChange) {
            common.waitUntilElementToBeVisible(generalItemCatGroupInput);
            common.jsClick(generalItemCatGroupInput);
            common.selectValueFromDropdown(generalItemCatGroupInput, "General Item Cat. Group", "0005");
            creationOfParentWithChild.setGeneralItemCaGroup("0005");
            common.pause(10);
        } else {
            common.waitUntilElementToBeVisible(generalItemCatGroupInput);
            common.jsClick(generalItemCatGroupInput);
            common.selectValueFromDropdown(generalItemCatGroupInput, "General Item Cat. Group", "0004");
            creationOfParentWithChild.setGeneralItemCaGroup("0004");
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(approverButton);
        common.jsClick(approverButton);
        common.log("Click on Approve");


//		common.waitUntilElementToBeVisible(successMessageToast);
//		String approvedMessage = common.findElement(successMessageToast).getText();
//		common.log("Message displayed on Approving the Record: " + approvedMessage);
//		softAssert.assertEquals(approvedMessage, "Inbox request saved successfully");
        common.pause(5);

        common.waitUntilElementToBeInvisible(headerData);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");

        if(!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(20);
        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on Dropdown to select desired view").click();
            common.pause(10);
            common.findElementBy(defaultViewOption, "Select default view").click();
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applySearch);
        common.jsClick(applySearch);
        common.log("Click on apply");

        common.waitUntilElementToBeVisible(firstRecord);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on ellipsis icon for first record");
        common.pause(10);

        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.jsClick(viewProcessLogOption);
        common.log("Click on View Process log");
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitle);
        common.jsClick(processLogTitle);
        common.log("Click on Process log title");
        common.pause(10);

        common.waitUntilElementToBeVisible(viewChangesReviewer);
        common.jsClick(viewChangesReviewer);
        common.pause(10);

        common.waitUntilElementToBeVisible(generalItemCatGroupBefore);
        String generalItemBefore = common.findElement(generalItemCatGroupBefore).getText();
        common.log("General Item Group Before: " + generalItemBefore);

        common.findElement(generalItemCatGroupAfter);
        String generalItemAfter = common.findElement(generalItemCatGroupAfter).getText();
        common.log("General Item Group After: " + generalItemAfter);
        softAssert.assertEquals(generalItemAfter, creationOfParentWithChild.getGeneralItemCaGroup(), "Verifying value of General Item Group as passed");
        common.pause(10);
        softAssert.assertNotEquals(generalItemBefore, generalItemAfter, "Checking change in General Item Group");

        common.waitUntilElementToBeVisible(closeIcoForViewChange).click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog).click();
        common.pause(10);

    }

    public void approve_From_Approver_With_Changes(SoftAssert softAssert, Boolean isReject) throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheet("QAA_437");

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home tab");

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElement(inboxMenu).click();
        common.jsClick(inboxMenu);
        common.log("Go to Inbox");
        common.pause(10);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Search the record: " + creationOfParentWithChild.getGetRecordNumber());
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstRecordInInbox);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.jsClick(firstActionIconForInbox);
        common.log("Click on ellipsis icon for first record");
        common.pause(10);

        if (isReject) {
            common.log("Send for correction process.");

            common.log("Click on approve");
            common.jsClick(approveButtonApprover);
            common.pause(5);

            common.log("Click on approve drop-down icon");
            common.waitUntilElementToBeVisible(approveDropDownIcon);
            common.jsClick(approveDropDownIcon);

            common.pause(5);
            common.waitUntilElementToBeVisible(sendForCorrectionOption);
            common.log("Click on Send For Correction Option");
            common.jsClick(sendForCorrectionOption);
            common.pause(5);
//			common.waitUntilElementToBeVisible(sendForCorrectionReviewerOptions);
//            common.findElementBy(sendForCorrectionReviewerOptions, "Reviewer");
            common.pause(5);

            //Commented this as it is new implementation If only isRejectable is configured, it will be in read-only mode

//            common.pause(5);
//            common.findElementBy(sendForCorrectionReviewerOptions, "Click on sendForCorrection Reviewer Options").click();
//            common.pause(5);

            common.waitUntilElementToBeVisible(rejectionCommentBox);
            common.findElementBy(rejectionCommentBox, "Enter rejection comment").sendKeys("Rejected new record");

            common.findElementBy(submitButtonRejectionFlow, "Click on Submit for rejection Flow").click();
            common.pause(30);

            common.waitUntilElementToBeVisible(homeTab);
            common.waitUntilElementToBeClickable(homeTab);
            common.jsClick(homeTab);
            common.log("Click on Home tab");
            common.waitUntilElementToBeVisible(myReqTab);
            common.assertElementPresent(myReqTab);

            common.pause(10);
            common.waitUntilElementToBeVisible(dataTab);
            common.waitUntilElementToBeClickable(dataTab);
            common.jsClick(dataTab);
            common.log("Click on Data tab");
            common.pause(10);

            if(!formsAndRules.isDisplayed()) {
                common.findElementBy(dataTab, "Click on Data tab again").click();
            }

            common.log("Click on Material Master from left side menus");
            common.waitUntilElementToBeVisible(search);
            common.type(search, "Material Master");
            common.pause(10);
            common.jsClick(materialMaster);
            common.pause(10);

            common.waitUntilElementToBeVisible(searchPlaceHolder);
            common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
            common.waitUntilElementToBeVisible(applySearch);
            common.findElementBy(applySearch, "Click on apply").click();
            common.pause(40);

            common.jsClick(actionIconForFirstValue);
            common.log("Click on ellipsis icon for first record");
            common.pause(10);

            common.waitUntilElementToBeVisible(viewPLog);
            common.jsClick(viewPLog);
            common.log("Select process log option");
            common.pause(10);

            common.waitUntilElementToBeVisible(processLogTitle);
            common.jsClick(processLogTitle);
            common.pause(10);

            if (common.findElement(statusReserved).isDisplayed()) {
                String status = common.findElement(statusReserved).getText();
                common.log("Current Status: " + status);
                softAssert.assertEquals(status, "RESERVED", "Verifying Status after Rejecting Record");
            }

            String taskOwnerTasksendForCorrection = common.findElement(taskOwnerSendForCorrection).getText();

            softAssert.assertEquals(taskOwnerTasksendForCorrection, "automate approver");

        } else {
            common.log("Approve process.");

            common.waitUntilElementToBeVisible(approveBtn);
            common.jsClick(approveBtn);
            common.pause(10);

            common.waitUntilElementToBeVisible(headerData);
            common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);

            common.waitUntilElementToBeVisible(classAttOuterDiameter);
            common.fieldClear(classAttOuterDiameter, "Clearing Outer Diameter for adding new value");
            common.type(classAttOuterDiameter, sheet.getRow(2).getCell(5).getStringCellValue());
            creationOfParentWithChild.setAttributeOutDia(common.findElement(classAttOuterDiameter).getAttribute("value"));
            common.log("Changed value of Outer Dia. Attribute: " + creationOfParentWithChild.getAttributeOutDia());

            common.waitUntilElementToBeVisible(classAttBoreDiameter);
            common.fieldClear(classAttBoreDiameter, "Clearing Bore Diameter for adding new value");
            common.type(classAttBoreDiameter, sheet.getRow(2).getCell(9).getStringCellValue());
            creationOfParentWithChild.setBoreDiaValue(common.findElement(classAttBoreDiameter).getAttribute("value"));
            common.log("Changed value of Bore Dia. Attribute: " + creationOfParentWithChild.getBoreDiaValue());

            common.pause(20);
            common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);

            String shortD = common.findElement(shortDesc).getAttribute("value");
            creationOfParentWithChild.setShortDesc(shortD);
            common.log(shortD);
            String longD = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
            creationOfParentWithChild.setLongDesc(longD);

            common.log("New Generated short Description: " + shortD);
            common.log("New Generated Long Description: " + longD);

            common.waitUntilElementToBeVisible(approverButton);
            common.jsClick(approverButton);
            common.log("Click on Approve");
            common.pause(5);

            common.waitUntilElementToBeVisible(successMessageToast);
            String approveMessage = common.findElement(successMessageToast).getText();
            common.log("Message displayed on Submitting the record from Approver: " + approveMessage);
            softAssert.assertEquals(approveMessage, "Inbox request saved successfully");
            common.pause(5);

            common.waitUntilElementToBeVisible(dataTab);
            common.waitUntilElementToBeClickable(dataTab);
            common.jsClick(dataTab);
            common.log("Click on Data tab");
            common.pause(10);

            if(!formsAndRules.isDisplayed()) {
                common.findElementBy(dataTab, "Click on Data tab again").click();
            }

            common.log("Click on Material Master from left side menus");
            common.waitUntilElementToBeVisible(search);
            common.type(search, "Material Master");
            common.waitUntilElementToBeVisible(materialMaster);
            common.jsClick(materialMaster);
            common.pause(10);

            common.waitUntilElementToBeVisible(searchPlaceHolder);
            common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
            common.waitUntilElementToBeVisible(applySearch);
            common.findElementBy(applySearch, "Click on apply").click();

            common.waitUntilElementToBeVisible(firstRecord);
            common.pause(5);
            common.log("Click on ellipsis icon for first record");
            common.jsClick(actionIconForFirstValue);
            common.pause(10);

            common.log("Click on process log option");
            common.jsClick(viewPLog);
            common.pause(10);

            common.waitUntilElementToBeVisible(processLogTitle);
            common.jsClick(processLogTitle);
            common.pause(10);

            common.log("Click on view changes");
            common.jsClick(viewChangesReviewer);
            common.pause(10);

            common.log("Click on Classification Data Header");
            common.waitUntilElementToBeVisible(classificationDataHeader);
            common.jsClick(classificationDataHeader);
            common.pause(10);

            if (!common.isElementDisplayed(extractClassificationdataButton)) {
                common.jsClick(classificationDataHeader);
                common.pause(10);
            }

            common.waitUntilElementToBeVisible(extractClassificationdataButton);
            common.jsClick(extractClassificationdataButton);
            common.pause(10);

            common.waitUntilElementToBeVisible(boreDiaBefore);
            common.pause(10);
            String boreDiaB = common.findElement(boreDiaBefore).getText();
            common.pause(10);
            String boreDiaA = common.findElement(boreDiaAfter).getText();
            common.pause(10);
            softAssert.assertEquals(boreDiaA, creationOfParentWithChild.getBoreDiaValue(), "Verifying Bore Dia. in Change at Approver");

            softAssert.assertNotEquals(boreDiaB, boreDiaA, "Comparing Bore Dia. before and after");
            common.pause(10);

            common.waitUntilElementToBeVisible(outerDiaBefore);
            common.pause(10);
            String outerDiaB = common.findElement(outerDiaBefore).getText();
            common.pause(10);
            String outerDiaA = common.findElement(outerDiaAfter).getText();
            common.pause(10);
            softAssert.assertEquals(outerDiaA, creationOfParentWithChild.getAttributeOutDia(), "Verifying Outer Dia. in Change at Approver");

            softAssert.assertNotEquals(outerDiaB, outerDiaA, "Comparing Outer Dia. before and after");
            common.pause(10);

            common.log("Closing View Details");
            common.waitUntilElementToBeVisible(crossIconViewEmailLogs);
            common.jsClick(crossIconViewEmailLogs);
            common.pause(10);
            common.waitUntilElementToBeVisible(classificationDataHeader);
            common.jsClick(classificationDataHeader);
//			common.findElementBy(closeIcoForViewChange, "Closing View Details").click();
//			common.pause(10);

            common.waitUntilElementToBeVisible(viewDescriptionChanges);
            common.findElementBy(viewDescriptionChanges, "Going for checking Description changes").click();
            common.pause(10);

            common.waitUntilElementToBeVisible(descriptionBeforeChange);
            common.pause(10);
            String descBefore = common.findElement(descriptionBeforeChange).getText();
            common.pause(10);
            common.waitUntilElementToBeVisible(descriptionAfterChange);
            common.pause(10);
            String descAfter = common.findElement(descriptionAfterChange).getText();

            common.log("Description Before change: " + descBefore);
            common.log("Description After change: " + descAfter);
            softAssert.assertNotEquals(descBefore, descAfter, "Comparing Description before and after");
            common.pause(10);

            common.jsClick(crossIconViewEmailLogs);
            common.pause(10);

            common.waitUntilElementToBeVisible(closeIcoForViewChange);
            common.jsClick(closeIcoForViewChange);
            common.pause(10);

//			common.waitUntilElementToBeVisible(closeIcoForViewChange);
//			common.findElement(closeIcoForViewChange).click();
//			common.pause(10);
        }

        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.jsClick(closeIconForProcessLog);
        common.pause(10);

    }

    public void email_Trigerred_To_delegated_User(SoftAssert softAssert, IObjectService objectServices) {

        objectServices.loginPage().SignIn(UserLoginRole.REVIEWER4, tenant1Option);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElement(dataTab).click();
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(20);
        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on Dropdown to select desired view").click();
            common.pause(10);
            common.findElementBy(defaultViewOption, "Select default view").click();
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply").click();

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitle);
        common.jsClick(processLogTitle);
        common.pause(10);

        common.waitUntilElementToBeVisible(viewEmailLogsForDelegate);
        common.jsClick(viewEmailLogsForDelegate);
        common.pause(10);

        common.waitUntilElementToBeVisible(viewEmailLogBody);
        common.jsClick(viewEmailLogBody);
        common.pause(10);

        common.waitUntilElementToBeVisible(viewEmailText);
        String emailBodyText = common.findElementBy(viewEmailText, "Getting the email body text").getText();

        String email = "auto_698_testing_842@yopmail.com";
        String emailBodyTextFromYopmail = checkEmailLogYopmail(email);

        softAssert.assertEquals(emailBodyTextFromYopmail, emailBodyText);

        common.waitUntilElementToBeVisible(viewEmailLogBodyCrossIcon);
        common.jsClick(viewEmailLogBodyCrossIcon);
        common.pause(10);
        common.waitUntilElementToBeVisible(crossIconViewEmailLogs).click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog).click();
        common.pause(10);

    }

    public void chat_Verification_For_delegated_User(SoftAssert softAssert, IObjectService objectServices) {

        objectServices.loginPage().SignIn(UserLoginRole.REVIEWER4, tenant1Option);

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElement(dataTab).click();
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        common.pause(10);

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.log("Click on Material Master from left side");
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(20);
        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on Dropdown to select desired view").click();
            common.pause(10);
            common.findElementBy(defaultViewOption, "Select default view").click();
            common.pause(15);
        }

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply").click();

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.pause(10);

        common.waitUntilElementToBeVisible(chatIcon);
        common.jsClick(chatIcon);
        common.pause(10);

        common.waitUntilElementToBeVisible(chatBody);

        common.waitUntilElementToBeVisible(chatText);
        String chatBodyText = common.findElementBy(chatText, "Getting text from the chat").getText();

        softAssert.assertEquals("Please check this Record", chatBodyText);

        common.findElementBy(viewCommentsCrosIcon, "Click to close view changes").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog).click();
        common.pause(10);

    }

    public void unauthorize_Delegated_User_Dataset_verify(SoftAssert softAssert, IObjectService objectServices) {

        objectServices.loginPage().SignIn(UserLoginRole.REVIEWER3, tenant1Option);

        common.waitUntilElementToBeVisible(myReqTab);
        common.jsClick(myReqTab);
        common.pause(10);

        if(!common.isElementDisplayed(myRrequestHeader)) {
            common.findElementBy(myReqTab, "Click on MyRequest menu again").click();
        }

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(firstRecordInInbox);
        common.pause(5);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(unclaim);
        common.jsClick(unclaim);
        common.waitUntilElementToBeVisible(successMessageToast);
        String unclaimedMessage = common.findElement(successMessageToast).getText();
        common.log("Message shown when we unclaimed the record: " + unclaimedMessage);
        softAssert.assertEquals(unclaimedMessage, "The request has been unclaimed and moved to inbox folder");
        common.pause(10);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitUntilElementToBeClickable(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");
        common.pause(10);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(firstRecordInbox);
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElement(firstActionIconForInbox).click();
        common.log("Click on ellipsis icon of the record");
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButtonApprover);
        common.jsClick(approveButtonApprover);
        common.log("Click on Approve button");
//        common.pause(10);

        String errorText =  common.waitUntilElementToBeVisible(unauthorizedText).getText();
//        String errorText = common.findElement(unauthorizedText).getText();
//        System.out.println(errorText);
        common.log(errorText);

        softAssert.assertEquals("You are not authorized for maintaining data using one or more maintained values in some field in the selected request.", errorText);

    }

    public void verify_Status_Of_Record_Completed(SoftAssert softAssert, IObjectService objectServices) throws Exception {

        objectServices.materialMaster().goToMaterialMasterSection();

        common.findElementBy(searchPlaceHolder, "Searching newly created record").sendKeys(creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply").click();

        common.waitUntilElementToBeVisible(firstRecord);
        common.pause(5);

        common.waitUntilElementToBeVisible(statusOfRecord);
        String currentStatus = common.findElementBy(statusOfRecord, "Checking Record status").getText();
        common.log("Current Status of Record: " + currentStatus);
        softAssert.assertEquals(currentStatus, "System");

        verify_Record_Data_Summary_Page(softAssert);

    }

    private void verify_Record_Data_Summary_Page(SoftAssert softAssert) throws InterruptedException {

        common.log("Verifying the data at summary page.");

        common.waitUntilElementToBeVisible(firstRecord);
        String recordNum = common.findElement(firstRecord).getText();

        common.log("Record created: " + recordNum);
        creationOfParentWithChild.setGetRecordNumber(recordNum);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryOption);
        common.jsClick(summaryOption);

        common.waitUntilElementToBeVisible(sequentialFlowWF1);
        common.findElement(sequentialFlowWF1).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(headerData);
        common.pause(20);

        common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField);
        common.scrollToElement(baseUnitOfMeasureInputField);
        String baseUnitValueSummary = common.findElementBy(baseUnitOfMeasureInputField, "Base Unit of Measure").getAttribute("value").split(" -- ")[0].trim();
        softAssert.assertEquals(baseUnitValueSummary, creationOfParentWithChild.getbaseUnitOfMeasureInputField(), "Verifying Base unit of measure at Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
        common.scrollToElement(unitOfWeightFieldInputField);
        String unitOfWeightValueSummary = common.findElementBy(unitOfWeightFieldInputField, "Unit of Weight").getAttribute("value").split(" -- ")[0].trim();
        softAssert.assertEquals(unitOfWeightValueSummary, creationOfParentWithChild.getUnitOfWeight(), "Verifying unit of weight value at Summary");
        common.pause(20);

        common.waitUntilElementToBeVisible(mrpTypeInputField);
        common.scrollToElement(mrpTypeInputField);
        String mrpTypeValueSummary = common.findElementBy(mrpTypeInputField, "MRP Type").getAttribute("value").split(" -- ")[0].trim();
        softAssert.assertEquals(mrpTypeValueSummary, creationOfParentWithChild.getMrpType(), "Verifying MRP Type at Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(materialType);
        String matType = common.findElement(materialType).getAttribute("value").split(" -- ")[0].trim();
        common.log("Material Type in Summary: " + matType);
        softAssert.assertEquals(matType, creationOfParentWithChild.getMaterialType(), "Verifying Material Type at Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(materialGroup);
        String matGroup = common.findElement(materialGroup).getAttribute("value").split(" -- ")[0].trim();
        common.log("Material Group in Summary: " + matGroup);
        softAssert.assertEquals(matGroup, creationOfParentWithChild.getMaterialGroup(), "Verifying Material Group at Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(industrySec);
        String industry = common.findElement(industrySec).getAttribute("value").split(" -- ")[0].trim();
        common.log("Industry Sector in Summary: " + industry);
        softAssert.assertEquals(industry, creationOfParentWithChild.getIndustrySector(), "Verifying Industry Sector at Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(classDescriptionInputField);
        String classDesc = common.findElement(classDescriptionInputField).getAttribute("value").split(" -- ")[0].trim();
        common.log("Class under Generate Description: " + classDesc);
        softAssert.assertEquals(classDesc, creationOfParentWithChild.getclassField(), "Verifying Class Under Description Generator in Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(shortDesc);
        String shortDSummary = common.findElement(shortDesc).getAttribute("value");
        common.log("Short Description at Summary: " + shortDSummary);
        softAssert.assertEquals(shortDSummary, creationOfParentWithChild.getShortDesc(), "Verifying short description at Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(longDescriptionAutoGenerated);
        String longDSummary = common.findElement(longDescriptionAutoGenerated).getAttribute("value");
        common.log("Long Description at Summary: " + longDSummary);
        softAssert.assertEquals(longDSummary, creationOfParentWithChild.getLongDesc(), "Verifying Long Description at Summary");
        common.pause(10);

        common.waitUntilElementToBeVisible(reorderPoint);
        String reorderPointSummary = common.findElement(reorderPoint).getAttribute("value");
        softAssert.assertEquals(reorderPointSummary, creationOfParentWithChild.getReorderPoint());
        common.pause(10);

        common.waitUntilElementToBeVisible(maximumStockLevel);
        String maximumStockLevelSummary = common.findElement(maximumStockLevel).getAttribute("value");
        softAssert.assertEquals(maximumStockLevelSummary, creationOfParentWithChild.getMaximumStockLevel());
        common.pause(10);

        common.waitUntilElementToBeVisible(plant0001Option);
        softAssert.assertTrue(common.isElementDisplayed(plant0001Option));
        common.waitUntilElementToBeVisible(plant0002Prospecta);
        softAssert.assertTrue(common.isElementDisplayed(plant0002Prospecta));
        common.pause(10);

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.findElement(summaryCloseButton).click();

    }

    private String checkEmailLogYopmail(String email) {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--headless");

        WebDriver driver1 = new ChromeDriver(options);

        common.pause(5);

        driver1.navigate().to("https://yopmail.com"); //2tab

        String emailBodyText = "";

        try {
            common.pause(10);

            if (driver1.findElement(By.xpath("//*[@id='clearbut']")).isDisplayed()) {
                driver1.findElement(By.xpath("//*[@id='clearbut']")).click();
            }

            WebElement emailInput = driver1.findElement(By.xpath("//input[@id='login']"));

            common.pause(10);

            common.waitForElementToBeClickable(driver1, emailInput, 30);

            emailInput.sendKeys(email);

            driver1.findElement(By.xpath("//div[@id='refreshbut']")).click();

            common.pause(10);

            boolean isMailVisible = false;

            for (int i = 0; i < 2; i++) {
                try {
                    isMailVisible = driver1.findElement(By.xpath("//div[@id='messagectn']")).isDisplayed();
                } catch (Exception e) {
                    common.log("Mail not received yet");
                }

                if (isMailVisible) {
                    driver1.findElement(By.xpath("//button[@id='refresh']")).click();
                    common.pause(10);
                    common.log("Refresh inbox to view latest email");
                } else {
                    break;
                }
                common.pause(10);
            }

            driver1.switchTo().frame("ifmail");

            common.pause(10);

            emailBodyText = driver1.findElement(By.xpath("//div[@id='mailctn']//div[@id='mail']//div//div")).getText();

            System.out.println("Email body text " + emailBodyText);

        } catch (Exception e) {
            makeScreenshot(driver1, "Error_While_Email_Body_Text");
        }

        driver1.quit();

        return emailBodyText;

    }

}