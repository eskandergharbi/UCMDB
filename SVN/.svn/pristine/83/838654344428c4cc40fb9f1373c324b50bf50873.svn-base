package com.nettom.ace.ucmdb.domain.jasperreports;

import com.nettom.ace.ucmdb.domain.jasperreports.WorkorderConfigurationItem.ItemName;

public class GlobalWorkorderConfiguration extends WorkorderConfiguration {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public GlobalWorkorderConfiguration() {
		super();
		add(ItemName.includeSites,true); 
		add(ItemName.includeNes,true); 
		add(ItemName.includeBoards,true);  
		add(ItemName.includeTransceivers,true); 
		add(ItemName.includeLinks,true);
	}
	
	public GlobalWorkorderConfiguration copyTo(GlobalWorkorderConfiguration config) {
		super.copyTo(config);
		config.getFilters().clear();
		config.add(ItemName.includeSites,getUniqueValue(ItemName.includeSites, Boolean.class, Boolean.FALSE));
		config.add(ItemName.includeNes,getUniqueValue(ItemName.includeNes, Boolean.class, Boolean.FALSE));
		config.add(ItemName.includeBoards,getUniqueValue(ItemName.includeBoards, Boolean.class, Boolean.FALSE));
		config.add(ItemName.includeTransceivers,getUniqueValue(ItemName.includeTransceivers, Boolean.class, Boolean.FALSE));
		config.add(ItemName.includeLinks,getUniqueValue(ItemName.includeLinks, Boolean.class, Boolean.FALSE));
		config.getFilters().addAll(config.get(ItemName.customViews));
		return  config;
	}
}
