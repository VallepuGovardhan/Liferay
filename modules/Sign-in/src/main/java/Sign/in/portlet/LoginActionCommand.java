package Sign.in.portlet;

import Sign.in.constants.SignInPortletKeys;

import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.struts.LastPath;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.kernel.exception.NoSuchUserException;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;

import org.osgi.service.component.annotations.Component;

import jakarta.portlet.ActionRequest;
import jakarta.portlet.ActionResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Component(
    property = {
        "jakarta.portlet.name=" + SignInPortletKeys.SIGNIN,
        "mvc.command.name=/login/submit"
    },
    service = MVCActionCommand.class
)
public class LoginActionCommand extends BaseMVCActionCommand {

    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {
        
        System.out.println("####### Custom Private JSP Login Processing Started");

        String email = ParamUtil.getString(actionRequest, "emailAddress");
        String password = ParamUtil.getString(actionRequest, "password");

        HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(actionRequest);
        HttpServletRequest originalRequest = PortalUtil.getOriginalServletRequest(httpRequest);
        
        ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);
        long companyId = themeDisplay.getCompanyId();

        try {
            User user = null;
            try {
                user = UserLocalServiceUtil.getUserByEmailAddress(companyId, email);
            } catch (NoSuchUserException e) {
                throw new SecurityException("User account does not exist inside the database.");
            }
            
            long userId = user.getUserId();

            // 1. Set the thread local security principal context officially 
            // This authorizes the underlying container connection thread state
            PrincipalThreadLocal.setName(userId);

            // 2. Establish backup core HTTP container session keys 
            HttpSession session = originalRequest.getSession(true);
            session.setAttribute("j_username", String.valueOf(userId));
            session.setAttribute("j_password", password);
            session.setAttribute(WebKeys.USER_ID, userId);
            session.setAttribute(WebKeys.USER, user);

            System.out.println("--- Core Security Login Established for User ID: " + userId + " (" + user.getFullName() + ")");

            // 3. Define target private workspace path mapping destination URL string
            String targetDashboardPath = "/group/insurex/dashboard";
            
            session.setAttribute(WebKeys.LAST_PATH, new LastPath("", targetDashboardPath));
            actionResponse.sendRedirect(targetDashboardPath);

        } catch (Exception e) {
            System.err.println("Private Auth Processing Interrupted: " + e.getMessage());
            actionRequest.setAttribute("loginError", "Authentication failed: " + e.getMessage());
            actionResponse.setRenderParameter("mvcPath", "/view.jsp");
        }
    }
}