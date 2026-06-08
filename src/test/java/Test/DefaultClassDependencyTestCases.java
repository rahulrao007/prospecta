package Test;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DefaultClassDependencyTestCases extends BasePage {
    @Test
    @Parameters("env")
    public void check_default_class_dependency_web(String env) throws Exception {
        log("Testcase: To verify Default Class Dependency QAA-TC-15717");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Classification with class type");
        objectService().defaultClassDependencyPage().verify_Default_Dependency_For_Class(softAssert);
        softAssert.assertAll();


    }
}