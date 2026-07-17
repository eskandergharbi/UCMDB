package com.nettom.ace.ucmdb.domain.dto;

import java.util.List;

public class PhysicalConfigurationDTO {
private String nodeId;
private String nodeType;
private List<CabinetDTO> cabinets;

public String getNodeId() {
	return nodeId;
}

public void setNodeId(String nodeId) {
	this.nodeId = nodeId;
}

public String getNodeType() {
	return nodeType;
}

public void setNodeType(String nodeType) {
	this.nodeType = nodeType;
}

public List<CabinetDTO> getCabinets() {
	return cabinets;
}

public void setCabinets(List<CabinetDTO> cabinets) {
	this.cabinets = cabinets;
}


}
