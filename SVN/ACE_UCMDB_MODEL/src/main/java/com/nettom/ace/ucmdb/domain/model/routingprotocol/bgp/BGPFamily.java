package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Lob;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

public class BGPFamily extends NepObject {

	private static final long serialVersionUID = 1L;

	private String familyCommand;

	private String dumpsScript;

	@Transient
	public String getFamilyCommand() {
		return familyCommand;
	}

	public void setFamilyCommand(String familyCommand) {
		this.familyCommand = familyCommand;
	}

	@Column(name = "DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}

}
