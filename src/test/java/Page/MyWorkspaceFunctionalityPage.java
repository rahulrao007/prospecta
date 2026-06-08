package Page;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import org.apache.commons.lang3.StringUtils;


import Utils.Common;
import Utils.Locators;
import groovyjarjarantlr4.runtime.tree.CommonErrorNode;
import groovyjarjarantlr4.v4.runtime.tree.xpath.XPath;

public class MyWorkspaceFunctionalityPage extends Locators {

    public static Common common;
    public static JavascriptExecutor js;

    String newTestDashboardName;

    public MyWorkspaceFunctionalityPage(WebDriver driver) {
        super(driver);
        this.common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

    public JSONArray getListOfDashboard() {

        JSONArray listOfDashboard = new JSONArray();
        String jwtToken = getLatestJwtToken();
        String bearerToken = "Bearer " + jwtToken;

        String envUrl = getPropertyValue("QAR_BASE_ENV_URL");
        URL getPrivilegeUrl;

        try {
            getPrivilegeUrl = new URL(envUrl + "/analytics/report/list?plantCode=0&myWorkspace=false&searchString=&_page=0&_size=50");
            HttpURLConnection connection = (HttpURLConnection) getPrivilegeUrl.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", bearerToken);
            connection.setRequestProperty("Content-Type", "application/json"); // Example content type

            int responseCode = connection.getResponseCode();
            log("GET Response Code :: " + responseCode);
            if (responseCode == HttpURLConnection.HTTP_OK) { // success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuffer response = new StringBuffer();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // print result
                listOfDashboard = new JSONArray(response.toString());
            } else {
                log("GET request did not work.");
            }

            connection.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listOfDashboard;
    }

    public String getElementFromLocalStorage(String key) {

        js = ((JavascriptExecutor) driver);

        return (String) js.executeScript(String.format(
                "return window.localStorage.getItem('%s');", key));
    }

    public String getLatestJwtToken() {

        String jwtToken = null;
        String refreshKey = "JWT-REFRESH-TOKEN";

        String jwtRefreshToken = getElementFromLocalStorage(refreshKey);
        String bearerToken = "Bearer " + jwtRefreshToken;

        URL url;
        try {
            url = new URL("https://fuse-int.masterdataonline.com/auth/refresh");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Authorization", bearerToken);
            connection.setRequestProperty("Content-Type", "application/json"); // Example content type
            connection.setDoOutput(true);

            // Read the response from the API
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = reader.readLine()) != null) {
                response.append(inputLine);
            }
            reader.close();

            JSONObject jsonResponse = new JSONObject(response.toString());
            jwtToken = jsonResponse.get("JWT-TOKEN").toString();
            connection.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return jwtToken;
    }

    //This method is called by test class
    public void ClickOnPlusIconInMyWorkspace(SoftAssert softAssert) {

        log("==== Step: 1 (Inprogress)====");
        common.pause(15);

        Boolean msgVrfyIfNoDashboardpin = common.existsElement("//div[@class='empty-null-content ng-star-inserted']");

        if (msgVrfyIfNoDashboardpin) {
            String emptyMsg = common.findElementBy(empyMsgContainerInMyworkspace, "empty message finder").getText();
            softAssert.assertEquals(emptyMsg, "There are currently no items in your workspace", "Test if dashboard is pin in my workspace then correct message is comming");
        } else {
            Boolean isPinedDashboardContainerExist = common.existsElement("//mat-list[@class='mat-list mat-list-base mdo-list ng-star-inserted']");
            softAssert.assertTrue(isPinedDashboardContainerExist);
            List<WebElement> listOfPinedDashboard = driver.findElements(By.xpath("//lib-text-line[@class='text-line']"));
            softAssert.assertTrue(listOfPinedDashboard.size() > 0, "checking pined dashboard is exist or not");
        }

        openDashboardSelectionPopUp();
        common.pause(10);
        Boolean isSearchBarVisibleForDashboard = common.existsElement("//input[@id='mat-input-1']");
        softAssert.assertTrue(isSearchBarVisibleForDashboard);

        List<WebElement> listOfDashboard = new ArrayList<>();
        listOfDashboard = driver.findElements(By.xpath("//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted']"));
        common.pause(10);

        Boolean isDashboardPersent = listOfDashboard.size() > 0 ? true : false;
        softAssert.assertTrue(isDashboardPersent, "Checking dashboard available or not for pin in my workspace");
        Boolean isNewDashboardOptionComing = common.isElementDisplayed(newDashboardButtonInMyWorkspace);
        softAssert.assertTrue(isNewDashboardOptionComing, "Checking new dashboard button is coming in my workspace");
        common.log("==== Step: 1 (Completed)====");
    }

    //This method is called by test class
    public void checkPrivilegeForDashboard(SoftAssert softAssert) {
        Boolean hasDashboardprivilege = common.existsElement("//span[normalize-space()='Dashboards']");
        softAssert.assertFalse(hasDashboardprivilege, "checking dashboard privilege");
    }

    //This method is called by test class
    public void selectTheDashboardFromTheList(SoftAssert softAssert) throws InterruptedException {

        log("==== Step: 2 (Inprogress)====");
        common.pause(10);
//		JSONArray listOfDashboards = getListOfDashboard();
//		common.log(listOfDashboards.toString()+ " dashboard list");

        String SearchString = "AutomationDashboard";

//		if(listOfDashboards.length()>0) {
//			SearchString = listOfDashboards.getJSONObject(0).getString("reportName");
//		}

        if (!org.apache.maven.surefire.shared.lang3.StringUtils.isEmpty(SearchString)) {

            common.findElementBy(overlayOnHomePage, "Finding and clicking on home page overlay div to close mat menu").click();

            searchAndSelectDashboardInMyWorkspace(SearchString);

            Boolean isDashboardMatmenuExist = common.existsElement("//div[@class='mat-menu-content ng-tns-c3043411536-8']");
            softAssert.assertFalse(isDashboardMatmenuExist, "is dashboard matmenu exist for dashboard selection");

            List<WebElement> listOfDashboard = new ArrayList<>();
            listOfDashboard = driver.findElements(By.xpath("//mat-sidenav-content[@id='primaryContent']//mat-list-item"));
            String pinnedDashboard = null;

            for (WebElement ele : listOfDashboard) {
                if (ele.getText().equals(SearchString))
                    pinnedDashboard = ele.getText();
            }
            softAssert.assertEquals(SearchString, pinnedDashboard, "asserting the pinned dashboard and searched one");

        }
    }

    public void checkDashboardWidget(SoftAssert softAssert) {

        common.pause(10);
        List<WebElement> listOfWidget = new ArrayList<>();
        listOfWidget = driver.findElements(By.xpath("//gridster-item"));
        common.pause(10);
        log("widget list size -> " + listOfWidget.size());
        softAssert.assertTrue(listOfWidget.size() == 3, "checking all widgets are coming");
    }

    public void openDashboardSelectionPopUp() {

        common.waitUntilElementToBeVisible(myWorkspacePlusIcon);
        common.waitUntilElementToBeClickable(myWorkspacePlusIcon);
        common.findElement(myWorkspacePlusIcon).click();
        common.log("Click on MyWorkSpace Plus icon");

    }

    public void creatingDashboardFromTheHomepage(SoftAssert softAssert) {

        openDashboardSelectionPopUp();
        common.pause(5);
        common.waitUntilElementToBeVisible(newDashboardButtonInMyWorkspace);
        common.findElement(newDashboardButtonInMyWorkspace).click();
        common.pause(20);

        String currenRouteUrl = driver.getCurrentUrl();
        log("current Url is coming properly -- " + currenRouteUrl);
        softAssert.assertTrue(StringUtils.contains(currenRouteUrl, "dash/dashboard"), "Checking the user should not be navigate to Dashboard Tab");

        common.waitUntilElementToBeVisible(dashboardNameInput);
        WebElement defaultDashboarNameInputTag = common.findElement(dashboardNameInput);
        String defaultDashboardName = common.findElement(dashboardNameInput).getAttribute("value");
        softAssert.assertEquals(defaultDashboardName, "New dashboard", "skdjfsd_48");

        common.waitUntilElementToBeVisible(newWidgetButton);
        WebElement newWidgetButtonElement = common.findElement(newWidgetButton);
        softAssert.assertNotNull(newWidgetButtonElement, "checking new widget button is coming or not");

        common.waitUntilElementToBeVisible(dashboardMoreActionEllipsis);
        WebElement dashboardMoreActionEllipsisButton = common.findElement(dashboardMoreActionEllipsis);
        softAssert.assertNotNull(dashboardMoreActionEllipsisButton, "checking more action ellipsis button on dashboard at home page while editing the dashboard");

        common.waitUntilElementToBeVisible(discardDashboard);
        WebElement discardDashboardButton = common.findElement(discardDashboard);
        softAssert.assertNotNull(discardDashboardButton, "checking discard dashboard button on dashboard at home page");

        common.waitUntilElementToBeVisible(saveDashboard);
        WebElement saveDashboardButton = common.findElement(saveDashboard);
        softAssert.assertNotNull(saveDashboardButton, "checking save dashboard button on dashboard at home page");

        common.fieldClear(defaultDashboarNameInputTag, "Dashboard name field clear to check mandatory field validation");
        common.pause(17);
        common.waitForElementToBeClickable(driver, saveDashboardButton, 20);
        saveDashboardButton.click();

        common.waitUntilElementToBeVisible(successMessageToast);
        String validationMsg = common.findElementBy(successMessageToast, "Finding validation msg to verify mandatory field validation").getText();
        softAssert.assertEquals(validationMsg, "Please enter the report name");

        this.newTestDashboardName = "New Automation Test Dashboard";
        defaultDashboarNameInputTag.sendKeys(newTestDashboardName);
        common.pause(17);
        common.waitForElementToBeClickable(driver, saveDashboardButton, 20);
        saveDashboardButton.click();

        common.waitUntilElementToBeVisible(successMessageToast);
        String dashboardSaveMessage = common.findElementBy(successMessageToast, "Finding validation msg to verify mandatory field validation").getText();
        softAssert.assertEquals(dashboardSaveMessage, "Successfully saved change(s)");
        common.pause(15);

        List<WebElement> listOfDashboard = new ArrayList<>();
        listOfDashboard = driver.findElements(By.xpath("//mat-sidenav-content[@id='primaryContent']//mat-list-item"));
        String pinnedDashboard = null;

        for (WebElement ele : listOfDashboard) {
            if (ele.getText().equals(newTestDashboardName))
                pinnedDashboard = ele.getText();
        }
        softAssert.assertEquals(newTestDashboardName, pinnedDashboard, "asserting the pinned dashboard and created one one");
        log(defaultDashboardName + "------" + validationMsg + "------" + dashboardSaveMessage + "----" + pinnedDashboard + " --dashboard creation test done");
    }

    public String addOrRemoveCollabrator(SoftAssert softAssert, Boolean isAddingCollaborator, String newAddedCollaborator) {

        common.pause(10);
        List<WebElement> collaboratorList = new ArrayList<>();
        String userName = null;

        common.waitUntilElementToBeVisible(editDahsboard);
        WebElement editDashboardButton = common.findElementBy(editDahsboard, "Finding edit dashboard button");
        softAssert.assertNotNull(editDashboardButton);

        editDashboardButton.click();

        common.waitUntilElementToBeVisible(dashboardMoreActionEllipsis);
        WebElement dashboardMoreActionEllipsisButton = common.findElement(dashboardMoreActionEllipsis);
        softAssert.assertNotNull(dashboardMoreActionEllipsisButton, "Checking more action ellipsis button on dashboard at home page");

        dashboardMoreActionEllipsisButton.click();

        common.waitUntilElementToBeVisible(addCollaboratorInDashboard);
        WebElement addCollaboratorInDashboardButton = common.findElement(addCollaboratorInDashboard);

        addCollaboratorInDashboardButton.click();
        common.pause(5);

        if (isAddingCollaborator) {

            String collaboratorEmail = getPropertyValue("QARReviewerUserName");

            common.waitUntilElementToBeVisible(searchUserInAddCollaborator);
            WebElement searchUserInAddCollaboratorButton = common.findElement(searchUserInAddCollaborator);
            common.pause(10);
            searchUserInAddCollaboratorButton.sendKeys(collaboratorEmail);

            common.pause(20);

            common.waitUntilElementToBeVisible(checkBoxForAddingCollaboratorInDashboard);
            WebElement userCheckBox = common.findElement(checkBoxForAddingCollaboratorInDashboard);
            userName = userCheckBox.getText();
            common.log(userName + " userName is coming");
            userCheckBox.click();

            common.waitUntilElementToBeVisible(canViewDashboard);
            WebElement canViewDashboardButton = common.findElement(canViewDashboard);
            canViewDashboardButton.click();
            common.pause(10);

            common.waitUntilElementToBeVisible(canEditDashboard);
            WebElement canEditDashboardButton = common.findElement(canEditDashboard);
            canEditDashboardButton.click();
            common.pause(10);

            common.waitUntilElementToBeVisible(canDeleteDashboard);
            WebElement canDeleteDashboardButton = common.findElement(canDeleteDashboard);
            canDeleteDashboardButton.click();
            common.pause(10);

            common.waitUntilElementToBeVisible(addCollaborator);
//			WebElement addCollaboratorButton = common.findElement(addCollaborator);
//			addCollaboratorButton.click();
            common.jsClick(addCollaborator);
            common.pause(17);

            collaboratorList = driver.findElements(By.xpath("//mat-list[@class='mat-list mat-list-base collaborators-list']"));

            log("collaborator added, Size of collaboratorList " + collaboratorList.size() + " new collaborator -> " + collaboratorList.get(collaboratorList.size() - 1).getText());
            softAssert.assertTrue(collaboratorList.size() > 0, "checking collaborator added or not");

        } else {
            common.pause(15);
            collaboratorList = driver.findElements(By.xpath("//mat-list[@class='mat-list mat-list-base collaborators-list']"));
            String newCollabratorName = "";


            Actions action = new Actions(driver);
            int numberOfCollaborator = collaboratorList.size();
            common.pause(15);

            for (int i = 0; i < numberOfCollaborator; i++) {
                collaboratorList = driver.findElements(By.xpath("//mat-list[@class='mat-list mat-list-base collaborators-list']"));
                WebElement web = collaboratorList.get(0);

                String userWithoutPersonPrefix = web.getText().replace("person\n", "").trim();
                log("User without person prefix -> " + userWithoutPersonPrefix);
                if (userWithoutPersonPrefix.equals(newAddedCollaborator)) {
                    newCollabratorName = userWithoutPersonPrefix;
                }
                deleteCollabrator(web);
            }

        }
        common.pause(5);
        common.waitUntilElementToBeVisible(crossIconS);
        common.findElement(crossIconS).click();

        common.waitUntilElementToBeVisible(saveDashboard);
        WebElement saveDashboardButton = common.findElement(saveDashboard);
        saveDashboardButton.click();

        return userName;
    }

    public void deleteCollabrator(WebElement collaborator) {
        Actions action = new Actions(driver);

        action.moveToElement(collaborator);
        WebElement deleteCollaboratorButton = common.findElement(deleteCollaborator);
        common.jsClick(deleteCollaboratorButton);
        common.findElement(confirmDeleteCollaborator).click();

        common.pause(17);
    }

    public void checkDashboardVisibleToOtherUserWithoutAccess(SoftAssert soAssert, Boolean haveAccess) {

        openDashboardSelectionPopUp();
        common.pause(10);
        WebElement searchBaarForDashboardSearch = common.findElementBy(myWorkspaceDashboardSearchBox, "finding search box and inserting the searchString");
        searchBaarForDashboardSearch.sendKeys("AutomationDashboard");
        common.pause(20);
        common.log(newTestDashboardName);

        List<WebElement> listOfDashboard = new ArrayList<>();
        listOfDashboard = driver.findElements(By.xpath("//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted']"));

        if (haveAccess) {
            if (listOfDashboard.size() > 0)
                log("now collaborator can see the dashboard " + listOfDashboard.get(0).getText());
            soAssert.assertTrue(listOfDashboard.size() > 0, "verifying dashboard is visible to collaborator 12");
        } else {
            log("currently collaborator Can't see the dashboard --> " + listOfDashboard.size());
            if (listOfDashboard.size() > 0)
                log("verify user should not able to see dashboard " + listOfDashboard.get(0) + " -> " + listOfDashboard.get(0).getText());
            soAssert.assertTrue(listOfDashboard.size() == 0, "verifying dashboard is visible to collaborator 21");
        }

        common.findElement(overlayOnHomePage).click();
    }

    public void verifyDashboardFunctionality(SoftAssert softAssert) {

        common.waitUntilElementToBeVisible(dashboardTab);
        common.jsClick(dashboardTab);
        common.pause(10);

        List<WebElement> listOfDashboard = new ArrayList<>();
        listOfDashboard = driver.findElements(By.xpath("//mat-sidenav-content[@id='primaryContent']//mat-list-item"));
        common.pause(5);
        //Asserting this condition because in first two test cases we adding two dashboards in my workspace so minimum two dashboards should be pinned;
        softAssert.assertTrue(listOfDashboard.size() >= 2, "verifying all pinned dashboard is coming or not");
        listOfDashboard.get(0).click();
        log("-----" + listOfDashboard.get(0).getText() + "---------" + listOfDashboard.get(1).getText() + "------");
        String secondDashboardName = listOfDashboard.get(1).getText();
        common.pause(10);

        common.waitUntilElementToBeVisible(shareDashboard);
        WebElement dashboardShareButton = common.findElementBy(shareDashboard, "finding share dashboard button");
        softAssert.assertNotNull(dashboardShareButton);

        common.waitUntilElementToBeVisible(editDahsboard);
        WebElement editDashboardButton = common.findElementBy(editDahsboard, "finding edit dashboard button");
        softAssert.assertNotNull(editDashboardButton);

        common.waitUntilElementToBeVisible(dashboardMoreAction);
        WebElement dashboardMoreActionEllipsisButton = common.findElementBy(dashboardMoreAction, "finding share dashboard button");
        softAssert.assertNotNull(dashboardMoreActionEllipsisButton);

        dashboardMoreActionEllipsisButton.click();
        common.pause(10);

        common.waitUntilElementToBeVisible(duplicateButton);
        WebElement duplicateDashboard = common.findElement(duplicateButton);
        softAssert.assertNotNull(duplicateDashboard);

        common.waitUntilElementToBeVisible(removeDashboardFromHomePage);
        WebElement removeDashboardFromHomePageButton = common.findElement(removeDashboardFromHomePage);
        softAssert.assertNotNull(removeDashboardFromHomePageButton);

        common.waitUntilElementToBeVisible(deleteSavedFilters);
        WebElement deleteDashboardButton = common.findElement(deleteSavedFilters);
        softAssert.assertNotNull(deleteDashboardButton);

        if (listOfDashboard.size() > 1) {

            removeDashboardFromHomePageButton.click();
            common.waitUntilElementToBeVisible(successMessageToast);
            common.pause(20);

            String switchedDashboardName = common.findElement(dashboardName).getText();

            log("----- Size " + switchedDashboardName + "---------" + secondDashboardName + "------");
            softAssert.assertEquals(switchedDashboardName, secondDashboardName);
            common.pause(20);

            log("after all validation now removing the second dashboard as well from my workspace");

            listOfDashboard = new ArrayList<>();
            listOfDashboard = driver.findElements(By.xpath("//mat-sidenav-content[@id='primaryContent']//mat-list-item"));

            listOfDashboard.get(listOfDashboard.size() - 1).click();

            common.waitUntilElementToBeVisible(dashboardMoreAction);
            dashboardMoreActionEllipsisButton = common.findElementBy(dashboardMoreAction, "finding share dashboard button");
            softAssert.assertNotNull(dashboardMoreActionEllipsisButton);

            dashboardMoreActionEllipsisButton.click();
            common.pause(10);
            common.waitUntilElementToBeVisible(removeDashboardFromHomePage);
            removeDashboardFromHomePageButton = common.findElement(removeDashboardFromHomePage);
            removeDashboardFromHomePageButton.click();
            common.waitUntilElementToBeVisible(successMessageToast);
        } else {
            log("There is only one dashboard pinned in my workspace");
        }
    }

    public void reArrangePinnedDashboard(SoftAssert softAssert) throws InterruptedException {

        common.waitUntilElementToBeVisible(dashboardTab);
        common.jsClick(dashboardTab);
        common.pause(10);

        List<WebElement> listOfDashboard = new ArrayList<>();
        listOfDashboard = driver.findElements(By.xpath("//mat-sidenav-content[@id='primaryContent']//mat-list-item"));
        Actions actions = new Actions(driver);
        log("doin darg -> " + listOfDashboard.size());

        WebElement sourceElement = listOfDashboard.get(0);
        WebElement targetElement = listOfDashboard.get(listOfDashboard.size() - 1);

//		actions.dragAndDrop(sourceElement, targetElement).release(targetElement).build().perform();
//		clickAndHold(listOfDashboard.get(0)).build().perform();
        actions.clickAndHold(sourceElement)
                .pause(1000)
                .moveToElement(targetElement)
                .release(targetElement)
                .build()
                .perform();
        log("done drag");

        listOfDashboard = driver.findElements(By.xpath("//mat-sidenav-content[@id='primaryContent']//mat-list-item"));

        WebElement changedSourceElement = listOfDashboard.get(0);
        WebElement changedTargetElement = listOfDashboard.get(listOfDashboard.size() - 1);

        log(sourceElement.getText() + "------" + targetElement.getText() + "------" + changedTargetElement.getText() + "-------" + changedSourceElement.getText());
        softAssert.assertEquals(sourceElement.getText(), changedTargetElement.getText());
        softAssert.assertEquals(targetElement.getText(), changedSourceElement.getText());

        common.pause(20);
    }

    public void deleteNewlyCreatedDashboard(SoftAssert softAssert) {

        newTestDashboardName = "New Automation Test Dashboard";
        log(this.newTestDashboardName + " ----- this is a name of new dashboard");

        searchAndSelectDashboardInMyWorkspace(newTestDashboardName);

        common.waitUntilElementToBeVisible(dashboardMoreAction);
        WebElement dashboardMoreActionEllipsisButton = common.findElementBy(dashboardMoreAction, "finding share dashboard button");
        softAssert.assertNotNull(dashboardMoreActionEllipsisButton);

        dashboardMoreActionEllipsisButton.click();
        common.pause(10);
        common.waitUntilElementToBeVisible(deleteOption);
        WebElement deleteDashboard = common.findElement(deleteOption);
        deleteDashboard.click();

        common.waitUntilElementToBeVisible(confirmDeleteDashboard);
        WebElement confirmDeleteDashboardButton = common.findElement(confirmDeleteDashboard);
        confirmDeleteDashboardButton.click();
        common.waitUntilElementToBeVisible(successMessageToast);
        log("dashboard deleted successfully :-> " + successMessageToast.getText());
    }

    public void searchAndSelectDashboardInMyWorkspace(String searchString) {

        openDashboardSelectionPopUp();
        common.pause(10);
        WebElement searchBaarForDashboardSearch = common.findElementBy(myWorkspaceDashboardSearchBox, "finding search box and inserting the searchString");
        searchBaarForDashboardSearch.sendKeys(searchString);
        common.pause(15);

        new Actions(driver).keyDown(Keys.DOWN).pause(2000).keyDown(Keys.ENTER).perform();
        common.pause(20);
    }

}