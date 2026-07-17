package com.nettom.ace.ucmdb.domain.model.network.mdf;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.InstanceType;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

@Entity
@Table(name = "MDFCABINETTYPE")
public class MdfCabinetType extends InstanceType  implements IElementWithAdditionalInfo{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5292960885937299149L;
	
	private String name;
	
	/** default constructor */
	public MdfCabinetType() {
	}
	/** default constructor */
	public MdfCabinetType(String id,String name) {
		this.id=id;
		this.name=name;
	}
	/** minimal constructor */
	public MdfCabinetType(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CatalogID")
//	@XmlIDREF
//	public NpsCatalog getCatalog() {
//		return this.catalog;
//	}
//	
//	public void setCatalog(NpsCatalog catalog) {
//		this.catalog = catalog;
//	}
	
	public String toString() {
		return getName();
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementName() {
		return getName();
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementId() {
		return getId();
	}
	

}
