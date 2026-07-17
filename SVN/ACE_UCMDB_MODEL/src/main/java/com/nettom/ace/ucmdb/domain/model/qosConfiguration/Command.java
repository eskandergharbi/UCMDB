package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.OsType;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.Protocol;

@Entity
@Table(name = "COMMAND")
@XmlRootElement
public class Command extends NepObject implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = 7170255859187112719L;

	private String displayName;
	private Protocol protocol;
	private String category;
	private OsType osType;
	private String insertedBy;
	private Date insertDate;
	private String updatedBy;
	private Date updateDate;
	private String descriptor;

	public enum CommandImportAction {
		Override, Append
	};

	private CommandImportAction importAction;
	// Constructors

	/** default constructor */
	public Command() {
	}

	public Command(String displayName) {
		this.displayName = displayName;
	}

	/** full constructor */
	public Command(String id, String displayName, Protocol protocol) {
		this.id = id;
		this.displayName = displayName;
		this.protocol = protocol;
	}

	// Property accessors
	@Id
	@Column(name = "ID", unique = true, nullable = false, length = 100)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "DISPLAY_NAME", length = 100)
	public String getDisplayName() {
		return this.displayName;
	}

	@Transient
	public String getShortName() {
		if (displayName != null && !displayName.isEmpty())
			return displayName.toLowerCase().trim().replaceAll(" ", "");
		return "";
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "PROTOCOL", length = 100)
	public Protocol getProtocol() {
		return this.protocol;
	}

	public void setProtocol(Protocol protocol) {
		this.protocol = protocol;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "OSTYPE", length = 100)
	public OsType getOsType() {
		return osType;
	}

	public void setOsType(OsType osType) {
		this.osType = osType;
	}

	@Column(name = "INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name = "INSERTDATE")
	public Date getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(Date insertDate) {
		this.insertDate = insertDate;
	}

	@Column(name = "CHANGEDBY")
	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	@Column(name = "CHANGEDATE")
	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	@Column(name = "DESCRIPTOR")
	@Lob
	public String getDescriptor() {
		return descriptor;
	}

	public void setDescriptor(String descriptor) {
		this.descriptor = descriptor;
	}

	@Column(name = "CATEGORY")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Transient
	@XmlTransient
	public CommandImportAction getImportAction() {
		return importAction;
	}

	public void setImportAction(CommandImportAction importAction) {
		this.importAction = importAction;
	}

	public String toString() {
		if (displayName != null)
			return displayName;
		return "";
	}
	@Transient
	public Command getCommandCategory() {
		Command command=new Command();
		command.setDisplayName(getCategory());
		command.setId(getId());
		return command ;
	}
	
	@Transient
	public void setCommandCategory(Command command) {
		command.setId(getId());
		command.setDisplayName(getDisplayName());
		command.setCommandCategory(getCommandCategory());
	}
	

}