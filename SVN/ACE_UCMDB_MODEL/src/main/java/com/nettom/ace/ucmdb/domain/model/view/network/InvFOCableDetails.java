package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "FO_CABLE_DETAILS_VW")
public class InvFOCableDetails extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7477512262456667716L;
 	private String foBufferTubeName;
	private String fostrandName;
	private String status;
	
	
	@Id
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "Fo Strand", order = 0)
	@Column(name = "FOSTRAND_NAME")
	public String getFostrandName() {
		return fostrandName;
	}

	@PropertyUI(displayName = "Fo Buffer Tube", order = 1)
	@Column(name = "FOBUFFERTUBE_NAME")
	public String getFoBufferTubeName() {
		return foBufferTubeName;
	}


	@PropertyUI(displayName = "Fo Cable", order = 2)
	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return super.getName();
	}
	
	@PropertyUI(displayName = "Status", order = 3)
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setFoBufferTubeName(String foBufferTubeName) {
		this.foBufferTubeName = foBufferTubeName;
	}

	public void setFostrandName(String fostrandName) {
		this.fostrandName = fostrandName;
	}
	
	public String getVersionId() {
		return versionId;
	}


	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

}
