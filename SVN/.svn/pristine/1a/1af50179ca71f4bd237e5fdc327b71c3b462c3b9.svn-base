package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "EXCHANGE_VW")
public class InvExchange extends Followed{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3456265457922144471L;
	private String name;
	private String area;
	private String code;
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
	private String glat;
	private String glong;
	private String gdis;
	
	private String zone;
	private String company;
	private String versionId;
	private LocalDateTime installationDate;
	
	private String code2;
	private String jobState;
	
	private String fromSubNo;
	private String toSubNo;
	
	private String connectedExchanges;
	private String siteId;
	private String   siteObjectId;
	private String siteName;
	private String netStatusName;
	
	@Id
	@Override
	@Column(name = "id")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "Area", order = 0)
	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	@PropertyUI(displayName = "Code", order = 1)
	@Column(name = "Exc")
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@PropertyUI(displayName = "Code2", order = 2)
	public String getCode2() {
		return code2;
	}
	
	@PropertyUI(displayName = "Name", order = 3)
	
	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}
	
	@PropertyUI(displayName = "Type", order = 4)
	@Column(name = "EXCH_TYPE")
	public String getExchType() {
		return exchType;
	}

	public void setExchType(String exchType) {
		this.exchType = exchType;
	}

	@PropertyUI(displayName = "System", order = 5)
	public String getSystem() {
		return system;
	}

	public void setSystem(String system) {
		this.system = system;
	}

	@PropertyUI(displayName = "Capacity", order = 6)
	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	@PropertyUI(displayName = "MSAN", order = 7)
	@Column(name = "SLMC")
	public String getSlmc() {
		return slmc;
	}

	public void setSlmc(String slmc) {
		this.slmc = slmc;
	}

	@PropertyUI(displayName = "Division", order = 7)
	@Column(name = "SECTION")
	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}

	@PropertyUI(displayName = "Work Area", order = 8)
	@Column(name = "WAREA")
	public String getWarea() {
		return warea;
	}

	public void setWarea(String warea) {
		this.warea = warea;
	}

	public String getNote() {
		return note;
	}

	@PropertyUI(displayName = "Note 1", order = 9)
	public void setNote(String note) {
		this.note = note;
	}

	@PropertyUI(displayName = "Note 2", order = 10)
	public String getNote2() {
		return note2;
	}

	public void setNote2(String note2) {
		this.note2 = note2;
	}

	@PropertyUI(displayName = "Note 3", order = 11)
	public String getNote3() {
		return note3;
	}

	public void setNote3(String note3) {
		this.note3 = note3;
	}

	@PropertyUI(displayName = "Note 4", order = 12)
	public String getNote4() {
		return note4;
	}

	public void setNote4(String note4) {
		this.note4 = note4;
	}

	@PropertyUI(displayName = "Note 5", order = 13)
	public String getNote5() {
		return note5;
	}

	public void setNote5(String note5) {
		this.note5 = note5;
	}

	@PropertyUI(displayName = "Network Order", order = 14)
	public String getNet() {
		return net;
	}

	public void setNet(String net) {
		this.net = net;
	}

	@PropertyUI(displayName = "Single Order", order = 15)
	@Column(name = "SINGORD")
	public String getSingord() {
		return singord;
	}

	public void setSingord(String singord) {
		this.singord = singord;
	}

	@PropertyUI(displayName = "Mother Exchange", order = 16)
	@Column(name = "MOTHER_EXC")
	public String getMotherExc() {
		return motherExc;
	}

	public void setMotherExc(String motherExc) {
		this.motherExc = motherExc;
	}

	@PropertyUI(displayName = "Location", order = 17)
	@Column(name = "EXCH_LOC")
	public String getExchLoc() {
		return exchLoc;
	}

	public void setExchLoc(String exchLoc) {
		this.exchLoc = exchLoc;
	}

	@PropertyUI(displayName = "Region", order = 18)
	@Column(name = "EXCH_REGION")
	public String getExchRegion() {
		return exchRegion;
	}

	public void setExchRegion(String exchRegion) {
		this.exchRegion = exchRegion;
	}

	@PropertyUI(displayName = "G3EFID", order = 19)
	@Column(name = "G3E_FID")
	public String getG3eFid() {
		return g3eFid;
	}

	public void setG3eFid(String g3eFid) {
		this.g3eFid = g3eFid;
	}

	@PropertyUI(displayName = "GFNAME", order = 20)
	public String getGfname() {
		return gfname;
	}

	public void setGfname(String gfname) {
		this.gfname = gfname;
	}

	@PropertyUI(displayName = "Feature Type", order = 21)
	@Column(name = "FEATURE_TYPE")
	public String getFeatureType() {
		return featureType;
	}

	public void setFeatureType(String featureType) {
		this.featureType = featureType;
	}

	@PropertyUI(displayName = "Latitude", order = 22)
	@Column(name = "GLAT")
	public String getGlat() {
		return glat;
	}

	public void setGlat(String glat) {
		this.glat = glat;
	}

	@PropertyUI(displayName = "Longitude", order = 23)
	@Column(name = "GLONG")
	public String getGlong() {
		return glong;
	}

	public void setGlong(String glong) {
		this.glong = glong;
	}

	@PropertyUI(displayName = "GDIS", order = 24)
	public String getGdis() {
		return gdis;
	}

	public void setGdis(String gdis) {
		this.gdis = gdis;
	}

	@PropertyUI(displayName = "Site ID", order = 25)
	@Column(name = "site_objectid")
	
	public String getSiteObjectId() {
		// TODO Auto-generated method stub
		return siteObjectId;
	}
	
	@PropertyUI(displayName = "Site Name", order = 26)
	@Column(name = "site_name")
	
	public String getSiteName() {
		// TODO Auto-generated method stub
		return siteName;
	}
	
	@PropertyUI(displayName = "Zone", order = 27)
	@Column(name = "zone_id")
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	@PropertyUI(displayName = "Status", order = 28)
	@Column(name = "NET_STATUS_NAME")

	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return netStatusName;
	}
	
	@PropertyUI(displayName = "Inserted By", order = 29)
	@Column(name = "INSERTEDBY")
	@Override
	public String getInsertBy() {
		// TODO Auto-generated method stub
		return super.getInsertBy();
	}
	
	@PropertyUI(displayName = "Changed By", order = 30)
	@Column(name = "CHANGEDBY")
	@Override
	public String getChangedby() {
		// TODO Auto-generated method stub
		return super.getChangedby();
	}
	
	@PropertyUI(displayName = "Company", order = 31)
	public String getCompany() {
		return company;
	}

	@PropertyUI(displayName = "Job State", order = 32)
	@Column(name = "JOB_STATE")
	public String getJobState() {
		return jobState;
	}
	
	@PropertyUI(displayName = "Connected Exchanges", order = 33)
	@Column(name = "CONNECTED_EXCHANGES")
	public String getConnectedExchanges() {
		return connectedExchanges;
	}

	public void setConnectedExchanges(String connectedExchanges) {
		this.connectedExchanges = connectedExchanges;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "INSTALLATION_DATE")
	public LocalDateTime getInstallationDate() {
		return installationDate;
	}

	public void setInstallationDate(LocalDateTime installationDate) {
		this.installationDate = installationDate;
	}

	

	public void setCode2(String code2) {
		this.code2 = code2;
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

	@Override
	public LocalDateTime getInsertdate() {
		// TODO Auto-generated method stub
		return super.getInsertdate();
	}
	
	@Override
	public LocalDateTime getChangedate() {
		// TODO Auto-generated method stub
		return super.getChangedate();
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	@Column(name = "SITE_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	@Transient
	public InvSite getInvSite() {
		InvSite invSite = new InvSite();
		invSite.setId(getSiteId());
		invSite.setObjectId(getSiteObjectId());
		invSite.setName(getSiteName());
		return invSite;
	}

	public void setInvSite(InvSite invSite) {
		if (invSite != null) {
			setSiteId(invSite.getId());
			setSiteObjectId(invSite.getObjectId());
			setSiteName(invSite.getName());
			
		}
	}
	@Transient
	public NetStatus getInvNetStatus() {
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}
	
}
