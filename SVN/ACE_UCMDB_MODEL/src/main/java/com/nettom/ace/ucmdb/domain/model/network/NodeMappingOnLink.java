package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;

public class NodeMappingOnLink {
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	public static enum TribType {VC4, VC3, VC12, E1};//specify the trib type presented by the instance of object
	
	private String telNode;
	private String trLinkId;
	
	private Long vc4;
	private Long vc3;
	private Long vc12;
	private Long pdhTrib;
	private TribType tribType;// the trib presented
	protected ImporterConnector importerConnector;	

	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}
	
	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	} 

	
	public NodeMappingOnLink(String telNode, String trLinkId) {
		this.setTelNode(telNode);
		this.setTrLinkId(trLinkId);
	}
	
	public NodeMappingOnLink() {
	}
	
	public String getTelNode() {
		return telNode;
	}
	
	public void setTelNode(String telNode) {
		this.telNode = telNode;
	}
	
	public String getTrLinkId() {
		return trLinkId;
	}
	
	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}
	
	public Long getVc4() {
		return vc4;
	}
	
	public void setVc4(Long vc4) {
		this.vc4 = vc4;
	}
	
	public Long getVc12() {
		return vc12;
	}
	
	public void setVc12(Long vc12) {
		this.vc12 = vc12;
	}
	
	public Long getVc3() {
		return vc3;
	}
	
	public void setVc3(Long vc3) {
		this.vc3 = vc3;
	}
	
	public Long getPdhTrib() {
		return pdhTrib;
	}
	
	public void setPdhTrib(Long pdhTrib) {
		this.pdhTrib = pdhTrib;
	}
	public TribType getTribType() {
		return tribType;
	}

	public void setTribType(TribType tribType) {
		this.tribType = tribType;
	}
}
