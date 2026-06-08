package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
import java.io.FileNotFoundException;
import java.util.Properties;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NewTenantOnboardPage extends Locators {
	Common common;
	Properties obj = new Properties();
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;

	public NewTenantOnboardPage(WebDriver driver) throws FileNotFoundException {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
	}
	
	public static String getUniqueTenantName() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HHmmssddMMyyyy");
        String formattedTimestamp = now.format(formatter);
        return "Automate-Tenant-" + formattedTimestamp;
	}
		
	public void goToSettings() {
		common.findElementBy(profileIcon, "Click on the Profile Icon").click();
		common.waitForElementToBeClickable(settingsProfile, 20);
		common.findElementBy(settingsProfile, "Click on the settingsProfile").click();
	}
		
	public void goToNewTenant() {
		common.waitForElementToBeClickable(organizationProfile, 10);
		common.findElementBy(organizationProfile, "Click on the organizationProfile").click();
		common.waitForElementToBeClickable(tenantManagement,20);
		common.findElementBy(tenantManagement, "Click on the TenantManagement").click();
		common.waitForElementToBeClickable(newTenant, 20);
		common.findElementBy(newTenant, "Click on the TenantManagement").click();
	}
	
	public String createNewTenant() throws InterruptedException {
		common.waitForElementToBeClickable(tenantName, 20);
		String newlyCreatedTenantName = NewTenantOnboardPage.getUniqueTenantName();
		common.findElementBy(tenantName, "Click on the TenantName").click();
		common.findElementBy(tenantName, "Click on the TenantName").sendKeys(newlyCreatedTenantName);
		common.waitForElementToBeClickable(locationTenant,20);
		common.findElement(locationTenant).click();
		common.log("Click on Location");
		common.waitForElementToBeClickable(fuseQA, 20);
		common.jsClick(fuseQA);
		common.log("Click on Fuse QA");	
		common.waitForElementToBeClickable(languageTenant,20);
		common.jsClick(languageTenant);
		common.log("Click on Language");
		common.waitForElementToBeClickable(spanish, 10);
		common.findElementBy(spanish, "Click on Spanish").click();
		common.waitForElementToBeClickable(createTenant,20);
		common.jsClick(createTenant);
		common.log("New Tenant created" +newlyCreatedTenantName);
		common.waitUntilElementToBeVisible(sucessfullySavedPopup);
		return newlyCreatedTenantName;
	}
	

	public void verifyNewlyCreatedTenant(SoftAssert softAssert) throws InterruptedException {
		common.waitForElementToBeClickable(languageandFormat, 20);
		common.findElementBy(languageandFormat, "Click on the Langugae&Format").click();
		common.waitForElementToBeClickable(languageDropdown, 20);
		common.findElementBy(languageDropdown, "Click on the Language dropdown").click();
		common.pause(20);
		boolean isSpanishVisible = common.findElementBy(spanishLanguageDropdown, "check if Spanish Language is visible").isDisplayed();
		softAssert.assertTrue(isSpanishVisible, "Spanish Language should be visible");
	}
}
