package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.entity.EntitySetForMap;

public class ProcessingBoardMappingSet extends EntitySetForMap<ProcessingBoardMapping, String>  {

	private static final long serialVersionUID = 1L;

	/**
	 * @param id
	 * @param set
	 */
	public ProcessingBoardMappingSet(String model, Set<ProcessingBoardMapping> set) {
		super(model, set);
	}
	
	// connectionslot 18 to slot 1
	public Integer getRealSlot(Integer slot, String boardType) {
		for (ProcessingBoardMapping processingBoardMapping : set) {
			if (processingBoardMapping.getConnectionSlot().equals(slot)
					&& processingBoardMapping.getConnectionBoardTypeCode().equalsIgnoreCase(boardType)) {
				return processingBoardMapping.getSlot();
			}
		}
		return slot;
	}
		
	//
	public Integer getRealInterface(Integer slot, Integer portIdx, String boardType) {

		for (ProcessingBoardMapping processingBoardMapping : set) {
			if (processingBoardMapping.getConnectionSlot().equals(slot)
					&& processingBoardMapping.getConnectionBoardTypeCode().equalsIgnoreCase(boardType)) {
				return (portIdx + (processingBoardMapping.getConnectionFirstInterface() - 1));
			}
		}
		return portIdx;
	}

	// slot 1 to connectionslot 18
	public Integer getProcessedSlot(Integer slot, Integer portIdx, String boardType) {
		for (ProcessingBoardMapping processingBoardMapping : set) {
			if (processingBoardMapping.getSlot().equals(slot)
					&& processingBoardMapping.getBoardTypeCode().equalsIgnoreCase(boardType)
					&& portIdx >= processingBoardMapping.getConnectionFirstInterface()
					&& portIdx <= processingBoardMapping.getConnectionLastInterface()) {
				return processingBoardMapping.getConnectionSlot();
			}
		}
		return slot;
	}

//	public Integer getProcessedInterface(Integer cabinet, Integer shelf, Integer slot, Integer boardIdx, Integer portIdx, String boardType) {
	public Integer getProcessedInterface(Integer slot, Integer portIdx, String boardType) {
		for (ProcessingBoardMapping processingBoardMapping : set) {
			if (processingBoardMapping.getSlot().equals(slot)
					&& processingBoardMapping.getBoardTypeCode().equalsIgnoreCase(boardType)
					&& portIdx >= processingBoardMapping.getConnectionFirstInterface()
					&& portIdx <= processingBoardMapping.getConnectionLastInterface()) {
				return (portIdx - processingBoardMapping.getConnectionFirstInterface() + 1);
			}
		}
		return portIdx;
	}

}
