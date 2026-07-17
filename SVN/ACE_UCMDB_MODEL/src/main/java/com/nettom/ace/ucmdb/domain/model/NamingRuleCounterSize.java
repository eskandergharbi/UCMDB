package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "NAMING_RULE_COUNTER_SIZE")
public class NamingRuleCounterSize extends NepObject {

	private static final long serialVersionUID = 8554221084129500181L;
	public static Integer defaultCounterSize = 4;
	private PossibleNodeType nodeType;
	private Integer counterSize = defaultCounterSize;

	public NamingRuleCounterSize() {
		super();
	}

	public NamingRuleCounterSize(PossibleNodeType nodeType) {
		super();
		this.nodeType = nodeType;
	}

	public NamingRuleCounterSize(PossibleNodeType nodeType, Integer counterLength) {
		super();
		this.nodeType = nodeType;
		this.counterSize = counterLength;
	}

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String modelName) {
		this.id = modelName;
	}

	@Column(name = "NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "COUNTER_SIZE")
	public Integer getCounterSize() {
		return counterSize;
	}

	public void setCounterSize(Integer counterSize) {
		this.counterSize = counterSize;
	}
}