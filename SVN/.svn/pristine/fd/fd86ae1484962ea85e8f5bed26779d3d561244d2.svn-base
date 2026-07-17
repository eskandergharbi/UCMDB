package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;

@Entity
@XmlRootElement(name = "passiveCatalog")
public class PassiveCatalog extends AbstractPassiveElement
		implements NptObject<PassiveCatalog>, IElementWithAdditionalInfo {

	private static final long serialVersionUID = 1L;

	private String manufacturer;

	public PassiveCatalog() {
		super();
	}

	public PassiveCatalog(String id) {
		super(id);
	}

	@Column(name = "MANUFACTURER", nullable = true, insertable = true, updatable = true)
	@XmlTransient
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	// ****************** Functions from Bean

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public PassiveCatalog getNptView() {
		return this;
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Transient
	@XmlTransient
	@Override
	public String getElementName() {
		return getName();
	}

	@Transient
	@XmlTransient
	@Override
	public String getElementId() {
		return getId();
	}

	public InvPassiveElement toInvPassiveElement() {
		InvPassiveElement invPE = new InvPassiveElement();
		invPE.setId(getId());
		invPE.setName(getName());
		invPE.setManufacturerId(getManufacturer());
		invPE.setCategoryId(getCategory());
		
		return invPE;
	}
}
