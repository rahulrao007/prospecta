package Page;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.DataScopeFilters;
import Utils.Entity.PlatformObjectEntity;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import dev.failsafe.internal.util.Assert;
import groovyjarjarantlr4.v4.runtime.tree.xpath.XPath;

public class DatascopeFiltersPage extends Locators {


    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    DataScopeFilters dataScopeFilters;
    PlatformObjectEntity platformObjectEntity;


    public DatascopeFiltersPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        dataScopeFilters = new DataScopeFilters();
        platformObjectEntity = new PlatformObjectEntity();

    }

    public void verify_DataScope_Filters(SoftAssert softAssert) throws IOException, InterruptedException {
        common.pause(10);
        common.log("click on Diw Header");
        common.waitUntilElementToBeVisible(diw);
        common.waitUntilElementToBeClickable(diw);
        common.jsClick(diw);
        common.pause(10);

        if(!checkData.isDisplayed()) {
            common.findElementBy(diw, "Click on DIW tab again").click();
        }

        common.log("click on checkdata");
        common.waitUntilElementToBeVisible(checkData);
        common.jsClick(checkData);
        common.pause(10);

        common.log("enter the dataset name i.e material master");
        common.waitUntilElementToBeVisible(searchModule);
        ArrayList<String> getMMDataset = Common.getColumnDataComponentTestData("QAA-TC-596", "Search modules");
        common.findElement(searchModule).click();
        common.findElement(searchModule).sendKeys(getMMDataset.get(0));
        common.pause(10);

        common.log("hover on Material master dataset");
        Actions a = new Actions(driver);
        common.pause(10);
        a.moveToElement(materialMasterModule).perform();
        common.pause(10);

        common.log("click on new schema");
        common.waitUntilElementToBeVisible(newSchemaIcon);
        common.findElement(newSchemaIcon).click();

        common.log("clear schema name");
        common.waitUntilElementToBeVisible(schemaName);
        common.findElement(schemaName).click();
        common.fieldClear(schemaName, "clear new schema name");

        common.log("enter schema name");
        ArrayList<String> getSchemaName = Common.getColumnDataComponentTestData("QAA-TC-596", "Schema name");
        common.findElement(schemaName).click();
        common.findElement(schemaName).sendKeys(getSchemaName.get(0) + common.generateRandomNumber(3));
        common.pause(10);

        common.log("click on datascope dropdown field");
        common.waitUntilElementToBeVisible(selectDataScope);
        common.findElement(selectDataScope).click();
        common.pause(10);

        common.log("click on new datascope");
        common.waitUntilElementToBeVisible(newDataScope);
        common.findElement(newDataScope).click();

        common.log("enter Datascope Name");
        common.waitUntilElementToBeVisible(enterDataScopeName);
        ArrayList<String> getDataScopeName = Common.getColumnDataComponentTestData("QAA-TC-596", "Datascope Name");
        common.findElement(enterDataScopeName).click();
        common.findElement(enterDataScopeName).sendKeys(getDataScopeName.get(0) + common.generateRandomNumber(3));
        common.pause(10);

        common.log("apply search filter as status");
        common.waitUntilElementToBeVisible(searchFilterDS);
        ArrayList<String> getHeaderField = Common.getColumnDataComponentTestData("QAA-TC-596", "Header Field");
        //common.findElement(searchFilterDS).click();
        common.jsClick(searchFilterDS);
        common.findElement(searchFilterDS).sendKeys(getHeaderField.get(0));
        common.pause(10);

        common.log("click on status filter");
        common.waitUntilElementToBeVisible(statusFilterDS);
        common.findElement(statusFilterDS).click();
        common.pause(10);

        common.log("click on field values from dropdown");
        common.waitUntilElementToBeVisible(typeToSearch);
        common.findElement(typeToSearch).click();
        common.pause(10);

        common.log("check the System value for status filter");
        common.waitUntilElementToBeVisible(systemCheckBox);
        //common.findElement(systemCheckBox).click();
        common.jsClick(systemCheckBox);
        common.pause(10);
        //common.findElement(typeToSearch).click();
        common.jsClick(typeToSearch);
        common.pause(10);

        common.log("click on cross icon of the search filter");
        common.waitUntilElementToBeVisible(crossIconSearchFilterDS);
        //common.findElement(crossIconSearchFilterDS).click();
        common.jsClick(crossIconSearchFilterDS);

        common.pause(10);

        common.log("click on search filter");
        common.waitUntilElementToBeVisible(searchFilterDS);
        common.pause(10);

        common.log("apply automation number filter");
        ArrayList<String> getAutomationNumber = Common.getColumnDataComponentTestData("QAA-TC-596", "Header Field1");
        //common.findElement(searchFilterDS).click();
        common.jsClick(searchFilterDS);
        common.findElement(searchFilterDS).sendKeys(getAutomationNumber.get(0));
        common.pause(10);


        common.log("select automation number filter");
        common.waitUntilElementToBeVisible(automationNumberInDatascope);
        common.jsClick(automationNumberInDatascope);
        common.pause(10);

        common.log("clear the default equal operator");
        common.waitUntilElementToBeVisible(OperatorsField);
        common.findElement(OperatorsField).click();
        common.fieldClear(OperatorsField, "clear equal op");
        common.pause(10);

        common.log("select ends with operator");
        common.waitUntilElementToBeVisible(endWithOperator);
        common.findElement(endWithOperator).click();
        common.pause(10);

        common.log("enter the value for automation number");
        common.waitUntilElementToBeVisible(valueFieldInDIWDatascope);
        //common.waitForElementToBeClickable(driver,valueFieldInDIWDatascope,15).click();

        common.findElement(valueFieldInDIWDatascope).sendKeys("20");
        common.findElement(valueFieldInDIWDatascope).sendKeys(Keys.ENTER);

        common.log("click on cross icon of the search filter");
        common.waitUntilElementToBeVisible(crossIconSearchFilterDS);
        //common.findElement(crossIconSearchFilterDS).click();
        common.jsClick(crossIconSearchFilterDS);
        common.pause(10);

        //common.findElement(searchFilterDS).click();

        common.log("click on search filter");
        common.waitUntilElementToBeVisible(searchFilterDS);
        common.pause(10);

        common.log("apply  filter");
        ArrayList<String> getPlantDataField = Common.getColumnDataComponentTestData("QAA-TC-596", "Hierarchy Field1");
        //common.findElement(searchFilterDS).click();
        common.jsClick(searchFilterDS);
        common.findElement(searchFilterDS).sendKeys(getPlantDataField.get(0));
        common.pause(10);

        common.log("select plant data filter");
        common.waitUntilElementToBeVisible(plantData);
        common.findElement(plantData).click();
        common.pause(10);

        Actions act = new Actions(driver);
        act.moveToElement(datascopeSaveBtn).build().perform();

        common.log("select plant hierarchy filed");
        common.waitUntilElementToBeVisible(plant);
        common.findElement(plant).click();
        common.pause(10);

        common.log("clear the default equal operator");
        common.waitUntilElementToBeVisible(OperatorsField);
        common.findElement(OperatorsField).click();
        common.fieldClear(OperatorsField, "clear equal op");
        common.pause(10);

        common.log("select range operator");
        common.waitUntilElementToBeVisible(rangeOperator);
        common.findElement(rangeOperator).click();
        common.pause(10);

        common.log("enter range start value");
        common.waitUntilElementToBeVisible(rangeStart);
        common.findElement(rangeStart).click();
        common.pause(10);
        common.log("select plant001");
        common.waitUntilElementToBeVisible(plant001);
        common.findElement(plant001).click();
        common.pause(10);

        common.log("enter range end value");
        common.waitUntilElementToBeVisible(rangeEnd);
        common.findElement(rangeEnd).click();
        common.pause(10);
        common.log("select plant007");
        common.findElement(plant007).click();
        common.pause(10);

        common.log("click on cross icon of the search filter");
        common.waitUntilElementToBeVisible(crossIconSearchFilterDS);
        //common.findElement(crossIconSearchFilterDS).click();
        common.jsClick(crossIconSearchFilterDS);
        common.pause(10);

        common.log("click on search filter");
        common.waitUntilElementToBeVisible(searchFilterDS);
        common.pause(10);

        common.log("apply valuation cat filter");
        ArrayList<String> getValuationCatField = Common.getColumnDataComponentTestData("QAA-TC-596", "Hierarchy Field2");
        //common.findElement(searchFilterDS).click();
        common.jsClick(searchFilterDS);
        common.findElement(searchFilterDS).sendKeys(getValuationCatField.get(0));
        common.pause(10);

        common.log("expand valuation data");
        common.waitUntilElementToBeVisible(valuationDataFilter);
        common.findElement(valuationDataFilter).click();
        common.pause(10);

        common.log("click on valuation category");
        common.waitUntilElementToBeVisible(valuationCat);
        common.findElement(valuationCat).click();
        common.pause(10);

        common.log("click on field values from dropdown");
        common.waitUntilElementToBeVisible(typeToSearch);
        common.findElement(typeToSearch).click();
        common.pause(10);

        common.log("select new purchase option from the drop-down");
        common.waitUntilElementToBeVisible(newPurchase);
        common.findElement(newPurchase).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(typeToSearch);
        //common.findElement(typeToSearch).click();
        common.jsClick(typeToSearch);
        common.pause(10);

        common.log("click on cross icon of the search filter");
        common.waitUntilElementToBeVisible(crossIconSearchFilterDS);
        //common.findElement(crossIconSearchFilterDS).click();
        common.jsClick(crossIconSearchFilterDS);

        common.pause(10);

        common.log("click on search filter");
        common.waitUntilElementToBeVisible(searchFilterDS);
        common.pause(10);

        common.log("apply Division Header filter");
        ArrayList<String> getDivisionField = Common.getColumnDataComponentTestData("QAA-TC-596", "Header Field2");
        //common.findElement(searchFilterDS).click();
        common.jsClick(searchFilterDS);
        common.findElement(searchFilterDS).sendKeys(getDivisionField.get(0));
        common.pause(10);

        common.log("click on  division");
        common.waitUntilElementToBeVisible(division);
        //common.findElement(division).click();
        common.jsClick(division);
        common.pause(10);

        common.log("click on field values from dropdown");
        common.waitUntilElementToBeVisible(typeToSearch);
        common.findElement(typeToSearch).click();
        common.pause(10);

        common.log("clear the default equal operator");
        common.waitUntilElementToBeVisible(OperatorsField);
        //common.findElement(OperatorsField).click();
        common.jsClick(OperatorsField);
        common.fieldClear(OperatorsField, "clear equal op");
        common.pause(10);

        common.log("select range operator");
        common.waitUntilElementToBeVisible(rangeOperator);
        common.findElement(rangeOperator).click();
        common.pause(10);

        common.log("enter range start value for division");
        common.waitUntilElementToBeVisible(rangeStart);
        common.findElement(rangeStart).click();
        common.pause(10);
        common.log("select product division 00 from the dropdown");
        common.waitUntilElementToBeVisible(ProductDivision00);
        common.findElement(ProductDivision00).click();
        common.pause(10);

        common.log("enter range end value for division");
        common.waitUntilElementToBeVisible(rangeEnd);
        common.findElement(rangeEnd).click();
        common.pause(10);

        common.log("select MRP Areas");
        common.findElement(mrpAreas).click();
        common.pause(10);

//        common.log("select Product Division 00");
//        common.findElement(ProductDivision00).click();
//        common.pause(10);

        common.log("click on save button");
        common.waitUntilElementToBeVisible(datascopeSaveBtn);
        common.findElement(datascopeSaveBtn).click();
        common.pause(20);

        if (common.isElementDisplayed(closeDataScopePopup))
        {
            common.jsClick(closeDataScopePopup);
        }

        common.log("verify number of records for the datascope");
        common.waitUntilElementToBeVisible(datascopeHeader);
        String scopeRecordCount = common.findElement(datascopeHeader).getText();
        common.log(scopeRecordCount);

        String[] parts = scopeRecordCount.split(" out ");
        String numberOfRecord = parts[0].trim();
        Integer numberRecord = Integer.parseInt(numberOfRecord);
//        String[] scopeRecordCountMsg = scopeRecordCount.trim().split(" ");
//        Integer numberOfRecord = Integer.parseInt(scopeRecordCountMsg[scopeRecordCountMsg.length - 2]);
        log("total number of records for datascope --> " + numberRecord);

//      common.log("create a new business rule for the schema");
//      common.waitUntilElementToBeVisible(typeRuleNametoAddDropDown);
//      common.findElement(typeRuleNametoAddDropDown).click();
//      common.pause(10);

        common.log("select business rule");
        //ArrayList<String> getBusinessRule = Common.getColumnDataComponentTestData("QAA-TC-596", "Business rule");
        //common.findElement(searchFilterDS).click();
        common.jsClick(typeRuleNametoAddDropDown);
        common.pause(20);
        common.findElement(typeRuleNametoAddDropDown).sendKeys("MR346");
        common.pause(10);
        common.findElement(typeRuleNametoAddDropDown).sendKeys(Keys.DOWN);
        common.findElement(typeRuleNametoAddDropDown).sendKeys(Keys.ENTER);
        common.pause(10);

        common.log("set the weightage for business rule");
        common.waitUntilElementToBeVisible(toggleForEqualWeightage);
        common.jsClick(toggleForEqualWeightage);
        //common.jsClick(toggleForEqualWeightage);
        common.pause(10);

        Actions actions = new Actions(driver);
        actions.clickAndHold(thresholdSlider)
                .pause(1000)
                .moveToElement(targetField)
                .release(targetField)
                .build()
                .perform();

        common.log("click on select DataScope");
        common.waitUntilElementToBeVisible(selectDatascope);
        //common.findElement(selectDataScope).click();
        common.jsClick(selectDataScope);
        common.pause(10);

        common.log("select configured Datascope");
        common.waitUntilElementToBeVisible(selectCreatedDataScope);
        //common.findElement(selectCreatedDataScope).click();
        common.jsClick(selectCreatedDataScope);
        common.pause(10);

        common.log("click on check data");
        common.waitUntilElementToBeVisible(schemaRunCheckData);
        // common.findElement(schemaRunCheckData).click();
        common.jsClick(schemaRunCheckData);
        common.pause(10);

        common.log("click on running schema under overview");
        common.waitUntilElementToBeVisible(runningSchemaUnderOverview);
        common.pause(10);
        common.findElement(runningSchemaUnderOverview).click();
        common.pause(10);

        common.pause(1500);
        common.refreshPage();
        common.pause(20);
        common.log("verify the schema output header title");
        common.waitUntilElementToBeVisible(schemaOutputHeader);
        common.refreshPage();
        common.pause(10);
        common.log("verify number of records schemaOutputHeader ");
        common.refreshPage();
        common.pause(20);
        common.waitUntilElementToBeVisible(schemaOutputHeader);
        String count = common.findElement(schemaOutputHeader).getText();
        common.log("verify the record count after successful schema run -> " + count);

        Pattern pattern = Pattern.compile("\\((\\d+)\\s+records\\)");
        Matcher matcher = pattern.matcher(count);
        String number = "";
        if (matcher.find()) {
            // Group 1 contains the matched number
            number = matcher.group(1);
            System.out.println("Extracted number: " + number); // Output: 23
        } else {
            System.out.println("No match found.");
        }
        log("total number of records for Output schema --> " + number);

        Integer countOfRecord = Integer.parseInt(number);

        common.pause(10);
        common.refreshPage();
        common.pause(30);

        softAssert.assertEquals(countOfRecord, numberRecord, " the number of records on the output screen and datascope records matched");
        softAssert.assertAll();

        common.waitUntilElementToBeVisible(firstRowUnderTab);
        WebElement errorRecord = common.findElement(firstRowUnderTab);

        if (errorRecord != null) {
            //WebElement topErrorRecordRow = errorRecord.get(0);
            List<WebElement> errorRecords = errorRecord.findElements(By.tagName("td"));
            WebElement fifthElement = errorRecords.get(4);
            WebElement sixthElement = errorRecords.get(5);

            String errMsgOnOutputScreen = fifthElement.getText();
            errMsgOnOutputScreen = errMsgOnOutputScreen.trim();
            log("error message comming properly --> " + fifthElement.getText() + " message for blank field ---> " + sixthElement.getText());

        } else {
            log("No error record found");
        }

        common.log("number of records under error tab");
        common.pause(10);
        common.waitUntilElementToBeVisible(errorRecordsCount);
        String errorRecordsCountMessage = common.findElement(errorRecordsCount).getText();
        common.log("error tab text-->" + errorRecordsCountMessage);

        int numberOfErrorRecords = Integer.parseInt(errorRecordsCountMessage.replaceAll("\\D", ""));
        System.out.println("Extracted Number: " + numberOfErrorRecords);
        common.log("total number error records under error tab-->" + numberOfErrorRecords);

        common.log("number of records under success tab");
        common.waitUntilElementToBeVisible(successRecordsCount);
        String successRecordsCountMessage = common.findElement(successRecordsCount).getText();
        common.log("success tab text-->" + successRecordsCountMessage);

        int numberOfSuccessRecords = Integer.parseInt(successRecordsCountMessage.replaceAll("\\D", ""));
        System.out.println("Extracted Number: " + numberOfSuccessRecords);
        common.log("total number success records under success tab-->" + numberOfSuccessRecords);

        common.log("number of records under corrections tab");
        common.waitUntilElementToBeVisible(correctionsRecordCount);
        String correctionsRecordCountMsg = common.findElement(correctionsRecordCount).getText();
        common.log("corrections tab text-->" + correctionsRecordCountMsg);

        int numberOfCorrectionsRecords = Integer.parseInt(correctionsRecordCountMsg.replaceAll("\\D", ""));
        System.out.println("Extracted Number: " + numberOfCorrectionsRecords);
        common.log("total number of records under corrections tab-->" + numberOfCorrectionsRecords);

        common.log("number of records under Expired tab");
        common.waitUntilElementToBeVisible(expiredRecordCount);
        String expiredRecordCountMsg = common.findElement(expiredRecordCount).getText();
        common.log("corrections tab text-->" + expiredRecordCountMsg);

        int numberOfExpiredRecords = Integer.parseInt(expiredRecordCountMsg.replaceAll("\\D", ""));
        System.out.println("Extracted Number: " + numberOfExpiredRecords);
        common.log("total number of records under expired tab-->" + numberOfExpiredRecords);

        common.log("number of records under skipped tab");
        common.waitUntilElementToBeVisible(skippedRecordCount);
        String skippedRecordCountMsg = common.findElement(skippedRecordCount).getText();
        common.log("corrections tab text-->" + skippedRecordCountMsg);

        int numberOfSkippedRecords = Integer.parseInt(skippedRecordCountMsg.replaceAll("\\D", ""));
        System.out.println("Extracted Number: " + numberOfSkippedRecords);
        common.log("total number of records under skipped tab-->" + numberOfSkippedRecords);

        int totalNumOfRecords = numberOfErrorRecords + numberOfSuccessRecords + numberOfCorrectionsRecords + numberOfExpiredRecords + numberOfSkippedRecords;
        common.log("Total number of records, all tabs combined-->" + totalNumOfRecords);

        Integer totalNumberOfRecords = Integer.valueOf(totalNumOfRecords);

        softAssert.assertEquals(totalNumberOfRecords, countOfRecord, "total number of records from tabs matched the total number of records from header title");
        softAssert.assertAll();

        common.waitUntilElementToBeVisible(cogView);
        common.findElement(cogView).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(cogSearchCloumns);
        common.findElement(cogSearchCloumns).click();
        common.pause(10);

        JavascriptExecutor js = ((JavascriptExecutor) driver);
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        common.log("select division header field from cog view");
        ArrayList<String> getDivisionHeader = Common.getColumnDataComponentTestData("QAA-TC-596", "Header Field2");
        //common.findElement(searchFilterDS).click();
        common.findElement(cogSearchCloumns).sendKeys(getDivisionHeader.get(0));
        common.pause(10);
        //common.findElement(divisionHeaderCogView).click();
        common.jsClick(divisionHeaderCogView);
        common.pause(10);

        common.log("click on save button");
        common.waitUntilElementToBeVisible(saveCogView);
        common.findElement(saveCogView).click();
        common.pause(20);

        common.log("click on success tab");
        common.waitUntilElementToBeVisible(successTab);
        common.findElement(successTab).click();
        common.pause(30);

        common.log("click on plant data ");
        common.waitUntilElementToBeVisible(plantDataInDiw);
        common.findElement(plantDataInDiw).click();
        common.pause(30);

        common.waitUntilElementToBeVisible(cogView);
        common.findElement(cogView).click();
        common.pause(20);

        common.waitUntilElementToBeVisible(cogSearchCloumns);
        common.findElement(cogSearchCloumns).click();
        common.pause(20);

        common.log("apply plant hierarchy field from cogview");
        ArrayList<String> getPlantfromCog = Common.getColumnDataComponentTestData("QAA-TC-596", "Hierarchy Field1");
        common.findElement(cogSearchCloumns).sendKeys(getPlantfromCog.get(0));
        common.pause(20);

        common.log("select plant column from cog view");
        common.waitUntilElementToBeVisible(plantFromCog);
        //common.findElement(plantFromCog).click();
        common.jsClick(plantFromCog);
        common.pause(20);

        common.log("click on save button");
        common.waitUntilElementToBeVisible(saveCogView);
        common.findElement(saveCogView).click();
        common.pause(30);

        common.waitUntilElementToBeVisible(firstRowUnderTab);
        WebElement firstSucessRecord = common.findElement(firstRowUnderTab);

        if (firstSucessRecord != null) {
            //WebElement topErrorRecordRow = errorRecord.get(0);
            List<WebElement> successRecords = firstSucessRecord.findElements(By.tagName("td"));
            WebElement fourthEelement = successRecords.get(3);
            WebElement fifthElement = successRecords.get(4);
            WebElement sixthElement = successRecords.get(5);
            WebElement seventhElement = successRecords.get(6);
            WebElement eightthElement = successRecords.get(7);
            WebElement ninthElement = successRecords.get(8);

            common.log("record Number under success tab --> " + fifthElement.getText());
            common.log("Lab/office value for a record -->" + sixthElement.getText());
            common.log("Reorder point value-->" + eightthElement.getText());
            common.log("plant value -->" + ninthElement.getText());
        } else {
            log("No record found");
        }

        common.log("click on valuation data");
        common.waitUntilElementToBeVisible(valuationDataInDiw);
        common.findElement(valuationDataInDiw).click();

        common.pause(30);

        common.waitUntilElementToBeVisible(cogView);
        common.findElement(cogView).click();
        common.pause(20);

        common.waitUntilElementToBeVisible(cogSearchCloumns);
        common.findElement(cogSearchCloumns).click();
        common.pause(20);

        common.log("select valuation cat from cog view");
        ArrayList<String> getValuationCatFromCog = Common.getColumnDataComponentTestData("QAA-TC-596", "Hierarchy Field2");
        common.findElement(cogSearchCloumns).sendKeys(getValuationCatFromCog.get(0));
        common.pause(20);

        common.log("select valuation cat from cog view");
        common.waitUntilElementToBeVisible(valuationCatFromCog);
        //common.findElement(valuationCatFromCog).click();
        common.jsClick(valuationCatFromCog);
        common.pause(20);

        common.log("click on save button");
        common.waitUntilElementToBeVisible(saveCogView);
        common.findElement(saveCogView).click();
        common.pause(20);

        common.waitUntilElementToBeVisible(firstRowUnderTab);
        WebElement firstRecord = common.findElement(firstRowUnderTab);

        if (firstRecord != null) {
            //WebElement topErrorRecordRow = errorRecord.get(0);
            List<WebElement> successRecords = firstRecord.findElements(By.tagName("td"));
            WebElement fourthEelement = successRecords.get(3);
            WebElement fifthElement = successRecords.get(4);
            WebElement sixthElement = successRecords.get(5);
            WebElement seventhElement = successRecords.get(6);
            WebElement eightthElement = successRecords.get(7);
            WebElement NinthElement = successRecords.get(8);

            common.log("record Number under success tab --> " + fifthElement.getText());
            common.log("Lab/office value for a record -->" + sixthElement.getText());
            common.log("Division value -->" + seventhElement.getText());
            common.log("Valuation type value -->" + eightthElement.getText());
            common.log("Valuation Cat value -->" + NinthElement.getText());
			  			/*softAssert.assertEquals(missingRuleErrorMsg,errMsgOnOutputScreen,"verified the error message for the field on the output screen");
			  			softAssert.assertAll();*/
        } else {
            log("No record found");
        }

        common.log("delete the schema by clicking the ellipsis icon for schema under overview");
        common.findElement(overviewInDiw).click();
        common.pause(10);
        common.findElement(ellipsisIconForDiwSchemaUnderOverview).click();
        common.pause(10);

        common.log("delete the schema");
        common.waitUntilElementToBeVisible(deleteSchema);
        common.findElement(deleteSchema).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(confirmButton);
        common.findElement(confirmButton).click();

    }

}
