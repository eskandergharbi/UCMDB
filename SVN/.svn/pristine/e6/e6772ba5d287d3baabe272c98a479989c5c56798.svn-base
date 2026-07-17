package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import java.time.LocalDateTime;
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
import com.nettom.ace.ucmdb.domain.model.NetStatus;

@Entity
@Table(name = "FIXED_SERVICE_PROFILE")
public class FixedLineDataServiceProfile extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2359023131845002417L;
	
	public enum DataProfilType {
		ADSL, VDSL, SHDSL, GPON, GFAST, ADSL_VDSL
	}

	private String profileName;
	private DataProfilType profileType;
	private Float downstreamMinimumRate;
	private Float downstreamMaximumRate;
	private Float upstreamMinimumRate;
	private Float upstreamMaximumRate;
	
	private Boolean cirUnlimited = false;
	private Boolean cbsUnlimited = false;
	private Boolean pirUnlimited = false;
	private Boolean pbsUnlimited = false;
	private Boolean isStandard;
	private String Description;
	private Boolean disabled = false;
	private LocalDateTime startDate;
	private LocalDateTime endDate;
	private Boolean autoDiscovered = false;

	public FixedLineDataServiceProfile() {

	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	
	@Column(name = "PROFILE_NAME")
	public String getProfileName() {
		return profileName;
	}

	public void setProfileName(String profileName) {
		this.profileName = profileName;
	}

	@Column(name = "PROFILE_TYPE")
	@Enumerated(EnumType.STRING)
	public DataProfilType getProfileType() {
		return profileType;
	}

	public void setProfileType(DataProfilType profileType) {
		this.profileType = profileType;
	}
	@Column(name = "DS_MIN_RATE")
	public Float getDownstreamMinimumRate() {
		return downstreamMinimumRate;
	}

	public void setDownstreamMinimumRate(Float downstreamMinimumRate) {
		this.downstreamMinimumRate = downstreamMinimumRate;
	}
	

	@Column(name = "DS_MAX_RATE")
	public Float getDownstreamMaximumRate() {
		return downstreamMaximumRate;
	}

	public void setDownstreamMaximumRate(Float downstreamMaximumRate) {
		this.downstreamMaximumRate = downstreamMaximumRate;
	}

	@Column(name = "US_MIN_RATE")
	public Float getUpstreamMinimumRate() {
		return upstreamMinimumRate;
	}

	public void setUpstreamMinimumRate(Float upstreamMinimumRate) {
		this.upstreamMinimumRate = upstreamMinimumRate;
	}
	
   
	@Column(name = "US_MAX_RATE")
	public Float getUpstreamMaximumRate() {
		return upstreamMaximumRate;
	}

	public void setUpstreamMaximumRate(Float upstreamMaximumRate) {
		this.upstreamMaximumRate = upstreamMaximumRate;
	}

	@Column(name = "IS_STANDARD")
	public Boolean getIsStandard() {
		return isStandard;
	}

	@Transient
	public String getIsStandardMb() {
		if(isStandard) return "Yes";
		else return "No";
	}
	public void setIsStandard(Boolean isStandard) {
		this.isStandard = isStandard;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}

	@Column(name = "CIR_UNLIMITED")
	public Boolean getCirUnlimited() {
		return cirUnlimited;
	}

	public void setCirUnlimited(Boolean cirUlimited) {
		this.cirUnlimited = cirUlimited;
	}

	@Column(name = "CBS_UNLIMITED")
	public Boolean getCbsUnlimited() {
		return cbsUnlimited;
	}

	public void setCbsUnlimited(Boolean cbsUnlimited) {
		this.cbsUnlimited = cbsUnlimited;
	}

	@Column(name = "PIR_UNLIMITED")
	public Boolean getPirUnlimited() {
		return pirUnlimited;
	}

	public void setPirUnlimited(Boolean pirUnlimited) {
		this.pirUnlimited = pirUnlimited;
	}

	@Column(name = "PBS_UNLIMITED")
	public Boolean getPbsUnlimited() {
		return pbsUnlimited;
	}

	public void setPbsUnlimited(Boolean pbsUnlimited) {
		this.pbsUnlimited = pbsUnlimited;
	}

	@Column(name = "DISABLED")
	public Boolean getDisabled() {
		return disabled;
	}

	@Transient
	public String getDisabledMb() {
		if(disabled!=null && disabled) return "Yes";
		else return "No";
	}
	public void setDisabled(Boolean disabled) {
		this.disabled = disabled;
	}
	
	@Column(name = "START_DATE")
	public LocalDateTime getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDateTime startDate) {
		this.startDate = startDate;
	}

	@Column(name = "END_DATE")
	public LocalDateTime getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDateTime endDate) {
		this.endDate = endDate;
	}

	@Column(name = "AUTO_DISCOVERED")
	public Boolean isAutoDiscovered() {
		return autoDiscovered;
	}

	public void setAutoDiscovered(Boolean autoDiscovered) {
		this.autoDiscovered = autoDiscovered;
	}

	@Transient
	public static Set<String> getProfileNamesSetByUpperCase(
			List<FixedLineDataServiceProfile> fixedLineDataServiceProfiles) {
		Set<String> profileNames = new HashSet<String>();
		if (fixedLineDataServiceProfiles == null)
			return profileNames;
		for (FixedLineDataServiceProfile fixedLineDataServiceProfile : fixedLineDataServiceProfiles) {
			if (fixedLineDataServiceProfile.getProfileName() != null)
				profileNames.add(fixedLineDataServiceProfile.getProfileName().toUpperCase().trim());
		}
		return profileNames;
	}

	@Transient
	public String getKey() {
		StringBuffer keyBuffer = new StringBuffer();
		if (profileType == null)
			return "";
		else
			keyBuffer.append(profileType.toString());

		if (downstreamMaximumRate != null)
			keyBuffer.append(downstreamMaximumRate.toString());
		else if (getCirUnlimited() != null && getCirUnlimited())
			keyBuffer.append("CIR_UNLIMITED");

		if (downstreamMinimumRate != null)
			keyBuffer.append(downstreamMinimumRate.toString());
		else if (getCbsUnlimited() != null && getCbsUnlimited())
			keyBuffer.append("CBS_UNLIMITED");

		if (upstreamMaximumRate != null)
			keyBuffer.append(upstreamMaximumRate.toString());
		else if (getPirUnlimited() != null && getPirUnlimited())
			keyBuffer.append("PIR_UNLIMITED");

		if (upstreamMinimumRate != null)
			keyBuffer.append(upstreamMinimumRate.toString());
		else if (getPbsUnlimited() != null && getPbsUnlimited())
			keyBuffer.append("PBS_UNLIMITED");

		return keyBuffer.toString();
	}

	@Transient
	public static Set<String> getIdsSet(List<FixedLineDataServiceProfile> fixedLineDataServiceProfiles) {
		Set<String> fixedLineDataServiceProfilesIds = new HashSet<String>();
		if (fixedLineDataServiceProfiles == null)
			return fixedLineDataServiceProfilesIds;
		for (FixedLineDataServiceProfile lineDataServiceProfile : fixedLineDataServiceProfiles) {
			if (lineDataServiceProfile.getId() != null)
				fixedLineDataServiceProfilesIds.add(lineDataServiceProfile.getId());
		}
		return fixedLineDataServiceProfilesIds;
	}

	@Transient
	public static Map<String, String> getKeysByUpperProfileNameSet(
			List<FixedLineDataServiceProfile> fixedLineDataServiceProfiles) {
		Map<String, String> fixedLineDataServiceProfilesKeysByProfileNames = new HashMap<>();
		if (fixedLineDataServiceProfiles == null)
			return fixedLineDataServiceProfilesKeysByProfileNames;
		for (FixedLineDataServiceProfile lineDataServiceProfile : fixedLineDataServiceProfiles) {
			if (lineDataServiceProfile.getProfileName() != null && lineDataServiceProfile.getKey() != null)
				fixedLineDataServiceProfilesKeysByProfileNames
						.put(lineDataServiceProfile.getProfileName().toUpperCase(), lineDataServiceProfile.getKey());
		}
		return fixedLineDataServiceProfilesKeysByProfileNames;
	}

	@Override
	public String toString() {
		return profileName + "_" + profileType;
	}
	

	@Transient
	public NetStatus getInvNetStatus() {
		if(getNetStatus()==null) return null;
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatus());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatus(netStatus.getName());
		}
	}

	@Transient
 	public Float getUpstreamMinimumRateMb() {
		if(upstreamMinimumRate!=null)
		return upstreamMinimumRate / 1024;
		return null ;
	}

	@Transient
	public Float getDownstreamMaximumRateMb() {
		if(downstreamMaximumRate!=null)
			return downstreamMaximumRate / 1024;
			return null ;
	}
	
	@Transient
	public Float getDownstreamMinimumRateMb() {
		if(downstreamMinimumRate!=null)
			return downstreamMinimumRate / 1024;	
			return null ;		
	}
	
	@Transient
	public Float getUpstreamMaximumRateMb() {
		if(upstreamMaximumRate!=null)
			return upstreamMaximumRate / 1024;	
			return null ;
	}
	
	@Column(name = "INSERTDATE")
	@Override
	public LocalDateTime getInsertdate() {
		return insertdate;
	}
	
	@Override
	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}
}
