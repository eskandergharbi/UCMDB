package com.nettom.ace.ucmdb.domain.model.mpi;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

@Entity
@Table(name = "NEP_MPI")
public class NepMpi extends Followed implements IElementWithAdditionalInfo {

	private static final long serialVersionUID = 8554221084129500181L;

	private String mpiId;
	private String versionId;

	public NepMpi() {
		super();
	}

	@Id
	public String getId() {
		return id;
	}

	public NepMpi(String id) {
		super(id);
	}

	public NepMpi(String id, String insertBy, LocalDateTime insertDate, String changedBy, LocalDateTime changeDate,
			String mpiId, String versionId) {

		super(id, insertBy, insertDate, changedBy, changeDate);
		this.mpiId = mpiId;
		this.versionId = versionId;
	}

	@Column(name = "MPI_ID")
	public String getMpiId() {
		return mpiId;
	}

	public void setMpiId(String mpiId) {
		this.mpiId = mpiId;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	@XmlTransient
	public String getChangeTypeDefaultValue() {
		return "Capacity Increase";
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementName() {
		return getMpiId();
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementId() {
		return getId();
	}

}
