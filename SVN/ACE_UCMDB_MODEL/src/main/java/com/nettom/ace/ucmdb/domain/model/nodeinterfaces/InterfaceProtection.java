package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.UserTypes.AllowProtectPortConnection;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PortectionType;

/**
 * @author sdeeb
 *
 */
@Entity
public class InterfaceProtection extends InterfaceAssociation {
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	
	AllowProtectPortConnection allowProtectPortConnection = AllowProtectPortConnection.Yes;
	PortectionType portectionType = PortectionType.BoardProectection;
	
	public InterfaceProtection(){
		super();
	}
	
	public InterfaceProtection(String id){
		super(id);
	}

	public void setAllowTrLinkOnProtectPort(boolean allowTr) {
		this.allowTr = allowTr;
	}
	
	public InterfaceProtection clone(){
		InterfaceProtection interfaceProtection = new InterfaceProtection(id);
		interfaceProtection.setMainInterfaceKey(mainInterfaceKey);
		interfaceProtection.setNodeId(nodeId);
		interfaceProtection.setNodeType(nodeType);
		interfaceProtection.setAssociatedInterfaceKey(associatedInterfaceKey);
		interfaceProtection.setAllowProtectPortConnection(allowProtectPortConnection);
		interfaceProtection.setPortectionType(portectionType);
		interfaceProtection.setVersionId(versionId);
		return interfaceProtection;
	}
	
	public void copy(InterfaceProtection protection)
	{
		super.copy(protection);
		setAllowProtectPortConnection(protection.getAllowProtectPortConnection());
		setPortectionType(protection.getPortectionType());
	}

	@Column(name = "ALLOWPROTECTPORTCONNECTION")
	@Enumerated(EnumType.STRING)
	public AllowProtectPortConnection getAllowProtectPortConnection() {
		return allowProtectPortConnection;
	}

	public void setAllowProtectPortConnection(AllowProtectPortConnection allowProtectPortConnection) {
		this.allowProtectPortConnection = allowProtectPortConnection;
	}

	@Column(name = "PORTECTIONTYPE")
	@Enumerated(EnumType.STRING)
	public PortectionType getPortectionType() {
		return portectionType;
	}

	public void setPortectionType(PortectionType portectionType) {
		this.portectionType = portectionType;
	}
	
	public void init(String nodeId, String nodeType,String versionId, String mainInterfaceKey,String associatedInterfaceKey)
	{
		super.init(nodeId, nodeType, versionId, mainInterfaceKey, associatedInterfaceKey);
		setAllowTrLinkOnProtectPort(false);
		setAllowProtectPortConnection(AllowProtectPortConnection.No);
		setPortectionType(PortectionType.PortProtection);
	}
	
}