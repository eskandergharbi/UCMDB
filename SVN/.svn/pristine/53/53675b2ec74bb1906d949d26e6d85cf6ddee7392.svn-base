package com.nettom.ace.ucmdb.domain.jasperreports;

import com.nettom.ace.ucmdb.domain.jasperreports.WorkorderConfigurationItem.ItemName;

public class SiteWorkorderConfiguration extends ElementWorkorderConfiguration {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public SiteWorkorderConfiguration() {
		
	}
	public SiteWorkorderConfiguration(String nodeId,String siteName, String nodeType) {
		super(false, nodeId,siteName, nodeType);
	}
	
	public SiteWorkorderConfiguration copyTo(SiteWorkorderConfiguration configuration)
	{
		configuration.getFilters().clear();
		configuration.getFilters().addAll(get(ItemName.categories));
		configuration.getFilters().addAll(get(ItemName.passiveElements));
		return configuration;
	}

}
