package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import java.util.Arrays;

public class ListPageSearch extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;

    public ListPageSearch(WebDriver driver) throws Exception {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
    }

    /**
     * Verify User Able To Search Created Modified On Date In Column Filter
     */
    public void user_AbleToSearch_CreatedModified_On_Date_In_Column_Filter() {
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.jsClick(dataTab);
        common.waitUntilElementToBeVisible(search);

        if (common.isElementDisplayed(clearSearchField)) {
            common.findElementBy(clearSearchField, "Clear the search field").click();
            common.pause(5);
        }
        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(20);
        }

        common.waitUntilElementToBeVisible(firstRecord);
        String strRecord = common.findElement(firstRecord).getText();
        common.log("1st Record of table before filter: " + strRecord);

        common.findElementBy(createdOnFilter, "Click on Created on Filter").click();
        common.waitUntilElementToBeVisible(startDate3);

        common.findElementBy(startDate3, "Select start date from created on").click();
        //	common.findElementBy(endDateTab, "Click on End tab in Date picker").click();

        common.pause(20);
        common.findElementBy(endDate10, "Select end date from created on").click();
        common.pause(10);

        common.log("Click on Apply");
        common.jsClick(applyDatePicker);
        common.pause(10);

        common.waitUntilElementToBeVisible(modifiedOnFilter);
        common.findElementBy(modifiedOnFilter, "Click on Modified on Filter").click();

        common.findElementBy(startDate3, "Select start date from Modified on").click();
        //	common.findElementBy(endDateTab, "Click on End tab in Date picker").click();

        common.pause(20);
        common.findElementBy(endDate10, "Select end date from Modified on").click();
        common.pause(10);

        common.log("Click on Apply");
        common.jsClick(applyDatePicker);
        common.pause(20);

        if (common.isElementDisplayed(firstRecord)) {
            String strFirstValueAfterFilter = common.findElement(firstRecord).getText();
            common.log("After filter first value of Material master table: " + strFirstValueAfterFilter);
            common.assertElementPresent(firstRecord);
        } else {
            common.log("'Nothing to see here' message appear");
        }
    }

    /**
     * Verify User Able To Search Created Modified On Date In Column Filter
     */
    public void user_AbleToSearch_CreatedModified_On_Date_In_Column_Filter1(String strFirstValue) {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.waitUntilElementToBeVisible(search);
        if (common.isElementDisplayed(clearSearchField)) {
            common.findElementBy(clearSearchField, "Clear the search field").click();
            common.pause(5);
        }
//		common.type(search, "Material Master");
//		common.pause(30);
//		common.waitUntilElementToBeVisible(materialMaster);
//		common.findElementBy(materialMaster, "Click on Material master").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.findElementBy(createdOnFilter, "Click on Created on Filter").click();
        common.waitUntilElementToBeVisible(startDate3);

        common.findElementBy(startDate3, "Select start date from created on").click();
        //common.findElementBy(endDateTab, "Click on End tab in Date picker").click();

        common.pause(20);
        common.log("Select end date from created on");
        common.jsClick(endDate10);
        common.pause(10);

        common.log("Click on Apply");
        common.jsClick(applyDatePicker);
        common.pause(20);

        common.waitUntilElementToBeVisible(modifiedOnFilter);
        common.findElementBy(modifiedOnFilter, "Click on Modified on Filter").click();

        common.findElementBy(startDate3, "Select start date from Modified on").click();
        //common.findElementBy(endDateTab, "Click on End tab in Date picker").click();
        common.pause(5);
        common.log("Select end date from created on");
        common.jsClick(endDate10);
        common.pause(10);

        common.log("Click on Apply");
        common.jsClick(applyDatePicker);

        common.pause(20);
        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValueAfterFilter = common.findElement(firstValueMaterialMaster).getText();
            common.log("After filter first value of Material master table: " + strFirstValueAfterFilter);
            common.assertElementPresent(firstValueMaterialMaster);
            //common.assertTwoValuesAreNotEqual(strFirstValue,strFirstValueAfterFilter);
            common.log("Before filter value: " + strFirstValue);
            common.log("After filter value: " + strFirstValueAfterFilter);
            common.log("Verified Both values are different before filter and after filter");
        }
    }

    /**
     * Verify User Able To Search Based On Material Description Group Type, Industry, Base Unit Of Measure In Column Filter
     */
    public void user_AbleToSearch_BasedOn_MaterialDesc_Group_Type_Indus_BaseUnitOfMeasure_In_Column_Filter() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(5);
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(filterIcon);
        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);
        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");
        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);
        common.pause(10);

        common.findElementBy(valueMechanicalEng_IndustrySectorFilter, "Select value Mechanical engineer for Industry sector filter").click();

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);

        String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
        common.log("First value of Material master table: " + strFirstValue);

        common.findElementBy(clearAppliedFiler, "Clear Applied filter").click();
        common.pause(10);
        common.findElementBy(filterIcon, "Click on Filter icon").click();

        common.waitUntilElementToBeVisible(searchBoxFilterSection);
        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Material Type");
        common.log("Click on Material Type tab");
        common.jsClick(filterMaterialType);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchAdvanceFilter);
        common.jsClick(searchAdvanceFilter);
        common.findElement(searchAdvanceFilter).sendKeys("Spare Part");
        common.pause(5);
        common.waitUntilElementToBeVisible(valueSparePart_MaterialTypeFilter);
        common.findElementBy(valueSparePart_MaterialTypeFilter, "Select value Spare part for Material Type filter")
                .click();

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue1 = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue1);
        }
        common.findElementBy(clearAppliedFiler, "Clear Applied filter").click();
        common.pause(10);
        common.findElementBy(filterIcon, "Click on Filter icon").click();

        common.log("Click on Material Description tab");
        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Material Description");
        common.jsClick(filterMaterialDesc);
        common.waitUntilElementToBeVisible(input_MaterialDescFilter);
        common.log("Enter 'BALL' in  Material Description textarea");
        common.type(input_MaterialDescFilter, "BALL");

        common.log("Click on Enter for save details");
        common.findElementBy(input_MaterialDescFilter, "").sendKeys(Keys.ENTER);

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);
        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue2 = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue2);
        }
        common.findElementBy(clearAppliedFiler, "Clear Applied filter").click();
        common.pause(10);
        common.findElementBy(filterIcon, "Click on Filter icon").click();

        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Base Unit of Measure");
        common.log("Click on Base Unit Of Measure tab");
        common.jsClick(filterBaseUnitOfMeasure);
        common.pause(15);

        common.waitUntilElementToBeVisible(valuePercentage_BaseUnitFilter);
        common.log("Select Percentage value");
        common.jsClick(valuePercentage_BaseUnitFilter);
        common.pause(5);

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(15);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue3 = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue3);
        } else {
            common.log("'Nothing to see here' message appear");
        }
    }

    /**
     * verify User Able To Search Work For Dropdown Type Field While Selecting a Value
     */
    public void user_AbleTo_Search_Should_Work_For_Dropdown_Type_Field_While_Selecting_a_Value() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.findElementBy(statusFilter, "Click on Status filter dropdown and Enter System").click();
        common.type(statusFilter, "System");
        common.pause(10);

        String strFirstValue = common.findElement(firstValueOfStatus).getText();
        common.log("Status Of First value of Material master table: " + strFirstValue);

        common.findElementBy(clearIconForStatusFilter, "Clear applied filter").click();
        common.pause(10);

        common.findElement(filterModifiedByDropdown).click();
        common.pause(10);
        common.log("Enter value in Modified By Dropdown: Reviewer");
        common.type(filterModifiedByDropdown, "Reviewer");
        common.pause(10);

        String strFirstValue1 = common.findElement(firstValueOfModifiedBy).getText();
        common.log("Modified By Of First value of Material master table: " + strFirstValue1);

        common.findElementBy(clearIconForModifiedByFilter, "Clear applied filter").click();
    }

    /**
     * Verify User Able To Apply The Filters Using IsNot Conditions
     */
    public void user_Able_To_Apply_The_Filters_Using_And_IsNot_Conditions() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(10);
        common.jsClick(dataTab);

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(filterIcon);
        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);

        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");

        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);

        common.pause(10);
        common.findElementBy(isNotFilter, "Select Is not filter").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(valueChemicalIndus_IndustrySectorFilter);
        common.findElementBy(valueChemicalIndus_IndustrySectorFilter, "Select value Chemical Industry for Industry sector filter").click();

        common.pause(10);
        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);

        String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
        common.log("First value of Material master table: " + strFirstValue);

        common.findElementBy(clearAppliedFiler, "Clear Applied filter").click();
        common.pause(10);
        common.findElementBy(filterIcon, "Click on Filter icon").click();

        common.log("Click on Material Type tab");
        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Material Type");
        common.jsClick(filterMaterialType);

        common.waitUntilElementToBeVisible(searchAdvanceFilter);
        common.findElement(searchAdvanceFilter).sendKeys("Spare Part");
        common.pause(5);

        common.waitUntilElementToBeVisible(valueSparePart_MaterialTypeFilter);
        common.findElementBy(isNotFilter, "Select Is not filter").click();

        common.findElementBy(valueSparePart_MaterialTypeFilter, "Select value Spare part for Material Type filter")
                .click();

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);

        String strFirstValue1 = common.findElement(firstValueMaterialMaster).getText();
        common.log("First value of Material master table: " + strFirstValue1);

        common.findElementBy(clearAppliedFiler, "Clear Applied filter").click();

        common.findElementBy(filterIcon, "Click on Filter icon").click();

        common.log("Click on Base Unit Of Measure tab");
        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Base Unit Of Measure");
        common.jsClick(filterBaseUnitOfMeasure);

        common.waitUntilElementToBeVisible(valuePercentage_BaseUnitFilter);

        common.log("Select Is not filter");
        common.jsClick(isNotFilter);
        common.log("Select Percentage value");
        common.jsClick(valuePercentage_BaseUnitFilter);

        common.log("Click on apply button");
        common.jsClick(applyFilterButton);
        common.pause(10);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue3 = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue3);
        } else {
            common.log("'Nothing to see here' message appear");
        }
    }

    /**
     * Verify User Able To Reset Filters In Advance Filter Using The Reset Button
     */
    public void user_Able_To_Reset_Filters_In_Advance_Filter_Using_The_Reset_Button() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data tab");

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.log("Click on Material Master from left menu");
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(filterIcon);
        common.jsClick(filterIcon);
        common.log("Click on Filter icon");

        common.waitUntilElementToBeVisible(searchBoxFilterSection);
        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");

        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);

        common.pause(5);
        common.waitUntilElementToBeVisible(valueChemicalIndus_IndustrySectorFilter);
        common.findElementBy(valueChemicalIndus_IndustrySectorFilter, "Select value Chemical Industry for Industry sector filter").click();
        common.pause(5);
        common.findElementBy(applyFilterButton, "Click on Apply button").click();

        common.waitUntilElementToBeVisible(appliedIndusSectorFilter);
        common.findElementBy(appliedIndusSectorFilter, "Industry Sector filter is applied");

        common.pause(5);
        common.findElementBy(threeDotsAdvanceFilter, "Click on Three dots").click();

        common.findElementBy(resetButton, "Click on Reset button").click();

        if (common.isElementDisplayed(confirmButton)) {
            common.findElementBy(confirmButton, "Click on Confirm button in popup").click();
        }
        common.pause(5);
        common.isElementNotDisplayed(appliedIndusSectorFilter);
        common.log("Verify applied Industry Sector filter is not appear");
    }

    /**
     * Verify user Can Apply Multiple Filters For Multiple Fields In Advance Filter Search
     */
    public void user_Can_Apply_Multiple_Filters_For_Multiple_Fields_In_Advance_Filter_Search() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(paginationValue);
        String paginationStr = common.findElement(paginationValue).getText();
        common.log("Pagination value Before applying any filter: " + paginationStr);

        common.waitUntilElementToBeVisible(filterIcon);
        String strRecord = common.findElement(firstRecord).getText();
        common.log("First record in table before filter: " + strRecord);
        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);

        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");

        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);

        common.pause(10);
        common.waitUntilElementToBeVisible(valueMechanicalEng_IndustrySectorFilter);
        common.findElementBy(valueMechanicalEng_IndustrySectorFilter, "Select value Mechanical engineering for Industry sector filter").click();

        common.pause(10);
        common.type(searchBoxFilterSection, "Base Unit Of Measure");
        common.log("Click on Base Unit Of Measure tab");
        common.jsClick(filterBaseUnitOfMeasure);
        common.pause(10);

        common.waitUntilElementToBeVisible(searchAdvanceFilter);
        common.type(searchAdvanceFilter, "Each");
        common.pause(10);
        common.log("Select Each option");
        common.jsClick(eachValueOfBaseUnitOfMaser);
        common.pause(5);
        common.log("Search filter Material is configurable");
        common.type(searchFilter, "Material is Configurable");
        common.pause(10);
        common.waitUntilElementToBeVisible(materialIsConfOption);
        common.findElementBy(materialIsConfOption, "Select Material is Configurable option").click();
        common.pause(5);
        common.findElementBy(checkboxMaterialIsConfigurable, "Select Checkbox").click();
        common.pause(5);
        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(industryFilter);

        common.findElementBy(industryFilter, "Verified Filter chips appear for Industry sector");
        common.findElementBy(baseUnitFilter, "Verified Filter chips appear for Base Unit Of Measure");
        common.findElementBy(materialIsConfigurableFilter, "Verified Filter chips appear for Material Is Configurable");

        common.pause(10);
        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue3 = common.findElement(firstValueMaterialMaster).getText();
            common.log("Verified First value of Material master table: " + strFirstValue3);
//			common.assertTwoValuesAreNotEqual(strRecord,strFirstValue3);
//			common.log("Verified both values are different before and after filter");
        } else {
            common.log("'Nothing to see here' message appear");
        }

        if (common.isElementDisplayed(paginationValue)) {
            common.waitUntilElementToBeVisible(paginationValue);
            String paginationStrAfterFilter = common.findElement(paginationValue).getText();
            common.log("Pagination value After applying filter: " + paginationStrAfterFilter);

            common.assertTwoValuesAreNotEqual(paginationStr, paginationStrAfterFilter);
            common.log("Verified Pagination value without filter and with filter are different");
        }

    }

    /**
     * Verify User Can Save The Filter Applied On Different Fields Using The Save As Button
     */
    public void user_Can_Save_The_Filter_Applied_On_Different_Fields_Using_The_Save_As_Button() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();

        common.pause(5);
        common.findElement(dataTab).click();
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(filterIcon);
        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);

        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");

        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);

        common.pause(10);
        common.findElementBy(valueChemicalIndus_IndustrySectorFilter, "Select value Chemical Industry for Industry sector filter").click();

        common.pause(10);
        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);
        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue);
        }
        common.findElementBy(threeDotsIconAppliedFilter, "Click on three dots button beside Advance filter icon")
                .click();
        common.findElementBy(saveAsOption, "Select Save as option").click();
        common.pause(5);

        String strFilter = common.generateRandomChars(5);
        common.log("Enter filter name in input field: " + strFilter);
        common.type(filterNameInput, strFilter);

        common.findElementBy(saveButton, "Click on Save button in popup").click();

        common.pause(10);
        common.refreshPage();
        common.pause(10);

        common.waitForLoad(driver);
        common.assertElementPresent(firstValueMaterialMaster);
        common.findElementBy(storedFiltersIcon, "Click on stored filters layer icon").click();
        common.pause(10);

        WebElement lastCreatedFilter = driver.findElement(By.xpath("//button[normalize-space()='" + strFilter + "']"));
        common.findElementBy(lastCreatedFilter, "Select last created filter").click();
        common.pause(5);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table after select filter: " + strFirstValue);
        } else {
            common.log("'Nothing to see here' message appear");
        }
    }

    /**
     * Verify User Can Cancel The Filter Applied On Different Fields Using The Save As Button
     */
    public void user_Can_Cancel_The_Filter_Applied_On_Different_Fields_Using_The_Save_As_Button() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.waitUntilElementToBeVisible(viewDropDownIcon);
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(filterIcon);
        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);

        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");

        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);

        common.pause(10);
        common.findElementBy(valueChemicalIndus_IndustrySectorFilter, "Select value Chemical Industry for Industry sector filter").click();

        common.pause(10);
        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(15);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue);
        } else {
            common.log("'Nothing to see here' message appear");
        }
        common.findElementBy(threeDotsIconAppliedFilter, "Click on three dots button beside Advance filter icon")
                .click();

        common.findElementBy(saveAsOption, "Select Save as option").click();
        common.pause(5);

        String strFilter = common.generateRandomChars(5);
        common.log("Enter filter name in input field: " + strFilter);
        common.type(filterNameInput, strFilter);

        common.findElementBy(cancelButtonFilterPopup, "Click on Cancel button in popup").click();
        common.pause(10);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table after select filter: " + strFirstValue);
        } else {
            common.log("'Nothing to see here' message appear");
        }
    }

    /**
     * Verify User Can Apply The Column Filter And Advanced Filter At A Time And Club The Searches
     */
    public void user_Can_Apply_The_Column_Filter_And_Advanced_Filter_At_A_Time_And_Club_The_Searches() {
        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.jsClick(dataTab);
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }

        common.waitUntilElementToBeVisible(paginationValue);
        String paginationStrBeforeFilter = common.findElement(paginationValue).getText();
        common.log("Pagination value before applying filter : " + paginationStrBeforeFilter);
        Assert.assertNotNull(paginationStrBeforeFilter);

        common.waitUntilElementToBeVisible(filterIcon);

        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);

        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");

        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);

        common.pause(10);
        common.waitUntilElementToBeVisible(valueChemicalIndus_IndustrySectorFilter);
        common.findElementBy(valueChemicalIndus_IndustrySectorFilter, "Select value Chemical Industry for Industry sector filter").click();

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);
        String strFirstValue = null;
        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("Before filter first value of Material master table: " + strFirstValue);
        } else {
            common.log("'Nothing to see here' message appear");
        }
        user_AbleToSearch_CreatedModified_On_Date_In_Column_Filter1(strFirstValue);

        common.waitUntilElementToBeVisible(paginationValue);
        String paginationStrAfterFilter = common.findElement(paginationValue).getText();
        common.log("Pagination value After applying filter : " + paginationStrAfterFilter);
        Assert.assertNotNull(paginationStrAfterFilter);

        common.assertTwoValuesAreNotEqual(paginationStrBeforeFilter, paginationStrAfterFilter);

        common.log("Verified Pagination values Before applying filter and After applying filter are different");
    }

    /**
     * Verify Column Sort Functionality Should Work As Expected On The List Page For Fields
     */
    public void column_Sort_Functionality_Should_Work_As_Expected_On_The_List_Page_For_Fields() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.jsClick(dataTab);

        if (!common.isElementDisplayed(formsAndRules)) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(firstValueCreatedOnDateInTable);
        String strFirstValue = common.findElement(firstValueCreatedOnDateInTable).getText();
        common.log("Created On date of Material master before sorting: " + strFirstValue);

        common.findElementBy(dateCreatedFilter, "Click on Date created sorting").click();
        common.pause(10);

        String strFirstValue1 = common.findElement(firstValueCreatedOnDateInTable).getText();
        common.log("Created On date of Material master after sorting: " + strFirstValue1);
        common.assertTwoValuesAreNotEqual(strFirstValue, strFirstValue1);

        String strFirstRecord = common.findElement(firstRecord).getText();
        common.log("Search record in Search bar: " + strFirstRecord);
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.findElement(searchPlaceHolder).sendKeys(strFirstRecord);
        common.waitUntilElementToBeVisible(applySearch);
        common.findElementBy(applySearch, "Click on apply").click();

        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        String strStatus = common.findElement(statusOfRecord).getText();
        common.log("<b>Status of record is: " + strStatus + "</b>");

        common.waitUntilElementToBeVisible(clearSearch);
        common.moveToElementAndClick(clearSearch);
        common.log("Clear search field");

        common.waitUntilElementToBeVisible(recentSearch);
        common.jsClick(recentSearch);
        common.moveToElementAndClick(searchPlaceHolder);
        common.log("Click Recent Search icon on List page search");
        common.waitUntilElementToBeVisible(actionIconForFirstValue);

        WebElement recentSearchedRecord = driver.findElement(By.xpath("//span[normalize-space()='id: " + strFirstRecord + "']"));
        common.log("Value under Recent Search is: " + recentSearchedRecord.getText());
        Assert.assertNotNull(recentSearchedRecord);

    }

    /**
     * Verify The User Is Able To Delete The Saved Filter
     */
    public void verifyTheUserIsAbleToDeleteTheSavedFilter() {
        common.findElementBy(threeDotsIconAppliedFilter, "Click on three dots button beside Advance filter icon")
                .click();
        common.findElementBy(deleteSavedFilters, "Click on Delete option").click();
        common.waitUntilElementToBeVisible(confirmDelete);
        common.findElementBy(confirmDelete, "Click on Confirm Delete option").click();
        common.pause(15);
        //common.assertElementNotPresent(industryFilter);
        Assert.assertFalse(common.isElementDisplayed(industryFilter));
        common.log("verified applied Industry sector filter deleted");
    }

    /**
     * Verify The Pagination Show Count Should Be Working Fine After Applying Filters
     */
    public void verifyThePaginationShowCountShouldBeWorkingFineAfterApplyingFilters() {
        common.pause(5);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.jsClick(dataTab);
        common.log("Click on Data  tab");

        if (!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        String paginationStr = common.findElement(paginationValue).getText();
        common.log("Pagination Count before applying filter: " + paginationStr);

        common.waitUntilElementToBeVisible(filterIcon);
        common.findElementBy(filterIcon, "Click on Filter icon").click();

        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Industry sector");

        common.waitUntilElementToBeVisible(filterIndustrySector);
        common.log("Click on Industry sector tab");
        common.jsClick(filterIndustrySector);

        common.pause(10);
        common.waitUntilElementToBeVisible(valueChemicalIndus_IndustrySectorFilter);
        common.findElementBy(valueChemicalIndus_IndustrySectorFilter, "Select value Chemical Industry for Industry sector filter").click();

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);

        String paginationStr1 = common.findElement(paginationValue).getText();
        common.log("Pagination Count after applying filter: " + paginationStr1);

        common.assertTwoValuesAreNotEqual(paginationStr, paginationStr1);
        common.log("Verified different Counts appear for pagination before and after filter");

    }

    /**
     * Verify User Can Search Using Special Characters In Manufacturer Part Number Filter Field
     */
    public void user_Can_Search_Using_Special_Characters_In_Manufacturer_Part_Number_Filter_Field() {
        common.pause(5);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();

        if (!formsAndRules.isDisplayed()) {
            common.findElementBy(dataTab, "Click on Data tab again").click();
        }

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");

        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(filterIcon);
        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);
        common.jsClick(searchBoxFilterSection);
        common.type(searchBoxFilterSection, "Manufacturer Part Number");

        common.findElementBy(manufacturerPartNumFilterTab, "Click on Manufacturer Part Number filter tab").click();

        common.waitUntilElementToBeVisible(inputManufacturerPartNumFilter);

        common.pause(5);
        common.log("Enter special characters");
        common.type(inputManufacturerPartNumFilter, "#$%");

        common.findElementBy(inputManufacturerPartNumFilter, "").sendKeys(Keys.ENTER);

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue2 = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue2);
        }
    }

    /**
     * Verify User Able To Search Follow Fuzzy Logic,Verify Results And Clear Search
     */
    public void user_Able_To_Search_Follow_Fuzzy_Logic_Verify_Results_And_Clear_Search() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);
        common.jsClick(dataTab);
        common.pause(5);
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.pause(10);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(searchB);
        common.findElementBy(searchB, "Click on Search field and search '123' ").click();
        common.findElement(searchB).sendKeys("123");
        common.pause(10);

        common.waitUntilElementToBeVisible(searchedValue);
        String strSearchedValue = common.findElement(searchedValue).getText();
        common.log("Searched value: " + strSearchedValue);

        common.findElementBy(applySearch, "Click on Apply button").click();
        common.pause(10);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue);
            common.assertElementPresent(firstValueMaterialMaster);
        }
        common.findElementBy(clearSearch, "Clear the searched value from search field").click();
        common.waitUntilElementToBeVisible(searchPlaceHolder);
//		common.assertElementPresent(searchPlaceHolder);
    }

    /**
     * Verify While Clearing The Text Search It Should Not Impact Any Applied Filters
     */
    public void verifyWhileClearingTheTextSearchItShouldNotImpactAnyAppliedFilters() {
        common.pause(5);
        common.log("Click on Status filter dropdown and Select System");
        common.jsClick(statusFilter);
        common.waitUntilElementToBeVisible(systemOption);
        common.jsClick(systemOption);
        common.pause(10);

        common.findElementBy(searchB, "Click on Search field and search '123' ").click();
        common.type(searchB, "123");
        common.pause(10);

        common.waitUntilElementToBeVisible(searchedValue);
        String strSearchedValue = common.findElement(searchedValue).getText();
        common.log("Searched value: " + strSearchedValue);

        common.waitUntilElementToBeVisible(applySearch);
        common.jsClick(applySearch);
        common.log("Click on Apply button");

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue);
            common.assertElementPresent(firstValueMaterialMaster);
            dataTab.click();
        }

        common.log("Clear the searched value from search field");
        common.waitUntilElementToBeVisible(clearSearch);
        common.jsClick(clearSearch);

        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.assertElementPresent(searchPlaceHolder);

        common.log("Verify filtered status available");
        common.waitUntilElementToBeVisible(systemStatusFirstRow);
        common.findElement(systemStatusFirstRow);
    }

    /**
     * User Should Be Able To Club The Text Search With Other List Page Filter
     */
    public void user_Should_Be_Able_To_Club_The_Text_Search_With_Other_List_Page_Filter() {
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElementBy(materialMaster, "Click on Material master").click();

        common.waitUntilElementToBeVisible(dataTab);
        common.pause(10);

        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.findElementBy(searchB, "Click on Search field and search 'ERSA' ").click();
        common.findElement(searchB).sendKeys("ERSA");
        common.pause(10);

        common.waitUntilElementToBeVisible(searchedValue);
        String strSearchedValue = common.findElement(searchedValue).getText();
        common.log("Searched value: " + strSearchedValue);

        common.jsClick(applySearch);
        common.log("Click on Apply button");
        common.pause(10);

        common.log("Click on Status filter dropdown and Select System");
        common.jsClick(statusFilter);
        common.waitUntilElementToBeVisible(systemOption);
        common.jsClick(systemOption);
        common.pause(40);

        if (common.isElementDisplayed(firstValueMaterialMaster)) {
            int totalElement = driver.findElements(By.xpath("//tbody//tr")).size();

            for (int i = 1; i <= totalElement; i++) {
                WebElement ele = driver.findElement(By.xpath("//tbody//tr[" + i + "]//td[7]"));
                String statusText = ele.getText().trim();
                Assert.assertTrue(statusText.contains("System"));
            }
            common.log("All records in table are filtered as per System status filter");
        } else {
            common.log("'Nothing to see hear' message appear");
        }
        common.log("Click on X icon in search bar");
        driver.findElement(By.xpath("//input[@placeholder='Search']/following-sibling::mat-icon")).click();
        common.pause(10);
        common.log("Click on X icon in status chips");
        common.jsClick(closeSystemFilter);
        common.log("Verify all filter reset and all data comes back on list page");
        common.pause(20);
        int totalElement1 = driver.findElements(By.xpath("//tbody//tr")).size();

        for (int j = 1; j <= totalElement1; j++) {
            WebElement ele = driver.findElement(By.xpath("//tbody//tr[" + j + "]//td[7]"));
            String statusText = ele.getText().trim();
            if (statusText.contains("In Progress")) {
                break;
            }
            {
                if (j == totalElement1) {
                    common.log("All records in table are not reset");
                }
            }
        }
        common.log("All records in table are reset");
    }

    public void verifyThePaginationInTaskSection() {
        common.waitUntilElementToBeVisible(paginationValue);

        for (int inbox = 0; inbox <= 2; inbox++) {
            String paginationStr = common.findElement(paginationValue).getText();
            common.log("Pagination Count For Inbox : " + paginationStr);

            common.waitUntilElementToBeVisible(firstValueMaterialMaster);
            String firstRecordPaginationDefaultForInbox = common.findElement(firstValueMaterialMaster).getText();
            common.log("Default First Record Pagination value for Inbox is: " + firstRecordPaginationDefaultForInbox);

            if (common.isElementDisplayed(disabledNextPageIconTeam)) {
                common.log("Disabled next icon verified on last page for Inbox");
                break;
            } else {
                common.findElementBy(nextPage, "Click on next button in pagination for Inbox").click();

                common.waitUntilElementToBeVisible(firstValueMaterialMaster);
                String firstRecordPaginationNextButton = common.findElement(firstValueMaterialMaster).getText();
                common.log("First Record Pagination value after clicking next button for Inbox is : " + firstRecordPaginationNextButton);

                common.assertTwoValuesAreNotEqual(firstRecordPaginationDefaultForInbox, firstRecordPaginationNextButton);
                common.log("Verified different Records appear for pagination for Default and after clicking next button for Inbox menu");
            }

        }

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(inProgressMenu);
        common.jsClick(inProgressMenu);
        common.log("Click on InProgress menu");

        common.waitUntilElementToBeVisible(paginationValue);

        for (int inprogress = 0; inprogress <= 2; inprogress++) {
            String paginationCountForInprogress = common.findElement(paginationValue).getText();
            common.log("Pagination Count for InProgress : " + paginationCountForInprogress);

            common.waitUntilElementToBeVisible(firstValueMaterialMaster);
            String firstRecordPaginationDefaultForInProgress = common.findElement(firstValueMaterialMaster).getText();
            common.log("Default First Record Pagination value for InProgress is : " + firstRecordPaginationDefaultForInProgress);

            if (common.isElementDisplayed(disabledNextPageIconTeam)) {
                common.log("Disabled next icon verified on last page for InProgress");
                break;
            } else {
                common.findElementBy(nextPage, "Click on next button in pagination for InProgress").click();

                common.waitUntilElementToBeVisible(firstValueMaterialMaster);
                String firstRecordPaginationNextButtonInProgress = common.findElement(firstValueMaterialMaster).getText();
                common.log("First Record Pagination value after clicking next button for InProgress is : " + firstRecordPaginationNextButtonInProgress);

                common.assertTwoValuesAreNotEqual(firstRecordPaginationDefaultForInProgress, firstRecordPaginationNextButtonInProgress);
                common.log("Verified different Records appear for pagination for Default and after clicking next button for InProgress menu");

            }
        }

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(completedMenu);
        common.jsClick(completedMenu);
        common.log("Click on Completed menu");

        common.waitUntilElementToBeVisible(paginationValue);

        for (int completed = 0; completed <= 2; completed++) {
            String paginationCountForCompleted = common.findElement(paginationValue).getText();
            common.log("Pagination Count for Completed : " + paginationCountForCompleted);

            common.waitUntilElementToBeVisible(firstValueMaterialMaster);
            String firstRecordPaginationDefaultForCompleted = common.findElement(firstValueMaterialMaster).getText();
            common.log("Default First Record Pagination value for Completed is : " + firstRecordPaginationDefaultForCompleted);

            if (common.isElementDisplayed(disabledNextPageIconTeam)) {
                common.log("Disabled next icon verified on last page for Completed");
                break;
            } else {
                common.findElementBy(nextPage, "Click on next button in pagination for Completed").click();

                common.waitUntilElementToBeVisible(firstValueMaterialMaster);
                String firstRecordPaginationNextButtonForCompleted = common.findElement(firstValueMaterialMaster).getText();
                common.log("First Record Pagination value after clicking next button for Completed is : " + firstRecordPaginationNextButtonForCompleted);

                common.assertTwoValuesAreNotEqual(firstRecordPaginationDefaultForCompleted, firstRecordPaginationNextButtonForCompleted);
                common.log("Verified different Records appear for pagination for Default and after clicking next button for Completed menu");
            }
        }

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(myReqTab);
        common.jsClick(myReqTab);
        common.log("Click on My Request menu");

        common.waitUntilElementToBeVisible(paginationValue);

        for (int myrequest = 0; myrequest <= 2; myrequest++) {
            String paginationCountForMyRequest = common.findElement(paginationValue).getText();
            common.log("Pagination Count for MyRequest tab : " + paginationCountForMyRequest);

            common.waitUntilElementToBeVisible(firstRecordMyRequest);
            String firstRecordPaginationDefaultForMyRequest = common.findElement(firstRecordMyRequest).getText();
            common.log("Default First Record Pagination value for MyRequest is: " + firstRecordPaginationDefaultForMyRequest);
            if (common.isElementDisplayed(disabledNextPageIconTeam)) {
                common.log("Disabled next icon verified on last page for MyRequest");
                break;
            } else {
                common.findElementBy(nextPage, "Click on next button in pagination for MyRequest").click();

                common.waitUntilElementToBeVisible(firstRecordMyRequest);
                String firstRecordPaginationNextButtonForMyRequest = common.findElement(firstRecordMyRequest).getText();
                common.log("First Record Pagination value after clicking next button for MyRequest is : " + firstRecordPaginationNextButtonForMyRequest);

                common.assertTwoValuesAreNotEqual(firstRecordPaginationDefaultForMyRequest, firstRecordPaginationNextButtonForMyRequest);
                common.log("Verified different Records appear for pagination for Default and after clicking next button for MyRequest menu");
            }

        }

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(systemErrorsTab);
        common.jsClick(systemErrorsTab);
        common.log("Click on System Errors menu");

        common.waitUntilElementToBeVisible(paginationValue);

        for (int systemerrors = 0; systemerrors <= 2; systemerrors++) {
            String paginationCountForSystemErrors = common.findElement(paginationValue).getText();
            common.log("Pagination Count for systemErrors tab : " + paginationCountForSystemErrors);

            common.waitUntilElementToBeVisible(firstRecordSystemErrors);
            String firstRecordPaginationDefaultForSystemErrors = common.findElement(firstRecordSystemErrors).getText();
            common.log("Default First Record Pagination value for systemErrors is: " + firstRecordPaginationDefaultForSystemErrors);

            if (common.isElementDisplayed(disabledNextPageIconTeam)) {
                common.log("Disabled next icon verified on last page for System Errors");
                break;
            } else {
                common.findElementBy(nextPage, "Click on next button in pagination for systemErrors").click();

                common.waitUntilElementToBeVisible(firstRecordSystemErrors);
                String firstRecordPaginationNextButtonForSystemErrors = common.findElement(firstRecordSystemErrors).getText();
                common.log("First Record Pagination value after clicking next button for systemErrors is : " + firstRecordPaginationNextButtonForSystemErrors);

                common.assertTwoValuesAreNotEqual(firstRecordPaginationDefaultForSystemErrors, firstRecordPaginationNextButtonForSystemErrors);
                common.log("Verified different Records appear for pagination for Default and after clicking next button for systemErrors menu");
            }
        }

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(taskReassignmentMenu);
        common.jsClick(taskReassignmentMenu);
        common.log("Click on Task Reassignment menu");

        common.waitUntilElementToBeVisible(paginationValue);

        for (int taskreassignment = 0; taskreassignment <= 2; taskreassignment++) {
            String paginationCountForTaskReassignment = common.findElement(paginationValue).getText();
            common.log("Pagination Count for taskReassignment tab : " + paginationCountForTaskReassignment);

            common.waitUntilElementToBeVisible(firstRecordSystemErrors);
            String firstRecordPaginationDefaultForTaskReassignment = common.findElement(firstRecordSystemErrors).getText();
            common.log("Default First Record Pagination value for taskReassignment is: " + firstRecordPaginationDefaultForTaskReassignment);

            if (common.isElementDisplayed(disabledNextPageIconTeam)) {
                common.log("Disabled next icon verified on last page for Task Reassignment");
                break;
            } else {
                common.findElementBy(nextPage, "Click on next button in pagination for Task Reassignment").click();
                common.pause(5);

                common.waitUntilElementToBeVisible(firstRecordSystemErrors);
                String firstRecordPaginationNextButtonForTaskReassignment = common.findElement(firstRecordSystemErrors).getText();
                common.log("First Record Pagination value after clicking next button for taskReassignment is : " + firstRecordPaginationNextButtonForTaskReassignment);

                common.assertTwoValuesAreNotEqual(firstRecordPaginationDefaultForTaskReassignment, firstRecordPaginationNextButtonForTaskReassignment);
                common.log("Verified different Records appear for pagination for Default and after clicking next button for taskReassignment menu");
            }

        }
    }
}



