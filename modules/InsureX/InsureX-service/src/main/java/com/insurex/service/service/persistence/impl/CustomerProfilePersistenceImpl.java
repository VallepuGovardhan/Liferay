/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.impl;

import com.insurex.service.exception.NoSuchCustomerProfileException;
import com.insurex.service.model.CustomerProfile;
import com.insurex.service.model.CustomerProfileTable;
import com.insurex.service.model.impl.CustomerProfileImpl;
import com.insurex.service.model.impl.CustomerProfileModelImpl;
import com.insurex.service.service.persistence.CustomerProfilePersistence;
import com.insurex.service.service.persistence.CustomerProfileUtil;
import com.insurex.service.service.persistence.impl.constants.INSUREXPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.uuid.PortalUUIDUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the customer profile service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = CustomerProfilePersistence.class)
public class CustomerProfilePersistenceImpl
	extends BasePersistenceImpl<CustomerProfile>
	implements CustomerProfilePersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>CustomerProfileUtil</code> to access the customer profile persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		CustomerProfileImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindByUuid;
	private FinderPath _finderPathWithoutPaginationFindByUuid;
	private FinderPath _finderPathCountByUuid;

	/**
	 * Returns all the customer profiles where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the customer profiles where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUuid;
				finderArgs = new Object[] {uuid};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUuid;
			finderArgs = new Object[] {uuid, start, end, orderByComparator};
		}

		List<CustomerProfile> list = null;

		if (useFinderCache) {
			list = (List<CustomerProfile>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (CustomerProfile customerProfile : list) {
					if (!uuid.equals(customerProfile.getUuid())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_CUSTOMERPROFILE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(CustomerProfileModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				list = (List<CustomerProfile>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile findByUuid_First(
			String uuid, OrderByComparator<CustomerProfile> orderByComparator)
		throws NoSuchCustomerProfileException {

		CustomerProfile customerProfile = fetchByUuid_First(
			uuid, orderByComparator);

		if (customerProfile != null) {
			return customerProfile;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchCustomerProfileException(sb.toString());
	}

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile fetchByUuid_First(
		String uuid, OrderByComparator<CustomerProfile> orderByComparator) {

		List<CustomerProfile> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the customer profiles where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (CustomerProfile customerProfile :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(customerProfile);
		}
	}

	/**
	 * Returns the number of customer profiles where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching customer profiles
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_CUSTOMERPROFILE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_UUID_UUID_2 =
		"customerProfile.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(customerProfile.uuid IS NULL OR customerProfile.uuid = '')";

	private FinderPath _finderPathWithPaginationFindByUuid_C;
	private FinderPath _finderPathWithoutPaginationFindByUuid_C;
	private FinderPath _finderPathCountByUuid_C;

	/**
	 * Returns all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByUuid_C(String uuid, long companyId) {
		return findByUuid_C(
			uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return findByUuid_C(uuid, companyId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return findByUuid_C(
			uuid, companyId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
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
	@Override
	public List<CustomerProfile> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUuid_C;
				finderArgs = new Object[] {uuid, companyId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUuid_C;
			finderArgs = new Object[] {
				uuid, companyId, start, end, orderByComparator
			};
		}

		List<CustomerProfile> list = null;

		if (useFinderCache) {
			list = (List<CustomerProfile>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (CustomerProfile customerProfile : list) {
					if (!uuid.equals(customerProfile.getUuid()) ||
						(companyId != customerProfile.getCompanyId())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					4 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(4);
			}

			sb.append(_SQL_SELECT_CUSTOMERPROFILE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
			}

			sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(CustomerProfileModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				queryPos.add(companyId);

				list = (List<CustomerProfile>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public CustomerProfile findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<CustomerProfile> orderByComparator)
		throws NoSuchCustomerProfileException {

		CustomerProfile customerProfile = fetchByUuid_C_First(
			uuid, companyId, orderByComparator);

		if (customerProfile != null) {
			return customerProfile;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchCustomerProfileException(sb.toString());
	}

	/**
	 * Returns the first customer profile in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<CustomerProfile> orderByComparator) {

		List<CustomerProfile> list = findByUuid_C(
			uuid, companyId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the customer profiles where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	@Override
	public void removeByUuid_C(String uuid, long companyId) {
		for (CustomerProfile customerProfile :
				findByUuid_C(
					uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(customerProfile);
		}
	}

	/**
	 * Returns the number of customer profiles where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching customer profiles
	 */
	@Override
	public int countByUuid_C(String uuid, long companyId) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid_C;

		Object[] finderArgs = new Object[] {uuid, companyId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_CUSTOMERPROFILE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
			}

			sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				queryPos.add(companyId);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_UUID_C_UUID_2 =
		"customerProfile.uuid = ? AND ";

	private static final String _FINDER_COLUMN_UUID_C_UUID_3 =
		"(customerProfile.uuid IS NULL OR customerProfile.uuid = '') AND ";

	private static final String _FINDER_COLUMN_UUID_C_COMPANYID_2 =
		"customerProfile.companyId = ?";

	private FinderPath _finderPathFetchByUserId;

	/**
	 * Returns the customer profile where userId = &#63; or throws a <code>NoSuchCustomerProfileException</code> if it could not be found.
	 *
	 * @param userId the user ID
	 * @return the matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile findByUserId(long userId)
		throws NoSuchCustomerProfileException {

		CustomerProfile customerProfile = fetchByUserId(userId);

		if (customerProfile == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("userId=");
			sb.append(userId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchCustomerProfileException(sb.toString());
		}

		return customerProfile;
	}

	/**
	 * Returns the customer profile where userId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param userId the user ID
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile fetchByUserId(long userId) {
		return fetchByUserId(userId, true);
	}

	/**
	 * Returns the customer profile where userId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param userId the user ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile fetchByUserId(long userId, boolean useFinderCache) {
		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {userId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchByUserId, finderArgs, this);
		}

		if (result instanceof CustomerProfile) {
			CustomerProfile customerProfile = (CustomerProfile)result;

			if (userId != customerProfile.getUserId()) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_CUSTOMERPROFILE_WHERE);

			sb.append(_FINDER_COLUMN_USERID_USERID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(userId);

				List<CustomerProfile> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchByUserId, finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {userId};
							}

							_log.warn(
								"CustomerProfilePersistenceImpl.fetchByUserId(long, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					CustomerProfile customerProfile = list.get(0);

					result = customerProfile;

					cacheResult(customerProfile);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (CustomerProfile)result;
		}
	}

	/**
	 * Removes the customer profile where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 * @return the customer profile that was removed
	 */
	@Override
	public CustomerProfile removeByUserId(long userId)
		throws NoSuchCustomerProfileException {

		CustomerProfile customerProfile = findByUserId(userId);

		return remove(customerProfile);
	}

	/**
	 * Returns the number of customer profiles where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching customer profiles
	 */
	@Override
	public int countByUserId(long userId) {
		CustomerProfile customerProfile = fetchByUserId(userId);

		if (customerProfile == null) {
			return 0;
		}

		return 1;
	}

	private static final String _FINDER_COLUMN_USERID_USERID_2 =
		"customerProfile.userId = ?";

	private FinderPath _finderPathWithPaginationFindByKycStatus;
	private FinderPath _finderPathWithoutPaginationFindByKycStatus;
	private FinderPath _finderPathCountByKycStatus;

	/**
	 * Returns all the customer profiles where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @return the matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByKycStatus(String kycStatus) {
		return findByKycStatus(
			kycStatus, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the customer profiles where kycStatus = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param kycStatus the kyc status
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end) {

		return findByKycStatus(kycStatus, start, end, null);
	}

	/**
	 * Returns an ordered range of all the customer profiles where kycStatus = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param kycStatus the kyc status
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return findByKycStatus(kycStatus, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the customer profiles where kycStatus = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param kycStatus the kyc status
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching customer profiles
	 */
	@Override
	public List<CustomerProfile> findByKycStatus(
		String kycStatus, int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		kycStatus = Objects.toString(kycStatus, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByKycStatus;
				finderArgs = new Object[] {kycStatus};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByKycStatus;
			finderArgs = new Object[] {
				kycStatus, start, end, orderByComparator
			};
		}

		List<CustomerProfile> list = null;

		if (useFinderCache) {
			list = (List<CustomerProfile>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (CustomerProfile customerProfile : list) {
					if (!kycStatus.equals(customerProfile.getKycStatus())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_CUSTOMERPROFILE_WHERE);

			boolean bindKycStatus = false;

			if (kycStatus.isEmpty()) {
				sb.append(_FINDER_COLUMN_KYCSTATUS_KYCSTATUS_3);
			}
			else {
				bindKycStatus = true;

				sb.append(_FINDER_COLUMN_KYCSTATUS_KYCSTATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(CustomerProfileModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindKycStatus) {
					queryPos.add(kycStatus);
				}

				list = (List<CustomerProfile>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first customer profile in the ordered set where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile
	 * @throws NoSuchCustomerProfileException if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile findByKycStatus_First(
			String kycStatus,
			OrderByComparator<CustomerProfile> orderByComparator)
		throws NoSuchCustomerProfileException {

		CustomerProfile customerProfile = fetchByKycStatus_First(
			kycStatus, orderByComparator);

		if (customerProfile != null) {
			return customerProfile;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("kycStatus=");
		sb.append(kycStatus);

		sb.append("}");

		throw new NoSuchCustomerProfileException(sb.toString());
	}

	/**
	 * Returns the first customer profile in the ordered set where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching customer profile, or <code>null</code> if a matching customer profile could not be found
	 */
	@Override
	public CustomerProfile fetchByKycStatus_First(
		String kycStatus,
		OrderByComparator<CustomerProfile> orderByComparator) {

		List<CustomerProfile> list = findByKycStatus(
			kycStatus, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the customer profiles where kycStatus = &#63; from the database.
	 *
	 * @param kycStatus the kyc status
	 */
	@Override
	public void removeByKycStatus(String kycStatus) {
		for (CustomerProfile customerProfile :
				findByKycStatus(
					kycStatus, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(customerProfile);
		}
	}

	/**
	 * Returns the number of customer profiles where kycStatus = &#63;.
	 *
	 * @param kycStatus the kyc status
	 * @return the number of matching customer profiles
	 */
	@Override
	public int countByKycStatus(String kycStatus) {
		kycStatus = Objects.toString(kycStatus, "");

		FinderPath finderPath = _finderPathCountByKycStatus;

		Object[] finderArgs = new Object[] {kycStatus};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_CUSTOMERPROFILE_WHERE);

			boolean bindKycStatus = false;

			if (kycStatus.isEmpty()) {
				sb.append(_FINDER_COLUMN_KYCSTATUS_KYCSTATUS_3);
			}
			else {
				bindKycStatus = true;

				sb.append(_FINDER_COLUMN_KYCSTATUS_KYCSTATUS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindKycStatus) {
					queryPos.add(kycStatus);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_KYCSTATUS_KYCSTATUS_2 =
		"customerProfile.kycStatus = ?";

	private static final String _FINDER_COLUMN_KYCSTATUS_KYCSTATUS_3 =
		"(customerProfile.kycStatus IS NULL OR customerProfile.kycStatus = '')";

	public CustomerProfilePersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");

		setDBColumnNames(dbColumnNames);

		setModelClass(CustomerProfile.class);

		setModelImplClass(CustomerProfileImpl.class);
		setModelPKClass(long.class);

		setTable(CustomerProfileTable.INSTANCE);
	}

	/**
	 * Caches the customer profile in the entity cache if it is enabled.
	 *
	 * @param customerProfile the customer profile
	 */
	@Override
	public void cacheResult(CustomerProfile customerProfile) {
		entityCache.putResult(
			CustomerProfileImpl.class, customerProfile.getPrimaryKey(),
			customerProfile);

		finderCache.putResult(
			_finderPathFetchByUserId,
			new Object[] {customerProfile.getUserId()}, customerProfile);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the customer profiles in the entity cache if it is enabled.
	 *
	 * @param customerProfiles the customer profiles
	 */
	@Override
	public void cacheResult(List<CustomerProfile> customerProfiles) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (customerProfiles.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (CustomerProfile customerProfile : customerProfiles) {
			if (entityCache.getResult(
					CustomerProfileImpl.class,
					customerProfile.getPrimaryKey()) == null) {

				cacheResult(customerProfile);
			}
		}
	}

	/**
	 * Clears the cache for all customer profiles.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(CustomerProfileImpl.class);

		finderCache.clearCache(CustomerProfileImpl.class);
	}

	/**
	 * Clears the cache for the customer profile.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(CustomerProfile customerProfile) {
		entityCache.removeResult(CustomerProfileImpl.class, customerProfile);
	}

	@Override
	public void clearCache(List<CustomerProfile> customerProfiles) {
		for (CustomerProfile customerProfile : customerProfiles) {
			entityCache.removeResult(
				CustomerProfileImpl.class, customerProfile);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(CustomerProfileImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(CustomerProfileImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		CustomerProfileModelImpl customerProfileModelImpl) {

		Object[] args = new Object[] {customerProfileModelImpl.getUserId()};

		finderCache.putResult(
			_finderPathFetchByUserId, args, customerProfileModelImpl);
	}

	/**
	 * Creates a new customer profile with the primary key. Does not add the customer profile to the database.
	 *
	 * @param profileId the primary key for the new customer profile
	 * @return the new customer profile
	 */
	@Override
	public CustomerProfile create(long profileId) {
		CustomerProfile customerProfile = new CustomerProfileImpl();

		customerProfile.setNew(true);
		customerProfile.setPrimaryKey(profileId);

		String uuid = PortalUUIDUtil.generate();

		customerProfile.setUuid(uuid);

		customerProfile.setCompanyId(CompanyThreadLocal.getCompanyId());

		return customerProfile;
	}

	/**
	 * Removes the customer profile with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile that was removed
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	@Override
	public CustomerProfile remove(long profileId)
		throws NoSuchCustomerProfileException {

		return remove((Serializable)profileId);
	}

	/**
	 * Removes the customer profile with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the customer profile
	 * @return the customer profile that was removed
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	@Override
	public CustomerProfile remove(Serializable primaryKey)
		throws NoSuchCustomerProfileException {

		Session session = null;

		try {
			session = openSession();

			CustomerProfile customerProfile = (CustomerProfile)session.get(
				CustomerProfileImpl.class, primaryKey);

			if (customerProfile == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchCustomerProfileException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(customerProfile);
		}
		catch (NoSuchCustomerProfileException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected CustomerProfile removeImpl(CustomerProfile customerProfile) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(customerProfile)) {
				customerProfile = (CustomerProfile)session.get(
					CustomerProfileImpl.class,
					customerProfile.getPrimaryKeyObj());
			}

			if (customerProfile != null) {
				session.delete(customerProfile);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (customerProfile != null) {
			clearCache(customerProfile);
		}

		return customerProfile;
	}

	@Override
	public CustomerProfile updateImpl(CustomerProfile customerProfile) {
		boolean isNew = customerProfile.isNew();

		if (!(customerProfile instanceof CustomerProfileModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(customerProfile.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					customerProfile);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in customerProfile proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom CustomerProfile implementation " +
					customerProfile.getClass());
		}

		CustomerProfileModelImpl customerProfileModelImpl =
			(CustomerProfileModelImpl)customerProfile;

		if (Validator.isNull(customerProfile.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			customerProfile.setUuid(uuid);
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(customerProfile);
			}
			else {
				customerProfile = (CustomerProfile)session.merge(
					customerProfile);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			CustomerProfileImpl.class, customerProfileModelImpl, false, true);

		cacheUniqueFindersCache(customerProfileModelImpl);

		if (isNew) {
			customerProfile.setNew(false);
		}

		customerProfile.resetOriginalValues();

		return customerProfile;
	}

	/**
	 * Returns the customer profile with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the customer profile
	 * @return the customer profile
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	@Override
	public CustomerProfile findByPrimaryKey(Serializable primaryKey)
		throws NoSuchCustomerProfileException {

		CustomerProfile customerProfile = fetchByPrimaryKey(primaryKey);

		if (customerProfile == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchCustomerProfileException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return customerProfile;
	}

	/**
	 * Returns the customer profile with the primary key or throws a <code>NoSuchCustomerProfileException</code> if it could not be found.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile
	 * @throws NoSuchCustomerProfileException if a customer profile with the primary key could not be found
	 */
	@Override
	public CustomerProfile findByPrimaryKey(long profileId)
		throws NoSuchCustomerProfileException {

		return findByPrimaryKey((Serializable)profileId);
	}

	/**
	 * Returns the customer profile with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param profileId the primary key of the customer profile
	 * @return the customer profile, or <code>null</code> if a customer profile with the primary key could not be found
	 */
	@Override
	public CustomerProfile fetchByPrimaryKey(long profileId) {
		return fetchByPrimaryKey((Serializable)profileId);
	}

	/**
	 * Returns all the customer profiles.
	 *
	 * @return the customer profiles
	 */
	@Override
	public List<CustomerProfile> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the customer profiles.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @return the range of customer profiles
	 */
	@Override
	public List<CustomerProfile> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the customer profiles.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of customer profiles
	 */
	@Override
	public List<CustomerProfile> findAll(
		int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the customer profiles.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CustomerProfileModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of customer profiles
	 * @param end the upper bound of the range of customer profiles (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of customer profiles
	 */
	@Override
	public List<CustomerProfile> findAll(
		int start, int end,
		OrderByComparator<CustomerProfile> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<CustomerProfile> list = null;

		if (useFinderCache) {
			list = (List<CustomerProfile>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_CUSTOMERPROFILE);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_CUSTOMERPROFILE;

				sql = sql.concat(CustomerProfileModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<CustomerProfile>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the customer profiles from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (CustomerProfile customerProfile : findAll()) {
			remove(customerProfile);
		}
	}

	/**
	 * Returns the number of customer profiles.
	 *
	 * @return the number of customer profiles
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_CUSTOMERPROFILE);

				count = (Long)query.uniqueResult();

				finderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	public Set<String> getBadColumnNames() {
		return _badColumnNames;
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "profileId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_CUSTOMERPROFILE;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return CustomerProfileModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the customer profile persistence.
	 */
	@Activate
	public void activate() {
		_valueObjectFinderCacheListThreshold = GetterUtil.getInteger(
			PropsUtil.get(PropsKeys.VALUE_OBJECT_FINDER_CACHE_LIST_THRESHOLD));

		_finderPathWithPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathWithPaginationFindByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUuid",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"uuid_"}, true);

		_finderPathWithoutPaginationFindByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			true);

		_finderPathCountByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			false);

		_finderPathWithPaginationFindByUuid_C = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUuid_C",
			new String[] {
				String.class.getName(), Long.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			},
			new String[] {"uuid_", "companyId"}, true);

		_finderPathWithoutPaginationFindByUuid_C = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"uuid_", "companyId"}, true);

		_finderPathCountByUuid_C = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"uuid_", "companyId"}, false);

		_finderPathFetchByUserId = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchByUserId",
			new String[] {Long.class.getName()}, new String[] {"userId"}, true);

		_finderPathWithPaginationFindByKycStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByKycStatus",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"kycStatus"}, true);

		_finderPathWithoutPaginationFindByKycStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByKycStatus",
			new String[] {String.class.getName()}, new String[] {"kycStatus"},
			true);

		_finderPathCountByKycStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByKycStatus",
			new String[] {String.class.getName()}, new String[] {"kycStatus"},
			false);

		CustomerProfileUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		CustomerProfileUtil.setPersistence(null);

		entityCache.removeCache(CustomerProfileImpl.class.getName());
	}

	@Override
	@Reference(
		target = INSUREXPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = INSUREXPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = INSUREXPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_CUSTOMERPROFILE =
		"SELECT customerProfile FROM CustomerProfile customerProfile";

	private static final String _SQL_SELECT_CUSTOMERPROFILE_WHERE =
		"SELECT customerProfile FROM CustomerProfile customerProfile WHERE ";

	private static final String _SQL_COUNT_CUSTOMERPROFILE =
		"SELECT COUNT(customerProfile) FROM CustomerProfile customerProfile";

	private static final String _SQL_COUNT_CUSTOMERPROFILE_WHERE =
		"SELECT COUNT(customerProfile) FROM CustomerProfile customerProfile WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "customerProfile.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No CustomerProfile exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No CustomerProfile exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		CustomerProfilePersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-811174976