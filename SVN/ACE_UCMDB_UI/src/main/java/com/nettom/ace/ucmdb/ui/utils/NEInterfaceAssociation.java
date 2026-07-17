package com.nettom.ace.ucmdb.ui.utils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvInterfaceAssociation;

public class NEInterfaceAssociation implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8495885595568650793L;
	
	private HashMap<String, HashMap<String, InvInterfaceAssociation>> associations;
	
	private List<InvInterfaceAssociation> interfaceAssociationList;
	
	private HashMap<String, List<String>> xpics;
	
	private HashMap<String, List<String>> channels;
	
	private HashMap<String, List<String>> protections;
	
	public NEInterfaceAssociation() {
		init();
	}

	public NEInterfaceAssociation(Collection<InvInterfaceAssociation> associations) {
		init();
		if(associations != null)
			for (InvInterfaceAssociation association : associations)
				addAssociation(association);
	}
	private void init() {
		interfaceAssociationList = new ArrayList<InvInterfaceAssociation>();
		associations = new HashMap<String, HashMap<String, InvInterfaceAssociation>>();
		xpics = new HashMap<String, List<String>>();
		channels = new HashMap<String, List<String>>();
		protections = new HashMap<String, List<String>>();
	}
public void addAssociation(InvInterfaceAssociation interfaceAssociation) {
		
		interfaceAssociationList.add(interfaceAssociation);
		if(associations.get(interfaceAssociation.getMainInterfaceKey()) == null)
			associations.put(interfaceAssociation.getMainInterfaceKey(), new HashMap<String, InvInterfaceAssociation>());
		associations.get(interfaceAssociation.getMainInterfaceKey()).put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
		
		if("InterfaceProtection".equals(interfaceAssociation.getDtype()))
		{
			if(protections.get(interfaceAssociation.getMainInterfaceKey()) == null)
				protections.put(interfaceAssociation.getMainInterfaceKey(), new ArrayList<String>());
			
			protections.get(interfaceAssociation.getMainInterfaceKey()).add(interfaceAssociation.getAssociatedInterfaceKey());
		}
		
		if("InterfaceChannel".equals(interfaceAssociation.getDtype()) )
		{
			if(channels.get(interfaceAssociation.getMainInterfaceKey()) == null)
				channels.put(interfaceAssociation.getMainInterfaceKey(), new ArrayList<String>());
			
			channels.get(interfaceAssociation.getMainInterfaceKey()).add(interfaceAssociation.getAssociatedInterfaceKey());
		}
		
		if("InterfaceXpic".equals(interfaceAssociation.getDtype()))
		{
			if(xpics.get(interfaceAssociation.getMainInterfaceKey()) == null)
				xpics.put(interfaceAssociation.getMainInterfaceKey(), new ArrayList<String>());
			
			xpics.get(interfaceAssociation.getMainInterfaceKey()).add(interfaceAssociation.getAssociatedInterfaceKey());
		}
		
	}

public LinkedHashMap<String, Map<String, InvInterfaceAssociation>> getAssociatedPorts(String mainKey) {
	LinkedHashMap<String, Map<String, InvInterfaceAssociation>> result = new LinkedHashMap<String, Map<String, InvInterfaceAssociation>>();
	fillMap(result, mainKey);
	return result;
}
private void fillMap(LinkedHashMap<String, Map<String, InvInterfaceAssociation>> result, String mainKey) {
	Map<String, InvInterfaceAssociation> value = result.get(mainKey);
	if(value == null)
	{
		value = new HashMap<String, InvInterfaceAssociation>();
		result.put(mainKey, value);
	}
	
	List<String> protectionsPorts = protections.get(mainKey);
	if(protectionsPorts != null)
	{
		for (String protection : protectionsPorts)
		{
			InvInterfaceAssociation interfaceAssociation = associations.get(mainKey).get(protection);
			value.put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
		}
	}
	
	List<String> xpicsPorts = xpics.get(mainKey);
	if(xpicsPorts != null)
	{
		for (String xpic : xpicsPorts)
		{
			InvInterfaceAssociation interfaceAssociation = associations.get(mainKey).get(xpic);
			value.put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
		}
	}
	
	List<String> channelsPorts = channels.get(mainKey);
	if(channelsPorts != null)
	{
		for (String channel : channelsPorts)
		{
			InvInterfaceAssociation interfaceAssociation = associations.get(mainKey).get(channel);
			value.put(interfaceAssociation.getAssociatedInterfaceKey(), interfaceAssociation);
		}
		
		for (String channel : channelsPorts)
		{
			fillMap(result, channel);
		}
	}
}	
public List<String> getProtectionsForMain(String key) {
	return protections.get(key);
}

public List<String> getXpicsForMain(String key) {
	return xpics.get(key);
}
}
