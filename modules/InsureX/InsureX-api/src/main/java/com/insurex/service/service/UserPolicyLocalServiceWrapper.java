/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link UserPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserPolicyLocalService
 * @generated
 */
public class UserPolicyLocalServiceWrapper
	implements ServiceWrapper<UserPolicyLocalService>, UserPolicyLocalService {

	public UserPolicyLocalServiceWrapper() {
		this(null);
	}

	public UserPolicyLocalServiceWrapper(
		UserPolicyLocalService userPolicyLocalService) {

		_userPolicyLocalService = userPolicyLocalService;
	}

	/**
	 * Adds the user policy to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect UserPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param userPolicy the user policy
	 * @return the user policy that was added
	 */
	@Override
	public com.insurex.service.model.UserPolicy addUserPolicy(
		com.insurex.service.model.UserPolicy userPolicy) {

		return _userPolicyLocalService.addUserPolicy(userPolicy);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _userPolicyLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Creates a new user policy with the primary key. Does not add the user policy to the database.
	 *
	 * @param userPolicyId the primary key for the new user policy
	 * @return the new user policy
	 */
	@Override
	public com.insurex.service.model.UserPolicy createUserPolicy(
		long userPolicyId) {

		return _userPolicyLocalService.createUserPolicy(userPolicyId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _userPolicyLocalService.deletePersistedModel(persistedModel);
	}

	/**
	 * Deletes the user policy with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect UserPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy that was removed
	 * @throws PortalException if a user policy with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.UserPolicy deleteUserPolicy(
			long userPolicyId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _userPolicyLocalService.deleteUserPolicy(userPolicyId);
	}

	/**
	 * Deletes the user policy from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect UserPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param userPolicy the user policy
	 * @return the user policy that was removed
	 */
	@Override
	public com.insurex.service.model.UserPolicy deleteUserPolicy(
		com.insurex.service.model.UserPolicy userPolicy) {

		return _userPolicyLocalService.deleteUserPolicy(userPolicy);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _userPolicyLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _userPolicyLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _userPolicyLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _userPolicyLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _userPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _userPolicyLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _userPolicyLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _userPolicyLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.insurex.service.model.UserPolicy fetchUserPolicy(
		long userPolicyId) {

		return _userPolicyLocalService.fetchUserPolicy(userPolicyId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _userPolicyLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _userPolicyLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _userPolicyLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _userPolicyLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns a range of all the user policies.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of user policies
	 */
	@Override
	public java.util.List<com.insurex.service.model.UserPolicy> getUserPolicies(
		int start, int end) {

		return _userPolicyLocalService.getUserPolicies(start, end);
	}

	/**
	 * Returns the number of user policies.
	 *
	 * @return the number of user policies
	 */
	@Override
	public int getUserPoliciesCount() {
		return _userPolicyLocalService.getUserPoliciesCount();
	}

	/**
	 * Returns the user policy with the primary key.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy
	 * @throws PortalException if a user policy with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.UserPolicy getUserPolicy(long userPolicyId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _userPolicyLocalService.getUserPolicy(userPolicyId);
	}

	/**
	 * Updates the user policy in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect UserPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param userPolicy the user policy
	 * @return the user policy that was updated
	 */
	@Override
	public com.insurex.service.model.UserPolicy updateUserPolicy(
		com.insurex.service.model.UserPolicy userPolicy) {

		return _userPolicyLocalService.updateUserPolicy(userPolicy);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _userPolicyLocalService.getBasePersistence();
	}

	@Override
	public UserPolicyLocalService getWrappedService() {
		return _userPolicyLocalService;
	}

	@Override
	public void setWrappedService(
		UserPolicyLocalService userPolicyLocalService) {

		_userPolicyLocalService = userPolicyLocalService;
	}

	private UserPolicyLocalService _userPolicyLocalService;

}
// LIFERAY-SERVICE-BUILDER-HASH:2126707249