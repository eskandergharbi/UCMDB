package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer.PeerCommand;

/**
 * Represents a BGP peer-like entity with basic peer properties.
 * This interface abstracts BGP peer behavior for different implementations
 * 
 * Provides getters and setters for peer identity, command, and value.
 * Optional import/export behavior can be overridden if supported
 * 
 * @author tarbass
 */
public interface BgpPeerLike {
	String getPeer();

	void setPeer(String peer);

	PeerCommand getPeerCommand();

	void setPeerCommand(PeerCommand peerCommand);

	String getValue();

	void setValue(String value);

	// default for models that don’t support it (VPLS Peer)
	default BGPPeerImportExport getPeerImportExport() {
		return null;
	}
	// default for models that don’t support it (VPLS Peer)
	default void setPeerImportExport(BGPPeerImportExport importExport) {
	}
}
