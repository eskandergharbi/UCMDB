package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime; 

import javax.persistence.Column;
import javax.persistence.Entity; 
import javax.persistence.Id; 
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlIDREF;

import org.apache.commons.lang3.StringUtils;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Table(name = "FN_EXCHANGE")
@Entity
public class Exchange extends Followed implements IElementWithAdditionalInfo {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String area;
	private String code;
	private String name;
	private String exchType;
	private String system;
	private Integer capacity;
	private String slmc;
	private String division;
	private String warea;
	private String note;
	private String note2;
	private String note3;
	private String note4;
	private String note5;
	private String net;
	private String singord;
	private String motherExc;
	private String exchLoc;
	private String exchRegion;
	private String g3eFid;
	private String gfname;
	private String featureType;
	// private String governorate;
	// private String wilayat;
	// private String town;
	private String glat;
	private String glong;
	private String gdis;
	
	private String zone;
	private String company;
	
	private String site;
	private String versionId;
	private LocalDateTime installationDate;
	
	private String code2;
	private String jobState;
	
	//subscriber number ranges 
	private String fromSubNo;
	private String toSubNo;
	
	private String connectedExchanges;
	
	public Exchange() {
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "AREA", nullable = false, length = 16)
	public String getArea() {
		return this.area;
	}
	
	public void setArea(String area) {
		this.area = area;
	}
	
	@Column(name = "EXC", unique = true, nullable = false, length = 16)
	public String getCode() {
		return this.code;
	}
	
	public void setCode(String exc) {
		this.code = exc;
	}
	
	@Column(name = "NAME", length = 120)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "EXCH_TYPE", length = 60)
	public String getType() {
		return this.exchType;
	}
	
	public void setType(String exchType) {
		this.exchType = exchType;
	}
	
	@Column(name = "SYSTEM", length = 60)
	public String getSystem() {
		return this.system;
	}
	
	public void setSystem(String system) {
		this.system = system;
	}
	
	/*
	 * @Column(name = "INSTDATE", length = 7) public Date getInstdate() { return
	 * this.instdate; }
	 * 
	 * public void setInstdate(Date instdate) { this.instdate = instdate; }
	 */
	@Column(name = "CAPACITY", precision = 6, scale = 0)
	public Integer getCapacity() {
		return this.capacity;
	}
	
	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
	
	@Column(name = "SLMC", length = 32)
	public String getMsan() {
		return this.slmc;
	}
	
	public void setMsan(String slmc) {
		this.slmc = slmc;
	}
	
	@Column(name = "SECTION", length = 16)
	public String getDivision() {
		return this.division;
	}
	
	public void setDivision(String division) {
		this.division = division;
	}
	
	@Column(name = "WAREA", length = 16)
	public String getWorkArea() {
		return this.warea;
	}
	
	public void setWorkArea(String warea) {
		this.warea = warea;
	}
	
	@Column(name = "NOTE", length = 160)
	public String getNote1() {
		return this.note;
	}
	
	public void setNote1(String note) {
		this.note = note;
	}
	
	@Column(name = "NOTE2", length = 160)
	public String getNote2() {
		return this.note2;
	}
	
	public void setNote2(String note2) {
		this.note2 = note2;
	}
	
	@Column(name = "NOTE3", length = 160)
	public String getNote3() {
		return this.note3;
	}
	
	public void setNote3(String note3) {
		this.note3 = note3;
	}
	
	@Column(name = "NOTE4", length = 160)
	public String getNote4() {
		return this.note4;
	}
	
	public void setNote4(String note4) {
		this.note4 = note4;
	}
	
	@Column(name = "NOTE5", length = 160)
	public String getNote5() {
		return this.note5;
	}
	
	public void setNote5(String note5) {
		this.note5 = note5;
	}
	
	@Column(name = "NET", length = 4)
	public String getNetworkOrder() {
		return this.net;
	}
	
	public void setNetworkOrder(String net) {
		this.net = net;
	}
	
	@Column(name = "SINGORD", length = 4)
	public String getSingleOrder() {
		return this.singord;
	}
	
	public void setSingleOrder(String singord) {
		this.singord = singord;
	}
	
	@Column(name = "MOTHER_EXC", length = 16)
	public String getMotherExchange() {
		return this.motherExc;
	}
	
	public void setMotherExchange(String motherExc) {
		this.motherExc = motherExc;
	}
	
	@Column(name = "EXCH_LOC", length = 32)
	public String getExchangeLocation() {
		return this.exchLoc;
	}
	
	public void setExchangeLocation(String exchLoc) {
		this.exchLoc = exchLoc;
	}
	
	
	@Column(name = "EXCH_REGION", length = 8)
	public String getRegion() {
		return this.exchRegion;
	}
	
	public void setRegion(String exchRegion) {
		this.exchRegion = exchRegion;
	}
	
	
	@Column(name = "G3E_FID", length = 200)
	public String getG3eFid() {
		return this.g3eFid;
	}
	
	public void setG3eFid(String g3eFid) {
		this.g3eFid = g3eFid;
	}
	
	@Column(name = "GFNAME", length = 200)
	public String getGfname() {
		return this.gfname;
	}
	
	public void setGfname(String gfname) {
		this.gfname = gfname;
	}
	
	@Column(name = "FEATURE_TYPE", length = 200)
	public String getFeatureType() {
		return this.featureType;
	}
	
	public void setFeatureType(String featureType) {
		this.featureType = featureType;
	}
	
	/*
	 * @Column(name = "GOVERNORATE", length = 200) public String
	 * getGovernorate() { return this.governorate; }
	 * 
	 * public void setGovernorate(String governorate) { this.governorate =
	 * governorate; }
	 * 
	 * @Column(name = "WILAYAT", length = 200) public String getWilayat() {
	 * return this.wilayat; }
	 * 
	 * public void setWilayat(String wilayat) { this.wilayat = wilayat; }
	 * 
	 * @Column(name = "TOWN", length = 200) public String getTown() { return
	 * this.town; }
	 * 
	 * public void setTown(String town) { this.town = town; }
	 */
	/*
	@Column(name = "GLAT", length = 200)
	public String getGlat() {
		return this.glat;
	}
	
	public void setGlat(String glat) {
		this.glat = glat;
	}
	
	@Column(name = "GLONG", length = 200)
	public String getGlong() {
		return this.glong;
	}
	
	public void setGlong(String glong) {
		this.glong = glong;
	}
	*/
	@Column(name = "GDIS", length = 200)
	@XmlElement(nillable=true, required=true)
	public String getGdis() {
		return this.gdis;
	}
	
	public void setGdis(String gdis) {
		this.gdis = gdis;
	}
	
	@Column(name = "ZONE", length = 100)
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	@Column(name = "COMPANY", length = 100)
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	//@Column(name = "SITE_ID", length = 100)
	
	@Column(name = "SITE_ID")
	@XmlIDREF
	public String getSite() {
		return site;
	}
	
	public void setSite(String site) {
		this.site = site;
	}
	
	@Column(name = "VERSION_ID", length = 100)
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Override
	public String toString() {
		return getCode();
	}
	
	@Override
	@Transient
	public String getElementName() {
		return getCode();
	}
	
	@Override
	@Transient
	public String getElementId() {
		return getId();
	}
	
	@Column(name = "INSTALLATION_DATE")
	public LocalDateTime getInstallationDate() {
		return installationDate;
	}
	
	public void setInstallationDate(LocalDateTime installationDate) {
		this.installationDate = installationDate;
	}
	
	@Transient
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.Exchange;
	}
	
	@Column(name = "CODE2")
	public String getCode2() {
		return this.code2;
	}
	
	public void setCode2(String code2) {
		this.code2 = code2;
	}

	@Column(name = "JOB_STATE")
	@XmlElement(nillable=true, required=true)
	public String getJobState() {
		return jobState;
	}

	public void setJobState(String jobState) {
		this.jobState = jobState;
	}

	@Column(name = "FROM_SUB_NUMBER")
	public String getFromSubNo() {
		return fromSubNo;
	}

	public void setFromSubNo(String fromSubNo) {
		this.fromSubNo = fromSubNo;
	}

	@Column(name = "TO_SUB_NUMBER")
	public String getToSubNo() {
		return toSubNo;
	}

	public void setToSubNo(String toSubNo) {
		this.toSubNo = toSubNo;
	}

	@Column(name = "CONNECTED_EXCHANGES")
	public String getConnectedExchanges() {
		return connectedExchanges;
	}

	public void setConnectedExchanges(String connectedExchanges) {
		
		if(connectedExchanges != null && connectedExchanges.length() > 1000)
		{
			this.connectedExchanges = StringUtils.abbreviate(connectedExchanges, 1000);
		}
		else
		{
			this.connectedExchanges = connectedExchanges;
		}
	}
	
}
