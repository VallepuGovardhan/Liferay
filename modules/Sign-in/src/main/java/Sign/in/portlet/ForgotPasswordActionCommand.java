package Sign.in.portlet;



import Sign.in.constants.SignInPortletKeys;

import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.util.ParamUtil;

import org.osgi.service.component.annotations.Component;

import jakarta.portlet.ActionRequest;
import jakarta.portlet.ActionResponse;

@Component(
    property = {
        "jakarta.portlet.name=" + SignInPortletKeys.SIGNIN,
        "mvc.command.name=/password/update" // Matches actionURL name inside forgotpassword.jsp
    },
    service = MVCActionCommand.class
)
public class ForgotPasswordActionCommand extends BaseMVCActionCommand {

    @SuppressWarnings("deprecation")
	@Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {
        
        System.out.println("####### Forgot Password Update Request Raised");
        
        // Extract configuration keys cleanly with Liferay ParamUtil handles namespacing
//        String emailAddress = ParamUtil.getString(actionRequest, "emailAddress");
//        String newPassword = ParamUtil.getString(actionRequest, "newPassword");
//        String confirmNewPassword = ParamUtil.getString(actionRequest, "confirmNewPassword");
//
//        System.out.println("Attempting password modification profile override for email: " + emailAddress);
//
//        if (!newPassword.equals(confirmNewPassword)) {
//            System.out.println("Processing Aborted: Confirmed password entry mismatch.");
//            return;
//        }

        // TODO: Call your service logic or UserLocalServiceUtil to verify user details and update credentials
        // e.g., _userLocalService.updatePassword(emailAddress, newPassword);
        
        // Optional redirect tracking back to homepage upon complete processing sequence
         actionResponse.setRenderParameter("mvcPath", "/view.jsp");
    }
}