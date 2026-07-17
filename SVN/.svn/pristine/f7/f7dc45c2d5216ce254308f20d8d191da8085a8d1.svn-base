package com.nettom.ace.ucmdb.domain.model.mpls;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.dimension.DimTraffic;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.Instance;

/**
 * @author gmarta
 * The traffic allocation class implements the dimTraffic
 * Saved to database to save the transport mode, traffic value, multiplexed id and others on a hop(level1link, link) for a traffic node
 */
@Entity
@Table(name = "DIMTRAFFICALLOCATION")
public class DimTrafficAllocation extends Instance implements DimTraffic {
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String trafficNodeId;//the parent node for the traffic node
	private String nodeId; // the node on which route is going on link
	private UserDemandsTrafficTypes trafficType;//the traffic type of the source traffic node 
	private Float traffic = 0F;//traffic value allocated on hop
	private String trLinkId;//link for hop
	private String l1LinkId;//level1link for route hop
	private String multiplexedId;// the node which had applied multiplexing on route
	private String groupId; // traffic node id
	private Float classifiedTraffic;//the classified traffic of the original traffic
	
	// Constructors
	/** default constructor */
	public DimTrafficAllocation() {
	}
	
	/** minimal constructor */
	public DimTrafficAllocation(String id) {
		this.id = id;
	}
	
	// Property accessors
	
	@Id
	@Column(name = "TRAFFICALLOCID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "TRAFFICNODEID")
	public String getTrafficNodeId() {
		return trafficNodeId;
	}
	
	public void setTrafficNodeId(String trafficNodeId) {
		this.trafficNodeId = trafficNodeId;
	}
	
	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "TRLINKID")
	public String getTrLinkId() {
		return trLinkId;
	}
	
	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "GROUPID")
	public String getGroupId() {
		return groupId;
	}
	
	@Column(name = "TRAFFICTYPE")
	public UserDemandsTrafficTypes getTrafficType() {
		return trafficType;
	}
	
	@Transient
	public String getKey() {
		return nodeId + " - " + trafficNodeId + " - " + trafficType + " - " + l1LinkId;
	}
	
	@Column(name = "TRAFFIC")
	public Float getTraffic() {
		return traffic;
	}
	
	public void setTraffic(Float traffic) {
		this.traffic = traffic;
	}
	
	@Column(name = "MULTIPLEXEDID")
	public String getMultiplexedId() {
		return multiplexedId;
	}
	
	public void setMultiplexedId(String multiplexedId) {
		this.multiplexedId = multiplexedId;
	}
	
	public void setTrafficType(UserDemandsTrafficTypes trafficType) {
		this.trafficType = trafficType;
	}
	
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}
	
	@Column(name = "L1LINKID")
	public String getL1LinkId() {
		return l1LinkId;
	}
	
	public void setL1LinkId(String l1LinkId) {
		this.l1LinkId = l1LinkId;
	}
	
	@Column(name = "CLASSIFIEDTRAFFIC")
	public Float getClassifiedTraffic() {
		return classifiedTraffic;
	}
	
	public void setClassifiedTraffic(Float classifiedTraffic) {
		this.classifiedTraffic = classifiedTraffic;
	}

	@Override
	public Object clone() {
		return super.clone();
	}

	@Transient
	public boolean isNonDedicatedTraffic() {
		if(trafficType != null)
			if(trafficType == UserDemandsTrafficTypes.BESTEFFORT || trafficType == UserDemandsTrafficTypes.PRIORITY || trafficType == UserDemandsTrafficTypes.INTERACTIVE)
				return true;
		return false;
	}
	

}
