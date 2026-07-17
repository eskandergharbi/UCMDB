package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;

@Entity
@Table(name = "ROUTINGTABLERECORD")
public class RoutingTableRecord extends NepObject implements Serializable, Comparable<RoutingTableRecord> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	 

	private String nodeId;
	private PossibleNodeType nodeType;
	protected RoutingProtocolType routingProtocolType;
	private String route;
	private String srcInterface;
	private double metric = 0d;
	private double adminCost = 0d;
	private String destInterface;
	private boolean isIA = false;
	private String areaOrSubDomain;
	private DataStatus status;
	private int recordOrder;
	private String age;
	private String description;
	private String versionid;
	protected ImporterConnector importerConnector;
	private String routingAddedInfo;
	
	@Column(name = "id")
	@Id
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
 
	@Column(name = "nodeid")
	public String getNodeId() {
	    return nodeId;
    }

	public void setNodeId(String nodeId) {
	    this.nodeId = nodeId;
    }
	
	@PropertyUI(displayName = "Node Type", order = 1)
	@Column(name = "nodetype")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Routing Protocol", order = 2)
	@Column(name = "routingProtocolType")
	@Enumerated(EnumType.STRING)
	public RoutingProtocolType getRoutingProtocolType() {
		return routingProtocolType;
	}
	
	public void setRoutingProtocolType(RoutingProtocolType routingProtocolType) {
		this.routingProtocolType = routingProtocolType;
	}
	
	@PropertyUI(displayName = "Source Interface", order = 5)
	@Column(name = "srcinterface")
	public String getSrcInterface() {
		return srcInterface;
	}
	
	public void setSrcInterface(String srcInterface) {
		this.srcInterface = srcInterface;
	}
	
	@PropertyUI(displayName = "Metric", order = 4)
	@Column(name = "metric")
	public double getMetric() {
		return metric;
	}
	
	public void setMetric(double metric) {
		this.metric = metric;
	}
	
	@PropertyUI(displayName = "Admin Cost", order = 3)
	@Column(name = "admincost")
	public double getAdminCost() {
		return adminCost;
	}
	
	public void setAdminCost(double adminCost) {
		this.adminCost = adminCost;
	}

	@PropertyUI(displayName = "Status", order = 8)
	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}
	
	public void setStatus(DataStatus status) {
		this.status = status;
	}

	@Column(name = "recordorder")
	public int getRecordOrder() {
		return recordOrder;
	}
	
	public void setRecordOrder(int recordOrder) {
		this.recordOrder = recordOrder;
	}

	@PropertyUI(displayName = "Age", order = 6)
	@Column(name = "age")
	public String getAge() {
		return age;
	}
	
	public void setAge(String age) {
		this.age = age;
	}

	@PropertyUI(displayName = "Description", order = 7)
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	

	@Column(name = "versionid")
	public String getVersionid() {
	    return versionid;
    }

	public void setVersionid(String versionid) {
	    this.versionid = versionid;
    }
	
	@Transient
	public String getRoute() {
		return route;
	}
	
	public void setRoute(String route) {
		this.route = route;
	}
	
	@Transient
	public String getDestInterface() {
		return destInterface;
	}
	
	public void setDestInterface(String destInterface) {
		this.destInterface = destInterface;
	}
	
	@Transient
	public boolean isIA() {
		return isIA;
	}
	
	public void setIA(boolean isIA) {
		this.isIA = isIA;
	}
	
	@Transient
	public String getAreaOrSubDomain() {
		return areaOrSubDomain;
	}
	
	public void setAreaOrSubDomain(String areaOrSubDomain) {
		this.areaOrSubDomain = areaOrSubDomain;
	}
	
	@Override
	public int compareTo(RoutingTableRecord o) {
		double res = this.recordOrder - o.getRecordOrder();
		if(res > 0)
		{
			return 1;
		}
		else if(res < 0)
		{
			return -1;
		}
		else if(res == 0)
			return -1;
		
		return 0;
	}
	
	@Transient
	public boolean isDCRecord() {
		if(routingProtocolType == null)
			return false;
		if(routingProtocolType.equals(RoutingProtocolType.DIRECTLYCONNECTED) || routingProtocolType.equals(RoutingProtocolType.DIRECTLYCONNECTEDLOCAL))
			return true;
		return false;
	}
	

	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}
	
	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}

	@Transient
	public String getRoutingAddedInfo() {
	    return routingAddedInfo;
    }

	public void setRoutingAddedInfo(String routingAddedInfo) {
	    this.routingAddedInfo = routingAddedInfo;
    }
	
	
	public static RoutingTableRecord instanceFrom(ResultSet rs) throws SQLException{
		
		String dtype = rs.getString("dtype");
		RoutingTableRecord rtr = IPRoutingTableRecord.class.getSimpleName().equals(dtype) ? new IPRoutingTableRecord() : IpVrfRecord.class.getSimpleName().equals(dtype) ? new IpVrfRecord() 
				: new RoutingTableRecord();
		rtr.setId(rs.getString("id"));
		rtr.setNodeId(rs.getString("nodeid"));
		rtr.setNodeType(PossibleNodeType.fromInt(rs.getInt("nodetype")));
		rtr.setRoutingProtocolType(rs.getString("routingProtocolType") != null ? RoutingProtocolType.valueOf(rs.getString("routingProtocolType")) : null);
		rtr.setSrcInterface(rs.getString("srcInterface"));
		rtr.setMetric(rs.getDouble("metric"));
		rtr.setAdminCost(rs.getDouble("admincost"));
		rtr.setStatus(rs.getString("status") != null ? DataStatus.valueOf(rs.getString("status")):  null);
		rtr.setRecordOrder(rs.getInt("recordorder"));
		rtr.setAge(rs.getString("age"));
		rtr.setDescription(rs.getString("description"));
		rtr.setVersionid(rs.getString("versionid"));
		
		if(rtr instanceof IPRoutingTableRecord)
		{
			((IPRoutingTableRecord)rtr).setDestinationIP(rs.getString("destip"));
			((IPRoutingTableRecord)rtr).setMask(rs.getString("destmask"));
			((IPRoutingTableRecord)rtr).setNextHopIP(rs.getString("nexthopip"));
			((IPRoutingTableRecord)rtr).setDefaultGateway(rs.getBoolean("isdefaultgateway"));
		}
		
		if(rtr instanceof IpVrfRecord)
		{
			((IpVrfRecord)rtr).setVpnId(rs.getString("vpnid"));
		}
		return rtr;
	}
	
}
