<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<%@ page import="com.liferay.portal.kernel.service.RoleLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.theme.ThemeDisplay" %>
<%@ page import="com.liferay.portal.kernel.util.WebKeys" %>

<portlet:defineObjects />

<%
    // Fetch user context parameters dynamically
    ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
    long userId = themeDisplay.getUserId();
    long groupId = themeDisplay.getScopeGroupId();

    // Check permissions rules
    boolean isAdmin = RoleLocalServiceUtil.hasUserRole(userId, groupId, "site-administrator", true);
    boolean isCustomer = RoleLocalServiceUtil.hasUserRole(userId, groupId, "customer", true);
%>

<div class="dashboard-layout-container">
    
    <aside class="dashboard-sidebar">
        <div class="sidebar-brand">
            <h4>InsureX Panel</h4>
        </div>
        
        <nav class="sidebar-menu">
            <% if (isAdmin) { %>
                <span class="menu-category">Admin Management</span>
                <a href="${request.contextPath}/web/insurex/admin-users" class="menu-item">
                    <i class="icon-user"></i> All Users
                </a>
                <a href="${request.contextPath}/web/insurex/admin-policies" class="menu-item">
                    <i class="icon-list"></i> All Policies
                </a>
                <a href="${request.contextPath}/web/insurex/create-policy" class="menu-item">
                    <i class="icon-plus"></i> Create Policy
                </a>
                <a href="${request.contextPath}/web/insurex/analytics" class="menu-item">
                    <i class="icon-graph"></i> Performance Graphs
                </a>
            <% } else if (isCustomer) { %>
                <span class="menu-category">Customer Workspace</span>
                <a href="${request.contextPath}/web/insurex/my-policies" class="menu-item">
                    <i class="icon-shield"></i> All Policies
                </a>
                <a href="${request.contextPath}/web/insurex/my-claims" class="menu-item">
                    <i class="icon-doc"></i> Claims Management
                </a>
                <a href="${request.contextPath}/web/insurex/payments" class="menu-item">
                    <i class="icon-credit-card"></i> Premium Payments
                </a>
                <a href="${request.contextPath}/web/insurex/support" class="menu-item">
                    <i class="icon-question"></i> Help & Support
                </a>
            <% } %>
        </nav>
    </aside>

    <main class="dashboard-main-content">
        <div class="workspace-card">
            <h3>Welcome to your workspace dashboard</h3>
            <p>Select an option from the left sidebar control panel to manage your profile portfolio.</p>
        </div>
    </main>
</div>