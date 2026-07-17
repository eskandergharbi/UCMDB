package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator;

@Entity
@Table(name = "UCMDB_QOS_CONFIGURATION_ITEM_VW")
public class InvQosConfiguration extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
	private String configurationKind;
	private String versionId;
	private String nodeId;
	private String description;
	private String interfaceId;
	private String nepType;
	private LogicalOperator logicalOperator;
	private String classifierId;
	private String behaviorId;
	private String classMapId;
	private String policyMapId;
	private String insertedBy;
	private LocalDateTime insertDate;
	private String changedBy;
	private LocalDateTime changeDate;
	private String ciscoDirection;
	private String huaweiDirection;
	private Boolean shareMode;
	private Boolean statistics;
	private Boolean range;
	private Integer precendence;
	private Integer fromVlanIndex;
	private Integer toVlanIndex;
	private String layer;
	private String dumpsScript;
	private String commandLine;
	private String commandName;
	private String value;
	private String huaweiClassifier;
	private String huaweiBehavior;
	private String policyMapName;
	private String classMapName;
	

	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "LOGICAL_OPERATOR")
	public LogicalOperator getLogicalOperator() {
		return logicalOperator;
	}

	public void setLogicalOperator(LogicalOperator logicalOperator) {
		this.logicalOperator = logicalOperator;
	}
	@Column(name = "COMMAND_NAME")
	public String getCommandName() {
		return commandName;
	}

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

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "INTERFACE_ID")
	public String getInterfaceId() {
		return interfaceId;
	}

	public void setInterfaceId(String interfaceId) {
		this.interfaceId = interfaceId;
	}

	@Column(name = "NEP_TYPE")
	public String getNepType() {
		return nepType;
	}

	public void setNepType(String nepType) {
		this.nepType = nepType;
	}

	@Column(name = "CLASSIFIER_ID")
	public String getClassifierId() {
		return classifierId;
	}

	public void setClassifierId(String classifierId) {
		this.classifierId = classifierId;
	}

	@Column(name = "BEHAVIOR_ID")
	public String getBehaviorId() {
		return behaviorId;
	}

	public void setBehaviorId(String behaviorId) {
		this.behaviorId = behaviorId;
	}

	@Column(name = "CLASS_MAP_ID")
	public String getClassMapId() {
		return classMapId;
	}

	public void setClassMapId(String classMapId) {
		this.classMapId = classMapId;
	}

	@Column(name = "POLICY_MAP_ID")
	public String getPolicyMapId() {
		return policyMapId;
	}

	public void setPolicyMapId(String policyMapId) {
		this.policyMapId = policyMapId;
	}

	@Column(name = "INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(LocalDateTime insertDate) {
		this.insertDate = insertDate;
	}

	@Column(name = "CHANGEDBY")
	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}

	@Column(name = "CISCO_DIRECTION")
	public String getCiscoDirection() {
		return ciscoDirection;
	}

	public void setCiscoDirection(String ciscoDirection) {
		this.ciscoDirection = ciscoDirection;
	}

	@Column(name = "HUAWEI_DIRECTION")
	public String getHuaweiDirection() {
		return huaweiDirection;
	}

	public void setHuaweiDirection(String huaweiDirection) {
		this.huaweiDirection = huaweiDirection;
	}

	@Column(name = "SHARE_MODE")
	public Boolean getShareMode() {
		return shareMode;
	}

	public void setShareMode(Boolean shareMode) {
		this.shareMode = shareMode;
	}

	@Column(name = "STATISTICS")
	public Boolean getStatistics() {
		return statistics;
	}

	public void setStatistics(Boolean statistics) {
		this.statistics = statistics;
	}

	@Column(name = "RANGE")
	public Boolean getRange() {
		return range;
	}

	public void setRange(Boolean range) {
		this.range = range;
	}

	@Column(name = "PRECENDENCE")
	public Integer getPrecendence() {
		return precendence;
	}

	public void setPrecendence(Integer precendence) {
		this.precendence = precendence;
	}

	@Column(name = "FROM_VLAN_INDEX")
	public Integer getFromVlanIndex() {
		return fromVlanIndex;
	}

	public void setFromVlanIndex(Integer fromVlanIndex) {
		this.fromVlanIndex = fromVlanIndex;
	}

	@Column(name = "TO_VLAN_INDEX")
	public Integer getToVlanIndex() {
		return toVlanIndex;
	}

	public void setToVlanIndex(Integer toVlanIndex) {
		this.toVlanIndex = toVlanIndex;
	}

	@Column(name = "LAYER")
	public String getLayer() {
		return layer;
	}

	public void setLayer(String layer) {
		this.layer = layer;
	}

	@Column(name = "DUMPS_SCRIPT")
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}

	@Column(name = "COMMAND_LINE")
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}

	@Column(name="HUAWEI_CLASSIFIER")
	public String getHuaweiClassifier() {
		return huaweiClassifier;
	}

	public void setHuaweiClassifier(String huaweiClassifier) {
		this.huaweiClassifier = huaweiClassifier;
	}

	@Column(name="HUAWEI_BEHAVIOR")
	public String getHuaweiBehavior() {
		return huaweiBehavior;
	}

	public void setHuaweiBehavior(String huaweiBehavior) {
		this.huaweiBehavior = huaweiBehavior;
	}

	@Column(name="POLICY_MAP_NAME")
	public String getPolicyMapName() {
		return policyMapName;
	}

	public void setPolicyMapName(String policyMapName) {
		this.policyMapName = policyMapName;
	}

	@Column(name="CLASS_MAP_NAME")
	public String getClassMapName() {
		return classMapName;
	}

	public void setClassMapName(String classMapName) {
		this.classMapName = classMapName;
	}
	
	
}
