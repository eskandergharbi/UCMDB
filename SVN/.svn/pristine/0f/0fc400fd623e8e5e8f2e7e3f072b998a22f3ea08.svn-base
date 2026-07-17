package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;

public class LightIpData implements Serializable{

	private static final long serialVersionUID = -3726489137897641492L;
	
	protected String id;
	protected String ipAddress;
	protected String mask;
	protected String gateway;
	protected String interfaceName;
	protected NeInterfaceType interfaceType;
	
	public LightIpData(){
		
	}
	
	public LightIpData(String ipAddress, String mask) {
		super();
		this.ipAddress = ipAddress;
		this.mask = mask;
	}
	public LightIpData(String id, String ipAddress, String mask, String gateway, String interfaceName,
			NeInterfaceType interfaceType) {
		super();
		this.id = id;
		this.ipAddress = ipAddress;
		this.mask = mask;
		this.gateway = gateway;
		this.interfaceName = interfaceName;
		this.interfaceType = interfaceType;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}

	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	public NeInterfaceType getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(NeInterfaceType interfaceType) {
		this.interfaceType = interfaceType;
	}
	
	public static List<LightIpData> getLightIpDatas(Collection<IPData> ipDatas) {
		List<LightIpData>lightIpDatas = new ArrayList<>();
		for(IPData ipdata:ipDatas)
			if(ipdata.getIpAddress()!=null && ipdata.getMask()!=null)
				lightIpDatas.add(new LightIpData(ipdata.getIpAddress(), ipdata.getMask()));
		
		return lightIpDatas;
	}

	public static LightIpData toLightIpData(InvIPData ipDataDetails){
		LightIpData lightIp=new LightIpData();
		if(ipDataDetails!=null && ipDataDetails.getIpAddress()!=null){
			lightIp.setId(ipDataDetails.getId());
			lightIp.setInterfaceName(ipDataDetails.getInterfaceName());
//			lightIp.setInterfaceType(ipDataDetails.getTypeCategory());
			lightIp.setIpAddress(ipDataDetails.getIpAddress());
			lightIp.setMask(ipDataDetails.getMask());
			lightIp.setGateway(ipDataDetails.getGateway());
		}
		return lightIp;
	}
	
	public static LightIpData toLightIpData(IpDataDetails ipDataDetails){
		LightIpData lightIp=new LightIpData();
		if(ipDataDetails!=null && ipDataDetails.getIpData()!=null){
			lightIp.setId(ipDataDetails.getIpData().getId());
			lightIp.setInterfaceName(ipDataDetails.getInterfaceName());
			lightIp.setInterfaceType(ipDataDetails.getInterfaceType());
			lightIp.setIpAddress(ipDataDetails.getIpData().getIpAddress());
			lightIp.setMask(ipDataDetails.getIpData().getMask());
			lightIp.setGateway(ipDataDetails.getIpData().getGateway());
		}
		return lightIp;
	}

	public String toString(){
		return ipAddress;
	}
}
