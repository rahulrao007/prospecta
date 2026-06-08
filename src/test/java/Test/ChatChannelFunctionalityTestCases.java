package Test;
import Utils.BasePage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ChatChannelFunctionalityTestCases extends BasePage {
    @Test
    @Parameters("env")
    public void verify_chat_functionality_on_transaction_screen(String env) throws Exception {
        log("Testcase: To verify that after deleting comments on the Reviewer step, the deleted comments should not get re-appear on Approver step QAA-TC-15722");
        SoftAssert softAssert = new SoftAssert();
        objectService().loginPage().goToURL(env);
        objectService().loginPage().initiator_SignIn();
        objectService().dataPageUiCommonFunctions().goToDataTab();
        objectService().dataPageUiCommonFunctions().searchDatasetOnDataPage("Material Master");
        objectService().dataPageUiCommonFunctions().clickNewRecordUsingFlow("Classification with class type");
        String automationNumber=objectService().recCreationTransactionUiCommonFunctions().fillAndReturnUniqueAutomationNumber();
        objectService().recCreationTransactionUiCommonFunctions().clickOnChatIcon();
        objectService().recCreationTransactionUiCommonFunctions().clickOnChatTypeText();
        objectService().recCreationTransactionUiCommonFunctions().enterComments("Record creation at Initiator");
        objectService().recCreationTransactionUiCommonFunctions().clickOnSendChatButton();
        objectService().recCreationTransactionUiCommonFunctions().submitButtonOnTransactionScreen();
        String recordNumber=objectService().dataPageUiCommonFunctions().searchRecordInListPage(automationNumber);
        objectService().loginPage().reviewer_SignIn();
        objectService().homePageUiCommonFunctions().clickOnHomeTab();
        objectService().homePageUiCommonFunctions().goToInbox();
        objectService().homePageUiCommonFunctions().searchRecordNumberInCurrentTab(recordNumber);
        objectService().taskPageUiCommonFunctions().operationOnRecordFromElipicesIconMenu(recordNumber,"Approve");
        objectService().recCreationTransactionUiCommonFunctions().clickOnChatIcon();
        objectService().recCreationTransactionUiCommonFunctions().hoverOnComment(softAssert);
        objectService().recCreationTransactionUiCommonFunctions().clickOnEllipisIconOfChatChannel();
        objectService().recCreationTransactionUiCommonFunctions().clickOnDeleteChatComment();
        objectService().recCreationTransactionUiCommonFunctions().approveSucessfullyTheRecord();
        objectService().loginPage().approver_SignIn();
        objectService().homePageUiCommonFunctions().goToInbox();
        objectService().homePageUiCommonFunctions().searchRecordNumberInCurrentTab(recordNumber);
        objectService().taskPageUiCommonFunctions().operationOnRecordFromElipicesIconMenu(recordNumber,"Approve");
        objectService().recCreationTransactionUiCommonFunctions().clickOnChatIcon();
        objectService().recCreationTransactionUiCommonFunctions().verifyEmptyStateInChatSection(softAssert);
        softAssert.assertAll();
    }
}
