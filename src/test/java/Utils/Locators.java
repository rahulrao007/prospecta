package Utils;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public abstract class Locators extends BasePage {

    public Locators(WebDriver driver) {
        this.driver = driver;
    }

    /*
     * Login Page Locators
     */
    @FindBy(xpath = "//p[@class='xsmall strong ng-star-inserted']//..//..//..//input")
    protected WebElement inputViewName;
    @FindBy(xpath = "//span[contains(text(),'Continue')]")
    protected WebElement continueButton;
    @FindBy(xpath = "//p[normalize-space()='Use password']")
    protected WebElement usePasswordButton;
    @FindBy(xpath = "//input[@type='password']")
    protected WebElement PasswordField;
    @FindBy(xpath = "//span[contains(text(),'Login')]")
    protected WebElement loginBtn;
    @FindBy(xpath = "(//div[@class='mat-list-item-content'])[1] | (//span[@class='mat-list-item-content'])[1]")
    protected WebElement optionsAsPerEnv;
    @FindBy(xpath = "//p[normalize-space()='Tenant 01']")
    protected WebElement tenant1Option;
    @FindBy(xpath = "//p[normalize-space()='Test package import']")
    protected WebElement testPackageImportOption;
    @FindBy(xpath = "//p[normalize-space()='SandboxTenantForAutomation']")
    protected WebElement qaSandboxOption;
    @FindBy(xpath = "//p[contains(text(),'QA')]")
    protected WebElement qaEnv;
    @FindBy(xpath = "//span[normalize-space()='Data'] | //span[normalize-space()='Dane']")
    protected WebElement dataTab;
    @FindBy(xpath = "(//table//tr//td[2]//p)[1]")
    protected WebElement firstRecordInbox;
    @FindBy(xpath = "//table//tr[1]//td//lib-text-line[@class='mat-menu-trigger cursor']//p | //tbody/tr[1]/td[2]//p")
    protected WebElement firstRecord;
    @FindBy(xpath = "//h4[normalize-space()='Alert']")
    protected WebElement unexpectedAlert;
    @FindBy(xpath = "//input[@placeholder='Search Data'] | //input[@placeholder='Search data'] | //input[@placeholder='Search']")
    protected WebElement search;
    @FindBy(xpath = "//input[@placeholder='Search Data'] | //input[@placeholder='Search data']")
    protected WebElement searchDataAtDataTab;


    /*
     * Material Master
     */
    @FindBy(xpath = "//h4[contains(text(),'Material Master')]")
    protected WebElement materialMasterHeader;
    @FindBy(xpath = "//p[normalize-space()='Material Master'] | //span[normalize-space()='Material Master']")
    protected WebElement materialMaster;
    @FindBy(xpath = "(//span[normalize-space()='Material Master'])[2]")
    protected WebElement materialMasterForDownloadLang;
    @FindBy(xpath = "(//span[normalize-space()='Automation number'])[1]")
    protected WebElement automationNumberPill;
    @FindBy(xpath = "//span[contains(text(),'New record')] | //div[@class='f-col state-container']//div[@class='f-row'] //span[contains(text(),'Nowy rekord')]")
    protected WebElement newRecordBtn;
    @FindBy(xpath = "//p[normalize-space()='Password']//..//..//..//input")
    protected WebElement RevPwdField;
    @FindBy(xpath = "//p[contains(text(),'Use password')]")
    protected WebElement userPasswordLink;
    @FindBy(xpath = "//table//tr[1]//td[3]")
    protected WebElement materialNumFromTbl;
    @FindBy(xpath = "(//ul[@class='f-row mdo-button-group'])[2]//mat-icon | //tbody/tr[1]/td[1]//button//span//mat-icon | (//lib-button[@icon='ellipsis-h']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//mat-icon[@role='img'])[1]")
    protected WebElement actionIconForFirstValue;
    @FindBy(xpath = "(//lib-button-group[1]/ul[1]/li[1]/lib-button[1]/button[1]/span[1]/mat-icon)[1]")
    protected WebElement actionIconForInboxFirstValue;
    @FindBy(xpath = "(//ul[@class='f-row mdo-button-group'])[2]//mat-icon")
    protected WebElement actionIconForInProgressFirstValue;
    @FindBy(xpath = "//td//lib-button[@class='mat-menu-trigger ng-star-inserted']//span[@class='mat-button-wrapper']")
    protected WebElement firstIconInboxtTab;
    @FindBy(xpath = "//div[@class='task-inbox']//tr[1]//td[2]//lib-button")
    protected WebElement firstIconMyRequestTab;
    @FindBy(xpath = "(//p[@class='base no-wrap ng-star-inserted'][normalize-space()='dropdownsyn@yopmail.com'])[1]//..//..//..//..//button")
    protected WebElement actionIconForSecondValue;
    @FindBy(xpath = "//td[@class='mat-cell cdk-cell cdk-column-STATUS mat-column-STATUS ng-star-inserted']")
    protected WebElement statusOfRecord;
    @FindBy(xpath = "//p[normalize-space()='Status']//..//..//..//..//..//..//..//tr[1]//td[@class='mat-cell cdk-cell cdk-column-STATUS mat-column-STATUS ng-star-inserted']")
    protected WebElement statusOfFirstRecord;
    @FindBy(xpath = "(//div[@class='mdo-search-pill f-row'])[2]//mat-icon[text()='times']")
    protected WebElement clearSearchField;
    @FindBy(xpath = "//h4[normalize-space()='Duplicate records']")
    protected WebElement duplicateRecordHeader;
    @FindBy(xpath = "//button[normalize-space()='Description rule for Integration']")
    protected WebElement DescriptionRuleFlowIntegration;
    @FindBy(xpath = "//p[normalize-space()='BRAND']/following::input[1]")
    protected WebElement classbrand;
    @FindBy(xpath = "//p[normalize-space()='MODEL']/following::input[1]")
    protected WebElement classmodel;
    @FindBy(xpath = "//p[contains(text(),'Model field under Generate description section in ')]")
    protected WebElement MandatoryModel;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Brand']/..//td)[3]")
    protected WebElement brandafter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Brand']/..//td)[2]")
    protected WebElement brandbefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Model']/..//td)[3]")
    protected WebElement modelafter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Model']/..//td)[2]")
    protected WebElement modelbefore;
    @FindBy(xpath = "//span[normalize-space()='Continue'] | //div[@class='f-col root']//lib-button[@type='major']")
    protected WebElement continueDuplicateRecord;
    @FindBy(xpath = "//span[normalize-space()='ignore'] | //span[normalize-space()='Ignore'] | //span[contains(text(),'Continue')]")
    protected WebElement ignoreDuplicateRecord;
    @FindBy(xpath = "//div[@class='mat-card-avatar mdo-small ng-star-inserted']/../../..")
    protected WebElement profileIcon;
    @FindBy(xpath = "//div[@class='mdo-avatar']")
    protected WebElement profileIcon1;
    @FindBy(xpath = "//span[contains(text(),'Sign out')]")
    protected WebElement signOut;
    @FindBy(xpath = "//h4[contains (text(), 'Default view')]")
    protected WebElement defaultView;
    @FindBy(xpath = "(//lib-button[@libhtmltooltip='Switch between views'])[1]")
    protected WebElement viewDropDownIcon;
    @FindBy(xpath = "//span[normalize-space()='Approve']//..//..//..//..//mat-icon")
    protected WebElement approveDropDownIcon;
    @FindBy(xpath = "//button[normalize-space()='Send for correction']")
    protected WebElement sendForCorrectionOption;
    @FindBy(xpath = "//p[contains(text(),'Send for correction')]/../../..//input")
    protected WebElement sendToUser;
    @FindBy(xpath = "//div[contains(text(),'Comments')]//..//..//textarea")
    protected WebElement rejectionCommentBox;
    @FindBy(xpath = "//span[normalize-space()='Submit']")
    protected WebElement submitButtonRejectionFlow;
    @FindBy(xpath = "//button[contains(text(),'Save as draft')]")
    protected WebElement draft;
    @FindBy(xpath = "//h4[normalize-space()='My requests']")
    protected WebElement myRrequestHeader;
    @FindBy(xpath = "//button[contains(text(),'Edit')]")
    protected WebElement edit;
    @FindBy(xpath = "//button[normalize-space()='Material Master - QA'] | //button[normalize-space()='MaterialCreationFlow'] | //button[normalize-space()='SequentialMaterial']")
    protected WebElement materialMasterRecordOption;
    @FindBy(xpath = "//th[@id='STATUS']//input[@placeholder='Filter'] | //th[@id='STATUS']//p[text()='Filter']")
    protected WebElement statusFilter;
    @FindBy(xpath = "//span[@class=\"mat-option-text\"]//div[text()=' SYS -- System ']")
    protected WebElement systemOption;
    @FindBy(xpath = "(//span[contains(text(),'Save')])[1]")
    protected WebElement uSaveBtn;
    @FindBy(xpath = "(//span[contains(text(),'Save')])[2]")
    protected WebElement uSaveBtnFormView;
    @FindBy(xpath = "//h4[contains(text(),'All errors')]")
    protected WebElement allerros;
    @FindBy(xpath = "//mat-icon[normalize-space()='chevron_right']")
    protected WebElement expandHeaderData;
    @FindBy(xpath = "//mat-icon[normalize-space()='chevron_right'][1]")
    protected WebElement expandPlantData;
    @FindBy(xpath = "//tbody/tr[1]/td[3]")
    protected WebElement materialMasterNum;
    @FindBy(xpath = "//mat-card[1]/div[4]/div[1]/table[1]/tbody[1]/tr[1]/td[1]")
    protected WebElement searchedValue;

    /*
     * New record Page Locators
     */
    @FindBy(xpath = "//p[contains(text(),'Material Master')]")
    protected WebElement dMaterialMaster;
    @FindBy(xpath = "//button[normalize-space()='Material Master - QA'] | //button[normalize-space()='MaterialCreationFlow']")
    protected WebElement materialMasterRoleValue;
    @FindBy(xpath = "//p[normalize-space()='Industry sector']//..//..//div//input | //p[normalize-space()='Industry Sector']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement industrySec;
    @FindBy(xpath = "//div[@class='mdo-notice f-row mdo-notice-error'] | //div[@class='mdo-notice f-row mdo-notice-warning']")
    protected WebElement errorMessage;
    @FindBy(xpath = "//p[normalize-space()='Material Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement materialGroup;
    @FindBy(xpath = "//span[normalize-space()='00104 -- Mechanics']")
    protected WebElement mechanicOptionMaterialGroup;
    @FindBy(xpath = "//span[contains(text(),'Generate description')]")
    protected WebElement generateDesc;
    @FindBy(xpath = "//pros-transaction-generate-description[1]/div[2]/div[1]/form[1]/div[2]/div[1]/div[1]/input[1]")
    protected WebElement claS;
    @FindBy(xpath = "//p[normalize-space()='Loading Group']//..//..//mat-icon")
    protected WebElement loading;
    @FindBy(xpath = "//button[contains(text(),'Copy')] | //button[normalize-space()='Copy']")
    protected WebElement copy;
    @FindBy(xpath = "//button//span[contains(text(),'Copy')]")
    protected WebElement copyButton;
    @FindBy(xpath = "//mat-drawer-container[1]/mat-drawer-content[1]/div[1]/div[1]/div[1]/div[1]/input[1]")
    protected WebElement recordno;
    @FindBy(xpath = "//div[1]/div[1]/pros-transaction-hierarchy-list[1]/div[1]/mat-tree[1]/mat-tree-node[2]/div[1]/div[1]")
    protected WebElement plantD;
    @FindBy(xpath = "//div[1]/mat-tree[1]/mat-tree-node[3]/div[1]/div[1]/lib-text-line[1]/p[1]")
    protected WebElement plantDatatwo;
    @FindBy(xpath = "//mat-tree-node[5]/div[1]/div[1]/lib-text-line[1]/p[1]")
    protected WebElement valuationD;
    @FindBy(xpath = "//span[contains(text(),'Copy')]")
    protected WebElement copyBtn;
    @FindBy(xpath = "//div[1]/div[1]/div[2]/div[1]/lib-text-line[1]/h4[1]")
    protected WebElement newRecordTitle;
    @FindBy(xpath = "//div[1]/mat-tree[1]/mat-tree-node[3]/div[1]/div[1]/lib-text-line[1]/p[1]")
    protected WebElement newPlantD;
    @FindBy(xpath = "//p[normalize-space()='Source - List']//..//..//input[@placeholder='Select any one...']")
    protected WebElement sourceListDescription;
    @FindBy(xpath = "//div[@role='listbox']//mat-option[1] | //div[@role='listbox']//mat-option[2]")
    protected WebElement dropValue;
    @FindBy(xpath = "//div[@role='listbox']//mat-option[1]")
    protected WebElement dropValue1;
    @FindBy(xpath = "//span[normalize-space()='0004 -- Make to order/Assem.']")
    protected WebElement generalItemCatCamp0004Option;
    @FindBy(xpath = "//div[@role='listbox']//mat-option[2]")
    protected WebElement dropValue2;
    @FindBy(xpath = "//span[contains (text(),'Spare Part')]")
    protected WebElement sparePartOption;
    @FindBy(xpath = "//button[normalize-space()='SequentialMaterial'] | //button[normalize-space()='Material Creation Process'] | //button[normalize-space()='MaterialCreationFlow'] | //button[contains(text(),'Sequential Flow')]")
    protected WebElement sequentialMaterialOption;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v1'])[1]")
    protected WebElement hierarchyV1Option;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v10'])[1]")
    protected WebElement hierarchyV10Option;
    @FindBy(xpath = "//button[normalize-space()='Cross Data Set Auto Extension']")
    protected WebElement crossDataSetAutoExtensionFlow;

    /*
     * Material creation flow fields
     */

    @FindBy(xpath = "//p[normalize-space()='Material Type']//..//..//..//div//input | //p[normalize-space()='Material Type']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement materialType;
    @FindBy(xpath = "//p[normalize-space()='External Material Group (H)']//..//..//div//input | //p[normalize-space()='External Material Group (H)']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement externalMaterialGroupH;
    @FindBy(xpath = "//p[normalize-space()='Purchasing Org']//..//..//div//input | //p[normalize-space()='Purchasing Org']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement purchasingOrg;
    @FindBy(xpath = "//p[normalize-space()='X-Plant Material Status']//..//..//div//mat-icon")
    protected WebElement xPlantMaterialStatusField;
    @FindBy(xpath = "//div[@role='listbox']//mat-option[3]//span")
    protected WebElement dropValue3;
    @FindBy(xpath = "//p[text()='Storage Data ']//..//..//mat-icon[text()='plus']")
    protected WebElement plusStorageData;
    @FindBy(xpath = "//label[@for='mat-checkbox-275-input']//span[@class='mat-checkbox-inner-container']")
    protected WebElement firstOptionStorageData;
    @FindBy(xpath = "//p[@class='xsmall strong ng-star-inserted'][normalize-space()='Manufacturer Part Number']//..//..//..//div//input")
    protected WebElement manufacturerPartNum;
    @FindBy(xpath = "(//div//p[normalize-space()='Automation Number']/following::div/input)[1] | (//div//p[normalize-space()='Automation number']/following::div/input)[1]")
    protected WebElement automationNumberField;
    @FindBy(xpath = "//span[@class='mat-option-text']//..//..//mat-option//span[1]")
    protected WebElement dropValueLoading;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']//..//..//..//..//p[contains(text(),'Add')]")
    protected WebElement plantdataPlusIcon;
    @FindBy(xpath = "//span[contains(text(),' 0004 -- PLANT 0004')]")
    protected WebElement plantvalue;
    @FindBy(xpath = "//span[contains(text(),' Apply ')] | //span[contains(text(),'Apply')]")
    protected WebElement applyBtn;
    @FindBy(xpath = "//input[@aria-checked='true']")
    protected WebElement selectedHierarchy;
    @FindBy(xpath = "//p[normalize-space()='Availibility Check']//..//..//div//input")
    protected WebElement availibilityCheckInput;
    @FindBy(xpath = "//div//p[normalize-space()='MRP Type']//..//..//..//div/input")
    protected WebElement mrpType;
    @FindBy(xpath = "//p[contains(text(),'MRP Type')]")
    protected WebElement mrpTypeField;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data']//..//..//..//..//p[contains(text(),'Add')]")
    protected WebElement valuationPlusIcon;
    @FindBy(xpath = "//lib-filter-option[1]//label[@class='mat-checkbox-layout'][1]")
    protected WebElement valuationFirstOption;
    @FindBy(xpath = "//p[normalize-space()='Valuation Cat.']//..//..//..//div//input | //p[normalize-space()='Valuation Cat.']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement valCat;
    @FindBy(xpath = "//span[contains(text(),'NEW -- NEW')]")
    protected WebElement newCheckbox;
    @FindBy(xpath = "//span[contains(text(),'Submit')]")
    protected WebElement submitBtn;
    @FindBy(xpath = "//button[normalize-space()='View process log']")
    protected WebElement viewPLog;
    @FindBy(xpath = "//*[@id=\"mat-expansion-panel-header-21\"]")
    protected WebElement expandLogs;
    @FindBy(xpath = "(//span[normalize-space()='Completed']//..//..//..//..//..//p[contains(text(),'View changes')])[1] | (//span[normalize-space()='COMPLETED']//..//..//..//..//..//p[contains(text(),'View changes')])[1]")
    protected WebElement completedViewProcessLog;
    @FindBy(xpath = "(//span[normalize-space()='Completed']//..//..//..//..//..//p[contains(text(),'View email logs')])[1] | (//span[normalize-space()='COMPLETED']//..//..//..//..//..//p[contains(text(),'View email logs')])[1]")
    protected WebElement viewEmailLogs;
    @FindBy(xpath = "(//lib-text-line//P[text()=' View '])[1]")
    protected WebElement viewPotentialOwner;
    @FindBy(xpath = "//h4[normalize-space()='View details']")
    protected WebElement viewDetailsHeader;
    @FindBy(xpath = "//div[@class='message-list f-col']//tr[1]//td")
    protected WebElement firstRecordOfEmailLogs;

    /*
     * View process log
     */
    @FindBy(xpath = "//h4[normalize-space()='View process log']//..//..//..//..//mat-icon")
    protected WebElement closeIconForProcessLog;
    @FindBy(xpath = "//lib-button[@icon='times'] | //lib-button[@icon='times']//button")
    protected WebElement crossIconS;
    @FindBy(xpath = "//h4[normalize-space()='View details']//..//..//..//..//mat-icon")
    protected WebElement crossIconViewEmailLogs;
    @FindBy(xpath = "//h4[normalize-space()='View details']//..//..//..//..//mat-icon | //h4[normalize-space()='View changes']//..//..//..//..//mat-icon")
    protected WebElement crossIconViewChangePage;
    @FindBy(xpath = "(//lib-button[@icon='times'])[1]")
    protected WebElement crossIconNewRecord;
    @FindBy(xpath = "//span[normalize-space()='CANCELLED']")
    protected WebElement cancelledStatus;
    @FindBy(xpath = "//mat-icon[contains(@class,'diagram')]")
    protected WebElement instanceDiagramIcon;
    @FindBy(xpath = "//h4[contains(text(),'Process flow')]")
    protected WebElement processFlowHeader;
    @FindBy(xpath = "//draggable[1]/div[1]/img[1]")
    protected WebElement instanceDiagramImage;
    @FindBy(xpath = "//h4[contains(text(),'Process flow')]//..//..//..//..//mat-icon")
    protected WebElement closeIconProcessFlow;
    @FindBy(xpath = "//h4[normalize-space()='View changes']//..//..//..//..//mat-icon")
    protected WebElement closeIcoForViewChange;
    @FindBy(xpath = "//table//lib-button[@icon='ellipsis-h' and not(following-sibling::lib-button[@icon='ellipsis-h'])]")
    protected WebElement firstActionIconForInbox;
    @FindBy(xpath = "//button[contains(text(),'Approve')]")
    protected WebElement approveBtn;
    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    protected WebElement cancelBtn;
    @FindBy(xpath = "//h4[normalize-space()='Confirmation']")
    protected WebElement confirmationPopup;
    @FindBy(xpath = "//textarea")
    protected WebElement cancelTextInput;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmCancelPopup;
    @FindBy(xpath = "//div[@class='mat-slide-toggle-bar']//input[@aria-checked='true']")
    protected WebElement trueAutoClaimToggle;
    @FindBy(xpath = "//span[normalize-space()='N.A']")
    protected WebElement NA_Status;

    /*
     * Sequential workflow
     */
    @FindBy(xpath = "//h4[contains(text(),'SequentialMaterial')]")
    protected WebElement sequentialHeader;
    @FindBy(xpath = "//p[normalize-space()='Planning Cycle']//..//..//..//input")
    protected WebElement planingCycleField;
    @FindBy(xpath = "//p[normalize-space()='Last forecast']//..//..//..//input")
    protected WebElement lastForecastField;
    @FindBy(xpath = "//p[normalize-space()='DNU Fixed periods']//..//..//..//input")
    protected WebElement dnuFixedPeriods;
    @FindBy(xpath = "//p[contains(text(),'Forecast Parameters')]//..//..//lib-text-line//..//..//p[contains(text(),'Add')]")
    protected WebElement addForecastHierarchy;
    @FindBy(xpath = "//p[normalize-space()='Unit of Weight']//..//..//div//button | //p[normalize-space()='Unit of Weight']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement unitOfWeightField;
    @FindBy(xpath = "//p[normalize-space()='Volume unit']//..//..//div//input | //p[normalize-space()='Volume unit']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement volumeUnitField;
    @FindBy(xpath = "//span[contains(text(),'Approve')] | //span[contains(text(),'Save')]")
    protected WebElement approveButton;
    @FindBy(xpath = "//button[contains(normalize-space(),'Claim')]")
    protected WebElement claim;
    @FindBy(xpath = "//button[normalize-space()='Unclaim']")
    protected WebElement unclaim;
    @FindBy(xpath = "//button[normalize-space()='Process log']")
    protected WebElement processLogOption;
    @FindBy(xpath = "//div[@class='display-heading ng-star-inserted']")
    protected WebElement lblText;
    @FindBy(xpath = "//button[contains(text(),' Description Change ')]")
    protected WebElement dChange;
    @FindBy(xpath = "//button[contains(text(),'View process log')] | //button[normalize-space()='Process log']")
    protected WebElement viewProcessLogOption;
    @FindBy(xpath = "//button[contains(text(),'Process log')]")
    protected WebElement processLog;
    @FindBy(xpath = "(//p[@class='base no-wrap ng-star-inserted'])[1]")
    protected WebElement processLogStatus;
    @FindBy(xpath = "//body/pros-root[1]/mat-sidenav-container[1]/mat-sidenav-content[1]/mat-sidenav-container[1]/mat-sidenav-content[1]/mat-sidenav-container[1]/mat-sidenav-content[1]/mat-sidenav-container[1]/mat-sidenav[1]/div[1]/ng-component[1]/pros-transaction-builder[1]/mat-drawer-container[1]/mat-drawer-content[1]/div[1]/div[1]/lib-button[1]/button[1]")
    protected WebElement ccrsIcon;
    @FindBy(xpath = "//pros-primary-navigation[1]/mat-sidenav-content[1]/mat-sidenav-container[1]/mat-sidenav-content[1]/pros-list-datatable[1]/div[1]/div[2]/div[1]/div[1]/lib-search[1]/div[1]/input[1]")
    protected WebElement dSearchBox;
    @FindBy(xpath = "//p[contains(text(),'Apply')]")
    protected WebElement apply;
    @FindBy(xpath = "//tbody/tr[1]/td[2]/lib-button[1]/button[1]/span[1]/mat-icon[1]")
    protected WebElement thDot;
    @FindBy(xpath = "//th[normalize-space()='Field Name']")
    protected WebElement fieldNameHeader;
    @FindBy(xpath = "//th[normalize-space()='Before Change']")
    protected WebElement beforeChangeHeader;
    @FindBy(xpath = "//th[normalize-space()='After Change']")
    protected WebElement afterChangeHeader;
    @FindBy(xpath = "(//mat-expansion-panel-header/span[1]/mat-panel-title[1]/div)[1]")
    protected WebElement processLogTitle;
    @FindBy(xpath = "//lib-button[contains(@libtooltip, 'comments')]")
    protected WebElement commentIconProcessLog;
    @FindBy(xpath = "//pros-chat-editor[@class='chat-editor-outer']")
    protected WebElement chatBoxComment;
    @FindBy(xpath = "//lib-button[@icon='external-link-alt']")
    protected WebElement externalIcon;
    @FindBy(xpath = "//span[normalize-space()='COMPLETED']")
    protected WebElement statusCom;
    @FindBy(xpath = "//span[normalize-space()='Ready'] | //span[normalize-space()='READY']")
    protected WebElement statusReady;
    @FindBy(xpath = "//p[normalize-space()='Header data'] | //lib-text-line[normalize-space()='Header data']")
    protected WebElement headerData;
    @FindBy(xpath = "//h4[normalize-space()='Form view']//..//..//..//..//mat-icon")
    protected WebElement crossIconFormView;
    @FindBy(xpath = "//p[normalize-space()='PIR data']")
    protected WebElement PIRdata;
    @FindBy(xpath = "(//div[contains(text(),'HERS Material')])[1]")
    protected WebElement HERSMaterialGrid;
    @FindBy(xpath = "(//div[contains(text(),'HERS Material')])[1]")
    protected WebElement HERStab;
    @FindBy(xpath = "/p[normalize-space()='Purchase value key']//..//..//div//input")
    protected WebElement purchasingValueKey;
    @FindBy(xpath = "//h2[contains(text(),'Design')]")
    protected WebElement design;
    @FindBy(xpath = "//h4[contains(text(),' Process log ')]")
    protected WebElement pTitle;
    @FindBy(xpath = "//p[contains(text(),'%s')]")
    protected WebElement currentDate;
    @FindBy(xpath = "//span[contains(text(),'SUCCESS')]")
    protected WebElement statusSuccessTxt;
    @FindBy(xpath = "//lib-button[@icon='times']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement crossP;
    @FindBy(xpath = "//div[contains(text(),' Flows ')] | (//span[normalize-space()='Flows'])[1]")
    protected WebElement flowTab;
    @FindBy(xpath = "//span[contains(text(),'Manage flows')]")
    protected WebElement manageFlowBtn;
    @FindBy(xpath = "//div[@class='container-fluid container-cards-pf']")
    protected WebElement spac;
    @FindBy(xpath = "//div[@class='container-fluid container-cards-pf']")
    protected WebElement spacRecord;
    @FindBy(xpath = "//div[@class='mdo-field-input ng-star-inserted']//input")
    protected WebElement valuesOfTransaction;
    @FindBy(xpath = "//pros-list-datatable[1]/div[1]/div[2]/div[1]/div[1]/lib-search[1]/div[1]//input")
    protected WebElement searchB;
    @FindBy(xpath = "//p[normalize-space()='Apply']")
    protected WebElement applySearch;
    @FindBy(xpath = "(//div[@class='mdo-search-pill f-row'])[2]//..//mat-icon[@data-mat-icon-name='fa-times'] | //input[@data-placeholder='Search']/ancestor::div[@class='mdo-search-pill f-row']/mat-icon[@data-mat-icon-name='fa-times']")
    protected WebElement clearSearch;
    @FindBy(xpath = "//pros-one-view-builder//input[@data-placeholder='Search'] | //input[@data-placeholder='Search']")
    protected WebElement searchPlaceHolder;
    @FindBy(xpath = "//tr[1]//td//lib-text-line//p[text()=' System '] | //tr[1]//td//lib-text-line//p[text()='SYS -- System ']")
    protected WebElement systemStatusFirstRow;
    @FindBy(xpath = "//input[@id='user_submit']")
    protected WebElement log;
    @FindBy(xpath = "//mat-sidenav-container[1]/mat-sidenav-content[1]/pros-login[1]/div[1]/div[1]/form[1]/div[1]/lib-input[1]/div[1]/div[1]/input[1]")
    protected WebElement usernameProd;
    @FindBy(xpath = "//p[contains(text(),'Production')]")
    protected WebElement prodEnv;
    @FindBy(xpath = "//th[@id='DATECREATED']//pros-inline-table-column-filter")
    protected WebElement createdOnFilter;
    @FindBy(xpath = "//span[contains(text(),'Industry Sector')]")
    protected WebElement industryFilter;
    @FindBy(xpath = "//input[@data-placeholder='Search filters']")
    protected WebElement searchFilter;
    @FindBy(xpath = "(//p[contains(text(),'Material is Configurable')])[1]")
    protected WebElement materialIsConfOption;
    @FindBy(xpath = "//div[1]/lib-checkbox[1]/mat-checkbox[1]/label[1]/span[1]")
    protected WebElement checkboxMaterialIsConfigurable;
    @FindBy(xpath = "//span[contains(text(),'Base Unit of Measure')]")
    protected WebElement baseUnitFilter;
    @FindBy(xpath = "//span[contains(text(),'Material is Configurable')]")
    protected WebElement materialIsConfigurableFilter;
    @FindBy(xpath = "(//div[@class='mat-calendar-content'])[1]//span[normalize-space()='1']")
    protected WebElement startDate3;
    @FindBy(xpath = "//div[contains(text(),'End')]")
    protected WebElement endDateTab;
    @FindBy(xpath = "(//span[@class='mat-calendar-body-cell-content mat-focus-indicator'][normalize-space()='10'])[2] | (//mat-calendar[@class='mat-calendar custom-range-calender'])[2]//..//span[normalize-space()='10']")
    protected WebElement endDate10;
    @FindBy(xpath = "//th[@id='DATEMODIFIED']//pros-inline-table-column-filter")
    protected WebElement modifiedOnFilter;
    @FindBy(xpath = "(//span[normalize-space()='Apply'])[1]")
    protected WebElement applyDatePicker;
    @FindBy(xpath = "//tbody/tr[1]/td[2]//p")
    protected WebElement firstValueMaterialMaster;
    @FindBy(xpath = "//span[contains(text(),'System')]/following-sibling::mat-icon | //span[contains(text(),'SYS')]/following-sibling::mat-icon")
    protected WebElement closeSystemFilter;
    @FindBy(xpath = "//mat-icon[normalize-space()='filter'] | (//button[@class='mdo-filter-pill'])[1]")
    protected WebElement filterIcon;
    @FindBy(xpath = "//span[normalize-space()='Is not']")
    protected WebElement isNotFilter;
    @FindBy(xpath = "//p[normalize-space()='Industry Sector'] | //p[normalize-space()='Industry sector']")
    protected WebElement filterIndustrySector;
    @FindBy(xpath = "//p[normalize-space()='SAP Material Number'] | //p[@class='base ng-star-inserted'][normalize-space()='SAP Number']")
    protected WebElement sapMaterialNumberFilter;
    @FindBy(xpath = "//lib-chip-list[@class='chips-list']//textarea")
    protected WebElement sapMaterialNumberInputField;
    @FindBy(xpath = "//p[normalize-space()='View integration logs']")
    protected WebElement viewIntegrationLogs;
    @FindBy(xpath = "//h4[normalize-space()='Integration log']")
    protected WebElement integrationLogsHeader;
    @FindBy(xpath = "//h4[normalize-space()='Integration log']//..//..//..//..//mat-icon")
    protected WebElement closeIntegrationLogsView;
    @FindBy(xpath = "//mat-list-item[3]/div[1]/lib-checkbox[1]/mat-checkbox[1]/label[1]/span[1]")
    protected WebElement valueFMCG_IndustrySectorFilter;
    @FindBy(xpath = "//span[contains (text(),' Mechanical engineering')]")
    protected WebElement valueMechanicalEng_IndustrySectorFilter;
    @FindBy(xpath = "//span[contains (text(),' Chemical Industry')]")
    protected WebElement valueChemicalIndus_IndustrySectorFilter;
    @FindBy(xpath = "//mat-tree-node[4]//div[1]//div[1]//lib-text-line[1]//p[1]//label")
    protected WebElement valuationDataHierarchy;
    @FindBy(xpath = "//mat-tree-node[3]//div[1]//div[1]//lib-text-line[1]//p[1]//label//span//input[@aria-checked='true']")
    protected WebElement plantDataSelected;
    @FindBy(xpath = "//span[contains (text(),'Apply')] | //span[normalize-space()='Apply']")
    protected WebElement applyFilterButton;
    @FindBy(xpath = "(//button[@class='mdo-filter-pill info'])[2]")
    protected WebElement aplliedFilter;
    @FindBy(xpath = "//p[normalize-space()='Material Type']")
    protected WebElement filterMaterialType;
    @FindBy(xpath = "//mat-list-item[2]/div[1]/lib-checkbox[1]/mat-checkbox[1]/label[1]/span[1] | (//span[@class='mat-checkbox-inner-container'])[2]")
    protected WebElement valueSparePart_MaterialTypeFilter;
    @FindBy(xpath = "//p[normalize-space()='Material Description']")
    protected WebElement filterMaterialDesc;
    @FindBy(xpath = "//h4[normalize-space()='Material Description']//..//..//..//input")
    protected WebElement input_MaterialDescFilter;
    @FindBy(xpath = "//p[normalize-space()='Base Unit of measure'] | //p[normalize-space()='Base Unit of Measure']")
    protected WebElement filterBaseUnitOfMeasure;
    @FindBy(xpath = "//mat-list-item[2]/div[1]/lib-checkbox[1]/mat-checkbox[1]/label[1]/span[1] | //span[contains (text(), ' Percentage')]")
    protected WebElement valuePercentage_BaseUnitFilter;
    @FindBy(xpath = "(//div[@class='mdo-search-pill f-row'])[4]//..//input[@data-placeholder='Search'] | (//input[@placeholder='Search'])[2]")
    protected WebElement searchAdvanceFilter;
    @FindBy(xpath = "//span[contains(text(),'Each')]")
    protected WebElement eachValueOfBaseUnitOfMaser;
    @FindBy(xpath = "//span[@class='filter-text ng-star-inserted']//..//mat-icon[normalize-space()='times'] | (//button[@class='mdo-filter-pill info'][1]//..//..//mat-icon)[1]")
    protected WebElement clearAppliedFiler;
    @FindBy(xpath = "//th[@id='STATUS']//input[@placeholder='Filter']")
    protected WebElement filterStatusDropdown;
    @FindBy(xpath = "//tbody/tr[1]/td[8]")
    protected WebElement firstValueOfStatus;
    @FindBy(xpath = "//th[@id='STATUS']//mat-icon[@role='img'][normalize-space()='times']")
    protected WebElement clearIconForStatusFilter;
    @FindBy(xpath = "//tr[2]//th[7][@id='USERMODIFIED']")
    protected WebElement filterModifiedByDropdown;
    @FindBy(xpath = "//tbody/tr[1]/td[7]")
    protected WebElement firstValueOfModifiedBy;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate mdo-icons-light mat-icon-no-color'][normalize-space()='times']")
    protected WebElement clearIconForModifiedByFilter;
    @FindBy(xpath = "//span[@class='filter-value'][normalize-space()='ellipsis-h'] | (//mat-icon[@class='mat-icon notranslate fa-ellipsis-h mdo-icons mat-icon-no-color'])[1]")
    protected WebElement threeDotsAdvanceFilter;
    @FindBy(xpath = "//button[normalize-space()='Reset']")
    protected WebElement resetButton;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmButton;
    @FindBy(xpath = "//span[normalize-space()='Industry Sector'] | //span[normalize-space()='Industry sector']")
    protected WebElement appliedIndusSectorFilter;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate mdo-icons mat-icon-no-color'][normalize-space()='ellipsis-h'] | (//mat-icon[@class='mat-icon notranslate fa-ellipsis-h mdo-icons mat-icon-no-color'])[1]")
    protected WebElement threeDotsIconAppliedFilter;
    @FindBy(xpath = "//button[normalize-space()='Save as...']")
    protected WebElement saveAsOption;
    @FindBy(xpath = "//p[contains (text(), 'Filter name')]//..//..//..//input")
    protected WebElement filterNameInput;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveButtonFilterPopup;
    @FindBy(xpath = "(//span[@class='filter-value'])[3] | (//span[@class='filter-value'])[2] | (//button[@class='mdo-filter-pill'])[2]")
    protected WebElement storedFiltersIcon;
    @FindBy(xpath = "//span[normalize-space()='Cancel']")
    protected WebElement cancelButtonFilterPopup;
    @FindBy(xpath = "//p[contains(text(),'Date Created')]")
    protected WebElement dateCreatedFilter;
    @FindBy(xpath = "//tbody/tr[1]/td[4]")
    protected WebElement firstValueCreatedOnDateInTable;
    @FindBy(xpath = "//button[normalize-space()='Delete']")
    protected WebElement deleteSavedFilters;
    @FindBy(xpath = "//h4[text()='No records to display']")
    protected WebElement noRecordsToDisplay;
    @FindBy(xpath = "//span[text()='Yes']")
    protected WebElement confirmDelete;
    @FindBy(xpath = "//div[@class='f-row list-pagination ng-star-inserted']//p")
    protected WebElement paginationValue;
    @FindBy(xpath = "//p[normalize-space()='Manufacturer Part Number']")
    protected WebElement manufacturerPartNumFilterTab;
    @FindBy(xpath = "//h4[normalize-space()='Manufacturer Part Number']//..//..//..//input")
    protected WebElement inputManufacturerPartNumFilter;
    @FindBy(xpath = "(//lib-button[@libhtmltooltip='Switch between views'])[1]")
    protected WebElement dropDownViewICon;
    @FindBy(xpath = "//button[normalize-space()='New view']")
    protected WebElement newViewOption;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveButtonView;
    @FindBy(xpath = "//button[normalize-space()='Default view']")
    protected WebElement defaultViewOption;
    @FindBy(xpath = "//mat-icon[normalize-space()='cog'] | //lib-button[@icon='cog']//span[@class='mat-button-wrapper']")
    protected WebElement settingIcon;
    @FindBy(xpath = "//div[@class='f-row breadcrum-toolbar']//mat-icon[normalize-space()='ellipsis-h'] | (//lib-button[@libhtmltooltip='More actions'])[1]")
    protected WebElement threeDotsIconForView;
    @FindBy(xpath = "//button[normalize-space()='Delete view']")
    protected WebElement deleteViewOption;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmDeleteView;
    @FindBy(xpath = "//div[@class='f-row mdo-pagination']//lib-button[@icon='chevron-right']")
    protected WebElement nextPage;
    @FindBy(xpath = "//button[normalize-space()='Summary']")
    protected WebElement summaryOption;
    @FindBy(xpath = "//lib-section[@text='Flows']//..//button[2]")
    protected WebElement flowMaterialMasterRecordoption;
    @FindBy(xpath = "//div[@class='f-row breadcrum-toolbar']//lib-button//mat-icon[@fonticon='fa-times']")
    protected WebElement closeIcon;
    @FindBy(xpath = "//lib-section[@text='Flows']//..//button[3]")
    protected WebElement formClassnClassTypeOption;
    @FindBy(xpath = "//button[normalize-space()='Download templates']")
    protected WebElement downloadTemplatesOption;
    @FindBy(xpath = "//div[@class='scroll-height']//button[2]")
    protected WebElement descriptionOption;

    /*
     * Home page
     */
    @FindBy(xpath = "//span[normalize-space()='Home']")
    protected WebElement homeTab;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Inbox'] | //div[contains(text(),'Inbox')]")
    protected WebElement inboxMenu;
    @FindBy(xpath = "(//h4[contains(text(),'Material Master')])[1]//..//..//..//..//mat-icon[@fonticon='fa-times']")
    protected WebElement closeApproverScreen;
    @FindBy(xpath = "//input[@data-placeholder='Search by record number'] | (//input[@type='text'])[2]")
    protected WebElement searchBoxInboxMenu;
    @FindBy(xpath = "//input[@placeholder='Search by bulk request id']")
    protected WebElement searchBoxBulkId;
    @FindBy(xpath = "//lib-text-line[normalize-space()='In progress']")
    protected WebElement inProgressMenu;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Completed']")
    protected WebElement completedMenu;
    @FindBy(xpath = "(//lib-text-line[normalize-space()='My requests'])[1]")
    protected WebElement myReqTab;
    @FindBy(xpath = "//lib-text-line[normalize-space()='System Errors'] | //lib-text-line[normalize-space()='System errors']")
    protected WebElement systemErrorsTab;
    @FindBy(xpath = "//input[@data-placeholder='Search by record number']")
    protected WebElement searchSystemErrorsTab;
    @FindBy(xpath = "//div[@class='mdo-search-pill f-row']//mat-icon[@role='img'][normalize-space()='times']")
    protected WebElement clearSearchSystemErrorsTab;
    @FindBy(xpath = "(//mat-icon[text()='arrow-rotate-right'])[1] | //mat-icon[@class='mat-icon notranslate fa-arrow-rotate-right mdo-icons mat-icon-no-color ng-star-inserted']")
    protected WebElement retriggerIcon;
    @FindBy(xpath = "//div[@class='mdo-notice f-row mdo-notice-success']")
    protected WebElement successRetrigger;
    @FindBy(xpath = "//span[normalize-space()='Flow']")
    protected WebElement flowFilter;
    @FindBy(xpath = "//span[normalize-space()='Task type']")
    protected WebElement taskFilter;
    @FindBy(xpath = "//div[@class='options']//lib-filter-option[1]//div[1]//label")
    protected WebElement firstOptionFilter;
    @FindBy(xpath = "//tbody/tr[1]")
    protected WebElement firstRecordFromList;
    @FindBy(xpath = "//lib-section[@text='Flows']//..//button[1]")
    protected WebElement flowList;
    @FindBy(xpath = "//button[normalize-space()='Material Creation Process'] | //button[normalize-space()='MaterialCreationFlow']")
    protected WebElement materialCreationRecord;
    @FindBy(xpath = "//span[normalize-space()='ERSA']| //span[normalize-space()='ERSA -- Spare Part']")
    protected WebElement sparePartMaterialOption;
    @FindBy(xpath = "//div[contains (@class, 'cdk-overlay-pane')]")
    protected WebElement successMessageToast;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']//..//..//..//p[normalize-space()='Add...']")
    protected WebElement plantDataAddHierarchy;
    @FindBy(xpath = "//p[normalize-space()='Sales Data']//..//..//..//p[normalize-space()='Add...']")
    protected WebElement salesDataAddHierarchy;
    @FindBy(xpath = "//span[contains (text(),'0002')]")
    protected WebElement plantDataOption0002;
    @FindBy(xpath = "//div[@class='dropdown-search-wrapper']//mat-icon[@role='img'][normalize-space()='search']//..//input")
    protected WebElement searchBoxHierarchy;
    @FindBy(xpath = "//div[@class='dropdown-option text-overflow']//label")
    protected WebElement selectSearchedOption;
    @FindBy(xpath = "//p[normalize-space()='Plant:0001 -- PLANT 0001'] | (//p[normalize-space()='Plant:0001'])[1]")
    protected WebElement plant0001Option;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data']//..//..//..//p[normalize-space()='Add...']")
    protected WebElement valuationDataAddHierarchy;
    @FindBy(xpath = "//lib-text-line[contains(text(),'Sales Organisation:0001 -- Sales Org. 001')]")
    protected WebElement salesOrganisationData;
    @FindBy(xpath = "//div[@class='mat-chip-list-wrapper']//input")
    protected WebElement searchClassDropdown;
    @FindBy(xpath = "//div[@class='dropdown-search-wrapper ng-star-inserted']//div[@class='mdo-search-pill f-row']//input[@placeholder='Search']")
    protected WebElement searchBoxClassDropdown;
    @FindBy(xpath = "//lib-filter-option[1]//div[1]")
    protected WebElement selectFirstValueClassDropdown;
    @FindBy(xpath = "//lib-chip[@class='lib-chip ng-star-inserted']//span")
    protected WebElement firstOptionSearchClass;
    @FindBy(xpath = "//td[normalize-space()='Type']")
    protected WebElement typeAttributes;
    @FindBy(xpath = "//td[normalize-space()='Grit']")
    protected WebElement gritAttributes;
    @FindBy(xpath = "//p[normalize-space()='Plant:0001 -- PLANT 0001'] | //p[normalize-space()='Plant:0001']")
    protected WebElement plantData0001;
    @FindBy(xpath = "//p[normalize-space()='Valuation Type:N.A -- Not Applicable']")
    protected WebElement valuationDataNA;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']//..//..//..//p[normalize-space()='Add...']")
    protected WebElement addPlantData;
    @FindBy(xpath = "(//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Plant Data'])[1] | (//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Plant'])[1]")
    protected WebElement plantDataGrid;
    @FindBy(xpath = "//div[@class='dropdown-search-wrapper']//mat-icon[@role='img'][normalize-space()='search']//..//input")
    protected WebElement searchPlantData;
    @FindBy(xpath = "//span[contains(text(), 'PLANT 0001')]")
    protected WebElement plant0001InTableList;
    @FindBy(xpath = "//span[contains(text(), '0002')]")
    protected WebElement plant0002;
    @FindBy(xpath = "//th[normalize-space()='']//..//..//..//tr[1]//td[6]")
    protected WebElement plantVerifyInTable;
    @FindBy(xpath = "//th[normalize-space()='']//..//..//..//tr[1]//td[7]")
    protected WebElement MRPVerifyInTable;
    @FindBy(xpath = "//p[normalize-space()='Plant:0002 -- Prospecta US Plant2'] | //p[normalize-space()='Plant:Prospecta US Plant2'] | //p[contains(text(),'Plant:0002')]")
    protected WebElement plant0002Grid;
    @FindBy(xpath = "//p[normalize-space()='Plant:0003 -- Melbourne Plant3'] | //p[normalize-space()='Plant:Melbourne Plant3'] | //p[contains(text(),'Plant:0003')]")
    protected WebElement plant0003Grid;
    @FindBy(xpath = "//p[normalize-space()='Plant:0004 -- PLANT 0004'] | //p[normalize-space()='Plant:PLANT 0004'] | //p[contains(text(),'Plant:0004')]")
    protected WebElement plant0004Grid;
    @FindBy(xpath = "//p[normalize-space()='Plant:0005 -- PLANT 0005'] | //p[normalize-space()='Plant:PLANT 0005']")
    protected WebElement plant0005Grid;
    @FindBy(xpath = "//span[contains(text(), '0003')]")
    protected WebElement plant0003;
    @FindBy(xpath = "//p[normalize-space()='Storage Location:0003 -- Storage Location 003']")
    protected WebElement storageLocation0003ForPlant0003;
    @FindBy(xpath = "//div[@class='f-row breadcrum-head']//h4")
    protected WebElement summaryRecord;
    @FindBy(xpath = "//p[normalize-space()='Storage Data']//..//..//..//p[normalize-space()='Add...']")
    protected WebElement storageDataAdd;
    @FindBy(xpath = "//p[normalize-space()='Storage Location:0001 -- Storage Location 0001']")
    protected WebElement storageLocation0001ForPlant0001;
    @FindBy(xpath = "//p[normalize-space()='Storage Location:002 -- Storage location 002']")
    protected WebElement storageLocation0002ForPlant0002;
    @FindBy(xpath = "//p[normalize-space()='Valuation Type:REFURB -- REFURB']")
    protected WebElement valuationTypeForPlant0003;
    @FindBy(xpath = "//p[normalize-space()='Valuation Type:NEW -- NEW']")
    protected WebElement valuationTypeForPlant0002;
    @FindBy(xpath = "(//p[normalize-space()='Valuation Type:1 -- 1'])[1]")
    protected WebElement valuationType1__1;
    @FindBy(xpath = "(//span[normalize-space()='0001 -- Sales Org. 001'])[1]//mat-icon | (//span[contains (text(),' 01 -- Distribtn Channel 01 ')])[1]//mat-icon")
    protected WebElement salesOrg001Plus;
    @FindBy(xpath = "//span[normalize-space()='02 -- Distribtn Channel 02']//mat-icon | (//span[contains (text(),' 02 -- Distribtn Channel 02 ')])[1]//mat-icon")
    protected WebElement distChannel02Plus;
    @FindBy(xpath = "(//span[normalize-space()='0001 -- Sales Org. 001'])[1]")
    protected WebElement salesOrg001;
    @FindBy(xpath = "(//span[normalize-space()='0002 -- Sales Org. 002'])[1]")
    protected WebElement salesOrg002;
    @FindBy(xpath = "//span[normalize-space()='01 -- Distribtn Channel 01']//mat-icon | (//div[contains (text(),' 0001 -- Sales Org. 001 ')])[2]//mat-icon")
    protected WebElement distChannel01Plus;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data']//..//..//..//p[normalize-space()='Add...']")
    protected WebElement valuationDataAdd;
    @FindBy(xpath = "//lib-filter-option[1]/div[1]/lib-checkbox[1]/mat-checkbox[1]/label[1]/span[2]")
    protected WebElement firstOptionFromHierarchy;
    @FindBy(xpath = "//span[@class='mat-checkbox-inner-container']")
    protected WebElement searchedPantValue;
    @FindBy(xpath = "//*[contains(text(),'FirstClass')]")
    protected WebElement staticClassLocator_FirstClass;

    @FindBy(xpath = "//h4[normalize-space()='Language Grid']//..//..//mat-icon[text()='plus'] | //h5[normalize-space()='Language Grid']//..//..//mat-icon[text()='plus']")
    protected WebElement addRowLanguageGrid;
    @FindBy(xpath = "//p[normalize-space()='Language']//..//..//div//input")
    protected WebElement languageInput;
    @FindBy(xpath = "//span[normalize-space()='de -- German']")
    protected WebElement germanLanguage;
    @FindBy(xpath = "//span[normalize-space()='ar -- Arabic']")
    protected WebElement arabicLanguage;
    @FindBy(xpath = "//p[normalize-space()='Material Description']//..//..//..//div//input")
    protected WebElement materialDescriptionFieldInput;
    @FindBy(xpath = "//div[@class='mdo-constrained-right']//lib-button[@type='major']")
    protected WebElement saveFormView;
    @FindBy(xpath = "//td[@role='cell']//lib-button[@type='plain']//mat-icon[@role='img'][normalize-space()='ellipsis-h'] | //td[@role='cell']//lib-button[@type='plain']//mat-icon[@role='img']")
    protected WebElement actionIconGrid;
    @FindBy(xpath = "//button[normalize-space()='Delete Row']")
    protected WebElement deleteRowOption;
    @FindBy(xpath = "//span[@class='info-link']")
    protected WebElement viewRecord;
    @FindBy(xpath = "//p[normalize-space()='Material Description']//..//..//..//input")
    protected WebElement materialDescReviewer;
    @FindBy(xpath = "//h5[normalize-space()='Generate description']")
    protected WebElement generateDescriptionLabel;
    @FindBy(xpath = "//p[normalize-space()='Division']//..//..//..//div//input | //p[normalize-space()='Division']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement divisionField;
    @FindBy(xpath = "//p[normalize-space()='Manufacturer Part Number']//..//..//..//input")
    protected WebElement manufacturerField;
    @FindBy(xpath = "//p[normalize-space()='Gross weight']//..//..//..//input | //p[normalize-space()='Gross Weight']//..//..//..//input")
    protected WebElement grossWeightField;
    @FindBy(xpath = "//p[normalize-space()='Net Weight']//..//..//..//input")
    protected WebElement netWeightField;
    @FindBy(xpath = "//p[normalize-space()='Net Weight']")
    protected WebElement netWeightLabel;
    @FindBy(xpath = "//p[normalize-space()='Maximum Stock Level']//..//..//..//input")
    protected WebElement maxStockLevelField;
    @FindBy(xpath = "//input[@placeholder='Select class']")
    protected WebElement classDescriptionInputField;
    @FindBy(xpath = "//span[normalize-space()='BEARING -- BALL']")
    protected WebElement bearingBallClassOption1;
    @FindBy(xpath = "//p[contains(text(),'Procurement Type')]//..//..//div//input | //p[normalize-space()='Procurement Type']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement procurementTypeFieldInput;
    @FindBy(xpath = "//p[normalize-space()='General Item Cat. Group']//..//..//..//mat-icon")
    protected WebElement generalItemCatGroup;
    @FindBy(xpath = "//p[normalize-space()='General Item Cat. Group']//..//..//div//input | //p[normalize-space()='General Item Cat. Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement generalItemCatGroupInput;
    @FindBy(xpath = "//p[contains(text(),'Planned Delivery Time')]//..//..//..//input")
    protected WebElement plannedDeliveryTimeField;
    @FindBy(xpath = "//p[contains(text(),'Reorder Point')]//..//..//..//input")
    protected WebElement reorderPointField;
    @FindBy(xpath = "//h4[normalize-space()='All errors']//..//..//..//mat-icon")
    protected WebElement closeErrors;
    @FindBy(xpath = "//p[contains(text(),'Order Unit')]//..//..//..//mat-icon")
    protected WebElement orderUnitField;
    @FindBy(xpath = "//p[normalize-space()='Order Unit']//..//..//..//mat-icon")
    protected WebElement orderUnitField1;
    @FindBy(xpath = "(//p[contains(text(),'Order Unit')]//..//..//mat-icon)[2]")
    protected WebElement clearOrderUnitField;
    @FindBy(xpath = "//p[contains(text(),'Order Unit')]//..//..//div//input | //p[normalize-space()='Order Unit']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement orderUnitFieldInput;
    @FindBy(xpath = "//p[normalize-space()='Manufacturer']")
    protected WebElement manufacturerLabel;
    @FindBy(xpath = "//h5[normalize-space()='HERS Material Grid']//..//..//..//mat-icon[text()='plus'] | //h5[normalize-space()='HERS Material Grid']//..//..//..//mat-icon[@data-mat-icon-name='fa-plus']")
    protected WebElement plusIconHersGrid;
    @FindBy(xpath = "//p[normalize-space()='Manufacturer Part Number (Hers)']//..//..//..//input")
    protected WebElement mpnHersGrid;
    @FindBy(xpath = "//mat-sidenav[@id='right-side-nav-1']//mat-label//p[text()='Manufacturer']//..//..//..//input")
    protected WebElement manufacturerHersGrid;

    @FindBy(xpath = "//span[normalize-space()='Save'] | //pros-new-interface[@class='ng-star-inserted']//span[normalize-space()='Save']")
    protected WebElement saveButton;
    @FindBy(xpath = "//p[normalize-space()='Volume']//..//..//..//input")
    protected WebElement volumeField;
    @FindBy(xpath = "//p[normalize-space()='Var. order unit']/following::input[2] | //p[normalize-space()='Var. order unit']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement varOrderUnit;
    @FindBy(xpath = "//tr[1]/td[2]/lib-text-line[1]/p[1]")
    protected WebElement duplicateRecordFirst;
    @FindBy(xpath = "//span[normalize-space()='Approve'] | //button[normalize-space()='Approve']")
    protected WebElement approveButtonReviewer;
    @FindBy(xpath = "//button[normalize-space()='Approve']")
    protected WebElement approveButtonApprover;

    @FindBy(xpath = "//*[text()='Inbox request saved successfully']")
    protected WebElement sucessfullyApprovedTransientMessage;

    @FindBy(xpath = "//p[normalize-space()='Class']//..//..//input | (//p[normalize-space()='Class']//..//..//input)[2]")
    protected WebElement classField;
    @FindBy(xpath = "//span[text()=' BEARING -- BALL ']")
    protected WebElement bearingBallOption;
    @FindBy(xpath = "//span[contains (text(), 'abrasive_ba')]")
    protected WebElement abrasiveBallOptionClass;
    @FindBy(xpath = "//span[normalize-space()='Bearing - Ball']")
    protected WebElement bearingBallClassOption;
    @FindBy(xpath = "//p[normalize-space()='Type']//..//..//div//input")
    protected WebElement typeField;
    @FindBy(xpath = "//p[normalize-space()='Width']//..//..//div//input")
    protected WebElement widthField;
    @FindBy(xpath = "//p[normalize-space()='Series']//..//..//div//input")
    protected WebElement seriesField;
    @FindBy(xpath = "//p[normalize-space()='INSIDE DIAMETER']//..//..//div//input")
    protected WebElement insideDiameterField;
    @FindBy(xpath = "//p[normalize-space()='OUTSIDE DIAMETER']//..//..//div//input")
    protected WebElement outsideDiameterField;
    @FindBy(xpath = "//p[normalize-space()='CAGE MTERIAL']//..//..//div//input")
    protected WebElement cageMaterialField;
    @FindBy(xpath = "//p[normalize-space()='MANUFACTURER']//..//..//div//input")
    protected WebElement manufacturerFieldDesc;
    @FindBy(xpath = "//p[normalize-space()='Model Number']//..//..//..//input")
    protected WebElement modelNumberField;
    @FindBy(xpath = "//p[normalize-space()='ROW']//..//..//div//input")
    protected WebElement rowField;
    @FindBy(xpath = "//p[normalize-space()='Part number']")
    protected WebElement partNumberLabel;
    @FindBy(xpath = "//p[normalize-space()='Part number']//..//..//..//input")
    protected WebElement partNumberField;
    @FindBy(xpath = "//p[normalize-space()='Short description']//..//..//..//input")
    protected WebElement shortDescriptionField;
    @FindBy(xpath = "//p[normalize-space()='Long Description']//..//..//..//input")
    protected WebElement longDescriptionField;
    @FindBy(xpath = "//p[normalize-space()='Manufacturer']//..//..//..//input")
    protected WebElement manufacturerFieldValue;
    @FindBy(xpath = "//*[@id='right-side-nav-1']/div/ng-component/pros-duplicate-records-datatable/div/div[2]/div[3]/table/tbody/tr[1]/td[3]/lib-text-line/p")
    protected WebElement duplicateRecords;
    @FindBy(xpath = "//p[@class='small ng-star-inserted']")
    protected WebElement errorsForRule;
    @FindBy(xpath = "//p[normalize-space()='Fix the following errors to proceed']")
    protected WebElement followingErrorToProceed;
    @FindBy(xpath = "//div[@class='f-col sidesheetcontent-listing ng-star-inserted']/div[@class='f-col mdo-justify ng-star-inserted']/div[1]//p")
    protected WebElement errors;
    @FindBy(xpath = "//div[@class='message-list f-col']//tr[1]//td[1]")
    protected WebElement emailRecords;
    @FindBy(xpath = "//div[@class='mdo-notice f-row mdo-notice-info']")
    protected WebElement processLogs;
    @FindBy(xpath = "//p[normalize-space()='MRP Controller Auto Extension']")
    protected WebElement autoExtensionDataset;
    @FindBy(xpath = "//lib-section[@text='Forms']//..//button[1]")
    protected WebElement formList;
    @FindBy(xpath = "//button[normalize-space()='MRP Controller']")
    protected WebElement mrpForm;
    @FindBy(xpath = "(//p[normalize-space()='Aut change']/following::div//input)[1]")
    protected WebElement autChange;
    @FindBy(xpath = "//button[normalize-space()='Sequential QA']")
    protected WebElement materialWorkflow4Flow;
    @FindBy(xpath = "(//p[normalize-space()='Price']//..//..//..//div//input)[1]")
    protected WebElement priceField;
    @FindBy(xpath = "//p[normalize-space()='Field Name 22 - Old name -Price']//..//..//..//div//input")
    protected WebElement pricefield_FieldName22;
    @FindBy(xpath = "//p[normalize-space()='Automation number']//..//..//..//div//input")
    protected WebElement automationNumber;

    /*
     * Workflow 3
     */
    @FindBy(xpath = "//p[contains(text(),'Material Group (H)')]//..//..//..//div//input | //p[contains (text(), 'Material Group (H)')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement externalMaterialGroupInputField;
    @FindBy(xpath = "//p[normalize-space()='Base Unit of Measure']//..//..//..//div//input | //p[normalize-space()='Base Unit of Measure']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement baseUnitOfMeasureInputField;
    @FindBy(xpath = "//p[contains(text(),'MRP Type')]//..//..//div//input | //p[normalize-space()='MRP Type']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement mrpInputTypeInputField;
    @FindBy(xpath = "//p[normalize-space()='Valuation Type:N.A -- N.A']")
    protected WebElement valuationGrid;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']//..//..//mat-icon[@data-mat-icon-name='fa-folder-tree'] | //p[normalize-space()='Plant']//..//..//mat-icon[@data-mat-icon-name='fa-folder-tree']")
    protected WebElement plantDataTreeIcon;
    @FindBy(xpath = "//p[normalize-space()='Sales Data']//..//..//mat-icon[text()='folder-tree'] | //p[normalize-space()='Sales Data']//..//..//..//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement salesDataTreeIcon;
    @FindBy(xpath = "//p[contains (text(), '0002')]/following::mat-icon[1] | //p[normalize-space()='Prospecta US Plant2']//..//..//..//mat-icon")
    protected WebElement plant0002Plus;
    @FindBy(xpath = "//div//p[normalize-space()='0001 -- PLANT 0001']/following::div[1]//lib-button/button/span/mat-icon")
    protected WebElement plant0001Plus;
    @FindBy(xpath = "//p[normalize-space()='0003 -- Melbourne Plant3']//..//..//..//mat-icon | //p[normalize-space()='Melbourne Plant3']//..//..//..//mat-icon | //p[contains (text(), '0003')]/following::mat-icon[1]")
    protected WebElement plant0003Plus;
    @FindBy(xpath = "(//div//p[normalize-space()='0004 -- PLANT 0004']/following::div//span)[1]//mat-icon | (//div//p[contains (text(), '0004')]/following::div//span)[1]//mat-icon")
    protected WebElement plant0004Plus;
    @FindBy(xpath = "//p[contains(text(),'Valuation Type:')]")
    protected WebElement valuationTypeGrid;
    @FindBy(xpath = "//p[normalize-space()='Valuation Dummy']//..//..//..//input")
    protected WebElement valuationDummyField;
    @FindBy(xpath = "//h5[normalize-space()='Sales Tax Grid (Header Data)']/../../..//span[contains(.,'Add record')]")
    protected WebElement plusIconForSalesTaxGrid;
    @FindBy(xpath = "//p[normalize-space()='Country']//..//..//div//input")
    protected WebElement countryInputField1;
    @FindBy(xpath = "//mat-option//span[normalize-space()='02 -- Australia'] | //span[normalize-space()='02 -- Australia']")
    protected WebElement australiaCountryOption;
    @FindBy(xpath = "//span[contains (text(),'DE')]")
    protected WebElement deCountryOption;
    @FindBy(xpath = "//p[normalize-space()='Tax Classification']//..//..//div//input")
    protected WebElement taxClassificationField;
    @FindBy(xpath = "//div[@class='mdo-constrained-right']//span[@class='mat-button-wrapper'][normalize-space()='Save']")
    protected WebElement saveTaxGrid;
    @FindBy(xpath = "//tbody/tr[1]/td[4]/div[1]/div[1]/lib-input[1]/div[1]/div[1]//input")
    protected WebElement editFieldSalesTaxGrid;
    @FindBy(xpath = "//p[normalize-space()='Lab/Office']//..//..//div//input | //p[normalize-space()='Lab/Office']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement labOfficeField;
    @FindBy(xpath = "//p[normalize-space()='Storage Bin']//..//..//..//input")
    protected WebElement storageBin;
    @FindBy(xpath = "//p[normalize-space()='Material is Configurable']//..//..//..//input[@aria-checked='true']")
    protected WebElement enabledMaterialConfigured;
    @FindBy(xpath = "//p[normalize-space()='Material is Configurable']//..//..//..//input")
    protected WebElement materialConfiguredField;
    @FindBy(xpath = "//p[normalize-space()='Unit of Weight']//..//..//..//div//input | //p[normalize-space()='Unit of Weight']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement unitOfWeightFieldInputField;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-icon-button mat-button-base']")
    protected WebElement expandMainPlant;
    @FindBy(xpath = "(//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Plant Data']//..//..//mat-icon)[1]")
    protected WebElement expandSubPlant;
    @FindBy(xpath = "//p[normalize-space()='MRP Controller']//..//..//..//div//input | //p[contains (text(), 'MRP Controller')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement mrpControllerInputField;
    @FindBy(xpath = "//p[normalize-space()='Profit Center']//..//..//div//input")
    protected WebElement profitCenterInputField;
    @FindBy(xpath = "//p[normalize-space()='1st Rem./Exped.']//..//..//..//div//input")
    protected WebElement remExped1InputField;
    @FindBy(xpath = "//p[normalize-space()='2nd Rem./Exped.']//..//..//..//div//input")
    protected WebElement remExped2InputField;
    @FindBy(xpath = "//p[normalize-space()='3rd Rem./Exped.']//..//..//..//div//input")
    protected WebElement remExped3InputField;
    @FindBy(xpath = "//p[contains(text(),'Forecast model:')]")
    protected WebElement forecastModel0001M1;
    @FindBy(xpath = "//mat-tree-node//p[contains(text(),'Storage Location')]")
    protected WebElement storageLocation;
    @FindBy(xpath = "//p[normalize-space()='Storage Data']/../..//button")
    protected WebElement storageDataTabInGrid;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data']")
    protected WebElement valuationData;
    @FindBy(xpath = "//p[normalize-space()='Forecast Parameters']")
    protected WebElement forecastParameters;
    @FindBy(xpath = "//p[normalize-space()='Storage Data']")
    protected WebElement storageData;
    @FindBy(xpath = "//p[normalize-space()='Storage Bin']")
    protected WebElement storageBinLabel;

    /*
     * Address Record 1
     */
    @FindBy(xpath = "//p[text()='Header Data']")
    protected WebElement getTextHeaderData;
    @FindBy(xpath = "//p[text()='Title ']/../../..//input[@id] | //p[normalize-space()='Title']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textTitle;
    @FindBy(xpath = "//p[text()='Name']/../../..//input[@id]")
    protected WebElement textName;
    @FindBy(xpath = "//p[text()='Name 2']/../../..//input[@id]")
    protected WebElement textNameTwo;
    @FindBy(xpath = "//p[text()='House No.']/../../..//input[@id]")
    protected WebElement textHouseNumber;
    @FindBy(xpath = "//p[text()='Street']/../../..//input[@id]")
    protected WebElement textStreet;
    @FindBy(xpath = "//p[text()='Street 2']/../../..//input[@id]")
    protected WebElement textStreetTwo;
    @FindBy(xpath = "//p[text()='City']/../../..//input[@id]")
    protected WebElement textCity;
    @FindBy(xpath = "//p[text()='Country Key ']/../../..//input[@id] | //p[normalize-space()='Country Key']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textCountryKey;
    @FindBy(xpath = "//p[text()='City Postal Code']/../../..//input[@id]")
    protected WebElement textCityPostalCode;
    @FindBy(xpath = "//p[text()='Country Code']/../../..//input[@id]")
    protected WebElement textCountryCode;
    @FindBy(xpath = "//mat-label[.='Partner Invite Email ID']/following-sibling::div//input")
    protected WebElement textEmailId;
    @FindBy(xpath = "//p[text()='Telephone Number']/../../..//input[@id]")
    protected WebElement textTelephoneNumber;
    @FindBy(xpath = "//p[text()='Fax Number']/../../..//input[@id]")
    protected WebElement textFaxNumber;

    /*
     * WorkFlow8
     */
    @FindBy(xpath = "//input[@data-placeholder='Search data']")
    protected WebElement searchData;
    @FindBy(xpath = "//p[text()=' Functional Location ']")
    protected WebElement buttonCreateFunctionLocation;
    @FindBy(xpath = "//span[text()='New record ']")
    protected WebElement buttonNewRecord;
    @FindBy(xpath = "//button[text()=' Create Functional Location WF8 ']")
    protected WebElement buttonCreateFunctionalLocation;
    @FindBy(xpath = "//p[text()='Functional Location Label']/../../..//input")
    protected WebElement textFunctionalLocationLabel;
    @FindBy(xpath = "//p[text()='Edit mask ']/../../..//input[@id] | //p[normalize-space()='Edit mask']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textEditMask;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-eye']")
    protected WebElement viewIcon;
    @FindBy(xpath = "//lib-text-line[.='Labelling system ']/following-sibling::div//input | //p[normalize-space()='Labelling system']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textLabellingSystem;
    @FindBy(xpath = "//lib-text-line[.='Structure Indicator ']/following-sibling::div//input | //p[normalize-space()='Structure Indicator']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textStructureIndicator;
    @FindBy(xpath = "//p[text()='Category ']/../../..//input[@id] | //p[normalize-space()='Category']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textCategory;
    @FindBy(xpath = "//p[text()='Description']/../../..//input[@id] | //p[normalize-space()='Description']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textDiscription;
    @FindBy(xpath = "//p[text()='User Status ']/../../..//input[@id] | //p[normalize-space()='User Status']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textUserStatus;
    @FindBy(xpath = "//p[text()='Size/Dimension']/../../..//input[@id] | //p[normalize-space()='Size/Dimension']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textSizeAndDimension;
    @FindBy(xpath = "//mat-label[.='Start-up date']/following-sibling::div//input")
    protected WebElement selectDate;
    @FindBy(xpath = "//p[text()='Manufacturer']/../../..//input[@id]")
    protected WebElement textManufacturer;
    @FindBy(xpath = "//p[text()='Manufacturer']")
    protected WebElement textManufacturerCheck;
    @FindBy(xpath = "//p[text()='Manufacturer Country ']/../../..//input[@id] | //p[normalize-space()='Manufacturer Country']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textManufacturerCountry;
    @FindBy(xpath = "//p[text()='Model Number']/../../..//input[@id]")
    protected WebElement textModelNumber;
    @FindBy(xpath = "//lib-text-line[.='Manufacturer']")
    protected WebElement textManufacturerButton;
    @FindBy(xpath = "//p[text()='Construction Year']/../../..//input[@id]")
    protected WebElement textContructionYear;
    @FindBy(xpath = "//p[text()='Manufacturer serial no.']/../../..//input[@id]")
    protected WebElement textManufacturingSerialNumber;
    @FindBy(xpath = "//p[text()='Manufacturer part no.']/../../..//input[@id]")
    protected WebElement textManufacturingPartNumber;
    @FindBy(xpath = "//lib-text-line[.='Maintenance Plant ']/following-sibling::div//input | //p[normalize-space()='Maintenance Plant']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textMaintanancePlant;
    @FindBy(xpath = "//lib-text-line[.='Location ']/following-sibling::div//input | //p[normalize-space()='Location']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textLocation;
    @FindBy(xpath = "//lib-text-line[.='Plant section ']/following-sibling::div//input | //p[normalize-space()='Plant section']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textPlantSection;
    @FindBy(xpath = "//lib-text-line[.='ABC Indicator ']/following-sibling::div//input | //p[normalize-space()='ABC Indicator']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textABCIndicator;
    @FindBy(xpath = "//mat-label[.='Sort Field']/following-sibling::div//input")
    protected WebElement textSortField;
    @FindBy(xpath = "//lib-text-line[.='Address Record ']/following-sibling::div//input | //p[normalize-space()='Address Record']//..//..//..//div//input")
    protected WebElement plusIconAddressRecord;
    @FindBy(xpath = "//lib-text-line[.='Company Code ']/following-sibling::div//input | //p[normalize-space()='Company Code']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textCompanyCode;
    @FindBy(xpath = "//lib-text-line[.='Business Area ']/following-sibling::div//input | //p[normalize-space()='Business Area']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textBusinessArea;
    @FindBy(xpath = "//lib-text-line[.='Cost Center ']/following-sibling::div//input | //p[normalize-space()='Cost Center']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textCostCenter;
    @FindBy(xpath = "//lib-text-line[.='Planning Plant ']/following-sibling::div//input | //p[normalize-space()='Planning Plant']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textPlanningPlant;
    @FindBy(xpath = "//lib-text-line[.='Planner Group ']/following-sibling::div//input | //p[normalize-space()='Planner Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textPlanningGroup;
    @FindBy(xpath = "//lib-text-line[.='Equipment Installation Allowed ']/following-sibling::div//input | //p[normalize-space()='Equipment Installation Allowed']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textEquipmentInstallationAllowed;
    @FindBy(xpath = "//lib-text-line[.='Single Equipment Installation Allowed ']/following-sibling::div//input | //p[normalize-space()='Single Equipment Installation Allowed']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement textSingleEquipmentInstallationAllowed;
    @FindBy(xpath = "//lib-text-line[.='Manufacturer']")
    protected WebElement textManufacturerBtn;
    @FindBy(xpath = "//lib-text-line[.='Manufacturer Country ']/following-sibling::div//input | //p[normalize-space()='Manufacturer Country']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement dropValueManufacturerCountry;
    @FindBy(xpath = "//lib-text-line[.='Company Code ']/following-sibling::div//input | //p[normalize-space()='Company Code']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement companyCodeFunctionalLocation;
    @FindBy(xpath = "//lib-text-line[.='Business Area ']/following-sibling::div//input | //p[normalize-space()='Business Area']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement businessAreaFunctionalLocation;
    @FindBy(xpath = "//lib-text-line[.='Cost Center ']/following-sibling::div//input | //p[normalize-space()='Cost Center']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement costCenterFunctionalLocation;
    @FindBy(xpath = "//lib-text-line[.='Planning Plant ']/following-sibling::div//input | //p[normalize-space()='Planning Plant']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement planningPlantFunctionalLocation;
    @FindBy(xpath = "//lib-text-line[.='Planner Group ']/following-sibling::div//input | //p[normalize-space()='Planner Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement plannerGroupFunctionalLocation;
    @FindBy(xpath = "//lib-text-line[.='Equipment Installation Allowed ']/following-sibling::div//input | //p[normalize-space()='Equipment Installation Allowed']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement equipmentInstallationAllowed;
    @FindBy(xpath = "//lib-text-line[.='Single Equipment Installation Allowed ']/following-sibling::div//input | //p[normalize-space()='Single Equipment Installation Allowed']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement singleEquipmentInstallationAllowed;
    @FindBy(xpath = "(//lib-text-line//p[text()=' Functional Location '])[2]")
    protected WebElement functionalLocationTab1;
    @FindBy(xpath = "(//p//div)[2]")
    protected WebElement superiorFunctionalLocationTab;
    @FindBy(xpath = "//mat-label[.='Automation Number']/following-sibling::div//input")
    protected WebElement enterAutomationNumber;
    @FindBy(xpath = "//div[@role='tablist']//p[contains(.,'Address Maintenance')]")
    protected WebElement addressMaintenancetabHeader;
    @FindBy(xpath = "//p/div[contains(.,'Equipment Master')]")
    protected WebElement equipmentMaster0Tab;
    @FindBy(xpath = "//span[text()='Create new']")
    protected WebElement createNewButtonEquipmentMaster;
    @FindBy(xpath = "//mat-tree-node//p//span")
    protected WebElement headerDataSideLabelEquipmentMaster;
    @FindBy(xpath = "//lib-text-line[.='Equipment Category ']/following-sibling::div//input | //p[normalize-space()='Equipment Category']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement equipmentCategoryEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Description']/following-sibling::div//input")
    protected WebElement descriptionEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Valid From']/following-sibling::div//input")
    protected WebElement validFromInputEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Valid To']/following-sibling::div//input")
    protected WebElement validToInputEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Weight']/following-sibling::div//input")
    protected WebElement weightEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Size/Dimension']/following-sibling::div//input")
    protected WebElement sizeDimensionEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Manufacturer']/following-sibling::div//input")
    protected WebElement manufacturerEquipmentMaster;
    @FindBy(xpath = "//lib-text-line[.='Manufacturer Country ']/following-sibling::div//input | //p[normalize-space()='Manufacturer Country']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement manufacturerCountryEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Construction year']/following-sibling::div//input")
    protected WebElement constructionYearEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Manufacturer serial no.']/following-sibling::div//input")
    protected WebElement manufacturerSerialNoEquipmentMaster;
    @FindBy(xpath = "//mat-label[.='Manufacturer Part no.']/following-sibling::div//input")
    protected WebElement manufacturerPartNoEquipmentMaster;
    @FindBy(xpath = "//lib-text-line[.='Address Record ']/following-sibling::div//mat-icon[@data-mat-icon-name='fa-plus'] | (//p[text()='Address Record']//..//..//..//mat-icon)[2]")
    protected WebElement clickPlusIcon;
    @FindBy(xpath = "//p[text()='Storage Bin']/../../..//input")
    protected WebElement inputStorageBin;
    @FindBy(xpath = "//mat-icon[normalize-space()='comment-alt-lines'] | //mat-icon[@fonticon='fa-comment-alt-lines']")
    protected WebElement discussChatButton;
    @FindBy(xpath = "//p[@class='base ng-star-inserted'] | (//div[@class='empty-state-wrapper f-col ng-star-inserted'])[1]")
    protected WebElement chatScreen;
    @FindBy(xpath = "//div[@class='ql-editor ql-blank']//p")
    protected WebElement inputChatBox;
    @FindBy(xpath = "//mat-icon[normalize-space()='send']")
    protected WebElement sendChatButton;
    @FindBy(xpath = "//p[@class='base strong no-wrap ng-star-inserted'][normalize-space()='Auto Initiator'] | //p[normalize-space()='automate_initiator@prospecta.com'] | //p[@class='base strong no-wrap ng-star-inserted'][normalize-space()='Automate Initiator'] | //p[@class='base strong no-wrap ng-star-inserted'][normalize-space()='automate_initiator@prospecta.com'] | //p[@class='base strong no-wrap ng-star-inserted'][normalize-space()='automate initiator']")
    protected WebElement senderAutoInitiator;
    @FindBy(xpath = "//p[normalize-space()='Record submission from Requestor']")
    protected WebElement sentInitiatorMessage;
    @FindBy(xpath = "//p[normalize-space()='Record submission from reviewer']")
    protected WebElement sentReviewerMessage;
    @FindBy(xpath = "//p[normalize-space()='Record submission from approver'] | //p[normalize-space()='automate approver']/following::div[@class='expandable-text-block']//p")
    protected WebElement sentApproverMessage;
    @FindBy(xpath = "//input[@class='mat-input-element mat-form-field-autofill-control ng-pristine ng-valid cdk-text-field-autofill-monitored ng-touched'] | //input[@data-placeholder='Search']")
    protected WebElement searchButton;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//p[@style])[1]")
    protected WebElement getRecordNumber;
    @FindBy(xpath = "//lib-button[.=' Approve ']/following-sibling::lib-button//button")
    protected WebElement approveBtnDownArrow;
    @FindBy(xpath = "//button[.='Send for correction']")
    protected WebElement sendForCorrectionButton;
    @FindBy(xpath = "//lib-text-line[.='Send for correction to step']/following-sibling::div//input | //input[@data-placeholder='Value']")
    protected WebElement sendForCorrectionToStepButton;
    @FindBy(xpath = "//mat-label[.='Comments']/following-sibling::div//textarea")
    protected WebElement enterTextForRejection;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-search']/following-sibling::input")
    protected WebElement searchByRecordNumber;
    @FindBy(xpath = "//span[.=' Approve ']")
    protected WebElement childRecordApproveInitiator;
    @FindBy(xpath = "//lib-text-line[.='Address Record ']/following-sibling::div//mat-icon[@data-mat-icon-name='fa-eye']")
    protected WebElement clickEyeIcon;
    @FindBy(xpath = "//button[normalize-space()='Approve']")
    protected WebElement approveBtnReviewer;
    @FindBy(xpath = "//button[text()=' Summary Of Address Maintenance ']")
    protected WebElement buttonAddressMaintenance;
    @FindBy(xpath = "//mat-card[contains(@class,'mat-card mat-focus-indicator f-row')]//p[text()='Apply']")
    protected WebElement applyButton;
    @FindBy(xpath = "//button[text()=' Summary '] | //button[contains (text(),'Summary')]")
    protected WebElement summaryButton;

    /*
     * UDR messages
     */
    @FindBy(xpath = "//p[normalize-space()='Reorder Point field under MRP1 App Data section for Plant 0001 in Material Master dataset - UDR: Maximum Stock Level must be greater than Reorder Point']")
    protected WebElement reorderPointUDRMsg;
    @FindBy(xpath = "//p[normalize-space()='Long Description field under Header data section in Material Master dataset - Manufacturer Part Number should be added at the end of the Long description']")
    protected WebElement longDescMPNUDRMsg;
    @FindBy(xpath = "//p[contains(text(),'Order Unit field under Purchasing Data')]")
    protected WebElement orderUnitBaseUnitUDRMsg;
    @FindBy(xpath = "//p[contains(text(),'Planned Delivery Time')]")
    protected WebElement plannedDeliveryUDRMsg;
    @FindBy(xpath = "//p[normalize-space()='Long Description field under Header data section in Material Master dataset - Long Description must atleast be 30 character long']")
    protected WebElement longDescLengthUDRMsg;
    @FindBy(xpath = "//p[normalize-space()='Manufacturer field in table HERS Material Grid under Manufacturer Parts section in Material Master dataset - Value R####,Manufacturer (HERS GRID) must be maintained in Upper Case and there should not be any special characters']")
    protected WebElement manufactureNameGridUDRMsg;
    @FindBy(xpath = "//p[normalize-space()='Gross Weight field under Basic Data 1 section in Material Master dataset - Gross Weight cannot be more than 150 KG']")
    protected WebElement grossWeightLimitUDRMsg;
    @FindBy(xpath = "//p[normalize-space()='Material Description field under Header data section in Material Master dataset - MPN should be a part of the Material Description']")
    protected WebElement materialDescUDRMsg;
    @FindBy(xpath = "//p[normalize-space()='Manufacturer Part Number (Hers) field in table HERS Material Grid under Manufacturer Parts section in Material Master dataset - Value CR2931-CR2931-CR2931-CR2931-CR2931-,Manufacturer Part Number (HERS GRID) - MPN must be less than 30 characters long']")
    protected WebElement gridMPNLimitUDRMsg;
    @FindBy(xpath = "//p[contains(text(),'Manufacturer field under Purchasing')]")
    protected WebElement manufacturerMPNUDRMsg;
    @FindBy(xpath = "//p[normalize-space()='Storage Bin field under Storage Data section for Storage Location 0001 of Plant 0001 in Material Master - Field value not present']")
    protected WebElement storageBinUDRMsg;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Storage Data']")
    protected WebElement storageDataNode;

    /*
     * Platform Object Creation flow fields for Work Flow 9
     */
    @FindBy(xpath = "//p[normalize-space()='Platform Object']")
    protected WebElement platformObject;
    @FindBy(xpath = "//button[normalize-space()='Object Platform WF9']")
    protected WebElement platformObjectW9;
    @FindBy(xpath = "//p[normalize-space()='Text Tab']")
    protected WebElement textTab;
    @FindBy(xpath = "//mat-label[normalize-space()='TEXT CHAR']/following-sibling::div//input")
    protected WebElement textCharInput;
    @FindBy(xpath = "//mat-label[normalize-space()='TEXT Numeric Value']/following-sibling::div//input")
    protected WebElement textNumValueInput;
    @FindBy(xpath = "//mat-label[normalize-space()='TEXT Decimal Value']/following-sibling::div//input")
    protected WebElement textDecimalValueInput;
    @FindBy(xpath = "//p[normalize-space()='Automation Number']//..//..//..//input")
    protected WebElement automationNumberWF9;
    @FindBy(xpath = "//lib-text-line[normalize-space()='List Dropdown']/..//input[not(@type='hidden')] | //p[normalize-space()='List Dropdown']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement listDropdown;
    @FindBy(xpath = "//lib-text-line[normalize-space()='List Dropdown Multi select']/..//input[not(@type='hidden')] | //p[normalize-space()='List Dropdown Multi select']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement listDropdownMultiSelect;
    @FindBy(xpath = "//lib-text-line[normalize-space()='List Dropdown Multi select']/..//lib-chip//span")
    protected WebElement multiListDropdownSelected;
    @FindBy(xpath = "//span[contains(text(),'LD2 -- List Dropdown 2')]")
    protected WebElement listDrpdwnOption2;
    @FindBy(xpath = "//span[contains(text(),'LDM1 -- List Dropdown Multi 1')]")
    protected WebElement multiDrpdwnOption1;
    @FindBy(xpath = "//mat-radio-button[contains(.,'None')]")
    protected WebElement noneRadioBtn;
    @FindBy(xpath = "//mat-radio-button[contains(.,'No')]")
    protected WebElement noRadioBtn;
    @FindBy(xpath = "//mat-radio-button[contains(.,'Yes')]")
    protected WebElement yesRadioBtn;
    @FindBy(xpath = "//mat-label[normalize-space()='URL']/following-sibling::div//input")
    protected WebElement textURLInput;
    @FindBy(xpath = "//lib-text-line[contains(.,'Checkbox')]/preceding-sibling::lib-checkbox/mat-checkbox")
    protected WebElement checkboxInput;
    @FindBy(xpath = "//mat-label[normalize-space()='Date Past Date']/following-sibling::div//input")
    protected WebElement datePastDateInput;
    @FindBy(xpath = "//mat-label[normalize-space()='Date Future Date']/following-sibling::div//input")
    protected WebElement dateFutureDateInput;
    @FindBy(xpath = "//mat-label[normalize-space()='Time']/following-sibling::div//input")
    protected WebElement timeInput;
    @FindBy(xpath = "//mat-label[normalize-space()='Date and Time Past Time']/following-sibling::div//input")
    protected WebElement dateAndTimePastTimeInput;
    @FindBy(xpath = "//mat-label[normalize-space()='Date and Time Future Time']/following-sibling::div//input")
    protected WebElement dateAndTimeFutureTimeInput;
    @FindBy(xpath = "//button[contains(.,'28')]")
    protected WebElement selectDateTwentyEight;
    @FindBy(xpath = "//button[contains(@aria-label,'Next month')]")
    protected WebElement nextMonth;
    @FindBy(xpath = "(//mat-icon[contains(@fonticon,'calendar')])[4]/ancestor::button")
    protected WebElement calenderView;
    @FindBy(xpath = "//input[@placeholder='Hours']")
    protected WebElement inputHrs;
    @FindBy(xpath = "//input[@data-placeholder='Minutes']")
    protected WebElement inputMins;
    @FindBy(xpath = "(//pros-rich-text-editor//p)[1]")
    protected WebElement richTextEditorInput;
    @FindBy(xpath = "//mat-label[normalize-space()='Email']/following-sibling::div//input")
    protected WebElement emailInput;
    @FindBy(xpath = "//lib-button[@libhtmltooltip='Add record']//mat-icon[@role='img']")
    protected WebElement addTableRecord;
    @FindBy(xpath = "//mat-label[normalize-space()='Grid Decimal Value']/following-sibling::div//input")
    protected WebElement gridDecimalValueInput;
    @FindBy(xpath = "//form//mat-radio-button/label[contains(.,'None')]")
    protected WebElement gridNoneRadioBtn;
    @FindBy(xpath = "(//form//mat-radio-button/label[contains(.,'No')])[2]")
    protected WebElement gridNoRadioBtn;
    @FindBy(xpath = "//form//mat-radio-button/label[contains(.,'Yes')]")
    protected WebElement gridYesRadioBtn;
    @FindBy(xpath = "//form//mat-label[normalize-space()='Grid URL']/following-sibling::div//input")
    protected WebElement gridURLInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid List Dropdown']/..//input | //p[normalize-space()='Grid List Dropdown']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement gridListDropdown;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid List Dropdown Multiselect']/..//input | //p[normalize-space()='Grid List Dropdown Multiselect']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement gridListDropdownMultiselect;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid Checkbox']/..//mat-checkbox")
    protected WebElement gridCheckboxInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid Date Past Date']/..//input")
    protected WebElement gridDatePastDateInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Date Future Date']/..//input")
    protected WebElement gridDateFutureDateInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid Email']/../..//input")
    protected WebElement gridEmailInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid CHAR']/../..//input")
    protected WebElement gridCharInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid Numeric Value']/../..//input")
    protected WebElement gridNumValueInput;
    @FindBy(xpath = "//lib-button//button[.='Save']")
    protected WebElement gridValueSave;
    @FindBy(xpath = "//lib-text-line[normalize-space()='List Dropdown Multi select']/..//lib-chip//span")
    protected WebElement listDropdownMultiselectSummary;
    @FindBy(xpath = "//table//mat-radio-button[contains(.,'No')]")
    protected WebElement gridSelectedNoneRadioBtn;
    @FindBy(xpath = "(//table//mat-radio-button[contains(.,'No')])[2]")
    protected WebElement gridSelectedNoRadioBtn;
    @FindBy(xpath = "//table//mat-radio-button[contains(.,'Yes')]")
    protected WebElement gridSelectedYesRadioBtn;
    @FindBy(xpath = "//mat-radio-button[contains(.,'None')]")
    protected WebElement noneRadioButton;
    @FindBy(xpath = "(//mat-radio-button[contains(.,'No')])[2]")
    protected WebElement noRadioButton;
    @FindBy(xpath = "//mat-radio-button[contains(.,'Yes')]")
    protected WebElement yesRadioButton;
    @FindBy(xpath = "//form//mat-radio-button/label[contains(.,'None')]")
    protected WebElement gridNoneRadioButton;
    @FindBy(xpath = "(//form//mat-radio-button/label[contains(.,'No')])[2]")
    protected WebElement gridNoRadioButton;
    @FindBy(xpath = "//form//mat-radio-button/label[contains(.,'Yes')]")
    protected WebElement gridYesRadioButton;
    @FindBy(xpath = "//table//td[3]//input")
    protected WebElement gridDecimalValueText;
    @FindBy(xpath = "//table//td[4]//input")
    protected WebElement gridCharTabelInput;
    @FindBy(xpath = "//div[normalize-space()='Grid List Dropdown']/ancestor::table//td//input[@data-placeholder='Select a value...']")
    protected WebElement gridListDropDowneInput;
    @FindBy(xpath = "//table//td[6]//mat-checkbox")
    protected WebElement gridSelectedCheckbox;
    @FindBy(xpath = "//table//td[7]//input")
    protected WebElement gridNumericValueText;
    @FindBy(xpath = "//table//td[8]//input")
    protected WebElement gridDateFutureDateText;
    @FindBy(xpath = "//table//td[9]//input")
    protected WebElement gridDatePastDateText;
    @FindBy(xpath = "//table//td[15]//input")
    protected WebElement gridUrlText;
    @FindBy(xpath = "//table//mat-radio-button[contains(.,'No')]")
    protected WebElement gridSelectedNoneRadioButton;
    @FindBy(xpath = "(//table//mat-radio-button[contains(.,'No')])[2]")
    protected WebElement gridSelectedNoRadioButton;
    @FindBy(xpath = "//table//mat-radio-button[contains(.,'Yes')]")
    protected WebElement gridSelectedYesRadioButton;
    @FindBy(xpath = "//table//td[14]//span[@class='filter-value']")
    protected WebElement gridListDropdownMultiSelectText;
    @FindBy(xpath = "//table//td[16]//input")
    protected WebElement gridEmailText;
    @FindBy(xpath = "//input[@placeholder='Search flows']")
    protected WebElement searchFlowField;
    @FindBy(xpath = "//td[normalize-space()='Object Platform WF9'] | //p[normalize-space()='Object Platform WF9']")
    protected WebElement platformObjectFlow;
    @FindBy(xpath = "//p[normalize-space()='Initiator'] | //p[normalize-space()='Initiator.']")
    protected WebElement initiatorTabOnFlows;
    @FindBy(xpath = "//td[contains(.,'Re-authentication')]/following-sibling::td//mat-slide-toggle//input")
    protected WebElement reauthenticationStatus;
    @FindBy(xpath = "//td[contains(.,'Re-authentication')]/following-sibling::td//mat-slide-toggle")
    protected WebElement reauthenticationToggle;
    @FindBy(xpath = "//lib-input[@label='Username']//input")
    protected WebElement usernameReauthentication;
    @FindBy(xpath = "//lib-input[@label='Password']//input")
    protected WebElement passwordReauthentication;

    /*
     * Transformation rules
     */
    @FindBy(xpath = "//div[contains(@id,'mat-menu-panel')]//button[.=' Transformation Rule ']")
    protected WebElement buttonTransformationRule;
    @FindBy(xpath = "//lib-text-line[.='Material Type ']/following-sibling::div//input | //p[normalize-space()='Material Type']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterMaterialTypeTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='Material Group ']/following-sibling::div//input | //p[normalize-space()='Material Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterMaterialGroupTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='Industry Sector ']/following-sibling::div//input | //p[normalize-space()='Industry Sector']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterIndustrySectorTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='General Item Cat. Group ']/following-sibling::div//input | //p[normalize-space()='General Item Cat. Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterGeneralItemCategoryGroupTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='Volume unit ']/following-sibling::div//input | //p[normalize-space()='Volume unit']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterVolumeUnitTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='Unit of Weight ']/following-sibling::div//input | //p[normalize-space()='Unit of Weight']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterUnitOfWeightTranformationRules;
    @FindBy(xpath = "//mat-label[.='Old Material Number']/following-sibling::div//input")
    protected WebElement enterOldMaterialNumberTranformationRules;
    @FindBy(xpath = "//mat-label[.='Net Weight']/following-sibling::div//input")
    protected WebElement enterNetWeightTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='External Material Group (H) ']/following-sibling::div//input | //p[normalize-space()='External Material Group (H)']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterExternalMaterialGroupTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='Base Unit of Measure ']/following-sibling::div//input | //p[normalize-space()='Base Unit of Measure']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterBaseUnitOfMeasureTranformationRules;
    @FindBy(xpath = "//mat-label[.='Volume']/following-sibling::div//input")
    protected WebElement enterVolumeTranformationRules;
    @FindBy(xpath = "//p[normalize-space()='Quality View']//..//..//..//input")
    protected WebElement qualityViewInput;
    @FindBy(xpath = "//p[normalize-space()='Material is Configurable']//..//..//..//mat-checkbox")
    protected WebElement materialIsConfigurableChkbox;

    /*
     * one Column layout Functionality
     */
    @FindBy(xpath = "//button[normalize-space()='Sequential Flow WF1']")
    protected WebElement sequentialFlowWF1;
    @FindBy(xpath = "(//h4[contains(text(),'Sequential Flow WF1')]/../..//button)[2]")
    protected WebElement settingIconOneColumn;
    @FindBy(xpath = "//button[text()='One-column layout']")
    protected WebElement oneColumnLayoutView;
    @FindBy(xpath = "(//p[normalize-space()='Material Type']/../..//input)[2] | //p[normalize-space()='Material Type']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement materialTypeOneColumn;
    @FindBy(xpath = "//p[normalize-space()='Material Description']/../../..//input")
    protected WebElement materialDescription;
    @FindBy(xpath = "(//p[normalize-space()='Material Group']/../..//input)[2] | //p[normalize-space()='Material Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement materialGroupOneColumn;
    @FindBy(xpath = "//p[normalize-space()='Industry Sector']//..//..//..//div//input | //p[normalize-space()='Industry Sector']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement industrySector;
    @FindBy(xpath = "//p[normalize-space()='Production Unit']//..//..//..//div//input | //p[normalize-space()='Production Unit']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement productionUnit;
    @FindBy(xpath = "//input[@id='mat-input-153']")
    protected WebElement volumeUnit;
    @FindBy(xpath = "//p[normalize-space()='Long Description']/../../..//input")
    protected WebElement longDescription;
    @FindBy(xpath = "//p[text()='Maximum Stock Level']/../../..//input")
    protected WebElement maximumStockLevel;
    @FindBy(xpath = "//p[text()='Reorder Point']/../../..//input")
    protected WebElement reorderPoint;
    @FindBy(xpath = "//p[contains(text(),'Storage Location:0001')]")
    protected WebElement singleLocation;
    @FindBy(xpath = "(//mat-icon[contains(text(),'list')])[2] | //lib-button[@libtooltip='Jump to']//span[@class='mat-button-focus-overlay']//..//mat-icon[1] | //mat-icon[@fonticon='fa-list']")
    protected WebElement jumpTo;
    @FindBy(xpath = "//button[contains(text(),'Storage Data')]")
    protected WebElement storageDataUnderList;
    @FindBy(xpath = "//span[normalize-space()='Submit'] | //span[text()=' Approve ']")
    protected WebElement submitButton;
    @FindBy(xpath = "//button[text()=' Sequential Flow WF1 ']")
    protected WebElement sequentialFlowWF1SummaryOption;
    @FindBy(xpath = "//p[text()='Quality View']/../../..//input")
    protected WebElement qualityView;
    @FindBy(xpath = "//p[normalize-space()='Material is Configurable']/../..//span")
    protected WebElement materialIsConfigurable;
    @FindBy(xpath = "(//p[normalize-space()='General Item Cat. Group']/../../..//input)[2]")
    protected WebElement generalItemCatgroup;
    @FindBy(xpath = "//pros-tab-transaction/div/div[contains(@class,'two-column-layout')]")
    protected WebElement twoColumnLayout;
    @FindBy(xpath = "(//lib-button[@icon='times']//button//span)[1]/..")
    protected WebElement summaryCloseButton;
    @FindBy(xpath = "//lib-button[@icon='times']//button//mat-icon")
    protected WebElement summaryCloseButtonforMatrialMaster;
    @FindBy(xpath = "//mat-label[.='Manufacturer Part Number']/following-sibling::div//input")
    protected WebElement enterManufacturerPartNumberTranformationRules;
    @FindBy(xpath = "//mat-label[.='Gross Weight']/following-sibling::div//input")
    protected WebElement enterGrossWeightTranformationRules;
    @FindBy(xpath = "//mat-label[.='Manufacturer']/following-sibling::div//input")
    protected WebElement enterManufacturerTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='Division ']/following-sibling::div//input | //p[normalize-space()='Division']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement clickDivisionTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='External Material Group (H) ']/following-sibling::div//input | //p[normalize-space()='External Material Group (H)']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement clickExternalMaterialTranformationRules;
    @FindBy(xpath = "//lib-text-line[.='Product Allocation ']/following-sibling::div//input")
    protected WebElement clickProductAllocationTranformationRules;
    @FindBy(xpath = "//mat-label[.='Authorization Group.']/following-sibling::div//input | //p[normalize-space()='Authorization Group.']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterAuthorizedGroup;

    /*
     * Copy from functionality
     */
    @FindBy(xpath = "//span[normalize-space()='Submit']//..//..//..//..//mat-icon")
    protected WebElement submitDropDownIcon;
    @FindBy(xpath = "//button[contains(text(),'Copy from...')]")
    protected WebElement copyFromButton;
    @FindBy(xpath = "//p[text()='Record number']/../..//input")
    protected WebElement searchRecordNumber;
    @FindBy(xpath = "(//span[@class='mat-option-text'])[1]")
    protected WebElement firstRecordToCopy;
    @FindBy(xpath = "(//p[normalize-space()='Header data'])[1]")
    protected WebElement headerDataInCopyFrom;
    @FindBy(xpath = "(//p[normalize-space()='Material Type']/../..//input)[2]")
    protected WebElement materialTypeValue;
    @FindBy(xpath = "(//p[normalize-space()='Material Group']/../..//input)[2]/../../../../..//lib-checkbox")
    protected WebElement checkBoxMaterialGroup;
    @FindBy(xpath = "(//p[normalize-space()='Material Group']/../..//input)[2]")
    protected WebElement materialGroupValue;
    @FindBy(xpath = "(//p[normalize-space()='Industry Sector']/../..//input)[2]")
    protected WebElement industrySectorValue;
    @FindBy(xpath = "(//p[normalize-space()='Long Description']/../../..//input)[1]")
    protected WebElement longDescriptionValue;
    @FindBy(xpath = "//p[text()='Basic Material.']/../../..//input")
    protected WebElement basicMaterialValue;
    @FindBy(xpath = "(//p[text()='Basic Material.']/../../..//input)[2]")
    protected WebElement basicMaterialValue1;
    @FindBy(xpath = "//p[text()='Basic Material.']/../../../..//input")
    protected WebElement basicMaterialValue2;
    @FindBy(xpath = "//p[contains(@class,'small ng-star-inserted')]")
    protected WebElement errorMessageAfterApprove;
    @FindBy(xpath = "//h4[text()='All errors']/../../..//button")
    protected WebElement closeErrorButton;
    @FindBy(xpath = "(//span[normalize-space()='Completed'])[1] | (//span[normalize-space()='COMPLETED'])[1]")
    protected WebElement statusCompleted;

    /*
     * Data change script elements
     */
    @FindBy(xpath = "//button[normalize-space()='Edit']")
    protected WebElement editOption;
    @FindBy(xpath = "//button[contains(text(),' Sequential Flow WF1 ')]")
    protected WebElement sequentialFlowButton;
    @FindBy(xpath = "//p[contains(text(),'Purchasing Org')]//..//..//div//input | //p[normalize-space()='Purchasing Org']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement purchasingOrgInputField;
    @FindBy(xpath = "//p[contains(text(),'Valuation Dummy')]//..//..//..//div//input")
    protected WebElement valuationDummyInputField;
    @FindBy(xpath = "//h5[contains(text(),'Sales Tax Grid')]//..//..//..//mat-icon[@data-mat-icon-name='fa-plus'] | (//h5[contains(text(),'Sales Tax Grid')]//..//..//..//mat-icon)[2]")
    protected WebElement salesTaxGridPlusIcon;
    @FindBy(xpath = "//p[contains(text(),'Tax Classification')]//..//..//..//div//input | //p[normalize-space()='Tax Classification']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement taxClassificationInputField;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveTaxGridInsidePopup;
    @FindBy(xpath = "(//p[contains(text(),'Lab/Office ')]//..//..//..//div//input)[2] | //p[normalize-space()='Lab/Office']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement labOfficeInputField;
    @FindBy(xpath = "//p[contains(text(),'Quality View')]//..//..//..//div//input | //p[normalize-space()='Quality View']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement qualityViewInputField;
    @FindBy(xpath = "//p[contains(text(),'Material Group (H)')]//..//..//div//div[@class='corrected-text with-border']")
    protected WebElement externalMaterialGroupInputStrokedValue;
    @FindBy(xpath = "//p[contains(text(),'MRP Type')]//..//..//div//div[@class='corrected-text with-border']")
    protected WebElement mrpTypeInputStrokedValue;
    @FindBy(xpath = "//p[text()='Storage Bin']/../../..//span")
    protected WebElement storageBinInputStrokedValue;

    /*
     * QAA-TC-450
     */
    @FindBy(xpath = "//lib-button[@type='plain']//mat-icon[@role='img'][normalize-space()='caret-down'] | //lib-button[@libtooltip='Jump to']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button'] | //mat-icon[@fonticon='fa-list']")
    protected WebElement jumpDropdown;
    @FindBy(xpath = "//button[normalize-space()='Storage Data']")
    protected WebElement storageDataButtonInsideDropdown;
    @FindBy(xpath = "//lib-text-line[@type='small']//p[contains(text(),'Storage Data')]")
    protected WebElement storageDataSection;
    @FindBy(xpath = "//button[normalize-space()='Duplicate Check']")
    protected WebElement duplicateCheck;
    @FindBy(xpath = "//button[normalize-space()='Duplicate Rule with Warning']")
    protected WebElement duplicateRuleWithWarning;
    @FindBy(xpath = "//p[normalize-space()='TYPE']//..//..//..//div//input")
    protected WebElement classAttType;
    @FindBy(xpath = "//p[normalize-space()='DESIGNATION']//..//..//..//div//input")
    protected WebElement classAttDesignation;
    @FindBy(xpath = "//p[normalize-space()='WIDTH']//..//..//..//div//input")
    protected WebElement classAttWidth;
    @FindBy(xpath = "//p[normalize-space()='OUTER DIAMETER']//..//..//..//div//input")
    protected WebElement classAttOuterDiameter;
    @FindBy(xpath = "//p[normalize-space()='NO OF ROWS']//..//..//..//div//input")
    protected WebElement classAttNoOfRows;
    @FindBy(xpath = "//p[normalize-space()='BORE DIAMETER']//..//..//..//div//input")
    protected WebElement classAttBoreDiameter;
    @FindBy(xpath = "//th[normalize-space()='Match']")
    protected WebElement duplicateCheckMatch;
    @FindBy(xpath = "//th[normalize-space()='Object Number']")
    protected WebElement duplicateCheckObjectnumber;
    @FindBy(xpath = "//th[normalize-space()='Material Type']")
    protected WebElement duplicateCheckMaterialType;
    @FindBy(xpath = "//th[contains(text(),'Material Description')]")
    protected WebElement duplicateCheckMaterialDesc;
    @FindBy(xpath = "//div[@class='f-col root']//lib-button[@type='major']")
    protected WebElement ignoreButton;
    @FindBy(xpath = "//button[normalize-space()='Sales Tax Grid']")
    protected WebElement salesTaxGridButtonInsideDropdown;

    /*
     * Save as draft
     */
    @FindBy(xpath = "//p[text()='Authorization Group.']/../../..//input")
    protected WebElement authorizationGroup;
    @FindBy(xpath = "//h4[text()='Nothing to see here']")
    protected WebElement nothingToSeeMsg;
    @FindBy(xpath = "//p[contains(text(),'Plant:0002')]")
    protected WebElement plant0002Prospecta;
    @FindBy(xpath = "//p[normalize-space()='0001 -- Sales Org. 001']//..//..//..//lib-checkbox")
    protected WebElement salesOrgCheckbox001;
    @FindBy(xpath = "(//tbody/tr[1]/td[1]//..//button//span//mat-icon)[1]")
    protected WebElement actionIconForFirstValueReviewer;

    /*
     * QAA-73 Cancel Functionality
     */
    @FindBy(xpath = "//h4[normalize-space()='Confirmation']/../../..//div//textarea")
    protected WebElement reasonTextBox;
    @FindBy(xpath = "//button[normalize-space()='Confirm']")
    protected WebElement confirmBtn;
    @FindBy(xpath = "//span[normalize-space()='CANCELLED']")
    protected WebElement statusCancel;
    @FindBy(xpath = "//p[contains(text(),' Material is Configurable ')]//..//..//..//div//lib-checkbox")
    protected WebElement qualityViewField;

    /*
     * QAA-57
     */
    @FindBy(xpath = "(//p[.='Requestor']/../../../..//p[.=' View changes '])[1]")
    protected WebElement viewChangesRequestor;
    @FindBy(xpath = "//p[normalize-space()='Header data']")
    protected WebElement HeaderData;
    @FindBy(xpath = "//h1[normalize-space()='Class type']")
    protected WebElement classTypeFeildsInForms;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Size/Dimension']/../..//lib-text-line)[2]")
    protected WebElement sizeDemensionBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Size/Dimension']/../..//lib-text-line)[3]")
    protected WebElement sizeDemensionAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Part Number']/../..//lib-text-line)[2] | (//table[@role='table']//lib-text-line[.='Manufacturer']/../..//lib-text-line)[2]")
    protected WebElement manufacturerBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Part Number']/../..//lib-text-line)[3] | (//table[@role='table']//lib-text-line[.='Manufacturer']/../..//lib-text-line)[3]")
    protected WebElement manufacturerAfter;
    @FindBy(xpath = "//lib-button[@icon='times']//button")
    protected WebElement closeBtn;

    /*
     * Duplicate Rule with rejection flow
     */
    @FindBy(xpath = "//button[normalize-space()='Duplicate Rule with Rejection U']")
    protected WebElement flowDuplicateRuleWithRejection;
    @FindBy(xpath = "(//table[@role='table'])[1]//tr[1]//td[3]")
    protected WebElement duplicateRecord;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='TEXT CHAR']/../..//lib-text-line)[2]")
    protected WebElement textCharBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='TEXT CHAR']/../..//lib-text-line)[3]")
    protected WebElement textCharAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='List Dropdown']/../..//lib-text-line)[2] | (//table[@role='table']//lib-text-line[.='List Dropdown']/../..//div)[1]")
    protected WebElement listDropDownValueBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='List Dropdown']/../..//lib-text-line)[3] | (//table[@role='table']//lib-text-line[.='List Dropdown']/../..//div)[2]")
    protected WebElement listDropDownValueAfter;
    @FindBy(xpath = "//input[@placeholder='Search']")
    protected WebElement searchButtonRecordNumberApprover;

    /*
     * QAA-62
     */
    @FindBy(xpath = "//lib-text-line[.='Mfr part profile ']/following-sibling::div//input | //p[normalize-space()='Mfr part profile']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement mfrPartProfile;
    @FindBy(xpath = "//lib-text-line[.='Order Unit ']/following-sibling::div//input | //p[normalize-space()='Order Unit']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement orderUnit;
    @FindBy(xpath = "//lib-text-line[.='X-Plant Material Status ']/following-sibling::div//input | //p[normalize-space()='X-Plant Material Status']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement xplant;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-times']")
    protected WebElement searchClose;
    @FindBy(xpath = "(//span[.='id'])[1]")
    protected WebElement clickID;
    @FindBy(xpath = "(//span[normalize-space()='COMPLETED']//..//..//..//..//..//p[contains(text(),'View changes')])[1]")
    protected WebElement completedViewProcessLogViewChanges;
    @FindBy(xpath = "(//p[normalize-space()='Initiator']//..//..//..//..//..//p[contains(text(),'View changes')])[1]")
    protected WebElement completedViewChangesForInitiator;
    @FindBy(xpath = "(//p[normalize-space()='Reviewer']//..//..//..//..//p[contains(text(),'View changes')])[1]")
    protected WebElement completedViewProcessLogViewChangesReviewer;
    @FindBy(xpath = "//button[contains(.,'Summary - Transformation Rule')]")
    protected WebElement summaryTransformationRuleButton;
    @FindBy(xpath = "//span[text()=' Approve ']")
    protected WebElement approverButton;
    @FindBy(xpath = "//span[contains(.,'Auto-claim')]/..//input")
    protected WebElement autoClaimToggle;
    @FindBy(xpath = "//lib-text-line[.='Lab/Office ']/following-sibling::div//input | //p[normalize-space()='Lab/Office']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement ddnLabOffice;
    @FindBy(xpath = "//mat-label[.='Quality View']/following-sibling::div//input | //p[normalize-space()='Quality View']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement enterQualityView;
    @FindBy(xpath = "//mat-label[.='Basic View']/following-sibling::div//input | //p[normalize-space()='Basic View']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement baseView;

    /*
     * QAA-57
     */
    @FindBy(xpath = "(//span[.='Automation Number'])[1]")
    protected WebElement automationNumberID;
    @FindBy(xpath = "(//span[.='id'])[1]")
    protected WebElement addressMaintenanceId;
    @FindBy(xpath = "(//span[@class='mat-button-wrapper']//mat-icon[.='times'])[1]")
    protected WebElement closeButtonViewEmailLogs;
    @FindBy(xpath = "//lib-text-line//p[contains(.,'Header data')]")
    protected WebElement getTextAddress;
    @FindBy(xpath = "//p[text()=' Address Maintenance ']")
    protected WebElement addressMaintenace;
    @FindBy(xpath = "//button[text()=' Summary Of Address Maintenance ']")
    protected WebElement buttonAddressMaintainence;
    @FindBy(xpath = "//span[normalize-space()='Save']//..//..//..//..//mat-icon")
    protected WebElement saveDropDownIcon;

    /*
     * Defaults verify
     */
    @FindBy(xpath = "//p[contains(text(),'MRP Group')]//..//..//..//div//input | //p[contains (text(), 'MRP Group')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement mrpGroupInputField;
    @FindBy(xpath = "//p[normalize-space()='Sales Tax Grid']")
    protected WebElement salesTaxGridRow;
    @FindBy(xpath = "//p[contains(text(),'Country')]//..//..//..//div//input | //p[normalize-space()='Country']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement countryInputField;

    @FindBy(xpath = "(//p[contains(text(),'Tax Indicator')]//..//..//div//input)[2] | //p[contains(text(),'Tax Indicator')]//..//..//div//input")
    protected WebElement taxIndicatorInputField;
    @FindBy(xpath = "(//p[contains(text(),'Tax Category')]//..//..//div//input)[2] | //p[contains(text(),'Tax Category')]//..//..//div//input")
    protected WebElement taxCategoryInputField;
    @FindBy(xpath = "(//mat-icon[contains(text(),'times')])[1]")
    protected WebElement salesTaxGridCloseIcon;
    @FindBy(xpath = "//p[contains(text(),'Valid from - X-Plant Material Status')]//..//..//..//input")
    protected WebElement validFromXPlantMaterialStatusInputField;
    @FindBy(xpath = " //p[contains(text(),'General Item Cat. Group field under Basic Data 1 section in Material Master     dataset for the record 000000001871 - Field value not present ')]")
    protected WebElement generalItemCatMsg;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//p)[1]")
    protected WebElement firstRecordInInbox;
    @FindBy(xpath = "//button[normalize-space()='Due']")
    protected WebElement dueButton;
    @FindBy(xpath = "//tbody/tr")
    protected WebElement numberOfRecords;
    @FindBy(xpath = "//button[contains(.,'Requested by')]")
    protected WebElement requestedByButton;
    @FindBy(xpath = "//div[@class='dropdown-search-wrapper']//input[@type='text']")
    protected WebElement searchRequestedBy;
    @FindBy(xpath = "//span[contains (text(),'automate initiator')] | //span[contains (text(),'auto initiator')]")
    protected WebElement autoInitiatorChkbox;
    @FindBy(xpath = "//span[contains (text(),'automate_initiator')] | //span[contains (text(),'automate initiator')]")
    protected WebElement automateInitiatorChkbox;
    @FindBy(xpath = "//lib-button[@libhtmltooltip='Configure view']/button")
    protected WebElement configureViewButton;
    @FindBy(xpath = "//tbody/tr[@role='row']/td[7]/div[1]//input")
    protected WebElement countryInputFieldInGrid;
    @FindBy(xpath = "//tbody/tr[@role='row']/td[7]/div[1]//input")
    protected WebElement countryInputFieldInGridSummary;
    @FindBy(xpath = "//tbody/tr[@role='row']/td[8]/div[1]//input")
    protected WebElement taxIndicatorInputFieldInGrid;
    @FindBy(xpath = "//tbody/tr[@role='row']/td[8]/div[1]//input")
    protected WebElement taxIndicatorInputFieldInGridSummary;
    @FindBy(xpath = "//tbody/tr[@role='row']/td[6]/div[1]//input")
    protected WebElement taxCategoryInputFieldInGrid;
    @FindBy(xpath = "//tbody/tr[@role='row']/td[6]/div[1]//input//..//mat-icon[@fonticon='fa-times']")
    protected WebElement clearTaxCategoryInputFieldInGrid;
    @FindBy(xpath = "(//div[contains(text(),'Country')]//..//..//..//..//..//..//..//div[@class='mdo-field-input ng-star-inserted']//input)[3]")
    protected WebElement taxCategoryInputFieldInGridApprover;
    @FindBy(xpath = "(//div[contains(text(),'Country')]//..//..//..//..//..//..//..//div[@class='mdo-field-input ng-star-inserted']//input)[2]")
    protected WebElement countryInputFieldInGridRev;
    @FindBy(xpath = "(//div[contains(text(),'Country')]//..//..//..//..//..//..//..//div[@class='mdo-field-input ng-star-inserted']//input)[3]")
    protected WebElement taxIndicatorInputFieldInGridRev;
    @FindBy(xpath = "(//div[contains(text(),'Country')]//..//..//..//..//..//..//..//div[@class='mdo-field-input ng-star-inserted']//input)[4]")
    protected WebElement taxCategoryInputFieldInGridRev;
    @FindBy(xpath = "//p[normalize-space()='Reviewer2'] | //p[normalize-space()='Reviewer 2']")
    protected WebElement stepReviewer2;
    @FindBy(xpath = "//p[normalize-space()='Reviewer1'] | //p[normalize-space()='Reviewer 1']")
    protected WebElement stepReviewer1;
    @FindBy(xpath = "//p[normalize-space()='Long description']/../..//textarea")
    protected WebElement longDescriptionAutoGenerated;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr)[1]//td[4]")
    protected WebElement duplicateLongDescription;
    @FindBy(xpath = "//p[contains(text(),'System name')]//..//..//div")
    protected WebElement systemName;

    /*
     * Duplicate Check
     */
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Part Number']/../..//lib-text-line)[2]")
    protected WebElement manufacturePartNumberBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Part Number']/../..//lib-text-line)[3]")
    protected WebElement manufacturePartNumberAfter;
    @FindBy(xpath = "//p[normalize-space()='Classification data'] | //lib-text-line[normalize-space()='Classification data']")
    protected WebElement classificationDataHeader;
    @FindBy(xpath = "//tr//span[@class='mat-button-wrapper']//mat-icon[contains(@class,'fa-external-link-alt')]")
    protected WebElement extractClassificationdataButton;
    @FindBy(xpath = "(//lib-button[@libtooltip='View characteristic changes']//mat-icon[@role='img'])[1] | (//lib-button[@libtooltip='View characteristic changes']//mat-icon[@role='img'])[2]")
    protected WebElement extractClassificationdataButtonAfterEdit;
    @FindBy(xpath = "//p[contains(.,'records found')]")
    protected WebElement recordFound;
    @FindBy(xpath = "//span[text()='id']/..")
    protected WebElement idOption;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Outer diameter']/..//td)[2]")
    protected WebElement outerDiaBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Outer diameter']/..//td)[3]")
    protected WebElement outerDiaAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Type']/..//td)[2]")
    protected WebElement typeBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Type']/..//td)[3]")
    protected WebElement typeAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Width']/..//td)[2]")
    protected WebElement widthBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Width']/..//td)[3]")
    protected WebElement widthAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Bore diameter']/..//td)[2]")
    protected WebElement boreDiaBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Bore diameter']/..//td)[3]")
    protected WebElement boreDiaAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Designation']/..//td)[2]")
    protected WebElement designationBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Designation']/..//td)[3]")
    protected WebElement designationAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='No of rows']/..//td)[2]")
    protected WebElement noOfRowsBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='No of rows']/..//td)[3]")
    protected WebElement noOfRowsAfter;
    @FindBy(xpath = "//th[normalize-space()='Match']")
    protected WebElement headerMatch;
    @FindBy(xpath = "//th[normalize-space()='Object Number']")
    protected WebElement headerObjectNumber;
    @FindBy(xpath = "//table//th[normalize-space()='Material Type']")
    protected WebElement headerMaterialType;
    @FindBy(xpath = "//table//th[normalize-space()='Long Description'] | //table//th[normalize-space()='Short Description']")
    protected WebElement headerLongDescription;
    @FindBy(xpath = "//th[normalize-space()='TEXT CHAR']")
    protected WebElement headerTextChar;
    @FindBy(xpath = "//th[normalize-space()='List Dropdown']")
    protected WebElement headerListDropDown;
    @FindBy(xpath = "(//div[@class='root']//div[@class='f-row breadcrum-toolbar']//mat-icon[normalize-space()='times'])[1] | //pros-instance-diagram[@class='ng-star-inserted']//mat-icon[@role='img']")
    protected WebElement flowDiagramCloseIcon;
    @FindBy(xpath = "//lib-button[@icon='diagram-subtask']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement flowViewIcon;

    /*
     * Duplicate Rule for platform object
     */
    @FindBy(xpath = "//button[normalize-space()='Duplicate Check for Platform Object']")
    protected WebElement flowDuplicateCheckforPlatformObject;
    @FindBy(xpath = "//input[@data-placeholder='Search']/..//mat-icon[@role='img'][normalize-space()='times']")
    protected WebElement clearRecordSearch;
    @FindBy(xpath = "//p[normalize-space()='Status']//..//..//..//..//..//..//..//tr[1]//td[5]")
    protected WebElement recordStatus;

    /*
     * Transformation Rule Calculation
     */
    @FindBy(xpath = "//mat-label[.='X(Denominator)']/following-sibling::div//input")
    protected WebElement enterDenominator;
    @FindBy(xpath = "//mat-label[.='Y(Numerator)']/following-sibling::div//input")
    protected WebElement enterNemurator;
    @FindBy(xpath = "//mat-label[.='Excess Weight Tolerance']/following-sibling::div//input")
    protected WebElement getToalValueFromExcessWeightTolerance;
    @FindBy(xpath = "//p[normalize-space()='0002'] | //lib-text-line[normalize-space()='Plant:0002']")
    protected WebElement plant0002Header;
    @FindBy(xpath = "//p[normalize-space()='0001'] | //lib-text-line[normalize-space()='Plant:0001']")
    protected WebElement plant0001Header;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']")
    protected WebElement plantDataTabInProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='0001']//..//..//mat-icon)[1] | (//p[normalize-space()='Plant:0001']//..//..//mat-icon)[1] | (//lib-text-line[normalize-space()='Plant:0001']//..//mat-icon)[1]")
    protected WebElement plant0001ExpandIcon;
    @FindBy(xpath = "(//p[normalize-space()='0002']//..//..//mat-icon)[1] | (//lib-text-line[normalize-space()='Plant:0002']//..//mat-icon)[1]")
    protected WebElement plant0002ExpandIcon;
    @FindBy(xpath = "(//p[normalize-space()='Storage Data']//..//..//mat-icon)[1] | (//lib-text-line[normalize-space()='Storage Data']//..//mat-icon)[1]")
    protected WebElement storageDataExpandIcon;
    @FindBy(xpath = "(//p[normalize-space()='Valuation Data']//..//..//mat-icon)[1] | (//lib-text-line[normalize-space()='Valuation Data']//..//mat-icon)[1]")
    protected WebElement valuationDataExpandIcon;
    @FindBy(xpath = "(//p[normalize-space()='Forecast Parameters']//..//..//mat-icon)[1] | (//lib-text-line[normalize-space()='Forecast Parameters']//..//mat-icon)[1]")
    protected WebElement forecastParametersExpandIcon;
    @FindBy(xpath = "//p[normalize-space()='Forecast Parameters']//..//..//following::mat-tree-node//p | //lib-text-line[contains (text(), 'Forecast model')]")
    protected WebElement forecastParametersValue;
    @FindBy(xpath = "//p[normalize-space()='Storage Data']//..//..//following::mat-tree-node//p | //lib-text-line[contains (text(), 'Storage Location')]")
    protected WebElement storageDataValue;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data']//..//..//following::mat-tree-node//p | //lib-text-line[contains (text(), 'Valuation Type')]")
    protected WebElement valuationDataValue;
    @FindBy(xpath = "(//span[normalize-space()='COMPLETED']//..//..//..//..//..//p[contains(text(),'View changes')])[1] | (//span[normalize-space()='Completed']//..//..//..//..//..//p[contains(text(),'View changes')])")
    protected WebElement viewChangeOption;

    /*
     * Restriction
     */
    @FindBy(xpath = "(//p[normalize-space()='Division']//..//..//..//div//input/../..//button)[1]")
    protected WebElement divisionOptionCloseButton;
    @FindBy(xpath = "(//p[normalize-space()='Purchasing group']//..//..//..//div//input/../..//button)[1]")
    protected WebElement purchasingGroupValueClearBtn;
    @FindBy(xpath = "//span[@class='mat-option-text']")
    protected WebElement availableOptions;
    @FindBy(xpath = "//p[contains(text(),'Purchasing group')]//..//..//..//div//input | //p[normalize-space()='Purchasing group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement purchasingGroupInputField;
    @FindBy(xpath = "//p[normalize-space()='Field']//..//..//..//input")
    protected WebElement taxField;
    @FindBy(xpath = "(//p[normalize-space()='Purchasing group']//..//..//div//input/../..//button)[1]")
    protected WebElement purchasingGroupCloseButton;
    @FindBy(xpath = "(//table[@role='table']//tr[1]//td[4])[1]//input")
    protected WebElement taxFieldReviewer;
    @FindBy(xpath = "(//table[@role='table']//tr[1]//td[3])[1]//input")
    protected WebElement taxClassificationReviewer;
    @FindBy(xpath = "(//button[contains(.,'angle-down')])[24]")
    protected WebElement taxClaasificationOptions;
    @FindBy(xpath = "(//table[@role='table']//tr[1]//td[7])[1]//input")
    protected WebElement taxFieldSummary;
    @FindBy(xpath = "(//table[@role='table']//tr[1]//td[6])[1]//input")
    protected WebElement taxClassificationSummary;
    @FindBy(xpath = "//button[contains(.,'Auto Invite Partner')]")
    protected WebElement autoInvitePartnerFlow;
    @FindBy(xpath = "//p[normalize-space()='Reference Record']//..//..//div//input | //p[normalize-space()='Reference Record']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement referenceRecord;
    @FindBy(xpath = "//lib-button[@icon='diagram-subtask']")
    protected WebElement processInstanceDiagramBtn;
    @FindBy(xpath = "//lib-button[@icon='diagram-subtask']")
    protected WebElement processInstanceDiagramButton;
    @FindBy(xpath = "//input[@id='login']")
    protected WebElement yopmailEmail;
    @FindBy(xpath = "//iframe[@name='ifmail']")
    protected WebElement mailFrame;
    @FindBy(xpath = "//a[normalize-space()='Join']")
    protected WebElement joinBtn;
    @FindBy(xpath = "//lib-input[@label='Verify password']//input[@type='password'] | //lib-input[@label='Confirm new password']//input[@type='password']")
    protected WebElement verifyPassword;
    @FindBy(xpath = "//button[normalize-space()='Set password and login']")
    protected WebElement setPasswordAndLoginBtn;
    @FindBy(xpath = "//mat-dialog-container//lib-button[@icon='times']")
    protected WebElement closeAccessDenied;
    @FindBy(xpath = "//a[normalize-space()='Join']")
    protected WebElement joinButton;
    @FindBy(xpath = "//div[@id='STP_DESC']//mat-checkbox")
    protected WebElement configureViewStepChkbox;
    @FindBy(xpath = "//th[normalize-space()='Step']")
    protected WebElement stepColumnHeader;
    @FindBy(xpath = "//button[normalize-space()='Set password and login'] | //button[normalize-space()='Continue']")
    protected WebElement setPasswordAndLoginButton;

    /*
     * QAA-385
     */
    @FindBy(xpath = "//span[contains(.,'Sent on')]")
    protected WebElement sentOnInProgress;
    @FindBy(xpath = "//div[text()='End']")
    protected WebElement endDate;
    @FindBy(xpath = "//span[contains(.,'Requested by')]")
    protected WebElement requestedBy;
    @FindBy(xpath = "(//p[contains(.,'Auto Initiator')])[1]")
    protected WebElement requestedByInitator;
    @FindBy(xpath = "//span[@class='mat-list-item-content' and contains(.,'DIW')] | (//span[normalize-space()='Flows'])[1] | //div[@class='f-col primarynav-logo']//following::span[normalize-space()='DIW']")
    protected WebElement diw;
    @FindBy(xpath = "//div[@id='RCVD_ON']//mat-checkbox")
    protected WebElement configureViewSentOnChkbox;
    @FindBy(xpath = "//div[@id='REQ_BY']//mat-checkbox")
    protected WebElement configureViewSentByChkbox;
    @FindBy(xpath = "//th[normalize-space()='Sent on']")
    protected WebElement sentOnHeader;
    @FindBy(xpath = "//th[normalize-space()='Sent by']")
    protected WebElement sentByHeader;
    @FindBy(xpath = "//span[contains(.,'Visible only')]")
    protected WebElement visibleOnly;
    @FindBy(xpath = "//div[contains(@id,'cdk-drop-list')]//input")
    protected WebElement checkBoxChecked;
    @FindBy(xpath = "//div[contains(@class,'list-pagination')]//lib-text-line//p")
    protected WebElement pageCount;
    @FindBy(xpath = "//div[contains(@class,'list-pagination')]//lib-button[@icon='chevron-double-right']//mat-icon")
    protected WebElement paginationLastPage;

    /*
     * Restrictions
     */
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Division']/..//td)[2]")
    protected WebElement divisionBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Division']/..//td)[3]")
    protected WebElement divisionAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='X(Denominator)']/..//td)[2]")
    protected WebElement xDenometorBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='X(Denominator)']/..//td)[3]")
    protected WebElement xDenometorAfter;
    @FindBy(xpath = "//p[contains(.,'Sales Tax Grid (Header Data)')]")
    protected WebElement salesTaxGridHeader;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-arrow-up-right-from-square']")
    protected WebElement extractSalesTaxGridHeaderButton;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Field']/..//td)[2]")
    protected WebElement fieldBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Field']/..//td)[3]")
    protected WebElement fieldAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Tax Classification']/..//td)[2]")
    protected WebElement taxClassificationBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Tax Classification']/..//td)[3]")
    protected WebElement taxClassificationAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='General Item Cat. Group']/..//td)[2]")
    protected WebElement generalItemCatGroupBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='General Item Cat. Group']/..//td)[3]")
    protected WebElement generalItemCatGroupAfter;
    @FindBy(xpath = "(//span[normalize-space()='COMPLETED']//..//..//..//..//..//p[contains(text(),'View changes')])[1] | (//span[normalize-space()='Completed']//..//..//..//..//..//p[contains(text(),'View changes')])[1]")
    protected WebElement viewChangesReviewer;
    @FindBy(xpath = "//p[@class='small no-wrap ng-star-inserted'][normalize-space()='Valuation Data']")
    protected WebElement valuationDataHeader;
    @FindBy(xpath = "//span[contains(.,'Sent on')]/following-sibling::span[contains(@class,'value')]")
    protected WebElement selectedSentOnDate;
    @FindBy(xpath = "(//lib-button[@icon='star'])[1]")
    protected WebElement firstStarIcon;
    @FindBy(xpath = "//div[@class='task-inbox']//tbody//tr//td[4]")
    protected WebElement dateInListPage;

    /*
     * QAA-391
     */
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Part Number']/../..//lib-text-line)[2]")
    protected WebElement manufacturerPartNumberBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Part Number']/../..//lib-text-line)[3]")
    protected WebElement manufacturerPartNumberAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Gross Weight']/../..//lib-text-line)[2]")
    protected WebElement grossWeightBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Gross Weight']/../..//lib-text-line)[3]")
    protected WebElement grossWeightAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Old Material Number']/../..//lib-text-line)[2]")
    protected WebElement oldMaterialNumberBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Old Material Number']/../..//lib-text-line)[3]")
    protected WebElement oldMaterialNumberAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Net Weight']/../..//lib-text-line)[2]")
    protected WebElement netWeightBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Net Weight']/../..//lib-text-line)[3]")
    protected WebElement netWeightAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Lab/Office']/../..//lib-text-line)[2]")
    protected WebElement labOfficeBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Lab/Office']/../..//lib-text-line)[3]")
    protected WebElement labOfficeAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Quality View']/../..//lib-text-line)[2]")
    protected WebElement qualityViewBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Quality View']/../..//lib-text-line)[3]")
    protected WebElement qualityViewAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Authorization Group.']/../..//lib-text-line)[2]")
    protected WebElement authorizationGroupBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Authorization Group.']/../..//lib-text-line)[3]")
    protected WebElement authorizationGroupAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='X(Denominator)']/../..//lib-text-line)[2]")
    protected WebElement xDenominatorBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='X(Denominator)']/../..//lib-text-line)[3]")
    protected WebElement xDenominatorAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Y(Numerator)']/../..//lib-text-line)[2]")
    protected WebElement yNumeratorBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Y(Numerator)']/../..//lib-text-line)[3]")
    protected WebElement yNumeratorAfter;
    @FindBy(xpath = "//p[normalize-space()='X-Plant Material Status']//..//..//..//div//input | //p[normalize-space()='X-Plant Material Status']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement xPlantMaterialStatusInputField;
    @FindBy(xpath = "//p[normalize-space()='X-Plant Material Status']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]//..//mat-icon")
    protected WebElement xPlantMaterialStatusInputFieldIcon;
    @FindBy(xpath = "//button[normalize-space()='Platform object grid flow']")
    protected WebElement platformObjectGridFlow;
    @FindBy(xpath = "//pros-transaction-url[@class='ng-star-inserted']//mat-icon[@role='img']//..//..//..//input")
    protected WebElement gridURLInputDefault;
    @FindBy(xpath = "//pros-transaction-url[@class='ng-star-inserted']//mat-icon[@role='img']")
    protected WebElement gridUrlExtractIcon;
    @FindBy(xpath = "//img[@class='hfe-site-logo-img elementor-animation-']")
    protected WebElement logoProspecta;
    @FindBy(xpath = "(//div[contains(text(),'Grid Decimal Value')]//..//..//..//..//..//..//div//input)[5]")
    protected WebElement gridDecimalInput;
    @FindBy(xpath = "(//span[contains (text(), 'Yes')])[1]")
    protected WebElement gridRadioButtonYes;
    @FindBy(xpath = "//div[contains(text(),'Grid List Dropdown Multiselect')]//..//..//..//..//..//..//lib-chip//span")
    protected WebElement gridListDropMultiValue;
    @FindBy(xpath = "//div[@class='ql-editor']//p")
    protected WebElement richTextEditorValue;
    @FindBy(xpath = "//p[normalize-space()='List Dropdown']//..//..//div//input")
    protected WebElement listDropdownField;
    @FindBy(xpath = "(//div[contains(text(),'Grid Email')]//..//..//..//..//..//..//div//input)[14]")
    protected WebElement gridEmailInputDefault;
    @FindBy(xpath = "(//div[contains(text(),'Grid CHAR')]//..//..//..//..//..//..//div//input)[15]")
    protected WebElement gridCHarInput;
    @FindBy(xpath = "(//div[contains(text(),'Grid Date Past Date')]//..//..//..//..//..//..//div//input)[17]")
    protected WebElement gridDatePastDateField;
    @FindBy(xpath = "//span[contains (text(), '10')]")
    protected WebElement select10thDate;
    @FindBy(xpath = "(//div[contains(text(),'Date Future Date')]//..//..//..//..//..//..//div//input)[18]")
    protected WebElement dateFutureDateField;
    @FindBy(xpath = "(//span[@class='mat-mdc-focus-indicator'])[3]")
    protected WebElement nextMonthIcon;
    @FindBy(xpath = "(//div[contains(text(),'Date Time Past Date')]//..//..//..//..//..//..//div//input)[20]")
    protected WebElement dateTimePastDateField;
    @FindBy(xpath = "(//span[@class='mat-mdc-focus-indicator'])[2]")
    protected WebElement prevMonthIcon;
    @FindBy(xpath = "](//div[contains(text(),'Date Time Future Date')]//..//..//..//..//..//..//div//input)[2")
    protected WebElement dateTimeFutureDateField;
    @FindBy(xpath = "//tbody//tr[1]//td[9]//div//input")
    protected WebElement gridListDropdownDefaultValue;
    @FindBy(xpath = "(//span[contains (text(), 'Yes')])[1]")
    protected WebElement yesGridRadioButton;
    @FindBy(xpath = "(//div[@class='input-date-time f-row mdo-field-input']//input)[9]")
    protected WebElement gridTimeField;
    @FindBy(xpath = "//input[@placeholder='Hours']")
    protected WebElement hoursField;
    @FindBy(xpath = "//span[contains(text(),'Apply')]")
    protected WebElement applyAddTime;
    @FindBy(xpath = "(//div[contains(text(),'Attachment Request Type')]//..//..//..//..//..//..//p[contains (text(), ' Drag files here or ')])[2]")
    protected WebElement browseAttachmentGrid;
    @FindBy(xpath = "//div[@class='f-col attachment-section ng-star-inserted']//div[@class='f-row']")
    protected WebElement uploadedAttachmentRow;
    @FindBy(xpath = "(//td//*[@fonticon='fa-plus'])[2] | (//td//*[@fonticon='fa-plus'])[1]")
    protected WebElement plusIconForAddSecondAttachment;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Date Time Future Date']//..//div[@class='f-col mdo-field mdo-disabled']")
    protected WebElement disabledDateTimeFutureDate;
    @FindBy(xpath = "(//p[normalize-space()='Grid ']")
    protected WebElement gridAutomationHeader;
    @FindBy(xpath = "//mat-label[normalize-space()='Grid Text Key']/following-sibling::div//input")
    protected WebElement gridTextKeyValueInput;
    @FindBy(xpath = "//button[normalize-space()='Duplicate']")
    protected WebElement duplicateButton;
    @FindBy(xpath = "//pros-transaction-grid//tbody/tr")
    protected WebElement gridRows;
    @FindBy(xpath = "//pros-transaction-grid//input[@placeholder='Search']")
    protected WebElement searchBoxGrid;
    @FindBy(xpath = "//button[normalize-space()='Remove']")
    protected WebElement removeButton;
    @FindBy(xpath = "//pros-transaction-grid//lib-pagination/following-sibling::lib-text-line")
    protected WebElement gridPagination;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Grid Date']/..//input")
    protected WebElement gridDateInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Email Automation']/../..//input")
    protected WebElement gridEmailAutomationInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Checkbox Automation']/..//mat-checkbox")
    protected WebElement gridCheckboxAutomationInput;
    @FindBy(xpath = "//lib-button[@libtooltip = 'Actions']")
    protected WebElement actionsButton;
    @FindBy(xpath = "//button[normalize-space()= 'Download template']")
    protected WebElement downloadTemplateButton;
    @FindBy(xpath = "//button[normalize-space()= 'Export Data']")
    protected WebElement exportDataButton;
    @FindBy(xpath = "//button[normalize-space()= 'Import Data']")
    protected WebElement importDataButton;
    @FindBy(xpath = "//pros-transaction-grid//button[contains(@class,'filter')]")
    protected WebElement gridFilterButton;
    @FindBy(xpath = "//lib-button[@libtooltip = 'Actions']")
    protected WebElement actionsBtn;
    @FindBy(xpath = "//button[normalize-space()= 'Download template']")
    protected WebElement downloadTemplateBtn;
    @FindBy(xpath = "//button[normalize-space()= 'Export Data']")
    protected WebElement exportDataBtn;
    @FindBy(xpath = "//button[normalize-space()= 'Import Data']")
    protected WebElement importDataBtn;
    @FindBy(xpath = "//pros-transaction-grid//button[contains(@class,'filter')]")
    protected WebElement gridFilterBtn;
    @FindBy(xpath = "//mat-sidenav//h4[text()='Filter']")
    protected WebElement filterSideSheet;
    @FindBy(xpath = "//pros-expansion-view//button[contains(@class,'filter')]")
    protected WebElement gridFilterBtnExpansionView;
    @FindBy(xpath = "//mat-list-item[.='Grid Text Key']")
    protected WebElement gridTxtKeyFilterOption;
    @FindBy(xpath = "//h4[normalize-space()='Grid Text Key']/../../..//input")
    protected WebElement gridTxtKeyFilterInput;
    @FindBy(xpath = "//lib-button[@libhtmltooltip='Expand']/button")
    protected WebElement expandButton;
    @FindBy(xpath = "//pros-expansion-view//button[contains(@class,'filter')]")
    protected WebElement gridFilterButtonExpansionView;

    /*
     * Daxe flow validation
     */
    @FindBy(xpath = "//button[normalize-space()='Daxe Validations']")
    protected WebElement daxeValidationFlow;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']/../..//lib-button//button | //p[normalize-space()='Plant']/../..//lib-button//button")
    protected WebElement expandPlantDataButton;
    @FindBy(xpath = "//p[normalize-space()='0001 -- PLANT 0001']/../../..//button")
    protected WebElement addplantData001;
    @FindBy(xpath = "//p[normalize-space()='Base unit of measure value should be EA']")
    protected WebElement basicUnitErrorMessage;
    @FindBy(xpath = "//p[normalize-space()='Division field can not be blank']")
    protected WebElement divisonFieldErrorMessage;
    @FindBy(xpath = "//p[normalize-space()='MRP type can not be blank']")
    protected WebElement mrpTypeErrorMessage;
    @FindBy(xpath = "//h4[text()='All errors']/../../..//lib-button[@icon='times']")
    protected WebElement closeIconforError;
    @FindBy(xpath = "//p[normalize-space()='MRP Type']//..//..//..//div//input | //p[normalize-space()='MRP Type']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement mrpTypeInputField;
    @FindBy(xpath = "//p[normalize-space()='Base Unit of Measure']//..//..//..//div//input |  //p[contains (text(), 'Base Unit of Measure')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement basicUnitOfMeasureInputField;
    @FindBy(xpath = "(//p[normalize-space()='Base Unit of Measure']/../../..//button)[1]")
    protected WebElement clearBasicUnitOfMeasureInputField;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Base Unit of Measure']/..//td)[2]")
    protected WebElement basicUnitOfMeasureBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Base Unit of Measure']/..//td)[3]")
    protected WebElement basicUnitOfMeasureAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Industry Sector']/..//td)[2]")
    protected WebElement industrySectorBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Industry Sector']/..//td)[3]")
    protected WebElement industrySectorAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Group']/..//td)[2]")
    protected WebElement materialGroupBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Group']/..//td)[3]")
    protected WebElement materialGroupAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Type']/..//td)[2]")
    protected WebElement materialTypeBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Type']/..//td)[3]")
    protected WebElement materialTypeAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Unit of Weight']/..//td)[2]")
    protected WebElement UnitOfWeightBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Unit of Weight']/..//td)[3]")
    protected WebElement UnitOfWeightAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Volume unit']/..//td)[2]")
    protected WebElement volumeUnitBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Volume unit']/..//td)[3]")
    protected WebElement volumeUnitAfter;
    @FindBy(xpath = "//p[normalize-space()='0001'] | //lib-text-line[normalize-space()='Plant:0001']")
    protected WebElement plant0001OptionViewChanges;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='MRP Type']/..//td)[2]")
    protected WebElement mrpTypeBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='MRP Type']/..//td)[3]")
    protected WebElement mrpTypeAfter;
    @FindBy(xpath = "(//p[normalize-space()='Unit of Weight']/../../..//button)[1]")
    protected WebElement clearUnitOfWeightField;
    @FindBy(xpath = "(//p[normalize-space()='Division']/../../..//button)[1]")
    protected WebElement clearDivisionField;
    @FindBy(xpath = "(//p[normalize-space()='MRP Type']/../../..//button)[1]")
    protected WebElement clearMrpTypeField;
    @FindBy(xpath = "//h5[normalize-space()='Basic Data Text']/../../..//span[contains(.,'Add record')]")
    protected WebElement addBasicDataGridButton;
    @FindBy(xpath = "//p[normalize-space()='Description field in Basic Data Text can not be blank']")
    protected WebElement descriptionErrorMessage;
    @FindBy(xpath = "//tbody[@role='rowgroup']//tr[1]//td[5]//div//input")
    protected WebElement descriptionInput;
    @FindBy(xpath = "//p[normalize-space()='Additional']/../../..//input")
    protected WebElement additionalInput;
    @FindBy(xpath = "(//mat-icon[@role='img'][contains(.,'ellipsis-h')])[3] | (//td[@role='cell']//lib-button[@type='plain']//span[@class='mat-button-wrapper'])[2]")
    protected WebElement ecllipsIconToEdit;
    @FindBy(xpath = "//p[normalize-space()='Description']/../../..//input")
    protected WebElement descriptionInput1;
    @FindBy(xpath = "//p[contains(.,'Basic Data Text')]")
    protected WebElement basicDataTextHeader;
    @FindBy(xpath = "//td[contains (text(),'Language ')]//..//td[2]")
    protected WebElement languageBefore;
    @FindBy(xpath = "//td[contains (text(),'Language ')]//..//td[3]")
    protected WebElement languageAfter;
    @FindBy(xpath = "//td[contains (text(),'Additional ')]//..//td[2]")
    protected WebElement additionalBefore;
    @FindBy(xpath = "//td[contains (text(),'Additional ')]//..//td[3]")
    protected WebElement additionalAfter;
    @FindBy(xpath = "//td[contains (text(),'Description ')]//..//td[2]")
    protected WebElement descriptionBefore;
    @FindBy(xpath = "//td[contains (text(),'Description ')]//..//td[3]")
    protected WebElement descriptionAfter;
    @FindBy(xpath = "//tbody[@role='rowgroup']//tr[1]//td[4]//div//input")
    protected WebElement additionalInputSummary;
    @FindBy(xpath = "//tbody[@role='rowgroup']//tr[1]//td[3]//div//input")
    protected WebElement LanguageInputSummary;
    @FindBy(xpath = "(//p[normalize-space()='Base Unit of Measure']/../../..//button)[1]")
    protected WebElement clearBasicUnitOfMeasureField;
    @FindBy(xpath = "(//mat-expansion-panel-header/span[1]/mat-panel-title[1]/div[1])[1]")
    protected WebElement processLogTitleNew;

    /*
     * Cross data set rule
     */
    @FindBy(xpath = "//button[normalize-space()='Cross Dataset Rule']")
    protected WebElement crossDataSetRule;
    @FindBy(xpath = "//p[normalize-space()='Loading Group']//..//..//..//div//input | //p[contains (text(), 'Loading Group')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement loadngGroupField;
    @FindBy(xpath = "//p[normalize-space()='Material Class']/../../../../..//div[contains(@class,'mat-form-field-infix')]")
    protected WebElement materialClassDropDownButton;
    @FindBy(xpath = "(//div[@class='cdk-overlay-pane']//div//div//input)[1]")
    protected WebElement searchClass;
    @FindBy(xpath = "//span[contains(normalize-space(),'BEARING BALL')]/..//span[@class='mat-checkbox-inner-container'] | //span[normalize-space()='BEARING -- BALL']")
    protected WebElement ballBearingOption;
    @FindBy(xpath = "//td[normalize-space()='TYPE']/..//td[2]//input")
    protected WebElement inputType;
    @FindBy(xpath = "//td[normalize-space()='OUTER DIAMETER']/..//td[2]//input")
    protected WebElement inputOuterDia;
    @FindBy(xpath = "//td[normalize-space()='WIDTH']/..//td[2]//input")
    protected WebElement inputWidth;
    @FindBy(xpath = "//td[normalize-space()='BORE DIAMETER']/..//td[2]//input")
    protected WebElement inputBoreDia;
    @FindBy(xpath = "//td[normalize-space()='DESIGNATION']/..//td[2]//input")
    protected WebElement inputDesignation;
    @FindBy(xpath = "//td[normalize-space()='NO OF ROWS']/..//td[2]//input")
    protected WebElement inputNoOfRows;
    @FindBy(xpath = "//div[@class='mat-tab-label-content']//lib-text-line[contains(.,' Material Master     1 ')]")
    protected WebElement materialMaster1;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Volume']/..//td)[2]")
    protected WebElement volumeBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Volume']/..//td)[3]")
    protected WebElement volumeAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='MRP Controller']/..//td)[2]")
    protected WebElement mrpControllerBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='MRP Controller']/..//td)[3]")
    protected WebElement mrpControllerAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Loading Group']/..//td)[2]")
    protected WebElement loadingGroupBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Loading Group']/..//td)[3]")
    protected WebElement loadingGroupAfter;
    @FindBy(xpath = "//pros-transaction-grid//thead//mat-checkbox")
    protected WebElement selectAllCheckboxGrid;
    @FindBy(xpath = "//lib-button[@icon='compress-alt']")
    protected WebElement closeExpansionViewButton;
    @FindBy(xpath = "//h4[text()='No records to display']")
    protected WebElement noGridRecordsMsg;
    @FindBy(xpath = "//table//td[3]//input")
    protected WebElement gridTextKeyInput;
    @FindBy(xpath = "//h4[normalize-space()='Form view']//..//..//..//..//mat-icon")
    protected WebElement closeFormViewButton;
    @FindBy(xpath = "//pros-expansion-view//lib-search//input")
    protected WebElement searchBoxExpansionView;
    @FindBy(xpath = "//mat-icon[contains(@class,'filter-removal')]")
    protected WebElement clearFilterBtn;
    @FindBy(xpath = "//th[normalize-space()='Numeric Text Automation']")
    protected WebElement numericTextAutomationHeader;
    @FindBy(xpath = "(//table//td[10]//input)[1]")
    protected WebElement firstNumericTextAutomationValue;
    @FindBy(xpath = "(//p[normalize-space()='List Dropdown']/../../..//button)[1] | (//p[normalize-space()='List Dropdown']/../../..//button//mat-icon)[1]")
    protected WebElement clearListDropDownValue;
    @FindBy(xpath = "//input[@id='login']")
    protected WebElement yopMailInput;
    @FindBy(xpath = "//button[@id='refresh']")
    protected WebElement refreshYopMailInbox;
    @FindBy(xpath = "//div[@id='mail']")
    protected WebElement emailText;
    @FindBy(xpath = "//lib-button[@type='plain']//mat-icon[@role='img'][normalize-space()='times']")
    protected WebElement closeIconInTransactionScreen;
    @FindBy(xpath = "//div[@class='cdk-overlay-pane']//input")
    protected WebElement flowSearchInputField;
    @FindBy(xpath = "//button[normalize-space()='Email Notification']")
    protected WebElement emailNotificationFlow;
    @FindBy(xpath = "(//p[@class='base ng-star-inserted'][normalize-space()='View email logs'])[2]")
    protected WebElement viewEmailLogsOfNotification;
    @FindBy(xpath = "(//tbody/tr[1]/td[2]/lib-button[1]/button[1])[3]")
    protected WebElement hersTableEllipsisIcon;

    /*
     * Business partner locators
     */
    @FindBy(xpath = "//p[normalize-space()='Business Partner']")
    protected WebElement businessPartnerData;
    @FindBy(xpath = "//button[normalize-space()='Business Partner external lookup']")
    protected WebElement externalLookupFormOption;
    @FindBy(xpath = "//h5[normalize-space()='BANK DETAILS']")
    protected WebElement bankDetailsTitle;
    @FindBy(xpath = "//lib-button[@libhtmltooltip='Add record']//mat-icon[@role='img']")
    protected WebElement bankDetailsPlusIcon;
    @FindBy(xpath = "//h4[normalize-space()='Form view']")
    protected WebElement formViewTitle;
    @FindBy(xpath = "//p[contains(text(),'IBAN')]//..//..//div//div//div//input")
    protected WebElement ibanInputField;
    @FindBy(xpath = "//p[normalize-space()='View More']")
    protected WebElement viewMoreOption;
    @FindBy(xpath = "//h4[normalize-space()='External LookUp Data']")
    protected WebElement externalLookupTitle;
    @FindBy(xpath = "(//td[@role='cell']//lib-button[@type='plain']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button'])[1]")
    protected WebElement ellipsisIconOfGridRow;
    @FindBy(xpath = "//h4[normalize-space()='External LookUp Data']//..//..//..//input[@placeholder='Search']")
    protected WebElement searchInputInIBANGrid;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[2]//tr[1]//td[1]//span//input | (//span//input[@type='checkbox'])[5]")
    protected WebElement firstRecordCheckbox;
    @FindBy(xpath = "(//tr[1]//td[1]//lib-checkbox//mat-checkbox)[2]//input")
    protected WebElement firstRecordCheckboxEdit;
    @FindBy(xpath = "//h4[contains (text(),'External LookUp')]/following::lib-button//button")
    protected WebElement saveButtonInExternalLookupPage;
    @FindBy(xpath = "(//lib-button[@class='ng-star-inserted']//span[@class='mat-button-wrapper'][normalize-space()='Save'])[2]")
    protected WebElement saveButtonInExternalLookupPageEdit;
    @FindBy(xpath = "//p[contains(text(),'Bank Key')]//..//..//..//div//input")
    protected WebElement bankKeyInputField;
    @FindBy(xpath = "//p[contains(text(),'Account Number')]//..//..//..//div//input")
    protected WebElement accountNumberInputField;
    @FindBy(xpath = "//p[contains(text(),'Control key')]//..//..//..//div//input")
    protected WebElement controlKeyInputField;
    @FindBy(xpath = "//p[contains(text(),'Bank Account')]//..//..//..//div//input")
    protected WebElement bankAccountInputField;
    @FindBy(xpath = "(//div[contains(text(),'IBAN')]//..//..//..//..//..//..//..//div[@class='mdo-field-input ng-star-inserted']//input)[1]")
    protected WebElement ibanValueInRow;
    @FindBy(xpath = "//table//td[8]//mat-checkbox")
    protected WebElement gridSelectedCheckboxAutomation;
    @FindBy(xpath = "//table//td[4]//input")
    protected WebElement gridUrlFieldInput;
    @FindBy(xpath = "//table//td[6]//input")
    protected WebElement gridDateText;
    @FindBy(xpath = "//table//td[9]//input")
    protected WebElement gridEmailAutomationText;
    @FindBy(xpath = "//mat-sidenav//mat-icon[@data-mat-icon-name='fa-times']")
    protected WebElement closeSummaryPage;
    @FindBy(xpath = "//div[@class='f-row breadcrum-toolbar']//mat-icon[@data-mat-icon-name='fa-times']")
    protected WebElement closeSummaryPageIcon;
    @FindBy(xpath = "(//lib-button-group[1]/ul[1]/li[1]/lib-button[1]/button[1]/span[1]/mat-icon)[1] | //mat-sidenav//mat-icon[contains(@fonticon,'ellipsis')]")
    protected WebElement actionIconInbox;
   

    /*
     * QAA-377 [lookUp Rule]
     */
    @FindBy(xpath = "//div[contains(@id,'mat-menu-panel')]//button[contains(.,'Lookup Rule for same Dataset')]")
    protected WebElement buttonLookUpRule;
    @FindBy(xpath = "//button[contains(.,'Lookup Rule for same Dataset')]")
    protected WebElement summaryLookUpRuleButton;

    /*
     *QAA-401 [Edit Related Dataset]
     */
    @FindBy(xpath = "//p[normalize-space()='Equipment Master']")
    protected WebElement selectEquipmentMaster;
    @FindBy(xpath = "//button[contains(.,'Summary Create Equipment')]")
    protected WebElement selectSummaryCreateEquipment;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Valid From']/../..//lib-text-line)[2]")
    protected WebElement validFromBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Valid From']/../..//lib-text-line)[3]")
    protected WebElement validToAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Country']/../..//lib-text-line)[2]")
    protected WebElement manufacturerCountryBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Manufacturer Country']/../..//lib-text-line)[3]")
    protected WebElement manufacturerCountryAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Construction year']/../..//lib-text-line)[2]")
    protected WebElement constructionYearBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Construction year]/../..//lib-text-line)[3]")
    protected WebElement constructionYearAfter;
    @FindBy(xpath = "//p[contains(text(),'Tax Category')]//..//..//div//input[@disabled]")
    protected WebElement taxCategoryInputFieldDisabled;
    @FindBy(xpath = "//p[contains(text(),'Tax Category')]//..//..//..//div[@class='f-col ng-star-inserted hidden-field']")
    protected WebElement taxCategoryInputFieldHidden;
    @FindBy(xpath = "//p[contains(text(),'Tax Category')]//..//..//..//div//lib-text-line[@class='field-label required-field']")
    protected WebElement taxCategoryInputFieldMarkRequired;
    @FindBy(xpath = "//mat-error[text()='This is required field']")
    protected WebElement requiredFieldValidation;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[2]//tr[6]//td[3]")
    protected WebElement sixthRowRecord;
    @FindBy(xpath = "//p[normalize-space()='Company Code']//..//..//mat-icon")
    protected WebElement expandCompanyCodeProcessLog;
    @FindBy(xpath = "//p[normalize-space()='01']")
    protected WebElement companyCodeOptionProcessLog;
    @FindBy(xpath = "//span[@class='filter-text ng-star-inserted']//..//mat-icon['times']")
    protected WebElement clearAppliedFilterGrid;
    @FindBy(xpath = "//pros-expansion-view//mat-icon[contains(@class,'removal')]")
    protected WebElement clearAppliedFilterGridExpansionView;

    /*
     * Web Login For Office 365
     */
    @FindBy(xpath = "//input[@type='email']")
    protected WebElement officeEmail;
    @FindBy(xpath = "//input[@type='submit']")
    protected WebElement officeNxtBtn;
    @FindBy(xpath = "//mat-label[.='Select flow']/following-sibling::div//input")
    protected WebElement selectFlow;
    @FindBy(xpath = "//div[@class='ProgressBar ng-star-inserted']//section[@class='example-section']//p")
    protected WebElement percetageRecord;
    @FindBy(xpath = "//span[text()='Ok']/..")
    protected WebElement acceptWarning;
    @FindBy(xpath = "//span//span[.='Excel']")
    protected WebElement selectExcel;
    @FindBy(xpath = "//span[.='Blank workbook']")
    protected WebElement blankWorkboook;

    @FindBy(xpath = "//input[@placeholder='Code']")
    protected WebElement codeMfa;

    @FindBy(xpath = "//input[@type='otc']")
    protected WebElement officeOtc;
    @FindBy(xpath = "//button[@id='ExcelOnline']")
    protected WebElement excelBtn;
    @FindBy(xpath = "//div[@aria-label='Blank workbook']")
    protected WebElement blankWorkbook;
    @FindBy(xpath = "//iframe[@name='WebApplicationFrame']")
    protected WebElement webAppFrame;
    @FindBy(xpath = "//button[@data-unique-id='pivotOverflowButton']")
    protected WebElement excelmoreOptionBtn;
    @FindBy(xpath = "//button[.='XFuse Qar']")
    protected WebElement xFuseQarBtn;
    @FindBy(xpath = "//button[.='Workspace']")
    protected WebElement workspaceBtn;
    @FindBy(xpath = "//iframe[@class='AddinIframe']")
    protected WebElement addInFrame;
    @FindBy(xpath = "//lib-button[@id='signinButton']")
    protected WebElement signInWithMDO;
    @FindBy(xpath = "//lib-input[@label='Organization id']//input")
    protected WebElement orgIdInput;
    @FindBy(xpath = "//button[.='Continue']")
    protected WebElement continueBtn;
    @FindBy(xpath = "//pros-select[@id='selectFlow']//input")
    protected WebElement selectFlowDropdown;
    @FindBy(xpath = "(//div[contains(text(),'Country')]//..//..//..//..//..//..//..//div[@class='mdo-field-input ng-star-inserted']//input)[4]")
    protected WebElement taxCategoryInputFieldInTransaction;
    @FindBy(xpath = "//mat-drawer-content//div[contains(@class,'breadcrum')]//mat-icon[@fonticon='fa-times']")
    protected WebElement closeSideDrawer;
    @FindBy(xpath = "//form//lib-text-line[normalize-space()='Attachment Request Type']//..//input")
    protected WebElement attachmentReqType;
    @FindBy(xpath = "//form//lib-text-line[normalize-space()='Attachment Data Related']//..//input")
    protected WebElement attachmentDataRelated;
    @FindBy(xpath = "//form//pros-rich-text-editor//p")
    protected WebElement gridRichTextEditor;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Date Time Past Date']/..//input")
    protected WebElement gridDateTimePastDateInput;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Date Time Future Date']/..//input")
    protected WebElement gridDateTimeFutureDateInput;
    @FindBy(xpath = "//div[contains(@class,'breadcrum')]//mat-icon[@fonticon='fa-times']")
    protected WebElement closeFlowSidesheet;
    @FindBy(xpath = "//mat-list-item[.='Grid Decimal Value']")
    protected WebElement gridDecValFilterOption;
    @FindBy(xpath = "//h4[normalize-space()='Grid Decimal Value']/../../..//input")
    protected WebElement gridDecValFilterInput;
    @FindBy(xpath = "//th[normalize-space()='Grid Decimal Value']")
    protected WebElement gridDecValHeader;
    @FindBy(xpath = "(//table//td[4]//input)[1]")
    protected WebElement firstGridDecVal;
    @FindBy(xpath = "//pros-transaction-grid//lib-button[@icon='chevron-right']")
    protected WebElement nextPageBtn;
    @FindBy(xpath = "//pros-expansion-view//tbody/tr")
    protected WebElement gridExpansionRows;

    /*
     * QAA-407
     */
    @FindBy(xpath = "//div[@class='mat-tab-label-content']//lib-text-line[contains(.,'Functional Location 0')] | //div[@class='mat-tab-label-content']//lib-text-line[contains(.,'Functional Location 1')]")
    protected WebElement functionalLocationOne;
    @FindBy(xpath = "//p[normalize-space()='Functional Location']")
    protected WebElement functionalLocationTab;

    /*
     * External Lookup
     */
    @FindBy(xpath = "//p[normalize-space()='BP Type']//..//..//..//div//input")
    protected WebElement bpTypeInputField;
    @FindBy(xpath = "//p[normalize-space()='BP Category']//..//..//..//div//input")
    protected WebElement bpCategoryInputField;
    @FindBy(xpath = "//p[normalize-space()='Region']//..//..//..//div//input")
    protected WebElement regionInputField;
    @FindBy(xpath = "//p[normalize-space()='Country Code']//..//..//..//div//input")
    protected WebElement countryCodeInputField;
    @FindBy(xpath = "//p[normalize-space()='Company Code']//..//..//mat-icon[@data-mat-icon-name='fa-folder-tree']")
    protected WebElement companyCodeTreeIcon;
    @FindBy(xpath = "//p[normalize-space()='01 -- 01']//..//..//..//mat-icon | //p[normalize-space()='01']//..//..//..//mat-icon")
    protected WebElement plusIconInCountryCode;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[5]//td[3]")
    protected WebElement fifthRowRecord;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[8]//td[2]")
    protected WebElement eighthRowRecord;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[18]//td[3]")
    protected WebElement eighteenthRowRecord;
    @FindBy(xpath = "//p[contains(text(),'Header lookup')]//..//..//div//div//div//input")
    protected WebElement headerLookupInputField;
    @FindBy(xpath = "//p[normalize-space()='Select-Multi']//..//..//div//input")
    protected WebElement multiSelectInputField;
    @FindBy(xpath = "//span[contains (text(), 'c1')]//..//span[@class='mat-checkbox-inner-container']")
    protected WebElement optionForMultiSelect;
    @FindBy(xpath = "//p[normalize-space()='Company Code (V):01 -- 01'] | //p[normalize-space()='Company Code (V):01']")
    protected WebElement companyCodeHierarchy;
    @FindBy(xpath = "//p[normalize-space()='Distr. Type']//..//..//..//div//input")
    protected WebElement distTyreInputField;
    @FindBy(xpath = "//p[contains(text(),'Hierarchy lookup')]//..//..//div//div//div//input")
    protected WebElement hierarchyLookupInputField;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[6]//td[3]")
    protected WebElement recordForHeaderLookup;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[1]//td[1]//span//input")
    protected WebElement firstRecordCheckboxOfHeaderLookup;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[2]//tr[6]//td[2] | (//tbody[@role='rowgroup'])[2]//tr[6]//td[2]//p | (//tr[6]//td[2]//p)[2]")
    protected WebElement recordForHierarchyLookup;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[8]//td[3]")
    protected WebElement recordForHierarchyLookup8thRow;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[1]//td[1]//span//input")
    protected WebElement firstRecordCheckboxOfHierarchyLookup;
    @FindBy(xpath = "(//tbody[@role='rowgroup'])[3]//tr[1]//td[1]//span//input | (//span//input[@type='checkbox'])[5]")
    protected WebElement firstRecordCheckboxAtRev;
    @FindBy(xpath = "//span[normalize-space()='SEND FOR CORRECTION']")
    protected WebElement statusSendForCorrection;
    @FindBy(xpath = "//span[normalize-space()='Reserved'] | //span[normalize-space()='RESERVED']")
    protected WebElement statusReserved;
    @FindBy(xpath = "//h4[contains (text(),'External LookUp Data')]/following::lib-button")
    protected WebElement saveButtonForLookup;
    @FindBy(xpath = "(//span[contains(text(),'Save')])[2]")
    protected WebElement saveButtonIBAN;

    /*
     * QAA-TC-550,552,553
     */
    @FindBy(xpath = "(//p[normalize-space()='0001 -- PLANT 0001'])[1]")
    protected WebElement Plant0001HierarchyLabel;
    @FindBy(xpath = "(//p[normalize-space()='0001 -- PLANT 0001'])[1]/following::button[@disabled='true'][1]")
    protected WebElement Plant0001HierarchyEditDisabled;
    @FindBy(xpath = "(//p[normalize-space()='0002 -- Prospecta US Plant2'])[1]/following::button[@disabled='true'][1] | (//p[normalize-space()='0002 -- Prospecta US Plant'])[1]/following::button[@disabled='true'][1]")
    protected WebElement Plant0002HierarchyEditDisabled;
    @FindBy(xpath = "(//p[normalize-space()='0003 -- Melbourne Plant'])[1]/following::button[@disabled='true'][1] | (//p[normalize-space()='0003 -- Melbourne Plant3'])[1]/following::button[@disabled='true'][1]")
    protected WebElement Plant0003HierarchyEditDisabled;
        @FindBy(xpath = "(//div//p[normalize-space()='0001 -- PLANT 0001']/following::div//button[@disabled='true'])[1] | (//div//p[contains (text(), '0001 --')]/following::div//button[@disabled='true'])[1]")
    protected WebElement disabled0001PlantHierarchy;
    @FindBy(xpath = "(//div//p[contains (text(),'0002 --')]/following::div//button[@disabled='true'])[1]")
    protected WebElement disabled0002PlantHierarchy;
    @FindBy(xpath = "(//p[normalize-space()='Storage Data'])[1]//..//..//mat-icon[@fonticon='fa-folder-tree'] | //p[normalize-space()='Storage Data']//..//..//mat-icon[@fonticon='fa-folder-tree']")
    protected WebElement storageDataTreeIcon;
    @FindBy(xpath = "(//div//p[normalize-space()='0004 -- PLANT 0004']/following::div//lib-button//button[@disabled='true'])[1] | (//p[normalize-space()='0004 -- PLANT 0004'])[1]//..//..//..//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-disabled']")
    protected WebElement Plant0004HierarchyEditDisabled;
    @FindBy(xpath = "//p[normalize-space()='0004 -- PLANT 0004']//..//..//..//mat-icon[@class='mat-icon notranslate fa-plus mdo-icons-light mat-icon-no-color ng-star-inserted'] | (//div//p[normalize-space()='0004 -- PLANT 0004']/following::div//span)[1]//mat-icon")
    protected WebElement enabledPlant0004PlusIcon;
    @FindBy(xpath = "//p[normalize-space()='0005 -- PLANT 0005']//..//..//..//mat-icon[@class='mat-icon notranslate fa-plus mdo-icons-light mat-icon-no-color ng-star-inserted'] | (//div//p[normalize-space()='0005 -- PLANT 0005']/following::div//span)[1]//mat-icon")
    protected WebElement enabledPlant0005PlusIcon;
    @FindBy(xpath = "(//p[normalize-space()='0001 -- Storage Location 0001'])[1]//..//..//..//mat-icon | (//p[normalize-space()='Storage Location 0001'])[1]//..//..//..//mat-icon")
    protected WebElement storageLocation0001Plus;
    @FindBy(xpath = "(//p[normalize-space()='Valuation Data'])[1]//..//..//mat-icon[@fonticon='fa-folder-tree']")
    protected WebElement valuationDataTreeIcon;
    @FindBy(xpath = "(//div//p[contains (text(), 'Storage Location 0001')]/following::div//button[@disabled='true'])[1]")
    protected WebElement storageLocation001EditDisabled;
    @FindBy(xpath = "(//div//p[normalize-space()='1 -- 1']/following::div//button[@disabled='true'])[1]")
    protected WebElement valuation1__1EditDisabled;
    @FindBy(xpath = "(//div//p[normalize-space()='01 -- 01(PL01)']/following::div//button[@disabled='true'])[1]")
    protected WebElement valuation01__01PlusDisabled;
    @FindBy(xpath = "(//div//p[normalize-space()='0002 -- 0002']/following::div//button[@disabled='true'])[1]")
    protected WebElement storageLocation002PlusDisabled;
    @FindBy(xpath = "(//p[normalize-space()='1 -- 1'])[1]//..//..//mat-icon | //lib-text-line[normalize-space()='1 -- 1']/following::div[1]//button")
    protected WebElement valuation1Plus;
    @FindBy(xpath = "(//p[normalize-space()='Forecast Parameters'])[1]//..//..//mat-icon[@fonticon='fa-folder-tree']")
    protected WebElement forecastTreeIcon;
    @FindBy(xpath = "(//p[normalize-space()='0001 -- M1'])[1]//..//..//mat-icon | //lib-text-line[normalize-space()='0001 -- M1']/following::div[1]//button")
    protected WebElement forecast0001Plus;
    @FindBy(xpath = "(//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Plant Data'])[1]//..//..//mat-icon[@fonticon='fa-angle-right']")
    protected WebElement expandPlantDataHierarchy;
    @FindBy(xpath = "//p[normalize-space()='Header data']//..//..//mat-icon | (//lib-text-line[normalize-space()='Header data']//..//..//mat-icon)[1]")
    protected WebElement expandHeaderDataProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='Plant Data'])[1]//..//..//mat-icon |  (//lib-text-line[normalize-space()='Plant Data']//..//mat-icon)[1]")
    protected WebElement expandPlantDataProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='0002'])[1]//..//..//mat-icon | (//lib-text-line[normalize-space()='Plant:0002']//..//mat-icon)[1]")
    protected WebElement expand0002HierarchyProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='0003'])[1]//..//..//mat-icon | (//lib-text-line[normalize-space()='Plant:0003']//..//mat-icon)[1]")
    protected WebElement expand0003HierarchyProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='0001'])[1]//..//..//mat-icon | (//lib-text-line[normalize-space()='Plant:0001']//..//mat-icon)[1]")
    protected WebElement expand0001HierarchyProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='0004'])[1]//..//..//mat-icon | (//lib-text-line[normalize-space()='Plant:0004']//..//mat-icon)[1]")
    protected WebElement expand0004HierarchyProcessLog;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data']//..//..//mat-icon | (//lib-text-line[normalize-space()='Valuation Data']//..//mat-icon)[1]")
    protected WebElement expandValuationDataProcessLog;
    @FindBy(xpath = "//p[normalize-space()='Storage Data']//..//..//mat-icon | (//lib-text-line[normalize-space()='Storage Data']//..//mat-icon)[1]")
    protected WebElement expandStorageDataProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='Forecast Parameters'])[1]//..//..//mat-icon | (//lib-text-line[normalize-space()='Forecast Parameters']//..//mat-icon)[1]")
    protected WebElement expandForecastProcessLog;
    @FindBy(xpath = "(//p[normalize-space()='1'])[1] | //lib-text-line[contains (text(), 'Valuation Type')]")
    protected WebElement valueValuationDataProcessLog;
    @FindBy(xpath = "(//p[@class='base no-wrap ng-star-inserted'][normalize-space()='0001'])[1] | //lib-text-line[contains (text(), 'Storage Location')]")
    protected WebElement valueStorageDataProcessLog;
    @FindBy(xpath = "//lib-text-line[contains (text(), 'Forecast model')]")
    protected WebElement valueForecastProcessLog;
    @FindBy(xpath = "//p[normalize-space()='Plant:0002 -- Prospecta US Plant2'] | //p[contains (text(), 'Plant:0002')]")
    protected WebElement plant2HierarchyReviewer;
    @FindBy(xpath = "//p[normalize-space()='Plant:0003 -- Melbourne Plant3'] | //p[contains (text(), 'Plant:0003')]")
    protected WebElement plant3HierarchyReviewer;
    @FindBy(xpath = "//p[normalize-space()='Plant:0001 -- PLANT 0001'] | //p[contains (text(), 'Plant:0001')]")
    protected WebElement plant1HierarchyReviewer;
    @FindBy(xpath = "//p[normalize-space()='Plant:0003 -- Melbourne Plant3']//..//..//mat-icon[@fonticon='fa-trash-alt']")
    protected WebElement deletePlant3Hierarchy;
    @FindBy(xpath = "//p[normalize-space()='Plant:0002 -- Prospecta US Plant2']//..//..//mat-icon[@fonticon='fa-trash-alt'] | //p[normalize-space()='Plant:0002']//..//..//mat-icon[@fonticon='fa-trash-alt'] | //p[contains (text(), 'Plant:0002')]//..//..//mat-icon[@fonticon='fa-trash-alt']")
    protected WebElement deletePlant2Hierarchy;
    @FindBy(xpath = "//p[normalize-space()='Plant:0001 -- PLANT 0001']//..//..//mat-icon[@fonticon='fa-trash-alt']")
    protected WebElement deletePlant1Hierarchy;
    @FindBy(xpath = "(//span[normalize-space()='Confirm'])[1]")
    protected WebElement confirmDeletePopup;
    @FindBy(xpath = "//span[normalize-space()='COMPLETE']")
    protected WebElement statusComplete;
    @FindBy(xpath = "//p[contains(text(),'Plant Data in the Material Master')]")
    protected WebElement errorPlantData;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v3'])[1]")
    protected WebElement hierarchyV3Option;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v4'])[1]")
    protected WebElement hierarchyV4Option;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v5'])[1]")
    protected WebElement hierarchyV5Option;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v6'])[1]")
    protected WebElement hierarchyV6Option;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v8'])[1] | (//button[normalize-space()='Hierarchy_V8'])[1]")
    protected WebElement hierarchyV8Option;
    @FindBy(xpath = "(//button[normalize-space()='Hierarchy_v9'])[1] | (//button[normalize-space()='Hierarchy_V9'])[1]")
    protected WebElement hierarchyV9Option;
    @FindBy(xpath = "//p[normalize-space()='0004 -- PLANT 0004']//..//..//mat-icon[@class='mat-icon notranslate fa-plus mdo-icons-light mat-icon-no-color ng-star-inserted'][1] | //lib-text-line[normalize-space()='0004 -- PLANT 0004']/following::div[1]//button")
    protected WebElement enabledPlusIconPlant0004;
    @FindBy(xpath = "(//p[normalize-space()='0002 -- Prospecta US Plant2'])[1]//..//..//..//mat-icon | (//p[normalize-space()='0002 -- Prospecta US Plant'])[1]//..//..//..//mat-icon")
    protected WebElement editPlant0002;
    @FindBy(xpath = "(//p[normalize-space()='0001 -- PLANT 0001'])[1]//..//..//..//mat-icon")
    protected WebElement editPlant0001;
    @FindBy(xpath = "//p[contains (text(), 'Batch entry ')] | //p[contains (text(), 'Batch entry')]")
    protected WebElement batchEntryLabel;
    @FindBy(xpath = "(//p[normalize-space()='Availibility Check'])[1]//..//..//div//input | (//p[normalize-space()='Availibility Check'])[1]//..//..//..//div//input")
    protected WebElement availabilityField;
    @FindBy(xpath = "(//p[normalize-space()='Purchasing Org'])[1]//..//..//div//input | (//p[normalize-space()='Purchasing Org'])[1]//..//..//..//div//input")
    protected WebElement purchasingOrgField;
    @FindBy(xpath = "(//p[normalize-space()='0001 -- Storage Location 0001'])[1]//..//..//..//mat-icon")
    protected WebElement editStorageLocation;
    @FindBy(xpath = "(//p[normalize-space()='1 -- 1'])[1]//..//..//..//mat-icon")
    protected WebElement editValuationData;
    @FindBy(xpath = "//lib-text-line[.='Superior Functional Location ']/following-sibling::div//input | //lib-text-line[normalize-space()='Superior Functional Location']//..//..//div//input")
    protected WebElement supFunctionalLocation;
    @FindBy(xpath = "//lib-text-line[.='Superior Functional Location ']/following-sibling::div//mat-icon[@data-mat-icon-name='fa-plus'] | (//p[text()='Superior Functional Location']//..//..//..//div//mat-icon)[2]")
    protected WebElement SupClickPlusButton;
    @FindBy(xpath = "//div[@role='tablist']//p[contains(.,'Functional Location / Superior Functional Location 1')]")
    protected WebElement supFunctionalLocationChild;

    /*
     * Verify cross data set material to hers
     */
    @FindBy(xpath = "//button[normalize-space()='Cross Dataset Material to Hers']")
    protected WebElement crossDatasetMaterialToHersOption;
    @FindBy(xpath = "//p[normalize-space()='Old Material SAP Number']//..//..//..//div//input")
    protected WebElement oldMaterialSAPNumberInputField;
    @FindBy(xpath = "//p[contains(text(),'Field')]//..//..//..//div//input")
    protected WebElement fieldInputFieldInSalesTaxGrid;
    @FindBy(xpath = "(//p[contains(text(),'HERS Material')]/following::p[contains (text(),'Header')]//span)[1]")
    protected WebElement hersHeaderDataRecord1;
    @FindBy(xpath = "(//p[contains(text(),'HERS Material')]/following::p[contains (text(),'Header')]//span)[2]")
    protected WebElement hersHeaderDataRecord2;
    @FindBy(xpath = "(//p[contains(text(),'HERS Material')]/following::p[contains(text(),'Header Data')]//span)[1] | //p[contains(text(),'HERS Material')]/following::p[contains (text(),'Header')]//span[1]")
    protected WebElement hersHeaderDataRecord1Change;
    @FindBy(xpath = "(//p[contains(text(),'HERS Material')]/following::p[contains(text(),'Header Data')]//span)[2] | //p[contains(text(),'HERS Material')]/following::p[contains (text(),'Header')]//span[2]")
    protected WebElement hersHeaderDataRecord2inChange;
    @FindBy(xpath = "(//p[contains(text(),'HERS Material')]/following::p[contains (text(),'Header')]//span)[3]")
    protected WebElement hersHeaderDataRecord3;
    @FindBy(xpath = "(//p[normalize-space()='Manufacturer']//..//..//..//div//input)[2]")
    protected WebElement manufacturerInputField;
    @FindBy(xpath = "//p[normalize-space()='Scenario Id']//..//..//..//div//input")
    protected WebElement scenarioIdInputField;
    @FindBy(xpath = "//p[normalize-space()='Authorization group']//..//..//..//div//input")
    protected WebElement authorizationGroupInputField;
    @FindBy(xpath = "//lib-button[@icon='times']//mat-icon[@role='img']")
    protected WebElement closeIconOfTransactionScreen;
    @FindBy(xpath = "//p[normalize-space()='Purchase value key']//..//..//..//div//input | //p[normalize-space()='Purchase value key']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement purchaseKeyInputField;
    @FindBy(xpath = "//span[contains (text(), '1 -- 1')]")
    protected WebElement purchaseValue1;
    @FindBy(xpath = "//span[contains (text(), '2 -- 2')]")
    protected WebElement purchaseValue2;
    @FindBy(xpath = "//span[contains (text(), '3 -- 3')]")
    protected WebElement purchaseValue3;
    @FindBy(xpath = "//p[normalize-space()='HERS Material']")
    protected WebElement hersMaterialDataSet;
    @FindBy(xpath = "//table//tr[2]//td//lib-text-line[@class='mat-menu-trigger cursor']//p")
    protected WebElement secondRecord;

    /*
     * QAA-TC-520
     */
    @FindBy(xpath = "(//td[@role='cell'])[3]//p")
    protected WebElement firstRecordOfMyRequest;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-times mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement clearSearchMyRequests;
    @FindBy(xpath = "(//button[normalize-space()='Delegate'])[1]")
    protected WebElement delegateOption;
    @FindBy(xpath = "//input[@placeholder='Select user']")
    protected WebElement selectUserDropdown;
    @FindBy(xpath = "(//mat-option)[1]")
    protected WebElement firstOptionSelectUserDropdown;
    @FindBy(xpath = "//textarea")
    protected WebElement commentBox;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmButtonDelegatePopup;
    @FindBy(xpath = "(//span[normalize-space()='Cancel'])[1]")
    protected WebElement cancelButtonDelegatePopup;
    @FindBy(xpath = "(//div[contains(text(),'Tax Category ')]//..//..//..//..//..//..//tbody//tr//td[2])[3]//lib-button | (//div[contains(text(),'Tax Category ')]//..//..//..//..//..//..//tbody//tr//td[2])[2]//lib-button")
    protected WebElement thirdEllipsisIconOnHersGrid;
    @FindBy(xpath = "//p[normalize-space()='Status']//..//..//..//..//..//..//..//tr[2]//td[@class='mat-cell cdk-cell cdk-column-STATUS mat-column-STATUS ng-star-inserted']")
    protected WebElement statusOfRecordSecondRow;
    @FindBy(xpath = "//div//p[contains (text(),'0002')][1]/following::div[1]//button | (//p[normalize-space()='0002 -- Prospecta US Plant2'])[1]//..//..//..//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement Plant0002HierarchyEditEnabled;
    @FindBy(xpath = "//div//p[normalize-space()='0003 -- Melbourne Plant'][1]/following::div[1]//button | //div//p[contains (text(),'0003')][1]/following::div[1]//button | (//p[normalize-space()='0003 -- Melbourne Plant3'])[1]//..//..//..//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement Plant0003HierarchyEditEnabled;
    @FindBy(xpath = "(//p[normalize-space()='0004 -- PLANT 0004'])[1]//..//..//..//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement Plant0004HierarchyEditEnabled;
    @FindBy(xpath = "//div//p[contains (text(),'0001')][1]/following::div[1]//button | (//p[normalize-space()='0001 -- PLANT 0001'])[1]//..//..//..//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement Plant0001HierarchyEditEnabled;
    @FindBy(xpath = "//button[contains(text(),'MRP1 App Data')]")
    protected WebElement mrpDataUnderList;
    @FindBy(xpath = "//button[normalize-space()='Classification with class type']")
    protected WebElement DescriptionRuleFlow;
    @FindBy(xpath = "//p[normalize-space()='color']//..//..//..//div//input | //p[contains (text(), 'color')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement attColor;
    @FindBy(xpath = "//p[normalize-space()='Text']//..//..//div//input")
    protected WebElement attText;
    @FindBy(xpath = "//p[normalize-space()='LENGTH']//..//..//div//input")
    protected WebElement attLength;
    @FindBy(xpath = "//p[normalize-space()='TYPE']//..//..//..//div//input |  //p[contains (text(), 'TYPE')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement attType;
    @FindBy(xpath = "//p[normalize-space()='size']//..//..//..//div//input |  //p[contains (text(), 'size')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement attSize;
    @FindBy(xpath = "//p[normalize-space()='material']//..//..//..//div//input | //p[contains (text(), 'material')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement attMaterial;
    @FindBy(xpath = "//p[normalize-space()='MMtype']//..//..//div//input")
    protected WebElement attMMType;
    @FindBy(xpath = "(//p[normalize-space()='English']/../../..//textarea)")
    protected WebElement longDesc;
    @FindBy(xpath = "(//p[normalize-space()='English']/../../..//input)[2]")
    protected WebElement shortDesc;
    @FindBy(xpath = "//p[normalize-space()='Material Number Reference']//..//..//div//input | //p[.='Material Number Reference']/ancestor::div[position()=1]//input[@data-placeholder='Select Any One...']")
    protected WebElement materialNumRef;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Number Reference']/..//td)[2]")
    protected WebElement materialRefBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Number Reference']/..//td)[3]")
    protected WebElement materialRefAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Price']/..//td)[2] | (//tbody[@role='rowgroup']//tr//td[normalize-space()='Field Name 22 - Old name -Price']/..//td)[2]")
    protected WebElement priceBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Price']/..//td)[3] | (//tbody[@role='rowgroup']//tr//td[normalize-space()='Field Name 22 - Old name -Price']/..//td)[3]")
    protected WebElement priceAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Manufacturer Part Number']/..//td)[2]")
    protected WebElement manufacturePartNumBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Manufacturer Part Number']/..//td)[3]")
    protected WebElement manufacturePartNumAfter;
    @FindBy(xpath = "(//p[normalize-space()='English']/../../..//input)")
    protected WebElement shortDescWithoutErsa;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Length']/..//td)[2]")
    protected WebElement lengthBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Length']/..//td)[3]")
    protected WebElement lengthAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='color']/..//td)[2]")
    protected WebElement colorBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='color']/..//td)[3]")
    protected WebElement colorAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='material']/..//td)[2]")
    protected WebElement materialBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='material']/..//td)[3]")
    protected WebElement materialAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='size']/..//td)[2]")
    protected WebElement sizeBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='size']/..//td)[3]")
    protected WebElement sizeAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Text']/..//td)[2]")
    protected WebElement textBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Text']/..//td)[3]")
    protected WebElement textAfter;

    /*
     * Dropdown sync functionality
     */
    @FindBy(xpath = "//lib-button[@libhtmltooltip='Edit dataset']")
    protected WebElement editDatasetIcon;
    @FindBy(xpath = "//mat-card//lib-text-line[normalize-space()='ABC Indicator']")
    protected WebElement ABCIndicatorLabel;
    @FindBy(xpath = "//input[@placeholder='Search fields or structures'] | //input[@placeholder='Search fields']")
    protected WebElement searchFieldDataset;
    @FindBy(xpath = "//input[@placeholder='Search fields or structures']")
    protected WebElement searchFieldOrStructure;

    @FindBy(xpath = "//p[normalize-space()='Significant Material'] | //p[normalize-space()='Significant material']")
    protected WebElement significantMaterialLabel;
    @FindBy(xpath = "(//p[normalize-space()='Significant Material']//..//..//..//mat-icon)[2]")
    protected WebElement significantMaterialDeleteIcon;
    @FindBy(xpath = "//p[normalize-space()='Material - Medium Signifi ...']")
    protected WebElement mediumSignificantLabel;
    @FindBy(xpath = "(//p[normalize-space()='Material - Medium Signifi ...']//..//..//..//mat-icon)[2]")
    protected WebElement mediumSignificantDeleteIcon;
    @FindBy(xpath = "//p[normalize-space()='Material - Low Significan ...']")
    protected WebElement lowSignificantLabel;
    @FindBy(xpath = "(//p[normalize-space()='Material - Low Significan ...']//..//..//..//mat-icon)[2]")
    protected WebElement lowSignificantDeleteIcon;
    @FindBy(xpath = "//span[contains (text(), 'Yes')]")
    protected WebElement yesDeletePopup;
    @FindBy(xpath = "//h4[normalize-space()='Nothing to see here']")
    protected WebElement nothingToSeeHereMessage;
    @FindBy(xpath = "(//mat-card//lib-text-line[normalize-space()='ABC Indicator']//..//..//mat-icon)[1]")
    protected WebElement extractABCIndicatorIcon;
    @FindBy(xpath = "//h4[normalize-space()='Field properties']")
    protected WebElement fieldPropertiesLabel;
    @FindBy(xpath = "//span[normalize-space()='Edit value']")
    protected WebElement editValueButton;
    @FindBy(xpath = "//input[@id='dropdown_list_value_sidesheet_focus']")
    protected WebElement valueInputField;
    @FindBy(xpath = "//input[@placeholder='Code']")
    protected WebElement codeInputField;
    @FindBy(xpath = "(//h4[normalize-space()='List values']//..//..//..//mat-icon)[1]")
    protected WebElement closeEditPopup;
    @FindBy(xpath = "//span[normalize-space()='Discard']")
    protected WebElement discardButton;
    @FindBy(xpath = "//lib-button[@icon='ellipsis-h']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-minor']")
    protected WebElement actionIconDropdownSync;
    @FindBy(xpath = "//button[normalize-space()='Sync dropdown values now']")
    protected WebElement syncDropdownValuesNowOption;
    @FindBy(xpath = "//mat-icon[@libhtmltooltip ='Jobs']")
    protected WebElement jobsIcon;
    @FindBy(xpath = "(//p[contains(text(),'Extracting drop values for Material Master')]/following::span[contains(text(),'Completed')])[1]")
    protected WebElement completedStatusForDropdownSync;
    @FindBy(xpath = "//h4[normalize-space()='Jobs']//..//..//..//..//mat-icon")
    protected WebElement closeJobsIcon;

    /*
     * Delta sync
     */
    @FindBy(xpath = "//span[normalize-space()='Settings']")
    protected WebElement settingsProfile;
    @FindBy(xpath = "//p[normalize-space()='Organization']")
    protected WebElement organizationProfile;
    @FindBy(xpath = "//div[contains(text(),'Data management')]")
    protected WebElement dataManagementProfile;
    @FindBy(xpath = "//input[@placeholder='Search dataset']")
    protected WebElement searchProfile;
    @FindBy(xpath = "//tbody//td//p[text()=' Material Master     ']/ancestor::tr//td//mat-icon[@fonticon='fa-download']")
    protected WebElement importIconProfile;
    @FindBy(xpath = "//p[text()=' Material Master     ']//..//..//..//mat-icon[@fonticon='fa-upload']")
    protected WebElement exportIconProfile;
    @FindBy(xpath = "//span[normalize-space()='New export']")
    protected WebElement newExportProfile;
    @FindBy(xpath = "//button[normalize-space()='New template']")
    protected WebElement newTemplateExportProfile;
    @FindBy(xpath = "//input[@placeholder='Search field']")
    protected WebElement newTemplateSearchField;
    @FindBy(xpath = "//span[contains(text(),' Valuation Data')]//..//..//..//..//label | //span[contains(text(),' Valuation Da')]/ancestor::label")
    protected WebElement valuationDataOption;
    @FindBy(xpath = "(//button[@role='menuitem'][normalize-space()='Demo template'])[1]")
    protected WebElement demoTemplateExportOption;
    @FindBy(xpath = "//span[normalize-space()='Export']")
    protected WebElement exportButton;
    @FindBy(xpath = "(//mat-expansion-panel-header[contains (@id,'mat-expansion-panel-header')])[1]//span//mat-panel-title")
    protected WebElement firstRowExportTable;

    @FindBy(xpath = "//span[normalize-space()='New import']")
    protected WebElement newImportProfile;
    @FindBy(xpath = "//button[normalize-space()='Manage sync']")
    protected WebElement manageSyncOptionProfile;
    @FindBy(xpath = "//span[normalize-space()='Define scope']")
    protected WebElement defineScopeProfile;
    @FindBy(xpath = "//input[@placeholder='Type name here']")
    protected WebElement nameInputFieldProfile;
    @FindBy(xpath = "//span[normalize-space()='Next']")
    protected WebElement nextButtonProfile;
    @FindBy(xpath = "//div[@class='cursor ng-star-inserted']//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Plant']")
    protected WebElement plantFilterProfile;
    @FindBy(xpath = "//div[contains (text(),'Plant')]//..//mat-icon")
    protected WebElement plantSelectedProfile;
    @FindBy(xpath = "//mat-radio-button[@id='groupSync now']")
    protected WebElement syncNowRadioProfile;
    @FindBy(xpath = "//p[normalize-space()='Syncing details']//..//..//..//input[@type='text'] |//p[normalize-space()='Sync changes after']//..//..//..//input[@type='text']")
    protected WebElement inputSyncingDetailsProfile;
    @FindBy(xpath = "//span[@class='mat-calendar-body-cell-content mat-focus-indicator mat-calendar-body-today']")
    protected WebElement todayDateProfile;
    @FindBy(xpath = "//button[@aria-label='Previous month']//span[@class='mat-mdc-focus-indicator']")
    protected WebElement prevMonthIconProfile;
    @FindBy(xpath = "//span[normalize-space()='28']")
    protected WebElement date28Profile;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmButtonProfile;
    @FindBy(xpath = "//h4[normalize-space()='Manage sync']//..//..//..//..//..//input[@placeholder='Search']")
    protected WebElement searchManageSync;
    @FindBy(xpath = "//h4[normalize-space()='Manage sync']//ancestor::div[@class='root ng-star-inserted']//ul//lib-button//mat-icon")
    protected WebElement actionIconSync;
    @FindBy(xpath = "//h4[normalize-space()='Manage sync']//..//..//..//..//mat-icon")
    protected WebElement closeManageSyncProfile;
    @FindBy(xpath = "((//div[@class='f-row mdo-justify'])[2]//mat-expansion-panel-header//span)[1] | (//mat-expansion-panel-header[@id='mat-expansion-panel-header-0']//p)[1]")
    protected WebElement expandSyncProfile;
    @FindBy(xpath = "(//div[@class='display-heading']//p)[1]")
    protected WebElement expandExportedProfile;
    @FindBy(xpath = "//mat-expansion-panel[1]//span[ contains(text(),'Completed')]")
    protected WebElement completedStatusInTopJob;
    @FindBy(xpath = "(//mat-accordion[@class='mat-accordion']//tbody)[1]//tr[1]//td[4]//span")
    protected WebElement statusOfRecordProfile;
    @FindBy(xpath = "(//h4[normalize-space()='Import']/ancestor::div//lib-button//button//span//mat-icon)[1]")
    protected WebElement closeImportProfile;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-times mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement closeSettingsProfile;
    @FindBy(xpath = "//tbody/tr[1]/td[@class='mat-cell cdk-cell cdk-column-DATECREATED mat-column-DATECREATED ng-star-inserted']//p")
    protected WebElement createdDateFirstValue;
    @FindBy(xpath = "//tbody/tr[1]/td[@class='mat-cell cdk-cell cdk-column-DATEMODIFIED mat-column-DATEMODIFIED ng-star-inserted']//p")
    protected WebElement modifiedDateFirstValue;
    @FindBy(xpath = "//pros-avatar[@class='avatar ng-star-inserted']//p[@class='base no-wrap ng-star-inserted'][normalize-space()='dropdownsyn@yopmail.com'] | //pros-avatar[@class='avatar']//p[@class='base no-wrap ng-star-inserted'][normalize-space()='dropdownsyn@yopmail.com']")
    protected WebElement processLogTitleSyncProfile;
    @FindBy(xpath = "//div[normalize-space()='Material Master Delta Sync']")
    protected WebElement mmDeltaSyncInterface;
    @FindBy(xpath = "//p[normalize-space()='System name']//..//..//div")
    protected WebElement syncSystemName;
    @FindBy(xpath = "(//span[@class='mat-radio-label-content'])[2]")
    protected WebElement scheduleRadioProfile;
    @FindBy(xpath = "//span[normalize-space()='Hourly']")
    protected WebElement hourlyRepeatProfile;
    @FindBy(xpath = "//input[@type='number']")
    protected WebElement hourInputFieldProfile;
    @FindBy(xpath = "//span[normalize-space()='AFTER']")
    protected WebElement afterEndsOptionProfile;
    @FindBy(xpath = "//p[normalize-space()='Occurences']//..//..//..//input[@type='number']")
    protected WebElement occurenceOptionProfile;
    @FindBy(xpath = "(//p[normalize-space()='Plant'])[1]")
    protected WebElement plantFilterOptionProfile;
    @FindBy(xpath = "//input[@placeholder='Select operator']")
    protected WebElement operatorFilterProfile;
    @FindBy(xpath = "//span[normalize-space()='Equals'] | //span[normalize-space()='EQUALS']")
    protected WebElement equalOperatorOptionProfile;
    @FindBy(xpath = "//input[@placeholder='Select...']")
    protected WebElement selectPlantFilterProfile;
    @FindBy(xpath = "//span[normalize-space()='PLANT 0001'] | //span[normalize-space()='0001 -- PLANT 0001']")
    protected WebElement plant0001OptionProfile;
    @FindBy(xpath = "//button[normalize-space()='Summary - Transformation Rule']")
    protected WebElement summaryTransformationRule;
    @FindBy(xpath = "//h1[normalize-space()='My workspace']/ancestor::div//mat-icon[contains(@class,'plus-icon fa-plus')]")
    protected WebElement myWorkspacePlusIcon;
    @FindBy(xpath = "(//input[@data-placeholder='Search'])[last()]")
    protected WebElement myWorkspaceDashboardSearchBox;
    @FindBy(xpath = "//div[@class='empty-null-content ng-star-inserted']")
    protected WebElement empyMsgContainerInMyworkspace;
    @FindBy(xpath = "//span[normalize-space()='Dashboards']")
    protected WebElement dashboardTab;
    @FindBy(xpath = "//lib-text-line[@class='cursor']//p[@class='base no-wrap ng-star-inserted'][normalize-space()='New dashboard']")
    protected WebElement newDashboardButtonInMyWorkspace;
    @FindBy(xpath = "//div[@class='cdk-overlay-backdrop cdk-overlay-transparent-backdrop cdk-overlay-backdrop-showing']")
    protected WebElement overlayOnHomePage;
    @FindBy(xpath = "//div[@class='mat-menu-content ng-tns-c3043411536-8']")
    protected WebElement dashboardMatmenu;
    @FindBy(xpath = "//lib-input[@label='Name']//div//div/input")
    protected WebElement dashboardNameInput;
    @FindBy(xpath = "//span[normalize-space()='New widget']//..//..")
    protected WebElement newWidgetButton;
    @FindBy(xpath = "//lib-button[@libhtmltooltip='More actions']")
    protected WebElement dashboardMoreActionEllipsis;
    @FindBy(xpath = "//span[normalize-space()='Discard']")
    protected WebElement discardDashboard;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveDashboard;
    @FindBy(xpath = "//lib-button[@icon='share-alt']")
    protected WebElement shareDashboard;
    @FindBy(xpath = "//lib-button[@icon='pencil-alt']")
    protected WebElement editDahsboard;
    @FindBy(xpath = "//lib-button[@class='mat-menu-trigger ng-star-inserted']")
    protected WebElement dashboardMoreAction;
    @FindBy(xpath = "//button[normalize-space()='Remove from home page']")
    protected WebElement removeDashboardFromHomePage;
    @FindBy(xpath = "//div[@class='f-row dashboard-row']//lib-text-line[@type='leading']")
    protected WebElement dashboardName;
    @FindBy(xpath = "//button[text()='Copy']")
    protected WebElement copyRecordButton;
    @FindBy(xpath = "//div[@class='sticky-actions']")
    protected WebElement attributeAddNew;
    @FindBy(xpath = "//input[@placeholder='Code']")
    protected WebElement attCode;
    @FindBy(xpath = "//input[@placeholder='Value']")
    protected WebElement attValue;
    @FindBy(xpath = "//p[normalize-space()='Length']//..//..//..//div//input | //p[contains (text(), 'Length')]/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement attNewLength;
    @FindBy(xpath = "//div[@class='ng-star-inserted']//div[2]//div[1]//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement deleteAtt;
    @FindBy(xpath = "//lib-button[@class='delete-button ng-star-inserted']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-minor']")
    protected WebElement deleteButton;
    @FindBy(xpath = "//span[normalize-space()='Yes']")
    protected WebElement deleteYes;
    @FindBy(xpath = "(//mat-icon[contains(@class,'fa-external-link-alt')])[3]")
    protected WebElement viewClassLog;

    @FindBy(xpath = "//button[text()='Delete']")
    protected WebElement deleteBtnForCustomFilter;

    /**
     * Signup/Sign in page language translation
     */
    @FindBy(xpath = "//input[@id='mat-input-0'][@aria-expanded='false']")
    protected WebElement defaultLanguage;
    @FindBy(xpath = "//span[@class='field-dropdown-arrow']")
    protected WebElement fieldDropdownArrow;
    @FindBy(xpath = "//p[@class='xsmall strong ng-star-inserted']")
    protected WebElement userName;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement signupContinuebtn;
    @FindBy(xpath = "//p[@class='base no-wrap ng-star-inserted']")
    protected WebElement signupButton;
    @FindBy(xpath = "//h1[@class='mdo-block-section section-text']")
    protected WebElement dontHaveAccountLabel;
    @FindBy(xpath = "//mat-option[@class='mat-option mat-focus-indicator mdo-option ng-star-inserted'][contains(.,'French')]")
    protected WebElement frenchLanguageOption;
    @FindBy(xpath = "//mat-option[@class='mat-option mat-focus-indicator mdo-option ng-star-inserted'][contains(.,'English')]")
    protected WebElement englishLanguageOption;
    @FindBy(xpath = "//mat-error[@id='mat-error-0']")
    protected WebElement erroMessageText;

    /*
     * Data quality matrix
     */
    @FindBy(xpath = "//span[normalize-space()='Forms and rules'] | //span[normalize-space()='Formy i zasady']")
    protected WebElement formsAndRulesButton;
    @FindBy(xpath = "//span[normalize-space()='New form']")
    protected WebElement newForm;
    @FindBy(xpath = "//p[normalize-space()='Form name']/../../following-sibling::div//input")
    protected WebElement formName;
    @FindBy(xpath = "//p[normalize-space()='Data Quality Matrices']")
    protected WebElement dataQualityScoresOption;
    @FindBy(xpath = "//span[normalize-space()='New score']")
    protected WebElement newScoreButton;
    @FindBy(xpath = "//p[text()='Name']//..//..//..//input[@type='text']")
    protected WebElement nameInputField;
    @FindBy(xpath = "//p[text()='Business rule']//..//..//div//input")
    protected WebElement businessRuleInputField;
    @FindBy(xpath = "//div//p[contains(text(),'UDR : Order Unit Should not be same as Base Unit o')]//..//..//..//div//input")
    protected WebElement baseUnitOfMeasureInputFieldScore;
    @FindBy(xpath = "//lib-button[@icon='scale-balanced']")
    protected WebElement balanceIcon;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmBalance;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveScoreButton;
    @FindBy(xpath = "//h4[normalize-space()='Data quality scores']//..//..//..//input[@placeholder='Search'] | //h4[normalize-space()='Data Quality Matrices']//..//..//..//input[@placeholder='Search']")
    protected WebElement searchDataQualityField;
    @FindBy(xpath = "//div[@class='f-row ng-star-inserted']//lib-button[@type='plain']")
    protected WebElement elipssisIconScoreRecord;
    @FindBy(xpath = "//*[contains(@class,'menu-content')]")
    protected WebElement menuForElipssisIconOnHomePageRecord;
    @FindBy(xpath = "//button[normalize-space()='Delete']")
    protected WebElement deleteOption;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button cdk-focused cdk-program-focused'] | (//lib-button[@icon='times'])[3] | //h4[normalize-space()='View details']//..//..//..//..//mat-icon")
    protected WebElement viewDetailes;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button cdk-focused cdk-program-focused']/..//mat-icon[@role='img']")
    protected WebElement extractClassificationdataNextButton;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of rows']/..//td)[2]")
    protected WebElement numberOfRowsBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of rows']/..//td)[3]")
    protected WebElement numberOfRowsAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Types']/..//td)[2]")
    protected WebElement typesBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Types']/..//td)[3]")
    protected WebElement typesAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Certification/standard']/..//td)[2]")
    protected WebElement certificationBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Certification/standard']/..//td)[3]")
    protected WebElement certificationAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of decks']/..//td)[2]")
    protected WebElement numberOfDecksBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of decks']/..//td)[3]")
    protected WebElement numberOfDecksAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Hazard class']/..//td)[2]")
    protected WebElement hazardClassBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Hazard class']/..//td)[3]")
    protected WebElement hazardClassAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Dimensions']/..//td)[2]")
    protected WebElement dimensionBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Dimensions']/..//td)[3]")
    protected WebElement dimensionAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Bead material']/..//td)[2]")
    protected WebElement BeadMatBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Bead material']/..//td)[3]")
    protected WebElement BeadMatAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Frame material']/..//td)[2]")
    protected WebElement FrameMatBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Frame material']/..//td)[3]")
    protected WebElement FrameMatAfter;
    @FindBy(xpath = "//div[@class='mat-form-field-infix ng-tns-c2794762957-169']")
    protected WebElement classdropValue;
    @FindBy(xpath = "//input[@id='mat-input-64']")
    protected WebElement searchclass;
    @FindBy(xpath = "//button[contains(text(),' Classification with class type ')]")
    protected WebElement classficationWithClass;
    @FindBy(xpath = "//span[normalize-space()='ABACUS']")
    protected WebElement abacus;
    @FindBy(xpath = "//td[normalize-space()='WIDTH']/..//input[@placeholder='Type value'] | //p[normalize-space()='WIDTH']//..//..//input")
    protected WebElement attWidth;
    @FindBy(xpath = "//td[normalize-space()='TYPE']/..//input[@placeholder='Type value'] | //p[normalize-space()='TYPE']/following::div//input[1] | //p[normalize-space()='TYPES']/following::div//input[1]")
    protected WebElement attTypeVal;
    @FindBy(xpath = "//td[normalize-space()='OUTER DIAMETER']/..//input[@placeholder='Type value'] | //p[normalize-space()='OUTER DIAMETER']//..//..//input")
    protected WebElement attOuterdia;
    @FindBy(xpath = "//td[normalize-space()='DESIGNATION']/..//input[@placeholder='Type value'] | //p[normalize-space()='DESIGNATION']//..//..//input")
    protected WebElement attDesignation;
    @FindBy(xpath = "//td[normalize-space()='NO OF ROWS']/..//input[@placeholder='Type value'] | //p[normalize-space()='NO OF ROWS']//..//..//input")
    protected WebElement attNoOfRow;
    @FindBy(xpath = "//td[normalize-space()='BORE DIAMETER']//following::input[@placeholder='Type value'] | //p[normalize-space()='BORE DIAMETER']//..//..//input")
    protected WebElement attBoreDia;
    @FindBy(xpath = "//td[normalize-space()='Length']//following::input[@placeholder='Select value'] | //p[normalize-space()='Length']//following::div//input[1]")
    protected WebElement attrLength;
    @FindBy(xpath = "//td[normalize-space()='CERTIFICATION/STANDARD']/..//input[@placeholder='Select value']")
    protected WebElement attCertification;
    @FindBy(xpath = "//td[normalize-space()='NUMBER OF ROWS']/..//input[@placeholder='Type value']")
    protected WebElement attNoOfRows;
    @FindBy(xpath = "//td[normalize-space()='NUMBER OF DECKS']//following::input[@placeholder='Type value']")
    protected WebElement attNoOfDecks;
    @FindBy(xpath = "//td[normalize-space()='DIMENSIONS']/..//input[@placeholder='Select value']")
    protected WebElement attDimensions;
    @FindBy(xpath = "//td[normalize-space()='HAZARD CLASS']/..//input[@placeholder='Select value']")
    protected WebElement attHazardClass;
    @FindBy(xpath = "//td[normalize-space()='BEAD MATERIAL']/..//input[@placeholder='Select value']")
    protected WebElement attBeadMat;
    @FindBy(xpath = "//td[normalize-space()='FRAME MATERIAL']/..//input[@placeholder='Select value']")
    protected WebElement attFrameMat;
    @FindBy(xpath = "//td[normalize-space()='TYPES']/..//input[@placeholder='Select value']")
    protected WebElement attrType;

    @FindBy(xpath = "//td[contains (text(),' ADDITIONAL FEATURES ')]")
    protected WebElement additionalFeatureLabel;
    @FindBy(xpath = "//td[normalize-space()='ADDITIONAL FEATURES']//..//div//input")
    protected WebElement attAddFeatures;
    @FindBy(xpath = "(//span[@class='mat-option-text'])[1]")
    protected WebElement firstOptionForAdditionalFeature;
    @FindBy(xpath = "//p[normalize-space()='ABACUS']")
    protected WebElement abacusExten;
    @FindBy(xpath = "//*[text()='List values']/../../../lib-button")
    protected WebElement Closetab;
    @FindBy(xpath = "(//mat-icon[contains(@class,'fa-external-link-alt')])[2]")
    protected WebElement viewClassLogView;
    @FindBy(xpath = "(//input[@placeholder='Abbreviated Value'])")
    protected WebElement attAbr;
    @FindBy(xpath = "((//mat-icon[@role='img'][normalize-space()='angle-right'])[1])")
    protected WebElement languageExpand;
    @FindBy(xpath = "//input[@placeholder='New value']")
    protected WebElement languageText;
    @FindBy(xpath = "//div//p[contains(text(),'UDR : Order Unit Should not be same as Base Unit o')]//..//..//..//div//mat-icon")
    protected WebElement deleteOptionForBaseUnit;
    @FindBy(xpath = "//div//p[contains(text(),'UDR : Order Unit Should not be same as Base Unit o')]//..//..//..//div//input")
    protected WebElement baseUnitInputField;
    @FindBy(xpath = "(//div//p[contains(text(),'UDR : Order Unit Should not be same as Base Unit o')]//..//..//..//..//div/input)[1]")
    protected WebElement baseUnitInputField1;
    @FindBy(xpath = "//p[contains(text(),'UDR: MPN should be a part of the Material Descript')]//..//..//..//mat-icon")
    protected WebElement deleteOptionMPNShouldAPart;
    @FindBy(xpath = "//p[contains(text(),'UDR: MPN should be a part of the Material Descript')]//..//..//..//input")
    protected WebElement MPNShouldAPartInputField;
    @FindBy(xpath = "//p[contains(text(),'UDR : EAN Number can only be filled for Material T')]//..//..//..//input")
    protected WebElement EANNumberInputField;
    @FindBy(xpath = "//button[normalize-space()='Add collaborator']")
    protected WebElement addCollaboratorInDashboard;
    @FindBy(xpath = "//input[@formcontrolname='addCollaboratorCtrl']")
    protected WebElement searchUserInAddCollaborator;
    @FindBy(xpath = "//lib-checkbox[@theme='primary']")
    protected WebElement checkBoxForAddingCollaboratorInDashboard;
    @FindBy(xpath = "//lib-slide-toggle[@formcontrolname='isViewable']//mat-slide-toggle")
    protected WebElement canViewDashboard;
    @FindBy(xpath = "//lib-slide-toggle[@formcontrolname='isEditable']//mat-slide-toggle")
    protected WebElement canEditDashboard;
    @FindBy(xpath = "//lib-slide-toggle[@formcontrolname='isDeleteable']//mat-slide-toggle")
    protected WebElement canDeleteDashboard;
    @FindBy(xpath = "//div[@class='f-row']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement addCollaborator;
    @FindBy(xpath = "//lib-button[@icon='trash-alt']")
    protected WebElement deleteCollaborator;
    @FindBy(xpath = "//div[@class='f-row modal-footer space-between']//lib-button[@type='major']")
    protected WebElement confirmDeleteCollaborator;
    @FindBy(xpath = "//lib-button[@type='major']")
    protected WebElement confirmDeleteDashboard;
    @FindBy(xpath = "//p[normalize-space()='Brand']//..//..//div//input | //p[normalize-space()='Brand']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')] | //p[normalize-space()='BRAND']//..//..//div//input")
    protected WebElement classAttrBrand;
    @FindBy(xpath = "//p[normalize-space()='Model']//..//..//div//input | //p[normalize-space()='Model']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')] | //p[normalize-space()='MODEL']//..//..//div//input")
    protected WebElement classAttrModel;
    @FindBy(xpath = "(//lib-text-line[@type='small'])[2]//child::p")
    protected WebElement currentTaskOwnerProcessLog;
    @FindBy(xpath = "//lib-text-line[contains(text(),'Task reassignment')]")
    protected WebElement taskReassignmentMenu;
    @FindBy(xpath = "//lib-chip//span[contains (text(),'Claimed by')]")
    protected WebElement claimedByFilter;
    @FindBy(xpath = "//label[contains(.,'automate reviewer')]//span[@class='mat-checkbox-label']")
    protected WebElement claimedByFilterFirstOption;
    @FindBy(xpath = "//div[@class='filter-dropdown']")
    protected WebElement invisibleFrameToClose;
    @FindBy(xpath = "//p[normalize-space()='Clear']")
    protected WebElement clearClaimedByFilter;
    @FindBy(xpath = "//lib-chip//span[contains(text(),'Task created:')]")
    protected WebElement taskCreatedFilter;
    @FindBy(xpath = "(//lib-button[@icon='user-plus'])[1]")
    protected WebElement userPlusButtonFirstRecord;
    @FindBy(xpath = "(//mat-list-item//span//lib-text-line[@type='base'])[2]")
    protected WebElement taskReassignSearchFirstElement;
    @FindBy(xpath = "//mat-dialog-container[@role='dialog']")
    protected WebElement confirmationDialogBox;
    @FindBy(xpath = "(//p[normalize-space()='Short description']//..//..//..//input)[3]")
    protected WebElement shortDescriptionWithDescriptionEnabled;
    @FindBy(xpath = "//lib-button[@libtooltip='View description changes']//button//span//mat-icon")
    protected WebElement viewDescriptionChanges;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='English']/..//td)[2]")
    protected WebElement descriptionBeforeChange;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='English']/..//td)[3]")
    protected WebElement descriptionAfterChange;
    @FindBy(xpath = "(//span[@class='mat-calendar-body-cell-content mat-focus-indicator'][normalize-space()='10'])")
    protected WebElement taskCreatedEndDate10;
    @FindBy(xpath = "//div[contains(text(),'Start')]")
    protected WebElement startDate;
    @FindBy(xpath = "cdk-overlay-container default-theme")
    protected WebElement invisibleDivTaskCreatedTabClose;
    @FindBy(xpath = "//button[normalize-space()='Single Step']")
    protected WebElement singleStepFlow;
    @FindBy(xpath = "//button[normalize-space()='Data quality log']")
    protected WebElement dataQualityLogOption;
    @FindBy(xpath = "//h4[normalize-space()='Data quality log']//..//..//mat-icon")
    protected WebElement closeIconForDataQualityLog;
    @FindBy(xpath = "//span[normalize-space()='Run via:']")
    protected WebElement runViaFilter;
    @FindBy(xpath = "//span[contains(text(),'Data Quality For Automation')]")
    protected WebElement dataQualityForAutomationOption;
    @FindBy(xpath = "//div[@class='f-col data-listing']//lib-text-line[@type='base']//p")
    protected WebElement paginationDataQualityLogs;
    @FindBy(xpath = "//p[normalize-space()='International Article Number (EAN/UPC)1']//..//..//..//input")
    protected WebElement internationArticleInputField;
    @FindBy(xpath = "//button[contains(text(),'Header data')]")
    protected WebElement gotoHeaderData;
    @FindBy(xpath = "(//div[@class='f-col mdo-field mdo-disabled'])[1]")
    protected WebElement shortGermanDesc;
    @FindBy(xpath = "//span[@class='mat-slide-toggle-thumb']")
    protected WebElement thumbToggel;
    @FindBy(xpath = "(//span[@class='mat-slide-toggle-thumb'])[2]")
    protected WebElement RevthumbToggel;
    @FindBy(xpath = "(//*[@class='col col-half ng-star-inserted'])[9]")
    protected WebElement germanClick;
    @FindBy(xpath = "(//*[@class='col col-half ng-star-inserted'])[11]")
    protected WebElement spanishClick;
    @FindBy(xpath = "(//*[@class='col col-half ng-star-inserted'])[13]")
    protected WebElement swedishClick;
    @FindBy(xpath = "(//*[@class='col col-half ng-star-inserted'])[15]")
    protected WebElement polishClick;
    @FindBy(xpath = "//div//p[normalize-space()='Thirty']//..//..//..//div[6]//button")
    protected WebElement settingIconMultiLingual;
    @FindBy(xpath = "(//span[@class='mat-slide-toggle-thumb'])[2]")
    protected WebElement toggleApplyToAllLang;
    @FindBy(xpath = "//button[normalize-space()='Parallel Flow Rejection']")
    protected WebElement parallelFlowRejection;
    @FindBy(xpath = "//*[@id=\"secondaryContent\"]/pros-list-datatable/div/div[1]/lib-text-line/h4")
    protected WebElement materialMasterDefaultView;
    @FindBy(xpath = "//span[normalize-space()='SEND FOR CORRECTION']")
    protected WebElement getStatusSendForCorrection;
    @FindBy(xpath = "(//lib-button[@libtooltip='View characteristic changes']//mat-icon[@role='img'])")
    protected WebElement Attributeicon;

    /*
     * MDO rest
     */
    @FindBy(xpath = "//p[normalize-space()='MdoRest']//..//..//..//..//span")
    protected WebElement statusOfMDORest;
    @FindBy(xpath = "//p[normalize-space()='Validate Rule']//..//..//..//..//span")
    protected WebElement statusOfValidateRule;
    @FindBy(xpath = "//p[normalize-space()='Cross Module']//..//..//..//..//span")
    protected WebElement statusOfCrossModule;
    @FindBy(xpath = "(//p[normalize-space()='Integration']//..//..//..//..//span)[1]")
    protected WebElement statusOfIntegration;
    @FindBy(xpath = "//p[contains (text(),'records found.')]")
    protected WebElement foundRecordCount;
    @FindBy(xpath = "//table//tr[1]//td[7]")
    protected WebElement errorReasonSystemErrors;
    @FindBy(xpath = "//table//tr[1]//td[8]")
    protected WebElement createdDateSystemErrors;

    /*
     * Verify "Data quality score" in dashboards for module dataset
     */
    @FindBy(xpath = "//mat-icon[@fonticon='fa-search']//..//input")
    protected WebElement searchBoxForDashboard;
    @FindBy(xpath = "//p[text()=' DQ and CDE '] | (//p[contains (text(), 'DQ and CDE')])[1]")
    protected WebElement dqAndCDEOption;
    @FindBy(xpath = "//p[normalize-space()='Hierarchy - workflow'] | //p[contains (text(), 'Hierarchy - workflow')]")
    protected WebElement hierarchyoption;
    @FindBy(xpath = "//p[contains (text(), 'Table download in workflow')] | (//p[contains (text(), 'Table download in workflow')])[1]")
    protected WebElement tableDownloadInWorkflow;
    @FindBy(xpath = "//h5[normalize-space()='Plant']//..//..//..//h1")
    protected WebElement hierarchyoptionplantcount;
    @FindBy(xpath = "(//p[normalize-space()='Plant'])[2] | //p[normalize-space()='Plant']")
    protected WebElement HierarchyplantFilter;
    @FindBy(xpath = "//h5[normalize-space()='Plant']//..//..//..//h1")
    protected WebElement Hierarchyplantcount;
    @FindBy(xpath = "//p[normalize-space()='MRP type']")
    protected WebElement HierarchyMrfFilter;
    @FindBy(xpath = "(//input[@placeholder='Type to search'])[6] | //input[@placeholder='Type to search']")
    protected WebElement MRPAdvanceSearch;
    @FindBy(xpath = "//input[@placeholder='Type to search'] | //th[@id='5']//mat-icon")
    protected WebElement TableListSearch;
    @FindBy(xpath = "(//input[@placeholder='Type to search'])[5]")
    protected WebElement TableListSearchMRP;
    @FindBy(xpath = "(//p[normalize-space()='Automation number'])[1] | //p[normalize-space()='Automation number:'] | //p[normalize-space()='Automation number']")
    protected WebElement automationNumberFilter;
    @FindBy(xpath = "//div[@class='f-row mdo-chip-list']//input")
    protected WebElement inputAutomationNumberFilter;
    @FindBy(xpath = "(//p[normalize-space()='MRP type'])[3]")
    protected WebElement advanceFilterMRPtype;
    @FindBy(xpath = "//p[normalize-space()='ND'] | //p[normalize-space()='ND- No planning'] | (//p[contains(.,'No planning')])[1]")
    protected WebElement FilterMRPtype;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-filter mdo-icons-light mat-icon-no-color']")
    protected WebElement filterMoreDashboard;
    @FindBy(xpath = "//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Rule Category'] | //p[@class='base no-wrap ng-star-inserted'][normalize-space()='Rule category']")
    protected WebElement ruleCategoryFilterAdvance;
    @FindBy(xpath = "//span[text()=' TEXT '] | //span[normalize-space()='Text']")
    protected WebElement optionTEXTFilter;
    @FindBy(xpath = "//div[@class='f-row mdo-justify']//..//input[@placeholder='Type to search']")
    protected WebElement searchBoxRulteCategoryFilterAdvance;
    @FindBy(xpath = "//p[normalize-space()='Automation number']")
    protected WebElement automationNumberFilterMore;
    @FindBy(xpath = "//textarea")
    protected WebElement textareaAutomationNumberField;
    @FindBy(xpath = "//span[normalize-space()='Apply']")
    protected WebElement applyFilterDashboard;

    /*
     * Apply Filter Button
     */
    @FindBy(xpath = "//h5[normalize-space()='DQ category Score count']//..//..//..//h1 | //h5[normalize-space()='DQ category Score Sum']//..//..//..//h1")
    protected WebElement dqCategoryScoreCount;
    @FindBy(xpath = "//h5[normalize-space()='Rule Category']//..//..//..//h1")
    protected WebElement ruleCategoryCount;
    @FindBy(xpath = "//h5[normalize-space()='overall DQ Status Count']//..//..//..//h1")
    protected WebElement overallDQStatusCount;
    @FindBy(xpath = "//h5[normalize-space()='Compliant CDE Count']//..//..//..//h1")
    protected WebElement compliantCDECount;
    @FindBy(xpath = "//h5[normalize-space()='Non Complaint CDE Count']//..//..//..//h1")
    protected WebElement nonCompliantCDECount;
    @FindBy(xpath = "//h5[normalize-space()='Table DQ']//..//..//..//tbody//tr[1]//td[3]")
    protected WebElement automationNumberFromDQTable;
    @FindBy(xpath = "//pros-table-view[@class='ng-star-inserted']//th[@role='columnheader'][normalize-space()='Rule category']//..//..//..//tr[1]//td[2] | //pros-bar-chart[@class='ng-star-inserted']//h5[@class='headingbase ng-star-inserted'][normalize-space()='Rule Category']//..//..//..//tr[1]//td[2]")
    protected WebElement ruleCategoryTableViewFromTable;
    @FindBy(xpath = "//h5[normalize-space()='Table DQ']//..//..//..//tbody//tr[1]//td[9]")
    protected WebElement statusFromDQTable;
    @FindBy(xpath = "//lib-button[@icon='download']")
    protected WebElement importData;
    @FindBy(xpath = "//p[normalize-space(text())='Material Master']/ancestor::tr//*[@fonticon='fa-download']")
    protected WebElement importDataFromMaterialMasterInitialCutover;
    @FindBy(xpath = "//span[normalize-space()='New import']//..//..")
    protected WebElement newImport;
    @FindBy(xpath = "//button[normalize-space()='Upload from file']")
    protected WebElement uploadFromFile;
    @FindBy(xpath = "//span[normalize-space()='Upload']//..//..")
    protected WebElement upload;
    @FindBy(xpath = "//span[normalize-space()='Define mapping manually']")
    protected WebElement defineMappingManually;
    @FindBy(xpath = "//input[@placeholder='Select dataset hierarchy']")
    protected WebElement selectDatasetHierarchy;
    @FindBy(xpath = "//mat-option[@role='option']")
    protected WebElement selectDatasetHierarchyFromOption;
    @FindBy(xpath = "//lib-input[@label='User id']//div[@class='input-date-time f-row mdo-field-input']")
    protected WebElement userIdInMyProfile;
    @FindBy(xpath = "//lib-input[@formcontrolname='companyName']")
    protected WebElement orgnizationName;
    @FindBy(xpath = "//td[@class='mat-cell cdk-cell cdk-column-datasetId mat-column-datasetId ng-star-inserted']")
    protected WebElement allDatasetInsideDataManagement;
    @FindBy(xpath = "//mat-list-item[@class='mat-list-item mat-focus-indicator unmapped-list-item selected ng-star-inserted']")
    protected WebElement selectedHeaderCSV;
    @FindBy(xpath = "//lib-button//button//span[normalize-space(text())='Initialize upload']")
    protected WebElement initializeUpload;
    @FindBy(xpath = "//mat-sidenav[@class='mat-drawer mat-sidenav ng-tns-c3816625663-1 ng-trigger ng-trigger-transform mat-drawer-end mat-drawer-over ng-star-inserted mat-drawer-opened']//lib-button[2]//button[1]")
    protected WebElement initializeUploadEnabled;
    @FindBy(xpath = "//div[@class='right-section']//lib-button[@type='plain']")
    protected WebElement saveMapping;
    @FindBy(xpath = "//mat-accordion[@class='mat-accordion']")
    protected WebElement allInitialUploadLog;
    @FindBy(xpath = "//div[@class='root']//div[@class='f-row breadcrum-toolbar']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement closeImportLogsSideSheet;
    @FindBy(xpath = "//button[@class='mdo-filter-pill']//span[@class='filter-value'][normalize-space()='id']")
    protected WebElement idFilterPill;
    @FindBy(xpath = "//div[@class='date-time']")
    protected WebElement processLogDateTime;
    @FindBy(xpath = "//button[normalize-space()='InitialCutoverAutomationTest']")
    protected WebElement initialCutoverAutomationTestForm;
    @FindBy(xpath = "//p[normalize-space()='Storage Data']")
    protected WebElement storageDataOnSummaryPage;
    @FindBy(xpath = "//button[normalize-space()='Transformation Daxe']")
    protected WebElement daxeTransformationFlow;
    @FindBy(xpath = "//input[@id='mat-input-73']")
    protected WebElement descClass;
    @FindBy(xpath = "//span[normalize-space()='abrasive_ball']")
    protected WebElement abrasiveBallOption;
    @FindBy(xpath = "//p[normalize-space()='ABC Indicator']//..//..//..//div//input | //p[normalize-space()='ABC Indicator']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement AbcIndicatorField;
    @FindBy(xpath = "//mat-label[normalize-space()='Excess Weight Tolerance']/following-sibling::div//input")
    protected WebElement excessWgtTolField;
    @FindBy(xpath = "//p[normalize-space()='Stacking factor']//..//..//..//input")
    protected WebElement stackFact;
    @FindBy(xpath = "//p[normalize-space()='Planning Time Fence']//..//..//..//input")
    protected WebElement planingTimeFence;
    @FindBy(xpath = "//p[normalize-space()='Allowed packaging weight']//..//..//..//input")
    protected WebElement AllowPackInputsField;
    @FindBy(xpath = "//p[normalize-space()='Number of GR slips1']//..//..//..//input")
    protected WebElement numberOfGrSlip;
    @FindBy(xpath = "//p[normalize-space()='Number of sheets']//..//..//..//input")
    protected WebElement numberOfSheetsField;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of GR slips1']/..//td)[2]")
    protected WebElement numOfGRSlipBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of GR slips1']/..//td)[3]")
    protected WebElement numOfGRSlipAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='MRP Group']/..//td)[2]")
    protected WebElement mrpGroupBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='MRP Group']/..//td)[3]")
    protected WebElement mrpGroupAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Planning Time Fence']/..//td)[2]")
    protected WebElement planTimeFenceBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Planning Time Fence']/..//td)[3]")
    protected WebElement planTimeFenceAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='ABC Indicator']/..//td)[2]")
    protected WebElement abcIndicatorBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='ABC Indicator']/..//td)[3]")
    protected WebElement abcIndicatorAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Planning Cycle']/..//td)[2]")
    protected WebElement planCycleBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Planning Cycle']/..//td)[3]")
    protected WebElement planCycleAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Reorder Point']/..//td)[2]")
    protected WebElement reorderPointBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Reorder Point']/..//td)[3]")
    protected WebElement reorderPointAfter;
    @FindBy(xpath = "//p[normalize-space()='Purchase Text Grid']")
    protected WebElement purchaseGrdData;
    @FindBy(xpath = "(((//tbody[@role=\"rowgroup\"])[3]//tr)[2]//td)[5]")
    protected WebElement purchseTextDescription;
    @FindBy(xpath = "//p[normalize-space()='Source list']/following::div//input[1]")
    protected WebElement sourceListField;
    @FindBy(xpath = "//p[normalize-space()='X(Denominator)']//..//..//..//input")
    protected WebElement xDenomField;
    @FindBy(xpath = "//span[contains(text(),'01 -- one')]")
    protected WebElement sourceListChip1;
    @FindBy(xpath = "//span[contains(text(),'02 -- two')]")
    protected WebElement sourceListChip2;
    @FindBy(xpath = "//p[normalize-space()='QAH']")
    protected WebElement qahOption;

    /*
     * Invite Partner
     */
    @FindBy(xpath = "//span[contains(normalize-space(),'Settings')]//..")
    protected WebElement profileSettings;
    @FindBy(xpath = "//p[normalize-space()='Team']")
    protected WebElement teamTab;
    @FindBy(xpath = "//lib-chip[@label='Status:']//button[@class='mdo-filter-pill info']")
    protected WebElement inviteMemberStatusFilter;
    @FindBy(xpath = "//div[@class='teams has-no-selection']")
    protected WebElement teamsTab;
    @FindBy(xpath = "//lib-button//button//span[text()='Apply']//..")
    protected WebElement filterApplyButton;
    @FindBy(xpath = "//lib-filter-option//ancestor::label//child::span")
    protected WebElement allFilterButton;
    @FindBy(xpath = "//lib-chip[@label='Role:']//button[@class='mdo-filter-pill info'] | //lib-chip[@label='Role:']")
    protected WebElement inviteMemberRoleFilter;
    @FindBy(xpath = "//div[contains(text(),'Team members')]/following::lib-search[@placeholder='Search']//input")
    protected WebElement inviteMemberSearch;
    @FindBy(xpath = "//lib-search[@placeholder='Search']//..//mat-icon[2]")
    protected WebElement clearInviteMemberSearch;
    @FindBy(xpath = "//div[@class='f-col ng-star-inserted']//mat-icon[2]")
    protected WebElement clearingEmailField;
    @FindBy(xpath = "//*[text()='Invite']/..")
    protected WebElement inviteButton;
    @FindBy(xpath = "//input[@placeholder='Email address']")
    protected WebElement inviteEmailInput;
    @FindBy(xpath = "//div[@role='listbox']")
    protected WebElement rolesOption;
    @FindBy(xpath = "//lib-button[@icon='arrow-turn-down-left']")
    protected WebElement arrowDownIcon;
    @FindBy(xpath = "//lib-button[@type='major']//button")
    protected WebElement invitationButton;
    @FindBy(xpath = "//div[@class='mat-tab-label-content'][normalize-space()='Partners']")
    protected WebElement partnerButton;
    @FindBy(xpath = "(//input[@placeholder='Search for role...'])[1]")
    protected WebElement partnerRoleSearchBtn;
    @FindBy(xpath = "//span[@class='mat-checkbox-inner-container']")
    protected WebElement partnerRoleCheckBox;
    @FindBy(xpath = "(//input[@placeholder='Dataset'])[1]")
    protected WebElement partnerDatasetSearchBtn;
    @FindBy(xpath = "//input[@role='combobox']")
    protected WebElement searchBoxCombo;
    @FindBy(xpath = "//input[@placeholder='Search records']")
    protected WebElement partnerRecordSearch;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-user-friends']//..")
    protected WebElement bulkUserInviteIcon;
    @FindBy(xpath = "//input[@placeholder='Paste email addresses separated by comma or semicolon']")
    protected WebElement bulkInviteEmailInput;
    @FindBy(xpath = "(//input[@placeholder='Search for role...'])[2]")
    protected WebElement partnerBulkRoleSearchBtn;
    @FindBy(xpath = "(//input[@placeholder='Dataset'])[2]")
    protected WebElement partnerBulkDatasetSearchBtn;
    @FindBy(xpath = "//input[@placeholder='Record']")
    protected WebElement partnerBulkRecordSearch;
    @FindBy(xpath = "//div[@class='f-row breadcrum-head']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement threeDotIcon;
    @FindBy(xpath = "//button[text()='Download mass template']")
    protected WebElement downloadMassTemplate;
    @FindBy(xpath = "//button[text()='Upload mass template']")
    protected WebElement uploadMassTemplate;
    @FindBy(xpath = "//div[@class='invitations-datatable ng-star-inserted']")
    protected WebElement invitationDataTab;
    @FindBy(xpath = "//lib-banner//child::div[text()='Data upload from the file for the invite team has been initiated. Please check the team page for further action.']")
    protected WebElement uploadedBanner;
    @FindBy(xpath = "//div[@class='teams has-no-selection']//table//tbody")
    protected WebElement tableBody;
    @FindBy(xpath = "//lib-empty-state//lib-text-line[@type='base']")
    protected WebElement libEmptyStateBaseText;
    @FindBy(xpath = "//button[normalize-space()='Deactivate']")
    protected WebElement deactivateButton;
    @FindBy(xpath = "//*[normalize-space()='Invalid username or password.']")
    protected WebElement invalidUserErrorMsg;
    @FindBy(xpath = "(//mat-icon[@fonticon='fa-plus'])[3]//..")
    protected WebElement plusIcon;
    @FindBy(xpath = "//lib-chip-dropdown//input[@placeholder='Search'] | //lib-chip-list//input[@placeholder='Search']")
    protected WebElement libChipSearch;
    @FindBy(xpath = "(//div[@class='mdo-search-pill f-row']//mat-icon[@fonticon='fa-times'])[2]")
    protected WebElement libChipRemoveButton;
    @FindBy(xpath = "//mat-list-item//lib-text-line//*[text()='Reviewer']//..//..//mat-icon")
    protected WebElement libChipReviewerRemoveButton;
    @FindBy(xpath = "//lib-filter-option//span[normalize-space()='Reviewer']//..")
    protected WebElement libChipReviewerChip;
    @FindBy(xpath = "(//div[@class='mdo-search-pill f-row']//mat-icon[@fonticon='fa-times'])[1]")
    protected WebElement libSearchRemoveButton;
    @FindBy(xpath = "//lib-input[@label='Password']//input[@type='password']")
    protected WebElement passwordButton;
    @FindBy(xpath = "//button[text()=' Role ']")
    protected WebElement partnerRoleButton;
    @FindBy(xpath = "//lib-filter-dropdown//input[@placeholder='Search']")
    protected WebElement libFilterSearch;
    @FindBy(xpath = "(//*[@role='table' and @prosmultisort='']//tr)[2]//td[6]//div//div//lib-text-line")
    protected WebElement hiddenUiRoles;
    @FindBy(xpath = "//lib-filter-option//lib-checkbox//mat-checkbox//span")
    protected WebElement libFirstElementCheckBox;
    @FindBy(xpath = "//div[@class='cdk-overlay-container default-theme']//mat-icon[2]")
    protected WebElement libSearchRemoveButtonPartner;
    @FindBy(xpath = "//lib-filter-dropdown//lib-button//button")
    protected WebElement checkboxApplyButton;
    @FindBy(xpath = "//button[normalize-space()='Revoke invitation']")
    protected WebElement revokeButton;
    @FindBy(xpath = "//td[2]//button")
    protected WebElement ellipsisIconInviteUser;
    @FindBy(xpath = "//lib-banner[normalize-space()='Specified user status is not valid']")
    protected WebElement invalidUserRevoked;
    @FindBy(xpath = "//button[normalize-space()='Re-send invitation']")
    protected WebElement resendInvitation;
    @FindBy(xpath = "//button[text()=' Assign dataset record ']")
    protected WebElement assignDataSetRecord;
    @FindBy(xpath = "//pros-dataset-record-mapping//lib-text-line[normalize-space()='Dataset']//..//input")
    protected WebElement datasetInput;
    @FindBy(xpath = "//pros-dataset-record-mapping//lib-text-line[normalize-space()='Assign record']//..//input")
    protected WebElement recordInput;
    @FindBy(xpath = "//pros-dataset-record-mapping//lib-button[normalize-space()='Apply']")
    protected WebElement applyButtonPartner;
    @FindBy(xpath = "//div[@class='task-inbox']")
    protected WebElement taskInbox;
    @FindBy(xpath = "//pros-team-invite//lib-button[@icon='times']")
    protected WebElement teamInviteCrossIcon;
    @FindBy(xpath = "(//p[normalize-space()='Rule Category'])[1] | //p[normalize-space()='Rule Category:'] | //p[normalize-space()='Rule Category'] | //p[normalize-space()='Rule Category :'] | (//p[normalize-space()='Rule category'])[1]")
    protected WebElement ruleCategoryFilter;
    @FindBy(xpath = "//input[@placeholder='Type to search'] | //input[@placeholder='Please search here'] | //p[normalize-space()='Rule Category']//..//..//..//div//input")
    protected WebElement searchRuleCategoryFilter;
    @FindBy(xpath = "//button[normalize-space()='Completeness'] | //span[normalize-space()='Completeness']")
    protected WebElement completenessOption;
    @FindBy(xpath = "//button[normalize-space()='Validness'] | //span[normalize-space()='Validness']")
    protected WebElement validnessOption;
    @FindBy(xpath = "//button[normalize-space()='Timeliness'] | //span[normalize-space()='Timeliness']")
    protected WebElement timelinessOption;
    @FindBy(xpath = "//button[normalize-space()='Consistency'] | //span[normalize-space()='Timeliness']")
    protected WebElement consistencyOption;
    @FindBy(xpath = "//button[normalize-space()='Uniqueness'] | //span[normalize-space()='Timeliness']")
    protected WebElement uniquenessOption;
    @FindBy(xpath = "(//p[contains (text(),'Completeness')])[1] | //p[normalize-space()='Completeness'] | //p[normalize-space()='17052018001']")
    protected WebElement completenessFiltered;
    @FindBy(xpath = "//h5[normalize-space()='Table DQ']//..//..//..//tbody//tr[1]//td[7]")
    protected WebElement ruleCategoryValueFromTable;
    @FindBy(xpath = "//p[normalize-space()='Completeness']//..//..//..//..//mat-icon | //p[normalize-space()='17052018001']//..//..//..//..//mat-icon")
    protected WebElement clearCompletenessFiltered;
    @FindBy(xpath = "//button[normalize-space()='Accuracy'] | //span[normalize-space()='Accuracy']")
    protected WebElement accuracyOption;
    @FindBy(xpath = "(//p[contains (text(),'Accuracy')])[1] | //p[normalize-space()='Accuracy'] | //p[normalize-space()='17052018002']")
    protected WebElement accuracyFiltered;
    @FindBy(xpath = "//p[normalize-space()='Accuracy']//..//..//..//..//mat-icon | //p[normalize-space()='17052018002']//..//..//..//..//mat-icon")
    protected WebElement clearAccuracyFiltered;
    @FindBy(xpath = "//span[normalize-space()='Clear filter(s)']")
    protected WebElement clearFiltersButton;
    @FindBy(xpath = "(//p[normalize-space()='Business Rule Name'])[1] | //p[normalize-space()='Business Rule Name:'] | //p[normalize-space()='Business Rule Name'] | //p[normalize-space()='Business Rule Name :']")
    protected WebElement businessRuleNameFilter;
    @FindBy(xpath = "//p[normalize-space()='UDR: Reorder Point must be between 25 and 100'] | //mat-list//button[normalize-space()='UDR: Reorder Point must be between 25 and 100']")
    protected WebElement reorderPointUDROption;
    @FindBy(xpath = "//button[contains(text(),'UDR : EAN Number can only be filled for Material T')] | //p[contains(text(),'UDR : EAN Number can only be filled for Material T')]")
    protected WebElement eanNumberUDROption;
    @FindBy(xpath = "//button[contains(text(),'UDR : Order Unit Should not be same as Base Unit o')] | //p[contains(text(),'UDR : Order Unit Should not be same as Base Unit o')]")
    protected WebElement orderUnitUDROption;
    @FindBy(xpath = "//button[normalize-space()='Validation Material'] | //p[normalize-space()='Validation Material']")
    protected WebElement validationMaterialOption;
    @FindBy(xpath = "(//p[contains (text(),'UDR: Reorder Point must be between 25 and 100')])[1] | //p[normalize-space()='UDR: Reorder Point must be between 25 and 100'] | //p[normalize-space()='39484321812-UDR: Reorder Point must be between 25 and 100']")
    protected WebElement reorderPointUDRFiltered;
    @FindBy(xpath = "//tbody//tr[1]//td[8]")
    protected WebElement businessRuleNameValueFromTable;
    @FindBy(xpath = "//tbody//tr[1]//td[9]")
    protected WebElement businessRuleStatusValueFromTable;
    @FindBy(xpath = "//p[normalize-space()='UDR: Reorder Point must be between 25 and 100']//..//..//..//..//mat-icon | //p[normalize-space()='39484321812-UDR: Reorder Point must be between 25 and 100']//..//..//..//..//mat-icon")
    protected WebElement clearFilteredReorderPointUDROption;
    @FindBy(xpath = "//p[normalize-space()='Validation Material']//..//..//..//..//mat-icon | //p[normalize-space()='61450920418-Validation Material']//..//..//..//..//mat-icon")
    protected WebElement clearFilteredValidationMaterialOption;
    @FindBy(xpath = "//button[normalize-space()='Material group should not be missing'] | //span[normalize-space()='Material group should not be missing']")
    protected WebElement materialGroupShouldNotFilterOption;
    @FindBy(xpath = "(//p[contains (text(),'Material group should not be missing')])[1] | //p[normalize-space()='Material group should not be missing'] | //p[normalize-space()='43840215337-Material group should not be missing']")
    protected WebElement filteredMaterialGroupShouldNotOption;
    @FindBy(xpath = "(//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Defaults check'])[1]")
    protected WebElement defaultsCheckOption;
    @FindBy(xpath = "//h5[normalize-space()='Bar Rule category Count']")
    protected WebElement barRuleCategoryCount;
    @FindBy(xpath = "//h5[normalize-space()='Pie Rule Category Count']")
    protected WebElement pieRuleCategoryCount;
    @FindBy(xpath = "//h5[normalize-space()='Bar Rule Category Sum']")
    protected WebElement barRuleCategorySum;
    @FindBy(xpath = "//h5[normalize-space()='Pie Rule Categpry Sum']")
    protected WebElement pieRuleCategorySum;
    @FindBy(xpath = "//h5[normalize-space()='Bar Rule Category Average']")
    protected WebElement barRuleCategoryAverage;
    @FindBy(xpath = "//h5[normalize-space()='Pie Rule category Average']")
    protected WebElement pieRuleCategoryAverage;

    /*
     * DIW tabs
     */
    @FindBy(xpath = "//input[@placeholder='Search']")
    protected WebElement searchBoxDIW;
    @FindBy(xpath = "//lib-text-line[@type='base']//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Automation DIW Dashboard Schema']")
    protected WebElement automationDIWDashboardSchemaOption;
    @FindBy(xpath = "//div[contains(text(),'Automation DIW Dashboard Schema')]")
    protected WebElement automationDIWDashboardSchemaLabel;
    @FindBy(xpath = "(//button[@class='mdo-filter-pill selected'])[1]")
    protected WebElement errorsCount;
    @FindBy(xpath = "//lib-chip[@label='Success']//button")
    protected WebElement successCount;
    @FindBy(xpath = "//lib-chip[@label='Corrections']//button")
    protected WebElement correctionCount;
    @FindBy(xpath = "//lib-chip[@label='Expired']//button")
    protected WebElement expiredCount;
    @FindBy(xpath = "//lib-chip[@label='Skipped']//button")
    protected WebElement skippedCount;
    @FindBy(xpath = "(//p[normalize-space()='Header data']//..//..//p)[2]")
    protected WebElement headerDataCount;
    @FindBy(xpath = "(//p[normalize-space()='Plant Data']//..//..//p)[2]")
    protected WebElement plantDataCount;
    @FindBy(xpath = "//tbody/tr[1]/td[4]")
    protected WebElement firstRowObjectNumberValuesDIW;
    @FindBy(xpath = "//p[normalize-space()='DIW Dashboards']")
    protected WebElement diwDashboardsOption;
    @FindBy(xpath = "//p[contains(text(),'Count Timespent reports Stepwise Time taken timeba')]")
    protected WebElement countTimeSpentDashboardsOption;
    @FindBy(xpath = "//h5[normalize-space()='Within']")
    protected WebElement withinChart;
    @FindBy(xpath = "//h5[normalize-space()='Exceed']")
    protected WebElement exceedChart;
    @FindBy(xpath = "//h5[normalize-space()='Within']//..//..//mat-icon")
    protected WebElement actionIconWithinChart;
    @FindBy(xpath = "//h5[normalize-space()='Exceed']//..//..//mat-icon")
    protected WebElement actionIconExceedChart;
    @FindBy(xpath = "//button[normalize-space()='Switch period view']")
    protected WebElement switchPeriodViewOption;
    @FindBy(xpath = "//button[normalize-space()='View as...']")
    protected WebElement viewAsOption;
    @FindBy(xpath = "//span[contains (text(),'Day')]")
    protected WebElement dayPeriod;
    @FindBy(xpath = "//span[contains (text(),'Week')]")
    protected WebElement weekPeriod;
    @FindBy(xpath = "//span[contains (text(),'Month')]")
    protected WebElement monthPeriod;
    @FindBy(xpath = "//span[contains (text(),'Quarter')]")
    protected WebElement quarterPeriod;
    @FindBy(xpath = "//span[contains (text(),'Year')]")
    protected WebElement yearPeriod;
    @FindBy(xpath = "//h5[normalize-space()='All Rules']//..//..//..//h1")
    protected WebElement allRuleCount;
    @FindBy(xpath = "//h5[normalize-space()='Validation Material']//..//..//..//h1")
    protected WebElement validationMaterialCount;
    @FindBy(xpath = "//h5[normalize-space()='UDR EAN']//..//..//..//h1")
    protected WebElement udrEANCount;
    @FindBy(xpath = "//h5[normalize-space()='Material Group Should not be Missing']//..//..//..//h1")
    protected WebElement materialGroupShouldNotCount;
    @FindBy(xpath = "//h5[normalize-space()='UDR Reorder Point']//..//..//..//h1")
    protected WebElement reorderPointUDRCount;
    @FindBy(xpath = "//h5[normalize-space()='Order Unit']//..//..//..//h1")
    protected WebElement orderUnitCount;
    @FindBy(xpath = "//lib-chip[@class='mat-menu-trigger mat-tooltip-trigger mdo-filter-matchip']//div[@class='f-row']")
    protected WebElement diwStatusFilter;
    @FindBy(xpath = "//button[normalize-space()='Errors'] | //button[normalize-space()='ERROR']")
    protected WebElement errorsOption;
    @FindBy(xpath = "//button[normalize-space()='Success'] | //button[normalize-space()='SUCCESS']")
    protected WebElement successOption;
    @FindBy(xpath = "//button[normalize-space()='Corrections']")
    protected WebElement correctionOption;
    @FindBy(xpath = "//button[normalize-space()='Expired']")
    protected WebElement expiredOption;
    @FindBy(xpath = "//p[normalize-space()='Errors']")
    protected WebElement errorsFiltered;
    @FindBy(xpath = "//p[normalize-space()='Success']")
    protected WebElement successFiltered;
    @FindBy(xpath = "//p[normalize-space()='Corrections']")
    protected WebElement correctionFiltered;
    @FindBy(xpath = "//h5[normalize-space()='All Rules']//..//..//..//..//p")
    protected WebElement fixNowAllRule;
    @FindBy(xpath = "//h5[normalize-space()='Validation Material']//..//..//..//..//p")
    protected WebElement fixNowValidationMaterial;
    @FindBy(xpath = "//h5[normalize-space()='UDR EAN']//..//..//..//..//p")
    protected WebElement fixNowUDR_EAN;
    @FindBy(xpath = "//h5[normalize-space()='Material Group Should not be Missing']//..//..//..//..//p")
    protected WebElement fixNowMaterialGroupShouldNot;
    @FindBy(xpath = "//h5[normalize-space()='UDR Reorder Point']//..//..//..//..//p")
    protected WebElement fixNowUDRReorderPoint;
    @FindBy(xpath = "//h5[normalize-space()='Order Unit']//..//..//..//..//p")
    protected WebElement fixNowOrderUnit;
    @FindBy(xpath = "//div[normalize-space()='Languages']")
    protected WebElement language;
    @FindBy(xpath = "//button//span[normalize-space()='Download language file']")
    protected WebElement downloadLanguage;
    @FindBy(xpath = "//input[@placeholder='Select'] | //input[@placeholder='search']")
    protected WebElement languageSearch;
    @FindBy(xpath = "(//span[@class='mat-checkbox-label'])[1]")
    protected WebElement metadata;
    @FindBy(xpath = "(//span[@class='mat-checkbox-label'])[2]")
    protected WebElement forms;
    @FindBy(xpath = "(//span[@class='mat-checkbox-label'])[3]")
    protected WebElement businessRules;
    @FindBy(xpath = "(//span[@class='mat-checkbox-label'])[4]")
    protected WebElement flows;
    @FindBy(xpath = "//span[normalize-space()='Download']")
    protected WebElement download;
    @FindBy(xpath = "//lib-text-line[@class='link ng-star-inserted']//p[@class='base no-wrap ng-star-inserted']")
    protected WebElement clickHere;
    @FindBy(xpath = "//p[contains(text(),'Click here')]")
    protected WebElement clickHereJob;
    @FindBy(xpath = "(//p[@class='small no-wrap ng-star-inserted'])[1]")
    protected WebElement clickHereDownload;
    @FindBy(xpath = "//button//span[normalize-space()='Upload language file']")
    protected WebElement uploadLanguage;
    @FindBy(xpath = "//lib-button[@icon='times']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement closeIconJob;
    @FindBy(xpath = "(//lib-text-line[contains(text(),'Header Data')])[1]")
    protected WebElement headerDataDataset;
    @FindBy(xpath = "//input[@placeholder='Search fields'] | //input[@placeholder='Pola wyszukiwania']")
    protected WebElement searchFields;
    @FindBy(xpath = "//lib-text-line[contains(text(),'Wskaźnik ABC')]")
    protected WebElement abcIndicator;
    @FindBy(xpath = "//p[normalize-space()='My profile']")
    protected WebElement myProfile;
    @FindBy(xpath = "//lib-button[@icon='times']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement closeSettingsProfile1;
    @FindBy(xpath = "//p[normalize-space()='Formularze'] | //p[normalize-space()='Forms'] ")
    protected WebElement formsList;
    @FindBy(xpath = "//p[normalize-space()='Business rules'] | //p[normalize-space()='Zasady biznesowe']")
    protected WebElement businessRulesList;
    @FindBy(xpath = "//input[@placeholder='Search'] | //input[@placeholder='Wyszukaj']")
    protected WebElement formsSearch;
    @FindBy(xpath = "//p[contains(text(),'Inicjator główny materiału')]")
    protected WebElement myForm;
    @FindBy(xpath = "(//p[contains(text(),'Dane nagłówka')])[2]")
    protected WebElement formHeader;
    @FindBy(xpath = "//p[contains(text(),'Podstawowe dane 1')]")
    protected WebElement formBasicData;
    @FindBy(xpath = "//div[@class='f-row breadcrumb-toolbar']/lib-button[@type='plain']/button[1]")
    protected WebElement formCloseIcon;
    @FindBy(xpath = "//p[contains(text(),'Rodzaj materiału to ERSA')]")
    protected WebElement translatedBusinessRule;
    @FindBy(xpath = "//lib-button[@icon='times']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement closingFormListWindow;
    @FindBy(xpath = "//span[normalize-space()='Przepływ']")
    protected WebElement FlowsTranslated;
    @FindBy(xpath = "//input[@placeholder='Przepływy wyszukiwania']")
    protected WebElement FlowSearch;
    @FindBy(xpath = "(//input[@placeholder='Wyszukaj'])[2]")
    protected WebElement SearchFlow;
    @FindBy(xpath = "//button[contains(text(),'Sekwencyjna kontrola jakości')]")
    protected WebElement translatedFlow;
    @FindBy(xpath = "//span[contains(text(),'Nowy rekord')]")
    protected WebElement newRecordPolish;

    /*
     * Defaults checks with DQ fields Dashboard
     */
    @FindBy(xpath = "//p[normalize-space()='Defaults checks with DQ fields.']")
    protected WebElement defaultCheckWithDQFieldsOption;
    @FindBy(xpath = "//h5[normalize-space()='Bar Rule category count tabular']")
    protected WebElement barRuleCategoryCountTabularLabel;
    @FindBy(xpath = "(//th[@role='columnheader'][normalize-space()='Rule Category'])[1]//..//..//..//td[1] | (//th[@role='columnheader'][normalize-space()='Rule category'])[1]//..//..//..//td[1]")
    protected WebElement ruleCategoryNameTable;
    @FindBy(xpath = "(//h5[text()='Bar Rule category count tabular']/following::th[@role='columnheader'][normalize-space()='Rule Category'])[1]//..//..//..//td[2]")
    protected WebElement valueOfTable;
    @FindBy(xpath = "//h5[normalize-space()='count rule category completeness']")
    protected WebElement countRuleCategoryCompletenessLabel;
    @FindBy(xpath = "//h5[normalize-space()='count rule category completeness']//..//..//..//h1")
    protected WebElement valueOfCountRuleCategoryCompleteness;
    @FindBy(xpath = "//h5[normalize-space()='Table DQ']")
    protected WebElement tableDQLabel;
    @FindBy(xpath = "//h5[normalize-space()='Table workflow']")
    protected WebElement tableWorkFlow;
    @FindBy(xpath = "(//p[normalize-space()='User created'])[2] | //p[normalize-space()='User created']")
    protected WebElement userCreatedFilterTableWorkFlow;
    @FindBy(xpath = "//h5[normalize-space()='Table workflow']//..//..//..//tr[1]//td[2]")
    protected WebElement userCreatedTableWorkFlow;
    @FindBy(xpath = "//h5[normalize-space()='Table workflow']/following::mat-icon[1]")
    protected WebElement actionIconTableWorkflow;
    @FindBy(xpath = "//h5[normalize-space()='Process log Table']")
    protected WebElement processLogTabel;
    @FindBy(xpath = "//h5[normalize-space()='Table DQ']//..//..//..//tr[1]//td[8]")
    protected WebElement ruleCategoryFromTableDQ;
    @FindBy(xpath = "//h5[normalize-space()='Table workflow']//..//..//..//tr[1]//td[5]")
    protected WebElement ruleCategoryFromTableWorkflow;
    @FindBy(xpath = "//h5[normalize-space()='Table DQ']//..//..//..//lib-text-line//p")
    protected WebElement paginationTableDQ;
    @FindBy(xpath = "//h5[normalize-space()='Table workflow']//..//..//..//div[@class='paginator-container f-row list-pagination']//..//p")
    protected WebElement paginationTableWorkflow;

    /*
     * Pie Rule Category Count
     */
    @FindBy(xpath = "//h5[normalize-space()='Pie rule category count tabular']")
    protected WebElement pieRuleCategoryCountTabularLabel;
    @FindBy(xpath = "(//th[@role='columnheader'][normalize-space()='Rule Category'])[2]//..//..//..//td[1] | (//th[@role='columnheader'][normalize-space()='Rule category'])[2]//..//..//..//td[1]")
    protected WebElement ruleCategoryFromTablePieRuleCategory;
    @FindBy(xpath = "(//th[@role='columnheader'][normalize-space()='Value'])[2]//..//..//..//td[2]")
    protected WebElement valueFromTablePieRuleCategory;
    @FindBy(xpath = "(//h5[contains(text(),'BR rule and BR status')])[1]")
    protected WebElement BRRuleAndBRStatusLabel;
    @FindBy(xpath = "//h5[normalize-space()='BR rule and BR status tabular']")
    protected WebElement BRRuleAndBRStatusTabularLabel;
    @FindBy(xpath = "(//h5[normalize-space()='BR rule and BR status tabular'])[1]//..//..//..//tr[1]//td[1]")
    protected WebElement businessRuleStatusFromBRTable;
    @FindBy(xpath = "//th[normalize-space()='Business Rule Name']//..//..//..//tr[1]//td[2] | //th[normalize-space()='Business rule name']//..//..//..//tr[1]//td[2]")
    protected WebElement businessRuleNameFromBRTable;
    @FindBy(xpath = "//th[normalize-space()='Value']//..//..//..//tr[1]//td[3] | //th[normalize-space()='Count']//..//..//..//tr[1]//td[3]")
    protected WebElement countFromBRTable;
    @FindBy(xpath = "//h5[normalize-space()='Timeseries bar']")
    protected WebElement timeseriesBarLabel;
    @FindBy(xpath = "//h5[normalize-space()='Timeseries tabular view']")
    protected WebElement timeseriesTabularViewLabel;

    @FindBy(xpath = "(//th[@role='columnheader'][normalize-space()='Rule Category'])[3]//..//..//..//td[1]")
    protected WebElement ruleCategoryTimeSeriesTabularView;
    @FindBy(xpath = "//h5[normalize-space()='Timeseries line']")
    protected WebElement timeseriesLineLabel;
    @FindBy(xpath = "//div[@class='f-row left-section-header']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement plusIconForUploadNewFile;
    @FindBy(xpath = "//p[normalize-space()='Short description']//..//..//input")
    protected WebElement shortDescTextInput;
    @FindBy(xpath = "//p[normalize-space()='Long description']//..//..//textarea")
    protected WebElement longDescTextArea;
    @FindBy(xpath = "(//mat-accordion)[2]//mat-expansion-panel")
    protected WebElement processLogMatExpansion;

    /*
     * QAA-448 Dashboards page
     */
    @FindBy(xpath = "//h4[normalize-space()='Dashboards']//..//..//..//button")
    protected WebElement plusIconDashboard;
    @FindBy(xpath = "//button[normalize-space()='Create new']")
    protected WebElement createNewOptionDashboards;
    @FindBy(xpath = "//p[contains (text(), 'Name')]//..//..//..//input")
    protected WebElement inputFieldDashboardName;
    @FindBy(xpath = "//span[normalize-space()='New widget']")
    protected WebElement newWidgetButtonDashboards;
    @FindBy(xpath = "//div[normalize-space()='Filter']")
    protected WebElement filterOptionWidgetDashboards;
    @FindBy(xpath = "//div[normalize-space()='Metric']")
    protected WebElement metricOptionWidgetDashboards;
    @FindBy(xpath = "//div[normalize-space()='Table list']")
    protected WebElement tableListOptionWidgetDashboards;
    @FindBy(xpath = "//div[normalize-space()='Stacked bar chart']")
    protected WebElement stackedBarOptionWidgetDashboards;
    @FindBy(xpath = "//div[normalize-space()='Bar/pie chart']")
    protected WebElement barPieChartOptionWidgetDashboards;
    @FindBy(xpath = "//div[normalize-space()='Stacked bar chart']")
    protected WebElement stackedBarChartOptionWidgetDashboards;
    @FindBy(xpath = "//span[contains (text(), 'Filter')]")
    protected WebElement unknownCreatedFilter;
    @FindBy(xpath = "//lib-button[@libhtmltooltip='Edit']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button'] | //span[contains (text(),'settings')]")
    protected WebElement editCreatedWidget;
    @FindBy(xpath = "//p[contains (text(), 'Widget name')]//..//..//..//input")
    protected WebElement inputFieldWidgetName;
    @FindBy(xpath = "//p[contains (text(), 'Dataset type')]//..//..//input")
    protected WebElement inputFieldDatasetType;
    @FindBy(xpath = "//span[contains (text(), 'User information')]")
    protected WebElement userInformationOption;
    @FindBy(xpath = "//p[contains (text(), 'Data set')]//..//..//input | //p[normalize-space()='Dataset']//..//..//input")
    protected WebElement inputFieldDataset;
    @FindBy(xpath = "//div[contains (text(), 'Login information')]")
    protected WebElement loginInformationOption;
    @FindBy(xpath = "//input[@placeholder=' Select value...']")
    protected WebElement inputFieldForField;
    @FindBy(xpath = "//span[contains (text(),' Is multiselect')]//..//..//label")
    protected WebElement isMultiselectCheckbox;
    @FindBy(xpath = "//span[normalize-space()='Ascending']")
    protected WebElement inputFieldSortBy;
    @FindBy(xpath = "//span[contains (text(),' Apply distinct')]//..//..//label")
    protected WebElement applyDistinctCheckbox;
    @FindBy(xpath = "//span[contains (text(), 'Ignore global filters')]")
    protected WebElement ignoreGlobalFilterToggle;
    @FindBy(xpath = "//span[contains (text(),' Ignore global filters')]//..//..//label")
    protected WebElement ignoreGlobalFilterCheckbox;
    @FindBy(xpath = "//span[normalize-space()='Add']")
    protected WebElement addButtonForDefaultFilter;
    @FindBy(xpath = "(//p[normalize-space()='Field'])[2]//..//..//input")
    protected WebElement inputField2DefaultFilter;
    @FindBy(xpath = "(//p[normalize-space()='Field'])[1]//..//..//input")
    protected WebElement inputField1DefaultFilter;
    @FindBy(xpath = "//mat-label[normalize-space()='Operator']//..//input")
    protected WebElement inputFieldOperator;
    @FindBy(xpath = "//span[contains (text(), 'Full Name')]")
    protected WebElement fullNameOption;
    @FindBy(xpath = "//span[normalize-space()='Equal']")
    protected WebElement equalOperatorOption;
    @FindBy(xpath = "//span[normalize-space()='Not Equal'] | //span[normalize-space()='NOT EQUAL']")
    protected WebElement notEqualOperatorOption;
    @FindBy(xpath = "//p[normalize-space()='Value']//..//..//..//input")
    protected WebElement inputFieldValueDefaultFilter;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveButtonDashboards;
    @FindBy(xpath = "//p[normalize-space()='Aggregration operator']/following::input[1]")
    protected WebElement inputFieldAggregration;
    @FindBy(xpath = "//span[contains (text(), 'Count')]")
    protected WebElement countOption;
    @FindBy(xpath = "//lib-text-line[.='Group(s) with']/following-sibling::div//input")
    protected WebElement inputFieldGroupsWith;
    @FindBy(xpath = "//span[contains (text(), 'Role')]")
    protected WebElement roleOption;
    @FindBy(xpath = "//span[contains (text(),'Show total count')]//..//span//input")
    protected WebElement showTotalCountCheckbox;
    @FindBy(xpath = "//tbody/tr[1]")
    protected WebElement firstRecordStackedBarWidget;
    @FindBy(xpath = "//th[normalize-space()='browser']")
    protected WebElement browserColumnStackedBar;
    @FindBy(xpath = "//th[normalize-space()='Role']")
    protected WebElement roleColumnStackedBar;
    @FindBy(xpath = "//th[normalize-space()='Count']")
    protected WebElement countColumnStackedBar;
    @FindBy(xpath = "//h1")
    protected WebElement metricCount;
    @FindBy(xpath = "//p[normalize-space()='Choose columns']//..//..//input | //p[normalize-space()='Columns']//..//..//input")
    protected WebElement inputFieldChooseColumn;
    @FindBy(xpath = "//span[contains (text(),' Overall DQ Score')]")
    protected WebElement overAllDQScoreOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Full Name')]")
    protected WebElement fullNameOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'User Id')]")
    protected WebElement userIDOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Role')]")
    protected WebElement roleOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Browser')]")
    protected WebElement browserOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Status')]")
    protected WebElement statusOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Email')]")
    protected WebElement emailOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Login Time')]")
    protected WebElement loginTimeOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'First Name')]")
    protected WebElement firstNameOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Last Name')]")
    protected WebElement lastNameOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Time Zone')]")
    protected WebElement timeZoneOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Login Type')]")
    protected WebElement loginTypeOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Logout Type')]")
    protected WebElement logoutTypeOptionChoose;
    @FindBy(xpath = "//span[contains (text(),'Organization Name')]")
    protected WebElement orgNameOptionChoose;
    @FindBy(xpath = "//p[normalize-space()='Default record size']//..//..//..//input | //p[normalize-space()='Default page size']//..//..//..//input")
    protected WebElement inputFieldDefaultRecordSize;
    @FindBy(xpath = "(//p[normalize-space()='Column format']//..//..//input)[2]")
    protected WebElement inputFieldColumnFormat;
    @FindBy(xpath = "//span[normalize-space()='Code & text']")
    protected WebElement codeAndETxtOptionColumn;
    @FindBy(xpath = "//p[normalize-space()='Data Quality Matrix']//..//..//input | //p[normalize-space()='Data Quality Matrix']/ancestor::div//input[@formcontrolname='dqMatrixId']")
    protected WebElement inputFieldDataQualityMatrix;
    @FindBy(xpath = "//span[contains (text(), 'Enable datalabels')]//..//span//input")
    protected WebElement enableDataLabelsCheckbox;
    @FindBy(xpath = "//span[contains (text(), 'Show legend')]//..//span//input")
    protected WebElement showLegendCheckbox;
    @FindBy(xpath = "//p[normalize-space()='Max dataset number']//..//..//..//div//input | //p[normalize-space()='Max dataset number']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement inputFieldMaxDatasetNumber;
    @FindBy(xpath = "//button[normalize-space()='Data download (.csv)'] | //div[normalize-space()='Data download (.csv)']")
    protected WebElement dataDownloadCSvOption;
    @FindBy(xpath = "//button[normalize-space()='Data download (.xlsx)']")
    protected WebElement dataDownloadXLSXOption;
    @FindBy(xpath = "//p[normalize-space()='Add myself']")
    protected WebElement addMyselfLabel;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmButtonTableWidget;
    @FindBy(xpath = "//*[text()='Close']//..//..//..//span[contains (text(),'Downloading')]")
    protected WebElement downloadingLabelToast;
    @FindBy(xpath = "//div[contains (text(),' Overall DQ Score ')]")
    protected WebElement overAllDQScoreFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Full Name')]")
    protected WebElement fullNameFilterTable;
    @FindBy(xpath = "//div[contains (text(),' User name')]")
    protected WebElement userNameFilterTable;
    @FindBy(xpath = "//div[contains (text(),' User name')]//following::input[@data-placeholder='Type to search'][1]")
    protected WebElement userNameFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' User Id')]//following::input[@data-placeholder='Type to search'][2]")
    protected WebElement userIdFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' First Name')]//following::input[@data-placeholder='Type to search'][6]")
    protected WebElement firstNameFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Last name')]//following::input[@data-placeholder='Type to search'][7]")
    protected WebElement lastNameFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Role')]//following::input[@data-placeholder='Type to search'][3]")
    protected WebElement roleFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Log Out Type')]//following::input[@data-placeholder='Type to search'][10]")
    protected WebElement logOutFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Login Type')]//following::input[@data-placeholder='Type to search'][9]")
    protected WebElement logInFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Organisation Name')]//following::input[@data-placeholder='Type to search'][11]")
    protected WebElement orgNameFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Browser')]//following::input[@data-placeholder='Type to search'][4]")
    protected WebElement browserFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Time Zone')]//following::input[@data-placeholder='Type to search'][8]")
    protected WebElement timeZoneFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Status')]//following::input[@data-placeholder='Type to search'][12]")
    protected WebElement statusFilterSearch;
    @FindBy(xpath = "//div[contains (text(),' Email')]//following::input[@data-placeholder='Type to search'][5]")
    protected WebElement emailFilterSearch;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='nikhil.prospect@yopmail.com'] | //span[contains(text(),'nikhil.prospect')] |//span[contains(text(),'Automate Ini')]")
    protected WebElement userNameFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='nikhil.prospect@yopmail.com'] | //span[contains(text(),'nikhil.prospect')]")
    protected WebElement userIdFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='qam_reviewer@yopmail.com'] | //span[contains(text(),'nikhil.prospect')]")
    protected WebElement firstNameFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='qam_reviewer@yopmail.com'] | //span[contains(text(),'nikhil.prospect')]")
    protected WebElement lastNameFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Initiator']")
    protected WebElement roleFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Auto Logout']")
    protected WebElement logOutFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Auto Login']")
    protected WebElement logInFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='AutoQa']")
    protected WebElement orgNameFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Chrome']")
    protected WebElement browserFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Asia/Calcutta']")
    protected WebElement timeZoneFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='ACTIVE']")
    protected WebElement statusFilterOp;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='nikhil.prospect@yopmail.com']")
    protected WebElement emailFilterOp;
    @FindBy(xpath = "//div[contains (text(),' User Id')]")
    protected WebElement userIdFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Role')]")
    protected WebElement roleFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Browser')]")
    protected WebElement browserFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Status')]")
    protected WebElement statusFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Email')]")
    protected WebElement emailFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Login Time')]")
    protected WebElement loginTimeFilterTable;
    @FindBy(xpath = "//div[contains (text(),' First Name')]")
    protected WebElement firstNameFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Last name')]")
    protected WebElement lastNameFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Time Zone')]")
    protected WebElement timeZoneFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Login Type')]")
    protected WebElement loginTypeFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Log Out Type')]")
    protected WebElement logoutTypeFilterTable;
    @FindBy(xpath = "//div[contains (text(),' Organisation Name')]")
    protected WebElement orgNameFilterTable;
    @FindBy(xpath = "//div[@class='f-row mdo-pagination']//lib-text-line")
    protected WebElement paginationTableWidget;
    @FindBy(xpath = "//label[@for='mat-slide-toggle-1-input']//span[@class='mat-slide-toggle-bar']")
    protected WebElement agingRangeToggleButton;
    @FindBy(xpath = "//p[normalize-space()='Aggregration operator']//..//..//input")
    protected WebElement inputFieldAggregrationOperator;
    @FindBy(xpath = "//input[@data-placeholder='Search filters']")
    protected WebElement searchBoxFilterSection;
    @FindBy(xpath = "//lib-search[@class='lib-search']//input")
    protected WebElement formSearch;
    @FindBy(xpath = "//span[normalize-space()='Dependency rule']")
    protected WebElement dependencyRule;
    @FindBy(xpath = "//div[normalize-space()='Header_header']")
    protected WebElement headerDependencyRule;
    @FindBy(xpath = "//div[normalize-space()='DependencyRuleTest']")
    protected WebElement rule_1_Dependency;
    @FindBy(xpath = "(//lib-button-group//lib-button[@icon='ellipsis-h']//button//span//mat-icon[@role = 'img'])[2]")
    protected WebElement eliplseIconOnDependencyRulePage;
    @FindBy(xpath = "//button[normalize-space()='Save rules to file']")
    protected WebElement saveRuleToFile;
    @FindBy(xpath = "//lib-banner[2]")
    protected WebElement libBannerForSaveRuleToFile;
    @FindBy(xpath = "//p[normalize-space()='Rule 1']//..//..//..//lib-button")
    protected WebElement ellipsisIconForRule;
    @FindBy(xpath = "//p[normalize-space()='DependencyRuleTest']//..//..//..//lib-button")
    protected WebElement ellipsisIconForNewRule;
    @FindBy(xpath = "(//lib-button[@icon='times']//button//mat-icon)[3]")
    protected WebElement closeIconForDependencyRuleSideSheet;
    @FindBy(xpath = "(//lib-button[@icon='times']//button//mat-icon)[2]")
    protected WebElement closeEditFormSideSheet;
    @FindBy(xpath = "(//lib-button[@icon='times']//button//mat-icon)[1]")
    protected WebElement closeFormSideSheet;
    @FindBy(xpath = "//p[contains(text(),'Dependency Download process completed for Header_header dependency for Material Master dataset.')]")
    protected WebElement downloadDependencyCompletedText;
    @FindBy(xpath = "(//p[contains(text(),'Dependency Download process completed for Header_header dependency for Material Master dataset.')]//..//..//..//..//..//span[contains(text(),'Completed')])[1]")
    protected WebElement completedStatusForDownloadDependency;
    @FindBy(xpath = "//p[contains(text(),'Dependency Download process completed for Header_header dependency for Material Master dataset.')]//..//..//div//p[contains(text(),'Click here')]")
    protected WebElement downloadDependencyFromJob;
    @FindBy(xpath = "//p[contains(text(), 'Dependency upload process failed to complete for DependencyRuleTest dependency for Material Master dataset.')]")
    protected WebElement failedUploadDependencyJobMessage;
    @FindBy(xpath = "//p[contains(text(), 'Dependency upload process failed to complete for DependencyRuleTest dependency for Material Master dataset.')]//..//..//div//p[contains(text(), 'Click here')]")
    protected WebElement failedUploadedDependencyFileDownload;
    @FindBy(xpath = "//p[contains(text(),'Dependency upload process completed for DependencyRuleTest dependency for Material Master dataset.')]")
    protected WebElement successDependencyUploadMessage;
    @FindBy(xpath = "//mat-icon[normalize-space()='add']")
    protected WebElement addDependencyRule;
    @FindBy(xpath = "//button[normalize-space()='New rule']")
    protected WebElement addNewDependencyRule;
    @FindBy(xpath = "//button[normalize-space()='Rename']")
    protected WebElement renameDependencyRule;
    @FindBy(xpath = "//button[normalize-space()='Remove']")
    protected WebElement removeDependencyRule;
    @FindBy(xpath = "//lib-input[@class='lib-input-rename ng-star-inserted']//input")
    protected WebElement renameInputTag;
    @FindBy(xpath = "//button[normalize-space()='Download template']")
    protected WebElement downloadDependencyTemplate;
    @FindBy(xpath = "//p[normalize-space() ='Source']//..//..//div//input | //p[normalize-space()='Source']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement sourceInputInDependency;
    @FindBy(xpath = "//p[normalize-space() ='Target']//..//..//div//input | //p[normalize-space()='Target']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement targetInputInDependency;
    @FindBy(xpath = "(//button[normalize-space()='Save'])[2]")
    protected WebElement saveDependencyRule;
    @FindBy(xpath = "//button[normalize-space()='Load rules from file']")
    protected WebElement uploadDependencyFromFile;
    @FindBy(xpath = "//div[@class='mdo-notice f-row mdo-notice-info']")
    protected WebElement noDatafoundBannerInDependency;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Plant']")
    protected WebElement plantTargetField;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Purchasing Org']")
    protected WebElement purchagingOrgTargetField;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Number of sheets']")
    protected WebElement numberOfSheetTargetField;
    @FindBy(xpath = "//lib-section[@text='Forms']//..//button[contains(text(),'Dependency form')]")
    protected WebElement newRecorddependencyForm;
    @FindBy(xpath = "//p[normalize-space()='Number of sheets']")
    protected WebElement numberOfSheetLabel;
    @FindBy(xpath = "//lib-button[@class='mat-menu-trigger no-toggle-hierarchy-actions ng-star-inserted']//mat-icon[@role='img']")
    protected WebElement openAllPlantMatMenu;
    @FindBy(xpath = "//p[normalize-space()='Purchasing Org']//..//..//div//lib-button")
    protected WebElement purchasingOrgDropdownIcon;
    @FindBy(xpath = "//div[@class='dropdown-search-wrapper']//div[@class='mdo-search-pill f-row']//input")
    protected WebElement plantSearchInput;
    @FindBy(xpath = "//p[normalize-space()='Number of sheets']//..//..//..//..//..//..//..//..")
    protected WebElement numberOfSheetMainDiv;
    @FindBy(xpath = "(//h5[normalize-space()='Complaint CDEs']//..//..//..//canvas)[1]")
    protected WebElement canvasCompliantCDE;
    @FindBy(xpath = "//pros-bar-chart[@class='ng-star-inserted']//h5[@class='headingbase ng-star-inserted'][normalize-space()='Rule Category']//..//..//..//mat-icon")
    protected WebElement actionIconRuleCategoryBar;
    @FindBy(xpath = "//span[@class='mat-slide-toggle-bar']")
    protected WebElement toggleTableView;
    @FindBy(xpath = "//div[normalize-space()='Data download (.csv)']")
    protected WebElement barChartDataDownload;
    @FindBy(xpath = "(//h5[normalize-space()='Within']//..//..//..//th[normalize-space()='Stepwise Time Taken']//..//..//..//tr[1]//td[1])[1]")
    protected WebElement firstRowValueWithinTable;
    @FindBy(xpath = "(//h5[normalize-space()='Exceed']//..//..//..//th[normalize-space()='Stepwise Time Taken']//..//..//..//tr[1]//td[1])[1]")
    protected WebElement firstRowValueExceedTable;
    @FindBy(xpath = "//pros-bar-chart[@class='ng-star-inserted']//h5[@class='headingbase ng-star-inserted'][normalize-space()='Rule Category']//..//..//..//..//tr[1]//td[2]")
    protected WebElement ruleCategoryCountBar;
    @FindBy(xpath = "//th[normalize-space()='Compliant CDEs']//..//..//..//tr[1]//td[3]")
    protected WebElement complaintCDECountTable;
    @FindBy(xpath = "(//h5[normalize-space()='Compliant CDEs']//..//..//mat-icon)[2]")
    protected WebElement actionIconCompliantCDEBar;
    @FindBy(xpath = "//h5[normalize-space()='Compliant CDEs']//..//..//..//th[normalize-space()='Compliant CDEs']//..//..//..//tr[1]//td[3]")
    protected WebElement complaintCDECountBar;
    @FindBy(xpath = "//th[normalize-space()='Business rule name']//..//..//..//tr[1]//td[3] | //th[normalize-space()='Business Rule Name']//..//..//..//tr[1]//td[3]")
    protected WebElement brStatusBrNameCountTable;
    @FindBy(xpath = "(//h5[normalize-space()='BR Status and BR Name']//..//..//mat-icon)[2]")
    protected WebElement actionIconBrStatusBar;
    @FindBy(xpath = "//h5[normalize-space()='BR Status and BR Name']//..//..//..//tr[1]//td[3]")
    protected WebElement brStatusBrNameCountBar;
    @FindBy(xpath = "//h5[normalize-space()='Pie Chart Tabular View Rule Categroy']//..//..//..//..//..//tr[1]//td[2]")
    protected WebElement pieChartCountTable;
    @FindBy(xpath = "//h5[normalize-space()='Pi Chart Rule Category']//..//..//..//mat-icon")
    protected WebElement actionIconPieChartBar;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Bar chart']/following-sibling::lib-button//button//mat-icon")
    protected WebElement actionIconbarChartBar;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Time series']/following-sibling::lib-button//button//mat-icon")
    protected WebElement actionIconTimeSeriesChartBar;
    @FindBy(xpath = "//h5[text()='Table list']//..//..//mat-icon")
    protected WebElement actionIconTableList;
    @FindBy(xpath = "//h5[text()='Table list']//..//..//mat-icon")
    protected WebElement downloadExcelTableList;
    @FindBy(xpath = "//h5[normalize-space()='Bar chart']//..//..//..//td[2]")
    protected WebElement plantBarChartCount;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Stacked bar chart']/following-sibling::lib-button//button//mat-icon")
    protected WebElement actionIconStackedBarChart;
    @FindBy(xpath = "//th[normalize-space()='Plant']//..//..//..//tr[1]//td[1]")
    protected WebElement tdplant001;
    @FindBy(xpath = "//th[normalize-space()='Plant']//..//..//..//tr[1]//td[2]")
    protected WebElement industrySectorMechanical;
    @FindBy(xpath = "//th[normalize-space()='Plant']//..//..//..//tr[1]//td[1]")
    protected WebElement NDBarPlant;
    @FindBy(xpath = "//th[normalize-space()='Plant']//..//..//..//tr[1]//td[2]")
    protected WebElement NDBarPlantValue;
    @FindBy(xpath = "//th[normalize-space()='Plant']//..//..//..//tr[1]//td[3]")
    protected WebElement stackedChartvalue;
    @FindBy(xpath = "//h5[normalize-space()='Pi Chart Rule Category']//..//..//..//..//tr[1]//td[2]")
    protected WebElement pieChartCountBar;

    /*
     * Session TimeOut
     */
    @FindBy(xpath = "//p[normalize-space()='Organization']//../..")
    protected WebElement organizationButton;

    /*
     * Dashboards Add collaborator
     */
    @FindBy(xpath = "//p[contains (text(),'User Info')]")
    protected WebElement userInfoDashboard;
    @FindBy(xpath = "//div[@class='f-row dashboard-row']//..//mat-icon[@fonticon='fa-pencil-alt']")
    protected WebElement editPencilIcon;
    @FindBy(xpath = "//lib-button[@libhtmltooltip='More actions']//mat-icon[@role='img']")
    protected WebElement actionIconDashboard;
    @FindBy(xpath = "//button[normalize-space()='Add collaborator']")
    protected WebElement addCollaboratorOption;
    @FindBy(xpath = "(//h4[normalize-space()='Collaborators']//..//..//..//..//..//input[@type='text'])[1]")
    protected WebElement searchFieldCollaborator;
    @FindBy(xpath = "//pros-collaborator[1]//mat-list[1]//mat-list-item[1]//div//p")
    protected WebElement firstValueCollaborator;
    @FindBy(xpath = "//p[normalize-space()='Add collaborators']")
    protected WebElement addCollaboratorsLabel;
    @FindBy(xpath = "//p[normalize-space()='Permissions']")
    protected WebElement permissionsLabel;
    @FindBy(xpath = "//p[normalize-space()='Add collaborators']//..//..//div//input[@placeholder='Search users , roles']")
    protected WebElement searchFieldUserRole;
    @FindBy(xpath = "//span[contains (text(),' Apra Yadav')]")
    protected WebElement apraYadavOption;
    @FindBy(xpath = "//span[@class='chip-content'][text()='Apra Yadav']")
    protected WebElement pillApraYadav;
    @FindBy(xpath = "//span[contains(text(),'Can view')]")
    protected WebElement canViewPermission;
    @FindBy(xpath = "//span[contains(text(),'Can edit')]")
    protected WebElement canEditPermission;
    @FindBy(xpath = "//span[normalize-space()='Add']")
    protected WebElement addButtonCollaborator;
    @FindBy(xpath = "//p[normalize-space()='Apra Yadav']")
    protected WebElement apraYadavTable;
    @FindBy(xpath = "//p[normalize-space()='Apra Yadav']//..//..//..//mat-icon[@fonticon='fa-trash-alt']")
    protected WebElement deleteIconApraYadav;
    @FindBy(xpath = "//p[@class='base ng-star-inserted']//..//..//..//..//span[normalize-space()='Yes']")
    protected WebElement yesConfirmPopup;
    @FindBy(xpath = "//span[@class='mat-simple-snack-bar-content']")
    protected WebElement successMessageForDeleteCollaborator;
    @FindBy(xpath = "//span[@class='mdo-label mdo-label-error']")
    protected WebElement inactiveButton;
    @FindBy(xpath = "//span[@class='mdo-label mdo-label-success']")
    protected WebElement activeButton;
    @FindBy(xpath = "//lib-chip//button//span[contains(text(),'001')] | //p[normalize-space()='Lab/Office']//..//..//..//div//input | //p[normalize-space()='Lab/Office']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement libChipValue001;
    @FindBy(xpath = "//div[@class='cdk-overlay-container default-theme']")
    protected WebElement cdkLayout;
    @FindBy(xpath = "//button[normalize-space()='NotificationRule Emails']")
    protected WebElement NotificationRuleEmail;
    @FindBy(xpath = "(//p[normalize-space()='Reference record']/../..//input)[2]")
    protected WebElement Referencerecord;
    @FindBy(xpath = "//lib-button[@class='mat-menu-trigger no-toggle-hierarchy-actions ng-star-inserted']//mat-icon[@role='img']")
    protected WebElement TaxHierarchy;
    @FindBy(xpath = "(//mat-icon [@class='mat-icon notranslate fa-plus mdo-icons-light mat-icon-no-color ng-star-inserted'])[4]")
    protected WebElement Addsalestext;
    @FindBy(xpath = "//p[normalize-space()='Tax Email']//following::input")
    protected WebElement Taxemail;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-external-link-alt mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement ExpandReferencerecord;
    @FindBy(xpath = "(//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin'])[5]")
    protected WebElement SelectRecord;
    @FindBy(xpath = "//ng-component[@class='ng-star-inserted']//span[@class='mat-button-wrapper'][normalize-space()='Save']")
    protected WebElement Save;
    @FindBy(xpath = "(//input [@class='mat-input-element mat-form-field-autofill-control ng-untouched ng-pristine ng-valid cdk-text-field-autofill-monitored ng-star-inserted'])[1]")
    protected WebElement Name;
    @FindBy(xpath = "(//input [@class='mat-input-element mat-form-field-autofill-control ng-untouched ng-pristine ng-valid cdk-text-field-autofill-monitored ng-star-inserted'])[5]")
    protected WebElement City;
    @FindBy(xpath = "(//input [@class='mat-input-element mat-form-field-autofill-control ng-untouched ng-pristine ng-valid cdk-text-field-autofill-monitored ng-star-inserted'])[7]")
    protected WebElement Postalcode;
    @FindBy(xpath = "//span[normalize-space()='Add record']")
    protected WebElement AddressMaintainenceAddrecord;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Category']/..//input")
    protected WebElement AddreessMaintainenceCategory;
    @FindBy(xpath = "//div[@role='listbox']//mat-option//span[contains(text(),'Sandbox')]")
    protected WebElement sandboxOptionForCategory;
    @FindBy(xpath = "//lib-input//mat-label//p[text()='Email']//..//..//..//input")
    protected WebElement AddressMaintaineneceEmail;
    @FindBy(xpath = "//div[@class='mdo-constrained-right']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement AddressGridSaving;
    @FindBy(xpath = "//div[@role='listbox']")
    protected WebElement dropdownBox;
    @FindBy(xpath = "//td[@role='cell']//lib-button[@type='plain']//mat-icon[@role='img']")
    protected WebElement Gridthreedot;
    @FindBy(xpath = "(//input[@class='mat-input-element mat-form-field-autofill-control ng-untouched ng-pristine ng-valid cdk-text-field-autofill-monitored ng-star-inserted'])[11]")
    protected WebElement AutomationNumberforAM;
    @FindBy(xpath = "(//a[@class='info-link ng-star-inserted'])[1]")
    protected WebElement Viewemaildata;
    @FindBy(xpath = "(//a[@class='info-link ng-star-inserted'])[6]")
    protected WebElement Viewemaildata7;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-times mdo-icons mat-icon-no-color ng-star-inserted']")
    protected WebElement crossviewpage;
    @FindBy(xpath = "(//input [@class='mat-input-element mat-form-field-autofill-control ng-untouched ng-pristine ng-valid cdk-text-field-autofill-monitored ng-star-inserted'])[10]")
    protected WebElement Telephonenumber;
    @FindBy(xpath = "(//td[@role='cell']//lib-button[@type='plain']//mat-icon[@role='img'])[3]")
    protected WebElement Gridthirdrow;
    @FindBy(xpath = "//mat-tab-group//div[@class='mat-tab-body-wrapper']")
    protected WebElement organizationTab;
    @FindBy(xpath = "//lib-input[@label='System session ideal timeout (In Mins.)']")
    protected WebElement systemSessionTimeout;
    @FindBy(xpath = "//lib-input[@label='System session ideal timeout (In Mins.)']//input")
    protected WebElement systemSessionTimeoutInput;
    @FindBy(xpath = "//lib-input[@label='System session ideal timeout (In Mins.)']//mat-error[contains(@class,'mat-error')]")
    protected WebElement matError;
    @FindBy(xpath = "//lib-input[@label='System session ideal timeout (In Mins.)']//mat-hint[contains(@class,'mat-hint')]")
    protected WebElement matHint;
    @FindBy(xpath = "//p[text()='Organization id']//..")
    protected WebElement loginPageOrgId;
    @FindBy(xpath = "//span[contains(text(),'BEARING BALL')] | //span[contains(text(),' BEARING -- BALL ')]")
    protected WebElement bearingBallClass;
    @FindBy(xpath = "//button[contains(text(),'Plant Data')]")
    protected WebElement plantDataUnderList;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()=' BEARING -- BALL ']/..//td)[2]")
    protected WebElement brearingBallAttribute;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material is Configurable']/..//td)[2]")
    protected WebElement materialIsConfigurableBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material is Configurable']/..//td)[3]")
    protected WebElement materialIsConfigurableAfter;
    @FindBy(xpath = "//lib-text-line//p[normalize-space()='auto_698_testing_842@yopmail.com']//..//..//..//..//lib-text-line//p[normalize-space()='View email logs']//..")
    protected WebElement viewEmailLogsForDelegate;
    @FindBy(xpath = "(//lib-text-line//p[normalize-space()='auto_698_testing_842@yopmail.com'])[2]//..//..//..//..//td[6]//lib-text-line//p//a")
    protected WebElement viewEmailLogBody;
    @FindBy(xpath = "//pros-email-body//mat-dialog-content//div//div")
    protected WebElement viewEmailText;
    @FindBy(xpath = "//pros-email-body//lib-button//mat-icon[@fonticon='fa-times']")
    protected WebElement viewEmailLogBodyCrossIcon;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-comment-alt-lines']")
    protected WebElement chatIcon;
    @FindBy(xpath = "//pros-scrollable-messages-container")
    protected WebElement chatBody;
    @FindBy(xpath = "(//pros-scrollable-messages-container//pros-expandable-text-block//lib-text-line//p)[2]")
    protected WebElement chatText;
    @FindBy(xpath = "//pros-chat-side-sheet//mat-icon[@fonticon='fa-times']")
    protected WebElement viewCommentsCrosIcon;
    @FindBy(xpath = "//lib-banner//div[contains(text(),'You are not authorized for maintaining data')]")
    protected WebElement unauthorizedText;
    @FindBy(xpath = "(//span[normalize-space()='SEND FOR CORRECTION']//..//..//..//..//lib-text-line)[3]")
    protected WebElement taskOwnerSendForCorrection;
    @FindBy(xpath = "//input[@placeholder='Value']")
    protected WebElement sendForCorrectionOptions;
    @FindBy(xpath = "//mat-option//span[normalize-space()='Reviewer.']//..")
    protected WebElement sendForCorrectionReviewerOptions;
    @FindBy(xpath = "//p[normalize-space()='Class']//..//..//input")
    protected WebElement uploadedClassNeme;
    @FindBy(xpath = "(//lib-button[@icon='times'])[3]")
    protected WebElement closeUplodFromFileSideSheet;
    @FindBy(xpath = "//button[normalize-space()='Transformation Child Daxe']")
    protected WebElement daxeChildTransformationFlow;
    @FindBy(xpath = "//p[normalize-space()='Site']//..//..//div//input | //p[normalize-space()='Site']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement siteField;
    @FindBy(xpath = "//p[normalize-space()='Status']//..//..//div//input | //p[normalize-space()='Status']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement statusInpField;
    @FindBy(xpath = "//p[contains(text(),'Reported On')]//..//..//..//div//input | //p[normalize-space()='Reported On']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement reportedOnField;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Site']/..//td)[2]")
    protected WebElement siteBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Site']/..//td)[3]")
    protected WebElement siteAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Status']/..//td)[2]")
    protected WebElement statusBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Status']/..//td)[3]")
    protected WebElement statusAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Reported On']/..//td)[2]")
    protected WebElement reportedOnBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Reported On']/..//td)[3]")
    protected WebElement reportedOnAfter;
    @FindBy(xpath = "//p[normalize-space()='Month Data'] | //span[normalize-space()='Month Data']")
    protected WebElement calendarMonth;
    @FindBy(xpath = "//button[normalize-space()='Dashboard flow'] | //button[normalize-space()='Dashboard Type']")
    protected WebElement dashboardFlow;
    @FindBy(xpath = "//p[contains(text(),'June')]//..//..//..//div//input | //p[normalize-space()='June']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement juneField;
    @FindBy(xpath = "//p[contains(text(),'Status')]//..//..//..//div//input | //p[normalize-space()='Status']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement statusField;
    @FindBy(xpath = "//p[contains(text(),'Site')]//..//..//..//div//input | //p[normalize-space()='Site']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement siteinputField;
    @FindBy(xpath = "//div//lib-text-line[normalize-space()='Table DQ']")
    protected WebElement dQTable;
    @FindBy(xpath = "//gridster")
    protected WebElement dqandCdeGridister;
    @FindBy(xpath = "//h5[text()='Table DQ']//..//..//mat-icon")
    protected WebElement tableEllipsIcon;
    @FindBy(xpath = "//lib-text-line//h5[normalize-space()='Table workflow']/../..//button")
    protected WebElement tableEllipsIconTableWorkflow;
    @FindBy(xpath = "//*[normalize-space()='Data download (.csv)']")
    protected WebElement downloadCsvButton;
    @FindBy(xpath = "//*[normalize-space()='Data download (.xlsx)']")
    protected WebElement downloadXlsxButton;
    @FindBy(xpath = "//pros-export-report-datatable//div[@class='f-col sidesheetcontent-listing']")
    protected WebElement prosSideSheetRepotDataTableExportImport;
    @FindBy(xpath = "//input[@placeholder='Type Prospecta email or name to generate a download link'] | //input[@placeholder='Type email to generate a download link']")
    protected WebElement inputForUserToSendEmail;
    @FindBy(xpath = "//mat-card//div//lib-text-line//p[text()='File Download in progress !']")
    protected WebElement waitForDowloadText;
    @FindBy(xpath = "//mat-card//div//lib-text-line//p[text()='Downloading started !']")
    protected WebElement downloadStarted;
    @FindBy(xpath = "//div[@class='f-col login-container']")
    protected WebElement downloadPage;
    @FindBy(xpath = "//button//lib-text-line[normalize-space()='Automation number']")
    protected WebElement automationFilterButton;
    @FindBy(xpath = "//lib-chip-list//input")
    protected WebElement libChipList;
    @FindBy(xpath = "//button[normalize-space()='Apply'] | //span[contains(text(),'Apply')]")
    protected WebElement applyButtonFilter;
    @FindBy(xpath = "//pros-reporting-list//div[@class='view-table']//table//tbody")
    protected WebElement tableBodyTableDQ;
    @FindBy(xpath = "//h5[normalize-space()='Table DQ']//..//..//..//tr[1]//td[5]")
    protected WebElement firstObjectNumberTableDQ;
    @FindBy(xpath = "(//lib-text-line//h5[normalize-space()='Table workflow']/../../../mat-card-content//table//tbody//tr)[1]//td[4]")
    protected WebElement firstObjectNumberTableWorkflow;
    @FindBy(xpath = "//h5[text()='Table DQ']/following::table[2]//tr[2]//th[5]//mat-icon")
    protected WebElement objectNumberSearchTableDQ;
    @FindBy(xpath = "(//lib-text-line//h5[normalize-space()='Table workflow']/../../../mat-card-content//table//thead)//tr[2]//th[4]//input")
    protected WebElement objectNumberSearchTableWorkflow;
    @FindBy(xpath = "//span[text()='Clear filter(s) ']")
    protected WebElement clearFilterDashboard;
    @FindBy(xpath = "//lib-text-line//h5[text()='Rule Category Table View']")
    protected WebElement ruleCategoryTable;
    @FindBy(xpath = "//lib-text-line//h5[text()='Pie Chart Tabular View Rule Categroy']")
    protected WebElement pieChartTablurRuleCategory;
    @FindBy(xpath = "//lib-text-line//h5[text()='Compliant CDEs Table View']")
    protected WebElement cCDETablurView;
    @FindBy(xpath = "//lib-text-line//h5[text()='Non Compliant CDEs Table View']")
    protected WebElement nCCDETablurView;
    @FindBy(xpath = "//lib-text-line//h5[text()='BR Status and BR Name Table View']")
    protected WebElement bsStatusAndNameTablurView;
    @FindBy(xpath = "//mat-slide-toggle[contains(@class,'mat-checked')]")
    protected WebElement matToogleChecked;
    @FindBy(xpath = "//mat-slide-toggle/label/span/span")
    protected WebElement matToogleButton;
    @FindBy(xpath = "//div//lib-text-line//h5[text()='Rule Category Table View']//..//..//mat-icon")
    protected WebElement ruleCategoryEllipsIcon;
    @FindBy(xpath = "//div//lib-text-line//h5[text()='Pie Chart Tabular View Rule Categroy']//..//..//..//mat-icon")
    protected WebElement pieChartEllipsIcon;
    @FindBy(xpath = "(//div//lib-text-line//h5[text()='Compliant CDEs Table View']//..//..//..//mat-icon)[2]")
    protected WebElement cCDETableViewEllipsIcon;
    @FindBy(xpath = "(//div//lib-text-line//h5[text()='Non Compliant CDEs Table View']//..//..//..//mat-icon)[2]")
    protected WebElement nCCDETableViewEllipsIcon;
    @FindBy(xpath = "(//div//lib-text-line//h5[text()='BR Status and BR Name Table View']//..//..//..//mat-icon)[2]")
    protected WebElement brNameAndStatusTableViewEllipsIcon;
    @FindBy(xpath = "//*[@id='webmail']/div[1]/div/div/main/div[2]/div[1]/div/div[1]/div[1]/button")
    protected WebElement yopmailThreeDotIcon;
    @FindBy(xpath = "//button[@id='delall']")
    protected WebElement yopmailClearInboxIcon;
    @FindBy(xpath = "//div[@id='message']")
    protected WebElement yopmailEmptyBoxMessage;
    @FindBy(xpath = "//lib-text-line//p[normalize-space()='User created:']/../../../..")
    protected WebElement userCreatedFilter;
    @FindBy(xpath = "(//lib-text-line//p[normalize-space()='Auto Initiator'])[2] | (//lib-text-line//p[normalize-space()='automate_splrole_1@prospecta.com'])[2] | (//lib-text-line//p[contains(.,'Equals  automate splRole')])[1]")
    protected WebElement userSelectedFilter;
    @FindBy(xpath = "//input[@placeholder='Please search here'] | //span[.='Equals']/following::input[@placeholder='Type to search']")
    protected WebElement userCreatedFilterSearchInput;
    @FindBy(xpath = "//button[normalize-space()='automate splRole'] | //button[normalize-space()='automate_splrole_1@prospecta.com']")
    protected WebElement selectSplRoleEmail;
    @FindBy(xpath = "//lib-text-line//p[normalize-space()='Received date:']/../../../.. | //lib-text-line//p[normalize-space()='Received Date']/../../../..")
    protected WebElement recievedDateFilter;
    @FindBy(xpath = "(//p[normalize-space()='Received date'])[1]")
    protected WebElement CalenderIconRecievedDateFilter;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-long-arrow-right']/../..")
    protected WebElement rightArrowLong;
    @FindBy(xpath = "//div[contains(text(),'Start')]")
    protected WebElement startCalender;
    @FindBy(xpath = "//div[contains(text(),'End')]")
    protected WebElement endCalender;
    @FindBy(xpath = "(//label//span[@class='mat-radio-label-content'])[8]/..//span")
    protected WebElement last7DaysArrowButton;
    @FindBy(xpath = "//pros-builder")
    protected WebElement dashboardDataTab;
    @FindBy(xpath = "//input[@placeholder='Search Dashboards'] | //input[@placeholder='Search dashboards']")
    protected WebElement inputTagForSearchDashboard;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Workflow dashboard DNT']")
    protected WebElement chart_DashboardButton;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Workflow Bar and Pie']//..//..//..")
    protected WebElement pieAndBaarChart;
    @FindBy(xpath = "//mat-list-item[normalize-space()='Table download in workflow, module, process log']")
    protected WebElement tableWidgetForWorkflowDashboard;
    @FindBy(xpath = "(//div//p[text()='Widget name']/following::div//input)[1]")
    protected WebElement widgetNameInputTag;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Dataset type']//..//input")
    protected WebElement datasetTypeForDashboard;
    @FindBy(xpath = "(//p[text()='Field']/following::div/input)[1]")
    protected WebElement fieldTypeForWidget;
    @FindBy(xpath = "//lib-text-line[normalize-space()= 'Chart type']//..//input")
    protected WebElement chartType;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Aggregration operator']//..//input")
    protected WebElement aggregrationOperatorForWidget;
    @FindBy(xpath = "(//div//p[normalize-space()='Group(s) with']/following::div//input)[1]")
    protected WebElement groupWithInputForWidget;
    @FindBy(xpath = "//lib-text-line[normalize-space()= 'Orientation']//..//input")
    protected WebElement orientationType;
    @FindBy(xpath = "//lib-button//button[normalize-space()='Yes']")
    protected WebElement confirmDiscardEditDashboard;
    @FindBy(xpath = "//gridster-item[4]//mat-card[1]//div[1]//lib-button[1]")
    protected WebElement lastPencilButtonForStackBaarChart;
    @FindBy(xpath = "//div[@class='f-row add-button']//lib-button[@type='minor']//button")
    protected WebElement addDefaultFillterButton;
    @FindBy(xpath = "(//mat-label[normalize-space()='Field'])[2]")
    protected WebElement fieldLabelForDefaultFilter;
    @FindBy(xpath = "//mat-label[normalize-space()='Operator']")
    protected WebElement operatorLabel;
    @FindBy(xpath = "//mat-label[normalize-space()='Value']")
    protected WebElement valueLabelInDefaultFilter;
    @FindBy(xpath = "//lib-button[@icon='minus-circle']")
    protected WebElement deleteDefaultFilterButton;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Table workflow']")
    protected WebElement workflowTable;
    @FindBy(xpath = "(//mat-card)[3]/div[2]/div[1]/lib-button")
    protected WebElement actionButtonInWorkflowTable;
    @FindBy(xpath = "//p[normalize-space()='Status']")
    protected WebElement statusButtonInConfiFilter;
    @FindBy(xpath = "//div[@class='f-col table-value ng-star-inserted']//input[@placeholder='Type to search']")
    protected WebElement inputTageForSelectingStatusInConfigFilter;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement applyButtonForDefaultFilter;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate filter-removal-icon fa-times mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement removeFilterChipButton;

    /*
     * Process Log Table dashboard
     */
    @FindBy(xpath = "//th//div[contains (text(),'Field')]")
    protected WebElement fieldColumn;
    @FindBy(xpath = "//th//div[contains (text(),'Actioned')]")
    protected WebElement actionedColumn;
    @FindBy(xpath = "//th//div[contains (text(),'Before Change')]")
    protected WebElement beforeColumn;
    @FindBy(xpath = "//th//div[contains (text(),'After Change')]")
    protected WebElement afterColumn;
    @FindBy(xpath = "//th//div[contains (text(),'Change Request Status')]")
    protected WebElement changeRequestStatusColumn;
    @FindBy(xpath = "(//p[normalize-space()='Object number'])[1]")
    protected WebElement objectNumberFilterSearch;
    @FindBy(xpath = "//div[@class='f-row mdo-pagination']//lib-text-line[@type='base']//p")
    protected WebElement paginationProcessLogTable;
    @FindBy(xpath = "(//h5[normalize-space()='Table workflow']/following::div[contains(.,'Object Number')]//td[4])[1]")
    protected WebElement firstRowObjectNumber;
    @FindBy(xpath = "//input[@placeholder='Type to search']")
    protected WebElement changeRequestStatusFilterSearch;
    @FindBy(xpath = "//span[normalize-space()='Completed']")
    protected WebElement completedOption;
    @FindBy(xpath = "//tbody/tr[1]/td[6]")
    protected WebElement firstRowStatus;
    @FindBy(xpath = "//h5[text()='Table']//..//..//mat-icon")
    protected WebElement actionIconProcessLogTable;
    @FindBy(xpath = "//td[normalize-space()='Types']")
    protected WebElement typesAttributes;
    @FindBy(xpath = "//p[normalize-space()='X(Denominator)']//..//..//..//div//input")
    protected WebElement xdenominatorValue;
    @FindBy(xpath = "//span[text()='Blank workbook']")
    protected WebElement newWorkbookOnlineExcel;
    @FindBy(xpath = "//div[@id='WACDialogBodyPanel']/iframe[@class='AddinIframe']")
    protected WebElement iframeOfCharecteristicWindow;
    @FindBy(xpath = "//span[text()='XFuse Qar']")
    protected WebElement addInXFuseQar;
    @FindBy(xpath = "//button[@role='menuitemradio']//*[text()='XFuse Qar']")
    protected WebElement addInHiddenXFuseQar;
    @FindBy(xpath = "//span[text()='XFuse Qam']")
    protected WebElement addInXFuseQam;
    @FindBy(xpath = "//button[@role='menuitemradio']//*[text()='XFuse Qam']")
    protected WebElement addInHiddenXFuseQam;
    @FindBy(xpath = "//button[@id='pivotOverflowButton']")
    protected WebElement expandArrowForMoreplugins;
    @FindBy(xpath = "//iframe[contains(@title, 'Office Add-in XFuse')]")
    protected WebElement iframeOfMdoPluginLoginScreen;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement SignInOnMdo;
    @FindBy(xpath = "//*[@src[contains(., '/ui/en/assets/excelassets/icon-80.png')]]")
    protected WebElement mdoIcon;
    @FindBy(xpath = "//*[text()='Welcome']")
    protected WebElement welcomeMessageInFusePluginOnlineExcel;
    @FindBy(xpath = "//*[text()='Use password']/..")
    protected WebElement usePasswordLabelInExcelAddIn;
    @FindBy(xpath = "//input[@type='password']")
    protected WebElement passwordTextBoxInExcelAddIn;
    @FindBy(xpath = "//input[@type='text']")
    protected WebElement organisationTextBoxInExcelAddIn;
    @FindBy(xpath = "//input[@type='text']")
    protected WebElement emailTextBoxInExcelAddIn;
    @FindBy(xpath = "//span[text()='Login ']/..")
    protected WebElement LoginButtonInExcelAddIn;
    @FindBy(xpath = "//input[@placeholder='Select flow']")
    protected WebElement selectFlowInExcelAddIn;
    @FindBy(xpath = "//*[contains(@class,'tenants-list')]")
    protected WebElement tenantListWebElement;
    @FindBy(xpath = "//input[@placeholder='Select flow']")
    protected WebElement flowTextBox;
    @FindBy(xpath = "//*[@class='mat-card mat-focus-indicator progress-mat-card']")
    protected WebElement loaderInForm;
    @FindBy(xpath = "(//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button'])[1]")
    protected WebElement dropdownButton;
    @FindBy(xpath = "//div[@id='tablist']//button[@id='Automate']")
    protected WebElement automateTab;
    @FindBy(xpath = "//*[@aria-label='New Script']")
    protected WebElement newScriptOption;
    @FindBy(xpath = "//iframe[@title='Code Editor']")
    protected WebElement iframeForScriptTab;
    @FindBy(xpath = "//*[text()='getActiveCell']")
    protected WebElement activeCellTextInScript;
    @FindBy(xpath = "//span[text()='function']")
    protected WebElement clicakbleAreaonScriptWriter;
    @FindBy(xpath = "//*[text()='Script saved']")
    protected WebElement scriptSavedLable;
    @FindBy(xpath = "//button[@aria-label='Run']")
    protected WebElement runScriptButton;
    @FindBy(xpath = "//*[text()='Organization id']")
    protected WebElement organisationIdTextOnLoginPageOfOnlineExcel;
    @FindBy(xpath = "//*[text()='The script is running...']")
    protected WebElement runningScriptLable;
    @FindBy(xpath = "//button[@id='documentTitle']")
    protected WebElement expandTabForMoreAddons;
    @FindBy(xpath = "//img[@src='https://qar.masterdataonline.com/ui/en/assets/excelassets/icon-32.png']")
    protected WebElement mdoIconClick;
    @FindBy(xpath = "//iframe[@title='Office Add-in XFuse Qar']")
    protected WebElement mdoIframe;
    @FindBy(xpath = "//*[@id='ValidateButton'] | //mat-list-item[@id='ValidateButton']")
    protected WebElement validateButtonOnOnlineExcel;
    @FindBy(xpath = "//*[@id='SendForCorrection']")
    protected WebElement rejectionButtonOnOnlineExcel;
    @FindBy(xpath = "//*[@class='mat-card mat-focus-indicator progress-mat-card'] | //p[text()='Validating data']")
    protected WebElement validationProgressBar;
    @FindBy(xpath = "//*[@id='ExportButton']")
    protected WebElement submitButtonOnOnlineExcel;
    @FindBy(xpath = "//*[text()='Exporting Data']")
    protected WebElement submitProgressStart;
    @FindBy(xpath = "//*[text()=' Group view ']/..")
    protected WebElement groupView;
    @FindBy(xpath = "(//*[text()=' 86807302 ']/../..)//lib-button[@icon='download']")
    protected WebElement downloadButtonOneIndexOnGroupview;
    @FindBy(xpath = "//*[text()='info']")
    protected WebElement submitProgressEnd;
    @FindBy(xpath = "//div[@id='FileMenuLauncherContainer']/button")
    protected WebElement fileMenuOpener;
    @FindBy(xpath = "//div[@data-unique-id=\"btnUploadDocument\"]")
    protected WebElement fileMenuUploadIcon;
    @FindBy(xpath = "//*[text()='Loading form in excel... ']")
    protected WebElement importingRecordLabel;
    @FindBy(xpath = "//*[@id='ManageDefaultsButton']")
    protected WebElement applyDataRulesButton;
    @FindBy(xpath = "//*[text()='This will apply the default conditions as defined in dependency rules and the data references from linked dataset records for the All records and data will get over-written. Action cannot be undone. Do you wish to continue?']")
    protected WebElement warningTextBox;
    @FindBy(xpath = "//*[text()='Ok']/../..")
    protected WebElement okButton;
    @FindBy(xpath = "//*[@class='mat-card mat-focus-indicator progress-mat-card']")
    protected WebElement loadingDefaultsMessage;
    @FindBy(xpath = "//*[@aria-label='Code Editor']")
    protected WebElement codeEditorButton;
    @FindBy(xpath = "//pre[@dir='ltr']")
    protected WebElement objectOutput;
    @FindBy(xpath = "(//div[@data-testid='testId-BottomPanelOutputPanel']/li/div)/following-sibling::pre")
    protected List<WebElement> outputAreaLines;
    @FindBy(xpath = "//tbody[@role='rowgroup']")
    protected WebElement groupViewTable;
    @FindBy(xpath = "//*[text()='The excel is now exported!']")
    protected WebElement downloadFileToast;
    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[2]/div/div[4]/lib-text-line[2]/p")
    protected WebElement processLogForInitiatorRoleName;
    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[2]/div/div[5]/div[3]/lib-label/span")
    protected WebElement processLogForInitiatorStatus;
    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[1]/div/div[4]/lib-text-line[2]/p")
    protected WebElement processLogForReviewerRoleName;
    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[1]/div/div[5]/div[3]/lib-label/span")
    protected WebElement processLogForReviewerStatus;
    @FindBy(xpath = "//*[text()=' Sequential flow Excel ']")
    protected WebElement sequentialFlowExcelInFlowScreen;
    @FindBy(xpath = "//*[text()=' Only applicable for Excel ']/../td[2]/lib-slide-toggle")
    protected WebElement onlyApplicableForExlTglOpn;
    @FindBy(xpath = "//*[text()='Select flow']/../../../following-sibling::div[2]/div/div/input | //*[text()='Select flow']//..//input")
    protected WebElement dropdownForRestrictedValuesInExcelConnect;
    @FindBy(xpath = "//*[@role='listbox']/mat-option/span | //*[@role='listbox']")
    protected List<WebElement> dropdownValuesInExcConnect;
    @FindBy(xpath = "//*[text()='...loading']")
    protected WebElement loadingTextInDropDown;
    @FindBy(xpath = "//*[@id='resizeHandleButton']")
    protected WebElement mdoPannel;
    @FindBy(xpath = "//*[@id='StatusBar' and @role='status']/div")
    protected WebElement statusBarOfExcelScripts;
    @FindBy(xpath = "//*[text()='Saving script...']")
    protected WebElement savingScriptLable;
    @FindBy(xpath = "//i[@data-icon-name='SaveAs']")
    protected WebElement saveScriptBtn;
    @FindBy(xpath = "//mat-list-item[contains(@class,'selected')]//span[normalize-space()='Home']")
    protected WebElement homeSelected;
    @FindBy(xpath = "//div[@id='WopiDocWACContainer']//iframe")
    protected WebElement parentIframeOfOnlineExcel;
    @FindBy(xpath = "//iframe[@title='Code Editor']")
    protected WebElement codeEditorFrameExcel;
    @FindBy(xpath = "(//span[text()='XFuse Qar'])[2]")
    protected WebElement addInXFuseQar_secondHiddenEle;
    @FindBy(xpath = "//p[text()='Please login with user associated with this file.']")
    protected WebElement wrongUserErrorMsg;
    @FindBy(xpath = "//lib-button[@type='major']")
    protected WebElement okBtnForWrongUserErrMsg;
    @FindBy(xpath = "//*[@role='heading']")
    protected WebElement excelAddinPannel;
    @FindBy(xpath = "//a[@class='ewa-stb-navbutton ewa-stb-dropdown-menu-button']")
    protected WebElement sheetManue;
    @FindBy(xpath = "//span[contains(text(),'Material Class')]")
    protected WebElement materialClassSheet;
    @FindBy(xpath = "//span[contains(text(),'Search characteristics')]")
    protected WebElement searchCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'qwerty')]")
    protected WebElement qwerty;
    @FindBy(xpath = "//span[contains(text(),'BRG')]")
    protected WebElement BRG;
    @FindBy(xpath = "//span[@class='mat-checkbox-frame']")
    protected WebElement allSelect;
    @FindBy(xpath = "//span[contains(text(),'WIDTH--WIDTH')]")
    protected WebElement widthCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'TYPE--TYPE')]")
    protected WebElement typeCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'OUTER DIAMETER--OUTERDIAMETER')]")
    protected WebElement diameterCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'DESIGNATION--DESIGNATION')]")
    protected WebElement designationCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'NO OF ROWS--NOOFROWS')]")
    protected WebElement numberOfRowsCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'CERTIFICATION/STANDARD--CERTIFICATION/STANDARD')]")
    protected WebElement certificationCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'NUMBER OF ROWS--NUMBER OF ROWS')]")
    protected WebElement numRowsCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'NUMBER OF DECKS--NUMBER OF DECKS')]")
    protected WebElement numDecksCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'DIMENSIONS--DIMENSIONS')]")
    protected WebElement dimensionsCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'HAZARD CLASS--HAZARD CLASS')]")
    protected WebElement hazardCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'TYPES--TYPES')]")
    protected WebElement typesCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'ADDITIONAL FEATURES--ADDITIONAL FEATURES')]")
    protected WebElement additionalFeatureCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'DATE--DATE')]")
    protected WebElement dateCharacteristics;
    @FindBy(xpath = "//span[contains(text(),'FRAME MATERIAL--FRAME MATERIAL')]")
    protected WebElement fuseMaterialCharacteristics;
    @FindBy(xpath = "//button[normalize-space()='Classification with class type']")
    protected WebElement Classificationwithclasstype;
    @FindBy(xpath = "//span[contains(text(),'ABACUS')]")
    protected WebElement abacusClass;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='CERTIFICATION/STANDARD']/..//td)[2]//input")
    protected WebElement certificationattribute;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='CERTIFICATION/STANDARD']/..//td)[3]//input")
    protected WebElement certificationattributeUOM;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='NUMBER OF ROWS']/..//td)[2]//input | //td[contains(text(),'NO OF ROWS')]/..//input")
    protected WebElement numberOfRows;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='NUMBER OF ROWS']/..//td)[3]//input")
    protected WebElement numberOfRowsUOM;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='NUMBER OF DECKS']/..//td)[2]//input")
    protected WebElement numberOfDecks;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='TYPES']/..//td)[2]//input")
    protected WebElement typesAttributes1;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='TYPES']/..//td)[3]//input")
    protected WebElement typesUOMAttributes;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='ADDITIONAL FEATURES']/..//td)[2]//input")
    protected WebElement additionalFeatures;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='DATE']/..//td)[2]//input")
    protected WebElement dateAttribute;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='DIMENSIONS']/..//td)[2]//input")
    protected WebElement dimensionsAttribute;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='HAZARD CLASS']/..//td)[2]//input")
    protected WebElement hazardAttribute;
    @FindBy(xpath = "//span[contains(text(),'werty')]")
    protected WebElement wertyClass;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='WIDTH']/..//td)[2]//input")
    protected WebElement widthAttribute;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='TYPE']/..//td)[2]//input")
    protected WebElement typeAttribute;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='OUTER DIAMETER']/..//td)[2]//input")
    protected WebElement outerDaiAttribute;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='DESIGNATION']/..//td)[2]//input")
    protected WebElement designationAttribute;
    @FindBy(xpath = "//div[@id='WACDialogTitleText']//..//a")
    protected WebElement closeCharacteristicsPopup;
    @FindBy(xpath = "(//td//mat-icon)[2]")
    protected WebElement externalRefrenceIcon;
    @FindBy(xpath = "(//td//mat-icon)[3]")
    protected WebElement externalRefrenceIcon2;
    @FindBy(xpath = "(//td/mat-icon[@data-mat-icon-name='fa-arrow-up-right-from-square'])[1]")
    protected WebElement externalRefrenceIcon3;
    @FindBy(xpath = "//p[contains(text(),' Classification data ')]")
    protected WebElement classificationData;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of rows']/..//td)[2] | (//tbody[@role='rowgroup']//tr//td[normalize-space()='No of rows']/..//td)[2]")
    protected WebElement numberOfRowchangeLogBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of rows']/..//td)[3] | (//tbody[@role='rowgroup']//tr//td[normalize-space()='No of rows']/..//td)[3]")
    protected WebElement numberOfRowchangeLogAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Types']/..//td)[2]")
    protected WebElement typeschangeLogBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Additional features']/..//td)[2]")
    protected WebElement additionalFeatureschangeLogBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Certification/standard']/..//td)[2]")
    protected WebElement Certification_standardchangeLogBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of decks']/..//td)[2]")
    protected WebElement numberOfDeckschangeLogBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Types']/..//td)[3]")
    protected WebElement typeschangeLogAFter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Additional features']/..//td)[3]")
    protected WebElement additionalFeatureschangeLogAFter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Certification/standard']/..//td)[3]")
    protected WebElement Certification_standardchangeLogAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Number of decks']/..//td)[3]")
    protected WebElement numberOfDeckschangeLogAfter;
    @FindBy(xpath = "(//h4[normalize-space()='View details']//..//..//..//..//mat-icon)")
    protected WebElement viewDetailsCloseIcon;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Field Name 22 - Old name -Price']/..//td)[2]")
    protected WebElement FieldName22_Oldname_PriceBefore;
    @FindBy(xpath = " (//tbody[@role='rowgroup']//tr//td[normalize-space()='Field Name 22 - Old name -Price']/..//td)[3]")
    protected WebElement FieldName22_Oldname_PriceAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Dimensions']/..//td)[2]")
    protected WebElement dimensionschangeLogBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Dimensions']/..//td)[3]")
    protected WebElement dimensionschangeLogAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Hazard class']/..//td)[2]")
    protected WebElement hazardBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Hazard class']/..//td)[3]")
    protected WebElement hazardAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Date']/..//td)[2]")
    protected WebElement dateBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Date']/..//td)[3]")
    protected WebElement dateAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='numeric value']/..//td)[2]")
    protected WebElement numericValueBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='numeric value']/..//td)[3]")
    protected WebElement numericValueAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='qwert']/..//td)[2]")
    protected WebElement qwertBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='qwert']/..//td)[3]")
    protected WebElement qwertAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='text value']/..//td)[2]")
    protected WebElement textValueBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='text value']/..//td)[3]")
    protected WebElement textValueAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Frame material']/..//td)[2]")
    protected WebElement frameMaterialBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Frame material']/..//td)[3]")
    protected WebElement frameMaterialAfter;
    @FindBy(xpath = "//mat-list-item[@id='GenerateDescriptionButton']")
    protected WebElement generateDescBtnOnExcelAddin;
    @FindBy(xpath = "(//*[@title='Office Add-in XFuse Qar'])[1]")
    protected WebElement iframeForDescGenWindow;
    @FindBy(xpath = "//*[text()=' Short description ']")
    protected WebElement shortDescLableInDescGenWindow;
    @FindBy(xpath = "//p[text()='English']/../../following-sibling::div/input")
    protected WebElement writeAttributeTxtBoxInDescGenWindow;
    @FindBy(xpath = "//span[text()=' Generate description ']")
    protected WebElement generateDescBtnOniFrame;
    @FindBy(xpath = "//span[text()=' Submit ']")
    protected WebElement submitButtonInDescGenWindow;
    @FindBy(xpath = "//*[@class='mat-card mat-focus-indicator progress-mat-card']")
    protected WebElement loaderAfterDescGenWindow;
    @FindBy(xpath = "//p[normalize-space()='Language Grid']")
    protected WebElement languageGrid;
    @FindBy(xpath = "//p[normalize-space()='Purchase Text Grid']")
    protected WebElement purchaseGrid;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Base Unit of Measure']/..//td)[2]")
    protected WebElement baseUnitofMeasureBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Base Unit of Measure']/..//td)[3]")
    protected WebElement baseUnitOfMeasureAfter;
    @FindBy(xpath = "//td[text()=' en ']/ancestor::tr/td[1]")
    protected WebElement enDescriptionIcon;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Description']/..//td)[2]")
    protected WebElement materialDescriptionBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Description']/..//td)[3]")
    protected WebElement materialDescriptionAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Additional Text']/..//td)[2]")
    protected WebElement additionalTextBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Additional Text']/..//td)[3]")
    protected WebElement additionalTextAfter;
    @FindBy(xpath = "//textarea[@data-placeholder='Add comment here...']")
    protected WebElement textAreaExcel;
    @FindBy(xpath = "//div//lib-text-line//h4[normalize-space()='Sign in']")
    protected WebElement signInPage;
    @FindBy(xpath = "//button[normalize-space()='Rule Description Flow']")
    protected WebElement ruleDescriptionFlow;
    @FindBy(xpath = "//p[normalize-space()='Roles and permissions']")
    protected WebElement rolesAndPermissionProfile;
    @FindBy(xpath = "//p[contains(text(),'Role name')]//..//..//..//div//input | //p[normalize-space()='Max dataset number']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement roleName;
    @FindBy(xpath = "//p[contains(text(),'Details')]//..//..//..//div//input | //p[normalize-space()='Max dataset number']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement details;
    @FindBy(xpath = "//p[normalize-space()='Role Server 497']")
    protected WebElement roleServer;
    @FindBy(xpath = "//p[normalize-space()='Role QA 497']")
    protected WebElement roleQa;
    @FindBy(xpath = "//p[normalize-space()='Rule Description Flow']")
    protected WebElement ruleDescFlowClick;
    @FindBy(xpath = "//p[normalize-space()='Daxe Module']")
    protected WebElement daxeWorkItemModule;
    @FindBy(xpath = "//p[normalize-space()='Daxe Correct Code']")
    protected WebElement daxeCorrectCode;
    @FindBy(xpath = "(//tbody/tr[1]/td[1]//..//button//span//mat-icon)[2]")
    protected WebElement roleFirstIconValue;
    @FindBy(xpath = "//input[@placeholder='Search flows'] | //input[@placeholder='Search']")
    protected WebElement searchFlows;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-trash-can mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement deleteDaxeIcon;
    @FindBy(xpath = "//lib-button[@iconfonttype='solid']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']/..//mat-icon[@class='mat-icon notranslate fa-caret-down mdo-icons-solid mat-icon-no-color ng-star-inserted']")
    protected WebElement bottomArrowDropdown;
    @FindBy(xpath = "//button[@role='menuitem']")
    protected WebElement selectBussinessRulesForm;
    @FindBy(xpath = "//span[normalize-space()='Select']")
    protected WebElement selectButton;
    @FindBy(xpath = "(//span[normalize-space()='Assigned']//preceding::input[@placeholder='Search'])[3]")
    protected WebElement searchRule;
    @FindBy(xpath = "(//input[@placeholder='Search'])[2]")
    protected WebElement searchRoleAndPermission;
    @FindBy(xpath = "(//span[normalize-space()='ERROR'])[1]")
    protected WebElement statusIntError;
    @FindBy(xpath = "//td[normalize-space()='Enter an industry sector']")
    protected WebElement industryErr;
    @FindBy(xpath = "//button[normalize-space()='Fix data errors']")
    protected WebElement fixDataErrorTab;
    @FindBy(xpath = "(//button[normalize-space()='Fix data errors']/../../../../..//*[name()='polygon'])[2]")
    protected WebElement fixDataErrorRecord;
    @FindBy(xpath = "(//span[contains (text(),' RE TRIGGER ')])[1]")
    protected WebElement intStatustrRetrigger;
    @FindBy(xpath = "//button[normalize-space()='Material Initiator for class']")
    protected WebElement matInitiatorClsForm;
    @FindBy(xpath = "//div//mat-nav-list//mat-list-item[5]")
    protected WebElement excelSubmitButton;
    @FindBy(xpath = "//button[contains(text(),'Quick Integration')]")
    protected WebElement quickIntegrationFlowButton;
    @FindBy(xpath = "//h4[normalize-space()='Language Grid']//..//..//lib-button[@icon='plus'] | //h5[normalize-space()='Language Grid']//..//..//lib-button[@icon='plus']")
    protected WebElement addLanguageGridRow;
    @FindBy(xpath = "(//p[normalize-space()='Material Description']//..//..//..//div//input)[2]")
    protected WebElement materialDescInput;
    @FindBy(xpath = "//lib-button[normalize-space() = 'Save']")
    protected WebElement saveGridRow;
    @FindBy(xpath = "//button[normalize-space()='Activate']")
    protected WebElement activateButton;
    @FindBy(xpath = "//*[contains(text(),'submitted successfully.Please close')]")
    protected WebElement submittedRecordMessage;
    @FindBy(xpath = "//p[normalize-space()='Invalid username or password.']")
    protected WebElement revokedUserErrMsg;
    @FindBy(xpath = "//p[contains(text(),' System ')]")
    protected WebElement systemStatus;
    @FindBy(xpath = "(//tbody/tr[1]/td[1]//..//button//span//mat-icon)[2]")
    protected WebElement FirstUserIconTeamTab;
    @FindBy(xpath = "(//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin'])[2] | //span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement checkBox;
    @FindBy(xpath = "//p[normalize-space()='Deactivate action will apply to 0 users of selected 1 users. Please confirm to continue.']")
    protected WebElement adminUserDeactivateErrMsg;
    @FindBy(xpath = "//span[normalize-space()='Administrator']")
    protected WebElement adminRole;
    @FindBy(xpath = "//p[normalize-space()='QAR 2']")
    protected WebElement qar2Option;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-ellipsis-h mdo-icons mat-icon-no-color ng-star-inserted']")
    protected WebElement ellipsisIconDashboard;
    @FindBy(xpath = "//p[normalize-space()='002 -- Storage location 002']")
    protected WebElement storageLocation002;

    /*
     * Process Log dashboard
     */
    @FindBy(xpath = "//button[@class='mdo-filter-pill']")
    protected WebElement advanceFilterProcessLogDashboard;
    @FindBy(xpath = "(//p[normalize-space()='Event'])[3]")
    protected WebElement eventFilterOption;
    @FindBy(xpath = "//span[normalize-space()='Code And Text']")
    protected WebElement codeAndTextOption;
    @FindBy(xpath = "//p[text()='Event ']//..//..//..//input")
    protected WebElement inputFieldEvent;
    @FindBy(xpath = "//span[normalize-space()='1--1'] | //span[normalize-space()='Create']")
    protected WebElement codeAndTextValueFromList;
    @FindBy(xpath = "//span[normalize-space()='TEXT'] | //span[normalize-space()='Text']")
    protected WebElement textOption;
    @FindBy(xpath = "//span[normalize-space()='Create'] | //span[normalize-space()='1--1']")
    protected WebElement textValueFromList;
    @FindBy(xpath = "//span[normalize-space()='Code'] | //span[normalize-space()='Create']")
    protected WebElement codeOption;
    @FindBy(xpath = "//h4[normalize-space()='Filters']//..//..//..//..//mat-icon")
    protected WebElement closeAdvanceFilterIcon;
    @FindBy(xpath = "//pros-stackedbar-chart[@class='ng-star-inserted']//th[@role='columnheader'][normalize-space()='Mass Processing Id']//..//..//..//tr[1]//td[1]")
    protected WebElement firstMassProcessIdValueFromTable;
    @FindBy(xpath = "(//lib-chip//p[normalize-space()='Mass process id'])[2]//..//..//..//..//mat-icon | (//lib-chip//p[normalize-space()='Mass process id'])[2]")
    protected WebElement massProcessIdFilter;
    @FindBy(xpath = "//div[@class='f-col mdo-field']//div[@class='mdo-field-input']//input")
    protected WebElement inputFieldMassProcessIdFilter;
    @FindBy(xpath = "//p[normalize-space()='Material Type:']")
    protected WebElement materialTypeFilter;
    @FindBy(xpath = "//h5[normalize-space()='Module Table']//..//..//..//lib-pagination//..//p")
    protected WebElement paginationModuleTable;
    @FindBy(xpath = "//h5[normalize-space()='Language Grid Value']//..//..//..//lib-pagination//..//p")
    protected WebElement paginationLanguageGridTable;
    @FindBy(xpath = "//lib-search[@class='ng-untouched ng-pristine ng-valid']//div[@class='mdo-search-pill f-row']//input | //input[@data-placeholder='Please search here']")
    protected WebElement searchFilterMaterialType;
    @FindBy(xpath = "//button[normalize-space()='Spare Part'] | //button[normalize-space()='ERSA'] | //button[normalize-space()='ERSA--Spare Part']")
    protected WebElement sparePartFilterOption;
    @FindBy(xpath = "//h5[normalize-space()='Module Table']//..//..//..//tr[1]//td[4]")
    protected WebElement materialTypeValueFromTable;
    @FindBy(xpath = "//p[normalize-space()='Plant:']")
    protected WebElement plantFilter;
    @FindBy(xpath = "//input[@placeholder='Please search here'] | //input[@placeholder='Type to search']")
    protected WebElement searchFilterPlant;
    @FindBy(xpath = "//button[normalize-space()='PLANT 0001'] | //button[normalize-space()='0001'] | //button[normalize-space()='0001 -- PLANT 0001']")
    protected WebElement plant0001FilterOption;
    @FindBy(xpath = "//span[normalize-space()='ND'] | //span[normalize-space()='ND -- No planning'] | //span[normalize-space()='No planning']")
    protected WebElement NDFilterOption;
    @FindBy(xpath = "//h5[normalize-space()='Module Table']//..//..//..//tr[1]//td[5]")
    protected WebElement plantValueFromTable;
    @FindBy(xpath = "(//h5[@class='headingbase ng-star-inserted'][normalize-space()='Material Type'])[1]//..//..//..//mat-icon | //pros-bar-chart[@class='ng-star-inserted']//h5[@class='headingbase ng-star-inserted'][normalize-space()='Material Type']//..//..//..//mat-icon")
    protected WebElement ellipsisIconMaterialTypeChart;
    @FindBy(xpath = "//th[normalize-space()='Material Type']//..//..//..//td[1]")
    protected WebElement materialTypeValueFromChartTable;
    @FindBy(xpath = "//th[normalize-space()='Material Type']//..//..//..//td[2]")
    protected WebElement totalValueOFMaterialTypeChartTable;
    @FindBy(xpath = "(//h5[@class='headingbase ng-star-inserted'][normalize-space()='Plant'])[1]//..//..//..//mat-icon | (//h5[@class='headingbase ng-star-inserted'][normalize-space()='Plant'])[2]//..//..//mat-icon")
    protected WebElement ellipsisIconPlantChart;
    @FindBy(xpath = "(//th[normalize-space()='Plant'])[1]//..//..//..//td[1]")
    protected WebElement plantValueFromChartTable;
    @FindBy(xpath = "(//th[normalize-space()='Plant'])[1]//..//..//..//td[2]")
    protected WebElement totalValueOFPlantChartTable;
    @FindBy(xpath = "//p[normalize-space()='Language Grid Field']")
    protected WebElement languageGridFilter;
    @FindBy(xpath = "//pros-form-single-select[@isfilterwidget='true']//div[@class='mdo-field-input']//input")
    protected WebElement searchFilterLanguageGrid;
    @FindBy(xpath = "//span[text()=' TEXT ']")
    protected WebElement textFilterOption;
    @FindBy(xpath = "//span[normalize-space()='English'] | //span[normalize-space()='EN']")
    protected WebElement englishOptionLanguageGrid;
    @FindBy(xpath = "(//h5[normalize-space()='Language'])[1]//..//..//..//mat-icon")
    protected WebElement ellipsisIconLanguageGridChart;
    @FindBy(xpath = "//th[normalize-space()='Language']//..//..//..//td[1]")
    protected WebElement languageValueFromChartTable;
    @FindBy(xpath = "//th[normalize-space()='Language']//..//..//..//td[2]")
    protected WebElement totalValueFromLanguageChartTable;
    @FindBy(xpath = "(//h5[@class='headingbase ng-star-inserted'][normalize-space()='Material Type pie'])[1]//..//..//..//mat-icon | (//h5[@class='headingbase ng-star-inserted'][normalize-space()='Material Type Pie'])[1]//..//..//..//mat-icon")
    protected WebElement ellipsisIconMaterialTypePieChart;
    @FindBy(xpath = "(//h5[@class='headingbase ng-star-inserted'][normalize-space()='Plant Pie'])[1]//..//..//..//mat-icon")
    protected WebElement ellipsisIconPlantPieChart;
    @FindBy(xpath = "(//h5[@class='headingbase ng-star-inserted'][normalize-space()='Language Pie'])[1]//..//..//..//mat-icon")
    protected WebElement ellipsisIconLanguagePieChart;

    /*
     * DIW datascope locators
     */
    @FindBy(xpath = "//*[@id=\"mat-expansion-panel-header-25\"]/span[1]/mat-panel-title/pros-avatar")
    protected WebElement expandProcessLogs;
    @FindBy(xpath = "(//h4[normalize-space()='View process log']//preceding::mat-icon[@data-mat-icon-name='fa-times'])[2]")
    protected WebElement closeProcesslogpage;
    @FindBy(xpath = "//mat-list-item[4]//preceding::span[normalize-space()='DIW']")
    protected WebElement HeaderDiw;
    @FindBy(xpath = "//span[normalize-space()='Check data']")
    protected WebElement checkData;
    @FindBy(xpath = "//*[@data-placeholder='Search modules']")
    protected WebElement searchModule;
    @FindBy(xpath = "//button[normalize-space()='Material Master']")
    protected WebElement materialMasterModule;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate mat-menu-icon fa-plus mdo-icons-light mat-icon-no-color']")
    protected WebElement newSchemaIcon;
    @FindBy(xpath = "//input[@data-placeholder='Schema name']")
    protected WebElement schemaName;
    @FindBy(xpath = "//input[@data-placeholder='Select a data scope']")
    protected WebElement selectDataScope;
    @FindBy(xpath = "//p[normalize-space()='New data scope']")
    protected WebElement newDataScope;
    @FindBy(xpath = "//p[normalize-space()='Name']//following::input[1]")
    protected WebElement enterDataScopeName;
    @FindBy(xpath = "//input[@data-placeholder='Search filters']")
    protected WebElement searchFilterDS;
    @FindBy(xpath = "//div[@class='f-col filter-scroll ng-star-inserted']//*[text()='Status']")
    protected WebElement statusFilterDS;
    @FindBy(xpath = "//*[@id=\"right-side-nav-1\"]/div/ng-component/pros-datascope-sidesheet/div/div[2]/div/div[2]/div[1]/lib-search/div/mat-icon[2]")
    protected WebElement crossIconSearchFilterDS;
    @FindBy(xpath = "//p[normalize-space()='Value']//following::input")
    protected WebElement typeToSearch;
    @FindBy(xpath = "(//div[@class='dropdown-options-inner-container scroll-container']/..//span[@class='mat-checkbox-inner-container'])[6]")
    protected WebElement systemCheckBox;
    @FindBy(xpath = "//img[@alt='company-logo']")
    protected WebElement closeDropDownPopUp;
    @FindBy(xpath = "//p[normalize-space()='Date Created']")
    protected WebElement DateCreated;
    @FindBy(xpath = "//p[normalize-space()='Automation number']")
    protected WebElement automationNumberInDatascope;
    @FindBy(xpath = "//span[contains(text(),'Week')]")
    protected WebElement week;
    @FindBy(xpath = "//label[@for='Last_4_Week-input']")
    protected WebElement last4Weeks;
    @FindBy(xpath = "//p[@class='base ng-star-inserted'][normalize-space()='Plant Data']")
    protected WebElement plantData;
    @FindBy(xpath = "//p[normalize-space()='Plant']")
    protected WebElement plant;
    @FindBy(xpath = "//p[normalize-space()='Operators']//following::input[@data-placeholder='Type to search'][1]")
    protected WebElement OperatorsField;
    @FindBy(xpath = "//span[normalize-space()='Range']")
    protected WebElement rangeOperator;
    @FindBy(xpath = "//span[normalize-space()='End with']")
    protected WebElement endWithOperator;
    @FindBy(xpath = "//mat-hint[normalize-space()='Hit enter to add a new value']/..//input[@aria-invalid='false']")
    protected WebElement valueFieldInDIWDatascope;
    @FindBy(xpath = "//div[contains(text(),'Overview')]")
    protected WebElement overviewInDiw;
    @FindBy(xpath = "//tbody/tr[1]/td[2]/lib-button-group[1]/ul[1]/li[1]/lib-button[1]/button[1]/span[1]/mat-icon[1]")
    protected WebElement ellipsisIconForDiwSchemaUnderOverview;
    @FindBy(xpath = "//button[normalize-space()='Delete']")
    protected WebElement deleteSchema;
    @FindBy(xpath = "//p[normalize-space()='Start']//following::input[@data-placeholder='Type to search'][1]")
    protected WebElement rangeStart;
    @FindBy(xpath = "//span[normalize-space()='PLANT 0001']")
    protected WebElement plant001;
    @FindBy(xpath = "//p[normalize-space()='Start']//following::input[@data-placeholder='Type to search'][2]")
    protected WebElement rangeEnd;
    @FindBy(xpath = "//span[normalize-space()='PLANT 0007']")
    protected WebElement plant007;
    @FindBy(xpath = "//lib-banner//div[@class='mdo-notice f-row mdo-notice-info'] | //lib-banner[@class='ng-star-inserted']//div[@class='mdo-notice f-row mdo-notice-info']")
    protected WebElement datascopeHeader;
    @FindBy(xpath = "//lib-button[@class='save-btn ng-star-inserted']//span[@class='mat-button-wrapper']")
    protected WebElement datascopeSaveBtn;
    @FindBy(xpath = "//input[@placeholder='Type rule name to add']")
    protected WebElement typeRuleNametoAddDropDown;
    @FindBy(xpath = "//*[@role='listbox']//*[text()=' ValidationRuleInDIW ']")
    protected WebElement optionDrpDownValidationRuleInDIW;
    @FindBy(xpath = "//p[normalize-space()='New business rule'] | //span[normalize-space()='New business rule']")
    protected WebElement newBusinessRule;
    @FindBy(xpath = "//input[@placeholder='Rule type'] | //p[contains(text(),'Rule type')]/..//..//input")
    protected WebElement ruleType;
    @FindBy(xpath = "//input[@placeholder='Rule type']//following::span[normalize-space()='Missing Rule']")
    protected WebElement missingRuleType;
    @FindBy(xpath = "//input[@data-placeholder='Type to search']")
    protected WebElement typeToSearchCategory;
    @FindBy(xpath = "//span[normalize-space()='Completeness'] | //p[contains(text(),'Category')]/..//..//input")
    protected WebElement completeness;
    @FindBy(xpath = "//input[@placeholder='Type field name to add'] | //p[contains(text(),'Rule name')]/..//..//..//input")
    protected WebElement typeRuleNameToAdd;
    @FindBy(xpath = "//input[@formcontrolname='fields']")
    protected WebElement fields;
    @FindBy(xpath = "//span[normalize-space()='Lab/Office']")
    protected WebElement LabField;
    @FindBy(xpath = "//span[normalize-space()='Error message']//following::input[@type='text']")
    protected WebElement errorMsg;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement businessRuleSaveBtn;
    @FindBy(xpath = "//div[@class='mat-slider-thumb']")
    protected WebElement thresholdSlider;
    @FindBy(xpath = "//div[@class='f-col']//div[@class='f-row slider-row']/..//p[normalize-space()='0%']")
    protected WebElement targetField;
    @FindBy(xpath = "//mat-sidenav//ng-component//div//div//div//div//div//div//div//p[contains(text(),'0%')]")
    protected WebElement targetFieldBR;
    @FindBy(xpath = "//span[normalize-space()='Business rule']")
    protected WebElement businessRuleFieldHeader;
    @FindBy(xpath = "//div[@class='f-row colunm-box rule-border-row']/..//div[@class='mat-slider-thumb']")
    protected WebElement businessRuleWeightageSlider;
    @FindBy(xpath = "//*[@id=\"right-side-nav\"]/div/ng-component/pros-schema-summary-sidesheet/div/div[2]/div/div/div[4]/div/lib-range-slider/div/mat-slider")
    protected WebElement slider;
    @FindBy(xpath = "(//pros-root[@class='default-theme']//div[7]/..//span[@class='mat-slide-toggle-thumb'])[1]")
    protected WebElement toggleForEqualWeightage;
    @FindBy(xpath = "//span[normalize-space()='Data scope']//following::input[@data-placeholder='Select a data scope']")
    protected WebElement selectDatascope;
    @FindBy(xpath = "(//p[normalize-space()='New data scope']/../../../..//div[@class='f-row'])[2]")
    protected WebElement selectCreatedDataScope;
    @FindBy(xpath = "//lib-button[@type='major']//span[contains(text(),'Check data')]")
    protected WebElement schemaRunCheckData;
    @FindBy(xpath = "//div[@role='button']//div[contains(text(),'Schema')]//following::p[1]")
    protected WebElement runningSchemaUnderOverview;
    @FindBy(xpath = "//body/div/div[@dir='ltr']/div/div[@role='menu']/div/lib-filter-dropdown/div/div/div/div/lib-filter-option[2]/div[1]/..//span[normalize-space()='Prospecta US Plant']")
    protected WebElement prospectaUsPlant;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data'] | //p[contains(text(),'Valuation Dat')]")
    protected WebElement valuationDataFilter;
    @FindBy(xpath = "//p[normalize-space()='Valuation Cat.']")
    protected WebElement valuationCat;
    @FindBy(xpath = "//lib-filter-option[1]//div[1]")
    protected WebElement newPurchase;
    @FindBy(xpath = "//p[normalize-space()='Division']")
    protected WebElement division;
    @FindBy(xpath = "//span[normalize-space()='Product Division 00']")
    protected WebElement ProductDivision00;
    @FindBy(xpath = "//span[normalize-space()='MRP Areas']")
    protected WebElement mrpAreas;
    @FindBy(xpath = "//span[contains(normalize-space(),'Filters check')]")
    protected WebElement schemaOutputHeader;
    @FindBy(xpath = "//button[@class='mdo-filter-pill selected']")
    protected WebElement errorRecordsCount;
    @FindBy(xpath = "//lib-chip[@label='Success']//button[@class='mdo-filter-pill']")
    protected WebElement successRecordsCount;
    @FindBy(xpath = "//lib-chip[@label='Corrections']//button[@class='mdo-filter-pill']")
    protected WebElement correctionsRecordCount;
    @FindBy(xpath = "//lib-chip[@label='Expired']//button[@class='mdo-filter-pill']")
    protected WebElement expiredRecordCount;
    @FindBy(xpath = "//lib-chip[@label='Skipped']//button[@class='mdo-filter-pill']")
    protected WebElement skippedRecordCount;
    @FindBy(xpath = "//button[@aria-label='Toggle Plant Data']")
    protected WebElement expandPlantDataFields;
    @FindBy(xpath = "//span[normalize-space()='Reorder Point']")
    protected WebElement reorderPointPlant;
    @FindBy(xpath = "//button[@aria-label='Toggle Valuation Data']")
    protected WebElement expandValuationDataFields;
    @FindBy(xpath = "//span[normalize-space()='Valuation Type']")
    protected WebElement valuationType;
    @FindBy(xpath = "//span[contains(normalize-space(),'Division is QC')]")
    protected WebElement Schemadatascope;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-cog']")
    protected WebElement cogView;
    @FindBy(xpath = "//input[@placeholder='Search columns']")
    protected WebElement cogSearchCloumns;
    @FindBy(xpath = "(//p[normalize-space()='Division']/../../..//span)[7]")
    protected WebElement divisionHeaderCogView;
    @FindBy(xpath = "//lib-button[@icon='times']//mat-icon[@role='img']")
    protected WebElement crossCogView;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveCogView;
    @FindBy(xpath = "//span[normalize-space()='Success']")
    protected WebElement successTab;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']")
    protected WebElement plantDataInDiw;
    @FindBy(xpath = "(//p[normalize-space()='Plant']/../../..//span)[7]")
    protected WebElement plantFromCog;
    @FindBy(xpath = "//p[normalize-space()='Valuation Data']")
    protected WebElement valuationDataInDiw;
    @FindBy(xpath = "(//p[normalize-space()='Valuation Cat.']/../../..//span)[7]")
    protected WebElement valuationCatFromCog;
    @FindBy(xpath = "//*[@id='matTable']/tbody/tr[1]")
    protected WebElement firstRowUnderTab;
    @FindBy(xpath = "(//div[@class='mdo-field-input'])[3]")
    protected WebElement Dsvalue;
    @FindBy(xpath = "//div[@class='dropdown-option text-overflow']")
    protected WebElement ProductDivision01;
    @FindBy(xpath = "(//div[@class='f-row f-justify-space-between w-100 ng-star-inserted'])[2]")
    protected WebElement Group1;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-cog mdo-icons mat-icon-no-color ng-star-inserted']")
    protected WebElement configicon;
    @FindBy(xpath = "(//p[normalize-space()='Short Description']/../../..//span)[7]")
    protected WebElement Shortdescccog;
    @FindBy(xpath = "//tr[1]//td[3]")
    protected WebElement Duprecord1;
    @FindBy(xpath = "//tr[2]//td[3]")
    protected WebElement Duprecord2;
    @FindBy(xpath = "//mat-list//mat-list-item[1]//span[1]//div[1]")
    protected WebElement duplicateGroups;
    @FindBy(xpath = "//div[@id='WACDialogTitlePanel']/div[text()='Message from Add-in: XFuse Qar']")
    protected WebElement importRecordWindowTextElement;
    @FindBy(xpath = "//*[@id='ImportButton']")
    protected WebElement importDataButtonOnOnlineExcel;
    @FindBy(xpath = "//input[@placeholder='Search filters']")
    protected WebElement searchInput;
    @FindBy(xpath = "//div[@id='owl-container']//iframe")
    protected WebElement boxIframe;
    @FindBy(xpath = "//h5[normalize-space()='Language Grid Value']//..//..//..//tr[1]//td[4]")
    protected WebElement valueOfLanguageFromLanguageGridTable;
    @FindBy(xpath = "//pros-count[@class='ng-star-inserted']//h5[@class='headingbase ng-star-inserted'][normalize-space()='Material Type']//..//..//..//h1")
    protected WebElement valueOfMaterialTypeMetricWidget;
    @FindBy(xpath = "//pros-count[@class='ng-star-inserted']//h5[@class='headingbase ng-star-inserted'][normalize-space()='Plant']//..//..//..//h1")
    protected WebElement valueOfPlantMetricWidget;
    @FindBy(xpath = "(//h5[@class='headingbase ng-star-inserted'][normalize-space()='Language grid Field'])//..//..//..//h1")
    protected WebElement valueOfLanguageGridMetricWidget;
    @FindBy(xpath = "//button[contains(text(),'Hierarchy_v7')]")
    protected WebElement hierarchyV7Flow;
    @FindBy(xpath = "(//mat-tree-node)[3]")
    protected WebElement plantCodeInprocessLog;
    @FindBy(xpath = "(//mat-tree-node)[5]")
    protected WebElement valuationCodeInProcessLog;
    @FindBy(xpath = "(//mat-tree-node)[7]")
    protected WebElement storageCodeInProcessLog;
    @FindBy(xpath = "//p[normalize-space()='Plant']//..//..//div//input")
    protected WebElement plantFieldOnTransactionPage;
    @FindBy(xpath = "//div[@class='f-row sub-modal-body']//lib-text-line")
    protected WebElement confirmationMsgForDeletePlant;
    @FindBy(xpath = "(//iframe[@title=\"Office Add-in XFuse Qar\"])[1]")
    protected WebElement boxIframeOnOnlineExcels;
    @FindBy(xpath = "//*[text()='Filter']")
    protected WebElement filterTextInImportWindow;
    @FindBy(xpath = "//td[@role='cell']//mat-icon[@fonticon='fa-arrow-up-right-from-square']")
    protected WebElement hersGridExpandPanel;
    @FindBy(xpath = "//*[@id='SendForCorrection']")
    protected WebElement sendForCorrectionIcon;
    @FindBy(xpath = "//*[text()='Reject task']")
    protected WebElement rejectTaskPopUp;
    @FindBy(xpath = "//*[text()='Send for correction to step']/../following-sibling::div/input")
    protected WebElement valueTextBoxSendForCorrectionStep;
    @FindBy(xpath = "//*[text()='Comments']/../../div/textarea")
    protected WebElement commentsBoxForRejectionReason;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement submitButtonInRejectTaskWindow;
    @FindBy(xpath = "//*[contains(text(),'and will be routed back to the selected step')]")
    protected WebElement sentForCorrectionRecordMessage;
    @FindBy(xpath = "//*[text()='Ok']/..")
    protected WebElement okButtonOnSentForCorrectionPopUps;
    @FindBy(xpath = "//button[normalize-space()='Daxe Validation Excel']")
    protected WebElement daxeValidationExcelFlow;
    @FindBy(xpath = "//*[text()=' Daxe Validation Excel ']")
    protected WebElement daxeValidationExcelInFlowScreen;
    @FindBy(xpath = "//tbody[@role='rowgroup']//tr[1]//td[5]//div//input")
    protected WebElement basicDataTextDescriptionFieldSummary;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Order Unit']/..//td)[2]")
    protected WebElement orderUnitB;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Order Unit']/..//td)[3]")
    protected WebElement orderUnitA;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Procurement Type']/../..//lib-text-line)[2]")
    protected WebElement procurementTypeBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Procurement Type']/../..//lib-text-line)[3]")
    protected WebElement procurementTypeAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Maximum Stock Level']/..//td)[2]")
    protected WebElement maxStockLevelBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Maximum Stock Level']/..//td)[3]")
    protected WebElement maxStockLevelAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Planned Delivery Time']/..//td)[2]")
    protected WebElement plannedDeliveryTimeBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Planned Delivery Time']/..//td)[3]")
    protected WebElement plannedDeliveryTimeAfter;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Storage Bin']/../..//lib-text-line)[2]")
    protected WebElement storageBinBefore;
    @FindBy(xpath = "(//table[@role='table']//lib-text-line[.='Storage Bin']/../..//lib-text-line)[3]")
    protected WebElement storageBinAfter;
    @FindBy(xpath = "//div//lib-text-line//p[contains(text(),'HERS Material Grid')]")
    protected WebElement hersMaterialGridViewChanges;
    @FindBy(xpath = "(//td[normalize-space()='Manufacturer']/..//td)[2]")
    protected WebElement hersGridManufacturerBefore;
    @FindBy(xpath = "(//td[normalize-space()='Manufacturer']/..//td)[3]")
    protected WebElement hersGridManufacturerAfter;
    @FindBy(xpath = "(//td[normalize-space()='Manufacturer Part Number (Hers)']/..//td)[2]")
    protected WebElement hersGridManPartNumBefore;
    @FindBy(xpath = "(//td[normalize-space()='Manufacturer Part Number (Hers)']/..//td)[3]")
    protected WebElement hersGridManPartNumAfter;
    @FindBy(xpath = "//button[normalize-space()='Sequential flow Excel']")
    protected WebElement sequentialFlowExcel;
    @FindBy(xpath = "(//td[@role='cell']//div//div//lib-input//div//input)[1]")
    protected WebElement mfpnHers;
    @FindBy(xpath = "(//td[@role='cell']//div//div//lib-input//div//input)[3]")
    protected WebElement mfHers;
    @FindBy(xpath = "//lib-text-line[@type='base']//p[normalize-space()='Header Data']")
    protected WebElement goToHeaderData;
    @FindBy(xpath = "//button[normalize-space()='DecisionTableAutomation']")
    protected WebElement Decisiontableautomation;
    @FindBy(xpath = "//p[normalize-space()='Material is Configurable']")
    protected WebElement Matisconfigurable;
    @FindBy(xpath = "(//span[normalize-space()='Created'])[1]")
    protected WebElement statusCreated;
    @FindBy(xpath = "(//th[@role='columnheader'][normalize-space()='Material Type'])[2]//..//..//..//td[1] | (//th[@role='columnheader'][normalize-space()='Material Type'])//..//..//..//td[1]")
    protected WebElement valueOfMaterialTypeTabularView;
    @FindBy(xpath = "(//th[@role='columnheader'][normalize-space()='Material Type'])[2]//..//..//..//td[2] | (//th[@role='columnheader'][normalize-space()='Material Type'])//..//..//..//td[2]")
    protected WebElement totalValueOfMaterialTypeTabularView;
    @FindBy(xpath = "(//th[normalize-space()='Plant'])[1]//..//..//..//td[1]")
    protected WebElement valueOfPlantTabularView;
    @FindBy(xpath = "(//th[normalize-space()='Plant'])[1]//..//..//..//td[2]")
    protected WebElement totalValueOfPlantTabularView;
    @FindBy(xpath = "(//th[normalize-space()='Language'])[1]//..//..//..//td[1]")
    protected WebElement valueOfLanguageTabularView;
    @FindBy(xpath = "(//th[normalize-space()='Language'])[1]//..//..//..//td[2]")
    protected WebElement totalValueOfLanguageTabularView;
    @FindBy(xpath = "//span[contains(text(),' Dynamic')]/..")
    protected WebElement dynamicFilter;
    @FindBy(xpath = "//span[contains(text(),'Download as copy')]")
    protected WebElement downloadAsCopy;
    @FindBy(xpath = "//*[text()='Downloading records as copy']")
    protected WebElement downloadProgressBar;
    @FindBy(xpath = "//*[contains(text(),'Record processed')]")
    protected WebElement downloadRecordMessage;
    @FindBy(xpath = "//input[@placeholder='Select class']")
    protected WebElement classAtSummary;

    /*
     * TC-771
     */
    @FindBy(xpath = "(//iframe[@title='Office Add-in XFuse Qar'])[1]")
    protected WebElement importDataPopupFrame;
    @FindBy(xpath = "//h4[text()='Filter']")
    protected WebElement filterHeaderInExcel;
    @FindBy(xpath = "//input[@data-placeholder='Search filters']")
    protected WebElement searchFilterFieldInExcel;
    @FindBy(xpath = "(//p[text()='Status'])[1]")
    protected WebElement statusFilterExcel;
    @FindBy(xpath = "//span[contains (text(), 'System')]")
    protected WebElement systemOptionFilterExcel;
    @FindBy(xpath = "//p[text()='Excel Automation']")
    protected WebElement excelAutomationOptionInExcel;
    @FindBy(xpath = "//span[contains (text(),' Dynamic')]")
    protected WebElement dynamicExceluatomationOptionInExcel;
    @FindBy(xpath = "//span[text()='Download as copy']")
    protected WebElement downloadAsCopyButtonInExcel;
    @FindBy(xpath = "//p[text()='Downloading records as copy']")
    protected WebElement downloadingRecordsAsCopyTitleInExcel;
    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[3]/div/div[5]/div[3]/lib-label/span")
    protected WebElement approverStatusInCaseOfDoubleIntegration;
    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[3]/div/div[4]/lib-text-line[2]/p")
    protected WebElement approverStepInCaseOfDoubleIntegration;
    @FindBy(xpath = "//p[normalize-space()='Language Grid']")
    protected WebElement languageGridViewChanges;
    @FindBy(xpath = "(//td[@role='cell']//mat-icon[@role='img'])[2]")
    protected WebElement enLangGridExpand;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Description']/..//td)[2]")
    protected WebElement materialDescBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Material Description']/..//td)[3]")
    protected WebElement materialDescAfter;
    @FindBy(xpath = "(//p[.='Initiator']/../../../..//p[.=' View changes '])[1]")
    protected WebElement viewChangesInitiator;
    @FindBy(xpath = "//lib-button[@libtooltip='View characteristic changes']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//span//mat-icon[@role='img']")
    protected WebElement openClassificationDataChangesInViewChanges;
    @FindBy(xpath = "//*[text()=' Duplicate Warning Excel ']")
    protected WebElement duplicateWarningExcelInFlowScreen;
    @FindBy(xpath = "//*[text()=' Duplicate Error Excel ']")
    protected WebElement duplicateErrorExcelInFlowScreen;
    @FindBy(xpath = "(//*[text()=' DescriptionRuleIntegration Excel '])[1]")
    protected WebElement descriptionRuleIntegrationExcelFlow;
    @FindBy(xpath = "//td[contains(text(),'en')]/..//td//mat-icon")
    protected WebElement actionForEnglishDescChange;
    @FindBy(xpath = "//td[contains(text(),'de')]/..//td//mat-icon")
    protected WebElement actionForGermanDescChange;
    @FindBy(xpath = "//td[contains(text(),'es')]/..//td//mat-icon")
    protected WebElement actionForSpanishDescChange;
    @FindBy(xpath = "//td[normalize-space()='sv']/..//td//mat-icon")
    protected WebElement actionForSwedishDescChange;
    @FindBy(xpath = "//td[contains(text(),'pl')]/..//td//mat-icon")
    protected WebElement actionForPolishDescChange;
    @FindBy(xpath = "//td[normalize-space()='es']/..//td//mat-icon")
    protected WebElement actionForSpanishLongDescChange;
    @FindBy(xpath = "//*[text()=' Class type excel ']")
    protected WebElement classTypeExcelFlow;
    @FindBy(xpath = "//button[normalize-space()='ClassTypeExcel']")
    protected WebElement classTypeExcelFlowButton;
    @FindBy(xpath = "//div[@class='mdo-field-input chip-input']//textarea")
    protected WebElement textareaSapNumber;
    @FindBy(xpath = "//span[normalize-space()='Download']")
    protected WebElement downloadInExcel;
    @FindBy(xpath = "//*[text()='Downloading records']")
    protected WebElement downloadProgressBarForDownload;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Availibility Check']/..//td)[2]")
    protected WebElement availibilityCheckBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Availibility Check']/..//td)[3]")
    protected WebElement availibilityCheckAfter;
    @FindBy(xpath = "((//p[@class='base no-wrap ng-star-inserted'][normalize-space()='dropdownsyn@yopmail.com'])[1]//..//..//..//..//p)[1]")
    protected WebElement recordNumberOfSyncedRecord;
    @FindBy(xpath = "((//p[@class='base no-wrap ng-star-inserted'][normalize-space()='dropdownsyn@yopmail.com'])[1]//..//..//..//..//p)[7]")
    protected WebElement sapNumberValue;
    @FindBy(xpath = "//button[normalize-space()='Quick Integration']")
    protected WebElement quickIntegrationFlow;
    @FindBy(xpath = "//span[normalize-space()='EN -- English'] | //span[normalize-space()='EN -- ENGLISH']")
    protected WebElement englishLanguage;
    @FindBy(xpath = "//div[@id='FLD_050821307']//div[@class='ql-editor'] | (//div[@class='ql-editor'])[3]//p")
    protected WebElement materialDescField;
    @FindBy(xpath = "(//div[@class='ql-editor ql-blank'])[2]//p | (//div[@class='ql-editor ql-blank'])[1]//p")
    protected WebElement materialDescFieldBlank;

    /*
     * Packages
     */
    @FindBy(xpath = "//p[normalize-space()='Packages']")
    protected WebElement packagesSetting;
    @FindBy(xpath = "//span[normalize-space()='New package']")
    protected WebElement newPackagesButton;
    @FindBy(xpath = "//button[normalize-space()='Build your own']")
    protected WebElement buildYourOwnPackagesOption;
    @FindBy(xpath = "//h4[text()='New package']//..//..//..//input")
    protected WebElement searchPackages;
    @FindBy(xpath = "(//h4[normalize-space()='Packages']//ancestor::div//input[@data-placeholder='Search'])[2]")
    protected WebElement searchPackagesOtherTenant;
    @FindBy(xpath = "(//h4[text()='Packages'])[2]//..//..//..//..//..//div//input")
    protected WebElement searchExploreConekthub;
    @FindBy(xpath = "//mark[normalize-space()='PackageTest']")
    protected WebElement packageTestOption;
    @FindBy(xpath = "//p[contains(text(),'Drag and drop business objects here to define the ')]")
    protected WebElement dragNDropSection;
    @FindBy(xpath = "//p[normalize-space()='Material Master']")
    protected WebElement materialMasterOption;
    @FindBy(xpath = "//p[normalize-space()='PackageForm']")
    protected WebElement packageFormOption;
    @FindBy(xpath = "//p[normalize-space()='UDR with uniqueness']")
    protected WebElement udrWithUniqOption;
    @FindBy(xpath = "//p[normalize-space()='Header to Plant']")
    protected WebElement headerToPlantOption;
    @FindBy(xpath = "//p[normalize-space()='Package name']//..//..//..//input | //p[normalize-space()='Package name']/ancestor::div//input[contains(@aria-required,'true')]")
    protected WebElement inputPackageName;
    @FindBy(xpath = "//pros-package[@class='ng-star-inserted']//span[normalize-space()='Save']")
    protected WebElement savePackage;
    @FindBy(xpath = "//h4[normalize-space()='Roles and permissions']//..//..//..//lib-search//input")
    protected WebElement searchInputRolesAndPermission;
    @FindBy(xpath = "(//input[@data-placeholder='Search'])[2] | //input[@data-placeholder='Search']")
    protected WebElement searchInputPackages;
    @FindBy(xpath = "//ancestor::*/lib-search[@class='lib-search']//input")
    protected WebElement searchFieldPackages;
    @FindBy(xpath = "//button[normalize-space()='Publish to library']")
    protected WebElement publishToLibrary;
    @FindBy(xpath = "//h4[normalize-space()='Settings']//..//..//mat-icon | //lib-button[@icon='times']//mat-icon")
    protected WebElement closeSettings;
    @FindBy(xpath = "//span[@class='mdo-label mdo-label-info'][text()=' Running ']")
    protected WebElement runningJobStatus;
    @FindBy(xpath = "//button[normalize-space()='Explore ConnektHub'] | //button[normalize-space()='Explore Connekthub']")
    protected WebElement exploreConnectHubOption;
    @FindBy(xpath = "//span[normalize-space()='Get']")
    protected WebElement getButton;
    @FindBy(xpath = "//p[contains(text(),'You are about to import')]")
    protected WebElement importMessagePopup;
    @FindBy(xpath = "//p[normalize-space()='Package has been imported successfully.']")
    protected WebElement successImportedMessage;
    @FindBy(xpath = "//h4[@class='leading no-wrap ng-star-inserted'][normalize-space()='Packages']//..//..//..//..//mat-icon")
    protected WebElement closePackagesPage;

    /*
     * Confirm Button
     */
    @FindBy(xpath = "//p[normalize-space()='Business rules']")
    protected WebElement businessRulesTab;
    @FindBy(xpath = "//p[normalize-space()='Header to Plant']")
    protected WebElement headerToPlatRule;
    @FindBy(xpath = "//p[normalize-space()='UDR with uniqueness']")
    protected WebElement udrRule;
    @FindBy(xpath = "//p[normalize-space()='UDR with uniqueness']//..//..//..//..//td[8]//p")
    protected WebElement modifiedDateRule;
    @FindBy(xpath = "//span[normalize-space()='New role']")
    protected WebElement newRoleButton;
    @FindBy(xpath = "//p[normalize-space()='Role name']//..//..//..//input")
    protected WebElement roleNameInput;
    @FindBy(xpath = "//p[normalize-space()='Details']//..//..//..//input")
    protected WebElement detailsInput;
    @FindBy(xpath = "//td[normalize-space()='Display Email Logs']//..//label")
    protected WebElement displayEmailLogsCheckbox;
    @FindBy(xpath = "//td[normalize-space()='Manage Jobs']//..//label//span//input")
    protected WebElement manageJobsCheckbox;
    @FindBy(xpath = "//input[@placeholder='Search privileges']")
    protected WebElement searchPrivileges;
    @FindBy(xpath = "//mat-icon[normalize-space()='arrow_drop_down']")
    protected WebElement expandSelectedCheckbox;
    @FindBy(xpath = "//span[contains (text(),' Display Job Log')]")
    protected WebElement displayJobLogOption;
    @FindBy(xpath = "//div[normalize-space()='Display Job Log']")
    protected WebElement displayJobLogVerif;
    @FindBy(xpath = "//div[normalize-space()='Schedule Job']")
    protected WebElement scheduleJobOptionVerif;
    @FindBy(xpath = "//span[contains (text(),' Schedule Job')]")
    protected WebElement scheduleJobOption;
    @FindBy(xpath = "//span[contains (text(),' Cancel Job')]")
    protected WebElement cancelJobOption;
    @FindBy(xpath = "//span[contains (text(),' Re-Process Job')]")
    protected WebElement reProcessJobOption;

    @FindBy(xpath = "//td[@role='cell']//lib-button[@type='plain']")
    protected WebElement firstActionIconForRoles;
    @FindBy(xpath = "//h4[normalize-space()='Edit role']//..//..//..//..//mat-icon")
    protected WebElement crossIconEditRole;
    @FindBy(xpath = "//td[normalize-space()='Display System Logs']//..//label")
    protected WebElement displaySystemLogsCheckbox;
    @FindBy(xpath = "//h4[normalize-space()='New role']//..//..//button | (//span[normalize-space()='Save'])[2]")
    protected WebElement saveRole;
    @FindBy(xpath = "//button[normalize-space()='Duplicate rule with Ignore word']")
    protected WebElement duplicateCheckIgnoreWord;
    @FindBy(xpath = "//td[normalize-space()='100 %']")
    protected WebElement duplicateFirstPerc;
    @FindBy(xpath = "//td[normalize-space()='98 %']")
    protected WebElement duplicateSecondPerc;
    @FindBy(xpath = "//td[normalize-space()='50 %']")
    protected WebElement duplicateWarningPerc;
    @FindBy(xpath = "//button[normalize-space()='Ignore word platform object']")
    protected WebElement flowIgnoreWordforPlatformObject;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-share-alt']")
    protected WebElement shareIcon;
    @FindBy(xpath = "//button[normalize-space()='Send via email']")
    protected WebElement sendViaEmailOption;
    @FindBy(xpath = "//p[contains (text(),'Add myself')]")
    protected WebElement addMySelfLinkText;
    @FindBy(xpath = "//input[@placeholder='Subject']")
    protected WebElement subjectTextField;
    @FindBy(xpath = "//textarea[@placeholder='Message']")
    protected WebElement messageTextField;
    @FindBy(xpath = "//span[normalize-space()='PDF']")
    protected WebElement pdfOption;
    @FindBy(xpath = "//span[normalize-space()='Send']")
    protected WebElement sendButton;
    @FindBy(xpath = "//div[@class='fl pjs yscrollbar']//span[1]")
    protected WebElement hierarchyWorkflowPdf;
    @FindBy(xpath = "//div[@class='mdo-notice f-row mdo-notice-success']")
    protected WebElement successMessage;
    @FindBy(xpath = "(//*[text()=' Automation number ']/../../..)//*[contains(@class,'mat')]")
    protected WebElement automationNumberTextArea;
    @FindBy(xpath = "//*[text()='Download']")
    protected WebElement downloadOnImportIcon;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='External Material Group (H)']/..//td)[2]")
    protected WebElement extMaterialGrpBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='External Material Group (H)']/..//td)[3]")
    protected WebElement extMaterialGrpAfter;
    @FindBy(xpath = "//button[normalize-space()='Hierarchy8 Excel']")
    protected WebElement hierarchy8ExcelFlow;
    @FindBy(xpath = "//p[contains(text(),'Planning Cycle')]//..//..//..//input")
    protected WebElement planningCycleInputField;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Valuation Dummy']/..//td)[2]")
    protected WebElement valDummyBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Valuation Dummy']/..//td)[3]")
    protected WebElement valDummyAfter;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Storage Bin']/..//td)[2]")
    protected WebElement stoBinBefore;
    @FindBy(xpath = "(//tbody[@role='rowgroup']//tr//td[normalize-space()='Storage Bin']/..//td)[3]")
    protected WebElement stoBinAfter;
    @FindBy(xpath = "//p[normalize-space()='N.A']")
    protected WebElement plantNA;
    @FindBy(xpath = "//p[normalize-space()='A002']")
    protected WebElement plantA002Header;
    @FindBy(xpath = "//button[normalize-space()='Hierarchy9 Excel']")
    protected WebElement hierarchy9ExcelFlow;
    @FindBy(xpath = "//button[normalize-space()='Hierarchy7 Excel']")
    protected WebElement hierarchy7ExcelFlow;
    @FindBy(xpath = "//button[normalize-space()='Hierarchy1 Excel']")
    protected WebElement hierarchy1ExcelFlow;
    @FindBy(xpath = "(//p[normalize-space()='A002']//..//..//mat-icon)[1]")
    protected WebElement plantA002ExpandIcon;
    @FindBy(xpath = "//button[normalize-space()='Hierarchy4 Excel']")
    protected WebElement hierarchy4ExcelFlow;
    @FindBy(xpath = "//p[normalize-space()='Configuration Tenant']")
    protected WebElement configurationTenantOption;

    @FindBy(xpath = "//lib-text-line[normalize-space()='dropdown at header1']/../..//mat-icon[@role='img']")
    protected WebElement clickOndropdownAtHeader1;

    @FindBy(xpath = "//lib-text-line[normalize-space()='dropdown at header2']/../..//mat-icon[@role='img']")
    protected WebElement clickOndropdownAtHeader2;

    @FindBy(xpath = "(//h4[normalize-space()='List values']/../..//mat-icon[@role='img'])[2]")
    protected WebElement listValuesEllipsisIcon;

    @FindBy(xpath = "//label[normalize-space()='Import values']")
    protected WebElement importValues;

    @FindBy(xpath = "//span[normalize-space()='New field']")
    protected WebElement newField;

    @FindBy(xpath = "//p[normalize-space()='List']")
    protected WebElement listTypeField;

    @FindBy(xpath = "//input[@placeholder='Description of field'] | //input[@placeholder='Description of Field']")
    protected WebElement enterFieldName;

    @FindBy(xpath = "(//*[@type='file'])[2]")
    protected WebElement fileUploadImportListValues;

    @FindBy(xpath = "//h4[normalize-space()='List values']/../../../lib-button//mat-icon")
    protected WebElement listValuesCrossIcon;

    @FindBy(xpath = "//span[text() = ' Multi select '] | //span[contains(.,'Multi select')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement multiSelectToggle;

    @FindBy(xpath = "//p[normalize-space()='Table']")
    protected WebElement tableField;

    @FindBy(xpath = "//lib-text-line[contains(text(), 'dropdownGrid')]")
    protected WebElement dropDownGrid;

    @FindBy(xpath = "//span[text() =' Critical data element ']")
    protected WebElement cdeToggle;

    @FindBy(xpath = "//lib-text-line[contains(text(), 'dropdownGrid')]/../../following-sibling::div//mat-card[1]")
    protected WebElement expandGridFields1;

    @FindBy(xpath = "//lib-text-line[contains(text(), 'dropdownGrid')]/../../following-sibling::div//mat-card[2]")
    protected WebElement expandGridFields2;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Header Data']/../../../../following-sibling::div//mat-expansion-panel-header")
    protected WebElement hierarchy1;

    @FindBy(xpath = "//span[contains (text(),'Fields updated successfully')]")
    protected WebElement fieldsUpdatedSuccessfully;

    @FindBy(xpath = "//span[text() =' Key field ']")
    protected WebElement keyField;

    @FindBy(xpath = "//p[normalize-space()='Classification']")
    protected WebElement classificationButton;

    @FindBy(xpath = "//div[@id='target_form_tab_0']")
    protected WebElement formDragSection1;

    @FindBy(xpath = "//div[@id='target_form_tab_1']")
    protected WebElement formDragSection2;

    @FindBy(xpath = "//span[contains(text(),'Save')]")
    protected WebElement saveFormButton;

    @FindBy(xpath = "//p[normalize-space()='Section']")
    protected WebElement sectionForm;

    @FindBy(xpath = "//div[@id='tabs_list'and @class='cdk-drop-list f-col field-list-container']")
    protected WebElement formDragSpace;

    @FindBy(xpath = "//div[normalize-space()='Key field Hierarchy'and @class='task-search-list-drag-el flex']")
    protected WebElement keyFieldHierarchy;

    @FindBy(xpath = "//h4[normalize-space()='dropdown upload']/../..//mat-icon")
    protected WebElement crossForms;

    @FindBy(xpath = "//span[contains(text(),'153')]")
    protected WebElement dropdownValue153;

    @FindBy(xpath = "//span[contains(text(),'154')]")
    protected WebElement dropdownValue154;

    @FindBy(xpath = "//span[contains(text(),'155')]")
    protected WebElement dropdownValue155;

    @FindBy(xpath = "//span[contains(text(),'156')]")
    protected WebElement dropdownValue156;

    @FindBy(xpath = "//span[contains(text(),'157')]")
    protected WebElement dropdownValue157;

    @FindBy(xpath = "//span[contains(text(),'158')]")
    protected WebElement dropdownValue158;

    @FindBy(xpath = "//span[normalize-space()='Add record']")
    protected WebElement addGridRecord;

    @FindBy(xpath = "//p[contains(text(),'dropdownAtGrid')]/../following-sibling::pros-form-view-dropdown//input")
    protected WebElement firstGridField;

    @FindBy(xpath = "//p[contains(text(),'Hierarchy 1')]/../following-sibling::lib-button//mat-icon")
    protected WebElement hierarchy1Button;

    @FindBy(xpath = "//p[contains(text(),'001 -- Keyfield1')]/../following-sibling::div//mat-icon")
    protected WebElement keyField1;

    @FindBy(xpath = "//lib-text-line[contains(text(), 'dropdownGrid')]/../../following-sibling::div//mat-card//h4")
    protected WebElement entergridField1;

    // Types of fields

    @FindBy(xpath = "//p[normalize-space()='Text']")
    protected WebElement textField;

    @FindBy(xpath = "//p[normalize-space()='Radio']")
    protected WebElement radioField;

    @FindBy(xpath = "//p[normalize-space()='URL']")
    protected WebElement uRLField;

    @FindBy(xpath = "//p[normalize-space()='List']")
    protected WebElement listField;

    @FindBy(xpath = "//p[normalize-space()='Checkbox']")
    protected WebElement checkBoxField;

    @FindBy(xpath = "//p[normalize-space()='Date']")
    protected WebElement dateField;

    @FindBy(xpath = "//p[normalize-space()='Time']")
    protected WebElement timeField;

    @FindBy(xpath = "//p[normalize-space()='Date and Time']")
    protected WebElement dateAndTimeField;

    @FindBy(xpath = "//p[normalize-space()='Attachment']")
    protected WebElement attachmentField;

    @FindBy(xpath = "//p[normalize-space()='Rich Text Editor']")
    protected WebElement richTextEditorField;

    @FindBy(xpath = "//p[normalize-space()='Email']")
    protected WebElement emailField;

    @FindBy(xpath = "//p[normalize-space()='Activate/Deactivate']")
    protected WebElement actDeactField;

    @FindBy(xpath = "//p[normalize-space()='Dataset Reference']")
    protected WebElement datasetRefField;

    @FindBy(xpath = "//span[normalize-space()='Uploaded succesfully']")
    protected WebElement UploadedSucessfully;


    // Create New Tenant
    @FindBy(xpath = "//div[contains(text(),'Tenant management')]")
    protected WebElement tenantManagement;
    @FindBy(xpath = "//span[normalize-space()='New tenant']")
    protected WebElement newTenant;
    @FindBy(xpath = "//p[normalize-space()='Tenant name']/../../following-sibling::div//input")
    protected WebElement tenantName;
    @FindBy(xpath = "//p[normalize-space()='Location*']/../following-sibling::div/input")
    protected WebElement locationTenant;
    @FindBy(xpath = "//span[normalize-space()='Fuse QA']")
    protected WebElement fuseQA;
    @FindBy(xpath = "//span[@class='filter-value'][normalize-space()='English']//..//..//..//input")
    protected WebElement languageTenant;
    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Spanish']")
    protected WebElement spanish;
    @FindBy(xpath = "//span[@class='mat-button-wrapper'][normalize-space()='Create']")
    protected WebElement createTenant;
    @FindBy(xpath = "//span[contains(text(),'Successfully saved!')]")
    protected WebElement sucessfullySavedPopup;
    //Language&format
    @FindBy(xpath = "//div[contains(text(),'Language & format')]")
    protected WebElement languageandFormat;
    @FindBy(xpath = "//p[normalize-space()='Language']/..//following-sibling::div//input")
    protected WebElement languageDropdown;
    @FindBy(xpath = "//span[normalize-space()='Spanish']")
    protected WebElement spanishLanguageDropdown;


    /*
     * Default and restriction form
     */
    @FindBy(xpath = "//p[normalize-space()='Default and restriction']")
    protected WebElement defaultAndRestrictionOption;
    @FindBy(xpath = "//div//h4[text()='Forms']/following::div/input")
    protected WebElement searchInForms;
    @FindBy(xpath = "(//input[@data-placeholder='Search'])[3] | //h4[normalize-space()='Applicable field values']/following::input[@data-placeholder='Search']")
    protected WebElement searchInApplicableField;
    @FindBy(xpath = "(//tbody/tr[1]/td[1]//..//button//span//mat-icon)[2]")
    protected WebElement actionIConForDefaultAndRestrictionForm;
    @FindBy(xpath = "//button[normalize-space()='Defaults and restrictions']")
    protected WebElement dropValueForDefaultAndRestriction;
    @FindBy(xpath = "//mark[normalize-space()='Lab/Office']")
    protected WebElement labOfficeFieldForDR;
    @FindBy(xpath = "//p[normalize-space()='Restrictive value']")
    protected WebElement restrictiveValue;
    @FindBy(xpath = "//p[normalize-space()='Default value']")
    protected WebElement defaultValue;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Restrictive value']/following-sibling::div//input | //lib-text-line[normalize-space()='Restrictive value']/following::div[@class='mat-menu-trigger mdo-field-input']")
    protected WebElement restrictiveValueTypeToSearch;
    @FindBy(xpath = "//span[normalize-space()='Laboratory 1'] | //span[contains(text(),'Laboratory 1')]")
    protected WebElement laboratory1Option;
    @FindBy(xpath = "//span[normalize-space()='QA'] | //span[contains(text(),'QA')]")
    protected WebElement qaOption;
    @FindBy(xpath = "//span[normalize-space()='No planning'] | //span[contains(text(),'No planning')]")
    protected WebElement noPlanningOption;
    @FindBy(xpath = "//span[normalize-space()='Plant engin./construction']")
    protected WebElement plantEngineOption;
    @FindBy(xpath = "//span[normalize-space()='Significant Material'] | //span[contains(text(),'Significant Material')]")
    protected WebElement significantMaterialOption;
    @FindBy(xpath = "//span[normalize-space()='1/minute']")
    protected WebElement productionUnitOption;
    @FindBy(xpath = "//span[@class='mat-simple-snack-bar-content']")
    protected WebElement SuccessMessage;
    @FindBy(xpath = "//lib-text-line[normalize-space()='Default value']/following-sibling::div//input")
    protected WebElement defaultValueTypeToSearch;
    @FindBy(xpath = "(//lib-button[@icon='times'])[2]")
    protected WebElement crossIconApplicationFieldValue;
    @FindBy(xpath = "//button[normalize-space()='Default and restriction']")
    protected WebElement defaultRescritionOption;
    @FindBy(xpath = "(//lib-text-line[text()='Lab/Office']//..//mat-icon)[2]")
    protected WebElement crossIconForLabOffice;
    @FindBy(xpath = "(//lib-text-line[text()='Volume unit']//..//mat-icon)[2]")
    protected WebElement crossIconForVolUnit;
    @FindBy(xpath = "(//lib-text-line[text()='Industry Sector']//..//mat-icon)[2]")
    protected WebElement crossIconForIndustrySector;
    @FindBy(xpath = "(//lib-text-line[text()='MRP Type']//..//mat-icon)[2]")
    protected WebElement crossIconForMRPType;
    @FindBy(xpath = "(//lib-text-line[text()='Production Unit']//..//mat-icon)[2]")
    protected WebElement crossIconForProductionUnit;
    @FindBy(xpath = "(//lib-text-line[text()='ABC Indicator']//..//mat-icon)[2]")
    protected WebElement crossIconForABCIndicator;
    @FindBy(xpath = "//mark[normalize-space()='Production Unit']")
    protected WebElement applicableFieldProductionUnit;
    @FindBy(xpath = "//mark[normalize-space()='Industry Sector']")
    protected WebElement applicableFieldIndustrySector;
    @FindBy(xpath = "//mat-tree-node[@class='mat-tree-node cdk-tree-node absolute-child ng-star-inserted']")
    protected WebElement applicableFieldLabOffice;
    @FindBy(xpath = "//mat-tree-node[3]//lib-text-line[2]")
    protected WebElement applicableFieldMRPType;
    @FindBy(xpath = "//mat-tree-node[3]//lib-text-line[2]")
    protected WebElement applicableFieldABCIndicator;
    @FindBy(xpath = "//mat-tree-node[@class='mat-tree-node cdk-tree-node absolute-child ng-star-inserted']//lib-text-line[@type='base']")
    protected WebElement applicableFieldVolumeUNit;
    @FindBy(xpath = "//input[@class='mat-input-element mat-form-field-autofill-control ng-pristine ng-valid cdk-text-field-autofill-monitored ng-touched']")
    protected WebElement searchFlowName;

    /*
     * External validation locators
     */

    @FindBy(xpath = "//div//p[contains(text(),'External Validation Rule')]//..//..//..//div//input")
    protected WebElement externalValidationInputField;
    @FindBy(xpath = "//div//p[contains(text(),'Volume unit is Liter')]//..//..//..//div//input")
    protected WebElement volumeUnitInputField1;

    @FindBy(xpath = "//button[normalize-space()='Flow With Rejection']")
    protected WebElement flowWithRejectionTest;

    @FindBy(xpath = "//span[contains(text(),'Matrix Automate Ext. val')]")
    protected WebElement materialAutomateExtAutomationOption;

    @FindBy(xpath = "(//input[@data-placeholder='Search by record number'] | //input[@type='text'])[4]")
    protected WebElement runViaFilterDqSearch;

    @FindBy(xpath = "//pros-builder//h4[contains (text(), 'External Validation Automate')]")
    protected WebElement externalValidationDashboard;

    @FindBy(xpath = "//p[contains (text(), 'External Validation Automate')]")
    protected WebElement externalValidationOption;

    @FindBy(xpath = "(//mat-card-content//..//table)[3]//tr[2]//th[3]//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement dashBoardObjeNumberSearch;

    @FindBy(xpath = "//div[@class='mdo-field-input f-row text-area']//input[@aria-required='false']")
    protected WebElement inputObjectNumber;
    @FindBy(xpath = "//lib-button[@class='action-button ng-star-inserted']//span[@class='mat-button-wrapper']")
    protected WebElement applyOBJNumber;

    @FindBy(xpath = "//mat-card-content//..//table//tbody")
    protected WebElement dashBoardTableBody;

    @FindBy(xpath = "//div[@class='scroll-container']")
    protected WebElement scrollLstContainer;

    @FindBy(xpath = "(//mat-icon[@role='img'][contains(.,'ellipsis-h')])[3] | (//td[@role='cell']//lib-button[@type='plain']//span[@class='mat-button-wrapper'])")
    protected WebElement ellipsisEditDQMatrix;

    @FindBy(xpath = "//div[@class='f-col table-content']//tr//td[5]")
    protected List<WebElement> errorMessagesWebElements;

    @FindBy(xpath = "//div[@class='f-col table-content']//tr//td[8]//span")
    protected List<WebElement> errorColumnsWebElements;
    /*
     * Business rule
     */
    @FindBy(xpath = "//span[normalize-space()='New business rule']")
    protected WebElement businessRuleCreate;
    @FindBy(xpath = "//input[@placeholder='Rule type']//following::span[normalize-space()='Lookup Rule']")
    protected WebElement lookupRuleFilter;
    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveButtonNBR;
    @FindBy(xpath = "//lib-text-line//p[text()='Rule type']")
    protected WebElement labelRuleType;
    @FindBy(xpath = "//span[normalize-space()='Category']")
    protected WebElement labelCategory;
    @FindBy(xpath = "//lib-text-line//p[text()='Rule name (Description)']")
    protected WebElement labelRuleNameDesc;
    @FindBy(xpath = "//span[normalize-space()='Fields']")
    protected WebElement labelFields;
    @FindBy(xpath = "//span[normalize-space()='Error message']")
    protected WebElement labelErrMessage;
    @FindBy(xpath = "//lib-text-line//p[text()='Lookup type']")
    protected WebElement labelLookupType;
    @FindBy(xpath = "//lib-text-line//p[text()='Lookup type']//..//..//div[@class='f-col mdo-field mdo-disabled']")
    protected WebElement lookupTypeValue;
    @FindBy(xpath = "//lib-text-line//p[text()='Dataset']")
    protected WebElement labelDataset;
    @FindBy(xpath = "//input[@placeholder='Type the dataset name to add a lookup rule']")
    protected WebElement typeDataset;
    @FindBy(xpath = "//span[normalize-space()='Material Type']")
    protected WebElement fieldMaterialType;
    @FindBy(xpath = "//lib-text-line//p[text()='When']")
    protected WebElement labelWhen;
    @FindBy(xpath = "//lib-text-line//p[text()='Then']")
    protected WebElement labelThen;
    @FindBy(xpath = "(//lib-text-line//p[text()='When']//..//..//..//button)")
    protected WebElement whenPlusIcon;
    @FindBy(xpath = "(//lib-text-line//p[text()='When']//..//..//..//button)[4]")
    protected WebElement whenPlusIcon2;
    @FindBy(xpath = "//lib-text-line//p[text()='Then']//..//..//..//button")
    protected WebElement thenPlusIcon;
    @FindBy(xpath = "(//input[@placeholder='Select operator'])[3]")
    protected WebElement selectOperatorPlusIconThen;
    @FindBy(xpath = "(//input[@placeholder='Select field'])[3]")
    protected WebElement selectFieldPlusIconThen;
    @FindBy(xpath = "(//lib-text-line//p[text()='Then']//..//..//..//button)[4]")
    protected WebElement thenPlusIcon2;
    @FindBy(xpath = "//input[@placeholder='Select operator']")
    protected WebElement selectOperatorPlusIcon;
    @FindBy(xpath = "//input[@placeholder='Select field']")
    protected WebElement selectFieldPlusIcon;
    @FindBy(xpath = "//input[@placeholder='Comparison Value']")
    protected WebElement comparisonValuePlusIcon;
    @FindBy(xpath = "//input[@placeholder='Comparison value']")
    protected WebElement comparisonValuePlusIcon2;
    @FindBy(xpath = "(//input[@placeholder='Select operator'])[2]")
    protected WebElement selectOperatorPlusIcon2;
    @FindBy(xpath = "(//input[@placeholder='Select field'])[2]")
    protected WebElement selectFieldPlusIcon2;
    @FindBy(xpath = "(//input[@placeholder='Select operator'])[4]")
    protected WebElement selectOperatorPlusIconThen2;
    @FindBy(xpath = "(//input[@placeholder='Select field'])[4]")
    protected WebElement selectFieldPlusIconThen2;
    @FindBy(xpath = "//span[normalize-space()='Select field(s) to display the error message']")
    protected WebElement labelFieldErrorMsg;
    @FindBy(xpath = "//span[normalize-space()='Spare Part']")
    protected WebElement fieldSparePart;
    @FindBy(xpath = "//span[normalize-space()='Material Group']")
    protected WebElement fieldMaterialGroup;
    @FindBy(xpath = "//span[normalize-space()='Metal scrap']")
    protected WebElement fieldMetalScrap;
    @FindBy(xpath = "//span[normalize-space()='Chemical Industry']")
    protected WebElement fieldChemicalIndustry;
    @FindBy(xpath = "//span[normalize-space()='Result count']")
    protected WebElement fieldResultCount;
    @FindBy(xpath = "//span[normalize-space()='GREATER THAN']")
    protected WebElement fieldGreaterThan;
    @FindBy(xpath = "//span[normalize-space()='Select field(s) to display the error message']//..//..//..//..//div//input")
    protected WebElement inputField;
    @FindBy(xpath = "//span[normalize-space()='Warning']")
    protected WebElement warningButton;
    @FindBy(xpath = "//span[normalize-space()='Warning']//..//..//..//..//..//div//input")
    protected WebElement warningInputField;
    @FindBy(xpath = "(//input[@placeholder='Search'])[2]")
    protected WebElement businessRuleSearch;
    @FindBy(xpath = "//div[@id='cdk-overlay-2']")
    protected WebElement deleteConfirmationMsg;

    /*
     * Cross Dataset rule
     */
    @FindBy(xpath = "//input[@placeholder='Rule type']//following::span[normalize-space()='Cross dataset']")
    protected WebElement crossDatasetRuleFilter;
    @FindBy(xpath = "//input[@placeholder='Type cross dataset rule to add']")
    protected WebElement typeCrossRuleNameToAdd;
    @FindBy(xpath = "//p[normalize-space()='New cross dataset rule']")
    protected WebElement newCrossDatasetRule;
    @FindBy(xpath = "//h4[normalize-space()='Cross module rule']")
    protected WebElement headerCrossModuleRule;
    @FindBy(xpath = "(//input[@placeholder='Type rule name to add'])[1]")
    protected WebElement ruleNameInput;
    @FindBy(xpath = "//textarea[@placeholder='Type business rules details and usage']")
    protected WebElement usageInput;
    @FindBy(xpath = "//input[@placeholder='Type to search']")
    protected WebElement targetDatasetInput;
    @FindBy(xpath = "//span[normalize-space()='Linking field']//..//..//..//div//input")
    protected WebElement linkingFieldInput;
    @FindBy(xpath = "(//input[@placeholder='Type rule name to add'])[2]")
    protected WebElement triggerConditionInput;
    @FindBy(xpath = "//mat-label[normalize-space()='Target dataset']")
    protected WebElement labelTargetDataset;
    @FindBy(xpath = "(//span[normalize-space()='Material Master'])[2]")
    protected WebElement materialMasterTargetDataset;
    @FindBy(xpath = "//span[normalize-space()='Linking field']")
    protected WebElement labelLinkingField;
    @FindBy(xpath = "//span[normalize-space()='Material Number Reference']")
    protected WebElement materialNumberRef;
    @FindBy(xpath = "//span[contains(text(),'Volume unit')]")
    protected WebElement volumeUnitEquals;
    @FindBy(xpath = "(//span[normalize-space()='Save'])[2]")
    protected WebElement saveButtonCrossModule;

    /*
     * Notification Rule
     */
    @FindBy(xpath = "//input[@placeholder='Rule type']//following::span[normalize-space()='Notification rule']")
    protected WebElement notificationRuleFilter;
    @FindBy(xpath = "//p[normalize-space()='Trigger']")
    protected WebElement labelTrigger;
    @FindBy(xpath = "//button[normalize-space()='UDR']")
    protected WebElement udrButton;
    @FindBy(xpath = "//button[normalize-space()='Date']")
    protected WebElement dateButton;
    @FindBy(xpath = "//button[normalize-space()='Custom']")
    protected WebElement customButton;
    @FindBy(xpath = "//input[@placeholder='Select UDR rule']")
    protected WebElement udrInput;
    @FindBy(xpath = "//p[normalize-space()='Notification settings']")
    protected WebElement labelNotificationSettings;
    @FindBy(xpath = "//p[normalize-space()='Recipients']")
    protected WebElement labelRecipients;
    @FindBy(xpath = "//p[contains(text(),'Email template')]//..//..//input[@placeholder='Type to select a template...']")
    protected WebElement emailTempInput;
    @FindBy(xpath = "//p[contains(text(),'Notification template')]//..//..//input[@placeholder='Type to select a template...']")
    protected WebElement notificationTempInput;
    @FindBy(xpath = "//span[normalize-space()='UDR : Order Unit Should not be same as Base Unit of Measure']")
    protected WebElement orderUnitInput;
    @FindBy(xpath = "//input[@placeholder='Type']")
    protected WebElement recipRoleInput;
    @FindBy(xpath = "//span[normalize-space()='Initiator Template']")
    protected WebElement iniTempInput;
    @FindBy(xpath = "//span[normalize-space()='Notification Template']")
    protected WebElement notifTempInput;
    @FindBy(xpath = "//lib-slide-toggle[@label='Email']//span[@class='mat-slide-toggle-thumb']")
    protected WebElement emailToggleButton;
    @FindBy(xpath = "//lib-slide-toggle[@label='System']//span[@class='mat-slide-toggle-thumb']")
    protected WebElement systemToggleButton;
    @FindBy(xpath = "//span[normalize-space()='Role']")
    protected WebElement roleField;

    /*
     * Description Rule
     */
    @FindBy(xpath = "//input[@placeholder='Rule type']//following::span[normalize-space()='Description Rule']")
    protected WebElement descriptionRuleFilter;
    @FindBy(xpath = "//span[normalize-space()='Field for system to analyze and propose noun']//..//..//..//..//..//div//input")
    protected WebElement inputFieldForSystem;
    @FindBy(xpath = "//span[normalize-space()='Field for defining description format']//..//..//..//..//..//div//input")
    protected WebElement inputFieldForDefining;
    @FindBy(xpath = "//span[normalize-space()='Fields to be used for Description generation']//..//..//..//..//..//div//input")
    protected WebElement inputFieldForDescGen;
    @FindBy(xpath = "//span[normalize-space()='Manufacturer Part Number']")
    protected WebElement filterManufPartNu;
    @FindBy(xpath = "//span[normalize-space()='Material Class']")
    protected WebElement filterMaterialClass;
    @FindBy(xpath = "//span[normalize-space()='New condition']")
    protected WebElement newConditionButton;
    @FindBy(xpath = "(//span[normalize-space()='Material Type']//..//..//..//..//..//..//..//div//input)[4]")
    protected WebElement newConditionMatType;
    @FindBy(xpath = "//span[normalize-space()='Seperator between selected fields']//..//..//..//..//..//div//input")
    protected WebElement sepBtwFields;
    @FindBy(xpath = "(//span[normalize-space()='Select field to be maintained Short description']//..//..//..//..//..//div//input)[1]")
    protected WebElement matTypeShortDesc;
    @FindBy(xpath = "//span[normalize-space()='CODE']")
    protected WebElement codeInShortDesc;
    @FindBy(xpath = "(//span[normalize-space()='Short Description controls.']/following::div//input)[1]")
    protected WebElement shortDescControls;
    @FindBy(xpath = "//span[contains(text(),'Fit partial data to available length by replacing ')]")
    protected WebElement inputFitPartialData;
    @FindBy(xpath = "//span[normalize-space()='Replacement String']//..//..//..//..//..//div//input")
    protected WebElement replacementStr;
    @FindBy(xpath = "(//span[normalize-space()='Select field to be maintained Long description']//..//..//..//..//..//div//input)[1]")
    protected WebElement matTypeLongDesc;
    @FindBy(xpath = "(//span[normalize-space()='Short Description controls.']//..//..//..//..//..//div//input)[2]")
    protected WebElement mpnShortDescControls;
    @FindBy(xpath = "(//span[normalize-space()='Replacement String']//..//..//..//..//..//div//input)[2]")
    protected WebElement replacementStrMPN;
    @FindBy(xpath = "(//span[normalize-space()='Select field to be maintained Short description']//..//..//..//..//..//div//input)[2]")
    protected WebElement indSecShortDesc;
    @FindBy(xpath = "(//span[normalize-space()='Short Description controls.']//..//..//..//..//..//div//input)[3]")
    protected WebElement indSecShortDescCtrl;
    @FindBy(xpath = "(//span[normalize-space()='Replacement String']//..//..//..//..//..//div//input)[3]")
    protected WebElement replacementStrIndSec;
    @FindBy(xpath = "(//span[normalize-space()='Select field to be maintained Long description']//..//..//..//..//..//div//input)[2]")
    protected WebElement indSecLongDesc;
    @FindBy(xpath = "//span[normalize-space()='Noun modifier seperator']//..//..//..//..//..//div//input")
    protected WebElement inputNounModifSep;
    @FindBy(xpath = "//span[normalize-space()='Noun Modifier and Attributes seperator']//..//..//..//..//..//div//input")
    protected WebElement inputNounModifAttrib;
    @FindBy(xpath = "//span[normalize-space()='Separator between attributes for Short description']//..//..//..//..//..//div//input")
    protected WebElement indSepForShortDesc;
    @FindBy(xpath = "//span[normalize-space()='Separator between attributes for Long description']//..//..//..//..//..//div//input")
    protected WebElement indSepForLongDesc;
    @FindBy(xpath = "//span[normalize-space()='Short Description attribute data controls']//..//..//..//..//..//div//input")
    protected WebElement indSepShortDescDataCtrl;
    @FindBy(xpath = "//span[normalize-space()='Removes attributes with partial data']")
    protected WebElement indSepRmvAttrbParData;
    @FindBy(xpath = "//span[normalize-space()='Long description attribute data controls']//..//..//..//..//..//div//input")
    protected WebElement indSepRmvAttrbLongDesc;
    @FindBy(xpath = "//span[normalize-space()='Maintain Both Attribute name and value']")
    protected WebElement indSepMaiantainBoth;
    @FindBy(xpath = "//span[normalize-space()='Attribute Name and value seprator']//..//..//..//..//..//div//input")
    protected WebElement attribNameAndValueSep;
    @FindBy(xpath = "//span[normalize-space()='Define Short description length']//..//..//..//..//..//div//input")
    protected WebElement defShortDescLength;
    @FindBy(xpath = "//input[@placeholder='Table']")
    protected WebElement inputFieldTable;
    @FindBy(xpath = "//span[normalize-space()='Language Grid']")
    protected WebElement tableFieldGrid;
    @FindBy(xpath = "//input[@placeholder='Language field']")
    protected WebElement inputLangField;
    @FindBy(xpath = "//span[normalize-space()='Language']")
    protected WebElement langField;
    @FindBy(xpath = "//input[@placeholder='Description field']")
    protected WebElement inputDescField;
    @FindBy(xpath = "//span[normalize-space()='Material Description']")
    protected WebElement matDescField;
    @FindBy(xpath = "//input[@placeholder='Description type']")
    protected WebElement matDescType;
    @FindBy(xpath = "//span[normalize-space()='Short description']")
    protected WebElement shortDescfilter;
    @FindBy(xpath = "(//lib-button[@icon='plus'])[4]")
    protected WebElement plusIconTransfSet;
    @FindBy(xpath = "(//input[@placeholder='Table'])[2]")
    protected WebElement plusInputFieldTable;
    @FindBy(xpath = "//span[normalize-space()='Purchase Text Grid']")
    protected WebElement plusTableFieldGrid;
    @FindBy(xpath = "(//input[@placeholder='Language field'])[2]")
    protected WebElement plusInputLangField;
    @FindBy(xpath = "(//input[@placeholder='Description field'])[2]")
    protected WebElement plusInputDescField;
    @FindBy(xpath = "(//input[@placeholder='Description type'])[2]")
    protected WebElement plusMatDescType;
    @FindBy(xpath = "//span[normalize-space()='Additional Text']")
    protected WebElement additionalTextFilter;
    @FindBy(xpath = "//span[normalize-space()='Long description']")
    protected WebElement longDescfilter;
    @FindBy(xpath = "//span[normalize-space()='Field for defining description format']//..//..//..//..//..//div//lib-chip-list//span | (//span[normalize-space()='Material Type'])[2]")
    protected WebElement fieldMatTypeForDefDesc;
    @FindBy(xpath = "//p[text()='Material Type'] | (//span[normalize-space()='Material Type'])[3]")
    protected WebElement fieldMatTypeForDescGen;
    @FindBy(xpath = "//p[normalize-space()='Daxe Validation Excel']/../../../td//mat-icon")
    protected WebElement openFLowElipsisIcon;
    @FindBy(xpath = "//button[normalize-space()='Edit flow diagram']")
    protected WebElement editFlowDiagram;
    @FindBy(xpath = "//a[normalize-space()='projects']")
    protected WebElement openProjectsInManageFlow;
    @FindBy(xpath = "//div[normalize-space()='Daxe Validation Excel']")
    protected WebElement daxeValidationExcelDrool;
    @FindBy(xpath = "//div[normalize-space()='Business Processes']")
    protected WebElement businessProcessesDrool;

    /*
     *Rules for Automation Flow
     */
    @FindBy(xpath = "//p[normalize-space()='Rules for Automation']")
    protected WebElement rulesForAutomation;
    @FindBy(xpath = "//button[normalize-space()='Rules for Automation']")
    protected WebElement sumRulesForAutomation;
    @FindBy(xpath = "//div[@class='f-row']//mat-icon[1]")
    protected WebElement plusIconOneStep;
    @FindBy(xpath = "//button[contains(text(),'Business rule')]")
    protected WebElement businessRuleFlows;
    @FindBy(xpath = "(//input[@placeholder='Search'])[3]")
    protected WebElement searchBusinessRule;
    @FindBy(xpath = "//tbody/tr[1]/td[1]/lib-button[1]/button[1]/span[1] | (//span[normalize-space()='Select'])[1]")
    protected WebElement selectButtonBusinessRule;
    @FindBy(xpath = "//lib-button[@icon='times']//mat-icon")
    protected WebElement crossRuleForAutFlow;
    @FindBy(xpath = "//button[normalize-space()='Rules for Automation']")
    protected WebElement selectRuleForAutFlow;
    @FindBy(xpath = "//span[normalize-space()='Abrasive _Cat']")
    protected WebElement abrasiveCatOption;
    @FindBy(xpath = "//p[normalize-space()='MODEL field under Generate description section in Material Master dataset - Field value not present']")
    protected WebElement errorMessageModelField;
    @FindBy(xpath = "//p[normalize-space()='BRAND field under Generate description section in Material Master dataset - Field value not present']")
    protected WebElement errorMessageBrandField;
    @FindBy(xpath = "//lib-button[@libtooltip='Expand']//mat-icon")
    protected WebElement expandIconDescription;
    @FindBy(xpath = "(//p[normalize-space()='English']/../../..//input)[6]")
    protected WebElement expandIconShortDescription;
    @FindBy(xpath = "(//p[normalize-space()='Long description']/../..//textarea)[2]")
    protected WebElement expandIconLongDescription;
    @FindBy(xpath = "//h4[normalize-space()='Expansion view']//..//..//..//..//mat-icon")
    protected WebElement expansionViewCross;
    @FindBy(xpath = "//p[contains(text(),'ERSA,1234,C,ICONIC,FIZZ')]")
    protected WebElement langGridDesc;
    @FindBy(xpath = "//p[contains(text(),'Material Type:Spare Part,Manufacturer Part Number:')]")
    protected WebElement purchaseTextGrid;
    @FindBy(xpath = "//h4[normalize-space()='Rules for Automation']//..//..//..//..//..//mat-icon")
    protected WebElement crossRulesForAuto;


    //External validation excel locators

    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[3]/div/div[4]/lib-text-line[2]/p")
    protected WebElement processLogReviewerRoleForExternalValExcel;

    @FindBy(xpath = "(//*[@class='log-details table-log-detail'])[4]/div/div[5]/div[3]/lib-label/span")
    protected WebElement initiatorStepStatus;


    @FindBy(xpath = "//p[normalize-space()='Initiator']")
    protected WebElement initiatorRoleInProcessLogs;

    @FindBy(xpath = "//p[normalize-space()='Reviewer']")
    protected WebElement reviewerRoleInProcessLogs;

    @FindBy(xpath = "(//span[contains(text(),'Completed')])[1]")
    protected WebElement completedStatus;

    @FindBy(xpath = "(//span[contains(text(),'Ready')])[1]")
    protected WebElement readyStatus;

    @FindBy(xpath = "//p[normalize-space()='Validate Rule']")
    protected WebElement validateRuleStep;

    @FindBy(xpath = "//p[normalize-space()='Approver1']")
    protected WebElement approver1InProcessLogs;

    @FindBy(xpath = "//p[normalize-space()='Approver2']")
    protected WebElement approver2InProcessLogs;


    /*
     * User Defined Rule
     */
    @FindBy(xpath = "//input[@placeholder='Rule type']//following::span[normalize-space()='User Defined Rule']")
    protected WebElement udrFilter;
    @FindBy(xpath = "//span[normalize-space()='Volume unit']")
    protected WebElement fieldVolumeUnit;
    @FindBy(xpath = "//span[normalize-space()='Success']")
    protected WebElement successButton;
    @FindBy(xpath = "//span[normalize-space()='Select field(s) to display the error message']//..//..//..//..//div//input")
    protected WebElement successInputField;
    @FindBy(xpath = "(//span[normalize-space()='Error'])[2]")
    protected WebElement errorValMess;
    @FindBy(xpath = "//span[normalize-space()='Error']//..//..//..//..//..//div//input")
    protected WebElement errorValMessInput;
    @FindBy(xpath = "//span[contains(.,'00104')]")
    protected WebElement mechanicsOptionMatGrp;
    @FindBy(xpath = "//span[contains(.,'1 -- 2 to ')]")
    protected WebElement OneTwoCOptionVolUnit;
    @FindBy(xpath = "//p[normalize-space()='Volume unit field under Header data section in Material Master dataset - Volume unit should be equal to QA']")
    protected WebElement errorMessageVolUnitField;
    @FindBy(xpath = "//span[normalize-space()='09 -- QA']")
    protected WebElement volUnitQaOption;

    /*
     * Duplicate Rule With Warning
     */
    @FindBy(xpath = "//input[@placeholder='Rule type']//following::span[normalize-space()='Duplicate Rule']")
    protected WebElement duplicateRuleWithWarningFilter;
    @FindBy(xpath = "//span[normalize-space()='Fields']//..//..//..//..//..//div//input")
    protected WebElement inputFields;
    @FindBy(xpath = "//span[normalize-space()='Short description']")
    protected WebElement fieldShortDesc;
    @FindBy(xpath = "//p[normalize-space()='Please enter weightage']")
    protected WebElement enterWeightageWarning;
    @FindBy(xpath = "(//div[@class='mat-slider-thumb'])[1]")
    protected WebElement matTypeSlider;
    @FindBy(xpath = "//span[normalize-space()='Error']//mat-icon")
    protected WebElement errorButtonDropdown;
    @FindBy(xpath = "//button[normalize-space()='Warning']")
    protected WebElement warningOption;
    @FindBy(xpath = "//input[@placeholder='Type warning message']")
    protected WebElement warningInput;
    @FindBy(xpath = "//button[normalize-space()='Fuzzy: Distance check']")
    protected WebElement fuzzyOption;
    @FindBy(xpath = "(//p[normalize-space()='Short description']//..//..//..//div//mat-icon)[4]")
    protected WebElement shortDescDeleteIcon;
    @FindBy(xpath = "(//span[contains(.,'Exact match')])[2]//mat-icon | (//p[normalize-space()='Short description']//..//..//..//div//mat-icon)[2]")
    protected WebElement shortDescDropdown;
    @FindBy(xpath = "(//div[@class='mat-slider-thumb'])[1]")
    protected WebElement sliderHandle;
    @FindBy(xpath = "(//div[@class='mat-slider-wrapper'])[1]")
    protected WebElement sliderMat;
    @FindBy(xpath = "(//div[@class='mat-slider-thumb'])[2]")
    protected WebElement sliderHandleForShortDesc;
    @FindBy(xpath = "(//div[@class='mat-slider-wrapper'])[2]")
    protected WebElement sliderShortDesc;
    @FindBy(xpath = "(//div[@class='mat-slider-thumb'])[3]")
    protected WebElement sliderHandleForDuplicateThresh;
    @FindBy(xpath = "(//div[@class='mat-slider-wrapper'])[3]")
    protected WebElement sliderDuplicateThresh;
    @FindBy(xpath = "//p[normalize-space()='40-100%']")
    protected WebElement warningLevel;
    @FindBy(xpath = "//button[normalize-space()='External Validation flow']")
    protected WebElement externalValidationFlowWeb;
    @FindBy(xpath = "//p[normalize-space()='QAM']")
    protected WebElement tenantQAMOption;
    @FindBy(xpath = "//p[contains(text(),'Interface')]/..//..//input")
    protected WebElement interfaceForRule;
    @FindBy(xpath = "//input[@id='fieldsInput']")
    protected WebElement errorFields;
    @FindBy(xpath = "//lib-search[@class='lib-search']/..//..//input[@placeholder='Search']")
    protected WebElement businessRuleSearchIcon;
    @FindBy(xpath = "(//th[contains(text(),'Rule name')]//following::mat-icon[@role='img'])[1]")
    protected WebElement firstBusinessRule;
    @FindBy(xpath = "//button[normalize-space()='Edit']")
    protected WebElement editBusinessRule;
    @FindBy(xpath = "//span[normalize-space()='Material Type']")
    protected WebElement errorFieldFirst;
    @FindBy(xpath = "//span[normalize-space()='Industry Sector']")
    protected WebElement errorFieldSecond;
    @FindBy(xpath = "//span[normalize-space()='Industry Sector']//following::mat-icon[@data-mat-icon-namespace='mdo-icons-light']")
    protected WebElement deleteErrorField;
    @FindBy(xpath = "//button[normalize-space()='Duplicate']")
    protected WebElement duplicateBusinessRule;
    @FindBy(xpath = "//button[normalize-space()='Delete']")
    protected WebElement deleteBusinessRule;
    @FindBy(xpath = "(//lib-button[@icon='times']//button)[2]")
    protected WebElement closeBussinessRuleTab;
    @FindBy(xpath = "//lib-chip[@class='lib-chip ng-star-inserted']")
    protected WebElement errorChip;

    @FindBy(xpath = "//lib-button[@icon='times']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement closeFormsAndRulesSheet;

    @FindBy(xpath = "//tbody[@role='rowgroup']/tr/td[2]//p")
    protected WebElement firstRecordOnListPageOneView;

    @FindBy(xpath = "//p[normalize-space()='AutomateFlowExternalValidaition']")
    protected WebElement extValFlow;
    @FindBy(xpath = "//input[@class='mat-input-element mat-form-field-autofill-control ng-valid cdk-text-field-autofill-monitored ng-touched ng-dirty']")
    protected WebElement FlowStepSearch;
    @FindBy(xpath = "//p[normalize-space()='Initiator']")
    protected WebElement selectInitiatorStep;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//mat-icon[@class='mat-icon notranslate fa-plus mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement flowPlusIcon;
    @FindBy(xpath = "//button[contains(text(),'Business rule')]")
    protected WebElement selectBusinessRulesformPlusIcon;
    @FindBy(xpath = "//lib-search[@class='lib-search ng-untouched ng-pristine ng-valid']//input[@class='mat-input-element mat-form-field-autofill-control ng-untouched ng-pristine ng-valid cdk-text-field-autofill-monitored']")
    protected WebElement searchBusinessRulesformLibrary;
    @FindBy(xpath = "(//span[contains(text(),'Select')])")
    protected WebElement addRule;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement saveRule;
    @FindBy(xpath = "//div[@class='f-row flow-detail-container ng-star-inserted']//p[contains(text(),'Validate Rule')]")
    protected WebElement validateRuleWIH;
    @FindBy(xpath = "//div[@class='mdo-search-pill f-row active']")
    protected WebElement searchflowstep;
    @FindBy(xpath = "//div[@class='mat-ripple mat-menu-ripple']")
    protected WebElement businessRule2;
    @FindBy(xpath = "//input[@class='mat-input-element mat-form-field-autofill-control ng-pristine ng-valid cdk-text-field-autofill-monitored ng-touched']")
    protected WebElement searchBarBRLibrary;
    @FindBy(xpath = "//lib-button[@icon='times']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement closeFlowConfigSheet;
    @FindBy(xpath = "//input[@class='mat-input-element mat-form-field-autofill-control ng-pristine ng-valid cdk-text-field-autofill-monitored ng-touched']")
    protected WebElement searchBarinsideStep;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement ruleDeleteConfirm;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-trash-can mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement deleteRuleInitiator;
    @FindBy(xpath = "//lib-button[@icon='trash-can']")
    protected WebElement deleteRuleWIH;

    @FindBy(xpath = "//span[normalize-space()='Business rule']")
    protected WebElement businessPill;

    @FindBy(xpath = "//p[normalize-space()='Short description']")
    protected WebElement shortDescLabel;

    /*
     * Duplicate Rule With Error
     */
    @FindBy(xpath = "//span[normalize-space()='Error']")
    protected WebElement errorOption;
    @FindBy(xpath = "//input[@placeholder='Type error message']")
    protected WebElement errorInput;
    @FindBy(xpath = "//p[normalize-space()='Short description']//..//..//..//div//mat-select")
    protected WebElement adjustmentOneTen;
    @FindBy(xpath = "//span[normalize-space()='10']")
    protected WebElement dropdownOpTen;
    @FindBy(xpath = "(//p[normalize-space()='Short description']//..//..//..//div//mat-icon)[3]")
    protected WebElement defineIgnoreWordsButton;
    @FindBy(xpath = "//mat-label[contains(.,'Ignore Words')]//..//..//input")
    protected WebElement ignoreWordsInput;


    @FindBy(xpath = "//p[normalize-space()='63-100%']")
    protected WebElement warningLevelError;

    //External validation rule
    @FindBy(xpath = "//span[normalize-space()='External Validation']")
    protected WebElement externalValidation;


    @FindBy(xpath = "//span[normalize-space()='Category']//following::input[@placeholder='Type to search']")
    protected WebElement categoryFieldforRule;

    @FindBy(xpath = "//p[normalize-space()='Rule name (Description)']//following::input[@placeholder='Type field name to add']")
    protected WebElement ruleName;

    @FindBy(xpath = "//input[@placeholder='Search and select the interface']")
    protected WebElement selectInterface;

    @FindBy(xpath = "//p[normalize-space()='User Created']")
    protected WebElement userCreatedfilter;

    @FindBy(xpath = "//*[contains(text(),'yogesh.qam@yopmail.com')]")
    protected WebElement userid;

    //Locators for Rest type connection configuration

    @FindBy(xpath = "//p[normalize-space()='Connectivity']")
    protected WebElement connectivity;

    @FindBy(xpath = "//span[normalize-space()='New']")
    protected WebElement newBtn;

    @FindBy(xpath = "//button[normalize-space()='New system']")
    protected WebElement newSystem;

    @FindBy(xpath = "//h4[normalize-space()='Interface adaptors']")
    protected WebElement interfaceAdaptorHeader;

    @FindBy(xpath = "//input[@placeholder='Search connectors']")
    protected WebElement searchConnectors;

    @FindBy(xpath = "//p[normalize-space()='REST']//following::p[normalize-space()='Select']")
    protected WebElement restTypeSelect;

    @FindBy(xpath = "//input[@placeholder='Name for this connection...']")
    protected WebElement connectionName;

    @FindBy(xpath = "//input[@placeholder='Alias for this connection...']")
    protected WebElement aliasConnection;

    @FindBy(xpath = "//textarea[@placeholder='This is the pre-populated system description for the adaptor']")
    protected WebElement systemDescription;

    @FindBy(xpath = "//input[@placeholder='URL of the system you wish to connect...']")
    protected WebElement systemUrl;

    @FindBy(xpath = "//lib-input[@label='Username']//div//div//input[@type='text']")
    protected WebElement username;

    @FindBy(xpath = "//input[@type='password']")
    protected WebElement password;

    @FindBy(xpath = "//lib-button[@type='major']//button")
    protected WebElement systemSubmitButton;

    @FindBy(xpath = "//*[contains(text(),'Invalid System URL. Please check your URL and try ')]")
    protected WebElement urlErrorValidationMsg;

    @FindBy(xpath = "//*[contains(text(),'Invalid credentials. Please check your login crede')]")
    protected WebElement credentialsErrMsg;

    @FindBy(xpath = "//div[@class='mdo-notice f-row mdo-notice-error']")
    protected WebElement invalidURLWithhttps;

    @FindBy(xpath = "//input[@placeholder='Search system']")
    protected WebElement searchSystem;

    @FindBy(xpath = "//div[contains(text(),'Name')]//following::mat-icon[@role='img']")
    protected WebElement systemEllipsisIcon;

    @FindBy(xpath = "//button[normalize-space()='Test connection']")
    protected WebElement testConnection;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Test connection is successful!']")
    protected WebElement testConnetionSuccessMsg;

    @FindBy(xpath = "//button[normalize-space()='Edit']")
    protected WebElement systemEdit;

    @FindBy(xpath = "//lib-input[@label='Hostname URL']//div//div//input[@type='text']")
    protected WebElement hostName;

    @FindBy(xpath = "//p[normalize-space()='Alias']/../../..//input[@type='text']")
    protected WebElement aliasConnectionEdit;

    @FindBy(xpath = "//p[normalize-space()='Connection description']/../../..//input[@type='text']")
    protected WebElement connectionDesc;

    @FindBy(xpath = "//h4[normalize-space()='Connection setting']/../../../..//mat-icon[@role='img']")
    protected WebElement crossIconConnectionSettings;

    @FindBy(xpath = "//button[normalize-space()='New interface']")
    protected WebElement newInterface;

    @FindBy(xpath = "//p[normalize-space()='Name']//following::input[@min='null']")
    protected WebElement interfaceName;

    @FindBy(xpath = "//mat-label[normalize-space()='Dataset name']//following::input[@placeholder='Type to search']")
    protected WebElement selectDatasetForInterface;

    @FindBy(xpath = "//p[normalize-space()='Interface type']//following::input[@formcontrolname='interfaceType']")
    protected WebElement interfaceType;

    @FindBy(xpath = "//p[normalize-space()='Alias']//following::input[@role='combobox']")
    protected WebElement aliasInterface;

    @FindBy(xpath = "//p[normalize-space()='Active']/../..//span")
    protected WebElement activeToggle;

    @FindBy(xpath = "//span[normalize-space()='MDO REST for Validations']")
    protected WebElement mdoRestforValidations;

    @FindBy(xpath = "//div[@role='tab']//div[contains(text(),'Interface')]")
    protected WebElement interfaceHeaderTab;

    @FindBy(xpath = "//input[@placeholder='Search interface']")
    protected WebElement searchInterface;

    @FindBy(xpath = "//div[contains(text(),'Interface name')]//following::mat-icon[@role='img']")
    protected WebElement ellipsisIconOfInterface;

    @FindBy(xpath = "(//div[contains(text(),'Status')]//following::span)[4]")
    protected WebElement interfaceStatus;

    @FindBy(xpath = "(//div[contains(text(),'Interface name')]//following::p)[1]")
    protected WebElement interfaceSummary;

    @FindBy(xpath = "(//div[contains(text(),'Interface name')]//following::p)[1]")
    protected WebElement interfaceNameAfterEdit;

    @FindBy(xpath = "(//div[contains(text(),'Dataset name')]//following::td)[4]")
    protected WebElement datasetNameAfterEdit;

    @FindBy(xpath = "//div[@role='tab']//div[contains(text(),'System')]")
    protected WebElement systemHeadertab;

    @FindBy(xpath = "//p[normalize-space()='Data Settings']//following::input[@role='combobox']")
    protected WebElement dataSettings;

    @FindBy(xpath = "//span[normalize-space()='MDO REST for Enrichment']")
    protected WebElement enrichmentType;

    @FindBy(xpath = "//span[normalize-space()='MDO REST for Validations']")
    protected WebElement validationType;

    @FindBy(xpath = "//span[normalize-space()='Complete data']")
    protected WebElement completeData;

    @FindBy(xpath = "//span[normalize-space()='Changes only']")
    protected WebElement changesOnly;

    @FindBy(xpath = "//div[@role='listbox']//span[normalize-space()='Material Master']")
    protected WebElement materialMasterDataset;

    @FindBy(xpath = "//span[normalize-space()='Business Partner']")
    protected WebElement businessPartnerDataset;

    @FindBy(xpath = "//lib-button[@icon='cog']//span[@class='mat-button-wrapper']")
    protected WebElement congMyrequestIcon;
    @FindBy(xpath = "//div[@id='DRAFTED_ON']//lib-checkbox//span//input")
    protected WebElement checkboxDraftedOn;
    @FindBy(xpath = "//div[@id='MODULEID_DESC']//lib-checkbox//span//input")
    protected WebElement checkboxDatasetName;
    @FindBy(xpath = "//div[@id='PRC_INST_ID_DESC']//lib-checkbox//span//input")
    protected WebElement checkboxFlow;

    @FindBy(xpath = "//div[@class='f-row flow-detail-container ng-star-inserted']//p[contains(text(),'RestAdapter')]")
    protected WebElement restAdaptorStep;
    @FindBy(xpath = "//div[@class='cdk-overlay-pane'] //button[normalize-space()='Interface']")
    protected WebElement addInterface;
    @FindBy(xpath = "//input[@formcontrolname='dataset']")
    protected WebElement clicktoAddDataset;
    @FindBy(xpath = "(//p[normalize-space()='Dataset']//following::input)[1]")
    protected WebElement verifyDatasetNameinInterface;
    @FindBy(xpath = "(//p[normalize-space()='Dataset']//following::input)[2]")
    protected WebElement verifyInterfaceNameinInterface;
    @FindBy(xpath = "//pros-step-interface-update[@class='ng-star-inserted']//div[@class='f-row breadcrum-toolbar']//mat-icon[@role='img']")
    protected WebElement closeIntefacePage;


    @FindBy(xpath = "//span[normalize-space()='Material Master']")
    protected WebElement selectMaterialMaster;
    @FindBy(xpath = "//input[@class='mat-autocomplete-trigger mat-input-element mat-form-field-autofill-control ng-pristine ng-invalid cdk-text-field-autofill-monitored ng-touched']")
    protected WebElement clicktoAddDataset2;
    @FindBy(xpath = "//input[@formcontrolname='interface']")
    protected WebElement clicktoAddInterface;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement saveInterface;
    @FindBy(xpath = "//p[normalize-space()='SAP BTP']")
    protected WebElement sapBtp;
    @FindBy(xpath = "//p[normalize-space()='SAP BTP']/../..//mat-icon[@role='img']")
    protected WebElement sapBtpTooltip;
    @FindBy(xpath = "//div[text()='Adaptor can be used to integrate data with SAP ERP and S4HANA systems' and @style='transform-origin: center top;']")
    protected WebElement sapBtpHelpMsg;
    @FindBy(xpath = "//p[normalize-space()='REST']//following::mat-icon[@role='img']")
    protected WebElement restTypeTooltip;
    @FindBy(xpath = "//div[text()='Adaptor can be used to integrate MDO data with other external systems and perform data validations or to enrich data' and @style='transform-origin: center top;']")
    protected WebElement restTypeAdaptorHelpMsg;
    @FindBy(xpath = "//span[normalize-space()='Type:']")
    protected WebElement typeFilter;
    @FindBy(xpath = "//span[contains(text(),' Data upload')]")
    protected WebElement dataUploadFilter;
    @FindBy(xpath = "//span[contains(text(),' MDO REST for Validations')]")
    protected WebElement mdoRestInterfaceFilter;
    @FindBy(xpath = "//*[@role='table' and @class !='mat-table cdk-table mat-sort']//td[3]")
    protected List<WebElement> interfacesTypeList;

    //packages with External validation Flow:

    @FindBy(xpath = "//p[normalize-space()='Packages']")
    protected WebElement clickOnPackages;
    @FindBy(xpath = "//span[normalize-space()='New package']")
    protected WebElement clickOnNewPackage;
    @FindBy(xpath = "//div[@class='content-area']//lib-button[@aria-haspopup='menu'] //mat-icon[@class='mat-icon notranslate fa-ellipsis-h mdo-icons mat-icon-no-color ng-star-inserted']")
    protected WebElement flowpackageEllipsis;
    @FindBy(xpath = "//button[normalize-space()='Remove']")
    protected WebElement removeFlowPackage;
    @FindBy(xpath = "//button[normalize-space()='Build your own']")
    protected WebElement buildYourOwn;
    @FindBy(xpath = "//input[@class='mat-input-element mat-form-field-autofill-control ng-untouched ng-pristine ng-invalid cdk-text-field-autofill-monitored ng-star-inserted']")
    protected WebElement packageName;
    @FindBy(xpath = "//mat-drawer[@tabindex='-1'] //div[@class='mdo-search-pill f-row'] //input[@placeholder='Search']")
    protected WebElement searchPackageElements;
    @FindBy(xpath = "//mark[normalize-space()='AutomateFlowExternalValidaition']")
    protected WebElement flowPackage;

    @FindBy(xpath = "//p[normalize-space()='AutomateFlowExternalValidaition']")
    protected WebElement flownameverify;
    @FindBy(xpath = "//lib-chip-list[@class='mdo-chip-list'] //lib-search[@class='lib-search']//input[@data-placeholder='Search']")
    protected WebElement searchPackge;
    @FindBy(xpath = "//lib-button[@class='mat-menu-trigger']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//mat-icon[@class='mat-icon notranslate fa-ellipsis-h mdo-icons mat-icon-no-color ng-star-inserted']")
    protected WebElement ellipsisIconPackage;
    @FindBy(xpath = "//button[normalize-space() = 'Edit']")
    protected WebElement editPackage;
    @FindBy(xpath = "//button[normalize-space() = 'Publish to library']")
    protected WebElement publishPackage;
    @FindBy(xpath = "//p[normalize-space()='External validation For automation']")
    protected WebElement RuleValidationInterfaceinPackage;
    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmPackageImport;
    @FindBy(xpath = "//span[@class='mat-slide-toggle-thumb']")
    protected WebElement newVersionToggle;
    @FindBy(xpath = "//div[@class='root ng-star-inserted']//mat-icon[@class='mat-icon notranslate fa-times mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement closeExploreconnekthub;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-trash-can mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement deletInterfaceFlow;
    @FindBy(xpath = "//div[@class='current-job-container'] //input[@data-placeholder='Search']")
    protected WebElement JobSearch;
    @FindBy(xpath = "//tbody/tr[1]/td[2]/div[1]/lib-label[1]/span[1]")
    protected WebElement jobComplete;
    @FindBy(xpath = "//div[contains(text(),'Upcoming jobs')]")
    protected WebElement upcomingJob;
    @FindBy(xpath = "//div[contains(text(),'Current jobs')]")
    protected WebElement currentJob;
    @FindBy(xpath = "//p[normalize-space()='Externalvalidationruleweb708']")
    protected WebElement ruleNameflow;
    @FindBy(xpath = "//p[normalize-space()='Restvalinterface183']")
    protected WebElement interfaceNameFlow;

    //External validation in diw locators
    @FindBy(xpath = "//lib-text-line[@enablewrap='true']//p[contains(text(),'Plant Data')]")
    protected WebElement plantDataFilter;
    @FindBy(xpath = "//lib-text-line[@enablewrap='true']//p[contains(text(),'Plant Data')]//following::p[contains(text(),'MRP Controller')]")
    protected WebElement mrpControllerFilter;
    @FindBy(xpath = "//span[contains(text(), ' JOHN SMITH')]")
    protected WebElement johnSmithForMrpController;
    @FindBy(xpath = "//span[contains(normalize-space(),'test')]")
    protected WebElement schemaHeader;
    @FindBy(xpath = "//input[@placeholder='Search schemas']")
    protected WebElement seacrhSchema;
    @FindBy(xpath = "//button[normalize-space()='External With description or duplicate rule']")
    protected WebElement ExtRuleWithDescorDupRuleSchema;
    @FindBy(xpath = "//span[text()='A rule with a different view cannot be added to a schema!']")
    protected WebElement msgWhenDiffTypesOfRulesAssignedinSchema;
    @FindBy(xpath = "//span[text()='You cannot select more than two external validation rules in one schema']")
    protected WebElement msgWhenMoreThanTwoExternalRulesAssignedInTheSchema;

    //datasetref
    @FindBy(xpath = "//p[normalize-space()='Length']/../following-sibling::div/input")
    protected WebElement lengthField;

    @FindBy(xpath = "//p[normalize-space()='Dataset']/../following-sibling::div/input")
    protected WebElement datasetReferenceFields;

    @FindBy(xpath = "//p[normalize-space()='Dataset search fields']/../following-sibling::div/input")
    protected WebElement datasetSearchFields;

    @FindBy(xpath = "//span[normalize-space()='Business Partner' and @class='mat-option-text']")
    protected WebElement businessPartnerDropdown;

    @FindBy(xpath = "//span[normalize-space()='Country Code' and @class='mat-option-text']")
    protected WebElement countryCodeDropdown;

    @FindBy(xpath = "//span[normalize-space()='Define data filters']")
    protected WebElement defineDataFilter;

    @FindBy(xpath = "//p[normalize-space()='When']/../../following-sibling::pros-blocks-hierarchy//mat-icon")
    protected WebElement whenPlusIconDataFilter;

    @FindBy(xpath = "//span[normalize-space()='India']")
    protected WebElement indiaDropdownValue;

    @FindBy(xpath = "//input[@data-placeholder='Select field']")
    protected WebElement selectFieldDataFilter;

    @FindBy(xpath = "//input[@data-placeholder='Search field']")
    protected WebElement searchFieldReferenceRules;

    @FindBy(xpath = "//span[contains (text(),'Data referencing')]")
    protected WebElement dataReferencing;

    @FindBy(xpath = "//span[text() = 'Reference rules ']")
    protected WebElement referenceRules;

    @FindBy(xpath = "//span[contains(text(),'Add rule')]")
    protected WebElement addRuleReferenceRules;

    @FindBy(xpath = "//span[normalize-space()='FUSE1 -- 01']")
    protected WebElement fuse01DropdownValue;

    @FindBy(xpath = "//lib-button[@libhtmltooltip = 'New dataset']")
    protected WebElement createNewDataset;

    @FindBy(xpath = "//mat-card[@aria-haspopup = 'menu']")
    protected WebElement createManually;

    @FindBy(xpath = "//button[text()=' Standard ']")
    protected WebElement standardDataset;

    @FindBy(xpath = "//p[normalize-space()='Dataset name']//..//..//..//input")
    protected WebElement datasetName;

    @FindBy(xpath = "//textarea[@id='datasetDescription']")
    protected WebElement datasetDescription;

    @FindBy(xpath = "//button[normalize-space()='Create']")
    protected WebElement datasetCreateButton;

    @FindBy(xpath = "//button[text()=' System ']")
    protected WebElement systemDataset;

    @FindBy(xpath = "//input[@id='optionInput']")
    protected WebElement selectIndustry;

    @FindBy(xpath = "//span[normalize-space()='Industry 1']")
    protected WebElement selectIndustryValue;

    @FindBy(xpath = "//lib-button[@libhtmltooltip='Edit dataset']")
    protected WebElement editdataset;

    @FindBy(xpath = "(//span[@class='mat-option-text'])[1]")
    protected WebElement charDatatype;

    @FindBy(xpath = "//input[@placeholder='Attachment Type']")
    protected WebElement attachmentType;

    @FindBy(xpath = "//span[text()=' Data Related ']")
    protected WebElement attachmentTypeValue;

    @FindBy(xpath = "//input[@placeholder='Maximum file size']")
    protected WebElement attachmentSize;

    @FindBy(xpath = "//input[@placeholder='Select Attachment file type']")
    protected WebElement attachmentFileType;

    @FindBy(xpath = "//span[text()=' .PNG ']")
    protected WebElement attachmentFileTypeValue;

    @FindBy(xpath = "//span[text()=' .JPEG ']")
    protected WebElement attachmentFileTypeValue2;

    @FindBy(xpath = "//span[text()=' .JPG ']")
    protected WebElement attachmentFileTypeValue3;

    @FindBy(xpath = "//span[normalize-space()='Save']")
    protected WebElement saveFields;

    @FindBy(xpath = "//input[@placeholder='Description of Field'] | //input[@placeholder='Description of field']")
    protected WebElement fieldName;

    @FindBy(xpath = "//input[@placeholder='Select data type']")
    protected WebElement fieldDatatype;

    @FindBy(xpath = "//input[@placeholder='Maximum allowed length']")
    protected WebElement fieldLength;

    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-plus mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement addNewButton;


    @FindBy(xpath = "//*[@id=\"mat-menu-panel-4\"]/div/div[2]/button/text()")
    protected WebElement newDataset;

    @FindBy(xpath = "//div[contains(text(),'Text Field')]")
    protected WebElement textField1;

    @FindBy(xpath = "//div[contains(text(),'Attachment Field')]")
    protected WebElement attachementField;

    @FindBy(xpath = "//div[@id='target_form_tab_0']")
    protected WebElement dragAnddropAtHeaderData;

    @FindBy(xpath = "//p[contains(text(),'Text Field')]//following::input[@min='null']")
    protected WebElement textFieldOneView;

    @FindBy(xpath = "//h4[normalize-space()='Nothing to see here']")
    protected WebElement nothingToSeeHererMsg;

    @FindBy(xpath = "//p[normalize-space()='Please search for a record to display.']")
    protected WebElement searchRecordMsg;

    @FindBy(xpath = "//lib-text-line[@class='info-link ng-star-inserted']//mark")
    protected WebElement oneViewRecordNumber;

    @FindBy(xpath = "//mat-icon[@fontset='mdo-icons-thin']")
    protected WebElement defaultImage;

    @FindBy(xpath = "(//div[@class='f-col state-container'])[1]")
    protected WebElement defaultHeaderWidgetMsgForAdmin;

    @FindBy(xpath = "//lib-button[@icon='clone']//button")
    protected WebElement cloneIcon;

    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-message-lines']")
    protected WebElement commentsIcon;

    @FindBy(xpath = "(//lib-button[@class='mat-menu-trigger']//button//span[@class='mat-button-wrapper']//mat-icon)[2]")
    protected WebElement oneViewThreeDot;

    @FindBy(xpath = "//button[normalize-space()='Configure view']")
    protected WebElement configureView;

    @FindBy(xpath = "//span[normalize-space()='Change request']")
    protected WebElement changeRequestBtn;

    @FindBy(xpath = "(//div[contains(text(),'Data record')]/../..//div)[4]")
    protected WebElement defaultDataRecordMsgForAdmin;

    @FindBy(xpath = "(//div[contains(text(),'Attachments')]/../..//div)[4]")
    protected WebElement defaultAttachmentsMsgForAdmin;

    @FindBy(xpath = "(//div[contains(text(),'Similar records')]/../..//div)[4]")
    protected WebElement defaultSimilarRecordsMsgForAdmin;

    @FindBy(xpath = "(//div[contains(text(),'Data quality')]/../..//div)[4]")
    protected WebElement defaultDataQualityMsgForAdmin;

    @FindBy(xpath = "(//div[contains(text(),'Related data')]/../..//div)[4]")
    protected WebElement defaultRelatedDataMsgForAdmin;

    @FindBy(xpath = "(//div[contains(text(),'Org levels')]/../..//div)[4]")
    protected WebElement defaultOrglevelsMsgForAdmin;

    @FindBy(xpath = "(//div[contains(text(),'Classification data')]/../..//div)[4]")
    protected WebElement defaultClassificationDataMsgForAdmin;

    @FindBy(xpath = "(//div[contains(text(),'Custom')]/../..//div)[4]")
    protected WebElement defaultCustomWidgetMsgForAdmin;

    @FindBy(xpath = "//button[normalize-space()='Remove from home page']")
    protected WebElement removeFormHomePage;

    @FindBy(xpath = "//lib-tooltip-component/div[text()=' Please contact your System administrator to manage One View ']")
    protected WebElement configViewHelpMsg;

    @FindBy(xpath = "//span[normalize-space()='Forms and rules']")
    protected WebElement formsAndRules;

    @FindBy(xpath = "//span[normalize-space()='List view']")
    protected WebElement listView;

    @FindBy(xpath = "//span[normalize-space()='One view']")
    protected WebElement oneView;

    @FindBy(xpath = "//div[@class ='f-col role-container']//input[@placeholder='Search']")
    protected WebElement searchRole;

    @FindBy(xpath = "//p[normalize-space()='Approver']")
    protected WebElement editApprover;
    @FindBy(xpath = "//pros-role-privilege[@class='ng-star-inserted']//input[@data-placeholder='Search privileges']")
    protected WebElement permissionSearch;
    @FindBy(xpath = "//pros-edit-role[@class='ng-star-inserted']//tbody[@role='rowgroup']//td[normalize-space()='One View']")
    protected WebElement waitForOneView;
    @FindBy(xpath = "//pros-edit-role[@class='ng-star-inserted']//tbody[@role='rowgroup']//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement enableOneView;
    @FindBy(xpath = "//pros-edit-role[@class='ng-star-inserted']//tbody[@role='rowgroup']//div[@class='f-row filter-applied ng-star-inserted']//following-sibling::*[2]")
    protected WebElement furtherMaintainOneView;
    @FindBy(xpath = "//div[@class='cdk-overlay-pane']//div[@class='options']//span[@class='mat-checkbox-inner-container']")
    protected WebElement maintainOneViewCheckBox;
    @FindBy(xpath = "//div[@class='cdk-overlay-pane']")
    protected WebElement overlayPanel;
    @FindBy(xpath = "//table[@class='mat-table cdk-table mat-sort mat-elevation-z0 table-nth']")
    protected WebElement roleList;
    @FindBy(xpath = "//div[@class='f-row breadcrum-head']//button[normalize-space()='Save']")
    protected WebElement saveAtMaintainOneView;
    @FindBy(xpath = "//div[@class='dot-data-container ng-star-inserted']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement funnelIcon;
    @FindBy(xpath = "//table[@class='mat-table cdk-table mat-sort mat-elevation-z0 default-table table-nth ng-star-inserted']")
    protected WebElement permissionsList;
    @FindBy(xpath = "//pros-data-restriction[@class='ng-star-inserted']//mat-list[@class='mat-list mat-list-base mdo-list ng-star-inserted']")
    protected WebElement datasetRestrictionList;
    @FindBy(xpath = "//pros-data-restriction[@class='ng-star-inserted']//input[@data-placeholder='Search']")
    protected WebElement searchDatasetInRestriction;
    @FindBy(xpath = "//pros-data-restriction[@class='ng-star-inserted']//mat-checkbox[@class='mat-checkbox mat-accent ng-untouched ng-pristine ng-valid']//span[normalize-space()='']")
    protected WebElement restrictMaterialMasterCheckBox;
    @FindBy(xpath = "//pros-data-restriction[@class='ng-star-inserted']//button[normalize-space()='Save']")
    protected WebElement saveRestriction;
    @FindBy(xpath = "//pros-one-view-builder[@class='ng-star-inserted']//input[@placeholder='Search']")
    protected WebElement oneViewRecordSearch;
    @FindBy(xpath = "//pros-header-widget/div[@class='f-row-justify-btw']//div[@id='config-buttons']//mat-icon[@data-mat-icon-name='fa-ellipsis-h']")
    protected WebElement headerWidgetEllipsis;

    @FindBy(xpath = "//mat-drawer[@mode='side']//mat-icon[@role='img']")
    protected WebElement closeConfigureView;

    @FindBy(xpath = "//*[contains(text(),'Standrad')]")
    protected WebElement verifyStandardonConfigSheet;
    @FindBy(xpath = "//*[contains(text(),' Header ')]")
    protected WebElement verifyHeaderonConfigSheet;

    @FindBy(xpath = "(//span[@class='filter-value'])[1]")
    protected List<WebElement> filterListView;
    @FindBy(xpath = "//button[@aria-pressed='false']//*[contains(text(),' One view ')]")
    protected WebElement oneViewDisabled;
    @FindBy(xpath = "//*[contains(text(), 'One View is not applicable for system datasets')]")
    protected WebElement oneViewHelpMsg;

    @FindBy(xpath = "//button[normalize-space()='Process logs']")
    protected WebElement oneViewProcessLogs;

    @FindBy(xpath = "//p[normalize-space()='SAP Number']//..//..//..//div//input")
    protected WebElement sapNumberField;

    @FindBy(xpath = "(//pros-avatar[@class='avatar'])[1]")
    protected WebElement processLogsOneView;

    @FindBy(xpath = "//button[normalize-space()='Download templates']")
    protected WebElement oneViewDownloadTemplate;

    @FindBy(xpath = "//button[normalize-space()='pdf template']")
    protected WebElement templateOneView;

    @FindBy(xpath = "//button[normalize-space()='Change request']")
    protected WebElement changeRequestOneView;

    @FindBy(xpath = "(//lib-text-line[@type='headingbase'])[3]")
    protected WebElement headerWidgetShortDesc;

    @FindBy(xpath = "(//lib-text-line[@type='headingbase'])[1]")
    protected WebElement headerWidgetSapNum;

    @FindBy(xpath = "(//span[contains(text(),'Save')])[2]")
    protected WebElement changeRequestSaveOneView;

    @FindBy(xpath = "(//lib-button[@class='mat-menu-trigger']//button//span[@class='mat-button-wrapper']//mat-icon)[1]")
    protected WebElement copyOneView;

    @FindBy(xpath = "//div[@id='mdoChat']//p")
    protected WebElement chatIconOneViewSummry;

    @FindBy(xpath = "//lib-button[@icon='message-lines']")
    protected WebElement chatIconOneView;

    @FindBy(xpath = "//lib-button[@class='editor-send-btn ng-star-inserted']//button")
    protected WebElement chatEnterIcon;

    @FindBy(xpath = "//div[@class='expandable-text-block']//lib-text-line//p")
    protected WebElement chatValue;

    @FindBy(xpath = "//button[normalize-space()='OneViewFlow']")
    protected WebElement oneViewFlow;

    @FindBy(xpath = "//div[@id='new-record-icon']")
    protected WebElement newRecordOneView;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Header']")
    protected WebElement headerWidgetOneView;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Field to display record name or description']//..//input")
    protected WebElement shortDescOneView;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Field to display record image']//..//input")
    protected WebElement AttachmentOneView;

    @FindBy(xpath = "//span[normalize-space()='Short Description']")
    protected WebElement shortDescOneViewValue;

    @FindBy(xpath = "//lib-button[@icon='times']")
    protected WebElement closeConfigWidget;

    @FindBy(xpath = "//span[normalize-space()='Attachment one view png']")
    protected WebElement attachValue;

    @FindBy(xpath = "//*[@type='file' and @class='drag-input ng-star-inserted']")
    protected WebElement attchmentField;

    @FindBy(xpath = "//input[@placeholder='Search...']")
    protected WebElement attachSearch;

    @FindBy(xpath = "//span[contains (text(),'Bearing Ball')]")
    protected WebElement materialGrpValue;

    @FindBy(xpath = "//span[contains (text(),'Abrasive _Cat')]")
    protected WebElement classValueSelect;
    @FindBy(xpath = "//span[contains (text(),'Chemical Industry')]")
    protected WebElement industrySectValue;

    @FindBy(xpath = "//div[@class='f-col data-listing']//tr//td[4]")
    protected List<WebElement> dataQualityStatus;

    @FindBy(xpath = "//mat-option[@role='option']//span")
    protected List<WebElement> dropDataOneView;

    @FindBy(xpath = "//mat-icon[@fonticon='fa-image']")
    protected List<WebElement> imageIconOneView;

    @FindBy(xpath = "//img[@class='image ng-star-inserted']")
    protected List<WebElement> imageOneView;

    /*
     * Cross Dataset with Static value
     */
    @FindBy(xpath = "//button[normalize-space()='Cross Dataset with Static value']")
    protected WebElement crossDatasetWithStaticValueFlow;

    @FindBy(xpath = "//p[normalize-space()='Automate_REST_Adaptor']")
    protected WebElement Automate_REST_Adaptor;
    @FindBy(xpath = "//img[@class='image ng-star-inserted']")
    protected List<WebElement> interfaceListAtBR;

    @FindBy(xpath = "//p[normalize-space()='Initiator']")
    protected WebElement initiatorRole;

    @FindBy(xpath = "(//div[@class='f-col jobs-name-container'])[1]")
    protected WebElement firstJobInList;

    @FindBy(xpath = "//p[contains (text(),'You are not authorized')]")
    protected WebElement notAuthorizedPopupLabel;
    @FindBy(xpath = "//button//span[text()='Ok']")
    protected WebElement okButtonNotAuthorizePopup;

    @FindBy(xpath = "//span[normalize-space()='Unclaim']")
    protected WebElement UnclaimButtonReassignTask;
    @FindBy(xpath = "//p[@class='base ng-star-inserted']")
    protected WebElement popupMessageForUnclaim;

    @FindBy(xpath = "//lib-button[@icon='chevron-right']//span[@class='mat-button-wrapper']")
    protected WebElement nextIconReassignMentTask;

    @FindBy(xpath = "(//mat-checkbox//label//span//input)[2]")
    protected WebElement firstRecordReAssignmentTask;

    @FindBy(xpath = "//span[normalize-space()='Task']")
    protected WebElement taskFilterReassignment;
    @FindBy(xpath = "//mat-panel-title[contains (text(),'Hierarchy_v4')]//..//..//span[2]")
    protected WebElement expandHierarchyV4Filter;
    @FindBy(xpath = "(//div[@class='dropdown-option text-overflow']//span[contains (text(), 'Reviewer')])[2]")
    protected WebElement checkboxReviewerTaskFilter;
    @FindBy(xpath = "(//p[contains(text(),'Hierarchy_v4')])[1]")
    protected WebElement firstFlowFromReassignmentTable;
    @FindBy(xpath = "(//p[contains(text(),'Reviewer')])[1]")
    protected WebElement firstTaskFromReassignmentTable;

    @FindBy(xpath = "//span[normalize-space()='Re-assign']")
    protected WebElement reAssignButton;

    @FindBy(xpath = "//lib-search[@placeholder='Search']//div[@class='mdo-search-pill f-row']//input")
    protected WebElement searchFieldReassignFilter;

    @FindBy(xpath = "//p[contains (text(),'automate_initiator@prospecta.com')] | //p[contains (text(),'Automate Initiator')]")
    protected WebElement automate_initiatorOptionFilter;

    //lookup reference

    @FindBy(xpath = "(//div[normalize-space()='Lookup reference'])[2]")
    protected WebElement lookupReference;

    @FindBy(xpath = "//span[normalize-space()='New']")
    protected WebElement newConnectivity;

    @FindBy(xpath = "//button[normalize-space()='New lookup reference']")
    protected WebElement newLookupReference;

    @FindBy(xpath = "//input[@data-placeholder=\"Enter name\"]")
    protected WebElement enterNameLookupReference;

    @FindBy(xpath = "//p[normalize-space()='Adaptor type']/../following-sibling::div/input")
    protected WebElement adaptorTypeLookupReference;

    @FindBy(xpath = "//span[normalize-space()='SAP']")
    protected WebElement sapLookupReference;

    @FindBy(xpath = "//p[normalize-space()='Alias']/../following-sibling::div/input")
    protected WebElement aliasLookupReference;

    @FindBy(xpath = "//span[normalize-space()='MDO TO SAP']")
    protected WebElement mdoToSap;

    @FindBy(xpath = "//input[@data-placeholder='External system lookup table']")
    protected WebElement externalSystemLookupTable;

    @FindBy(xpath = "//input[@data-placeholder='Reference field from lookup table']")
    protected WebElement referenceFieldFromLookupTable;

    @FindBy(xpath = "//p[normalize-space()='Text table']/../../following-sibling::div/input")
    protected WebElement textTableLookupReference;

    @FindBy(xpath = "//p[normalize-space()='Text field']/../../following-sibling::div/input")
    protected WebElement textFieldLookupReference;

    @FindBy(xpath = "//p[normalize-space()='Select language field']/../../following-sibling::div/input")
    protected WebElement selectLanguageField;

    @FindBy(xpath = "//p[normalize-space()='Reference field from text table']/../../following-sibling::div/input")
    protected WebElement referenceFieldFromTextTable;

    @FindBy(xpath = "//input[@data-placeholder='Search lookup']")
    protected WebElement searchLookup;

    @FindBy(xpath = "//lib-text-line//p[normalize-space()='SAP']/ancestor::tbody//td[1]//mat-icon | //p[normalize-space()='SAP']/../../..//span[@class='mat-button-wrapper']")
    protected WebElement ellipsisLookupReference;

    @FindBy(xpath = "//button[normalize-space()='Delete']")
    protected WebElement deleteLookupReference;

    @FindBy(xpath = "//input[@data-placeholder='Search lookup']/following-sibling::mat-icon")
    protected WebElement searchCrossIcon;

    @FindBy(xpath = "//button[@class=\"mdo-filter-pill info\"]//span[normalize-space()='Adaptor type:']")
    protected WebElement adaptorTypeFilter;

    @FindBy(xpath = "//span[contains(text(),'SAP')]/..//span[@class='mat-checkbox-frame']")
    protected WebElement sapAdaptorTypeValue;

    @FindBy(xpath = "//button[@class=\"mdo-filter-pill info\"]//span[normalize-space()='Lookup table:']")
    protected WebElement lookupTableFilter;

    @FindBy(xpath = "//span[contains(text(),'T438M')]/..//span[@class='mat-checkbox-frame']")
    protected WebElement T438MLookupTableValue;

    @FindBy(xpath = "//button[@class=\"mdo-filter-pill info\"]//span[normalize-space()='Lookup field:']")
    protected WebElement lookupFieldFilter;

    @FindBy(xpath = "//span[contains(text(),'MTART')]/..//span[@class='mat-checkbox-frame']")
    protected WebElement MTARTLLookupFieldValue;

    @FindBy(xpath = "//span[contains(text(),'Apply')]")
    protected WebElement applyButtonLookupReference;

    @FindBy(xpath = "//tbody[@role='rowgroup']/tr//*[contains(text(),'MM- Material Group')]")
    protected WebElement materialGroupLookupReference;

    @FindBy(xpath = "//span[normalize-space()='Confirm']")
    protected WebElement confirmDeleteLookupReference;

    // Display Criteria

    @FindBy(xpath = "//button[normalize-space()='DisplayCriteriaVerificationForm']")
    protected WebElement displayCriteriaForm;

    @FindBy(xpath = "//p[normalize-space()='Automate Dataset Reference Field']/../../following-sibling::div//input | //p[.='Automate Dataset Reference Field']/following::div//input[@data-placeholder='Select Any One...']")
    protected WebElement automateDatasetReferenceField;

    @FindBy(xpath = "//p[normalize-space()='Display Text Field']/../../following-sibling::div//input")
    protected WebElement displayTextField;

    @FindBy(xpath = "//span[normalize-space()='FUSE4 -- AV123']")
    protected WebElement codeAndTextDisplayCriteriaValue;

    @FindBy(xpath = "//span[normalize-space()='FUSE4']")
    protected WebElement codeDisplayCriteriaValue;

    @FindBy(xpath = "//span[normalize-space()='AV123']")
    protected WebElement textDisplayCriteriaValue;

    @FindBy(xpath = "//span[normalize-space()='CODE']")
    protected WebElement codeDisplayCriteria;

    @FindBy(xpath = "//span[normalize-space()='TEXT']")
    protected WebElement textDisplayCriteria;

    @FindBy(xpath = "//span[normalize-space()='CODE AND TEXT']")
    protected WebElement codeAndTextDisplayCriteria;

    @FindBy(xpath = "//p[contains(text(),'AV123')]")
    protected WebElement AV123ValueInListPage;

    /*
     * Delete dashboards widgets
     */
    @FindBy(xpath = "//div[normalize-space()='Time series']")
    protected WebElement timeSeriesOptionWidgetDashboards;
    @FindBy(xpath = "//h5[normalize-space()='Time series']")
    protected WebElement timeSeriesWidget;
    @FindBy(xpath = "//h5[normalize-space()='Metric']")
    protected WebElement metricWidget;
    @FindBy(xpath = "//h5[normalize-space()='Stacked bar chart']")
    protected WebElement stackedBarChartWidget;
    @FindBy(xpath = "//h5[normalize-space()='Bar/pie chart']")
    protected WebElement barPieCharWidget;
    @FindBy(xpath = "//h5[normalize-space()='Table list']")
    protected WebElement tableListWidget;
    @FindBy(xpath = "//h5[normalize-space()='Time series']//..//..//lib-button")
    protected WebElement timeSeriesDeleteIcon;
    @FindBy(xpath = "//h5[normalize-space()='Metric']//..//..//lib-button")
    protected WebElement metricDeleteIcon;
    @FindBy(xpath = "//h5[normalize-space()='Stacked bar chart']//..//..//lib-button")
    protected WebElement stackedBarChartDeleteIcon;
    @FindBy(xpath = "//h5[normalize-space()='Bar/pie chart']//..//..//lib-button")
    protected WebElement barPieCharDeleteIcon;
    @FindBy(xpath = "//h5[normalize-space()='Table list']//..//..//lib-button")
    protected WebElement tableListDeleteIcon;
    @FindBy(xpath = "//span[text()='No']")
    protected WebElement cancelDelete;
    @FindBy(xpath = "//lib-text-line[@class='field-label']//p[contains(text(),'Interface')]")
    protected WebElement InterfaceFieldLabel;
    @FindBy(xpath = "//lib-text-line[@class='field-label ng-star-inserted']//span[contains(text(),'Fields')]")
    protected WebElement InterfaceFieldLabel2;

    @FindBy(xpath = "//span[normalize-space()='Data upload']")
    protected WebElement dataUpload;

    @FindBy(xpath = "//p[normalize-space()='Data Settings']//following::input[@role='combobox']")
    protected List<WebElement> dataSettingVisibility;

    @FindBy(xpath = "//button[normalize-space()='Export Dataset file']")
    protected List<WebElement> exportDatasetFile;

    @FindBy(xpath = "//button[normalize-space()='NewIntegrationWIH']")
    protected WebElement NewIntegrationWIHFlowWeb;

    @FindBy(xpath = "(//div[@class='value-col'])[1]//span")
    protected WebElement statusLabel;

    @FindBy(xpath = "//p[normalize-space()='View details']")
    protected WebElement viewDetailInt;

    @FindBy(xpath = "//mat-tab-body[@role='tabpanel']//lib-text-line//p")
    protected WebElement integrationRequest;

    @FindBy(xpath = "//p[normalize-space()='Integration restAdapter']")
    protected WebElement interfaceNameInt;
    @FindBy(xpath = "(//span[normalize-space()='Save'])[1]")
    protected WebElement saveButtonExternal;

    @FindBy(xpath = "//span[contains (text(),'Mechanics')]")
    protected WebElement materialGrpValueMechanics;

    @FindBy(xpath = "//span[contains (text(),'Liter')]")
    protected WebElement volumeUnitLiter;

    @FindBy(xpath = "//span[contains (text(),'No planning')]")
    protected WebElement noPlanningMrpType;

    @FindBy(xpath = "//div[normalize-space()='Default Grid']//..//button[normalize-space()='Add record']")
    protected WebElement defaultGridAddRec;

    @FindBy(xpath = "//lib-button[@icon='pencil-alt']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-minor']")
    protected WebElement editDashboardIcon;

    @FindBy(xpath = "(//p[normalize-space()='Field'])[1]//..//..//input")
    protected WebElement fieldInputDashboard;

    @FindBy(xpath = "(//span[@class='mat-option-text'][normalize-space()='Status'])[1]")
    protected WebElement statusFieldOptionDashboard;

    @FindBy(xpath = "//h5[normalize-space()='Metric']//..//..//..//h1")
    protected WebElement metricCountDashboard;
    @FindBy(xpath = "//p[normalize-space()='Automation Dashboard']")
    protected WebElement automationDashboardOption;

    @FindBy(xpath = "//span[contains (text(),'Default Filters')]")
    protected WebElement defaultFiltersButton;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-trash-can']")
    protected WebElement deleteIconDefaultFilters;

    @FindBy(xpath = "//input[@placeholder=' Select field...']")
    protected WebElement fieldInputDefaultFilter;
    @FindBy(xpath = "//span[contains (text(), 'Full Name')]")
    protected WebElement fullNameOptionDefaultFilter;
    @FindBy(xpath = "//input[@placeholder='Select operator...']")
    protected WebElement operatorInputDefaultFilter;

    @FindBy(xpath = "//input[@placeholder='Value']")
    protected WebElement valueInputDefaultFilter;

    @FindBy(xpath = "(//h5[text()='Table list']/following::td[@class='mat-cell cdk-cell cdk-column-STATUS mat-column-STATUS ng-star-inserted']//span)[1]")
    protected WebElement firstRowStatusTable;

    @FindBy(xpath = "//span[text()='Apply']")
    protected WebElement applyButtonDefaultFilter;

    @FindBy(xpath = "//h5[normalize-space()='Table list']/following::div[contains (text(),'Status')][1]")
    protected WebElement statusSortingTableList;
    @FindBy(xpath = "//h5[normalize-space()='Table list']/following::div[contains (text(),'User Modified')][1]")
    protected WebElement userModifiedSortingTableList;
    @FindBy(xpath = "//h5[normalize-space()='Table list']/following::div[contains (text(),'Object Number')][1]")
    protected WebElement objectNumberSortingTableList;
    @FindBy(xpath = "(//h5[text()='Table list']/following::td[@class='mat-cell cdk-cell cdk-column-USERMODIFIED mat-column-USERMODIFIED ng-star-inserted'])[1]")
    protected WebElement userModifiedFirstRowTableList;
    @FindBy(xpath = "(//h5[text()='Table list']/following::td[@class='mat-cell cdk-cell cdk-column-OBJECT_NUMBER mat-column-OBJECT_NUMBER ng-star-inserted'])[1]")
    protected WebElement objectNumberFirstRowTableList;

    @FindBy(xpath = "(//th[@id='1']//lib-button[@type='plain'])[1]")
    protected WebElement statusDefaultFilterTableList;
    @FindBy(xpath = "//label[@for='ABORTED-input']")
    protected WebElement cancelledOptionStatus;

    @FindBy(xpath = "(//th[@id='2']//lib-button[@type='plain'])[1]")
    protected WebElement userModifedDefaultFilterTableList;
    @FindBy(xpath = "//input[@placeholder='Type to search']")
    protected WebElement searchFilterUserModified;

    @FindBy(xpath = "//h5[normalize-space()='List']")
    protected WebElement listWidget;

    @FindBy(xpath = "(//h5[normalize-space()='List'][1]/ancestor::div//pros-list-datatable//table//tr//td)[1]//mat-icon")
    protected WebElement firstIconListWidget;

    @FindBy(xpath = "//span[contains (text(),'Custom colors')]")
    protected WebElement customColorsButton;
    @FindBy(xpath = "//div[@type='text']")
    protected WebElement colorIconCustomColor;
    @FindBy(xpath = "(//div[@class='sketch-picker'])[1]")
    protected WebElement colorChartCustomColor;
    @FindBy(xpath = "//div[@title='#F8E71C']")
    protected WebElement yellowColorOption;
    @FindBy(xpath = "//input[@placeholder='Select a field value...']")
    protected WebElement fieldInputCustomColor;

    @FindBy(xpath = "//span[normalize-space()='SYS']")
    protected WebElement sysOptionCustomColor;

    //Change request and attachments widget
    @FindBy(xpath = "//button[normalize-space()='CRandAttachmentsWidgetFlow']")
    protected WebElement CRandAttachmentsWidgetFlow;

    @FindBy(xpath = "(//*[@type='file' and @class='drag-input ng-star-inserted'])[1]")
    protected WebElement docAttachment;

    @FindBy(xpath = "(//*[@type='file' and @class='drag-input ng-star-inserted'])[2]")
    protected WebElement imageAttachment;

    @FindBy(xpath = "(//*[@type='file' and @class='drag-input ng-star-inserted'])[3]")
    protected WebElement pdfAttachment;

    @FindBy(xpath = "(//*[@type='file' and @class='drag-input ng-star-inserted'])[4]")
    protected WebElement csvAttachment;

    @FindBy(xpath = "(//*[@type='file' and @class='drag-input ng-star-inserted'])[5]")
    protected WebElement txtAttachment;

    @FindBy(xpath = "(//*[@type='file' and @class='drag-input ng-star-inserted'])[6]")
    protected WebElement zipAttachment;
    @FindBy(xpath = "(//*[@type='file' and @class='drag-input ng-star-inserted'])[7]")
    protected WebElement pptAttachment;

    @FindBy(xpath = "//div[normalize-space()='Open']//following::lib-text-line[@class='count info-link text-color cursor']")
    protected WebElement openCRWhenCountisGreaterthanZero;

    @FindBy(xpath = "//div[contains(text(),'Completed')]//following::lib-text-line[@class='count']")
    protected WebElement completedCR;

    @FindBy(xpath = "(//p[text()=' Action performed'])[1]")
    protected WebElement actionPerformed;

    @FindBy(xpath = "//h5[normalize-space()='Process status > Open']")
    protected WebElement processStatusOpen;

    @FindBy(xpath = "//lib-button[@libhtmltooltip='Switch between process status']//mat-icon[@role='img']")
    protected WebElement switchBetweenProcessStatus;

    @FindBy(xpath = "//button[normalize-space()='Completed']")
    protected WebElement completedCRBtn;

    @FindBy(xpath = "//button[normalize-space()='Open']")
    protected WebElement openCRBtn;

    @FindBy(xpath = "//h5[normalize-space()='Process status > Completed']")
    protected WebElement processStatusCompleted;

    @FindBy(xpath = "//p[normalize-space()='No process log data found']")
    protected WebElement noProcessLogDataFound;

    @FindBy(xpath = "//input[@data-placeholder='Search by record number']")
    protected WebElement inboxRecordSearch;

    //Attachments widget
    @FindBy(xpath = "//p[normalize-space()='Attachments']")
    protected WebElement attachments;
    @FindBy(xpath = "//span[contains(text(), 'All')]/preceding-sibling::span/input")
    protected WebElement allFilter;
    @FindBy(xpath = "//div[contains(@id, 'FLD_')]//mat-icon[@role='img']")
    protected List<WebElement> allTheAttachmentFields;

    @FindBy(xpath = "//div[@role='tablist']")
    protected WebElement tabList;

    @FindBy(xpath = "//div[contains(@id, 'mat-tab-label-')]//div[@class='mat-tab-label-content']")
    protected List<WebElement> allAttachmentsTabs;

    @FindBy(xpath = "//div[contains(@id, 'mat-tab-label-')]//div[@class='mat-tab-label-content']/following::tr[position() > 1]")
    protected List<WebElement> eachTabRows;

    @FindBy(xpath = "//*[@id=\"right-side-nav\"]/div/ng-component/pros-widget-configuration-setting/div/div/lib-button/button/span[1]")
    protected WebElement closeAttachmentsConfigPage;
    @FindBy(xpath = "//span[normalize-space()='Change request']//preceding::mat-icon[@class='mat-icon notranslate fa-ellipsis-h mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement threeDotsEllipsisForOneView;
    @FindBy(xpath = "//h4[normalize-space()='Attachments']/../../..//div[@class='f-col state-container']")
    protected WebElement msgWhenNoAttachmentsAreConfigured;
    @FindBy(xpath = "//h4[normalize-space()='Attachments']/../../..//span[@class='text-color cursor'][normalize-space()='here']")
    protected WebElement attachmentHereLink;
    @FindBy(xpath = "//p[normalize-space()='Image attachment']//preceding::span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement imageAttachmentInSearchColumns;
    @FindBy(xpath = "//p[normalize-space()='Pdf attachment']/../../..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement pdfAttachmentInSearchColumns;
    @FindBy(xpath = "//p[normalize-space()='Doc attachment']/../../..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement docAttachmentInSearchColumns;
    @FindBy(xpath = "//p[normalize-space()='Txt attachment']/../../..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement txtAttachmentInSearchColumns;
    @FindBy(xpath = "//p[normalize-space()='Csv attachment']/../../..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement csvAttachmentInSearchColumns;
    @FindBy(xpath = "//p[normalize-space()='Zip attachment']/../../..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement zipAttachmentInSearchColumns;
    @FindBy(xpath = "//p[normalize-space()='empty attachment']/../../..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement emptyAttachmentInSearchColumns;
    @FindBy(xpath = "//p[normalize-space()='Ppt attachment']/../../..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement pptAttachmentInSearchColumns;
    @FindBy(xpath = "//h4[normalize-space()='Attachments']")
    protected WebElement attachmentsWidget;
    @FindBy(xpath = "//h4[normalize-space()='Attachments']//following::button[@class='mat-ripple mat-tab-header-pagination mat-tab-header-pagination-after mat-elevation-z4']")
    protected List<WebElement> attachmentWidgetPagination;
    @FindBy(xpath = "//div[normalize-space()='Open']/..//p[@class='base no-wrap ng-star-inserted'][normalize-space()='0']")
    protected WebElement openCRCountZero;
    @FindBy(xpath = "//div[contains(text(),'Completed')]//following::lib-text-line[@class='count info-link text-color cursor']")
    protected WebElement completedCRwhenCountisNotZero;

    @FindBy(xpath = "(//div[@class='f-col state-container'])[2]")
    protected WebElement dataRecordDefaultMsg;

    @FindBy(xpath = "//span[normalize-space()='Compliant']")
    protected WebElement compliantButton;

    @FindBy(xpath = "//span[normalize-space()='Non-Compliant']")
    protected WebElement nonCompliantButton;

    @FindBy(xpath = "//span[normalize-space()='Key Fields']")
    protected WebElement keyFieldButton;

    @FindBy(xpath = "//p[normalize-space()='Data record']")
    protected WebElement dataRecordConfig;

    @FindBy(xpath = "(//input[@role='switch'])[1]")
    protected WebElement complaintToggle;

    @FindBy(xpath = "(//input[@role='switch'])[2]")
    protected WebElement nonComplaintToggle;

    @FindBy(xpath = "//p[normalize-space()='Created by']/../../..//input")
    protected WebElement createdBy;

    @FindBy(xpath = "//p[normalize-space()='Created on']/../../..//input")
    protected WebElement createdOn;

    @FindBy(xpath = "//p[normalize-space()='Status']/../../..//input")
    protected WebElement status;

    @FindBy(xpath = "//p[normalize-space()='Modified by']/../../..//input")
    protected WebElement modifiedBy;

    @FindBy(xpath = "//p[normalize-space()='Modified on']/../../..//input")
    protected WebElement modifiedOn;

    @FindBy(xpath = "//p[normalize-space()='Short Description']/../../..//input")
    protected WebElement shortDescrip;

    @FindBy(xpath = "//p[normalize-space()='Long Description']/../../..//input")
    protected WebElement longDescrip;

    @FindBy(xpath = "//p[normalize-space()='Text Field']/../../..//input")
    protected WebElement textFieldOne;

    @FindBy(xpath = "//td[normalize-space()='Record Number']")
    protected WebElement recordNumberOneView;

    @FindBy(xpath = "//td[normalize-space()='Created by']")
    protected WebElement createdByOneView;

    @FindBy(xpath = "//td[normalize-space()='FUSE1']")
    protected WebElement recordNumvalue;

    @FindBy(xpath = "//td[normalize-space()='automate_initiator@prospecta.com']")
    protected WebElement createdByvalue;

    @FindBy(xpath = "//mat-tree//mat-tree-node")
    protected List<WebElement> systemFields;

    @FindBy(xpath = "//div[normalize-space()='Text Field']/preceding-sibling::div")
    protected WebElement textTypeField;

    @FindBy(xpath = "(//span[@class='mat-slide-toggle-thumb-container'])[3]")
    protected WebElement searchEnabled;

    @FindBy(xpath = "//span[normalize-space()='Visible only']")
    protected WebElement visibleOnlyOneView;

    @FindBy(xpath = "//td[normalize-space()='Text Field']")
    protected WebElement textTypeFieldHeader;

    @FindBy(xpath = "//td[normalize-space()='Test123']")
    protected WebElement textTypeFieldHeaderValue;

    @FindBy(xpath = "//td[normalize-space()='Status']")
    protected WebElement statusColumn;

    @FindBy(xpath = "//td[normalize-space()='System']")
    protected WebElement statusColumnValue;

    @FindBy(xpath = "//td[normalize-space()='Created on']")
    protected WebElement createdOnColumn;

    @FindBy(xpath = "//span[contains (text(),' Workflow reference ')]")
    protected WebElement workflowReferenceToggleButton;

    @FindBy(xpath = "//span[contains (text(),' Workflow reference')]/span//..//..//input[@aria-checked='true']")
    protected WebElement enabledWorkflowReferenceToggle;

    @FindBy(xpath = "//span[normalize-space()='Critical Data Element']")
    protected WebElement selectcriticalDataElement;

    @FindBy(xpath = "//button[normalize-space()='Form For Record Creation']")
    protected WebElement formForCreationCDE;

    @FindBy(xpath = "//p[normalize-space()='Name']//..//..//..//div//input")
    protected WebElement nameField;

    @FindBy(xpath = "//p[normalize-space()='Available']//preceding::span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement availableField;

    @FindBy(xpath = "//lib-text-line[normalize-space()='ERSA']")
    protected WebElement mTypeHeaderValue;

    @FindBy(xpath = "//p[normalize-space()='Name']")
    protected WebElement nameHeaderValue;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Text']")
    protected WebElement textHeaderValue;

    @FindBy(xpath = "//p[normalize-space()='Material type should be ERSA']")
    protected WebElement materialTypeRule;

    @FindBy(xpath = "//p[normalize-space()='Material should contain value']")
    protected WebElement materialRule;

    @FindBy(xpath = "//p[normalize-space()='Name Field should not be blank']")
    protected WebElement nameRule;

    @FindBy(xpath = "//p[normalize-space()='Base unit of measure should be EA']")
    protected WebElement baseUnitRule;

    @FindBy(xpath = "//p[normalize-space()='Material group should be mechanics']")
    protected WebElement materialGrpRule;

    @FindBy(xpath = "//p[normalize-space()='Base Unit of Measure']")
    protected WebElement baseUnitHeader;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Bag']")
    protected WebElement baseUnitHeaderValue;

    @FindBy(xpath = "//lib-text-line[normalize-space()='EA']")
    protected WebElement baseUnitHeaderValueEach;

    @FindBy(xpath = "//p[normalize-space()='Material Group']")
    protected WebElement materialGrpHeader;

    @FindBy(xpath = "//lib-text-line[normalize-space()='0004']")
    protected WebElement materialGrpHeaderValue;

    @FindBy(xpath = "//lib-text-line[normalize-space()='00104']")
    protected WebElement materialGrpHeaderValueMechanics;

    @FindBy(xpath = "//lib-text-line[normalize-space()='CBAU']")
    protected WebElement mTypeHeaderValueCbau;

    @FindBy(xpath = "//lib-text-line[normalize-space()='-']")
    protected WebElement blankValue;

    @FindBy(xpath = "//span[text()=' Display compliant record information ']")
    protected WebElement complaintToggleSelect;

    @FindBy(xpath = "//span[text()=' Display non-compliant record information ']")
    protected WebElement nonComplaintToggleSelect;

    @FindBy(xpath = "//p[normalize-space()='Material Type']/../../..//input")
    protected WebElement checkBoxMattype;

    @FindBy(xpath = "//p[normalize-space()='Available']/../../..//input")
    protected WebElement checkBoxAvailable;

    @FindBy(xpath = "//p[normalize-space()='Date']/../../..//input")
    protected WebElement checkBoxDate;

    @FindBy(xpath = "//td[normalize-space()='Available']")
    protected WebElement AvailableColumn;

    @FindBy(xpath = "//td[normalize-space()='true']")
    protected WebElement AvailableColumnValue;

    @FindBy(xpath = "//td[normalize-space()='Date']")
    protected WebElement dateColumn;

    @FindBy(xpath = "//td[normalize-space()='-']")
    protected WebElement dateColumnValue;

    @FindBy(xpath = "//thead[@role='rowgroup']//..//tbody//tr")
    protected List<WebElement> tableCount;

    @FindBy(xpath = "(//tbody[@role='rowgroup']//p[@style])[1]")
    protected WebElement firstRecordOnListPage;

    @FindBy(xpath = "//h4[normalize-space()='Data quality score']")
    protected WebElement dataQualityScoreHeading;
    @FindBy(xpath = "//pros-data-quality-score-list-form[@class='ng-star-inserted']//div[@class='f-col threshold-wrapper']//div[@class='mat-slider-track-wrapper']")
    protected WebElement disabledThreshold;
    @FindBy(xpath = "//*[contains(text(), ' Please enable score threshold to configure ')]")
    protected WebElement thresholdHelpMsg;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-question-circle']")
    protected WebElement thresholdToolTip;
    @FindBy(xpath = "//*[contains(text(), 'Enable score thresholds to customize and apply color-coded score ranges.')]")
    protected WebElement thresholdHelpMsg2;
    @FindBy(xpath = "//lib-slide-toggle[@label='Enable score threshold']//span[@class='mat-slide-toggle-thumb']")
    protected WebElement thresholdToggel;
    @FindBy(xpath = "//pros-data-quality-score-list[@class='ng-star-inserted']//div[@class='f-row filter-row ng-star-inserted']//input[@placeholder='Search']")
    protected WebElement searchMatrixName;
    @FindBy(xpath = "//p[normalize-space()='Improvement- Demo Matrix Automate']/../../../..//mat-icon[@role='img']")
    protected WebElement ellipsisMatrix;
    @FindBy(xpath = "//button[contains(text(),'Delete')]")
    protected WebElement deleteMatrix;
    @FindBy(xpath = "//span[contains(text(),'Confirm')]")
    protected WebElement confirmDeleteMatrix;
    @FindBy(xpath = "//p[normalize-space()='Material Group']//..//..//..//div//input | //p[normalize-space()='Material Group']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement materialGroupField;
    @FindBy(xpath = "//p[normalize-space()='Base Unit of Measure']//..//..//..//div//input | //p[normalize-space()='Base Unit of Measure']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement baseUnitOfMeasureField;
    @FindBy(xpath = "//pros-data-quality-widget//mat-icon[@fonticon='fa-caret-down']")
    protected WebElement DQMSelectInWidgetIcon;
    @FindBy(xpath = "//div[@class='matrix-list-section ng-star-inserted']//input[@data-placeholder='Search']")
    protected WebElement searchBoxInDQMWidgetList;
    @FindBy(xpath = "//button[contains(text(),' Improvement- Demo Matrix ')]")
    protected WebElement selectDQMatrixinWidgte;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][1]//mat-cell[1]")
    protected WebElement ruleCategory1Name;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][1]//mat-cell[3]")
    protected WebElement ruleCategory1Percentage;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][2]//mat-cell[1]")
    protected WebElement ruleCategory2Name;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][2]//mat-cell[3]")
    protected WebElement ruleCategory2Percentage;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][4]//mat-cell[1]")
    protected WebElement ruleCategory3Name;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][4]//mat-cell[3]")
    protected WebElement ruleCategory3Percentage;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][5]//mat-cell[1]")
    protected WebElement ruleCategory4Name;
    @FindBy(xpath = "//pros-data-quality-widget//mat-row[@role='row'][5]//mat-cell[3]")
    protected WebElement ruleCategory4Percentage;
    @FindBy(xpath = "//div[@class='spinner-container']//span")
    protected WebElement overallDQScoreCircle;
    @FindBy(xpath = "//div[contains(text(),'Consistency')]")
    protected WebElement ruleCategoryConsistency;

    /*
     *Email Templates
     */
    @FindBy(xpath = "//p[normalize-space()='Email templates']")
    protected WebElement emailTemplatesProfile;
    @FindBy(xpath = "//span[normalize-space()='New template']")
    protected WebElement newTemplateButton;
    @FindBy(xpath = "//p[normalize-space()='Name']//..//..//..//input")
    protected WebElement nameInput;
    @FindBy(xpath = "//lib-text-line//p[.='Template type*']//..//..//input")
    protected WebElement templateTypeInput;
    @FindBy(xpath = "//span[normalize-space()='Invite Partner']")
    protected WebElement invitePartnerOption;
    @FindBy(xpath = "//span[normalize-space()='Workflow']")
    protected WebElement workflowOption;
    @FindBy(xpath = "//span[normalize-space()='Dashboard']")
    protected WebElement dashboardOption;
    @FindBy(xpath = "//span[normalize-space()='PDF Template']")
    protected WebElement pdfTemplateOption;
    @FindBy(xpath = "//span[normalize-space()='Notification']")
    protected WebElement notificationOption;
    @FindBy(xpath = "//p[normalize-space()='Email subject']//..//..//..//input")
    protected WebElement emailSubjectInput;
    @FindBy(xpath = "//lib-text-line//p[.='Dataset *']//..//..//input")
    protected WebElement datasetInputEmail;
    @FindBy(xpath = "(//span[normalize-space()='Material Master'])[2]")
    protected WebElement matMasterOption;
    @FindBy(xpath = "(//div[@class='ql-toolbar ql-snow']//span//button)[7]")
    protected WebElement imageUpload;
    @FindBy(xpath = "//p[normalize-space()='Editor']/following::div[@data-placeholder='Information for field on mouse hover of input']")
    protected WebElement textEditor;
    @FindBy(xpath = "//span[normalize-space()='Save'] | //button[normalize-space()='Save']")
    protected WebElement saveNewTemplate;
    @FindBy(xpath = "//td//lib-label//span[contains(.,'Invite Partner')]")
    protected WebElement tdInvitePartner;
    @FindBy(xpath = "(//div[@class='input-date-time f-row mdo-field-input'])[3]")
    protected WebElement quickPreviewButtonSubject;
    @FindBy(xpath = "(//div[@class='ql-editor'])[2]")
    protected WebElement quickPreviewButtonBody;
    @FindBy(xpath = "//span[normalize-space()='Quick preview']")
    protected WebElement quickPreviewButton;
    @FindBy(xpath = "//h4[normalize-space()='Quick preview']//..//..//..//..//mat-icon")
    protected WebElement quickPreviewCrossIcon;
    @FindBy(xpath = "//h4[normalize-space()='New template']//..//..//..//..//mat-icon")
    protected WebElement newTemplateCrossIcon;
    @FindBy(xpath = "//span[normalize-space()='STATIC']")
    protected WebElement staticAttachmentTypeButton;
    @FindBy(xpath = "//span[@class='mat-button-toggle-label-content'][contains(normalize-space(),'DYNAMIC')]")
    protected WebElement dynamicAttachmentTypeButton;
    @FindBy(xpath = "//input[@id='fileUpload']")
    protected WebElement attachmentFileUploadField;
    @FindBy(xpath = "//lib-button[@id='add-item']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-minor mdo-rounded']")
    protected WebElement attachmentImageUploadIcon;
    @FindBy(xpath = "//img[@class='attachment-icon']")
    protected WebElement attachmentIcon;
    @FindBy(xpath = "//div[@class='mdo-field-input import-files']//div[@class='f-row']")
    protected WebElement fileUpload;
    @FindBy(xpath = "//lib-button[@icon='trash-alt']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement deleteIcon;

    /*
     *Automation_Testing_DND Flow
     */
    @FindBy(xpath = "//h4[normalize-space()='Automation_Testing_DND']")
    protected WebElement AutomationTestingDNDFlowHeader;
    @FindBy(xpath = "//p[normalize-space()='Automation_Testing_DND']")
    protected WebElement AutomationTestingDNDFlow;
    @FindBy(xpath = "//mat-tab-body//div[@class='f-row']//mat-icon[1]")
    protected WebElement plusIconInitiator;
    @FindBy(xpath = "//button[contains(text(),'Form')]")
    protected WebElement formFlows;
    @FindBy(xpath = "//p[normalize-space()='Add row']")
    protected WebElement addRowButton;
    @FindBy(xpath = "//p[normalize-space()='Child datasets']/..//..//..//..//..//div//input[@data-placeholder='Select dataset']")
    protected WebElement childSelectDatasets;
    @FindBy(xpath = "//span[text()=' Material Master     ']")
    protected WebElement materialMasterOp;
    @FindBy(xpath = "//p[normalize-space()='Child datasets']/..//..//..//..//..//div//input[@data-placeholder='Select form']")
    protected WebElement childSelectForm;
    @FindBy(xpath = "//span[normalize-space()='Material Creation Form INI'] | //p[normalize-space()='Material Creation Form Ini']")
    protected WebElement materialCreationFormIniOp;
    @FindBy(xpath = "(//p[normalize-space()='Child datasets']//..//..//..//..//..//div//mat-icon)[1]")
    protected WebElement childDatasetsSettingsIcon;
    @FindBy(xpath = "(//p[normalize-space()='Child datasets']//..//..//..//..//..//div//mat-icon)[2]")
    protected WebElement childDatasetsPlusIcon;
    @FindBy(xpath = "(//p[normalize-space()='Child datasets']//..//..//..//..//..//div//mat-icon)[3]")
    protected WebElement childDatasetsDeleteIcon;
    @FindBy(xpath = "//h4[normalize-space()='Restrict data maintenance']")
    protected WebElement restrictDataHeading;
    @FindBy(xpath = "//div[contains(text(),'Select Hierarchy')]//..//div//input")
    protected WebElement selectHierarchyInput;
    @FindBy(xpath = "//span[normalize-space()='Plant Data']")
    protected WebElement selectHierarchyPlantOp;
    @FindBy(xpath = "//div[contains(text(),'Data restrictions')]//..//div//input")
    protected WebElement dataRestrictionsInput;
    @FindBy(xpath = "//span[contains(text(),'Only allow extension to new org levels - Exactly o')]")
    protected WebElement exactlyOneOrgOp;
    @FindBy(xpath = "//h4[normalize-space()='Restrict data maintenance']//..//..//span[.='Save']")
    protected WebElement restrictDataSaveButton;
    @FindBy(xpath = "//p[normalize-space()='Material Creation Form Ini']//..//..//..//button")
    protected WebElement materialCreationFormIniDeleteIcon;

    //TaskFolders
    @FindBy(xpath = "//td[normalize-space()='Display Dashboards']/..//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement privilegeCheckbox;
    @FindBy(xpath = "//p[normalize-space()='AutomateTestWorkspace']")
    protected WebElement firstWorkspace;
    @FindBy(xpath = "//p[normalize-space()='Tasks']/../..")
    protected WebElement tasksFolder;
    @FindBy(xpath = "//div[(contains(text(),'Inbox'))]")
    protected WebElement inboxTask;
    @FindBy(xpath = "//div[(contains(text(),'My Tasks'))]")
    protected WebElement myTasks;
    @FindBy(xpath = "//div[(contains(text(),'In progress'))]")
    protected WebElement inProgressTask;
    @FindBy(xpath = "//div[(contains(text(),'Completed'))]")
    protected WebElement completedTask;
    @FindBy(xpath = "//div[(contains(text(),'All Tasks'))]")
    protected WebElement allTasks;
    @FindBy(xpath = "//input[@placeholder='Search']")
    protected WebElement searchRolesAndPermission;

    @FindBy(xpath = "//span[contains (text(),'BEARING -- BALL')]")
    protected WebElement bearingBallOptionClass;
    //System error
    @FindBy(xpath = "(//input[@placeholder='Search flows'] | //input[@placeholder='Search'])[2]")
    protected WebElement searchFlowbtn;
    @FindBy(xpath = "//mat-icon[contains(@class, 'fa-triangle-exclamation') and contains(@class, 'mdo-icons-solid')]")
    protected WebElement systemErrorButton;
    @FindBy(xpath = "//span[@class='system-error-count ng-star-inserted']")
    protected WebElement countAgainstSystemErrorIcon;
    @FindBy(xpath = "(//p[contains(text(),'of') and @class='base no-wrap ng-star-inserted'])[2]")
    protected WebElement totalCountSystemError;
    @FindBy(xpath = "//h4[normalize-space()='System error']/../..//mat-icon")
    protected WebElement crossIconSystemError;
    @FindBy(xpath = "//span[normalize-space()='Record creation request saved successfully']")
    protected WebElement recordCreationSuccessfully;

    @FindBy(xpath = "//div[@class='f-row mdo-chip-list']//lib-chip/following-sibling::lib-button//mat-icon")
    protected WebElement threeDotIconCustomFilter;
    @FindBy(xpath = "//button[@role='menuitem' and contains(@class, 'mat-menu-item') and text()=' New filter ']")
    protected WebElement createNewFilterbutton;
    @FindBy(xpath = "//button//span[contains(text(), 'Save')]")
    protected WebElement customFilterSave;
    @FindBy(xpath = "//p[contains(text(), 'Dataset selection is mandatory')]")
    protected WebElement validationCustomFilterDataset;
    @FindBy(xpath = "//input[@placeholder='Type folder name']")
    protected WebElement newFolder;
    /*@FindBy(xpath = "//mat-error[contains(text(), 'Maximum of 50 characters allowed.')]")
    protected WebElement limitExceedValidation;*/
    @FindBy(xpath = "//p[normalize-space()='Equipment Master']/ancestor::mat-expansion-panel-header//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement checkBoxEqipment;
    @FindBy(xpath = "//p[normalize-space()='Material Master']/ancestor::mat-expansion-panel-header//span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']")
    protected WebElement checkBoxMaterial;
    @FindBy(xpath = "//div[contains(@class,'dataset-list')]//*[contains(text(),'Material Master')]/ancestor::mat-expansion-panel//*[contains(text(),'Material Type')]")
    protected WebElement materialTypeField;
    @FindBy(xpath = "//input[@id='ERSA-input']")
    protected WebElement selectErsa;
    @FindBy(xpath = "//span[@class='mat-checkbox-inner-container']//input[@type='checkbox' and @id='ABF-input']")
    protected WebElement selectWaste;
    @FindBy(xpath = "//div[contains(@class,'dataset-list')]//*[contains(text(),'Material Master')]/ancestor::mat-expansion-panel//*[normalize-space(text())='Plant']")
    protected WebElement PlantCheckobx;
    @FindBy(xpath = "//input[@id='0001-input']/ancestor::span[@class='mat-checkbox-inner-container']")
    protected WebElement selectPlant;
    @FindBy(xpath = "(//*[@class='show-action-button'])[1]//button")
    protected WebElement customFilterThreedot;
    @FindBy(xpath = "//button[@role='menuitem' and contains(@class, 'mat-menu-item') and text()='Edit']")
    protected WebElement editCustomFilter;
    @FindBy(xpath = "//span[contains(text(), 'Filter has been updated successfully')]")
    protected WebElement editPopupMessage;
    @FindBy(xpath = "//lib-chip[contains(@class, 'custom-filter')]/button")
    protected List<WebElement> customFilter;
    @FindBy(xpath = "//button[@role='menuitem' and contains(@class, 'mat-menu-item') and text()='Delete']")
    protected WebElement deleteFilterButton;
    @FindBy(xpath = "//*[@class='show-action-button'])[1]//button")
    protected WebElement customFilterThreeDot;
    @FindBy(xpath = "//span[contains(text(), 'New filter has been added successfully')]")
    protected WebElement createFilterPopupMessage;
    @FindBy(xpath = "//p[normalize-space()='HumanTaskNode']")
    protected WebElement HumanTaskNode;
    @FindBy(xpath = "//button[contains(text(),'Notification')]")
    protected WebElement notificationFlow;
    @FindBy(xpath = "(//p[normalize-space()='Parent dataset']//..//..//..//..//..//div//mat-icon)[1]")
    protected WebElement parentDatasetsSettingsIcon;
    @FindBy(xpath = "(//p[normalize-space()='Parent dataset']//..//..//..//..//..//div//mat-icon)[2]")
    protected WebElement parentDatasetsPlusIcon;
    @FindBy(xpath = "(//p[normalize-space()='Parent dataset']//..//..//..//..//..//div//mat-icon)[3]")
    protected WebElement parentDatasetsDeleteIcon;
    @FindBy(xpath = "//span[contains(text(),'Only allow extension to new org levels - At least ')]")
    protected WebElement atLeastOneOrgOp;
    @FindBy(xpath = "//span[contains(text(),'Only allow extension to new org levels - At most o')]")
    protected WebElement atMostOneOrgOp;
    @FindBy(xpath = "//span[contains(text(),'Only allow updates for existing org levels - Exact')]")
    protected WebElement updatesExactlyOneOrgOp;
    @FindBy(xpath = "//span[contains(text(),'Only allow updates for existing org levels - At mo')]")
    protected WebElement updatesAtMostOneOrgOp;
    @FindBy(xpath = "//span[contains(text(),'Only allow updates for existing org levels - At le')]")
    protected WebElement updatesAtLeastOneOrgOp;
    @FindBy(xpath = "//span[contains(text(),'Allow extension or updates for org levels - Exactl')]")
    protected WebElement extOrUpdatesExactlyOneOrgOp;
    @FindBy(xpath = "//span[contains(text(),'Allow extension or updates for org levels - At lea')]")
    protected WebElement extOrUpdatesAtLeastOneOrgOp;
    @FindBy(xpath = "//span[contains(text(),'Allow extension or updates for org levels - At mos')]")
    protected WebElement extOrUpdatesAtMostOneOrgOp;
    @FindBy(xpath = "//span[normalize-space()='Allow viewing only']")
    protected WebElement allowViewingOnlyOp;
    @FindBy(xpath = "//button[normalize-space()='Automation_Testing_DND']")
    protected WebElement automationTestingDNDFlow;
    @FindBy(xpath = "//span[contains (text(),'Display Data')]")
    protected WebElement displayDataOption;
    @FindBy(xpath = "//td[normalize-space()='Display Data']//..//label//span//input")
    protected WebElement displayDataCheckbox;
    @FindBy(xpath = "//span[contains (text(),'Enable Partner Data restriction')]")
    protected WebElement enablePartnerDataOption;
    @FindBy(xpath = "//td[normalize-space()='Manage Data']//..//label//span//input")
    protected WebElement manageDataCheckbox;
    @FindBy(xpath = "//span[contains (text(),'Maintain Datasets')]")
    protected WebElement maintainDatasetsOption;
    @FindBy(xpath = "//div[normalize-space()='Display Data']")
    protected WebElement displayDataVerif;
    @FindBy(xpath = "//div[normalize-space()='Enable Partner Data restriction']")
    protected WebElement enablePartnerDataVerif;
    @FindBy(xpath = "//div[normalize-space()='Maintain Datasets']")
    protected WebElement maintainDatasetsVerif;
    @FindBy(xpath = "//div[normalize-space()='Org levels']")
    protected WebElement OrgLevelWidgetLabel;
    @FindBy(xpath = "//pros-org-level-widget//div[@class='f-col state-container']")
    protected WebElement defaultOrgLevelMsg;
    @FindBy(xpath = "//pros-org-level-widget//p[contains(text(),'here')]")
    protected WebElement hereButtonOrgLevelWidget;
    @FindBy(xpath = "//p[normalize-space()='Plant Data']/../../..//mat-icon[@fonticon='fa-chevron-right']")
    protected WebElement expandPlantDataHierarchyORGWidget;


    @FindBy(xpath = "(//p[contains(text(),'Plant Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Created on')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement createdOnPlantHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Plant Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Created by')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement createdByPlantHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Plant Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Modified on')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement modifiedOnPlantHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Plant Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Modified by')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement modifiedByPlantHierarchyOrgWidget;
    @FindBy(xpath = "//input[@placeholder='Search columns']")
    protected WebElement searchBarOrgWidgetConfig;
    @FindBy(xpath = "(//p[contains(text(),'Plant Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Action control')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement ActionControlPlantHierarchyOrgWidget;
    @FindBy(xpath = "//lib-search[@placeholder='Search columns']//mat-icon[@fonticon='fa-times']")
    protected WebElement searchBarCrossOrgWidgetConfig;
    @FindBy(xpath = "(//p[contains(text(),'Plant Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Splitting indicator')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement SplittingIndicatorPlantHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Valuation Data')]/ancestor::mat-tree-node//ancestor::mat-tree-node//div[3]//lib-button//mat-icon)[1]")
    protected WebElement containerValuationDataHierarchyORGWidget;
    @FindBy(xpath = "(//p[contains(text(),'Valuation Data')]/ancestor::mat-tree-node//ancestor::mat-tree-node//div[3]//button)[1]")
    protected WebElement expandValuationDataHierarchyORGWidget;

    @FindBy(xpath = "(//p[contains(text(),'Valuation Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Created on')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement createdOnValuationHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Valuation Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Created by')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement createdByValuationHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Valuation Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Modified on')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement modifiedOnValuationHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Valuation Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Modified by')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement modifiedByValuationHierarchyOrgWidget;
    @FindBy(xpath = "(//p[contains(text(),'Valuation Data')]/ancestor::mat-tree-node/following-sibling::mat-tree-node//*[contains(text(),'Valuation Cat.')]/ancestor::mat-tree-node//div[2]//lib-checkbox)[1]")
    protected WebElement valuationCatValuationHierarchyOrgWidget;
    @FindBy(xpath = "//lib-button[@icon='times']")
    protected WebElement closeOrgLeveConfigSheet;
    @FindBy(xpath = "//pros-org-level-widget//div[contains(text(),'Plant Data 17')]")
    protected WebElement plantDataTabOrgWidget;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[1]")
    protected WebElement firstRowPlantData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[2]")
    protected WebElement secondRowPlantData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[3]")
    protected WebElement thirdRowPlantData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[4]")
    protected WebElement fourthRowPlantData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[5]")
    protected WebElement fifthtRowPlantData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[6]")
    protected WebElement sixthRowPlantData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[7]")
    protected WebElement seventhRowPlantData;
    @FindBy(xpath = "//pros-org-level-widget//div[contains(text(),'Valuation Data 17')]")
    protected WebElement ValuationDataTabOrgWidget;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[1]")
    protected WebElement firstRowValuationtData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[2]")
    protected WebElement secondRowValuationData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[3]")
    protected WebElement thirdRowValuationData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[4]")
    protected WebElement fourthRowValuationData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[5]")
    protected WebElement fifthtRowValuationData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[6]")
    protected WebElement sixthRowValuationData;
    @FindBy(xpath = "//pros-org-level-widget//thead//tr[1]//th[7]")
    protected WebElement seventhRowValuationData;
    @FindBy(xpath = "//lib-text-line//p[contains(text(),' Org levels ')]")
    protected WebElement orgLevelConfigButton;
    @FindBy(xpath = "//pros-widget-configuration-setting//button//*[contains(text(),' Visible only ')]")
    protected WebElement OrgLevelVisibleOnly;


    //column search for org level widgets
    @FindBy(xpath = "//h4[normalize-space()='Org levels']")
    protected WebElement orgLevels;
    @FindBy(xpath = "//div[@class='mat-tooltip-trigger column-header'][normalize-space()='MRP Type']")
    protected WebElement mrpTypeColumn;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),'Planning Time Fence')]")
    protected WebElement planningTimeFenceColumn;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),'Plant Date No Use')]")
    protected WebElement plantDateNoUseColumn;
    @FindBy(xpath = "(//table/thead/tr[2]/th[count(//table/thead/tr/th[.=' MRP Type ']/preceding-sibling::th)+1])[1]//lib-button")
    protected WebElement mrpTypeColumnFilterIcon;
    @FindBy(xpath = "(//table/thead/tr[2]/th[count(//table/thead/tr/th[.=' Planning Time Fence ']/preceding-sibling::th)+1])[1]//lib-button")
    protected WebElement planningTimeFenceFilterIcon;
    @FindBy(xpath = "//p[normalize-space()='Equals']")
    protected WebElement equalsfilter;
    @FindBy(xpath = "//p[normalize-space()='Does not equal']")
    protected WebElement doesNotEqualfilter;
    @FindBy(xpath = "//p[normalize-space()='Contains']")
    protected WebElement containsFilter;
    @FindBy(xpath = "//button[contains(text(),'Contains')]")
    protected WebElement containsOperator;
    @FindBy(xpath = "//p[normalize-space()='Contains']//following::input[@aria-invalid='false']")
    protected WebElement addValueForContainsFilter;
    @FindBy(xpath = "//p[normalize-space()='Equals']//following::input[@aria-invalid='false']")
    protected WebElement addValueEqualsFilter;
    @FindBy(xpath = "//p[normalize-space()='Does not equal']//following::input[@aria-invalid='false']")
    protected WebElement addValueDoesNotEqualsFilter;
    @FindBy(xpath = "//p[normalize-space()='Begins with']//following::input[@aria-invalid='false']")
    protected WebElement addValueBeginsWithFilter;
    @FindBy(xpath = "//p[normalize-space()='Ends with']//following::input[@aria-invalid='false']")
    protected WebElement addValueEndsWithFilter;
    @FindBy(xpath = "//button[contains(text(),'Equals')]")
    protected WebElement equalsOperator;
    @FindBy(xpath = "//button[contains(text(),'Does not equal')]")
    protected WebElement doesNotEqualOperator;
    @FindBy(xpath = "//button[contains(text(),'Begins with')]")
    protected WebElement beginsWithOperator;
    @FindBy(xpath = "//button[contains(text(),'Ends with')]")
    protected WebElement endsWithOperator;

    @FindBy(xpath = "//label[@for='M0-input']//span[@class='mat-checkbox-inner-container']")
    protected WebElement mrpM0Filter;
    @FindBy(xpath = "//span[contains(@class, 'mat-button-wrapper') and contains(text(), 'Apply')]")
    protected WebElement applybutton;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),'Char Text')]")
    protected WebElement charTextColumn;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),'MRP Type')]/ancestor::table//tr/td[@role='cell' and contains(@class, 'cdk-column-FLD_764982625') ]")
    protected List<WebElement> mrpTypeColumnFilterResults;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),' Planning Time Fence ')]/ancestor::table//tr/td[@role='cell' and contains(@class, 'cdk-column-FLD_903174621') ]")
    protected List<WebElement> planningTimeFenceResults;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),' Plant Date No Use ')]/ancestor::table//tr/td[@role='cell' and contains(@class, 'cdk-column-FLD_403455564') ]")
    protected List<WebElement> plantdateNoUSeResults;
    @FindBy(xpath = "//span[contains(text(), 'Clear')]")
    protected WebElement filterClear;
    @FindBy(xpath = "//div[contains(text(), 'Org levels')]//following::p[contains(normalize-space(), '1 - 5 of')]")
    protected WebElement orgLevelPaginationCount;
    @FindBy(xpath = "//button[contains(text(),' Is empty ')]")
    protected WebElement isEmptyOperator;

    @FindBy(xpath = "//tr[2]/th[count(//th/div[contains(text(),'Plant Date No Use')]/../preceding-sibling::*)+1]//div[@class=\"menu-box f-col\"]")
    protected WebElement plantDateNoUseFilterIcon;

    @FindBy(xpath = "//span[normalize-space()='Custom Range']")
    protected WebElement customRangeFilter;
    @FindBy(xpath = "//div[@class='f-row calendar-container']//div[1]//mat-calendar[1]//mat-calendar-header[1]//div[1]//div[1]//button[1]//span[2]")
    protected WebElement customSelectStartMonth;
    @FindBy(xpath = "//span[contains(@class, 'mat-calendar-body-cell-content') and contains(@class, 'mat-calendar-body-today') and text()=' 2024 ']")
    protected WebElement selectCurrentYear;
    @FindBy(xpath = "//span[normalize-space()='JAN']")
    protected WebElement selectJanuaryMonth;
    @FindBy(xpath = "//button[@aria-label='January 1, 2024']//span[@class='mat-calendar-body-cell-content mat-focus-indicator'][normalize-space()='1']")
    protected WebElement firstJanuary;
    @FindBy(xpath = "//span[contains(text(),'FEB 2024')]")
    protected WebElement customSelectEndMonth;
    @FindBy(xpath = "//span[normalize-space()='MAR']")
    protected WebElement selectMarchMonth;
    @FindBy(xpath = "//button[@aria-label='March 1, 2024']//span[@class='mat-calendar-body-cell-content mat-focus-indicator'][normalize-space()='1']")
    protected WebElement firstMarch;

    /*
     *Transformation daxe for child Creation Flow
     */
    @FindBy(xpath = "//button[normalize-space()='Transformation daxe for child Creation']")
    protected WebElement transformationDaxeForChildCreationFlowOp;
    @FindBy(xpath = "//span[normalize-space()='G -- Gram']")
    protected WebElement gramOptionWeight;
    @FindBy(xpath = "(//td[@class='mat-cell cdk-cell cdk-column-STATUS mat-column-STATUS ng-star-inserted'])[1]")
    protected WebElement statusForFirstRecord;
    @FindBy(xpath = "(//td[@class='mat-cell cdk-cell cdk-column-STATUS mat-column-STATUS ng-star-inserted'])[2]")
    protected WebElement statusForSecondRecord;
    @FindBy(xpath = "//p[text()=' Material Master     ']//..//..//..//mat-icon[@fonticon='fa-eraser']")
    protected WebElement deleteIconProfile;
    @FindBy(xpath = "//span[normalize-space()='English']")
    protected WebElement englishLanguageDropdown;

    /*
     *Classification with Integration Flow
     */
    @FindBy(xpath = "//button[normalize-space()='Classification with Integration']")
    protected WebElement classificationWithIntegrationFlow;
    @FindBy(xpath = "(//p[normalize-space()='Unit of Measurement']/ancestor::*[@class='f-col field-row']//input[@data-placeholder='Select any one...'])[1]")
    protected WebElement mmInputUOM;
    @FindBy(xpath = "//p[normalize-space()='NUMBER OF ROWS']//..//..//..//input")
    protected WebElement classificationWithIntegrationNumberOfRowsInput;
    @FindBy(xpath = "//p[normalize-space()='NUMBER OF DECKS']//..//..//..//input")
    protected WebElement classificationWithIntegrationNumberOfDecksInput;
    @FindBy(xpath = "//p[contains (text(),'ADDITIONAL FEATURES')]")
    protected WebElement classificationWithIntegrationAdditionalFeaturesLabel;
    @FindBy(xpath = "//p[contains (text(),'ADDITIONAL FEATURES')]//..//..//..//div//input")
    protected WebElement classificationWithIntegrationAdditionalFeaturesInput;
    @FindBy(xpath = "//p[normalize-space()='TYPES']//..//..//..//div//input")
    protected WebElement classificationWithIntegrationTypesInput;

    @FindBy(xpath = "(//lib-chip[contains(@class, 'custom-filter')]//p[contains(text(), 'Testing Pu')]/ancestor::button)[1]")
    protected WebElement chipRetention;
    @FindBy(xpath = "//p[contains(text(), 'Testing Pu')]/ancestor::lib-chip//span[contains(@class, 'ng-star-inserted') and contains(text(), 'k')]")
    protected WebElement countInk;
    @FindBy(xpath = "//p[contains(text(), '1 - 50 of')]")
    protected WebElement paginationCount;

    @FindBy(xpath = "//div[@class='timeline-item ng-star-inserted']//p[@class='base ng-star-inserted']")
    protected List<WebElement> recentAcitivity;

    @FindBy(xpath = "//span[normalize-space()='Reviewer']")
    protected WebElement rejectToReviewer;

    @FindBy(xpath = "//p[normalize-space()='Critical data elements only']//..//..//lib-slide-toggle")
    protected WebElement cdeToggleRecentActivity;

    @FindBy(xpath = "//p[normalize-space()='Material Master']//ancestor::td//..//td//lib-button[@icon='download']")
    protected WebElement importMaterialMaster;

    @FindBy(xpath = "(//mat-accordion[@class='mat-accordion lib-accordion']//tbody//tr//input)[1]")
    protected WebElement fieldsForMappingSapType;

    @FindBy(xpath = "(//mat-accordion[@class='mat-accordion lib-accordion']//tbody//tr//input)[2]")
    protected WebElement fieldsForMappingMatType;

    @FindBy(xpath = "//span[normalize-space()='SAP Number']")
    protected WebElement sapNumberMap;

    @FindBy(xpath = "//mat-accordion[@class='mat-accordion']//mat-expansion-panel")
    protected List<WebElement> allLogsInitialCutover;

    @FindBy(xpath = "//span[normalize-space()='Running']")
    protected List<WebElement> runningStatus;

    //CounUpdateTaskFolder
    @FindBy(xpath = "//p[contains(text(),'of') and @class='base no-wrap ng-star-inserted']")
    protected WebElement totalRecordsInTasks;
    @FindBy(xpath = "//span[normalize-space()='Request have been auto-claimed and can be accessed via my requests']")
    protected WebElement recordAutoClaimedSuccessfully;
    @FindBy(xpath = "//span[normalize-space()='Reviewer']")
    protected WebElement reviewerSendForCorrection;
    @FindBy(xpath = "//span[normalize-space()='AT85 Initiator (automate_at85_initiator@yopmail.com)']")
    protected WebElement at85Initiator;
    @FindBy(xpath = "//span[normalize-space()='Request has been successfully delegated']")
    protected WebElement recordDelegatedSuccessfully;
    @FindBy(xpath = "//span[normalize-space()='Request has been successfully reassigned']")
    protected WebElement recordReassignedSuccessfully;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-user-plus' and @data-mat-icon-name='fa-user-plus']")
    protected WebElement reassignIcon;
    @FindBy(xpath = "//div[contains(@class,'mat-menu-content ng-tns')]//p[normalize-space()='AT85 Admin']")
    protected WebElement at85Admin;
    @FindBy(xpath = "//p[normalize-space()='AT85 Admin' and @class='base ng-star-inserted']")
    protected WebElement at85AdminForReassign;
    @FindBy(xpath = "//span[normalize-space()='Request has been successfully reassigned']")
    protected WebElement recordReassignSuccessfully;
    @FindBy(xpath = "//div[@class='mdo-search-pill f-row']//input[@data-placeholder='Search']")
    protected WebElement searchReassignIcon;

    @FindBy(xpath = "(//button[@role='menuitem'])[1]")
    protected WebElement menuOptionDynamicContent;
    @FindBy(xpath = "(//div[@class='mat-ripple mat-menu-ripple'])[1]")
    protected WebElement firstOptionDatasetDynamicContent;
    @FindBy(xpath = "(//button[normalize-space()='Name'])[1]")
    protected WebElement nameFieldOptionDynamicContent;
    @FindBy(xpath = "//span[@class='ql-object']")
    protected WebElement pillOfDynamicContent;

    @FindBy(xpath = "(//*[name()='rect'][@class='ql-stroke'])[1]")
    protected WebElement imageEditorIcon;
    @FindBy(xpath = "(//*[name()='circle'][@class='ql-fill'])[1]")
    protected WebElement verifiedAttachedImage;

    @FindBy(xpath = "//p[contains(text(),'Description Rule')]")
    protected WebElement descriptionRuleFlowOp;
    @FindBy(xpath = "//td[normalize-space()='Maintain Datasets']//..//label//span//input")
    protected WebElement maintainDatasetsCheckbox;
    @FindBy(xpath = "(//span[contains (text(),'Delete Dataset')])[1]")
    protected WebElement deleteDatasetsOption;
    @FindBy(xpath = "//div[normalize-space()='Delete Dataset']")
    protected WebElement deleteDatasetsVerif;
    @FindBy(xpath = "//span[normalize-space()='Manufacturer Part Number']//following-sibling::mat-icon")
    protected WebElement filterManufPartNuCross;
    @FindBy(xpath = "//p[contains(text(),'Removing field will require all the condiions to b')]")
    protected WebElement removingFieldMessage;

    //Bulk Request
    @FindBy(xpath = "//button[normalize-space()='Group by']")
    protected WebElement groupByButton;
    @FindBy(xpath = "//p[normalize-space()='Bulk request']")
    protected WebElement bulkRequestButton;
    @FindBy(xpath = "//p[normalize-space()='None']")
    protected WebElement noneButton;
    @FindBy(xpath = "//p[normalize-space()='Bulk request']/../following-sibling::mat-icon")
    protected WebElement bulkRquestHelpIcon;
    @FindBy(xpath = "//div[contains(text(),'This feature groups requests by bulk request ID, consolidating them under one entry and enabling bulk actions')]")
    protected WebElement helpTextBulkRequest;
    @FindBy(xpath = "//button[normalize-space()='Dataset']")
    protected WebElement datasetStaticFilter;
    @FindBy(xpath = "//button[normalize-space()='Flow']")
    protected WebElement flowStaticFilter;
    @FindBy(xpath = "//input[@placeholder='Type to search']")
    protected WebElement searchInFilter;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-download']")
    protected WebElement downloadBulkRequest;
    @FindBy(xpath = "//span[normalize-space()='Open']")
    protected WebElement openExcelWeb;
    @FindBy(xpath = "//body")
    protected WebElement bodyWebElement;
    @FindBy(xpath = "//div[normalize-space()='Custom']")
    protected WebElement customGroupBy;
    @FindBy(xpath = "//button[normalize-space()='Clear all filters']")
    protected WebElement clearAllFilters;
    @FindBy(xpath = "//p[normalize-space()='Material Master']/../../../../following-sibling::div//p[normalize-space()='Material Type']")
    protected WebElement materialTypeFieldInFilter;
    @FindBy(xpath = "//span[normalize-space()='Group by:']/..")
    protected WebElement groupByWithBulkAndCustomIcon;
    @FindBy(xpath = "//div[@class=\\\"ms-OverflowSet-item item-108\\\"]")
    protected List<WebElement> elementsInNavigationTabExcel;
    @FindBy(xpath = "//span[normalize-space()='Claim']")
    protected WebElement claimBulkAction;
    @FindBy(xpath = "//span[contains(text(),'records has started and might take some time to complete')]")
    protected WebElement claimBulkActionToastMessage;
    @FindBy(xpath = "//tr//mat-icon[contains(@fonticon,'ellipsis')]")
    protected WebElement elipsisIconForBulkActions;
    @FindBy(xpath = "//span[normalize-space()='AT85 Admin (automate_at85_admin@yopmail.com)']")
    protected WebElement AT85AdminDelegate;
    @FindBy(xpath = "//span[normalize-space()='The request has been unclaimed and moved to inbox folder']")
    protected WebElement unclaimActionToastMessage;
    @FindBy(xpath = "//span[contains(text(),'The process of cancelling')]")
    protected WebElement cancelActionToastMessage;
    @FindBy(xpath = "(//lib-spinner[@class='ng-star-inserted'])/ancestor::lib-button")
    protected WebElement loadingStateIcon;
    @FindBy(xpath = "(//div[normalize-space()='Action is queued for processing. Please wait for some time.'])[4]")
    protected WebElement loadingStateIconValidationMessage;
    @FindBy(xpath = "//p[contains(text(),'1 - 50')]/../following-sibling::lib-button//mat-icon")
    protected WebElement nextPageInListView;


    /*
     *Parent and child integration Flow
     */
    @FindBy(xpath = "//button[normalize-space()='Parent and child integration']")
    protected WebElement parentChildIntegrationFlow;
    @FindBy(xpath = "(//tbody/tr/td/lib-label/span)[1]")
    protected WebElement systemErrorsFirstRecordReason;
    @FindBy(xpath = "//h4[normalize-space()='Failed records']")
    protected WebElement failedRecordsHeader;
    @FindBy(xpath = "(//div//a[normalize-space()='View More'])[1]")
    protected WebElement viewMoreFailedRecords;
    @FindBy(xpath = "//h4[normalize-space()='System error']")
    protected WebElement systemErrorHeading;

    @FindBy(xpath = "//span[contains(.,'Module')]")
    protected WebElement moduleDatasetDashboard;
    @FindBy(xpath = "//span[contains(.,'Material Master')]")
    protected WebElement materialMasterOptionMetric;
    @FindBy(xpath = "//p[normalize-space()='Field']/ancestor::div//input[@mattooltipposition='right']")
    protected WebElement fieldInputMetric;
    @FindBy(xpath = "//span[normalize-space()='Overall DQ Score']")
    protected WebElement overallDQScoreOptionInputField;
    @FindBy(xpath = "//span[normalize-space()='Sum']")
    protected WebElement sumAggregrationOperator;
    @FindBy(xpath = "//span[contains (text(), 'Include field as distinct')]")
    protected WebElement includeFieldAsDistinctToggle;

    @FindBy(xpath = "//lib-input[@label='Scale from']//div[@class='input-date-time f-row mdo-field-input']//input")
    protected WebElement scaleFromField;
    @FindBy(xpath = "//lib-input[@label='Scale to']//div[@class='input-date-time f-row mdo-field-input']//input")
    protected WebElement scaleToField;
    @FindBy(xpath = "//lib-input[@label='Scale step size']//div[@class='input-date-time f-row mdo-field-input']//input")
    protected WebElement scaleStepSizeField;

    @FindBy(xpath = "//lib-text-line[.=' Data-labels position ']/following-sibling::div//input")
    protected WebElement dataLabelsPostionField;

    @FindBy(xpath = "//lib-text-line[.='Legend position ']/following-sibling::div//input")
    protected WebElement legendPostionField;

    @FindBy(xpath = "//button[normalize-space()='Add to home page']")
    protected WebElement addToHomePageOption;
    @FindBy(xpath = "//p[normalize-space()='Automation Dashboard']")
    protected WebElement automationDashboardHomePage;


    @FindBy(xpath = "//p[contains(text(),'Data model')]")
    protected WebElement dataModelSettings;

    @FindBy(xpath = "//span[.='New data model']")
    protected WebElement newDataModelButton;

    @FindBy(xpath = "//div[@class='f-row plus-action']//lib-button//mat-icon[@fonticon='fa-plus']")
    protected WebElement plusIconDataModelDefinition;

    @FindBy(xpath = "//span[contains (text(),'Active dataset')]")
    protected WebElement activeDatasetOption;

    @FindBy(xpath = "//div[.='Active dataset']//lib-button")
    protected WebElement plusIconActiveDataset;

    @FindBy(xpath = "//button[text()='Child']")
    protected WebElement childOption;

    @FindBy(xpath = "//span[text()='Address Maintenance']")
    protected WebElement addressMaintenanceChildOption;

    @FindBy(xpath = "//lib-text-line[text()='Address Maintenance']")
    protected WebElement addressMaintenanceLabel;

    @FindBy(xpath = "//lib-text-line//p[contains (text(), 'Define Dataset Reference')]")
    protected WebElement defineDatasetReferenceLabel;

    @FindBy(xpath = "//lib-text-line[.=' Define the relationship between the datasets ']/following-sibling::div//input[@placeholder='Select Parent Field']")
    protected WebElement inputParentField;

    @FindBy(xpath = "//lib-text-line[.=' Define the relationship between the datasets ']/following-sibling::div//input[@placeholder='Select Child Field']")
    protected WebElement inputChildField;


    @FindBy(xpath = "//button[text()=' India_Bulk_V2 ']")
    protected WebElement Indiabulk;
    @FindBy(xpath = "//tbody/tr[2]/td[1]/lib-button[1]/button[1]")
    protected WebElement Elipseicons;
    @FindBy(xpath = "//button[text()=' View process log ']")
    protected WebElement Viewprocesslogs;
    @FindBy(xpath = "//input[@placeholder='Search']")
    protected WebElement searchrecord;
    @FindBy(xpath = "//lib-text-line[@class='ng-star-inserted']//p[@class='base no-wrap ng-star-inserted']")
    protected WebElement Applyrecord;
    @FindBy(xpath = "//span[contains(@class, 'mat-expansion-indicator')]")
    protected WebElement processdropdown;
    @FindBy(xpath = "//div[contains(@class, 'task-container')]")
    protected WebElement taskoption;
    @FindBy(xpath = "//input[@placeholder='Search by record number']")
    protected WebElement inboxsearch;
    @FindBy(xpath = "//div[contains(text(), 'Inbox')]")
    protected WebElement inboxtab;
    @FindBy(xpath = "//div[@matripple and @class='mat-ripple mat-menu-ripple'][1]")
    protected WebElement Approvebutton;
    @FindBy(xpath = "//lib-button[@class='mat-menu-trigger ng-star-inserted']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-major']")
    protected WebElement Aprovebuttondropdown;
    @FindBy(xpath = "//button[text()='Send for correction']")
    protected WebElement sendforcorrection;
    @FindBy(xpath = "//textarea[@placeholder='Add comment here...']")
    protected WebElement correctioncomment;
    @FindBy(xpath = "//input[@placeholder='Search by record number']")
    protected WebElement Mytasksearch;
    @FindBy(xpath = "//h4[contains(text(), 'Reject task')]")
    protected WebElement rejecttsk;
    @FindBy(xpath = "(//ul[@class='f-row mdo-button-group'])[2]//mat-icon | //tbody/tr[1]/td[1]//button//span//mat-icon | (//lib-button[@icon='ellipsis-h']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//mat-icon[@role='img'])[last()]")
    protected WebElement threeDotsMyTask;
    @FindBy(xpath = "//h4[contains(text(), 'Reject task')]/../..//lib-button")
    protected WebElement CrossRejectTask;
    @FindBy(xpath = "//div[contains(@class, 'mat-ripple') and contains(@class, 'mat-menu-ripple')][1]")
    protected WebElement approveDropdown;
    @FindBy(xpath = "//span[contains(text(),'IN_CHG_Initiator')]")
    protected WebElement ChgInitiator;
    @FindBy(xpath = "//span[contains(text(),'IN_CHG_Finance')]")
    protected WebElement ChgFinanceStep;
    @FindBy(xpath = "//input[@placeholder='Value']")
    protected WebElement SentforCorrectionStep;
    @FindBy(xpath = "//span[contains(text(),'IN_CHG_Quality')]")
    protected WebElement ChgQuality;
    @FindBy(xpath = "(//div[@class='f-col state-container'])[3]")
    protected WebElement similarRecordWidgetOneView;

    @FindBy(xpath = "//p[normalize-space()='here']")
    protected WebElement similarWidgetHere;

    @FindBy(xpath = "//div[@class='f-row input-actions']//mat-icon")
    protected WebElement createNewBusinessRule;

    @FindBy(xpath = "//span[normalize-space()='Duplicate Rule']")
    protected WebElement duplicateRuleSelect;

    @FindBy(xpath = "//span[normalize-space()='Completeness'] ")
    protected WebElement categoryCompletness;

    @FindBy(xpath = "//input[@formcontrolname='fieldSearch']")
    protected WebElement fieldSearchRule;

    @FindBy(xpath = "//span[normalize-space()='Text Field']")
    protected WebElement textFieldSelect;

    @FindBy(xpath = "(//mat-slider[@role='slider'])[2]")
    protected WebElement SliderDuplicateRule;

    @FindBy(xpath = "//input[@placeholder='Type error message']")
    protected WebElement errorMessageField;

    @FindBy(xpath = "//input[@placeholder='Type flow name to add']")
    protected WebElement selectBusinessRule;

    @FindBy(xpath = "//p[normalize-space()='Duplicate Rule']")
    protected WebElement duplicateRule;

    @FindBy(xpath = "//div[@class='total-count']//lib-text-line//p")
    protected WebElement noRecordsFound;

    @FindBy(xpath = "//lib-text-line[@class='mat-tooltip-trigger info-link']//p[normalize-space()='Refresh']")
    protected WebElement refreshButton;

    @FindBy(xpath = "//div[@class='total-count']")
    protected WebElement recordCount;

    @FindBy(xpath = "//span[normalize-space()='Radio']//mat-icon")
    protected List<WebElement> radioFieldSelect;

    @FindBy(xpath = "//lib-text-line[@class='mat-tooltip-trigger info-link disabled']//p[normalize-space()='Refresh']")
    protected WebElement refreshButtonDisabled;

    @FindBy(xpath = "//mat-icon[@libhtmltooltip='Click to view duplicates.']")
    protected WebElement viewDuplicates;

    @FindBy(xpath = "//table[@class='mat-table cdk-table mat-elevation-z0']//tbody//tr")
    protected List<WebElement> duplicateRecordRows;

    @FindBy(xpath = "//table[@class='mat-table cdk-table mat-elevation-z0']//tbody//tr//td")
    protected List<WebElement> duplicateRecordsValue;

    @FindBy(xpath = "//lib-button[@icon='times']")
    protected WebElement crossIconForClaimPopup;

    @FindBy(xpath = "//button[normalize-space()='Two_stepFlow']")
    protected WebElement twoStepFlow;

    @FindBy(xpath = "//li/lib-button[contains(@icon,\"ellipsis\")]")
    protected WebElement threeDotsForMyTasks;

    @FindBy(xpath = "//button[normalize-space()='OneViewFlow']")
    protected WebElement oneViewFlow1;

    @FindBy(xpath = "//lib-text-line[normalize-space()='hierarchy attachment']/following::div//lib-text-line//p//span")
    protected WebElement browseIconForHierarchyField;
    @FindBy(xpath = "//img[@class='attachment-icon']")
    protected WebElement uploadedImageIcon;

    @FindBy(xpath = "(//lib-text-line[.=' Language Grid ']/following::div//mat-icon[@fonticon='fa-chevron-right'])[1]")
    protected WebElement nextPageLanguageGrid;

    @FindBy(xpath = "//p[normalize-space()='Daxe Module']")
    protected WebElement daxeModuleStep;

    @FindBy(xpath = "//th[contains(text(),'Business rule')]//ancestor::table//button")
    protected WebElement firstValueOFDaxeRule;

    @FindBy(xpath = "//p[contains(text(),'All fields but Transient fields, for selected hier')]")
    protected WebElement transientFieldCopyMessage;

    @FindBy(xpath = "(//lib-text-line[.='SAP Number'])[1]/following::div[1]//input")
    protected WebElement sapNumberInput;

    @FindBy(xpath = "//tbody[@role='rowgroup']//tr//td[normalize-space()='SAP Number']")
    protected WebElement sapNumberLabelProcessLog;

    @FindBy(xpath = "//span[contains (text(), 'qwer')]")
    protected WebElement qwertyClassOption;

    @FindBy(xpath = "//div[@matripple='' and @class='mat-ripple mat-menu-ripple'][1]")
    protected WebElement approveBtnMytask;

    @FindBy(xpath = "//*[contains(text(),'Action performed')]//ancestor::lib-text-line//following-sibling::div[contains(@class,'value-col')]//span")
    protected WebElement actionPerformedststatus;
    @FindBy(xpath = "//*[contains(text(),'Step')]//ancestor::lib-text-line//following-sibling::lib-text-line/p")
    protected WebElement stepStatusProcesslog;
    @FindBy(xpath = "//*[contains(text(),'Task owner')]//ancestor::lib-text-line//following-sibling::lib-text-line/p")
    protected WebElement taskownerStatus;


    @FindBy(xpath = "//mat-expansion-panel-header[@aria-expanded='true']")
    protected WebElement processLogExpandedOrNot;

    @FindBy(xpath = "//input[@placeholder='Search']")
    protected WebElement searchingRecordNumber;

    @FindBy(xpath = "//p[normalize-space()='Tasks']/../following-sibling::div//p[@class='base no-wrap ng-star-inserted']")
    protected WebElement countAgainstTaskFolder;


    @FindBy(xpath = "//p[@class='base no-wrap ng-star-inserted' and contains(text(),'Material Master')]")
    protected WebElement materialMasterData;

    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted' and contains(text(),'FlowForAutomation')]")
    protected WebElement flowForAutomation;

    @FindBy(xpath = "(//p[normalize-space()='AT85 Admin'])[1]/../../../..//mat-icon[ancestor::div//p[normalize-space()='System']]")
    protected WebElement threeDotLatestRecord;

    @FindBy(xpath = "(//p[normalize-space()='AT85 Admin'])[1]/../../../..//mat-icon")
    protected WebElement threeDotRequestedByAT85;

    @FindBy(xpath = "//div[@class='f-col flow-list-section cr-locking-error-container ng-star-inserted' and .//h4[contains(text(),'An active change request exists for this dataset')] and .//p[contains(text(),'As per the dataset settings only one change request can be initiated at a time')]] ")
    protected WebElement changeRequestLock;

    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted' and contains(., 'Material Master')]")
    protected WebElement selectMaterialOnOneView;

    @FindBy(xpath = "//span[contains(text(), 'Record creation request saved successfully')]")
    protected WebElement validationForEditRecord;

    @FindBy(xpath = "//span[contains(text(), 'Inbox request saved successfully')]")
    protected WebElement validationForApproveRecord;

    @FindBy(xpath = "//td[@class='mat-cell cdk-cell cdk-column-OBJECTNUMBER mat-column-OBJECTNUMBER ng-star-inserted']//lib-text-line//mark[contains(text(), 'MT')]")
    protected WebElement openSearchedRecord;

    @FindBy(xpath = "//p[contains(text(), 'Material Master')]")
    protected WebElement oneViewMaterialMaster;

    @FindBy(xpath = "//div[mat-icon[@data-mat-icon-name='fa-inbox']]//lib-text-line//p[text()='Tasks']")
    protected WebElement homeTabTasksBttn;

    @FindBy(xpath = "//button[@role='menuitem' and normalize-space(text())='ChildFLowForAutomation']")
    protected WebElement childFlowForAutomation;

    @FindBy(xpath = "//div[normalize-space(text())='Purchase Info Record 0']")
    protected WebElement childRecord;

    @FindBy(xpath = "//p[normalize-space(text())='PIR SAP Value']/following::input[1]\n")
    protected WebElement PirValue;

    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted' and contains(text(),'PurchaseInfoAutomation')]")
    protected WebElement purchaseInfoAutomationFlow;


    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-menu-item ng-star-inserted' and contains(text(),'PurchaseInfoAutomation')]")
    protected WebElement editPurchaseInfo;

    @FindBy(xpath = "//p[normalize-space(text())='Purchase Info Record']")
    protected WebElement purchaseDataset;

    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-times' and @role='img']")
    protected WebElement datasetCrossicon;

    @FindBy(xpath = "//div[normalize-space(text())='Purchase Info Record 1']")
    protected WebElement ClickchildRecord;

    @FindBy(xpath = "//p[contains(text(),'An active change request exists')]")
    protected WebElement activeChangeChld;
    
    @FindBy(xpath = "//button[text()=' BulkFlowQAR ']")
    protected WebElement bulkflow;
    
    @FindBy(xpath="//lib-chip//button//span[normalize-space(text())='Group by']")
    protected WebElement groupBy;
    @FindBy(xpath = "//p[normalize-space()='Flow']")
    protected WebElement groupFlow;
    
    @FindBy(xpath = "//button[normalize-space()='Dataset']")
    protected WebElement groupByFlowDataset;


    @FindBy(xpath = "//input[@type='text' and @placeholder='Type to search' and contains(@class, 'mat-input-element')]")
    protected WebElement groupByFlowDatasetSearch;
    @FindBy(xpath = "//span[@class='mat-checkbox-inner-container']")
    protected WebElement clickCheckbox;
    @FindBy(xpath = "//button[normalize-space()='Flow']")
    protected WebElement groupByFlowFilter;
    @FindBy(xpath = "//span[contains(.,\" BulkFlowQAR\")]/ancestor::label")
    protected WebElement clickFlowCheckbox;
    @FindBy(xpath = "//table//*[contains(text(),'Material Master')]/ancestor::tr//lib-button[contains(@icon,'square')]")
    protected WebElement groupFlowExpandIcon;
    @FindBy(xpath = "//button[contains(text(),'Claim')]")
    protected WebElement claimButton;
    @FindBy(xpath = "//span[normalize-space()='The request has been claimed and moved to My requests folder']")
    protected WebElement claimMessage;
    @FindBy(xpath = "//div[contains(text(), 'My Task')]")
    protected WebElement clickMyTask;
    @FindBy(xpath = "//button[contains(text(),'Unclaim')]")
    protected WebElement unclaimButton;
    @FindBy(xpath = "//span[normalize-space()='The request has been unclaimed and moved to inbox folder']")
    protected WebElement unclaimMessage;
    @FindBy(xpath = "(//p[normalize-space()='AT85 Admin'])[8]/ancestor::tr//mat-icon")
    protected WebElement recordAtFourth;

    @FindBy(xpath = "//lib-text-line[normalize-space()='HERS Material Grid']/following-sibling::lib-button-group//lib-button[@libhtmltooltip='Add record']//mat-icon")
    protected WebElement addRecordIconHersMaterialGrid;

    @FindBy(xpath = "(//lib-text-line[normalize-space()='Manufacturer Material Description']/following::div//input)[1]")
    protected WebElement materialHersDescField;

    @FindBy(xpath = "(//mat-label[normalize-space()='Manufacturer']//following-sibling::div//input)[2]")
    protected WebElement inputFieldManufacturerHersMaterial;

    @FindBy(xpath = "(//table[@role='table'])[2]//tr//td[2]//mat-icon")
    protected WebElement elipsisIconExistHersMaterialGridRecord;

    @FindBy(xpath = "//tbody/tr[2]/td[4]/div[1]/div[1]/lib-input[1]/div[1]/div[1]//input")
    protected WebElement editDescriptionHersMaterialGrid;

    
    @FindBy(xpath="//p[normalize-space()='Base Unit of Measure']//..//..//..//div//input | //p[normalize-space()='Base Unit of Measure']/ancestor::*[@class='f-col field-row']//input[not(@type='hidden')]")
    protected WebElement baseUnitOfMeasure;
    
    @FindBy(xpath="//mat-option[@role='option']")
    protected WebElement optionValue;
    
    @FindBy(xpath="//mat-icon[@data-mat-icon-name='fa-angle-down']")
    protected WebElement dropDownToSelectValue;



    @FindBy(xpath = "//button[contains(text(),'TestForAutomationDontTouch')]")
    protected WebElement testForAutomationDontTouchFlow;

    @FindBy(xpath = "//td[contains(text(), 'An active change request exists for the record')]")
    protected WebElement crValidationInSysError;

    @FindBy(xpath = "//p[text()='hierarchy attachment']/following::p[contains(text(),'Drag')]/following::input[@class='drag-input']")
    protected WebElement attachmentHierarchy;

    @FindBy(xpath = "//div[contains(text(), 'HERS Material 0')]")
    protected WebElement childRecordHers;

    @FindBy(xpath = "//div[@role='tab']//div[contains(text(), 'HERS Material')]")
    protected WebElement clickOnChildDatasetInProcessLog;

    @FindBy(xpath = "//p[starts-with(text(), 'FUSE')]")
    protected WebElement childRecordInLogs;

    @FindBy(xpath = "//button[contains(text(), 'HersFlowForAutomation')]")
    protected WebElement hersFlow;

    @FindBy(xpath = "(//input[@placeholder='Search'])[2]")
    protected WebElement newFormSearch;

    @FindBy(xpath = "//lib-text-line[text()='ABRSV_1']")
    protected WebElement abrsv_1;

    @FindBy(xpath = "//h1[contains(text(),'Class type')]//ancestor::lib-section//following-sibling::mat-list//*[@fonticon=\"fa-angle-up\"]")
    protected List<WebElement> classTypesExpandArrowButtons;

    @FindBy(xpath = "//mat-icon[@fonticon='fa-upload']")
    protected WebElement exportDataIcon;

    @FindBy(xpath = "//span[contains (text(),'Header data')]//..//span//input[@type='checkbox']")
    protected WebElement checkboxHeaderDataInExport;

    @FindBy(xpath = "(//p[@class='small no-wrap ng-star-inserted'])[1]")
    protected WebElement firstExportedRecord;

    @FindBy(xpath = "(//mat-expansion-panel//td[3])//p")
    protected WebElement recordCountExported;

    @FindBy(xpath = "(//p[contains(text(),'Header Data.')])[1]")
    protected WebElement fileNameExported;

    @FindBy(xpath = "(//lib-label)[1]//span")
    protected WebElement statusExportedRecord;

    @FindBy(xpath = "//h4[contains(text(),'Export')]/ancestor::div//lib-button[@icon='times']")
    protected WebElement crossIconExportPage;

    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-bell']")
    protected WebElement notificationIcon;

    @FindBy(xpath = "(//th[contains(text(),'Status')]/ancestor::table//span)[1]")
    protected WebElement jobsStatus;
    @FindBy(xpath = "((//p[contains(text(),'CSV Data export')])[1]/following::lib-label//span)[1]")
    protected WebElement jobsStatusCsvDataExport;

    @FindBy(xpath = "(//div[@class='f-col sidesheetcontent-listing']//td//p)[1]")
    protected WebElement firstNotificationText;

    @FindBy(xpath = "(//div[@class='f-col sidesheetcontent-listing']//td//p)[2]")
    protected WebElement firstNotificationTime;

    @FindBy(xpath = "//lib-button[@libtooltip='Click to un-assign']")
    protected List<WebElement> selectedDaxeRule;

    @FindBy(xpath = "//p[contains(.,'Name')]/ancestor::div//input")
    protected WebElement nameInputDataModel;

    @FindBy(xpath = "//h4[contains(text(),'Inbox')]/ancestor::div[contains(@class,'table')]//input")
    protected WebElement selectAllGroupByFlowRecords;

    @FindBy(xpath = "//span[contains(text(),'Download')]")
    protected WebElement downloadAllRecordsGroupByFlow;

    @FindBy(xpath = "//span[normalize-space()='WHEEL -- BEARING']")
    protected WebElement wheelbearingClassOption;

    @FindBy(xpath = "//button[normalize-space()='Basic Data 1']")
    protected WebElement selectbascidata1;

    @FindBy(xpath = "(//p[contains(text(),'X-Plant Material Status')]//..//..//..//div//input)[1]")
    protected WebElement xplantstatus;

    @FindBy(xpath = "//button[normalize-space()='Header data']")
    protected WebElement selectheaderdata;

    @FindBy(xpath = "//button[normalize-space()= 'Sales Tax Grid Automation']")
    protected WebElement gridexportfunctionality;

    @FindBy(xpath = "//*[.=\" Export \"]/ancestor::div[contains(@class,'breadcrum-toolbar')]/lib-button")
    protected WebElement closeExportsidesheet;

    @FindBy(xpath = "(//p[normalize-space()='Sales Tax Grid (Header Data).'])[1]")
    protected WebElement downloadExportGridFile;


    @FindBy(xpath = "//button[contains(text(),'Approve')]")
    protected WebElement approveButtonGroupByFlow;

    @FindBy(xpath = "//h4[normalize-space()='Rules']")
    protected WebElement rulesHeader;

    @FindBy(xpath = "//p[normalize-space()='Header+Plant']")
    protected WebElement headerPlantRule;

    @FindBy(xpath = "(//h4[normalize-space()='Dependency rules']/ancestor::div//button//mat-icon[@fonticon='fa-times'])[1]")
    protected WebElement crossIconDependencyRule;

    @FindBy(xpath = "//span[normalize-space()='Create']")
    protected WebElement createButtonDependencyRule;

    @FindBy(xpath = "//mat-icon[normalize-space()='add']")
    protected WebElement addButtonDependencyRule;

    @FindBy(xpath = "//button[normalize-space()='New rule']")
    protected WebElement newRuleOption;

    @FindBy(xpath = "//lib-text-line//p[normalize-space()='Source']/following::div[1]//input")
    protected WebElement inputSourceField;

    @FindBy(xpath = "//lib-text-line//p[normalize-space()='Target']/following::div[1]//input")
    protected WebElement inputTargetField;

    @FindBy(xpath = "//span[contains (text(), 'Material Type')]")
    protected WebElement materialTypeOption;

    @FindBy(xpath = "//span[@class='mat-option-text'][normalize-space()='Plant']")
    protected WebElement plantOption;

    @FindBy(xpath = "//input[@placeholder='Value']")
    protected WebElement inputValueSourceField;
    @FindBy(xpath = "(//span[@class='mat-option-text'][normalize-space()='Spare Part'])[1]")
    protected WebElement sparePartOptionSource;
    @FindBy(xpath = "//pros-field-type-based-control[@class='ng-star-inserted']//input[@placeholder='Type to search']")
    protected WebElement inputValueTargetField;
    @FindBy(xpath = "//span[normalize-space()='PLANT 0001']")
    protected WebElement plant0001OptionTarget;

    @FindBy(xpath = "//div[@class='f-row breadcrum-head']//div[@class='f-spacer']/following::lib-button//span[text()='Save']")
    protected WebElement saveCondition;

    @FindBy(xpath = "(//lib-text-line//h4[normalize-space()='Dependency form']/ancestor::div//button//mat-icon)[1]")
    protected WebElement closeDependencyForm;

    @FindBy(xpath = "(//lib-text-line//h4[normalize-space()='Material Master']/ancestor::div//button//mat-icon)[1]")
    protected WebElement closeFormNRules;

    @FindBy(xpath = "//p[normalize-space()='0002 -- Prospecta US Plant2'] | //p[normalize-space()='0002 -- Prospecta US Plant']")
    protected WebElement Plant0002HierarchyLabel;

    @FindBy(xpath = "//div[@class='f-row']//mat-icon[@fonticon='fa-plus']")
    protected WebElement addNewConditionButton;

    @FindBy(xpath = "(//span[@class='mat-option-text'][normalize-space()='Prospecta US Plant2'])[1]")
    protected WebElement plant0002OptionTarget;

    //not using now, but need for future use
//    @FindBy(xpath="//p[normalize-space()='Rule 1']/ancestor::span//lib-button//button")
//    protected WebElement elipssisIconRule1;
//
//    @FindBy(xpath="//button[normalize-space()='Rename']")
//    protected WebElement renameOption;
//
//    @FindBy(xpath="(//lib-input)[2]")
//    protected WebElement inputFieldRuleName;

    @FindBy(xpath = "//p[normalize-space()='Plant+Header']")
    protected WebElement plantHeaderRule;

    @FindBy(xpath = "(//span[@class='mat-option-text'][normalize-space()='Waste'])[1]")
    protected WebElement wasteOptionSource;

    @FindBy(xpath = "//span[normalize-space()='Due']")
    protected WebElement dueStaticFilter;

    @FindBy(xpath = "//span[normalize-space()='Requested By']")
    protected WebElement requestedByStaticFilter;


    @FindBy(xpath = "//input[@data-placeholder='Search filter']")
    protected WebElement searchFilterRequestedBy;

    @FindBy(xpath = "//span[(contains(text(),'AT85 Initiator'))]/preceding-sibling::span")
    protected WebElement AT85InitiatorCheckbox;

    @FindBy(xpath = "//div[3]/table[1]/tbody[1]/tr")
    protected List<WebElement> listOfBeforeAfterLogs;

    @FindBy(xpath = "//span[normalize-space()='Submit']/ancestor::li//lib-button[@icon=\"caret-down\"]")
    protected WebElement submitDropdownButton;

    @FindBy(xpath = "(//span[@class='ng-star-inserted' and text()='DRAFT'])[1]")
    protected WebElement draftRecordInMyTask;

    @FindBy(xpath = "(//li/lib-button[contains(@icon, 'ellipsis')])[1]\n")
    protected WebElement ellipsisIconMyTask;

    @FindBy(xpath = "(//span[normalize-space()='Base Unit of Measure'])[1]")
    protected WebElement buomOption;

    @FindBy(xpath = "(//span[@class='mat-option-text'][normalize-space()='Mechanics'])[1]")
    protected WebElement mechanicsOptionTarget;

    @FindBy(xpath = "(//span[@class='mat-option-text'][normalize-space()='Percentage'])[1]")
    protected WebElement percentageOptionTarget;

    @FindBy(xpath = "//div//span//label[text()='Plant Data ']/following::mat-option//span[normalize-space()='MRP Type']")
    protected WebElement mrpTypeOptionSource;

    @FindBy(xpath = "//span[normalize-space()='Purchasing Org']")
    protected WebElement purchaseOrgOptionTarget;

    @FindBy(xpath = "//span[normalize-space()='MPS, fixing type -1-']")
    protected WebElement m1MrpTypeOptionSource;

    @FindBy(xpath = "//span[normalize-space()='0001']")
    protected WebElement purchaseOrg0001OptionTarget;

    @FindBy(xpath = "//p[normalize-space()='Unit Weight']/ancestor::*[contains (@class,'two-column-layout_')]//input[not(@type='hidden')]")
    protected WebElement unitWeightFieldGrid;

    @FindBy(xpath = "(//span[@class='mat-option-text'][normalize-space()='Unit1'])[1]")
    protected WebElement unit1OptionTarget;

    @FindBy(xpath = "//span[contains (text(), 'Unit Weight')]")
    protected WebElement unitWeightOption;

    @FindBy(xpath = "//p[normalize-space()='Plant+Grid']")
    protected WebElement plantGridRule;

    @FindBy(xpath = "//p[normalize-space()='Plant+Plant']")
    protected WebElement plantPlantRule;

    @FindBy(xpath = "//span[normalize-space()='M1 -- MPS, fixing type -1-']")
    protected WebElement m1MrpTypeOption;

    @FindBy(xpath = "(//h4[normalize-space()='Form view']/ancestor::div//lib-button//mat-icon[@fonticon='fa-times'])[1]")
    protected WebElement closeFormview;

    //some locators needs to be deleted [AT85-TC-120]
    @FindBy(xpath = "//lib-label/span[contains(text(),'Text')]")
    protected WebElement textTypeFieldForLength;
    @FindBy(xpath = "//lib-label/span[contains(text(),'URL')]")
    protected WebElement urlTypeFieldForLength;
    @FindBy(xpath = "//lib-label/span[contains(text(),'LIST')]")
    protected WebElement listTypeFieldForLength;
    @FindBy(xpath = "//lib-label/span[contains(text(),'EMAIL')]")
    protected WebElement emailTypeFieldForLength;
    @FindBy(xpath = "//lib-label/span[contains(text(),'Activate/Deactivate')]")
    protected WebElement activateDeactivateTypeFieldForLength;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-text']")
    protected WebElement textTypeHeaderLength;
    @FindBy(xpath = "(//p[normalize-space()='Length']/following::div/input)[1]")
    protected WebElement fieldLengthDropDown;
    @FindBy(xpath = "span[normalize-space()='Fields updated successfully.ok']")
    protected WebElement updatedFieldMessage;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-link']")
    protected WebElement urlTypeHeaderLength;
    @FindBy(xpath = "//mat-icon[@fontset='mdo-icons-light' and @fonticon='fa-list-ul'][1]")
    protected WebElement listTypeHeaderLength;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-toggle-on']")
    protected WebElement activateDeactivateLength;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-at']")
    protected WebElement emailTypeLength;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-angle-down']")
    protected WebElement gridListDownIcon;
    @FindBy(xpath = "//mat-icon[@fonticon='fa-angle-up']")
    protected WebElement gridListUpIcon;
    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-table']")
    protected WebElement gridTypeLength;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-text mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement gridTextLengthField;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-link mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement gridUrlLengthField;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-list-ul mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement gridListTypeField;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-at mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement gridEmailtypeField;
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-toggle-on mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement gridActivateDeactivatefield;


    @FindBy(xpath = "//mat-hint[contains(@class,'mdo-field-hint')]")
    protected WebElement normalMessageFieldType;
    //[till here]

    @FindBy(xpath = "//span[contains(text(),'Record saved as draft successfully')]")
    protected WebElement draftSavedPopup;

    @FindBy(xpath = "(//lib-text-line[.=' Purchase Text Grid ']/following::div//mat-icon[@fonticon='fa-chevron-right'])[1]")
    protected WebElement nextPagePurchaseTextGrid;

    @FindBy(xpath = "//span[contains (text(),'Ball Bearings')]")
    protected WebElement ballBearingsOption;


    @FindBy(xpath = "//mat-error[contains(text(),'The maximum supported length is 30 characters')]")
    protected WebElement formValidationMsg;

    @FindBy(xpath = "//span[@class='mat-simple-snack-bar-content']")
    protected WebElement formToastMsg;


    //Related data column filter locators
    @FindBy(xpath = "//h4[normalize-space()='Related data']")
    protected WebElement relatedData;
    @FindBy(xpath = "//div[@class='mat-tooltip-trigger column-header'][normalize-space()='Manufacturer Country']")
    protected WebElement manufacturerCountry;
    @FindBy(xpath = "(//h4[contains(text(),'Related data')]/following::div[contains(@class,'f-row mdo-pagination')] )[1]")
    protected WebElement relatedDataWidgetPaginationCount;
    @FindBy(xpath = "(//table/thead/tr[2]/th[count(//table/thead/tr/th[.=' Manufacturer Country ']/preceding-sibling::th)+1])[1]//lib-button")
    protected WebElement manufacturercountryFilterIcon;
    @FindBy(xpath = "//label[@for='IND-input']")
    protected WebElement manufactCountryINDFilter;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),' Manufacturer Country ')]/ancestor::table//tr/td[@role='cell' and contains(@class, 'cdk-column-FLD_780154791') ]")
    protected List<WebElement> manufactCountryFilterResults;
    @FindBy(xpath = "//label[@for='AU-input']")
    protected WebElement manufactCountryAUFilter;
    @FindBy(xpath = "//div[@class='mat-tooltip-trigger column-header'][normalize-space()='Functional Location Label']")
    protected WebElement functionalLocationLabelColumn;
    @FindBy(xpath = "(//table/thead/tr[2]/th[count(//table/thead/tr/th[.=' Functional Location Label ']/preceding-sibling::th)+1])[1]//lib-button")
    protected WebElement functionalLocationLabelFilterIcon;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),' Functional Location Label ')]/ancestor::table//tr/td[@role='cell' and contains(@class, 'cdk-column-FLD_374383316') ]")
    protected List<WebElement> functionalLocationLabelFilterResults;
    @FindBy(xpath = "//div[@class='mat-tooltip-trigger column-header'][normalize-space()='Valid From']")
    protected WebElement validFromColumn;
    @FindBy(xpath = "//tr[2]/th[count(//th/div[contains(text(),' Valid From ')]/../preceding-sibling::*)+1]//div[@class='root custom-date-range-calender']")
    protected WebElement validFromFilterIcon;
    @FindBy(xpath = "//th[@role='columnheader']//div[contains(text(),' Valid From ')]/ancestor::table//tr/td[@role='cell' and contains(@class, 'cdk-column-FLD_269541297') ]")
    protected List<WebElement> validFromFilterResults;


    @FindBy(xpath = "(//label[contains(@class, \"mat-checkbox-layout\")])[1]//input[@type=\"checkbox\"]")
    protected WebElement inboxCheckboxForMultiple;

    @FindBy(xpath = "(//label[contains(@class, \"mat-checkbox-layout\")])[2]//input[@type=\"checkbox\"]")
    protected WebElement inboxCheckbox;

    @FindBy(xpath = "//textarea[@matinput and @cdktextareaautosize and contains(@class, 'mat-input-element')]")
    protected WebElement cancelReasonBox;

    @FindBy(xpath = "(//label[contains(@class, \"mat-checkbox-layout\")])[3]//input[@type=\"checkbox\"]")
    protected WebElement inboxCheckbox2;

    @FindBy(xpath = "//snack-bar-container//span[contains(text(), 'The process of claiming 2 records has started and might take some time to complete')]\n")
    protected WebElement ClaimedRecordpopup;

    @FindBy(xpath = "//snack-bar-container//span[contains(text(), 'The process of canceling 2 records has started and might take some time to complete')]")
    protected WebElement cancelPopup;

    @FindBy(xpath = "//span[@class='mat-button-wrapper' and contains(text(), 'Clear Selection')]")
    protected WebElement ClearSelectionBttn;

    @FindBy(xpath = "//button[normalize-space()='Un-Claim']")
    protected WebElement unclaimButtonMyTasks;

    @FindBy(xpath = "//span[@class='mat-simple-snack-bar-content' and text()='The request has been unclaimed and moved to inbox folder']\n")
    protected WebElement unclaimPopup;

    @FindBy(xpath = "(//lib-spinner[@class='ng-star-inserted'])[1]\n")
    protected WebElement loader;

    @FindBy(xpath = "//div[text()=' Action is queued for processing. Please wait for some time. ']")
    protected WebElement loaderVadiationMessage;

    @FindBy(xpath = "//span[@class='mat-option-text' and text()=' AT85 User (automate_at85_user@yopmail.com) ']")
    protected WebElement AT85UserDelegate;


    @FindBy(xpath = "//p[contains(text(),'Sales Tax Grid')]/ancestor::tr//p[not (@style)]")
    protected WebElement countOfRecordsAtSalesTaxGridExport;


    @FindBy(xpath = "//span[normalize-space()='Create new flow']")
    protected WebElement createNewFlow;

    @FindBy(xpath = "//h4[normalize-space()='Create new flow']")
    protected WebElement createNewFlowHeading;

    @FindBy(xpath = "//p[normalize-space()='Project Name']/ancestor::div//input")
    protected WebElement projectNameInput;

    @FindBy(xpath = "//div[@class='label-text-overflow']/ancestor::div//textarea[@data-placeholder='Enter project description']")
    protected WebElement projectDescriptionInput;

    @FindBy(xpath = "//mat-error[contains(.,'Maximum character limit (50) exceeded for Project Name')]")
    protected WebElement projectNameError;

    @FindBy(xpath = "//mat-error[contains(.,'Maximum character limit (200) exceeded for Project Description')]")
    protected WebElement projectDescriptionError;

    @FindBy(xpath = "//mat-error[contains(.,'Spaces are not allowed in Project Name')]")
    protected WebElement projectNameErrorWithSpace;

    @FindBy(xpath = "//lib-button[@icon='times']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']")
    protected WebElement closeIconCreateNewFlow;

    @FindBy(xpath = "//div[@class='f-row list-pagination ng-star-inserted']//lib-button[@icon='chevron-right']")
    protected WebElement nextPageTeam;

    @FindBy(xpath = "//div[@class='f-row list-pagination ng-star-inserted']//lib-button[@icon='chevron-left']")
    protected WebElement prevPageTeam;

    @FindBy(xpath = "//div[@class='mat-tab-label-content'][normalize-space()='Team members']")
    protected WebElement teamMemberButton;

    @FindBy(xpath = "//div[@class='f-row list-pagination ng-star-inserted']//button[contains(@class,'mdo-disabled')]")
    protected WebElement defaultFirstPreDisabledPagination;

    @FindBy(xpath = "(//p[text()='Attachment one view']/following::p[contains(text(),'Drag files here or')])[1]/following::input[1]")
    protected WebElement attachmentOneViewField;

    @FindBy(xpath = "(//p[text()='attachment one view plant']/following::p[contains(text(),'Drag files here or')])[1]/following::input[1]")
    protected WebElement attachmentOneViewPlantField;

    @FindBy(xpath = "//p[contains(text(),'OneView.png')]")
    protected WebElement oneViewPngAttachment;

    @FindBy(xpath = "//p[contains (text(),'MdoRest.jpeg')]")
    protected WebElement mdoRestJpegAttachment;

    @FindBy(xpath = "//lib-pagination-v2[@class='ng-star-inserted']//div[@class='f-row mdo-pagination']//p")
    protected WebElement paginationValueRolesAndPermission;

    @FindBy(xpath = "//lib-pagination-v2[@class='ng-star-inserted']//lib-button[@icon='chevron-right']")
    protected WebElement nextPageRolesAndPermission;

    @FindBy(xpath = "//lib-pagination-v2[@class='ng-star-inserted']//lib-button[@icon='chevron-left']")
    protected WebElement previousPageRolesAndPermission;

    @FindBy(xpath = "//div//h4[text()='Roles and permissions']/following::div/input")
    protected WebElement searchInRolesAndPermission;

    @FindBy(xpath = "//div[contains(@style,'visibility: visible;')]//p")
    protected WebElement manufacturerHersGridPaginationValue;

    @FindBy(xpath = "//p[normalize-space()='default date Parent']/following::input[1]")
    protected WebElement defaultDateParentField;
    @FindBy(xpath = "//p[normalize-space()='Default Date Child']/following::input[1]")
    protected WebElement defaultDateChildField;


    @FindBy(xpath = "//p[normalize-space()='SAP Number']")
    protected WebElement selectSAPNumberFilter;


    @FindBy(xpath = "//div[@class='f-row']//div[@class='mdo-search-pill f-row']//input")
    protected WebElement searchFieldForms;

    @FindBy(xpath = "//div[@class='f-row ng-star-inserted']//lib-pagination-v2//p")
    protected WebElement paginationValueForms;

    @FindBy(xpath = "//th[normalize-space()='Form']")
    protected WebElement formNameHeadingInFormsTable;

    @FindBy(xpath = "//th[normalize-space()='Type']")
    protected WebElement formTypeHeadingInFormsTable;

    @FindBy(xpath = "//a[normalize-space()='Settings']")
    protected WebElement settingsDrool;

    @FindBy(xpath = "//lib-chip[@label='Status:']//button[@class='mdo-filter-pill info']")
    protected WebElement statusFilterJobs;

    @FindBy(xpath = "//span[contains(.,'RUNNING')]/ancestor::div[@class='dropdown-option text-overflow']//mat-checkbox")
    protected WebElement runningStatusFilterJobs;

    @FindBy(xpath = "//span[contains(.,'SCHEDULED')]/ancestor::div[@class='dropdown-option text-overflow']//mat-checkbox")
    protected WebElement scheduledStatusFilterJobs;

    @FindBy(xpath = "//span[contains(.,'COMPLETED')]/ancestor::div[@class='dropdown-option text-overflow']//mat-checkbox")
    protected WebElement completedStatusFilterJobs;

    @FindBy(xpath = "//span[contains(.,'FAILED')]/ancestor::div[@class='dropdown-option text-overflow']//mat-checkbox")
    protected WebElement failedStatusFilterJobs;

    @FindBy(xpath = "//span[contains(.,'CANCELLED')]/ancestor::div[@class='dropdown-option text-overflow']//mat-checkbox")
    protected WebElement cancelledStatusFilterJobs;

    @FindBy(xpath = "//h4[normalize-space()='Packages']")
    protected WebElement packagesHeading;

    @FindBy(xpath = "//button[normalize-space()='Edit']")
    protected WebElement editPackages;

    @FindBy(xpath = "//button[normalize-space()='Technical log']")
    protected WebElement technicalLogPackages;

    @FindBy(xpath = "//button[normalize-space()='Delete']")
    protected WebElement deletePackages;

    @FindBy(xpath = "(//div[@id='target_form_tab_0']//div)[1]")
    protected WebElement headerDataAreaForms;

    @FindBy(xpath = "//div[@class='root']//div[@class='f-row mdo-pagination']//p")
    protected WebElement paginationValueBusinessRules;


    @FindBy(xpath = "//span[contains (text(),'Key field')]")
    protected WebElement keyFieldToggle;

    @FindBy(xpath = "//span[contains (text(),'Non-editable')]")
    protected WebElement nonEditableToggle;

    @FindBy(xpath = "//mat-slide-toggle[@class='mat-slide-toggle mat-primary ng-valid ng-touched ng-dirty mat-checked']")
    protected WebElement enabledNonEditableToggle;
    @FindBy(xpath = "//lib-text-line[contains(.,'Unique row')]/following-sibling::div//input")
    protected WebElement uniqueRowSearchField;

    @FindBy(xpath = "//p[@class='xsmall strong no-wrap ng-star-inserted'][normalize-space()='Name']")
    protected WebElement nameLabelDataset;


    //For Related Data Widgets:
    @FindBy(xpath = "//div[normalize-space()='Related data']")
    protected WebElement relatedDataWidgetLabel;
    @FindBy(xpath = "//pros-related-data-widget//div[@class='f-col state-container']")
    protected WebElement defaultRelatedDataMsg;
    @FindBy(xpath = "//pros-related-data-widget//div[@class='text-container']//lib-text-line[1]")
    protected WebElement defaultRelatedDataMsgHere;
    @FindBy(xpath = "//pros-related-data-widget//p[contains(text(),'here')]")
    protected WebElement hereButtonRelatedDataWidget;
    @FindBy(xpath = "//p[normalize-space()='Functional Location']/ancestor::mat-tree-node//mat-icon[@fonticon='fa-chevron-right']")
    protected WebElement expandFunctionalLocationRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Functional Location')]/following::mat-tree-node//*[contains(text(),'Created on')]/preceding::lib-checkbox)[last()]")
    protected WebElement createdOnFunctionalLocationRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Functional Location')]/following::mat-tree-node//*[contains(text(),'Created by')]/preceding::lib-checkbox)[last()]")
    protected WebElement createdByFunctionalLocationRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Functional Location')]/following::mat-tree-node//*[contains(text(),'Modified on')]/preceding::lib-checkbox)[last()]")
    protected WebElement modifiedOnFunctionalLocationRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Functional Location')]/following::mat-tree-node//*[contains(text(),'Modified by')]/preceding::lib-checkbox)[last()]")
    protected WebElement modifiedByFunctionalLocationRelatedDataWidget;
    @FindBy(xpath = "//p[normalize-space()='Functional Location']/ancestor::mat-tree-node//mat-icon[@fonticon='fa-chevron-down']")
    protected WebElement collapseFunctionalLocationRelatedDataWidget;

    @FindBy(xpath = "//p[normalize-space()='Equipment Master']/ancestor::mat-tree-node//mat-icon[@fonticon='fa-chevron-right']")
    protected WebElement expandEquipmentRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Equipment Master')]/following::mat-tree-node//*[contains(text(),'Created on')]/preceding::lib-checkbox)[last()]")
    protected WebElement createdOnEquipmentRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Equipment Master')]/following::mat-tree-node//*[contains(text(),'Created by')]/preceding::lib-checkbox)[last()]")
    protected WebElement createdByEquipmentRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Equipment Master')]/following::mat-tree-node//*[contains(text(),'Modified on')]/preceding::lib-checkbox)[last()]")
    protected WebElement modifiedOnEquipmentRelatedDataWidget;
    @FindBy(xpath = "(//p[contains(text(),'Equipment Master')]/following::mat-tree-node//*[contains(text(),'Modified by')]/preceding::lib-checkbox)[last()]")
    protected WebElement modifiedByEquipmentRelatedDataWidget;
    @FindBy(xpath = "//p[normalize-space()='Equipment Master']/ancestor::mat-tree-node//mat-icon[@fonticon='fa-chevron-down']")
    protected WebElement collapseEquipmentRelatedDataWidget;

    @FindBy(xpath = "//pros-related-data-widget//div[contains(text(),'Functional Location 1')]")
    protected WebElement functionalLocationTabRelatedWidget;
    @FindBy(xpath = "//pros-related-data-widget//thead//tr[1]//th[1]")
    protected WebElement firstRowFunctionalLocation;
    @FindBy(xpath = "//pros-related-data-widget//thead//tr[1]//th[2]")
    protected WebElement secondRowFunctionalLocation;
    @FindBy(xpath = "//pros-related-data-widget//thead//tr[1]//th[3]")
    protected WebElement thirdRowFunctionalLocation;
    @FindBy(xpath = "//pros-related-data-widget//thead//tr[1]//th[4]")
    protected WebElement fourthRowFunctionalLocation;
    @FindBy(xpath = "//lib-text-line//p[contains(text(),' Related data ')]")
    protected WebElement relatedDataConfigButton;

    @FindBy(xpath = "//p[normalize-space()='Attachment']/following::div[@class='mdo-field-input import-files']//input")
    protected WebElement attachmentFieldEmailTemplate;

    @FindBy(xpath = "//p[contains (text(),'MdoRest.jpeg')]")
    protected WebElement mdoRestjpegAttachment;

    @FindBy(xpath = "//div[@data-placeholder='Type / to add dynamic Object']//p")
    protected WebElement emailSubjectWorkflowType;

    @FindBy(xpath = "//lib-input//div[@class='f-col mdo-field mdo-disabled']")
    protected WebElement quickPreviewEmailSubjectWorkflowType;

    @FindBy(xpath = "//lib-button[@class='lib-button ng-star-inserted']//mat-icon")
    protected WebElement cancelIconAttachmentField;

    @FindBy(xpath = "//td[contains(@class,'mat-column-startTime')]")
    protected WebElement jobStartTime;

    @FindBy(xpath = "//td[contains(@class,'mat-column-endTime')]")
    protected WebElement jobFinishTime;

    @FindBy(xpath = "//div[@class='cursor ng-star-inserted']//p[@class='base no-wrap ng-star-inserted'][normalize-space()='Material Type']")
    protected WebElement materialTypeFilterProfile;

    @FindBy(xpath = "//div[contains(text(),'Material Type')]/descendant::mat-icon")
    protected WebElement materialTypeSelectedProfile;

    @FindBy(xpath = "(//p[normalize-space()='Material Type'])[1]")
    protected WebElement materialTypeFilterOptionProfile;

    @FindBy(xpath = "//input[@placeholder='Select...']")
    protected WebElement selectMaterialTypeFilterProfile;

    @FindBy(xpath = "//span[normalize-space()='Not equals']")
    protected WebElement notEqualOperatorOptionProfile;

    @FindBy(xpath = "//span[normalize-space()='Range']")
    protected WebElement rangeOperatorOptionProfile;

    @FindBy(xpath = "//div[@class='mdo-search-pill f-row']//input[@data-placeholder='Search fields'] | //div[@class='f-row']//lib-search[@placeholder='Search']/child::div//input[@placeholder='Search']")
    protected WebElement formSearchField;

    @FindBy(xpath = "//lib-text-line[contains(.,'Sequence field')]/following-sibling::div//input")
    protected WebElement sequenceField;

    @FindBy(xpath = "//span[normalize-space()='.DOC']")
    protected WebElement attachmentTypeDoc;

    @FindBy(xpath = "//span[normalize-space()='.XLS']")
    protected WebElement attachmentTypeXls;

    @FindBy(xpath = "//div[@class='ql-editor ql-blank']//p")
    protected WebElement attachmenetFieldHelp;

    @FindBy(xpath = "//span[contains(.,'Multi select')]/parent::label//span[@class='mat-slide-toggle-thumb']")
    protected WebElement multiSelectEnableDisableToggle;

    @FindBy(xpath = "//span[@class='mat-slide-toggle-bar']//input[@aria-checked='true']")
    protected WebElement multiSelectToggleEnable;

    @FindBy(xpath = "//span[@class='mat-slide-toggle-bar']//input[@aria-checked='false']")
    protected WebElement multiSelectToggleDisable;

    @FindBy(xpath = "//span[normalize-space()='Request Type']")
    protected WebElement requestTypeAttachmentType;

    @FindBy(xpath = "//td[normalize-space()='Display Data']/ancestor::tbody//div//mat-icon[@aria-haspopup='menu']")
    protected WebElement menuIconForDisplayData;

    @FindBy(xpath = "//span[contains (text(),'Display Data')]")
    protected WebElement displayDataOptionFromMenu;

    @FindBy(xpath = "//td[normalize-space()='Display Data']/ancestor::tbody//div//lib-button//mat-icon")
    protected WebElement dataRestrictionFilterForDisplayData;

    @FindBy(xpath = "//span[contains (text(),'Active dataset')]")
    protected WebElement activeDatasetOptionDataRestriction;

    @FindBy(xpath = "//span[contains (text(),'Address Main')]")
    protected WebElement addressMaintenanceOptionDataRestriction;

    @FindBy(xpath = "//h4[normalize-space()='Data restrictions']/following::lib-button//span[text()='Save']")
    protected WebElement saveButtonDataRestriction;

    @FindBy(xpath = "//span[normalize-space()='Field Name']")
    protected WebElement fieldNameOption;
    @FindBy(xpath = "//span[normalize-space()='Smart Tab']")
    protected WebElement smartTab;
    @FindBy(xpath = "//input[@type='text' and @min='null']")
    protected WebElement smartTabName;
    @FindBy(xpath = "//input[@placeholder='Select Project...']")
    protected WebElement daxeProjectForm;
    @FindBy(xpath = "//input[@placeholder='Select element tag...']")
    protected WebElement daxeProjectElementTag;
    @FindBy(xpath = "//span[text()=' Daxe Creation ']")
    protected WebElement daxeScript;
    @FindBy(xpath = "//span[text()=' daxe-grid ']")
    protected WebElement daxeelement;
    @FindBy(xpath = "//span[text()=' Daxe-XP ']")
    protected WebElement wrongDaxeScript;


    @FindBy(xpath = "//span[contains(text(),'.DOC')]/parent::button//mat-icon[@class='mat-icon notranslate filter-removal-icon fa-times mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement docFileTypeRemoveIcon;

    @FindBy(xpath = "//p[normalize-space()='Name']/ancestor::div//input")
    protected WebElement nameInputNewDataModel;

    @FindBy(xpath = "//h4[normalize-space()='Data model']/ancestor::div//input[@placeholder='Search']")
    protected WebElement dataModelSearch;

    @FindBy(xpath = "//p[normalize-space()='Label']/ancestor::div//textarea[@data-placeholder='Dataset label']")
    protected WebElement labelInputNewDataModel;

    @FindBy(xpath = "//p[contains (text(),'Define Dataset Reference')]/ancestor::div//input[@placeholder='DatasetRefField']")
    protected WebElement defineDatasetReferenceInputNewDataModel;

    @FindBy(xpath = "//p[contains (text(),'relationship between')]/ancestor::div//mat-icon[contains(@data-mat-icon-name,'fa-trash-alt')]")
    protected WebElement deleteIconDefineRelationDatasetNewDataModel;

    @FindBy(xpath = "//p[normalize-space()='+ Add another field']")
    protected WebElement addAnotherFieldNewDataModel;

    @FindBy(xpath = "//span[normalize-space()='Reference Record']")
    protected WebElement referenceRecordOption;

    @FindBy(xpath = "//span[normalize-space()='City Postal Code']")
    protected WebElement cityPostalCodeOption;

    @FindBy(xpath = "//p[normalize-space()='Field Name']/following::lib-button[@icon='lock-open-alt'][1]")
    protected WebElement openLockIconForFieldName;

    @FindBy(xpath = "//p[normalize-space()='Field Name']/following::lib-button[@icon='lock'][1]")
    protected WebElement lockedIconForFieldName;

    @FindBy(xpath = "//div[@class='ql-container ql-snow']//p")
    protected WebElement chatTypeText;

    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate material-icons mat-ligature-font mat-icon-no-color ng-star-inserted']/../..")
    protected WebElement clickOnSendIcon;


    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate mat-menu-trigger action-icon fa-ellipsis-h mdo-icons-light mat-icon-no-color']")
    protected WebElement chatChannelEllipisIcon;

    @FindBy(xpath = "//button[normalize-space()='Move to section']")
    protected WebElement moveToSection;


    @FindBy(xpath = "//div[@class='f-row breadcrumb-toolbar']//lib-button[@type='plain']//mat-icon[@role='img']")
    protected WebElement crossIconForm;

    @FindBy(xpath = "//span[contains(text(),'Discarded successfully!')]")
    protected WebElement fieldsDiscaredSuccessfully;

    @FindBy(xpath = "//span[normalize-space()='Numeric Value']")
    protected WebElement numericDataType;

    @FindBy(xpath = "//input[@data-placeholder='Select']")
    protected WebElement sequenceFieldSelect;

    @FindBy(xpath = "//lib-input[@label='Sequence interval']//input[@type='text']")
    protected WebElement sequenceInterval;

    @FindBy(xpath="//div/div[contains(text(), 'Form Tab')]")
    protected WebElement daxeTab;
    
    @FindBy(xpath="//div[@class='input-date-time f-row mdo-field-input']//input[contains(@class, 'mat-input-element')][1]")
    protected WebElement daxeTabName;

    @FindBy(xpath="//span[text()=' Daxe metadata header ']")
    protected WebElement daxeTabProject;
    
    @FindBy(xpath="//mat-option/span[text()=' daxe-header ']")
    protected WebElement daxeTabelement;
    
    @FindBy(xpath="//div/input[@placeholder='Select script...']")
    protected WebElement daxeProject;
     
    @FindBy(xpath="//div/input[@placeholder='Select element tag...']")
    protected WebElement daxeProjectselection;
    
    @FindBy(xpath="//div/div/div/lib-text-line/p[contains(text(), 'DAXE XP Tab')]")
    protected WebElement daxeTabConfigured;
    
    @FindBy(xpath="//mat-list[4]/mat-list-item//mat-icon")
    protected WebElement hoverMessageDaxeTab;

    @FindBy(xpath = "//div[normalize-space()='Completed']")
    protected WebElement completedTaskTab;

    @FindBy(xpath = "//h4[normalize-space()='Header Data']")
    protected WebElement headerDataLabelForDataset;

    @FindBy(xpath = "//lib-text-line[contains(text(),'Header Data')]/ancestor::span//lib-button[@icon='plus']")
    protected WebElement headerDataPlusIconDataset;

    @FindBy(xpath = "//lib-text-line[contains(text(),'Child')]")
    protected WebElement childHierarchyDataset;

    @FindBy(xpath = "//lib-text-line[contains(text(),'Hierarchy 1')]")
    protected WebElement hierarchy1EditDataset;

    @FindBy(xpath = "//lib-text-line[contains(text(),'Hierarchy 2')]")
    protected WebElement hierarchy2EditDataset;

    @FindBy(xpath = "//lib-text-line[@textcolor='link']")
    protected WebElement urlSummaryLink;

    @FindBy(xpath = "(//h4[normalize-space()='movingRuleDescriptionFlowFromQarToSand'])/following::div//span[contains(text(),'Select')]")
    protected WebElement selectButtonCreateFromExistingPackage;

    @FindBy(xpath = "//button[normalize-space()='Create from existing package']")
    protected WebElement createFromExistingPackageOption;

    @FindBy(xpath = "//h4[normalize-space()='movingRuleDescriptionFlowFromQarToSand']")
    protected WebElement createFromExistingPackageHeading;

    @FindBy(xpath = "(//h4[text()='Packages'])[2]/ancestor::div//input")
    protected WebElement createFromExistingSearchPackage;

    @FindBy(xpath = "//div[normalize-space()='Description']/ancestor::lib-textarea//textarea")
    protected WebElement inputPackageDescription;

    @FindBy(xpath = "//span[normalize-space()='CBAU -- Compatible Unit']")
    protected WebElement cbauMaterialOption;

    @FindBy(xpath = "//button[normalize-space()='Un-claim bulk request']")
    protected WebElement unClaimBulkRequestBtn;

    @FindBy(xpath = "//h4[normalize-space()='Email templates']/ancestor::div//input[@data-placeholder='Search']")
    protected WebElement emailTemplatesSearch;

    @FindBy(xpath = "//span[normalize-space()='CHAR']")
    protected WebElement charDataType;

    @FindBy(xpath = "//span[normalize-space()='Decimal Value']")
    protected WebElement decimalDataType;

    @FindBy(xpath = "//span[normalize-space()='Alternate Number']")
    protected WebElement alternateNumberDataType;

    @FindBy(xpath = "(//p[normalize-space()='Data type']/ancestor::div//div[@class='mdo-field-input']//input)[2]")
    protected WebElement dataTypeDownArrow;

    @FindBy(xpath = "//lib-text-line[normalize-space()='Plant Data']")
    protected WebElement plantDataHierarchy;

    @FindBy(xpath = "//mat-error[.='Name is required']")
    protected WebElement nameRequiredError;
    @FindBy(xpath = "//img[@alt='Google']")
    protected WebElement googleHyperlink;

    @FindBy(xpath = "//div[@class='FPdoLc lJ9FBc']//input[@name='btnK']")
    protected WebElement googleSearchButton;

    @FindBy(xpath = "//span[.=' Dataset ']/ancestor::div//lib-text-line[normalize-space()='Material Master']")
    protected WebElement packageMaterialMasterDataset;

    @FindBy(xpath = "//lib-text-line[@class='text-overflow']//p[normalize-space()='Material Master']")
    protected WebElement MaterialMasterDraggedOption;

    @FindBy(xpath = "//span[text()=' Dataset ']")
    protected WebElement datasetLabelInPackage;

    @FindBy(xpath = "//div[contains(text(),'Form usage')]/following::textarea[1]")
    protected WebElement inputFieldFormUsage;

    @FindBy(xpath = "//div[contains(text(),'Form help')]/following::textarea[1]")
    protected WebElement inputFieldFormHelp;

    @FindBy(xpath = "//p[contains(text(),'Labels')]/following::input[1]")
    protected WebElement inputFieldFormLabels;

    @FindBy(xpath = "//p[normalize-space()='Section']")
    protected WebElement sectionFormComponent;
    @FindBy(xpath = "//p[normalize-space()='Section state']/following::input[1]")
    protected WebElement inputSectionStateField;
    @FindBy(xpath = "//span[normalize-space()='Editable']")
    protected WebElement editableOption;
    @FindBy(xpath = "//span[normalize-space()='Non-Editable']")
    protected WebElement nonEditableOption;

    @FindBy(xpath = "(//p[@class='base ng-star-inserted'][normalize-space()='Header data']/following::div//lib-text-line//p//div)[1]")
    protected WebElement firstValueOfHeaderData;

    @FindBy(xpath = "//p[normalize-space()='Forms']/following::p[1]")
    protected WebElement formCount;

    @FindBy(xpath = "//span[normalize-space()='Created by:']")
    protected WebElement createdByFilterForm;
    @FindBy(xpath = "//div[@class='dropdown-search-wrapper']//input[@placeholder='Search']")
    protected WebElement searchBoxCreatedByFilter;
    @FindBy(xpath = "//span[contains (text(),'nikhil.prospect')]")
    protected WebElement nikhilProspectUserOption;

    @FindBy(xpath = "//tbody/tr[1]/td[2]/div[1]//p")
    protected WebElement firstValueOfForm;

    @FindBy(xpath = "//tbody/tr[1]/td[6]//div[contains (text(),'np')]")
    protected WebElement nikhilProspectIcon;

    @FindBy(xpath = "//span[normalize-space()='Modified by:']")
    protected WebElement modifiedByFilterForm;
    @FindBy(xpath = "//span[normalize-space()='Type:']")
    protected WebElement typeFilterForm;

    @FindBy(xpath = "//lib-chip[@label='Created by:']//mat-icon[@role='img']")
    protected WebElement clearIconCreatedFilter;
    @FindBy(xpath = "//lib-chip[@label='Modified by:']//mat-icon[@role='img']")
    protected WebElement clearIconModifiedFilter;

    @FindBy(xpath = "//lib-chip[@label='Type:']//mat-icon[@role='img']")
    protected WebElement clearIconTypeFilter;

    @FindBy(xpath = "//mat-checkbox//span[contains (text(),'Flow type')]")
    protected WebElement flowTypeOption;
    @FindBy(xpath = "//mat-checkbox//span[contains (text(),'HTML type')]")
    protected WebElement htmlTypeOption;
    @FindBy(xpath = "//mat-checkbox//span[contains (text(),'PDF type')]")
    protected WebElement pdfTypeOption;

    @FindBy(xpath = "//tbody/tr[1]/td[3]//span")
    protected WebElement flowTypeFirstRow;

    @FindBy(xpath = "//span[normalize-space()='Content management']")
    protected WebElement contentManagementPillRoles;

    @FindBy(xpath = "(//p[normalize-space()='List type']/ancestor::form//div[@class='mdo-field-input']//input[@role='combobox'])[1]")
    protected WebElement listTypeDropdown;

    @FindBy(xpath = "//div[@role='listbox']//mat-option//span")
    protected WebElement typeList;

    @FindBy(xpath = "//span[contains(.,'Data referencing')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement DataReferencingToggle;

    @FindBy(xpath = "//span[contains(.,'Search enabled')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement searchEnabledToggle;

    @FindBy(xpath = "//span[contains(.,'Number setting')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement numberSettingToggle;

    @FindBy(xpath = "//span[contains(.,'Permission field')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement permissionFieldToggle;

    @FindBy(xpath = "//span[contains(.,'Transient')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement transientFieldToggle;

    @FindBy(xpath = "//span[contains(.,'Workflow reference')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement workflowReferenceFieldToggle;

    @FindBy(xpath = "//span[contains(.,'Critical data element')]/preceding-sibling::span[@class='mat-slide-toggle-bar']//input")
    protected WebElement criticalDataElementFieldToggle;

    @FindBy(xpath = "//h4[normalize-space()='List values']")
    protected WebElement listValueLabel;

    @FindBy(xpath = "//div[@class='f-row mdo-constrained-right']//lib-button[@type='plain']//mat-icon[@role='img']")
    protected WebElement ellipsesIconListValues;

    @FindBy(xpath = "//button[normalize-space()='Export values']")
    protected WebElement exportValuesButton;

    @FindBy(xpath = "//input[@id='uploader']")
    protected WebElement importValuesButton;

    @FindBy(xpath = "//p[normalize-space()='AutomationCreated_a1']")
    protected WebElement automationCreatedA1Field;

    @FindBy(xpath = "//td[normalize-space()='Maintain Datasets']/following::td//span")
    protected WebElement contentManagementAppliedFilter;

    @FindBy(xpath = "//span[contains (text(),'Repairs Index')]")
    protected WebElement repairIndexOption;

    @FindBy(xpath = "//div[normalize-space()='Repairs Index']")
    protected WebElement repairIndexVerif;

    @FindBy(xpath = "(//p[normalize-space()='MODEL'])[2]")
    protected WebElement modelExpansionClass;

    @FindBy(xpath = "//p[normalize-space()='Images']/following::div[@class='mdo-field-input import-files']//input")
    protected WebElement attachmentSavingPackages;

    @FindBy(xpath = "//span[contains (text(),'OneView.png')]")
    protected WebElement oneViewPngImagePackage;

    @FindBy(xpath = "//span[contains (text(), 'Transient')]")
    protected WebElement transientToggle;

    @FindBy(xpath = "//span[contains (text(), 'Transient')]/ancestor::mat-slide-toggle//input[@aria-checked='true']")
    protected WebElement enabledTransientToggle;

    @FindBy(xpath = "//div//h4[contains (text(),'Reference rules')]/following::div[@class='cdk-drop-list']/div[2]//mat-icon[@fonticon='fa-trash-alt']")
    protected WebElement deleteSecondRuleFromList;
    @FindBy(xpath = "//span[normalize-space()='Country' and @class='mat-option-text']")
    protected WebElement countryDropdown;

    @FindBy(xpath = "(//input[@placeholder='Search dataset'])[2]")
    protected WebElement searchDatasetField2;
    @FindBy(xpath = "(//input[@data-placeholder='Search field'])[2]")
    protected WebElement searchFieldReferenceRules2;

    @FindBy(xpath = "//div[@class='f-row profile-data ng-star-inserted']//div//input[@type='file']")
    protected WebElement editIconProfile;

    @FindBy(xpath = "//mat-label[normalize-space()='URL']/following-sibling::div//mat-icon")
    protected WebElement urlExtractIcon;

    @FindBy(xpath = "//div[@role='tablist']//p[contains(.,'Equipment Master')]")
    protected WebElement equipmentMasterHeader;

    @FindBy(xpath = "//h4[contains(text(),'Form view')]/following::button[1]")
    protected WebElement saveFormViewPage;

    @FindBy(xpath = "//h4[contains(text(),'External LookUp Data')]/following::button[1]")
    protected WebElement saveExternalLookupViewPage;

    @FindBy(xpath = "//mat-icon[@data-mat-icon-name='fa-history']")
    protected WebElement recentSearch;
    @FindBy(xpath = "//span[normalize-space()='New']")
    protected WebElement newButtonTeamPage;
    @FindBy(xpath = "//button[normalize-space()='User']")
    protected WebElement userOptionTeam;

    @FindBy(xpath = "(//input[@placeholder='Email address'])[1]")
    protected WebElement emailFieldUser;
    @FindBy(xpath = "//input[@placeholder='Role']")
    protected WebElement roleFieldUser;
    @FindBy(xpath = "(//input[@placeholder='User ID'])[1]")
    protected WebElement userIdFieldUser;

    @FindBy(xpath = "//lib-button[@class='add-col']//span[@class='mat-button-wrapper']")
    protected WebElement addRowIconUser;
    @FindBy(xpath = "//span[contains (text(),'Reviewer')]")
    protected WebElement reviewerOptionUserInvite;

    @FindBy(xpath = "//input[@placeholder='Email address']")
    protected List<WebElement> totalEmailFieldsUser;

    @FindBy(xpath = "//span[contains (text(),'Duplicated successfully')]")
    protected WebElement duplicatedSuccessfullyMessage;

    @FindBy(xpath = "//span[contains (text(),'Deleted successfully')]")
    protected WebElement deletedSuccessfullyMessage;

    @FindBy(xpath = "//p[normalize-space()='Copy Of MM Creation INI']")
    protected WebElement copyOFMMCreationINIForm;

    @FindBy(xpath = "//h4[normalize-space()='Section properties']")
    protected WebElement sectionPropertiesLabel;

    @FindBy(xpath = "//input[@id='section_property_first_field']")
    protected WebElement sectionNameField;

    @FindBy(xpath = "//p[normalize-space()='New Section']")
    protected WebElement newSectionLabel;

    @FindBy(xpath = "//span[normalize-space()='Successfully saved!']")
    protected WebElement successfullySavedForm;

    @FindBy(xpath = "//p[contains(text(),'Drag and drop fields here to define the contents o')]")
    protected WebElement dragAndDropSectionText;

    @FindBy(xpath = "//div[@id='tabs_list']")
    protected WebElement formTabList;

    @FindBy(xpath = "//h4[normalize-space()='New data model']/following::input[@placeholder='Search']")
    protected WebElement searchDataModelDefinitionPlus;

    @FindBy(xpath = "//p[normalize-space()='Label']/following::textarea")
    protected WebElement newDataModelLabelInput;

    @FindBy(xpath = "//lib-button[@class='mat-menu-trigger']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//mat-icon[@role='img']")
    protected WebElement firstDataModelEllipsis;

    @FindBy(xpath = "(//mat-icon[@fonticon='fa-trash-can'])[1]")
    protected WebElement removeAddedRow;

    @FindBy(xpath = "//p[normalize-space()='Image']")
    protected WebElement imageComponentFormAndRules;

    @FindBy(xpath = "//lib-text-line[@class='field-text']//p[normalize-space()='Image']")
    protected WebElement imageSection;

    @FindBy(xpath = "//div[@class='f-row image-uploader']//input[@type='file'] | //p[normalize-space()='Image']/following::p[contains(text(),'Drag image here or')]/following::input[@type='file']")
    protected WebElement browseImageFormAndRules;

    @FindBy(xpath = "//p[normalize-space()='Static text']")
    protected WebElement staticTextFormAndRules;

    @FindBy(xpath = "//p[normalize-space()='Textarea']")
    protected WebElement textAreaLabelForm;

    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-pencil mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement pencilIconTextArea;

    @FindBy(xpath = "//div[@class='ql-editor ql-blank']//p")
    protected WebElement staticTextArea;

    @FindBy(xpath = "(//p[@class='base ng-star-inserted'][normalize-space()='Header data']/following::div//lib-text-line//p//div)[2]")
    protected WebElement secondValueOfHeaderData;

    @FindBy(xpath = "//span[normalize-space()='Event']/ancestor::*[1]//mat-icon[@role='img']")
    protected WebElement eventFilterButton;

    @FindBy(xpath = "//p[@class='base no-wrap ng-star-inserted' and text()='Create']")
    protected WebElement eventFilterCreate;

    @FindBy(xpath = "//p[@class='base no-wrap ng-star-inserted' and text()='Change']")
    protected WebElement eventFilterChange;

    @FindBy(xpath = "(//div[@class='f-row mdo-chip-list']//button[.//mat-icon[@data-mat-icon-name='fa-ellipsis-h']])[last()]")
    protected WebElement ellipsisIconForClearFilter;

    @FindBy(xpath = "//span[contains(text(), 'Record change request saved successfully')]")
    protected WebElement validationForChangeRecord;

    @FindBy(xpath = "//lib-button[@class='mat-menu-trigger']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//mat-icon")
    protected WebElement EllipsisManageSync;

    @FindBy(xpath = "//button[normalize-space()='Active']")
    protected WebElement activeButtonManageSyncEllips;

    @FindBy(xpath = "(//div[@class='col mdo-field click-button'])[1]//mat-icon")
    protected WebElement deleteRowUser;

    @FindBy(xpath = "(//span[normalize-space()='Invite'])[1]")
    protected WebElement inviteUserButton;

    @FindBy(xpath = "//lib-chip-list[@class='f-row filters-list']//mat-icon[1]//..//input")
    protected WebElement searchFieldUser;

    @FindBy(xpath = "//tbody/tr[1]/td[1]//..//div//button//mat-icon")
    protected WebElement firstEllipsisIconRowUser;
    @FindBy(xpath = "//button[normalize-space()='Re-send invitation']")
    protected WebElement reSendInvitationOption;
    @FindBy(xpath = "(//span[normalize-space()='Confirm'])[1]")
    protected WebElement confirmReSendInvitationButton;
    @FindBy(xpath = "//div/snack-bar-container/div")
    protected WebElement errorMessageForUnselectedDaxeElement;

    @FindBy(xpath = "//lib-chip[@label='Role:']//button[@class='mdo-filter-pill info']")
    protected WebElement teamMemberRoleFilter;

    @FindBy(xpath = "//span[contains(.,'All')]/preceding-sibling::span//input[@type='checkbox']")
    protected WebElement allCheckboxMemberRole;

    @FindBy(xpath = "//tbody//tr//td//lib-text-line")
    protected WebElement allRoleLabels;

    @FindBy(xpath = "//span[contains(.,'Administrator')]/preceding-sibling::span//input[@type='checkbox']")
    protected WebElement administratorRole;

    @FindBy(xpath = "//span[contains(.,'Reviewer')]/preceding-sibling::span//input[@type='checkbox']")
    protected WebElement reviewerRole;

    @FindBy(xpath = "//span[contains(.,'Approver')]/preceding-sibling::span//input[@type='checkbox']")
    protected WebElement approverRole;

    @FindBy(xpath = "//span[contains(.,'Initiator')]/preceding-sibling::span//input[@type='checkbox']")
    protected WebElement initiatorRoleMember;

    @FindBy(xpath = "//div[@class='f-row list-pagination ng-star-inserted']//lib-text-line[@type='base']//p")
    protected WebElement paginationCountTeam;

    @FindBy(xpath = "//tbody//tr[1]//td//div//lib-button[@icon='ellipsis-h']")
    protected WebElement firstUserEllipsesIcon;

    @FindBy(xpath = "(//div[@role='menu']//div//button)[1]")
    protected WebElement userMenuButton1;

    @FindBy(xpath = "(//div[@role='menu']//div//button)[2]")
    protected WebElement userMenuButton2;

    @FindBy(xpath = "//button[normalize-space()='Convert to partner']")
    protected WebElement convertToPartner;

    @FindBy(xpath = "//span[contains(normalize-space(),'INVITED')]/ancestor::lib-checkbox//mat-checkbox[contains(@class,'mat-checkbox-checked')]//input[@type='checkbox']")
    protected WebElement invitedStatusFilterChecked;

    @FindBy(xpath = "//span[contains(normalize-space(),'INVITED')]")
    protected WebElement invitedStatusFilter;
    @FindBy(xpath = "//div//mat-label[normalize-space()='Date format']/following-sibling::div/input")
    protected WebElement inputFieldDateFormat;
    @FindBy(xpath = "(//p[normalize-space()='dd/MM/YYYY'])[1]")
    protected WebElement ddMMYYYYOption;

    @FindBy(xpath = "//div//mat-label[normalize-space()='Grouping/thousand separator']/following-sibling::div//input")
    protected WebElement inputGroupingField;
    @FindBy(xpath = "//span[normalize-space()='Space']")
    protected WebElement spaceOption;
    @FindBy(xpath = "//span[normalize-space()='Comma']")
    protected WebElement commaOption;

    @FindBy(xpath = "//span[normalize-space()='Period']")
    protected WebElement periodOption;

    @FindBy(xpath = "//div//mat-label[normalize-space()='Decimal separator']/following-sibling::div//input")
    protected WebElement inputDecimalSeparatorField;

    @FindBy(xpath = "//p[normalize-space()='Benchmark Value']/following::input[1]")
    protected WebElement inputBenchmarkValue;

    @FindBy(xpath = "//div[@class='f-row ng-star-inserted']//lib-button[@icon='chevron-left']")
    protected WebElement prePaginationForms;

    @FindBy(xpath = "//div[@class='f-row ng-star-inserted']//lib-button[@icon='chevron-right']")
    protected WebElement nextPaginationForms;

    @FindBy(xpath = "//p[normalize-space()='New dashboard']")
    protected WebElement newDashboardsMyWorkspacePlus;

    @FindBy(xpath = "//p[@class='base strong ng-star-inserted'][normalize-space()='Header data']")
    protected WebElement headerDataForms;

    @FindBy(xpath = "//div[text()='The thousand and decimal separators cannot be identical.']")
    protected WebElement errorForIdenticalValue;

    @FindBy(xpath = "//p[contains (text(),' Based on the number format you selected')]")
    protected WebElement numberValues;

    @FindBy(xpath = "//mat-hint[normalize-space()='Enter the error message to display if the rule conditions are not met']")
    protected WebElement errorMessageTooltip;

    @FindBy(xpath = "//h4[contains (text(),'My profile')]")
    protected WebElement myProfileHeader;

    @FindBy(xpath = "//p[normalize-space()='User id']")
    protected WebElement userIdLabel;

    @FindBy(xpath = "//p[normalize-space()='Email']")
    protected WebElement emailLabel;

    @FindBy(xpath = "//p[normalize-space()='First name']")
    protected WebElement firstNameLabel;

    @FindBy(xpath = "//p[normalize-space()='Last name']")
    protected WebElement lastNameLabel;

    @FindBy(xpath = "//p[normalize-space()='Preferred name']")
    protected WebElement preferredNameLabel;

    @FindBy(xpath = "//p[normalize-space()='Phone number']")
    protected WebElement phoneNumberLabel;

    @FindBy(xpath = "//p[normalize-space()='Secondary email address']")
    protected WebElement secondaryEmailLabel;

    @FindBy(xpath = "//span[normalize-space()='Change password...']")
    protected WebElement changePasswordButton;

    @FindBy(xpath = "//span[normalize-space()='Digital signature']")
    protected WebElement digitalSignatureButton;

    @FindBy(xpath = "//div//p[normalize-space()='Secondary email address']/following::div/input")
    protected WebElement inputFieldSecondaryEmail;

    @FindBy(xpath = "(//div//p[normalize-space()='Phone number']/following::div/input)[1]")
    protected WebElement inputFieldPhoneNumber;

    @FindBy(xpath = "//mat-error[contains (text(), 'Please Enter Valid Email')]")
    protected WebElement errorForWrongEmail;

    @FindBy(xpath = "//p[contains (text(),'My profile')]")
    protected WebElement myProfileTab;

    @FindBy(xpath = "//div[contains(text(),'Personal details')]")
    protected WebElement personalDetailsMenu;
    
    //DQM View Locators
    @FindBy(xpath = "//h4[normalize-space()='Roles and permissions']//following::input[@placeholder='Search']")
    protected WebElement roleSearch;
    @FindBy(xpath = "//td[normalize-space()='DQM View']/..//span[contains(@class, 'mat-checkbox-inner-container')]")
    protected WebElement dqmViewPrivilegeCheck;

    @FindBy(xpath = "(//p[normalize-space()='DD/MM/YYYY'])[1]")
    protected WebElement ddMMYYYYCapitalOption;

    @FindBy(xpath = "//span[normalize-space()='New score']")
    protected WebElement newScoreBtn;
    @FindBy(xpath = "//p[contains(text(),'In order to view data quality insights you need at least one data quality score defined. Would you like to create one now?')]")
    protected WebElement defaultDQMsg;
    @FindBy(xpath = "//h4[contains(normalize-space(text()), '')]/..//mat-icon[@role='img']")
    protected WebElement selectMatrixDropdownIcon;
    @FindBy(xpath = "//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button mdo-disabled']")
    protected List <WebElement> newQualityScoreBtnDisabled;
    @FindBy(xpath = "//div[contains(text(),'You have already reached the limit of 5 DQMs for this dataset')]")
    protected WebElement newQualityScoreGuardRailMsg;
    @FindBy(xpath = "//button[normalize-space()='DQM Widget']")
    protected WebElement dqmWidgetMatrixDropdown;
    @FindBy(xpath = "//div[normalize-space()='Accuracy']//following::div[contains(text(),'%')]")
    protected List<WebElement> categoryScores;
    @FindBy(xpath = "//span[contains(@class, 'segment')]")
    protected WebElement overallScoreOfWidget;
    @FindBy(xpath="//lib-button[@libhtmltooltip='Edit score.']")
    protected WebElement editScoreDqmView;
    @FindBy(xpath="//lib-slide-toggle[@label='Allow partial compliance']")
    protected WebElement recordComplianceToggle;
    @FindBy(xpath="//lib-slide-toggle[@label='Allow partial compliance']//span//input[@aria-checked='true']")
    protected List <WebElement> recordComplianceLogicTrue;
    @FindBy(xpath="//lib-slide-toggle[@label='Allow partial compliance']//span//input[@aria-checked='false']")
    protected List <WebElement> recordComplianceLogicFalse;
    @FindBy(xpath="//span[normalize-space()='Save']")
    protected WebElement editScoreDqmViewSave;
    @FindBy(xpath = "//*[local-name()='svg']/*[local-name()='circle']")
    protected WebElement dqCircleColourandPercentage;
    @FindBy(xpath="//span[normalize-space()='dropdown upload']")
    protected WebElement dropdownUploadDataset;
    @FindBy(xpath="//span[normalize-space()='DQM View']")
    protected WebElement dqmViewDataset;
    
    @FindBy(xpath = "//div//mat-label[text()='Record Compliance logic']/following::input")
    protected WebElement inputFieldRecordComplianceLogic;
    @FindBy(xpath = "//span[normalize-space()='Record is compliant when all rules pass']")
    protected WebElement recordIsCompliantOption;

    @FindBy(xpath = "//span[contains(.,'Automate Ini')]")
    protected WebElement automateIniOption;
    
    @FindBy(xpath="//lib-text-line[@class='mdo-chart-metric']//p")
    protected WebElement recordCountDqmView;
    
    @FindBy(xpath="//lib-text-line[@class='mdo-chart-metric mdo-success-segment']//p")
    protected WebElement compliantDqmView;
    
    @FindBy(xpath="//lib-text-line[@class='mdo-chart-metric mdo-warning-segment']//p")
    protected WebElement partialCompliantDqmView;
    
    @FindBy(xpath="//lib-text-line[@class='mdo-chart-metric mdo-error-segment']//p")
    protected WebElement nonCompliantDqmView;
    
    @FindBy(xpath = "//mat-icon[@class='mat-icon notranslate fa-spell-check mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement dqmViewIcon;
    
    @FindBy(xpath="//h4[contains(normalize-space(text()), 'DQM')]/..//mat-icon[@role='img']")
    protected WebElement selectMatrice;
    
    @FindBy(xpath="//button[normalize-space()='New DQM']//div")
    protected WebElement selectMatriceNewDqm;
    
    @FindBy(xpath="(//mat-slider[@role='slider'])[1]")
    protected WebElement sliderDqmView;
    
    @FindBy(xpath="//lib-slide-toggle[@label='Record is non-compliant if any rule with CDE fails.']//span//input[@aria-checked='false']")
    protected List <WebElement> cdeToggleDqmView;
    
    @FindBy(xpath="//lib-slide-toggle[@label='Record is non-compliant if any rule with CDE fails.']")
    protected WebElement cdeToggleDqmViewSelect;
    
    @FindBy(xpath="//lib-slide-toggle[@label='Record is non-compliant if any of the following rule fails.']//span//input[@aria-checked='false']")
    protected List <WebElement> exceptionToggleDqmView;
    
    @FindBy(xpath="//lib-slide-toggle[@label='Record is non-compliant if any of the following rule fails.']")
    protected WebElement exceptionToggleDqmViewSelect;
    
    @FindBy(xpath="//input[@placeholder='Type a rule name to add...']")
    protected WebElement exceptionRule;
    
    @FindBy(xpath="(//span[@class='mat-checkbox-inner-container'])[1]")
    protected WebElement exceptionRuleOptionOne;
    
    @FindBy(xpath="(//span[@class='mat-checkbox-inner-container'])[6]")
    protected WebElement exceptionRuleOptionTwo;
    
    @FindBy(xpath="(//mat-button-toggle)[10]")
    protected WebElement attributeToggle;
    
    @FindBy(xpath="(//h4[normalize-space()='Business rules']/../..//mat-icon[@role='img'])[2]")
    protected WebElement bussinessRuleToggle;
    
    @FindBy(xpath="//mat-tooltip-component[normalize-space()='No. of compliant records.']")
    protected WebElement hoverMsgCompliant;
    
    @FindBy(xpath="//mat-tooltip-component[normalize-space()='No. of partial-compliant records.']")
    protected WebElement hoverMsgPartialCompliant;
    
    @FindBy(xpath="//mat-tooltip-component[normalize-space()='No. of non-compliant records.']")
    protected WebElement hoverMsgNonCompliant;
    
    @FindBy(xpath="//mat-tooltip-component[normalize-space()='No. of records used to calculate the current score.']")
    protected WebElement hoverMsgrecords;
    
    @FindBy(xpath="(//lib-text-line[@class='header-text']//..//mat-icon)[1]")
    protected WebElement recordsHover;
    
    @FindBy(xpath="(//lib-text-line[@class='header-text']//..//mat-icon)[2]")
    protected WebElement compliantHover;
    
    @FindBy(xpath="(//lib-text-line[@class='header-text']//..//mat-icon)[3]")
    protected WebElement PartialCompliantHover;
    
    @FindBy(xpath="(//lib-text-line[@class='header-text']//..//mat-icon)[4]")
    protected WebElement NonCompliantHover;
    
    @FindBy(xpath="//p[normalize-space()='Partial compliance not defined.']")
    protected WebElement partialDefaultMessage;
    
    @FindBy(xpath="//*[@class='cdk-virtual-scroll-viewport viewport cdk-virtual-scrollable cdk-virtual-scroll-orientation-vertical']//tr/td[1]")
    protected List <WebElement> attributeBusinessRuleFields;
    
    @FindBy(xpath="//*[@class='cdk-virtual-scroll-viewport viewport cdk-virtual-scrollable cdk-virtual-scroll-orientation-vertical']//tr/td[3]")
    protected List <WebElement> attributeBusinessRuleValues;

    @FindBy(xpath = "//button[@class='mdo-filter-pill']//span[normalize-space(text())='Draft']")
    protected WebElement draftFilterButton;
    
    @FindBy(xpath="//*[@role='tablist']//*[text()=' Panel  header  ']")
    protected WebElement  panelHeader;
    
    @FindBy(xpath="//div/div//*[text()=' Add Data ']")
    protected WebElement panelGrid;
    
    @FindBy(xpath="//button[@class='submit-btn']")
    protected WebElement submitProjectPanel;

    @FindBy(xpath = "//*[text()='Ok']")
    protected WebElement okButtonInfoPopup;

    @FindBy(xpath = "//span[contains (text(),'JOHN SMITH')]")
    protected WebElement JohnSmithOption;

    @FindBy(xpath = "//div[normalize-space()='Delete']")
    protected WebElement chatCommentDelete;

    @FindBy(xpath = "//pros-message-block")
    protected WebElement hoverOnComment;

    @FindBy(xpath = "//pros-scrollable-messages-container//div[@class='empty-state-wrapper f-col ng-star-inserted']")
    protected WebElement emptyStateOnchatChannelComment;

    @FindBy(xpath ="//mat-error[contains(text(),'The following characters are not supported: : /  ? * : [ ]')]")
    protected WebElement datasetValidationForGridName;

    @FindBy(xpath="//daxe-header//h3[contains(text(), 'Header data')]")
    protected WebElement daxeXPProjectHeaderTittle;
    
    @FindBy(xpath="(//button[.//mat-icon[@data-mat-icon-name='fa-download']])")
    protected WebElement importDataIcon;
    
    @FindBy(xpath="//lib-button//button[span[contains(text(), 'New import')]]")
    protected WebElement newImportData;
    
    @FindBy(xpath="//button[normalize-space(text())='Upload from file']")
    protected WebElement uploadData;
    
    @FindBy(xpath="(//table)[2]//tr//td[3]//lib-text-line//p[normalize-space(text())='MatHedaerdata50k.csv']")
    protected WebElement rowFieldName;
    
    @FindBy(xpath="//span[contains(@class, 'mat-button-wrapper') and text()='Apply']")
    protected WebElement initialCutoverApplyFilterButton;
    
    @FindBy(xpath="//span[contains(@class, 'filter-text ng-star-inserted') and text()=' Imported by: ']")
    protected WebElement importedBy;
    
    @FindBy(xpath="(//lib-search)[3]//input[@type='text']")
    protected WebElement searchUser;
    
    @FindBy(xpath="//span[contains(@class, 'filter-text ng-star-inserted') and text()=' Status: ']")
    protected WebElement statusButton;
    
    @FindBy(xpath="(//span[@class='mat-checkbox-inner-container'])[2]")
    protected WebElement clickCheckBox;
    
    @FindBy(xpath="(//button[.//mat-icon[@data-mat-icon-name='fa-times']])[2]")
    protected WebElement closeSheetForInitialUpload;

    @FindBy(xpath="(//button[.//mat-icon[@data-mat-icon-name='fa-times']])[1]")
    protected WebElement closeSheetForSetting;
    
    @FindBy(xpath="(//lib-pagination-v2)[2]//lib-button[2]//button")
    protected WebElement paginationInitialCutover;
    
    @FindBy(xpath="(//table)[2]//tbody//tr[1]//td[8]//lib-text-line//p//span[text()=' View More ']")
    protected WebElement viewMoreOptions;

    @FindBy(xpath="//lib-input[@label='Health Check Endpoint']//div//div//input[@type='text']")
    protected WebElement healthCheckEndpoint;

    @FindBy(xpath="//lib-input[@label='URL Endpoint']//div//div//input[@type='text']")
    protected WebElement urlEndpoint;

    @FindBy(xpath="//div[@class='error-icon-container']/following-sibling::lib-text-line/p")
    protected WebElement validationMessage;

    @FindBy(xpath="//p[normalize-space()='Dynamic Class validation']/ancestor::mat-expansion-panel-header/following-sibling::div//input[@placeholder='Search class']")
    protected WebElement searchDynamicClassValidation;

    @FindBy(xpath="//p[contains(text(),'Header Data')]/span")
    protected WebElement newChildTemporaryRecordNumber;

    @FindBy(xpath = "//p[normalize-space()='Classification']")
    protected WebElement classificationProfile;

    @FindBy(xpath = "//button[contains(@class, 'mat-button') and contains(@class, 'mdo-button')]//mat-icon[@data-mat-icon-name='fa-caret-down']")
    protected WebElement newClassTypeDropdown;

    @FindBy(xpath = "//div[normalize-space()='Class type']")
    protected WebElement classTypeButton;

    @FindBy(xpath = "//input[@placeholder='Unique identifier for class type' and @type='text']")
    protected WebElement UniqueIdentifierclassType;

    @FindBy(xpath = "//input[@placeholder='Name of the class type' and @type='text']")
    protected WebElement classTypeName;

    @FindBy(xpath = "//input[@placeholder='Type to search' and contains(@class, 'mat-autocomplete-trigger')]")
    protected WebElement classTypeRelatedDataset;

    @FindBy(xpath = "//button[contains(@class, 'mat-menu-item') and text()[normalize-space()='New class']]\n")
    protected WebElement newClassButton;

    @FindBy(xpath = "//p[normalize-space()='Class name']/following::input[@placeholder='Type name' and @type='text'][1]")
    protected WebElement enterClassName;

    @FindBy(xpath = "//textarea[@placeholder='Type description' and contains(@class, 'mat-input-element')]")
    protected WebElement descriptionForClass;

    @FindBy(xpath = "//p[normalize-space()='SAP class']/following::input[@placeholder='Type name' and @type='text']")
    protected WebElement sapClassName;

       @FindBy(xpath = "//span[@class='mat-button-wrapper' and normalize-space()='New characteristics']")
    protected WebElement newCharacteristicButton;

    @FindBy(xpath = "//input[@placeholder='Type name' and @type='text']")
    protected WebElement nameForNewCharacteristic;

    @FindBy(xpath = "//input[@placeholder='Characteristic Type' and @formcontrolname='fieldType']")
    protected WebElement characteristicType;

    @FindBy(xpath = "//span[@class='mat-option-text' and normalize-space()='TEXT']")
    protected WebElement characteristicTypeDropdown;

    @FindBy(xpath = "//input[@placeholder='Max Length 200' and @type='number' and @formcontrolname='length']")
    protected WebElement characteristicLength;

    @FindBy(xpath = "//div[@class='ql-editor ql-blank']")
    protected WebElement characteristicHelpText;

    @FindBy(xpath = "//div[@class='mat-tab-label-content' and normalize-space()='Characteristics details']")
    protected WebElement characteristicDetails;

    @FindBy(xpath  = "//button[@role='menuitem' and normalize-space()='Manage languages']")
    protected WebElement manageLanguagesButton;

    @FindBy(xpath  = "//h4[normalize-space()='Language']/parent::*/parent::*//button[contains(@class, 'mat-button') and contains(@class, 'mdo-button')]")
    protected WebElement languagePlusIcon;

    @FindBy(xpath = "//div[@class='dropdown-search-wrapper']//div[contains(@class, 'mdo-search-pill')]//mat-icon[@data-mat-icon-name='fa-search']/following-sibling::input[@placeholder='Search']")
    protected WebElement manageLanguageSearch;

    @FindBy(xpath = "//p[normalize-space()='Description']/following::input[@type='text' and contains(@class, 'mat-input-element')]")
    protected WebElement manageLanguageDescription;

    @FindBy(xpath = "//div[contains(@class, 'mdo-notice') and contains(@class, 'mdo-notice-error') and normalize-space()='Fields are required']")
    protected WebElement fieldsAreRequiredValidation;

    @FindBy(xpath  = "//th[normalize-space()='Allows maintaining multiple values']//following::input[@type='checkbox' and contains(@class, 'mat-slide-toggle-input')][1]")
    protected WebElement allowMultipleValueToggle;

    @FindBy(xpath  = "//span[normalize-space()='Maintain dependency']//following::mat-icon[@role='img']")
    protected WebElement threeDotIconOnClassTypePage;

    @FindBy(xpath  = "//*[@placeholder='Search classification']")
    protected WebElement searchClasssificationTextBox;

    @FindBy(xpath = "//p[@class='xsmall strong no-wrap ng-star-inserted'][normalize-space()='Related datasets']//following::mat-icon[@class='mat-icon notranslate filter-removal-icon fa-times mdo-icons-light mat-icon-no-color ng-star-inserted']")
    protected WebElement relatedDatasetCrossIcon;

    @FindBy(xpath = "//button[normalize-space()='Delete class type']")
    protected WebElement deleteClassTypeButton;

    @FindBy(xpath = "//span[@class='mat-simple-snack-bar-content' and normalize-space()='class type and respected classes are Deleted sucessfully.']")
    protected WebElement classTypeDeleteValidation;

    @FindBy(xpath="//span[normalize-space()='AU -- AU']")
    protected WebElement AUOptionCountry;
    @FindBy(xpath="//span[normalize-space()='DE -- DE']")
    protected WebElement DEOptionCountry;
    @FindBy(xpath="//span[normalize-space()='US -- US']")
    protected WebElement USOptionCountry;

    @FindBy(xpath="//p[normalize-space()='First Name']/ancestor::div//input[@type='text']")
    protected WebElement firstNameInputInvite;

    @FindBy(xpath="(//p[normalize-space()='Lab/Office']/ancestor::*[@class='f-col field-row']//span)[1]")
    protected WebElement labOfficeFieldValue;

    @FindBy(xpath="(//lib-button//button//span//mat-icon[@fonticon='fa-times'])[2]")
    protected WebElement closeDataScopePopup;

    @FindBy(xpath="//div//h4[text()='Generate download link']/ancestor::div/lib-button[@icon='times']")
    protected WebElement closeGenerateDownloadLinkPage;

    @FindBy(xpath="//span[contains (text(),'Mechanical')]")
    protected WebElement mechanicalOptionForIndustrySector;

    @FindBy(xpath="//input[@placeholder='Type to search']")
    protected WebElement searchInAdvanceFilterDashboards;

    @FindBy(xpath="//span[normalize-space()='Last 30 Days']")
    protected WebElement lastThirtyDayCalender;

    @FindBy(xpath="(//lib-text-line//p[text()='Rule type']/following::div/input)[1]")
    protected WebElement ruleTypeFieldDIW;

    @FindBy(xpath="(//lib-text-line//p//span[text()='Category']/following::div/input)[1]")
    protected WebElement categoryFieldDIW;

    @FindBy(xpath="//p[normalize-space()='Rule name (Description)']/following::input[1]")
    protected WebElement ruleNameFieldDIW;

    @FindBy(xpath="//p//span[normalize-space()='Fields']/following::input[1]")
    protected WebElement fieldsFieldDIW;

    @FindBy(xpath="//span[contains (text(),'Volume unit')]")
    protected WebElement volumeUnitOption;

    @FindBy(xpath="//span[normalize-space()='Exact match']")
    protected WebElement exactMatchDropdown;

    @FindBy(xpath = "//h5[text()='Table workflow']/following::table[2]//tr[2]//th[4]//mat-icon")
    protected WebElement tableWorkflowObjectNumberSearch;

    @FindBy(xpath="//mat-option//span[contains (text(),'Duplicate Rule')]")
    protected WebElement duplicateRuleOption;

    @FindBy(xpath="//span[contains (text(),'ABC Indicator')]")
    protected WebElement abcIndicatorOption;

    @FindBy(xpath="(//mat-icon[@fonticon='fa-trash-alt'])[2]")
    protected WebElement secondDeleteIconForAddedFieldInRUle;

    //package movement of request type fileds

   // @FindBy(xpath = "//label[span[contains(text(), 'Request type')]]//span[@class='mat-slide-toggle-content']/..//span[@class='mat-slide-toggle-bar']")
    @FindBy(xpath = "//lib-slide-toggle[@label='Request type']//span//input")
    protected WebElement requestTypeToggle;
    @FindBy(xpath="//lib-slide-toggle[@label='Request type']")
    protected WebElement requestType;
    @FindBy(xpath = "//button[normalize-space()='Publish']")
    protected WebElement publishBtn;
    @FindBy(xpath = "//button[normalize-space()='RequestTypePkgMvt']")
    protected WebElement RequestTypePkgMvtFlow;
    @FindBy(xpath = "//p[normalize-space()='Request Type Email']/../../..//input[@type='text']")
    protected WebElement requestTypeEmail;
    @FindBy(xpath = "//p[normalize-space()='Request Type List']//following::input[@aria-haspopup='listbox']")
    protected WebElement requestTypeList;
    @FindBy(xpath = "//p[normalize-space()='Request Type Text']/../../..//input[@type='text']")
    protected WebElement requestTypeText;
    @FindBy(xpath = "//p[normalize-space()='Request Type URL']//following::input[@placeholder='URL']")
    protected WebElement requestTypeUrl;
    @FindBy(xpath = "(//p[normalize-space()='Request Type Rich Text']/../..//p)[2]")
    protected WebElement requestTypeRichText;
    @FindBy(xpath = "//p[normalize-space()='Request Type checkbox']//preceding::span[@class='mat-checkbox-inner-container mat-checkbox-inner-container-no-side-margin']/input")
    protected WebElement requestTypeCheckbox;
    @FindBy(xpath = "//*[normalize-space(text()) = 'Publish as a new version']//preceding::span[@class='mat-slide-toggle-bar']")
    protected WebElement publishAsNewVersionToggle;
    @FindBy(xpath = "(//h4[normalize-space()='Settings']//..//..//mat-icon | //lib-button[@icon='times']//mat-icon)[2]")
    protected WebElement closePackageSettings;
    @FindBy(xpath = "//h4[normalize-space()='Request type pkgMvt']")
    protected WebElement reqTypePkgMvt;
    @FindBy(xpath = "//mat-sidenav//pros-connekthub-packages//h4[contains(text(),'Packages')]//following::input[@placeholder='Search']")
    protected WebElement packageSearch;

    @FindBy(xpath = "//div[normalize-space()='Select this page']")
    protected WebElement selectThisPage;

    @FindBy(xpath = "//div[normalize-space()='Select none']")
    protected WebElement selectNone;

    @FindBy(xpath="//span[normalize-space()='Last 7 Days']")
    protected WebElement lastSevenDaysCalender;

    @FindBy(xpath="//h4[normalize-space()='Configure view']/preceding::lib-button[@icon='times']//mat-icon")
    protected WebElement configureViewCrossIcon;

    @FindBy(xpath="//h5[text()='Table workflow']/following::table[2]//tr[2]//th[7]//mat-icon")
    protected WebElement statusSearchTable;

    @FindBy(xpath="//div[@class='dropdown-search-wrapper ng-star-inserted']//input[@data-placeholder='Type to search']")
    protected WebElement statusSearchInput;

    @FindBy(xpath="(//p[normalize-space()='Login via']/following::div//input)[1]")
    protected WebElement loginViaInputField;
    @FindBy(xpath="//div[@class='dq-table ng-star-inserted']//tr[6]")
    protected WebElement attributeLast;

    @FindBy(xpath="//span[text()=' CDE only ']")
    protected WebElement CDEOnlyButton;

    @FindBy(xpath="//*[@class='cdk-virtual-scroll-viewport viewport cdk-virtual-scrollable cdk-virtual-scroll-orientation-vertical']//tr/td[2]")
    protected List<WebElement> attributeBusinessRuleCDEText;

    @FindBy(xpath="//span[text()=' DQ Category ']")
    protected WebElement dqCategporyFilterButton;
    @FindBy(xpath="//lib-dynamic-field-element//input[@placeholder='Type to search']")
    protected WebElement searchBarFilter;
    @FindBy(xpath="//span[contains(text(),' Validness')]")
    protected WebElement categoryValidness;

    @FindBy(xpath="//h4[contains(text(),'Attributes')]")
    protected WebElement attributeWidgetHeading;

    @FindBy(xpath="//span[text()=' Business Rule ']")
    protected WebElement bRFilterButton;

    @FindBy(xpath="//span[contains(text(),' First name should not be empty')]")
    protected WebElement bRFirstNameShouldNotBeEmpty;
    @FindBy(xpath="//span[contains(text(),' Missing Industry Sector')]")
    protected WebElement brMissingIndustrySector;

    @FindBy(xpath="//span[text()=' Business Rule ']/following-sibling::mat-icon")
    protected WebElement clearBusinessRuleFilter;

    @FindBy(xpath="//pros-dynamic-advance-filter//mat-icon[@fonticon='fa-ellipsis-h']")
    protected WebElement ellipsisIconDQMFilters;
    @FindBy(xpath="//button[contains(text(),'Clear filters')]")
    protected WebElement clearAllFiltersDQm;

    @FindBy(xpath = "//span[contains(text(),'0001 -- A')]")
   protected WebElement requestTypeListFieldValue;

    @FindBy(xpath="//p[contains(text(),'This will impact all the users of your organisatio')]")
    protected WebElement confirmPopupText;

    @FindBy(xpath="//lib-button[@class='schedule-schema ng-star-inserted']//mat-icon")
    protected WebElement scheduleSchemaIcon;

    @FindBy(xpath="//h4[normalize-space()='Schema execution schedule']")
    protected WebElement scheduleSchemaHeading;

    @FindBy(xpath="//p[.='Disabled']")
    protected WebElement byDefaultToggle;

    @FindBy(xpath="//p[normalize-space()='Enabled']")
    protected WebElement enabledToggle;

    @FindBy(xpath="//span[@class='mat-slide-toggle-bar mat-slide-toggle-bar-no-side-margin']")
    protected WebElement scheduleSchemaToggle;

    @FindBy(xpath="//lib-slide-toggle[@class='ng-valid ng-touched ng-dirty']//mat-slide-toggle")
    protected WebElement scheduleSchemaToggleSlide;

    @FindBy(xpath="//p[normalize-space()='Data scope']/following::pros-form-input-autoselect[@fieldlabel='Type rule name to add']//input")
    protected WebElement dataScopeInput;

    @FindBy(xpath="//span[normalize-space()='Daily']")
    protected WebElement dailyButtonScheduleSchema;

    @FindBy(xpath="//span[normalize-space()='Weekly']")
    protected WebElement weeklyButtonScheduleSchema;

    @FindBy(xpath="//span[normalize-space()='Monthly']")
    protected WebElement monthlyButtonScheduleSchema;

    @FindBy(xpath="//span[normalize-space()='Yearly']")
    protected WebElement yearlyButtonScheduleSchema;

    @FindBy(xpath="//p[normalize-space()='Every']/ancestor::div//input[@type='number']")
    protected WebElement dayInputScheduleSchema;

    @FindBy(xpath="//lib-input[@type='number']//div[@class='input-date-time f-row mdo-field-input']")
    protected WebElement dayInputScrollerScheduleSchema;

    @FindBy(xpath="//mat-icon[@class='mat-icon notranslate fa-calendar mdo-icons-light mat-icon-no-color']")
    protected WebElement calenderIconScheduleSchema;

    @FindBy(xpath="//p[normalize-space()='Ends']/ancestor::div//input[@data-placeholder='Choose a option']")
    protected WebElement endsInputScheduleSchema;

    @FindBy(xpath="//span[normalize-space()='Never']")
    protected WebElement endsInputNeverOption;

    @FindBy(xpath="//span[normalize-space()='After']")
    protected WebElement endsInputAfterOption;

    @FindBy(xpath="//span[normalize-space()='On']")
    protected WebElement endsInputOnOption;

    @FindBy(xpath="//mat-icon[@class='mat-icon notranslate fa-clock mdo-icons-light mat-icon-no-color']")
    protected WebElement clockIconAt;

    @FindBy(xpath=" //mat-icon[@class='mat-icon notranslate fa-times mdo-icons mat-icon-no-color ng-star-inserted']")
    protected WebElement crossIconStartsON;

    @FindBy(xpath="//p[normalize-space()='Data scope']")
    protected WebElement dataScopeLabel;

    @FindBy(xpath="//p[normalize-space()='Repeat']")
    protected WebElement repeatLabel;

    @FindBy(xpath=" //p[normalize-space()='Every']")
    protected WebElement everyLabel;

    @FindBy(xpath="  //p[normalize-space()='Starts on']")
    protected WebElement startsOnLabel;

    @FindBy(xpath="//p[normalize-space()='At']")
    protected WebElement atLabel;

    @FindBy(xpath="//p[normalize-space()='Ends']")
    protected WebElement endsLabel;

    @FindBy(xpath="//div[@class='ng-star-inserted']//div[@class='f-row']")
    protected WebElement scheduleSchemaMessage;

    @FindBy(xpath="//mat-icon[normalize-space()='fiber_manual_record']")
    protected WebElement scheduledIconForCreatedSchema;

    @FindBy(xpath="//h4[normalize-space()='Data Intelligence Workbench']/following::input[@placeholder='Search']")
    protected WebElement searchDIW;

    @FindBy(xpath="//lib-button[@type='major']//span[@class='mat-button-wrapper'][normalize-space()='Check data']")
    protected WebElement checkDataButtonSchedule;

    @FindBy(xpath="//h4[normalize-space()='Schema execution schedule']/ancestor::div[@class='f-row breadcrum-toolbar ng-star-inserted']//mat-icon")
    protected WebElement crossIconScheduleSchema;
    
    @FindBy(xpath="//p[normalize-space()='Daxe XP']")
    protected WebElement daxeXPOption;
    
    @FindBy(xpath="//button[span[text()='New Project']]")
    protected WebElement newProjectOption;
    
    @FindBy(xpath="//lib-input//input[@placeholder='Name']")
    protected WebElement nameFeildOption;
    
    @FindBy(xpath="//lib-text-line//p[contains(text(), 'Drag Project Zip here or')]//span[text()='browse']")
    protected WebElement uploadButton;
    
    @FindBy(xpath="//input[@formcontrolname='projectDocId']")
    protected WebElement projectUpload;

    @FindBy(xpath="(//div//h4[text()='Upload data from file']/ancestor::div//lib-button//span//mat-icon[@fonticon='fa-times'])[1]")
    protected WebElement closeDataUploadForm;
    
    @FindBy(xpath="//p[contains(text(),'Search value')]")
    protected WebElement dropdownSearchValue;
    
    @FindBy(xpath="//p[contains(text(),'Search value')]/ancestor::lib-text-line/following-sibling::lib-multi-select//mat-icon")
    protected WebElement dynamicClassDropdownArrowBtn;
    
    @FindBy(xpath="//span[contains(text(),'All')]/preceding-sibling::span//span[@class='mat-checkbox-frame']")
    protected WebElement selectAllCheckboxForCharacteristics;
    
    @FindBy(xpath="//h4[normalize-space()='Class and characteristics']")
    protected WebElement classAndCharacteristicsUI;
    
    @FindBy(xpath="//span[normalize-space()='Ok']")
    protected WebElement okButtonInClassXFuseInterface;

    @FindBy(xpath = "//span[@class='mat-button-wrapper' and contains(text(), 'Select class')]")
    protected WebElement selectDynamicClasses;

    @FindBy(xpath="//p[normalize-space()='Starts on']/following::lib-input[@suffixicon='calendar']//input")
    protected WebElement startsOnInput;

    @FindBy(xpath="//p[normalize-space()='Occurrences']")
    protected WebElement OccurrencesLabel;

    @FindBy(xpath="//p[normalize-space()='Occurrences']/following::input")
    protected WebElement OccurrencesInput;

    @FindBy(xpath="//p[normalize-space()='Date']//following::input")
    protected WebElement dateInputForOnOption;

    @FindBy(xpath="//lib-date-picker[@class='datepicker ng-untouched ng-pristine ng-invalid']//mat-icon[@role='img']")
    protected WebElement dateInputCalendarIcon;

    @FindBy(xpath="//p[contains(.,'Day')]")
    protected WebElement dailyButtonScheduleSchemaDayVerif;

    @FindBy(xpath="//p[contains(.,'Week')]")
    protected WebElement weeklyButtonScheduleSchemaWeekVerif;

    @FindBy(xpath="//p[contains(.,'Month')]")
    protected WebElement monthlyButtonScheduleSchemaMonthVerif;

    @FindBy(xpath="//p[contains(.,'Year')]")
    protected WebElement yearlyButtonScheduleSchemaYearVerif;

    @FindBy(xpath="(//p[normalize-space()='Sort order']/following::div/input)[1]")
    protected WebElement sortOrderFieldForTableField;

    @FindBy(xpath="//h5[normalize-space()='Sales Tax Grid (Header Data)']/following::tbody/tr[1]/td[4]/div//input")
    protected WebElement fieldValueFromSalesTaxGridTable;

    @FindBy(xpath="//h5[normalize-space()='Sales Tax Grid (Header Data)']/following::table/thead/tr//th[4]//div[contains(text(),'Field')]")
    protected WebElement fieldHeaderFromSalesTaxGridTable;

    @FindBy(xpath="//mat-icon[contains (@class, 'mat-icon notranslate mat-tooltip-trigger')]")
    protected WebElement tooltipIconForLabelField;

    @FindBy(xpath="//div[@class='cdk-overlay-container default-theme']//mat-tooltip-component")
    protected WebElement contentOfTooltipLabel;

    @FindBy(xpath="//span[normalize-space()='Business rule type:']/following::span[contains (text(),'All')]")
    protected WebElement businessRuleTypeFilterAllDiw;

    @FindBy(xpath="//span[@class='mat-list-item-content']//label//span[contains (text(),'Missing Rule')]")
    protected WebElement missingRuleTypeOption;

    @FindBy(xpath="//span[@class='mat-list-item-content']//label//span[contains (text(),'Metadata Rule')]")
    protected WebElement metadataRuleTypeOption;

    @FindBy(xpath="(//td//lib-chip-list//span[contains(text(),'Metadata Rule')])[1]")
    protected WebElement metadataRuleTypeInTable;

    @FindBy(xpath="(//td//lib-chip-list//span[contains(text(),'Missing Rule')])[1]")
    protected WebElement missingRuleTypeInTable;

    @FindBy(xpath="//mat-icon[contains (@class, 'mat-icon notranslate filter-removal-icon')]")
    protected WebElement removeFilterIconBusinessRule;

    @FindBy(xpath="//span[normalize-space()='New']")
    protected WebElement newFilterDiw;

    @FindBy(xpath="//button[@class='mdo-filter-pill selected']//span[normalize-space()='New']")
    protected WebElement newFilterSelectedDiw;

    @FindBy(xpath="//span[contains(.,'Dataset')]")
    protected WebElement datasetFilterDiw;

    @FindBy(xpath="(//input[@data-placeholder='Search'])[2]")
    protected WebElement searchInDIWFilters;

    @FindBy(xpath="//span[contains(text(),'Material Master')]")
    protected WebElement mmDatasetInDIWFilter;

    @FindBy(xpath="//div[normalize-space()='Dataset']/following::td[normalize-space()='Material Master']")
    protected WebElement mmDatasetVerifInTable;

    @FindBy(xpath="//span[contains(.,'Material Master')]")
    protected WebElement mmDatasetVerifOfAppliedFilter;

    @FindBy(xpath="//span[contains(.,'Business rule type')]")
    protected WebElement businessRulesFilterDiw;

    @FindBy(xpath="(//input[@data-placeholder='Search'])[2]/following::span[contains(text(),'Duplicate Rule')]")
    protected WebElement duplicateBusinessRuleInDIWFilter;

    @FindBy(xpath="//div[normalize-space()='Business rule']/following::td[normalize-space()='Duplicate Rule']")
    protected WebElement businessRuleVerifInTable;

    @FindBy(xpath="//span[contains(.,'Duplicate Rule')]")
    protected WebElement businessRuleVerifOfAppliedFilter;;

    
    @FindBy(xpath="//lib-chip[@class='mat-menu-trigger mdo-filter-matchip']//mat-icon")
    protected WebElement crossIconForDiwDatasetsFilters;
    
    @FindBy(xpath ="//span[contains(text(),' ERSA -- Spare Parts ')]")
    protected WebElement materialTypeListFieldValue;
    
    @FindBy(xpath = "(//p[normalize-space()='Automation number']//following::input[@type='text'])[1]")
    protected WebElement automationNum;
    
    @FindBy(xpath = "(//pros-dynamic-advance-filter)[2]//button[contains(@class, 'mdo-filter-pill')]")
    protected List<WebElement>taskAnalyticsWidgetExpanisonViewFilters;
    
    @FindBy(xpath = "//h4[normalize-space()='Detailed View']/ancestor::div[@class='f-row header']//button")
    protected WebElement closeExapnsionViewOfTaskAnalyticsWidget;

    @FindBy(xpath = "(//input[@data-placeholder='Search'])[4]")
    protected WebElement restrictiveValueInput;

    @FindBy(xpath="//mat-icon[@data-mat-icon-name='fa-filter']")
    protected WebElement filterIconDIW;

    @FindBy(xpath="//div[normalize-space()='Lab/Office']")
    protected WebElement labOfficeOption;

    @FindBy(xpath="//span[contains (text(),'Laboratory 1')]")
    protected WebElement subLabOfficeOptionLab1;

    @FindBy(xpath="(//td[5])[1]")
    protected WebElement firstRowRecordDIW;

    @FindBy(xpath="//button[normalize-space()='Execution history']")
    protected WebElement executionHistoryOption;

    @FindBy(xpath="//span[contains (text(),'Refine')]")
    protected WebElement refineButtonDIW;

    @FindBy(xpath="(//mat-icon[@fonticon='fa-play'])[1]")
    protected WebElement runIconDIW;

    @FindBy(xpath="//div[contains(text(),'User Id')]/ancestor::table//tr[1]//td[3]")
    protected WebElement userIdFilterFirstRecord;

    @FindBy(xpath="//div[contains(text(),'User Id')]")
    protected WebElement userIdFilterTeams;

    @FindBy(xpath="//lib-chip[@class='mat-menu-trigger']//mat-icon[@role='img']")
    protected WebElement crossIconForDiwBusinessRuleFilters;

    @FindBy(xpath="//h4[normalize-space()='Workflow']")
    protected WebElement inprogressHeadingWorkflow;

    @FindBy(xpath="//mat-icon[@fonticon='fa-chart-bar']")
    protected WebElement statisticsButtonDiw;

    @FindBy(xpath="//span[contains (text(), 'Stats')]")
    protected WebElement statisticsTabDiw;

    @FindBy(xpath="//div[@class='f-col excution-chart']//canvas")
    protected WebElement statisticChartDiw;

    @FindBy(xpath="//h4[normalize-space()='Inbox']")
    protected WebElement inboxHeading;
    @FindBy(xpath="//lib-banner/div")
    protected WebElement bannerMessage;
    
    @FindBy(xpath="//pros-daxe-ui-config//lib-button//button")
    protected WebElement crossIcon;

    @FindBy(xpath="//span[normalize-space()='Yesterday']")
    protected WebElement yesterdayCalender;

    @FindBy(xpath="//h4[contains(text(),'Applicable field values')]")
    protected WebElement applicableFieldValuesHeader;
    
    @FindBy(xpath="//span[normalize-space()='MATERIAL']/preceding-sibling::button")
    protected WebElement materialClassTypeArrowBtn;
    
    @FindBy(xpath="//mark[normalize-space()='AUTOMATION_CLASS']")
    protected WebElement automationClass;
    
    @FindBy(xpath="//th[normalize-space()='Name']/ancestor::tr//mat-checkbox")
    protected WebElement selectAllCharacteristicsCheckbox;
    
    @FindBy(xpath="//th[normalize-space()='Name']/ancestor::tr//mat-icon")
    protected WebElement selectAllCheckboxArrowButton;
    
    @FindBy(xpath="//div[normalize-space()='Delete' and @class='dropdown-option text-overflow']")
    protected WebElement deleteCharacteristics;
    
    @FindBy(xpath="//button[normalize-space()='New characteristics']/ancestor::lib-button/following-sibling::lib-button//mat-icon")
    protected WebElement threeDotCharacteristics;
    
    @FindBy(xpath="//button[normalize-space()='Sync now']")
    protected WebElement syncNowForClass;
    
    @FindBy(xpath="//p[contains(text(),'Data syncing is in progress. Please check after some time')]")
    protected WebElement dataSyncingNotification;
    
    @FindBy(xpath="//input[@placeholder='Search classification']")
    protected WebElement searchBarClassification;
    
    @FindBy(xpath="//mat-icon[@fonticon='fa-language']")
    protected WebElement languageClassificationButton;
    
    @FindBy(xpath="//div[normalize-space()='DROPDOWN']")
    protected WebElement dropdownCharacteristics;
    
    @FindBy(xpath="//input[@data-placeholder='Search']")
    protected WebElement searchCharacteristicsInClassification;

    @FindBy(xpath="//div[@class='f-row list-pagination ng-star-inserted']//p/following::lib-button//mat-icon")
    protected WebElement nextPageIconTeam;

    @FindBy(xpath="//div[@class='f-row list-pagination ng-star-inserted']//p/following::lib-button//button[@disabled='true']//mat-icon")
    protected WebElement disabledNextPageIconTeam;

    @FindBy(xpath="//tbody/tr[1]/td[3]//p")
    protected WebElement firstRecordMyRequest;

    @FindBy(xpath = "//tbody/tr[1]/td[3]")
    protected WebElement firstRecordSystemErrors;

    @FindBy(xpath = "//div[@class='f-row mdo-pagination']//lib-button[@icon='chevron-right']//button")
    protected WebElement nextIconTableWidget;

    @FindBy(xpath = "//tbody/tr[1]//td[2]")
    protected WebElement firstFullNameValueTable;

    @FindBy(xpath = "(//div[normalize-space()='MDO TO SAP']/following::span[normalize-space()='COMPLETED'])[1]")
    protected WebElement mdoToSapCompletedInProcessLogs;

    @FindBy(xpath = "//span[normalize-space()='A -- Plant engin./construction']")
    protected WebElement plantEnginOption;

    @FindBy(xpath = "(//lib-button[@icon='ellipsis-h']//button[@class='mat-focus-indicator mat-button mat-button-base mdo-button']//mat-icon[@role='img'])[2]")
    protected WebElement actionIconSecondValue;

    @FindBy(xpath = "(//td[contains(@class,'cdk-column-DATEMODIFIED ')])[1]")
    protected WebElement dateModifiedFirstValue;

    @FindBy(xpath = "(//td[contains(@class,'cdk-column-DATEMODIFIED ')])[2]")
    protected WebElement dateModifiedSecondValue;

    @FindBy(xpath = "(//td[contains(@class,'cdk-column-DATECREATED ')])[1]")
    protected WebElement dateCreatedFirstValue;

    @FindBy(xpath = "(//td[contains(@class,'cdk-column-DATECREATED ')])[2]")
    protected WebElement dateCreatedSecondValue;

    @FindBy(xpath = "(//p[normalize-space()='Daxe Module']/following::span[normalize-space()='COMPLETED'])[1]")
    protected WebElement daxeStatusProcessLogs;

    @FindBy(xpath = "//h4[normalize-space()='Home']")
    protected WebElement homeTabHeading;

    @FindBy(xpath = "//div[@class='f-row breadcrum-toolbar']//mat-icon[1]")
    protected WebElement closeTransactionScreenInProgress;

}
