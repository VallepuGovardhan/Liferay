/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.test;

import com.insurex.service.exception.NoSuchPaymentHistoryException;
import com.insurex.service.model.PaymentHistory;
import com.insurex.service.service.PaymentHistoryLocalServiceUtil;
import com.insurex.service.service.persistence.PaymentHistoryPersistence;
import com.insurex.service.service.persistence.PaymentHistoryUtil;

import com.liferay.arquillian.extension.junit.bridge.junit.Arquillian;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.test.AssertUtils;
import com.liferay.portal.kernel.test.ReflectionTestUtil;
import com.liferay.portal.kernel.test.rule.AggregateTestRule;
import com.liferay.portal.kernel.test.util.RandomTestUtil;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.util.IntegerWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.OrderByComparatorFactoryUtil;
import com.liferay.portal.kernel.util.Time;
import com.liferay.portal.test.rule.LiferayIntegrationTestRule;
import com.liferay.portal.test.rule.PersistenceTestRule;
import com.liferay.portal.test.rule.TransactionalTestRule;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * @generated
 */
@RunWith(Arquillian.class)
public class PaymentHistoryPersistenceTest {

	@ClassRule
	@Rule
	public static final AggregateTestRule aggregateTestRule =
		new AggregateTestRule(
			new LiferayIntegrationTestRule(), PersistenceTestRule.INSTANCE,
			new TransactionalTestRule(
				Propagation.REQUIRED, "com.insurex.service.service"));

	@Before
	public void setUp() {
		_persistence = PaymentHistoryUtil.getPersistence();

		Class<?> clazz = _persistence.getClass();

		_dynamicQueryClassLoader = clazz.getClassLoader();
	}

	@After
	public void tearDown() throws Exception {
		Iterator<PaymentHistory> iterator = _paymentHistories.iterator();

		while (iterator.hasNext()) {
			_persistence.remove(iterator.next());

			iterator.remove();
		}
	}

	@Test
	public void testCreate() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PaymentHistory paymentHistory = _persistence.create(pk);

		Assert.assertNotNull(paymentHistory);

		Assert.assertEquals(paymentHistory.getPrimaryKey(), pk);
	}

	@Test
	public void testRemove() throws Exception {
		PaymentHistory newPaymentHistory = addPaymentHistory();

		_persistence.remove(newPaymentHistory);

		PaymentHistory existingPaymentHistory = _persistence.fetchByPrimaryKey(
			newPaymentHistory.getPrimaryKey());

		Assert.assertNull(existingPaymentHistory);
	}

	@Test
	public void testUpdateNew() throws Exception {
		addPaymentHistory();
	}

	@Test
	public void testUpdateExisting() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PaymentHistory newPaymentHistory = _persistence.create(pk);

		newPaymentHistory.setUuid(RandomTestUtil.randomString());

		newPaymentHistory.setUserId(RandomTestUtil.nextLong());

		newPaymentHistory.setUserPolicyId(RandomTestUtil.nextLong());

		newPaymentHistory.setTransactionId(RandomTestUtil.randomString());

		newPaymentHistory.setAmountPaid(RandomTestUtil.nextDouble());

		newPaymentHistory.setPaymentDate(RandomTestUtil.nextDate());

		newPaymentHistory.setPaymentMethod(RandomTestUtil.randomString());

		newPaymentHistory.setPaymentStatus(RandomTestUtil.randomString());

		_paymentHistories.add(_persistence.update(newPaymentHistory));

		PaymentHistory existingPaymentHistory = _persistence.findByPrimaryKey(
			newPaymentHistory.getPrimaryKey());

		Assert.assertEquals(
			existingPaymentHistory.getUuid(), newPaymentHistory.getUuid());
		Assert.assertEquals(
			existingPaymentHistory.getPaymentId(),
			newPaymentHistory.getPaymentId());
		Assert.assertEquals(
			existingPaymentHistory.getUserId(), newPaymentHistory.getUserId());
		Assert.assertEquals(
			existingPaymentHistory.getUserPolicyId(),
			newPaymentHistory.getUserPolicyId());
		Assert.assertEquals(
			existingPaymentHistory.getTransactionId(),
			newPaymentHistory.getTransactionId());
		AssertUtils.assertEquals(
			existingPaymentHistory.getAmountPaid(),
			newPaymentHistory.getAmountPaid());
		Assert.assertEquals(
			Time.getShortTimestamp(existingPaymentHistory.getPaymentDate()),
			Time.getShortTimestamp(newPaymentHistory.getPaymentDate()));
		Assert.assertEquals(
			existingPaymentHistory.getPaymentMethod(),
			newPaymentHistory.getPaymentMethod());
		Assert.assertEquals(
			existingPaymentHistory.getPaymentStatus(),
			newPaymentHistory.getPaymentStatus());
	}

	@Test
	public void testCountByUuid() throws Exception {
		_persistence.countByUuid("");

		_persistence.countByUuid("null");

		_persistence.countByUuid((String)null);
	}

	@Test
	public void testCountByUserPolicyId() throws Exception {
		_persistence.countByUserPolicyId(RandomTestUtil.nextLong());

		_persistence.countByUserPolicyId(0L);
	}

	@Test
	public void testCountByTransactionId() throws Exception {
		_persistence.countByTransactionId("");

		_persistence.countByTransactionId("null");

		_persistence.countByTransactionId((String)null);
	}

	@Test
	public void testFindByPrimaryKeyExisting() throws Exception {
		PaymentHistory newPaymentHistory = addPaymentHistory();

		PaymentHistory existingPaymentHistory = _persistence.findByPrimaryKey(
			newPaymentHistory.getPrimaryKey());

		Assert.assertEquals(existingPaymentHistory, newPaymentHistory);
	}

	@Test(expected = NoSuchPaymentHistoryException.class)
	public void testFindByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		_persistence.findByPrimaryKey(pk);
	}

	@Test
	public void testFindAll() throws Exception {
		_persistence.findAll(
			QueryUtil.ALL_POS, QueryUtil.ALL_POS, getOrderByComparator());
	}

	protected OrderByComparator<PaymentHistory> getOrderByComparator() {
		return OrderByComparatorFactoryUtil.create(
			"INSUREX_PaymentHistory", "uuid", true, "paymentId", true, "userId",
			true, "userPolicyId", true, "transactionId", true, "amountPaid",
			true, "paymentDate", true, "paymentMethod", true, "paymentStatus",
			true);
	}

	@Test
	public void testFetchByPrimaryKeyExisting() throws Exception {
		PaymentHistory newPaymentHistory = addPaymentHistory();

		PaymentHistory existingPaymentHistory = _persistence.fetchByPrimaryKey(
			newPaymentHistory.getPrimaryKey());

		Assert.assertEquals(existingPaymentHistory, newPaymentHistory);
	}

	@Test
	public void testFetchByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PaymentHistory missingPaymentHistory = _persistence.fetchByPrimaryKey(
			pk);

		Assert.assertNull(missingPaymentHistory);
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereAllPrimaryKeysExist()
		throws Exception {

		PaymentHistory newPaymentHistory1 = addPaymentHistory();
		PaymentHistory newPaymentHistory2 = addPaymentHistory();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newPaymentHistory1.getPrimaryKey());
		primaryKeys.add(newPaymentHistory2.getPrimaryKey());

		Map<Serializable, PaymentHistory> paymentHistories =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(2, paymentHistories.size());
		Assert.assertEquals(
			newPaymentHistory1,
			paymentHistories.get(newPaymentHistory1.getPrimaryKey()));
		Assert.assertEquals(
			newPaymentHistory2,
			paymentHistories.get(newPaymentHistory2.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereNoPrimaryKeysExist()
		throws Exception {

		long pk1 = RandomTestUtil.nextLong();

		long pk2 = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(pk1);
		primaryKeys.add(pk2);

		Map<Serializable, PaymentHistory> paymentHistories =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(paymentHistories.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereSomePrimaryKeysExist()
		throws Exception {

		PaymentHistory newPaymentHistory = addPaymentHistory();

		long pk = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newPaymentHistory.getPrimaryKey());
		primaryKeys.add(pk);

		Map<Serializable, PaymentHistory> paymentHistories =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, paymentHistories.size());
		Assert.assertEquals(
			newPaymentHistory,
			paymentHistories.get(newPaymentHistory.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithNoPrimaryKeys() throws Exception {
		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		Map<Serializable, PaymentHistory> paymentHistories =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(paymentHistories.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithOnePrimaryKey() throws Exception {
		PaymentHistory newPaymentHistory = addPaymentHistory();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newPaymentHistory.getPrimaryKey());

		Map<Serializable, PaymentHistory> paymentHistories =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, paymentHistories.size());
		Assert.assertEquals(
			newPaymentHistory,
			paymentHistories.get(newPaymentHistory.getPrimaryKey()));
	}

	@Test
	public void testActionableDynamicQuery() throws Exception {
		final IntegerWrapper count = new IntegerWrapper();

		ActionableDynamicQuery actionableDynamicQuery =
			PaymentHistoryLocalServiceUtil.getActionableDynamicQuery();

		actionableDynamicQuery.setPerformActionMethod(
			new ActionableDynamicQuery.PerformActionMethod<PaymentHistory>() {

				@Override
				public void performAction(PaymentHistory paymentHistory) {
					Assert.assertNotNull(paymentHistory);

					count.increment();
				}

			});

		actionableDynamicQuery.performActions();

		Assert.assertEquals(count.getValue(), _persistence.countAll());
	}

	@Test
	public void testDynamicQueryByPrimaryKeyExisting() throws Exception {
		PaymentHistory newPaymentHistory = addPaymentHistory();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PaymentHistory.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"paymentId", newPaymentHistory.getPaymentId()));

		List<PaymentHistory> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(1, result.size());

		PaymentHistory existingPaymentHistory = result.get(0);

		Assert.assertEquals(existingPaymentHistory, newPaymentHistory);
	}

	@Test
	public void testDynamicQueryByPrimaryKeyMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PaymentHistory.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq("paymentId", RandomTestUtil.nextLong()));

		List<PaymentHistory> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testDynamicQueryByProjectionExisting() throws Exception {
		PaymentHistory newPaymentHistory = addPaymentHistory();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PaymentHistory.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("paymentId"));

		Object newPaymentId = newPaymentHistory.getPaymentId();

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"paymentId", new Object[] {newPaymentId}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(1, result.size());

		Object existingPaymentId = result.get(0);

		Assert.assertEquals(existingPaymentId, newPaymentId);
	}

	@Test
	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PaymentHistory.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("paymentId"));

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"paymentId", new Object[] {RandomTestUtil.nextLong()}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testResetOriginalValues() throws Exception {
		PaymentHistory newPaymentHistory = addPaymentHistory();

		_persistence.clearCache();

		_assertOriginalValues(
			_persistence.findByPrimaryKey(newPaymentHistory.getPrimaryKey()));
	}

	@Test
	public void testResetOriginalValuesWithDynamicQueryLoadFromDatabase()
		throws Exception {

		_testResetOriginalValuesWithDynamicQuery(true);
	}

	@Test
	public void testResetOriginalValuesWithDynamicQueryLoadFromSession()
		throws Exception {

		_testResetOriginalValuesWithDynamicQuery(false);
	}

	private void _testResetOriginalValuesWithDynamicQuery(boolean clearSession)
		throws Exception {

		PaymentHistory newPaymentHistory = addPaymentHistory();

		if (clearSession) {
			Session session = _persistence.openSession();

			session.flush();

			session.clear();
		}

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PaymentHistory.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"paymentId", newPaymentHistory.getPaymentId()));

		List<PaymentHistory> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		_assertOriginalValues(result.get(0));
	}

	private void _assertOriginalValues(PaymentHistory paymentHistory) {
		Assert.assertEquals(
			paymentHistory.getTransactionId(),
			ReflectionTestUtil.invoke(
				paymentHistory, "getColumnOriginalValue",
				new Class<?>[] {String.class}, "transactionId"));
	}

	protected PaymentHistory addPaymentHistory() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PaymentHistory paymentHistory = _persistence.create(pk);

		paymentHistory.setUuid(RandomTestUtil.randomString());

		paymentHistory.setUserId(RandomTestUtil.nextLong());

		paymentHistory.setUserPolicyId(RandomTestUtil.nextLong());

		paymentHistory.setTransactionId(RandomTestUtil.randomString());

		paymentHistory.setAmountPaid(RandomTestUtil.nextDouble());

		paymentHistory.setPaymentDate(RandomTestUtil.nextDate());

		paymentHistory.setPaymentMethod(RandomTestUtil.randomString());

		paymentHistory.setPaymentStatus(RandomTestUtil.randomString());

		_paymentHistories.add(_persistence.update(paymentHistory));

		return paymentHistory;
	}

	private List<PaymentHistory> _paymentHistories =
		new ArrayList<PaymentHistory>();
	private PaymentHistoryPersistence _persistence;
	private ClassLoader _dynamicQueryClassLoader;

}
// LIFERAY-SERVICE-BUILDER-HASH:190989302