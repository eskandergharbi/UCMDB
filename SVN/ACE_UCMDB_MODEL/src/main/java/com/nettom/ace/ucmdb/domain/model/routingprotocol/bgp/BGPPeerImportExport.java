package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;


public enum BGPPeerImportExport {
	IMPORT, EXPORT;
	
	public String toString() {
		switch (this)
		{
			case IMPORT:
				return "Import";
			case EXPORT:
				return "Export";
			default:
				return "";
		}
	}
}