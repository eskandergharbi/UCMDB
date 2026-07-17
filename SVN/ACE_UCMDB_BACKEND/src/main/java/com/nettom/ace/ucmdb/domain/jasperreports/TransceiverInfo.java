package com.nettom.ace.ucmdb.domain.jasperreports;


import java.io.Serializable;

public class TransceiverInfo implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -8125273273104653505L;
	private String port;
	private String type;
	
	private String transceiverSiteName;
	private String transceiverNodeModel;
	private String transceiverNodeName;
	
	public TransceiverInfo(String port, String type, String transceiverSiteName, String transceiverNodeModel, String transceiverNodeName) {
	    super();
	    this.port = port;
	    this.type = type;
	    this.transceiverSiteName = transceiverSiteName;
	    this.transceiverNodeModel = transceiverNodeModel;
	    this.transceiverNodeName = transceiverNodeName;
    }

	public String getPort() {
		return port;
	}
	
	public void setPort(String port) {
		this.port = port;
	}
	
	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}

	public String getTransceiverSiteName() {
		return transceiverSiteName;
	}

	public void setTransceiverSiteName(String transceiverSiteName) {
		this.transceiverSiteName = transceiverSiteName;
	}

	public String getTransceiverNodeModel() {
		return transceiverNodeModel;
	}

	public void setTransceiverNodeModel(String transceiverNodeModel) {
		this.transceiverNodeModel = transceiverNodeModel;
	}

	public String getTransceiverNodeName() {
		return transceiverNodeName;
	}

	public void setTransceiverNodeName(String transceiverNodeName) {
		this.transceiverNodeName = transceiverNodeName;
	}
	
	
}

