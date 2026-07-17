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
@Where(clause = "CONFIGURATION_KIND = 'CiscoPolicyMap'")
public class InvCiscoPolicyMap extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5151292167193674236L;
	private String commandName;
	private String value;
	private String versionId;
	private String nodeId;
	private String policyMapName;
	private String classMapName;
	
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@PropertyUI(displayName = "Policy-Map", order = 0)
	@Column(name="NAME")
	public String getPolicyMapName() {
		return policyMapName;
	}

	public void setPolicyMapName(String policyMapName) {
		this.policyMapName = policyMapName;
	}

	@PropertyUI(displayName = "Class-Map", order = 1)
	@Column(name="CLASS_MAP_NAME")
	public String getClassMapName() {
		return classMapName;
	}

	public void setClassMapName(String classMapName) {
		this.classMapName = classMapName;
	}
	
	@PropertyUI(displayName = "Command", order = 2)
	@Column(name = "COMMAND_NAME")
	public String getCommandName() {
		return commandName;
	}

	@PropertyUI(displayName = "Value", order = 3)
	@Column(name = "VALUE")
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public void setCommandName(String commandName) {
		this.commandName = commandName;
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

	@Override
	public void setId(String id) {
		// TODO Auto-generated method stub
		super.setId(id);
	}
}
