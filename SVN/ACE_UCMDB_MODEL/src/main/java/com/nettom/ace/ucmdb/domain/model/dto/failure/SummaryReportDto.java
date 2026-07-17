package com.nettom.ace.ucmdb.domain.model.dto.failure;

// This class is a DTO for the summary report for failure impact analysis of an element
public class SummaryReportDto {
	String nodeType;
	Integer affectedTrafficsCount;

	public SummaryReportDto() {
	}

	public SummaryReportDto(String nodeType, Integer affectedTrafficsCount) {
		super();
		this.nodeType = nodeType;
		this.affectedTrafficsCount = affectedTrafficsCount;
	}

	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	public Integer getAffectedTrafficsCount() {
		return affectedTrafficsCount;
	}

	public void setAffectedTrafficsCount(Integer affectedTrafficsCount) {
		this.affectedTrafficsCount = affectedTrafficsCount;
	}
}
