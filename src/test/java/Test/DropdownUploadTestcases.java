package Test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;

public class DropdownUploadTestcases extends BasePage{
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void verifyDropdownUpload(String env) throws Exception {
		log("Testcase:QAA-TC-797: dropdown upload test case");
		SoftAssert softAssert = new  SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER,"Configuration Tenant");
		objectService().dropdownUploadpage().goToDataTab();
		objectService().dropdownUploadpage().searchDataset("dropdown upload");
		objectService().dropdownUploadpage().editDataset();
		//Header list field
		objectService().dropdownUploadpage().createField("list");
		String randomHeaderSingleSelectListName= objectService().dropdownUploadpage().createHeaderSingleSelectListField();
		objectService().dropdownUploadpage().uploadDropdown("\\\\uploads\\\\myFile.csv");
		objectService().dropdownUploadpage().closeDropdowntab();
		objectService().dropdownUploadpage().createField("list");
		String randomHeaderMultiSelectListName = objectService().dropdownUploadpage().createHeaderMultiSelectListField();
		objectService().dropdownUploadpage().uploadDropdown("\\\\uploads\\\\myFile.csv");
		objectService().dropdownUploadpage().closeDropdowntab();
		//Grid list field
		objectService().dropdownUploadpage().createField("table");
		String randomGridName =	objectService().dropdownUploadpage().namingDropdownGrid();
		objectService().dropdownUploadpage().createField("list");
		objectService().dropdownUploadpage().createField("list");
		//Key field
		String randomGridSingleSelectListName = objectService().dropdownUploadpage().createGridSingleSelectListField(randomGridName);
		objectService().dropdownUploadpage().uploadDropdown("\\\\uploads\\\\myFile.csv");
		objectService().dropdownUploadpage().closeDropdowntab();
		String randomGridMultiSelectListName = objectService().dropdownUploadpage().createGridMultiSelectListield();
		objectService().dropdownUploadpage().uploadDropdown("\\\\uploads\\\\myFile.csv");
		objectService().dropdownUploadpage().closeDropdowntab();
		//Hierarchy list field
		objectService().dropdownUploadpage().clickOnNewHierarchy();
		objectService().dropdownUploadpage().createField("list");
		String randomHierarchySingleSelectListName = objectService().dropdownUploadpage().createHierarchySingleSelectListField();
		objectService().dropdownUploadpage().uploadDropdown("\\\\uploads\\\\myFile.csv");
		objectService().dropdownUploadpage().closeDropdowntab();
		objectService().dropdownUploadpage().createField("list");
		String randomHierarchyMultiSelectListName = objectService().dropdownUploadpage().createHierarchyMultiSelectSingleListField();
		objectService().dropdownUploadpage().uploadDropdown("\\\\uploads\\\\myFile.csv");
		objectService().dropdownUploadpage().closeDropdowntab();
		objectService().dropdownUploadpage().saveEditedFields();
		objectService().dropdownUploadpage().goToNewForm();
		String randomFormName = objectService().dropdownUploadpage().createNewForm();
		String[] headerFieldsToBePuttedOnForm = {randomHeaderSingleSelectListName,randomHeaderMultiSelectListName,randomGridName};
		objectService().dropdownUploadpage().addHeaderFieldsToTheNewForm(headerFieldsToBePuttedOnForm);
		objectService().dropdownUploadpage().dragNewSectionToFormArea();
		String[] hierarchyFieldsToBePuttedOnForm = {randomHierarchySingleSelectListName,randomHierarchyMultiSelectListName};
		objectService().dropdownUploadpage().addHierarchyFieldsToTheNewForm(hierarchyFieldsToBePuttedOnForm);
		objectService().dropdownUploadpage().saveNewForm();
		objectService().dropdownUploadpage().clickCreateNewRecord(randomFormName);
		objectService().dropdownUploadpage().verifyUploadedDropdownValueForSingleSelectHeaderListField(randomHeaderSingleSelectListName,softAssert);
		objectService().dropdownUploadpage().verifyUploadedDropdownValueForMultiSelectHeaderListField(randomHeaderMultiSelectListName,softAssert);
		objectService().dropdownUploadpage().verifyUploadedDropdownValueForSingleSelectGridListField(randomGridSingleSelectListName,softAssert);
		objectService().dropdownUploadpage().verifyUploadedDropdownValueForMultiSelectGridListField(randomGridMultiSelectListName,softAssert);
		objectService().dropdownUploadpage().expandHierarchy1();
		objectService().dropdownUploadpage().verifyUploadedDropdownValueForSingleSelectHieararchyListField(randomHierarchySingleSelectListName,softAssert);
		objectService().dropdownUploadpage().verifyUploadedDropdownValueForMultiSelectHieararchyListField(randomHierarchyMultiSelectListName,softAssert);
		objectService().loginPage().userSignOut();
		softAssert.assertAll();
	}
}
