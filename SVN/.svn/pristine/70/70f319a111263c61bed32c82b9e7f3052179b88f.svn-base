package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.AccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpStandardAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMapAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMapIpPrefix;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.StandardAccessList;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvAccessListRecord;
import com.nettom.ace.ucmdb.domain.repository.version.AccessListRepository;

@Service
public class AccessListService extends UcmdbGenericEntityService<AccessList, String, AccessListRepository> {

	@Autowired
	private RouteMapService routeMapService;
	@Autowired
	private RouteMapAccessListService routeMapAccessListService;

	public List<AccessList> findByVersionIdAndNodeId(String versionId, String nodeId) {
		return getRepository().findByVersionIdAndNodeId(versionId, nodeId);
	}

	public AccessList findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id).orElse(null);
	}
	
	public AccessList findByIdentifierAndVersionIdAndNodeId(String identifier, String versionId, String id) {
		return getRepository().findByIdentifierAndVersionIdAndNodeId(identifier, versionId, id).orElse(null);
	}

	@Transactional
	public void saveStandardAccessLists(InvAccessListRecord standardAccessList) throws UcmdbException, UcmdbWarning {
		InvNode node = versionService.findByVersionIdAndNodeId(standardAccessList.getVersionId(),
				standardAccessList.getNodeId());

		if (node == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.not.found", node));

		StringBuffer msg = new StringBuffer();
		boolean isIpStandard = true;
		boolean isAny = standardAccessList.getIsAny();

		if (standardAccessList.getIdentifier() == null || standardAccessList.getIdentifier().isEmpty())
			msg.append(
					UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.identifier.not.found", node.getName()));

		if (standardAccessList.getSequence() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.sequence.not.found", "AccessList",
					node.getName(), standardAccessList.getIdentifier()));

		if (!(standardAccessList.toIpStandardAccessList() instanceof IpStandardAccessList)) {
			isIpStandard = false;
			if (!versionService.isIntegerFormat(standardAccessList.getIdentifier()))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.identifier.should.be.integer",
						standardAccessList.getIdentifier(), "Standard", node.getName()));
		}

		if (!isAny) {
			if (standardAccessList.getSrcIp() == null || standardAccessList.getSrcIp().isEmpty()
					|| standardAccessList.getSrcIp().equals("0.0.0.0"))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.src.ip.not.found", node.getName(),
						standardAccessList.getIdentifier()));

			if (standardAccessList.getSrcMask() == null || standardAccessList.getSrcMask().isEmpty()
					|| standardAccessList.getSrcMask().equals("0.0.0.0"))
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.src.mask.not.found",
						node.getName(), standardAccessList.getIdentifier()));
		}

		if (standardAccessList.getStatus() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.status.not.found", node.getName(),
					standardAccessList.getIdentifier()));

		if (standardAccessList.getAction() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.action.not.found", node.getName(),
					standardAccessList.getIdentifier()));

		StandardAccessList standardAccessListToSave = null;

		if (standardAccessList.getId() != null
				&& !standardAccessList.getId().toLowerCase().contains(node.getObjectId().toLowerCase()))
			standardAccessListToSave = standardAccessList.toIpStandardAccessList();
		else {
			if (isIpStandard)
				standardAccessListToSave = new IpStandardAccessList();
			else
				standardAccessListToSave = new StandardAccessList();
			standardAccessListToSave.setId(getIdStatic());
		}

		standardAccessListToSave.setIdentifier(standardAccessList.getIdentifier());
		standardAccessListToSave.setSequence(standardAccessList.getSequence());
		standardAccessListToSave.setSrcIp(standardAccessList.getSrcIp());
		standardAccessListToSave.setSrcMask(standardAccessList.getSrcMask());
		standardAccessListToSave.setAny(standardAccessList.getIsAny());
		standardAccessListToSave.setAction(standardAccessList.getAction());
		standardAccessListToSave.setDescription(standardAccessList.getDescription());
		standardAccessListToSave.setNodeId(standardAccessList.getNodeId());
		standardAccessListToSave.setStatus(standardAccessList.getStatus());
		standardAccessListToSave.setVersionId(standardAccessList.getVersionId());
		
		save(standardAccessListToSave);

		if (msg.length() != 0)
			throw new UcmdbWarning(msg.toString());
	}

	@Transactional
	public void deleteAccessList(String accessListId, boolean forceDelete, String versionId)
			throws UcmdbException, UcmdbWarning {
		AccessList accessList = findByVersionIdAndId(versionId, accessListId);

		if (accessList != null && accessList.getId() != null) {
			InvNode node = versionService.findByVersionIdAndNodeId(versionId, accessList.getNodeId());

			if (node == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.not.found", node));

			StringBuffer msg = new StringBuffer();

			if (!forceDelete) {
				QRouteMap routeMap_ = QRouteMap.routeMap;
				QRouteMapAccessList routeMapAccessList = QRouteMapAccessList.routeMapAccessList;
				QRouteMapIpPrefix routeMapIpPrefix = QRouteMapIpPrefix.routeMapIpPrefix;

				List<RouteMap> routeMaps = routeMapService.getJPAQueryFactory().select(routeMap_).from(routeMap_)
						.innerJoin(routeMapAccessList).on(routeMap_.id.eq(routeMapAccessList.routeMap))
						.innerJoin(routeMapIpPrefix).on(routeMap_.id.eq(routeMapIpPrefix.routeMap))
						.where(routeMap_.versionId.eq(versionId).and(routeMap_.nodeId.eq(accessList.getNodeId()))
								.and(routeMapAccessList.accessList.eq(accessList.getId())))
						.fetch();

				if (routeMaps.size() != 0) {
					msg.append(
							UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.accessList.assigned.route.map",
									accessList.getIdentifier(), node.getName()));

					for (RouteMap routeMap : routeMaps)
						msg.append(routeMap.getIdentifier() + " - ");
					msg.append("\n");
				} else
					delete(accessList);
			} else {
				delete(accessList);

				QRouteMap routeMap_ = QRouteMap.routeMap;
				QRouteMapAccessList routeMapAccessList_ = QRouteMapAccessList.routeMapAccessList;
				QRouteMapIpPrefix routeMapIpPrefix = QRouteMapIpPrefix.routeMapIpPrefix;

				List<RouteMap> routeMaps = routeMapService.getJPAQueryFactory().select(routeMap_).from(routeMap_)
						.innerJoin(routeMapAccessList_).on(routeMap_.id.eq(routeMapAccessList_.routeMap))
						.innerJoin(routeMapIpPrefix).on(routeMap_.id.eq(routeMapIpPrefix.routeMap))
						.where(routeMap_.versionId.eq(versionId).and(routeMap_.nodeId.eq(accessList.getNodeId()))
								.and(routeMapAccessList_.accessList.eq(accessList.getId())))
						.fetch();

				for (RouteMap routeMap : routeMaps)
					for (RouteMapAccessList routeMapAccessList : routeMapAccessListService
							.findAnyMatching(QRouteMapAccessList.routeMapAccessList.routeMap.eq(routeMap.getId())))
						if (routeMapAccessList.getAccessList().equals(accessList.getId()))
							routeMapAccessListService.delete(routeMapAccessList);
			}
			if (msg.length() != 0)
				throw new UcmdbWarning(msg.toString());
		}
	}
	
	public List<String> getIdentifiersByVersionIdAndNodeId(String versionId, String nodeId) {
		QAccessList accessList = QAccessList.accessList;
		return getJPAQueryFactory().select(accessList.identifier).from(accessList)
        .where(accessList.versionId.eq(versionId)
                .and(accessList.nodeId.eq(nodeId)))
         .fetch();
	}
	
	public Boolean checkIfIdentifierExists(String identifier, String versionId) {
		QAccessList accessList = QAccessList.accessList;
		return getRepository().exists(accessList.versionId.eq(versionId)
                .and(accessList.identifier.eq(identifier)));
	}
}
