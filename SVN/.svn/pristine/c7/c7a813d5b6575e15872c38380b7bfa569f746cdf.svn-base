package com.nettom.ace.ucmdb.domain.model.common.sla;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.customer.NeRelation;

/**
 * @author nsamman
 */
@Entity
@Table(name = "SLA_NE_RELATION")
public class SlaNERelation extends NeRelation {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5384303888237391345L;

	private String slaConfiguration;

	/**
	 * Default Constructor
	 */
	public SlaNERelation() {

	}

	/**
	 * Minimal Constructor
	 * 
	 * @param id
	 */
	public SlaNERelation(String id) {
		super(id);
	}

	/**
	 * Full Constructor
	 * 
	 * @param id
	 * @param changedate
	 * @param changedby
	 * @param insertdate
	 * @param neId
	 * @param neType
	 * @param versionId
	 * @param slaId
	 */
	public SlaNERelation(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate, String neId,
			PossibleNodeType neType, String versionId, String slaConfiguration) {
		super(id, changedate, changedby, insertdate, neId, neType, versionId);
		this.slaConfiguration = slaConfiguration;
	}

	/**
	 * @param id
	 * @param neId
	 * @param neType
	 * @param versionId
	 * @param slaId
	 */
	public SlaNERelation(String id, String neId, PossibleNodeType neType, String versionId, String slaConfiguration) {
		super(id, neId, neType, versionId);
		this.slaConfiguration = slaConfiguration;
	}

	/**
	 * @param neId
	 * @param neType
	 * @param versionId
	 * @param slaId
	 */
	public SlaNERelation(String neId, PossibleNodeType neType, String versionId, String slaConfiguration) {
		this(null, neId, neType, versionId, slaConfiguration);
	}

	/**
	 * 
	 * @return SLA Configuration Internal ID
	 */
	@Column(name = "SLA_ID")
	public String getSlaConfiguration() {
		return slaConfiguration;
	}

	public void setSlaConfiguration(String slaConfiguration) {
		this.slaConfiguration = slaConfiguration;
	}

}
