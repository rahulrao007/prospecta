package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.util.*;

public class SummaryPageUiCommonFunctions extends Locators{

	Common common;
    public SummaryPageUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

	public void verifyDataOnSummaryScreenForClassificationClasses(Map<String, List<String>> expectedValues, SoftAssert softAssert) {
		try {

			Set<String> specialCharacteristics = new HashSet<>(Arrays.asList("TIME", "DROPDOWN1", "BUS", "MUG"));
			common.waitForElementToBeVisible(staticClassLocator_FirstClass,80);
			common.pause(40);
			for (Map.Entry<String, List<String>> entry : expectedValues.entrySet()) {
				String characteristicName = entry.getKey();
				List<String> expectedValueList = entry.getValue();

				for (int index = 0; index < expectedValueList.size(); index++) {
					String expectedValue = expectedValueList.get(index);
					String dynamicXPath;
					if (specialCharacteristics.contains(characteristicName)) {
						dynamicXPath = "(//p[normalize-space()='" + characteristicName + "']/../../following-sibling::div//input[contains(@class, 'mat-input-element')])[" + (index + 1) + "]";
					} else {
						dynamicXPath = "(//p[normalize-space()='" + characteristicName + "']/../../following-sibling::div//input[@placeholder='Value'])[" + (index + 1) + "]";
					}
					//common.pause(60);
					WebElement valueField = common.waitForElementToBeVisible(dynamicXPath, 30);
					common.log("Verifying characteristic: " + characteristicName + " (Index: " + index + ") using XPath: " + dynamicXPath);
					String actualValue = valueField.getAttribute("value");
					softAssert.assertEquals(actualValue, expectedValue.trim(), "Mismatch for " + characteristicName + " at index " + index);
					common.log("Verified " + characteristicName + " (Index: " + index + ") -> Expected: '" + expectedValue + "', Found: '" + actualValue + "'");
				}
			}
		} catch (Exception e) {
			common.log("Error verifying data on Approver screen: " + e.getMessage());
		}
	}
    

}