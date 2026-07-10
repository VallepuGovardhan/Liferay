/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.insurex.service.service.persistence.impl;

import com.insurex.service.exception.NoSuchPolicyMasterException;
import com.insurex.service.model.PolicyMaster;
import com.insurex.service.model.PolicyMasterTable;
import com.insurex.service.model.impl.PolicyMasterImpl;
import com.insurex.service.model.impl.PolicyMasterModelImpl;
import com.insurex.service.service.persistence.PolicyMasterPersistence;
import com.insurex.service.service.persistence.PolicyMasterUtil;
import com.insurex.service.service.persistence.impl.constants.INSUREXPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.uuid.PortalUUIDUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the policy master service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = PolicyMasterPersistence.class)
public class PolicyMasterPersistenceImpl
	extends BasePersistenceImpl<PolicyMaster>
	implements PolicyMasterPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>PolicyMasterUtil</code> to access the policy master persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		PolicyMasterImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindByUuid;
	private FinderPath _finderPathWithoutPaginationFindByUuid;
	private FinderPath _finderPathCountByUuid;

	/**
	 * Returns all the policy masters where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the policy masters where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
	}

	/**
	 * Returns an ordered range of all the policy masters where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the policy masters where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUuid;
				finderArgs = new Object[] {uuid};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUuid;
			finderArgs = new Object[] {uuid, start, end, orderByComparator};
		}

		List<PolicyMaster> list = null;

		if (useFinderCache) {
			list = (List<PolicyMaster>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (PolicyMaster policyMaster : list) {
					if (!uuid.equals(policyMaster.getUuid())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_POLICYMASTER_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(PolicyMasterModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				list = (List<PolicyMaster>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first policy master in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	@Override
	public PolicyMaster findByUuid_First(
			String uuid, OrderByComparator<PolicyMaster> orderByComparator)
		throws NoSuchPolicyMasterException {

		PolicyMaster policyMaster = fetchByUuid_First(uuid, orderByComparator);

		if (policyMaster != null) {
			return policyMaster;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchPolicyMasterException(sb.toString());
	}

	/**
	 * Returns the first policy master in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	@Override
	public PolicyMaster fetchByUuid_First(
		String uuid, OrderByComparator<PolicyMaster> orderByComparator) {

		List<PolicyMaster> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the policy masters where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (PolicyMaster policyMaster :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(policyMaster);
		}
	}

	/**
	 * Returns the number of policy masters where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching policy masters
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_POLICYMASTER_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_UUID_UUID_2 =
		"policyMaster.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(policyMaster.uuid IS NULL OR policyMaster.uuid = '')";

	private FinderPath _finderPathWithPaginationFindByPolicyType;
	private FinderPath _finderPathWithoutPaginationFindByPolicyType;
	private FinderPath _finderPathCountByPolicyType;

	/**
	 * Returns all the policy masters where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @return the matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByPolicyType(String policyType) {
		return findByPolicyType(
			policyType, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the policy masters where policyType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param policyType the policy type
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end) {

		return findByPolicyType(policyType, start, end, null);
	}

	/**
	 * Returns an ordered range of all the policy masters where policyType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param policyType the policy type
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator) {

		return findByPolicyType(
			policyType, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the policy masters where policyType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param policyType the policy type
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByPolicyType(
		String policyType, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		policyType = Objects.toString(policyType, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByPolicyType;
				finderArgs = new Object[] {policyType};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByPolicyType;
			finderArgs = new Object[] {
				policyType, start, end, orderByComparator
			};
		}

		List<PolicyMaster> list = null;

		if (useFinderCache) {
			list = (List<PolicyMaster>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (PolicyMaster policyMaster : list) {
					if (!policyType.equals(policyMaster.getPolicyType())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_POLICYMASTER_WHERE);

			boolean bindPolicyType = false;

			if (policyType.isEmpty()) {
				sb.append(_FINDER_COLUMN_POLICYTYPE_POLICYTYPE_3);
			}
			else {
				bindPolicyType = true;

				sb.append(_FINDER_COLUMN_POLICYTYPE_POLICYTYPE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(PolicyMasterModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindPolicyType) {
					queryPos.add(policyType);
				}

				list = (List<PolicyMaster>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first policy master in the ordered set where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	@Override
	public PolicyMaster findByPolicyType_First(
			String policyType,
			OrderByComparator<PolicyMaster> orderByComparator)
		throws NoSuchPolicyMasterException {

		PolicyMaster policyMaster = fetchByPolicyType_First(
			policyType, orderByComparator);

		if (policyMaster != null) {
			return policyMaster;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("policyType=");
		sb.append(policyType);

		sb.append("}");

		throw new NoSuchPolicyMasterException(sb.toString());
	}

	/**
	 * Returns the first policy master in the ordered set where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	@Override
	public PolicyMaster fetchByPolicyType_First(
		String policyType, OrderByComparator<PolicyMaster> orderByComparator) {

		List<PolicyMaster> list = findByPolicyType(
			policyType, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the policy masters where policyType = &#63; from the database.
	 *
	 * @param policyType the policy type
	 */
	@Override
	public void removeByPolicyType(String policyType) {
		for (PolicyMaster policyMaster :
				findByPolicyType(
					policyType, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(policyMaster);
		}
	}

	/**
	 * Returns the number of policy masters where policyType = &#63;.
	 *
	 * @param policyType the policy type
	 * @return the number of matching policy masters
	 */
	@Override
	public int countByPolicyType(String policyType) {
		policyType = Objects.toString(policyType, "");

		FinderPath finderPath = _finderPathCountByPolicyType;

		Object[] finderArgs = new Object[] {policyType};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_POLICYMASTER_WHERE);

			boolean bindPolicyType = false;

			if (policyType.isEmpty()) {
				sb.append(_FINDER_COLUMN_POLICYTYPE_POLICYTYPE_3);
			}
			else {
				bindPolicyType = true;

				sb.append(_FINDER_COLUMN_POLICYTYPE_POLICYTYPE_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindPolicyType) {
					queryPos.add(policyType);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_POLICYTYPE_POLICYTYPE_2 =
		"policyMaster.policyType = ?";

	private static final String _FINDER_COLUMN_POLICYTYPE_POLICYTYPE_3 =
		"(policyMaster.policyType IS NULL OR policyMaster.policyType = '')";

	private FinderPath _finderPathWithPaginationFindByActiveStatus;
	private FinderPath _finderPathWithoutPaginationFindByActiveStatus;
	private FinderPath _finderPathCountByActiveStatus;

	/**
	 * Returns all the policy masters where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @return the matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByActiveStatus(boolean isActive) {
		return findByActiveStatus(
			isActive, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the policy masters where isActive = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param isActive the is active
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end) {

		return findByActiveStatus(isActive, start, end, null);
	}

	/**
	 * Returns an ordered range of all the policy masters where isActive = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param isActive the is active
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator) {

		return findByActiveStatus(
			isActive, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the policy masters where isActive = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param isActive the is active
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching policy masters
	 */
	@Override
	public List<PolicyMaster> findByActiveStatus(
		boolean isActive, int start, int end,
		OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByActiveStatus;
				finderArgs = new Object[] {isActive};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByActiveStatus;
			finderArgs = new Object[] {isActive, start, end, orderByComparator};
		}

		List<PolicyMaster> list = null;

		if (useFinderCache) {
			list = (List<PolicyMaster>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (PolicyMaster policyMaster : list) {
					if (isActive != policyMaster.isIsActive()) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_POLICYMASTER_WHERE);

			sb.append(_FINDER_COLUMN_ACTIVESTATUS_ISACTIVE_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(PolicyMasterModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(isActive);

				list = (List<PolicyMaster>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first policy master in the ordered set where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master
	 * @throws NoSuchPolicyMasterException if a matching policy master could not be found
	 */
	@Override
	public PolicyMaster findByActiveStatus_First(
			boolean isActive, OrderByComparator<PolicyMaster> orderByComparator)
		throws NoSuchPolicyMasterException {

		PolicyMaster policyMaster = fetchByActiveStatus_First(
			isActive, orderByComparator);

		if (policyMaster != null) {
			return policyMaster;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("isActive=");
		sb.append(isActive);

		sb.append("}");

		throw new NoSuchPolicyMasterException(sb.toString());
	}

	/**
	 * Returns the first policy master in the ordered set where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching policy master, or <code>null</code> if a matching policy master could not be found
	 */
	@Override
	public PolicyMaster fetchByActiveStatus_First(
		boolean isActive, OrderByComparator<PolicyMaster> orderByComparator) {

		List<PolicyMaster> list = findByActiveStatus(
			isActive, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Removes all the policy masters where isActive = &#63; from the database.
	 *
	 * @param isActive the is active
	 */
	@Override
	public void removeByActiveStatus(boolean isActive) {
		for (PolicyMaster policyMaster :
				findByActiveStatus(
					isActive, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(policyMaster);
		}
	}

	/**
	 * Returns the number of policy masters where isActive = &#63;.
	 *
	 * @param isActive the is active
	 * @return the number of matching policy masters
	 */
	@Override
	public int countByActiveStatus(boolean isActive) {
		FinderPath finderPath = _finderPathCountByActiveStatus;

		Object[] finderArgs = new Object[] {isActive};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_POLICYMASTER_WHERE);

			sb.append(_FINDER_COLUMN_ACTIVESTATUS_ISACTIVE_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(isActive);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_ACTIVESTATUS_ISACTIVE_2 =
		"policyMaster.isActive = ?";

	public PolicyMasterPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");

		setDBColumnNames(dbColumnNames);

		setModelClass(PolicyMaster.class);

		setModelImplClass(PolicyMasterImpl.class);
		setModelPKClass(long.class);

		setTable(PolicyMasterTable.INSTANCE);
	}

	/**
	 * Caches the policy master in the entity cache if it is enabled.
	 *
	 * @param policyMaster the policy master
	 */
	@Override
	public void cacheResult(PolicyMaster policyMaster) {
		entityCache.putResult(
			PolicyMasterImpl.class, policyMaster.getPrimaryKey(), policyMaster);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the policy masters in the entity cache if it is enabled.
	 *
	 * @param policyMasters the policy masters
	 */
	@Override
	public void cacheResult(List<PolicyMaster> policyMasters) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (policyMasters.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (PolicyMaster policyMaster : policyMasters) {
			if (entityCache.getResult(
					PolicyMasterImpl.class, policyMaster.getPrimaryKey()) ==
						null) {

				cacheResult(policyMaster);
			}
		}
	}

	/**
	 * Clears the cache for all policy masters.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(PolicyMasterImpl.class);

		finderCache.clearCache(PolicyMasterImpl.class);
	}

	/**
	 * Clears the cache for the policy master.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(PolicyMaster policyMaster) {
		entityCache.removeResult(PolicyMasterImpl.class, policyMaster);
	}

	@Override
	public void clearCache(List<PolicyMaster> policyMasters) {
		for (PolicyMaster policyMaster : policyMasters) {
			entityCache.removeResult(PolicyMasterImpl.class, policyMaster);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(PolicyMasterImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(PolicyMasterImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new policy master with the primary key. Does not add the policy master to the database.
	 *
	 * @param policyMasterId the primary key for the new policy master
	 * @return the new policy master
	 */
	@Override
	public PolicyMaster create(long policyMasterId) {
		PolicyMaster policyMaster = new PolicyMasterImpl();

		policyMaster.setNew(true);
		policyMaster.setPrimaryKey(policyMasterId);

		String uuid = PortalUUIDUtil.generate();

		policyMaster.setUuid(uuid);

		return policyMaster;
	}

	/**
	 * Removes the policy master with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master that was removed
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	@Override
	public PolicyMaster remove(long policyMasterId)
		throws NoSuchPolicyMasterException {

		return remove((Serializable)policyMasterId);
	}

	/**
	 * Removes the policy master with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the policy master
	 * @return the policy master that was removed
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	@Override
	public PolicyMaster remove(Serializable primaryKey)
		throws NoSuchPolicyMasterException {

		Session session = null;

		try {
			session = openSession();

			PolicyMaster policyMaster = (PolicyMaster)session.get(
				PolicyMasterImpl.class, primaryKey);

			if (policyMaster == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchPolicyMasterException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(policyMaster);
		}
		catch (NoSuchPolicyMasterException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected PolicyMaster removeImpl(PolicyMaster policyMaster) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(policyMaster)) {
				policyMaster = (PolicyMaster)session.get(
					PolicyMasterImpl.class, policyMaster.getPrimaryKeyObj());
			}

			if (policyMaster != null) {
				session.delete(policyMaster);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (policyMaster != null) {
			clearCache(policyMaster);
		}

		return policyMaster;
	}

	@Override
	public PolicyMaster updateImpl(PolicyMaster policyMaster) {
		boolean isNew = policyMaster.isNew();

		if (!(policyMaster instanceof PolicyMasterModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(policyMaster.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					policyMaster);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in policyMaster proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom PolicyMaster implementation " +
					policyMaster.getClass());
		}

		PolicyMasterModelImpl policyMasterModelImpl =
			(PolicyMasterModelImpl)policyMaster;

		if (Validator.isNull(policyMaster.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			policyMaster.setUuid(uuid);
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(policyMaster);
			}
			else {
				policyMaster = (PolicyMaster)session.merge(policyMaster);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			PolicyMasterImpl.class, policyMasterModelImpl, false, true);

		if (isNew) {
			policyMaster.setNew(false);
		}

		policyMaster.resetOriginalValues();

		return policyMaster;
	}

	/**
	 * Returns the policy master with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the policy master
	 * @return the policy master
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	@Override
	public PolicyMaster findByPrimaryKey(Serializable primaryKey)
		throws NoSuchPolicyMasterException {

		PolicyMaster policyMaster = fetchByPrimaryKey(primaryKey);

		if (policyMaster == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchPolicyMasterException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return policyMaster;
	}

	/**
	 * Returns the policy master with the primary key or throws a <code>NoSuchPolicyMasterException</code> if it could not be found.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master
	 * @throws NoSuchPolicyMasterException if a policy master with the primary key could not be found
	 */
	@Override
	public PolicyMaster findByPrimaryKey(long policyMasterId)
		throws NoSuchPolicyMasterException {

		return findByPrimaryKey((Serializable)policyMasterId);
	}

	/**
	 * Returns the policy master with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param policyMasterId the primary key of the policy master
	 * @return the policy master, or <code>null</code> if a policy master with the primary key could not be found
	 */
	@Override
	public PolicyMaster fetchByPrimaryKey(long policyMasterId) {
		return fetchByPrimaryKey((Serializable)policyMasterId);
	}

	/**
	 * Returns all the policy masters.
	 *
	 * @return the policy masters
	 */
	@Override
	public List<PolicyMaster> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the policy masters.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @return the range of policy masters
	 */
	@Override
	public List<PolicyMaster> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the policy masters.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of policy masters
	 */
	@Override
	public List<PolicyMaster> findAll(
		int start, int end, OrderByComparator<PolicyMaster> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the policy masters.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>PolicyMasterModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of policy masters
	 * @param end the upper bound of the range of policy masters (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of policy masters
	 */
	@Override
	public List<PolicyMaster> findAll(
		int start, int end, OrderByComparator<PolicyMaster> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<PolicyMaster> list = null;

		if (useFinderCache) {
			list = (List<PolicyMaster>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_POLICYMASTER);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_POLICYMASTER;

				sql = sql.concat(PolicyMasterModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<PolicyMaster>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the policy masters from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (PolicyMaster policyMaster : findAll()) {
			remove(policyMaster);
		}
	}

	/**
	 * Returns the number of policy masters.
	 *
	 * @return the number of policy masters
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_POLICYMASTER);

				count = (Long)query.uniqueResult();

				finderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	public Set<String> getBadColumnNames() {
		return _badColumnNames;
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "policyMasterId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_POLICYMASTER;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return PolicyMasterModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the policy master persistence.
	 */
	@Activate
	public void activate() {
		_valueObjectFinderCacheListThreshold = GetterUtil.getInteger(
			PropsUtil.get(PropsKeys.VALUE_OBJECT_FINDER_CACHE_LIST_THRESHOLD));

		_finderPathWithPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathWithPaginationFindByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUuid",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"uuid_"}, true);

		_finderPathWithoutPaginationFindByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			true);

		_finderPathCountByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			false);

		_finderPathWithPaginationFindByPolicyType = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPolicyType",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"policyType"}, true);

		_finderPathWithoutPaginationFindByPolicyType = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPolicyType",
			new String[] {String.class.getName()}, new String[] {"policyType"},
			true);

		_finderPathCountByPolicyType = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPolicyType",
			new String[] {String.class.getName()}, new String[] {"policyType"},
			false);

		_finderPathWithPaginationFindByActiveStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByActiveStatus",
			new String[] {
				Boolean.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"isActive"}, true);

		_finderPathWithoutPaginationFindByActiveStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByActiveStatus",
			new String[] {Boolean.class.getName()}, new String[] {"isActive"},
			true);

		_finderPathCountByActiveStatus = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByActiveStatus",
			new String[] {Boolean.class.getName()}, new String[] {"isActive"},
			false);

		PolicyMasterUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		PolicyMasterUtil.setPersistence(null);

		entityCache.removeCache(PolicyMasterImpl.class.getName());
	}

	@Override
	@Reference(
		target = INSUREXPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = INSUREXPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = INSUREXPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_POLICYMASTER =
		"SELECT policyMaster FROM PolicyMaster policyMaster";

	private static final String _SQL_SELECT_POLICYMASTER_WHERE =
		"SELECT policyMaster FROM PolicyMaster policyMaster WHERE ";

	private static final String _SQL_COUNT_POLICYMASTER =
		"SELECT COUNT(policyMaster) FROM PolicyMaster policyMaster";

	private static final String _SQL_COUNT_POLICYMASTER_WHERE =
		"SELECT COUNT(policyMaster) FROM PolicyMaster policyMaster WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "policyMaster.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No PolicyMaster exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No PolicyMaster exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		PolicyMasterPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-2097600610