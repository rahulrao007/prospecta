package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class AllowExtensionOrUpdatesExactlyOneTestCases extends BasePage{

	public String recordNumber;

	public String createNewRecord() throws Exception {
        objectService().loginPage().initiator_SignIn();
        recordNumber = objectService().materialMaster().addNewMaterialMaster();
        objectService().loginPage().reviewer_SignIn();
        objectService().allowExtensionOrUpdatesExactlyOnePage().approveNewCreatedRecord(recordNumber);
        objectService().loginPage().approver_SignIn();
        objectService().allowExtensionOrUpdatesExactlyOnePage().approveNewCreatedRecord(recordNumber);
        log("====== Record creation done ======");
        return recordNumber;
	}

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void allowExtensionExactlyOne(String env) throws Exception {
		log("Task: [QAA-421], Testcase:[QAA-TC-786] ");
		log("=================================================================================");
		log("  /|  ===   |       ===   ==== |    |  ====  |'   |     /'     ==.    ===  ===   ");
		log("   | |      |      |     |     |    | |      | '  |    /  '   |   |    |  |   |  ");
		log("   |  ===  ===      ===  |     |====| |====  |  ' |   /===='  |==,     |  |   |  ");
		log("   |     |  |          | |     |    | |      |   '|  /      ' |   '    |  |   |  ");
		log("  === ===    --    ====   ==== |    |  ====  '    ' '        '|    ', ===  ===   ");
		log("=================================================================================");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		recordNumber = createNewRecord();
//		recordNumber = "MT00314393";
		log("New Record is created with record number :  "+recordNumber);
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().materialMaster().searchRecordAndSelectEditOption(recordNumber);
		objectService().allowExtensionOrUpdatesExactlyOnePage().extendAllHierarchyOnlyOnce(softAssert, recordNumber);
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyProcessLogForAllHierarchyExtend(softAssert, recordNumber, false);
		objectService().loginPage().reviewer_SignIn();
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyAndApproveRecordAtReviewer(softAssert, recordNumber, false);
		objectService().loginPage().approver_SignIn();
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyAndApproveRecordAtReviewer(softAssert, recordNumber, false);
		softAssert.assertAll();
	}

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void allowUpdateExactlyOne(String env) throws Exception {
		log("=================================================================================");
		log("  ,===  |'   |  ====,     ===   ==== |    |  ====  |'   |     /'     ==.    ===  ===   ");
		log("      | | '  | |     |   |     |     |    | |      | '  |    /  '   |   |    |  |   |  ");
		log("  ====  |  ' | |      |   ===  |     |====| |====  |  ' |   /===='  |==,     |  |   |  ");
		log(" |      |   '| |     |       | |     |    | |      |   '|  /      ' |   '    |  |   |  ");
		log("  ==='  '    '  ===='    ====   ==== |    |  ====  '    ' '        '|    ', ===  ===   ");
		log("=================================================================================");
		log("Task: [QAA-421], Testcase:[QAA-TC-785] ");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		recordNumber = createNewRecord();
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().materialMaster().searchRecordAndSelectEditOption(recordNumber);
		objectService().allowExtensionOrUpdatesExactlyOnePage().changeAllHierarchyOnce(softAssert, recordNumber);
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyProcessLogForAllHierarchyExtend(softAssert, recordNumber, true);
		objectService().loginPage().reviewer_SignIn();
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyAndApproveRecordAtReviewer(softAssert, recordNumber, true);
		objectService().loginPage().approver_SignIn();
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyAndApproveRecordAtReviewer(softAssert, recordNumber, false);
		softAssert.assertAll();
	}

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void allowExtendUpdateExactlyOne(String env) throws Exception {
		log("Task: [QAA-421], Testcase:[QAA-TC-563] ");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		recordNumber = createNewRecord();
		objectService().loginPage().initiator_SignIn();
		objectService().materialMaster().goToMaterialMasterSection();
		objectService().materialMaster().searchRecordAndSelectEditOption(recordNumber);
		objectService().allowExtensionOrUpdatesExactlyOnePage().changeAndUpdateAllHierarchyOnce(softAssert, recordNumber);
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyProcessLogForChangAndUpdateInHierarchy(softAssert, recordNumber);
		objectService().loginPage().reviewer_SignIn();
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyAndApproveRecordAtReviewer(softAssert, recordNumber, true);
		objectService().loginPage().approver_SignIn();
		objectService().allowExtensionOrUpdatesExactlyOnePage().verifyAndApproveRecordAtReviewer(softAssert, recordNumber, false);
		softAssert.assertAll();
	}
}