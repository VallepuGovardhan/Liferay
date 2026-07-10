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
 * The table class for the &quot;INSUREX_Claim&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Claim
 * @generated
 */
public class ClaimTable extends BaseTable<ClaimTable> {

	public static final ClaimTable INSTANCE = new ClaimTable();

	public final Column<ClaimTable, String> uuid = createColumn(
		"uuid_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<ClaimTable, Long> claimId = createColumn(
		"claimId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<ClaimTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<ClaimTable, Long> userPolicyId = createColumn(
		"userPolicyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<ClaimTable, String> claimNumber = createColumn(
		"claimNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<ClaimTable, Double> claimAmount = createColumn(
		"claimAmount", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<ClaimTable, Date> submissionDate = createColumn(
		"submissionDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<ClaimTable, String> status = createColumn(
		"status", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<ClaimTable, String> remarks = createColumn(
		"remarks", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private ClaimTable() {
		super("INSUREX_Claim", ClaimTable::new);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-1334739301