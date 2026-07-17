package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;

public class NamingRulesParmaters implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -5322233075740376263L;
	private String siteId;
	private String siteName;
	private String elementId;
	private String nodeTypeName;
	private String parentName;
	private String parentId;
	private String parentNeName;
	private String parentNeId;
	private String zoneId;
	private String zoneName;
	private String regionName;
	private String region_abbr;
	private PossibleNodeType possibleNodeType;
	private String categoryTypeName;
	private Map<Integer, NpsArea> regionsByLevel;
	private String exchange;

	public NamingRulesParmaters(PossibleNodeType possibleNodeType) {
		this.possibleNodeType = possibleNodeType;
	}

	public NamingRulesParmaters(String siteId, String elementId, String parentId, PossibleNodeType possibleNodeType,
			String nodeTypeName) {
		this.siteId = siteId;
		this.elementId = elementId;
		this.parentId = parentId;
		this.possibleNodeType = possibleNodeType;
		this.nodeTypeName = nodeTypeName;
	}

	public void fillSiteValues(Site siteBean) {
		siteId = siteBean.getObjectId();
		siteName = siteBean.getName();
		zoneId = siteBean.getZoneId();
		zoneName = siteBean.getZone();
	}

	public void fillValuesFromSite(String regionName, String regionAbbr) {

		this.regionName = regionName;
		this.region_abbr = regionAbbr;

	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getElementId() {
		return elementId;
	}

	public void setElementId(String elementId) {
		this.elementId = elementId;
	}

	public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getParentNeName() {
		return parentNeName;
	}

	public void setParentNeName(String parentNeName) {
		this.parentNeName = parentNeName;
	}

	public String getParentNeId() {
		return parentNeId;
	}

	public void setParentNeId(String parentNeId) {
		this.parentNeId = parentNeId;
	}

	public PossibleNodeType getPossibleNodeType() {
		return possibleNodeType;
	}

	public String getNodeTypeName() {
		return nodeTypeName;
	}

	public void setNodeTypeName(String nodeTypeName) {
		this.nodeTypeName = nodeTypeName;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	public Map<Integer, NpsArea> getRegionsByLevel() {
		return regionsByLevel;
	}

	public void setRegionsByLevel(Map<Integer, NpsArea> regionsByLevel) {
		this.regionsByLevel = regionsByLevel;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String region) {
		this.regionName = region;
	}

	public String getCategoryTypeName() {
		return categoryTypeName;
	}

	public void setCategoryTypeName(String categoryTypeName) {
		this.categoryTypeName = categoryTypeName;
	}

	public String getRegion_abbr() {
		return region_abbr;
	}

	public void setRegion_abbr(String region_abbr) {
		this.region_abbr = region_abbr;
	}

	public boolean isSite() {
		return possibleNodeType == PossibleNodeType.Site;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

}