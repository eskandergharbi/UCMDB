package com.nettom.ace.ucmdb.domain.model.dwdm;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.InstanceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes;


@Entity
@Table(name = "OSPPATHWAYTYPE")
public class OspPathwayType extends InstanceType {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8749085277693418457L;
	/** serialVersionUID */

	
	private String name;
	private UserTypes.FOInstallationType installationType;
	private UserTypes.FOConduitType conduitType;
	private Integer countOfInnerDucts;
	//private Set<OspPathwayTypeDucts> ducts = new TreeSet<OspPathwayTypeDucts>();
	
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "NAME")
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
	
	@Column(name = "INSTALLATIONTYPE")
	public UserTypes.FOInstallationType getInstallationType() {
		return installationType;
	}
	
	public void setInstallationType(UserTypes.FOInstallationType installationType) {
		this.installationType = installationType;
	}
	
	@Column(name = "CONDUITTYPE")
	public UserTypes.FOConduitType getConduitType() {
		return conduitType;
	}
	
	public void setConduitType(UserTypes.FOConduitType conduitType) {
		this.conduitType = conduitType;
	}
	
	@Column(name = "COUNTOFINNERDUCTS")
	public Integer getCountOfInnerDucts() {
		return countOfInnerDucts;
	}
	
	public void setCountOfInnerDucts(Integer countOfInnerDucts) {
		this.countOfInnerDucts = countOfInnerDucts;
	}
	
	/*@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "OspPathwayTypeid", insertable = true, updatable = true)
	@XmlIDREF
	@XmlElement(name = "OspPathwayTypeDucts")
	@XmlList
	public Set<OspPathwayTypeDucts> getDucts() {
		return ducts;
	}
	
	public void setDucts(Set<OspPathwayTypeDucts> ducts) {
		this.ducts = ducts;
	}
	*/
}
