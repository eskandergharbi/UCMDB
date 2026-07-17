package com.nettom.ace.ucmdb.domain.model.mpls.cloud;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.network.CrossConnection;

@Entity
@Table(name = "CLOUD")
public class Cloud extends CrossConnection<Cloud> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	/** default constructor */
	public Cloud() {

	}

	/** minimal constructor */
	public Cloud(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "CLOUDID", nullable = false)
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
		// this.site.setName(name);
	}

	@Column(name = "ObjectID", length = 200)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
		// this.site.setObjectId(objectId);
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	// ******************** functions from Bean

	@Override
	public Boolean hasGenericModel() {
		return false;
	}

	@Override
	@Transient
	public Cloud getNptView() {
		return this;
	}
	

	@Transient
	@Override
	public String getCatalogType() {
 		return null;
	}

}
