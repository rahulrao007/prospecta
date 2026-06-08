package Page.commonAppPageFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Utils.Common;
import Utils.Locators;

public class OrganisationUiCommonFunctions extends Locators{
	Common common;
    public OrganisationUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
    
    public void clickOnOrgnaisationTab(SoftAssert softAssert) {
        common.waitForElementToBeClickable(organizationProfile,40);
        WebElement orgnizationButton = common.findElementBy(organizationProfile, "Click on organization");
        softAssert.assertNotNull(orgnizationButton, "asserting organization button is coming or not");
        orgnizationButton.click();
    }

    public void verifyLoginViaOption(SoftAssert softAssert, String loginViaOption) {
        common.waitForElementToBeClickable(loginViaInputField,40);
        common.log("Click on Login Via field");
        common.jsClick(loginViaInputField);

        WebElement dynamicXpathLoginOption = driver.findElement(By.xpath("//span[normalize-space()='"+loginViaOption+"']"));
        common.log("Select an option: "+loginViaOption);
        common.jsClick(dynamicXpathLoginOption);

        common.log("popup says: "+confirmPopupText.getText());

        common.log("Click on confirm");
        common.jsClick(confirmButton);
        common.pause(2);

        String loginViaValue = loginViaInputField.getAttribute("value");
        softAssert.assertEquals(loginViaValue, loginViaOption);
    }
    
    public void clickOnDataManagementAndSearchDataset(String dataset) {
    	common.waitForElementToBeClickable(dataManagementProfile,40);
		common.findElementBy(dataManagementProfile, "Click on dataManagement in organization tab").click();

		common.waitForElementToBeClickable(searchProfile,40);
		WebElement datasetSearchBox = common.findElementBy(searchProfile, "Finding search box to search dataset");
		datasetSearchBox.sendKeys(dataset);
		
		common.waitForElementToBeClickable(driver.findElement(By.xpath("//p[normalize-space()='"+dataset+"']//ancestor::td//..//td//lib-button[@icon='download']")),40);
		WebElement importDataButton = common.findElementBy(driver.findElement(By.xpath("//p[normalize-space()='"+dataset+"']//ancestor::td//..//td//lib-button[@icon='download']")), "Finding import data button and click");
		importDataButton.click();
    }
    
    public void clickOnNewImportForInitial() {
    	common.waitForElementToBeClickable(newImport,40);
		WebElement newImportButton = common.findElementBy(newImport, "Finding new import button and click");
		newImportButton.click();
    }

    public void clickOnDataManagementTab(){
        common.waitForElementToBeClickable(dataManagementProfile,40);
        common.findElementBy(dataManagementProfile, "Click on dataManagement in organization tab").click();

        common.waitForElementToBeClickable(searchProfile,40);

    }

    public void searchDatasetOnDataManagementPage(String dataset)
    {
        WebElement datasetSearchBox = common.findElementBy(searchProfile, "Finding search box to search dataset");
        datasetSearchBox.sendKeys(dataset);
        common.waitForElementToBeClickable(driver.findElement(By.xpath("//p[normalize-space()='"+dataset+"']//ancestor::td//..//td//lib-button[@icon='download']")),40);
    }

    public void clickOnExportIconForDataset(String datasetToBeExported){
     common.log("Click on Export Data icon for Material Master dataset");
        common.waitForElementToBeClickable("//p[text()=' "+datasetToBeExported+"     ']//..//..//..//mat-icon[@fonticon='fa-upload']", 10).click();
    }


    public void clickNewExportButton()
    {
        common.log("Click on new Export Button");
        common.waitForElementToBeClickable(newExportProfile, 10).click();
    }


    public void selectExistingTemplate(String templateName)
    {
        common.log("Click on new Export Button");
        common.waitForElementToBeClickable("//button[normalize-space()= '"+templateName+"']", 10).click();
    }

    public void clickNext()
    {
        common.log("Click on Next in define filter page");
        common.waitForElementToBeVisible(nextButtonProfile,20);

        common.jsClick(nextButtonProfile);

    }

    public void clickExportButton()
    {
        common.log("Click on Export button");
        common.jsClick(exportButton);
    }

    public void expandTopJobNameFromExportJobSheet(){
        common.waitForLoad(driver);
        common.log("Refreshing the page");
        common.refreshPage();

        common.waitForLoad(driver);
        common.log("Expand created sync details");
        common.waitForElementToBeVisible(expandExportedProfile,10);
        common.jsClick(expandExportedProfile);
    }

    public String getStatusOfTopExpandedJob()
    {
        String currentStatus = common.findElementBy(completedStatus, "Checking Record status").getText();
        common.log("Current Status of Record: " + currentStatus);
        return currentStatus;
}

public void closeExportSideSheet()
{
    common.jsClick(closeExportsidesheet);

}
//Delta Sync
public void clickOnManageSync(){
        common.log("Click on Manage sync Option");
        common.waitForElementToBeClickable(manageSyncOptionProfile,10).click();
}
public void clickOnSearchBarForDeltaSync(){
        common.log("Click on search bar for searching scope");
        common.waitForElementToBeVisible(searchManageSync,10);
        common.jsClick(searchManageSync);
}

public void clickOnTopEllipisIconOnScope(){
        common.log("Click on Top ellipis icon for scope");
        common.pause(20);
        common.waitForElementToBeClickable(actionIconSync,20).click();

}
public void clickOnEditOption(){
        common.log("Click on Edit option");
        common.waitForElementToBeClickable(edit,10).click();
}

public void selectSAPNumberFilter(){
        common.waitForElementToBeVisible(selectSAPNumberFilter,20);
        common.jsClick(selectSAPNumberFilter);
}
public void clickOnConfirmButton(){
        common.log("Click on confirm button");
        common.waitForElementToBeVisible(confirmButtonProfile,10);
        common.jsClick(confirmButtonProfile);
}
public void closeManageSync(){
        common.log("Click on cross icon for Manage Sync page");
        common.waitForElementToBeClickable(closeManageSyncProfile,10).click();
}
public void expandTopJobAndRefreshUntillCompletedStatusDisplayedOrRetryLimit(SoftAssert softAssert, int limitOfRetries){
    for(int counter=0;counter<limitOfRetries;counter++)
        {
            common.refreshPage();
            common.waitUntilElementToBeVisible(expandSyncProfile);
            common.waitForElementToBeClickable(expandSyncProfile,20);
            expandSyncProfile.click();

           if(common.isDisplayed(completedStatusInTopJob))
           {
               common.log("Completed status displayed.");
               softAssert.assertTrue(true);
                break;
           }
           else if(counter==limitOfRetries-1)
           {
               common.log("Completed status not displayed even after "+limitOfRetries+" tries.");
               softAssert.assertTrue(false,"Expected completed status to be displayed, but its not.");
           }

        }


    }

    public void searchForExistingScope(String scopeName){
        common.waitForElementToBeVisible(searchManageSync,20).sendKeys(scopeName);
    }

}
