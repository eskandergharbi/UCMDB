package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "SRANCONTROLLER_VW")
public class InvSRanController extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2087100655455721746L;
	private InvBsc role2GController;
	
	private InvRnc role3GController;
 
	@Id
	@Column(name = "SRANID")
	@Override
	public String getId() {
		return id;
	}
	
	@PropertyUI(displayName = "SRanController ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return objectId;
	}

	@PropertyUI(displayName = "Sran Controller Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return super.getSiteId();
	}
	
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return siteId;
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@PropertyUI(displayName = "Sran Controller Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@Override
	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}

	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Override
	@Column(name = "SRANTYPEID", length = 100)
	public String getTypeId() {
		return super.getTypeId();
	}
	
	@Override
	@Column(name = "MANUFACTUER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
	@Transient
	public InvBsc getParentNode() {
		InvBsc parentNode = new InvBsc();
		parentNode.setId(getParentNodeId());
		parentNode.setObjectId(getParentNodeObjectId());
		return parentNode;
	}

	public void setParentNode(InvBsc invNode) {
		if(invNode!=null) {
			setParentNodeId(invNode.getId());
			setParentNodeObjectId(invNode.getObjectId());
		}
	}

	@Transient
	public InvBsc getRole2GController() {
		return role2GController;
	}

	public void setRole2GController(InvBsc role2gController) {
		role2GController = role2gController;
	}

	@Transient
	public InvRnc getRole3GController() {
		return role3GController;
	}

	public void setRole3GController(InvRnc role3gController) {
		role3GController = role3gController;
	}
	
	public InvSRanController toInvSRanController(SRanController entity) {
		InvSRanController invSRanController = new InvSRanController();
		invSRanController.setName(entity.getName());
		invSRanController.setVersionId(entity.getVersionId());
		invSRanController.setNetStatus(entity.getNetStatus());
		invSRanController.setObjectId(entity.getObjectId());
		invSRanController.setTypeId(entity.getType());
		invSRanController.setProvisionedDate(entity.getProvisionedDate());
		invSRanController.setNetStatus(entity.getNetStatus());
		invSRanController.setSiteId(entity.getSiteid());
		return invSRanController;
	}
}
