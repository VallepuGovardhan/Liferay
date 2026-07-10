/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.test;

import com.insurex.service.exception.NoSuchCustomerProfileException;
import com.insurex.service.model.CustomerProfile;
import com.insurex.service.service.CustomerProfileLocalServiceUtil;
import com.insurex.service.service.persistence.CustomerProfilePersistence;
import com.insurex.service.service.persistence.CustomerProfileUtil;

import com.liferay.arquillian.extension.junit.bridge.junit.Arquillian;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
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
public class CustomerProfilePersistenceTest {

	@ClassRule
	@Rule
	public static final AggregateTestRule aggregateTestRule =
		new AggregateTestRule(
			new LiferayIntegrationTestRule(), PersistenceTestRule.INSTANCE,
			new TransactionalTestRule(
				Propagation.REQUIRED, "com.insurex.service.service"));

	@Before
	public void setUp() {
		_persistence = CustomerProfileUtil.getPersistence();

		Class<?> clazz = _persistence.getClass();

		_dynamicQueryClassLoader = clazz.getClassLoader();
	}

	@After
	public void tearDown() throws Exception {
		Iterator<CustomerProfile> iterator = _customerProfiles.iterator();

		while (iterator.hasNext()) {
			_persistence.remove(iterator.next());

			iterator.remove();
		}
	}

	@Test
	public void testCreate() throws Exception {
		long pk = RandomTestUtil.nextLong();

		CustomerProfile customerProfile = _persistence.create(pk);

		Assert.assertNotNull(customerProfile);

		Assert.assertEquals(customerProfile.getPrimaryKey(), pk);
	}

	@Test
	public void testRemove() throws Exception {
		CustomerProfile newCustomerProfile = addCustomerProfile();

		_persistence.remove(newCustomerProfile);

		CustomerProfile existingCustomerProfile =
			_persistence.fetchByPrimaryKey(newCustomerProfile.getPrimaryKey());

		Assert.assertNull(existingCustomerProfile);
	}

	@Test
	public void testUpdateNew() throws Exception {
		addCustomerProfile();
	}

	@Test
	public void testUpdateExisting() throws Exception {
		long pk = RandomTestUtil.nextLong();

		CustomerProfile newCustomerProfile = _persistence.create(pk);

		newCustomerProfile.setUuid(RandomTestUtil.randomString());

		newCustomerProfile.setCompanyId(RandomTestUtil.nextLong());

		newCustomerProfile.setUserId(RandomTestUtil.nextLong());

		newCustomerProfile.setDateOfBirth(RandomTestUtil.nextDate());

		newCustomerProfile.setPhoneNumber(RandomTestUtil.randomString());

		newCustomerProfile.setKycStatus(RandomTestUtil.randomString());

		newCustomerProfile.setRiskCategory(RandomTestUtil.randomString());

		_customerProfiles.add(_persistence.update(newCustomerProfile));

		CustomerProfile existingCustomerProfile = _persistence.findByPrimaryKey(
			newCustomerProfile.getPrimaryKey());

		Assert.assertEquals(
			existingCustomerProfile.getUuid(), newCustomerProfile.getUuid());
		Assert.assertEquals(
			existingCustomerProfile.getProfileId(),
			newCustomerProfile.getProfileId());
		Assert.assertEquals(
			existingCustomerProfile.getCompanyId(),
			newCustomerProfile.getCompanyId());
		Assert.assertEquals(
			existingCustomerProfile.getUserId(),
			newCustomerProfile.getUserId());
		Assert.assertEquals(
			Time.getShortTimestamp(existingCustomerProfile.getDateOfBirth()),
			Time.getShortTimestamp(newCustomerProfile.getDateOfBirth()));
		Assert.assertEquals(
			existingCustomerProfile.getPhoneNumber(),
			newCustomerProfile.getPhoneNumber());
		Assert.assertEquals(
			existingCustomerProfile.getKycStatus(),
			newCustomerProfile.getKycStatus());
		Assert.assertEquals(
			existingCustomerProfile.getRiskCategory(),
			newCustomerProfile.getRiskCategory());
	}

	@Test
	public void testCountByUuid() throws Exception {
		_persistence.countByUuid("");

		_persistence.countByUuid("null");

		_persistence.countByUuid((String)null);
	}

	@Test
	public void testCountByUuid_C() throws Exception {
		_persistence.countByUuid_C("", RandomTestUtil.nextLong());

		_persistence.countByUuid_C("null", 0L);

		_persistence.countByUuid_C((String)null, 0L);
	}

	@Test
	public void testCountByUserId() throws Exception {
		_persistence.countByUserId(RandomTestUtil.nextLong());

		_persistence.countByUserId(0L);
	}

	@Test
	public void testCountByKycStatus() throws Exception {
		_persistence.countByKycStatus("");

		_persistence.countByKycStatus("null");

		_persistence.countByKycStatus((String)null);
	}

	@Test
	public void testFindByPrimaryKeyExisting() throws Exception {
		CustomerProfile newCustomerProfile = addCustomerProfile();

		CustomerProfile existingCustomerProfile = _persistence.findByPrimaryKey(
			newCustomerProfile.getPrimaryKey());

		Assert.assertEquals(existingCustomerProfile, newCustomerProfile);
	}

	@Test(expected = NoSuchCustomerProfileException.class)
	public void testFindByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		_persistence.findByPrimaryKey(pk);
	}

	@Test
	public void testFindAll() throws Exception {
		_persistence.findAll(
			QueryUtil.ALL_POS, QueryUtil.ALL_POS, getOrderByComparator());
	}

	protected OrderByComparator<CustomerProfile> getOrderByComparator() {
		return OrderByComparatorFactoryUtil.create(
			"INSUREX_CustomerProfile", "uuid", true, "profileId", true,
			"companyId", true, "userId", true, "dateOfBirth", true,
			"phoneNumber", true, "kycStatus", true, "riskCategory", true);
	}

	@Test
	public void testFetchByPrimaryKeyExisting() throws Exception {
		CustomerProfile newCustomerProfile = addCustomerProfile();

		CustomerProfile existingCustomerProfile =
			_persistence.fetchByPrimaryKey(newCustomerProfile.getPrimaryKey());

		Assert.assertEquals(existingCustomerProfile, newCustomerProfile);
	}

	@Test
	public void testFetchByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		CustomerProfile missingCustomerProfile = _persistence.fetchByPrimaryKey(
			pk);

		Assert.assertNull(missingCustomerProfile);
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereAllPrimaryKeysExist()
		throws Exception {

		CustomerProfile newCustomerProfile1 = addCustomerProfile();
		CustomerProfile newCustomerProfile2 = addCustomerProfile();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newCustomerProfile1.getPrimaryKey());
		primaryKeys.add(newCustomerProfile2.getPrimaryKey());

		Map<Serializable, CustomerProfile> customerProfiles =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(2, customerProfiles.size());
		Assert.assertEquals(
			newCustomerProfile1,
			customerProfiles.get(newCustomerProfile1.getPrimaryKey()));
		Assert.assertEquals(
			newCustomerProfile2,
			customerProfiles.get(newCustomerProfile2.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereNoPrimaryKeysExist()
		throws Exception {

		long pk1 = RandomTestUtil.nextLong();

		long pk2 = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(pk1);
		primaryKeys.add(pk2);

		Map<Serializable, CustomerProfile> customerProfiles =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(customerProfiles.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereSomePrimaryKeysExist()
		throws Exception {

		CustomerProfile newCustomerProfile = addCustomerProfile();

		long pk = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newCustomerProfile.getPrimaryKey());
		primaryKeys.add(pk);

		Map<Serializable, CustomerProfile> customerProfiles =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, customerProfiles.size());
		Assert.assertEquals(
			newCustomerProfile,
			customerProfiles.get(newCustomerProfile.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithNoPrimaryKeys() throws Exception {
		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		Map<Serializable, CustomerProfile> customerProfiles =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(customerProfiles.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithOnePrimaryKey() throws Exception {
		CustomerProfile newCustomerProfile = addCustomerProfile();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newCustomerProfile.getPrimaryKey());

		Map<Serializable, CustomerProfile> customerProfiles =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, customerProfiles.size());
		Assert.assertEquals(
			newCustomerProfile,
			customerProfiles.get(newCustomerProfile.getPrimaryKey()));
	}

	@Test
	public void testActionableDynamicQuery() throws Exception {
		final IntegerWrapper count = new IntegerWrapper();

		ActionableDynamicQuery actionableDynamicQuery =
			CustomerProfileLocalServiceUtil.getActionableDynamicQuery();

		actionableDynamicQuery.setPerformActionMethod(
			new ActionableDynamicQuery.PerformActionMethod<CustomerProfile>() {

				@Override
				public void performAction(CustomerProfile customerProfile) {
					Assert.assertNotNull(customerProfile);

					count.increment();
				}

			});

		actionableDynamicQuery.performActions();

		Assert.assertEquals(count.getValue(), _persistence.countAll());
	}

	@Test
	public void testDynamicQueryByPrimaryKeyExisting() throws Exception {
		CustomerProfile newCustomerProfile = addCustomerProfile();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			CustomerProfile.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"profileId", newCustomerProfile.getProfileId()));

		List<CustomerProfile> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(1, result.size());

		CustomerProfile existingCustomerProfile = result.get(0);

		Assert.assertEquals(existingCustomerProfile, newCustomerProfile);
	}

	@Test
	public void testDynamicQueryByPrimaryKeyMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			CustomerProfile.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq("profileId", RandomTestUtil.nextLong()));

		List<CustomerProfile> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testDynamicQueryByProjectionExisting() throws Exception {
		CustomerProfile newCustomerProfile = addCustomerProfile();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			CustomerProfile.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("profileId"));

		Object newProfileId = newCustomerProfile.getProfileId();

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"profileId", new Object[] {newProfileId}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(1, result.size());

		Object existingProfileId = result.get(0);

		Assert.assertEquals(existingProfileId, newProfileId);
	}

	@Test
	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			CustomerProfile.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("profileId"));

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"profileId", new Object[] {RandomTestUtil.nextLong()}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testResetOriginalValues() throws Exception {
		CustomerProfile newCustomerProfile = addCustomerProfile();

		_persistence.clearCache();

		_assertOriginalValues(
			_persistence.findByPrimaryKey(newCustomerProfile.getPrimaryKey()));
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

		CustomerProfile newCustomerProfile = addCustomerProfile();

		if (clearSession) {
			Session session = _persistence.openSession();

			session.flush();

			session.clear();
		}

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			CustomerProfile.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq(
				"profileId", newCustomerProfile.getProfileId()));

		List<CustomerProfile> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		_assertOriginalValues(result.get(0));
	}

	private void _assertOriginalValues(CustomerProfile customerProfile) {
		Assert.assertEquals(
			Long.valueOf(customerProfile.getUserId()),
			ReflectionTestUtil.<Long>invoke(
				customerProfile, "getColumnOriginalValue",
				new Class<?>[] {String.class}, "userId"));
	}

	protected CustomerProfile addCustomerProfile() throws Exception {
		long pk = RandomTestUtil.nextLong();

		CustomerProfile customerProfile = _persistence.create(pk);

		customerProfile.setUuid(RandomTestUtil.randomString());

		customerProfile.setCompanyId(RandomTestUtil.nextLong());

		customerProfile.setUserId(RandomTestUtil.nextLong());

		customerProfile.setDateOfBirth(RandomTestUtil.nextDate());

		customerProfile.setPhoneNumber(RandomTestUtil.randomString());

		customerProfile.setKycStatus(RandomTestUtil.randomString());

		customerProfile.setRiskCategory(RandomTestUtil.randomString());

		_customerProfiles.add(_persistence.update(customerProfile));

		return customerProfile;
	}

	private List<CustomerProfile> _customerProfiles =
		new ArrayList<CustomerProfile>();
	private CustomerProfilePersistence _persistence;
	private ClassLoader _dynamicQueryClassLoader;

}
// LIFERAY-SERVICE-BUILDER-HASH:-944175087