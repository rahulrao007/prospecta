package Test;

import org.testng.annotations.*;
import org.testng.annotations.Test;
import Utils.BasePage;
import java.awt.*;
import java.io.IOException;

public class ListPageSearchTestcases extends BasePage {


	/**
	 * List Page Search Module
	 * 
	 * @throws InterruptedException
	 * @throws IOException
	 */

	/**1
	 * List View : To verify that user is able to search record based on created on/modified on date in column filter
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifySearchCreatedModifiedOnDateInTheColumnFilter(String env) throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-1/QAA-TC-33");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_AbleToSearch_CreatedModified_On_Date_In_Column_Filter();
	}

	/**
	 * 2
	 * List View : To verify that user is able to search based on Material description, Material group, base unit of measure, industry sector and Material type in column filter
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifySearchBasedOnMaterialDescGroupTypeIndustrySectorBaseUnitOfMeasureInTheColumnFilter(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: QAA-TC-34/QAA-TC-35");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_AbleToSearch_BasedOn_MaterialDesc_Group_Type_Indus_BaseUnitOfMeasure_In_Column_Filter();
	}

	/**--3--**/
	@Test
	@Parameters("env")
	public void verify_Search_Should_Work_For_Dropdown_Type_Field_While_Selecting_a_Value(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: MDMF-TC-6198");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_AbleTo_Search_Should_Work_For_Dropdown_Type_Field_While_Selecting_a_Value();
	}

	/**--4--**/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUserShouldBeAbleToApplyTheFiltersUsingAndIsNotConditions(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: MDMF-TC-6201");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Able_To_Apply_The_Filters_Using_And_IsNot_Conditions();
	}

	/**--5--**/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUserShouldBeAbleToResetFiltersInAdvanceFilterUsingTheResetButton(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: MDMF-TC-6204");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Able_To_Reset_Filters_In_Advance_Filter_Using_The_Reset_Button();
	}

	/**
	 * 6
	 * List View : To verify that the user can apply multiple filters for multiple fields in advance filter search
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUserCanApplyMultipleFiltersForMultipleFieldsInAdvanceFilterSearch(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: QAA-TC-36");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Can_Apply_Multiple_Filters_For_Multiple_Fields_In_Advance_Filter_Search();
	}

	/**--7--**/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUserCanSaveTheFilterAppliedOnDifferentFieldsUsingTheSaveAsButton(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: MDMF-TC-6211/MDMF-TC-6212/MDMF-TC-6213");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Can_Save_The_Filter_Applied_On_Different_Fields_Using_The_Save_As_Button();
	}

	/**--8--**/
	@Test
	@Parameters("env")
	public void verify_User_Can_Cancel_The_Filter_Applied_On_Different_Fields_Using_The_Save_As_Button(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: MDMF-TC-6214");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Can_Cancel_The_Filter_Applied_On_Different_Fields_Using_The_Save_As_Button();
	}

	/**
	 * 9
	 * List View : To verify that user can apply column filter and advance filter at a time and club the searches
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUserCanApplyTheColumnFilterAndAdvancedFilterAtATimeAndClubTheSearches(String env)
			throws InterruptedException, IOException, AWTException, Exception {
		log("Testcase: QAA-TC-37");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Can_Apply_The_Column_Filter_And_Advanced_Filter_At_A_Time_And_Club_The_Searches();
	}

	/**
	 * 10
	 * List View : To verify that column sort functionality is working on list page for fields.
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyColumnSortFunctionalityShouldWorkAsExpectedOnTheListPageForFields(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: QAA-TC-38");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().column_Sort_Functionality_Should_Work_As_Expected_On_The_List_Page_For_Fields();
	}

	/**--11--**/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyTheUserIsAbleToDeleteTheSavedFilter(String env) throws InterruptedException, IOException, Exception {
		log("Testcase: MDMF-TC-6217");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Can_Save_The_Filter_Applied_On_Different_Fields_Using_The_Save_As_Button();
		objectService().listPageSearch().verifyTheUserIsAbleToDeleteTheSavedFilter();
	}

	/**
	 * 12
	 * List View : To verify that the pagination show count should be working fine after applying filters
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyThePaginationShowCountShouldBeWorkingFineAfterApplyingFilters(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: QAA-TC-39");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().verifyThePaginationShowCountShouldBeWorkingFineAfterApplyingFilters();
	}

	/**
	 * 13
	 * List View : To verify that user can search using special characters in 'Manufacturer Part number' field
	 **/
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyUserCanSearchUsingSpecialCharactersInManufacturerPartNumberFilterField(String env)
			throws InterruptedException, IOException, Exception {
		log("Testcase: QAA-TC-90");
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().listPageSearch().user_Can_Search_Using_Special_Characters_In_Manufacturer_Part_Number_Filter_Field();
	}
}
