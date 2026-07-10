/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model.impl;

import com.insurex.service.model.CustomerProfile;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing CustomerProfile in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CustomerProfileCacheModel
	implements CacheModel<CustomerProfile>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof CustomerProfileCacheModel)) {
			return false;
		}

		CustomerProfileCacheModel customerProfileCacheModel =
			(CustomerProfileCacheModel)object;

		if (profileId == customerProfileCacheModel.profileId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, profileId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(17);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", profileId=");
		sb.append(profileId);
		sb.append(", companyId=");
		sb.append(companyId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", dateOfBirth=");
		sb.append(dateOfBirth);
		sb.append(", phoneNumber=");
		sb.append(phoneNumber);
		sb.append(", kycStatus=");
		sb.append(kycStatus);
		sb.append(", riskCategory=");
		sb.append(riskCategory);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public CustomerProfile toEntityModel() {
		CustomerProfileImpl customerProfileImpl = new CustomerProfileImpl();

		if (uuid == null) {
			customerProfileImpl.setUuid("");
		}
		else {
			customerProfileImpl.setUuid(uuid);
		}

		customerProfileImpl.setProfileId(profileId);
		customerProfileImpl.setCompanyId(companyId);
		customerProfileImpl.setUserId(userId);

		if (dateOfBirth == Long.MIN_VALUE) {
			customerProfileImpl.setDateOfBirth(null);
		}
		else {
			customerProfileImpl.setDateOfBirth(new Date(dateOfBirth));
		}

		if (phoneNumber == null) {
			customerProfileImpl.setPhoneNumber("");
		}
		else {
			customerProfileImpl.setPhoneNumber(phoneNumber);
		}

		if (kycStatus == null) {
			customerProfileImpl.setKycStatus("");
		}
		else {
			customerProfileImpl.setKycStatus(kycStatus);
		}

		if (riskCategory == null) {
			customerProfileImpl.setRiskCategory("");
		}
		else {
			customerProfileImpl.setRiskCategory(riskCategory);
		}

		customerProfileImpl.resetOriginalValues();

		return customerProfileImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		profileId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		dateOfBirth = objectInput.readLong();
		phoneNumber = objectInput.readUTF();
		kycStatus = objectInput.readUTF();
		riskCategory = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(profileId);

		objectOutput.writeLong(companyId);

		objectOutput.writeLong(userId);
		objectOutput.writeLong(dateOfBirth);

		if (phoneNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(phoneNumber);
		}

		if (kycStatus == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(kycStatus);
		}

		if (riskCategory == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(riskCategory);
		}
	}

	public String uuid;
	public long profileId;
	public long companyId;
	public long userId;
	public long dateOfBirth;
	public String phoneNumber;
	public String kycStatus;
	public String riskCategory;

}
// LIFERAY-SERVICE-BUILDER-HASH:-780405327