/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.impl;

import com.insurex.service.exception.NoSuchUserPolicyException;
import com.insurex.service.model.UserPolicy;
import com.insurex.service.model.UserPolicyTable;
import com.insurex.service.model.impl.UserPolicyImpl;
import com.insurex.service.model.impl.UserPolicyModelImpl;
import com.insurex.service.service.persistence.UserPolicyPersistence;
import com.insurex.service.service.persistence.UserPolicyUtil;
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
 * The persistence implementation for the user policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = UserPolicyPersistence.class)
public class UserPolicyPersistenceImpl
	extends BasePersistenceImpl<UserPolicy> implements UserPolicyPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>UserPolicyUtil</code> to access the user policy persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		UserPolicyImpl.class.getName();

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
	 * Returns all the user policies where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching user policies
	 */
	@Override
	public List<UserPolicy> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the user policies where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
	}

	/**
	 * Returns an ordered range of all the user policies where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the user policies where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator,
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

		List<UserPolicy> list = null;

		if (useFinderCache) {
			list = (List<UserPolicy>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (UserPolicy userPolicy : list) {
					if (!uuid.equals(userPolicy.getUuid())) {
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

			sb.append(_SQL_SELECT_USERPOLICY_WHERE);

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
				sb.append(UserPolicyModelImpl.ORDER_BY_JPQL);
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

				list = (List<UserPolicy>)QueryUtil.list(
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
	 * Returns the first user policy in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	@Override
	public UserPolicy findByUuid_First(
			String uuid, OrderByComparator<UserPolicy> orderByComparator)
		throws NoSuchUserPolicyException {

		UserPolicy userPolicy = fetchByUuid_First(uuid, orderByComparator);

		if (userPolicy != null) {
			return userPolicy;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchUserPolicyException(sb.toString());
	}

	/**
	 * Returns the first user policy in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	@Override
	public UserPolicy fetchByUuid_First(
		String uuid, OrderByComparator<UserPolicy> orderByComparator) {

		List<UserPolicy> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the user policies where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (UserPolicy userPolicy :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(userPolicy);
		}
	}

	/**
	 * Returns the number of user policies where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching user policies
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_USERPOLICY_WHERE);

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
		"userPolicy.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(userPolicy.uuid IS NULL OR userPolicy.uuid = '')";

	private FinderPath _finderPathWithPaginationFindByUserId;
	private FinderPath _finderPathWithoutPaginationFindByUserId;
	private FinderPath _finderPathCountByUserId;

	/**
	 * Returns all the user policies where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the matching user policies
	 */
	@Override
	public List<UserPolicy> findByUserId(long userId) {
		return findByUserId(userId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the user policies where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByUserId(long userId, int start, int end) {
		return findByUserId(userId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the user policies where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByUserId(
		long userId, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator) {

		return findByUserId(userId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the user policies where userId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param userId the user ID
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByUserId(
		long userId, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUserId;
				finderArgs = new Object[] {userId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUserId;
			finderArgs = new Object[] {userId, start, end, orderByComparator};
		}

		List<UserPolicy> list = null;

		if (useFinderCache) {
			list = (List<UserPolicy>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (UserPolicy userPolicy : list) {
					if (userId != userPolicy.getUserId()) {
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

			sb.append(_SQL_SELECT_USERPOLICY_WHERE);

			sb.append(_FINDER_COLUMN_USERID_USERID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(UserPolicyModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(userId);

				list = (List<UserPolicy>)QueryUtil.list(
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
	 * Returns the first user policy in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	@Override
	public UserPolicy findByUserId_First(
			long userId, OrderByComparator<UserPolicy> orderByComparator)
		throws NoSuchUserPolicyException {

		UserPolicy userPolicy = fetchByUserId_First(userId, orderByComparator);

		if (userPolicy != null) {
			return userPolicy;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("userId=");
		sb.append(userId);

		sb.append("}");

		throw new NoSuchUserPolicyException(sb.toString());
	}

	/**
	 * Returns the first user policy in the ordered set where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	@Override
	public UserPolicy fetchByUserId_First(
		long userId, OrderByComparator<UserPolicy> orderByComparator) {

		List<UserPolicy> list = findByUserId(userId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the user policies where userId = &#63; from the database.
	 *
	 * @param userId the user ID
	 */
	@Override
	public void removeByUserId(long userId) {
		for (UserPolicy userPolicy :
				findByUserId(
					userId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(userPolicy);
		}
	}

	/**
	 * Returns the number of user policies where userId = &#63;.
	 *
	 * @param userId the user ID
	 * @return the number of matching user policies
	 */
	@Override
	public int countByUserId(long userId) {
		FinderPath finderPath = _finderPathCountByUserId;

		Object[] finderArgs = new Object[] {userId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_USERPOLICY_WHERE);

			sb.append(_FINDER_COLUMN_USERID_USERID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(userId);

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

	private static final String _FINDER_COLUMN_USERID_USERID_2 =
		"userPolicy.userId = ?";

	private FinderPath _finderPathFetchByPolicyNumber;

	/**
	 * Returns the user policy where policyNumber = &#63; or throws a <code>NoSuchUserPolicyException</code> if it could not be found.
	 *
	 * @param policyNumber the policy number
	 * @return the matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	@Override
	public UserPolicy findByPolicyNumber(String policyNumber)
		throws NoSuchUserPolicyException {

		UserPolicy userPolicy = fetchByPolicyNumber(policyNumber);

		if (userPolicy == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("policyNumber=");
			sb.append(policyNumber);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchUserPolicyException(sb.toString());
		}

		return userPolicy;
	}

	/**
	 * Returns the user policy where policyNumber = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param policyNumber the policy number
	 * @return the matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	@Override
	public UserPolicy fetchByPolicyNumber(String policyNumber) {
		return fetchByPolicyNumber(policyNumber, true);
	}

	/**
	 * Returns the user policy where policyNumber = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param policyNumber the policy number
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	@Override
	public UserPolicy fetchByPolicyNumber(
		String policyNumber, boolean useFinderCache) {

		policyNumber = Objects.toString(policyNumber, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {policyNumber};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchByPolicyNumber, finderArgs, this);
		}

		if (result instanceof UserPolicy) {
			UserPolicy userPolicy = (UserPolicy)result;

			if (!Objects.equals(policyNumber, userPolicy.getPolicyNumber())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_USERPOLICY_WHERE);

			boolean bindPolicyNumber = false;

			if (policyNumber.isEmpty()) {
				sb.append(_FINDER_COLUMN_POLICYNUMBER_POLICYNUMBER_3);
			}
			else {
				bindPolicyNumber = true;

				sb.append(_FINDER_COLUMN_POLICYNUMBER_POLICYNUMBER_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindPolicyNumber) {
					queryPos.add(policyNumber);
				}

				List<UserPolicy> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchByPolicyNumber, finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {policyNumber};
							}

							_log.warn(
								"UserPolicyPersistenceImpl.fetchByPolicyNumber(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					UserPolicy userPolicy = list.get(0);

					result = userPolicy;

					cacheResult(userPolicy);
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
			return (UserPolicy)result;
		}
	}

	/**
	 * Removes the user policy where policyNumber = &#63; from the database.
	 *
	 * @param policyNumber the policy number
	 * @return the user policy that was removed
	 */
	@Override
	public UserPolicy removeByPolicyNumber(String policyNumber)
		throws NoSuchUserPolicyException {

		UserPolicy userPolicy = findByPolicyNumber(policyNumber);

		return remove(userPolicy);
	}

	/**
	 * Returns the number of user policies where policyNumber = &#63;.
	 *
	 * @param policyNumber the policy number
	 * @return the number of matching user policies
	 */
	@Override
	public int countByPolicyNumber(String policyNumber) {
		UserPolicy userPolicy = fetchByPolicyNumber(policyNumber);

		if (userPolicy == null) {
			return 0;
		}

		return 1;
	}

	private static final String _FINDER_COLUMN_POLICYNUMBER_POLICYNUMBER_2 =
		"userPolicy.policyNumber = ?";

	private static final String _FINDER_COLUMN_POLICYNUMBER_POLICYNUMBER_3 =
		"(userPolicy.policyNumber IS NULL OR userPolicy.policyNumber = '')";

	private FinderPath _finderPathWithPaginationFindByStatus;
	private FinderPath _finderPathWithoutPaginationFindByStatus;
	private FinderPath _finderPathCountByStatus;

	/**
	 * Returns all the user policies where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching user policies
	 */
	@Override
	public List<UserPolicy> findByStatus(String status) {
		return findByStatus(status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the user policies where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByStatus(String status, int start, int end) {
		return findByStatus(status, start, end, null);
	}

	/**
	 * Returns an ordered range of all the user policies where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByStatus(
		String status, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator) {

		return findByStatus(status, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the user policies where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching user policies
	 */
	@Override
	public List<UserPolicy> findByStatus(
		String status, int start, int end,
		OrderByComparator<UserPolicy> orderByComparator,
		boolean useFinderCache) {

		status = Objects.toString(status, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByStatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByStatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<UserPolicy> list = null;

		if (useFinderCache) {
			list = (List<UserPolicy>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (UserPolicy userPolicy : list) {
					if (!status.equals(userPolicy.getStatus())) {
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

			sb.append(_SQL_SELECT_USERPOLICY_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_STATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_STATUS_STATUS_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(UserPolicyModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatus) {
					queryPos.add(status);
				}

				list = (List<UserPolicy>)QueryUtil.list(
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
	 * Returns the first user policy in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy
	 * @throws NoSuchUserPolicyException if a matching user policy could not be found
	 */
	@Override
	public UserPolicy findByStatus_First(
			String status, OrderByComparator<UserPolicy> orderByComparator)
		throws NoSuchUserPolicyException {

		UserPolicy userPolicy = fetchByStatus_First(status, orderByComparator);

		if (userPolicy != null) {
			return userPolicy;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchUserPolicyException(sb.toString());
	}

	/**
	 * Returns the first user policy in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching user policy, or <code>null</code> if a matching user policy could not be found
	 */
	@Override
	public UserPolicy fetchByStatus_First(
		String status, OrderByComparator<UserPolicy> orderByComparator) {

		List<UserPolicy> list = findByStatus(status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the user policies where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeByStatus(String status) {
		for (UserPolicy userPolicy :
				findByStatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(userPolicy);
		}
	}

	/**
	 * Returns the number of user policies where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching user policies
	 */
	@Override
	public int countByStatus(String status) {
		status = Objects.toString(status, "");

		FinderPath finderPath = _finderPathCountByStatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_USERPOLICY_WHERE);

			boolean bindStatus = false;

			if (status.isEmpty()) {
				sb.append(_FINDER_COLUMN_STATUS_STATUS_3);
			}
			else {
				bindStatus = true;

				sb.append(_FINDER_COLUMN_STATUS_STATUS_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindStatus) {
					queryPos.add(status);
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

	private static final String _FINDER_COLUMN_STATUS_STATUS_2 =
		"userPolicy.status = ?";

	private static final String _FINDER_COLUMN_STATUS_STATUS_3 =
		"(userPolicy.status IS NULL OR userPolicy.status = '')";

	public UserPolicyPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");

		setDBColumnNames(dbColumnNames);

		setModelClass(UserPolicy.class);

		setModelImplClass(UserPolicyImpl.class);
		setModelPKClass(long.class);

		setTable(UserPolicyTable.INSTANCE);
	}

	/**
	 * Caches the user policy in the entity cache if it is enabled.
	 *
	 * @param userPolicy the user policy
	 */
	@Override
	public void cacheResult(UserPolicy userPolicy) {
		entityCache.putResult(
			UserPolicyImpl.class, userPolicy.getPrimaryKey(), userPolicy);

		finderCache.putResult(
			_finderPathFetchByPolicyNumber,
			new Object[] {userPolicy.getPolicyNumber()}, userPolicy);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the user policies in the entity cache if it is enabled.
	 *
	 * @param userPolicies the user policies
	 */
	@Override
	public void cacheResult(List<UserPolicy> userPolicies) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (userPolicies.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (UserPolicy userPolicy : userPolicies) {
			if (entityCache.getResult(
					UserPolicyImpl.class, userPolicy.getPrimaryKey()) == null) {

				cacheResult(userPolicy);
			}
		}
	}

	/**
	 * Clears the cache for all user policies.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(UserPolicyImpl.class);

		finderCache.clearCache(UserPolicyImpl.class);
	}

	/**
	 * Clears the cache for the user policy.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(UserPolicy userPolicy) {
		entityCache.removeResult(UserPolicyImpl.class, userPolicy);
	}

	@Override
	public void clearCache(List<UserPolicy> userPolicies) {
		for (UserPolicy userPolicy : userPolicies) {
			entityCache.removeResult(UserPolicyImpl.class, userPolicy);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(UserPolicyImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(UserPolicyImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		UserPolicyModelImpl userPolicyModelImpl) {

		Object[] args = new Object[] {userPolicyModelImpl.getPolicyNumber()};

		finderCache.putResult(
			_finderPathFetchByPolicyNumber, args, userPolicyModelImpl);
	}

	/**
	 * Creates a new user policy with the primary key. Does not add the user policy to the database.
	 *
	 * @param userPolicyId the primary key for the new user policy
	 * @return the new user policy
	 */
	@Override
	public UserPolicy create(long userPolicyId) {
		UserPolicy userPolicy = new UserPolicyImpl();

		userPolicy.setNew(true);
		userPolicy.setPrimaryKey(userPolicyId);

		String uuid = PortalUUIDUtil.generate();

		userPolicy.setUuid(uuid);

		return userPolicy;
	}

	/**
	 * Removes the user policy with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy that was removed
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	@Override
	public UserPolicy remove(long userPolicyId)
		throws NoSuchUserPolicyException {

		return remove((Serializable)userPolicyId);
	}

	/**
	 * Removes the user policy with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the user policy
	 * @return the user policy that was removed
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	@Override
	public UserPolicy remove(Serializable primaryKey)
		throws NoSuchUserPolicyException {

		Session session = null;

		try {
			session = openSession();

			UserPolicy userPolicy = (UserPolicy)session.get(
				UserPolicyImpl.class, primaryKey);

			if (userPolicy == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchUserPolicyException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(userPolicy);
		}
		catch (NoSuchUserPolicyException noSuchEntityException) {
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
	protected UserPolicy removeImpl(UserPolicy userPolicy) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(userPolicy)) {
				userPolicy = (UserPolicy)session.get(
					UserPolicyImpl.class, userPolicy.getPrimaryKeyObj());
			}

			if (userPolicy != null) {
				session.delete(userPolicy);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (userPolicy != null) {
			clearCache(userPolicy);
		}

		return userPolicy;
	}

	@Override
	public UserPolicy updateImpl(UserPolicy userPolicy) {
		boolean isNew = userPolicy.isNew();

		if (!(userPolicy instanceof UserPolicyModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(userPolicy.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(userPolicy);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in userPolicy proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom UserPolicy implementation " +
					userPolicy.getClass());
		}

		UserPolicyModelImpl userPolicyModelImpl =
			(UserPolicyModelImpl)userPolicy;

		if (Validator.isNull(userPolicy.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			userPolicy.setUuid(uuid);
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(userPolicy);
			}
			else {
				userPolicy = (UserPolicy)session.merge(userPolicy);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			UserPolicyImpl.class, userPolicyModelImpl, false, true);

		cacheUniqueFindersCache(userPolicyModelImpl);

		if (isNew) {
			userPolicy.setNew(false);
		}

		userPolicy.resetOriginalValues();

		return userPolicy;
	}

	/**
	 * Returns the user policy with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the user policy
	 * @return the user policy
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	@Override
	public UserPolicy findByPrimaryKey(Serializable primaryKey)
		throws NoSuchUserPolicyException {

		UserPolicy userPolicy = fetchByPrimaryKey(primaryKey);

		if (userPolicy == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchUserPolicyException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return userPolicy;
	}

	/**
	 * Returns the user policy with the primary key or throws a <code>NoSuchUserPolicyException</code> if it could not be found.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy
	 * @throws NoSuchUserPolicyException if a user policy with the primary key could not be found
	 */
	@Override
	public UserPolicy findByPrimaryKey(long userPolicyId)
		throws NoSuchUserPolicyException {

		return findByPrimaryKey((Serializable)userPolicyId);
	}

	/**
	 * Returns the user policy with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param userPolicyId the primary key of the user policy
	 * @return the user policy, or <code>null</code> if a user policy with the primary key could not be found
	 */
	@Override
	public UserPolicy fetchByPrimaryKey(long userPolicyId) {
		return fetchByPrimaryKey((Serializable)userPolicyId);
	}

	/**
	 * Returns all the user policies.
	 *
	 * @return the user policies
	 */
	@Override
	public List<UserPolicy> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the user policies.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @return the range of user policies
	 */
	@Override
	public List<UserPolicy> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the user policies.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of user policies
	 */
	@Override
	public List<UserPolicy> findAll(
		int start, int end, OrderByComparator<UserPolicy> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the user policies.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>UserPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of user policies
	 * @param end the upper bound of the range of user policies (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of user policies
	 */
	@Override
	public List<UserPolicy> findAll(
		int start, int end, OrderByComparator<UserPolicy> orderByComparator,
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

		List<UserPolicy> list = null;

		if (useFinderCache) {
			list = (List<UserPolicy>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_USERPOLICY);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_USERPOLICY;

				sql = sql.concat(UserPolicyModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<UserPolicy>)QueryUtil.list(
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
	 * Removes all the user policies from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (UserPolicy userPolicy : findAll()) {
			remove(userPolicy);
		}
	}

	/**
	 * Returns the number of user policies.
	 *
	 * @return the number of user policies
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_USERPOLICY);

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
		return "userPolicyId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_USERPOLICY;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return UserPolicyModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the user policy persistence.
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

		_finderPathWithPaginationFindByUserId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUserId",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"userId"}, true);

		_finderPathWithoutPaginationFindByUserId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUserId",
			new String[] {Long.class.getName()}, new String[] {"userId"}, true);

		_finderPathCountByUserId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserId",
			new String[] {Long.class.getName()}, new String[] {"userId"},
			false);

		_finderPathFetchByPolicyNumber = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchByPolicyNumber",
			new String[] {String.class.getName()},
			new String[] {"policyNumber"}, true);

		_finderPathWithPaginationFindByStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByStatus",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"status"}, true);

		_finderPathWithoutPaginationFindByStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			true);

		_finderPathCountByStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByStatus",
			new String[] {String.class.getName()}, new String[] {"status"},
			false);

		UserPolicyUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		UserPolicyUtil.setPersistence(null);

		entityCache.removeCache(UserPolicyImpl.class.getName());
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

	private static final String _SQL_SELECT_USERPOLICY =
		"SELECT userPolicy FROM UserPolicy userPolicy";

	private static final String _SQL_SELECT_USERPOLICY_WHERE =
		"SELECT userPolicy FROM UserPolicy userPolicy WHERE ";

	private static final String _SQL_COUNT_USERPOLICY =
		"SELECT COUNT(userPolicy) FROM UserPolicy userPolicy";

	private static final String _SQL_COUNT_USERPOLICY_WHERE =
		"SELECT COUNT(userPolicy) FROM UserPolicy userPolicy WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "userPolicy.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No UserPolicy exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No UserPolicy exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		UserPolicyPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:1497684495