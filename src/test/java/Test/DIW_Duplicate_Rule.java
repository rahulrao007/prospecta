package Test;

import Utils.Common;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
 

import Utils.BasePage;

public class DIW_Duplicate_Rule extends BasePage{
	Common common = new Common(driver);
	
	@org.testng.annotations.Test
	@Parameters("env")
	public void verifyDuplicateRuleForDIW(String env) throws Exception {
		log("Testcase:[QAA-TC-485/TC-13082/13460/13452/13450 Verify Duplicate Rule in DIW");
		log("Pre condition: Dataset must be pre configured");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().diwdupliacterulepage().verify_Selection_Of_Business_Rule_And_Datascope(softAssert);
		}

	@Test
	@Parameters("env")
	public void Duplicate_Rule_For_Fields_With_Fuzzy_Match_Criteria(String env) throws Exception {
		log("Testcase:[QAA-TC-13083/13462/13087/13459/13456/13457/13448 Verify the Business rule -> Duplicate rule for fields with 'Fuzzy Match' criteria");
		log("Pre condition: Dataset must be pre configured");
		String schemaName1 = "AutomateSchema" + common.generateRandomNumber(4);
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().diwPage().navigateToDiwAndVerifyNewAndBusinessRuleTypeFilter(softAssert);
		objectService().diwPage().navigateToNewSchema(softAssert,"Material Master");
		objectService().diwPage().clickOnNewSchema();
		objectService().diwPage().verify_The_Business_Rule_Duplicate_Rule_For_Fields_With_Match_Criteria(softAssert,"Fuzzy",schemaName1);
		softAssert.assertAll();
	}

	@Test
	@Parameters("env")
	public String Duplicate_Rule_For_Fields_With_Exact_Match_Criteria(String env) throws Exception {
		log("Testcase:[QAA-TC-13084 Verify the Business rule -> Duplicate rule for fields with 'Exact Match' criteria");
		log("Pre condition: Dataset must be pre configured");
		String schemaName1 = "AutomateSchema" + common.generateRandomNumber(4);
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().admin_User_SignIn();
		objectService().diwPage().navigateToNewSchema(softAssert,"Material Master");
		objectService().diwPage().clickOnNewSchema();
		objectService().diwPage().verify_The_Business_Rule_Duplicate_Rule_For_Fields_With_Match_Criteria(softAssert,"Exact",schemaName1);
		softAssert.assertAll();
		return schemaName1;
	}

	@Test
	@Parameters("env")
	public void verifyTheUserShouldBeAbleToScheduleTheDIWSchema(String env) throws Exception {
		log("Testcase:[QAA-TC-13640 To verify the user should be able to schedule the DIW schema");
		String schemaName1 = Duplicate_Rule_For_Fields_With_Exact_Match_Criteria(env);
		SoftAssert softAssert = new SoftAssert();
		objectService().diwPage().verifyScheduleDIWSchemaOptionsVisibility(softAssert);
		objectService().diwPage().verifyTheUserShouldBeAbleToScheduleTheDIWSchema(softAssert);
		objectService().diwPage().searchCreatedSchema(schemaName1);
		objectService().diwPage().verifyScheduledIconOfCreatedSchema(softAssert);
		objectService().diwPage().verifyScheduledSchemaDatasetAndBusinessRuleFilters(softAssert);
		softAssert.assertAll();

	}
 
}