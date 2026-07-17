package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "ISISCOMMAND")
public class IsisCommand extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String isisId;

	private String versionId;
	private String command;
	private String attribute;

	/** Default Constructor */
	public IsisCommand() {
		super();
	}

	/** Minimal Constructor */
	public IsisCommand(String id) {
		super(id);
	}

	public IsisCommand(String command, String attribute) {
		this.command = command;
		this.attribute = attribute;
	}

	@Id
	@Column(name = "IsisCommandID")
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "IsisId")
	public String getIsisId() {
		return isisId;
	}

	public void setIsisId(String isisId) {
		this.isisId = isisId;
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
		String key = "";
		if (command != null)
			key += command;
		if (attribute != null)
			key += "_" + attribute;
		return key;
	}
}
