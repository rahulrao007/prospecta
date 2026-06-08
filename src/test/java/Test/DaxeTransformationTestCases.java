package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
public class DaxeTransformationTestCases extends BasePage {
	
	/**
	 * 
	 * QAA-442: Transformation method using Daxe 
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void transformationWithDaxe(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-442] Validation with Daxe");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeTransformationPage().transformation_In_Daxe_Flow_at_Initiator();
		objectService().daxeTransformationPage().fill_Daxe_Data_Conditions_At_Initiator(softAssert);
		String recordNumber = objectService().daxeTransformationPage().fill_Plant_Data_At_Initiator(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().daxeTransformationPage().verify_Daxe_Data_At_Reviewer(recordNumber, softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeTransformationPage().verify_Summary_Data(softAssert);
	}
}
