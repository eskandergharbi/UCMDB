package com.nettom.ace.ucmdb.domain.model.dwdm;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;

/**
 * @author gmarta This class represents the connection between two Osp
 *         Connection Elements as element1id and element2id(Odf Port, Mdf Port,
 *         Node interface, Copper Pair, Fo strand) It specifies the extremity
 *         where the connection is done on each node by the elementEnd parameter
 *         which can be Front or back.
 */
@Entity
@Table(name = "OSPCONNECTION")
public class OspConnection extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static String SPARE = "Spare pair";
	public static String PENDING = "Pending installation";
	public static String RESERVED = "Reserved pair";
	public static String WORKING = "Working pair";
	public static String INTERNAL_SHIFT = "Internal Shift Old Pair";
	public static String PENDING_DISCONNECTION = "Pending disconnection";

	public static String FRONT = "Front";
	public static String BACK = "BACK";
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
	private String node2Id;
	private String cable;
	private String cablePair;
	private String info;

	private String versionId;

	public OspConnection() {
		super();
	}

	public OspConnection(String id) {
		super(id);
	}

	public OspConnection(String element1Id, OspConnectionNodeType element1Type, String element1End, String element2Id,
			OspConnectionNodeType element2Type, String element2End, String nodeId, String node2Id, String versionId) {
		super();
		init(element1Id, element1Type, element1End, element2Id, element2Type, element2End, nodeId, node2Id, versionId);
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

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "nodeId2")
	public String getNode2Id() {
		return node2Id;
	}

	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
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

		/**
		 * @param node1
		 * @param node2
		 * @param cableType
		 * @return true if the combinaison between node1 type and node2 type exists
		 *         within the possible osp connections we find the node1 type, we find
		 *         the node2 type and we create key similar to osp connections, After
		 *         that, we check if the resultant connection is equal to the string
		 *         value of one of possible connections It depends on what we create
		 *         (fusion, mdf configuration or Odf Configuration)
		 */
		public static boolean validateConnection(OspConnectionElement node1, OspConnectionElement node2,
				PossibleCableType cableType) {
			if (node1 != null && node2 != null) {
				OspConnectionNodeType node1Type = node1.getConnectionNodeType();
				OspConnectionNodeType node2Type = node2.getConnectionNodeType();
				if (node1Type != null && node2Type != null) {
					String connection = node1Type.toString() + "_" + node2Type.toString();
					if (cableType == PossibleCableType.ODF_PORT)
						for (OspConnections possibleConnection : getOdfPossibleConnection())
							if (connection.toString().equals(possibleConnection.toString()))
								return true;
					if (cableType == PossibleCableType.MDF_PORT)
						for (OspConnections possibleConnection : getMdfPossibleConnection())
							if (connection.toString().equals(possibleConnection.toString()))
								return true;
					if (cableType == PossibleCableType.FO_STRAND_CABLE)
						for (OspConnections possibleConnection : getSpliceModuleConnectionForStrand())
							if (connection.toString().equals(possibleConnection.toString()))
								return true;
					if (cableType == PossibleCableType.COPPER_PAIR_CABLE)
						for (OspConnections possibleConnection : getSpliceModuleConnectionForCopper())
							if (connection.toString().equals(possibleConnection.toString()))
								return true;
					if (cableType == PossibleCableType.COAX_PAIR_CABLE)
						for (OspConnections possibleConnection : getSpliceModuleConnectionForCoax())
							if (connection.toString().equals(possibleConnection.toString()))
								return true;
					for (OspConnections possibleConnection : getPhysicalConfigConnection())
						if (connection.toString().equals(possibleConnection.toString()))
							return true;
				}
			}
			return false;
		}
	}

	@Transient
	public static boolean isFrontEnd(String portEnd) {

		if (portEnd == null || portEnd.isEmpty())
			return false;
		if (portEnd.equalsIgnoreCase("Network Termination") || portEnd.equalsIgnoreCase("NT")
				|| portEnd.equalsIgnoreCase("Front") || portEnd.equalsIgnoreCase("F"))
			return true;

		return false;
	}

	@Transient
	public static boolean isBackEnd(String portEnd) {

		if (portEnd == null || portEnd.isEmpty())
			return false;
		if (portEnd.equalsIgnoreCase("Line Termination") || portEnd.equalsIgnoreCase("LT")
				|| portEnd.equalsIgnoreCase("Back") || portEnd.equalsIgnoreCase("B"))
			return true;

		return false;
	}

	@Transient
	public String getOspConnectionKey() {
		if (nodeId != null && element1Id != null && node2Id != null && element2Id != null)
			return nodeId + "#" + element1Id + "#" + node2Id + "#" + element2Id;
		return null;
	}

	@Transient
	public String getReverseOspConnectionKey() {
		if (nodeId != null && element1Id != null && node2Id != null && element2Id != null)
			return node2Id + "#" + element2Id + "#" + nodeId + "#" + element1Id;
		return null;
	}

}
