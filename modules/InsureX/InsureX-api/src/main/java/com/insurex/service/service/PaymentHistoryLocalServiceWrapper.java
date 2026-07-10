/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link PaymentHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentHistoryLocalService
 * @generated
 */
public class PaymentHistoryLocalServiceWrapper
	implements PaymentHistoryLocalService,
			   ServiceWrapper<PaymentHistoryLocalService> {

	public PaymentHistoryLocalServiceWrapper() {
		this(null);
	}

	public PaymentHistoryLocalServiceWrapper(
		PaymentHistoryLocalService paymentHistoryLocalService) {

		_paymentHistoryLocalService = paymentHistoryLocalService;
	}

	/**
	 * Adds the payment history to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PaymentHistoryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param paymentHistory the payment history
	 * @return the payment history that was added
	 */
	@Override
	public com.insurex.service.model.PaymentHistory addPaymentHistory(
		com.insurex.service.model.PaymentHistory paymentHistory) {

		return _paymentHistoryLocalService.addPaymentHistory(paymentHistory);
	}

	/**
	 * Creates a new payment history with the primary key. Does not add the payment history to the database.
	 *
	 * @param paymentId the primary key for the new payment history
	 * @return the new payment history
	 */
	@Override
	public com.insurex.service.model.PaymentHistory createPaymentHistory(
		long paymentId) {

		return _paymentHistoryLocalService.createPaymentHistory(paymentId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _paymentHistoryLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the payment history with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PaymentHistoryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history that was removed
	 * @throws PortalException if a payment history with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.PaymentHistory deletePaymentHistory(
			long paymentId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _paymentHistoryLocalService.deletePaymentHistory(paymentId);
	}

	/**
	 * Deletes the payment history from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PaymentHistoryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param paymentHistory the payment history
	 * @return the payment history that was removed
	 */
	@Override
	public com.insurex.service.model.PaymentHistory deletePaymentHistory(
		com.insurex.service.model.PaymentHistory paymentHistory) {

		return _paymentHistoryLocalService.deletePaymentHistory(paymentHistory);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _paymentHistoryLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _paymentHistoryLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _paymentHistoryLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _paymentHistoryLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _paymentHistoryLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _paymentHistoryLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.insurex.service.model.impl.PaymentHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _paymentHistoryLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _paymentHistoryLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _paymentHistoryLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.insurex.service.model.PaymentHistory fetchPaymentHistory(
		long paymentId) {

		return _paymentHistoryLocalService.fetchPaymentHistory(paymentId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _paymentHistoryLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _paymentHistoryLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _paymentHistoryLocalService.getOSGiServiceIdentifier();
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
	@Override
	public java.util.List<com.insurex.service.model.PaymentHistory>
		getPaymentHistories(int start, int end) {

		return _paymentHistoryLocalService.getPaymentHistories(start, end);
	}

	/**
	 * Returns the number of payment histories.
	 *
	 * @return the number of payment histories
	 */
	@Override
	public int getPaymentHistoriesCount() {
		return _paymentHistoryLocalService.getPaymentHistoriesCount();
	}

	/**
	 * Returns the payment history with the primary key.
	 *
	 * @param paymentId the primary key of the payment history
	 * @return the payment history
	 * @throws PortalException if a payment history with the primary key could not be found
	 */
	@Override
	public com.insurex.service.model.PaymentHistory getPaymentHistory(
			long paymentId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _paymentHistoryLocalService.getPaymentHistory(paymentId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _paymentHistoryLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the payment history in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect PaymentHistoryLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param paymentHistory the payment history
	 * @return the payment history that was updated
	 */
	@Override
	public com.insurex.service.model.PaymentHistory updatePaymentHistory(
		com.insurex.service.model.PaymentHistory paymentHistory) {

		return _paymentHistoryLocalService.updatePaymentHistory(paymentHistory);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _paymentHistoryLocalService.getBasePersistence();
	}

	@Override
	public PaymentHistoryLocalService getWrappedService() {
		return _paymentHistoryLocalService;
	}

	@Override
	public void setWrappedService(
		PaymentHistoryLocalService paymentHistoryLocalService) {

		_paymentHistoryLocalService = paymentHistoryLocalService;
	}

	private PaymentHistoryLocalService _paymentHistoryLocalService;

}
// LIFERAY-SERVICE-BUILDER-HASH:178772001