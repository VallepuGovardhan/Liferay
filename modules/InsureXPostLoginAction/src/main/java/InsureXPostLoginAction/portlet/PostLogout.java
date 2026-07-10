package InsureXPostLoginAction.portlet;

import InsureXPostLoginAction.constants.InsureXPostLoginActionPortletKeys;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import jakarta.servlet.http.HttpServletResponse;

import org.osgi.service.component.annotations.Component;

/**
 * @author Vallepu Govardhan
 */
@Component(
	immediate = true,
	property = {
		"jakarta.portlet.name=" + InsureXPostLoginActionPortletKeys.INSUREXPOSTLOGINACTION,
		"key=logout.events.post" // Hooks into the Post-Logout lifecycle hook
	},
	service = LifecycleAction.class
)
public class PostLogout implements LifecycleAction {

	@Override
	public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException {
		try {
			// 1. Get the HTTP response object directly from the lifecycle event
			HttpServletResponse response = lifecycleEvent.getResponse();
			
			if (response != null) {
				// 2. Define your public home page landing route layout
				String publicHomePath = "/web/insurex/";
				
				_log.info("InsureX Post-Logout event caught. Intercepting and forcing redirect to: " + publicHomePath);
				
				// 3. Immediately send a direct browser redirect to override default Liferay behaviors
				response.sendRedirect(publicHomePath);
			} else {
				_log.warn("HttpServletResponse was null during post-logout event processing.");
			}
			
		} catch (Exception e) {
			_log.error("Error redirecting user post-logout: " + e.getMessage(), e);
			throw new ActionException(e);
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(PostLogout.class);
}