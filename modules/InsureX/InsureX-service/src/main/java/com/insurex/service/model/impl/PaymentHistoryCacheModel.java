/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model.impl;

import com.insurex.service.model.PaymentHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing PaymentHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PaymentHistoryCacheModel
	implements CacheModel<PaymentHistory>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof PaymentHistoryCacheModel)) {
			return false;
		}

		PaymentHistoryCacheModel paymentHistoryCacheModel =
			(PaymentHistoryCacheModel)object;

		if (paymentId == paymentHistoryCacheModel.paymentId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, paymentId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(19);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", paymentId=");
		sb.append(paymentId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", userPolicyId=");
		sb.append(userPolicyId);
		sb.append(", transactionId=");
		sb.append(transactionId);
		sb.append(", amountPaid=");
		sb.append(amountPaid);
		sb.append(", paymentDate=");
		sb.append(paymentDate);
		sb.append(", paymentMethod=");
		sb.append(paymentMethod);
		sb.append(", paymentStatus=");
		sb.append(paymentStatus);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public PaymentHistory toEntityModel() {
		PaymentHistoryImpl paymentHistoryImpl = new PaymentHistoryImpl();

		if (uuid == null) {
			paymentHistoryImpl.setUuid("");
		}
		else {
			paymentHistoryImpl.setUuid(uuid);
		}

		paymentHistoryImpl.setPaymentId(paymentId);
		paymentHistoryImpl.setUserId(userId);
		paymentHistoryImpl.setUserPolicyId(userPolicyId);

		if (transactionId == null) {
			paymentHistoryImpl.setTransactionId("");
		}
		else {
			paymentHistoryImpl.setTransactionId(transactionId);
		}

		paymentHistoryImpl.setAmountPaid(amountPaid);

		if (paymentDate == Long.MIN_VALUE) {
			paymentHistoryImpl.setPaymentDate(null);
		}
		else {
			paymentHistoryImpl.setPaymentDate(new Date(paymentDate));
		}

		if (paymentMethod == null) {
			paymentHistoryImpl.setPaymentMethod("");
		}
		else {
			paymentHistoryImpl.setPaymentMethod(paymentMethod);
		}

		if (paymentStatus == null) {
			paymentHistoryImpl.setPaymentStatus("");
		}
		else {
			paymentHistoryImpl.setPaymentStatus(paymentStatus);
		}

		paymentHistoryImpl.resetOriginalValues();

		return paymentHistoryImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		paymentId = objectInput.readLong();

		userId = objectInput.readLong();

		userPolicyId = objectInput.readLong();
		transactionId = objectInput.readUTF();

		amountPaid = objectInput.readDouble();
		paymentDate = objectInput.readLong();
		paymentMethod = objectInput.readUTF();
		paymentStatus = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(paymentId);

		objectOutput.writeLong(userId);

		objectOutput.writeLong(userPolicyId);

		if (transactionId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(transactionId);
		}

		objectOutput.writeDouble(amountPaid);
		objectOutput.writeLong(paymentDate);

		if (paymentMethod == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(paymentMethod);
		}

		if (paymentStatus == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(paymentStatus);
		}
	}

	public String uuid;
	public long paymentId;
	public long userId;
	public long userPolicyId;
	public String transactionId;
	public double amountPaid;
	public long paymentDate;
	public String paymentMethod;
	public String paymentStatus;

}
// LIFERAY-SERVICE-BUILDER-HASH:1959772132