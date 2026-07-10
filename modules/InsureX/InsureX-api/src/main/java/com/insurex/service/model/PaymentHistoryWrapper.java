/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link PaymentHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentHistory
 * @generated
 */
public class PaymentHistoryWrapper
	extends BaseModelWrapper<PaymentHistory>
	implements ModelWrapper<PaymentHistory>, PaymentHistory {

	public PaymentHistoryWrapper(PaymentHistory paymentHistory) {
		super(paymentHistory);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("paymentId", getPaymentId());
		attributes.put("userId", getUserId());
		attributes.put("userPolicyId", getUserPolicyId());
		attributes.put("transactionId", getTransactionId());
		attributes.put("amountPaid", getAmountPaid());
		attributes.put("paymentDate", getPaymentDate());
		attributes.put("paymentMethod", getPaymentMethod());
		attributes.put("paymentStatus", getPaymentStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long paymentId = (Long)attributes.get("paymentId");

		if (paymentId != null) {
			setPaymentId(paymentId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		Long userPolicyId = (Long)attributes.get("userPolicyId");

		if (userPolicyId != null) {
			setUserPolicyId(userPolicyId);
		}

		String transactionId = (String)attributes.get("transactionId");

		if (transactionId != null) {
			setTransactionId(transactionId);
		}

		Double amountPaid = (Double)attributes.get("amountPaid");

		if (amountPaid != null) {
			setAmountPaid(amountPaid);
		}

		Date paymentDate = (Date)attributes.get("paymentDate");

		if (paymentDate != null) {
			setPaymentDate(paymentDate);
		}

		String paymentMethod = (String)attributes.get("paymentMethod");

		if (paymentMethod != null) {
			setPaymentMethod(paymentMethod);
		}

		String paymentStatus = (String)attributes.get("paymentStatus");

		if (paymentStatus != null) {
			setPaymentStatus(paymentStatus);
		}
	}

	@Override
	public PaymentHistory cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the amount paid of this payment history.
	 *
	 * @return the amount paid of this payment history
	 */
	@Override
	public double getAmountPaid() {
		return model.getAmountPaid();
	}

	/**
	 * Returns the payment date of this payment history.
	 *
	 * @return the payment date of this payment history
	 */
	@Override
	public Date getPaymentDate() {
		return model.getPaymentDate();
	}

	/**
	 * Returns the payment ID of this payment history.
	 *
	 * @return the payment ID of this payment history
	 */
	@Override
	public long getPaymentId() {
		return model.getPaymentId();
	}

	/**
	 * Returns the payment method of this payment history.
	 *
	 * @return the payment method of this payment history
	 */
	@Override
	public String getPaymentMethod() {
		return model.getPaymentMethod();
	}

	/**
	 * Returns the payment status of this payment history.
	 *
	 * @return the payment status of this payment history
	 */
	@Override
	public String getPaymentStatus() {
		return model.getPaymentStatus();
	}

	/**
	 * Returns the primary key of this payment history.
	 *
	 * @return the primary key of this payment history
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the transaction ID of this payment history.
	 *
	 * @return the transaction ID of this payment history
	 */
	@Override
	public String getTransactionId() {
		return model.getTransactionId();
	}

	/**
	 * Returns the user ID of this payment history.
	 *
	 * @return the user ID of this payment history
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user policy ID of this payment history.
	 *
	 * @return the user policy ID of this payment history
	 */
	@Override
	public long getUserPolicyId() {
		return model.getUserPolicyId();
	}

	/**
	 * Returns the user uuid of this payment history.
	 *
	 * @return the user uuid of this payment history
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the uuid of this payment history.
	 *
	 * @return the uuid of this payment history
	 */
	@Override
	public String getUuid() {
		return model.getUuid();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the amount paid of this payment history.
	 *
	 * @param amountPaid the amount paid of this payment history
	 */
	@Override
	public void setAmountPaid(double amountPaid) {
		model.setAmountPaid(amountPaid);
	}

	/**
	 * Sets the payment date of this payment history.
	 *
	 * @param paymentDate the payment date of this payment history
	 */
	@Override
	public void setPaymentDate(Date paymentDate) {
		model.setPaymentDate(paymentDate);
	}

	/**
	 * Sets the payment ID of this payment history.
	 *
	 * @param paymentId the payment ID of this payment history
	 */
	@Override
	public void setPaymentId(long paymentId) {
		model.setPaymentId(paymentId);
	}

	/**
	 * Sets the payment method of this payment history.
	 *
	 * @param paymentMethod the payment method of this payment history
	 */
	@Override
	public void setPaymentMethod(String paymentMethod) {
		model.setPaymentMethod(paymentMethod);
	}

	/**
	 * Sets the payment status of this payment history.
	 *
	 * @param paymentStatus the payment status of this payment history
	 */
	@Override
	public void setPaymentStatus(String paymentStatus) {
		model.setPaymentStatus(paymentStatus);
	}

	/**
	 * Sets the primary key of this payment history.
	 *
	 * @param primaryKey the primary key of this payment history
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the transaction ID of this payment history.
	 *
	 * @param transactionId the transaction ID of this payment history
	 */
	@Override
	public void setTransactionId(String transactionId) {
		model.setTransactionId(transactionId);
	}

	/**
	 * Sets the user ID of this payment history.
	 *
	 * @param userId the user ID of this payment history
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user policy ID of this payment history.
	 *
	 * @param userPolicyId the user policy ID of this payment history
	 */
	@Override
	public void setUserPolicyId(long userPolicyId) {
		model.setUserPolicyId(userPolicyId);
	}

	/**
	 * Sets the user uuid of this payment history.
	 *
	 * @param userUuid the user uuid of this payment history
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the uuid of this payment history.
	 *
	 * @param uuid the uuid of this payment history
	 */
	@Override
	public void setUuid(String uuid) {
		model.setUuid(uuid);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected PaymentHistoryWrapper wrap(PaymentHistory paymentHistory) {
		return new PaymentHistoryWrapper(paymentHistory);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-1331427449