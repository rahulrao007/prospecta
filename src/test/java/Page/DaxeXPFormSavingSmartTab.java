package Page;
import ServiceHelper.AuthenticationService;
import ServiceHelper.EnvironmentService;
//import Test.WebElement;
import Utils.Common;
import Utils.Entity.CreationOfParentWithChild;
import Utils.Entity.PlatformObjectEntity;
import Utils.Locators;
import contracts.IAuthenticationService;
import contracts.IEnvironmentService;
import junit.framework.Assert;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
 
public class DaxeXPFormSavingSmartTab extends Locators {
    Common common;
    IAuthenticationService authenticationService;
    IEnvironmentService environmentService;
    PlatformObjectEntity platformObjectEntity;
    LoginPage loginPage;
    CreationOfParentWithChild creationOfParentWithChild;
    
    public DaxeXPFormSavingSmartTab(WebDriver driver) throws Exception {
        super(driver);
        SoftAssert softAssert = new SoftAssert();
        common = new Common(driver);
        PageFactory.initElements(this.driver, this);
        authenticationService = new AuthenticationService();
        environmentService = new EnvironmentService();
        platformObjectEntity = new PlatformObjectEntity();
        creationOfParentWithChild = new CreationOfParentWithChild();
        loginPage = new LoginPage(driver);
    }
    
    
    public void verifyValidationMessageForWronDaxeElement(String messageToBeVerifiyed,SoftAssert softAssert) {
    	
		String increasedLengthExpectedMessage = common.findElementBy(normalMessageFieldType, "finding toast sucess message").getText();
		softAssert.assertEquals(increasedLengthExpectedMessage,messageToBeVerifiyed);
    }
	
 public void verifyValidationMessageForUnSelectedDaxeElement(String messageToBeVerifiyed,SoftAssert softAssert) {
    	
		String increasedLengthExpectedMessage = common.findElementBy(errorMessageForUnselectedDaxeElement, "finding toast sucess message").getText();
		softAssert.assertEquals(increasedLengthExpectedMessage,messageToBeVerifiyed);
    }
 
       public void selectDaxeProject(){
    common.waitForElementToBeClickable(daxeProjectForm,20).click();
    common.waitUntilElementToBeVisible(dropValue);
    common.waitForElementToBeClickable(daxeScript, 20).click();
    }
    public void selectDaxeProjectElement(){
        common.waitForElementToBeClickable(daxeProjectElementTag,20).click();
        common.waitUntilElementToBeVisible(dropValue);
        common.waitForElementToBeClickable(daxeelement, 20).click();
        }

    public void clickDaxeProjectElement(){
        common.waitForElementToBeClickable(daxeProjectElementTag,20);
        common.jsClick(daxeProjectElementTag);
        common.log("element tag clicked");    
        }
    public void selectDaxeTabProject(){
        common.waitForElementToBeClickable(daxeProject,20).click();
        common.waitUntilElementToBeVisible(dropValue);
        common.waitForElementToBeClickable(daxeTabProject, 20).click();
        }
    
    public void selectDaxeTabProjectElement(){
        common.waitForElementToBeClickable(daxeProjectselection,20).click();
       common.waitUntilElementToBeVisible(dropValue);
        common.waitForElementToBeClickable(daxeTabelement, 20);
        common.jsClick(daxeTabelement);        }
    
    
    public void clickDaxeTabProjectElement(){
        common.waitForElementToBeClickable(daxeProjectElementTag,20);
        common.jsClick(daxeProjectElementTag);
        common.log("element tag clicked");    }
    
    
    public void selectWrongDaxeProject(){    	
    	common.waitForElementToBeVisible(daxeProjectElementTag, 20);
    	common.waitForElementToBeClickable(daxeProjectElementTag, 20);
    	common.jsClick(daxeProjectElementTag);
    }
    
    public void clickWrongDaxeElement() {
    	common.waitForElementToBeClickable(daxeProjectForm,20).click();
        common.waitUntilElementToBeVisible(dropValue);
        common.waitForElementToBeClickable(wrongDaxeScript, 20).click();	
    }
    public void selectPersonalizedTabOnTransaction(String panelName) {
    		String dynamicXpath = "//*[@role='tablist']//*[contains(text(),'"+panelName+"')]";
    		common.waitForElementToBeClickable(dynamicXpath, 20);
    		common.jsClick(dynamicXpath);
    	}
    

    public String getValueForSelectedValueInDropDownOfPersonalisedPanel(String dropDownToBeTargetted) {
    	common.waitForElementToBeVisible("//select[@id='" + dropDownToBeTargetted + "']", 60);
    	Select select = new Select(driver.findElement(By.xpath("//select[@id='"+dropDownToBeTargetted+"']")));
    	  WebElement option = select.getFirstSelectedOption();
    	    String defaultItem = option.getText();
    	    common.log(defaultItem +" printed received value");
    	    return defaultItem;
    	    }

    public void fillGridDropdownTypeFieldInGridPanel(String dropdownToBeTargetted,String valueToBeChosen) {
    	
    	WebElement dropDownSelector=   driver.findElement(By.xpath("//select[@id='"+dropdownToBeTargetted+"']"));
    	common.waitForElementToBeClickable(dropDownSelector, 20).click();
        Select dropDown= new Select(dropDownSelector);
        
        dropDown.selectByVisibleText(valueToBeChosen);
    	common.waitForElementToBeClickable(dropDownSelector, 20).click();
    	
    }
    

    public String getValueForSelectedValueInTextTypeOfPersonalisedPanel(String textTypeFeildToBeTargetted) {
    	String dynamicXpath = "//input[@id='"+textTypeFeildToBeTargetted+"']";
		String text = common.waitForElementToBeVisible(dynamicXpath, 20).getAttribute("value");
		common.log(text +" printed received value");
	    return text;
	}
    public void clickAddDataInPanelGrid() {
    	common.waitForElementToBeVisible(panelGrid, 20);
    	common.waitForElementToBeClickable(panelGrid, 20);
    	common.jsClick(panelGrid);
    	common.log("Add data clicked");
    }
    public void fillGridTextTypeFieldInGridPanel(String addValues,String addInt) {
    	String dynamicXpath="//input[@id='"+addValues+"']";
    	common.waitForElementToBeClickable(dynamicXpath, 20).click();
    	WebElement typeOfField=driver.findElement(By.xpath(dynamicXpath));
    	
    	common.type(typeOfField,addInt);
       
    }
   

    public void gridPersonalizedTextTypeField(String addValues,String addInt) {
    	String dynamicXpath="//textarea[@id='"+addValues+"']";
    	common.waitForElementToBeClickable(dynamicXpath, 20).click();
    	WebElement typeOfField=driver.findElement(By.xpath(dynamicXpath));
    	
    	common.type(typeOfField,addInt);
    }
	
	public void submitButtonForPersonalizedProject() {
		common.waitForElementToBeClickable(submitProjectPanel, 20);
		common.jsClick(submitProjectPanel);
	}

    public String getGridDataFromDaxeXpTab(String rowName ,String columnName) {
   	 String dynamicXpath="//table[@class='track-table']//tbody/tr["+columnName+"]/td[count(//*[normalize-space(text())='"+rowName+"']/preceding-sibling::th)+1]";
   		common.pause(10);
   	 String text = common.waitForElementToBeVisible(dynamicXpath, 20).getText();
   		common.log(text +" printed received value");
   		return text;
    }
	
    public String getGridDataUsingGridNameColoumnNameRownum(String gridName,String colName ,String rowName) {
      	 String dynamicXpath="(//td[count((//*[contains(text(),'"+gridName+"')]/ancestor::pros-transaction-grid//*[normalize-space(text())='"+colName+"']/../../..)//preceding-sibling::th)+1]//input)['"+rowName+"']";
      		common.pause(10);
     	 String textUsingGetAttribute = common.waitForElementToBeVisible(dynamicXpath, 20).getAttribute("value");
 
      		common.log(textUsingGetAttribute +"Grid values matched");
      		return textUsingGetAttribute;
       }

    public void selectDropDownValueFromHeaderProject(String dropdownToBeTargetted,String valueToBeChosen) {

    	    	WebElement dropDownSelector=   driver.findElement(By.xpath("//daxe-ui-container[1]//daxe-header//label[contains(text(), '"+dropdownToBeTargetted+"')]//..//select"));
    	    	common.waitForElementToBeClickable(dropDownSelector, 20).click();
    	        Select dropDown= new Select(dropDownSelector);
    	        
    	        dropDown.selectByVisibleText(valueToBeChosen);
    	    	common.waitForElementToBeClickable(dropDownSelector, 20).click();    
    }
    
    public void addValueForSectionTabHeaderField(String addValues,String addInt) {
    	String dynamicXpath="//label[normalize-space(text()) = '"+addValues+"']/following-sibling::input";
    	
    	common.waitForElementToBeClickable(dynamicXpath, 20).click();
    	WebElement typeOfField=driver.findElement(By.xpath(dynamicXpath));
    	common.pause(20);
    	common.type(typeOfField,addInt);
    }
    
    public void clickOnDaxeXPOption() {
    	common.waitForElementToBeVisible(daxeXPOption, 20);
    	common.waitForElementToBeClickable(daxeXPOption, 30).click();
    	common.log("DaxeXP option clicked");
    }
    
    public void clickOnNewRecord() {
    	common.waitForElementToBeVisible(newProjectOption, 30);
    	common.waitForElementToBeClickable(newProjectOption, 30).click();
    	common.log("New Project");
    }
    
    public void  nameFieldOption(String fieldname,String valueName) {
    	String dynamicXpath="//lib-input//input[@placeholder='"+fieldname+"']";
    	common.waitForElementToBeVisible(dynamicXpath, 30);
    	common.waitForElementToBeClickable(dynamicXpath, 20).click();
    	WebElement typeOfField=driver.findElement(By.xpath(dynamicXpath));

    	common.type(typeOfField,valueName);
    }
    
    public void  nameFieldOptionForDescription(String fieldname,String valueName) {
    	String dynamicXpath="//textarea[@placeholder='"+fieldname+"']";
    	common.waitForElementToBeVisible(dynamicXpath, 30);
    	common.waitForElementToBeClickable(dynamicXpath, 20).click();
    	WebElement typeOfField=driver.findElement(By.xpath(dynamicXpath));
    	common.pause(20);
    	common.type(typeOfField,valueName);
    }
	
		
    public void uploadDaxeXPProject(SoftAssert softAssert, String filePath) {	
	log("File Path is comming properly --> " + filePath);
   WebElement fileInput=common.findElement(projectUpload);
    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", fileInput);
    
    fileInput.sendKeys(filePath);
    common.pause(10);
    }
    
     
   public void uploadFile(SoftAssert softAssert, String filePath) {
	   Path currentpath = Paths.get("");	
		uploadDaxeXPProject(softAssert, filePath);
		common.pause(10);	
   }
   
   public void clickOnSaveButton() {
	   common.waitForElementToBeVisible(saveButtonView, 30);
	   common.waitForElementToBeClickable(saveButtonView, 20).click();
	   common.log("save button clicked");   
   }


   public void tittleBar(String Row,String DaxeProject) {
	   String dynamicXpath="//table//thead//tr//th[normalize-space(text())='"+Row+"']/ancestor::table//tbody//tr//td//lib-text-line//p//span[text()='"+DaxeProject+"']";
	   try {
	   common.waitForElementToBeVisible(dynamicXpath, 20);
	   common.waitForElementToBeClickable(dynamicXpath, 20).click();
	   common.log("DaxeXP project clicked");
	   common.pause(10);
	   }
	   catch(Exception e) {
		   common.waitForElementToBeClickable(dynamicXpath, 20);
		   common.jsClick(dynamicXpath);
	   }
	  
   }
  
   public void clickOnDeployButton(String button) {
	   String dynamicXpath="//pros-daxe-ui-config//button//span[text()='"+button+"']";
	   common.waitForElementToBeVisible(dynamicXpath, 20);
	   common.pause(10);
	   common.waitForElementToBeClickable(dynamicXpath, 20).click();
	   common.pause(5);
	   common.log("deploy button clicked");
	   
   }
   public void refreshPageUntilStatusChanges(String row, String expectedStatus) {
	    String dynamicXpath = "//table//thead//tr//th[normalize-space(text())='" + row + "']/ancestor::table//tbody//tr//td[contains(@class, 'mat-column-status')]//span";
	    String currentStatus = "";

	    long startTime = System.currentTimeMillis();
	    long timeoutInMillis = 3 * 60 * 1000; 

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    while (true) {
	       
	        if (System.currentTimeMillis() - startTime > timeoutInMillis) {
	            common.log("Timeout reached. The expected status '" + expectedStatus + "' was not found within 3 minutes.");
	            break;  
	        }

	        try {
	            
	            WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath)));
	            currentStatus = statusElement.getText().trim();

	           
	            if (currentStatus.equalsIgnoreCase(expectedStatus)) {
	                common.log("Status is now '" + expectedStatus + "'. Stopping page refresh.");
	                break;  
	            } else {
	                common.log("Current status is '" + currentStatus + "'. Refreshing the page.");
	                common.refreshPage();  
	               
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath))); 
	            }

	        } catch (StaleElementReferenceException e) {
	           
	            common.log("Stale element encountered. Trying again...");
	            continue;  
	        } catch (Exception e) {
	           
	            common.log("An error occurred while checking the status: " + e.getMessage());
	            break; 
	        }
	    }
	}
 
   public void verifyBannerMessage(String msgToVerify ,SoftAssert softAssert) {
	   String msg=common.waitUntilElementToBeVisible(bannerMessage).getText();
	   common.log(msg);
	   softAssert.assertEquals(msg,msgToVerify);   	
   }
   public void closeDaxeXPSheet() {
	   common.waitForElementToBeVisible(crossIcon,20);
	   common.waitForElementToBeClickable(crossIcon, 20).click();
	   common.log("sheet closed");
	   
   }
   public void verifyNewProjectDissableButton(SoftAssert softAssert) {
	   
	    common.waitForElementToBeVisible(newProjectOption, 30);

	    
	    WebElement newProjectButton =common.findElement(newProjectOption);  

	   
	    if (newProjectButton.isEnabled() && newProjectButton.isDisplayed()) {
	        
	        common.waitForElementToBeClickable(newProjectButton, 30).click();
	        common.log("New Project button is clicked.");
	    } else {
	        
	    	 softAssert.assertFalse(newProjectButton.isEnabled(), "New Project button is unexpectedly enabled and clickable.");
	         common.log("New Project button is disabled and cannot be clicked.");
	    }
	}
   public void clickOnElipsesIcon(String daxeProject) {
         String dynamicXpath="//pros-daxe-ui-list-container//table//tr//td//lib-text-line//span[text()='"+daxeProject+"']/ancestor::tr//td//button";
         common.waitForElementToBeVisible(dynamicXpath, 20);
         common.waitForElementToBeClickable(dynamicXpath, 20).click();
         
	   }
   public void selectActionIcon(String actionButton) {
	   String dynamicXpath="//div[@role='menu' and contains(@class, 'mat-menu-panel')]//button[normalize-space(text())='"+actionButton+"']";
	   common.waitForElementToBeVisible(dynamicXpath, 20);
	   common.waitForElementToBeClickable(dynamicXpath, 30).click();
	   common.log(dynamicXpath+"is clicked");
 		
   }
   public void clickOnConfirmButton() {
	   common.waitForElementToBeVisible(confirmCancelPopup, 20);
	   common.waitForElementToBeClickable(confirmCancelPopup, 20).click();
	   common.log("confirm button clicked");
   }
}
