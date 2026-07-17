package com.nettom.ace.ucmdb.domain.model.network.mdf;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules;

@Entity
@Table(name = "MDFCABINET")
public class MdfCabinet extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private int rowSize = 69;
	private int columnSize = 6;
	private String mdfId;
	private String cabinetType;
	private int rowStartingIndex = 1, columnStartingIndex = 1; 
	private PortNamingRules namingRule;
	private String namingRulePattern;
		
	/** default constructor */
	public MdfCabinet() {
	}
	
	/** minimal constructor */
	public MdfCabinet(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "cabinetid", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	
	@Column(name = "Name")
	@PropertyUI(displayName = "Name", order = 0)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "rowSize")
	@PropertyUI(displayName = "Row Size", order = 1)
	public int getRowSize() {
		return rowSize;
	}
	
	public void setRowSize(int rowSize) {
		this.rowSize = rowSize;
	}
	
	@Column(name = "columnSize")
	@PropertyUI(displayName = "Column Size", order = 2)
	public int getColumnSize() {
		return columnSize;
	}
	
	public void setColumnSize(int columnSize) {
		this.columnSize = columnSize;
	}
	
	@Column(name = "MdfId")
	public String getMdfId() {
		return mdfId;
	}
	
	public void setMdfId(String mdfId) {
		this.mdfId = mdfId;
	}
	 
	public String toString() {
		return getName();
	}

	@Column(name = "cabinetTypeId")
	@PropertyUI(displayName = "Category Type", order = 3)
	public String getCabinetType() {
		return cabinetType;
	}

	public void setCabinetType(String cabinetType) {
		this.cabinetType = cabinetType;
	}
	
	@Column(name = "ROW_STARTING_INDEX")
	public int getRowStartingIndex() {
		return rowStartingIndex;
	}

	public void setRowStartingIndex(int rowStartingIndex) {
		this.rowStartingIndex = rowStartingIndex;
	}

	@Column(name = "COLUMN_STARTING_INDEX")
	@PropertyUI(displayName = "Column Starting Index", order = 4)
	public int getColumnStartingIndex() {
		return columnStartingIndex;
	}

	public void setColumnStartingIndex(int columnStartingIndex) {
		this.columnStartingIndex = columnStartingIndex;
	}
	@Column(name = "NAMING_RULE")
	@PropertyUI(displayName = "Naming Rule", order = 5)
	@Enumerated(EnumType.STRING)
	public PortNamingRules getNamingRule() {
		return namingRule;
	}

	public void setNamingRule(PortNamingRules namingRule) {
		this.namingRule = namingRule;
	}

	@Column(name = "NAMING_RULE_PATTERN")
	@PropertyUI(displayName = "Naming Rule Pattern", order = 6)
	public String getNamingRulePattern() {
		return namingRulePattern;
	}

	public void setNamingRulePattern(String namingRulePattern) {
		this.namingRulePattern = namingRulePattern;
	}
	
	
	
	
}
