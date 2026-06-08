package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;

import static org.testng.Assert.assertTrue;

import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Page.ValidationData;

public class ClassificationUiCommonFunctions extends Locators{

    Common common;

    public ClassificationUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

    public void clickOnClassificationProfile(){
        common.waitForElementToBeClickable(classificationProfile,30).click();
        common.log("click on classification");
    }

    public void createNewClassType(String uniqueIdentifier, String classTypeNameToBeEntered, String relatedDataset){
        common.waitForElementToBeClickable(newClassTypeDropdown,30).click();
        common.waitForElementToBeClickable(classTypeButton,30).click();
        common.log("New class type creation sidesheet is open");
        common.waitForElementToBeClickable(UniqueIdentifierclassType,30).click();
        common.findElement(UniqueIdentifierclassType).sendKeys(uniqueIdentifier);
        common.waitForElementToBeClickable(classTypeName,30).click();
        common.findElement(classTypeName).sendKeys(classTypeNameToBeEntered);
        common.waitForElementToBeClickable(classTypeRelatedDataset,30).click();
        common.findElement(classTypeRelatedDataset).sendKeys(relatedDataset);
        common.waitForElementToBeClickable("//span[contains(text(),'"+relatedDataset+"')]/ancestor::label/span[1]",30).click();
        common.waitForElementToBeClickable(submitBtn,30).click();
        common.log("class type is created");
    }

    public void createClass(String className, String classDescription, String sapClass,String ellipsisIconForClass ){
        common.waitForElementToBeClickable("//span[normalize-space()='"+ellipsisIconForClass+"']/parent::*/parent::*//button[contains(@class, 'mat-button') and contains(@class, 'mdo-button')]",30).click();
        common.waitForElementToBeClickable(newClassButton,30).click();
        common.log("New class sidesheet is open");
        common.waitForElementToBeClickable(enterClassName,30).click();
        common.findElement(enterClassName).sendKeys(className);
        common.waitForElementToBeClickable(descriptionForClass,30).click();
        common.findElement(descriptionForClass).sendKeys(classDescription);
        common.waitForElementToBeClickable(sapClassName,30).click();
        common.findElement(sapClassName).sendKeys(sapClass);
        common.waitForElementToBeClickable(submitButtonRejectionFlow,30).click();
        common.log("New class is created");

    }

    public void createNewCharacteristic(String newCharacteristicName,String characteristicDescription,String HelpText,String characteristicsLength) {
        common.waitForElementToBeClickable(newCharacteristicButton,30).click();
        common.log("new characteristic sidesheet is open");
        common.waitForElementToBeClickable(nameForNewCharacteristic,30).click();
        common.findElement(nameForNewCharacteristic).sendKeys(newCharacteristicName);
        common.waitForElementToBeClickable(descriptionForClass,30).click();
        common.findElement(descriptionForClass).sendKeys(characteristicDescription);
        common.waitForElementToBeClickable(characteristicType,30).click();
        common.waitForElementToBeClickable(characteristicTypeDropdown,30).click();
        common.waitForElementToBeClickable(characteristicLength,30).click();
        common.findElement(characteristicLength).sendKeys(characteristicsLength);
        common.waitForElementToBeClickable(allowMultipleValueToggle,30);
        common.jsClick(allowMultipleValueToggle);
        common.waitForElementToBeClickable(characteristicHelpText,30).click();
        common.findElement(characteristicHelpText).sendKeys(HelpText);
        common.waitForElementToBeClickable(submitButtonRejectionFlow,30).click();
        common.waitForElementToBeInvisible(successfullySavedForm,30);
        common.log("new characteristic is created");
    }

    public void addLanguageInManageLanguage(String selectLanguage,SoftAssert softAssert, String language,String manageLanguageDesc,String helpText){
        common.waitForElementToBeClickable(languagePlusIcon,30).click();
        common.waitForElementToBeClickable(manageLanguageSearch,30).click();
        common.findElement(manageLanguageSearch).sendKeys(language);
        String chooseLanguage = " //p[@class='base no-wrap ng-star-inserted' and normalize-space()='" + selectLanguage + "']";
        common.jsClick(chooseLanguage);
        common.waitForElementToBeClickable(saveButtonView,30).click();
        WebElement validationMessage = common.findElement(fieldsAreRequiredValidation);
        boolean isDisplayed = validationMessage.isDisplayed();
        String actualMessage = validationMessage.getText();
        String expectedMessage = "Fields are required";
        softAssert.assertTrue(isDisplayed, "Validation message is not displayed.");
        softAssert.assertEquals(actualMessage, expectedMessage, "Validation message text does not match the expected value.");
        common.waitForElementToBeClickable(manageLanguageDescription,30).click();
        common.findElement(manageLanguageDescription).sendKeys(manageLanguageDesc);
        common.waitForElementToBeClickable(characteristicHelpText,30).click();
        common.findElement(characteristicHelpText).sendKeys(helpText);
        common.waitForElementToBeClickable(saveButtonView,30).click();
    }

    public void createdClassIsOpen(String className,String newlyCreatedClass) {
        String expandClasstype = "//span[normalize-space()='" + className + "']/..//mat-icon[@role='img'][normalize-space()='chevron_right']";
        common.waitForElementToBeVisible(expandClasstype, 20);
        common.jsClick(expandClasstype);
        common.waitForElementToBeClickable("//span[normalize-space()='"+newlyCreatedClass+"']",30).click();
        common.log("expand created class");
    }

    public boolean verifyIfClassExists(String classTypeToBeVerified)
    {
        boolean classTypeExistsOrNot=false;
        common.waitForElementToBeClickable(searchClasssificationTextBox,60);
        classTypeExistsOrNot=common.isElementDisplayed("//span[normalize-space()='"+classTypeToBeVerified+"']");
        return classTypeExistsOrNot;
    }

    public void deleteTheClassType(String createdClassType) {
        common.waitForElementToBeClickable("//span[normalize-space()='"+createdClassType+"']",30).click();
        common.waitForElementToBeClickable(threeDotIconOnClassTypePage,30).click();
        common.waitForElementToBeClickable(editOption,30).click();
        common.waitForElementToBeClickable(relatedDatasetCrossIcon,30);
        common.jsClick(relatedDatasetCrossIcon);
        common.log("Related dataset removed successfully");
        common.waitForElementToBeClickable(submitButtonRejectionFlow,30).click();
        common.waitForElementToBeInvisible(successfullySavedForm,30);
        common.waitForElementToBeClickable(threeDotIconOnClassTypePage,30).click();
        common.waitForElementToBeClickable(deleteSavedFilters,30).click();
        common.waitForElementToBeClickable(deleteClassTypeButton,30).click();
        common.waitForElementToBeClickable(confirmCancelPopup,30).click();
        common.waitForElementToBeInvisible(classTypeDeleteValidation,30);
        common.log("Class type deleted successfully");
    }

    public void verifyToggleForMultipleValue(SoftAssert softAssert, String createdCharacteristic) {
        common.waitForElementToBeVisible("//td[normalize-space()='"+createdCharacteristic+"']/ancestor::tr//mat-icon[@role='img' and @data-mat-icon-name='fa-ellipsis-h']",30).click();
        common.waitForElementToBeClickable(editOption,30).click();
        if (allowMultipleValueToggle.isSelected()) {
            common.log(" Toggle is ON");
            softAssert.assertTrue(true, "Toggle is ON as expected.");
        } else {
            common.log(" Toggle is OFF");
            softAssert.fail("Toggle is OFF, but it should be ON!");
        }
        common.waitForElementToBeClickable(saveButtonView,30).click();
        common.waitForElementToBeInvisible(successfullySavedForm,30);
    }

    public void verifyHelpText(String helpTextToBeVerified,SoftAssert softAssert,String createdCharacteristic){
        common.waitForElementToBeClickable(characteristicDetails,30).click();
        common.waitForElementToBeVisible("//td[normalize-space()='"+createdCharacteristic+"']/ancestor::tr//mat-icon[@role='img' and @data-mat-icon-name='fa-ellipsis-h']",30).click();
        common.waitForElementToBeClickable(manageLanguagesButton,30).click();
        common.log("manage language page is open");
        boolean helpTextDisplayed=common.waitForElementToBeVisible("//p[normalize-space()='"+helpTextToBeVerified+"']",50).isDisplayed();
        softAssert.assertEquals(helpTextDisplayed,true);
        common.log("helptext verified");
    }

    public void verifyCharacteristicsValidationForParentClass(Map<String, ValidationData> characteristicsData, SoftAssert softAssert) {
        for (Map.Entry<String, ValidationData> entry : characteristicsData.entrySet()) {
            String characteristic = entry.getKey();
            ValidationData validationData = entry.getValue();
            enterDataIntoDifferentCharacteristics(characteristic, validationData.getDataValue());
            verifyValidationMessageFormatForParent(characteristic, validationData.getClassName(), validationData.getDataset(), validationData.getValidationMessage(), softAssert);
        }
    }

    public void enterDataIntoDifferentCharacteristics(String characteristicsName, String dataForCharacteristics) {
        WebElement dynamicCharacteristics = common.waitForElementToBeClickable("(//p[contains(text(),'"+characteristicsName+"')]/ancestor::td/following-sibling::td//input[@placeholder='Value'])[1]", 30);
        common.findElementBy(dynamicCharacteristics,"Clicked on "+characteristicsName).sendKeys(dataForCharacteristics);
        common.log("Entered Data: "+dataForCharacteristics);
        common.waitForElementToBeVisible(submitBtn, 100);
        common.waitUntilElementToBeClickable(submitBtn).click();
        common.log("Clicked on Submit button");
        common.pause(20);
        common.waitForElementToBeVisible(validationMessage, 40);
        try {
            WebElement feildValueTextBox=driver.findElement(By.xpath("(//p[contains(text(),'"+characteristicsName+"')]/ancestor::td/following-sibling::td//input[@placeholder='Value'])[1]"));
            common.log("Cleared value from characteristic field");
            common.fieldClear(feildValueTextBox, "");

        }
        catch(StaleElementReferenceException e) {
            common.log("Stale element caught in element "+dynamicCharacteristics);
            common.pause(20);
            WebElement feildValueTextBox=driver.findElement(By.xpath("(//p[contains(text(),'"+characteristicsName+"')]/ancestor::td/following-sibling::td//input[@placeholder='Value'])[1]"));
            common.log("Cleared value from characteristic field");
            common.fieldClear(feildValueTextBox, "");
        }
    }

    public void verifyValidationMessageFormatForParent(String characteristic, String className, String dataset, String validationDetails, SoftAssert softAssert) {
        String expectedMessage = String.format("Characteristic %s of Class %s in %s dataset - %s", characteristic, className, dataset, validationDetails);
        common.pause(10);
        String actualValidationMessage = common.waitUntilElementToBeVisible(validationMessage).getText();
        softAssert.assertEquals(actualValidationMessage, expectedMessage,"Validation message format does not match expected format");
        common.log("Expected Validation Message: " + expectedMessage);
        common.log("Actual Validation Message: " + actualValidationMessage);
    }

    public void enterDataIntoSomeCharacteristics(String characteristicsName, String dataForCharacteristics) {
        WebElement dynamicCharacteristics = common.waitForElementToBeClickable("//p[normalize-space()='" + characteristicsName + "']/../../following-sibling::div//input[@placeholder='Value'][last()]", 30);
        common.findElementBy(dynamicCharacteristics,"Clicked on "+characteristicsName).sendKeys(dataForCharacteristics);
        common.log("Entered "+dataForCharacteristics);
    }

    public void addMultiLineForCharacteristics(String characteristicsName) {
        WebElement dynamicAdditionIcon = common.waitForElementToBeClickable("//p[normalize-space()='" + characteristicsName +"']/ancestor::div[contains(@class, 'f-row')]//button[.//mat-icon[@fonticon='fa-circle-plus']]", 30);
        common.findElementBy(dynamicAdditionIcon,"Clicked on "+characteristicsName+" add icon").click();
    }

    public void removeMultiLineForCharacteristics(String characteristicsName) {
        WebElement dynamicCharacteristics = common.waitForElementToBeClickable("(//p[contains(text(),'"+characteristicsName+"')]/ancestor::td/following-sibling::td//input[@placeholder='Value'])[last()]", 30);
        common.moveToElement(dynamicCharacteristics);
        common.log("Moved to the last line of "+dynamicCharacteristics);
        WebElement dynamicDeletionIcon = common.waitForElementToBeClickable("(//p[contains(text(),'"+characteristicsName+"')]/ancestor::td/following-sibling::td//input[@placeholder='Value'])[last()]/../../../../following-sibling::div//mat-icon[@fonticon='fa-trash-can']", 30);
        common.findElementBy(dynamicDeletionIcon,"Clicked on "+characteristicsName+" delete icon").click();
    }

    public void clearDataFromSomeCharacteristics(String characteristicsName) {
        WebElement dynamicCharacteristics = common.waitForElementToBeClickable("(//p[contains(text(),'"+characteristicsName+"')]/ancestor::td/following-sibling::td//input[@placeholder='Value'])[last()]", 30);
        common.fieldClear(dynamicCharacteristics, "Cleared data from Required characteristics");
    }

    public void addDynamicClass(String dynamicClassName) {
        common.waitUntilElementToBeClickable(searchDynamicClassValidation);
        common.jsClick(searchDynamicClassValidation);
        common.log("Click on Search class for Dynamic Class Validation");
        WebElement DynamicClassXpath = common.waitForElementToBeClickable("//span[contains(text(),'"+dynamicClassName+"')]/preceding-sibling::span",30);
        common.jsClick(DynamicClassXpath);
        common.log("Click on Dynamic class");
    }

    public void verifyCharacteristicsValidationForChildClass(Map<String, ValidationData> characteristicsData,String temporaryRecordNumber, SoftAssert softAssert) {
        for (Map.Entry<String, ValidationData> entry : characteristicsData.entrySet()) {
            String characteristic = entry.getKey();
            ValidationData validationData = entry.getValue();
            enterDataIntoDifferentCharacteristics(characteristic, validationData.getDataValue());
            verifyValidationMessageFormatForChild(characteristic, validationData.getClassName(), validationData.getDataset(), temporaryRecordNumber, validationData.getValidationMessage(), softAssert);
        }
    }

    public void verifyValidationMessageFormatForChild(String characteristic, String className, String dataset, String temproraryRecordNumber,String validationDetails, SoftAssert softAssert) {
        String expectedMessage = String.format("Characteristic %s of Class %s in %s dataset for the record %s - %s", characteristic, className, dataset, temproraryRecordNumber, validationDetails);
        common.pause(10);
        String actualValidationMessage = common.waitUntilElementToBeVisible(validationMessage).getText();
        softAssert.assertEquals(actualValidationMessage, expectedMessage,"Validation message format does not match expected format");
        common.log("Expected Validation Message: " + expectedMessage);
        common.log("Actual Validation Message: " + actualValidationMessage);
 	 }

    public void verifyValidationsFromCharacteristics(SoftAssert softAssert) {
        common.waitForElementToBeVisible(outputAreaLines.get(0), 30);

        String consoleOutputLine2 = outputAreaLines.get(2).getText();
        common.log("Console Output Line 2: " + consoleOutputLine2);

        String validationPassedMessageNumeric = "Characteristic NUMERIC of Class Static Validation Class in Material Master dataset - Field value should be of numeric type";
        String validationPassedMessageNegative = "Characteristic NEGATIVE of Class Static Validation Class in Material Master dataset - Negative values are not allowed. Please enter a valid value";
        String validationPassedMessageUppercase = "Characteristic UPPERCASE of Class Static Validation Class in Material Master dataset - Only uppercase letters are allowed";
        String validationPassedMessageLength = "Characteristic LENGTH of Class Static Validation Class in Material Master dataset - value exceeds character limit of 5 characters";
        String validationPassedMessageDecimal = "Characteristic DECIMAL of Class Static Validation Class in Material Master dataset - Field value should contain maximum 5 decimal places";
        String validationPassedMessageUOM = "Characteristic UOM of Class Static Validation Class in Material Master dataset - Characteristic UOM is defined to have a UOM in the taxonomy. Please specify UOM";
        String validationPassedMessageStringDup = "Characteristic STRING DUPLICACY of Class Static Validation Class in Material Master dataset - Duplicate entries are not allowed. Please enter a unique value";
     // String validationPassedMessageRequired = "Characteristic REQUIRED of Class Static Validation Class in Material Master dataset - is a required characteristic";
     // commenting above and below lines due to raised bug: https://prospectasoftware.atlassian.net/browse/AT85-949
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageNumeric), "Error: Missing validation for 'Numeric' characteristic in Static Validation Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageNegative), "Error: Missing validation for 'Negative' characteristic in Static Validation Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageUppercase), "Error: Missing validation for 'Uppercase' characteristic in Static Validation Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageLength), "Error: Missing validation for 'Length' characteristic in Static Validation Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageDecimal), "Error: Missing validation for 'Decimal' characteristic in Static Validation Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageUOM), "Error: Missing validation for 'UOM' characteristic in Static Validation Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageStringDup), "Error: Missing validation for 'String Duplication' characteristicin Static Validation Class.");
    //  softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageRequired), "Error: Missing validation for 'Required' characteristic in Static Validation Class.");

        boolean allValidationsPassed = consoleOutputLine2.contains(validationPassedMessageNumeric) &&
                                        consoleOutputLine2.contains(validationPassedMessageNegative) &&
                                        consoleOutputLine2.contains(validationPassedMessageUppercase) &&
                                        consoleOutputLine2.contains(validationPassedMessageLength) &&
                                        consoleOutputLine2.contains(validationPassedMessageDecimal) &&
                                        consoleOutputLine2.contains(validationPassedMessageUOM) &&
                                        consoleOutputLine2.contains(validationPassedMessageStringDup) ;
                                       // &&consoleOutputLine2.contains(validationPassedMessageRequired);

        if (allValidationsPassed) {
            common.log("Success: All validation checks passed.");
        }
    }
    
public void selectDropdownValueFromRightSectionPanel_WithCheckboxDropDownValues(String dynamicClassName) {
	common.waitUntilElementToBeClickable(dynamicClassDropdownArrowBtn);
	common.jsClick(dynamicClassDropdownArrowBtn);
	common.log("Clicked on Arrow icon");
	common.waitUntilElementToBeVisible(searchButtonRecordNumberApprover);
	common.waitUntilElementToBeClickable(searchButtonRecordNumberApprover).click();
	common.waitUntilElementToBeVisible(searchButtonRecordNumberApprover);
	common.waitUntilElementToBeClickable(searchButtonRecordNumberApprover).sendKeys(dynamicClassName);
	common.log("Click on Search Icon and entered "+dynamicClassName);
	WebElement dynamicClassCheckbox = common.waitForElementToBeClickable("//span[contains(text(),'"+dynamicClassName+"')]//ancestor::span/preceding-sibling::span",40);
	common.findElementBy(dynamicClassCheckbox, "Clicked on "+dynamicClassName+" checkbox").click();
}
    
    public void openClassAndCharacteristicsXFuseInterface() {
		common.waitUntilElementToBeClickable(searchCharacteristics);
		common.jsClick(searchCharacteristics);
		common.log("Clicking on Search Characterstics");
    }
    
    public void selectAllCharacteristicsInXFuseInterface() {
    	common.switchToDefaultContent();
    	common.switchToIframe(parentIframeOfOnlineExcel);
    	common.switchToIframe(iframeOfCharecteristicWindow);
    	common.waitUntilElementToBeClickable(selectAllCheckboxForCharacteristics);
    	common.jsClick(selectAllCheckboxForCharacteristics);
    	common.log("Click on Select All");
    	common.waitUntilElementToBeClickable(okButtonInClassXFuseInterface);
    	common.jsClick(okButtonInClassXFuseInterface);
    	common.log("Click on Ok");
    }
    
    public void verifyValidationsFromCharacteristicsInDynamicClass(SoftAssert softAssert) {
        common.waitForElementToBeVisible(outputAreaLines.get(0), 30);
        StringBuilder consoleOutputCombined = new StringBuilder();
        for (int i = 2; i <= 9; i++) {
            consoleOutputCombined.append(outputAreaLines.get(i).getText()).append(" ");
        }

        String consoleOutput = consoleOutputCombined.toString().trim();
        common.log("Console Output: " + consoleOutput);

        String validationPassedMessageNumeric = "Characteristic NUMERIC of Class Dynamic Validation Class in Material Master dataset - Field value should be of numeric type";
        String validationPassedMessageNegative = "Characteristic NEGATIVE of Class Dynamic Validation Class in Material Master dataset - Negative values are not allowed. Please enter a valid value";
        String validationPassedMessageUppercase = "Characteristic UPPERCASE of Class Dynamic Validation Class in Material Master dataset - Only uppercase letters are allowed";
        String validationPassedMessageLength = "Characteristic LENGTH of Class Dynamic Validation Class in Material Master dataset - value exceeds character limit of 5 characters";
        String validationPassedMessageDecimal = "Characteristic DECIMAL of Class Dynamic Validation Class in Material Master dataset - Field value should contain maximum 5 decimal places";
        String validationPassedMessageUOM = "Characteristic UOM of Class Dynamic Validation Class in Material Master dataset - Characteristic UOM is defined to have a UOM in the taxonomy. Please specify UOM";
        String validationPassedMessageStringDup = "Characteristic STRING DUPLICACY of Class Dynamic Validation Class in Material Master dataset - Duplicate entries are not allowed. Please enter a unique value";
        
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageNumeric), "Error: Missing validation for 'Numeric' characteristic in Dynamic Validation Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageNegative), "Error: Missing validation for 'Negative' characteristic in Dynamic Validation Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageUppercase), "Error: Missing validation for 'Uppercase' characteristic in Dynamic Validation Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageLength), "Error: Missing validation for 'Length' characteristic in Dynamic Validation Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageDecimal), "Error: Missing validation for 'Decimal' characteristic in Dynamic Validation Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageUOM), "Error: Missing validation for 'UOM' characteristic in Dynamic Validation Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageStringDup), "Error: Missing validation for 'String Duplication' characteristic in Dynamic Validation Class.");

        boolean allValidationsPassed = consoleOutput.contains(validationPassedMessageNumeric) &&
                                       consoleOutput.contains(validationPassedMessageNegative) &&
                                       consoleOutput.contains(validationPassedMessageUppercase) &&
                                       consoleOutput.contains(validationPassedMessageLength) &&
                                       consoleOutput.contains(validationPassedMessageDecimal) &&
                                       consoleOutput.contains(validationPassedMessageUOM) &&
                                       consoleOutput.contains(validationPassedMessageStringDup);

        if (allValidationsPassed) {
            common.log("Success: All validation checks passed.");
        }
    }
    
    public void verifyValidationsFromCharacteristicsInChildStaticClass(SoftAssert softAssert) {
        common.waitForElementToBeVisible(outputAreaLines.get(0), 30);

        String consoleOutputLine2 = outputAreaLines.get(2).getText();
        common.log("Console Output Line 2: " + consoleOutputLine2);

        String validationPassedMessageNumeric = "Characteristic NUMERIC of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - Field value should be of numeric type";
        String validationPassedMessageNegative = "Characteristic NEGATIVE of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - Negative values are not allowed. Please enter a valid value";
        String validationPassedMessageUppercase = "Characteristic UPPERCASE of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - Only uppercase letters are allowed";
        String validationPassedMessageLength = "Characteristic LENGTH of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - value exceeds character limit of 5 characters";
        String validationPassedMessageDecimal = "Characteristic DECIMAL of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - Field value should contain maximum 5 decimal places";
        String validationPassedMessageUOM = "Characteristic UOM of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - Characteristic UOM is defined to have a UOM in the taxonomy. Please specify UOM";
        String validationPassedMessageStringDup = "Characteristic STRING DUPLICACY of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - Duplicate entries are not allowed. Please enter a unique value";
     // String validationPassedMessageRequired = "Characteristic REQUIRED of Class Static Child Class in Purchase Info Record dataset for the record PIR101 - is a required characteristic";
     // commenting above and below lines due to raised bug: https://prospectasoftware.atlassian.net/browse/AT85-949
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageNumeric), "Error: Missing validation for 'Numeric' characteristic in Static Child Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageNegative), "Error: Missing validation for 'Negative' characteristic in Static Child Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageUppercase), "Error: Missing validation for 'Uppercase' characteristic in Static Child Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageLength), "Error: Missing validation for 'Length' characteristic in Static Child Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageDecimal), "Error: Missing validation for 'Decimal' characteristic in Static Child Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageUOM), "Error: Missing validation for 'UOM' characteristic in Static Child Class.");
        softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageStringDup), "Error: Missing validation for 'String Duplication' characteristic in Static Child Class.");
    //  softAssert.assertTrue(consoleOutputLine2.contains(validationPassedMessageRequired), "Error: Missing validation for 'Required' characteristic in Static Child Class.");

        boolean allValidationsPassed = consoleOutputLine2.contains(validationPassedMessageNumeric) &&
                                        consoleOutputLine2.contains(validationPassedMessageNegative) &&
                                        consoleOutputLine2.contains(validationPassedMessageUppercase) &&
                                        consoleOutputLine2.contains(validationPassedMessageLength) &&
                                        consoleOutputLine2.contains(validationPassedMessageDecimal) &&
                                        consoleOutputLine2.contains(validationPassedMessageUOM) &&
                                        consoleOutputLine2.contains(validationPassedMessageStringDup) ;
                                       // &&consoleOutputLine2.contains(validationPassedMessageRequired);

        if (allValidationsPassed) {
            common.log("Success: All validation checks passed.");
        }
    }
    
    public void verifyValidationsFromCharacteristicsInChildDynamicClass(SoftAssert softAssert) {
        common.waitForElementToBeVisible(outputAreaLines.get(0), 30);
        StringBuilder consoleOutputCombined = new StringBuilder();
        for (int i = 2; i <= 8; i++) {
            consoleOutputCombined.append(outputAreaLines.get(i).getText()).append(" ");
        }

        String consoleOutput = consoleOutputCombined.toString().trim();
        common.log("Console Output: " + consoleOutput);

        String validationPassedMessageNumeric = "Characteristic NUMERIC of Class Dynamic Child Class in Purchase Info Record dataset for the record PIR101 - Field value should be of numeric type";
        String validationPassedMessageNegative = "Characteristic NEGATIVE of Class Dynamic Child Class in Purchase Info Record dataset for the record PIR101 - Negative values are not allowed. Please enter a valid value";
        String validationPassedMessageUppercase = "Characteristic UPPERCASE of Class Dynamic Child Class in Purchase Info Record dataset for the record PIR101 - Only uppercase letters are allowed";
        String validationPassedMessageLength = "Characteristic LENGTH of Class Dynamic Child Class in Purchase Info Record dataset for the record PIR101 - value exceeds character limit of 5 characters";
        String validationPassedMessageDecimal = "Characteristic DECIMAL of Class Dynamic Child Class in Purchase Info Record dataset for the record PIR101 - Field value should contain maximum 5 decimal places";
        String validationPassedMessageUOM = "Characteristic UOM of Class Dynamic Child Class in Purchase Info Record dataset for the record PIR101 - Characteristic UOM is defined to have a UOM in the taxonomy. Please specify UOM";
        String validationPassedMessageStringDup = "Characteristic STRING DUPLICACY of Class Dynamic Child Class in Purchase Info Record dataset for the record PIR101 - Duplicate entries are not allowed. Please enter a unique value";
        
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageNumeric), "Error: Missing validation for 'Numeric' characteristic in Dynamic Child Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageNegative), "Error: Missing validation for 'Negative' characteristic in Dynamic Child Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageUppercase), "Error: Missing validation for 'Uppercase' characteristic in Dynamic Child Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageLength), "Error: Missing validation for 'Length' characteristic in Dynamic Child Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageDecimal), "Error: Missing validation for 'Decimal' characteristic in Dynamic Child Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageUOM), "Error: Missing validation for 'UOM' characteristic in Dynamic Child Class.");
        softAssert.assertTrue(consoleOutput.contains(validationPassedMessageStringDup), "Error: Missing validation for 'String Duplication' characteristic in Dynamic Child Class.");

        boolean allValidationsPassed = consoleOutput.contains(validationPassedMessageNumeric) &&
                                       consoleOutput.contains(validationPassedMessageNegative) &&
                                       consoleOutput.contains(validationPassedMessageUppercase) &&
                                       consoleOutput.contains(validationPassedMessageLength) &&
                                       consoleOutput.contains(validationPassedMessageDecimal) &&
                                       consoleOutput.contains(validationPassedMessageUOM) &&
                                       consoleOutput.contains(validationPassedMessageStringDup);

        if (allValidationsPassed) {
            common.log("Success: All validation checks passed.");
        }
    }

    public void enterDropdownDataInCharacteristics(String characteristicsName, String dataForCharacteristics, String Dropdownvalue) {
        WebElement dynamicCharacteristics = common.waitForElementToBeClickable("//p[normalize-space()='" + characteristicsName + "']/../../following-sibling::div//input[@placeholder='Value'][last()]", 30);
        common.findElementBy(dynamicCharacteristics, "Clicked on " + characteristicsName).sendKeys(dataForCharacteristics);
        common.log("Entered " + dataForCharacteristics);
        WebElement dropDownCharacteristic = common.waitForElementToBeClickable("//span[@class='mat-option-text' and contains(text(), '" + Dropdownvalue + "')] ", 30);
        common.jsClick(dropDownCharacteristic);
    }

    public void selectDynamicClass(String dynamicClassToBeSelected) {
        common.waitForElementToBeClickable(selectDynamicClasses, 30).click();
        common.waitForElementToBeClickable(searchInFilter, 30);
        common.jsClick(searchInFilter);
        common.findElement(searchInFilter).sendKeys(dynamicClassToBeSelected);
        String dynamicXpathOfDynamicClass = "//span[contains(text(),'"+dynamicClassToBeSelected+"')]/ancestor::lib-checkbox//input";
        common.waitForElementToBeClickable(dynamicXpathOfDynamicClass, 30);
common.jsClick(dynamicXpathOfDynamicClass);
        common.waitForElementToBeClickable(selectDynamicClasses, 30);
        common.jsClick(selectDynamicClasses);
    }

    public void addMultiLineCharacteristic(String characteristicsName, String dataForCharacteristics) {
        WebElement dynamicCharacteristics = common.waitForElementToBeClickable("(//p[normalize-space()='" + characteristicsName + "']/../../following-sibling::div//input[contains(@class, 'mat-input-element')])[last()]", 30);
        common.findElementBy(dynamicCharacteristics, "Clicked on " + characteristicsName).sendKeys(dataForCharacteristics);
        common.log("Entered " + dataForCharacteristics);

    }
    
    public void searchClassOrClassType(String characteristicsName) {
    	common.waitUntilElementToBeClickable(searchBarClassification);
    	common.jsClick(searchBarClassification);
    	common.findElement(searchBarClassification).sendKeys(characteristicsName);
    	common.log("Click on Seach Classification and value "+characteristicsName);
    }
    
    public void clickOnAutomationClass() {
    	common.pause(10);
    	common.waitUntilElementToBeClickable(materialClassTypeArrowBtn).click();
    	common.waitUntilElementToBeClickable(automationClass).click();
    	common.log("Click on expand arrow and clicked Automation Class ");
    }
    
    public void clickOnCharacteristicsDetails() {
    	common.waitUntilElementToBeClickable(characteristicDetails).click();
    	common.log("Click on Characteristic Details");
    }
    
    public void checkAnyCharacteristicsArePresentIfPresentThenDelete(SoftAssert softAssert) {
    	if(common.isDisplayed(nothingToSeeMsg)) {
    		common.log("No characteristics are present");
    	}
    	else {
    		common.log("Characteristics are present");
    		deleteAllCharacteristics(softAssert);
    	}
    }
    
    public void deleteAllCharacteristics(SoftAssert softAssert) {
    	common.waitUntilElementToBeClickable(selectAllCharacteristicsCheckbox).click();
    	common.log("Click on Select all checkbox");
    	common.waitUntilElementToBeClickable(selectAllCheckboxArrowButton).click();
    	common.waitUntilElementToBeClickable(deleteCharacteristics).click();
    	common.log("Selected all checkbox and Click on Delete");
    	common.waitUntilElementToBeClickable(confirmCancelPopup).click();
    	common.log("Click on Confirm");
		boolean isNothingToSeeHereVisible = common.findElement(nothingToSeeMsg).isDisplayed();
		softAssert.assertTrue(isNothingToSeeHereVisible, "Nothing to See here should be visible but is not");
    	common.log("All characteristics have been Deleted");
    }
    
    public void clickOnSyncNow(SoftAssert softAssert) {
    	common.waitUntilElementToBeClickable(threeDotCharacteristics).click();
    	common.log("Click on three dot");
    	common.waitUntilElementToBeClickable(syncNowForClass).click();
		common.log("Click on Sync now");
		common.waitUntilElementToBeVisible(dataSyncingNotification);
		common.log("Data syncing progress notification is visible");
    }
    
    public void verifyCharacteristicsAreVisible(String characteristicName) {
    	common.waitForElementToBeVisible("(//td[normalize-space()='"+characteristicName+"'])[1]", 30);
    	common.log("Verified characteristic "+characteristicName+" name is visible");
    }
    
    public void changeLanguageInClassification(String languageName) {
    	common.waitUntilElementToBeClickable(languageClassificationButton).click();
    	common.log("Click on Language button");
    	WebElement dynamicLanguageXPath = common.waitForElementToBeClickable("//button[normalize-space()='"+languageName+"']", 30);
    	common.findElementBy(dynamicLanguageXPath, "Click on "+languageName).click();
    }
   
    public void openDropdownValues() {
    	common.waitUntilElementToBeClickable(dropdownCharacteristics).click();
    	common.log("Click on Dropdown and open dropdown values");
    }
    
    public void verifyDropdownAndMultilingualValueInCharacteristics(String dropdownValue, String multilingualDropdownValue, SoftAssert softAssert) {
    	common.waitForElementToBeVisible("//p[normalize-space()='"+dropdownValue+"']", 30);
    	common.log(dropdownValue+" value is visible in English Language");
    	WebElement dynamicLanguageXPath = common.waitForElementToBeClickable("//p[normalize-space()='"+dropdownValue+"']/../../following-sibling::div//mat-icon", 30);
    	common.findElementBy(dynamicLanguageXPath, "Click on Multi language button").click();
    	WebElement dynamicMultiLingualXPath = common.waitForElementToBeClickable("//p[normalize-space()='German']/../../preceding-sibling::div//p[normalize-space()='"+multilingualDropdownValue+"']", 30);
    	softAssert.assertTrue(dynamicMultiLingualXPath.isDisplayed(),multilingualDropdownValue+" value is not visible in German language");
    	common.log(multilingualDropdownValue+" value is visible in German language");
    }
    
    public void searchCharacteristicsInClassification(String characteristicsName) {
    	common.waitUntilElementToBeClickable(searchCharacteristicsInClassification).click();
    	common.findElementBy(searchCharacteristicsInClassification, "Click on Search and enter value "+characteristicsName).sendKeys(characteristicsName);
    }
    
}