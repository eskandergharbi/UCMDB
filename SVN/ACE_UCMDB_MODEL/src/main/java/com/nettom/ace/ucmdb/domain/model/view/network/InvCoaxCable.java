package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;

@Entity
@Table(name = "UCMDB_COAX_CABLE_VW")
public class InvCoaxCable extends InvCable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4496785109246203748L;
 	
	
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@Override
	@PropertyUI(displayName = "Coax Cable Type", order = 0)
	public String getName() {
		// TODO Auto-generated method stub
		return super.getName();
	}
	
	@PropertyUI(displayName = "OSP Pathways", order = 1)
	@Column(name = "NAME_OSPPATHWAY")
	public String getOspPathwayName() {
		return ospPathwayName;
	}
	@PropertyUI(displayName = "InnerDuct", order = 2)
	@Column(name = "INNERDUCTINDEX")
	@Override
	public Integer getInnerDuct() {
		return super.getInnerDuct();
	}
	
	@PropertyUI(displayName = "Type", order = 3)
	@Column(name = "COAX_TYPE_NAME")
	@Override
	public String getTypeName() {
		return super.getTypeName();
	}

	@PropertyUI(displayName = "Work Order", order = 5)
	@Column(name = "WORKORDER")
	@Override
	public String getWorkOrder() {
		return super.getWorkOrder();
	}
	
	@PropertyUI(displayName = "Operator", order = 6)
	@Column(name = "OPERATOR")
	@Override
	public String getOperator() {
		return super.getOperator();
	}
	
	@PropertyUI(displayName = "Status", order = 7)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "COAX_CABLE_TYPE_ID")
	@Override
	public String getTypeId() {
		return super.getTypeId();
	}
	
	
	@Override
	@Column(name = "INSTALLDATE")
	public LocalDateTime getInstallDate() {
		return super.getInstallDate();
	}

	@Column(name = "OSPPATHWAYID")
	public String getOspPathwayId() {
		return ospPathwayId;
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
	public CoaxCableType getCoaxCableType() {
		if(getTypeId() !=null) {
			CoaxCableType type = new CoaxCableType();
			type.setId(getTypeId());
			type.setName(getTypeName());
			return type;
		}
		return null;
	}

	public void setCoaxCableType(CoaxCableType type) {
		if (type != null) {
			setTypeId(type.getId());
			setTypeName(type.getName());
			
		}
	}
	
	public InvCoaxCable toInvCoaxCable(CoaxCable entity) {
		InvCoaxCable invCoaxCable = new InvCoaxCable();
		invCoaxCable.setInnerDuct(entity.getInnerDuctIndex());
		invCoaxCable.setName(entity.getName());
		invCoaxCable.setSubNetStatus(entity.getSubNetStatus());
		invCoaxCable.setNetStatus(entity.getNetStatus());
		invCoaxCable.setNetStatusName(entity.getNetStatus());
		invCoaxCable.setOperator(entity.getOperator());
		invCoaxCable.setVersionId(entity.getVersionId());
		invCoaxCable.setTypeId(entity.getType());
		invCoaxCable.setExternalCode(entity.getExternalCode());
		invCoaxCable.setNodeType(entity.getNodeType());
		invCoaxCable.setWorkOrder(entity.getWorkOrder());
		return invCoaxCable;
	}
}
