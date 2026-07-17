package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue(QosConfigurationItem.CONF_KIND_CISCO_PLOLICYCONFIGURATION)
public class CiscoPolicyConfiguration extends QosConfigurationItem {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1219955588719807482L;
	private String ciscoClassMap;
	private String ciscoPolicyMap;

	@Column(name = "CLASS_MAP_ID")
	public String getCiscoClassMap() {
		return ciscoClassMap;
	}

	public void setCiscoClassMap(String ciscoClassMap) {
		this.ciscoClassMap = ciscoClassMap;
	}

	@Column(name = "POLICY_MAP_ID")
	public String getCiscoPolicyMap() {
		return ciscoPolicyMap;
	}

	public void setCiscoPolicyMap(String ciscoPolicyMap) {
		this.ciscoPolicyMap = ciscoPolicyMap;
	}

}
