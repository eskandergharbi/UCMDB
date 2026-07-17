package com.nettom.ace.ucmdb.domain.model.view.network;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlID;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import com.mobinets.nep.client.model.common.PersistentEntity;
//import com.nettom.ace.history.model.HistoryTrackable;
import com.nettom.ace.ucmdb.domain.model.XmlIdGenerator;
import com.nettom.ace.ucmdb.domain.model.bo.UCMDBEntityException;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author radhami
 */
@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "NpsObject")
public class InvNepObject implements java.io.Serializable, Cloneable, PersistentEntity<String>// , HistoryTrackable
{

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	protected String id;

	/** Default Constructor */
	public InvNepObject() {
		super();
	}

	/** Minimal Constructor */
	public InvNepObject(String id) {
		this.id = id;
	}

	/** @return the NpsObject's ID */
	public String getId() {
		return id;
	}

	@XmlTransient
	// @Override
	public Serializable getHistoryObjectId() {
		return id;
	}

	/**
	 * @param id Set the NpsObject ID to id
	 */
	public void setId(String id) {
		this.id = id;
	}

	@XmlID
	@XmlAttribute
	public String getXmlID() {
		String xmlid = getClass().getSimpleName() + "_" + id;
		return XmlIdGenerator.getNextID(xmlid);
	}

	public void setXmlID(String xmlID) {

	}

	public final void assignImportableId() {
		if (id == null || id.isEmpty()) {
			// compute unique id for auto importer
			computeImportableId();
		} else {
			// nothing to do already assigned
		}
	}

	protected void computeImportableId() {
		// default function , the childs
		// class should implement this.
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	public boolean equals(Object obj) {

		if (obj == null)
			return false;

		else if (obj == this)
			return true;

		else if (obj instanceof InvNepObject) {
			InvNepObject npsObject = (InvNepObject) obj;

			if (npsObject.getId() != null)
				return npsObject.getId().equals(getId());
			else if (getId() == null)
				return super.equals(obj);
			else
				return false;
		} else
			return false;
	}

	public int hashCode() {

		if (getId() == null)
			return 0;
		return getId().hashCode();
	}

	@Override
	public Object clone() {

		try {
			return super.clone();
		} catch (CloneNotSupportedException e) {
			return null;
		}
	}

	public void validateEntity() throws UCMDBEntityException {

	}

}
