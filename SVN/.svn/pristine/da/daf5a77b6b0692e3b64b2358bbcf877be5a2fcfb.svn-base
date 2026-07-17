package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool;

@Entity
public class ExtendedAccessList extends AccessList {

	private static final long serialVersionUID = 1L;

	private String protocol;
	private ComparisonTool srcCompareTool;
	private String srcPort;
	private Boolean destAny = false;
	private String destIp;
	private String destMask;
	private ComparisonTool destCompareTool;
	private String destPort;
	private String options;
	private String log;

	@Column(name = "protocol")
	public String getProtocol() {
		return protocol;
	}

	public void setProtocol(String protocol) {
		this.protocol = protocol;
	}

	@Column(name = "srccomparetool")
	@Enumerated(EnumType.STRING)
	public ComparisonTool getSrcCompareTool() {
		return srcCompareTool;
	}

	public void setSrcCompareTool(ComparisonTool srcCompareTool) {
		this.srcCompareTool = srcCompareTool;
	}

	@Column(name = "srcport")
	public String getSrcPort() {
		return srcPort;
	}

	public void setSrcPort(String srcPort) {
		this.srcPort = srcPort;
	}

	@Column(name = "destip")
	public String getDestIp() {
		return destIp;
	}

	public void setDestIp(String destIp) {
		this.destIp = destIp;
	}

	@Column(name = "destmask")
	public String getDestMask() {
		return destMask;
	}

	public void setDestMask(String destMask) {
		this.destMask = destMask;
	}

	@Column(name = "destcomparetool")
	@Enumerated(EnumType.STRING)
	public ComparisonTool getDestCompareTool() {
		return destCompareTool;
	}

	public void setDestCompareTool(ComparisonTool destCompareTool) {
		this.destCompareTool = destCompareTool;
	}

	@Column(name = "destport")
	public String getDestPort() {
		return destPort;
	}

	public void setDestPort(String destPort) {
		this.destPort = destPort;
	}

	@Column(name = "options")
	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	@Column(name = "log")
	public String getLog() {
		return log;
	}

	public void setLog(String log) {
		this.log = log;
	}

	@Column(name = "isdestany")
	public Boolean getDestAny() {
		return destAny;
	}

	public void setDestAny(Boolean isDestAny) {
		this.destAny = isDestAny;
	}

}
