package Page;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;

import org.apache.cassandra.utils.IntegerInterval.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import dev.failsafe.internal.util.Assert;

public class VerifyDirectFlowNavigationToBusinessCentralPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;

	public VerifyDirectFlowNavigationToBusinessCentralPage(WebDriver driver) {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
	}

	public void flowTab() {
		common.waitUntilElementToBeClickable(flowTab);
		common.waitUntilElementToBeVisible(flowTab);
		common.findElement(flowTab).click();
		common.jsClick(flowTab);
		common.log("Click on FlowTab");
	}

	public void searchFlowField() {
		common.waitUntilElementToBeClickable(searchFlowField);
		common.waitUntilElementToBeVisible(searchFlowField);
		common.findElement(searchFlowField).click();
		common.findElement(searchFlowField).sendKeys("Daxe Validation Excel");
		common.log("searchFlowField");
	}

	public void openFLowElipsisIcon() {
		common.waitUntilElementToBeClickable(openFLowElipsisIcon);
		common.waitUntilElementToBeVisible(openFLowElipsisIcon);
		common.findElement(openFLowElipsisIcon).click();
		common.log("openFLowElipsisIcon");
		
	}

	public void editFlowDiagram(SoftAssert softAssert) {
		common.waitUntilElementToBeClickable(editFlowDiagram);
		common.waitUntilElementToBeVisible(editFlowDiagram);
		common.findElement(editFlowDiagram).click();
		common.log("editFlowDiagram");
		
		common.jumpToLastWindow();

		common.waitForElementToBeVisible(daxeValidationExcelDrool, 120);
		softAssert.assertEquals(daxeValidationExcelDrool.isDisplayed(), true, "The rule element was not found.");
		
		common.waitForElementToBeVisible(businessProcessesDrool, 200);
		softAssert.assertEquals(businessProcessesDrool.isDisplayed(), true, "The rule element was not found.");
		
		driver.close();
		common.jumpToLastWindow();
	}

}
	
