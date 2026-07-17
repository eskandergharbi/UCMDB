package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules;

@Entity
@Table(name = "FIBER_DISTRIBUTION_FRAME_CABINET_VW")
public class InvFiberDistributionFrameCabinet extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6260790867189295916L;
 	private String odfObjectId;
	private int rowSize = 69;
	private int columnSize = 6;
	private String odfId;
	private int rowStartingIndex = 1, columnStartingIndex = 1;
	private PortNamingRules namingRule;
	private String namingRulePattern;
	

	@Id
	@Override
	@Column(name = "cabinetid")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "Cabinet Name", order = 0)
	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return super.getName();
	}

	@PropertyUI(displayName = "Row Size", order = 1)
	public int getRowSize() {
		return rowSize;
	}
	
	@PropertyUI(displayName = "Column Size", order = 2)
	public int getColumnSize() {
		return columnSize;
	}

	@PropertyUI(displayName = "Fiber Distribution Frame Id", order = 3)
	@Column(name = "ODF_OBJECTID")
	public String getOdfObjectId() {
		return odfObjectId;
	}
	
	@PropertyUI(displayName = "Row Start Index", order = 4)
	@Column(name = "ROW_STARTING_INDEX")
	public int getRowStartingIndex() {
		return rowStartingIndex;
	}
	
	@PropertyUI(displayName = "Column Start Index", order = 5)
	@Column(name = "COLUMN_STARTING_INDEX")
	public int getColumnStartingIndex() {
		return columnStartingIndex;
	}
	
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	

	public void setOdfObjectId(String odfObjectId) {
		this.odfObjectId = odfObjectId;
	}

	
	public void setColumnSize(int columnSize) {
		this.columnSize = columnSize;
	}

	public String getOdfId() {
		return odfId;
	}

	public void setOdfId(String odfId) {
		this.odfId = odfId;
	}

	

	public void setRowSize(int rowSize) {
		this.rowSize = rowSize;
	}

	

	public void setRowStartingIndex(int rowStartingIndex) {
		this.rowStartingIndex = rowStartingIndex;
	}

	

	public void setColumnStartingIndex(int columnStartingIndex) {
		this.columnStartingIndex = columnStartingIndex;
	}

	@Column(name = "NAMING_RULE")
	@Enumerated(EnumType.STRING)
	public PortNamingRules getNamingRule() {
		return namingRule;
	}

	public void setNamingRule(PortNamingRules namingRule) {
		this.namingRule = namingRule;
	}

	@Column(name = "NAMING_RULE_PATTERN")
	public String getNamingRulePattern() {
		return namingRulePattern;
	}

	public void setNamingRulePattern(String namingRulePattern) {
		this.namingRulePattern = namingRulePattern;
	}
	
	
}
