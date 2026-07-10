/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.test;

import com.insurex.service.exception.NoSuchUserPolicyException;
import com.insurex.service.model.UserPolicy;
import com.insurex.service.service.UserPolicyLocalServiceUtil;
import com.insurex.service.service.persistence.UserPolicyPersistence;
import com.insurex.service.service.persistence.UserPolicyUtil;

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
public class UserPolicyPersistenceTest {

	@ClassRule
	@Rule
	public static final AggregateTestRule aggregateTestRule =
		new AggregateTestRule(
			new LiferayIntegrationTestRule(), PersistenceTestRule.INSTANCE,
			new TransactionalTestRule(
				Propagation.REQUIRED, "com.insurex.service.service"));

	@Before
	public void setUp() {
		_persistence = UserPolicyUtil.getPersistence();

		Class<?> clazz = _persistence.getClass();

		_dynamicQueryClassLoader = clazz.getClassLoader();
	}

	@After
	public void tearDown() throws Exception {
		Iterator<UserPolicy> iterator = _userPolicies.iterator();

		while (iterator.hasNext()) {
			_persistence.remove(iterator.next());

			iterator.remove();
		}
	}

	@Test
	public void testCreate() throws Exception {
		long pk = RandomTestUtil.nextLong();

		UserPolicy userPolicy = _persistence.create(pk);

		Assert.assertNotNull(userPolicy);

		Assert.assertEquals(userPolicy.getPrimaryKey(), pk);
	}

	@Test
	public void testRemove() throws Exception {
		UserPolicy newUserPolicy = addUserPolicy();

		_persistence.remove(newUserPolicy);

		UserPolicy existingUserPolicy = _persistence.fetchByPrimaryKey(
			newUserPolicy.getPrimaryKey());

		Assert.assertNull(existingUserPolicy);
	}

	@Test
	public void testUpdateNew() throws Exception {
		addUserPolicy();
	}

	@Test
	public void testUpdateExisting() throws Exception {
		long pk = RandomTestUtil.nextLong();

		UserPolicy newUserPolicy = _persistence.create(pk);

		newUserPolicy.setUuid(RandomTestUtil.randomString());

		newUserPolicy.setUserId(RandomTestUtil.nextLong());

		newUserPolicy.setPolicyMasterId(RandomTestUtil.nextLong());

		newUserPolicy.setPolicyNumber(RandomTestUtil.randomString());

		newUserPolicy.setStartDate(RandomTestUtil.nextDate());

		newUserPolicy.setEndDate(RandomTestUtil.nextDate());

		newUserPolicy.setCustomPremium(RandomTestUtil.nextDouble());

		newUserPolicy.setStatus(RandomTestUtil.randomString());

		_userPolicies.add(_persistence.update(newUserPolicy));

		UserPolicy existingUserPolicy = _persistence.findByPrimaryKey(
			newUserPolicy.getPrimaryKey());

		Assert.assertEquals(
			existingUserPolicy.getUuid(), newUserPolicy.getUuid());
		Assert.assertEquals(
			existingUserPolicy.getUserPolicyId(),
			newUserPolicy.getUserPolicyId());
		Assert.assertEquals(
			existingUserPolicy.getUserId(), newUserPolicy.getUserId());
		Assert.assertEquals(
			existingUserPolicy.getPolicyMasterId(),
			newUserPolicy.getPolicyMasterId());
		Assert.assertEquals(
			existingUserPolicy.getPolicyNumber(),
			newUserPolicy.getPolicyNumber());
		Assert.assertEquals(
			Time.getShortTimestamp(existingUserPolicy.getStartDate()),
			Time.getShortTimestamp(newUserPolicy.getStartDate()));
		Assert.assertEquals(
			Time.getShortTimestamp(existingUserPolicy.getEndDate()),
			Time.getShortTimestamp(newUserPolicy.getEndDate()));
		AssertUtils.assertEquals(
			existingUserPolicy.getCustomPremium(),
			newUserPolicy.getCustomPremium());
		Assert.assertEquals(
			existingUserPolicy.getStatus(), newUserPolicy.getStatus());
	}

	@Test
	public void testCountByUuid() throws Exception {
		_persistence.countByUuid("");

		_persistence.countByUuid("null");

		_persistence.countByUuid((String)null);
	}

	@Test
	public void testCountByUserId() throws Exception {
		_persistence.countByUserId(RandomTestUtil.nextLong());

		_persistence.countByUserId(0L);
	}

	@Test
	public void testCountByPolicyNumber() throws Exception {
		_persistence.countByPolicyNumber("");

		_persistence.countByPolicyNumber("null");

		_persistence.countByPolicyNumber((String)null);
	}

	@Test
	public void testCountByStatus() throws Exception {
		_persistence.countByStatus("");

		_persistence.countByStatus("null");

		_persistence.countByStatus((String)null);
	}

	@Test
	public void testFindByPrimaryKeyExisting() throws Exception {
		UserPolicy newUserPolicy = addUserPolicy();

		UserPolicy existingUserPolicy = _persistence.findByPrimaryKey(
			newUserPolicy.getPrimaryKey());

		Assert.assertEquals(existingUserPolicy, newUserPolicy);
	}

	@Test(expected = NoSuchUserPolicyException.class)
	public void testFindByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		_persistence.findByPrimaryKey(pk);
	}

	@Test
	public void testFindAll() throws Exception {
		_persistence.findAll(
			QueryUtil.ALL_POS, QueryUtil.ALL_POS, getOrderByComparator());
	}

	protected OrderByComparator<UserPolicy> getOrderByComparator() {
		return OrderByComparatorFactoryUtil.create(
			"INSUREX_UserPolicy", "uuid", true, "userPolicyId", true, "userId",
			true, "policyMasterId", true, "policyNumber", true, "startDate",
			true, "endDate", true, "customPremium", true, "status", true);
	}

	@Test
	public void testFetchByPrimaryKeyExisting() throws Exception {
		UserPolicy newUserPolicy = addUserPolicy();

		UserPolicy existingUserPolicy = _persistence.fetchByPrimaryKey(
			newUserPolicy.getPrimaryKey());

		Assert.assertEquals(existingUserPolicy, newUserPolicy);
	}

	@Test
	public void testFetchByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		UserPolicy missingUserPolicy = _persistence.fetchByPrimaryKey(pk);

		Assert.assertNull(missingUserPolicy);
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereAllPrimaryKeysExist()
		throws Exception {

		UserPolicy newUserPolicy1 = addUserPolicy();
		UserPolicy newUserPolicy2 = addUserPolicy();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newUserPolicy1.getPrimaryKey());
		primaryKeys.add(newUserPolicy2.getPrimaryKey());

		Map<Serializable, UserPolicy> userPolicies =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(2, userPolicies.size());
		Assert.assertEquals(
			newUserPolicy1, userPolicies.get(newUserPolicy1.getPrimaryKey()));
		Assert.assertEquals(
			newUserPolicy2, userPolicies.get(newUserPolicy2.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereNoPrimaryKeysExist()
		throws Exception {

		long pk1 = RandomTestUtil.nextLong();

		long pk2 = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(pk1);
		primaryKeys.add(pk2);

		Map<Serializable, UserPolicy> userPolicies =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(userPolicies.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereSomePrimaryKeysExist()
		throws Exception {

		UserPolicy newUserPolicy = addUserPolicy();

		long pk = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newUserPolicy.getPrimaryKey());
		primaryKeys.add(pk);

		Map<Serializable, UserPolicy> userPolicies =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, userPolicies.size());
		Assert.assertEquals(
			newUserPolicy, userPolicies.get(newUserPolicy.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithNoPrimaryKeys() throws Exception {
		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		Map<Serializable, UserPolicy> userPolicies =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(userPolicies.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithOnePrimaryKey() throws Exception {
		UserPolicy newUserPolicy = addUserPolicy();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newUserPolicy.getPrimaryKey());

		Map<Serializable, UserPolicy> userPolicies =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, userPolicies.size());
		Assert.assertEquals(
			newUserPolicy, userPolicies.get(newUserPolicy.getPrimaryKey()));
	}

	@Test
	public void testActionableDynamicQuery() throws Exception {
		final IntegerWrapper count = new IntegerWrapper();

		ActionableDynamicQuery actionableDynamicQuery =
			UserPolicyLocalServiceUtil.getActionableDynamicQuery();

		actionableDynamicQuery.setPerformActionMethod(
			new ActionableDynamicQuery.PerformActionMethod<UserPolicy>() {

				@Override
				public void performAction(UserPolicy userPolicy) {
					Assert.assertNotNull(userPolicy);

					count.increment();
				}

			});

		actionableDynamicQuery.performActions();

		Assert.assertEquals(count.getValue(), _persistence.countAll());
	}

	@Test
	public void testDynamicQueryByPrimaryKeyExisting() throws Exception {
		UserPolicy newUserPolicy = addUserPolicy();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			UserPolicy.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"userPolicyId", newUserPolicy.getUserPolicyId()));

		List<UserPolicy> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(1, result.size());

		UserPolicy existingUserPolicy = result.get(0);

		Assert.assertEquals(existingUserPolicy, newUserPolicy);
	}

	@Test
	public void testDynamicQueryByPrimaryKeyMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			UserPolicy.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"userPolicyId", RandomTestUtil.nextLong()));

		List<UserPolicy> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testDynamicQueryByProjectionExisting() throws Exception {
		UserPolicy newUserPolicy = addUserPolicy();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			UserPolicy.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(
			ProjectionFactoryUtil.property("userPolicyId"));

		Object newUserPolicyId = newUserPolicy.getUserPolicyId();

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"userPolicyId", new Object[] {newUserPolicyId}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(1, result.size());

		Object existingUserPolicyId = result.get(0);

		Assert.assertEquals(existingUserPolicyId, newUserPolicyId);
	}

	@Test
	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			UserPolicy.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(
			ProjectionFactoryUtil.property("userPolicyId"));

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"userPolicyId", new Object[] {RandomTestUtil.nextLong()}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testResetOriginalValues() throws Exception {
		UserPolicy newUserPolicy = addUserPolicy();

		_persistence.clearCache();

		_assertOriginalValues(
			_persistence.findByPrimaryKey(newUserPolicy.getPrimaryKey()));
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

		UserPolicy newUserPolicy = addUserPolicy();

		if (clearSession) {
			Session session = _persistence.openSession();

			session.flush();

			session.clear();
		}

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			UserPolicy.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"userPolicyId", newUserPolicy.getUserPolicyId()));

		List<UserPolicy> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		_assertOriginalValues(result.get(0));
	}

	private void _assertOriginalValues(UserPolicy userPolicy) {
		Assert.assertEquals(
			userPolicy.getPolicyNumber(),
			ReflectionTestUtil.invoke(
				userPolicy, "getColumnOriginalValue",
				new Class<?>[] {String.class}, "policyNumber"));
	}

	protected UserPolicy addUserPolicy() throws Exception {
		long pk = RandomTestUtil.nextLong();

		UserPolicy userPolicy = _persistence.create(pk);

		userPolicy.setUuid(RandomTestUtil.randomString());

		userPolicy.setUserId(RandomTestUtil.nextLong());

		userPolicy.setPolicyMasterId(RandomTestUtil.nextLong());

		userPolicy.setPolicyNumber(RandomTestUtil.randomString());

		userPolicy.setStartDate(RandomTestUtil.nextDate());

		userPolicy.setEndDate(RandomTestUtil.nextDate());

		userPolicy.setCustomPremium(RandomTestUtil.nextDouble());

		userPolicy.setStatus(RandomTestUtil.randomString());

		_userPolicies.add(_persistence.update(userPolicy));

		return userPolicy;
	}

	private List<UserPolicy> _userPolicies = new ArrayList<UserPolicy>();
	private UserPolicyPersistence _persistence;
	private ClassLoader _dynamicQueryClassLoader;

}
// LIFERAY-SERVICE-BUILDER-HASH:1816812511