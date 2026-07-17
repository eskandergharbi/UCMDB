package com.nettom.ace.ucmdb.domain.model.utils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceChannel;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceProtection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceXpic;

public class NEInterfaceAssociation implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8495885595568650793L;
	
	private HashMap<String, HashMap<String, InterfaceAssociation>> associations;
	
	private List<InterfaceAssociation> interfaceAssociationList;
	
	private HashMap<String, List<String>> xpics;
	
	private HashMap<String, List<String>> channels;
	
	private HashMap<String, List<String>> protections;
	
	public NEInterfaceAssociation() {
		init();
	}
	
	public NEInterfaceAssociation(Collection<InterfaceAssociation> associations) {
		init();
		if(associations != null)
			for (InterfaceAssociation association : associations)
				addAssociation(association);
	}
	
	private void init() {
		interfaceAssociationList = new ArrayList<InterfaceAssociation>();
		associations = new HashMap<String, HashMap<String, InterfaceAssociation>>();
		xpics = new HashMap<String, List<String>>();
		channels = new HashMap<String, List<String>>();
		protections = new HashMap<String, List<String>>();
	}
	
	public void addAssociation(InterfaceAssociation interfaceAssociation) {
		
		interfaceAssociationList.add(interfaceAssociation);
		if(associations.get(interfaceAssociation.getMainInterfaceKey()) == null)
			associations.put(interfaceAssociation.getMainInterfaceKey(), new HashMap<String, InterfaceAssociation>());
		associations.get(interfaceAssociation.getMainInterfaceKey()).put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
		
		if(interfaceAssociation instanceof InterfaceProtection)
		{
			if(protections.get(interfaceAssociation.getMainInterfaceKey()) == null)
				protections.put(interfaceAssociation.getMainInterfaceKey(), new ArrayList<String>());
			
			protections.get(interfaceAssociation.getMainInterfaceKey()).add(interfaceAssociation.getAssociatedInterfaceKey());
		}
		
		if(interfaceAssociation instanceof InterfaceChannel)
		{
			if(channels.get(interfaceAssociation.getMainInterfaceKey()) == null)
				channels.put(interfaceAssociation.getMainInterfaceKey(), new ArrayList<String>());
			
			channels.get(interfaceAssociation.getMainInterfaceKey()).add(interfaceAssociation.getAssociatedInterfaceKey());
		}
		
		if(interfaceAssociation instanceof InterfaceXpic)
		{
			if(xpics.get(interfaceAssociation.getMainInterfaceKey()) == null)
				xpics.put(interfaceAssociation.getMainInterfaceKey(), new ArrayList<String>());
			
			xpics.get(interfaceAssociation.getMainInterfaceKey()).add(interfaceAssociation.getAssociatedInterfaceKey());
		}
		
	}
	
	public List<InterfaceProtection> getInterfaceProtectionList() {
		return getInterfaceAssociationList(InterfaceProtection.class);
		
	}
	
	public List<InterfaceChannel> getInterfaceChannelList() {
		return getInterfaceAssociationList(InterfaceChannel.class);
	}
	
	public List<InterfaceXpic> getInterfaceXpicList() {
		return getInterfaceAssociationList(InterfaceXpic.class);
	}
	
	public <T extends InterfaceAssociation> List<T> getInterfaceAssociationList(Class<T> type) {
		List<T> result = new ArrayList<T>();
		if(interfaceAssociationList != null)
			for (InterfaceAssociation association : interfaceAssociationList)
				if(association.getClass().isAssignableFrom(type))
					result.add((T) association);
		return result;
	}
	
	public List<InterfaceAssociation> getInterfaceAssociationList() {
		return interfaceAssociationList;
	}
	
	public void setInterfaceAssociation(List<InterfaceAssociation> interfaceAssociation) {
		this.interfaceAssociationList = interfaceAssociation;
		fireAssociationsDataChanged();
	}
	
	public void fireAssociationsDataChanged() {
		associations.clear();
		protections.clear();
		channels.clear();
		xpics.clear();
		if(interfaceAssociationList != null)
		{
			List<InterfaceAssociation> temp = new ArrayList<InterfaceAssociation>(interfaceAssociationList);
			interfaceAssociationList.clear();
			for (InterfaceAssociation association : temp)
				addAssociation(association);
		}
	}
	
	public void clearInterfaceProtection() {
		clearInterfaceAssoication(InterfaceProtection.class);
	}
	
	public void clearInterfaceChannel() {
		clearInterfaceAssoication(InterfaceChannel.class);
	}
	
	public void clearInterfaceXpic() {
		clearInterfaceAssoication(InterfaceXpic.class);
	}
	
	public void removeInterfaceProtection(InterfaceProtection protection) {
		removeAssociation(protection);
	}
	
	public void removeInterfaceChannel(InterfaceChannel channel) {
		removeAssociation(channel);
	}
	
	public void removeInterfaceXpic(InterfaceXpic xpic) {
		removeAssociation(xpic);
	}
	
	public void removeAssociation(InterfaceAssociation association) {
		if(interfaceAssociationList != null)
			interfaceAssociationList.remove(association);
		fireAssociationsDataChanged();
	}
	
	private <T extends InterfaceAssociation> void clearInterfaceAssoication(Class<T> type) {
		List<InterfaceAssociation> result = new ArrayList<InterfaceAssociation>();
		if(interfaceAssociationList != null)
			for (InterfaceAssociation association : interfaceAssociationList)
				if(!association.getClass().isAssignableFrom(type))
					result.add(association);
		setInterfaceAssociation(result);
	}
	
	public <T extends InterfaceAssociation> void addInterfaceAssociations(Collection<T> interfaceAssociations) {
		if(interfaceAssociationList == null)
			interfaceAssociationList = new ArrayList<InterfaceAssociation>();
		interfaceAssociationList.addAll(interfaceAssociations);
	}
	
	public boolean isXpic(String key) {
		for (String main : xpics.keySet())
			if(xpics.get(main).contains(key))
				return true;
		return false;
	}
	
	public boolean isProtection(String key) {
		for (String main : protections.keySet())
			if(protections.get(main).contains(key))
				return true;
		return false;
	}
	
	public boolean isChannel(String key) {
		for (String main : channels.keySet())
			if(channels.get(main).contains(key))
				return true;
		return false;
	}
	
	public boolean hasXpic(String key) {
		return xpics.get(key) != null && xpics.get(key).size() > 0;
	}
	
	public boolean hasProtection(String key) {
		return protections.get(key) != null && protections.get(key).size() > 0;
	}
	
	public List<String> getProtectionsForMain(String key) {
		return protections.get(key);
	}
	
	public List<String> getXpicsForMain(String key) {
		return xpics.get(key);
	}
	
	public LinkedHashMap<String, Map<String, InterfaceAssociation>> getAssociatedPorts(String mainKey) {
		LinkedHashMap<String, Map<String, InterfaceAssociation>> result = new LinkedHashMap<String, Map<String, InterfaceAssociation>>();
		fillMap(result, mainKey);
		return result;
	}
	
	private void fillMap(LinkedHashMap<String, Map<String, InterfaceAssociation>> result, String mainKey) {
		Map<String, InterfaceAssociation> value = result.get(mainKey);
		if(value == null)
		{
			value = new HashMap<String, InterfaceAssociation>();
			result.put(mainKey, value);
		}
		
		List<String> protectionsPorts = protections.get(mainKey);
		if(protectionsPorts != null)
		{
			for (String protection : protectionsPorts)
			{
				InterfaceAssociation interfaceAssociation = associations.get(mainKey).get(protection);
				value.put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
			}
		}
		
		List<String> xpicsPorts = xpics.get(mainKey);
		if(xpicsPorts != null)
		{
			for (String xpic : xpicsPorts)
			{
				InterfaceAssociation interfaceAssociation = associations.get(mainKey).get(xpic);
				value.put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
			}
		}
		
		List<String> channelsPorts = channels.get(mainKey);
		if(channelsPorts != null)
		{
			for (String channel : channelsPorts)
			{
				InterfaceAssociation interfaceAssociation = associations.get(mainKey).get(channel);
				value.put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
			}
			
			for (String channel : channelsPorts)
			{
				fillMap(result, channel);
			}
		}
	}
	
	public String getMainFromAssociatedPort(String key) {
		String value = getMainForXpic(key);
		if(value.isEmpty())
			value = getMainForProtection(key);
		if(value.isEmpty())
			value = getMainForChannel(key);
		return value;
	}
	
	public String getMainForXpic(String key) {
		for (String main : xpics.keySet())
			if(xpics.get(main).contains(key))
				return main;
		return "";
	}
	
	public String getMainForProtection(String key) {
		for (String main : protections.keySet())
			if(protections.get(main).contains(key))
				return main;
		return "";
	}
	
	public String getMainForChannel(String key) {
		for (String main : channels.keySet())
			if(channels.get(main).contains(key))
				return main;
		return "";
	}
	
	
}
