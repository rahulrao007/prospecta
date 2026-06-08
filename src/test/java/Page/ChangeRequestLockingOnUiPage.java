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

public class ChangeRequestLockingOnUiPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    LoginPage loginPage;

    public ChangeRequestLockingOnUiPage(WebDriver driver) throws Exception {
        super(driver);
        SoftAssert softAssert = new SoftAssert();
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        loginPage = new LoginPage(driver);
    }

    public void clickOnData() {
        common.waitForElementToBeVisible(dataTab, 20);
        common.jsClick(dataTab);
        common.log("Click on data tab");
    }

    public void searchDataset() {
        common.waitUntilElementToBeVisible(searchDataAtDataTab);
        common.waitUntilElementToBeClickable(searchDataAtDataTab);
        common.jsClick(searchDataAtDataTab);
        common.findElement(searchDataAtDataTab).sendKeys("Material Master");
    }

    public void materialMasterData() {
        common.waitUntilElementToBeVisible(materialMasterData);
        common.waitUntilElementToBeClickable(materialMasterData);
        common.findElementBy(materialMasterData, "Click on material master dataset").click();
    }

    public void searchFlow() {
        common.waitUntilElementToBeVisible(searchFlowbtn);
        common.waitUntilElementToBeClickable(searchFlowbtn);
        common.findElementBy(searchFlowbtn, "Search Flow").click();
        common.findElement(searchFlowbtn).sendKeys("FlowForAutomation");
        common.waitUntilElementToBeClickable(flowForAutomation);
        common.findElementBy(flowForAutomation, "Click on flow").click();
    }

    public String fillValuesInFields() {
        common.waitUntilElementToBeVisible(materialType);
        common.endTime("Material type field");
        common.findElement(materialType).click();
        common.waitUntilElementToBeVisible(dropValue);
        common.type(materialType, "ERSA");
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);
        common.waitUntilElementToBeClickable(automationNumberField);
        String automationNumber = common.generateRandomNumber(6);
        common.findElement(automationNumberField).sendKeys(automationNumber);
        return automationNumber;
    }

    public void clickOnSubmit() {
        common.waitUntilElementToBeVisible(submitBtn);
        common.waitUntilElementToBeClickable(submitBtn);
        common.findElementBy(submitBtn, "Search Flow").click();
    }

    public void clickOnHomeTab() {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
    }

    public void tasksButtonOnHome() {
        common.waitUntilElementToBeClickable(homeTabTasksBttn);
        common.jsClick(homeTabTasksBttn);
        common.jsClick(homeTabTasksBttn);
        common.waitUntilElementToBeVisible(myTasks);
    }

    public void approveTheRecord() {
        common.waitUntilElementToBeVisible(threeDotRequestedByAT85);
        common.waitUntilElementToBeClickable(threeDotRequestedByAT85).click();
        common.waitUntilElementToBeVisible(approveButtonApprover);
        common.waitUntilElementToBeClickable(approveButtonApprover).click();
        common.waitUntilElementToBeVisible(approveButton);
        common.waitUntilElementToBeClickable(approveButton).click();
        common.waitUntilElementToBeInvisible(recordCreationSuccessfully);
        common.waitUntilElementToBeClickable(dataTab).click();
        common.log("approve the record");
    }

    public void editTheRecord() {
        for (int counter = 0; counter < 10; counter++) {
            try {
                common.refreshPage();
                common.pause(20);
                common.waitForElementToBeClickable(threeDotLatestRecord, 40);
                common.jsClick(threeDotLatestRecord);
                common.waitForElementToBeClickable(edit, 40).click();
                break;
            } catch (Exception e) {
                common.log("Attempt " + (counter + 1) + " failed: " + e.getMessage());
            }
        }

    }





    public void checkCRValidation(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(threeDotLatestRecord);
        common.waitUntilElementToBeClickable(threeDotLatestRecord);
        common.jsClick(threeDotLatestRecord);
        common.waitUntilElementToBeClickable(edit);
        common.jsClick(edit);

        softAssert.assertEquals(common.waitUntilElementToBeVisible(changeRequestLock).getText(), "An active change request exists for this dataset\n" +
                "As per the dataset settings only one change request can be initiated at a time. Please allow the current request to be completed and try again later.");
        common.waitUntilElementToBeVisible(threeDotLatestRecord);
        common.waitUntilElementToBeClickable(threeDotLatestRecord);
        common.jsClick(threeDotLatestRecord);
    }

    public void oneViewValidation(String recordNumber, SoftAssert softAssert) throws Exception {
        common.log("one view validation");

        common.waitForElementToBeClickable(searchButton, 20);
        common.type(searchButton, recordNumber);
        common.waitUntilElementToBeClickable(openSearchedRecord).click();
        common.waitUntilElementToBeClickable(changeRequestBtn).click();

        softAssert.assertEquals(common.waitUntilElementToBeVisible(changeRequestLock).getText(), "An active change request exists for this dataset\n" +
                "As per the dataset settings only one change request can be initiated at a time. Please allow the current request to be completed and try again leter.");
    }

    public void clickOnCRLockingButton() {
        common.waitUntilElementToBeClickable(changeRequestBtn);
        common.jsClick(changeRequestBtn);
    }

    public void searchFlowForParentCreation() {
        common.waitForElementToBeClickable(driver, newRecordBtn, 20);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);
        common.waitUntilElementToBeVisible(searchFlowbtn);
        common.waitUntilElementToBeClickable(searchFlowbtn);
        common.findElementBy(searchFlowbtn, "Search Flow").click();
        common.findElement(searchFlowbtn).sendKeys("ChildFlowForAutomation");
        common.waitUntilElementToBeClickable(childFlowForAutomation);
        common.findElementBy(childFlowForAutomation, "Click on flow").click();
    }

    public void fillDataInChild() {
        common.waitForElementToBeVisible(childRecord, 20).click();
        common.waitForElementToBeVisible(createNewButtonEquipmentMaster, 20).click();
        common.waitForElementToBeVisible(PirValue, 20).click();
        common.findElement(PirValue).sendKeys(common.generateRandomNumber(6));
    }

    public void searchDatasetPurchase() {
        common.refreshPage();
        common.waitUntilElementToBeVisible(searchDataAtDataTab);
        common.waitUntilElementToBeClickable(searchDataAtDataTab);
        common.findElementBy(searchDataAtDataTab, "Search dataset").click();
        common.findElement(searchDataAtDataTab).sendKeys("Purchase Info Record");
    }

    public void purchasedata() {
        common.waitUntilElementToBeVisible(purchaseDataset);
        common.waitUntilElementToBeClickable(purchaseDataset);
        common.findElementBy(purchaseDataset, "Click on purchase dataset").click();
    }

        public void openPurchaseInfo() {
        common.waitForElementToBeVisible(editPurchaseInfo, 40);
        //common.pause(10);
        common.jsClick(editPurchaseInfo);
        common.waitUntilElementToBeVisible(saveButtonFilterPopup);
        common.waitUntilElementToBeClickable(saveButtonFilterPopup).click();
        common.waitUntilElementToBeInvisible(validationForApproveRecord);
        common.log("edit the record");
        common.waitUntilElementToBeInvisible(validationForEditRecord);
    }

    public void selectPurchaseData() {
        common.waitUntilElementToBeVisible(searchDataAtDataTab);
        common.waitUntilElementToBeClickable(searchDataAtDataTab);
        common.jsClick(searchDataAtDataTab);
        common.findElement(searchDataAtDataTab).sendKeys("Material Master");
    }

        public void openChild(SoftAssert softAssert) {
        common.waitForElementToBeClickable(childFlowForAutomation,40);
        common.jsClick(childFlowForAutomation);
        common.waitForElementToBeClickable(ClickchildRecord, 40);
        common.jsClick(ClickchildRecord);
        common.waitUntilElementToBeVisible(saveButtonFilterPopup);
        common.waitUntilElementToBeClickable(saveButtonFilterPopup).click();
        boolean isValidationVisible = common.waitForElementToBeVisible(activeChangeChld, 50).isDisplayed();
        softAssert.assertTrue(isValidationVisible, activeChangeChld + " validation should be visible");
        common.log(activeChangeChld + " validation is visible");
        common.waitForElementToBeClickable(crossIconNewRecord,20).click();
    }
}
