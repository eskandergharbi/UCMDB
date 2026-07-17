package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.HuaweiDirection;

@Entity
@DiscriminatorValue("HuaweiPolicy")
public class HuaweiPolicy extends QosConfigurationItem {

	private static final long serialVersionUID = -8558717910054902393L;
	private String huaweiBehavior;
	private String huaweiClassifier;

	private HuaweiDirection direction;
	private Boolean shareMode;
	private Boolean statistics;
	private Integer precendence;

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

	@Column(name = "BEHAVIOR_ID")
	public String getHuaweiBehavior() {
		return huaweiBehavior;
	}

	public void setHuaweiBehavior(String huaweiBehavior) {
		this.huaweiBehavior = huaweiBehavior;
	}

	@Column(name = "CLASSIFIER_ID")
	public String getHuaweiClassifier() {
		return huaweiClassifier;
	}

	public void setHuaweiClassifier(String huaweiClassifier) {
		this.huaweiClassifier = huaweiClassifier;
	}

}
