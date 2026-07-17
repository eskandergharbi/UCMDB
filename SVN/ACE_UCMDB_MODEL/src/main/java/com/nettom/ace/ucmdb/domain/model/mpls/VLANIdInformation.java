package com.nettom.ace.ucmdb.domain.model.mpls;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;

public class VLANIdInformation implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String vlanId;
	private String cVlanId;
	private NODES category;
	private TelecomNodeBean<?> parentNode;
	private Object vlanLevel;/*
                        	  * VLANId is defined at: - NodeB level: vlanLevel=nodeB name - NodeInterface level: vlanLevel=interface - SubInterface level: vlanLevel=SubInterface - NodeB Traffic type
                        	  * level: vlanLevel=UserDemandsTrafficTypes
                        	  */
	private String vlanLevelName;
	private String mode;
	
	public enum VlanMode {
		ACCESS(1), TRUNK(2), NA(3), UNKNOWN(-1);
		
		@SuppressWarnings("unused")
		private int value;
		
		VlanMode(int value) {
			this.value = value;
		}
		
		public static VlanMode fromInt(int value) {
			switch (value)
			{
				case 1:
					return ACCESS;
				case 2:
					return TRUNK;
				case 3:
					return NA;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case ACCESS:
					return "Access";
				case TRUNK:
					return "Trunk";
				case NA:
					return "NA";
			default:
				break;
			}
			return "Unknown";
		}
		
		public static VlanMode fromString(String value) {
			if(value.equals(ACCESS.toString()))
				return ACCESS;
			else if(value.equals(TRUNK.toString()))
				return TRUNK;
			else if(value.equals(NA.toString()))
				return NA;
			return UNKNOWN;
		}
	}
	
	public VLANIdInformation(String vlanId, NODES category, TelecomNodeBean<?> parentNode, Object vlanLevel, String vlanLevelName, String mode) {
		super();
		this.vlanId = vlanId;
		this.category = category;
		this.parentNode = parentNode;
		this.vlanLevel = vlanLevel;
		this.vlanLevelName = vlanLevelName;
		this.mode = mode;
		
	}
	
	public String getVlanId() {
		return vlanId;
	}
	
	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}
	
	public NODES getCategory() {
		return category;
	}
	
	public void setCategory(NODES category) {
		this.category = category;
	}
	
	public TelecomNodeBean<?> getParentNode() {
		return parentNode;
	}
	
	public void setParentNode(TelecomNodeBean<?> parentNode) {
		this.parentNode = parentNode;
	}
	
	public Object getVlanLevel() {
		return vlanLevel;
	}
	
	public void setVlanLevel(Object vlanLevel) {
		this.vlanLevel = vlanLevel;
	}
	
	public String getVlanLevelName() {
		return vlanLevelName;
	}
	
	public void setVlanLevelName(String vlanLevelName) {
		this.vlanLevelName = vlanLevelName;
	}
	
	public String getMode() {
		return mode;
	}
	
	public void setMode(String mode) {
		this.mode = mode;
	}
	
	public Integer getVlanIdInt() {
		
		try
		{
			return Integer.valueOf(vlanId);
		}
		catch(Exception e)
		{
			return null;
		}
	}

	public String getCVlanId() {
		return cVlanId;
	}

	public void setCVlanId(String cVlanId) {
		this.cVlanId = cVlanId;
	}
}
