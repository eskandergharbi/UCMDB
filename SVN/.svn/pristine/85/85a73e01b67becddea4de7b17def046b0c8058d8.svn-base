package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import com.nettom.ace.ucmdb.domain.model.NepObject;


/**
 * 
 * @author hfatfat
 *
 */
@Entity
@Table(name = "SIGNALFLOWPROTECTION",uniqueConstraints=
		@UniqueConstraint(columnNames={"equipmentmodel_id", "boardtype_id", "shelftype_id"}))
public class SignalFlowProtection extends NepObject{

	/**
	 * 
	 */
    private static final long serialVersionUID = 1L;
	private String boardType;
	private String shelfType;
	private String equipmentModel;
	private Boolean isOdukProtection = false;
	private Boolean isTransponderProtection = false;
	// Constructors
	
	/** default constructor */
	public SignalFlowProtection() {
		super();
	}
	
	/** full constructor */
	public SignalFlowProtection(String boardType, String shelfType, String equipmentModel,Boolean isOdukProtection,Boolean isTransponderProtection) {
		super();
		this.boardType = boardType;
		this.shelfType = shelfType;
		this.equipmentModel = equipmentModel;
		this.setIsOdukProtection(isOdukProtection);
		this.setIsTransponderProtection(isTransponderProtection);
	}

	
	public SignalFlowProtection(String id) {
		super();
		this.id = id;
	}
	
	@Id
	@Column(name = "signalflowprotectionId", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	
	@Column(name = "boardtype_id", nullable = false)
	public String getBoardType() {
		return this.boardType;
	}
	
	public void setBoardType(String boardType) {
		this.boardType = boardType;
	}
	
	@Column(name = "shelftype_id",  nullable = false)
	public String getShelfType() {
		return this.shelfType;
	}
	
	public void setShelfType(String shelfType) {
		this.shelfType = shelfType;
	}
	
	@Column(name = "equipmentmodel_id", nullable = false)
	public String getEquipmentModel() {
		return this.equipmentModel;
	}
	
	public void setEquipmentModel(String equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

	@Column(name = "isOdukProtection", nullable = false)
	public Boolean getIsOdukProtection() {
		return this.isOdukProtection;
	}
	
	public void setIsOdukProtection(Boolean isOdukProtection) {
		this.isOdukProtection = isOdukProtection;
	}
	
	@Column(name = "isTransponderProtection", nullable = false)
	public Boolean getIsTransponderProtection() {
		return this.isTransponderProtection;
	}
	
	public void setIsTransponderProtection(Boolean isTransponderProtection) {
		this.isTransponderProtection = isTransponderProtection;
	}
}
