package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer.PeerCommand;

@Entity
@Table(name = "BGP_VPLS_PEER")
public class BgpVplsPeer extends NepObject implements BgpPeerLike{

	private static final long serialVersionUID = 1L;
	private String peer;
	private PeerCommand peerCommand;
	private String value;
	private String vplsAttributesFamilyId;

	public BgpVplsPeer() {
		super();
	}

	public BgpVplsPeer(String vplsAttributesFamilyId) {
		this.vplsAttributesFamilyId = vplsAttributesFamilyId;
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

	@Column(name = "VPLS_ATTRIBUTES_FAMILY_ID")
	public String getVplsAttributesFamilyId() {
		return vplsAttributesFamilyId;
	}

	public void setId(String id) {
		super.setId(id);
	}

	public void setPeer(String peer) {
		this.peer = peer;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public void setVplsAttributesFamilyId(String vplsAttributesFamilyId) {
		this.vplsAttributesFamilyId = vplsAttributesFamilyId;
	}
	public void setPeerCommand(PeerCommand peerCommand) {
		this.peerCommand = peerCommand;
	}
 
	 
}