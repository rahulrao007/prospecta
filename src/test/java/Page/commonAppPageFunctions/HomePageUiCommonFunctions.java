package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.PageFactory;

public class HomePageUiCommonFunctions extends Locators {

    Common common;
    public HomePageUiCommonFunctions(WebDriver driver) {

        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

    public void switchToGroupViewInInboxAndDownloadExcel(String bulkProcessId, SoftAssert softAssert) {
        common.log("Navigating to group view.");
        common.waitForElementToBeClickable(groupView, 20).click();
        common.waitForElementToBeVisible(groupViewTable, 30);
        softAssert.assertEquals(groupViewTable
                .findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']"))
                .isDisplayed(), true, "Bulk processId present");
        softAssert.assertEquals(groupViewTable
                        .findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//td[position()=(count(//tr/th[.=' Total requests ']/preceding-sibling::*)+1) ]/div")).getText(),
                "10","Verified 10 records");
        common.waitForElementToBeClickable((groupViewTable
                        .findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']"))),
                30).click();
        common.waitForElementToBeVisible(downloadFileToast, 30);
        softAssert.assertEquals(downloadFileToast.isDisplayed(), true, "File downloaded");
        common.log("Downloaded excel file.");
    }
    
    public void navigateToMyWorkspaceDataset(String dataset) {
		common.log("click on Home tab");
		for (int count = 0; count < 8; count++) {
			try {
				common.log("navigate to home tab " + dataset);
				common.waitForElementToBeClickable(homeTab, 30);
				common.jsClick(homeTab);
				if(!inboxMenu.isDisplayed()) {
					common.jsClick(homeTab);
				}
				common.waitForElementToBeClickable(inboxMenu, 40);
				common.waitForElementToBeClickable(
						driver.findElement(By.xpath("//p[normalize-space()='" + dataset + "']")), 20).click();
				break;
			} catch (Exception e) {
				common.log("Home & Data switching bug appeared, retrying again.");
			}
		}
		
	}
    
    public void clickOnHomeTab() {
       common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.jsClick(homeTab);
        common.log("Click on Home page");
        if(!inboxMenu.isDisplayed()) {
        
            common.findElementBy(homeTab, "Click on Home page again").click();
        }
        }
    public void tasksButtonOnHome_AT85() {
    	common.pause(10);
        common.waitUntilElementToBeClickable(homeTabTasksBttn);
        common.jsClick(homeTabTasksBttn);
        common.waitUntilElementToBeVisible(myTasks); 
        common.log("task button clicked");
    }
    
    public void refreshPage() {
    	common.refreshPage();
    	common.log("Refresh page");
    }

    public void goToInbox(){
        common.waitForElementToBeVisible(inboxMenu,10);
        common.waitUntilElementToBeClickable(inboxMenu);
        common.jsClick(inboxMenu);
        common.log("Click on Inbox menu");

        if (!common.isElementDisplayed(inboxHeading)) {
            common.findElementBy(inboxMenu,"Click on Inbox menu again").click();
        }
    }

    public void searchRecordNumberInCurrentTab(String recordNumber)
    {
        common.waitForElementToBeVisible(searchBoxInboxMenu,10);
        common.jsClick(searchBoxInboxMenu);
        common.log("Click on search bar");
        common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
    }

    
}
