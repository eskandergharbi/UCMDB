package com.nettom.ace.ucmdb.domain.model.view.common.kpi;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.common.kpi.NepKqiTroubleTicket;
import com.nettom.ace.ucmdb.domain.model.common.kpi.NepKqiType;
import com.nettom.ace.ucmdb.domain.model.common.kpi.OperationalStatus;
import com.nettom.ace.ucmdb.domain.model.converter.LocalDateTimeConverter;

@Entity
@Table(name = "UCMDB_NEP_KQI_TROUBLE_TICKET_VW")
public class InvNepKqiTroubleTicket extends Followed {

	private static final long serialVersionUID = -1214672140350984304L;
	public final static String closedTicketUttStatus = "Closed";
	public final static String resolvedTicketUttStatus = "Resolved";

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

	private String domain;
	private String name;
	private OperationalStatus planningOperational;
	private NepKqiType kqiType;
	private Boolean openTicket;
	private String kqiLevel;
	private String assignmentTeam;
	private String buisnessRuleDescription;
	private String insertByKQI;
	private LocalDateTime insertdateKQI;
	private String changedbyKQI;

	public InvNepKqiTroubleTicket(String id, String ticketId, String uttStatus, String lastCommunicatedDescription,
			LocalDateTime lastUttUpdateDate, String uttPriority, String kqiTicketDetailsId, String affectedCi,
			String description, String attachment, String affectedElementType, Integer elementCount, Long nepTicketId,
			Boolean isAcknowledged, String failedAcknowledgeStatus) {
		this.id = id;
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
		this.nepTicketId = nepTicketId;
		this.isAcknowledged = isAcknowledged;
		this.failedAcknowledgeStatus = failedAcknowledgeStatus;
	}

	public InvNepKqiTroubleTicket() {

	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "KQI_TICKET_DETAILS")
	public String getKqiTicketDetailsId() {
		return kqiTicketDetailsId;
	}

	public void setKqiTicketDetailsId(String kqiTicketDetailsId) {
		this.kqiTicketDetailsId = kqiTicketDetailsId;
	}

	@Lob
	@Column(name = "ATTACHMENT")
	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	@PropertyUI(displayName = "KQI Domain", order = 0)
	@Column(name = "NEPKQI_DOMAIN")
	public String getDomain() {
		return domain;
	}

	public void setDomain(String domain) {
		this.domain = domain;
	}

	@PropertyUI(displayName = "KQI Name", order = 1)
	@Column(name = "NEPKQI_NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Planning/ Operational", order = 2)
	@Enumerated(EnumType.STRING)
	@Column(name = "NEPKQI_OPERATIONAL_STATUS")
	public OperationalStatus getPlanningOperational() {
		return planningOperational;
	}
	
	public void setPlanningOperational(OperationalStatus planningOperational) {
		this.planningOperational = planningOperational;
	}
	
	@PropertyUI(displayName = "KQI Type", order = 3)
	@Enumerated(EnumType.STRING)
	@Column(name = "NEPKQI_KQI_TYPE")
	public NepKqiType getKqiType() {
		return kqiType;
	}
	
	public void setKqiType(NepKqiType kqiType) {
		this.kqiType = kqiType;
	}
	
	@PropertyUI(displayName = "Open Ticket?", order = 4)
	@Column(name = "NEPKQI_OPEN_TICKET")
	public Boolean getOpenTicket() {
		return openTicket;
	}
	
	public void setOpenTicket(Boolean openTicket) {
		this.openTicket = openTicket;
	}
	
	@PropertyUI(displayName = "KQI Level", order = 5)
	@Column(name = "NEPKQI_KQI_LEVEL")
	public String getKqiLevel() {
		return kqiLevel;
	}
	
	public void setKqiLevel(String kqiLevel) {
		this.kqiLevel = kqiLevel;
	}
	
	@PropertyUI(displayName = "Assignment Team", order = 6)
	@Column(name = "NEPKQI_ASSIGNMENT_TEAM")
	public String getAssignmentTeam() {
		return assignmentTeam;
	}

	public void setAssignmentTeam(String assignmentTeam) {
		this.assignmentTeam = assignmentTeam;
	}
	
	@PropertyUI(displayName = "Business Rule Description", order = 7)
	@Column(name = "NEPKQI_BUISNESS_RULE_DESC")
	public String getBuisnessRuleDescription() {
		return buisnessRuleDescription;
	}
	
	public void setBuisnessRuleDescription(String buisnessRuleDescription) {
		this.buisnessRuleDescription = buisnessRuleDescription;
	}
	
	@PropertyUI(displayName = "KQI Created By", order = 8)
	@Column(name = "NEPKQI_INSERTEDBY", length = 16)
	public String getNepKQIInsertBy() {
		return insertByKQI;
	}
	
	public void setNepKQIInsertBy(String insertByKQI) {
		this.insertByKQI = insertByKQI;
	}
	
//	@PropertyUI(displayName = "KQI Creation Date", order = 9)
	@Convert(converter = LocalDateTimeConverter.class)
	@Column(name = "NEPKQI_INSERTDATE")
	public LocalDateTime getNepKQIInsertdate() {
		return insertdateKQI;
	}
	
	public void setNepKQIInsertdate(LocalDateTime insertdateKQI) {
		this.insertdateKQI = insertdateKQI;
	}
	
//	@PropertyUI(displayName = "KQI Last Change Date", order = 10)
	@Convert(converter = LocalDateTimeConverter.class)
	@Column(name = "NEPKQI_CHANGEDATE")
	public LocalDateTime getNepKQIChangedate() {
		return changedate;
	}
	
	public void setNepKQIChangedate(LocalDateTime changedate) {
		this.changedate = changedate;
	}
	
	@PropertyUI(displayName = "KQI Changed By", order = 11)
	@Column(name = "NEPKQI_CHANGEDBY", length = 16)
	public String getNepKQIChangedby() {
		return changedbyKQI;
	}
	
	public void setNepKQIChangedby(String changedbyKQI) {
		this.changedbyKQI = changedbyKQI;
	}
	
	@PropertyUI(displayName = "Ticket Creation Date", order = 12)
	@Column(name = "LAST_UTT_UPDATE_DATE")
	public LocalDateTime getLastUttUpdateDate() {
		return lastUttUpdateDate;
	}

	public void setLastUttUpdateDate(LocalDateTime lastUttUpdateDate) {
		this.lastUttUpdateDate = lastUttUpdateDate;
	}
	
	@PropertyUI(displayName = "Ticket UTT Status", order = 17)
	@Column(name = "UTT_STATUS")
	public String getUttStatus() {
		return uttStatus;
	}

	public void setUttStatus(String uttStatus) {
		this.uttStatus = uttStatus;
	}

	@PropertyUI(displayName = "Ticket Id", order = 18)
	@Column(name = "TICKET_ID")
	public String getTicketId() {
		return ticketId;
	}

	public void setTicketId(String ticketId) {
		this.ticketId = ticketId;
	}

	@PropertyUI(displayName = "KQI Last Communicated Description", order = 19)
	@Column(name = "LAST_COMMINICATED_DESC")
	public String getLastCommunicatedDescription() {
		return lastCommunicatedDescription;
	}

	public void setLastCommunicatedDescription(String lastCommunicatedDescription) {
		this.lastCommunicatedDescription = lastCommunicatedDescription;
	}

	@PropertyUI(displayName = "Priority in UTT", order = 20)
	@Column(name = "UTT_PRIORITY")
	public String getUttPriority() {
		return uttPriority;
	}

	public void setUttPriority(String uttPriority) {
		this.uttPriority = uttPriority;
	}

	@PropertyUI(displayName = "Affected CI", order = 21)
	@Column(name = "AFFECTED_CI")
	public String getAffectedCi() {
		return affectedCi;
	}

	public void setAffectedCi(String affectedCi) {
		this.affectedCi = affectedCi;
	}

	@PropertyUI(displayName = "Description", order = 22)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Element Count", order = 23)
	@Column(name = "ELEMENT_COUNT")
	public Integer getElementCount() {
		return elementCount;
	}

	public void setElementCount(Integer elementCount) {
		this.elementCount = elementCount;
	}

	@PropertyUI(displayName = "Affected Element Type", order = 24)
	@Column(name = "AFFECTED_ELEMENT_TYPE")
	public String getAffectedElementType() {
		return affectedElementType;
	}

	public void setAffectedElementType(String affectedElementType) {
		this.affectedElementType = affectedElementType;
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
	public static Map<String, List<NepKqiTroubleTicket>> getNepKqiTroubleTicketsByKqiId(
			List<NepKqiTroubleTicket> nepKqiTroubleTickets) {
		Map<String, List<NepKqiTroubleTicket>> res = new HashMap<String, List<NepKqiTroubleTicket>>();
		if (nepKqiTroubleTickets == null)
			return res;
		for (NepKqiTroubleTicket nepKqiTroubleTicket : nepKqiTroubleTickets) {
			if (nepKqiTroubleTicket.getKqiTicketDetailsId() != null) {
				if (!res.containsKey(nepKqiTroubleTicket.getKqiTicketDetailsId()))
					res.put(nepKqiTroubleTicket.getKqiTicketDetailsId(), new ArrayList<>());
				res.get(nepKqiTroubleTicket.getKqiTicketDetailsId()).add(nepKqiTroubleTicket);
			}
		}
		return res;
	}

}
