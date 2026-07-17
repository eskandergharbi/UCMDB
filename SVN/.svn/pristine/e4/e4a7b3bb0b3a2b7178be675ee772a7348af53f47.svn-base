package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.HuaweiDirection;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.Layer;

@Entity
@DiscriminatorValue("HuaweiInterfacePolicy")
public class HuaweiInterfacePolicy extends QosConfigurationItem {

	private static final long serialVersionUID = 45703292789772507L;

	private HuaweiDirection direction;
	private Boolean range;
	private Integer fromVlanIndex;
	private Integer toVlanIndex;
	private String huaweiPolicy;
	private Boolean shareMode;
	private Boolean statistics;
	private Layer layer;

	@Enumerated(EnumType.STRING)
	@Column(name = "HUAWEI_DIRECTION")
	public HuaweiDirection getDirection() {
		return direction;
	}

	public void setDirection(HuaweiDirection direction) {
		this.direction = direction;
	}

	@Column(name = "RANGE")
	public Boolean getRange() {
		return range;
	}

	public void setRange(Boolean range) {
		this.range = range;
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

	@Column(name = "BEHAVIOR_ID")
	public String getHuaweiPolicy() {
		return huaweiPolicy;
	}

	public void setHuaweiPolicy(String huaweiPolicy) {
		this.huaweiPolicy = huaweiPolicy;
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

	@Enumerated(EnumType.STRING)
	@Column(name = "LAYER")
	public Layer getLayer() {
		return layer;
	}

	public void setLayer(Layer layer) {
		this.layer = layer;
	}

	@Transient
	public String getGeneratedName() {
		if (getHuaweiPolicy() != null && getDirection() != null)
			return getHuaweiPolicy() + QosConfigurationEnums.SPLIT_SEPERATOR + getInterfaceId()
					+ QosConfigurationEnums.SPLIT_SEPERATOR + getDirection();
		return "";
	}

}
