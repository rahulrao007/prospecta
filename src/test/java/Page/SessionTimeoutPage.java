package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import contracts.IObjectService;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

public class SessionTimeoutPage extends Locators {

	Common common;

	IAuthenticationService authenticationService;

	IEnvironmentService environmentService;

	public SessionTimeoutPage(WebDriver driver) {
		super(driver);
		this.common = new Common(driver);
		PageFactory.initElements(this.driver, this);
	}
	DateTimeFormatter date = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
	LocalDateTime now;
	
	public void verify_SessionTimeOut_Functionality_Option_Unavailable_For_Other_User(SoftAssert softAssert, IObjectService objectServices) {
		
		goTOSettings();
		
		boolean isOrgnizationVisible = common.isElementDisplayed(organizationButton);
		
		softAssert.assertFalse(isOrgnizationVisible);
		
		objectServices.inviteUserAndPartnersPage().signOut(true);
		now = LocalDateTime.now();
		common.log(date.format(now));
		System.out.println("Finished verification");
		
	}

	public boolean verify_SessionTimeOut_Functionality(SoftAssert softAssert, IObjectService objectServices) throws Exception {
        goTOSettings();
        
        changeSystemTimeout(softAssert,false);
        
        return true;
		
	}
	
	public void waitAndCheckLogOut(SoftAssert softAssert, IObjectService objectServices) throws Exception {
		
			common.log("Checking logout chrome");
			
			common.waitUntilElementToBeVisible(crossIconS);
	        common.findElementBy(crossIconS,"Click to closing setting page").click();
			
			common.pause(12000);
			
			now = LocalDateTime.now();
			common.log(date.format(now));
			
			common.findElementBy(dataTab, "Click on data tab").click();
			
			boolean isLoginPageDisplayed = common.isElementDisplayed(orgIdInput);
			
			System.out.println(isLoginPageDisplayed);
			
			softAssert.assertTrue(isLoginPageDisplayed,"Login page is visible");
			
			common.waitUntilElementToBeVisible(orgIdInput);
			common.findElementBy(orgIdInput, "Sending the org id").sendKeys("AutoQa");
			
			common.findElementBy(continueBtn, "Click on continue Button").click();
			
			objectServices.loginPage().admin_User_SignIn();
			
			goTOSettings();
			
			changeSystemTimeout(softAssert,true);
	        
	        objectServices.inviteUserAndPartnersPage().signOut(true);
		
	}
	
	public void verify_SessionTimeOut_Functionality_Excel(SoftAssert softAssert) {
		
		common.log("verifying system time logout for excel");
		
		now = LocalDateTime.now();
		common.log(date.format(now));
		
		common.pause(9300);
		
		now = LocalDateTime.now();
		common.log(date.format(now));
		
		common.findElementBy(excelSubmitButton , "Click on excel submit button").click();
		
		common.pause(150);
		
		common.waitUntilElementToBeVisible(signInPage);
		
		boolean isLoginPageDisplayed = common.isElementDisplayed(signInPage);
		
		softAssert.assertTrue(isLoginPageDisplayed,"Login page is visible");
		
	}

	public void openEdgeBrowswerAndChangeConstantly(SoftAssert softAssert, IObjectService objectServices) throws Exception {
		
		boolean isHomeSelected = false;
		int count = 0;
		
		while(true) {
			if(count > 6) {
				break;
			}
			isHomeSelected = common.isElementDisplayed(homeSelected);
			if (isHomeSelected) {
				common.findElementBy(dataTab, "Click on data tab").click();
				now = LocalDateTime.now();
				common.log(date.format(now));
				common.pause(1500);
				count++;
			} else {
				common.findElementBy(homeTab, "Click on home tab.").click();
				now = LocalDateTime.now();
				common.log(date.format(now));
				common.pause(1500);
				count++;
			}
			System.out.println("Count :"+count);
		}
		
		boolean isLoginPageDisplayed = common.isDisplayed(loginPageOrgId);
		
		objectServices.inviteUserAndPartnersPage().signOut(false);
		
		softAssert.assertFalse(isLoginPageDisplayed,"Login page is not visible");
		
	}

	private void goTOSettings() {
		
		common.waitUntilElementToBeVisible(homeTab);
		common.log("Is profile visible");
		common.findElementBy(homeTab, "Click on Home tab").click();
		common.jsClick(homeTab);
		common.pause(10);
		
		common.waitUntilElementToBeVisible(profileIcon);
		
		common.jsClick(profileIcon);
		
		common.waitUntilElementToBeVisible(profileSettings);
		common.findElementBy(profileSettings, "Click on settings").click();
		common.pause(10);
		
	}
	
	private void changeSystemTimeout(SoftAssert softAssert , Boolean isReset) {
		
		Actions act = new Actions(driver);
		
		common.waitUntilElementToBeVisible(organizationButton);
		common.findElementBy(organizationButton, "Click on organization button").click();;
		
		common.waitUntilElementToBeVisible(organizationTab);
		
		common.waitUntilElementToBeVisible(systemSessionTimeout);
		
		boolean isHint = false;
		
		if (isReset) {
			common.findElementBy(systemSessionTimeoutInput, "Clearing field").clear();
			common.findElementBy(systemSessionTimeoutInput, "Resetting back to 1440 min").sendKeys("1440");
			act.moveByOffset(0, 80).click().perform();
			
			common.pause(5);
			
			isHint = common.isElementDisplayed(matHint);
			
			System.out.println(isHint);
			
			softAssert.assertTrue(isHint, "Hint message occured");
			
			
		} else {
			common.findElementBy(systemSessionTimeoutInput, "Clearing field").clear();
			common.findElementBy(systemSessionTimeoutInput, "Sending 29 as input").sendKeys("29");
			act.moveByOffset(0, 80).click().perform();
			
			common.pause(5);
			
			boolean isError = common.isElementDisplayed(matError);
			
			System.out.println(isError);
			
			softAssert.assertTrue(isError, "Error message occured");
			
			common.pause(20);
			
			common.findElementBy(systemSessionTimeoutInput, "Clearing field").clear();
			common.findElementBy(systemSessionTimeoutInput, "Sending 1441 as input").sendKeys("1441");
			act.moveByOffset(0, 80).click().perform();
			
			common.pause(5);
			
			isError = common.isElementDisplayed(matError);
			
			System.out.println(isError);
			
			softAssert.assertTrue(isError, "Error message occured");
			
			common.findElementBy(systemSessionTimeoutInput, "Clearing field").clear();
			common.findElementBy(systemSessionTimeoutInput, "Sending 30 as input").sendKeys("30");
			act.moveByOffset(0, 80).click().perform();
			
			common.pause(5);
			
			isHint = common.isElementDisplayed(matHint);
			
			System.out.println(isHint);
			
			softAssert.assertTrue(isHint, "Hint message occured");
		}
		
		common.waitUntilElementToBeVisible(successMessageToast);
		String successMsg = common.findElement(successMessageToast).getText();
		common.log("Message displayed: " + successMsg);
		
		now = LocalDateTime.now();
		common.log(date.format(now));
		
		softAssert.assertEquals("Organization details updated", successMsg);
		
	}
}
