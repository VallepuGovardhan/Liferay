/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence;

import com.insurex.service.model.PaymentHistory;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the payment history service. This utility wraps <code>com.insurex.service.service.persistence.impl.PaymentHistoryPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentHistoryPersistence
 * @generated
 */
public class PaymentHistoryUtil {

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
	public static void clearCache(PaymentHistory paymentHistory) {
		getPersistence().clearCache(paymentHistory);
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
	public static Map<Serializable, PaymentHistory> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<PaymentHistory> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<PaymentHistory> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<PaymentHistory> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static PaymentHistory update(PaymentHistory paymentHistory) {
		return getPersistence().update(paymentHistory);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static PaymentHistory update(
		PaymentHistory paymentHistory, ServiceContext serviceContext) {

		return getPersistence().update(paymentHistory, serviceContext);
	}

	/**
	 * Returns all the payment histories where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching payment histories
	 */
	public static List<PaymentHistory> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the payment histories where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @return the range of matching payment histories
	 */
	public static List<PaymentHistory> findByUuid(
		String uuid, int start, int end) {

		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the payment histories where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching payment histories
	 */
	public static List<PaymentHistory> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the payment histories where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching payment histories
	 */
	public static List<PaymentHistory> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first payment history in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history
	 * @throws NoSuchPaymentHistoryException if a matching payment history could not be found
	 */
	public static PaymentHistory findByUuid_First(
			String uuid, OrderByComparator<PaymentHistory> orderByComparator)
		throws com.insurex.service.exception.NoSuchPaymentHistoryException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first payment history in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	public static PaymentHistory fetchByUuid_First(
		String uuid, OrderByComparator<PaymentHistory> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Removes all the payment histories where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of payment histories where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching payment histories
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the payment histories where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @return the matching payment histories
	 */
	public static List<PaymentHistory> findByUserPolicyId(long userPolicyId) {
		return getPersistence().findByUserPolicyId(userPolicyId);
	}

	/**
	 * Returns a range of all the payment histories where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @return the range of matching payment histories
	 */
	public static List<PaymentHistory> findByUserPolicyId(
		long userPolicyId, int start, int end) {

		return getPersistence().findByUserPolicyId(userPolicyId, start, end);
	}

	/**
	 * Returns an ordered range of all the payment histories where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching payment histories
	 */
	public static List<PaymentHistory> findByUserPolicyId(
		long userPolicyId, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return getPersistence().findByUserPolicyId(
			userPolicyId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the payment histories where userPolicyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param userPolicyId the user policy ID
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching payment histories
	 */
	public static List<PaymentHistory> findByUserPolicyId(
		long userPolicyId, int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUserPolicyId(
			userPolicyId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first payment history in the ordered set where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history
	 * @throws NoSuchPaymentHistoryException if a matching payment history could not be found
	 */
	public static PaymentHistory findByUserPolicyId_First(
			long userPolicyId,
			OrderByComparator<PaymentHistory> orderByComparator)
		throws com.insurex.service.exception.NoSuchPaymentHistoryException {

		return getPersistence().findByUserPolicyId_First(
			userPolicyId, orderByComparator);
	}

	/**
	 * Returns the first payment history in the ordered set where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	public static PaymentHistory fetchByUserPolicyId_First(
		long userPolicyId,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return getPersistence().fetchByUserPolicyId_First(
			userPolicyId, orderByComparator);
	}

	/**
	 * Removes all the payment histories where userPolicyId = &#63; from the database.
	 *
	 * @param userPolicyId the user policy ID
	 */
	public static void removeByUserPolicyId(long userPolicyId) {
		getPersistence().removeByUserPolicyId(userPolicyId);
	}

	/**
	 * Returns the number of payment histories where userPolicyId = &#63;.
	 *
	 * @param userPolicyId the user policy ID
	 * @return the number of matching payment histories
	 */
	public static int countByUserPolicyId(long userPolicyId) {
		return getPersistence().countByUserPolicyId(userPolicyId);
	}

	/**
	 * Returns the payment history where transactionId = &#63; or throws a <code>NoSuchPaymentHistoryException</code> if it could not be found.
	 *
	 * @param transactionId the transaction ID
	 * @return the matching payment history
	 * @throws NoSuchPaymentHistoryException if a matching payment history could not be found
	 */
	public static PaymentHistory findByTransactionId(String transactionId)
		throws com.insurex.service.exception.NoSuchPaymentHistoryException {

		return getPersistence().findByTransactionId(transactionId);
	}

	/**
	 * Returns the payment history where transactionId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param transactionId the transaction ID
	 * @return the matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	public static PaymentHistory fetchByTransactionId(String transactionId) {
		return getPersistence().fetchByTransactionId(transactionId);
	}

	/**
	 * Returns the payment history where transactionId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param transactionId the transaction ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching payment history, or <code>null</code> if a matching payment history could not be found
	 */
	public static PaymentHistory fetchByTransactionId(
		String transactionId, boolean useFinderCache) {

		return getPersistence().fetchByTransactionId(
			transactionId, useFinderCache);
	}

	/**
	 * Removes the payment history where transactionId = &#63; from the database.
	 *
	 * @param transactionId the transaction ID
	 * @return the payment history that was removed
	 */
	public static PaymentHistory removeByTransactionId(String transactionId)
		throws com.insurex.service.exception.NoSuchPaymentHistoryException {

		return getPersistence().removeByTransactionId(transactionId);
	}

	/**
	 * Returns the number of payment histories where transactionId = &#63;.
	 *
	 * @param transactionId the transaction ID
	 * @return the number of matching payment histories
	 */
	public static int countByTransactionId(String transactionId) {
		return getPersistence().countByTransactionId(transactionId);
	}

	/**
	 * Caches the payment history in the entity cache if it is enabled.
	 *
	 * @param paymentHistory the payment history
	 */
	public static void cacheResult(PaymentHistory paymentHistory) {
		getPersistence().cacheResult(paymentHistory);
	}

	/**
	 * Caches the payment histories in the entity cache if it is enabled.
	 *
	 * @param paymentHistories the payment histories
	 */
	public static void cacheResult(List<PaymentHistory> paymentHistories) {
		getPersistence().cacheResult(paymentHistories);
	}

	/**
	 * Creates a new payment history with the primary key. Does not add the payment history to the database.
	 *
	 * @param paymentId the primary key for the new payment history
	 * @return the new payment history
	 */
	public static PaymentHistory create(long paymentId) {
		return getPersistence().create(paymentId);
	}

	/**
	 * Removes the payment history with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history that was removed
	 * @throws NoSuchPaymentHistoryException if a payment history with the primary key could not be found
	 */
	public static PaymentHistory remove(long paymentId)
		throws com.insurex.service.exception.NoSuchPaymentHistoryException {

		return getPersistence().remove(paymentId);
	}

	public static PaymentHistory updateImpl(PaymentHistory paymentHistory) {
		return getPersistence().updateImpl(paymentHistory);
	}

	/**
	 * Returns the payment history with the primary key or throws a <code>NoSuchPaymentHistoryException</code> if it could not be found.
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history
	 * @throws NoSuchPaymentHistoryException if a payment history with the primary key could not be found
	 */
	public static PaymentHistory findByPrimaryKey(long paymentId)
		throws com.insurex.service.exception.NoSuchPaymentHistoryException {

		return getPersistence().findByPrimaryKey(paymentId);
	}

	/**
	 * Returns the payment history with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history, or <code>null</code> if a payment history with the primary key could not be found
	 */
	public static PaymentHistory fetchByPrimaryKey(long paymentId) {
		return getPersistence().fetchByPrimaryKey(paymentId);
	}

	/**
	 * Returns all the payment histories.
	 *
	 * @return the payment histories
	 */
	public static List<PaymentHistory> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the payment histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @return the range of payment histories
	 */
	public static List<PaymentHistory> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the payment histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of payment histories
	 */
	public static List<PaymentHistory> findAll(
		int start, int end,
		OrderByComparator<PaymentHistory> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the payment histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of payment histories
	 * @param end the upper bound of the range of payment histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of payment histories
	 */
	public static List<PaymentHistory> findAll(
		int start, int end, OrderByComparator<PaymentHistory> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the payment histories from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of payment histories.
	 *
	 * @return the number of payment histories
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static PaymentHistoryPersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(PaymentHistoryPersistence persistence) {
		_persistence = persistence;
	}

	private static volatile PaymentHistoryPersistence _persistence;

}
// LIFERAY-SERVICE-BUILDER-HASH:2075769031