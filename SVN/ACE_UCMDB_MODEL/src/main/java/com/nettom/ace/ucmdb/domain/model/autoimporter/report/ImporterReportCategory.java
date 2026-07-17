package com.nettom.ace.ucmdb.domain.model.autoimporter.report;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;

@XmlType(name = "ReportCategory")
@XmlEnum
public enum ImporterReportCategory {

	MISSING_COORDINATE("MISSING_COORDINATE"), WRONG_COORDINATE("WRONG_COORDINATE"),
	ALREADY_EXISITING_ELEMENT("Already Existing Node"), MISSING_DATA("MISSING_DATA"),
	MAX_NUMBER_OF_ABIS_PORT("MAX_NUMBER_OF_ABIS_PORT"), NO_FREE_BOARD_PORT("NO_FREE_BOARD_PORT"),
	MAX_NUMBER_OF_IUB_PORT("MAX_NUMBER_OF_IUB_PORT"), ADDED_ELEMENT("Information Added"),
	TRLINK_WARN("Transmission Link Warnning"), UNKOWN_PARENT_BSC("UNKOWN_PARENT_BSC"),
	UNKOWN_PARENT_RNC("UNKOWN_PARENT_RNC"), UNKOWN_PARENT_MME("UNKOWN_PARENT_MME"), BROKEN_CIRCUIT("BROKEN_CIRCUIT"),
	UNDEFINED_TYPE("Undefined Type"), WRONG_DROP_INSERT("WRONG_DROP_INSERT"),
	CONNECTEVITY_PROBLEM("CONNECTEVITY_PROBLEM"), ALLOCATEDPOOL_EXCEEDED("Allocated pool exceeded"),
	NO_PROTECTION_ABILITY("NO_PROTECTION_ABILITY"), ROUTE_WARNNING("Warnnings"), MISSING_TRLLINK("MISSING_TRLLINK"),
	MISSING_NODE("MISSING_NODE"), PROTECTION_PROBLEM("Protection Problem"), TYPE_NOT_FOUND("Type Not found"),
	TELLABS_ROUTER("Tellabs Router Not found"), IDU("idu Not found"), TRANSMISSION_LINK("Transmission link Not found"),
	ADM("Alu Not found"), UNKOWN("Unknown");

	private String msg;

	ImporterReportCategory(String catMsg) {
		this.msg = catMsg;
	}

	@Override
	public String toString() {
		return msg;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
}
