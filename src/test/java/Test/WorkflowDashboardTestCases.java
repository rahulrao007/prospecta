package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class WorkflowDashboardTestCases extends BasePage{
	
	
	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyStackBaarChartTestCase(String env) throws Exception {
		
		log("running: [TC-701]");
		SoftAssert softAssert = new SoftAssert();
		
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().workfowDashboardPage().openDashboard("Workflow dashboard DNT");
		objectService().workfowDashboardPage().verifyStackBaarChart(softAssert);
		
		softAssert.assertAll();
		
	}
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyPieCharts(String env) throws Exception {
		
		log("running: [TC-702] and [TC-703]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().workfowDashboardPage().openDashboard("Workflow Bar and Pie");
		objectService().workfowDashboardPage().verifyBarAndPieChart(softAssert);
		softAssert.assertAll();
	}
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTableWidget(String env) throws Exception {
		log("running: [TC-704]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().openDashboard("Table download in workflow, module, process log");
		objectService().workfowDashboardPage().verifyTableWidget(softAssert);
		
		softAssert.assertAll();
	}

}
