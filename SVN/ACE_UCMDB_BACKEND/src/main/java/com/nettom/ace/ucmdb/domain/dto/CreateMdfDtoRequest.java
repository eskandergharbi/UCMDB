package com.nettom.ace.ucmdb.domain.dto;


import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;



public class CreateMdfDtoRequest {
	private String id;
	private String name;
	private String siteObjectId;
	private String parentId;
	private OspParentType parentType;
	private String versionName;
	private CopperDistributionFrameType mdfType;
	private String userName;
	private String workArea;
	private LocalDateTime work;
	private String workBy;
	private String code;
	private String exchange;
	private String status;
	private String code2;

	public CreateMdfDtoRequest() {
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

	public CopperDistributionFrameType getMdfType() {
		return mdfType;
	}

	public void setMdfType(CopperDistributionFrameType mdfType) {
		this.mdfType = mdfType;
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

	public LocalDateTime getWork() {
		return work;
	}

	public void setWork(LocalDateTime work) {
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

	public String getCode2() {
		return code2;
	}

	public void setCode2(String code2) {
		this.code2 = code2;
	}

}
