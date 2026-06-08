package ServiceHelper;

import Utils.BasePage;
import Utils.Entity.UserCredential;
import Utils.Enums.UserLoginRole;
import contracts.IAuthenticationService;

public class AuthenticationService extends BasePage implements IAuthenticationService {
    UserCredential userCredential = null;

    public UserCredential getCredentials(UserLoginRole loggedInUserRole, String environmentName) {
        userCredential = new UserCredential();

        switch (loggedInUserRole) {
            case INITIATOR: {
                userCredential.setUsername(getPropertyValue(environmentName + "InitiatorUserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "InitiatorPassword"));
                break;
            }
            case INITIATOR2: {
                userCredential.setUsername(getPropertyValue(environmentName + "InitiatorUserName2"));
                userCredential.setPassword(getPropertyValue(environmentName + "InitiatorPassword2"));
                break;
            }
            case REVIEWER: {
                userCredential.setUsername(getPropertyValue(environmentName + "ReviewerUserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "ReviewerPassword"));
                break;
            }
            case REVIEWER2: {
                userCredential.setUsername(getPropertyValue(environmentName + "ReviewerUserName2"));
                userCredential.setPassword(getPropertyValue(environmentName + "ReviewerPassword2"));
                break;
            }
            case REVIEWER3: {
                userCredential.setUsername(getPropertyValue(environmentName + "ReviewerUserName3"));
                userCredential.setPassword(getPropertyValue(environmentName + "ReviewerPassword3"));
                break;
            }
            case REVIEWER4: {
                userCredential.setUsername(getPropertyValue(environmentName + "ReviewerUserName4"));
                userCredential.setPassword(getPropertyValue(environmentName + "ReviewerPassword4"));
                break;
            }
            case REVIEWER5: {
                userCredential.setUsername(getPropertyValue(environmentName + "ReviewerUserName5"));
                userCredential.setPassword(getPropertyValue(environmentName + "ReviewerPassword5"));
                break;
            }
            case APPROVER: {
                userCredential.setUsername(getPropertyValue(environmentName + "ApproverUserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "ApproverPassword"));
                break;
            }
            case ADMIN_USER: {
                userCredential.setUsername(getPropertyValue(environmentName + "AdminUserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "AdminUserPassword"));
                break;
            }
            case PARALLELREVIEWER: {
                userCredential.setUsername(getPropertyValue(environmentName + "ParallelReviewerUserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "ParallelReviewerPassword"));
                break;
            }
            case PARALLELREQAPPROVER: {
                userCredential.setUsername(getPropertyValue(environmentName + "ParallelReq_ApprovalUserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "ParallelReq_ApprovalPassword"));
                break;
            }
            case PARALLELTWOUSER: {
                userCredential.setUsername(getPropertyValue(environmentName + "ParallelTwoUserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "ParallelTwoPassword"));
                break;
            }
            case PARALLELNS1: {
                userCredential.setUsername(getPropertyValue(environmentName + "ParallelNS1UserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "ParallelNS1Password"));
                break;
            }
            case PARALLELNS2: {
                userCredential.setUsername(getPropertyValue(environmentName + "ParallelNS2UserName"));
                userCredential.setPassword(getPropertyValue(environmentName + "ParallelNS2Password"));
                break;
            }
            case EXCELINITIATOR: {
                userCredential.setUsername(getPropertyValue("ExcelInitiatorUserName"));
                userCredential.setPassword(getPropertyValue("ExcelInitiatorPassword"));
                break;
            }
            case EXCELREVIEWER: {
                userCredential.setUsername(getPropertyValue("ExcelReviewerUserName"));
                userCredential.setPassword(getPropertyValue("ExcelReviewerPassword"));
                break;
            }
            case EXCELAPPROVER: {
                userCredential.setUsername(getPropertyValue("ExcelApproverUserName"));
                userCredential.setPassword(getPropertyValue("ExcelApproverPassword"));
                break;
            }
            case ACTIVATEADMIN: {
                userCredential.setUsername(getPropertyValue("activateuser"));
                userCredential.setPassword(getPropertyValue("activatepassword"));
                break;
            }

            case ACTIVATEADMIN2: {
                userCredential.setUsername(getPropertyValue("activateuser2"));
                userCredential.setPassword(getPropertyValue("activatepassword2"));
                break;
            }
            case EXCELAUTOMATE: {
                userCredential.setUsername(getPropertyValue("ExcelAutomateUserName"));
                userCredential.setPassword(getPropertyValue("ExcelAutomatePassword"));
                break;
            }
            case EXCELADMIN:{
    			userCredential.setUsername(getPropertyValue("ExcelAdminUserName"));
    			userCredential.setPassword(getPropertyValue("ExcelAdminPassword"));
    			break;
    		}
            case INITIATOR_YOPMAIL: {
                userCredential.setUsername(getPropertyValue(environmentName + "InitiatorUserNameYopmail"));
                userCredential.setPassword(getPropertyValue(environmentName + "InitiatorPasswordYopmail"));
                break;
            }
            case REVIEWER_YOPMAIL: {
                userCredential.setUsername(getPropertyValue(environmentName + "ReviewerUserNameYopmail"));
                userCredential.setPassword(getPropertyValue(environmentName + "ReviewerPasswordYopmail"));
                break;
            }
            case APPROVER_YOPMAIL: {
                userCredential.setUsername(getPropertyValue(environmentName + "ApproverUserNameYopmail"));
                userCredential.setPassword(getPropertyValue(environmentName + "ApproverPasswordYopmail"));
                break;
            }
            case AT85_ADMIN: {
            	userCredential.setUsername(getPropertyValue(environmentName + "AT85Admin"));
            	userCredential.setPassword(getPropertyValue(environmentName + "AT85AdminPassword"));
            	break;
            }
            case AT85_USER: {
            	userCredential.setUsername(getPropertyValue(environmentName + "AT85User"));
            	userCredential.setPassword(getPropertyValue(environmentName + "AT85UserPassword"));
            	break;
            }
            case AT85_INITIATOR: {
            	userCredential.setUsername(getPropertyValue(environmentName + "AT85Initiator"));
            	userCredential.setPassword(getPropertyValue(environmentName + "AT85InitiatorPassword"));
            	break;
            }
            
            default: {
                userCredential.setUsername(getPropertyValue(environmentName + "InitiatorUsername"));
                userCredential.setPassword(getPropertyValue(environmentName + "InitiatorPassword"));
                break;
            }
        }
        return userCredential;
    }
}
