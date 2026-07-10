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
 * This class is a wrapper for {@link CustomerProfile}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfile
 * @generated
 */
public class CustomerProfileWrapper
	extends BaseModelWrapper<CustomerProfile>
	implements CustomerProfile, ModelWrapper<CustomerProfile> {

	public CustomerProfileWrapper(CustomerProfile customerProfile) {
		super(customerProfile);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("profileId", getProfileId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("dateOfBirth", getDateOfBirth());
		attributes.put("phoneNumber", getPhoneNumber());
		attributes.put("kycStatus", getKycStatus());
		attributes.put("riskCategory", getRiskCategory());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long profileId = (Long)attributes.get("profileId");

		if (profileId != null) {
			setProfileId(profileId);
		}

		Long companyId = (Long)attributes.get("companyId");

		if (companyId != null) {
			setCompanyId(companyId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		Date dateOfBirth = (Date)attributes.get("dateOfBirth");

		if (dateOfBirth != null) {
			setDateOfBirth(dateOfBirth);
		}

		String phoneNumber = (String)attributes.get("phoneNumber");

		if (phoneNumber != null) {
			setPhoneNumber(phoneNumber);
		}

		String kycStatus = (String)attributes.get("kycStatus");

		if (kycStatus != null) {
			setKycStatus(kycStatus);
		}

		String riskCategory = (String)attributes.get("riskCategory");

		if (riskCategory != null) {
			setRiskCategory(riskCategory);
		}
	}

	@Override
	public CustomerProfile cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the company ID of this customer profile.
	 *
	 * @return the company ID of this customer profile
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the date of birth of this customer profile.
	 *
	 * @return the date of birth of this customer profile
	 */
	@Override
	public Date getDateOfBirth() {
		return model.getDateOfBirth();
	}

	/**
	 * Returns the kyc status of this customer profile.
	 *
	 * @return the kyc status of this customer profile
	 */
	@Override
	public String getKycStatus() {
		return model.getKycStatus();
	}

	/**
	 * Returns the phone number of this customer profile.
	 *
	 * @return the phone number of this customer profile
	 */
	@Override
	public String getPhoneNumber() {
		return model.getPhoneNumber();
	}

	/**
	 * Returns the primary key of this customer profile.
	 *
	 * @return the primary key of this customer profile
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the profile ID of this customer profile.
	 *
	 * @return the profile ID of this customer profile
	 */
	@Override
	public long getProfileId() {
		return model.getProfileId();
	}

	/**
	 * Returns the risk category of this customer profile.
	 *
	 * @return the risk category of this customer profile
	 */
	@Override
	public String getRiskCategory() {
		return model.getRiskCategory();
	}

	/**
	 * Returns the user ID of this customer profile.
	 *
	 * @return the user ID of this customer profile
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user uuid of this customer profile.
	 *
	 * @return the user uuid of this customer profile
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the uuid of this customer profile.
	 *
	 * @return the uuid of this customer profile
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
	 * Sets the company ID of this customer profile.
	 *
	 * @param companyId the company ID of this customer profile
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the date of birth of this customer profile.
	 *
	 * @param dateOfBirth the date of birth of this customer profile
	 */
	@Override
	public void setDateOfBirth(Date dateOfBirth) {
		model.setDateOfBirth(dateOfBirth);
	}

	/**
	 * Sets the kyc status of this customer profile.
	 *
	 * @param kycStatus the kyc status of this customer profile
	 */
	@Override
	public void setKycStatus(String kycStatus) {
		model.setKycStatus(kycStatus);
	}

	/**
	 * Sets the phone number of this customer profile.
	 *
	 * @param phoneNumber the phone number of this customer profile
	 */
	@Override
	public void setPhoneNumber(String phoneNumber) {
		model.setPhoneNumber(phoneNumber);
	}

	/**
	 * Sets the primary key of this customer profile.
	 *
	 * @param primaryKey the primary key of this customer profile
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the profile ID of this customer profile.
	 *
	 * @param profileId the profile ID of this customer profile
	 */
	@Override
	public void setProfileId(long profileId) {
		model.setProfileId(profileId);
	}

	/**
	 * Sets the risk category of this customer profile.
	 *
	 * @param riskCategory the risk category of this customer profile
	 */
	@Override
	public void setRiskCategory(String riskCategory) {
		model.setRiskCategory(riskCategory);
	}

	/**
	 * Sets the user ID of this customer profile.
	 *
	 * @param userId the user ID of this customer profile
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user uuid of this customer profile.
	 *
	 * @param userUuid the user uuid of this customer profile
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the uuid of this customer profile.
	 *
	 * @param uuid the uuid of this customer profile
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
	protected CustomerProfileWrapper wrap(CustomerProfile customerProfile) {
		return new CustomerProfileWrapper(customerProfile);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-1549837623