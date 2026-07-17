package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlSeeAlso;

import com.nettom.ace.ucmdb.domain.model.NepObject;

/**
 * @author nsamman
 *
 */


@Entity
@Table(name = "INTERFACEASSOCIATION")
@XmlSeeAlso(value = {InterfaceChannel.class, InterfaceProtection.class, InterfaceXpic.class})
public abstract class InterfaceAssociation extends NepObject {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String versionId;
	protected String nodeId;
	protected String mainInterfaceKey;
	protected String associatedInterfaceKey;
	protected String nodeType;
	protected boolean allowTr;
	
	public InterfaceAssociation()
	{
		
	}
	
	public InterfaceAssociation(String id)
	{
		this.id = id;
	}

	@Id
	@Column(name="INTERFACEASSOCIATIONID")
	public String getId()
	{
		return id;
	}
	
	public void setId(String id)
	{
		this.id = id;
	}
    
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}


	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}


	@Column(name = "MAININTERFACEKEY")
	public String getMainInterfaceKey() {
		return mainInterfaceKey;
	}

	public void setMainInterfaceKey(String mainInterfaceKey) {
		this.mainInterfaceKey = mainInterfaceKey;
	}

	@Column(name="ASSOCIATEDINTERFACEKEY")
	public String getAssociatedInterfaceKey() {
		return associatedInterfaceKey;
	}

	public void setAssociatedInterfaceKey(String associatedInterfaceKey) {
		this.associatedInterfaceKey = associatedInterfaceKey;
	}

	public String getNodeType() {
		return nodeType;
	}

	@Column(name = "NODETYPE")
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	
	@Column(name ="ALLOWTRLINKONASSOCIATEDPORT")
	public boolean isAllowTr() {
		return allowTr;
	}

	public void setAllowTr(boolean allowTr) {
		this.allowTr = allowTr;
	}
	
	@SuppressWarnings("unchecked")
	public static <T extends InterfaceAssociation> T getInterfaceAssociation(Class<T> type)
	{
		if(type.isAssignableFrom(InterfaceProtection.class))
			return (T) new InterfaceProtection();
		
		if(type.equals(InterfaceChannel.class))
			return (T) new InterfaceChannel();
		
		if(type.equals(InterfaceXpic.class))
			return (T) new InterfaceXpic();
		
		return null;
	}
	
	public void init(String nodeId, String nodeType,String versionId, String mainInterfaceKey,String associatedInterfaceKey)
	{
		setNodeId(nodeId);
		setNodeType(nodeType);
		setVersionId(versionId);
		setMainInterfaceKey(mainInterfaceKey);
		setAssociatedInterfaceKey(associatedInterfaceKey);
	}
	
	public void copy(InterfaceAssociation association)
	{
		setVersionId(association.getVersionId()); 
		setNodeId(association.getNodeId());
		setMainInterfaceKey(association.getMainInterfaceKey());
		setAssociatedInterfaceKey(association.getAssociatedInterfaceKey());
		setNodeType(association.getNodeType());
		setAllowTr(association.isAllowTr());
	}
	
}
