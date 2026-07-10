<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>

<portlet:defineObjects />

<%-- Link your external CSS file --%>
<link rel="stylesheet" type="text/css" href="${request.contextPath}/css/login-style.css" />

<%-- Define Portlet URLs for Actions/Navigation --%>
<portlet:actionURL name="/login/submit" var="loginActionURL" />

<%-- CORRECT METHOD: Pass the mvc.command.name inside a portlet:param tag --%>
<portlet:renderURL var="createAccountURL">
    <portlet:param name="mvcPath" value="/register.jsp" />
</portlet:renderURL>

<portlet:renderURL var="forgotPasswordURL">
    <portlet:param name="mvcPath" value="/forgotpassword.jsp" />
</portlet:renderURL>
    
<div class="login-page-wrapper">
    <div class="login-blur-backdrop"></div>

    <div class="login-container">
        <div class="login-card">
            <h2 class="login-title">Welcome Back</h2>
            
            <aui:form action="${loginActionURL}" method="post" name="loginForm">
                
                <%-- Email Input --%>
                <aui:input 
                    name="emailAddress" 
                    label="Email Address" 
                    type="text" 
                    placeholder="Enter your email"
                    required="true">
                    <aui:validator name="email" />
                </aui:input>

                <%-- Password Input --%>
                <aui:input 
                    name="password" 
                    label="Password" 
                    type="password" 
                    placeholder="Enter your password"
                    required="true" />

                <%-- Form Action Buttons --%>
                <div class="button-group">
                    <aui:button type="submit" value="Login" cssClass="btn-primary btn-block" />
                </div>
                
                <div class="form-links">
                    <%-- FIXED: Linked to the matching fixed variables --%>
                    <aui:button type="link" href="${forgotPasswordURL}" value="Forgot Password?" cssClass="link-btn" />
                    <span class="separator">|</span>
                    <aui:button type="link" href="${createAccountURL}" value="Create New Account" cssClass="link-btn" />
                </div>

            </aui:form>
        </div>
    </div>
</div>