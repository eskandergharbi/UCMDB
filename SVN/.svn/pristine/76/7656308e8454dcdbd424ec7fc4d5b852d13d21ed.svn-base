package com.nettom.ace.ucmdb.domain.model.network.mpls;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
public class MplsExplicitPath extends NepObject {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String pathName;

	private String mplsConfigurationId;

	private Boolean isApplyed = false;

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column
	public String getPathName() {
		return pathName;
	}

	public void setPathName(String pathName) {
		this.pathName = pathName;
	}

	@Column(name = "EQUIPMENTMPLSCONFIGURATIONID")
	public String getMplsConfigurationId() {
		return mplsConfigurationId;
	}

	public void setMplsConfigurationId(String mplsConfigurationId) {
		this.mplsConfigurationId = mplsConfigurationId;
	}

	@Override
	public String toString() {
		return pathName;
	}
 
	@Transient
	public String getKey() {
		return pathName;
	}

//	@Override
//	protected void computeImportableId() {
//		String generatedId = "";
//		if (pathName != null) {
//			generatedId += pathName + "_";
//		}
//		if (mplsConfigurationId != null) {
//			generatedId += mplsConfigurationId + "_";
//		}
//		if (nextHops != null) {
//			generatedId += nextHops + "_";
//		}
//
//		setId(generatedId);
//	}

	@Column(name = "IsApplyed")
	public Boolean getIsApplyed() {
		return isApplyed;
	}

	public void setIsApplyed(Boolean isApplyed) {
		this.isApplyed = isApplyed;
	}
}
