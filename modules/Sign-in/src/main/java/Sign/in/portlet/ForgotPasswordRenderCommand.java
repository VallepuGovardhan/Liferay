package Sign.in.portlet;

import Sign.in.constants.SignInPortletKeys;

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCRenderCommand;
import org.osgi.service.component.annotations.Component;

import jakarta.portlet.PortletException;
import jakarta.portlet.RenderRequest;
import jakarta.portlet.RenderResponse;

@Component(
    property = {
        "jakarta.portlet.name=" + SignInPortletKeys.SIGNIN,
        "mvc.command.name=/forgotpassword.jsp" // Matches the value passed in your render URLs mvcPath
    },
    service = MVCRenderCommand.class
)
public class ForgotPasswordRenderCommand implements MVCRenderCommand {

    @Override
    public String render(RenderRequest renderRequest, RenderResponse renderResponse) throws PortletException {
        
        System.out.println("#######Forgot password  Page Render Request Raised");
        
        // Return the path to the register.jsp file located in your resources directory
        return "/forgotpassword.jsp";
    }
}