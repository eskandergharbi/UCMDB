package com.nettom.ace.ucmdb.domain.jasperreports;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.annotation.XmlElement;

import com.nettom.ace.ucmdb.domain.jasperreports.WorkorderConfigurationItem.ItemName;
public class NodeWorkorderConfiguration extends ElementWorkorderConfiguration {
	
	
/**
	 * 
	 */
	private static final long serialVersionUID = -7439863376317168179L;
	private String siteName;
	
	public NodeWorkorderConfiguration() {
	}
	public NodeWorkorderConfiguration(String nodeId,String nodeName, String siteName, String nodeType) {
		super(false, nodeId,nodeName, nodeType);
		this.siteName = siteName;
	}
	
	@XmlElement
	public String getSiteName() {
		return siteName;
	}
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	public void resetOnlyConfig() {
	    CoverPageInfo tempCoverPageInfo = coverPageInfo;
	    Map<String, String> tempCommentsMap = new HashMap<String, String>(commentsMap);
	    reset();
	    coverPageInfo = tempCoverPageInfo;
	    commentsMap.putAll(tempCommentsMap);
    }
	
	public NodeWorkorderConfiguration copyTo(NodeWorkorderConfiguration config) {
		config.getFilters().clear();
		config.add(ItemName.hasGeneralInfo,getUniqueValue(ItemName.hasGeneralInfo, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.hasTopologyDrawing,getUniqueValue(ItemName.hasTopologyDrawing, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.withDiffServe,getUniqueValue(ItemName.withDiffServe, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.staticRoutingTable,getUniqueValue(ItemName.staticRoutingTable, Boolean.class, Boolean.FALSE));
		config.add(ItemName.staticRoutingScript,getUniqueValue(ItemName.staticRoutingScript, Boolean.class, Boolean.FALSE));
		config.add(ItemName.isBgpVplsWithScript,getUniqueValue(ItemName.isBgpVplsWithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.isBgpVplsWithTable,getUniqueValue(ItemName.isBgpVplsWithTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.isBgpMainWithScript,getUniqueValue(ItemName.isBgpMainWithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.isBgpMainWithTable,getUniqueValue(ItemName.isBgpMainWithTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.vpnScript,getUniqueValue(ItemName.vpnScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.vpnTable,getUniqueValue(ItemName.vpnTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.ospfWithScript,getUniqueValue(ItemName.ospfWithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.ospfWithTable,getUniqueValue(ItemName.ospfWithTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.isisWithScript,getUniqueValue(ItemName.isisWithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.isisWithTable,getUniqueValue(ItemName.isisWithTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.isMplsWithScript,getUniqueValue(ItemName.isMplsWithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.isMplsWithTable,getUniqueValue(ItemName.isMplsWithTable, Boolean.class, Boolean.FALSE));
		config.add(ItemName.bgpVpnWithScript,getUniqueValue(ItemName.bgpVpnWithScript, Boolean.class, Boolean.FALSE));
		config.add(ItemName.bgpVpnWithTable,getUniqueValue(ItemName.bgpVpnWithTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.bgpVpnV4WithScript,getUniqueValue(ItemName.bgpVpnV4WithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.BgpVpnV4WithTable,getUniqueValue(ItemName.BgpVpnV4WithTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.bgpUnicastWithScript,getUniqueValue(ItemName.bgpUnicastWithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.bgpUnicastWithTable,getUniqueValue(ItemName.bgpUnicastWithTable, Boolean.class, Boolean.FALSE));
		config.add(ItemName.routeMapWithTable,getUniqueValue(ItemName.routeMapWithTable, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.routeMapWithScript,getUniqueValue(ItemName.routeMapWithScript, Boolean.class, Boolean.FALSE)); 
		config.add(ItemName.displayElineHops,getUniqueValue(ItemName.displayElineHops, Boolean.class, Boolean.FALSE));
		config.getFilters().addAll(get(ItemName.nodeInterfaceConfiguration));
		config.getFilters().addAll(get(ItemName.subInterfaceConfiguration));
		config.getFilters().addAll(get(ItemName.virtualInterfaceConfiguration));
		config.getFilters().addAll(get(ItemName.categories));
		config.getFilters().addAll(get(ItemName.boards));
		config.getFilters().addAll(get(ItemName.shelfs));
		config.getFilters().addAll(get(ItemName.nodeInterfaces));
		config.getFilters().addAll(get(ItemName.subInterfaces));
		config.getFilters().addAll(get(ItemName.qosConfigurationIds));
		config.getFilters().addAll(get(ItemName.virtualInterfaces));
		config.getFilters().addAll(get(ItemName.vpns));
		config.getFilters().addAll(get(ItemName.staticRoutingRecords));
		config.getFilters().addAll(get(ItemName.routeMapElements));
		config.getFilters().addAll(get(ItemName.ospfRoutingElements));
		config.getFilters().addAll(get(ItemName.isisRoutingElements));
		config.getFilters().addAll(get(ItemName.bgpMainCommands));
		config.getFilters().addAll(get(ItemName.bgpVplsCommands));
		config.getFilters().addAll(get(ItemName.bgpUnicastCommands));
		config.getFilters().addAll(get(ItemName.bgpVpnV4Attributes));
		config.getFilters().addAll(get(ItemName.accessLists));
		config.getFilters().addAll(get(ItemName.accessListAttributes));
		config.getFilters().addAll(get(ItemName.advancedAccessList));
		config.getFilters().addAll(get(ItemName.mplsMainCommands));
		config.getFilters().addAll(get(ItemName.mplsLdpCommands));
		config.getFilters().addAll(get(ItemName.provisioningRoutesAggregations));
		config.getFilters().addAll(get(ItemName.provisioning2GRoutes));
		config.getFilters().addAll(get(ItemName.provisioning3GRoutes));
		config.getFilters().addAll(get(ItemName.elines));
		
		return config;
	}

}
