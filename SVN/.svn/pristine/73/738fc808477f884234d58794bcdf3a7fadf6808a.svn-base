package com.nettom.ace.ucmdb.domain.model.view.network;

import java.util.HashMap;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.transientinfo.TransientGNodeB;

@Entity
@Table(name = "UCMDB_GNODEB_VW")
public class InvGNodeB  extends InvNode{

	
	private static final long serialVersionUID = -4980936914908463815L;
	private final TransientGNodeB transientGNodeB = new TransientGNodeB();
	
	private String dtype;
	private String operatorId;
	
	@Id
	@Column(name = "GNODEBID")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	@PropertyUI(displayName = "Name",order = 0)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}
	@PropertyUI(displayName = "Object Id",order = 1)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@PropertyUI(displayName = "Site Name",order = 2)
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}

	@PropertyUI(displayName = "Latitude")
	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}
	 
	@PropertyUI(displayName = "Longtitude")
	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}


	@Override
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return super.getVersionId();
	}
	@Column(name = "SITEID")
	@Override
	public String getSiteId() {
 		return super.getSiteId();
	}
	@Column(name = "GNODEBTYPEID")
	@Override
	public String getTypeId() {
 		return super.getTypeId();
	}
	@Column(name = "SITE_OBJECT_ID")
	@Override
	public String getSiteObjectId() {
 		return super.getSiteObjectId();
	}
	@PropertyUI(displayName = "Type Name",order = 3)
	@Column(name = "TYPE_NAME")
	@Override
	public String getTypeName() {
 		return super.getTypeName();
	}

	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
 		return super.getNetStatusName();
	}
	@Column(name = "NET_STATUS")
	@Override
	public String getNetStatus() {
 		return super.getNetStatus();
	}
	
	@Override
	@Column(name = "MANUFACTUER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
	
	@Column(name = "DTYPE")
	public String getDtype() {
		return dtype;
	}

	public void setDtype(String dtype) {
		this.dtype = dtype;
	}

	
	@Transient
	@XmlTransient
	public HashMap<String, MME> getMmeList() {
		return transientGNodeB.getMmeList();
	}

	public void setMmeList(HashMap<String, MME> mmeList) {
		transientGNodeB.setMmeList(mmeList);
	}

	@Transient
	@XmlTransient
	public HashMap<String, SGW> getSgwList() {
		return transientGNodeB.getSgwList();
	}

	public void setSgwList(HashMap<String, SGW> sgwList) {
		transientGNodeB.setSgwList(sgwList);
	}

	@Column(name = "OPERATORID", nullable = true)
	public String getOperatorId() {
		return operatorId;
	}

	public void setOperatorId(String operatorId) {
		this.operatorId = operatorId;
	}
	
	
}
