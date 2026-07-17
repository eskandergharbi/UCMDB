package com.nettom.ace.ucmdb.domain.model.common.customer;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

/**
 * 
 * @author nsamman
 *
 */
@Entity
@Table(name = "CUSTOMER_NE_RELATION")
public class CustomerNERelation extends NeRelation {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5629778802520424209L;

	private String customer;

	/**
	 * Default Constructor
	 */
	public CustomerNERelation() {

	}

	/**
	 * Minimal Constructor
	 * 
	 * @param id
	 */
	public CustomerNERelation(String id) {
		this.id = id;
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
	 * @param customerId
	 */
	public CustomerNERelation(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate,
			String neId, PossibleNodeType neType, String versionId, String customer) {
		super(id, changedate, changedby, insertdate, neId, neType, versionId);
		this.customer = customer;
	}

	/**
	 * @param id
	 * @param neId
	 * @param neType
	 * @param versionId
	 */
	public CustomerNERelation(String id, String neId, PossibleNodeType neType, String versionId) {
		super(id, neId, neType, versionId);
	}

	/**
	 * @param neId
	 * @param neType
	 * @param versionId
	 */
	public CustomerNERelation(String neId, PossibleNodeType neType, String versionId) {
		super(null, neId, neType, versionId);
	}

	public CustomerNERelation(String neId, PossibleNodeType neType, String versionId, String customer) {
		super(null, neId, neType, versionId);
		this.customer = customer;
	}

	/**
	 * 
	 * @return Customer Internal ID
	 */
	@Column(name = "CUSTOMER_ID")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}
	
	@Transient
	public String getCustomerId(){
		if(customer!=null)
			return customer;
		return null;
	}

}
