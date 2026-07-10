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
 * This class is a wrapper for {@link UserPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserPolicy
 * @generated
 */
public class UserPolicyWrapper
	extends BaseModelWrapper<UserPolicy>
	implements ModelWrapper<UserPolicy>, UserPolicy {

	public UserPolicyWrapper(UserPolicy userPolicy) {
		super(userPolicy);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("userPolicyId", getUserPolicyId());
		attributes.put("userId", getUserId());
		attributes.put("policyMasterId", getPolicyMasterId());
		attributes.put("policyNumber", getPolicyNumber());
		attributes.put("startDate", getStartDate());
		attributes.put("endDate", getEndDate());
		attributes.put("customPremium", getCustomPremium());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long userPolicyId = (Long)attributes.get("userPolicyId");

		if (userPolicyId != null) {
			setUserPolicyId(userPolicyId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		Long policyMasterId = (Long)attributes.get("policyMasterId");

		if (policyMasterId != null) {
			setPolicyMasterId(policyMasterId);
		}

		String policyNumber = (String)attributes.get("policyNumber");

		if (policyNumber != null) {
			setPolicyNumber(policyNumber);
		}

		Date startDate = (Date)attributes.get("startDate");

		if (startDate != null) {
			setStartDate(startDate);
		}

		Date endDate = (Date)attributes.get("endDate");

		if (endDate != null) {
			setEndDate(endDate);
		}

		Double customPremium = (Double)attributes.get("customPremium");

		if (customPremium != null) {
			setCustomPremium(customPremium);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public UserPolicy cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the custom premium of this user policy.
	 *
	 * @return the custom premium of this user policy
	 */
	@Override
	public double getCustomPremium() {
		return model.getCustomPremium();
	}

	/**
	 * Returns the end date of this user policy.
	 *
	 * @return the end date of this user policy
	 */
	@Override
	public Date getEndDate() {
		return model.getEndDate();
	}

	/**
	 * Returns the policy master ID of this user policy.
	 *
	 * @return the policy master ID of this user policy
	 */
	@Override
	public long getPolicyMasterId() {
		return model.getPolicyMasterId();
	}

	/**
	 * Returns the policy number of this user policy.
	 *
	 * @return the policy number of this user policy
	 */
	@Override
	public String getPolicyNumber() {
		return model.getPolicyNumber();
	}

	/**
	 * Returns the primary key of this user policy.
	 *
	 * @return the primary key of this user policy
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the start date of this user policy.
	 *
	 * @return the start date of this user policy
	 */
	@Override
	public Date getStartDate() {
		return model.getStartDate();
	}

	/**
	 * Returns the status of this user policy.
	 *
	 * @return the status of this user policy
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the user ID of this user policy.
	 *
	 * @return the user ID of this user policy
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user policy ID of this user policy.
	 *
	 * @return the user policy ID of this user policy
	 */
	@Override
	public long getUserPolicyId() {
		return model.getUserPolicyId();
	}

	/**
	 * Returns the user uuid of this user policy.
	 *
	 * @return the user uuid of this user policy
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the uuid of this user policy.
	 *
	 * @return the uuid of this user policy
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
	 * Sets the custom premium of this user policy.
	 *
	 * @param customPremium the custom premium of this user policy
	 */
	@Override
	public void setCustomPremium(double customPremium) {
		model.setCustomPremium(customPremium);
	}

	/**
	 * Sets the end date of this user policy.
	 *
	 * @param endDate the end date of this user policy
	 */
	@Override
	public void setEndDate(Date endDate) {
		model.setEndDate(endDate);
	}

	/**
	 * Sets the policy master ID of this user policy.
	 *
	 * @param policyMasterId the policy master ID of this user policy
	 */
	@Override
	public void setPolicyMasterId(long policyMasterId) {
		model.setPolicyMasterId(policyMasterId);
	}

	/**
	 * Sets the policy number of this user policy.
	 *
	 * @param policyNumber the policy number of this user policy
	 */
	@Override
	public void setPolicyNumber(String policyNumber) {
		model.setPolicyNumber(policyNumber);
	}

	/**
	 * Sets the primary key of this user policy.
	 *
	 * @param primaryKey the primary key of this user policy
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the start date of this user policy.
	 *
	 * @param startDate the start date of this user policy
	 */
	@Override
	public void setStartDate(Date startDate) {
		model.setStartDate(startDate);
	}

	/**
	 * Sets the status of this user policy.
	 *
	 * @param status the status of this user policy
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the user ID of this user policy.
	 *
	 * @param userId the user ID of this user policy
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user policy ID of this user policy.
	 *
	 * @param userPolicyId the user policy ID of this user policy
	 */
	@Override
	public void setUserPolicyId(long userPolicyId) {
		model.setUserPolicyId(userPolicyId);
	}

	/**
	 * Sets the user uuid of this user policy.
	 *
	 * @param userUuid the user uuid of this user policy
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the uuid of this user policy.
	 *
	 * @param uuid the uuid of this user policy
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
	protected UserPolicyWrapper wrap(UserPolicy userPolicy) {
		return new UserPolicyWrapper(userPolicy);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:306851953