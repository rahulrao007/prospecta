package Test;

import Utils.BasePage;
import Utils.Enums.UserLoginRole;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static Page.MyWorkspaceFunctionalityPage.common;

public class DiwAndDashboardsTestcases extends BasePage {

    /**
     * Verify "Data quality score" in dashboards for module dataset [QAA-440]
     */


    /**
     * Testcase: To Verify that user is able to set default filter in Metric widgets, Table and stacked bar[QAA-TC-582]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyThatUserIsAbleToSetDefaultFilterInMetricWidgetsTableAndStackedBar(String env) throws Exception {
        log("Testcase: To Verify that user is able to set default filter in Metric widgets, Table and stacked bar[QAA-TC-582/ MDMF-TC-11156]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyThatUserIsAbleToSetDefaultFilterInMetricWidgetsTableAndStackedBar();
    }

    /**
     * Testcase: To Verify Table Widget For success Records[QAA-TC-606]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyTableWidgetForSuccessRecords(String env) throws Exception {
        log("Testcase: To Verify Table Widget For success Records[QAA-TC-606]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        String automationNumberAPI = "REST12121";
        log("API started");
        String token = objectService().materialMaster().generateBearerToken(automationNumberAPI);
        objectService().materialMaster().PostApiForGetSuccessStatus(token,env);
        objectService().materialMaster().verify_Table_Widget_For_Success_Records_Through_AutomationNumber_In_Dashboards(automationNumberAPI);

        log("Web started");
        objectService().materialMaster().create_Single_Step_Flow_For_Success_Records(automationNumber);
        objectService().materialMaster().verify_Table_Widget_For_Success_Records_Through_AutomationNumber_In_Dashboards(automationNumber);

    }

    /**
     * Testcase: To Verify Table Widget For Error Records[QAA-TC-607]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyTableWidgetForErrorRecords(String env) throws Exception {
        log("Testcase: To Verify Table Widget For Error Records[QAA-TC-607]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        String automationNumberAPI = "REST12122";
        log("API started");
        String token = objectService().materialMaster().generateBearerToken(automationNumberAPI);
        objectService().materialMaster().PostApiForGetErrorStatus(token,env);
        objectService().materialMaster().verify_Table_Widget_For_Error_Records_Through_AutomationNumber_In_Dashboards(automationNumberAPI);

        log("Web started");
        objectService().materialMaster().create_Single_Step_Flow_For_Error_Records(automationNumber);
        objectService().materialMaster().verify_Table_Widget_For_Error_Records_Through_AutomationNumber_In_Dashboards(automationNumber);
    }

    /**
     * Testcase: To Verify Table Widget For Some Success and Some Error Records[QAA-TC-608]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyTableWidgetForSuccessAndErrorRecords(String env) throws Exception {
        log("Testcase: To Verify Table Widget For Some Success and Some Error Records[QAA-TC-608]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        String automationNumberAPI = "REST12123";
        log("API started");
        String token = objectService().materialMaster().generateBearerToken(automationNumberAPI);
        objectService().materialMaster().PostApiForGetSuccessAndErrorStatus(token,env);
        objectService().materialMaster().verify_Table_Widget_For_Success_And_Error_Records_Through_AutomationNumber_In_Dashboards(automationNumberAPI);

        log("Web started");
        objectService().materialMaster().create_Single_Step_Flow_For_Success_And_Error_Records(automationNumber);
        objectService().materialMaster().verify_Table_Widget_For_Success_And_Error_Records_Through_AutomationNumber_In_Dashboards(automationNumber);
    }

    /**
     * Testcase: To verify global filter on Filter, Metric(count), Bar/Pie, Table, Stacked bar widgets[QAA-TC-609]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyGlobalFilterOnFilterMetricCountBarPieTableStackedBarWidgets(String env) throws Exception {
        log("Testcase: To verify global filter on Filter, Metric(count), Bar/Pie, Table, Stacked bar widgets[QAA-TC-609/TC-9375]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        //String automationNumber = "13320367";
        objectService().materialMaster().create_Single_Step_Flow_For_Success_And_Error_Records(automationNumber);
        objectService().materialMaster().verifyGlobalFilterOnFilterMetricCountBarPieTableStackedBarWidgets(automationNumber);
    }

    /**
     * Testcase: To  Verify that Stack Bar chart and Bar Chart configured with CDE fields are getting filtered on applying filter on Table widget.[QAA-TC-727]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyThatStackBarChartAndBarChartConfiguredWithCDEFieldsAreGettingFilteredOnApplyingFilterOnTableWidget(String env) throws Exception {
        log("Testcase: To  Verify that Stack Bar chart and Bar Chart configured with CDE fields are getting filtered on applying filter on Table widget.[QAA-TC-727]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        String automationNumberAPI = "REST123456";
        log("API started");
        String token = objectService().materialMaster().generateBearerToken(automationNumberAPI);
        objectService().materialMaster().PostApiForGetSuccessStatus(token,env);
        objectService().materialMaster().verifyThatStackBarChartAndBarChartConfiguredWithCDEFieldsAreGettingFilteredOnApplyingFilterOnTableWidget(automationNumberAPI);

    }

    /**
     *
     * Verify "DIW Dataset" in dashboard [QAA-451]
     */

    /**
     * Testcase: To Verify the DIW Dataset type in Metric Widget[QAA-TC-624,QAA-TC-638,QAA-TC-640,QAA-TC-641]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyTheDIWDatasetTypeInMetricWidget(String env) throws Exception {
        log("Testcase: To Verify the DIW Dataset type in Metric Widget[QAA-TC-624,QAA-TC-638,QAA-TC-640,QAA-TC-641]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String automationNumber = common.generateRandomNumber(8);
        //String automationNumber = "13320367";
        objectService().materialMaster().verify_DIW_Dataset_type_In_Metric_Widget();
        objectService().materialMaster().verify_DIW_Dataset_type_In_Metric_Widget_Dashboards();
    }

    /**
     *
     * Verify "User information dataset" in dashboard [QAA-448]
     */

    /**
     * Testcase: To Verify that user should be able to create FILTER WIDGET in USER INFORMATION DATASET in dashboard[QAA-TC-616]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Filter_Widget_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase: Verify that user should be able to create FILTER WIDGET in USER INFORMATION DATASET in dashboard[QAA-TC-616]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().materialMaster().user_Should_Be_Able_To_Create_Filter_Widget_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase: To Verify that user should be able to create METRIC WIDGET in USER INFORMATION DATASET in dashboard[QAA-TC-617]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Metric_Widget_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase: Verify that user should be able to create METRIC WIDGET in USER INFORMATION DATASET in dashboard[QAA-TC-617]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().materialMaster().user_Should_Be_Able_To_Create_Metric_Widget_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase:  To Verify that user should be able to create TABLE WIDGET in USER INFORMATION DATASET in dashboard.[QAA-TC-618]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Table_Widget_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase:  To Verify that user should be able to create TABLE WIDGET in USER INFORMATION DATASET in dashboard.[QAA-TC-618]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().user_Should_Be_Able_To_Create_Table_Widget_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase:  To Verify that user should be able to create BAR/PIE CHART WIDGET in USER INFORMATION DATASET in dashboard.[QAA-TC-620]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Bar_Pie_Chart_Widget_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase:  To Verify that user should be able to create BAR/PIE CHART WIDGET in USER INFORMATION DATASET in dashboard.[QAA-TC-620]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().user_Should_Be_Able_To_Create_Bar_Pie_Chart_Widget_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase:  To Verify that user should be able to create STACKED BAR WIDGET in USER INFORMATION DATASET in dashboard.[QAA-TC-621]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_STACKED_BAR_Widget_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase:  To Verify that user should be able to create STACKED BAR WIDGET in USER INFORMATION DATASET in dashboard.[QAA-TC-621]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().user_Should_Be_Able_To_Create_STACKD_BAR_Widget_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }


    //commented due to a bug MDMF-21458
//    /**
//     * Testcase: To verify global filter on Filter, Metric(count), Bar/Pie, Table, Stacked bar widgets and Time Series Widget[QAA-TC-670]
//     *
//     * @param env
//     * @return
//     * @throws Exception
//     */
//    @Test
//    @Parameters("env")
//    public void verifyGlobalFilterOnFilterMetricCountBarPieTableStackedBarWidgetsAndTimeSeriesWidget(String env) throws Exception {
//        log("Testcase: To verify global filter on Filter, Metric(count), Bar/Pie, Table, Stacked bar widgets and Time Series Widget[QAA-TC-670]");
//        objectService().loginPage().goToURL(env);
//        objectService().loginPage().initiator_SignIn();
//        objectService().materialMaster().User_Should_Be_Able_To_Create_STACKD_BAR_Widget_In_USER_INFORMATION_DATASET_In_Dashboard();
//    }

    /**
     * Testcase: To verify for add collaborator in user information dashboard.[QAA-TC-705]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_For_Add_Collaborator_In_User_Information_Dashboard(String env) throws Exception {
        log("Testcase: To verify for add collaborator in user information dashboard.[QAA-TC-705]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().add_Collaborator_In_User_Information_Dashboard();
    }

    /**
     * Testcase: Verify that user should be able to create filter widget without default filter in USER INFORMATION DATASET in dashboard.[QAA-TC-731]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Filter_Without_Default_Filter_Widget_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase: Verify that user should be able to create filter widget without default filter in USER INFORMATION DATASET in dashboard.[QAA-TC-731]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().user_Should_Be_Able_To_Create_Filter_Widget_Without_Default_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase: To Verify that user should be able to create METRIC WIDGET Without Default Filter in USER INFORMATION DATASET in dashboard[QAA-TC-732]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Metric_Widget_Without_Default_Filter_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase: To Verify that user should be able to create METRIC WIDGET Without Default Filter in USER INFORMATION DATASET in dashboard[QAA-TC-732]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().user_Should_Be_Able_To_Create_Metric_Widget_Without_Defaults_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase:  To Verify that user should be able to create TABLE WIDGET without Default filter in USER INFORMATION DATASET in dashboard.[QAA-TC-733]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Table_Widget_Without_Default_Filter_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase:  To Verify that user should be able to create TABLE WIDGET without Default filter in USER INFORMATION DATASET in dashboard.[QAA-TC-733/TC-5558]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().materialMaster().user_Should_Be_Able_To_Create_Table_Widget_Without_Default_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase:  To Verify that user should be able to create BAR/PIE CHART WIDGET Without Default Filter in USER INFORMATION DATASET in dashboard.[QAA-TC-734]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_Bar_Pie_Chart_Widget_Without_Default_filter_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase:  To Verify that user should be able to create BAR/PIE CHART WIDGET Without Default Filter in USER INFORMATION DATASET in dashboard.[QAA-TC-734]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().user_Should_Be_Able_To_Create_Bar_Pie_Chart_Widget_Without_Default_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase:  To Verify that user should be able to create STACKED BAR WIDGET Without Default filter in USER INFORMATION DATASET in dashboard.[QAA-TC-735]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_That_User_Should_Be_Able_To_Create_STACKED_BAR_Widget_Without_Default_Filter_In_USER_INFORMATION_DATASET_In_Dashboard(String env) throws Exception {
        log("Testcase:  To Verify that user should be able to create STACKED BAR WIDGET Without Default Filter in USER INFORMATION DATASET in dashboard.[QAA-TC-735]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().user_Should_Be_Able_To_Create_STACKD_BAR_Widget_Without_Default_In_USER_INFORMATION_DATASET_In_Dashboard();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     *
     * Verify "Workflow Dataset" in dashboard [QAA-449]
     */

    /**
     * Testcase: To verify Report type as Time spent for Within time limit[QAA-TC-614]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyReportTypeAsTimeSpentForWithinTimeLimit(String env) throws Exception {
        log("Testcase: To verify Report type as Time spent for Within time limit[QAA-TC-614]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyReportTypeAsTimeSpentForWithinTimeLimit("Count Timespent reports Stepwise Time taken timeba");
        objectService().materialMaster().verifyReportTypeAsTimeSpentForWithinTimeLimit("Stepwise-YES, Timespent reports timeline");
    }

    /**
     * Testcase: To verify Report type as Time spent for Exceed time limit[QAA-TC-615]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyReportTypeAsTimeSpentForExceedTimeLimit(String env) throws Exception {
        log("Testcase: To verify Report type as Time spent for Exceed time limit[QAA-TC-615]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyReportTypeAsTimeSpentForExceedTimeLimit("Count Timespent reports Stepwise Time taken timeba");
        objectService().materialMaster().verifyReportTypeAsTimeSpentForExceedTimeLimit("Stepwise-YES, Timespent reports timeline");
    }

    /**
     * Testcase: To verify Report type as SLA for Within time limit[QAA-TC-623]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyReportTypeAsSLAForWithinTimeLimit(String env) throws Exception {
        log("Testcase: To verify Report type as SLA for Within time limit[QAA-TC-623]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyReportTypeAsTimeSpentForWithinTimeLimit("Count SLA reports Stepwise Time taken timebar");
        objectService().materialMaster().verifyReportTypeAsTimeSpentForWithinTimeLimit("Line Stepwise-YES, SLA reports");
    }

    /**
     * Testcase: To verify Report type as SLA for Exceed time limit[QAA-TC-637]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyReportTypeAsSLAForExceedTimeLimit(String env) throws Exception {
        log("Testcase: To verify Report type as SLA for Exceed time limit[QAA-TC-637]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verifyReportTypeAsTimeSpentForExceedTimeLimit("Count SLA reports Stepwise Time taken timebar");
        objectService().materialMaster().verifyReportTypeAsTimeSpentForExceedTimeLimit("Line Stepwise-YES, SLA reports");
    }

    /**
     *
     * Verify "Process log Dataset" in dashboard [QAA-450]
     */

    /**
     * Testcase: To verify Process Log[QAA-TC-710]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void Verify_Process_Log(String env) throws Exception {
        log("Testcase: To verify process log[QAA-TC-710]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        String recordNumber = objectService().materialMaster().create_Single_Step_Flow();
        objectService().materialMaster().verify_Process_log_Table_Dashboard("Process log", recordNumber);
    }

    /**
     * Testcase: To verify process log in bar, stacked bar, global filter and metric widget[QAA-TC-775]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyProcessLogInBarStackedBarGlobalFilterAndMetricWidget(String env) throws Exception {
        log("Testcase: To verify process log[QAA-TC-775]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verify_Process_Log_In_Bar_Stacked_Bar_Global_Filter_And_Metric_Widget_Process_log_Table_Dashboard("Process log");
    }

    /**
     *
     * Verify "Header, Hierarchy & Grid" in dashboard for module dataset [QAA-498]
     */

    /**
     * Testcase: To verify for Table widget configured with Module dataset type.[QAA-TC-779]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_For_Table_Widget_Configured_With_Module_Dataset_Type(String env) throws Exception {
        log("Testcase: To verify for Table widget configured with Module dataset type[QAA-TC-779]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verify_For_Table_Widget_Configured_With_Module_Dataset_Type();
    }

    /**
     * Testcase: To verify bar charts for Module Dataset.[QAA-TC-780]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Bar_Charts_For_Module_Dataset(String env) throws Exception {
        log("Testcase: To verify bar charts for Module Dataset.[QAA-TC-780]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verify_Bar_Charts_For_Module_Dataset();
    }

    /**
     * Testcase: To verify pie charts for Module Dataset.[QAA-TC-781]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Pie_Charts_For_Module_Dataset(String env) throws Exception {
        log("Testcase: To verify pie charts for Module Dataset.[QAA-TC-781]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verify_Pie_Charts_For_Module_Dataset();
    }

    /**
     * Testcase: To verify table Widget for Grid Field in Module Dataset[QAA-TC-782]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Table_Widget_For_Grid_Field_In_Module_Dataset(String env) throws Exception {
        log("Testcase: To verify table Widget for Grid Field in Module Dataset[QAA-TC-782]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verify_Table_Widget_For_Grid_Field_In_Module_Dataset();
    }

    /**
     * Testcase: To verify the Metric Widget for Module Dataset[QAA-TC-783]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_The_Metric_Widget_For_Module_Dataset(String env) throws Exception {
        log("Testcase: To verify the Metric Widget for Module Dataset[QAA-TC-783]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().materialMaster().verify_The_Metric_Widget_For_Module_Dataset();
    }

    /**
     * Testcase:To Verify "Workflow Dataset" for Hierarchy in dashboard[QAA-TC-788] [QAA-511]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyWorkflowDatasetForHierarchyInDashboard(String env) throws Exception {
        log("Testcase: To Verify Workflow Dataset for Hierarchy in dashboard[QAA-TC-788]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_Yopmail_SignIn();
        objectService().materialMaster().verifyWorkflowDatasetForHierarchyInDashboard();
        objectService().materialMaster().verify_Downloaded_Excel_From_Email();
        objectService().materialMaster().openYopmailAndCount("automate_ini@yopmail.com");
        objectService().materialMaster().sendPdfToEmail();
        objectService().materialMaster().downloadPdfFromEmail();
        objectService().materialMaster().verify_Downloaded_PDF_From_Mail();

    }

    /**
     * Testcase:Table download in workflow, module, process log [QAA-TC-816] [QAA-539]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyTableDownloadInWorkflowModuleProcessLog(String env) throws Exception {
        log("Testcase:To Verify Table download in workflow, module, process log [QAA-TC-816/MDMF-TC-9874] [QAA-539]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
//        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().homePageUiCommonFunctions().clickOnHomeTab();
        objectService().myWorkSpace().openDashboardSelectionPopUp();
        objectService().materialMaster().verifyTableDownloadInWorkflowModuleProcessLog();
        //  objectService().materialMaster().verify_Count_From_Downloaded_Excel();
    }

    /**
     * Testcase: To Verify that Search functionality in user information dataset type [QAA-600] [MDMF-TC-11450]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyThatSearchFunctionalityInUserInformationDatasetType(String env) throws Exception {
        log("Testcase: Verify that Search functionality in user information dataset type [QAA-600] [MDMF-TC-11450]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().materialMaster().verifyThatSearchFunctionalityInUserInformationDatasetType();
        objectService().materialMaster().delete_Created_Dashboard();
    }

    /**
     * Testcase: To verify Delete functionality of all Widget [QAA-621] [MDMF-TC-9858]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verifyDeleteFunctionalityOfAllWidget(String env) throws Exception {
        log("Testcase: To verify Delete functionality of all Widget [QAA-621] [MDMF-TC-9858]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().materialMaster().verifyDeleteFunctionalityOfAllWidget();
    }

    /**
     * Testcase:MDMF-TC-9873 Verify field value if filter type is "Count" selected [QAA-TC-621]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Field_Value_If_Filter_Type_Is_Count_Selected(String env) throws Exception {
        log("Testcase: Verify field value if filter type is \"Count\" selected[QAA-621/ MDMF-TC-9873]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().verify_Field_Value_If_Filter_Type_Is_Count_Selected();
    }

    /**
     * Testcase:MDMF-TC-9877 Verify if user able to add Additional filter in properties column [QAA-TC-621]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_If_User_Able_To_Add_Additional_Filter_In_Properties_Column(String env) throws Exception {
        log("Testcase: Verify if user able to add Additional filter in properties column[QAA-621/ MDMF-TC-9877/MDMF-TC-9879/MDMF-TC-9880/MDMF-TC-9881]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().verify_If_User_Able_To_Add_Additional_Filter_In_Properties_Column();
    }

    /**
     * Testcase:MDMF-TC-9893: To verify Row ascending/descending sorting(Table)[QAA-TC-621]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Row_Ascending_Descending_Sorting_Table(String env) throws Exception {
        log("Testcase: To verify Row ascending/descending sorting(Table)[QAA-621/ MDMF-TC-9893]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().verify_Row_Ascending_Descending_Sorting_Table();
    }

    /**
     * Testcase:MDMF-TC-9895: To verify Default filters in table list[QAA-TC-621]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Default_Filters_In_Table_List(String env) throws Exception {
        log("Testcase: To verify Default filters in table list[QAA-621/ MDMF-TC-9895]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().verify_Default_Filters_In_Table_List();
    }

    /**
     * Testcase:MDMF-TC-9900: To verify summary view(List widget)[QAA-TC-621]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_Summary_View_List_Widget(String env) throws Exception {
        log("Testcase: To verify Default filters in table list[QAA-621/ MDMF-TC-9900]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().verify_Summary_View_List_Widget();
    }

    /**
     * MDMF-TC-10539: To verify user can select the field value inside default custom color[QAA-TC-621]
     *
     * @param env
     * @return
     * @throws Exception
     */
    @Test
    @Parameters("env")
    public void verify_User_Can_Select_The_Field_Value_Inside_Default_Custom_Color(String env) throws Exception {
        log("Testcase: To verify user can select the field value inside default custom color[QAA-621/MDMF-TC-10539/MDMF-TC-10548/MDMF-TC-10538/MDMF-TC-9906/TC-8808/TC-8812/TC-8813]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().materialMaster().verify_User_Can_Select_The_Field_Value_Inside_Default_Custom_Color();
    }

    @Test
    @Parameters("env")
    public void verify_User_Able_To_Set_Value_In_Fields_Scale_From_Scale_To_And_Scale_Step_Size(String env) throws Exception {
        log("Testcase: verify user able to set value in fields \"Scale from\", \"Scale to\" and \"Scale step size\" [QAA-TC-654/656]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().dashboardUiCommonFunctions().navigateToDashboard("Automation Dashboard");
        objectService().materialMaster().verify_User_Able_To_Set_Value_In_Fields_Scale_From_Scale_To_And_Scale_Step_Size();
    }

    @Test
    @Parameters("env")
    public void verify_That_Add_To_Home_Page_Will_Only_Be_Visible_For_User_Who_Has_Created_The_Dashboard(String env) throws Exception {
        log("Testcase: [QAA-TC-11431] To verify that 'Add to home page’ Will only be visible for that user who has created the dashboard or whom having collaborator access.");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().admin_User_SignIn();
        objectService().dashboardUiCommonFunctions().navigateToDashboard("Automation Dashboard");
        objectService().materialMaster().verify_That_Add_To_Home_Page_Functionality("Automation Dashboard");
    }
    @Test
    @Parameters("env")
    public void verifyThatUserIsAbleToSetDefaultFilterInMetricWidgetsUsingDataQualityFields(String env) throws Exception {
        log("Testcase: To Verify that User is able to set Default filter in Metric Widgets using Data Quality Fields[QAA-TC-8717/TC-8801]");
        objectService().loginPage().goToURL(env);
        objectService().loginPage().user_Login(UserLoginRole.ADMIN_USER, "Configuration Tenant");
        objectService().materialMaster().verifyThatUserIsAbleToSetDefaultFilterInMetricWidgetsUsingDataQualityFields();

    }
}
