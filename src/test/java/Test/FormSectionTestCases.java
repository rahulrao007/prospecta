package Test;
import Utils.BasePage;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class FormSectionTestCases extends BasePage {
    @Test
    @Parameters("env")
    public void check_form_name_length(String env) throws Exception {
        log("Testcase: To verify Form Name length does not exceed more than 30 characters QAA-TC-15719");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().navigateToFormsNRulesOnCurrentDataset();
        objectService().formsPageUiCommonFunctions().clickNewForm();
        objectService().formsPageUiCommonFunctions().enterFormName("Automation Created Testing Form");
        objectService().formSectionPage().verifyValidationForLength(softAssert);
        objectService().formsPageUiCommonFunctions().saveForm();
        objectService().formSectionPage().verifyToastMessage(softAssert);
        softAssert.assertAll();

    }
}
