package Page;

import static org.testng.Assert.assertEquals;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import Utils.Entity.UserCredential;
import Utils.Enums.UserLoginRole;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import contracts.IObjectService;

public class ActivateDeactivatePage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    TransformationRules transformationRules;
    CreationOfParentWithChild creationOfParentWithChild;

    public ActivateDeactivatePage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        transformationRules = new TransformationRules();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void restricUserAccessRevocationCurrentTenant(SoftAssert softAssert, IObjectService objectServices)
            throws IOException, InterruptedException, Exception {
        // deactivate QAH tenant on same organization
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN, qahOption);
        profile_Team(softAssert);
        common.type(searchPlaceHolder, "nancy");
        common.pause(10);
        common.waitUntilElementToBeVisible(FirstUserIconTeamTab);
        common.jsClick(FirstUserIconTeamTab);
        common.log("Click on first value action icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(deactivateButton);
        common.jsClick(deactivateButton);
        common.waitUntilElementToBeVisible(confirmationPopup);
        common.findElementBy(confirmCancelPopup, "Click on Confirm button").click();
        common.waitUntilElementToBeVisible(inactiveButton);
        common.scrollToElement(inactiveButton);
        common.findElementBy(inactiveButton, "Click on inactive button").click();
        common.pause(7);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();
        common.pause(10);

        // verify user is able to login into the QAR directly.
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN2, tenant1Option);
        softAssert.assertTrue(common.isElementDisplayed(dataTab));
        common.pause(15);
    }

    public void restricBothUserAccessRevocationAndDisplayErrorMessage(SoftAssert softAssert,
                                                                      IObjectService objectServices) throws IOException, InterruptedException, Exception {
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN, tenant1Option);
        profile_Team(softAssert);
        common.type(searchPlaceHolder, "nancy");
        common.pause(10);
        common.waitUntilElementToBeVisible(FirstUserIconTeamTab);
        common.jsClick(FirstUserIconTeamTab);
        common.log("Click on first value action icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(deactivateButton);
        common.jsClick(deactivateButton);
        common.waitUntilElementToBeVisible(confirmationPopup);
        common.findElementBy(confirmCancelPopup, "Click on Confirm button").click();
        common.waitUntilElementToBeVisible(inactiveButton);
        common.scrollToElement(inactiveButton);
        common.findElementBy(inactiveButton, "Click on inactive button").click();
        common.pause(7);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(5);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }

        // invalid message to be displayed when a user tries to log in to a tenant user is not enrolled
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        userLoginProcess(UserLoginRole.ACTIVATEADMIN2, softAssert);
    }

    private void userLoginProcess(UserLoginRole loggedinUserRole, SoftAssert softAssert) {
        UserCredential userCredential = authenticationService.getCredentials(loggedinUserRole, environmentName);

        common.log("<b>Entering username: " + userCredential.getUsername() + "</b>");
        common.waitUntilElementToBeVisible(inputViewName);
        common.findElement(inputViewName).sendKeys(userCredential.getUsername());

        common.pause(10);
        common.log("Click on continue button");
        common.jsClick(continueButton);

        if (common.isElementDisplayed(revokedUserErrMsg)) {
            common.findElementBy(revokedUserErrMsg, "Click on Error msg").click();
        }
        softAssert.assertTrue(common.isElementDisplayed(revokedUserErrMsg));
        common.pause(10);
        common.fieldClear(inputViewName, "Clear the existing user");
    }

    //Admin can't deactivate themself.
    public void adminUserCannotDeactivateThemself(SoftAssert softAssert, IObjectService objectServices) {
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN, qar2Option);
        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "Click on profile icon").click();
        common.waitUntilElementToBeVisible(settingsProfile);
        common.findElementBy(settingsProfile, "Click on Setting button").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(teamTab);
        common.findElementBy(teamTab, "Click on role and permission button").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(adminRole);
        common.findElementBy(adminRole, "Click on adminRole button").click();
        common.pause(7);
        common.waitUntilElementToBeVisible(checkBox);
        common.findElementBy(checkBox, "Click on checkBox").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(deactivateButton);
        common.findElementBy(deactivateButton, "Click on deactivate").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(adminUserDeactivateErrMsg);
        common.findElementBy(adminUserDeactivateErrMsg, "populate error mesage").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(confirmationPopup);
        common.findElementBy(confirmCancelPopup, "Click on Confirm button").click();
        common.waitUntilElementToBeVisible(closeSettingsProfile);
        common.log("Close Settings page");
        common.jsClick(closeSettingsProfile);
        common.pause(5);
    }

    //Activate User for both the tenants
    public void activateUsersBothEnvTenant(SoftAssert softAssert, IObjectService objectServices) throws InterruptedException {
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN, qahOption);
        profile_Team(softAssert);
        common.type(searchPlaceHolder, "nancy");
        common.pause(10);
        common.waitUntilElementToBeVisible(FirstUserIconTeamTab);
        common.jsClick(FirstUserIconTeamTab);
        common.log("Click on first value action icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(activateButton);
        common.jsClick(activateButton);
        common.waitUntilElementToBeVisible(confirmationPopup);
        common.findElementBy(confirmCancelPopup, "Click on Confirm button").click();
        common.waitUntilElementToBeVisible(activeButton);
        common.scrollToElement(activeButton);
        common.findElementBy(activeButton, "Click on action button").click();
        common.pause(7);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();
        common.pause(10);
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN2, qahOption);
        softAssert.assertTrue(common.isElementDisplayed(dataTab));
        common.pause(20);
        //QAR Activation
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN, tenant1Option);
        profile_Team(softAssert);
        common.type(searchPlaceHolder, "nancy");
        common.pause(10);
        common.waitUntilElementToBeVisible(FirstUserIconTeamTab);
        common.jsClick(FirstUserIconTeamTab);
        common.log("Click on first value action icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(activateButton);
        common.jsClick(activateButton);
        common.waitUntilElementToBeVisible(confirmationPopup);
        common.findElementBy(confirmCancelPopup, "Click on Confirm button").click();
        common.waitUntilElementToBeVisible(activeButton);
        common.scrollToElement(activeButton);
        common.findElementBy(activeButton, "Click on active button").click();
        common.pause(7);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();
        common.pause(10);
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN2, tenant1Option);
        softAssert.assertTrue(common.isElementDisplayed(dataTab));
        common.pause(15);
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(5);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }

    }

    public void deactiveUserQAA766(SoftAssert softAssert, IObjectService objectServices) throws Exception {
//        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN, tenant1Option);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        profile_Team(softAssert);
        common.type(searchPlaceHolder, "nikhil");
        common.pause(10);
        common.waitUntilElementToBeVisible(FirstUserIconTeamTab);
        common.jsClick(FirstUserIconTeamTab);
        common.log("Click on first value action icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(deactivateButton);
        common.jsClick(deactivateButton);
        common.waitUntilElementToBeVisible(confirmationPopup);
        common.findElementBy(confirmCancelPopup, "Click on Confirm button").click();
        common.waitUntilElementToBeVisible(inactiveButton);
        common.scrollToElement(inactiveButton);
        common.findElementBy(inactiveButton, "Click on inactive button").click();
        common.pause(7);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(5);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }
    }

    public void qarUserLoginQAA766(SoftAssert softAssert, IObjectService objectServices) throws Exception {
//        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN2, tenant1Option);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        common.pause(50);
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "click on Inbox tab for verify user loggout").click();
        common.pause(40);
        softAssert.assertTrue(common.isElementDisplayed(loginPageOrgId));
        common.waitUntilElementToBeVisible(organisationTextBoxInExcelAddIn);
        common.type(organisationTextBoxInExcelAddIn, "autoqa");
        common.pause(5);
        common.waitUntilElementToBeVisible(continueButton);
        common.findElement(continueButton).click();
        objectServices.loginPage().SignIn(UserLoginRole.ACTIVATEADMIN, tenant1Option);
        common.waitUntilElementToBeVisible(homeTab);
        common.jsClick(homeTab);
        profile_Team(softAssert);
        common.type(searchPlaceHolder, "nikhil");
        common.pause(10);
        common.waitUntilElementToBeVisible(FirstUserIconTeamTab);
        common.jsClick(FirstUserIconTeamTab);
        common.log("Click on first value action icon");
        common.pause(5);
        common.waitUntilElementToBeVisible(activateButton);
        common.jsClick(activateButton);
        common.waitUntilElementToBeVisible(confirmationPopup);
        common.findElementBy(confirmCancelPopup, "Click on Confirm button").click();
        common.waitUntilElementToBeVisible(activeButton);
        common.scrollToElement(activeButton);
        common.findElementBy(activeButton, "Click on active button").click();
        common.pause(7);
        common.waitUntilElementToBeVisible(crossIconS);
        common.pause(5);
        common.findElement(crossIconS).click();
        common.pause(10);
        softAssert.assertAll();

    }

    public void profile_Team(SoftAssert softAssert) {
        common.waitUntilElementToBeVisible(profileIcon);
        common.findElementBy(profileIcon, "Click on profile icon").click();
        common.waitUntilElementToBeVisible(settingsProfile);
        common.findElementBy(settingsProfile, "Click on Setting button").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(teamTab);
        common.findElementBy(teamTab, "Click on Team tab").click();
        common.pause(15);
        common.waitUntilElementToBeVisible(searchPlaceHolder);
    }
}
