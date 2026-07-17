package com.nettom.ace.ucmdb.domain.model.preferences;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

@Entity
@Table(name = "TRLINKPREFERENCES")
public class TrLinkPreferences implements PersistentEntity<NodeInterfaceType>, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private NodeInterfaceType nodeInterfaceType;
	
	private String preferredLinkType;
	
	private String preferredInternalLinkType;
	
	public TrLinkPreferences() {
		
	}
	
	@Id
	@Column(name = "nodeinterfacetype")
	public NodeInterfaceType getNodeInterfaceType() {
		return nodeInterfaceType;
	}
	
	@Override
	@Transient
	public NodeInterfaceType getId() {
		return getNodeInterfaceType();
	}
	
	
	public void setNodeInterfaceType(NodeInterfaceType nodeInterfaceType) {
		this.nodeInterfaceType = nodeInterfaceType;
	}
	
	@Column(name = "trlinktypeid")
	@XmlIDREF
	public String getPreferredLinkType() {
		return preferredLinkType;
	}
	
	public void setPreferredLinkType(String preferredLinkType) {
		this.preferredLinkType = preferredLinkType;
	}
	
	@Column(name = "internallinktypeid")
	@XmlIDREF
	public String getPreferredInternalLinkType() {
		return preferredInternalLinkType;
	}
	
	public void setPreferredInternalLinkType(String preferredInternalLinkType) {
		this.preferredInternalLinkType = preferredInternalLinkType;
	}
	
}
