package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class CoverPageInfo implements Serializable{
	
	private static final long serialVersionUID = -9128095539341397782L;
	
	private String documentRevision;
	private String issueDate;
	private String unit;
	private String subject;
	private String preparedByName;
	private String preparedByFunction;
	private String preparedByDate;
	private String reviewedByName;
	private String reviewedByFunction;
	private String reviewedByDate;
	private String approvedByName;
	private String approvededByFunction;
	private String approvededByDate;
	private List<Revision> revisionHistoryList;
	private String overview;
	private String objectives;
	private String inSequence;
	private String notes;
	private List<CreatorInfo> creatorInfos;
	
	private boolean isMW = false;
	
	public CoverPageInfo(){
		
	}

	public String getDocumentRevision() {
		return documentRevision;
	}

	public void setDocumentRevision(String documentRevision) {
		this.documentRevision = documentRevision;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getPreparedByName() {
		return preparedByName;
	}

	public void setPreparedByName(String preparedByName) {
		this.preparedByName = preparedByName;
	}

	public String getPreparedByFunction() {
		return preparedByFunction;
	}

	public void setPreparedByFunction(String preparedByFunction) {
		this.preparedByFunction = preparedByFunction;
	}

	public String getPreparedByDate() {
		return preparedByDate;
	}

	public void setPreparedByDate(String preparedByDate) {
		this.preparedByDate = preparedByDate;
	}

	public String getReviewedByName() {
		return reviewedByName;
	}

	public void setReviewedByName(String reviewedByName) {
		this.reviewedByName = reviewedByName;
	}

	public String getReviewedByFunction() {
		return reviewedByFunction;
	}

	public void setReviewedByFunction(String reviewedByFunction) {
		this.reviewedByFunction = reviewedByFunction;
	}

	public String getReviewedByDate() {
		return reviewedByDate;
	}

	public void setReviewedByDate(String reviewedByDate) {
		this.reviewedByDate = reviewedByDate;
	}

	public String getApprovedByName() {
		return approvedByName;
	}

	public void setApprovedByName(String approvedByName) {
		this.approvedByName = approvedByName;
	}

	public String getApprovedByFunction() {
		return approvededByFunction;
	}

	public void setApprovedByFunction(String approvededByFunction) {
		this.approvededByFunction = approvededByFunction;
	}

	public String getApprovedByDate() {
		return approvededByDate;
	}

	public void setApprovedByDate(String approvededByDate) {
		this.approvededByDate = approvededByDate;
	}

	public List<Revision> getRevisionHistoryList() {
		return revisionHistoryList;
	}

	public void setRevisionHistoryList(List<Revision> revisionHistoryList) {
		this.revisionHistoryList = revisionHistoryList;
	}

	public String getOverview() {
		return overview;
	}

	public void setOverview(String overview) {
		this.overview = overview;
	}

	public String getObjectives() {
		return objectives;
	}

	public void setObjectives(String objectives) {
		this.objectives = objectives;
	}

	public String getInSequence() {
		return inSequence;
	}

	public void setInSequence(String inSequence) {
		this.inSequence = inSequence;
	}
	
	
	public String getNotes() {
	    return notes;
    }

	public void setNotes(String notes) {
	    this.notes = notes;
    }

	public List<CreatorInfo> getCreatorInfos() {
		return creatorInfos;
	}

	public void setCreatorInfos(List<CreatorInfo> creatorInfos) {
		this.creatorInfos = creatorInfos;
	}


	public boolean isMW() {
	    return isMW;
    }

	public void setMW(boolean isMW) {
	    this.isMW = isMW;
    }
	
	/*@Transient
	public byte[] toByteArray(){
		return SerializationUtils.serialize(this);
	}

	@Transient
	public static CoverPageInfo fromByteArray(byte[] bytes){
		CoverPageInfo coverPageInfo= SerializationUtils.<CoverPageInfo>deserialize(bytes);
		fillCustomValues(coverPageInfo);
		return coverPageInfo;
	}
	*/
	private static void fillCustomValues(CoverPageInfo newCoverPageInfo) {
		
		if(newCoverPageInfo==null)
			return;
		
		SimpleDateFormat dateFormat = new SimpleDateFormat(CreatorInfo.DATE_FORMAT);
		if(newCoverPageInfo.getCreatorInfos()!=null){
			for (CreatorInfo creatorInfo : newCoverPageInfo.getCreatorInfos()) {
				if(CreatorInfo.DATE_ATTRIBUTE.equals(creatorInfo.getAttribute())){
					creatorInfo.setApproved(dateFormat.format(new Date()));
					creatorInfo.setPrepared(dateFormat.format(new Date()));
					creatorInfo.setReviewed(dateFormat.format(new Date()));
				}
			}
		}
		newCoverPageInfo.setIssueDate((dateFormat.format(new Date())));
	}
	
	public CoverPageInfo copyTo(CoverPageInfo info) {
		info.setDocumentRevision(getDocumentRevision());
		info.setIssueDate(getIssueDate());
		info.setUnit(getUnit());
		info.setSubject(getSubject());
		info.setPreparedByName(getPreparedByName());
		info.setPreparedByFunction(getPreparedByFunction());
		info.setPreparedByDate(getPreparedByDate());
		info.setReviewedByDate(getReviewedByDate());
		info.setReviewedByName(getReviewedByName());
		info.setReviewedByFunction(getReviewedByFunction());
		info.setApprovedByDate(getApprovedByDate());
		info.setApprovedByName(getApprovedByName());
		info.setApprovedByFunction(getApprovedByFunction());
		
		if(getRevisionHistoryList() != null)
		{
			info.setRevisionHistoryList(new ArrayList<Revision>());
			for(Revision revision : getRevisionHistoryList())
    			info.getRevisionHistoryList().add(revision.copyTo(new Revision()));	
		}
		
		info.setOverview(getOverview());
		info.setObjectives(getObjectives());
		info.setInSequence(getInSequence());
		info.setNotes(getNotes());
		
		if(getCreatorInfos() != null)
		{
			info.setCreatorInfos(new ArrayList<CreatorInfo>());
			for(CreatorInfo creatorInfo : getCreatorInfos())
				info.getCreatorInfos().add(creatorInfo.copyTo(new CreatorInfo()));
		}
		
		return info;
	}

}
