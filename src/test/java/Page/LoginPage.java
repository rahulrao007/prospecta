package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.UserCredential;
import Utils.Enums.UserLoginRole;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

import org.openqa.selenium.By;
//import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import java.io.FileNotFoundException;
import java.text.ParseException;

import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class LoginPage extends Locators {
    Common common;
    Properties obj = new Properties();
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;

    /**
     * Verifying Login Page Driver
     *
     * @param driver
     * @throws FileNotFoundException
     */
    public LoginPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
    }

    private void userLoginProcess(UserLoginRole loggedinUserRole) {
        UserCredential userCredential = authenticationService.getCredentials(loggedinUserRole, environmentName);

        common.log("<b>Entering username: " + userCredential.getUsername() + "</b>");
        common.waitUntilElementToBeVisible(inputViewName).sendKeys(userCredential.getUsername());
        common.log("Pressing ENTER");
        common.waitUntilElementToBeVisible(inputViewName).sendKeys(Keys.ENTER);

        if (common.isElementDisplayed(usePasswordButton)) {
            common.log("Use password hyperlink appear");
            common.log("Click on Use password button");
            common.findElement(usePasswordButton).click();
        }
        common.waitUntilElementToBeVisible(PasswordField);
        common.log("Entering password: " + userCredential.getPassword());
        common.findElement(PasswordField).sendKeys(userCredential.getPassword());
    }

    /**
     * Open URL
     */
    public void goToURL(String env) throws ParseException {
        String applicationUrl;
        String startTime = common.current_Date_Time();
        Reporter.log("<br><b>Script start time: " + startTime + "</b>");
        common.log("Open the browser");
        environmentName = env;
        environmentService.getEnvironmentProperties(environmentName);
        common.log("<b>Environment requested: " + environmentName + "</b>");
        applicationUrl = getPropertyValue(env + "_url");
        common.log("Enter the URL: " + applicationUrl);
        driver.navigate().to(applicationUrl);
        common.pause(10);
    }

    public void launchApplication(String env) throws ParseException {
        String applicationUrl;
        String startTime = common.current_Date_Time();
        Reporter.log("<br><b>Script start time: " + startTime + "</b>");
        common.log("Open the browser");
        environmentName = env;
        environmentService.getEnvironmentProperties(environmentName);
        common.log("<b>Environment requested: " + environmentName + "</b>");
        applicationUrl = getPropertyValue(env + "_applicationUrl");
        common.log("Enter the URL: " + applicationUrl);
        driver.navigate().to(applicationUrl);
        common.pause(10);
    }


    /**
     * Open URL For Excel
     */
    public void goToURLExcel(String env) throws ParseException {
        String applicationUrl;
        String startTime = common.current_Date_Time();
        Reporter.log("<br><b>Script start time: " + startTime + "</b>");
        common.log("Open the browser");
        String environmentNameForExcel = env;
        environmentService.getEnvironmentProperties(environmentNameForExcel);
        common.log("Environment requested: " + environmentNameForExcel);
        applicationUrl = getPropertyValue(env + "_url");
        common.log("Enter the URL: " + applicationUrl);
        driver.get(applicationUrl);
        common.pause(10);
    }

    /**
     * Verify Sign In Scenario
     */
    public void initiator_SignIn() throws Exception {
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out button");
            common.pause(5);
            common.jsClick(signOut);
        }

        userLoginProcess(UserLoginRole.INITIATOR);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();

        common.startTime();

        for (int counter = 0; counter < 50; counter++) {
            if (common.checkIfElementPresentWithoutWait(tenantListWebElement) | common.checkIfElementPresentWithoutWait(homeTab)) {
                break;
            }
            common.pause(5);
        }

        if (common.checkIfElementPresentWithoutWait(homeTab)) {
            common.log("Verify Env URL: " + driver.getCurrentUrl());
            common.endTime("Home tab");
        } else if (common.checkIfElementPresentWithoutWait(tenant1Option)) {
            common.log("Select Tenant 01");
            common.jsClick(tenant1Option);
            common.waitUntilElementToBeVisible(homeTab);
            common.log("<b>Verify Env URL: " + driver.getCurrentUrl() + "</b>");
            common.endTime("Home tab");
        } else if (common.checkIfElementPresentWithoutWait(qaSandboxOption)) {
            common.log("Select SandboxTenantForAutomation");
            common.jsClick(qaSandboxOption);
            common.waitUntilElementToBeVisible(homeTab);
            common.log("Verify Env URL: " + driver.getCurrentUrl());
            common.endTime("Home tab");
        } else if (common.checkIfElementPresentWithoutWait(unexpectedAlert)) {
            common.refreshPage();
            common.waitUntilElementToBeVisible(homeTab);
            common.endTime("Home tab");
        }

    }

    public void initiator2_SignIn() throws Exception {
        common.pause(20);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out button");
            common.jsClick(signOut);
        }
        /**
         * For ALL Environment
         *
         */
        userLoginProcess(UserLoginRole.INITIATOR2);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(10);

//		long homePage = System.currentTimeMillis();
        common.startTime();

        //	common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear").isEnabled();
        common.log("Verify Env URL: " + driver.getCurrentUrl());

        common.endTime("Home tab");
//		long homePageLoad = System.currentTimeMillis();
//		long totalTimeHomePageLoad = homePageLoad - homePage;

        //	System.out.println("Total Time for load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeHomePageLoad) + " .");
    }

    public void initiator_Yopmail_SignIn() throws Exception {
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out button");
            common.pause(5);
            common.jsClick(signOut);
        }
        /**
         * For ALL Environment
         *
         */
        userLoginProcess(UserLoginRole.INITIATOR_YOPMAIL);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(20);

//		long homePage = System.currentTimeMillis();
        common.startTime();

        //	common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.log("Select Tenant 01");
            common.jsClick(tenant1Option);
        }
        common.pause(10);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear").isEnabled();
        common.log("Verify Env URL: " + driver.getCurrentUrl());

        common.endTime("Home tab");
//		long homePageLoad = System.currentTimeMillis();
//		long totalTimeHomePageLoad = homePageLoad - homePage;

        //	System.out.println("Total Time for load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeHomePageLoad) + " .");
    }

    public void reviewer_Yopmail_SignIn() throws Exception {
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out button");
            common.pause(5);
            common.jsClick(signOut);
        }
        /**
         * For ALL Environment
         *
         */
        userLoginProcess(UserLoginRole.REVIEWER_YOPMAIL);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(20);

//		long homePage = System.currentTimeMillis();
        common.startTime();

        //	common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.log("Select Tenant 01");
            common.jsClick(tenant1Option);
        }
        common.pause(10);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear").isEnabled();
        common.log("Verify Env URL: " + driver.getCurrentUrl());

        common.endTime("Home tab");
//		long homePageLoad = System.currentTimeMillis();
//		long totalTimeHomePageLoad = homePageLoad - homePage;

        //	System.out.println("Total Time for load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeHomePageLoad) + " .");
    }

    public void approver_Yopmail_SignIn() throws Exception {
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out button");
            common.pause(5);
            common.jsClick(signOut);
        }
        /**
         * For ALL Environment
         *
         */
        userLoginProcess(UserLoginRole.APPROVER_YOPMAIL);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(20);

//		long homePage = System.currentTimeMillis();
        common.startTime();

        //	common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.log("Select Tenant 01");
            common.jsClick(tenant1Option);
        }
        common.pause(10);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear").isEnabled();
        common.log("Verify Env URL: " + driver.getCurrentUrl());

        common.endTime("Home tab");
//		long homePageLoad = System.currentTimeMillis();
//		long totalTimeHomePageLoad = homePageLoad - homePage;

        //	System.out.println("Total Time for load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeHomePageLoad) + " .");
    }


    public void initiator_SignIn_Test_Package_Import() throws Exception {
        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out button");
            common.jsClick(signOut);

        }
        /**
         * For ALL Environment
         *
         */
        userLoginProcess(UserLoginRole.INITIATOR);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(20);

//		long homePage = System.currentTimeMillis();
        common.startTime();

        common.waitUntilElementToBeVisible(testPackageImportOption);

        common.findElementBy(testPackageImportOption, "Click on Test Package Import tenant option").click();

        common.pause(10);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear").isEnabled();
        common.log("Verify Env URL: " + driver.getCurrentUrl());

        common.endTime("Home tab");
//		long homePageLoad = System.currentTimeMillis();
//		long totalTimeHomePageLoad = homePageLoad - homePage;

        //	System.out.println("Total Time for load in Seconds: " + TimeUnit.MILLISECONDS.toSeconds(totalTimeHomePageLoad) + " .");
    }

    /**
     * As a reviewer sign-in scenario
     */
    public void reviewer_SignIn() {
        common.pause(25);
        //Sign out the logged in approver
        if (common.isElementDisplayed(profileIcon)) {
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.pause(5);
            common.log("Click on Sign out");
            common.waitUntilElementToBeVisible(signOut);
            common.jsClick(signOut);
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as reviewer credentials");

        userLoginProcess(UserLoginRole.REVIEWER);
        common.pause(5);
        common.log("click on login button");
        common.jsClick(loginBtn);
        common.startTime();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.endTime("Home tab");
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());
    }

    /**
     * As a reviewer2 sign-in scenario
     */
    public void reviewer2_SignIn() {
        if (common.isElementDisplayed(profileIcon)) {
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.pause(5);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out");
            common.jsClick(signOut);
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as reviewer credentials");

        userLoginProcess(UserLoginRole.REVIEWER2);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        //if SANDBOX env is there then select QA Sandbox option
        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());
    }

    /**
     * As a reviewer2 sign-in scenario
     */

    public void SignIn(UserLoginRole userLoginRole, WebElement tenant) {
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(5);
            common.waitUntilElementToBeVisible(signOut);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);

        userLoginProcess(userLoginRole);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(tenant)) {
            common.findElementBy(tenant, "Click on tenant").click();
        }

//		//handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());
    }

    /**
     * As a approver sign-in scenario
     */
    public void approver_SignIn() {
        common.pause(15);
        if (common.isElementDisplayed(profileIcon)) {
            common.log("Click on profile icon");
            common.jsClick(profileIcon);
            common.pause(5);
            common.waitUntilElementToBeVisible(signOut);
            common.log("Click on Sign out");
            common.jsClick(signOut);
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as approver credentials");

        userLoginProcess(UserLoginRole.APPROVER);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.startTime();
        common.pause(5);

        common.waitUntilElementToBeVisible(optionsAsPerEnv);
        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.endTime("Home tab");
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());
    }

    /**
     * QA-Login scenario
     */
    public void qaLogin() {
        common.log("Open Url");
        String URL = getPropertyValue("urlFuse");
        driver.get(URL);

        common.log("Enter the value in email field");
        common.findElement(inputViewName).sendKeys(getPropertyValue("qaUserName"));

        common.waitUntilElementToBeVisible(continueButton);
        common.findElement(continueButton).click();

        common.waitUntilElementToBeVisible(userPasswordLink);
        common.findElement(userPasswordLink).click();
        common.log("Entering password");

        common.waitUntilElementToBeVisible(PasswordField);
        common.findElement(PasswordField).sendKeys(getPropertyValue("password"));
        common.pause(10);
        common.log("click on login button");
        common.findElement(loginBtn).click();

        common.log("Click on QA");
        common.waitUntilElementToBeVisible(qaEnv);
        common.findElement(qaEnv).click();
    }

    /**
     * PROD-Login scenario
     */
    public void prodLogin() {
        common.log("Open Url");
        String URL = getPropertyValue("urlProd");

        common.log("Open URL: " + URL);
        driver.get(URL);

        common.log("Enter the value in organization field");
        common.findElement(inputViewName).sendKeys("mondelez");
        common.pause(10);
        common.findElement(continueButton).click();
        common.pause(10);
        common.log("Enter the value in email field");
        common.findElement(usernameProd).sendKeys(getPropertyValue("ProdUserName"));

        common.pause(10);
        common.findElement(continueButton).click();
        common.pause(10);

        common.findElement(userPasswordLink).click();

        common.log("Entering password");
        common.pause(10);

        common.findElement(PasswordField).sendKeys("Welcome@123");
        common.pause(10);

        common.log("click on login button");
        common.findElement(loginBtn).click();

        common.log("Click on PROD");
        common.waitUntilElementToBeVisible(prodEnv);
        common.findElement(prodEnv).click();
    }

    public void initiatorSignInForExcelWeb() throws Exception {
        common.pause(35);
        userLoginProcess(UserLoginRole.INITIATOR);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.jsClick(loginBtn);
        common.pause(100);
        common.waitForElementToBeClickable(driver, selectFlowDropdown, 100);
    }

    /**
     * Invite user Login
     *
     * @throws Exception
     */
    public void admin_User_SignIn() throws Exception {
        common.pause(20);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.findElementBy(profileIcon, "Click on profile Icon").click();
            common.waitUntilElementToBeVisible(signOut);
            common.findElementBy(signOut, "Click on Sign out button").click();
        }
        /**
         *
         * For All Env
         *
         */
        userLoginProcess(UserLoginRole.ADMIN_USER);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(10);

        common.startTime();

        /**
         * For all the env
         */

        // For the QAR Sever
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Click on Tenant 01").click();
        } else if (common.checkIfElementPresentWithoutWait(qaSandboxOption)) {
            common.log("Select SandboxTenantForAutomation");
            common.jsClick(qaSandboxOption);
        }

        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "Verify home page appears").isEnabled();
        common.log("Verify Env Url: " + driver.getCurrentUrl());

        common.endTime("Home Tab");
    }


    /**
     * As a parallel reviewer sign-in scenario
     */
    public void parallelReviewer_SignIn() {
        common.pause(35);
        //Sign out the logged in previous user
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(15);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as parallel reviewer credentials");

        userLoginProcess(UserLoginRole.PARALLELREVIEWER);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.startTime();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.endTime("Home tab");
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());
    }


    public void parallelReqApprover_SignIn() {

        common.pause(35);
        //Sign out the logged in parallel reviewer
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(15);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as parallel approver credentials");

        userLoginProcess(UserLoginRole.PARALLELREQAPPROVER);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.startTime();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.endTime("Home tab");
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());
    }

    public void parallelTwoUser_SignIn() {

        common.pause(35);
        //Sign out the logged in reviewer
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(15);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as Parallel Two user credentials");

        userLoginProcess(UserLoginRole.PARALLELTWOUSER);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.startTime();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.endTime("Home tab");
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());

    }


    public void parallelNS1_SignIn() {

        common.pause(35);
        //Sign out the logged in main reviewer
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(15);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as ParallelNS1 credentials");

        userLoginProcess(UserLoginRole.PARALLELNS1);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.startTime();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.endTime("Home tab");
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());

    }


    public void parallelNS2_SignIn() {

        common.pause(35);
        //Sign out the logged in ParallelNS1 or main reviewer
        if (common.isElementDisplayed(profileIcon)) {
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.pause(15);
            common.findElementBy(signOut, "Click on Sign out").click();
            common.pause(10);
        }
        common.pause(5);
        common.waitUntilElementToBeVisible(inputViewName);
        common.log("--- User login as reviewer credentials");

        userLoginProcess(UserLoginRole.PARALLELNS2);
        common.pause(5);
        common.log("click on login button");
        common.findElement(loginBtn).click();
        common.startTime();
        common.pause(5);

        //Wait for options after login to select QA Sandbox or Tenant 1 or Home page
        common.waitUntilElementToBeVisible(optionsAsPerEnv);

        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on QA sandbox").click();
        }

        //if QAR env is there then select Tenant 1 option
        if (common.isElementDisplayed(tenant1Option)) {
            common.findElementBy(tenant1Option, "Select Tenant 01").click();
        }
        common.pause(10);
        //handle popup if subscription expired error comes
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.endTime("Home tab");
        common.findElementBy(homeTab, "verify Home page appear");
        common.log("Env URL: " + driver.getCurrentUrl());

    }


    public void userSignOut() {
        common.pause(20);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.waitUntilElementToBeVisible(signOut);
            common.findElementBy(signOut, "Click on Sign out button").click();
        }
    }

    /**
     * Invite user Login
     *
     * @throws Exception
     */
    public void userLoginProcessV2(SoftAssert softAssert, UserCredential userCredential) {
        common.pause(10);

        common.log("<b>Entering username: " + userCredential.getUsername() + "</b>");
        common.waitUntilElementToBeVisible(inputViewName);
        common.findElement(inputViewName).sendKeys(userCredential.getUsername());

        common.pause(10);
        common.log("Click on continue button");
        common.jsClick(continueButton);
        common.pause(5);

        if (common.isElementDisplayed(usePasswordButton)) {
            common.log("Use password hyperlink appear");
            common.log("Click on Use password button");
            common.findElement(usePasswordButton).click();
        }
        common.waitUntilElementToBeVisible(PasswordField);
        common.log("Entering password: " + userCredential.getPassword());
        common.findElement(PasswordField).sendKeys(userCredential.getPassword());

        common.pause(10);

        common.log("click on login button");
        common.findElement(loginBtn).click();

        common.waitUntilElementToBeVisible(invalidUserErrorMsg);

        boolean isInvalidUser = common.findElementBy(invalidUserErrorMsg, "Finding the error text").isDisplayed();

        System.out.println(isInvalidUser + "User invalid password");

        softAssert.assertTrue(isInvalidUser, "Deactivated Successful");

        common.refreshPage();


        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

        // Iterate through each window handle and close the window
        for (int i = 1; i < tabs.size(); i++) {
            driver.switchTo().window(tabs.get(i));
            driver.close();
        }

        driver.switchTo().window(tabs.get(0));

        common.pause(5);
    }

    public void ofc365_Login() {
        UserCredential userCredential = authenticationService.getCredentials(UserLoginRole.EXCELAUTOMATE, environmentName);
        common.waitUntilElementToBeVisible(officeEmail).sendKeys(userCredential.getUsername());
        common.waitUntilElementToBeVisible(officeNxtBtn).click();
        common.waitUntilElementToBeVisible(PasswordField).sendKeys(userCredential.getPassword());
        common.waitUntilElementToBeVisible(officeNxtBtn).click();
        common.waitUntilElementToBeVisible(officeNxtBtn);
        common.log("entering mfa code");
        String mfaCode = common.getMfaOtp();
        common.log("code is " + mfaCode);
        common.waitForElementToBeVisible(codeMfa, 15).sendKeys(mfaCode);
        common.jsClick(officeNxtBtn);
        common.jsClick(officeNxtBtn);
        common.log("logged in successfully after entering code");
    }

    public void openOnlineExcel() {

        common.waitUntilElementToBeVisible(newWorkbookOnlineExcel).click();
    }

    public void user_Login(UserLoginRole userRole, String tenantNameToBeLoggedInto) throws Exception {

        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.waitUntilElementToBeVisible(signOut);
            common.findElementBy(signOut, "Click on Sign out button").click();
        }
        /**
         * For ALL Environment
         *
         */
        userLoginProcess(userRole);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(20);

//		long homePage = System.currentTimeMillis();
        common.startTime();

        common.log("The tenant name is " + tenantNameToBeLoggedInto);
        //	common.waitUntilElementToBeVisible(optionsAsPerEnv);
        if (common.isElementDisplayed(qaSandboxOption)) {
            common.findElementBy(qaSandboxOption, "Click on SandboxTenantForAutomation").click();
        }

        if ("Tenant 1".equalsIgnoreCase(tenantNameToBeLoggedInto)) {
            if (common.isElementDisplayed(tenant1Option)) {
                common.findElementBy(tenant1Option, "Select Tenant 01 Option").click();
            }
        } else if ("Configuration Tenant".equalsIgnoreCase(tenantNameToBeLoggedInto)) {
            if (common.isElementDisplayed(configurationTenantOption)) {
                common.findElementBy(configurationTenantOption, "Select Configuration Tenant Option").click();
            }

        } else {
            String dynamicTenantXpath = "//p[normalize-space()='" + tenantNameToBeLoggedInto + "']";
            WebElement tenantElement = driver.findElement(By.xpath(dynamicTenantXpath));
            if (tenantElement.isDisplayed()) {
                tenantElement.click();
            }
        }

        common.pause(10);
        if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear").isEnabled();
        common.log("Verify Env URL: " + driver.getCurrentUrl());

        common.endTime("Home tab");
    }

    public void user_Login(UserLoginRole userRole, String organisationId, String tenantNameToBeLoggedInto) throws Exception {

        common.pause(10);
        if (common.isElementDisplayed(profileIcon)) {
            common.waitUntilElementToBeVisible(profileIcon);
            common.findElementBy(profileIcon, "Click on profile icon").click();
            common.waitUntilElementToBeVisible(signOut);
            common.findElementBy(signOut, "Click on Sign out button").click();
        }
        /**
         * For ALL Environment
         *
         */
        if (common.checkIfElementPresentWithWait(orgIdInput, 5)) {
            common.waitUntilElementToBeClickable(orgIdInput).click();
            common.findElement(orgIdInput).sendKeys(organisationId);
            common.log("Click on Organization name and entered" + organisationId);
            common.waitUntilElementToBeClickable(continueBtn).click();
            common.log("Click on Continue button");
        }

        userLoginProcess(userRole);
        common.log("Click on login button");
        common.waitUntilElementToBeVisible(loginBtn);
        common.findElement(loginBtn).click();
        common.pause(20);

//		long homePage = System.currentTimeMillis();
        common.startTime();
        for (int counter = 0; counter < 50; counter++) {
            if (common.checkIfElementPresentWithoutWait(tenantListWebElement) | common.checkIfElementPresentWithoutWait(homeTab)) {
                break;
            }
            common.pause(5);
        }

        if (common.checkIfElementPresentWithoutWait(homeTab)) {
            common.log("Verify Env URL: " + driver.getCurrentUrl());
            common.endTime("Home tab");
        } else if (common.isElementDisplayed(unexpectedAlert)) {
            common.refreshPage();
            common.pause(10);
        } else if (common.checkIfElementPresentWithoutWait(tenantListWebElement)) {
            common.log("The tenant name is " + tenantNameToBeLoggedInto);
            String dynamicTenantXpath = "//p[normalize-space()='" + tenantNameToBeLoggedInto + "']";
            common.waitForElementToBeClickable(dynamicTenantXpath, 25).click();
        }

        common.waitUntilElementToBeVisible(homeTab);
        common.findElementBy(homeTab, "verify Home page appear").isEnabled();
        common.log("Verify Env URL: " + driver.getCurrentUrl());

        common.endTime("Home tab");
    }

}