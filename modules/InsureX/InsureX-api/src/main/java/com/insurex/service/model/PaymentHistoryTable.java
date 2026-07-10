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
 * The table class for the &quot;INSUREX_PaymentHistory&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentHistory
 * @generated
 */
public class PaymentHistoryTable extends BaseTable<PaymentHistoryTable> {

	public static final PaymentHistoryTable INSTANCE =
		new PaymentHistoryTable();

	public final Column<PaymentHistoryTable, String> uuid = createColumn(
		"uuid_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<PaymentHistoryTable, Long> paymentId = createColumn(
		"paymentId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<PaymentHistoryTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<PaymentHistoryTable, Long> userPolicyId = createColumn(
		"userPolicyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<PaymentHistoryTable, String> transactionId =
		createColumn(
			"transactionId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<PaymentHistoryTable, Double> amountPaid = createColumn(
		"amountPaid", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<PaymentHistoryTable, Date> paymentDate = createColumn(
		"paymentDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<PaymentHistoryTable, String> paymentMethod =
		createColumn(
			"paymentMethod", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<PaymentHistoryTable, String> paymentStatus =
		createColumn(
			"paymentStatus", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);

	private PaymentHistoryTable() {
		super("INSUREX_PaymentHistory", PaymentHistoryTable::new);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:1159084447