package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.InstanceType;

@Entity
@Table(name = "PROCESSINGBOARDMAPPING")
public class ProcessingBoardMapping extends InstanceType /* implements IMultiIndexed<String> */{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String modelName;
	private String boardTypeCode;
	private int slot;
	private String connectionBoardTypeCode;
	private int connectionSlot;
	private int connectionFirstInterface;
	private int connectionLastInterface;
	
	// Property accessory
	@Id
	@Column(name = "ProcessingBoardMappingID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	/*@Override
	@Transient
	public String getMultiIndexPk() {		
		return getId();
	}*/
	
	
	@Column(name = "ModelName")
	public String getModelName() {
		return this.modelName;
	}
	
	public void setModelName(String modelName) {
		this.modelName = modelName;
	}
	
	@Column(name = "BoardTypeCode")
	public String getBoardTypeCode() {
		return this.boardTypeCode;
	}
	
	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}
	
	@Column(name = "Slot")
	public Integer getSlot() {
		return this.slot;
	}
	
	public void setSlot(Integer slot) {
		this.slot = slot;
	}
	
	@Column(name = "ConnectionBoardTypeCode")
	public String getConnectionBoardTypeCode() {
		return this.connectionBoardTypeCode;
	}
	
	public void setConnectionBoardTypeCode(String connectionBoardTypeCode) {
		this.connectionBoardTypeCode = connectionBoardTypeCode;
	}
	
	@Column(name = "ConnectionSlot")
	public Integer getConnectionSlot() {
		return this.connectionSlot;
	}
	
	public void setConnectionSlot(Integer connectionSlot) {
		this.connectionSlot = connectionSlot;
	}
	
	@Column(name = "ConnectionFirstInterface")
	public Integer getConnectionFirstInterface() {
		return this.connectionFirstInterface;
	}
	
	public void setConnectionFirstInterface(Integer connectionFirstInterface) {
		this.connectionFirstInterface = connectionFirstInterface;
	}
	
	@Column(name = "ConnectionLastInterface")
	public Integer getConnectionLastInterface() {
		return this.connectionLastInterface;
	}
	
	public void setConnectionLastInterface(Integer connectionLastInterface) {
		this.connectionLastInterface = connectionLastInterface;
	}
	
	
	/*public enum ProcessingBoardMappingIndexes implements IndexableDef<ProcessingBoardMapping> {
		
		ModelName {
			public Object getIndexedValue(ProcessingBoardMapping record) {
				return record.getModelName();
			}
			
			@Override
			public String getIndexName() {
				return "getModelName";
			}
		}
	}*/
	
}
