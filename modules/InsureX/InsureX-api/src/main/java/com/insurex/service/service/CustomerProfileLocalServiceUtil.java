/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.insurex.service.model.CustomerProfile;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.module.service.Snapshot;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for CustomerProfile. This utility wraps
 * <code>com.insurex.service.service.impl.CustomerProfileLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfileLocalService
 * @generated
 */
public class CustomerProfileLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.insurex.service.service.impl.CustomerProfileLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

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
	public static CustomerProfile addCustomerProfile(
		CustomerProfile customerProfile) {

		return getService().addCustomerProfile(customerProfile);
	}

	/**
	 * Creates a new customer profile with the primary key. Does not add the customer profile to the database.
	 *
	 * @param profileId the primary key for the new customer profile
	 * @return the new customer profile
	 */
	public static CustomerProfile createCustomerProfile(long profileId) {
		return getService().createCustomerProfile(profileId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel createPersistedModel(
			Serializable primaryKeyObj)
		throws PortalException {

		return getService().createPersistedModel(primaryKeyObj);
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
	public static CustomerProfile deleteCustomerProfile(
		CustomerProfile customerProfile) {

		return getService().deleteCustomerProfile(customerProfile);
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
	public static CustomerProfile deleteCustomerProfile(long profileId)
		throws PortalException {

		return getService().deleteCustomerProfile(profileId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel deletePersistedModel(
			PersistedModel persistedModel)
		throws PortalException {

		return getService().deletePersistedModel(persistedModel);
	}

	public static <T> T dslQuery(DSLQuery dslQuery) {
		return getService().dslQuery(dslQuery);
	}

	public static int dslQueryCount(DSLQuery dslQuery) {
		return getService().dslQueryCount(dslQuery);
	}

	public static DynamicQuery dynamicQuery() {
		return getService().dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery) {
		return getService().dynamicQuery(dynamicQuery);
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
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getService().dynamicQuery(dynamicQuery, start, end);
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
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<T> orderByComparator) {

		return getService().dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(DynamicQuery dynamicQuery) {
		return getService().dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(
		DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return getService().dynamicQueryCount(dynamicQuery, projection);
	}

	public static CustomerProfile fetchCustomerProfile(long profileId) {
		return getService().fetchCustomerProfile(profileId);
	}

	/**
	 * Returns the customer profile with the matching UUID and company.
	 *
	 * @param uuid the customer profile's UUID
	 * @param companyId the primary key of the company
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public static CustomerProfile fetchCustomerProfileByUuidAndCompanyId(
		String uuid, long companyId) {

		return getService().fetchCustomerProfileByUuidAndCompanyId(
			uuid, companyId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	/**
	 * Returns the customer profile with the primary key.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile
	 * @throws PortalException if a customer profile with the primary key could not be found
	 */
	public static CustomerProfile getCustomerProfile(long profileId)
		throws PortalException {

		return getService().getCustomerProfile(profileId);
	}

	/**
	 * Returns the customer profile with the matching UUID and company.
	 *
	 * @param uuid the customer profile's UUID
	 * @param companyId the primary key of the company
	 * @return the matching customer profile
	 * @throws PortalException if a matching customer profile could not be found
	 */
	public static CustomerProfile getCustomerProfileByUuidAndCompanyId(
			String uuid, long companyId)
		throws PortalException {

		return getService().getCustomerProfileByUuidAndCompanyId(
			uuid, companyId);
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
	public static List<CustomerProfile> getCustomerProfiles(
		int start, int end) {

		return getService().getCustomerProfiles(start, end);
	}

	/**
	 * Returns the number of customer profiles.
	 *
	 * @return the number of customer profiles
	 */
	public static int getCustomerProfilesCount() {
		return getService().getCustomerProfilesCount();
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel getPersistedModel(Serializable primaryKeyObj)
		throws PortalException {

		return getService().getPersistedModel(primaryKeyObj);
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
	public static CustomerProfile updateCustomerProfile(
		CustomerProfile customerProfile) {

		return getService().updateCustomerProfile(customerProfile);
	}

	public static CustomerProfileLocalService getService() {
		return _serviceSnapshot.get();
	}

	private static final Snapshot<CustomerProfileLocalService>
		_serviceSnapshot = new Snapshot<>(
			CustomerProfileLocalServiceUtil.class,
			CustomerProfileLocalService.class);

}
// LIFERAY-SERVICE-BUILDER-HASH:-1613497937