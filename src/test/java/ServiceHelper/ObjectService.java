package ServiceHelper;

import Page.*;
import Page.commonAppPageFunctions.*;

import org.openqa.selenium.WebDriver;

import contracts.IObjectService;

public class ObjectService implements IObjectService {

    private LoginPage loginPage;
    private AddMaterialMaster materialmaster;
    private ListPageSearch listPageSearch;
    private ProcessLog processLog;
    private ListView listView;
    private MaterialCreation materialCreation;
    private Flow flow;
    private HomePage homePage;
    private Workflow11 workflow11;
    private WorkFlowEight workFlowEight;
    private AddPlatformObject addPlatformObject;
    private CopyFromPage copyFromPage;
    private OneColumnLayout oneColumnLayout;
    private ChangeDataPage changeDataPage;
    public CancelFunctionalityPage cancelFunctionalityPage;
    private DuplicateRule duplicateRule;
    private SaveAsDraftPage saveAsDraftPage;
    private ClassificationUiCommonFunctions classificationUiCommonFunctions;

    private DuplicateRuleWithRejectionPage duplicateRuleWithRejectionPage;
    private DefaultAndRestricationsPage defaultAndRestricationsPage;
    private AddressMaintenancePage addressMaintenancePage;
    private DaxeValidationPage daxeValidationPage;

    private CrossDataSetRulePage crossDataSetRulePage;

    private BusinessPartnerPage businessPartnerPage;

    private DescriptionRulePage descriptionRulePage;

    private MyWorkspaceFunctionalityPage myWorkSapce;

    private TaskAdministrationPage taskAdministrationPage;

    private InitialCutoverFunctionalityPage initialCutoverFunctionalityPage;
    private ParallelRejectionFlow parallelRejectionFlow;
    private DaxeTransformationPage daxeTransformationPage;

    private LanguageTranslationPage languageTranslationPage;

    private InviteUserAndPartnersPage inviteUserAndPartnersPage;

    private RuleDescVerifyWithRetriggerDaxeAndIntegrationPage ruleDescVerifyWithRetriggerDaxeAndIntegrationPage;
    private DependencyDownloadAndUploadPage dependencyDownloadAndUploadPage;

    private DelegatingRecordPage delegatingRecordPage;
    private DaxeTransformationWithChildDatasetPage daxeTransformationWithChildDatasetPage;
    private DashBoardDownloadFunctionality dashBoardDownloadFunctionality;

    private WorkfowDashboardPage workfowDashboardPage;

    private SessionTimeoutPage sessionTimeoutPage;

    private OnlineExcelConnectPage onlineExcelConnectPage;
    private ActivateDeactivatePage activateDeactivatePage;


    private EmailNotificationPage emailNotificationPage;

    private AllowExtensionOrUpdatesExactlyOnePage allowExtensionOrUpdatesExactlyOnePage;

    private DIW_Duplicate_Rule_Page diwdupliacterulepage;


    private DatascopeFiltersPage datascopeFiltersPage;

    private Decisiontablepage decisiontablepage;

    private DropdownUploadPage dropdownUploadPage;

    private NewTenantOnboardPage newtenantOnboardPage;

    private ExternalValidationInExcelPage externalValidationInExcelPage;
    private VerifyDirectFlowNavigationToBusinessCentralPage verifyDirectFlowNavigationToBusinessCentralPage;
    private ExternalValidationRulePage externalValidationRule;
    private DIWPage diwPage;
    private DatasetReferenceConfigurationPage datasetReferenceConfigurationPage;

    private LookupReferenceConfigurationPage lookupReferenceConfigurationPage;
    private CustomFilterPage customFilterPage;
    private OneViewPage oneViewPage;
    private DisplayCriteriaVerificationPage displayCriteriaVerificationPage;

    private SystemErrorVerificationPage systemErrorVerificationPage;
    private TaskFolderVerificationPage taskFolderVerificationPage;
    private HomePageUiCommonFunctions homePageUiCommonFunctions;
    private DataPageUiCommonFunctions dataPageUiCommonFunctions;
    private CountUpdateTaskFolderVerificationPage countUpdateTaskFolderVerificationPage;
    private FormsPageUiCommonFunctions formsPageUiCommonFunctions;
    private SettingUiCommonFunctions settingUiCommonFunctions;
    private OrganisationUiCommonFunctions organisationUiCommonFunctions;
    private VerifyRetentionInCustomFilterPage verifyRetentionInCustomFilterPage;

    private OrganisationDataManagementPage verifyGridExportFunctionalityPage;


    private ChangeRequestLockingOnUiPage changeRequestLockingOnUiPage;
    private CountUpdateAgainstTasksIconsPage countUpdateAgainstTasksIconsPage;

    private HomePageBulkGroupOperationsPage homePageBulkGroupOperationsPage;


    private DashboardUiCommonFunctions dashboardUiCommonFunctions;
    private DataModelPage dataModelPage;
    private CyclicSendForCorrectionPage cyclicsendforcorrection;
    private AutoClaimPage autoclaimpage;

    private FlowsPageUiCommonFunctions flowsPageUiCommonFunctions;

    private Page.verifyCRLockingInDeltaSyncPage verifyCRLockingInDeltaSyncPage;

    private ExcelConnectCRPage excelConnectCrPage;

    private DefaultClassDependencyPage defaultClassDependencyPage;


    private GroupFlowClaimPage groupflowclaimpage;


    private VerifyChangeLockingInMdoRestPage verifyChangeLockingInMdoRestPage;

    private TaskPageUiCommonFunctions taskPageUiCommonFunctions;

    private CheckCRLockingForParentChildInExcelPage checkCRLockingForParentChildInExcelPage;


    private ProcessLogsPageUiCommonFunctions processLogsPageCommonFunctions;


    private RecCreationTransactionUiCommonFunctions recCreationTransactionUiCommonFunctions;
    private EditDatasetUiCommonFunctions editDatasetUiCommonFunctions;

    private FormSectionPage formSectionPage;
    private DaxeXPFormSavingSmartTab daxeXPFormSavingSmartTab;
    private DQMViewPage dqmViewPage;
    private RolesAndPermissionsUiCommonFunctions rolesAndPermissionsUiCommonFunctions;

    private PackageImportExportUiCommonFunctions packageImportExportUiCommonFunctions;
    private JobsUiCommonFunctions jobsUiCommonFunctions;
    private HomeTaskAnalyticsPage homeTaskAnalyticsPage;
    private SummaryPageUiCommonFunctions summaryPageUiCommonFunctions;
    
    public ObjectService(WebDriver webDriver) throws Exception {
    	homeTaskAnalyticsPage=new HomeTaskAnalyticsPage(webDriver);
        jobsUiCommonFunctions = new JobsUiCommonFunctions(webDriver);
        loginPage = new LoginPage(webDriver);
        materialmaster = new AddMaterialMaster(webDriver);
        listPageSearch = new ListPageSearch(webDriver);
        processLog = new ProcessLog(webDriver);
        listView = new ListView(webDriver);
        materialCreation = new MaterialCreation(webDriver);
        flow = new Flow(webDriver);
        homePage = new HomePage(webDriver);
        workflow11 = new Workflow11(webDriver);
        workFlowEight = new WorkFlowEight(webDriver);
        addPlatformObject = new AddPlatformObject(webDriver);
        copyFromPage = new CopyFromPage(webDriver);
        oneColumnLayout = new OneColumnLayout(webDriver);
        changeDataPage = new ChangeDataPage(webDriver);
        cancelFunctionalityPage = new CancelFunctionalityPage(webDriver);
        duplicateRule = new DuplicateRule(webDriver);
        saveAsDraftPage = new SaveAsDraftPage(webDriver);

        duplicateRuleWithRejectionPage = new DuplicateRuleWithRejectionPage(webDriver);
        defaultAndRestricationsPage = new DefaultAndRestricationsPage(webDriver);
        addressMaintenancePage = new AddressMaintenancePage(webDriver);
        daxeValidationPage = new DaxeValidationPage(webDriver);

        crossDataSetRulePage = new CrossDataSetRulePage(webDriver);

        businessPartnerPage = new BusinessPartnerPage(webDriver);

        descriptionRulePage = new DescriptionRulePage(webDriver);

        datascopeFiltersPage = new DatascopeFiltersPage(webDriver);
        myWorkSapce = new MyWorkspaceFunctionalityPage(webDriver);

        parallelRejectionFlow = new ParallelRejectionFlow(webDriver);


        initialCutoverFunctionalityPage = new InitialCutoverFunctionalityPage(webDriver);
        taskAdministrationPage = new TaskAdministrationPage(webDriver);

        languageTranslationPage = new LanguageTranslationPage(webDriver);

        inviteUserAndPartnersPage = new InviteUserAndPartnersPage(webDriver);

        daxeTransformationPage = new DaxeTransformationPage(webDriver);

        dependencyDownloadAndUploadPage = new DependencyDownloadAndUploadPage(webDriver);

        delegatingRecordPage = new DelegatingRecordPage(webDriver);
        daxeTransformationWithChildDatasetPage = new DaxeTransformationWithChildDatasetPage(webDriver);
        dashBoardDownloadFunctionality = new DashBoardDownloadFunctionality(webDriver);

        workfowDashboardPage = new WorkfowDashboardPage(webDriver);

        daxeTransformationWithChildDatasetPage = new DaxeTransformationWithChildDatasetPage(webDriver);
        sessionTimeoutPage = new SessionTimeoutPage(webDriver);
        onlineExcelConnectPage = new OnlineExcelConnectPage(webDriver);
        ruleDescVerifyWithRetriggerDaxeAndIntegrationPage = new RuleDescVerifyWithRetriggerDaxeAndIntegrationPage(webDriver);
        activateDeactivatePage = new ActivateDeactivatePage(webDriver);

        emailNotificationPage = new EmailNotificationPage(webDriver);

        verifyGridExportFunctionalityPage = new OrganisationDataManagementPage(webDriver);


        allowExtensionOrUpdatesExactlyOnePage = new AllowExtensionOrUpdatesExactlyOnePage(webDriver);

        diwdupliacterulepage = new DIW_Duplicate_Rule_Page(webDriver);

        decisiontablepage = new Decisiontablepage(webDriver);

        newtenantOnboardPage = new NewTenantOnboardPage(webDriver);

        externalValidationInExcelPage = new ExternalValidationInExcelPage(webDriver);
        verifyDirectFlowNavigationToBusinessCentralPage = new VerifyDirectFlowNavigationToBusinessCentralPage(webDriver);

        externalValidationRule = new ExternalValidationRulePage(webDriver);

        dropdownUploadPage = new DropdownUploadPage(webDriver);

        diwPage = new DIWPage(webDriver);
        datasetReferenceConfigurationPage = new DatasetReferenceConfigurationPage(webDriver);

        lookupReferenceConfigurationPage = new LookupReferenceConfigurationPage(webDriver);
        oneViewPage = new OneViewPage(webDriver);

        displayCriteriaVerificationPage = new DisplayCriteriaVerificationPage(webDriver);

        systemErrorVerificationPage = new SystemErrorVerificationPage(webDriver);

        taskFolderVerificationPage = new TaskFolderVerificationPage(webDriver);


        customFilterPage = new CustomFilterPage(webDriver);

        homePageUiCommonFunctions = new HomePageUiCommonFunctions(webDriver);
        dataPageUiCommonFunctions = new DataPageUiCommonFunctions(webDriver);
        countUpdateTaskFolderVerificationPage = new CountUpdateTaskFolderVerificationPage(webDriver);
        settingUiCommonFunctions = new SettingUiCommonFunctions(webDriver);
        organisationUiCommonFunctions = new OrganisationUiCommonFunctions(webDriver);
        verifyRetentionInCustomFilterPage = new VerifyRetentionInCustomFilterPage(webDriver);
        changeRequestLockingOnUiPage = new ChangeRequestLockingOnUiPage(webDriver);

        homePageBulkGroupOperationsPage = new HomePageBulkGroupOperationsPage(webDriver);
        dashboardUiCommonFunctions = new DashboardUiCommonFunctions(webDriver);
        dataModelPage = new DataModelPage(webDriver);
        cyclicsendforcorrection = new CyclicSendForCorrectionPage(webDriver);
        autoclaimpage = new AutoClaimPage(webDriver);
        flowsPageUiCommonFunctions = new FlowsPageUiCommonFunctions(webDriver);
        verifyCRLockingInDeltaSyncPage = new verifyCRLockingInDeltaSyncPage(webDriver);

        countUpdateAgainstTasksIconsPage = new CountUpdateAgainstTasksIconsPage(webDriver);
        excelConnectCrPage = new ExcelConnectCRPage(webDriver);
        groupflowclaimpage = new GroupFlowClaimPage(webDriver);

        defaultClassDependencyPage = new DefaultClassDependencyPage(webDriver);

        verifyChangeLockingInMdoRestPage = new VerifyChangeLockingInMdoRestPage(webDriver);

        formsPageUiCommonFunctions = new FormsPageUiCommonFunctions(webDriver);

        taskPageUiCommonFunctions = new TaskPageUiCommonFunctions(webDriver);

        checkCRLockingForParentChildInExcelPage = new CheckCRLockingForParentChildInExcelPage(webDriver);


        processLogsPageCommonFunctions = new ProcessLogsPageUiCommonFunctions(webDriver);

        recCreationTransactionUiCommonFunctions = new RecCreationTransactionUiCommonFunctions(webDriver);
        editDatasetUiCommonFunctions = new EditDatasetUiCommonFunctions(webDriver);

        formSectionPage = new FormSectionPage(webDriver);
        daxeXPFormSavingSmartTab = new DaxeXPFormSavingSmartTab(webDriver);

        dqmViewPage = new DQMViewPage(webDriver);
        rolesAndPermissionsUiCommonFunctions = new RolesAndPermissionsUiCommonFunctions(webDriver);

        classificationUiCommonFunctions = new ClassificationUiCommonFunctions(webDriver);
        packageImportExportUiCommonFunctions = new PackageImportExportUiCommonFunctions(webDriver);
        summaryPageUiCommonFunctions = new SummaryPageUiCommonFunctions(webDriver);

    }
    
    public HomeTaskAnalyticsPage homeTaskAnalyticsPage() {
    	return homeTaskAnalyticsPage;
    }

    public JobsUiCommonFunctions jobsUiCommonFunctions() {
        return jobsUiCommonFunctions;
    }

    public PackageImportExportUiCommonFunctions packageImportExportUiCommonFunctions() {
        return packageImportExportUiCommonFunctions;
    }

    public DQMViewPage dqmViewPage() {
        return dqmViewPage;
    }


    public LoginPage loginPage() {
        return loginPage;
    }

    public AddMaterialMaster materialMaster() {
        return materialmaster;
    }

    public ListPageSearch listPageSearch() {
        return listPageSearch;
    }

    public ProcessLog processLog() {
        return processLog;
    }

    public ListView listView() {
        return listView;
    }

    public MaterialCreation materialCreation() {
        return materialCreation;
    }

    public Flow flow() {
        return flow;
    }

    public HomePage homePage() {
        return homePage;
    }

    public Workflow11 workflow11() {
        return workflow11;
    }

    public WorkFlowEight workFlowEight() {
        return workFlowEight;
    }


    public AddPlatformObject addPlatformObject() {
        return addPlatformObject;
    }

    public CopyFromPage copyFromPage() {
        return copyFromPage;
    }

    public OneColumnLayout oneColumnLayout() {
        return oneColumnLayout;

    }

    public ChangeDataPage changeDataPage() {
        return changeDataPage;
    }

    public CancelFunctionalityPage cancelFunctionalityPage() {
        return cancelFunctionalityPage;
    }

    public DuplicateRule duplicateRule() {
        return duplicateRule;
    }


    public SaveAsDraftPage saveAsDraftPage() {

        return saveAsDraftPage;
    }


    public DuplicateRuleWithRejectionPage duplicateRuleWithRejectionPage() {
        return duplicateRuleWithRejectionPage;
    }

    public DefaultAndRestricationsPage defaultAndRestricationsPage() {
        return defaultAndRestricationsPage;
    }

    public AddressMaintenancePage addressMaintenancePage() {
        return addressMaintenancePage;
    }

    public DaxeValidationPage daxeValidationPage() {
        return daxeValidationPage;
    }

    public CrossDataSetRulePage crossDataSetRulePage() {
        return crossDataSetRulePage;
    }


    public BusinessPartnerPage businessPartnerPage() {
        return businessPartnerPage;
    }

    public DescriptionRulePage descriptionRulePage() {
        return descriptionRulePage;

    }

    public DatascopeFiltersPage dataScopeFiltersPage() {
        return datascopeFiltersPage;
    }

    @Override
    public MyWorkspaceFunctionalityPage myWorkSpace() {
        return myWorkSapce;
    }

    public ParallelRejectionFlow parallelRejectionFlow() {
        return parallelRejectionFlow;
    }

    public TaskAdministrationPage taskAdministrationPage() {

        return taskAdministrationPage;
    }

    public DaxeTransformationPage daxeTransformationPage() {
        return daxeTransformationPage;
    }

    public InviteUserAndPartnersPage inviteUserAndPartnersPage() {
        return inviteUserAndPartnersPage;
    }

    @Override
    public InitialCutoverFunctionalityPage initialCutoverFunctionality() {

        return initialCutoverFunctionalityPage;
    }

    public LanguageTranslationPage languageTranslationPage() {
        return languageTranslationPage;
    }


    public RuleDescVerifyWithRetriggerDaxeAndIntegrationPage ruleDescVerifyWithRetriggerDaxeAndIntegrationPage() {
        return ruleDescVerifyWithRetriggerDaxeAndIntegrationPage;
    }

    public DelegatingRecordPage delegatingRecordPage() {
        return delegatingRecordPage;
    }


    @Override
    public DependencyDownloadAndUploadPage dependencyDownloadAndUploadPage() {

        return dependencyDownloadAndUploadPage;
    }

    public DaxeTransformationWithChildDatasetPage daxeTransformationWithChildDatasetPage() {
        return daxeTransformationWithChildDatasetPage;
    }

    public DashBoardDownloadFunctionality dashBoardDownloadFunctionality() {
        return dashBoardDownloadFunctionality;
    }

    @Override
    public WorkfowDashboardPage workfowDashboardPage() {
        return workfowDashboardPage;
    }

    public SessionTimeoutPage sessionTimeoutPage() {
        return sessionTimeoutPage;
    }


    @Override
    public OnlineExcelConnectPage onlineExcelConnectPage() {

        return onlineExcelConnectPage;
    }

    public ActivateDeactivatePage activateDeactivatePage() {
        return activateDeactivatePage;
    }


    @Override
    public EmailNotificationPage emailNotificationPage() {
        return emailNotificationPage;
    }

    @Override
    public AllowExtensionOrUpdatesExactlyOnePage allowExtensionOrUpdatesExactlyOnePage() {
        return allowExtensionOrUpdatesExactlyOnePage;
    }

    public DIW_Duplicate_Rule_Page diwdupliacterulepage() {
        return diwdupliacterulepage;
    }

    public Decisiontablepage decisiontablepage() {
        return decisiontablepage;
    }

    @Override
    public ExternalValidationRulePage externalValidationRule() {
        return externalValidationRule;

    }

    public NewTenantOnboardPage newtenantOnboardPage() {
        return newtenantOnboardPage;
    }

    public DropdownUploadPage dropdownUploadpage() {
        return dropdownUploadPage;
    }


    public ExternalValidationInExcelPage externalValidationInExcelPage() {
        return externalValidationInExcelPage;
    }

    public VerifyDirectFlowNavigationToBusinessCentralPage verifyDirectFlowNavigationToBusinessCentralPage() {
        return verifyDirectFlowNavigationToBusinessCentralPage;
    }

    public DatasetReferenceConfigurationPage datasetReferenceConfigurationPage() {
        return datasetReferenceConfigurationPage;
    }

    public LookupReferenceConfigurationPage lookupReferenceConfigurationPage() {
        return lookupReferenceConfigurationPage;
    }


    public DIWPage diwPage() {
        return diwPage;

    }

    public OneViewPage oneViewPage() {
        return oneViewPage;
    }

    public DisplayCriteriaVerificationPage displayCriteriaVerificationPage() {
        return displayCriteriaVerificationPage;
    }

    public SystemErrorVerificationPage systemErrorVerificationPage() {
        return systemErrorVerificationPage;
    }

    public CustomFilterPage customFilterPage() {
        return customFilterPage;
    }

    public TaskFolderVerificationPage taskFolderVerificationPage() {
        return taskFolderVerificationPage;
    }

    public HomePageUiCommonFunctions homePageUiCommonFunctions() {
        return homePageUiCommonFunctions;
    }

    public CountUpdateTaskFolderVerificationPage countUpdateTaskFolderVerificationPage() {
        return countUpdateTaskFolderVerificationPage;
    }

    public DataPageUiCommonFunctions dataPageUiCommonFunctions() {
        return dataPageUiCommonFunctions;

    }

    public FlowsPageUiCommonFunctions flowsPageUiCommonFunctions() {
        return flowsPageUiCommonFunctions;
    }

    public SettingUiCommonFunctions settingUiCommonFunctions() {
        return settingUiCommonFunctions;
    }

    public DashboardUiCommonFunctions dashboardUiCommonFunctions() {
        return dashboardUiCommonFunctions;
    }

    public DataModelPage dataModelPage() {
        return dataModelPage;
    }

    public OrganisationUiCommonFunctions organisationUiCommonFunctions() {
        return organisationUiCommonFunctions;
    }

    public VerifyRetentionInCustomFilterPage verifyRetentionInCustomFilterPage() {
        return verifyRetentionInCustomFilterPage;
    }


    public CyclicSendForCorrectionPage cyclicSendForCorrection() {
        return cyclicsendforcorrection;
    }

    public ChangeRequestLockingOnUiPage changeRequestLockingOnUiPage() {
        return changeRequestLockingOnUiPage;
    }

    public HomePageBulkGroupOperationsPage homePageBulkGroupOperationsPage() {
        return homePageBulkGroupOperationsPage;
    }

    public AutoClaimPage autoclaimpage() {
        return autoclaimpage;
    }


    public Page.verifyCRLockingInDeltaSyncPage verifyCRLockingInDeltaSyncPage() {
        return verifyCRLockingInDeltaSyncPage;
    }


    public CountUpdateAgainstTasksIconsPage countUpdateAgainstTasksIconsPage() {
        return countUpdateAgainstTasksIconsPage;
    }


    public ExcelConnectCRPage excelConnectCrPage() {
        return excelConnectCrPage;

    }


    public GroupFlowClaimPage groupflowclaimpage() {
        return groupflowclaimpage;
    }


    @Override
    public DefaultClassDependencyPage defaultClassDependencyPage() {
        return defaultClassDependencyPage;
    }

    public VerifyChangeLockingInMdoRestPage verifyChangeLockingInMdoRestPage() {


        return verifyChangeLockingInMdoRestPage;
    }


    public OrganisationDataManagementPage organisationDataManagementPage() {
        return verifyGridExportFunctionalityPage;
    }


    public TaskPageUiCommonFunctions taskPageUiCommonFunctions() {
        return taskPageUiCommonFunctions;
    }


    public CheckCRLockingForParentChildInExcelPage checkCRLockingForParentChildInExcelPage() {
        return checkCRLockingForParentChildInExcelPage;
    }

    public ProcessLogsPageUiCommonFunctions processLogsPageCommonFunctions() {
        return processLogsPageCommonFunctions;
    }

    public FormsPageUiCommonFunctions formsPageUiCommonFunctions() {
        return formsPageUiCommonFunctions;
    }

    public EditDatasetUiCommonFunctions editDatasetUiCommonFunctions() {
        return editDatasetUiCommonFunctions;
    }


    public RecCreationTransactionUiCommonFunctions recCreationTransactionUiCommonFunctions() {
        return recCreationTransactionUiCommonFunctions;


    }

    public FormSectionPage formSectionPage() {
        return formSectionPage;

    }

    public DaxeXPFormSavingSmartTab daxeXPFormSavingSmartTab() {
        return daxeXPFormSavingSmartTab;
    }

    public RolesAndPermissionsUiCommonFunctions rolesAndPermissionsUiCommonFunctions() {
        return rolesAndPermissionsUiCommonFunctions;
    }

    public ClassificationUiCommonFunctions classificationUiCommonFunctions() {
        return classificationUiCommonFunctions;
    }


    public SummaryPageUiCommonFunctions summaryPageUiCommonFunctions() {
        return summaryPageUiCommonFunctions;
    }
}

