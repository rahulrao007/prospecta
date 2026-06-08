package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.io.IOException;

public class ParallelRejectionFlow extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;

    CreationOfParentWithChild creationOfParentWithChild;

    public ParallelRejectionFlow(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void verifyParallelRejectionInFlow_Initiator() throws Exception {

        XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-554");
        SoftAssert softAssert = new SoftAssert();

        goToMaterialMaster();

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);
        common.waitUntilElementToBeVisible(flowSearchInputField);
        common.endTime("flow list");
        common.type(flowSearchInputField, "Parallel Flow Rejection");
        common.pause(10);
        common.waitUntilElementToBeVisible(parallelFlowRejection);
        common.findElementBy(parallelFlowRejection, "Parallel Flow Rejection is clicked").click();
        common.pause(10);

        //material type,
        common.waitUntilElementToBeVisible(materialType);
        common.selectValueFromDropdown(materialType, "material type", sheet, 1, 0);
        creationOfParentWithChild.setMaterialType(sheet.getRow(1).getCell(0).getStringCellValue());
        common.log("material type filled");

        //price field
        String price = common.generateRandomNumber(2);
        common.type(priceField, price);
        creationOfParentWithChild.setPrice(price);
        common.log("Price field is set " + price);

        // industry sector
        String industrySec = sheet.getRow(1).getCell(1).getStringCellValue();
        common.selectValueFromDropdown(industrySector, "Industry Sector", sheet, 1, 1);
        creationOfParentWithChild.setIndustrySector(industrySec);
        common.log("Industry Sector field is set " + industrySec);
        common.pause(15);

        // automation number
        common.waitUntilElementToBeVisible(automationNumber);
        String aNumber = common.generateRandomNumber(8);
        common.type(automationNumber, aNumber);
        common.log("Automation number " + aNumber);
        creationOfParentWithChild.setAutomationNumber(aNumber);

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

        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.pause(10);
        common.log("Search new record by automation number " + aNumber);
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.type(searchPlaceHolder, creationOfParentWithChild.getAutomationNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Searching Record " + creationOfParentWithChild.getAutomationNumber()).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(firstValueMaterialMaster);
        String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
        creationOfParentWithChild.setGetRecordNumber(strFirstValue);
        if (!StringUtils.isBlank(strFirstValue)) {
            common.log("First value of Material master table: " + strFirstValue);
        }

        common.pause(10);
        viewProcessLogChangesInitiator(softAssert);

    }

    public void verifyParallelRejectionInFlow_ParallelRequester() throws Exception {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();
        viewProcesslogChangesParallelRequester(softAssert);

    }

    public void verifyParallelRejectionInFlow_ParallelReviewer() throws IOException {

        XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-554");
        SoftAssert softAssert = new SoftAssert();

        // Sending Record for Correction
        common.log("Sending Record for Correction");
        sendForCorrection();
        viewProcessLogChangesParallelReviewerCorrection(softAssert);

    }

    public void verifyParallelRejectionInFlow_ParallelRequester_myRequest() throws Exception {
        XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-554");
        SoftAssert softAssert = new SoftAssert();
        common.log("Click on  My_Request menu");
        common.waitUntilElementToBeVisible(myReqTab);
        common.findElement(myReqTab).click();
        common.log("Enter Record Number: " + creationOfParentWithChild.getGetRecordNumber());
        // same locator for search box as inbox 
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.log("Searching Record Number " + creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.findElementBy(firstIconMyRequestTab, "Click on action icon for first value").click();
        common.pause(8);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(materialGroup);

        common.log("change price ");
        String price = common.generateRandomNumber(2);
        common.fieldClear(priceField, "Clear the existing value from price");
        common.log("New price value " + price);
        common.type(priceField, price);
        creationOfParentWithChild.setPrice(price);

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);

        common.pause(5);

        viewProcesslogChangesParallelRequester(softAssert);

    }

    public void verifyParallelRejectionInFlow_ParallelReviewerV1() throws Exception {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();
        viewProcesslogChangesParallelRequester(softAssert);
    }

    public void verifyParallelRejectionInFlow_ParallelReqApprover() throws Exception {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();
        viewProcesslogChangesParallelRequester(softAssert);
    }

    public void verifyParallelRejectionInFlow_ParallelTwoUser() throws Exception {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();
        viewProcesslogChangesParallelRequester(softAssert);
    }

    public void verifyParallelRejectionInFlow_AutoReviewer() throws Exception {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();
        viewProcesslogChangesParallelRequester(softAssert);
    }

    public void verifyParallelRejectionInFlow_ParallelNS1() throws Exception {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();
        viewProcesslogChangesParallelRequester(softAssert);
    }

    public void verifyParallelRejectionInFlow_ParallelNS2() throws Exception {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();
        viewProcesslogChangesParallelRequester(softAssert);
    }

    public void verifyParallelRejectionInFlow_AutoApprover() throws IOException {

        SoftAssert softAssert = new SoftAssert();
        approveRecord();

        viewProcessLogChangesFinal(softAssert);
    }

    private void viewProcessLogChangesFinal(SoftAssert softAssert) {

        goToMaterialMaster();
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Searching Record " + creationOfParentWithChild.getGetRecordNumber()).click();
        common.pause(10);

        String status = common.findElement(statusOfRecord).getText();
        common.log("Process Log Status is : " + status);
        softAssert.assertEquals(status, "System");
        common.pause(5);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.findElementBy(viewProcessLogOption, "Click on Process logs").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.isElementDisplayed(processInstanceDiagramButton);
        common.waitUntilElementToBeVisible(processInstanceDiagramButton);
        common.findElement(processInstanceDiagramButton).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(flowDiagramCloseIcon);
        common.jsClick(flowDiagramCloseIcon);
        common.pause(5);

        common.waitUntilElementToBeVisible(processLogTitle);
        String pLog = common.findElement(processLogTitle).getText();
        common.log("Process Log Title is : " + pLog);

        common.findElement(processLogTitle).click();
        common.log("Click on view change");
        common.findElement(completedViewProcessLog).click();
        common.pause(15);

        Boolean header = common.isElementDisplayed(headerData);
        common.log("Title is Header data :  >>" + header);

        common.pause(10);
        if (header) {
            common.findElement(headerData).click();
            common.pause(5);

            String pricebefore = common.findElement(priceBefore).getText();
            String priceafter = common.findElement(priceAfter).getText();
            // price before
            common.log(("Verifying price value show Not Empty in form Before"));

            softAssert.assertEquals(pricebefore, creationOfParentWithChild.getPriceBefore(),
                    "Before price value in form " + common.findElement(priceBefore).getText());

            common.log("Before price value in form \"+common.findElement(priceBefore).getText()");

            // price After
            common.log(("Verifying price value shown correct in form After"));
            softAssert.assertEquals(priceafter, creationOfParentWithChild.getPrice(),
                    "After price value in form " + priceafter);
            common.log("After price value in form \"+priceafter");

            // verify Price before and after is not same
            common.log(("Verifying price value shown are different in  form Before and After"));
            softAssert.assertNotEquals(common.findElement(priceAfter).getText(), common.findElement(priceBefore).getText(),
                    "Before Price Value " + common.findElement(priceBefore).getText()
                            + " After price value in form " + common.findElement(priceAfter).getText());

            common.log("Before Price Value " + common.findElement(priceBefore).getText()
                    + " After price value in form " + common.findElement(priceAfter).getText());
        }
        common.pause(10);

        common.findElementBy(closeIcoForViewChange, "closing view changes.").click();
        common.pause(5);
        common.findElementBy(closeIconForProcessLog, "process log closing.").click();
        common.pause(10);

    }

    private void goToMaterialMaster() {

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
            common.log("Click on view dropdown icon");
            common.jsClick(viewDropDownIcon);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.log("Click on Default view option");
            common.jsClick(defaultViewOption);
            common.pause(5);
        }

    }

    public void viewProcessLogChangesInitiator(SoftAssert softAssert) throws InterruptedException {

        common.refreshPage();
        common.pause(10);
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Searching Record " + creationOfParentWithChild.getGetRecordNumber()).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.findElementBy(viewProcessLogOption, "Click on Process logs").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.isElementDisplayed(processInstanceDiagramButton);
        common.waitUntilElementToBeVisible(processInstanceDiagramButton);
        common.findElement(processInstanceDiagramButton).click();
        common.pause(10);

        common.jsClick(flowDiagramCloseIcon);
        common.pause(5);

        common.waitUntilElementToBeVisible(processLogTitle);
        String pLog = common.findElement(processLogTitle).getText();
        common.log("Process Log Title is : " + pLog);

        common.findElement(processLogTitle).click();

        String status = common.findElement(statusReady).getText();
        common.log("Process Log Status is : " + status);
        softAssert.assertEquals(status, "READY");
        common.pause(5);

        common.log("Click on view change");
        common.findElement(completedViewProcessLog).click();
        common.pause(15);

        Boolean header = common.isElementDisplayed(headerData);
        common.log("Title is Header data :  >>" + header);

        common.pause(15);
        common.findElement(headerData).click();
        common.pause(15);
        // scrolling to price field
        common.scrollToElement(priceBefore);
        common.pause(15);
        // price before
        common.log(("Verifying price value show Empty in form Before"));
        softAssert.assertEquals(common.findElement(priceBefore).getText(), "",
                "Before price value in form " + common.findElement(priceBefore).getText());
        common.pause(15);

        // price After
        common.log(("Verifying price value shown correct in form After"));
        softAssert.assertEquals(common.findElement(priceAfter).getText(), creationOfParentWithChild.getPrice(),
                "After price value in form " + common.findElement(priceAfter).getText());

        common.pause(5);
        common.waitUntilElementToBeVisible(closeIcoForViewChange);
        common.jsClick(closeIcoForViewChange);
//        common.findElementBy(closeIcoForViewChange, "closing view changes.").click();

        common.pause(10);
        common.findElementBy(closeIconForProcessLog, "process log closing.").click();
        common.pause(15);

    }

    // Approval of Record from Inbox
    private void approveRecord() throws IOException {
        XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-554");

        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.waitUntilElementToBeClickable(inboxMenu);
        common.jsClick(inboxMenu);

        if(!inboxHeading.isDisplayed()) {
            common.findElementBy(inboxMenu, "Click on Inbox menu again").click();
        }

        common.log("Enter Record Number: " + creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.pause(5);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();
        common.pause(8);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover);
        common.jsClick(approveButtonApprover);

        common.waitUntilElementToBeVisible(materialGroup);

        common.log("change price ");
        String price = common.generateRandomNumber(2);
        common.fieldClear(priceField, "Clear the existing value from price");
        common.log("New price value " + price);
        common.type(priceField, price);
        creationOfParentWithChild.setPriceBefore(creationOfParentWithChild.getPrice());
        creationOfParentWithChild.setPrice(price);

        common.log("Click on Approve Button");
        common.pause(10);
        common.waitUntilElementToBeVisible(approveButton).click();

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);

    }

    private void viewProcesslogChangesParallelRequester(SoftAssert softAssert) throws Exception {

        goToMaterialMaster();
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Searching Record " + creationOfParentWithChild.getGetRecordNumber()).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.jsClick(viewProcessLogOption);
        common.log("Click on Process logs");
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.isElementDisplayed(processInstanceDiagramButton);
        common.waitUntilElementToBeVisible(processInstanceDiagramButton);
        common.jsClick(processInstanceDiagramButton);
        common.pause(10);
        common.waitUntilElementToBeVisible(flowDiagramCloseIcon);
        common.jsClick(flowDiagramCloseIcon);
        common.pause(5);

        common.waitUntilElementToBeVisible(processLogTitle);
        String pLog = common.findElement(processLogTitle).getText();
        common.log("Process Log Title is : " + pLog);

        common.jsClick(processLogTitle);
        common.pause(30);
        if (common.isElementDisplayed(statusReady)) {
            common.waitUntilElementToBeVisible(statusReady);

            String status = common.findElement(statusReady).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "READY");
            common.pause(5);
        }

        common.log("Click on view change");
        common.findElement(completedViewProcessLog).click();
        common.pause(15);

        Boolean header = common.isElementDisplayed(headerData);
        common.log("Title is Header data :  >>" + header);

        common.pause(10);
        if (header) {
            common.jsClick(headerData);
            common.pause(25);

            if (common.isElementDisplayed(priceBefore)) {

                String pricebefore = common.findElement(priceBefore).getText();
                String priceafter = common.findElement(priceAfter).getText();
                // price before
                common.log(("Verifying price value show Not Empty in form Before"));

                softAssert.assertEquals(pricebefore, creationOfParentWithChild.getPriceBefore(),
                        "Before price value in form " + common.findElement(priceBefore).getText());

                common.log("Before price value in form \"+common.findElement(priceBefore).getText()");

                // price After
                common.log(("Verifying price value shown correct in form After"));
                softAssert.assertEquals(priceafter, creationOfParentWithChild.getPrice(),
                        "After price value in form " + priceafter);
                common.log("After price value in form \"+priceafter");

                // verify Price before and after is not same
                common.log(("Verifying price value shown are different in  form Before and After"));
                softAssert.assertNotEquals(common.findElement(priceAfter).getText(), common.findElement(priceBefore).getText(),
                        "Before Price Value " + common.findElement(priceBefore).getText()
                                + " After price value in form " + common.findElement(priceAfter).getText());

                common.log("Before Price Value " + common.findElement(priceBefore).getText()
                        + " After price value in form " + common.findElement(priceAfter).getText());
            }
        }
        common.pause(10);

        common.log("Closing view changes");
        common.jsClick(closeIcoForViewChange);
        common.pause(10);

        common.log("Close view process log");
        common.jsClick(closeIconForProcessLog);
        common.pause(10);

    }

    private void sendForCorrection() {
        common.log("Click on inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElement(inboxMenu).click();

        common.log("Enter Record Number: " + creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.log("Searching Record Number " + creationOfParentWithChild.getGetRecordNumber());
        common.pause(8);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.findElementBy(firstActionIconForInbox, "Click on action icon for first value").click();

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(materialGroup);
        common.log("Click on my down icon");
        common.waitUntilElementToBeVisible(approveDropDownIcon);
        common.findElement(approveDropDownIcon).click();

        common.pause(5);
        common.log("Click on Send For Correction Option");
        common.jsClick(sendForCorrectionOption);
        common.pause(5);

        common.log("Enter rejection comment");
        common.findElement(rejectionCommentBox).sendKeys("Rejected new record");

        common.log("Click on Submit for rejection Flow");
        common.jsClick(submitButtonRejectionFlow);
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");
    }

    private void viewProcessLogChangesParallelReviewerCorrection(SoftAssert softAssert) {

        goToMaterialMaster();
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
        common.pause(10);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Searching Record " + creationOfParentWithChild.getGetRecordNumber()).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.jsClick(viewProcessLogOption);
        common.log("Click on Process logs");
        common.waitUntilElementToBeVisible(closeIconForProcessLog);

        common.isElementDisplayed(processInstanceDiagramButton);
        common.waitUntilElementToBeVisible(processInstanceDiagramButton);
        common.findElement(processInstanceDiagramButton).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(flowDiagramCloseIcon);
        common.jsClick(flowDiagramCloseIcon);
        common.pause(5);

        common.waitUntilElementToBeVisible(processLogTitle);
        String pLog = common.findElement(processLogTitle).getText();
        common.log("Process Log Title is : " + pLog);

        common.jsClick(processLogTitle);
        common.pause(30);

        if (common.isElementDisplayed(statusSendForCorrection)) {
            common.waitUntilElementToBeVisible(statusSendForCorrection);

            String status = common.findElement(statusSendForCorrection).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertEquals(status, "SEND FOR CORRECTION");
            common.pause(5);
        }
        common.findElementBy(closeIconForProcessLog, "process log closing.").click();
        common.pause(10);

    }

    public void verifyParallelRejectionInFlow_AutoApproverV1() {

        SoftAssert softAssert = new SoftAssert();

        // Sending Record for Correction
        common.log("Sending Record for Correction");
        sendForCorrection();
        viewProcessLogChangesParallelReviewerCorrection(softAssert);

    }

    // To verify record is present in Inbox after rejection from approver step.
    public void verifyParallelRejectionInFlow_ParallelRequesterV1() {

        SoftAssert softAssert = new SoftAssert();

        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.pause(15);

        Boolean flag = common.isElementDisplayed(firstRecordInbox);
        if (flag) {
            common.log("Record is present in Inbox of parallel requester after rejection from approver");
        } else {
            common.log("Record is not present");
        }
        common.waitUntilElementToBeVisible(firstActionIconForInbox);

    }

    public void verifyParallelRejectionInFlow_ParallelReviewerV2() {

        SoftAssert softAssert = new SoftAssert();

        common.log("Click on Inbox menu");
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.log("Enter Record Number: " + creationOfParentWithChild.getGetRecordNumber());
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.pause(15);

        Boolean flag = common.isElementDisplayed(firstRecordInbox);
        if (flag) {
            common.log("Record is present in Inbox of parallel requester after rejection from approver");
        } else {
            common.log("Record is not present");
        }
        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.pause(15);
    }

    public void verifyParallelRejectionInFlow_Initiator_request() throws Exception {

        XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-554");
        SoftAssert softAssert = new SoftAssert();
        common.log("Click on  My_Request menu");
        common.waitUntilElementToBeVisible(myReqTab);
        common.jsClick(myReqTab);
        common.log("Enter Record Number: " + creationOfParentWithChild.getGetRecordNumber());
        // same locator for search box as inbox 
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
        common.log("Searching Record Number " + creationOfParentWithChild.getGetRecordNumber());
        common.pause(8);

        common.waitUntilElementToBeVisible(firstIconMyRequestTab);
        common.findElementBy(firstIconMyRequestTab, "Click on action icon for first value").click();
        common.pause(8);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveButtonApprover).click();

        common.waitUntilElementToBeVisible(materialGroup);

        common.log("change price ");
        String price = common.generateRandomNumber(2);
        common.fieldClear(priceField, "Clear the existing value from price");
        common.log("New price value " + price);
        common.type(priceField, price);
        creationOfParentWithChild.setPrice(price);

        common.log("Click on Approve Button");
        common.waitUntilElementToBeVisible(approveButton).click();

//        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
//        common.log("Message display:  " + successStr);

        common.pause(50);
        common.waitUntilElementToBeClickable(dataTab);

        viewProcesslogChangesParallelRequester(softAssert);

    }
}
