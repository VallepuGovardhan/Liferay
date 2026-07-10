<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>

<portlet:defineObjects />

<%-- Link the external CSS file --%>
<link rel="stylesheet" type="text/css" href="${request.contextPath}/css/login-style.css" />

<%-- Define Portlet URLs --%>
<portlet:actionURL name="/password/update" var="forgotPasswordActionURL" />
<portlet:renderURL var="loginPageURL">
    <portlet:param name="mvcPath" value="/view.jsp" />
</portlet:renderURL>

<div class="login-page-wrapper">
    <div class="login-blur-backdrop"></div>

    <div class="login-container">
        <div class="login-card">
            <h2 class="login-title">Reset Password</h2>
            
            <aui:form action="${forgotPasswordActionURL}" method="post" name="forgotPasswordForm">
                
                <%-- Email Verification Input --%>
                <aui:input 
                    name="emailAddress" 
                    label="Registered Email Address" 
                    type="text" 
                    placeholder="Enter your registered email"
                    required="true">
                    <aui:validator name="email" />
                </aui:input>

                <%-- New Password Input --%>
                <aui:input 
                    name="newPassword" 
                    label="New Password" 
                    type="password" 
                    placeholder="Enter new password"
                    required="true" />

                <%-- Confirm New Password Input --%>
                <aui:input 
                    name="confirmNewPassword" 
                    label="Confirm New Password" 
                    type="password" 
                    placeholder="Repeat new password"
                    required="true">
                    <aui:validator name="equalTo" errorMessage="Passwords do not match.">
                        '#<portlet:namespace />newPassword'
                    </aui:validator>
                </aui:input>

                <%-- Submit Action Button --%>
                <div class="button-group">
                    <aui:button type="submit" value="Update Password" cssClass="btn-primary btn-block" />
                </div>
                
                <%-- Navigation Link back to Login Screen --%>
                <div class="form-links">
                    <aui:button type="link" href="${loginPageURL}" value="Back to Sign In" cssClass="link-btn" />
                </div>

            </aui:form>
        </div>
    </div>
</div>