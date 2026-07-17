package com.nettom.ace.ucmdb.domain.jasperreports;


import java.io.Serializable;

public class LinkInfo implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7486197031145694284L;
	private String localInterface;
	private String localInterfaceCaption;
	private String farSiteName;
	private String farNEId;
	private String farInterface;
	private String farInterfaceCaption;
	private String linkName;
	private String linkId;
	private boolean isMwLink;
	
	public LinkInfo() {
		
	}
	
	public LinkInfo(String localInterface, String farNEId, String farInterface, String linkName, String linkId, boolean isMwLink) {
		init(localInterface, farNEId, farInterface, linkName, linkId, isMwLink);
	}
	
	public LinkInfo(String localInterface, String localInterfaceCaption,String farNEId, String farInterface,String farInterfaceCaption, String linkName, String linkId, boolean isMwLink) {
        init(localInterface, localInterfaceCaption, farNEId, farInterface, farInterfaceCaption, linkName, linkId, isMwLink);
    }

	
	public LinkInfo(String localInterface,String localInterfaceCaption, String farSiteName, String farNEId, String farInterface,String farInterfaceCaption, String linkName, String linkId, boolean isMwLink) {
		init(localInterface, localInterfaceCaption, farSiteName, farNEId, farInterface, farInterfaceCaption, linkName, linkId, isMwLink);
	}

	public String getLocalInterface() {
		return localInterface;
	}

	public void setLocalInterface(String localInterface) {
		this.localInterface = localInterface;
	}

	public String getFarSiteName() {
		return farSiteName;
	}

	public void setFarSiteName(String farSiteName) {
		this.farSiteName = farSiteName;
	}

	public String getFarNEId() {
		return farNEId;
	}

	public void setFarNEId(String farNEId) {
		this.farNEId = farNEId;
	}

	public String getFarInterface() {
		return farInterface;
	}

	public void setFarInterface(String farInterface) {
		this.farInterface = farInterface;
	}

	public String getLinkName() {
		return linkName;
	}

	public void setLinkName(String linkName) {
		this.linkName = linkName;
	}
	
	public String getLinkId() {
		return linkId;
	}
	
	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}
	
	public boolean isMwLink() {
		return isMwLink;
	}

	public void setMwLink(boolean isMwLink) {
		this.isMwLink = isMwLink;
	}

	public String getLocalInterfaceCaption() {
		return localInterfaceCaption;
	}

	public void setLocalInterfaceCaption(String localInterfaceCaption) {
		this.localInterfaceCaption = localInterfaceCaption;
	}

	public String getFarInterfaceCaption() {
		return farInterfaceCaption;
	}

	public void setFarInterfaceCaption(String farInterfaceCaption) {
		this.farInterfaceCaption = farInterfaceCaption;
	}

	public void init(String localInterface,String localInterfaceCaption, String farSiteName, String farNEId, String farInterface,String farInterfaceCaption, String linkName, String linkId, boolean isMwLink) {
        this.localInterface = localInterface;
        this.localInterfaceCaption = localInterfaceCaption;
        this.farSiteName = farSiteName;
        this.farNEId = farNEId;
        this.farInterface = farInterface;
        this.farInterfaceCaption = farInterfaceCaption;
        this.linkName = linkName;
        this.linkId = linkId;
        this.isMwLink = isMwLink;
    }

	
	public void init(String localInterface, String localInterfaceCaption,String farNEId, String farInterface,String farInterfaceCaption, String linkName, String linkId, boolean isMwLink) {
		init(localInterface, localInterfaceCaption, null, farNEId, farInterface, farInterfaceCaption, linkName, linkId, isMwLink);
	}
	
	public void init(String localInterface, String farNEId, String farInterface, String linkName, String linkId, boolean isMwLink) {
		init(localInterface, null, farNEId, farInterface, null, linkName, linkId, isMwLink);
	}
	
}

