package com.nettom.ace.ucmdb.domain.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.converter.LocalDateTimeConverter;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * @author radhami
 */
@MappedSuperclass
public abstract class Followed extends NepObject {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	protected LocalDateTime changedate;
	protected String changedby;
	protected String insertBy;
	protected String externalCode;
	protected LocalDateTime insertdate;
	protected LocalDateTime provisionedDate;
	protected String netStatus;
	protected String subNetStatus;
	
  
	public Followed(String id, String insertBy, LocalDateTime insertdate, String changedby,LocalDateTime changedate) {
		super(id);
		this.insertBy=insertBy;
		this.changedate = changedate;
		this.changedby = changedby;
		this.insertdate = insertdate;
	}
	
	public Followed(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate) {
		super(id);
		this.changedate = changedate;
		this.changedby = changedby;
		this.insertdate = insertdate;
	}
	
	public Followed(String id) {
		super(id);
	}
	
	public Followed() {
		// TODO Auto-generated constructor stub
	}
	 @Convert(converter = LocalDateTimeConverter.class)
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		return this.insertdate;
	}
	
	public void setInsertdate(LocalDateTime insertdate) {
		this.insertdate = insertdate;
	}
	
	@Column(name = "CHANGEDBY", length = 16)
	public String getChangedby() {
		return this.changedby;
	}
	
	public void setChangedby(String changedby) {
		this.changedby = changedby;
	}
	 @Convert(converter = LocalDateTimeConverter.class)
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return this.changedate;
	}
	
	public void setChangedate(LocalDateTime changedate) {
		this.changedate = changedate;
	}
	
	@Column(name = "INSERTEDBY", length = 16)
	public String getInsertBy() {
		return insertBy;
	}
	
	public void setInsertBy(String insertBy) {
		this.insertBy = insertBy;
	}
	
	@Column(name = "EXTERNAL_CODE", length = 16)
	public String getExternalCode() {
		return externalCode;
	}
	
	public void setExternalCode(String externalCode) {
		this.externalCode = externalCode;
	}
	
	@Column(name = "NET_STATUS")
	@XmlIDREF
	public String getNetStatus() {
		return netStatus;
	}
	
	
	public void setNetStatus(String netStatus) {
		this.netStatus = netStatus;
	}
	
	@Transient
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	
	
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		this.provisionedDate = provisionedDate;
	}
	
	@Transient
	public PointElementType getFollowedElmentType()
	{
		return null;
	}
	
	
	@Transient
	@XmlTransient
	public Serializable getHistoryObjectId() {
		return super.getHistoryObjectId();
	}
	
	
	@Transient
    protected static ArrayList<String> getUnnecessaryPropertyFollowed() {
	    ArrayList<String> retVal = new ArrayList<String>();
	    // FOLLOWED PROPERTIES
	    retVal.add("changedate".toLowerCase());
	    retVal.add("insertdate".toLowerCase());
	    retVal.add("changedby".toLowerCase());
	    retVal.add("insertedby".toLowerCase());
	    retVal.add("externalcode".toLowerCase());
	    retVal.add("netstatus".toLowerCase());
	    retVal.add("provisioneddate".toLowerCase());
	    retVal.add("catalog".toLowerCase());
	    retVal.add("catalogId".toLowerCase());
	    retVal.add("ComponentPer".toLowerCase());
	    retVal.add("subNetStatus".toLowerCase());
	    return retVal;
	}


	@Column(name = "SUBNETSTATUS")
	@XmlIDREF
	public String getSubNetStatus() {
		return subNetStatus;
	}

	public void setSubNetStatus(String subNetStatus) {
		this.subNetStatus = subNetStatus;
	}
	
	
	public void fillInsertDate(){
		
	}
	
	@Transient
	public void setFollowedAttributes(String userName,LocalDateTime date){
		if(userName!=null && date !=null){
			if(getInsertdate()==null){
				setInsertdate(date);
				setInsertBy(userName);
			}
			setChangedate(date);
			setChangedby(userName);
		}
	}
	
	@Transient
	public static <T extends Followed> Set<String> getIdsSet(Collection<T> followedElements) {
		
		Set<String> idsSet = new HashSet<>();
		if(followedElements != null)
		{
			idsSet = followedElements.stream().filter(element -> element != null && element.getId() != null).map(element -> element.getId()).collect(Collectors.toSet());
		}
		
		return idsSet;
	}
	
	@Transient
	public void copyFromFollowed(Followed srcObject){
		this.id=srcObject.getId();
		this.changedate = srcObject.getChangedate();
		this.changedby = srcObject.getChangedby();
		this.insertBy = srcObject.getInsertBy();
		this.insertdate = srcObject.getInsertdate();
	}

}