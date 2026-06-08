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
import java.util.List;


public class CustomFilterPage extends Locators {

    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;

    LoginPage loginPage;

    public CustomFilterPage(WebDriver driver) throws Exception {
        super(driver);
        SoftAssert softAssert = new SoftAssert();
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        loginPage = new LoginPage(driver);
    }

    public void customFilterDeleted(SoftAssert softAssert) {
        try {
            if (customFilter.isEmpty()) {
                common.log("No custom filters found. Proceeding with the next steps.");
                return;
            }

            int customFilterCount = customFilter.size();
            common.log("Found " + customFilterCount + " custom filters to delete.");

            for (int i = 0; i < customFilterCount; i++) {
                try {
                    if (customFilter.isEmpty()) {
                        common.log("No custom filters left to delete.");
                        break;
                    }

                    common.log("Proceeding Trial");

                    for (int checkCounter = 0; checkCounter < 10; checkCounter++) {
                        common.log("Trial: " + checkCounter);
                        try {
                            if (!customFilter.isEmpty()) {
                                WebElement chip = common.waitForElementToBeVisible(customFilter.get(0), 60);
                                common.waitForElementToBeClickable(chip, 20);
                                common.scrollToElement(chip);
                                common.moveToElement(chip);
                                break;
                            }
                        } catch (org.openqa.selenium.StaleElementReferenceException e) {
                            common.refreshPage();
                            if (!customFilter.isEmpty()) {
                                WebElement chip = common.waitForElementToBeVisible(customFilter.get(0), 60);
                                common.waitForElementToBeClickable(chip, 20);
                                common.scrollToElement(chip);
                                common.moveToElement(chip);
                                break;
                            }
                        }
                    }

                    if (!customFilter.isEmpty()) {
                        common.waitForElementToBeClickable(customFilterThreedot, 60);
                        common.scrollToElement(customFilterThreedot);
                        common.jsClick(customFilterThreedot);

                        common.waitForElementToBeClickable(deleteBtnForCustomFilter, 20).click();
                        common.waitForElementToBeClickable(confirmButton, 20).click();


                        int retryCount = 0;
                        int initialSize = customFilter.size();
                        while (retryCount < 5 && initialSize == customFilter.size()) {
                            common.pause(5);
                            retryCount++;
                        }

                        common.log("Deleted custom filter " + (i + 1) + " of " + customFilterCount);
                    }

                } catch (Exception e) {
                    common.log("Exception caught while deleting custom filter " + (i + 1));
                    e.printStackTrace();
                    break;
                }
            }

            int customFilterCountAfterDeletion = customFilter.size();
            softAssert.assertTrue(customFilterCountAfterDeletion < customFilterCount, "Filters didn't delete!");
            common.log("All custom filters deleted successfully.");

        } catch (Exception e) {
            common.log("Error during custom filter deletion: " + e.getMessage());
        }
    }

    public void createCustomFilter(SoftAssert softAssert) {
        common.waitUntilElementToBeClickable(threeDotIconCustomFilter);
        common.findElementBy(threeDotIconCustomFilter, "Click on three dots for create custom filter").click();
        common.waitUntilElementToBeClickable(createNewFilterbutton);
        common.findElementBy(createNewFilterbutton, "Click on new filter for create custom filter").click();
        common.waitUntilElementToBeClickable(customFilterSave);
        common.findElementBy(customFilterSave, "Click on save").click();
        WebElement errorMessage = common.waitUntilElementToBeVisible(validationCustomFilterDataset);
        String expectedErrorMessage = "Dataset selection is mandatory";
        softAssert = new SoftAssert();
        if (errorMessage != null) {
            String actualErrorMessage = errorMessage.getText();
            common.log("Error message displayed: " + actualErrorMessage);

            softAssert.assertEquals(actualErrorMessage, expectedErrorMessage, "Error message validation failed!");
        } else {
            softAssert.fail("Error message not found on the screen!");
        }

        common.log("Validation of error message completed.");
        common.waitUntilElementToBeClickable(newFolder);
        common.findElementBy(newFolder, "Click on new folder").click();

        newFolder.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        newFolder.sendKeys(Keys.DELETE);
        common.findElement(newFolder).sendKeys("Test automation");

        common.waitUntilElementToBeClickable(checkBoxEqipment);
        common.jsClick(checkBoxEqipment);
        common.waitUntilElementToBeClickable(checkBoxMaterial);
        common.jsClick(checkBoxMaterial);
        common.waitUntilElementToBeClickable(searchFieldDataset);
        common.findElementBy(searchFieldDataset, "Search Fields").click();
        common.findElement(searchFieldDataset).sendKeys("Material Type");
        common.waitUntilElementToBeClickable(materialTypeField);
        common.jsClick(materialTypeField);
        common.log("select Material type");
        common.waitUntilElementToBeClickable(changeRequestStatusFilterSearch);
        common.waitForElementToBeClickable(changeRequestStatusFilterSearch,20).click();
        common.waitForElementToBeClickable(changeRequestStatusFilterSearch,20).sendKeys("ERSA");
        common.waitUntilElementToBeClickable(selectErsa);
        common.jsClick(selectErsa);
        common.log("select ersa");
        changeRequestStatusFilterSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        changeRequestStatusFilterSearch.sendKeys(Keys.DELETE);
        common.findElement(changeRequestStatusFilterSearch).sendKeys("Waste");
        common.waitUntilElementToBeClickable(selectWaste);
        common.jsClick(selectWaste);
        common.log("select waste");
        searchFieldDataset.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        searchFieldDataset.sendKeys(Keys.DELETE);
        common.findElement(searchFieldDataset).sendKeys("Plant");
        common.log("search plant");

        WebElement plantCheckbox = common.findElementBy(PlantCheckobx, "hover on plant");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", plantCheckbox);

        common.log("click on plant");
        common.waitUntilElementToBeClickable(selectPlant);
        common.jsClick(selectPlant);
        common.findElementBy(customFilterSave, "Click on save").click();
        common.waitUntilElementToBeInvisible(createFilterPopupMessage);


    }

    public void editCustomFilter(SoftAssert softAssert) throws InterruptedException {
        common.waitForElementToBeClickable(customFilter.get(0),60);
        WebElement chip = customFilter.get(0);
        common.waitForElementToBeClickable(chip, 20);
        common.scrollToElement(chip);
        common.moveToElement(chip);
        common.scrollToElement(customFilterThreedot);
        common.waitForElementToBeClickable(customFilterThreedot,60);

        common.jsClick(customFilterThreedot);
        common.jsClick(editCustomFilter);
        common.waitUntilElementToBeClickable(newFolder);
        common.findElementBy(newFolder, "Click on new folder").click();
        newFolder.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        newFolder.sendKeys(Keys.DELETE);
        common.findElement(newFolder).sendKeys("Test automation testing");
        common.findElementBy(customFilterSave, "Click on save").click();

        boolean isPopupMessageVisible = common.findElement(editPopupMessage).isDisplayed();

        softAssert.assertTrue(isPopupMessageVisible, "Popup message for filter update should be displayed.");

    }
}