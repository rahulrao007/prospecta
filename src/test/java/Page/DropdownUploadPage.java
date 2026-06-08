package Page;

import java.nio.file.Path;
import java.nio.file.Paths;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class DropdownUploadPage extends Locators {
	
	 Common common;
	    IAuthenticationService authenticationService;
	    IEnvironmentService environmentService;
	    CreationOfParentWithChild creationOfParentWithChild;

	    public DropdownUploadPage(WebDriver driver) {
	        super(driver);
	        common = new Common(driver);
	        PageFactory.initElements(this.driver, this);
	        authenticationService = new AuthenticationService();
	        environmentService = new EnvironmentService();
	        creationOfParentWithChild = new CreationOfParentWithChild();
	    }

		public void goToDataTab() {
			common.waitForElementToBeClickable(dataTab, 50);
			common.findElementBy(dataTab,"Click on Data Tab").click();
			common.jsClick(dataTab);

			if(!common.isElementDisplayed(formsAndRules)) {
				common.findElementBy(dataTab, "Click on Data tab again").click();
			}
		}
		
		 public void searchDataset(String datasetName) {
//			common.refreshPage();
		    common.waitForElementToBeClickable(search, 20);
		    common.type(search, datasetName);
		    common.log("Searched for string: " + datasetName);
		    //dynamic xpath
		    String dynamicDatasetXPath = "//p[normalize-space()='"+datasetName+"']";
		    WebElement datasetNameEle = driver.findElement(By.xpath(dynamicDatasetXPath));
		    common.waitUntilElementToBeClickable(datasetNameEle);
		    common.findElementBy(datasetNameEle,"Click on the " +datasetName+" Dataset").click();
		}
		
		public void editDataset() {
			common.waitUntilElementToBeClickable(editDatasetIcon);
			common.jsClick(editDatasetIcon);
			common.log("Click on Edit dataset icon");
		}
		
		public void createField(String fieldType) throws Exception {
	        common.waitUntilElementToBeClickable(newField);
	        common.findElementBy(newField, "Click on the New field");
			common.jsClick(newField);
	        WebElement fieldElement = getFieldElementByType(fieldType);
	        common.waitUntilElementToBeClickable(fieldElement);
	        common.jsClick(fieldElement);
			common.pause(10);
	        common.log("Field of type " + fieldType + " clicked.");
	    }
		
		public WebElement getFieldElementByType(String fieldType) {
	        switch (fieldType.toLowerCase()) {
	            case "text":
	                return textField;
	            case "radio":
	                return radioField;
	            case "url":
	                return uRLField;
	            case "list":
	                return listField;
	            case "checkbox":
	                return checkBoxField;
	            case "date":
	                return dateField;
	            case "time":
	                return timeField;
	            case "date and time":
	                return dateAndTimeField;
	            case "table":
	                return tableField;
	            case "attachment":
	                return attachmentField;
	            case "rich text editor":
	                return richTextEditorField;
	            case "email":
	                return emailField;
	            case "activateDeactivate":
	                return actDeactField;
	            case "dataset reference":
	                return datasetRefField;
	            default:
	                throw new IllegalArgumentException("Invalid field type: " + fieldType);
	        }
	    }
		//drodpwon upload on singleselectlistfield
		public String createHeaderSingleSelectListField() {	       
			common.waitUntilElementToBeClickable(enterFieldName).click();
			common.log("Click on the Field Name");
			common.fieldClear(enterFieldName, "Clear the fieldname");
			common.waitForElementToBeClickable(enterFieldName, 20);
			String randomHeaderSingleSelectListName = "dropdownAtHeader" +common.generateRandomNumber(3);
			common.findElement(enterFieldName).sendKeys(randomHeaderSingleSelectListName);
			common.log("Entered field value:"+randomHeaderSingleSelectListName);
			return randomHeaderSingleSelectListName;
		}
		
		public void uploadDropdown(String relativePathOfTheFileToBeUploaded) {
			common.waitUntilElementToBeClickable(editValueButton);
			common.findElementBy(editValueButton,"Click on Edit value button").click();
			common.waitUntilElementToBeClickable(listValuesEllipsisIcon);
			common.findElementBy(listValuesEllipsisIcon,"Click on List value Ellipsis icon").click(); 
			common.waitUntilElementToBeClickable(importValues);
			Path currentRelativePath = Paths.get("");
			String zipFilePath = currentRelativePath.toAbsolutePath().toString();
			zipFilePath += relativePathOfTheFileToBeUploaded;
		    common.findElement(fileUploadImportListValues).sendKeys(zipFilePath);
		}
		
		public void closeDropdowntab() {
			common.waitUntilElementToBeVisible(UploadedSucessfully);
			common.log("myFile.csv successfully uploaded");
			common.findElement(importValues).sendKeys(Keys.ESCAPE);
			common.waitUntilElementToBeClickable(listValuesCrossIcon);
			common.jsClick(listValuesCrossIcon);
			common.log("Click on cross button");
		}
		
		//dropdown upload on multiselectlistifield
		public String createHeaderMultiSelectListField(){
			common.waitUntilElementToBeClickable(enterFieldName).click();
			common.log("Click on the Field Name");
			common.fieldClear(enterFieldName, "Clear the field Name");
			common.waitForElementToBeClickable(enterFieldName, 20);
			String randomHeaderMultiSelectListName = "dropdownAtHeader" +common.generateRandomNumber(3);
			common.findElement(enterFieldName).sendKeys(randomHeaderMultiSelectListName);
			common.log("Entered field value:"+randomHeaderMultiSelectListName );
			common.waitUntilElementToBeClickable(multiSelectToggle);
			common.log("Click on the Multi select toggle");
			common.jsClick(multiSelectToggle);
			return randomHeaderMultiSelectListName;
		}
		
		public String namingDropdownGrid() throws InterruptedException{
			common.waitUntilElementToBeClickable(enterFieldName).click();
			common.log("Click on the Grid Name");
			common.fieldClear(enterFieldName, "Clear the fieldname");
			common.waitForElementToBeClickable(enterFieldName, 20);
			String randomGridName = "dropdownGrid" +common.generateRandomNumber(3);
			common.findElement(enterFieldName).sendKeys(randomGridName);
			common.log("Entered field value:"+randomGridName );
			return randomGridName;
		}
		
		public String createGridSingleSelectListField(String gridNameRandom) throws InterruptedException{
			//expand and enter
			common.pause(10);
			String dynamicXpath1 = "//lib-text-line[contains(text(), '"+gridNameRandom+"')]/../..//div[last()]//lib-button[1]//mat-icon";
			WebElement expandGridFields = driver.findElement(By.xpath(dynamicXpath1));
			common.waitUntilElementToBeClickable(expandGridFields);
			try {
				common.waitForElementToBeClickable(expandGridFields,30).click();
			}
			catch (StaleElementReferenceException e) {
				common.log("StaleElementReferenceException caught in element :"+expandGridFields);
				common.waitForElementToBeInvisible(listField,30);
				common.waitForElementToBeClickable(expandGridFields,30).click();
			}
			
			try {
				common.waitUntilElementToBeClickable(entergridField1).click();
			}
			catch (StaleElementReferenceException e) {
			//	common.refreshPage();
				common.log("StaleElementReferenceException caught");
				common.waitUntilElementToBeClickable(entergridField1).click();
				common.log("Click on the first Single-select list field in grid");
			}
		   // common.findElementBy(entergridField1,"Click on the first Single-select list field in grid").click();
		    //fill values in list
		    common.waitUntilElementToBeClickable(enterFieldName).click();
		    common.log("Click on the Field Name");
		    common.fieldClear(enterFieldName, "Clear the fieldname");
		    String randomGridSingleSelectListName = "dropdownAtGridField" +common.generateRandomNumber(3);
			common.findElement(enterFieldName).sendKeys(randomGridSingleSelectListName);
			common.log("Entered field value:"+randomGridSingleSelectListName );
			common.waitUntilElementToBeClickable(keyField);
			common.findElementBy(keyField, "Click on the Key field").click();
			
			return randomGridSingleSelectListName;
		}
		
		public String createGridMultiSelectListield() throws Exception{
			common.waitUntilElementToBeClickable(expandGridFields2);
			common.jsClick(expandGridFields2);
			common.log("Click on the second Multi-select list field in grid");
			common.waitUntilElementToBeClickable(enterFieldName).click();   
			common.fieldClear(enterFieldName, "Clear the fieldname");
			common.waitForElementToBeClickable(enterFieldName, 20);
			String randomGridMultiSelectListName = "dropdownAtGridField" +common.generateRandomNumber(3);
			common.findElement(enterFieldName).sendKeys(randomGridMultiSelectListName);
			common.log("Entered field value:"+randomGridMultiSelectListName );
			common.waitUntilElementToBeClickable(multiSelectToggle);
			common.jsClick(multiSelectToggle);
			common.log("Click on the Multi select toggle");
			return randomGridMultiSelectListName;
	        }
		
		public void clickOnNewHierarchy() {
			common.waitUntilElementToBeClickable(hierarchy1).click();
			common.log("Click on the Hierarchy 1");
		}
		
		public String createHierarchySingleSelectListField() {
			common.waitUntilElementToBeClickable(enterFieldName).click();
			common.log("Click on the Field Name");
			common.fieldClear(enterFieldName, "Clear the fieldname");
			common.waitForElementToBeClickable(enterFieldName, 20);
			String randomHierarchySingleSelectListName = "dropdownAtHierarchy" +common.generateRandomNumber(3);
			common.findElement(enterFieldName).sendKeys(randomHierarchySingleSelectListName);
			common.log("Entered field value:"+randomHierarchySingleSelectListName );
			return randomHierarchySingleSelectListName;
		}
		
		public String createHierarchyMultiSelectSingleListField() {
			common.waitUntilElementToBeClickable(enterFieldName).click();
			common.log("Click on the Field Name");
			common.fieldClear(enterFieldName, "Clear the field Name");
			common.waitForElementToBeClickable(enterFieldName, 20);
			String randomHierarchyMultiSelectListName = "dropdownAtHierarchy" +common.generateRandomNumber(3);
			common.findElement(enterFieldName).sendKeys(randomHierarchyMultiSelectListName);
			common.log("Entered field value:"+randomHierarchyMultiSelectListName );
			common.waitUntilElementToBeClickable(multiSelectToggle);
			common.findElementBy(multiSelectToggle,"Click on the Multi select toggle").click();
			return randomHierarchyMultiSelectListName;
		}
		
		public void saveEditedFields() {
			common.waitUntilElementToBeClickable(saveButton);
			common.findElementBy(saveButton, "Click on the Save Button").click();
			common.waitUntilElementToBeClickable(fieldsUpdatedSuccessfully);
			common.findElementBy(discardButton, "Click on the Discard Button").click();
		}
	public void verifyEditValuesButton() {
		common.waitUntilElementToBeClickable(editValueButton);
		common.log("Click on edit value button");
		common.jsClick(editValueButton);
		common.waitUntilElementToBeClickable(listValuesCrossIcon);
		common.log("Click on the cross Button for list values");
		common.jsClick(listValuesCrossIcon);
	}

	public void goToNewForm() {
			if (common.isElementClickable(formsAndRulesButton)) {
				common.waitUntilElementToBeClickable(formsAndRulesButton);
				common.log("Click on the Forms and Rules");
				common.jsClick(formsAndRulesButton);
			}
			common.waitUntilElementToBeVisible(newForm);
			common.waitUntilElementToBeClickable(newForm);
			common.findElementBy(newForm, "Click on the New Form").click();
		}
		
		public String createNewForm() {
			common.waitUntilElementToBeClickable(formName);
			String randomFormName = "Automateform" +common.generateRandomChars(3);
			common.findElement(formName).sendKeys(randomFormName);
			common.log("Click on the formname and entered value "+randomFormName);
			return randomFormName;
		}
		
		public void addHeaderFieldsToTheNewForm(String[] headerFieldsToBePuttedOnForm) throws Exception {
			for(String field:headerFieldsToBePuttedOnForm)
			{
				dragHeaderFieldsToForm(field);
			}
		}
		
		public void dragHeaderFieldsToForm(String fieldToBeDragged) throws Exception{
	        String dragFieldXpath = "//div[normalize-space()='"+fieldToBeDragged+"'and @class='flex task-search-list-drag-el']";
	        WebElement dragElement = driver.findElement(By.xpath(dragFieldXpath));
	        common.waitUntilElementToBeClickable(dragElement);
	        common.waitUntilElementToBeClickable(formDragSection1);
	        common.dragAndDrop(dragElement, formDragSection1);
	    }
		
		public void dragNewSectionToFormArea() {
			common.waitUntilElementToBeClickable(sectionForm);
			common.dragAndDrop(sectionForm, formDragSpace);
			common.log("Dragged New Section");
			common.waitUntilElementToBeClickable(keyFieldHierarchy);
			common.dragAndDrop(keyFieldHierarchy, formDragSection2);
			common.log("Dragged Keyfield to the New Section");
		}
		
		public void addHierarchyFieldsToTheNewForm(String[] hierarchyFieldsToBePuttedOnForm) throws Exception {
			for(String field:hierarchyFieldsToBePuttedOnForm)
			{
				dragHierarchyFieldsToForm(field);
			}
		}
		
		public void dragHierarchyFieldsToForm(String fieldToBeDragged) throws Exception{
	        String dragFieldXpath = "//div[normalize-space()='"+fieldToBeDragged+"'and @class='task-search-list-drag-el flex']";
	        WebElement dragElement = driver.findElement(By.xpath(dragFieldXpath));
	        common.waitUntilElementToBeClickable(dragElement);
	        common.waitUntilElementToBeClickable(formDragSection2);
	        common.dragAndDrop(dragElement, formDragSection2);
		}
		
		public void saveNewForm() throws Exception{
			common.waitUntilElementToBeClickable(saveFormButton).click();
			common.log("Click on the save button");
			common.waitUntilElementToBeVisible(sucessfullySavedPopup);
			common.waitUntilElementToBeClickable(crossForms);
			
			try {
				common.jsClick(crossForms);
			} catch (ElementClickInterceptedException e) {
				common.log(
						"ElementClickInterceptedException found in clicking " + crossForms + ", handled in catchblock");
				common.jsClick(crossForms);
			}
			common.log("Clicked on the Cross button");
			
		}
		
		public void clickCreateNewRecord(String formOrFlowName)
		{
			common.waitUntilElementToBeClickable(newRecordBtn).click();
			common.log("Click on the New Record");
			String dynamicFormXpath = "//button[contains(text(),'"+formOrFlowName+"')]"; 
			WebElement randomFormXpath = driver.findElement(By.xpath(dynamicFormXpath));
			common.waitUntilElementToBeClickable(randomFormXpath).click();
			common.log("Clicked on the form: "+formOrFlowName );
		}
		
		public void verifyUploadedDropdownValueForSingleSelectHeaderListField(String randomHeaderSingleSelectListName,SoftAssert softAssert) {
			String dynamiField1Xpath = "//p[normalize-space()='"+randomHeaderSingleSelectListName+"']/../../following-sibling::div//input"; 
			WebElement field1Xpath = driver.findElement(By.xpath(dynamiField1Xpath));
			common.waitUntilElementToBeClickable(field1Xpath).click();
			common.findElement(field1Xpath).sendKeys("AutomationCreated_a158");
			common.log("Click on the "+randomHeaderSingleSelectListName+ " field and entered value AutomationCreated_a158");
			boolean isDropdownValueVisible = common.findElementBy(dropdownValue158, "Check if 158 -- AutomationCreated_a158 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible, "158 -- AutomationCreated_a158 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue158).click();
			common.log("Click on the dropdown value: 158 -- AutomationCreated_a158");
		}
		
		public void verifyUploadedDropdownValueForMultiSelectHeaderListField(String randomHeaderMultiSelectListName,SoftAssert softAssert) throws Exception{
			//check other dropdown value 158 in this multiselectlistfield
			String dynamiField2Xpath = "//p[normalize-space()='"+randomHeaderMultiSelectListName+"']/../../following-sibling::div//input"; 
			WebElement field2Xpath = driver.findElement(By.xpath(dynamiField2Xpath));
			common.waitUntilElementToBeClickable(field2Xpath).click();
			common.findElement(field2Xpath).sendKeys("AutomationCreated_a158");
			common.log("Click on the "+randomHeaderMultiSelectListName+ " field and entered value AutomationCreated_a158");
			boolean isDropdownValueVisible = common.findElementBy(dropdownValue158, "Check if 158 -- AutomationCreated_a158 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible, "158 -- AutomationCreated_a158 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue158).click();
			common.log("Click on the dropdown value: 158 -- AutomationCreated_a158");
			//check other dropdown value 157 in this multiselectlistfield
			common.waitUntilElementToBeClickable(field2Xpath).click();
			common.findElement(field2Xpath).sendKeys("AutomationCreated_a157");
			common.log("Click on the "+randomHeaderMultiSelectListName+ " field and entered value AutomationCreated_a157");
			boolean isDropdownValueVisible2 = common.findElementBy(dropdownValue157, "Check if 157 -- AutomationCreated_a157 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible2, "157 -- AutomationCreated_a157 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue157).click();
			common.log("Click on the dropdown value: 157 -- AutomationCreated_a157");
		}
		
		public void verifyUploadedDropdownValueForSingleSelectGridListField(String randomGridSingleSelectListName, SoftAssert softAssert) throws Exception{
			common.waitUntilElementToBeClickable(addGridRecord).click();
			common.log("Clicked on add record button in dropdownGrid.. grid");
			String dynamiFieldXpath = "//p[normalize-space()='"+randomGridSingleSelectListName+"']/../following-sibling::pros-form-view-dropdown//input"; 
			WebElement fieldXpath = driver.findElement(By.xpath(dynamiFieldXpath));
			common.waitUntilElementToBeClickable(fieldXpath).click();
			common.findElement(fieldXpath).sendKeys("AutomationCreated_a156");
			common.log("Click on the "+randomGridSingleSelectListName+ " field and entered value AutomationCreated_a156");
			boolean isDropdownValueVisible = common.findElementBy(dropdownValue156, "Check if 156 -- AutomationCreated_a156 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible, "156 -- AutomationCreated_a156 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue156).click();
			common.log("Click on the dropdown value: 156 -- AutomationCreated_a156");
		}
		
		public void verifyUploadedDropdownValueForMultiSelectGridListField(String randomGridMultiSelectListName, SoftAssert softAssert) throws Exception{
			String dynamiField3Xpath = "//p[normalize-space()='"+randomGridMultiSelectListName+"']/../following-sibling::pros-form-view-dropdown//input"; 
			WebElement field3Xpath = driver.findElement(By.xpath(dynamiField3Xpath));
			common.waitUntilElementToBeClickable(field3Xpath).click();
			common.findElement(field3Xpath).sendKeys("AutomationCreated_a156");
			common.log("Click on the "+randomGridMultiSelectListName+ " field and entered value AutomationCreated_a156");
			boolean isDropdownValueVisible = common.findElementBy(dropdownValue156, "Check if 156 -- AutomationCreated_a156 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible, "156 -- AutomationCreated_a156 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue156).click();
			common.log("Click on the dropdown value: 156 -- AutomationCreated_a156");
			//check other dropdown value 156 in this multiselectlistfield
			common.waitUntilElementToBeClickable(field3Xpath).click();
			common.fieldClear(field3Xpath, "Cleared the fieldname");
			common.waitForElementToBeClickable(field3Xpath, 20);
			common.findElement(field3Xpath).sendKeys("AutomationCreated_a155");
			common.log("Click on the "+randomGridMultiSelectListName+ " field and entered value AutomationCreated_a155");
			common.waitUntilElementToBeVisible(dropdownValue155);
			boolean isDropdownValueVisible2 = common.findElementBy(dropdownValue155, "Check if 155 -- AutomationCreated_a155 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible2, "155 -- AutomationCreated_a155 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue155).click();
			common.log("Click on the dropdown value: 155 -- AutomationCreated_a155");
			common.waitUntilElementToBeClickable(saveGridRow).click(); 
		}
		
		public void expandHierarchy1() {
			common.waitUntilElementToBeClickable(hierarchy1Button).click();
			common.log("Clicked on Hierarchy 1");
			common.waitUntilElementToBeClickable(keyField1).click();
			common.log("Clicked on Keyfield");
		}
		
		public void verifyUploadedDropdownValueForSingleSelectHieararchyListField(String randomHierarchySingleSelectListName,SoftAssert softAssert) {
			String dynamiField4Xpath = "//p[normalize-space()='"+randomHierarchySingleSelectListName+"']/../../following-sibling::div//input"; 
			WebElement field4Xpath = driver.findElement(By.xpath(dynamiField4Xpath));
			common.waitUntilElementToBeClickable(field4Xpath).click();
			common.findElement(field4Xpath).sendKeys("AutomationCreated_a153");
			common.log("Click on the "+randomHierarchySingleSelectListName+ " field and entered value AutomationCreated_a153");
			common.waitForElementToBeVisible(dropdownValue153, 20);
			boolean isDropdownValueVisible = common.findElementBy(dropdownValue153, "Check if 153 -- AutomationCreated_a153 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible, "153 -- AutomationCreated_a153 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue153).click();
			common.log("Click on the dropdown value: 153 -- AutomationCreated_a153");
		}
		public void verifyUploadedDropdownValueForMultiSelectHieararchyListField(String randomHierarchyMultiSelectListName,SoftAssert softAssert) throws Exception{
			//check other dropdown value 158 in this multiselectlistfield
			String dynamiField5Xpath = "//p[normalize-space()='"+randomHierarchyMultiSelectListName+"']/../../following-sibling::div//input"; 
			WebElement field5Xpath = driver.findElement(By.xpath(dynamiField5Xpath));
			common.waitUntilElementToBeClickable(field5Xpath).click();
			common.findElement(field5Xpath).sendKeys("AutomationCreated_a153");
			common.log("Click on the "+randomHierarchyMultiSelectListName+ " field and entered value AutomationCreated_a153");
			common.waitForElementToBeVisible(dropdownValue153, 20);
			boolean isDropdownValueVisible = common.findElementBy(dropdownValue153, "Check if 153 -- AutomationCreated_a153 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible, "153 -- AutomationCreated_a153 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue153).click();
			common.log("Click on the dropdown value: 153 -- AutomationCreated_a153");
			//check other dropdown value 157 in this multiselectlistfield
			common.waitUntilElementToBeClickable(field5Xpath).click();
			common.findElement(field5Xpath).sendKeys("AutomationCreated_a154");
			common.log("Click on the "+randomHierarchyMultiSelectListName+ " field and entered value AutomationCreated_a154");
			common.waitForElementToBeVisible(dropdownValue154, 20);
			boolean isDropdownValueVisible2 = common.findElementBy(dropdownValue154, "Check if 154 -- AutomationCreated_a154 is visible").isDisplayed();
			softAssert.assertTrue(isDropdownValueVisible2, "154 -- AutomationCreated_a154 value should be visible");
			common.waitUntilElementToBeClickable(dropdownValue154).click();
			common.log("Click on the dropdown value: 154 -- AutomationCreated_a154");
			common.waitUntilElementToBeClickable(crossIconNewRecord).click();
			common.log("Verified the dropdown values of List Type fields");
			common.log("Clicked on Cross Icon of New Records");
		}
}

