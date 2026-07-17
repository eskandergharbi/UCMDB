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
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.HuaweiDirection;

@Entity
@Table(name = "UCMDB_QOS_CONFIGURATION_ITEM_VW")
@Where(clause = "CONFIGURATION_KIND = 'HuaweiPolicy'")
public class InvHuaweiPolicy extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6295453238055599772L;
	
	private String name;
	private String configurationKind;
	private String versionId;
	private String nodeId;
	private String huaweiClassifier;
	private String huaweiBehavior;
	private String description;
	private HuaweiDirection direction;
	private Boolean shareMode;
	private Boolean statistics;
	private Integer precendence;
   
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "Policy", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	@PropertyUI(displayName = "Classifier", order = 1)
	@Column(name = "HUAWEI_CLASSIFIER")
	public String getHuaweiClassifier() {
		return huaweiClassifier;
	}

	public void setHuaweiClassifier(String huaweiClassifier) {
		this.huaweiClassifier = huaweiClassifier;
	}

	@PropertyUI(displayName = "Behavior", order = 2)
	@Column(name = "HUAWEI_BEHAVIOR")
	public String getHuaweiBehavior() {
		return huaweiBehavior;
	}

	public void setHuaweiBehavior(String huaweiBehavior) {
		this.huaweiBehavior = huaweiBehavior;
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
	
	@Enumerated(EnumType.STRING)
	@Column(name = "HUAWEI_DIRECTION")
	public HuaweiDirection getDirection() {
		return direction;
	}

	public void setDirection(HuaweiDirection direction) {
		this.direction = direction;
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

	@Column(name = "PRECENDENCE")
	public Integer getPrecendence() {
		return precendence;
	}

	public void setPrecendence(Integer precendence) {
		this.precendence = precendence;
	}
}
