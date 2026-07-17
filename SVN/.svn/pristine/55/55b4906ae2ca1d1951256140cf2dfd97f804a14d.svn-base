package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "NAMINGRULES")
public class NamingRules extends NepObject {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	public static final String separator = "_";

	private PossibleNodeType nodeType;
	private String nameRule;
	private String equipmentModel;
	private Integer counterLength = 1;

	public NamingRules() {
		super();
	}

	public NamingRules(String id) {
		super(id);
	}

	@Id
	@Column(name = "NAMINGRULESID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String modelName) {
		this.id = modelName;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "NODE_TYPE")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "NAMERULE")
	public String getNameRule() {
		return nameRule;
	}

	public void setNameRule(String name) {
		this.nameRule = name;
	}

	@Column(name = "EQUIPMENTMODEL")
	public String getEquipmentModel() {
		return equipmentModel;
	}

	public void setEquipmentModel(String equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

	@Column(name = "counterLength")
	public Integer getCounterLength() {
		return counterLength;
	}

	public void setCounterLength(Integer counterLength) {
		this.counterLength = counterLength;
	}

	@Transient
	public String getKey() {
		return getKey(nodeType, equipmentModel);
	}

	public static String getKey(PossibleNodeType neType, String model) {
		String key = "";
		if (neType != null)
			key += neType.name() + separator;
		key += model;
		return key;
	}
}