package InsureXPostLoginAction.portlet;

import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.RoleLocalService;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.service.UserGroupRoleLocalService;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(
	service = ModelListener.class,
	immediate = true
)
public class UserModelListener extends BaseModelListener<User> {

	@Override
	public void onAfterCreate(User model) throws ModelListenerException {
		try {
			String roleName = "Customer";
			String siteFriendlyURL = "/insurex";
			
			// 1. Fetch your InsureX Site Group object context
			Group insurexSite = groupLocalService.getFriendlyURLGroup(model.getCompanyId(), siteFriendlyURL);
			
			if (insurexSite != null) {
				// 2. Add the user as a basic member of the InsureX Site using the injected service instance
				userLocalService.addGroupUsers(
					insurexSite.getGroupId(), 
					new long[] { model.getUserId() }
				);
				System.out.println("######### Added user to Site membership: " + siteFriendlyURL);

				// 3. Fetch the standard role definition
				Role customerSiteRole = roleLocalService.getRole(model.getCompanyId(), roleName);
				
				if (customerSiteRole != null) {
					// 4. Assign the user to this role WITHIN the specific site scope
					userGroupRoleLocalService.addUserGroupRoles(
						new long[] { model.getUserId() }, 
						insurexSite.getGroupId(), 
						customerSiteRole.getRoleId()
					);
					System.out.println("######### Customer Site Role successfully applied for: " + model.getScreenName());
				}
			} else {
				System.out.println("######### Assignment Skipped: Site " + siteFriendlyURL + " not found.");
			}
			
		} catch (PortalException e) {
			System.err.println("Error in ModelListener: " + e.getMessage());
			throw new ModelListenerException(e);
		}
	}

	@Reference
	private RoleLocalService roleLocalService;
	
	@Reference
	private GroupLocalService groupLocalService;

	@Reference
	private UserLocalService userLocalService; // Added safe OSGi mapping reference entry here

	@Reference
	private UserGroupRoleLocalService userGroupRoleLocalService;
}