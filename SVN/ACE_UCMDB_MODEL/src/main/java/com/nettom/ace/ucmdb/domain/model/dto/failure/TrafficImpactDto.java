package com.nettom.ace.ucmdb.domain.model.dto.failure;

public class TrafficImpactDto extends NodeImpactDto {
	private String failureCategory;
	// usually its name 
	private String element; 
	// formatted id
	private String traffic;
	private String failureLevel;
	// this is usually filled by get vlan in the impact analysis utils
	private String comments;
	
	public TrafficImpactDto() {
	}
	
	public TrafficImpactDto(String failureCategory, String element, String traffic, String failureLevel,
			String comments) {
		super();
		this.failureCategory = failureCategory;
		this.element = element;
		this.traffic = traffic;
		this.failureLevel = failureLevel;
		this.comments = comments;
	}

	public String getFailureCategory() {
		return failureCategory;
	}

	public void setFailureCategory(String failureCategory) {
		this.failureCategory = failureCategory;
	}

	public String getElement() {
		return element;
	}

	public void setElement(String element) {
		this.element = element;
	}

	public String getTraffic() {
		return traffic;
	}

	public void setTraffic(String traffic) {
		this.traffic = traffic;
	}

	public String getFailureLevel() {
		return failureLevel;
	}

	public void setFailureLevel(String failureLevel) {
		this.failureLevel = failureLevel;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	} 
	
}
