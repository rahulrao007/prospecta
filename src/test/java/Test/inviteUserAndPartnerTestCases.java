package Test;

import Utils.BasePage;
import Utils.Common;
import Utils.Enums.UserLoginRole;
import contracts.IObjectService;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;

public class inviteUserAndPartnerTestCases extends BasePage {

    /**Settings Page**/
    /**
     * Verify That Profile Dropdown Setting And Team Section Is Visible[QAA-TC-587/594/595]
     *
     * @throws InterruptedException
     * @throws IOException
     */
Common common = new Common(driver);
    @Test(groups = {"core-regression"},priority = 1)
    @Parameters({"env","TC_ID"})
    public void verifyThatProfileDropdownSettingAndTeamSectionIsVisible(String env,String TC_ID) throws Exception {
        log("Testcase: "+TC_ID);
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().inviteUserAndPartnersPage().verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);
        objectService().inviteUserAndPartnersPage().verifySortingInTeamsTabWithUserIDFilter();
        objectService().inviteUserAndPartnersPage().verify_That_Status_Filter_Is_Working_Invite_Member(softAssert);
        objectService().inviteUserAndPartnersPage().verify_That_Role_Filter_Is_Working_Invite_Member(softAssert);
        objectService().inviteUserAndPartnersPage().verify_That_Search_Is_working_Invite_Member(softAssert);
        objectService().inviteUserAndPartnersPage().verify_Roles_Apply_And_Remove_Working_Invite_Member(softAssert,true);
        objectService().inviteUserAndPartnersPage().verify_Roles_Apply_And_Remove_Working_Invite_Member(softAssert,false);
        objectService().inviteUserAndPartnersPage().verify_That_Status_Filter_Is_Working_Invite_Partner(softAssert);
        objectService().inviteUserAndPartnersPage().verify_That_Role_Filter_Is_Working_Invite_Partner(softAssert);
        objectService().inviteUserAndPartnersPage().verify_That_Search_Is_working_Invite_Partner(softAssert);
        objectService().inviteUserAndPartnersPage().verify_Roles_Apply_And_Remove_Working_Invite_Partner(softAssert,true);
        objectService().inviteUserAndPartnersPage().verify_Roles_Apply_And_Remove_Working_Invite_Partner(softAssert,false);
//        objectService().inviteUserAndPartnersPage().verify_The_Record_Number_And_Dataset_Assign_Working(softAssert);
        objectService().inviteUserAndPartnersPage().signOut(true);
      //  softAssert.assertAll();
    }

    @Test(groups = {"core-regression"}, priority = 2)
    @Parameters({"env","TC_ID"})
    public void verify_That_Invite_Partner_Or_Member_Is_Working (String env,String TC_ID) throws Exception {
        log("Testcase: "+TC_ID);
        IObjectService objectServices = objectService();
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().inviteUserAndPartnersPage().verifyThatProfileDropdownSettingAndTeamSectionIsVisible(softAssert);
        objectService().inviteUserAndPartnersPage().invite_Member_Single_User(softAssert,objectServices);
        objectService().inviteUserAndPartnersPage().invite_Member_Multiple_User(softAssert,objectServices);
        objectService().inviteUserAndPartnersPage().invite_Partner_Single_User(softAssert,objectServices);
//       objectService().inviteUserAndPartnersPage().invite_Partner_Multiple_User(softAssert,objectServices);
        objectService().inviteUserAndPartnersPage().invite_Partner_Multiple_User_Bulk(softAssert,objectServices);
        softAssert.assertAll();
    }

    @Test(groups = {"core-regression"},priority = 3)
    @Parameters({"env","TC_ID"})
    public void verifyThatInviteMemberBulk(String env,String TC_ID) throws Exception {
        log("Testcase: "+TC_ID);
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().goToURL(env);
        objectService().inviteUserAndPartnersPage().invite_User_Bulk_Excel(softAssert,objectServices);
        softAssert.assertAll();
    }

    @Test(groups = {"core-regression"},priority = 1)
    @Parameters({"env","TC_ID"})
    public void verify_That_User_Should_Be_Able_To_Add_Rows_To_Invite_List(String env,String TC_ID) throws Exception {
        log("Testcase: QAA-TC-12468/12469/12470/12475/12556/TC-12484/TC-12485/TC-12486/TC-12491/TC-12603/TC-12606/TC-12609/TC-12611/TC-1118 - To Verify that user should be able to add rows to invite list");
        SoftAssert softAssert = new SoftAssert();
        String strUserEmail1 = common.generateRandomChars(5);
        String strUserEmail2 = common.generateRandomChars(5);
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().settingUiCommonFunctions().goToTeamPage();
        objectService().settingUiCommonFunctions().verifyTeamPagination();
        objectService().inviteUserAndPartnersPage().verifyInviteUserAndAddOtherRowAsWell(strUserEmail1,strUserEmail2);
        objectService().inviteUserAndPartnersPage().searchAndReSendInvitation(strUserEmail1,strUserEmail2);
        objectService().inviteUserAndPartnersPage().verifyThatUserIsAbleToFilterTheRecordsByUsingRoleFilter();
    }
}
