/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */
package com.insurex.service.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;

/**
 * @author Brian Wing Shun Chan
 */
public class NoSuchClaimException extends NoSuchModelException {

	public NoSuchClaimException() {
	}

	public NoSuchClaimException(String msg) {
		super(msg);
	}

	public NoSuchClaimException(String msg, Throwable throwable) {
		super(msg, throwable);
	}

	public NoSuchClaimException(Throwable throwable) {
		super(throwable);
	}

}