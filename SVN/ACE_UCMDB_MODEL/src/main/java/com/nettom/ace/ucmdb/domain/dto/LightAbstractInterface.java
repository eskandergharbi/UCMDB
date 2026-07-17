package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface.VirtualInterfaceName;

public class LightAbstractInterface implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7952023577715094989L;
	
	protected String id;

	protected String neId;
	protected PossibleNodeType neType;
	protected String key;
	protected String caption;
	protected String description;
	protected String interfaceType;
	protected String vrfName;
	protected String rdIdVpn;
	protected NeInterfaceType interfaceKind;
	protected Integer interfaceIndex;
	protected String parentInterfaceId;
	protected String parentInterfaceKey;
	protected String parentInterfaceCaption;
	protected String interfaceVlanId;
	protected String vlanSetTrunk;
	protected NodeInterfaceType nodeInterfaceType;
	
	public LightAbstractInterface(){
		
	}

	
	public LightAbstractInterface(String id) {
		super();
		this.id = id;
	}

	
	public LightAbstractInterface(String id,String caption, String interfaceType) {
		super();
		this.id = id;
		this.caption = caption;
		this.interfaceType = interfaceType;
	}



	public LightAbstractInterface(String neId,PossibleNodeType neType, String key, String caption,Integer interfaceIndex,NeInterfaceType interfaceKind,NodeInterfaceType nodeInterfaceType){
		this.neId=neId;
		this.neType=neType;
		this.key=key;
		this.caption=caption;
		this.interfaceIndex=interfaceIndex;
		this.interfaceKind=interfaceKind;
		this.nodeInterfaceType=nodeInterfaceType;
	}
	
	public LightAbstractInterface(String id,String neId,PossibleNodeType neType, String key, String caption, String description,String interfaceType, NeInterfaceType interfaceKind,String interfaceVlanId,String vlanSetTrunk) {
		super();
		this.id = id;
		this.neId=neId;
		this.neType=neType;
		this.key = key;
		this.caption = caption;
		this.description = description;
		this.interfaceType=interfaceType;
		this.interfaceKind=interfaceKind;
		this.interfaceVlanId= interfaceVlanId;
		this.vlanSetTrunk=vlanSetTrunk;
	}

	public LightAbstractInterface(String id,String neId,PossibleNodeType neType, String key, String caption, String description,String interfaceType, NeInterfaceType interfaceKind, Integer interfaceIndex,String parentInterfaceId,String parentInterfaceKey,String parentInterfaceCaption,String interfaceVlanId) {
		super();
		this.id = id;
		this.neId=neId;
		this.neType=neType;
		this.key = key;
		this.caption = caption;
		this.description = description;
		this.interfaceType=interfaceType;
		this.interfaceKind=interfaceKind;
		this.interfaceIndex=interfaceIndex;
		this.parentInterfaceId=parentInterfaceId;
		this.parentInterfaceKey=parentInterfaceKey;
		this.parentInterfaceCaption=parentInterfaceCaption;
		this.interfaceVlanId= interfaceVlanId;
	}
	public LightAbstractInterface(String id,String neId,PossibleNodeType neType, String key, String caption, String description,String interfaceType, NeInterfaceType interfaceKind,String interfaceVlanId,String vlanSetTrunk,NodeInterfaceType nodeInterfaceType) {
		super();
		this.id = id;
		this.neId=neId;
		this.neType=neType;
		this.key = key;
		this.caption = caption;
		this.description = description;
		this.interfaceType=interfaceType;
		this.interfaceKind=interfaceKind;
		this.interfaceVlanId= interfaceVlanId;
		this.vlanSetTrunk=vlanSetTrunk;
		this.nodeInterfaceType=nodeInterfaceType;
	}

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	public PossibleNodeType getNeType() {
		return neType;
	}

	public void setNeType(PossibleNodeType neType) {
		this.neType = neType;
	}

	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public String getCaption() {
		return caption;
	}
	public void setCaption(String caption) {
		this.caption = caption;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getInterfaceType() {
		return interfaceType;
	}
	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	public Integer getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(Integer interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}

	public NeInterfaceType getInterfaceKind() {
		return interfaceKind;
	}

	public void setInterfaceKind(NeInterfaceType interfaceKind) {
		this.interfaceKind = interfaceKind;
	}

	public String getVrfName() {
		return vrfName;
	}
	public void setVrfName(String vrfName) {
		this.vrfName = vrfName;
	}
	public String getRdIdVpn() {
		return rdIdVpn;
	}
	public void setRdIdVpn(String rdIdVpn) {
		this.rdIdVpn = rdIdVpn;
	}

	public String getParentInterfaceId() {
		return parentInterfaceId;
	}

	public void setParentInterfaceId(String parentInterfaceId) {
		this.parentInterfaceId = parentInterfaceId;
	}

	public String getParentInterfaceKey() {
		return parentInterfaceKey;
	}

	public void setParentInterfaceKey(String parentInterfaceKey) {
		this.parentInterfaceKey = parentInterfaceKey;
	}

	public String getParentInterfaceCaption() {
		return parentInterfaceCaption;
	}

	public void setParentInterfaceCaption(String parentInterfaceCaption) {
		this.parentInterfaceCaption = parentInterfaceCaption;
	}

	public String getInterfaceVlanId() {
		return interfaceVlanId;
	}

	public void setInterfaceVlanId(String interfaceVlanId) {
		this.interfaceVlanId = interfaceVlanId;
	}

	public String getVlanSetTrunk() {
		return vlanSetTrunk;
	}

	public void setVlanSetTrunk(String vlanSetTrunk) {
		this.vlanSetTrunk = vlanSetTrunk;
	}

	public NodeInterfaceType getNodeInterfaceType() {
		return nodeInterfaceType;
	}

	public void setNodeInterfaceType(NodeInterfaceType nodeInterfaceType) {
		this.nodeInterfaceType = nodeInterfaceType;
	}

	public String getInterfaceName(){
		if(caption!=null)
			return caption;
		else 
			if(key!=null)
				return key;	
		return null;
	}
	
	public String getParentInterfaceName(){
		if(parentInterfaceCaption!=null)
			return parentInterfaceCaption;
		else 
			if(parentInterfaceKey!=null)
				return parentInterfaceKey;	
		return null;
	
	}


	
	public static LightAbstractInterface fromNodeInterface(NodeInterface nodeInterface,String key,String portCaption,String neId,PossibleNodeType neType){
		if(nodeInterface==null)
			return null;
		return new LightAbstractInterface(nodeInterface.getId(),neId,neType,key, portCaption, nodeInterface.getDescription(),nodeInterface.getInterfaceType().toString(), NeInterfaceType.physical,nodeInterface.getVlanId(),nodeInterface.getVlanSetTrunk(),nodeInterface.getInterfaceType());
	}


	public static LightAbstractInterface fromVirtualInterface(VirtualInterface virtualInterface, VirtualInterfaceName interfaceName,String neId,PossibleNodeType neType){
		if(virtualInterface==null)
			return null;	
		NeInterfaceType interfaceType=NeInterfaceType.unknown;
		if(interfaceName.equals(VirtualInterfaceName.MANAGEMENT1))
			interfaceType=NeInterfaceType.management1;
		if(interfaceName.equals(VirtualInterfaceName.MANAGEMENT2)) 
			interfaceType=NeInterfaceType.management2;
		return new LightAbstractInterface(virtualInterface.getId(),neId,neType, virtualInterface.getElementName(), virtualInterface.getElementName(), virtualInterface.getDescription(),interfaceType.toString(), interfaceType,virtualInterface.getVlanId(),virtualInterface.getVlanSetTrunk());
	}

	public static LightAbstractInterface fromSubInterface(SubInterface subInterface,String parentInterfaceKey,String parentInterfaceCaption,String neId,PossibleNodeType neType){
		if(subInterface==null) 
			return null;
		return new LightAbstractInterface(subInterface.getId(),neId,neType,subInterface.getName(), subInterface.getName(), subInterface.getDescription(),NeInterfaceType.subInterface.toString(), NeInterfaceType.subInterface,subInterface.getIndex(),subInterface.getNodeInterfaceId(), parentInterfaceKey,parentInterfaceCaption,subInterface.getVlanId());
	}

	public static LightAbstractInterface fromLogicalInterface(LogicalInterface logicalInterface,String neId,PossibleNodeType neType){
		if(logicalInterface==null) 
			return null;
		return new LightAbstractInterface(logicalInterface.getId(),neId,neType,logicalInterface.getElementName(), logicalInterface.getElementName(), logicalInterface.getDescription(),logicalInterface.getLogicalInterfaceType()!=null? logicalInterface.getLogicalInterfaceType().toString():null, NeInterfaceType.logical,logicalInterface.getVlanId(),logicalInterface.getVlanSetTrunk());
	}	


}
