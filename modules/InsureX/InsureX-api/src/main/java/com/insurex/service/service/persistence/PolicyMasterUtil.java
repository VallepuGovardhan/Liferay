/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.model.PolicyMaster;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the policy master service. This utility wraps <code>com.insurex.service.service.persistence.impl.PolicyMasterPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMasterPersistence
 * @generated
 */
public class PolicyMasterUtil {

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
	public static void clearCache(PolicyMaster policyMaster) {
		getPersistence().clearCache(policyMaster);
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
	public static Map<Serializable, PolicyMaster> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<PolicyMaster> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<PolicyMaster> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<PolicyMaster> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static PolicyMaster update(PolicyMaster policyMaster) {
		return getPersistence().update(policyMaster);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static PolicyMaster update(
		PolicyMaster policyMaster, ServiceContext serviceContext) {

		return getPersistence().update(policyMaster, serviceContext);
	}

	/**
	 * Returns all the policy masters where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching policy masters
	 */
	public static List<PolicyMaster> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the policy masters where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of matching policy masters
	 */
	public static List<PolicyMaster> findByUuid(
		String uuid, int start, int end) {

		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the policy masters where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching policy masters
	 */
	public static List<PolicyMaster> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the policy masters where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching policy masters
	 */
	public static List<PolicyMaster> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first policy master in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	public static PolicyMaster findByUuid_First(
			String uuid, OrderByComparator<PolicyMaster> orderByComparator)
		throws com.insurex.service.exception.NoSuchPolicyMasterException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first policy master in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	public static PolicyMaster fetchByUuid_First(
		String uuid, OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Removes all the policy masters where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of policy masters where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching policy masters
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the policy masters where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @return the matching policy masters
	 */
	public static List<PolicyMaster> findByPolicyType(String policyType) {
		return getPersistence().findByPolicyType(policyType);
	}

	/**
	 * Returns a range of all the policy masters where policyType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param policyType the policy type
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of matching policy masters
	 */
	public static List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end) {

		return getPersistence().findByPolicyType(policyType, start, end);
	}

	/**
	 * Returns an ordered range of all the policy masters where policyType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param policyType the policy type
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching policy masters
	 */
	public static List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().findByPolicyType(
			policyType, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the policy masters where policyType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param policyType the policy type
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching policy masters
	 */
	public static List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByPolicyType(
			policyType, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first policy master in the ordered set where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	public static PolicyMaster findByPolicyType_First(
			String policyType,
			OrderByComparator<PolicyMaster> orderByComparator)
		throws com.insurex.service.exception.NoSuchPolicyMasterException {

		return getPersistence().findByPolicyType_First(
			policyType, orderByComparator);
	}

	/**
	 * Returns the first policy master in the ordered set where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	public static PolicyMaster fetchByPolicyType_First(
		String policyType, OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().fetchByPolicyType_First(
			policyType, orderByComparator);
	}

	/**
	 * Removes all the policy masters where policyType = &#63; from the database.
	 *
	 * @param policyType the policy type
	 */
	public static void removeByPolicyType(String policyType) {
		getPersistence().removeByPolicyType(policyType);
	}

	/**
	 * Returns the number of policy masters where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @return the number of matching policy masters
	 */
	public static int countByPolicyType(String policyType) {
		return getPersistence().countByPolicyType(policyType);
	}

	/**
	 * Returns all the policy masters where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @return the matching policy masters
	 */
	public static List<PolicyMaster> findByActiveStatus(boolean isActive) {
		return getPersistence().findByActiveStatus(isActive);
	}

	/**
	 * Returns a range of all the policy masters where isActive = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param isActive the is active
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of matching policy masters
	 */
	public static List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end) {

		return getPersistence().findByActiveStatus(isActive, start, end);
	}

	/**
	 * Returns an ordered range of all the policy masters where isActive = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param isActive the is active
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching policy masters
	 */
	public static List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().findByActiveStatus(
			isActive, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the policy masters where isActive = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param isActive the is active
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching policy masters
	 */
	public static List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByActiveStatus(
			isActive, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first policy master in the ordered set where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	public static PolicyMaster findByActiveStatus_First(
			boolean isActive, OrderByComparator<PolicyMaster> orderByComparator)
		throws com.insurex.service.exception.NoSuchPolicyMasterException {

		return getPersistence().findByActiveStatus_First(
			isActive, orderByComparator);
	}

	/**
	 * Returns the first policy master in the ordered set where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	public static PolicyMaster fetchByActiveStatus_First(
		boolean isActive, OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().fetchByActiveStatus_First(
			isActive, orderByComparator);
	}

	/**
	 * Removes all the policy masters where isActive = &#63; from the database.
	 *
	 * @param isActive the is active
	 */
	public static void removeByActiveStatus(boolean isActive) {
		getPersistence().removeByActiveStatus(isActive);
	}

	/**
	 * Returns the number of policy masters where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @return the number of matching policy masters
	 */
	public static int countByActiveStatus(boolean isActive) {
		return getPersistence().countByActiveStatus(isActive);
	}

	/**
	 * Caches the policy master in the entity cache if it is enabled.
	 *
	 * @param policyMaster the policy master
	 */
	public static void cacheResult(PolicyMaster policyMaster) {
		getPersistence().cacheResult(policyMaster);
	}

	/**
	 * Caches the policy masters in the entity cache if it is enabled.
	 *
	 * @param policyMasters the policy masters
	 */
	public static void cacheResult(List<PolicyMaster> policyMasters) {
		getPersistence().cacheResult(policyMasters);
	}

	/**
	 * Creates a new policy master with the primary key. Does not add the policy master to the database.
	 *
	 * @param policyMasterId the primary key for the new policy master
	 * @return the new policy master
	 */
	public static PolicyMaster create(long policyMasterId) {
		return getPersistence().create(policyMasterId);
	}

	/**
	 * Removes the policy master with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master that was removed
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	public static PolicyMaster remove(long policyMasterId)
		throws com.insurex.service.exception.NoSuchPolicyMasterException {

		return getPersistence().remove(policyMasterId);
	}

	public static PolicyMaster updateImpl(PolicyMaster policyMaster) {
		return getPersistence().updateImpl(policyMaster);
	}

	/**
	 * Returns the policy master with the primary key or throws a <code>NoSuchPolicyMasterException</code> if it could not be found.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	public static PolicyMaster findByPrimaryKey(long policyMasterId)
		throws com.insurex.service.exception.NoSuchPolicyMasterException {

		return getPersistence().findByPrimaryKey(policyMasterId);
	}

	/**
	 * Returns the policy master with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master, or <code>null</code> if a policy master with the primary key could not be found
	 */
	public static PolicyMaster fetchByPrimaryKey(long policyMasterId) {
		return getPersistence().fetchByPrimaryKey(policyMasterId);
	}

	/**
	 * Returns all the policy masters.
	 *
	 * @return the policy masters
	 */
	public static List<PolicyMaster> findAll() {
		return getPersistence().findAll();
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
	public static List<PolicyMaster> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the policy masters.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of policy masters
	 */
	public static List<PolicyMaster> findAll(
		int start, int end, OrderByComparator<PolicyMaster> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the policy masters.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of policy masters
	 */
	public static List<PolicyMaster> findAll(
		int start, int end, OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the policy masters from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of policy masters.
	 *
	 * @return the number of policy masters
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static PolicyMasterPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(PolicyMasterPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile PolicyMasterPersistence _persistence;

}
// LIFERAY-SERVICE-BUILDER-HASH:-1890648250