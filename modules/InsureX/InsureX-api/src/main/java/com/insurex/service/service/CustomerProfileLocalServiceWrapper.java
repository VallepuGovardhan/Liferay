/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link CustomerProfileLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfileLocalService
 * @generated
 */
public class CustomerProfileLocalServiceWrapper
	implements CustomerProfileLocalService,
			   ServiceWrapper<CustomerProfileLocalService> {

	public CustomerProfileLocalServiceWrapper() {
		this(null);
	}

	public CustomerProfileLocalServiceWrapper(
		CustomerProfileLocalService customerProfileLocalService) {

		_customerProfileLocalService = customerProfileLocalService;
	}

	/**
	 * Adds the customer profile to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomerProfileLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param customerProfile the customer profile
	 * @return the customer profile that was added
	 */
	@Override
	public com.insurex.service.model.CustomerProfile addCustomerProfile(
		com.insurex.service.model.CustomerProfile customerProfile) {

		return _customerProfileLocalService.addCustomerProfile(customerProfile);
	}

	/**
	 * Creates a new customer profile with the primary key. Does not add the customer profile to the database.
	 *
	 * @param profileId the primary key for the new customer profile
	 * @return the new customer profile
	 */
	@Override
	public com.insurex.service.model.CustomerProfile createCustomerProfile(
		long profileId) {

		return _customerProfileLocalService.createCustomerProfile(profileId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customerProfileLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the customer profile from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomerProfileLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param customerProfile the customer profile
	 * @return the customer profile that was removed
	 */
	@Override
	public com.insurex.service.model.CustomerProfile deleteCustomerProfile(
		com.insurex.service.model.CustomerProfile customerProfile) {

		return _customerProfileLocalService.deleteCustomerProfile(
			customerProfile);
	}

	/**
	 * Deletes the customer profile with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomerProfileLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile that was removed
	 * @throws PortalException if a customer profile with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.CustomerProfile deleteCustomerProfile(
			long profileId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customerProfileLocalService.deleteCustomerProfile(profileId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customerProfileLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _customerProfileLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _customerProfileLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _customerProfileLocalService.dynamicQuery();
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

		return _customerProfileLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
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

		return _customerProfileLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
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

		return _customerProfileLocalService.dynamicQuery(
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

		return _customerProfileLocalService.dynamicQueryCount(dynamicQuery);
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

		return _customerProfileLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.insurex.service.model.CustomerProfile fetchCustomerProfile(
		long profileId) {

		return _customerProfileLocalService.fetchCustomerProfile(profileId);
	}

	/**
	 * Returns the customer profile with the matching UUID and company.
	 *
	 * @param uuid the customer profile's UUID
	 * @param companyId the primary key of the company
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	@Override
	public com.insurex.service.model.CustomerProfile
		fetchCustomerProfileByUuidAndCompanyId(String uuid, long companyId) {

		return _customerProfileLocalService.
			fetchCustomerProfileByUuidAndCompanyId(uuid, companyId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _customerProfileLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the customer profile with the primary key.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile
	 * @throws PortalException if a customer profile with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.CustomerProfile getCustomerProfile(
			long profileId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customerProfileLocalService.getCustomerProfile(profileId);
	}

	/**
	 * Returns the customer profile with the matching UUID and company.
	 *
	 * @param uuid the customer profile's UUID
	 * @param companyId the primary key of the company
	 * @return the matching customer profile
	 * @throws PortalException if a matching customer profile could not be found
	 */
	@Override
	public com.insurex.service.model.CustomerProfile
			getCustomerProfileByUuidAndCompanyId(String uuid, long companyId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customerProfileLocalService.
			getCustomerProfileByUuidAndCompanyId(uuid, companyId);
	}

	/**
	 * Returns a range of all the customer profiles.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of customer profiles
	 */
	@Override
	public java.util.List<com.insurex.service.model.CustomerProfile>
		getCustomerProfiles(int start, int end) {

		return _customerProfileLocalService.getCustomerProfiles(start, end);
	}

	/**
	 * Returns the number of customer profiles.
	 *
	 * @return the number of customer profiles
	 */
	@Override
	public int getCustomerProfilesCount() {
		return _customerProfileLocalService.getCustomerProfilesCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _customerProfileLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _customerProfileLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _customerProfileLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the customer profile in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CustomerProfileLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param customerProfile the customer profile
	 * @return the customer profile that was updated
	 */
	@Override
	public com.insurex.service.model.CustomerProfile updateCustomerProfile(
		com.insurex.service.model.CustomerProfile customerProfile) {

		return _customerProfileLocalService.updateCustomerProfile(
			customerProfile);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _customerProfileLocalService.getBasePersistence();
	}

	@Override
	public CustomerProfileLocalService getWrappedService() {
		return _customerProfileLocalService;
	}

	@Override
	public void setWrappedService(
		CustomerProfileLocalService customerProfileLocalService) {

		_customerProfileLocalService = customerProfileLocalService;
	}

	private CustomerProfileLocalService _customerProfileLocalService;

}
// LIFERAY-SERVICE-BUILDER-HASH:1234665855