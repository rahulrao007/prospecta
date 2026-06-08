package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.Dashboard;

public class DashBoardDownalodFunctionalityTestCases extends BasePage {
	
	Dashboard dashboard;
	
	@Test(groups = {"core-regression"},priority = 1)
    @Parameters({"env","TC_ID"})
    public void verifyThatDashboardDownloadFunctionality(String env,String TC_ID) throws Exception {
		log("Testcase: QAA-TC-772");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String dashboardName = "DQ and CDE";
        String widgetName = "Table DQ";
//        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_Without_Filter(softAssert,dashboardName,widgetName);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_With_Filter(softAssert,true,false,dashboardName,widgetName,true);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_With_Filter(softAssert,false,true,dashboardName,widgetName,false);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_With_Filter(softAssert,false,false,dashboardName,widgetName,true);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_With_Filter(softAssert,false,false,dashboardName,widgetName,false);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_Without_Filter_Widget(softAssert,Dashboard.RULE_TABLE,dashboardName);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_Without_Filter_Widget(softAssert,Dashboard.PIE_CHART,dashboardName);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_Without_Filter_Widget(softAssert,Dashboard.CCDE,dashboardName);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_Without_Filter_Widget(softAssert,Dashboard.NCCDE,dashboardName);
        objectService().dashBoardDownloadFunctionality().verify_That_Dashboard_Download_Functionality_Without_Filter_Widget(softAssert,Dashboard.BRNAMEANDSTATUS,dashboardName);
//        softAssert.assertAll();
	}
}