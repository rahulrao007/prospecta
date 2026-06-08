package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.AssertJUnit;
import org.testng.asserts.SoftAssert;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

public class DefaultClassDependencyPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;

    public DefaultClassDependencyPage(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void clickDataTab() {
        common.waitForElementToBeClickable(dataTab, 20).click();
    }

    public void navigate_To_Transaction_Screen() throws IOException {
        common.waitForElementToBeClickable(materialMaster, 20).click();
        common.waitForElementToBeClickable(newRecordBtn, 20).click();
        common.waitForElementToBeClickable(DescriptionRuleFlow, 10).click();  // Select Flow
    }

    public void verify_Default_Dependency_For_Class(SoftAssert softAssert) throws IOException {
        common.waitForElementToBeClickable(materialType, 10).click();
        common.fieldClear(materialType, "Clearing Material type field");
        ArrayList<String> getMaterialType = Common.getColumnDataComponentTestData("QAA-TC-15717", "Material Type");
        common.jsClick(materialType);
        common.findElement(materialType).sendKeys(getMaterialType.get(0));
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(sparePartOption);
        common.jsClick(sparePartOption);
        String getValueOfMaterialType = common.findElement(materialType).getAttribute("value");
        creationOfParentWithChild.setMaterialType(getValueOfMaterialType);
        common.log("Value under Material Type is " + creationOfParentWithChild.getMaterialType());

        //Class
        common.waitForElementToBeClickable(classField, 20).click();
        ArrayList<String> getClassField = Common.getColumnDataComponentTestData("QAA-TC-15717", "Class Field");
        common.type(classField,"qwer");
        common.waitUntilElementToBeVisible(qwertyClassOption);
        common.jsClick(qwertyClassOption);
        String getValueOfClassField = common.findElement(classField).getAttribute("value");
        creationOfParentWithChild.setClassField(getValueOfClassField);
        common.log("Value under Class field is" + creationOfParentWithChild.getClassField());

        common.waitForElementToBeClickable(jumpTo, 10).click();
        common.waitForElementToBeClickable(selectbascidata1, 5).click();
        common.waitForElementToBeVisible(xplantstatus, 10);
        String xplantmaterialFieldValue = xplantstatus.getAttribute("value");
        common.log("Verifying x-plant Material Status: " + xplantmaterialFieldValue);

        ArrayList<String> xplantmaterialValueFetchedFromExcel = Common.getColumnDataComponentTestData("QAA-TC-15717", "X-Plant Material Status");

        softAssert.assertEquals(xplantmaterialFieldValue, xplantmaterialValueFetchedFromExcel.get(0).trim(), "Assertion Failed for x-plant Material Status on ui is : " + xplantmaterialFieldValue + " However, expected value from excel was : " + xplantmaterialValueFetchedFromExcel.get(0).trim());

        common.waitForElementToBeClickable(jumpTo, 10).click();
        common.waitForElementToBeClickable(selectheaderdata, 10).click();

        common.waitForElementToBeVisible(classField, 10);
        common.jsClick(classField);
        common.fieldClear(classField, "remove the value from class field");

        ArrayList<String> getClassFieldValue = Common.getColumnDataComponentTestData("QAA-TC-15717", "Class Field");
        common.type(classField,"WHEEL");
        common.waitUntilElementToBeVisible(wheelbearingClassOption);
        common.jsClick(wheelbearingClassOption);
        String getValueOfClassFieldData = common.findElement(classField).getAttribute("value");

        common.log("The value of getValueOfClassFieldData is  : " + getValueOfClassFieldData);
        creationOfParentWithChild.setClassFieldValue(getValueOfClassFieldData);
        common.log("Value under Class field is" + creationOfParentWithChild.getClassFieldValue());

        //Attribute Value
        common.waitForElementToBeClickable(attLength, 20).click();
        ArrayList<String> getattLength = Common.getColumnDataComponentTestData("QAA-TC-15717", "Length");
        common.findElement(attLength).sendKeys(getattLength.get(0));
        String getValueOfAttLength = common.findElement(attLength).getAttribute("value");
        creationOfParentWithChild.setattLength(getValueOfAttLength);
        common.log("Value under Length field is" + creationOfParentWithChild.getattLength());

        //Verify target value
        common.waitForElementToBeClickable(jumpTo, 10).click();
        common.waitForElementToBeClickable(selectbascidata1, 5).click();
        common.waitForElementToBeVisible(xplantstatus, 10);
        String xplantmaterialFieldTargetValue = xplantstatus.getAttribute("value");
        common.log("Verifying x-plant Material Status: " + xplantmaterialFieldTargetValue);

        ArrayList<String> xplantmaterialFieldTargetValueFetchedFromExcel = Common.getColumnDataComponentTestData("QAA-TC-15717", "X-Plant Material Status");

        softAssert.assertEquals(xplantmaterialFieldTargetValue, xplantmaterialFieldTargetValueFetchedFromExcel.get(1).trim(), "Assertion Failed for x-plant Material Status on ui is : " + xplantmaterialFieldTargetValue + " However, expected from excel was : " + xplantmaterialFieldTargetValueFetchedFromExcel.get(1).trim());

        common.waitForElementToBeClickable(submitBtn, 10).click();

    }
}
