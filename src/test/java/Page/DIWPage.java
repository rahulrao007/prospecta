package Page;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;


import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class DIWPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    CreationOfParentWithChild creationOfParentWithChild;

    public DIWPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();

    }

    public void navigateToNewSchema(SoftAssert softAssert, String datasetName) throws IOException {
        common.log("Click on Diw Header");
        common.waitUntilElementToBeVisible(diw);
        common.waitUntilElementToBeClickable(diw);
        common.jsClick(diw);

        if (!checkData.isDisplayed()) {
            common.findElementBy(diw, "Click on DIW tab again").click();
        }

        common.log("click on checkdata");
        common.waitUntilElementToBeVisible(checkData);
        common.jsClick(checkData);

        common.log("enter the dataset name i.e material master");
        common.findElement(searchModule).sendKeys(datasetName);

        common.log("hover on Material master dataset");
        Actions a = new Actions(driver);

        WebElement dynamicDatasetOption = driver.findElement(By.xpath("//button[normalize-space()='"+datasetName+"']"));
        a.moveToElement(dynamicDatasetOption).perform();

    }

    public void defineDatascopeForExternalValidationSchema(SoftAssert softAssert) throws IOException {
        common.log("clear schema name");
        common.fieldClear(schemaName, "clear new schema name");
        common.log("enter schema name");
        common.findElement(schemaName).sendKeys("Ext_Val" + common.generateRandomNumber(3));
        common.log("click on datascope dropdown field");
        common.waitUntilElementToBeVisible(selectDataScope).click();
        common.log("click on new datascope");
        common.waitUntilElementToBeVisible(newDataScope);
        common.findElement(newDataScope).click();
        common.log("enter Datascope Name");
        common.waitUntilElementToBeClickable(enterDataScopeName).sendKeys("test");
        common.log("apply search filter as status");
        common.waitUntilElementToBeVisible(searchFilterDS).sendKeys("Status");
        common.log("click on status filter");
        common.waitUntilElementToBeClickable(statusFilterDS).click();
        common.log("click on field values from dropdown");
        common.waitUntilElementToBeVisible(typeToSearch).click();
        common.log("check the System value for status filter");
        common.waitUntilElementToBeVisible(systemCheckBox);
        common.jsClick(systemCheckBox);
        common.jsClick(typeToSearch);
        common.log("click on cross icon of the search filter");
        common.waitUntilElementToBeVisible(crossIconSearchFilterDS);
        common.jsClick(crossIconSearchFilterDS);

        common.log("apply automation number filter");
        common.waitUntilElementToBeClickable(searchFilterDS).sendKeys("Automation number");
        common.waitUntilElementToBeClickable(automationNumberInDatascope).click();
        common.fieldClear(OperatorsField, "clear equal op");
        common.waitUntilElementToBeClickable(endWithOperator).click();
        common.log("enter the value for automation number");
        common.waitUntilElementToBeVisible(valueFieldInDIWDatascope).sendKeys("20");
        common.findElement(valueFieldInDIWDatascope).sendKeys(Keys.ENTER);
        common.jsClick(crossIconSearchFilterDS);

        common.log("apply mrp controller filter");
        common.waitUntilElementToBeClickable(searchFilterDS).sendKeys("MRP Controller");
        common.waitUntilElementToBeClickable(plantDataFilter).click();
        common.moveToElement(saveButton);
        common.waitUntilElementToBeClickable(mrpControllerFilter).click();
        common.waitUntilElementToBeClickable(typeToSearch).sendKeys("JOHN SMITH");
        common.waitUntilElementToBeClickable(johnSmithForMrpController).click();

        common.log("click on save button");
        common.jsClick(saveButton);
    }

    public void assignExternalValidationRuletoSchema(SoftAssert softAssert) throws IOException {
        common.log("select business rule");
        common.jsClick(typeRuleNametoAddDropDown);
        common.waitUntilElementToBeClickable(typeRuleNametoAddDropDown).sendKeys("ValidationRuleInDIW");
        common.waitUntilElementToBeClickable(optionDrpDownValidationRuleInDIW).click();

        common.log("set the weightage for business rule");
        common.waitUntilElementToBeClickable(toggleForEqualWeightage).click();
        common.waitUntilElementToBeClickable(toggleForEqualWeightage).click();

        common.dragAndDrop(thresholdSlider, targetField);

        common.log("click on select DataScope");
        common.waitUntilElementToBeVisible(selectDatascope);
        common.jsClick(selectDataScope);

        common.log("select configured Datascope");
        common.waitUntilElementToBeVisible(selectCreatedDataScope);
        common.jsClick(selectCreatedDataScope);

        common.log("click on check data");
        common.waitUntilElementToBeVisible(schemaRunCheckData);
        common.jsClick(schemaRunCheckData);

        common.log("click on running schema under overview");
        common.waitUntilElementToBeClickable(runningSchemaUnderOverview).click();

    }

    public void verifyErrorMessageForExternalValidationSchema(SoftAssert softAssert) {
        common.waitForElementToBeVisible(schemaHeader, 300);
        common.refreshPage();
        common.log("Verify error messages");
        common.waitUntilElementToBeVisible(plantDataInDiw);
        common.waitUntilElementToBeClickable(plantDataInDiw).click();
        common.waitUntilElementToBeVisible(firstRowUnderTab);
        WebElement errorRecord = common.findElement(firstRowUnderTab);

        if (errorRecord != null) {
            List<WebElement> errorRecords = errorRecord.findElements(By.tagName("td"));
            WebElement fifthElement = errorRecords.get(5);
            WebElement sixthElement = errorRecords.get(6);

            String errMsgOnOutputScreenforMaterialType = fifthElement.getText();
            String errMsgOnOutputScreenforMrpController = sixthElement.getText();

            common.log(errMsgOnOutputScreenforMaterialType);
            common.log(errMsgOnOutputScreenforMrpController);

            String expectedErrorMessageOnMaterialType = "Material type must be ERSA";
            String expectedErrMsgOtherCpiErrorMsg = "Field Validation Failed";
            String expectedErrorMessageOnMrpController = "Value must be 01";

            softAssert.assertTrue(errMsgOnOutputScreenforMaterialType.contains(expectedErrorMessageOnMaterialType) || errMsgOnOutputScreenforMaterialType.contains(expectedErrMsgOtherCpiErrorMsg));
            softAssert.assertTrue(errMsgOnOutputScreenforMrpController.contains(expectedErrorMessageOnMrpController) || errMsgOnOutputScreenforMaterialType.contains(expectedErrMsgOtherCpiErrorMsg));
        } else {
            log("No error record found");
        }

    }

    public void deleteSchema() {
        common.log("delete the schema by clicking the ellipsis icon for schema under overview");
        common.waitUntilElementToBeClickable(overviewInDiw).click();
        common.waitUntilElementToBeClickable(ellipsisIconForDiwSchemaUnderOverview).click();

        common.log("delete the schema");
        common.waitUntilElementToBeClickable(deleteSchema).click();
        common.waitUntilElementToBeClickable(confirmButton).click();
    }

    public void clickOnNewSchema() {
        common.log("click on new schema");
        common.waitUntilElementToBeVisible(newSchemaIcon);
        common.findElement(newSchemaIcon).click();
    }

    public void searchSchema(String schemaName) {
        common.log("search schema");
        common.waitForElementToBeClickable(seacrhSchema, 10).sendKeys(schemaName);
        common.waitForElementToBeClickable(driver.findElement(By.xpath("//button[normalize-space()='" + schemaName + "']")), 10).click();
    }

    public void seacrhAndAddBusinessRuleInDIW(String businessRule) {
        common.log("select business rule");
        common.waitForElementToBeClickable(typeRuleNametoAddDropDown, 20);
        common.jsClick(typeRuleNametoAddDropDown);
        common.waitForElementToBeVisible(typeRuleNametoAddDropDown, 20).sendKeys(businessRule);
        common.waitForElementToBeVisible(driver.findElement(By.xpath("//span[normalize-space()='" + businessRule + "']")), 20);
        common.waitForElementToBeClickable(driver.findElement(By.xpath("//span[normalize-space()='" + businessRule + "']")), 20).click();
    }

    public void verifyTheMsgWhenDiffTypesOfRulesAssignedIntheSchema(String msgToBeVerified, SoftAssert softAssert) {
        common.waitForElementToBeVisible(msgWhenDiffTypesOfRulesAssignedinSchema, 20);
        softAssert.assertEquals(common.waitForElementToBeVisible(msgWhenDiffTypesOfRulesAssignedinSchema, 20).getText(), "A rule with a different view cannot be added to a schema!");

    }

    public void removeTheBusinessRuleFromSchema(String rule) {
        common.log("remove business rule from the schema");
        common.waitForElementToBeVisible(driver.findElement(By.xpath("//p[normalize-space()='" + rule + "']//following::mat-icon[@data-mat-icon-name='fa-trash-alt']")), 20);
        common.waitForElementToBeClickable(driver.findElement(By.xpath("//p[normalize-space()='" + rule + "']//following::mat-icon[@data-mat-icon-name='fa-trash-alt']")), 10).click();
        common.waitForElementToBeClickable(confirmButton, 20).click();
    }

    public void verifyTheMsgWhenMoreThanTwoExternalRulesAssignedInTheSchema(String transientMessageToBeVerified, SoftAssert softAssert) {
        common.log("Verify the message when more than two external rules are assigned in the schema");
        softAssert.assertEquals(common.waitForElementToBeVisible(msgWhenMoreThanTwoExternalRulesAssignedInTheSchema, 20).getText(), transientMessageToBeVerified);
    }

    public void verify_The_Business_Rule_Duplicate_Rule_For_Fields_With_Match_Criteria(SoftAssert softAssert, String matchOption,String schemaName1) {

        common.waitUntilElementToBeVisible(schemaName);
        common.jsClick(schemaName);
        common.log("Enter schema name: " + schemaName1);
        common.type(schemaName, schemaName1);

        common.log("Create a new business rule for the schema - Duplicate rule");
        common.waitForElementToBeClickable(typeRuleNametoAddDropDown, 10);
        common.findElement(typeRuleNametoAddDropDown).click();
        common.jsClick(newBusinessRule);

        common.log("Select Duplicate rule");
        common.type(ruleTypeFieldDIW, "Duplicate Rule");
        common.pause(5);
        common.jsClick(duplicateRuleOption);

        common.log("Select Category Completeness");
        common.type(categoryFieldDIW, "Completeness");
        common.pause(5);
        common.jsClick(completenessOption);

        common.log("Enter Rule name: " + schemaName1);
        common.type(ruleNameFieldDIW, schemaName1);
        common.pause(5);

        common.log("Enter field name: Volume unit");
        common.type(fieldsFieldDIW, "Volume unit");
        common.waitUntilElementToBeVisible(volumeUnitOption);
        common.jsClick(volumeUnitOption);

        common.log("Enter field name: ABC indicator");
        common.type(fieldsFieldDIW, "ABC Indicator");
        common.waitUntilElementToBeVisible(abcIndicatorOption);
        common.jsClick(abcIndicatorOption);

        common.log("Delete second added field from list");
        common.jsClick(secondDeleteIconForAddedFieldInRUle);

        common.log("Click on NO on confirmation popup");
        common.waitUntilElementToBeVisible(cancelDelete);
        common.jsClick(cancelDelete);

        common.log("Verify second added field still there");
        common.waitUntilElementToBeVisible(secondDeleteIconForAddedFieldInRUle);

        common.log("Delete second added field from list");
        common.jsClick(secondDeleteIconForAddedFieldInRUle);

        common.log("Click on YES on confirmation popup");
        common.waitUntilElementToBeVisible(confirmDelete);
        common.jsClick(confirmDelete);
        common.pause(5);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ESCAPE);

        common.log("Click on Exact match dropdown");
        common.waitUntilElementToBeVisible(exactMatchDropdown);
        common.jsClick(exactMatchDropdown);
        common.pause(5);

        common.log("Select an option: " + matchOption);
        WebElement dynamicMatchOption = driver.findElement(By.xpath("//button[contains (text(), '" + matchOption + "')]"));
        dynamicMatchOption.click();

        common.log("Duplicate Threshold value sets to be 39%");
//		common.jsClick(sliderDuplicateThresh);

        Point sliderLocationThresh = sliderDuplicateThresh.getLocation();
        int sliderWidthThresh = sliderDuplicateThresh.getSize().getWidth();
        int offsetXThresh = (int) (sliderWidthThresh * 0.4);

        Actions act = new Actions(driver);
        act.clickAndHold(sliderHandleForDuplicateThresh)
                .pause(500)
                .moveByOffset(offsetXThresh, 0)
                .pause(500)
                .release()
                .build()
                .perform();

        common.findElement(warningLevel);
        String str = warningLevel.getText();
        common.log("<b>Value of Warning level : " + str + "</b>");
        common.assertTwoValuesAreEqual(str, "40-100%");
        common.log("Verified Warning level as 40-100%");

        common.jsClick(errorButtonDropdown);
        common.log("Click on Error button dropdown");

        common.log("Select Warning from dropdown");
        common.jsClick(warningOption);

        common.jsClick(warningInput);
        common.log("Enter message: Warning message found");
        common.type(warningInput, "Warning message found");
        common.pause(5);

        common.log("Click on save");
        common.jsClick(saveButtonFilterPopup);
        common.waitUntilElementToBeVisible(SuccessMessage);
        common.findElement(SuccessMessage);
        common.log("Verified Success message");

    }

    public void createTheBusinessRuleDuplicateRuleForFields(SoftAssert softAssert,String matchOption , String schemaName1) {

        common.waitUntilElementToBeVisible(schemaName);
        common.jsClick(schemaName);
        common.log("Enter schema name: " + schemaName1);
        common.type(schemaName, schemaName1);

        common.log("Create a new business rule for the schema - Duplicate rule");
        common.waitForElementToBeClickable(typeRuleNametoAddDropDown, 10);
        common.findElement(typeRuleNametoAddDropDown).click();
        common.jsClick(newBusinessRule);

        common.log("Select Duplicate rule");
        common.type(ruleTypeFieldDIW, "Duplicate Rule");
        common.pause(5);
        common.jsClick(duplicateRuleOption);

        common.log("Select Category Completeness");
        common.type(categoryFieldDIW, "Completeness");
        common.pause(5);
        common.jsClick(completenessOption);

        common.log("Enter Rule name: " + schemaName1);
        common.type(ruleNameFieldDIW, schemaName1);
        common.pause(5);

        common.log("Enter field name: Volume unit");
        common.type(fieldsFieldDIW, "Volume unit");
        common.waitUntilElementToBeVisible(volumeUnitOption);
        common.jsClick(volumeUnitOption);

        common.log("Enter field name: ABC indicator");
        common.type(fieldsFieldDIW, "ABC Indicator");
        common.waitUntilElementToBeVisible(abcIndicatorOption);
        common.jsClick(abcIndicatorOption);

        common.log("Delete second added field from list");
        common.jsClick(secondDeleteIconForAddedFieldInRUle);

        common.log("Click on NO on confirmation popup");
        common.waitUntilElementToBeVisible(cancelDelete);
        common.jsClick(cancelDelete);

        common.log("Verify second added field still there");
        common.waitUntilElementToBeVisible(secondDeleteIconForAddedFieldInRUle);

        common.log("Delete second added field from list");
        common.jsClick(secondDeleteIconForAddedFieldInRUle);

        common.log("Click on YES on confirmation popup");
        common.waitUntilElementToBeVisible(confirmDelete);
        common.jsClick(confirmDelete);
        common.pause(5);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ESCAPE);

        common.log("Click on Exact match dropdown");
        common.waitUntilElementToBeVisible(exactMatchDropdown);
        common.jsClick(exactMatchDropdown);
        common.pause(5);

        common.log("Select an option: " + matchOption);
        WebElement dynamicMatchOption = driver.findElement(By.xpath("//button[contains (text(), '" + matchOption + "')]"));
        dynamicMatchOption.click();

        common.log("Duplicate Threshold value sets to be 39%");
//		common.jsClick(sliderDuplicateThresh);

        Point sliderLocationThresh = sliderDuplicateThresh.getLocation();
        int sliderWidthThresh = sliderDuplicateThresh.getSize().getWidth();
        int offsetXThresh = (int) (sliderWidthThresh * 0.4);

        Actions act = new Actions(driver);
        act.clickAndHold(sliderHandleForDuplicateThresh)
                .pause(500)
                .moveByOffset(offsetXThresh, 0)
                .pause(500)
                .release()
                .build()
                .perform();

        common.findElement(warningLevel);
        String str = warningLevel.getText();
        common.log("<b>Value of Warning level : " + str + "</b>");
        common.assertTwoValuesAreEqual(str, "40-100%");
        common.log("Verified Warning level as 40-100%");

        common.jsClick(errorButtonDropdown);
        common.log("Click on Error button dropdown");

        common.log("Select Warning from dropdown");
        common.jsClick(warningOption);

        common.jsClick(warningInput);
        common.log("Enter message: Warning message found");
        common.type(warningInput, "Warning message found");
        common.pause(5);

        common.log("Click on save");
        common.jsClick(saveButtonFilterPopup);
        common.waitUntilElementToBeVisible(SuccessMessage);
        common.findElement(SuccessMessage);
        common.log("Verified Success message");

    }

    public void verifyTheUserShouldBeAbleToScheduleTheDIWSchema(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(scheduleSchemaIcon);
        common.jsClick(scheduleSchemaIcon);
        common.log("Click on Schedule schema Icon");

        common.waitUntilElementToBeVisible(scheduleSchemaHeading);
        softAssert.assertTrue(scheduleSchemaHeading.isDisplayed(), "Verified header as Schema execution schedule");
        common.log("scheduleSchemaHeading is :" + scheduleSchemaHeading.getText());
        softAssert.assertTrue(dataScopeLabel.isDisplayed(), "Verified Label as Data scope");
        common.log("dataScopeLabel is :" + dataScopeLabel.getText());
        softAssert.assertTrue(repeatLabel.isDisplayed(), "Verified Label as Repeat");
        common.log("repeatLabel is :" + repeatLabel.getText());
        softAssert.assertTrue(everyLabel.isDisplayed(), "Verified Label as Every");
        common.log("everyLabel is :" + everyLabel.getText());
        softAssert.assertTrue(startsOnLabel.isDisplayed(), "Verified Label as Starts on");
        common.log("startsOnLabel is :" + startsOnLabel.getText());
        softAssert.assertTrue(atLabel.isDisplayed(), "Verified Label as At");
        common.log("atLabel is :" + atLabel.getText());
        softAssert.assertTrue(endsLabel.isDisplayed(), "Verified Label as Ends");
        common.log("endsLabel is :" + endsLabel.getText());

        common.isElementNotDisplayed(enabledToggle);
        common.log("Verified By Default toggle is Disabled");

        common.findElement(byDefaultToggle);
        softAssert.assertTrue(byDefaultToggle.isDisplayed(), "Verified By Default toggle is Disabled");
        common.log("byDefaultToggle is :" + byDefaultToggle.getText());

        common.waitUntilElementToBeVisible(scheduleSchemaToggle);
        common.jsClick(scheduleSchemaToggle);
        common.log("Enable the schedule toggle");

        common.findElement(enabledToggle);
        softAssert.assertTrue(enabledToggle.isDisplayed(), "Verified Toggle after toggling is Enabled");
        common.log("Toggle after toggling is :" + enabledToggle.getText());

        softAssert.assertTrue(dataScopeInput.isDisplayed(), "By default value under data scope is Entire data scope");
        common.log("By default value under data scope is :" + dataScopeInput.getAttribute("value"));

        common.waitUntilElementToBeVisible(dataScopeInput).click();
        common.findElement(dataScopeInput).sendKeys(Keys.DOWN);
        common.findElement(dataScopeInput).sendKeys(Keys.ENTER);
        common.log("Click on Data scope input and select Entire data scope");

        common.waitUntilElementToBeVisible(dailyButtonScheduleSchema);
        softAssert.assertTrue(dailyButtonScheduleSchema.isDisplayed(), "Verified Daily schedule button present");
        common.log("dailyButtonScheduleSchema button is :" + dailyButtonScheduleSchema.getText());
        softAssert.assertTrue(weeklyButtonScheduleSchema.isDisplayed(), "Verified Weekly schedule button present");
        common.log("weeklyButtonScheduleSchema button is :" + weeklyButtonScheduleSchema.getText());
        softAssert.assertTrue(monthlyButtonScheduleSchema.isDisplayed(), "Verified Monthly schedule button present");
        common.log("monthlyButtonScheduleSchema button is :" + monthlyButtonScheduleSchema.getText());
        softAssert.assertTrue(yearlyButtonScheduleSchema.isDisplayed(), "Verified Yearly schedule button present");
        common.log("yearlyButtonScheduleSchema button is :" + yearlyButtonScheduleSchema.getText());

        common.jsClick(dailyButtonScheduleSchema);
        common.log("Select Daily schema scheduling option");

        common.jsClick(dayInputScheduleSchema);
        common.type(dayInputScheduleSchema, "1");
        common.log("Value under Day input is :" + dayInputScheduleSchema.getAttribute("value"));

        common.waitUntilElementToBeVisible(crossIconStartsON);
        common.log("Cross icon verified for Starts On");

        common.waitUntilElementToBeVisible(calenderIconScheduleSchema);
        common.jsClick(calenderIconScheduleSchema);
        common.log("Verified Calender icon for Schedule schema");

        LocalDate currentDate = LocalDate.now();
        LocalDate nextDate = currentDate.plusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d"); // No leading zero
        String formattedNextDate = nextDate.format(formatter);

        WebElement selectNextDate = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedNextDate + "']"));

        common.waitForElementToBeClickable(driver, selectNextDate, 250);
        common.jsClick(selectNextDate);
        common.log("Next Date is: " + formattedNextDate);

        common.findElementBy(clockIconAt, "Clock icon is present at AT field");

        common.jsClick(endsInputScheduleSchema);
        common.log("Click on Ends input field");

        common.waitUntilElementToBeVisible(endsInputNeverOption);
        softAssert.assertTrue(endsInputNeverOption.isDisplayed(), "Verified Never option available in Ends input");
        common.log("endsInputNeverOption is :" + endsInputNeverOption.getText());
        softAssert.assertTrue(endsInputAfterOption.isDisplayed(), "Verified After option available in Ends input");
        common.log("endsInputAfterOption is :" + endsInputAfterOption.getText());
        softAssert.assertTrue(endsInputOnOption.isDisplayed(), "Verified On option available in Ends input");
        common.log("endsInputOnOption is :" + endsInputOnOption.getText());

        common.jsClick(endsInputNeverOption);
        common.log("Select Never option in Ends input");

        common.waitUntilElementToBeVisible(scheduleSchemaMessage);
        common.findElement(scheduleSchemaMessage).getText();
        common.log("Schedule schema details is :" + scheduleSchemaMessage.getText());

        common.jsClick(saveButton);
        common.log("Click on Save button");

        common.waitUntilElementToBeVisible(SuccessMessage);
        common.findElement(SuccessMessage);
        common.log("Success message is :" + SuccessMessage.getText());

        common.waitUntilElementToBeVisible(checkData);
        common.waitUntilElementToBeClickable(checkData);
        common.jsClick(checkDataButtonSchedule);
        common.log("Click on Check Data");

    }

    public void searchCreatedSchema(String schemaName1) throws IOException {
        common.log("Click on Overview Under DIW  tab");
        common.waitUntilElementToBeClickable(overviewInDiw);
        common.jsClick(overviewInDiw);

        common.log("Search schema");
        common.waitForElementToBeClickable(searchDIW, 10).sendKeys(schemaName1);
        common.waitForElementToBeClickable(driver.findElement(By.xpath("//p[normalize-space()='" + schemaName1 + "']")), 10);

    }

    public void verifyScheduledIconOfCreatedSchema(SoftAssert softAssert) throws IOException {
        common.waitForLoad(driver);
        common.log("Verified Schema has been scheduled");
        common.waitUntilElementToBeVisible(scheduledIconForCreatedSchema);
        softAssert.assertTrue(scheduledIconForCreatedSchema.isDisplayed(), "Verified Schema has been scheduled");
    }

    public void verifyScheduleDIWSchemaOptionsVisibility(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(scheduleSchemaIcon);
        common.jsClick(scheduleSchemaIcon);
        common.log("Click on Schedule schema Icon");

        common.waitUntilElementToBeVisible(scheduleSchemaHeading);
        softAssert.assertTrue(scheduleSchemaHeading.isDisplayed(), "Verified header as Schema execution schedule");
        common.log("scheduleSchemaHeading is :" + scheduleSchemaHeading.getText());

        common.isElementNotDisplayed(enabledToggle);
        common.log("Verified By Default toggle is Disabled");

        common.findElement(byDefaultToggle);
        softAssert.assertTrue(byDefaultToggle.isDisplayed(), "Verified By Default toggle is Disabled");
        common.log("byDefaultToggle is :" + byDefaultToggle.getText());

        common.waitUntilElementToBeVisible(scheduleSchemaToggle);
        common.jsClick(scheduleSchemaToggle);
        common.log("Enable the schedule toggle");

        common.findElement(enabledToggle);
        softAssert.assertTrue(enabledToggle.isDisplayed(), "Verified Toggle after toggling is Enabled");
        common.log("Toggle after toggling is :" + enabledToggle.getText());

        softAssert.assertTrue(dataScopeLabel.isDisplayed(), "Verified Label as Data scope");
        common.log("dataScopeLabel is :" + dataScopeLabel.getText());
        softAssert.assertTrue(repeatLabel.isDisplayed(), "Verified Label as Repeat");
        common.log("repeatLabel is :" + repeatLabel.getText());
        softAssert.assertTrue(everyLabel.isDisplayed(), "Verified Label as Every");
        common.log("everyLabel is :" + everyLabel.getText());
        softAssert.assertTrue(startsOnLabel.isDisplayed(), "Verified Label as Starts on");
        common.log("startsOnLabel is :" + startsOnLabel.getText());
        softAssert.assertTrue(atLabel.isDisplayed(), "Verified Label as At");
        common.log("atLabel is :" + atLabel.getText());
        softAssert.assertTrue(endsLabel.isDisplayed(), "Verified Label as Ends");
        common.log("endsLabel is :" + endsLabel.getText());

        common.waitUntilElementToBeVisible(dataScopeInput).click();
        common.findElement(dataScopeInput).sendKeys(Keys.DOWN);
        common.findElement(dataScopeInput).sendKeys(Keys.ENTER);
        common.log("Click on Data scope input and select Entire data scope");

        common.waitUntilElementToBeVisible(dailyButtonScheduleSchema);
        common.jsClick(dailyButtonScheduleSchema);
        common.log("Select Daily schema scheduling option");
        softAssert.assertTrue(dailyButtonScheduleSchema.isDisplayed(), "Verified Daily schedule button present");
        common.log("dailyButtonScheduleSchema button is :" + dailyButtonScheduleSchema.getText());

        common.waitUntilElementToBeVisible(dayInputScheduleSchema);
        softAssert.assertEquals(dayInputScheduleSchema.getAttribute("value"),"1");
        common.log("Verified Default occurrence is set to 1");

        common.jsClick(dayInputScheduleSchema);
        common.type(dayInputScheduleSchema, "1");
        common.log("Value under Day input for dailyButtonScheduleSchema is :" + dayInputScheduleSchema.getAttribute("value"));

        softAssert.assertTrue(dailyButtonScheduleSchemaDayVerif.isDisplayed(), "Verified dailyButtonScheduleSchema Name selected for Daily");
        common.log("dailyButtonScheduleSchema selected for Daily button is :" + dailyButtonScheduleSchemaDayVerif.getText());

        common.waitUntilElementToBeVisible(crossIconStartsON).click();
        common.log("Cross icon verified for Starts On");

        common.waitUntilElementToBeVisible(calenderIconScheduleSchema);
        common.jsClick(calenderIconScheduleSchema);
        common.log("Verified Calender icon for Schedule schema");

        LocalDate currentDate = LocalDate.now();
        LocalDate nextDate = currentDate.plusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d"); // No leading zero
        String formattedNextDate = nextDate.format(formatter);

        WebElement selectNextDate = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedNextDate + "']"));

        common.waitForElementToBeClickable(driver, selectNextDate, 250);
        common.jsClick(selectNextDate);
        common.log("Next Date is: " + formattedNextDate);
        common.moveToElementAndClick(endsLabel);

        common.findElementBy(clockIconAt, "Clock icon is present at AT field");

        common.jsClick(endsInputScheduleSchema);
        common.log("Click on Ends input field");

        common.waitUntilElementToBeVisible(endsInputNeverOption);
        softAssert.assertTrue(endsInputNeverOption.isDisplayed(), "Verified Never option available in Ends input");
        common.log("endsInputNeverOption is :" + endsInputNeverOption.getText());
        softAssert.assertTrue(endsInputAfterOption.isDisplayed(), "Verified After option available in Ends input");
        common.log("endsInputAfterOption is :" + endsInputAfterOption.getText());
        softAssert.assertTrue(endsInputOnOption.isDisplayed(), "Verified On option available in Ends input");
        common.log("endsInputOnOption is :" + endsInputOnOption.getText());

        common.jsClick(endsInputNeverOption);
        common.log("Select Never in Ends input field for Day input field");

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("day"),
                "Asserting schedule Schema Message for Day");

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("never"),
                "Asserting schedule Schema Message for After for Never field");

        common.waitUntilElementToBeVisible(weeklyButtonScheduleSchema);
        common.jsClick(weeklyButtonScheduleSchema);
        common.log("Select Weekly schema scheduling option");
        softAssert.assertTrue(weeklyButtonScheduleSchema.isDisplayed(), "Verified Weekly schedule button present");
        common.log("weeklyButtonScheduleSchema button is :" + weeklyButtonScheduleSchema.getText());

        common.jsClick(dayInputScheduleSchema);
        common.type(dayInputScheduleSchema, "1");
        common.log("Value under Day input for weeklyButtonScheduleSchema is :" + dayInputScheduleSchema.getAttribute("value"));

        softAssert.assertTrue(weeklyButtonScheduleSchemaWeekVerif.isDisplayed(), "Verified weeklyButtonScheduleSchemaWeekVerification Name selected for Weekly");
        common.log("weeklyButtonScheduleSchemaWeek selected for Weekly button is :" + weeklyButtonScheduleSchemaWeekVerif.getText());

        softAssert.assertTrue(startsOnInput.getAttribute("value").contains(formattedNextDate),
                "Asserting startsOnInput date");

        common.waitUntilElementToBeVisible(crossIconStartsON);
        common.moveToElementAndClick(crossIconStartsON);
        common.log("Cross icon verified for Starts On");

        common.waitUntilElementToBeVisible(calenderIconScheduleSchema);
        common.jsClick(calenderIconScheduleSchema);
        common.log("Verified Calender icon for Schedule schema");

        LocalDate currentDateForWeeklyButton = LocalDate.now();
        LocalDate nextDateForWeeklyButton = currentDateForWeeklyButton.plusDays(2);
        DateTimeFormatter formatterForWeeklyButton = DateTimeFormatter.ofPattern("d"); // No leading zero
        String formattedNextDateForWeeklyButton = nextDateForWeeklyButton.format(formatterForWeeklyButton);

        WebElement selectNextDateForWeeklyButton = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedNextDateForWeeklyButton + "']"));

        common.waitForElementToBeClickable(driver, selectNextDateForWeeklyButton, 250);
        common.jsClick(selectNextDateForWeeklyButton);
        common.log("Next Date is: " + formattedNextDateForWeeklyButton);
        common.moveToElementAndClick(endsLabel);

        common.findElementBy(clockIconAt, "Clock icon is present at AT field");

        common.jsClick(endsInputScheduleSchema);
        common.log("Click on Ends input field");

        common.waitUntilElementToBeVisible(endsInputNeverOption);
        softAssert.assertTrue(endsInputNeverOption.isDisplayed(), "Verified Never option available in Ends input");
        common.log("endsInputNeverOption is :" + endsInputNeverOption.getText());
        softAssert.assertTrue(endsInputAfterOption.isDisplayed(), "Verified After option available in Ends input");
        common.log("endsInputAfterOption is :" + endsInputAfterOption.getText());
        softAssert.assertTrue(endsInputOnOption.isDisplayed(), "Verified On option available in Ends input");
        common.log("endsInputOnOption is :" + endsInputOnOption.getText());

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("week"),
                "Asserting schedule Schema Message for Weekly");

        common.waitUntilElementToBeVisible(monthlyButtonScheduleSchema);
        common.jsClick(monthlyButtonScheduleSchema);
        common.log("Select Monthly schema scheduling option");
        softAssert.assertTrue(monthlyButtonScheduleSchema.isDisplayed(), "Verified Monthly schedule button present");
        common.log("monthlyButtonScheduleSchema button is :" + monthlyButtonScheduleSchema.getText());

        common.type(dayInputScheduleSchema, "1");
        common.log("Value under Day input monthlyButtonScheduleSchema is :" + dayInputScheduleSchema.getAttribute("value"));

        softAssert.assertTrue(monthlyButtonScheduleSchemaMonthVerif.isDisplayed(), "Verified monthlyButtonScheduleSchemaMonthVerification Name selected for Monthly");
        common.log("monthlyButtonScheduleSchemaMonth selected for Yearly button is :" + monthlyButtonScheduleSchemaMonthVerif.getText());

        softAssert.assertTrue(startsOnInput.getAttribute("value").contains(formattedNextDateForWeeklyButton),
                "Asserting startsOnInput date");

        common.waitUntilElementToBeVisible(crossIconStartsON);
        common.moveToElementAndClick(crossIconStartsON);
        common.log("Cross icon verified for Starts On");

        common.waitUntilElementToBeVisible(calenderIconScheduleSchema);
        common.jsClick(calenderIconScheduleSchema);
        common.log("Verified Calender icon for Schedule schema");

        LocalDate currentDateForMonthlyButton = LocalDate.now();
        LocalDate nextDateForMonthlyButton = currentDateForMonthlyButton.plusDays(3);
        DateTimeFormatter formatterForMonthlyButton = DateTimeFormatter.ofPattern("d"); // No leading zero
        String formattedNextDateForMonthlyButton = nextDateForMonthlyButton.format(formatterForMonthlyButton);

        WebElement selectNextDateForMonthlyButton = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedNextDateForMonthlyButton + "']"));

        common.waitForElementToBeClickable(driver, selectNextDateForMonthlyButton, 250);
        common.jsClick(selectNextDateForMonthlyButton);
        common.log("Next Date is: " + formattedNextDateForMonthlyButton);
        common.moveToElementAndClick(endsLabel);

        common.findElementBy(clockIconAt, "Clock icon is present at AT field");

        common.jsClick(endsInputScheduleSchema);
        common.log("Click on Ends input field");

        common.waitUntilElementToBeVisible(endsInputNeverOption);
        softAssert.assertTrue(endsInputNeverOption.isDisplayed(), "Verified Never option available in Ends input");
        common.log("endsInputNeverOption is :" + endsInputNeverOption.getText());
        softAssert.assertTrue(endsInputAfterOption.isDisplayed(), "Verified After option available in Ends input");
        common.log("endsInputAfterOption is :" + endsInputAfterOption.getText());
        softAssert.assertTrue(endsInputOnOption.isDisplayed(), "Verified On option available in Ends input");
        common.log("endsInputOnOption is :" + endsInputOnOption.getText());

        common.jsClick(endsInputAfterOption);
        common.log("Select After in Ends input field");

        common.waitUntilElementToBeVisible(OccurrencesInput);
        softAssert.assertTrue(OccurrencesLabel.isDisplayed(), "Verified Label as Occurrences");
        common.log("OccurrencesLabel is :" + OccurrencesLabel.getText());

        common.type(OccurrencesInput,"1");
        common.log("Value under OccurrencesInput for endsInputAfterOption is :" + OccurrencesInput.getAttribute("value"));

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("month"),
                "Asserting schedule Schema Message for Monthly");

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("after"),
                "Asserting schedule Schema Message for After for Ends field");

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("occurrences"),
                "Asserting schedule Schema Message for occurrences for endsInputAfterOption");

        common.waitUntilElementToBeVisible(yearlyButtonScheduleSchema);
        common.jsClick(yearlyButtonScheduleSchema);
        common.log("Select Yearly schema scheduling option");
        softAssert.assertTrue(yearlyButtonScheduleSchema.isDisplayed(), "Verified Yearly schedule button present");
        common.log("yearlyButtonScheduleSchema button is :" + yearlyButtonScheduleSchema.getText());

        common.jsClick(dayInputScheduleSchema);
        common.type(dayInputScheduleSchema, "1");
        common.log("Value under Day input for yearlyButtonScheduleSchema is :" + dayInputScheduleSchema.getAttribute("value"));

        softAssert.assertTrue(yearlyButtonScheduleSchemaYearVerif.isDisplayed(), "Verified yearlyButtonScheduleSchemaYearVerification Name selected for Yearly");
        common.log("yearlyButtonScheduleSchemaYear selected for Yearly button is :" + yearlyButtonScheduleSchemaYearVerif.getText());

        softAssert.assertTrue(startsOnInput.getAttribute("value").contains(formattedNextDateForMonthlyButton),
                "Asserting startsOnInput date");

        common.jsClick(endsInputScheduleSchema);
        common.log("Click on Ends input field");

        common.waitUntilElementToBeVisible(endsInputNeverOption);
        softAssert.assertTrue(endsInputNeverOption.isDisplayed(), "Verified Never option available in Ends input");
        common.log("endsInputNeverOption is :" + endsInputNeverOption.getText());
        softAssert.assertTrue(endsInputAfterOption.isDisplayed(), "Verified After option available in Ends input");
        common.log("endsInputAfterOption is :" + endsInputAfterOption.getText());
        softAssert.assertTrue(endsInputOnOption.isDisplayed(), "Verified On option available in Ends input");
        common.log("endsInputOnOption is :" + endsInputOnOption.getText());

        common.jsClick(endsInputOnOption);
        common.log("Select On in Ends input field for Yearly input field");

        common.waitUntilElementToBeVisible(crossIconStartsON);
        common.moveToElementAndClick(crossIconStartsON);
        common.log("Cross icon verified for Starts On");

        common.waitUntilElementToBeVisible(calenderIconScheduleSchema);
        common.jsClick(calenderIconScheduleSchema);
        common.log("Verified Calender icon for Schedule schema");

        LocalDate currentDateForYearlyButton = LocalDate.now();
        LocalDate nextDateForYearlyButton = currentDateForYearlyButton.plusDays(4);
        DateTimeFormatter formatterForYearlyButton = DateTimeFormatter.ofPattern("d"); // No leading zero
        String formattedNextDateForYearlyButton = nextDateForYearlyButton.format(formatterForYearlyButton);

        WebElement selectNextDateForYearlyButton= driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedNextDateForYearlyButton + "']"));

        common.waitForElementToBeClickable(driver, selectNextDateForYearlyButton, 250);
        common.jsClick(selectNextDateForYearlyButton);
        common.log("Next Date is: " + formattedNextDateForYearlyButton);
        common.moveToElementAndClick(endsLabel);

        common.findElementBy(clockIconAt, "Clock icon is present at AT field");

        softAssert.assertTrue(startsOnInput.getAttribute("value").contains(formattedNextDateForYearlyButton),
                "Asserting startsOnInput date");

        common.waitUntilElementToBeVisible(dateInputForOnOption);
        softAssert.assertTrue(dateInputForOnOption.isDisplayed(), "Verified Label as date for On Option");
        common.log("dateInputForOnOption is :" + dateInputForOnOption.getText());

        common.waitUntilElementToBeVisible(dateInputCalendarIcon);
        common.jsClick(dateInputCalendarIcon);
        common.log("Verified Calender icon for On Option for Ends field");

        LocalDate currentDateForOnOp = LocalDate.now();
        LocalDate nextDateForOnOp = currentDateForOnOp.plusDays(1);
        DateTimeFormatter formatterForOnOp = DateTimeFormatter.ofPattern("d"); // No leading zero
        String formattedNextDateForOnOp  = nextDateForOnOp.format(formatterForOnOp);

        WebElement selectNextDateForOnOp = driver.findElement(By.xpath("//div[@class='mat-calendar-content']//tbody//span[normalize-space()='" + formattedNextDateForOnOp  + "']"));

        common.waitForElementToBeClickable(driver, selectNextDateForOnOp, 250);
        common.jsClick(selectNextDateForOnOp);
        common.log("Next Date is: " + formattedNextDateForOnOp);
        common.moveToElementAndClick(everyLabel);

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("year"),
                "Asserting schedule Schema Message for Yearly");

        softAssert.assertTrue(scheduleSchemaMessage.getText().contains("on"),
                "Asserting schedule Schema Message for ON for Ends field");

        common.waitUntilElementToBeVisible(crossIconScheduleSchema);
        common.jsClick(crossIconScheduleSchema);
        common.log("Click on Cross icon for Schedule schema screen");
    }

    public void navigateToDiwAndVerifyNewAndBusinessRuleTypeFilter(SoftAssert softAssert) throws IOException {
        common.log("Click on Diw Header");
        common.waitUntilElementToBeVisible(diw);
        common.waitUntilElementToBeClickable(diw);
        common.jsClick(diw);
        common.pause(10);

        if (!common.isElementDisplayed(checkData)) {
            common.jsClick(diw);
        }

        common.log("Verify New filter option and click on that");
        common.waitUntilElementToBeVisible(newFilterDiw);
        common.jsClick(newFilterDiw);

        common.waitUntilElementToBeVisible(newFilterSelectedDiw);
        common.log("verified New filter applied");

        common.jsClick(newFilterDiw);

        common.log("Verify Business Rule Type filter with by default All option");
        common.jsClick(businessRuleTypeFilterAllDiw);

        common.waitUntilElementToBeClickable(missingRuleTypeOption);
        common.log("Select Missing Rule option and apply");
        common.jsClick(missingRuleTypeOption);
        common.jsClick(applyFilterButton);
        common.pause(10);

        if (common.isElementDisplayed(missingRuleTypeInTable)){
            common.log("First rule appear in table: "+missingRuleTypeInTable.getText());
        }
        else {
            common.waitUntilElementToBeVisible(nothingToSeeHereMessage);
            common.log(nothingToSeeHereMessage.getText());
        }

        common.log("Removed applied filter");
        common.jsClick(removeFilterIconBusinessRule);

        common.log("Click on business rule type filer again");
        common.jsClick(businessRuleTypeFilterAllDiw);

        common.waitUntilElementToBeClickable(metadataRuleTypeOption);
        common.log("Select Metadata rule option and apply");
        common.jsClick(metadataRuleTypeOption);
        common.jsClick(applyFilterButton);
        common.pause(10);

        if (common.isElementDisplayed(metadataRuleTypeInTable)){
            common.log("First rule appear in table: "+metadataRuleTypeInTable.getText());
        }
        else {
            common.log(nothingToSeeHereMessage.getText());
        }

        common.log("Removed applied filter");
        common.jsClick(removeFilterIconBusinessRule);

        common.log("Search Automation DIW Dashboard Schema");
        common.waitUntilElementToBeVisible(searchBoxDIW);
        common.type(searchBoxDIW, "Automation DIW Dashboard Schema");
        common.pause(10);
        common.log("Select Automation DIW Dashboard Schema option");
        common.waitUntilElementToBeVisible(automationDIWDashboardSchemaOption);
        common.jsClick(automationDIWDashboardSchemaOption);
        common.pause(10);

        common.waitUntilElementToBeVisible(automationDIWDashboardSchemaLabel);
        common.log("Verified label: " + automationDIWDashboardSchemaLabel.getText());
        common.waitUntilElementToBeVisible(errorsCount);

        common.log("Value of Error Count: " + errorsCount.getText());

        common.log("Click on filter icon");
        common.jsClick(filterIconDIW);

        common.log("Select Lab/Office option");
        common.waitUntilElementToBeClickable(labOfficeOption);
        common.jsClick(labOfficeOption);

        common.log("Select Laboratory 1 option");
        common.waitUntilElementToBeClickable(subLabOfficeOptionLab1);
        common.jsClick(subLabOfficeOptionLab1);

        common.log("Click on apply inside the filter");
        common.jsClick(applyFilterButton);
        common.pause(30);

        if (common.isElementDisplayed(firstRowRecordDIW)) {
            common.waitUntilElementToBeVisible(firstRowRecordDIW);
            common.log("first row record id: " + firstRowRecordDIW.getText());
        }
        else{
            common.log("Nothing to see here");
        }

        common.log("click on statistics tab");
        common.jsClick(statisticsTabDiw);

        common.waitUntilElementToBeVisible(statisticChartDiw);
        common.log("Verified chart is there for statistics");

    }

    public void verifyScheduledSchemaDatasetAndBusinessRuleFilters(SoftAssert softAssert) throws IOException {
        common.waitUntilElementToBeVisible(datasetFilterDiw);
        common.jsClick(datasetFilterDiw);
        common.log("Click on Dataset filter for DIW tab");

        common.waitUntilElementToBeVisible(searchInDIWFilters);
        common.type(searchInDIWFilters,"Material Master");

        common.waitUntilElementToBeVisible(mmDatasetInDIWFilter);
        common.jsClick(mmDatasetInDIWFilter);
        common.log("Select Material Master dataset in Datasets advance filter");

        common.jsClick(applyFilterButton);
        common.log("Click on Apply button");

        common.waitUntilElementToBeVisible(mmDatasetVerifOfAppliedFilter);
        common.log("Value after Applying Material master dataset in Dataset advance filter is :"+mmDatasetVerifOfAppliedFilter.getText());

        common.waitUntilElementToBeVisible(mmDatasetVerifInTable);
        common.log("Value after selecting Material Master Dataset in Dataset advance filter is :"+mmDatasetVerifInTable.getText());

        softAssert.assertEquals(mmDatasetVerifOfAppliedFilter.getText(),mmDatasetVerifInTable.getText());
        common.log("Verified selected in Datasets advance filter and reflected datasets in table are same");

        common.waitUntilElementToBeVisible(businessRulesFilterDiw);
        common.jsClick(businessRulesFilterDiw);
        common.log("Click on Business Rule filter for DIW tab");

        common.waitUntilElementToBeVisible(searchInDIWFilters);
        common.type(searchInDIWFilters,"Duplicate Rule");

        common.waitUntilElementToBeVisible(duplicateBusinessRuleInDIWFilter);
        common.jsClick(duplicateBusinessRuleInDIWFilter);
        common.log("Select Duplicate Rule in Business Rule advance filter");

        common.jsClick(applyFilterButton);
        common.log("Click on Apply button");

        common.waitUntilElementToBeVisible(businessRuleVerifOfAppliedFilter);
        common.log("Value after Applying Duplicate Rule for Business Rule in advance filter is :"+businessRuleVerifOfAppliedFilter.getText());

        common.waitUntilElementToBeVisible(businessRuleVerifInTable);
        common.log("Value after selecting Duplicate Rule for Business Rule in advance filter is :"+businessRuleVerifInTable.getText());

        softAssert.assertEquals(businessRuleVerifOfAppliedFilter.getText().toUpperCase(),businessRuleVerifInTable.getText());
        common.log("Verified selected Business rule in  advance filter and reflected Business in table are same");

        WebElement table = driver.findElement(By.xpath("//div[@class='schema-details-table f-col datasource ng-star-inserted']"));

        List<WebElement> rows = table.findElements(By.tagName("tr"));

        int rowCount = rows.size() - 1;
        common.log("Total number of rows (excluding header) is with both filters: " + rowCount);

        common.waitUntilElementToBeVisible(crossIconForDiwDatasetsFilters);
        common.jsClick(crossIconForDiwDatasetsFilters);
        common.log("Remove the applied Dataset filter");

        common.waitUntilElementToBeVisible(crossIconForDiwBusinessRuleFilters);
        common.jsClick(crossIconForDiwBusinessRuleFilters);
        common.log("Remove the applied Business rule type filter");

        WebElement tableAfterRemovingAppliedBothFilters = driver.findElement(By.xpath("//div[@class='schema-details-table f-col datasource ng-star-inserted']"));

        List<WebElement> rowsDefault = tableAfterRemovingAppliedBothFilters.findElements(By.tagName("tr"));

        int rowCounts = rowsDefault.size() - 1;
        common.log("Total number of rows (excluding header) after removing both filters: " + rowCounts);

    }

}