package com.nettom.ace.ucmdb.domain.model.common.kpi;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
 
@Entity
@Table(name = "NEP_KQI")
public class NepKqi extends Followed{
	private static final long serialVersionUID = 1L;
	
	private NepKqiClassification kqiClassification;
	private NepKqiCategory kqiCategory;
	private String netype;
	private String domain;
	private String name;
	private String displayName;
	private OperationalStatus planningOperational;
	private NepKqiType kqiType;
	private Boolean openTicket;
	private String kqiLevel;
	private String buisnessRuleDescription;	
	private NepKqiBehavior kqiBehavior;
	private String affectedCI;
	private NepKqiDescriptionTemplate descriptionTemplate;
	private String assignmentTeam;
	private String email;
	
	public NepKqi(){
		
	}

	@Id
	public String getId(){
		return id;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "KQI_CLASSIFICATION")
	public NepKqiClassification getKqiClassification() {
		return kqiClassification;
	}

	public void setKqiClassification(NepKqiClassification kqiClassification) {
		this.kqiClassification = kqiClassification;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "KQI_CATEGORY")
	public NepKqiCategory getKqiCategory() {
		return kqiCategory;
	}

	public void setKqiCategory(NepKqiCategory kqiCategory) {
		this.kqiCategory = kqiCategory;
	}

	@Column(name = "NE_TYPE")
	public String getNetype() {
		return netype;
	}
	
	@Transient
	public Set<String> getNeTypes(){
		if(netype!=null && netype.contains(",")){
			return new HashSet<>(Arrays.asList(netype.split(",")));	
		}
		return new HashSet<>(Arrays.asList(netype));
	}

	public void setNetype(String netype) {
		this.netype = netype;
	}

	@Column(name = "DOMAIN")
	public String getDomain() {
		return domain;
	}
	public void setDomain(String domain) {
		this.domain = domain;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Column(name = "DISPLAY_NAME")
	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "OPERATIONAL_STATUS")
	public OperationalStatus getPlanningOperational() {
		return planningOperational;
	}
	public void setPlanningOperational(OperationalStatus planningOperational) {
		this.planningOperational = planningOperational;
	}
	@Enumerated(EnumType.STRING)
	@Column(name = "KQI_TYPE")
	public NepKqiType getKqiType() {
		return kqiType;
	}
	public void setKqiType(NepKqiType kqiType) {
		this.kqiType = kqiType;
	}
	
	@Column(name = "OPEN_TICKET")
	public Boolean getOpenTicket() {
		return openTicket;
	}
	public void setOpenTicket(Boolean openTicket) {
		this.openTicket = openTicket;
	}
	@Column(name = "KQI_LEVEL")
	public String getKqiLevel() {
		return kqiLevel;
	}
	public void setKqiLevel(String kqiLevel) {
		this.kqiLevel = kqiLevel;
	}
	
	@Column(name = "BUISNESS_RULE_DESC")
	public String getBuisnessRuleDescription() {
		return buisnessRuleDescription;
	}
	public void setBuisnessRuleDescription(String buisnessRuleDescription) {
		this.buisnessRuleDescription = buisnessRuleDescription;
	}

	@Column(name = "KQI_BEHAVIOR")
	@Enumerated(EnumType.STRING)
	public NepKqiBehavior getKqiBehavior() {
		return kqiBehavior;
	}

	public void setKqiBehavior(NepKqiBehavior kqiBehavior) {
		this.kqiBehavior = kqiBehavior;
	}

	@Column(name = "AFFECTED_CI")
	public String getAffectedCI() {
		return affectedCI;
	}

	public void setAffectedCI(String affectedCI) {
		this.affectedCI = affectedCI;
	}


	@Column(name = "DESCRIPTION_TEMPLATE")
	@Enumerated(EnumType.STRING)
	public NepKqiDescriptionTemplate getDescriptionTemplate() {
		return descriptionTemplate;
	}

	public void setDescriptionTemplate(NepKqiDescriptionTemplate descriptionTemplate) {
		this.descriptionTemplate = descriptionTemplate;
	}

	@Column(name = "ASSIGNMENT_TEAM")
	public String getAssignmentTeam() {
		return assignmentTeam;
	}

	public void setAssignmentTeam(String assignmentTeam) {
		this.assignmentTeam = assignmentTeam;
	}
	
	@Column(name = "EMAIL")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Transient
	public static Map<String, NepKqi> getNepKqiByKqiId(List <NepKqi> nepKqis){
		Map <String,NepKqi> res = new HashMap<String, NepKqi>(); 
		if(nepKqis == null)
			return res;
		for(NepKqi nepKqi:nepKqis){
			if(nepKqi != null && nepKqi.getId() !=null && !nepKqi.getId().isEmpty())
				res.put(nepKqi.getId(), nepKqi);
		}
		
		return res;
	}
}
