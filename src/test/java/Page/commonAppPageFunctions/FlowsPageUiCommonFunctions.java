package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public class FlowsPageUiCommonFunctions extends Locators {

    Common common;

    public FlowsPageUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
    
    public void navigateToFlowPage() {
        common.log("Click on Flows");
        common.waitUntilElementToBeVisible(flowTab);
        flowTab.click();
        common.waitForLoad(driver);

        if (!common.isElementDisplayed(searchFlowField)) {
            common.jsClick(flowTab);
        }
    }
    public void searchAndSelectFlow(String flowName) {
        common.waitUntilElementToBeVisible(searchFlowField);
        common.type(searchFlowField, flowName);
        common.log("Click on searched flow: "+flowName);

        WebElement dynamicXpathFlowName = driver.findElement(By.xpath("//p[normalize-space()='"+flowName+"']"));
        common.waitUntilElementToBeVisible(dynamicXpathFlowName);
        Actions action = new Actions(driver);
        action.moveToElement(dynamicXpathFlowName).click().perform();
    }
}
