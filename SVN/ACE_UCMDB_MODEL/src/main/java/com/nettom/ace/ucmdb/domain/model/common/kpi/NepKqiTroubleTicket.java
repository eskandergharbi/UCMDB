package com.nettom.ace.ucmdb.domain.model.common.kpi;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "NEP_KQI_TROUBLE_TICKET")
public class NepKqiTroubleTicket extends Followed{
	private static final long serialVersionUID = -1214672140350984304L;
	public final static String closedTicketUttStatus ="Closed";
	public final static String resolvedTicketUttStatus ="Resolved";
	
	private String ticketId;
	private String uttStatus;
	private String lastCommunicatedDescription;
	private LocalDateTime lastUttUpdateDate;
	private String uttPriority;
	private String kqiTicketDetailsId;

	private String affectedCi;
	private String description;
	private String attachment;
	private String affectedElementType;
	private Integer elementCount;
	private Long nepTicketId;
	
	private Boolean isAcknowledged;
	private String failedAcknowledgeStatus;

	public NepKqiTroubleTicket(String id,
			String ticketId, String uttStatus, String lastCommunicatedDescription, LocalDateTime lastUttUpdateDate,
			String uttPriority, String kqiTicketDetailsId, String affectedCi, String description, String attachment,
			String affectedElementType, Integer elementCount,Long nepTicketId,Boolean isAcknowledged,String failedAcknowledgeStatus) {
		this.id=id;
		this.ticketId = ticketId;
		this.uttStatus = uttStatus;
		this.lastCommunicatedDescription = lastCommunicatedDescription;
		this.lastUttUpdateDate = lastUttUpdateDate;
		this.uttPriority = uttPriority;
		this.kqiTicketDetailsId = kqiTicketDetailsId;
		this.affectedCi = affectedCi;
		this.description = description;
		this.attachment = attachment;
		this.affectedElementType = affectedElementType;
		this.elementCount = elementCount;
		this.nepTicketId=nepTicketId;
		this.isAcknowledged=isAcknowledged;
		this.failedAcknowledgeStatus=failedAcknowledgeStatus;
	}
	public NepKqiTroubleTicket(){
		
	}
	
	@Id
	public String getId(){
		return id;
	}
	
	@Column(name = "TICKET_ID")
	public String getTicketId() {
		return ticketId;
	}
	public void setTicketId(String ticketId) {
		this.ticketId = ticketId;
	}
	
	@Column(name = "UTT_STATUS")
	public String getUttStatus() {
		return uttStatus;
	}
	public void setUttStatus(String uttStatus) {
		this.uttStatus = uttStatus;
	}
	
	@Column(name = "LAST_COMMINICATED_DESC")
	public String getLastCommunicatedDescription() {
		return lastCommunicatedDescription;
	}
	public void setLastCommunicatedDescription(String lastCommunicatedDescription) {
		this.lastCommunicatedDescription = lastCommunicatedDescription;
	}
	
	@Column(name = "LAST_UTT_UPDATE_DATE")
	public LocalDateTime getLastUttUpdateDate() {
		return lastUttUpdateDate;
	}
	public void setLastUttUpdateDate(LocalDateTime lastUttUpdateDate) {
		this.lastUttUpdateDate = lastUttUpdateDate;
	}

	@Column(name = "UTT_PRIORITY")
	public String getUttPriority() {
		return uttPriority;
	}
	public void setUttPriority(String uttPriority) {
		this.uttPriority = uttPriority;
	}
	
	@Column(name = "KQI_TICKET_DETAILS")
	public String getKqiTicketDetailsId() {
		return kqiTicketDetailsId;
	}
	public void setKqiTicketDetailsId(String kqiTicketDetailsId) {
		this.kqiTicketDetailsId = kqiTicketDetailsId;
	}
	
 	@Column(name = "AFFECTED_CI")
	public String getAffectedCi() {
		return affectedCi;
	}
	public void setAffectedCi(String affectedCi) {
		this.affectedCi = affectedCi;
	}
	
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	@Lob
	@Column(name = "ATTACHMENT")
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
	
	@Column(name = "AFFECTED_ELEMENT_TYPE")
	public String getAffectedElementType() {
		return affectedElementType;
	}
	public void setAffectedElementType(String affectedElementType) {
		this.affectedElementType = affectedElementType;
	}
	
	@Column(name = "ELEMENT_COUNT")
	public Integer getElementCount() {
		return elementCount;
	}
	public void setElementCount(Integer elementCount) {
		this.elementCount = elementCount;
	}
	
	@Column(name = "NEP_TICKET_ID")
	public Long getNepTicketId() {
		return nepTicketId;
	}
	public void setNepTicketId(Long nepTicketId) {
		this.nepTicketId = nepTicketId;
	}
	
	@Column(name = "IS_ACKNOWLEDGED")
	public Boolean getIsAcknowledged() {
		return isAcknowledged;
	}
	public void setIsAcknowledged(Boolean isAcknowledged) {
		this.isAcknowledged = isAcknowledged;
	}
	
	@Column(name = "FAILED_ACKNOWLEDGE_STATUS")
	public String getFailedAcknowledgeStatus() {
		return failedAcknowledgeStatus;
	}
	public void setFailedAcknowledgeStatus(String failedAcknowledgeStatus) {
		this.failedAcknowledgeStatus = failedAcknowledgeStatus;
	}
	@Transient
	public static Map<String, List<NepKqiTroubleTicket>> getNepKqiTroubleTicketsByKqiId(List<NepKqiTroubleTicket> nepKqiTroubleTickets){
		Map<String,List<NepKqiTroubleTicket>> res = new HashMap<String,List<NepKqiTroubleTicket>>();
		if(nepKqiTroubleTickets==null)
			return res;
		for (NepKqiTroubleTicket nepKqiTroubleTicket : nepKqiTroubleTickets) {
			if(nepKqiTroubleTicket.getKqiTicketDetailsId()!=null){
				if(!res.containsKey(nepKqiTroubleTicket.getKqiTicketDetailsId()))
					res.put(nepKqiTroubleTicket.getKqiTicketDetailsId(), new ArrayList<>());
				res.get(nepKqiTroubleTicket.getKqiTicketDetailsId()).add(nepKqiTroubleTicket);
			}
		}
		return res;
	}
	

}
