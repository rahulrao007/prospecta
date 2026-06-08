package Page;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
/*import Utils.Entity.DataScopeFilters;
 */import Utils.Entity.PlatformObjectEntity;
 import contracts.IAuthenticationService;
 import contracts.IEnvironmentService;
import groovyjarjarantlr4.v4.runtime.tree.xpath.XPath;

 /*import org.openqa.selenium.WebDriver;

import Utils.Locators;
  */
 public class DIW_Duplicate_Rule_Page extends Locators {

	 Common common;
	 IAuthenticationService authenticationService;
	 IEnvironmentService environmentService;
	 /*
	  * DataScopeFilters dataScopeFilters;
	  */	PlatformObjectEntity platformObjectEntity;


	  public DIW_Duplicate_Rule_Page(WebDriver driver) {
		  super(driver);
		  common = new Common(driver);
		  PageFactory.initElements(this.driver, this);
		  authenticationService = new AuthenticationService();
		  environmentService = new EnvironmentService();
		  /*dataScopeFilters = new DataScopeFilters();*/
		  platformObjectEntity = new PlatformObjectEntity();
	  }
	  public void verify_Selection_Of_Business_Rule_And_Datascope(SoftAssert softAssert) throws IOException, InterruptedException {

		  common.pause(10);
		  common.log("click on Diw Header");
		  common.waitUntilElementToBeVisible(diw);
		  common.waitUntilElementToBeClickable(diw);
		  common.jsClick(diw);
		  common.pause(10);
		  common.log("click on checkdata");
		  common.waitUntilElementToBeVisible(checkData);
		  common.jsClick(checkData);
		  common.pause(10);
		  common.log("enter the dataset name i.e material master");
		  common.waitUntilElementToBeVisible(searchModule);
		  ArrayList<String> getMMDataset = Common.getColumnDataComponentTestData("QAA-TC-485", "Search modules");
		  common.jsClick(searchModule);
		  common.findElement(searchModule).sendKeys(getMMDataset.get(0));
		  common.pause(10);
		  common.log("hover on Material master dataset");
		  Actions a = new Actions(driver);
		  common.pause(10);
		  a.moveToElement(materialMasterModule).perform();
		  common.pause(10);
		  common.log("click on new schema");
		  common.waitUntilElementToBeVisible(newSchemaIcon);
		  common.findElement(newSchemaIcon).click();
		  common.log("clear schema name");
		  common.waitUntilElementToBeVisible(schemaName);
		  common.pause(10);
		  common.findElement(schemaName).click();
		  common.fieldClear(schemaName, "clear new schema name");
		  common.log("enter schema name");

		  ArrayList<String> getSchemaName = Common.getColumnDataComponentTestData("QAA-TC-485", "Schema name");
		  common.findElement(schemaName).click();
		  common.pause(5);
		  common.findElement(schemaName).sendKeys(getSchemaName.get(0)+common.generateRandomNumber(3));
		  common.pause(10);

		  common.log("create a new business rule for the schema");
		  common.waitForElementToBeClickable(typeRuleNametoAddDropDown,10);
		  common.pause(10);
		  common.findElement(typeRuleNametoAddDropDown).click();
		  common.pause(10);
		  common.log("select business rule");
		  ArrayList<String> getBusinessRule = Common.getColumnDataComponentTestData("QAA-TC-485", "Business Rule Name");
		  //common.findElement(searchFilterDS).click();
		  common.jsClick(typeRuleNametoAddDropDown);
		  common.findElement(typeRuleNametoAddDropDown).sendKeys(getBusinessRule.get(0));
		  common.pause(10);
		  common.waitUntilElementToBeVisible(dropValue1);
		  dropValue1.click();
//		  common.findElement(typeRuleNametoAddDropDown).sendKeys(Keys.DOWN);
//		  common.findElement(typeRuleNametoAddDropDown).sendKeys(Keys.ENTER);
		  common.pause(10);

		  common.log("click on datascope dropdown field");
		  common.waitUntilElementToBeVisible(selectDataScope);
		  common.findElement(selectDataScope).click();
		  common.pause(10);
		  common.log("click on new datascope");
		  common.waitUntilElementToBeVisible(newDataScope);
		  common.findElement(newDataScope).click();
		  common.log("enter Datascope Name");

		  common.waitUntilElementToBeVisible(enterDataScopeName);
		  ArrayList<String> getDataScopeName = Common.getColumnDataComponentTestData("QAA-TC-485", "Datascope Name");
		  common.findElement(enterDataScopeName).click();
		  common.findElement(enterDataScopeName).sendKeys(getDataScopeName.get(0)+common.generateRandomNumber(3));
		  common.pause(10);

		  common.log("click on search filter");
		  common.waitUntilElementToBeVisible(searchFilterDS);
		  common.pause(10);
		  common.log("apply Division Header filter");
		  ArrayList<String> getDivisionField = Common.getColumnDataComponentTestData("QAA-TC-485", "Header Field");
		  //common.findElement(searchFilterDS).click();
		  common.jsClick(searchFilterDS);
		  common.findElement(searchFilterDS).sendKeys(getDivisionField.get(0));
		  common.pause(10);

		  common.log("click on division");
		  common.waitUntilElementToBeVisible(division);
		  common.jsClick(division);
		  common.pause(10);

		  /*common.findElement(Dsvalue).click();
		common.pause(10);*/

		  common.log("select Product Division 01 from the dropdown");
		  ArrayList<String> getDivision = Common.getColumnDataComponentTestData("QAA-TC-485", "Value");
//		  common.findElement(Dsvalue).click();
		  common.findElement(typeToSearch).sendKeys(getDivision.get(0));
		  common.pause(10);
		  common.findElement(ProductDivision01).click();
		  common.pause(20);

		  common.log("click on save button");
		  common.findElement(typeToSearch).sendKeys(Keys.ESCAPE);
		  common.pause(20);
		  common.waitForElementToBeClickable(datascopeSaveBtn,10);
		  //   common.waitForElementToBeClickable(datascopeSaveBtn,10).click();
		  common.jsClick(datascopeSaveBtn);
		  common.pause(20);
		  //			common.jsClick(datascopeSaveBtn);
		  //			common.pause(20);

		  if (common.isElementDisplayed(closeDataScopePopup)){
			  common.jsClick(closeDataScopePopup);
		  }
		  common.log("verify number of records for the datascope");
		  common.waitUntilElementToBeVisible(datascopeHeader);
		  String scopeRecordCount=common.findElement(datascopeHeader).getText();
		  common.log(scopeRecordCount);
		  String numberOfRecord = scopeRecordCount.substring(0, 5);
//		  String[] scopeRecordCountMsg = scopeRecordCount.trim().split(" ");
//		  Integer numberOfRecord = Integer.parseInt(scopeRecordCountMsg[scopeRecordCountMsg.length - 2]);
		  log("total number of records for datascope --> "+ numberOfRecord);
		  common.log("click on select DataScope");

		  common.waitUntilElementToBeVisible(selectDatascope);

		  //common.findElement(selectDataScope).click();

		  common.jsClick(selectDataScope);

		  common.pause(10);

		  common.log("select configured Datascope");

		  common.waitUntilElementToBeVisible(selectCreatedDataScope);

		  //common.findElement(selectCreatedDataScope).click();

		  common.jsClick(selectCreatedDataScope);

		  common.pause(10);

		  /*
		   * common.log("click on select DataScope");
		   * 
		   * common.waitUntilElementToBeVisible(selectDatascope);
		   * 
		   * //common.findElement(selectDataScope).click();
		   * 
		   * common.jsClick(selectDataScope);
		   * 
		   * common.pause(10);
		   * 
		   * common.log("select configured Datascope");
		   * 
		   * common.waitUntilElementToBeVisible(selectCreatedDataScope);
		   * 
		   * //common.findElement(selectCreatedDataScope).click();
		   * 
		   * common.jsClick(selectCreatedDataScope);
		   * 
		   * common.pause(10);
		   */

		  common.log("click on check data");
		  common.waitUntilElementToBeVisible(schemaRunCheckData);
		  // common.findElement(schemaRunCheckData).click();
		  common.jsClick(schemaRunCheckData);
		  common.pause(10);
		  common.log("click on running schema under overview");
		  common.waitUntilElementToBeVisible(runningSchemaUnderOverview);
		  common.pause(10);
		  common.jsClick(runningSchemaUnderOverview);
		  common.pause(10);

		  common.pause(500);

		  common.refreshPage();
		  common.pause(20);
		  common.log("verify the schema output header title");
		  common.waitUntilElementToBeVisible(Schemadatascope);
		  common.refreshPage();
		  common.pause(10);
		  common.log("verify number of records Schemadatascope");
		  common.refreshPage();
		  common.pause(10);
		  common.waitUntilElementToBeVisible(Schemadatascope);
		  String count=common.findElement(Schemadatascope).getText();
		  common.log("verify the record count after successful schema run ->" + count);

		  String[] tempSchemaOutputHeaderMsg = count.trim().split("\\(");
		  String[] schemaOutputHeaderMsg = tempSchemaOutputHeaderMsg[1].trim().split(" ");
		  Integer numberOfRecordforOutput = Integer.parseInt(schemaOutputHeaderMsg[0]);
		  String numberOfRecordforOutput1 = String.valueOf(numberOfRecordforOutput);
		  log("total number of records for Output schema --> "+ numberOfRecordforOutput1);
		  common.pause(10);
		  common.refreshPage();
		  common.pause(60);
		  softAssert.assertEquals(numberOfRecordforOutput1, numberOfRecord, " the number of records on the output screen and datascope records matched");
		  softAssert.assertAll();
		  /* common.waitUntilElementToBeVisible(firstRowUnderTab);
		  WebElement errorRecord =common.findElement(firstRowUnderTab);
		  if(errorRecord != null) {
			  //WebElement topErrorRecordRow = errorRecord.get(0);
			  List<WebElement> errorRecords = errorRecord.findElements(By.tagName("td"));
			  WebElement fourthEelement = errorRecords.get(3);
			  WebElement fifthElement = errorRecords.get(4);
			  String errMsgOnOutputScreen = fifthElement.getText();
			  errMsgOnOutputScreen = errMsgOnOutputScreen.trim();
			  log("error message coming properly --> " + fourthEelement.getText() +" message for blank field ---> "+ fifthElement.getText());
		  }else {
			  log("No error record found");
		  } */
		  common.refreshPage();
		  common.waitForLoad(driver);
		  common.waitUntilElementToBeVisible(Group1);
		  common.jsClick(Group1);
		  common.pause(5);

		  common.waitUntilElementToBeClickable(configicon);
		  common.jsClick(configicon);
		  common.pause(20);

		  common.log("apply Short Description fields from Config icon");

		  ArrayList<String> getshortdesc = Common.getColumnDataComponentTestData("QAA-TC-485", "Field");
		  common.waitUntilElementToBeVisible(cogSearchCloumns);

		  common.findElement(cogSearchCloumns).sendKeys(getshortdesc.get(0));

		  common.pause(20);

		  common.log("select Short Description");

		  common.waitUntilElementToBeVisible(Shortdescccog);

		  //common.findElement(plantFromCog).click();

		  common.jsClick(Shortdescccog);

		  common.pause(20);

		  common.log("click on save button");

		  common.waitUntilElementToBeVisible(saveCogView);

		  common.findElement(saveCogView).click();

		  common.pause(30);

		  String val1 = Duprecord1.getText();
		  String val2 = Duprecord2.getText();
		  common.log(val1);
		  common.log(val2);

		  softAssert.assertEquals(val1, val2, " Both String Matched hence duplicacy found");
		  softAssert.assertAll();

		  System.out.println("matched successful");

		  //List<WebElement> groups = common.findElement(duplicateGroups);
		  List<WebElement> groups=  driver.findElements(By.xpath("//mat-list//mat-list-item[1]//span[1]//div[1]//p"));

		  int sum = 0;	  
		  for (WebElement webElement : groups) {
			  sum+=   Integer.parseInt( webElement.getText());
		  }

		  System.out.println(sum);

		  common.log("Refine the schema");
		  common.jsClick(refineButtonDIW);

		  common.waitUntilElementToBeVisible(schemaRunCheckData);
		  common.jsClick(schemaRunCheckData);
		  common.log("Click on check data");

		  common.waitUntilElementToBeVisible(successMessageToast);
		  common.log("verified message after refine and check data: "+successMessageToast.getText());

		  Assert.assertEquals("Schema run triggered successfully",successMessageToast.getText());
		  common.pause(10);

		  common.log("delete the schema");

		  common.findElement(overviewInDiw).click();

		  common.pause(10);

		  common.findElement(ellipsisIconForDiwSchemaUnderOverview).click();

		  common.waitUntilElementToBeVisible(executionHistoryOption);
		  common.log("Verified option Execution History");

		  common.pause(10);

		  common.log("delete the schema");

		  common.waitUntilElementToBeVisible(deleteSchema);

		  common.findElement(deleteSchema).click();

		  common.pause(10);

		  common.log("Click on confirm button in popup");
		  common.waitUntilElementToBeVisible(confirmButton);

		  common.findElement(confirmButton).click();
	  
	  }
 }