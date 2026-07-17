package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import org.springframework.data.annotation.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer.PeerCommand;

@Entity
@Table(name = "BGP_ROUTING_PROTOCOL")
public class BGPRoutingProtocol extends RoutingProtocol implements CommandLineProtocol {

	private static final long serialVersionUID = 1L;

	private String bgp;
	private Boolean graceFullRestrat;
	private String group;
	private String vpnv4Family;
	private String vpnFamily;
	private String vplsAttributesFamily;
	private String l2vpnFamily;
	private String unicastFamily;
	private String multicastFamily;
	private String routerId;
	private String versionId;
	private String commandLine;

	public final static String FIELDSEPARATOR = "|";

	public BGPRoutingProtocol() {
		super();
	}

	public BGPRoutingProtocol(String id) {
		super(id);
	}

	public BGPRoutingProtocol(String nodeId, PossibleNodeType nodeType) {
		super(nodeId, nodeType);
	}

	@Column(name = "BGP_ID")
	@Id
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "NodeId", nullable = false)
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "NodeType", nullable = false)
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "BGP_NAME")
	public String getBgp() {
		return bgp;
	}

	@Column(name = "BGP_GRACEFULL_RESTART")
	public Boolean getGraceFullRestrat() {
		return graceFullRestrat;
	}

	@Column(name = "BGP_GROUP")
	public String getGroup() {
		return group;
	}

	@Column(name = "BGP_ID", insertable = false, updatable = false)
	public String getVpnv4Family() {
		return vpnv4Family;
	}

	@Column(name = "BGP_ID", insertable = false, updatable = false)
	public String getVpnFamily() {
		return vpnFamily;
	}

	@Column(name = "BGP_ID", insertable = false, updatable = false)
	public String getVplsAttributesFamily() {
		return vplsAttributesFamily;
	}

	@Column(name = "BGP_ID", insertable = false, updatable = false)
	public String getL2vpnFamily() {
		return l2vpnFamily;
	}

	@Column(name = "BGP_ID", insertable = false, updatable = false)
	public String getUnicastFamily() {
		return unicastFamily;
	}

	@Column(name = "BGP_ID", insertable = false, updatable = false)
	public String getMulticastFamily() {
		return multicastFamily;
	}

	@Column(name = "ROUTER_ID")
	public String getRouterId() {
		return routerId;
	}

	public void setBgp(String bgp) {
		this.bgp = bgp;
	}

	public void setGraceFullRestrat(Boolean graceFullRestrat) {
		this.graceFullRestrat = graceFullRestrat;
	}

	public void setGroup(String group) {
		this.group = group;
	}

	public void setVpnv4Family(String vpnv4Family) {
		this.vpnv4Family = vpnv4Family;
	}

	public void setVpnFamily(String vpnFamily) {
		this.vpnFamily = vpnFamily;
	}

	public void setVplsAttributesFamily(String vplsAttributesFamily) {
		this.vplsAttributesFamily = vplsAttributesFamily;
	}

	public void setL2vpnFamily(String l2vpnFamily) {
		this.l2vpnFamily = l2vpnFamily;
	}

	public void setUnicastFamily(String unicastFamily) {
		this.unicastFamily = unicastFamily;
	}

	public void setMulticastFamily(String multicastFamily) {
		this.multicastFamily = multicastFamily;
	}

	public void setRouterId(String routerId) {
		this.routerId = routerId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public enum RoutingProtocolEnum {
		DIRECT, ISIS, UNR, OSPF, RIP, STATIC;
	}

	@Column(name = "CommandLine")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}

	public enum GroupType {
		NONE(""), INTERNAL("internal"), EXTERNAL("external");

		private final String value;

		GroupType(String value) {
			this.value = value;
		}
		
		public String getValue() {
	        return value;
	    }

	    public static GroupType fromValue(String value) {
	        for (GroupType type : values()) {
	            if (type.value.equalsIgnoreCase(value)) {
	                return type;
	            }
	        }
	        return NONE;
	    }
	    
	    public static List<String> getAllValues() {
	        return Arrays.stream(values())
	                     .map(GroupType::getValue)
	                     .collect(Collectors.toList());
	    }
	}
	
	@Transient
	public static PeerCommand[] getAcceptablePeerCommand() {
		PeerCommand[] res = new PeerCommand[] { PeerCommand.CONNECT_INTERFACE, PeerCommand.PASSWORD_CIPHER, PeerCommand.PASSWORD_SIMPLE, PeerCommand.AS_NUMBER, PeerCommand.DESCRIPTION,
		        PeerCommand.GROUP };
		return res;
	}
}