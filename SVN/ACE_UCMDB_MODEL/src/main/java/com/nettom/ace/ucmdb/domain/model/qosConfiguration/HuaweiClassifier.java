package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator;

@Entity
@DiscriminatorValue(QosConfigurationItem.CONF_KIND_HUAWEI_CLASSIFIER)
public class HuaweiClassifier extends QosConfigurationItem {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6436254400866702066L;
	private LogicalOperator logicalOperator;

	@Enumerated(EnumType.STRING)
	@Column(name = "LOGICAL_OPERATOR")
	public LogicalOperator getLogicalOperator() {
		return logicalOperator;
	}

	public void setLogicalOperator(LogicalOperator logicalOperator) {
		this.logicalOperator = logicalOperator;
	}

	@Transient
	public String getOperator() {
		return getLogicalOperator() == null ? "" : getLogicalOperator().toString();
	}

}
