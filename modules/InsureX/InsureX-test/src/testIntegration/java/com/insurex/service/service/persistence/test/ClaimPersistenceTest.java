/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.test;

import com.insurex.service.exception.NoSuchClaimException;
import com.insurex.service.model.Claim;
import com.insurex.service.service.ClaimLocalServiceUtil;
import com.insurex.service.service.persistence.ClaimPersistence;
import com.insurex.service.service.persistence.ClaimUtil;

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
public class ClaimPersistenceTest {

	@ClassRule
	@Rule
	public static final AggregateTestRule aggregateTestRule =
		new AggregateTestRule(
			new LiferayIntegrationTestRule(), PersistenceTestRule.INSTANCE,
			new TransactionalTestRule(
				Propagation.REQUIRED, "com.insurex.service.service"));

	@Before
	public void setUp() {
		_persistence = ClaimUtil.getPersistence();

		Class<?> clazz = _persistence.getClass();

		_dynamicQueryClassLoader = clazz.getClassLoader();
	}

	@After
	public void tearDown() throws Exception {
		Iterator<Claim> iterator = _claims.iterator();

		while (iterator.hasNext()) {
			_persistence.remove(iterator.next());

			iterator.remove();
		}
	}

	@Test
	public void testCreate() throws Exception {
		long pk = RandomTestUtil.nextLong();

		Claim claim = _persistence.create(pk);

		Assert.assertNotNull(claim);

		Assert.assertEquals(claim.getPrimaryKey(), pk);
	}

	@Test
	public void testRemove() throws Exception {
		Claim newClaim = addClaim();

		_persistence.remove(newClaim);

		Claim existingClaim = _persistence.fetchByPrimaryKey(
			newClaim.getPrimaryKey());

		Assert.assertNull(existingClaim);
	}

	@Test
	public void testUpdateNew() throws Exception {
		addClaim();
	}

	@Test
	public void testUpdateExisting() throws Exception {
		long pk = RandomTestUtil.nextLong();

		Claim newClaim = _persistence.create(pk);

		newClaim.setUuid(RandomTestUtil.randomString());

		newClaim.setUserId(RandomTestUtil.nextLong());

		newClaim.setUserPolicyId(RandomTestUtil.nextLong());

		newClaim.setClaimNumber(RandomTestUtil.randomString());

		newClaim.setClaimAmount(RandomTestUtil.nextDouble());

		newClaim.setSubmissionDate(RandomTestUtil.nextDate());

		newClaim.setStatus(RandomTestUtil.randomString());

		newClaim.setRemarks(RandomTestUtil.randomString());

		_claims.add(_persistence.update(newClaim));

		Claim existingClaim = _persistence.findByPrimaryKey(
			newClaim.getPrimaryKey());

		Assert.assertEquals(existingClaim.getUuid(), newClaim.getUuid());
		Assert.assertEquals(existingClaim.getClaimId(), newClaim.getClaimId());
		Assert.assertEquals(existingClaim.getUserId(), newClaim.getUserId());
		Assert.assertEquals(
			existingClaim.getUserPolicyId(), newClaim.getUserPolicyId());
		Assert.assertEquals(
			existingClaim.getClaimNumber(), newClaim.getClaimNumber());
		AssertUtils.assertEquals(
			existingClaim.getClaimAmount(), newClaim.getClaimAmount());
		Assert.assertEquals(
			Time.getShortTimestamp(existingClaim.getSubmissionDate()),
			Time.getShortTimestamp(newClaim.getSubmissionDate()));
		Assert.assertEquals(existingClaim.getStatus(), newClaim.getStatus());
		Assert.assertEquals(existingClaim.getRemarks(), newClaim.getRemarks());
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
	public void testCountByStatus() throws Exception {
		_persistence.countByStatus("");

		_persistence.countByStatus("null");

		_persistence.countByStatus((String)null);
	}

	@Test
	public void testCountByUserPolicyId() throws Exception {
		_persistence.countByUserPolicyId(RandomTestUtil.nextLong());

		_persistence.countByUserPolicyId(0L);
	}

	@Test
	public void testFindByPrimaryKeyExisting() throws Exception {
		Claim newClaim = addClaim();

		Claim existingClaim = _persistence.findByPrimaryKey(
			newClaim.getPrimaryKey());

		Assert.assertEquals(existingClaim, newClaim);
	}

	@Test(expected = NoSuchClaimException.class)
	public void testFindByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		_persistence.findByPrimaryKey(pk);
	}

	@Test
	public void testFindAll() throws Exception {
		_persistence.findAll(
			QueryUtil.ALL_POS, QueryUtil.ALL_POS, getOrderByComparator());
	}

	protected OrderByComparator<Claim> getOrderByComparator() {
		return OrderByComparatorFactoryUtil.create(
			"INSUREX_Claim", "uuid", true, "claimId", true, "userId", true,
			"userPolicyId", true, "claimNumber", true, "claimAmount", true,
			"submissionDate", true, "status", true, "remarks", true);
	}

	@Test
	public void testFetchByPrimaryKeyExisting() throws Exception {
		Claim newClaim = addClaim();

		Claim existingClaim = _persistence.fetchByPrimaryKey(
			newClaim.getPrimaryKey());

		Assert.assertEquals(existingClaim, newClaim);
	}

	@Test
	public void testFetchByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		Claim missingClaim = _persistence.fetchByPrimaryKey(pk);

		Assert.assertNull(missingClaim);
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereAllPrimaryKeysExist()
		throws Exception {

		Claim newClaim1 = addClaim();
		Claim newClaim2 = addClaim();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newClaim1.getPrimaryKey());
		primaryKeys.add(newClaim2.getPrimaryKey());

		Map<Serializable, Claim> claims = _persistence.fetchByPrimaryKeys(
			primaryKeys);

		Assert.assertEquals(2, claims.size());
		Assert.assertEquals(newClaim1, claims.get(newClaim1.getPrimaryKey()));
		Assert.assertEquals(newClaim2, claims.get(newClaim2.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereNoPrimaryKeysExist()
		throws Exception {

		long pk1 = RandomTestUtil.nextLong();

		long pk2 = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(pk1);
		primaryKeys.add(pk2);

		Map<Serializable, Claim> claims = _persistence.fetchByPrimaryKeys(
			primaryKeys);

		Assert.assertTrue(claims.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereSomePrimaryKeysExist()
		throws Exception {

		Claim newClaim = addClaim();

		long pk = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newClaim.getPrimaryKey());
		primaryKeys.add(pk);

		Map<Serializable, Claim> claims = _persistence.fetchByPrimaryKeys(
			primaryKeys);

		Assert.assertEquals(1, claims.size());
		Assert.assertEquals(newClaim, claims.get(newClaim.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithNoPrimaryKeys() throws Exception {
		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		Map<Serializable, Claim> claims = _persistence.fetchByPrimaryKeys(
			primaryKeys);

		Assert.assertTrue(claims.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithOnePrimaryKey() throws Exception {
		Claim newClaim = addClaim();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newClaim.getPrimaryKey());

		Map<Serializable, Claim> claims = _persistence.fetchByPrimaryKeys(
			primaryKeys);

		Assert.assertEquals(1, claims.size());
		Assert.assertEquals(newClaim, claims.get(newClaim.getPrimaryKey()));
	}

	@Test
	public void testActionableDynamicQuery() throws Exception {
		final IntegerWrapper count = new IntegerWrapper();

		ActionableDynamicQuery actionableDynamicQuery =
			ClaimLocalServiceUtil.getActionableDynamicQuery();

		actionableDynamicQuery.setPerformActionMethod(
			new ActionableDynamicQuery.PerformActionMethod<Claim>() {

				@Override
				public void performAction(Claim claim) {
					Assert.assertNotNull(claim);

					count.increment();
				}

			});

		actionableDynamicQuery.performActions();

		Assert.assertEquals(count.getValue(), _persistence.countAll());
	}

	@Test
	public void testDynamicQueryByPrimaryKeyExisting() throws Exception {
		Claim newClaim = addClaim();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			Claim.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq("claimId", newClaim.getClaimId()));

		List<Claim> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(1, result.size());

		Claim existingClaim = result.get(0);

		Assert.assertEquals(existingClaim, newClaim);
	}

	@Test
	public void testDynamicQueryByPrimaryKeyMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			Claim.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq("claimId", RandomTestUtil.nextLong()));

		List<Claim> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testDynamicQueryByProjectionExisting() throws Exception {
		Claim newClaim = addClaim();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			Claim.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("claimId"));

		Object newClaimId = newClaim.getClaimId();

		dynamicQuery.add(
			RestrictionsFactoryUtil.in("claimId", new Object[] {newClaimId}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(1, result.size());

		Object existingClaimId = result.get(0);

		Assert.assertEquals(existingClaimId, newClaimId);
	}

	@Test
	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			Claim.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("claimId"));

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"claimId", new Object[] {RandomTestUtil.nextLong()}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	protected Claim addClaim() throws Exception {
		long pk = RandomTestUtil.nextLong();

		Claim claim = _persistence.create(pk);

		claim.setUuid(RandomTestUtil.randomString());

		claim.setUserId(RandomTestUtil.nextLong());

		claim.setUserPolicyId(RandomTestUtil.nextLong());

		claim.setClaimNumber(RandomTestUtil.randomString());

		claim.setClaimAmount(RandomTestUtil.nextDouble());

		claim.setSubmissionDate(RandomTestUtil.nextDate());

		claim.setStatus(RandomTestUtil.randomString());

		claim.setRemarks(RandomTestUtil.randomString());

		_claims.add(_persistence.update(claim));

		return claim;
	}

	private List<Claim> _claims = new ArrayList<Claim>();
	private ClaimPersistence _persistence;
	private ClassLoader _dynamicQueryClassLoader;

}
// LIFERAY-SERVICE-BUILDER-HASH:-1600342551