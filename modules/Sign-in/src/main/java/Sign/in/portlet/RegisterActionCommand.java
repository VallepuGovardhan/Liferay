package Sign.in.portlet;

import Sign.in.constants.SignInPortletKeys;

import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;

import org.osgi.service.component.annotations.Component;

import jakarta.portlet.ActionRequest;
import jakarta.portlet.ActionResponse;

@Component(
    property = {
        "jakarta.portlet.name=" + SignInPortletKeys.SIGNIN,
        "mvc.command.name=/register/submit"
    },
    service = MVCActionCommand.class
)
public class RegisterActionCommand extends BaseMVCActionCommand {

    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {
        
        System.out.println("####### Register Request Raised");

        String firstName = ParamUtil.getString(actionRequest, "firstName");
        String lastName = ParamUtil.getString(actionRequest, "lastName");
        String emailAddress = ParamUtil.getString(actionRequest, "emailAddress");
        String contactNumber = ParamUtil.getString(actionRequest, "contactNumber"); 
        String password = ParamUtil.getString(actionRequest, "password");
        String confirmPassword = ParamUtil.getString(actionRequest, "confirmPassword");

        if (!password.equals(confirmPassword)) {
            System.err.println("Registration Cancelled: Passwords do not match.");
            actionRequest.setAttribute("regError", "Passwords do not match.");
            actionResponse.setRenderParameter("mvcPath", "/register.jsp");
            return;
        }

        ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);
        long companyId = themeDisplay.getCompanyId();
        long creatorUserId = themeDisplay.getUserId(); 

        // Generate ServiceContext and bind critical authentication flags
        ServiceContext serviceContext = ServiceContextFactory.getInstance(User.class.getName(), actionRequest);
        
        // Tells Liferay the user does NOT need to change their password on first login
        serviceContext.setAttribute("passwordReset", Boolean.FALSE);
        
        // Marks the email address verified to unlock immediate programmatic sign-in pipeline access
        serviceContext.setAttribute("emailAddressVerified", Boolean.TRUE);

        try {
            // Create user using your runtime environment's exact expected parameter architecture signature
            User newUser = UserLocalServiceUtil.addUser(
                creatorUserId,              // 1. long creatorUserId
                companyId,                  // 2. long companyId
                false,                      // 3. boolean autoPassword
                password,                   // 4. String passwordValue1
                password,                   // 5. String passwordValue2
                false,                      // 6. boolean autoScreenName
                emailAddress.split("@")[0], // 7. String screenName
                emailAddress,               // 8. String emailAddress
                themeDisplay.getLocale(),   // 9. Locale locale
                firstName,                  // 10. String firstName
                "",                         // 11. String middleName
                lastName,                   // 12. String lastName
                0L,                         // 13. long prefixId
                0L,                         // 14. long suffixId
                true,                       // 15. boolean male
                1,                          // 16. int birthdayMonth
                1,                          // 17. int birthdayDay
                1990,                       // 18. int birthdayYear
                "",                         // 19. String jobTitle
                1,                          // 20. int type (1 = UserConstants.TYPE_REGULAR)
                new long[0],                // 21. long[] groupIds
                new long[0],                // OrganizationIds
                new long[0],                // Regular RoleIds
                new long[0],                // UserGroupIds
                false,                      // sendEmail
                serviceContext              // 26. ServiceContext
            );

            System.out.println("User profile generated cleanly inside core database pipeline: " + newUser.getUserId());

            // Assign 'customer' Site Role
            try {
                Role customerRole = RoleLocalServiceUtil.getRole(companyId, "customer");
                UserLocalServiceUtil.addRoleUsers(customerRole.getRoleId(), new long[] { newUser.getUserId() });
                System.out.println("Assigned 'customer' site role to: " + emailAddress);
            } catch (Exception re) {
                System.err.println("Warning: 'customer' role sync bypassed. Ensure it exists under Site Roles. " + re.getMessage());
            }

            actionRequest.setAttribute("regSuccess", "Account created successfully! Please sign in.");
            actionResponse.setRenderParameter("mvcPath", "/view.jsp");

        } catch (Exception e) {
            System.err.println("Registration failed during database execution block: " + e.getMessage());
            actionRequest.setAttribute("regError", "Registration failed: " + e.getLocalizedMessage());
            actionResponse.setRenderParameter("mvcPath", "/register.jsp");
        }
    }
}