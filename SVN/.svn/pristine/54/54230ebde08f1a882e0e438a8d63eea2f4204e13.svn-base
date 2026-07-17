package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;

@Entity
@Table(name = "UCMDB_FO_CABLE_VW")
public class InvFOCable extends  InvCable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1543668282739878546L;
	
	
	@Id
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@PropertyUI(displayName = "FO Cable", order = 0)
	@Override
	@Column(name = "NAME")
	public String getName() {
		return super.getName();
	}
	
	@PropertyUI(displayName = "OSP Pathways", order = 1)
	@Column(name = "OSPPATHWAY_NAME")
	@Override
	public String getOspPathwayName() {
		return ospPathwayName;
	}
	
	@Column(name = "OSPPATHWAYID")
	public String getOspPathwayId() {
		return ospPathwayId;
	}
	@PropertyUI(displayName = "Type", order = 3)
	@Column(name = "FOCABLE_TYPE_NAME")
	@Override
	public String getTypeName() {
		return super.getTypeName();
	}

	@PropertyUI(displayName = "InnerDuct", order = 4)
	@Override
	@Column(name = "INNERDUCTINDEX")
	public Integer getInnerDuct() {
		return super.getInnerDuct();
	}
	
	@PropertyUI(displayName = "Install Date", order = 5)
	@Column(name = "INSTALLDATE")
	@Override
	public LocalDateTime getInstallDate() {
		return super.getInstallDate();
	}
	

	@PropertyUI(displayName = "Operator", order = 6)
	@Column(name = "Operator")
	@Override
	public String getOperator() {
		return super.getOperator();
	}
	
	@PropertyUI(displayName = "Work Order", order = 7)
	public String getWorkOrder() {
		return workOrder;
	}
	
	@PropertyUI(displayName = "Status", order = 8)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Override
	@Column(name = "FOCABLETYPEID")
	public String getTypeId() {
		return super.getTypeId();
	}
	
	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
	@Transient
	public FoCableType getFoCableType() {
		if(getTypeId() !=null) {
			FoCableType type = new FoCableType();
			type.setId(getTypeId());
			type.setName(getTypeName());
			return type;
		}
		return null;
	}

	public void setFoCableType(FoCableType type) {
		if (type != null) {
			setTypeId(type.getId());
			setTypeName(type.getName());
			
		}
	}
	
	@Transient
	public NetStatus getInvNetStatus() {
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}
	
	public InvFOCable toInvFOCable(FoCable entity) {
		InvFOCable invFOCable = new InvFOCable();
		invFOCable.setId(entity.getId());
		invFOCable.setInnerDuct(entity.getInnerDuctIndex());
		invFOCable.setName(entity.getName());
		invFOCable.setSubNetStatus(entity.getSubNetStatus());
		invFOCable.setNetStatus(entity.getNetStatus());
		invFOCable.setNetStatusName(entity.getNetStatus());
		invFOCable.setOperator(entity.getOperator());
		invFOCable.setVersionId(entity.getVersionId());
		invFOCable.setTypeId(entity.getType());
		invFOCable.setExternalCode(entity.getExternalCode());
		invFOCable.setNodeType(entity.getNodeType());
		invFOCable.setWorkOrder(entity.getWorkOrder());
		return invFOCable;
	}
	@Override
	@Transient
	public Set<InvOspPathway> getOspPathWays() {
		return super.getOspPathWays();
	}

	@Override
	public void setOspPathways(Set<InvOspPathway> ospPathWays) {
		super.setOspPathways(ospPathWays);
	}

	@Override
	@Transient
	public List<String> getOspPathwayIds() {
		return super.getOspPathwayIds();
	}
}
