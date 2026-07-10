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
 * The table class for the &quot;INSUREX_CustomerProfile&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CustomerProfile
 * @generated
 */
public class CustomerProfileTable extends BaseTable<CustomerProfileTable> {

	public static final CustomerProfileTable INSTANCE =
		new CustomerProfileTable();

	public final Column<CustomerProfileTable, String> uuid = createColumn(
		"uuid_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<CustomerProfileTable, Long> profileId = createColumn(
		"profileId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<CustomerProfileTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<CustomerProfileTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<CustomerProfileTable, Date> dateOfBirth = createColumn(
		"dateOfBirth", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<CustomerProfileTable, String> phoneNumber =
		createColumn(
			"phoneNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<CustomerProfileTable, String> kycStatus = createColumn(
		"kycStatus", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<CustomerProfileTable, String> riskCategory =
		createColumn(
			"riskCategory", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private CustomerProfileTable() {
		super("INSUREX_CustomerProfile", CustomerProfileTable::new);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:2094446060