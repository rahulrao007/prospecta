package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.PlatformObjectEntity;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class GroupFlowClaimPage extends Locators {
	Common common;
	IAuthenticationService authenticationService;
	IEnvironmentService environmentService;
	PlatformObjectEntity platformObjectEntity;
	LoginPage loginPage;

	public GroupFlowClaimPage(WebDriver driver) throws Exception {
		super(driver);
		SoftAssert softAssert = new SoftAssert();
		common = new Common(driver);
		PageFactory.initElements(this.driver, this);
		authenticationService = new AuthenticationService();
		environmentService = new EnvironmentService();
		platformObjectEntity = new PlatformObjectEntity();
		loginPage = new LoginPage(driver);
	}

	public void searchFlowNew() {
		common.waitForElementToBeVisible(flowSearchInputField, 10);
		common.selectValueFromDropdown(flowSearchInputField, "", "BulkFlowQAR");
	}

	public void clickFlowNew() {
		common.waitForElementToBeVisible(bulkflow, 10);
		common.jsClick(bulkflow);
	}

	public void volumeUnitField() {
		common.waitForElementToBeVisible(volumeUnitField, 100);
		common.jsClick(volumeUnitField);

	}

	public String materialDesc() throws Exception {
//    	common.waitForElementToBeVisible(materialDescriptionFieldInput, 100);
		common.waitForElementToBeClickable(materialDescriptionFieldInput, 30);
		common.jsClick(materialDescriptionFieldInput);
		String automationNumber = common.getUniqueNumber_HHmmssddMMyyyy();
		common.type(materialDescriptionFieldInput, automationNumber);
		return automationNumber;

	}

	public void materialTypeField() {
		common.waitUntilElementToBeVisible(materialType);
		common.jsClick(materialType);
		common.waitUntilElementToBeVisible(dropValue);
		common.type(materialType, "ERSA");
		common.waitForElementToBeClickable(sparePartOption, 30);
		common.waitUntilElementToBeVisible(sparePartOption);
		common.jsClick(sparePartOption);
	}

	public void submitMessageToster() {
		common.waitForElementToBeVisible(recordCreationSuccessfully, 30);
		common.refreshPage();
	}

	public void groupBy() {
		common.waitForElementToBeVisible(groupBy, 30);
		common.waitForElementToBeClickable(groupBy, 20);
		common.jsClick(groupBy);
	}

	public void groupByFlow() {
		common.waitForElementToBeVisible(groupFlow, 30);
		common.waitForElementToBeClickable(groupFlow, 20);
		common.jsClick(groupFlow);
		common.refreshPage();
	}

	public void groupByDataSetclick() {
		common.waitForElementToBeVisible(groupByFlowDataset, 30);
		common.waitForElementToBeClickable(groupByFlowDataset, 20);
		common.jsClick(groupByFlowDataset);
//    	common.keyPressUsingActionClass(Keys.ESCAPE);
	}

	public void groupByFlowDataSetSearch() {
		// common.waitForElementToBeVisible(GroupByFlowDatasetSearch, 30);
		common.waitForElementToBeClickable(groupByFlowDatasetSearch, 20);
		common.type(groupByFlowDatasetSearch, "Material Master");
		// common.keyPressUsingActionClass(Keys.ESCAPE);
	}

	

	public void groupByFlowDataSetCheckBox() {
		common.waitForElementToBeClickable(clickCheckbox, 20);
		common.jsClick(clickCheckbox);
		common.keyPressUsingActionClass(Keys.ESCAPE);
	}




	public void groupByFlowFilter() {
		common.waitForElementToBeClickable(groupByFlowFilter, 30);
		common.jsClick(groupByFlowFilter);
	}

	public void groupByFlowFilterSearch() {
		// common.waitForElementToBeVisible(GroupByFlowDatasetSearch, 30);
		common.waitForElementToBeClickable(groupByFlowDatasetSearch, 20);
		common.type(groupByFlowDatasetSearch, "BulkFlowQAR");

	}

	
	

	public void groupByFlowCheckBox() {
		common.waitForElementToBeClickable(clickFlowCheckbox, 20);
		common.jsClick(clickFlowCheckbox);
		common.keyPressUsingActionClass(Keys.ESCAPE);
	}


	public void expandIcon() {
		common.waitUntilElementToBeClickable(groupFlowExpandIcon);
		common.jsClick(groupFlowExpandIcon);
	}

	public void selectRecordForClaim() {
		common.waitForElementToBeClickable(actionIconInbox, 20);
		common.jsClick(actionIconInbox);
		common.log("single record clicked");
	}
	
	

	public void claimButton() {
		common.waitForElementToBeVisible(claimButton, 30);
		common.waitForElementToBeClickable(claimButton, 20);
		common.jsClick(claimButton);
	}

	public void claimMessageToster() {
		common.waitForElementToBeVisible(claimMessage, 30);
		common.refreshPage();
	}

	public void closeSideSheet() {
		common.waitForElementToBeVisible(crossIconForClaimPopup, 30);
		common.waitForElementToBeClickable(crossIconForClaimPopup, 20);
		common.jsClick(crossIconForClaimPopup);
		common.refreshPage();

	}

	public void clickOnMyTask() {
		common.waitForElementToBeVisible(clickMyTask, 30);
		common.waitForElementToBeClickable(clickMyTask, 20);
		common.jsClick(clickMyTask);

	}

	public void clickOnUnclaim() {
		common.waitForElementToBeVisible(unclaimButton, 30);
		common.waitForElementToBeClickable(unclaimButton, 20);
		common.jsClick(unclaimButton);
	}

	public void unclaimMessageToster() {
		common.waitForElementToBeVisible(unclaimMessage, 30);
		common.refreshPage();
	}




}
