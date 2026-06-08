package Utils.Enums;

import java.io.Serializable;

public enum UserLoginRole  implements Serializable {

	INITIATOR, INITIATOR2, REVIEWER, APPROVER, REVIEWER2, PARTNER , ADMIN_USER, PARALLELREVIEWER, PARALLELREQAPPROVER, PARALLELTWOUSER, PARALLELNS1, PARALLELNS2, REVIEWER3 , REVIEWER4, REVIEWER5,EXCELINITIATOR,EXCELREVIEWER,EXCELAPPROVER,ACTIVATEADMIN, ACTIVATEADMIN2, EXCELAUTOMATE, EXCELADMIN,INITIATOR_YOPMAIL, REVIEWER_YOPMAIL, APPROVER_YOPMAIL, AT85_ADMIN, AT85_USER, AT85_INITIATOR;

	@Override
	public String toString() {
		switch (this) {
		case INITIATOR:
			return "Initiator";
			case INITIATOR2:
				return "Initiator2";
		case REVIEWER:
			return "Reviewer";
		case REVIEWER2:
			return "Reviewer2";
		case REVIEWER3:
			return "Reviewer3";
		case REVIEWER4:
			return "Reviewer4";
		case REVIEWER5:
			return "Reviewer5";
		case APPROVER:
			return "Approver";
		case PARTNER:
			return "Partner";
		case ADMIN_USER:
			return "Admin_user";
		case PARALLELREVIEWER:
			return "parallelreviewer";
		case PARALLELREQAPPROVER:
			return "parallelreqapprover";
		case PARALLELTWOUSER:
			return "paralleltwouser";
		case PARALLELNS1:
			return "parallelNS1";
		case PARALLELNS2:
			return "parallelNS2";
		case EXCELINITIATOR:
			return "excelInitiator";
		case EXCELREVIEWER:
			return "excelReviewer";
		case EXCELAPPROVER:
			return "excelApprover";
		case ACTIVATEADMIN:
		    return "activateadmin";
		case ACTIVATEADMIN2:
		    return "activateadmin2";
		case EXCELAUTOMATE:
			return "ExcelAutomate";
		case EXCELADMIN:
			return "ExcelAdmin";
        case INITIATOR_YOPMAIL:
            return "initiatorYopmail";
        case REVIEWER_YOPMAIL:
            return "reviewerYopmail";
        case APPROVER_YOPMAIL:
            return "approverYopmail";
        case AT85_ADMIN:
        	return "AT85Admin";
        case AT85_USER:
        	return "AT85User";
        case AT85_INITIATOR:
        	return "AT85Initiator";
		default:
			return "Unknown";
		}
	}
}


