package Test;
import java.util.*;
import java.util.LinkedHashMap;
import java.util.Map;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Page.ValidationData;
import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import Utils.ResourcesForExcelConnect.ClassTypeExcelFlow;
import Utils.ResourcesForExcelConnect.StaticClassExcelFlow;


public class ClassificationTestCases extends BasePage {

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void configurationOfClassification(String env) throws Exception {
        log("AT85-TC-303,AT85-TC-304,AT85-TC-305");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_ADMIN, "AT85", "QAR Tenant");
        objectService().verifyCRLockingInDeltaSyncPage().clickOnProfileIcon();
        objectService().verifyCRLockingInDeltaSyncPage().clickOnSettingsOption();
        objectService().classificationUiCommonFunctions().clickOnClassificationProfile();
        boolean classTypeExists=objectService().classificationUiCommonFunctions().verifyIfClassExists("Automation ClassType Name");
        if (classTypeExists) {
            objectService().classificationUiCommonFunctions().deleteTheClassType("Automation ClassType Name");
        }

        objectService().classificationUiCommonFunctions().createNewClassType("Automation ClassType","Automation ClassType Name","Material Master");
        objectService().classificationUiCommonFunctions().createClass("Automation Class","Automation description for class","Automation SAP class","Automation ClassType Name");
        objectService().classificationUiCommonFunctions().createdClassIsOpen("Automation ClassType Name","Automation description for class");
        objectService().classificationUiCommonFunctions().createNewCharacteristic("Abrasive_category","Description characteristic","test helptext for automation","100");
        objectService().classificationUiCommonFunctions().verifyHelpText("test helptext for automation",softAssert,"ABRASIVE_CATEGORY");
        objectService().classificationUiCommonFunctions().addLanguageInManageLanguage("Arabic",softAssert,"Arabic","Arabic description","Arabic helpText");
        objectService().classificationUiCommonFunctions().verifyToggleForMultipleValue(softAssert,"ABRASIVE_CATEGORY");
        objectService().classificationUiCommonFunctions().deleteTheClassType("Automation ClassType Name");
        softAssert.assertAll();
    }

    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyValidationsForClassification(String env) throws Exception {
        log("Testcase:AT85-806: Verify validations for classification(AT85-TC-280,AT85-TC-281,AT85-TC-282,AT85-TC-283,AT85-TC-284,AT85-TC-285,AT85-TC-286,AT85-TC-287,AT85-TC-288,AT85-TC-306)");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "Tenant 1");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("simple_two_step_flow");

        //Parent Static Class
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForParent("REQUIRED CHAR TEXT","STATIC CLASS VALIDATION", "Material Master","is a required characteristic", softAssert);
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("REQUIRED CHAR TEXT","TestforRequired");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("STRING DUPLICACY","TestforDuplicacy");
        objectService().classificationUiCommonFunctions().addMultiLineForCharacteristics("STRING DUPLICACY");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("STRING DUPLICACY","TestforDuplicacy");
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForParent("STRING DUPLICACY","STATIC CLASS VALIDATION", "Material Master","Duplicate entries are not allowed. Please enter a unique value.", softAssert);
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("STRING DUPLICACY");
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("STRING DUPLICACY");
        Map<String, ValidationData> characteristicsDataInStaticClass = new LinkedHashMap<>();
        characteristicsDataInStaticClass.put("LENGTH TEXT CHAR", new ValidationData("Test for length validation", "STATIC CLASS VALIDATION", "Material Master", "value exceeds character limit of 10 characters"));
        characteristicsDataInStaticClass.put("NEGATIVE DISABLE", new ValidationData("-12345", "STATIC CLASS VALIDATION", "Material Master", "Negative values are not allowed. Please enter a valid value."));
        characteristicsDataInStaticClass.put("UOM CHAR", new ValidationData("Test UOM CHAR", "STATIC CLASS VALIDATION", "Material Master", "Characteristic UOM CHAR is defined to have a UOM in the taxonomy. Please specify UOM."));
        characteristicsDataInStaticClass.put("UOM NUM", new ValidationData("1234", "STATIC CLASS VALIDATION", "Material Master", "Characteristic UOM NUM is defined to have a UOM in the taxonomy. Please specify UOM."));
        objectService().classificationUiCommonFunctions().verifyCharacteristicsValidationForParentClass(characteristicsDataInStaticClass, softAssert);

        //Parent Dynamic Class
        objectService().classificationUiCommonFunctions().addDynamicClass("Dynamic class");
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForParent("REQUIRED TEXT","Dynamic class", "Material Master","is a required characteristic", softAssert);
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("REQUIRED TEXT","TestforRequired");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("DUPLICACY STRING","TestforDuplicacy");
        objectService().classificationUiCommonFunctions().addMultiLineForCharacteristics("DUPLICACY STRING");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("DUPLICACY STRING","TestforDuplicacy");
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForParent("DUPLICACY STRING","Dynamic class", "Material Master","Duplicate entries are not allowed. Please enter a unique value.", softAssert);
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("DUPLICACY STRING");
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("DUPLICACY STRING");
        Map<String, ValidationData> characteristicsDataInDynamicClass = new LinkedHashMap<>();
        characteristicsDataInDynamicClass.put("LENGTH CHAR TEXT", new ValidationData("Test for length validation", "Dynamic class", "Material Master", "value exceeds character limit of 10 characters"));
        characteristicsDataInDynamicClass.put("DISABLE NEGATIVE", new ValidationData("-12345", "Dynamic class", "Material Master", "Negative values are not allowed. Please enter a valid value."));
        characteristicsDataInDynamicClass.put("CHAR UOM", new ValidationData("Test UOM CHAR", "Dynamic class", "Material Master", "Characteristic CHAR UOM is defined to have a UOM in the taxonomy. Please specify UOM."));
        characteristicsDataInDynamicClass.put("NUM UOM", new ValidationData("1234", "Dynamic class", "Material Master", "Characteristic NUM UOM is defined to have a UOM in the taxonomy. Please specify UOM."));
        objectService().classificationUiCommonFunctions().verifyCharacteristicsValidationForParentClass(characteristicsDataInDynamicClass, softAssert);

        //Child Static Class
        objectService().dataPageUiCommonFunctions().clickOnChildOnTransactionPage("Purchase Info Record");
        String temproraryRecordNumber = objectService().dataPageUiCommonFunctions().getTemporaryChildRecord();
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForChild("REQUIRED CHAR TEXT","STATIC CLASS VALIDATION", "Purchase Info Record",temproraryRecordNumber,"is a required characteristic", softAssert);
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("REQUIRED CHAR TEXT","TestforRequired");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("STRING DUPLICACY","TestforDuplicacy");
        objectService().classificationUiCommonFunctions().addMultiLineForCharacteristics("STRING DUPLICACY");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("STRING DUPLICACY","TestforDuplicacy");
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForChild("STRING DUPLICACY","STATIC CLASS VALIDATION", "Purchase Info Record",temproraryRecordNumber,"Duplicate entries are not allowed. Please enter a unique value.", softAssert);
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("STRING DUPLICACY");
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("STRING DUPLICACY");
        Map<String, ValidationData> characteristicsDataInChildStaticClass = new LinkedHashMap<>();
        characteristicsDataInChildStaticClass.put("LENGTH TEXT CHAR", new ValidationData("Test for length validation", "STATIC CLASS VALIDATION", "Purchase Info Record", "value exceeds character limit of 10 characters"));
        characteristicsDataInChildStaticClass.put("NEGATIVE DISABLE", new ValidationData("-12345", "STATIC CLASS VALIDATION", "Purchase Info Record", "Negative values are not allowed. Please enter a valid value."));
        characteristicsDataInChildStaticClass.put("UOM CHAR", new ValidationData("Test UOM CHAR", "STATIC CLASS VALIDATION", "Purchase Info Record", "Characteristic UOM CHAR is defined to have a UOM in the taxonomy. Please specify UOM."));
        characteristicsDataInChildStaticClass.put("UOM NUM", new ValidationData("1234", "STATIC CLASS VALIDATION", "Purchase Info Record", "Characteristic UOM NUM is defined to have a UOM in the taxonomy. Please specify UOM."));
        objectService().classificationUiCommonFunctions().verifyCharacteristicsValidationForChildClass(characteristicsDataInChildStaticClass,temproraryRecordNumber, softAssert);

        //Child Dynamic Class
        objectService().classificationUiCommonFunctions().addDynamicClass("Dynamic class");
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForChild("REQUIRED TEXT","Dynamic class", "Purchase Info Record",temproraryRecordNumber,"is a required characteristic", softAssert);
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("REQUIRED TEXT","TestforRequired");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("DUPLICACY STRING","TestforDuplicacy");
        objectService().classificationUiCommonFunctions().addMultiLineForCharacteristics("DUPLICACY STRING");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("DUPLICACY STRING","TestforDuplicacy");
        objectService().dataPageUiCommonFunctions().submitButtonOnTransactionScreen();
        objectService().classificationUiCommonFunctions().verifyValidationMessageFormatForChild("DUPLICACY STRING","Dynamic class", "Purchase Info Record",temproraryRecordNumber,"Duplicate entries are not allowed. Please enter a unique value.", softAssert);
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("DUPLICACY STRING");
        objectService().classificationUiCommonFunctions().removeMultiLineForCharacteristics("DUPLICACY STRING");
        Map<String, ValidationData> characteristicsDataInChildDynamicClass = new LinkedHashMap<>();
        characteristicsDataInChildDynamicClass.put("LENGTH CHAR TEXT", new ValidationData("Test for length validation", "Dynamic class", "Purchase Info Record", "value exceeds character limit of 10 characters"));
        characteristicsDataInChildDynamicClass.put("DISABLE NEGATIVE", new ValidationData("-12345", "Dynamic class", "Purchase Info Record", "Negative values are not allowed. Please enter a valid value."));
        characteristicsDataInChildDynamicClass.put("CHAR UOM", new ValidationData("Test UOM CHAR", "Dynamic class", "Purchase Info Record", "Characteristic CHAR UOM is defined to have a UOM in the taxonomy. Please specify UOM."));
        characteristicsDataInChildDynamicClass.put("NUM UOM", new ValidationData("1234", "Dynamic class", "Purchase Info Record", "Characteristic NUM UOM is defined to have a UOM in the taxonomy. Please specify UOM."));
        objectService().classificationUiCommonFunctions().verifyCharacteristicsValidationForChildClass(characteristicsDataInChildDynamicClass,temproraryRecordNumber, softAssert);
        softAssert.assertAll();
    }
    
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyValidationsForClassificationInxFuse(String env) throws Exception {
        log("Testcase:AT85-876: Verify validations for Parent-Child Static and Dynamic classification in xFuse(AT85-TC-355, AT85-TC-356, AT85-TC-357, AT85-TC-358, AT85-TC-359, AT85-TC-360, AT85-TC-361, AT85-TC-362, AT85-TC-363, AT85-TC-364)");
        SoftAssert softAssert = new SoftAssert();
        //open excel connect
        String exlUrl = env + "_exl_cnt";
        objectService().loginPage().goToURL(exlUrl);
        objectService().loginPage().ofc365_Login();
        objectService().onlineExcelConnectPage().openOnlineExcel();
        objectService().onlineExcelConnectPage().jumpToLastWindow();
        objectService().onlineExcelConnectPage().openApplicablePlugin("xFuse"+env, env, softAssert);
        objectService().onlineExcelConnectPage().signInOnMdoAddInWithTenantSelection("AT85", "Automate_AT85_Initiator@yopmail.com", "Welcome#123", "Tenant 1", softAssert);
        objectService().onlineExcelConnectPage().selectFlow("Classification_Validation_Flow_Automation", softAssert);
        //Parent Static Class Validation
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.addValueInCharacteristicsInStaticClass(), softAssert);
        objectService().onlineExcelConnectPage().validateContentOnDifferentEnv("xFuse"+env, softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.extractValidationsFromMessageColumn("Class Validation Automation"), softAssert);
        objectService().classificationUiCommonFunctions().verifyValidationsFromCharacteristics(softAssert);
        //Parent Dynamic Class Validation
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.switchToDifferentSheet("Class Validation Automation","Automationclass",4), softAssert);
		objectService().onlineExcelConnectPage().goToXFuseMdoSelectionSidePanel("xFuse"+env, softAssert);
		objectService().classificationUiCommonFunctions().selectDropdownValueFromRightSectionPanel_WithCheckboxDropDownValues("Dynamic Validation Class");
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.switchToDifferentSheet("Automationclass","CLASS *",4), softAssert);
		objectService().onlineExcelConnectPage().goToXFuseMdoSelectionSidePanel("xFuse"+env, softAssert);
		objectService().classificationUiCommonFunctions().openClassAndCharacteristicsXFuseInterface();
		objectService().classificationUiCommonFunctions().selectAllCharacteristicsInXFuseInterface();
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.addValueInCharacteristicsInDynamicClass("Automationclass"), softAssert);
        objectService().onlineExcelConnectPage().validateContentOnDifferentEnv("xFuse"+env, softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.extractValidationsFromMessageColumn("Automationclass"), softAssert);
        objectService().classificationUiCommonFunctions().verifyValidationsFromCharacteristicsInDynamicClass(softAssert);
        //Child Static Class Validation
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.switchToDifferentSheet("Child Automation Form","ObjectNumber",4), softAssert);
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.addValueInCharacteristicsInChildStaticClass(), softAssert);
        objectService().onlineExcelConnectPage().validateContentOnDifferentEnv("xFuse"+env, softAssert); 
        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.extractValidationsFromMessageColumn("Child Automation Form"), softAssert);
        objectService().classificationUiCommonFunctions().verifyValidationsFromCharacteristicsInChildStaticClass(softAssert);
        //Child Dynamic Class Validation
        // Commenting below lines due to raised bug: https://prospectasoftware.atlassian.net/browse/AT85-955
//        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
//		objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.switchToDifferentSheet("Child Automation Form","AUTOMATIONCHILDCLASS",4), softAssert);
//		objectService().onlineExcelConnectPage().goToXFuseMdoSelectionSidePanel("xFuseQam", softAssert);
//		objectService().classificationUiCommonFunctions().selectDropdownValueForDynamicClass("Dynamic Child Class");
//        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
//        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.switchToDifferentSheet("AUTOMATIONCHILDCLASS","CLASS *",4), softAssert);
//		objectService().onlineExcelConnectPage().goToXFuseMdoSelectionSidePanel("xFuseQam", softAssert);
//		objectService().classificationUiCommonFunctions().openClassAndCharacteristicsXFuseInterface();
//		objectService().classificationUiCommonFunctions().selectAllCharacteristicsInXFuseInterface();
//        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
//        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.addValueInCharacteristicsInDynamicClass("AUTOMATIONCHILDCLASS"), softAssert);
//        objectService().onlineExcelConnectPage().validateContentOnDifferentEnv("xFuseQam", softAssert);
//        objectService().onlineExcelConnectPage().openAutomateTab(softAssert);
//        objectService().onlineExcelConnectPage().writeAndRunScript(StaticClassExcelFlow.extractValidationsFromMessageColumn("AUTOMATIONCHILDCLASS"), softAssert);
//        objectService().classificationUiCommonFunctions().verifyValidationsFromCharacteristicsInChildDynamicClass(softAssert);
        softAssert.assertAll();
    }
    
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifyClassificationDataSubmissionFromTransactionPage(String env) throws Exception {
        log("Testcase:AT85-TC-326, AT85-TC-327, AT85-TC-329, AT85-TC-365: Verify new UI for classification");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "QAR Tenant");
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Donottouchautomationflow");
        String AutomateNumber=objectService().changeRequestLockingOnUiPage().fillValuesInFields();
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("Aerator SUrface","TESTFORAERATOR");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("Truck","TESTFORTRUCK");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("TRUCK ONE","TESTFORTRUCKONE");
        objectService().classificationUiCommonFunctions().enterDropdownDataInCharacteristics("BUS","AIR","05--AIR");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("PUMP","TESTFORPUMP");
        objectService().classificationUiCommonFunctions().enterDropdownDataInCharacteristics("MUG","TEST","01--TEST1");
        objectService().classificationUiCommonFunctions().selectDynamicClass("THIRDCLASS");
        objectService().classificationUiCommonFunctions().enterDataIntoSomeCharacteristics("TIME","TESTFORTIME");
        objectService().classificationUiCommonFunctions().addMultiLineForCharacteristics("TIME");
        objectService().classificationUiCommonFunctions().addMultiLineCharacteristic("TIME","TESTTIME2");
        objectService().recCreationTransactionUiCommonFunctions().submitButtonOnTransactionScreen();
        String createdRecordNumber = objectService().dataPageUiCommonFunctions().searchRecordInListPage(AutomateNumber);
        objectService().countUpdateTaskFolderVerificationPage().goToHomeTab();
        objectService().taskPageUiCommonFunctions().goToDifferentTasksTab("Inbox");
        objectService().taskPageUiCommonFunctions().searchCreatedRecordInCurrentTasksTabOnHomePage(createdRecordNumber);
        objectService().taskPageUiCommonFunctions().operationOnRecordFromElipicesIconMenu(createdRecordNumber,"Approve");
        Map<String, List<String>> expectedValues = new HashMap<>();
        expectedValues.put("Aerator SUrface", List.of("TESTFORAERATOR"));
        expectedValues.put("Truck", List.of("TESTFORTRUCK"));
        expectedValues.put("TRUCK ONE", List.of("TESTFORTRUCKONE"));
        expectedValues.put("BUS", List.of("05--AIR"));
        expectedValues.put("PUMP", List.of("TESTFORPUMP"));
        expectedValues.put("MUG", List.of("01--TEST1"));
       expectedValues.put("TIME",List.of("TESTFORTIME","TESTTIME2"));
        objectService().summaryPageUiCommonFunctions().verifyDataOnSummaryScreenForClassificationClasses(expectedValues, softAssert);
        objectService().recCreationTransactionUiCommonFunctions().approveSucessfullyTheRecord();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().searchRecordInListPage(createdRecordNumber);
        objectService().dataPageUiCommonFunctions().openSummaryPage(createdRecordNumber,"Donottouchautomationflow");
        objectService().summaryPageUiCommonFunctions().verifyDataOnSummaryScreenForClassificationClasses(expectedValues, softAssert);
        softAssert.assertAll();
    }
    
    @Test(groups = {"core_regression"})
    @Parameters("env")
    public void verifySyncNowForClass(String env) throws Exception {
        log("To verify Sync Now funtionality for Classes[AT85-1053]:AT85-TC-266, AT85-TC-267, AT85-TC-268, AT85-TC-269, AT85-TC-270, AT85-TC-271, AT85-TC-272, AT85-TC-276, AT85-TC-277, AT85-TC-278, AT85-TC-279");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().launchApplication(env);
        objectService().loginPage().user_Login(UserLoginRole.AT85_INITIATOR, "AT85", "Tenant 1");
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().classificationUiCommonFunctions().clickOnClassificationProfile();
        objectService().classificationUiCommonFunctions().searchClassOrClassType("AUTOMATION_CLASS");
        objectService().classificationUiCommonFunctions().clickOnAutomationClass();
        objectService().classificationUiCommonFunctions().clickOnCharacteristicsDetails();
        objectService().classificationUiCommonFunctions().checkAnyCharacteristicsArePresentIfPresentThenDelete(softAssert);
        objectService().classificationUiCommonFunctions().clickOnSyncNow(softAssert);
        objectService().settingUiCommonFunctions().goToHomePageFromSettingsPage();
        objectService().jobsUiCommonFunctions().clickOnJob();
        objectService().jobsUiCommonFunctions().verifyJobProcessMessageAndStatus("AUTOMATION_CLASS", softAssert);
        objectService().jobsUiCommonFunctions().closeJobSection();
        objectService().settingUiCommonFunctions().goToSettingPagFromHompage(softAssert);
        objectService().classificationUiCommonFunctions().clickOnClassificationProfile();
        objectService().classificationUiCommonFunctions().searchClassOrClassType("AUTOMATION_CLASS");
        objectService().classificationUiCommonFunctions().clickOnAutomationClass();
        objectService().classificationUiCommonFunctions().clickOnCharacteristicsDetails();
        objectService().classificationUiCommonFunctions().verifyCharacteristicsAreVisible("CHARACTERISTIC_SYNC");
        objectService().classificationUiCommonFunctions().changeLanguageInClassification("German");
        objectService().classificationUiCommonFunctions().verifyCharacteristicsAreVisible("CHARACTERISTIC_GERMAN");
        objectService().classificationUiCommonFunctions().searchCharacteristicsInClassification("CONN_CRASH_BEAM");
        objectService().classificationUiCommonFunctions().openDropdownValues();
        objectService().classificationUiCommonFunctions().verifyDropdownAndMultilingualValueInCharacteristics("No","No_German",softAssert);
        softAssert.assertAll();
    }
    
}