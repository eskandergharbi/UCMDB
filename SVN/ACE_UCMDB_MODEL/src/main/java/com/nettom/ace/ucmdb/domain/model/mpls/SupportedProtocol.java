package com.nettom.ace.ucmdb.domain.model.mpls;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;

@Entity
@Table(name = "SUPPORTEDPROTOCOL")
public class SupportedProtocol extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Possible Protocols
	private SupportedProtocols supportedProtocol;
	private String routerTypeId;
	private String admTypeId;
	private String wdmTypeId;
	private String iduTypeId;
	private String ethernetSwitchTypeId;
	private String atmSwitchTypeId;

	// Constructors
	/** default constructor */
	public SupportedProtocol() {
	}

	/** minimal constructor */
	public SupportedProtocol(String id) {
		this.id = id;
	}

	// Property accessors
	@Override
	@Id
	@Column(name = "ProtocolID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SupportedProtocol", nullable = false)
	public SupportedProtocols getSupportedProtocol() {
		return supportedProtocol;
	}

	public void setSupportedProtocol(SupportedProtocols supportedProtocol) {
		this.supportedProtocol = supportedProtocol;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((supportedProtocol == null) ? 0 : supportedProtocol.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof SupportedProtocol))
			return false;
		SupportedProtocol other = (SupportedProtocol) obj;
		if (supportedProtocol == null) {
			if (other.supportedProtocol != null)
				return false;
		} else if (!supportedProtocol.equals(other.supportedProtocol))
			return false;
		return true;
	}

	@Column(name = "ROUTERTYPEID")
	public String getRouterTypeId() {
		return routerTypeId;
	}

	public void setRouterTypeId(String routerTypeId) {
		this.routerTypeId = routerTypeId;
	}

	@Column(name = "ADMTYPEID")
	public String getAdmTypeId() {
		return admTypeId;
	}

	public void setAdmTypeId(String admTypeId) {
		this.admTypeId = admTypeId;
	}

	@Column(name = "WDMTYPEID")
	public String getWdmTypeId() {
		return wdmTypeId;
	}

	public void setWdmTypeId(String wdmTypeId) {
		this.wdmTypeId = wdmTypeId;
	}

	@Column(name = "ETHERNETSWITCHTYPEID")
	public String getEthernetSwitchTypeId() {
		return ethernetSwitchTypeId;
	}

	public void setEthernetSwitchTypeId(String ethernetSwitchTypeId) {
		this.ethernetSwitchTypeId = ethernetSwitchTypeId;
	}
	@Column(name = "IDUTYPEID")
	public String getIduTypeId() {
		return iduTypeId;
	}

	public void setIduTypeId(String iduTypeId) {
		this.iduTypeId = iduTypeId;
	}

	@Column(name = "ATMSWITCHTYPEID")
	public String getAtmSwitchTypeId() {
		return atmSwitchTypeId;
	}

	public void setAtmSwitchTypeId(String atmSwitchTypeId) {
		this.atmSwitchTypeId = atmSwitchTypeId;
	}
	
	

}
