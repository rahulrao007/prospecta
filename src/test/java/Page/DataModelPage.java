package Page;

import ServiceHelper.AuthenticationService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;


public class DataModelPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    LoginPage loginPage;

    public DataModelPage(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        loginPage = new LoginPage(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
    }

    public void verify_That_The_User_Should_Be_Able_To_View_The_Relationship_Between_Parent_And_Child_Option(SoftAssert softAssert,String dataModelName,String newDataModelLabelName) throws Exception {
        common.waitUntilElementToBeVisible(newDataModelButton);
        common.log("Click on new Data Model Button");
        common.jsClick(newDataModelButton);

        common.waitUntilElementToBeVisible(nameInputNewDataModel);
        common.log("Enter Data Model name: " + dataModelName);
        common.type(nameInputNewDataModel, dataModelName);

        common.waitUntilElementToBeVisible(plusIconDataModelDefinition);
        common.log("Click on Plus Icon Data Model Definition");
        common.jsClick(plusIconDataModelDefinition);

        common.waitUntilElementToBeVisible(searchDataModelDefinitionPlus);
        common.jsClick(searchDataModelDefinitionPlus);
        common.log("Click on search field and search Active dataset");
        searchDataModelDefinitionPlus.sendKeys("Active dataset");
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(activeDatasetOption);
        common.log("Click on Active Dataset Option");
        common.jsClick(activeDatasetOption);

        common.waitUntilElementToBeVisible(newDataModelLabelInput);
        newDataModelLabelInput.sendKeys(newDataModelLabelName);
        common.log("Enter Active Dataset Option Label: " + dataModelName);

        common.moveToElement(tooltipIconForLabelField);
        common.log("Verify tooltip of label: "+contentOfTooltipLabel.getText());
        Assert.assertNotNull(contentOfTooltipLabel.getText());

        common.waitUntilElementToBeVisible(plusIconActiveDataset);
        common.log("Click on Plus Icon Active Dataset");
        common.jsClick(plusIconActiveDataset);

        common.waitUntilElementToBeVisible(childOption);
        common.log("Click on Child Option");
        common.jsClick(childOption);

        common.waitUntilElementToBeVisible(searchDataModelDefinitionPlus);
        common.jsClick(searchDataModelDefinitionPlus);
        common.log("Click on search field for child and search Address Maintenance");
        searchDataModelDefinitionPlus.sendKeys("Address Maintenance");
        common.waitUntilElementToBeVisible(addressMaintenanceChildOption);
        common.log("Click on Address Maintenance Child Option");
        common.jsClick(addressMaintenanceChildOption);

        common.waitUntilElementToBeVisible(addressMaintenanceLabel);
        common.log("Click on Address Maintenance Label");
        common.jsClick(addressMaintenanceLabel);

        common.waitUntilElementToBeVisible(defineDatasetReferenceLabel);
        common.log("Verified Define Dataset Reference Label");
        common.waitUntilElementToBeVisible(inputParentField);
        softAssert.assertTrue(common.isElementDisplayed(inputParentField));
        common.log("Verified Input Parent Field");
        common.waitUntilElementToBeVisible(inputChildField);
        softAssert.assertTrue(common.isElementDisplayed(inputChildField));
        common.log("Verified Input Child Field");

        common.waitUntilElementToBeVisible(labelInputNewDataModel);
        String eleNewDataModelLabelName=common.generateRandomChars(10);
        common.log("Enter Label name: " +eleNewDataModelLabelName);
        common.type(labelInputNewDataModel,"Dataset" + eleNewDataModelLabelName);

        common.waitUntilElementToBeVisible(defineDatasetReferenceInputNewDataModel);
        common.jsClick(defineDatasetReferenceInputNewDataModel);
        common.log("Click on Define Dataset Reference input field");

        common.waitUntilElementToBeVisible(referenceRecordOption);
        common.jsClick(referenceRecordOption);
        common.log("Select Reference Record option in Define Dataset Reference field");

        common.findElementBy(addAnotherFieldNewDataModel,"Finding and Clicking Add another field").click();
        softAssert.assertTrue(common.isElementDisplayed(addAnotherFieldNewDataModel));
        common.log("Verified Add another field");

        common.findElementBy(deleteIconDefineRelationDatasetNewDataModel,"Finding and Clicking Delete icon for Define Relation Dataset").click();
        softAssert.assertTrue(common.isElementDisplayed(deleteIconDefineRelationDatasetNewDataModel));
        common.log("Verified Delete icon for Define Relation Dataset");

        common.waitUntilElementToBeVisible(inputParentField);
        common.jsClick(inputParentField);
        common.log("Click on Select Parent  input field");

        common.waitUntilElementToBeVisible(fieldNameOption);
        common.moveToElementAndClick(fieldNameOption);
        common.log("Selected Field Name Option from Parent dropdown");

        common.waitUntilElementToBeVisible(inputChildField);
        common.jsClick(inputChildField);
        common.log("Click on Select Child input field");

        common.waitUntilElementToBeVisible(cityPostalCodeOption);
        common.moveToElementAndClick(cityPostalCodeOption);
        common.log("Selected City Postal Code Option from Child dropdown");

        common.waitUntilElementToBeVisible(saveButton);
        common.jsClick(saveButton);
        common.log("Click on Save button");

        common.refreshPage();

    }

    public void deleteCreatedDataModel(String dataModelName) {
        common.waitUntilElementToBeVisible(dataModelSearch);
        common.fieldClear(dataModelSearch,"Clearing the fields");
        common.log("Click on Data model Tab");
        common.jsClick(dataModelSearch);

        common.log("Search Data Model: " + dataModelName);
        common.type(dataModelSearch, dataModelName);

        common.waitUntilElementToBeVisible(firstDataModelEllipsis);
        common.jsClick(firstDataModelEllipsis);
        common.log("Click on Ellipsis icon for Searched Data Model: " + dataModelName);

        common.waitUntilElementToBeVisible(deleteOption);
        common.waitUntilElementToBeClickable(deleteOption).click();
        common.log("Click on the ellipsis icon and click on Delete button");
    }
}