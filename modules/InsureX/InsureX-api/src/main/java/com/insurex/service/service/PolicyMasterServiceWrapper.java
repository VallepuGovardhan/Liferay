/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link PolicyMasterService}.
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMasterService
 * @generated
 */
public class PolicyMasterServiceWrapper
	implements PolicyMasterService, ServiceWrapper<PolicyMasterService> {

	public PolicyMasterServiceWrapper() {
		this(null);
	}

	public PolicyMasterServiceWrapper(PolicyMasterService policyMasterService) {
		_policyMasterService = policyMasterService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _policyMasterService.getOSGiServiceIdentifier();
	}

	@Override
	public PolicyMasterService getWrappedService() {
		return _policyMasterService;
	}

	@Override
	public void setWrappedService(PolicyMasterService policyMasterService) {
		_policyMasterService = policyMasterService;
	}

	private PolicyMasterService _policyMasterService;

}
// LIFERAY-SERVICE-BUILDER-HASH:-1607544002