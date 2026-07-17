package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;


@Entity
@Table(name = "UCMDB_QOS_CONFIGURATION_ITEM_VW")
@Where(clause = "CONFIGURATION_KIND = 'HuaweiBehavior'")
public class InvHuaweiBehavior extends NepObject{

	
	private static final long serialVersionUID = -7243643481981114730L;
	
	private String name;
	private String configurationKind;
	private String versionId;
	private String nodeId;
	private String commandName;
	private String value;
	private String description;

   
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "Behavior", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	
	@PropertyUI(displayName = "Command", order = 1)
	@Column(name = "COMMAND_NAME")
	public String getCommandName() {
		return commandName;
	}
	
	
	@PropertyUI(displayName = "Value", order = 2)
	@Column(name = "VALUE")
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
	
	@Column(name = "CONFIGURATION_KIND")
	public String getConfigurationKind() {
		return configurationKind;
	}

	public void setConfigurationKind(String configurationKind) {
		this.configurationKind = configurationKind;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	public void setCommandName(String commandName) {
		this.commandName = commandName;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
