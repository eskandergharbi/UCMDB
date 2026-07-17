package com.nettom.ace.ucmdb.domain.model.dto.failure;

/*
 * This is a DTO that carries info of affected links upon element failure
 */
public class AffectedLinksDto {
	private String linkNptName;
	private String linkType;
	private boolean isInternalLink;
	// "Directly Connected"- "Deduced from Service" - "Deduced from Topology"
	private String comment; 
	
	public AffectedLinksDto() {
	}

	public AffectedLinksDto(String linkNptName, String linkType, boolean isInternalLink, String comment) {
		super();
		this.linkNptName = linkNptName;
		this.linkType = linkType;
		this.isInternalLink = isInternalLink;
		this.comment = comment;
	}

	public String getLinkNptName() {
		return linkNptName;
	}

	public void setLinkNptName(String linkNptName) {
		this.linkNptName = linkNptName;
	}

	public String getLinkType() {
		return linkType;
	}

	public void setLinkType(String linkType) {
		this.linkType = linkType;
	}

	public boolean isInternalLink() {
		return isInternalLink;
	}

	public void setInternalLink(boolean isInternalLink) {
		this.isInternalLink = isInternalLink;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
}
