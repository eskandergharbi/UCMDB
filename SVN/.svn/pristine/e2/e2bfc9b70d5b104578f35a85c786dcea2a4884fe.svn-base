package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.CiscoDirection;

@Entity
@DiscriminatorValue(QosConfigurationItem.CONF_KIND_CISCO_INTERFACEPOLICYMAP)
public class CiscoInterfacePolicyMap extends QosConfigurationItem {

	private static final long serialVersionUID = 45703292789772507L;

	private CiscoDirection direction;
	private String ciscoPolicyMap;

	@Enumerated(EnumType.STRING)
	@Column(name = "CISCO_DIRECTION")
	public CiscoDirection getDirection() {
		return direction;
	}

	public void setDirection(CiscoDirection direction) {
		this.direction = direction;
	}

	@Column(name = "POLICY_MAP_ID")
	public String getCiscoPolicyMap() {
		return ciscoPolicyMap;
	}

	public void setCiscoPolicyMap(String ciscoPolicyMap) {
		this.ciscoPolicyMap = ciscoPolicyMap;
	}

}
