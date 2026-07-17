package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import java.util.Collection;
import java.util.HashSet;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "HSRP")
public class Hsrp extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	 
	private String hsrpIp;	
	protected Collection<HsrpRecord> hsrpRecords = new HashSet<HsrpRecord>();
	private String versionId;
	
	public Hsrp() {
		super();
	}

	public Hsrp(String generateId){
		super(generateId);
	}

	@Id
	@Column(name="HsrpId")
	public String getId() {	    
	    return super.getId();
	}
	
	public void setId(String id) {
	    
	    super.setId(id);
	}
	
	@Column(name = "hsrpIpId")
	public String getHsrpIp() {
		return hsrpIp;
	}

	public void setHsrpIp(String hsrpIp) {
		this.hsrpIp = hsrpIp;
	}

	@Transient
	public Collection<HsrpRecord> getHsrpRecords() {
		return hsrpRecords;
	}

	public void setHsrpRecords(Collection<HsrpRecord> hsrpRecords) {
		this.hsrpRecords = hsrpRecords;
	} 
	
	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
}
