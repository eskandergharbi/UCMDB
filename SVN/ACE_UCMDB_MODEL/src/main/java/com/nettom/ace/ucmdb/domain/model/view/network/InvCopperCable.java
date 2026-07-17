package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;

@Entity
@Table(name = "UCMDB_COPPER_CABLE_VW")
public class InvCopperCable extends InvCable {

	private static final long serialVersionUID = -7631396794272636248L;

	@Id
	@Override
	public String getId() {
		return super.getId();
	}

	@Override
	@PropertyUI(displayName = "Copper Cable", order = 0)
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "OSP Pathways", order = 1)
	@Column(name = "NAME_OSPPATHWAY")
	@Override
	public String getOspPathwayName() {
		return super.getOspPathwayName();
	}

	@Override
	@Column(name = "OSPPATHWAYID")
	public String getOspPathwayId() {
		return super.getOspPathwayId();
	}

	@PropertyUI(displayName = "InnerDuct", order = 2)
	@Override
	@Column(name = "INNERDUCTINDEX")
	public Integer getInnerDuct() {
		return super.getInnerDuct();
	}

	@PropertyUI(displayName = "Copper Cable Type", order = 3)
	@Column(name = "COPPERCABLE_TYPE")
	@Override
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@Column(name = "INSTALLDATE")
	public LocalDateTime getInstallDate() {
		return super.getInstallDate();
	}

	@Override
	@PropertyUI(displayName = "Operator", order = 4)
	@Column(name = "OPERATOR")
	public String getOperator() {
		return super.getOperator();
	}

	@PropertyUI(displayName = "Work Order", order = 5)
	@Override
	public String getWorkOrder() {
		return super.getWorkOrder();
	}

	@Override
	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Column(name = "VERSIONID")
	@Override
	public String getVersionId() {
		return super.getVersionId();
	}

	@Override
	public void setVersionId(String versionId) {
		super.setVersionId(versionId);
	}

	@Column(name = "COPPERCABLETYPEID")
	@Override
	public String getTypeId() {
		return super.getTypeId();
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

	@Transient
	public CopperCableType getCopperCableType() {
		if (getTypeId() != null) {
			CopperCableType type = new CopperCableType();
			type.setId(getTypeId());
			type.setName(getTypeName());
			return type;
		}
		
		return null;
	}

	public void setCopperCableType(CopperCableType type) {
		if (type != null) {
			setTypeId(type.getId());
			setTypeName(type.getName());
		}
	}

	public InvCopperCable toInvCopperCable(CopperCable entity) {
		InvCopperCable invCopperCable = new InvCopperCable();
		invCopperCable.setInnerDuct(entity.getInnerDuctIndex());
		invCopperCable.setName(entity.getName());
		invCopperCable.setSubNetStatus(entity.getSubNetStatus());
		invCopperCable.setNetStatus(entity.getNetStatus());
		invCopperCable.setNetStatusName(entity.getNetStatus());
		invCopperCable.setOperator(entity.getOperator());
		invCopperCable.setVersionId(entity.getVersionId());
		invCopperCable.setTypeId(entity.getType());
		invCopperCable.setExternalCode(entity.getExternalCode());
		invCopperCable.setNodeType(entity.getNodeType());
		invCopperCable.setWorkOrder(entity.getWorkOrder());
		return invCopperCable;
	}
}
