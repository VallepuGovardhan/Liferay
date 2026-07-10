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
 * The extended model interface for the PolicyMaster service. Represents a row in the &quot;INSUREX_PolicyMaster&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMasterModel
 * @generated
 */
@ImplementationClassName("com.insurex.service.model.impl.PolicyMasterImpl")
@ProviderType
public interface PolicyMaster extends PersistedModel, PolicyMasterModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.insurex.service.model.impl.PolicyMasterImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<PolicyMaster, Long> POLICY_MASTER_ID_ACCESSOR =
		new Accessor<PolicyMaster, Long>() {

			@Override
			public Long get(PolicyMaster policyMaster) {
				return policyMaster.getPolicyMasterId();
			}

			@Override
			public Class<Long> getAttributeClass() {
				return Long.class;
			}

			@Override
			public Class<PolicyMaster> getTypeClass() {
				return PolicyMaster.class;
			}

		};

}
// LIFERAY-SERVICE-BUILDER-HASH:-1556726912