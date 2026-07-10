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
 * This class is a wrapper for {@link Claim}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Claim
 * @generated
 */
public class ClaimWrapper
	extends BaseModelWrapper<Claim> implements Claim, ModelWrapper<Claim> {

	public ClaimWrapper(Claim claim) {
		super(claim);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("claimId", getClaimId());
		attributes.put("userId", getUserId());
		attributes.put("userPolicyId", getUserPolicyId());
		attributes.put("claimNumber", getClaimNumber());
		attributes.put("claimAmount", getClaimAmount());
		attributes.put("submissionDate", getSubmissionDate());
		attributes.put("status", getStatus());
		attributes.put("remarks", getRemarks());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long claimId = (Long)attributes.get("claimId");

		if (claimId != null) {
			setClaimId(claimId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		Long userPolicyId = (Long)attributes.get("userPolicyId");

		if (userPolicyId != null) {
			setUserPolicyId(userPolicyId);
		}

		String claimNumber = (String)attributes.get("claimNumber");

		if (claimNumber != null) {
			setClaimNumber(claimNumber);
		}

		Double claimAmount = (Double)attributes.get("claimAmount");

		if (claimAmount != null) {
			setClaimAmount(claimAmount);
		}

		Date submissionDate = (Date)attributes.get("submissionDate");

		if (submissionDate != null) {
			setSubmissionDate(submissionDate);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}

		String remarks = (String)attributes.get("remarks");

		if (remarks != null) {
			setRemarks(remarks);
		}
	}

	@Override
	public Claim cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the claim amount of this claim.
	 *
	 * @return the claim amount of this claim
	 */
	@Override
	public double getClaimAmount() {
		return model.getClaimAmount();
	}

	/**
	 * Returns the claim ID of this claim.
	 *
	 * @return the claim ID of this claim
	 */
	@Override
	public long getClaimId() {
		return model.getClaimId();
	}

	/**
	 * Returns the claim number of this claim.
	 *
	 * @return the claim number of this claim
	 */
	@Override
	public String getClaimNumber() {
		return model.getClaimNumber();
	}

	/**
	 * Returns the primary key of this claim.
	 *
	 * @return the primary key of this claim
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the remarks of this claim.
	 *
	 * @return the remarks of this claim
	 */
	@Override
	public String getRemarks() {
		return model.getRemarks();
	}

	/**
	 * Returns the status of this claim.
	 *
	 * @return the status of this claim
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the submission date of this claim.
	 *
	 * @return the submission date of this claim
	 */
	@Override
	public Date getSubmissionDate() {
		return model.getSubmissionDate();
	}

	/**
	 * Returns the user ID of this claim.
	 *
	 * @return the user ID of this claim
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user policy ID of this claim.
	 *
	 * @return the user policy ID of this claim
	 */
	@Override
	public long getUserPolicyId() {
		return model.getUserPolicyId();
	}

	/**
	 * Returns the user uuid of this claim.
	 *
	 * @return the user uuid of this claim
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the uuid of this claim.
	 *
	 * @return the uuid of this claim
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
	 * Sets the claim amount of this claim.
	 *
	 * @param claimAmount the claim amount of this claim
	 */
	@Override
	public void setClaimAmount(double claimAmount) {
		model.setClaimAmount(claimAmount);
	}

	/**
	 * Sets the claim ID of this claim.
	 *
	 * @param claimId the claim ID of this claim
	 */
	@Override
	public void setClaimId(long claimId) {
		model.setClaimId(claimId);
	}

	/**
	 * Sets the claim number of this claim.
	 *
	 * @param claimNumber the claim number of this claim
	 */
	@Override
	public void setClaimNumber(String claimNumber) {
		model.setClaimNumber(claimNumber);
	}

	/**
	 * Sets the primary key of this claim.
	 *
	 * @param primaryKey the primary key of this claim
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the remarks of this claim.
	 *
	 * @param remarks the remarks of this claim
	 */
	@Override
	public void setRemarks(String remarks) {
		model.setRemarks(remarks);
	}

	/**
	 * Sets the status of this claim.
	 *
	 * @param status the status of this claim
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the submission date of this claim.
	 *
	 * @param submissionDate the submission date of this claim
	 */
	@Override
	public void setSubmissionDate(Date submissionDate) {
		model.setSubmissionDate(submissionDate);
	}

	/**
	 * Sets the user ID of this claim.
	 *
	 * @param userId the user ID of this claim
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user policy ID of this claim.
	 *
	 * @param userPolicyId the user policy ID of this claim
	 */
	@Override
	public void setUserPolicyId(long userPolicyId) {
		model.setUserPolicyId(userPolicyId);
	}

	/**
	 * Sets the user uuid of this claim.
	 *
	 * @param userUuid the user uuid of this claim
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the uuid of this claim.
	 *
	 * @param uuid the uuid of this claim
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
	protected ClaimWrapper wrap(Claim claim) {
		return new ClaimWrapper(claim);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:1493976567