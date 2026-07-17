package com.nettom.ace.ucmdb.domain.model.common.configuredring;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.customer.NeRelation;

@Entity()
@Table(name = "CONFIGURED_RING_NE_RELATION")
public class ConfiguredRingNeRelation extends NeRelation {

	private static final long serialVersionUID = 9001722403731928421L;

	private String configuredRing;

	public ConfiguredRingNeRelation() {

	}

	public ConfiguredRingNeRelation(String id) {
		this.id = id;
	}

	public ConfiguredRingNeRelation(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate,
			String neId, PossibleNodeType neType, String versionId, String configuredRing) {
		super(id, changedate, changedby, insertdate, neId, neType, versionId);
		this.configuredRing = configuredRing;
	}

	public ConfiguredRingNeRelation(String id, String neId, PossibleNodeType neType, String versionId) {
		super(id, neId, neType, versionId);
	}

	public ConfiguredRingNeRelation(String neId, PossibleNodeType neType, String versionId) {
		super(null, neId, neType, versionId);
	}

	public ConfiguredRingNeRelation(String neId, PossibleNodeType neType, String versionId, String configuredRing) {
		super(null, neId, neType, versionId);
		this.configuredRing = configuredRing;
	}

	@Column(name = "CONFIGURED_RING_ID")
	public String getConfiguredRing() {
		return configuredRing;
	}

	public void setConfiguredRing(String configuredRing) {
		this.configuredRing = configuredRing;
	}
}
