package contracts;

import Utils.Entity.UserCredential;
import Utils.Enums.UserLoginRole;

/**
Interface For IAuthentication Service
 */
public interface IAuthenticationService {
	UserCredential getCredentials(UserLoginRole loggedInUserRole, String environmentName);
}
