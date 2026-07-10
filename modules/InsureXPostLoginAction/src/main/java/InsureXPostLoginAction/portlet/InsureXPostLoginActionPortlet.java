package InsureXPostLoginAction.portlet;

import InsureXPostLoginAction.constants.InsureXPostLoginActionPortletKeys;

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;

import jakarta.portlet.Portlet;

import org.osgi.service.component.annotations.Component;

/**
 * @author 2505376
 */
@Component(
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.instanceable=true",
		"jakarta.portlet.display-name=InsureXPostLoginAction",
		"jakarta.portlet.init-param.template-path=/",
		"jakarta.portlet.init-param.view-template=/view.jsp",
		"jakarta.portlet.name=" + InsureXPostLoginActionPortletKeys.INSUREXPOSTLOGINACTION,
		"jakarta.portlet.resource-bundle=content.Language",
		"jakarta.portlet.security-role-ref=power-user,user",
		"jakarta.portlet.version=3.0"
	},
	service = Portlet.class
)
public class InsureXPostLoginActionPortlet extends MVCPortlet {
}