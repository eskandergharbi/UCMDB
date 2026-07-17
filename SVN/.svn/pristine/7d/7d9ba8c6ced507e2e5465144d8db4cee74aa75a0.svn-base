package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "ISISPREFERENCE")
public class IsisPreference extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String isisId;
	private String versionId;
	private Integer preference;
	private String preferencePolicyName;

	/** Default Constructor */
	public IsisPreference() {
		super();
	}

	/** Minimal Constructor */
	public IsisPreference(String id) {
		super(id);
	}

	@Id
	@Column(name = "IsisPreferenceID")
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "IsisId")
	public String getIsisId() {
		return isisId;
	}

	public void setIsisId(String isisId) {
		this.isisId = isisId;
	}

	@Column(name = "Preference")
	public Integer getPreference() {
		return preference;
	}

	public void setPreference(Integer preference) {
		this.preference = preference;
	}

	@Column(name = "PreferencePolicyName")
	public String getPreferencePolicyName() {
		return preferencePolicyName;
	}

	public void setPreferencePolicyName(String preferencePolicyName) {
		this.preferencePolicyName = preferencePolicyName;
	}

	@Transient
	public String getKey() {
		String key = "";
		if (preference != null)
			key += preference;
		if (preferencePolicyName != null)
			key += "_" + preferencePolicyName;
		return key;
	}
}
