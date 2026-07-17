package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "COPPER_DISTRIBUTION_FRAME_CABINET_VW")
public class InvCopperDistributionFrameCabinet extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1083506150297616574L;
 	private String mdfId;
	private Long rowSize;
	private String cabinetTypeId;
	private Long rowStartingIndex;
	private Long columnStartingIndex;
	private String mdfTypeId;
	private String namingRule;
	private String namingRulePattern;
	private String mdfObjectId;
	private Long columnSize;

	
	@Id
	@Override
	@Column(name = "CABINETID")
	public String getId() {
 		return super.getId();
	}
	
	@Override
	@PropertyUI(displayName = "Cabinet Name", order = 0)
	public String getName() {
 		return super.getName();
	}

	@PropertyUI(displayName = "Rows Size", order = 1)
	public Long getRowSize() {
		return rowSize;
	}
	
	@PropertyUI(displayName = "Column Size", order = 2)
	public Long getColumnSize() {
		return columnSize;
	}

	@PropertyUI(displayName = "Copper Distribution Frame Id", order = 3)
	@Column(name = "MDF_OBJECTID")
	public String getMdfObjectId() {
		return mdfObjectId;
	}
	
	@PropertyUI(displayName = "Row Start Index", order = 4)
	@Column(name = "ROW_STARTING_INDEX")
	public Long getRowStartingIndex() {
		return rowStartingIndex;
	}
	
	@PropertyUI(displayName = "Column Start Index", order = 5)
	@Column(name = "COLUMN_STARTING_INDEX")
	public Long getColumnStartingIndex() {
		return columnStartingIndex;
	}
	
	public void setColumnSize(Long columnSize) {
		this.columnSize = columnSize;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getMdfId() {
		return mdfId;
	}

	public void setMdfId(String mdfId) {
		this.mdfId = mdfId;
	}


	public void setRowSize(Long rowSize) {
		this.rowSize = rowSize;
	}

	public String getCabinetTypeId() {
		return cabinetTypeId;
	}

	public void setCabinetTypeId(String cabinetTypeId) {
		this.cabinetTypeId = cabinetTypeId;
	}

	

	public void setRowStartingIndex(Long rowStartingIndex) {
		this.rowStartingIndex = rowStartingIndex;
	}

	

	public void setColumnStartingIndex(Long columnStartingIndex) {
		this.columnStartingIndex = columnStartingIndex;
	}

	@Column(name = "MDF_TYPE_ID")
	public String getMdfTypeId() {
		return mdfTypeId;
	}

	public void setMdfTypeId(String mdfTypeId) {
		this.mdfTypeId = mdfTypeId;
	}

	@Column(name = "NAMING_RULE")
	public String getNamingRule() {
		return namingRule;
	}

	public void setNamingRule(String namingRule) {
		this.namingRule = namingRule;
	}

	@Column(name = "NAMING_RULE_PATTERN")
	public String getNamingRulePattern() {
		return namingRulePattern;
	}

	public void setNamingRulePattern(String namingRulePattern) {
		this.namingRulePattern = namingRulePattern;
	}

	

	public void setMdfObjectId(String mdfObjectId) {
		this.mdfObjectId = mdfObjectId;
	}

	
}
