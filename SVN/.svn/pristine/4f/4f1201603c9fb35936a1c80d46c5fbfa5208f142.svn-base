package com.nettom.ace.ucmdb.domain.model.odf;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules;

@Entity
@Table(name = "ODFCABINET")
public class OdfCabinet extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String name;
	private int rowSize = 69;
	private int columnSize = 6;
	private String odfId;
	private int rowStartingIndex = 1, columnStartingIndex = 1;
	private PortNamingRules namingRule;
	private String namingRulePattern;
	private List<OdfMagazine> odfMagazines;

	/** default constructor */
	public OdfCabinet() {
	}

	/** minimal constructor */
	public OdfCabinet(String id) {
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
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "rowSize")
	public int getRowSize() {
		return rowSize;
	}

	public void setRowSize(int rowSize) {
		this.rowSize = rowSize;
	}

	@Column(name = "columnSize")
	public int getColumnSize() {
		return columnSize;
	}

	public void setColumnSize(int columnSize) {
		this.columnSize = columnSize;
	}

	@Column(name = "OdfId")
	public String getOdfId() {
		return odfId;
	}

	public void setOdfId(String odfId) {
		this.odfId = odfId;
	}

	public String toString() {
		return getName();
	}

	@Column(name = "ROW_STARTING_INDEX")
	public int getRowStartingIndex() {
		return rowStartingIndex;
	}

	public void setRowStartingIndex(int rowStartingIndex) {
		this.rowStartingIndex = rowStartingIndex;
	}

	@Column(name = "COLUMN_STARTING_INDEX")
	public int getColumnStartingIndex() {
		return columnStartingIndex;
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
	@Transient
public List<OdfMagazine> getOdfMagazines() {
	return odfMagazines;
}
	@Transient
	public void setOdfMagazines(List<OdfMagazine> odfMagazines) {
		 this.odfMagazines=odfMagazines;
	}
}
