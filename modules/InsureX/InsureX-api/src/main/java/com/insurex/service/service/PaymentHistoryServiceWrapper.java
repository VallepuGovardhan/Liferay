/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link PaymentHistoryService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentHistoryService
 * @generated
 */
public class PaymentHistoryServiceWrapper
	implements PaymentHistoryService, ServiceWrapper<PaymentHistoryService> {

	public PaymentHistoryServiceWrapper() {
		this(null);
	}

	public PaymentHistoryServiceWrapper(
		PaymentHistoryService paymentHistoryService) {

		_paymentHistoryService = paymentHistoryService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _paymentHistoryService.getOSGiServiceIdentifier();
	}

	@Override
	public PaymentHistoryService getWrappedService() {
		return _paymentHistoryService;
	}

	@Override
	public void setWrappedService(PaymentHistoryService paymentHistoryService) {
		_paymentHistoryService = paymentHistoryService;
	}

	private PaymentHistoryService _paymentHistoryService;

}
// LIFERAY-SERVICE-BUILDER-HASH:1090329266