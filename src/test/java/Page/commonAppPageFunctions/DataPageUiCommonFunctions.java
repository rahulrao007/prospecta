package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class DataPageUiCommonFunctions extends Locators {

    Common common;

    public DataPageUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
    
    public void searchDatasetOnDataPage(String datasetName) {
        common.log("common searchDatasetOnDataPage data page function is being executed.");
        common.waitForElementToBeClickable(search, 20);
        common.type(search, datasetName);
        search.sendKeys(Keys.BACK_SPACE);
        common.log("Searched for string: " + datasetName); 
        String dynamicDatasetXPath = "//p[normalize-space()='" + datasetName + "']";
        WebElement datasetNameEle = driver.findElement(By.xpath(dynamicDatasetXPath));
        common.waitUntilElementToBeClickable(datasetNameEle);
        common.findElementBy(datasetNameEle, "Click on the " + datasetName + " Dataset").click();
        common.waitUntilElementToBeVisible(viewDropDownIcon);
    }

    public void goToDataTab() {
        common.waitForElementToBeClickable(dataTab, 50);
        common.findElementBy(dataTab,"Click on Data Tab").click();
        common.jsClick(dataTab);
        common.waitForElementToBeClickable(dataTab, 50).click();
        common.pause(10);
        common.waitForElementToBeClickable(dataTab, 50).click();
        common.pause(10);
        common.waitForElementToBeClickable(dataTab, 50).click();
        common.log("Clicked on Data Tab");
        if(!common.waitUntilElementToBeVisible(newRecordBtn).isDisplayed())
        {
            common.pause(10);
            common.waitForElementToBeClickable(dataTab, 50).click();
            common.pause(10);
            common.waitForElementToBeClickable(dataTab, 50).click();
        }
    }

    public void editCurrentDataset() {
        common.waitUntilElementToBeClickable(editDatasetIcon);
        common.findElementBy(editDatasetIcon, "Click on Edit dataset icon").click();
    }

    public void navigateToFormsNRulesOnCurrentDataset() {
        common.waitUntilElementToBeVisible(formsAndRulesButton);
        common.waitUntilElementToBeClickable(formsAndRulesButton);
        common.jsClick(formsAndRulesButton);
        common.log("Click on the Forms and Rules");

        common.waitUntilElementToBeClickable(formsList);
        common.findElementBy(formsList, "Clicking on Forms").click();

        common.waitUntilElementToBeVisible(formsSearch);

        common.waitUntilElementToBeClickable(newForm);
        common.log("Forms Count: "+formCount.getText());
        Assert.assertNotNull(formCount.getText());

    }

	public String searchRecordInListPage(String searchTextString)
    {
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(searchButton);

        common.log("Enter number in search Box: " + searchTextString);
        common.type(searchButton, searchTextString);
        common.waitUntilElementToBeVisible(applyButton);
        common.jsClick(applyButton);
        common.waitUntilElementToBeVisible(firstRecordOnListPage);

        String getUserRecord = firstRecordOnListPage.getText();
        common.log("The searched record number is: " + getUserRecord);
        return getUserRecord;
    }
	
    
    public void openSystemErrorFromHomePage_AT_85() {
    	common.waitUntilElementToBeClickable(systemErrorButton).click();
    	common.log("Click on the System Error");
    }
    
    public void clickNewRecordUsingFlow(String flowName) {
    	common.waitUntilElementToBeClickable(newRecordBtn).click();
    	common.log("Click on the New Record button");
    	common.waitUntilElementToBeClickable(searchFlowbtn).click();
    	common.findElement(searchFlowbtn).sendKeys(flowName);
    	common.log("Click on the Search and entered "+flowName);
    	String dynamicFlowXPath = "//button[normalize-space()='"+flowName+"']";
	    common.waitForElementToBeClickable(dynamicFlowXPath,10).click();
	    common.log("Click on the Flow: "+flowName);
    }
    
    public void submitButtonOnTransactionScreen() {
        common.pause(30);
        common.waitForElementToBeVisible(submitBtn, 100);
        common.waitForElementToBeClickable(submitBtn , 15).click();

    }
    
    public void waitForSubmitTostMessage() {
    	common.waitForElementToBeVisible(recordCreationSuccessfully, 30);
    	common.refreshPage();
    	
    }

    public void selectTheFlowForViewingRecord(String flowName) {
        common.waitForElementToBeClickable("//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted' and contains(text(),'"+flowName+"')]",50);
        common.jsClick("//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted' and contains(text(),'"+flowName+"')]");
    }


    public void openSummaryPage(String recordNumber, String flowName)
    {
        for (int counter = 0; counter < 10; counter++) {
            try {
                common.pause(20);


                common.waitForElementToBeClickable("//*[contains(text(),'"+recordNumber+"')]/ancestor::tr//*[contains(@icon,'ellipsis')]",30);
                WebElement ellipsisIconForDynamicRecordNumber=driver.findElement(By.xpath("//*[contains(text(),'"+recordNumber+"')]/ancestor::tr//*[contains(@icon,'ellipsis')]"));
                common.jsClick(ellipsisIconForDynamicRecordNumber);


//                common.waitForElementToBeClickable(threeDotLatestRecord, 40);
//                common.jsClick(threeDotLatestRecord);
                common.waitForElementToBeClickable(summaryOption, 40).click();
                common.waitForElementToBeClickable("//button[contains(text(), '"+flowName+"') and @role='menuitem']",30).click();
                break;
            } catch (Exception e) {
                common.log("Attempt " + (counter + 1) + " failed: " + e.getMessage());
            }
        }

    }

    public void openProcessLog(String recordNumber) {
        for (int counter = 0; counter < 10; counter++) {
            try {
                common.pause(20);
                //    common.waitForElementToBeClickable(threeDotLatestRecord, 40);


                common.waitForElementToBeClickable("//*[contains(text(),'" + recordNumber + "')]/ancestor::tr//*[contains(@icon,'ellipsis')]", 30);
//                common.waitUntilElementToBeClickable(driver.findElement(
//                                By.xpath("(//p[normalize-space()='" + recordNumber + "']/../../../..//mat-icon[@role='img'])[1]")))
//                        .click();

                WebElement ellipsisIconForDynamicRecordNumber = driver.findElement(By.xpath("//*[contains(text(),'" + recordNumber + "')]/ancestor::tr//*[contains(@icon,'ellipsis')]"));
                common.jsClick(ellipsisIconForDynamicRecordNumber);
                common.waitForElementToBeClickable(Viewprocesslogs, 40).click();
                break;
            } catch (Exception e) {
                common.log("Attempt " + (counter + 1) + " failed: " + e.getMessage());
            }
        }
    }


    public void clickOnChildOnTransactionPage(String childDatasetName) {
        WebElement dynamicChildElement = common.waitForElementToBeClickable("//div[contains(text(),'"+childDatasetName+"')]", 30);
        common.jsClick(dynamicChildElement);
        common.log("Click on Child record "+childDatasetName );
        common.waitUntilElementToBeClickable(createNewButtonEquipmentMaster).click();
        common.log("Click on Create New button");
    }

    public String getTemporaryChildRecord() {
        String temporaryChildRecordNumber = common.waitUntilElementToBeVisible(newChildTemporaryRecordNumber).getText();
        return temporaryChildRecordNumber.replaceFirst("^\\s*-\\s*", "").trim();
    }


}
