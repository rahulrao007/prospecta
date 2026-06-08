package Test;

import java.io.IOException;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Utils.BasePage;

public class Workflow11Testcases extends BasePage  {

	/**
	 * Workflow 11
	 * Material Master Module
	 * 
	 * @throws InterruptedException
	 * @throws IOException
	 */
	
	
	@Test(groups = {"smoke","core_regression"})
	@Parameters("env")
	public void verifyCreationProcessWithSystemTableChanges(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:QAA-TC-465");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().workflow11().verifyCreationProcessWithSystemTableChanges();
		
	}
	}

