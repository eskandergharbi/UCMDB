package com.nettom.ace.ucmdb.domain.model.network.logical;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "POINT_CODE")
public class PointCode extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String participant; //DB ID of table RanInterfaceParticipant
	private Integer decValue;

	// Constructors
	/** Default Constructor */
	public PointCode() {
		super();
	}

	/** Minimal Constructor */
	public PointCode(String id) {
		super();
		this.id = id;
	}

	@Override
	@Id
	@Column(name = "POINT_CODE_ID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}


	@Column(name = "PARTICIPANT_ID")
	@XmlIDREF
	public String getParticipant() {
		return participant;
	}

	public void setParticipant(String participant) {
		this.participant = participant;
	}


	@Column(name = "DECVALUE")
	public Integer getDecValue() {
		return decValue;
	}

	public void setDecValue(Integer decValue) {
		this.decValue = decValue;
	}

	@Override
	public String toString(){
		return String.valueOf(decValue);
	}

}