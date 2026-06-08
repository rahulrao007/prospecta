package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class FormsPageUiCommonFunctions extends Locators {

    Common common;

    public FormsPageUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

//    public void searchAndOpenForm(String formName) {
//        common.waitForElementToBeClickable(newFormSearch, 25).click();
//        common.findElement(newFormSearch).sendKeys(formName);
//        common.log("click on the Search Box and enetered" + formName);
//        String dynamicFormName = "//p[normalize-space()='" + formName + "']";
//        common.waitForElementToBeClickable(dynamicFormName, 60).click();
//        common.log("Clicked on form : " + dynamicFormName);
//        common.waitForElementToBeVisible(HeaderData, 30);
//
//    }


    public void searchAndOpenForm(String formName) {
        common.waitForElementToBeClickable(newFormSearch, 25).click();
        common.log("Click on Form search field");
        common.findElement(newFormSearch).sendKeys(formName);
        common.log("click on the Search Box and entered" + formName);
        String dynamicFormName = "//p[normalize-space()='" + formName + "']";
        common.waitForElementToBeClickable(dynamicFormName, 60).click();
        common.log("Clicked on form : " + dynamicFormName);
        common.waitForElementToBeVisible(HeaderData, 30);
        common.log("Form opened successfully.");
    }

    public void expandAllClassTypesInCurrentForm(SoftAssert softAssert) {

        common.waitForElementToBeVisible(HeaderData, 30);
        if (!common.isElementDisplayed(classTypeFeildsInForms)) {
            common.log("Class types are not displayed in this form.");
        }

        for (WebElement expandArrow : classTypesExpandArrowButtons) {
            expandArrow.click();
            common.pause(20);
        }
    }

    public boolean verifyClassPresentOrNotInCurrentForm(String classToBeverified) {
        common.waitForElementToBeVisible(HeaderData, 30);
        boolean isClassPresent;
        String dynamicXpathOfClassInForm = "//lib-text-line[text()='" + classToBeverified.toUpperCase() + "']";
        common.log("dynamic xpath of class is " + dynamicXpathOfClassInForm);
        isClassPresent = common.isElementDisplayed(dynamicXpathOfClassInForm);
        common.log("class'" + classToBeverified + "'is present in forms'");
        return isClassPresent;
    }

    public void closeCurrentForm() {
        common.waitForElementToBeClickable(closeEditFormSideSheet, 20).click();
        common.log("clicked on closing form Icon ");
    }

    public void closeFormAndRulesSideSheet() {
        common.waitForElementToBeClickable(closeFormsAndRulesSheet, 5).click();
        common.log("Click on form and Rules closing icon");
    }

    public void clickNewForm() {
        common.waitForElementToBeClickable(newForm, 10).click();
        common.log("Click on New Form icon");
    }

    public void enterFormName(String formNameToBeEntered) {
        common.log("Fill the Form Name");
        common.waitForElementToBeClickable(formName, 10).click();

        common.waitForElementToBeVisible(formName, 10).sendKeys(formNameToBeEntered);

    }

    public void editSmartTabName(String smartTab) {
        common.waitForElementToBeClickable(smartTabName, 20);
        common.type(smartTabName, smartTab);
   }
    
    public void editDaxeTabName(String DaxeTab) {
      	 common.waitForElementToBeClickable(daxeTabName, 20);
           common.type(daxeTabName, DaxeTab);
      }
    
    


    public void saveForm() {
        common.waitForElementToBeClickable(saveFields, 10).click();
    }


    public void verifySaveFormSucessMessage() {
        common.waitUntilElementToBeVisible(successMessageToast);
        common.log("Message display: " + successMessageToast.getText());
    }


    public void verifyToastMessageText(String messageToBeVerified, SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(successMessageToast);
        String msg = successMessageToast.getText();
        common.log("Message display: " + successMessageToast.getText());
        softAssert.assertEquals(messageToBeVerified, msg);
    }

    public void searchAndRemoveFieldFromFormNRules(String parentFieldName) throws InterruptedException {
        common.waitUntilElementToBeVisible(searchFieldForms);
        common.jsClick(searchFieldForms);
        common.log("Search created field: " + parentFieldName);
        common.type(searchFieldForms, parentFieldName);

        common.log("Click on created field: " + parentFieldName);
        WebElement parentFieldElement = driver.findElement(By.xpath("//div//p[contains(text(),'" + parentFieldName + "')]/ancestor::mat-card//div//mat-icon[@fonticon='fa-th']"));
        common.jsClick(parentFieldElement);
        common.log("Loaded field " + parentFieldName);

        WebElement eleParentField = driver.findElement(By.xpath("//div//p[contains(text(),'" + parentFieldName + "')]/ancestor::mat-card//div//mat-icon[@fonticon='fa-ellipsis-h']"));

        common.moveToElementAndClick(eleParentField);
        common.log("Click on action icon for " + parentFieldName);
        common.waitUntilElementToBeVisible(removeButton);
        common.jsClick(removeButton);
        common.log("Removed added field");

        common.refreshPage();
        common.pause(5);
        Assert.assertFalse("Verify text field is not visible after deleting it", common.isElementDisplayed(eleParentField));
        common.log("Verify field is not visible after deleting it");
    }

    public void searchFieldEditDataset(String fieldName) {
        common.waitUntilElementToBeVisible(formSearchField);
        common.jsClick(formSearchField);
        common.type(formSearchField, fieldName);

        WebElement eleFieldName = driver.findElement(By.xpath("//mark[contains (text(),'" + fieldName + "')]"));
        common.waitUntilElementToBeVisible(eleFieldName);
    }

    public void addMultipleHeaderFieldsToTheNewForm(String[] fieldsToBePuttedOnForm) throws Exception {
        for (String field : fieldsToBePuttedOnForm) {
            dragHeaderFieldsToForm(field);
        }
    }

    public void dragHeaderFieldsToForm(String fieldToBeDragged) throws Exception {
        String dragFieldXpath = "//div[normalize-space()='" + fieldToBeDragged + "'and @class='ng-star-inserted']";
        WebElement dragElement = driver.findElement(By.xpath(dragFieldXpath));
        common.waitUntilElementToBeClickable(dragElement);
        common.waitUntilElementToBeClickable(formDragSection1);
        common.dragAndDrop(dragElement, formDragSection1);
    }


    public void dragSectionToForm(String sectionToBeDragged) throws Exception {
        String dragFieldXpath = "//p[normalize-space()='" + sectionToBeDragged + "']";
        WebElement dragElement = driver.findElement(By.xpath(dragFieldXpath));
        common.waitUntilElementToBeClickable(dragElement);
        common.waitUntilElementToBeClickable(formDragSection1);
        common.dragAndDrop(dragElement, formDragSection1);
    }


    public void selectFieldDataType(String fieldType) {
        common.waitUntilElementToBeVisible(dataTypeDownArrow);
        common.jsClick(dataTypeDownArrow);
        dataTypeDownArrow.click();
        common.log("Click on field data type");

        WebElement fieldTypeXpath = driver.findElement(By.xpath("//span[normalize-space()='" + fieldType + "']"));
        common.waitUntilElementToBeClickable(fieldTypeXpath);
        common.jsClick(fieldTypeXpath);
        common.log("Select " + fieldType + " data type.");
    }

    public void searchDragAndDropAndRemoveFieldFromFormNRules(String parentFieldName) throws InterruptedException {
        common.waitUntilElementToBeVisible(searchFieldForms);
        common.jsClick(searchFieldForms);
        common.log("Search created field: " + parentFieldName);
        common.type(searchFieldForms, parentFieldName);

        common.log("Drag created " + parentFieldName + " field from Left to right area");
        WebElement eleParentField = driver.findElement(By.xpath("//mark[normalize-space()='" + parentFieldName + "']"));

        common.jsClick(eleParentField);
        common.jsClick(headerDataAreaForms);
        common.dragNDropByMoveSlightly(eleParentField, headerDataAreaForms);

        WebElement ellipsesIcon = driver.findElement(By.xpath("//div//p[contains(text(),'" + parentFieldName + "')]/ancestor::mat-card//div//mat-icon[@fonticon='fa-ellipsis-h']"));

        common.moveToElementAndClick(ellipsesIcon);
        common.log("Click on action icon for " + parentFieldName);
        common.waitUntilElementToBeVisible(removeButton);
        common.jsClick(removeButton);
        common.log("Removed added field");

        common.refreshPage();
        //  common.pause(5);
        common.waitUntilElementToBeInvisible(ellipsesIcon);
        Assert.assertFalse("Verify text field is not visible after deleting it", common.isElementDisplayed(ellipsesIcon));
        common.log("Verified text field is not visible after deleting it");

    }



public void dragTabToForm(String sectionToBeDragged) throws Exception {
    common.waitForElementToBeClickable("//p[normalize-space()='"+sectionToBeDragged+"']",120);
    common.waitUntilElementToBeClickable(daxeTab);
    String dragFieldXpath = "//p[normalize-space()='"+sectionToBeDragged+"']";
    WebElement dragElement = driver.findElement(By.xpath(dragFieldXpath));
    common.dragAndDrop(dragElement, daxeTab);  
}


public void clickDaxeTabProjectElementConfigured(){
    common.waitForElementToBeClickable(daxeTabConfigured,20);
    common.jsClick(daxeTabConfigured);
    common.log("clicked On the added daxe tab.");    }

public void hoverOnDaxeTab(SoftAssert softAssert){
	  common.moveToElement(hoverMessageDaxeTab);
	  softAssert.assertEquals(common.waitUntilElementToBeVisible(hoverMessageDaxeTab).isDisplayed(), true, "Appears as a separate form alongside the existing layout, offering an area for personalized data views, with a limit of 3.");
	  common.log("hover message verified");
	  }

	}
