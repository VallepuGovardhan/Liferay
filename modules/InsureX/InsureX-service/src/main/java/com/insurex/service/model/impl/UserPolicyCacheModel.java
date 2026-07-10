/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model.impl;

import com.insurex.service.model.UserPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing UserPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class UserPolicyCacheModel
	implements CacheModel<UserPolicy>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof UserPolicyCacheModel)) {
			return false;
		}

		UserPolicyCacheModel userPolicyCacheModel =
			(UserPolicyCacheModel)object;

		if (userPolicyId == userPolicyCacheModel.userPolicyId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, userPolicyId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(19);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", userPolicyId=");
		sb.append(userPolicyId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", policyMasterId=");
		sb.append(policyMasterId);
		sb.append(", policyNumber=");
		sb.append(policyNumber);
		sb.append(", startDate=");
		sb.append(startDate);
		sb.append(", endDate=");
		sb.append(endDate);
		sb.append(", customPremium=");
		sb.append(customPremium);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public UserPolicy toEntityModel() {
		UserPolicyImpl userPolicyImpl = new UserPolicyImpl();

		if (uuid == null) {
			userPolicyImpl.setUuid("");
		}
		else {
			userPolicyImpl.setUuid(uuid);
		}

		userPolicyImpl.setUserPolicyId(userPolicyId);
		userPolicyImpl.setUserId(userId);
		userPolicyImpl.setPolicyMasterId(policyMasterId);

		if (policyNumber == null) {
			userPolicyImpl.setPolicyNumber("");
		}
		else {
			userPolicyImpl.setPolicyNumber(policyNumber);
		}

		if (startDate == Long.MIN_VALUE) {
			userPolicyImpl.setStartDate(null);
		}
		else {
			userPolicyImpl.setStartDate(new Date(startDate));
		}

		if (endDate == Long.MIN_VALUE) {
			userPolicyImpl.setEndDate(null);
		}
		else {
			userPolicyImpl.setEndDate(new Date(endDate));
		}

		userPolicyImpl.setCustomPremium(customPremium);

		if (status == null) {
			userPolicyImpl.setStatus("");
		}
		else {
			userPolicyImpl.setStatus(status);
		}

		userPolicyImpl.resetOriginalValues();

		return userPolicyImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		userPolicyId = objectInput.readLong();

		userId = objectInput.readLong();

		policyMasterId = objectInput.readLong();
		policyNumber = objectInput.readUTF();
		startDate = objectInput.readLong();
		endDate = objectInput.readLong();

		customPremium = objectInput.readDouble();
		status = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(userPolicyId);

		objectOutput.writeLong(userId);

		objectOutput.writeLong(policyMasterId);

		if (policyNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(policyNumber);
		}

		objectOutput.writeLong(startDate);
		objectOutput.writeLong(endDate);

		objectOutput.writeDouble(customPremium);

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}
	}

	public String uuid;
	public long userPolicyId;
	public long userId;
	public long policyMasterId;
	public String policyNumber;
	public long startDate;
	public long endDate;
	public double customPremium;
	public String status;

}
// LIFERAY-SERVICE-BUILDER-HASH:1194682232