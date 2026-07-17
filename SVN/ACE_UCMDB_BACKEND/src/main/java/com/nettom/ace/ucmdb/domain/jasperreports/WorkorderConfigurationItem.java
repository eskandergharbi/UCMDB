package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
public class WorkorderConfigurationItem<T> implements Serializable {
	
	/** serialVersionUID */
    private static final long serialVersionUID = 1L;

	public enum ItemName {
		hasGeneralInfo, hasTopologyDrawing, boards, shelfs, nodeInterfaces, decomissionedBoards, decomissionedShelfs, decomissionedTransceivers, subInterfaces, links, decomissionedLinks, mwConfigurationLinks, virtualInterfaces, vpns, qosCirs, withDiffServe, staticRoutingRecords, ospfRoutingElements, vpnRouterInstanceRecords, staticRoutingTable, staticRoutingScript, isisRoutingElements, bgpPeers, vpnV4Peers, vplsAttributesPeers, vpnInstances, neighborRecords, bgpRouteReflectorClients, accessLists, advancedAccessList, accessListAttributes, interfaceConfigurationMap, unicastAttributesPeers, signalFlows, bgpVplsCommands, isBgpVplsWithScript, isBgpVplsWithTable, bgpMainCommands, isBgpMainWithScript, isBgpMainWithTable, lambdaRoutes , lambdaServices, vpnScript, vpnTable, ospfCommands, ospfNextHops, ospfEntries, ospfFreeCommands, ospfWithScript, ospfWithTable, isisCommands, isisNextHops, isisPreference, isisFreeCommands, isisWithScript, isisWithTable, mplsMainCommands, mplsLdpCommands, md5, mplsLdpRemotePeers, mplsLdpVpnInstance, explicitPath, isMplsWithScript, isMplsWithTable, bgpVpns, bgpVpnImporteRoutes, bgpVpnAggregates, bgpVpnWithScript, bgpVpnWithTable, qosConfigurationIds, bgpVpnV4Aggregates, bgpVpnV4Attributes, bgpVpnV4WithScript, BgpVpnV4WithTable, customViewsData, bgpUnicastAggregateCommand, bgpUnicastWithScript, bgpUnicastWithTable, bgpUnicastCommands, provisioningControllers, provisioningIpVlans, provisioningIpClockServer, provisioningRoutesAggregations, provisioning2GRoutes, provisioning3GRoutes, provisioningDefaultMode, routeMapElements, routeMaps, ifMatchCommandRows, routeMapCommands, routeMapWithTable, routeMapWithScript, elines, displayElineHops, decomissionedL3Links, decomissionedInterfaces, decomissionedSubinterfaces, enableConfiguration, customViews, linksMap, bgpRouteReflectorClientsRecord, interfacesMap, subinterfacesMap, vpnsMap, virtualInterfaceConfiguration, nodeInterfaceConfiguration, subInterfaceConfiguration, mwConfiguration, passiveElements, categories, includeSites, includeNes, includeBoards, includeTransceivers, includeLinks,physicalInterfacesWithScript,virtualInterfacesWithScript;
		
		@Override
		public String toString() {
			switch (this)
			{
				case boards:
					return "Board";
				case shelfs:
					return "Shelf";
				case nodeInterfaces:
					return "Physical Interface";
				case subInterfaces:
					return "SubInterface";
				case links:
					return "Link";
				case virtualInterfaces:
					return "Virtual interface";
				case vpns:
					return "VPN";
				case staticRoutingRecords:
					return "Static Route";
				case ospfRoutingElements:
					return "OSPF Process";
				case isisRoutingElements:
					return "ISIS Process";
				case neighborRecords:
					return "Neighbor Record";
				case bgpRouteReflectorClients:
					return "BGP Route Reflector Client";
				case lambdaRoutes:
					return "Lambda";
				case explicitPath:
					return "MPLS explicit path";
				case routeMapElements:
					return "Route Policy";
				case accessLists:
					return "Access List";
				case advancedAccessList:
					return "Advanced Access List";
				case elines:
					return "E-line";
					
				default:
					return super.toString();
			}
		}
	}
	
	private ItemName itemName;
	private T value;
	private String name;
	private ArrayList<WorkorderConfigurationItem> items = new ArrayList<WorkorderConfigurationItem>();
	
	public WorkorderConfigurationItem() {
		
	}
	
	public WorkorderConfigurationItem(ItemName itemName, T value,String name) {
		this.itemName = itemName;
		this.value = value;
		this.name = name;
		this.items = new ArrayList<WorkorderConfigurationItem>();
	}
	
	public WorkorderConfigurationItem(ItemName itemName) {
		this.itemName = itemName;
	}
	
	@XmlElement
	public ItemName getItemName() {
		return itemName;
	}
	
	protected void setItemName(ItemName itemName) {
		this.itemName = itemName;
	}
	
	@XmlElement
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@XmlElement
	@XmlElementWrapper
	protected ArrayList<WorkorderConfigurationItem> getItems() {
		return items;
	}

	protected void setItems(ArrayList<WorkorderConfigurationItem> items) {
		this.items = items;
	}
	
	public T getValue() {
		return value;
	}
	
	public void setValue(T value) {
		this.value = value ;
	}

	public boolean contains(ItemName itemName,Object value) {
		for(WorkorderConfigurationItem item : items)
			if(value.equals(item.getValue()) && itemName.equals(item.getItemName()))
				return true;
		return false;
	}
	
	public <U> void add(ItemName itemName, U value, String name) {
		items.add(WOItemFactory.generate(itemName, value, name));
	}
	
	public <U> void add(ItemName itemName, U value) {
		items.add(WOItemFactory.generate(itemName, value,""));
	}
	
	public <U> void add(ItemName itemName, Collection<U> values) {
		if(values != null)
			for(U value : values)
				add(itemName, value);
	}
		
	public void clear() {
		items.clear();
	}
	
	public <U> List<U>  get(ItemName itemName,Class<U> clazz) {
		List<U> result = new ArrayList<U>();
		for(WorkorderConfigurationItem<?> item  :items)
			if(itemName.equals(item.getItemName()))
			{
				if(item.getValue().getClass().equals(clazz))
				result.add((U)item.getValue());
                else
	                try
                    {
	                    throw new Exception("The Item Name "+itemName.toString()+"is missused");
                    }
                    catch(Exception e)
                    {
	                    e.printStackTrace();
                    }
			}
		return result;
	}
}
