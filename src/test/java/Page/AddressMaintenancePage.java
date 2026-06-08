package Page;

import static Page.MyWorkspaceFunctionalityPage.common;
import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import junit.framework.Assert;
import org.apache.commons.lang3.StringUtils;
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
import Utils.Entity.AddressMaintenanceEntity;
import Utils.Enums.UserLoginRole;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class AddressMaintenancePage extends Locators {

    Common common;
    AddressMaintenanceEntity addressMaintenanceEntity;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    SoftAssert softAssert = new SoftAssert();

    public AddressMaintenancePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(this.driver, this);
        common = new Common(driver);
        addressMaintenanceEntity = new AddressMaintenanceEntity();
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
    }

    public void goToAddressMaintenance() throws IOException {
        common.waitUntilElementToBeVisible(dataTab);
        common.startTime();
        common.refreshPage();
        common.pause(20);
        common.log("Click on Data Tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.log("Search Address Maintenance");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(searchData, "Address Maintenance");
        common.waitUntilElementToBeVisible(addressMaintenace);
        common.findElementBy(addressMaintenace, "Click on address Maintenance ").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.waitUntilElementToBeVisible(viewDropDownIcon);
            common.jsClick(viewDropDownIcon);
            common.log("Click on view drop down Icon");
            common.pause(50);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
    }

    public String createAutoInvitePartner() throws Exception {
        goToAddressMaintenance();
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);

        common.waitUntilElementToBeVisible(autoInvitePartnerFlow);
        common.findElementBy(autoInvitePartnerFlow, "Click on Auto Invite Partner flow").click();
        common.startTime();
        common.pause(5);
        common.waitUntilElementToBeVisible(referenceRecord);
        common.endTime("Reference record field");

        common.log("Select Reference Record");
        common.waitUntilElementToBeVisible(referenceRecord);
        common.jsClick(referenceRecord);
        common.moveToElementAndClick(referenceRecord);
        common.pause(5);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        addressMaintenanceEntity.setReferenceRecordValue(common.findElement(referenceRecord).getAttribute("value"));
        common.log("Selected Reference Record: " + addressMaintenanceEntity.getReferenceRecordValue());

        common.pause(5);
        addressMaintenanceEntity.setPartnerEmailValue("autoinv" + common.generateRandomNumber(5) + "@yopmail.com");
        common.log("Enter Email Id: " + addressMaintenanceEntity.getPartnerEmailValue());
        common.type(textEmailId,addressMaintenanceEntity.getPartnerEmailValue());

        common.log("Enter Automation Number");
        common.waitUntilElementToBeVisible(automationNumberField);
        String automationNumberValue = common.generateRandomNumber(8);
        common.log("Automation Number value " + automationNumberValue);
        common.findElement(automationNumberField).sendKeys(automationNumberValue);

        common.log("click on submit button");
        common.jsClick(submitBtn);
//		common.pause(7);

        String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display:  " + successStr);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");

        common.waitUntilElementToBeVisible(firstRecord);

        if (!common.isElementDisplayed(defaultView)) {
            common.log("Click on view dropdown icon");
            common.jsClick(viewDropDownIcon);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.log("Click on Default view option");
            common.jsClick(defaultViewOption);

        }

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search the automation number: " + automationNumberValue).sendKeys(automationNumberValue);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply button").click();

        common.waitUntilElementToBeVisible(firstRecord);
        String record = common.findElement(firstRecord).getText();
        common.log("New created record: " + record);
        return record;
    }

//    public void searchRecord(String recordNumber) throws IOException {
//        goToAddressMaintenance();
//        common.waitUntilElementToBeVisible(searchPlaceHolder);
//        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
//        common.waitUntilElementToBeVisible(applySearch);
//        common.log("Click on apply");
//        common.jsClick(applySearch);
//        common.pause(10);
//        common.waitUntilElementToBeVisible(actionIconForFirstValue);
//    }

    public void viewProcessLog(String recordNumber) throws IOException {

        goToAddressMaintenance();
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.log("Click on apply");
        common.jsClick(applySearch);
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");
        common.pause(8);
        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.startTime();
        common.pause(10);
        common.waitUntilElementToBeVisible(processLogTitle);
        common.endTime("Process log");
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process log title is: " + pLog);
            if (!common.isElementDisplayed(completedViewProcessLog)) {
                common.jsClick(processLogTitle);
            }
            common.pause(10);
            String status = common.findElement(statusCom).getText();
            common.log("Process log status is: " + status);

            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));
            if (common.isElementDisplayed(viewPotentialOwner)) {
                common.findElementBy(viewPotentialOwner, "Click on View link text in Potential Owner column").click();
                common.pause(10);
                List<WebElement> ele = driver.findElements(By.xpath("//div[@role='menu']//div//div[@role='menuitem']"));
                common.log("List of Potential Owner displaying : >>");
                for (WebElement e : ele) {
                    common.log(e.getText());
                }
            }
            common.pause(10);
            common.log("Click on view change button");
            common.jsClick(completedViewProcessLog);
            common.pause(20);
            if (common.isElementDisplayed(headerData)) {
                common.waitUntilElementToBeVisible(headerData);
                Boolean header = common.findElement(headerData).isDisplayed();
                common.log("Title is Header data :  >>" + header);
                common.pause(25);
            }
            if (common.isElementDisplayed(fieldNameHeader)) {
                common.waitUntilElementToBeVisible(fieldNameHeader);
                common.pause(10);
                common.findElementBy(fieldNameHeader, "Field Name header is available");
                common.findElementBy(beforeChangeHeader, "Before Change header is available");
                common.findElementBy(afterChangeHeader, "After Change header is available");
                String str1[] = {"Field name", "Before change", "After change"};
                for (int i = 0; i < str1.length; i++) {
                    int j = i + 1;
                    WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[1]/td[" + j + "]"));
                    if (common.isElementDisplayed(records)) {
                        String str = common.findElement(records).getText();
                        common.log(str1[i] + ":" + str);
                    }
                }
            }
            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(5);
            common.waitUntilElementToBeVisible(closeIconForProcessLog);
            common.log("Click on Instance Diagram icon");
            common.jsClick(instanceDiagramIcon);
            common.waitUntilElementToBeVisible(processFlowHeader);
            common.pause(10);
            common.findElementBy(instanceDiagramImage, "Instance diagram verified");
            common.pause(10);
            common.log("Close Instance Diagram icon");
            common.jsClick(closeIconProcessFlow);
            common.waitUntilElementToBeVisible(closeIconForProcessLog);
            if (common.isElementDisplayed(viewEmailLogs)) {
                common.log("Click on View email logs");
                common.jsClick(viewEmailLogs);
                common.jsClick(viewEmailLogs);
                common.pause(10);
                if (common.isElementDisplayed(viewDetailsHeader)) {
                    common.waitUntilElementToBeVisible(viewDetailsHeader);
                    common.pause(10);
                    List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
                    common.log("Columns in email logs page : >>");
                    for (WebElement e : eleColumns) {
                        common.log(e.getText());
                    }
                }
                common.pause(5);
                common.log("Close View email logs page");
                common.jsClick(crossIconViewEmailLogs);
            }
            if (common.isElementDisplayed(cancelledStatus)) {
                String strStatus = common.waitUntilElementToBeVisible(cancelledStatus).getText();
                common.log("Verified cancelled status: " + strStatus);
            }
            common.log("Close view process log page");
            common.jsClick(closeIconForProcessLog);
            common.pause(5);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            common.pause(5);
        }
    }

    public void verifyEmailReceived(WebDriver driver) {
        common.log("Open Yopmail in new tab and verify email received");
        driver.get("https://www.yopmail.com");
        common.log("Enter email: " + addressMaintenanceEntity.getPartnerEmailValue());
        common.waitUntilElementToBeVisible(yopmailEmail);
        common.type(yopmailEmail, addressMaintenanceEntity.getPartnerEmailValue());
        common.findElement(yopmailEmail).sendKeys(Keys.ENTER);
        common.log("Verify email received");
        common.waitUntilElementToBeVisible(mailFrame);
        driver.switchTo().frame(mailFrame);
        common.waitUntilElementToBeVisible(joinButton);
        if (common.isElementDisplayed(joinButton)) {
            common.log("Email received");
        } else {
            common.log("Email not received");
        }
    }

    public void handleAccessDeniedPopUp() {
        while (common.isElementDisplayed(closeAccessDenied)) {
            common.jsClick(closeAccessDenied);
        }
    }

    public void invitedUserSignup(WebDriver driver) {
        common.log("Click 'Join' button and signup");
        common.jsClick(joinButton);
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        String password = authenticationService.getCredentials(UserLoginRole.PARTNER, environmentName).getPassword();
        String firstNameUser = common.generateRandomChars(5);
        common.waitUntilElementToBeVisible(firstNameInputInvite);
        common.type(firstNameInputInvite,firstNameUser);
        common.waitUntilElementToBeVisible(PasswordField);
        common.log("Enter password: " + password);
        common.type(PasswordField, password);
        common.log("Enter Verify password");
        common.type(verifyPassword, password);
        common.log("Click on set password and login button");
        common.jsClick(setPasswordAndLoginButton);
        common.pause(50);
        handleAccessDeniedPopUp();
    }

    public void goToInbox() {
        common.pause(20);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");
        common.pause(10);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.jsClick(searchBoxInboxMenu);
        common.log("Click on search bar");

    }

    public void searchInInbox(String record) {
        common.log("Enter Record Number: " + record);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.type(searchBoxInboxMenu, record);
        common.pause(15);
    }

    public void approveByPartner() {
        common.log("Click on action menu for first row");
        common.waitUntilElementToBeVisible(firstActionIconForInbox).click();
        common.log("Click to open approve screen");
        common.waitUntilElementToBeVisible(approveBtn).click();
        common.pause(10);
        handleAccessDeniedPopUp();
        common.pause(10);
        common.waitUntilElementToBeVisible(approveButtonApprover);
        common.log("Click on Approve");
        common.jsClick(approveButtonApprover);
        handleAccessDeniedPopUp();
        try {
            String successStr = common.waitUntilElementToBeVisible(successMessageToast).getText();
            common.log("Message display:  " + successStr);
            common.waitUntilElementToBeVisible(inboxMenu);
        } catch (Exception e) {
            common.log("Close Approver Screen");
            common.click(closeApproverScreen);
        }
    }

    public void goToCompleted() {
        common.findElementBy(completedMenu, "Click on Completed menu").click();
        common.pause(20);
        common.refreshPage();

        handleAccessDeniedPopUp();
    }

    public void verifySystemStatus(SoftAssert softAssert, String recordNumber) {
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber);
        common.type(searchPlaceHolder, recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.pause(10);
        common.findElementBy(applySearch, "Click on apply").click();
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("Status of record is: " + strStatus);
        softAssert.assertEquals(strStatus, "System");
    }

    public void approveFromSPLRoleUser(String recordNumber) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");

        common.waitUntilElementToBeVisible(approveDropDownIcon);
        common.jsClick(approveDropDownIcon);

        common.waitUntilElementToBeVisible(sendForCorrectionOption);
        common.log("Click on Send For Correction Option");
        common.jsClick(sendForCorrectionOption);

        common.waitUntilElementToBeVisible(sendToUser);
        common.log("Click on Send For Correction to step");
        common.jsClick(sendToUser);
        common.waitUntilElementToBeVisible(dropValue);;
        common.findElement(sendToUser).sendKeys(Keys.DOWN);
        common.findElement(sendToUser).sendKeys(Keys.ENTER);

        common.waitUntilElementToBeVisible(rejectionCommentBox);
        common.findElementBy(rejectionCommentBox, "Enter rejection comment").sendKeys("Rejected the record from Reviewer");

        common.jsClick(submitButtonRejectionFlow);
        common.log("Click on Submit for rejection Flow");
        common.pause(20);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");

    }

    public void viewProcessLogOfRejectedRecord(String recordNumber) throws IOException {
        goToAddressMaintenance();
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.log("Click on apply");
        common.jsClick(applySearch);
        common.pause(10);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(5);
        common.waitUntilElementToBeVisible(viewPLog);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(processLogTitle);
        String pLog = common.findElement(processLogTitle).getText();
        common.log("Process log title is: " + pLog);

        if (!common.isElementDisplayed(completedViewProcessLog)) {
            common.findElement(processLogTitle).click();
        }
        common.pause(10);
        //if (common.isElementDisplayed(NA_Status)) {
        //       common.log("<b>This is a bug: Action performed Status appear N.A</b>");
        //    common.findElement(closeIcoForViewChange).click();
        //}

        String status = common.findElement(statusSendForCorrection).getText();
        common.log("Process log status is: " + status);
        softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "SEND FOR CORRECTION"));
        common.pause(10);
        common.refreshPage();
        common.pause(20);

        if (!common.isElementDisplayed(completedViewProcessLog)) {
            common.findElement(processLogTitle).click();
            common.pause(10);
        }

        common.log("Refreshing the page");
//        common.refreshPage();
//        common.pause(50);

        if (!common.isElementDisplayed(completedViewProcessLog)) {
            common.findElement(processLogTitle).click();
            common.pause(10);
        }

        common.pause(15);
        if (common.isElementDisplayed(statusComplete)) {
            String status1 = common.findElement(statusComplete).getText();
            common.log("Process log status for approver is: " + status1);
            assertEquals(status1, "COMPLETE");
        }
        common.waitUntilElementToBeVisible(flowViewIcon);
        common.log("Click on view process instance diagram");
        common.jsClick(flowViewIcon);
        common.log("Verify flow diagram");
        common.pause(10);
        common.findElementBy(flowDiagramCloseIcon, "Close view process instance diagram").click();
        common.pause(5);

        if (common.isElementDisplayed(viewEmailLogsOfNotification)) {
            common.log("Click on View email logs");
            common.jsClick(viewEmailLogsOfNotification);
            common.pause(15);
            if (common.isElementDisplayed(viewDetailsHeader)) {
                List<WebElement> eleColumns = driver.findElements(By.xpath("(//tbody[@role='rowgroup'])[1]//tr"));
                common.log("Data in email logs page : >>");
                for (WebElement e : eleColumns) {
                    common.log(e.getText());
                }
            }
            common.pause(2);
            common.log("Close View email logs page");
            common.jsClick(crossIconViewEmailLogs);
        }

        if (common.isElementDisplayed(viewPotentialOwner)) {
            common.findElementBy(viewPotentialOwner, "Click on View link text in Potential Owner column").click();
            common.pause(10);
            List<WebElement> ele = driver.findElements(By.xpath("//div[@role='menu']//div//div[@role='menuitem']"));
            common.log("List of potential owner displaying : >>");
            for (WebElement e : ele) {
                common.log(e.getText());
            }
        }
        common.pause(10);
        common.log("Close view process log page");
        common.jsClick(closeIconForProcessLog);
        common.pause(10);
    }

    public void approveFromInvitedUser(String recordNumber) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Click on Approve button");

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");

    }
    public void approveFromApprover(String recordNumber) {
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.pause(10);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);
        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Click on Approve button");

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Verified Data tab");

    }

}
