/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

/**
 * The table class for the &quot;INSUREX_PolicyMaster&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PolicyMaster
 * @generated
 */
public class PolicyMasterTable extends BaseTable<PolicyMasterTable> {

	public static final PolicyMasterTable INSTANCE = new PolicyMasterTable();

	public final Column<PolicyMasterTable, String> uuid = createColumn(
		"uuid_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<PolicyMasterTable, Long> policyMasterId = createColumn(
		"policyMasterId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<PolicyMasterTable, String> policyName = createColumn(
		"policyName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<PolicyMasterTable, String> policyType = createColumn(
		"policyType", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<PolicyMasterTable, Double> basePremium = createColumn(
		"basePremium", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<PolicyMasterTable, Double> coverageAmount =
		createColumn(
			"coverageAmount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<PolicyMasterTable, Boolean> isActive = createColumn(
		"isActive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);

	private PolicyMasterTable() {
		super("INSUREX_PolicyMaster", PolicyMasterTable::new);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-1644690075