package Test;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Common;
import contracts.IObjectService;

public class SessionTimeoutTestCases extends BasePage {
	
	protected static Boolean option_Unavailable_For_Other_User = false;
	
	Common common;
	
	public SessionTimeoutTestCases() {
		this.common = new Common(driver);
	}

	DateTimeFormatter date = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
	LocalDateTime now;


    @Test(groups = {"core-regression"})
    @Parameters({"env","TC_ID"})
    public void verify_Session_Timeout_functionality(String env,String TC_ID) throws Exception {
        log("Testcase: "+TC_ID);
        now = LocalDateTime.now();
		common.log(date.format(now));
		System.out.println("Starting the verification");
        System.out.println(env+"Env of the normal");
        SoftAssert softAssert = new SoftAssert();
        IObjectService objectServices = objectService();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().approver_SignIn();
        objectService().sessionTimeoutPage().verify_SessionTimeOut_Functionality_Option_Unavailable_For_Other_User(softAssert,objectServices);
        objectService().loginPage().admin_User_SignIn();
        boolean isSucess = objectService().sessionTimeoutPage().verify_SessionTimeOut_Functionality(softAssert,objectServices);
        option_Unavailable_For_Other_User = isSucess;
        objectService().sessionTimeoutPage().waitAndCheckLogOut(softAssert,objectServices);
        softAssert.assertAll();
    }
    
    @Test(groups = {"core-regression"})
    @Parameters({"env","TC_ID"})
    public void verify_Session_Timeout_functionality_FireFox(String env,String TC_ID) throws Exception {
      log("Testcase: "+TC_ID);
      System.out.println(env+" Env of the edge");
      SoftAssert softAssert = new SoftAssert();
      IObjectService objectServices = objectService();
      objectService().loginPage().goToURL(env);
      objectService().loginPage().approver_SignIn();
      objectService().sessionTimeoutPage().verify_SessionTimeOut_Functionality_Option_Unavailable_For_Other_User(softAssert,objectServices);
      boolean isSucess = waitForOption_Unavailable_For_Other_User();
      System.out.println(isSucess+"isSucess");
      if (isSucess) {
    	  objectService().loginPage().admin_User_SignIn();
    	  objectService().sessionTimeoutPage().openEdgeBrowswerAndChangeConstantly(softAssert,objectServices);
      } else {
    	  softAssert.assertTrue(isSucess,"Time has not been set to 30 min");
      }
      softAssert.assertAll();
  }
    
    @Test(groups = {"core-regression"})
    @Parameters({"env","TC_ID"})
    public void verify_Session_Timeout_functionality_Excel(String env,String TC_ID) throws Exception {
      log("Testcase: "+TC_ID);
      SoftAssert softAssert = new SoftAssert();
      String exlUrl = env + "_exl_cnt";
      
      boolean isSucessWait = waitForOption_Unavailable_For_Other_User();
      
      System.out.println(isSucessWait+"isSucessWait");
      
      if(isSucessWait) {
    	  objectService().loginPage().goToURL(exlUrl);
          objectService().loginPage().ofc365_Login();
          objectService().onlineExcelConnectPage().openOnlineExcel();
          objectService().onlineExcelConnectPage().jumpToLastWindow();
          objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
          objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", "nikhil.prospect@yopmail.com", "Nikhil@2001", softAssert);
          objectService().onlineExcelConnectPage().selectFlow("Cross Data Set Auto Extension", softAssert);
          objectService().sessionTimeoutPage().verify_SessionTimeOut_Functionality_Excel(softAssert);
          softAssert.assertAll();  
      }else {
    	  softAssert.assertTrue(isSucessWait,"Time has not been set to 30 min");
      }
  }

	private boolean waitForOption_Unavailable_For_Other_User() {
		long timeoutInMillis = 6 * 60000;
	      long currentTime = System.currentTimeMillis();
	      long timeToWait = currentTime + timeoutInMillis;
			
	      while (true) {
	    	currentTime = System.currentTimeMillis();
			if (timeToWait > currentTime ) {
				System.out.println(option_Unavailable_For_Other_User);
				if (option_Unavailable_For_Other_User) {
					return true;
				} else {
					common.pause(150);
				}
			}else {
				break;
			}
	     }
		return false;		
	}
}
