package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class RecCreationTransactionUiCommonFunctions extends Locators{

	Common common;
    public RecCreationTransactionUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

    public void submitDraftRecord() {
        common.waitForElementToBeClickable(submitDropdownButton, 30).click();
        common.waitForElementToBeClickable(draft, 30).click();
        common.waitForElementToBeInvisible(draftSavedPopup, 30);
        common.log("click on save of draft button");
    }

    public String fillAndReturnUniqueAutomationNumber() {
        common.findElement(automationNumber).sendKeys(common.generateRandomNumber(8));
        String getValueOfAutomationNumber = common.findElement(automationNumber).getAttribute("value");
        common.log("Value under Automation Number: " + getValueOfAutomationNumber);
        return getValueOfAutomationNumber;
    }


 public String getValueOfTransactionPageDropDownFields(String dropDownToBeTargetted) {
	 String dynamicXpath = "(//p[normalize-space()='"+dropDownToBeTargetted+"']/following::input[@role='combobox'])[1]";
	 common.pause(10);
		String text= common.waitForElementToBeClickable(dynamicXpath, 60).getAttribute("value");
		common.log(text +" printed received value");
		return text;
		
 }
 public String getValueOfTransactionPageTextFields(String dropDownToBeTargetted) {
	 String dynamicXpath = "//p[normalize-space()='"+dropDownToBeTargetted+"']/following::input[@type='text']";
		String text = common.waitForElementToBeVisible(dynamicXpath, 20).getAttribute("value");
		common.log(text +" printed received value");
		return text;
 }
 
 public void verifyValuesAreEquals(String source, String target, SoftAssert softAssert) {
	 softAssert.assertEquals(source, target,"The value did not match.");
	 
	 
 }
 
 public void verifyIfGridRowPresent(String GridName, String fieldName, String rowNum) {
	    
	    String gridXpath = "(//td[count((//*[contains(text(),'"+GridName+"')]/ancestor::pros-transaction-grid//*[text()='"+fieldName+"']/../../..)//preceding-sibling::th)+1]//input)['"+rowNum+"']";
	    common.waitForElementToBeVisible(gridXpath, 20);
	    common.log("Grid data name is verified");
	    

	}
 
 public void verifyValuesConatins(String mainString, String subString, SoftAssert softAssert) {
	 softAssert.assertEquals(mainString.contains(subString),true,"The main string do not contains the substring.");
 }
 


    public void saveTheRecordSucessfullyFromTransactionScreen()
    {
        common.pause(30);
        common.waitUntilElementToBeVisible(saveButtonFilterPopup);
        common.waitUntilElementToBeClickable(saveButtonFilterPopup).click();
        common.waitForElementToBeVisible(successMessageToast,50);
        common.waitForElementToBeInvisible(successMessageToast,20);
        common.log("saved the record");
    }

    public void approveSucessfullyTheRecord() {
        try {
            common.pause(30);
            common.waitUntilElementToBeClickable(approveButtonReviewer).click();
            common.log("Click on the Approve button");
            common.waitForElementToBeVisible(validationForApproveRecord,50);
            common.waitForElementToBeVisible(validationForApproveRecord,20);
        }
        catch(StaleElementReferenceException e) {
            common.log("StaleElementReferenceException caught while approving record from record view page");
            common.waitUntilElementToBeClickable(approveButtonReviewer).click();
            common.log("Click on the Approve button");
            common.waitForElementToBeVisible(validationForApproveRecord,50);
            common.waitForElementToBeVisible(validationForApproveRecord,20);


        }
    }


    public void submitButtonOnTransactionScreen() {

        common.pause(30);
        common.waitForElementToBeVisible(submitBtn, 100);
        common.waitForElementToBeClickable(submitBtn , 15).click();

    }


    public void clickOnChatIcon(){
        common.log("Click on chat icon on transaction screen");
        common.pause(20);
        common.waitForElementToBeClickable(chatIcon,10).click();
    }

    public void clickOnChatTypeText(){
        common.log("Click on typing the chat column");
        common.waitForElementToBeClickable(chatTypeText,10).click();
    }

    public void enterComments(String commentsTextToBeEntered){
        common.log("Enter the comments on chat channel at first step");
        common.waitForElementToBeClickable(chatTypeText,5).sendKeys(commentsTextToBeEntered);
    }
    public void clickOnSendChatButton(){
        common.log("Click on Send Icon");
        common.pause(20);
        common.waitForElementToBeClickable(clickOnSendIcon,10).click();

    }
    public void clickOnEllipisIconOfChatChannel(){
        common.waitForElementToBeVisible(chatChannelEllipisIcon,10);
        common.jsClick(chatChannelEllipisIcon);
    }
    public void clickOnDeleteChatComment(){
        common.log("Click on Delete button on comments");
        common.waitForElementToBeVisible(chatCommentDelete,10);
        common.jsClick(chatCommentDelete);
    }
    public void hoverOnComment(SoftAssert softAssert){
        common.moveToElement(hoverOnComment);
        softAssert.assertEquals(common.waitUntilElementToBeVisible(hoverOnComment).isDisplayed(), true, "Appear comment.");
        common.log("hover message verified");
    }
    public void verifyEmptyStateInChatSection(SoftAssert softAssert){
        common.waitForElementToBeVisible(emptyStateOnchatChannelComment,10);
        softAssert.assertTrue(common.isElementDisplayed(emptyStateOnchatChannelComment), "Empty State on chat channel comment section");
        common.log("Empty State on chat channel comments verified");
    }
  
    public void setValueOfTransactionPageTextFields(String dropDownToBeTargetted, String valueToBeFilled) { 
    	String dynamicXpath = "//p[normalize-space()='"+dropDownToBeTargetted+"']/following::input[@type='text']";   
    	common.waitForElementToBeVisible(dynamicXpath, 20).sendKeys(valueToBeFilled);  
    	common.log("Value "+valueToBeFilled+" filled in "+dropDownToBeTargetted+" text type feild.");}
    
    public void setValueOfTransactionPageDropDownFields(String dropDownToBeTargetted, String valueToBeFilled) {
   	 String dynamicXpath = "(//p[normalize-space()='"+dropDownToBeTargetted+"']/following::input[@role='combobox'])[1]";
   	common.waitForElementToBeVisible(dynamicXpath, 20).sendKeys(valueToBeFilled); 
   	common.waitForElementToBeClickable("//span[contains(text(), '" + valueToBeFilled + "')]", 20).click();
   	 common.pause(10);
   	common.log("Value "+valueToBeFilled+" filled in "+dropDownToBeTargetted+" text type feild.");
   		
    }



}
