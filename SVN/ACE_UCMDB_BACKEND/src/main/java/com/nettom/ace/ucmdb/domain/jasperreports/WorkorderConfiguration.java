package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSeeAlso;

import com.nettom.ace.ucmdb.domain.jasperreports.WorkorderConfigurationItem.ItemName;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;


@XmlRootElement(name = "Configuration")
@XmlSeeAlso({ NodeWorkorderConfiguration.class, SiteWorkorderConfiguration.class, GlobalWorkorderConfiguration.class })
public class WorkorderConfiguration implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	protected CoverPageInfo coverPageInfo;
	protected Map<String, String> commentsMap = new HashMap<String, String>();
	protected ArrayList<WorkorderConfigurationItem<?>> filters;
	protected boolean active;
	
	public WorkorderConfiguration() {
		filters = new ArrayList<WorkorderConfigurationItem<?>>();
	}
	
	public WorkorderConfiguration(boolean active) {
		this.active = active;
		filters = new ArrayList<WorkorderConfigurationItem<?>>();
	}
	
	@XmlElement()
	@XmlElementWrapper()
	public ArrayList<WorkorderConfigurationItem<?>> getFilters() {
		
		if(filters == null)
			filters = new ArrayList<WorkorderConfigurationItem<?>>();
		return filters;
	}
	
	public void setFilters(ArrayList<WorkorderConfigurationItem<?>> filters) {
		this.filters = filters;
	}
	
	@XmlElement()
	public CoverPageInfo getCoverPageInfo() {
		return coverPageInfo;
	}
	
	public void setCoverPageInfo(CoverPageInfo coverPageInfo) {
		this.coverPageInfo = coverPageInfo;
	}
	
	public Map<String, String> getCommentsMap() {
		return commentsMap;
	}
	
	public void setCommentsMap(Map<String, String> commentsMap) {
		this.commentsMap = commentsMap;
	}
	
	public boolean isActive() {
		return active;
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}
	
	public List<WorkorderConfigurationItem<?>> get(ItemName itemName) {
		List<WorkorderConfigurationItem<?>> result = new ArrayList<WorkorderConfigurationItem<?>>();
		for (WorkorderConfigurationItem<?> item : filters)
			if(itemName.equals(item.getItemName()))
				result.add(item);
		return result;
	}
	
	public <T> void add(ItemName itemName, T value, String name) {
		filters.add(WOItemFactory.generate(itemName, value, name));
	}
	
	public <T> void add(ItemName itemName, T value) {
		filters.add(WOItemFactory.generate(itemName, value,""));
	}
	
	public <T> void add(ItemName itemName, Collection<T> values) {
		if(values != null)
			for (T value : values)
				add(itemName, value);
	}
	
	public void add(WorkorderConfigurationItem<?> item) {
		filters.add(item);
	}
	
	public <T> List<T> getCollection(ItemName itemName, Class<T> clazz) {
		List<T> result = new ArrayList<T>();
		for (WorkorderConfigurationItem filter : filters)
		{
			if(filter.getValue().getClass().equals(clazz) && filter.getItemName().equals(itemName))
				result.add((T) filter.getValue());
		}
		return result;
	}
	
	public <T> boolean contains(ItemName itemName, T value) {
		for (WorkorderConfigurationItem item : filters)
		{
			if(item.getValue().equals(value) && item.getItemName().equals(itemName))
				return true;
		}
		return false;
	}
	
	public <T, U> boolean contains(ItemName parentName, ItemName childName, T parentValue, U childValue) {
		WorkorderConfigurationItem<?> parent = getItemByValue(parentName, parentValue);
		if(parent != null)
			return parent.contains(childName, childValue);
		return false;
	}
	
	public <T> WorkorderConfigurationItem<?> getItemByValue(ItemName parentName, T value) {
		for (WorkorderConfigurationItem filter : filters)
		{
			if(filter.getItemName().equals(parentName) && filter.getValue().equals(value))
				return filter;
		}
		return null;
	}
	
	public <T> T getUniqueValue(ItemName itemName, Class<T> clazz, T valueIfNull) {
		
		T result = getUniqueValue(itemName, clazz);
		
		if(result == null && valueIfNull != null)
			result = valueIfNull;
		
		return result;
	}
	
	public <T> T getUniqueValue(ItemName itemName, Class<T> clazz) {
		int count = 0;
		T result = null;
		for (WorkorderConfigurationItem filter : filters)
		{
			if(filter.getItemName().equals(itemName))
				
				if(filter.getValue().getClass().equals(clazz))
				{
					result = (T) filter.getValue();
					count++;
					if(count > 1)
						throw new RuntimeException("Multiple values have been found for the Item Name " + itemName.toString());
					
				}
				
				else
					
						throw new RuntimeException("The Item Name " + itemName.toString() + "is missused");
					
			
		}
		return result;
	}
	
	public <T> List<T> getChildValues(ItemName parentName, ItemName childName, Object parentValue, Class<T> clazz) {
		WorkorderConfigurationItem parent = _findFilter(parentName, parentValue);
		return parent.get(childName, clazz);
	}
	
	private <T> WorkorderConfigurationItem<?> _findFilter(ItemName parentName, T value) {
		for (WorkorderConfigurationItem filter : filters)
		{
			if(filter.getItemName().equals(parentName) && filter.getValue().equals(value))
				return filter;
		}
		return null;
	}
	
	public void copy(WorkorderConfiguration configuration) {
		this.filters = configuration.getFilters();
	}
	
	public void reset() {
		this.filters.clear();
		active = false;
		clear(ItemName.customViews);
		commentsMap.clear();
		coverPageInfo = null;
		
	}
	
	public void copyTo(WorkorderConfiguration config) {
		if(coverPageInfo != null)
			config.setCoverPageInfo(coverPageInfo.copyTo(new CoverPageInfo()));
		if(commentsMap != null) 
			config.setCommentsMap(new HashMap<String, String>(commentsMap));
		config.setActive(isActive());
	}
	
	public void clear(ItemName itemName) {
		filters.clear();
	}
	
	public enum InterfaceType {
		Physical, Virtual, SubInterface;
	}
	
	public enum MwConfiguration {
		GeneralInformation, Boards, EquipmentLayout, CivilWork, MwFrequencyPlan;
	}
	
	public enum InterfaceConfiguration {
		IP, ISIS, OSPF, VRRP, VPN, RouteMap, InterfaceAssociation, MPLS, VLAN, IP_VLAN_VRF, QoS;
	}
	
}
