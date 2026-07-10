<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>

<portlet:defineObjects />

<%-- Link the external CSS file using Liferay's context path --%>
<link rel="stylesheet" type="text/css" href="${request.contextPath}/css/login-style.css" />

<%-- Define Portlet URLs --%>
<portlet:actionURL name="/register/submit" var="registerActionURL" />
<portlet:renderURL var="loginPageURL">
    <portlet:param name="mvcPath" value="/view.jsp" />
</portlet:renderURL>

<div class="login-page-wrapper">
    <div class="login-blur-backdrop"></div>

    <div class="login-container">
        <div class="login-card registration-card">
            <h2 class="login-title">Create Account</h2>
            
            <aui:form action="${registerActionURL}" method="post" name="registerForm">
                
                <div class="row">
                    <div class="col-md-6">
                        <aui:input 
                            name="firstName" 
                            label="First Name" 
                            type="text" 
                            placeholder="John"
                            required="true" />
                    </div>
                    <div class="col-md-6">
                        <aui:input 
                            name="lastName" 
                            label="Last Name" 
                            type="text" 
                            placeholder="Doe"
                            required="true" />
                    </div>
                </div>

                <aui:input 
                    name="emailAddress" 
                    label="Email Address" 
                    type="text" 
                    placeholder="johndoe@example.com"
                    required="true">
                    <aui:validator name="email" />
                </aui:input>

                <aui:input 
                    name="contactNumber" 
                    label="Contact Number" 
                    type="text" 
                    placeholder="Enter your mobile number"
                    required="true">
                    <aui:validator name="digits" />
                </aui:input>

                <div class="row">
                    <div class="col-md-6">
                        <aui:input 
                            name="password" 
                            label="Password" 
                            type="password" 
                            placeholder="Create password"
                            required="true" />
                    </div>
                    <div class="col-md-6">
                        <aui:input 
                            name="confirmPassword" 
                            label="Confirm Password" 
                            type="password" 
                            placeholder="Repeat password"
                            required="true">
                            <aui:validator name="equalTo" errorMessage="Passwords do not match.">
                                '#<portlet:namespace />password'
                            </aui:validator>
                        </aui:input>
                    </div>
                </div>

                <div class="button-group">
                    <aui:button type="submit" value="Register" cssClass="btn-primary btn-block" />
                </div>
                
                <div class="form-links">
                    <span class="text-muted">Already have an account?</span>
                    <aui:button type="link" href="${loginPageURL}" value="Sign In" cssClass="link-btn" />
                </div>

            </aui:form>
        </div>
    </div>
</div>
<liferay-ui:error key="regError" message="${regError}" />
<liferay-ui:success key="regSuccess" message="${regSuccess}" />