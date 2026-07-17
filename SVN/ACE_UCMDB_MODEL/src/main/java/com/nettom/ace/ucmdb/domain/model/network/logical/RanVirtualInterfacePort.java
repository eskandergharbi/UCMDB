package com.nettom.ace.ucmdb.domain.model.network.logical;

import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.DiscriminatorOptions;

@Entity
@Table(name = "RANLOGICALINTERFACEPORT")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "Virtual")
@DiscriminatorOptions(force = true)
public class RanVirtualInterfacePort extends RanLogicalInterfacePort {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	// Constructors

	/** Default Constructor */
	public RanVirtualInterfacePort() {
		super();
	}

	/** Minimal Constructor */
	public RanVirtualInterfacePort(String id) {
		super(id);
	}

	@Override
	@Transient
	public boolean isVirtual() {
		return true;
	}
}

