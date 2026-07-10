/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.impl;

import com.insurex.service.exception.NoSuchPaymentHistoryException;
import com.insurex.service.model.PaymentHistory;
import com.insurex.service.model.PaymentHistoryTable;
import com.insurex.service.model.impl.PaymentHistoryImpl;
import com.insurex.service.model.impl.PaymentHistoryModelImpl;
import com.insurex.service.service.persistence.PaymentHistoryPersistence;
import com.insurex.service.service.persistence.PaymentHistoryUtil;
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
 * The persistence implementation for the payment history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = PaymentHistoryPersistence.class)
public class PaymentHistoryPersistenceImpl
	extends BasePersistenceImpl<PaymentHistory>
	implements PaymentHistoryPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>PaymentHistoryUtil</code> to access the payment history persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		PaymentHistoryImpl.class.getName();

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
	 * Returns all the payment histories where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the payment histories where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @return the range of matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
	}

	/**
	 * Returns an ordered range of all the payment histories where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the payment histories where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator,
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

		List<PaymentHistory> list = null;

		if (useFinderCache) {
			list = (List<PaymentHistory>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (PaymentHistory paymentHistory : list) {
					if (!uuid.equals(paymentHistory.getUuid())) {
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

			sb.append(_SQL_SELECT_PAYMENTHISTORY_WHERE);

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
				sb.append(PaymentHistoryModelImpl.ORDER_BY_JPQL);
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

				list = (List<PaymentHistory>)QueryUtil.list(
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
	 * Returns the first payment history in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history
	 * @throws NoSuchPaymentHistoryException if a matching payment history could not be found
	 */
	@Override
	public PaymentHistory findByUuid_First(
			String uuid, OrderByComparator<PaymentHistory> orderByComparator)
		throws NoSuchPaymentHistoryException {

		PaymentHistory paymentHistory = fetchByUuid_First(
			uuid, orderByComparator);

		if (paymentHistory != null) {
			return paymentHistory;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchPaymentHistoryException(sb.toString());
	}

	/**
	 * Returns the first payment history in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	@Override
	public PaymentHistory fetchByUuid_First(
		String uuid, OrderByComparator<PaymentHistory> orderByComparator) {

		List<PaymentHistory> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the payment histories where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (PaymentHistory paymentHistory :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(paymentHistory);
		}
	}

	/**
	 * Returns the number of payment histories where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching payment histories
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_PAYMENTHISTORY_WHERE);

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
		"paymentHistory.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(paymentHistory.uuid IS NULL OR paymentHistory.uuid = '')";

	private FinderPath _finderPathWithPaginationFindByUserPolicyId;
	private FinderPath _finderPathWithoutPaginationFindByUserPolicyId;
	private FinderPath _finderPathCountByUserPolicyId;

	/**
	 * Returns all the payment histories where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @return the matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUserPolicyId(long userPolicyId) {
		return findByUserPolicyId(
			userPolicyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the payment histories where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @return the range of matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUserPolicyId(
		long userPolicyId, int start, int end) {

		return findByUserPolicyId(userPolicyId, start, end, null);
	}

	/**
	 * Returns an ordered range of all the payment histories where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUserPolicyId(
		long userPolicyId, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return findByUserPolicyId(
			userPolicyId, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the payment histories where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching payment histories
	 */
	@Override
	public List<PaymentHistory> findByUserPolicyId(
		long userPolicyId, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUserPolicyId;
				finderArgs = new Object[] {userPolicyId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUserPolicyId;
			finderArgs = new Object[] {
				userPolicyId, start, end, orderByComparator
			};
		}

		List<PaymentHistory> list = null;

		if (useFinderCache) {
			list = (List<PaymentHistory>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (PaymentHistory paymentHistory : list) {
					if (userPolicyId != paymentHistory.getUserPolicyId()) {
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

			sb.append(_SQL_SELECT_PAYMENTHISTORY_WHERE);

			sb.append(_FINDER_COLUMN_USERPOLICYID_USERPOLICYID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(PaymentHistoryModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(userPolicyId);

				list = (List<PaymentHistory>)QueryUtil.list(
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
	 * Returns the first payment history in the ordered set where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history
	 * @throws NoSuchPaymentHistoryException if a matching payment history could not be found
	 */
	@Override
	public PaymentHistory findByUserPolicyId_First(
			long userPolicyId,
			OrderByComparator<PaymentHistory> orderByComparator)
		throws NoSuchPaymentHistoryException {

		PaymentHistory paymentHistory = fetchByUserPolicyId_First(
			userPolicyId, orderByComparator);

		if (paymentHistory != null) {
			return paymentHistory;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("userPolicyId=");
		sb.append(userPolicyId);

		sb.append("}");

		throw new NoSuchPaymentHistoryException(sb.toString());
	}

	/**
	 * Returns the first payment history in the ordered set where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	@Override
	public PaymentHistory fetchByUserPolicyId_First(
		long userPolicyId,
		OrderByComparator<PaymentHistory> orderByComparator) {

		List<PaymentHistory> list = findByUserPolicyId(
			userPolicyId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the payment histories where userPolicyId = &#63; from the database.
	 *
	 * @param userPolicyId the user policy ID
	 */
	@Override
	public void removeByUserPolicyId(long userPolicyId) {
		for (PaymentHistory paymentHistory :
				findByUserPolicyId(
					userPolicyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(paymentHistory);
		}
	}

	/**
	 * Returns the number of payment histories where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @return the number of matching payment histories
	 */
	@Override
	public int countByUserPolicyId(long userPolicyId) {
		FinderPath finderPath = _finderPathCountByUserPolicyId;

		Object[] finderArgs = new Object[] {userPolicyId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_PAYMENTHISTORY_WHERE);

			sb.append(_FINDER_COLUMN_USERPOLICYID_USERPOLICYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(userPolicyId);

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

	private static final String _FINDER_COLUMN_USERPOLICYID_USERPOLICYID_2 =
		"paymentHistory.userPolicyId = ?";

	private FinderPath _finderPathFetchByTransactionId;

	/**
	 * Returns the payment history where transactionId = &#63; or throws a <code>NoSuchPaymentHistoryException</code> if it could not be found.
	 *
	 * @param transactionId the transaction ID
	 * @return the matching payment history
	 * @throws NoSuchPaymentHistoryException if a matching payment history could not be found
	 */
	@Override
	public PaymentHistory findByTransactionId(String transactionId)
		throws NoSuchPaymentHistoryException {

		PaymentHistory paymentHistory = fetchByTransactionId(transactionId);

		if (paymentHistory == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("transactionId=");
			sb.append(transactionId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchPaymentHistoryException(sb.toString());
		}

		return paymentHistory;
	}

	/**
	 * Returns the payment history where transactionId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param transactionId the transaction ID
	 * @return the matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	@Override
	public PaymentHistory fetchByTransactionId(String transactionId) {
		return fetchByTransactionId(transactionId, true);
	}

	/**
	 * Returns the payment history where transactionId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param transactionId the transaction ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	@Override
	public PaymentHistory fetchByTransactionId(
		String transactionId, boolean useFinderCache) {

		transactionId = Objects.toString(transactionId, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {transactionId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchByTransactionId, finderArgs, this);
		}

		if (result instanceof PaymentHistory) {
			PaymentHistory paymentHistory = (PaymentHistory)result;

			if (!Objects.equals(
					transactionId, paymentHistory.getTransactionId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_PAYMENTHISTORY_WHERE);

			boolean bindTransactionId = false;

			if (transactionId.isEmpty()) {
				sb.append(_FINDER_COLUMN_TRANSACTIONID_TRANSACTIONID_3);
			}
			else {
				bindTransactionId = true;

				sb.append(_FINDER_COLUMN_TRANSACTIONID_TRANSACTIONID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindTransactionId) {
					queryPos.add(transactionId);
				}

				List<PaymentHistory> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchByTransactionId, finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {transactionId};
							}

							_log.warn(
								"PaymentHistoryPersistenceImpl.fetchByTransactionId(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					PaymentHistory paymentHistory = list.get(0);

					result = paymentHistory;

					cacheResult(paymentHistory);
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
			return (PaymentHistory)result;
		}
	}

	/**
	 * Removes the payment history where transactionId = &#63; from the database.
	 *
	 * @param transactionId the transaction ID
	 * @return the payment history that was removed
	 */
	@Override
	public PaymentHistory removeByTransactionId(String transactionId)
		throws NoSuchPaymentHistoryException {

		PaymentHistory paymentHistory = findByTransactionId(transactionId);

		return remove(paymentHistory);
	}

	/**
	 * Returns the number of payment histories where transactionId = &#63;.
	 *
	 * @param transactionId the transaction ID
	 * @return the number of matching payment histories
	 */
	@Override
	public int countByTransactionId(String transactionId) {
		PaymentHistory paymentHistory = fetchByTransactionId(transactionId);

		if (paymentHistory == null) {
			return 0;
		}

		return 1;
	}

	private static final String _FINDER_COLUMN_TRANSACTIONID_TRANSACTIONID_2 =
		"paymentHistory.transactionId = ?";

	private static final String _FINDER_COLUMN_TRANSACTIONID_TRANSACTIONID_3 =
		"(paymentHistory.transactionId IS NULL OR paymentHistory.transactionId = '')";

	public PaymentHistoryPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");

		setDBColumnNames(dbColumnNames);

		setModelClass(PaymentHistory.class);

		setModelImplClass(PaymentHistoryImpl.class);
		setModelPKClass(long.class);

		setTable(PaymentHistoryTable.INSTANCE);
	}

	/**
	 * Caches the payment history in the entity cache if it is enabled.
	 *
	 * @param paymentHistory the payment history
	 */
	@Override
	public void cacheResult(PaymentHistory paymentHistory) {
		entityCache.putResult(
			PaymentHistoryImpl.class, paymentHistory.getPrimaryKey(),
			paymentHistory);

		finderCache.putResult(
			_finderPathFetchByTransactionId,
			new Object[] {paymentHistory.getTransactionId()}, paymentHistory);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the payment histories in the entity cache if it is enabled.
	 *
	 * @param paymentHistories the payment histories
	 */
	@Override
	public void cacheResult(List<PaymentHistory> paymentHistories) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (paymentHistories.size() >
				 _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (PaymentHistory paymentHistory : paymentHistories) {
			if (entityCache.getResult(
					PaymentHistoryImpl.class, paymentHistory.getPrimaryKey()) ==
						null) {

				cacheResult(paymentHistory);
			}
		}
	}

	/**
	 * Clears the cache for all payment histories.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(PaymentHistoryImpl.class);

		finderCache.clearCache(PaymentHistoryImpl.class);
	}

	/**
	 * Clears the cache for the payment history.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(PaymentHistory paymentHistory) {
		entityCache.removeResult(PaymentHistoryImpl.class, paymentHistory);
	}

	@Override
	public void clearCache(List<PaymentHistory> paymentHistories) {
		for (PaymentHistory paymentHistory : paymentHistories) {
			entityCache.removeResult(PaymentHistoryImpl.class, paymentHistory);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(PaymentHistoryImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(PaymentHistoryImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		PaymentHistoryModelImpl paymentHistoryModelImpl) {

		Object[] args = new Object[] {
			paymentHistoryModelImpl.getTransactionId()
		};

		finderCache.putResult(
			_finderPathFetchByTransactionId, args, paymentHistoryModelImpl);
	}

	/**
	 * Creates a new payment history with the primary key. Does not add the payment history to the database.
	 *
	 * @param paymentId the primary key for the new payment history
	 * @return the new payment history
	 */
	@Override
	public PaymentHistory create(long paymentId) {
		PaymentHistory paymentHistory = new PaymentHistoryImpl();

		paymentHistory.setNew(true);
		paymentHistory.setPrimaryKey(paymentId);

		String uuid = PortalUUIDUtil.generate();

		paymentHistory.setUuid(uuid);

		return paymentHistory;
	}

	/**
	 * Removes the payment history with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history that was removed
	 * @throws NoSuchPaymentHistoryException if a payment history with the primary key could not be found
	 */
	@Override
	public PaymentHistory remove(long paymentId)
		throws NoSuchPaymentHistoryException {

		return remove((Serializable)paymentId);
	}

	/**
	 * Removes the payment history with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the payment history
	 * @return the payment history that was removed
	 * @throws NoSuchPaymentHistoryException if a payment history with the primary key could not be found
	 */
	@Override
	public PaymentHistory remove(Serializable primaryKey)
		throws NoSuchPaymentHistoryException {

		Session session = null;

		try {
			session = openSession();

			PaymentHistory paymentHistory = (PaymentHistory)session.get(
				PaymentHistoryImpl.class, primaryKey);

			if (paymentHistory == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchPaymentHistoryException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(paymentHistory);
		}
		catch (NoSuchPaymentHistoryException noSuchEntityException) {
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
	protected PaymentHistory removeImpl(PaymentHistory paymentHistory) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(paymentHistory)) {
				paymentHistory = (PaymentHistory)session.get(
					PaymentHistoryImpl.class,
					paymentHistory.getPrimaryKeyObj());
			}

			if (paymentHistory != null) {
				session.delete(paymentHistory);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (paymentHistory != null) {
			clearCache(paymentHistory);
		}

		return paymentHistory;
	}

	@Override
	public PaymentHistory updateImpl(PaymentHistory paymentHistory) {
		boolean isNew = paymentHistory.isNew();

		if (!(paymentHistory instanceof PaymentHistoryModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(paymentHistory.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					paymentHistory);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in paymentHistory proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom PaymentHistory implementation " +
					paymentHistory.getClass());
		}

		PaymentHistoryModelImpl paymentHistoryModelImpl =
			(PaymentHistoryModelImpl)paymentHistory;

		if (Validator.isNull(paymentHistory.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			paymentHistory.setUuid(uuid);
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(paymentHistory);
			}
			else {
				paymentHistory = (PaymentHistory)session.merge(paymentHistory);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			PaymentHistoryImpl.class, paymentHistoryModelImpl, false, true);

		cacheUniqueFindersCache(paymentHistoryModelImpl);

		if (isNew) {
			paymentHistory.setNew(false);
		}

		paymentHistory.resetOriginalValues();

		return paymentHistory;
	}

	/**
	 * Returns the payment history with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the payment history
	 * @return the payment history
	 * @throws NoSuchPaymentHistoryException if a payment history with the primary key could not be found
	 */
	@Override
	public PaymentHistory findByPrimaryKey(Serializable primaryKey)
		throws NoSuchPaymentHistoryException {

		PaymentHistory paymentHistory = fetchByPrimaryKey(primaryKey);

		if (paymentHistory == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchPaymentHistoryException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return paymentHistory;
	}

	/**
	 * Returns the payment history with the primary key or throws a <code>NoSuchPaymentHistoryException</code> if it could not be found.
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history
	 * @throws NoSuchPaymentHistoryException if a payment history with the primary key could not be found
	 */
	@Override
	public PaymentHistory findByPrimaryKey(long paymentId)
		throws NoSuchPaymentHistoryException {

		return findByPrimaryKey((Serializable)paymentId);
	}

	/**
	 * Returns the payment history with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history, or <code>null</code> if a payment history with the primary key could not be found
	 */
	@Override
	public PaymentHistory fetchByPrimaryKey(long paymentId) {
		return fetchByPrimaryKey((Serializable)paymentId);
	}

	/**
	 * Returns all the payment histories.
	 *
	 * @return the payment histories
	 */
	@Override
	public List<PaymentHistory> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the payment histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @return the range of payment histories
	 */
	@Override
	public List<PaymentHistory> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the payment histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of payment histories
	 */
	@Override
	public List<PaymentHistory> findAll(
		int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the payment histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of payment histories
	 */
	@Override
	public List<PaymentHistory> findAll(
		int start, int end, OrderByComparator<PaymentHistory> orderByComparator,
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

		List<PaymentHistory> list = null;

		if (useFinderCache) {
			list = (List<PaymentHistory>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_PAYMENTHISTORY);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_PAYMENTHISTORY;

				sql = sql.concat(PaymentHistoryModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<PaymentHistory>)QueryUtil.list(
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
	 * Removes all the payment histories from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (PaymentHistory paymentHistory : findAll()) {
			remove(paymentHistory);
		}
	}

	/**
	 * Returns the number of payment histories.
	 *
	 * @return the number of payment histories
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_PAYMENTHISTORY);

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
		return "paymentId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_PAYMENTHISTORY;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return PaymentHistoryModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the payment history persistence.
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

		_finderPathWithPaginationFindByUserPolicyId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUserPolicyId",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"userPolicyId"}, true);

		_finderPathWithoutPaginationFindByUserPolicyId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUserPolicyId",
			new String[] {Long.class.getName()}, new String[] {"userPolicyId"},
			true);

		_finderPathCountByUserPolicyId = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserPolicyId",
			new String[] {Long.class.getName()}, new String[] {"userPolicyId"},
			false);

		_finderPathFetchByTransactionId = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchByTransactionId",
			new String[] {String.class.getName()},
			new String[] {"transactionId"}, true);

		PaymentHistoryUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		PaymentHistoryUtil.setPersistence(null);

		entityCache.removeCache(PaymentHistoryImpl.class.getName());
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

	private static final String _SQL_SELECT_PAYMENTHISTORY =
		"SELECT paymentHistory FROM PaymentHistory paymentHistory";

	private static final String _SQL_SELECT_PAYMENTHISTORY_WHERE =
		"SELECT paymentHistory FROM PaymentHistory paymentHistory WHERE ";

	private static final String _SQL_COUNT_PAYMENTHISTORY =
		"SELECT COUNT(paymentHistory) FROM PaymentHistory paymentHistory";

	private static final String _SQL_COUNT_PAYMENTHISTORY_WHERE =
		"SELECT COUNT(paymentHistory) FROM PaymentHistory paymentHistory WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "paymentHistory.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No PaymentHistory exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No PaymentHistory exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		PaymentHistoryPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-354680119