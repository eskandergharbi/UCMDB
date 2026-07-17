package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "UCMDB_CONFIGURED_RING_VW")
public class InvConfiguredRing extends Followed{

	/**
	 * 
	 */
	private static final long serialVersionUID = 267913128665891091L;
	private String ringTechnology;
	private String namedCapacity;
	private Float realCapacity;
 	private String description;
	private String channelSet;
	private String neRole;
	private String ringId;
	private String ringName;
	private String versionId;
	
	@Id
	@Override
	@Column(name = "ID")
	public String getId() {
		return super.getId();
	}

	@Column(name = "RINGID")
	@PropertyUI(displayName = "Object Id", order = 0)
	public String getRingId() {
		return ringId;
	}


	public void setRingId(String ringId) {
		this.ringId = ringId;
	}


	@PropertyUI(displayName = "Ring Name", order = 1)
	@Column(name = "RINGNAME", length = 100)
	public String getRingName() {
		return ringName;
	}

	@PropertyUI(displayName = "Ring Technology", order = 2)
	public String getRingTechnology() {
		return ringTechnology;
	}

	public void setRingName(String ringName) {
		this.ringName = ringName;
	}

	@PropertyUI(displayName = "Named Capacity", order = 3)
	public String getNamedCapacity() {
		return namedCapacity;
	}
	
	@PropertyUI(displayName = "Real Capacity", order = 4)
	public Float getRealCapacity() {
		return realCapacity;
	}
	
	@PropertyUI(displayName = "Description", order = 5)
	public String getDescription() {
		return description;
	}
	
	@PropertyUI(displayName = "Role", order = 6)
	public String getNeRole() {
		return neRole;
	}

	public void setNeRole(String neRole) {
		this.neRole = neRole;
	}

	@Override
	@PropertyUI(displayName = "Inserted By", order = 7)
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@PropertyUI(displayName = "Changed By", order = 8)
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	

	public void setRingTechnology(String ringTechnology) {
		this.ringTechnology = ringTechnology;
	}

	

	public void setNamedCapacity(String namedCapacity) {
		this.namedCapacity = namedCapacity;
	}
	
	@PropertyUI(displayName = "Status Name",order = 9)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatus() {
		// TODO Auto-generated method stub
		return super.getNetStatus();
	}

	public void setRealCapacity(Float realCapacity) {
		this.realCapacity = realCapacity;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "CHANNEL_SET")
	public String getChannelSet() {
		return channelSet;
	}

	public void setChannelSet(String channelSet) {
		this.channelSet = channelSet;
	}

	
}
