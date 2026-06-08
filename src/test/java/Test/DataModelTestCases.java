package Test;

import Utils.BasePage;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static Page.MyWorkspaceFunctionalityPage.common;

public class DataModelTestCases extends BasePage {


    @Test
    @Parameters("env")
    public void verify_That_The_User_Should_Be_Able_To_View_The_Relationship_Between_Parent_And_Child_Option(String env) throws Exception {
        log("Testcase: verify that the user should be able to view the relationship between parent and child option[QAA-TC-13499/TC-13490/TC-13489/TC-13492/TC-13491/TC-13493/TC-13540/TC-13504/TC-13494/TC-13497]");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        String dataModelName = common.generateRandomChars(10) + common.current_Date_Time();
        String newDataModelLabelName = common.generateRandomChars(10);
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().settingUiCommonFunctions().navigateToDataModelPage();
        objectService().dataModelPage().verify_That_The_User_Should_Be_Able_To_View_The_Relationship_Between_Parent_And_Child_Option(softAssert,dataModelName,newDataModelLabelName);
//        objectService().settingUiCommonFunctions().navigateToDataModelPage();
        objectService().settingUiCommonFunctions().searchDataModelPage(dataModelName);
        objectService().dataModelPage().deleteCreatedDataModel(dataModelName);
        softAssert.assertAll();
    }
}
