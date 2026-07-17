package com.nettom.ace.ucmdb.domain.dto;

import java.util.ArrayList;
import java.util.List;

public class SlotDTO {
private NodeSlotDTO nodeSlotDTO;
private List<NodeBoardDTO> boards =new ArrayList<>();

public SlotDTO() {
	super();
}
public SlotDTO(NodeSlotDTO nodeSlotDTO) {
	super();
	this.nodeSlotDTO = nodeSlotDTO;
}
public NodeSlotDTO getNodeSlotDTO() {
	return nodeSlotDTO;
}
public void setNodeSlotDTO(NodeSlotDTO nodeSlotDTO) {
	this.nodeSlotDTO = nodeSlotDTO;
}
public List<NodeBoardDTO> getBoards() {
	return boards;
}
public void setBoards(List<NodeBoardDTO> boards) {
	this.boards = boards;
}

}
