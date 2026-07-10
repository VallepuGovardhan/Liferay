/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;INSUREX_UserPolicy&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see UserPolicy
 * @generated
 */
public class UserPolicyTable extends BaseTable<UserPolicyTable> {

	public static final UserPolicyTable INSTANCE = new UserPolicyTable();

	public final Column<UserPolicyTable, String> uuid = createColumn(
		"uuid_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<UserPolicyTable, Long> userPolicyId = createColumn(
		"userPolicyId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<UserPolicyTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<UserPolicyTable, Long> policyMasterId = createColumn(
		"policyMasterId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<UserPolicyTable, String> policyNumber = createColumn(
		"policyNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<UserPolicyTable, Date> startDate = createColumn(
		"startDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<UserPolicyTable, Date> endDate = createColumn(
		"endDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<UserPolicyTable, Double> customPremium = createColumn(
		"customPremium", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<UserPolicyTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private UserPolicyTable() {
		super("INSUREX_UserPolicy", UserPolicyTable::new);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-166597296