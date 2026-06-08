package Page;

import static org.junit.Assert.assertFalse;
import static org.testng.Assert.assertEquals;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
import Utils.Entity.LookUpRule;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class MaterialCreation extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    LookUpRule lookUpRule;
    public static String automationNumberLeadingZeros;
    public static String automationNumberRemoveLeadingSpace;
    public static String automationNumberAuthorizationGroup;
    public static String automationNumberCalculation;
    public static String automationNumberConcatenation;

    public MaterialCreation(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
    }

    /**
     * verify That Defaults Are Working In The Transaction Screen According To The
     * UserConfigured
     */
    public void verify_That_Defaults_Are_Working_In_The_Transaction_Screen_According_To_The_User_Configured() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(30);

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(30);
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(40);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.pause(20);
        common.waitUntilElementToBeVisible(flowList);

        if (common.isElementDisplayed(materialCreationRecord)) {
            common.findElementBy(materialCreationRecord, "Click on Material Creation option").click();

            common.waitUntilElementToBeVisible(materialType);

            common.waitUntilElementToBeVisible(addRowLanguageGrid);
            common.findElementBy(addRowLanguageGrid, "Click on Add row button in Language grid section").click();
            common.pause(30);
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();

            common.waitUntilElementToBeVisible(germanLanguage);
            common.findElementBy(germanLanguage, "Select German language from option").click();

            common.findElementBy(materialDescriptionFieldInput, "Enter material description").sendKeys("New Material");
            common.findElementBy(saveFormView, "Click on save on form view").click();

            common.waitUntilElementToBeVisible(germanLanguage);
        } else if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.findElementBy(sequentialMaterialOption, "Click on Sequential Material flow").click();

            common.waitUntilElementToBeVisible(materialType);
            String strMaterialType = common.findElement(materialType).getAttribute("value");
            common.log("Verified Material Type field: " + strMaterialType);

            String strMaterialGroup = common.findElement(materialGroup).getAttribute("value");
            common.log("Verified Material Group field: " + strMaterialGroup);

            String strIndustrySector = common.findElement(industrySec).getAttribute("value");
            common.log("Verified Industry sector field: " + strIndustrySector);


            common.findElementBy(xPlantMaterialStatusField, "Click on x-plant material status dropdown").click();
            common.findElement(xPlantMaterialStatusField).click();
            common.pause(30);
            common.waitUntilElementToBeVisible(dropValue);
            common.findElementBy(dropValue, "Select option from x-plant material status dropdown").click();

            common.findElementBy(materialDescriptionFieldInput, "Enter material description").sendKeys("New material");
        }
        if (common.isElementDisplayed(plantData0001)) {
            common.findElementBy(plantDataAddHierarchy, "Click on Plant Data - add... button").click();
            common.waitUntilElementToBeVisible(searchPlantData);
            common.findElementBy(searchPlantData, "Search value: PLANT 0001").sendKeys("PLANT 0001");
            common.pause(30);
            common.waitUntilElementToBeVisible(selectSearchedOption);
            common.findElementBy(selectSearchedOption, "Select searched option").click();
            common.waitUntilElementToBeVisible(applyBtn);
            common.findElementBy(applyBtn, "Click on Apply button").click();
        }

        common.pause(30);
        common.waitUntilElementToBeVisible(valuationDataAddHierarchy);

        if (common.isElementDisplayed(searchClassDropdown)) {
            common.findElementBy(searchClassDropdown, "Click on Search class dropdown").click();
            common.waitUntilElementToBeVisible(searchBoxClassDropdown);
            common.pause(30);
            common.findElementBy(searchBoxClassDropdown, "Click on Search box").click();
            common.pause(30);
            common.waitUntilElementToBeVisible(selectFirstValueClassDropdown);
            common.findElementBy(selectFirstValueClassDropdown, "Select first value").click();
            common.pause(30);
            common.waitUntilElementToBeVisible(firstOptionSearchClass);
            String strValueClassDropdown = common.findElement(firstOptionSearchClass).getText();
            common.log("Selected value: " + strValueClassDropdown);

            common.log("Verified generated attributes: " + typeAttributes + " & " + gritAttributes);
            common.assertElementPresent(typeAttributes);
            common.assertElementPresent(gritAttributes);
        }
        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(30);
        common.waitUntilElementToBeVisible(submitBtn);
        if (common.isElementDisplayed(errorMessage)) {
            common.log("Showing mandatory error");
            List<WebElement> webElements = driver.findElements(By.xpath("//p[@class='small ng-star-inserted']"));
            for (WebElement e : webElements) {
                common.pause(5);
                common.log("Error: " + e.getText());
            }
        }
        if (common.isElementPresent(planingCycleField)) {
            common.findElementBy(planingCycleField, "Fill planing cycle field").sendKeys("10");
            common.pause(30);
            common.findElementBy(addForecastHierarchy, "Click on Add for forecast parameters").click();
            common.pause(30);
            common.findElement(applyFilterButton).click();
            common.pause(30);
            common.waitUntilElementToBeVisible(lastForecastField);
            common.findElementBy(dnuFixedPeriods, "Fill DNU Fixed periods field").sendKeys("5");
            common.findElementBy(lastForecastField, "Fill last forecast field").sendKeys("10");
        }
        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(30);
        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);
        common.waitUntilElementToBeVisible(dataTab);
    }

    /**
     * verifying Data On Approve Transaction Screen
     */
    public void verifying_Data_On_Approve_Transaction_Screen() {
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.findElement(inboxMenu).click();
        common.findElement(inboxMenu).click();

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.findElement(firstActionIconForInbox).click();

        common.log("Click on approve");
        common.pause(20);
        common.waitUntilElementToBeVisible(approveBtn);
        common.findElement(approveBtn).click();
        common.pause(40);

        if (common.isElementDisplayed(plantData0001)) {
            common.findElementBy(plantData0001, "Verify Selected Plant data 'PLANT 0001'");
            common.findElementBy(valuationDataNA, "Verify Selected valuation data 'N.A -- Not Applicable'");
        }
        common.log("Click on Approve button");

        common.findElement(approveButton).click();
        common.pause(20);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Inbox menu verified");
    }

    public void verify_Created_Record_Which_Is_In_System_Status() {
        common.log("Click on Data tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.findElement(dataTab).click();
        common.refreshPage();

        common.waitUntilElementToBeVisible(materialMaster);
        common.log("Click on Material master from left nav");

        common.findElement(materialMaster).click();
        common.pause(30);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(30);
        }
        String materialMasterNumber = common.findElement(materialMasterNum).getText();
        common.log("Material master number is :" + materialMasterNumber);
        common.log("Set filter status as a system");
        common.findElement(statusFilter).sendKeys("System");
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();

        common.log("Click on edit");
        common.findElement(edit).click();
        common.pause(50);

        if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.findElementBy(sequentialMaterialOption, "Click on SequentialMaterial option").click();
            common.waitUntilElementToBeVisible(plantDataAddHierarchy);

            common.findElementBy(plantDataAddHierarchy, "Click on Add plant data hierarchy").click();
            common.waitUntilElementToBeVisible(plantDataOption0002);
            common.pause(40);
            if (common.isElementDisplayed(selectedHierarchy)) {
                common.log("Uncheck the selected hierarchy");
                common.jsClick(selectedHierarchy);
            }
            common.findElementBy(plantDataOption0002, "Select option '0002'").click();
            common.findElementBy(applyFilterButton, "Click on Apply button").click();
        } else {
            common.log("Click on material master creation process");
            common.findElement(materialCreationRecord).click();
            common.pause(20);
            common.waitUntilElementToBeVisible(headerData);
            common.pause(30);

            common.log("Select Industry Sector");
            common.waitUntilElementToBeVisible(industrySec);
            common.findElement(industrySec).click();
            common.pause(30);
            common.findElement(dropValue).click();

            common.waitUntilElementToBeVisible(plantDataAddHierarchy);

            common.findElementBy(plantDataAddHierarchy, "Click on Add plant data hierarchy").click();
            common.waitUntilElementToBeVisible(plantDataOption0002);

            if (common.isElementDisplayed(selectedHierarchy)) {
                common.findElementBy(selectedHierarchy, "Uncheck the selected hierarchy").click();
            }
            common.findElementBy(plantDataOption0002, "Select option '0002'").click();
            common.findElementBy(applyFilterButton, "Click on Apply button").click();
        }

        common.log("Click on save button");
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.findElement(uSaveBtn).click();
        common.pause(50);

        // if duplicate record appear then click on continue and something went occurred
        // then refresh page and submit again
        if (common.isDisplayed(duplicateRecordHeader) == true) {
            common.log("Duplicate records");
            common.findElement(continueDuplicateRecord).click();
        } else {
            common.log("No duplicate records");
        }

        if (common.isElementDisplayed(errorMessage)) {
            common.log("Showing mandatory error");
            List<WebElement> webElements = driver.findElements(By.xpath("//p[@class='small ng-star-inserted']"));
            for (WebElement e : webElements) {
                common.pause(5);
                common.log("Error: " + e.getText());
            }
        }
    }

    /**
     * Extend : To verify that user is able to save the record with the extension
     * process
     */
    public void verify_User_Is_Able_To_Save_The_Record_With_The_Extension_Process() throws InterruptedException {
        if (common.isElementDisplayed(sequentialHeader)) {
            if (common.isElementPresent(planingCycleField)) {
                common.findElementBy(planingCycleField, "Fill planing cycle field").sendKeys("10");
                common.pause(30);
                common.findElementBy(addForecastHierarchy, "Click on Add for forecast parameters").click();
                common.pause(30);
                common.findElement(applyFilterButton).click();
                common.pause(30);
                common.findElementBy(dnuFixedPeriods, "Fill DNU Fixed periods field").sendKeys("5");
                common.findElementBy(lastForecastField, "Fill last forecast field").sendKeys("10");
            }
            if (common.isElementDisplayed(unitOfWeightField)) {
                common.waitUntilElementToBeVisible(unitOfWeightField);
                common.scrollToElement(unitOfWeightField);
                common.pause(30);
                common.log("Click on Unit Of Weight dropdown");
                common.jsClick(unitOfWeightField);
                common.jsClick(unitOfWeightField);
                common.pause(30);
                common.waitUntilElementToBeVisible(dropValue1);
                common.findElementBy(dropValue1, "Select option").click();
                common.findElementBy(volumeUnitField, "Click on Volume Unit field").click();
                common.pause(30);
                common.waitUntilElementToBeVisible(dropValue);
                common.findElementBy(dropValue, "Select option").click();
            }
        } else {
            common.pause(30);
            common.waitUntilElementToBeVisible(addRowLanguageGrid);
            common.findElementBy(addRowLanguageGrid, "Click on Add row button in Language grid section").click();
            common.pause(30);
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();
            common.pause(30);
            common.waitUntilElementToBeVisible(germanLanguage);
            common.findElementBy(germanLanguage, "Select German language from option").click();

            common.findElementBy(materialDescriptionFieldInput, "Enter material description").sendKeys("Test");
            common.findElementBy(saveFormView, "Click on save on form view").click();
            common.waitUntilElementToBeVisible(germanLanguage);

            common.findElementBy(materialType, "Click on material type field").click();
            common.pause(30);
            common.findElementBy(dropValue3, "Select value from options").click();
            common.pause(30);

            common.findElementBy(materialGroup, "Click on material group field").click();
            common.pause(30);
            common.findElementBy(dropValue3, "Select value from options").click();
            common.pause(30);
        }
        common.log("Click on save button");
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.findElement(uSaveBtn).click();
        common.pause(2);

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);

        common.findElementBy(dataTab, "Verify Data tab available");
    }

    /**
     * verify That Exact Match Duplicacy Is Working For Material Creation
     */
    public void verify_That_Exact_Match_Duplicacy_Is_Working_For_Material_Creation() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);
        if (common.isElementDisplayed(errorMessage)) {
            common.waitUntilElementToBeVisible(errorMessage);
            common.log("Rule applied");
            String errorStr = common.findElement(errorMessage).getText();
            common.log("Error showing: " + errorStr);

            common.findElementBy(viewRecord, "Click on View record link text").click();

            common.pause(40);
            String duplicateRecordStr = common.findElement(duplicateRecords).getText();
            common.log("Duplicate Object number: " + duplicateRecordStr);
        } else {
            common.log("Rule not applied");
        }
    }

    public void duplicacy_Check_Is_Working_At_The_Time_Of_Copy_Event() {
        common.log("Click on Data tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.findElement(dataTab).click();
        common.pause(50);

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(30);
        }

        common.findElementBy(dataTab, "Click on Data tab").click();
        common.refreshPage();
        common.pause(20);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.findElement(statusFilter).sendKeys("System");
        common.pause(20);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();

        common.log("Click on copy");
        common.pause(10);
        common.waitUntilElementToBeVisible(copy);
        common.findElement(copy).click();
        common.pause(20);

        common.waitUntilElementToBeVisible(sequentialMaterialOption);
        common.findElementBy(sequentialMaterialOption, "Select Sequential Material").click();
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Header data verified");

        common.findElementBy(copyButton, "Click on Copy button").click();
        common.waitUntilElementToBeVisible(submitBtn);
        common.findElementBy(submitBtn, "Click on Submit button").click();
        common.pause(50);
        if (common.isElementDisplayed(errorMessage)) {

            common.log("Rule applied");
            common.waitUntilElementToBeVisible(errorMessage);
            String errorStr = common.findElement(errorMessage).getText();
            common.log("Error showing: " + errorStr);

            common.findElementBy(viewRecord, "Click on View record link text").click();
            common.pause(30);
            String duplicateRecordStr = common.findElement(duplicateRecords).getText();
            common.log("Duplicate Object number: " + duplicateRecordStr);
        } else {

            common.log("Rule not applied");
        }
    }

    /**
     * verify Duplicacy Is Working At Change Event
     */
    public void verify_Duplicacy_Is_Working_At_Change_Event() {
        common.log("Click on Data tab");
        common.waitUntilElementToBeVisible(dataTab);
        common.findElement(dataTab).click();

        common.pause(10);
        common.jsClick(dataTab);
        common.refreshPage();
        common.pause(20);

        common.waitUntilElementToBeVisible(materialMaster);
        common.log("Click on Material master from left nav");

        common.findElement(materialMaster).click();
        common.pause(50);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(30);
        }

        String materialMasterNumber = common.findElement(materialMasterNum).getText();
        common.log("Material master number is :" + materialMasterNumber);
        common.log("Set filter status as a system");
        common.findElement(statusFilter).sendKeys("System");
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();

        common.log("Click on edit");
        common.waitUntilElementToBeVisible(edit);
        common.findElement(edit).click();

        common.waitUntilElementToBeVisible(sequentialMaterialOption);
        common.findElementBy(sequentialMaterialOption, "Click on Sequential Material").click();
        common.waitUntilElementToBeVisible(saveButton);
        common.findElementBy(saveButton, "Click on Save").click();
        common.pause(50);

        if (common.isElementDisplayed(errorMessage)) {
            common.log("Rule applied");
            common.waitUntilElementToBeVisible(errorMessage);
            String errorStr = common.findElement(errorMessage).getText();
            common.log("Error showing: " + errorStr);

            common.findElementBy(viewRecord, "Click on View record link text").click();

            common.pause(30);
            String duplicateRecordStr = common.findElement(duplicateRecords).getText();
            common.log("Duplicate Object number: " + duplicateRecordStr);
        } else {
            common.log("Rule not applied");
        }
    }

    /**
     * check Duplicacy Is Working At The Time Of Approval From Reviewer
     */
    public void check_Duplicacy_Is_Working_At_The_Time_Of_Approval_From_Reviewer() {
        common.pause(30);
        common.refreshPage();

        common.log("Home tab opened");

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on inbox Menu");
        common.findElement(myReqTab).click();
        common.pause(50);

        if (common.isElementDisplayed(firstActionIconForInbox) == true) {
            common.waitUntilElementToBeVisible(firstActionIconForInbox);
            common.findElementBy(firstActionIconForInbox, "Click on first record action icon").click();
            common.pause(20);

            common.waitUntilElementToBeVisible(approveButtonApprover);
            common.findElementBy(approveButtonApprover, "Click on approve option").click();
            common.waitUntilElementToBeVisible(materialDescReviewer);

            if (common.isElementDisplayed(materialDescReviewer)) {
                common.findElementBy(materialDescReviewer, "Enter description").sendKeys("material desc");
                common.findElementBy(divisionField, "Select Division field").click();
                common.findElementBy(dropValue, "Select value").click();

                common.findElementBy(manufacturerField, "Enter Manufacturer number").sendKeys("54321");
                common.findElementBy(approveButtonReviewer, "Click on Approve").click();

                common.waitUntilElementToBeVisible(duplicateRecordFirst);

                String duplicateRecordStr = common.findElement(duplicateRecordFirst).getText();
                common.log("Duplicate Object number: " + duplicateRecordStr);
            } else {
                common.findElementBy(approveButtonReviewer, "Click on Approve").click();
                common.waitUntilElementToBeVisible(duplicateRecordFirst);

                String duplicateRecordStr = common.findElement(duplicateRecordFirst).getText();
                common.log("Duplicate Object number: " + duplicateRecordStr);
            }
        }
    }

    public void select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(30);

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(30);
        }
        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(50);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.pause(20);
        common.waitUntilElementToBeVisible(flowList);

        if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.findElementBy(sequentialMaterialOption, "Click on Sequential Material flow").click();

            common.waitUntilElementToBeVisible(materialType);

            common.findElementBy(xPlantMaterialStatusField, "Click on x-plant material status").click();
            common.findElement(xPlantMaterialStatusField).click();
            common.pause(20);
            common.waitUntilElementToBeVisible(dropValue);
            common.log("Select option");
            common.jsClick(dropValue);
        } else {
            common.waitUntilElementToBeVisible(materialCreationRecord);
            common.findElementBy(materialCreationRecord, "Click on Material Creation option").click();

            common.waitUntilElementToBeVisible(materialType);
            common.waitUntilElementToBeVisible(addRowLanguageGrid);
            common.findElementBy(addRowLanguageGrid, "Click on Add row button in Language grid section").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();

            common.waitUntilElementToBeVisible(germanLanguage);
            common.findElementBy(germanLanguage, "Select German language from option").click();

            common.findElementBy(materialDescriptionFieldInput, "Enter material description").sendKeys("Test");
            common.findElementBy(saveFormView, "Click on save on form view").click();

            common.waitUntilElementToBeVisible(germanLanguage);
        }
    }

    /**
     * verify UDR Rule Is Working Fine With Common Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_Common_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);
        if (common.isElementDisplayed(errorMessage)) {
            common.waitUntilElementToBeVisible(errorMessage);

            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);
        } else {
            common.log("Rule not applied");
        }
    }

    /**
     * verify UDR Rule Is Working Fine With Special Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_Special_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer, "Enter regex in Material description field").sendKeys("material$");

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);
        if (common.isElementDisplayed(errorMessage)) {
            common.waitUntilElementToBeVisible(errorMessage);

            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);
        } else {
            common.log("Rule not applied");
        }
    }

    /**
     * verify UDR Rule Is Working Fine With Numeric Range Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_Numeric_Range_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer, "Enter wrong numerical value in Material description field")
                .sendKeys("100");

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);
        if (common.isElementDisplayed(errorMessage)) {
            common.log("Rule applied");
            common.waitUntilElementToBeVisible(errorMessage);

            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);
            for (int i = 0; i <= 15; i++) {
                common.findElement(materialDescReviewer).sendKeys(Keys.BACK_SPACE);
            }
            common.findElementBy(materialDescReviewer,
                    "Enter valid numerical value between 0 TO 9 in Material description field").sendKeys("5");
            common.findElementBy(submitBtn, "Click on submit button").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        } else {
            common.log("Rule not applied");
            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        }
    }

    /**
     * verify UDR Rule Is Working Fine With EMPTY Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_EMPTY_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer, "Enter value in Material description field").sendKeys("qwerty");

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);

        if (common.isElementDisplayed(errorMessage)) {
            common.log("Rule applied");

            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);
            common.findElementBy(materialDescReviewer, "Remove value from in Material description field").click();
            common.pause(30);
            common.log("Remove value from in Material description field");
            for (int i = 0; i < 10; i++) {
                common.findElement(materialDescReviewer).sendKeys(Keys.BACK_SPACE);
            }
            common.pause(20);
            common.findElementBy(submitBtn, "Click on submit button").click();
            common.pause(50);

            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        } else {
            common.log("Rule not applied");
            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        }
    }

    /**
     * verify UDR Rule Is Working Fine With ENDSWITH Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_ENDSWITH_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer, "Enter value in Material description field").sendKeys("qwerty");

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);

        if (common.isElementDisplayed(errorMessage)) {
            common.log("Rule applied");
            common.waitUntilElementToBeVisible(errorMessage);

            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);
            common.pause(50);
            common.findElementBy(materialDescReviewer, "Remove value from in Material description field").click();
            common.pause(30);
            common.findElementBy(materialDescReviewer, "Add '.' after value in Material description field")
                    .sendKeys(".");

            common.findElementBy(submitBtn, "Click on submit button").click();

            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        } else {
            common.log("Rule not applied");
            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        }
    }

    /**
     * verify UDR Rule Is Working Fine With LENGTH Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_LENGTH_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer, "Enter value in Material description field").sendKeys("qwerty");

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);

        if (common.isElementDisplayed(errorMessage)) {
            common.waitUntilElementToBeVisible(errorMessage);
            common.log("Rule applied");
            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);

            common.findElementBy(materialDescReviewer, "Click on Material description field").click();
            common.pause(50);
            common.findElementBy(materialDescReviewer, "Enter 10 length value from in Material description field")
                    .sendKeys("1234");
            common.findElementBy(submitBtn, "Click on submit button").click();
            common.pause(3);

            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        } else {
            common.log("Rule not applied");
            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        }
    }

    /**
     * verify UDR Rule Is Working Fine With LESS THAN/LESS THAN EQUAL Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_LESS_THAN_LESS_THAN_EQUAL_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer, "Enter numeric value greater than 10 in Material description field")
                .sendKeys("15");
        common.pause(50);

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(40);

        if (common.isElementDisplayed(errorMessage)) {
            common.log("Rule applied");
            common.waitUntilElementToBeVisible(errorMessage);

            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);

            common.findElementBy(materialDescReviewer, "Click on Material description field").click();
            common.pause(30);
            for (int i = 0; i <= 15; i++) {
                common.findElement(materialDescReviewer).sendKeys(Keys.BACK_SPACE);
            }
            common.findElementBy(materialDescReviewer, "Enter numeric value less than 10 in Material description field")
                    .sendKeys("5");
            common.findElementBy(submitBtn, "Click on submit button").click();
            common.pause(3);

            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        } else {
            common.log("Rule not applied");

            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        }
    }

    /**
     * verify UDR Rule Is Working Fine With GREATER THAN/GREATER THAN EQUAL
     * Operators
     */
    public void verify_UDR_Rule_Is_Working_Fine_With_GREATER_THAN_GREATER_THAN_EQUAL_Operators() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer, "Enter numeric value less than 10 in Material description field")
                .sendKeys("08");
        common.pause(20);

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);

        if (common.isElementDisplayed(errorMessage)) {
            common.waitUntilElementToBeVisible(errorMessage);
            common.log("Rule applied");

            String errorStr = common.findElement(errorsForRule).getText();
            common.log("Error showing for UDR rule: " + errorStr);

            common.findElementBy(materialDescReviewer, "Click on Material description field").click();
            common.pause(50);
            for (int i = 0; i <= 15; i++) {
                common.findElement(materialDescReviewer).sendKeys(Keys.BACK_SPACE);
            }
            common.findElementBy(materialDescReviewer,
                    "Enter numeric value greater than 10 in Material description field").sendKeys("15");
            common.findElementBy(submitBtn, "Click on submit button").click();
            common.pause(3);
            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        } else {
            common.log("Rule not applied");
            common.waitUntilElementToBeVisible(successMessageToast);
            String successStr = common.findElement(successMessageToast).getText();
            common.log("Message display: " + successStr);
        }
    }

    /**
     * verify Transformation Rule Is Working Fine With Add leading Zeros
     *
     * @throws InterruptedException
     * @throws IOException
     */
    public void verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zeros(SoftAssert softAssert)
            throws InterruptedException, IOException {
        select_Transformation_Rules();

        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 250);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Material Type");
        common.jsClick(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(getMaterialType.get(0));
        common.pause(25);
        common.jsClick(sparePartOption);
        transformationRules
                .setMaterialtype(common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));
        common.log("Selected Material Type: "
                + common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterMaterialGroupTranformationRules, 250);
        ArrayList<String> getMaterialGroupValue = Common.getColumnDataComponentTestData("Material_master",
                "Material Group");
        common.jsClick(enterMaterialGroupTranformationRules);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(getMaterialGroupValue.get(0));
        common.pause(15);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setMaterialGroup(common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));
        common.log("Selected Material Group: "
                + common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterIndustrySectorTranformationRules, 250);
        ArrayList<String> getIndustrySectorValue = Common.getColumnDataComponentTestData("Material_master",
                "Industry Sector");
        common.jsClick(enterIndustrySectorTranformationRules);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(getIndustrySectorValue.get(0));
        common.pause(15);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setIndustrySector(common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));
        common.log("Selected Industry Sector: "
                + common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, automationNumber, 250);
        automationNumberLeadingZeros = common.generateRandomNumber(8);
        common.findElement(automationNumber).sendKeys(automationNumberLeadingZeros);
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        transformationRules.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(driver, enterVolumeUnitTranformationRules, 250);
        ArrayList<String> getVolumeUnitForms = Common.getColumnDataComponentTestData("Material_master", "Volume Unit");
        common.jsClick(enterVolumeUnitTranformationRules);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(getVolumeUnitForms.get(0));
        common.pause(15);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setVolumeUnit(common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));
        common.log(
                "Selected Volume Unit: " + common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterUnitOfWeightTranformationRules, 250);
        ArrayList<String> getUnitWeight = Common.getColumnDataComponentTestData("Material_master", "Unit of weight");
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(getUnitWeight.get(0));
        common.pause(15);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setUnitOfWeight(common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));
        common.log("Select Unit of  Weight: "
                + common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterOldMaterialNumberTranformationRules, 250);
        ArrayList<String> getMaterialNumber = Common.getColumnDataComponentTestData("Material_master",
                "Old Material Number");
        common.findElement(enterOldMaterialNumberTranformationRules).sendKeys(getMaterialNumber.get(0));
        transformationRules.setOldMaterialNumber(
                common.findElement(enterOldMaterialNumberTranformationRules).getAttribute("value"));
        common.log("Selected Old  Material Number: "
                + common.findElement(enterOldMaterialNumberTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterNetWeightTranformationRules, 250);
        ArrayList<String> getNetWeight = Common.getColumnDataComponentTestData("Material_master", "Net weight");
        common.findElement(enterNetWeightTranformationRules).sendKeys(getNetWeight.get(0));

        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);

        common.jsClick(clickDivisionTranformationRules);
        common.jsClick(clickExternalMaterialTranformationRules);
        common.jsClick(clickDivisionTranformationRules);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);

        common.waitForElementToBeClickable(driver, enterGeneralItemCategoryGroupTranformationRules, 250);
        ArrayList<String> getGeneralItems = Common.getColumnDataComponentTestData("Material_master",
                "General Item Cat. Group");
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(getGeneralItems.get(0));
        common.pause(15);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setGeneralItem(
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));
        common.log("Selected General Item cat Group: "
                + common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));

        common.pause(15);
        transformationRules.setNetWeight(common.findElement(enterNetWeightTranformationRules).getAttribute("value"));
        common.log("Select Net Weight  Number: "
                + common.findElement(enterNetWeightTranformationRules).getAttribute("value"));

//		common.pause(50);
//
//		String zeroCountOldMaterialNumber = common.findElement(enterOldMaterialNumberTranformationRules)
//				.getAttribute("value");
//		final int longStringLength = zeroCountOldMaterialNumber.length();
//		int digitCount = common.countDigits(zeroCountOldMaterialNumber);
//
//		common.log("Verifying Old material number count does not increase 18");
//		assertEquals(longStringLength, digitCount, "Total lenght count is: " + zeroCountOldMaterialNumber.length());
//
//		String zeroCountNetWeight = common.findElement(enterNetWeightTranformationRules).getAttribute("value");
//		common.log("Verifying Zero is being removed from Net Weight Transformation Rules");
//		if (zeroCountNetWeight.startsWith("0")) {
//			assertFalse("Zero is still at begning. This will fail!", true);
//		} else {
//			common.log("Zero has been removed: " + zeroCountNetWeight);
//		}

        common.waitForElementToBeClickable(driver, submitBtn, 250);
        common.jsClick(submitBtn);
        common.pause(250);

        verify_View_Process_For_A_Record(softAssert);
    }

    /**
     * verify Transformation Rule Is Working Fine With Remove Leading Zeros
     */
    public void verify_Transformation_Rule_Is_Working_Fine_With_Remove_Leading_Zeros() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.findElementBy(materialDescReviewer,
                "Enter value with zeros in Material description field : 00000material").sendKeys("00000material");
        common.pause(20);
        common.findElement(filterMaterialDesc).click();
        common.findElement(filterMaterialDesc).click();
        common.pause(20);
        common.findElementBy(submitBtn, "Click on submit button").click();

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);
    }

    public void verify_Description_on_Summary_Page() {
        common.refreshPage();
        common.waitUntilElementToBeVisible(dataTab);
        common.findElement(dataTab).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action button for first value").click();
        common.findElementBy(summaryOption, "Click on Summary option").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(sequentialMaterialOption);
        common.findElementBy(sequentialMaterialOption, "Click on sequentialMaterial option").click();
        common.pause(50);

        String strDescription = common.findElementBy(materialDescReviewer, "Get value from material description field")
                .getAttribute("value");
        common.log("Value of Material description field: " + strDescription);
        if (strDescription.contains("0")) {
            common.log("Rule applied");
        } else {
            common.log("Rule not applied");
        }
    }

    public void verify_Remove_Leading_Zeros_From_Description_on_Summary_Page() {
        common.refreshPage();
        common.waitUntilElementToBeVisible(dataTab);
        common.findElement(dataTab).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {

            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action button for first value").click();
        common.findElementBy(summaryOption, "Click on Summary option").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(sequentialMaterialOption);
        common.findElementBy(sequentialMaterialOption, "Click on sequentialMaterial option").click();
        common.pause(30);

        common.waitUntilElementToBeVisible(materialDescReviewer);
        String strDescription = common.findElementBy(materialDescReviewer, "Get value from material description field")
                .getAttribute("value");
        common.log("Value of Material description field: " + strDescription);
        if (!strDescription.contains("0")) {
            common.log("Rule applied");
        } else {
            common.log("Rule not applied");
        }
    }

    public void verify_Description_Field_For_ConstantValue_on_Summary_Page() {
        common.refreshPage();
        common.waitUntilElementToBeVisible(dataTab);
        common.findElement(dataTab).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action button for first value").click();
        common.findElementBy(summaryOption, "Click on Summary option").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(sequentialMaterialOption);
        common.findElementBy(sequentialMaterialOption, "Click on sequentialMaterial option").click();
        common.pause(50);

        common.waitUntilElementToBeVisible(materialDescReviewer);
        String strDescription = common.findElementBy(materialDescReviewer, "Get value from material description field")
                .getAttribute("value");
        common.log("Value of Material description field: " + strDescription);

        if (strDescription.contains("QA")) {
            common.log("Rule applied");
        } else {
            common.log("Rule not applied");
        }
    }

    /**
     * verify Description Generator Short And Long Description Should Auto Populate
     */
    public void verify_Description_Generator_Short_And_Long_Description_Should_Auto_Populate() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(50);

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(30);
        }

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(50);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.pause(20);
        common.waitUntilElementToBeVisible(flowList);

        if (common.isElementDisplayed(materialCreationRecord)) {
            common.findElementBy(materialCreationRecord, "Click on Material Creation option").click();

            common.waitUntilElementToBeVisible(materialType);

            common.waitUntilElementToBeVisible(addRowLanguageGrid);
            common.findElementBy(addRowLanguageGrid, "Click on Add row button in Language grid section").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();

            common.waitUntilElementToBeVisible(germanLanguage);
            common.findElementBy(germanLanguage, "Select German language from option").click();

            common.findElementBy(materialDescriptionFieldInput, "Enter material description").sendKeys("Test");
            common.findElementBy(saveFormView, "Click on save on form view").click();

            common.waitUntilElementToBeVisible(germanLanguage);
        } else if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.findElementBy(sequentialMaterialOption, "Click on Sequential Material flow").click();

            common.waitUntilElementToBeVisible(materialType);

            common.findElementBy(xPlantMaterialStatusField, "Click on x-plant material status").click();
            common.findElement(xPlantMaterialStatusField).click();

            common.pause(20);
            common.waitUntilElementToBeVisible(dropValue);
            common.log("Select option");
            common.jsClick(dropValue);
        }
        common.pause(30);
        if (!common.isElementDisplayed(classField)) {
            common.log("Click on Generate description button");
            common.jsClick(generateDesc);
        }
        common.pause(50);
        common.findElementBy(classField, "Click on class dropdown").click();
        common.waitUntilElementToBeVisible(bearingBallClassOption);
        common.findElementBy(bearingBallClassOption, "Select Bearing-Ball option").click();

        common.pause(30);
        common.waitUntilElementToBeVisible(typeField);
        common.findElementBy(typeField, "Click on Type dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.pause(30);
        common.findElementBy(widthField, "Click on Width dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.pause(30);
        common.findElementBy(seriesField, "Click on Series dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.pause(30);
        common.findElementBy(insideDiameterField, "Click on INSIDE DIAMETER dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(outsideDiameterField, "Click on OUTSIDE DIAMETER dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(cageMaterialField, "Click on CAGE MATERIAL dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(manufacturerFieldDesc, "Click on MANUFACTURER dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.pause(30);
        common.findElementBy(modelNumberField, "Enter value in Model number field").sendKeys("34567");

        common.findElementBy(rowField, "Click on ROW dropdown").click();
        common.findElementBy(dropValue, "Select value").click();
        common.pause(30);
        common.findElementBy(partNumberField, "Enter value in part number field").sendKeys("54321");
        common.pause(30);

        common.findElement(partNumberLabel).click();
        common.findElement(partNumberLabel).click();
        common.pause(50);

        common.findElementBy(generateDescriptionLabel, "Click on Generate description label").click();
        common.pause(50);
        String shortDescStr = common.findElement(shortDescriptionField).getAttribute("value");
        common.log("Short Description auto populate: " + shortDescStr);

        String longDescStr = common.findElement(longDescriptionField).getAttribute("value");
        common.log("Long Description auto populate: " + longDescStr);

        common.findElementBy(submitBtn, "Click on submit button").click();
        common.pause(50);

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);
        common.waitUntilElementToBeVisible(dataTab);
    }

    /**
     * verify Description Generator Language Grid And PO Text Grid Should Be
     * AutoPopulate
     */
    public void verify_Description_Generator_Language_Grid_And_PO_Text_Grid_Should_Be_Auto_Populate() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(50);

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(50);
        }
        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(50);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(newRecordBtn);
        common.log("Click on add new record button");
        WebElement newButton = common.findElement(newRecordBtn);
        newButton.click();
        common.pause(20);
        common.waitUntilElementToBeVisible(flowList);
        if (common.isElementDisplayed(materialCreationRecord)) {
            common.findElementBy(materialCreationRecord, "Click on Material Creation option").click();

            common.waitUntilElementToBeVisible(materialType);

            common.waitUntilElementToBeVisible(addRowLanguageGrid);
            common.findElementBy(addRowLanguageGrid, "Click on Add row button in Language grid section").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();

            common.waitUntilElementToBeVisible(germanLanguage);
            common.findElementBy(germanLanguage, "Select German language from option").click();

            common.findElementBy(materialDescriptionFieldInput, "Enter material description").sendKeys("Test");
            common.findElementBy(saveFormView, "Click on save on form view").click();

            common.waitUntilElementToBeVisible(germanLanguage);
        } else if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.findElementBy(sequentialMaterialOption, "Click on Sequential Material flow").click();

            common.waitUntilElementToBeVisible(materialType);

            common.findElementBy(xPlantMaterialStatusField, "Click on x-plant material status").click();
            common.findElement(xPlantMaterialStatusField).click();
            common.pause(20);
            common.waitUntilElementToBeVisible(dropValue);
            common.log("Select option");
            common.jsClick(dropValue);
        }
        common.pause(50);
        if (!common.isElementDisplayed(classField)) {
            common.log("Click on Generate description button");
            common.jsClick(generateDesc);
        }
        common.waitUntilElementToBeVisible(classField);
        common.findElementBy(classField, "Click on class dropdown").click();
        common.waitUntilElementToBeVisible(bearingBallClassOption);
        common.findElementBy(bearingBallClassOption, "Select Bearing-Ball option").click();

        common.pause(50);
        common.findElementBy(typeField, "Click on Type dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(widthField, "Click on Width dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(seriesField, "Click on Series dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.pause(50);
        common.findElementBy(insideDiameterField, "Click on INSIDE DIAMETER dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(outsideDiameterField, "Click on OUTSIDE DIAMETER dropdown").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(dropValue);
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(cageMaterialField, "Click on CAGE MATERIAL dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(manufacturerFieldDesc, "Click on MANUFACTURER dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.pause(20);
        common.waitUntilElementToBeVisible(modelNumberField);
        common.findElementBy(modelNumberField, "Enter value in Model number field").sendKeys("34567");

        common.findElementBy(rowField, "Click on ROW dropdown").click();
        common.findElementBy(dropValue, "Select value").click();

        common.findElementBy(partNumberField, "Enter value in part number field").sendKeys("54321");
        common.pause(40);
        common.jsClick(materialDescReviewer);
        common.pause(50);

        if (!common.isElementDisplayed(classField)) {
            common.log("Click on Generate description button");
            common.jsClick(generateDesc);
        }
        common.pause(50);
        String shortDescStr = common.findElement(shortDescriptionField).getAttribute("value");
        common.log("Short Description auto populate: " + shortDescStr);

        String longDescStr = common.findElement(longDescriptionField).getAttribute("value");
        common.log("Long Description auto populate: " + longDescStr);

        List<WebElement> languageDescription = driver.findElements(By.xpath(
                "//div[contains(text(),'Material Description')]//..//..//..//..//..//..//lib-input[1]//div[1]//div//input[1]"));
        for (WebElement e : languageDescription) {
            common.log("Language Grid Material descriptions: " + e.getAttribute("value"));
        }
        common.findElementBy(submitBtn, "Click on submit button").click();

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);
        common.waitUntilElementToBeVisible(dataTab);
    }

    /**
     * Creation - verify Mandatory Field On Execution Page At Edit Time
     */
    public void verify_Mandatory_Field_On_Execution_Page_At_Edit_Time() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.waitUntilElementToBeVisible(materialMaster);

        common.log("Click on Material master from left nav");

        common.findElement(materialMaster).click();
        common.pause(50);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(30);
        }
        String materialMasterNumber = common.findElement(materialMasterNum).getText();
        common.log("Material master number is :" + materialMasterNumber);
        common.log("Set filter status as a system");
        common.findElement(statusFilter).sendKeys("System");
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();

        common.log("Click on edit");
        common.findElement(edit).click();
        common.pause(50);

        if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.pause(50);
            common.findElementBy(sequentialMaterialOption, "Click on SequentialMaterial option").click();
        } else {
            common.log("Click on material master creation process");
            common.findElement(materialCreationRecord).click();
            common.pause(30);
            common.waitUntilElementToBeVisible(headerData);
            common.pause(50);
            if (common.isElementDisplayed(actionIconGrid)) {
                common.findElementBy(actionIconGrid, "Click on action icon for added language").click();
                common.waitUntilElementToBeVisible(deleteRowOption);
                common.findElementBy(deleteRowOption, "Click on delete row option").click();
                common.pause(50);
            }
        }
        common.waitUntilElementToBeVisible(plantDataAddHierarchy);
        common.findElementBy(plantDataAddHierarchy, "Click on Add Plant data").click();
        common.pause(30);
        common.waitUntilElementToBeVisible(searchPlantData);
        if (common.isElementDisplayed(selectedHierarchy)) {
            common.log("Uncheck the selected hierarchy");
            common.jsClick(selectedHierarchy);
        }
        common.findElementBy(searchPlantData, "Enter value 0002").sendKeys("0002");
        common.waitUntilElementToBeVisible(searchedPantValue);
        common.pause(50);
        common.findElementBy(searchedPantValue, "Select searched value").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(applyFilterButton);
        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(20);

        common.waitUntilElementToBeVisible(filterMaterialDesc);
        common.findElement(filterMaterialDesc).click();
        common.findElement(filterMaterialDesc).click();

        common.log("Click on save button");
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.findElement(uSaveBtn).click();
        common.pause(50);

        if (common.isElementDisplayed(followingErrorToProceed)) {
            common.assertElementPresent(followingErrorToProceed);
            common.waitUntilElementToBeVisible(errors);

            String strError = common.findElement(errors).getText();
            common.log("Error: " + strError);
        }
    }

    /**
     * Extend - verify Able To Extend Multiple Similar Child Hierarchies At The Same
     * Time
     */
    public void verify_Able_To_Extend_Multiple_Similar_Child_Hierarchies_At_The_Same_Time() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.waitUntilElementToBeVisible(materialMaster);

        common.log("Click on Material master from left nav");

        common.findElement(materialMaster).click();
        common.pause(50);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(30);
        }
        String materialMasterNumber = common.findElement(materialMasterNum).getText();
        common.log("Material master number is :" + materialMasterNumber);
        common.log("Set filter status as a system");
        common.findElement(statusFilter).sendKeys("System");
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action icon for first value").click();

        common.log("Click on edit");
        common.findElement(edit).click();
        common.pause(50);

        if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.pause(50);
            common.findElementBy(sequentialMaterialOption, "Click on SequentialMaterial option").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(plantDataAddHierarchy);
            common.findElementBy(plantDataAddHierarchy, "Click on Add Plant data").click();
            common.waitUntilElementToBeVisible(searchPlantData);
            if (common.isElementDisplayed(selectedHierarchy)) {
                common.findElementBy(selectedHierarchy, "Uncheck the selected hierarchy").click();
            }
            common.findElementBy(searchPlantData, "Enter value 0002").sendKeys("0002");
            common.waitUntilElementToBeVisible(searchedPantValue);
            common.pause(50);
            common.findElementBy(searchedPantValue, "Select searched value").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(applyFilterButton);
            common.findElementBy(applyFilterButton, "Click on apply button").click();
            common.pause(50);

            common.findElementBy(storageDataAdd, "Click on Storage Data add button").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(firstOptionFromHierarchy);
            common.findElementBy(firstOptionFromHierarchy, "Select first option from list").click();
            common.findElementBy(applyFilterButton, "Click on apply button").click();
            common.pause(50);

            common.findElementBy(valuationDataAddHierarchy, "Click on Valuation Data add button").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(firstOptionFromHierarchy);
            common.findElementBy(firstOptionFromHierarchy, "Select first option from list").click();
            common.findElementBy(applyFilterButton, "Click on apply button").click();
            common.pause(50);

            if (common.isElementPresent(planingCycleField)) {
                common.findElementBy(planingCycleField, "Fill planing cycle field").sendKeys("10");
                common.pause(50);
                common.findElementBy(addForecastHierarchy, "Click on Add for forecast parameters").click();
                common.pause(20);
                common.waitUntilElementToBeVisible(applyFilterButton);
                common.findElement(applyFilterButton).click();
                common.pause(50);
                common.findElementBy(dnuFixedPeriods, "Fill DNU Fixed periods field").sendKeys("5");
                common.pause(10);
                common.waitUntilElementToBeVisible(lastForecastField);
                common.findElementBy(lastForecastField, "Fill last forecast field").sendKeys("10");
            }
        } else {
            common.log("Click on material master creation process");
            common.findElement(materialCreationRecord).click();
            common.pause(20);
            common.waitUntilElementToBeVisible(headerData);
            common.waitUntilElementToBeVisible(plantDataAddHierarchy);
            common.findElementBy(plantDataAddHierarchy, "Click on Add Plant data").click();
            common.waitUntilElementToBeVisible(searchPlantData);
            common.pause(50);
            if (common.isElementDisplayed(selectedHierarchy)) {
                common.findElementBy(selectedHierarchy, "Uncheck the selected hierarchy").click();
            }
            common.findElementBy(searchPlantData, "Enter value 0002").sendKeys("0002");
            common.waitUntilElementToBeVisible(searchedPantValue);
            common.pause(50);
            common.findElementBy(searchedPantValue, "Select searched value").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(applyFilterButton);
            common.findElementBy(applyFilterButton, "Click on apply button").click();
            common.pause(20);

            common.waitUntilElementToBeVisible(storageDataAdd);
            common.findElementBy(storageDataAdd, "Click on Storage Data add button").click();
            common.pause(50);
            common.findElementBy(firstOptionFromHierarchy, "Select first option from list").click();
            common.findElementBy(applyFilterButton, "Click on apply button").click();
            common.pause(20);

            common.waitUntilElementToBeVisible(valuationDataAddHierarchy);
            common.findElementBy(valuationDataAddHierarchy, "Click on Valuation Data add button").click();
            common.pause(50);
            common.findElementBy(firstOptionFromHierarchy, "Select first option from list").click();
            common.findElementBy(applyFilterButton, "Click on apply button").click();
            common.pause(50);

            common.log("Click on save button");
            common.waitUntilElementToBeVisible(uSaveBtn);
            common.findElement(uSaveBtn).click();
            common.pause(50);

            if (common.isElementDisplayed(actionIconGrid)) {
                common.findElementBy(actionIconGrid, "Click on action icon for added language").click();
                common.waitUntilElementToBeVisible(deleteRowOption);
                common.findElementBy(deleteRowOption, "Click on delete row option").click();
                common.pause(20);
            }
            common.waitUntilElementToBeVisible(addRowLanguageGrid);
            common.findElementBy(addRowLanguageGrid, "Click on Add row button in Language grid section").click();
            common.pause(20);
            common.waitUntilElementToBeVisible(languageInput);
            common.findElementBy(languageInput, "Click on Language dropdown").click();

            common.waitUntilElementToBeVisible(germanLanguage);
            common.findElementBy(germanLanguage, "Select German language from option").click();

            common.findElementBy(materialDescriptionFieldInput, "Enter material description").sendKeys("Test");
            common.findElementBy(saveFormView, "Click on save on form view").click();
            common.waitUntilElementToBeVisible(germanLanguage);

            common.findElementBy(materialType, "Click on material type field").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(dropValue3);
            common.findElementBy(dropValue3, "Select value from options").click();
            common.pause(50);

            common.findElementBy(materialGroup, "Click on material group field").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(dropValue3);
            common.findElementBy(dropValue3, "Select value from options").click();
            common.pause(50);
        }
        common.log("Click on save button");
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.findElement(uSaveBtn).click();
        common.pause(50);

        if (common.isElementDisplayed(followingErrorToProceed)) {
            common.assertElementPresent(followingErrorToProceed);
            common.waitUntilElementToBeVisible(errors);

            String strError = common.findElement(errors).getText();
            common.log("Error: " + strError);
        }
    }

    public void verifyTransformationRuleOfTypeEMPTYSPACEWithRemoveLeadingSpacesOnTransactionPage() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.pause(50);
        common.findElementBy(materialDescReviewer, "Enter value in material description field with leading spaces")
                .sendKeys("        Test");
        String value1 = common.findElement(materialDescReviewer).getAttribute("value");
        common.log("value of description field: " + value1);

        common.pause(50);
        common.findElementBy(filterMaterialDesc, "Click on material description label").click();
        common.findElement(filterMaterialDesc).click();
        common.pause(50);
        String value2 = common.findElement(materialDescReviewer).getAttribute("value");
        common.log("new value of description field: " + value2);

        if (value1.equals(value2)) {
            common.log("Rule not applied");
            common.log("Leading spaces removed");
        } else {
            common.log("Rule applied");
        }
        common.findElementBy(submitBtn, "Click on submit button").click();

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);
        common.waitUntilElementToBeVisible(dataTab);
    }

    public void verify_Transformation_Rule_Of_Type_EMPTY_SPACE_With_Remove_Trailing_Spaces_On_Transaction_Page() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.pause(50);
        common.findElementBy(materialDescReviewer, "Enter value in material description field with leading spaces")
                .sendKeys("Test          ");
        String value1 = common.findElement(materialDescReviewer).getAttribute("value");
        common.log("value of description field: " + value1);

        common.pause(50);
        common.findElementBy(filterMaterialDesc, "Click on material description label").click();
        common.pause(50);
        String value2 = common.findElement(materialDescReviewer).getAttribute("value");
        common.log("new value of description field: " + value2);

        if (value1.equals(value2)) {
            common.log("Rule not applied");
            common.log("Trailing spaces removed");
        } else {
            common.log("Rule applied");
        }
        common.findElementBy(submitBtn, "Click on submit button").click();

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);
        common.waitUntilElementToBeVisible(dataTab);
    }

    public void verify_Transformation_Rule_Of_Type_EMPTY_SPACE_With_Remove_All_Spaces_On_Transaction_Page() {
        select_Flow_And_Fill_Mandatory_Fields_From_Material_Master_Dataset();
        common.pause(50);
        common.findElementBy(materialDescReviewer, "Enter value in material description field with spaces")
                .sendKeys("Test  test  test ");
        String value1 = common.findElement(materialDescReviewer).getAttribute("value");
        common.log("value of description field: " + value1);

        common.pause(50);
        common.findElementBy(filterMaterialDesc, "Click on material description label").click();
        common.pause(20);
        common.waitUntilElementToBeVisible(materialDescReviewer);
        String value2 = common.findElement(materialDescReviewer).getAttribute("value");
        common.log("new value of description field: " + value2);

        if (value1.equals(value2)) {
            common.log("Rule not applied");
            common.log("All spaces removed");
        } else {
            common.log("Rule applied");
        }
        common.findElementBy(submitBtn, "Click on submit button").click();

        common.waitUntilElementToBeVisible(successMessageToast);
        String successStr = common.findElement(successMessageToast).getText();
        common.log("Message display: " + successStr);
        common.waitUntilElementToBeVisible(dataTab);
    }

    public void verify_Transformation_Rule_Of_Type_Concatenation_With_Remove_All_Spaces_On_Transaction_Page(SoftAssert softAssert) throws IOException, InterruptedException {
        select_Transformation_Rules();
        common.pause(80);

        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Material Type");
        common.pause(20);
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(getMaterialType.get(0));
        common.pause(25);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setMaterialtype(common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));
        common.log("Selected Material Type: "
                + common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));

        ArrayList<String> getMaterialGroupValue = Common.getColumnDataComponentTestData("Material_master",
                "Material Group");
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(getMaterialGroupValue.get(0));
        common.pause(30);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.ENTER);
        common.pause(20);
        common.waitUntilElementToBeVisible(enterMaterialGroupTranformationRules);
        transformationRules
                .setMaterialGroup(common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));
        common.log("Selected Material Group: "
                + common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));

        ArrayList<String> getIndustrySectorValue = Common.getColumnDataComponentTestData("Material_master",
                "Industry Sector");
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(getIndustrySectorValue.get(0));
        common.pause(30);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.ENTER);
        common.pause(5);
        transformationRules
                .setIndustrySector(common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));
        common.log("Selected Industry Sector: "
                + common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));

        common.pause(30);
        common.waitUntilElementToBeVisible(automationNumber);
        automationNumberConcatenation = common.generateRandomNumber(8);
        common.findElement(automationNumber).sendKeys(automationNumberConcatenation);
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        transformationRules.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        ArrayList<String> getGeneralItems = Common.getColumnDataComponentTestData("Material_master",
                "General Item Cat. Group");
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(getGeneralItems.get(0));
        common.pause(30);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setGeneralItem(
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));
        common.log("Selected General Item cat Group: "
                + common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));

        ArrayList<String> getUnitWeight = Common.getColumnDataComponentTestData("Material_master", "Unit of weight");
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(getUnitWeight.get(0));
        common.pause(10);
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        transformationRules
                .setUnitOfWeight(common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));
        common.log("Select Unit of  Weight: "
                + common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));

        ArrayList<String> labOffice = Common.getColumnDataComponentTestData("Material_master", "Lab Office");
        common.waitUntilElementToBeVisible(ddnLabOffice);
        common.findElement(ddnLabOffice).sendKeys(labOffice.get(0));
        common.waitUntilElementToBeVisible(dropValue1);
        common.jsClick(dropValue1);
        common.pause(10);
        transformationRules
                .setLabOfficeValue(common.findElement(libChipValue001).getText());
        common.log("Select Lab/Office : "
                + common.findElement(libChipValue001).getText());

        Thread.sleep(5000);
        common.scrollToElement(enterQualityView);
        common.pause(3);
        ArrayList<String> qualityView = Common.getColumnDataComponentTestData("Material_master", "Quality View");
        common.findElement(enterQualityView).sendKeys(qualityView.get(0));
        transformationRules.setQualityViewValue(qualityView.get(0));
        common.log("Value under Quality View is: " + qualityView.get(0));

        Thread.sleep(5000);
        ArrayList<String> getVolumeUnitInForms = Common.getColumnDataComponentTestData("Material_master",
                "Volume Unit");
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(getVolumeUnitInForms.get(0));
        common.pause(15);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.ENTER);
        common.pause(15);
        transformationRules.setVolumeUnit(common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));
        common.log(
                "Selected Volume Unit: " + common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));

        common.log("Base View is: " + common.findElement(baseView).getAttribute("value"));

        common.pause(15);
        common.waitUntilElementToBeVisible(submitBtn);
        common.jsClick(submitBtn);

        common.pause(30);
        dataTab.click();
        common.log("Verified data tab");
        verify_View_Process_For_A_Record(softAssert);
    }

    public void verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Initiator() throws IOException, InterruptedException {

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(20);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonTransformationRule);
        common.jsClick(buttonTransformationRule);
        common.log("Click on transformation rule");

        common.pause(20);
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules);
        common.pause(15);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
//        assertEquals(transformationRules.getGeneralItem(),
//                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
//                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        ArrayList<String> labOffice = Common.getColumnDataComponentTestData("Material_master", "Lab Office");
        ArrayList<String> qualityView = Common.getColumnDataComponentTestData("Material_master", "Quality View");

        common.log("Verifying Lab/Office value: "+common.findElement(libChipValue001).getText());
        common.scrollToElement(labOfficeFieldValue);
        assertEquals(transformationRules.getLabOfficeValue(), labOfficeFieldValue.getText(),
                "Data shown under Lab/Office: " + transformationRules.getLabOfficeValue());

        common.log("Verifying Quality view value");
        assertEquals(qualityView.get(0), transformationRules.getQualityViewValue(),
                "Data shown under Quality view: " + transformationRules.getQualityViewValue());

        common.log("Verifying Base view value");
        assertEquals(labOffice.get(0) + "," + qualityView.get(0), common.findElement(baseView).getAttribute("value"),
                "Data shown under base view: " + common.findElement(baseView).getAttribute("value"));
        transformationRules
                .setBaseView(common.findElement(baseView).getAttribute("value"));

        common.pause(2);
        common.jsClick(closeBtn);

        common.pause(20);
    }

    public void verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Reviewer() throws IOException {

        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        if(!inboxHeading.isDisplayed()) {
            common.findElementBy(inboxMenu, "Click on Inbox menu again").click();
        }

        common.pause(20);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(150);
        common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.pause(30);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);
        common.pause(50);

        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        ArrayList<String> labOffice = Common.getColumnDataComponentTestData("Material_master", "Lab Office");
        ArrayList<String> qualityView = Common.getColumnDataComponentTestData("Material_master", "Quality View");

        common.log("Verifying Lab/Office value");
        assertEquals(transformationRules.getLabOfficeValue(), common.findElement(libChipValue001).getText(),
                "Data shown under Lab/Office: " + transformationRules.getLabOfficeValue());

        common.log("Verifying Quality view value");
        assertEquals(qualityView.get(0), common.findElement(enterQualityView).getAttribute("value"),
                "Data shown under Quality view: " + transformationRules.getQualityViewValue());

        common.log("Verifying Base view value");
        assertEquals(labOffice.get(0) + "," + qualityView.get(0), common.findElement(baseView).getAttribute("value"),
                "Data shown under base view: " + transformationRules.getQualityViewValue());

        common.pause(15);
        common.waitUntilElementToBeVisible(childRecordApproveInitiator);
        common.log("Click on Approve Button.");
        common.jsClick(childRecordApproveInitiator);
        common.pause(30);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
    }

    public void verify_Data_is_being_approved_Concatenation_Transformation_Rule_Approver() {

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(50);
        }

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.pause(20);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(10);
        common.waitUntilElementToBeVisible(actionIconForInboxFirstValue);
        common.findElementBy(actionIconForInboxFirstValue, "Click on first value action icon").click();

        common.jsClick(approveBtnReviewer);
        common.log("Click on Approve button from ellipsis. ");
        common.pause(10);
        common.waitUntilElementToBeVisible(headerData);

        if (autoClaimToggle.isSelected()) {
            common.log("Click on Auto claim toggle");
            common.jsClick(autoClaimToggle);
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(approverButton);
        common.jsClick(approverButton);
        common.log("Click on Approve button. ");
        common.pause(30);

        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");
    }

    public void verify_Data_is_shown_Correct_under_Concatenation_Transformation_Rule_Approver() throws IOException {

        common.pause(50);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(50);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(30);
        }

        common.waitUntilElementToBeVisible(searchButtonRecordNumberApprover);
        common.type(searchButtonRecordNumberApprover, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.pause(30);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.log("Click on first value action icon");

        common.pause(30);
        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");

        common.pause(30);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.pause(15);
            common.jsClick(processLogTitle);

//			common.pause(15);
//			common.jsClick(processLogTitle);
//
//			common.pause(25);
//			String status = common.findElement(statusCom).getText();
//			common.log("Process Log Status is : " + status);
//			softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));
//
//			common.log("Click on view change");
//			common.jsClick(completedViewProcessLog);
//			common.pause(50);
//			common.waitUntilElementToBeVisible(headerData);
//			Boolean header = common.findElement(headerData).isDisplayed();
//			common.log("Title is Header data : " + header);
//			common.pause(50);
//
//			common.log("Close View change page ");
//			common.jsClick(closeIcoForViewChange);
//			common.pause(50);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : ");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
            common.pause(50);

            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(50);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }

        common.pause(50);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.pause(50);
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(50);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(50);
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules);
        common.log("Verifying Material type is shown correct in forms");
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        ArrayList<String> labOffice = Common.getColumnDataComponentTestData("Material_master", "Lab Office");
        ArrayList<String> qualityView = Common.getColumnDataComponentTestData("Material_master", "Quality View");

        common.log("Verifying Lab/Office value");
        assertEquals(transformationRules.getLabOfficeValue(), common.findElement(libChipValue001).getText(),
                "Data shown under Lab/Office: " + transformationRules.getLabOfficeValue());

        common.log("Verifying Quality view value");
        assertEquals(qualityView.get(0), common.findElement(enterQualityView).getAttribute("value"),
                "Data shown under Quality view: " + transformationRules.getQualityViewValue());

        common.log("Verifying Base view value");
        assertEquals(labOffice.get(0) + "," + qualityView.get(0), transformationRules.getBaseView(),
                "Data shown under base view: " + transformationRules.getBaseView());
        common.pause(10);
    }

    public void verify_Description_For_Newly_Created_Record_on_Summary_Page() {
        common.refreshPage();
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on action button for first value").click();
        common.findElementBy(summaryOption, "Click on Summary option").click();
        common.pause(50);
        if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.findElementBy(sequentialMaterialOption, "Click on sequentialMaterial option").click();
            common.pause(50);
        } else if (common.isElementDisplayed(materialMasterRoleValue)) {
            common.findElementBy(materialMasterRoleValue, "Click on material master option").click();
            common.pause(50);
        }
        List<WebElement> list = driver.findElements(
                By.xpath("//div[@class='f-col form-area-container ng-star-inserted']//..//p//..//..//input"));
        common.log("All the values of Summary page: ");
        for (WebElement e : list) {
            String str = e.getAttribute("value");
            if (!str.equals("")) {
                common.log(str);
            }
        }
    }

    public void select_Transformation_Rules() throws InterruptedException {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
        }

        common.waitForElementToBeClickable(driver, dataTab, 20);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(10);
        common.jsClick(dataTab);
        common.log("Click on Material master from left side menus");

        if(!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }
        common.waitForElementToBeClickable(driver, newRecordBtn, 250);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.pause(10);
        common.waitForElementToBeClickable(driver, buttonTransformationRule, 250);
        common.scrollToElement(buttonTransformationRule);
        common.findElementBy(buttonTransformationRule, "Click on Transformation Rules Button").click();
    }

    public void verify_View_Process_For_A_Record(SoftAssert softAssert) {
        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }
        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);

        common.log("Automation number entered is: " + transformationRules.getAutomationNumber());
        common.type(searchButton, transformationRules.getAutomationNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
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
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);
            common.pause(25);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(25);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);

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

    public void verify_All_Data_is_Shown_Correct_Under_Transformation_Rule() throws IOException {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.pause(25);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(10);
        common.waitUntilElementToBeVisible(buttonTransformationRule);
        common.jsClick(buttonTransformationRule);
        common.log("Click on transformation rule");

        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules);
        common.pause(20);
        common.log("Verifying Material type is shown correct in forms");
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        String zeroCountOldMaterialNumber = common.findElement(enterOldMaterialNumberTranformationRules)
                .getAttribute("value");
        final int longStringLength = zeroCountOldMaterialNumber.length();
        int digitCount = common.countDigits(zeroCountOldMaterialNumber);

        common.log("Verifying Old material number count does not increase 18");
        assertEquals(longStringLength, digitCount, "Total length count is: " + zeroCountOldMaterialNumber.length());

        String zeroCountNetWeight = common.findElement(enterNetWeightTranformationRules).getAttribute("value");
        common.log("Verifying Zero is being removed from Net Weight Transformation Rules");
        if (zeroCountNetWeight.startsWith("0")) {
            assertFalse("Zero is still in beginning. This will fail!", true);
        } else {
            common.log("Zero has been removed: " + zeroCountNetWeight);
        }
        common.waitUntilElementToBeVisible(closeBtn);
        common.jsClick(closeBtn);
        common.pause(20);

    }
    /*
     * Verifying transformation rules in Reviewer and adding data in Volume field
     */

    public void verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zero()
            throws InterruptedException, IOException {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(20);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.jsClick(inboxMenu);

        common.pause(20);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Search record: "+transformationRules.getRecordNumber());
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(10);
        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
        common.jsClick(actionIconForFirstValueReviewer);
        common.pause(5);

        common.waitUntilElementToBeVisible(approveBtnReviewer);
        common.jsClick(approveBtnReviewer);
        common.log("Click on Approve button");
        common.pause(30);
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        String zeroCountOldMaterialNumber = common.findElement(enterOldMaterialNumberTranformationRules)
                .getAttribute("value");
        final int longStringLength = zeroCountOldMaterialNumber.length();
        int digitCount = common.countDigits(zeroCountOldMaterialNumber);

        common.log("Verifying Old material number count does not increase 18");
        assertEquals(longStringLength, digitCount, "Total length count is: " + zeroCountOldMaterialNumber.length());

        String zeroCountNetWeight = common.findElement(enterNetWeightTranformationRules).getAttribute("value");
        common.log("Verifying Zero is being removed from Net Weight Transformation Rules");
        if (zeroCountNetWeight.startsWith("0")) {
            assertFalse("Zero is still in beginning. This will fail!", true);
        } else {
            common.log("Zero has been removed: " + zeroCountNetWeight);
        }

        common.pause(35);
        common.scrollToElement(enterVolumeTranformationRules);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Volume");
        common.fieldClear(enterVolumeTranformationRules, getMaterialType.get(0));
        common.type(enterVolumeTranformationRules, getMaterialType.get(0));
        String getValueOfVolume = common.findElement(enterVolumeTranformationRules).getAttribute("value");
        transformationRules.setVolume(getValueOfVolume);
        common.log("Value under Volume " + getValueOfVolume);

        common.pause(20);
        common.log("Click on Approve button. ");
        common.waitUntilElementToBeVisible(childRecordApproveInitiator);
        common.jsClick(childRecordApproveInitiator);
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");
    }

    public void verify_Transformation_Rule_Is_Working_Fine_With_Add_Leading_Zero_Approver()
            throws InterruptedException, IOException {
//		if (common.isElementDisplayed(unexpectedAlert)) {
//			common.refreshPage();
//			common.pause(50);
//		}
//		common.waitUntilElementToBeVisible(homeTab);
//		common.findElementBy(homeTab, "Click on Home tab").click();
//
//		common.waitUntilElementToBeVisible(inboxMenu);
//		common.jsClick(inboxMenu);
//
//		common.pause(50);
//		common.type(searchByRecordNumber, transformationRules.getRecordNumber());
//
//		common.pause(50);
//		common.waitUntilElementToBeVisible(actionIconForFirstValue);
//		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
//		common.pause(40);
//
//		common.jsClick(approveBtnReviewer);
//		common.log("Click on Approve button");
//		common.pause(50);
//
//		common.jsClick(closeButton);
        common.pause(20);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        search.sendKeys(Keys.BACK_SPACE);
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.type(searchButton, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.pause(20);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(30);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.pause(20);
//		common.waitUntilElementToBeVisible(buttonTransformationRule);
//		common.jsClick(buttonTransformationRule);
//		common.log("Click on transformation rule");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(40);

        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        String zeroCountOldMaterialNumber = common.findElement(enterOldMaterialNumberTranformationRules)
                .getAttribute("value");
        final int longStringLength = zeroCountOldMaterialNumber.length();
        int digitCount = common.countDigits(zeroCountOldMaterialNumber);

        common.log("Verifying Old material number count does not increase 18");
        assertEquals(longStringLength, digitCount, "Total length count is: " + zeroCountOldMaterialNumber.length());

        String zeroCountNetWeight = common.findElement(enterNetWeightTranformationRules).getAttribute("value");
        common.log("Verifying Zero is being removed from Net Weight Transformation Rules");
        if (zeroCountNetWeight.startsWith("0")) {
            assertFalse("Zero is still in begning. This will fail!", true);
        } else {
            common.log("Zero has been removed: " + zeroCountNetWeight);
        }
    }

    public void verify_Transformation_Rule_with_Empty_Space_Initator(SoftAssert softAssert) throws IOException, InterruptedException {
        common.pause(30);
        select_Transformation_Rules();
        common.pause(30);

        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 50);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Material Type");
        common.jsClick(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(getMaterialType.get(0));
        common.pause(25);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);
        transformationRules
                .setMaterialtype(common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));
        common.log("Selected Material Type: "
                + common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterMaterialGroupTranformationRules, 50);
        ArrayList<String> getMaterialGroupValue = Common.getColumnDataComponentTestData("Material_master",
                "Material Group");
        common.jsClick(enterMaterialGroupTranformationRules);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(getMaterialGroupValue.get(0));
        common.pause(5);
        common.type(enterMaterialGroupTranformationRules,getMaterialGroupValue.get(0));
        common.pause(15);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setMaterialGroup(common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));
        common.log("Selected Material Group: "
                + common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterIndustrySectorTranformationRules, 50);
        ArrayList<String> getIndustrySectorValue = Common.getColumnDataComponentTestData("Material_master",
                "Industry Sector");
        common.jsClick(enterIndustrySectorTranformationRules);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(getIndustrySectorValue.get(0));
        common.pause(5);
        common.type(enterIndustrySectorTranformationRules,getIndustrySectorValue.get(0));
        common.pause(15);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setIndustrySector(common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));
        common.log("Selected Industry Sector: "
                + common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, automationNumber, 50);
        automationNumberRemoveLeadingSpace = common.generateRandomNumber(8);
        common.findElement(automationNumber).sendKeys(automationNumberRemoveLeadingSpace);
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        transformationRules.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(driver, enterGeneralItemCategoryGroupTranformationRules, 50);
        ArrayList<String> getGeneralItems = Common.getColumnDataComponentTestData("Material_master",
                "General Item Cat. Group");
        common.jsClick(enterGeneralItemCategoryGroupTranformationRules);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(getGeneralItems.get(0));
        common.pause(5);
        common.type(enterGeneralItemCategoryGroupTranformationRules,getGeneralItems.get(0));
        common.pause(15);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setGeneralItem(
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));
        common.log("Selected General Item cat Group: "
                + common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterVolumeUnitTranformationRules, 50);
        ArrayList<String> getVolumeUnitFormsMaterialMaster = Common.getColumnDataComponentTestData("Material_master",
                "Volume Unit");
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(getVolumeUnitFormsMaterialMaster.get(0));
        common.pause(15);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setVolumeUnit(common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));
        common.log(
                "Selected Volume Unit: " + common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterUnitOfWeightTranformationRules, 50);
        ArrayList<String> getUnitWeight = Common.getColumnDataComponentTestData("Material_master", "Unit of weight");
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(getUnitWeight.get(0));
        common.pause(5);
        common.type(enterUnitOfWeightTranformationRules,getUnitWeight.get(0));
        common.pause(15);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setUnitOfWeight(common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));
        common.log("Select Unit of  Weight: "
                + common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterManufacturerPartNumberTranformationRules, 50);
        ArrayList<String> getManufacturePartNumber = Common.getColumnDataComponentTestData("Material_master",
                "Manufacture Part Number");
        common.pause(15);
        common.findElement(enterManufacturerPartNumberTranformationRules).sendKeys(getManufacturePartNumber.get(0));
        common.log("Selected Manufacturer part Number: "
                + common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"));

        common.pause(5);
        common.waitForElementToBeClickable(driver, enterGrossWeightTranformationRules, 50);
        common.jsClick(enterGrossWeightTranformationRules);
        ArrayList<String> getGrossWeight = Common.getColumnDataComponentTestData("Material_master", "Gross Weight");
        common.findElement(enterGrossWeightTranformationRules).sendKeys(getGrossWeight.get(0));
        common.log("Select Gross Weight  Number: "
                + common.findElement(enterGrossWeightTranformationRules).getAttribute("value"));

        common.pause(10);
        common.log("Select Mfr part Profile");
        common.scrollToElement(mfrPartProfile);
        common.scrollToElement(mfrPartProfile);
        common.jsClick(mfrPartProfile);
        common.jsClick(mfrPartProfile);
        common.findElement(mfrPartProfile).sendKeys("AMPL");
        common.pause(20);
        common.findElement(mfrPartProfile).sendKeys(Keys.DOWN);
        common.pause(5);
        common.findElement(mfrPartProfile).sendKeys(Keys.ENTER);
        common.pause(10);

        common.log("Select order unit");
        common.scrollToElement(orderUnit);
        common.waitForElementToBeClickable(driver, orderUnit, 50);
        common.jsClick(orderUnit);
        common.findElement(orderUnit).sendKeys("Bag");
        common.pause(15);
        common.findElement(orderUnit).sendKeys(Keys.DOWN);
        common.findElement(orderUnit).sendKeys(Keys.ENTER);

        common.pause(5);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);
        common.pause(5);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);

//        common.log("Select xPlant value");
//        common.waitForElementToBeClickable(driver, xplant, 50);
//        common.jsClick(xplant);
//        common.findElement(xplant).sendKeys("01");
//        common.pause(15);
//        common.findElement(xplant).sendKeys(Keys.DOWN);
//        common.findElement(xplant).sendKeys(Keys.ENTER);
//        common.pause(5);

        transformationRules.setManufacturerPartNumber(
                common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"));
        common.log("Manufacturer Part number after space removed is: " + common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"));

        common.pause(5);
        transformationRules
                .setGrossWeight(common.findElement(enterGrossWeightTranformationRules).getAttribute("value"));
        common.log("Gross Weight after space removed is: " + common.findElement(enterGrossWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, submitBtn, 50);
        common.log("Click on Submit");
        common.jsClick(submitBtn);
        common.pause(20);

        common.waitUntilElementToBeInvisible(headerData);
//        common.waitUntilElementToBeVisible(successMessageToast);
//        String strMsg = common.findElement(successMessageToast).getText();
//        common.log("Message display: " + strMsg);

        verify_View_Process_For_A_Record(softAssert);
    }

    public void verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Empty_Space() throws IOException {

//		common.waitForElementToBeClickable(driver, dataTab, 250);
//		common.findElementBy(dataTab, "Click on Data tab").click();
//		common.pause(30);
//		common.findElement(dataTab).click();
//
//		common.log("Click on Material master from left nav");
//		common.waitForElementToBeClickable(driver, search, 250);
//		common.type(search, "Material Master");

        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();

        if (!common.isElementDisplayed(defaultView)) {
            common.waitForElementToBeClickable(driver, defaultView, 250);
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();

            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.type(searchButton, transformationRules.getRecordNumber());

        common.waitForElementToBeClickable(driver, clickID, 250);
        common.jsClick(clickID);

        common.waitForElementToBeClickable(driver, apply, 250);
        common.jsClick(apply);

        common.waitForElementToBeClickable(driver, actionIconForFirstValue, 250);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitForElementToBeClickable(driver, summaryButton, 250);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");
        common.pause(20);

        common.waitForElementToBeClickable(driver, buttonTransformationRule, 250);
        common.jsClick(buttonTransformationRule);
        common.log("Click on transformation rule");

        common.pause(30);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

//		common.log("Verifying Manufacture Part Number is shown correct in forms");
//		assertEquals(transformationRules.getManufacturerPartNumber(),
//				common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"),
//				"Manufacture Part Number is: " + transformationRules.getManufacturerPartNumber());
//
//		common.log("Verifying Gross Weight is shown correct in forms");
//		assertEquals(transformationRules.getGrossWeight(),
//				common.findElement(enterGrossWeightTranformationRules).getAttribute("value"),
//				"Gross Weight is: " + transformationRules.getGrossWeight());

        common.log("Verifying Space has been removed from fields");
        String removeEmptySpaceManufacturerPartNumber = common
                .findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value");
        if (removeEmptySpaceManufacturerPartNumber.matches(".*\\w.*")) {
            common.log("White Space has been removed");
        } else {
            assertFalse("Space has not been removed from Manufacturer Part Number. This will fail!", true);
        }

        String removeEmptySpaceGrossWeight = common.findElement(enterGrossWeightTranformationRules)
                .getAttribute("value");
        if (removeEmptySpaceGrossWeight.matches(".*\\w.*")) {
            common.log("White Space has been removed");
        } else {
            assertFalse("Space has not been removed from Gross Weight This will fail!", true);
        }

        common.waitForElementToBeClickable(driver, closeBtn, 250);
        common.jsClick(closeBtn);
        common.pause(30);
    }

    public void verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Empty_Space_ReviewerTwo() throws IOException {
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        search.sendKeys(Keys.BACK_SPACE);
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.log("Record Number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.pause(30);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.pause(20);
//		common.waitUntilElementToBeVisible(buttonTransformationRule);
//		common.jsClick(buttonTransformationRule);
//		common.log("Click on transformation rule");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(150);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals("ERSA -- Spare Part",
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: ERSA -- Spare Part");

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals("31171504 -- Ball Bearings",
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: 31171504 -- Ball Bearings");

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals("M -- Mechanical engineering",
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: M -- Mechanical engineering");

        common.log("Verifying General Item Cat. Group is shown correct in forms");
//		assertEquals("0001 -- Make - to - Order",
//				common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
//				"Data in General Item Cat. Group is: 0001 -- Make - to - Order");

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals("L -- Liter",
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: L -- Liter");

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals("G -- Gram",
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: G -- Gram");

        common.log("Verifying Space has been removed from fields");
        String removeEmptySpaceManufacturerPartNumber = common
                .findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value");
        if (removeEmptySpaceManufacturerPartNumber.matches(".*\\w.*")) {
            common.log("White Space has been removed");
        } else {
            assertFalse("Space has not been removed from Manufacturer Part Number. This will fail!", true);
        }

        String removeEmptySpaceGrossWeight = common.findElement(enterGrossWeightTranformationRules)
                .getAttribute("value");
        if (removeEmptySpaceGrossWeight.matches(".*\\w.*")) {
            common.log("White Space has been removed");
        } else {
            assertFalse("Space has not been removed from Gross Weight This will fail!", true);
        }

        common.jsClick(closeBtn);
        common.pause(30);
    }

    public void verify_Transformation_Rule_Is_Working_Fine_With_Empty_Space() throws IOException, InterruptedException {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(20);
        }
        common.waitForElementToBeClickable(driver, homeTab, 20);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitForElementToBeClickable(driver, inboxMenu, 20);
        common.jsClick(inboxMenu);
        common.pause(10);
        common.refreshPage();
        common.pause(20);
        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);
        common.pause(10);

        common.waitForElementToBeClickable(driver, searchByRecordNumber, 50);
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(50);
        if (common.isElementDisplayed(actionIconForFirstValueReviewer)) {
            common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 50);
            common.jsClick(actionIconForFirstValueReviewer);
            common.log("Click on first value action icon");
        }
        else {
            common.log("Click on My Request tab");
            common.jsClick(myReqTab);
            common.pause(5);
            common.waitForElementToBeClickable(driver, searchByRecordNumber, 50);
            common.type(searchByRecordNumber, transformationRules.getRecordNumber());
            common.pause(20);
            common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 50);
            common.jsClick(actionIconForFirstValueReviewer);
            common.log("Click on first value action icon");
        }

        common.pause(15);
        common.waitForElementToBeClickable(driver, approveBtnReviewer, 30);
        common.jsClick(approveBtnReviewer);
        common.log("Click on Approve button");
        common.pause(50);

        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

//		common.log("Verifying Manufacture Part Number is shown correct in forms");
//		assertEquals(transformationRules.getManufacturerPartNumber(),
//				common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"),
//				"Manufacture Part Number is: " + transformationRules.getManufacturerPartNumber());
//
//		common.log("Verifying Gross Weight is shown correct in forms");
//		assertEquals(transformationRules.getGrossWeight(),
//				common.findElement(enterGrossWeightTranformationRules).getAttribute("value"),
//				"Gross Weight is: " + transformationRules.getGrossWeight());

        common.log("Verifying Space has been removed from fields");
        String removeEmptySpaceManufacturerPartNumber = common
                .findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value");
        if (removeEmptySpaceManufacturerPartNumber.matches(".*\\w.*")) {
            common.log("White Space has been removed");
        } else {
            assertFalse("Space has not been removed from Manufacturer Part Number. This will fail!", true);
        }

        String removeEmptySpaceGrossWeight = common.findElement(enterGrossWeightTranformationRules)
                .getAttribute("value");
        if (removeEmptySpaceGrossWeight.matches(".*\\w.*")) {
            common.log("White Space has been removed");
        } else {
            assertFalse("Space has not been removed from Gross Weight This will fail!", true);
        }

        common.scrollToElement(enterVolumeTranformationRules);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Volume");
        common.fieldClear(enterVolumeTranformationRules, getMaterialType.get(0));
        common.findElement(enterVolumeTranformationRules).sendKeys(getMaterialType.get(0));
        String getValueOfVolume = common.findElement(enterVolumeTranformationRules).getAttribute("value");
        transformationRules.setVolume(getValueOfVolume);
        common.log("Value under Volume " + getValueOfVolume);

        common.waitForElementToBeClickable(driver, childRecordApproveInitiator, 250);
        common.jsClick(childRecordApproveInitiator);
        common.log("Click on Approve");
        common.pause(80);
        common.waitUntilElementToBeClickable(dataTab);
        common.log("Data tab verified");
    }

    public void addAuthorized_Group_To_Check_Constant_Value_Transformation_Rule(SoftAssert softAssert) throws Exception {
        select_Transformation_Rules();

        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 250);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Material Type");
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(getMaterialType.get(0));
        common.pause(25);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setMaterialtype(common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));
        common.log("Selected Material Type: "
                + common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterMaterialGroupTranformationRules, 250);
        ArrayList<String> getMaterialGroupValue = Common.getColumnDataComponentTestData("Material_master",
                "Material Group");
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(getMaterialGroupValue.get(0));
        common.pause(15);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setMaterialGroup(common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));
        common.log("Selected Material Group: "
                + common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterIndustrySectorTranformationRules, 250);
        ArrayList<String> getIndustrySectorValue = Common.getColumnDataComponentTestData("Material_master",
                "Industry Sector");
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(getIndustrySectorValue.get(0));
        common.pause(15);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setIndustrySector(common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));
        common.log("Selected Industry Sector: "
                + common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, automationNumber, 250);
        automationNumberAuthorizationGroup = common.generateRandomNumber(8);
        common.findElement(automationNumber).sendKeys(automationNumberAuthorizationGroup);
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        transformationRules.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(driver, enterGeneralItemCategoryGroupTranformationRules, 250);
        ArrayList<String> getGeneralItems = Common.getColumnDataComponentTestData("Material_master",
                "General Item Cat. Group");
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(getGeneralItems.get(0));
        common.pause(15);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setGeneralItem(
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));
        common.log("Selected General Item cat Group: "
                + common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterVolumeUnitTranformationRules, 250);
        ArrayList<String> getVolumeUnitInForms = Common.getColumnDataComponentTestData("Material_master",
                "Volume Unit");
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(getVolumeUnitInForms.get(0));
        common.pause(15);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setVolumeUnit(common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));
        common.log(
                "Selected Volume Unit: " + common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterUnitOfWeightTranformationRules, 250);
        ArrayList<String> getUnitWeight = Common.getColumnDataComponentTestData("Material_master", "Unit of weight");
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(getUnitWeight.get(0));
        common.pause(15);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setUnitOfWeight(common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));
        common.log("Select Unit of  Weight: "
                + common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterAuthorizedGroup, 250);
        ArrayList<String> getAuthorizationGroup = Common.getColumnDataComponentTestData("Material_master", "Authorization Group");
        common.findElement(enterAuthorizedGroup).sendKeys(getAuthorizationGroup.get(0));

        common.findElement(clickDivisionTranformationRules).sendKeys("00");
        common.pause(15);
        common.findElement(clickDivisionTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(clickDivisionTranformationRules).sendKeys(Keys.ENTER);

        common.pause(10);
        String getValueOfAuthorizedRule = common.findElement(enterAuthorizedGroup).getAttribute("value");
        transformationRules.setAuthorizedRule(getValueOfAuthorizedRule);
        common.log("Value under Authorized Rule: " + getValueOfAuthorizedRule);

        common.waitForElementToBeClickable(driver, submitBtn, 250);
        common.waitUntilElementToBeVisible(submitBtn);
        common.log("Submit the record");
        common.jsClick(submitBtn);
        common.pause(50);
        common.waitUntilElementToBeClickable(dataTab);
        common.log("Data tab verified");
        verify_View_Process_For_A_Record(softAssert);
    }

    public void verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule() throws IOException, InterruptedException {

        common.waitForElementToBeClickable(driver, actionIconForFirstValue, 250);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitForElementToBeClickable(driver, summaryButton, 250);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.waitForElementToBeClickable(driver, buttonTransformationRule, 250);
        common.jsClick(buttonTransformationRule);
        common.log("Click on transformation rule");

        common.pause(20);
        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.scrollToElement(enterGeneralItemCategoryGroupTranformationRules);
        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        common.log("Verifying Authorized Rule is shown constant Value");
        assertEquals(transformationRules.getAuthorizedRule(), "Group 1",
                "Data shown under Authorized Rule: " + transformationRules.getAuthorizedRule());

        common.waitForElementToBeClickable(driver, closeBtn, 250);
        common.jsClick(closeBtn);

        common.pause(60);
    }

    public void verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule_Reviewer() throws IOException {

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitForElementToBeClickable(driver, inboxMenu, 250);
        common.jsClick(inboxMenu);

        common.waitForElementToBeClickable(driver, searchByRecordNumber, 250);
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(15);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.pause(15);
        common.log("Click on approve");
        common.waitForElementToBeClickable(driver, approveBtn, 250);
        common.jsClick(approveBtn);
        common.startTime();
        common.pause(20);

        common.log("Verifying Material type is shown correct in forms");
        common.endTime("Header data");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        ArrayList<String> getVolumeValue = Common.getColumnDataComponentTestData("Material_master",
                "Volume");
        common.findElement(volumeField).sendKeys(getVolumeValue.get(0));
        String getValueOfVolume = common.findElement(volumeField).getAttribute("value");
        transformationRules.setVolume(getValueOfVolume);
        common.log("Value under volume: " + getValueOfVolume);

        common.waitForElementToBeClickable(driver, childRecordApproveInitiator, 250);
        common.jsClick(childRecordApproveInitiator);
        common.pause(30);
    }

    public void verify_View_Process_For_A_Record_Approver(SoftAssert softAssert) {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(20);
        }
        common.pause(40);
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.pause(20);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Record number is: " + transformationRules.getRecordNumber());
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.pause(25);

        common.waitForElementToBeClickable(driver, approveBtnReviewer, 250);
        common.jsClick(approveBtnReviewer);
        common.log("Click on Approve button from elipsis. ");

        common.pause(30);

        if (autoClaimToggle.isSelected()) {
            common.pause(20);
            common.log("Click on Auto claim toggle");
            common.jsClick(autoClaimToggle);
        }

        common.pause(10);
        common.log("Click on Approve button");
        common.waitUntilElementToBeVisible(approverButton);
        common.jsClick(approverButton);
        common.pause(40);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.pause(10);
        common.log("Click on Data Tab");
        common.jsClick(dataTab);
        common.jsClick(dataTab);
        common.pause(10);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on the data tab again").click();
        }

        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");
        common.pause(10);
        common.jsClick(materialMaster);
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);

        if (!common.isElementDisplayed(defaultView)) {
            common.log("Click on view dropdown icon");
            common.jsClick(viewDropDownIcon);
            common.log("Click on Default view option");
            common.jsClick(defaultViewOption);
            common.pause(5);
        }
        common.waitUntilElementToBeVisible(searchPlaceHolder);

        common.log("Search the automation number: " + transformationRules.getRecordNumber());
        common.type(searchPlaceHolder, transformationRules.getRecordNumber());
        common.pause(25);
        common.jsClick(applyFilterButton);
        common.pause(10);

        common.log("Click on first value action icon");
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.pause(5);
        common.findElement(actionIconForFirstValue).click();
        common.pause(3);
        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");

        common.pause(30);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);
            common.pause(20);
            common.jsClick(processLogTitle);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(20);
            if (common.isElementDisplayed(headerData)) {
                Boolean header = common.findElement(headerData).isDisplayed();
                common.log("Title is Header data : " + header);
            }

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(20);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : ");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
            common.pause(20);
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

    public void verify_Authorized_Group_To_Check_Constant_Value_Transformation_Rule_Approver() throws IOException {
        common.pause(5);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        search.sendKeys(Keys.BACK_SPACE);
        common.pause(5);

        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.jsClick(materialMaster);
        common.pause(5);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(30);
        }
        common.jsClick(searchButtonRecordNumberApprover);
        common.type(searchButtonRecordNumberApprover, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(20);

        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        common.log("Verifying Authorized Rule is shown constant Value");
        assertEquals(transformationRules.getAuthorizedRule(), "Group 1",
                "Data shown under Authorized Rule: " + transformationRules.getAuthorizedRule());

        ArrayList<String> getVolume = Common.getColumnDataComponentTestData("Material_master",
                "Volume");
        common.log("Verifying Volume is shown constant Value");
        assertEquals(transformationRules.getVolume(), getVolume.get(0),
                "Data shown under Volume: " + transformationRules.getVolume());

    }

    public void addXandY_To_Check_Calculation_Value_Transformation_Rule(SoftAssert softAssert) throws Exception {

        select_Transformation_Rules();
        common.pause(10);

        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 250);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master", "Material Type");
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(getMaterialType.get(0));
        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 250);
        common.pause(10);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);

        common.waitForElementToBeClickable(driver, enterMaterialGroupTranformationRules, 250);
        ArrayList<String> getMaterialGroupValue = Common.getColumnDataComponentTestData("Material_master",
                "Material Group");
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(getMaterialGroupValue.get(0));
        common.pause(15);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setMaterialGroup(common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));
        common.log("Selected Material Group: "
                + common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"));

        common.findElement(enterMaterialTypeTranformationRules);
        common.pause(10);
        transformationRules
                .setMaterialtype(common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));
        common.log("Selected Material Type: "
                + common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterIndustrySectorTranformationRules, 250);
        common.findElement(enterIndustrySectorTranformationRules);
        common.pause(20);
        ArrayList<String> getIndustrySectorValue = Common.getColumnDataComponentTestData("Material_master",
                "Industry Sector");
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(getIndustrySectorValue.get(0));
        common.pause(20);
        common.waitUntilElementToBeVisible(dropValue1);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterIndustrySectorTranformationRules).sendKeys(Keys.ENTER);
        ;
        transformationRules
                .setIndustrySector(common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));
        common.log("Selected Industry Sector: "
                + common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"));


        common.waitForElementToBeClickable(driver, enterGeneralItemCategoryGroupTranformationRules, 250);
        ArrayList<String> getGeneralItems = Common.getColumnDataComponentTestData("Material_master",
                "General Item Cat. Group");
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(getGeneralItems.get(0));
        common.pause(15);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setGeneralItem(
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));
        common.log("Selected General Item cat Group: "
                + common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterVolumeUnitTranformationRules, 250);
        ArrayList<String> getVolumeUnitInForms = Common.getColumnDataComponentTestData("Material_master",
                "Volume Unit");
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(getVolumeUnitInForms.get(0));
        common.pause(15);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setVolumeUnit(common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));
        common.log(
                "Selected Volume Unit: " + common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterDenominator, 250);
        ArrayList<String> getDenominator = Common.getColumnDataComponentTestData("Material_master", "X (Denominator )");
        //common.waitUntilElementToBeVisible(enterDenominator);
        common.findElement(enterDenominator).sendKeys(getDenominator.get(0));
        transformationRules.setxDenominator(getDenominator.get(0));

        common.waitForElementToBeClickable(driver, enterNemurator, 250);
        ArrayList<String> getNumerator = Common.getColumnDataComponentTestData("Material_master", "Y ( Numerator ) ");
        //common.waitUntilElementToBeVisible(enterNemurator);
        common.findElement(enterNemurator).sendKeys(getNumerator.get(0));
        transformationRules.setyNumerator(getNumerator.get(0));

        common.waitForElementToBeClickable(driver, automationNumber, 250);
        //common.waitUntilElementToBeVisible(automationNumber);
        automationNumberCalculation = common.generateRandomNumber(8);
        common.findElement(automationNumber).sendKeys(automationNumberCalculation);
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        transformationRules.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(driver, enterUnitOfWeightTranformationRules, 250);
        ArrayList<String> getUnitWeight = Common.getColumnDataComponentTestData("Material_master", "Unit of weight");
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(getUnitWeight.get(0));
        common.pause(15);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterUnitOfWeightTranformationRules).sendKeys(Keys.ENTER);
        transformationRules
                .setUnitOfWeight(common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));
        common.log("Select Unit of  Weight: "
                + common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, submitBtn, 250);
        common.log("Click on submit button");
        common.jsClick(submitBtn);

        common.pause(50);
        verify_View_Process_For_A_Record(softAssert);

    }

    public void verify_XandY_To_Check_Calculation_Value_Transformation_Rule() throws IOException, InterruptedException {

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(20);

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonTransformationRule);
        common.jsClick(buttonTransformationRule);
        common.log("Click on transformation rule");

        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules);
        common.pause(20);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        ArrayList<String> getNumerator = Common.getColumnDataComponentTestData("Material_master", "Y ( Numerator ) ");
        ArrayList<String> getDenominator = Common.getColumnDataComponentTestData("Material_master", "X (Denominator )");

        common.log("Verifying X(Denominator) is shown correct Value");
        assertEquals(transformationRules.getxDenominator(), getDenominator.get(0),
                "Data shown under X(Denominator): " + transformationRules.getxDenominator());

        common.log("Verifying Y(Numerator) is shown correct Value");
        assertEquals(transformationRules.getyNumerator(), getNumerator.get(0),
                "Data shown under Y(Numerator): " + transformationRules.getyNumerator());

        int xNum = Integer.parseInt(getDenominator.get(0));
        int yNum = Integer.parseInt(getNumerator.get(0));

        common.pause(2);
//		common.log("Verifying total of X(Denominator) + Y(Numerator) is shown correct Value in Excess Weight Tolerance");
//		assertEquals(xNum+10+yNum+10, Integer.parseInt(common.findElement(getToalValueFromExcessWeightTolerance).getAttribute("value")),
//				"Data shown under get Total Value From Excess Weight Tolerance: " + common.findElement(getToalValueFromExcessWeightTolerance).getAttribute("value"));

        common.pause(2);
        common.jsClick(closeBtn);

        common.pause(30);
    }

    public void verify_XandY_To_Check_Calculation_Value_Transformation_Rule_Reviewer() throws IOException {

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(10);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.log("Click on approve");
        common.jsClick(approveBtn);

        common.pause(10);
        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        common.findElement(enterMaterialTypeTranformationRules);
        common.pause(20);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        ArrayList<String> getNumerator = Common.getColumnDataComponentTestData("Material_master", "Y ( Numerator ) ");
        ArrayList<String> getDenominator = Common.getColumnDataComponentTestData("Material_master", "X (Denominator )");

        common.log("Verifying X(Denominator) is shown correct Value");
        assertEquals(transformationRules.getxDenominator(), getDenominator.get(0),
                "Data shown under X(Denominator): " + transformationRules.getxDenominator());

        common.log("Verifying Y(Numerator) is shown correct Value");
        assertEquals(transformationRules.getyNumerator(), getNumerator.get(0),
                "Data shown under Y(Numerator): " + transformationRules.getyNumerator());

//		int xNum = Integer.parseInt(getDenominator.get(0));
//		int yNum = Integer.parseInt(getNumerator.get(0));
//
//		common.log("Verifying total of X(Denominator) + Y(Numerator) is shown correct Value in Excess Weight Tolerance");
//		assertEquals(xNum+10+yNum+10, Integer.parseInt(common.findElement(getToalValueFromExcessWeightTolerance).getAttribute("value")),
//				"Data shown under get Toal Value From Excess Weight Tolerance: " + common.findElement(getToalValueFromExcessWeightTolerance).getAttribute("value"));

        common.pause(20);
        common.waitUntilElementToBeVisible(childRecordApproveInitiator);
        common.jsClick(childRecordApproveInitiator);

        common.pause(30);
    }

    public void verify_XandY_To_Check_Calculation_Value_Transformation_Rule_Approver() throws IOException, InterruptedException {

        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.pause(5);
        search.sendKeys(Keys.BACK_SPACE);
        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(30);
        }
        //=========
        common.pause(30);
        common.waitUntilElementToBeVisible(searchButtonRecordNumberApprover);
        common.type(searchButtonRecordNumberApprover, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");

        common.pause(30);
//		if (common.isElementDisplayed(processLogTitle)) {
//			common.waitUntilElementToBeVisible(processLogTitle);
//			String pLog = common.findElement(processLogTitle).getText();
//			common.log("Process Log Title is : " + pLog);
//
//			common.pause(50);
//			common.jsClick(processLogTitle);
//
//			common.pause(50);
//			common.jsClick(processLogTitle);
//
//			common.pause(50);
//			String status = common.findElement(statusCom).getText();
//			common.log("Process Log Status is : " + status);
//			softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));
//
//			common.log("Click on view change");
//			common.jsClick(completedViewProcessLog);
//			common.pause(50);
//			common.waitUntilElementToBeVisible(headerData);
//			Boolean header = common.findElement(headerData).isDisplayed();
//			common.log("Title is Header data : " + header);
//			common.pause(50);
//
//			common.log("Close View change page ");
//			common.jsClick(closeIcoForViewChange);
//			common.pause(50);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : ");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
//			common.pause(50);

        common.log("Close View process log page ");
        common.jsClick(closeIconForProcessLog);
//		} else if (common.isElementDisplayed(errorMessage)) {
//			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
//			common.log("View process log:  " + strProcessLog);
//		} else {
//			common.log("Blank page appear in view process log popup");
//			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
//		}


        //===============
//		common.pause(50);
//		common.waitUntilElementToBeVisible(searchButton);
//		common.type(searchButton, transformationRules.getRecordNumber());
//
//		common.waitUntilElementToBeVisible(clickID);
//		common.jsClick(clickID);
//
//		common.pause(50);
//		common.waitUntilElementToBeVisible(apply);
//		common.jsClick(apply);

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(20);
//		common.waitUntilElementToBeVisible(buttonTransformationRule);
//		common.jsClick(buttonTransformationRule);
//		common.log("Click on transformation rule");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(15);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(20);
        common.log("Verifying Material type is shown correct in forms");
        common.waitUntilElementToBeVisible(enterMaterialTypeTranformationRules);
        assertEquals(transformationRules.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + transformationRules.getMaterialtype());

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals(transformationRules.getMaterialGroup(),
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: " + transformationRules.getMaterialGroup());

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals(transformationRules.getIndustrySector(),
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: " + transformationRules.getIndustrySector());

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals(transformationRules.getGeneralItem(),
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: " + transformationRules.getGeneralItem());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(transformationRules.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + transformationRules.getVolumeUnit());

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals(transformationRules.getUnitOfWeight(),
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: " + transformationRules.getUnitOfWeight());

        ArrayList<String> getNumerator = Common.getColumnDataComponentTestData("Material_master", "Y ( Numerator ) ");
        ArrayList<String> getDenominator = Common.getColumnDataComponentTestData("Material_master", "X (Denominator )");

        common.log("Verifying X(Denominator) is shown correct Value");
        assertEquals(transformationRules.getxDenominator(), getDenominator.get(0),
                "Data shown under X(Denominator): " + transformationRules.getxDenominator());

        common.log("Verifying Y(Numerator) is shown correct Value");
        assertEquals(transformationRules.getyNumerator(), getNumerator.get(0),
                "Data shown under Y(Numerator): " + transformationRules.getyNumerator());

        int xNum = Integer.parseInt(getDenominator.get(0));
        int yNum = Integer.parseInt(getNumerator.get(0));

        common.scrollToElement(getToalValueFromExcessWeightTolerance);
        common.pause(1);
        common.log("Verifying total of X(Denominator) + Y(Numerator) is shown correct Value in Excess Weight Tolerance");
//		assertEquals(xNum+10+yNum+10, Integer.parseInt(common.findElement(getToalValueFromExcessWeightTolerance).getAttribute("value")),
//				"Data shown under get Toal Value From Excess Weight Tolerance: " + common.findElement(getToalValueFromExcessWeightTolerance).getAttribute("value"));
//
        common.pause(2);
        common.jsClick(closeBtn);
    }

    public void edit_transformation_rule_empty_space_leading_space(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left side menus");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }

        common.pause(30);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.type(searchButton, automationNumberRemoveLeadingSpace);

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(15);
        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.jsClick(editOption);

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonTransformationRule);
        common.jsClick(buttonTransformationRule);
        common.log("Click on Transformation Rule Button.");

        common.pause(25);
        common.waitForElementToBeClickable(driver, enterManufacturerPartNumberTranformationRules, 250);
        ArrayList<String> getManufacturePartNumber = Common.getColumnDataComponentTestData("Material_master",
                "Manufacture Part Number");
        common.pause(15);
        common.fieldClear(enterManufacturerPartNumberTranformationRules, getManufacturePartNumber.get(0));
        common.pause(8);
        common.findElement(enterManufacturerPartNumberTranformationRules).sendKeys(getManufacturePartNumber.get(1));
        common.log("Selected Manufacturer part Number: "
                + common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterGrossWeightTranformationRules, 250);
        ArrayList<String> getGrossWeight = Common.getColumnDataComponentTestData("Material_master", "Gross Weight");
        common.fieldClear(enterGrossWeightTranformationRules, getGrossWeight.get(0));
        common.pause(8);
        common.findElement(enterGrossWeightTranformationRules).sendKeys(getGrossWeight.get(1));
        common.log("Select Gross Weight  Number: "
                + common.findElement(enterGrossWeightTranformationRules).getAttribute("value"));

        common.scrollToElement(mfrPartProfile);
        common.waitForElementToBeClickable(driver, mfrPartProfile, 250);
        common.findElement(mfrPartProfile).sendKeys("AMPL");
        common.pause(15);
        common.findElement(mfrPartProfile).sendKeys(Keys.DOWN);
        common.findElement(mfrPartProfile).sendKeys(Keys.ENTER);

        common.scrollToElement(orderUnit);
        common.waitForElementToBeClickable(driver, orderUnit, 250);
        common.findElement(orderUnit).sendKeys("Bag");
        common.pause(15);
        common.findElement(orderUnit).sendKeys(Keys.DOWN);
        common.findElement(orderUnit).sendKeys(Keys.ENTER);

        common.pause(5);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);
        common.pause(5);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);
        common.scrollToElement(xplant);

        common.waitForElementToBeClickable(driver, xplant, 250);
        common.findElement(xplant).sendKeys("01");
        common.pause(15);
        common.findElement(xplant).sendKeys(Keys.DOWN);
        common.findElement(xplant).sendKeys(Keys.ENTER);
        common.pause(5);

        transformationRules.setManufacturerPartNumber(
                common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"));
        common.log("Manufacturer Part number after space removed is: " + common.findElement(enterManufacturerPartNumberTranformationRules).getAttribute("value"));

        common.pause(5);
        transformationRules
                .setGrossWeight(common.findElement(enterGrossWeightTranformationRules).getAttribute("value"));
        common.log("Gross Weight after space removed is: " + common.findElement(enterGrossWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, uSaveBtn, 250);
        common.log("Click on save button.");
        common.jsClick(uSaveBtn);
        common.pause(150);

        viewProcessLogLeadingSpace(softAssert);

    }

    public void verify_edited_record_in_viewprocesslog(SoftAssert softAssert) throws IOException {
        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Record number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(45);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            //softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);

            common.pause(90);
            common.log("Verifying Manufacturing part number shown correct in forms before");
            ArrayList<String> getManufacturePartNumber = Common.getColumnDataComponentTestData("Material_master",
                    "Manufacture Part Number");
            softAssert.assertEquals(common.findElement(manufacturerPartNumberBefore).getText(), getManufacturePartNumber.get(0),
                    "Before Manufacturing part number in form " + common.findElement(manufacturerPartNumberBefore).getText());

            common.log("Before Manufacturing part number was:" + common.findElement(manufacturerPartNumberBefore).getText());

            common.log("Verifying Manufacturing shown correct in forms after");
            softAssert.assertEquals(getManufacturePartNumber.get(1),
                    common.findElement(manufacturerPartNumberAfter).getText(),
                    "Manufacturing in form " + manufacturerPartNumberAfter.getText());

            common.log("After Manufacturing was:" + common.findElement(manufacturerPartNumberAfter).getText());

            common.log("Verifying Gross weight shown correct in forms before");
            ArrayList<String> getGrossWeight = Common.getColumnDataComponentTestData("Material_master", "Gross Weight");
            softAssert.assertEquals(common.findElement(grossWeightBefore).getText(),
                    getGrossWeight.get(0),
                    "Before Gross weight in form " + common.findElement(grossWeightBefore).getText());

            common.log("Verifying Gross weight shown correct in forms after");
            softAssert.assertEquals(getGrossWeight.get(1),
                    common.findElement(grossWeightAfter).getText(),
                    "After Manufacturer in form " + common.findElement(grossWeightAfter).getText());

            common.log("After Gross weight was:" + common.findElement(grossWeightAfter).getText());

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

    public void edit_transformation_add_leading_zero(SoftAssert softAssert) throws IOException, InterruptedException {
        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left side menus");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }

        common.pause(30);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Record Number search with Automation Number: " + automationNumberLeadingZeros);
        common.type(searchButton, automationNumberLeadingZeros);

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(15);
        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.log("Click on edit option");
        common.jsClick(editOption);

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonTransformationRule);
        common.jsClick(buttonTransformationRule);
        common.log("Click on Transformation Rule Button.");

        common.waitForElementToBeClickable(driver, enterOldMaterialNumberTranformationRules, 250);
        ArrayList<String> getMaterialNumber = Common.getColumnDataComponentTestData("Material_master",
                "Old Material Number");
        common.fieldClear(enterOldMaterialNumberTranformationRules, getMaterialNumber.get(0));
        common.pause(8);
        common.findElement(enterOldMaterialNumberTranformationRules).sendKeys(getMaterialNumber.get(1));
        transformationRules.setOldMaterialNumber(
                common.findElement(enterOldMaterialNumberTranformationRules).getAttribute("value"));
        common.log("Selected Old  Material Number: "
                + common.findElement(enterOldMaterialNumberTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterNetWeightTranformationRules, 250);
        ArrayList<String> getNetWeight = Common.getColumnDataComponentTestData("Material_master", "Net weight");
        common.fieldClear(enterNetWeightTranformationRules, getNetWeight.get(0));
        common.pause(8);
        common.findElement(enterNetWeightTranformationRules).sendKeys(getNetWeight.get(1));

        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);

        common.jsClick(clickDivisionTranformationRules);
        common.jsClick(clickExternalMaterialTranformationRules);
        common.jsClick(clickDivisionTranformationRules);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);

        common.waitForElementToBeClickable(driver, enterGeneralItemCategoryGroupTranformationRules, 250);
        ArrayList<String> getGeneralItems = Common.getColumnDataComponentTestData("Material_master",
                "General Item Cat. Group");
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(getGeneralItems.get(0));
        common.pause(15);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterGeneralItemCategoryGroupTranformationRules).sendKeys(Keys.ENTER);
        transformationRules.setGeneralItem(
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));
        common.log("Selected General Item cat Group: "
                + common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"));

        common.pause(15);
        transformationRules.setNetWeight(common.findElement(enterNetWeightTranformationRules).getAttribute("value"));
        common.log("Select Net Weight  Number: "
                + common.findElement(enterNetWeightTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, uSaveBtn, 250);
        common.log("Click on save button.");
        common.jsClick(uSaveBtn);
        common.pause(150);

        viewProcessLogLeadingZero(softAssert);
    }

    public void verify_edited_record_in_leading_Zero_viewprocesslog(SoftAssert softAssert) throws IOException {

        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Record Number entered is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(25);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            //softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);

            common.pause(90);
            common.log("Verifying Old Material Number shown correct in forms before");
            ArrayList<String> getOldMaterialNumber = Common.getColumnDataComponentTestData("Material_master",
                    "Old Material Number");
            softAssert.assertEquals(common.findElement(oldMaterialNumberBefore).getText(), getOldMaterialNumber.get(0),
                    "Before Old Material Number part number in form " + common.findElement(oldMaterialNumberBefore).getText());

            common.log("Before Old Material Number part number was:" + common.findElement(oldMaterialNumberBefore).getText());

            common.log("Verifying Old Material Number shown correct in forms after");
            softAssert.assertEquals(getOldMaterialNumber.get(1),
                    common.findElement(oldMaterialNumberAfter).getText(),
                    "Old Material Number in form " + oldMaterialNumberAfter.getText());

            common.log("After Old Material Number was:" + common.findElement(oldMaterialNumberAfter).getText());

            common.log("Verifying net weight shown correct in forms before");
            ArrayList<String> getNetWeight = Common.getColumnDataComponentTestData("Material_master", "Net weight");
            softAssert.assertEquals(common.findElement(netWeightBefore).getText(),
                    getNetWeight.get(0),
                    "Before net weight in form " + common.findElement(netWeightBefore).getText());

            common.log("Verifying net weight shown correct in forms after");
            softAssert.assertEquals(getNetWeight.get(1),
                    common.findElement(netWeightAfter).getText(),
                    "After net weight in form " + common.findElement(netWeightAfter).getText());

            common.log("After net weight was:" + common.findElement(netWeightAfter).getText());

            common.log("Close View process log page ");
            common.jsClick(closeIcoForViewChange);

            common.waitForElementToBeClickable(driver, closeIconForProcessLog, 30);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);

            common.pause(60);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
            common.pause(10);
        }
    }

    public void edit_transformation_concatenation() throws IOException, InterruptedException {

        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left side menus");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }

        common.pause(30);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Automation Number is: " + automationNumberConcatenation);
        common.type(searchButton, automationNumberConcatenation);

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(15);
        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.jsClick(editOption);

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonTransformationRule);
        common.jsClick(buttonTransformationRule);
        common.log("Click on Transformation Rule Button.");

        common.pause(5);
        common.waitForElementToBeClickable(driver, ddnLabOffice, 250);
        ArrayList<String> labOffice = Common.getColumnDataComponentTestData("Material_master", "Lab Office");
        common.fieldClear(ddnLabOffice, labOffice.get(0));
        common.pause(8);
        common.findElement(ddnLabOffice).sendKeys(labOffice.get(1));
        common.pause(15);
        common.findElement(ddnLabOffice).sendKeys(Keys.DOWN);
        common.findElement(ddnLabOffice).sendKeys(Keys.ENTER);
        common.pause(3);
        transformationRules
                .setLabOfficeValue(common.findElement(ddnLabOffice).getAttribute("value"));
        common.log("Select Lab/Office : "
                + common.findElement(ddnLabOffice).getAttribute("value"));

        common.pause(8);
        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);

        Thread.sleep(5000);
        common.scrollToElement(enterQualityView);
        common.pause(3);
        ArrayList<String> qualityView = Common.getColumnDataComponentTestData("Material_master", "Quality View");
        common.fieldClear(enterQualityView, qualityView.get(0));
        common.pause(8);
        common.findElement(enterQualityView).sendKeys(qualityView.get(1));
        transformationRules.setQualityViewValue(qualityView.get(1));
        common.log("Value under Quality View is: " + qualityView.get(1));

        Thread.sleep(5000);
        common.pause(15);
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.log("Click on save button.");
        common.jsClick(uSaveBtn);

        common.pause(50);
    }

    public void verify_edited_record_in_Concatenation_viewprocesslog(SoftAssert softAssert) throws IOException {

        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Record number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(25);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            //softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));


            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);

            common.pause(90);
            common.log("Verifying Lab/Office shown correct in forms before");
            ArrayList<String> getLabOffice = Common.getColumnDataComponentTestData("Material_master",
                    "Lab Office");
            softAssert.assertEquals(common.findElement(labOfficeBefore).getText(), getLabOffice.get(0),
                    "Before Lab/Office in form " + common.findElement(labOfficeBefore).getText());

            common.log("Before Lab/Office was:" + common.findElement(labOfficeBefore).getText());

            common.log("Verifying Lab/Office shown correct in forms after");
            softAssert.assertEquals(getLabOffice.get(1),
                    common.findElement(labOfficeAfter).getText(),
                    "Lab/Office in form " + labOfficeAfter.getText());

            common.log("After Lab/Office was:" + common.findElement(labOfficeAfter).getText());

            common.log("Verifying Quality View shown correct in forms before");
            ArrayList<String> getQualityView = Common.getColumnDataComponentTestData("Material_master", "Quality View");
            softAssert.assertEquals(common.findElement(qualityViewBefore).getText(),
                    getQualityView.get(0),
                    "Before Quality View in form " + common.findElement(qualityViewBefore).getText());

            common.log("Verifying Quality View shown correct in forms after");
            softAssert.assertEquals(getQualityView.get(1),
                    common.findElement(qualityViewAfter).getText(),
                    "After Quality View in form " + common.findElement(qualityViewAfter).getText());

            common.log("After Quality View was:" + common.findElement(qualityViewAfter).getText());

            common.log("Close View process log page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(20);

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

    public void edit_transformation_constantValue() throws IOException, InterruptedException {
        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left side menus");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }

        common.pause(30);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Automation Number entered is: " + automationNumberAuthorizationGroup);
        common.type(searchButton, automationNumberAuthorizationGroup);

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(15);
        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.jsClick(editOption);

        common.pause(20);
        common.waitUntilElementToBeVisible(buttonTransformationRule);
        common.jsClick(buttonTransformationRule);
        common.log("Click on Transformation Rule Button.");

        common.pause(150);
        common.waitForElementToBeClickable(driver, enterAuthorizedGroup, 250);
        ArrayList<String> getAuthorizationGroup = Common.getColumnDataComponentTestData("Material_master", "Authorization Group");
        common.fieldClear(enterAuthorizedGroup, getAuthorizationGroup.get(0));
        common.pause(8);
        common.findElement(enterAuthorizedGroup).sendKeys(getAuthorizationGroup.get(1));

        common.findElement(clickDivisionTranformationRules).sendKeys("00");
        common.findElement(clickDivisionTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(clickDivisionTranformationRules).sendKeys(Keys.ENTER);
        Thread.sleep(15000);

        common.pause(30);
        String getValueOfAuthorizedRule = common.findElement(enterAuthorizedGroup).getAttribute("value");
        transformationRules.setAuthorizedRule(getValueOfAuthorizedRule);
        common.log("Value under Authrorized Rule: " + getValueOfAuthorizedRule);

        common.waitForElementToBeClickable(driver, uSaveBtn, 250);
        common.log("Click on save button.");
        common.jsClick(uSaveBtn);

        common.pause(50);
    }

    public void verify_edited_record_in_constantValue_viewprocesslog(SoftAssert softAssert) throws IOException {
        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Record number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(25);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
//			common.pause(25);
//			common.waitUntilElementToBeVisible(headerData);
//			Boolean header = common.findElement(headerData).isDisplayed();
//			common.log("Title is Header data : " + header);

            common.pause(30);
//			common.log("Verifying Authorization group shown correct in forms before");
//			ArrayList<String> getAuthorizationGroup = Common.getColumnDataComponentTestData("Material_master",
//					"Authorization Group");
//			softAssert.assertEquals(common.findElement(authorizationGroupBefore).getText(),getAuthorizationGroup.get(0),
//					"Before Authorization group in form " + common.findElement(authorizationGroupBefore).getText());
//
//			common.log("Before Authorization group was:"+ common.findElement(authorizationGroupBefore).getText());
//
//			common.log("Verifying Authorization group shown correct in forms after");
//			softAssert.assertEquals(getAuthorizationGroup.get(1),
//					common.findElement(authorizationGroupAfter).getText(),
//					"Authorization group in form " + authorizationGroupAfter.getText());
//
//			common.log("After Authorization group was:"+ common.findElement(authorizationGroupAfter).getText());

            common.log("Close View process log page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(20);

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

    public void edit_transformation_Calculation() throws IOException, InterruptedException {
        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left side menus");
        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");
        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }

        common.pause(30);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Enter automation Number: " + automationNumberCalculation);
        common.type(searchButton, automationNumberCalculation);

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(15);
        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitUntilElementToBeVisible(editOption);
        common.jsClick(editOption);

        common.pause(25);
        common.waitForElementToBeClickable(driver, buttonTransformationRule, 250);
        common.jsClick(buttonTransformationRule);
        common.log("Click on Transformation Rule Button.");

        common.pause(250);
        ArrayList<String> getDenominator = Common.getColumnDataComponentTestData("Material_master", "X (Denominator )");
        common.fieldClear(enterDenominator, getDenominator.get(0));
        common.pause(15);
        common.findElement(enterDenominator).sendKeys(getDenominator.get(1));
        transformationRules.setxDenominator(getDenominator.get(1));

        common.pause(15);
        ArrayList<String> getNumerator = Common.getColumnDataComponentTestData("Material_master", "Y ( Numerator ) ");
        common.findElement(enterNemurator).sendKeys(Keys.ENTER);
        common.pause(3);
        common.fieldClear(enterNemurator, getNumerator.get(0));
        common.pause(15);
        String valueInY = getNumerator.get(1);
        common.log("Value entered in y: " + valueInY);
        common.findElement(enterNemurator).sendKeys(valueInY);
        transformationRules.setyNumerator(getNumerator.get(1));

        common.jsClick(enterExternalMaterialGroupTranformationRules);
        common.jsClick(enterBaseUnitOfMeasureTranformationRules);
        common.pause(8);

        Thread.sleep(15000);
        common.waitForElementToBeClickable(driver, uSaveBtn, 250);
        common.log("Click on save button");
        common.jsClick(uSaveBtn);

        common.pause(50);
    }

    public void verify_edited_record_in_Calculation_viewprocesslog(SoftAssert softAssert) throws IOException {
        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }

        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Record number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(25);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);

            common.pause(90);
            common.log("Verifying X (Denominator ) shown correct in forms before");
            ArrayList<String> getXDenominator = Common.getColumnDataComponentTestData("Material_master",
                    "X (Denominator )");
            softAssert.assertEquals(common.findElement(xDenominatorBefore).getText(), getXDenominator.get(0),
                    "Before X (Denominator )in form " + common.findElement(xDenominatorBefore).getText());

            common.log("Before X (Denominator ) was:" + common.findElement(xDenominatorBefore).getText());

            common.pause(5);
            common.log("Verifying X (Denominator ) shown correct in forms after");
            softAssert.assertEquals(getXDenominator.get(1),
                    common.findElement(xDenominatorAfter).getText(),
                    "X (Denominator ) in form " + xDenominatorAfter.getText());

            common.log("After X (Denominator ) was:" + common.findElement(xDenominatorAfter).getText());

            common.pause(5);
            common.log("Verifying Y ( Numerator )  shown correct in forms before");
            ArrayList<String> getYNumerator = Common.getColumnDataComponentTestData("Material_master", "Y ( Numerator ) ");
            softAssert.assertEquals(common.findElement(yNumeratorBefore).getText(),
                    getYNumerator.get(0),
                    "Before Y ( Numerator )  in form " + common.findElement(yNumeratorBefore).getText());

            common.log("Before Y ( Numerator ) was:" + common.findElement(yNumeratorBefore).getText());

            common.pause(5);
            common.log("Verifying Y ( Numerator )  shown correct in forms after");
            softAssert.assertEquals(getYNumerator.get(1),
                    common.findElement(yNumeratorAfter).getText(),
                    "After Manufacturer in form " + common.findElement(yNumeratorAfter).getText());

            common.log("After Y ( Numerator )  was:" + common.findElement(yNumeratorAfter).getText());

            common.pause(5);
            common.log("Close View process log page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(20);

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

    public String getRecordNumberFromListPage() {
        String getUserRecord = getRecordNumber.getText();
        return getUserRecord;
    }

    public void approve_edit_record_With_Add_Leading_Zero_reviewer() {

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(20);
        }
        common.pause(50);
        common.waitForElementToBeClickable(driver, homeTab, 250);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitForElementToBeClickable(driver, inboxMenu, 250);
        common.jsClick(inboxMenu);

        common.pause(30);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(50);
        common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.pause(20);

        common.jsClick(approveBtnReviewer);
        common.log("Click on Approve button");
        common.pause(30);

        common.pause(150);
        common.log("Click on Appprove button. ");
        common.waitUntilElementToBeVisible(childRecordApproveInitiator);
        common.jsClick(childRecordApproveInitiator);
        common.pause(30);
    }

    public void verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Leading_Zero_Approver() {
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.log("Record Number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.pause(30);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(150);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals("ERSA -- Spare Part",
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: ERSA -- Spare Part");

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals("31171504 -- Ball Bearings",
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: 31171504 -- Ball Bearings");

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals("M -- Mechanical engineering",
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: M -- Mechanical engineering");

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals("0001 -- Make - to - Order",
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: 0001 -- Make - to - Order");

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals("L -- Liter",
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: L -- Liter");

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals("G -- Gram",
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: G -- Gram");

        String zeroCountOldMaterialNumber = common.findElement(enterOldMaterialNumberTranformationRules)
                .getAttribute("value");
        final int longStringLength = zeroCountOldMaterialNumber.length();
        int digitCount = common.countDigits(zeroCountOldMaterialNumber);

        common.log("Verifying Old material number count does not increase 18");
        assertEquals(longStringLength, digitCount, "Total lenght count is: " + zeroCountOldMaterialNumber.length());

        String zeroCountNetWeight = common.findElement(enterNetWeightTranformationRules).getAttribute("value");
        common.log("Verifying Zero is being removed from Net Weight Transformation Rules");
        if (zeroCountNetWeight.startsWith("0")) {
            assertFalse("Zero is still in begning. This will fail!", true);
        } else {
            common.log("Zero has been removed: " + zeroCountNetWeight);
        }
    }

    public void verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Concatenation_Approver() throws IOException {
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.log("Record Number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.pause(30);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.pause(20);
//		common.waitUntilElementToBeVisible(buttonTransformationRule);
//		common.jsClick(buttonTransformationRule);
//		common.log("Click on transformation rule");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(150);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals("ERSA -- Spare Part",
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: ERSA -- Spare Part");

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals("31171504 -- Ball Bearings",
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: 31171504 -- Ball Bearings");

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals("M -- Mechanical engineering",
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: M -- Mechanical engineering");

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals("0001 -- Make - to - Order",
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: 0001 -- Make - to - Order");

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals("L -- Liter",
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: L -- Liter");

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals("G -- Gram",
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: G -- Gram");

        ArrayList<String> labOffice = Common.getColumnDataComponentTestData("Material_master", "Lab Office");
        ArrayList<String> qualityView = Common.getColumnDataComponentTestData("Material_master", "Quality View");

        common.log("Verifying Lab/Office value");
        assertEquals(transformationRules.getLabOfficeValue(), "002 -- Laboratory 2",
                "Data shown under Lab/Office: " + transformationRules.getLabOfficeValue());

        common.log("Verifying Quality view value");
        assertEquals(qualityView.get(1), "30",
                "Data shown under Quality view: " + qualityView.get(1));

        common.log("Verifying Base view value");
        assertEquals(labOffice.get(1) + "," + qualityView.get(1), "002,30",
                "Data shown under base view: 002,30");
    }

    public void verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Constant_Value_Approver() throws IOException {
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.log("Record Number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.pause(30);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.pause(20);
//		common.waitUntilElementToBeVisible(buttonTransformationRule);
//		common.jsClick(buttonTransformationRule);
//		common.log("Click on transformation rule");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(150);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals("ERSA -- Spare Part",
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: ERSA -- Spare Part");

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals("31171504 -- Ball Bearings",
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: 31171504 -- Ball Bearings");

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals("M -- Mechanical engineering",
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: M -- Mechanical engineering");

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals("0001 -- Make - to - Order",
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: 0001 -- Make - to - Order");

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals("L -- Liter",
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: L -- Liter");

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals("G -- Gram",
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: G -- Gram");

        common.log("Verifying Authorized Rule is shown constant Value");
        assertEquals(common.findElement(enterAuthorizedGroup).getAttribute("value"), "Group 1",
                "Data shown under Authorized Rule: Group 1");
    }

    public void verify_All_Data_is_Shown_Correct_Under_Transformation_Rule_Calculation_Approver() throws IOException, InterruptedException {
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(20);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }
        common.pause(10);
        common.waitUntilElementToBeVisible(searchButton);
        common.log("Record Number is: " + transformationRules.getRecordNumber());
        common.type(searchButton, transformationRules.getRecordNumber());

        common.waitUntilElementToBeVisible(clickID);
        common.jsClick(clickID);

        common.pause(30);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

        common.pause(20);
//		common.waitUntilElementToBeVisible(buttonTransformationRule);
//		common.jsClick(buttonTransformationRule);
//		common.log("Click on transformation rule");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryTransformationRuleButton);
        common.jsClick(summaryTransformationRuleButton);
        common.log("Click on summary Transformation Rule Button. ");

        common.pause(150);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals("ERSA -- Spare Part",
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: ERSA -- Spare Part");

        common.log("Verifying Material Group is shown correct in forms");
        assertEquals("31171504 -- Ball Bearings",
                common.findElement(enterMaterialGroupTranformationRules).getAttribute("value"),
                "Data in Material Group is: 31171504 -- Ball Bearings");

        common.log("Verifying Industry Sector is shown correct in forms");
        assertEquals("M -- Mechanical engineering",
                common.findElement(enterIndustrySectorTranformationRules).getAttribute("value"),
                "Data in Industry Sector is: M -- Mechanical engineering");

        common.log("Verifying General Item Cat. Group is shown correct in forms");
        assertEquals("0001 -- Make - to - Order",
                common.findElement(enterGeneralItemCategoryGroupTranformationRules).getAttribute("value"),
                "Data in General Item Cat. Group is: 0001 -- Make - to - Order");

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals("L -- Liter",
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: L -- Liter");

        common.log("Verifying Unit of weight is shown correct in forms");
        assertEquals("G -- Gram",
                common.findElement(enterUnitOfWeightTranformationRules).getAttribute("value"),
                "Data in Unit of weight is: G -- Gram");

        ArrayList<String> getNumerator = Common.getColumnDataComponentTestData("Material_master", "Y ( Numerator ) ");
        ArrayList<String> getDenominator = Common.getColumnDataComponentTestData("Material_master", "X (Denominator )");

        common.log("Verifying X(Denominator) is shown correct Value");
        assertEquals("50", getDenominator.get(1),
                "Data shown under X(Denominator): " + getDenominator.get(1));

        common.log("Verifying Y(Numerator) is shown correct Value");
        assertEquals("40", getNumerator.get(1),
                "Data shown under Y(Numerator): " + getNumerator.get(1));

        int xNum = Integer.parseInt(getDenominator.get(1));
        int yNum = Integer.parseInt(getNumerator.get(1));

        common.scrollToElement(getToalValueFromExcessWeightTolerance);
        common.pause(1);
        common.log("Verifying total of X(Denominator) + Y(Numerator) is shown correct Value in Excess Weight Tolerance");
        assertEquals(xNum + 10 + yNum + 10, Integer.parseInt("110"),
                "Data shown under get Toal Value From Excess Weight Tolerance: 110");
    }

    public void viewProcessLogLeadingZero(SoftAssert softAssert) {

        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }
        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Automation number entered is: " + automationNumberLeadingZeros);
        common.type(searchButton, automationNumberLeadingZeros);

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);
            common.pause(25);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(25);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);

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

    public void viewProcessLogLeadingSpace(SoftAssert softAssert) {

        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }
        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);
        common.log("Automation number entered is: " + automationNumberRemoveLeadingSpace);
        common.type(searchButton, automationNumberRemoveLeadingSpace);

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        transformationRules.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);
            common.pause(25);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(25);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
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

    public void select_lookUp_rule() throws InterruptedException {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
        }
        common.waitForElementToBeClickable(driver, dataTab, 250);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.waitForElementToBeClickable(driver, search, 250);
        common.type(search, "Material Master");

        common.waitForElementToBeClickable(driver, materialMaster, 250);
        common.findElement(materialMaster).click();
        common.pause(20);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitForElementToBeClickable(driver, defaultViewOption, 250);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
        }
        common.waitForElementToBeClickable(driver, newRecordBtn, 250);
        common.log("Click on add new record button");
        common.jsClick(newRecordBtn);

        common.pause(10);
        common.scrollToElement(buttonLookUpRule);
        common.waitForElementToBeClickable(driver, buttonLookUpRule, 250);
        common.findElementBy(buttonLookUpRule, "Click on Transformation Rules Button").click();
    }

    public void verify_incorrect_message_is_shown_in_lookup(SoftAssert softAssert) throws InterruptedException, IOException {
        common.pause(30);
        select_lookUp_rule();

        common.waitForElementToBeClickable(driver, enterMaterialTypeTranformationRules, 250);
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("LookUp_QAA-TC-404", "Material Type");
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(getMaterialType.get(0));
        common.pause(8);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterMaterialTypeTranformationRules).sendKeys(Keys.ENTER);
        lookUpRule
                .setMaterialtype(common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));
        common.log("Selected Material Type: "
                + common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, baseUnitOfMeasureInputField, 250);
        ArrayList<String> getBaseUnit = Common.getColumnDataComponentTestData("LookUp_QAA-TC-404", "Base unit of Measure");
        common.findElement(baseUnitOfMeasureInputField).sendKeys(getBaseUnit.get(0));
        common.pause(8);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        lookUpRule
                .setMaterialtype(common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));
        common.log("Selected Base Unit: "
                + common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));

        common.waitForElementToBeClickable(driver, enterVolumeUnitTranformationRules, 250);
        ArrayList<String> getVolumeUnit = Common.getColumnDataComponentTestData("LookUp_QAA-TC-404", "Volume unit");
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(getVolumeUnit.get(0));
        common.pause(8);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.DOWN);
        common.findElement(enterVolumeUnitTranformationRules).sendKeys(Keys.ENTER);
        lookUpRule
                .setMaterialtype(common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));
        common.log("Selected Volume Unit: "
                + common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"));

        common.waitForElementToBeClickable(driver, automationNumber, 250);
        automationNumberRemoveLeadingSpace = common.generateRandomNumber(8);
        common.findElement(automationNumber).sendKeys(automationNumberRemoveLeadingSpace);
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        lookUpRule.setAutomationNumber(getValueOfAutomationNumber);
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);

        common.waitForElementToBeClickable(driver, submitBtn, 250);
        common.jsClick(submitBtn);

        assertEquals("",
                "Material type if ERSA & Base unit of measure is Each then Volume unit should be QA", "");


        common.waitForElementToBeClickable(driver, baseUnitOfMeasureInputField, 250);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(getBaseUnit.get(1));
        common.pause(8);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        lookUpRule
                .setMaterialtype(common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));
        common.log("Changed Base Unit: "
                + common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));

        common.waitForElementToBeClickable(driver, submitBtn, 250);
        common.jsClick(submitBtn);
        common.pause(50);

        verify_View_Process_For_A_Record_lookUp(softAssert);
    }

    public void add_data_in_reviewer_and_verify_existing_data(SoftAssert softAssert) throws InterruptedException, IOException {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(30);
        }
        common.waitForElementToBeClickable(driver, homeTab, 250);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitForElementToBeClickable(driver, inboxMenu, 250);
        common.jsClick(inboxMenu);

        common.waitForElementToBeClickable(driver, searchByRecordNumber, 250);
        common.type(searchByRecordNumber, lookUpRule.getRecordNumber());

        common.pause(25);
        common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");

        common.pause(25);
        common.waitForElementToBeClickable(driver, approveBtnReviewer, 250);
        common.jsClick(approveBtnReviewer);
        common.log("Click on Approve button");
        common.pause(50);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals(lookUpRule.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + lookUpRule.getMaterialtype());

        common.log("Verifying Base Unit is shown correct in forms");
        assertEquals(lookUpRule.getBaseUnit(),
                common.findElement(baseUnitOfMeasureInputField).getAttribute("value"),
                "Data in base unit is: " + lookUpRule.getBaseUnit());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(lookUpRule.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + lookUpRule.getVolumeUnit());

        common.scrollToElement(enterVolumeTranformationRules);
        ArrayList<String> getVolume = Common.getColumnDataComponentTestData("Material_master", "Volume");
        common.fieldClear(enterVolumeTranformationRules, getVolume.get(0));
        common.findElement(enterVolumeTranformationRules).sendKeys(getVolume.get(0));
        String getValueOfVolume = common.findElement(enterVolumeTranformationRules).getAttribute("value");
        lookUpRule.setVolume(getValueOfVolume);
        common.log("Value under Volume " + getValueOfVolume);

        common.waitForElementToBeClickable(driver, childRecordApproveInitiator, 250);
        common.jsClick(childRecordApproveInitiator);
        common.pause(150);

        verify_View_Process_For_A_Record_lookUp(softAssert);
    }

    public void verify_View_Process_For_A_Record_lookUp(SoftAssert softAssert) {
        common.pause(25);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(25);
        }
        if (common.isElementDisplayed(searchClose)) {
            common.jsClick(searchClose);
        }

        common.waitForElementToBeClickable(driver, diw, 250);
        common.jsClick(diw);

        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.log("Click on Material master from left nav");
        common.waitUntilElementToBeVisible(search);
        common.pause(30);

        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(30);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(10);
            common.waitUntilElementToBeVisible(defaultViewOption);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(15);
        }
        common.pause(25);
        common.waitForElementToBeClickable(driver, searchButton, 250);

        common.log("Automation number entered is: " + lookUpRule.getAutomationNumber());
        common.type(searchButton, lookUpRule.getAutomationNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(apply);
        common.jsClick(apply);

        String getUserRecord = getRecordNumber.getText();
        getRecordNumberFromListPage();
        lookUpRule.setRecordNumber(getUserRecord);
        common.log("User record id is: " + getUserRecord);

        common.pause(25);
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

            common.findElement(processLogTitle).click();

            common.pause(25);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(25);
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data : " + header);
            common.pause(25);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(25);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);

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

    public void verify_lookUp_in_approver_and_edit_record(SoftAssert softAssert) throws IOException {
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(20);
        }
        common.pause(60);
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();

        common.waitUntilElementToBeVisible(inboxMenu);
        common.jsClick(inboxMenu);

        common.pause(20);
        common.waitUntilElementToBeVisible(searchByRecordNumber);
        common.log("Record number is: " + transformationRules.getRecordNumber());
        common.type(searchByRecordNumber, transformationRules.getRecordNumber());

        common.pause(25);
        common.waitUntilElementToBeVisible(actionIconForFirstValueReviewer);
        common.jsClick(actionIconForFirstValueReviewer);
        common.log("Click on first value action icon");
        common.pause(25);

        common.waitForElementToBeClickable(driver, approveBtnReviewer, 250);
        common.jsClick(approveBtnReviewer);
        common.log("Click on Approve button from elipsis. ");
        common.pause(30);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals(lookUpRule.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + lookUpRule.getMaterialtype());

        common.waitForElementToBeClickable(driver, baseUnitOfMeasureInputField, 250);
        ArrayList<String> getBaseUnit = Common.getColumnDataComponentTestData("LookUp_QAA-TC-404", "Base unit of Measure");
        common.fieldClear(baseUnitOfMeasureInputField, getBaseUnit.get(1));
        common.pause(2);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(getBaseUnit.get(0));
        common.pause(8);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        lookUpRule
                .setMaterialtype(common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));
        common.log("Selected Base Unit: "
                + common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(lookUpRule.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + lookUpRule.getVolumeUnit());

        common.log("Verifying Volume is shown correct in forms");
        assertEquals(lookUpRule.getVolume(),
                common.findElement(enterVolumeTranformationRules).getAttribute("value"),
                "Data in Volume is: " + lookUpRule.getVolume());

        common.pause(10);
        common.log("Click on Approve button");
        common.waitUntilElementToBeVisible(approverButton);
        common.jsClick(approverButton);

        assertEquals("",
                "Material type if ERSA & Base unit of measure is Each then Volume unit should be QA", "");


        common.waitForElementToBeClickable(driver, baseUnitOfMeasureInputField, 250);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(getBaseUnit.get(1));
        common.pause(8);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.DOWN);
        common.findElement(baseUnitOfMeasureInputField).sendKeys(Keys.ENTER);
        lookUpRule
                .setMaterialtype(common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));
        common.log("Changed Base Unit: "
                + common.findElement(baseUnitOfMeasureInputField).getAttribute("value"));

        if (autoClaimToggle.isSelected()) {
            common.pause(20);
            common.log("Click on Auto claim toggle");
            common.jsClick(autoClaimToggle);
        }

        common.pause(10);
        common.log("Click on Approve button");
        common.waitUntilElementToBeVisible(approverButton);
        common.jsClick(approverButton);

        common.waitForElementToBeClickable(driver, statusCom, 150);
        common.jsClick(statusCom);

        common.pause(150);
        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.log("Record number is: " + lookUpRule.getRecordNumber());
        common.type(searchBoxInboxMenu, lookUpRule.getRecordNumber());

        common.pause(70);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");

        common.pause(30);
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.pause(50);
            common.jsClick(processLogTitle);

            common.pause(50);
            common.jsClick(processLogTitle);

            common.pause(50);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

            common.log("Click on view change");
            common.jsClick(completedViewProcessLog);
            common.pause(50);
//			common.waitUntilElementToBeVisible(headerData);
//			Boolean header = common.findElement(headerData).isDisplayed();
//			common.log("Title is Header data : " + header);
//			common.pause(50);

            common.log("Close View change page ");
            common.jsClick(closeIcoForViewChange);
            common.pause(50);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : ");
//			for (WebElement e : eleColumns) {
//				common.pause(5);
//				common.log("Value is: " + e.getText());
//			}
//			common.pause(50);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);
            common.log("Close View process log page ");
            common.jsClick(closeIconForProcessLog);
            common.pause(50);
        } else if (common.isElementDisplayed(errorMessage)) {
            String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
            common.log("View process log:  " + strProcessLog);
        } else {
            common.log("Blank page appear in view process log popup");
            common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
        }
    }

    public void verify_data_in_initiator_lookUp(SoftAssert softAssert) {
        verify_View_Process_For_A_Record_lookUp(softAssert);

        common.pause(70);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.jsClick(actionIconForFirstValue);
        common.log("Click on first value action icon");

        common.waitUntilElementToBeVisible(summaryButton);
        common.jsClick(summaryButton);
        common.log("Click on summary Icon");

        common.pause(20);
        common.waitUntilElementToBeVisible(summaryLookUpRuleButton);
        common.jsClick(summaryLookUpRuleButton);
        common.log("Click on lookUp Rule for same dataset. ");

        common.pause(150);

        common.log("Verifying Material type is shown correct in forms");
        assertEquals(lookUpRule.getMaterialtype(),
                common.findElement(enterMaterialTypeTranformationRules).getAttribute("value"),
                "Data in Material Type is: " + lookUpRule.getMaterialtype());

        common.log("Verifying Base Unit is shown correct in forms");
        assertEquals(lookUpRule.getBaseUnit(),
                common.findElement(baseUnitOfMeasureInputField).getAttribute("value"),
                "Data in base unit is: " + lookUpRule.getBaseUnit());

        common.log("Verifying Volume Unit is shown correct in forms");
        assertEquals(lookUpRule.getVolumeUnit(),
                common.findElement(enterVolumeUnitTranformationRules).getAttribute("value"),
                "Data in Volume Unit is: " + lookUpRule.getVolumeUnit());
    }

    public void edit_lookup_rule_inititator() {

    }

	public void select_Dataset_And_Flow() throws IOException, InterruptedException {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data tab").click();
		common.pause(10);
		common.jsClick(dataTab);
		common.pause(30);

		if (common.isElementDisplayed(unexpectedAlert)) {
			common.refreshPage();
			common.pause(30);
		}
		common.log("Click on Material master from left nav");
		common.waitUntilElementToBeVisible(search);
		common.pause(20);

		common.type(search, "Material Master");
		common.waitUntilElementToBeVisible(materialMaster);
		common.findElement(materialMaster).click();
		common.pause(50);

		if (!common.isElementDisplayed(defaultView)) {
			common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
			common.pause(2);
			common.waitUntilElementToBeVisible(defaultViewOption);
			common.findElementBy(defaultViewOption, "Click on Default view option").click();
			common.pause(20);
		}
		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on add new record button");
		WebElement newButton = common.findElement(newRecordBtn);
		newButton.click();
		common.pause(10);
		common.waitUntilElementToBeVisible(flowList);
		common.pause(10);

		if (common.isElementDisplayed(DescriptionRuleFlow)) {
			common.findElementBy(DescriptionRuleFlow, "Click on Classification with class type").click();
			common.waitUntilElementToBeVisible(materialType);

		}
	}

}

