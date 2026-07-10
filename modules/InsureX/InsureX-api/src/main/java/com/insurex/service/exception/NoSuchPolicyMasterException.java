/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */
package com.insurex.service.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;

/**
 * @author Brian Wing Shun Chan
 */
public class NoSuchPolicyMasterException extends NoSuchModelException {

	public NoSuchPolicyMasterException() {
	}

	public NoSuchPolicyMasterException(String msg) {
		super(msg);
	}

	public NoSuchPolicyMasterException(String msg, Throwable throwable) {
		super(msg, throwable);
	}

	public NoSuchPolicyMasterException(Throwable throwable) {
		super(throwable);
	}

}