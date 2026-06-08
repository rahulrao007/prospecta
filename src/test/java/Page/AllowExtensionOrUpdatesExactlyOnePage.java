package Page;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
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
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class AllowExtensionOrUpdatesExactlyOnePage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    LoginPage loginPage;

    public String selectedPlant;

    public String selectedValuation;

    public String selectedStorage;

    public String selectedvolumeUnitField = "02";

    public String selectedPlantForUpdate = "0001";

    public String selectedPlantNameForUpdate = "01";

    public String avaibilityCheckUpdatedValue = "01 -- Daily requirements";

    public String selectedValuationForUpdate = "N.A";

    public String selectedStorageForUpdate = "0001";

    public String updatedValueForBinField = "BIN 2";

    public String valCatField = "A";


    public AllowExtensionOrUpdatesExactlyOnePage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        loginPage = new LoginPage(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();

    }

    public String approveNewCreatedRecord(String recordNumber) throws Exception {

        common.pause(20);
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(5);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.log("Click on Inbox menu");
        common.jsClick(inboxMenu);
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve");
        common.jsClick(approveBtn);
        common.pause(10);

        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(10);
        common.waitUntilElementToBeVisible(submitButton);
        common.log("finding approve button and clicking on it");
        common.jsClick(submitButton);

        common.pause(30);
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        common.log("Data tab verified");

        return recordNumber;
    }

    public void openProcessLog(SoftAssert softAssert, String recordNumber) {
        common.waitUntilElementToBeVisible(searchPlaceHolder);
        common.jsClick(searchPlaceHolder);
        searchPlaceHolder.sendKeys(Keys.CONTROL, "a");
        searchPlaceHolder.sendKeys(Keys.DELETE);
        common.pause(5);
        common.findElementBy(searchPlaceHolder, "Search new created record: " + recordNumber).sendKeys(recordNumber);
        common.waitUntilElementToBeVisible(applySearch);
        common.log("Click on apply");
        common.jsClick(applySearch);
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.pause(10);

        common.log("Click on first value action icon");
        common.jsClick(actionIconForFirstValue);
        common.waitUntilElementToBeVisible(viewPLog);
        common.jsClick(viewPLog);
        common.log("Select view process log option");
        common.waitUntilElementToBeVisible(processLogTitle);
        common.pause(10);

        String pLog = common.findElement(processLogTitle).getText();
        common.log("Process log title is: " + pLog);
        common.findElement(processLogTitle).click();

        common.pause(10);
        String status = common.findElement(statusCom).getText();
        common.log("Process log status is: " + status);
        softAssert.assertTrue(StringUtils.equalsIgnoreCase(status, "COMPLETED"));

        if (common.isElementDisplayed(NA_Status)) {
            common.log("<b>This is a bug: Action performed Status appear N.A</b>");
        }

        common.pause(8);
        common.log("Click on view change button");
        common.jsClick(completedViewProcessLog);
        common.pause(10);

        if (common.isElementDisplayed(headerData)) {
            common.waitUntilElementToBeVisible(headerData);
            Boolean header = common.findElement(headerData).isDisplayed();
            common.log("Title is Header data :  >> " + header);
            common.pause(25);
        }

    }

    public void verifyErrorMessage(SoftAssert softAssert, int messageSize, String recordNumber) {
        common.pause(5);
        List<WebElement> allErroMessage = driver
                .findElements(By.xpath("//div[@class='f-row error-listing ng-star-inserted']//lib-text-line"));
        int errorMsgListSize = allErroMessage.size();

        softAssert.assertEquals(errorMsgListSize, messageSize, "asserting error message size is coming properly");
        int count = 0;
        for (int i = errorMsgListSize - 1; i >= 0; i--) {
            String singleErrorMsg = common
                    .findElement(driver.findElement(By.xpath(
                            "(//div[@class='f-row error-listing ng-star-inserted']//lib-text-line)[" + (i + 1) + "]")))
                    .getText().trim();

            common.log("error message is coming -> " + singleErrorMsg);
            switch (count) {
                case 0:
                    softAssert.assertTrue(singleErrorMsg.contains(
                                    "Storage Data in the Material Master for the Record " + recordNumber + " - Form requires exactly one org-level extension or change request for any existing org-level in the request."),
                            "asserting storage error message");
                    break;

                case 1:
                    softAssert.assertTrue(singleErrorMsg.contains(
                                    "Valuation Data in the Material Master for the Record " + recordNumber + " - Form requires exactly one org-level extension or change request for any existing org-level in the request."),
                            "asserting valuation data error message");
                    break;

                case 2:
                    softAssert.assertTrue(singleErrorMsg.contains(
                                    "Plant Data in the Material Master for the Record " + recordNumber + " - Form requires exactly one org-level extension or change request for any existing org-level in the request."),
                            "asserting plant data error message");
                    break;
                default:
                    break;
            }

            count++;
        }
    }

    public String verifyPlantValuationAndStorageData(SoftAssert softAssert, WebElement treeIcon) {

        common.log("Select plant value");
        common.waitUntilElementToBeVisible(treeIcon);
        common.log("Click on Plant Data tree icon");
        common.jsClick(treeIcon);
        common.pause(20);

        List<WebElement> allPlantPlusAndPencilIcon = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        int allPlantSize = allPlantPlusAndPencilIcon.size();

        for (int i = 1; i < allPlantSize; i++) {
            allPlantPlusAndPencilIcon = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon.get(i));
            common.pause(5);
            String classString = plantPlusAndPencilIcon.getAttribute("class");
            common.log("class name is coming1 -> " + classString);
            softAssert.assertTrue(!classString.contains("mdo-disabled"),
                    "asserting plant extend and edit button should no be disabled");
        }

        List<WebElement> allPlantPlusAndPencilIcon1 = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        int allPlantSize1 = allPlantPlusAndPencilIcon1.size();
        common.log("All plus and pencil icon list size " + allPlantSize1);
        String selectedPlantName = null;
        String msg = "";
        for (int i = 0; i < allPlantSize1; i++) {
            allPlantPlusAndPencilIcon1 = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//lib-button"));
            WebElement plantPlusAndPencilIcon;
            plantPlusAndPencilIcon = driver.findElement(By.xpath("(//div[@class='f-row px-12 py-6 ng-star-inserted']//lib-button)[" + (i + 1) + "]"));
            common.pause(5);
            String iconString = plantPlusAndPencilIcon.getAttribute("icon");
            common.log("class name is coming2 -> " + iconString);

            if (iconString.contains("pencil")) {
                List<WebElement> plantName = driver
                        .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']"));
                selectedPlantName = plantName.get(i).getText();

//				if(selectedPlant != null) {
                msg = selectedPlantName.split(" -- ")[0];
                common.log("selected plant code is coming -> " + msg);
//				}
                common.log("plant name coming which is selected -> " + selectedPlantName);
//                plantPlusAndPencilIcon.click();
                common.moveToElementAndClick(plantPlusAndPencilIcon);
                common.pause(40);
                break;
            }
        }

        common.pause(5);
        common.waitUntilElementToBeVisible(plantDataTreeIcon);
        common.log("Click on Plant Data tree icon");
        common.jsClick(plantDataTreeIcon);
        common.pause(20);

        allPlantPlusAndPencilIcon = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        allPlantSize = allPlantPlusAndPencilIcon.size();

        for (int i = 1; i < allPlantSize; i++) {
            allPlantPlusAndPencilIcon = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon.get(i));
            common.pause(5);
            String classString = plantPlusAndPencilIcon.getAttribute("class");
            common.log("class name is coming1 -> " + classString);
            softAssert.assertTrue(classString.contains("mdo-disabled"),
                    "asserting plant extend and edit button should no be disabled");
        }

        common.jsClick(plantDataTreeIcon);
        common.jsClick(headerData);
        common.log("Click on Header Data");

        return msg;
    }

    public void extendAllHierarchyOnlyOnce(SoftAssert softAssert, String recordNumber) {

        common.pause(15);
        common.waitUntilElementToBeVisible(hierarchyV7Flow);
        common.findElementBy(hierarchyV7Flow, "finding hierarchyV7Flow button and clicking on it").click();
        common.pause(35);

        common.waitUntilElementToBeVisible(headerData);
        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant");
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 3, recordNumber);
        common.pause(10);

        common.log("finding all plant");
        selectedPlant = verifyPlantValuationAndStorageData(softAssert, plantDataTreeIcon).split(" -- ")[0].trim();

        common.waitUntilElementToBeVisible(approveButton);
        common.log("finding save button and click on it without adding plant 2");
        common.jsClick(approveButton);
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 2, recordNumber);

        common.pause(15);
        common.log("finding all valuation data");
        selectedValuation = verifyPlantValuationAndStorageData(softAssert, storageDataTreeIcon).split(" -- ")[0].trim();

        common.waitUntilElementToBeVisible(approveButton);
        common.findElementBy(approveButton, "finding save button and click on it without adding plant 3").click();
        common.pause(15);

        verifyErrorMessage(softAssert, 1, recordNumber);

        common.pause(15);
        common.log("finding all valuation data");
        selectedStorage = verifyPlantValuationAndStorageData(softAssert, valuationDataTreeIcon).split(" -- ")[0].trim();
//		common.waitUntilElementToBeVisible(approveButton);
//		common.findElementBy(approveButton, "finding save button and click on it without adding plant 2").click();
        common.pause(15);
        verifyErrorMessage(softAssert, 1, recordNumber);
        Actions ac = new Actions(driver);

        common.pause(10);
        common.waitUntilElementToBeVisible(volumeUnitField);
        String valumeUnitFieldText = common.findElementBy(volumeUnitField, "find volume unit field and get text from that").getAttribute("value").trim();
        common.log("volume unit field exist text -> " + valumeUnitFieldText);

        if (valumeUnitFieldText == null || valumeUnitFieldText.isBlank()) {
            common.findElementBy(volumeUnitField, "finding volume unit field ").sendKeys("01");
            selectedvolumeUnitField = "01";
            common.pause(10);
            ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
            common.log("selected field is coming inside If block -> " + selectedvolumeUnitField);
        } else {
            String existText = common.findElementBy(volumeUnitField, "finding volume unit field ").getAttribute("value");
            common.findElementBy(volumeUnitField, "finding volume unit field ").clear();
            String[] tempArr = existText.split(" -- ");
            selectedvolumeUnitField = tempArr[0];
            int numberToExclude = Integer.parseInt(selectedvolumeUnitField);

            Random random = new Random();
            int randomNumber;
            do {
                randomNumber = random.nextInt(3) + 1;
            } while (randomNumber == numberToExclude);

            common.findElementBy(volumeUnitField, "finding volume unit field ").sendKeys("" + randomNumber);
            common.pause(10);
            ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
            common.pause(7);
            selectedvolumeUnitField = common.findElementBy(volumeUnitField, "finding volume unit field ").getAttribute("value");
            common.log("selected field is coming inside random -> " + selectedvolumeUnitField);

            selectedvolumeUnitField = selectedvolumeUnitField.split(" -- ")[0].trim();
        }

        common.pause(10);
        common.waitUntilElementToBeVisible(availabilityField);
        common.findElementBy(availabilityField, "finding availability Check field").sendKeys("01");
        common.pause(10);
        ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
        avaibilityCheckUpdatedValue = "01";
        common.pause(10);

        if (!common.isElementDisplayed(valuationType))
        {
            common.jsClick(valuationData);
            common.pause(5);
            common.jsClick(valuationTypeGrid);
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(valuationDummyField);
        common.fieldClear(valuationDummyField,"Clear storage bin");
        common.findElementBy(valuationDummyField, "finding valuation dummy field and sending string as Val1").sendKeys("Val 1");
        common.pause(5);

        if (!common.isElementDisplayed(storageLocation))
        {
            common.jsClick(storageData);
            common.pause(5);
            common.jsClick(storageLocation);
            common.pause(10);
        }

        updatedValueForBinField = "BIN 3";
        common.waitUntilElementToBeVisible(storageBin);
        common.fieldClear(storageBin,"Clear storage bin");
        common.findElementBy(storageBin, "finding storage bing field and sending string as BIN 1").sendKeys(updatedValueForBinField);
        common.pause(5);

        //saving the record after
        common.waitUntilElementToBeVisible(approveButton);
        common.findElementBy(approveButton, "finding save button and click on it with all field").click();
        common.pause(20);
        common.waitUntilElementToBeInvisible(headerData);

    }

    public void verifyProcessLogForAllHierarchyExtend(SoftAssert softAssert, String recordNumber, boolean isCheckPlantAndValuationData) {
        openProcessLog(softAssert, recordNumber);

        if (common.isElementDisplayed(fieldNameHeader)) {
            //checking header data
            common.waitUntilElementToBeVisible(fieldNameHeader);
            common.findElementBy(fieldNameHeader, "Field Name header is available");
            common.findElementBy(beforeChangeHeader, "Before Change header is available");
            common.findElementBy(afterChangeHeader, "After Change header is available");
            String str1[] = {"Field name", "Before change", "After change"};

            List<WebElement> allChangedHeaderField = driver.findElements(By.xpath("//div[3]/table[1]/tbody[1]/tr"));
            int allChangedHeaderFieldSize = allChangedHeaderField.size();
            common.log("Number of field which is change in header section  -->  " + allChangedHeaderFieldSize);

            for (int k = 0; k < allChangedHeaderFieldSize; k++) {
                for (int i = 0; i < str1.length; i++) {
                    int j = i + 1;
                    WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[" + (k + 1) + "]" + "/td[" + j + "]"));
                    if (common.isElementDisplayed(records)) {
                        String str = common.findElement(records).getText();
                        common.log(str1[i] + ":" + str);

                        if ((k == 1 && j == 3) || (allChangedHeaderFieldSize == 1 && k == 0 && j == 3)) {
                            // asserting filled header data is coming correctly or not
                            if (isCheckPlantAndValuationData)
                                softAssert.assertEquals(str, selectedvolumeUnitField, "asserting filled header data for extend is coming properly In if block. On ui -> " + str);
                            else
                                softAssert.assertEquals(str, selectedvolumeUnitField, "asserting filled header data for extend is coming properly. On ui -> " + str);

                        }
                    }

                }
            }

        }

        //verifying plant data
        common.waitUntilElementToBeVisible(expandHeaderDataProcessLog);
        common.findElementBy(expandHeaderDataProcessLog, "finding expand button for header data in change log").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(expandPlantDataProcessLog);
        common.findElementBy(expandPlantDataProcessLog, "finding expand icon for plant data in process log").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(plantCodeInprocessLog);
        WebElement selectedPlantInProcessLog = common.findElementBy(plantCodeInprocessLog, "finding selected or changed plant in process log");
        String[] selectedPlantCodeAndText = selectedPlantInProcessLog.getText().split("\n");
        String selectedPlantCode = selectedPlantCodeAndText[selectedPlantCodeAndText.length - 1].trim();
        common.log("selected plant is coming in process log  -> " + selectedPlantCode);

        if (!isCheckPlantAndValuationData)
            softAssert.assertEquals(selectedPlantCode, selectedPlant, "asserting only selected plant is coming in process log");
        else
            softAssert.assertEquals(selectedPlantCode, selectedPlantForUpdate, "asserting only selected plant is coming in process log");
        common.pause(10);
        selectedPlantInProcessLog.click();

        common.pause(25);

        common.waitUntilElementToBeVisible(fieldNameHeader);
        common.findElementBy(fieldNameHeader, "Field Name header is available");
        common.findElementBy(beforeChangeHeader, "Before Change header is available");
        common.findElementBy(afterChangeHeader, "After Change header is available");
        String str1[] = {"Field name", "Before change", "After change"};

        List<WebElement> allChangedPlantField = driver.findElements(By.xpath("//div[3]/table[1]/tbody[1]/tr"));
        int allChangedPlantFieldSize = allChangedPlantField.size();

        for (int k = 0; k < allChangedPlantFieldSize; k++) {
            for (int i = 0; i < str1.length; i++) {
                int j = i + 1;
                WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[" + (k + 1) + "]" + "/td[" + j + "]"));
                if (common.isElementDisplayed(records)) {
                    String str = common.findElement(records).getText();
                    common.log(str1[i] + ":" + str);

                    if (j == 3) {
                        softAssert.assertEquals(str, avaibilityCheckUpdatedValue, "asserting filled plant data is coming properly. On ui -> " + str);
                    }
                }

            }
        }

//		valuation data change log verification;
        driver.findElement(By.xpath("(//lib-text-line[normalize-space()='" + selectedPlantCode + "'])[1]//..//mat-icon")).click();
//		for static
//		common.waitUntilElementToBeVisible(expand0001HierarchyProcessLog);
//		common.findElementBy(expand0001HierarchyProcessLog, "clicking on epand icon for selected plant").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(expandValuationDataProcessLog);
        common.findElementBy(expandValuationDataProcessLog, "finding and clicking on expand icon for valuation data").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(valuationCodeInProcessLog);
        WebElement selectedValuationInProcessLog = common.findElementBy(valuationCodeInProcessLog, "finding selected valuation data code and text in process log");
        String[] selectedValuationCodeAndText = selectedValuationInProcessLog.getText().split("\n");
        String selectedValuationCode = selectedValuationCodeAndText[selectedValuationCodeAndText.length - 1].trim();
        common.log("selected valuation is coming in process log -> " + selectedValuationCode);

//		softAssert.assertEquals(selectedValuationCode, "01", "asserting only selected plant is coming in process log");

        if (!isCheckPlantAndValuationData) {
            softAssert.assertEquals(selectedValuationCode, selectedValuation, "asserting only selected valuation is coming in process log");
        } else {
            softAssert.assertEquals(selectedValuationCode, selectedValuationForUpdate, "asserting only update valuation is coming in process log");
        }

        common.pause(10);
        selectedValuationInProcessLog.click();
        common.pause(10);

        if (isCheckPlantAndValuationData) {
            selectedValuationInProcessLog.findElement(By.xpath("lib-text-line")).click();
            common.waitUntilElementToBeVisible(fieldNameHeader);
            common.findElementBy(fieldNameHeader, "Field Name header is available");
            common.findElementBy(beforeChangeHeader, "Before Change header is available");
            common.findElementBy(afterChangeHeader, "After Change header is available");
            String str2[] = {"Field name", "Before change", "After change"};

            List<WebElement> allChangedValuationField = driver.findElements(By.xpath("//div[3]/table[1]/tbody[1]/tr"));
            int allChangedValuationFieldSize = allChangedValuationField.size();

            for (int k = 0; k < allChangedValuationFieldSize; k++) {
                for (int i = 0; i < str2.length; i++) {
                    int j = i + 1;
                    WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[" + (k + 1) + "]" + "/td[" + j + "]"));
                    if (common.isElementDisplayed(records)) {
                        String str = common.findElement(records).getText();
                        common.log(str2[i] + ":" + str);

                        if (j == 3) {
                            // asserting filled valuation is coming correctly or not
                            softAssert.assertEquals(str, valCatField, "asserting filled valuation data is coming properly. On ui -> " + str);
                        }
                    }

                }
            }
        }

        common.waitUntilElementToBeVisible(expandStorageDataProcessLog);
        common.findElementBy(expandStorageDataProcessLog, "finding and clicking on storage data expand icon in change log").click();

        common.waitUntilElementToBeVisible(storageCodeInProcessLog);
        WebElement selectedStorageInProcessLog = common.findElementBy(storageCodeInProcessLog, "finding selected storage and code in process log");
        String[] selectedStorageCodeAndText = selectedStorageInProcessLog.getText().split("\n");
        String selectedStorageCode = selectedStorageCodeAndText[selectedStorageCodeAndText.length - 1].trim();
        common.log("selected storage is coming in process log -> " + selectedStorageCode);

//		softAssert.assertEquals(selectedStorageCode, selectedStorage, "asserting only selected plant is coming in process log");

        if (!isCheckPlantAndValuationData) {
            softAssert.assertEquals(selectedStorageCode, selectedStorage, "asserting only selected storage is coming in process log");
        } else {
            softAssert.assertEquals(selectedStorageCode, selectedStorageForUpdate, "asserting only updated storage is coming in process log");
        }

        if (isCheckPlantAndValuationData) {
            selectedStorageInProcessLog.findElement(By.xpath("lib-text-line")).click();
            common.pause(15);
            common.waitUntilElementToBeVisible(fieldNameHeader);
            common.findElementBy(fieldNameHeader, "Field Name header is available");
            common.findElementBy(beforeChangeHeader, "Before Change header is available");
            common.findElementBy(afterChangeHeader, "After Change header is available");
            String str2[] = {"Field name", "Before change", "After change"};

            List<WebElement> allChangedValuationField = driver.findElements(By.xpath("//div[3]/table[1]/tbody[1]/tr"));
            int allChangedValuationFieldSize = allChangedValuationField.size();

            for (int k = 0; k < allChangedValuationFieldSize; k++) {
                for (int i = 0; i < str2.length; i++) {
                    int j = i + 1;
                    WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[" + (k + 1) + "]" + "/td[" + j + "]"));
                    if (common.isElementDisplayed(records)) {
                        String str = common.findElement(records).getText();
                        common.log(str2[i] + ":" + str);

                        if (j == 3) {
                            // asserting filled header data is coming correctly or not
                            softAssert.assertEquals(str, updatedValueForBinField, "asserting filled storage data is coming properly. On ui -> " + str);
                        }
                    }

                }
            }

        }

        common.findElement(closeIcoForViewChange).click();
        common.pause(10);
        common.findElement(closeIconForProcessLog).click();
        common.pause(5);

    }

    public void verifyAndApproveRecordAtReviewer(SoftAssert softAssert, String recordNumber, boolean isUpdateProcess) {
        common.pause(20);
        common.waitUntilElementToBeVisible(homeTab);
        common.waitUntilElementToBeClickable(homeTab);
        common.findElementBy(homeTab, "Click on Home tab").click();
        common.pause(3);

        common.waitUntilElementToBeVisible(inboxMenu);
        common.findElementBy(inboxMenu, "Click on Inbox menu").click();
        common.findElement(inboxMenu).click();
        common.pause(15);

        common.waitUntilElementToBeVisible(searchBoxInboxMenu);
        common.findElement(searchBoxInboxMenu).sendKeys(recordNumber);
        common.pause(20);

        common.waitUntilElementToBeVisible(firstActionIconForInbox);

        common.log("Click on action menu for first row");
        common.jsClick(firstActionIconForInbox);

        common.log("Click on approve");
        common.waitUntilElementToBeVisible(approveBtn);
        common.jsClick(approveBtn);
        common.pause(20);
        common.waitUntilElementToBeVisible(headerData);
        common.findElementBy(headerData, "Verify Header data appear");
        common.pause(10);

        common.log("Select plant value");
        common.waitUntilElementToBeVisible(plantDataTreeIcon);
        common.log("Click on Plant Data tree icon");
        common.jsClick(plantDataTreeIcon);
        common.pause(20);

        List<WebElement> allPlantPlusAndPencilIcon = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        int allPlantSize = allPlantPlusAndPencilIcon.size();

        for (int i = 0; i < allPlantSize; i++) {
            allPlantPlusAndPencilIcon = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon.get(i));
            common.pause(5);
            String classString = plantPlusAndPencilIcon.getAttribute("class");
            common.log("class name is coming1 -> " + classString);
            softAssert.assertTrue(classString.contains("mdo-disabled"),
                    "asserting plant extend and edit button should no be disabled");
        }

        //verify valuation
        common.pause(10);
        common.jsClick(headerData);
        common.log("Click on Header Data");
        common.pause(5);

        if (isUpdateProcess) {
            String deleteExistingPlantXpath = "//p[normalize-space()='Plant:" + selectedPlantNameForUpdate + "']//..//..//mat-icon[@fonticon='fa-trash-alt']";
            String selectedPlantXpath = "//p[normalize-space()='Plant:" + selectedPlantNameForUpdate + "']";
            common.log("delete existing plant xpath  :--> " + deleteExistingPlantXpath + "\n" + "selected plant xpath  :--> " + selectedPlantXpath);

            WebElement selectedPlantElement = driver.findElement(By.xpath(selectedPlantXpath));
            Actions ac = new Actions(driver);
            ac.moveToElement(selectedPlantElement).click().perform();

            driver.findElement(By.xpath(deleteExistingPlantXpath)).click();

            common.pause(15);

            common.waitUntilElementToBeVisible(confirmationMsgForDeletePlant);
            String conformationMsgForDeleteSelectedPlant = common.findElementBy(confirmationMsgForDeletePlant, "finding confirmation message for delete selected plant").getText().trim();
            common.log("confirm message is coming :--> " + conformationMsgForDeleteSelectedPlant);
            String selectedPlantStr = selectedPlantNameForUpdate.split(" -- ")[0].trim();
            common.log("selected plant str  :--> " + selectedPlantStr);
            softAssert.assertEquals(conformationMsgForDeleteSelectedPlant, "This will undo the changes for Plant Data \"Plant " + selectedPlantStr + "\" from the request. Actions cannot be undone, do you wish to continue?");

//			doing this because of some bugs are there in delete and adding same existing hierarchy
            common.waitUntilElementToBeVisible(cancelButtonDelegatePopup);
            common.jsClick(cancelButtonDelegatePopup);

//			common.waitUntilElementToBeVisible(confirmButton);
//			common.findElementBy(confirmButton, "finding confirm button for deleting selected plant").click();
//			common.pause(15);
//			
//			common.waitUntilElementToBeVisible(submitButton);
//			common.findElement(submitButton).click();
//			verifyErrorMessage(softAssert, 3);

            common.pause(15);

        }

        common.waitUntilElementToBeVisible(valuationDataTreeIcon);
        common.log("Click on Plant Data tree icon");
        common.jsClick(valuationDataTreeIcon);
        common.pause(20);

        allPlantPlusAndPencilIcon = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        allPlantSize = allPlantPlusAndPencilIcon.size();

        for (int i = 0; i < allPlantSize; i++) {
            allPlantPlusAndPencilIcon = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon.get(i));
            common.pause(5);
            String classString = plantPlusAndPencilIcon.getAttribute("class");
            common.log("class name is coming1 -> " + classString);
            softAssert.assertTrue(classString.contains("mdo-disabled"),
                    "asserting plant extend and edit button should no be disabled");
        }

        common.pause(10);
        common.jsClick(headerData);
        common.log("Click on Header Data");
        common.pause(5);

        common.waitUntilElementToBeVisible(storageDataTreeIcon);
        common.log("Click on Plant Data tree icon");
        common.jsClick(storageDataTreeIcon);
        common.pause(20);

        allPlantPlusAndPencilIcon = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        allPlantSize = allPlantPlusAndPencilIcon.size();

        for (int i = 0; i < allPlantSize; i++) {
            allPlantPlusAndPencilIcon = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon.get(i));
            common.pause(5);
            String classString = plantPlusAndPencilIcon.getAttribute("class");
            common.log("class name is coming1 -> " + classString);
            softAssert.assertTrue(classString.contains("mdo-disabled"),
                    "asserting plant extend and edit button should no be disabled");
        }

        common.pause(10);
        common.jsClick(headerData);
        common.log("Click on Header Data");
        common.pause(5);
        common.waitUntilElementToBeVisible(submitButton);
        common.jsClick(submitButton);
        common.log("Finding approve button and clicking on it");
        common.pause(20);
        common.waitUntilElementToBeVisible(successMessageToast);
        String recordApproveMessage = common.findElementBy(successMessageToast, "finding success message toast").getText();
        common.log("Record approve success message is coming -> " + recordApproveMessage);
        softAssert.assertEquals(recordApproveMessage, "Inbox request saved successfully", "asserting successfully record approve message");
        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Click on Material Master from left side menus");
        common.waitUntilElementToBeVisible(search);
        common.endTime("Data tab");
        common.type(search, "Material Master");
        common.pause(10);

        common.waitUntilElementToBeVisible(materialMaster);
        common.jsClick(materialMaster);
        common.pause(10);
        openProcessLog(softAssert, recordNumber);

        common.pause(10);
        common.log("Close view changes");
        common.jsClick(closeIcoForViewChange);
        common.pause(10);
        common.log("Close process log page");
        common.jsClick(closeIconForProcessLog);
    }

    public void changeAllHierarchyOnce(SoftAssert softAssert, String recordNumber) {

        common.pause(15);
        common.waitUntilElementToBeVisible(hierarchyV7Flow);
        common.findElementBy(hierarchyV7Flow, "finding hierarchyV7Flow button and clicking on it").click();
        common.pause(35);

        common.waitForLoad(driver);
        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant");
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 3, recordNumber);
        common.pause(10);

        //fill data in volume unit
        Actions ac = new Actions(driver);

        common.pause(5);
        common.waitUntilElementToBeVisible(volumeUnitField);
        String valumeUnitFieldText = common.findElementBy(volumeUnitField, "find volume unit field and get text from that").getAttribute("value").trim();
        common.log("volume unit field exist text -> " + valumeUnitFieldText);

        if (valumeUnitFieldText == null || valumeUnitFieldText.isBlank()) {
            common.findElementBy(volumeUnitField, "finding volume unit field ").sendKeys("01");
            selectedvolumeUnitField = "01";
            common.pause(10);
            ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
            common.log("selected field is coming inside If block -> " + selectedvolumeUnitField);
        } else {
            String existText = common.findElementBy(volumeUnitField, "finding volume unit field ").getAttribute("value");
            common.findElementBy(volumeUnitField, "finding volume unit field ").clear();
            common.pause(10);
            String[] tempArr = existText.split(" -- ");
            selectedvolumeUnitField = tempArr[0].trim();
            int numberToExclude = Integer.parseInt(selectedvolumeUnitField);

            Random random = new Random();
            int randomNumber;
            do {
                randomNumber = random.nextInt(3) + 1;
            } while (randomNumber == numberToExclude);

            common.findElementBy(volumeUnitField, "finding volume unit field ").sendKeys("" + randomNumber);
            common.pause(10);
            ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
            common.pause(7);
            selectedvolumeUnitField = common.findElementBy(volumeUnitField, "finding volume unit field ").getAttribute("value");
            common.log("selected field is coming inside random -> " + selectedvolumeUnitField);
            selectedvolumeUnitField = selectedvolumeUnitField.split(" -- ")[0].trim();
        }

        //verify plant data
        common.log("finding all plant");
        selectedPlantNameForUpdate = verifyPlantValuationAndStorageDataForUpdate(softAssert, plantDataTreeIcon);
        selectedPlantForUpdate = selectedPlantNameForUpdate.split(" -- ")[0].trim();

        common.log("updated selected plant is coming  --> " + selectedPlantForUpdate);
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant 2");
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 3, recordNumber);
        common.pause(10);

        common.waitUntilElementToBeVisible(availabilityField);
        String alreadySelectedValueInAvailability = common.findElementBy(availabilityField, "finding and availability check field and sending 02 as search string 1").getAttribute("value").split(" -- ")[0].trim();
        common.log("already added value in availability field  -> " + alreadySelectedValueInAvailability);
        WebElement availablityCheck = common.findElementBy(availabilityField, "finding and availability check field");

        if (alreadySelectedValueInAvailability.equals("01")) {
            availablityCheck.clear();
            availablityCheck.sendKeys("02");
            avaibilityCheckUpdatedValue = "02";
        } else {
            availablityCheck.clear();
            availablityCheck.sendKeys("01");
            avaibilityCheckUpdatedValue = "01";
        }

        common.pause(10);
        ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant 2");
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 2, recordNumber);

        common.pause(15);
        common.log("finding all valuation data");
        selectedValuationForUpdate = verifyPlantValuationAndStorageDataForUpdate(softAssert, valuationDataTreeIcon).split(" -- ")[0].trim();
        common.log("selected valuation for update  -> " + selectedValuationForUpdate);

        common.waitUntilElementToBeVisible(valCat);
        WebElement valuationCat = common.findElementBy(valCat, "finding valuation category");
        String valCatCode = valuationCat.getAttribute("value").split(" -- ")[0].trim();

        if (valCatCode.equals("A")) {
            valuationCat.clear();
            common.pause(5);
            valuationCat.sendKeys("B");
            valCatField = "B";
        } else {
            valuationCat.clear();
            common.pause(5);
            valuationCat.sendKeys("A");
            valCatField = "A";
        }

        common.pause(10);
        ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant 3");
        common.pause(15);

        verifyErrorMessage(softAssert, 1, recordNumber);

        common.pause(15);
        common.log("finding all valuation data");
        selectedStorageForUpdate = verifyPlantValuationAndStorageDataForUpdate(softAssert, storageDataTreeIcon).split(" -- ")[0].trim();
        common.log("selected storage for update -> " + selectedStorageForUpdate);
        common.pause(15);

        common.waitUntilElementToBeVisible(storageBin);
        common.waitUntilElementToBeClickable(storageBin);
        WebElement storageBinField = common.findElementBy(storageBin, "finding storage bin field");
        String initialStorageBinData = storageBinField.getAttribute("value").trim();
        storageBinField.sendKeys(Keys.CONTROL, "a");
        storageBinField.sendKeys(Keys.BACK_SPACE);
        storageBinField.clear();

        common.pause(10);

        if (initialStorageBinData != null && initialStorageBinData.equals("BIN 1"))
            updatedValueForBinField = "BIN 2";
        else
            updatedValueForBinField = "BIN 1";
        storageBinField.sendKeys(updatedValueForBinField);
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant 3");
        common.pause(20);
        common.refreshPage();
        common.pause(10);
    }

    public String verifyPlantValuationAndStorageDataForUpdate(SoftAssert softAssert, WebElement treeIcon) {
        String msg = null;

        common.log("Select plant value");
        common.waitUntilElementToBeVisible(treeIcon);
        common.log("Click on Plant Data tree icon");
        common.jsClick(treeIcon);
        common.pause(20);

        List<WebElement> allPlantPlusAndPencilIcon = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        int allPlantSize = allPlantPlusAndPencilIcon.size();

        for (int i = 0; i < allPlantSize; i++) {
            allPlantPlusAndPencilIcon = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon.get(i));
            common.pause(5);
            String classString = plantPlusAndPencilIcon.getAttribute("class");
            common.log("class name is coming1 -> " + classString);
            softAssert.assertTrue(!classString.contains("mdo-disabled"),
                    "asserting plant extend and edit button should no be disabled");
        }

        List<WebElement> allPlantPlusAndPencilIcon1 = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        int allPlantSize1 = allPlantPlusAndPencilIcon1.size();
        common.log("All plus and pencil icon list size " + allPlantSize1);
        String selectedPlantName = null;
        for (int i = 0; i < allPlantSize1; i++) {
            allPlantPlusAndPencilIcon1 = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//lib-button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon1.get(i));
            plantPlusAndPencilIcon = driver.findElement(By.xpath("(//div[@class='f-row px-12 py-6 ng-star-inserted']//lib-button)[" + (i + 1) + "]"));
            common.pause(5);
            String iconString = plantPlusAndPencilIcon.getAttribute("icon");
            common.log("class name is coming2 -> " + iconString);

            if (iconString.contains("pencil")) {
                List<WebElement> plantName = driver
                        .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']"));
                selectedPlantName = plantName.get(i).getText();

//				if(selectedPlant != null) {
                msg = selectedPlantName;
                common.log("selected plant code is coming -> " + msg);
//				}
                common.log("plant name coming which is selected -> " + selectedPlantName);
                plantPlusAndPencilIcon.click();
                common.pause(10);
                break;
            }
        }

        common.pause(5);
        common.waitUntilElementToBeVisible(treeIcon);
        common.log("Click on Plant Data tree icon");
        common.jsClick(treeIcon);
        common.pause(20);

        allPlantPlusAndPencilIcon = driver
                .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
        allPlantSize = allPlantPlusAndPencilIcon.size();

        for (int i = 0; i < allPlantSize; i++) {
            allPlantPlusAndPencilIcon = driver
                    .findElements(By.xpath("//div[@class='f-row px-12 py-6 ng-star-inserted']//button"));
            WebElement plantPlusAndPencilIcon = common.findElement(allPlantPlusAndPencilIcon.get(i));
            common.pause(5);
            String classString = plantPlusAndPencilIcon.getAttribute("class");
            common.log("class name is coming1 -> " + classString);
            softAssert.assertTrue(classString.contains("mdo-disabled"),
                    "asserting plant extend and edit button should no be disabled");
        }

        common.pause(10);
        common.jsClick(headerData);
        common.log("Click on Header Data");

        return msg;

    }

    public void changeAndUpdateAllHierarchyOnce(SoftAssert softAssert, String recordNumber) {

        common.pause(15);
        common.waitUntilElementToBeVisible(hierarchyV7Flow);
        common.findElementBy(hierarchyV7Flow, "finding hierarchyV7Flow button and clicking on it").click();
        common.pause(35);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant");
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 2, recordNumber);
        common.pause(10);

        Actions ac = new Actions(driver);
        common.pause(5);
        common.waitUntilElementToBeVisible(volumeUnitField);
        String valumeUnitFieldText = common.findElementBy(volumeUnitField, "find volume unit field and get text from that").getAttribute("value").trim();
        common.log("volume unit field exist text -> " + valumeUnitFieldText);

        if (valumeUnitFieldText == null || valumeUnitFieldText.isBlank()) {
            common.findElementBy(volumeUnitField, "finding volume unit field ").sendKeys("01");
            selectedvolumeUnitField = "01";
            common.pause(10);
            ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
            common.log("selected field is coming inside If block -> " + selectedvolumeUnitField);
        } else {
            String existText = common.findElementBy(volumeUnitField, "finding volume unit field ").getAttribute("value");
            common.findElementBy(volumeUnitField, "finding volume unit field ").clear();
            common.pause(10);
            String[] tempArr = existText.split(" -- ");
            selectedvolumeUnitField = tempArr[0].trim();
            int numberToExclude = Integer.parseInt(selectedvolumeUnitField);

            Random random = new Random();
            int randomNumber;
            do {
                randomNumber = random.nextInt(3) + 1;
            } while (randomNumber == numberToExclude);

            common.findElementBy(volumeUnitField, "finding volume unit field ").sendKeys("" + randomNumber);
            common.pause(10);
            ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
            common.pause(7);
            selectedvolumeUnitField = common.findElementBy(volumeUnitField, "finding volume unit field ").getAttribute("value");
            common.log("selected field is coming inside random -> " + selectedvolumeUnitField);
            selectedvolumeUnitField = selectedvolumeUnitField.split(" -- ")[0].trim();
        }

        common.log("finding all plant");
        selectedPlantNameForUpdate = verifyPlantValuationAndStorageDataForUpdate(softAssert, plantDataTreeIcon);
        selectedPlantForUpdate = selectedPlantNameForUpdate.split(" -- ")[0].trim();

        common.log("updated selected plant is coming  --> " + selectedPlantForUpdate);
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant 2");
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 2, recordNumber);
        common.pause(10);
		
/*		------------------------------------------------------------------------------------------------------------------------------
		----------------------------This is For add, delete and again add plant at initiator step-------------------------------------
		------------------------------------------------------------------------------------------------------------------------------ */

//		String deleteExistingPlantXpath = "//p[normalize-space()='Plant:"+selectedPlantNameForUpdate+"']//..//..//mat-icon[@fonticon='fa-trash-alt']";
//		String selectedPlantXpath = "//p[normalize-space()='Plant:"+selectedPlantNameForUpdate+"']";
//		common.log("delete existing plant xpath  :--> "+deleteExistingPlantXpath +"\n"+"selected plant xpath  :--> "+selectedPlantXpath);
//		
//		WebElement selectedPlantElement = driver.findElement(By.xpath(selectedPlantXpath));
//		Actions ac = new Actions(driver);
//		ac.moveToElement(selectedPlantElement).click().perform();

//		driver.findElement(By.xpath(deleteExistingPlantXpath)).click();

//		common.pause(15);

//		common.waitUntilElementToBeVisible(confirmationMsgForDeletePlant);
//		String conformationMsgForDeleteSelectedPlant = common.findElementBy(confirmationMsgForDeletePlant, "finding confirmation message for delete selected plant").getText().trim();
//		common.log("confirm message is coming :--> "+conformationMsgForDeleteSelectedPlant);
//		String selectedPlantStr = selectedPlantNameForUpdate.split(" -- ")[0].trim();
//		common.log("selected plant str  :--> "+selectedPlantStr);
//		softAssert.assertEquals(conformationMsgForDeleteSelectedPlant, "This will undo the changes for Plant Data \"Plant "+selectedPlantStr+"\" from the request. Actions cannot be undone, do you wish to continue?");

//		common.waitUntilElementToBeVisible(confirmButton);
//		common.findElementBy(confirmButton, "finding confirm button for deleting selected plant").click();
//		common.pause(15);

//		common.waitUntilElementToBeVisible(approveButton);
//		common.findElementBy(approveButton, "finding submit button and clicking on it after removing existing plant").click();
//		verifyErrorMessage(softAssert, 3);
//		common.pause(15);


//		selectedPlantNameForUpdate = verifyPlantValuationAndStorageDataForUpdate(softAssert, plantDataTreeIcon);
//		selectedPlantForUpdate = selectedPlantNameForUpdate.split(" -- ")[0].trim();

//		common.log("updated selected plant is coming after delete --> "+ selectedPlantForUpdate);
//		common.pause(15);

//		common.findElement(approveButton).click();
//		verifyErrorMessage(softAssert, 3);

//		common.pause(15);

//		------------------------------------------------------------------------------------------------------------------------------

        common.waitUntilElementToBeVisible(availabilityField);
        String alreadySelectedValueInAvailability = common.findElementBy(availabilityField, "finding and availability check field and sending 02 as search string 1").getAttribute("value").split(" -- ")[0].trim();
        common.log("already added value in availability field  -> " + alreadySelectedValueInAvailability);
        WebElement availablityCheck = common.findElementBy(availabilityField, "finding and availability check field");

        if (alreadySelectedValueInAvailability.equals("01")) {
            availablityCheck.clear();
            availablityCheck.sendKeys("02");
            avaibilityCheckUpdatedValue = "02";
        } else {
            availablityCheck.clear();
            availablityCheck.sendKeys("01");
            avaibilityCheckUpdatedValue = "01";
        }

        common.pause(10);
        ac.keyDown(Keys.ARROW_DOWN).pause(Duration.ofSeconds(1)).keyDown(Keys.ENTER).build().perform();
        common.pause(10);

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("Finding save button and click on it without adding plant 2");
        common.pause(15);

        // verifying error message for
        verifyErrorMessage(softAssert, 2, recordNumber);

        common.pause(15);
        common.log("finding all valuation data");
        selectedValuation = verifyPlantValuationAndStorageData(softAssert, valuationDataTreeIcon).split(" -- ")[0].trim();

        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("finding save button and click on it without adding plant 3");
        common.pause(15);

        verifyErrorMessage(softAssert, 2, recordNumber);

        common.jsClick(valuationDataTreeIcon);
        common.waitUntilElementToBeClickable(editValuationData);
        common.jsClick(editValuationData);

        common.type(valuationDummyField,"Val2");

        common.jsClick(valuationDataTreeIcon);

        common.pause(15);
        common.log("finding all Storage data");
        selectedStorage = verifyPlantValuationAndStorageData(softAssert, storageDataTreeIcon).split(" -- ")[0].trim();
        common.jsClick(storageDataTreeIcon);
        common.pause(10);

        if (!common.isElementDisplayed(editStorageLocation)){
            common.jsClick(storageDataTreeIcon);
            common.pause(10);
        }
        common.waitUntilElementToBeClickable(editStorageLocation);
        common.jsClick(editStorageLocation);

        updatedValueForBinField = "BIN 4";
        common.waitUntilElementToBeVisible(storageBin);
        storageBin.clear();
        common.findElementBy(storageBin, "finding storage bing field and sending string as BIN 1").sendKeys(updatedValueForBinField);
        common.pause(10);

        //saving the record after
        common.waitUntilElementToBeVisible(approveButton);
        common.jsClick(approveButton);
        common.log("finding save button and click on it with all field");
        common.pause(30);

        common.waitUntilElementToBeVisible(dataTab);
        common.waitUntilElementToBeClickable(dataTab);
        dataTab.click();
        common.log("Data tab verified");

    }

    public void verifyProcessLogForChangAndUpdateInHierarchy(SoftAssert softAssert, String recordNumber) {
        openProcessLog(softAssert, recordNumber);

        if (common.isElementDisplayed(fieldNameHeader)) {
            //checking header data
            common.waitUntilElementToBeVisible(fieldNameHeader);
            common.findElementBy(fieldNameHeader, "Field Name header is available");
            common.findElementBy(beforeChangeHeader, "Before Change header is available");
            common.findElementBy(afterChangeHeader, "After Change header is available");
            String str1[] = {"Field name", "Before change", "After change"};

            List<WebElement> allChangedHeaderField = driver.findElements(By.xpath("//div[3]/table[1]/tbody[1]/tr"));
            int allChangedHeaderFieldSize = allChangedHeaderField.size();

            for (int k = 0; k < allChangedHeaderFieldSize; k++) {
                for (int i = 0; i < str1.length; i++) {
                    int j = i + 1;
                    WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[" + (k + 1) + "]" + "/td[" + j + "]"));
                    if (common.isElementDisplayed(records)) {
                        String str = common.findElement(records).getText();
                        common.log(str1[i] + ":" + str);

                        if (k == 0 && j == 3) {
                            common.log("after change value  --> " + str + "   --> variable have value  --> " + selectedvolumeUnitField);
                            softAssert.assertEquals(str, selectedvolumeUnitField, "asserting filled header data is coming properly. On ui -> " + str);

                        }
                    }

                }
            }

        }


        common.waitUntilElementToBeVisible(expandHeaderDataProcessLog);
        common.findElementBy(expandHeaderDataProcessLog, "finding expand button for header data in change log").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(expandPlantDataProcessLog);
        common.findElementBy(expandPlantDataProcessLog, "finding expand icon for plant data in process log").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(plantCodeInprocessLog);
        WebElement selectedPlantInProcessLog = common.findElementBy(plantCodeInprocessLog, "finding selected or changed plant in process log");
        String[] selectedPlantCodeAndText = selectedPlantInProcessLog.getText().split("\n");
        String selectedPlantCode = selectedPlantCodeAndText[selectedPlantCodeAndText.length - 1].trim();
        common.log("selected plant is coming in process log  -> " + selectedPlantCode);

        softAssert.assertEquals(selectedPlantCode, selectedPlantForUpdate, "asserting only selected plant is coming in process log");
        common.pause(10);
        selectedPlantInProcessLog.click();

        common.pause(25);

        common.waitUntilElementToBeVisible(fieldNameHeader);
        common.findElementBy(fieldNameHeader, "Field Name header is available");
        common.findElementBy(beforeChangeHeader, "Before Change header is available");
        common.findElementBy(afterChangeHeader, "After Change header is available");
        String str1[] = {"Field name", "Before change", "After change"};

        List<WebElement> allChangedPlantField = driver.findElements(By.xpath("//div[3]/table[1]/tbody[1]/tr"));
        int allChangedPlantFieldSize = allChangedPlantField.size();

        for (int k = 0; k < allChangedPlantFieldSize; k++) {
            for (int i = 0; i < str1.length; i++) {
                int j = i + 1;
                WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[" + (k + 1) + "]" + "/td[" + j + "]"));
                if (common.isElementDisplayed(records)) {
                    String str = common.findElement(records).getText();
                    common.log(str1[i] + ":" + str);

                    if (j == 3) {
                        softAssert.assertEquals(str, avaibilityCheckUpdatedValue, "asserting filled plant data is coming properly. On ui -> " + str);
                    }
                }

            }
        }


//		valuation data change log verification;
        driver.findElement(By.xpath("(//lib-text-line[normalize-space()='" + selectedPlantCode + "'])[1]//..//mat-icon")).click();
//		for static
//		common.waitUntilElementToBeVisible(expand0001HierarchyProcessLog);
//		common.findElementBy(expand0001HierarchyProcessLog, "clicking on expand icon for selected plant").click();
        common.pause(10);

        common.waitUntilElementToBeVisible(expandValuationDataProcessLog);
        common.jsClick(expandValuationDataProcessLog);
        common.log("Finding and clicking on expand icon for valuation data");
        common.pause(10);

        common.waitUntilElementToBeVisible(valuationCodeInProcessLog);
        WebElement selectedValuationInProcessLog = common.findElementBy(valuationCodeInProcessLog, "finding selected valuation data code and text in process log");
        String[] selectedValuationCodeAndText = selectedValuationInProcessLog.getText().split("\n");
        String selectedValuationCode = selectedValuationCodeAndText[selectedValuationCodeAndText.length - 1].trim();
        common.log("selected valuation is coming in process log -> " + selectedValuationCode);

//		softAssert.assertEquals(selectedValuationCode, "01", "asserting only selected plant is coming in process log");


        softAssert.assertEquals(selectedValuationCode, selectedValuation, "asserting only selected valuation is coming in process log");

        common.pause(10);
        selectedValuationInProcessLog.click();
        common.pause(10);

        common.waitUntilElementToBeVisible(expandStorageDataProcessLog);
        common.jsClick(expandStorageDataProcessLog);
        common.log("Finding and clicking on storage data expand icon in change log");

        common.waitUntilElementToBeVisible(storageCodeInProcessLog);
        WebElement selectedStorageInProcessLog = common.findElementBy(storageCodeInProcessLog, "finding selected storage and code in process log");
        String[] selectedStorageCodeAndText = selectedStorageInProcessLog.getText().split("\n");
        String selectedStorageCode = selectedStorageCodeAndText[selectedStorageCodeAndText.length - 1].trim();
        common.log("selected storage is coming in process log -> " + selectedStorageCode);

//		softAssert.assertEquals(selectedStorageCode, selectedStorage, "asserting only selected plant is coming in process log");

        softAssert.assertEquals(selectedStorageCode, selectedStorage, "asserting only selected storage is coming in process log");

        common.jsClick(closeIcoForViewChange);
        common.pause(10);
        common.jsClick(closeIconForProcessLog);
        common.pause(5);

    }

}
