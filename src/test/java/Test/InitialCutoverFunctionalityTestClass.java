package Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import javax.swing.*;

public class InitialCutoverFunctionalityTestClass extends BasePage {


	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void importTheFileAndMapTheFieldManuallyTest(String env) throws Exception {
		log("QAA-TC-740/QAA-TC-590");
		SoftAssert softAssert = new SoftAssert();

		Path currentRelativePath = Paths.get("");
		String currenAbsPath = currentRelativePath.toAbsolutePath().normalize().toString();

		String headerSheetpath = currenAbsPath+"\\Headerv2.csv";
		String plantSheetpath = currenAbsPath+"\\Planttt.csv";
		String valuationSheetPath = currenAbsPath+"\\MBEWW.csv";
		String storageSheetPath = currenAbsPath+"\\MARD new.csv";

		String header = "Kopfdaten";
		String plant = "Plant Data";
		String valuation = "Valuation Data";
		String storage = "Storage Data";

		String headrMapSheetName = "QAA-TC-590-HeaderFieldMappings";
		String plantMapSheetName = "QAA-TC-590-PlantFieldMappings";
		String valuationMapSheetName = "QAA-TC-590-ValueFieldMapping";
		String storageMapSheetName = "QAA-TC-590-StorageFieldMaping";
		String searchRecord = "";
		
		
		boolean isInitilizeUpload = true;

		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		//Upload header data
		objectService().initialCutoverFunctionality().importTheFileAndClickOnMenuallyMapping(softAssert, headerSheetpath);
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, headerSheetpath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, header);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetName, isInitilizeUpload);
		boolean isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if(isAllrecordUploaded) {
			searchRecord = objectService().initialCutoverFunctionality().verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, headerSheetpath);
		}


		//Upload plant data
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, plantSheetpath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, plant);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, plantMapSheetName, isInitilizeUpload);
		isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if(isAllrecordUploaded) {
			objectService().initialCutoverFunctionality().verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, plantSheetpath);
		}


		//Upload valuation data
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, valuationSheetPath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, valuation);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, valuationMapSheetName, isInitilizeUpload);
		isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if(isAllrecordUploaded) {
			objectService().initialCutoverFunctionality().verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, valuationSheetPath);
		}


		//Upload storage data
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, storageSheetPath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, storage);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, storageMapSheetName, isInitilizeUpload);
		isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if(isAllrecordUploaded) {
			objectService().initialCutoverFunctionality().verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, storageSheetPath);
		}


		softAssert.assertAll();
		changeProcessOnInitialCutoverRecordTestCase(env, searchRecord);
	}


	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void changeProcessOnInitialCutoverRecordTestCase(String env, String recordNumber) throws Exception {
		log("Test case - [QAA-TC-740]");
		SoftAssert softAssert = new SoftAssert();
		
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		
		objectService().initialCutoverFunctionality().changeProcessOnInitialCutoverRecord(softAssert, recordNumber);
		
		objectService().initialCutoverFunctionality().verifySummeryForCutoverChangeRecord(softAssert, recordNumber);
		softAssert.assertAll();
	}

	@Test(groups = { "core_regression" })
	@Parameters({"env"})
	public void importTheFileAndMapTheFieldManuallyTestExcel(String env) throws Exception {
		log("running");
		SoftAssert softAssert = new SoftAssert();

		Path currentRelativePath = Paths.get("");
		String currenAbsPath = currentRelativePath.toAbsolutePath().normalize().toString();

		String headerSheetpath = currenAbsPath + "\\Headerv2.csv";
		String plantSheetpath = currenAbsPath + "\\Planttt.csv";
		String valuationSheetPath = currenAbsPath + "\\MBEWW.csv";
		String storageSheetPath = currenAbsPath + "\\MARD new.csv";

		String header = "Kopfdaten";
		String plant = "Plant Data";
		String valuation = "Valuation Data";
		String storage = "Storage Data";

		String headrMapSheetName = "QAA-TC-590-HeaderFieldMappings";
		String plantMapSheetName = "QAA-TC-590-PlantFieldMappings";
		String valuationMapSheetName = "QAA-TC-590-ValueFieldMapping";
		String storageMapSheetName = "QAA-TC-590-StorageFieldMaping";
		String recordNumber = "";

		boolean isInitilizeUpload = true;

		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn(); // Upload header data //
		objectService().initialCutoverFunctionality().importTheFileAndClickOnMenuallyMapping(softAssert,
				headerSheetpath);
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, headerSheetpath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, header);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert,
				headrMapSheetName, isInitilizeUpload);
		boolean isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if (isAllrecordUploaded) {
			recordNumber = objectService().initialCutoverFunctionality()
					.verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, headerSheetpath);
		}

		// Upload plant data
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, plantSheetpath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, plant);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert,
				plantMapSheetName, isInitilizeUpload);
		isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if (isAllrecordUploaded) {
			objectService().initialCutoverFunctionality()
					.verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, plantSheetpath);
		}

		// Upload valuation data
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, valuationSheetPath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, valuation);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert,
				valuationMapSheetName, isInitilizeUpload);
		isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if (isAllrecordUploaded) {
			objectService().initialCutoverFunctionality()
					.verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, valuationSheetPath);
		}

		// Upload storage data
		objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, storageSheetPath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, storage);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert,
				storageMapSheetName, isInitilizeUpload);
		isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if (isAllrecordUploaded) {
			objectService().initialCutoverFunctionality()
					.verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, storageSheetPath);
		}

		String exlUrl = env + "_exl_cnt";
		objectService().loginPage().goToURL(exlUrl);
		objectService().loginPage().ofc365_Login();
		objectService().onlineExcelConnectPage().openOnlineExcel();
		objectService().onlineExcelConnectPage().jumpToWindow(1);
		objectService().onlineExcelConnectPage().openApplicablePlugin("xFuseQar", env, softAssert);
		objectService().onlineExcelConnectPage().signInOnMdoAddIn("autoqa", UserLoginRole.EXCELINITIATOR, softAssert);
		objectService().onlineExcelConnectPage().selectFlow("Quick Integration", softAssert);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().clickImportData(softAssert);
		objectService().onlineExcelConnectPage().applySapNumberFilterSapNumber(softAssert, recordNumber);
		objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		boolean addNewPlant = objectService().onlineExcelConnectPage().initialCutoverOldValuesValues(softAssert);
		objectService().onlineExcelConnectPage().validateAndSubmitContent(softAssert);
		objectService().onlineExcelConnectPage().deleteAllCookies();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();
		objectService().onlineExcelConnectPage().verify_After_Excel_initialCutover(addNewPlant, softAssert);

		softAssert.assertAll();
	}

	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void  VerifyColumnHeadersMatchSelectedFields(String env) throws Exception {
	    log("Testcase: AT85-TC-193 ");
	    SoftAssert softAssert = new SoftAssert();
	    objectService().loginPage().launchApplication(env);
	    objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
	    Path currentRelativePath = Paths.get("");
		String currenAbsPath = currentRelativePath.toAbsolutePath().normalize().toString();

		String headerSheetpath = currenAbsPath + "\\MatHedaerdata50k.csv";
		String headerSheetpathNew = currenAbsPath + "\\MatHedaerdata50k_Copy.csv";
		String headerSheetpathPlantValidation = currenAbsPath + "\\Materialplantsheet (1).csv";
		
		String valuationMapSheetNameNew = currenAbsPath + "\\Materialvaldata (1).csv";
		
		String headerSheetpathSpecialCharacter = currenAbsPath + "\\SpecialCharacter.csv";
		String headerSheetpathValidationMessage = currenAbsPath + "\\validationmessagesheet.csv";
		String header = "Header Data";
		String plant = "Plant Data";
		String valuation="Valuation Data";
		String headrMapSheetName = "HeaderSheet AT85-TC-203";
		String headrMapSheetNames = "copyOfHeaderSheetAT85-TC-203";
		String headrMapSheetPlant = "Plantsheet AT85-TC-227";
		String headrMapSheetValue = "ValautionSheet AT85-TC-227";

    	
//
	    objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		 objectService().settingUiCommonFunctions().goToOrganizationPage();
		 objectService().settingUiCommonFunctions().goToDataManagementPage();
		 
		 objectService().settingUiCommonFunctions().searchAndImportDataOnDataManagementPage("Material Master");
	    objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, headerSheetpath);
	    objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, header);
	    objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetName, true);
	    objectService().initialCutoverFunctionality().verifyInitialUploadLogForUser();
	    objectService().initialCutoverFunctionality().initialCutoverStaticFilter(" COMPLETED");
	    objectService().initialCutoverFunctionality().clickOnImportedByIntialCutover("AT85 Admin");
	    objectService().initialCutoverFunctionality().verifyImportedBy("AT85 Admin",softAssert);
//	    objectService().initialCutoverFunctionality().verifyStatus(softAssert);
	    
	    objectService().initialCutoverFunctionality().pagination();
	    objectService().initialCutoverFunctionality().closeSheetForInitial();
		objectService().dataPageUiCommonFunctions().goToDataTab();
	    objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
	   
	    objectService().initialCutoverFunctionality().verifyProcessLog(headerSheetpath);
////	    
//////	    //Changed Csv file has uploaded
////   
	    objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		 objectService().settingUiCommonFunctions().goToOrganizationPage();
		 objectService().settingUiCommonFunctions().goToDataManagementPage();
		 
		 objectService().settingUiCommonFunctions().searchAndImportDataOnDataManagementPage("Material Master");
	    objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, headerSheetpathNew);
	    objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, header);
	    objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetNames, true);
	    objectService().initialCutoverFunctionality().verifyInitialUploadLogForUser();
	    
	    
	    objectService().initialCutoverFunctionality().pagination();
	    objectService().initialCutoverFunctionality().closeSheetForInitial();
		objectService().dataPageUiCommonFunctions().goToDataTab();
	    objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
//	   
	    objectService().initialCutoverFunctionality().verifyProcessLog(headerSheetpathNew);
////	    
////	    //FOR PLANT
////	   
		 objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		 objectService().settingUiCommonFunctions().goToOrganizationPage();
		 objectService().settingUiCommonFunctions().goToDataManagementPage();
		 
		 objectService().settingUiCommonFunctions().searchAndImportDataOnDataManagementPage("Material Master");
		 
		
	    objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, headerSheetpathPlantValidation);
	    objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, plant);
	    objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetPlant, true);
	    objectService().initialCutoverFunctionality().verifyInitialUploadLogForUser();




	    objectService().initialCutoverFunctionality().pagination();
	    objectService().initialCutoverFunctionality().closeSheetForInitial();
//	   
////	    
////	    
////	    //AT85-TC-227   Multiple Hierarchy 
////		
	     objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		 objectService().settingUiCommonFunctions().goToOrganizationPage();
		 objectService().settingUiCommonFunctions().goToDataManagementPage();
		 
		 objectService().settingUiCommonFunctions().searchAndImportDataOnDataManagementPage("Material Master");
	    objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, valuationMapSheetNameNew);
	    objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, valuation);
    objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetValue, true);
    objectService().initialCutoverFunctionality().verifyInitialUploadLogForUser();
	    
	    objectService().initialCutoverFunctionality().pagination();
	    objectService().initialCutoverFunctionality().closeSheetForInitial();
    objectService().dataPageUiCommonFunctions().goToDataTab();
	    objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
	   
	    objectService().initialCutoverFunctionality().verifyProcessLog(headerSheetpathPlantValidation);
//	    
////    
////	    
////	    
////	    
////	    
////	    //Csv containing space result validation error AT85-TC-202,AT85-TC-197s
//////	    
	    objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		 objectService().settingUiCommonFunctions().goToOrganizationPage();
		 objectService().settingUiCommonFunctions().goToDataManagementPage();
//		 
		 objectService().settingUiCommonFunctions().searchAndImportDataOnDataManagementPage("Material Master");
////		 
////		
      objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, headerSheetpathSpecialCharacter);
	    objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert,header );
	    objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetName, true);
	    objectService().initialCutoverFunctionality().verifyInitialUploadLogForUser();

	    objectService().initialCutoverFunctionality().validationMessageForWrongCsvFile(softAssert);
////	    
	    objectService().initialCutoverFunctionality().validationMessageText(softAssert);
////	    	    
	    objectService().initialCutoverFunctionality().pagination();
	    objectService().initialCutoverFunctionality().closeSheetForInitial();
	    
	    
	    
	    
	    
//	    AT85-TC-228
	    
	    objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
		 objectService().settingUiCommonFunctions().goToOrganizationPage();
		 objectService().settingUiCommonFunctions().goToDataManagementPage();
//		 
		 objectService().settingUiCommonFunctions().searchAndImportDataOnDataManagementPage("Material Master");
////		 
////		
     objectService().materialMaster().importTheFileAndClickOnMenuallyMapping1(softAssert, headerSheetpathValidationMessage);
	    objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert,plant );
	    objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetPlant, true);
	    objectService().initialCutoverFunctionality().verifyInitialUploadLogForUser();

	    objectService().initialCutoverFunctionality().validationMessageForWrongCsvFile(softAssert);
////	    
	    objectService().initialCutoverFunctionality().validationMessageTextForWrongCharacter(softAssert);
////	    	    
	    objectService().initialCutoverFunctionality().pagination();
	    objectService().initialCutoverFunctionality().closeSheetForInitial();
	    
	    
	    
	    softAssert.assertAll();
	    
	}
}
	   
	    
	    
	    

