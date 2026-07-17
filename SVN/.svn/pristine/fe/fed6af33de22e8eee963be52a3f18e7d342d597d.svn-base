package com.nettom.ace.ucmdb.domain.dto;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;

public class OspConnectionNodeDto {

	private String id;
	private String name;
	private String nodeId;
	private OspConnectionNodeType nodeType;
	private String versionId;
	private String end;
	private PossibleNodeType parentNodeType;
	
	private String cabinetName;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public OspConnectionNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(OspConnectionNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	public String getElementEnd() {
		return end;
	}

	public void setElementEnd(String end) {
		this.end = end;
	}
 
	public OspConnectionNodeDto() {
	}

	public OspConnectionNodeDto(String nodeId, String name, String versionId) {
		super();
		this.name = name;
		this.nodeId = nodeId;
		this.versionId = versionId;
	}

	public OspConnectionNodeDto(OdfPort port,String cabinetName) {
		
		setName(port.getPortName() != null && !port.getPortName().trim().isEmpty() ? port.getPortName()
				: cabinetName + "-"+ port.getKey());
		setNodeId(port.getNodeId());
		setId(port.getId());
		setNodeType(OspConnectionNodeType.OdfPort);
	}

	public OspConnectionNodeDto(MdfPort port,String cabinetName) {
		setName(port.getPortName() != null && !port.getPortName().trim().isEmpty() ? port.getPortName()
				: cabinetName + "-"+  port.getKey());
		setNodeId(port.getNodeId());
		setId(port.getId());
		setNodeType(OspConnectionNodeType.MdfPort);
	}
	public OspConnectionNodeDto(CopperPair  element,String subUnitName) {
		setName(subUnitName+ " - "+ element.getName());
		setNodeId(element.getCableTube());
		setId(element.getId());
		setNodeType(OspConnectionNodeType.CopperPair);
	}
	public OspConnectionNodeDto(CoaxPair  element,String subUnitName) {
		setName(subUnitName+ " - "+element.getName());
		setNodeId(element.getCableTube());
		setId(element.getId());
		setNodeType(OspConnectionNodeType.CoaxPair);
	}
	public OspConnectionNodeDto(FoStrand  element,String buffer) {
		setName(buffer+ " - "+element.getName());
		setNodeId(element.getCableTube());
		setId(element.getId());
		setNodeType(OspConnectionNodeType.FoStrand);
 	}
	public OspConnectionNodeDto(NodeInterfaceBean port) {
		setName(port.getNodeInterfaceNameWithTechnology());
		setNodeId(port.getId());
		setId(port.getId());
		setNodeType(OspConnectionNodeType.NodeInterface);
 	}

}
