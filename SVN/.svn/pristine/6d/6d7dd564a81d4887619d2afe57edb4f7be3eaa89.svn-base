package com.nettom.ace.ucmdb.domain.model.network;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Inheritance(strategy =InheritanceType.SINGLE_TABLE)
@Table(name = "CIRCUITTYPE")
public abstract class AbstractCircuitType extends Followed {

	private static final long serialVersionUID = 1L;
	
	protected String value;
	protected String description;
	
	protected AbstractCircuitType() {
		super();
	}
	
	
	protected AbstractCircuitType(String id) {
		this();
		super.id = id;
	}
	
	public AbstractCircuitType(String id,String value) {
		this();
		super.id = id;
		this.value=value;
	}
	
	
	@Id
	@Column(name = "CircuitTypeId", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME", unique = true)
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return value;
	}
	
	@Transient
	public boolean is2G() {
		return false;
	}
	
	@Transient
	public boolean is3G() {
		return false;
	}
	
	@Transient
	public boolean is4G() {
		return false;
	}
	
	@Transient
	public boolean isPW() {
		return false;
	}
	
	@Transient
	public boolean isDCN() {
		return false;
	}
	@Transient
	public static Map<String, AbstractCircuitType> getAbstractCircuitTypeById(List<AbstractCircuitType> abstractCircuitTypes){
		Map<String,AbstractCircuitType> res = new HashMap<String,AbstractCircuitType>();
		if(abstractCircuitTypes==null)
			return res;
		for (AbstractCircuitType abstractCircuitType : abstractCircuitTypes) {
			if(abstractCircuitType.getId()!=null){
				res.put(abstractCircuitType.getId(), abstractCircuitType);
			}
		}
		return res;
	}
	@Transient
	public static Map<String, AbstractCircuitType> getAbstractCircuitTypeByUpperValue(List<AbstractCircuitType> abstractCircuitTypes){
		Map<String,AbstractCircuitType> res = new HashMap<String,AbstractCircuitType>();
		if(abstractCircuitTypes==null)
			return res;
		for (AbstractCircuitType abstractCircuitType : abstractCircuitTypes) {
			if(abstractCircuitType.getValue()!=null){
				res.put(abstractCircuitType.getValue().toUpperCase(), abstractCircuitType);
			}
		}
		return res;
	}
}
