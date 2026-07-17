package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "LAMBDAPOSSIBILITY")
public class LambdaPossibility extends NepObject {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String name;
	private Boolean bidirectional;
	private LambdaNature nature;

	public enum LambdaDirection {
		Main, Reverse, BiDirectional, Main_Spare, Reverse_Spare
	}

	public enum LambdaNature {
		Start, Intermediate, End
	}

	public LambdaPossibility() {
		super();
	}

	public LambdaPossibility(String id) {
		super(id);
	}

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "bidirectional")
	public Boolean isBidirectional() {
		return bidirectional;
	}

	public void setBidirectional(Boolean bidirectional) {
		this.bidirectional = bidirectional;
	}

	@Column(name = "nature")
	public LambdaNature getNature() {
		return nature;
	}

	public void setNature(LambdaNature nature) {
		this.nature = nature;
	}

	@Override
	public String toString() {
		return this.name;
	}

	@Override
	public boolean equals(Object obj) {
		LambdaPossibility lambdaPossibility = (LambdaPossibility) obj;
		if (this.getName().equals(lambdaPossibility.getName()) && this.getNature() != null
				&& lambdaPossibility.getNature() != null
				&& this.getNature().name().equals(lambdaPossibility.getNature().name()))
			return true;
		return false;
	}

}
