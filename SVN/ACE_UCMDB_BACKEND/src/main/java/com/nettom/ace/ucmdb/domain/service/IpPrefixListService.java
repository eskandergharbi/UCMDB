package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QIpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMapIpPrefix;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapIpPrefix;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvIPPrefixRecord;
import com.nettom.ace.ucmdb.domain.repository.version.IpPrefixListRepository;

@Service
public class IpPrefixListService extends UcmdbGenericEntityService<IpPrefixList, String, IpPrefixListRepository> {

	@Autowired
	private RouteMapService routeMapService;
	@Autowired
	private RouteMapIpPrefixService routeMapIpPrefixService;

	public List<IpPrefixList> findByVersionIdAndNodeId(String versionId, String nodeId) {
		return getRepository().findByVersionIdAndNodeId(versionId, nodeId);
	}
	
	public IpPrefixList findByVersionIdAndId(String versionId, String nodeId) {
		return getRepository().findByVersionIdAndId(versionId, nodeId).orElse(null);
	}

	public IpPrefixList findByNameAndVersionIdAndNodeId(String name, String versionId, String id) {
		return getRepository().findByNameAndVersionIdAndNodeId(name, versionId, id).orElse(null);
	}
	
	@Transactional
	public void saveIpPrefixList(InvIPPrefixRecord ipPrefixList)
			throws UcmdbException, UcmdbWarning {
		InvNode node = versionService.findByVersionIdAndNodeId(ipPrefixList.getVersionId(), ipPrefixList.getNodeId());

		if (node == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.not.found", node));

		StringBuffer msg = new StringBuffer();

		if (ipPrefixList.getName() == null || ipPrefixList.getName().isEmpty())
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.name.not.found", node.getName()));

		if (ipPrefixList.getSequence() == null || ipPrefixList.getSequence().equals(0))
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.sequence.not.found", "IpPrefixList",
					node.getName(), ipPrefixList.getName()));

		if (ipPrefixList.getStatus() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.status.not.found", "IpPrefixList",
					node.getName(), ipPrefixList.getName()));

		if (ipPrefixList.getAction() == null)
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.action.not.found", "IpPrefixList",
					node.getName(), ipPrefixList.getName()));

		if (ipPrefixList.getNetworkIp() == null || ipPrefixList.getNetworkIp().isEmpty())
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.network.ip.not.found", node.getName(),
					ipPrefixList.getName()));

		if (ipPrefixList.getMask() == null || ipPrefixList.getMask().isEmpty())
			msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.mask.not.found", node.getName(),
					ipPrefixList.getName()));

		IpPrefixList ipPrefixListToSave = null;

		if (ipPrefixList.getId() != null
				&& !ipPrefixList.getId().toLowerCase().contains(node.getObjectId().toLowerCase()))
			ipPrefixListToSave = ipPrefixList.toIpPrefixList();
		else {
			ipPrefixListToSave = new IpPrefixList();
			ipPrefixListToSave.setId(getIdStatic());
		}

		ipPrefixListToSave.setName(ipPrefixList.getName());
		ipPrefixListToSave.setSequence(ipPrefixList.getSequence());
		ipPrefixListToSave.setAction(ipPrefixList.getAction());
		ipPrefixListToSave.setStatus(ipPrefixList.getStatus());
		ipPrefixListToSave.setNetworkIp(ipPrefixList.getNetworkIp());
		ipPrefixListToSave.setMask(ipPrefixList.getMask());
		ipPrefixListToSave.setComparisonTool(ipPrefixList.getComparisonTool());
		ipPrefixListToSave.setCidr1(ipPrefixList.getCidr1());
		ipPrefixListToSave.setCidr2(ipPrefixList.getCidr2());
		ipPrefixListToSave.setDesciption(ipPrefixList.getDescription());
		ipPrefixListToSave.setVersionId(ipPrefixList.getVersionId());
		ipPrefixListToSave.setNodeId(ipPrefixList.getNodeId());

		save(ipPrefixListToSave);

		if (msg.length() != 0)
			throw new UcmdbWarning(msg.toString());

	}

	@Transactional
	public void deleteIpPrefixList(String ipPrefixListId, boolean forceDelete, String versionId) throws UcmdbException, UcmdbWarning {
		IpPrefixList ipPrefixList = findByVersionIdAndId(versionId, ipPrefixListId);
		
		InvNode node = versionService.findByVersionIdAndNodeId(versionId, ipPrefixList.getNodeId());

		if (node == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.not.found", node));

		StringBuffer msg = new StringBuffer();
		
		if (!forceDelete) {
			List<RouteMap> routeMaps = routeMapService.getJPAQueryFactory().select(QRouteMap.routeMap)
					.from(QRouteMap.routeMap).innerJoin(QRouteMapIpPrefix.routeMapIpPrefix)
					.on(QRouteMap.routeMap.id.eq(QRouteMapIpPrefix.routeMapIpPrefix.routeMap))
					.where(QRouteMap.routeMap.versionId.eq(versionId)
							.and(QRouteMap.routeMap.nodeId.eq(ipPrefixList.getNodeId())
									.and(QRouteMapIpPrefix.routeMapIpPrefix.ipPrefixList.eq(ipPrefixList.getId()))))
					.fetch();

			if (routeMaps.size() != 0) {
				msg.append(UcmdbI18nManager.getTextParam("ucmdb.exception.mplsService.ipprefixlist.assigned.route.map",
						ipPrefixList.getName(), node.getName()) + " : \n");
				for (RouteMap routeMap : routeMaps)
					msg.append(routeMap.getIdentifier() + " - ");
				msg.append("\n");
			} else {
				delete(ipPrefixList);
			}
		} else {
			delete(ipPrefixList);

			List<RouteMap> routeMaps = routeMapService.getJPAQueryFactory().select(QRouteMap.routeMap)
					.from(QRouteMap.routeMap).innerJoin(QRouteMapIpPrefix.routeMapIpPrefix)
					.on(QRouteMap.routeMap.id.eq(QRouteMapIpPrefix.routeMapIpPrefix.routeMap))
					.where(QRouteMap.routeMap.versionId.eq(versionId)
							.and(QRouteMap.routeMap.nodeId.eq(ipPrefixList.getNodeId())
									.and(QRouteMapIpPrefix.routeMapIpPrefix.ipPrefixList.eq(ipPrefixList.getId()))))
					.fetch();

			for (RouteMap routeMap : routeMaps)
				for (RouteMapIpPrefix routeMapIpPrefix : routeMapIpPrefixService
						.findAnyMatching(QRouteMapIpPrefix.routeMapIpPrefix.routeMap.eq(routeMap.getId())))
					if (routeMapIpPrefix.getIpPrefixList().equals(ipPrefixList.getId()))
						routeMapIpPrefixService.delete(routeMapIpPrefix);
		}
		if (msg.length() != 0)
			throw new UcmdbWarning(msg.toString());
	}
	
	public List<String> findIpPrefixListNamesVersionIdAndNodeId(String versionId, String nodeId) {
		QIpPrefixList ipPrefixList = QIpPrefixList.ipPrefixList;
		return getJPAQueryFactory().select(ipPrefixList.name).from(ipPrefixList)
				.where(ipPrefixList.nodeId.eq(nodeId).and(ipPrefixList.versionId.eq(versionId)))
				.fetch();
	}
	
	public Boolean checkIfNameExists(String name, String versionId) {
		QIpPrefixList ipPrefixList = QIpPrefixList.ipPrefixList;
		return getRepository().exists(ipPrefixList.name.eq(name).and(ipPrefixList.versionId.eq(versionId)));
	}
}
