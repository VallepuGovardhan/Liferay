/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.exception.NoSuchCustomerProfileException;
import com.insurex.service.model.CustomerProfile;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the customer profile service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfileUtil
 * @generated
 */
@ProviderType
public interface CustomerProfilePersistence
	extends BasePersistence<CustomerProfile> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link CustomerProfileUtil} to access the customer profile persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the customer profiles where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching customer profiles
	 */
	public java.util.List<CustomerProfile> findByUuid(String uuid);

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
	public java.util.List<CustomerProfile> findByUuid(
		String uuid, int start, int end);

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
	public java.util.List<CustomerProfile> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator);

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
	public java.util.List<CustomerProfile> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public CustomerProfile findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
				orderByComparator)
		throws NoSuchCustomerProfileException;

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public CustomerProfile fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator);

	/**
	 * Removes all the customer profiles where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of customer profiles where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching customer profiles
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching customer profiles
	 */
	public java.util.List<CustomerProfile> findByUuid_C(
		String uuid, long companyId);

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
	public java.util.List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end);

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
	public java.util.List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator);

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
	public java.util.List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public CustomerProfile findByUuid_C_First(
			String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
				orderByComparator)
		throws NoSuchCustomerProfileException;

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public CustomerProfile fetchByUuid_C_First(
		String uuid, long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator);

	/**
	 * Removes all the customer profiles where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public void removeByUuid_C(String uuid, long companyId);

	/**
	 * Returns the number of customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching customer profiles
	 */
	public int countByUuid_C(String uuid, long companyId);

	/**
	 * Returns the customer profile where userId = &#63; or throws a <code>NoSuchCustomerProfileException</code> if it could not be found.
	 *
	 * @param userId the user ID
	 * @return the matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public CustomerProfile findByUserId(long userId)
		throws NoSuchCustomerProfileException;

	/**
	 * Returns the customer profile where userId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param userId the user ID
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public CustomerProfile fetchByUserId(long userId);

	/**
	 * Returns the customer profile where userId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param userId the user ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public CustomerProfile fetchByUserId(long userId, boolean useFinderCache);

	/**
	 * Removes the customer profile where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 * @return the customer profile that was removed
	 */
	public CustomerProfile removeByUserId(long userId)
		throws NoSuchCustomerProfileException;

	/**
	 * Returns the number of customer profiles where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching customer profiles
	 */
	public int countByUserId(long userId);

	/**
	 * Returns all the customer profiles where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @return the matching customer profiles
	 */
	public java.util.List<CustomerProfile> findByKycStatus(String kycStatus);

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
	public java.util.List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end);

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
	public java.util.List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator);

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
	public java.util.List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first customer profile in the ordered set where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	public CustomerProfile findByKycStatus_First(
			String kycStatus,
			com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
				orderByComparator)
		throws NoSuchCustomerProfileException;

	/**
	 * Returns the first customer profile in the ordered set where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	public CustomerProfile fetchByKycStatus_First(
		String kycStatus,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator);

	/**
	 * Removes all the customer profiles where kycStatus = &#63; from the database.
	 *
	 * @param kycStatus the kyc status
	 */
	public void removeByKycStatus(String kycStatus);

	/**
	 * Returns the number of customer profiles where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @return the number of matching customer profiles
	 */
	public int countByKycStatus(String kycStatus);

	/**
	 * Caches the customer profile in the entity cache if it is enabled.
	 *
	 * @param customerProfile the customer profile
	 */
	public void cacheResult(CustomerProfile customerProfile);

	/**
	 * Caches the customer profiles in the entity cache if it is enabled.
	 *
	 * @param customerProfiles the customer profiles
	 */
	public void cacheResult(java.util.List<CustomerProfile> customerProfiles);

	/**
	 * Creates a new customer profile with the primary key. Does not add the customer profile to the database.
	 *
	 * @param profileId the primary key for the new customer profile
	 * @return the new customer profile
	 */
	public CustomerProfile create(long profileId);

	/**
	 * Removes the customer profile with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile that was removed
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	public CustomerProfile remove(long profileId)
		throws NoSuchCustomerProfileException;

	public CustomerProfile updateImpl(CustomerProfile customerProfile);

	/**
	 * Returns the customer profile with the primary key or throws a <code>NoSuchCustomerProfileException</code> if it could not be found.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	public CustomerProfile findByPrimaryKey(long profileId)
		throws NoSuchCustomerProfileException;

	/**
	 * Returns the customer profile with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile, or <code>null</code> if a customer profile with the primary key could not be found
	 */
	public CustomerProfile fetchByPrimaryKey(long profileId);

	/**
	 * Returns all the customer profiles.
	 *
	 * @return the customer profiles
	 */
	public java.util.List<CustomerProfile> findAll();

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
	public java.util.List<CustomerProfile> findAll(int start, int end);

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
	public java.util.List<CustomerProfile> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator);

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
	public java.util.List<CustomerProfile> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CustomerProfile>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the customer profiles from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of customer profiles.
	 *
	 * @return the number of customer profiles
	 */
	public int countAll();

}
// LIFERAY-SERVICE-BUILDER-HASH:126928047