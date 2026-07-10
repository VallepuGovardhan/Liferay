/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.test;

import com.insurex.service.exception.NoSuchPolicyMasterException;
import com.insurex.service.model.PolicyMaster;
import com.insurex.service.service.PolicyMasterLocalServiceUtil;
import com.insurex.service.service.persistence.PolicyMasterPersistence;
import com.insurex.service.service.persistence.PolicyMasterUtil;

import com.liferay.arquillian.extension.junit.bridge.junit.Arquillian;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.test.AssertUtils;
import com.liferay.portal.kernel.test.rule.AggregateTestRule;
import com.liferay.portal.kernel.test.util.RandomTestUtil;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.util.IntegerWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.OrderByComparatorFactoryUtil;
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
public class PolicyMasterPersistenceTest {

	@ClassRule
	@Rule
	public static final AggregateTestRule aggregateTestRule =
		new AggregateTestRule(
			new LiferayIntegrationTestRule(), PersistenceTestRule.INSTANCE,
			new TransactionalTestRule(
				Propagation.REQUIRED, "com.insurex.service.service"));

	@Before
	public void setUp() {
		_persistence = PolicyMasterUtil.getPersistence();

		Class<?> clazz = _persistence.getClass();

		_dynamicQueryClassLoader = clazz.getClassLoader();
	}

	@After
	public void tearDown() throws Exception {
		Iterator<PolicyMaster> iterator = _policyMasters.iterator();

		while (iterator.hasNext()) {
			_persistence.remove(iterator.next());

			iterator.remove();
		}
	}

	@Test
	public void testCreate() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PolicyMaster policyMaster = _persistence.create(pk);

		Assert.assertNotNull(policyMaster);

		Assert.assertEquals(policyMaster.getPrimaryKey(), pk);
	}

	@Test
	public void testRemove() throws Exception {
		PolicyMaster newPolicyMaster = addPolicyMaster();

		_persistence.remove(newPolicyMaster);

		PolicyMaster existingPolicyMaster = _persistence.fetchByPrimaryKey(
			newPolicyMaster.getPrimaryKey());

		Assert.assertNull(existingPolicyMaster);
	}

	@Test
	public void testUpdateNew() throws Exception {
		addPolicyMaster();
	}

	@Test
	public void testUpdateExisting() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PolicyMaster newPolicyMaster = _persistence.create(pk);

		newPolicyMaster.setUuid(RandomTestUtil.randomString());

		newPolicyMaster.setPolicyName(RandomTestUtil.randomString());

		newPolicyMaster.setPolicyType(RandomTestUtil.randomString());

		newPolicyMaster.setBasePremium(RandomTestUtil.nextDouble());

		newPolicyMaster.setCoverageAmount(RandomTestUtil.nextDouble());

		newPolicyMaster.setIsActive(RandomTestUtil.randomBoolean());

		_policyMasters.add(_persistence.update(newPolicyMaster));

		PolicyMaster existingPolicyMaster = _persistence.findByPrimaryKey(
			newPolicyMaster.getPrimaryKey());

		Assert.assertEquals(
			existingPolicyMaster.getUuid(), newPolicyMaster.getUuid());
		Assert.assertEquals(
			existingPolicyMaster.getPolicyMasterId(),
			newPolicyMaster.getPolicyMasterId());
		Assert.assertEquals(
			existingPolicyMaster.getPolicyName(),
			newPolicyMaster.getPolicyName());
		Assert.assertEquals(
			existingPolicyMaster.getPolicyType(),
			newPolicyMaster.getPolicyType());
		AssertUtils.assertEquals(
			existingPolicyMaster.getBasePremium(),
			newPolicyMaster.getBasePremium());
		AssertUtils.assertEquals(
			existingPolicyMaster.getCoverageAmount(),
			newPolicyMaster.getCoverageAmount());
		Assert.assertEquals(
			existingPolicyMaster.isIsActive(), newPolicyMaster.isIsActive());
	}

	@Test
	public void testCountByUuid() throws Exception {
		_persistence.countByUuid("");

		_persistence.countByUuid("null");

		_persistence.countByUuid((String)null);
	}

	@Test
	public void testCountByPolicyType() throws Exception {
		_persistence.countByPolicyType("");

		_persistence.countByPolicyType("null");

		_persistence.countByPolicyType((String)null);
	}

	@Test
	public void testCountByActiveStatus() throws Exception {
		_persistence.countByActiveStatus(RandomTestUtil.randomBoolean());

		_persistence.countByActiveStatus(RandomTestUtil.randomBoolean());
	}

	@Test
	public void testFindByPrimaryKeyExisting() throws Exception {
		PolicyMaster newPolicyMaster = addPolicyMaster();

		PolicyMaster existingPolicyMaster = _persistence.findByPrimaryKey(
			newPolicyMaster.getPrimaryKey());

		Assert.assertEquals(existingPolicyMaster, newPolicyMaster);
	}

	@Test(expected = NoSuchPolicyMasterException.class)
	public void testFindByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		_persistence.findByPrimaryKey(pk);
	}

	@Test
	public void testFindAll() throws Exception {
		_persistence.findAll(
			QueryUtil.ALL_POS, QueryUtil.ALL_POS, getOrderByComparator());
	}

	protected OrderByComparator<PolicyMaster> getOrderByComparator() {
		return OrderByComparatorFactoryUtil.create(
			"INSUREX_PolicyMaster", "uuid", true, "policyMasterId", true,
			"policyName", true, "policyType", true, "basePremium", true,
			"coverageAmount", true, "isActive", true);
	}

	@Test
	public void testFetchByPrimaryKeyExisting() throws Exception {
		PolicyMaster newPolicyMaster = addPolicyMaster();

		PolicyMaster existingPolicyMaster = _persistence.fetchByPrimaryKey(
			newPolicyMaster.getPrimaryKey());

		Assert.assertEquals(existingPolicyMaster, newPolicyMaster);
	}

	@Test
	public void testFetchByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PolicyMaster missingPolicyMaster = _persistence.fetchByPrimaryKey(pk);

		Assert.assertNull(missingPolicyMaster);
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereAllPrimaryKeysExist()
		throws Exception {

		PolicyMaster newPolicyMaster1 = addPolicyMaster();
		PolicyMaster newPolicyMaster2 = addPolicyMaster();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newPolicyMaster1.getPrimaryKey());
		primaryKeys.add(newPolicyMaster2.getPrimaryKey());

		Map<Serializable, PolicyMaster> policyMasters =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(2, policyMasters.size());
		Assert.assertEquals(
			newPolicyMaster1,
			policyMasters.get(newPolicyMaster1.getPrimaryKey()));
		Assert.assertEquals(
			newPolicyMaster2,
			policyMasters.get(newPolicyMaster2.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereNoPrimaryKeysExist()
		throws Exception {

		long pk1 = RandomTestUtil.nextLong();

		long pk2 = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(pk1);
		primaryKeys.add(pk2);

		Map<Serializable, PolicyMaster> policyMasters =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(policyMasters.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereSomePrimaryKeysExist()
		throws Exception {

		PolicyMaster newPolicyMaster = addPolicyMaster();

		long pk = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newPolicyMaster.getPrimaryKey());
		primaryKeys.add(pk);

		Map<Serializable, PolicyMaster> policyMasters =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, policyMasters.size());
		Assert.assertEquals(
			newPolicyMaster,
			policyMasters.get(newPolicyMaster.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithNoPrimaryKeys() throws Exception {
		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		Map<Serializable, PolicyMaster> policyMasters =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(policyMasters.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithOnePrimaryKey() throws Exception {
		PolicyMaster newPolicyMaster = addPolicyMaster();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newPolicyMaster.getPrimaryKey());

		Map<Serializable, PolicyMaster> policyMasters =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, policyMasters.size());
		Assert.assertEquals(
			newPolicyMaster,
			policyMasters.get(newPolicyMaster.getPrimaryKey()));
	}

	@Test
	public void testActionableDynamicQuery() throws Exception {
		final IntegerWrapper count = new IntegerWrapper();

		ActionableDynamicQuery actionableDynamicQuery =
			PolicyMasterLocalServiceUtil.getActionableDynamicQuery();

		actionableDynamicQuery.setPerformActionMethod(
			new ActionableDynamicQuery.PerformActionMethod<PolicyMaster>() {

				@Override
				public void performAction(PolicyMaster policyMaster) {
					Assert.assertNotNull(policyMaster);

					count.increment();
				}

			});

		actionableDynamicQuery.performActions();

		Assert.assertEquals(count.getValue(), _persistence.countAll());
	}

	@Test
	public void testDynamicQueryByPrimaryKeyExisting() throws Exception {
		PolicyMaster newPolicyMaster = addPolicyMaster();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PolicyMaster.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"policyMasterId", newPolicyMaster.getPolicyMasterId()));

		List<PolicyMaster> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(1, result.size());

		PolicyMaster existingPolicyMaster = result.get(0);

		Assert.assertEquals(existingPolicyMaster, newPolicyMaster);
	}

	@Test
	public void testDynamicQueryByPrimaryKeyMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PolicyMaster.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"policyMasterId", RandomTestUtil.nextLong()));

		List<PolicyMaster> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testDynamicQueryByProjectionExisting() throws Exception {
		PolicyMaster newPolicyMaster = addPolicyMaster();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PolicyMaster.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(
			ProjectionFactoryUtil.property("policyMasterId"));

		Object newPolicyMasterId = newPolicyMaster.getPolicyMasterId();

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"policyMasterId", new Object[] {newPolicyMasterId}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(1, result.size());

		Object existingPolicyMasterId = result.get(0);

		Assert.assertEquals(existingPolicyMasterId, newPolicyMasterId);
	}

	@Test
	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			PolicyMaster.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(
			ProjectionFactoryUtil.property("policyMasterId"));

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"policyMasterId", new Object[] {RandomTestUtil.nextLong()}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	protected PolicyMaster addPolicyMaster() throws Exception {
		long pk = RandomTestUtil.nextLong();

		PolicyMaster policyMaster = _persistence.create(pk);

		policyMaster.setUuid(RandomTestUtil.randomString());

		policyMaster.setPolicyName(RandomTestUtil.randomString());

		policyMaster.setPolicyType(RandomTestUtil.randomString());

		policyMaster.setBasePremium(RandomTestUtil.nextDouble());

		policyMaster.setCoverageAmount(RandomTestUtil.nextDouble());

		policyMaster.setIsActive(RandomTestUtil.randomBoolean());

		_policyMasters.add(_persistence.update(policyMaster));

		return policyMaster;
	}

	private List<PolicyMaster> _policyMasters = new ArrayList<PolicyMaster>();
	private PolicyMasterPersistence _persistence;
	private ClassLoader _dynamicQueryClassLoader;

}
// LIFERAY-SERVICE-BUILDER-HASH:980530846