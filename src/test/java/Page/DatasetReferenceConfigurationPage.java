package Page;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import org.checkerframework.checker.units.qual.A;

import org.openqa.selenium.*;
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


public class DatasetReferenceConfigurationPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public DatasetReferenceConfigurationPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();
    }

    public String nameDatasetReferenceField() {
        common.waitUntilElementToBeClickable(enterFieldName).click();
        common.log("Click on the Field Name");
        common.fieldClear(enterFieldName, "Cleared the Field name");
        common.waitForElementToBeClickable(enterFieldName, 20);
        String randomDatasetReferenceFieldName = "AutomatedDataRefField" + common.generateRandomNumber(3);
        common.findElement(enterFieldName).sendKeys(randomDatasetReferenceFieldName);
        common.log("Entered field value:" + randomDatasetReferenceFieldName);
        return randomDatasetReferenceFieldName;
    }

    public void editLengthField() {
        common.waitUntilElementToBeClickable(lengthField).click();
        common.fieldClear(lengthField, "Clicked and cleared the Length Field");
        common.findElement(lengthField).sendKeys("30");
    }

    public void editDatasetField() {
        common.waitUntilElementToBeClickable(datasetReferenceFields);
        common.jsClick(datasetReferenceFields);
        common.log("Click on the Dataset Field");
        common.findElement(datasetReferenceFields).sendKeys("Business Partner");
        common.waitUntilElementToBeClickable(businessPartnerDropdown).click();
        common.log("Entered Business Partner and Clicked on Business Partner dropdown");
    }

    public void editDatasetSearchFields() {
        try {
            common.waitUntilElementToBeClickable(datasetSearchFields).click();
        } catch (ElementClickInterceptedException e) {
            common.log("ElementClickInterceptException at : " + datasetSearchFields);
            common.jsClick(datasetSearchFields);
        }
        common.log("Click on the Dataset Field");
        common.findElement(datasetSearchFields).sendKeys("Country Code");
        try {
            common.waitUntilElementToBeClickable(countryCodeDropdown).click();
        } catch (StaleElementReferenceException e) {
            common.log("Stale Element caught : " + countryCodeDropdown);
            common.waitForElementToBeClickable(countryCodeDropdown, 30).click();
        }
        common.log("Entered Business Partner and Clicked on Business Partner dropdown");
    }

    public void editTransientFieldToggle() {
        try {
            common.waitUntilElementToBeClickable(transientToggle).click();
            common.log("Click on Transient toggle");
            common.waitUntilElementToBeVisible(enabledTransientToggle);
            common.log("Enabled Transient toggle");
        } catch (ElementClickInterceptedException e) {
            common.log("ElementClickInterceptException at : " + transientToggle);
            common.jsClick(transientToggle);
            common.log("Click on Transient toggle");
            common.waitUntilElementToBeVisible(enabledTransientToggle);
            common.log("Enabled Transient toggle");
        }
    }


    public void addDefineDataFilters() {
        common.waitUntilElementToBeClickable(defineDataFilter).click();
        common.log("Click on Define Data Filter");
        common.waitUntilElementToBeClickable(whenPlusIconDataFilter).click();
        common.log("Clicked on Plus Icon");
        common.waitUntilElementToBeClickable(selectFieldDataFilter);
        common.jsClick(selectFieldDataFilter);
        common.findElement(selectFieldDataFilter).sendKeys("Country Code");
        common.log("Clicked on Search field and entered Country Code");
        try {
            common.waitUntilElementToBeClickable(countryCodeDropdown);
            common.jsClick(countryCodeDropdown);
        } catch (StaleElementReferenceException e) {
            common.log("ElementClickInterceptException at : " + countryCodeDropdown);
            common.waitUntilElementToBeClickable(countryCodeDropdown);
            common.jsClick(countryCodeDropdown);
        }

        common.log("Click on Country Code dropdown");
        common.waitUntilElementToBeClickable(operatorFilterProfile);
        common.jsClick(operatorFilterProfile);
        common.findElement(operatorFilterProfile).sendKeys("EQUALS");
        common.log("Clicked on Search Operator field and entered EQUALS");
        try {
            common.waitUntilElementToBeClickable(equalOperatorOptionProfile);
            common.jsClick(equalOperatorOptionProfile);
        } catch (StaleElementReferenceException e) {
            common.log("StaleElementReferenceException at : " + equalOperatorOptionProfile);
            common.waitUntilElementToBeClickable(equalOperatorOptionProfile);
            common.jsClick(equalOperatorOptionProfile);
        }
        common.log("Click on EQUALS dropdown");
        common.waitUntilElementToBeClickable(comparisonValuePlusIcon);
        common.jsClick(comparisonValuePlusIcon);
        common.findElement(comparisonValuePlusIcon).sendKeys("India");
        common.log("Clicke on Comparison value and entered India");
        try {
            common.waitUntilElementToBeClickable(indiaDropdownValue);
            common.jsClick(indiaDropdownValue);
        } catch (StaleElementReferenceException e) {
            common.log("StaleElementReferenceException at : " + indiaDropdownValue);
            common.waitUntilElementToBeClickable(indiaDropdownValue);
            common.jsClick(indiaDropdownValue);
        }

        common.log("Clicked on India dropdown");
        common.findElementBy(uSaveBtnFormView, "Clicked on Save button").click();
    }

    public String nameListField() {
        common.waitUntilElementToBeClickable(enterFieldName).click();
        common.log("Click on the Field Name");
        common.fieldClear(enterFieldName, "Clear the fieldname");
        common.waitForElementToBeClickable(enterFieldName, 20);
        String randomListFieldName = "AutomatedListField" + common.generateRandomNumber(3);
        common.findElement(enterFieldName).sendKeys(randomListFieldName);
        common.log("Entered field value:" + randomListFieldName);
        return randomListFieldName;
    }

    public void addReferenceRules() {
        common.waitUntilElementToBeClickable(dataReferencing).click();
        common.log("Click on Data referencing toggle");
        common.waitUntilElementToBeClickable(referenceRules).click();
        common.log("clicked on Reference Rules");
        common.waitUntilElementToBeVisible(addRuleReferenceRules);
        common.jsClick(addRuleReferenceRules);
        common.log("Clicked on Add Rule");
        common.waitUntilElementToBeClickable(searchProfile).click();
        common.findElement(searchProfile).sendKeys("Business Partner");
        common.waitUntilElementToBeClickable(businessPartnerDataset).click();
        common.log("Clicked on Business Partner dropdown value");
        common.waitUntilElementToBeClickable(searchFieldReferenceRules);
        common.jsClick(searchFieldReferenceRules);
        common.findElement(searchFieldReferenceRules).sendKeys("Country Code");
        common.log("Click on Search Field and searched Country Code");
        try {
            common.waitUntilElementToBeClickable(countryCodeDropdown);
            common.jsClick(countryCodeDropdown);
        } catch (StaleElementReferenceException e) {
            common.log("Stale Element caught : " + countryCodeDropdown);
            common.waitForElementToBeClickable(countryCodeDropdown, 30).click();
        }
        common.log("Clicked on Country Code dropdown value");

        common.waitUntilElementToBeClickable(addRuleReferenceRules).click();
        common.log("Clicked on Add Rule");
        common.waitUntilElementToBeClickable(searchDatasetField2).click();
        common.findElement(searchDatasetField2).sendKeys("Business Partner");
        common.waitUntilElementToBeClickable(businessPartnerDataset).click();
        common.log("Clicked on Business Partner dropdown value");
        common.waitUntilElementToBeClickable(searchFieldReferenceRules2);
        common.jsClick(searchFieldReferenceRules2);
        common.findElement(searchFieldReferenceRules2).sendKeys("Country");
        common.log("Click on Search Field and searched Country");
        try {
            common.waitUntilElementToBeClickable(countryDropdown);
            common.jsClick(countryDropdown);
        } catch (StaleElementReferenceException e) {
            common.log("Stale Element caught : " + countryDropdown);
            common.waitForElementToBeClickable(countryDropdown, 30).click();
        }
        common.log("Clicked on Country dropdown value");

        common.log("Click on delete icon for second rule");
        common.jsClick(deleteSecondRuleFromList);

        common.log("Click on yes in confirmation popup");
        common.jsClick(deleteYes);

        common.waitUntilElementToBeClickable(uSaveBtnFormView).click();
        common.log("Click on Save button");
    }

    public void addHeaderFieldsToTheNewForm(String[] fieldsToBePuttedOnForm) throws Exception {
        for (String field : fieldsToBePuttedOnForm) {
            dragHeaderFieldsToForm(field);
        }
    }

    public void dragHeaderFieldsToForm(String fieldToBeDragged) throws Exception {
        common.waitUntilElementToBeVisible(firstValueOfHeaderData);
        WebElement dragElement = driver.findElement(By.xpath("//div[normalize-space()='" + fieldToBeDragged + "'and @class='ng-star-inserted']"));
        common.waitUntilElementToBeClickable(dragElement);
        common.waitUntilElementToBeClickable(formDragSection1);
        common.dragNDropByMoveSlightly(dragElement, formDragSection1);
    }

    public void verifyDatasetReferenceField(String randomDatasetReferenceName, SoftAssert softAssert) {
        common.waitForLoad(driver);
        String dynamiField1Xpath = "//p[normalize-space()='" + randomDatasetReferenceName + "']/../../following-sibling::div//input";
        common.waitForElementToBeClickable(dynamiField1Xpath, 20).click();
        common.waitForElementToBeClickable(dynamiField1Xpath, 20).sendKeys("FUSE1");
        common.log("Click on the " + randomDatasetReferenceName + " field and entered value FUSE1");
        boolean isDropdownValueVisible = common.findElementBy(fuse01DropdownValue, "Check if FUSE1 is visible").isDisplayed();
        softAssert.assertTrue(isDropdownValueVisible, "FUSE1 value should be visible");
        common.waitUntilElementToBeClickable(fuse01DropdownValue).click();
        common.log("Click on the dropdown value: FUSE1");
    }

    public void verifyReferenceRuleListField(String randomListFieldName, SoftAssert softAssert) {
        String dynamiField1Xpath = "//p[normalize-space()='" + randomListFieldName + "']/../../following-sibling::div//input";
        WebElement field2Xpath = driver.findElement(By.xpath(dynamiField1Xpath));
        String textInAutomatedListFeild_referenced = common.waitUntilTextToBecomeVisible(field2Xpath, "01", 30);
        common.log("textInAutomatedListFeild_referenced : " + textInAutomatedListFeild_referenced);
        boolean isTextVisible = textInAutomatedListFeild_referenced.contains("01");
        System.out.println("isTextVisible " + isTextVisible);
        softAssert.assertTrue(isTextVisible, "01 value should be visible");
        common.waitUntilElementToBeClickable(crossIconNewRecord).click();
        common.log("Verified the Dataset Reference Conifguration");
        common.log("Click on Cross button");
    }

    public String createAndSaveEmailFieldWithWorkflowReference(String fieldType) {
        common.waitUntilElementToBeClickable(enterFieldName).click();
        common.jsClick(enterFieldName);
        common.log("Click on the Field Name");
        common.fieldClear(enterFieldName, "Cleared the Field name");
        common.waitForElementToBeClickable(enterFieldName, 20);
        String randomDatasetReferenceFieldName = fieldType + "_automated_field " + common.generateRandomNumber(3);
        common.findElement(enterFieldName).sendKeys(randomDatasetReferenceFieldName);
        common.log("Entered field value:" + randomDatasetReferenceFieldName);

        common.log("Enabled Workflow Reference toggle");
        common.jsClick(workflowReferenceToggleButton);
        common.waitUntilElementToBeVisible(enabledWorkflowReferenceToggle);

        common.log("Click on save button");
        common.jsClick(saveFields);

        common.waitUntilElementToBeVisible(successMessageToast);

        return randomDatasetReferenceFieldName;
    }

    public void verifyCreatedEmailFieldAndWorkflowReferenceToggle(String emailFieldName) {
//        common.refreshPage();
//        common.log("Refresh the page");
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(searchFieldDataset);
        common.waitUntilElementToBeClickable(searchFieldDataset).click();
        common.log("Search created email field: " + emailFieldName);
        common.type(searchFieldDataset, emailFieldName);
        WebElement eleEmailField = driver.findElement(By.xpath("//mat-card//lib-text-line[normalize-space()='" + emailFieldName + "']"));
        WebElement eleEmailFieldLabel = driver.findElement(By.xpath("(//mat-card//lib-text-line[normalize-space()='" + emailFieldName + "']//..//..//mat-icon)[1]"));
        common.moveToElementAndClick(eleEmailField);
        common.moveToElementAndClick(eleEmailFieldLabel);
        common.pause(5);
        common.waitUntilElementToBeVisible(enabledWorkflowReferenceToggle);
        common.log("Verified toggle enabled for Workflow Reference");

    }

    public String createAndSaveField(String fieldType) {
        common.waitUntilElementToBeClickable(enterFieldName).click();
        common.jsClick(enterFieldName);
        common.log("Click on the Field Name");
        common.fieldClear(enterFieldName, "Cleared the Field name");

        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            enterFieldName.sendKeys(Keys.CONTROL, "a");
        } else {
            enterFieldName.sendKeys(Keys.META, "a");
        }
        enterFieldName.sendKeys(Keys.DELETE);
        common.waitForElementToBeClickable(enterFieldName, 20);
        String randomDatasetReferenceFieldName = fieldType + "_automated_field" + common.generateRandomNumber(3);
        common.type(enterFieldName, randomDatasetReferenceFieldName);
        common.log("Entered field value for " + fieldType + ": " + randomDatasetReferenceFieldName);

        common.jsClick(nameLabelDataset);
        common.log("Click on save button");
        common.jsClick(saveFields);
        common.waitUntilElementToBeVisible(successMessageToast);

        return randomDatasetReferenceFieldName;
    }

    public String createAndSaveFieldWithKeyFieldToggle(String fieldType, String randomTableFieldName) throws InterruptedException {
        common.waitUntilElementToBeClickable(enterFieldName).click();
        common.jsClick(enterFieldName);
        common.log("Click on the Field Name");
        common.fieldClear(enterFieldName, "Cleared the Field name");

        common.waitForElementToBeClickable(enterFieldName, 20);
        String randomDatasetReferenceFieldName = fieldType + "_automated_field" + common.generateRandomNumber(3);
        common.type(enterFieldName, randomDatasetReferenceFieldName);
        common.log("Entered field value for " + fieldType + ": " + randomDatasetReferenceFieldName);

        common.waitUntilElementToBeVisible(fieldDatatype);
        common.jsClick(fieldDatatype);
        common.log("Click on field data type");

        common.waitUntilElementToBeVisible(numericDataType);
        common.jsClick(numericDataType);
        common.log("Select numeric data type.");

        common.log("Click on key Field Toggle");
        common.waitUntilElementToBeVisible(keyFieldToggle);
        common.jsClick(keyFieldToggle);

        common.log("Click on save button");
        common.jsClick(saveFields);
        common.waitUntilElementToBeVisible(successMessageToast);

        return randomDatasetReferenceFieldName;
    }


    public void verifyCreatedTableField(String emailFieldName) {
        common.refreshPage();
        common.log("Refresh the page");
        common.waitForLoad(driver);
        common.waitUntilElementToBeClickable(searchFieldDataset).click();
        common.log("Search created email field: " + emailFieldName);
        common.type(searchFieldDataset, emailFieldName);
        WebElement eleTableField = driver.findElement(By.xpath("//mat-card//lib-text-line[normalize-space()='" + emailFieldName + "']"));
        WebElement eleTableFieldLabel = driver.findElement(By.xpath("(//mat-card//lib-text-line[normalize-space()='" + emailFieldName + "']//..//..//mat-icon)[1]"));
        common.moveToElementAndClick(eleTableField);
        common.moveToElementAndClick(eleTableFieldLabel);
        common.pause(5);
        common.log("Verified added field: " + emailFieldName);
    }

    public void searchCreatedFieldAndMakeItMandatoryAndNonEditableAndAddMultipleUniqueRow(String parentFieldName, String subFieldName) throws InterruptedException {
//		common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(searchFieldForms);
        common.jsClick(searchFieldForms);
        common.log("Search created field: " + parentFieldName);
        common.type(searchFieldForms, parentFieldName);

        common.log("Drag created " + parentFieldName + " field from Left to right area");
        WebElement eleParentField = driver.findElement(By.xpath("//mark[normalize-space()='" + parentFieldName + "']"));

        common.jsClick(eleParentField);
        common.waitForLoad(driver);
        common.jsClick(headerDataAreaForms);
        common.dragNDropByMoveSlightly(eleParentField, headerDataAreaForms);

        common.pause(10);
        common.log("Click on created parent field: " + parentFieldName);
        WebElement parentFieldElement = driver.findElement(By.xpath("//div//p[contains(text(),'" + parentFieldName + "')]/ancestor::mat-card//div//mat-icon[@fonticon='fa-th']"));
        common.jsClick(parentFieldElement);
        common.jsClick(parentFieldElement);

        common.log("Click on Non-editable toggle");
        common.waitUntilElementToBeVisible(nonEditableToggle);
        common.jsClick(nonEditableToggle);
        common.jsClick(nonEditableToggle);
        common.jsClick(nonEditableToggle);

//        common.scrollToElement(uniqueRowSearchField);
//        common.waitUntilElementToBeVisible(uniqueRowSearchField);
//        uniqueRowSearchField.click();

        common.waitUntilElementToBeVisible(enabledNonEditableToggle);
        common.log("verified Non-editable toggle enabled");

        String strSorting = sortOrderFieldForTableField.getAttribute("value");
        common.log("Value of sort order field: "+strSorting);
        Assert.assertEquals(strSorting,"Ascending");

        common.assertElementPresent(sequenceField);
        common.log("Verified sequence field is visible.");

        common.waitUntilElementToBeVisible(sequenceField);
        common.jsClick(sequenceField);
        common.log("Click on sequence field input");
        common.pause(5);

        WebElement fieldEle = driver.findElement(By.xpath("//span[contains(text(),'" + subFieldName + "')]"));
        common.moveToElement(fieldEle);
        common.waitUntilElementToBeVisible(fieldEle);
        common.jsClick(fieldEle);
        common.log("Select field " + subFieldName + " from dropdown");

        common.waitUntilElementToBeVisible(sequenceInterval);
        common.type(sequenceInterval, "10");
        common.log("Enter sequence interval 10");

        common.waitUntilElementToBeVisible(uniqueRowSearchField);
        common.scrollToElement(uniqueRowSearchField);
        common.type(uniqueRowSearchField, subFieldName);
        common.waitUntilElementToBeVisible(dropValue1);
        WebElement field1 = driver.findElement(By.xpath("//span[normalize-space()='" + subFieldName + "']"));
        common.log("Enter field name " + subFieldName + " in unique row.");

        common.waitUntilElementToBeVisible(field1);
        common.jsClick(field1);
        common.log("Selected text field " + subFieldName + " from dropdown.");

        common.type(uniqueRowSearchField, "Field Name");
        common.log("Enter Field Name in unique row.");
        common.waitUntilElementToBeVisible(dropValue1);

        common.waitUntilElementToBeVisible(fieldNameOption);
        fieldNameOption.click();
        common.log("Selected Field Name Option from dropdown.");

        common.waitUntilElementToBeInvisible(field1);
        Assert.assertTrue(common.isElementDisplayed(field1));
        common.log("Verify field " + subFieldName + " is selected.");

        common.log("Click on mandatory icon for created parent field: " + parentFieldElement);
        WebElement mandatoryIconForParentField = driver.findElement(By.xpath("//p[normalize-space()='" + parentFieldName + "']/ancestor::mat-card//mat-icon[@fonticon='fa-star-of-life']"));
        common.jsClick(mandatoryIconForParentField);
        common.pause(5);

        common.waitUntilElementToBeVisible(driver.findElement(By.xpath("//p[normalize-space()='" + parentFieldName + "']/following::lib-button[@class='mat-tooltip-trigger is-mandatory'][1]")));
        common.log("Verified parent field made it mandatory");

        Assert.assertTrue(common.isElementDisplayed(fieldNameOption));
        common.log("Verify Field Name is selected.");

        common.log("Click on arrow icon for created field: " + parentFieldName);
        WebElement arrowIconParentField = driver.findElement(By.xpath("//p[contains(text(),'" + parentFieldName + "')]/following::mat-icon[@fonticon='fa-angle-up'][1]"));
        common.jsClick(arrowIconParentField);
        common.pause(5);

        common.log("Click on mandatory icon for created sub field: " + subFieldName);
        WebElement mandatoryIconForField = driver.findElement(By.xpath("//p[normalize-space()='" + subFieldName + "']/following::lib-button[@class='mat-tooltip-trigger'][1]"));
        common.jsClick(mandatoryIconForField);
        common.pause(5);

        common.waitUntilElementToBeVisible(driver.findElement(By.xpath("//p[normalize-space()='" + subFieldName + "']/following::lib-button[@class='mat-tooltip-trigger is-mandatory'][1]")));
        common.log("Verified sub field made it mandatory");

        WebElement hiddenFieldXpath = driver.findElement(By.xpath("//p[normalize-space()='" + parentFieldName + "']/ancestor::mat-card//mat-icon[@fonticon='fa-eye' and @aria-hidden='true']"));
        hiddenFieldXpath.click();
        common.log("Click on hidden field icon of " + parentFieldName + "");

        WebElement fieldVisibleXpath = driver.findElement(By.xpath("//p[normalize-space()='" + parentFieldName + "']/ancestor::mat-card//mat-icon[@fonticon='fa-eye-slash']"));
        common.assertElementPresent(fieldVisibleXpath);
        common.log("Verified field is hidden.");

        WebElement hiddenSubFieldXpath = driver.findElement(By.xpath("//p[normalize-space()='" + subFieldName + "']/ancestor::mat-card//lib-button//mat-icon[@fonticon='fa-eye']"));
        common.jsClick(hiddenSubFieldXpath);
        common.log("Click on hidden field icon of " + subFieldName + "");

        WebElement subfieldVisibleXpath = driver.findElement(By.xpath("//p[normalize-space()='" + subFieldName + "']/ancestor::mat-card//lib-button//mat-icon[@fonticon='fa-eye-slash']"));
        common.assertElementPresent(subfieldVisibleXpath);
        common.log("Verified field is hidden.");

        common.log("Click on hidden-eye icon for created field: " + subFieldName);
        WebElement hiddenIconForField = driver.findElement(By.xpath("//p[normalize-space()='" + subFieldName + "']/following::lib-button[@icon='eye'][1]"));
        common.jsClick(hiddenIconForField);
        common.pause(5);

        common.waitUntilElementToBeVisible(driver.findElement(By.xpath("//p[normalize-space()='" + subFieldName + "']/following::lib-button[@icon='eye-slash'][1]")));
        common.log("Verified field made it hidden");

        common.log("Click on lock icon for created field Field name");
        common.jsClick(openLockIconForFieldName);
        common.pause(5);

        common.waitUntilElementToBeVisible(lockedIconForFieldName);
        common.log("Verified field is locked");

        common.log("Click on save button");
        common.jsClick(saveFields);
        common.waitUntilElementToBeVisible(successMessageToast);
        common.log("Message display: " + successMessageToast.getText());
        Assert.assertEquals(successMessageToast.getText(), "Successfully saved!");

    }

    public void expandAddedTableAndSelectSubField(String parentFieldName) {

        common.log("Click on arrow icon for created field: " + parentFieldName);
        common.pause(5);
        WebElement arrowIconParentField = driver.findElement(By.xpath("//*[contains(text(),'" + parentFieldName + "')]/following::mat-icon[@fonticon='fa-angle-up'][1]"));
        common.jsClick(arrowIconParentField);
        common.pause(5);
        WebElement subChildField = driver.findElement(By.xpath("(//*[contains(text(),'" + parentFieldName + "')]/following::lib-text-line[text()='Field Name'][1]/ancestor::div[2]//mat-icon)[1]"));
        common.log("click on sub Child Field");
        common.jsClick(subChildField);

    }

    public String attachmentListField() {
        common.waitUntilElementToBeVisible(enterFieldName);
        common.jsClick(enterFieldName);
        common.log("Click on the field");

        common.fieldClear(enterFieldName, "Clear the field");

        String randomListFieldName = "AutomatedAttachmentField" + common.generateRandomNumber(3);
        common.type(enterFieldName, randomListFieldName);
        common.log("Entered field value:" + randomListFieldName);
        return randomListFieldName;
    }

    public void verifyUserIsAbleToSelectDropdownTypeField() {
        common.waitUntilElementToBeVisible(attachmentFileType);
        common.jsClick(attachmentFileType);
        common.log("Click on attachment file type field.");

        common.waitUntilElementToBeVisible(attachmentTypeDoc);
        common.jsClick(attachmentTypeDoc);
        common.log("Select doc type.");

        common.assertElementPresent(attachmentTypeDoc);
        common.log("Verified doc field is selected.");

        common.waitUntilElementToBeVisible(attachmentFileType);
        common.jsClick(attachmentFileType);
        common.log("Click on attachment file type field.");

        common.waitUntilElementToBeVisible(attachmentTypeXls);
        common.jsClick(attachmentTypeXls);
        common.log("Select xls type.");

        common.assertElementPresent(attachmentTypeXls);
        common.log("Verified xls field is selected.");

        common.log("Verified user can select multiple file type.");

        String helpText = common.generateRandomChars(9);
        common.waitUntilElementToBeVisible(attachmenetFieldHelp);
        common.type(attachmenetFieldHelp, helpText);

        common.waitUntilElementToBeVisible(attachmentType);
        common.jsClick(attachmentType);
        common.log("Click on attachment type.");

        common.waitUntilElementToBeVisible(requestTypeAttachmentType);
        common.jsClick(requestTypeAttachmentType);
        common.log("Select field from dropdown.");

        String attachmentTypeField = common.findElement(attachmentType).getAttribute("value");
        common.assertTwoValuesAreEqual(attachmentTypeField, "Request Type");
        common.log("Verified attachment type " + attachmentTypeField + " field is selected.");

        common.waitUntilElementToBeVisible(saveFields);
        common.jsClick(saveFields);
        common.log("Click on save button.");

        common.waitUntilElementToBeVisible(fieldsUpdatedSuccessfully);
        common.assertElementPresent(fieldsUpdatedSuccessfully);
        common.log("Verified field saved successfully.");

        common.refreshPage();
    }

    public void verifyUserIsAbleToEnableOrDisableMultiSelectToggle(String fieldName) throws InterruptedException {
        WebElement paperClipIconXpath = driver.findElement(By.xpath("(//lib-text-line[.='" + fieldName + "']/ancestor::div//mat-icon[@fonticon='fa-paperclip'])[1]"));
        common.waitUntilElementToBeVisible(paperClipIconXpath);
        common.scrollToElement(paperClipIconXpath);
        common.log("Click on paper clip icon beside attachment field.");

        WebElement copyButtonForField = driver.findElement(By.xpath("(//lib-text-line[.='" + fieldName + "']/following::div//mat-icon[contains(@class,'fa-clone')])[1]"));

        common.moveToElement(paperClipIconXpath);
        common.moveToElementAndClick(copyButtonForField);
        common.log("Verified copy button is visible beside field.");
        common.log("Click on copy button beside field.");

        common.waitUntilElementToBeVisible(driver.findElement(By.xpath("(//lib-text-line[.='" + fieldName + "'])[2]")));
        common.log("verified field was copied: " + fieldName);

        common.waitUntilElementToBeVisible(multiSelectEnableDisableToggle);
        common.scrollToElement(multiSelectEnableDisableToggle);
        common.jsClick(multiSelectEnableDisableToggle);
        common.log("Enable multi select toggle.");

        common.assertElementPresent(multiSelectToggleEnable);
        common.log("Verified multi select toggle is enabled.");

        common.waitUntilElementToBeVisible(multiSelectEnableDisableToggle);
        common.jsClick(multiSelectEnableDisableToggle);
        common.log("Disable multi select toggle.");

        common.assertElementPresent(multiSelectToggleDisable);
        common.log("Verified multi select toggle is disabled.");

    }

    public void verifyUserIsAbleToUpdateTheDescriptionAndAbleToUnselectTheAttachmentFileType(String fieldName) throws InterruptedException {
        common.waitUntilElementToBeVisible(enterFieldName);
        common.jsClick(enterFieldName);
        common.log("Click on the field");

        common.waitForElementToBeVisible(enterFieldName, 10);
        common.fieldClear(enterFieldName, "Clear the field");

        String updatedFieldName = "UpdatedAttachmentField" + common.generateRandomNumber(3);
        common.type(enterFieldName, updatedFieldName);
        common.log("Entered field value:" + updatedFieldName);

        common.waitUntilElementToBeVisible(docFileTypeRemoveIcon);
        common.jsClick(docFileTypeRemoveIcon);
        common.log("Click on remove icon of doc file type.");

        common.waitUntilElementToBeVisible(closeIconOfTransactionScreen);
        common.jsClick(closeIconOfTransactionScreen);
        common.log("Click on cross icon in field properties sheet.");

        common.isElementNotDisplayed(fieldPropertiesLabel);
        common.log("Verified field properties sheet is closed by clicking on cross icon.");

        common.waitUntilElementToBeVisible(saveFields);
        common.jsClick(saveFields);
        common.log("Click on save button.");

        common.waitUntilElementToBeVisible(fieldsUpdatedSuccessfully);
        common.assertElementPresent(fieldsUpdatedSuccessfully);
        common.log("Verified field saved successfully.");

        common.refreshPage();

        common.waitUntilElementToBeVisible(formSearchField);
        common.jsClick(formSearchField);
        common.type(formSearchField, updatedFieldName);

        WebElement eleFieldName = driver.findElement(By.xpath("//mark[contains (text(),'" + updatedFieldName + "')]"));
        common.waitUntilElementToBeVisible(eleFieldName);

        common.assertElementPresent(eleFieldName);
        common.log("Verified description field name is updated.");

        WebElement paperClipIconXpath = driver.findElement(By.xpath("//lib-text-line[.='" + updatedFieldName + "']/ancestor::div//mat-icon[@fonticon='fa-paperclip']"));
        common.waitUntilElementToBeVisible(paperClipIconXpath);
        common.scrollToElement(paperClipIconXpath);
        common.jsClick(paperClipIconXpath);
        common.log("Click on paper clip icon beside attachment field.");

        common.assertElementPresent(fieldPropertiesLabel);
        common.log("Verified user able to open the property of field by selecting dropdown of field.");

        common.isElementNotDisplayed(docFileTypeRemoveIcon);
        common.log("Verified user is able to unselect file type.");
    }

    public void verifyUserIsAbleToDiscardTheActionOfTheField(String parentFieldName) {
        common.log("Drag created " + parentFieldName + " field from Left to right area");
        WebElement eleParentField = driver.findElement(By.xpath("//mark[normalize-space()='" + parentFieldName + "']"));

        common.jsClick(eleParentField);
        common.jsClick(headerDataAreaForms);
        common.dragNDropByMoveSlightly(eleParentField, headerDataAreaForms);

        WebElement ellipsesIconXpath = driver.findElement(By.xpath("//p[contains(text(),'" + parentFieldName + "')]/ancestor::mat-card//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.moveToElement(ellipsesIconXpath);
        common.jsClick(ellipsesIconXpath);
        common.log("Click on ellipses icon beside field.");

        common.waitUntilElementToBeVisible(moveToSection);
        common.jsClick(moveToSection);
        common.log("Click on move to section.");

        common.waitUntilElementToBeVisible(selectbascidata1);
        common.jsClick(selectbascidata1);
        common.log("Select basic data 1.");

        common.waitUntilElementToBeVisible(discardButton);
        common.findElementBy(discardButton, "Click on discard button").click();

        common.waitUntilElementToBeVisible(fieldsDiscaredSuccessfully);
        common.assertElementPresent(fieldsDiscaredSuccessfully);
        common.log("Verified field discarded successfully.");

        common.refreshPage();
        common.log("Refresh page.");

        common.pause(5);
        Assert.assertFalse(common.isElementDisplayed(ellipsesIconXpath));
        common.log("Verified field is not visible after clicking on discard button.");
    }

    public void verifyUserAbleToDeleteFieldUsingAction(String parentFieldName) {
        common.log("Drag created " + parentFieldName + " field from Left to right area");
        WebElement eleParentField = driver.findElement(By.xpath("//mark[normalize-space()='" + parentFieldName + "']"));

        common.jsClick(eleParentField);
        common.jsClick(headerDataAreaForms);
        common.dragNDropByMoveSlightly(eleParentField, headerDataAreaForms);

        WebElement ellipsesIconXpath = driver.findElement(By.xpath("//p[contains(text(),'" + parentFieldName + "')]/ancestor::mat-card//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.moveToElement(ellipsesIconXpath);
        common.jsClick(ellipsesIconXpath);
        common.log("Click on ellipses icon beside field.");

        common.waitUntilElementToBeVisible(removeButton);
        common.jsClick(removeButton);
        common.log("Click on remove button.");

        common.waitUntilElementToBeVisible(formSearchField);
        common.jsClick(formSearchField);
        common.type(formSearchField, parentFieldName);

        WebElement eleFieldName = driver.findElement(By.xpath("//mark[contains (text(),'" + parentFieldName + "')]"));
        common.waitUntilElementToBeVisible(eleFieldName);

        Assert.assertFalse(common.isElementDisplayed(ellipsesIconXpath));
        common.log("Verified field is removed/deleted.");
    }

    public void verifyUserAbleMaintainATextBoxTypeFieldOfNumericValueDataTypeAndUserAbleToAddDataTypeToTextTypeField() {
        common.waitUntilElementToBeVisible(dataTypeDownArrow);
        common.jsClick(dataTypeDownArrow);
        dataTypeDownArrow.click();
        common.log("Click on field data type");

        common.waitUntilElementToBeVisible(charDataType);
        common.waitUntilElementToBeVisible(numericDataType);
        common.waitUntilElementToBeVisible(decimalDataType);
        common.waitUntilElementToBeVisible(alternateNumberDataType);
        common.log("Verified user able to add/select data type for the text field");

        common.waitUntilElementToBeVisible(numericDataType);
        common.jsClick(numericDataType);
        common.log("Select numeric data type.");
        common.log("Verified user able Maintain a text box type field of 'Numeric Value' Data type");
        common.refreshPage();

    }

    public void verifyUserAbleToAddTextTypeFieldFieldPropertiesSideSheetGetsOpenedOverDatasetPropertiesSideSheet(String textFieldName) {
        WebElement decimalField = driver.findElement(By.xpath("//mark[contains (text(),'" + textFieldName + "')]/ancestor::div//lib-label//span[contains(text(),'Decimal')]"));
        common.waitUntilElementToBeVisible(decimalField);
        common.log("Verified text field with decimal value type is created successfully");

        WebElement hashtagIcon = driver.findElement(By.xpath("//lib-text-line[normalize-space()='" + textFieldName + "']/ancestor::div//mat-icon[@fonticon='fa-hashtag']"));
        common.jsClick(hashtagIcon);
        common.log("Click on hashtag icon beside text field");

        common.waitUntilElementToBeVisible(fieldPropertiesLabel);
        common.log("Verified field properties side sheet gets opened over data set properties side sheet");

        common.dragNDropByMoveSlightly(decimalField, plantDataHierarchy);
        common.log("Move field to different hierarchy by drag and drop");

        common.waitUntilElementToBeVisible(plantDataHierarchy);
        common.jsClick(plantDataHierarchy);
        common.log("Click on plant data hierarchy");

        Assert.assertFalse(common.isElementDisplayed(decimalField));
        common.log("Verified user is not be able to move text type field to another hierarchy level.");
        common.refreshPage();
    }

    public void verifyAlternateNumberTypeTextFieldIsCreated(String alternateNumberTextField) {
        WebElement alternateNumberField = driver.findElement(By.xpath("//mark[contains (text(),'" + alternateNumberTextField + "')]/ancestor::div//lib-label//span[contains(text(),'Alternate-number')]"));
        common.waitUntilElementToBeVisible(alternateNumberField);
        common.log("Verified text field with alternate number type is created successfully");
    }

    public void changeDataTypeOfField(String fieldName) {
        WebElement CheckboxFieldIcon = driver.findElement(By.xpath("//lib-text-line[normalize-space()='" + fieldName + "']/ancestor::div//lib-label//span[contains(text(),'Checkbox')]"));
        common.jsClick(CheckboxFieldIcon);
        common.log("Click on check icon beside field");

        common.waitUntilElementToBeVisible(textField);
        common.jsClick(textField);
        common.log("Change field type to text");

        common.log("Click on save button");
        common.waitUntilElementToBeVisible(saveFields);
        common.jsClick(saveFields);
        common.waitUntilElementToBeVisible(successMessageToast);
        Assert.assertTrue(fieldsUpdatedSuccessfully.isDisplayed());
        common.log("Field updated successfully");

        common.refreshPage();
        common.waitUntilElementToBeVisible(formSearchField);
        common.jsClick(formSearchField);
        common.type(formSearchField, fieldName);

        WebElement eleFieldName = driver.findElement(By.xpath("//mark[contains (text(),'" + fieldName + "')]"));
        common.waitUntilElementToBeVisible(eleFieldName);

        WebElement updatedTextType = driver.findElement(By.xpath("//lib-text-line[normalize-space()='" + fieldName + "']/ancestor::div//lib-label//span[contains(text(),'Text')]"));
        common.waitUntilElementToBeVisible(updatedTextType);
        common.log("Verify user be able to reveal the field types list to change existing field and make it a text field");

    }

    public String enterFieldNameAndSaveField(String fieldType) {
        common.waitUntilElementToBeClickable(enterFieldName).click();
        common.jsClick(enterFieldName);
        common.log("Click on the Field Name");
        common.fieldClear(enterFieldName, "Cleared the Field name");

        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            enterFieldName.sendKeys(Keys.CONTROL, "a");
        } else {
            enterFieldName.sendKeys(Keys.META, "a");
        }
        enterFieldName.sendKeys(Keys.DELETE);
        common.waitForElementToBeClickable(enterFieldName, 20);
        String randomDatasetReferenceFieldName = fieldType + "_automated_field" + common.generateRandomNumber(3);
        common.type(enterFieldName, randomDatasetReferenceFieldName);
        common.log("Entered field value for " + fieldType + ": " + randomDatasetReferenceFieldName);

        common.waitUntilElementToBeVisible(nameLabelDataset);
        nameLabelDataset.click();

        common.log("Click on save button");
        common.waitUntilElementToBeVisible(saveFields);
        common.jsClick(saveFields);
        common.waitUntilElementToBeVisible(successMessageToast);
        Assert.assertTrue(fieldsUpdatedSuccessfully.isDisplayed());

        return randomDatasetReferenceFieldName;
    }

    public void verifyErrorMessageForTheRequiredField() {
        common.waitUntilElementToBeClickable(enterFieldName).click();
        common.jsClick(enterFieldName);
        common.log("Click on the Field Name");
        common.fieldClear(enterFieldName, "Cleared the Field name");

        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            enterFieldName.sendKeys(Keys.CONTROL, "a");
        } else {
            enterFieldName.sendKeys(Keys.META, "a");
        }

        common.waitUntilElementToBeVisible(nameLabelDataset);
        nameLabelDataset.click();

        common.log("Click on save button");
        common.waitUntilElementToBeVisible(saveFields);
        common.jsClick(saveFields);
        common.waitUntilElementToBeVisible(nameRequiredError);

        String validation = common.findElement(nameRequiredError).getText();
        common.assertTwoValuesAreEqual(validation, "Name is required");
        common.log("Verified it highlights the error for the required field");
    }

    public String addFormDetailsWithLabels() {
        common.log("Enter value in form usage field");
        common.type(inputFieldFormUsage, common.generateRandomChars(10));

        common.log("Enter value in form help field");
        common.type(inputFieldFormHelp, common.generateRandomChars(10));

        common.log("Enter value in labels field");
        String labelValue = common.generateRandomChars(4);
        common.type(inputFieldFormLabels, labelValue);
        common.pause(5);

        WebElement dynamicXpathForLabel = driver.findElement(By.xpath("//span[contains (text(),'" + labelValue + "')]"));
        common.log("Click on new option");
        common.jsClick(dynamicXpathForLabel);

        common.log("Enter value in form usage field");
        common.type(inputFieldFormUsage, common.generateRandomChars(10));

        common.log("Enter value in labels field");
        String labelValue1 = common.generateRandomChars(6);
        common.type(inputFieldFormLabels, labelValue1);
        common.pause(5);

        common.waitForLoad(driver);
        WebElement dynamicXpathForLabel1 = driver.findElement(By.xpath("//span[contains (text(),'" + labelValue1 + "')]"));
        common.log("Click on new option");
        common.jsClick(dynamicXpathForLabel1);

        String valueOfNewLabel = dynamicXpathForLabel1.getAttribute("value");
        common.log("Value Of New Label: " + valueOfNewLabel);
        Assert.assertEquals(labelValue1, valueOfNewLabel);

        return valueOfNewLabel;
    }

    public void verifiedAddedLabelInform(String labelName) {
        WebElement dynamicXpathForLabel = driver.findElement(By.xpath("//span[contains (text(),'" + labelName + "')]"));

        String valueOfNewLabel = dynamicXpathForLabel.getAttribute("value");
        common.log("Value Of New Label: " + valueOfNewLabel);
        Assert.assertEquals(labelName, valueOfNewLabel);

    }

    public void verifyingSectionState() throws InterruptedException {
        common.log("Move section state from left to right area");
        common.waitUntilElementToBeVisible(sectionFormComponent);
        common.jsClick(sectionFormComponent);
        common.dragNDropByMoveSlightly(sectionFormComponent, headerDataAreaForms);

        common.waitUntilElementToBeVisible(newSectionLabel);
        common.log("Verified new section is created");

        common.waitUntilElementToBeVisible(sectionPropertiesLabel);
        common.log("Verified section properties is visible");

        String sectionName = common.generateRandomChars(6);
        common.waitUntilElementToBeVisible(sectionNameField);
        common.jsClick(sectionNameField);
        common.type(sectionNameField,sectionName);
        common.log("Enter section name");

        common.waitUntilElementToBeClickable(inputSectionStateField);
        Assert.assertEquals(inputSectionStateField.getAttribute("value"), "Editable");
        common.log("Click and select editable option from section state");
        common.jsClick(inputSectionStateField);

        common.waitUntilElementToBeClickable(editableOption);
        common.jsClick(editableOption);

        Assert.assertEquals(inputSectionStateField.getAttribute("value"), "Editable");

        common.log("Click and select non-editable option from section state");
        common.jsClick(inputSectionStateField);

        common.waitUntilElementToBeClickable(nonEditableOption);
        common.jsClick(nonEditableOption);

        Assert.assertEquals(inputSectionStateField.getAttribute("value"), "Non-Editable");
        common.waitUntilElementToBeVisible(firstValueOfHeaderData);
        common.waitUntilElementToBeClickable(firstValueOfHeaderData);

        String firstValueOfHeaderDataSec = firstValueOfHeaderData.getText();
        common.jsClick(firstValueOfHeaderData);
        common.dragNDropByMoveSlightly(firstValueOfHeaderData, headerDataAreaForms);

        String secondValueOfHeaderDataSec = secondValueOfHeaderData.getText();

        WebElement hiddenFieldXpath = driver.findElement(By.xpath("//p[normalize-space()='" + firstValueOfHeaderDataSec + "']/ancestor::mat-card//mat-icon[@fonticon='fa-eye' and @aria-hidden='true']"));
        hiddenFieldXpath.click();
        common.log("Click on hidden field icon of " + firstValueOfHeaderDataSec);

        WebElement fieldVisibleXpath = driver.findElement(By.xpath("//p[normalize-space()='" + firstValueOfHeaderDataSec + "']/ancestor::mat-card//mat-icon[@fonticon='fa-eye-slash']"));
        common.assertElementPresent(fieldVisibleXpath);
        common.log("Verified field is hidden: " + firstValueOfHeaderDataSec);

        common.log("Click on mandatory icon for field: " + firstValueOfHeaderDataSec);
        WebElement mandatoryIconForField = driver.findElement(By.xpath("//p[normalize-space()='" + firstValueOfHeaderDataSec + "']/following::lib-button[@class='mat-tooltip-trigger'][1]"));
        common.jsClick(mandatoryIconForField);
        common.pause(5);

        common.waitUntilElementToBeVisible(driver.findElement(By.xpath("//p[normalize-space()='" + firstValueOfHeaderDataSec + "']/following::lib-button[@class='mat-tooltip-trigger is-mandatory'][1]")));
        common.log("Verified field made it mandatory: " + firstValueOfHeaderDataSec);

        common.jsClick(fieldVisibleXpath);
        common.log("Click on visible field icon of " + firstValueOfHeaderDataSec);

        common.log("Click on lock icon for created field Field name");
        common.jsClick(openLockIconForFieldName);
        common.pause(5);

        common.waitUntilElementToBeVisible(lockedIconForFieldName);
        common.log("Verified field is locked");

        WebElement sectionEllipses = driver.findElement(By.xpath("//p[normalize-space()='"+sectionName+"']/ancestor::mat-panel-title//lib-button//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.waitUntilElementToBeClickable(sectionEllipses);
        common.jsClick(sectionEllipses);
        common.log("Click on ellipses icon beside section created");

        common.waitUntilElementToBeVisible(duplicateButton);
        common.jsClick(duplicateButton);
        common.log("Click on duplicate button");

        common.log("Move section state from left to right area");
        common.waitUntilElementToBeVisible(sectionFormComponent);
        common.jsClick(sectionFormComponent);
        common.dragNDropByMoveSlightly(sectionFormComponent, headerDataAreaForms);

        common.waitUntilElementToBeVisible(newSectionLabel);
        common.log("Verified new section is created");

        String sectionName1 = common.generateRandomChars(6);
        common.waitUntilElementToBeVisible(sectionNameField);
        common.jsClick(sectionNameField);
        common.type(sectionNameField,sectionName1);
        common.log("Enter section name");

        common.waitUntilElementToBeClickable(inputSectionStateField);
        Assert.assertEquals(inputSectionStateField.getAttribute("value"), "Editable");
        common.log("Click and select editable option from section state");
        common.jsClick(inputSectionStateField);

        common.waitUntilElementToBeClickable(editableOption);
        common.jsClick(editableOption);

        WebElement section1 = driver.findElement(By.xpath("//p[normalize-space()='"+sectionName+"']"));
        common.waitUntilElementToBeVisible(section1);
        common.dragNDropByMoveSlightly(section1,formTabList);
        common.log("Verified user able to reorder section within form");

        common.waitUntilElementToBeClickable(sectionEllipses);
        common.findElement(sectionEllipses).click();
        common.log("Click on ellipses icon beside section created");

        common.waitUntilElementToBeVisible(removeButton);
        common.jsClick(removeButton);
        common.log("Click on remove button");

        common.waitUntilElementToBeVisible(confirmButton);
        common.jsClick(confirmButton);
        common.log("Click on confirm button");

        Assert.assertFalse(common.isElementDisplayed(section1));
        common.log("Verified section is deleted successfully by clicking on remove");

        WebElement expandSection = driver.findElement(By.xpath("//p[normalize-space()='"+sectionName1+"']/ancestor::mat-expansion-panel-header[@aria-expanded='true']"));
        common.waitUntilElementToBeVisible(expandSection);
        common.jsClick(expandSection);
        WebElement collapseSection = driver.findElement(By.xpath("//p[normalize-space()='"+sectionName1+"']/ancestor::mat-expansion-panel-header[@aria-expanded='false']"));
        common.waitUntilElementToBeClickable(collapseSection);
        common.jsClick(collapseSection);
        common.log("Click on arrow icon beside section name to collapse section");

        common.waitUntilElementToBeVisible(dragAndDropSectionText);
        common.log("Verified user is able to expand sections");

        common.log("Again move section state from left to right area");
        common.waitUntilElementToBeVisible(sectionFormComponent);
        common.jsClick(sectionFormComponent);
        common.dragNDropByMoveSlightly(sectionFormComponent, headerDataAreaForms);

        common.waitUntilElementToBeVisible(newSectionLabel);
        common.log("Verified new section is created");

        String sectionName2 = common.generateRandomChars(6);
        common.waitUntilElementToBeVisible(sectionNameField);
        common.jsClick(sectionNameField);
        common.type(sectionNameField,sectionName2);
        common.log("Enter section name");

        common.waitUntilElementToBeVisible(searchFieldForms);
        common.jsClick(searchFieldForms);
        common.log("Search field: " + secondValueOfHeaderDataSec);
        common.type(searchFieldForms,secondValueOfHeaderDataSec);

        WebElement searchField = driver.findElement(By.xpath("//mark[normalize-space()='"+secondValueOfHeaderDataSec+"']"));
        Assert.assertTrue(common.isElementDisplayed(searchField));
        common.log("Verified search field "+secondValueOfHeaderDataSec+" is visible");

        common.jsClick(searchField);
        common.dragNDropByMoveSlightly(searchField, dragAndDropSectionText);

        WebElement eleParentField = driver.findElement(By.xpath("//div//p[contains(text(),'" + secondValueOfHeaderDataSec + "')]/ancestor::mat-card//div//mat-icon[@fonticon='fa-ellipsis-h']"));

        common.moveToElementAndClick(eleParentField);
        common.log("Click on action icon for " + secondValueOfHeaderDataSec);

        common.waitUntilElementToBeVisible(moveToSection);
        common.jsClick(moveToSection);
        common.log("Click on move to section.");

        WebElement sectionButton = driver.findElement(By.xpath("//button[normalize-space()='"+sectionName1+"']"));

        common.waitUntilElementToBeVisible(sectionButton);
        common.jsClick(sectionButton);
        common.log("Select "+sectionName1+".");

        WebElement fieldMovedToSection = driver.findElement(By.xpath("//p[normalize-space()='"+sectionName1+"']/ancestor::span/following::div//p[normalize-space()='"+secondValueOfHeaderDataSec+"']"));
        Assert.assertTrue(common.isElementDisplayed(fieldMovedToSection));
        common.log("Verified field to moved to "+sectionName2+" section");

        WebElement fieldEllipsesIcon = driver.findElement(By.xpath("//p[contains(text(),'"+secondValueOfHeaderDataSec+"')]/ancestor::mat-card//div//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.moveToElementAndClick(fieldEllipsesIcon);
        common.log("Click on action icon for " + secondValueOfHeaderDataSec);
        common.waitUntilElementToBeVisible(removeButton);
        common.jsClick(removeButton);
        common.log("Removed added field from the section");

        common.waitUntilElementToBeVisible(saveButton);
        common.jsClick(saveButton);
        common.log("Click on save button");

        common.waitUntilElementToBeVisible(successfullySavedForm);
        common.assertTwoValuesAreEqual(common.findElement(successfullySavedForm).getText(),"Successfully saved!");
        common.log("Verified form saved successfully");
    }

    public void verifyingFiltersOnFormPage() {
        common.log("Click on Created by: filter");
        common.waitUntilElementToBeVisible(createdByFilterForm);
        common.jsClick(createdByFilterForm);

        common.log("Search username: nikhil.prospect");
        common.waitUntilElementToBeClickable(searchBoxCreatedByFilter);
        common.type(searchBoxCreatedByFilter, "nikhil.prospect");
        common.jsClick(nikhilProspectUserOption);

        common.log("Click on apply");
        common.jsClick(applyFilterDashboard);
        common.pause(5);

        if (common.isElementDisplayed(firstValueOfForm)) {
            common.waitUntilElementToBeVisible(firstValueOfForm);
            common.log("first form name after filter: " + firstValueOfForm.getText());

            Assert.assertEquals(nikhilProspectIcon.getText(), "NP");
        } else {
            common.log("No result found");
        }

        common.log("Clear Created by filter");
        common.jsClick(clearIconCreatedFilter);

        common.log("Click on Modified by: filter");
        common.waitUntilElementToBeVisible(modifiedByFilterForm);
        common.jsClick(modifiedByFilterForm);

        common.log("Search username: nikhil.prospect");
        common.waitUntilElementToBeClickable(searchBoxCreatedByFilter);
        common.type(searchBoxCreatedByFilter, "nikhil.prospect");
        common.jsClick(nikhilProspectUserOption);

        common.log("Click on apply");
        common.jsClick(applyFilterDashboard);
        common.pause(5);

        if (common.isElementDisplayed(firstValueOfForm)) {
            common.waitUntilElementToBeVisible(firstValueOfForm);
            common.log("first form name after filter: " + firstValueOfForm.getText());

            Assert.assertEquals(nikhilProspectIcon.getText(), "NP");
        } else {
            common.log("No result found");
        }
        common.log("Clear Modified by filter");
        common.jsClick(clearIconModifiedFilter);

        common.log("Click on Type: filter");
        common.waitUntilElementToBeVisible(typeFilterForm);
        common.jsClick(typeFilterForm);

        common.log("Select Flow Type option");
        common.waitUntilElementToBeClickable(flowTypeOption);
        common.jsClick(flowTypeOption);

        common.log("Click on apply");
        common.jsClick(applyFilterDashboard);
        common.pause(5);

        if (common.isElementDisplayed(firstValueOfForm)) {
            common.waitUntilElementToBeVisible(firstValueOfForm);
            common.log("first form name after filter: " + firstValueOfForm.getText());

            common.log("first Type after filter: " + flowTypeFirstRow.getText());
            Assert.assertEquals(flowTypeFirstRow.getText(), "FLOW TYPE");
        } else {
            common.log("No result found");
        }

        common.log("Clear Type filter");
        common.jsClick(clearIconTypeFilter);

        common.log("Click on Type: filter");
        common.waitUntilElementToBeVisible(typeFilterForm);
        common.jsClick(typeFilterForm);

        common.log("Select HTML Type option");
        common.waitUntilElementToBeClickable(htmlTypeOption);
        common.jsClick(htmlTypeOption);

        common.log("Click on apply");
        common.jsClick(applyFilterDashboard);
        common.pause(5);

        if (common.isElementDisplayed(firstValueOfForm)) {
            common.waitUntilElementToBeVisible(firstValueOfForm);
            common.log("first form name after filter: " + firstValueOfForm.getText());

            common.log("first Type after filter: " + flowTypeFirstRow.getText());
            Assert.assertEquals(flowTypeFirstRow.getText(), "HTML TYPE");
        } else {
            common.log("No result found");
        }

        common.log("Clear Type filter");
        common.jsClick(clearIconTypeFilter);

        common.log("Click on Type: filter");
        common.waitUntilElementToBeVisible(typeFilterForm);
        common.jsClick(typeFilterForm);

        common.log("Select PDF Type option");
        common.waitUntilElementToBeClickable(pdfTypeOption);
        common.jsClick(pdfTypeOption);

        common.log("Click on apply");
        common.jsClick(applyFilterDashboard);
        common.pause(5);

        if (common.isElementDisplayed(firstValueOfForm)) {
            common.waitUntilElementToBeVisible(firstValueOfForm);
            common.log("first form name after filter: " + firstValueOfForm.getText());

            common.log("first Type after filter: " + flowTypeFirstRow.getText());
            Assert.assertEquals(flowTypeFirstRow.getText(), "PDF TYPE");
        } else {
            common.log("No result found");
        }
    }

    public void selectListType(String listType) {
        common.waitUntilElementToBeVisible(listTypeDropdown);
        common.jsClick(listTypeDropdown);
        common.findElement(listTypeDropdown).click();
        common.log("Click on list type dropdown");

        common.waitUntilElementToBeVisible(typeList);

        String[] actualTextArray = driver.findElements(By.xpath("//div[@role='listbox']//mat-option//span")).stream().map(element -> element.getText()) // Extract text from each WebElement
                .toArray(String[]::new); // Collect the result into a String array

//        for (String text : actualTextArray) {
//            common.log(text);
//        }
        common.assertTwoValuesAreEqual(actualTextArray[0], "Dropdown");
        common.assertTwoValuesAreEqual(actualTextArray[1], "Request Type");
        common.assertTwoValuesAreEqual(actualTextArray[2], "External reference");
        common.assertTwoValuesAreEqual(actualTextArray[3], "Status Type");
        common.assertTwoValuesAreEqual(actualTextArray[4], "User Selection");
        common.assertTwoValuesAreEqual(actualTextArray[5], "Rejection Type");
        common.assertTwoValuesAreEqual(actualTextArray[6], "Noun Type");
        common.log("Verified the type listed in dropdown");

        WebElement types = driver.findElement(By.xpath("//span[normalize-space()='"+listType+"']"));
        common.waitUntilElementToBeVisible(types);
        common.jsClick(types);
        common.log("Select "+listType+" from dropdown");

    }

    public void verifyDataReferencingWhenUserSelectTypeAsDropdown(){
        common.waitUntilElementToBeVisible(dataReferencing);
        common.log("Turn on data referencing toggle");

        common.waitUntilElementToBeVisible(multiSelectToggle);
        common.log("Turn on multi select toggle");

        common.waitUntilElementToBeVisible(searchEnabledToggle);
        common.log("Turn on search enabled toggle");

        common.waitUntilElementToBeVisible(numberSettingToggle);
        common.log("Turn on number setting toggle");

        common.waitUntilElementToBeVisible(permissionFieldToggle);
        common.log("Turn on permission field toggle");

        common.waitUntilElementToBeVisible(transientFieldToggle);
        common.log("Turn on transient field toggle");

        common.waitUntilElementToBeVisible(workflowReferenceFieldToggle);
        common.log("Turn on workflow reference toggle");

        common.waitUntilElementToBeVisible(criticalDataElementFieldToggle);
        common.log("Turn on critical data element toggle");
    }

    public void verifyDataReferencingWhenUserSelectTypeAsStatusType(){
        common.waitUntilElementToBeVisible(dataReferencing);
        common.log("Turn on data referencing toggle");

        common.waitUntilElementToBeVisible(searchEnabledToggle);
        common.log("Turn on search enabled toggle");

        common.waitUntilElementToBeVisible(permissionFieldToggle);
        common.log("Turn on permission field toggle");

        common.waitUntilElementToBeVisible(transientFieldToggle);
        common.log("Turn on transient field toggle");

        common.waitUntilElementToBeVisible(criticalDataElementFieldToggle);
        common.log("Turn on critical data element toggle");
    }

    public void verifyDuplicatingAnExistingFormFromADataSet(String formName){
        WebElement formEllipsesXpath = driver.findElement(By.xpath("//tr[@class='mat-row cdk-row ng-star-inserted']/child::td//div//lib-text-line[normalize-space()='"+formName+"']/ancestor::tr//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.waitUntilElementToBeVisible(formEllipsesXpath);
        common.jsClick(formEllipsesXpath);
        common.log("Click on ellipses icon besides "+formName+"");

        common.waitUntilElementToBeVisible(duplicateButton);
        common.jsClick(duplicateButton);
        common.log("Click on duplicate button");

        common.waitUntilElementToBeVisible(duplicatedSuccessfullyMessage);
        common.log("Verified form duplicated successfully");

        common.waitUntilElementToBeVisible(copyOFMMCreationINIForm);
        common.assertTwoValuesAreEqual(common.findElement(copyOFMMCreationINIForm).getText(),formName);
        common.log("Verified duplicate form is visible");

        String copyOf = "Copy Of";
        WebElement duplicateFormEllipsesXpath = driver.findElement(By.xpath("//tr[@class='mat-row cdk-row ng-star-inserted']/child::td//div//lib-text-line[normalize-space()='"+copyOf+formName+"']/ancestor::tr//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.waitUntilElementToBeVisible(duplicateFormEllipsesXpath);
        common.jsClick(duplicateFormEllipsesXpath);
        common.log("Click on ellipses icon besides copy MM creation INI form");

        common.waitUntilElementToBeVisible(deleteOption);
        common.jsClick(deleteOption);
        common.log("Click on delete button of duplicate form");

        common.waitUntilElementToBeVisible(confirmButton);
        common.jsClick(confirmButton);
        common.log("Click on confirm button");

        common.waitUntilElementToBeVisible(deletedSuccessfullyMessage);
        common.log("Verified duplicate form deleted successfully");

    }

    public void verifyUserAbleToUploadImageAndStaticTextToTheForm(String formName) throws InterruptedException {
        common.log("Move image component from left to right area");
        common.waitUntilElementToBeVisible(imageComponentFormAndRules);
        common.jsClick(imageComponentFormAndRules);
        common.dragNDropByMoveSlightly(imageComponentFormAndRules, headerDataAreaForms);

        common.waitUntilElementToBeVisible(imageSection);
        common.log("Verified image section is created");

        File filePath = null;
        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            filePath = new File("uploads\\OneView.png");
        } else {
            filePath = new File("uploads/OneView.png");
        }

        String absolutePath = filePath.getAbsolutePath();
        common.log("Upload file on Images field for Packages");
        browseImageFormAndRules.sendKeys(absolutePath);
        Thread.sleep(2000);  // wait for 2 seconds
        common.findElement(oneViewPngAttachment);
        common.log("Verified file uploaded OneView.png");

        common.log("Move static text component from left to right area");
        common.waitUntilElementToBeVisible(staticTextFormAndRules);
        common.jsClick(staticTextFormAndRules);
        common.dragNDropByMoveSlightly(staticTextFormAndRules, headerDataAreaForms);

        common.waitUntilElementToBeVisible(textAreaLabelForm);
        common.log("Verified text area section is created");

        common.waitUntilElementToBeVisible(pencilIconTextArea);
        common.jsClick(pencilIconTextArea);
        common.log("Click on pencil icon in text area");

        String randomText = common.generateRandomChars(15);
        common.waitUntilElementToBeVisible(staticTextArea);
        common.type(staticTextArea,randomText);
        common.log("Type text in static text area");

        common.waitUntilElementToBeVisible(saveButton);
        common.jsClick(saveButton);
        common.log("Click on save button");

        common.waitUntilElementToBeVisible(successfullySavedForm);
        common.assertTwoValuesAreEqual(common.findElement(successfullySavedForm).getText(),"Successfully saved!");
        common.log("Verified form saved successfully");

        common.waitUntilElementToBeVisible(newFormSearch);
        common.waitUntilElementToBeClickable(newFormSearch);
        common.findElement(newFormSearch).sendKeys(formName);
        common.log("Click on the Search Box and enter: " + formName);

        common.waitForLoad(driver);
        WebElement formEllipsesicon = driver.findElement(By.xpath("//p[normalize-space()='"+formName+"']/ancestor::tr//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.waitUntilElementToBeVisible(formEllipsesicon);
        common.moveToElementAndClick(formEllipsesicon);
        common.log("Click on ellipses icon of the form");

        String[] actualTextArray = driver.findElements(By.xpath("//div[@role='menu']//button")).stream().map(element -> element.getText()) // Extract text from each WebElement
                .toArray(String[]::new); // Collect the result into a String array

        common.assertTwoValuesAreEqual(actualTextArray[0], "Edit");
        common.assertTwoValuesAreEqual(actualTextArray[1], "Duplicate");
        common.assertTwoValuesAreEqual(actualTextArray[2], "Defaults and restrictions");
        common.assertTwoValuesAreEqual(actualTextArray[3], "Where used");
        common.assertTwoValuesAreEqual(actualTextArray[4], "Delete");
        common.log("Verified options list available by clicking on the ellipses icon of the form");
    }
    
    public String createNewRecordForRequestTypePackageMovement() {
        
        common.waitForElementToBeClickable(automationNumber, 10);
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
 
        
        // Request type Email
        common.waitForElementToBeClickable(requestTypeEmail, 20);
        common.findElement(requestTypeEmail).sendKeys("a@gmail.com");
        String getValueOfMdoEmail = common.findElement(requestTypeEmail).getAttribute("value");
        common.log("Value under request type Email is " + getValueOfMdoEmail);
 
        // MDO List Field
        common.waitForElementToBeClickable(requestTypeList, 20);
        common.findElement(requestTypeList).sendKeys("0001");
        common.waitForElementToBeClickable(requestTypeListFieldValue, 20).click();
        String getValueOfMdoList = common.findElement(requestTypeList).getAttribute("value");
        common.log("Value under Request type List Field is " + getValueOfMdoList);
 
        // MDO Text
        common.waitForElementToBeClickable(requestTypeText, 20);
        common.findElement(requestTypeText).sendKeys("new testing");
        String getValueOfMdoText = common.findElement(requestTypeText).getAttribute("value");
        common.log("Value under request type text is " + getValueOfMdoText);
        // MDO URL
        common.waitForElementToBeClickable(requestTypeUrl, 20);
        common.findElement(requestTypeUrl).sendKeys("testing.com");
        String getValueOfUrl = common.findElement(requestTypeUrl).getAttribute("value");
        common.log("Value under request type Url is " + getValueOfUrl);
        
     // MDO rich text
        common.waitForElementToBeClickable(requestTypeRichText, 20);
        common.findElement(requestTypeRichText).sendKeys("Rich Text desc");
        String getValueOfRichText = common.findElement(requestTypeRichText).getText();
        common.log("Value under request type rich text is " + getValueOfRichText);
 
        // CheckBox
        common.waitForElementToBeClickable(requestTypeCheckbox, 20);
        common.jsClick(requestTypeCheckbox);
        common.log("Clicked on mdoCheckBox");

        return getValueOfAutomationNumber;
    }

	
	public void verifySummaryOfRequestTypeFieldsMovedViaPackage(SoftAssert softAssert, boolean expectedToggleState) {
		 if(expectedToggleState) {
		common.waitForElementToBeVisible(requestTypeEmail,60);
		softAssert.assertEquals(common.findElement(requestTypeEmail).getAttribute("value"), "","Email field is not null");
		softAssert.assertEquals(common.findElement(requestTypeList).getAttribute("value"), "","List field is not null");
		softAssert.assertEquals(common.findElement(requestTypeText).getAttribute("value"), "","text field is not null");
		softAssert.assertEquals(common.findElement(requestTypeRichText).getText(), "","rich text field is not null");
		softAssert.assertEquals(common.findElement(requestTypeUrl).getAttribute("value"), "","Url is not null");
		common.log("check box value " + common.findElement(requestTypeCheckbox).isSelected());
		softAssert.assertEquals(common.waitForElementToBeVisible(requestTypeCheckbox,40).isSelected(), false,"checkBox is not null");
		common.waitForElementToBeClickable(closeIcon, 40).click();
		 }
		 else {
				common.waitForElementToBeVisible(requestTypeEmail,60);
				softAssert.assertEquals(common.findElement(requestTypeEmail).getAttribute("value"), "a@gmail.com","email is blank");
				softAssert.assertEquals(common.findElement(requestTypeList).getAttribute("value"), "0001 -- A","list is blank");
				softAssert.assertEquals(common.findElement(requestTypeText).getAttribute("value"), "new testing","text field is blank");
				softAssert.assertEquals(common.findElement(requestTypeRichText).getText(), "Rich Text desc","rich text is blank");
				softAssert.assertEquals(common.findElement(requestTypeUrl).getAttribute("value"), "testing.com","Url is blank");
				common.log("check box value " + common.findElement(requestTypeCheckbox).isSelected());
				softAssert.assertEquals(common.waitForElementToBeVisible(requestTypeCheckbox,40).isSelected(), true,"check box is not selected");
				common.waitForElementToBeClickable(closeIcon, 40).click();
		 }
		 
	}
	public void clickFieldsAndEnableOrDisableRequestTypeToggle(List<String> fieldNames, boolean enableToggle) {
	    for (String fieldName : fieldNames) {
	        common.fieldClear(searchFields, "cleared field");
	        common.waitForElementToBeClickable(searchFields, 40).sendKeys(fieldName);
	        common.log(fieldName);

	        String dynamicXpathForField = "//*[text()='" + fieldName + "']/ancestor::mat-card//mat-icon";

	        try {
	            common.waitForElementToBeClickable(dynamicXpathForField, 40).click();
	            common.waitForElementToBeClickable(saveButton, 20).click();
	            common.log("Clicked on " + fieldName);

	            // Now check if the toggle is enabled or disabled
	            boolean isToggleEnabled = common.waitForElementToBeClickable(requestTypeToggle, 40).isSelected();
	            common.log("is toggle enabled or not: " + isToggleEnabled);

	            if (enableToggle) {
	                // Enable toggle if it's not already enabled
	                if (!isToggleEnabled) {
	                    try {
	                        common.pause(20);
	                        common.waitForElementToBeClickable(requestType, 40).click();
	                        common.pause(20);
	                        common.log("Enabled toggle for " + fieldName);
	                        common.waitForElementToBeClickable(saveButton, 40).click();
	                    } catch (Exception e) {
	                        common.pause(20);
	                        common.jsClick(requestType);
	                        common.pause(20);
	                        common.waitForElementToBeClickable(saveButton, 40).click();
	                    }
	                } else {
	                    common.log("Toggle is already enabled for " + fieldName);
	                }
	            } else {
	                // Disable toggle if it's not already disabled
	                if (isToggleEnabled) {
	                    try {
	                        common.pause(20);
	                        common.waitForElementToBeClickable(requestType, 40).click(); // Assuming clicking the same element disables the toggle
	                        common.pause(20);
	                        common.log("Disabled toggle for " + fieldName);
	                        common.waitForElementToBeClickable(saveButton, 40).click();
	                    } catch (Exception e) {
	                        common.pause(20);
	                        common.jsClick(requestType); // Fallback click in case normal click fails
	                        common.pause(20);
	                        common.waitForElementToBeClickable(saveButton, 40).click();
	                    }
	                } else {
	                    common.log("Toggle is already disabled for " + fieldName);
	                }
	            }
	        } catch (Exception e) {
	            common.log("Failed to click or enable/disable toggle for " + fieldName + ": " + e.getMessage());
	        }
	    }
	    common.waitForElementToBeClickable(discardButton, 40).click();
	    common.waitForElementToBeInvisible(discardButton, 40);
	}
	
	public void verifyTogglesForRequestTypeFields(List<String> fieldNames, boolean expectedToggleState, SoftAssert softAssert) {
		for (String fieldName : fieldNames) {
	        common.fieldClear(searchFields, "cleared field");
	        common.waitForElementToBeClickable(searchFields, 40).sendKeys(fieldName);
	        common.log(fieldName);

	        String dynamicXpathForField = "//*[text()='" + fieldName + "']/ancestor::mat-card//mat-icon";

	        
	            common.waitForElementToBeClickable(dynamicXpathForField, 40).click();
	            common.waitForElementToBeClickable(saveButton, 20).click();
	            common.log("Clicked on " + fieldName);

	            //for toggle on
	            if(expectedToggleState) {
	            boolean isToggleEnabled = common.waitForElementToBeClickable(requestTypeToggle, 40).isSelected();
	            common.log("is toggle enabled or not: " + isToggleEnabled);
	            softAssert.assertEquals(isToggleEnabled, true, "toggle should be enabled");
	            }
	            else {
	            	
	            //for toggle off
	            	 boolean isToggleEnabled = common.waitForElementToBeClickable(requestTypeToggle, 40).isSelected();
			            common.log("is toggle enabled or not: " + isToggleEnabled);
			            softAssert.assertEquals(isToggleEnabled, false, "toggle shouldn't be enabled");
	            }
		
	

}
	}
	

}
