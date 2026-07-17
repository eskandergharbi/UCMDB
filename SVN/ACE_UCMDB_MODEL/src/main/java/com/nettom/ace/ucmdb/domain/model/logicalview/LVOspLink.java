package com.nettom.ace.ucmdb.domain.model.logicalview;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;

public class LVOspLink extends LVLink {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String ospElementId1;
	private String ospElementId2;
	
	private PossibleNodeType parentType1;
	private PossibleNodeType parentType2;
	
	private OspConnectionNodeType nodeType1;
	private OspConnectionNodeType nodeType2;
	
	public LVOspLink() {
		super();
	}
	
	public String getOspElementId1() {
		return ospElementId1;
	}
	
	public void setOspElementId1(String ospElementId1) {
		this.ospElementId1 = ospElementId1;
	}
	
	public String getOspElementId2() {
		return ospElementId2;
	}
	
	public void setOspElementId2(String ospElementId2) {
		this.ospElementId2 = ospElementId2;
	}
	
	public PossibleNodeType getParentType1() {
		return parentType1;
	}
	
	public void setParentType1(PossibleNodeType parentType1) {
		this.parentType1 = parentType1;
	}
	
	public PossibleNodeType getParentType2() {
		return parentType2;
	}
	
	public void setParentType2(PossibleNodeType parentType2) {
		this.parentType2 = parentType2;
	}
	
	public OspConnectionNodeType getNodeType1() {
		return nodeType1;
	}
	
	public void setNodeType1(OspConnectionNodeType nodeType1) {
		this.nodeType1 = nodeType1;
	}
	
	public OspConnectionNodeType getNodeType2() {
		return nodeType2;
	}
	
	public void setNodeType2(OspConnectionNodeType nodeType2) {
		this.nodeType2 = nodeType2;
	}
}
