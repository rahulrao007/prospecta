package Page;

import Utils.Entity.CreationOfParentWithChild;
import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHeaders;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.AutoClaimEntity;
import Utils.Entity.CrossDataSetMaterialToHers;
import Utils.Entity.Workflow1Entity;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.interactions.Actions;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import static org.testng.Assert.assertEquals;
import java.awt.AWTException;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OneViewPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    SoftAssert soft = new SoftAssert();
    Workflow1Entity workflow1Entity;
    AutoClaimEntity autoClaimEntity;
    LoginPage loginPage;
    CrossDataSetMaterialToHers crossDataSetMaterialToHers;
    SoftAssert softAssert = new SoftAssert();
    String shortDescription;
    String sapNumber;
    CreationOfParentWithChild creationOfParentWithChild;

    public OneViewPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    public String datasetCreation(String datasetType) {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data Tab").click();

        String datasetNameText = "AutomationCreated" + common.generateRandomNumber(5);
        common.log("Dataset creation -" + datasetNameText);

        common.waitForElementToBeClickable(createNewDataset, 30);
        common.findElementBy(createNewDataset, "Click on Create new dataset").click();

        common.waitForElementToBeClickable(createManually, 10);
        common.findElementBy(createManually, "Click on Create Manually").click();

        if ("Standard".equalsIgnoreCase(datasetType)) {
            common.waitForElementToBeClickable(standardDataset, 10);
            common.findElementBy(standardDataset, "Click on Standard").click();

        } else if ("System".equalsIgnoreCase(datasetType)) {
            common.waitForElementToBeClickable(systemDataset, 10);
            common.findElementBy(systemDataset, "Click on systemDataset").click();

            common.waitForElementToBeClickable(selectIndustry, 10);
            common.findElementBy(selectIndustry, "select Industry").click();
            common.waitForElementToBeClickable(selectIndustryValue, 10);
            common.findElementBy(selectIndustryValue, "Select Industry value").click();

        }

        common.waitForElementToBeClickable(datasetName, 10);
        common.findElementBy(datasetName, "Click on dataset Name").click();
        common.findElement(datasetName).sendKeys(datasetNameText);

        common.waitForElementToBeClickable(datasetDescription, 10);
        common.findElementBy(datasetDescription, "Click on dataset Description").click();
        common.findElement(datasetDescription).sendKeys(datasetNameText);

        common.waitForElementToBeClickable(datasetCreateButton, 10);
        common.findElementBy(datasetCreateButton, "Click on Create").click();

        if ("Standard".equalsIgnoreCase(datasetType)) {
            common.waitUntilElementToBeVisible(dataTab);
            common.waitUntilElementToBeClickable(dataTab).click();
            searchDataset(datasetNameText);

            common.waitUntilElementToBeVisible(editdataset);
            common.findElementBy(editdataset, "Click on Edit dataset").click();
            common.pause(10);

            // text type field
            common.log("text field");
            fieldCreateCode(textField);
			if (radioFieldSelect.size()>0) {
				common.waitForElementToBeClickable(radioFieldSelect.get(0), 20).click();
				common.waitForElementToBeClickable(textField, 30);
				common.findElementBy(textField, "Select field").click();
			}
            createFields("Text Field", "10", charDatatype);

            // Attachment field
            common.log("Attachment field field");
            fieldCreateCode(attachmentField);
            createFieldWithdescOnly("Attachment Field");

            common.waitForElementToBeClickable(attachmentType, 10);
            common.findElement(attachmentType).click();

            common.waitForElementToBeClickable(attachmentTypeValue, 10);
            common.findElement(attachmentTypeValue).click();

            common.waitForElementToBeClickable(attachmentSize, 10);
            common.findElement(attachmentSize).click();
            clearField(attachmentSize);
            common.findElement(attachmentSize).sendKeys("1000");

            common.waitForElementToBeClickable(attachmentFileType, 10);
            common.findElement(attachmentFileType).click();
            common.waitForElementToBeClickable(attachmentFileTypeValue, 10);
            common.findElement(attachmentFileTypeValue).click();

            common.waitForElementToBeClickable(attachmentFileType, 10);
            common.findElement(attachmentFileType).click();
            common.waitForElementToBeClickable(attachmentFileTypeValue2, 10);
            common.findElement(attachmentFileTypeValue2).click();

            common.waitForElementToBeClickable(attachmentFileType, 10);
            common.findElement(attachmentFileType).click();
            common.waitForElementToBeClickable(attachmentFileTypeValue3, 10);
            common.findElement(attachmentFileTypeValue3).click();

            common.waitUntilElementToBeVisible(headerDataLabelForDataset);
            String headerDataLabel = common.findElement(headerDataLabelForDataset).getText();
            common.assertTwoValuesAreEqual(headerDataLabel,"Header Data");
            common.log("Verify header data label is visible");

            try {
                common.findElement(saveFields).click();
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                common.log("exception found while clicking save button");
                common.findElement(saveFields).click();
            }
        }
        return datasetNameText;
    }

    public void createFields(String fieldDesc, String lenghthField, WebElement datatype) {

        common.waitForElementToBeClickable(fieldName, 10);
        common.findElementBy(fieldName, "Click on Fieldname " + fieldDesc).click();
        clearField(fieldName);
        common.findElement(fieldName).sendKeys(fieldDesc);

        common.waitForElementToBeClickable(fieldLength, 10);
        common.findElementBy(fieldLength, "Click on Length").click();
        clearField(fieldLength);
        common.findElement(fieldLength).sendKeys(lenghthField);

        common.waitForElementToBeClickable(fieldDatatype, 10);
        common.findElementBy(fieldDatatype, "Click data type").click();
        common.pause(10);
        common.findElementBy(datatype, "Field " + fieldDesc).click();

    }

    public void clearField(WebElement fieldName) {
        common.waitForElementToBeClickable(fieldName, 30);
        common.findElement(fieldName).sendKeys(Keys.META, "a");
        common.findElement(fieldName).sendKeys(Keys.CONTROL, "a");
        common.findElement(fieldName).sendKeys(Keys.DELETE);
    }

    public void searchDataset(String datasetNameText) {
        common.log("Search dataset "+datasetNameText);
        common.waitForElementToBeClickable(dataTab, 10).click();

        common.waitForElementToBeClickable(search, 10);
        common.type(search, datasetNameText);
        driver.findElement(By.xpath("//p[normalize-space()='" + datasetNameText + "'] | //span[normalize-space()='"
                + datasetNameText + "']")).click();
    }

    public void createFieldWithdescOnly(String descField) {
        common.waitForElementToBeClickable(fieldName, 10);
        common.findElementBy(fieldName, "Click on Fieldname").click();
        clearField(fieldName);
        common.findElement(fieldName).sendKeys(descField);
    }

    public void fieldCreateCode(WebElement fieldSelected) {
        try {
            common.waitForElementToBeClickable(newField, 30);
            common.findElementBy(newField, "Click on new field").click();
        } catch (Exception e) {
            common.log("New field button missing, retrying again.");
            common.waitForElementToBeClickable(newField, 30);
            common.findElementBy(newField, "Click on new field").click();

        }
        common.waitForElementToBeClickable(fieldSelected, 30);
        common.findElementBy(fieldSelected, "Select field").click();
    }
    public void addDatasetToMyWorkspace(String dataset) {
        common.log("click on Home tab");
        for (int counter=0;counter<8;counter++)
        {
            try{
                common.waitForElementToBeClickable(homeTab, 10).click();
                common.waitForElementToBeClickable(myWorkspacePlusIcon,20).click();
                common.log("Enter the dataset name");
                common.waitForElementToBeVisible(myWorkspaceDashboardSearchBox, 40).sendKeys(dataset);
                common.log("click on dataset");
                common.waitForElementToBeClickable(
                        driver.findElement(By.xpath("//button[normalize-space()='" + dataset + "']")), 100).click();
                break;
            }catch (Exception e)
            {
                common.log("Home & Data swicthing bug appeared, retrying again.");
            }

        }
    }



    public void clickOnNewRecord() {
        common.waitForElementToBeClickable(driver, newRecordBtn, 20);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);
    }

    public String createNewForm() {
        common.pause(20);
        common.waitForElementToBeClickable(saveFields, 20);
        common.log("click on discard button");

        try {
            common.waitForElementToBeClickable(discardButton, 20);
            common.jsClick(discardButton);
        } catch (org.openqa.selenium.TimeoutException e) {
            common.log("exception found while clicking discard button");
            common.waitForElementToBeClickable(discardButton, 10).click();
        }

        common.log("click on forms and rules");
        common.waitForElementToBeClickable(formsAndRules, 20);
        common.waitForElementToBeClickable(formsAndRules, 20).click();
        common.log("click on new form");
        common.waitUntilElementToBeClickable(newForm);
        common.waitForElementToBeClickable(newForm, 20).click();
        String form = "Form" + common.generateRandomNumber(3);
        common.log("enter the form name");
        common.waitUntilElementToBeClickable(formName).sendKeys(form);
        common.log("add text field to the form");
        common.dragAndDrop(textField1, dragAnddropAtHeaderData);
        common.log("add attachment field to form");
        common.dragAndDrop(attachementField, dragAnddropAtHeaderData);
        common.log("click on save");
        common.waitUntilElementToBeClickable(saveButton).click();
        common.log("Close the form ");
        common.waitUntilElementToBeClickable(closeFormsAndRulesSheet);
        try {
            common.waitForElementToBeClickable(closeFormsAndRulesSheet, 20);
            common.jsClick(closeFormsAndRulesSheet);
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            common.log("exception found while closing the form, retrying in catch block");
            common.waitForElementToBeClickable(closeFormsAndRulesSheet, 10).click();
        }
        return form;
    }

    public void createNewRecord(String formName) {
        common.log("click on form");
        common.waitForElementToBeClickable("//button[normalize-space()='" + formName + "']", 5).click();
        common.log("Enter the value for text field");
        common.waitUntilElementToBeClickable(textFieldOneView).sendKeys("Test123");
        common.log("click on submit button");
        common.waitForElementToBeClickable(submitButton, 10).click();
        common.waitForElementToBeVisible("//*[contains(text(),'Record creation request saved')]", 40);
        common.refreshPage();
        common.waitForElementToBeVisible(nothingToSeeHererMsg, 40);

    }

    public void defaultStateOnceDatasetisAdded() {
        common.log("Verify nothing to see here message");
        common.waitForElementToBeVisible(nothingToSeeHererMsg, 10).isDisplayed();
        common.log("verify please search record message");
        common.waitForElementToBeVisible(searchRecordMsg, 10).isDisplayed();
    }

    public void globalSearchOneView(String recordNumber) {
        common.log("Search record in Global search " + recordNumber);
        try {
            common.waitForElementToBeClickable(searchPlaceHolder, 40);
            common.findElement(searchPlaceHolder).sendKeys(recordNumber);
        }catch(Exception e) {
            common.log("Exception occured on search , one view screen, retrying"+e);
            common.waitForElementToBeClickable(searchPlaceHolder, 40);
            common.findElement(searchPlaceHolder).sendKeys(recordNumber);
        }

        common.waitForElementToBeClickable(oneViewRecordNumber, 30);
        common.findElement(oneViewRecordNumber).click();

    }

    public void globalSearchFirstRecordInOneView() {
        common.waitForElementToBeClickable(listView, 15).click();
        String firstRecordInListPage = common.waitForElementToBeVisible(firstRecordOnListPageOneView, 10).getText();
        firstRecordInListPage = firstRecordInListPage.trim();
        common.waitForElementToBeClickable(oneView, 15).click();
        common.log("Search record in Global search " + firstRecordInListPage);
        common.waitForElementToBeClickable(searchPlaceHolder, 10);
        common.findElement(searchPlaceHolder).sendKeys(firstRecordInListPage);
        common.waitForElementToBeClickable(oneViewRecordNumber, 30);
        common.findElement(oneViewRecordNumber).click();

    }

    public void verifyDefaultStateOfHeaderWidgetAdmin() {
        common.log("verify the default state of header widget for admin user");
        common.log("verify the imgage icon");
        common.waitUntilElementToBeVisible(defaultImage).isDisplayed();
        WebElement defaultMsg = common.waitUntilElementToBeVisible(defaultHeaderWidgetMsgForAdmin);
        String defaultHeaderWidgetMsgForAdmin = defaultMsg.getText();
        common.log(defaultHeaderWidgetMsgForAdmin);
        common.log("verify the default Header widget msg");
        softAssert.assertTrue(defaultHeaderWidgetMsgForAdmin.contains("Nothing to see here"));
        softAssert.assertTrue(defaultHeaderWidgetMsgForAdmin
                .contains("You can manage your One view setting to display relevant information here."));
        common.log("verify copy icon is displayed");
        common.waitUntilElementToBeVisible(cloneIcon).isDisplayed();
        common.waitUntilElementToBeVisible(defaultMsg);
        common.log("verify comments icon");
        common.waitUntilElementToBeVisible(commentsIcon).isDisplayed();
        common.log(defaultHeaderWidgetMsgForAdmin);
        common.log("verify three dots");
        common.waitUntilElementToBeVisible(oneViewThreeDot).isDisplayed();
        common.waitForElementToBeClickable(oneViewThreeDot, 5).click();
        common.log("verify configure view button");
        common.waitUntilElementToBeClickable(configureView);
        common.keyPressUsingActionClass(Keys.ESCAPE);
        common.log("verify change request");
        common.waitUntilElementToBeClickable(changeRequestBtn).isDisplayed();
    }

    public void verifyDefaultStateOfHeaderWidgetNonAdmin() {
        common.log("verify the default state of header widget for admin user");
        common.log("verify the imgage icon");
        common.waitUntilElementToBeVisible(defaultImage).isDisplayed();
        WebElement defaultMsg = common.waitUntilElementToBeVisible(defaultHeaderWidgetMsgForAdmin);
        String defaultHeaderWidgetMsgForAdmin = defaultMsg.getText();
        common.log(defaultHeaderWidgetMsgForAdmin);
        common.log("verify the default Header widget msg");
        softAssert.assertTrue(defaultHeaderWidgetMsgForAdmin.contains("Nothing to see here"));
        softAssert.assertTrue(defaultHeaderWidgetMsgForAdmin
                .contains("You can manage your One view setting to display relevant information here."));
        common.log("verify copy icon is displayed");
        common.waitUntilElementToBeVisible(cloneIcon).isDisplayed();
        common.waitUntilElementToBeVisible(defaultMsg);
        common.log("verify comments icon");
        common.waitUntilElementToBeVisible(commentsIcon).isDisplayed();
        common.log(defaultHeaderWidgetMsgForAdmin);
        common.log("verify three dots");
        common.waitUntilElementToBeVisible(oneViewThreeDot).isDisplayed();
        common.waitForElementToBeClickable(oneViewThreeDot, 5).click();
        common.log("verify configure view button");
        common.waitUntilElementToBeVisible(configureView);
        WebElement button = common.findElement(configureView);
        String buttonColor = button.getCssValue("background-color");
        softAssert.assertEquals(buttonColor, "rgba(0, 0, 0, 0.38)", "Button color is not greyed out");
        common.moveToElement(configureView);
        common.waitUntilElementToBeVisible(configViewHelpMsg);
        String configHelpMsg = configViewHelpMsg.getText();
        softAssert.assertTrue(configHelpMsg.contains(
                "Please contact your System administrator to be able to manage the content to be displayed here."));
        common.keyPressUsingActionClass(Keys.ESCAPE);
        common.log("verify change request");
        boolean changeReqBtnVisible = common.waitUntilElementToBeClickable(changeRequestBtn).isDisplayed();
        softAssert.assertEquals(changeReqBtnVisible, true, "change request button is visible");
    }

    public void verifyDefaultMessagesOfWidgets() {
        WebElement dataRecordWidget = common.waitUntilElementToBeVisible(defaultDataRecordMsgForAdmin);
        WebElement dataQualityWidget = common.waitUntilElementToBeVisible(defaultDataQualityMsgForAdmin);
        WebElement attachmentsWidget = common.waitUntilElementToBeVisible(defaultAttachmentsMsgForAdmin);
        WebElement classificationWidget = common.waitUntilElementToBeVisible(defaultClassificationDataMsgForAdmin);
        WebElement customWidget = common.waitUntilElementToBeVisible(defaultCustomWidgetMsgForAdmin);
        WebElement orgLevelsWidget = common.waitUntilElementToBeVisible(defaultOrglevelsMsgForAdmin);
        WebElement relatedDataWidget = common.waitUntilElementToBeVisible(defaultRelatedDataMsgForAdmin);
        WebElement similarRecordsWidget = common.waitUntilElementToBeVisible(defaultSimilarRecordsMsgForAdmin);
        common.log("data record widget default message");
        verifyDefaultMessage(dataRecordWidget);
        common.log("data attachments widget default message");
        verifyDefaultMessage(attachmentsWidget);
        common.log("data classification widget default message");
        verifyDefaultMessage(classificationWidget);
        common.log("data custom widget default message");
        verifyDefaultMessage(customWidget);
        common.log("data orgLevel widget default message");
        verifyDefaultMessage(orgLevelsWidget);
        common.log("data related data widget default message");
        verifyDefaultMessage(relatedDataWidget);
        common.log("verify similar record default message");
        verifyDefaultMessage(similarRecordsWidget);
        common.log("verify data quality widget default message");
        verifyDefaultMessage(dataQualityWidget);

    }

    public void verifyDefaultMessage(WebElement widgetName) {
        common.waitUntilElementToBeVisible(widgetName);
        WebElement defaultMsg = common.waitUntilElementToBeVisible(widgetName);
        String defaultMsgForAdmin = defaultMsg.getText();
        common.log(defaultMsgForAdmin);
        softAssert.assertTrue(defaultMsgForAdmin.contains("Nothing to see here"));
        softAssert.assertTrue(defaultMsgForAdmin
                .contains("You can manage your One view setting to display relevant information here."));
    }

    public void giveOneViewPermission(Boolean savePermission) {

        common.findElement(profileIcon).click();
        common.log("Click on profile icon");
        common.findElement(settingsProfile).click();
        common.log("Click on setting icon");
        common.waitForElementToBeClickable(rolesAndPermissionProfile, 10).click();
        common.log("Click on Roles and Permission");
        common.waitForElementToBeVisible(roleList, 20);

        common.waitForElementToBeClickable(searchRole, 10).sendKeys("Approver");
        common.log("Search for Approver Role.");

        common.waitForElementToBeVisible(editApprover, 10);

        common.waitForElementToBeClickable(editApprover, 10).click();
        common.log("Edit Approver");
        common.waitForElementToBeVisible(permissionsList, 10);
        common.waitForElementToBeClickable(permissionSearch, 10).sendKeys("One View");
        common.log("Search for One View Permission");
        common.waitForElementToBeClickable(waitForOneView, 10).click();
        common.log("Waiting for One View permission to appear.");
        common.pause(10);
        common.waitForElementToBeClickable(enableOneView, 10).click();
        common.log("Click on Check Box to Enable");
        common.waitForElementToBeClickable(furtherMaintainOneView, 10).click();
        common.log("Click on More Option arrow");
        common.waitForElementToBeVisible(overlayPanel, 10);
        common.log("wait for the overlay option.");
        common.waitForElementToBeClickable(maintainOneViewCheckBox, 10).click();
        common.log("Click on Maintain One View Check box");
        common.waitForElementToBeClickable(overlayPanel, 10).click();
        common.log("Click on Overlay panel.");

        if (savePermission) {

            common.waitForElementToBeClickable(saveAtMaintainOneView, 10).click();
            common.log("Click on save The Role with One View Enable only");
        }
    }

    public void oneViewDataRestriction(String datasetName) {

        common.waitForElementToBeClickable(funnelIcon, 10).click();
        common.log("Click on Funnel Icon to restrict Dataset");
        common.waitForElementToBeVisible(datasetRestrictionList, 10);
        common.waitForElementToBeClickable(searchDatasetInRestriction, 10).sendKeys("Material Master");
        common.log("Search for Dataset name Material Master.");
        common.pause(10);
        common.waitForElementToBeClickable(restrictMaterialMasterCheckBox, 10).click();
        common.log("Add Material Master");
        common.waitForElementToBeClickable(saveRestriction, 10).click();
        common.log("Save Data Restriction.");
        common.waitForElementToBeClickable(saveAtMaintainOneView, 10).click();
        common.log("Save Role with One view and Dataset Restriction");
        common.waitForElementToBeVisible(closeSettingsProfile1, 20);
        common.jsClick(closeSettingsProfile1);
        common.log("Close Settings page");

    }

    public void verifyConfigureView(@NotNull String datasetName, String recordNumber) {

        if (datasetName.equalsIgnoreCase("Material Master")) {

            common.waitForElementToBeClickable(oneViewRecordSearch, 10).sendKeys(recordNumber);
            common.log("Search for Record Number in Material Master.");
            common.waitForElementToBeClickable(
                    "//td[@role='cell']//lib-text-line[normalize-space()='" + recordNumber + "']", 10).click();
            common.log("Add Record to One View.");
            common.waitForElementToBeClickable(headerWidgetEllipsis, 10).click();
            common.log("Click on Ellipsis on Header Widget");
            common.waitForElementToBeClickable(configureView, 10).click();
            common.log("Click on Configure View");

            WebElement ConfigSheetHeader = common.waitForElementToBeVisible(verifyStandardonConfigSheet, 25);
            softAssert.assertEquals(ConfigSheetHeader, "Standard");
            WebElement headerWidetVerify = common.waitForElementToBeVisible(verifyHeaderonConfigSheet, 25);
            softAssert.assertEquals(headerWidetVerify, "Header");
            common.waitForElementToBeClickable(closeConfigureView, 10).click();

        } else if (datasetName.equalsIgnoreCase("Business Partner")) {
            common.waitForElementToBeClickable(oneViewRecordSearch, 10).sendKeys(recordNumber);
            common.log("Search for Record Number in Business Partner.");
            common.waitForElementToBeClickable(
                    "//td[@role='cell']//lib-text-line[normalize-space()='" + recordNumber + "']", 10).click();
            common.log("Add Record to One View.");
            common.waitForElementToBeClickable(headerWidgetEllipsis, 10).click();
            common.log("Click on Ellipsis on Header Widget");

            common.waitUntilElementToBeVisible(configureView);
            WebElement button = common.findElement(configureView);
            String buttonColor = button.getCssValue("background-color");
            softAssert.assertEquals(buttonColor, "rgba(0, 0, 0, 0.38)", "Button color is not greyed out");
            common.log("Click on Configure View");
            Actions actions = new Actions(driver);
            actions.sendKeys(Keys.ESCAPE).perform();

        }
    }

    public void removeOneViewPermission() {

        common.waitForElementToBeClickable(rolesAndPermissionProfile, 10).click();
        common.log("Click on Roles and Permission");
        common.waitForElementToBeVisible(roleList, 10);

        common.waitForElementToBeClickable(searchRole, 10).sendKeys("Approver");
        common.log("Search for Approver Role.");

        common.waitForElementToBeVisible(editApprover, 10);

        common.waitForElementToBeClickable(editApprover, 10).click();
        common.log("Edit Approver");
        common.waitForElementToBeVisible(permissionsList, 10);
        common.waitForElementToBeClickable(permissionSearch, 10).sendKeys("One View");
        common.log("Search for One View Permission");
        common.waitForElementToBeClickable(waitForOneView, 10).click();
        common.log("Waiting for One View permission to appear.");
        common.pause(10);
        common.waitForElementToBeClickable(enableOneView, 10).click();
        common.log("Click on Check Box to Disable");
        common.waitForElementToBeClickable(saveAtMaintainOneView, 10).click();
        common.log("Click on Save Rule");
        common.jsClick(closeSettingsProfile1);

        common.log("Close Settings page");

    }

    public void verifyDefaultMessagesOfWidgetsForNonAdmin() {
        WebElement dataRecordWidget = common.waitUntilElementToBeVisible(defaultDataRecordMsgForAdmin);
        WebElement dataQualityWidget = common.waitUntilElementToBeVisible(defaultDataQualityMsgForAdmin);
        WebElement attachmentsWidget = common.waitUntilElementToBeVisible(defaultAttachmentsMsgForAdmin);
        WebElement classificationWidget = common.waitUntilElementToBeVisible(defaultClassificationDataMsgForAdmin);
        WebElement customWidget = common.waitUntilElementToBeVisible(defaultCustomWidgetMsgForAdmin);
        WebElement orgLevelsWidget = common.waitUntilElementToBeVisible(defaultOrglevelsMsgForAdmin);
        WebElement relatedDataWidget = common.waitUntilElementToBeVisible(defaultRelatedDataMsgForAdmin);
        WebElement similarRecordsWidget = common.waitUntilElementToBeVisible(defaultSimilarRecordsMsgForAdmin);
        common.log("data record widget default message");
        verifyDefaultMessageForNonAdmin(dataRecordWidget);
        common.log("data attachments widget default message");
        verifyDefaultMessageForNonAdmin(attachmentsWidget);
        common.log("data classification widget default message");
        verifyDefaultMessageForNonAdmin(classificationWidget);
        common.log("data custom widget default message");
        verifyDefaultMessageForNonAdmin(customWidget);
        common.log("data orgLevel widget default message");
        verifyDefaultMessageForNonAdmin(orgLevelsWidget);
        common.log("data related data widget default message");
        verifyDefaultMessageForNonAdmin(relatedDataWidget);
        common.log("verify similar record default message");
        verifyDefaultMessageForNonAdmin(similarRecordsWidget);
        common.log("verify data quality widget default message");
        verifyDefaultMessageForNonAdmin(dataQualityWidget);
    }

    public void verifyDefaultMessageForNonAdmin(WebElement widgetName) {
        common.waitUntilElementToBeVisible(widgetName);
        WebElement defaultMsg = common.waitUntilElementToBeVisible(widgetName);
        String defaultMsgForAdmin = defaultMsg.getText();
        common.log(defaultMsgForAdmin);
        softAssert.assertTrue(defaultMsgForAdmin.contains("Nothing to see here"));
        softAssert.assertTrue(defaultMsgForAdmin.contains(
                "Please contact your System administrator to be able to manage the content to be displayed here."));
    }

    public void removeDatasetFromMyWorkspace(String datasetName) {
        common.moveToElement(driver.findElement(By.xpath("//*[text()=' " + datasetName + " ']")));
        common.waitForElementToBeClickable(
                "//*[text()=' " + datasetName + " ']/ancestor::div[1]//*[@icon='ellipsis-h']", 10).click();
        common.log("click on dataset Ellipsis icon");
        common.waitForElementToBeClickable(removeFormHomePage, 10);
        common.log("Click on Remove from Home Page.");
        common.waitForElementToBeClickable(removeFormHomePage, 10).click();

    }

    public void closeSettingsPage() {
        common.waitForElementToBeVisible(closeSettingsProfile1, 20);
        common.jsClick(closeSettingsProfile1);
        common.log("Close Settings page");
    }

    public void verifyOneViewButtonIsDisabled() {
        common.waitForElementToBeVisible(oneViewDisabled, 20);
        common.waitUntilElementToBeVisible(oneViewDisabled);
        WebElement button1 = common.findElement(oneViewDisabled);
        String buttonColor1 = button1.getCssValue("background-color");
        softAssert.assertEquals(buttonColor1, "rgba(0, 0, 0, 0.38)", "Button color is not greyed out");
        common.moveToElement(oneViewDisabled);
        common.waitUntilElementToBeVisible(oneViewHelpMsg);
        String configHelpMsg = oneViewHelpMsg.getText();
        softAssert.assertTrue(configHelpMsg.contains(
                "Please contact your System administrator to be able to manage the content to be displayed here."));
        common.keyPressUsingActionClass(Keys.ESCAPE);
    }

    public void select_List_View(SoftAssert softAssert, String View) {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home Tab").click();
        common.waitForElementToBeClickable(materialMaster, 20);
        common.findElementBy(materialMaster, "Click on Material master").click();
        if ("lisView".equalsIgnoreCase(View)) {
            common.pause(20);
            common.waitForElementToBeClickable(listView, 10);
            common.findElementBy(listView, "List view").click();
        } else {
            common.waitForElementToBeClickable(oneView, 100);
            common.findElementBy(oneView, "List view").click();
        }
        WebElement button = common.findElement(oneViewDisabled);
        String buttonColor = button.getCssValue("background-color");
        softAssert.assertEquals(buttonColor, "rgba(0, 0, 0, 0.38)", "Button color is not greyed out");
        common.log("Click on Configure View");
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ESCAPE).perform();

        common.waitUntilElementToBeVisible(search);

    }

    public void verify_ListView_enabled(SoftAssert softAssert, String View) {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home Tab").click();

        common.waitForElementToBeClickable(materialMaster, 20);
        common.findElementBy(materialMaster, "Click on Material master").click();

        if ("lisView".equalsIgnoreCase(View)) {
            common.waitForElementToBeClickable(listView, 20);
            softAssert.assertEquals(true, listView.isEnabled());
            common.log("list view is enabled " + listView.isEnabled());
            softAssert.assertEquals(filterListView.size(), 1);
            common.log("Filter is present on list page " + filterListView.size());
        } else {
            common.waitForElementToBeClickable(oneView, 20);
            softAssert.assertEquals(true, oneView.isEnabled());
            common.log("one view is enabled " + oneView.isEnabled());

            softAssert.assertEquals(filterListView.size(), 0);
            common.log("Filter is not present on list page " + filterListView.size());

        }

    }

    public void oneViewVerificationOfRecord(SoftAssert softAssert, String recordNumber) {
        common.waitForElementToBeClickable(oneView, 10);
        common.findElementBy(oneView, "Click on One view").click();
        common.waitForElementToBeClickable(materialMaster, 20);
        common.findElementBy(materialMaster, "Click on Material master").click();

        globalSearchOneView(recordNumber);

    }

    public void verify_Summary_From_One_View(SoftAssert softAssert) {

        // summary
        common.waitForElementToBeClickable(oneViewThreeDot, 10);
        common.findElementBy(oneViewThreeDot, "One view Three dot").click();
        common.waitForElementToBeClickable(summaryOption, 10);
        common.findElementBy(summaryOption, "Click on summary").click();
        common.waitForElementToBeClickable(DescriptionRuleFlowIntegration, 10);
        common.findElementBy(DescriptionRuleFlowIntegration, "Click on flow ").click();
        common.waitUntilElementToBeVisible(headerData);
        common.pause(10);

        shortDescription = shortDesc.getAttribute("value");
        common.log("shortDescription create " + shortDescription);
        sapNumber = sapNumberField.getAttribute("value");

        common.log("Verifying Material Type shown correct in Summary form - ERSA -- "
                + materialType.getAttribute("value"));
        softAssert.assertEquals("ERSA -- Spare Part", materialType.getAttribute("value"),
                "Material Type in form :  " + "ERSA -- Spare Part");

        common.log("Verifying Attribute brand shown correct in Summary form");
        softAssert.assertEquals("ICONIC", classbrand.getAttribute("value").toUpperCase(),
                "Attribute Brand in form :  " + "ICONIC");

        common.log("Verifying Attribute Model shown correct in Summary form");
        softAssert.assertEquals("FIZZ", classmodel.getAttribute("value").toUpperCase(),
                "Attribute Model in form :  " + "FIZZ");

        common.waitUntilElementToBeVisible(summaryCloseButton);
        common.log("Click on Close Button");
        common.jsClick(summaryCloseButton);
        common.log("Click on Close Button");
    }

    public void verify_Process_Logs_One_view(SoftAssert softAssert) {
        // process logs
        common.waitForElementToBeClickable(oneViewThreeDot, 10);
        common.findElementBy(oneViewThreeDot, "One view Three dot").click();
        common.waitForElementToBeClickable(oneViewProcessLogs, 20);
        common.findElementBy(oneViewProcessLogs, "Click on process logs").click();

        common.waitUntilElementToBeVisible(processLogsOneView);
        common.findElementBy(processLogsOneView, "Select view process log option").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        String status = common.findElement(statusCom).getText();
        common.log("Process Log Status is : " + status);
        softAssert.assertEquals(status.toUpperCase(), "COMPLETED");
        common.log("Close View process log page ");
        common.jsClick(closeIconForProcessLog);
    }

    public void verify_Data_Quality_logs_One_view(boolean isSuccess, String recordNumber, boolean isCount,
                                                  boolean isDashboard, SoftAssert softAssert) throws Exception {

        // dataQualityLogOption
        common.waitForElementToBeClickable(dataQualityLogOption, 10);
        common.findElementBy(dataQualityLogOption, "Click on data quality logs").click();

        common.waitUntilElementToBeVisible(closeIconForDataQualityLog);

        common.log("Select Matrix Automate Ext. val option from Run via filter");
        common.waitUntilElementToBeVisible(runViaFilter);
        common.jsClick(runViaFilter);
        // common.waitUntilElementToBeVisible(runViaFilterDqSearch);
        // common.type(runViaFilterDqSearch, "Matrix Automate Ext. val");
        common.waitUntilElementToBeVisible(materialAutomateExtAutomationOption);
        common.jsClick(materialAutomateExtAutomationOption);
        common.log("Click on apply in filter");
        common.jsClick(applyFilterButton);

        common.waitForElementToBeClickable(dataQualityStatus.get(0), 10);
        assertEquals(dataQualityStatus.get(0).getText(), "SUCCESS", "Both are success");
        assertEquals(dataQualityStatus.get(1).getText(), "ERROR", "Both are Error");

        common.findElement(closeFlowSidesheet).click();
        common.log("Closing sideSheet");

    }

    public void verify_Download_Templates_One_View(SoftAssert softAssert) {
        // Download templates
        common.waitForElementToBeClickable(oneViewThreeDot, 10);
        common.findElementBy(oneViewThreeDot, "One view Three dot").click();
        common.waitForElementToBeClickable(oneViewDownloadTemplate, 10);
        common.findElementBy(oneViewDownloadTemplate, "Click on Download templates").click();
        common.log("template displayed - " + templateOneView.isDisplayed());
        softAssert.assertEquals(true, templateOneView.isDisplayed());

    }

    public void verify_Header_Widget(SoftAssert softAssert, boolean change) {
        if (change) {
            common.pause(20);
            common.waitForElementToBeClickable(listView, 10);
            common.findElementBy(listView, "List view").click();
            common.pause(20);
            common.waitForElementToBeClickable(oneView, 20);
            common.findElementBy(oneView, "List view").click();
            common.refreshPage();
            common.refreshPage();
            common.waitForElementToBeClickable(headerWidgetShortDesc, 10);
            common.waitForElementToBeClickable(materialMaster, 20);
            common.findElementBy(materialMaster, "Click on Material master").click();
            softAssert.assertEquals(headerWidgetSapNum.getText(), sapNumber);
            softAssert.assertEquals(headerWidgetShortDesc.getText(), shortDescription);
            common.log("verified sap number and short description change");
        }
        common.waitForElementToBeClickable(headerWidgetShortDesc, 10);
        softAssert.assertEquals(headerWidgetSapNum.getText(), sapNumber);
        softAssert.assertEquals(headerWidgetShortDesc.getText(), shortDescription);
        common.log("verified sap number and short description");
    }

    public void verify_ChangeRequest_One_View(SoftAssert softAssert) throws IOException {

        common.waitForElementToBeClickable(changeRequestOneView, 10);
        common.findElementBy(changeRequestOneView, "Click on change request").click();
        common.waitForElementToBeClickable(oneViewFlow, 10);
        common.findElementBy(oneViewFlow, "Click on flow ").click();

        common.waitForElementToBeClickable(classbrand, 100);
        ArrayList<String> getclassbrand = Common.getColumnDataComponentTestData("QAA-TC-560", "Brand");
        common.fieldClear(classbrand, getclassbrand.get(0));
        common.findElement(classbrand).sendKeys(getclassbrand.get(1));

        shortDescription = shortDesc.getAttribute("value");
        common.log("shortDescription change " + shortDescription);
        common.pause(10);
        common.waitForElementToBeClickable(changeRequestSaveOneView, 100);
        common.log("Click on save button.");
        common.jsClick(changeRequestSaveOneView);
    }

    public void verify_Copy_Chat_One_view(SoftAssert softAssert) {

        common.waitForElementToBeClickable(copyOneView, 10);
        common.findElementBy(copyOneView, "Click on copy icon").click();
        common.waitForElementToBeClickable(oneViewFlow, 10);
        common.findElementBy(oneViewFlow, "Click on flow ").click();
        common.log("Click on Description rule for Integration");

        common.waitForElementToBeClickable(copyButton, 10);
        common.findElementBy(copyButton, "Click on copy icon").click();
        common.log("Click on copy icon");

        common.waitForElementToBeClickable(discussChatButton, 10);
        common.findElementBy(discussChatButton, "Click on chat icon").click();

        common.waitForElementToBeClickable(chatIconOneViewSummry, 10);
        common.findElementBy(chatIconOneViewSummry, "Click on chat").click();
        common.findElementBy(chatIconOneViewSummry, "Click on chat").sendKeys("Test chat functionality");
        common.pause(20);
        common.jsClick(chatEnterIcon);

        common.log("Enter Automation Number");
        String automationNumberValue = common.generateRandomNumber(8);
        common.log("Automation Number value " + automationNumberValue);
        common.waitForElementToBeClickable(automationNumber, 10);
        clearField(automationNumber);
        common.findElement(automationNumber).sendKeys(automationNumberValue);

        shortDescription = shortDesc.getAttribute("value");
        common.log("shortDescription change " + shortDescription);

        common.pause(10);
        common.waitForElementToBeClickable(submitButtonRejectionFlow, 10);
        common.findElementBy(submitButtonRejectionFlow, "Click on submit").click();

        common.pause(20);
        common.waitForElementToBeClickable(listView, 10).click();

        common.waitUntilElementToBeVisible(searchButton);

        common.log("Enter Automation number in search Box: " + automationNumberValue);
        common.type(searchButton, automationNumberValue);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.waitUntilElementToBeVisible(firstRecordOnListPage);

        String getUserRecord = firstRecordOnListPage.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        common.waitForElementToBeClickable(oneView, 10);
        common.findElementBy(oneView, "Click on One view").click();

        common.waitForElementToBeClickable(oneView, 20);
        common.findElementBy(oneView, "Click on one view").click();

        globalSearchOneView(getUserRecord);
        common.waitForElementToBeClickable(chatIconOneView, 20);
        common.findElementBy(chatIconOneView, "Click on chat").click();

        String getChatValue = common.findElement(chatValue).getText();
        common.log("Chat - " + getChatValue);
        softAssert.assertEquals("Test chat functionality", getChatValue);

    }

    public String create_Material_Master_Record(SoftAssert softAssert, boolean image) throws IOException, AWTException {

        common.waitForElementToBeClickable(homeTab, 20);
        common.findElementBy(homeTab, "Click on Home Tab").click();
        common.waitForElementToBeClickable(selectMaterialMaster, 10);
        common.findElement(selectMaterialMaster).click();

        common.waitForElementToBeClickable(oneView, 10);
        common.findElementBy(oneView, "Click on One view").click();

        common.waitForElementToBeClickable(newRecordOneView, 10);
        common.log("Click on add new record button");
        common.jsClick(newRecordOneView);

        common.waitForElementToBeClickable(oneViewFlow, 30);
        common.findElementBy(oneViewFlow, "Click on OneViewFlow").click();

        common.waitForElementToBeClickable(materialType, 20);
        common.jsClick(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-560", "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        common.jsClick(materialGroup);
        ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA-TC-560", "Material Group");
        common.findElement(materialGroup).sendKeys(getMatrialGroup.get(0));
        common.waitUntilElementToBeVisible(materialGrpValue);
        common.jsClick(materialGrpValue);

        common.waitForElementToBeClickable(automationNumber, 10);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");

        common.waitForElementToBeClickable(classField, 10);
        ArrayList<String> getclassField = Common.getColumnDataComponentTestData("QAA-TC-560", "Class");
        common.jsClick(classField);
        common.type(classField, getclassField.get(0));
        common.waitUntilElementToBeVisible(classValueSelect);
        common.jsClick(classValueSelect);

        common.waitForElementToBeClickable(classbrand, 10);
        ArrayList<String> getclassbrand = Common.getColumnDataComponentTestData("QAA-TC-560", "Brand");
        common.jsClick(classbrand);
        common.findElement(classbrand).sendKeys(getclassbrand.get(0));

        common.waitForElementToBeClickable(classmodel, 10);
        ArrayList<String> getclassmode = Common.getColumnDataComponentTestData("QAA-TC-560", "Model");
        common.findElement(classmodel).sendKeys(getclassmode.get(0));

        common.waitForElementToBeClickable(industrySector, 10);
        ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-560", "Industry Sector");
        common.jsClick(industrySector);
        common.findElement(industrySector).sendKeys(getIndustryType.get(0));
        common.waitUntilElementToBeVisible(industrySectValue);
        common.jsClick(industrySectValue);

        common.waitUntilElementToBeVisible(priceField);
        ArrayList<String> getPrice = Common.getColumnDataComponentTestData("QAA-TC-560", "Price");
        common.findElement(priceField).sendKeys(getPrice.get(0));
        common.log("Get Price Value: " + getPrice.get(0));

        if (image) {
            Path currentpath = Paths.get("");
            String absolutePath = currentpath.toAbsolutePath().toString() + "\\uploads\\OneView.png";
            common.findElement(attchmentField).sendKeys(absolutePath);
            common.log("Verified uploaded attachment");
        }

        common.waitForElementToBeClickable(submitButton, 10);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.pause(20);
        common.findElementBy(listView, "Click on list view").click();

        common.waitUntilElementToBeVisible(searchButton);

        common.log("Enter Automation number in search Box: " + getValueOfAutomationNumber);
        common.type(searchButton, getValueOfAutomationNumber);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.waitUntilElementToBeVisible(firstRecordOnListPage);

        String getUserRecord = firstRecordOnListPage.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        return getUserRecord;

    }

    public void verify_Short_Description_And_Attachment_Type_Config(SoftAssert softAssert, String recordNumber) {

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home Tab").click();
        common.waitForElementToBeClickable(oneView, 20);
        common.findElementBy(oneView, "List view").click();
        common.waitForElementToBeClickable(materialMaster, 20);
        common.findElementBy(materialMaster, "Click on Material master").click();
        globalSearchOneView(recordNumber);
        common.waitForElementToBeClickable(oneViewThreeDot, 10);
        common.findElementBy(oneViewThreeDot, "One view Three dot").click();
        common.waitForElementToBeClickable(configureView, 10);
        common.findElementBy(configureView, "Click on configure view").click();
        common.waitForElementToBeClickable(headerWidgetOneView, 10);
        common.findElementBy(headerWidgetOneView, "Click on header widget").click();

    }

    public void attachment_Field_Verification_Without_Attachment(SoftAssert softAssert) {

        // Attachment Field
        common.waitForElementToBeClickable(AttachmentOneView, 20);
        clearField(AttachmentOneView);
        common.waitForElementToBeClickable(closeConfigWidget, 20);
        // common.findElementBy(closeConfigWidget, "close config").click();
        common.pause(25);
        common.jsClick(closeConfigWidget);

        common.pause(10);
        // Verify image icon is not there

        softAssert.assertEquals(imageIconOneView.size(), 0);
        common.log("imageData count - " + imageIconOneView.size());

        common.pause(10);

        common.waitForElementToBeClickable(headerWidgetOneView, 10);
        common.findElementBy(headerWidgetOneView, "Click on header widget").click();

        common.waitForElementToBeClickable(AttachmentOneView, 20);
        common.findElementBy(AttachmentOneView, "Attachment drop").click();
        common.waitForElementToBeClickable(attachValue, 20);
        common.findElementBy(attachValue, "Attachment drop value").click();

        common.waitForElementToBeClickable(closeConfigWidget, 20);
        // common.findElementBy(closeConfigWidget, "close config").click();
        common.pause(10);
        common.jsClick(closeConfigWidget);

        common.pause(10);

        softAssert.assertEquals(imageIconOneView.size(), 1);
        common.log("imageData count - " + imageIconOneView.size());

    }

    public void attachment_Field_Verification_With_Attachment(SoftAssert softAssert) {

        // Attachment Field
        common.waitForElementToBeClickable(AttachmentOneView, 20);
        clearField(AttachmentOneView);
        common.waitForElementToBeClickable(closeConfigWidget, 20);
        common.pause(10);
        common.findElementBy(closeConfigWidget, "close config").click();

        common.pause(10);
        // Verify image icon is not there

        softAssert.assertEquals(imageOneView.size(), 0);
        common.log("imageData count with attch - " + imageOneView.size());

        common.pause(10);

        common.waitForElementToBeClickable(headerWidgetOneView, 10);
        common.findElementBy(headerWidgetOneView, "Click on header widget").click();

        common.waitForElementToBeClickable(AttachmentOneView, 20);
        common.findElementBy(AttachmentOneView, "Attachment drop").click();
        common.waitForElementToBeClickable(attachValue, 20);
        common.findElementBy(attachValue, "Attachment drop value").click();
        common.pause(10);
        common.waitForElementToBeClickable(closeConfigWidget, 20);
        common.findElementBy(closeConfigWidget, "close config").click();

        common.pause(10);

        softAssert.assertEquals(imageOneView.size(), 1);
        common.log("imageData count with attach - " + imageOneView.size());

    }

    public void verify_Attachment_Extensions(SoftAssert softAssert) {
        common.waitForElementToBeClickable(oneViewThreeDot, 10);
        common.findElementBy(oneViewThreeDot, "One view Three dot").click();
        common.waitForElementToBeClickable(configureView, 10);
        common.findElementBy(configureView, "Click on configure view").click();
        common.waitForElementToBeClickable(headerWidgetOneView, 10);
        common.findElementBy(headerWidgetOneView, "Click on header widget").click();

        common.waitForElementToBeClickable(attachSearch, 20);
        common.findElementBy(attachSearch, "Click on Search ").click();
        clearField(attachSearch);
        common.findElementBy(attachSearch, "search value - Attachment one view with text ")
                .sendKeys("Attachment one view with text");
        common.pause(10);
        List<WebElement> dropData = driver.findElements(By.xpath("//mat-option[@role='option']//span"));
        softAssert.assertEquals(dropData.size(), 0);
        common.log("short decs dropdown count 1 - " + dropData.size());

        common.pause(10);
        clearField(attachSearch);
        common.findElementBy(attachSearch, "search value - attachment one view plant ")
                .sendKeys("attachment one view plant");
        List<WebElement> dropDataSecondTime = driver.findElements(By.xpath("//mat-option[@role='option']//span"));
        softAssert.assertEquals(dropDataSecondTime.size(), 0);
        common.log("short decs dropdown count 2 - " + dropDataSecondTime.size());

        common.pause(20);

        clearField(attachSearch);
        common.findElement(attachSearch).click();
        common.waitForElementToBeClickable(attachValue, 20);
        common.findElementBy(attachValue, "Attachment drop value").click();
        common.jsClick(closeConfigWidget);

    }

    public void codeToNavigateToOneView(String dataset) {
        common.log("click on Home tab");
        for (int count = 0; count < 8; count++) {
            try {
                common.log("navigate to home tab " + dataset);
                common.waitForElementToBeClickable(homeTab, 30);
                common.jsClick(homeTab);
                if(!inboxMenu.isDisplayed()) {
                    common.jsClick(homeTab);
                }
                common.waitForElementToBeClickable(inboxMenu, 40);
                common.waitForElementToBeClickable(
                        driver.findElement(By.xpath("//p[normalize-space()='" + dataset + "']")), 20).click();
                break;
            } catch (Exception e) {
                common.log("Home & Data swicthing bug appeared, retrying again.");
            }
        }
    }

    public void defaultMessages() {
        WebElement defaultMsg = common.waitUntilElementToBeVisible(dataRecordDefaultMsg);
        String defaultDataRecordWidgetMsgForAdmin = defaultMsg.getText();
        common.log(defaultDataRecordWidgetMsgForAdmin);
        common.log("verify the default Header widget msg");

        softAssert.assertTrue(defaultDataRecordWidgetMsgForAdmin.contains("Nothing to see here"));
        softAssert.assertTrue(defaultDataRecordWidgetMsgForAdmin
                .contains("You can manage your One view setting to display relevant information here."));

    }

    public void clickOnWidgetConfig(WebElement widgetName) {
        common.log("verify three dots");
        try {
            common.waitUntilElementToBeVisible(oneViewThreeDot).isDisplayed();
            common.waitForElementToBeClickable(oneViewThreeDot, 20).click();
        }catch(Exception e) {
            common.log("exception found while clicking one view three dots button");
            common.waitUntilElementToBeVisible(oneViewThreeDot).isDisplayed();
            common.waitForElementToBeClickable(oneViewThreeDot, 20).click();
        }

        common.log("verify configure view button");
        common.waitForElementToBeClickable(configureView,20).click();
        common.waitForElementToBeClickable(widgetName, 30);
        common.findElementBy(widgetName, "Click on widget").click();
    }

    public void verifyKeyFieldInDataRecordWidget(SoftAssert softAssert, String datasetName) {
        // Key fields
        defaultMessages();

        // complaint
        common.waitForElementToBeClickable(compliantButton, 40);
        common.findElementBy(compliantButton, "Click on complaint").click();
        defaultMessages();

        // Non-complaint
        common.waitForElementToBeClickable(nonCompliantButton, 40);
        common.findElementBy(nonCompliantButton, "Click on non-complaint").click();
        defaultMessages();

        common.waitForElementToBeClickable(keyFieldButton, 40);
        common.findElementBy(keyFieldButton, "Click on key field").click();

        clickOnWidgetConfig(dataRecordConfig);

        common.waitForElementToBeClickable(complaintToggle, 30);
        softAssert.assertEquals(complaintToggle.isSelected(), false);
        common.log("complaint "+complaintToggle.isSelected());

        common.waitForElementToBeClickable(nonComplaintToggle, 30);
        softAssert.assertEquals(nonComplaintToggle.isSelected(), false);
        common.log("non- complaint "+nonComplaintToggle.isSelected());

        verifySystemFieldsInDataRecordWidget(7);

        common.waitForElementToBeClickable(createdBy, 30);
        common.findElementBy(createdBy, "search columns createdBy").click();

        common.waitForElementToBeClickable(closeConfigWidget, 10).click();

        common.findElementBy(recordNumberOneView, "Record Number").isDisplayed();
        common.findElementBy(recordNumvalue, "Record Number value").isDisplayed();
        common.findElementBy(createdByOneView, "Created By").isDisplayed();
        common.findElementBy(createdByvalue, "Created By Value").isDisplayed();


        common.waitForElementToBeClickable(dataTab, 30);
        common.findElementBy(dataTab, "click on data tab").click();
        searchDataset(datasetName);
        common.waitForElementToBeClickable(editdataset,50);
        common.findElementBy(editdataset, "Click on Edit dataset").click();

        common.waitForElementToBeClickable(textTypeField, 40).click();
        try {
            common.log("click on search enabled toggle");
            common.waitForElementToBeClickable(searchEnabled, 40).click();
        }catch(Exception e) {
            common.log("Exception occured, retrying"+e);
            common.waitForElementToBeClickable(searchEnabled, 40).click();
        }


        common.waitForElementToBeClickable(saveFields, 40);
        common.findElementBy(saveFields,"Save search enable config").click();

        codeToNavigateToOneView(datasetName);
        clickOnWidgetConfig(dataRecordConfig);
        verifySystemFieldsInDataRecordWidget(8);

        common.waitForElementToBeClickable(createdOn, 30);
        common.findElementBy(createdOn, "select columns createdOn").click();

        common.waitForElementToBeClickable(status, 30);
        common.findElementBy(status, "select columns status").click();

        common.waitForElementToBeClickable(textFieldOne, 30);
        common.findElementBy(textFieldOne, "select columns textFieldOne").click();

        common.waitForElementToBeClickable(visibleOnlyOneView, 30);
        common.findElementBy(visibleOnlyOneView, "Click on visible only").click();

        softAssert.assertEquals(systemFields.size(), 4);
        softAssert.assertEquals(createdOn.isDisplayed(), true);
        softAssert.assertEquals(createdBy.isDisplayed(), true);
        softAssert.assertEquals(status.isDisplayed(), true);
        softAssert.assertEquals(textFieldOne.isDisplayed(), true);

        common.waitForElementToBeClickable(visibleOnlyOneView, 30);
        common.findElementBy(visibleOnlyOneView, "Click on visible only").click();
        verifySystemFieldsInDataRecordWidget(8);
        common.waitForElementToBeClickable(closeConfigWidget, 10).click();
        common.findElementBy(recordNumberOneView, "Record Number").isDisplayed();
        common.findElementBy(recordNumvalue, "Record Number value").isDisplayed();
        common.findElementBy(createdByOneView, "Created By").isDisplayed();
        common.findElementBy(createdByvalue, "Created By Value").isDisplayed();
        common.findElementBy(textTypeFieldHeader, "Text Field").isDisplayed();
        common.findElementBy(textTypeFieldHeaderValue, "Text Field Value").isDisplayed();
        common.findElementBy(statusColumn, "Status").isDisplayed();
        common.findElementBy(statusColumnValue, "Created By Value").isDisplayed();
        common.findElementBy(createdOnColumn, "Created On").isDisplayed();


    }

    public void verifySystemFieldsInDataRecordWidget(int countField) {

        common.log("Verify fields count -"+countField);
        softAssert.assertEquals(systemFields.size(), countField);
        softAssert.assertEquals(createdOn.isDisplayed(), true);
        softAssert.assertEquals(createdBy.isDisplayed(), true);
        softAssert.assertEquals(status.isDisplayed(), true);
        softAssert.assertEquals(modifiedBy.isDisplayed(), true);
        softAssert.assertEquals(modifiedOn.isDisplayed(), true);
        softAssert.assertEquals(shortDescrip.isDisplayed(), true);
        softAssert.assertEquals(longDescrip.isDisplayed(), true);

        if(countField==8) {
            softAssert.assertEquals(textFieldOne.isDisplayed(), true);
        }
    }


    public String createNewRecordCDE(SoftAssert softAssert, String materialTypeValue, String materialGrpValue, String baseUnitValue, String nameValue) {

        common.waitForElementToBeClickable(dataTab, 300).click();
        common.pause(20);
        common.findElementBy(dataTab, "Click on data Tab").click();


        common.log("Click on Search");
        common.waitUntilElementToBeVisible(search);

        common.type(search, "Critical Data Element");
        common.waitForElementToBeClickable(selectcriticalDataElement, 40);
        common.findElement(selectcriticalDataElement).click();

        common.waitForElementToBeClickable(newRecordBtn,40);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.waitForElementToBeClickable(formForCreationCDE, 30);
        common.findElementBy(formForCreationCDE, "Click on Form For Record Creation").click();

        common.waitForElementToBeClickable(materialType, 40);

        common.jsClick(materialType);
        common.findElement(materialType).sendKeys(materialTypeValue);
        common.waitForElementToBeClickable("//span[contains (text(),'"+materialTypeValue+"')]",40);
        driver.findElement(By.xpath("//span[contains (text(),'"+materialTypeValue+"')]")).click();
        common.log("Material type value - "+materialTypeValue);

        common.jsClick(materialGroup);
        common.findElement(materialGroup).sendKeys(materialGrpValue);
        common.waitForElementToBeClickable("//span[contains (text(),'"+materialGrpValue+"')]",40);
        driver.findElement(By.xpath("//span[contains (text(),'"+materialGrpValue+"')]")).click();
        common.log("Material group value - "+materialGrpValue);

        common.waitForElementToBeClickable(automationNumber, 10);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");

        common.waitForElementToBeClickable(nameField, 20);
        common.findElementBy(nameField, "click on name field").click();
        common.findElement(nameField).sendKeys(nameValue);
        common.log("Name value - "+nameValue);

        common.waitForElementToBeClickable(baseUnitOfMeasureInputField, 20);
        common.findElement(baseUnitOfMeasureInputField).click();
        common.findElement(baseUnitOfMeasureInputField).sendKeys(baseUnitValue);
        try {
            common.waitForElementToBeClickable("//span[contains (text(),'"+baseUnitValue+"')]", 40).click();
            common.log("Base Unit of Measure value - "+baseUnitValue);
        }catch(Exception e) {
            common.log("exception occured, retrying"+e);
            common.waitForElementToBeClickable("//span[contains (text(),'"+baseUnitValue+"')]", 40).click();
            common.log("Base Unit of Measure value - "+baseUnitValue);
        }

        common.waitForElementToBeClickable(availableField, 80);
        common.findElementBy(availableField, "click on available checkbox").click();
        common.log("Available check value - true");

        common.waitForElementToBeClickable(submitButton, 10);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.waitUntilElementToBeVisible(searchButton);

        common.log("Enter Automation number in search Box: " + getValueOfAutomationNumber);
        common.type(searchButton, getValueOfAutomationNumber);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.waitUntilElementToBeVisible(firstRecordOnListPage);

        String getUserRecord = firstRecordOnListPage.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        return getUserRecord;

    }

    public void verify_Complaint_And_NonCompliant(SoftAssert softAssert) {
        clickOnWidgetConfig(dataRecordConfig);
        common.pause(20);
        common.log("complaintToggle "+complaintToggle.isSelected());
        common.log("non-complaintToggle "+nonComplaintToggle.isSelected());
        if(!complaintToggle.isSelected()) {
            common.pause(20);
            common.waitForElementToBeClickable(complaintToggleSelect, 40).click();
        }
        if(!nonComplaintToggle.isSelected()) {
            common.pause(20);
            common.waitForElementToBeClickable(nonComplaintToggleSelect, 40).click();
        }

        common.log("fields - createdBy.isEnabled() "+createdBy.isSelected());
        //verify key fields
        common.pause(20);
        if (!createdBy.isSelected()) {
            common.waitForElementToBeClickable(createdBy, 30);
            common.log("select columns createdBy");
            common.jsClick(createdBy);

        }

        if (!createdOn.isSelected()) {
            common.waitForElementToBeClickable(createdOn, 30);
            common.log("select columns createdOn");
            common.jsClick(createdOn);
        }

        if (!status.isSelected()) {
            common.waitForElementToBeClickable(status, 30);
            common.log("select columns status");
            common.jsClick(status);
        }

        if (!checkBoxMattype.isSelected()) {
            common.waitForElementToBeClickable(checkBoxMattype, 30);
            common.log("select columns checkBoxMattype");
            common.jsClick(checkBoxMattype);
        }

        if (!checkBoxAvailable.isSelected()) {
            common.waitForElementToBeClickable(checkBoxAvailable, 30);
            common.log("select columns checkBoxAvailable");
            common.jsClick(checkBoxAvailable);;
        }

        if (!checkBoxDate.isSelected()) {
            common.waitForElementToBeClickable(checkBoxDate, 30);
            common.log("select columns checkBoxDate");
            common.jsClick(checkBoxDate);
        }

        common.waitForElementToBeClickable(cogSearchCloumns, 30).click();
        common.findElementBy(cogSearchCloumns, "Column search").sendKeys("Plant");
        softAssert.assertEquals(systemFields.size(), 0);

        clearField(cogSearchCloumns);
        common.findElementBy(cogSearchCloumns, "Column search").sendKeys("Price");
        softAssert.assertEquals(systemFields.size(), 0);

        /*issue exits will uncomment after fix
         * clearField(cogSearchCloumns); common.findElementBy(cogSearchCloumns,
         * "Column search").sendKeys("Type");
         * softAssert.assertEquals(systemFields.size(), 0);
         */

        common.waitForElementToBeClickable(closeConfigWidget, 10).click();

        softAssert.assertEquals(tableCount.size(), 7);
        common.findElementBy(recordNumberOneView, "Record Number").isDisplayed();
        common.findElementBy(createdByOneView, "Created By").isDisplayed();
        common.findElementBy(createdByvalue, "Created By Value").isDisplayed();
        common.findElementBy(statusColumn, "Status").isDisplayed();
        common.findElementBy(statusColumnValue, "Created By Value").isDisplayed();
        common.findElementBy(AvailableColumn, "Available").isDisplayed();
        common.findElementBy(AvailableColumnValue, "Available Value").isDisplayed();
        common.findElementBy(dateColumn, "Date").isDisplayed();
        common.findElementBy(dateColumnValue, "Date Value").isDisplayed();

        common.pause(10);
        // Verifying complaint data
        common.waitForElementToBeClickable(compliantButton, 30).click();
        softAssert.assertEquals(tableCount.size(), 2);
        softAssert.assertEquals(common.findElementBy(filterMaterialType, "Material type field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(mTypeHeaderValue, "Material type value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(nameHeaderValue, "Name field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(textHeaderValue, "Name field value").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(materialTypeRule, "Material type Rule").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialRule, "Material rule").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(nameRule, "Name Field Rule").isDisplayed(), true);

        // Verifying non-complaint data
        common.waitForElementToBeClickable(nonCompliantButton, 30).click();
        softAssert.assertEquals(tableCount.size(), 2);

        softAssert.assertEquals(common.findElementBy(baseUnitHeader, "Base unit of measure field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(baseUnitHeaderValue, "Base unit of measure field value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialGrpHeader, "Material group field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialGrpHeaderValue, "Material group field value").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(baseUnitRule, "Base unit Rule").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialGrpRule, "Material group rule").isDisplayed(), true);


    }

    public void defaultMsgsForComAndNonCom(String type) {
        WebElement defaultMsg = common.waitUntilElementToBeVisible(dataRecordDefaultMsg);
        String defaultDataRecordWidgetMsgForAdmin = defaultMsg.getText();
        common.log(defaultDataRecordWidgetMsgForAdmin);
        common.log("verify the default Header widget msg - compliant and non-compliant");

        if("Comp".equalsIgnoreCase(type)) {
            softAssert.assertTrue(defaultDataRecordWidgetMsgForAdmin.contains("Nothing to see here"));
            softAssert.assertTrue(defaultDataRecordWidgetMsgForAdmin
                    .contains("You can manage your One view setting to display relevant information here."));
        }else if("NonComp".equalsIgnoreCase(type)){
            softAssert.assertTrue(defaultDataRecordWidgetMsgForAdmin.contains("Nothing to see here"));
            softAssert.assertTrue(defaultDataRecordWidgetMsgForAdmin
                    .contains("All fields marked as CDE are Compliant."));
        }

    }

    public void verify_Complaint(SoftAssert softAssert) {

        common.waitForElementToBeClickable(compliantButton, 30).click();
        softAssert.assertEquals(tableCount.size(), 4);
        softAssert.assertEquals(common.findElementBy(filterMaterialType, "Material type field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(mTypeHeaderValue, "Material type value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialTypeRule, "Material type Rule").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialRule, "Material rule").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(baseUnitHeader, "Base unit of measure field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(baseUnitHeaderValueEach, "Base unit of measure field value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(baseUnitRule, "Base unit Rule").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(materialGrpHeader, "Material group field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialGrpHeaderValueMechanics, "Material group field value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialGrpRule, "Material group rule").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(nameHeaderValue, "Name field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(textHeaderValue, "Name field value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(nameRule, "Name Field Rule").isDisplayed(), true);

        common.waitForElementToBeClickable(nonCompliantButton, 30).click();
        softAssert.assertEquals(tableCount.size(), 0);
        defaultMsgsForComAndNonCom("Comp");
    }

    public void verify_NonComplaint(SoftAssert softAssert) {

        common.waitForElementToBeClickable(nonCompliantButton, 30).click();
        softAssert.assertEquals(tableCount.size(), 4);
        softAssert.assertEquals(common.findElementBy(filterMaterialType, "Material type field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(mTypeHeaderValueCbau, "Material type value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialTypeRule, "Material type Rule").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(materialRule, "Material rule").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(baseUnitHeader, "Base unit of measure field").isDisplayed(), true);
        softAssert.assertEquals(
                common.findElementBy(baseUnitHeaderValue, "Base unit of measure field value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(baseUnitRule, "Base unit Rule").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(materialGrpHeader, "Material group field").isDisplayed(), true);
        softAssert.assertEquals(
                common.findElementBy(materialGrpHeaderValue, "Material group field value").isDisplayed(),
                true);
        softAssert.assertEquals(common.findElementBy(materialGrpRule, "Material group rule").isDisplayed(), true);

        softAssert.assertEquals(common.findElementBy(nameHeaderValue, "Name field").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(blankValue, "Name field value").isDisplayed(), true);
        softAssert.assertEquals(common.findElementBy(nameRule, "Name Field Rule").isDisplayed(), true);

        common.waitForElementToBeClickable(compliantButton, 30).click();
        softAssert.assertEquals(tableCount.size(), 0);
        defaultMsgsForComAndNonCom("NonComp");

        clickOnWidgetConfig(dataRecordConfig);
        common.pause(20);
        common.log("complaintToggle Final "+complaintToggle.isSelected());
        common.log("non-complaintToggle Final "+nonComplaintToggle.isSelected());
        if(complaintToggle.isSelected()) {
            common.pause(20);
            common.waitForElementToBeClickable(complaintToggleSelect, 40).click();
        }
        if(nonComplaintToggle.isSelected()) {
            common.pause(20);
            common.waitForElementToBeClickable(nonComplaintToggleSelect, 40).click();
        }

        if (createdBy.isEnabled()) {
            common.waitForElementToBeClickable(createdBy, 30);
            common.log("unselect columns createdBy");
            common.jsClick(createdBy);
        }

        if (createdOn.isEnabled()) {
            common.waitForElementToBeClickable(createdOn, 30);
            common.log("unselect columns createdOn");
            common.jsClick(createdOn);
        }

        if (status.isEnabled()) {
            common.waitForElementToBeClickable(status, 30);
            common.log("unselect columns status");
            common.jsClick(status);
        }

        if (checkBoxMattype.isEnabled()) {
            common.waitForElementToBeClickable(checkBoxMattype, 30);
            common.log("unselect columns checkBoxMattype");
            common.jsClick(checkBoxMattype);
        }

        if (checkBoxAvailable.isEnabled()) {
            common.waitForElementToBeClickable(checkBoxAvailable, 30);
            common.log("unselect columns checkBoxAvailable");
            common.jsClick(checkBoxAvailable);
        }

        if (checkBoxDate.isEnabled()) {
            common.waitForElementToBeClickable(checkBoxDate, 30);
            common.log("unselect columns checkBoxDate");
            common.jsClick(checkBoxDate);
        }

        common.waitForElementToBeClickable(closeConfigWidget, 10).click();
    }


    public void createNewDQMatrix(String matrixName, String[] ruleNames){
        common.waitUntilElementToBeVisible(formsAndRulesButton);
        common.log("Click on Forms and Rules");
        common.findElement(formsAndRulesButton).click();

        common.waitUntilElementToBeVisible(dataQualityScoresOption);
        common.log("Click on Data Quality Score option");
        common.findElement(dataQualityScoresOption).click();

        common.waitUntilElementToBeVisible(newScoreButton);
        common.log("Click on new score");
        common.findElement(newScoreButton).click();

        common.waitUntilElementToBeVisible(nameInputField);
        common.log("Add a Matrix name:"+matrixName);
        common.type(nameInputField, matrixName );

        for(String ruleName: ruleNames)
        {
            addRulesToMatrix(ruleName);
        }
        common.waitForElementToBeClickable(dataQualityScoreHeading,10).click();
        common.log("Click on Balance icon");
        common.jsClick(balanceIcon);

        common.log("Click on confirm in Balance popup");
        common.waitUntilElementToBeVisible(confirmBalance);
        common.jsClick(confirmBalance);

    }

    public void addRulesToMatrix(String ruleName){

        common.log("Click on Business Rule field");
        common.log("Add Rule: "+ruleName);
        common.type(businessRuleInputField, ruleName);
        common.waitForElementToBeClickable("//span[contains(text(),\"" +ruleName+ "\")]",10).click();
        common.clearAndPasteUsingAction(businessRuleInputField,"");
    }

    public void verifyThresholdInMatrix(Boolean isDisabled){

        if (isDisabled) {
            common.log("Hover on Threshold Bar");
            common.waitForElementToBeVisible(disabledThreshold, 20);
            common.waitUntilElementToBeVisible(disabledThreshold);

            common.moveToElement(disabledThreshold);
            common.waitUntilElementToBeVisible(thresholdHelpMsg);
            String configHelpMsg = thresholdHelpMsg.getText();
            softAssert.assertTrue(configHelpMsg.contains("Please enable score threshold to configure"),"The Threshold message is not visible");
            common.log("Verify that When Threshold is Disabled : " + configHelpMsg + ", is coming.");
            common.keyPressUsingActionClass(Keys.ESCAPE);
        }
        else{
            common.waitForElementToBeClickable(thresholdToggel,10).click();
            common.log("Enable the Threshold Toggle");

        }

        common.log("Hover on ToolTip (?)");
        common.waitForElementToBeVisible(thresholdToolTip, 20);


        common.moveToElement(thresholdToolTip);
        common.waitUntilElementToBeVisible(thresholdHelpMsg2);
        String configHelpMsg2 = thresholdHelpMsg2.getText();
        softAssert.assertTrue(configHelpMsg2.contains("Enable score thresholds to customize and apply color-coded score ranges."),"The Threshold Tooltip is not visible");
        common.log("Verify that on hovering on Tooltip for Threshold is : " + configHelpMsg2 +", is coming.");
        common.keyPressUsingActionClass(Keys.ESCAPE);
    }

    public void navigateToDatasetAtDataTab(String dataset) {
        common.log("click on Data tab");
        for (int counter=0;counter<8;counter++)
        {
            common.waitForElementToBeClickable(dataTab, 10).click();
            try{
                common.waitForElementToBeClickable(searchDataAtDataTab,20).click();
                common.log("Enter the dataset name:"+dataset);
                common.waitForElementToBeVisible(searchDataAtDataTab, 40).sendKeys(dataset);
                common.log("click on dataset");
                common.waitForElementToBeClickable("//span[normalize-space()='"+ dataset +"']", 5).click();
                break;
            }catch (Exception e)
            {
                common.log("Home & Data swicthing bug appeared, retrying again.");
            }

        }
    }
    public void saveMatrix(){
        common.waitForElementToBeClickable(saveButtonView,10).click();
        common.log("Save the Matrix");
    }

    public void deleteDQMatrix(String matrixName){
        common.log("Search the Name of the Matrix.");

        try {
            common.waitUntilElementToBeVisible(searchMatrixName).sendKeys(matrixName);
            common.log("click on Ellipsis icon");
        }
        catch (Exception e){
            common.waitUntilElementToBeVisible(searchMatrixName).sendKeys(matrixName);
            common.log("click on Ellipsis icon");
        }
        try {

            common.waitForElementToBeClickable(ellipsisMatrix, 10).click();
            common.log("click on Delete button.");
            common.waitForElementToBeClickable(deleteMatrix, 10).click();
        }
        catch(Exception e){

            common.waitForElementToBeClickable(ellipsisMatrix, 10).click();
            common.log("click on Delete button.");
            common.waitForElementToBeClickable(deleteMatrix, 10).click();
        }

        common.log("click on Confirm button.");
        common.waitForElementToBeClickable(confirmDeleteMatrix,10).click();
    }


    public String createNewRecordForDQM(boolean isSuccess, String[] successValues , String[]errorValues){

        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on New Record Button");
        common.jsClick(newRecordBtn);


        common.waitUntilElementToBeVisible(flowSearchInputField);

        common.waitForElementToBeClickable(flowSearchInputField, 10).sendKeys("OneViewFlow");

        common.waitUntilElementToBeVisible(oneViewFlow);
        common.jsClick(oneViewFlow);



        // Material type
        common.waitForElementToBeVisible(materialType,60);
        common.jsClick(materialType);
        if (isSuccess) {
            common.findElement(materialType).sendKeys(successValues[3]);
            common.waitForElementToBeVisible("//span[contains(text(),"+successValues[3]+")]",10);
            common.waitForElementToBeClickable("//span[contains(text(),'"+successValues[3]+"')]",10).click();

        } else {
            common.findElement(materialType).sendKeys(errorValues[3]);


            common.waitForElementToBeVisible("//span[contains(text()," + errorValues[3] + ")]", 10);
            common.waitForElementToBeClickable("//span[contains(text(),'" + errorValues[3] + "')]", 10).click();
        }
        // Volume Unit
        common.jsClick(volumeUnitField);
        if (isSuccess) {


            common.findElement(volumeUnitField).sendKeys(successValues[1]);
            common.waitForElementToBeVisible("//span[contains(text(),"+successValues[1]+")]",10);
            common.waitForElementToBeClickable("//span[contains(text(),'"+successValues[1]+"')]",10).click();
        } else {
            common.findElement(volumeUnitField).sendKeys(errorValues[1]);

            common.waitForElementToBeVisible("//span[contains(text()," + errorValues[1] + ")]", 10);
            common.waitForElementToBeClickable("//span[contains(text(),'" + errorValues[1] + "')]", 10).click();
        }
        //Material Group :
        common.waitForElementToBeVisible(materialGroupField,60);
        common.jsClick(materialGroupField);
        if (isSuccess) {
            common.findElement(materialGroupField).sendKeys(successValues[4]);
            common.waitForElementToBeVisible("//span[contains(text(),"+successValues[4]+")]",10);
            common.waitForElementToBeClickable("//span[contains(text(),'"+successValues[4]+"')]",10).click();

        } else {
            common.findElement(materialGroupField).sendKeys(errorValues[4]);


            common.waitForElementToBeVisible("//span[contains(text()," + errorValues[4] + ")]", 10);
            common.waitForElementToBeClickable("//span[contains(text(),'" + errorValues[4] + "')]", 10).click();
        }

        //Base Unit of Measure:
        common.waitForElementToBeVisible(baseUnitOfMeasureField,60);
        common.jsClick(baseUnitOfMeasureField);
        if (isSuccess) {
            common.findElement(baseUnitOfMeasureField).sendKeys(successValues[0]);
            common.waitForElementToBeVisible("//span[contains(text(),"+successValues[0]+")]",10);
            common.waitForElementToBeClickable("//span[contains(text(),'"+successValues[0]+"')]",10).click();

        } else {
            common.findElement(baseUnitOfMeasureField).sendKeys(errorValues[0]);


            common.waitForElementToBeVisible("//span[contains(text()," + errorValues[0] + ")]", 10);
            common.waitForElementToBeClickable("//span[contains(text(),'" + errorValues[0] + "')]", 10).click();
        }

        //Order Unit :
        common.waitForElementToBeVisible(orderUnitFieldInput,60);
        common.jsClick(orderUnitFieldInput);
        if (isSuccess) {
            common.findElement(orderUnitFieldInput).sendKeys(successValues[2]);
            common.waitForElementToBeVisible("//span[contains(text(),"+successValues[2]+")]",10);
            common.waitForElementToBeClickable("//span[contains(text(),'"+successValues[2]+"')]",10).click();

        } else {
            common.findElement(orderUnitFieldInput).sendKeys(errorValues[2]);


            common.waitForElementToBeVisible("//span[contains(text()," + errorValues[2] + ")]", 10);
            common.waitForElementToBeClickable("//span[contains(text(),'" + errorValues[2] + "')]", 10).click();
        }
        // Automation Number
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitUntilElementToBeVisible(submitButton);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        // Search the Record using Automation number:

        common.waitUntilElementToBeVisible(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");

        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.waitUntilElementToBeVisible(viewDropDownIcon);
            common.jsClick(viewDropDownIcon);
            common.log("Click on view drop down Icon");


            common.waitUntilElementToBeVisible(defaultViewOption);
            common.jsClick(defaultViewOption);
            common.log("Click on Default view option");
        }

        common.waitUntilElementToBeClickable(searchButton).sendKeys(creationOfParentWithChild.getAutomationNumber());
        common.log("Enter Automation number in search Box: " + creationOfParentWithChild.getAutomationNumber());
        common.waitUntilElementToBeVisible(applyButton);
        common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
        common.jsClick(applyButton);
        common.waitUntilElementToBeVisible(firstRecordOnListPage);
        String getUserRecord = firstRecordOnListPage.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");
        return getUserRecord;

    }
    public void verifyDQMWidget(Boolean isSuccess, String DQMName){

        common.waitForElementToBeClickable(DQMSelectInWidgetIcon,10).click();
        common.log("Click on the DQM select dropdown icon.");
        common.waitForElementToBeClickable(searchBoxInDQMWidgetList,10).sendKeys(DQMName);
        common.log("Search for the Matrix name");
        common.waitForElementToBeClickable(selectDQMatrixinWidgte,10).click();
        common.log("Click on the matrix to select it.");

        if (isSuccess) {
            //Accuracy :
            common.waitForElementToBeVisible(ruleCategory1Name, 10);
            String categoryName1 = ruleCategory1Name.getText();
            softAssert.assertTrue(categoryName1.contains("Accuracy"));
            common.log("The Category is " + categoryName1);
            // %
            common.waitForElementToBeVisible(ruleCategory1Percentage, 10);
            String category1Percentage = ruleCategory1Percentage.getText();
            softAssert.assertTrue(category1Percentage.contains("25%"));
            common.log("The Category Percentage is " + category1Percentage);

            //Completeness :
            common.waitForElementToBeVisible(ruleCategory2Name, 10);
            String categoryName2 = ruleCategory2Name.getText();
            softAssert.assertTrue(categoryName2.contains("Completeness"));
            common.log("The Category is " + categoryName2);
            // %
            common.waitForElementToBeVisible(ruleCategory2Percentage, 10);
            String category2Percentage = ruleCategory2Percentage.getText();
            softAssert.assertTrue(category2Percentage.contains("25%"));
            common.log("The Category Percentage is " + category2Percentage);

            //Consistency :

            WebElement categoryColor = common.findElement(ruleCategoryConsistency);
            String textClass = categoryColor.getAttribute("class");
            softAssert.assertEquals(textClass, "gray-out");
            common.log("The Category colour is grey out for Consistency");

            //Timeliness :
            common.waitForElementToBeVisible(ruleCategory3Name, 10);
            String categoryName3 = ruleCategory3Name.getText();
            softAssert.assertTrue(categoryName3.contains("Timeliness"));
            common.log("The Category is " + categoryName3);
            // %
            common.waitForElementToBeVisible(ruleCategory3Percentage, 10);
            String category3Percentage = ruleCategory3Percentage.getText();
            softAssert.assertTrue(category3Percentage.contains("25%"));
            common.log("The Category Percentage is " + category3Percentage);

            //Uniqueness :
            common.waitForElementToBeVisible(ruleCategory4Name, 10);
            String categoryName4 = ruleCategory4Name.getText();
            softAssert.assertTrue(categoryName4.contains("Timeliness"));
            common.log("The Category is " + categoryName4);
            // %
            common.waitForElementToBeVisible(ruleCategory4Percentage, 10);
            String category4Percentage = ruleCategory4Percentage.getText();
            softAssert.assertTrue(category4Percentage.contains("25%"));
            common.log("The Category Percentage is " + category4Percentage);

            //Overall DQ Score :
            common.waitForElementToBeVisible(overallDQScoreCircle, 10);
            String overallScoreOfMatrix = overallDQScoreCircle.getText();
            softAssert.assertEquals(overallScoreOfMatrix,category1Percentage+category2Percentage+category3Percentage+category4Percentage);
            common.log("The Overall DQ Score Percentage is: " + overallScoreOfMatrix);
        }

        else {
            //Accuracy :
            common.waitForElementToBeVisible(ruleCategory1Name, 10);
            String categoryName1 = ruleCategory1Name.getText();
            softAssert.assertTrue(categoryName1.contains("Accuracy"));
            common.log("The Category is " + categoryName1);
            // %
            common.waitForElementToBeVisible(ruleCategory1Percentage, 10);
            String category1Percentage = ruleCategory1Percentage.getText();
            softAssert.assertTrue(category1Percentage.contains("25%"));
            common.log("The Category Percentage is " + category1Percentage);

            //Completeness :
            common.waitForElementToBeVisible(ruleCategory2Name, 10);
            String categoryName2 = ruleCategory2Name.getText();
            softAssert.assertTrue(categoryName2.contains("Completeness"));
            common.log("The Category is " + categoryName2);
            // %
            common.waitForElementToBeVisible(ruleCategory2Percentage, 10);
            String category2Percentage = ruleCategory2Percentage.getText();
            softAssert.assertTrue(category2Percentage.contains("25%"));
            common.log("The Category Percentage is " + category2Percentage);

            //Consistency :

            WebElement categoryColor = common.findElement(ruleCategoryConsistency);
            String textClass = categoryColor.getAttribute("class");
            softAssert.assertEquals(textClass, "gray-out");
            common.log("The Category colour is grey out for Consistency");

            //Timeliness :
            common.waitForElementToBeVisible(ruleCategory3Name, 10);
            String categoryName3 = ruleCategory3Name.getText();
            softAssert.assertTrue(categoryName3.contains("Timeliness"));
            common.log("The Category is " + categoryName3);
            // %
            common.waitForElementToBeVisible(ruleCategory3Percentage, 10);
            String category3Percentage = ruleCategory3Percentage.getText();
            softAssert.assertTrue(category3Percentage.contains("0%"));
            common.log("The Category Percentage is " + category3Percentage);

            //Uniqueness :
            common.waitForElementToBeVisible(ruleCategory4Name, 10);
            String categoryName4 = ruleCategory4Name.getText();
            softAssert.assertTrue(categoryName4.contains("Timeliness"));
            common.log("The Category is " + categoryName4);
            // %
            common.waitForElementToBeVisible(ruleCategory4Percentage, 10);
            String category4Percentage = ruleCategory4Percentage.getText();
            softAssert.assertTrue(category4Percentage.contains("12.5%"));
            common.log("The Category Percentage is " + category4Percentage);

            //Overall DQ Score :
            common.waitForElementToBeVisible(overallDQScoreCircle, 10);
            String overallScoreOfMatrix = overallDQScoreCircle.getText();
            softAssert.assertEquals(overallScoreOfMatrix,category1Percentage+category2Percentage+category3Percentage+category4Percentage);
            common.log("The Overall DQ Score Percentage is: " + overallScoreOfMatrix);

        }

    }







    public String createNewRecordForCRAndAttachmentWidget() throws Exception {
        common.waitForElementToBeClickable(homeTab, 20);
        common.findElementBy(homeTab, "Click on Home Tab").click();
        common.waitForElementToBeClickable(selectMaterialMaster, 10);
        common.findElement(selectMaterialMaster).click();

        common.waitForElementToBeClickable(oneView, 10);
        common.findElementBy(oneView, "Click on One view").click();

        common.waitForElementToBeClickable(newRecordOneView, 10);
        common.log("Click on add new record button");
        common.jsClick(newRecordOneView);

        common.waitForElementToBeClickable(CRandAttachmentsWidgetFlow, 30);
        common.findElementBy(CRandAttachmentsWidgetFlow, "Click on Flow").click();

        common.waitForElementToBeClickable(materialType, 20);
        common.jsClick(materialType);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-560", "Material Type");
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        common.log("upload Images (png, jpeg, jpg) for image attachment field");

        Path currentpath = Paths.get("");
        String absolutePathOfPngFile = currentpath.toAbsolutePath().toString() + "\\uploads\\OneView.png";
        String absolutePathofJpgFile = currentpath.toAbsolutePath().toString() + "\\uploads\\samplel.jpg";
        String absolutePathofJpegFile = currentpath.toAbsolutePath().toString() + "\\uploads\\MdoRest.jpeg";

        common.findElement(imageAttachment).sendKeys(absolutePathOfPngFile);
        common.findElement(imageAttachment).sendKeys(absolutePathofJpgFile);
        common.findElement(imageAttachment).sendKeys(absolutePathofJpegFile);

        common.log("upload doc and docx type files for doc attachment field");
        String absolutePathOfDocFile = currentpath.toAbsolutePath().toString() + "\\uploads\\samplec.doc";
        String absolutePathofDocxFile = currentpath.toAbsolutePath().toString() + "\\uploads\\sampley.docx";
        common.findElement(docAttachment).sendKeys(absolutePathOfDocFile);
        common.findElement(docAttachment).sendKeys(absolutePathofDocxFile);

        common.log("upload pdf type files for pdf attachment field");
        String absolutePathOfPdfFile = currentpath.toAbsolutePath().toString() + "\\uploads\\test.pdf";
        common.findElement(pdfAttachment).sendKeys(absolutePathOfPdfFile);

        common.log("upload ppt and pptx types fiels for ppt attachment field ");
        String absolutePathOfPptFile = currentpath.toAbsolutePath().toString() + "\\uploads\\sampled.pptx";
        String absolutePathOfPptxFile = currentpath.toAbsolutePath().toString()
                + "\\uploads\\sampleu.ppt";
        common.findElement(pptAttachment).sendKeys(absolutePathOfPptFile);
        common.findElement(pptAttachment).sendKeys(absolutePathOfPptxFile);

        common.log("upload xls,xlsx,csv files for csv attachment field");
        String absolutePathOfCsvFile = currentpath.toAbsolutePath().toString() + "\\uploads\\samplec.csv";
        String absolutePathOfXlsFile = currentpath.toAbsolutePath().toString()
                + "\\uploads\\sampleX.xls";
        String absolutePathOfXlsxFile = currentpath.toAbsolutePath().toString()
                + "\\uploads\\sampleXl.xlsx";
        common.findElement(csvAttachment).sendKeys(absolutePathOfCsvFile);
        common.findElement(csvAttachment).sendKeys(absolutePathOfXlsFile);
        common.findElement(csvAttachment).sendKeys(absolutePathOfXlsxFile);

        common.log("upload zip file for zip attachment field");
        String absolutePathOfZipFile = currentpath.toAbsolutePath().toString() + "\\uploads\\Test.zip";
        common.findElement(zipAttachment).sendKeys(absolutePathOfZipFile);

        common.log("upload txt file for txt attachment field");
        String absolutePathOfTxtFile = currentpath.toAbsolutePath().toString() + "\\uploads\\samplayy.txt";
        common.findElement(txtAttachment).sendKeys(absolutePathOfTxtFile);
        common.pause(100);
        common.waitForElementToBeClickable(automationNumber, 10);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");

        common.waitForElementToBeClickable(submitButton, 10);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.log("clicking list view");

        try {
            common.pause(20);
            common.waitForElementToBeClickable(listView,60).click();
        }
        catch (Exception e) {
            common.pause(20);
            common.jsClick(listView);
        }


        common.waitUntilElementToBeVisible(searchButton);

        common.log("Enter Automation number in search Box: " + getValueOfAutomationNumber);
        common.type(searchButton, getValueOfAutomationNumber);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.waitUntilElementToBeVisible(getRecordNumber);

        String getUserRecord = getRecordNumber.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        return getUserRecord;

    }

    public void verifyChangeRequestAndAttachmentWidget(SoftAssert softAssert, String recordNumber) {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home Tab").click();
        common.waitForElementToBeClickable(oneView, 20);
        common.findElementBy(oneView, "List view").click();
        common.waitForElementToBeClickable(materialMaster, 20);
        common.findElementBy(materialMaster, "Click on Material master").click();
        globalSearchOneView(recordNumber);

        common.log("verify the open CR count and it should be 1");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(openCRWhenCountisGreaterthanZero).getText(), "1",
                "Open CR count is not 1");
        common.log("click on open CR");
        common.waitUntilElementToBeClickable(openCRWhenCountisGreaterthanZero).click();
        common.log("verify that process status open filter is displayed");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(processStatusOpen).isDisplayed(), true,
                "process status open filter is not displayed");
        common.log("verify that latest process log context is auto expaned");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(actionPerformed).isDisplayed(), true,
                "latest process log context not auto expanded");
        common.log("switch to completed CR ");
        common.waitForElementToBeClickable(switchBetweenProcessStatus, 20).click();
        common.waitForElementToBeClickable(completedCRBtn, 20).click();
        common.log("verify that process status completed filter is displayed ");
        softAssert.assertEquals(common.waitForElementToBeVisible(processStatusCompleted, 20).isDisplayed(), true,
                "process status completed filer not displayed");
        common.log("verify the message when completed CR is empty");
        softAssert.assertEquals(common.waitForElementToBeVisible(noProcessLogDataFound, 20).getText(),
                "No process log data found", "log data found message not displayed");
        common.log("switch back to process status open filter");
        common.waitForElementToBeClickable(switchBetweenProcessStatus, 20).click();
        common.waitForElementToBeClickable(openCRBtn, 20).click();
        common.log("verify that process status open filter is displayed");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(processStatusOpen).isDisplayed(), true,
                "open status displayed");
        common.log("close process log page");
        common.waitForElementToBeClickable(closeIconForProcessLog, 20).click();
        verifyAttachmentsWidget(softAssert);
        ArrayList<String> fileNames = verifyWhetherAttachmentsFilesAreDownloadableOrNot();
        verifyFileDownloads(fileNames, softAssert);

    }

    public void verifyFileDownloads(ArrayList<String> fileNames, SoftAssert softAssert) {
        ArrayList<File> listForTheFilesInDownload = new ArrayList();

        File directory = new File("temporaryFolderForDownloads\\");
        File[] files = directory.listFiles(File::isFile);

        for (File file : files) {
            listForTheFilesInDownload.add(file);
            common.log("Name of the downloaded file is : "+file.getName());
        }

        Collections.sort(listForTheFilesInDownload);
        Collections.sort(fileNames);
        softAssert.assertEquals(listForTheFilesInDownload.size(),
                fileNames.size(),"downloaded files verified");
    }

    public void verifyAttachmentsWidget(SoftAssert softAssert) {
        common.waitForElementToBeClickable(threeDotsEllipsisForOneView, 20).click();
        common.waitForElementToBeClickable(configureView, 20).click();
        common.waitForElementToBeClickable(attachments, 20).click();
        common.pause(20);
        if (allFilter.isSelected() == true) {
            common.log("all filter already applied");
            common.pause(20);
        } else {
            common.log("apply all filter");
            common.pause(20);
            common.waitUntilElementToBeClickable(allFilter);
            try {
                common.waitForElementToBeClickable(allFilter, 20).click();
            }
            catch(Exception e)
            {
                common.log("Retrying in catch, exception in All FilterButtonClick");
                common.jsClick(allFilter);
            }common.pause(20);
        }
        int numberOfAttachmentFields = allTheAttachmentFields.size();
        common.log("number Of Attachment Fields:" + numberOfAttachmentFields);
        common.waitForElementToBeClickable(closeAttachmentsConfigPage, 20).click();
        common.pause(20);
        common.waitForElementToBeVisible(tabList, 20);
        common.waitForElementToBeVisible(allAttachmentsTabs, 20);
        common.log("number Of Attachment tabs:" + allAttachmentsTabs.size());
        softAssert.assertEquals(numberOfAttachmentFields, allAttachmentsTabs.size(),
                "attachment fields count not matched");
        common.waitForElementToBeClickable(attachments, 20).click();
        common.pause(20);
        common.waitUntilElementToBeVisible(allFilter);
        common.waitUntilElementToBeClickable(allFilter);
        common.pause(20);
        common.jsClick(allFilter);
        common.pause(20);
        common.waitForElementToBeClickable(closeAttachmentsConfigPage, 20).click();
        common.log("verify message when no attachment fields are configured ");
        common.waitUntilElementToBeVisible(msgWhenNoAttachmentsAreConfigured);
        String msgToBeVerified = common.waitForElementToBeVisible(msgWhenNoAttachmentsAreConfigured, 20).getText();
        softAssert.assertTrue(msgToBeVerified.contains("Nothing to see here"),
                "nothing to see here message not displayed");
        softAssert.assertTrue(
                msgToBeVerified.contains("You can manage your One view setting to display relevant information here."),
                "message not displayed");
        common.log("configure only required attachment fields");
        common.waitForElementToBeClickable(attachmentHereLink, 20).click();
        softAssert.assertEquals(common.waitForElementToBeVisible(allFilter, 20).isSelected(), false,
                "all filter is selected");
        common.waitForElementToBeClickable(cogSearchCloumns, 20).sendKeys("Image attachment");
        common.waitForElementToBeClickable(imageAttachmentInSearchColumns, 20).click();
        common.fieldClear(cogSearchCloumns, "clear image attachment");

        common.waitForElementToBeClickable(cogSearchCloumns, 20).sendKeys("Pdf attachment");
        common.waitForElementToBeClickable(pdfAttachmentInSearchColumns, 20).click();
        common.fieldClear(cogSearchCloumns, "clear pdf attachment");

        common.waitForElementToBeClickable(cogSearchCloumns, 20).sendKeys("doc Attachment");
        common.waitForElementToBeClickable(docAttachmentInSearchColumns, 20).click();
        common.fieldClear(cogSearchCloumns, "clear doc attachment");

        common.waitForElementToBeClickable(txtAttachmentInSearchColumns, 20).click();
        common.waitForElementToBeClickable(csvAttachmentInSearchColumns, 20).click();

        common.waitForElementToBeClickable(emptyAttachmentInSearchColumns, 20).click();
        common.waitForElementToBeClickable(zipAttachmentInSearchColumns, 20).click();
        common.waitForElementToBeClickable(pptAttachmentInSearchColumns, 20).click();
        common.waitForElementToBeClickable(closeAttachmentsConfigPage, 20).click();



    }

    public ArrayList<String> verifyWhetherAttachmentsFilesAreDownloadableOrNot() {
        ArrayList<String> fileNames = new ArrayList<String>();
        for (WebElement a : allAttachmentsTabs) {
            common.pause(20);
            a.click();
            common.pause(20);

            for (WebElement eachRowFile : eachTabRows) {
                common.pause(40);
                eachRowFile.click();
                common.pause(40);
                String fileName = eachRowFile.getText();
                fileNames.add(fileName);
                common.log("The file name on ui to be downloaded is named as "+fileName);

            }

            if (attachmentWidgetPagination.size() == 1) {
                common.waitForElementToBeClickable(attachmentWidgetPagination.get(0), 20).click();
            }
        }

        return fileNames;
    }

    public void goToNextUserInboxAndSearchTheRecord(String recordNumber) {
        common.log("approve the record form inbox");
        try {
            common.waitUntilElementToBeClickable(inboxMenu);
            common.waitForElementToBeClickable(inboxMenu, 20).click();
        } catch (Exception e) {
            common.waitForElementToBeClickable(inboxMenu, 20);
            common.findElement(inboxMenu).click();
        }
        common.waitUntilElementToBeClickable(inboxRecordSearch);
        common.waitForElementToBeClickable(inboxRecordSearch, 20).sendKeys(recordNumber);
        common.pause(20);
        common.waitForElementToBeVisible("//p[normalize-space()='" + recordNumber + "']",30);
        common.waitUntilElementToBeClickable(driver.findElement(
                        By.xpath("(//p[normalize-space()='" + recordNumber + "']/../../../..//mat-icon[@role='img'])[1]")))
                .click();

    }

    public void verifyThatChangeRequestDoesNotCoverCancelledRecord(String recordNumber) throws Exception {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home Tab").click();
        common.waitForElementToBeClickable(oneView, 20);
        common.findElementBy(oneView, "List view").click();
        common.waitForElementToBeClickable(materialMaster, 20);
        common.findElementBy(materialMaster, "Click on Material master").click();
        globalSearchOneView(recordNumber);

        common.log("verify the open CR count and it should be 1");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(openCRWhenCountisGreaterthanZero).getText(), "1",
                "open CR count is not 1");
        common.log("click on open CR");
        common.waitUntilElementToBeClickable(openCRWhenCountisGreaterthanZero).click();
        common.log("verify that process status open filter is displayed");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(processStatusOpen).isDisplayed(), true,
                "verify that process status open filter is not displayed");
        common.log("verify that latest process log context is auto expaned");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(actionPerformed).isDisplayed(), true,
                "verify that latest process log context is not auto expaned");
        common.log("close process log page");
        common.waitForElementToBeClickable(closeIconForProcessLog, 20).click();
    }

    public void approveTheRecordFromNextStep() {
        common.waitForElementToBeClickable(approveBtnReviewer, 20).click();
        try {
            common.pause(40);
            common.waitUntilElementToBeClickable(approveButtonApprover);
            common.waitForElementToBeClickable(approveButtonApprover, 30).click();
        } catch (StaleElementReferenceException e) {
            common.pause(40);
            common.log("Exception thrown");
            common.findElement(approveButtonApprover).click();
        }
        common.waitForElementToBeVisible(sucessfullyApprovedTransientMessage, 50);
        common.waitForElementToBeInvisible(sucessfullyApprovedTransientMessage, 50);

    }

    public void cancelTheRecordFromNextStep() {
        common.waitForElementToBeClickable(cancelBtn, 20).click();
        common.log("Enter the Reason to cancel record");
        common.waitUntilElementToBeClickable(reasonTextBox);
        common.findElement(reasonTextBox).sendKeys("cancelled from reviewer step");
        common.log("click on confirm button");
        common.waitUntilElementToBeClickable(confirmCancelPopup);
        common.waitForElementToBeClickable(confirmCancelPopup, 20).click();

    }

    public void verifyThatCompletedCRcountUpdatedAfterApprovingRecord(String recordNumber) {
        common.log("verify completed CR count is updated");
        try {
            common.log("verify completed CR count is updated");
            common.waitUntilElementToBeClickable(selectMaterialMaster);
            common.moveToElementAndClick(selectMaterialMaster);
        } catch (StaleElementReferenceException e) {
            common.log("Exception thrown");
            common.waitForElementToBeClickable(selectMaterialMaster, 20);
            common.findElement(selectMaterialMaster).click();
        }

        common.waitForElementToBeClickable(oneView, 10).click();
        globalSearchOneView(recordNumber);

        common.log("verify that completed record count should be 1 ");
        common.waitForElementToBeVisible(completedCRwhenCountisNotZero, 20);
        softAssert.assertEquals(common.waitUntilElementToBeVisible(completedCRwhenCountisNotZero).getText(), "1",
                "completed CR count is not equal to 1");

    }

    public void verifyOpenCRcountAfterRecordCancel(String recordNumber) {
        common.waitUntilElementToBeVisible(selectMaterialMaster);
        common.log("verify completed CR count is updated");
        try {
            common.waitUntilElementToBeClickable(selectMaterialMaster);
            common.waitForElementToBeClickable(selectMaterialMaster, 30).click();
        } catch (StaleElementReferenceException e) {
            common.log("Exception thrown while clicking on material master dataset in one view");
            common.findElement(selectMaterialMaster).click();
        }

        common.waitForElementToBeClickable(oneView, 10).click();
        globalSearchOneView(recordNumber);

        common.log("verify the open CR count should be 0 ");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(openCRCountZero).getText(), "0",
                "open CR count is not 0 ");

    }



    public void clickOnOneViewOfMaterialMasterDataset() {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home Tab").click();
        common.waitForElementToBeClickable(materialMaster, 20);
        common.findElementBy(materialMaster, "Click on Material master").click();
        if(listView.isEnabled()) {
            common.log("click on one view");
            common.waitForElementToBeClickable(oneView, 20).click();
        }
    }



    public void verifyColumnSearchFiltersForListTypeFieldsInOrgLevelWidget(String operator, String searchText, String expectedText) {
        common.log("verify " + operator + " operator for List type field");
        common.waitUntilElementToBeVisible(orgLevels);
        common.moveToElement(orgLevels);
        common.waitForElementToBeVisible(mrpTypeColumn, 20);
        common.pause(20);
        String getTotalRowsCount = common.waitUntilElementToBeVisible(orgLevelPaginationCount).getText();
        common.log("verify the total number of rows");
        String numberBeforeOrAfterApplyingFilter = getTotalRowsCount.split("of")[1];
        common.log("total number of rows: " + numberBeforeOrAfterApplyingFilter);
        common.pause(40);

        try {
            common.waitForElementToBeClickable(mrpTypeColumnFilterIcon, 20).click();
        } catch (NoSuchElementException e) {
            common.log("Exception caught in " + operator + " operator, retrying in catch block: " + e);
            common.jsClick(mrpTypeColumnFilterIcon);
        }
        if("equals".equalsIgnoreCase(operator)) {
            common.waitForElementToBeClickable(equalsfilter, 20).click();
            common.waitForElementToBeClickable(equalsOperator, 20).click();
            common.waitForElementToBeClickable(typeToSearchCategory, 20).sendKeys(searchText);
            common.waitForElementToBeVisible(mrpM0Filter, 20);
            common.waitForElementToBeClickable(mrpM0Filter, 20).click();
            common.waitForElementToBeClickable(applybutton, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "7", "equal operator failed");
            common.log("verify search results for " + operator + " operator");
            common.waitForElementToBeVisible(mrpTypeColumnFilterResults, 20);
            for (WebElement element : mrpTypeColumnFilterResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
            }
        }
        else if("Does not equal".equalsIgnoreCase(operator)) {
            common.waitForElementToBeClickable(equalsfilter, 20).click();
            common.waitForElementToBeClickable(doesNotEqualOperator, 20).click();
            common.waitForElementToBeClickable(typeToSearchCategory, 20).sendKeys(searchText);
            common.waitForElementToBeVisible(mrpM0Filter, 20);
            common.waitForElementToBeClickable(mrpM0Filter, 20).click();
            common.waitForElementToBeClickable(applybutton, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "11", "Does not equal operator failed");
            common.log("verify search results for " + operator + " operator");
            common.waitForElementToBeVisible(mrpTypeColumnFilterResults, 20);
            for (WebElement element : mrpTypeColumnFilterResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertFalse(text.contains(expectedText), "operator failed");
            }
        }
        else if("Is empty".equalsIgnoreCase(operator)) {
            common.waitForElementToBeClickable(equalsfilter, 20).click();
            common.waitForElementToBeClickable(isEmptyOperator, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "1", "Is empty operator failed");
            common.log("verify search results for " + operator + " operator");
            for (WebElement element : mrpTypeColumnFilterResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertTrue(text.contains(""), "operator failed");
            }

        }
        common.log("wait for mrp type column to be visible");
        common.waitForElementToBeVisible(mrpTypeColumn, 20);
        common.log("Mrp type is visible");
        common.waitForElementToBeClickable(mrpTypeColumnFilterIcon, 20).click();
        common.log("Click on mrp type filter");
        common.pause(20);
        common.waitForElementToBeClickable(filterClear, 20).click();
        common.log("clear filter");
        common.pause(20);
        softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "17", "all rows are not displayed");
        common.log("verify rows count after clearing filter");
        common.pause(30);
        softAssert.assertTrue(getTotalRowsCount.contains(numberBeforeOrAfterApplyingFilter), "total rows count is wrong");
        common.log("verified List type filters");

    }

    private WebElement getOperatorElement(String operator) {
        switch (operator.toLowerCase()) {
            case "equals":
                return equalsOperator;
            case "does not equal":
                return doesNotEqualOperator;
            case "isEmpty":
                return isEmptyOperator;
            case "Contains":
                return containsOperator;
            case "Begins with":
                return beginsWithOperator;
            case "Ends with":
                return endsWithOperator;
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }


    public void verifyColumnSearchFiltersForTextTypeFieldsInOrgLevelWidget(String operator, String searchText, String expectedText) {
        common.log("verify " + operator + " operator for List type field");
        common.waitUntilElementToBeVisible(orgLevels);
        common.moveToElement(orgLevels);
        common.waitForElementToBeVisible(planningTimeFenceColumn, 20);
        common.pause(20);
        String getTotalRowsCount = common.waitUntilElementToBeVisible(orgLevelPaginationCount).getText();
        common.log("verify the total number of rows");
        String numberBeforeOrAfterApplyingFilter = getTotalRowsCount.split("of")[1];
        common.log("total number of rows: " + numberBeforeOrAfterApplyingFilter);
        common.pause(40);
        try {
            common.waitForElementToBeClickable(planningTimeFenceFilterIcon, 20).click();
        } catch (NoSuchElementException e) {
            common.log("Exception caught in " + operator + " operator, retrying in catch block: " + e);
            common.jsClick(planningTimeFenceFilterIcon);
        }
        if("Contains".equalsIgnoreCase(operator))
        {
            common.waitForElementToBeClickable(containsFilter, 20).click();
            common.waitForElementToBeClickable(containsOperator, 20).click();
            common.waitForElementToBeClickable(addValueForContainsFilter, 20).sendKeys(searchText);
            common.waitForElementToBeClickable(addValueForContainsFilter, 20).sendKeys(Keys.ENTER);
            common.waitForElementToBeClickable(applybutton, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "1", "Contains operator failed");

            common.log("verify search results for " + operator + " operator");
            common.waitForElementToBeVisible(planningTimeFenceResults, 20);
            for (WebElement element : planningTimeFenceResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
            }


        }
        else if("equals".equalsIgnoreCase(operator)) {
            common.waitForElementToBeClickable(containsFilter, 20).click();
            common.waitForElementToBeClickable(equalsOperator, 20).click();
            common.waitForElementToBeClickable(addValueEqualsFilter, 20).sendKeys(searchText);
            common.waitForElementToBeClickable(addValueEqualsFilter, 20).sendKeys(Keys.ENTER);
            common.waitForElementToBeClickable(applybutton, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "1", "Equals operator failed");

            common.log("verify search results for " + operator + " operator");
            common.waitForElementToBeVisible(planningTimeFenceResults, 20);
            for (WebElement element : planningTimeFenceResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
            }
        }
        else if("Does not equal".equalsIgnoreCase(operator)) {
            common.waitForElementToBeClickable(containsFilter, 20).click();
            common.waitForElementToBeClickable(doesNotEqualOperator, 20).click();
            common.waitForElementToBeClickable(addValueDoesNotEqualsFilter, 20).sendKeys(searchText);
            common.waitForElementToBeClickable(addValueDoesNotEqualsFilter, 20).sendKeys(Keys.ENTER);
            common.waitForElementToBeClickable(applybutton, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "16", "Does not equal operator failed");
            common.log("verify search results for " + operator + " operator");
            common.waitForElementToBeVisible(planningTimeFenceResults, 20);
            for (WebElement element : planningTimeFenceResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertFalse(text.contains(expectedText), operator + " operator failed");
            }
        }
        else if("Begins with".equalsIgnoreCase(operator)) {
            common.waitForElementToBeClickable(containsFilter, 20).click();
            common.waitForElementToBeClickable(beginsWithOperator, 20).click();
            common.waitForElementToBeClickable(addValueBeginsWithFilter, 20).sendKeys(searchText);
            common.waitForElementToBeClickable(addValueBeginsWithFilter, 20).sendKeys(Keys.ENTER);
            common.waitForElementToBeClickable(applybutton, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "1", "Begins with operator failed");
            common.log("verify search results for " + operator + " operator");
            common.waitForElementToBeVisible(planningTimeFenceResults, 20);
            for (WebElement element : planningTimeFenceResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
            }
        }
        else if("Ends with".equalsIgnoreCase(operator)) {
            common.waitForElementToBeClickable(containsFilter, 20).click();
            common.waitForElementToBeClickable(endsWithOperator, 20).click();
            common.waitForElementToBeClickable(addValueEndsWithFilter, 20).sendKeys(searchText);
            common.waitForElementToBeClickable(addValueEndsWithFilter, 20).sendKeys(Keys.ENTER);
            common.waitForElementToBeClickable(applybutton, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "1", "Ends with operator failed");
            common.log("verify search results for " + operator + " operator");
            common.waitForElementToBeVisible(planningTimeFenceResults, 20);
            for (WebElement element : planningTimeFenceResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
            }
        }
        else {
            common.waitForElementToBeClickable(containsFilter, 20).click();
            common.waitForElementToBeClickable(isEmptyOperator, 20).click();
            common.pause(20);
            softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "7", "Is empty operator failed");
            common.log("verify search results for " + operator + " operator");
            for (WebElement element : planningTimeFenceResults) {
                String text = element.getText();
                common.log("Element text: " + text);
                softAssert.assertTrue(text.contains(""), "operator failed");
            }

        }
        common.waitForElementToBeVisible(planningTimeFenceColumn, 20);
        common.waitForElementToBeClickable(planningTimeFenceFilterIcon, 20).click();
        common.waitForElementToBeClickable(filterClear, 20).click();
        common.pause(20);
        softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "17", "all rows are not displayed");
        common.log("verify rows count after clearing filter");
        common.pause(30);
        softAssert.assertTrue(getTotalRowsCount.contains(numberBeforeOrAfterApplyingFilter), "total rows count is wrong");
        common.log("verified list type filters");

    }


    public void postApiForMultiHierarchyRecord(String token, String automationNumber, boolean isError, String payloadName, String apiUrl, String automationNumFldId) {
        common.log("<b>Post API started</b>");
        common.startTime();

        common.log("Enter API URL: " + apiUrl);

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(apiUrl);
            httpPost.setHeader(HttpHeaders.AUTHORIZATION, "Bearer " + token);

            String successPayload = new String(Files.readAllBytes(Paths.get(payloadName).toAbsolutePath()));
            JSONObject jsonObject = new JSONObject(successPayload);
            JSONObject hdvs = jsonObject.getJSONObject("mdoRecordES").getJSONObject("hdvs");
            JSONObject firstVcObject = hdvs.getJSONObject(automationNumFldId).getJSONArray("vc").getJSONObject(0);
            firstVcObject.put("c", automationNumber);
           common.log("This is Automation Number:" + automationNumber);

            if (isError) {
                JSONObject materialType = hdvs.getJSONObject("FLD_399866174").getJSONArray("vc").getJSONObject(0);
                JSONObject volumeUnit = hdvs.getJSONObject("FLD_875839712").getJSONArray("vc").getJSONObject(0);
                materialType.put("c", "CBAU");
                materialType.put("t", "Compatible Unit");
                volumeUnit.put("c", "ML");
                volumeUnit.put("t", "MiliLiter");
            }

            String jsonBody = jsonObject.toString();
            StringEntity entity = new StringEntity(jsonBody, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
            common.log("Uploaded payload for Multiple Hierarchies");

            HttpResponse response = httpClient.execute(httpPost);
            common.log("<b>Status code: " + response.getStatusLine().getStatusCode() + "</b>");
            int strSuccessCode = 200;
            common.assertTwoValuesAreEqualInt(response.getStatusLine().getStatusCode(), strSuccessCode);

            HttpEntity responseEntity = response.getEntity();
            if (responseEntity != null) {
                String stringResponse = EntityUtils.toString(responseEntity);
                JSONObject jsonResponse = new JSONObject(stringResponse);
                common.log("Response status: " + jsonResponse.get("status"));
                common.log("Response: " + stringResponse);
                common.assertTwoValuesAreEqual(jsonResponse.get("status"), "SUCCESS");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        common.log("<b>Post API completed</b>");
        common.endTime("Post API Response ");
    }



    public void verifyColumnSearchFiltersForDateTypeFieldsInOrgLevelWidget(String operator) {
        common.log("verify " + operator + " operator for List type field");
        common.waitUntilElementToBeVisible(orgLevels);
        common.moveToElement(orgLevels);
        common.waitForElementToBeVisible(plantDateNoUseColumn, 20);
        common.pause(20);
        String getTotalRowsCount = common.waitUntilElementToBeVisible(orgLevelPaginationCount).getText();
        common.log("verify the total number of rows");
        String numberBeforeOrAfterApplyingFilter = getTotalRowsCount.split("of")[1];
        common.log("total number of rows: " + numberBeforeOrAfterApplyingFilter);
        common.pause(40);
        common.log("click on date type filter icon");
        try {
            common.waitForElementToBeVisible(plantDateNoUseFilterIcon, 20);
            common.findElement(plantDateNoUseFilterIcon).click();
        }
        catch(Exception e) {
            common.waitForElementToBeVisible(plantDateNoUseFilterIcon, 20);
            common.waitForElementToBeClickable(plantDateNoUseFilterIcon, 20).click();
        }
        common.log("apply custom date filter");
        common.waitForElementToBeClickable(customRangeFilter, 20).click();
        common.waitForElementToBeClickable(customSelectStartMonth, 20).click();
        common.waitForElementToBeClickable(selectCurrentYear, 20).click();
        common.waitForElementToBeClickable(selectJanuaryMonth, 20).click();
        common.waitForElementToBeClickable(firstJanuary, 20).click();

        common.waitForElementToBeClickable(customSelectEndMonth, 20).click();
        common.pause(30);
        common.waitForElementToBeClickable(selectCurrentYear, 20).click();

        common.waitForElementToBeClickable(selectMarchMonth, 20).click();
        common.waitForElementToBeClickable(firstMarch, 20).click();
        common.waitForElementToBeClickable(applybutton, 20).click();
        common.log("verify search results for " + operator + " operator");
        common.waitForElementToBeVisible(plantdateNoUSeResults, 20);
        for (WebElement element : plantdateNoUSeResults) {
            String text = element.getText();
            common.log("Element text: " + text);
        }
        common.pause(20);
        common.waitForElementToBeVisible(orgLevelPaginationCount, 20).getText();
        String actualRows = getTotalRowsCount.split("of")[1];
        softAssert.assertEquals(actualRows, "13", "custom range operator failed");
        common.waitForElementToBeClickable(plantDateNoUseFilterIcon, 20).click();
        common.waitForElementToBeClickable(filterClear, 20).click();
        common.pause(30);
        softAssert.assertEquals(orgLevelPaginationCount.getText().split("of")[1], "17", "all rows are not displayed");
        common.log("verified date type filters");


    }


    public String record_Creation() throws Exception {
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");

        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.waitUntilElementToBeVisible(flowList);

        common.log("Click on Flow with rejection option");
        common.jsClick(flowWithRejectionTest);
        common.log("Select Material Type");
        common.waitUntilElementToBeVisible(materialType);
        common.endTime("Material type field");

        // Material Type
        common.waitUntilElementToBeVisible(materialType);
        common.jsClick(materialType);
        common.waitUntilElementToBeVisible(dropValue);
        common.type(materialType, "ERSA");
        common.waitForElementToBeClickable(sparePartOption, 30);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        // Volume Unit
        common.waitForElementToBeClickable(volumeUnitField, 40);
        common.jsClick(volumeUnitField);
        common.fieldClear(volumeUnitField, "Clear Volume Unit");
        common.findElement(volumeUnitField).sendKeys("Liter");
        common.waitForElementToBeClickable(volumeUnitLiter, 40);
        common.jsClick(volumeUnitLiter);

        // Automation Number
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(submitButton,20);
        common.log("Click on Submit Button");
        common.jsClick(submitButton);

        common.waitForElementToBeClickable(searchButton,20);
        common.type(searchButton, getValueOfAutomationNumber);
        common.waitForElementToBeClickable(applyButton,20);
        common.jsClick(applyButton);
        common.waitForElementToBeClickable(firstRecordOnListPage,30);
        String getUserRecord = firstRecordOnListPage.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");
        return getUserRecord;

    }

    public void verify_Recent_Activity(SoftAssert softAssert, int activityCount, String activityMessage,
                                       boolean finalStep) {

        common.log("activityCount - "+activityCount);
        if (finalStep) {
            softAssert.assertEquals(recentAcitivity.size(), activityCount);
            softAssert.assertEquals(recentAcitivity.get(1).getText(), activityMessage);
        } else {
            softAssert.assertEquals(recentAcitivity.size(), activityCount);
            softAssert.assertEquals(recentAcitivity.get(0).getText(), activityMessage);
        }

    }

    public void approve_Record_reviewer(String recordNumber, boolean isRejected, boolean afterRejection) {
        common.waitForElementToBeClickable(homeTab,30);
        common.findElementBy(homeTab, "Click on Home tab").click();
        if (afterRejection) {
            common.waitForElementToBeClickable(myReqTab,40);
            common.findElementBy(myReqTab, "Click on My request menu").click();
        }else {
            common.waitForElementToBeClickable(inboxMenu,40);
            common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        }
        common.waitForElementToBeClickable(searchBoxInboxMenu,40);
        common.pause(30);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);
        common.pause(30);
        common.waitForElementToBeClickable(actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.findElementBy(approveBtn, "Approve option available").click();
        common.waitUntilElementToBeVisible(headerData);

        if (isRejected) {
            common.waitForElementToBeClickable(approveDropDownIcon,40).click();;
            common.waitForElementToBeClickable(sendForCorrectionOption, 40);
            common.log("Click on Send For Correction Option");
            common.jsClick(sendForCorrectionOption);
            common.waitForElementToBeClickable(sendToUser, 40);
            common.log("Click on Send For Correction to step");
            common.findElement(sendToUser).click();
            common.waitUntilElementToBeVisible(dropValue);
            common.waitForElementToBeClickable(rejectToReviewer, 40).click();

            common.waitForElementToBeClickable(rejectionCommentBox, 40);
            common.findElementBy(rejectionCommentBox, "Enter rejection comment").sendKeys("Rejected new record");

            common.findElementBy(submitButtonRejectionFlow, "Click on Submit for rejection Flow").click();
        } else {
            common.findElementBy(headerData, "Verify Header data appear");
            common.waitForElementToBeClickable(approveButtonReviewer, 40);
            common.log("Click on Approve Button");
            common.jsClick(approveButtonReviewer);
        }

    }

    public void cancel_Request(String recordNumber) {
        common.waitForElementToBeClickable(homeTab, 30);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitForElementToBeClickable(inboxMenu, 40);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();

        common.waitForElementToBeClickable(searchBoxInboxMenu, 40);
        common.pause(30);
        common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
        common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);
        common.pause(30);
        common.waitForElementToBeClickable(actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.findElementBy(cancelBtn, "Cancel option available").click();
        common.waitForElementToBeClickable(reasonTextBox,30);
        common.log("Enter the Reason to cancel record");
        common.findElement(reasonTextBox).sendKeys("Request Cancelled");

        common.waitForElementToBeClickable(confirmBtn,30);
        common.log("Click on Confirm Button");
        common.jsClick(confirmBtn);
    }

    public void verifyCDEToggle(SoftAssert softAssert) {
        common.waitForElementToBeClickable(cdeToggleRecentActivity, 40).click();
        verify_Recent_Activity(softAssert,2,"Change request initiated by Automate Initiator",false);
        verify_Recent_Activity(softAssert,2,"Record creation request initiated by Automate Initiator",true);
        common.pause(20);
        common.waitForElementToBeClickable(cdeToggleRecentActivity, 40).click();
    }

    public void change_Record(String recordNumber) throws Exception {

        common.waitForElementToBeClickable(searchButton,20);
        common.type(searchButton, recordNumber);
        common.waitForElementToBeClickable(applyButton,20);
        common.jsClick(applyButton);
        common.waitForElementToBeClickable(firstRecordOnListPage,30);
        String getUserRecord = firstRecordOnListPage.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.log("Click on first value action icon");
        common.waitForElementToBeClickable(editOption,40);
        common.jsClick(editOption);
        common.waitForElementToBeClickable(flowWithRejectionTest,40);
        common.jsClick(flowWithRejectionTest);
        common.log("Click on flowWithRejectionTest");

        //Material Group
        common.waitForElementToBeClickable(materialGroup, 40);
        common.jsClick(materialGroup);
        common.fieldClear(materialGroup, "Clear material group");
        common.findElement(materialGroup).sendKeys("mechanics");
        common.waitForElementToBeClickable(materialGrpValueMechanics,40);
        common.jsClick(materialGrpValueMechanics);

        common.waitForElementToBeClickable(saveScoreButton, 100);
        common.log("Click on save button.");
        common.jsClick(saveScoreButton);
    }

    public String verify_Delta_sync(String sapNumber) {

        common.waitForElementToBeClickable(searchButton,20);
        common.type(searchButton, sapNumber);
        common.waitForElementToBeClickable(applyButton,20);
        common.jsClick(applyButton);
        common.waitForElementToBeClickable(firstRecordOnListPage,30);
        String getUserRecord = firstRecordOnListPage.getText();
        common.log("<b>User record id is: " + getUserRecord + "</b>");

        return getUserRecord;
    }

    public void verify_recent_Acitivity_Log(SoftAssert softAssert) {
        if(recentAcitivity.size()>1) {
            common.log("Verify recent activity top message - " + "Record was updated via delta sync");
            softAssert.assertEquals(recentAcitivity.get(0).getText(), "Record was updated via delta sync");
        }else if(recentAcitivity.size()==1) {
            common.log("Verify recent activity top message - " + "Record was created via delta sync");
            softAssert.assertEquals(recentAcitivity.get(0).getText(), "Record was created via delta sync");
        }
    }

    public void initialCutoverUpload(SoftAssert softAssert) {

        common.waitForElementToBeClickable(uploadFromFile,40);
        WebElement uploadFromFileButton = common.findElementBy(uploadFromFile,
                "Finding upload from file button and click");
        softAssert.assertNotNull(uploadFromFileButton, "asserting and checking upload from file button visible");
        uploadFromFileButton.click();

        common.waitForElementToBeClickable(upload,40);

        Path currentpath = Paths.get("");
        String absolutePath = currentpath.toAbsolutePath().toString() + "\\testCasesResorces\\InitialCutover.csv";
        selectFileAndVerifyOtherFileFormateShouldNoteGetUploadedAndUploadValidFile(softAssert, absolutePath);

        common.waitForElementToBeClickable(defineMappingManually,40);
        WebElement defineMappingManuallyButton = common.findElementBy(defineMappingManually,
                "Find and click on define manually mapping button");
        softAssert.assertNotNull(defineMappingManuallyButton,
                "Checking define manual mapping button is coming properly");
        defineMappingManuallyButton.click();

    }

    public void selectFileAndVerifyOtherFileFormateShouldNoteGetUploadedAndUploadValidFile(SoftAssert softAssert, String filePath) {
        log("File Path is comming properly --> "+ filePath);

        WebElement fileInput = driver.findElement(By.xpath("//input[@type='file' and @hidden]"));
        ((org.openqa.selenium.JavascriptExecutor)driver).executeScript("arguments[0].style.display='block';", fileInput);
        String tempFile = fileInput.getAttribute("value");
        if(tempFile != null && !tempFile.isBlank()) {
            fileInput.clear();
        }

        fileInput = driver.findElement(By.xpath("//input[@type='file' and @hidden]"));
        ((org.openqa.selenium.JavascriptExecutor)driver).executeScript("arguments[0].style.display='block';", fileInput);
        fileInput.sendKeys(filePath);


        if(filePath.contains("html")) {
            common.waitUntilElementToBeVisible(successMessageToast);
            WebElement alertMessage = common.findElementBy(successMessageToast, "Finding the alert message while uploading wrong file type");
            String message = alertMessage.getText();

            softAssert.assertEquals(message, "index.html is not supported", "asserting and checking the validation message while uploading wrong file formate");
        }
    }

    public void fill_Map_Fields() {

        common.waitForElementToBeClickable(fieldsForMappingSapType, 30);
        common.findElement(fieldsForMappingSapType).sendKeys("Sap Number");
        common.waitForElementToBeClickable(sapNumberMap, 40);
        common.findElementBy(sapNumberMap, "select sap number").click();

        common.pause(10);
        common.waitForElementToBeClickable(fieldsForMappingMatType, 30).click();
        common.findElement(fieldsForMappingMatType).sendKeys("Material Type");
        common.waitForElementToBeClickable(fieldMaterialType, 40);
        common.findElementBy(fieldMaterialType, "select Material Type").click();

        common.waitForElementToBeClickable(saveMapping, 40).click();

        common.waitForElementToBeClickable(initializeUploadEnabled, 40);

        common.jsClick(initializeUploadEnabled);

    }

    public void verifyInitialUploadLog(SoftAssert softAssert) {

        common.pause(25);
        common.refreshPage();
        common.pause(15);

        common.waitUntilElementToBeVisible(allInitialUploadLog);

        WebElement latestLog = allLogsInitialCutover.get(0);
        String latestLogUploadTime = latestLog.getText();
        log("latest LogUpload Time --> " + latestLogUploadTime);

        latestLog.click();

        for (int counter = 0; counter < 8; counter++) {
            try {
                if (runningStatus.size() > 0) {
                    common.pause(60);
                    common.refreshPage();
                    latestLog = allLogsInitialCutover.get(0);
                    common.waitForElementToBeClickable(latestLog, 40);
                    latestLog.click();

                }
                break;
            } catch (Exception e) {
                common.log("Home & Data swicthing bug appeared, retrying again."+e);
            }

        }

        common.waitForElementToBeClickable(closeImportLogsSideSheet,30);
        common.findElementBy(closeImportLogsSideSheet,"closing cutover logs side sheet").click();

        common.waitForElementToBeClickable(crossIconS,30);
        common.findElementBy(crossIconS, "closing profile settings page").click();;

    }

    public void verify_recent_Acitivity_Log_Initial(SoftAssert softAssert) {

        common.log("Verify recent activity top message - " + "Record Imported via File Cutover");
        softAssert.assertEquals(recentAcitivity.get(0).getText(), "Record Imported via File Cutover");

    }

    public void verifyDefaultMessageORGWidget(SoftAssert softAssert, boolean hierarchyPresent) {

        if (hierarchyPresent) {
            common.waitForElementToBeVisible(OrgLevelWidgetLabel, 10).click();
            common.jsClick(OrgLevelWidgetLabel);
            common.log("Search For Org level Widget.");
            WebElement defaultMsg = common.waitUntilElementToBeVisible(defaultOrgLevelMsg);
            String defaultORGLevelWidgetMsg = defaultMsg.getText();
            common.log(defaultORGLevelWidgetMsg);
            common.log("verify the default OrgLevelMsg.");

            softAssert.assertTrue(defaultORGLevelWidgetMsg.contains("Nothing to see here"),"The Default message is not correct");

        } else {
            common.waitForElementToBeVisible(OrgLevelWidgetLabel, 10).click();
            common.jsClick(OrgLevelWidgetLabel);
            common.log("Search For Org level Widget.");
            WebElement defaultMsg = common.waitUntilElementToBeVisible(defaultOrgLevelMsg);
            String defaultORGLevelWidgetMsg = defaultMsg.getText();
            common.log(defaultORGLevelWidgetMsg);
            common.log("verify the default OrgLevelMsg.");

            softAssert.assertTrue(defaultORGLevelWidgetMsg.contains("Nothing to see here"));
            softAssert.assertTrue(defaultORGLevelWidgetMsg
                    .contains("You have not defined any org levels in your dataset. Please define org levels in your dataset."));

        }
    }
    public void addFieldsInConfigOrgLevel(SoftAssert softAssert) {
        common.waitForElementToBeClickable(hereButtonOrgLevelWidget, 10).click();
        common.log("Click on the 'Here' button in Org Level Widget to configure the Widget.");

        // Add Filed From Plant:
        common.waitForElementToBeClickable(expandPlantDataHierarchyORGWidget, 30).click();
        common.log("Click on the Plant Data Hierarchy to Expand.");
        common.waitForElementToBeClickable(createdOnPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Modified By.");

        common.waitForElementToBeVisible(ActionControlPlantHierarchyOrgWidget, 20);
        common.waitForElementToBeClickable(ActionControlPlantHierarchyOrgWidget, 10).click();
        common.log("Add Action control Field.");
        common.waitForElementToBeVisible(SplittingIndicatorPlantHierarchyOrgWidget, 20);
        common.waitForElementToBeClickable(SplittingIndicatorPlantHierarchyOrgWidget, 10).click();
        common.log("Add Splitting indicator Field.");


        //Add Field from Valuation:
        common.waitForElementToBeVisible(expandValuationDataHierarchyORGWidget, 10);
        common.jsClick(expandValuationDataHierarchyORGWidget);
        common.log("Click on the Valuation Data Hierarchy to Expand.");
        common.waitForElementToBeClickable(createdOnValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Modified By.");
        common.waitForElementToBeClickable(valuationCatValuationHierarchyOrgWidget, 10).click();
        common.log("Add Valuation Cat Field.");
        common.waitForElementToBeClickable(closeOrgLeveConfigSheet, 10).click();
        common.log("Close the Org level Config.");


        //Assertions on Plant:
        common.waitForElementToBeClickable(plantDataTabOrgWidget, 10).click();
        common.log("Click on The Plant Data Tab.");
        common.waitForElementToBeClickable(firstRowPlantData,20);
        softAssert.assertEquals(common.waitUntilElementToBeVisible(firstRowPlantData).getText(), "Plant",
                "The First Column is not Plant");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(secondRowPlantData).getText(), "Created on",
                "The second Column is not Created On");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(thirdRowPlantData).getText(), "Modified on",
                "The third Column is not Created Modified On");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(fourthRowPlantData).getText(), "Created by",
                "The Fourth Column is not Created By");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(fifthtRowPlantData).getText(), "Modified by",
                "The Fifth Column is not Modified By");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(sixthRowPlantData).getText(), "Action control",
                "The Sixth Column is not Action control");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(seventhRowPlantData).getText(), "Splitting indicator",
                "The Seventh Column is not Splitting indicator");

        //Assertion on Valuation Tab:
        common.waitForElementToBeClickable(ValuationDataTabOrgWidget, 10).click();
        common.log("Click on The Valuation Data Tab.");
        common.waitForElementToBeClickable(firstRowValuationtData,20);
        softAssert.assertEquals(common.waitUntilElementToBeVisible(firstRowValuationtData).getText(), "Plant",
                "The First Column is not Plant");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(secondRowValuationData).getText(), "Valuation Type",
                "The second Column is not Valuation Type");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(thirdRowValuationData).getText(), "Created on",
                "The third Column is not Created Created on");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(fourthRowValuationData).getText(), "Modified on",
                "The Fourth Column is not Created By");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(fifthtRowValuationData).getText(), "Created by",
                "The Fifth Column is not Created by");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(sixthRowValuationData).getText(), "Modified by",
                "The Sixth Column is not Modified by");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(seventhRowValuationData).getText(), "Valuation Cat.",
                "The Seventh Column is not Valuation Cat.");

    }

    public void removeFieldsInConfigOrgLevel () {


        //Remove the Org level Config:
        common.waitForElementToBeClickable(threeDotsEllipsisForOneView, 20).click();
        common.log("Click on Ellipsis to Configure View.");
        common.waitForElementToBeClickable(configureView, 20).click();
        common.log("Click on The Configure View Button.");
        common.waitForElementToBeClickable(orgLevelConfigButton, 20).click();
        common.log("Click on The Org Level Widget Config.");
        common.waitForElementToBeClickable(expandPlantDataHierarchyORGWidget, 10).click();
        common.log("Click on the Plant Data Hierarchy to Expand.");
        /*common.waitForElementToBeClickable(OrgLevelVisibleOnly, 10).click();
        common.log("Click on the Visible Only.");*/
        /*common.waitForElementToBeClickable(expandPlantDataHierarchyORGWidget, 10).click();
        common.log("Click on the Plant Data Hierarchy to Expand.... Again.");*/

        //Unselect All The Field for Plant:
        common.waitForElementToBeClickable(createdOnValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Modified By.");
        common.waitForElementToBeVisible(ActionControlPlantHierarchyOrgWidget, 20);
        common.waitForElementToBeClickable(ActionControlPlantHierarchyOrgWidget, 10).click();
        common.log("Add Action control Field.");
        common.waitForElementToBeVisible(SplittingIndicatorPlantHierarchyOrgWidget, 20);
        common.waitForElementToBeClickable(SplittingIndicatorPlantHierarchyOrgWidget, 10).click();
        common.log("Add Splitting indicator Field.");

        //Unselect All The Field for valuation:
        common.waitForElementToBeVisible(expandValuationDataHierarchyORGWidget, 10);
        common.jsClick(expandValuationDataHierarchyORGWidget);
        common.log("Click on the Valuation Data Hierarchy to Expand.");
        common.waitForElementToBeClickable(createdOnPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByPlantHierarchyOrgWidget, 10).click();
        common.log("Click on Modified By.");
        common.waitForElementToBeClickable(valuationCatValuationHierarchyOrgWidget, 10).click();
        common.log("Click on Valuation Cat.");
        common.waitForElementToBeClickable(closeOrgLeveConfigSheet, 10).click();
        common.log("Close the Org level Config.");
        common.waitForElementToBeClickable(closeConfigureView, 10).click();
        common.log("Close the Configure View Side sheet.");
    }

	public void verify_Similar_record_DefaultMsg_Admin(SoftAssert softAssert, String message) {
		
		common.pause(10);		
		common.log("verify the default state of Similar widget for admin user");
        WebElement defaultMsg = common.waitUntilElementToBeVisible(similarRecordWidgetOneView);
		String defaultSimilarWidgetMsgForAdmin = defaultMsg.getText();
		common.log(defaultSimilarWidgetMsgForAdmin);
		softAssert.assertTrue(defaultSimilarWidgetMsgForAdmin.contains("Nothing to see here"));
		softAssert.assertTrue(defaultSimilarWidgetMsgForAdmin
				.contains(message));

	}
	
	public void configureView(String widgetName) {
		
		common.log("verify three dots");
        common.waitUntilElementToBeVisible(oneViewThreeDot).isDisplayed();
        common.waitForElementToBeClickable(oneViewThreeDot, 5).click();
		common.waitForElementToBeClickable(configureView, 10);
        common.findElementBy(configureView, "Click on configure view").click();
        common.waitForElementToBeClickable("//div[@id='config-button']//lib-text-line[normalize-space()='"+widgetName+"']", 30).click();
        
	}
	
	public void createNewBusinessRule() {

		common.waitForElementToBeClickable(createNewBusinessRule, 20).click();
		common.log("Select Rule Type");
		common.waitForElementToBeClickable(ruleType, 20).sendKeys("Duplicate Rule");
		common.waitForElementToBeClickable(duplicateRuleSelect, 20).click();
		common.log("Select Category");
		common.waitForElementToBeClickable(typeToSearchCategory, 20).click();
		common.waitForElementToBeClickable(categoryCompletness, 20).click();
		common.log("Select Rule Name");
		common.waitForElementToBeClickable(typeRuleNameToAdd, 20).sendKeys("Duplicate Rule");
		common.log("Select Fields");
		common.waitForElementToBeClickable(fieldSearchRule, 20).sendKeys("Text Field");
		common.waitForElementToBeClickable(textFieldSelect, 20).click();

		int sliderWidth = SliderDuplicateRule.getSize().getWidth();

		common.log("slider width - " + sliderWidth);
		int value = 50;
		int xOffset = (int) (sliderWidth * (value / 100.0));
		common.log("slider xOffset - " + xOffset);
		Actions action = new Actions(driver);

		try {
			// Move the slider
			action.dragAndDropBy(SliderDuplicateRule, 0, xOffset).perform();
			action.release().perform();
		} catch (Exception e) {
			action.release().perform();
		}

		common.waitForElementToBeClickable(errorMessageField, 30).sendKeys("Error");
		common.waitForElementToBeClickable(saveButtonFilterPopup, 30).click();

	}
	
	public void selectBusinesRule() {
		
		common.log("select business rule and close config tab");
		common.waitForElementToBeClickable(selectBusinessRule, 20).sendKeys("Duplicate Rule");
		common.waitForElementToBeClickable(duplicateRule, 30).click();
		common.waitForElementToBeClickable(closeConfigWidget, 10).click();
	}
	
	public void copyOneViewRecord(String formName) {

        common.waitForElementToBeClickable(copyOneView, 10);
        common.findElementBy(copyOneView, "Click on copy icon").click();
        common.log("click on form");
        common.waitForElementToBeClickable("//button[normalize-space()='" + formName + "']", 5).click();
        common.log("Enter the value for text field");

        common.waitForElementToBeClickable(copyButton, 10);
        common.findElementBy(copyButton, "Click on copy icon").click();
        common.log("Click on copy icon");

        common.waitForElementToBeClickable(submitButtonRejectionFlow, 10);
        common.findElementBy(submitButtonRejectionFlow, "Click on submit").click();

    }
	
	public void checkDuplicateCount(boolean count, SoftAssert softAssert) {
		if(count) {
			common.waitForElementToBeVisible(recordCount, 20);
			common.log("duplicate records - "+recordCount.getText());
			softAssert.assertEquals(recordCount.getText(), "1");
			softAssert.assertEquals(true, refreshButtonDisabled.isDisplayed());
			common.waitForElementToBeClickable(viewDuplicates, 20).click();
			common.log("Verify Rows "+duplicateRecordRows.size());
			softAssert.assertEquals(duplicateRecordRows.size(), 1);
			common.pause(10);
			common.log("Verify data "+duplicateRecordsValue.size());
			softAssert.assertEquals(duplicateRecordsValue.get(0).getText(), "100%");
			softAssert.assertEquals(duplicateRecordsValue.get(1).getText(), "FUSE1");
			softAssert.assertEquals(duplicateRecordsValue.get(2).getText(), "Test123");
			common.waitForElementToBeClickable(closeConfigWidget, 10).click();
		}else {
			common.waitForElementToBeVisible(noRecordsFound, 20);
			String recordsNtFound = noRecordsFound.getText();
			common.log(recordsNtFound);
			softAssert.assertTrue(recordsNtFound.contains("No similar records found."));
			
		}
	}
	
	public void clickOnRefresh() {
		//there is bug that is why adding refresh screen
		common.refreshPage();
		common.log("click on refresh");
		common.waitForElementToBeClickable(refreshButton, 20).click();
	}
	
	public void verifyRuleSelectionIsDisabled() {
       // common.waitForElementToBeInvisible(selectBusinessRule, 20);
        softAssert.assertEquals(false, selectBusinessRule.isEnabled());
        common.waitForElementToBeClickable(closeConfigWidget, 10).click();
	}

	 public void verifyColumnSearchFiltersForListTypeFieldsInRelatedDataWidget(String operator, String searchText, String expectedText) {
	        common.log("verify " + operator + " operator for List type field");
	        common.waitUntilElementToBeVisible(relatedData);
	        common.moveToElement(relatedData);
	        common.waitForElementToBeVisible(manufacturerCountry, 20);
	        common.pause(20);
	        String getTotalRowsCount = common.waitUntilElementToBeVisible(relatedDataWidgetPaginationCount).getText();
	        common.log("verify the total number of rows");
	        String numberBeforeOrAfterApplyingFilter = getTotalRowsCount.split("of")[1];
	        common.log("total number of rows: " + numberBeforeOrAfterApplyingFilter);
	        common.pause(40);

	        try {
	            common.waitForElementToBeClickable(manufacturercountryFilterIcon, 20).click();
	        } catch (NoSuchElementException e) {
	            common.log("Exception caught in " + operator + " operator, retrying in catch block: " + e);
	            common.jsClick(manufacturercountryFilterIcon);
	        }
	        if("equals".equalsIgnoreCase(operator)) {
	            common.waitForElementToBeClickable(equalsfilter, 20).click();
	            common.waitForElementToBeClickable(equalsOperator, 20).click();
	            common.waitForElementToBeClickable(typeToSearchCategory, 20).sendKeys(searchText);
	            common.waitForElementToBeVisible(manufactCountryINDFilter, 20);
	            common.waitForElementToBeClickable(manufactCountryINDFilter, 20).click();
	            common.waitForElementToBeClickable(applybutton, 20).click();
	            common.pause(20);
	            softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "2", "equal operator failed");
	            common.log("verify search results for " + operator + " operator");
	            common.waitForElementToBeVisible(manufactCountryFilterResults, 20);
	            for (WebElement element :manufactCountryFilterResults ) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
	            }
	        }
	        else if("Does not equal".equalsIgnoreCase(operator)) {
	            common.waitForElementToBeClickable(equalsfilter, 20).click();
	            common.waitForElementToBeClickable(doesNotEqualOperator, 20).click();
	            common.waitForElementToBeClickable(typeToSearchCategory, 20).sendKeys(searchText);
	            common.waitForElementToBeVisible(manufactCountryAUFilter, 20);
	            common.waitForElementToBeClickable(manufactCountryAUFilter, 20).click();
	            common.waitForElementToBeClickable(applybutton, 20).click();
	            common.pause(20);
	            softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "5", "Does not equal operator failed");
	            common.log("verify search results for " + operator + " operator");
	            common.waitForElementToBeVisible(manufactCountryFilterResults, 20);
	            for (WebElement element : manufactCountryFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.isEmpty() || text.contains(expectedText), "Text should either be empty or contain the expected text");

	            }
	        }
	        else if("Is empty".equalsIgnoreCase(operator)) {
	            common.waitForElementToBeClickable(equalsfilter, 20).click();
	            common.waitForElementToBeClickable(isEmptyOperator, 20).click();
	            common.pause(20);
	            softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "3", "Is empty operator failed");
	            common.log("verify search results for " + operator + " operator");
	            for (WebElement element : manufactCountryFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.isEmpty(), "operator failed");
	            }

	        }
	        common.log("wait for manufacturer country column to be visible");
	        common.waitForElementToBeVisible(manufacturerCountry, 20);
	        common.log("Manufacturer country is visible");
	        common.waitForElementToBeClickable(manufacturercountryFilterIcon, 20).click();
	        common.log("Click on manufacturer country column filter");
	        common.pause(20);
	        common.waitForElementToBeClickable(filterClear, 20).click();
	        common.log("clear filter");
	        common.pause(20);
	        common.log("verify rows count after clearing filter");
	        softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "8", "all rows are not displayed");
	        common.log("verify rows count after clearing filter");
	        common.log("verified List type filters");

	    }

	 public void verifyColumnSearchFiltersForTextTypeFieldsInRelatedDataWidget(String operator, String searchText, String expectedText) {
	        common.log("verify " + operator + " operator for List type field");
	        common.waitUntilElementToBeVisible(relatedData);
	        common.moveToElement(relatedData);
	        common.waitForElementToBeVisible(functionalLocationLabelColumn, 20);
	        common.pause(20);
	        String getTotalRowsCount = common.waitUntilElementToBeVisible(relatedDataWidgetPaginationCount).getText();
	        common.log("verify the total number of rows");
	        String numberBeforeOrAfterApplyingFilter = getTotalRowsCount.split("of")[1];
	        common.log("total number of rows: " + numberBeforeOrAfterApplyingFilter);
	        common.pause(40);
	        try {
	            common.waitForElementToBeClickable(functionalLocationLabelFilterIcon, 20).click();
	        } catch (NoSuchElementException e) {
	            common.log("Exception caught in " + operator + " operator, retrying in catch block: " + e);
	            common.jsClick(functionalLocationLabelFilterIcon);
	        }
	        if("Contains".equalsIgnoreCase(operator))
	        {
	            common.waitForElementToBeClickable(containsFilter, 20).click();
	            common.waitForElementToBeClickable(containsOperator, 20).click();
	            common.waitForElementToBeClickable(addValueForContainsFilter, 20).sendKeys(searchText);
	            common.waitForElementToBeClickable(addValueForContainsFilter, 20).sendKeys(Keys.ENTER);
	            common.waitForElementToBeClickable(applybutton, 20).click();
	            common.pause(20);
	           softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "1", "Contains operator failed");

	            common.log("verify search results for " + operator + " operator");
	            common.waitForElementToBeVisible(functionalLocationLabelFilterResults, 20);
	            for (WebElement element : functionalLocationLabelFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
	            }


	        }
	        else if("equals".equalsIgnoreCase(operator)) {
	            common.waitForElementToBeClickable(containsFilter, 20).click();
	            common.waitForElementToBeClickable(equalsOperator, 20).click();
	            common.waitForElementToBeClickable(addValueEqualsFilter, 20).sendKeys(searchText);
	            common.waitForElementToBeClickable(addValueEqualsFilter, 20).sendKeys(Keys.ENTER);
	            common.waitForElementToBeClickable(applybutton, 20).click();
	            common.pause(20);
	           softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "1", "Equals operator failed");

	            common.log("verify search results for " + operator + " operator");
	            common.waitForElementToBeVisible(functionalLocationLabelFilterResults, 20);
	            for (WebElement element : functionalLocationLabelFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
	            }
	        }
	        else if("Does not equal".equalsIgnoreCase(operator)) {
	            common.waitForElementToBeClickable(containsFilter, 20).click();
	            common.waitForElementToBeClickable(doesNotEqualOperator, 20).click();
	            common.waitForElementToBeClickable(addValueDoesNotEqualsFilter, 20).sendKeys(searchText);
	            common.waitForElementToBeClickable(addValueDoesNotEqualsFilter, 20).sendKeys(Keys.ENTER);
	            common.waitForElementToBeClickable(applybutton, 20).click();
	            common.pause(20);
	            softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "7", "Does not equal operator failed");
	            common.log("verify search results for " + operator + " operator");
	            common.waitForElementToBeVisible(functionalLocationLabelFilterResults, 20);
	            for (WebElement element : functionalLocationLabelFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertFalse(text.contains(expectedText), operator + " operator failed");
	            }
	        }
	        else if("Begins with".equalsIgnoreCase(operator)) {
	            common.waitForElementToBeClickable(containsFilter, 20).click();
	            common.waitForElementToBeClickable(beginsWithOperator, 20).click();
	            common.waitForElementToBeClickable(addValueBeginsWithFilter, 20).sendKeys(searchText);
	            common.waitForElementToBeClickable(addValueBeginsWithFilter, 20).sendKeys(Keys.ENTER);
	            common.waitForElementToBeClickable(applybutton, 20).click();
	            common.pause(20);
	            softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "1", "Begins with operator failed");
	            common.log("verify search results for " + operator + " operator");
	            common.waitForElementToBeVisible(functionalLocationLabelFilterResults, 20);
	            for (WebElement element : functionalLocationLabelFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
	            }
	        }
	        else if("Ends with".equalsIgnoreCase(operator)) {
	            common.waitForElementToBeClickable(containsFilter, 20).click();
	            common.waitForElementToBeClickable(endsWithOperator, 20).click();
	            common.waitForElementToBeClickable(addValueEndsWithFilter, 20).sendKeys(searchText);
	            common.waitForElementToBeClickable(addValueEndsWithFilter, 20).sendKeys(Keys.ENTER);
	            common.waitForElementToBeClickable(applybutton, 20).click();
	            common.pause(20);
	            softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "1", "Ends with operator failed");
	            common.log("verify search results for " + operator + " operator");
	            common.waitForElementToBeVisible(functionalLocationLabelFilterResults, 20);
	            for (WebElement element : functionalLocationLabelFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.contains(expectedText), operator + " operator failed");
	            }
	        }
	        else {
	            common.waitForElementToBeClickable(containsFilter, 20).click();
	            common.waitForElementToBeClickable(isEmptyOperator, 20).click();
	            common.pause(20);
	           softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "23", "Is empty operator failed");
	            common.log("verify search results for " + operator + " operator");
	            for (WebElement element : functionalLocationLabelFilterResults) {
	                String text = element.getText();
	                common.log("Element text: " + text);
	                softAssert.assertTrue(text.contains(""), "operator failed");
	            }

	        }
	        common.waitForElementToBeVisible(functionalLocationLabelColumn, 20);
	        common.waitForElementToBeClickable(functionalLocationLabelFilterIcon, 20).click();
	        common.waitForElementToBeClickable(filterClear, 20).click();
	        common.pause(20);
	        common.log("verify rows count after clearing filter");
	       softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "8", "all rows are not displayed");
	        common.log("verified list type filters");

	    }

	 public void verifyColumnSearchFiltersForDateTypeFieldsInRelatedDataWidget(String operator) {
	        common.log("verify " + operator + " operator for List type field");
	        common.waitUntilElementToBeVisible(relatedData);
	        common.moveToElement(relatedData);
	        common.waitForElementToBeVisible(validFromColumn, 20);
	        common.pause(20);
	        String getTotalRowsCount = common.waitUntilElementToBeVisible(relatedDataWidgetPaginationCount).getText();
	        common.log("verify the total number of rows");
	        String numberBeforeOrAfterApplyingFilter = getTotalRowsCount.split("of")[1];
	        common.log("total number of rows: " + numberBeforeOrAfterApplyingFilter);
	        common.pause(40);
	        common.log("click on date type filter icon");
	        try {
	            common.waitForElementToBeVisible(validFromFilterIcon, 20);
	            common.findElement(validFromFilterIcon).click();
	        }
	        catch(Exception e) {
	            common.waitForElementToBeVisible(validFromFilterIcon, 20);
	            common.waitForElementToBeClickable(validFromFilterIcon, 20).click();
	        }
	        common.log("apply custom date filter");
	        common.waitForElementToBeClickable(customRangeFilter, 20).click();
	        common.waitForElementToBeClickable(customSelectStartMonth, 20).click();
	        common.waitForElementToBeClickable(selectCurrentYear, 20).click();
	        common.waitForElementToBeClickable(selectJanuaryMonth, 20).click();
	        common.waitForElementToBeClickable(firstJanuary, 20).click();

	        common.waitForElementToBeClickable(customSelectEndMonth, 20).click();
	        common.pause(30);
	        common.waitForElementToBeClickable(selectCurrentYear, 20).click();

	        common.waitForElementToBeClickable(selectMarchMonth, 20).click();
	        common.waitForElementToBeClickable(firstMarch, 20).click();
	        common.waitForElementToBeClickable(applybutton, 20).click();
	        common.log("verify search results for " + operator + " operator");
	        common.waitForElementToBeVisible(validFromFilterResults, 20);
	        for (WebElement element : validFromFilterResults) {
	            String text = element.getText();
	            common.log("Element text: " + text);
	        }
	        common.pause(20);
	        common.waitForElementToBeVisible(relatedDataWidgetPaginationCount, 20).getText();
	        String actualRows = getTotalRowsCount.split("of")[1];
	        softAssert.assertEquals(actualRows, "3", "custom range operator failed");
	        common.waitForElementToBeClickable(validFromFilterIcon, 20).click();
	        common.waitForElementToBeClickable(filterClear, 20).click();
	        common.pause(30);
	        softAssert.assertEquals(relatedDataWidgetPaginationCount.getText().split("of")[1], "8", "all rows are not displayed");
	        common.log("verified date type filters");


	    }





    public void verifyDefaultMessageRelateDataWidget(SoftAssert softAssert, boolean relatedDatasetPresent) {

        if (relatedDatasetPresent) {
            common.waitForElementToBeVisible(relatedDataWidgetLabel, 10).click();
            common.jsClick(relatedDataWidgetLabel);
            common.log("Search For Related Data Widget.");
            WebElement defaultMsg = common.waitUntilElementToBeVisible(defaultRelatedDataMsg);
            String defaultRelatedDataWidgetMsg = defaultMsg.getText();
            common.log("verify the default Related data Message.");

            softAssert.assertTrue(defaultRelatedDataWidgetMsg.contains("Nothing to see here"),"The Message for the Default state for Related dataset is not found");
            common.log(defaultRelatedDataWidgetMsg);

        } else {
            common.waitForElementToBeVisible(relatedDataWidgetLabel, 10).click();
            common.jsClick(relatedDataWidgetLabel);
            common.log("Search For Related Data Widget.");
            WebElement defaultMsg = common.waitUntilElementToBeVisible(defaultRelatedDataMsg);
            String defaultRelatedDataWidgetMsg = defaultMsg.getText();
            common.log(defaultRelatedDataWidgetMsg);
            common.log("verify the default Related data Message.");

            softAssert.assertTrue(defaultRelatedDataWidgetMsg.contains("Nothing to see here"));
            softAssert.assertTrue(defaultRelatedDataWidgetMsg
                    .contains("Please contact your System administrator to define dataset reference fields for your dataset in any other dataset."));

        }
    }

    public void addFieldsInConfigRelatedDataWidget(SoftAssert softAssert) {
        common.waitForElementToBeClickable(hereButtonRelatedDataWidget, 10).click();
        common.log("Click on the 'Here' button in Org Level Widget to configure the Widget.");

        // Add Filed From Functional Location:
        common.waitForElementToBeClickable(expandFunctionalLocationRelatedDataWidget, 30).click();
        common.log("Click on the Functional Location to Expand.");
        common.waitForElementToBeClickable(createdOnFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Modified By.");
        common.waitForElementToBeClickable(collapseFunctionalLocationRelatedDataWidget, 30).click();
        common.log("Click on the Functional Location again to Collapse.");

        //Add Fields from Equipment Master:
        common.waitForElementToBeClickable(expandEquipmentRelatedDataWidget, 30).click();
        common.log("Click on the Equipment Master to Expand.");
        common.waitForElementToBeClickable(createdOnEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Modified By.");
        common.waitForElementToBeClickable(collapseEquipmentRelatedDataWidget, 30).click();
        common.log("Click on the Equipment Master again to Collapse.");

        common.waitForElementToBeClickable(closeOrgLeveConfigSheet, 10).click();
        common.log("Close the Org level Config.");

        //Assertions on Functional Location:
        common.waitForElementToBeClickable(functionalLocationTabRelatedWidget, 10).click();
        common.log("Click on The Plant Data Tab.");
        common.waitForElementToBeClickable(firstRowFunctionalLocation,20);
        softAssert.assertEquals(common.waitUntilElementToBeVisible(firstRowFunctionalLocation).getText(), "Record Number",
                "The First Column is not Plant");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(secondRowFunctionalLocation).getText(), "Created on",
                "The second Column is not Created On");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(thirdRowFunctionalLocation).getText(), "Modified on",
                "The third Column is not Created Modified On");
        softAssert.assertEquals(common.waitUntilElementToBeVisible(fourthRowFunctionalLocation).getText(), "Created by",
                "The Fourth Column is not Created By");

    }

    public void removeFieldsInConfigRelatedData () {


        //Remove the Related Data Config:
        common.waitForElementToBeClickable(threeDotsEllipsisForOneView, 20).click();
        common.log("Click on Ellipsis to Configure View.");
        common.waitForElementToBeClickable(configureView, 20).click();
        common.log("Click on The Configure View Button.");
        common.waitForElementToBeClickable(relatedDataConfigButton, 20).click();
        common.log("Click on The Related data Button.");

        //Unselect all Functional location Fields:
        common.waitForElementToBeClickable(expandFunctionalLocationRelatedDataWidget, 30).click();
        common.log("Click on the Functional Location to Expand.");
        common.waitForElementToBeClickable(createdOnFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByFunctionalLocationRelatedDataWidget, 10).click();
        common.log("Click on Modified By.");
        common.waitForElementToBeClickable(collapseFunctionalLocationRelatedDataWidget, 30).click();
        common.log("Click on the Functional Location again to Collapse.");

        //Unselect all the Equipment Master Fields:
        common.waitForElementToBeClickable(expandEquipmentRelatedDataWidget, 30).click();
        common.log("Click on the Equipment Master to Expand.");
        common.waitForElementToBeClickable(createdOnEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Created On.");
        common.waitForElementToBeClickable(createdByEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Created By.");
        common.waitForElementToBeClickable(modifiedOnEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Modified On.");
        common.waitForElementToBeClickable(modifiedByEquipmentRelatedDataWidget, 10).click();
        common.log("Click on Modified By.");
        common.waitForElementToBeClickable(collapseEquipmentRelatedDataWidget, 30).click();
        common.log("Click on the Equipment Master again to Collapse.");

        common.waitForElementToBeClickable(closeOrgLeveConfigSheet, 10).click();
        common.log("Close the Org level Config.");
        common.waitForElementToBeClickable(closeConfigureView, 10).click();
        common.log("Close the Configure View Side sheet.");
    }

    public void verifyUserSelectThePlusIconAgainstTheRootHierarchyHeaderDataAvailableOptionIsChild(){
        common.waitUntilElementToBeClickable(headerDataPlusIconDataset);
        common.moveToElementAndClick(headerDataPlusIconDataset);
        common.log("Verify plus icon is visible while hovering over header data");
        common.log("Click on plus");

        common.waitUntilElementToBeVisible(childHierarchyDataset);
        common.log("Verify child option is visible when clicked on header data plus icon");

        common.jsClick(childHierarchyDataset);
        common.log("Click on child option");

        common.waitUntilElementToBeVisible(hierarchy1EditDataset);
        common.log("Verify user able to create child under Hierarchy1 with default name Hierarchy1");

        common.waitUntilElementToBeClickable(headerDataPlusIconDataset);
        common.moveToElementAndClick(headerDataPlusIconDataset);
        common.log("Click on plus");

        common.jsClick(childHierarchyDataset);
        common.log("Click on child option");

        common.waitUntilElementToBeVisible(hierarchy2EditDataset);
        common.log("Verify another child hierarchy 2 created as default name");

    }
}


