package Page;

import static org.testng.Assert.assertTrue;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
import Utils.Common;
import Utils.Locators;
import Utils.Entity.CreationOfParentWithChild;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;

public class CountUpdateAgainstTasksIconsPage extends Locators {
	
	 Common common;
	    IAuthenticationService authenticationService;
	    IEnvironmentService environmentService;
	    CreationOfParentWithChild creationOfParentWithChild;

	    public CountUpdateAgainstTasksIconsPage(WebDriver driver) {
	        super(driver);
	        common = new Common(driver);
	        PageFactory.initElements(this.driver, this);
	        authenticationService = new AuthenticationService();
	        environmentService = new EnvironmentService();
	        creationOfParentWithChild = new CreationOfParentWithChild();
	    }
	    
	    public String convertTotalCountToReadableFormat(int count) {
	        if (count >= 1000 && count < 1000000) {
	            int countInThousands = count / 1000;
	            return countInThousands + "k";
	        } else if (count >= 1000000) {
	            int countInMillions = count / 1000000;
	            return countInMillions + "M";
	        } else {
	            return String.valueOf(count);
	        }
	    }
	    
	    public void verifyCountAgainstTasks(String taskForCountToBeTaken, int updatedCountOfRecordsInInbox, SoftAssert softAssert) {
	        String dynamicCountXpath = "//div[contains(text(),'" + taskForCountToBeTaken + "')]";
	        WebElement countAgainstTaskElement = driver.findElement(By.xpath(dynamicCountXpath));
	        
	        String fullText = common.findElement(countAgainstTaskElement).getText().trim();
	        String displayedCountAgainstTasks = fullText.replace(taskForCountToBeTaken, "").trim();
	        common.log("Displayed task count: " + displayedCountAgainstTasks);
	        
	        int totalCount = updatedCountOfRecordsInInbox;
	        String readableCount = convertTotalCountToReadableFormat(totalCount);
	        softAssert.assertEquals(readableCount, displayedCountAgainstTasks, "Validation failed: Displayed task count (" + displayedCountAgainstTasks + ") does not match the total count (" + readableCount + ").");
	        common.log("Validation passed: Displayed task count:"+displayedCountAgainstTasks+" matches the total count:"+readableCount);
	    }
	    
	    public void verifyCumulativeSumOfInboxAndMyTasks(int updatedCountOfRecordsInInbox, int updatedCountOfRecordsInMyTasks, SoftAssert softAssert) { 
	        common.log("Fetching total count from Inbox..."+updatedCountOfRecordsInInbox);
	        int inboxCount = updatedCountOfRecordsInInbox;  

	        common.log("Fetching total count from My Tasks..."+updatedCountOfRecordsInMyTasks);
	        int myTasksCount = updatedCountOfRecordsInMyTasks;  

	        int totalSum = inboxCount + myTasksCount;
	        common.log("Sum of Inbox and My Tasks count: " + totalSum);
	        String readableCount = convertTotalCountToReadableFormat(totalSum);
	        
	        String taskFolderCountText = common.findElement(countAgainstTaskFolder).getText();
	        common.log("Count displayed against Task Folder: " + taskFolderCountText);
	        
	        softAssert.assertEquals(readableCount, taskFolderCountText, "Validation failed: Displayed task count (" + taskFolderCountText + ") does not match the total count (" + readableCount + ").");
	        common.log("Validation passed: Displayed task count:"+taskFolderCountText+" matches the total count:"+readableCount);
	   
	    }


	   
}

