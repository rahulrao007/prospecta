package Page;

import java.util.List;

import org.eclipse.sisu.reflect.Soft;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import Utils.Common;
import Utils.Locators;

import java.io.IOException;
import java.util.HashMap;
import java.util.stream.Collectors;

public class DQMViewPage extends Locators {
	Common common;
	SoftAssert softAssert = new SoftAssert();

		public DQMViewPage(WebDriver driver) {
			    super(driver);
		        common = new Common(driver);
		        PageFactory.initElements(this.driver, this);
		        }
		public void verifyTheDefaultViewofDQMWhenDisplayPrivilegeisAssigned(SoftAssert softAssert) {
			common.refreshPage();
			common.waitForElementToBeClickable(dropdownUploadDataset, 60);
			common.waitForElementToBeClickable(dropdownUploadDataset, 60).click();
			common.log("verify that whether dqm view icon is visible ");
			common.waitForElementToBeVisible(dqmViewIcon, 60);
			common.waitForElementToBeVisible(dqmViewIcon, 60).isDisplayed();
			common.log("click on the dqm view icon");
			common.waitForElementToBeClickable(dqmViewIcon, 60).click();
			common.waitForElementToBeVisible(newScoreBtn, 40);
			softAssert.assertEquals(common.waitForElementToBeClickable(newScoreBtn, 60).isDisplayed(), true,"New score button is missing");
			softAssert.assertEquals(common.waitForElementToBeVisible(defaultDQMsg, 60).getText(), "In order to view data quality insights you need at least one data quality score defined. Would you like to create one now?","message verification failed");
		}
		
		
		
		public void verifyDqmIconVisibility(Boolean visibility ) {
			common.log("verify that the dqm view icon is not visible when dqm privilege is not assigned");
			common.refreshPage();
			common.waitForElementToBeClickable(dropdownUploadDataset, 60);
			common.waitForElementToBeClickable(dropdownUploadDataset, 60).click();
			boolean dqmViewIconDisplayed=common.isDisplayed(dqmViewIcon);
			softAssert.assertEquals(dqmViewIconDisplayed, false,"icon is visbile");
			
		}
		public void clickOnDQMViewIcon() {
			common.log("click on DQM view icon");
			try {
				common.waitForElementToBeVisible(dqmViewIcon, 60);
				common.waitForElementToBeClickable(dqmViewIcon, 60).click();
			}
			catch (Exception e) {
		     common.waitForElementToBeVisible(dqmViewIcon, 60);
			 common.jsClick(dqmViewIcon);
            }
		}
		
		public void clickOnSelectMatrixDropdown() {
			common.log("Click on matrix dropdown");
			try {
				common.waitForElementToBeVisible(selectMatrixDropdownIcon, 20);
				common.waitForElementToBeClickable(selectMatrixDropdownIcon, 20).click();
			}catch (Exception e) {
				common.waitForElementToBeVisible(selectMatrixDropdownIcon, 20);
				common.jsClick(selectMatrixDropdownIcon);
			}
			
		}
		
		public void verifyGuardrailDuringMatrixCreation(SoftAssert softAssert) {
			clickOnDQMViewIcon();
			common.log("verify that user cannot create a new matrix if there are 5 dqm exists in the dataset");
			clickOnSelectMatrixDropdown();
			common.waitForElementToBeVisible(newQualityScoreBtnDisabled, 20);
			softAssert.assertEquals(newQualityScoreBtnDisabled.size(), 1);
			common.moveToElement(newQualityScoreBtnDisabled.get(0));
			String newScoreBtnHelpMsg=common.waitForElementToBeVisible(newQualityScoreGuardRailMsg, 20).getText();
			softAssert.assertTrue(newScoreBtnHelpMsg.contains("You have already reached the limit of 5 DQMs for this dataset"), "Help Message is not proper");
			
			  common.log("verify guardrail after widget search");
			  searchMatrixInDQMView("DQM Widget");
			  common.waitForElementToBeVisible(newQualityScoreBtnDisabled, 20);
			  softAssert.assertEquals(newQualityScoreBtnDisabled.size(), 1);
			  common.moveToElement(newQualityScoreBtnDisabled.get(0)); String
			  newScoreBtnHelpMsgAfterMatrixSearch=common.waitForElementToBeVisible(
			  newQualityScoreGuardRailMsg, 20).getText();
			  softAssert.assertTrue(newScoreBtnHelpMsgAfterMatrixSearch.
			  contains("You have already reached the limit of 5 DQMs for this dataset"),
			  "Help Message is not proper");
			 
			
			
				}
		
		public void searchMatrixInDQMView(String matrixName) {
			common.log("Enter DQM name in search filed");
			common.waitForElementToBeVisible(search, 40);
			common.waitForElementToBeClickable(search, 40).sendKeys(matrixName);

			
		}
		public void selectMatrixFromDropDown(String matrixName) {
			searchMatrixInDQMView("DQM Widget");
			if(matrixName.equalsIgnoreCase("DQM Widget")) {
			common.waitForElementToBeVisible(dqmWidgetMatrixDropdown, 60);
			common.log("select DQM Widget matrix ");
			common.waitForElementToBeClickable(dqmWidgetMatrixDropdown, 60).click();
			}
		}
			
			public void verifyDQMWidgetScore() {
				common.log("Verify the data quality score");
				 double sumOfScores = sumScoresFromCategories(categoryScores);
                 common.log("Sum of scores: " + sumOfScores);
                 common.log("verify the overallscore of the widget");
                 common.log(common.waitForElementToBeVisible(overallScoreOfWidget, 20).getText());
                 double totalScoreDouble = Double.parseDouble(common.waitForElementToBeVisible(overallScoreOfWidget, 20).getText().replace("%", "").trim());
                 common.log("Overall score: " + totalScoreDouble);
                  softAssert.assertEquals(sumOfScores, Math.round(totalScoreDouble), "score not matched getting wrong scores");
                  
                }  
			
                
                public double sumScoresFromCategories(List<WebElement> categoryScores) {
                    double sumOfScores = 0.0;
                    for (WebElement categoryScore : categoryScores) {
                        String scoreText = categoryScore.getText().replace("%", "").trim(); 
                        
                        try {
                            double score = Double.parseDouble(scoreText);
                            sumOfScores += score;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid score format: " + scoreText); 
                        }
                    }

                    return sumOfScores;
                }

				public void clickOnEditScore() {

					for (int counter = 0; counter < 15; counter++) {
						common.waitForElementToBeVisible(editScoreDqmView, 60);
						common.waitForElementToBeClickable(editScoreDqmView, 60).click();

						if (common.isDisplayed(editScoreDqmViewSave)) {
							break;
						}
					}
				}

				
   
       
       public void verifyColour(int switchCondition)
       {
       	switch(switchCondition)
       	{
       	case 1:
       		
       		
       		try {
       			common.waitForElementToBeVisible(dqCircleColourandPercentage, 60);
       		}
       			catch (Exception e) {
       				common.pause(30);
       				common.waitForElementToBeVisible(dqCircleColourandPercentage, 60);
       			}
				
       		        String circleColor = dqCircleColourandPercentage.getCssValue("stroke");
       		        common.log("Circle colour:"+ circleColor);
       		        softAssert.assertEquals(circleColor, "rgb(0, 120, 212)", "widget color is not blue");
       			 
       	case 0:
       		try {
   			common.waitForElementToBeVisible(dqCircleColourandPercentage, 60);
       		}catch (Exception e) {
       			common.waitForElementToBeVisible(dqCircleColourandPercentage, 60);
			}
   		        circleColor = dqCircleColourandPercentage.getCssValue("stroke");
   		        common.log("Circle colour after toggle enable:"+ circleColor);
   		        softAssert.assertEquals(circleColor, "rgb(248, 155, 2)", "widget color is not orange");
       	}
       	
       	
       }
       
       
                public void verifyWidgetColour(SoftAssert softAssert) {
                	common.log("Verify the widget colour when partial compliance toggle is not enabled");
                	
                	clickOnEditScore();
                	common.log("Select compliance logic " + recordComplianceLogicTrue.size());
                	
                  if (recordComplianceLogicTrue.size() == 0) {
                	  common.waitForElementToBeClickable(editScoreDqmViewSave, 20).click();
                	  verifyColour(0);
                	  
                  }
                  else {
                	  common.waitForElementToBeClickable(editScoreDqmViewSave, 20).click();
                	  verifyColour(1);
                  }
                  common.pause(40);
                  clickOnEditScore();
                  common.waitForElementToBeVisible(recordComplianceToggle, 40);
                  common.waitForElementToBeClickable(recordComplianceToggle, 40).click();
                  if (recordComplianceLogicTrue.size() == 0) {
                	  common.waitForElementToBeClickable(editScoreDqmViewSave, 20).click();
                	  verifyColour(0);
                	  
                  }
                  else {
                	  common.waitForElementToBeClickable(editScoreDqmViewSave, 20).click();
                	  verifyColour(1);
                  }
                  
                	
                	
                }
			
                

	public void verifyDataRecordWidget(SoftAssert softAssert) {

		common.waitForElementToBeClickable(dqmViewIcon, 100);
		common.findElementBy(dqmViewIcon, "select DQM View").click();

		common.waitForElementToBeClickable(selectMatrice, 40).click();

		try {
			common.waitForElementToBeClickable(selectMatriceNewDqm, 100).click();

		} catch (Exception e) {

			common.jsClick(selectMatriceNewDqm);
		}
		 
		 common.log("Complaint hover");
		 common.moveToElement(compliantHover);
         String msgCompliant = hoverMsgCompliant.getText();
         softAssert.assertTrue(msgCompliant.contains("No. of compliant records."),"No. of compliant records.");
         
         common.log("Partial Complaint hover");
         common.moveToElement(PartialCompliantHover);
         String msgPartialCompliant = hoverMsgPartialCompliant.getText();
         softAssert.assertTrue(msgPartialCompliant.contains("No. of partial-compliant records."),"No. of partial-compliant records.");
         
         common.log("record count hover");
         common.moveToElement(recordsHover);
         String msgrecords = hoverMsgrecords.getText();
         softAssert.assertTrue(msgrecords.contains("No. of records used to calculate the current score."),"No. of records used to calculate the current score.");
         
         common.log("Non Complaint hover");
         common.moveToElement(NonCompliantHover);
         String msgNonCompliant = hoverMsgNonCompliant.getText();
         softAssert.assertTrue(msgNonCompliant.contains("No. of non-compliant records."),"No. of non-compliant records.");

		common.waitForElementToBeClickable(editScoreDqmView, 20);
		common.findElementBy(editScoreDqmView, "Click on Edit Score").click();

		common.log("Select compliance logic " + recordComplianceLogicTrue.size());
		if (recordComplianceLogicTrue.size() == 1) {
			common.waitForElementToBeClickable(recordComplianceToggle, 20);
			common.findElementBy(recordComplianceToggle, "Toggle").click();
		}

		//save compliance logic
		common.log("Save compliant logic");
		common.waitForElementToBeClickable(editScoreDqmViewSave, 20);
		common.findElementBy(editScoreDqmViewSave, "Click on save").click();
		common.pause(20);

		common.log("verify record count");
		common.waitUntilElementToBeVisible(recordCountDqmView);
		softAssert.assertEquals(recordCountDqmView.getText(), "14");

		// verify compliance 
		common.waitUntilElementToBeVisible(compliantDqmView);
		softAssert.assertEquals(compliantDqmView.getText(), "6");

		// verify partial compliance
		common.waitUntilElementToBeVisible(partialDefaultMessage);
		softAssert.assertEquals(partialDefaultMessage.getText(), "Partial compliance not defined.");

		// verify non compliance
		common.waitUntilElementToBeVisible(nonCompliantDqmView);
		softAssert.assertEquals(nonCompliantDqmView.getText(), "8");
	}

	public void verifyCompliantNonCompliantPartialCompliant(SoftAssert softAssert) {

		
		common.waitForElementToBeClickable(editScoreDqmView, 40);
		common.findElementBy(editScoreDqmView, "Click on Edit Score").click();

		common.log("Select compliance logic " + recordComplianceLogicFalse.size());
		if (recordComplianceLogicTrue.size() == 0) {
			common.waitForElementToBeClickable(recordComplianceToggle, 20);
			common.findElementBy(recordComplianceToggle, "Toggle").click();
		}

		// slider code
		int sliderWidth = sliderDqmView.getSize().getWidth();

		common.log("slider width - " + sliderWidth);
		int value = 50;
		int yOffset = (int) (sliderWidth * (value / 100.0));
		common.log("slider xOffset - " + yOffset);
		common.dragAndDropWithCoordinates(sliderDqmView,0,yOffset);

		// save compliance
		common.log("Save compliant logic");
		common.waitForElementToBeClickable(editScoreDqmViewSave, 20);
		common.findElementBy(editScoreDqmViewSave, "Click on save").click();
		common.pause(20);

		// verify compliance
		common.waitUntilElementToBeVisible(compliantDqmView);
		softAssert.assertEquals(compliantDqmView.getText(), "6");

		// verify partial compliance
		common.waitUntilElementToBeVisible(partialCompliantDqmView);
		softAssert.assertEquals(partialCompliantDqmView.getText(), "2");

		// verify non compliance
		common.waitUntilElementToBeVisible(nonCompliantDqmView);
		softAssert.assertEquals(nonCompliantDqmView.getText(), "6");
	}
	
	public void verifyCdeToggle(SoftAssert softAssert) {

		common.waitForElementToBeClickable(editScoreDqmView, 40);
		common.findElementBy(editScoreDqmView, "Click on Edit Score").click();

		common.log("Select CDE Toggle " + cdeToggleDqmView.size());
		if (cdeToggleDqmView.size() == 1) {
			common.waitForElementToBeClickable(cdeToggleDqmViewSelect, 20);
			common.findElementBy(cdeToggleDqmViewSelect, "Cde Toggle").click();
		}

		// save compliance
		common.log("Save compliant logic");
		common.waitForElementToBeClickable(editScoreDqmViewSave, 20);
		common.findElementBy(editScoreDqmViewSave, "Click on save").click();
		common.pause(20);

		// verify compliance
		common.waitUntilElementToBeVisible(compliantDqmView);
		softAssert.assertEquals(compliantDqmView.getText(), "6");

		// verify partial compliance
		common.waitUntilElementToBeVisible(partialCompliantDqmView);
		softAssert.assertEquals(partialCompliantDqmView.getText(), "2");

		// verify non compliance
		common.waitUntilElementToBeVisible(nonCompliantDqmView);
		softAssert.assertEquals(nonCompliantDqmView.getText(), "6");
	}

	public void verifyExceptionToggle(SoftAssert softAssert) {

		common.waitForElementToBeClickable(editScoreDqmView, 40);
		common.findElementBy(editScoreDqmView, "Click on Edit Score").click();

		common.log("Select Exception Toggle " + exceptionToggleDqmView.size());
		if (exceptionToggleDqmView.size() == 1) {
			common.waitForElementToBeClickable(exceptionToggleDqmViewSelect, 20);
			common.findElementBy(exceptionToggleDqmViewSelect, "Exception Toggle").click();
		}

		// exceptionRule
		common.waitForElementToBeClickable(exceptionRule, 20);
		common.findElementBy(exceptionRule, "Click on Exception rule").click();

		// exceptionRule option 1
		common.waitForElementToBeClickable(exceptionRuleOptionOne, 20);
		common.findElementBy(exceptionRuleOptionOne, "Click on Exception rule option").click();

		// exceptionRule option 2
		common.waitForElementToBeClickable(exceptionRuleOptionTwo, 20);
		common.findElementBy(exceptionRuleOptionTwo, "Click on Exception rule option").click();

		// save compliance
		common.log("Save compliant logic");
		common.waitForElementToBeClickable(editScoreDqmViewSave, 20);
		common.findElementBy(editScoreDqmViewSave, "Click on save").click();
		common.pause(20);

		// verify compliance
		common.waitUntilElementToBeVisible(compliantDqmView);
		softAssert.assertEquals(compliantDqmView.getText(), "6");

		// verify partial compliance
		common.waitUntilElementToBeVisible(partialCompliantDqmView);
		softAssert.assertEquals(partialCompliantDqmView.getText(), "1");

		// verify non compliance
		common.waitUntilElementToBeVisible(nonCompliantDqmView);
		softAssert.assertEquals(nonCompliantDqmView.getText(), "7");
	}

	public void toggleOff(SoftAssert softAssert) {
		common.waitForElementToBeClickable(editScoreDqmView, 40);
		common.findElementBy(editScoreDqmView, "Click on Edit Score").click();

		common.log("Select compliance logic " + recordComplianceLogicTrue.size());
		if (recordComplianceLogicTrue.size() == 1) {
			common.waitForElementToBeClickable(recordComplianceToggle, 20);
			common.findElementBy(recordComplianceToggle, "Toggle").click();
		}
		// save compliance
		common.log("Save compliant logic");
		common.waitForElementToBeClickable(editScoreDqmViewSave, 20);
		common.findElementBy(editScoreDqmViewSave, "Click on save").click();
	}
	
	public void verifyBusinessRules(SoftAssert softAssert) {
		
		common.log("verify attributes and business rules compliant");
		softAssert.assertEquals(attributeBusinessRuleFields.size(), 14);
		softAssert.assertEquals(attributeBusinessRuleValues.size(), 14);
		
		HashMap<List<String>, List<String>> attributeBussinessRuleExactCompliant = new HashMap<>();
		HashMap<List<String>, List<String>> attributeBussinessRuleExpectedCompliant= new HashMap<>();
		
		List<String> attributeCompliantFieldsExcel = null;
		List<String> attributeCompliantValuesExcel = null;

		List<String> attributeCompliantFields = attributeBusinessRuleFields.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

		List<String> attributeCompliantFieldValues = attributeBusinessRuleValues.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
		
		attributeBussinessRuleExactCompliant.put(attributeCompliantFields, attributeCompliantFieldValues);

		try {
			attributeCompliantFieldsExcel = common.getColumnDataFromDesiredExcelFile("./Component_Testdata.xlsx","O2_TC-566","Attributes Success");
			attributeCompliantValuesExcel = common.getColumnDataFromDesiredExcelFile("./Component_Testdata.xlsx","O2_TC-566","Values Success");
		} catch (IOException e) {
			common.log("Exception while fetching data from Component_Testdata.xlsx "+e);
		}
		
		attributeBussinessRuleExpectedCompliant.put(attributeCompliantFieldsExcel, attributeCompliantValuesExcel);
		softAssert.assertEquals(attributeBussinessRuleExactCompliant.equals(attributeBussinessRuleExpectedCompliant), true);
		common.log("Success Validation done"+attributeBussinessRuleExactCompliant.equals(attributeBussinessRuleExpectedCompliant));
		
		common.pause(50);
		try {
			common.waitForElementToBeClickable(attributeToggle, 20).click();
		}catch(Exception e) {
			common.log("Exception While clicking on non compliant toggle for attributes");
			common.jsClick(attributeToggle);
			
		}
		
		common.pause(20);
		try {
			common.waitForElementToBeVisible(bussinessRuleToggle, 20);
			common.waitForElementToBeClickable(bussinessRuleToggle, 20).click();
		}catch(Exception e) {
			common.log("Exception While clicking on non compliant toggle for bussiness rules");
			common.waitForElementToBeVisible(bussinessRuleToggle, 20);
			common.jsClick(bussinessRuleToggle);
			
		}
		
		common.log("verify attributes and business rules");
		softAssert.assertEquals(attributeBusinessRuleFields.size(), 14);
		softAssert.assertEquals(attributeBusinessRuleValues.size(), 14);
		
		HashMap<List<String>, List<String>> attributeBussinessRuleExactNonCompliant = new HashMap<>();
		HashMap<List<String>, List<String>> attributeBussinessRuleExpectedNonCompliant = new HashMap<>();
		
		List<String> attributeNonCompliantFieldsExcel = null;
		List<String> attributeNonCompliantValuesExcel = null;

		List<String> attributeNonCompliantFields = attributeBusinessRuleFields.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

		List<String> attributeNonCompliantFieldsValue = attributeBusinessRuleValues.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
		
		attributeBussinessRuleExactNonCompliant.put(attributeNonCompliantFields, attributeNonCompliantFieldsValue);

		try {
			attributeNonCompliantFieldsExcel = common.getColumnDataFromDesiredExcelFile("./Component_Testdata.xlsx","O2_TC-566","Attributes Error");
			attributeNonCompliantValuesExcel = common.getColumnDataFromDesiredExcelFile("./Component_Testdata.xlsx","O2_TC-566","Values Error");
		} catch (IOException e) {
			common.log("Exception while fetching data from Component_Testdata.xlsx "+e);
		}
		
		attributeBussinessRuleExpectedNonCompliant.put(attributeNonCompliantFieldsExcel, attributeNonCompliantValuesExcel);
		softAssert.assertEquals(attributeBussinessRuleExactNonCompliant.equals(attributeBussinessRuleExpectedNonCompliant), true);
		common.log("Error Validation done"+attributeBussinessRuleExactNonCompliant.equals(attributeBussinessRuleExpectedNonCompliant));
		
		
	}

	public void applyCDEOnlyFilter(SoftAssert softAssert){

		common.waitForElementToBeClickable(attributeLast,20).click();
		common.log("Click on Attributes Tag at Attributes Widget.");
		common.scrollPage();
		common.log("Scroll the Page.");
		common.waitForElementToBeClickable(CDEOnlyButton,20).click();
		common.log("Click on CDE Only Filter Pill.");

		common.waitForElementToBeVisible(attributeWidgetHeading,50);

		common.log("verify attributes and business rules compliant");
		softAssert.assertEquals(attributeBusinessRuleFields.size(), 3);
		softAssert.assertEquals(attributeBusinessRuleValues.size(), 3);
		//softAssert.assertEquals(attributeBusinessRuleCDEText.size(), 3);

		HashMap<List<String>, List<String>> attributeBussinessRuleExactCompliant = new HashMap<>();


		List<String> attributeCompliantFields = attributeBusinessRuleFields.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		System.out.println(attributeCompliantFields);

		List<String> attributeCompliantFieldValues = attributeBusinessRuleValues.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Name of Attributes and Rules are: "+attributeCompliantFieldValues);

		List<String> attributeRulesCDEs = attributeBusinessRuleCDEText.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Values are: "+attributeRulesCDEs);

		attributeBussinessRuleExactCompliant.put(attributeCompliantFields, attributeCompliantFieldValues);

		common.waitForElementToBeClickable(CDEOnlyButton,20).click();
		common.log("Click on CDE Only Filter Pill.");


	}


	public void applyDqCategoryFilter(SoftAssert softAssert){

		common.waitForElementToBeClickable(dqCategporyFilterButton,20).click();
		common.log("Click on DQ Category Filter Pill.");
		common.waitForElementToBeClickable(searchBarFilter,20).sendKeys("Validness");
		common.log("Search for validness in DQ Category Filter.");
		common.waitForElementToBeClickable(categoryValidness,20).click();
		common.log("Select Validness Form Filter.");
		common.jsClick(dqCategporyFilterButton);
		common.log("Click on DQ Category Filter Pill to remove the Selection Overlay list.");

		common.waitForElementToBeVisible(attributeWidgetHeading,50);

		softAssert.assertEquals(attributeBusinessRuleFields.size(), 6);
		softAssert.assertEquals(attributeBusinessRuleValues.size(), 6);

		List<String> attributeCompliantFields = attributeBusinessRuleFields.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Name of Attributes and Rules are: "+attributeCompliantFields);

		List<String> attributeCompliantFieldValues = attributeBusinessRuleValues.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Values are: "+attributeCompliantFieldValues);


	}

	public void applyBusinessRuleFilter(SoftAssert softAssert){

		common.waitForElementToBeClickable(bRFilterButton,20).click();
		common.log("Click on Business Rule Filter Pill.");
		common.waitForElementToBeClickable(searchBarFilter,20).sendKeys("First name should not be empty");
		common.log("Search for First Name Should Not Be Empty in BR Filter.");
		common.waitForElementToBeClickable(bRFirstNameShouldNotBeEmpty,20).click();
		common.log("Select FirstNameShouldNotBeEmpty Form Filter.");
		common.jsClick(bRFilterButton);

		common.waitForElementToBeVisible(attributeWidgetHeading,50);

		softAssert.assertEquals(attributeBusinessRuleFields.size(), 2);
		softAssert.assertEquals(attributeBusinessRuleValues.size(), 2);

		List<String> attributeCompliantFields = attributeBusinessRuleFields.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Name of Attributes and Rules are: "+attributeCompliantFields);

		List<String> attributeCompliantFieldValues = attributeBusinessRuleValues.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Values are: "+attributeCompliantFieldValues);

		common.moveToElement(bRFilterButton);
		common.waitForElementToBeClickable(clearBusinessRuleFilter,10).click();
		common.log("Clear Business RUle Filter by clicking on the the cross icon ");

		common.waitForElementToBeClickable(bRFilterButton,20).click();
		common.log("Click on Business Rule Filter Pill.");
		common.waitForElementToBeClickable(searchBarFilter,20).sendKeys("Missing Industry Sector");
		common.log("Search for Missing Industry Sector in BR Filter.");
		common.waitForElementToBeClickable(brMissingIndustrySector,20).click();
		common.log("Select Missing Industry Sector Form Filter.");
		common.jsClick(bRFilterButton);
		common.waitForElementToBeVisible(attributeWidgetHeading,50);

		softAssert.assertEquals(attributeBusinessRuleFields.size(), 2);
		softAssert.assertEquals(attributeBusinessRuleValues.size(), 2);

		List<String> attributeCompliantFields2 = attributeBusinessRuleFields.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Name of Attributes and Rules are: "+attributeCompliantFields2);

		List<String> attributeCompliantFieldValues2 = attributeBusinessRuleValues.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Values are: "+attributeCompliantFieldValues2);
		common.moveToElement(bRFilterButton);
		common.waitForElementToBeClickable(clearBusinessRuleFilter,10).click();
		common.log("Clear Business RUle Filter by clicking on the the cross icon ");

	}


	public void clearAllFiltersFromDqmView(SoftAssert softAssert) {

		common.waitForElementToBeClickable(ellipsisIconDQMFilters, 10).click();
		common.log("Click on Ellipsis Icon for at DQM Filters. ");
		common.waitForElementToBeClickable(clearAllFiltersDQm, 10).click();
		common.log("Click on Clear All Filters. ");

		common.waitForElementToBeClickable(ellipsisIconDQMFilters, 10).click();
		common.log("Click on Ellipsis Icon for at DQM Filters. ");
		common.waitForElementToBeClickable(clearAllFiltersDQm, 10).click();
		common.log("Click on Clear All Filters Again. ");
	}


	public void verifyNumberOfRulePresentOnCurrentDqmView(int numberOfExpectedRules, SoftAssert softAssert){
		softAssert.assertEquals(attributeBusinessRuleFields.size(), numberOfExpectedRules);
		softAssert.assertEquals(attributeBusinessRuleValues.size(), numberOfExpectedRules);

		List<String> attributeCompliantFields2 = attributeBusinessRuleFields.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Name of Attributes and Rules are: "+attributeCompliantFields2);

		List<String> attributeCompliantFieldValues2 = attributeBusinessRuleValues.stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
		common.log("Values are: "+attributeCompliantFieldValues2);

	}
}

	



