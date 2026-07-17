package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "OSPFENTRIES")
public class OspfEntries extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String ospfId;
	private String versionId;
	private String networkIp;
	private String genericMask;
	private String area;
	private String ospfInterfaceId;
	private String description;

	/** Default Constructor */
	public OspfEntries() {
		super();
	}

	/** Minimal Constructor */
	public OspfEntries(String id) {
		super(id);
	}

	@Column(name = "OspfId")
	public String getOspfId() {
		return ospfId;
	}

	public void setOspfId(String ospfId) {
		this.ospfId = ospfId;
	}

	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NetworkIp")
	public String getNetworkIp() {
		return networkIp;
	}

	public void setNetworkIp(String networkIp) {
		this.networkIp = networkIp;
	}

	@Column(name = "GenericMask")
	public String getGenericMask() {
		return genericMask;
	}

	public void setGenericMask(String genericMask) {
		this.genericMask = genericMask;
	}

	@Column(name = "area")
	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	@Id
	@Column(name = "OSPFENTRYID")
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {

		super.setId(id);
	}

	@Column(name = "OSPFINTERFACEID")
	public String getOspfInterfaceId() {
		return ospfInterfaceId;
	}

	public void setOspfInterfaceId(String ospfInterfaceId) {
		this.ospfInterfaceId = ospfInterfaceId;
	}

	@Column(name = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Transient
	public String getKey() {
		return networkIp + "_" + genericMask;
	}
}
