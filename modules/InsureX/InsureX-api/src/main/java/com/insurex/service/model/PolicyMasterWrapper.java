/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link PolicyMaster}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMaster
 * @generated
 */
public class PolicyMasterWrapper
	extends BaseModelWrapper<PolicyMaster>
	implements ModelWrapper<PolicyMaster>, PolicyMaster {

	public PolicyMasterWrapper(PolicyMaster policyMaster) {
		super(policyMaster);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("policyMasterId", getPolicyMasterId());
		attributes.put("policyName", getPolicyName());
		attributes.put("policyType", getPolicyType());
		attributes.put("basePremium", getBasePremium());
		attributes.put("coverageAmount", getCoverageAmount());
		attributes.put("isActive", isIsActive());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long policyMasterId = (Long)attributes.get("policyMasterId");

		if (policyMasterId != null) {
			setPolicyMasterId(policyMasterId);
		}

		String policyName = (String)attributes.get("policyName");

		if (policyName != null) {
			setPolicyName(policyName);
		}

		String policyType = (String)attributes.get("policyType");

		if (policyType != null) {
			setPolicyType(policyType);
		}

		Double basePremium = (Double)attributes.get("basePremium");

		if (basePremium != null) {
			setBasePremium(basePremium);
		}

		Double coverageAmount = (Double)attributes.get("coverageAmount");

		if (coverageAmount != null) {
			setCoverageAmount(coverageAmount);
		}

		Boolean isActive = (Boolean)attributes.get("isActive");

		if (isActive != null) {
			setIsActive(isActive);
		}
	}

	@Override
	public PolicyMaster cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the base premium of this policy master.
	 *
	 * @return the base premium of this policy master
	 */
	@Override
	public double getBasePremium() {
		return model.getBasePremium();
	}

	/**
	 * Returns the coverage amount of this policy master.
	 *
	 * @return the coverage amount of this policy master
	 */
	@Override
	public double getCoverageAmount() {
		return model.getCoverageAmount();
	}

	/**
	 * Returns the is active of this policy master.
	 *
	 * @return the is active of this policy master
	 */
	@Override
	public boolean getIsActive() {
		return model.getIsActive();
	}

	/**
	 * Returns the policy master ID of this policy master.
	 *
	 * @return the policy master ID of this policy master
	 */
	@Override
	public long getPolicyMasterId() {
		return model.getPolicyMasterId();
	}

	/**
	 * Returns the policy name of this policy master.
	 *
	 * @return the policy name of this policy master
	 */
	@Override
	public String getPolicyName() {
		return model.getPolicyName();
	}

	/**
	 * Returns the policy type of this policy master.
	 *
	 * @return the policy type of this policy master
	 */
	@Override
	public String getPolicyType() {
		return model.getPolicyType();
	}

	/**
	 * Returns the primary key of this policy master.
	 *
	 * @return the primary key of this policy master
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the uuid of this policy master.
	 *
	 * @return the uuid of this policy master
	 */
	@Override
	public String getUuid() {
		return model.getUuid();
	}

	/**
	 * Returns <code>true</code> if this policy master is is active.
	 *
	 * @return <code>true</code> if this policy master is is active; <code>false</code> otherwise
	 */
	@Override
	public boolean isIsActive() {
		return model.isIsActive();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the base premium of this policy master.
	 *
	 * @param basePremium the base premium of this policy master
	 */
	@Override
	public void setBasePremium(double basePremium) {
		model.setBasePremium(basePremium);
	}

	/**
	 * Sets the coverage amount of this policy master.
	 *
	 * @param coverageAmount the coverage amount of this policy master
	 */
	@Override
	public void setCoverageAmount(double coverageAmount) {
		model.setCoverageAmount(coverageAmount);
	}

	/**
	 * Sets whether this policy master is is active.
	 *
	 * @param isActive the is active of this policy master
	 */
	@Override
	public void setIsActive(boolean isActive) {
		model.setIsActive(isActive);
	}

	/**
	 * Sets the policy master ID of this policy master.
	 *
	 * @param policyMasterId the policy master ID of this policy master
	 */
	@Override
	public void setPolicyMasterId(long policyMasterId) {
		model.setPolicyMasterId(policyMasterId);
	}

	/**
	 * Sets the policy name of this policy master.
	 *
	 * @param policyName the policy name of this policy master
	 */
	@Override
	public void setPolicyName(String policyName) {
		model.setPolicyName(policyName);
	}

	/**
	 * Sets the policy type of this policy master.
	 *
	 * @param policyType the policy type of this policy master
	 */
	@Override
	public void setPolicyType(String policyType) {
		model.setPolicyType(policyType);
	}

	/**
	 * Sets the primary key of this policy master.
	 *
	 * @param primaryKey the primary key of this policy master
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the uuid of this policy master.
	 *
	 * @param uuid the uuid of this policy master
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
	protected PolicyMasterWrapper wrap(PolicyMaster policyMaster) {
		return new PolicyMasterWrapper(policyMaster);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-783539371