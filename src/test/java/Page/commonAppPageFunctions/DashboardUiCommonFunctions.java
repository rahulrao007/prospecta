package Page.commonAppPageFunctions;

import Utils.Common;
import Utils.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class DashboardUiCommonFunctions extends Locators {

    Common common;

    public DashboardUiCommonFunctions(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }

    public void navigateToDashboard(String dashboardName) {
        common.log("Click on Dashboards tab");
        common.waitUntilElementToBeVisible(dashboardTab);
        common.jsClick(dashboardTab);
        common.jsClick(dashboardTab);

        common.log("Search Automation Dashboard dashboard");
        common.waitUntilElementToBeVisible(searchBoxForDashboard);
        common.type(searchBoxForDashboard, dashboardName);

        WebElement dynamicXpathOfDashboardName = driver.findElement(By.xpath("//p[normalize-space()='"+dashboardName+"']"));

        common.log("Select Automation Dashboard option");
        common.waitUntilElementToBeVisible(dynamicXpathOfDashboardName);
        common.jsClick(dynamicXpathOfDashboardName);
    }


}
