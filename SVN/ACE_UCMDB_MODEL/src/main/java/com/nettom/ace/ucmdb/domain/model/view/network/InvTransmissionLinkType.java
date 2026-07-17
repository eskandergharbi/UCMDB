package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;

@Entity
@Table(name = "UCMDB_TRANSMISSIONLINKTYPE_VW")
public class InvTransmissionLinkType  implements PersistentEntity<String> {

	private String id;
	private String name;
	private String model;
	private String manufacturerName;
	private String manufacturerId;
	private String family;
	private String dtype;
	private  String alias;
	private Float capacity;
	private LinkType linkType = LinkType.Electrical;
	protected Float congestionThreshold;
	private TransmissionTechnology transmissionTechnology;
	private TransmissionMode transmissionMode = TransmissionMode.E1;
	private Long maxE1Capacity = 0L;

	protected Boolean ethToMLppp = false;

	@Override
	@Id
	@Column(name = "type_id", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}


	@Column(name = "type_name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}
	@Column(name = "type_model")
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}
	@Column(name = "manufacturer_name")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	@Column(name = "manufacturerid")
	public String getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(String manufacturerId) {
		this.manufacturerId = manufacturerId;
	}
	@Column(name = "eq_model_family")
	public String getFamily() {
		return family;
	}

	public void setFamily(String family) {
		this.family = family;
	}
	@Column(name = "dtype")
	public String getDtype() {
		return dtype;
	}

	public void setDtype(String dtype) {
		this.dtype = dtype;
	}
	@Column(name = "alias")
	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}
	@Column(name = "TRANSMISSIONTECHNOLOGY")
	public TransmissionTechnology getTransmissionTechnology() {
		return transmissionTechnology;
	}
	public void setTransmissionTechnology(TransmissionTechnology transmissionTechnology) {
		this.transmissionTechnology=transmissionTechnology;
	}
	@Column(name = "LINKTYPE")
	public LinkType getLinkType() {
		return linkType;
	}
	public void setLinkType(LinkType linkType) {
		this.linkType = linkType;
	}
	@Column(name = "TRANSMISSIONMODE")
	public TransmissionMode getTransmissionMode() {
		return transmissionMode;
	}

	public void setTransmissionMode(TransmissionMode transmissionMode) {
		this.transmissionMode = transmissionMode;
	}
	public void setMaxE1Capacity(Long maxE1Capacity) {
		this.maxE1Capacity = maxE1Capacity;
	}

	@Column(name = "MaxE1Capacity")
	public Long getMaxE1Capacity() {
		if(maxE1Capacity != null)
			return maxE1Capacity;
		return 0l;
	}
	@Column(name = "type_capacity")
	public Float getCapacity() {
		return capacity;
	}

	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}
	@Column(name = "ethtomlppp")
	public Boolean getEthToMLppp() {
		if(ethToMLppp != null)
			return ethToMLppp;
		return false;
	}

	public void setEthToMLppp(Boolean ethToMLppp) {
		this.ethToMLppp = ethToMLppp;
	}

	@Transient
	public UserTypes.LinkType getMediumType() {
		return getLinkType();
	}
	@Transient
	public boolean isDWDMLink() {
		if(getTransmissionTechnology() != null)
			if(getTransmissionTechnology().equals(TransmissionTechnology.CWDM) || getTransmissionTechnology().equals(TransmissionTechnology.DWDM))
				return true;
		return false;
	}
	@Transient
	public boolean isInternalLink() {
		return false;
	}


	@Transient
	public boolean isLeasedLineLink() {
		return false;
	}
	@Transient
	public boolean hasEthToMlppp() {
		if(getEthToMLppp() != null)
			return getEthToMLppp();
		return false;
	}
	@Transient
	public boolean isSdhLink() {

		if(this != null)
			if(this.getTransmissionMode() != null)
				if(this.getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH)
					return true;
		return false;

	}

	@Transient
	public boolean isPdhLink() {

		if(this != null)
		{
			if(this.getTransmissionTechnology() == TransmissionTechnology.PDH)
				return true;
		}
		return false;
	}
	@Transient
	public boolean isMicrowaveLink() {
		if(this != null && this.getMediumType() == LinkType.MW)
			return true;
		return false;
	}
	@Column(name = "CongestionThreshold")
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}

	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}
	
	@Transient
	public boolean isEthernet() {
		if(isEthernetLink() || isFCLink() || getTransmissionTechnology().equals(TransmissionTechnology.GPON))
			return true;
		
		return false;
	}
	
	@Transient
	public boolean isEthernetLink() {		
		if(getTransmissionMode() != null)
			if(getTransmissionMode() == TransmissionMode.ETHERNET || getTransmissionMode() == TransmissionMode.FETH
			        || getTransmissionMode() == TransmissionMode.GETH || getTransmissionMode() == TransmissionMode.TENGETH
			        || getTransmissionMode() == TransmissionMode.ETHERNET_E1 || getTransmissionMode() == TransmissionMode.FortyGETH
			        || getTransmissionMode() == TransmissionMode.HundredGETH)
				return true;
		return false;
	}
	
	@Transient
	public boolean isFCLink() {
		if(getTransmissionMode() != null)
			if(getTransmissionMode().isFC())
				return true;
		return false;
	}
	
	@Transient
	public boolean isStm1Link() {
		if(getTransmissionMode() != null)
			return (getTransmissionMode() == UserTypes.TransmissionMode.STM1) && (getCapacity() == 1);
		return false;
	}
	
	@Transient
	public boolean isStmMoreThan1Link() {
		
		if(!isStm1Link())
		{
				if(getTransmissionMode() != null)
					if(getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH)
					{
						// SDH and not STM1
						return true;
					}
		}
		return false;
	}
	
	@Transient
	public boolean hasEthernetAndE1Mode() {
		if(getTransmissionMode() != null)
			if(getTransmissionMode() == TransmissionMode.ETHERNET_E1)
				return true;
		return false;
	}
	
	@Transient
	public boolean isDWDM() {
		if(getMediumType() == null)
		{
			return false;
		}
		
		if(isDWDMLink())
		{
			return true;
		}
		return false;
	}
	
}
