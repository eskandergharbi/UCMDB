package com.nettom.ace.ucmdb.domain.model.catalog.template;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
//@Table(name = "UCMDB_PHYSCONFTEMP_VW")
@Table(name = "PHYSCONFTEMP")
public class InvPhysConfTemplate extends Followed {

	private static final long serialVersionUID = 1L;

	private String name;
	private String equipmentModel;
	boolean isDefault;

	public InvPhysConfTemplate() {
		super();
	}

	public InvPhysConfTemplate(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "physConfTemPId", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "equipmentmodel")
	@XmlIDREF
	public String getEquipmentModel() {
		return equipmentModel;
	}

	public void setEquipmentModel(String equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

	public void setDefault(boolean isDefault) {
		this.isDefault = isDefault;
	}

	@Column(name = "isdefault")
	public boolean isDefault() {
		return isDefault;
	}
}
