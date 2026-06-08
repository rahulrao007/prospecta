package Test;

import Utils.BasePage;
import com.beust.jcommander.JCommander;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LanguageTranslationTestcases extends BasePage {

   
	@Test(groups = {"core_regression"})
	@Parameters("env")
    public void verifyLanguageTranslation(String env) throws Exception {
        log("TC-577/TC-578");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().languageTranslationPage().verifyLanguageTranslation_QAA_462();

    }

    @Test
    @Parameters("env")
    public void verifyDefaultLanguageInSignupOrSigninPage(String env) throws Exception {
        log("Verify Authentication Language Translation TC-13558/TC-13559/TC-13560/TC-13563/TC-13564");
        objectService().loginPage().goToURL(env);
        objectService().languageTranslationPage().verifyUserShouldBeAbleToSeeTheLanguageDropdownOnTheSignupOrSigninPage();

    }

    @Test
    @Parameters("env")
    public void verifyStaticContentInTheSigninOrSignupPageIsTranslatedOnSelectingAnyLanguage(String env) throws Exception {
        log("Verify Authentication Language Translation TC-13565/TC-13566/TC-13561");
        objectService().loginPage().goToURL(env);
        objectService().languageTranslationPage().verifyStaticContentInTheSigninOrSignupPageIsTranslatedOnSelectingAnyLanguage();

    }

}
