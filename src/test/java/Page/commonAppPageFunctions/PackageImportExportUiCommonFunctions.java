package Page.commonAppPageFunctions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Utils.Common;
import Utils.Locators;

public class PackageImportExportUiCommonFunctions extends Locators {
	Common common;
    public PackageImportExportUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
	
    public void searchAndClickPackage(String packageName) {
		common.waitForElementToBeClickable(searchPackge, 20).sendKeys(packageName);
		common.log("search for Package");
		common.pause(10);
		common.waitForElementToBeClickable("//p[normalize-space()='"+packageName+"']/../..//mat-icon[@role='img']", 40).click();
    }
    
    
    public void editPackage() {
		common.log("Click on Ellipsis icon");
		common.waitForElementToBeClickable(editPackage, 10).click();
		common.log("edit package.");
    }
    
    
    
    public void toogleOnPublishAsNewVersion() {
		common.waitForElementToBeClickable(publishAsNewVersionToggle, 20).click();
    }
    
    public void clickOnPublishPackageButton()
    {
		common.log("publish the package");
		common.waitForElementToBeClickable(publishBtn, 20).click();
		common.log("click on confirm button");
		common.waitForElementToBeClickable(confirmButton, 20).click();
		common.waitTillInvisible(publishBtn, 30);
    }
    
   
    
    public void clickOnNewPackage() {
		try {
			common.waitForElementToBeClickable(clickOnNewPackage, 20);
			common.waitForElementToBeClickable(clickOnNewPackage, 20).click();
			common.log("Click on New Package");
		}
		catch(Exception e) {
			common.waitForElementToBeClickable(clickOnNewPackage, 20);
			common.jsClick(clickOnNewPackage);
			common.log("Click on New Package");
		}
    }
    
    public void clickOnExploreConnectHubOption() {
		common.waitForElementToBeClickable(exploreConnectHubOption, 20).click();
		common.log("Explore connkethub");
		common.pause(40);
    }
    
    public void searchPackageInConnectHub(String packageName) {
		common.waitForElementToBeClickable(packageSearch, 40);
		common.waitForElementToBeClickable(packageSearch, 40).sendKeys(packageName);
		common.log("search for Package in ConnektHub");
		common.pause(40);
    }
    public void importPackage() {
		common.waitForElementToBeVisible(reqTypePkgMvt, 40);
		common.waitForElementToBeClickable(getButton, 40).click();
		common.log("Get the package");
		common.waitForElementToBeClickable(confirmPackageImport, 10).click();
		common.log("confirm the package import");
    }
    
    public void closeConnectHub() {
		common.waitForElementToBeClickable(closeExploreconnekthub, 10).click();
		common.log("Close ConnektHub");
    }
	

 

}
