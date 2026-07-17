package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
public class IPRoutingTableRecord extends RoutingTableRecord{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String destinationIP; //network id in Static/DC/Ospf routing
	private String mask;
	private String nextHopIP;//node interface IP in Static/OSPF routing - null in DC routing
	private boolean isDefaultGateway = false;
	
	@Column(name = "destip")
	public String getDestinationIP() {
		return destinationIP;
	}
	public void setDestinationIP(String destinationIP) {
		this.destinationIP = destinationIP;
	}
	
	@Column(name = "destmask")
	public String getMask() {
		return mask;
	}
	public void setMask(String mask) {
		this.mask = mask;
	}
	
	@Column(name = "nexthopip")
	public String getNextHopIP() {
		return nextHopIP;
	}
	public void setNextHopIP(String nextHopIP) {
		this.nextHopIP = nextHopIP;
	}
	
	@Column(name = "isdefaultgateway")
	public boolean isDefaultGateway() {
		return isDefaultGateway;
	}
	
	public void setDefaultGateway(boolean isDefaultGateway) {
		this.isDefaultGateway = isDefaultGateway;
	}
	
	
	@Override
	protected void computeImportableId() {
		try{
			String nodeId = getNodeId();
			int recordNbr = getRecordOrder();
			
			if(nodeId != null ){
				StringBuffer sb = new StringBuffer(nodeId);				
				sb.append("_").append("Public").append("_").append(recordNbr);
				setId(sb.toString());
			}
		}
		catch(Exception e){
			//nothing to do}			
		}
	}
	
	public String toString() {
		return "[" + (this.getClass().equals(IpVrfRecord.class) ? "VRF" : "Global" )+ "] " +(routingProtocolType == null ? "" : routingProtocolType.toString()) + "/" + (destinationIP == null ? "" : destinationIP) + "/" + (mask == null ? "" : mask) + "/"
		        + (nextHopIP == null ? "" : nextHopIP);
	}
}
