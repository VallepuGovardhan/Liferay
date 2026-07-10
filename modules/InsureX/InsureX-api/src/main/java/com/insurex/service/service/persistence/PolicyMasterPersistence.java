/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.exception.NoSuchPolicyMasterException;
import com.insurex.service.model.PolicyMaster;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the policy master service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMasterUtil
 * @generated
 */
@ProviderType
public interface PolicyMasterPersistence extends BasePersistence<PolicyMaster> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link PolicyMasterUtil} to access the policy master persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the policy masters where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching policy masters
	 */
	public java.util.List<PolicyMaster> findByUuid(String uuid);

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
	public java.util.List<PolicyMaster> findByUuid(
		String uuid, int start, int end);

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
	public java.util.List<PolicyMaster> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator);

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
	public java.util.List<PolicyMaster> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first policy master in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	public PolicyMaster findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
				orderByComparator)
		throws NoSuchPolicyMasterException;

	/**
	 * Returns the first policy master in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	public PolicyMaster fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator);

	/**
	 * Removes all the policy masters where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of policy masters where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching policy masters
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the policy masters where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @return the matching policy masters
	 */
	public java.util.List<PolicyMaster> findByPolicyType(String policyType);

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
	public java.util.List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end);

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
	public java.util.List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator);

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
	public java.util.List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first policy master in the ordered set where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	public PolicyMaster findByPolicyType_First(
			String policyType,
			com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
				orderByComparator)
		throws NoSuchPolicyMasterException;

	/**
	 * Returns the first policy master in the ordered set where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	public PolicyMaster fetchByPolicyType_First(
		String policyType,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator);

	/**
	 * Removes all the policy masters where policyType = &#63; from the database.
	 *
	 * @param policyType the policy type
	 */
	public void removeByPolicyType(String policyType);

	/**
	 * Returns the number of policy masters where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @return the number of matching policy masters
	 */
	public int countByPolicyType(String policyType);

	/**
	 * Returns all the policy masters where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @return the matching policy masters
	 */
	public java.util.List<PolicyMaster> findByActiveStatus(boolean isActive);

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
	public java.util.List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end);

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
	public java.util.List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator);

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
	public java.util.List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first policy master in the ordered set where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	public PolicyMaster findByActiveStatus_First(
			boolean isActive,
			com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
				orderByComparator)
		throws NoSuchPolicyMasterException;

	/**
	 * Returns the first policy master in the ordered set where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	public PolicyMaster fetchByActiveStatus_First(
		boolean isActive,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator);

	/**
	 * Removes all the policy masters where isActive = &#63; from the database.
	 *
	 * @param isActive the is active
	 */
	public void removeByActiveStatus(boolean isActive);

	/**
	 * Returns the number of policy masters where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @return the number of matching policy masters
	 */
	public int countByActiveStatus(boolean isActive);

	/**
	 * Caches the policy master in the entity cache if it is enabled.
	 *
	 * @param policyMaster the policy master
	 */
	public void cacheResult(PolicyMaster policyMaster);

	/**
	 * Caches the policy masters in the entity cache if it is enabled.
	 *
	 * @param policyMasters the policy masters
	 */
	public void cacheResult(java.util.List<PolicyMaster> policyMasters);

	/**
	 * Creates a new policy master with the primary key. Does not add the policy master to the database.
	 *
	 * @param policyMasterId the primary key for the new policy master
	 * @return the new policy master
	 */
	public PolicyMaster create(long policyMasterId);

	/**
	 * Removes the policy master with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master that was removed
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	public PolicyMaster remove(long policyMasterId)
		throws NoSuchPolicyMasterException;

	public PolicyMaster updateImpl(PolicyMaster policyMaster);

	/**
	 * Returns the policy master with the primary key or throws a <code>NoSuchPolicyMasterException</code> if it could not be found.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	public PolicyMaster findByPrimaryKey(long policyMasterId)
		throws NoSuchPolicyMasterException;

	/**
	 * Returns the policy master with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master, or <code>null</code> if a policy master with the primary key could not be found
	 */
	public PolicyMaster fetchByPrimaryKey(long policyMasterId);

	/**
	 * Returns all the policy masters.
	 *
	 * @return the policy masters
	 */
	public java.util.List<PolicyMaster> findAll();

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
	public java.util.List<PolicyMaster> findAll(int start, int end);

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
	public java.util.List<PolicyMaster> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator);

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
	public java.util.List<PolicyMaster> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<PolicyMaster>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the policy masters from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of policy masters.
	 *
	 * @return the number of policy masters
	 */
	public int countAll();

}
// LIFERAY-SERVICE-BUILDER-HASH:1458871440