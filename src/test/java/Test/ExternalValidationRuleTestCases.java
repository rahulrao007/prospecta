package Test;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import static Page.MyWorkspaceFunctionalityPage.common;

public class ExternalValidationRuleTestCases extends BasePage {


	@Test
	@Parameters("env")
    public void createDQMatrix(String env) throws InterruptedException, IOException, Exception {
		SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().externalValidationRule().goToMaterialMasterSection();
		objectService().externalValidationRule().createNewDQMatrix();
		softAssert.assertAll();
    }

	@Test
	@Parameters("env")
    public void successExternalValidationRuleVerify(String env) throws InterruptedException, IOException, Exception {
		SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().externalValidationRule().goToMaterialMasterSection();
		String recordNumber = objectService().externalValidationRule().createRecord(true);
		System.out.println(recordNumber+ " recordNumber");
		objectService().externalValidationRule().checkDqStatusSuccessOrErrorWithDashBoardAndCount(true,recordNumber , false,true, softAssert);
		softAssert.assertAll();
    }

	@Test
	@Parameters("env")
	public void errorExternalValidationRuleVerify(String env) throws InterruptedException, IOException, Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().externalValidationRule().goToMaterialMasterSection();
		String recordNumber = objectService().externalValidationRule().createRecord(false);
		System.out.println(recordNumber+ " recordNumber");
		objectService().externalValidationRule().checkDqStatusSuccessOrErrorWithDashBoardAndCount(false,recordNumber, false,true, softAssert);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void successExternalValidationRuleCountVerify (String env) throws InterruptedException, IOException, Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().externalValidationRule().goToMaterialMasterSection();
		String recordNumber = objectService().externalValidationRule().createRecord(true);
		System.out.println(recordNumber+ " recordNumber");
		objectService().externalValidationRule().checkDqStatusSuccessOrErrorWithDashBoardAndCount(true,recordNumber ,true,true, softAssert);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void errorExternalValidationRuleCountVerify(String env) throws InterruptedException, IOException, Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().externalValidationRule().goToMaterialMasterSection();
		String recordNumber = objectService().externalValidationRule().createRecord(false);
		System.out.println(recordNumber+ " recordNumber");
		objectService().externalValidationRule().checkDqStatusSuccessOrErrorWithDashBoardAndCount(false,recordNumber,true,true, softAssert);
		softAssert.assertAll();
	}
	
	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyExternalValidationWithWrongData(String env) throws InterruptedException, IOException, Exception {
		log("Pre condition: External rule must be configured");

		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().externalValidationRule().fill_Data_Initiator("CBAU","validation");
		objectService().loginPage().approver_SignIn();
		objectService().externalValidationRule().verify_external_Validation_Approver(recordNumber,softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyExternalValidationWithCorrectData(String env) throws InterruptedException, IOException, Exception {
		log("Pre condition: External rule must be configured");

		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().externalValidationRule().fill_Data_Initiator("ERSA","validation");
		objectService().loginPage().reviewer_SignIn();
		objectService().externalValidationRule().verify_external_Validation_Reviewer(recordNumber,softAssert,"validation");
		softAssert.assertAll();
	}
	
	@Test(groups = { "core_regression" })
	@Parameters("env")
	public void verifyExternalValidationRule(String env) throws InterruptedException, IOException, Exception {
		log("Rest connection and interface must be configured");

		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String ruleName=objectService().externalValidationRule().externalValidationRuleCreation(softAssert);
		objectService().externalValidationRule().editValidationRule(ruleName);
		objectService().externalValidationRule().assignValidationRuleToFlow(ruleName,"AutomateFlowExternalValidaition");
		objectService().externalValidationRule().removeRuleFromSteps("AutomateFlowExternalValidaition");
		objectService().externalValidationRule().validationRuleDuplicateandDeletion(ruleName);
		softAssert.assertAll();
	}
	/**
	 * Testcase: Verify record creation through "MDO Rest" functionality for Data Quality Score
	 * @param env
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verifyRecordCreationThroughMDORestSuccessStatusForDqScore(String env) throws Exception {
		log("Testcase: Verify record creation through \"MDO Rest\" functionality for Success status[O2-TC-218]");
		SoftAssert softAssert = new SoftAssert();
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String token = common.generateBearerToken();
		objectService().externalValidationRule().postApiForGetSuccessStatusForDqScore(token, automationNumber, false);
		objectService().externalValidationRule().checkDqStatusSuccessOrErrorWithDashBoardAndCount(true,automationNumber , false,false, softAssert);
		softAssert.assertAll();
	}

	/**
	 * Testcase: Verify record creation through "MDO Rest" functionality for Data Quality Score
	 * @param env
	 * @throws Exception
	 */
	@Test
	@Parameters("env")
	public void verifyRecordCreationThroughMDORestErrorStatusForDqScore(String env) throws Exception {
		log("Testcase: Verify record creation through \"MDO Rest\" functionality for Error status[O2-TC-219]");
		SoftAssert softAssert = new SoftAssert();
		String automationNumber = common.generateRandomNumber(8);
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		String token = common.generateBearerToken();
		objectService().externalValidationRule().postApiForGetSuccessStatusForDqScore(token, automationNumber, true);
		objectService().externalValidationRule().checkDqStatusSuccessOrErrorWithDashBoardAndCount(false,automationNumber , false, false, softAssert);
		softAssert.assertAll();
	}



	@Test
	@Parameters("env")
	public void restTypeSystemCreation(String env) throws Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().verifyRestTypeSystemCreation(softAssert);
		objectService().externalValidationRule().verifyTestEditDeleteFunctionalities(softAssert);
		objectService().externalValidationRule().createInterface(softAssert,"MDO REST for Validations");
		objectService().externalValidationRule().verifyEditDuplicateActiveOptionsForInterface(softAssert,"MDO REST for Validations");
		softAssert.assertAll();
	}
	
	@Test
	@Parameters("env")
	public void enrichmentTypeInterface(String env) throws Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().verifyRestTypeSystemCreation(softAssert);
		objectService().externalValidationRule().verifyTestEditDeleteFunctionalities(softAssert);
		objectService().externalValidationRule().createInterface(softAssert,"MDO REST for Enrichment");
		objectService().externalValidationRule().verifyEditDuplicateActiveOptionsForInterface(softAssert,"MDO REST for Enrichment");
		softAssert.assertAll();
	}

	
	
	
	@Test
	@Parameters("env")
	public void packageImportExportForThirdPartyValidationAndIntergartion(String env) throws Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		
		   objectService().externalValidationRule().verifyRestTypeSystemCreation( softAssert); 
		   objectService().externalValidationRule().createInterface(softAssert,"MDO REST for Validations"); 
		  objectService().externalValidationRule().createInterface(softAssert,"MDO REST for Enrichment"); 
		  objectService().externalValidationRule().closeConnectivityPage(); 
		  String ruleName=objectService().externalValidationRule().externalValidationRuleCreation(softAssert); 
		  objectService().externalValidationRule().editValidationRule(ruleName); 
		  objectService().externalValidationRule().assignValidationRuleToFlow(ruleName,"AutomateFlowExternalValidaition"); 
		  objectService().externalValidationRule().assignInterfacetoFlow(); 
		  objectService().externalValidationRule().closeFlowConfig(); 
		  objectService().externalValidationRule().addFlowinPackage(softAssert,"AutomateFlowExternalValidaition");
		  objectService().externalValidationRule().closeConnectivityPage();
		  objectService().externalValidationRule().Searchinjobs();
		  objectService().loginPage().user_Login(UserLoginRole.INITIATOR,"Test package import");
		  objectService().externalValidationRule().importPackage();
		  objectService().externalValidationRule().closeConnectivityPage();
		  objectService().externalValidationRule().Searchinjobs();
		objectService().externalValidationRule().verifyFlow(softAssert, "AutomateFlowExternalValidaition", ruleName);
		objectService().externalValidationRule().closeFlowConfig();
		objectService().loginPage().userSignOut();
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().removeRuleFromSteps("AutomateFlowExternalValidaition");
		objectService().externalValidationRule().removeRestIntegrationfromFLow("AutomateFlowExternalValidaition");
		softAssert.assertAll();
	}
	@Test
	@Parameters("env")
	public void externalValidationInDiw(String env) throws Exception {
		common.log("starting testcase O2-121");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().diwPage().navigateToNewSchema(softAssert,"Material Master");
		objectService().diwPage().clickOnNewSchema();
		objectService().diwPage().defineDatascopeForExternalValidationSchema(softAssert);
		objectService().diwPage().assignExternalValidationRuletoSchema(softAssert);
		objectService().diwPage().verifyErrorMessageForExternalValidationSchema(softAssert);
		objectService().diwPage().deleteSchema();
		softAssert.assertAll();

	}

	
	@Test
	@Parameters("env")
	public void verifyThatSystemPreventsAssigningExternalRuleinschemaWhereDescriptiontypeorDuplicatetypeRulesareAlreadyAssigned(String env) throws Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().diwPage().navigateToNewSchema(softAssert,"Material Master");
		objectService().diwPage().searchSchema("External With description or duplicate rule");
		objectService().diwPage().seacrhAndAddBusinessRuleInDIW("Duplicate Rule for DIW");
		objectService().diwPage().seacrhAndAddBusinessRuleInDIW("ValidationRuleInDIW");
		String msgToBeVerified="A rule with a different view cannot be added to a schema!";
		objectService().diwPage().verifyTheMsgWhenDiffTypesOfRulesAssignedIntheSchema(msgToBeVerified,softAssert);
		objectService().diwPage().removeTheBusinessRuleFromSchema("Duplicate Rule for DIW");
		objectService().diwPage().seacrhAndAddBusinessRuleInDIW("Description Rule");
		objectService().diwPage().seacrhAndAddBusinessRuleInDIW("ValidationRuleInDIW");
		objectService().diwPage().verifyTheMsgWhenDiffTypesOfRulesAssignedIntheSchema(msgToBeVerified,softAssert);
		objectService().diwPage().removeTheBusinessRuleFromSchema("Description Rule");
		
		softAssert.assertAll();
		
		}
	@Test
	@Parameters("env")
	public void verifyTheBehaviorWhenAssigningtheExternalLookupRuletotheMaximumlimitofTworulesinoneschema(String env) throws Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().diwPage().navigateToNewSchema(softAssert,"Material Master");
		objectService().diwPage().searchSchema("Maximum two external validation rules");
		objectService().diwPage().seacrhAndAddBusinessRuleInDIW("ValidationRuleInDIW");
		objectService().diwPage().seacrhAndAddBusinessRuleInDIW("ValidationRuleInDIW2");
		objectService().diwPage().seacrhAndAddBusinessRuleInDIW("ValidationRuleInDIW3");
		String transientMessageToBeVerified="You cannot select more than two external validation rules in one schema";
		objectService().diwPage().verifyTheMsgWhenMoreThanTwoExternalRulesAssignedInTheSchema(transientMessageToBeVerified,softAssert);
		softAssert.assertAll();
		}
	
	@Test
	@Parameters("env")
	public void verifyThatTheInterfacesAreGettingFilteredOutAsPerTheAppliedFilter(String env) throws Exception { 
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().goToConnectivityPage();
		objectService().externalValidationRule().clickOnInterfaceHeaderAndApplyFilters();
		
		softAssert.assertAll();
		
		
		
		
		
	}
	

	@Test
	@Parameters("env")
	public void verifyRestAdapterWIHCompleteData(String env) throws Exception {
		common.log("starting testcase O2-125,127,128,228,268/1702");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().goToInterfaces(softAssert,"complete");
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().externalValidationRule().fill_Data_Initiator("ERSA","integration");
		objectService().loginPage().reviewer_SignIn();
		objectService().externalValidationRule().verify_external_Validation_Reviewer(recordNumber,softAssert,"integration");
		objectService().loginPage().initiator_SignIn();
		objectService().externalValidationRule().verifyIntegrationLog(softAssert,recordNumber,"complete");
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public void verifyRestAdapterWIHChangesOnly(String env) throws Exception {
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().goToInterfaces(softAssert,"change");
		objectService().loginPage().initiator_SignIn();
		String recordNumber = objectService().oneViewPage().create_Material_Master_Record(softAssert, false);
		objectService().externalValidationRule().editMaterialToVerifyChangeOnly(softAssert,recordNumber);
		objectService().loginPage().reviewer_SignIn();
		objectService().externalValidationRule().approve_Record_reviewer(recordNumber);
		objectService().loginPage().initiator_SignIn();
		objectService().externalValidationRule().verifyIntegrationLog(softAssert,recordNumber,"change");
		softAssert.assertAll();
	}
	@Test
	@Parameters("env")
	public void verifyRESTAdaptorInFLow(String env) throws Exception {
		common.log("To verify that we can only assign one interface on restadapter WIH [O2-TC-273]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().verifyRestTypeSystemCreation( softAssert);
		objectService().externalValidationRule().createInterface(softAssert,"MDO REST for Enrichment");
		objectService().externalValidationRule().closeConnectivityPage();
		objectService().externalValidationRule().navigateToFlow("Automate_REST_Adaptor");
		objectService().externalValidationRule().assignInterfacetoFlow();
		objectService().externalValidationRule().closeFlowConfig();
		objectService().externalValidationRule().navigateToFlow("Automate_REST_Adaptor");
		objectService().externalValidationRule().assertInterfaceAtFlow();
		objectService().externalValidationRule().closeFlowConfig();
		common.refreshPage();
		objectService().externalValidationRule().navigateToFlow("Automate_REST_Adaptor");
		objectService().externalValidationRule().removeRestIntegrationfromFLow("Automate_REST_Adaptor");
		softAssert.assertAll();


	}

	@Test
	@Parameters("env")
	public void validateInterfacePropertyForRule(String env) throws Exception {
		common.log("Verify that for other rules interface property is not shown, as should be there only for validation type rules [O2-TC-274]");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().externalValidationRule().createNewRulesSection();
		objectService().externalValidationRule().selectRuleTypeAndVerifyInterface("External Validation");
		objectService().externalValidationRule().clearRuleTypeSelection();
		objectService().externalValidationRule().selectRuleTypeAndVerifyInterface("Missing Rule");
		objectService().externalValidationRule().clearRuleTypeSelection();
		objectService().externalValidationRule().selectRuleTypeAndVerifyInterface("Metadata Rule");
		softAssert.assertAll();
	}

}