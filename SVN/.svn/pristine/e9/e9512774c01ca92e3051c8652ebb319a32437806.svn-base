package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "PE_STATUS")
public class PassiveElementStatus extends NepObject {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String name;

	private String description;

	@Id
	@Column(name = "PE_STATUS_ID")
	public String getId() {

		return super.getId();
	}

	@Column(name = "PE_STATUS_NAME")
	@PropertyUI(displayName = "Name", order = 0)
	public String getName() {
		return name;
	}

	@Column(name = "PE_STATUS_DESCRIPTION")
	@PropertyUI(displayName = "Description", order = 1)
	public String getDescription() {
		return description;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return name;
	}

}
