package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class EditDatasetUiCommonFunctions extends Locators{

	Common common;
    public EditDatasetUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

	public void clickFeildToOpenFeildProperties(String feildName) {
		String dynamicXpathForField ="//*[text()='"+feildName+"']/ancestor::mat-card//mat-icon";
		
		common.waitForElementToBeClickable(dynamicXpathForField, 20);

		try {
			common.waitForElementToBeClickable(dynamicXpathForField, 20).click();
		} catch (Exception e) {
			common.pause(10);
			common.waitForElementToBeClickable(dynamicXpathForField, 20).click();
			
		}
		common.log("Clicked on "+ feildName);
		
		
	}
	
	public String changeFieldLengthAndGetErrorMessage(String length)
	{
		common.findElement(fieldLengthDropDown).sendKeys(length);
		String errorMessageOnUiForLengthUpdate = common.findElement(normalMessageFieldType).getText();
		
		common.keyPressUsingActionClass(Keys.ESCAPE);
		common.pause(10);
		common.log("changed field length "+ length);
		return errorMessageOnUiForLengthUpdate;
	}
	
	public void verifyValidationMessageWhenFeildLengthUpdated(String messageToBeVerifiyed,String messageOnUi,String feildName,SoftAssert softAssert) {
		//String errorMessageOnUiForLengthUpdate = common.findElement(normalMessageFieldType).getText();
		softAssert.assertEquals(messageOnUi,messageToBeVerifiyed, "The validation for message has failed for feild "+feildName+" : Expected - "+messageToBeVerifiyed+" Actual : "+messageOnUi);
		common.log("Verified the expected string message : " + messageToBeVerifiyed);
		common.log("Actual string message on UI : " + messageOnUi);	
	}
	

	
	public void clearLengthValue() {

		common.findElement(fieldLengthDropDown).sendKeys(Keys.META, "a");

		common.pause(2);

		common.findElement(fieldLengthDropDown).sendKeys(Keys.CONTROL, "a");

		common.pause(20);

		common.findElement(fieldLengthDropDown).sendKeys(Keys.DELETE);

		common.pause(5);
		common.log("clear the field value "+ fieldLengthDropDown);
	}
	
	public void clickFeildToOpenGridFeildProperties(String feildName) {
		String dynamicXpathForField ="//*[text()='"+feildName+"']/ancestor::mat-card//mat-icon";
		
		common.waitForElementToBeClickable(dynamicXpathForField, 20);

		try {
			common.waitForElementToBeClickable(dynamicXpathForField, 20).click();
		} catch (Exception e) {
			common.pause(10);
			common.waitForElementToBeClickable(dynamicXpathForField, 20).click();
		}
		common.pause(10);
		common.waitForElementToBeClickable(gridListUpIcon, 30).click();
		common.log("Expanding the grid field "+feildName);
	}
	
	public void clickHirearchyStructureField(String hierarchyName) {
		common.waitForElementToBeClickable("//lib-text-line[@type='base' and @class='hierarchy-name text-overflow ng-star-inserted' and text()='"+hierarchyName+"']", 20);
		common.jsClick("//lib-text-line[@type='base' and @class='hierarchy-name text-overflow ng-star-inserted' and text()='"+hierarchyName+"']");
	}
	
	public void clickSubHirearchyStructureField(String subHierarchyName) {
		common.waitForElementToBeClickable("//lib-text-line[@class='hierarchy-name text-overflow ng-star-inserted' and text()='"+subHierarchyName+"']", 20);
		common.jsClick("//lib-text-line[@class='hierarchy-name text-overflow ng-star-inserted' and text()='"+subHierarchyName+"']");
	}


	public void clickOnSearchFields() {
		common.waitForElementToBeVisible(searchFieldDataset,5);
		common.waitForElementToBeClickable(searchFieldDataset, 10).click();
	}

	public void enterSearchTextInSearchFeildTextBox(String feildNameToBeSearched) {
		common.waitForElementToBeClickable(searchFieldDataset, 10).sendKeys(feildNameToBeSearched);
		common.pause(10);
	}

	public void enterFeildName(String feildNameToBeGiven){
		common.waitForElementToBeClickable(enterFieldName,10).click();
		common.waitForElementToBeVisible(enterFieldName,10).sendKeys(feildNameToBeGiven);
	}
	public void verifyInvalidFeildNameErrorMessage(String errorMessageToBeVerified,SoftAssert softAssert){
		String datasetvalidMsg = common.waitForElementToBeVisible(datasetValidationForGridName, 30).getText();
		common.log("Validation message for Grid Name is : " + datasetvalidMsg);
		softAssert.assertEquals(datasetvalidMsg, errorMessageToBeVerified);
	}
}
