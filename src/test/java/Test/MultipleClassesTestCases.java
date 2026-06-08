package Test;

import java.io.IOException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class MultipleClassesTestCases extends BasePage {

	@Test
	@Parameters({ "env"})
	public void multipleClass(String env) throws InterruptedException, IOException, Exception {
		log("TC-557");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().materialCreation().select_Dataset_And_Flow();
		objectService().descriptionRulePage().fill_Header_and_multiple_class_at_initiator_step();
		objectService().descriptionRulePage().fill_characterstics_data_for_multiple_class();
		String recordNumber = objectService().processLog()
				.view_header_and_classfication_process_log_at_initiator(softAssert);
		objectService().loginPage().reviewer_SignIn();
		objectService().descriptionRulePage().verify_Data_and_edit_attributes_for_MultipleClass(recordNumber,
				softAssert);
		objectService().loginPage().approver_SignIn();
		objectService().descriptionRulePage().verify_reviewer_data_and_add_on_approver(softAssert);
		objectService().loginPage().initiator_SignIn();
		objectService().descriptionRulePage().view_process_logs_app_for_multiple_class_attributes(softAssert);

		
	}

}
