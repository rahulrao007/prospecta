package Test;

import java.io.IOException;

import Utils.Enums.UserLoginRole;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Utils.BasePage;
import contracts.IObjectService;

import org.testng.asserts.SoftAssert;

public class CustomFilterTestCases extends BasePage {

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verify_CustomFilter_Functionality(String env) throws InterruptedException, IOException, Exception {
        log("Testcase: AT85-32 cases - tc8, tc9, tc23, tc27");
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().launchApplication(env);

        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN,"AT85","QAR Tenant");
        objectService().changeRequestLockingOnUiPage().tasksButtonOnHome();
        objectService().customFilterPage().customFilterDeleted(softAssert);
        objectService().customFilterPage().createCustomFilter(softAssert);
        objectService().customFilterPage().editCustomFilter(softAssert);
        objectService().loginPage().userSignOut();
        softAssert.assertAll();
    }
}