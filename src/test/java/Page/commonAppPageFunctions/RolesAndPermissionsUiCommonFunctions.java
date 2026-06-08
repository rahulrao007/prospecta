package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.jcraft.jsch.JSch;

public class RolesAndPermissionsUiCommonFunctions extends Locators {

    Common common;

    public RolesAndPermissionsUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
    
    public void removePrivileges(String roleName, String[] permissions) {
		common.waitUntilElementToBeClickable(rolesAndPermissionProfile).click();
		common.log("Click on Roles and permissions");
		common.waitUntilElementToBeClickable(searchRolesAndPermission).click();
		common.findElement(searchRolesAndPermission).sendKeys(roleName);
		common.log("Click on Search and enetered:" + roleName);
		String dynamicRoleXpath = "//p[normalize-space()='" + roleName + "']/../../..//mat-icon";
		common.waitForElementToBeClickable(dynamicRoleXpath, 25).click();
		common.waitUntilElementToBeClickable(edit).click();
		common.log("Click on the ellipsis icon and clicked on edit");

		for (String privilegeName : permissions) {
			common.waitUntilElementToBeClickable(searchPrivileges).click();
			common.waitUntilElementToBeClickable(searchPrivileges).clear();
			common.findElement(searchPrivileges).sendKeys(privilegeName);
			common.log("Click on the search icon and entered:" + privilegeName);
			String dynamicCheckboxXpath = "//td[normalize-space()='" + privilegeName + "']/..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']";
			common.waitForElementToBeClickable(dynamicCheckboxXpath, 25).click();
		}

		common.waitUntilElementToBeClickable(saveFormButton).click();
		common.log("Clicked on Save button");

	}
    
    public void providePermissionToUserFromRolesAndPermissionPage(String roleName, String privilegeName, String[] permissions) throws Exception {
		// search role
		common.waitUntilElementToBeClickable(rolesAndPermissionProfile).click();
		common.log("Click on Roles and permissions");
		try {common.waitUntilElementToBeClickable(searchRolesAndPermission).click();}
		catch (Exception e) {
			common.jsClick(searchRolesAndPermission);
		}
		common.findElement(searchRolesAndPermission).sendKeys(roleName);
		common.log("Click on Search and enetered:" + roleName);
		String dynamicRoleXpath = "//p[normalize-space()='" + roleName + "']/../../..//mat-icon";
		common.waitForElementToBeClickable(dynamicRoleXpath, 25).click();
		common.waitUntilElementToBeClickable(edit).click();
		common.log("Click on the ellipsis icon and clicked on edit");

		//search privilege
		common.waitUntilElementToBeClickable(searchPrivileges).click();
		common.findElement(searchPrivileges).sendKeys(privilegeName);
		common.log("Click on the search icon and entered:" + privilegeName);
		common.pause(20);
		String dynamicCheckboxXpath = "//td[normalize-space()='" +privilegeName+ "']/..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']";
		common.log("dynmic xpath for checkbox is : "+dynamicCheckboxXpath);
		common.waitForElementToBeClickable(dynamicCheckboxXpath,60);
		WebElement checkboxElement = driver.findElement(By.xpath(dynamicCheckboxXpath));
		common.waitUntilElementToBeClickable(checkboxElement);
		boolean isCheckboxSelected = checkboxElement.getAttribute("class").contains("mat-checkbox-checked");

		if (isCheckboxSelected) {
			common.log("The checkbox for privilege '" + privilegeName + "' is already selected. Unchecking and rechecking.");
			common.waitUntilElementToBeClickable(checkboxElement).click();
			
			common.pause(20);
			common.log("Rechecked the checkbox for privilege: " + privilegeName);
			common.waitUntilElementToBeClickable(checkboxElement).click();
			
			common.pause(20);
		} else {
			common.log("The checkbox for privilege '" + privilegeName + "' is not selected. Checking it now.");
			common.waitUntilElementToBeClickable(checkboxElement).click();
			common.pause(20);
			common.log("Checked the checkbox for privilege: " + privilegeName);
		}
		String dynamicArrowDropdownXpath = "//td[normalize-space()='" + privilegeName + "']/..//td//mat-icon[normalize-space()='arrow_drop_down']";
		try {
			
		common.waitForElementToBeClickable(dynamicArrowDropdownXpath, 25).click();
		}
		catch(Exception e)
		{
			common.pause(40);
			common.log("Exception caught while clicking dynamicArrowDropdownXpath, handled in catch block, exception : "+e.getMessage());
			common.waitForElementToBeClickable(dynamicArrowDropdownXpath, 50).click();
		}
		common.pause(20);
		common.log("Click on the arrow dropdown");

		// give privilege
		for (String eachpermission : permissions) {
			String dynamicPermissionCheckboxXpath = "//span[(contains(text(),'" + eachpermission + "'))]/..//span[@class='mat-checkbox-inner-container']";
			try {
			common.waitForElementToBeClickable(dynamicPermissionCheckboxXpath, 25).click();
			common.pause(10);
			}
			catch(Exception e)
			{
				common.pause(10);
				common.log("Exception caught while clicking : "+dynamicPermissionCheckboxXpath+" , handeled in catch block. Exception is : "+e.getMessage());
				common.waitForElementToBeClickable(dynamicPermissionCheckboxXpath, 25).click();
			}
			}
		common.keyPressUsingActionClass(Keys.ESCAPE);
		common.waitUntilElementToBeClickable(saveFormButton).click();
		common.log("Clicked on Save button");
	}



}
