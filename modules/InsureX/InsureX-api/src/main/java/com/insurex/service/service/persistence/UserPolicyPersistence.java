/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.exception.NoSuchUserPolicyException;
import com.insurex.service.model.UserPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the user policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserPolicyUtil
 * @generated
 */
@ProviderType
public interface UserPolicyPersistence extends BasePersistence<UserPolicy> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link UserPolicyUtil} to access the user policy persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the user policies where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching user policies
	 */
	public java.util.List<UserPolicy> findByUuid(String uuid);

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
	public java.util.List<UserPolicy> findByUuid(
		String uuid, int start, int end);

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
	public java.util.List<UserPolicy> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator);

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
	public java.util.List<UserPolicy> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first user policy in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public UserPolicy findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
				orderByComparator)
		throws NoSuchUserPolicyException;

	/**
	 * Returns the first user policy in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public UserPolicy fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator);

	/**
	 * Removes all the user policies where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of user policies where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching user policies
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the user policies where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the matching user policies
	 */
	public java.util.List<UserPolicy> findByUserId(long userId);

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
	public java.util.List<UserPolicy> findByUserId(
		long userId, int start, int end);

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
	public java.util.List<UserPolicy> findByUserId(
		long userId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator);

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
	public java.util.List<UserPolicy> findByUserId(
		long userId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first user policy in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public UserPolicy findByUserId_First(
			long userId,
			com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
				orderByComparator)
		throws NoSuchUserPolicyException;

	/**
	 * Returns the first user policy in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public UserPolicy fetchByUserId_First(
		long userId,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator);

	/**
	 * Removes all the user policies where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 */
	public void removeByUserId(long userId);

	/**
	 * Returns the number of user policies where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching user policies
	 */
	public int countByUserId(long userId);

	/**
	 * Returns the user policy where policyNumber = &#63; or throws a <code>NoSuchUserPolicyException</code> if it could not be found.
	 *
	 * @param policyNumber the policy number
	 * @return the matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public UserPolicy findByPolicyNumber(String policyNumber)
		throws NoSuchUserPolicyException;

	/**
	 * Returns the user policy where policyNumber = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param policyNumber the policy number
	 * @return the matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public UserPolicy fetchByPolicyNumber(String policyNumber);

	/**
	 * Returns the user policy where policyNumber = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param policyNumber the policy number
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public UserPolicy fetchByPolicyNumber(
		String policyNumber, boolean useFinderCache);

	/**
	 * Removes the user policy where policyNumber = &#63; from the database.
	 *
	 * @param policyNumber the policy number
	 * @return the user policy that was removed
	 */
	public UserPolicy removeByPolicyNumber(String policyNumber)
		throws NoSuchUserPolicyException;

	/**
	 * Returns the number of user policies where policyNumber = &#63;.
	 *
	 * @param policyNumber the policy number
	 * @return the number of matching user policies
	 */
	public int countByPolicyNumber(String policyNumber);

	/**
	 * Returns all the user policies where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching user policies
	 */
	public java.util.List<UserPolicy> findByStatus(String status);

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
	public java.util.List<UserPolicy> findByStatus(
		String status, int start, int end);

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
	public java.util.List<UserPolicy> findByStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator);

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
	public java.util.List<UserPolicy> findByStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first user policy in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	public UserPolicy findByStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
				orderByComparator)
		throws NoSuchUserPolicyException;

	/**
	 * Returns the first user policy in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	public UserPolicy fetchByStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator);

	/**
	 * Removes all the user policies where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeByStatus(String status);

	/**
	 * Returns the number of user policies where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching user policies
	 */
	public int countByStatus(String status);

	/**
	 * Caches the user policy in the entity cache if it is enabled.
	 *
	 * @param userPolicy the user policy
	 */
	public void cacheResult(UserPolicy userPolicy);

	/**
	 * Caches the user policies in the entity cache if it is enabled.
	 *
	 * @param userPolicies the user policies
	 */
	public void cacheResult(java.util.List<UserPolicy> userPolicies);

	/**
	 * Creates a new user policy with the primary key. Does not add the user policy to the database.
	 *
	 * @param userPolicyId the primary key for the new user policy
	 * @return the new user policy
	 */
	public UserPolicy create(long userPolicyId);

	/**
	 * Removes the user policy with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy that was removed
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	public UserPolicy remove(long userPolicyId)
		throws NoSuchUserPolicyException;

	public UserPolicy updateImpl(UserPolicy userPolicy);

	/**
	 * Returns the user policy with the primary key or throws a <code>NoSuchUserPolicyException</code> if it could not be found.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	public UserPolicy findByPrimaryKey(long userPolicyId)
		throws NoSuchUserPolicyException;

	/**
	 * Returns the user policy with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy, or <code>null</code> if a user policy with the primary key could not be found
	 */
	public UserPolicy fetchByPrimaryKey(long userPolicyId);

	/**
	 * Returns all the user policies.
	 *
	 * @return the user policies
	 */
	public java.util.List<UserPolicy> findAll();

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
	public java.util.List<UserPolicy> findAll(int start, int end);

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
	public java.util.List<UserPolicy> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator);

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
	public java.util.List<UserPolicy> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<UserPolicy>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the user policies from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of user policies.
	 *
	 * @return the number of user policies
	 */
	public int countAll();

}
// LIFERAY-SERVICE-BUILDER-HASH:787173687