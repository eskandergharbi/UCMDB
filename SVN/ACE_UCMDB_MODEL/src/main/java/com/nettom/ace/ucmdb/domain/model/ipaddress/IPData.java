package com.nettom.ace.ucmdb.domain.model.ipaddress;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataSearch;

@Entity
@Table(name = "IPDATA")
public class IPData extends AbstractIPData 
		implements Comparable<IPData>/**play the double role CacheEntity and PersistentEntity*/ {
	
	private static final long serialVersionUID = 1L;
	
	/**
	 * TreeMap containing the list of all the Used IPs The key is the IP address is it is mandatory unique
	 */
	
	private String mask;
	
		
	// Constructors
	/** default constructor */
	public IPData() {
	}
	
	/** minimal constructor */
	public IPData(String id) {
		this.id = id;
	}
	
	public IPData(String id, String nodeId, String address, String mask, String gateway, String networkInterfaceName, String index, String versionId) {
		super(id, nodeId, address, gateway, networkInterfaceName, index, versionId);
		this.mask = mask;
		setIpAddressInt();
	}
	
	
	
	@Column(name = "MASK")
	public String getMask() {
		return mask;
	}
	
	public void setMask(String mask) {
		this.mask = mask;
	}
	
	@Override
	public int compareTo(IPData o) {
		return IPSubnetUtils.compareAddress(o.ipAddressInt, this.ipAddressInt);
	}
	
	@Transient
	private void setIpAddressInt() {
		try
		{
			ipAddressInt = IPSubnetUtils.toInteger(ipAddress);
		}
		catch(Exception e)
		{
			ipAddressInt = -1;
		}
	}
	
	@Transient
	public int getIpAddressInt() {
		return ipAddressInt;
	}
	
	

	

	@Transient
	public Integer getCIDRSubnetMask(){
		
		IPSubnetUtils  util= new IPSubnetUtils(ipAddress,mask);
		
		return util.getCidr();
	}
	public IPData copy() {

		IPData copy = (IPData) super.clone();
		return copy;
	}
	
}