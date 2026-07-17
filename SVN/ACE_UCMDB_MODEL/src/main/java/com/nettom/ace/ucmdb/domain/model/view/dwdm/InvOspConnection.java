package com.nettom.ace.ucmdb.domain.model.view.dwdm;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;

import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.dto.OspConnectionNodeDto;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;

@Entity
@Table(name = "UCMDB_OSPCONNECTION_VW")
public class InvOspConnection extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// element1 id, type, side.
	private String element1Id;// odf port id, mdf port id, fo strand id, Copper pair id, node interface id
	private OspConnectionNodeType element1Type;// odf port , mdf port , fo strand , Copper pair, node interface
	private String element1End;// Front/ back
	// element2 id, type, side.
	private String element2Id;// odf port id, mdf port id, fo strand id, Copper pair id, node interface id
	private OspConnectionNodeType element2Type;// odf port , mdf port , fo strand , Copper pair, node interface
	private String element2End;// Front/ back

	private String nodeId;// the node id where this connection is occured: wdm node id, odf id, mdf id,
	// splice module id
	private String nodeName;
	private String nodeObjectId;
	private PossibleNodeType nodeType;
	private String nodeTypeCategory;
	private String element1Name;
	private String node2Id;
	private String node2Name;
	private String node2ObjectId;
	private PossibleNodeType nodeType2;
	private String node2TypeCategory;
	private String element2Name;

	private String cable;
	private String cablePair;
	private String info;
	protected String netStatusName;
 	private String versionId;
	public InvOspConnection(String element1Id, OspConnectionNodeType element1Type, String element1End, String element2Id,
			OspConnectionNodeType element2Type, String element2End, String nodeId, String node2Id, String versionId) {
		super();
		init(element1Id, element1Type, element1End, element2Id, element2Type, element2End, nodeId, node2Id, versionId);
	}
	public InvOspConnection() {
		}

	public void init(String element1Id, OspConnectionNodeType element1Type, String element1End, String element2Id,
			OspConnectionNodeType element2Type, String element2End, String nodeId, String node2Id, String versionId) {
		this.element1Id = element1Id;
		this.element1Type = element1Type;
		this.element1End = element1End;
		this.element2Id = element2Id;
		this.element2Type = element2Type;
		this.element2End = element2End;
		this.nodeId = nodeId;
		this.node2Id = node2Id;
		this.versionId = versionId;
	}
 	

	@Id
	@Column(name = "connectionId")
	public String getId() {
		return id;
	}

	@Column(name = "element1id")
	public String getElement1Id() {
		return element1Id;
	}

	public void setElement1Id(String element1Id) {
		this.element1Id = element1Id;
	}

	@Column(name = "element1type")
	public OspConnectionNodeType getElement1Type() {
		return element1Type;
	}

	public void setElement1Type(OspConnectionNodeType element1Type) {
		this.element1Type = element1Type;
	}

	@Column(name = "element1end")
	public String getElement1End() {
		return element1End;
	}

	public void setElement1End(String element1End) {
		this.element1End = element1End;
	}

	@Column(name = "element2id")
	public String getElement2Id() {
		return element2Id;
	}

	public void setElement2Id(String element2Id) {
		this.element2Id = element2Id;
	}

	@Column(name = "element2type")
	public OspConnectionNodeType getElement2Type() {
		return element2Type;
	}

	public void setElement2Type(OspConnectionNodeType element2Type) {
		this.element2Type = element2Type;
	}

	@Column(name = "element2End")
	public String getElement2End() {
		return element2End;
	}

	public void setElement2End(String element2End) {
		this.element2End = element2End;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "nodeId")
	public String getNodeId() {
		return nodeId;
	}

	@Column(name = "NODE_1_NAME")
	public String getNodeName() {
		return nodeName;
	}

	@Column(name = "NODE_1_OBJECTID")
	public String getNodeObjectId() {
		return nodeObjectId;
	}

	public void setNodeObjectId(String nodeObjectId) {
		this.nodeObjectId = nodeObjectId;
	}

	@Column(name = "NODE_1_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	@Column(name = "NODE_1_TYPECATEGORY")
	public String getNodeTypeCategory() {
		return nodeTypeCategory;
	}
	public void setNodeTypeCategory(String nodeTypeCategory) {
		this.nodeTypeCategory = nodeTypeCategory;
	}


	@Column(name = "nodeId2")
	public String getNode2Id() {
		return node2Id;
	}

	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}

	@Column(name = "NODE_2_NAME")
	public String getNode2Name() {
		return node2Name;
	}

	public void setNode2Name(String node2Name) {
		this.node2Name = node2Name;
	}

	@Column(name = "NODE_2_OBJECTID")
	public String getNode2ObjectId() {
		return node2ObjectId;
	}

	public void setNode2ObjectId(String nodeObjectId) {
		this.node2ObjectId = nodeObjectId;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "NODE_2_TYPE")
	public PossibleNodeType getNodeType2() {
		return nodeType2;
	}

	public void setNodeType2(PossibleNodeType nodeType2) {
		this.nodeType2 = nodeType2;
	}
	
	@Column(name = "NODE_2_TYPECATEGORY")
	public String getNode2TypeCategory() {
		return node2TypeCategory;
	}
	public void setNode2TypeCategory(String node2TypeCategory) {
		this.node2TypeCategory = node2TypeCategory;
	}

	@Column(name = "CABLE")
	public String getCable() {
		return cable;
	}

	public void setCable(String cable) {
		this.cable = cable;
	}

	@Column(name = "CABLE_PAIR")
	public String getCablePair() {
		return cablePair;
	}

	public void setCablePair(String cablePair) {
		this.cablePair = cablePair;
	}

	@Column(name = "INFO")
	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {

		if (info != null && info.length() > 4000) {
			this.info = StringUtils.abbreviate(info, 4000);
		} else {
			this.info = info;
		}
	}
	@Transient
	public String getElement1Name() {
		return element1Name;
	}
	public void setElement1Name(String element1Name) {
		this.element1Name = element1Name;
	}
	@Transient
	public String getElement2Name() {
		return element2Name;
	}
	
	public void setElement2Name(String element2Name) {
		this.element2Name = element2Name;
	}

	@Transient
	public LightNode getNode1() {
		LightNode node1 = new LightNode();
		node1.setName(getNodeName());
		node1.setObjectId(getNodeObjectId());
		node1.setId(getNodeId());
		node1.setNodeType(getNodeType());
		return node1;
	}

	public void setNode1(LightNode node) {
		if(node!=null) {
			setNodeName(node.getName());
			setNodeObjectId(node.getObjectId());
			setNodeType(node.getNodeType());
			setNodeId(node.getId());
		}
	}
	@Transient
	public OspConnectionNodeDto getElement1() {
		OspConnectionNodeDto node1 = new OspConnectionNodeDto();
		node1.setName(getElement1Name());
		node1.setId(getElement1Id());
		node1.setNodeType(getElement1Type());
		return node1;
	}

	public void setElement1(OspConnectionNodeDto node) {
		if(node!=null) {
			setElement1Id(node.getId());
			setElement1Type(node.getNodeType());
			setElement1Name(node.getName());
		}
	}

	@Transient
	public LightNode getNode2() {
		LightNode node2 = new LightNode();
		node2.setName(getNode2Name());
		node2.setObjectId(getNode2ObjectId());
		node2.setId(getNode2Id());
		node2.setNodeType(getNodeType2());
		return node2;
	}

	public void setNode2(LightNode node) {
		if(node!=null) {
			setNode2Name(node.getName());
			setNode2ObjectId(node.getObjectId());
			setNodeType2(node.getNodeType());
			setNode2Id(node.getId());
		}
	}
	
	@Transient
	public OspConnectionNodeDto getElement2() {
		OspConnectionNodeDto node1 = new OspConnectionNodeDto();
		node1.setName(getElement2Name());
		node1.setId(getElement2Id());
		node1.setNodeType(getElement2Type());
		return node1;
	}

	public void setElement2(OspConnectionNodeDto node) {
		if(node!=null) {
			setElement2Id(node.getId());
			setElement2Type(node.getNodeType());
			setElement2Name(node.getName());
		}
	}
	
	@Transient
	public NetStatus getInvNetStatus() {
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}

	@Transient
	public SubNetStatus getInvSubNetStatus() {
		SubNetStatus netStatus = new SubNetStatus();
		netStatus.setId(getSubNetStatus());
		return netStatus;
	}

	public void setInvSubNetStatus(SubNetStatus netStatus) {
		if (netStatus != null) {
			setSubNetStatus(netStatus.getId());
		}
	}
	@Column(name = "STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	// possible connections
	public static enum OspConnections {
		NodeInterface_OdfPort, NodeInterface_MdfPort, NodeInterface_FoStrand, NodeInterface_Copperpair, OdfPort_OdfPort,
		OdfPort_NodeInterface, OdfPort_FoStrand, Odfport_CopperPair, MdfPort_MdfPort, MdfPort_NodeInterface,
		Mdfport_CopperPair, CopperPair_NodeInterface, CopperPair_OdfPort, CopperPair_CopperPair, CopperPair_MdfPort,
		FoStrand_OdfPort, FoStrand_NodeInterface, FoStrand_FoStrand, CopperPair, CoaxPair_CoaxPair, CoaxPair_MdfPort,
		CoaxPair_NodeInterface, NodeInterface_Coaxpair, Odfport_CoaxPair, Mdfport_CoaxPair, CoaxPair_OdfPort;

		public static List<OspConnections> getOdfPossibleConnection() {
			List<OspConnections> connections = new ArrayList<OspConnections>();
			connections.add(NodeInterface_OdfPort);
			connections.add(OspConnections.OdfPort_NodeInterface);
			connections.add(OspConnections.OdfPort_FoStrand);
			connections.add(OspConnections.FoStrand_OdfPort);
			connections.add(OdfPort_OdfPort);
			return connections;
		}

		public static List<OspConnections> getMdfPossibleConnection() {
			List<OspConnections> connections = new ArrayList<OspConnections>();
			connections.add(NodeInterface_MdfPort);
			connections.add(OspConnections.MdfPort_NodeInterface);
			connections.add(OspConnections.Mdfport_CopperPair);
			connections.add(OspConnections.Mdfport_CoaxPair);
			connections.add(OspConnections.CopperPair_MdfPort);
			connections.add(OspConnections.CoaxPair_MdfPort);
			connections.add(MdfPort_MdfPort);
			return connections;
		}

		public static List<OspConnections> getPhysicalConfigConnection() {
			List<OspConnections> connections = new ArrayList<OspConnections>();
			connections.add(NodeInterface_FoStrand);
			connections.add(NodeInterface_Copperpair);
			connections.add(NodeInterface_Coaxpair);
			connections.add(FoStrand_NodeInterface);
			connections.add(CopperPair_NodeInterface);
			connections.add(CoaxPair_NodeInterface);
			return connections;
		}

		public static List<OspConnections> getSpliceModuleConnectionForStrand() {
			List<OspConnections> connections = new ArrayList<OspConnections>();
			connections.add(FoStrand_FoStrand);
			return connections;
		}

		public static List<OspConnections> getSpliceModuleConnectionForCopper() {
			List<OspConnections> connections = new ArrayList<OspConnections>();
			connections.add(CopperPair_CopperPair);
			return connections;
		}

		public static List<OspConnections> getSpliceModuleConnectionForCoax() {
			List<OspConnections> connections = new ArrayList<OspConnections>();
			connections.add(CoaxPair_CoaxPair);
			return connections;
		}

		public String toString() {
			switch (this) {
			case NodeInterface_OdfPort:
				return OspConnectionNodeType.NodeInterface + "_" + OspConnectionNodeType.OdfPort;
			case NodeInterface_MdfPort:
				return OspConnectionNodeType.NodeInterface + "_" + OspConnectionNodeType.MdfPort;
			case NodeInterface_FoStrand:
				return OspConnectionNodeType.NodeInterface + "_" + OspConnectionNodeType.FoStrand;
			case NodeInterface_Copperpair:
				return OspConnectionNodeType.NodeInterface + "_" + OspConnectionNodeType.CopperPair;
			case NodeInterface_Coaxpair:
				return OspConnectionNodeType.NodeInterface + "_" + OspConnectionNodeType.CoaxPair;
			case OdfPort_OdfPort:
				return OspConnectionNodeType.OdfPort + "_" + OspConnectionNodeType.OdfPort;
			case OdfPort_NodeInterface:
				return OspConnectionNodeType.OdfPort + "_" + OspConnectionNodeType.NodeInterface;
			case OdfPort_FoStrand:
				return OspConnectionNodeType.OdfPort + "_" + OspConnectionNodeType.FoStrand;
			case Odfport_CopperPair:
				return OspConnectionNodeType.OdfPort + "_" + OspConnectionNodeType.CopperPair;
			case Odfport_CoaxPair:
				return OspConnectionNodeType.OdfPort + "_" + OspConnectionNodeType.CoaxPair;
			case MdfPort_MdfPort:
				return OspConnectionNodeType.MdfPort + "_" + OspConnectionNodeType.MdfPort;
			case MdfPort_NodeInterface:
				return OspConnectionNodeType.MdfPort + "_" + OspConnectionNodeType.NodeInterface;
			case Mdfport_CopperPair:
				return OspConnectionNodeType.MdfPort + "_" + OspConnectionNodeType.CopperPair;
			case Mdfport_CoaxPair:
				return OspConnectionNodeType.MdfPort + "_" + OspConnectionNodeType.CoaxPair;
			case CopperPair_MdfPort:
				return OspConnectionNodeType.CopperPair + "_" + OspConnectionNodeType.MdfPort;
			case CoaxPair_MdfPort:
				return OspConnectionNodeType.CopperPair + "_" + OspConnectionNodeType.MdfPort;
			case CopperPair_NodeInterface:
				return OspConnectionNodeType.CopperPair + "_" + OspConnectionNodeType.NodeInterface;
			case CopperPair_CopperPair:
				return OspConnectionNodeType.CopperPair + "_" + OspConnectionNodeType.CopperPair;
			case CoaxPair_CoaxPair:
				return OspConnectionNodeType.CoaxPair + "_" + OspConnectionNodeType.CoaxPair;
			case CopperPair_OdfPort:
				return OspConnectionNodeType.CopperPair + "_" + OspConnectionNodeType.OdfPort;
			case CoaxPair_OdfPort:
				return OspConnectionNodeType.CoaxPair + "_" + OspConnectionNodeType.OdfPort;
			case FoStrand_NodeInterface:
				return OspConnectionNodeType.FoStrand + "_" + OspConnectionNodeType.NodeInterface;
			case FoStrand_FoStrand:
				return OspConnectionNodeType.FoStrand + "_" + OspConnectionNodeType.FoStrand;
			case FoStrand_OdfPort:
				return OspConnectionNodeType.FoStrand + "_" + OspConnectionNodeType.OdfPort;
			default:
				break;
			}
			return null;
		}
	}

	@Transient
	public NetStatus getMainStatus() {
		 return getInvNetStatus() ;
	}

	public OspConnection toOspConnection() {
		OspConnection ospConnection=new OspConnection();
		ospConnection.setId(getId());
		
		ospConnection.setElement1Id(getElement1Id());
         ospConnection.setElement1End(getElement1End());
        ospConnection.setNodeId(getNodeId());
        ospConnection.setElement1Type(getElement1Type());
        
        
        ospConnection.setCable(getCable());
        
        ospConnection.setNode2Id(getNode2Id());
        ospConnection.setElement2Id(getElement2Id());
        ospConnection.setElement2End(getElement2End());
        ospConnection.setElement2Type(getElement2Type());
        
        ospConnection.setNetStatus(getNetStatus());
        ospConnection.setProvisionedDate(getProvisionedDate());
        ospConnection.setVersionId(getVersionId());
        ospConnection.setInfo(getInfo());
        ospConnection.setInsertBy(getInsertBy());
        ospConnection.setInsertdate(getInsertdate());
        ospConnection.setChangedate(getChangedate());
        ospConnection.setChangedby(getChangedby());
        
		return ospConnection ;
	}

}
