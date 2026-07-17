package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer.PeerCommand;

@Entity
@Table(name = "BGP_UNICAST_PEER")
public class BgpUnicastPeer extends NepObject implements BgpPeerLike{
	
	private static final long serialVersionUID = 1L;
	private String peer;
	private PeerCommand peerCommand;
	private String value;
	private String unicastAttributesFamilyId;
	 private BGPPeerImportExport peerImportExport;
	
	public BgpUnicastPeer() {
		super();
	}
	
	public BgpUnicastPeer(String unicastAttributesFamilyId){
		this.unicastAttributesFamilyId=unicastAttributesFamilyId;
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
	
	@Column(name = "UNICAST_ATTRIBUTES_FAMILY_ID")
	public String getUnicastAttributesFamilyId() {
		return unicastAttributesFamilyId;
	}
	
	public void setUnicastAttributesFamilyId(String unicastAttributesFamilyId) {
		this.unicastAttributesFamilyId = unicastAttributesFamilyId;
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
	
	public void copyFromBGPPeer(BGPPeer peer) {
		this.setId(peer.getId());
		this.setPeer(peer.getPeer());
		this.setPeerCommand(peer.getPeerCommand());
		this.setValue(peer.getValue());
		this.setPeerImportExport(peer.getPeerImportExport());
	}
	
	
	@Column(name = "BGP_PEER_IMPORT_EXPORT")
	public BGPPeerImportExport getPeerImportExport() {
		return peerImportExport;
	}
	
	@Transient
	public String getKey(){
		String key="";
		if(peer!=null && peerCommand!=null){
			key=peer+"_"+peerCommand;
		}
		return key;
	}

	public void setPeerImportExport(BGPPeerImportExport peerImportExport) {
		this.peerImportExport = peerImportExport;
	}

	public BGPPeer copyToBGPPeer() {
		BGPPeer bgpPeer = new BGPPeer();
		bgpPeer.setId(this.getId());
		bgpPeer.setPeer(this.getPeer());
		bgpPeer.setPeerCommand(this.getPeerCommand());
		bgpPeer.setValue(this.getValue());
		bgpPeer.setPeerImportExport(this.getPeerImportExport());
		return bgpPeer;
	}
}