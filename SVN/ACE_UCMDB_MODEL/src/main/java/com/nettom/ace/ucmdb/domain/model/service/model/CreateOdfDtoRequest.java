package com.nettom.ace.ucmdb.domain.model.service.model;

import java.util.Date;

import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;

public class CreateOdfDtoRequest {
    private String id;
    private String name;
    private String siteObjectId;
    private OdfType odfType;
    private String parentId;
    private OspParentType parentType;
    private String versionName;
    private String userName;
    private String workArea;
    private Date work;
    private String workBy;
    private String code;
    private String code2;
    private String exchange;
    private String status;
    private String address;
    private String address2;
	
	
    
	public CreateOdfDtoRequest() {
		super();
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSiteObjectId() {
		return siteObjectId;
	}
	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}
	public OdfType getOdfType() {
		return odfType;
	}
	public void setOdfType(OdfType odfType) {
		this.odfType = odfType;
	}
	public String getParentId() {
		return parentId;
	}
	public void setParentId(String parentId) {
		this.parentId = parentId;
	}
	public OspParentType getParentType() {
		return parentType;
	}
	public void setParentType(OspParentType parentType) {
		this.parentType = parentType;
	}
	public String getVersionName() {
		return versionName;
	}
	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getWorkArea() {
		return workArea;
	}
	public void setWorkArea(String workArea) {
		this.workArea = workArea;
	}

	public Date getWork() {
		return work;
	}

	public void setWork(Date work) {
		this.work = work;
	}

	public String getWorkBy() {
		return workBy;
	}
	public void setWorkBy(String workBy) {
		this.workBy = workBy;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getCode2() {
		return code2;
	}
	public void setCode2(String code2) {
		this.code2 = code2;
	}
	public String getExchange() {
		return exchange;
	}
	public void setExchange(String exchange) {
		this.exchange = exchange;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}}
