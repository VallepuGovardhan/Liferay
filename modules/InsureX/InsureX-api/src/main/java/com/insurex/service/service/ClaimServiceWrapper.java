/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link ClaimService}.
 *
 * @author Brian Wing Shun Chan
 * @see ClaimService
 * @generated
 */
public class ClaimServiceWrapper
	implements ClaimService, ServiceWrapper<ClaimService> {

	public ClaimServiceWrapper() {
		this(null);
	}

	public ClaimServiceWrapper(ClaimService claimService) {
		_claimService = claimService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _claimService.getOSGiServiceIdentifier();
	}

	@Override
	public ClaimService getWrappedService() {
		return _claimService;
	}

	@Override
	public void setWrappedService(ClaimService claimService) {
		_claimService = claimService;
	}

	private ClaimService _claimService;

}
// LIFERAY-SERVICE-BUILDER-HASH:1974381276