/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link UserPolicyService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserPolicyService
 * @generated
 */
public class UserPolicyServiceWrapper
	implements ServiceWrapper<UserPolicyService>, UserPolicyService {

	public UserPolicyServiceWrapper() {
		this(null);
	}

	public UserPolicyServiceWrapper(UserPolicyService userPolicyService) {
		_userPolicyService = userPolicyService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _userPolicyService.getOSGiServiceIdentifier();
	}

	@Override
	public UserPolicyService getWrappedService() {
		return _userPolicyService;
	}

	@Override
	public void setWrappedService(UserPolicyService userPolicyService) {
		_userPolicyService = userPolicyService;
	}

	private UserPolicyService _userPolicyService;

}
// LIFERAY-SERVICE-BUILDER-HASH:334960816