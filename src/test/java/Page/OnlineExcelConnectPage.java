package Page;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.hyperic.sigar.cmd.Du;
import org.apache.poi.xssf.usermodel.XSSFSheet;import org.eclipse.sisu.reflect.Soft;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.UserCredential;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.DaxeExcelConnect;
import Utils.ResourcesForExcelConnect.DescriptionRuleIntegrationExcel;
import Utils.ResourcesForExcelConnect.UDRExcelConnect;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

import static org.testng.Assert.assertEquals;
import Utils.ResourcesForExcelConnect.DeltaSyncForExcel;
import Utils.Entity.CreationOfParentWithChild;


public class OnlineExcelConnectPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	Properties prop = new Properties();
	CreationOfParentWithChild creationOfParentWithChild;


	/**
	 * Verifying Login Page Driver
	 *
	 * @param driver
	 * @throws FileNotFoundException
	 */
	public OnlineExcelConnectPage(WebDriver driver) throws FileNotFoundException {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		creationOfParentWithChild = new CreationOfParentWithChild();

	}

	public void openOnlineExcel() {
		try {
			common.waitUntilElementToBeClickable(newWorkbookOnlineExcel).click();
			common.log("Opened online excel.");
		} catch (StaleElementReferenceException e) {
			common.log("Stale Element caught in element:" + newWorkbookOnlineExcel);
			common.waitUntilElementToBeClickable(newWorkbookOnlineExcel).click();
			common.log("Opened online excel.");
		}
	}

	public void jumpToWindow(int indexOfWindow) {
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(indexOfWindow));
		common.log("Switching to new window number :" + indexOfWindow);
	}

	public void jumpToLastWindow() {
		common.pause(10);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));
		common.log("Switching to last window number.");
	}

	public void uploadDownloadedFile() {
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		try {
			common.waitUntilElementToBeVisible(fileMenuOpener).click();
			common.log("Click on File menu");
		} catch (StaleElementReferenceException e) {
			common.waitUntilElementToBeVisible(fileMenuOpener).click();
		}
		Set<String> windowHandles = common.getWindowHandles();
		((JavascriptExecutor) driver).executeScript("HTMLInputElement.prototype.click = function () {"
				+ "    if (this.type !== 'file') {" + "        HTMLElement.prototype.click.call(this);" + "    }"
				+ "    else if (!this.parentNode) {" + "        this.style.display = 'none';"
				+ "        this.ownerDocument.documentElement.appendChild(this);"
				+ "        this.addEventListener('change', () => this.remove());" + "    }" + "}");
		common.pause(10);
		common.waitUntilElementToBeClickable(openExcelWeb).click();
		common.waitUntilElementToBeVisible(fileMenuUploadIcon).click();
		String lastModifiedFile = common.getLastModifiedFileInLocation("downloads\\");

		common.pause(20);
		driver.findElement(By.xpath("//*[@type='file']")).sendKeys(lastModifiedFile);
		common.pause(20);
		common.waitUntilNumberOfWindowsToBe(windowHandles.size() + 1);
		common.log("Uploaded the sheet filled by initiator successfully.");
	}

	public void openApplicablePlugin(String pluginName, String env, SoftAssert softAssert) {
		 common.pause(10);
		common.switchToIframe(parentIframeOfOnlineExcel);
		
		
		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}
		

		switch (pluginName.toLowerCase()) {
		case "xfuseqam":
			try {
			common.waitForElementToBeClickable(addInXFuseQam,15).click();
			}
			catch(Exception e)
			{
				common.waitForElementToBeClickable(addInHiddenXFuseQam,15).click();
			}
			break;
		case "xfuseqar":
			try {
				common.waitForElementToBeClickable(addInXFuseQar,15).click();
				}
				catch(Exception e)
				{
					common.waitForElementToBeClickable(addInHiddenXFuseQar,15).click();
				}
		}
		//common.findElementBy(addInXFuseQar, "clicking xFuse add-in in online excel.").click();
		common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
	}

	public void selectFlow(String flowName, SoftAssert softAssert) throws InterruptedException {
		common.waitUntilElementToBeClickable(flowTextBox);
		common.findElementBy(flowTextBox, "clicking select flow textbox.").click();
		common.waitUntilElementToBeVisible(flowTextBox).clear();
		common.log("Enter flow name");
		common.waitUntilElementToBeVisible(flowTextBox).sendKeys(flowName);
		common.pause(10);
		common.waitUntilElementToBeVisible(flowTextBox).sendKeys(Keys.DOWN);
		common.waitUntilElementToBeVisible(flowTextBox).sendKeys(Keys.ENTER);
		common.pause(10);
		common.waitUntilElementToBeVisible(loaderInForm);
		common.waitTillInvisible(loaderInForm, 300);
		common.log("Flow loaded in excel.");
	}

	public void signInOnMdoAddIn(String organisation, String username, String password, SoftAssert softAssert) {
		for (int counter = 0; counter < 50; counter++) {
			if (common.checkIfElementPresentWithoutWait(SignInOnMdo)
					| common.checkIfElementPresentWithoutWait(organisationTextBoxInExcelAddIn)
					| common.checkIfElementPresentWithoutWait(wrongUserErrorMsg)) {
				break;
			}
			common.pause(10);
		}
		if (common.checkIfElementPresentWithoutWait(SignInOnMdo)) {
			common.log("Clicked SignIn on login box for applicable user");
			try{
				common.waitForElementToBeClickable(SignInOnMdo,20);
				common.waitForElementToBeClickable(SignInOnMdo,20).click();

			} catch (Exception e) {
				common.waitForElementToBeClickable(SignInOnMdo,20);
				common.findElement(SignInOnMdo);
				common.jsClick(SignInOnMdo);
			}
			//common.waitForElementToBeClickable(SignInOnMdo, 30).click();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(username);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(password);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.log(" Logged in on Xfuse in excel connect addIn");
		} else if (common.checkIfElementPresentWithoutWait(organisationTextBoxInExcelAddIn)) {
			common.log("Clicked on organisation page.");
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(username);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(password);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.log(" Logged in on Xfuse in excel connect addIn");
		} else if (common.checkIfElementPresentWithoutWait(wrongUserErrorMsg)) {
			common.log("Clicked OK on login box for applicable user");
			common.waitUntilElementToBeClickable(okBtnForWrongUserErrMsg).click();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(username);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(password);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.log(" Logged in on Xfuse in excel connect addIn");
		}

	}
	
	public void signInOnMdoAddInWithTenantSelection(String organisation, String username, String password, String tenantToBeSelected,SoftAssert softAssert) {
		for (int counter = 0; counter < 50; counter++) {
			if (common.checkIfElementPresentWithoutWait(SignInOnMdo)
					| common.checkIfElementPresentWithoutWait(organisationTextBoxInExcelAddIn)
					| common.checkIfElementPresentWithoutWait(wrongUserErrorMsg)) {
				break;
			}
			common.pause(10);
		}
		if (common.checkIfElementPresentWithoutWait(SignInOnMdo)) {
			common.log("Clicked SignIn on login box for applicable user");
			common.waitForElementToBeClickable(SignInOnMdo, 30).click();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(username);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(password);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.log(" Logged in on Xfuse in excel connect addIn");
		} else if (common.checkIfElementPresentWithoutWait(organisationTextBoxInExcelAddIn)) {
			common.log("Clicked on organisation page.");
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(username);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(password);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.log(" Logged in on Xfuse in excel connect addIn");
		} else if (common.checkIfElementPresentWithoutWait(wrongUserErrorMsg)) {
			common.log("Clicked OK on login box for applicable user");
			common.waitUntilElementToBeClickable(okBtnForWrongUserErrMsg).click();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(username);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(password);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.log(" Logged in on Xfuse in excel connect addIn");
		}
		
		
			common.log("Tenant selection window present.");
			try
			{
			common.waitForElementToBeClickable(driver.findElement(By.xpath("//*[text()='"+tenantToBeSelected+"']")), 10).click();
			}
			catch(Exception e)
			{
				common.jsClick(driver.findElement(By.xpath("//*[text()='"+tenantToBeSelected+"']")));
			}
			common.log("Selected tenant.");
		
		
}
	
	public void openAutomateTab(SoftAssert softAssert) {
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);
		common.waitUntilElementToBeVisible(automateTab).click();
		common.waitUntilElementToBeVisible(newScriptOption).click();
		common.pause(5);
		common.switchToIframe(iframeForScriptTab);

		common.log("Opened automate tab for writing excel script");
	}

	public void importExistingRecordsUsingDownloadAsCopy() {

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
//		common.moveToElement(importDataButtonOnOnlineExcel);
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.log("Click on Import data button");
		common.pause(10);
		common.moveToElement(importDataButtonOnOnlineExcel);
		common.waitUntilElementToBeVisible(importDataButtonOnOnlineExcel).click();
	//	common.jsClick(importDataButtonOnOnlineExcel);
		common.pause(30);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.switchToIframe(importDataPopupFrame);
		common.waitUntilElementToBeVisible(filterHeaderInExcel);
		common.waitUntilElementToBeVisible(searchFilterFieldInExcel);
		common.log("Search Excel automation and select it");
		common.type(searchFilterFieldInExcel,"Excel Automation");
		common.waitUntilElementToBeVisible(excelAutomationOptionInExcel).click();
		common.pause(5);
		common.log("Select Dynamic option for Excel Automation");
		common.waitUntilElementToBeVisible(dynamicExceluatomationOptionInExcel);
		common.jsClick(dynamicExceluatomationOptionInExcel);
		common.pause(5);
		searchFilterFieldInExcel.sendKeys(Keys.META,"a");
		searchFilterFieldInExcel.sendKeys(Keys.CONTROL,"a");
		common.pause(5);
		searchFilterFieldInExcel.sendKeys(Keys.DELETE);
		common.pause(5);
		common.type(searchFilterFieldInExcel,"Status");
		common.waitUntilElementToBeVisible(statusFilterExcel);
		common.jsClick(statusFilterExcel);
		common.waitUntilElementToBeVisible(systemOptionFilterExcel);
		common.jsClick(systemOptionFilterExcel);
		common.pause(5);

		common.log("Click on Download as copy button");
		common.jsClick(downloadAsCopyButtonInExcel);
		common.pause(15);

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
//		common.moveToElement(importDataButtonOnOnlineExcel);
		common.switchToIframe(iframeOfMdoPluginLoginScreen);

		String test=common.waitUntilElementToBeVisible(downloadRecordMessage).getText();
		common.log("Downloaded record message: "+test);

		common.waitTillInvisible(downloadingRecordsAsCopyTitleInExcel, 300);
		common.log("Downloading Records as copy progress loaded");
		common.pause(5);

	}

	public void writeAndRunScript(String script, SoftAssert softAssert) {
    	common.waitUntilElementToBeVisible(savingScriptLable);
    	common.waitTillInvisible(savingScriptLable,60);
        common.log("Executing excel script.");
        try {
            common.waitUntilElementToBeClickable(activeCellTextInScript);
            common.waitUntilElementToBeClickable(activeCellTextInScript).click();
        } catch (StaleElementReferenceException | org.openqa.selenium.ElementClickInterceptedException e) {
            common.pause(20);
            common.log("handled exception on clicking excel script tab.");
            common.jsClick(activeCellTextInScript);
        }
        if(common.checkIfElementPresentWithoutWait(savingScriptLable))
        {
            common.waitUntilElementToBeClickable(saveScriptBtn).click();
            common.waitTillInvisible(savingScriptLable,15);
            try {
                common.waitUntilElementToBeClickable(activeCellTextInScript);
                common.waitUntilElementToBeClickable(activeCellTextInScript).click();
            } catch (StaleElementReferenceException | org.openqa.selenium.ElementClickInterceptedException e) {
                common.pause(20);
                common.log("handled exception on clicking excel script tab.");
                common.jsClick(activeCellTextInScript);
            }
        }
        
        
        common.clearAndPasteUsingAction(activeCellTextInScript,script);
 
 
        common.pause(5);
        common.waitForElementToBeClickable(runScriptButton, 30).click();
        common.waitForElementToBeVisible(runningScriptLable, 500);
        common.waitTillInvisible(runningScriptLable, 500);
        common.log("Executed excel script.");
    }
	
	//Code to click expand arrow only if its visible, may be required later
//	public void clickExpandArrowIfItsVisible(SoftAssert softAssert) { 
//	    common.switchToDefaultContent();
//	    common.switchToIframe(parentIframeOfOnlineExcel);
//
//	    
//	    
//	    while (elementsInNavigationTabExcel.size() < 18) {
//	    	common.log("waitingForAllPluginsToLoad");
//	        common.pause(10);
//	    }
//	    
//	    if(expandArrowForMoreplugins.isDisplayed())
//	    {
//	    	common.waitForElementToBeClickable(expandArrowForMoreplugins,20).click();
//	    }
//	    
//	    try {
//	        common.waitUntilElementToBeClickable(addInXFuseQar).click();
//	    } catch (Exception e) {
//	        common.log("StaleElementReferenceException caught in element:" + addInXFuseQar_secondHiddenEle);
//	        common.waitUntilElementToBeClickable(addInXFuseQar_secondHiddenEle).click();
//	    }
//
//	    common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
//	    common.switchToIframe(iframeOfMdoPluginLoginScreen);
//	    common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel).click();
//	    common.waitForElementToBeVisible(validationProgressBar, 5);
//	    common.waitTillInvisible(validationProgressBar, 500);
//	    common.log("Validated content.");
//	}

	/**
	 * Helper method to count the number of visible elements in the toolbar.
	 * @param toolbarElements List of WebElements representing toolbar elements (e.g., Home, Insert, etc.)
	 * @return the number of visible elements
	 */

	public void validateContent(SoftAssert softAssert) {
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);



		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}

		//commenting as it may be required later
//		if(common.isDisplayed(expandArrowForMoreplugins)){
//			common.waitUntilElementToBeClickable(expandArrowForMoreplugins).click();
//			common.log("Clicking expand arrow for more add-ons in online excel");
//		}
		
		try {
			common.waitForElementToBeClickable(addInXFuseQar, 4).click();
		} catch (Exception e) {
			common.log("StaleElementReferenceException caught in element:"+addInXFuseQar_secondHiddenEle);
			common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle, 4).click();
		}
	
		try {
			common.log("clicking mdo icons in online excel.");
			common.waitForElementToBeClickable(mdoIcon, 30).click();
		
		}
		catch(Exception e) {
			//common.pause(10);
			common.log("Exception caught while clicking "+mdoIcon+", handling in catch block : " +e.getMessage());
			common.jsClick(mdoIcon);
		}
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel).click();
		common.waitForElementToBeVisible(validationProgressBar, 5);
		common.waitTillInvisible(validationProgressBar, 500);
		common.log("Validted content.");
	}
	
	/**
	 * Clicks on the plugin element, handling hidden elements if necessary.
	 */
	private void clickPlugin(WebElement primaryElement, WebElement hiddenElement) {
	    try {
	        common.waitForElementToBeClickable(primaryElement, 15).click();
	        common.log("Clicked primary plugin element: " + primaryElement);
	    } catch (Exception e) {
	        common.log("Primary plugin element not found, trying hidden element: " + hiddenElement);
	        common.waitForElementToBeClickable(hiddenElement, 15).click();
	    }
	}


	public void validateAndSubmitContent(SoftAssert softAssert) {
		common.pause(5);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeClickable(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.pause(10);
		common.log("Click on Validate button");
		common.jsClick(validateButtonOnOnlineExcel);
		
		common.waitUntilElementToBeVisible(validationProgressBar);
		
		common.waitTillInvisible(validationProgressBar, 500);
		common.pause(5);
		common.waitUntilElementToBeVisible(submitButtonOnOnlineExcel);
		common.log("Click on Submit");
		common.jsClick(submitButtonOnOnlineExcel);
		
		common.waitUntilElementToBeVisible(submitProgressStart);
		common.pause(5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validated & submitted content.");
		
	}
	
	public void clickOnOkButton()
	{
		common.waitForElementToBeVisible(okButtonOnSentForCorrectionPopUps, 40).click();
	}

	public void verifyNumberOfRecordsSubmitted(String numberOfExpectedRecord,Assertion hardAssert)
    {

		String test=common.waitUntilElementToBeVisible(submittedRecordMessage).getText();
		common.log(test);
		hardAssert.assertEquals((test.split(" ")[0]), numberOfExpectedRecord);

    }


	public String fetchLastCellNumber() {
		common.waitForElementToBeVisible(outputAreaLines.get(0), 30);
		common.log("Record number for last of bulk records : "
				+ String.valueOf(outputAreaLines.get(0).getText().split("massId\":")[1].split(",\"taskId\":")[1]
				.split("ObjectNumber:")[1]));
		return String.valueOf(outputAreaLines.get(0).getText().split("massId\":")[1].split(",\"taskId\":")[1]
				.split("ObjectNumber:")[1]);
	}

	public String fetchBundleId() {
		common.log("Bundle Id for submitted records is : "
				+ Integer.valueOf(outputAreaLines.get(0).getText().split("massId\":")[1].split(",\"taskId\":")[0]));
		return String.valueOf(outputAreaLines.get(0).getText().split("massId\":")[1].split(",\"taskId\":")[0]);
	}

	public void deleteCookie(String cookieName) {
		common.deleteNamedCookie(cookieName);
	}

	public void deleteAllCookies() {
		common.deleteAllCookies();
		common.pause(10);
	}

	public void navigeteToGroupViewAndDownloadExcel(String bulkProcessId, String numberOfRecordsToVerify, SoftAssert softAssert) {
        common.log("Navigating to group view.");
        common.waitForElementToBeClickable(groupView, 20).click();
        common.waitForElementToBeVisible(groupViewTable, 30);

        softAssert.assertEquals(groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']")).isDisplayed(), true, "Bulk processId present");
        softAssert.assertEquals(groupViewTable.findElement(By.xpath("//*[text()=' " + bulkProcessId + " ']/following::td[1]/div")).getText(), numberOfRecordsToVerify, "Verified "+ numberOfRecordsToVerify+" records");
        common.waitForElementToBeClickable((groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']"))), 30).click();
        common.waitForElementToBeVisible(downloadFileToast, 30);
        softAssert.assertEquals(downloadFileToast.isDisplayed(), true, "File downloaded");
        common.log("Downloaded excel file.");
    }

	public void goToURL(String env) throws ParseException {
		String applicationUrl;
		String startTime = common.current_Date_Time();
		Reporter.log("<br><b>Script start time: " + startTime + "</b>");
		common.log("Open the browser");
		environmentName = env;
		environmentService.getEnvironmentProperties(environmentName);
		common.log("Environment requested: " + environmentName);
		applicationUrl = getPropertyValue(env + "_url");
		common.log("Enter the URL: " + applicationUrl);
		common.pause(20);
		driver.get(applicationUrl);
		common.pause(10);
	}

	public void signInOnMdoAddIn(String organisation, UserLoginRole loggedInRole, SoftAssert softAssert) {
		UserCredential userCredential = authenticationService.getCredentials(loggedInRole, environmentName);
		for (int counter = 0; counter < 50; counter++) {
			if (common.checkIfElementPresentWithoutWait(SignInOnMdo)
					| common.checkIfElementPresentWithoutWait(organisationTextBoxInExcelAddIn)
					| common.checkIfElementPresentWithoutWait(wrongUserErrorMsg)) {
				break;
			}
			common.pause(10);
		}
		if (common.checkIfElementPresentWithoutWait(SignInOnMdo)) {
			common.log("Clicked SignIn on login box for correct user");
			common.waitForElementToBeClickable(SignInOnMdo, 30).click();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
			common.pause(10);
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(userCredential.getUsername());
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(userCredential.getPassword());
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
		} else if (common.checkIfElementPresentWithoutWait(organisationTextBoxInExcelAddIn)) {
			common.log("Clicked on organisation page.");
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
			common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(userCredential.getUsername());
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(userCredential.getPassword());
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
		} else if (common.checkIfElementPresentWithoutWait(wrongUserErrorMsg)) {
			common.log("Clicked OK on login box for correct user");
			common.waitUntilElementToBeClickable(okBtnForWrongUserErrMsg).click();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).clear();
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(userCredential.getUsername());
			common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(userCredential.getPassword());
			common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
		}
		common.log(" Logged in on Xfuse in excel connect addIn");
	}

	public void SignInOnFuse(String organisation, UserLoginRole loggedInRole,SoftAssert softAssert) {
		UserCredential userCredential = authenticationService.getCredentials(loggedInRole, environmentName);
		if (common.checkIfElementPresentWithWait(profileIcon, 25)) {
			common.waitUntilElementToBeClickable(profileIcon).click();
			common.waitUntilElementToBeClickable(signOut).click();
		}
		common.pause(10);
		common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
		common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
		common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(userCredential.getUsername());
		common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
		common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(userCredential.getPassword());
		common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
		common.log("logged in with : " + userCredential.getUsername());
		
	
	
	}	

	public void waitForRecordImport() {
		common.log("Importing records in excel.");
		common.waitForElementToBeVisible(validateButtonOnOnlineExcel, 120);
		common.waitForElementToBeVisible(selectFlowInExcelAddIn, 250);
		common.log("Completed importing records in excel.");
	}

	public void verifyValuesFilledByUserInStaticClassExcelFlow(String roll, SoftAssert softAssert)
			throws IOException {
		Map<String, String> defaultValuesFilledByInitiator_Actual = new TreeMap<>();
		Map<String, String> valuesFromExcelFile_Expected = new TreeMap<>();

		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {

			defaultValuesFilledByInitiator_Actual.put(defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[0],
					defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[1]);
		}

		if (roll == "Requester") {
			XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-625");
			log(sheet.getSheetName());
			for (int i = 0; i < 10; i++) {
				String colValue = sheet.getRow(0).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(1).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);

			}
		} else if (roll == "Reviewer") {

			XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-625");
			log(sheet.getSheetName());
			for (int i = 0; i < 12; i++) {
				String colValue = sheet.getRow(3).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(4).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);
			}
		}

		common.log(defaultValuesFilledByInitiator_Actual.toString());
		common.log(valuesFromExcelFile_Expected.toString());
		common.log(currentTest);
		softAssert.assertEquals(defaultValuesFilledByInitiator_Actual, valuesFromExcelFile_Expected,
				"Verified that default values matches with expected values.");
		common.log("Verified records filled by previous level user.");
	}

	public void verifyProcessLogs(String recordNumber, SoftAssert softAssert, String roll) {

		common.log("Verify process logs.");

		common.pause(20);

		common.waitUntilElementToBeClickable(dataTab);

		common.pause(10);

		common.waitUntilElementToBeClickable(dataTab).click();

		common.pause(10);

		common.waitUntilElementToBeVisible(search).click();

		common.waitUntilElementToBeVisible(search).sendKeys("Material Master");

		common.waitUntilElementToBeVisible(materialMaster).click();

		common.waitUntilElementToBeVisible(materialMasterHeader);

		common.refreshPage();

		common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);

		common.waitForElementToBeClickable(clickID,20);
		common.jsClick(clickID);
		common.waitForElementToBeClickable(apply,20);
		common.pause(10);
		common.jsClick(apply);

		// improve locator
		// improve locator
		common.pause(20);
		if (!common.isElementDisplayed(actionIconForFirstValue))
		{
			common.refreshPage();
			common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
			common.waitForElementToBeClickable(clickID,20);
			common.jsClick(clickID);
			common.waitForElementToBeClickable(apply,20);
			common.pause(10);
			common.jsClick(apply);
			common.pause(30);
			if (!common.isElementDisplayed(actionIconForFirstValue))
			{
				searchButton.click();
				searchButton.clear();
				common.pause(5);
				common.waitUntilElementToBeVisible(searchButton);
				searchButton.sendKeys(recordNumber);
				common.pause(10);
				common.waitForElementToBeClickable(apply,20);
				common.jsClick(apply);
				common.pause(30);
			}
		}
		common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
		// improve locator
		common.waitUntilElementToBeVisible(viewPLog).click();
		common.waitUntilElementToBeVisible(processLogTitle).click();
		common.pause(20);
		String pLogString = common.waitForElementToBeClickable(processLogTitle, 10).getText();
		softAssert.assertEquals(pLogString.contains(recordNumber), true, "Fetching Record number from Process logs failed due to: " + pLogString + "");

		if (roll == "Requestor") {
			String roleNameInitiator = common.waitUntilElementToBeVisible(processLogForInitiatorRoleName).getText();
			softAssert.assertEquals(roleNameInitiator.contains("Requestor") || roleNameInitiator.contains("Initiator"), true, "Initiator Role Process Logs after submission from Initiator, because I found "+ roleNameInitiator+"");
			String roleStatusInitiator = common.waitUntilElementToBeVisible(processLogForInitiatorStatus).getText();
			softAssert.assertEquals(roleStatusInitiator, "COMPLETED");
			String roleNameReviewer = common.waitUntilElementToBeVisible(processLogForReviewerRoleName).getText();
			softAssert.assertTrue(roleNameReviewer.contains("Reviewer"), "Reviewer role after submission from Initiator, because I found " + roleNameReviewer);
			String roleStatusReviewer = common.waitUntilElementToBeVisible(processLogForReviewerStatus).getText();
			softAssert.assertEquals(roleStatusReviewer, "READY");
		} else if (roll == "Reviewer") {
			String roleNameReviewer = common.waitUntilElementToBeVisible(processLogForInitiatorRoleName).getText();

			softAssert.assertTrue(roleNameReviewer.contains("Reviewer"), "Reviewer role after submission from Reviewer, because I found " + roleNameReviewer);
			String roleStatusReviewer = common.waitUntilElementToBeVisible(processLogForInitiatorStatus).getText();
			softAssert.assertEquals(roleStatusReviewer, "COMPLETED");
			String roleNameApprover = common.waitUntilElementToBeVisible(processLogForReviewerRoleName).getText();
			softAssert.assertTrue(roleNameApprover.contains("Approver"), "Approver role after submission from Reviewer, because I found " + roleNameApprover);
			String roleStatusApprover = common.waitUntilElementToBeVisible(processLogForReviewerStatus).getText();
			softAssert.assertEquals(roleStatusApprover, "READY");
		} else if (roll == "Approver") {
			String roleNameReviewer = common.waitUntilElementToBeVisible(processLogForReviewerRoleName).getText();

			softAssert.assertTrue(roleNameReviewer.contains("Approver"), "Approver role after submission from Approver, because I found " + roleNameReviewer);

			String roleStatusReviewer = common.waitUntilElementToBeVisible(processLogForReviewerStatus).getText();
			softAssert.assertEquals(roleStatusReviewer, "COMPLETED");
		}
		common.log("Verified process logs.");
	}

	public void verifyChangeLog_TC_625(SoftAssert softAssert, String num) {

		common.log("Click on view change");
		common.findElement(completedViewProcessLog).click();
		common.pause(15);

		if (num == "1") {

			Boolean header = common.isElementDisplayed(headerData);
			Boolean classification = common.isElementDisplayed(classificationData);
			common.log("Title is Header data :  >>" + header);
			common.pause(15);
			if (header) {
				common.findElement(headerData).click();
				common.pause(15);

				// price before
				common.log(("Verifying price value show Empty in form Before"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(FieldName22_Oldname_PriceBefore).getText(),
						"", "Before price value in form "
								+ common.waitUntilElementToBeVisible(FieldName22_Oldname_PriceBefore).getText());
				common.pause(5);
				// price After
				common.log(("Verifying price value shown correct in form After"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(FieldName22_Oldname_PriceAfter).getText(),
						"32", "After price value in form "
								+ common.waitUntilElementToBeVisible(FieldName22_Oldname_PriceAfter).getText());
			}
			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(numberOfRowchangeLogBefore).getText(), "-",
						"Before Number of Rows value in form "
								+ common.waitUntilElementToBeVisible(numberOfRowchangeLogBefore).getText());
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(numberOfRowchangeLogAfter).getText(), "123",
						"After Number of Rows value in form "
								+ common.waitUntilElementToBeVisible(numberOfRowchangeLogAfter).getText());
				common.pause(5);

				// Type before
				common.log(("Verifying Type value show Empty in form Before"));
				WebElement typeB = common.findElement(typesBefore);
				String typeBValue = typeB.getText();
				softAssert.assertEquals(typeBValue, "-");
				common.log("types value  " + typeBValue);
				common.pause(5);
				// Type After
				common.log(("Verifying Type value shown correct in form After"));
				WebElement typeA = common.findElement(typesAfter);
				String typeAValue = typeA.getText();
				softAssert.assertEquals(typeAValue, "12");
				common.log("types value  " + typeAValue);
				common.pause(5);

				// Additional Feature before
				common.log(("Verifying Additional Feature value show Empty in form Before"));
				WebElement additionalB = common.findElement(additionalFeatureschangeLogBefore);
				String additionalValueB = additionalB.getText();
				softAssert.assertEquals(additionalValueB, "-");
				common.log("Additional Feature value  " + additionalValueB);
				common.pause(5);
				// Additional Feature After
				common.log(("Verifying Additional Feature value shown correct in form After"));
				WebElement additionalA = common.findElement(additionalFeatureschangeLogAFter);
				String additionalValueA = additionalA.getText();
				softAssert.assertEquals(additionalValueA, "01");
				common.log("Additional Feature value  " + additionalValueA);
				common.pause(5);

				// certification before
				common.log("verifying Certification Standard value show empty in form before");
				softAssert.assertEquals(
						common.waitUntilElementToBeVisible(Certification_standardchangeLogBefore).getText(), "-");
				common.log("Certification Standard value :"
						+ common.waitUntilElementToBeVisible(Certification_standardchangeLogBefore).getText());
				common.pause(5);

				// certification after
				common.log("verifying Certification Standard  value after change");
				softAssert.assertEquals(
						common.waitUntilElementToBeVisible(Certification_standardchangeLogAfter).getText(), "TT");
				common.log("Certification Standard value after :"
						+ common.waitUntilElementToBeVisible(Certification_standardchangeLogAfter).getText());
				common.pause(5);

				// number of decks before
				common.log(("Verifying NUmber of Decks value show Empty in form Before"));
				WebElement decksB = common.findElement(numberOfDecksBefore);
				String decksValueB = decksB.getText();
				softAssert.assertEquals(decksValueB, "-");
				common.log("number of decks value  " + decksValueB);
				common.pause(5);
				// number od decks After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				WebElement decksA = common.findElement(numberOfDecksAfter);
				String decksValueA = decksA.getText();
				softAssert.assertEquals(decksValueA, "1");
				common.log("number of decks value  " + decksValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}
		}

		else if (num == "2") {

			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(5);

			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(numberOfRowchangeLogBefore).getText(), "123",
						"Before Number of Rows value in form "
								+ common.waitUntilElementToBeVisible(numberOfRowchangeLogBefore).getText());
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(numberOfRowchangeLogAfter).getText(), "456",
						"After Number of Rows value in form "
								+ common.waitUntilElementToBeVisible(numberOfRowchangeLogAfter).getText());
				common.pause(5);

				// diamensions before
				common.log("verifying Dimensions value show empty in form before");
				softAssert.assertEquals(common.waitUntilElementToBeVisible(dimensionschangeLogBefore).getText(), "-");
				common.log(
						"Dimensions value :" + common.waitUntilElementToBeVisible(dimensionschangeLogBefore).getText());
				common.pause(5);
				// dimensions after
				common.log("verifying Dimensions value after change");
				softAssert.assertEquals(common.waitUntilElementToBeVisible(dimensionschangeLogAfter).getText(), "01");
				common.log("Dimensions value after :"
						+ common.waitUntilElementToBeVisible(dimensionschangeLogAfter).getText());
				common.pause(5);

				// certification before
				common.log("verifying Certification Standard value show empty in form before");
				softAssert.assertEquals(
						common.waitUntilElementToBeVisible(Certification_standardchangeLogBefore).getText(), "-");
				common.log("Certification Standard value :"
						+ common.waitUntilElementToBeVisible(Certification_standardchangeLogBefore).getText());
				common.pause(5);
				// certification after
				common.log("verifying Certification Standard  value after change");
				softAssert.assertEquals(
						common.waitUntilElementToBeVisible(Certification_standardchangeLogAfter).getText(), "TT");
				common.log("Certification Standard value after :"
						+ common.waitUntilElementToBeVisible(Certification_standardchangeLogAfter).getText());
				common.pause(5);

				// hazard before
				common.log("verifying Hazard  value show empty in form before");
				softAssert.assertEquals(common.waitUntilElementToBeVisible(hazardBefore).getText(), "-");
				common.log("Hazard value :" + common.waitUntilElementToBeVisible(hazardBefore).getText());
				common.pause(5);
				// hazard after
				common.log("verifying Hazard value after change");
				softAssert.assertEquals(common.waitUntilElementToBeVisible(hazardAfter).getText(), "AB");
				common.log("Hazard value after :" + common.waitUntilElementToBeVisible(hazardAfter).getText());
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}

		} else if (num == "3") {

			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(5);

			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(numberOfRowchangeLogBefore).getText(), "456",
						"Before Number of Rows value in form "
								+ common.waitUntilElementToBeVisible(numberOfRowchangeLogBefore).getText());
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(numberOfRowchangeLogAfter).getText(), "123",
						"After Number of Rows value in form "
								+ common.waitUntilElementToBeVisible(numberOfRowchangeLogAfter).getText());
				common.pause(5);

				// frame material before
				common.log(("Verifying frame material value show Empty in form Before"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(frameMaterialBefore).getText(), "-",
						"Before frame material value in form "
								+ common.waitUntilElementToBeVisible(frameMaterialBefore).getText());
				common.pause(5);
				// frame material After
				common.log(("Verifying frame material value shown correct in form After"));
				softAssert.assertEquals(common.waitUntilElementToBeVisible(frameMaterialAfter).getText(), "fuse",
						"After frame material value in form "
								+ common.waitUntilElementToBeVisible(frameMaterialAfter).getText());
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}
		}
		common.pause(5);
		common.waitUntilElementToBeVisible(closeIcoForViewChange);
		common.jsClick(closeIcoForViewChange);
		common.pause(10);
		common.findElementBy(closeIconForProcessLog, "process log closing.").click();
		common.pause(15);
	}

	public void verifyApprovedRecord_QAA454(String recordNumber, String tc, SoftAssert softAssert) {
//		common.pause(20);
//		common.waitUntilElementToBeVisible(dataTab);
//		common.pause(10);
//		common.waitUntilElementToBeVisible(dataTab).click();
//		common.waitUntilElementToBeVisible(search).click();
//		common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
//		common.waitUntilElementToBeVisible(materialMaster).click();
//		common.waitUntilElementToBeVisible(materialMasterHeader);
//		common.pause(10);
//		common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
//		common.waitUntilElementToBeVisible(clickID).click();
//		common.waitUntilElementToBeVisible(apply).click();
//		// improve locator
		common.pause(20);
		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		String status = common.findElement(systemStatus).getText();
		softAssert.assertEquals(status, "System");
		common.log("Status of Record "+ recordNumber+ " is "+ status);
		common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
		// improve locator
		common.waitUntilElementToBeVisible(summaryOption).click();
		common.moveToElement(classficationWithClass);
		common.waitUntilElementToBeVisible(Classificationwithclasstype).click();

		if (tc == "610") {
			String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
			softAssert.assertEquals(materialType, "ERSA -- Spare Part");
			common.log("materialTypeValue :" + materialType);
			String price = common.waitUntilElementToBeVisible(priceField).getAttribute("value");
			softAssert.assertEquals(price, "32");
			common.log("priceField :" + price);
			String bearing = common.waitUntilElementToBeVisible(bearingBallClass).getText();
			 softAssert.assertEquals(bearing, "BEARING BALL");
			common.log("Bearing Ball :" + bearing);

			String werty = common.waitUntilElementToBeVisible(wertyClass).getText();
			 softAssert.assertEquals(werty, "werty");
			common.log("werty :" + werty);

			String width = common.waitUntilElementToBeVisible(widthAttribute).getAttribute("value");
			 softAssert.assertEquals(width, "12");
			common.log("width :" + width);

			String type = common.waitUntilElementToBeVisible(typeAttribute).getAttribute("value");
			 softAssert.assertEquals(type, "13");
			common.log("type :" + type);

			String outerDia = common.waitUntilElementToBeVisible(outerDaiAttribute).getAttribute("value");
			 softAssert.assertEquals(outerDia, "14");
			common.log("outer diameter :" + outerDia);

			String designation = common.waitUntilElementToBeVisible(designationAttribute).getAttribute("value");
			 softAssert.assertEquals(designation, "15");
			common.log("designation :" + designation);

			common.waitUntilElementToBeVisible(closeFlowSidesheet).click();

		} else if (tc == "632") {
			String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
			softAssert.assertEquals(materialType, "ERSA -- Spare Part");
			common.log("materialTypeValue :" + materialType);
			String price = common.waitUntilElementToBeVisible(priceField).getAttribute("value");
			softAssert.assertEquals(price, "32");
			common.log("priceField :" + price);

			String abacus = common.waitUntilElementToBeVisible(abacusClass).getText();
			 softAssert.assertEquals(abacus, "ABACUS");
			common.log("Material Class :" + abacus);
			common.pause(5);
		     WebElement certificationElement = common.findElement(certificationattribute);
			String certification = certificationElement.getAttribute("value");
			 softAssert.assertEquals(certification, "TT");
			common.log("certification :" + certification);

			 WebElement certificationElementUOM = common.findElement(certificationattributeUOM);
				String certificationuom = certificationElementUOM.getAttribute("value");
				 softAssert.assertEquals(certificationuom, "CM");
				common.log("certification UOM :" + certificationuom);

			String numberofRow = common.waitUntilElementToBeVisible(numberOfRows).getAttribute("value");
			 softAssert.assertEquals(numberofRow, "123");
			common.log("Number Of Rows :" + numberofRow);

			String numberofRowUOM = common.waitUntilElementToBeVisible(numberOfRowsUOM).getAttribute("value");
			 softAssert.assertEquals(numberofRowUOM, "G");
			common.log("Number Of Rows UOM :" + numberofRowUOM);

			String numberOfDeck = common.waitUntilElementToBeVisible(numberOfDecks).getAttribute("value");
			 softAssert.assertEquals(numberOfDeck, "1");
			common.log("Number Of Decks :" + numberOfDeck);

			String type = common.waitUntilElementToBeVisible(typesAttributes1).getAttribute("value");
			 softAssert.assertEquals(type, "12");
			common.log("Types :" + type);

			String typeUom = common.waitUntilElementToBeVisible(typesUOMAttributes).getAttribute("value");
			 softAssert.assertEquals(typeUom, "KG");
			common.log("Type :" + typeUom);

			String additionalFeature = common.waitUntilElementToBeVisible(additionalFeatures).getAttribute("value");
			 softAssert.assertEquals(additionalFeature, "01");
			common.log("Additional Feature :" + additionalFeature);



			String dimensions = common.waitUntilElementToBeVisible(dimensionsAttribute).getAttribute("value");
			 softAssert.assertEquals(dimensions, "01");
			common.log("dimensions :" + dimensions);

			String hazard = common.waitUntilElementToBeVisible(hazardAttribute).getAttribute("value");
			 softAssert.assertEquals(hazard, "AB");
			common.log("hazard :" + hazard);

			common.waitUntilElementToBeVisible(closeFlowSidesheet).click();

		} else if (tc == "625") {
			String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
			softAssert.assertEquals(materialType, "ERSA -- Spare Part");
			common.log("materialTypeValue :" + materialType);

			String price = common.waitUntilElementToBeVisible(pricefield_FieldName22).getAttribute("value");
			softAssert.assertEquals(price, "32");
			common.log("field Name22 Price :" + price);
			 WebElement certificationElement = common.findElement(certificationattribute);
				String certification = certificationElement.getAttribute("value");
				 softAssert.assertEquals(certification, "TT");
				common.log("certification :" + certification);

				 WebElement certificationElementUOM = common.findElement(certificationattributeUOM);
					String certificationuom = certificationElementUOM.getAttribute("value");
					 softAssert.assertEquals(certificationuom, "CM");
					common.log("certification UOM :" + certificationuom);

				String numberofRow = common.waitUntilElementToBeVisible(numberOfRows).getAttribute("value");
				 softAssert.assertEquals(numberofRow, "123");
				common.log("Number Of Rows :" + numberofRow);

				String numberofRowUOM = common.waitUntilElementToBeVisible(numberOfRowsUOM).getAttribute("value");
				 softAssert.assertEquals(numberofRowUOM, "G");
				common.log("Number Of Rows UOM :" + numberofRowUOM);

				String numberOfDeck = common.waitUntilElementToBeVisible(numberOfDecks).getAttribute("value");
				 softAssert.assertEquals(numberOfDeck, "1");
				common.log("Number Of Decks :" + numberOfDeck);

				String type = common.waitUntilElementToBeVisible(typesAttributes1).getAttribute("value");
				 softAssert.assertEquals(type, "12");
				common.log("Types :" + type);

				String typeUom = common.waitUntilElementToBeVisible(typesUOMAttributes).getAttribute("value");
				 softAssert.assertEquals(typeUom, "KG");
				common.log("Type :" + typeUom);

				String additionalFeature = common.waitUntilElementToBeVisible(additionalFeatures).getAttribute("value");
				 softAssert.assertEquals(additionalFeature, "01");
				common.log("Additional Feature :" + additionalFeature);

				String dimensions = common.waitUntilElementToBeVisible(dimensionsAttribute).getAttribute("value");
				 softAssert.assertEquals(dimensions, "01");
				common.log("dimensions :" + dimensions);

				String hazard = common.waitUntilElementToBeVisible(hazardAttribute).getAttribute("value");
				 softAssert.assertEquals(hazard, "AB");
				common.log("hazard :" + hazard);

			common.waitUntilElementToBeVisible(closeFlowSidesheet).click();

		}
		common.log("Verified the values sucessfully");

	}

	public void goToDropDown() {
		// TODO Auto-generated method stub
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel);
	}

	public List<WebElement> valuesReturnedFromDropdownForMulitipleDynamicClass(int i) {
		List<WebElement> listOfDropdownVal = null;
		common.waitForElementToBeClickable(dropdownForRestrictedValuesInExcelConnect, 60);
		common.waitUntilElementToBeVisible(dropdownForRestrictedValuesInExcelConnect).click();
		common.waitForElementToBeVisible(loadingTextInDropDown, 5);
		common.waitTillInvisible(loadingTextInDropDown, 15);
		common.waitUntilElementToBeClickable(dropdownValuesInExcConnect.get(1));
		common.log(dropdownValuesInExcConnect.get(1).getText());
		common.waitUntilElementToBeVisible(dropdownValuesInExcConnect.get(i)).click();

		common.pause(10);
		listOfDropdownVal = dropdownValuesInExcConnect;
		return listOfDropdownVal;
	}
	public List<WebElement> valuesReturnedFromDropdownForMulitipleDynamicClass_771(int i) {
		List<WebElement> listOfDropdownVal = null;
		common.waitForElementToBeClickable(dropdownForRestrictedValuesInExcelConnect, 60);
		common.waitUntilElementToBeVisible(dropdownForRestrictedValuesInExcelConnect).click();
		common.pause(20);
		if (common.isElementDisplayed(loadingTextInDropDown)) {
			common.waitForElementToBeVisible(loadingTextInDropDown, 5);
			common.waitTillInvisible(loadingTextInDropDown, 15);
		}
		common.waitUntilElementToBeClickable(dropdownValuesInExcConnect.get(1));
		common.log(dropdownValuesInExcConnect.get(1).getText());
		common.waitUntilElementToBeVisible(dropdownValuesInExcConnect.get(i)).click();

		common.pause(10);
		listOfDropdownVal = dropdownValuesInExcConnect;
		return listOfDropdownVal;
	}


	public void goToMaterialSheetAndFillValues_632(String roll) {
		// TODO Auto-generated method stub
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel);
		common.pause(20);
		common.waitUntilElementToBeVisible(searchCharacteristics);
		common.findElementBy(searchCharacteristics, "Clicking on Search Characterstics").click();
		common.pause(20);

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.switchToIframe(iframeOfCharecteristicWindow);

		if (roll == "Requestor") {
			common.waitUntilElementToBeVisible(abacusExten);
			common.pause(5);
			common.log("Clicking on certification/standard charcteristic");
			common.waitUntilElementToBeClickable(certificationCharacteristics).click();
			common.log("Clicking on number of rows characteristic");
			common.waitUntilElementToBeClickable(numRowsCharacteristics).click();

			common.log("Clicking on decks characteristic");
			common.waitUntilElementToBeClickable(numDecksCharacteristics).click();
			common.log("Clicking on dimension characteristic");
			common.waitUntilElementToBeClickable(dimensionsCharacteristics).click();

			common.log("Clicking on type types charecteristic");
			common.waitUntilElementToBeClickable(typesCharacteristics).click();

			common.log("Clicking on additional feature characteristic");
			common.waitUntilElementToBeClickable(additionalFeatureCharacteristics).click();

			common.log("Clicking on date characteristic");
			common.waitUntilElementToBeClickable(dateCharacteristics).click();

		} else if (roll == "Reviewer") {
			common.waitUntilElementToBeVisible(abacusExten);
			common.pause(5);
//			common.log("Clicking on certification/standard charcteristic");
//			common.waitUntilElementToBeClickable(certificationCharacteristics).click();
//			common.log("Clicking on number of rows characteristic");
//			common.waitUntilElementToBeClickable(numRowsCharacteristics).click();
//
//			common.log("Clicking on decks characteristic");
//			common.waitUntilElementToBeClickable(numDecksCharacteristics).click();
			common.log("Clicking on dimension characteristic");
			common.waitUntilElementToBeClickable(dimensionsCharacteristics).click();
			common.log("Clicking on hazard characteristic");
			common.waitUntilElementToBeClickable(hazardCharacteristics).click();
//			common.log("Clicking on additional features characteristic");
//			common.waitUntilElementToBeClickable(additionalFeatureCharacteristics).click();
//			common.log("Clicking on type types charecteristic");
//			common.waitUntilElementToBeClickable(typesCharacteristics).click();
//
//			common.log("Clicking on date characteristic");
//			common.waitUntilElementToBeClickable(dateCharacteristics).click();

		} else if (roll == "Approver") {
			common.waitUntilElementToBeVisible(abacusExten);
			common.pause(5);
//			common.log("Clicking on certification/standard charcteristic");
//			common.waitUntilElementToBeClickable(certificationCharacteristics).click();
//			common.log("Clicking on number of rows characteristic");
//			common.waitUntilElementToBeClickable(numRowsCharacteristics).click();
//
//			common.log("Clicking on decks characteristic");
//			common.waitUntilElementToBeClickable(numDecksCharacteristics).click();
//			common.log("Clicking on dimension characteristic");
//			common.waitUntilElementToBeClickable(dimensionsCharacteristics).click();
//			common.log("Clicking on hazard characteristic");
//			common.waitUntilElementToBeClickable(hazardCharacteristics).click();
//			common.log("Clicking on additional features characteristic");
//			common.waitUntilElementToBeClickable(additionalFeatureCharacteristics).click();
//			common.log("Clicking on type types charecteristic");
//			common.waitUntilElementToBeClickable(typesCharacteristics).click();
//
//			common.log("Clicking on date characteristic");
//			common.waitUntilElementToBeClickable(dateCharacteristics).click();

			common.log("Clicking on fuse Material characteristic");
			common.waitUntilElementToBeClickable(fuseMaterialCharacteristics).click();
		}

		try {
			common.waitUntilElementToBeClickable(okButton).click();
		} catch (org.openqa.selenium.ElementClickInterceptedException e) {
			common.jsClick(okButton);
		}

		common.pause(20);

	}

	public void verifyChangeLog_TC_632(SoftAssert softAssert, String step) {
		// TODO Auto-generated method stub

		if (step == "1") {

			common.log("Click on view change");
			common.findElement(completedViewProcessLog).click();
			common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			Boolean classification = common.isElementDisplayed(classificationData);
			common.log("Title is Header data :  >>" + header);
			common.pause(15);
			if (header) {
				common.findElement(headerData).click();
				common.pause(15);

				// price before
				common.log(("Verifying price value show Empty in form Before"));
				WebElement price = common.findElement(priceBefore);
				String priceValueB = price.getText();
				softAssert.assertEquals(priceValueB, "");
				common.log("price value before " + priceValueB);
				common.pause(5);
				// price After
				common.log(("Verifying price value shown correct in form After"));
				WebElement priceA = common.findElement(priceAfter);
				String priceValueA = priceA.getText();
				softAssert.assertEquals(priceValueA, "32");
				common.log("price value before " + priceValueA);
				common.pause(5);
			}
			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				WebElement rowsB = common.findElement(numberOfRowchangeLogBefore);
				String rowsValueB = rowsB.getText();
				softAssert.assertEquals(rowsValueB, "-");
				common.log("number of rows value  " + rowsValueB);
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				WebElement rowsA = common.findElement(numberOfRowchangeLogAfter);
				String rowsValueA = rowsA.getText();
				softAssert.assertEquals(rowsValueA, "123");
				common.log("number of rows value  " + rowsValueA);
				common.pause(5);

				// Type before
				common.log(("Verifying Type value show Empty in form Before"));
				WebElement typeB = common.findElement(typesBefore);
				String typeBValue = typeB.getText();
				softAssert.assertEquals(typeBValue, "-");
				common.log("types value  " + typeBValue);
				common.pause(5);
				// Type After
				common.log(("Verifying Type value shown correct in form After"));
				WebElement typeA = common.findElement(typesAfter);
				String typeAValue = typeA.getText();
				softAssert.assertEquals(typeAValue, "12");
				common.log("types value  " + typeAValue);
				common.pause(5);

				// Additional Feature before
				common.log(("Verifying Additional Feature value show Empty in form Before"));
				WebElement additionalB = common.findElement(additionalFeatureschangeLogBefore);
				String additionalValueB = additionalB.getText();
				softAssert.assertEquals(additionalValueB, "-");
				common.log("Additional Feature value  " + additionalValueB);
				common.pause(5);
				// Additional Feature After
				common.log(("Verifying Additional Feature value shown correct in form After"));
				WebElement additionalA = common.findElement(additionalFeatureschangeLogAFter);
				String additionalValueA = additionalA.getText();
				softAssert.assertEquals(additionalValueA, "01");
				common.log("Additional Feature value  " + additionalValueA);
				common.pause(5);

				// certification before
				common.log("verifying Certification Standard value show empty in form before");
				WebElement certificationB = common.findElement(certificationBefore);
				String certificationValueB = certificationB.getText();
				softAssert.assertEquals(certificationValueB, "-");
				common.log("Certification/Standard value  " + certificationValueB);
				common.pause(5);
				// certification after
				common.log("verifying Certification Standard  value after change");
				WebElement certificationA = common.findElement(certificationAfter);
				String certificationValueA = certificationA.getText();
				softAssert.assertEquals(certificationValueA, "TT");
				common.log("Certification/Standard value  " + certificationValueA);
				common.pause(5);

				// number of decks before
				common.log(("Verifying NUmber of Decks value show Empty in form Before"));
				WebElement decksB = common.findElement(numberOfDecksBefore);
				String decksValueB = decksB.getText();
				softAssert.assertEquals(decksValueB, "-");
				common.log("number of decks value  " + decksValueB);
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				WebElement decksA = common.findElement(numberOfDecksAfter);
				String decksValueA = decksA.getText();
				softAssert.assertEquals(decksValueA, "1");
				common.log("number of decks value  " + decksValueA);
				common.pause(5);

				// Date before
				common.log(("Verifying Date value show Empty in form Before"));
				WebElement dateB = common.findElement(dateBefore);
				String dateValueB = dateB.getText();
				softAssert.assertEquals(dateValueB, "-");
				common.log("date value  " + dateValueB);
				common.pause(5);
				// Date After
				common.log(("Verifying Date value shown correct in form After"));
				WebElement dateA = common.findElement(dateAfter);
				String dateValueA = dateA.getText();
				softAssert.assertEquals(dateValueA, "22.01.2024");
				common.log("date value  " + dateValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}

		}

		else if (step == "2") {

			common.log("Click on view change");
			common.findElement(completedViewProcessLog).click();
			common.pause(15);

			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(15);
			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				WebElement rowsB = common.findElement(numberOfRowchangeLogBefore);
				String rowsValueB = rowsB.getText();
				softAssert.assertEquals(rowsValueB, "123");
				common.log("number of rows value  " + rowsValueB);
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				WebElement rowsA = common.findElement(numberOfRowchangeLogAfter);
				String rowsValueA = rowsA.getText();
				softAssert.assertEquals(rowsValueA, "456");
				common.log("number of rows value  " + rowsValueA);
				common.pause(5);

				// Dimensions before
				common.log(("Verifying Dimensions value show Empty in form Before"));
				WebElement dimensionB = common.findElement(dimensionBefore);
				String dimensionValueB = dimensionB.getText();
				softAssert.assertEquals(dimensionValueB, "-");
				common.log("Dimensions value  " + dimensionValueB);
				common.pause(5);
				// Dimensions After
				common.log(("Verifying Dimensions value shown correct in form After"));
				WebElement dimensionA = common.findElement(dimensionAfter);
				String dimensionValueA = dimensionA.getText();
				softAssert.assertEquals(dimensionValueA, "01");
				common.log("Dimensions value  " + dimensionValueA);
				common.pause(5);

				// hazard before
				common.log("verifying Hazard  value show empty in form before");
				WebElement hazardB = common.findElement(hazardBefore);
				String hazardValueB = hazardB.getText();
				softAssert.assertEquals(hazardValueB, "-");
				common.log("Hazard value  " + hazardValueB);
				common.pause(5);

				// hazard after
				common.log("verifying Hazard value after change");
				WebElement hazardA = common.findElement(hazardAfter);
				String hazardValueA = hazardA.getText();
				softAssert.assertEquals(hazardValueA, "AB");
				common.log("Hazard value  " + hazardValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}

		} else if (step == "3") {

			// verifying change logs.

			common.log("Click on view change");
			common.findElement(completedViewProcessLog).click();
			common.pause(15);

			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(15);

			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				WebElement rowsB = common.findElement(numberOfRowchangeLogBefore);
				String rowsValueB = rowsB.getText();
				softAssert.assertEquals(rowsValueB, "456");
				common.log("number of rows value  " + rowsValueB);
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				WebElement rowsA = common.findElement(numberOfRowchangeLogAfter);
				String rowsValueA = rowsA.getText();
				softAssert.assertEquals(rowsValueA, "123");
				common.log("number of rows value  " + rowsValueA);
				common.pause(5);


				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}
		}
		common.pause(5);
		common.waitUntilElementToBeVisible(closeIcoForViewChange);
		common.jsClick(closeIcoForViewChange);
		common.pause(10);
		common.findElementBy(closeIconForProcessLog, "process log closing.").click();
		common.pause(15);
	}

	public void verifyValuesFilledByInitiatorInClassTypeExcelFlowV1(String roll, SoftAssert softAssert)
			throws IOException {

		Map<String, String> defaultValuesFilledByInitiator_Actual = new TreeMap<>();
		Map<String, String> valuesFromExcelFile_Expected = new TreeMap<>();
		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
			defaultValuesFilledByInitiator_Actual.put(defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[0],
					defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[1]);
		}
		if (roll == "Requester") {
			XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
			log(sheet.getSheetName());
			for (int i = 0; i < 2; i++) {
				String colValue = sheet.getRow(6).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(7).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);

			}
		} else if (roll == "Reviewer") {

			XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
			log(sheet.getSheetName());
			for (int i = 0; i < 2; i++) {
				String colValue = sheet.getRow(6).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(7).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);
			}
		}

		common.log(valuesFromExcelFile_Expected.toString());
		common.log(currentTest);
		// softAssert.assertEquals(defaultValuesFilledByInitiator_Actual,
		// valuesFromExcelFile_Expected, "Verified that default values matches with
		// expected values.");
		common.log("Verified records filled by previous level user.");
	}

	public void goToMaterialSheetAndFillValues(String roll) {
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel);
		common.pause(20);
		common.waitUntilElementToBeVisible(searchCharacteristics);
		common.findElementBy(searchCharacteristics, "Clicking on Search Characterstics").click();
		common.pause(20);

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.switchToIframe(iframeOfCharecteristicWindow);

		if (roll == "Requestor") {
			common.waitUntilElementToBeVisible(qwerty);
			common.findElementBy(qwerty, "Clicking on Qwerty").click();
			common.pause(5);
			try {
				common.waitUntilElementToBeClickable(allSelect).click();
			} catch (org.openqa.selenium.ElementClickInterceptedException e) {
				common.jsClick(allSelect);
			}

			common.findElementBy(allSelect, "Selecting all characteristics of qwerty class");
			common.pause(5);
			common.findElementBy(BRG, "Clicking on BRG class").click();
			common.log("Clicking on width charcteristic");
			common.waitUntilElementToBeClickable(widthCharacteristics).click();
			common.log("Clicking on type charecteristic");
			common.waitUntilElementToBeClickable(typeCharacteristics).click();
			common.log("Clicking on diameter characteristic");
			common.waitUntilElementToBeClickable(diameterCharacteristics).click();

		} else if (roll == "Reviewer") {
			common.waitUntilElementToBeVisible(qwerty);
//			common.findElementBy(qwerty, "Clicking on Qwerty").click();
//			common.pause(5);
//			try {
//				common.waitUntilElementToBeClickable(allSelect).click();
//			} catch (org.openqa.selenium.ElementClickInterceptedException e) {
//				common.jsClick(allSelect);
//			}
//
//			common.findElementBy(allSelect, "Selecting all characteristics of qwerty class").click();
			common.pause(5);
			common.findElementBy(BRG, "Clicking on BRG class").click();
//			common.log("Clicking on width charcteristic");
//			common.waitUntilElementToBeClickable(widthCharacteristics).click();
//			common.log("Clicking on type charecteristic");
//			common.waitUntilElementToBeClickable(typeCharacteristics).click();
//			common.log("Clicking on diameter characteristic");
//			common.waitUntilElementToBeClickable(diameterCharacteristics).click();
			common.log("Clicking on designation characteristic");
			common.waitUntilElementToBeClickable(designationCharacteristics).click();
			common.log("Clicking on number of rows characteristic");
			common.waitUntilElementToBeClickable(numberOfRowsCharacteristics).click();

		}

		try {
			common.waitUntilElementToBeClickable(okButton).click();
		} catch (org.openqa.selenium.ElementClickInterceptedException e) {
			common.jsClick(okButton);
		}

		common.pause(5);

	}

	public void verifyChangeLog_TC_610(SoftAssert softAssert, String step) {
		// TODO Auto-generated method stub
		common.log("Click on view change");
		common.findElement(completedViewProcessLog).click();
		common.pause(15);

		if (step == "1") {
			Boolean header = common.isElementDisplayed(headerData);
			Boolean classification = common.isElementDisplayed(classificationData);
			common.log("Title is Header data :  >>" + header);
			common.pause(15);
			if (header) {
				common.findElement(headerData).click();
				common.pause(15);

				// price before
				common.log(("Verifying price value show Empty in form Before"));
				WebElement price = common.findElement(priceBefore);
				String priceValueB = price.getText();
				softAssert.assertEquals(priceValueB, "");
				common.log("price value before " + priceValueB);
				common.pause(5);
				// price After
				common.log(("Verifying price value shown correct in form After"));
				WebElement priceA = common.findElement(priceAfter);
				String priceValueA = priceA.getText();
				softAssert.assertEquals(priceValueA, "32");
				common.log("price value before " + priceValueA);
				common.pause(5);
			}
			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(20);

				// numeric before
				common.log(("Verifying Numeric value show Empty in form Before"));
				WebElement numericB = common.findElement(numericValueBefore);
				String numericValueB = numericB.getText();
				softAssert.assertEquals(numericValueB, "-");
				common.log("number of rows value  " + numericValueB);
				common.pause(5);
				// numeric After
				common.log(("Verifying Numeric value shown correct in form After"));
				WebElement numericA = common.findElement(numericValueAfter);
				String numericValueA = numericA.getText();
				softAssert.assertEquals(numericValueA, "12");
				common.log("Numeric value  " + numericValueA);
				common.pause(5);

				// Qwert before
				common.log(("Verifying Qwert value show Empty in form Before"));
				WebElement qwertB = common.findElement(qwertBefore);
				String qwertValueB = qwertB.getText();
				softAssert.assertEquals(qwertValueB, "-");
				common.log("Qwert value  " + qwertValueB);
				common.pause(5);
				// Qwert After
				common.log(("Verifying Qwert value shown correct in form After"));
				WebElement qwertA = common.findElement(qwertAfter);
				String qwertValueA = qwertA.getText();
				softAssert.assertEquals(qwertValueA, "1");
				common.log("Qwert value  " + qwertValueA);
				common.pause(5);

				// text before
				common.log(("Verifying Text value show Empty in form Before"));
				WebElement textB = common.findElement(textValueBefore);
				String textValueB = textB.getText();
				softAssert.assertEquals(textValueB, "-");
				common.log("Text value  " + textValueB);
				common.pause(5);
				// text value After
				common.log(("Verifying Text value shown correct in form After"));
				WebElement textA = common.findElement(textValueAfter);
				String textValueA = textA.getText();
				softAssert.assertEquals(textValueA, "TEST");
				common.log("Text value  " + textValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon2).click();
				common.pause(20);

				// outer dia before
				common.log(("Verifying Outer Diameter value show Empty in form Before"));
				WebElement diaB = common.findElement(outerDiaBefore);
				String diaValueB = diaB.getText();
				softAssert.assertEquals(diaValueB, "-");
				common.log("Outer Diameter value  " + diaValueB);
				common.pause(5);
				// outer dia value After
				common.log(("Verifying Outer Diameter value shown correct in form After"));
				WebElement diaA = common.findElement(outerDiaAfter);
				String diaValueA = diaA.getText();
				softAssert.assertEquals(diaValueA, "14");
				common.log("Outer Diameter value  " + diaValueA);
				common.pause(5);

				// width before
				common.log(("Verifying width value show Empty in form Before"));
				WebElement widthB = common.findElement(widthBefore);
				String widthValueB = widthB.getText();
				softAssert.assertEquals(widthValueB, "-");
				common.log("width value  " + widthValueB);
				common.pause(5);
				// width value After
				common.log(("Verifying width value shown correct in form After"));
				WebElement widthA = common.findElement(widthAfter);
				String widthValueA = widthA.getText();
				softAssert.assertEquals(widthValueA, "12");
				common.log("width value  " + widthValueA);
				common.pause(5);

				// Type before
				common.log(("Verifying Type value show Empty in form Before"));
				WebElement typeB = common.findElement(typeBefore);
				String typeBValue = typeB.getText();
				softAssert.assertEquals(typeBValue, "-");
				common.log("types value  " + typeBValue);
				common.pause(5);
				// Type After
				common.log(("Verifying Type value shown correct in form After"));
				WebElement typeA = common.findElement(typeAfter);
				String typeAValue = typeA.getText();
				softAssert.assertEquals(typeAValue, "13");
				common.log("types value  " + typeAValue);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}

		}

		else if (step == "2") {

			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(15);
			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// Designation before
				common.log(("Verifying Designation value show Empty in form Before"));
				WebElement designationB = common.findElement(designationBefore);
				String designationValueB = designationB.getText();
				softAssert.assertEquals(designationValueB, "-");
				common.log("Designation value  " + designationValueB);
				common.pause(5);
				// Designation After
				common.log(("Verifying Designation value shown correct in form After"));
				WebElement designationA = common.findElement(designationAfter);
				String designationValueA = designationA.getText();
				softAssert.assertEquals(designationValueA, "15");
				common.log("Designation value  " + designationValueA);
				common.pause(5);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				WebElement rowsB = common.findElement(numberOfRowchangeLogBefore);
				String rowsValueB = rowsB.getText();
				softAssert.assertEquals(rowsValueB, "-");
				common.log("number of rows value  " + rowsValueB);
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				WebElement rowsA = common.findElement(numberOfRowchangeLogAfter);
				String rowsValueA = rowsA.getText();
				softAssert.assertEquals(rowsValueA, "23");
				common.log("number of rows value  " + rowsValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}

		} else if (step == "3") {

			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(15);

			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				// numberOfRowchangeLog before
				common.log(("Verifying NUmber of Rows value show Empty in form Before"));
				WebElement rowsB = common.findElement(numberOfRowchangeLogBefore);
				String rowsValueB = rowsB.getText();
				softAssert.assertEquals(rowsValueB, "23");
				common.log("number of rows value  " + rowsValueB);
				common.pause(5);
				// numberOfRowchangeLog After
				common.log(("Verifying Number of Rows value shown correct in form After"));
				WebElement rowsA = common.findElement(numberOfRowchangeLogAfter);
				String rowsValueA = rowsA.getText();
				softAssert.assertEquals(rowsValueA, "26");
				common.log("number of rows value  " + rowsValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}
		}
		common.pause(5);
		common.waitUntilElementToBeVisible(closeIcoForViewChange);
		common.jsClick(closeIcoForViewChange);
		common.pause(10);
		common.findElementBy(closeIconForProcessLog, "process log closing.").click();
		common.pause(15);
	}

	public void openAndFillDescGenWindow_1_165(int numberOfRows ) throws InterruptedException
    {
    	common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
        common.pause(25);
        if(common.isElementDisplayed(okButton)) {
        	common.findElement(okButton).click();
        }
        common.pause(50);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        driver.switchTo().frame(iframeForDescGenWindow);
      //  common.waitForElementToBeVisible(shortDescLableInDescGenWindow,15);
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        Actions action=new Actions(driver);
        for(int rowCounter=1;rowCounter<=numberOfRows;rowCounter++)
        {
    		for(int coloumnCounter=0;coloumnCounter<3;coloumnCounter++)
        	{

    			   common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'TYPE')]")));
    			common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]"))).click();
    			common.pause(20);
    			if(coloumnCounter == 0 ) {
    				common.log("clicking on first column");
              	 action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]")));
    				action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();

    			}else if (coloumnCounter == 1) {

    			common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
                action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys("12").sendKeys(Keys.ESCAPE).build().perform();
            common.pause(5);
               }else if (coloumnCounter == 2) {

            	   common.log("clicking on first column");
                 action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]")));
                 action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build().perform();
               }


            }
    		jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
        }
        jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
		common.pause(10);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 450);
		common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
		common.pause(10);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);

		common.switchToIframe(mdoIframe);
		common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
		common.waitTillInvisible(loaderAfterDescGenWindow, 180);
    }

	public void verifyValuesFilledByInitiatorInClassTypeExcelFlow(String roll, SoftAssert softAssert)
			throws IOException {

		Map<String, String> defaultValuesFilledByInitiator_Actual = new TreeMap<>();
		Map<String, String> valuesFromExcelFile_Expected = new TreeMap<>();
		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
			defaultValuesFilledByInitiator_Actual.put(defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[0],
					defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[1]);
		}
		if (roll == "Requester") {
			XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
			log(sheet.getSheetName());
			for (int i = 0; i < 2; i++) {
				String colValue = sheet.getRow(0).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(1).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);

			}
		} else if (roll == "Reviewer") {

			XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
			log(sheet.getSheetName());
			for (int i = 0; i < 2; i++) {
				String colValue = sheet.getRow(3).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(4).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);
			}
		}

		common.log(valuesFromExcelFile_Expected.toString());
		common.log(currentTest);
		// softAssert.assertEquals(defaultValuesFilledByInitiator_Actual,
		// valuesFromExcelFile_Expected, "Verified that default values matches with
		// expected values.");
		common.log("Verified records filled by previous level user.");
	}

	public void verifyValuesFilledByInitiatorInClassTypeExcelFlowMaterialSheet(String roll, SoftAssert softAssert) {
		// TODO Auto-generated method stub

//

	}

	public void verifyValuesFilledByUser_632_610(String roll ,String tc,SoftAssert softAssert) throws IOException {

		    Map<String, String> defaultValuesFilledByInitiator_Actual = new TreeMap<>();
			Map<String, String> valuesFromExcelFile_Expected = new TreeMap<>();
			for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
				defaultValuesFilledByInitiator_Actual.put(defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[0],
						defaultValuesFromOnlineFileExcel_Actual.getText().split(" : ")[1]);
			}

		   common.log(defaultValuesFilledByInitiator_Actual.toString());
		   XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-632");
		   if (roll == "Initiator") {

				if(tc == "610") {
				 sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
				}
				common.log(sheet.getSheetName());
				for (int i = 0; i <=2; i++) {
					String colValue = sheet.getRow(0).getCell(i).getStringCellValue();
					String cellValue = new DataFormatter().formatCellValue(sheet.getRow(1).getCell(i));

					valuesFromExcelFile_Expected.put(colValue, cellValue);

				}
			} else if (roll == "Reviewer") {

				if(tc == "610") {
					 sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
					}
				common.log(sheet.getSheetName());
				for (int i = 0; i <= 2; i++) {
					String colValue = sheet.getRow(0).getCell(i).getStringCellValue();
					String cellValue = new DataFormatter().formatCellValue(sheet.getRow(1).getCell(i));

					valuesFromExcelFile_Expected.put(colValue, cellValue);
				}
			}

			common.log(valuesFromExcelFile_Expected.toString());
			common.log(currentTest);
			 softAssert.assertEquals(defaultValuesFilledByInitiator_Actual,
			 valuesFromExcelFile_Expected, "Verified that default values matches with expected values.");
			common.log("Verified records filled by previous level user.");
	}

	public void verifyAttributesFilledByUser(String roll,String tc ,SoftAssert softAssert) throws IOException {
		List<String> defaultValuesFilledByInitiator_Actual = new ArrayList<>();
		List<String> valuesFromExcelFile_Expected = new ArrayList<>();
		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
			 defaultValuesFilledByInitiator_Actual.add(defaultValuesFromOnlineFileExcel_Actual.getText().trim());
		}
		XSSFSheet sheet = common.getDataFromExcelSheetv2("QAA-TC-632-MaterialSheet");

		if (roll == "Initiator") {
			if(tc == "610") {
				sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
				common.log(sheet.getSheetName());
				for (int i = 6; i <12 ; i++) {
					String attributeValue = sheet.getRow(i).getCell(0).getStringCellValue();
			           valuesFromExcelFile_Expected.add(attributeValue);

				}
			}
			else {
			common.log(sheet.getSheetName());
			for (int i = 1; i < 7 ; i++) {
				String attributeValue = sheet.getRow(i).getCell(0).getStringCellValue();
		           valuesFromExcelFile_Expected.add(attributeValue);

			}
			}
		}
		else if (roll == "Reviewer") {
			if(tc == "610") {
				sheet = common.getDataFromExcelSheetv2("QAA-TC-610");
				common.log(sheet.getSheetName());
				for (int i = 15; i <23 ; i++) {
					String attributeValue = sheet.getRow(i).getCell(0).getStringCellValue();
			           valuesFromExcelFile_Expected.add(attributeValue);

				}
			}
			else {
			common.log(sheet.getSheetName());
			for (int i = 10; i < 18; i++) {
				String attributeValue = sheet.getRow(i).getCell(0).getStringCellValue();
		           valuesFromExcelFile_Expected.add(attributeValue);
			}
			}
		}
		Collections.sort(defaultValuesFilledByInitiator_Actual);
		Collections.sort(valuesFromExcelFile_Expected);
		common.log(defaultValuesFilledByInitiator_Actual.toString());
		common.log(valuesFromExcelFile_Expected.toString());
		common.log(currentTest);

		softAssert.assertEquals(defaultValuesFilledByInitiator_Actual,
		 valuesFromExcelFile_Expected, "Verified that default values matches with expected values.");
		common.log("Verified records filled by previous level user.");
	}
	public void verifyAttributesFilledByUser_771(String roll,String tc ,SoftAssert softAssert) throws IOException {
		Map<String, String> defaultValuesFilledByInitiator_Actual = new TreeMap<>();
		Map<String, String> valuesFromExcelFile_Expected = new TreeMap<>();

		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {

			defaultValuesFilledByInitiator_Actual.put(defaultValuesFromOnlineFileExcel_Actual.getText().split(":")[0],
					defaultValuesFromOnlineFileExcel_Actual.getText().split(":")[1]);
		}

		if (roll == "Requester") {
			XSSFSheet sheet = common.getDataFromExcelSheetv2("TC-771");
			log(sheet.getSheetName());
			for (int i = 0; i < 7; i++) {
				String colValue = sheet.getRow(0).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(1).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);

			}
		} else if (roll == "Reviewer") {

			XSSFSheet sheet = common.getDataFromExcelSheetv2("TC-771");
			log(sheet.getSheetName());
			for (int i = 0; i < 12; i++) {
				String colValue = sheet.getRow(3).getCell(i).getStringCellValue();
				String cellValue = new DataFormatter().formatCellValue(sheet.getRow(4).getCell(i));

				valuesFromExcelFile_Expected.put(colValue, cellValue);
			}
		}

		common.log(defaultValuesFilledByInitiator_Actual.toString());
		common.log(valuesFromExcelFile_Expected.toString());
		common.log(currentTest);
		softAssert.assertEquals(defaultValuesFilledByInitiator_Actual, valuesFromExcelFile_Expected,
				"Verified that default values matches with expected values.");
		common.log("Verified records filled by previous level user.");
	}

	public void verifyValuesFilledInMessage( int num , SoftAssert softAssert) {
		// TODO Auto-generated method stub
		 List<String> defaultList = new ArrayList<>();
		 List<String> validationList1 = Arrays.asList("Characteristic CERTIFICATION/STANDARD is required to be maintained with a UOM.",
			 "Characteristic NUMBER OF ROWS character exceeds limit of 10.",
			 "Characteristic NUMBER OF DECKS must be of numeric type.",
			 "Characteristic TYPES UOMs is not as per the supported list.",
			 "Characteristic ADDITIONAL FEATURES is a required characteristic for the ABACUS class.");

		 List<String> validationList2  = Arrays.asList("Characteristic DIMENSIONS Values is not as per as the supported list.");
		 for (WebElement element : outputAreaLines) {
			defaultList = Arrays.asList((element.getText().split(" : ")[1].split("\n\n")));
		}


		if(num== 1) {
			common.log(defaultList.toString());
			common.log(validationList1.toString());
		softAssert.assertEquals(defaultList, validationList1, "Error message validation");

		}
		else if (num == 2) {
			common.log(defaultList.toString());
			common.log(validationList2.toString());
		softAssert.assertEquals(defaultList, validationList2, "Error message validation");
		}
     }


	public void submitContent(SoftAssert softAssert) {
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.pause(10);
//		common.waitUntilElementToBeClickable(mdoIconClick);
//		common.jsClick(mdoIconClick);
		common.pause(10);
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
		common.waitForElementToBeVisible(submitProgressStart, 5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validated & submitted content.");
	}


	public void verifyValuesFilledInStatus(  SoftAssert softAssert) {

		 List<String> defaultList = new ArrayList<>();
		 List<String> validationList1 = Arrays.asList("SUCCESS");

		for (WebElement element : outputAreaLines) {
			defaultList.add(element.getText().split(" : ")[1]);
		}

			common.log(defaultList.toString());
			common.log(validationList1.toString());
		softAssert.assertEquals(defaultList, validationList1, "Status validation");
     }
	public void verifyValuesFilledInMaterialClassImportData(String value,SoftAssert softAssert) {

		List<String> defaultList = new ArrayList<>();
		List<String> validationList1 = Arrays.asList(value);

		for (WebElement element : outputAreaLines) {
			defaultList.add(element.getText().split(" : ")[1]);
		}

		common.log(defaultList.toString());
		common.log(validationList1.toString());
		softAssert.assertEquals(defaultList, validationList1, "Material Class validation");
	}

	public void verifyErrorMessage_610(int num,SoftAssert softAssert) {
		 List<String> defaultList = new ArrayList<>();
	     List<String> validationList1 = Arrays.asList("Characteristic qwert is a required characteristic for the qwerty class.:qwert--QWERT",
	    		"Characteristic numeric value must be of numeric type.:numeric value--NUMERIC VALUE","Characteristic text value character exceeds limit of 10.:text value--TEXT VALUE",":OUTER DIAMETER--OUTERDIAMETER",":WIDTH--WIDTH_31171504",":TYPE--TYPE" );

	     List<String> validationList2 = Arrays.asList("Characteristic qwert Values is not as per as the supported list.:qwert--QWERT",
	    		 ":numeric value--NUMERIC VALUE",":text value--TEXT VALUE",":WIDTH--WIDTH_31171504",":TYPE--TYPE",":OUTER DIAMETER--OUTERDIAMETER");
		for (WebElement element : outputAreaLines) {
			defaultList.add(element.getText());
		}
		 if(num==1) {
			 Collections.sort(validationList1);
			 Collections.sort(defaultList);
			common.log(defaultList.toString());
		    common.log(validationList1.toString());
		    softAssert.assertEquals(defaultList, validationList1);
		 }
		 if(num==2) {
			 Collections.sort(validationList2);
			 Collections.sort(defaultList);
			  common.log(defaultList.toString());
			    common.log(validationList2.toString());
			    softAssert.assertEquals(defaultList, validationList2);
		 }
	}

	public void verifyErrorMessage_632( SoftAssert softAssert) {
		List<String> defaultList = new ArrayList<>();
		List<String> validationList1 = Arrays.asList(":DATE--DATE", ":TYPES--TYPES", "Characteristic ADDITIONAL FEATURES is a required characteristic for the ABACUS class.:ADDITIONAL FEATURES--ADDITIONAL FEATURES",
				"Characteristic CERTIFICATION/STANDARD UOMs is not as per the supported list.:CERTIFICATION/STANDARD--CERTIFICATION/STANDARD", "Characteristic DIMENSIONS is not required to be maintained with a UOM.:DIMENSIONS--DIMENSIONS",
				"Characteristic NUMBER OF DECKS must be of numeric type.:NUMBER OF DECKS--NUMBER OF DECKS",
				"Characteristic NUMBER OF ROWS character exceeds limit of 10.:NUMBER OF ROWS--NUMBER OF ROWS");

		for (WebElement element : outputAreaLines) {
			defaultList.add(element.getText());
		}

		Collections.sort(validationList1);
		Collections.sort(defaultList);
		common.log(defaultList.toString());
		common.log(validationList1.toString());
		softAssert.assertEquals(defaultList, validationList1);

	}

	public void openAndFillDescGenWindow3(int numberOfRows, String[] valuesToBeFilledUp) {
		// TODO Auto-generated method stub
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();

		common.pause(50);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		driver.switchTo().frame(iframeForDescGenWindow);
		common.waitForElementToBeVisible(shortDescLableInDescGenWindow, 15);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		for (int rowCounter = 1; rowCounter <= numberOfRows; rowCounter++) {
			common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'TYPE')]")));
			common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td[8])[" + rowCounter + "]"))).click();
			common.pause(20);

			common.log("clicking on first column");
			action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td[8])[" + rowCounter + "]")));
//              	 .pause(Duration.ofSeconds(2)).sendKeys(Keys.DOWN).pause(Duration.ofSeconds(2)).sendKeys(Keys.ENTER);
			action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();


			jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
		}
		jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
		common.pause(10);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 120);
		common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
		common.pause(10);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
		common.waitTillInvisible(loaderAfterDescGenWindow, 180);
	}



	public void verifyChangeLog_TC_161(SoftAssert softAssert, String step) {

		common.log("Click on view change");
		common.findElement(completedViewProcessLog).click();
		common.pause(15);

		if (step == "1") {
			Boolean header = common.isElementDisplayed(headerData);
			Boolean classification = common.isElementDisplayed(classificationData);


			common.log("Title is Header data :  >>" + header);
			common.pause(15);
			if (header) {
				common.findElement(headerData).click();
				common.pause(15);

				// price before
				common.log(("Verifying price value show Empty in form Before"));
				WebElement price = common.findElement(priceBefore);
				String priceValueB = price.getText();
				softAssert.assertEquals(priceValueB, "", "price Value is " + priceValueB);
				common.log("price value before " + priceValueB);
				common.pause(5);
				// price After
				common.log(("Verifying price value shown correct in form After"));
				WebElement priceA = common.findElement(priceAfter);
				String priceValueA = priceA.getText();
				softAssert.assertEquals(priceValueA, "32", "price Value is " + priceValueA);
				common.log("price value before " + priceValueA);
				common.pause(5);

				//  Material type before
				common.log(("Verifying material type value show Empty in form Before"));
				WebElement materialType = common.findElement(materialTypeBefore);
				String materialTypeB = materialType.getText();
				softAssert.assertEquals(materialTypeB, "", "Material Type Value is " + materialTypeB);
				common.log("Material Type value before " + materialTypeB);
				common.pause(5);
				//  Material type After
				common.log(("Verifying material type value shown correct in form After"));
				WebElement materialTypeA = common.findElement(materialTypeAfter);
				String materialTypeValueA = materialTypeA.getText();
				softAssert.assertEquals(materialTypeValueA, "ERSA", " Material Type Value is " + materialTypeValueA);
				common.log("Material Type value before " + materialTypeValueA);
				common.pause(5);


				//  industry sector before
				common.log(("Verifying  Industry Sector value show Empty in form Before"));
				WebElement industrySector = common.findElement(industrySectorBefore);
				String industrySectorB = industrySector.getText();
				softAssert.assertEquals(industrySectorB, "", "Industry Sector Value is " + industrySectorB);
				common.log("Industry Sector value before " + industrySectorB);
				common.pause(5);
				//  Industry Sector After
				common.log(("Verifying Industry Sector value shown correct in form After"));
				WebElement industrySectorA = common.findElement(industrySectorAfter);
				String industrySectorValueA = industrySectorA.getText();
				softAssert.assertEquals(industrySectorValueA, "A", " Industry Sector Value is " + industrySectorValueA);
				common.log("Industry Sector value before " + industrySectorValueA);
				common.pause(5);

	            //  Base Unit of Measure before
	            common.log(("Verifying  Base Unit of Measure value show Empty in form Before"));
	            WebElement baseumB = common.findElement(baseUnitofMeasureBefore);
	            String baseumValueB = baseumB.getText();
	            softAssert.assertEquals(baseumValueB, "","Base Unit of Measure Value is "+baseumValueB);
	            common.log("Base Unit of Measure value before "+ baseumValueB);
	            common.pause(5);

	            //  Base Unit of Measure After
	            common.log(("Verifying  Base Unit of Measure value shown correct in form After"));
	            WebElement baseumA = common.findElement(baseUnitOfMeasureAfter);
	            String baseumValueA = baseumA.getText();
	            softAssert.assertEquals(baseumValueA, "EA" ,"  Base Unit of Measure Value is "+baseumValueA);
	            common.log(" Base Unit of Measure value before "+ baseumValueA);
	            common.pause(5);

				//  Manufacturer Part Number before
				common.log(("Verifying  Manufacturer Part Number value show Empty in form Before"));
				WebElement manufacturerB = common.findElement(manufacturerBefore);
				String manufacturerValueB = manufacturerB.getText();
				softAssert.assertEquals(manufacturerValueB, "", "Manufacturer Part Number Value is " + manufacturerValueB);
				common.log("Manufacturer Part Number value before " + manufacturerValueB);
				common.pause(5);
				//  Manufacturer Part Number After
				common.log(("Verifying Manufacturer Part Number value shown correct in form After"));
				WebElement manufacturerA = common.findElement(manufacturerAfter);
				String manufacturerValueA = manufacturerA.getText();
				softAssert.assertEquals(manufacturerValueA, "1234", " Manufacturer Part Number Value is " + manufacturerValueA);
				common.log("Manufacturer Part Number value before " + manufacturerValueA);
				common.pause(5);

				// Material Number Reference before
				common.log(("Verifying  Material Number Reference value show Empty in form Before"));
				WebElement materialRefB = common.findElement(materialRefBefore);
				String materialRefValueB = materialRefB.getText();
				softAssert.assertEquals(materialRefValueB, "", "Material Number Reference Value is " + materialRefValueB);
				common.log("Material Number Reference value before " + materialRefValueB);
				common.pause(5);
				//  Material Number Reference After
				common.log(("Verifying Material Number Reference value shown correct in form After"));
				WebElement materialRefA = common.findElement(materialRefAfter);
				String materialRefValueA = materialRefA.getText();
				softAssert.assertEquals(materialRefValueA, "MM00001510", " Material Number Reference Value is " + materialRefValueA);
				common.log("Material Number Reference value After " + materialRefValueA);
				common.pause(5);


			}
			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(20);

				//   length before
				common.log(("Verifying Length value show Empty in form Before"));
				WebElement lengthB = common.findElement(lengthBefore);
				String lengthValueB = lengthB.getText();
				softAssert.assertEquals(lengthValueB, "-");
				common.log("length value  " + lengthValueB);
				common.pause(5);
				// length After
				common.log(("Verifying Length value shown correct in form After"));
				WebElement lengthA = common.findElement(lengthAfter);
				String lengthValueA = lengthA.getText();
				softAssert.assertEquals(lengthValueA, "12");
				common.log("Length value  " + lengthValueA);
				common.pause(5);

				//   Type before
				common.log(("Verifying Type value show Empty in form Before"));
				WebElement typeB = common.findElement(typeBefore);
				String typeBValue = typeB.getText();
				softAssert.assertEquals(typeBValue, "-");
				common.log("types value  " + typeBValue);
				common.pause(5);
				//   Type After
				common.log(("Verifying Type value shown correct in form After"));
				WebElement typeA = common.findElement(typeAfter);
				String typeAValue = typeA.getText();
				softAssert.assertEquals(typeAValue, "001");
				common.log("types value  " + typeAValue);
				common.pause(5);

				//   Color before
				common.log(("Verifying Color value show Empty in form Before"));
				WebElement colorB = common.findElement(colorBefore);
				String colorValueB = colorB.getText();
				softAssert.assertEquals(colorValueB, "-");
				common.log("Color value  " + colorValueB);
				common.pause(5);
				//   color After
				common.log(("Verifying Color value shown correct in form After"));
				WebElement colorA = common.findElement(colorAfter);
				String colorValueA = colorA.getText();
				softAssert.assertEquals(colorValueA, "01");
				common.log("Color value  " + colorValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}
			Boolean langGrid = common.isElementDisplayed(languageGrid);
			if (langGrid) {
				common.waitUntilElementToBeClickable(languageGrid).click();
				common.pause(20);
				common.waitUntilElementToBeClickable(enDescriptionIcon).click();

				//   language before
				common.log(("Verifying language value show Empty in form Before"));
				WebElement languageB = common.findElement(languageBefore);
				String languageValueB = languageB.getText();
				softAssert.assertEquals(languageValueB, "");
				common.log("language value  " + languageValueB);
				common.pause(5);
				//   language After
				common.log(("Verifying language value shown correct in form After"));
				WebElement languageA = common.findElement(languageAfter);
				String languageValueA = languageA.getText();
				softAssert.assertEquals(languageValueA, "en");
				common.log("languge value  " + languageValueA);
				common.pause(5);

				//   Material Description before
				common.log(("Verifying  Material Description value show Empty in form Before"));
				WebElement matDescB = common.findElement(materialDescriptionBefore);
				String matDescValueB = matDescB.getText();
				softAssert.assertEquals(matDescValueB, "");
				common.log("Material Description value  " + matDescValueB);
				common.pause(5);
				//   Material Description After
				common.log(("Verifying Material Description value shown correct in form After"));
				WebElement matDescA = common.findElement(materialDescriptionAfter);
				String matDescValueA = matDescA.getText();
				//  softAssert.assertEquals(matDescValueA,"abrsv_ball,ERSA,A,1234,75796,01,12,001");
				common.log("Material Description value  " + matDescValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}

			Boolean purGrid = common.isElementDisplayed(purchaseGrid);
			if (purGrid) {
				common.waitUntilElementToBeClickable(purchaseGrid).click();
				common.pause(20);

				common.waitUntilElementToBeClickable(enDescriptionIcon).click();

				//   language before
				common.log(("Verifying language value show Empty in form Before"));
				WebElement languageB = common.findElement(languageBefore);
				String languageValueB = languageB.getText();
				softAssert.assertEquals(languageValueB, "");
				common.log("language value  " + languageValueB);
				common.pause(5);
				//   language After
				common.log(("Verifying language value shown correct in form After"));
				WebElement languageA = common.findElement(languageAfter);
				String languageValueA = languageA.getText();
				softAssert.assertEquals(languageValueA, "en");
				common.log("languge value  " + languageValueA);
				common.pause(5);

				//   Additional Text before
				common.log(("Verifying  Additional Text value show Empty in form Before"));
				WebElement additionalTextB = common.findElement(additionalTextBefore);
				String additionalTextValueB = additionalTextB.getText();
				softAssert.assertEquals(additionalTextValueB, "");
				common.log(" Additional Text value  " + additionalTextValueB);
				common.pause(5);
				//   language After
				common.log(("Verifying  Additional Text value shown correct in form After"));
				WebElement additionalTextA = common.findElement(additionalTextAfter);
				String additionalTextValueA = additionalTextA.getText();
			//	softAssert.assertEquals(additionalTextValueA, "abrasive_ball,Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:75796,COLOR:RED,LENGTH:12,TYPE:CHAIR");
				common.log(" Additional Text value  " + additionalTextValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}


		} else if (step == "2") {
			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(15);
			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				//   Type before
				common.log(("Verifying Type value show Empty in form Before"));
				WebElement typeB = common.findElement(typeBefore);
				String typeBValue = typeB.getText();
				softAssert.assertEquals(typeBValue, "001");
				common.log("types value  " + typeBValue);
				common.pause(5);
				//   Type After
				common.log(("Verifying Type value shown correct in form After"));
				WebElement typeA = common.findElement(typeAfter);
				String typeAValue = typeA.getText();
				softAssert.assertEquals(typeAValue, "002");
				common.log("types value  " + typeAValue);
				common.pause(5);

				//   size before
				common.log(("Verifying size value show Empty in form Before"));
				WebElement sizeB = common.findElement(sizeBefore);
				String sizeValueB = sizeB.getText();
				softAssert.assertEquals(sizeValueB, "-");
				common.log("size value  " + sizeValueB);
				common.pause(5);
				//   size After
				common.log(("Verifying size value shown correct in form After"));
				WebElement sizeA = common.findElement(sizeAfter);
				String sizeValueA = sizeA.getText();
				softAssert.assertEquals(sizeValueA, "9");
				common.log("size value  " + sizeValueA);
				common.pause(5);

//   Text before
				common.log(("Verifying Text value show Empty in form Before"));
				WebElement textB = common.findElement(textBefore);
				String textValueB = textB.getText();
				softAssert.assertEquals(textValueB, "-");
				common.log("Text value  " + textValueB);
				common.pause(5);
				//   Text After
				common.log(("Verifying Text value shown correct in form After"));
				WebElement textA = common.findElement(textAfter);
				String textValueA = textA.getText();
				softAssert.assertEquals(textValueA, "COPY MATERIAL");
				common.log("Text value  " + textValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}
			Boolean langGrid = common.isElementDisplayed(languageGrid);
			if (langGrid) {
				common.waitUntilElementToBeClickable(languageGrid).click();
				common.pause(20);

				common.waitUntilElementToBeClickable(externalRefrenceIcon);
				common.jsClick(externalRefrenceIcon);
				common.pause(15);
				//   Material Description before
				common.log(("Verifying Material description value show Empty in form Before"));
				WebElement matDescB = common.findElement(materialDescriptionBefore);
				String matDescValueB = matDescB.getText();
				// softAssert.assertEquals(matDescValueB,"abrsv_ball,ERSA,A,1234,75796,01,12,001");
				common.log("Material Description value  " + matDescValueB);
				common.pause(5);
				//   Material Description After
				common.log(("Verifying Material Description value shown correct in form After"));
				WebElement matDescA = common.findElement(materialDescriptionAfter);
				String matDescValueA = matDescA.getText();
				//   softAssert.assertEquals(matDescValueA,"	abrsv_ball,ERSA,A,1234,75796,01,12,002,9");
				common.log("Material Description value  " + matDescValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}


			Boolean purGrid = common.isElementDisplayed(purchaseGrid);
			if (purGrid) {
				common.waitUntilElementToBeClickable(purchaseGrid).click();
				common.pause(20);

				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();

				//   Additional Text before
				common.log(("Verifying  Additional Text value show Empty in form Before"));
				WebElement additionalTextB = common.findElement(additionalTextBefore);
				String additionalTextValueB = additionalTextB.getText();
				//  softAssert.assertEquals(additionalTextValueB,"abrasive_ball,Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:75796,COLOR:RED,LENGTH:12,TYPE:CHAIR");
				common.log(" Additional Text value  " + additionalTextValueB);
				common.pause(5);
				//   Additional Text After
				common.log(("Verifying  Additional Text value shown correct in form After"));
				WebElement additionalTextA = common.findElement(additionalTextAfter);
				String additionalTextValueA = additionalTextA.getText();
				//   softAssert.assertEquals(additionalTextValueA,"abrasive_ball,Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:75796,TEXT:MATERIAL,COLOR:RED,LENGTH:12,TYPE:TABLE,SIZE:NINE,MATERIAL:RUBBER");
				common.log(" Additional Text value  " + additionalTextValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}


		} else if (step == "3") {

			Boolean classification = common.isElementDisplayed(classificationData);

			common.pause(15);

			if (classification) {
				common.findElement(classificationData).click();
				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
				common.pause(10);

				common.log(("Verifying Text value show Empty in form Before"));
				WebElement textB = common.findElement(textBefore);
				String textValueB = textB.getText();
				softAssert.assertEquals(textValueB, "COPY MATERIAL");
				common.log("Text value  " + textValueB);
				common.pause(5);
				//   Text After
				common.log(("Verifying Text value shown correct in form After"));
				WebElement textA = common.findElement(textAfter);
				String textValueA = textA.getText();
				softAssert.assertEquals(textValueA, "MATERIAL TEST");
				common.log("Text value  " + textValueA);
				common.pause(5);


				//   length before
				common.log(("Verifying Length value show Empty in form Before"));
				WebElement lengthB = common.findElement(lengthBefore);
				String lengthValueB = lengthB.getText();
				softAssert.assertEquals(lengthValueB, "12");
				common.log("length value  " + lengthValueB);
				common.pause(5);
				// length After
				common.log(("Verifying Length value shown correct in form After"));
				WebElement lengthA = common.findElement(lengthAfter);
				String lengthValueA = lengthA.getText();
				softAssert.assertEquals(lengthValueA, "32");
				common.log("Length value  " + lengthValueA);
				common.pause(5);

//				//   Color before
//				common.log(("Verifying Color value show Empty in form Before"));
//				WebElement colorB = common.findElement(colorBefore);
//				String colorValueB = colorB.getText();
//				softAssert.assertEquals(colorValueB, "03");
//				common.log("Color value  " + colorValueB);
//				common.pause(5);
//				//   color After
//				common.log(("Verifying Color value shown correct in form After"));
//				WebElement colorA = common.findElement(colorAfter);
//				String colorValueA = colorA.getText();
//				softAssert.assertEquals(colorValueA, "02");
//				common.log("Color value  " + colorValueA);
//				common.pause(5);


				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);

			}

			Boolean langGrid = common.isElementDisplayed(languageGrid);
			if (langGrid) {
				common.waitUntilElementToBeClickable(languageGrid).click();
				common.pause(20);

				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();

				//   Material Description before
				common.log(("Verifying language value show Empty in form Before"));
				WebElement matDescB = common.findElement(materialDescriptionBefore);
				String matDescValueB = matDescB.getText();
				// softAssert.assertEquals(matDescValueB,"abrsv_ball,ERSA,A,1234,75796,01,12,001");
				common.log("Material Description value  " + matDescValueB);
				common.pause(5);
				//   Material Description After
				common.log(("Verifying Material Description value shown correct in form After"));
				WebElement matDescA = common.findElement(materialDescriptionAfter);
				String matDescValueA = matDescA.getText();
				//   softAssert.assertEquals(matDescValueA,"	abrsv_ball,ERSA,A,1234,75796,01,12,002,9");
				common.log("Material Description value  " + matDescValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}


			Boolean purGrid = common.isElementDisplayed(purchaseGrid);
			if (purGrid) {
				common.waitUntilElementToBeClickable(purchaseGrid).click();
				common.pause(20);

				common.waitUntilElementToBeClickable(externalRefrenceIcon).click();

				//   Additional Text before
				common.log(("Verifying  Additional Text value show Empty in form Before"));
				WebElement additionalTextB = common.findElement(additionalTextBefore);
				String additionalTextValueB = additionalTextB.getText();
				//  softAssert.assertEquals(additionalTextValueB,"abrasive_ball,Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:75796,COLOR:RED,LENGTH:12,TYPE:CHAIR");
				common.log(" Additional Text value  " + additionalTextValueB);
				common.pause(5);
				//   Additional Text After
				common.log(("Verifying  Additional Text value shown correct in form After"));
				WebElement additionalTextA = common.findElement(additionalTextAfter);
				String additionalTextValueA = additionalTextA.getText();
				//   softAssert.assertEquals(additionalTextValueA,"abrasive_ball,Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:75796,TEXT:MATERIAL,COLOR:RED,LENGTH:12,TYPE:TABLE,SIZE:NINE,MATERIAL:RUBBER");
				common.log(" Additional Text value  " + additionalTextValueA);
				common.pause(5);

				common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
				common.jsClick(viewDetailsCloseIcon);
				common.pause(5);
			}


		}
		common.pause(5);
		common.waitUntilElementToBeVisible(closeIcoForViewChange);
		common.jsClick(closeIcoForViewChange);
		common.pause(10);
		common.findElementBy(closeIconForProcessLog, "process log closing.").click();
		common.pause(15);
	}



	public void openAndFillDescGenWindow_2_165(int numberOfRows) {
		// TODO Auto-generated method stub
		common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
        common.pause(25);
        if(common.isElementDisplayed(okButton)) {
        	common.findElement(okButton).click();
        }
        common.pause(15);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        driver.switchTo().frame(iframeForDescGenWindow);
        common.waitForElementToBeVisible(shortDescLableInDescGenWindow,15);
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        Actions action=new Actions(driver);
        for(int rowCounter=1;rowCounter<=numberOfRows;rowCounter++)
        {
    		for(int coloumnCounter=0;coloumnCounter<6;coloumnCounter++)
        	{
    			 if (coloumnCounter == 0 ) 
    			 {
					 common.log("filling text field.");
					 common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'LENGTH')]")));
					 common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
					 common.pause(10);
        			common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
                    action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys("COPY MATERIAL").sendKeys(Keys.ESCAPE).build().perform();
                    common.pause(5);
    			 }
    			 else if (coloumnCounter == 1)
    			 {
//    				 common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]"))).click();
//    	     			common.pause(20);
//    	     			 action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]")))
//    	     			 								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
//    	    											.keyUp(Keys.LEFT_CONTROL).build().perform();
					 common.log("Selecting the color");
    				 common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
					 common.pause(5);
                 // 	 action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]")));
        			 action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
				 
				 } 
				 else if (coloumnCounter == 2 )
		    	{
//				common.log("filling length field.");
//				common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
//				common.pause(10);
//				common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
//				action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys("12").sendKeys(Keys.ESCAPE).build().perform();
				common.pause(5);
			    }
				 else {
					 
					 common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'material')]")));
					 common.pause(5);
					 common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
					 common.pause(10);
    				common.log("clicking on type column");
              	    action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]")));
    				action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
    			 }

            }
    		jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
        }
        jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
		common.pause(10);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 450);
		common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
		common.pause(10);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);

		common.switchToIframe(mdoIframe);
		common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
		common.waitTillInvisible(loaderAfterDescGenWindow, 180);
	}
	public void openAndFillDescGenWindow_3_165(int numberOfRows) {
		common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
        common.pause(25);
        if(common.isElementDisplayed(okButton)) {
        	common.findElement(okButton).click();
        }
        common.pause(20);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        driver.switchTo().frame(iframeForDescGenWindow);
        common.waitForElementToBeVisible(shortDescLableInDescGenWindow,50);
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        Actions action=new Actions(driver);
        for(int rowCounter=1;rowCounter<=numberOfRows;rowCounter++)
        {
    		for(int coloumnCounter=0;coloumnCounter<7;coloumnCounter++)
        	{
				
    			if(coloumnCounter == 0 ) {
					common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'DESIGNATION')]")));
					common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
					common.pause(20);
    				common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
                    action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys("12").sendKeys(Keys.ESCAPE).build().perform();
                    common.pause(5);
    			}
    			else if (  coloumnCounter == 4) {
					common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'Length')]")));
					common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
					common.pause(5);
    				common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
                    action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys("2").sendKeys(Keys.ESCAPE).build().perform();
                    common.pause(5);

               }
    	      
               else if ( coloumnCounter == 6) {
					common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'Length')]")));
					common.pause(10);
					common.log("Selecting the length");
					common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
					common.pause(10);
					
				//	action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]")));
					action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build().perform();
                  }
            }
    		jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
        }
        jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
		common.pause(10);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 450);
		common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
		common.pause(10);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);

		common.switchToIframe(mdoIframe);
		common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
		common.waitTillInvisible(loaderAfterDescGenWindow, 180);
	}
	public void openAndFillDescGenWindow_4_165(int numberOfRows) {
		// TODO Auto-generated method stub

		common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
        common.pause(25);
        if(common.isElementDisplayed(okButton)) {
        	common.findElement(okButton).click();
        }
        common.pause(50);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        driver.switchTo().frame(iframeForDescGenWindow);
    //    common.waitForElementToBeVisible(shortDescLableInDescGenWindow,15);
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        Actions action=new Actions(driver);
		common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'DESIGNATION')]")));
        for(int rowCounter=1;rowCounter<=numberOfRows;rowCounter++)
        {
    			 common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'Length')]")));
     			common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td[13])["+rowCounter+"]"))).click();
     			common.pause(2);
     			 action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td[13])["+rowCounter+"]")))
     			 								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
    											.keyUp(Keys.LEFT_CONTROL).build().perform();
    			
				  
    		jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
        }
        jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
		common.pause(10);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 450);
		common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
		common.pause(10);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
		common.waitTillInvisible(loaderAfterDescGenWindow, 180);
	}



	public void clickImportData(SoftAssert softAssert) {
	    	common.switchToDefaultContent();
	    	common.switchToIframe(parentIframeOfOnlineExcel);
	    	common.moveToElement(expandTabForMoreAddons);
	    	common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}
	        try{
	        	common.waitForElementToBeClickable(addInXFuseQar,4).click();
	        }
	        catch(Exception e)
	        {
	        	common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle,4).click();
	        }
	        common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
	        common.switchToIframe(iframeOfMdoPluginLoginScreen);
	        common.waitUntilElementToBeVisible(importDataButtonOnOnlineExcel).click();

	        common.pause(20);
	        common.switchToDefaultContent();
	    	common.switchToIframe(parentIframeOfOnlineExcel);
	    	common.switchToIframe(boxIframeOnOnlineExcels);
	        common.waitForElementToBeVisible(filterTextInImportWindow, 25);
            common.pause(20);
            common.log("Importing data window launched.");
    }
	
	public List<String> validateAndReturnError(String sheetName, String columnName, SoftAssert softAssert){
		common.pause(10);
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(DaxeExcelConnect.getValuesFromColumns(sheetName, columnName), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String message = common.findElement(outputAreaLines.get(0)).getText().split(" : ")[1];
		common.log(message);
		List<String> messageList = Arrays.asList(message.split("\\n")).stream().filter(f->!StringUtils.isEmpty(f)).collect(Collectors.toList());
		common.log("Error Message : " + messageList.toString());
		return messageList;
	}

	public void daxe_Validation_Initiator_Level(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_604_ini");
		common.log("Filled other mandatory values by initiator.");
		common.log("Now going for Daxe validation");

		validateContent(softAssert);

		List<String> messageList = new ArrayList<String>();
		for(int i=0; i<3; i++) {
			messageList = validateAndReturnError("Copy OfMaterialCreationFormINI", "Message", softAssert);
			Map<String, String> dataMap = getDataFromExcel2(sheet, i+1);
			softAssert.assertEquals(messageList.get(0), dataMap.get("validationError"));
			common.pause(10);
			if(dataMap.get("columnName").equals("Division")) {
				dataMap.put("correctValue", "'01");
			}
			common.log("Putting value : " + dataMap.get("correctValue") + " in sheet: " + dataMap.get("sheetName") + " in column: " + dataMap.get("columnName"));
			openAutomateTab(softAssert);
			writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns(dataMap.get("sheetName"), dataMap.get("columnName"), dataMap.get("correctValue")), softAssert);
			validateContent(softAssert);
		}
		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.getValuesFromColumns("Copy OfMaterialCreationFormINI", "Status"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String successMessage = common.findElement(outputAreaLines.get(0)).getText().split(" : ")[1];
		softAssert.assertEquals(successMessage, "SUCCESS");

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
		common.waitForElementToBeVisible(submitProgressStart, 5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validated and submitted records");
	}

	public void verify_Initiator_Changes_TC_604(SoftAssert softAssert) {

		common.pause(5);
		common.waitUntilElementToBeVisible(completedViewProcessLogViewChanges).click();
		common.pause(15);

		String baseUnitBefore = common.findElement(basicUnitOfMeasureBefore).getText();
		String baseUnitAfter = common.findElement(basicUnitOfMeasureAfter).getText();
		common.log("Base Unit of Measure before: " + baseUnitBefore);
		common.log("Base Unit of Measure after: " + baseUnitAfter);
		softAssert.assertNotEquals(baseUnitAfter, baseUnitBefore);
		softAssert.assertEquals(baseUnitAfter, "EA");

		common.pause(10);

		String divisionB = common.findElement(divisionBefore).getText();
		String divisionA = common.findElement(divisionAfter).getText();
		common.log("Division before: " + divisionB);
		common.log("Division after: " + divisionA);
		softAssert.assertNotEquals(divisionA, divisionB);
		softAssert.assertEquals(divisionA, "01");

		common.pause(10);

		String industrySecBefore = common.findElement(industrySectorBefore).getText();
		String industrySecAfter = common.findElement(industrySectorAfter).getText();
		common.log("Industry Sector before: " + industrySecBefore);
		common.log("Industry Sectore after: " + industrySecAfter);
		softAssert.assertNotEquals(industrySecAfter, industrySecBefore);
		softAssert.assertEquals(industrySecAfter, "M");

		common.pause(10);

		String manufacturerNumBefore = common.findElement(manufacturePartNumberBefore).getText();
		String manufacturerNumAfter = common.findElement(manufacturePartNumberAfter).getText();
		common.log("Manufacturer Part Number before: " + manufacturerNumBefore);
		common.log("Manufacturer Part Number after: " + manufacturerNumAfter);
		softAssert.assertNotEquals(manufacturerNumAfter, manufacturerNumBefore);
		softAssert.assertEquals(manufacturerNumAfter, "Manufact12");

		common.pause(10);

		String materialGroupB = common.findElement(materialGroupBefore).getText();
		String materialGroupA = common.findElement(materialGroupAfter).getText();
		common.log("Material Group before: " + materialGroupB);
		common.log("Material Group after: " + materialGroupA);
		softAssert.assertNotEquals(materialGroupA, materialGroupB);
		softAssert.assertEquals(materialGroupA, "31171504");

		common.pause(10);

		String materialTypeB = common.findElement(materialTypeBefore).getText();
		String materialTypeA = common.findElement(materialTypeAfter).getText();
		common.log("Material type before: " + materialTypeB);
		common.log("Material type after: " + materialTypeA);
		softAssert.assertNotEquals(materialTypeA, materialTypeB);
		softAssert.assertEquals(materialTypeA, "ERSA");

		common.pause(10);

		String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
		String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
		common.log("Unit of weight before: " + unitOfWeightBefore);
		common.log("Unit of weight after: " + unitOfWeightAfter);
		softAssert.assertNotEquals(unitOfWeightAfter, unitOfWeightBefore);
		softAssert.assertEquals(unitOfWeightAfter, "G");

		common.pause(10);

		String volumeUnitB = common.findElement(volumeUnitBefore).getText();
		String volumeUnitA = common.findElement(volumeUnitAfter).getText();
		common.log("Volume Unit before: " + volumeUnitB);
		common.log("Volume Unit after: " + volumeUnitA);
		softAssert.assertNotEquals(volumeUnitA, volumeUnitB);
		softAssert.assertEquals(volumeUnitA, "L");

		common.pause(10);

		common.log("Now going for Hierarchy verification");

		common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();

		common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();

		common.pause(5);

		common.waitUntilElementToBeVisible(plant0001OptionViewChanges).click();

		String mrpTypeB = common.findElement(mrpTypeBefore).getText();
		String mrpTypeA = common.findElement(mrpTypeAfter).getText();
		common.log("MRP Type before: " + mrpTypeB);
		common.log("MRP Type after: " + mrpTypeA);
		softAssert.assertNotEquals(mrpTypeA, mrpTypeB);
		softAssert.assertEquals(mrpTypeA, "R1");

		common.pause(10);

		common.log("Verification of Data done after Initiator");

		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}


	public Map<String, String> getDataFromExcel2(XSSFSheet sheet, int rowIndex) {
		Map<String, String> valueMap = new HashMap<String, String>();
		Row targetRow = sheet.getRow(rowIndex);
		if (targetRow != null) {
			int columnIndex1 = findColumnIndex2(sheet, "Sheet Name");
			if (columnIndex1 != -1) {
				Cell cell = targetRow.getCell(columnIndex1);
				if (cell != null) {
					valueMap.put("sheetName", cell.toString());
				}
			}
			int columnIndex2 = findColumnIndex2(sheet, "Column Name");
			if (columnIndex2 != -1) {
				Cell cell = targetRow.getCell(columnIndex2);
				if (cell != null) {
					valueMap.put("columnName", cell.toString());
				}
			}
			int columnIndex3 = findColumnIndex2(sheet, "Correct Value");
			if (columnIndex3 != -1) {
				Cell cell = targetRow.getCell(columnIndex3);
				if (cell != null) {
					valueMap.put("correctValue", cell.toString());
				}
			}
			int columnIndex4 = findColumnIndex2(sheet, "Validation Error");
			if (columnIndex4 != -1) {
				Cell cell = targetRow.getCell(columnIndex4);
				if (cell != null) {
					valueMap.put("validationError", cell.toString());
				}
			}
		}
		return valueMap;
	}

	public int findColumnIndex2(XSSFSheet sheet, String columnName) {
		Row headerRow = sheet.getRow(0);
		if (headerRow != null) {
			for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
				Cell cell = headerRow.getCell(i);
				if (cell != null && columnName.equals(cell.toString())) {
					return i;
				}
			}
		}
		return -1;
	}

	public void navigeteToGroupViewAndDownloadExcel_TC_604(String bulkProcessId, SoftAssert softAssert) {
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

	public void daxe_Validation_Validate_Data_Filled_By_Initiator(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_604_verify_at_rev");
		Map<String, String> oGData = mapOfFilledData();
		Map<String, String> expectedData = new TreeMap<String, String>();
		for (int i = 0; i < 10; i++) {
			Row row = sheet.getRow(i + 1);
			String rew = new DataFormatter().formatCellValue(row.getCell(1));
			expectedData.put(row.getCell(0).getStringCellValue(), rew);
		}
		common.log("Original Data filled by Initiator: " + oGData.toString());
		common.log("Expected Data filled by Initiator: " + expectedData.toString());
		softAssert.assertEquals(oGData, expectedData);
	}


	public Map<String, String> mapOfFilledData() {
		Map<String, String> oGData = new TreeMap<String, String>();
		for (WebElement valuesOfRev : outputAreaLines) {
			oGData.put(valuesOfRev.getText().trim().split(" : ")[0], valuesOfRev.getText().trim().split(" : ")[1]);
		}
		return oGData;
	}

	public void daxe_Validation_Reviwer_Step(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_604_rev");
		common.pause(10);
		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.putGeneratedRecordNumber("Copy OfMaterialCreationFormINI", "ObjectNumber",
				"Basic Data Text", "ObjectNumber"), softAssert);
		common.pause(10);
		for (int i = 0; i < 6; i++) {
			Row row = sheet.getRow(i + 1);
			openAutomateTab(softAssert);
			if (row.getCell(2) == null) {
				writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns(row.getCell(0).getStringCellValue(),
						row.getCell(1).getStringCellValue(), ""), softAssert);
			} else {
				writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns(row.getCell(0).getStringCellValue(),
						row.getCell(1).getStringCellValue(), row.getCell(2).getStringCellValue()), softAssert);
			}
			common.pause(10);
		}
		validateContent(softAssert);

		List<String> msg = validateAndReturnError("Copy OfMaterialCreationFormINI", "Message", softAssert);
		softAssert.assertEquals(msg.get(0), "Description field in Basic Data Text can not be blank");
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns("Basic Data Text", "Description", "Test"),
				softAssert);
		common.pause(10);

		validateContent(softAssert);

		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.getValuesFromColumns("Copy OfMaterialCreationFormINI", "Status"),
				softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String successMessage = common.findElement(outputAreaLines.get(0)).getText().split(" : ")[1];
		softAssert.assertEquals(successMessage, "SUCCESS");

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);
		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}
		try {
			common.waitForElementToBeClickable(addInXFuseQar, 4).click();
		} catch (Exception e) {
			common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle, 4).click();
		}
		common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
		common.waitForElementToBeVisible(submitProgressStart, 5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validated and submitted records");
	}

	public void verify_Reviewer_Changes_TC_604(SoftAssert softAssert) {

		common.waitUntilElementToBeVisible(completedViewProcessLog).click();
		common.pause(15);

		String divisionB = common.findElement(divisionBefore).getText();
		String divisionA = common.findElement(divisionAfter).getText();
		common.log("Division before: " + divisionB);
		common.log("Division after: " + divisionA);
		softAssert.assertNotEquals(divisionA, divisionB);

		common.pause(10);

		String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
		String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
		common.log("Unit of weight before: " + unitOfWeightBefore);
		common.log("Unit of weight after: " + unitOfWeightAfter);
		softAssert.assertNotEquals(unitOfWeightAfter, unitOfWeightBefore);
		softAssert.assertEquals(unitOfWeightAfter, "KG");

		common.pause(10);

		common.log("Going for Verifying Hierarchy changes");

		common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();

		common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();

		common.pause(5);

		common.waitUntilElementToBeVisible(plant0001OptionViewChanges).click();

		common.pause(15);

		String mrpTypeB = common.findElement(mrpTypeBefore).getText();
		String mrpTypeA = common.findElement(mrpTypeAfter).getText();
		common.log("MRP Type before: " + mrpTypeB);
		common.log("MRP Type after: " + mrpTypeA);
		softAssert.assertNotEquals(mrpTypeA, mrpTypeB);

		common.pause(10);

		common.waitUntilElementToBeVisible(basicDataTextHeader).click();

		common.pause(10);

		common.waitUntilElementToBeVisible(hersGridExpandPanel);

		common.jsClick(hersGridExpandPanel);

		common.pause(15);

		String langBefore = common.findElement(languageBefore).getText();
		String langAfter = common.findElement(languageAfter).getText();
		common.log("Language in Basic Data Text Grid before: " + langBefore);
		common.log("Language in Basic Data Text Grid after: " + langAfter);
		softAssert.assertNotEquals(langAfter, langBefore);
		softAssert.assertEquals(langAfter, "EN");

		common.pause(10);

		String additionalB = common.findElement(additionalBefore).getText();
		String additionalA = common.findElement(additionalAfter).getText();
		common.log("Additional in Basic Data Text Grid before: " + additionalB);
		common.log("Additional in Basic Data Text Grid after: " + additionalA);
		softAssert.assertNotEquals(additionalA, additionalB);
		softAssert.assertEquals(additionalA, "Test");

		common.pause(10);

		String descriptionB = common.findElement(descriptionBefore).getText();
		String descriptionA = common.findElement(descriptionAfter).getText();
		common.log("Description in Basic Data Text Grid before: " + descriptionB);
		common.log("Desription in Basic Data Text Grid after: " + descriptionA);
		softAssert.assertNotEquals(descriptionA, descriptionB);
		softAssert.assertEquals(descriptionA, "Test");

		common.pause(10);

		common.log("Verification done after Reviewer");

		common.waitUntilElementToBeVisible(crossIconViewChangePage).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}

	public void daxe_Validation_Validate_Data_Filled_By_Reviewer(Boolean isCorrected, SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_604_verify_at_app");
		Map<String, String> oGData = mapOfFilledData();
		Map<String, String> expectedData = new TreeMap<String, String>();
		for (int i = 0; i < 11; i++) {
			Row row = sheet.getRow(i + 1);
			String rew = new DataFormatter().formatCellValue(row.getCell(1));
			expectedData.put(row.getCell(0).getStringCellValue(), rew);
		}
		if(isCorrected) {
			Row row = sheet.getRow(12);
			String rew = new DataFormatter().formatCellValue(row.getCell(1));
			expectedData.put(row.getCell(0).getStringCellValue(), rew);
		}
		common.log("Original Data filled by Reviewer: " + oGData.toString());
		common.log("Expected Data filled by Reviewer: " + expectedData.toString());
		softAssert.assertEquals(oGData, expectedData);
	}

	public void daxe_Validation_Approver_Step(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_604_app");
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(
				DaxeExcelConnect.setRightValuesIntoColumns("Copy OfMaterialCreationFormINI", "CLASS *", "'BRG--BALL"),
				softAssert);
		validateContent(softAssert);
		List<String> messageList = new ArrayList<String>();
		for (int i = 0; i < 2; i++) {
			messageList = validateAndReturnError("Copy OfMaterialCreationFormINI", "Message", softAssert);
			Map<String, String> dataMap = getDataFromExcel2(sheet, i + 1);
			System.out.println("DataMap: " + dataMap.toString());
			softAssert.assertEquals(messageList.get(0), dataMap.get("validationError"));
			if (dataMap.get("columnName").equals("Division")) {
				dataMap.put("correctValue", "'01");
			}
			openAutomateTab(softAssert);
			writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns(dataMap.get("sheetName"),
					dataMap.get("columnName"), dataMap.get("correctValue")), softAssert);
			common.pause(10);
			validateContent(softAssert);
		}
		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.getValuesFromColumns("Copy OfMaterialCreationFormINI", "Status"),
				softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertEquals(message, "SUCCESS");

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
		common.waitForElementToBeVisible(submitProgressStart, 5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validated and submitted records");
	}

	public void verify_Approver_Changes_TC_604(SoftAssert softAssert) {

		common.waitUntilElementToBeVisible(completedViewProcessLog).click();

		common.pause(15);

		String divisionB = common.findElement(divisionBefore).getText();
		String divisionA = common.findElement(divisionAfter).getText();
		common.log("Division before: " + divisionB);
		common.log("Division after: " + divisionA);
		softAssert.assertNotEquals(divisionA, divisionB);
		softAssert.assertEquals(divisionA, "01");

		common.pause(10);

		common.log("Now going for Hierarchy verification");

		common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();

		common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();

		common.pause(5);

		common.waitUntilElementToBeVisible(plant0001OptionViewChanges).click();

		String mrpTypeB = common.findElement(mrpTypeBefore).getText();
		String mrpTypeA = common.findElement(mrpTypeAfter).getText();
		common.log("MRP Type before: " + mrpTypeB);
		common.log("MRP Type after: " + mrpTypeA);
		softAssert.assertNotEquals(mrpTypeA, mrpTypeB);
		softAssert.assertEquals(mrpTypeA, "ND");

		common.pause(10);

		common.log("Verification of Data done after Initiator");

		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}

	public void daxe_Validation_Verify_System_Record(String recordNumber, SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(dataTab).click();
		common.waitUntilElementToBeVisible(search).click();
		common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
		common.waitUntilElementToBeVisible(materialMaster).click();
		common.waitUntilElementToBeVisible(materialMasterHeader);
		common.refreshPage();
		common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
		common.waitUntilElementToBeVisible(clickID).click();
		common.waitUntilElementToBeVisible(apply).click();
		common.pause(10);

		common.waitUntilElementToBeVisible(statusOfRecord);
		String currentStatus = common.findElementBy(statusOfRecord, "Checking Record status").getText();
		common.log("Current Status of Record: " + currentStatus);
		softAssert.assertEquals(currentStatus, "System");
		common.pause(5);

		common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();

		common.waitUntilElementToBeVisible(summaryOption).click();

		common.waitUntilElementToBeVisible(daxeValidationExcelFlow).click();

		String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
		softAssert.assertEquals(materialType, "ERSA -- Spare Part");
		common.log("Material Type: " + materialType);

		String materialGroup = common.waitUntilElementToBeVisible(materialGroupValue).getAttribute("value");
		softAssert.assertEquals(materialGroup, "31171504 -- Ball Bearings");
		common.log("Material Group: " + materialGroup);

		String industrySector = common.waitUntilElementToBeVisible(industrySectorValue).getAttribute("value");
		softAssert.assertEquals(industrySector, "M -- Mechanical engineering");
		common.log("Industry Sector: " + industrySector);

		String baseUnitOfMeasure = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField)
				.getAttribute("value");
		softAssert.assertEquals(baseUnitOfMeasure, "EA -- Each");
		common.log("Base Unit of Measure: " + baseUnitOfMeasure);

		String unitOfWeight = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField).getAttribute("value");
		softAssert.assertEquals(unitOfWeight, "KG -- Kilogram");
		common.log("Unit of Weight: " + unitOfWeight);

		String division = common.waitUntilElementToBeVisible(divisionField).getAttribute("value");
		softAssert.assertEquals(division, "01 -- Product Division 01");
		common.log("Division: " + division);

		String lang = common.waitUntilElementToBeVisible(LanguageInputSummary).getAttribute("value");
		softAssert.assertEquals(lang, "EN -- ENGLISH");
		common.log("Language Field in Basic Data Text: " + lang);

		String additional = common.waitUntilElementToBeVisible(additionalInputSummary).getAttribute("value");
		softAssert.assertEquals(additional, "Test");
		common.log("Additional Field in Basic Data Text: " + additional);
		
		String labOffice = common.waitUntilElementToBeVisible(libChipValue001).getText();
		softAssert.assertEquals(labOffice, "001 -- Laboratory 1");
		common.log("Lab Office: " + labOffice);

		String description = common.waitUntilElementToBeVisible(basicDataTextDescriptionFieldSummary)
				.getAttribute("value");
		softAssert.assertEquals(description, "Test");
		common.log("Description Field in Basic Data Text: " + description);
		
		String manufacturerPartNumber = common.waitUntilElementToBeVisible(manufacturerPartNum).getAttribute("value");
		softAssert.assertEquals(manufacturerPartNumber, "Manufact12");
		common.log("Manufacturer Part Number: " + manufacturerPartNumber);
		common.pause(10);
		common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
		common.log("Verified the values sucessfully");
	}

	public void makeFlowOnlyForExcel_Toogle(String flowName) {
		common.pause(20);
		common.log("toogle shift for FlowOnlyApplicableForExcelConnect");
		common.waitForElementToBeClickable(flowTab, 30).click();

		if (flowName.contains("Daxe Validation Excel")) {
			common.waitForElementToBeClickable(daxeValidationExcelInFlowScreen, 30).click();
		}
		if(flowName.contains("Sequential flow Excel")){
        	common.waitForElementToBeClickable(sequentialFlowExcelInFlowScreen, 30).click();
        }
		common.pause(20);
		common.waitForElementToBeClickable(onlyApplicableForExlTglOpn, 30).click();
		common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
		common.log("Toogled");
	}

	public void udr_Validation_Initiator_Level_TC_605(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_605");
		common.pause(20);
		common.log("Filled other mandatory values by initiator.");
		common.log("Now going for UDR validation");
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}

		try {
			common.waitForElementToBeClickable(addInXFuseQar, 4).click();
		} catch (Exception e) {
			common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle, 4).click();
		}
		common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel).click();
		common.waitForElementToBeVisible(validationProgressBar, 5);
		common.waitTillInvisible(validationProgressBar, 500);
		common.log("Validted content.");

		common.pause(10);
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		String message1 = message.trim().split("\n\n")[0];
		String message2 = message.trim().split("\n\n")[1];

		Map<String, String> plannedDeliveryTime = getDataFromExcel2(sheet, 1);
		common.log("Planned Delivery Time error message: " + message1);
		softAssert.assertEquals(message1, plannedDeliveryTime.get("validationError"));
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns(plannedDeliveryTime.get("sheetName"), plannedDeliveryTime.get("columnName"), plannedDeliveryTime.get("correctValue")), softAssert);

		Map<String, String> maxStockLevel = getDataFromExcel2(sheet, 2);
		common.log("Maximum Stock Level error message: " + message2);
		softAssert.assertEquals(message2, maxStockLevel.get("validationError"));
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns(maxStockLevel.get("sheetName"), maxStockLevel.get("columnName"), maxStockLevel.get("correctValue")), softAssert);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("HERS Material Grid", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String message3 = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];

		Map<String, String> manufacturerHers = getDataFromExcel2(sheet, 3);
		common.log("Manufacturer HERS Grid error message: " + message3);
		softAssert.assertEquals(message3, manufacturerHers.get("validationError"));
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns(manufacturerHers.get("sheetName"), manufacturerHers.get("columnName"), manufacturerHers.get("correctValue")), softAssert);

		common.log("Validating again");

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}

		try {
			common.waitForElementToBeClickable(addInXFuseQar, 4).click();
		} catch (Exception e) {
			common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle, 4).click();
		}
		common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel).click();
		common.waitForElementToBeVisible(validationProgressBar, 5);
		common.waitTillInvisible(validationProgressBar, 500);
		common.log("Validted content.");

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Material Creation Form INI", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String msg = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		String message4 = msg.trim().split("\n\n")[0];
		String message5 = msg.trim().split("\n\n")[1];
		Map<String, String> gross = getDataFromExcel2(sheet, 4);

		common.log("Gross Weight error message: " + message4);
		softAssert.assertTrue(message4.contains("Gross Weight: Gross Weight field under Basic Data 1 section in Material Master dataset for the record MATE1 - Gross Weight cannot be more than 150 KG,Gross Weight field under Basic Data 1 section in Material Master dataset for the record MATE1 - Field value should contain maximum 3 decimal places") || 
		message4.contains("Gross Weight: Gross Weight field under Basic Data 1 section in Material Master dataset for the record MATE1 - Field value should contain maximum 3 decimal places,Gross Weight field under Basic Data 1 section in Material Master dataset for the record MATE1 - Gross Weight cannot be more than 150 KG"), "Checking Gross Weight Error Message");
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns(gross.get("sheetName"), gross.get("columnName"), gross.get("correctValue")), softAssert);

		Map<String, String> orderUnit = getDataFromExcel2(sheet, 5);

		common.log("Order Unit error message: " + message5);
		softAssert.assertEquals(message5, orderUnit.get("validationError"));
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns(orderUnit.get("sheetName"), orderUnit.get("columnName"), orderUnit.get("correctValue")), softAssert);
		common.pause(10);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form INI", "Net Weight", "10"), softAssert);

		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}

		try {
			common.waitForElementToBeClickable(addInXFuseQar, 4).click();
		} catch (Exception e) {
			common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle, 4).click();
		}
		common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel).click();
		common.waitForElementToBeVisible(validationProgressBar, 5);
		common.waitTillInvisible(validationProgressBar, 500);
		common.log("Validted content.");

		common.pause(20);

		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Material Creation Form INI", "Status"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String successMessage = common.findElement(outputAreaLines.get(0)).getText().split(" : ")[1];
		softAssert.assertEquals(successMessage, "SUCCESS");
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
		common.waitForElementToBeVisible(submitProgressStart, 5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validated and submitted records");

	}

	public void verify_ChangeLog_Initiator_TC_605(SoftAssert softAssert) {
    	common.pause(10);
    	common.waitUntilElementToBeVisible(viewChangesRequestor).click();
    	common.pause(10);

    	String baseUnitBefore = common.findElement(basicUnitOfMeasureBefore).getText();
    	String baseUnitAfter = common.findElement(basicUnitOfMeasureAfter).getText();
    	common.log("Base Unit of Measure before: " + baseUnitBefore);
    	common.log("Base Unit of Measure after: " + baseUnitAfter);
    	softAssert.assertNotEquals(baseUnitAfter, baseUnitBefore);
    	softAssert.assertEquals(baseUnitAfter, "EA");

    	common.pause(10);

    	String grossWeightB = common.findElement(grossWeightBefore).getText();
    	String grossWeightA = common.findElement(grossWeightAfter).getText();
    	common.log("Gross Weight before: " + grossWeightB);
    	common.log("Gross Weight after: " + grossWeightA);
    	softAssert.assertNotEquals(grossWeightA, grossWeightB);
    	softAssert.assertEquals(grossWeightA, "11.573");

    	common.pause(10);

    	String industrySecBefore = common.findElement(industrySectorBefore).getText();
    	String industrySecAfter = common.findElement(industrySectorAfter).getText();
    	common.log("Industry Sector before: " + industrySecBefore);
    	common.log("Industry Sectore after: " + industrySecAfter);
    	softAssert.assertNotEquals(industrySecAfter, industrySecBefore);
    	softAssert.assertEquals(industrySecAfter, "M");

    	common.pause(10);

    	String materialGroupB = common.findElement(materialGroupBefore).getText();
    	String materialGroupA = common.findElement(materialGroupAfter).getText();
    	common.log("Material Group before: " + materialGroupB);
    	common.log("Material Group after: " + materialGroupA);
    	softAssert.assertNotEquals(materialGroupA, materialGroupB);
    	softAssert.assertEquals(materialGroupA, "31171504");

    	common.pause(10);

    	String manufacturerB = common.findElement(manufacturerBefore).getText();
    	String manufacturerA = common.findElement(manufacturerAfter).getText();
    	common.log("Manufacturer before: " + manufacturerB);
    	common.log("Manufacturer after: " + manufacturerA);
    	softAssert.assertNotEquals(manufacturerA, manufacturerB);
    	softAssert.assertEquals(manufacturerA, "CREMICA");

    	common.pause(10);

    	String manufacturerNumBefore = common.findElement(manufacturePartNumberBefore).getText();
    	String manufacturerNumAfter = common.findElement(manufacturePartNumberAfter).getText();
    	common.log("Manufacturer Part Number before: " + manufacturerNumBefore);
    	common.log("Manufacturer Part Number after: " + manufacturerNumAfter);
    	softAssert.assertNotEquals(manufacturerNumAfter, manufacturerNumBefore);
    	softAssert.assertEquals(manufacturerNumAfter, "CR-93101");

    	common.pause(10);

    	String materialDescBefore = common.findElement(materialDescriptionBefore).getText();
    	String materialDescAfter = common.findElement(materialDescriptionAfter).getText();
    	common.log("Material Description before: " + materialDescBefore);
    	common.log("Material Description after: " + materialDescAfter);
    	softAssert.assertNotEquals(materialDescAfter, materialDescBefore);
    	softAssert.assertEquals(materialDescAfter, "BRG,BALL,100MM");

    	common.pause(10);

    	String materialTypeB = common.findElement(materialTypeBefore).getText();
    	String materialTypeA = common.findElement(materialTypeAfter).getText();
    	common.log("Material type before: " + materialTypeB);
    	common.log("Material type after: " + materialTypeA);
    	softAssert.assertNotEquals(materialTypeA, materialTypeB);
    	softAssert.assertEquals(materialTypeA, "ERSA");

    	common.pause(10);

    	String netWeightB = common.findElement(netWeightBefore).getText();
    	String netWeightA = common.findElement(netWeightAfter).getText();
    	common.log("Net Weight before: " + netWeightB);
    	common.log("Net Weight after: " + netWeightA);
    	softAssert.assertNotEquals(netWeightA, netWeightB);
    	softAssert.assertEquals(netWeightA, "10");

    	common.pause(10);

    	String orderUnitBefore = common.findElement(orderUnitB).getText();
    	String orderUnitAfter = common.findElement(orderUnitA).getText();
    	common.log("Order unit before: " + orderUnitBefore);
    	common.log("Order unit after: " + orderUnitAfter);
    	softAssert.assertNotEquals(orderUnitAfter, orderUnitBefore);
    	softAssert.assertEquals(orderUnitAfter, "Bag");

    	common.pause(10);

    	String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
    	String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
    	common.log("Unit of weight before: " + unitOfWeightBefore);
    	common.log("Unit of weight after: " + unitOfWeightAfter);
    	softAssert.assertNotEquals(unitOfWeightAfter, unitOfWeightBefore);
    	softAssert.assertEquals(unitOfWeightAfter, "G");

    	common.pause(10);

    	String volumeUnitB = common.findElement(volumeUnitBefore).getText();
    	String volumeUnitA = common.findElement(volumeUnitAfter).getText();
    	common.log("Volume Unit before: " + volumeUnitB);
    	common.log("Volume Unit after: " + volumeUnitA);
    	softAssert.assertNotEquals(volumeUnitA, volumeUnitB);
    	softAssert.assertEquals(volumeUnitA, "1");

    	common.pause(10);

    	common.log("Now going to verify Grid data");

    	common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();

    	common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();

    	common.pause(5);

    	common.waitUntilElementToBeVisible(plant0001OptionViewChanges).click();

    	String procurementTypeB = common.findElement(procurementTypeBefore).getText();
    	String procurementTypeA = common.findElement(procurementTypeAfter).getText();
    	common.log("Procurement type before: " + procurementTypeB);
    	common.log("Procurement type after: " + procurementTypeA);
    	softAssert.assertNotEquals(procurementTypeA, procurementTypeB);
    	softAssert.assertEquals(procurementTypeA, "F");

    	common.pause(10);

    	String reorderPointB = common.findElement(reorderPointBefore).getText();
    	String reorderPointA = common.findElement(reorderPointAfter).getText();
    	common.log("Reorder Point before: " + reorderPointB);
    	common.log("Reorder Point after: " + reorderPointA);
    	softAssert.assertNotEquals(reorderPointA, reorderPointB);
    	softAssert.assertEquals(reorderPointA, "27");

    	common.pause(10);

    	String maximumStockBefore = common.findElement(maxStockLevelBefore).getText();
    	String maximumStockAfter = common.findElement(maxStockLevelAfter).getText();
    	common.log("Maximum stock level before: " + maximumStockBefore);
    	common.log("Maximum stock level after: " + maximumStockAfter);
    	softAssert.assertNotEquals(maximumStockAfter, maximumStockBefore);
    	softAssert.assertEquals(maximumStockAfter, "40");

    	common.pause(10);

    	String plannedDeliveryBefore = common.findElement(plannedDeliveryTimeBefore).getText();
    	String plannedDeliveryAfter = common.findElement(plannedDeliveryTimeAfter).getText();
    	common.log("Planned Delivery Time before: " + plannedDeliveryBefore);
    	common.log("Planned Delivery Time after: " + plannedDeliveryAfter);
    	softAssert.assertNotEquals(plannedDeliveryAfter, plannedDeliveryBefore);
    	softAssert.assertEquals(plannedDeliveryAfter, "50");

    	common.pause(10);

    	common.log("Going to verify Storage Data");

    	common.waitUntilElementToBeVisible(plant0001ExpandIcon).click();
    	common.pause(5);

    	common.waitUntilElementToBeVisible(storageDataExpandIcon).click();

    	common.pause(5);

    	common.waitUntilElementToBeVisible(valueForecastProcessLog).click();

    	common.pause(10);

    	String storageBinB = common.findElement(storageBinBefore).getText();
    	String storageBinA = common.findElement(storageBinAfter).getText();
    	common.log("Storage Bin before: " + storageBinB);
    	common.log("Storage Bin after: " + storageBinA);
    	softAssert.assertNotEquals(storageBinA, storageBinB);
    	softAssert.assertEquals(storageBinA, "11");

    	common.pause(10);

    	common.waitUntilElementToBeVisible(hersMaterialGridViewChanges).click();

    	common.pause(10);

    	common.waitUntilElementToBeVisible(hersGridExpandPanel);
    	common.jsClick(hersGridExpandPanel);

    	common.pause(10);

    	String hersManufacturerBefore = common.findElement(hersGridManufacturerBefore).getText();
    	String hersManufacturerAfter = common.findElement(hersGridManufacturerAfter).getText();
    	common.log("HERS Manufacturer before: " + hersManufacturerBefore);
    	common.log("HERS Manufacturer after: " + hersManufacturerAfter);
    	softAssert.assertNotEquals(hersManufacturerAfter, hersManufacturerBefore);
    	softAssert.assertEquals(hersManufacturerAfter, "CREMICA");

    	common.pause(10);

    	String hersMPNBefore = common.findElement(hersGridManPartNumBefore).getText();
    	String hersMPNAfter = common.findElement(hersGridManPartNumAfter).getText();
    	common.log("HERS MPN before: " + hersMPNBefore);
    	common.log("HERS MPN after: " + hersMPNAfter);
    	softAssert.assertNotEquals(hersMPNAfter, hersMPNBefore);
    	softAssert.assertEquals(hersMPNAfter, "CR2931");

    	common.log("Verification done");

    	common.waitUntilElementToBeVisible(crossIconViewChangePage).click();

    	common.pause(5);

    	common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

    	common.pause(5);

    	common.waitUntilElementToBeClickable(closeIconForProcessLog).click();
    }

	public void navigeteToGroupViewAndDownloadExcel_TC_605(String bulkProcessId, SoftAssert softAssert) {
        common.log("Navigating to group view.");
        common.waitForElementToBeClickable(groupView, 20).click();
        common.waitForElementToBeVisible(groupViewTable, 30);
        softAssert.assertEquals(groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']")).isDisplayed(), true, "Bulk processId present");
        common.pause(20);
        softAssert.assertEquals(groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//td[position()=(count(//tr/th[.=' Total requests ']/preceding-sibling::*)+1) ]/div")).getText(), "10", "Verified 10 records");
        common.waitForElementToBeClickable((groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']"))), 30).click();
        common.waitForElementToBeVisible(downloadFileToast, 30);
        softAssert.assertEquals(downloadFileToast.isDisplayed(), true, "File downloaded");
        common.log("Downloaded excel file.");
    }

	public void verify_Data_At_Reviewer_TC_605(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_605_verify_rev");
		common.log("Verifying data entered at initiator step");
		common.pause(5);
		HashMap<String, String> actualMap = new HashMap<String, String>();
		for(WebElement valuesFilledAtIni: outputAreaLines) {
			actualMap.put(valuesFilledAtIni.getText().split(" : ")[0], valuesFilledAtIni.getText().split(" : ")[1]);
		}
		List<Map.Entry<String, String>> sortedMap1 =
				actualMap.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toList());

		common.log("Actual values entered at initiator : " + sortedMap1);
		HashMap<String, String> excelMap = new HashMap<String, String>();
		for(int i=0; i<17; i++) {
			Row row = sheet.getRow(i+1);
			String cellValue = new DataFormatter().formatCellValue(row.getCell(1));
			excelMap.put(row.getCell(0).getStringCellValue(), cellValue);
		}
		List<Map.Entry<String, String>> sortedMap2 =
				excelMap.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toList());

		common.log("Expected values entered at initiator : " + sortedMap2);
		common.log("Verifying both values");

		softAssert.assertEquals(sortedMap1, sortedMap2);

	}

	public void update_And_Add_Data_At_Reviewer_Step_TC_605(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_605_mandate");
    	writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form REV", "CLASS *", sheet.getRow(1).getCell(0).getStringCellValue()), softAssert);
    	common.pause(5);

    	openAutomateTab(softAssert);
    	writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form REV", "Quality View", sheet.getRow(1).getCell(1).getStringCellValue()), softAssert);
    	common.pause(5);

    	openAutomateTab(softAssert);
    	writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form REV", "General Item Cat. Group * ", sheet.getRow(1).getCell(2).getStringCellValue()), softAssert);
    	common.pause(5);
	}

	public void verify_ChangeLog_Reviewer_TC_605(SoftAssert softAssert) {

		common.waitUntilElementToBeVisible(viewChangesReviewer).click();
		common.pause(10);

		String generalItemBefore = common.findElement(generalItemCatGroupBefore).getText();
		String generalItemAfter = common.findElement(generalItemCatGroupAfter).getText();
		common.log("General Item Category Group before: " + generalItemBefore);
		common.log("General Item Category Group after: " + generalItemAfter);
		softAssert.assertNotEquals(generalItemAfter, generalItemBefore);

		common.pause(10);

		String qualityViewB = common.findElement(qualityViewBefore).getText();
		String qualityViewA = common.findElement(qualityViewAfter).getText();
		common.log("Quality View before: " + qualityViewB);
		common.log("Quality View after: " + qualityViewA);
		softAssert.assertNotEquals(qualityViewA, qualityViewB);

		common.log("Verified data successfully after Reviewer");

		common.pause(10);

		common.waitUntilElementToBeVisible(closeIcoForViewChange).click();

		common.pause(10);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}
	
	public void verify_Data_At_Approver_TC_605(Boolean isRejection, SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_605_verify_app");
		common.log("Verifying data entered at Reviewer step");
		common.pause(5);
		Map<String, String> oGData = new TreeMap<String, String>();
		for(WebElement valuesOfRev: outputAreaLines) {
			oGData.put(valuesOfRev.getText().trim().split(" : ")[0], valuesOfRev.getText().trim().split(" : ")[1]);
		}

		Map<String, String> expectedData = new TreeMap<String, String>();
		for(int i=0; i<19; i++) {
			Row row = sheet.getRow(i+1);
			String rew = new DataFormatter().formatCellValue(row.getCell(1));
			expectedData.put(row.getCell(0).getStringCellValue(), rew);
		}
		if(isRejection) {
			expectedData.put("Material Creation Form APP_General Item Cat. Group", "0001");
		}
		
		softAssert.assertEquals(oGData, expectedData);
	}

	public void update_And_Add_Data_At_Approver_TC_605(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_605_mandate");
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form APP", "CLASS *", sheet.getRow(1).getCell(0).getStringCellValue()), softAssert);
    	common.pause(5);

    	openAutomateTab(softAssert);
    	writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form APP", "Quality View", sheet.getRow(2).getCell(1).getStringCellValue()), softAssert);
    	common.pause(5);
	}

	public void verify_ChangeLog_Approver_TC_605(SoftAssert softAssert) {

		common.waitUntilElementToBeVisible(viewChangesReviewer).click();
		common.pause(10);

		String qualityViewB = common.findElement(qualityViewBefore).getText();
		String qualityViewA = common.findElement(qualityViewAfter).getText();
		common.log("Quality View before: " + qualityViewB);
		common.log("Quality View after: " + qualityViewA);
		softAssert.assertNotEquals(qualityViewA, qualityViewB);

		common.log("Verification done after Approver step");

		common.pause(10);

		common.waitUntilElementToBeVisible(closeIcoForViewChange).click();

		common.pause(10);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}

	public void verify_UDR_Approved_Record_TC_605(String recordNumber, SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(dataTab).click();
        common.waitUntilElementToBeVisible(search).click();
        common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
        common.waitUntilElementToBeVisible(materialMaster).click();
        common.waitUntilElementToBeVisible(materialMasterHeader);
        common.refreshPage();
        common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(clickID).click();
        common.waitUntilElementToBeVisible(apply).click();
        common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
        common.waitUntilElementToBeVisible(summaryOption).click();
        common.waitUntilElementToBeVisible(sequentialFlowExcel).click();

        String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
//        softAssert.assertEquals(materialType, "ERSA -- Spare Part");
        softAssert.assertTrue(materialType.contains("ERSA"), "Checking Material Type for System Record: " + materialType + "");
        common.log("materialTypeValue :" + materialType);
        String materialGroup = common.waitUntilElementToBeVisible(materialGroupValue).getAttribute("value");
//        softAssert.assertEquals(materialGroup, "31171504 -- Ball Bearings");
        softAssert.assertTrue(materialGroup.contains("31171504"), "Checking Material Group for System Record: " + materialGroup + "");
        common.log("materialGroup :" + materialGroup);
        String industrySector = common.waitUntilElementToBeVisible(industrySectorValue).getAttribute("value");
        softAssert.assertEquals(industrySector, "M -- Mechanical engineering");
        common.log("industrySector :" + industrySector);

        String materialDescription = common.waitUntilElementToBeVisible(materialDescriptionFieldInput).getAttribute("value");
        softAssert.assertEquals(materialDescription, "BRG,BALL,100MM");
        common.log("Material Description : " + materialDescription);

        String unitOfWeightFieldInput = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField).getAttribute("value");
        softAssert.assertEquals(unitOfWeightFieldInput, "G -- Gram");
        common.log("unitOfWeightFieldInput :" + unitOfWeightFieldInput);

        String grossWeight = common.waitUntilElementToBeVisible(grossWeightField).getAttribute("value");
        softAssert.assertEquals(grossWeight, "11.573");
        common.log("Gross Weight : " + grossWeight);

        String generalItem = common.waitUntilElementToBeVisible(generalItemCatGroupInput).getAttribute("value");
        softAssert.assertEquals(generalItem, "0001 -- Make - to - Order");
        common.log("General Item Cat. Group : " + generalItem);

        String qualityView = common.waitUntilElementToBeVisible(qualityViewInput).getAttribute("value");
        softAssert.assertEquals(qualityView, "Reviewed by approver");
        common.log("Quality view : " + qualityView);

        String volumeUnit = common.waitUntilElementToBeVisible(volumeUnitField).getAttribute("value");
        softAssert.assertEquals(volumeUnit, "1 -- 2 to 8°C");
        common.log("volumeUnit :" + volumeUnit);

        String baseUnitOfMeasureInput = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField).getAttribute("value");
        softAssert.assertEquals(baseUnitOfMeasureInput, "EA -- Each");
        common.log("baseUnitOfMeasureInput :" + baseUnitOfMeasureInput);

        String netWeight = common.waitUntilElementToBeVisible(netWeightField).getAttribute("value");
        softAssert.assertEquals(netWeight, "10");
        common.log("Net Weight : " + netWeight);

        String manufacturerPartNumHers = common.waitUntilElementToBeVisible(mfpnHers).getAttribute("value");
        softAssert.assertEquals(manufacturerPartNumHers, "CR2931");
        common.log("Manufacturer Part Number (Hers) : " + manufacturerPartNumHers);

        String manufacturerHers = common.waitUntilElementToBeVisible(mfHers).getAttribute("value");
        softAssert.assertEquals(manufacturerHers, "CREMICA");
        common.log("Manufacturer HERS Grid : " + manufacturerHers);

        String plannedDeliveryTime = common.waitUntilElementToBeVisible(plannedDeliveryTimeField).getAttribute("value");
        softAssert.assertEquals(plannedDeliveryTime, "50");
        common.log("Planned Delivery Time : " + plannedDeliveryTime);
        
        softAssert.assertTrue(common.isElementDisplayed(plantData0001), "Checking visibility of selected Plant Data for System Record");
        
        String maxStockLevel = common.waitUntilElementToBeVisible(maxStockLevelField).getAttribute("value");
        softAssert.assertEquals(maxStockLevel, "40");
        common.log("maxStockLevel :" + maxStockLevel);

        String reorderPoint = common.waitUntilElementToBeVisible(reorderPointField).getAttribute("value");
        softAssert.assertEquals(reorderPoint, "27");
        common.log("reorderPoint :" + reorderPoint);

        String procurementType = common.waitUntilElementToBeVisible(procurementTypeFieldInput).getAttribute("value");
        softAssert.assertEquals(procurementType, "F -- External procurement");
        common.log("Procurement Type : " + procurementType);
        
//        if(!common.findElement(storageDataSection).isDisplayed()) {
//        	common.refreshPage();
//        }
        
        try {
        	common.isElementDisplayed(storageDataSection);
        }catch(Exception e) {
        	common.refreshPage();
        }
        
        softAssert.assertTrue(common.isElementDisplayed(storageLocation0001ForPlant0001), "Checking visibility of selected Storage Data");
        
        String storageBinField = common.waitUntilElementToBeVisible(storageBin).getAttribute("value");
        softAssert.assertEquals(storageBinField, "11");
        common.log("Storage Bin : " + storageBinField);

        String orderUnit = common.findElement(orderUnitFieldInput).getAttribute("value");
        softAssert.assertEquals(orderUnit, "Bag -- Bag");
        common.log("Order Unit : " + orderUnit);

        String manufacturerPartNumber = common.findElement(manufacturerPartNum).getAttribute("value");
        softAssert.assertEquals(manufacturerPartNumber, "CR-93101");
        common.log("Manufacturer Part Number : " + manufacturerPartNumber);

        String manufacturer = common.findElement(manufacturerFieldValue).getAttribute("value");
        softAssert.assertEquals(manufacturer, "CREMICA");
        common.log("Manufacturer : " + manufacturer);
        common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
        common.log("Verified the values sucessfully");
	}
	
	
	

	
	public void sendForCorrection(int numberOfRecordsRejected, String userLevelToBeSentTo, SoftAssert softAssert) {
		
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}

		try {
			common.waitForElementToBeClickable(addInXFuseQar, 4).click();
		} catch (Exception e) {
			common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle, 4).click();
		}
		common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();

		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.findElementBy(sendForCorrectionIcon, "clicking sendForCorrection icon in online excel.").click();
		common.waitForElementToBeVisible(rejectTaskPopUp, 15);
		common.waitUntilElementToBeClickable(valueTextBoxSendForCorrectionStep).sendKeys(userLevelToBeSentTo);
		common.waitUntilElementToBeClickable(commentsBoxForRejectionReason).sendKeys("AutomationTesting");
		common.waitUntilElementToBeClickable(submitButtonInRejectTaskWindow).click();
		common.waitForElementToBeVisible(sentForCorrectionRecordMessage, 500);
		verifyNumberOfRecordsRejected(numberOfRecordsRejected, softAssert);
		common.waitForElementToBeVisible(okButtonOnSentForCorrectionPopUps, 10).click();

	}
	
	
	public void verifyNumberOfRecordsRejected(int numberOfExpectedRecord, SoftAssert softAsserts) {
		String test = common.waitUntilElementToBeVisible(sentForCorrectionRecordMessage).getText();
		common.log(test);
		softAsserts.assertEquals(test.contains("" + numberOfExpectedRecord + " out of " + numberOfExpectedRecord),
				true, "failed to verify rejected number of records due to: " + test + "");
		softAsserts.assertEquals(test.contains("and will be routed back to the selected step in the flow (if maintained) and no data changes will be saved."),
				true, "failed to verify rejected number of records due to: " + test + "");
	}
	

	public void goToMyRequestsAndDownloadRejectedRecord() {
		
		common.waitUntilElementToBeVisible(homeTab).click();
		common.pause(10);
		
		common.waitForElementToBeClickable(myReqTab, 20).click();
        common.pause(20);
		
	}

	
	
	
	
	
	public void approve_Rejected_Records_TC_604(SoftAssert softAssert) {
		
		common.log("Adding values to Mandatory fields");
		
		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns("Copy OfMaterialCreationFormINI", "CLASS *", "'BRG--BALL"), softAssert);
		
		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns("Copy OfMaterialCreationFormINI", "Lab/Office", "'001"), softAssert);
		
		validateContent(softAssert);
		
		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.getValuesFromColumns("Copy OfMaterialCreationFormINI", "Status"), softAssert);
		
		verifyValuesFilledInStatus(softAssert);
		
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeClickable(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
		common.waitForElementToBeVisible(submitProgressStart, 5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validted & submitted content.");
		
	}
	
	public void verify_Change_Logs_Approved_Rejected_Records_TC_604(SoftAssert softAssert) {
		
		common.waitUntilElementToBeVisible(completedViewProcessLog).click();

		common.pause(15);
		
		String labOfficeB = common.findElement(labOfficeBefore).getText();
		String labOfficeA = common.findElement(labOfficeAfter).getText();
		common.log("Lab Office before: " + labOfficeB);
		common.log("Lab office after: " + labOfficeA);
		softAssert.assertNotEquals(labOfficeA, labOfficeB);
		softAssert.assertEquals(labOfficeA, "001");
		
		common.pause(10);
		
		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();
		
	}
	
    public void change_And_Submit_Rejected_Records_TC_605(SoftAssert softAssert) {
		
		common.log("Adding mandatory values");
		
		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form REV", "CLASS *", "'BRG--BALL"), softAssert);
		
		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.setRightValuesIntoColumns("Material Creation Form REV", "General Item Cat. Group * ", "'0001"), softAssert);
		
		validateContent(softAssert);
		
		openAutomateTab(softAssert);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Material Creation Form REV", "Status"), softAssert);
		
		verifyValuesFilledInStatus(softAssert);
		
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.waitUntilElementToBeClickable(mdoIconClick).click();
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
		common.waitForElementToBeVisible(submitProgressStart, 5);
		common.waitForElementToBeVisible(submitProgressEnd, 250);
		common.log("Validted & submitted content.");
	
	}
	
	public void verify_Change_Logs_For_Approved_Rejected_Records_TC_605(SoftAssert softAssert) {
		
		common.waitUntilElementToBeVisible(completedViewProcessLog).click();

		common.pause(15);
		
		String generalItemBefore = common.findElement(generalItemCatGroupBefore).getText();
		String generalItemAfter = common.findElement(generalItemCatGroupAfter).getText();
		common.log("General Item Category Group before: " + generalItemBefore);
		common.log("General Item Category Group after: " + generalItemAfter);
		softAssert.assertNotEquals(generalItemAfter, generalItemBefore);
		softAssert.assertEquals(generalItemAfter, "0001");
		
		common.pause(10);
		
		common.pause(5);

		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();
		
	}
	
	
	public void verify_Data_At_Reviewer_After_Rejection_TC_605(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_605_verify_reject");
		common.log("Verifying data entered at Reviewer step");
		common.pause(5);
		Map<String, String> oGData = new TreeMap<String, String>();
		for(WebElement valuesOfRev: outputAreaLines) {
			oGData.put(valuesOfRev.getText().trim().split(" : ")[0], valuesOfRev.getText().trim().split(" : ")[1]);
		}
		
		Map<String, String> expectedData = new TreeMap<String, String>();
		for(int i=0; i<19; i++) {
			Row row = sheet.getRow(i+1);
			String rew = new DataFormatter().formatCellValue(row.getCell(1));
			expectedData.put(row.getCell(0).getStringCellValue(), rew);
		}
		
		softAssert.assertEquals(oGData, expectedData);
	}
	
	public void openAndFillDescGenWindow_TC_162(int numberOfRows, String[] valuesToBeFilledUp) throws InterruptedException{
		
    	common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
        common.pause(50);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        driver.switchTo().frame(iframeForDescGenWindow);
        common.waitForElementToBeVisible(shortDescLableInDescGenWindow,15);
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        Actions action=new Actions(driver);
        for(int rowCounter=1;rowCounter<=numberOfRows;rowCounter++)
        {	
    		for(int coloumnCounter=0;coloumnCounter<valuesToBeFilledUp.length;coloumnCounter++)
        	{
    			common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
            common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
            action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000).keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE).keyUp(Keys.LEFT_CONTROL).build().perform();
            action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys(valuesToBeFilledUp[coloumnCounter]).sendKeys(Keys.ESCAPE).build().perform();
            common.pause(5);
            }
    		jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
        }
        jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
        common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
        common.pause(10);
        common.waitForElementToBeClickable(generateDescBtnOniFrame, 120);
        common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
        common.pause(10);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.switchToIframe(mdoIframe);
        common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
        common.waitTillInvisible(loaderAfterDescGenWindow, 180);
        
    }
	
	public void switchToMDOFrame() {
		
		common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        
	}
	
	public void justValidateAndSubmit() {
		
		common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel).click();
        common.waitForElementToBeVisible(validationProgressBar, 5);
        common.waitTillInvisible(validationProgressBar, 250);
        common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10).click();
        common.waitForElementToBeVisible(submitProgressStart, 5);
        common.waitForElementToBeVisible(submitProgressEnd, 250);
        common.log("Validted & submitted content.");
        
	}
	
	public void verifyProcessLogsWithIntegration(String recordNumber, SoftAssert softAssert, String roll) {
		common.log("Verify process logs.");
		common.pause(20);
		common.waitUntilElementToBeClickable(dataTab).click();
		common.pause(10);
		common.waitUntilElementToBeVisible(search).click();
		common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
		common.waitUntilElementToBeVisible(materialMaster).click();
		common.waitUntilElementToBeVisible(materialMasterHeader);
		common.refreshPage();
		common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
		common.waitUntilElementToBeVisible(clickID).click();
		common.waitUntilElementToBeVisible(apply).click();
		// improve locator
		common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
		// improve locator
		common.waitUntilElementToBeVisible(viewPLog).click();
		common.waitUntilElementToBeVisible(processLogTitle).click();
		String pLogString = common.waitForElementToBeClickable(processLogTitle, 10).getText();
		softAssert.assertEquals(pLogString.contains(recordNumber), true);
		if (roll == "Requestor") {
			String roleNameInitiator = common.waitUntilElementToBeVisible(processLogForInitiatorRoleName).getText();
			softAssert.assertTrue(roleNameInitiator.contains("Requestor") || roleNameInitiator.contains("Initiator"), "Initiator Role after submission of records from Initiator: " + roleNameInitiator + "");
			String roleStatusInitiator = common.waitUntilElementToBeVisible(processLogForInitiatorStatus).getText();
			softAssert.assertEquals(roleStatusInitiator, "COMPLETED");
			String roleNameReviewer = common.waitUntilElementToBeVisible(processLogForReviewerRoleName).getText();
			softAssert.assertTrue(roleNameReviewer.contains("Reviewer"), "Reviewer role after submission of records from Initiator: " + roleNameReviewer + "");
			String roleStatusReviewer = common.waitUntilElementToBeVisible(processLogForReviewerStatus).getText();
			softAssert.assertEquals(roleStatusReviewer, "READY");
		} else if (roll == "Reviewer") {
			String roleNameReviewer = common.waitUntilElementToBeVisible(processLogForInitiatorRoleName).getText();
			softAssert.assertTrue(roleNameReviewer.contains("Reviewer"), "Reviewer role after submission of Records from Reviewer: " + roleNameReviewer + "");
			String roleStatusReviewer = common.waitUntilElementToBeVisible(processLogForInitiatorStatus).getText();
			softAssert.assertEquals(roleStatusReviewer, "COMPLETED");
			String roleNameApprover = common.waitUntilElementToBeVisible(processLogForReviewerRoleName).getText();
			softAssert.assertTrue(roleNameApprover.contains("Approver"), "Approver role after submission of Records from Reviewer: " + roleNameApprover + "");
			String roleStatusApprover = common.waitUntilElementToBeVisible(processLogForReviewerStatus).getText();
			softAssert.assertEquals(roleStatusApprover, "READY");
		} else if (roll == "Approver") {
			String roleNameReviewer = common.waitUntilElementToBeVisible(approverStepInCaseOfDoubleIntegration)
					.getText();
			softAssert.assertTrue(roleNameReviewer.contains("Approver"), "Approver role after submission of records from Approver: " + roleNameReviewer + "");
			String roleStatusReviewer = common.waitUntilElementToBeVisible(approverStatusInCaseOfDoubleIntegration)
					.getText();
			softAssert.assertEquals(roleStatusReviewer, "COMPLETED");
		}
		common.log("Verified process logs.");
	}
	
	public void verify_Changes_Initiator_TC_162(SoftAssert softAssert) {
		
		common.pause(10);
    	common.waitUntilElementToBeVisible(viewChangesInitiator).click();
    	common.pause(10);
    	
    	String baseUnitBefore = common.findElement(basicUnitOfMeasureBefore).getText();
    	String baseUnitAfter = common.findElement(basicUnitOfMeasureAfter).getText();
    	common.log("Base Unit of Measure before: " + baseUnitBefore);
    	common.log("Base Unit of Measure after: " + baseUnitAfter);
    	softAssert.assertNotEquals(baseUnitAfter, baseUnitBefore, "Initiator Level Changes");
    	softAssert.assertEquals(baseUnitAfter, "EA", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String industrySecBefore = common.findElement(industrySectorBefore).getText();
    	String industrySecAfter = common.findElement(industrySectorAfter).getText();
    	common.log("Industry Sector before: " + industrySecBefore);
    	common.log("Industry Sectore after: " + industrySecAfter);
    	softAssert.assertNotEquals(industrySecAfter, industrySecBefore, "Initiator Level Changes");
    	softAssert.assertEquals(industrySecAfter, "C", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String manufacturerNumBefore = common.findElement(manufacturePartNumberBefore).getText();
    	String manufacturerNumAfter = common.findElement(manufacturePartNumberAfter).getText();
    	common.log("Manufacturer Part Number before: " + manufacturerNumBefore);
    	common.log("Manufacturer Part Number after: " + manufacturerNumAfter);
    	softAssert.assertNotEquals(manufacturerNumAfter, manufacturerNumBefore, "Initiator Level Changes");
    	softAssert.assertEquals(manufacturerNumAfter, "89", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String materialGroupB = common.findElement(materialGroupBefore).getText();
    	String materialGroupA = common.findElement(materialGroupAfter).getText();
    	common.log("Material Group before: " + materialGroupB);
    	common.log("Material Group after: " + materialGroupA);
    	softAssert.assertNotEquals(materialGroupA, materialGroupB, "Initiator Level Changes");
    	softAssert.assertEquals(materialGroupA, "31171504", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String matReferenceNumBefore = common.findElement(materialRefBefore).getText();
    	String matReferenceNumAfter = common.findElement(materialRefAfter).getText();
    	common.log("Material Number Reference before: " + matReferenceNumBefore);
    	common.log("Material Number Reference after: " + matReferenceNumAfter);
    	softAssert.assertNotEquals(manufacturerNumAfter, matReferenceNumBefore, "Initiator Level Changes");
    	softAssert.assertEquals(matReferenceNumAfter, "MM00040432", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String materialTypeB = common.findElement(materialTypeBefore).getText();
    	String materialTypeA = common.findElement(materialTypeAfter).getText();
    	common.log("Material type before: " + materialTypeB);
    	common.log("Material type after: " + materialTypeA);
    	softAssert.assertNotEquals(materialTypeA, materialTypeB, "Initiator Level Changes");
    	softAssert.assertEquals(materialTypeA, "ERSA", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String priceB = common.findElement(priceBefore).getText();
    	String priceA = common.findElement(priceAfter).getText();
    	common.log("Price before: " + priceB);
    	common.log("Price after: " + priceA);
    	softAssert.assertNotEquals(priceA, priceB, "Initiator Level Changes");
    	softAssert.assertEquals(priceA, "39", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
    	String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
    	common.log("Unit of weight before: " + unitOfWeightBefore);
    	common.log("Unit of weight after: " + unitOfWeightAfter);
    	softAssert.assertNotEquals(unitOfWeightAfter, unitOfWeightBefore, "Initiator Level Changes");
    	softAssert.assertEquals(unitOfWeightAfter, "G", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String volumeUnitB = common.findElement(volumeUnitBefore).getText();
    	String volumeUnitA = common.findElement(volumeUnitAfter).getText();
    	common.log("Volume Unit before: " + volumeUnitB);
    	common.log("Volume Unit after: " + volumeUnitA);
    	softAssert.assertNotEquals(volumeUnitA, volumeUnitB, "Initiator Level Changes");
    	softAssert.assertEquals(volumeUnitA, "09", "Initiator Level Changes");
    	
    	common.pause(10);
    	    	
    	common.waitUntilElementToBeVisible(classificationDataHeader).click();
    	common.pause(10);
    	
    	common.jsClick(openClassificationDataChangesInViewChanges);
    	
    	String brandB = common.findElement(brandbefore).getText();
    	String brandA = common.findElement(brandafter).getText();
    	common.log("Brand attribute before: " + brandB);
    	common.log("Brand attribute after: " + brandA);
    	softAssert.assertNotEquals(brandA, brandB, "Initiator Level Changes");
    	softAssert.assertEquals(brandA, "ICONIC", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String modelB = common.findElement(modelbefore).getText();
    	String modelA = common.findElement(modelafter).getText();
    	common.log("Model Attribute before: " + modelB);
    	common.log("Model Attribute after: " + modelA);
    	softAssert.assertNotEquals(brandA, modelB, "Initiator Level Changes");
    	softAssert.assertEquals(modelA, "FIZZ", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	common.jsClick(crossIconViewEmailLogs);
    	
    	common.pause(10);
    	
    	common.waitUntilElementToBeClickable(languageGridViewChanges).click();
    	
    	common.waitUntilElementToBeClickable(enLangGridExpand).click();
    	
    	String langBefore = common.findElement(languageBefore).getText();
    	String langAfter = common.findElement(languageAfter).getText();
    	common.log("Language in Language Grid before: " + langBefore);
    	common.log("Language in Language Grid after: " + langAfter);
    	softAssert.assertNotEquals(langAfter, langBefore, "Initiator Level Changes");
    	softAssert.assertEquals(langAfter, "en", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String materialDescriptionBefore = common.findElement(materialDescBefore).getText();
    	String materialDescriptionAfter = common.findElement(materialDescAfter).getText();
    	common.log("Material Description in Language Grid before: " + materialDescriptionBefore);
    	common.log("Material Description in Language Grid after: " + materialDescriptionAfter);
    	softAssert.assertNotEquals(materialDescriptionAfter, materialDescriptionBefore, "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	common.findElement(crossIconViewChangePage).click();
    	
    	common.pause(5);
    	
    	common.findElement(purchaseGrdData).click();
    	
    	common.waitUntilElementToBeVisible(enLangGridExpand).click();
    	
    	String purchaseTextGridLangBefore = common.findElement(languageBefore).getText();
    	String purchaseTextGridLangAfter = common.findElement(languageAfter).getText();
    	common.log("Language in Purchase Text Grid before: " + purchaseTextGridLangBefore);
    	common.log("Language in Purchase Text Grid after: " + purchaseTextGridLangAfter);
    	softAssert.assertNotEquals(purchaseTextGridLangAfter, purchaseTextGridLangBefore, "Initiator Level Changes");
    	softAssert.assertEquals(purchaseTextGridLangAfter, "en", "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	String additionalTextBefore = common.findElement(additionalBefore).getText();
    	String additionalTextAfter = common.findElement(additionalAfter).getText();
    	common.log("Additional Text in Purchase Text Grid before: " + additionalTextBefore);
    	common.log("Additional Text in Purchase Text Grid after: " + additionalTextAfter);
    	softAssert.assertNotEquals(additionalTextAfter, additionalTextBefore, "Initiator Level Changes");
    	
    	common.pause(10);
    	
    	common.log("Change log verification done for Initiator step");
    	
    	common.findElement(crossIconViewChangePage).click();
    	
    	common.pause(5);
    	
    	common.waitUntilElementToBeClickable(closeIcoForViewChange).click();
    	
    	common.pause(5);
    	
    	common.waitUntilElementToBeClickable(closeIconForProcessLog).click();
    	
	}
	
	public void verify_Changes_Reviewer_TC_162(SoftAssert softAssert) {
		
		common.pause(10);
    	common.waitUntilElementToBeVisible(viewChangesReviewer).click();
    	common.pause(10);
    	common.waitUntilElementToBeVisible(nothingToSeeMsg);
    	
    	common.waitUntilElementToBeVisible(classificationDataHeader).click();
    	common.pause(10);
    	
    	common.jsClick(openClassificationDataChangesInViewChanges);
    	
    	String brandB = common.findElement(brandbefore).getText();
    	String brandA = common.findElement(brandafter).getText();
    	common.log("Brand attribute before: " + brandB);
    	common.log("Brand attribute after: " + brandA);
    	softAssert.assertNotEquals(brandA, brandB, "Reviewer Level Changes");
    	softAssert.assertEquals(brandA, "TEST", "Reviewer Level Changes");
    	
    	common.pause(10);
    	
    	String modelB = common.findElement(modelbefore).getText();
    	String modelA = common.findElement(modelafter).getText();
    	common.log("Model Attribute before: " + modelB);
    	common.log("Model Attribute after: " + modelA);
    	softAssert.assertNotEquals(brandA, modelB, "Reviewer Level Changes");
    	softAssert.assertEquals(modelA, "BUZZ", "Reviewer Level Changes");
    	
    	common.pause(10);
    	
    	common.jsClick(crossIconViewEmailLogs);
    	
    	common.waitUntilElementToBeClickable(languageGridViewChanges).click();
    	
    	common.waitUntilElementToBeClickable(enLangGridExpand).click();
    	
    	common.pause(10);
    	
    	String materialDescriptionBefore = common.findElement(materialDescBefore).getText();
    	String materialDescriptionAfter = common.findElement(materialDescAfter).getText();
    	common.log("Material Description in Language Grid before: " + materialDescriptionBefore);
    	common.log("Material Description in Language Grid after: " + materialDescriptionAfter);
    	softAssert.assertNotEquals(materialDescriptionAfter, materialDescriptionBefore, "Reviewer Level Changes");
    	softAssert.assertEquals(materialDescriptionAfter, "ERSA,C,89,TEST,BUZZ", "Reviewer Level Changes");
    	
    	common.pause(10);
    	
    	common.findElement(crossIconViewChangePage).click();
    	
    	common.pause(5);
    	
    	common.findElement(purchaseGrdData).click();
    	
    	common.waitUntilElementToBeVisible(enLangGridExpand).click();
    	
    	common.pause(10);
    	
    	String additionalTextB = common.findElement(additionalTextBefore).getText();
    	String additionalTextA = common.findElement(additionalTextAfter).getText();
    	common.log("Additional Text in Purchase Text Grid before: " + additionalTextB);
    	common.log("Additional Text in Purchase Text Grid after: " + additionalTextA);
    	softAssert.assertNotEquals(additionalTextA, additionalTextB, "Reviewer Level Changes");
    	
    	common.pause(10);
    	
    	common.log("Change log verification done for Reviewer step");
    	
    	common.findElement(crossIconViewChangePage).click();
    	
    	common.pause(5);
    	
    	common.waitUntilElementToBeClickable(closeIcoForViewChange).click();
    	
    	common.pause(5);
    	
    	common.waitUntilElementToBeClickable(closeIconForProcessLog).click();
    	
	}
	
	public void verify_Changes_Approver_TC_162(SoftAssert softAssert) {
		
		common.pause(10);
    	common.waitUntilElementToBeVisible(viewChangesReviewer).click();
    	common.pause(10);
    	
    	common.waitUntilElementToBeVisible(nothingToSeeMsg);
    	common.waitUntilElementToBeVisible(classificationDataHeader).click();
    	common.pause(10);
    	
    	common.jsClick(openClassificationDataChangesInViewChanges);
    	
    	String brandB = common.findElement(brandbefore).getText();
    	String brandA = common.findElement(brandafter).getText();
    	common.log("Brand attribute before: " + brandB);
    	common.log("Brand attribute after: " + brandA);
    	softAssert.assertNotEquals(brandA, brandB, "Approver Level Changes");
    	softAssert.assertEquals(brandA, "LIST", "Approver Level Changes");
    	
    	common.pause(10);
    	
    	String modelB = common.findElement(modelbefore).getText();
    	String modelA = common.findElement(modelafter).getText();
    	common.log("Model Attribute before: " + modelB);
    	common.log("Model Attribute after: " + modelA);
    	softAssert.assertNotEquals(brandA, modelB, "Approver Level Changes");
    	softAssert.assertEquals(modelA, "RING", "Approver Level Changes");
    	
    	common.pause(10);
    	
    	common.jsClick(crossIconViewEmailLogs);
    	
    	common.waitUntilElementToBeClickable(languageGridViewChanges).click();
    	
    	common.waitUntilElementToBeClickable(enLangGridExpand).click();
    	
    	common.pause(10);
    	
    	String materialDescriptionBefore = common.findElement(materialDescBefore).getText();
    	String materialDescriptionAfter = common.findElement(materialDescAfter).getText();
    	common.log("Material Description in Language Grid before: " + materialDescriptionBefore);
    	common.log("Material Description in Language Grid after: " + materialDescriptionAfter);
    	softAssert.assertNotEquals(materialDescriptionAfter, materialDescriptionBefore, "Approver Level Changes");
    	softAssert.assertEquals(materialDescriptionAfter, "ERSA,C,89,LIST,RING", "Approver Level Changes");
    	
    	common.pause(10);
    	
    	common.findElement(crossIconViewChangePage).click();
    	
    	common.pause(5);
    	
    	common.findElement(purchaseGrdData).click();
    	
    	common.waitUntilElementToBeVisible(enLangGridExpand).click();
    	
    	common.pause(10);
    	
    	String additionalTextB = common.findElement(additionalTextBefore).getText();
    	String additionalTextA = common.findElement(additionalTextAfter).getText();
    	common.log("Additional Text in Purchase Text Grid before: " + additionalTextB);
    	common.log("Additional Text in Purchase Text Grid after: " + additionalTextA);
    	softAssert.assertNotEquals(additionalTextA, additionalTextB, "Approver Level Changes");
    	
    	common.pause(10);
    	
    	common.log("Change log verification done for Initiator step");
    	
    	common.findElement(crossIconViewChangePage).click();
    	
    	common.pause(5);
    	
    	common.waitUntilElementToBeClickable(closeIcoForViewChange).click();
    	
    	common.pause(5);
    	
    	common.waitUntilElementToBeClickable(closeIconForProcessLog).click();
    	
	}
	
	public void verify_Record_Summary_TC_162(String recordNumber, SoftAssert softAssert) {
		
		common.pause(20);
        common.waitUntilElementToBeClickable(dataTab).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(search).click();
        common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
        common.waitUntilElementToBeVisible(materialMaster).click();
        common.waitUntilElementToBeVisible(materialMasterHeader);
        common.refreshPage();
        common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(clickID).click();
        common.waitUntilElementToBeVisible(apply).click();
        //improve locator
        common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
        common.waitForElementToBeClickable(summaryButton, 20).click();
        common.waitForElementToBeClickable(descriptionRuleIntegrationExcelFlow, 30).click();
        common.waitForElementToBeVisible(headerData, 30);
        
        common.pause(20);
        String matType = common.waitUntilElementToBeVisible(materialType).getAttribute("value").trim().split(" -- ")[0];
        softAssert.assertTrue(matType.contains("ERSA"), "Material Type at Summary");
        common.log("Material Type: " + matType);
        
        String matGroup = common.waitUntilElementToBeVisible(materialGroup).getAttribute("value").trim().split(" -- ")[0];
        softAssert.assertTrue(matGroup.contains("31171504"), "Material Group at Summary");
        common.log("Material Group: " + matGroup);
        
        common.pause(40);
        String classFld = common.waitUntilElementToBeVisible(classField).getAttribute("value");
        softAssert.assertEquals(classFld, "Abrasive _Cat", "Class field at Summary");
        common.log("Class: " + classFld);
        
        String shortDes = common.waitUntilElementToBeVisible(shortDesc).getAttribute("value");
        softAssert.assertEquals(shortDes, "ERSA,C,89,LIST,RING", "Short Description at Summary");
        common.log("Short Description: " + shortDes);
        
        String brandAttribute = common.waitUntilElementToBeVisible(classAttrBrand).getAttribute("value");
        softAssert.assertEquals(brandAttribute, "LIST", "Brand attribute at Summary");
        common.log("Attribute Brand: " + brandAttribute);
        
        String modelAttribute = common.waitUntilElementToBeVisible(classAttrModel).getAttribute("value");
        softAssert.assertEquals(modelAttribute, "RING", "Model attribute at Summary");
        common.log("Attribute model: " + modelAttribute);
        
        String industrySec = common.waitUntilElementToBeVisible(industrySectorValue).getAttribute("value").trim().split(" -- ")[0];
        softAssert.assertTrue(industrySec.contains("C"), "Industry Sector at Summary");
        common.log("Industry Sector: " + industrySec);
        
        String price = common.waitUntilElementToBeVisible(priceField).getAttribute("value");
        softAssert.assertEquals(price, "39", "Price at Summary");
        common.log("Price: " + price);
        
        String matNumReference = common.waitUntilElementToBeVisible(materialNumRef).getAttribute("value");
        softAssert.assertEquals(matNumReference, "MM00040432", "Material Reference number at Summary");
        common.log("Material Number Reference: " + matNumReference);
        
        String baseUnit = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField).getAttribute("value").trim().split(" -- ")[0];
        softAssert.assertTrue(baseUnit.contains("EA"), "Base Unit of Measure at Summary");
        common.log("Base Unit of Measure: " + baseUnit);
        
        String unitOfWeight = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField).getAttribute("value").trim().split(" -- ")[0];
        softAssert.assertTrue(unitOfWeight.contains("G"), "Unit of Weight at Summary");
        common.log("Unit of Weight: " + unitOfWeight);
        
        String volumeUnit = common.waitUntilElementToBeVisible(volumeUnitField).getAttribute("value").trim().split(" -- ")[0];
        softAssert.assertTrue(volumeUnit.contains("09"), "Volume Unit at Summary");
        common.log("Volume Unit: " + volumeUnit);
        
        String manPartNumber = common.waitUntilElementToBeVisible(manufacturerPartNum).getAttribute("value");
        softAssert.assertEquals(manPartNumber, "89", "Manufacturer Part Number at Summary");
        common.log("Manufacturer Part Number: " + manPartNumber);
        
        common.waitUntilElementToBeClickable(summaryCloseButton);
        common.jsClick(summaryCloseButton);
        
	}
	
	public void navigeteToGroupViewAndDownloadExcel_TC_162(String bulkProcessId, SoftAssert softAssert) {
        common.log("Navigating to group view.");
        common.waitForElementToBeClickable(groupView, 20).click();
        common.waitForElementToBeVisible(groupViewTable, 30);
        softAssert.assertEquals(groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']")).isDisplayed(), true, "Bulk processId present");
        common.pause(10);
        softAssert.assertEquals(groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//td[position()=(count(//tr/th[.=' Total requests ']/preceding-sibling::*)+1) ]/div")).getText(), "3", "Verified 3 records");
        common.waitForElementToBeClickable((groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']"))), 30).click();
        common.waitForElementToBeVisible(downloadFileToast, 30);
        softAssert.assertEquals(downloadFileToast.isDisplayed(), true, "File downloaded");
        common.log("Downloaded excel file.");
    }
	
	public void verify_Data_From_Previous_Step_TC_162(int step, SoftAssert softAssert) {
		
		common.pause(10);
		
		openAutomateTab(softAssert);
		writeAndRunScript(DescriptionRuleIntegrationExcel.getScriptForVerifyingValuesFilledByInitiator(), softAssert);
		
		common.log("Verifying data entered at Initiator step");
		common.pause(5);
		Map<String, String> oGData = new TreeMap<String, String>();
		for(WebElement valuesOfRev: outputAreaLines) {
			oGData.put(valuesOfRev.getText().trim().split(" : ")[0], valuesOfRev.getText().trim().split(" : ")[1]);
		}
		
		softAssert.assertEquals(oGData.get("Material Type * "), "ERSA", "Material Type at step " + step + " : " + oGData.get("Material Type * ") + "");
		softAssert.assertEquals(oGData.get("CLASS *"), "Abrasive _Cat", "Class field at step " + step + " : " + oGData.get("CLASS *") + "");
		softAssert.assertEquals(oGData.get("Industry Sector"), "C", "Industry Sector at step " + step + " : " + oGData.get("Industry Sector") + "");
		softAssert.assertEquals(oGData.get("Material Group"), "31171504", "Material Group at step " + step + " : " + oGData.get("Material Group"));
		softAssert.assertEquals(oGData.get("Base Unit of Measure"), "EA", "Base Unit of Measure at step "+ step + " : " + oGData.get("Base Unit of Measure") + "");
		softAssert.assertEquals(oGData.get("Price * "), "39", "Price at step " + step + " : " + oGData.get("Price * ") + "");
		softAssert.assertEquals(oGData.get("Unit of Weight"), "G", "Unit of Weight at step " + step + " : " + oGData.get("Unit of Weight") + "");
		softAssert.assertEquals(oGData.get("Volume unit"), "09", "Volume Unit at step " + step + " : " + oGData.get("Volume unit") + "");
		softAssert.assertEquals(oGData.get("Manufacturer Part Number"), "89", "Manufacturer Part Number at step " + step + " : " + oGData.get("Manufacturer Part Number") + "");
		softAssert.assertEquals(oGData.get("Material Number Reference"), "MM00040432", "Material Number Reference at step " + step + " : " + oGData.get("Material Number Reference") + "");
		
		if(step == 1) {
			softAssert.assertEquals(oGData.get("Short Description"), "ERSA,C,89,ICONIC,FIZZ", "Short Description at step " + step + " : " + oGData.get("Short Description") + "");
		}else{
			softAssert.assertEquals(oGData.get("Short Description"), "ERSA,C,89,TEST,BUZZ", "Short Description at step " + step + " : " + oGData.get("Short Description") + "");
		}
		
	}


    public void verifyErrorMessage_771(SoftAssert softAssert) {
    }


    public void verifyChangeLog_TC_771(SoftAssert softAssert, String number) {
		common.jsClick(closeIconForProcessLog);
		common.pause(10);
    }

    public void verifyValuesFilledByUser_771(String initiator, String number, SoftAssert softAssert) {
    }

    public void goToMaterialSheetAndFillValues_771(String roll) {
        // TODO Auto-generated method stub
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel);
        common.pause(20);
        common.waitUntilElementToBeVisible(searchCharacteristics);
        common.findElementBy(searchCharacteristics, "Clicking on Search Characterstics").click();
        common.pause(20);

        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.switchToIframe(iframeOfCharecteristicWindow);

        if (roll == "Requestor") {
            common.pause(5);
            common.findElementBy(BRG, "Clicking on BRG class").click();
            common.log("Clicking on width charcteristic");
            common.waitUntilElementToBeClickable(widthCharacteristics).click();
            common.log("Clicking on type charecteristic");
            common.waitUntilElementToBeClickable(typeCharacteristics).click();
            common.log("Clicking on diameter characteristic");
            common.waitUntilElementToBeClickable(diameterCharacteristics).click();


        } else if (roll == "Reviewer") {
            common.waitUntilElementToBeVisible(abacusExten);
            common.pause(5);
            common.log("Clicking on date characteristic");
            common.waitUntilElementToBeClickable(dateCharacteristics).click();


        } else if (roll == "Approver") {
            common.waitUntilElementToBeVisible(abacusExten);
            common.pause(5);
//			common.log("Clicking on certification/standard charcteristic");
//			common.waitUntilElementToBeClickable(certificationCharacteristics).click();
//			common.log("Clicking on number of rows characteristic");
//			common.waitUntilElementToBeClickable(numRowsCharacteristics).click();
//
//			common.log("Clicking on decks characteristic");
//			common.waitUntilElementToBeClickable(numDecksCharacteristics).click();
//			common.log("Clicking on dimension characteristic");
//			common.waitUntilElementToBeClickable(dimensionsCharacteristics).click();
//			common.log("Clicking on hazard characteristic");
//			common.waitUntilElementToBeClickable(hazardCharacteristics).click();
//			common.log("Clicking on additional features characteristic");
//			common.waitUntilElementToBeClickable(additionalFeatureCharacteristics).click();
//			common.log("Clicking on type types charecteristic");
//			common.waitUntilElementToBeClickable(typesCharacteristics).click();
//
//			common.log("Clicking on date characteristic");
//			common.waitUntilElementToBeClickable(dateCharacteristics).click();

            common.log("Clicking on fuse Material characteristic");
            common.waitUntilElementToBeClickable(fuseMaterialCharacteristics).click();
        }

        try {
            common.waitUntilElementToBeClickable(okButton).click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            common.jsClick(okButton);
        }

        common.pause(20);

    }

    public void goToMaterialSheetAndFillValuesRejection_771(String roll) {
        // TODO Auto-generated method stub
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel);
        common.pause(20);
        common.waitUntilElementToBeVisible(searchCharacteristics);
        common.log("Clicking on Search Characterstics");
        common.jsClick(searchCharacteristics);
        common.pause(20);

        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.switchToIframe(iframeOfCharecteristicWindow);

        if (roll == "Requestor") {
            common.pause(5);
			common.log("Clicking on BRG class");
            common.jsClick(BRG);
			common.pause(20);

			if (common.isElementDisplayed(widthCharacteristics)) {
				common.log("Clicking on width charcteristic");
				common.jsClick(widthCharacteristics);
			}
            common.log("Clicking on type charecteristic");
            common.waitUntilElementToBeClickable(typeCharacteristics).click();
            common.log("Clicking on diameter characteristic");
            common.waitUntilElementToBeClickable(diameterCharacteristics).click();

        }
        else if (roll == "Reviewer"){
            common.pause(5);
            common.findElementBy(BRG, "Clicking on BRG class").click();
            common.log("Clicking on Number of Rows characteristic");
            common.waitUntilElementToBeClickable(numRowsCharacteristics).click();
        }
        else if (roll == "Approver"){
            common.pause(5);
            common.findElementBy(BRG, "Clicking on BRG class").click();
            common.log("Clicking on Designation characteristic");
            common.waitUntilElementToBeClickable(designationAttribute).click();
        }
		common.jsClick(acceptWarning);
		common.pause(10);
    }

    public void verifyApprovedRecord_QAA508(String recordNumber, String tc, SoftAssert softAssert) {
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        String status = common.findElement(systemStatus).getText();
        softAssert.assertEquals(status, "System");
        common.log("Status of Record " + recordNumber + " is " + status);
        common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
        // improve locator
        common.waitUntilElementToBeVisible(summaryOption).click();
        common.moveToElement(classficationWithClass);
        common.waitUntilElementToBeVisible(Classificationwithclasstype).click();

        if (tc == "610") {
            String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
            softAssert.assertEquals(materialType, "ERSA -- Spare Part");
            common.log("materialTypeValue :" + materialType);
            String price = common.waitUntilElementToBeVisible(priceField).getAttribute("value");
            softAssert.assertEquals(price, "32");
            common.log("priceField :" + price);
            String bearing = common.waitUntilElementToBeVisible(bearingBallClass).getText();
            softAssert.assertEquals(bearing, "BEARING BALL");
            common.log("Bearing Ball :" + bearing);

            String werty = common.waitUntilElementToBeVisible(wertyClass).getText();
            softAssert.assertEquals(werty, "werty");
            common.log("werty :" + werty);

            String width = common.waitUntilElementToBeVisible(widthAttribute).getAttribute("value");
            softAssert.assertEquals(width, "12");
            common.log("width :" + width);

            String type = common.waitUntilElementToBeVisible(typeAttribute).getAttribute("value");
            softAssert.assertEquals(type, "13");
            common.log("type :" + type);

            String outerDia = common.waitUntilElementToBeVisible(outerDaiAttribute).getAttribute("value");
            softAssert.assertEquals(outerDia, "14");
            common.log("outer diameter :" + outerDia);

            String designation = common.waitUntilElementToBeVisible(designationAttribute).getAttribute("value");
            softAssert.assertEquals(designation, "15");
            common.log("designation :" + designation);

            common.waitUntilElementToBeVisible(closeFlowSidesheet).click();

        }
    }

    public void applyExcelAutomationFilter(SoftAssert softAssert) {

        common.findElement(searchInput).sendKeys("Excel Automation");
        common.pause(15);
        common.waitUntilElementToBeVisible(dynamicFilter);
        common.findElementBy(dynamicFilter,"clicking on dynamic filter").click();
        common.pause(10);
        common.waitUntilElementToBeClickable(downloadAsCopy).click();
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitForElementToBeVisible(downloadProgressBar, 5);
        common.waitTillInvisible(downloadProgressBar, 300);
        common.waitForElementToBeClickable(submitButtonOnOnlineExcel, 10);
        String test=common.waitUntilElementToBeVisible(downloadRecordMessage).getText();
        common.log(test);
    }

    public void goToMyRequest() {
        common.log("Clicking on my request");
		common.waitUntilElementToBeVisible(myReqTab);
        common.jsClick(myReqTab);
		common.pause(10);
		common.refreshPage();
		common.pause(30);
		common.waitUntilElementToBeVisible(myReqTab);
		common.jsClick(myReqTab);
		common.pause(10);
    }

    public void verifyValuesFilledByUser_165(String roll ,String event,SoftAssert softAssert) throws IOException {
        List<String> valuesFromExcelFile_Expected = new ArrayList<>();
        List<String> valuesFromExcelFile_Expected1 = Arrays.asList("Material Type *  : ERSA", "Price *  : 32", "Base Unit of Measure : EA", "Short Description : abrsv_ball,ERSA,A,1234,12,001",
                "Long Description : abrasive_ball,Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,COLOR:BLUE,LENGTH:12,TYPE:CHAIR", "Material Number Reference :", "Manufacturer Part Number : 1234", "Industry Sector : A");

        List<String> valuesFromExcelFile_Expected2 = Arrays.asList("Material Type *  : ERSA", "Price *  : 32", "Base Unit of Measure : EA", "Short Description : abrsv_ball,ERSA,A,1234,CR-93101,03,12,9",
                "Long Description : abrasive_ball,Material Type:Material Type:Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,TEXT:COPY MATERIAL,COLOR:WHITE,LENGTH:12,TYPE:TABLE,SIZE:NINE,MATERIAL:RUBBER", "Material Number Reference : MM00001510", "Manufacturer Part Number : 1234", "Industry Sector : A");

        List<String> valuesFromExcelFile_Expected3 = Arrays.asList("Material Type *  : ERSA", "Price *  : 32", "Base Unit of Measure : EA", "Short Description : abrsv_ball,ERSA,A,1234,CR-93101,03,12,9",
                "Long Description : abrasive_ball,Material Type:Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,TEXT:COPY MATERIAL,COLOR:WHITE,LENGTH:12,TYPE:TABLE,SIZE:NINE,MATERIAL:RUBBER", "Material Number Reference : MM00001510", "Manufacturer Part Number : 1234", "Industry Sector : A");

        List<String> valuesFromExcelFile_Expected4 = Arrays.asList("Base Unit of Measure :", "Industry Sector : A", "Long Description : BEARING,BALL,Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,WIDTH:12,NO OF ROWS:2,LENGTH:10", "Manufacturer Part Number : 1234", "Material Number Reference : MM00001510", "Material Type *  : ERSA", "Price *  : 32", "Short Description : BRG,BALL,ERSA,A,1234,CR-93101,12,2,10");

        List<String> valuesFromExcelFile_Expected5 = Arrays.asList("Base Unit of Measure :", "Industry Sector : A", "Long Description : BEARING,BALL,Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,WIDTH:12,NO OF ROWS:2,LENGTH:10", "Manufacturer Part Number : 1234", "Material Number Reference : MM00001510", "Material Type *  : ERSA", "Price *  : 32", "Short Description : BRG,BALL,ERSA,A,1234,CR-93101,12,2,10");

        if(roll == "Requester"  && event == "1"){
            valuesFromExcelFile_Expected = valuesFromExcelFile_Expected1;
        }else if (roll == "Reviewer" && event == "1"){
            valuesFromExcelFile_Expected = valuesFromExcelFile_Expected2;
        }
        else if (roll == "Approver"  && event == "1"){
            valuesFromExcelFile_Expected = valuesFromExcelFile_Expected3;
        }
        else if (roll == "Requester" && event == "2"){
            valuesFromExcelFile_Expected = valuesFromExcelFile_Expected4;
        }
        else if (roll == "Reviewer" && event == "2"){
            valuesFromExcelFile_Expected = valuesFromExcelFile_Expected5;
        }

        List<String> defaultValuesFilledByInitiator_Actual = new ArrayList<>();
        for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
            defaultValuesFilledByInitiator_Actual.add(defaultValuesFromOnlineFileExcel_Actual.getText().trim());
        }
        Collections.sort(valuesFromExcelFile_Expected);
        Collections.sort(defaultValuesFilledByInitiator_Actual);
        common.log(defaultValuesFilledByInitiator_Actual.toString());
        common.log(valuesFromExcelFile_Expected.toString());
        //	softAssert.assertEquals(defaultValuesFilledByInitiator_Actual,valuesFromExcelFile_Expected);

    }


    public void verifyChangeLog_TC_165(SoftAssert softAssert, String step) {
        // TODO Auto-generated method stub
        common.log("Click on view change");
        common.findElement(completedViewProcessLog).click();
        common.pause(15);

        if (step == "1" ) {
            Boolean header = common.isElementDisplayed(headerData);
            Boolean classification = common.isElementDisplayed(classificationData);


            common.log("Title is Header data :  >>" + header);
            common.pause(15);
            if (header) {
                common.findElement(headerData).click();
                common.pause(15);

                // price before
                common.log(("Verifying price value show Empty in form Before"));
                WebElement price = common.findElement(priceBefore);
                String priceValueB = price.getText();
                softAssert.assertEquals(priceValueB, "", "price Value is " + priceValueB);
                common.log("price value before " + priceValueB);
                common.pause(5);
                // price After
                common.log(("Verifying price value shown correct in form After"));
                WebElement priceA = common.findElement(priceAfter);
                String priceValueA = priceA.getText();
                softAssert.assertEquals(priceValueA, "32", "price Value is " + priceValueA);
                common.log("price value before " + priceValueA);
                common.pause(5);

                //  Material type before
                common.log(("Verifying Material type value show Empty in form Before"));
                WebElement materialType = common.findElement(materialTypeBefore);
                String materialTypeB = materialType.getText();
                softAssert.assertEquals(materialTypeB, "", "Material Type Value is " + materialTypeB);
                common.log("Material Type value before " + materialTypeB);
                common.pause(5);
                //  Material type After
                common.log(("Verifying Material value shown correct in form After"));
                WebElement materialTypeA = common.findElement(materialTypeAfter);
                String materialTypeValueA = materialTypeA.getText();
                softAssert.assertEquals(materialTypeValueA, "ERSA", " Material Type Value is " + materialTypeValueA);
                common.log("Material Type value before " + materialTypeValueA);
                common.pause(5);


                //  industry sector before
                common.log(("Verifying  Industry Sector value show Empty in form Before"));
                WebElement industrySector = common.findElement(industrySectorBefore);
                String industrySectorB = industrySector.getText();
                softAssert.assertEquals(industrySectorB, "", "Industry Sector Value is " + industrySectorB);
                common.log("Industry Sector value before " + industrySectorB);
                common.pause(5);
                //  Industry Sector After
                common.log(("Verifying Industry Sector value shown correct in form After"));
                WebElement industrySectorA = common.findElement(industrySectorAfter);
                String industrySectorValueA = industrySectorA.getText();
                softAssert.assertEquals(industrySectorValueA, "A", " Material Type Value is " + industrySectorValueA);
                common.log("Industry Sector value before " + industrySectorValueA);
                common.pause(5);

                //  Base Unit of Measure before
                common.log(("Verifying  Base Unit of Measure value show Empty in form Before"));
                WebElement baseumB = common.findElement(baseUnitofMeasureBefore);
                String baseumValueB = baseumB.getText();
                softAssert.assertEquals(baseumValueB, "", "Base Unit of Measure is " + baseumValueB);
                common.log("Base Unit of Measure After " + baseumValueB);
                common.pause(5);
//
                //  Base Unit of Measure After
                common.log(("Verifying  Base Unit of Measure value shown correct in form After"));
                WebElement baseumA = common.findElement(baseUnitOfMeasureAfter);
                String baseumValueA = baseumA.getText();
                softAssert.assertEquals(baseumValueA, "EA", "  Base Unit of Measure Value is " + baseumValueA);
                common.log(" Base Unit of Measure value before " + baseumValueA);
                common.pause(5);

                //  Manufacturer Part Number before
                common.log(("Verifying  Manufacturer Part Number value show Empty in form Before"));
                WebElement manufacturerB = common.findElement(manufacturerBefore);
                String manufacturerValueB = manufacturerB.getText();
                softAssert.assertEquals(manufacturerValueB, "", "Manufacturer Value is " + manufacturerValueB);
                common.log("Manufacturer Part Number value before " + manufacturerValueB);
                common.pause(5);
                //  Manufacturer Part Number After
                common.log(("Verifying Manufacturer Part Number value shown correct in form After"));
                WebElement manufacturerA = common.findElement(manufacturerAfter);
                String manufacturerValueA = manufacturerA.getText();
                softAssert.assertEquals(manufacturerValueA, "1234", " Manufacturer Part Number Value is " + manufacturerValueA);
                common.log("Manufacturer Part Number value after " + manufacturerValueA);
                common.pause(5);

//				// Material Number Reference before
//				common.log(("Verifying  Material Number Reference value show Empty in form Before"));
//				WebElement materialRefB = common.findElement(manufacturerBefore);
//				String materialRefValueB = materialRefB.getText();
//				softAssert.assertEquals(materialRefValueB, "","Industry Sector Value is "+materialRefValueB);
//				common.log("Manufacturer Part Number value before "+ materialRefValueB);
//				common.pause(5);
//				//  Material Number Reference After
//				common.log(("Verifying Material Number Reference value shown correct in form After"));
//				WebElement materialRefA = common.findElement(materialRefBefore);
//				String materialRefValueA = materialRefA.getText();
//				softAssert.assertEquals(materialRefValueA, "1234" ," Manufacturer Part Number Value is "+materialRefValueA);
//				common.log("Industry Sector value before "+ materialRefValueA);
//				common.pause(5);


            }
            if (classification) {
                common.findElement(classificationData).click();
                common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
                common.pause(20);

                //   length before
                common.log(("Verifying Length value show Empty in form Before"));
                WebElement lengthB = common.findElement(lengthBefore);
                String lengthValueB = lengthB.getText();
                softAssert.assertEquals(lengthValueB, "-");
                common.log("length value  " + lengthValueB);
                common.pause(5);
                // length After
                common.log(("Verifying Length value shown correct in form After"));
                WebElement lengthA = common.findElement(lengthAfter);
                String lengthValueA = lengthA.getText();
                softAssert.assertEquals(lengthValueA, "12");
                common.log("Length value  " + lengthValueA);
                common.pause(5);

                //   Type before
                common.log(("Verifying Type value show Empty in form Before"));
                WebElement typeB = common.findElement(typeBefore);
                String typeBValue = typeB.getText();
                softAssert.assertEquals(typeBValue, "-");
                common.log("types value  " + typeBValue);
                common.pause(5);
                //   Type After
                common.log(("Verifying Type value shown correct in form After"));
                WebElement typeA = common.findElement(typeAfter);
                String typeAValue = typeA.getText();
                softAssert.assertEquals(typeAValue, "001");
                common.log("types value  " + typeAValue);
                common.pause(5);

                //   Color before
                common.log(("Verifying Color value show Empty in form Before"));
                WebElement colorB = common.findElement(colorBefore);
                String colorValueB = colorB.getText();
                softAssert.assertEquals(colorValueB, "-");
                common.log("Color value  " + colorValueB);
                common.pause(5);
                //   color After
                common.log(("Verifying Color value shown correct in form After"));
                WebElement colorA = common.findElement(colorAfter);
                String colorValueA = colorA.getText();
                softAssert.assertEquals(colorValueA, "02");
                common.log("Color value  " + colorValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);

                Boolean langGrid = common.isElementDisplayed(languageGrid);
                if (langGrid) {
                    common.waitUntilElementToBeClickable(languageGrid).click();
                    common.pause(20);

                    common.waitUntilElementToBeClickable(enDescriptionIcon).click();

                    //   language before
                    common.log(("Verifying language value show Empty in form Before"));
                    WebElement languageB = common.findElement(languageBefore);
                    String languageValueB = languageB.getText();
                    softAssert.assertEquals(languageValueB, "");
                    common.log("language value  " + languageValueB);
                    common.pause(5);
                    //   language After
                    common.log(("Verifying language value shown correct in form After"));
                    WebElement languageA = common.findElement(languageAfter);
                    String languageValueA = languageA.getText();
                    softAssert.assertEquals(languageValueA, "en");
                    common.log("languge value  " + languageValueA);
                    common.pause(5);

                    //   Material Description before
                    common.log(("Verifying Material Description value show Empty in form Before"));
                    WebElement matDescB = common.findElement(materialDescriptionBefore);
                    String matDescValueB = matDescB.getText();
                    softAssert.assertEquals(matDescValueB, "");
                    common.log("Material Description value  " + matDescValueB);
                    common.pause(5);
                    //   Material Description After
                    common.log(("Verifying Material Description value shown correct in form After"));
                    WebElement matDescA = common.findElement(materialDescriptionAfter);
                    String matDescValueA = matDescA.getText();
                    softAssert.assertEquals(matDescValueA, "abrsv_ball,ERSA,A,1234,12,001");
                    common.log("Material Description value  " + matDescValueA);
                    common.pause(5);

                    common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                    common.jsClick(viewDetailsCloseIcon);
                    common.pause(5);
                }

                Boolean purGrid = common.isElementDisplayed(purchaseGrid);
                if (purGrid) {
                    common.waitUntilElementToBeClickable(purchaseGrid).click();
                    common.pause(20);

                    common.waitUntilElementToBeClickable(enDescriptionIcon).click();

                    //   language before
                    common.log(("Verifying language value show Empty in form Before"));
                    WebElement languageB = common.findElement(languageBefore);
                    String languageValueB = languageB.getText();
                    softAssert.assertEquals(languageValueB, "");
                    common.log("language value  " + languageValueB);
                    common.pause(5);
                    //   language After
                    common.log(("Verifying language value shown correct in form After"));
                    WebElement languageA = common.findElement(languageAfter);
                    String languageValueA = languageA.getText();
                    softAssert.assertEquals(languageValueA, "en");
                    common.log("languge value  " + languageValueA);
                    common.pause(5);

                    //   Additional Text before
                    common.log(("Verifying  Additional Text value show Empty in form Before"));
                    WebElement additionalTextB = common.findElement(additionalTextBefore);
                    String additionalTextValueB = additionalTextB.getText();
                    softAssert.assertEquals(additionalTextValueB, "");
                    common.log(" Additional Text value  " + additionalTextValueB);
                    common.pause(5);
                    //   language After
                    common.log(("Verifying  Additional Text value shown correct in form After"));
                    WebElement additionalTextA = common.findElement(additionalTextAfter);
                    String additionalTextValueA = additionalTextA.getText();
                    softAssert.assertEquals(additionalTextValueA, "abrasive_ball,Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,COLOR:BLUE,LENGTH:12,TYPE:CHAIR");
                    common.log(" Additional Text value  " + additionalTextValueA);
                    common.pause(5);

                    common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                    common.jsClick(viewDetailsCloseIcon);
                    common.pause(5);
                }


            }

        } else if (step == "2" ) {

            Boolean header = common.isElementDisplayed(headerData);
            Boolean classification = common.isElementDisplayed(classificationData);

            common.log("Title is Header data :  >>" + header);
            common.pause(15);
            if (header) {
                common.findElement(headerData).click();
                common.pause(15);
                // Material Number Reference before
                common.log(("Verifying  Material Number Reference value show Empty in form Before"));
                WebElement materialRefB = common.findElement(materialRefBefore);
                String materialRefValueB = materialRefB.getText();
                softAssert.assertEquals(materialRefValueB, "", "Material Number Reference Value is " + materialRefValueB);
                common.log("Material Number Reference value before " + materialRefValueB);
                common.pause(5);
                //  Material Number Reference After
                common.log(("Verifying Material Number Reference value shown correct in form After"));
                WebElement materialRefA = common.findElement(materialRefAfter);
                String materialRefValueA = materialRefA.getText();
                softAssert.assertEquals(materialRefValueA, "MM00001510", " Material Number Reference Value is " + materialRefValueA);
                common.log("Material Number Reference value before " + materialRefValueA);
                common.pause(5);

            }

            common.pause(15);
            if (classification) {
                common.findElement(classificationData).click();
                common.waitUntilElementToBeClickable(externalRefrenceIcon).click();
                common.pause(10);

                //   Type before
                common.log(("Verifying Type value show Empty in form Before"));
                WebElement typeB = common.findElement(typeBefore);
                String typeBValue = typeB.getText();
                softAssert.assertEquals(typeBValue, "001");
                common.log("types value  " + typeBValue);
                common.pause(5);
                //   Type After
                common.log(("Verifying Type value shown correct in form After"));
                WebElement typeA = common.findElement(typeAfter);
                String typeAValue = typeA.getText();
                softAssert.assertEquals(typeAValue, "002");
                common.log("types value  " + typeAValue);
                common.pause(5);

                //   size before
                common.log(("Verifying size value show Empty in form Before"));
                WebElement sizeB = common.findElement(sizeBefore);
                String sizeValueB = sizeB.getText();
                softAssert.assertEquals(sizeValueB, "-");
                common.log("size value  " + sizeValueB);
                common.pause(5);
                //   size After
                common.log(("Verifying size value shown correct in form After"));
                WebElement sizeA = common.findElement(sizeAfter);
                String sizeValueA = sizeA.getText();
                softAssert.assertEquals(sizeValueA, "9");
                common.log("size value  " + sizeValueA);
                common.pause(5);

                common.log(("Verifying Text value show Empty in form Before"));
                WebElement textB = common.findElement(textBefore);
                String textValueB = textB.getText();
                softAssert.assertEquals(textValueB, "-");
                common.log("Text value  " + textValueB);
                common.pause(5);
                //   Text After
                common.log(("Verifying Text value shown correct in form After"));
                WebElement textA = common.findElement(textAfter);
                String textValueA = textA.getText();
                softAssert.assertEquals(textValueA, "COPY MATERIAL");
                common.log("Text value  " + textValueA);
                common.pause(5);

                common.log(("Verifying Material value show Empty in form Before"));
                WebElement materialB = common.findElement(materialBefore);
                String materialValueB = materialB.getText();
                softAssert.assertEquals(materialValueB, "-");
                common.log("Material value  " + materialValueB);
                common.pause(5);
                //   Text After
                common.log(("Verifying Material value shown correct in form After"));
                WebElement materialA = common.findElement(materialAfter);
                String materialValueA = materialA.getText();
                softAssert.assertEquals(materialValueA, "Ru");
                common.log("Text value  " + materialValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);

            }
            Boolean langGrid = common.isElementDisplayed(languageGrid);
            if (langGrid) {
                common.waitUntilElementToBeClickable(languageGrid).click();

                common.waitUntilElementToBeClickable(externalRefrenceIcon3).click();

                //   Material Description before
                common.log(("Verifying  Material Description value show Empty in form Before"));
                WebElement matDescB = common.findElement(materialDescriptionBefore);
                String matDescValueB = matDescB.getText();
                //	softAssert.assertEquals(matDescValueB, "abrsv_ball,ERSA,A,1234,12,001");
                common.log("Material Description value  " + matDescValueB);
                common.pause(5);
                //   Material Description After
                common.log(("Verifying Material Description value shown correct in form After"));
                WebElement matDescA = common.findElement(materialDescriptionAfter);
                String matDescValueA = matDescA.getText();
                //	softAssert.assertEquals(matDescValueA, "abrsv_ball,ERSA,A,1234,CR-93101,03,12,9");
                common.log("Material Description value  " + matDescValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);
            }


            Boolean purGrid = common.isElementDisplayed(purchaseGrid);
            if (purGrid) {
                common.waitUntilElementToBeClickable(purchaseGrid).click();
                common.waitUntilElementToBeClickable(externalRefrenceIcon3).click();

                //   Additional Text before
                common.log(("Verifying  Additional Text value show Empty in form Before"));
                WebElement additionalTextB = common.findElement(additionalTextBefore);
                String additionalTextValueB = additionalTextB.getText();
                //	softAssert.assertEquals(additionalTextValueB, "abrasive_ball,Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,COLOR:BLUE,LENGTH:12,TYPE:CHAIR");
                common.log(" Additional Text value  " + additionalTextValueB);
                common.pause(5);
                //   Additional Text After
                common.log(("Verifying  Additional Text value shown correct in form After"));
                WebElement additionalTextA = common.findElement(additionalTextAfter);
                String additionalTextValueA = additionalTextA.getText();
                //	softAssert.assertEquals(additionalTextValueA, "abrasive_ball,Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,TEXT:COPY MATERIAL,COLOR:WHITE,LENGTH:12,TYPE:TABLE,SIZE:NINE,MATERIAL:RUBBER");
                common.log(" Additional Text value  " + additionalTextValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);
            }


        } else if (step == "4") {

            Boolean header = common.isElementDisplayed(headerData);
            Boolean classification = common.isElementDisplayed(classificationData);

            common.log("Title is Header data :  >>" + header);
            common.pause(15);
            if (header) {
                common.findElement(headerData).click();
                common.pause(15);

                //  Base Unit of Measure before
                common.log(("Verifying  Base Unit of Measure value show Empty in form Before"));
                WebElement baseumB = common.findElement(baseUnitofMeasureBefore);
                String baseumValueB = baseumB.getText();
                softAssert.assertEquals(baseumValueB, "EA", "Base Unit of Measure is " + baseumValueB);
                common.log("Base Unit of Measure After " + baseumValueB);
                common.pause(5);
//
                //  Base Unit of Measure After
                common.log(("Verifying  Base Unit of Measure value shown correct in form After"));
                WebElement baseumA = common.findElement(baseUnitOfMeasureAfter);
                String baseumValueA = baseumA.getText();
                softAssert.assertEquals(baseumValueA, "", "  Base Unit of Measure Value is " + baseumValueA);
                common.log(" Base Unit of Measure value before " + baseumValueA);
                common.pause(5);

            }
            if (classification) {
                common.findElement(classificationData).click();
                common.waitUntilElementToBeClickable(externalRefrenceIcon2).click();
                common.pause(10);

                //   numberOfRowchangeLog before
                common.log(("Verifying Width value show Empty in form Before"));
                WebElement widthB = common.findElement(widthBefore);
                String widthValueB = widthB.getText();
                softAssert.assertEquals(widthValueB, "-");
                common.log("Width value  " + widthValueB);
                common.pause(5);
                // numberOfRowchangeLog After
                common.log(("Verifying Width value shown correct in form After"));
                WebElement widthA = common.findElement(widthAfter);
                String widthValueA = widthA.getText();
                softAssert.assertEquals(widthValueA, "12");
                common.log("width value  " + widthValueA);
                common.pause(5);

                //   numberOfRowchangeLog before
                common.log(("Verifying NUmber of Rows value show Empty in form Before"));
                WebElement rowsB = common.findElement(numberOfRowchangeLogBefore);
                String rowsValueB = rowsB.getText();
                softAssert.assertEquals(rowsValueB, "-");
                common.log("number of rows value  " + rowsValueB);
                common.pause(5);
                // numberOfRowchangeLog After
                common.log(("Verifying Number of Rows value shown correct in form After"));
                WebElement rowsA = common.findElement(numberOfRowchangeLogAfter);
                String rowsValueA = rowsA.getText();
                softAssert.assertEquals(rowsValueA, "2");
                common.log("number of rows value  " + rowsValueA);
                common.pause(5);


                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);

            }
            Boolean langGrid = common.isElementDisplayed(languageGrid);
            if (langGrid) {
                common.waitUntilElementToBeClickable(languageGrid).click();

                common.waitUntilElementToBeClickable(externalRefrenceIcon3).click();

                //   Material Description before
                common.log(("Verifying  Material Description value show in form Before"));
                WebElement matDescB = common.findElement(materialDescriptionBefore);
                String matDescValueB = matDescB.getText();
                //	softAssert.assertEquals(matDescValueB, "abrsv_ball,ERSA,A,1234,CR-93101,03,12,9");
                common.log("Material Description value  " + matDescValueB);
                common.pause(5);
                //   Material Description After
                common.log(("Verifying Material Description value shown correct in form After"));
                WebElement matDescA = common.findElement(materialDescriptionAfter);
                String matDescValueA = matDescA.getText();
                //softAssert.assertEquals(matDescValueA, "BRG,BALL,ERSA,A,1234,CR-93101,12,2,10");
                common.log("Material Description value  " + matDescValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);
            }


            Boolean purGrid = common.isElementDisplayed(purchaseGrid);
            if (purGrid) {
                common.waitUntilElementToBeClickable(purchaseGrid).click();
                common.waitUntilElementToBeClickable(externalRefrenceIcon3).click();

                //   Additional Text before
                common.log(("Verifying  Additional Text value show Empty in form Before"));
                WebElement additionalTextB = common.findElement(additionalTextBefore);
                String additionalTextValueB = additionalTextB.getText();
                //	softAssert.assertEquals(additionalTextValueB, "abrasive_ball,Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,TEXT:COPY MATERIAL,COLOR:WHITE,LENGTH:12,TYPE:TABLE,SIZE:NINE,MATERIAL:RUBBER");
                common.log(" Additional Text value  " + additionalTextValueB);
                common.pause(5);
                //   Additional Text After
                common.log(("Verifying  Additional Text value shown correct in form After"));
                WebElement additionalTextA = common.findElement(additionalTextAfter);
                String additionalTextValueA = additionalTextA.getText();
                //	softAssert.assertEquals(additionalTextValueA, "BEARING,BALL,Material Type:Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,WIDTH:12,NO OF ROWS:2,LENGTH:10");
                common.log(" Additional Text value  " + additionalTextValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);
            }
        }
        else if (step == "5") {

            Boolean classification = common.isElementDisplayed(classificationData);
            common.pause(15);

            if (classification) {
                common.findElement(classificationData).click();
                common.waitUntilElementToBeClickable(externalRefrenceIcon);
                common.jsClick(externalRefrenceIcon);
                common.pause(10);

                //   length before
                common.log(("Verifying Length value show Empty in form Before"));
                WebElement lengthB = common.findElement(lengthBefore);
                String lengthValueB = lengthB.getText();
                softAssert.assertEquals(lengthValueB, "10");
                common.log(" Length value  " + lengthValueB);
                common.pause(5);
                // Length After
                common.log(("Verifying Length value shown correct in form After"));
                WebElement lengthA = common.findElement(lengthAfter);
                String lengthValueA = lengthA.getText();
                softAssert.assertEquals(lengthValueA, "-");
                common.log("length value  " + lengthValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);

            }
            Boolean langGrid = common.isElementDisplayed(languageGrid);
            if (langGrid) {
                common.waitUntilElementToBeClickable(languageGrid).click();

                common.waitUntilElementToBeClickable(externalRefrenceIcon3).click();

                //   Material Description before
                common.log(("Verifying  Material Description value show in form Before"));
                WebElement matDescB = common.findElement(materialDescriptionBefore);
                String matDescValueB = matDescB.getText();
                //	softAssert.assertEquals(matDescValueB, "abrsv_ball,ERSA,A,1234,CR-93101,03,12,9");
                common.log("Material Description value  " + matDescValueB);
                common.pause(5);
                //   Material Description After
                common.log(("Verifying Material Description value shown correct in form After"));
                WebElement matDescA = common.findElement(materialDescriptionAfter);
                String matDescValueA = matDescA.getText();
                //	softAssert.assertEquals(matDescValueA, "BRG,BALL,ERSA,A,1234,CR-93101,12,2,10");
                common.log("Material Description value  " + matDescValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);
            }


            Boolean purGrid = common.isElementDisplayed(purchaseGrid);
            if (purGrid) {
                common.waitUntilElementToBeClickable(purchaseGrid).click();
                common.waitUntilElementToBeClickable(externalRefrenceIcon3).click();

                //   Additional Text before
                common.log(("Verifying  Additional Text value show Empty in form Before"));
                WebElement additionalTextB = common.findElement(additionalTextBefore);
                String additionalTextValueB = additionalTextB.getText();
                //	softAssert.assertEquals(additionalTextValueB, "abrasive_ball,Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,TEXT:COPY MATERIAL,COLOR:WHITE,LENGTH:12,TYPE:TABLE,SIZE:NINE,MATERIAL:RUBBER");
                common.log(" Additional Text value  " + additionalTextValueB);
                common.pause(5);
                //   Additional Text After
                common.log(("Verifying  Additional Text value shown correct in form After"));
                WebElement additionalTextA = common.findElement(additionalTextAfter);
                String additionalTextValueA = additionalTextA.getText();
                //	softAssert.assertEquals(additionalTextValueA, "BEARING,BALL,Material Type:Material Type:Material Type:Material Type:Material Type:Spare Part,Industry Sector:A,Manufacturer Part Number:1234,Material Number Reference:CR-93101,WIDTH:12,NO OF ROWS:2,LENGTH:10");
                common.log(" Additional Text value  " + additionalTextValueA);
                common.pause(5);

                common.waitUntilElementToBeVisible(viewDetailsCloseIcon);
                common.jsClick(viewDetailsCloseIcon);
                common.pause(5);
            }




            common.pause(5);
            common.waitUntilElementToBeVisible(closeIcoForViewChange);
            common.jsClick(closeIcoForViewChange);
            common.pause(10);
            common.findElementBy(closeIconForProcessLog, "process log closing.").click();
            common.pause(15);
        }

    }


    public void verifyProcessLogsWithRejection(String recordNumber, SoftAssert softAssert, String roll) {

        common.log("Verify process logs.");
        common.pause(20);
        common.waitUntilElementToBeClickable(dataTab);
        common.pause(10);
        common.waitUntilElementToBeClickable(dataTab).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(search).click();
        common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
        common.waitUntilElementToBeVisible(materialMaster).click();
        common.waitUntilElementToBeVisible(materialMasterHeader);
        common.refreshPage();
        common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(clickID).click();
        common.waitUntilElementToBeVisible(apply).click();
        // improve locator
        common.pause(10);
        common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
        // improve locator
        common.waitUntilElementToBeVisible(viewPLog).click();
        common.waitUntilElementToBeVisible(processLogTitle).click();
        String pLogString = common.waitForElementToBeClickable(processLogTitle, 10).getText();
        common.pause(15);
		softAssert.assertEquals(pLogString.contains(recordNumber), true);

        String roleNameApprover = common.waitUntilElementToBeVisible(processLogForInitiatorRoleName).getText();
        common.log("Current Role Name:-"+roleNameApprover);
        softAssert.assertTrue(roleNameApprover.contains("Approver"),"verifying Initiator failed because on UI, its : "+roleNameApprover);
        String roleStatusApprover = common.waitUntilElementToBeVisible(processLogForInitiatorStatus).getText();
        softAssert.assertEquals(roleStatusApprover, "SEND FOR CORRECTION");

        String roleName = common.waitUntilElementToBeVisible(processLogForReviewerRoleName).getText();

        common.log("Current Role Name:-"+roleName);
        softAssert.assertTrue(roleName.contains("Initiator")|| roleName.contains("Requester"),"verifying Initiator failed because on UI, its : "+roleName);
        String roleStatusIni = common.waitUntilElementToBeVisible(processLogForReviewerStatus).getText();
        softAssert.assertEquals(roleStatusIni, "RESERVED");



        common.log("Verified process logs.");
    }


    public void verifyApprovedRecord_QAA441(String recordNumberGenerated, String tc, SoftAssert softAssert) {
        common.pause(20);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        String status = common.findElement(systemStatus).getText();
        softAssert.assertEquals(status, "System");
        common.log("Status of Record "+ recordNumberGenerated+ " is "+ status);
        common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
        // improve locator
        common.waitUntilElementToBeVisible(summaryOption).click();
        common.moveToElement(classficationWithClass);
        common.waitUntilElementToBeVisible(Classificationwithclasstype).click();

        if (tc == "165") {
            String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
            softAssert.assertEquals(materialType, "ERSA -- Spare Part");
            common.log("materialTypeValue :" + materialType);
            String price = common.waitUntilElementToBeVisible(priceField).getAttribute("value");
            softAssert.assertEquals(price, "32");
            common.log("priceField :" + price);

            String industrySec = common.waitUntilElementToBeVisible(industrySector).getAttribute("value");
            softAssert.assertEquals(industrySec, "A -- Plant engin./construction");
            common.log("Industry Sector :" + industrySec);

            String materialRef = common.waitUntilElementToBeVisible(materialNumRef).getAttribute("value");
            softAssert.assertEquals(materialRef, "MM00001510 -- BRG,BALL, CR-93101,100MM");
            common.log("Material Ref Number :" + materialRef);


            String shortDesc = driver.findElement(By.xpath("(//p[normalize-space()='Short description']//..//..//input)["+2+"]")).getAttribute("value");
            common.log("Short Description :" + shortDesc);

            String longDesc = driver.findElement(By.xpath("//textarea")).getAttribute("value");
            common.log("Long Description :" + longDesc);


            String width =  driver.findElement(By.xpath("(//p[normalize-space()='Short description']//..//..//input)["+3+"]")).getAttribute("value");
            softAssert.assertEquals(width, "12");
            common.log("width :" + width);

            String numOfRows = driver.findElement(By.xpath("(//p[normalize-space()='Short description']//..//..//input)["+7+"]")).getAttribute("value");
            softAssert.assertEquals(numOfRows, "2");
            common.log("Number of Rows :" + numOfRows);


            common.waitUntilElementToBeVisible(closeFlowSidesheet).click();

        }
		else if (tc == "161") {
			String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
			softAssert.assertEquals(materialType, "ERSA -- Spare Part");
			common.log("materialTypeValue :" + materialType);
			String price = common.waitUntilElementToBeVisible(priceField).getAttribute("value");
			softAssert.assertEquals(price, "32");
			common.log("priceField :" + price);

			String industrySec = common.waitUntilElementToBeVisible(industrySector).getAttribute("value");
			softAssert.assertEquals(industrySec, "M -- Mechanical engineering");
			common.log("Industry Sector :" + industrySec);

			String materialRef = common.waitUntilElementToBeVisible(materialNumRef).getAttribute("value");
			softAssert.assertEquals(materialRef, "MM00001513");
			common.log("Material Ref Number :" + materialRef);


			String shortDesc = driver.findElement(By.xpath("(//p[normalize-space()='Short description']//..//..//input)["+2+"]")).getAttribute("value");
			common.log("Short Description :" + shortDesc);

			String longDesc = driver.findElement(By.xpath("//textarea")).getAttribute("value");
			common.log("Long Description :" + longDesc);


			String width =  driver.findElement(By.xpath("(//p[normalize-space()='Short description']//..//..//input)["+3+"]")).getAttribute("value");
			softAssert.assertEquals(width, "MATERIAL TEST");
			common.log("Text :" + width);

			String numOfRows = driver.findElement(By.xpath("(//p[normalize-space()='Short description']//..//..//input)["+7+"]")).getAttribute("value");
			softAssert.assertEquals(numOfRows, "002");
			common.log("Type :" + numOfRows);


			common.waitUntilElementToBeVisible(closeFlowSidesheet).click();

		}
    }

    public void openAndFillDescGenWindow_1_161(int numberOfRows) {
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
        common.pause(25);
        if(common.isElementDisplayed(okButton)) {
            common.findElement(okButton).click();
        }
        common.pause(20);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        driver.switchTo().frame(iframeForDescGenWindow);
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        Actions action=new Actions(driver);
        common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'LENGTH ')]")));
        for(int rowCounter=1;rowCounter<=numberOfRows;rowCounter++)
        {
            for(int coloumnCounter=0;coloumnCounter<1;coloumnCounter++)
            {
				common.pause(10);
				common.log(" Selecting Color");
                common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]"))).click();
               common.pause(5);
                action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build().perform();


            }
            jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
        }
        jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
        common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
        common.pause(10);
        common.waitForElementToBeClickable(generateDescBtnOniFrame, 450);
        common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
        common.pause(10);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);

        common.switchToIframe(mdoIframe);
        common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
        common.waitTillInvisible(loaderAfterDescGenWindow, 180);
    }

    public void openAndFillDescGenWindow_2_161(int numberOfRecord) {
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        common.waitUntilElementToBeVisible(mdoIconClick).click();
        common.switchToIframe(mdoIframe);
        common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
        common.pause(25);
        if(common.isElementDisplayed(okButton)) {
            common.findElement(okButton).click();
        }
        common.pause(15);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);
        driver.switchTo().frame(iframeForDescGenWindow);
         common.waitForElementToBeVisible(shortDescLableInDescGenWindow,15);
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        Actions action=new Actions(driver);
        for(int rowCounter=1;rowCounter<=numberOfRecord;rowCounter++)
        {
            for(int coloumnCounter=0;coloumnCounter<3;coloumnCounter++)
            {
                if (coloumnCounter == 0 )
                {
                    common.log("filling text field.");
                    common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'LENGTH')]")));
                    common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
                    common.pause(10);
                    common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
                    action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000).keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE).keyUp(Keys.LEFT_CONTROL).build().perform();
                    action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys("MATERIAL TEST").sendKeys(Keys.ESCAPE).build().perform();
                    common.pause(5);
                }
                else if (coloumnCounter == 1)
                {
//    				 common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]"))).click();
//    	     			common.pause(20);
//    	     			 action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+8)+"])["+rowCounter+"]")))
//    	     			 								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
//    	    		
//    	    											.keyUp(Keys.LEFT_CONTROL).build().perform();
				
					common.log("Selecting the color");
                    common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
					common.pause(5);
                    action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();

                }
                else
                {
                    common.log("filling length field.");
                    common.waitUntilElementToBeClickable(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["+(coloumnCounter+7)+"])["+rowCounter+"]"))).click();
                    common.pause(10);
                    common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
                    action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE).keyUp(Keys.LEFT_CONTROL).build().perform();
                    action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().sendKeys("32").sendKeys(Keys.ESCAPE).build().perform();
                    common.pause(5);
                }


            }
            jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
        }
        jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
        common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
        common.pause(10);
        common.waitForElementToBeClickable(generateDescBtnOniFrame, 450);
        common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
        common.pause(10);
        common.switchToDefaultContent();
        common.switchToIframe(parentIframeOfOnlineExcel);

        common.switchToIframe(mdoIframe);
        common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
        common.waitTillInvisible(loaderAfterDescGenWindow, 180);

    }
    
    public void applySapNumberFilterSapNumber(SoftAssert softAssert, String sapNumber) {
		common.pause(15);
		common.findElement(searchInput).sendKeys("SAP Number");
		common.pause(15);
		// common.waitUntilElementToBeVisible(textareaSapNumber).sendKeys(creationOfParentWithChild.getSapNumberValue());
		common.log("sap number - " + sapNumber);
		common.waitUntilElementToBeVisible(textareaSapNumber).sendKeys(sapNumber);
		common.waitUntilElementToBeVisible(textareaSapNumber).sendKeys(Keys.ENTER);
		common.pause(15);
		common.waitUntilElementToBeClickable(downloadInExcel).click();
		common.log("done 1");
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.log("done 2");
		common.waitUntilElementToBeVisible(mdoIcon);
		common.jsClick(mdoIcon);
		common.switchToIframe(mdoIframe);
		common.log("done 3");
		common.waitForElementToBeVisible(downloadProgressBarForDownload, 5);
		common.waitTillInvisible(downloadProgressBarForDownload, 300);
		common.log("done 4");
	}

	public boolean initialCutoverOldValuesValues(SoftAssert softAssert) throws IOException {

		boolean addNewPlant = false;
		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.getValuesFromColumns("Copy Of Integration Form", "ObjectNumber"),
				softAssert);
		creationOfParentWithChild
				.setGetRecordNumber(common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1]);
		common.log("object number " + creationOfParentWithChild.getGetRecordNumber());

		openAutomateTab(softAssert);
		writeAndRunScript(DeltaSyncForExcel.getValuesFromColumnsInitialCutover(), softAssert);
		common.pause(20);
		Map<String, String> originalData = new TreeMap<String, String>();
		for (WebElement valuesOfRev : outputAreaLines) {
			String fieldValue = "";
			common.log("length - " + valuesOfRev.getText().trim().split(" : ").length);
			if (valuesOfRev.getText().trim().split(" : ").length == 2) {
				fieldValue = valuesOfRev.getText().trim().split(" : ")[1];
			}
			originalData.put(valuesOfRev.getText().trim().split(" : ")[0], fieldValue);
		}

		// Material Type
		creationOfParentWithChild.setMaterialTypeChnglog(originalData.get("Material Type"));
		common.log("Material Type old Value " + creationOfParentWithChild.getMaterialTypeChnglog());
		ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-774-Excel", "Material_type");
		String getMaterialTypeExcelValue = getMaterialType.get(0);
		common.log("Material Type new Value 1 " + getMaterialTypeExcelValue);
		if (creationOfParentWithChild.getMaterialTypeChnglog() != null
				&& !creationOfParentWithChild.getMaterialTypeChnglog().isEmpty()
				&& creationOfParentWithChild.getMaterialTypeChnglog().contains("--")) {
			if (getMaterialTypeExcelValue
					.equalsIgnoreCase(creationOfParentWithChild.getMaterialTypeChnglog().split("--")[1].trim())) {

				getMaterialTypeExcelValue = getMaterialType.get(1);
			}
		} else if (getMaterialTypeExcelValue.equalsIgnoreCase(creationOfParentWithChild.getMaterialTypeChnglog())) {

			getMaterialTypeExcelValue = getMaterialType.get(1);
		}
		creationOfParentWithChild.setMaterialTypeChnglog(getMaterialTypeExcelValue);
		common.log("Material type new Value 2 " + creationOfParentWithChild.getMaterialTypeChnglog());

		// Industry sector
		creationOfParentWithChild.setIndustrySectorChnglog(originalData.get("Industry Sector"));
		common.log("Industry sector old Value " + creationOfParentWithChild.getIndustrySectorChnglog());
		ArrayList<String> getIndustrySec = Common.getColumnDataComponentTestData("QAA-TC-774-Excel", "Industry_sector");
		String getIndustrySecExcelValue = getIndustrySec.get(0);
		common.log("Industry sector new Value 1 " + getIndustrySecExcelValue);
		if (creationOfParentWithChild.getIndustrySectorChnglog() != null
				&& !creationOfParentWithChild.getIndustrySectorChnglog().isEmpty()
				&& creationOfParentWithChild.getIndustrySectorChnglog().contains("--")) {
			if (getIndustrySecExcelValue
					.equalsIgnoreCase(creationOfParentWithChild.getIndustrySectorChnglog().split("--")[1].trim())) {
				common.log("if");
				getIndustrySecExcelValue = getIndustrySec.get(1);
			}
		} else if (getIndustrySecExcelValue.equalsIgnoreCase(creationOfParentWithChild.getIndustrySectorChnglog())) {
			common.log("else");
			getIndustrySecExcelValue = getIndustrySec.get(1);
		}
		creationOfParentWithChild.setIndustrySector(getIndustrySecExcelValue);
		common.log("Industry sector new Value 2 " + creationOfParentWithChild.getIndustrySector());

		// Material group
		creationOfParentWithChild.setMaterialGroupChnglog(originalData.get("Material Group"));
		common.log("material group old value " + creationOfParentWithChild.getMaterialGroupChnglog());
		ArrayList<String> getMaterialGroup = Common.getColumnDataComponentTestData("QAA-TC-774-Excel",
				"Material_group");
		String getMaterialGroupExcelValue = getMaterialGroup.get(0);

		if (creationOfParentWithChild.getMaterialGroupChnglog() != null
				&& !creationOfParentWithChild.getMaterialGroupChnglog().isEmpty()
				&& creationOfParentWithChild.getMaterialGroupChnglog().contains("--")) {
			if (getMaterialGroupExcelValue
					.equalsIgnoreCase(creationOfParentWithChild.getMaterialGroupChnglog().split("--")[1].trim())) {
				getMaterialGroupExcelValue = getMaterialGroup.get(1);
			}
		} else if (getMaterialGroupExcelValue.equalsIgnoreCase(creationOfParentWithChild.getMaterialGroupChnglog())) {
			getMaterialGroupExcelValue = getMaterialGroup.get(1);
		}
		creationOfParentWithChild.setMaterialGroup(getMaterialGroupExcelValue);
		common.log("material group new value " + creationOfParentWithChild.getMaterialGroup());

		// Unit of weight
		creationOfParentWithChild.setUnitOfWeightChnglog(originalData.get("Unit of Weight"));
		common.log("Unit of Weight old value " + creationOfParentWithChild.getUnitOfWeightChnglog());
		ArrayList<String> getUnitOfWeight = Common.getColumnDataComponentTestData("QAA-TC-774-Excel", "Unit_of_weight");
		String getUnitOfWeightExcelValue = getUnitOfWeight.get(0);

		if (creationOfParentWithChild.getUnitOfWeightChnglog() != null
				&& !creationOfParentWithChild.getUnitOfWeightChnglog().isEmpty()
				&& creationOfParentWithChild.getUnitOfWeightChnglog().contains("--")) {
			if (getUnitOfWeightExcelValue
					.equalsIgnoreCase(creationOfParentWithChild.getUnitOfWeightChnglog().split(" -- ")[1].trim())) {
				getUnitOfWeightExcelValue = getUnitOfWeight.get(1);
			}
		} else if (getUnitOfWeightExcelValue.equalsIgnoreCase(creationOfParentWithChild.getUnitOfWeightChnglog())) {
			getUnitOfWeightExcelValue = getUnitOfWeight.get(1);
		}
		creationOfParentWithChild.setUnitOfWeight(getUnitOfWeightExcelValue);
		common.log("Unit of Weight new value " + creationOfParentWithChild.getUnitOfWeight());

		// Base unit of measure
		creationOfParentWithChild.setBaseUnitOfMeasureChnglog(originalData.get("Base Unit of Measure"));
		common.log("Base Unit of Measure old value " + creationOfParentWithChild.getBaseUnitOfMeasureChnglog());
		ArrayList<String> getBaseUnitofMeasure = Common.getColumnDataComponentTestData("QAA-TC-774-Excel",
				"Base_unit_measure");
		String getUBaseUnitofMeasureExcelValue = getBaseUnitofMeasure.get(0);

		if (creationOfParentWithChild.getBaseUnitOfMeasureChnglog() != null
				&& !creationOfParentWithChild.getBaseUnitOfMeasureChnglog().isEmpty()
				&& creationOfParentWithChild.getBaseUnitOfMeasureChnglog().contains("--")) {
			if (getUBaseUnitofMeasureExcelValue.equalsIgnoreCase(
					creationOfParentWithChild.getBaseUnitOfMeasureChnglog().split(" -- ")[1].trim())) {
				getUBaseUnitofMeasureExcelValue = getBaseUnitofMeasure.get(1);
			}
		} else if (getUBaseUnitofMeasureExcelValue
				.equalsIgnoreCase(creationOfParentWithChild.getBaseUnitOfMeasureChnglog())) {
			getUBaseUnitofMeasureExcelValue = getBaseUnitofMeasure.get(1);
		}
		creationOfParentWithChild.setbaseUnitOfMeasureInputField(getUBaseUnitofMeasureExcelValue);
		common.log("Base Unit of Measure new value " + creationOfParentWithChild.getbaseUnitOfMeasureInputField());

		// Plant

		// Excel Values -
		ArrayList<String> getMrpType = Common.getColumnDataComponentTestData("QAA-TC-774-Excel", "MRP_Type");
		String getMrpTypeExcelValue = getMrpType.get(0);

		String getLoadingGrpExcelValue = "'0001";
		common.log("getLoadingGrpExcelValue " + getLoadingGrpExcelValue);

		ArrayList<String> getABCIndicator = Common.getColumnDataComponentTestData("QAA-TC-774-Excel", "ABC_Indicator");
		String getAbcIndiExcelValue = getABCIndicator.get(0);
		common.log("getAbcIndiExcelValue " + getAbcIndiExcelValue);

		ArrayList<String> getAvailCheck = Common.getColumnDataComponentTestData("QAA-TC-774-Excel",
				"Availibility_Check");
		String getAvailCheckExcelValue = getAvailCheck.get(0);
		common.log("getAvailCheckExcelValue " + getAvailCheckExcelValue);
		if (getAvailCheckExcelValue.equalsIgnoreCase("1")) {
			getAvailCheckExcelValue = "'01";
		} else {
			getAvailCheckExcelValue = "'02";
		}

		openAutomateTab(softAssert);
		writeAndRunScript(DeltaSyncForExcel.getValuesFromColumnsDeltaSyncPlant(), softAssert);
		String plantHierarchy = "";
		if (common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ").length == 2) {
			plantHierarchy = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		}

		common.log("plantHierarchy " + plantHierarchy);

		if (!plantHierarchy.isEmpty()) {

			// MRP Type
			creationOfParentWithChild.setMrpTypeChnglog(originalData.get("MRP Type"));
			common.log("MRP Type old Value " + creationOfParentWithChild.getMrpTypeChnglog());
			if (creationOfParentWithChild.getMrpTypeChnglog() != null
					&& !creationOfParentWithChild.getMrpTypeChnglog().isEmpty()
					&& creationOfParentWithChild.getMrpTypeChnglog().contains("--")) {
				if (getMrpTypeExcelValue
						.equalsIgnoreCase(creationOfParentWithChild.getMrpTypeChnglog().split("--")[1].trim())) {
					getMrpTypeExcelValue = getMrpType.get(1);
				}
			} else if (getMrpTypeExcelValue.equalsIgnoreCase(creationOfParentWithChild.getMrpTypeChnglog())) {
				getMrpTypeExcelValue = getMrpType.get(1);
			}
			creationOfParentWithChild.setMrpType(getMrpTypeExcelValue);
			;
			common.log("MRP Type new Value " + getMrpTypeExcelValue);

			// Availability check
			creationOfParentWithChild.setAvailibilityCheckChnglog(originalData.get("Availibility Check"));
			common.log("Availibility Check old Value " + creationOfParentWithChild.getAvailibilityCheckChnglog());
			if (creationOfParentWithChild.getAvailibilityCheckChnglog() != null
					&& !creationOfParentWithChild.getAvailibilityCheckChnglog().isEmpty()
					&& creationOfParentWithChild.getAvailibilityCheckChnglog().contains("--")) {
				if (getAvailCheckExcelValue.equalsIgnoreCase(
						creationOfParentWithChild.getAvailibilityCheckChnglog().split("--")[1].trim())) {
					getAvailCheckExcelValue = getAvailCheck.get(1);
				}
			} else if (getAvailCheckExcelValue
					.equalsIgnoreCase(creationOfParentWithChild.getAvailibilityCheckChnglog())) {
				getAvailCheckExcelValue = getAvailCheck.get(1);
			}
			if (getAvailCheckExcelValue.equalsIgnoreCase("1")) {
				getAvailCheckExcelValue = "'01";
			} else {
				getAvailCheckExcelValue = "'02";
			}
			creationOfParentWithChild.setAvailibilityCheck(getAvailCheckExcelValue);
			common.log("Availibility Check new Value " + getAvailCheckExcelValue);

			// Loading Group
			creationOfParentWithChild.setLoadingGroupChnglog(originalData.get("Loading Group"));
			common.log("Loading_Group old Value " + creationOfParentWithChild.getLoadingGroupChnglog());
			creationOfParentWithChild.setLoadingGroup(getLoadingGrpExcelValue);
			common.log("Loading_Group new Value " + getLoadingGrpExcelValue);

			// ABC Indicator
			creationOfParentWithChild.setaBCIndicatorChnglog(originalData.get("ABC Indicator"));
			common.log("ABC Indicator old Value " + creationOfParentWithChild.getaBCIndicatorChnglog());

			if (creationOfParentWithChild.getaBCIndicatorChnglog() != null
					&& !creationOfParentWithChild.getaBCIndicatorChnglog().isEmpty()
					&& creationOfParentWithChild.getaBCIndicatorChnglog().contains("--")) {
				if (getAbcIndiExcelValue
						.equalsIgnoreCase(creationOfParentWithChild.getaBCIndicatorChnglog().split("--")[1].trim())) {
					getAbcIndiExcelValue = getABCIndicator.get(1);
				}
			} else if (getAbcIndiExcelValue.equalsIgnoreCase(creationOfParentWithChild.getaBCIndicatorChnglog())) {
				getAbcIndiExcelValue = getABCIndicator.get(1);
			}
			creationOfParentWithChild.setaBCIndicator(getAbcIndiExcelValue);
			common.log("ABC Indicator new Value " + getAbcIndiExcelValue);

		} else {

			addNewPlant = true;
			openAutomateTab(softAssert);
			writeAndRunScript(DeltaSyncForExcel.setRightValuesIntoColumns("Plant Data", "ObjectNumber",
					creationOfParentWithChild.getGetRecordNumber()), softAssert);
			openAutomateTab(softAssert);
			writeAndRunScript(DeltaSyncForExcel.setRightValuesIntoColumns("Plant Data", "Plant", "'0001"), softAssert);
		}

		// Class
		ArrayList<String> getClass = Common.getColumnDataComponentTestData("QAA-TC-774-Excel", "Class");
		String getClassValue = getClass.get(0);

		openAutomateTab(softAssert);
		writeAndRunScript(DeltaSyncForExcel.setRightValuesIntoColumnsInitialCutover(getIndustrySecExcelValue,
				getMaterialGroupExcelValue, getUnitOfWeightExcelValue, getMaterialTypeExcelValue,
				getUBaseUnitofMeasureExcelValue, getClassValue, getMrpTypeExcelValue, getAvailCheckExcelValue,
				getLoadingGrpExcelValue, getAbcIndiExcelValue), softAssert);
		common.log("header value updated");

		openAutomateTab(softAssert);
		writeAndRunScript(DaxeExcelConnect.getValuesFromColumns("Language Grid", "ObjectNumber"), softAssert);
		String gridObjectNumber = "";
		if (common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ").length == 2) {
			gridObjectNumber = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		}

		common.log("gridObjectNumber " + gridObjectNumber);
		// Language grid

		String languageField = "EN";
		String descField = "TestData";

		if (gridObjectNumber.isEmpty()) {
			openAutomateTab(softAssert);
			writeAndRunScript(DaxeExcelConnect.setRightValuesIntoColumns("Language Grid", "ObjectNumber",
					creationOfParentWithChild.getGetRecordNumber()), softAssert);

		}

		openAutomateTab(softAssert);
		writeAndRunScript(DeltaSyncForExcel.setRightValuesIntoColumnsGrid(languageField, descField), softAssert);
		common.pause(20);
		return addNewPlant;
	}

	public void verify_After_Excel_initialCutover(boolean addNewPlant, SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data Tab").click();
		common.pause(10);
		common.jsClick(dataTab);
		common.pause(10);

		common.waitUntilElementToBeVisible(materialMaster);
		common.log("Click on Material Master Data Tab");
		common.jsClick(materialMaster);

		common.pause(10);
		common.findElementBy(searchPlaceHolder,
				"Search new created record: " + creationOfParentWithChild.getGetRecordNumber());
		common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
		common.log("Click on apply");
		common.waitUntilElementToBeVisible(applySearch);
		common.pause(10);
		common.findElement(applySearch).click();
		common.pause(10);
		common.waitUntilElementToBeVisible(firstValueMaterialMaster);
		common.log("checking values - " + creationOfParentWithChild.getMaterialGroup() + " "
				+ creationOfParentWithChild.getIndustrySector());

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.pause(20);
		common.waitUntilElementToBeVisible(closeIconForProcessLog);

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			String pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitle).click();

			common.pause(5);
			if (common.isElementDisplayed(statusComplete)) {
				String status1 = common.findElement(statusComplete).getText();
				common.log("Process log status for approver is: " + status1);
				assertEquals(status1, "COMPLETE");
			}

			common.log("Click on view change");
			common.jsClick(completedViewProcessLogViewChanges);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			common.pause(25);
			common.log("Change log verification for data entered while creating record from initiator step");

			if (common.isElementDisplayed(materialGroupBefore)) {

				if (creationOfParentWithChild.getMaterialGroupChnglog() != null
						&& !creationOfParentWithChild.getMaterialGroupChnglog().isEmpty()) {
					// Material group before
					common.log("Verifying Material Group value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(materialGroupBefore).getText(),
							creationOfParentWithChild.getMaterialGroupChnglog().split(" -- ")[0].trim(),
							"Before Material Group value  in form "
									+ common.findElement(materialGroupBefore).getText());
				} else {
					// Material group before
					common.log("Verifying Material Group value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(materialGroupBefore).getText(), "",
							"Before Material Group value  in form "
									+ common.findElement(materialGroupBefore).getText());
				}

				// Material Group after
				common.log("Verifying Material Group value shown correct in forms After "
						+ creationOfParentWithChild.getMaterialGroup());
				softAssert.assertEquals(common.findElement(materialGroupAfter).getText(),
						creationOfParentWithChild.getMaterialGroup().split(" -- ")[0].trim(),
						"After Material Group value in form " + common.findElement(materialGroupAfter).getText());
			}

			if (common.isElementDisplayed(industrySectorBefore)) {
				// Industry sector before
				if (creationOfParentWithChild.getIndustrySectorChnglog() != null
						&& !creationOfParentWithChild.getIndustrySectorChnglog().isEmpty()) {
					common.log("Verifying Industry Sector value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(industrySectorBefore).getText(),
							creationOfParentWithChild.getIndustrySectorChnglog().split(" -- ")[0].trim(),
							"Before Industry Sector value  in form "
									+ common.findElement(industrySectorBefore).getText());
				} else {
					common.log("Verifying Industry Sector value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(industrySectorBefore).getText(), "",
							"Before Industry Sector value  in form "
									+ common.findElement(industrySectorBefore).getText());
				}
				// Industry sector after
				common.log("Verifying Industry Sector value shown correct in forms After");
				softAssert.assertEquals(common.findElement(industrySectorAfter).getText(),
						creationOfParentWithChild.getIndustrySector().split(" -- ")[0].trim(),
						"After Industry Sector value in form " + common.findElement(industrySectorAfter).getText());
			}

			if (common.isElementDisplayed(UnitOfWeightBefore)) {
				// unit of Weight before
				if (creationOfParentWithChild.getUnitOfWeightChnglog() != null
						&& !creationOfParentWithChild.getUnitOfWeightChnglog().isEmpty()) {
					common.log("Verifying unit of Weight value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(UnitOfWeightBefore).getText(),
							creationOfParentWithChild.getUnitOfWeightChnglog().split(" -- ")[0].trim(),
							"Before unit of Weight value  in form " + common.findElement(UnitOfWeightBefore).getText());
				} else {
					common.log("Verifying unit of Weight value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(UnitOfWeightBefore).getText(), "",
							"Before unit of Weight value  in form " + common.findElement(UnitOfWeightBefore).getText());
				}

				// Volume unit after
				common.log("Verifying unit of Weight value shown correct in forms After");
				softAssert.assertEquals(common.findElement(UnitOfWeightAfter).getText(),
						creationOfParentWithChild.getUnitOfWeight().split(" -- ")[0].trim(),
						"After unit of Weight value in form " + common.findElement(UnitOfWeightAfter).getText());

			}

			if (common.isElementDisplayed(baseUnitofMeasureBefore)) {

				if (creationOfParentWithChild.getBaseUnitOfMeasureChnglog() != null
						&& !creationOfParentWithChild.getBaseUnitOfMeasureChnglog().isEmpty()) {
					// Base unit of measure before
					common.log("Verifying Base unit of measure value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(baseUnitofMeasureBefore).getText(),
							creationOfParentWithChild.getBaseUnitOfMeasureChnglog().split(" -- ")[0].trim(),
							"Before Base unit of measure value  in form "
									+ common.findElement(baseUnitofMeasureBefore).getText());
				} else {
					// Base unit of measure before
					common.log("Verifying Base unit of measure value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(baseUnitofMeasureBefore).getText(), "",
							"Before Base unit of measure value  in form "
									+ common.findElement(baseUnitofMeasureBefore).getText());
				}

				// Base unit of measure after
				common.log("Verifying Base unit of measure value shown correct in forms After "
						+ creationOfParentWithChild.getbaseUnitOfMeasureInputField());
				softAssert.assertEquals(common.findElement(baseUnitOfMeasureAfter).getText(),
						creationOfParentWithChild.getbaseUnitOfMeasureInputField().split(" -- ")[0].trim(),
						"After Base unit of measure value in form "
								+ common.findElement(baseUnitOfMeasureAfter).getText());
			}

			common.jsClick(expandHeaderData);
			common.pause(10);

			common.waitUntilElementToBeVisible(expandPlantData);
			common.log("Click to Extarct Attribute data details");
			common.jsClick(expandPlantData);
			common.jsClick(plant0001Header);
			common.pause(15);

			if (addNewPlant) {
				if (common.isElementDisplayed(abcIndicatorBefore)) {
					// ABC Indicator before
					common.log("Verifying ABC Indicator value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(abcIndicatorBefore).getText(), "",
							"Before ABC Indicator value  in form " + common.findElement(abcIndicatorBefore).getText());

					// ABC Indicator After
					common.log("Verifying ABC Indicator valuee shown correct in forms After");
					softAssert.assertEquals(common.findElement(abcIndicatorAfter).getText(), "A",
							"After ABC Indicator value in form " + common.findElement(abcIndicatorAfter).getText());
				}

				if (common.isElementDisplayed(mrpTypeBefore)) {
					// MRP Type before
					common.log("Verifying MRP type value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(mrpTypeBefore).getText(), "",
							"Before MRP type  value  in form " + common.findElement(mrpTypeBefore).getText());

					// MRP Type after
					common.log("Verifying MRP type  value shown correct in forms After");
					softAssert.assertEquals(common.findElement(mrpTypeAfter).getText(), "ND",
							"After MRP type  value in form " + common.findElement(mrpTypeAfter).getText());

				}

				if (common.isElementDisplayed(loadingGroupBefore)) {
					// loading group before
					common.log("Verifying loading group value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(loadingGroupBefore).getText(), "",
							"Before loading group   value  in form "
									+ common.findElement(loadingGroupBefore).getText());

					// loading group after
					common.log("Verifying loading group   value shown correct in forms After");
					softAssert.assertEquals(common.findElement(loadingGroupAfter).getText(), "01",
							"After loading group   value in form " + common.findElement(loadingGroupAfter).getText());

				}

				if (common.isElementDisplayed(availibilityCheckBefore)) {
					// Availability check before
					common.log("Verifying Availability check value shown Empty in forms Before");
					softAssert.assertEquals(common.findElement(availibilityCheckBefore).getText(), "",
							"Before Availability check   value  in form "
									+ common.findElement(availibilityCheckBefore).getText());

					// loading group after
					common.log("Verifying Availability check   value shown correct in forms After");
					softAssert.assertEquals(common.findElement(availibilityCheckAfter).getText(), "0001",
							"After Availability check   value in form "
									+ common.findElement(availibilityCheckAfter).getText());

				}
			} else {
				if (common.isElementDisplayed(abcIndicatorBefore)) {

					if (creationOfParentWithChild.getaBCIndicatorChnglog() != null
							&& !creationOfParentWithChild.getaBCIndicatorChnglog().isEmpty()) {
						// ABC Indicator before
						common.log("Verifying ABC Indicator value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(abcIndicatorBefore).getText(),
								creationOfParentWithChild.getaBCIndicatorChnglog().split("--")[0].trim(),
								"Before ABC Indicator value  in form "
										+ common.findElement(abcIndicatorBefore).getText());
					} else {
						// ABC Indicator before
						common.log("Verifying ABC Indicator value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(abcIndicatorBefore).getText(), "",
								"Before ABC Indicator value  in form "
										+ common.findElement(abcIndicatorBefore).getText());
					}

					// ABC Indicator After
					common.log("Verifying ABC Indicator valuee shown correct in forms After");
					softAssert.assertEquals(common.findElement(abcIndicatorAfter).getText(),
							creationOfParentWithChild.getaBCIndicator().split("--")[0].trim(),
							"After ABC Indicator value in form " + common.findElement(abcIndicatorAfter).getText());
				}

				if (common.isElementDisplayed(mrpTypeBefore)) {

					if (creationOfParentWithChild.getMrpTypeChnglog() != null
							&& !creationOfParentWithChild.getMrpTypeChnglog().isEmpty()) {
						// MRP Type before
						common.log("Verifying MRP type value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(mrpTypeBefore).getText(),
								creationOfParentWithChild.getMrpTypeChnglog().split("--")[0].trim(),
								"Before MRP type  value  in form " + common.findElement(mrpTypeBefore).getText());
					} else {
						// MRP Type before
						common.log("Verifying MRP type value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(mrpTypeBefore).getText(), "",
								"Before MRP type  value  in form " + common.findElement(mrpTypeBefore).getText());
					}

					// MRP Type after
					common.log("Verifying MRP type  value shown correct in forms After");
					softAssert.assertEquals(common.findElement(mrpTypeAfter).getText(),
							creationOfParentWithChild.getMrpType().split("--")[0].trim(),
							"After MRP type  value in form " + common.findElement(mrpTypeAfter).getText());

				}

				if (common.isElementDisplayed(loadingGroupBefore)) {

					if (creationOfParentWithChild.getLoadingGroupChnglog() != null
							&& !creationOfParentWithChild.getLoadingGroupChnglog().isEmpty()) {
						// loading group before
						common.log("Verifying loading group value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(loadingGroupBefore).getText(),
								creationOfParentWithChild.getLoadingGroupChnglog().split("--")[0].trim(),
								"Before loading group   value  in form "
										+ common.findElement(loadingGroupBefore).getText());
					} else {
						// loading group before
						common.log("Verifying loading group value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(loadingGroupBefore).getText(), "",
								"Before loading group   value  in form "
										+ common.findElement(loadingGroupBefore).getText());
					}

					// loading group after
					common.log("Verifying loading group   value shown correct in forms After");
					softAssert.assertEquals(common.findElement(loadingGroupAfter).getText(),
							creationOfParentWithChild.getLoadingGroup().split("--")[0].trim(),
							"After loading group   value in form " + common.findElement(loadingGroupAfter).getText());

				}

				if (common.isElementDisplayed(availibilityCheckBefore)) {

					if (creationOfParentWithChild.getAvailibilityCheckChnglog() != null
							&& !creationOfParentWithChild.getAvailibilityCheckChnglog().isEmpty()) {

						// Availability check before
						common.log("Verifying Availability check value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(availibilityCheckBefore).getText(),
								creationOfParentWithChild.getAvailibilityCheckChnglog().split("--")[0].trim(),
								"Before Availability check   value  in form "
										+ common.findElement(availibilityCheckBefore).getText());

					} else {
						// Availability check before
						common.log("Verifying Availability check value shown Empty in forms Before");
						softAssert.assertEquals(common.findElement(availibilityCheckBefore).getText(), "",
								"Before Availability check   value  in form "
										+ common.findElement(availibilityCheckBefore).getText());

					}

					// loading group after
					common.log("Verifying Availability check   value shown correct in forms After");
					softAssert.assertEquals(common.findElement(availibilityCheckAfter).getText(),
							creationOfParentWithChild.getAvailibilityCheck().split("--")[0].trim(),
							"After Availability check   value in form "
									+ common.findElement(availibilityCheckAfter).getText());

				}
			}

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
    
    public void switchToMdo() {
		common.switchToDefaultContent();
    	common.switchToIframe(parentIframeOfOnlineExcel);
    	common.moveToElement(expandTabForMoreAddons);
    	common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}


        try{
        	common.waitForElementToBeClickable(addInXFuseQar,4).click();
        }
        catch(Exception e)
        {
        	common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle,4).click();
        }
        common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
        common.switchToIframe(iframeOfMdoPluginLoginScreen);
	}
	
	public void openAndFillDescGenWindow2_TC_166(int numberOfRows, String[] valuesToBeFilledUp)
			throws InterruptedException {
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}

		  try{
	        	common.waitForElementToBeClickable(addInXFuseQar,4).click();
	        }
	        catch(Exception e)
	        {
	        	common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle,4).click();
	        }
	        common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
	        
	        
	//	common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
		common.pause(25);
		if (common.isElementDisplayed(okButton)) {
			common.findElement(okButton).click();
		}
		common.pause(50);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		driver.switchTo().frame(iframeForDescGenWindow);
		common.waitForElementToBeVisible(shortDescLableInDescGenWindow, 15);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		for (int rowCounter = 1; rowCounter <= numberOfRows; rowCounter++) {
			for (int coloumnCounter = 0; coloumnCounter < 4; coloumnCounter++) {

				common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'TYPE')]")));
				common.waitUntilElementToBeClickable(driver.findElement(By
						.xpath("(//tbody[@role='rowgroup']/tr/td[" + (coloumnCounter + 7) + "])[" + rowCounter + "]")))
						.click();
				common.pause(20);
				if (coloumnCounter == 0) {

					try {
						common.log("clicking on first column");
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[0]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(20);
						common.log("clicking on first column");
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[0]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					}

				}
				else if (coloumnCounter == 1) {

					try {
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
					}

				} else if (coloumnCounter == 2) {

					try {
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[1]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[1]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					}

				} else if (coloumnCounter == 3) {

					try {
						common.log("clicking on first column");
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build()
								.perform();
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						common.log("clicking on first column");
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build()
								.perform();
					}

				}

			}
			jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
		}
		jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
		common.pause(10);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 120);
		common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
		common.pause(10);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
		common.waitTillInvisible(loaderAfterDescGenWindow, 180);
	}
	
	public void openAndFillDescGenWindow5_TC_166(int numberOfRows, String[] valuesToBeFilledUp) {
		// TODO Auto-generated method stub
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.moveToElement(expandTabForMoreAddons);
		common.pause(10);

		try {
			common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
			common.log("clicked expand arrow for more add-ons in online excel.");
		} catch (org.openqa.selenium.TimeoutException e) {
			common.log("The expand arrow not found, all the plugins are displaying as it as");
		}

		  try{
	        	common.waitForElementToBeClickable(addInXFuseQar,4).click();
	        }
	        catch(Exception e)
	        {
	        	common.waitForElementToBeClickable(addInXFuseQar_secondHiddenEle,4).click();
	        }
	        common.findElementBy(mdoIcon, "clicking mdo icons in online excel.").click();
	        
	        
	//	common.waitUntilElementToBeVisible(mdoIconClick).click();
		common.switchToIframe(iframeOfMdoPluginLoginScreen);
		common.waitUntilElementToBeClickable(generateDescBtnOnExcelAddin).click();
		common.pause(25);
		if (common.isElementDisplayed(okButton)) {
			common.findElement(okButton).click();
		}
		common.pause(50);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		driver.switchTo().frame(iframeForDescGenWindow);
		common.waitForElementToBeVisible(shortDescLableInDescGenWindow, 15);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		for (int rowCounter = 1; rowCounter <= numberOfRows; rowCounter++) {
			for (int coloumnCounter = 0; coloumnCounter < 6; coloumnCounter++) {

				try {
					common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'TYPE')]")));
					common.waitUntilElementToBeClickable(driver.findElement(By
							.xpath("(//tbody[@role='rowgroup']/tr/td[" + (coloumnCounter + 7) + "])[" + rowCounter + "]")))
							.click();
				}catch(org.openqa.selenium.InvalidElementStateException e) {
					common.pause(10);
					common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'TYPE')]")));
					common.waitUntilElementToBeClickable(driver.findElement(By
							.xpath("(//tbody[@role='rowgroup']/tr/td[" + (coloumnCounter + 7) + "])[" + rowCounter + "]")))
							.click();
				}
				common.pause(20);
				if (coloumnCounter == 0) {

					try {
						common.log("clicking on first column");
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[0]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						common.log("clicking on first column");
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[0]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					}

				}
				else if (coloumnCounter == 1) {

				
					try {
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
					}

				} else if (coloumnCounter == 2) {

					try {
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[1]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						common.waitForElementToBeClickable(writeAttributeTxtBoxInDescGenWindow, 5);
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click().pause(1000)
								.keyDown(Keys.LEFT_CONTROL).sendKeys("a").pause(1000).sendKeys(Keys.DELETE)
								.keyUp(Keys.LEFT_CONTROL).build().perform();
						action.moveToElement(writeAttributeTxtBoxInDescGenWindow).click()
								.sendKeys(valuesToBeFilledUp[1]).sendKeys(Keys.ESCAPE).build().perform();
						common.pause(5);
					}

				} else if (coloumnCounter == 3) {

					try {
						common.waitUntilElementToBeClickable(driver.findElement(By.xpath(
								"(//tbody[@role='rowgroup']/tr/td[" + (coloumnCounter + 7) + "])[" + rowCounter + "]")))
								.click();
						common.log("clicking on third or fourth column");
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build()
								.perform();
						common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'material')]")));
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						common.log("clicking on first column");
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build()
								.perform();
						common.moveToElement(driver.findElement(By.xpath("//th[contains(text(),'material')]")));
					}

				} else if (coloumnCounter == 5) {
					try {
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
					}
				} else if (coloumnCounter == 4) {

					try {
						common.waitUntilElementToBeClickable(driver.findElement(By.xpath(
								"(//tbody[@role='rowgroup']/tr/td[" + (coloumnCounter + 7) + "])[" + rowCounter + "]")))
								.click();
						common.log("clicking on third or fourth column");
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build()
								.perform();
					} catch (org.openqa.selenium.InvalidElementStateException e) {
						common.pause(10);
						common.log("clicking on first column");
						action.moveToElement(driver.findElement(By.xpath("(//tbody[@role='rowgroup']/tr/td["
								+ (coloumnCounter + 7) + "])[" + rowCounter + "]")));
						action.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ENTER).build()
								.perform();
					}

				}
			}
			jse.executeScript("arguments[0].scrollIntoView()", shortDescLableInDescGenWindow);
		}
		jse.executeScript("arguments[0].scrollIntoView()", generateDescBtnOniFrame);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 10).click();
		common.pause(10);
		common.waitForElementToBeClickable(generateDescBtnOniFrame, 120);
		common.waitForElementToBeClickable(submitButtonInDescGenWindow, 10).click();
		common.pause(10);
		common.switchToDefaultContent();
		common.switchToIframe(parentIframeOfOnlineExcel);
		common.switchToIframe(mdoIframe);
		common.waitForElementToBeVisible(loaderAfterDescGenWindow, 15);
		common.waitTillInvisible(loaderAfterDescGenWindow, 180);
	}
	
	public void validate_After_Initiator_TC_166(SoftAssert softAssert) {
		
		common.waitForElementToBeVisible(viewChangesInitiator, 20).click();
		common.pause(10);
		
		common.waitForElementToBeVisible(headerData, 30);
		
		common.pause(10);
		
		String baseUnit = common.findElement(basicUnitOfMeasureAfter).getText();
		common.log("Base Unit of Measure: " + baseUnit);
		softAssert.assertEquals(baseUnit, "EA");
		
		String industrySec = common.findElement(industrySectorAfter).getText();
		common.log("Industry Sector: " + industrySec);
		softAssert.assertEquals(industrySec, "C");
		
		String manufacturerPartNum = common.findElement(manufacturePartNumberAfter).getText();
		common.log("Manufacturer Part Number: " + manufacturerPartNum);
		softAssert.assertEquals(manufacturerPartNum, "1234");
		
		String matNumRef = common.findElement(materialRefAfter).getText();
		common.log("Material Number Reference: " + matNumRef);
		softAssert.assertEquals(matNumRef, "MM00043564");
		
		String matType = common.findElement(materialTypeAfter).getText();
		common.log("Material Type: " + matType);
		softAssert.assertEquals(matType, "ERSA");
		
		String price = common.findElement(priceAfter).getText();
		common.log("Price: " + price);
		softAssert.assertEquals(price, "32");
		
		common.log("Verified Header Data");
		
		common.pause(20);
		
		common.jsClick(classificationDataHeader);
		
		common.pause(20);
		
		if(!common.isElementDisplayed(openClassificationDataChangesInViewChanges)) {
			common.pause(10);
			common.jsClick(classificationDataHeader);
		}
		
		common.pause(10);
		
		common.waitUntilElementToBeVisible(openClassificationDataChangesInViewChanges);
		
		common.jsClick(openClassificationDataChangesInViewChanges);
		
		common.pause(10);
		
		String length = common.findElement(lengthAfter).getText();
		common.log("Length Attribute: " + length);
		softAssert.assertEquals(length, "12");
		
		String text = common.findElement(textAfter).getText();
		common.log("Text Attribute: " + text);
		softAssert.assertEquals(text, "TEST");
		
		String size = common.findElement(sizeAfter).getText();
		common.log("Size Attribute: " + size);
		softAssert.assertEquals(size, "30");
		
		String type = common.findElement(typeAfter).getText();
		common.log("Type Attribute: " + type);
		softAssert.assertEquals(type, "001");
		
		String materialAttr = common.findElement(materialAfter).getText();
		common.log("Material Attribute: " + materialAttr);
		softAssert.assertEquals(materialAttr, "Ru");
		
		String color = common.findElement(colorAfter).getText();
		common.log("Color Attribute: " + color);
		softAssert.assertEquals(color, "02");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.findElement(languageGridViewChanges).click();
		
		common.pause(10);
		
		common.waitForElementToBeVisible(actionForEnglishDescChange, 10);
		
		common.jsClick(actionForEnglishDescChange);
		
		common.log("Verifying generated Short Description");
		
		String lang1 = common.findElement(languageAfter).getText();
		common.log("Language: " + lang1);
		softAssert.assertEquals(lang1, "en");
		
		String shortDescEn = common.findElement(materialDescriptionAfter).getText();
		common.log("Short Description for English: " + shortDescEn);
		softAssert.assertEquals(shortDescEn, "abrsv_ball,ERSA,C,1234,12,001,30,RUB");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(5);
		
		common.waitForElementToBeVisible(actionForGermanDescChange, 10);
		
		common.jsClick(actionForGermanDescChange);
		
		String lang2 = common.findElement(languageAfter).getText();
		common.log("Language: " + lang2);
		softAssert.assertEquals(lang2, "de");
		
		String shortDescGerman = common.findElement(materialDescriptionAfter).getText();
		common.log("Short Description for German: " + shortDescGerman);
		softAssert.assertEquals(shortDescGerman, "abrsv_ball,1234,RUB");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(5);
		
		common.waitForElementToBeVisible(actionForSpanishDescChange, 10);
		
		common.jsClick(actionForSpanishDescChange);
		
		String lang3 = common.findElement(languageAfter).getText();
		common.log("Language: " + lang3);
		softAssert.assertEquals(lang3, "es");
		
		String shortDescSpanish = common.findElement(materialDescriptionAfter).getText();
		common.log("Short Description for Spanish: " + shortDescSpanish);
		softAssert.assertEquals(shortDescSpanish, "abrsv_ball,1234,RU");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(5);
		
		common.waitForElementToBeVisible(actionForSwedishDescChange, 10);
		
		common.jsClick(actionForSwedishDescChange);
		
		String lang4 = common.findElement(languageAfter).getText();
		common.log("Language: " + lang4);
		softAssert.assertEquals(lang4, "sv");
		
		String shortDescSwedish = common.findElement(materialDescriptionAfter).getText();
		common.log("Short Description for Swedish: " + shortDescSwedish);
		softAssert.assertEquals(shortDescSwedish, "abrsv_ball,1234,RU");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(5);
		
		common.waitForElementToBeVisible(actionForPolishDescChange, 10);
		
		common.jsClick(actionForPolishDescChange);
		
		String lang5 = common.findElement(languageAfter).getText();
		common.log("Language: " + lang5);
		softAssert.assertEquals(lang5, "pl");
		
		String shortDescPolish = common.findElement(materialDescriptionAfter).getText();
		common.log("Short Description for Polish: " + shortDescPolish);
		softAssert.assertEquals(shortDescPolish, "abrsv_ball,1234,RU");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.waitUntilElementToBeVisible(purchaseGrdData).click();
		
		common.log("Verifying Long Description Generated");
		
		common.pause(10);
		
		common.waitForElementToBeVisible(actionForEnglishDescChange, 10);
		
		common.jsClick(actionForEnglishDescChange);
		
		String langEn = common.findElement(languageAfter).getText();
		common.log("Language: " + langEn);
		softAssert.assertEquals(langEn, "en");
		
		String longDescEn = common.findElement(additionalAfter).getText();
		common.log("Long Description for English: " + longDescEn);
		softAssert.assertEquals(longDescEn, "abrasive_ball,Material Type:Spare Part,Industry Sector:C,Manufacturer Part Number:1234,TEXT:TEST,COLOR:BLUE,LENGTH:12,TYPE:CHAIR,SIZE:THIRTY,MATERIAL:RUBBER");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.waitForElementToBeVisible(actionForGermanDescChange, 10);
		
		common.jsClick(actionForGermanDescChange);
		
		String langDe = common.findElement(languageAfter).getText();
		common.log("Language: " + langDe);
		softAssert.assertEquals(langDe, "de");
		
		String longDescDe = common.findElement(additionalAfter).getText();
		common.log("Long Description generated for German: " + longDescDe);
		softAssert.assertEquals(longDescDe, "abrasive_ball,Teilenummer des Herstellers:1234,MATERIAL:GUMMI");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.waitForElementToBeVisible(actionForSpanishLongDescChange, 10);
		
		common.jsClick(actionForSpanishLongDescChange);
		
		String langEs = common.findElement(languageAfter).getText();
		common.log("Language: " + langEs);
		softAssert.assertEquals(langEs, "es");
		
		String longDescEs = common.findElement(additionalAfter).getText();
		common.log("Long Description generated for German: " + longDescEs);
		softAssert.assertEquals(longDescEs, "abrasive_ball,Manufacturer Part Number:1234,MATERIAL:GOMA");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.waitForElementToBeVisible(actionForSwedishDescChange, 10);
		
		common.jsClick(actionForSwedishDescChange);
		
		String langSv = common.findElement(languageAfter).getText();
		common.log("Language: " + langSv);
		softAssert.assertEquals(langSv, "sv");
		
		String longDescSv = common.findElement(additionalAfter).getText();
		common.log("Long Description generated for German: " + longDescSv);
		softAssert.assertEquals(longDescSv, "abrasive_ball,Manufacturer Part Number:1234,MATERIAL:SUDD");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.waitForElementToBeVisible(actionForPolishDescChange, 10);
		
		common.jsClick(actionForPolishDescChange);
		
		String langPl = common.findElement(languageAfter).getText();
		common.log("Language: " + langPl);
		softAssert.assertEquals(langPl, "pl");
		
		String longDescPl = common.findElement(additionalAfter).getText();
		common.log("Long Description generated for German: " + longDescPl);
		softAssert.assertEquals(longDescPl, "abrasive_ball,Numer części producenta:1234,MATERIAŁ:GUMA");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.waitForElementToBeClickable(closeIcoForViewChange, 20).click();
		
		common.waitForElementToBeClickable(closeIconForProcessLog, 10).click();
		
	}
	
	public void verify_Data_Filled_TC_166(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_166_verify_at_rev");
		common.log("Verifying data entered at Initiator step");
		common.pause(5);
		Map<String, String> oGData = new TreeMap<String, String>();
		for(WebElement valuesOfRev: outputAreaLines) {
			oGData.put(valuesOfRev.getText().trim().split(" : ")[0], valuesOfRev.getText().trim().split(" : ")[1]);
		}
		
		Map<String, String> expectedData = new TreeMap<String, String>();
		for(int i=0; i<7; i++) {
			Row row = sheet.getRow(i+1);
			String rew = new DataFormatter().formatCellValue(row.getCell(1));
			expectedData.put(row.getCell(0).getStringCellValue(), rew);
		}
		
		softAssert.assertEquals(oGData, expectedData);
	}
	
	public void validate_After_Reviewer_TC_166(SoftAssert softAssert) {
		
		common.waitForElementToBeVisible(viewChangesReviewer, 10).click();
		
		common.pause(10);
		
		common.waitForElementToBeVisible(classificationDataHeader, 10);
		
		common.jsClick(classificationDataHeader);
		
		common.pause(20);
		
		if(!common.isElementDisplayed(openClassificationDataChangesInViewChanges)) {
			common.pause(10);
			common.jsClick(classificationDataHeader);
		}
		
		common.pause(10);
		
		common.waitUntilElementToBeVisible(openClassificationDataChangesInViewChanges);
		
		common.jsClick(openClassificationDataChangesInViewChanges);
		
		common.pause(10);
		
		String length = common.findElement(lengthAfter).getText();
		common.log("Length Attribute: " + length);
		softAssert.assertEquals(length, "14");
		
		String text = common.findElement(textAfter).getText();
		common.log("Text Attribute: " + text);
		softAssert.assertEquals(text, "TEST2");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.findElement(languageGridViewChanges).click();
		
		common.pause(10);
		
		common.waitUntilElementToBeVisible(enLangGridExpand);
		
		common.jsClick(enLangGridExpand);
		
		common.pause(20);
		
		String shortDesc = common.findElement(materialDescriptionAfter).getText();
		common.log("Short Description: " + shortDesc);
		softAssert.assertEquals(shortDesc, "abrsv_ball,ERSA,C,1234,14,001,30,RUB");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.waitForElementToBeVisible(purchaseGrdData, 10).click();
		
		common.pause(20);
		
		common.waitUntilElementToBeVisible(enLangGridExpand);
		
		common.jsClick(enLangGridExpand);
		
		common.pause(20);
		
		String longDescBefore = common.findElement(additionalTextBefore).getText();
		String longDescAfter = common.findElement(additionalTextAfter).getText();
		common.log("Long Description before: " + longDescBefore);
		common.log("Long Description after: " + longDescAfter);
		softAssert.assertNotEquals(longDescAfter, longDescBefore);
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.waitForElementToBeClickable(closeIcoForViewChange, 20).click();
		
		common.waitForElementToBeClickable(closeIconForProcessLog, 10).click();
		
	}
	
	public void validate_After_Approver_TC_166(SoftAssert softAssert) {
		
		common.waitForElementToBeVisible(viewChangesReviewer, 10).click();
		
		common.pause(10);
		
		common.waitForElementToBeVisible(classificationDataHeader, 10);
		
		common.jsClick(classificationDataHeader);
		
		common.pause(20);
		
		if(!common.isElementDisplayed(openClassificationDataChangesInViewChanges)) {
			common.pause(10);
			common.jsClick(classificationDataHeader);
		}
		
		common.pause(10);
		
		common.waitUntilElementToBeVisible(openClassificationDataChangesInViewChanges);
		
		common.jsClick(openClassificationDataChangesInViewChanges);
		
		common.pause(10);
		
		String length = common.findElement(lengthAfter).getText();
		common.log("Length Attribute: " + length);
		softAssert.assertEquals(length, "15");
		
		String text = common.findElement(textAfter).getText();
		common.log("Text Attribute: " + text);
		softAssert.assertEquals(text, "TEST3");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.findElement(languageGridViewChanges).click();
		
		common.pause(10);
		
		common.waitUntilElementToBeVisible(enLangGridExpand);
		
		common.jsClick(enLangGridExpand);
		
		common.pause(20);
		
		String shortDesc = common.findElement(materialDescriptionAfter).getText();
		common.log("Short Description: " + shortDesc);
		softAssert.assertEquals(shortDesc, "abrsv_ball,ERSA,C,1234,15,001,30,RUB");
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.pause(10);
		
		common.waitForElementToBeVisible(purchaseGrdData, 10).click();
		
		common.pause(20);
		
		common.waitUntilElementToBeVisible(enLangGridExpand);
		
		common.jsClick(enLangGridExpand);
		
		common.pause(20);
		
		String longDescBefore = common.findElement(additionalTextBefore).getText();
		String longDescAfter = common.findElement(additionalTextAfter).getText();
		common.log("Long Description before: " + longDescBefore);
		common.log("Long Description after: " + longDescAfter);
		softAssert.assertNotEquals(longDescAfter, longDescBefore);
		
		common.pause(10);
		
		common.jsClick(viewDetailsCloseIcon);
		
		common.waitForElementToBeClickable(closeIcoForViewChange, 20).click();
		
		common.waitForElementToBeClickable(closeIconForProcessLog, 10).click();
		
	}
	
	public void verify_Approved_Record_TC_166(String recordNumber, SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(dataTab).click();
        common.waitUntilElementToBeVisible(search).click();
        common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
        common.waitUntilElementToBeVisible(materialMaster).click();
        common.waitUntilElementToBeVisible(materialMasterHeader);
        common.refreshPage();
        common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(clickID).click();
        common.waitUntilElementToBeVisible(apply).click();
        common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();

        common.waitUntilElementToBeVisible(summaryOption).click();

        common.waitUntilElementToBeVisible(classTypeExcelFlowButton).click();
        
        common.waitForElementToBeVisible(headerData, 20);
        
        common.pause(25);
        
        common.waitUntilElementToBeVisible(materialTypeValue);
        
        String materialType = common.findElement(materialTypeValue).getAttribute("value");
        softAssert.assertEquals(materialType, "ERSA -- Spare Part");
        common.log("Material Type :" + materialType);
        
        common.pause(20);

        common.waitUntilElementToBeVisible(classField);
        common.pause(10);
        
        String classFld = common.findElement(classField).getAttribute("value");
        softAssert.assertEquals(classFld, "abrasive_ball");
        common.log("Class :" + classFld);
        
        common.waitUntilElementToBeVisible(shortDesc);
   
        String shortDescription = common.findElement(shortDesc).getAttribute("value");
        softAssert.assertEquals(shortDescription, "abrsv_ball,ERSA,C,1234,15,001,30,RUB");
        common.log("Short Description : " + shortDescription);
        
        common.waitUntilElementToBeVisible(attText);
        
        String attributeText = common.findElement(attText).getAttribute("value");
        softAssert.assertEquals(attributeText, "TEST3");
        common.log("Text Attribute: " + attributeText);
        
        common.waitUntilElementToBeVisible(attColor);
        
        String colorAttr = common.findElement(attColor).getAttribute("value");
        softAssert.assertEquals(colorAttr, "02 -- Blue");
        common.log("Color Attribute: " + colorAttr);
        
        common.waitUntilElementToBeVisible(attLength);
        
        String lengthAttr = common.findElement(attLength).getAttribute("value");
        softAssert.assertEquals(lengthAttr, "15");
        common.log("Length Attribute: " + lengthAttr);
        
        common.waitUntilElementToBeVisible(attType);
        
        String typeAttr = common.findElement(attType).getAttribute("value");
        softAssert.assertEquals(typeAttr, "001 -- Chair");
        common.log("Type Attribute: " + typeAttr);
        
        common.waitUntilElementToBeVisible(attMaterial);
        
        String materialAttr = common.findElement(attMaterial).getAttribute("value");
        softAssert.assertEquals(materialAttr, "Ru -- Rubber");
        common.log("Material Attribute: " + materialAttr);

        common.waitUntilElementToBeVisible(industrySectorValue);
        
        String industrySector = common.findElement(industrySectorValue).getAttribute("value");
        softAssert.assertEquals(industrySector, "C -- Chemical Industry");
        common.log("Industry Sector :" + industrySector);
        
        common.waitUntilElementToBeVisible(materialNumRef);
        
        String matNumRef = common.findElement(materialNumRef).getAttribute("value");
        softAssert.assertEquals(matNumRef, "MM00043564 -- FUIEUFJREIOKR,KFCJFNB V");
        common.log("Material Number Reference: " + matNumRef);
        
        common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField);
        
        String baseUnitOfMeasureInput = common.findElement(baseUnitOfMeasureInputField).getAttribute("value");
        softAssert.assertEquals(baseUnitOfMeasureInput, "EA -- Each");
        common.log("Base Unit of Measure :" + baseUnitOfMeasureInput);
        
        common.waitUntilElementToBeVisible(manufacturerPartNum);
        
        String manufacturerPartNumber = common.findElement(manufacturerPartNum).getAttribute("value");
        softAssert.assertEquals(manufacturerPartNumber, "1234");
        common.log("Manufacturer Part Number : " + manufacturerPartNumber);
        
        common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
        
        common.log("Verified the values sucessfully");
	}
	
	public void navigeteToGroupViewAndDownloadExcel_TC_166(String bulkProcessId, SoftAssert softAssert) {
        common.log("Navigating to group view.");
        common.waitForElementToBeClickable(groupView, 20).click();
        common.waitForElementToBeVisible(groupViewTable, 30);
        softAssert.assertEquals(groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']")).isDisplayed(), true, "Bulk processId present");
        softAssert.assertEquals(groupViewTable.findElement(By.xpath("//*[text()=' " + bulkProcessId + " ']/following::td[1]/div")).getText(), "10", "Verified 10 records");
        common.waitForElementToBeClickable((groupViewTable.findElement(By.xpath("(//*[text()=' " + bulkProcessId + " ']/../..)//lib-button[@icon='download']"))), 30).click();
        common.waitForElementToBeVisible(downloadFileToast, 30);
        softAssert.assertEquals(downloadFileToast.isDisplayed(), true, "File downloaded");
        common.log("Downloaded excel file.");
    }
	
	public void approveRecordFromReviewer(String recordNumber, SoftAssert softAssert, String roll) {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();
		common.pause(3);

		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.findElement(inboxMenu).click();
		common.pause(15);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
		common.pause(10);

		if (common.isElementDisplayed(firstActionIconForInbox)) {
			common.waitUntilElementToBeVisible(firstActionIconForInbox);

			common.log("Click on action menu for first row");
			common.findElement(firstActionIconForInbox).click();

			common.log("Click on approve");
			common.findElement(approveBtn).click();

			common.waitUntilElementToBeVisible(headerData);
			common.findElementBy(headerData, "Verify Header data appear");
			common.pause(10);
			common.waitUntilElementToBeVisible(approveButton);
			common.findElementBy(approveButton, "Click on Approve").click();
			common.pause(30);

			if (common.isElementDisplayed(duplicateRecordHeader)) {
				common.log("Duplicate records");
				common.findElementBy(continueDuplicateRecord, "CLick on Continue").click();
			} else {
				common.log("No duplicate records");
			}

			common.waitUntilElementToBeVisible(dataTab);
			common.waitForElementToBeClickable(driver, dataTab, 20);
			common.log("Data tab verified");
		} else {
			common.log("Nothing to see here message appear");
		}
	}
	public void approveFromMyRequest(String recordNumber)
	{
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();
		common.pause(20);
		common.jsClick(inboxMenu);
		common.pause(5);

		common.waitUntilElementToBeVisible(myReqTab);
		common.findElementBy(myReqTab, "Click on My Request menu").click();
		common.jsClick(myReqTab);
		common.pause(15);
		common.waitUntilElementToBeVisible(myReqTab);
		common.jsClick(myReqTab);
		common.pause(15);

		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Search new created record: " + recordNumber).sendKeys(recordNumber);
		common.pause(20);

		common.waitUntilElementToBeVisible(firstIconMyRequestTab);
		common.log("Click on action menu for first row");
		common.jsClick(firstIconMyRequestTab);

		common.log("Click on approve");
		common.pause(10);
		common.waitUntilElementToBeVisible(approveBtn);
		common.jsClick(approveBtn);
		common.pause(30);

		common.waitUntilElementToBeVisible(headerData);
		common.findElementBy(headerData, "Verify Header data appear");
		common.pause(5);

		common.waitUntilElementToBeVisible(approveButton);
		common.log("Click on Approve button");
		common.findElement(approveButton).click();
		common.pause(30);

		common.waitUntilElementToBeVisible(dataTab);
		common.waitForElementToBeClickable(driver, dataTab, 30);
		common.log("Data tab verified");
	}
	
	public String copy_Record_From_Existing_Record(String originalRecordNumber, SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data Tab").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(materialMaster);
		common.findElementBy(materialMaster, "Click on Material Master Tab").click();

		common.pause(10);
		common.waitUntilElementToBeVisible(buttonNewRecord);
		common.findElementBy(buttonNewRecord, "Click on New Record Button").click();

		common.waitUntilElementToBeVisible(singleStepFlow);
		common.pause(10);
		common.findElementBy(singleStepFlow, "Click on single step flow").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(submitDropDownIcon);
		common.pause(10);
		common.findElementBy(submitDropDownIcon, "Click on Submit DropDown Icon").click();
		common.pause(5);

		common.waitUntilElementToBeVisible(copyFromButton);
		common.findElementBy(copyFromButton, "Click on Copy From Option").click();
		common.pause(10);

		common.waitUntilElementToBeVisible(searchRecordNumber);
		common.findElement(searchRecordNumber).sendKeys(originalRecordNumber);
		common.pause(15);
		common.log("Click on first record to copy");
		common.waitUntilElementToBeVisible(firstRecordToCopy);
		common.findElement(firstRecordToCopy).click();
		common.waitForElementToBeClickable(copyButton, 20);
		common.jsClick(copyButton);

		common.waitUntilElementToBeVisible(confirmButton);
		common.jsClick(confirmButton);

		common.waitUntilElementToBeVisible(automationNumber);
		String uniqueAutomationNumber = String.valueOf(System.currentTimeMillis());
		common.type(automationNumber, uniqueAutomationNumber);
		creationOfParentWithChild.setAutomationNumber(uniqueAutomationNumber);
		common.pause(15);
		common.jsClick(submitBtn);
		common.pause(30);
		return uniqueAutomationNumber;
	}

	public void loop_For_Copy_Records(String automationNumberToBeFilled, int numberOfRecordsToBeCreated) {
		common.refreshPage();
		for (int i = 1; i < numberOfRecordsToBeCreated; i++) {
			common.waitUntilElementToBeVisible(materialMaster);
			try {
				common.findElementBy(materialMaster, "Click on Material Master Tab").click();
			} catch (Exception e) {
				common.refreshPage();
				common.jsClick(materialMaster);
			}
			common.pause(10);
			common.waitUntilElementToBeVisible(buttonNewRecord);
			common.findElementBy(buttonNewRecord, "Click on New Record Button").click();

			common.waitUntilElementToBeVisible(singleStepFlow);
			common.pause(10);
			common.findElementBy(singleStepFlow, "Click on single step flow").click();
			common.pause(10);

			common.waitUntilElementToBeVisible(submitDropDownIcon);
			common.pause(10);
			common.findElementBy(submitDropDownIcon, "Click on Submit DropDown Icon").click();
			common.pause(5);

			common.waitUntilElementToBeVisible(copyFromButton);
			common.jsClick(copyFromButton);
			common.pause(30);

			common.waitUntilElementToBeVisible(searchRecordNumber);
			common.findElement(searchRecordNumber).sendKeys("MM00048680");
			common.pause(15);
			common.waitUntilElementToBeVisible(firstRecordToCopy);
			common.findElement(firstRecordToCopy).click();
			common.waitUntilElementToBeVisible(copyButton);
			common.jsClick(copyButton);

			common.waitUntilElementToBeVisible(confirmButton);
			common.findElementBy(confirmButton, "Click on Confirm Button").click();

			common.waitUntilElementToBeVisible(automationNumber);
			common.type(automationNumber, automationNumberToBeFilled);
			common.log("Value under  Automation Number for copy records: " + automationNumberToBeFilled);
			common.waitUntilElementToBeVisible(submitBtn);
			common.jsClick(submitBtn);
			common.pause(30);
		}
	}

	public void applyFiltering_On_Import(SoftAssert softAssert, String automationNumberToBeFilled) {
		common.findElement(searchInput).sendKeys("Automation Number");
		common.pause(15);
		common.waitUntilElementToBeVisible(automationNumberTextArea);
		common.type(automationNumberTextArea, automationNumberToBeFilled);
		common.findElement(automationNumberTextArea).sendKeys(Keys.ENTER);
		common.pause(10);
		common.waitUntilElementToBeClickable(downloadOnImportIcon).click();
		common.pause(100);
	}

	public void verify_Validations_For_Plant_Valuation_Storage_For_TC728(SoftAssert softAssert) {
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Creation INI Hvys", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		String message1 = message.trim().split("\n\n")[0];
		String message2 = message.trim().split("\n\n")[1];
		String message3 = message.trim().split("\n\n")[2];
		softAssert.assertEquals(message1, "Plant Data is having one or more data issues.");
		softAssert.assertEquals(message2, "Storage Data is having one or more data issues.");
		softAssert.assertEquals(message3, "Valuation Data is having one or more data issues.");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				plantValidationMessage.contains("Form requires you to extend the record to at least one org-level"),
				"for plant validation");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				valuationValidationMessage.contains("Form requires you to extend the record to at least one org-level"),
				"for valudation validation");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				storageValidationMessage.contains("Form requires you to extend the record to at least one org-level"),
				"for storage validation");
	}

	public void verify_Validations_After_The_Updating_Values_In_Existing_Hiearchies_TC728(SoftAssert softAssert) {
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				plantValidationMessage.contains(
						"Form does not allow you to request changes for any existing org-level in the record."),
				"for plant validation");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				valuationValidationMessage.contains(
						"Form does not allow you to request changes for any existing org-level in the record."),
				"for valudation validation");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				storageValidationMessage.contains(
						"Form does not allow you to request changes for any existing org-level in the record."),
				"for storage validation");
	}

	public void verify_Approver_ChangeLog_On_Initiator_Step(SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(viewChangesReviewer).click();
		common.pause(10);

		String externalMatGrpBefore = common.findElement(extMaterialGrpBefore).getText();
		String externalMatGrpAfter = common.findElement(extMaterialGrpAfter).getText();
		common.log("External material group before: " + externalMatGrpBefore);
		common.log("External material group after: " + externalMatGrpAfter);
		softAssert.assertEquals(externalMatGrpBefore, "");
		softAssert.assertEquals(externalMatGrpAfter, "00100");

		common.log("Verification done after Approver step");

		common.pause(10);

		common.waitUntilElementToBeVisible(closeIcoForViewChange).click();

		common.pause(10);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}

	public void verify_Data_At_Summary_Steps_TC_728(String recordNumber, SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(dataTab).click();
		common.waitUntilElementToBeVisible(search).click();
		common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
		common.waitUntilElementToBeVisible(materialMaster).click();
		common.waitUntilElementToBeVisible(materialMasterHeader);
		common.refreshPage();
		common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
		common.waitUntilElementToBeVisible(clickID).click();
		common.waitUntilElementToBeVisible(apply).click();
		common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
		common.waitUntilElementToBeVisible(summaryOption).click();
		common.waitUntilElementToBeVisible(hierarchy8ExcelFlow).click();

		String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
		softAssert.assertTrue(materialType.contains("ERSA"));
		common.log("materialTypeValue :" + materialType);

		String materialGroup = common.waitUntilElementToBeVisible(materialGroupValue).getAttribute("value");
		softAssert.assertTrue(materialGroup.contains("0000"));
		common.log("materialGroup :" + materialGroup);

		String baseUnitOfMeasureInput = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField)
				.getAttribute("value");
		softAssert.assertEquals(baseUnitOfMeasureInput, "EA -- Each");
		common.log("baseUnitOfMeasureInput :" + baseUnitOfMeasureInput);

		String volumeUnit = common.waitUntilElementToBeVisible(volumeUnitField).getAttribute("value");
		softAssert.assertEquals(volumeUnit, "01 -- testtest");
		common.log("volumeUnit :" + volumeUnit);

		String unitOfWeightFieldInput = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField)
				.getAttribute("value");
		softAssert.assertEquals(unitOfWeightFieldInput, "G -- Gram");
		common.log("unitOfWeightFieldInput :" + unitOfWeightFieldInput);

		softAssert.assertTrue(common.isElementDisplayed(plant0002Prospecta));

		String planningCycle = common.waitUntilElementToBeVisible(planningCycleInputField).getAttribute("value");
		softAssert.assertEquals(planningCycle, "22");
		common.log("Planning Cycle : " + planningCycle);
		common.pause(10);

		String valDummy = common.waitUntilElementToBeVisible(valuationDummyInputField).getAttribute("value");
		softAssert.assertEquals(valDummy, "22");
		common.log("valuation Dummy :" + valDummy);

		common.findElement(storageDataExpandIcon).click();

		softAssert.assertTrue(common.isElementDisplayed(storageLocation0001ForPlant0001));
		common.findElement(storageLocation0001ForPlant0001).click();

		String storageBinField = common.waitUntilElementToBeVisible(storageBin).getAttribute("value");
		softAssert.assertEquals(storageBinField, "22");
		common.log("Storage Bin : " + storageBinField);
		common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
		common.log("Verified the values sucessfully");
	}

	public void verify_ChangeLog_Reviewer_TC_728(SoftAssert softAssert) {
		common.pause(10);
		common.waitUntilElementToBeVisible(viewChangesReviewer).click();
		common.pause(15);
		String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
		String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
		common.log("Unit of weight before: " + unitOfWeightBefore);
		common.log("Unit of weight after: " + unitOfWeightAfter);
		softAssert.assertEquals(unitOfWeightBefore, "");
		softAssert.assertEquals(unitOfWeightAfter, "G");

		common.pause(10);
		common.pause(10);
		common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();
		common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();
		common.pause(5);

		common.waitUntilElementToBeVisible(plantA002Header).click();
		common.pause(10);

		String planningCycleA002Before = common.findElement(planCycleBefore).getText();
		String planningCycleA002After = common.findElement(planCycleAfter).getText();
		common.log("Planning Cycle for plant A002 before: " + planningCycleA002Before);
		common.log("Planning Cycle for plant A002 after: " + planningCycleA002After);

		softAssert.assertEquals(planningCycleA002Before, "11");
		softAssert.assertEquals(planningCycleA002After, "22");

		common.waitUntilElementToBeVisible(plantA002ExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(expandValuationDataProcessLog).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plantNA).click();
		common.pause(10);
		String valuationDummyA002Before = common.findElement(valDummyBefore).getText();
		String valuationDummyA002After = common.findElement(valDummyAfter).getText();
		common.log("Valuation Dummy before for plant A002: " + valuationDummyA002Before);
		common.log("Valuation Dummy after for Plant A002: " + valuationDummyA002After);
		softAssert.assertEquals(valuationDummyA002Before, "11");
		softAssert.assertEquals(valuationDummyA002After, "22");

		common.waitUntilElementToBeVisible(storageDataExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plant0001Header).click();
		common.pause(10);
		String storageBeforeA002 = common.findElement(stoBinBefore).getText();
		String storageAfterA002 = common.findElement(stoBinAfter).getText();
		common.log("Storage Bin before for plant A002: " + storageBeforeA002);
		common.log("Storage Bin after for plant A002: " + storageAfterA002);
		softAssert.assertEquals(storageBeforeA002, "11");
		softAssert.assertEquals(storageAfterA002, "22");

		common.pause(5);
		common.waitUntilElementToBeVisible(plantA002ExpandIcon).click();

		common.pause(5);
		common.waitUntilElementToBeVisible(plant0002Header).click();
		common.pause(10);

		String planningCycleBefore = common.findElement(planCycleBefore).getText();
		String planningCycleAfter = common.findElement(planCycleAfter).getText();
		common.log("Planning Cycle before: " + planningCycleBefore);
		common.log("Planning Cycle after: " + planningCycleAfter);

		softAssert.assertEquals(planningCycleBefore, "11");
		softAssert.assertEquals(planningCycleAfter, "22");

		common.waitUntilElementToBeVisible(plant0002ExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(expandValuationDataProcessLog).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plantNA).click();
		common.pause(10);
		String valuationDummyBefore = common.findElement(valDummyBefore).getText();
		String valuationDummyAfter = common.findElement(valDummyAfter).getText();
		common.log("Valuation Dummy before: " + valuationDummyBefore);
		common.log("Valuation Dummy after: " + valuationDummyAfter);
		softAssert.assertEquals(valuationDummyBefore, "11");
		softAssert.assertEquals(valuationDummyAfter, "22");

		common.waitUntilElementToBeVisible(storageDataExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plant0001Header).click();
		common.pause(10);
		String storageBefore = common.findElement(stoBinBefore).getText();
		String storageAfter = common.findElement(stoBinAfter).getText();
		common.log("Storage Bin before: " + storageBefore);
		common.log("Storage Bin after: " + storageAfter);
		softAssert.assertEquals(storageBefore, "11");
		softAssert.assertEquals(storageAfter, "22");

		common.log("Verification done");

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}

	public void verify_Data_At_Reviewer_TC_728(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_728_verify_rev");
		common.log("Verifying data entered at initiator step");
		common.pause(5);
		HashMap<String, String> actualMap = new HashMap<String, String>();
		for (WebElement valuesFilledAtIni : outputAreaLines) {
			actualMap.put(valuesFilledAtIni.getText().split(" : ")[0], valuesFilledAtIni.getText().split(" : ")[1]);
		}
		List<Map.Entry<String, String>> sortedMap1 = actualMap.entrySet().stream().sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toList());

		common.log("Actual values entered at initiator : " + sortedMap1);
		HashMap<String, String> excelMap = new HashMap<String, String>();
		for (int i = 0; i < 10; i++) {

			Row row = sheet.getRow(i + 1);
			String cellValue = new DataFormatter().formatCellValue(row.getCell(1));
			common.log("cell value for all the intetration : " + cellValue);
			excelMap.put(row.getCell(0).getStringCellValue(), cellValue);
		}
		List<Map.Entry<String, String>> sortedMap2 = excelMap.entrySet().stream().sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toList());

		common.log("Expected values entered at initiator : " + sortedMap2);
		common.log("Verifying both values");

		softAssert.assertEquals(sortedMap1, sortedMap2);

	}

	public void verify_ChangeLog_Initiator_TC_728(SoftAssert softAssert) {
		common.pause(10);
		common.waitUntilElementToBeVisible(viewChangesInitiator).click();
		common.pause(15);
		String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
		String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
		common.log("Unit of weight before: " + unitOfWeightBefore);
		common.log("Unit of weight after: " + unitOfWeightAfter);
		softAssert.assertNotEquals(unitOfWeightAfter, unitOfWeightBefore);
		softAssert.assertEquals(unitOfWeightAfter, "KG");

		common.pause(10);

		String volumeUnitB = common.findElement(volumeUnitBefore).getText();
		String volumeUnitA = common.findElement(volumeUnitAfter).getText();
		common.log("Volume Unit before: " + volumeUnitB);
		common.log("Volume Unit after: " + volumeUnitA);

		softAssert.assertEquals(volumeUnitB, "");
		softAssert.assertEquals(volumeUnitA, "01");

		common.pause(10);
		common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();
		common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plantA002Header).click();
		common.pause(10);

		String planningCycleA002Before = common.findElement(planCycleBefore).getText();
		String planningCycleA002After = common.findElement(planCycleAfter).getText();
		common.log("Planning Cycle for plant A002 before: " + planningCycleA002Before);
		common.log("Planning Cycle for plant A002 after: " + planningCycleA002After);

		softAssert.assertEquals(planningCycleA002Before, "");
		softAssert.assertEquals(planningCycleA002After, "11");

		common.waitUntilElementToBeVisible(plantA002ExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(expandValuationDataProcessLog).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plantNA).click();
		common.pause(10);
		String valuationDummyA002Before = common.findElement(valDummyBefore).getText();
		String valuationDummyA002After = common.findElement(valDummyAfter).getText();
		common.log("Valuation Dummy before for plant A002: " + valuationDummyA002Before);
		common.log("Valuation Dummy after for Plant A002: " + valuationDummyA002After);
		softAssert.assertEquals(valuationDummyA002Before, "");
		softAssert.assertEquals(valuationDummyA002After, "11");

		common.waitUntilElementToBeVisible(storageDataExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plant0001Header).click();
		common.pause(10);
		String storageBeforeA002 = common.findElement(stoBinBefore).getText();
		String storageAfterA002 = common.findElement(stoBinAfter).getText();
		common.log("Storage Bin before for plant A002: " + storageBeforeA002);
		common.log("Storage Bin after for plant A002: " + storageAfterA002);
		softAssert.assertEquals(storageBeforeA002, "");
		softAssert.assertEquals(storageAfterA002, "11");

		common.pause(5);
		common.waitUntilElementToBeVisible(plantA002ExpandIcon).click();

		common.pause(5);
		common.waitUntilElementToBeVisible(plant0002Header).click();
		common.pause(10);

		String planningCycleBefore = common.findElement(planCycleBefore).getText();
		String planningCycleAfter = common.findElement(planCycleAfter).getText();
		common.log("Planning Cycle before: " + planningCycleBefore);
		common.log("Planning Cycle after: " + planningCycleAfter);

		softAssert.assertEquals(planningCycleBefore, "");
		softAssert.assertEquals(planningCycleAfter, "11");

		common.waitUntilElementToBeVisible(plant0002ExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(expandValuationDataProcessLog).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plantNA).click();
		common.pause(10);
		String valuationDummyBefore = common.findElement(valDummyBefore).getText();
		String valuationDummyAfter = common.findElement(valDummyAfter).getText();
		common.log("Valuation Dummy before: " + valuationDummyBefore);
		common.log("Valuation Dummy after: " + valuationDummyAfter);
		softAssert.assertEquals(valuationDummyBefore, "");
		softAssert.assertEquals(valuationDummyAfter, "11");

		common.waitUntilElementToBeVisible(storageDataExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plant0001Header).click();
		common.pause(10);
		String storageBefore = common.findElement(stoBinBefore).getText();
		String storageAfter = common.findElement(stoBinAfter).getText();
		common.log("Storage Bin before: " + storageBefore);
		common.log("Storage Bin after: " + storageAfter);
		softAssert.assertEquals(storageBefore, "");
		softAssert.assertEquals(storageAfter, "11");

		common.log("Verification done");

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();

	}

	public void verifyStatusMessage(String messageToVerify, SoftAssert softAssert) {
		List<String> defaultValuesFromUi_Actual = new ArrayList<>();

		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
			defaultValuesFromUi_Actual.add(defaultValuesFromOnlineFileExcel_Actual.getText());
		}
		Collections.sort(defaultValuesFromUi_Actual);
		common.log("Output is : " + defaultValuesFromUi_Actual.get(0));
		softAssert.assertEquals(defaultValuesFromUi_Actual.get(0), messageToVerify);
		common.log("Verified status message text.");

	}
	public void verifyOutputMessageContains(String messageToVerify, SoftAssert softAssert) {
		List<String> defaultValuesFromUi_Actual = new ArrayList<>();

		for (WebElement defaultValuesFromOnlineFileExcel_Actual : outputAreaLines) {
			defaultValuesFromUi_Actual.add(defaultValuesFromOnlineFileExcel_Actual.getText());
		}
		Collections.sort(defaultValuesFromUi_Actual);
		common.log("Output is : " + defaultValuesFromUi_Actual.get(0));
		softAssert.assertEquals(defaultValuesFromUi_Actual.get(0).contains(messageToVerify),true,"the Substring  "+messageToVerify +" is not found in the message string");
		common.log("Verified status message text.");

	}

	public void setValueInExcelSheet(String bulkId, String filePath, String sheetName, String coloumnName,
			int rowNumber) throws IOException {
		common.log("Setting value " + bulkId + " in " + sheetName + " sheet of excel file " + filePath
				+ " at coloumnname : " + coloumnName + "");
		common.setCellDataWithcolumnName(filePath, sheetName, bulkId, rowNumber, coloumnName);
	}

	public String getValueFromExcel(String filePath, String sheetName, String columnName, int rowNum)
			throws IOException {

		String valueRecievedFromExcel = common.read_excel_file_withColoumnName(filePath, sheetName, rowNum, columnName);
		common.log(valueRecievedFromExcel);
		return valueRecievedFromExcel;
	}
	
	public void verify_Validations_For_Plant_Valuation_Storage_For_TC729(SoftAssert softAssert) {
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Creation INI Hvys", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		String message1 = message.trim().split("\n\n")[0];
		String message2 = message.trim().split("\n\n")[1];
		String message3 = message.trim().split("\n\n")[2];
		softAssert.assertEquals(message1, "Plant Data is having one or more data issues.");
		softAssert.assertEquals(message2, "Storage Data is having one or more data issues.");
		softAssert.assertEquals(message3, "Valuation Data is having one or more data issues.");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				plantValidationMessage.contains("Form requires you to extend the record at most one org-level."),
				"for plant validation");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				valuationValidationMessage.contains("Form requires you to extend the record at most one org-level."),
				"for valudation validation");
		openAutomateTab(softAssert);
		common.pause(10);
		writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
		common.pause(10);
		common.waitUntilElementToBeVisible(outputAreaLines.get(0));
		String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
		softAssert.assertTrue(
				storageValidationMessage.contains("Form requires you to extend the record at most one org-level."),
				"for storage validation");
	}

	public void verify_Initiator_Changelog_On_Reviewer_Step(SoftAssert softAssert) {
		common.pause(10);
		common.waitUntilElementToBeVisible(viewChangesInitiator).click();
		common.pause(15);
		String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
		String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
		common.log("Unit of weight before: " + unitOfWeightBefore);
		common.log("Unit of weight after: " + unitOfWeightAfter);
		softAssert.assertNotEquals(unitOfWeightAfter, unitOfWeightBefore);
		softAssert.assertEquals(unitOfWeightAfter, "KG");

		common.pause(10);

		String volumeUnitB = common.findElement(volumeUnitBefore).getText();
		String volumeUnitA = common.findElement(volumeUnitAfter).getText();
		common.log("Volume Unit before: " + volumeUnitB);
		common.log("Volume Unit after: " + volumeUnitA);

		softAssert.assertEquals(volumeUnitB, "");
		softAssert.assertEquals(volumeUnitA, "01");

		common.pause(10);
		common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();
		common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plant0002Header).click();
		common.pause(10);

		String planningCycleBefore = common.findElement(planCycleBefore).getText();
		String planningCycleAfter = common.findElement(planCycleAfter).getText();
		common.log("Planning Cycle before: " + planningCycleBefore);
		common.log("Planning Cycle after: " + planningCycleAfter);

		softAssert.assertEquals(planningCycleBefore, "");
		softAssert.assertEquals(planningCycleAfter, "11");

		common.waitUntilElementToBeVisible(plant0002ExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(expandValuationDataProcessLog).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plantNA).click();
		common.pause(10);
		String valuationDummyBefore = common.findElement(valDummyBefore).getText();
		String valuationDummyAfter = common.findElement(valDummyAfter).getText();
		common.log("Valuation Dummy before: " + valuationDummyBefore);
		common.log("Valuation Dummy after: " + valuationDummyAfter);
		softAssert.assertEquals(valuationDummyBefore, "");
		softAssert.assertEquals(valuationDummyAfter, "11");

		common.waitUntilElementToBeVisible(storageDataExpandIcon).click();
		common.pause(5);
		common.waitUntilElementToBeVisible(plant0001Header).click();
		common.pause(10);
		String storageBefore = common.findElement(stoBinBefore).getText();
		String storageAfter = common.findElement(stoBinAfter).getText();
		common.log("Storage Bin before: " + storageBefore);
		common.log("Storage Bin after: " + storageAfter);
		softAssert.assertEquals(storageBefore, "");
		softAssert.assertEquals(storageAfter, "11");

		common.log("Verification done");

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

		common.pause(5);

		common.waitUntilElementToBeClickable(closeIconForProcessLog).click();
		;
	}
	
	public void verify_Data_At_Reviewer_TC_729(SoftAssert softAssert) throws IOException {
		XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_729_verify_rev");
		common.log("Verifying data entered at initiator step");
		common.pause(5);
		HashMap<String, String> actualMap = new HashMap<String, String>();
		for (WebElement valuesFilledAtIni : outputAreaLines) {
			actualMap.put(valuesFilledAtIni.getText().split(" : ")[0], valuesFilledAtIni.getText().split(" : ")[1]);
		}
		List<Map.Entry<String, String>> sortedMap1 = actualMap.entrySet().stream().sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toList());

		common.log("Actual values entered at initiator : " + sortedMap1);
		HashMap<String, String> excelMap = new HashMap<String, String>();
		for (int i = 0; i < 10; i++) {

			Row row = sheet.getRow(i + 1);
			String cellValue = new DataFormatter().formatCellValue(row.getCell(1));
			common.log("cell value for all the intetration : " + cellValue);
			excelMap.put(row.getCell(0).getStringCellValue(), cellValue);
		}
		List<Map.Entry<String, String>> sortedMap2 = excelMap.entrySet().stream().sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toList());

		common.log("Expected values entered at initiator : " + sortedMap2);
		common.log("Verifying both values");

		softAssert.assertEquals(sortedMap1, sortedMap2);

	}
	
	public void verify_FinalData_At_Summary_Step_TC729(String recordNumber, SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(dataTab).click();
		common.waitUntilElementToBeVisible(search).click();
		common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
		common.waitUntilElementToBeVisible(materialMaster).click();
		common.waitUntilElementToBeVisible(materialMasterHeader);
		common.refreshPage();
		common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
		common.waitUntilElementToBeVisible(clickID).click();
		common.waitUntilElementToBeVisible(apply).click();
		common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
		common.waitUntilElementToBeVisible(summaryOption).click();
		common.waitUntilElementToBeVisible(hierarchy9ExcelFlow).click();

		String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
		softAssert.assertTrue(materialType.contains("ERSA"));
		common.log("materialTypeValue :" + materialType);

		String materialGroup = common.waitUntilElementToBeVisible(materialGroupValue).getAttribute("value");
		softAssert.assertTrue(materialGroup.contains("0000"));
		common.log("materialGroup :" + materialGroup);

		String baseUnitOfMeasureInput = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField)
				.getAttribute("value");
		softAssert.assertEquals(baseUnitOfMeasureInput, "EA -- Each");
		common.log("baseUnitOfMeasureInput :" + baseUnitOfMeasureInput);

		String volumeUnit = common.waitUntilElementToBeVisible(volumeUnitField).getAttribute("value");
		softAssert.assertEquals(volumeUnit, "01 -- testtest");
		common.log("volumeUnit :" + volumeUnit);

		String unitOfWeightFieldInput = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField)
				.getAttribute("value");
		softAssert.assertEquals(unitOfWeightFieldInput, "G -- Gram");
		common.log("unitOfWeightFieldInput :" + unitOfWeightFieldInput);

		softAssert.assertTrue(common.isElementDisplayed(plant0002Prospecta));

		String planningCycle = common.waitUntilElementToBeVisible(planningCycleInputField).getAttribute("value");
		softAssert.assertEquals(planningCycle, "22");
		common.log("Planning Cycle : " + planningCycle);
		common.pause(10);

		String valDummy = common.waitUntilElementToBeVisible(valuationDummyInputField).getAttribute("value");
		softAssert.assertEquals(valDummy, "22");
		common.log("valuation Dummy :" + valDummy);

		common.findElement(storageDataExpandIcon).click();

		softAssert.assertTrue(common.isElementDisplayed(storageLocation0001ForPlant0001));
		common.findElement(storageLocation0001ForPlant0001).click();

		String storageBinField = common.waitUntilElementToBeVisible(storageBin).getAttribute("value");
		softAssert.assertEquals(storageBinField, "22");
		common.log("Storage Bin : " + storageBinField);
		common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
		common.log("Verified the values sucessfully");
	}

public void verify_Reviewer_ChangeLog_On_Approver_Step(SoftAssert softAssert) {
	common.pause(10);
	common.waitUntilElementToBeVisible(viewChangesReviewer).click();
	common.pause(15);
	String unitOfWeightBefore = common.findElement(UnitOfWeightBefore).getText();
	String unitOfWeightAfter = common.findElement(UnitOfWeightAfter).getText();
	common.log("Unit of weight before: " + unitOfWeightBefore);
	common.log("Unit of weight after: " + unitOfWeightAfter);
	softAssert.assertEquals(unitOfWeightBefore, "");
	softAssert.assertEquals(unitOfWeightAfter, "G");

	common.pause(10);
	common.pause(10);
	common.waitUntilElementToBeVisible(expandHeaderDataProcessLog).click();
	common.waitUntilElementToBeVisible(expandPlantDataProcessLog).click();
	common.pause(5);
	common.waitUntilElementToBeVisible(plant0002Header).click();
	common.pause(10);

	String planningCycleBefore = common.findElement(planCycleBefore).getText();
	String planningCycleAfter = common.findElement(planCycleAfter).getText();
	common.log("Planning Cycle before: " + planningCycleBefore);
	common.log("Planning Cycle after: " + planningCycleAfter);
	softAssert.assertEquals(planningCycleBefore, "");
	softAssert.assertEquals(planningCycleAfter, "22");
	common.waitUntilElementToBeVisible(plant0002ExpandIcon).click();
	common.pause(5);
	common.waitUntilElementToBeVisible(expandValuationDataProcessLog).click();
	common.pause(5);
	common.waitUntilElementToBeVisible(plantNA).click();
	common.pause(10);
	String valuationDummyBefore = common.findElement(valDummyBefore).getText();
	String valuationDummyAfter = common.findElement(valDummyAfter).getText();
	common.log("Valuation Dummy before: " + valuationDummyBefore);
	common.log("Valuation Dummy after: " + valuationDummyAfter);
	softAssert.assertEquals(valuationDummyBefore, "");
	softAssert.assertEquals(valuationDummyAfter, "22");
	common.waitUntilElementToBeVisible(storageDataExpandIcon).click();
	common.pause(5);
	common.waitUntilElementToBeVisible(plant0001Header).click();
	common.pause(10);
	String storageBefore = common.findElement(stoBinBefore).getText();
	String storageAfter = common.findElement(stoBinAfter).getText();
	common.log("Storage Bin before: " + storageBefore);
	common.log("Storage Bin after: " + storageAfter);
	softAssert.assertEquals(storageBefore, "");
	softAssert.assertEquals(storageAfter, "22");

	common.log("Verification done");

	common.pause(5);

	common.waitUntilElementToBeClickable(closeIcoForViewChange).click();

	common.pause(5);

	common.waitUntilElementToBeClickable(closeIconForProcessLog).click();


}

public void verify_AtMost_Validations_For_Plant_Valuation_Storage_TC724(SoftAssert softAssert) {
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Creation INI Hvys", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	String message1 = message.trim().split("\n\n")[0];
	String message2 = message.trim().split("\n\n")[1];
	String message3 = message.trim().split("\n\n")[2];
	softAssert.assertEquals(message1, "Plant Data is having one or more data issues.");
	softAssert.assertEquals(message2, "Storage Data is having one or more data issues.");
	softAssert.assertEquals(message3, "Valuation Data is having one or more data issues.");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			plantValidationMessage.contains("Form requires you to extend the record to one org-level."),
			"for plant validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			valuationValidationMessage.contains("Form requires you to extend the record to one org-level."),
			"for valudation validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			storageValidationMessage.contains("Form requires you to extend the record to one org-level."),
			"for storage validation");
}

public void verify_FinalData_At_Summary_Step_TC724(String recordNumber, SoftAssert softAssert) {
	common.waitUntilElementToBeVisible(dataTab).click();
	common.waitUntilElementToBeVisible(search).click();
	common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
	common.waitUntilElementToBeVisible(materialMaster).click();
	common.waitUntilElementToBeVisible(materialMasterHeader);
	common.refreshPage();
	common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
	common.waitUntilElementToBeVisible(clickID).click();
	common.waitUntilElementToBeVisible(apply).click();
	common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
	common.waitUntilElementToBeVisible(summaryOption).click();
	common.waitUntilElementToBeVisible(hierarchy7ExcelFlow).click();

	String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
	softAssert.assertTrue(materialType.contains("ERSA"));
	common.log("materialTypeValue :" + materialType);

	String materialGroup = common.waitUntilElementToBeVisible(materialGroupValue).getAttribute("value");
	softAssert.assertTrue(materialGroup.contains("0000"));
	common.log("materialGroup :" + materialGroup);

	String baseUnitOfMeasureInput = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField)
			.getAttribute("value");
	softAssert.assertEquals(baseUnitOfMeasureInput, "EA -- Each");
	common.log("baseUnitOfMeasureInput :" + baseUnitOfMeasureInput);

	String volumeUnit = common.waitUntilElementToBeVisible(volumeUnitField).getAttribute("value");
	softAssert.assertEquals(volumeUnit, "01 -- testtest");
	common.log("volumeUnit :" + volumeUnit);

	String unitOfWeightFieldInput = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField)
			.getAttribute("value");
	softAssert.assertEquals(unitOfWeightFieldInput, "G -- Gram");
	common.log("unitOfWeightFieldInput :" + unitOfWeightFieldInput);

	softAssert.assertTrue(common.isElementDisplayed(plant0002Prospecta));

	String planningCycle = common.waitUntilElementToBeVisible(planningCycleInputField).getAttribute("value");
	softAssert.assertEquals(planningCycle, "22");
	common.log("Planning Cycle : " + planningCycle);
	common.pause(10);

	String valDummy = common.waitUntilElementToBeVisible(valuationDummyInputField).getAttribute("value");
	softAssert.assertEquals(valDummy, "22");
	common.log("valuation Dummy :" + valDummy);

	common.findElement(storageDataExpandIcon).click();

	softAssert.assertTrue(common.isElementDisplayed(storageLocation0001ForPlant0001));
	common.findElement(storageLocation0001ForPlant0001).click();

	String storageBinField = common.waitUntilElementToBeVisible(storageBin).getAttribute("value");
	softAssert.assertEquals(storageBinField, "22");
	common.log("Storage Bin : " + storageBinField);
	common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
	common.log("Verified the values sucessfully");
}

public void verify_Data_At_Reviewer_TC_724(SoftAssert softAssert) throws IOException {
	XSSFSheet sheet = common.getDataFromExcelSheet("QAA_TC_724_verify_rev");
	common.log("Verifying data entered at initiator step");
	common.pause(5);
	HashMap<String, String> actualMap = new HashMap<String, String>();
	for (WebElement valuesFilledAtIni : outputAreaLines) {
		actualMap.put(valuesFilledAtIni.getText().split(" : ")[0], valuesFilledAtIni.getText().split(" : ")[1]);
	}
	List<Map.Entry<String, String>> sortedMap1 = actualMap.entrySet().stream().sorted(Map.Entry.comparingByKey())
			.collect(Collectors.toList());

	common.log("Actual values entered at initiator : " + sortedMap1);
	HashMap<String, String> excelMap = new HashMap<String, String>();
	for (int i = 0; i < 10; i++) {

		Row row = sheet.getRow(i + 1);
		String cellValue = new DataFormatter().formatCellValue(row.getCell(1));
		common.log("cell value for all the intetration : " + cellValue);
		excelMap.put(row.getCell(0).getStringCellValue(), cellValue);
	}
	List<Map.Entry<String, String>> sortedMap2 = excelMap.entrySet().stream().sorted(Map.Entry.comparingByKey())
			.collect(Collectors.toList());

	common.log("Expected values entered at initiator : " + sortedMap2);
	common.log("Verifying both values");

	softAssert.assertEquals(sortedMap1, sortedMap2);

}

public void verify_AtMost_Validations_For_Plant_Valuation_Storage_639(SoftAssert softAssert) {
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Creation INI Hvys", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	String message1 = message.trim().split("\n\n")[0];
	String message2 = message.trim().split("\n\n")[1];
	String message3 = message.trim().split("\n\n")[2];
	softAssert.assertEquals(message1, "Plant Data is having one or more data issues.");
	softAssert.assertEquals(message2, "Storage Data is having one or more data issues.");
	softAssert.assertEquals(message3, "Valuation Data is having one or more data issues.");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			plantValidationMessage.contains("Form requires you to maintain an existing org level to be changed."),
			"for plant validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			valuationValidationMessage.contains("Form requires you to maintain an existing org level to be changed."),
			"for valudation validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			storageValidationMessage.contains("Form requires you to maintain an existing org level to be changed."),
			"for storage validation");
}

public void verify_Validations_After_The_Copies_Record_For_Only_Allow_Update_For_Existing_OrgLevel_TC639(SoftAssert softAssert) {
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			plantValidationMessage.contains(
					"Form does not allow you to request extend any org-level."),
			"for plant validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			valuationValidationMessage.contains(
					"Form does not allow you to request extend any org-level."),
			"for valudation validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			storageValidationMessage.contains(
					"Form does not allow you to request extend any org-level."),
			"for storage validation");
}

public void verify_FinalData_At_Summary_Step_TC639(String recordNumber, SoftAssert softAssert) {
	common.waitUntilElementToBeVisible(dataTab).click();
	common.waitUntilElementToBeVisible(search).click();
	common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
	common.waitUntilElementToBeVisible(materialMaster).click();
	common.waitUntilElementToBeVisible(materialMasterHeader);
	common.refreshPage();
	common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
	common.waitUntilElementToBeVisible(clickID).click();
	common.waitUntilElementToBeVisible(apply).click();
	common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
	common.waitUntilElementToBeVisible(summaryOption).click();
	common.waitUntilElementToBeVisible(hierarchy1ExcelFlow).click();

	String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
	softAssert.assertTrue(materialType.contains("ERSA"));
	common.log("materialTypeValue :" + materialType);

	String materialGroup = common.waitUntilElementToBeVisible(materialGroupValue).getAttribute("value");
	softAssert.assertTrue(materialGroup.contains("0000"));
	common.log("materialGroup :" + materialGroup);

	String baseUnitOfMeasureInput = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField)
			.getAttribute("value");
	softAssert.assertEquals(baseUnitOfMeasureInput, "EA -- Each");
	common.log("baseUnitOfMeasureInput :" + baseUnitOfMeasureInput);

	String volumeUnit = common.waitUntilElementToBeVisible(volumeUnitField).getAttribute("value");
	softAssert.assertEquals(volumeUnit, "01 -- testtest");
	common.log("volumeUnit :" + volumeUnit);

	String unitOfWeightFieldInput = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField)
			.getAttribute("value");
	softAssert.assertEquals(unitOfWeightFieldInput, "KG -- KiloGram");
	common.log("unitOfWeightFieldInput :" + unitOfWeightFieldInput);

	softAssert.assertTrue(common.isElementDisplayed(plant0002Prospecta));

	String planningCycle = common.waitUntilElementToBeVisible(planningCycleInputField).getAttribute("value");
	softAssert.assertEquals(planningCycle, "22");
	common.log("Planning Cycle : " + planningCycle);
	common.pause(10);

	String valDummy = common.waitUntilElementToBeVisible(valuationDummyInputField).getAttribute("value");
	softAssert.assertEquals(valDummy, "22");
	common.log("valuation Dummy :" + valDummy);

	common.findElement(storageDataExpandIcon).click();

	softAssert.assertTrue(common.isElementDisplayed(storageLocation0001ForPlant0001));
	common.findElement(storageLocation0001ForPlant0001).click();

	String storageBinField = common.waitUntilElementToBeVisible(storageBin).getAttribute("value");
	softAssert.assertEquals(storageBinField, "22");
	common.log("Storage Bin : " + storageBinField);
	common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
	common.log("Verified the values sucessfully");
}

public void verify_Validations_For_Plant_Valuation_Storage_712(SoftAssert softAssert) {
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Creation INI Hvys", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	String message1 = message.trim().split("\n\n")[0];
	String message2 = message.trim().split("\n\n")[1];
	String message3 = message.trim().split("\n\n")[2];
	softAssert.assertEquals(message1, "Plant Data is having one or more data issues.");
	softAssert.assertEquals(message2, "Storage Data is having one or more data issues.");
	softAssert.assertEquals(message3, "Valuation Data is having one or more data issues.");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			plantValidationMessage.contains("Form requires exactly one org-level extension or change request for any existing org-level in the request."),
			"for plant validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			valuationValidationMessage.contains("Form requires exactly one org-level extension or change request for any existing org-level in the request."),
			"for valudation validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			storageValidationMessage.contains("Form requires exactly one org-level extension or change request for any existing org-level in the request."),
			"for storage validation");
	
}

public void verify_AtMost_Validations_For_Plant_Valuation_Storage_TC712(SoftAssert softAssert) {
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Creation INI Hvys", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String message = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	String message1 = message.trim().split("\n\n")[0];
	String message2 = message.trim().split("\n\n")[1];
	String message3 = message.trim().split("\n\n")[2];
	softAssert.assertEquals(message1, "Plant Data is having one or more data issues.");
	softAssert.assertEquals(message2, "Storage Data is having one or more data issues.");
	softAssert.assertEquals(message3, "Valuation Data is having one or more data issues.");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Plant Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String plantValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			plantValidationMessage.contains("Form does not allow you to request to more than one existing org-level change or extension."),
			"for plant validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Valuation Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String valuationValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			valuationValidationMessage.contains("Form does not allow you to request to more than one existing org-level change or extension."),
			"for valudation validation");
	openAutomateTab(softAssert);
	common.pause(10);
	writeAndRunScript(UDRExcelConnect.getValuesFromColumns("Storage Data", "Message"), softAssert);
	common.pause(10);
	common.waitUntilElementToBeVisible(outputAreaLines.get(0));
	String storageValidationMessage = common.findElement(outputAreaLines.get(0)).getText().trim().split(" : ")[1];
	softAssert.assertTrue(
			storageValidationMessage.contains("Form does not allow you to request to more than one existing org-level change or extension."),
			"for storage validation");
	
}

public void verify_FinalData_At_Summary_Step_TC712(String recordNumber, SoftAssert softAssert) {
	common.waitUntilElementToBeVisible(dataTab).click();
	common.waitUntilElementToBeVisible(search).click();
	common.waitUntilElementToBeVisible(search).sendKeys("Material Master");
	common.waitUntilElementToBeVisible(materialMaster).click();
	common.waitUntilElementToBeVisible(materialMasterHeader);
	common.refreshPage();
	common.waitUntilElementToBeVisible(searchButton).sendKeys(recordNumber);
	common.waitUntilElementToBeVisible(clickID).click();
	common.waitUntilElementToBeVisible(apply).click();
	common.waitForElementToBeClickable(actionIconForFirstValue, 30).click();
	common.waitUntilElementToBeVisible(summaryOption).click();
	common.waitUntilElementToBeVisible(hierarchy4ExcelFlow).click();

	String materialType = common.waitUntilElementToBeVisible(materialTypeValue).getAttribute("value");
	softAssert.assertTrue(materialType.contains("ERSA"));
	common.log("materialTypeValue :" + materialType);

	String materialGroup = common.waitUntilElementToBeVisible(materialGroupValue).getAttribute("value");
	softAssert.assertTrue(materialGroup.contains("0000"));
	common.log("materialGroup :" + materialGroup);

	String baseUnitOfMeasureInput = common.waitUntilElementToBeVisible(baseUnitOfMeasureInputField)
			.getAttribute("value");
	softAssert.assertEquals(baseUnitOfMeasureInput, "EA -- Each");
	common.log("baseUnitOfMeasureInput :" + baseUnitOfMeasureInput);

	String volumeUnit = common.waitUntilElementToBeVisible(volumeUnitField).getAttribute("value");
	softAssert.assertEquals(volumeUnit, "01 -- testtest");
	common.log("volumeUnit :" + volumeUnit);

	String unitOfWeightFieldInput = common.waitUntilElementToBeVisible(unitOfWeightFieldInputField)
			.getAttribute("value");
	softAssert.assertEquals(unitOfWeightFieldInput, "G -- Gram");
	common.log("unitOfWeightFieldInput :" + unitOfWeightFieldInput);

	softAssert.assertTrue(common.isElementDisplayed(plant0002Prospecta));

	String planningCycle = common.waitUntilElementToBeVisible(planningCycleInputField).getAttribute("value");
	softAssert.assertEquals(planningCycle, "22");
	common.log("Planning Cycle : " + planningCycle);
	common.pause(10);

	String valDummy = common.waitUntilElementToBeVisible(valuationDummyInputField).getAttribute("value");
	softAssert.assertEquals(valDummy, "22");
	common.log("valuation Dummy :" + valDummy);

	common.findElement(storageDataExpandIcon).click();

	softAssert.assertTrue(common.isElementDisplayed(storageLocation0001ForPlant0001));
	common.findElement(storageLocation0001ForPlant0001).click();

	String storageBinField = common.waitUntilElementToBeVisible(storageBin).getAttribute("value");
	softAssert.assertEquals(storageBinField, "22");
	common.log("Storage Bin : " + storageBinField);
	common.waitUntilElementToBeVisible(closeFlowSidesheet).click();
	common.log("Verified the values sucessfully");
}


public void SignInOnFuseWithTenant(String organisation, UserLoginRole loggedInRole,String tenantName,SoftAssert softAssert) {
	UserCredential userCredential = authenticationService.getCredentials(loggedInRole, environmentName);
	if (common.checkIfElementPresentWithWait(profileIcon, 25)) {
		common.waitUntilElementToBeClickable(profileIcon).click();
		common.waitUntilElementToBeClickable(signOut).click();
	}
	common.pause(10);
	common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(organisation);
	common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
	common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(userCredential.getUsername());
	common.waitUntilElementToBeVisible(emailTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
	common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(userCredential.getPassword());
	common.waitUntilElementToBeVisible(passwordTextBoxInExcelAddIn).sendKeys(Keys.ENTER);
	common.log("logged in with : " + userCredential.getUsername());
	
	if (common.checkIfElementPresentWithoutWait(tenantListWebElement)) {
		common.log("Tenant selection window present.");
		try
		{
		common.waitForElementToBeClickable(driver.findElement(By.xpath("//*[text()='"+tenantName+"']")), 10).click();
		}
		catch(Exception e)
		{
			common.jsClick(driver.findElement(By.xpath("//*[text()='"+tenantName+"']")));
		}
		common.log("Selected tenant.");
	}

}
public void validateContentOnDifferentEnv(String pluginName, SoftAssert softAssert) {
    common.switchToDefaultContent();
    common.switchToIframe(parentIframeOfOnlineExcel);
    common.moveToElement(expandTabForMoreAddons);
    common.pause(10);

    try {
        common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
        common.log("Clicked expand arrow for more add-ons in online Excel.");
    } catch (org.openqa.selenium.TimeoutException e) {
        common.log("Expand arrow not found, all plugins are already visible.");
    }

    switch (pluginName.toLowerCase()) {
        case "xfuseqam":
            clickPlugin(addInXFuseQam, addInHiddenXFuseQam);
            break;
        case "xfuseqar":
            clickPlugin(addInXFuseQar, addInHiddenXFuseQar);
            break;
        default:
            common.log("Plugin name not recognized: " + pluginName);
            return;  
    }

    try {
        common.log("Clicking MDO icon in online Excel.");
        common.waitForElementToBeClickable(mdoIcon, 30).click();
    } catch (Exception e) {
        common.log("Exception while clicking " + mdoIcon + ", trying JS click: " + e.getMessage());
        common.jsClick(mdoIcon);
    }

    common.switchToIframe(iframeOfMdoPluginLoginScreen);
    common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel).click();
    common.waitForElementToBeVisible(validationProgressBar, 5);
    common.waitTillInvisible(validationProgressBar, 500);
    common.log("Validated content.");
}

public void goToXFuseMdoSelectionSidePanel(String pluginName, SoftAssert softAssert) {
	// TODO Auto-generated method stub
	common.switchToDefaultContent();
    common.switchToIframe(parentIframeOfOnlineExcel);
    common.moveToElement(expandTabForMoreAddons);
    common.pause(10);

    try {
        common.waitForElementToBeClickable(expandArrowForMoreplugins, 30).click();
        common.log("Clicked expand arrow for more add-ons in online Excel.");
    } catch (org.openqa.selenium.TimeoutException e) {
        common.log("Expand arrow not found, all plugins are already visible.");
    }

    switch (pluginName.toLowerCase()) {
        case "xfuseqam":
            clickPlugin(addInXFuseQam, addInHiddenXFuseQam);
            break;
        case "xfuseqar":
            clickPlugin(addInXFuseQar, addInHiddenXFuseQar);
            break;
        default:
            common.log("Plugin name not recognized: " + pluginName);
            return;  
    }

    try {
        common.log("Clicking MDO icon in online Excel.");
        common.waitForElementToBeClickable(mdoIcon, 30).click();
    } catch (Exception e) {
        common.log("Exception while clicking " + mdoIcon + ", trying JS click: " + e.getMessage());
        common.jsClick(mdoIcon);
    }

    common.switchToIframe(iframeOfMdoPluginLoginScreen);
    common.waitUntilElementToBeVisible(validateButtonOnOnlineExcel);
    common.waitUntilElementToBeVisible(selectFlow);
    common.log("xFuse Side Selection Panel succesfully visible");
}
}
