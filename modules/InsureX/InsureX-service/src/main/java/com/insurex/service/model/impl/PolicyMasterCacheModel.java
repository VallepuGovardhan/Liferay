/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model.impl;

import com.insurex.service.model.PolicyMaster;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing PolicyMaster in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PolicyMasterCacheModel
	implements CacheModel<PolicyMaster>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof PolicyMasterCacheModel)) {
			return false;
		}

		PolicyMasterCacheModel policyMasterCacheModel =
			(PolicyMasterCacheModel)object;

		if (policyMasterId == policyMasterCacheModel.policyMasterId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, policyMasterId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(15);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", policyMasterId=");
		sb.append(policyMasterId);
		sb.append(", policyName=");
		sb.append(policyName);
		sb.append(", policyType=");
		sb.append(policyType);
		sb.append(", basePremium=");
		sb.append(basePremium);
		sb.append(", coverageAmount=");
		sb.append(coverageAmount);
		sb.append(", isActive=");
		sb.append(isActive);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public PolicyMaster toEntityModel() {
		PolicyMasterImpl policyMasterImpl = new PolicyMasterImpl();

		if (uuid == null) {
			policyMasterImpl.setUuid("");
		}
		else {
			policyMasterImpl.setUuid(uuid);
		}

		policyMasterImpl.setPolicyMasterId(policyMasterId);

		if (policyName == null) {
			policyMasterImpl.setPolicyName("");
		}
		else {
			policyMasterImpl.setPolicyName(policyName);
		}

		if (policyType == null) {
			policyMasterImpl.setPolicyType("");
		}
		else {
			policyMasterImpl.setPolicyType(policyType);
		}

		policyMasterImpl.setBasePremium(basePremium);
		policyMasterImpl.setCoverageAmount(coverageAmount);
		policyMasterImpl.setIsActive(isActive);

		policyMasterImpl.resetOriginalValues();

		return policyMasterImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		policyMasterId = objectInput.readLong();
		policyName = objectInput.readUTF();
		policyType = objectInput.readUTF();

		basePremium = objectInput.readDouble();

		coverageAmount = objectInput.readDouble();

		isActive = objectInput.readBoolean();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(policyMasterId);

		if (policyName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(policyName);
		}

		if (policyType == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(policyType);
		}

		objectOutput.writeDouble(basePremium);

		objectOutput.writeDouble(coverageAmount);

		objectOutput.writeBoolean(isActive);
	}

	public String uuid;
	public long policyMasterId;
	public String policyName;
	public String policyType;
	public double basePremium;
	public double coverageAmount;
	public boolean isActive;

}
// LIFERAY-SERVICE-BUILDER-HASH:1377087854