/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.model.UserPolicy;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the user policy service. This utility wraps <code>com.insurex.service.service.persistence.impl.UserPolicyPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserPolicyPersistence
 * @generated
 */
public class UserPolicyUtil {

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
	public static void clearCache(UserPolicy userPolicy) {
		getPersistence().clearCache(userPolicy);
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
	public static Map<Serializable, UserPolicy> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<UserPolicy> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<UserPolicy> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<UserPolicy> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static UserPolicy update(UserPolicy userPolicy) {
		return getPersistence().update(userPolicy);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static UserPolicy update(
		UserPolicy userPolicy, ServiceContext serviceContext) {

		return getPersistence().update(userPolicy, serviceContext);
	}

	/**
	 * Returns all the user policies where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching user policies
	 */
	public static List<UserPolicy> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the user policies where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of matching user policies
	 */
	public static List<UserPolicy> findByUuid(String uuid, int start, int end) {
		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the user policies where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching user policies
	 */
	public static List<UserPolicy> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the user policies where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching user policies
	 */
	public static List<UserPolicy> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first user policy in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public static UserPolicy findByUuid_First(
			String uuid, OrderByComparator<UserPolicy> orderByComparator)
		throws com.insurex.service.exception.NoSuchUserPolicyException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first user policy in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public static UserPolicy fetchByUuid_First(
		String uuid, OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Removes all the user policies where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of user policies where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching user policies
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the user policies where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the matching user policies
	 */
	public static List<UserPolicy> findByUserId(long userId) {
		return getPersistence().findByUserId(userId);
	}

	/**
	 * Returns a range of all the user policies where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of matching user policies
	 */
	public static List<UserPolicy> findByUserId(
		long userId, int start, int end) {

		return getPersistence().findByUserId(userId, start, end);
	}

	/**
	 * Returns an ordered range of all the user policies where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching user policies
	 */
	public static List<UserPolicy> findByUserId(
		long userId, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().findByUserId(
			userId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the user policies where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching user policies
	 */
	public static List<UserPolicy> findByUserId(
		long userId, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUserId(
			userId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first user policy in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public static UserPolicy findByUserId_First(
			long userId, OrderByComparator<UserPolicy> orderByComparator)
		throws com.insurex.service.exception.NoSuchUserPolicyException {

		return getPersistence().findByUserId_First(userId, orderByComparator);
	}

	/**
	 * Returns the first user policy in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public static UserPolicy fetchByUserId_First(
		long userId, OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().fetchByUserId_First(userId, orderByComparator);
	}

	/**
	 * Removes all the user policies where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 */
	public static void removeByUserId(long userId) {
		getPersistence().removeByUserId(userId);
	}

	/**
	 * Returns the number of user policies where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching user policies
	 */
	public static int countByUserId(long userId) {
		return getPersistence().countByUserId(userId);
	}

	/**
	 * Returns the user policy where policyNumber = &#63; or throws a <code>NoSuchUserPolicyException</code> if it could not be found.
	 *
	 * @param policyNumber the policy number
	 * @return the matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public static UserPolicy findByPolicyNumber(String policyNumber)
		throws com.insurex.service.exception.NoSuchUserPolicyException {

		return getPersistence().findByPolicyNumber(policyNumber);
	}

	/**
	 * Returns the user policy where policyNumber = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param policyNumber the policy number
	 * @return the matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public static UserPolicy fetchByPolicyNumber(String policyNumber) {
		return getPersistence().fetchByPolicyNumber(policyNumber);
	}

	/**
	 * Returns the user policy where policyNumber = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param policyNumber the policy number
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public static UserPolicy fetchByPolicyNumber(
		String policyNumber, boolean useFinderCache) {

		return getPersistence().fetchByPolicyNumber(
			policyNumber, useFinderCache);
	}

	/**
	 * Removes the user policy where policyNumber = &#63; from the database.
	 *
	 * @param policyNumber the policy number
	 * @return the user policy that was removed
	 */
	public static UserPolicy removeByPolicyNumber(String policyNumber)
		throws com.insurex.service.exception.NoSuchUserPolicyException {

		return getPersistence().removeByPolicyNumber(policyNumber);
	}

	/**
	 * Returns the number of user policies where policyNumber = &#63;.
	 *
	 * @param policyNumber the policy number
	 * @return the number of matching user policies
	 */
	public static int countByPolicyNumber(String policyNumber) {
		return getPersistence().countByPolicyNumber(policyNumber);
	}

	/**
	 * Returns all the user policies where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching user policies
	 */
	public static List<UserPolicy> findByStatus(String status) {
		return getPersistence().findByStatus(status);
	}

	/**
	 * Returns a range of all the user policies where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of matching user policies
	 */
	public static List<UserPolicy> findByStatus(
		String status, int start, int end) {

		return getPersistence().findByStatus(status, start, end);
	}

	/**
	 * Returns an ordered range of all the user policies where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching user policies
	 */
	public static List<UserPolicy> findByStatus(
		String status, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().findByStatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the user policies where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching user policies
	 */
	public static List<UserPolicy> findByStatus(
		String status, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByStatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first user policy in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public static UserPolicy findByStatus_First(
			String status, OrderByComparator<UserPolicy> orderByComparator)
		throws com.insurex.service.exception.NoSuchUserPolicyException {

		return getPersistence().findByStatus_First(status, orderByComparator);
	}

	/**
	 * Returns the first user policy in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public static UserPolicy fetchByStatus_First(
		String status, OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().fetchByStatus_First(status, orderByComparator);
	}

	/**
	 * Removes all the user policies where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeByStatus(String status) {
		getPersistence().removeByStatus(status);
	}

	/**
	 * Returns the number of user policies where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching user policies
	 */
	public static int countByStatus(String status) {
		return getPersistence().countByStatus(status);
	}

	/**
	 * Caches the user policy in the entity cache if it is enabled.
	 *
	 * @param userPolicy the user policy
	 */
	public static void cacheResult(UserPolicy userPolicy) {
		getPersistence().cacheResult(userPolicy);
	}

	/**
	 * Caches the user policies in the entity cache if it is enabled.
	 *
	 * @param userPolicies the user policies
	 */
	public static void cacheResult(List<UserPolicy> userPolicies) {
		getPersistence().cacheResult(userPolicies);
	}

	/**
	 * Creates a new user policy with the primary key. Does not add the user policy to the database.
	 *
	 * @param userPolicyId the primary key for the new user policy
	 * @return the new user policy
	 */
	public static UserPolicy create(long userPolicyId) {
		return getPersistence().create(userPolicyId);
	}

	/**
	 * Removes the user policy with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy that was removed
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	public static UserPolicy remove(long userPolicyId)
		throws com.insurex.service.exception.NoSuchUserPolicyException {

		return getPersistence().remove(userPolicyId);
	}

	public static UserPolicy updateImpl(UserPolicy userPolicy) {
		return getPersistence().updateImpl(userPolicy);
	}

	/**
	 * Returns the user policy with the primary key or throws a <code>NoSuchUserPolicyException</code> if it could not be found.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	public static UserPolicy findByPrimaryKey(long userPolicyId)
		throws com.insurex.service.exception.NoSuchUserPolicyException {

		return getPersistence().findByPrimaryKey(userPolicyId);
	}

	/**
	 * Returns the user policy with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy, or <code>null</code> if a user policy with the primary key could not be found
	 */
	public static UserPolicy fetchByPrimaryKey(long userPolicyId) {
		return getPersistence().fetchByPrimaryKey(userPolicyId);
	}

	/**
	 * Returns all the user policies.
	 *
	 * @return the user policies
	 */
	public static List<UserPolicy> findAll() {
		return getPersistence().findAll();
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
	public static List<UserPolicy> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the user policies.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of user policies
	 */
	public static List<UserPolicy> findAll(
		int start, int end, OrderByComparator<UserPolicy> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the user policies.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of user policies
	 */
	public static List<UserPolicy> findAll(
		int start, int end, OrderByComparator<UserPolicy> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the user policies from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of user policies.
	 *
	 * @return the number of user policies
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static UserPolicyPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(UserPolicyPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile UserPolicyPersistence _persistence;

}
// LIFERAY-SERVICE-BUILDER-HASH:508527250