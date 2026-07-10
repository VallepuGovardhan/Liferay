/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The extended model interface for the CustomerProfile service. Represents a row in the &quot;INSUREX_CustomerProfile&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfileModel
 * @generated
 */
@ImplementationClassName("com.insurex.service.model.impl.CustomerProfileImpl")
@ProviderType
public interface CustomerProfile extends CustomerProfileModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.insurex.service.model.impl.CustomerProfileImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<CustomerProfile, Long> PROFILE_ID_ACCESSOR =
		new Accessor<CustomerProfile, Long>() {

			@Override
			public Long get(CustomerProfile customerProfile) {
				return customerProfile.getProfileId();
			}

			@Override
			public Class<Long> getAttributeClass() {
				return Long.class;
			}

			@Override
			public Class<CustomerProfile> getTypeClass() {
				return CustomerProfile.class;
			}

		};

}
// LIFERAY-SERVICE-BUILDER-HASH:-1842628007