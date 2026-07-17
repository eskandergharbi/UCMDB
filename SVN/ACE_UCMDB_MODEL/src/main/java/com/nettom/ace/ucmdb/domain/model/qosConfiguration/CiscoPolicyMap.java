package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue(QosConfigurationItem.CONF_KIND_CISCO_PlOLICYMAP)
public class CiscoPolicyMap extends QosConfigurationItem {

	private static final long serialVersionUID = 45703292789772507L;
	private String classMap;
	
	@Column(name = "CLASS_MAP_ID")
	public String getClassMap() {
		return classMap;
	}

	public void setClassMap(String classMap) {
		this.classMap = classMap;
	}
}
