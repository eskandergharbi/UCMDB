package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "OSPFCOMMAND")
public class OspfCommand extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String ospfId;
	private String versionId;
	private String command;
	private String attribute;

	/** Default Constructor */
	public OspfCommand() {
		super();
	}

	/** Minimal Constructor */
	public OspfCommand(String id) {
		super(id);
	}

	@Id
	@Column(name = "OspfCommandID")
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "OspfId")
	public String getOspfId() {
		return ospfId;
	}

	public void setOspfId(String ospfId) {
		this.ospfId = ospfId;
	}

	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Command")
	public String getCommand() {
		return command;
	}

	public void setCommand(String command) {
		this.command = command;
	}

	@Column(name = "Attribute")
	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	@Transient
	public String getKey() {
		return command + "_" + attribute;
	}
}
