package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue(QosConfigurationItem.CONF_NE_CONFIG)
public class NEConfigurationItem extends QosConfigurationItem {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** default constructor */
	public NEConfigurationItem() {

	}

	/** minimal constructor */
	public NEConfigurationItem(String id) {
		super(id);
	}

	/** full constructor */
	public NEConfigurationItem(String id, String name, String description, String interfaceId, String neId,
			String nepType, String versionId) {
		super(id, name, description, interfaceId, neId, nepType, versionId);
	}

	public static Map<String, List<NEConfigurationItem>> getNEConfigurationItemsByNodeId(String versionId,
			Collection<NEConfigurationItem> neConfigurationItems) {
		if (versionId == null || neConfigurationItems == null)
			return null;
		return neConfigurationItems.stream().filter(item -> item.getVersionId().equals(versionId))
				.collect(Collectors.groupingBy(NEConfigurationItem::getNeId));
	}

}
