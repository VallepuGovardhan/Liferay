package InsureXPostLoginAction.portlet;

import InsureXPostLoginAction.constants.InsureXPostLoginActionPortletKeys;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserGroupRoleLocalServiceUtil;
import com.liferay.portal.kernel.struts.LastPath;
import com.liferay.portal.kernel.util.WebKeys;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Component;

/**
 * @author Vallepu Govardhan
 */
@Component(
	immediate = true,
	property = {
		"jakarta.portlet.name=" + InsureXPostLoginActionPortletKeys.INSUREXPOSTLOGINACTION,
		"key=login.events.post"
	},
	service = LifecycleAction.class
)
public class PostLogin implements LifecycleAction {

	@Override
	public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException {
		try {
			HttpServletRequest request = lifecycleEvent.getRequest();
			
			// 1. Fetch the authenticated user entity from the request thread context
			User user = (User) request.getAttribute(WebKeys.USER);
			
			if (user != null) {
				_log.info("InsureX Post-Login triggered for user: " + user.getScreenName());
				
				// 2. Perform validation checking for explicit InsureX Site Admin status
				boolean isAdmin = checkUserIsAdmin(user);
				
				String targetDashboardPath;
				
				if (isAdmin) {
					// Route users matching your specific Admin site role row matrix here
					targetDashboardPath = "/group/insurex/admindashboard";
					_log.info("Redirecting Administrator to: " + targetDashboardPath);
				} else {
					// Fallback path routes Customers and other role types to standard layout node
					targetDashboardPath = "/group/insurex/dashboard";
					_log.info("Redirecting Standard User to: " + targetDashboardPath);
				}
				
				// 3. Wrap the calculated path inside a LastPath wrapper to avoid ClassCastException crashes
				LastPath lastPath = new LastPath("", targetDashboardPath);
				
				// 4. Bind the redirect instruction into both context states to complete intercept routing
				request.setAttribute(WebKeys.LAST_PATH, lastPath);
				
				HttpSession session = request.getSession();
				if (session != null) {
					session.setAttribute(WebKeys.LAST_PATH, lastPath);
				}
			}
		} catch (Exception e) {
			_log.error("Error redirecting user post-login: " + e.getMessage(), e);
			throw new ActionException(e);
		}
	}

	/**
	 * Validates if the user explicitly holds the 'Admin' Site Role within the /insurex site container.
	 */
	private boolean checkUserIsAdmin(User user) {
		boolean result = false;
		try {
			String targetRoleName = "Admin"; // Matches the exact Site Role row title from your panel layout
			String siteFriendlyURL = "/insurex"; 
			
			// 1. Fetch your InsureX Site Group object context matching target paths
			Group insurexSite = GroupLocalServiceUtil.getFriendlyURLGroup(
				user.getCompanyId(), 
				siteFriendlyURL
			);
			
			if (insurexSite != null) {
				// 2. Fetch the base role template record from the portal global layout
				Role adminSiteRole = RoleLocalServiceUtil.getRole(user.getCompanyId(), targetRoleName);
				
				if (adminSiteRole != null) {
					// 3. Directly target the correct relational mapping table context for Site Roles
					result = UserGroupRoleLocalServiceUtil.hasUserGroupRole(
						user.getUserId(), 
						insurexSite.getGroupId(), 
						adminSiteRole.getRoleId()
					);
				}
			}
			
			// 4. Superuser Backup: Check if they are a global Omniadmin system account
			if (!result) {
				result = com.liferay.portal.kernel.security.permission.PermissionCheckerFactoryUtil.create(user).isOmniadmin();
			}
			
		} catch (Exception e) {
			_log.error("Failed to safely evaluate InsureX Site Admin Role: " + e.getMessage());
			result = false;
		}
		System.out.println("@@@@@@@@@-->Is InsureX Site Admin?     " + result);
		return result;
	}

	private static final Log _log = LogFactoryUtil.getLog(PostLogin.class);
}