package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator;

@Entity
@Table(name = "UCMDB_QOS_CONFIGURATION_ITEM_VW")
@Where(clause = "CONFIGURATION_KIND = 'CiscoClassMap'")
public class InvCiscoClassMap extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6380381059891860815L;
	private String classMapName;
	private LogicalOperator logicalOperator;
	private String commandName;
	private String value;
	private String configurationKind;
	private String versionId;
	private String nodeId;
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	
	@Column(name = "NE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@PropertyUI(displayName = "Class-Map", order = 0)
	@Column(name="NAME")
	public String getClassMapName() {
		return classMapName;
	}

	public void setClassMapName(String classMapName) {
		this.classMapName = classMapName;
	}
	
	@PropertyUI(displayName = "Operator", order = 1)
	@Enumerated(EnumType.STRING)
	@Column(name = "LOGICAL_OPERATOR")
	public LogicalOperator getLogicalOperator() {
		return logicalOperator;
	}

	public void setLogicalOperator(LogicalOperator logicalOperator) {
		this.logicalOperator = logicalOperator;
	}
	
	@PropertyUI(displayName = "Command", order = 2)
	@Column(name = "COMMAND_NAME")
	public String getCommandName() {
		return commandName;
	}
	public void setCommandName(String commandName) {
		this.commandName = commandName;
	}
	
	@PropertyUI(displayName = "Value", order = 3)
	@Column(name = "VALUE")
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
	
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}


	@Column(name = "CONFIGURATION_KIND")
	public String getConfigurationKind() {
		return configurationKind;
	}

	public void setConfigurationKind(String configurationKind) {
		this.configurationKind = configurationKind;
	}
}
