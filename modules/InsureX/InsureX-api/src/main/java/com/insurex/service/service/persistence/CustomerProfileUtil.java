/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.model.CustomerProfile;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the customer profile service. This utility wraps <code>com.insurex.service.service.persistence.impl.CustomerProfilePersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfilePersistence
 * @generated
 */
public class CustomerProfileUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(CustomerProfile customerProfile) {
		getPersistence().clearCache(customerProfile);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, CustomerProfile> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<CustomerProfile> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<CustomerProfile> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<CustomerProfile> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static CustomerProfile update(CustomerProfile customerProfile) {
		return getPersistence().update(customerProfile);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static CustomerProfile update(
		CustomerProfile customerProfile, ServiceContext serviceContext) {

		return getPersistence().update(customerProfile, serviceContext);
	}

	/**
	 * Returns all the customer profiles where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the customer profiles where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid(
		String uuid, int start, int end) {

		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public static CustomerProfile findByUuid_First(
			String uuid, OrderByComparator<CustomerProfile> orderByComparator)
		throws com.insurex.service.exception.NoSuchCustomerProfileException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public static CustomerProfile fetchByUuid_First(
		String uuid, OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Removes all the customer profiles where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of customer profiles where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching customer profiles
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid_C(
		String uuid, long companyId) {

		return getPersistence().findByUuid_C(uuid, companyId);
	}

	/**
	 * Returns a range of all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return getPersistence().findByUuid_C(uuid, companyId, start, end);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching customer profiles
	 */
	public static List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public static CustomerProfile findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<CustomerProfile> orderByComparator)
		throws com.insurex.service.exception.NoSuchCustomerProfileException {

		return getPersistence().findByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public static CustomerProfile fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().fetchByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Removes all the customer profiles where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public static void removeByUuid_C(String uuid, long companyId) {
		getPersistence().removeByUuid_C(uuid, companyId);
	}

	/**
	 * Returns the number of customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching customer profiles
	 */
	public static int countByUuid_C(String uuid, long companyId) {
		return getPersistence().countByUuid_C(uuid, companyId);
	}

	/**
	 * Returns the customer profile where userId = &#63; or throws a <code>NoSuchCustomerProfileException</code> if it could not be found.
	 *
	 * @param userId the user ID
	 * @return the matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public static CustomerProfile findByUserId(long userId)
		throws com.insurex.service.exception.NoSuchCustomerProfileException {

		return getPersistence().findByUserId(userId);
	}

	/**
	 * Returns the customer profile where userId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param userId the user ID
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public static CustomerProfile fetchByUserId(long userId) {
		return getPersistence().fetchByUserId(userId);
	}

	/**
	 * Returns the customer profile where userId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param userId the user ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public static CustomerProfile fetchByUserId(
		long userId, boolean useFinderCache) {

		return getPersistence().fetchByUserId(userId, useFinderCache);
	}

	/**
	 * Removes the customer profile where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 * @return the customer profile that was removed
	 */
	public static CustomerProfile removeByUserId(long userId)
		throws com.insurex.service.exception.NoSuchCustomerProfileException {

		return getPersistence().removeByUserId(userId);
	}

	/**
	 * Returns the number of customer profiles where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching customer profiles
	 */
	public static int countByUserId(long userId) {
		return getPersistence().countByUserId(userId);
	}

	/**
	 * Returns all the customer profiles where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @return the matching customer profiles
	 */
	public static List<CustomerProfile> findByKycStatus(String kycStatus) {
		return getPersistence().findByKycStatus(kycStatus);
	}

	/**
	 * Returns a range of all the customer profiles where kycStatus = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param kycStatus the kyc status
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of matching customer profiles
	 */
	public static List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end) {

		return getPersistence().findByKycStatus(kycStatus, start, end);
	}

	/**
	 * Returns an ordered range of all the customer profiles where kycStatus = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param kycStatus the kyc status
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching customer profiles
	 */
	public static List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().findByKycStatus(
			kycStatus, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the customer profiles where kycStatus = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param kycStatus the kyc status
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching customer profiles
	 */
	public static List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByKycStatus(
			kycStatus, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first customer profile in the ordered set where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public static CustomerProfile findByKycStatus_First(
			String kycStatus,
			OrderByComparator<CustomerProfile> orderByComparator)
		throws com.insurex.service.exception.NoSuchCustomerProfileException {

		return getPersistence().findByKycStatus_First(
			kycStatus, orderByComparator);
	}

	/**
	 * Returns the first customer profile in the ordered set where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public static CustomerProfile fetchByKycStatus_First(
		String kycStatus,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().fetchByKycStatus_First(
			kycStatus, orderByComparator);
	}

	/**
	 * Removes all the customer profiles where kycStatus = &#63; from the database.
	 *
	 * @param kycStatus the kyc status
	 */
	public static void removeByKycStatus(String kycStatus) {
		getPersistence().removeByKycStatus(kycStatus);
	}

	/**
	 * Returns the number of customer profiles where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @return the number of matching customer profiles
	 */
	public static int countByKycStatus(String kycStatus) {
		return getPersistence().countByKycStatus(kycStatus);
	}

	/**
	 * Caches the customer profile in the entity cache if it is enabled.
	 *
	 * @param customerProfile the customer profile
	 */
	public static void cacheResult(CustomerProfile customerProfile) {
		getPersistence().cacheResult(customerProfile);
	}

	/**
	 * Caches the customer profiles in the entity cache if it is enabled.
	 *
	 * @param customerProfiles the customer profiles
	 */
	public static void cacheResult(List<CustomerProfile> customerProfiles) {
		getPersistence().cacheResult(customerProfiles);
	}

	/**
	 * Creates a new customer profile with the primary key. Does not add the customer profile to the database.
	 *
	 * @param profileId the primary key for the new customer profile
	 * @return the new customer profile
	 */
	public static CustomerProfile create(long profileId) {
		return getPersistence().create(profileId);
	}

	/**
	 * Removes the customer profile with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile that was removed
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	public static CustomerProfile remove(long profileId)
		throws com.insurex.service.exception.NoSuchCustomerProfileException {

		return getPersistence().remove(profileId);
	}

	public static CustomerProfile updateImpl(CustomerProfile customerProfile) {
		return getPersistence().updateImpl(customerProfile);
	}

	/**
	 * Returns the customer profile with the primary key or throws a <code>NoSuchCustomerProfileException</code> if it could not be found.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	public static CustomerProfile findByPrimaryKey(long profileId)
		throws com.insurex.service.exception.NoSuchCustomerProfileException {

		return getPersistence().findByPrimaryKey(profileId);
	}

	/**
	 * Returns the customer profile with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile, or <code>null</code> if a customer profile with the primary key could not be found
	 */
	public static CustomerProfile fetchByPrimaryKey(long profileId) {
		return getPersistence().fetchByPrimaryKey(profileId);
	}

	/**
	 * Returns all the customer profiles.
	 *
	 * @return the customer profiles
	 */
	public static List<CustomerProfile> findAll() {
		return getPersistence().findAll();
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
	public static List<CustomerProfile> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the customer profiles.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of customer profiles
	 */
	public static List<CustomerProfile> findAll(
		int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the customer profiles.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of customer profiles
	 */
	public static List<CustomerProfile> findAll(
		int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the customer profiles from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of customer profiles.
	 *
	 * @return the number of customer profiles
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static CustomerProfilePersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(CustomerProfilePersistence persistence) {
		_persistence = persistence;
	}

	private static volatile CustomerProfilePersistence _persistence;

}
// LIFERAY-SERVICE-BUILDER-HASH:-1321014869