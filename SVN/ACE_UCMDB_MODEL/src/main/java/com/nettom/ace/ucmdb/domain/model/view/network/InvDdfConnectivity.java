package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "DDF_CONNECTIVITY_VW")
public class InvDdfConnectivity extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6926664405974290210L;
 	private String cabinetName;
	private String magazineName;
	private String portName;
	private String ddrPort2;
	
	
	@Id
	@Column(name = "DFDID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "DDF", order = 0)
	@Override
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Cabinet", order = 1)
	@Column(name = "CABINET_NAME", length = 100)
	public String getCabinetName() {
		return cabinetName;
	}

	@PropertyUI(displayName = "Magazine", order = 2)
	@Column(name = "MAGAZINE_NAME", length = 100)
	public String getMagazineName() {
		return magazineName;
	}

	@PropertyUI(displayName = "DDF Port 1", order = 3)
	public String getPortName() {
		return portName;
	}

	@PropertyUI(displayName = "DDF Port 2", order = 4)
	@Column(name = "DDF_PORT2", length = 100)
	public String getDdrPort2() {
		return ddrPort2;
	}

	public void setDdrPort2(String ddrPort2) {
		this.ddrPort2 = ddrPort2;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public void setMagazineName(String magazineName) {
		this.magazineName = magazineName;
	}

	public void setCabinetName(String cabinetName) {
		this.cabinetName = cabinetName;
	}

	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteId() {
		// TODO Auto-generated method stub
		return super.getSiteId();
	}

	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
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
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
