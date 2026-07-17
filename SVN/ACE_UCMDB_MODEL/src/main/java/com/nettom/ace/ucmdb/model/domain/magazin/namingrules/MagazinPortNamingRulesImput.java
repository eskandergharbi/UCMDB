package com.nettom.ace.ucmdb.model.domain.magazin.namingrules;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;


public class MagazinPortNamingRulesImput implements Serializable{
	private static final long serialVersionUID = -711040768629517314L;
	public enum PortNamingRules  {
		Default, Sequential, Slash_Based,PatternBased
	}
	private final String defaultSeperator="-";
	private final String slashBasedSeperator="/";
	
	public final static  String  frontEndPrefix="A";
	public final static  String backEndPrefix="B";

	private String prefix;
	private String seperator;
	private PortNamingRules namingRule;
	private Integer rowIndex;
	private Integer columnIndex;
	private Integer rowStartIndex;
	private Integer columnStartIndex;
	private Integer rowSize;
	private Integer columnSize;
	private String prefixAmendment;
	
	private String neCode;
	private String neCode2;
	private String cabinetName;
	private String magazineName;
	private String pattern;



	public MagazinPortNamingRulesImput(String prefix, PortNamingRules namingRule, Integer rowIndex,Integer columnIndex, Integer rowStartIndex, Integer columnStartIndex, Integer rowSize, Integer columnSize,String prefixAmendment,
			String neCode, String cabinetName, String magazineName, String pattern, String neCode2) {
		super();
		this.prefix = prefix;
		this.namingRule = namingRule;
		this.rowIndex = rowIndex;
		this.columnIndex = columnIndex;
		this.rowStartIndex = rowStartIndex;
		this.columnStartIndex = columnStartIndex;
		this.rowSize = rowSize;
		this.columnSize = columnSize;
		this.prefixAmendment=prefixAmendment;
		
		this.neCode = neCode;
		this.neCode2 = neCode2;
		this.cabinetName = cabinetName;
		this.magazineName = magazineName;
		this.pattern = pattern;
		
		generateSeperator();
	}


	private void generateSeperator() {
		if(namingRule!=null){
			switch (namingRule) {
			case Default:
				seperator=defaultSeperator;
				break;
			case Sequential:
				seperator="";
				break;
			case Slash_Based:
				seperator=slashBasedSeperator;
				break;
			default:
				break;
			}
		}
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getSeperator() {
		return seperator;
	}

	public void setSeperator(String seperator) {
		this.seperator = seperator;
	}

	public PortNamingRules getNamingRule() {
		return namingRule;
	}

	public void setNamingRule(PortNamingRules namingRule) {
		this.namingRule = namingRule;
	}

	public Integer getRowIndex() {
		return rowIndex;
	}

	public void setRowIndex(Integer rowIndex) {
		this.rowIndex = rowIndex;
	}

	public Integer getColumnIndex() {
		return columnIndex;
	}

	public void setColumnIndex(Integer columnIndex) {
		this.columnIndex = columnIndex;
	}

	public Integer getRowSize() {
		return rowSize;
	}

	public void setRowSize(Integer rowSize) {
		this.rowSize = rowSize;
	}

	public Integer getColumnSize() {
		return columnSize;
	}

	public void setColumnSize(Integer columnSize) {
		this.columnSize = columnSize;
	}


	public Integer getRowStartIndex() {
		return rowStartIndex;
	}


	public void setRowStartIndex(Integer rowStartIndex) {
		this.rowStartIndex = rowStartIndex;
	}


	public Integer getColumnStartIndex() {
		return columnStartIndex;
	}


	public void setColumnStartIndex(Integer columnStartIndex) {
		this.columnStartIndex = columnStartIndex;
	}


	public String getSide() {
		return prefixAmendment;
	}


	public void setSide(String prefixAmendment) {
		this.prefixAmendment = prefixAmendment;
	}
	
	
	public String getNeCode() {
		return neCode;
	}


	public void setNeCode(String neCode) {
		this.neCode = neCode;
	}

	

	public String getNeCode2() {
		return neCode2;
	}


	public void setNeCode2(String neCode2) {
		this.neCode2 = neCode2;
	}


	public String getCabinetName() {
		return cabinetName;
	}


	public void setCabinetName(String cabinetName) {
		this.cabinetName = cabinetName;
	}


	public String getMagazineName() {
		return magazineName;
	}


	public void setMagazineName(String magazineName) {
		this.magazineName = magazineName;
	}


	public String getPattern() {
		return pattern;
	}


	public void setPattern(String pattern) {
		this.pattern = pattern;
	}


	public static MagazinPortNamingRulesImput getMagazinPortNamingRulesImput(Mdf mdf, MdfCabinet cabinet,MdfPort port,MdfMagazine mdfMagazin,String prefixAmendment){
		return new MagazinPortNamingRulesImput(cabinet.getName(), cabinet.getNamingRule(), port.getRowIndex(), port.getColumnIndex(), mdfMagazin.getStartRowIndex(), mdfMagazin.getStartColumnIndex(), mdfMagazin.getRowSize(), mdfMagazin.getColumnSize(),prefixAmendment,
				mdf.getCode(), cabinet.getName(), mdfMagazin.getName(), cabinet.getNamingRulePattern(), mdf.getCode2());

	}


	public static MagazinPortNamingRulesImput getMagazinPortNamingRulesImput(Odf odf,OdfCabinet newCabinet, OdfPort port,
			OdfMagazine currentMagazine, String prefixAmendment) {
		return new MagazinPortNamingRulesImput(newCabinet.getName(), newCabinet.getNamingRule(), port.getRowIndex(), port.getColumnIndex(), currentMagazine.getStartRowIndex(), currentMagazine.getStartColumnIndex(), currentMagazine.getRowSize(), currentMagazine.getColumnSize(),prefixAmendment,
				odf.getCode(), newCabinet.getName(), currentMagazine.getName(), newCabinet.getNamingRulePattern(), odf.getCode2());
	}
	 
}
