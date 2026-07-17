package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 */

@Entity
@Table(name = "COPPER_PAIR")
public class CopperPair extends TubePair<CopperSubUnit> implements Comparable<CopperPair> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private String versionId;
	private String cableTube;
	private String trLinkId;
	
	// Constructors
	
	/** default constructor */
	public CopperPair() {
	}
	
	/** minimal constructor */
	public CopperPair(String id) {
		this.id = id;
	}
	
	/** full constructor */
	public CopperPair(String id, String copperSubUnit, String name, String colorStr, String operationalstatus, String info) {
		this.id = id;
		this.cableTube = copperSubUnit;
		this.name = name;
		this.colorStr = colorStr;
		this.operationalStatus = operationalstatus;
		this.info = info;
		
	}
	
	// Property accessors
	@Id
	@Column(name = "id", unique = true, nullable = false, length = 100)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	
	@Column(name = "subunitid")
	@XmlIDREF
	public String getCableTube() {
		return this.cableTube;
	}
	
	public void setCableTube(String cableTube) {
		this.cableTube = cableTube;
	}
	
	@Column(name = "name")
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "colorstr")
	public String getColorStr() {
		return this.colorStr;
	}
	
	public void setColorStr(String colorstr) {
		this.colorStr = colorstr;
	}
	
	@Column(name = "operationalstatus")
	public String getOperationalStatus() {
		return this.operationalStatus;
	}
	
	public void setOperationalStatus(String operationalStatus) {
		this.operationalStatus = operationalStatus;
	}
	
	@Column(name = "info")
	public String getInfo() {
		return this.info;
	}
	
	public void setInfo(String info) {
		this.info = info;
	}
	
	@Override
	public String toString() {
		return getDescription();
	}
	
	@Override
	public int compareTo(CopperPair o) {
		if(o != null && o.getName() != null && this.getName() != null)
		{
			return this._compareNames(getName(), o.getName());
		}
		return 0;
	}
	
	private int _compareNames(String name1, String name2) {
		if(name1 != null && name2 != null)
		{
			String nb1 = name1.substring(name1.lastIndexOf("_") + 1, name1.length());
			String nb2 = name2.substring(name2.lastIndexOf("_") + 1, name2.length());
			try
			{
				Integer number1 = Integer.parseInt(nb1.trim());
				Integer number2 = Integer.parseInt(nb2.trim());
				
				if(number1 == number2)
					return 0;
				else if(number1 < number2)
					return -1;
				else
					return 1;
			}
			catch(Exception e)
			{
				
			}
		}
		return 0;
	}
	
	@Transient
	public String getDescription() {
		String description = "";
		if(cableTube != null)
		{
			/*if(cableTube.getCable() != null)
			{
				description = cableTube.getCable().getName() + "_" + cableTube.getName() + "_" + name;
			}*/
		}
		return description;
	}
	
	@Transient
	public String getCopperCable() {
		
		if(getCableTube() != null)
			return getCableTube()/*.getCable()*/;
		return null;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "TRLINKID")
	public String getTrLinkId() {
		return trLinkId;
	}

	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}

	@Transient
	public OspConnectionNodeType getConnectionNodeType() {
		return OspConnectionNodeType.CopperPair;
	}
	
	@Override
	@Transient
	public String getConnectionDescription() {
		return getDescription();
	}

	@Override
	public void setCableTube(CopperSubUnit cableTube) {
		// TODO Auto-generated method stub
		
	}
}
