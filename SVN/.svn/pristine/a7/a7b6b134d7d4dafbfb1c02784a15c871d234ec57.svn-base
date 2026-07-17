package com.nettom.ace.ucmdb.domain.model.network.mpls;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.dto.LightIpData;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;



public class CustomNeDetailsMPLSContext implements Serializable{

	private static final long serialVersionUID = 7820562736194663626L;

	private CustomNeDetailsMPLS customNeDetailsMPLS;
	

	private Set <LightAbstractInterface> interfaces;
	
	private List<LightIpData>wanIps;
	private List<LightIpData>ceLanIp;
	private List<LightIpData>deviceIps;
	private List<String> peVlanIds;
	

	
	public CustomNeDetailsMPLSContext() {
		customNeDetailsMPLS= new CustomNeDetailsMPLS();
		interfaces= new HashSet<LightAbstractInterface>();
		wanIps = new ArrayList<LightIpData>();
		ceLanIp = new ArrayList<LightIpData>();		
		deviceIps=new ArrayList<LightIpData>();
		peVlanIds=new ArrayList<>();
	}
	
	public CustomNeDetailsMPLSContext(CustomNeDetailsMPLS customNeDetailsMPLS) {
		this.customNeDetailsMPLS=customNeDetailsMPLS ;
		interfaces= new HashSet<LightAbstractInterface>();
		wanIps = new ArrayList<LightIpData>();
		ceLanIp = new ArrayList<LightIpData>();		
		deviceIps=new ArrayList<LightIpData>();
		peVlanIds=new ArrayList<>();
	}


	public CustomNeDetailsMPLSContext(CustomNeDetailsMPLS customNeDetailsMPLS, Set<LightAbstractInterface> interfaces,
			List<LightIpData> wanIps, List<LightIpData> ceLanIp, List<LightIpData> deviceIps, List<String> peVlanIds) {
		super();
		this.customNeDetailsMPLS = customNeDetailsMPLS;
		this.interfaces = interfaces;
		this.wanIps = wanIps;
		this.ceLanIp = ceLanIp;
		this.deviceIps = deviceIps;
		this.peVlanIds = peVlanIds;
	}

	public CustomNeDetailsMPLS getCustomNeDetailsMPLS() {
		return customNeDetailsMPLS;
	}

	public void setCustomNeDetailsMPLS(CustomNeDetailsMPLS customNeDetailsMPLS) {
		this.customNeDetailsMPLS = customNeDetailsMPLS;
	}

	public Set<LightAbstractInterface> getInterfaces() {
		return interfaces;
	}


	public void setInterfaces(Set<LightAbstractInterface> interfaces) {
		this.interfaces = interfaces;
	}

	public List<LightIpData> getWanIps() {
		return wanIps;
	}

	public void setWanIps(List<LightIpData> wanIps) {
		this.wanIps = wanIps;
	}

	public List<LightIpData> getCeLanIp() {
		return ceLanIp;
	}

	public void setCeLanIp(List<LightIpData> ceLanIp) {
		this.ceLanIp = ceLanIp;
	}

	public List<LightIpData> getDeviceIps() {
		return deviceIps;
	}

	public void setDeviceIps(List<LightIpData> deviceIps) {
		this.deviceIps = deviceIps;
	}

	public List<String> getPeVlanIds() {
		return peVlanIds;
	}

	public void setPeVlanIds(List<String> peVlanIds) {
		this.peVlanIds = peVlanIds;
	}	
}
