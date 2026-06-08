package Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.BasePage;

public class InitialCutoverClassifiacationDataUploadTestCases extends BasePage{
	
	
	@Test(groups = {"core_regression"})
	@Parameters("env")
	public void classificationDataUpload(String env) throws Exception {
		
		log("QAA-TC-592 test case running");
		SoftAssert softAssert = new SoftAssert();
		objectService().loginPage().goToURL(env);
		objectService().loginPage().initiator_SignIn();

		Path currentRelativePath = Paths.get("");
		String currenAbsPath = currentRelativePath.toAbsolutePath().normalize().toString();
		
		String headerDataFilePath = currenAbsPath + "\\HEADERRR.csv";
		String shortDescFilePath = currenAbsPath + "\\short desc enriched.csv";
		String longDescFilePath = currenAbsPath + "\\Long desc enriched.csv";
		String classifiacationDataFilePath = currenAbsPath + "\\Classification data upload test.csv";
		
		String header = "Kopfdaten";
		String shortDesc = "Short Description";
		String longDesc = "Long Description";
		String classifiacation = "Classification Attributes";
		
		
		String headrMapSheetName = "QAA-TC-590-HeaderFieldMappings";
		String shortDescMapSheetName = "QAA-TC-592-ShortDescMappings";
		String longDescMapSheetName = "QAA-TC-592-LongDescMappings";
		String classificationMapSheetName = "QAA-TC-592-ClassificationMap";
		
		
		boolean isInitilizeUpload = true;
		
		//header data upload
		objectService().initialCutoverFunctionality().importTheFileAndClickOnMenuallyMapping(softAssert, headerDataFilePath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, header);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, headrMapSheetName, isInitilizeUpload);
		boolean isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);

		if(isAllrecordUploaded) {
			objectService().initialCutoverFunctionality().verifyUploadedRecordProcessLogsSummeryAndUpdateFile(softAssert, headerDataFilePath);
		}
		
		
		//classification data upload
		//short Description upload
		isInitilizeUpload = false;
		objectService().initialCutoverFunctionality().importTheFileAndClickOnMenuallyMapping(softAssert, shortDescFilePath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, shortDesc);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, shortDescMapSheetName, isInitilizeUpload);
		
		
		//long description file upload
		objectService().initialCutoverFunctionality().uploadMultipleFile(softAssert, longDescFilePath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, longDesc);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, longDescMapSheetName, isInitilizeUpload);
		
		
		//classification data file upload
		isInitilizeUpload = true;
		objectService().initialCutoverFunctionality().uploadMultipleFile(softAssert, classifiacationDataFilePath);
		objectService().initialCutoverFunctionality().selectDatasetHierarchy(softAssert, classifiacation);
		objectService().initialCutoverFunctionality().createHeaderHierarchyAndMdoFieldInMap(softAssert, classificationMapSheetName, isInitilizeUpload);
//		boolean
		isAllrecordUploaded = objectService().initialCutoverFunctionality().verifyInitialUploadLog(softAssert);
		
		objectService().initialCutoverFunctionality().verifySummaryDataOfClassificationDataUpload(softAssert , longDescFilePath, shortDescFilePath);
		
		
		softAssert.assertAll();
		
	}

}
