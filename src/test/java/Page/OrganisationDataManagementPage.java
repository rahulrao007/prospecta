package Page;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

public class OrganisationDataManagementPage extends Locators {
    Common common;
    Properties obj = new Properties();
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;

    public OrganisationDataManagementPage(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
    }

        public void verifyGridExport(SoftAssert softAssert) throws IOException {


        common.jsClick(downloadExportGridFile);
        String countOfRecordsOnUi = common.waitForElementToBeVisible(countOfRecordsAtSalesTaxGridExport,30).getText().trim();
        int countOfRecordsInIntFormat = Integer.parseInt(countOfRecordsOnUi);
        common.pause(100);
        ArrayList<String>  numberOfRowsInExcelFile=common.getColumnDataFromCSV("./downloads/Sales Tax Grid (Header Data).csv","RECORDNUMBER");
        int numberOfRowsInExcel=numberOfRowsInExcelFile.size();
        softAssert.assertEquals(numberOfRowsInExcel,countOfRecordsInIntFormat,"The count in downloaded excel is different from whats shown on UI. Count on UI : "+countOfRecordsInIntFormat+ " While count in excel is : "+(numberOfRowsInExcel));
        common.checkAndDeleteFileInFolderIfFileNameContains("./downloads", "Sales Tax Grid (Header Data)");

    }
}
