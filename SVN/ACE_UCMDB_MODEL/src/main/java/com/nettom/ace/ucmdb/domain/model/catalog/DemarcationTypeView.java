package com.nettom.ace.ucmdb.domain.model.catalog;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.model.common.PersistentEntity;
@Entity
@Table(name = "UCMDB_DEMARCATIONTYPE_VW")
public class DemarcationTypeView implements PersistentEntity<String>,Serializable{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private String id;
	private String name;
	private String dtype;


	@Override
	@Id
	@Column(name="DEMARCATIONTYPEID")
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	@Column(name="DEMARCATIONTYPENAME")
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Column(name="D_TYPE")
	public String getDtype() {
		return dtype;
	}
	public void setDtype(String dType) {
		this.dtype = dType;
	}


}
