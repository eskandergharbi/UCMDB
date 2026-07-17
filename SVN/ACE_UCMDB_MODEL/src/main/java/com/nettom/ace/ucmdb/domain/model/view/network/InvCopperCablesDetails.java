package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "COPPER_CABLES_DETAILS_VW")
public class InvCopperCablesDetails extends InvNode {// extends of InvNode should be removed

	/**
	 * 
	 */
	private static final long serialVersionUID = 987301987868519695L;
	private String subUnitId;
	private String colorStr;
	private String operationalStatus;
	private String info;
	private String port1Type;
	private String port2Type;
 	private String trlinkId;
	private String copperSubUnitName;
	private String copperCableName;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Override
	@PropertyUI(displayName = "Copper Pair", order = 0)
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Copper Sub Unit", order = 1)
	@Column(name = "COPPER_SUB_UNIT_NAME")
	public String getCopperSubUnitName() {
		return copperSubUnitName;
	}

	@PropertyUI(displayName = "Copper Cable", order = 2)
	@Column(name = "COPPERCABLE_NAME")
	public String getCopperCableName() {
		return copperCableName;
	}

	@PropertyUI(displayName = "Port 1", order = 3)
	public String getPort1Type() {
		return port1Type;
	}

	@PropertyUI(displayName = "Port 2", order = 4)
	public String getPort2Type() {
		return port2Type;
	}

	@Override
	@PropertyUI(displayName = "Status", order = 5)
	@Column(name = "NET_STATUS")
	public String getSubNetStatus() {
		// TODO Auto-generated method stub
		return super.getSubNetStatus();
	}

	public String getSubunitid() {
		return subUnitId;
	}

	public void setSubunitid(String subunitId) {
		this.subUnitId = subunitId;
	}

	public String getColorStr() {
		return colorStr;
	}

	public void setColorStr(String colorStr) {
		this.colorStr = colorStr;
	}

	public String getOperationalStatus() {
		return operationalStatus;
	}

	public void setOperationalStatus(String operationalStatus) {
		this.operationalStatus = operationalStatus;
	}

	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {
		this.info = info;
	}

	public void setPort1Type(String port1Type) {
		this.port1Type = port1Type;
	}

	public void setPort2Type(String port2Type) {
		this.port2Type = port2Type;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getTrlinkid() {
		return trlinkId;
	}

	public void setTrlinkid(String trilinkId) {
		this.trlinkId = trilinkId;
	}

	public void setCopperSubUnitName(String copperSubUnitName) {
		this.copperSubUnitName = copperSubUnitName;
	}

	public void setCopperCableName(String copperCableName) {
		this.copperCableName = copperCableName;
	}

}
