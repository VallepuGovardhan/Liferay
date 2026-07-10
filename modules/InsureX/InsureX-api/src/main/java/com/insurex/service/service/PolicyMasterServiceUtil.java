/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.module.service.Snapshot;

/**
 * Provides the remote service utility for PolicyMaster. This utility wraps
 * <code>com.insurex.service.service.impl.PolicyMasterServiceImpl</code> and is an
 * access point for service operations in application layer code running on a
 * remote server. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be
 * accessed remotely.
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMasterService
 * @generated
 */
public class PolicyMasterServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.insurex.service.service.impl.PolicyMasterServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	public static PolicyMasterService getService() {
		return _serviceSnapshot.get();
	}

	private static final Snapshot<PolicyMasterService> _serviceSnapshot =
		new Snapshot<>(
			PolicyMasterServiceUtil.class, PolicyMasterService.class);

}
// LIFERAY-SERVICE-BUILDER-HASH:1060450198