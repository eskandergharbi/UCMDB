package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlID;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "COMMAND_INSTANCE")
public class CommandInstance  extends NepObject implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = -4840964268777913151L;
	
	private String qosConfigurationItem;
	private String command;
	private String insertedBy;
	private Date insertDate;
	private String updatedBy;
	private Date updateDate;
 	private Integer startLine;
	private Integer endLine;
	private String path;

	// Constructors

	/** default constructor */
	public CommandInstance() {
	}

	/** minimal constructor */
	public CommandInstance(String id) {
		this.id = id;
	}

	/** full constructor */
	public CommandInstance(String qosConfigurationItem, String command, String insertedBy, Date insertDate, String updatedBy, Date updateDate,
	        Integer startLine, Integer endLine, String path) {
		super();
		this.qosConfigurationItem = qosConfigurationItem;
		this.command = command;
		this.insertedBy = insertedBy;
		this.insertDate = insertDate;
		this.updatedBy = updatedBy;
		this.updateDate = updateDate;
 		this.startLine = startLine;
		this.endLine = endLine;
		this.path = path;
	}

	// Property accessors
	@Id
	@Column(name = "ID", unique = true, nullable = false, length = 100)
	@XmlID
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "QOS_CONF_ITEM_ID")
	@XmlTransient
	public String getQosConfigurationItem() {
		return this.qosConfigurationItem;
	}

	public void setQosConfigurationItem(String qosConfigurationItem) {
		this.qosConfigurationItem = qosConfigurationItem;
	}

	@Column(name = "COMMAN_ID")
	@XmlIDREF
	public String getCommand() {
		return this.command;
	}

	public void setCommand(String command) {
		this.command = command;
	}

	 
	
	@Column(name="INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name="INSERTDATE")
	public Date getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(Date insertDate) {
		this.insertDate = insertDate;
	}

	@Column(name="CHANGEDBY")
	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	@Column(name="CHANGEDATE")
	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}
	
	@Column(name="START_LINE")
	public Integer getStartLine() {
		return startLine;
	}

	public void setStartLine(Integer startLine) {
		this.startLine = startLine;
	}

	@Column(name="END_LINE")
	public Integer getEndLine() {
		return endLine;
	}

	public void setEndLine(Integer endLine) {
		this.endLine = endLine;
	}

	@Column(name="PATH")
	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	
	/*@Transient
	public String getName(){
		if(command!=null && command.getDisplayName()!=null )
			return command.getDisplayName();
		return "";
	}*/
	
 
//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj) {
//			return true;
//		}
//
//		if (!(obj instanceof CommandInstance)) {
//			return false;
//		}
//
//		CommandInstance other = (CommandInstance) obj;
//		
//		if(command!= null && command.getId().equals(this.getId())) {
//			return true;
//		}
//		
//		if(command != null && qosConfigurationItem != null && command.getDescriptor() == null) {
//			return Objects.equals(command, other.command)
//					&& Objects.equals(qosConfigurationItem, other.qosConfigurationItem)
//					&& Objects.equals(getValue(), other.getValue());
//		}
//
//		boolean result = super.equals(other);
//
//		return result;
//	}
	
	public static CommandInstance instanceFrom(ResultSet rs) throws SQLException{
		CommandInstance c = new CommandInstance();
    	c.setId(rs.getString("ID"));
    	c.setQosConfigurationItem(rs.getString("QOS_CONF_ITEM_ID"));
    	Command command = new Command();
    	command.setId(rs.getString("COMMAN_ID"));
    	c.setCommand(command.getId());
    	c.setStartLine(rs.getObject("START_LINE") != null ? rs.getInt("START_LINE") : null);
		c.setEndLine(rs.getObject("END_LINE") != null ? rs.getInt("END_LINE") : null);
    	c.setPath(rs.getString("PATH"));
    	c.setInsertDate(rs.getDate("INSERTDATE"));
    	c.setInsertedBy(rs.getString("INSERTEDBY"));
    	c.setUpdateDate(rs.getDate("CHANGEDATE"));
    	c.setUpdatedBy(rs.getString("CHANGEDBY"));
    	return c;
	}
	
	public CommandInstanceDto toCommandInstance() {
		CommandInstanceDto commandInstanceDto = new CommandInstanceDto();
		commandInstanceDto.setId(getId());
		commandInstanceDto.setCommandId(getCommand());
		commandInstanceDto.setQosConfigurationItem(getQosConfigurationItem());
		
		return commandInstanceDto;
	}
}
