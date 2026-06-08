package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.io.File;

public class SettingUiCommonFunctions extends Locators{
	
	Common common;
    public SettingUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
    
    public void goToSettingPagFromHompage(SoftAssert softAssert) {
        if (common.isElementDisplayed(profileIcon)) {
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
        } else {
            common.log("Click on profile icon");
            common.jsClick(profileIcon1);
        }

        common.waitForElementToBeClickable(settingsProfile, 40);
        common.log("Click on profile setting");
        common.jsClick(settingsProfile);
    }
    public void goToOrganizationPage() {
        common.waitUntilElementToBeVisible(organizationProfile);
        common.jsClick(organizationProfile);
    }
    
    public void goToPackagesPage() {

        common.waitUntilElementToBeVisible(packagesSetting);
        common.jsClick(packagesSetting);
     }
    
    public void goToDataManagementPage() {
        common.waitUntilElementToBeVisible(dataManagementProfile);
        common.jsClick(dataManagementProfile);
    }

    public void searchAndExportDataOnDataManagementPage(String dataset) {
        common.waitUntilElementToBeVisible(searchProfile);
        common.log("Search "+dataset+" on search box");
        common.type(searchProfile, dataset);
        common.pause(5);

        common.waitUntilElementToBeVisible(exportDataIcon);
        WebElement dynamicXpathOfExportIcon = driver.findElement(By.xpath("//p[normalize-space()='"+dataset+"']//ancestor::tr//lib-button[@icon='upload']"));
        common.log("Click on Export data icon for "+dataset+" dataset");
        common.jsClick(dynamicXpathOfExportIcon);

    }
    
    
	public void goToHomePageFromSettingsPage() {
		common.waitForElementToBeClickable(closeSettingsProfile, 10);
		common.jsClick(closeSettingsProfile1);
		common.log("Closed Settings tab");
	}

    public  void closeSettingsPage()
    {
        common.waitForElementToBeVisible(closeSettingsProfile,40);
        try {
        	common.waitForElementToBeClickable(closeSettingsProfile,40).click();
        }
        catch(Exception e) {
        common.jsClick(closeSettingsProfile);
        }
    }

    public void navigateToDataModelPage() {
        common.waitUntilElementToBeVisible(dataModelSettings);
        common.log("Click on Data model Tab");
        common.jsClick(dataModelSettings);
    }

    public void searchDataModelPage(String dataModelName) {
        common.waitUntilElementToBeVisible(dataModelSearch);
        common.log("Click on Data model Tab");
        common.jsClick(dataModelSearch);

        common.log("Search Data Model: " + dataModelName);
        common.type(dataModelSearch, dataModelName);

        WebElement eleDataModelName = driver.findElement(By.xpath("//p[normalize-space()='" + dataModelName + "']"));
        common.log("<b>Verified created Data model: " + eleDataModelName.getText() + "</b>");
    }
    public void uploadProfileIcon(SoftAssert softAssert) throws InterruptedException {
        File filePath = null;
        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            filePath = new File("uploads\\OneView.png");
        } else {
            filePath = new File("uploads/OneView.png");
        }

        String absolutePath = filePath.getAbsolutePath();
        common.log("Upload file on attachment One View Field");
        editIconProfile.sendKeys(absolutePath);
        Thread.sleep(2000);  // wait for 2 seconds

    }
    public void uploadProfileImage(SoftAssert softAssert) throws InterruptedException {

        File filePath = null;
        String osName = System.getProperty("os.name");
        if (osName.contains("Window")) {
            filePath = new File("uploads\\samplel.jpg");
        } else {
            filePath = new File("uploads/samplel.jpg");
        }
        String absolutePath = filePath.getAbsolutePath();
        common.waitUntilElementToBeInvisible(editIconProfile);
        editIconProfile.sendKeys(absolutePath);
        Thread.sleep(2000);  // wait for 2 seconds
        common.log("Uploaded profile image");
        //Image not uploading, Issue raised

    }
    public void verifyingFieldsOnPersonalDetailsScreen() throws InterruptedException {

        common.log("My Profile header present");
        common.findElement(myProfileHeader);
        common.log("User Id label present");
        common.findElement(userIdLabel);
        common.log("First name label present");
        common.findElement(firstNameLabel);
        common.log("Last name label present");
        common.findElement(lastNameLabel);
        common.log("Email label present");
        common.findElement(emailLabel);
        common.log("UPreferred name label present");
        common.findElement(preferredNameLabel);
        common.log("Phone number label present");
        common.findElement(phoneNumberLabel);
        common.log("Secondary email label present");
        common.findElement(secondaryEmailLabel);
        common.log("Change password button present");
        common.findElement(changePasswordButton);
        common.log("Digital signature button present");
        common.findElement(digitalSignatureButton);
    }
    public void verifyEmailAndPhoneNumberFieldOnPersonalDetailScreen() throws InterruptedException {
        common.log("Enter wrong email in secondary email address field");
        common.jsClick(inputFieldSecondaryEmail);
        common.type(inputFieldSecondaryEmail,"abc@yopmail...com");
        common.moveToElementAndClick(phoneNumberLabel);
        Assert.assertTrue(errorForWrongEmail.isDisplayed());
        common.log("Verify error: "+errorForWrongEmail.getText());

        common.log("Enter correct email in secondary email address field");
        String randomEmail = common.generateRandomChars(6);
        common.jsClick(inputFieldSecondaryEmail);
        common.type(inputFieldSecondaryEmail,randomEmail+"@yopmail.com");
//        inputFieldSecondaryEmail.sendKeys(Keys.TAB);
        common.moveToElementAndClick(languageandFormat);

        common.waitUntilElementToBeVisible(successMessageToast);
        common.log("Success message: "+successMessageToast.getText());

        common.jsClick(personalDetailsMenu);
        common.waitUntilElementToBeVisible(inputFieldSecondaryEmail);

        String strEmailSecondary = inputFieldSecondaryEmail.getAttribute("value");
        Assert.assertEquals(strEmailSecondary,randomEmail+"@yopmail.com");

    }
    public void goToTeamPage() {
        common.waitUntilElementToBeVisible(teamTab);
        common.log("Click on Teams tab");
        common.jsClick(teamTab);
        common.waitUntilElementToBeVisible(teamsTab);
    }
    
    public void goToRolesAndPrivileges() {
    	common.log("click on roles and permissions");
    	common.waitUntilElementToBeVisible(rolesAndPermissionProfile);
    	common.waitForElementToBeClickable(rolesAndPermissionProfile, 20).click();
    	
    }
    
    

    public void searchAndImportDataOnDataManagementPage(String dataset) {
        common.waitUntilElementToBeVisible(searchProfile);
        common.log("Search "+dataset+" on search box");
        common.type(searchProfile, dataset);
        common.pause(5);

        common.waitUntilElementToBeVisible(importDataIcon);
        WebElement dynamicXpathOfExportIcon = driver.findElement(By.xpath("//p[normalize-space()='"+dataset+"']//ancestor::tr//lib-button[@icon='download']"));
        common.log("Click on Export data icon for "+dataset+" dataset");
        common.jsClick(dynamicXpathOfExportIcon);

    }
    
    public void importDataOnDataManagementPage() {
    	common.waitForElementToBeClickable(newImportData, 20).click();;
    	common.waitForElementToBeClickable(uploadData, 20).click();
    }

    public void verifyTeamPagination() {
        common.waitUntilElementToBeVisible(nextPageIconTeam);

        for (int i = 0; i<100;i++){
            if (common.isElementDisplayed(disabledNextPageIconTeam))
            {
                common.log("Disabled next icon verified on last page");
                break;
            }
            else {
                common.log("Click on next button");
                common.jsClick(nextPageIconTeam);
            }
        }

    }
}