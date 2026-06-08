package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.UserCredential;
import Utils.Enums.InviteUser;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import contracts.IObjectService;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class InviteUserAndPartnersPage extends Locators {

    Common common;

    IAuthenticationService authenticationService;

    IEnvironmentService environmentService;

    public InviteUserAndPartnersPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
    }

    public void verifyThatProfileDropdownSettingAndTeamSectionIsVisible(SoftAssert softAssert) {
        common.log("Verify profile is visible");
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.jsClick(homeTab);
        common.pause(10);

        common.waitUntilElementToBeVisible(profileIcon);

        common.jsClick(profileIcon);

        common.waitUntilElementToBeVisible(profileSettings);
        common.findElementBy(profileSettings, "Click on settings").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(teamTab);
        common.findElementBy(teamTab, "Click on team Tab").click();

        common.pause(30);

        boolean isTeamsPageVisible = false;
        try {
            isTeamsPageVisible = common.findElementBy(teamsTab, "Checking team page is visible").isDisplayed();
        } catch (Exception e) {
            common.log("Team section not visible.");
        }

        softAssert.assertTrue(isTeamsPageVisible, "Team page is visible");

        common.endTime("Team page");

        common.waitUntilElementToBeVisible(paginationValue);
        String paginationStr = common.findElement(paginationValue).getText();
        common.log("Pagination value on Team page is : " + paginationStr);

        String defaultDisabledPaginationPrevious = defaultFirstPreDisabledPagination.getAttribute("class");
        common.log("Pagination left arrows is disabled on first page " + defaultDisabledPaginationPrevious);
        softAssert.assertTrue(defaultDisabledPaginationPrevious.contains("mdo-disabled"),
                "asserting Pagination left arrows is disabled on first page");

        for (int i = 0; i <= 3; i++) {
            common.findElementBy(nextPageTeam, "Click on Next button in pagination").click();
            common.findElementBy(prevPageTeam, "Click on Previous button in pagination").click();
            common.assertTwoValuesAreEqual(nextPageTeam.getText(),prevPageTeam.getText());

        }

        common.waitUntilElementToBeVisible(partnerButton);
        common.findElementBy(partnerButton, "Click on partner page").click();

        common.waitUntilElementToBeVisible(paginationValue);
        String paginationCountForPartners = common.findElement(paginationValue).getText();
        common.log("Pagination value on Partners page : " + paginationCountForPartners);

        common.assertTwoValuesAreNotEqual(paginationStr,paginationCountForPartners);
        common.log("Verified count of Team member and Partners pagination are different");

        common.waitUntilElementToBeClickable(teamMemberButton).click();
        teamMemberButton.click();
        common.log("Click on Team Member");

    }

    public void verify_That_Status_Filter_Is_Working_Invite_Member(SoftAssert softAssert) {

        common.log("To verify status filter is working in invite member.");

        //For Single selection
        common.log("Single select");
        status_Or_Role_FilterCheck(softAssert, "status", InviteUser.SINGLE_SELECT, InviteUser.TEAM_TAB);

        //For Multi selection
        common.log("Multiple select");
        status_Or_Role_FilterCheck(softAssert, "status", InviteUser.MULTI_SELECT, InviteUser.TEAM_TAB);
        common.pause(10);

        //For All selection
        common.log("All select");
        status_Or_Role_FilterCheck(softAssert, "status", InviteUser.ALL_SELECT, InviteUser.TEAM_TAB);

        common.pause(10);
    }

    public void verify_That_Role_Filter_Is_Working_Invite_Member(SoftAssert softAssert) {
        common.log("To verify the role filter working functionality");

        common.pause(10);

        //For Single selection
        common.log("Single select");
        status_Or_Role_FilterCheck(softAssert, "role", InviteUser.SINGLE_SELECT, InviteUser.TEAM_TAB);

        //For Multi selection
        common.log("Multiple select");
        status_Or_Role_FilterCheck(softAssert, "role", InviteUser.MULTI_SELECT, InviteUser.TEAM_TAB);
        common.pause(10);

        //For All selection
//        common.log("All select");
//        status_Or_Role_FilterCheck(softAssert, "role", InviteUser.ALL_SELECT, InviteUser.TEAM_TAB);

        common.pause(10);
    }

    public void verify_That_Search_Is_working_Invite_Member(SoftAssert softAssert) {

        common.log("To verify search is working Invite Member.");

        common.pause(10);

        List<String> users = Arrays.asList("auto_71_testing_737@yopmail.com");

        users.forEach(user -> {

            common.pause(10);

            common.log("Searching the invited member");
            common.type(inviteMemberSearch, user);

            common.waitUntilElementToBeVisible(teamsTab);

            common.pause(10);

            common.waitUntilElementToBeVisible(clearingEmailField);

            common.pause(10);

            common.findElementBy(clearingEmailField, "Clearing the input field").click();

            common.pause(10);

        });

        common.endTime("Done with searching");
    }

    public void verify_Roles_Apply_And_Remove_Working_Invite_Member(SoftAssert softAssert, boolean isRoleAdd) {

        if (isRoleAdd) {
            common.log("To verify roles are applied for Invite Member.");
        } else {
            common.log("To verify roles are removed for Invite Member.");
        }

        Actions actions = new Actions(driver);

        String searchText = "Reviewer";

        common.pause(10);

        Set<String> assignedRoles = new HashSet<>();

        Set<String> bannerText = new HashSet<>();

        String user = "autoqauser@yopmail.com";

        if (common.isElementDisplayed(clearInviteMemberSearch)) {
            common.waitUntilElementToBeVisible(clearInviteMemberSearch);
            common.jsClick(clearInviteMemberSearch);
            common.pause(10);
        }
        common.jsClick(inviteMemberSearch);
        common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(user);

//        if (isRoleAdd) {
//
//            common.waitUntilElementToBeVisible(plusIcon);
//
//            common.findElementBy(plusIcon, "Click on plus icon to open").click();
//
//            common.pause(10);
//
//            common.waitUntilElementToBeVisible(teamsTab);
//
//            common.log("Search the "+searchText);
//            common.type(libChipSearch, searchText);
//
//            common.pause(20);
//
//            common.findElement(libChipReviewerChip).click();
//
//            common.pause(20);
//
//            common.findElementBy(libChipRemoveButton, "Clearing the field").click();
//
//            common.pause(20);
//
//            assignedRoles = getRoleList();
//
//            common.pause(20);
//
//            common.refreshPage();
//
//            common.waitUntilElementToBeVisible(teamsTab);
//
//            common.pause(20);
//
//            common.log("Searching the invited member");
//            common.type(inviteMemberSearch,user);
//
//            common.pause(20);
//
//            bannerText = getBannerText("assignedRole",false);
//
//            common.pause(20);
//
//            common.waitUntilElementToBeVisible(cdkLayout);
//
//            common.findElementBy(cdkLayout, "Click on outside of div").click();
//
//        } else {
//            common.pause(20);
//
//            driver.findElement(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[6]//lib-text-line//..")).click();
//
//            common.pause(20);
//
//            common.waitUntilElementToBeVisible(libChipReviewerRemoveButton);
//
//            common.findElementBy(libChipReviewerRemoveButton, "Clicking to remove the review options").click();
//
//            common.pause(20);
//
//            bannerText = getBannerText("assignedRole",false);
//
//            common.pause(20);
//
////            common.waitUntilElementToBeVisible(cdkLayout);
////
////            common.findElementBy(cdkLayout, "Click on outside of div").click();
//
//            common.pause(20);
//
//            common.waitUntilElementToBeVisible(plusIcon);
//
//            common.refreshPage();
//
//            common.pause(20);
//
//            common.waitUntilElementToBeVisible(teamsTab);
//
//            common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(user);
//
//            common.pause(20);
//
//            common.findElementBy(plusIcon, "Click on plus icon to open").click();
//
//            common.pause(20);
//
//            assignedRoles = getRoleList();
//
//            common.pause(20);
//
//        }
//
//        Set<String> assignedRolesLower = getToLowerCaseSet(assignedRoles);
//
//        Set<String> bannerTextLower = getToLowerCaseSet(bannerText);
//
//        boolean isRolesEqual = assignedRolesLower.equals(bannerTextLower);

//        common.jsClick(inviteMemberSearch);
//        common.log("Clearing the field");
//        inviteMemberSearch.clear();
        common.pause(10);

        if (common.isDisplayed(libSearchRemoveButton)) {
            common.jsClick(libSearchRemoveButton);
            common.log("Clicking on remove button");
        }

//        softAssert.assertTrue(isRolesEqual, "All roles are equal");

        common.pause(15);

    }

    public void verify_That_Status_Filter_Is_Working_Invite_Partner(SoftAssert softAssert) {

        common.log("To verify status filter is working in invite partner.");

        common.pause(10);

        //For Single selection
        common.log("Single select");
        status_Or_Role_FilterCheck(softAssert, "status", InviteUser.SINGLE_SELECT, InviteUser.PARTNER_TAB);

        //For Multi selection
        common.log("Multiple select");
        status_Or_Role_FilterCheck(softAssert, "status", InviteUser.MULTI_SELECT, InviteUser.PARTNER_TAB);
        common.pause(5);

//        //For All selection
        common.log("All select");
        status_Or_Role_FilterCheck(softAssert, "status", InviteUser.ALL_SELECT, InviteUser.PARTNER_TAB);

        common.pause(10);
    }

    public void verify_That_Role_Filter_Is_Working_Invite_Partner(SoftAssert softAssert) {
        common.log("To verify the role filter working functionality in invite partner");

        //For Single selection
        common.log("Single select");
        status_Or_Role_FilterCheck(softAssert, "role", InviteUser.SINGLE_SELECT, InviteUser.PARTNER_TAB);

        //For Multi selection
        common.log("Multiple select");
        status_Or_Role_FilterCheck(softAssert, "role", InviteUser.MULTI_SELECT, InviteUser.PARTNER_TAB);
        common.pause(5);

        //For All selection
//        common.log("All select");
//        status_Or_Role_FilterCheck(softAssert, "role", InviteUser.ALL_SELECT, InviteUser.PARTNER_TAB);

        common.pause(10);
    }

    public void verify_That_Search_Is_working_Invite_Partner(SoftAssert softAssert) {

        common.log("To verify search is working in invite partner.");

        List<String> users = Arrays.asList("auto_669_testing_571@yopmail.com", "auto_552_testing_880@yopmail.com");

        users.forEach(user -> {

            common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(user);

            common.pause(10);

            common.waitUntilElementToBeVisible(clearingEmailField);

            common.findElementBy(clearingEmailField, "Clearing the input field").click();

            common.pause(10);

        });

        common.endTime("Done with searching");
    }

    public void verify_Roles_Apply_And_Remove_Working_Invite_Partner(SoftAssert softAssert, boolean isRoleAdd) {

        if (isRoleAdd) {
            common.log("To verify roles are applied for Invite Partner.");
        } else {
            common.log("To verify roles are removed for Invite Partner.");
        }

        common.waitUntilElementToBeVisible(partnerButton);

        common.findElementBy(partnerButton, "Click on partner page").click();
        common.pause(5);

        String searchText = "Reviewer";

        Set<String> assignedRoles = new HashSet<>();

        Set<String> bannerText = new HashSet<>();

        String user = "auto_813_testing_379@yopmail.com";

        if (common.isDisplayed(clearInviteMemberSearch)) {
            common.jsClick(clearInviteMemberSearch);
            common.pause(10);
        }
        common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(user);

        common.pause(5);

//        if (isRoleAdd) {
//
//        	common.pause(20);
//
//            common.waitUntilElementToBeVisible(plusIcon);
//
//            common.jsClick(plusIcon);
//
//            common.pause(10);
//
//            Actions act = new Actions(driver);
//
//            act.moveToElement(partnerRoleButton).perform();
//
//            common.pause(10);
//
//            common.waitForElementToBeClickable(driver, libFilterSearch, 20);
//
//            common.type(libFilterSearch, searchText);
//
//            common.pause(15);
//
//            common.findElementBy(libFirstElementCheckBox,"Click to check the box").click();
//
//            common.pause(15);
//
//            common.findElementBy(libSearchRemoveButtonPartner, "Clearing the field").click();
//
//            common.pause(10);
//
//            assignedRoles = getCheckedText();
//
//            common.pause(10);
//
//            common.jsClick(checkboxApplyButton);
//
//            common.pause(15);
//
//            bannerText = getBannerText("assignedRole",true);
//
//            common.pause(15);
//
//            common.waitUntilElementToBeVisible(cdkLayout);
//
//            common.findElementBy(cdkLayout, "Click on outside of div").click();
//
//        } else {
//
//            List<WebElement> hiddenUiElements = driver.findElements(By.xpath("(//*[@role='table' and @prosmultisort='']//tr)[2]//td[6]//div//div//lib-text-line"));
//
//            if (hiddenUiElements.size() > 0){
//                WebElement hiddenUiElement = driver.findElement(By.xpath("(//*[@role='table' and @prosmultisort='']//tr)[2]//td[6]//div//div//lib-text-line"));
//                common.waitForElementToBeClickable(driver,hiddenUiElement,30);
//                hiddenUiElement.click();
//            }
//
//            common.pause(15);
//
//            common.waitUntilElementToBeVisible(libChipReviewerRemoveButton);
//
//            common.findElementBy(libChipReviewerRemoveButton, "Clicking to remove the review options").click();
//
//            common.waitUntilElementToBeVisible(cdkLayout);
//
//            common.findElementBy(cdkLayout, "Click on outside of div").click();
//
//            common.pause(15);
//
//            bannerText = getBannerText("assignedRole",true);
//
//            bannerText.forEach(System.out::println);
//
//            common.pause(15);
//
//            common.waitUntilElementToBeVisible(cdkLayout);
//
//            common.findElementBy(cdkLayout, "Click on outside of div").click();
//
//            common.pause(15);
//
//            common.waitUntilElementToBeVisible(plusIcon);
//
//            common.findElementBy(plusIcon, "Click on plus icon to open").click();
//
//            common.pause(15);
//
//            Actions act = new Actions(driver);
//
//            act.moveToElement(partnerRoleButton).perform();
//
//            common.pause(15);
//
//            assignedRoles = getCheckedText();
//
//            common.pause(15);
//
//            common.jsClick(checkboxApplyButton);
//        }
//
//        Set<String> assignedRolesLower = getToLowerCaseSet(assignedRoles);
//
//        Set<String> bannerTextLower = getToLowerCaseSet(bannerText);
//
//        boolean isRolesEqual = assignedRolesLower.equals(bannerTextLower);

//        common.findElementBy(inviteMemberSearch, "Clearing the field").clear();

//        softAssert.assertTrue(isRolesEqual, "All roles are equal");

    }

    public void verify_The_Record_Number_And_Dataset_Assign_Working(SoftAssert softAssert) {

        common.log("verify_The_Record_Number_And_Dataset_Assign_Working");

        common.waitUntilElementToBeVisible(partnerButton);

        common.findElementBy(partnerButton, "Click on partner page").click();

        common.pause(5);

        String user = "auto_813_testing_379@yopmail.com";

        common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(user);

        common.pause(5);

        String dataset_material_master = "Material master";

        String equipment_material_master = "Equipment Master";

        String recordNo;

        String datasetName = driver.findElement(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[7]")).getText();

        boolean isMaterialMaster = datasetName.toLowerCase().contains(dataset_material_master.toLowerCase());

        common.waitUntilElementToBeVisible(plusIcon);

        common.findElementBy(plusIcon, "Click on plus icon to open").click();

        common.pause(5);

        common.findElementBy(assignDataSetRecord, "Click assign record button").click();

        common.pause(10);

        common.findElementBy(datasetInput, "Click on the input button").click();

        common.pause(10);

        String assigned_Dataset_Record;

        if (isMaterialMaster) {

            recordNo = "FUSE777";

            common.pause(10);

            common.waitUntilElementToBeVisible(datasetInput);

            common.type(datasetInput, equipment_material_master);

            common.pause(10);

            common.findElementBy(datasetInput, "Sending the dataset name").sendKeys(Keys.DOWN, Keys.RETURN);

            common.pause(15);

            common.waitUntilElementToBeVisible(recordInput);

            common.type(recordInput, recordNo);

            common.pause(20);

            common.findElementBy(recordInput, "Sending the record name").sendKeys(Keys.DOWN, Keys.RETURN);

            common.pause(20);

            common.waitUntilElementToBeVisible(applyButtonPartner);

            common.findElementBy(applyButtonPartner, "Click on apply button").click();

            common.pause(10);

            assigned_Dataset_Record = equipment_material_master + " - " + recordNo;

        } else {
            recordNo = "FUSE1415";

            common.waitUntilElementToBeVisible(datasetInput);

            common.type(datasetInput, dataset_material_master);

            common.pause(20);

            common.findElementBy(datasetInput, "Sending the dataset name").sendKeys(Keys.DOWN, Keys.RETURN);

            common.pause(15);

            common.waitUntilElementToBeVisible(recordInput);

            common.type(recordInput, recordNo);

            common.pause(20);

            common.findElementBy(recordInput, "Sending the record name").sendKeys(Keys.DOWN, Keys.RETURN);

            common.pause(20);

            common.waitUntilElementToBeVisible(applyButtonPartner);

            common.findElementBy(applyButtonPartner, "Click on apply button").click();

            common.pause(20);

            assigned_Dataset_Record = dataset_material_master + " - " + recordNo;
        }

        common.refreshPage();

        common.waitUntilElementToBeVisible(teamsTab);

        common.findElementBy(partnerButton, "Click on partner button").click();

        common.pause(20);

        common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(user);

        common.pause(10);

        String uiUpdatedDataset_And_Record = driver.findElement(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[7]")).getText();

        softAssert.assertEquals(uiUpdatedDataset_And_Record.toLowerCase(), assigned_Dataset_Record.toLowerCase(), "Both dataset are equal");

        common.waitUntilElementToBeVisible(clearingEmailField);

        common.pause(10);

        common.waitForElementToBeClickable(driver, clearingEmailField, 30);

        common.findElementBy(clearingEmailField, "Clearing the input field").click();

        common.pause(5);
    }

    public void invite_Member_Single_User(SoftAssert softAssert, IObjectService objectService) throws Exception {

        common.log("Inviting the single user");

        Random random = new Random();

        List<String> emails = new ArrayList<>();

        common.findElementBy(inviteButton, "Click on invite button").click();

        common.pause(10);

        common.waitUntilElementToBeVisible(inviteEmailInput);

        common.findElementBy(inviteEmailInput, "clearing the input field").clear();

        int smallRandomValue = random.nextInt(1000);

        int bigRandomValue = random.nextInt(1000);

        String email = "auto_" + smallRandomValue + "_testing_" + bigRandomValue + "@yopmail.com";

        emails.add(email);

        common.findElementBy(inviteEmailInput, "Sending email to invite member").sendKeys(email);

        common.pause(10);

        List<String> rolesOption = new ArrayList<>();

        List<String> roles = Arrays.asList("Reviewer", "Initiator", "Approver");
        rolesOption.addAll(roles);

        common.waitUntilElementToBeVisible(partnerRoleSearchBtn);

        AtomicInteger count = new AtomicInteger();
        rolesOption.forEach(role -> {
            common.log("Selecting the role");

            count.incrementAndGet();

            if (count.get() == 1) {
                common.waitUntilElementToBeVisible(partnerRoleSearchBtn);
                common.type(partnerRoleSearchBtn, role);

            } else {
                common.waitUntilElementToBeVisible(searchBoxCombo);
                common.type(searchBoxCombo, role);
            }

            common.findElementBy(partnerRoleCheckBox, "Click on the checkbox").click();

            common.pause(10);

        });

        common.pause(5);

        common.findElementBy(arrowDownIcon, "Click on arrow button").click();

        common.waitUntilElementToBeVisible(invitationDataTab);

        common.waitForElementToBeClickable(driver, invitationButton, 20);

        common.findElementBy(invitationButton, "Click on invitation button").click();

        common.pause(20);

        common.refreshPage();

        common.waitUntilElementToBeVisible(teamsTab);

        revoke_Functionality_Test(softAssert, emails, objectService, InviteUser.TEAM_TAB);

        common.endTime("Inviting single member done");
    }

    public void invite_Member_Multiple_User(SoftAssert softAssert, IObjectService objectService) throws Exception {

        common.log("Inviting the multiple user");

        objectService.loginPage().admin_User_SignIn();

        verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);

        Random random = new Random();

        List<String> emails = new ArrayList<>();

        common.pause(5);

        common.findElementBy(inviteButton, "Click on invite button").click();

        common.pause(10);

        common.waitUntilElementToBeVisible(inviteEmailInput);

        int multipleEmail = random.nextInt(6) + 2;

        for (int i = 0; i < multipleEmail; i++) {

            common.findElementBy(inviteEmailInput, "clearing the input field").clear();

            int smallRandomValue = random.nextInt(1000);

            int bigRandomValue = random.nextInt(1000);

            String email = "auto_" + smallRandomValue + "_testing_" + bigRandomValue + "@yopmail.com";

            emails.add(email);

            common.pause(20);

            common.log("Inviting member to platform");

            common.findElementBy(inviteEmailInput, "Sending email to invite member").sendKeys(email);

            common.pause(10);

            List<String> rolesOption = new ArrayList<>();

            List<String> roles = Arrays.asList("Reviewer", "Initiator", "Approver");
            rolesOption.addAll(roles);

            common.waitUntilElementToBeVisible(partnerRoleSearchBtn);

            AtomicInteger count = new AtomicInteger();
            rolesOption.forEach(role -> {
                common.log("Selecting the role");

                count.incrementAndGet();

                if (count.get() == 1) {
                    common.waitUntilElementToBeVisible(partnerRoleSearchBtn);
                    common.type(partnerRoleSearchBtn, role);

                } else {
                    common.waitUntilElementToBeVisible(searchBoxCombo);
                    common.type(searchBoxCombo, role);
                }

                common.pause(20);

                common.findElementBy(partnerRoleCheckBox, "Click on the checkbox").click();

            });

            common.pause(10);

            common.findElementBy(arrowDownIcon, "Click on arrow button").click();

            common.pause(20);
        }

        common.waitUntilElementToBeVisible(invitationButton);

        common.findElementBy(invitationButton, "Click on invitation button").click();

        common.pause(10);

        signOut(true);

        common.refreshPage();

        common.pause(20);

        checkInvited(softAssert, emails, objectService, InviteUser.TEAM_TAB, 0);

        common.endTime("Inviting multiple member done");
    }

    public void invite_Partner_Single_User(SoftAssert softAssert, IObjectService objectService) throws Exception {

        Random random = new Random();

        objectService.loginPage().admin_User_SignIn();

        verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);

        List<String> emails = new ArrayList<>();

        common.pause(10);

        common.waitUntilElementToBeVisible(partnerButton);

        common.findElementBy(partnerButton, "Click on partner page").click();

        common.pause(10);

        common.findElementBy(inviteButton, "Click on invite button").click();

        common.pause(10);

        common.waitUntilElementToBeVisible(inviteEmailInput);

        common.findElementBy(inviteEmailInput, "clearing the input field").clear();

        int smallRandomValue = random.nextInt(1000);

        int bigRandomValue = random.nextInt(1000);

        String email = "auto_" + smallRandomValue + "_testing_" + bigRandomValue + "@yopmail.com";

        emails.add(email);

        common.log("Inviting member to platform");

        common.findElementBy(inviteEmailInput, "Sending email to invite member").sendKeys(email);

        List<String> rolesOption = new ArrayList<>();

        List<String> roles = Arrays.asList("Reviewer");
        rolesOption.addAll(roles);

        common.waitUntilElementToBeVisible(partnerRoleSearchBtn);

        AtomicInteger count = new AtomicInteger();
        rolesOption.forEach(role -> {
            common.log("Selecting the role");

            count.incrementAndGet();

            if (count.get() == 1) {
                common.waitUntilElementToBeVisible(partnerRoleSearchBtn);
                common.type(partnerRoleSearchBtn, role);

            } else {
                common.waitUntilElementToBeVisible(searchBoxCombo);
                common.type(searchBoxCombo, role);
            }

            common.pause(10);

            common.findElementBy(partnerRoleCheckBox, "Click on the checkbox").click();

            common.pause(20);


        });

        common.pause(10);

        String dataset = "Material Master";

        common.waitUntilElementToBeVisible(partnerDatasetSearchBtn);

        common.type(partnerDatasetSearchBtn, dataset);

        common.pause(20);

        common.findElement(partnerDatasetSearchBtn).sendKeys(Keys.DOWN, Keys.RETURN);

        common.log("Selected the dataset from the list");

        common.pause(20);

        String recordNo = "FUSE1415";

        common.waitUntilElementToBeVisible(partnerRecordSearch);

        common.type(partnerRecordSearch, recordNo);

        common.pause(20);

        common.findElement(partnerRecordSearch).sendKeys(Keys.DOWN, Keys.RETURN);

        common.log("Selected the record from the list");

        common.pause(20);

        common.findElementBy(arrowDownIcon, "Click on arrow button").click();

        common.pause(10);

        common.findElementBy(invitationButton, "Click on invitation button").click();

        common.pause(10);

        common.refreshPage();

        common.pause(20);

        signOut(true);

        checkDatasetAssigned(softAssert, emails);

        common.endTime("Inviting single partner done");
    }

    public void invite_Partner_Multiple_User(SoftAssert softAssert, IObjectService objectService) throws Exception {

        common.log("Inviting the multiple partner");

        objectService.loginPage().admin_User_SignIn();

        verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);

        List<String> emails = new ArrayList<>();

        Random random = new Random();

        common.pause(10);

        common.findElementBy(inviteButton, "Click on invite button").click();

        common.pause(10);

        common.waitUntilElementToBeVisible(partnerButton);

        common.findElementBy(partnerButton, "Click on partner page").click();

        common.waitUntilElementToBeVisible(inviteEmailInput);

        int multipleEmail = random.nextInt(2) + 1;

        for (int i = 0; i < multipleEmail; i++) {

            common.waitUntilElementToBeVisible(inviteEmailInput);

            common.findElementBy(inviteEmailInput, "clearing the input field").clear();

            int smallRandomValue = random.nextInt(1000);

            int bigRandomValue = random.nextInt(1000);

            String email = "auto_" + smallRandomValue + "_testing_" + bigRandomValue + "@yopmail.com";

            emails.add(email);

            common.findElementBy(inviteEmailInput, "Sending email to invite member").sendKeys(email);

            common.pause(10);

            List<String> rolesOption = new ArrayList<>();

            List<String> roles = Arrays.asList("Initiator", "Reviewer", "Approver");
            rolesOption.addAll(roles);

            common.waitUntilElementToBeVisible(partnerRoleSearchBtn);

            AtomicInteger count = new AtomicInteger();
            rolesOption.forEach(role -> {
                common.log("Selecting the role");

                count.incrementAndGet();

                if (count.get() == 1) {
                    common.waitUntilElementToBeVisible(partnerRoleSearchBtn);
                    common.type(partnerRoleSearchBtn, role);

                } else {
                    common.waitUntilElementToBeVisible(searchBoxCombo);
                    common.type(searchBoxCombo, role);
                }

                common.pause(10);

                common.findElementBy(partnerRoleCheckBox, "Click on the checkbox").click();


            });

            String dataset = "Material Master";

            common.waitUntilElementToBeVisible(partnerDatasetSearchBtn);

            common.type(partnerDatasetSearchBtn, dataset);

            common.pause(10);

            common.findElement(partnerDatasetSearchBtn).sendKeys(Keys.DOWN, Keys.RETURN);

            common.log("Selected the dataset from the list");

            common.pause(10);

            String recordNo = "FUSE1415";

            common.waitUntilElementToBeVisible(partnerRecordSearch);

            common.type(partnerRecordSearch, recordNo);

            common.pause(20);

            common.findElement(partnerRecordSearch).sendKeys(Keys.DOWN, Keys.RETURN);

            common.log("Selected the record from the list");

            common.pause(10);

            common.findElementBy(arrowDownIcon, "Click on arrow button").click();

            common.pause(20);
        }

        common.findElementBy(invitationButton, "Click on invitation button").click();

        common.pause(10);

        signOut(true);

        common.refreshPage();

        checkInvited(softAssert, emails, objectService, InviteUser.PARTNER_TAB, 0);

        common.endTime("Inviting mingle partner done");
    }

    public void invite_Partner_Multiple_User_Bulk(SoftAssert softAssert, IObjectService objectService) throws Exception {

        common.log("Inviting the multiple partner in bulk");

        objectService.loginPage().admin_User_SignIn();

        verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);

        common.pause(20);

        List<String> emails = new ArrayList<>();

        Random random = new Random();

        common.waitUntilElementToBeVisible(partnerButton);

        common.findElementBy(partnerButton, "Click on partner page").click();

        common.pause(10);

        common.findElementBy(inviteButton, "Click on invite button").click();

        common.pause(20);

        common.waitUntilElementToBeVisible(bulkUserInviteIcon);

        common.findElementBy(bulkUserInviteIcon, "Click on bulk invite partner icon").click();

        common.pause(20);

        common.waitUntilElementToBeVisible(bulkInviteEmailInput);

        int multipleEmail = random.nextInt(8) + 4;

        for (int i = 0; i < multipleEmail; i++) {

            int smallRandomValue = random.nextInt(1000);

            int bigRandomValue = random.nextInt(1000);

            String email = "auto_" + smallRandomValue + "_testing_" + bigRandomValue + "@yopmail.com";

            emails.add(email);

            common.findElementBy(bulkInviteEmailInput, "Sending email to invite member").sendKeys(email, Keys.ENTER);

            common.pause(20);

        }

        List<String> rolesOption = new ArrayList<>();

        List<String> roles = Arrays.asList("Reviewer", "Initiator", "Approver");
        rolesOption.addAll(roles);

        common.waitUntilElementToBeVisible(partnerBulkRoleSearchBtn);

        rolesOption.forEach(role -> {
            common.log("Selecting the role");

            common.waitUntilElementToBeVisible(partnerBulkRoleSearchBtn);

            common.fieldClear(partnerBulkRoleSearchBtn, "Clearing the filed before searching");

            common.type(partnerBulkRoleSearchBtn, role);

            common.pause(10);

            common.findElementBy(partnerRoleCheckBox, "Click on the checkbox").click();

            common.pause(20);

        });

        String dataset = "Material Master";

        common.waitUntilElementToBeVisible(partnerBulkDatasetSearchBtn);

        common.type(partnerBulkDatasetSearchBtn, dataset);

        common.pause(20);

        common.findElement(partnerBulkDatasetSearchBtn).sendKeys(Keys.DOWN, Keys.RETURN);

        common.log("Selected the dataset from the list");

        common.pause(20);

        String recordNo = "FUSE1415";

        common.waitUntilElementToBeVisible(partnerBulkRecordSearch);

        common.type(partnerBulkRecordSearch, recordNo);

        common.log("Selected the record from the list");

        common.pause(10);

        common.findElement(partnerBulkRecordSearch).sendKeys(Keys.DOWN, Keys.RETURN);

        common.pause(20);

        common.findElementBy(invitationButton, "Click on invitation button").click();

        common.pause(20);

        signOut(true);

        common.refreshPage();

        checkInvited(softAssert, emails, objectService, InviteUser.PARTNER_TAB, 0);

        common.endTime("Inviting multiple partner in bulk done");
    }

    private void checkInvited(SoftAssert softAssert, List<String> email, IObjectService objectService, InviteUser tabType, int index) throws Exception {

        common.log("Checking the yopmail to confirm");

        common.pause(10);

        String srcLink = getInvitationLink(email, index);

        driver.switchTo().newWindow(WindowType.TAB);

        List<String> tab = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tab.get(1));

        driver.get(srcLink);

        set_Password_New_User(softAssert, true);

        driver.switchTo().window(tab.get(0));

        common.pause(5);

        objectService.loginPage().admin_User_SignIn();

        deactivate_Functionality_Test(softAssert, email, tab, objectService, tabType, index);

        common.pause(5);
    }

    public void checkDatasetAssigned(SoftAssert softAssert, List<String> email) {

        common.log("checking the dataset assigned or not to user");

        String srcLink = getInvitationLink(email, 0);

        driver.switchTo().newWindow(WindowType.TAB);

        List<String> tab = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tab.get(1));

        driver.get(srcLink);

        set_Password_New_User(softAssert, false);

        common.waitUntilElementToBeVisible(taskInbox);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);

        common.type(searchBoxInboxMenu, "FUSE1415");

        common.pause(10);

        softAssert.assertEquals("FUSE1415", common.findElementBy(firstRecordInbox, "searched record is visible").getText());

        common.pause(10);

        driver.close();

        driver.switchTo().window(tab.get(0));

    }

    public void deactivate_Functionality_Test(SoftAssert softAssert, List<String> emails, List<String> tabs, IObjectService objectService, InviteUser tab, int index) throws Exception {

        String password = "Welcome@123";

        verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);

        common.pause(10);

        if (tab == InviteUser.PARTNER_TAB) {
            common.waitUntilElementToBeVisible(partnerButton);

            common.findElementBy(partnerButton, "Click on partner page").click();
        }

        common.waitUntilElementToBeVisible(inviteMemberSearch);

        common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(emails.get(index));

        common.waitUntilElementToBeVisible(teamsTab);

        common.pause(10);

        WebElement ellipseIcon = driver.findElement(By.xpath("//td[2]//button"));

        common.pause(10);

        common.waitUntilElementToBeVisible(ellipseIcon);

        common.findElementBy(ellipseIcon, "Click on ellipse Icon").click();

        common.pause(10);

        common.waitUntilElementToBeVisible(deactivateButton);

        common.findElementBy(deactivateButton, "Click on deactivate button").click();

        common.pause(10);

        common.findElementBy(confirmBtn, "Click on confirmation button").click();

        common.pause(10);

        UserCredential userCredential = new UserCredential();

        userCredential.setUsername(emails.get(index));

        userCredential.setPassword(password);

        common.pause(10);

        signOut(true);

        driver.switchTo().window(tabs.get(1));

        objectService.loginPage().userLoginProcessV2(softAssert, userCredential);

        common.pause(10);

    }

    public void revoke_Functionality_Test(SoftAssert softAssert, List<String> emails, IObjectService objectService, InviteUser tab) throws Exception {

        common.log("Running revoke functionality");

        revoke_And_Resend(emails, true);

        common.pause(5);

        String srcLink = getInvitationLink(emails, 0);

        driver.switchTo().newWindow(WindowType.TAB);

        List<String> windowHandles = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(windowHandles.get(1));

        driver.get(srcLink);

        common.pause(10);

        common.waitUntilElementToBeVisible(invalidUserRevoked);

        String userStatus = common.findElement(invalidUserRevoked).getText();

        if (common.waitUntilElementToBeVisible(invalidUserRevoked).isDisplayed()) {
            System.out.println("User Revoked Successfully");
        }

        softAssert.assertEquals(userStatus, "Specified user status is not valid");

        driver.switchTo().window(windowHandles.get(0));

        resendInviteLink(softAssert, emails, objectService, tab, windowHandles);

        common.pause(10);

    }

    private void resendInviteLink(SoftAssert softAssert, List<String> emails, IObjectService objectService, InviteUser tab, List<String> windowHandles) throws Exception {

        common.log("Verifying Resend Invite partner");

        objectService.loginPage().admin_User_SignIn();

        verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);

        common.pause(10);

        if (tab == InviteUser.PARTNER_TAB) {
            common.waitUntilElementToBeVisible(partnerButton);

            common.findElementBy(partnerButton, "Click on partner page").click();

            common.waitUntilElementToBeVisible(teamsTab);
        }

        revoke_And_Resend(emails, false);

        common.pause(5);

        String srcLink = getInvitationLink(emails, 0);

        driver.switchTo().newWindow(WindowType.TAB);

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tabs.get(2));

        driver.get(srcLink);

        common.pause(5);

        set_Password_New_User(softAssert, true);

        common.pause(10);

        // Iterate through each window handle and close the window
        for (int i = 1; i < tabs.size(); i++) {
            driver.switchTo().window(tabs.get(i));
            driver.close();
        }

        driver.switchTo().window(tabs.get(0));

    }

    private void revoke_And_Resend(List<String> emails, boolean isRevoked) {

        if (isRevoked) {
            common.log("Clicking revoked button");
        } else {
            common.log("Click on resend button");
        }

        common.waitUntilElementToBeVisible(inviteMemberSearch);

        common.findElementBy(inviteMemberSearch, "Searching the invited member").sendKeys(emails.get(0));

        common.pause(10);

        common.waitUntilElementToBeVisible(ellipsisIconInviteUser);

        common.findElementBy(ellipsisIconInviteUser, "Click on ellipsis icon").click();

        common.pause(10);

        if (isRevoked) {
            common.findElementBy(revokeButton, "Click on the revoke button").click();
        } else {
            common.findElementBy(resendInvitation, "Click on the revoke button").click();
        }

        common.pause(10);

        common.findElementBy(confirmBtn, "Click on confirmation button").click();

        common.pause(5);

        signOut(true);

        common.refreshPage();

    }

    private void set_Password_New_User(SoftAssert softAssert, boolean isDeactivate) {

        common.log("Setting password for new user");

        common.pause(5);

        common.waitUntilElementToBeVisible(passwordButton);

        common.findElementBy(passwordButton, "Sending password for the password field").sendKeys("Welcome@123");

        common.pause(5);

        common.waitUntilElementToBeVisible(verifyPassword);

        common.findElementBy(verifyPassword, "Sending password for the verify password field").sendKeys("Welcome@123");

        common.pause(5);

        common.findElementBy(setPasswordAndLoginBtn, "Click to set the password.").click();

        common.pause(5);

        common.waitUntilElementToBeVisible(homeTab);

        softAssert.assertTrue(common.isElementDisplayed(homeTab), "User invited");

        if (isDeactivate) {
            signOut(false);
        }

    }

    public void signOut(Boolean teamsSection) {
        common.log("Signing out");

        if (teamsSection) {
            common.waitUntilElementToBeVisible(crossIconS);
            common.jsClick(crossIconS);
            common.log("Click to cross icon to close the page");
        }

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.jsClick(homeTab);
        common.pause(5);

        common.log("Click on Profile icon");
        common.waitUntilElementToBeVisible(profileIcon);
        common.jsClick(profileIcon);

        common.waitUntilElementToBeVisible(signOut);
        common.findElementBy(signOut, "Click on Sign out").click();
        common.pause(10);
        common.endTime("Signout completed");
    }

    private Set<String> getToLowerCaseSet(Set<String> originalHashSet) {
        HashSet<String> lowercaseHashSet = new HashSet<>();

        Iterator<String> iterator = originalHashSet.iterator();
        while (iterator.hasNext()) {
            String originalElement = iterator.next();
            String lowercaseElement = originalElement.toLowerCase();
            lowercaseHashSet.add(lowercaseElement);
        }
        return lowercaseHashSet;
    }

    private String getInvitationLink(List<String> email, int index) {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--headless");

        WebDriver driver1 = new ChromeDriver(options);

        common.pause(5);

        driver1.navigate().to("https://yopmail.com"); //2tab

        String srcLink = "";

        try {
            common.pause(10);

            if (driver1.findElement(By.xpath("//*[@id='clearbut']")).isDisplayed()) {
                driver1.findElement(By.xpath("//*[@id='clearbut']")).click();
            }

            WebElement emailInput = driver1.findElement(By.xpath("//input[@id='login']"));

            common.pause(10);

            common.waitForElementToBeClickable(driver1, emailInput, 30);

            emailInput.sendKeys(email.get(index));

            driver1.findElement(By.xpath("//div[@id='refreshbut']")).click();

            common.pause(10);

            boolean isMailVisible = false;

            for (int i = 0; i < 2; i++) {
                try {
                    isMailVisible = driver1.findElement(By.xpath("//div[@id='messagectn']")).isDisplayed();
                } catch (Exception e) {
                    common.log("Mail not received yet");
                }

                if (isMailVisible) {
                    driver1.findElement(By.xpath("//button[@id='refresh']")).click();
                    common.pause(10);
                    common.log("Refresh inbox to view latest email");
                } else {
                    break;
                }
                common.pause(10);
            }

            driver1.switchTo().frame("ifmail");

            common.pause(10);

            srcLink = driver1.findElement(By.xpath("//*[normalize-space()='Join']//td//a")).getAttribute("href");

            System.out.println("SRC Link " + srcLink);

        } catch (Exception e) {
            makeScreenshot(driver1, "Error_While_Clicking_Join_Button");
        }

        driver1.quit();

        return srcLink;
    }

    private Set<String> getRoleList() {
        Set<String> assignedRoles = new HashSet<>();
        List<WebElement> roleOptions = driver.findElements(By.xpath("//lib-filter-option//span[contains(text(),'(Assigned)')]//..//span[contains(@class,'main-text')]"));

        roleOptions.forEach(role -> {
            assignedRoles.add(role.getText());
        });

        common.pause(5);

        driver.findElement(By.xpath("//div[@class='cdk-overlay-backdrop cdk-overlay-transparent-backdrop cdk-overlay-backdrop-showing']")).click();

        return assignedRoles;
    }

    private void status_Or_Role_FilterCheck(SoftAssert softAssert, String key, InviteUser type, InviteUser tab) {

        Set<String> bannerText = new HashSet<>();

        List<WebElement> options = new ArrayList<>();

        common.waitUntilElementToBeVisible(teamsTab);

        common.waitUntilElementToBeVisible(paginationValue);
        String paginationStrBeforeFilter = common.findElement(paginationValue).getText();
        common.log("Pagination value before applying Status filter : " + paginationStrBeforeFilter);

        if (tab == InviteUser.PARTNER_TAB) {
            common.pause(10);
            common.waitUntilElementToBeVisible(partnerButton);

            common.findElementBy(partnerButton, "Click on partner page").click();
            common.jsClick(partnerButton);
            common.pause(10);
        }

        if (Objects.equals(key, "status")) {
            common.pause(5);
            common.waitUntilElementToBeVisible(inviteMemberStatusFilter);
            common.waitForElementToBeClickable(driver, inviteMemberStatusFilter, 20);
            common.findElementBy(inviteMemberStatusFilter, "Click on Status Filter").click();
        } else if (Objects.equals(key, "role")) {
            common.pause(5);
            common.waitUntilElementToBeVisible(inviteMemberRoleFilter);
            common.waitForElementToBeClickable(driver, inviteMemberRoleFilter, 20);
            common.findElementBy(inviteMemberRoleFilter, "Click on Role Filter").click();
        }

        if (Objects.equals(key, "status")) {
            options = driver.findElements(By.xpath("//div[@class='options']//lib-filter-option"));

            softAssert.assertTrue(options.size() > 0, "Dropdown list of status is visible");
        } else if (Objects.equals(key, "role")) {
            options = driver.findElements(By.xpath("//div[@class='options']//lib-filter-option"));

            softAssert.assertTrue(options.size() > 0, "Dropdown list of role is visible");
        }

        Set<Integer> randomNumbers = common.getUniqueRandomNumber(options, type);
        checkSelectedBox(randomNumbers, type);
        common.pause(10);
        Set<String> checkedText = getCheckedText();
        common.log("Printing checkedText");
        checkedText.forEach(System.out::println);
        common.log("Printing checkedText end");
        common.pause(5);
        common.findElementBy(filterApplyButton, "Click on apply").click();

        if (common.isElementDisplayed(paginationValue)) {
            common.waitUntilElementToBeVisible(paginationValue);
            String paginationStrAfterFilter = common.findElement(paginationValue).getText();
            common.log("Pagination value after applying Status filter : " + paginationStrAfterFilter);

            common.assertTwoValuesAreNotEqual(paginationStrBeforeFilter, paginationStrAfterFilter);
            common.log("Verified Pagination value without filter and with filter are different");
        }

        boolean isLibEmptyDisplayed = false;
        try {
            isLibEmptyDisplayed = driver.findElement(By.xpath("//*[text()='Your search did not return any results, try modifying your search']")).isDisplayed();
        } catch (Exception e) {
            common.log("Data found");
        }
        common.pause(10);
        if (isLibEmptyDisplayed) {
            common.waitUntilElementToBeVisible(libEmptyStateBaseText);
            common.pause(10);
            String libEmptyStateBaseTextMessage = common.findElementBy(libEmptyStateBaseText, "Message of empty state.").getText();
            softAssert.assertEquals(libEmptyStateBaseTextMessage, "Your search did not return any results, try modifying your search");
        } else {
            common.waitUntilElementToBeVisible(tableBody);
            if (tab == InviteUser.PARTNER_TAB) {
                bannerText = getBannerText(key, true);
            } else {
                bannerText = getBannerText(key, false);
            }
            common.log("Printing BannerText");
            bannerText.forEach(System.out::println);
            common.log("Printing BannerText end");
            Set<String> checkedTextLower = getToLowerCaseSet(checkedText);
            Set<String> bannerTextLower = getToLowerCaseSet(bannerText);
            boolean isTextEqual = false;
            for (String element : bannerTextLower) {
                if (checkedTextLower.contains(element)) {
                    isTextEqual = true;
                    break;
                }
            }
            softAssert.assertTrue(isTextEqual, "checked and assigned are same");
        }

        common.log("Unchecking the selected box");
        unCheckSelectedBox(randomNumbers, key, type);
        if (type == InviteUser.ALL_SELECT) {
            common.findElementBy(filterApplyButton, "Click on apply").click();
        }
        common.pause(10);
        common.endTime("Filter applied verification done");
    }

    private Set<String> getBannerText(String key, boolean isPartner) {
        common.waitUntilElementToBeVisible(teamsTab);
        List<WebElement> elements = new ArrayList<>();
        if (Objects.equals(key, "status")) {
            if (isPartner) {
                elements = driver.findElements(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[8]//lib-label"));
            } else {
                elements = driver.findElements(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[7]//lib-label"));
            }
        } else if (Objects.equals(key, "role")) {
            elements = driver.findElements(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[6]//lib-chip-label//lib-label"));
        } else if (Objects.equals(key, "assignedRole")) {
            List<WebElement> uiRole = new ArrayList<>();

            List<WebElement> hiddenUiRoles = new ArrayList<>();
            if (isPartner) {
                uiRole = driver.findElements(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[6]//lib-chip-label//lib-label//span"));

                List<WebElement> hiddenUiElements = driver.findElements(By.xpath("(//*[@role='table' and @prosmultisort='']//tr)[2]//td[6]//div//div//lib-text-line"));

                if (hiddenUiElements.size() > 0) {
                    WebElement hiddenUiElement = driver.findElement(By.xpath("(//*[@role='table' and @prosmultisort='']//tr)[2]//td[6]//div//div//lib-text-line"));
                    common.waitForElementToBeClickable(driver, hiddenUiElement, 30);
                    hiddenUiElement.click();

                    hiddenUiRoles = driver.findElements(By.xpath("//div[contains(@class,'mat-menu-content')]//mat-list-item"));
                }

            } else {
                uiRole = driver.findElements(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[6]//lib-chip-label//lib-label//span"));

                List<WebElement> hiddenUiElements = driver.findElements(By.xpath("(//*[@role='table' and @prosmultisort='']//tr//td[6]//div//div)[1]//lib-text-line"));

                System.out.println(hiddenUiElements.size());

                if (hiddenUiElements.size() > 0) {
                    driver.findElement(By.xpath("//*[@role='table' and @prosmultisort='']//tr//td[6]//lib-text-line//..")).click();

                    hiddenUiRoles = driver.findElements(By.xpath("//div[contains(@class,'mat-menu-content')]//mat-list-item"));
                }
            }
            elements.addAll(uiRole);
            elements.addAll(hiddenUiRoles);
        }
        Set<String> bannerText = new HashSet<>();
        elements.forEach(element -> {
            bannerText.add(element.getText());
        });
        return bannerText;
    }

    private Set<String> getCheckedText() {
        Set<String> status = new HashSet<>();

        List<WebElement> checkedElement = driver.findElements(By.xpath("//*[contains(@class,'mat-checkbox-checked')]//label"));

        for (WebElement element : checkedElement) {
            common.pause(3);
            status.add(element.getText());
        }
        return status;
    }

    private void checkSelectedBox(Set<Integer> randomNumbers, InviteUser type) {
        if (type == InviteUser.SINGLE_SELECT || type == InviteUser.MULTI_SELECT) {
            for (int randomNumber : randomNumbers) {
                try {
                    String xpath = String.format("//div[@class='options']//lib-filter-option[%d]//ancestor::mat-checkbox//span[@class='mat-checkbox-inner-container']//input", randomNumber);
                    WebElement element = driver.findElement(By.xpath(xpath));
                    common.waitForElementToBeClickable(driver, element, 30);
                    common.jsClick(element);
                    common.pause(5);
                } catch (StaleElementReferenceException ignored) {
                }
            }
        } else if (type == InviteUser.ALL_SELECT) {
            common.jsClick(allFilterButton);
            common.log("Click on All filter");
        }
        common.pause(5);
    }

    private void unCheckSelectedBox(Set<Integer> randomNumbers, String key, InviteUser type) {
        common.pause(5);
        common.findElementBy(
                Objects.equals(key, "status") ? inviteMemberStatusFilter : inviteMemberRoleFilter,
                Objects.equals(key, "status") ? "Click on Status Filter" : "Click on Role Filter"
        ).click();

        if (type == InviteUser.SINGLE_SELECT || type == InviteUser.MULTI_SELECT) {
            checkSelectedBox(randomNumbers, type);
            common.pause(5);
            common.findElementBy(filterApplyButton, "Click on apply").click();
        } else if (type == InviteUser.ALL_SELECT) {
            checkSelectedBox(randomNumbers, type);
        }
        common.pause(5);
    }

    public void invite_User_Bulk_Excel(SoftAssert softAssert, IObjectService objectService) throws Exception {

        common.log("Bulk user invite excel");

        objectService.loginPage().admin_User_SignIn();

        verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);

        Random random = new Random();

        List<String> emails = new ArrayList<>();

        String directoryPath = "downloads";

        String commandToDelete = "powershell.exe Remove-Item -Path \"" + directoryPath + "\\*TeamInviteTemplate*" + ".xlsx";

        Runtime.getRuntime().exec(commandToDelete);

        common.pause(10);

        common.jsClick(inviteButton);
        common.log("Click on invite button");

        common.pause(10);

        common.findElementBy(threeDotIcon, "Click on three dot").click();

        common.pause(10);

        common.findElementBy(downloadMassTemplate, "Click on download button").click();

        common.pause(5);

        common.findElementBy(teamInviteCrossIcon, "Closing teams tab").click();

        common.pause(5);

        common.findElementBy(inviteButton, "Click on invite button").click();

        common.pause(20);

        int multipleEmail = random.nextInt(15) + 10;

        Map<String, String> rolesIdAndText = new HashMap<>();

        rolesIdAndText = getAllRolesIdAndText();

        common.pause(20);

        List<String> roles = new ArrayList<>();

        roles = getAllRoles();

        roles.forEach(System.out::println);

        Map<String, List<String>> emailRole = new HashMap<>();

        common.pause(20);

        int rowIndex = 1;
        int rolesRowIndex = 0;


        for (int i = 1; i <= multipleEmail; i++) {

            int smallRandomValue = random.nextInt(1000);

            int bigRandomValue = random.nextInt(1000);

            String email = "automation_" + smallRandomValue + "_testing_" + bigRandomValue + "@yopmail.com";

            emails.add(email);

            common.pause(10);

            common.write_excel_file("Users", rowIndex, 0, emails.get(i - 1));

            common.write_excel_file("Users", rowIndex, 2, roles.get(0));


            if (i == 1) {
                // for Single User MultiRole
                common.log("Single User MultiRole");
                for (String role : roles) {
                    common.write_excel_file("Users", rowIndex, 0, emails.get(0));
                    common.write_excel_file("Users", rowIndex, 2, role);
                    emailRole.put(emails.get(0), roles);
                    rowIndex++;
                }
            } else if (i <= 5) {
                //for Single User Single Role

                common.write_excel_file("Users", rowIndex, 0, emails.get(i - 1));

                common.write_excel_file("Users", rowIndex, 2, roles.get(0));

                common.pause(10);

                emailRole.put(emails.get(i - 1), Collections.singletonList(roles.get(0)));

                rowIndex++;

            } else {
                common.write_excel_file("Users", rowIndex, 0, emails.get(i - 1));

                if (rolesRowIndex > 3) {
                    common.write_excel_file("Users", rowIndex, 2, roles.get(0));
                    emailRole.put(emails.get(i - 1), Collections.singletonList(roles.get(0)));
                } else {
                    common.write_excel_file("Users", rowIndex, 2, roles.get(rolesRowIndex));
                    System.out.println(rolesRowIndex);
                    emailRole.put(emails.get(i - 1), Collections.singletonList(roles.get(rolesRowIndex)));
                }

                rowIndex++;

                rolesRowIndex++;
            }
        }

        common.pause(20);

        uploadExcel();

        common.pause(20);

        common.refreshPage();

        common.pause(10);

        boolean uploadingButton = false;

        try {
            uploadingButton = driver.findElement(By.xpath("//lib-text-line//p[contains(text(),'Uploading')]")).isDisplayed();
        } catch (Exception e) {
            common.log("Upload button not visible");
        }

        if (uploadingButton) {
            uploadExcel();
            common.pause(20);
            common.refreshPage();
        }

        common.waitUntilElementToBeVisible(invitationDataTab);

        common.pause(20);

        common.findElementBy(invitationButton, "Click on invitation button").click();

        common.pause(20);

        common.refreshPage();

        common.pause(30);

        checkRolesAssigned(softAssert, emailRole, rolesIdAndText);

        signOut(true);

        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(emails.size());
            System.out.println(index);
            checkInvitedBulk(softAssert, emails, index);
            if (i == 1 || i == 3 || i == 4) {
                continue;
            }
            checkInvited(softAssert, emails, objectService, InviteUser.TEAM_TAB, index);
        }
    }

    private void checkInvitedBulk(SoftAssert softAssert, List<String> emailss, int index) {
        common.log("Checking the yopmail to confirm");

        common.pause(10);

        String srcLink = getInvitationLink(emailss, index);

        System.out.println(srcLink);

        softAssert.assertTrue(StringUtils.isNotEmpty(srcLink), "Invitation link found.");
    }

    private void uploadExcel() throws AWTException {
        common.log("Uploading excel");

        common.findElementBy(threeDotIcon, "Click on three dot").click();

        common.waitForElementToBeClickable(driver, uploadMassTemplate, 20);

        common.findElementBy(uploadMassTemplate, "Click on upload button").click();

        common.pause(20);

        StringSelection filePath = new StringSelection(new File("downloads//TeamInviteTemplate.xlsx").getAbsolutePath());

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);

        //Pressing the control + v.

        Robot robot = new Robot();

        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        common.pause(5);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        common.pause(30);
    }

    private void checkRolesAssigned(SoftAssert softAssert, Map<String, List<String>> emailRole, Map<String, String> rolesIdAndText) throws Exception {
        String email = "";

        List<String> roles = new ArrayList<>();

        for (Map.Entry<String, List<String>> entry : emailRole.entrySet()) {
            common.log("1st index Value");
            email = entry.getKey();
            roles = entry.getValue();
            checkAssignedRoleEqual(softAssert, email, roles, rolesIdAndText);
        }
    }

    public List<String> getAllRoles() throws IOException {
        List<String> roles = new ArrayList<>();
        for (int i = 1; i < 7; i++) {
            if (i == 3) {
                continue;
            }
            roles.add(common.read_excel_file("Role information", i, 0));
        }
        return roles;
    }

    public Map<String, String> getAllRolesIdAndText() throws IOException {
        Map<String, String> roles = new HashMap<>();
        String roleId = "";
        String roleText = "";
        for (int i = 1; i < 7; i++) {
            if (i == 3) {
                continue;
            }
            roleId = common.read_excel_file("Role information", i, 0);
            roleText = common.read_excel_file("Role information", i, 1);
            roles.put(roleId, roleText);
        }
        return roles;
    }

    public void checkAssignedRoleEqual(SoftAssert softAssert, String email, List<String> roles, Map<String, String> rolesIdAndText) throws Exception {

        Set<String> rolesText = new HashSet<>();

        roles.forEach(role -> {
            rolesText.add(rolesIdAndText.get(role));
        });

        common.findElementBy(inviteMemberSearch, "Searching invited user").sendKeys(email);

        common.pause(10);

        common.waitUntilElementToBeVisible(plusIcon);

        common.findElementBy(plusIcon, "Click on plus icon to open").click();

        common.pause(10);

        Set<String> uiRoles = getRoleList();

        common.pause(10);

        Actions actions = new Actions(driver);

        actions.moveByOffset(2, 2).perform();

        actions.click().perform();

        common.pause(10);

        Set<String> rolesTextLowerCase = getToLowerCaseSet(rolesText);

        Set<String> uiRolesLowerCase = getToLowerCaseSet(uiRoles);

        boolean isEqual = rolesTextLowerCase.equals(uiRolesLowerCase);

        softAssert.assertTrue(isEqual, "Both are equal");

        common.findElementBy(inviteMemberSearch, "Clearing the field").clear();

        common.pause(10);
        common.waitUntilElementToBeVisible(libSearchRemoveButton);
        common.findElementBy(libSearchRemoveButton, "Clicking on remove button").click();

        common.pause(20);
    }

    public String verifyInviteUserAndAddOtherRowAsWell(String strRandomEmail1, String strRandomEmail2) {
        common.log("Verify profile is visible");
        common.waitUntilElementToBeVisible(newButtonTeamPage);
        common.log("Click on New button");
        common.jsClick(newButtonTeamPage);

        common.log("Select User option");
        common.waitUntilElementToBeVisible(userOptionTeam);
        common.jsClick(userOptionTeam);
        common.pause(20);

        common.waitUntilElementToBeVisible(deleteRowUser);
        for(int deleteIcon =0; deleteIcon<=5;deleteIcon++)
        {
            if (common.isElementDisplayed(deleteRowUser)){
                common.jsClick(deleteRowUser);
                common.pause(2);
                if (common.isElementDisplayed(deleteYes)){
                    common.jsClick(deleteYes);
                }
            }
        }

        common.waitUntilElementToBeClickable(emailFieldUser);
        common.log("Enter email: "+strRandomEmail1+"@yopmail.com");
        emailFieldUser.sendKeys(strRandomEmail1+"@yopmail.com");

        common.log("Click on Role field");
        common.jsClick(roleFieldUser);
        common.waitUntilElementToBeVisible(reviewerOptionUserInvite);
        common.log("Select Reviewer option");
        common.jsClick(reviewerOptionUserInvite);

        common.log("Enter user id: "+strRandomEmail1);
        common.waitUntilElementToBeVisible(userIdFieldUser);
        userIdFieldUser.sendKeys(strRandomEmail1);

        common.log("Click on add row button");
        common.waitUntilElementToBeClickable(addRowIconUser);
        common.moveToElementAndClick(addRowIconUser);

        common.waitUntilElementToBeClickable(emailFieldUser);
        common.log("Enter second email: "+strRandomEmail2+"@yopmail.com");
        emailFieldUser.sendKeys(strRandomEmail2+"@yopmail.com");

        common.log("Click on Role field");
        common.jsClick(roleFieldUser);
        common.waitUntilElementToBeVisible(reviewerOptionUserInvite);
        common.log("Select Reviewer option");
        common.jsClick(reviewerOptionUserInvite);

        common.log("Enter user id: "+strRandomEmail2);
        common.waitUntilElementToBeVisible(userIdFieldUser);
        userIdFieldUser.sendKeys(strRandomEmail2);

        int sizeofXpath = totalEmailFieldsUser.size();
        common.assertTwoValuesAreEqualInt(sizeofXpath,2);
        common.log("verified second row added");

//        common.jsClick(deleteRowUser);
//        common.pause(5);
//        if (common.isElementDisplayed(deleteYes)){
//            common.jsClick(deleteYes);
//        }

        common.log("Click on Invite button");
        common.jsClick(inviteUserButton);

        common.waitUntilElementToBeVisible(successMessageToast);

        return strRandomEmail1;
    }

    public void searchAndReSendInvitation(String strUserEmail1,String strUserEmail2) {
        common.refreshPage();
        common.log("Verify search field");
        common.waitUntilElementToBeVisible(searchFieldUser);
        common.log("Search newly created 1st user: "+strUserEmail1);
        common.jsClick(searchFieldUser);
        common.type(searchFieldUser,strUserEmail1);
        common.pause(5);

        Assert.assertTrue(driver.findElement(By.xpath("//td[normalize-space()='"+strUserEmail1+"']")).isDisplayed());

        common.log("Search newly created 2nd user: "+strUserEmail2);
        common.jsClick(searchFieldUser);
        common.type(searchFieldUser,strUserEmail2);
        common.pause(5);
        Assert.assertTrue(driver.findElement(By.xpath("//td[normalize-space()='"+strUserEmail2+"']")).isDisplayed());

        common.waitUntilElementToBeVisible(firstEllipsisIconRowUser);
        common.log("Click on ellipsis icon");
        common.jsClick(firstEllipsisIconRowUser);

        common.assertTwoValuesAreEqual("Re-send invitation",common.findElement(resendInvitation).getText());
        common.log("Verified Re-send invitation option is visible in dropdown");

        common.assertTwoValuesAreEqual("Revoke invitation",common.findElement(revokeButton).getText());
        common.log("Verified Revoke invitation option is visible in dropdown");

        common.waitUntilElementToBeVisible(reSendInvitationOption);
        common.log("Click on Re-Send Invitation");
        common.jsClick(reSendInvitationOption);

        common.waitUntilElementToBeVisible(confirmReSendInvitationButton);
        common.log("Click on Re-Send Invitation");
        common.jsClick(confirmReSendInvitationButton);

        common.waitUntilElementToBeVisible(successMessageToast);
        common.jsClick(successMessageToast);
        common.log("Verify Success message: "+successMessageToast.getText());
        successMessageToast.getText().contains("User with the specified Email address has already been invited and is pending acceptance");

        common.waitUntilElementToBeVisible(searchFieldUser);
        common.fieldClear(searchFieldUser,strUserEmail2);
        common.log("Clear search field");
    }

    public void verifyThatUserIsAbleToFilterTheRecordsByUsingRoleFilter(){

        common.waitUntilElementToBeVisible(teamMemberRoleFilter);
        common.jsClick(teamMemberRoleFilter);
        common.log("Click on role filter");

        common.waitUntilElementToBeVisible(allCheckboxMemberRole);
        common.jsClick(allCheckboxMemberRole);
        common.log("Select All from the list");

        common.waitUntilElementToBeVisible(applyFilterButton);
        common.jsClick(applyFilterButton);
        common.log("Click on apply button");

        Assert.assertTrue(common.isElementDisplayed(allRoleLabels));
        common.log("Verified user records are visible as per the filter applied");

        List<WebElement> allElements = driver.findElements(By.xpath("//tbody//tr//td//lib-text-line"));
        String pageCount1 = common.findElement(paginationCountTeam).getText();
        int allSize = allElements.size();
        String finalCount1 = pageCount1.trim().substring(pageCount1.trim().lastIndexOf(" ") + 1);
        String allCount =  String.valueOf(allSize);
        common.assertTwoValuesAreEqual(finalCount1,allCount);
        common.log("Verified page count is updated as per the applied filter");

        common.waitUntilElementToBeVisible(teamMemberRoleFilter);
        common.jsClick(teamMemberRoleFilter);
        common.log("Again click on role filter");

        common.waitUntilElementToBeVisible(allCheckboxMemberRole);
        common.jsClick(allCheckboxMemberRole);
        common.log("Uncheck All checkbox");

        common.waitUntilElementToBeClickable(administratorRole);
        common.jsClick(administratorRole);
        common.log("Click on administrator role");

        common.waitUntilElementToBeVisible(applyFilterButton);
        common.jsClick(applyFilterButton);
        common.log("Click on apply button");

        common.pause(5);
        List<WebElement> adminElements = driver.findElements(By.xpath("//tbody//tr//td//lib-text-line//p[contains(text(),'Administrator')]"));
        String pageCount2 = common.findElement(paginationCountTeam).getText();
        int adminSize = adminElements.size();
        // Assert that all elements contain the text 'Administrator'
        for (WebElement element : adminElements) {
            String elementText = element.getText();
            common.log("Text visible >"+elementText);
            common.assertTwoValuesAreEqual("Administrator",elementText);
            common.log("Verified users visible as per the applied role");
        }

        common.waitUntilElementToBeVisible(paginationCountTeam);
        String finalCount2 = pageCount2.trim().substring(pageCount2.trim().lastIndexOf(" ") + 1);
        String adminCount =  String.valueOf(adminSize);
        common.assertTwoValuesAreEqual(finalCount2,adminCount);
        common.log("Verified page count is updated as per the applied filter");

        common.waitUntilElementToBeVisible(teamMemberRoleFilter);
        common.jsClick(teamMemberRoleFilter);
        common.log("Again click on role filter");

        common.waitUntilElementToBeClickable(administratorRole);
        common.jsClick(administratorRole);
        common.log("Uncheck administrator role");

        common.waitUntilElementToBeClickable(approverRole);
        common.jsClick(approverRole);
        common.log("Click on approver role");

        common.waitUntilElementToBeVisible(applyFilterButton);
        common.jsClick(applyFilterButton);
        common.log("Click on apply button");

        List<WebElement> approverElements = driver.findElements(By.xpath("//tbody//tr//td//lib-text-line//p[contains(text(),'Approver')]"));
        String pageCount3 = common.findElement(paginationCountTeam).getText();
        int approverSize = approverElements.size();
        // Assert that all elements contain the text 'Approver'
        for (WebElement element : approverElements) {
            String elementText = element.getText();
            common.log("Text visible >"+elementText);
            common.assertTwoValuesAreEqual("Approver", elementText);
            common.log("Verified user is visible as per the applied page");
        }

        common.waitUntilElementToBeVisible(paginationCountTeam);
        String finalCount3 = pageCount3.trim().substring(pageCount3.trim().lastIndexOf(" ") + 1);
        String approverCount =  String.valueOf(approverSize);
        common.assertTwoValuesAreEqual(finalCount3,approverCount);
        common.log("Verified page count is updated as per the applied filter");

        common.waitUntilElementToBeVisible(teamMemberRoleFilter);
        common.jsClick(teamMemberRoleFilter);
        common.log("Again click on role filter");

        common.waitUntilElementToBeClickable(approverRole);
        common.jsClick(approverRole);
        common.log("Uncheck approver role");

        common.waitUntilElementToBeClickable(initiatorRoleMember);
        common.jsClick(initiatorRoleMember);
        common.log("Click on initiator role");

        common.waitUntilElementToBeVisible(applyFilterButton);
        common.jsClick(applyFilterButton);
        common.log("Click on apply button");

        List<WebElement> initiatorElements = driver.findElements(By.xpath("//tbody//tr//td//lib-text-line//p[contains(text(),'Initiator')]"));
        String pageCount4 = common.findElement(paginationCountTeam).getText();
        int initiatorSize = initiatorElements.size();
        // Assert that all elements contain the text 'Initiator'
        for (WebElement element : initiatorElements) {
            String elementText = element.getText();
            common.log("Text visible >"+elementText);
            common.assertTwoValuesAreEqual("Initiator", elementText);
        }

        common.waitUntilElementToBeVisible(paginationCountTeam);
        String finalCount4 = pageCount4.trim().substring(pageCount4.trim().lastIndexOf(" ") + 1);
        String initiatorCount =  String.valueOf(initiatorSize);
        common.assertTwoValuesAreEqual(finalCount4,initiatorCount);
        common.log("Verified page count is updated as per the applied filter");

        common.waitUntilElementToBeVisible(teamMemberRoleFilter);
        common.jsClick(teamMemberRoleFilter);
        common.log("Again click on role filter");

        common.waitUntilElementToBeClickable(initiatorRoleMember);
        common.jsClick(initiatorRoleMember);
        common.log("Uncheck initiator role");

        common.waitUntilElementToBeClickable(reviewerRole);
        common.jsClick(reviewerRole);
        common.log("Click on reviewer role");

        common.waitUntilElementToBeVisible(applyFilterButton);
        common.jsClick(applyFilterButton);
        common.log("Click on apply button");

        List<WebElement> reviewerElements = driver.findElements(By.xpath("//tbody//tr//td//lib-text-line//p[contains(text(),'Reviewer')]"));
        String pageCount5 = common.findElement(paginationCountTeam).getText();
        int reviewSize = reviewerElements.size();
        // Assert that all elements contain the text 'Reviewer'
        for (WebElement element : reviewerElements) {
            String elementText = element.getText();
            common.log("Text visible >"+elementText);
            common.assertTwoValuesAreEqual("Reviewer", elementText);
        }

        common.waitUntilElementToBeVisible(paginationCountTeam);
        String finalCount5 = pageCount5.trim().substring(pageCount5.trim().lastIndexOf(" ") + 1);
        String reviewerCount =  String.valueOf(reviewSize);
        common.assertTwoValuesAreEqual(finalCount5,reviewerCount);
        common.log("Verified page count is updated as per the applied filter");

        common.waitUntilElementToBeVisible(searchFieldUser);
        common.jsClick(searchFieldUser);
        common.type(searchFieldUser,"autotest123@yopmail.com");
        common.log("Search for the user by email autotest123@yopmail.com");

        WebElement ellipsesIconXpath = driver.findElement(By.xpath("//td[normalize-space()='autotest123@yopmail.com']/preceding-sibling::td//div//mat-icon[@fonticon='fa-ellipsis-h']"));
        common.waitUntilElementToBeVisible(ellipsesIconXpath);
        common.jsClick(ellipsesIconXpath);
        common.log("Click on ellipses icon");

        common.waitUntilElementToBeVisible(userMenuButton1);
        // common.waitUntilElementToBeVisible(userMenuButton2);
        common.log("verified user able to click on ellipses icon");

        common.waitUntilElementToBeVisible(convertToPartner);
        common.log("Verified option is visible in dropdown");
    }

    public void verifySortingInTeamsTabWithUserIDFilter() {
        common.waitForLoad(driver);

        common.waitUntilElementToBeVisible(userIdFilterFirstRecord);

        String userIdFilterFirstRecordBeforeSorting = common.findElement(userIdFilterFirstRecord).getText();
        common.log("First row email in User ID filter without Sorting is: " +userIdFilterFirstRecordBeforeSorting);

        common.waitUntilElementToBeVisible(userIdFilterTeams);
        common.jsClick(userIdFilterTeams);
        common.log("Click on Sorting icon for User id filter Teams");

        common.waitUntilElementToBeVisible(userIdFilterFirstRecord);

        String userIdFilterFirstRecordAfterSorting = common.findElement(userIdFilterFirstRecord).getText();
        common.log("First row email in User ID filter with Sorting is: " +userIdFilterFirstRecordAfterSorting);

        common.assertTwoValuesAreNotEqual(userIdFilterFirstRecordBeforeSorting,userIdFilterFirstRecordAfterSorting);
        common.log("Verified Sorting working with User id filter for teams");

        common.jsClick(userIdFilterTeams);
        common.log("Click on Sorting icon again to Unsort for User id filter Teams");
    }
}