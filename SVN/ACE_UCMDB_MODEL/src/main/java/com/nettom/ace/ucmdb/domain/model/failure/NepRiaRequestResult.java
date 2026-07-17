package com.nettom.ace.ucmdb.domain.model.failure;

import java.io.Serializable;
import java.util.Date;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;


public class NepRiaRequestResult implements Serializable{
	private static final long serialVersionUID = 7288899705713771842L;
	                             
	  private String requestId ;
	  private Date requestDate ;
	  private String neType ;
	  private String neModel;
	  private String neName ;
	  private String siteName;
	  private String status;
	  private String resourceName;
	  private String resourceType;
	  private String neId;
	  
	  public NepRiaRequestResult(){
		  
	  }

	public NepRiaRequestResult(String requestId, Date requestDate, String neType, String neModel, String neName,
			String siteName, String status, String resourceName, String resourceType, String neId) {
		this.requestId = requestId;
		this.requestDate = requestDate;
		this.neType = neType;
		this.neModel = neModel;
		this.neName = neName;
		this.siteName = siteName;
		this.status = status;
		this.resourceName = resourceName;
		this.resourceType = resourceType;
		this.neId = neId;
	}


	public String getRequestId() {
		return requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public Date getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}
	public String getNeType() {
		return neType;
	}
	public void setNeType(String neType) {
		this.neType = neType;
	}
	public String getNeModel() {
		return neModel;
	}
	public void setNeModel(String neModel) {
		this.neModel = neModel;
	}
	public String getNeName() {
		return neName;
	}
	public void setNeName(String neName) {
		this.neName = neName;
	}
	public String getSiteName() {
		return siteName;
	}
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getResourceName() {
		return resourceName;
	}
	public void setResourceName(String resourceName) {
		this.resourceName = resourceName;
	}
	public String getResourceType() {
		return resourceType;
	}
	public void setResourceType(String resourceType) {
		this.resourceType = resourceType;
	}

	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	public static NepRiaRequestResult newInstance(InvNetworkElement ne) {
		if(ne == null)
			return null;
		String catalogType = ne.getTypeCategory();
		String neType = ne.getTypeName();
		String site = ne.getSiteName();
		return new NepRiaRequestResult(null, null, neType, catalogType, ne.getNodeName(), site, null, null, null, ne.getId());
	}
}

