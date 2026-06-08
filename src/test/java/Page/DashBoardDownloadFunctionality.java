package Page;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import com.opencsv.exceptions.CsvException;

import Utils.Common;
import Utils.Locators;
import Utils.Enums.Dashboard;;

public class DashBoardDownloadFunctionality extends Locators{

    Common common;

    public DashBoardDownloadFunctionality(WebDriver driver) {
        super(driver);
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
    }
    
    public void verify_That_Dashboard_Download_Functionality_Without_Filter (SoftAssert softAssert,String dashboardName,String widgetName) throws InterruptedException {
    	
    	common.log("Dashboard Download Functionality Without Filter for : " + dashboardName);
    	
    	gotToDashboard();
    	
    	selectdashBoard(dashboardName);
    	
    	common.log("Verified Table "+widgetName);
        
    	String widgetPath = String.format("//h5[normalize-space()='%s']", widgetName);
        
        common.dynamicScrollToElementWithPath(widgetPath);
        
        common.pause(5);
        
        String path = "downloads\\Table DQ.xlsx";
        String osName = System.getProperty("os.name");

        // Print the name of the operating system
        common.log("The operating system is: " + osName);
        dqTableDataCheck(softAssert,path,widgetName,dashboardName,false);
        
        common.pause(30);
        
//        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
//
//        for (int i = 1; i < tabs.size(); i++) {
//            driver.switchTo().window(tabs.get(i));
//            driver.close();
//        }
//
//        driver.switchTo().window(tabs.get(0));
        common.log("Click on home tab");
        common.jsClick(homeTab);
        
        common.pause(20);
        
    }
    
    public void verify_That_Dashboard_Download_Functionality_With_Filter (SoftAssert softAssert,Boolean isError,Boolean isSucess, String dashboardName, String widgetName,Boolean isCsv) throws InterruptedException, CsvException {
    	
    	common.log("Dashboard Download Functionality Without Filter for :"+widgetName);
    	
    	gotToDashboard();
    	
    	selectdashBoard(dashboardName);
        
        if (widgetName.equals("Table DQ")) {
        	common.waitForElementToBeVisible(automationFilterButton, 30);
            common.findElementBy(automationFilterButton, "Click on automation Number filter").click();
            
        	if(isSucess) {
            	common.findElementBy(libChipList, "Sending the filter key REST123456").sendKeys("REST123456",Keys.ENTER);
            } else if (isError) {
            	common.findElementBy(libChipList, "Sending the filter key REST1234567").sendKeys("REST1234567",Keys.ENTER);
            } else {
            	common.findElementBy(libChipList, "Sending the filter key REST12345").sendKeys("REST12345",Keys.ENTER);
            }
        	
        	common.findElementBy(applyButtonFilter, "Click to apply filter").click();
        	
        } else if (widgetName.equals("Table workflow")) {
//        	common.findElementBy(userCreatedFilter, "Click on user created filter");
//        	
//        	common.findElementBy(userCreatedFilterSearchInput, "Sending the user to be searched").sendKeys("ashish.verma@prospecta.com");
//        	
//        	common.pause(15);
        	
        } else if (widgetName.equals("Process log Table")) {
        	common.findElementBy(recievedDateFilter, "Click on received date filter").click();
        	common.pause(10);
        	common.findElementBy(rightArrowLong, "Click on arrow button").click();
        	common.pause(10);
        	common.findElementBy(last7DaysArrowButton, "Click on Last 7 days option radio button").click();
        	common.pause(10);
        	common.findElementBy(applyDatePicker, "Click on apply button").click();
        }
        
        common.pause(30);
        
        common.log("Verified Table "+ widgetName);
        
        String widgetPath = String.format("//h5[normalize-space()='%s']", widgetName);
        
        common.dynamicScrollToElementWithPath(widgetPath);
        
        String firstObject = "";
        
        if (widgetName.equals("Table DQ")) {
        	common.waitForElementToBeVisible(firstObjectNumberTableDQ,30);
        	firstObject = common.findElementBy(firstObjectNumberTableDQ, "Getting first object number").getText();
            common.log("firstObject " + firstObject);
            common.jsClick(objectNumberSearchTableDQ);
            common.waitUntilElementToBeVisible(inputObjectNumber);
            common.findElementBy(inputObjectNumber, "Searching object number").sendKeys(firstObject);
            inputObjectNumber.sendKeys(Keys.ENTER);
            common.jsClick(applyButtonLookupReference);
        } else if (widgetName.equals("Table workflow")) {
        	common.waitForElementToBeVisible(firstObjectNumberTableWorkflow,30);
        	firstObject = common.findElementBy(firstObjectNumberTableWorkflow, "Getting first object number").getText();
            common.log("firstObject " + firstObject);
            common.findElementBy(objectNumberSearchTableWorkflow, "Searching object number").sendKeys(firstObject);
        }
        
        common.pause(30);
        
        List<WebElement> tableData = new ArrayList<>();
        
        if (widgetName.equals("Table DQ")) {
        	tableData = driver.findElements(By.xpath("//lib-text-line//h5[normalize-space()='Table DQ']/../../../mat-card-content//table//tbody//tr"));
        } else if (widgetName.equals("Table workflow")) {
        	tableData = driver.findElements(By.xpath("//lib-text-line//h5[normalize-space()='Table workflow']/../../../mat-card-content//table//tbody//tr"));
        } else if (widgetName.equals("Process log Table")) {
        	tableData = driver.findElements(By.xpath("//lib-text-line//h5[normalize-space()='Process log Table']/../../../mat-card-content//table//tbody//tr"));
        }
                
        List<String[]> allRowsData = new ArrayList<>();

        for(WebElement row : tableData) {
            List<WebElement> allColumnFromEachRow = row.findElements(By.tagName("td"));
            common.waitUntilElementToBeVisible(row);

            String[] rowData = new String[allColumnFromEachRow.size()];

            for(int i = 0; i < allColumnFromEachRow.size(); i++) {
                WebElement column = allColumnFromEachRow.get(i);
                rowData[i] = column.getText();
            }

            String[] newRowData = new String[rowData.length - 1];

            System.arraycopy(rowData, 1, newRowData, 0, newRowData.length);

            rowData = newRowData;
            
            allRowsData.add(rowData);
        }
        
        for (String[] rowData : allRowsData) {
        	for (String cellData : rowData) {
                System.out.print(cellData + " | ");
            }
            System.out.println();
        }

        String path = "";
		
        if (widgetName.equals("Table DQ")) {
        	path = "downloads\\Table DQ.xlsx";
        } else if (widgetName.equals("Table workflow")) {
        	path = "downloads\\Table workflow.csv";
        } else if (widgetName.equals("Process log Table")) {
        	path = "downloads\\Table DQ.csv";
        }
        
        dqTableDataCheckWithFilter(softAssert,path,widgetName,dashboardName,isCsv,isError,isSucess);
        common.log("path of csv: "+path);
//        List<String[]> csvData =  Common.getAllCsvData(path);
////        assert csvData != null;
////        common.log("CSV data: "+csvData.size());
//
//        assert csvData != null;
//        for (String[] row : csvData) {
//            common.log("Row length: "+row.length);
//        	if(row[2] != null) {
//        		String [] newField = row[2].split(".");
//            	row[2] = newField[0]+"%";
//        	}
//            for (int i = 0; i < row.length; i++) {
//            	if(row[0] != null) {
//            		String [] newField = row[i].split("--");
//                	row[i] = newField[0];
//            	}
//            }
//        }
//
//        for (int i = 0; i < csvData.size(); i++) {
//            String[] row = csvData.get(i);
//            for (String field : row) {
//                System.out.print(field + " | ");
//            }
//            System.out.println();
//        }
//
//        common.pause(5);
//
//        boolean isEqual = true;
//
//        System.out.println(csvData.size() + " "+ allRowsData.size());
//        if (csvData.size() == allRowsData.size()) {
//            for (int i = 0; i < csvData.size(); i++) {
//                if( i == 8) {
//                	continue;
//                } else {
//                	String[] arr1 = csvData.get(i);
//                    String[] arr2 = allRowsData.get(i);
//                    if (!Arrays.equals(arr1, arr2)) {
//                        isEqual = false;
//                        break;
//                    }
//                }
//            }
//        } else {
//            isEqual = false;
//        }

        common.refreshPage();
        common.pause(30);
        common.waitUntilElementToBeVisible(dqAndCDEOption);
        common.jsClick(dqAndCDEOption);
        common.pause(50);
        common.waitUntilElementToBeVisible(tableDQLabel);
        common.pause(30);
        if (widgetName.equals("Table DQ")) {
//          softAssert.assertTrue(isEqual, "Both array are same are same for :" + widgetName");
        } else if (widgetName.equals("Table workflow")) {
//          softAssert.assertTrue(isEqual, "Both array are same for :" + widgetName);
        } else if (widgetName.equals("Process log Table")) {
//          softAssert.assertTrue(isEqual, "Both array are same are same for :" + widgetName");
        }
        
//        common.scrollToElement(clearFilterDashboard);
//
//        common.pause(10);
//        common.log("Click to remove all filter");
//        common.jsClick(clearFilterDashboard);
//        common.pause(30);
        
        List<WebElement> filterData = driver.findElements(By.xpath("//div[@class='filters']/pros-filter-facet/div//lib-text-line"));
        
        List<String> values = new ArrayList<>();
        
        int count = 0;
        for (WebElement element : filterData ) {
        	List<WebElement> allLibTextLine = element.findElements(By.tagName("p"));
        	
        	for (WebElement text : allLibTextLine) {
        		String valueText = text.getText();
                common.log("Filter name: "+valueText);
        			if(count%2 !=0) {
        				values.add(valueText);
        			}
        			count++;
                }
        }
        
        values.forEach(value->{
        	softAssert.assertEquals(value, "All");
        });
        
//        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
//
//        for (int i = 1; i < tabs.size(); i++) {
//            driver.switchTo().window(tabs.get(i));
//            driver.close();
//        }
//
//        driver.switchTo().window(tabs.get(0));
        common.pause(5);

        common.log("Click on home tab");
        common.jsClick(homeTab);
        
        common.pause(30);
        
    }

	private void selectdashBoard(String dashboardName) {
		
		common.log("DQ and CDE fields dashboard");
        common.waitUntilElementToBeVisible(searchBoxForDashboard);
        common.type(searchBoxForDashboard, dashboardName);
        common.pause(10);
        common.waitUntilElementToBeVisible(dqAndCDEOption);
        common.jsClick(dqAndCDEOption);
        common.pause(30);
		
	}

	private void dqTableDataCheck(SoftAssert softAssert,String path, String widgetName, String dashboardName,Boolean isCsv) throws InterruptedException {
		
		String directoryPath = "downloads";

        File directory = new File(directoryPath);

        File[] files = directory.listFiles();
        
        if (files.length > 0) {
        	for (File file : files) {
        		if(file.delete()) {
        			common.log("Deleted file :" + file.getAbsolutePath());
        		}
        	}
        }
        
        files = directory.listFiles();
        
        int oldFileLength = files.length;
        
        String paginationTableDQText = "";
        String totalNumberOfRecord = "";
        
        if (common.isElementDisplayed(ruleCategoryFromTableDQ) || common.isElementDisplayed(ruleCategoryFromTableWorkflow)) {
        	
        	if (widgetName.equals("Table DQ")) {
        		paginationTableDQText = paginationTableDQ.getText();
            } else if (widgetName.equals("Table workflow")) {
            	paginationTableDQText = paginationTableWorkflow.getText();
            }
            
            String[] splitedString = paginationTableDQText.split(" ");
            
            totalNumberOfRecord = splitedString[4];
            
            common.log(totalNumberOfRecord);

        }
        
        if (widgetName.equals("Table DQ")) {
        	common.waitUntilElementToBeVisible(tableEllipsIcon);
            common.log("Click on ellipsis Icon for Table DQ");
        	common.jsClick(tableEllipsIcon);
        } else if (widgetName.equals("Table workflow")) {
        	common.waitForElementToBeVisible(tableEllipsIconTableWorkflow, 20);
        	common.findElementBy(tableEllipsIconTableWorkflow, "Click on ellipsis Icon").click();
        } else if (widgetName.equals("Process log Table")) {
        	
        }
        
        common.pause(30);

        if (isCsv) {
        	common.waitUntilElementToBeVisible(downloadCsvButton);

            common.log("Click on csv download button");
            common.jsClick(downloadCsvButton);
            common.pause(10);
        } else {
        	common.waitForElementToBeVisible(downloadXlsxButton, 30);
            
            common.findElementBy(downloadXlsxButton,"Click on xlsx download button").click();
        }
        
        common.waitUntilElementToBeVisible(inputForUserToSendEmail);

        common.findElementBy(inputForUserToSendEmail, "Sending the user").sendKeys("nikhil.prospect@yopmail.com");

        common.pause(20);

        common.jsClick(inputForUserToSendEmail);
        common.pause(5);
        common.findElementBy(inputForUserToSendEmail, "Selecting the user").sendKeys(Keys.DOWN,Keys.ENTER);
        
        common.pause(20);
        
        int oldNumberOfMail = openYopmailAndGetMessageCount("nikhil.prospect@yopmail.com");

        for (int i =0;i<=5;i++) {
            if (!common.isDisplayed(inputForUserToSendEmail)) {
                driver.navigate().back();
                common.pause(20);
            }else {
                break;
            }
        }

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        
     //   driver.switchTo().window(tabs.get(0));

        if (common.isElementDisplayed(closeGenerateDownloadLinkPage)){
            common.log("Close the page generate download link");
            common.jsClick(closeGenerateDownloadLinkPage);
            common.pause(10);

            selectdashBoard(dashboardName);

            if (widgetName.equals("Table DQ")) {
                common.waitUntilElementToBeVisible(tableEllipsIcon);
                common.log("Click on ellipsis Icon for Table DQ");
                common.jsClick(tableEllipsIcon);
            } else if (widgetName.equals("Table workflow")) {
                common.waitForElementToBeVisible(tableEllipsIconTableWorkflow, 20);
                common.findElementBy(tableEllipsIconTableWorkflow, "Click on ellipsis Icon").click();
            } else if (widgetName.equals("Process log Table")) {

            }

            common.pause(10);

            if (isCsv) {
                common.waitUntilElementToBeVisible(downloadCsvButton);

                common.log("Click on csv download button");
                common.jsClick(downloadCsvButton);
                common.pause(10);
            } else {
                common.waitForElementToBeVisible(downloadXlsxButton, 30);

                common.findElementBy(downloadXlsxButton,"Click on xlsx download button").click();
            }

            common.waitUntilElementToBeVisible(inputForUserToSendEmail);

        }

        common.log("Sending the user");
        common.type(inputForUserToSendEmail, "nikhil.prospect@yopmail.com");

        common.waitUntilElementToBeVisible(userNameFilterOp);
        common.jsClick(userNameFilterOp);
        common.log("Select nikhil.prospect@yopmail.com account");

        common.pause(10);

        common.waitUntilElementToBeVisible(confirmButton);
        common.jsClick(confirmButton);
        common.log("Click on perform button.");
        common.pause(10);

        String URl = driver.getCurrentUrl();
        
        checkAndDownloadCsvOrXlsx(oldNumberOfMail,tabs);
        
        tabs = new ArrayList<>(driver.getWindowHandles());

//        driver.switchTo().window(tabs.get(2));
        for (String windowHandle : driver.getWindowHandles()) {
            driver.switchTo().window(windowHandle);
        }
        common.pause(20);
        
        common.waitUntilElementToBeVisible(downloadPage);

        common.waitForElementToBeVisible(downloadStarted,100);
        
        String message = downloadStarted.getText();
        
        common.log("Download text visible. " + message);

        int count = 0;

        while(true) {
            files = directory.listFiles();
            int newFileLength = files.length;
            System.out.println(newFileLength);
            if (newFileLength > oldFileLength || count > 11) {
                break;
            } else {
                common.pause(50);
                count++;
            }
        }

        tabs = new ArrayList<>(driver.getWindowHandles());
        
     //   driver.switchTo().window(tabs.get(0));
        driver.get(URl);
        common.log("Open web url");
        common.pause(30);
        
        int numberOfDataCountInExcel = getCountFromCsv(softAssert,path,totalNumberOfRecord);
        
//        System.out.println(numberOfDataCountInExcel + "Excel count");
        common.log("Excel count: "+numberOfDataCountInExcel);
        
//        softAssert.assertEquals(numberOfDataCountInExcel, Integer.parseInt(totalNumberOfRecord));
		
	}

	private int openYopmailAndGetMessageCount(String email) {
		
//		driver.switchTo().newWindow(WindowType.TAB);
//
//		List<String> tabs = new ArrayList<>(driver.getWindowHandles());
//
//		driver.switchTo().window(tabs.get(1));
        Keys.chord(Keys.META,"t");
        Keys.chord(Keys.CONTROL,"t");

        common.pause(5);

        common.log("Open Yopmail");
        driver.navigate().to("https://yopmail.com"); //2tab
        
        common.pause(10);

        if (driver.findElement(By.xpath("//*[@id='clearbut']")).isDisplayed()){
            driver.findElement(By.xpath("//*[@id='clearbut']")).click();
        }

        WebElement emailInput = driver.findElement(By.xpath("//input[@id='login']"));
        common.pause(10);

        common.waitForElementToBeClickable(driver,emailInput,30);

        emailInput.sendKeys(email);

        driver.findElement(By.xpath("//div[@id='refreshbut']")).click();
        
        boolean isboxNotEmpty = common.isElementDisplayed(yopmailEmptyBoxMessage);
        
        if (!isboxNotEmpty) {
        	common.findElementBy(yopmailThreeDotIcon, "Click on three dot icon").click();
            common.pause(15);

        	common.findElementBy(yopmailClearInboxIcon, "Clear the inbox").click();
            common.pause(15);
            
            Alert alert = driver.switchTo().alert();

            // Get the text of the alert (optional)
            String alertText = alert.getText();
            common.log("Alert Text: " + alertText);

            alert.accept();
        }
        
        int oldNumberOfMail = 0;
		
        return oldNumberOfMail;
	}

	private int getCountFromCsv(SoftAssert softAssert,String path,String totalNumberOfRecord) {
		
		int numberOfDataCountInExcel = Common.getCsvRowCount(path);
        
        return numberOfDataCountInExcel;
		
	}

	private void checkAndDownloadCsvOrXlsx(int oldNumberOfMail, List<String> tabs) {
		
//		driver.switchTo().window(tabs.get(1));
        Keys.chord(Keys.META,"t");
        Keys.chord(Keys.CONTROL,"t");

        driver.navigate().to("https://yopmail.com"); //2tab

        common.pause(10);

        if (driver.findElement(By.xpath("//*[@id='clearbut']")).isDisplayed()){
            driver.findElement(By.xpath("//*[@id='clearbut']")).click();
        }

        WebElement emailInput = driver.findElement(By.xpath("//input[@id='login']"));

        common.pause(10);

        common.waitForElementToBeClickable(driver,emailInput,30);

        emailInput.sendKeys("nikhil.prospect@yopmail.com");
        common.pause(10);

        driver.findElement(By.xpath("//div[@id='refreshbut']")).click();
        common.pause(20);

        try {

            common.pause(10);
            
            for (int count = 0; count < 50 ; count++) {
            	driver.switchTo().frame("ifinbox");
            	List<WebElement> newNumberOfMail = driver.findElements(By.xpath("//div[@class='mctn']//div"));
        		System.out.println(newNumberOfMail.size()+"New size");
        		System.out.println(count+"Count");
            	if(newNumberOfMail.size() > oldNumberOfMail) {
            		driver.switchTo().defaultContent();
            		break;
            	} else {
            	common.pause(40);
            	common.log("Pause end");
            	driver.switchTo().defaultContent();
            	driver.findElement(By.xpath("//button[@id='refresh']")).click();
            	common.log("click");
            	}
            }
            
            driver.switchTo().frame("ifmail");

            common.pause(10);

            driver.findElement(By.xpath("//a[normalize-space()='Click here']")).click();

            common.log("Downloaded button clicked successfully");

        } catch (Exception e) {
            makeScreenshot(driver,"Error_While_Clicking_Join_Button");
        }
    }

    private void gotToDashboard() {
		
		common.log("Click on Dashboards tab");
        common.waitUntilElementToBeVisible(dashboardTab);
        common.waitUntilElementToBeClickable(dashboardTab);
        common.jsClick(dashboardTab);
        
        common.pause(20);
        if (!common.isElementDisplayed(inputTagForSearchDashboard)){
            common.jsClick(dashboardTab);
        }
        
        common.waitForElementToBeVisible(inputTagForSearchDashboard, 30);
		
	}

	public void verify_That_Dashboard_Download_Functionality_Without_Filter_Widget(SoftAssert softAssert, Dashboard dashboard, String dashboardName) throws InterruptedException, CsvException {
		
		common.log("Verify widget data");
		
		common.pause(20);
		
		String directoryPath = "downloads";

        File directory = new File(directoryPath);

        File[] files = directory.listFiles();
        
        if (files.length > 0) {
        	for (File file : files) {
        		if(file.delete()) {
        			common.log("Deleted file :" + file.getAbsolutePath());
        		}
        	}
        }
		
		gotToDashboard();
    	
    	selectdashBoard(dashboardName);
    	
    	List<WebElement> mainTableAllRow = new ArrayList<>();
		
		switch (dashboard) {
			case RULE_TABLE : {
				common.log("Rule category table");
				common.waitForElementToBeVisible(ruleCategoryTable, 20);
				common.scrollToElement(ruleCategoryTable);
				common.pause(10);
				mainTableAllRow = driver.findElements(By.xpath("//lib-text-line//h5[text()='Rule Category Table View']//..//..//..//mat-card-content//pros-table-view//div//table//tbody//tr"));
				break;
			}
			case PIE_CHART : {
				common.log("Pie chart table");
				common.waitForElementToBeVisible(pieChartTablurRuleCategory, 20);
				common.scrollToElement(pieChartTablurRuleCategory);
				common.pause(10);
				mainTableAllRow = driver.findElements(By.xpath("//lib-text-line//h5[text()='Pie Chart Tabular View Rule Categroy']/../../../../mat-card-content//pros-table-view//div//table//tbody//tr"));
				break;
			}
			case CCDE : {
				common.log("CCDE table");
				common.waitForElementToBeVisible(cCDETablurView, 20);
				common.scrollToElement(cCDETablurView);
				common.pause(10);
				mainTableAllRow = driver.findElements(By.xpath("//lib-text-line//h5[text()='Compliant CDEs Table View']//..//..//..//mat-card-content//pros-table-view//div//table//tbody//tr"));
				break;
			}
			case NCCDE : {
				common.log("NCCDE table");
				common.waitForElementToBeVisible(nCCDETablurView, 20);
				common.scrollToElement(nCCDETablurView);
				common.pause(10);
				mainTableAllRow = driver.findElements(By.xpath("//lib-text-line//h5[text()='Non Compliant CDEs Table View']//..//..//..//mat-card-content//pros-table-view//div//table//tbody//tr"));
				break;
			}
			case BRNAMEANDSTATUS : {
				common.log("BR Satus and Name table");
				common.waitForElementToBeVisible(bsStatusAndNameTablurView, 20);
				common.scrollToElement(bsStatusAndNameTablurView);
				common.pause(10);
				mainTableAllRow = driver.findElements(By.xpath("//lib-text-line//h5[text()='BR Status and BR Name Table View']//..//..//..//mat-card-content//pros-table-view//div//table//tbody//tr"));
				break;
			}
		}
		
		Map<String, String> mainTableAllData = new HashMap<String, String>();
		int mainTableAllRowSize = mainTableAllRow.size();
		
		for(int i = 0; i < mainTableAllRowSize; i++) {
			
			List<WebElement> allColumnFromEachRow = mainTableAllRow.get(i).findElements(By.tagName("td"));
			common.waitUntilElementToBeVisible(mainTableAllRow.get(i));
			
			if(dashboard.equals(Dashboard.CCDE) || dashboard.equals(Dashboard.NCCDE) || dashboard.equals(Dashboard.BRNAMEANDSTATUS)) {
				String ruleCategory = allColumnFromEachRow.get(0).getText();
				String name_br_name = allColumnFromEachRow.get(1).getText();
				String count = allColumnFromEachRow.get(2).getText();
				String key = ruleCategory+name_br_name;
				mainTableAllData.put(key , count);
				common.waitUntilElementToBeVisible(allColumnFromEachRow.get(0));
				common.findElement(allColumnFromEachRow.get(0));
				common.waitUntilElementToBeVisible(allColumnFromEachRow.get(1));
				common.findElement(allColumnFromEachRow.get(1));
				common.waitUntilElementToBeVisible(allColumnFromEachRow.get(2));
				common.findElement(allColumnFromEachRow.get(2));
			} else {
				String ruleCategory = allColumnFromEachRow.get(0).getText();
				String count = allColumnFromEachRow.get(1).getText();
				mainTableAllData.put(ruleCategory, count);
				common.waitUntilElementToBeVisible(allColumnFromEachRow.get(0));
				common.findElement(allColumnFromEachRow.get(0));
				common.waitUntilElementToBeVisible(allColumnFromEachRow.get(1));
				common.findElement(allColumnFromEachRow.get(1));
			}
			
		}
		
		common.pause(20);
		
		switch (dashboard) {
			case RULE_TABLE : {
				common.findElementBy(ruleCategoryEllipsIcon, "Click on ellips icon").click();
				break;
			}
			case PIE_CHART : {
				common.findElementBy(pieChartEllipsIcon, "Click on ellips icon").click();
				break;
			}
			case CCDE : {
				common.findElementBy(cCDETableViewEllipsIcon, "Click on ellips icon").click();
				break;
			}
			case NCCDE : {
				common.findElementBy(nCCDETableViewEllipsIcon, "Click on ellips icon").click();
				break;
			}
			case BRNAMEANDSTATUS : {
				common.findElementBy(brNameAndStatusTableViewEllipsIcon, "Click on ellips icon").click();
				break;
			}
		}
		
		boolean isChecked = common.isElementDisplayed(matToogleChecked);
		
		if (!isChecked) {
			common.findElementBy(matToogleButton, "Click on toggle button").click();
		}
		
		Actions act = new Actions(driver);
		act.moveByOffset(100, 40).click().perform();
		
		switch (dashboard) {
			case RULE_TABLE : {
                common.log("Click on ellipsis icon");
				common.jsClick(ruleCategoryEllipsIcon);
				break;
			}
			case PIE_CHART : {
                common.log("Click on ellipsis icon");
				common.jsClick(pieChartEllipsIcon);
				break;
			}
			case CCDE : {
                common.log("Click on ellipsis icon");
				common.jsClick(cCDETableViewEllipsIcon);
				break;
			}
			case NCCDE : {
                common.log("Click on ellipsis icon");
				common.jsClick(nCCDETableViewEllipsIcon);
				break;
			}
			case BRNAMEANDSTATUS : {
                common.log("Click on ellipsis icon");
				common.jsClick(brNameAndStatusTableViewEllipsIcon);
				break;
			}
		}
		
		common.findElementBy(downloadCsvButton, "Click to download as csv").click();
		
		common.pause(20);
		
		String path = "";
		List<String[]> csvData = new ArrayList<>();
		
		switch (dashboard) {
			case RULE_TABLE : {
				path = "downloads\\Bar-Chart.csv";
				csvData =  Common.getAllCsvData(path);				
				break;
			}
			case PIE_CHART : {
				path = "downloads\\Pie-Chart.csv";
				csvData =  Common.getAllCsvData(path);	
				break;
			}
			case CCDE : {
				path = "downloads\\StackBar-Chart.csv";
				csvData =  Common.getAllCsvData(path);	
				break;
			}
			case NCCDE : {
				path = "downloads\\StackBar-Chart.csv";
				csvData =  Common.getAllCsvData(path);	
				break;
			}
			case BRNAMEANDSTATUS : {
				path = "downloads\\StackBar-Chart.csv";
				csvData =  Common.getAllCsvData(path);
				break;
			}
		}
		
		Map<String, String> mainTableAllDataFromCsv = new HashMap<>();
        for (String[] array : csvData) {
            if (array.length == 2 || array.length == 3) {
            	if(dashboard.equals(Dashboard.CCDE) || dashboard.equals(Dashboard.NCCDE) || dashboard.equals(Dashboard.BRNAMEANDSTATUS)) {
            		String key = array[0].trim();
                    String name_br_name = array[1].trim();
                    String count = array[2].trim();
                    mainTableAllDataFromCsv.put(key+name_br_name, count);
    			} else {
    				String key = array[0].trim();
    				String count = array[1].trim();
    				mainTableAllDataFromCsv.put(key, count);
    			}
            }
        }
        
        for (Map.Entry<String, String> entry : mainTableAllDataFromCsv.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + " " + value);
        }
        
        System.out.println();
        
        for (Map.Entry<String, String> entry : mainTableAllData.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + " " + value);
        }
        
        boolean isEqual = mainTableAllDataFromCsv.equals(mainTableAllData);
        
        softAssert.assertTrue(isEqual,"Both are not equal for : "+dashboard);
        
        common.jsClick(homeTab);
        common.log("Click on home page ");
        
	}
    private void dqTableDataCheckWithFilter(SoftAssert softAssert,String path, String widgetName, String dashboardName,Boolean isCsv,Boolean isError,Boolean isSucess) throws InterruptedException {

        String directoryPath = "downloads";

        File directory = new File(directoryPath);

        File[] files = directory.listFiles();

        if (files.length > 0) {
            for (File file : files) {
                if(file.delete()) {
                    common.log("Deleted file :" + file.getAbsolutePath());
                }
            }
        }

        files = directory.listFiles();

        int oldFileLength = files.length;

        String paginationTableDQText = "";
        String totalNumberOfRecord = "";

        if (common.isElementDisplayed(ruleCategoryFromTableDQ) || common.isElementDisplayed(ruleCategoryFromTableWorkflow)) {

            if (widgetName.equals("Table DQ")) {
                paginationTableDQText = paginationTableDQ.getText();
            } else if (widgetName.equals("Table workflow")) {
                paginationTableDQText = paginationTableWorkflow.getText();
            }

            String[] splitedString = paginationTableDQText.split(" ");

            totalNumberOfRecord = splitedString[4];

            common.log(totalNumberOfRecord);

        }

        if (widgetName.equals("Table DQ")) {
            common.waitUntilElementToBeVisible(tableEllipsIcon);
            common.log("Click on ellipsis Icon for Table DQ");
            common.jsClick(tableEllipsIcon);
        } else if (widgetName.equals("Table workflow")) {
            common.waitForElementToBeVisible(tableEllipsIconTableWorkflow, 20);
            common.findElementBy(tableEllipsIconTableWorkflow, "Click on ellipsis Icon").click();
        } else if (widgetName.equals("Process log Table")) {

        }

        common.pause(30);

        if (isCsv) {
            common.waitUntilElementToBeVisible(downloadCsvButton);

            common.log("Click on csv download button");
            common.jsClick(downloadCsvButton);
            common.pause(10);
        } else {
            common.waitForElementToBeVisible(downloadXlsxButton, 30);

            common.findElementBy(downloadXlsxButton,"Click on xlsx download button").click();
        }

        common.waitUntilElementToBeVisible(inputForUserToSendEmail);

        common.findElementBy(inputForUserToSendEmail, "Sending the user").sendKeys("nikhil.prospect@yopmail.com");

        common.waitUntilElementToBeVisible(userNameFilterOp);
        common.jsClick(userNameFilterOp);
        common.log("Select nikhil.prospect@yopmail.com account");

        common.pause(20);

        int oldNumberOfMail = openYopmailAndGetMessageCount("nikhil.prospect@yopmail.com");

        for (int i =0;i<=5;i++) {
            if (!common.isDisplayed(inputForUserToSendEmail)) {
                driver.navigate().back();
                common.pause(60);
            }else {
                break;
            }
        }

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

        //   driver.switchTo().window(tabs.get(0));

        if (common.isElementDisplayed(closeGenerateDownloadLinkPage)){
            common.log("Close the page generate download link");
            common.jsClick(closeGenerateDownloadLinkPage);
            common.pause(10);

            selectdashBoard(dashboardName);

            if (widgetName.equals("Table DQ")) {
                common.waitForElementToBeVisible(automationFilterButton, 30);
                common.findElementBy(automationFilterButton, "Click on automation Number filter").click();

                if(isSucess) {
                    common.findElementBy(libChipList, "Sending the filter key REST123456").sendKeys("REST123456",Keys.ENTER);
                } else if (isError) {
                    common.findElementBy(libChipList, "Sending the filter key REST1234567").sendKeys("REST1234567",Keys.ENTER);
                } else {
                    common.findElementBy(libChipList, "Sending the filter key REST12345").sendKeys("REST12345",Keys.ENTER);
                }

                common.findElementBy(applyButtonFilter, "Click to apply filter").click();

            } else if (widgetName.equals("Table workflow")) {
//        	common.findElementBy(userCreatedFilter, "Click on user created filter");
//
//        	common.findElementBy(userCreatedFilterSearchInput, "Sending the user to be searched").sendKeys("ashish.verma@prospecta.com");
//
//        	common.pause(15);

            } else if (widgetName.equals("Process log Table")) {
                common.findElementBy(recievedDateFilter, "Click on received date filter").click();
                common.pause(10);
                common.findElementBy(rightArrowLong, "Click on arrow button").click();
                common.pause(10);
                common.findElementBy(last7DaysArrowButton, "Click on Last 7 days option radio button").click();
                common.pause(10);
                common.findElementBy(applyDatePicker, "Click on apply button").click();
            }

            common.pause(30);

            common.log("Verified Table "+ widgetName);

            String widgetPath = String.format("//h5[normalize-space()='%s']", widgetName);

            common.dynamicScrollToElementWithPath(widgetPath);

            String firstObject = "";

            if (widgetName.equals("Table DQ")) {
                common.waitForElementToBeVisible(firstObjectNumberTableDQ,30);
                firstObject = common.findElementBy(firstObjectNumberTableDQ, "Getting first object number").getText();
                common.log("firstObject " + firstObject);
                common.jsClick(objectNumberSearchTableDQ);
                common.waitUntilElementToBeVisible(inputObjectNumber);
                common.findElementBy(inputObjectNumber, "Searching object number").sendKeys(firstObject);
                inputObjectNumber.sendKeys(Keys.ENTER);
                common.jsClick(applyButtonLookupReference);
            } else if (widgetName.equals("Table workflow")) {
                common.waitForElementToBeVisible(firstObjectNumberTableWorkflow,30);
                firstObject = common.findElementBy(firstObjectNumberTableWorkflow, "Getting first object number").getText();
                common.log("firstObject " + firstObject);
                common.findElementBy(objectNumberSearchTableWorkflow, "Searching object number").sendKeys(firstObject);
            }

            common.pause(30);

            List<WebElement> tableData = new ArrayList<>();

            if (widgetName.equals("Table DQ")) {
                tableData = driver.findElements(By.xpath("//lib-text-line//h5[normalize-space()='Table DQ']/../../../mat-card-content//table//tbody//tr"));
            } else if (widgetName.equals("Table workflow")) {
                tableData = driver.findElements(By.xpath("//lib-text-line//h5[normalize-space()='Table workflow']/../../../mat-card-content//table//tbody//tr"));
            } else if (widgetName.equals("Process log Table")) {
                tableData = driver.findElements(By.xpath("//lib-text-line//h5[normalize-space()='Process log Table']/../../../mat-card-content//table//tbody//tr"));
            }

            List<String[]> allRowsData = new ArrayList<>();

            for(WebElement row : tableData) {
                List<WebElement> allColumnFromEachRow = row.findElements(By.tagName("td"));
                common.waitUntilElementToBeVisible(row);

                String[] rowData = new String[allColumnFromEachRow.size()];

                for(int i = 0; i < allColumnFromEachRow.size(); i++) {
                    WebElement column = allColumnFromEachRow.get(i);
                    rowData[i] = column.getText();
                }

                String[] newRowData = new String[rowData.length - 1];

                System.arraycopy(rowData, 1, newRowData, 0, newRowData.length);

                rowData = newRowData;

                allRowsData.add(rowData);
            }

            for (String[] rowData : allRowsData) {
                for (String cellData : rowData) {
                    System.out.print(cellData + " | ");
                }
                System.out.println();
            }

//            String path = "";
//
//            if (widgetName.equals("Table DQ")) {
//                path = "downloads\\Table DQ.xlsx";
//            } else if (widgetName.equals("Table workflow")) {
//                path = "downloads\\Table workflow.csv";
//            } else if (widgetName.equals("Process log Table")) {
//                path = "downloads\\Table DQ.csv";
//            }


            if (widgetName.equals("Table DQ")) {
                common.waitUntilElementToBeVisible(tableEllipsIcon);
                common.log("Click on ellipsis Icon for Table DQ");
                common.jsClick(tableEllipsIcon);
            } else if (widgetName.equals("Table workflow")) {
                common.waitForElementToBeVisible(tableEllipsIconTableWorkflow, 20);
                common.findElementBy(tableEllipsIconTableWorkflow, "Click on ellipsis Icon").click();
            } else if (widgetName.equals("Process log Table")) {

            }

            common.pause(10);

            if (isCsv) {
                common.waitUntilElementToBeVisible(downloadCsvButton);

                common.log("Click on csv download button");
                common.jsClick(downloadCsvButton);
                common.pause(10);
            } else {
                common.waitForElementToBeVisible(downloadXlsxButton, 30);

                common.findElementBy(downloadXlsxButton,"Click on xlsx download button").click();
            }

            common.waitUntilElementToBeVisible(inputForUserToSendEmail);

        }

        common.log("Sending the user");
        common.type(inputForUserToSendEmail, "nikhil.prospect@yopmail.com");

        common.waitUntilElementToBeVisible(userNameFilterOp);
        common.jsClick(userNameFilterOp);
        common.log("Select nikhil.prospect@yopmail.com account");

        common.pause(10);

        common.findElementBy(confirmButton, "Click on perform button.").click();
        common.pause(20);

        String URl = driver.getCurrentUrl();

        checkAndDownloadCsvOrXlsx(oldNumberOfMail,tabs);

        tabs = new ArrayList<>(driver.getWindowHandles());

//        driver.switchTo().window(tabs.get(2));
        for (String windowHandle : driver.getWindowHandles()) {
            driver.switchTo().window(windowHandle);
        }
        common.pause(40);

        common.waitUntilElementToBeVisible(downloadPage);

        common.waitForElementToBeVisible(downloadStarted,100);

        String message = downloadStarted.getText();

        common.log("Download text visible. " + message);

        int count = 0;

        while(true) {
            files = directory.listFiles();
            int newFileLength = files.length;
            System.out.println(newFileLength);
            if (newFileLength > oldFileLength || count > 11) {
                break;
            } else {
                common.pause(150);
                count++;
            }
        }

        tabs = new ArrayList<>(driver.getWindowHandles());

        //   driver.switchTo().window(tabs.get(0));
        driver.get(URl);
        common.log("Open web url");
        common.pause(40);

        int numberOfDataCountInExcel = getCountFromCsv(softAssert,path,totalNumberOfRecord);

//        System.out.println(numberOfDataCountInExcel + "Excel count");
        common.log("Excel count: "+numberOfDataCountInExcel);

//        softAssert.assertEquals(numberOfDataCountInExcel, Integer.parseInt(totalNumberOfRecord));

    }


}

