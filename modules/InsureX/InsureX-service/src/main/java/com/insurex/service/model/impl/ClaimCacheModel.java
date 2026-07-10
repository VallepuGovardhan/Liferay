/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model.impl;

import com.insurex.service.model.Claim;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing Claim in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ClaimCacheModel implements CacheModel<Claim>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof ClaimCacheModel)) {
			return false;
		}

		ClaimCacheModel claimCacheModel = (ClaimCacheModel)object;

		if (claimId == claimCacheModel.claimId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, claimId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(19);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", claimId=");
		sb.append(claimId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", userPolicyId=");
		sb.append(userPolicyId);
		sb.append(", claimNumber=");
		sb.append(claimNumber);
		sb.append(", claimAmount=");
		sb.append(claimAmount);
		sb.append(", submissionDate=");
		sb.append(submissionDate);
		sb.append(", status=");
		sb.append(status);
		sb.append(", remarks=");
		sb.append(remarks);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public Claim toEntityModel() {
		ClaimImpl claimImpl = new ClaimImpl();

		if (uuid == null) {
			claimImpl.setUuid("");
		}
		else {
			claimImpl.setUuid(uuid);
		}

		claimImpl.setClaimId(claimId);
		claimImpl.setUserId(userId);
		claimImpl.setUserPolicyId(userPolicyId);

		if (claimNumber == null) {
			claimImpl.setClaimNumber("");
		}
		else {
			claimImpl.setClaimNumber(claimNumber);
		}

		claimImpl.setClaimAmount(claimAmount);

		if (submissionDate == Long.MIN_VALUE) {
			claimImpl.setSubmissionDate(null);
		}
		else {
			claimImpl.setSubmissionDate(new Date(submissionDate));
		}

		if (status == null) {
			claimImpl.setStatus("");
		}
		else {
			claimImpl.setStatus(status);
		}

		if (remarks == null) {
			claimImpl.setRemarks("");
		}
		else {
			claimImpl.setRemarks(remarks);
		}

		claimImpl.resetOriginalValues();

		return claimImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		claimId = objectInput.readLong();

		userId = objectInput.readLong();

		userPolicyId = objectInput.readLong();
		claimNumber = objectInput.readUTF();

		claimAmount = objectInput.readDouble();
		submissionDate = objectInput.readLong();
		status = objectInput.readUTF();
		remarks = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(claimId);

		objectOutput.writeLong(userId);

		objectOutput.writeLong(userPolicyId);

		if (claimNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(claimNumber);
		}

		objectOutput.writeDouble(claimAmount);
		objectOutput.writeLong(submissionDate);

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}

		if (remarks == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(remarks);
		}
	}

	public String uuid;
	public long claimId;
	public long userId;
	public long userPolicyId;
	public String claimNumber;
	public double claimAmount;
	public long submissionDate;
	public String status;
	public String remarks;

}
// LIFERAY-SERVICE-BUILDER-HASH:196890112