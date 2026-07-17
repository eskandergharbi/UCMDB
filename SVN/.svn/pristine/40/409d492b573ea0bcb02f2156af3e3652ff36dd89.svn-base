package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.catalog.RepeaterType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "UCMDB_REPEATER_VW")
public class InvRepeater extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5787964860045916775L;
	
	private String vswr;
	private String elementNodeId;

	
	@Id
	@Column(name = "REPEATERID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Column(name = "REPEATERTYPEID")
	@Override
	public String getTypeId() {
		return super.getTypeId();
	}
	
	@PropertyUI(displayName = "Name", order = 0)
	@Column(name = "REPEATERNAME")	
	@Override
	public String getName() {
		return super.getName();
	}
	
	@PropertyUI(displayName = "Object ID", order = 1)
	@Column(name = "OBJECTID")	
	@Override
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "Repeater ID", order = 2)
	@Column(name = "ELEMENTNODEID")
	public String getElementNodeId() {
		return elementNodeId;
	}
	
	@PropertyUI(displayName = "Site ID", order = 3)
	@Column(name = "SITE_OBJECTID")
	@Override
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	
	@PropertyUI(displayName = "Site Name", order = 4)
	@Column(name = "SITE_NAME")
	@Override
	public String getSiteName() {
		return super.getSiteName();
	}
	
	@PropertyUI(displayName = "Type", order = 5)
	@Column(name = "TYPE_NAME")
	@Override
	public String getTypeName() {
		return super.getTypeName();
	}

	
	@PropertyUI(displayName = "Net Status", order = 6)
	@Column(name = "NET_STATUS")
	@Override
	public String getNetStatus() {
		return super.getNetStatus();
	}
	
	@PropertyUI(displayName = "Sub Net Status", order = 7)
	@Column(name = "SUBNETSTATUS")
	@Override
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}
	
	@PropertyUI(displayName = "Change Date", order = 8)
	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return changedate;
	}
	
	@PropertyUI(displayName = "Insert Date", order = 9)
	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		return insertdate;
	}
	
	@PropertyUI(displayName = "Provisioned Date", order = 10)
	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	
	@PropertyUI(displayName = "Insert By", order = 11)
	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	
	@Override
	@Column(name = "SITEID")
	public String getSiteId() {
		return super.getSiteId();
	}
	
	@Override
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return super.getVersionId();
	}
	
	@PropertyUI(displayName = "Changed By", order = 12)
	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}
	
	@PropertyUI(displayName = "External Code", order = 13)
	@Column(name = "EXTERNAL_CODE")
	@Override
	public String getExternalCode() {
		return super.getExternalCode();
	}
	
	@PropertyUI(displayName = "Vswr", order = 14)
	@Column(name = "VSWR")
	public String getVswr() {
		return vswr;
	}

	public void setVswr(String vswr) {
		this.vswr = vswr;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	
	@Transient
	public RepeaterType getRepeaterType() {
		RepeaterType type=new RepeaterType();
		type.setName(getTypeName());
		type.setId(getTypeId());
		return type;
	}
	
	public void setRepeaterType(RepeaterType repeaterType) {
		if(repeaterType != null) {
			setTypeName(repeaterType.getName());
			setTypeId(repeaterType.getId());
		}
		
	}
}
