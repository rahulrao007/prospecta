package Page;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;


public class FormSectionPage extends Locators{
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public FormSectionPage(WebDriver driver)  {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void verifyValidationForLength(SoftAssert softAssert) {

        String formvalidMsg = common.waitForElementToBeVisible(formValidationMsg, 30).getText();
        common.log("Validation message for Form is : " + formvalidMsg);
        softAssert.assertEquals(formvalidMsg, "The maximum supported length is 30 characters");

    }
    public void verifyToastMessage(SoftAssert softAssert){
        String formvaltoastMsg = common.waitForElementToBeVisible(formToastMsg,30).getText();
        common.log("Toasted message for Form is : " + formvaltoastMsg);
        softAssert.assertEquals(formvaltoastMsg, "Form name length exceeded. Defined length is 30");

    }
}
