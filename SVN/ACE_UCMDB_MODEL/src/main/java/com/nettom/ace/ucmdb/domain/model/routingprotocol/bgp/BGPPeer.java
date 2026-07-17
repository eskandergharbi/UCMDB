package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "BGP_PEER")
public class BGPPeer extends NepObject implements BgpPeerLike{

	private static final long serialVersionUID = 1L;
	private String peer;
	private PeerCommand peerCommand;
	private String value;
	private String bgpId;
	private String vpnv4FamilyId;
	private BGPPeerImportExport peerImportExport;

	public BGPPeer() {
		super();
	}

	@Column(name = "PEER_ID")
	@Id
	public String getId() {
		return super.getId();
	}

	@Column(name = "PEER")
	public String getPeer() {
		return peer;
	}

	@Column(name = "PEER_COMMAND")
	@Enumerated(EnumType.STRING)
	public PeerCommand getPeerCommand() {
		return peerCommand;
	}
	

	@Column(name = "PEER_VALUE")
	public String getValue() {
		return value;
	}

	@Column(name = "BGP_ID", updatable = true, insertable = true)
	public String getBgpId() {
		return bgpId;
	}

	@Column(name = "VPNV4_FAMILY_ID", updatable = true, insertable = true)
	public String getVpnv4FamilyId() {
		return vpnv4FamilyId;
	}

	@Column(name = "BGP_PEER_IMPORT_EXPORT")
	public BGPPeerImportExport getPeerImportExport() {
		return peerImportExport;
	}

	public void setId(String id) {
		super.setId(id);
	}

	public void setPeer(String peer) {
		this.peer = peer;
	}

	public void setPeerCommand(PeerCommand peerCommand) {
		this.peerCommand = peerCommand;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public void setBgpId(String bgpId) {
		this.bgpId = bgpId;
	}

	public void setVpnv4FamilyId(String vpnv4FamilyId) {
		this.vpnv4FamilyId = vpnv4FamilyId;
	}

	public void setPeerImportExport(BGPPeerImportExport peerImportExport) {
		this.peerImportExport = peerImportExport;
	}

	@Transient
	public String getKey() {
		String key = "";
		if (peer != null && peerCommand != null) {
			key = peer + "_" + peerCommand;
		}
		return key;
	}

	public enum PeerCommand {
		IP_PREFIX, NEXT_HOP_LOCAL, PREFERRED_VALUE, PUBLIC_AS_ONLY, REFLECT_CLIENT, ROUTE_LIMIT, ROUTE_POLICY, UPE,
		ENABLE, ADVERTISE_COMMUNITY, ADVERTISE_EXT_COMMUNITY, DEFAULT_ORIGINATE_VPN_INSTANCE, FILTER_POLICY, GROUP,
		CONNECT_INTERFACE, PASSWORD_CIPHER, PASSWORD_SIMPLE, AS_NUMBER, DESCRIPTION, UNKOWN, ALLOW_AS_LOOP,
		NEXT_HOP_INVARIABLE;

		public String getDisplayCommand() {

			switch (this) {
			case ROUTE_POLICY:
				return "policy";
			case ADVERTISE_COMMUNITY:
				return "advertise-community";
			case ADVERTISE_EXT_COMMUNITY:
				return "advertise-ext-community";
			case IP_PREFIX:
				return "ip-prefix";
			case ROUTE_LIMIT:
				return "route-limit";
			case FILTER_POLICY:
				return "filter-policy";
			case NEXT_HOP_LOCAL:
				return "next-hop-local";
			case PREFERRED_VALUE:
				return "preferred-value";
			case DEFAULT_ORIGINATE_VPN_INSTANCE:
				return "default-originate";
			case PUBLIC_AS_ONLY:
				return "public-as-only";
			case AS_NUMBER:
				return "as-number";
			case PASSWORD_CIPHER:
				return "password cipher";
			case CONNECT_INTERFACE:
				return "connect-interface";
			case DESCRIPTION:
				return "description";
			case REFLECT_CLIENT:
				return "reflect-client";
			case PASSWORD_SIMPLE:
				return "password simple";

			default:
				return toString().toLowerCase();
			}
		}

		@Override
		public String toString() {
			switch (this) {
			case IP_PREFIX:
				return "IP Prefix";
			case NEXT_HOP_LOCAL:
				return "Next Hop Local";
			case PREFERRED_VALUE:
				return "Preferred value";
			case PUBLIC_AS_ONLY:
				return "public as only";
			case REFLECT_CLIENT:
				return "reflect-client";
			case ROUTE_LIMIT:
				return "route limit";
			case ROUTE_POLICY:
				return "route policy";
			case UPE:
				return "upe";
			case ENABLE:
				return "enable";
			case ADVERTISE_COMMUNITY:
				return "Advertise Community";
			case ADVERTISE_EXT_COMMUNITY:
				return "Advertise ext community";
			case DEFAULT_ORIGINATE_VPN_INSTANCE:
				return "Default Originate VPN Instance";
			case FILTER_POLICY:
				return "Filter policy";
			case GROUP:
				return "Group";
			case CONNECT_INTERFACE:
				return "Connect Interface";
			case PASSWORD_CIPHER:
				return "Password Cipher";
			case PASSWORD_SIMPLE:
				return "Password simple";
			case AS_NUMBER:
				return "As number";
			case DESCRIPTION:
				return "Description";
			case ALLOW_AS_LOOP:
				return "allow-as-loop";
			case NEXT_HOP_INVARIABLE:
				return "next-hop-invariable";
			default:
				return "Unkown";
			}
		}

		public static PeerCommand valueFromString(String value) {
			if (value.equalsIgnoreCase(IP_PREFIX.toString()))
				return IP_PREFIX;
			else if (value.equalsIgnoreCase(NEXT_HOP_LOCAL.toString()))
				return NEXT_HOP_LOCAL;
			else if (value.equalsIgnoreCase(PREFERRED_VALUE.toString()))
				return PREFERRED_VALUE;
			else if (value.equalsIgnoreCase(PUBLIC_AS_ONLY.toString()))
				return PUBLIC_AS_ONLY;
			else if (value.equalsIgnoreCase(REFLECT_CLIENT.toString()))
				return REFLECT_CLIENT;
			else if (value.equalsIgnoreCase(ROUTE_LIMIT.toString()))
				return ROUTE_LIMIT;
			else if (value.equalsIgnoreCase(ROUTE_POLICY.toString()))
				return ROUTE_POLICY;
			else if (value.equalsIgnoreCase(UPE.toString()))
				return UPE;
			else if (value.equalsIgnoreCase(ENABLE.toString()))
				return ENABLE;
			else if (value.equalsIgnoreCase(ADVERTISE_COMMUNITY.toString()))
				return ADVERTISE_COMMUNITY;
			else if (value.equalsIgnoreCase(ADVERTISE_EXT_COMMUNITY.toString()))
				return ADVERTISE_EXT_COMMUNITY;
			else if (value.equalsIgnoreCase(DEFAULT_ORIGINATE_VPN_INSTANCE.toString()))
				return DEFAULT_ORIGINATE_VPN_INSTANCE;
			else if (value.equalsIgnoreCase(FILTER_POLICY.toString()))
				return FILTER_POLICY;
			else if (value.equalsIgnoreCase(GROUP.toString()))
				return GROUP;
			else if (value.equalsIgnoreCase(CONNECT_INTERFACE.toString()))
				return CONNECT_INTERFACE;
			else if (value.equalsIgnoreCase(PASSWORD_CIPHER.toString()))
				return PASSWORD_CIPHER;
			else if (value.equalsIgnoreCase(PASSWORD_SIMPLE.toString()))
				return PASSWORD_SIMPLE;
			else if (value.equalsIgnoreCase(AS_NUMBER.toString()))
				return AS_NUMBER;
			else if (value.equalsIgnoreCase(DESCRIPTION.toString()))
				return DESCRIPTION;
			else if (value.equalsIgnoreCase(ALLOW_AS_LOOP.toString()))
				return ALLOW_AS_LOOP;
			else if (value.equalsIgnoreCase(NEXT_HOP_INVARIABLE.toString()))
				return NEXT_HOP_INVARIABLE;
			return valueOf(value);
		}

		public boolean isMandatoryCommand() {
			switch (this) {
			case PASSWORD_CIPHER:
				return true;
			case PASSWORD_SIMPLE:
				return true;
			case CONNECT_INTERFACE:
				return true;
			case AS_NUMBER:
				return true;
			case GROUP:
				return true;
			case DESCRIPTION:
				return true;
			case ROUTE_LIMIT:
				return true;
			case ROUTE_POLICY:
				return true;

			default:
				return false;
			}
		}
	}
}