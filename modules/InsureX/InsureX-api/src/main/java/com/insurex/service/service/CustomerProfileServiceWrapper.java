/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link CustomerProfileService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfileService
 * @generated
 */
public class CustomerProfileServiceWrapper
	implements CustomerProfileService, ServiceWrapper<CustomerProfileService> {

	public CustomerProfileServiceWrapper() {
		this(null);
	}

	public CustomerProfileServiceWrapper(
		CustomerProfileService customerProfileService) {

		_customerProfileService = customerProfileService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _customerProfileService.getOSGiServiceIdentifier();
	}

	@Override
	public CustomerProfileService getWrappedService() {
		return _customerProfileService;
	}

	@Override
	public void setWrappedService(
		CustomerProfileService customerProfileService) {

		_customerProfileService = customerProfileService;
	}

	private CustomerProfileService _customerProfileService;

}
// LIFERAY-SERVICE-BUILDER-HASH:939684126