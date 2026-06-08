package Page;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Properties;

import static org.testng.Assert.assertEquals;

public class ProcessLog extends Locators {
    Common common;
    Properties obj = new Properties();
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    CreationOfParentWithChild creationOfParentWithChild;


    public ProcessLog(WebDriver driver) throws FileNotFoundException {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        creationOfParentWithChild = new CreationOfParentWithChild();

    }

    public void verify_View_Process_Log_Popup() throws Exception {
        common.pause(5);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);

        common.log("Click on Material master from left nav");

        common.waitUntilElementToBeVisible(search);
        common.log("search for material master");
        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(materialMasterHeader);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
        common.pause(10);
        common.findElementBy(viewPLog, "Select view process log option").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
    }

    /**
     * Process log: verify That User Is Able To View Email Logs When Email Notification Is Configured
     */
    public void verify_That_User_Is_Able_To_View_Email_Logs_In_Process_Log() throws Exception {
        verify_View_Process_Log_Popup();
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            common.findElement(processLogTitle).click();

            common.pause(10);
            String status = common.findElement(statusCom).getText();
            common.log("Process Log Status is : " + status);
            assertEquals(status, "COMPLETED");

            common.log("Click on view email logs");
            common.findElement(viewEmailLogs).click();
            common.pause(5);
            common.waitUntilElementToBeVisible(viewDetailsHeader);
            

            List<WebElement> eleColumns = driver.findElements(By.xpath("(//tr[@role='row'])[1]//th"));
            common.log("Columns in email logs page : >>");
            for (WebElement e : eleColumns) {
                common.log(e.getText());
                common.log(e.getText());
            }

            if (common.isElementDisplayed(emailRecords)) {
                List<WebElement> emailRecords = driver.findElements(By.xpath(String.valueOf(firstRecordOfEmailLogs)));

                for (WebElement e : emailRecords) {
                    common.log("First record is displaying : >>" + e.getText());
                }
            }
            common.pause(5);
            common.log("Close View email logs page ");
            common.jsClick(crossIconViewEmailLogs);

            common.log("Close View process log page ");
            common.waitUntilElementToBeVisible(closeIconForProcessLog);
            common.jsClick(closeIconForProcessLog);
        } else {
            String strProcessLog = common.findElementBy(processLogs, "Getting logs from view process log").getText();
            common.log("View process log: " + strProcessLog);
        }
    }

    /**
     * Process log: verify Tooltip Is Visible For Comment Icon In Side Sheet
     */
    public void verify_Tooltip_Is_Visible_For_Comment_Icon_In_Side_Sheet() throws Exception {
        verify_View_Process_Log_Popup();
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is :" + pLog);

            String strComment = common.findElement(commentIconProcessLog).getAttribute("libtooltip");
            common.log("Comment tooltip :" + strComment);

            common.findElementBy(commentIconProcessLog, "Click on comment icon").click();

            common.waitUntilElementToBeVisible(chatBoxComment);
            common.findElementBy(chatBoxComment, "Verified chat box");
        } else {
            String strProcessLog = common.findElementBy(processLogs, "Getting logs from view process log").getText();
            common.log("View process log: " + strProcessLog);
        }
    }

    /**
     * Process log: verify Tooltip Is Visible For External Icon In Sidesheet
     */
    public void verify_Tooltip_Is_Visible_For_External_Icon_In_Sidesheet() throws Exception {
        verify_View_Process_Log_Popup();
        if (common.isElementDisplayed(processLogTitle)) {
            common.waitUntilElementToBeVisible(processLogTitle);
            String pLog = common.findElement(processLogTitle).getText();
            common.log("Process Log Title is : " + pLog);

            String strExternalICon = common.findElement(externalIcon).getAttribute("libtooltip");
            common.log("External Icon tooltip : " + strExternalICon);

            common.findElementBy(externalIcon, "Click on External icon").click();
        } else {
            String strProcessLog = common.findElementBy(processLogs, "Getting logs from view process log").getText();
            common.log("View process log: " + strProcessLog);
        }
    }

    /**
     * Process log: verify User Is Able To View The View Integration Log
     */
    public void verify_User_Is_Able_To_View_The_View_Integration_Log() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);

        common.log("Click on Material master from left nav");

        common.waitUntilElementToBeVisible(search);
        common.type(search, "Material Master");
        common.waitUntilElementToBeVisible(materialMaster);
        common.findElement(materialMaster).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        common.waitUntilElementToBeVisible(filterIcon);

        common.findElementBy(filterIcon, "Click on Filter icon").click();
        common.pause(10);
        common.waitUntilElementToBeVisible(sapMaterialNumberFilter);
        common.log("Click on SAP Material Number tab");
        common.jsClick(sapMaterialNumberFilter);

        common.pause(10);
        common.findElement(sapMaterialNumberInputField).click();
        common.findElementBy(sapMaterialNumberInputField, "Enter value in textarea : 000").sendKeys("000");
        common.findElement(sapMaterialNumberInputField).sendKeys(Keys.ENTER);
        common.pause(5);

        common.findElementBy(applyFilterButton, "Click on apply button").click();
        common.pause(10);

        if(common.isElementDisplayed(firstValueMaterialMaster)) {
            String strFirstValue = common.findElement(firstValueMaterialMaster).getText();
            common.log("First value of Material master table: " + strFirstValue);

            common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();
            common.waitUntilElementToBeVisible(viewPLog);
            common.findElementBy(viewPLog, "Select view process log option").click();
            common.pause(10);

            if (common.isElementDisplayed(processLogTitle)) {
                common.waitUntilElementToBeVisible(processLogTitle);
                String pLog = common.findElement(processLogTitle).getText();
                common.log("Process Log Title is : " + pLog);
                common.findElementBy(processLogTitle, "Expand Process log").click();
            } else {
                String strProcessLog = common.findElementBy(processLogs, "Getting logs from view process log").getText();
                common.log("View process log: " + strProcessLog);
            }
            for (int i = 1; i <= 3; i++) {
                if (common.isElementDisplayed(viewIntegrationLogs)) {
                    common.findElementBy(viewIntegrationLogs, "Click on View Integration Logs").click();
                    common.waitUntilElementToBeVisible(integrationLogsHeader);
                    common.findElementBy(integrationLogsHeader, "Integration Logs header verified");
                    common.pause(5);
                    common.log("close Integration Logs view");
                    common.jsClick(closeIntegrationLogsView);
                    common.pause(5);
                    common.log("Close Process log view");
                    common.jsClick(closeIconForProcessLog);
                    break;
                } else {
                    common.findElementBy(closeIconForProcessLog, "Close Process log view").click();
                    WebElement nextRecord = driver.findElement(By.xpath("//tbody/tr[1]/td[" + i + "]//..//button//span//mat-icon"));
                    common.findElementBy(nextRecord, "Click on action icon for next record").click();

                    common.waitUntilElementToBeVisible(viewPLog);
                    common.findElementBy(viewPLog, "Select view process log option").click();
                    common.pause(10);

                    if (common.isElementDisplayed(processLogTitle)) {
                        common.waitUntilElementToBeVisible(processLogTitle);
                        String pLog = common.findElement(processLogTitle).getText();
                        common.log("Process Log Title is :" + pLog);
                        common.findElementBy(processLogTitle, "Expand Process log").click();
                    } else {
                        String strProcessLog = common.findElementBy(processLogs, "Getting logs from view process log").getText();
                        common.log("View process log: " + strProcessLog);
                    }
                }
            }
        }
        else {
            common.log("'Nothing to see here' message appear");
        }
    }
    /**
     * verify Classification Data Changes Maintained In The Process_Log
     */
    public void verify_Classification_Data_Changes_Maintained_In_The_Process_Log() {
        common.waitUntilElementToBeVisible(dataTab);
        common.findElementBy(dataTab, "Click on Data tab").click();
        common.pause(5);
        common.findElement(dataTab).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(materialMaster);
        common.log("Click on Material master from left nav");
        common.findElement(materialMaster).click();
        common.pause(10);
        common.waitUntilElementToBeVisible(viewDropDownIcon);
        if (!common.isElementDisplayed(defaultView)) {
            common.findElementBy(viewDropDownIcon, "Click on view dropdown icon").click();
            common.pause(2);
            common.findElementBy(defaultViewOption, "Click on Default view option").click();
            common.pause(10);
        }
        String materialMasterNumber = common.findElement(materialMasterNum).getText();
        common.log("Material master number is : " + materialMasterNumber);
        common.log("Set filter status as a system");
        common.findElement(statusFilter).sendKeys("System");
        common.pause(10);
        common.findElement(actionIconForFirstValue).click();

        common.log("Click on edit");
        common.findElement(edit).click();
        common.pause(10);

        if (common.isElementDisplayed(sequentialMaterialOption)) {
            common.findElementBy(sequentialMaterialOption, "Click on Sequential Material option").click();
            common.waitUntilElementToBeVisible(unitOfWeightFieldInputField);
            common.findElementBy(unitOfWeightFieldInputField, "Click on Unit Of Weight field").click();
            common.jsClick(unitOfWeightFieldInputField);
            common.waitUntilElementToBeVisible(dropValue1);
            common.findElementBy(dropValue1, "Select first option").click();

        } else {
            common.log("Click on material master workflow role");
            common.findElement(materialMasterRoleValue).click();
            common.pause(10);
            common.waitUntilElementToBeVisible(headerData);
            common.pause(10);

            common.log("Select Industry Sector");
            common.waitUntilElementToBeVisible(industrySec);
            common.findElement(industrySec).click();
            common.pause(5);
            common.findElement(dropValue).click();

            common.findElementBy(plusStorageData, "Click on plus icon for Storage Data hierarchy");

            common.findElementBy(firstOptionStorageData, "Select first option for Storage Data hierarchy");

            common.findElementBy(applyFilterButton, "Click on apply button");
            common.pause(5);
        }
        common.log("Click on save button");
        common.waitUntilElementToBeVisible(uSaveBtn);
        common.findElement(uSaveBtn).click();
        common.pause(3);
        String strMessage = common.waitUntilElementToBeVisible(successMessageToast).getText();
        common.log("Message display: "+strMessage);

        //if duplicate record appear then click on continue and something went occurred then refresh page and submit again
        if (common.isDisplayed(duplicateRecordHeader) == true) {

            common.log("Duplicate records");
            common.findElement(continueDuplicateRecord).click();
        } else {

            common.log("No duplicate records");
        }
        if (common.isElementDisplayed(errorMessage)) {

            common.log("Showing mandatory error");
            List<WebElement> webElements = driver.findElements(By.xpath("//p[@class='small ng-star-inserted']"));

            for (WebElement e : webElements) {
                common.log("Error: " + e.getText());
            }
            common.refreshPage();
            common.pause(10);
            common.findElement(industrySec).click();
            common.pause(5);

            common.findElement(dropValue).click();
            common.pause(5);
            common.log("Click on save button");
            common.findElement(uSaveBtn).click();
            common.pause(10);
        } else {

            common.log("No Something went error");
        }
        
        common.waitUntilElementToBeVisible(actionIconForFirstValue);
        common.findElement(actionIconForFirstValue).click();

        common.log("Click on view Process log");
        common.waitUntilElementToBeVisible(viewProcessLogOption);
        common.findElement(viewProcessLogOption).click();
        common.pause(5);

        common.waitUntilElementToBeVisible(processLogStatus);
        String viewProcessLog = common.findElement(processLogStatus).getText();
        common.log("View Process log =>>" + viewProcessLog);
        common.findElement(processLogTitle).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(statusCom);
        String status = common.findElement(statusCom).getText();
        common.log("Process Log Status is : " + status);
        assertEquals(status, "COMPLETED");
        common.pause(10);
        common.log("Click on view change");
        common.findElement(completedViewProcessLog).click();
        common.pause(10);

        common.waitUntilElementToBeVisible(headerData);
        Boolean header = common.findElement(headerData).isDisplayed();
        common.log("Title is Header data : >>" + header);

        common.waitUntilElementToBeVisible(fieldNameHeader);
        common.findElementBy(fieldNameHeader, "Field Name header is available");
        common.findElementBy(beforeChangeHeader, "Before Change header is available");
        common.findElementBy(afterChangeHeader, "After Change header is available");
        String str1[] = {"Field name", "Before change", "After change"};

        //this loop will fetch one by one data from field name, before change, after change
        for (int i = 0; i < str1.length; i++) {
            int j = i + 1;
            WebElement records = driver.findElement(By.xpath("//div[3]/table[1]/tbody[1]/tr[1]/td[" + j + "]"));
            if (common.isElementDisplayed(records)) {
                String str = common.findElement(records).getText();
                common.log(str1[i] + ":" + str);
            }
        }

        common.findElementBy(closeIcoForViewChange, "Click on close icon for view change").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.findElementBy(instanceDiagramIcon, "Click on Instance Diagram icon").click();
        common.waitUntilElementToBeVisible(processFlowHeader);
        common.findElementBy(instanceDiagramImage, "Instance diagram verified");
        common.pause(5);
        common.findElementBy(closeIconProcessFlow, "Close Process flow page").click();
        common.waitUntilElementToBeVisible(closeIconForProcessLog);
        common.findElementBy(viewPotentialOwner, "Click on View link text in Potential Owner column").click();
        common.pause(10);
        List<WebElement> ele = driver.findElements(By.xpath("//div[@role='menu']//div//div[@role='menuitem']"));
        common.log("List of potential owner displaying :");
        for (WebElement e : ele) {
            common.log(e.getText());
        }
    }
    
    public String view_header_and_classfication_process_log_at_initiator(SoftAssert softAssert) throws Exception {
		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.waitUntilElementToBeVisible(closeIconForProcessLog);
		String pLog = null;

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitle).click();

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(completedViewProcessLogViewChanges);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			// Material group before
			common.waitUntilElementToBeVisible(materialGroupBefore);
			common.log("Verifying Material Group value  shown correct in forms Before");
			softAssert.assertEquals(common.findElement(materialGroupBefore).getText(),
					creationOfParentWithChild.getMaterialGroup(),
					"Before Material Group value  in form " + common.findElement(materialGroupBefore).getText());

			// Material Group after
			common.log("Verifying Material Group value shown correct in forms After");
			softAssert.assertEquals(common.findElement(materialGroupAfter).getText(),
					creationOfParentWithChild.getMaterialGroup(),
					"After Material Group in form " + common.findElement(materialGroupAfter).getText());

			// Material type before
			common.waitUntilElementToBeVisible(materialTypeBefore);
			common.log("Verifying Material Type value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(materialTypeBefore).getText(),
					creationOfParentWithChild.getMaterialType(),
					"Before Material Type value  in form " + common.findElement(materialTypeBefore).getText());

			// Material type after
			common.log("Verifying Material Type value shown correct in forms After");
			softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),
					creationOfParentWithChild.getMaterialType(),
					"After Material Type in form " + common.findElement(materialGroupAfter).getText());

			// Price before
			common.log("Verifying Price value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(priceBefore).getText(), creationOfParentWithChild.getPrice(),
					"Before price in form " + common.findElement(priceBefore).getText());

			// Price after
			common.log("Verifying Price value shown correct in forms After");
			softAssert.assertEquals(common.findElement(priceAfter).getText(), creationOfParentWithChild.getPrice(),
					"After Material Group in form " + common.findElement(priceAfter).getText());

			common.log("Click on Classification Data header");
			common.jsClick(classificationDataHeader);

			common.waitUntilElementToBeVisible(extractClassificationdataButton);
			common.log("Click to Extract Attribute data details");
			common.jsClick(extractClassificationdataButton);
			common.pause(15);

			// before width
			common.log("Verifying width shown correct in forms Before");
			softAssert.assertEquals(common.findElement(widthBefore).getText(), "",
					"Before width in form " + common.findElement(widthBefore).getText());

			// after width
			common.log("Verifying width shown correct in forms After");
			softAssert.assertEquals(common.findElement(widthAfter).getText(),
					creationOfParentWithChild.getInitialWidthValue(),
					"After width in form " + common.findElement(widthAfter).getText());

			// before type
			common.log("Verifying type shown correct in forms Before");
			softAssert.assertEquals(common.findElement(typeBefore).getText(), "",
					"Before type in form " + common.findElement(typeBefore).getText());

			// after type
			common.log("Verifying type shown correct in forms After");
			softAssert.assertEquals(common.findElement(typeAfter).getText(),
					creationOfParentWithChild.getAttributeColor(),
					"After type in form " + common.findElement(typeAfter).getText());
//Commented because Length field is not showing in process logs
//			// before length
//			common.log("Verifying length shown correct in forms Before");
//			softAssert.assertEquals(common.findElement(lengthBefore).getText(), "",
//					"Before length in form " + common.findElement(lengthBefore).getText());
//
//			// after length
//			common.log("Verifying length shown correct in forms After");
//			softAssert.assertEquals(common.findElement(lengthAfter).getText(),
//					creationOfParentWithChild.getAttributeColor(),
//					"After length in form " + common.findElement(lengthAfter).getText());
//			common.pause(20);

			common.log("Close View details page ");
			common.jsClick(viewDetailes);
			common.pause(10);

			common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
			common.log("Click to Extract Attribute data details");
			common.jsClick(extractClassificationdataButtonAfterEdit);
			common.pause(20);

			// before number rows
            if (common.isElementDisplayed(numberOfRowsBefore)) {
                common.log("Verifying number of rows shown correct in forms Before");
                softAssert.assertEquals(common.findElement(numberOfRowsBefore).getText(), "",
                        "Before number of rows in form " + common.findElement(numberOfRowsBefore).getText());

                // after number rows
                common.log("Verifying number of rows shown correct in forms After");
                softAssert.assertEquals(common.findElement(numberOfRowsAfter).getText(),
                        creationOfParentWithChild.getNoOfRows(),
                        "After number of rows in form " + common.findElement(numberOfRowsAfter).getText());
            }

			// before types
            if (common.isElementDisplayed(typesBefore)) {
                common.log("Verifying type shown correct in forms Before");
                softAssert.assertEquals(common.findElement(typesBefore).getText(), "",
                        "Before type in form " + common.findElement(typesBefore).getText());

                // after types
                common.log("Verifying type shown correct in forms After");
                softAssert.assertEquals(common.findElement(typesAfter).getText(), creationOfParentWithChild.getType(),
                        "After type in form " + common.findElement(typesAfter).getText());
            }

			// before certificatio/standard
            if (common.isElementDisplayed(certificationBefore)) {
                common.log("Verifying certificatio/standard shown correct in forms Before");
                softAssert.assertEquals(common.findElement(certificationBefore).getText(), "",
                        "Before length in form " + common.findElement(certificationBefore).getText());

                // after certification/standard
                common.log("Verifying certificatio/standard shown correct in forms After");
                softAssert.assertEquals(common.findElement(certificationAfter).getText(),
                        creationOfParentWithChild.getCertification(),
                        "After length in form " + common.findElement(certificationAfter).getText());
            }
			common.log("Close View detailes page ");
			common.jsClick(viewDetailes);
			common.pause(10);

			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			common.pause(10);

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);

		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
		return pLog;
	}
	
	public String view_header_and_classfication_process_log_at_(SoftAssert softAssert)throws Exception {
		common.waitUntilElementToBeVisible(actionIconForFirstValue);
		common.findElementBy(actionIconForFirstValue, "Click on first value action icon").click();

		common.waitUntilElementToBeVisible(viewPLog);
		common.findElementBy(viewPLog, "Select view process log option").click();
		common.waitUntilElementToBeVisible(closeIconForProcessLog);
		String pLog = null;

		common.pause(15);
		if (common.isElementDisplayed(processLogTitle)) {
			common.waitUntilElementToBeVisible(processLogTitle);
			pLog = common.findElement(processLogTitle).getText();
			common.log("Process Log Title is : " + pLog);

			common.findElement(processLogTitle).click();

			common.pause(5);
			String status = common.findElement(statusReady).getText();
			common.log("Process Log Status is : " + status);
			softAssert.assertEquals(status, "READY");

			common.log("Click on view change");
			common.jsClick(completedViewProcessLogViewChanges);
			// common.pause(15);
			Boolean header = common.isElementDisplayed(headerData);
			common.log("Title is Header data :  >>" + header);

			// Material group before
			common.waitUntilElementToBeVisible(materialGroupBefore);
			common.log("Verifying Material Group value  shown correct in forms Before");
			softAssert.assertEquals(common.findElement(materialGroupBefore).getText(),
					creationOfParentWithChild.getMaterialGroup(),
					"Before Material Group value  in form " + common.findElement(materialGroupBefore).getText());

			// Material Group after
			common.log("Verifying Material Group value shown correct in forms After");
			softAssert.assertEquals(common.findElement(materialGroupAfter).getText(),
					creationOfParentWithChild.getMaterialGroup(),
					"After Material Group in form " + common.findElement(materialGroupAfter).getText());

			// Material type before
			common.waitUntilElementToBeVisible(materialTypeBefore);
			common.log("Verifying Material Type value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(materialTypeBefore).getText(),
					creationOfParentWithChild.getMaterialType(),
					"Before Material Type value  in form " + common.findElement(materialTypeBefore).getText());

			// Material type after
			common.log("Verifying Material Type value shown correct in forms After");
			softAssert.assertEquals(common.findElement(materialTypeAfter).getText(),
					creationOfParentWithChild.getMaterialType(),
					"After Material Type in form " + common.findElement(materialGroupAfter).getText());

			// Price before
			common.log("Verifying Price value shown Empty in forms Before");
			softAssert.assertEquals(common.findElement(priceBefore).getText(), creationOfParentWithChild.getPrice(),
					"Before price in form " + common.findElement(priceBefore).getText());

			// Price after
			common.log("Verifying Price value shown correct in forms After");
			softAssert.assertEquals(common.findElement(priceAfter).getText(), creationOfParentWithChild.getPrice(),
					"After Material Group in form " + common.findElement(priceAfter).getText());

			common.log("Click on Classification Data header");
			common.jsClick(classificationDataHeader);

			common.waitUntilElementToBeVisible(extractClassificationdataButton);
			common.log("Click to Extract Attribute data details");
			common.jsClick(extractClassificationdataButton);
			common.pause(15);

			// before width
			common.log("Verifying width shown correct in forms Before");
			softAssert.assertEquals(common.findElement(widthBefore).getText(), "",
					"Before width in form " + common.findElement(widthBefore).getText());

			// after width
			common.log("Verifying width shown correct in forms After");
			softAssert.assertEquals(common.findElement(widthAfter).getText(),
					creationOfParentWithChild.getInitialWidthValue(),
					"After width in form " + common.findElement(widthAfter).getText());

			// before type
			common.log("Verifying type shown correct in forms Before");
			softAssert.assertEquals(common.findElement(typeBefore).getText(), "",
					"Before type in form " + common.findElement(typeBefore).getText());

			// after type
			common.log("Verifying type shown correct in forms After");
			softAssert.assertEquals(common.findElement(typeAfter).getText(),
					creationOfParentWithChild.getAttributeColor(),
					"After type in form " + common.findElement(typeAfter).getText());

			// before length
			common.log("Verifying length shown correct in forms Before");
			softAssert.assertEquals(common.findElement(lengthBefore).getText(), "",
					"Before length in form " + common.findElement(lengthBefore).getText());

			// after length
			common.log("Verifying length shown correct in forms After");
			softAssert.assertEquals(common.findElement(lengthAfter).getText(),
					creationOfParentWithChild.getAttributeColor(),
					"After length in form " + common.findElement(lengthAfter).getText());
			common.pause(10);

			common.log("Close View detailes page ");
			common.jsClick(viewDetailes);
			common.pause(10);

			common.waitUntilElementToBeVisible(extractClassificationdataButtonAfterEdit);
			common.log("Click to Extarct Attribute data details");
			common.jsClick(extractClassificationdataButtonAfterEdit);
			common.pause(15);

			// before number rows
			common.log("Verifying number of rows shown correct in forms Before");
			softAssert.assertEquals(common.findElement(numberOfRowsBefore).getText(), "",
					"Before number of rows in form " + common.findElement(numberOfRowsBefore).getText());

			// after number rows
			common.log("Verifying number of rows shown correct in forms After");
			softAssert.assertEquals(common.findElement(numberOfRowsAfter).getText(),
					creationOfParentWithChild.getNoOfRows(),
					"After number of rows in form " + common.findElement(numberOfRowsAfter).getText());

			// before types
			common.log("Verifying type shown correct in forms Before");
			softAssert.assertEquals(common.findElement(typesBefore).getText(), "",
					"Before type in form " + common.findElement(typesBefore).getText());

			// after types
			common.log("Verifying type shown correct in forms After");
			softAssert.assertEquals(common.findElement(typesAfter).getText(), creationOfParentWithChild.getType(),
					"After type in form " + common.findElement(typesAfter).getText());

			// before certificatio/standard
			common.log("Verifying certificatio/standard shown correct in forms Before");
			softAssert.assertEquals(common.findElement(certificationBefore).getText(), "",
					"Before length in form " + common.findElement(certificationBefore).getText());

			// after certification/standard
			common.log("Verifying certificatio/standard shown correct in forms After");
			softAssert.assertEquals(common.findElement(certificationAfter).getText(),
					creationOfParentWithChild.getCertification(),
					"After length in form " + common.findElement(certificationAfter).getText());

			common.log("Close View detailes page ");
			common.jsClick(viewDetailes);
			common.pause(10);

			common.log("Close View change page ");
			common.jsClick(closeIcoForViewChange);
			common.pause(10);

			common.log("Close View process log page ");
			common.jsClick(closeIconForProcessLog);
			common.pause(10);

		} else if (common.isElementDisplayed(errorMessage)) {
			String strProcessLog = common.findElementBy(errorMessage, "Getting logs from view process log").getText();
			common.log("View process log:  " + strProcessLog);
		} else {
			common.log("Blank page appear in view process log popup");
			common.findElementBy(closeIconForProcessLog, "Close the process log popup").click();
		}
		return pLog;
	}

}
