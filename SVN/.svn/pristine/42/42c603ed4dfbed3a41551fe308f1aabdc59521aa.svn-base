package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Lob;
import javax.persistence.MappedSuperclass;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@MappedSuperclass
public class RoutingProtocol extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	protected String nodeId;
	protected PossibleNodeType nodeType;
	protected String dumpsScript;
	
	/** Default Constructor */
	public RoutingProtocol() {
		super();
	}
	
	/** Minimal Constructor */
	public RoutingProtocol(String id) {
		super(id);
	}

	public RoutingProtocol(String nodeId, PossibleNodeType nodeType) {
		this.nodeId = nodeId;
		this.nodeType = nodeType;
	}
	
	@Column(name = "DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}
	
	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}
}
