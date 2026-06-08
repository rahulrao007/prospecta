package Page;

import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.TransformationRules;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

import com.itextpdf.layout.element.Div;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;

import static org.testng.Assert.assertEquals;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DaxeTransformationPage extends Locators {

	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	TransformationRules transformationRules;
	CreationOfParentWithChild creationOfParentWithChild;

	public DaxeTransformationPage(WebDriver driver) throws FileNotFoundException {
		super(driver);
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		transformationRules = new TransformationRules();
		creationOfParentWithChild = new CreationOfParentWithChild();

	}

	public void transformation_In_Daxe_Flow_at_Initiator() throws IOException, InterruptedException, Exception {
		common.waitUntilElementToBeVisible(dataTab);
		common.jsClick(dataTab);
		common.log("Click on Data Tab");
		common.pause(10);

		common.waitUntilElementToBeVisible(materialMaster);
		common.jsClick(materialMaster);
		common.log("Click on Material Master Data Tab");

		common.waitUntilElementToBeVisible(newRecordBtn);
		common.log("Click on New Record Button");
		common.jsClick(newRecordBtn);
		common.pause(30);

		common.waitUntilElementToBeVisible(daxeTransformationFlow);
		common.log("Click on DAXE Transformation Flow");
		common.jsClick(daxeTransformationFlow);
		common.pause(30);

		common.waitUntilElementToBeVisible(materialType);
	}

	public void fill_Daxe_Data_Conditions_At_Initiator(SoftAssert softAssert) throws IOException {
		common.log("Inside fill_daxe_data_on_transaction_screen");
		@SuppressWarnings("static-access")
		ArrayList<String> getMaterialType = common.getColumnDataComponentTestData("QAA-TC-442", "Material Type");
		common.pause(20);
		common.log("Fill Material type");
		common.type(materialType, getMaterialType.get(0));
		common.pause(10);
		common.jsClick(sparePartOption);
		common.pause(5);
		String materialTypeValue = common.findElement(materialType).getAttribute("value");
		creationOfParentWithChild.setMaterialType(materialTypeValue);
		common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());
		// material group
		@SuppressWarnings("static-access")
		ArrayList<String> getMaterialGroup = common.getColumnDataComponentTestData("QAA-TC-442", "Material Group");
		common.pause(10);
		common.log("Select Material Group");
		common.log("Get Material Group from Excel: " + getMaterialGroup.get(0));
		common.type(materialGroup, getMaterialGroup.get(0));
		common.pause(10);
		common.findElement(materialGroup).sendKeys(Keys.DOWN);
		common.findElement(materialGroup).sendKeys(Keys.ENTER);
		common.pause(5);
		String materialGroupValue = common.findElement(materialGroup).getAttribute("value");
		creationOfParentWithChild.setMaterialGroup(materialGroupValue);
		common.log("Value under Material Group is " + creationOfParentWithChild.getMaterialGroup());
		
		// class
		@SuppressWarnings("static-access")
		ArrayList<String> getClassField = common.getColumnDataComponentTestData("QAA-TC-442", "Class");
		common.log("Select Class");
		common.type(classField, getClassField.get(0));
		common.pause(20);
		common.findElement(classField).sendKeys(Keys.DOWN);
		common.findElement(classField).sendKeys(Keys.ENTER);
		String getClassValue = common.findElement(classField).getAttribute("value");
		creationOfParentWithChild.setMaterialClass(getClassValue);
		common.log("Value under Class Field is " + creationOfParentWithChild.getMaterialClass());

		// color
		@SuppressWarnings("static-access")
		ArrayList<String> getAttColor = common.getColumnDataComponentTestData("QAA-TC-442", "color");
		common.log("Select Class attribute color");
		common.pause(15);
		common.jsClick(attColor);
		common.log("Get Class attribute color from Excel: " + getAttColor.get(0));
		common.type(attColor, getAttColor.get(0));
		common.pause(10);
		common.findElement(attColor).sendKeys(Keys.DOWN);
		common.findElement(attColor).sendKeys(Keys.ENTER);
		common.pause(15);
		String getClassAttColor = common.findElement(attColor).getAttribute("value");
		creationOfParentWithChild.setAttributeColor(getClassAttColor);
		common.log("Value under Attribute Color Field is " + creationOfParentWithChild.getAttributeColor());

		// length
		@SuppressWarnings("static-access")
		ArrayList<String> getAttLength = common.getColumnDataComponentTestData("QAA-TC-442", "Length");
		common.log("Select Class attribute Length");
		common.findElementBy(attLength, "Click on view dropdown icon").click();
		creationOfParentWithChild.setInitialTypeValue(getAttLength.get(0));
		common.log("Get Class attribute Length from Excel: " + getAttLength.get(0));
		common.findElement(attLength).sendKeys(getAttLength.get(0));
		common.pause(15);

		// Type
		@SuppressWarnings("static-access")
		ArrayList<String> getAttype = common.getColumnDataComponentTestData("QAA-TC-442", "Type");
		common.log("Select Class attribute type");
		common.findElement(attType).click();
		common.log("Get Class attribute type from Excel: " + getAttype.get(0));
		common.type(attType, getAttype.get(0));
		common.pause(30);
		common.findElement(attType).sendKeys(Keys.DOWN);
		common.findElement(attType).sendKeys(Keys.ENTER);
		common.pause(15);
		String getClassAttType = common.findElement(attType).getAttribute("value");
		creationOfParentWithChild.setAttributeType(getClassAttType);
		common.log("Value under Attribute type Field is " + creationOfParentWithChild.getAttributeType());

		// Industry Sector
		ArrayList<String> getIndustrySectorField = common.getColumnDataComponentTestData("QAA-TC-442",
				"Industry Sector");
		common.findElement(industrySec).sendKeys(getIndustrySectorField.get(0));
		common.pause(15);
		common.findElement(industrySec).sendKeys(Keys.DOWN);
		common.findElement(industrySec).sendKeys(Keys.ENTER);
		String getValueOfIndusrysecField = common.findElement(industrySec).getAttribute("value");
		creationOfParentWithChild.setIndustrySector(getValueOfIndusrysecField);
		common.log("Value under Industry_sector Field is " + creationOfParentWithChild.getIndustrySector());
		common.pause(30);

		// Manufacture part number
		common.waitUntilElementToBeVisible(manufacturerPartNum);
		ArrayList<String> getManufact = common.getColumnDataComponentTestData("QAA-TC-442", "Manufacture Part number");
		creationOfParentWithChild.setManufacturePartNumber(getManufact.get(0));
		;
		common.findElement(manufacturerPartNum).sendKeys(creationOfParentWithChild.getManufacturePartNumber());
		common.log("Get Manufacture part number Value: " + getManufact.get(0));
		String getManhufactValue = common.findElement(manufacturerPartNum).getAttribute("value");
		common.log("Value under Manufacture part number is " + getManhufactValue);
		common.pause(30);

		// Automation Number
		common.log("Enter Automation Number");
		String automationNumberValue = common.generateRandomNumber(8);
		common.log("Automation Number value " + automationNumberValue);
		common.findElement(automationNumber).sendKeys(automationNumberValue);
		creationOfParentWithChild.setAutomationNumber(automationNumberValue);
		common.pause(5);

		// No of GRP slip decimal field
		ArrayList<String> getNoOfGrSlip = common.getColumnDataComponentTestData("QAA-TC-442", "Number of GR slips1");
		creationOfParentWithChild.setNoOfGrSlip(getNoOfGrSlip.get(0));
		common.findElement(numberOfGrSlip).sendKeys(creationOfParentWithChild.getNoOfGrSlip());
		common.log("Get NoGrpSlip decimal number Value: " + getNoOfGrSlip.get(0));
		String getNoOfGrSlipValue = common.findElement(numberOfGrSlip).getAttribute("value");
		common.log("Value under NoOfGrSlip decimal field is " + getNoOfGrSlipValue);
		common.pause(30);

		// Base unit of measure
		common.waitUntilElementToBeVisible(basicUnitOfMeasureInputField);
		ArrayList<String> getBasicUnitOfMeasureField = common.getColumnDataComponentTestData("QAA-TC-442",
				"Base unit of measure");
		common.findElement(basicUnitOfMeasureInputField).sendKeys(getBasicUnitOfMeasureField.get(0));
		common.pause(15);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.DOWN);
		common.findElement(basicUnitOfMeasureInputField).sendKeys(Keys.ENTER);
		String getValueOfBasicUnitField = common.findElement(basicUnitOfMeasureInputField).getAttribute("value");
		creationOfParentWithChild.setBasicUnitOfMeasure(getValueOfBasicUnitField);
		common.log("Value under Basic Unit of measure Field is " + creationOfParentWithChild.getBasicUnitOfMeasure());
		common.pause(30);

	}

	public String fill_Plant_Data_At_Initiator(SoftAssert softAssert) throws IOException {
		common.log("-- Filling plant data --");
		common.log("Select plant value");

		 common.waitUntilElementToBeVisible(plantDataTreeIcon);
	        common.log("Click on Plant Data tree icon");
	        common.jsClick(plantDataTreeIcon);
	        common.pause(30);
	        common.waitUntilElementToBeVisible(Plant0001HierarchyLabel);

	        if (common.isElementDisplayed(disabled0002PlantHierarchy)) {
	            common.log("<b>Verified existing plant 0002 hierarchy is disabled</b>");
	        }
	        common.log("Add new plant 0001 and apply it");
	        common.waitUntilElementToBeVisible(plant0001Plus);
	        common.findElement(plant0001Plus).click();
	        common.pause(10);

		// MRP Type
		common.log("Select MRP type");
		common.waitUntilElementToBeVisible(mrpTypeInputField);
		common.pause(10);
		ArrayList<String> getMRPTypeField = common.getColumnDataComponentTestData("QAA-TC-442", "MRP Type");
		common.findElement(mrpTypeInputField).sendKeys(getMRPTypeField.get(0));
		common.pause(15);
		common.findElement(mrpTypeInputField).sendKeys(Keys.DOWN);
		common.findElement(mrpTypeInputField).sendKeys(Keys.ENTER);
		String getValueOfMRPType = common.findElement(mrpTypeInputField).getAttribute("value");
		creationOfParentWithChild.setMrpType(getValueOfMRPType);
		common.log("Value under MRP type of Field is " + creationOfParentWithChild.getMrpType());
		common.pause(10);

		// Abc Indicator
		common.log("Select Abc indicator");
		common.waitUntilElementToBeVisible(textABCIndicator);
		common.pause(10);
		ArrayList<String> getABCIndicatorField = common.getColumnDataComponentTestData("QAA-TC-442", "ABC Indicator");
		common.findElement(textABCIndicator).sendKeys(getABCIndicatorField.get(0));
		common.pause(15);
		common.findElement(textABCIndicator).sendKeys(Keys.DOWN);
		common.findElement(textABCIndicator).sendKeys(Keys.ENTER);
		String getValueOfAbcIndicator = common.findElement(textABCIndicator).getAttribute("value");
		creationOfParentWithChild.setaBCIndicator(getValueOfAbcIndicator);
		common.log("Value under ABC indicator of Field is " + creationOfParentWithChild.getaBCIndicator());
		common.pause(10);

		// Procurement Type
		common.log("Select ProcurementType");
		common.waitUntilElementToBeVisible(procurementTypeFieldInput);
		common.pause(10);
		ArrayList<String> getProcuTypeField = common.getColumnDataComponentTestData("QAA-TC-442", "Procurement Type");
		common.findElement(procurementTypeFieldInput).sendKeys(getProcuTypeField.get(0));
		common.pause(15);
		common.findElement(procurementTypeFieldInput).sendKeys(Keys.DOWN);
		common.findElement(procurementTypeFieldInput).sendKeys(Keys.ENTER);
		String getValueOfProcuType = common.findElement(procurementTypeFieldInput).getAttribute("value");
		creationOfParentWithChild.setProcuType(getValueOfProcuType);
		common.log("Value under Procurement Field is " + creationOfParentWithChild.getProcuType());
		common.pause(10);

		// MRP Group
		common.log("Select MRP Group");
		common.waitUntilElementToBeVisible(mrpGroupInputField);
		common.pause(10);
		ArrayList<String> getMrpGrpField = common.getColumnDataComponentTestData("QAA-TC-442", "MRP Group");
		common.findElement(mrpGroupInputField).sendKeys(getMrpGrpField.get(0));
		common.pause(15);
		common.findElement(mrpGroupInputField).sendKeys(Keys.DOWN);
		common.findElement(mrpGroupInputField).sendKeys(Keys.ENTER);
		String getValueOfMrpGrp = common.findElement(mrpGroupInputField).getAttribute("value");
		creationOfParentWithChild.setMrpGroup(getValueOfMrpGrp);
		common.log("Value under MRP Group Field is " + creationOfParentWithChild.getMrpGroup());
		common.pause(10);

		// MRP Controller
		common.log("Select MRP controller");
		common.waitUntilElementToBeVisible(mrpControllerInputField);
		common.pause(10);
		ArrayList<String> getMrpControl = common.getColumnDataComponentTestData("QAA-TC-442", "MRP Controller");
		common.findElement(mrpControllerInputField).sendKeys(getMrpControl.get(0));
		common.waitUntilElementToBeVisible(JohnSmithOption).click();
		String getValueOfMrpControl = common.findElement(mrpControllerInputField).getAttribute("value");
		creationOfParentWithChild.setMrpController(getValueOfMrpControl);
		common.log("Value under Mrp Controller Field is " + creationOfParentWithChild.getMrpController());
		common.pause(10);

		// Planning time fence
		ArrayList<String> getPlanTime = common.getColumnDataComponentTestData("QAA-TC-442", "Planning Time Fence");
		creationOfParentWithChild.setPlanTime(getPlanTime.get(0));
		common.findElement(planingTimeFence).sendKeys(creationOfParentWithChild.getPlanTime());
		common.log("Get Planning time fence Value: " + getPlanTime.get(0));
		String getPlanTimeValue = common.findElement(planingTimeFence).getAttribute("value");
		common.log("Value under planning time fence field is " + getPlanTimeValue);
		common.pause(10);

		// Planning Cycle
		ArrayList<String> getPlanCycle = common.getColumnDataComponentTestData("QAA-TC-442", "Planning Cycle");
		creationOfParentWithChild.setPlanCycle(getPlanCycle.get(0));
		common.findElement(planingCycleField).sendKeys(creationOfParentWithChild.getPlanCycle());
		common.log("Get Planning Cycle Value: " + getPlanCycle.get(0));
		String getPlanCycleValue = common.findElement(planingCycleField).getAttribute("value");
		common.log("Value under planning cycle field is " + getPlanCycleValue);
		common.pause(10);

		// Reorder Point
		ArrayList<String> getReorderPoint = common.getColumnDataComponentTestData("QAA-TC-442", "Reorder Point");
		creationOfParentWithChild.setReorderPoint(getReorderPoint.get(0));
		common.findElement(reorderPointField).sendKeys(creationOfParentWithChild.getReorderPoint());
		common.log("Get Reorder Point Value: " + getReorderPoint.get(0));
		String getReorderPointValue = common.findElement(reorderPointField).getAttribute("value");
		common.log("Value under Reorder Point field is " + getReorderPointValue);
		common.pause(10);

		// submit
		common.log("Click on submit button");
		common.jsClick(submitBtn);
		common.pause(30);

		common.waitUntilElementToBeClickable(dataTab);
		common.log("Data tab verified");
		dataTab.click();
		common.pause(10);
		common.waitUntilElementToBeVisible(viewDropDownIcon);
		if (!common.isElementDisplayed(defaultView)) {

			common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
			common.pause(2);
			common.findElementBy(defaultViewOption, "Click on Default view option").click();
			common.pause(10);
		}
		common.pause(10);
		common.findElementBy(searchPlaceHolder,
				"Search new created record: " + creationOfParentWithChild.getAutomationNumber());
		common.type(searchPlaceHolder, creationOfParentWithChild.getAutomationNumber());
		common.log("Click on apply");
		common.waitUntilElementToBeVisible(applySearch);
		common.pause(10);
		common.jsClick(applySearch);
		common.pause(10);

		common.waitUntilElementToBeVisible(firstValueMaterialMaster);
		String strFirstValue = common.findElement(firstValueMaterialMaster).getText();

		common.log("First value of Material master table: " + strFirstValue);
		creationOfParentWithChild.setGetRecordNumber(strFirstValue);
		common.pause(10);
		 String recordNumber = View_process_log_changeg(softAssert);
		 return recordNumber;
	}

	private String View_process_log_changeg(SoftAssert softAssert) {
		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.waitUntilElementToBeVisible(closeIconForProcessLog);
		String pLog = null;

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.jsClick(processLogTitle);

			common.pause(5);
			common.waitUntilElementToBeVisible(statusReady);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(completedViewChangesForInitiator);
			// common.pause(15);

			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			common.pause(25);
			if (common.isElementDisplayed(basicUnitOfMeasureBefore)) {

				// Base unit of measure before
				common.log("Verifying Basic unit of measure value shown Empty in forms Before");
				softAssert.assertEquals(common.findElement(basicUnitOfMeasureBefore).getText(), "",
						"Before Basic unit of measure value  in form "
								+ common.findElement(basicUnitOfMeasureBefore).getText());

				// Base unit of measure after
				common.log("Verifying Basic unit of measure value shown correct in forms After");
				softAssert.assertEquals(common.findElement(basicUnitOfMeasureAfter).getText(),
						creationOfParentWithChild.getBasicUnitOfMeasure().split("--")[0].trim(),
						"After Basic unit of measure value in form "
								+ common.findElement(basicUnitOfMeasureAfter).getText());
			}

			if (common.isElementDisplayed(industrySectorBefore)) {
				// Industry sector before
				common.log("Verifying Industry Sector value shown Empty in forms Before");
				softAssert.assertEquals(common.findElement(industrySectorBefore).getText(), "",
						"Before Industry Sector value  in form " + common.findElement(industrySectorBefore).getText());

				// Industry sector after
				common.log("Verifying Industry Sector value shown correct in forms After");
				softAssert.assertEquals(common.findElement(industrySectorAfter).getText(),
						creationOfParentWithChild.getIndustrySector().split("--")[0].trim(),
						"After Industry Sector value in form " + common.findElement(industrySectorAfter).getText());
			}

			if (common.isElementDisplayed(materialTypeBefore)) {
				// Material type before
				common.log("Verifying Material Type value shown Empty in forms Before");
				softAssert.assertEquals(common.findElement(materialTypeBefore).getText(), "",
						"Before Material Type value  in form " + common.findElement(materialTypeBefore).getText());

				// Material type after
				common.log("Verifying Material Type value shown correct in forms After");
				softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),
						creationOfParentWithChild.getMaterialType().split("--")[0].trim(),
						"After Material Type value in form " + common.findElement(materialTypeAfter).getText());
			}

			if (common.isElementDisplayed(manufacturePartNumBefore)) {
				// Manufacturer Part Number before
				common.log("Verifying Manufacturer Part Number value shown Empty in forms Before");
				softAssert.assertEquals(common.findElement(manufacturePartNumBefore).getText(), "",
						"Before Manufacturer Part Number value  in form "
								+ common.findElement(manufacturePartNumBefore).getText());

				// Manufacturer Part Number after
				common.log("Verifying Manufacturer Part Number value shown correct in forms After");
				softAssert.assertEquals(common.findElement(manufacturePartNumAfter).getText(),
						creationOfParentWithChild.getManufacturePartNumber().split("--")[0].trim(),
						"After Manufacturer Part Number value in form "
								+ common.findElement(manufacturePartNumAfter).getText());
			}
			if (common.isElementDisplayed(numOfGRSlipBefore)) {
				// Number Of GR Slip before
				common.log("Verifying Number Of GR Slip value shown Empty in forms Before");
				softAssert.assertEquals(common.findElement(numOfGRSlipBefore).getText(), "",
						"Before Number Of GR Slip value  in form " + common.findElement(numOfGRSlipBefore).getText());

				// Number Of GR Slip After
				common.log("Verifying Number Of GR Slip value shown correct in forms After");
				softAssert.assertEquals(common.findElement(numOfGRSlipAfter).getText(),
						creationOfParentWithChild.getNoOfGrSlip().split("--")[0].trim(),
						"After Number Of GR Slip value in form " + common.findElement(numOfGRSlipAfter).getText());
			}
			common.jsClick(expandHeaderData);
			common.pause(10);

			common.waitUntilElementToBeVisible(expandPlantData);
			common.log("Click to Extract Attribute data details");
			common.jsClick(expandPlantData);
			common.jsClick(plant0001Header);
			common.pause(15);

			// MRP Group before
			common.log("Verifying MRP Group value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(mrpGroupBefore).getText(), "",
					"Before MRP Group value  in form " + common.findElement(mrpGroupBefore).getText());

			// MRPGroup After
			common.log("Verifying MRP Group value shown correct in forms After");
			softAssert.assertEquals(common.findElement(mrpGroupAfter).getText(),
					creationOfParentWithChild.getMrpGroup().split("--")[0].trim(),
					"After MRP Group value in form " + common.findElement(mrpGroupAfter).getText());

			// Planning Time fence before
			common.log("Verifying Planning Time Fence value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(planTimeFenceBefore).getText(), "",
					"Before planning Time Fence value  in form " + common.findElement(planTimeFenceBefore).getText());

			// Planning Time fence After
			common.log("Verifying Planning Time Fence value shown correct in forms After");
			softAssert.assertEquals(common.findElement(planTimeFenceAfter).getText(),
					creationOfParentWithChild.getPlanTime().split("--")[0].trim(),
					"After MRP Type value in form " + common.findElement(planTimeFenceAfter).getText());

			// ABC Indicator before
			common.log("Verifying ABC Indicator value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(abcIndicatorBefore).getText(), "",
					"Before ABC Indicator value  in form " + common.findElement(abcIndicatorBefore).getText());

			// ABC Indicator After
			common.log("Verifying ABC Indicator value shown correct in forms After");
			softAssert.assertEquals(common.findElement(abcIndicatorAfter).getText(),
					creationOfParentWithChild.getaBCIndicator().split("--")[0].trim(),
					"After ABC Indicator value in form " + common.findElement(abcIndicatorAfter).getText());

			// MRP Controller before
			common.log("Verifying MRP Controller value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(mrpControllerBefore).getText(), "",
					"Before MRP Controller value  in form " + common.findElement(mrpControllerBefore).getText());

			// MRP Controller After
			common.log("Verifying MRP Controller value shown correct in forms After");
			softAssert.assertEquals(common.findElement(mrpControllerAfter).getText(),
					creationOfParentWithChild.getMrpController().split("--")[0].trim(),
					"After MRP Controller value in form " + common.findElement(mrpControllerAfter).getText());

			// Planning Cycle Before
			common.log("Verifying Planning Cycle value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(planCycleBefore).getText(), "",
					"Before Planning Cycle value  in form " + common.findElement(planCycleBefore).getText());

			// Planning Cycle After
			common.log("Verifying Planning Cycle value shown correct in forms After");
			softAssert.assertEquals(common.findElement(planCycleAfter).getText(),
					creationOfParentWithChild.getPlanCycle().split("--")[0].trim(),
					"After Planning Cycle value in form " + common.findElement(planCycleAfter).getText());

			// Reorder Point Before
			common.log("Verifying Reorder Point value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(reorderPointBefore).getText(), "",
					"Before Reorder Point value  in form " + common.findElement(reorderPointBefore).getText());

			// Reorder Point After
			common.log("Verifying Reorder Point value shown correct in forms After");
			softAssert.assertEquals(common.findElement(reorderPointAfter).getText(),
					creationOfParentWithChild.getReorderPoint().split("--")[0].trim(),
					"After Reorder Point value in form " + common.findElement(reorderPointAfter).getText());

			common.log("Click on Classification Data header");
			common.jsClick(classificationDataHeader);

			common.waitUntilElementToBeVisible(extractClassificationdataButton);
			common.log("Click to Extract Attribute data details");
			common.jsClick(extractClassificationdataButton);
			common.pause(15);

			// before color
			common.log("Verifying color shown correct in forms Before");
			softAssert.assertEquals(common.findElement(colorBefore).getText(), "",
					"Before color in form " + common.findElement(colorBefore).getText());

			// after color
			common.log("Verifying color shown correct in forms After");
			softAssert.assertEquals(common.findElement(colorAfter).getText(),
					creationOfParentWithChild.getAttributeColor(),
					"After color in form " + common.findElement(colorAfter).getText());

			// before length
			common.log("Verifying length shown correct in forms Before");
			softAssert.assertEquals(common.findElement(lengthBefore).getText(), "",
					"Before length in form " + common.findElement(lengthBefore).getText());

			// after length
			common.log("Verifying length shown correct in forms After");
			softAssert.assertEquals(common.findElement(lengthAfter).getText(),
					creationOfParentWithChild.getAttributeLength(),
					"After length in form " + common.findElement(lengthAfter).getText());

			// before type
			common.log("Verifying type shown correct in forms Before");
			softAssert.assertEquals(common.findElement(typeBefore).getText(), "",
					"Before type in form " + common.findElement(typeBefore).getText());

			// after type
			common.log("Verifying type shown correct in forms After");
			softAssert.assertEquals(common.findElement(typeAfter).getText(),
					creationOfParentWithChild.getAttributeType(),
					"After type in form " + common.findElement(typeAfter).getText());

			common.log("Close View details page ");
			common.jsClick(crossIconViewEmailLogs);
			common.pause(5);

			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			common.pause(5);

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);
		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
		return pLog;
	}

	public void verify_Daxe_Data_At_Reviewer(String recordNumber, SoftAssert softAssert) throws IOException {
		common.waitUntilElementToBeVisible(homeTab);
		common.findElementBy(homeTab, "Click on Home tab").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(inboxMenu);
		common.findElementBy(inboxMenu, "Click on Inbox menu").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(searchBoxInboxMenu);
		common.findElementBy(searchBoxInboxMenu, "Click on search bar").click();
		common.log("Record number " + creationOfParentWithChild.getGetRecordNumber());
		common.findElement(searchBoxInboxMenu).sendKeys(creationOfParentWithChild.getGetRecordNumber());
		common.pause(25);
		common.waitForElementToBeClickable(driver, actionIconForFirstValueReviewer, 250);
		common.jsClick(actionIconForFirstValueReviewer);
		common.log("Click on first value action icon");
		common.jsClick(approveBtn);
		common.log("Approve option available");
		common.waitUntilElementToBeVisible(headerData);
		common.findElementBy(headerData, "Verify Header data appear");
		common.pause(40);
		verify_Daxe_Execution_Data_At_Reviewer(softAssert);
		
		// Approve
		common.waitUntilElementToBeVisible(approveButtonReviewer);
		common.log("Click on Approve Button");
		common.jsClick(approveButtonReviewer);
		common.pause(40);
	}

	private void verify_Daxe_Execution_Data_At_Reviewer(SoftAssert softAssert) throws IOException {
		common.pause(10);
		//material Type
		common.waitUntilElementToBeVisible(materialType);
		common.log("material type value verification");
		String materialTypeValue = common.findElement(materialType).getAttribute("value");
		assertEquals(materialTypeValue, creationOfParentWithChild.getMaterialType());
		common.log("material Type value " + materialTypeValue);
		common.pause(20);
		
		// /material Group
		common.waitUntilElementToBeVisible(materialGroup);
		common.log("material group value verification");
		String materialGrpValue = common.findElement(materialGroup).getAttribute("value");
		assertEquals(materialGrpValue, creationOfParentWithChild.getMaterialGroup());
		common.log("material grp value " + materialGrpValue);
		common.pause(20);

		// Allowed packaging weight
		ArrayList<String> getAllowPack = common.getColumnDataComponentTestData("QAA-TC-442",
				"Allowed Packaging Weight");
		common.pause(40);
		common.waitUntilElementToBeVisible(AllowPackInputsField);
		common.log("AllowPackInputsField value verification");
		String allowPackValue = common.findElement(AllowPackInputsField).getAttribute("value");
		creationOfParentWithChild.setAllowPack(allowPackValue);
		assertEquals(allowPackValue, getAllowPack.get(0));
		common.log("decimal value populate after the daxe execution" + allowPackValue);
		common.pause(40);

		// Excess weight Tolerance
		ArrayList<String> getExcesWghtTol = common.getColumnDataComponentTestData("QAA-TC-442",
				"Excess Weight Tolerance");
		common.pause(40);
		common.waitUntilElementToBeVisible(excessWgtTolField);
		common.log("excess weight tolerance value verification");
		String excessWgtTolValue = common.findElement(excessWgtTolField).getAttribute("value");
		creationOfParentWithChild.setExcessWTol(excessWgtTolValue);
		assertEquals(excessWgtTolValue, getExcesWghtTol.get(0));
		common.log("multiplication of two digit 15 and 4--> Excess weight Tolerance field after daxe execution "
				+ excessWgtTolValue);
		common.pause(20);
		
		// X(Denominator)
		ArrayList<String> getxDenom = common.getColumnDataComponentTestData("QAA-TC-442", "X(Denominator)");
		common.pause(40);
		common.waitUntilElementToBeVisible(xDenomField);
		common.log("xDenominator value verification");
		String xDenomFieldValue = common.findElement(xDenomField).getAttribute("value");
		creationOfParentWithChild.setxDenom(xDenomFieldValue);
		assertEquals(xDenomFieldValue, getxDenom.get(0));
		common.log("division of two digit 177 and 4--> xDenometer field after daxe execution " + xDenomFieldValue);
		common.pause(20);
		
		// Number of sheets
		ArrayList<String> getNoOfSheets = common.getColumnDataComponentTestData("QAA-TC-442", "Number of sheets");
		common.pause(40);
		common.waitUntilElementToBeVisible(numberOfSheetsField);
		common.log("Number Of sheets value verification");
		String noOfSheetValue = common.findElement(numberOfSheetsField).getAttribute("value");
		creationOfParentWithChild.setNoOfSheets(noOfSheetValue);
		assertEquals(noOfSheetValue, getNoOfSheets.get(0));
		common.log("Calculator reminder two digit 177 and 4--> NumberofSheets field after daxe execution"+ noOfSheetValue);
		common.pause(20);
		common.waitUntilElementToBeVisible(plant0002Prospecta);
		common.jsClick(plant0002Prospecta);
		common.log("plant 0002 visible at reviewer after the daxe execution");
		common.pause(30);

		// /MRP Type
		common.waitUntilElementToBeVisible(mrpTypeInputField);
		common.log("mrp type value verification");
		String mrpTypeValue = common.findElement(mrpTypeInputField).getAttribute("value");
		assertEquals(mrpTypeValue, creationOfParentWithChild.getMrpType());
		common.log("mrp Type value " + mrpTypeValue);
		common.pause(20);

		// Abc Indicator
		common.waitUntilElementToBeVisible(textABCIndicator);
		common.log("ABC Indicator value verification");
		String abcIndValue = common.findElement(textABCIndicator).getAttribute("value");
		assertEquals(abcIndValue, creationOfParentWithChild.getaBCIndicator());
		common.log("abcIndValue " + abcIndValue);
		common.pause(20);

		// MRP Group
		common.waitUntilElementToBeVisible(mrpGroupInputField);
		common.log("MRP GroupField value verification");
		String mrpGroupValue = common.findElement(mrpGroupInputField).getAttribute("value");
		assertEquals(mrpGroupValue, creationOfParentWithChild.getMrpGroup());
		common.log("MRP group value " + mrpGroupValue);
		common.pause(20);

		// MRP Controller
		common.waitUntilElementToBeVisible(mrpControllerInputField);
		common.log("MRP Controller value verification");
		String mrpControlValue = common.findElement(mrpControllerInputField).getAttribute("value");
		assertEquals(mrpControlValue, creationOfParentWithChild.getMrpController());
		common.log("MRP controller value " + mrpControlValue);
		common.pause(20);

		// Source List MultiSelect
		ArrayList<String> getSourceList = common.getColumnDataComponentTestData("QAA-TC-442", "Source list");
		common.pause(40);
		common.jsClick(sourceListField);
		common.moveToElementAndClick(sourceListField);
		common.waitUntilElementToBeVisible(sourceListChip1);
		String chipsValue1 = sourceListChip1.getText();
		common.log("Source list chip1 " + chipsValue1.split("--")[0].trim());
		common.log("Source excel value " + getSourceList.get(0));
		assertEquals(chipsValue1.split("--")[0].trim(), getSourceList.get(0));
		common.pause(40);
		common.waitUntilElementToBeVisible(sourceListChip2);
		String chipsValue2 = sourceListChip2.getText();
		common.log("Source list chip2 " + chipsValue2.split("--")[0].trim());
		common.log("Source excel value " + getSourceList.get(1));
		assertEquals(chipsValue2.split("--")[0].trim(), getSourceList.get(1));
		
        //purchase Description grid verify
		common.waitUntilElementToBeVisible(purchaseGrdData);
		ArrayList<String> getPurchaseDesc = Common.getColumnDataComponentTestData("QAA-TC-442", "Purchase Description");
		common.pause(40);
		common.waitUntilElementToBeVisible(purchseTextDescription);
		String purchaseGrdFldVal = purchseTextDescription.getText();
		common.log("purchase grid value " + purchaseGrdFldVal);
		common.log("purchase grid excel value " + getPurchaseDesc.get(0));
		assertEquals(purchaseGrdFldVal, getPurchaseDesc.get(0));
		common.pause(40);

	}

	public void verify_Summary_Data(SoftAssert softAssert) throws IOException {
		common.waitUntilElementToBeVisible(dataTab);
		common.findElementBy(dataTab, "Click on Data Tab").click();
		common.pause(10);
		common.jsClick(dataTab);
		common.pause(15);
		common.waitUntilElementToBeVisible(materialMaster);
		common.log("Click on Material Master Data Tab");
		common.jsClick(materialMaster);
		common.pause(10);

		common.waitUntilElementToBeVisible(viewDropDownIcon);
		if (!common.isElementDisplayed(defaultView)) {
			common.log("Click on view dropdown icon");
			common.jsClick(viewDropDownIcon);
			common.waitUntilElementToBeVisible(defaultViewOption);
			common.log("Click on Default view option");
			common.jsClick(defaultViewOption);
			common.pause(10);
		}

		common.waitUntilElementToBeVisible(searchPlaceHolder);
		common.findElementBy(searchPlaceHolder,
				"Search new created record: " + creationOfParentWithChild.getGetRecordNumber());
		common.type(searchPlaceHolder, creationOfParentWithChild.getGetRecordNumber());
		common.log("Click on apply");
		common.waitUntilElementToBeVisible(applySearch);
		common.pause(10);
		common.jsClick(applySearch);
		common.pause(10);

		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElement(actionIconForFirstValue).click();
		common.log("Click on first value action icon");
		common.waitUntilElementToBeVisible(summaryButton);
		common.jsClick(summaryButton);
		common.log("Click on summary Icon");
		common.waitUntilElementToBeVisible(daxeTransformationFlow);
		common.findElementBy(daxeTransformationFlow, "click on Transformation Daxe flow").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(headerData);
		common.pause(10);
//		verify_Daxe_Execution_Data_At_Reviewer(softAssert);
		
		// Reorder point
		common.waitUntilElementToBeVisible(reorderPointField);
		common.log("reorder Point Field value verification");
		String reOrderPointValue = common.findElement(reorderPointField).getAttribute("value");
		assertEquals(reOrderPointValue, creationOfParentWithChild.getReorderPoint());
		common.log("Reorder point value " + reOrderPointValue);
		common.pause(20);

		// planning Cycle
		common.waitUntilElementToBeVisible(planingCycleField);
		common.log("planning Cycle value verification");
		String planCycleValue = common.findElement(planingCycleField).getAttribute("value");
		assertEquals(planCycleValue, creationOfParentWithChild.getPlanCycle());
		common.log("planning Cycle value " + planCycleValue);
		common.pause(20);

		// planning time fence
		common.waitUntilElementToBeVisible(planingTimeFence);
		common.log("planning Time Fence value verification");
		String planTymFaseValue = common.findElement(planingTimeFence).getAttribute("value");
		assertEquals(planTymFaseValue, creationOfParentWithChild.getPlanTime());
		common.log("planning Time Fence value " + planTymFaseValue);
		common.pause(20);
		
		common.waitUntilElementToBeVisible(summaryCloseButton);
		common.findElementBy(summaryCloseButton, "close summary page").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(profileIcon);
		common.findElementBy(profileIcon, "click on profile icon").click();
		common.pause(10);
		common.waitUntilElementToBeVisible(signOut);
		common.findElementBy(signOut, "click on signout").click();
		common.pause(10);
		
	}
}
