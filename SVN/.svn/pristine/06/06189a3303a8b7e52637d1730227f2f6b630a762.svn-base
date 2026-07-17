package com.nettom.ace.ucmdb.domain.service.view;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpls.route.map.AccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.AccessListService;
import com.nettom.ace.ucmdb.domain.service.IpPrefixListService;
import com.nettom.ace.ucmdb.domain.service.IpVrfRecordService;
import com.nettom.ace.ucmdb.domain.service.RouteMapService;
import com.nettom.ace.ucmdb.domain.service.RoutingTableRecordService;

@Service
public class InvNodeService<E extends InvNode> //extends UcmdbGenericEntityService<InvNode,String>
{
	@Autowired
	private IpVrfRecordService ipVrfRecordService;
	@Autowired
	private RoutingTableRecordService routingTableRecordService;
	@Autowired
	private AccessListService accessListService;
	@Autowired
	private IpPrefixListService ipPrefixListService;
	@Autowired
	private RouteMapService routeMapService;
	
	public void deleteIpRecords(InvNode node) {
		List<IpVrfRecord> ipVrfRecords = new ArrayList<IpVrfRecord>();
		List<RoutingTableRecord> routingTableRecords = new ArrayList<RoutingTableRecord>();
		List<AccessList> accessLists = new ArrayList<AccessList>();
		List<IpPrefixList> ipPrefixLists = new ArrayList<IpPrefixList>();
		List<RouteMap> routeMaps = new ArrayList<RouteMap>();

		List<IpVrfRecord> ipVrfRecordsSource = ipVrfRecordService.findByVpnId(node.getId());
		ipVrfRecords.addAll(ipVrfRecordsSource);

		List<RoutingTableRecord> routingTableRecordsSource = routingTableRecordService
				.findByVersionidAndNodeId(node.getVersionId(), node.getId());
		routingTableRecords.addAll(routingTableRecordsSource);

		List<AccessList> accessListsSource = accessListService.findByVersionIdAndNodeId(node.getVersionId(),
				node.getId());
		accessLists.addAll(accessListsSource);

		List<IpPrefixList> ipPrefixListsSource = ipPrefixListService.findByVersionIdAndNodeId(node.getVersionId(),
				node.getId());
		ipPrefixLists.addAll(ipPrefixListsSource);

		List<RouteMap> routeMapsSource = routeMapService.findByVersionIdAndNodeId(node.getVersionId(), node.getId());
		routeMaps.addAll(routeMapsSource);

		for (IpVrfRecord ipVrfRecord : ipVrfRecords) {
			ipVrfRecordService.delete(ipVrfRecord);
		}
		for (RoutingTableRecord routingTableRecord : routingTableRecords) {
			routingTableRecordService.delete(routingTableRecord);
		}

		for (AccessList accessList : accessLists) {
			accessListService.delete(accessList);
		}
		for (IpPrefixList ipPrefixList : ipPrefixLists) {
			ipPrefixListService.delete(ipPrefixList);
		}
		for (RouteMap routeMap : routeMaps) {
			routeMapService.delete(routeMap);
		}

	}
}
