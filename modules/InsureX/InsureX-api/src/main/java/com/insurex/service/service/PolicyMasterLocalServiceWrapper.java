/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link PolicyMasterLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMasterLocalService
 * @generated
 */
public class PolicyMasterLocalServiceWrapper
	implements PolicyMasterLocalService,
			   ServiceWrapper<PolicyMasterLocalService> {

	public PolicyMasterLocalServiceWrapper() {
		this(null);
	}

	public PolicyMasterLocalServiceWrapper(
		PolicyMasterLocalService policyMasterLocalService) {

		_policyMasterLocalService = policyMasterLocalService;
	}

	/**
	 * Adds the policy master to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PolicyMasterLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param policyMaster the policy master
	 * @return the policy master that was added
	 */
	@Override
	public com.insurex.service.model.PolicyMaster addPolicyMaster(
		com.insurex.service.model.PolicyMaster policyMaster) {

		return _policyMasterLocalService.addPolicyMaster(policyMaster);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _policyMasterLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Creates a new policy master with the primary key. Does not add the policy master to the database.
	 *
	 * @param policyMasterId the primary key for the new policy master
	 * @return the new policy master
	 */
	@Override
	public com.insurex.service.model.PolicyMaster createPolicyMaster(
		long policyMasterId) {

		return _policyMasterLocalService.createPolicyMaster(policyMasterId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _policyMasterLocalService.deletePersistedModel(persistedModel);
	}

	/**
	 * Deletes the policy master with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PolicyMasterLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master that was removed
	 * @throws PortalException if a policy master with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.PolicyMaster deletePolicyMaster(
			long policyMasterId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _policyMasterLocalService.deletePolicyMaster(policyMasterId);
	}

	/**
	 * Deletes the policy master from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PolicyMasterLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param policyMaster the policy master
	 * @return the policy master that was removed
	 */
	@Override
	public com.insurex.service.model.PolicyMaster deletePolicyMaster(
		com.insurex.service.model.PolicyMaster policyMaster) {

		return _policyMasterLocalService.deletePolicyMaster(policyMaster);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _policyMasterLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _policyMasterLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _policyMasterLocalService.dynamicQuery();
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

		return _policyMasterLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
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

		return _policyMasterLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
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

		return _policyMasterLocalService.dynamicQuery(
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

		return _policyMasterLocalService.dynamicQueryCount(dynamicQuery);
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

		return _policyMasterLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.insurex.service.model.PolicyMaster fetchPolicyMaster(
		long policyMasterId) {

		return _policyMasterLocalService.fetchPolicyMaster(policyMasterId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _policyMasterLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _policyMasterLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _policyMasterLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _policyMasterLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the policy master with the primary key.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master
	 * @throws PortalException if a policy master with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.PolicyMaster getPolicyMaster(
			long policyMasterId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _policyMasterLocalService.getPolicyMaster(policyMasterId);
	}

	/**
	 * Returns a range of all the policy masters.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of policy masters
	 */
	@Override
	public java.util.List<com.insurex.service.model.PolicyMaster>
		getPolicyMasters(int start, int end) {

		return _policyMasterLocalService.getPolicyMasters(start, end);
	}

	/**
	 * Returns the number of policy masters.
	 *
	 * @return the number of policy masters
	 */
	@Override
	public int getPolicyMastersCount() {
		return _policyMasterLocalService.getPolicyMastersCount();
	}

	/**
	 * Updates the policy master in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PolicyMasterLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param policyMaster the policy master
	 * @return the policy master that was updated
	 */
	@Override
	public com.insurex.service.model.PolicyMaster updatePolicyMaster(
		com.insurex.service.model.PolicyMaster policyMaster) {

		return _policyMasterLocalService.updatePolicyMaster(policyMaster);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _policyMasterLocalService.getBasePersistence();
	}

	@Override
	public PolicyMasterLocalService getWrappedService() {
		return _policyMasterLocalService;
	}

	@Override
	public void setWrappedService(
		PolicyMasterLocalService policyMasterLocalService) {

		_policyMasterLocalService = policyMasterLocalService;
	}

	private PolicyMasterLocalService _policyMasterLocalService;

}
// LIFERAY-SERVICE-BUILDER-HASH:-404222509