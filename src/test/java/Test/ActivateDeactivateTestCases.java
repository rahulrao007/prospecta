package Test;

import java.io.IOException;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import contracts.IObjectService;

import org.testng.asserts.SoftAssert;

public class ActivateDeactivateTestCases extends BasePage {
    /**
     * QAA-442: Transformation method using Daxe
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void activateDeactivationVerify(String env) throws InterruptedException, IOException, Exception {
        log("Testcase:[QAA-500] Activate Deactivate");
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().goToURL(env);
        objectService().activateDeactivatePage().restricUserAccessRevocationCurrentTenant(softAssert, objectServices);
        objectService().activateDeactivatePage().restricBothUserAccessRevocationAndDisplayErrorMessage(softAssert, objectServices);
        objectService().activateDeactivatePage().adminUserCannotDeactivateThemself(softAssert, objectServices);
        objectService().activateDeactivatePage().activateUsersBothEnvTenant(softAssert, objectServices);
    }

    /**
     * User Login
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void userLogin(String env) throws InterruptedException, IOException, Exception {
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().goToURL(env);
        objectService().activateDeactivatePage().qarUserLoginQAA766(softAssert, objectServices);
//        objectService().loginPage().admin_User_SignIn();

    }

    /**
     * Deactive User
     *
     * @throws InterruptedException
     * @throws IOException
     */
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void deactiveUser(String env) throws InterruptedException, IOException, Exception {
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().goToURL(env);
        objectService().activateDeactivatePage().deactiveUserQAA766(softAssert, objectServices);
//        objectServices.loginPage().initiator_SignIn();
    }

}