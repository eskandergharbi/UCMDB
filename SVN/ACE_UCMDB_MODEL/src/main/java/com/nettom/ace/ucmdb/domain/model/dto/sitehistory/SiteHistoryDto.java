package com.nettom.ace.ucmdb.domain.model.dto.sitehistory;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class SiteHistoryDto {
	public static final String ATTR_SITE_NAME = "name";
	public static final String ATTR_LONGITUDE = "longitude";
	public static final String ATTR_LATITUDE = "latitude";
	public static final String ATTR_ADDRESS = "address";
	public static final String ATTR_ON_AIR_DATE = "onAirDate";
	public static final String ATTR_IS_HUB_SITE = "hubSite";
	public static final String ATTR_SITE_PRIORITY = "sitePriority";
	public static final String ATTR_MANAGED_BY = "managedBy";
	public static final String ATTR_SITE_CATEGORY = "siteCategory";
	public static final String ATTR_INSERT_DATE = "insertDate";
	public static final String ATTR_ZONE = "zoneId";
	public static final String ATTR_PARENT_HUB_ID = "parentHubSiteID";
	public static final String ATTR_STATUS_NAME = "netStatus";
	public static final String ATTR_SUB_STATUS_NAME = "subNetStatus";
	public static final String ATTR_PROVISIONED_DATE = "provisionedDate";
	public static final String ATTR_ACTIVE_INACTIVE_STATUS = "@Active_InActive_Status";
	public static final String ATTR_DESCRIPTION = "@Description";
	private Date changeTime;
	private String username;
	private String objectID;
	private final Map<String, String> attributes;
//	private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

	public SiteHistoryDto() {
		super();
		attributes = new HashMap<String, String>();
	}

	public SiteHistoryDto(Date changeTime, String username, String objectID) {
		this();
		this.changeTime = changeTime;
		this.username = username;
		this.objectID = objectID;
		
	}

	public Date getChangeTime() {
		return changeTime;
	}

	public void setChangeTime(Date changeTime) {
		this.changeTime = changeTime;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getObjectID() {
		return objectID;
	}

	public void setObjectID(String objectID) {
		this.objectID = objectID;
	}
	
	public Map<String, String> getAttributes() {
        return attributes;
    }

	public String getSiteName() {
        return attributes.get(ATTR_SITE_NAME);
    }

    public void setSiteName(String siteName) {
        attributes.put(ATTR_SITE_NAME, siteName);
    }

    public String getLongitude() {
        return attributes.get(ATTR_LONGITUDE);
    }

    public void setLongitude(String longitude) {
        attributes.put(ATTR_LONGITUDE, longitude);
    }

    public String getLatitude() {
        return attributes.get(ATTR_LATITUDE);
    }

    public void setLatitude(String latitude) {
        attributes.put(ATTR_LATITUDE, latitude);
    }

    public String getAddress() {
        return attributes.get(ATTR_ADDRESS);
    }

    public void setAddress(String address) {
        attributes.put(ATTR_ADDRESS, address);
    }

    public String getOnAirDate() {
//    	String value = attributes.get(ATTR_ON_AIR_DATE);
//        if (value == null) return null;
//        
//        try {
//			return DATE_FORMAT.parse(value);
//		} catch (ParseException e) {
//			return null;
//		}
    	return attributes.get(ATTR_ON_AIR_DATE);
    }

    public void setOnAirDate(String onAirDate) {
        attributes.put(ATTR_ON_AIR_DATE, onAirDate);
    }

    public String getIsHubSite() {
        return attributes.get(ATTR_IS_HUB_SITE);
    }

    public void setIsHubSite(String isHubSite) {
        attributes.put(ATTR_IS_HUB_SITE, isHubSite);
    }

    public String getSitePriority() {
        return attributes.get(ATTR_SITE_PRIORITY);
    }

    public void setSitePriority(String sitePriority) {
        attributes.put(ATTR_SITE_PRIORITY, sitePriority);
    }

    public String getManagedBy() {
        return attributes.get(ATTR_MANAGED_BY);
    }

    public void setManagedBy(String managedBy) {
        attributes.put(ATTR_MANAGED_BY, managedBy);
    }

    public String getSiteCategory() {
        return attributes.get(ATTR_SITE_CATEGORY);
    }

    public void setSiteCategory(String siteCategory) {
        attributes.put(ATTR_SITE_CATEGORY, siteCategory);
    }

    public String getInsertDate() {
//    	String value = attributes.get(ATTR_INSERT_DATE);
//        if (value == null) return null;
//        
//        try {
//			return DATE_FORMAT.parse(value);
//		} catch (ParseException e) {
//			return null;
//		}
    	return attributes.get(ATTR_INSERT_DATE);
    }

    public void setInsertDate(String insertDate) {
        attributes.put(ATTR_INSERT_DATE, insertDate);
    }

    public String getZone() {
        return attributes.get(ATTR_ZONE);
    }

    public void setZone(String zone) {
        attributes.put(ATTR_ZONE, zone);
    }

    public String getParentHubSiteID() {
        return attributes.get(ATTR_PARENT_HUB_ID);
    }

    public void setParentHubSiteID(String parentHubSiteID) {
        attributes.put(ATTR_PARENT_HUB_ID, parentHubSiteID);
    }

    public String getStatusName() {
        return attributes.get(ATTR_STATUS_NAME);
    }

    public void setStatusName(String statusName) {
        attributes.put(ATTR_STATUS_NAME, statusName);
    }

    public String getSubStatusName() {
        return attributes.get(ATTR_SUB_STATUS_NAME);
    }

    public void setSubStatusName(String subStatusName) {
        attributes.put(ATTR_SUB_STATUS_NAME, subStatusName);
    }

    public String getProvisionedDate() {
        return attributes.get(ATTR_PROVISIONED_DATE);
    }

    public void setProvisionedDate(String provisionedDate) {
        attributes.put(ATTR_PROVISIONED_DATE, provisionedDate);
    }
    
    public void setActiveInactiveStatus(String activeInactiveStatus) {
    	attributes.put(ATTR_ACTIVE_INACTIVE_STATUS, activeInactiveStatus);
    }
    
    public String getActiveInactiveStatus() {
    	return attributes.get(ATTR_ACTIVE_INACTIVE_STATUS);
    }

    public String getDescription() {
        return attributes.get(ATTR_DESCRIPTION);
    }

    public void setDescription(String description) {
        attributes.put(ATTR_DESCRIPTION, description);
    }
}
