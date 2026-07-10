/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.exception.NoSuchClaimException;
import com.insurex.service.model.Claim;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the claim service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ClaimUtil
 * @generated
 */
@ProviderType
public interface ClaimPersistence extends BasePersistence<Claim> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link ClaimUtil} to access the claim persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the claims where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching claims
	 */
	public java.util.List<Claim> findByUuid(String uuid);

	/**
	 * Returns a range of all the claims where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @return the range of matching claims
	 */
	public java.util.List<Claim> findByUuid(String uuid, int start, int end);

	/**
	 * Returns an ordered range of all the claims where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Returns an ordered range of all the claims where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first claim in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim
	 * @throws NoSuchClaimException if a matching claim could not be found
	 */
	public Claim findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<Claim>
				orderByComparator)
		throws NoSuchClaimException;

	/**
	 * Returns the first claim in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim, or <code>null</code> if a matching claim could not be found
	 */
	public Claim fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Removes all the claims where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of claims where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching claims
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the claims where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the matching claims
	 */
	public java.util.List<Claim> findByUserId(long userId);

	/**
	 * Returns a range of all the claims where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @return the range of matching claims
	 */
	public java.util.List<Claim> findByUserId(long userId, int start, int end);

	/**
	 * Returns an ordered range of all the claims where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByUserId(
		long userId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Returns an ordered range of all the claims where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByUserId(
		long userId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first claim in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim
	 * @throws NoSuchClaimException if a matching claim could not be found
	 */
	public Claim findByUserId_First(
			long userId,
			com.liferay.portal.kernel.util.OrderByComparator<Claim>
				orderByComparator)
		throws NoSuchClaimException;

	/**
	 * Returns the first claim in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim, or <code>null</code> if a matching claim could not be found
	 */
	public Claim fetchByUserId_First(
		long userId,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Removes all the claims where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 */
	public void removeByUserId(long userId);

	/**
	 * Returns the number of claims where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching claims
	 */
	public int countByUserId(long userId);

	/**
	 * Returns all the claims where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching claims
	 */
	public java.util.List<Claim> findByStatus(String status);

	/**
	 * Returns a range of all the claims where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @return the range of matching claims
	 */
	public java.util.List<Claim> findByStatus(
		String status, int start, int end);

	/**
	 * Returns an ordered range of all the claims where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Returns an ordered range of all the claims where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByStatus(
		String status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first claim in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim
	 * @throws NoSuchClaimException if a matching claim could not be found
	 */
	public Claim findByStatus_First(
			String status,
			com.liferay.portal.kernel.util.OrderByComparator<Claim>
				orderByComparator)
		throws NoSuchClaimException;

	/**
	 * Returns the first claim in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim, or <code>null</code> if a matching claim could not be found
	 */
	public Claim fetchByStatus_First(
		String status,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Removes all the claims where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeByStatus(String status);

	/**
	 * Returns the number of claims where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching claims
	 */
	public int countByStatus(String status);

	/**
	 * Returns all the claims where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @return the matching claims
	 */
	public java.util.List<Claim> findByUserPolicyId(long userPolicyId);

	/**
	 * Returns a range of all the claims where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @return the range of matching claims
	 */
	public java.util.List<Claim> findByUserPolicyId(
		long userPolicyId, int start, int end);

	/**
	 * Returns an ordered range of all the claims where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByUserPolicyId(
		long userPolicyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Returns an ordered range of all the claims where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching claims
	 */
	public java.util.List<Claim> findByUserPolicyId(
		long userPolicyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first claim in the ordered set where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim
	 * @throws NoSuchClaimException if a matching claim could not be found
	 */
	public Claim findByUserPolicyId_First(
			long userPolicyId,
			com.liferay.portal.kernel.util.OrderByComparator<Claim>
				orderByComparator)
		throws NoSuchClaimException;

	/**
	 * Returns the first claim in the ordered set where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching claim, or <code>null</code> if a matching claim could not be found
	 */
	public Claim fetchByUserPolicyId_First(
		long userPolicyId,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Removes all the claims where userPolicyId = &#63; from the database.
	 *
	 * @param userPolicyId the user policy ID
	 */
	public void removeByUserPolicyId(long userPolicyId);

	/**
	 * Returns the number of claims where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @return the number of matching claims
	 */
	public int countByUserPolicyId(long userPolicyId);

	/**
	 * Caches the claim in the entity cache if it is enabled.
	 *
	 * @param claim the claim
	 */
	public void cacheResult(Claim claim);

	/**
	 * Caches the claims in the entity cache if it is enabled.
	 *
	 * @param claims the claims
	 */
	public void cacheResult(java.util.List<Claim> claims);

	/**
	 * Creates a new claim with the primary key. Does not add the claim to the database.
	 *
	 * @param claimId the primary key for the new claim
	 * @return the new claim
	 */
	public Claim create(long claimId);

	/**
	 * Removes the claim with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param claimId the primary key of the claim
	 * @return the claim that was removed
	 * @throws NoSuchClaimException if a claim with the primary key could not be found
	 */
	public Claim remove(long claimId) throws NoSuchClaimException;

	public Claim updateImpl(Claim claim);

	/**
	 * Returns the claim with the primary key or throws a <code>NoSuchClaimException</code> if it could not be found.
	 *
	 * @param claimId the primary key of the claim
	 * @return the claim
	 * @throws NoSuchClaimException if a claim with the primary key could not be found
	 */
	public Claim findByPrimaryKey(long claimId) throws NoSuchClaimException;

	/**
	 * Returns the claim with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param claimId the primary key of the claim
	 * @return the claim, or <code>null</code> if a claim with the primary key could not be found
	 */
	public Claim fetchByPrimaryKey(long claimId);

	/**
	 * Returns all the claims.
	 *
	 * @return the claims
	 */
	public java.util.List<Claim> findAll();

	/**
	 * Returns a range of all the claims.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @return the range of claims
	 */
	public java.util.List<Claim> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the claims.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of claims
	 */
	public java.util.List<Claim> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator);

	/**
	 * Returns an ordered range of all the claims.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.ClaimModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of claims
	 * @param end the upper bound of the range of claims (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of claims
	 */
	public java.util.List<Claim> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<Claim>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the claims from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of claims.
	 *
	 * @return the number of claims
	 */
	public int countAll();

}
// LIFERAY-SERVICE-BUILDER-HASH:1636670466