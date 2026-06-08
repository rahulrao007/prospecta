package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class DaxeTransformationWithChildDatasetTestCases extends BasePage {
	/**
	 * 
	 * QAA-442: Transformation method using Daxe
	 *
	 * @throws InterruptedException
	 * @throws IOException
	 */
	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void transformationWithChildModule(String env) throws InterruptedException, IOException, Exception {
		log("Testcase:[QAA-487] [QAA-TC-736] Transformation with child module");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().daxeTransformationWithChildDatasetPage().verifcation_Before_Daxe_Execution_At_Child_Dataset();
		objectService().daxeTransformationWithChildDatasetPage().select_Flow_Transformation_With_child();
		objectService().daxeTransformationWithChildDatasetPage().fill_Data_Basis_Of_Daxe_Conditions(softAssert);
		objectService().daxeTransformationWithChildDatasetPage().verifcation_After_Daxe_Execution_At_Child_Dataset(softAssert);
	
	}
}