package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DaxeValidationPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	TransformationRules transformationRules;
	CreationOfParentWithChild creationOfParentWithChild;

	public DaxeValidationPage(WebDriver driver) throws FileNotFoundException {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		transformationRules = new TransformationRules();
		creationOfParentWithChild = new CreationOfParentWithChild();


	}

	public void validate_Error_messages_In_Daxe_Flow_at_Initiator(SoftAssert softAssert) throws IOException {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data Tab").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(materialMaster);
		common.findElementBy(materialMaster, "Click on Material Master Data Tab").click();

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on New Record Button");
		common.jsClick(newRecordBtn);

		common.pause(30);
		common.waitUntilElementToBeVisible(daxeValidationFlow);
		common.log("Click on DAXE Validation Flow");
		common.jsClick(daxeValidationFlow);

		common.pause(30);

		common.waitUntilElementToBeVisible(materialTypeOneColumn);
		ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("Material_master_OneColumnLayout",
				"Material_type");
		common.jsClick(materialTypeOneColumn);
		common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
		common.pause(10);
		common.findElement(materialTypeOneColumn).sendKeys(Keys.DOWN);
		common.findElement(materialTypeOneColumn).sendKeys(Keys.ENTER);
		common.pause(10);

		String osName = System.getProperty("os.name");
		if (osName.contains("Window")){
			common.findElement(materialTypeOneColumn).sendKeys(Keys.CONTROL, "a");
			common.pause(5);}
		else {
			common.findElement(materialTypeOneColumn).sendKeys(Keys.META, "a");
			common.pause(5);
		}
		common.findElement(materialTypeOneColumn).sendKeys(Keys.DELETE);
		common.pause(10);

		common.findElement(materialTypeOneColumn).sendKeys(getMaterialType.get(0));
		common.pause(10);
		common.waitUntilElementToBeVisible(sparePartOption);
		common.jsClick(sparePartOption);
		common.pause(5);
		String getValueOfMaterialType = common.findElement(materialTypeOneColumn).getAttribute("value");
		creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

		common.log("Click on Expand Plant Data Button");
		common.jsClick(expandPlantDataButton);
		common.pause(10);

		common.waitForElementToBeClickable(driver, addplantData001, 100);
		common.log("Click on Plus icon to add Plant 0001");
		common.jsClick(addplantData001);
		common.pause(30);

		common.waitUntilElementToBeVisible(materialGroupOneColumn);
		ArrayList<String> getMatrialGroup = Common.getColumnDataComponentTestData("QAA-TC-540",
				"Material Group");
		common.findElement(materialGroupOneColumn).sendKeys(getMatrialGroup.get(0));
		common.pause(20);
		common.findElement(materialGroupOneColumn).sendKeys(Keys.DOWN);
		common.findElement(materialGroupOneColumn).sendKeys(Keys.ENTER);
		String getValueOfMaterialGroup = common.findElement(materialGroupOneColumn).getAttribute("value");
		creationOfParentWithChild.setMaterialGroup(getValueOfMaterialGroup);
		common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());

		common.waitUntilElementToBeVisible(industrySector);
		ArrayList<String> getIndustryType = Common.getColumnDataComponentTestData("QAA-TC-540",
				"Industry Sector");
		common.findElement(industrySector).sendKeys(getIndustryType.get(0));
		common.pause(20);
		common.findElement(industrySector).sendKeys(Keys.DOWN);
		common.findElement(industrySector).sendKeys(Keys.ENTER);
		String getValueOfIndustryType = common.findElement(industrySector).getAttribute("value");
		creationOfParentWithChild.setIndustrySector(getValueOfIndustryType);
		common.log("Value under Industry Sector is " + creationOfParentWithChild.getIndustrySector());

		common.waitUntilElementToBeVisible(automationNumber);
		common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
		String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
		creationOfParentWithChild.setAutomationNumber(getValueOfAutomationNumber);
		common.log("Value under Automation Number: " + getValueOfAutomationNumber);

		common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
		ArrayList<String> getUnitOfWeightFieldInputField = Common.getColumnDataComponentTestData("QAA-TC-540", "Unit of weight");
		common.findElement(unitOfWeightFieldInputField).sendKeys(getUnitOfWeightFieldInputField.get(0));
		common.pause(20);
		common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.DOWN);
		common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.ENTER);
		String getValueOfUnitWeight = common.findElement(unitOfWeightFieldInputField).getAttribute("value");
		creationOfParentWithChild.setUnitOfWeight(getValueOfUnitWeight);
		common.log("Value under Unit of Weight is " + creationOfParentWithChild.getUnitOfWeight());

		common.waitUntilElementToBeVisible(volumeUnitField);
		ArrayList<String> getVolumeUnitField = Common.getColumnDataComponentTestData("QAA-TC-540", "Volume Unit");
		common.findElement(volumeUnitField).sendKeys(getVolumeUnitField.get(0));
		common.pause(8);
		common.waitUntilElementToBeVisible(dropValue1);
		common.findElement(volumeUnitField).sendKeys(Keys.DOWN);
		common.findElement(volumeUnitField).sendKeys(Keys.ENTER);
		String getValueOfVolumUnit = common.findElement(volumeUnitField).getAttribute("value");
		creationOfParentWithChild.setVolumeUnit(getValueOfVolumUnit);
		common.log("Value under volume Unit Field is " + creationOfParentWithChild.getVolumeUnit());

		//		common.waitUntilElementToBeVisible(inputManufacturerPartNumFilter);
		//		ArrayList<String> getManufacturePartNumber = Common.getColumnDataComponentTestData("QAA-TC-540", "Volume Unit");
		//		common.findElement(inputManufacturerPartNumFilter).sendKeys(getManufacturePartNumber.get(0));
		//		String getValueOfManufacturePartNumber = common.findElement(inputManufacturerPartNumFilter).getAttribute("value");
		//		creationOfParentWithChild.setManufacturePartNumber(getValueOfManufacturePartNumber);
		//		common.log("Value under Manufacture Part Number: " + creationOfParentWithChild.getManufacturePartNumber());

		common.pause(15);

		common.log("Click on Submit Button");
		common.jsClick(submitButton);
		common.waitUntilElementToBeVisible(closeIconforError);

		common.log("Validate Error message for Basic Unit OF measure value");
		common.findElementBy(basicUnitErrorMessage, "Error Message: Base unit of measure value should be EA");	
		common.log("Validate Error message for Division field");
		common.findElementBy(divisonFieldErrorMessage, "Error Message: Division field can not be blank");
		common.log("Validate Error message for MRP Type");
		common.findElementBy(mrpTypeErrorMessage, "Error Message: MRP type can not be blank");

		common.log("Click on Close error Button");
		common.jsClick(closeIconforError);

		common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
		ArrayList<String> getBasicUnitOfMeasureField = Common.getColumnDataComponentTestData("QAA-TC-540", "Base unit of measure");
		common.findElement(basicUnitOfMeasureInputField).sendKeys(getBasicUnitOfMeasureField.get(0));
		common.pause(8);
		common.waitUntilElementToBeVisible(dropValue1);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.DOWN);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.ENTER);
		String getValueOfBasicUnitField = common.findElement(basicUnitOfMeasureInputField).getAttribute("value");
		creationOfParentWithChild.setBasicUnitOfMeasure(getValueOfBasicUnitField);
		common.log("Value under Basic Unit of measure Field is " + creationOfParentWithChild.getBasicUnitOfMeasure());

		common.waitUntilElementToBeVisible(mrpTypeInputField);
		ArrayList<String> getMRPType = Common.getColumnDataComponentTestData("QAA-TC-540", "MRP Type");
		common.findElement(mrpTypeInputField).sendKeys(getMRPType.get(0));
		common.pause(8);
		common.waitUntilElementToBeVisible(dropValue1);
		common.findElement(mrpTypeInputField).sendKeys(Keys.DOWN);
		common.findElement(mrpTypeInputField).sendKeys(Keys.ENTER);
		String getvalueOfMrptype = common.findElement(mrpTypeInputField).getAttribute("value");
		creationOfParentWithChild.setMrpType(getvalueOfMrptype);
		common.log("Value under MRP Type Field is " + creationOfParentWithChild.getMrpType());

		common.pause(15);

		common.log("Click on Submit Button");
		common.jsClick(submitButton);
		common.waitUntilElementToBeVisible(closeIconforError);

		common.log("Validate Error message for Basic Unit OF measure value");
		common.findElementBy(basicUnitErrorMessage, "Error Message: Base unit of measure value should be EA");	
		common.log("Validate Error message for Division field");
		common.findElementBy(divisonFieldErrorMessage, "Error Message: Division field can not be blank");

		common.log("Click on Close error Button");
		common.jsClick(closeIconforError);

		common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
		common.log("Click on cross icon to clear existing value of basic unit");
		common.jsClick(clearBasicUnitOfMeasureInputField);
		common.pause(15);
		ArrayList<String> getUpdatedBasicUnitOfMeasureField = Common.getColumnDataComponentTestData("QAA-TC-540", "Base unit of measure");
		common.findElement(basicUnitOfMeasureInputField).sendKeys(getUpdatedBasicUnitOfMeasureField.get(1));
		common.pause(5);
		common.waitUntilElementToBeVisible(dropValue1);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.DOWN);
		common.pause(5);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.ENTER);
		String getUpdatedValueofBasicUnitOfMeasureField = common.findElement(basicUnitOfMeasureInputField).getAttribute("value");
		creationOfParentWithChild.setBasicUnitOfMeasure(getUpdatedValueofBasicUnitOfMeasureField);
		common.log("Value under Basic Unit of measure Field is " + creationOfParentWithChild.getBasicUnitOfMeasure());

		common.waitUntilElementToBeVisible(divisionField);
		ArrayList<String> getDivisonField = Common.getColumnDataComponentTestData("QAA-TC-540", "Division");
		common.findElement(divisionField).sendKeys(getDivisonField.get(0));
		common.pause(10);
		common.waitUntilElementToBeVisible(dropValue1);
		common.findElement(divisionField).sendKeys(Keys.DOWN);
		common.findElement(divisionField).sendKeys(Keys.ENTER);
		String getValueOfDivisionType = common.findElement(divisionField).getAttribute("value");
		creationOfParentWithChild.setDivisonValue(getValueOfDivisionType);
		common.log("Value under Division Field is " + creationOfParentWithChild.getDivisionValue());

		common.log("Click on Submit Button");
		common.jsClick(submitButton);
		common.pause(40);
		common.waitUntilElementToBeVisible(dataTab);
		common.waitUntilElementToBeClickable(dataTab);
		common.pause(10);

	}

	/**
	 * Verify view_ProcessLog_for_that_record
	 */
	public void view_ProcessLog_for_that_record(SoftAssert softAssert) throws Exception {
		goToFunctionLocationSection();

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Enter value of Automation Number in search bar");
		common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);

		String getUserRecord = getRecordNumber.getText();
		creationOfParentWithChild.setGetRecordNumber(getUserRecord);
		common.log("User record id is: " + getUserRecord);

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.log("Select view process log option");
		common.jsClick(viewPLog);
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitle).click();

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(completedViewProcessLogViewChanges);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			common.pause(25);
			common.waitUntilElementToBeVisible(basicUnitOfMeasureBefore);

			common.log("Verifying Basic unit of measure value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(basicUnitOfMeasureBefore).getText(),"",
					"Before Basic unit of measure value  in form " + common.findElement(basicUnitOfMeasureBefore).getText());

			common.log("Verifying Basic unit of measure value shown correct in forms After");
			softAssert.assertEquals(common.findElement(basicUnitOfMeasureAfter).getText(),creationOfParentWithChild.getBasicUnitOfMeasure().split("--")[0].trim(),
					"After Basic unit of measure value in form " + common.findElement(basicUnitOfMeasureAfter).getText());

			common.log("Verifying Division value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(divisionBefore).getText(),"",
					"Before Division value  in form " + common.findElement(divisionBefore).getText());

			common.log("Verifying Division value shown correct in forms After");
			softAssert.assertEquals(common.findElement(divisionAfter).getText(),creationOfParentWithChild.getDivisionValue().split("--")[0].trim(),
					"After Division value in form " + common.findElement(divisionAfter).getText());

			common.log("Verifying Industry Sector value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(industrySectorBefore).getText(),"",
					"Before Industry Sector value  in form " + common.findElement(industrySectorBefore).getText());

			common.log("Verifying Industry Sector value shown correct in forms After");
			softAssert.assertEquals(common.findElement(industrySectorAfter).getText(),creationOfParentWithChild.getIndustrySector().split("--")[0].trim(),
					"After Industry Sector value in form " + common.findElement(industrySectorAfter).getText());

			common.log("Verifying Material Group value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(materialGroupBefore).getText(),"",
					"Before Material Group value  in form " + common.findElement(materialGroupBefore).getText());

			common.log("Verifying Material Group value shown correct in forms After");
			softAssert.assertEquals(common.findElement(materialGroupAfter).getText(),creationOfParentWithChild.getMaterialGroup().split("--")[0].trim(),
					"After Material Group value in form " + common.findElement(materialGroupAfter).getText());

			common.log("Verifying Material Type value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(materialTypeBefore).getText(),"",
					"Before Material Type value  in form " + common.findElement(materialTypeBefore).getText());

			common.log("Verifying Material Type value shown correct in forms After");
			softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
					"After Material Type value in form " + common.findElement(materialTypeAfter).getText());

			common.log("Verifying Unit of Weight value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(UnitOfWeightBefore).getText(),"",
					"Before Unit of Weight value  in form " + common.findElement(UnitOfWeightBefore).getText());

			common.log("Verifying Unit of Weight value shown correct in forms After");
			softAssert.assertEquals(common.findElement(UnitOfWeightAfter).getText(),creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
					"After Unit of Weight value in form " + common.findElement(UnitOfWeightAfter).getText());

			common.log("Verifying Volume unit value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(volumeUnitBefore).getText(),"",
					"Before Volume unit value  in form " + common.findElement(volumeUnitBefore).getText());

			common.log("Verifying Volume unit value shown correct in forms After");
			softAssert.assertEquals(common.findElement(volumeUnitAfter).getText(),creationOfParentWithChild.getVolumeUnit().split("--")[0].trim(),
					"After Volume unit value in form " + common.findElement(volumeUnitAfter).getText());

			common.pause(15);
			common.log("Click to Expand Header Data");
			common.jsClick(expandHeaderData);

			common.pause(15);
			common.log("Click to Expand Plant Data");
			common.jsClick(expandPlantData);

			common.log("Click on plant 0001 to see changes");
			common.jsClick(plant0001OptionViewChanges);
			common.pause(15);

			common.waitUntilElementToBeVisible(mrpTypeBefore);

			common.log("Verifying MRP type value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(mrpTypeBefore).getText(),"",
					"Before MRP type  value  in form " + common.findElement(mrpTypeBefore).getText());

			common.log("Verifying MRP type  value shown correct in forms After");
			softAssert.assertEquals(common.findElement(mrpTypeAfter).getText(),creationOfParentWithChild.getMrpType().split("--")[0].trim(),
					"After MRP type  value in form " + common.findElement(mrpTypeAfter).getText());


			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			 common.pause(10);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.log("Value is: " + e.getText());
//				// common.log(e.getText());
//			}
//			// common.pause(5);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
	}

	public void goToFunctionLocationSection() throws Exception {
		common.pause(25);
		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.log("Click on Data tab");
		common.pause(10);
		common.waitUntilElementToBeVisible(viewDropDownIcon);
		if (!common.isElementDisplayed(defaultView)) {
			common.waitUntilElementToBeVisible(viewDropDownIcon);
			common.jsClick(viewDropDownIcon);
			common.log("Click on view drop down Icon");

			common.pause(20);
			common.waitUntilElementToBeVisible(defaultViewOption);
			common.jsClick(defaultViewOption);
			common.log("Click on Default view option");
		}
	}

	public void validate_Errors_For_Daxe_In_Reviewer(SoftAssert softAssert) throws IOException, InterruptedException {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();

		common.waitUntilElementToBeVisible(inboxMenu);
		common.log("Click on Inbox menu");
		common.findElement(inboxMenu).click();
		common.jsClick(inboxMenu);

		common.waitUntilElementToBeVisible(searchByRecordNumber);
		common.jsClick(searchByRecordNumber);
		common.log("Enter value of Record Number in search bar: "+creationOfParentWithChild.getGetRecordNumber());
		common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
		
		common.pause(25);
		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.log("Click on approve");
		common.pause(10);
		common.jsClick(approveBtn);
		common.pause(30);

		common.waitUntilElementToBeVisible(clearUnitOfWeightField);
		common.log("Clear the value of unit of weight Field");
		common.jsClick(clearUnitOfWeightField);
		common.pause(5);

		common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
		ArrayList<String> getUnitOfWeightFieldInputField = Common.getColumnDataComponentTestData("QAA-TC-540", "Unit of weight");
		common.findElement(unitOfWeightFieldInputField).sendKeys(getUnitOfWeightFieldInputField.get(1));
		common.pause(15);
		common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.DOWN);
		common.findElement(unitOfWeightFieldInputField).sendKeys(Keys.ENTER);
		String getValueOfUnitWeight = common.findElement(unitOfWeightFieldInputField).getAttribute("value");
		creationOfParentWithChild.setNewUnitOfWeight(getValueOfUnitWeight);
		common.log("Value under Unit of Weight is " + creationOfParentWithChild.getNewUnitOfWeight());
		common.pause(15); 
		common.waitUntilElementToBeVisible(clearDivisionField);
		common.log("Remove  the value of Division Field");
		common.jsClick(clearDivisionField);

		common.scrollToElement(clearMrpTypeField);
		common.waitUntilElementToBeVisible(clearMrpTypeField);
		common.log("Remove the value of MRP Type Field");
		common.jsClick(clearMrpTypeField);
		common.pause(10);

		common.waitUntilElementToBeVisible(addBasicDataGridButton);
		common.log("Click on Plus icon for Basic Data Grid");
		common.jsClick(addBasicDataGridButton);

		common.waitUntilElementToBeVisible(languageInput);
		ArrayList<String> getLanguageValue = Common.getColumnDataComponentTestData("QAA-TC-540", "Language");
		common.findElement(languageInput).sendKeys(getLanguageValue.get(0));
		common.pause(8);
		common.findElement(languageInput).sendKeys(Keys.DOWN);
		common.findElement(languageInput).sendKeys(Keys.ENTER);
		String getValueOfLanguage = common.findElement(languageInput).getAttribute("value");
		creationOfParentWithChild.setLanguageValue(getValueOfLanguage);
		common.log("Value under Language is " + creationOfParentWithChild.getLanguageValue());

		common.log("Click on Save Button");
		common.jsClick(saveButton);

		common.pause(10);
		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(20);
		common.waitForElementToBeClickable(driver, closeIconforError, 240);
		common.log("Validate Error message for Description field value");
		common.findElementBy(descriptionErrorMessage, "Error Message: Description field in Basic Data Text can not be blank");

		common.pause(20);
		common.log("Click on Close error Button");
		common.jsClick(closeIconforError);
		common.pause(20);

		common.waitUntilElementToBeVisible(ecllipsIconToEdit);
		common.scrollToElement(ecllipsIconToEdit);
		common.log("Click on ellipsis Icon to edit Basic Data Grid");
		common.jsClick(ecllipsIconToEdit);
		common.pause(20);

		common.log("Click on edit option");
		common.jsClick(editOption);
		common.pause(10);

		common.waitUntilElementToBeVisible(descriptionInput1);
		ArrayList<String> getDescriptionValue = Common.getColumnDataComponentTestData("QAA-TC-540", "Description");
		common.findElement(descriptionInput1).sendKeys(getDescriptionValue.get(0));
		String getDescriptionvalues = common.findElement(descriptionInput1).getAttribute("value");
		creationOfParentWithChild.setDescription(getDescriptionvalues);
		common.log("Value under Description: " + creationOfParentWithChild.getDescription());
		common.pause(8);

		common.waitUntilElementToBeVisible(additionalInput);
		ArrayList<String> getAdditionalvalue = Common.getColumnDataComponentTestData("QAA-TC-540", "Additional");
		common.findElement(additionalInput).sendKeys(getAdditionalvalue.get(0));
		String getValueOfOfAdditional = common.findElement(additionalInput).getAttribute("value");
		creationOfParentWithChild.setAdditionalValue(getValueOfOfAdditional);
		common.log("Value under Additional field: " + creationOfParentWithChild.getAdditionalValue());
		common.pause(8);
		common.log("Click on Save Button");
		common.jsClick(saveButton);

		common.pause(10);

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(50);
		common.waitUntilElementToBeVisible(homeTab);
		homeTab.click();

	}

	public void viewMaterialMasterProcessLogInReviewer(SoftAssert softAssert) throws Exception {

		common.refreshPage();
		common.pause(10);
		common.log("Click on InProgress tab");
		common.waitUntilElementToBeVisible(inProgressMenu);
		common.jsClick(inProgressMenu);
		common.jsClick(inProgressMenu);

		if(!inprogressHeadingWorkflow.isDisplayed()) {
			common.findElementBy(inProgressMenu, "Click on in-progress tab again").click();
		}

		common.log("Enter the value in search bar");
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
		common.pause(8);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);
		common.log("Click on first value action icon");
		common.jsClick(firstActionIconForInbox);

		common.waitUntilElementToBeVisible(viewPLog);
		common.log("Select view process log option");
		common.jsClick(viewPLog); 
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			if (!common.isElementDisplayed(statusReady)) {
				common.findElement(processLogTitle).click();
			}

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(viewChangesReviewer);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			common.pause(25);
			common.waitUntilElementToBeVisible(divisionBefore);

			common.log("Verifying Division value shown Correct in forms Before");
			softAssert.assertEquals(common.findElement(divisionBefore).getText(),creationOfParentWithChild.getDivisionValue().split("--")[0].trim(),
					"Before Division value  in form " + common.findElement(divisionBefore).getText());

			common.log("Verifying Division value shown Empty in forms After");
			softAssert.assertEquals(common.findElement(divisionAfter).getText(),"",
					"After Division value in form " + common.findElement(divisionAfter).getText());


			common.log("Verifying Unit of Weight value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(UnitOfWeightBefore).getText(),creationOfParentWithChild.getUnitOfWeight().split("--")[0].trim(),
					"Before Unit of Weight value  in form " + common.findElement(UnitOfWeightBefore).getText());

			common.log("Verifying Unit of Weight value shown correct in forms After");
			softAssert.assertEquals(common.findElement(UnitOfWeightAfter).getText(),creationOfParentWithChild.getNewUnitOfWeight().split("--")[0].trim(),
					"After Unit of Weight value in form " + common.findElement(UnitOfWeightAfter).getText());

			common.pause(15);
			common.log("Click to Expand Header Data");
			common.jsClick(expandHeaderData);

			common.pause(15);
			common.log("Click to Expand Plant Data");
			common.jsClick(expandPlantData);

			common.log("Click on plant 0001 to see changes");
			common.jsClick(plant0001OptionViewChanges);
			common.pause(10);
			common.log("Verifying MRP type value shown Correct in forms Before");
			softAssert.assertEquals(common.findElement(mrpTypeBefore).getText(),creationOfParentWithChild.getMrpType().split("--")[0].trim(),
					"Before MRP type  value  in form " + common.findElement(mrpTypeBefore).getText());

			common.log("Verifying MRP type  value shown Empty in forms After");
			softAssert.assertEquals(common.findElement(mrpTypeAfter).getText(),"",
					"After MRP type  value in form " + common.findElement(mrpTypeAfter).getText());

			common.pause(15);
			common.log("Click on Basic data text Header");
			common.jsClick(basicDataTextHeader);
			common.pause(10);

			common.waitUntilElementToBeVisible(extractSalesTaxGridHeaderButton);
			common.log("Click to Extract Basic data text details");
			common.moveToElementAndClick(extractSalesTaxGridHeaderButton);
			common.pause(20);

			if (!common.isElementDisplayed(languageBefore))
			{
				common.log("Click to Extract Basic data text details");
				common.jsClick(extractSalesTaxGridHeaderButton);
			}
			if (!common.isElementDisplayed(languageBefore))
			{
				common.log("Click to Extract Basic data text details");
				extractSalesTaxGridHeaderButton.click();
			}

			common.waitUntilElementToBeVisible(languageBefore);

			common.log("Verifying Language value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(languageBefore).getText(),"",
					"Before Language value  in form " + common.findElement(languageBefore).getText());

			common.log("Verifying Language value shown correct in forms After");
			softAssert.assertEquals(common.findElement(languageAfter).getText(),creationOfParentWithChild.getLanguageValue().split("--")[0].trim(),
					"After Language value in form " + common.findElement(languageAfter).getText());

			common.log("Verifying Additional value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(additionalBefore).getText(),"",
					"Before Additional value  in form " + common.findElement(additionalBefore).getText());

			common.log("Verifying Additional value shown correct in forms After");
			softAssert.assertEquals(common.findElement(additionalAfter).getText(),creationOfParentWithChild.getAdditionalValue(),
					"After Additional value in form " + common.findElement(additionalAfter).getText());

			common.log("Verifying Description value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(descriptionBefore).getText(),"",
					"Before Description value  in form (Reviewer) " + common.findElement(descriptionBefore).getText());

			common.log("Verifying Description value shown correct in forms After");
			softAssert.assertEquals(common.findElement(descriptionAfter).getText(),creationOfParentWithChild.getDescription().toUpperCase(),
					"After Description value in form (Reviewer)" + common.findElement(descriptionAfter).getText());

			common.pause(10);
			common.log("Close View details page ");
			common.jsClick(crossIconViewEmailLogs);
			common.pause(15);

			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			 common.pause(15);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//56
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.log("Value is: " + e.getText());
//				// common.log(e.getText());
//			}
//			// common.pause(5);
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
		}
	}

	public void verify_Error_Message_In_Approver(SoftAssert softAssert) throws IOException {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();

		common.pause(10);
		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
		common.log("Enter value of Record Number in search bar");
		common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
		common.pause(25);
		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.log("Click on approve");
		common.pause(10);
		common.jsClick(approveBtn);
		common.pause(30);

		common.waitUntilElementToBeVisible(materialGroup);
		common.waitUntilElementToBeVisible(approveButton);
		common.log("Click on Approve Button");
		common.jsClick(approveButton);
		common.pause(30);
		common.log("Validate Error message for MRP type can not be blank");
		common.waitUntilElementToBeVisible(mrpTypeErrorMessage);
		common.findElementBy(mrpTypeErrorMessage, "Error Message: MRP type can not be blank");	
		common.pause(10);
		common.log("Validate Error message for Division field");
		common.findElementBy(divisonFieldErrorMessage, "Error Message: Division field can not be blank");

		common.log("Click on Close error Button");
		common.jsClick(closeIconforError);

		common.waitUntilElementToBeVisible(divisionField);
		ArrayList<String> getDivisonField = Common.getColumnDataComponentTestData("QAA-TC-540", "Division");
		common.findElement(divisionField).sendKeys(getDivisonField.get(0));
		common.pause(15);
		common.findElement(divisionField).sendKeys(Keys.DOWN);
		common.findElement(divisionField).sendKeys(Keys.ENTER);
		String getValueOfDivisionType = common.findElement(divisionField).getAttribute("value");
		creationOfParentWithChild.setDivisonValue(getValueOfDivisionType);
		common.log("Value under Division Field is " + creationOfParentWithChild.getDivisionValue());

		common.waitUntilElementToBeVisible(mrpTypeInputField);
		ArrayList<String> getMRPType = Common.getColumnDataComponentTestData("QAA-TC-540", "MRP Type");
		common.findElement(mrpTypeInputField).sendKeys(getMRPType.get(0));
		common.pause(15);
		common.findElement(mrpTypeInputField).sendKeys(Keys.DOWN);
		common.findElement(mrpTypeInputField).sendKeys(Keys.ENTER);
		String getvalueOfMrptype = common.findElement(mrpTypeInputField).getAttribute("value");
		creationOfParentWithChild.setMrpType(getvalueOfMrptype);
		common.log("Value under MRP Type Field is " + creationOfParentWithChild.getMrpType());

		common.pause(8);
		common.waitUntilElementToBeVisible(approveButton);
		common.log("Click on Approve Button");
		common.jsClick(approveButton);
		common.pause(40);

		common.waitUntilElementToBeVisible(inboxMenu);
		common.waitUntilElementToBeClickable(homeTab);
		common.pause(10);
	}

	public void viewMaterialMasterProcessLogInApprover(SoftAssert softAssert) throws Exception {

		common.refreshPage();
		common.pause(50);
		common.log("Click on Completed tab");
		common.waitUntilElementToBeVisible(completedMenu);
		common.jsClick(completedMenu);
		common.log("Enter the value in search bar");
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
		common.pause(8);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);
		common.log("Click on first value action icon");
		common.jsClick(firstActionIconForInbox);

		common.waitUntilElementToBeVisible(viewPLog);
		common.log("Select view process log option");
		common.jsClick(viewPLog); 
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			if (!common.isElementDisplayed(statusCompleted)) {
				common.findElement(processLogTitle).click();
			}

			common.pause(5);
			String status = common.findElement(statusCompleted).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "COMPLETED");

			common.log("Click on view change");
			common.jsClick(completedViewProcessLog);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			common.pause(25);
			common.waitUntilElementToBeVisible(divisionBefore);

			common.log("Verifying Division value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(divisionBefore).getText(),"",
					"Before Division value  in form " + common.findElement(divisionBefore).getText());

			common.log("Verifying Division value shown correct in forms After");
			softAssert.assertEquals(common.findElement(divisionAfter).getText(),creationOfParentWithChild.getDivisionValue().split("--")[0].trim(),
					"After Division value in form " + common.findElement(divisionAfter).getText());

			common.pause(15);
			common.log("Click to Expand Header Data");
			common.jsClick(expandHeaderData);

			common.pause(15);
			common.log("Click to Expand Plant Data");
			common.jsClick(expandPlantData);

			common.log("Click on plant 0001 to see changes");
			common.jsClick(plant0001OptionViewChanges);
			common.pause(10);
			common.log("Verifying MRP type value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(mrpTypeBefore).getText(),"",
					"Before MRP type  value  in form " + common.findElement(mrpTypeBefore).getText());

			common.log("Verifying MRP type  value shown correct in forms After");
			softAssert.assertEquals(common.findElement(mrpTypeAfter).getText(),creationOfParentWithChild.getMrpType().split("--")[0].trim(),
					"After MRP type  value in form " + common.findElement(mrpTypeAfter).getText());

			common.pause(15);

			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			 common.pause(10);

//			common.log("Click on view email logs");
//
//			common.findElement(viewEmailLogs).click();
//			common.waitUntilElementToBeVisible(viewDetailsHeader);
//
//			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
//			common.log("Columns in email logs page : >>");
//			for (WebElement e : eleColumns) {
//				common.log("Value is: " + e.getText());
//				// common.log(e.getText());
//			}
//			// common.pause(5);
//			common.log("Close View email logs page ");
//			common.jsClick(crossIconViewEmailLogs);

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
	}

	public void verify_Summary_at_Initiator_after_approval(SoftAssert softAssert) throws Exception {
		common.pause(10);

		common.log("Click on Data Tab");
		common.waitUntilElementToBeVisible(dataTab);
		common.waitUntilElementToBeClickable(dataTab);
		common.jsClick(dataTab);

		if (!common.isElementDisplayed(formsAndRules)) {
			common.findElementBy(dataTab, "Click on the data tab again").click();
		}

		common.log("Click on Material Master from left side menus");
		common.waitUntilElementToBeVisible(search);
		common.endTime("Data tab");
		common.type(search, "Material Master");
		search.sendKeys(Keys.BACK_SPACE);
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

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Enter Record number in search Box: "+creationOfParentWithChild.getAutomationNumber());
		common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		common.pause(20);
		if (common.isElementDisplayed(automationNumberPill))
		{
			common.jsClick(automationNumberPill);
			common.pause(5);
		}
		common.waitUntilElementToBeVisible(applyButton);
		common.log("Click on apply");
		common.jsClick(applyButton);
		common.pause(20);

		common.waitUntilElementToBeVisible(statusOfRecord);
		String strStatus = common.findElement(statusOfRecord).getText();
		common.log("Status of record is: "+strStatus);
		//		if (strStatus.equals("Error"))
		//		{
		//			common.findElementBy(clearSearchField, "Clear search field").click();
		//			common.pause(10);
		//			common.findElement(statusFilter).sendKeys("System");
		//			common.pause(5);
		//			common.waitUntilElementToBeVisible(actionIconForFirstValue);
		//		}

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(summaryButton);
		common.jsClick(summaryButton);
		common.log("Click on summary Icon");

		common.log("Click on Daxe validation Flow Option");
		common.waitUntilElementToBeVisible(daxeValidationFlow);
		common.jsClick(daxeValidationFlow);

		common.waitUntilElementToBeVisible(headerData);
		common.pause(40);

		common.log("Verifying Material Type Value shown correct in Summary form");
		softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType(),
				"Assertion Failed for Material Type value is Not matched in summary");

		common.log("Verifying Material Group Value shown correct in Summary form");
		softAssert.assertEquals(materialGroup.getAttribute("value"),creationOfParentWithChild.getMaterialGroup()
				,"Assertion failed for  Material Group value is Not matched in Summary");

		common.log("Verifying Division Value shown correct in Summary form");
		softAssert.assertEquals(divisionField.getAttribute("value"), creationOfParentWithChild.getDivisionValue(),
				"Assertion Failed for Division due default value is Not matched in Summary");

		common.log("Verifying Basic Unit of measure correct in Summary form" );
		softAssert.assertEquals(basicUnitOfMeasureInputField.getAttribute("value"), creationOfParentWithChild.getBasicUnitOfMeasure(),
				"Assertion Failed for Basic Unit of measure due to value is Not matched in summary");

//		common.log("Verifying Unit of Weight shown correct in Summary form" );
//		softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getNewUnitOfWeight(),
//				"Assertion Failed for Unit of Weight  due default value is Not matched in summary");

		common.log("Verifying Volume Unit shown correct in Summary form" );
		softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit(),
				"Assertion Failed for Volume Unit due default value is Not matched in summary");

		common.log("Verifying Language shown correct in Summary form" );
		softAssert.assertEquals(LanguageInputSummary.getAttribute("value"), creationOfParentWithChild.getLanguageValue(),
				"Assertion Failed for Language due default value is Not matched in summary");

		common.log("Verifying additional field shown correct in Summary form" );
		softAssert.assertEquals(additionalInputSummary.getAttribute("value"), creationOfParentWithChild.getAdditionalValue(),
				"Assertion Failed for additional field due default value is Not matched in summary");

		common.log("Verifying description shown correct in Summary form" );
		softAssert.assertEquals(descriptionInput.getAttribute("value"), creationOfParentWithChild.getDescription().toUpperCase(),
				"Assertion Failed for description due default value is Not matched in summary");

//		common.log("Verifying Mrp Type shown correct in Summary form" );
//		softAssert.assertEquals(mrpTypeInputField.getAttribute("value"), creationOfParentWithChild.getMrpType(),
//				"Assertion Failed for MrpType due default value is Not matched in summary");

		common.waitUntilElementToBeVisible(summaryCloseButton);
		common.findElementBy(summaryCloseButton, "Click on Close Button").click();
	}

	public void edit_Data_And_Validate_error_Message_in_Initiator(SoftAssert softAssert) throws Exception {

		common.pause(30);
		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(edit);
		common.jsClick(edit);
		common.log("Click on Edit Button");

		common.log("Click on Daxe validation Flow Option");
		common.waitUntilElementToBeVisible(daxeValidationFlow);
		common.jsClick(daxeValidationFlow);

		common.waitUntilElementToBeVisible(headerData);
		common.pause(40);

		common.waitUntilElementToBeVisible(clearBasicUnitOfMeasureField);
		common.log("Remove the value of Basic unit of measure field");
		common.jsClick(clearBasicUnitOfMeasureField);

		common.waitUntilElementToBeVisible(clearDivisionField);
		common.log("Remove  the value of Division Field");
		common.jsClick(clearDivisionField);

		common.scrollToElement(purchasingOrgInputField);
		common.waitUntilElementToBeVisible(clearMrpTypeField);
		common.log("Remove the value of MRP Type Field");
		common.jsClick(clearMrpTypeField);

		common.scrollToElement(descriptionInput);
		common.pause(10);
		common.jsClick(descriptionInput);
		common.fieldClear(descriptionInput, "Remove the Value from the description field");

		common.waitUntilElementToBeVisible(uSaveBtn);
		common.jsClick(uSaveBtn);
		common.log("Click on Save Button");
		common.pause(40);

		common.waitUntilElementToBeVisible(closeIconforError);

		common.log("Validate Error message for Basic Unit OF measure value after edit");
		common.findElementBy(basicUnitErrorMessage, "Error Message: Base unit of measure value should be EA");	
		common.log("Validate Error message for Division field after edit");
		common.findElementBy(divisonFieldErrorMessage, "Error Message: Division field can not be blank");
		common.log("Validate Error message for MRP Type after edit");
		common.findElementBy(mrpTypeErrorMessage, "Error Message: MRP type can not be blank");

		common.log("Click on Close error Button");
		common.jsClick(closeIconforError);

		common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
		ArrayList<String> getBasicUnitOfMeasureField = Common.getColumnDataComponentTestData("QAA-TC-540", "Base unit of measure");
		common.findElement(basicUnitOfMeasureInputField).sendKeys(getBasicUnitOfMeasureField.get(1));
		common.pause(8);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.DOWN);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.ENTER);
		String getValueOfBasicUnitField = common.findElement(basicUnitOfMeasureInputField).getAttribute("value");
		creationOfParentWithChild.setBasicUnitOfMeasure(getValueOfBasicUnitField);
		common.log("Value under Basic Unit of measure Field is " + creationOfParentWithChild.getBasicUnitOfMeasure());
		
		common.waitUntilElementToBeVisible(divisionField);
		ArrayList<String> getDivisonField = Common.getColumnDataComponentTestData("QAA-TC-540", "Division");
		common.findElement(divisionField).sendKeys(getDivisonField.get(1));
		common.pause(8);
		common.findElement(divisionField).sendKeys(Keys.DOWN);
		common.findElement(divisionField).sendKeys(Keys.ENTER);
		String getValueOfDivisionType = common.findElement(divisionField).getAttribute("value");
		creationOfParentWithChild.setNewDivisonValue(getValueOfDivisionType);
		common.log("Value under Division Field is " + creationOfParentWithChild.getNewDivisionValue());

		common.waitUntilElementToBeVisible(mrpTypeInputField);
		ArrayList<String> getMRPType = Common.getColumnDataComponentTestData("QAA-TC-540", "MRP Type");
		common.findElement(mrpTypeInputField).sendKeys(getMRPType.get(1));
		common.pause(8);
		common.findElement(mrpTypeInputField).sendKeys(Keys.DOWN);
		common.findElement(mrpTypeInputField).sendKeys(Keys.ENTER);
		String getvalueOfMrptype = common.findElement(mrpTypeInputField).getAttribute("value");
		creationOfParentWithChild.setNewMrpType(getvalueOfMrptype);
		common.log("Value under MRP Type Field is " + creationOfParentWithChild.getNewMrpType());
		
		common.jsClick(uSaveBtn);
		common.log("Click on Save Button");
		common.pause(50);
		
//		common.waitUntilElementToBeVisible(successMessageToast);
//		String successStr = common.findElement(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

	}
	
	public void view_ProcessLog_for_that_record_after_Edit(SoftAssert softAssert) throws Exception {
		//goToFunctionLocationSection();
		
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
		common.waitUntilElementToBeVisible(viewDropDownIcon);
		if (!common.isElementDisplayed(defaultView)) {
			common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
			common.pause(10);
			common.waitUntilElementToBeVisible(defaultViewOption);
			common.findElementBy(defaultViewOption, "Click on Default view option").click();
			common.pause(15);
		}
		
		common.pause(25);
		common.waitForElementToBeClickable(driver, searchButton, 250);
		common.type(searchButton, creationOfParentWithChild.getGetRecordNumber());

		common.pause(25);
		common.waitUntilElementToBeVisible(apply);
		common.jsClick(apply);


		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);
		if (common.isElementDisplayed(processLogTitleNew)) {
			common.waitUntilElementToBeVisible(processLogTitleNew);
			String pLog = common.findElement(processLogTitleNew).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitleNew).click();

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(completedViewProcessLogViewChanges);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			common.pause(25);
			common.waitUntilElementToBeVisible(divisionBefore);
	
			common.log("Verifying Division value shown Correct in forms Before");
			softAssert.assertEquals(common.findElement(divisionBefore).getText(),creationOfParentWithChild.getDivisionValue().split("--")[0].trim(),
					"Before Division value  in form " + common.findElement(divisionBefore).getText());

			common.log("Verifying Division value shown correct in forms After");
			softAssert.assertEquals(common.findElement(divisionAfter).getText(),creationOfParentWithChild.getNewDivisionValue().split("--")[0].trim(),
					"After Division value in form " + common.findElement(divisionAfter).getText());

			common.pause(15);
			common.log("Click to Expand Header Data");
			common.jsClick(expandHeaderData);

			common.pause(15);
			common.log("Click to Expand Plant Data");
			common.jsClick(expandPlantData);

			common.log("Click on plant 0001 to see changes");
			common.jsClick(plant0001OptionViewChanges);
			common.pause(15);

			common.waitUntilElementToBeVisible(mrpTypeBefore);

			common.log("Verifying MRP type value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(mrpTypeBefore).getText(),creationOfParentWithChild.getMrpType().split("--")[0].trim(),
					"Before MRP type  value  in form " + common.findElement(mrpTypeBefore).getText());

			common.log("Verifying MRP type  value shown correct in forms After");
			softAssert.assertEquals(common.findElement(mrpTypeAfter).getText(),creationOfParentWithChild.getNewMrpType().split("--")[0].trim(),
					"After MRP type  value in form " + common.findElement(mrpTypeAfter).getText());

			common.pause(15);
			common.log("Click on Basic data text Header");
			common.jsClick(basicDataTextHeader);

			common.waitUntilElementToBeVisible(extractSalesTaxGridHeaderButton);
			common.log("Click to Extract Basic data text details");
			common.jsClick(extractSalesTaxGridHeaderButton);
			common.pause(15);

			common.waitUntilElementToBeVisible(descriptionBefore);

			common.log("Verifying Description value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(descriptionBefore).getText(),creationOfParentWithChild.getDescription().toUpperCase(),
					"Before Description value  in form after change " + common.findElement(descriptionBefore).getText());

			common.log("Verifying Description value shown correct in forms After");
			softAssert.assertEquals(common.findElement(descriptionAfter).getText(),"",
					"After Description value in form After change" + common.findElement(descriptionAfter).getText());

			common.log("Close View details page ");
			common.jsClick(crossIconViewEmailLogs);
			common.pause(5);

			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			// common.pause(5);

			common.log("Click on view email logs");

			common.findElement(viewEmailLogs).click();
			common.waitUntilElementToBeVisible(viewDetailsHeader);

			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
			common.log("Columns in email logs page : >>");
			for (WebElement e : eleColumns) {
				common.log("Value is: " + e.getText());
				// common.log(e.getText());
			}
			// common.pause(5);
			common.log("Close View email logs page ");
			common.jsClick(crossIconViewEmailLogs);

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
	}
	
	public void validate_Errors_For_Daxe_In_Reviewer_After_Edit(SoftAssert softAssert) throws IOException, InterruptedException {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();

		common.waitUntilElementToBeVisible(inboxMenu);
		common.log("Click on Inbox menu");
		common.findElement(inboxMenu).click();
		common.findElement(inboxMenu).click();

		common.waitUntilElementToBeVisible(searchByRecordNumber);
		common.log("Enter value of Record Number in search bar");
		common.type(searchByRecordNumber, creationOfParentWithChild.getGetRecordNumber());
		common.pause(25);
		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.log("Click on approve");
		common.pause(10);
		common.jsClick(approveBtn);
		common.pause(30);
		
		common.pause(8);
		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);
		common.log("Validate Error message for Description field value");
		common.findElementBy(descriptionErrorMessage, "Error Message: Description field in Basic Data Text can not be blank");

		common.log("Click on Close error Button");
		common.jsClick(closeIconforError);
		
		common.scrollToElement(ecllipsIconToEdit);
		common.log("Click on ecllips Icon to edit");
		common.jsClick(ecllipsIconToEdit);

		common.log("Click on Close error Button");
		common.jsClick(editOption);

		common.waitUntilElementToBeVisible(descriptionInput1);
		ArrayList<String> getDescriptionValue = Common.getColumnDataComponentTestData("QAA-TC-540", "Description");
		common.findElement(descriptionInput1).sendKeys(getDescriptionValue.get(1));
		String getDescriptionvalues = common.findElement(descriptionInput1).getAttribute("value");
		creationOfParentWithChild.setDescription(getDescriptionvalues);
		common.log("Value under Description: " + creationOfParentWithChild.getDescription());
		common.pause(8);
	
		common.log("Click on Save Button");
		common.jsClick(saveButton);

		common.pause(8);

		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.waitUntilElementToBeVisible(homeTab);
		common.pause(10);
	}
	
	public void viewFinalMaterialMasterProcessLogInReviewer(SoftAssert softAssert) throws Exception {

		common.refreshPage();
		common.pause(10);
		common.log("Click on InProgres tab");
		common.waitUntilElementToBeVisible(inProgressMenu);
		common.jsClick(inProgressMenu);
		common.log("Enter the value in search bar");
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.type(searchBoxInboxMenu, creationOfParentWithChild.getGetRecordNumber());
		common.pause(8);

		common.waitUntilElementToBeVisible(firstActionIconForInbox);
		common.log("Click on first value action icon");
		common.jsClick(firstActionIconForInbox);

		common.waitForElementToBeClickable(driver,viewPLog,250);
		common.log("Select view process log option");
		common.jsClick(viewPLog); 
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);
		if (common.isElementDisplayed(processLogTitleNew)) {
			common.waitUntilElementToBeVisible(processLogTitleNew);
			String pLog = common.findElement(processLogTitleNew).getText();
			common.log("Process Log Title is : " + pLog);

			if (!common.isElementDisplayed(statusReady)) {
				common.findElement(processLogTitleNew).click();
			}

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(viewChangesReviewer);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(basicDataTextHeader);
			common.log("Title is Header data :  >>" + header);

			common.waitUntilElementToBeVisible(basicDataTextHeader);
			common.pause(15);
			common.log("Click on Basic data text Header");
			common.jsClick(basicDataTextHeader);

			common.waitUntilElementToBeVisible(extractSalesTaxGridHeaderButton);
			common.log("Click to Extract Basic data text details");
			common.jsClick(extractSalesTaxGridHeaderButton);
			common.pause(15);

			common.waitUntilElementToBeVisible(descriptionBefore);

			common.log("Verifying Description value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(descriptionBefore).getText(),"",
					"Before Description value  in form after edit " + common.findElement(descriptionBefore).getText());

			common.log("Verifying Description value shown correct in forms After");
			softAssert.assertEquals(common.findElement(descriptionAfter).getText().trim(),creationOfParentWithChild.getDescription(),
					"After Description value in form after edit " + common.findElement(descriptionAfter).getText());

			common.log("Close View details page ");
			common.jsClick(crossIconViewEmailLogs);
			common.pause(5);

			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			// common.pause(5);

			common.log("Click on view email logs");

			common.findElement(viewEmailLogs).click();
			common.waitUntilElementToBeVisible(viewDetailsHeader);

			List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
			common.log("Columns in email logs page : >>");
			for (WebElement e : eleColumns) {
				common.log("Value is: " + e.getText());
				// common.log(e.getText());
			}
			// common.pause(5);
			common.log("Close View email logs page ");
			common.jsClick(crossIconViewEmailLogs);

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
	}

	
	public void approve_the_Record_From_Approver(SoftAssert softAssert) throws IOException {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();

		common.pause(10);
		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
		common.log("Enter value of Record Number in search bar");
		common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
		common.pause(25);
		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");

		common.log("Click on approve");
		common.pause(10);
		common.jsClick(approveBtn);
		common.pause(8);
		common.waitUntilElementToBeVisible(approveButton);
		common.log("Click on Approve Button");
		common.jsClick(approveButton);
		common.pause(50);
		
//		common.waitUntilElementToBeVisible(successMessageToast);
//		String successStr = common.findElement(successMessageToast).getText();
//		common.log("Message display:  " + successStr);

		common.waitUntilElementToBeVisible(inboxMenu);
		common.waitUntilElementToBeClickable(inboxMenu);
		common.pause(10);
	}
	public void verify_Final_Summary_at_Initiator_after_approval(SoftAssert softAssert) throws Exception {
		common.pause(10);

		goToFunctionLocationSection();

		common.waitUntilElementToBeVisible(searchButton);
		common.log("Enter Record number in search Box");
		common.type(searchButton, creationOfParentWithChild.getAutomationNumber());
		common.waitUntilElementToBeVisible(applyButton);
		common.jsClick(applyButton);

		String strStatus = common.findElement(statusOfRecord).getText();
		common.log("Status of record is: "+strStatus);
		//		if (strStatus.equals("Error"))
		//		{
		//			common.findElementBy(clearSearchField, "Clear search field").click();
		//			common.pause(10);
		//			common.findElement(statusFilter).sendKeys("System");
		//			common.pause(5);
		//			common.waitUntilElementToBeVisible(actionIconForFirstValue);
		//		}

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(summaryButton);
		common.jsClick(summaryButton);
		common.log("Click on summary Icon");

		common.log("Click on Daxe validation Flow Option");
		common.waitUntilElementToBeVisible(daxeValidationFlow);
		common.jsClick(daxeValidationFlow);

		common.waitUntilElementToBeVisible(headerData);
		common.pause(40);

		common.log("Verifying Material Type Value shown correct in Summary form");
		softAssert.assertEquals(materialType.getAttribute("value"), creationOfParentWithChild.getMaterialType(),
				"Assertion Failed for Material Type value is Not matched in summary");

		common.log("Verifying Material Group Value shown correct in Summary form");
		softAssert.assertEquals(materialGroup.getAttribute("value"),creationOfParentWithChild.getMaterialGroup()
				,"Assertion failed for  Material Group value is Not matched in Summary");

		common.log("Verifying Division Value shown correct in Summary form");
		softAssert.assertEquals(divisionField.getAttribute("value"), creationOfParentWithChild.getNewDivisionValue(),
				"Assertion Failed for Division due default value is Not matched in Summary");

		common.log("Verifying Basic Unit of measure correct in Summary form" );
		softAssert.assertEquals(basicUnitOfMeasureInputField.getAttribute("value"), creationOfParentWithChild.getBasicUnitOfMeasure(),
				"Assertion Failed for Basic Unit of measure due to value is Not matched in summary");

//		common.log("Verifying Unit of Weight shown correct in Summary form" );
//		softAssert.assertEquals(unitOfWeightField.getAttribute("value"), creationOfParentWithChild.getNewUnitOfWeight(),
//				"Assertion Failed for Unit of Weight  due default value is Not matched in summary");

		common.log("Verifying Volume Unit shown correct in Summary form" );
		softAssert.assertEquals(volumeUnitField.getAttribute("value"), creationOfParentWithChild.getVolumeUnit(),
				"Assertion Failed for Volume Unit due default value is Not matched in summary");

		common.log("Verifying Language shown correct in Summary form" );
		softAssert.assertEquals(LanguageInputSummary.getAttribute("value"), creationOfParentWithChild.getLanguageValue(),
				"Assertion Failed for Language due default value is Not matched in summary");

		common.log("Verifying additional field shown correct in Summary form" );
		softAssert.assertEquals(additionalInputSummary.getAttribute("value"), creationOfParentWithChild.getAdditionalValue(),
				"Assertion Failed for additional field due default value is Not matched in summary");

		common.log("Verifying description shown correct in Summary form" );
		softAssert.assertEquals(descriptionInput.getAttribute("value"), creationOfParentWithChild.getDescription().toUpperCase(),
				"Assertion Failed for description due default value is Not matched in summary");

		common.log("Verifying Mrp Type shown correct in Summary form" );
		softAssert.assertEquals(mrpTypeInputField.getAttribute("value"), creationOfParentWithChild.getNewMrpType(),
				"Assertion Failed for MrpType due default value is Not matched in summary");

		common.waitUntilElementToBeVisible(summaryCloseButton);
		common.findElementBy(summaryCloseButton, "Click on Close Button").click();
	}

}
