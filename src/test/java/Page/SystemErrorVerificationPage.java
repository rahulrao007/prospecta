package Page;

import java.nio.file.Path;
import java.nio.file.Paths;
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

public class SystemErrorVerificationPage extends Locators {
	
	 Common common;
	    IAuthenticationService authenticationService;
	    IEnvironmentService environmentService;
	    CreationOfParentWithChild creationOfParentWithChild;

	    public SystemErrorVerificationPage(WebDriver driver) {
	        super(driver);
	        common = new Common(driver);
	        PageFactory.initElements(this.driver, this);
	        authenticationService = new AuthenticationService();
	        environmentService = new EnvironmentService();
	        creationOfParentWithChild = new CreationOfParentWithChild();
	    }
	    
	    public int getTotalSystemErrorCount()  {
	    	common.waitForElementToBeVisible(totalCountSystemError, 25);
	    	String totalCountText = common.findElement(totalCountSystemError).getText(); 
	    	common.log("Total errors in system error: "+totalCountText);
	        String[] parts = totalCountText.split("of");
	        String totalCountStr = parts[1].trim();
	        int totalCount = Integer.parseInt(totalCountStr);
	        common.log("Total:"+totalCount);
	        common.waitUntilElementToBeClickable(crossIconSystemError).click();
	        common.log("Click on the cross icon");	        
	        return totalCount;
	    } 
	    
	    public void verifySystemErrorCount(int totalErrorCount,SoftAssert softAssert) {
	        common.waitForElementToBeVisible(countAgainstSystemErrorIcon, 10);
	        String iconCountText = common.findElement(countAgainstSystemErrorIcon).getText();
	        common.log("Count displayed against system error icon: " + iconCountText);

	        if (totalErrorCount > 99) {
	            softAssert.assertTrue(iconCountText.equals("99+"), "Expected 99+, but found:" + iconCountText);
	            common.log("Verified that the system error icon displays '99+' for counts greater than 99.");
	        
	        } else {
	            softAssert.assertTrue(iconCountText.equals(String.valueOf(totalErrorCount)), 
	                "Expected " + totalErrorCount + " but found: " + iconCountText);
	            common.log("Verified that the system error icon displays the correct count for total errors: " + totalErrorCount);
	        }
	    }
	    
	    public void enterDataInRecord() { 
	    	common.waitUntilElementToBeClickable(materialType).click();
	    	common.findElement(materialType).sendKeys("ERSA");
	    	common.log("Click on Material Field and entered ERSA");
	    	try{
	    		common.waitUntilElementToBeClickable(sparePartMaterialOption).click();
		    	common.log("Click on ERSA dropdown value");
	    	}
	    	catch(StaleElementReferenceException e) {
	    		common.log("StaleElementReferenceException caught in element:"+sparePartMaterialOption );
	    		common.waitUntilElementToBeClickable(sparePartMaterialOption).click();
		    	common.log("Click on ERSA dropdown value");
	    	}
	    	common.waitUntilElementToBeClickable(submitBtn).click();
	    	common.log("Click on Submit button");
	    	common.waitUntilElementToBeVisible(recordCreationSuccessfully);
	    	common.log("Verified record creation ws successfull");
	    	
	    	//Added pause due to time taken by the system to move the record into the System Errors
	    	common.pause(50);
	    	common.refreshPage();
	    }
	    
	    public void verifyErrorCountUpdate(int initialErrorCount, int updatedErrorCount, SoftAssert softAssert) {
	    	softAssert.assertTrue(updatedErrorCount > initialErrorCount,"Expected the error count to increment after record creation, but it didn't. Initial count: " + initialErrorCount + ", Updated count: " + updatedErrorCount);
	    	common.log("Verified that the updated system error total count: "+updatedErrorCount+" is greater than the earlier system errors count: "+initialErrorCount);
	    }
}

