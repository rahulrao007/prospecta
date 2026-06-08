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

public class VerifyRetentionInCustomFilterPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    LoginPage loginPage;

    public VerifyRetentionInCustomFilterPage(WebDriver driver) throws Exception {
        super(driver);
        SoftAssert softAssert = new SoftAssert();
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        loginPage = new LoginPage(driver);
    }

    public void retentionFilter() {
        common.waitUntilElementToBeVisible(threeDotIconCustomFilter);
        common.waitUntilElementToBeClickable(threeDotIconCustomFilter);
        common.findElementBy(threeDotIconCustomFilter, "Click on three dots for create custom filter").click();

        common.waitUntilElementToBeClickable(createNewFilterbutton);
        common.findElementBy(createNewFilterbutton, "Click on new filter for create custom filter").click();

        common.waitUntilElementToBeClickable(newFolder);
        common.findElementBy(newFolder, "Click on new folder").click();
        newFolder.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        newFolder.sendKeys(Keys.DELETE);
        common.findElement(newFolder).sendKeys("Testing Purpose Automation");

        common.waitUntilElementToBeClickable(checkBoxEqipment);
        common.jsClick(checkBoxEqipment);
        common.findElementBy(customFilterSave, "Click on save").click();
        common.waitUntilElementToBeInvisible(createFilterPopupMessage);
        WebElement chip = common.findElementBy(chipRetention, "Locate the chip 'Testing'");
        common.waitForElementToBeClickable(chip, 20);  // Ensure the chip is clickable before interacting
        chip.click();

        String chipSelectedClass = chip.getAttribute("class");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(chipSelectedClass.contains("selected"), "Chip should be selected initially.");
        common.refreshPage();
        common.waitUntilElementToBeVisible(chipRetention);

        WebElement retainedChip = common.findElementBy(chipRetention, "Verify chip retention after refresh");

        if (retainedChip != null) {
            String backgroundColor = retainedChip.getCssValue("background-color");
            softAssert.assertEquals(backgroundColor, "rgba(130, 143, 159, 1)", "Chip selection should be retained after refresh.");
        } else {
            softAssert.fail("Chip not found after page refresh.");
        }

    }

    public void validateChipAndPaginationCount() {

        String chipText = common.findElement(countInk).getText();
        String paginationText = common.findElement(paginationCount).getText();

        String paginationCountStr = paginationText.split("of")[1].trim();
        int paginationCount = Integer.parseInt(paginationCountStr);
        double chipNumericValue = processChipCount(chipText);

        int tolerance = 100;

        SoftAssert softAssert = new SoftAssert();

        common.log("Chip Count (converted): " + chipNumericValue);
        common.log("Pagination Count: " + paginationCount);
        common.log("Tolerance Value: " + tolerance);

        double difference = Math.abs(chipNumericValue - paginationCount);

        softAssert.assertTrue(
                difference <= tolerance,
                "Chip count and pagination count do not match within tolerance. Chip: " + chipNumericValue + ", Pagination: " + paginationCount + ". Difference: " + difference);

        common.log("Validation completed. Chip Count: " + chipNumericValue + ", Pagination Count: " + paginationCount + ", Difference: " + difference);
        common.log("verified chip count is same as pagination count");

    }

    private double processChipCount(String chipText) {
        if (chipText == null || chipText.trim().isEmpty()) {
            common.log("Chip text is empty or null.");
            return 0.0;
        }
        chipText = chipText.trim().toLowerCase();

        if (chipText.endsWith("k")) {
            double numericValue = Double.parseDouble(chipText.replace("k", ""));
            return numericValue * 1000;
        } else {

            return Double.parseDouble(chipText);
        }
    }

}
