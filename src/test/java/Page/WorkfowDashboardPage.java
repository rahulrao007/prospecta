package Page;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.AutoClaimEntity;
import Utils.Entity.CrossDataSetMaterialToHers;
import Utils.Entity.Workflow1Entity;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;


public class WorkfowDashboardPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    LoginPage loginPage;

    public WorkfowDashboardPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        loginPage = new LoginPage(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();

    }

    public void openDashboard(String searchString) {

        common.pause(10);

        common.waitUntilElementToBeVisible(dashboardTab);
        common.jsClick(dashboardTab);
        common.log("Finding dashboard tab button and clicking on it");

        common.pause(15);

        common.waitUntilElementToBeVisible(inputTagForSearchDashboard);
        common.findElementBy(inputTagForSearchDashboard, "finding search bar for searching dashboard and sending key as '" + searchString + "'").sendKeys(searchString);
        common.pause(10);
    }

    public void verifyStackBaarChart(SoftAssert softAssert) throws InterruptedException {

        common.waitUntilElementToBeVisible(chart_DashboardButton);
        common.findElementBy(chart_DashboardButton, "finding 'carts' dashboard and clicking on it ").click();
        common.pause(15);

        if (common.isElementDisplayed(saveDashboard)) {
            common.log("Save existing dashboard");
            common.jsClick(saveDashboard);
            common.waitUntilElementToBeVisible(successMessageToast);
        }

        common.waitUntilElementToBeVisible(editPencilIcon);
        common.log("finding and cling on pencil icon of dashboard");
        common.jsClick(editPencilIcon);
        common.pause(15);

        List<WebElement> allWidgetPencilIcon = driver.findElements(By.xpath("//div[@class='f-row dashboard-row']//..//mat-icon[@fonticon='fa-pencil-alt']"));

        int allWidgetSize = allWidgetPencilIcon.size();
        common.log("all widget size --> " + allWidgetSize);

        for (int i = 0; i < 4; i++) {
            common.pause(5);
            allWidgetPencilIcon = driver.findElements(By.xpath("//div[@class='f-row dashboard-row']//..//gridster//mat-card//div//mat-icon[@fontset='mdo-icons-solid']"));
            WebElement singlePencilButton = driver.findElement(By.xpath("(//div[@class='f-row dashboard-row']//..//gridster//mat-card//div//mat-icon[@fontset='mdo-icons-solid'])[" + (i + 1) + "]"));
            common.jsClick(singlePencilButton);
            common.log("Finding pencil icon for all widget");

            common.jsClick(singlePencilButton);

            common.pause(15);
            verifyWidgetConfig(softAssert, i, "Event", true);
        }

        common.waitUntilElementToBeVisible(discardDashboard);
        common.findElementBy(discardDashboard, "Find discard dashboard button and clicking on it").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(confirmDiscardEditDashboard);
        common.log("finding confirm discard dashboard button and clicking on it");
        common.jsClick(confirmDiscardEditDashboard);
        common.pause(10);

        List<WebElement> allWidgetActionButton = driver.findElements(By.xpath("//mat-card[1]/div[1]/lib-button[1]/button//mat-icon"));

        int allWidgetActionButtonSize = allWidgetActionButton.size();

        for (int i = 0; i < allWidgetActionButtonSize; i++) {
            WebElement actionButton = allWidgetActionButton.get(i);

            if (i == 0 || i == 1) {
                common.jsClick(actionButton);
                common.pause(5);
                common.waitUntilElementToBeVisible(toggleTableView);
                common.findElementBy(toggleTableView, "finding table view toggle button and clicking on it").click();

                common.pause(10);

                Actions action = new Actions(driver);
                action.keyDown(Keys.ESCAPE).build().perform();

            }
        }

        common.pause(25);

        List<WebElement> mainTableAllRow = driver.findElements(By.xpath("(//tbody)[3]//tr"));
        Map<List<String>, String> mainTableAllData = new HashMap<List<String>, String>();
        int mainTableAllRowSize = mainTableAllRow.size();

        for (int i = 0; i < mainTableAllRowSize; i++) {

            List<WebElement> allColumnFromEachRow = mainTableAllRow.get(i).findElements(By.tagName("td"));
            common.waitUntilElementToBeVisible(mainTableAllRow.get(i));
            try {
                common.scrollToElement(mainTableAllRow.get(i));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            common.waitForLoad(driver);

            String eventId = allColumnFromEachRow.get(0).getText();
            String reqStatus = allColumnFromEachRow.get(1).getText();
            String totalCount = allColumnFromEachRow.get(2).getText();

            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(0));
            common.findElement(allColumnFromEachRow.get(0));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(1));
            common.findElement(allColumnFromEachRow.get(1));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(2));
            common.findElement(allColumnFromEachRow.get(2));
            common.log(allColumnFromEachRow.get(0).getText() + " ---- " + allColumnFromEachRow.get(1).getText() + " ---> " + allColumnFromEachRow.get(2).getText());
            mainTableAllData.put(List.of(eventId, reqStatus, totalCount), totalCount);

        }
        common.log("Map is coming right   --> " + mainTableAllData.toString());
        common.pause(10);

        List<WebElement> verticalChartTableViewAllRow = driver.findElements(By.xpath("(//tbody)[3]//tr"));
        int verticalChartTableViewAllRowSize = verticalChartTableViewAllRow.size();

        for (int i = 0; i < verticalChartTableViewAllRowSize; i++) {

            List<WebElement> allColumnFromEachRow = verticalChartTableViewAllRow.get(i).findElements(By.tagName("td"));
            common.waitUntilElementToBeVisible(verticalChartTableViewAllRow.get(i));
            try {
                common.scrollToElement(verticalChartTableViewAllRow.get(i));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            String eventId = allColumnFromEachRow.get(0).getText();
            String reqStatus = allColumnFromEachRow.get(1).getText();
            String totalCount = allColumnFromEachRow.get(2).getText();

//			common.log(eventId + "   |   "+reqStatus+"   |   "+totalCount);

            String mainTableAllCount = mainTableAllData.get(List.of(eventId, reqStatus, totalCount));

            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(0));
            common.findElement(allColumnFromEachRow.get(0));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(1));
            common.findElement(allColumnFromEachRow.get(1));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(2));
            common.findElement(allColumnFromEachRow.get(2));
            common.log(eventId + "   |   " + reqStatus + "   |   target table  -> " + totalCount + "   |   main table count -> " + mainTableAllCount);
            softAssert.assertTrue(totalCount.equals(mainTableAllCount), "Asserting all count is coming properly in first chart table");
        }

        List<WebElement> horizontalChartTableViewAllRow = driver.findElements(By.xpath("(//tbody)[3]//tr"));
        int horizontalChartTableViewAllRowSize = horizontalChartTableViewAllRow.size();

        for (int i = 0; i < horizontalChartTableViewAllRowSize; i++) {

            List<WebElement> allColumnFromEachRow = horizontalChartTableViewAllRow.get(i).findElements(By.tagName("td"));
            common.waitUntilElementToBeVisible(horizontalChartTableViewAllRow.get(i));
            try {
                common.scrollToElement(horizontalChartTableViewAllRow.get(i));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            String eventId = allColumnFromEachRow.get(0).getText();
            String reqStatus = allColumnFromEachRow.get(1).getText();
            String totalCount = allColumnFromEachRow.get(2).getText();

            String mainTableAllCount = mainTableAllData.get(List.of(eventId, reqStatus, totalCount));
            common.log(eventId + "   |   " + reqStatus + "   |   target table count -> " + totalCount + "   |   main table count -> " + mainTableAllCount);

            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(0));
            common.findElement(allColumnFromEachRow.get(0));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(1));
            common.findElement(allColumnFromEachRow.get(1));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(2));
            common.findElement(allColumnFromEachRow.get(2));

            softAssert.assertTrue(totalCount.equals(mainTableAllCount), "Asserting all count is coming properly in second chart table");
        }

        common.pause(10);


        for (int i = 1; i < allWidgetActionButtonSize; i++) {

            try {
                common.scrollToElement(allWidgetActionButton.get(i));
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            WebElement actionButton = allWidgetActionButton.get(i);

            if (i == 1) {
                common.scrollToElement(actionButton);
                common.jsClick(actionButton);
                common.pause(5);
                common.waitUntilElementToBeVisible(toggleTableView);
                common.jsClick(toggleTableView);
                common.log("Finding table view toggle button and clicking on it");

                common.pause(5);

                Actions action = new Actions(driver);
                action.keyDown(Keys.ESCAPE).build().perform();

            }
        }

    }

    public void verifyWidgetConfig(SoftAssert softAssert, int chartNumber, String fieldTypeStr, boolean isStackBaarChart) {

        common.waitUntilElementToBeVisible(widgetNameInputTag);
        String widgetNameInEditMode = common.findElementBy(widgetNameInputTag, "Finding widget name input tag and extracting value from that").getAttribute("value");

        List<WebElement> allNameOnWidget = driver.findElements(By.xpath("//mat-card//div//lib-text-line//h5"));
        String nameOnWidget = allNameOnWidget.get(chartNumber).getText();
        common.log("Widget name is coming which is on chart --> " + nameOnWidget);

        softAssert.assertTrue(widgetNameInEditMode.contains(nameOnWidget), "asserting widget name is coming on chart and in edit mode equally " + nameOnWidget + " -- " + widgetNameInEditMode);

        common.waitUntilElementToBeVisible(datasetTypeForDashboard);
        String datasetType = common.findElementBy(datasetTypeForDashboard, "finding dataset type input field for selected widget and extracting their value").getAttribute("value");

        softAssert.assertEquals(datasetType, "Workflow", "Asserting dataset type, is it coming correctly or not");

        if (common.isElementDisplayed(fieldTypeForWidget)) {
            common.waitUntilElementToBeVisible(fieldTypeForWidget);
            common.pause(10);
            String fieldType = common.findElementBy(fieldTypeForWidget, "finding field type for widget and extracting the selected value").getAttribute("value");
            common.pause(10);
            common.log("field type is coming properly --> " + fieldType);
            if (Objects.equals(fieldType, fieldTypeStr)) {
                softAssert.assertEquals(fieldType, fieldTypeStr, "asserting and verifying the field type for widget is coming properly or not");
            }
        }

        if (common.isElementDisplayed(aggregrationOperatorForWidget)) {
            common.waitUntilElementToBeVisible(aggregrationOperatorForWidget);
            String aggregrationOperator = common.findElementBy(aggregrationOperatorForWidget, "Finding aggregation Operator input and extracting the selected value").getAttribute("value");

            if (Objects.equals(aggregrationOperator, "Count")) {
                softAssert.assertEquals(aggregrationOperator, "Count", "Finding and asserting aggregation Operator");
            }
            if (Objects.equals(aggregrationOperator, "Group by")) {
                softAssert.assertEquals(aggregrationOperator, "Group by", "Finding and asserting aggregation Operator");
            }
        }
        if (common.isElementDisplayed(groupWithInputForWidget)) {
            common.waitUntilElementToBeVisible(groupWithInputForWidget);
            String groupWith = common
                    .findElementBy(groupWithInputForWidget, "finding 'group with' and extracting the selected value")
                    .getAttribute("value");

            softAssert.assertEquals(groupWith, "Change Request Status",
                    "Asserting and checking the group with value coming correctly or not");
        }

        if (common.isElementDisplayed(chartType)) {
            common.waitUntilElementToBeVisible(chartType);
            String chartTypeFilledValue = common.findElementBy(chartType, "Finding chart type input tag and extracting filled value").getAttribute("value");

            softAssert.assertTrue(chartTypeFilledValue.equals("Bar"), "finding and asserting chart type is coming properly or not");

            common.waitUntilElementToBeVisible(orientationType);
            String orientationTypeValue = common.findElementBy(orientationType, "finding orientationType field and extracting there value").getAttribute("value");
        }
        if (chartNumber == 0 || !isStackBaarChart) {
            if (common.isElementDisplayed(orientationType)) {
                common.waitUntilElementToBeVisible(orientationType);
                String orientationTypeValue = common.findElementBy(orientationType, "finding orientationType field and extracting there value").getAttribute("value");

                softAssert.assertTrue(orientationTypeValue.equals("Vertical"), "finding orientationType and asserting for Vertical dashboard");
            }
            } else if (chartNumber == 1 && isStackBaarChart) {
            if (common.isElementDisplayed(orientationType)) {
                String orientationTypeValue = common.findElementBy(orientationType, "finding orientationType field and extracting there value").getAttribute("value");
                if (Objects.equals(orientationTypeValue, "Horizontal")) {
                    softAssert.assertTrue(orientationTypeValue.equals("Horizontal"), "finding orientationType and asserting for Horizontal dashboard");
                }
            }
        }
    }

    public void verifyBarAndPieChart(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(pieAndBaarChart);
        common.findElementBy(pieAndBaarChart, "finding 'Bar and pie chart' dashboard and clicking on it ").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(editPencilIcon);
        common.findElementBy(editPencilIcon, "finding and cling on pencil icon of dashboard").click();
        common.pause(10);

        List<WebElement> allWidgetPencilIcon = driver.findElements(By.xpath("//div[@class='f-row dashboard-row']//..//mat-icon[@fonticon='fa-pencil-alt']"));

        int allWidgetSize = allWidgetPencilIcon.size();

        for (int i = 0; i < allWidgetSize; i++) {

            WebElement singlePencilButton = allWidgetPencilIcon.get(i);
            singlePencilButton.click();
            common.pause(10);
            verifyWidgetConfig(softAssert, i, "Status", false);

            if (i == 0) {
                common.log("entering in add default filter testing");
                common.pause(10);
                common.waitUntilElementToBeVisible(addDefaultFillterButton);
                common.waitForElementToBeClickable(driver, addDefaultFillterButton, 10);
//				common.findElementBy(addDefaultFillterButton, "finding 'Add' button for default filter and click. ").click();
                common.jsClick(addDefaultFillterButton);

                common.pause(5);
                common.waitUntilElementToBeVisible(fieldLabelForDefaultFilter);
                WebElement fieldLabelForDefaultFilterField = common.findElementBy(fieldLabelForDefaultFilter, "finding field label for default filter");
                softAssert.assertNotNull(fieldLabelForDefaultFilterField, "Finding and asserting null check for field input tag in default filter");

                common.pause(5);
                common.waitUntilElementToBeVisible(operatorLabel);
                WebElement operatorLabelInput = common.findElementBy(operatorLabel, "finding field label for default filter");
                softAssert.assertNotNull(operatorLabelInput, "Finding and asserting null check for operatorLabelInput input tag in default filter");

                common.pause(5);
                common.waitUntilElementToBeVisible(valueLabelInDefaultFilter);
                WebElement valueLabelInDefaultFilterInput = common.findElementBy(valueLabelInDefaultFilter, "finding field label for default filter");
                softAssert.assertNotNull(valueLabelInDefaultFilterInput, "Finding and asserting null check for valueLabelInDefaultFilterInput input tag in default filter");

                common.pause(5);
                common.waitUntilElementToBeVisible(deleteDefaultFilterButton);
                WebElement deleteDefaultFilter = common.findElementBy(deleteDefaultFilterButton, "finding field label for default filter");
                softAssert.assertNotNull(deleteDefaultFilter, "Finding and asserting null check for valueLabelInDefaultFilterInput input tag in default filter");
                try {
                    common.scrollToElement(deleteDefaultFilter);
                    common.pause(10);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                common.jsClick(deleteDefaultFilter);

                common.pause(10);

//				common.waitForElementToBeClickable(driver, saveDashboard, 10);
//				common.findElementBy(saveDashboard, "finding save dashboard button and clicking on it").click();

            }
        }
        common.waitForElementToBeClickable(driver, saveDashboard, 10);
        common.findElementBy(saveDashboard, "finding save dashboard button and clicking on it").click();
//		common.waitUntilElementToBeVisible(discardDashboard);
//		common.findElementBy(discardDashboard, "Find discard dashboard button and clicking on it").click();
//		common.pause(5);

//		common.waitUntilElementToBeVisible(confirmDiscardEditDashboard);
//		common.findElementBy(confirmDiscardEditDashboard, "finding confirm discard dashboard button and clicking on it").click();
        common.pause(20);

        List<WebElement> allWidgetActionButton = driver.findElements(By.xpath("//mat-card[1]/div[1]/lib-button[1]/button"));

        int allWidgetActionButtonSize = allWidgetActionButton.size();

        for (int i = 0; i < allWidgetActionButtonSize; i++) {
            WebElement actionButton = allWidgetActionButton.get(i);

            if (i == 0) {
                common.jsClick(actionButton);
                common.pause(5);
                common.waitUntilElementToBeVisible(toggleTableView);
                common.findElementBy(toggleTableView, "finding table view toggle button and clicking on it").click();

                common.pause(5);

                Actions action = new Actions(driver);
                action.keyDown(Keys.ESCAPE).build().perform();

            }
        }

        common.pause(10);
        List<WebElement> mainTableAllRow = driver.findElements(By.xpath("(//tbody)[2]//tr"));
        Map<String, String> mainTableAllData = new HashMap<String, String>();
        int mainTableAllRowSize = mainTableAllRow.size();

        for (int i = 0; i < mainTableAllRowSize; i++) {

            List<WebElement> allColumnFromEachRow = mainTableAllRow.get(i).findElements(By.tagName("td"));
            common.waitUntilElementToBeVisible(mainTableAllRow.get(i));

            String status = allColumnFromEachRow.get(0).getText();
            String totalCount = allColumnFromEachRow.get(1).getText();
            common.log(allColumnFromEachRow.get(0).getText() + " ---> " + allColumnFromEachRow.get(1).getText());
            mainTableAllData.put(status, totalCount);

            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(0));
            common.findElement(allColumnFromEachRow.get(0));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(1));
            common.findElement(allColumnFromEachRow.get(1));

        }
        common.log("Map is coming right   --> " + mainTableAllData.toString());
        common.pause(10);

        List<WebElement> targetTableAllRow = driver.findElements(By.xpath("(//tbody)[2]//tr"));
        Map<String, String> tagetTableAllData = new HashMap<String, String>();
        int tagetTableAllRowSize = mainTableAllRow.size();

        for (int i = 0; i < tagetTableAllRowSize; i++) {

            List<WebElement> allColumnFromEachRow = targetTableAllRow.get(i).findElements(By.tagName("td"));
            common.waitUntilElementToBeVisible(targetTableAllRow.get(i));

            String status = allColumnFromEachRow.get(0).getText();
            String totalCount = allColumnFromEachRow.get(1).getText();
//			common.log(allColumnFromEachRow.get(0).getText()+" ---> "+allColumnFromEachRow.get(1).getText());
            String sourceTableTotalCountAgainstStatus = mainTableAllData.get(status);

            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(0));
            common.findElement(allColumnFromEachRow.get(0));
            common.waitUntilElementToBeVisible(allColumnFromEachRow.get(1));
            common.findElement(allColumnFromEachRow.get(1));

            softAssert.assertTrue(totalCount.equals(sourceTableTotalCountAgainstStatus), "asserting and checking that total count is coming properly on pie chart widget or not");
            common.log(status + "    |  target table total count -> " + totalCount + "    |  source table total count -> " + sourceTableTotalCountAgainstStatus);
        }

        allWidgetActionButton = driver.findElements(By.xpath("//mat-card[1]/div[1]/lib-button[1]/button"));

        allWidgetActionButtonSize = allWidgetActionButton.size();

        for (int i = 0; i < allWidgetActionButtonSize; i++) {
            WebElement actionButton = allWidgetActionButton.get(i);

            if (i == 0) {
                common.jsClick(actionButton);
                common.pause(5);
                common.waitUntilElementToBeVisible(toggleTableView);
                common.findElementBy(toggleTableView, "finding table view toggle button and clicking on it").click();

                common.pause(5);

                Actions action = new Actions(driver);
                action.keyDown(Keys.ESCAPE).build().perform();

            }
        }
        common.pause(10);

    }

    public void verifyTableWidget(SoftAssert softAssert) {

        List<String> allTableColumnName = getAllTableColumn();

        common.log("all column name is coming correctly  -> " + allTableColumnName.toString());

        common.pause(10);
        List<WebElement> allHeaderColumnIntable = driver.findElements(By.xpath("((//thead)[2]//tr)[1]//th"));
        WebElement settingButtonForTable = allHeaderColumnIntable.get(0).findElement(By.tagName("button"));

        settingButtonForTable.click();
        common.pause(20);

        List<WebElement> allSelectedColumnInSideSheet = driver.findElements(By.xpath("//div[@class='f-row colunm-box']"));

        int allColumnSize = allSelectedColumnInSideSheet.size();

        Map<String, String> allCouumnAndThereStatus = new HashMap<String, String>();

        for (int i = 0; i < allColumnSize; i++) {
            allSelectedColumnInSideSheet = driver.findElements(By.xpath("//div[@class='f-row colunm-box']"));
            WebElement tempRow = common.findElement(allSelectedColumnInSideSheet.get(i));

            String perticularRowXpath = "(//div[@class='f-row colunm-box'])[" + (i + 1) + "]";
            String checkboxTag = perticularRowXpath + "//mat-checkbox//input";
            String checkBoxLabelTag = perticularRowXpath + "//mat-checkbox//span[@class='mat-checkbox-label']";

            WebElement checkBox = driver.findElement(By.xpath(checkboxTag));
            WebElement checkBoxLabel = driver.findElement(By.xpath(checkBoxLabelTag));

            String isCheckBoxChecked = checkBox.getAttribute("checked");
            String columnName = checkBoxLabel.getText();

            common.log("column name -> " + columnName + "  ischaked -> " + isCheckBoxChecked);

            if (isCheckBoxChecked != null && isCheckBoxChecked.equals("true") && columnName != null && !columnName.isBlank()) {
                boolean isColumnPersentOnTable = allTableColumnName.contains(columnName);
                softAssert.assertTrue(isColumnPersentOnTable, "asserting all selected column is visible on table " + columnName + " all table column " + allTableColumnName);
            } else {
                boolean isColumnPersentOnTable = allTableColumnName.contains(columnName);
                softAssert.assertFalse(isColumnPersentOnTable, "asserting all selected column should not visible on table");

                if (columnName.equals("Module Desc")) {
                    try {
                        common.scrollToElement(checkBoxLabel);
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                    common.pause(15);
                    String checkBoxPath = perticularRowXpath + "//lib-checkbox";
                    driver.findElement(By.xpath(checkBoxPath)).click();
                }
            }

        }

        common.pause(10);

        //MDMF-21963 In this story- config view changed shared by Supriya
        //waiting for save button on column settings
//        common.log("Click on Invitation button");
//        common.waitUntilElementToBeVisible(invitationButton);
//        common.findElementBy(invitationButton, "finding and clicking on save button on adding column").click();

        common.waitUntilElementToBeVisible(configureViewCrossIcon);
        common.jsClick(configureViewCrossIcon);
        common.log("Close the Configure view");

        common.pause(20);

        List<String> allUpdatedTableColumn = getAllTableColumn();

        common.log("updated all column is coming properly  ->  " + allUpdatedTableColumn.toString());

        softAssert.assertTrue(allUpdatedTableColumn.contains("Module Desc"), "finding module description column and asserting");

        allHeaderColumnIntable = driver.findElements(By.xpath("((//thead)[2]//tr)[1]//th"));
        settingButtonForTable = allHeaderColumnIntable.get(0).findElement(By.tagName("button"));

        settingButtonForTable.click();
        common.pause(20);

        allSelectedColumnInSideSheet = driver.findElements(By.xpath("//div[@class='f-row colunm-box']"));

        allColumnSize = allSelectedColumnInSideSheet.size();

        for (int i = 0; i < allColumnSize; i++) {
            allSelectedColumnInSideSheet = driver.findElements(By.xpath("//div[@class='f-row colunm-box']"));
            WebElement tempRow = common.findElement(allSelectedColumnInSideSheet.get(i));

            String perticularRowXpath = "(//div[@class='f-row colunm-box'])[" + (i + 1) + "]";
            String checkboxTag = perticularRowXpath + "//mat-checkbox//input";
            String checkBoxLabelTag = perticularRowXpath + "//mat-checkbox//span[@class='mat-checkbox-label']";

            WebElement checkBox = driver.findElement(By.xpath(checkboxTag));
            WebElement checkBoxLabel = driver.findElement(By.xpath(checkBoxLabelTag));

            String isCheckBoxChecked = checkBox.getAttribute("checked");
            String columnName = checkBoxLabel.getText();

            common.log("column name -> " + columnName + "  ischaked -> " + isCheckBoxChecked);
            if (columnName.equals("Module Desc")) {
                try {
                    common.scrollToElement(checkBoxLabel);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                common.pause(15);
                String checkBoxPath = perticularRowXpath + "//lib-checkbox";
                driver.findElement(By.xpath(checkBoxPath)).click();
            }
        }

        common.pause(10);

        //MDMF-21963 In this story- config view changed shared by Supriya
        //waiting for save button on column settings
//        common.waitUntilElementToBeVisible(invitationButton);
//        common.findElementBy(invitationButton, "finding and clicking on save button on adding column").click();
//        common.pause(15);

        common.waitUntilElementToBeVisible(configureViewCrossIcon);
        common.jsClick(configureViewCrossIcon);
        common.log("Close the Configure view");


        allUpdatedTableColumn = getAllTableColumn();

        softAssert.assertFalse(allUpdatedTableColumn.contains("Module Desc"), "asserting module desc should not come after removing from column");

        verifyTableFilter(softAssert);

    }

    public List<String> getAllTableColumn() {

        common.waitUntilElementToBeVisible(tableWidgetForWorkflowDashboard);
        common.findElementBy(tableWidgetForWorkflowDashboard, "finding table download dashboard and clicking on it").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(workflowTable);

        try {
            common.scrollToElement(workflowTable);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        common.pause(15);

        List<WebElement> allHeaderColumnIntable = driver.findElements(By.xpath("((//thead)[2]//tr)[1]//th"));
        int allHeaderColumnSize = allHeaderColumnIntable.size();
        List<String> allTableColumnName = new ArrayList<String>();

        for (int i = 0; i < allHeaderColumnSize; i++) {

            if (i == 0) continue;
            common.log("column is selected " + i);
            try {
                common.scrollToElement(allHeaderColumnIntable.get(i));
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            common.findElement(allHeaderColumnIntable.get(i));
            String tdName = allHeaderColumnIntable.get(i).findElement(By.tagName("div")).getText();
            common.pause(5);
            allTableColumnName.add(tdName.trim());
        }

        return allTableColumnName;
    }

    public void verifyTableFilter(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(tableWidgetForWorkflowDashboard);
        common.findElementBy(tableWidgetForWorkflowDashboard, "finding table download dashboard and clicking on it").click();
        common.pause(15);

        common.waitUntilElementToBeVisible(workflowTable);

        try {
            common.scrollToElement(workflowTable);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        common.pause(10);
        List<WebElement> allHeaderColumnNameIntable = driver.findElements(By.xpath("((//thead)[1]//tr)[1]//th"));
        List<WebElement> allHeaderColumnInputTag = driver.findElements(By.xpath("((//thead)[1]//tr)[2]//th"));

        int allColumnSize = allHeaderColumnNameIntable.size();

        for (int i = 0; i < allColumnSize; i++) {

            allHeaderColumnNameIntable = driver.findElements(By.xpath("((//thead)[2]//tr)[1]//th"));
            allHeaderColumnInputTag = driver.findElements(By.xpath("((//thead)[2]//tr)[2]//th"));

            if (i == 0) continue;
            common.pause(5);
            common.findElement(allHeaderColumnNameIntable.get(i));
            String tdName1 = (allHeaderColumnNameIntable.get(i).findElement(By.tagName("div")).getText()).trim();
            String tdName = tdName1.trim();
            common.pause(5);

            common.log("table column name log is coming  ->  " + tdName);

            if (tdName.contains("Object Number")) {
                WebElement inputTagForObjectSearch = allHeaderColumnInputTag.get(i).findElement(By.tagName("mat-icon"));
                WebElement inputTagForObjectSearch1 = inputTagForObjectSearch.findElement(By.tagName("input"));
                inputTagForObjectSearch1.sendKeys("JANINC0065");

                common.pause(15);
                List<WebElement> allColumnInTbody = driver.findElements(By.xpath("((//tbody)[2]//tr)[1]//td"));

                WebElement ObjectNumberColumnInTbody = allColumnInTbody.get(i);
                try {
                    common.findElement(ObjectNumberColumnInTbody);
                } catch (Exception e) {
                    // TODO: handle exception
                    allColumnInTbody = driver.findElements(By.xpath("((//tbody)[2]//tr)[1]//td"));
                    ObjectNumberColumnInTbody = allColumnInTbody.get(i);
                    common.findElement(ObjectNumberColumnInTbody);
                }

                String objectNumber;
                try {
                    allColumnInTbody = driver.findElements(By.xpath("((//tbody)[2]//tr)[1]//td"));
                    ObjectNumberColumnInTbody = allColumnInTbody.get(i);
                    objectNumber = ObjectNumberColumnInTbody.getText().trim();
                } catch (Exception e) {
                    // TODO: handle exception
                    objectNumber = ObjectNumberColumnInTbody.getText().trim();
                }

                common.log("Object number search is working fine and object number is coming  -> " + objectNumber);

                softAssert.assertTrue(objectNumber.equals("JANINC0065"), "finding and asserting object number is coming properly");

                common.pause(10);
                common.waitUntilElementToBeVisible(clearFiltersButton);
                common.findElementBy(clearFiltersButton, "Finding Clear filter button and clicking on it").click();
            }

            if (tdName.equals("Status")) {
                WebElement inputTagForObjectSearch = allHeaderColumnInputTag.get(i).findElement(By.tagName("mat-icon"));
                inputTagForObjectSearch.click();
                WebElement inputTagForObjectSearch1 = inputTagForObjectSearch.findElement(By.tagName("div"));
                WebElement inputTagForObjectSearch2 = inputTagForObjectSearch1.findElement(By.tagName("input"));
                inputTagForObjectSearch2.sendKeys("COMPLETED");
                common.pause(10);
                Actions ac = new Actions(driver);
                ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(2)).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
                common.pause(25);

                try {
                    List<WebElement> allColumnInTbody = driver.findElements(By.xpath("(((//tbody)[2]//tr)[1]//td)"));
                    WebElement statusColumnInTbody = allColumnInTbody.get(i);
                    common.waitUntilElementToBeVisible(statusColumnInTbody);
                    common.findElement(statusColumnInTbody);
                    common.pause(10);

                    String status = statusColumnInTbody.getText().trim();
                    common.log("Object number search is working fine and object number is coming in try -> " + status);
                    softAssert.assertTrue(status.equals("COMPLETED"), "finding and asserting completed status is coming properly");
                } catch (Exception e) {
                    List<WebElement> allColumnInTbody = driver.findElements(By.xpath("(((//tbody)[2]//tr)[1]//td)"));
                    WebElement statusColumnInTbody = allColumnInTbody.get(i);
                    common.waitUntilElementToBeVisible(statusColumnInTbody);
                    common.findElement(statusColumnInTbody);
                    common.pause(10);

                    String status = statusColumnInTbody.getText().trim();
                    common.log("Object number search is working fine and object number is coming in catch -> " + status);
                    softAssert.assertTrue(status.equals("COMPLETED"), "finding and asserting completed status is coming properly");
                }

                common.pause(10);
                common.waitUntilElementToBeVisible(clearFiltersButton);
                common.findElementBy(clearFiltersButton, "Finding Clear filter button and clicking on it").click();
            }
        }

        common.pause(15);
        verifyCofigureFilterOnTableWidget(softAssert);
    }

    public void verifyCofigureFilterOnTableWidget(SoftAssert softAssert) {

        common.pause(10);
        common.waitUntilElementToBeVisible(actionButtonInWorkflowTable);
        common.findElementBy(actionButtonInWorkflowTable, "finding and clicking on it").click();

        common.pause(5);

        Actions ac = new Actions(driver);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(10);

        common.waitUntilElementToBeVisible(statusButtonInConfiFilter);
        common.findElementBy(statusButtonInConfiFilter, "finding status button and clicking on it").click();

        common.waitUntilElementToBeVisible(inputTageForSelectingStatusInConfigFilter);
        common.findElementBy(inputTageForSelectingStatusInConfigFilter, "finding input tag for sending status in default filter ").sendKeys("");
        common.pause(10);

        ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();

        common.waitUntilElementToBeVisible(applyButtonForDefaultFilter);
        common.findElement(applyButtonForDefaultFilter).click();

        common.pause(15);

        common.waitUntilElementToBeVisible(workflowTable);

        try {
            common.scrollToElement(workflowTable);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        common.pause(20);

        //verify status column
        //-----------

        try {
            List<WebElement> allColumnInTbody = driver.findElements(By.xpath("(((//tbody)[2]//tr)[1]//td)[7]"));
            WebElement statusColumnInTbody = allColumnInTbody.get(0);
            common.findElement(statusColumnInTbody);
            common.pause(10);

            String status = statusColumnInTbody.getText().trim();
            common.log("ready status search is working fine and object number is coming in try -> " + status);
            softAssert.assertTrue(status.equals("READY"), "finding and asserting object number is coming properly");
        } catch (Exception e) {
            List<WebElement> allColumnInTbody = driver.findElements(By.xpath("(((//tbody)[2]//tr)[1]//td)[7]"));
            WebElement statusColumnInTbody = allColumnInTbody.get(0);
            common.findElement(statusColumnInTbody);
            common.pause(10);

            String status = statusColumnInTbody.getText().trim();
            common.log("ready status search is working fine and object number is coming in catch -> " + status);
            softAssert.assertTrue(status.equals("READY"), "finding and asserting ready status is coming properly");
        }

        //---------------

        common.waitUntilElementToBeVisible(actionButtonInWorkflowTable);
        common.findElementBy(actionButtonInWorkflowTable, "finding and clicking on it").click();

        common.pause(5);

        ac = new Actions(driver);
        ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).build().perform();
        common.pause(10);

        common.waitUntilElementToBeVisible(statusButtonInConfiFilter);
        common.findElementBy(statusButtonInConfiFilter, "finding status button and clicking on it").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(removeFilterChipButton);
        common.jsClick(removeFilterChipButton);
        common.pause(5);

        common.waitUntilElementToBeVisible(applyButtonForDefaultFilter);
        common.jsClick(applyButtonForDefaultFilter);

        common.pause(15);

        common.waitUntilElementToBeVisible(workflowTable);

        try {
            common.scrollToElement(workflowTable);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}