package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Utils.Common;
import Utils.Locators;

public class HomeTaskAnalyticsPage extends Locators {

	Common common;

	public HomeTaskAnalyticsPage(WebDriver driver) {

		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
	}
	
	public int getRecordsCountOfWidget(String widgetName) {
		String recordsCountText=common.waitForElementToBeVisible("//h4[contains(normalize-space(), '" + widgetName +"')]//following::p[@class='base no-wrap ng-star-inserted']", 20).getText();
        int recordsCount=Integer.parseInt(recordsCountText);
		common.log("records count of a"+ widgetName  +  recordsCount);
		return recordsCount;
		
	}
	
	public void openExpansionViewOfWidgets(String widgetName) {
		common.log("click on " + widgetName + "Expansion View");
		common.waitForElementToBeClickable("(//h4[contains(normalize-space(), '" + widgetName + "')]/../..//mat-icon[@role='img'])[2]", 20).click();
	}
	
	public void verifyExpansionViewWidget(String widgetName, SoftAssert softAssert) {
		if(widgetName.equalsIgnoreCase("Number of request")) {
			 
			for (int counter=1; counter<taskAnalyticsWidgetExpanisonViewFilters.size(); counter++)
			{
			softAssert.assertEquals(common.waitForElementsToBeVisible(taskAnalyticsWidgetExpanisonViewFilters, 20).get(counter).getAttribute("class"),"mdo-filter-pill info"); 
			}
			}
		if(widgetName.equalsIgnoreCase("Open tasks")) {
			softAssert.assertEquals(common.waitForElementsToBeVisible(taskAnalyticsWidgetExpanisonViewFilters, 20).get(6).getAttribute("class"), "mdo-filter-pill selected", "filters are not working properly for open tasks widget");
		}
		if(widgetName.equalsIgnoreCase("SLA breaches")) {
			common.log("breach filter value: " + common.waitForElementsToBeVisible(taskAnalyticsWidgetExpanisonViewFilters, 20).get(7).getText());
			softAssert.assertEquals(common.waitForElementsToBeVisible(taskAnalyticsWidgetExpanisonViewFilters, 20).get(7).getAttribute("class"), "mdo-filter-pill selected", "filters are not working properly for SLA breaches");
		}
		closeExpansionView();
		
	}
	
	public void closeExpansionView() {
		common.waitForElementToBeVisible(closeExapnsionViewOfTaskAnalyticsWidget, 20);
		common.waitForElementToBeClickable(closeExapnsionViewOfTaskAnalyticsWidget, 20).click();
	}

}
