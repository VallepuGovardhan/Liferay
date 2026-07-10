/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.impl;

import com.insurex.service.service.base.CustomerProfileLocalServiceBaseImpl;

import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=com.insurex.service.model.CustomerProfile",
	service = AopService.class
)
public class CustomerProfileLocalServiceImpl
	extends CustomerProfileLocalServiceBaseImpl {
}
// LIFERAY-SERVICE-BUILDER-HASH:-652271473