package com.nettom.ace.ucmdb.domain.model.catalog;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "UCMDB_CIRCUITTYPE_VW")
public class CircuitType extends Followed{

	private static final long serialVersionUID = 8189683220989441932L;
	
	private String name;
	private String dType;

	
	@Id
	@Column(name = "CIRCUITTYPEID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		super.setId(id);
	}
	
	@Column(name = "INSERTDATE")
	@Override
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}
	
	@Column(name = "CHANGEDATE")
	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@Column(name = "INSERTEDBY")
	@Override
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	@Column(name = "CHANGEDBY")
	@Override
	public String getChangedby() {
		return super.getChangedby();
	}
	
	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	
	@Column(name = "NET_STATUS")
	@Override
	public String getNetStatus() {
		return super.getNetStatus();
	}
	
	@Column(name = "SUBNETSTATUS")
	@Override
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}
	
	@Column(name = "EXTERNAL_CODE")
	@Override
	public String getExternalCode() {
		return super.getExternalCode();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}
	
	

}
