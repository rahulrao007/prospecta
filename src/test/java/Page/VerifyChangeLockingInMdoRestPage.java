package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Entity.PlatformObjectEntity;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHeaders;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class VerifyChangeLockingInMdoRestPage extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    LoginPage loginPage;

    public VerifyChangeLockingInMdoRestPage(WebDriver driver) throws Exception {
        super(driver);
        SoftAssert softAssert = new SoftAssert();
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        loginPage = new LoginPage(driver);
    }

    public void searchFlow() {
        common.waitUntilElementToBeVisible(searchFlowbtn);
        common.waitUntilElementToBeClickable(searchFlowbtn);
        common.findElementBy(searchFlowbtn, "Search Flow").click();
        common.findElement(searchFlowbtn).sendKeys("TestForAutomationDontTouch");
        common.waitUntilElementToBeClickable(testForAutomationDontTouchFlow);
        common.findElementBy(testForAutomationDontTouchFlow, "Click on flow").click();
    }

    public String fillValues() throws Exception {
        common.waitUntilElementToBeClickable(automationNumberField);
        String automationNumber = common.getUniqueNumber_HHmmssddMMyyyy();
        common.findElement(automationNumberField).sendKeys(automationNumber);
        return automationNumber;
    }

    public void clickOnEditFlow() {
        common.waitUntilElementToBeClickable(testForAutomationDontTouchFlow);
        common.findElementBy(testForAutomationDontTouchFlow, "Click on flow").click();
        common.waitUntilElementToBeVisible(saveButtonFilterPopup);
        common.waitUntilElementToBeClickable(saveButtonFilterPopup).click();
        common.waitUntilElementToBeInvisible(validationForApproveRecord);
        common.log("edit the record");
        common.waitUntilElementToBeInvisible(validationForEditRecord);
    }

    public void editTheRecord(String token, String automationNumber, String recordNumber, String payloadName, String apiUrl) throws InterruptedException {
        common.log("<b>Post API started</b>");
        common.startTime();
        common.log("API URL: " + apiUrl);

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(apiUrl);
            httpPost.setHeader(HttpHeaders.AUTHORIZATION, "Bearer " + token);


            String successPayload = new String(Files.readAllBytes(Paths.get(payloadName).toAbsolutePath()));
            JSONObject jsonObject = new JSONObject(successPayload);
            common.log("Original Payload: " + jsonObject.toString(2));  // Log original JSON with indentation


            JSONObject hdvs = jsonObject.getJSONObject("mdoRecordES").getJSONObject("hdvs");


            if (hdvs.has("FLD_568492987")) {
                JSONObject field = hdvs.getJSONObject("FLD_568492987");
                if (field.has("vc") && field.getJSONArray("vc").length() > 0) {
                    JSONObject firstVcObject = field.getJSONArray("vc").getJSONObject(0);
                    firstVcObject.put("c", automationNumber);
                    common.log("Updated Automation Number to: " + automationNumber);
                } else {
                    common.log("Error: 'vc' array in FLD_568492987 is empty or missing.");
                }
            } else {
                common.log("Error: FLD_568492987 not found in the payload.");
            }


            JSONObject controlData = jsonObject.getJSONObject("controlData");
            controlData.put("recordNumber", recordNumber);
            common.log("Updated Record Number to: " + recordNumber);


            common.log("Updated Payload: " + jsonObject.toString(2));


            String jsonBody = jsonObject.toString();
            StringEntity entity = new StringEntity(jsonBody, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);

            common.log("Executing the API request...");
            HttpResponse response = httpClient.execute(httpPost);


            common.log("<b>Status code: " + response.getStatusLine().getStatusCode() + "</b>");
            int expectedStatusCode = 200;
            common.assertTwoValuesAreEqualInt(response.getStatusLine().getStatusCode(), expectedStatusCode);


            HttpEntity responseEntity = response.getEntity();
            if (responseEntity != null) {
                String stringResponse = EntityUtils.toString(responseEntity);
                JSONObject jsonResponse = new JSONObject(stringResponse);
                common.log("Response status: " + jsonResponse.get("status"));
                common.log("Response Body: " + stringResponse);
                common.assertTwoValuesAreEqual(jsonResponse.get("status"), "SUCCESS");
            }
        } catch (IOException e) {
            common.log("Exception occurred: " + e.getMessage());
            e.printStackTrace();
        }

        common.log("<b>Post API completed</b>");
        common.endTime("Post API Response ");

        common.waitUntilElementToBeClickable(systemErrorButton);
        common.findElementBy(systemErrorButton, "Click on system error button").click();
        String dynamicXpath =  "//div[normalize-space()='" + recordNumber +"']/ancestor::tr//span[contains(text(),'We identified some system inconsistencies in flow.')]";
        WebElement openValidation = driver.findElement(By.xpath(dynamicXpath));
        common.waitUntilElementToBeClickable(openValidation);
        common.jsClick(openValidation);
        common.log("validation for active CR is open");
    }

    public void verifyErrorMessage(SoftAssert softAssert) {
        softAssert.assertTrue(common.waitUntilElementToBeVisible(crValidationInSysError).isDisplayed(),"Message not displayed: An active change request exists for the record");
        common.log("an active CR is visible");


    }
}
