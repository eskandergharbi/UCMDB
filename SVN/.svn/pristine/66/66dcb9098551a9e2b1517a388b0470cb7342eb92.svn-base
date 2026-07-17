package com.nettom.ace.ucmdb.domain.model.ipaddress;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="IP_DATA_V6")

public class IPDataV6 extends AbstractIPData implements Comparable<IPDataV6> {
	/**
	 * 
	 */
	private static final long serialVersionUID = -82561775623713033L;
	private Integer prefix;
	
	public IPDataV6 (){
		
	}
	public IPDataV6 (Integer prefix){
		super();
		this.prefix = prefix;
		
	}
	
	public IPDataV6 (String id){
		
	}
	public IPDataV6(String id, String nodeId, String address, Integer prefix, String gateway, String networkInterfaceName, String index, String versionId) {
		super();
		this.id = id;
		this.nodeId = nodeId;
		this.ipAddress = address;
		this.prefix = prefix;
		this.gateway = gateway;
		this.networkInterfaceName = networkInterfaceName;
		this.index = index;
		this.versionId = versionId;
	//	setIpAddressInt();
	}
	
	@Column(name="PREFIX")
	public Integer getPrefix() {
		return prefix;
	}
	
	public void setPrefix(Integer prefix) {
		this.prefix = prefix;
	}
	
	@Column(name="NETWORKINTERFACENAME")
	public String getNetworkInterfaceName() {
		return networkInterfaceName;
	}
	@Transient
	public String getIpsInSameRangeKey(){
		return ipsInSameRangeKey();
	}
	
	public String ipsInSameRangeKey(){
		return null;
	}
	public IPDataV6 copy() {

		IPDataV6 copy = (IPDataV6) super.clone();
		return copy;
	}

	@Override
	public int compareTo(IPDataV6 o) {
		// TODO Auto-generated method stub
		return 0;
	}
 
 
}
