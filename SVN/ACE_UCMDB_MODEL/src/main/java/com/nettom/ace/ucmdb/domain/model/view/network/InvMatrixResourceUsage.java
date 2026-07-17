package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "MATRIX_RESOURCE_USAGE_VW")
public class InvMatrixResourceUsage extends InvNode{  // extends InvNode should be removed

	/**
	 * 
	 */
	private static final long serialVersionUID = 8358809379870665215L;
 	private String netStatusName;
	
	@Id
	@Column(name = "admid")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	@PropertyUI(displayName = "Name",order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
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
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		
		return super.getInsertdate();
	}
	
	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
}
