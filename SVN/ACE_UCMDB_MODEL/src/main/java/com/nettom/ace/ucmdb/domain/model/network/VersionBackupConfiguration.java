package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "VERSIONBACKUPCONFIGURATION")
public class VersionBackupConfiguration extends NepObject {
	
	private static final long serialVersionUID = 1L;
	
	private String versionId;
	private boolean backupBeforeEmpty = false;
	private String srcPlanningVersionId;
	private Boolean backupIpam = false;
	private Boolean backupVlanMgmt = false;
	private Boolean backupVrfMgmt = false;
	private Boolean backupCustomView = false;
	private Boolean backupPassiveElement = true;
	private Boolean backupRdConnection = true;
	private Boolean backupCircuit = false;

	private SrcBackupVersion ipamSrcVersion = SrcBackupVersion.CURRENTVERSION;
	private SrcBackupVersion vlanMgmtSrcVersion = SrcBackupVersion.CURRENTVERSION;
	private SrcBackupVersion vrfMgmtSrcVersion = SrcBackupVersion.CURRENTVERSION;
	private SrcBackupVersion customViewSrcVersion = SrcBackupVersion.CURRENTVERSION;
	private SrcBackupVersion passiveElementSrcVersion = SrcBackupVersion.CURRENTVERSION;
	private SrcBackupVersion rdConnectionSrcVersion = SrcBackupVersion.CURRENTVERSION;
	private SrcBackupVersion circuitSrcVersion = SrcBackupVersion.CURRENTVERSION;
	
	public enum SrcBackupVersion {
		CURRENTVERSION, PLANNINGVERSION;
		
		@Override
		public String toString() {
			switch (this)
			{
				case CURRENTVERSION:
					return "Current Version";
				case PLANNINGVERSION:
					return "Planning Version";
				default:
					return "Current Version";
			}
		}
	}
	
	/** default constructor */
	public VersionBackupConfiguration() {
		super();
	}
	
	/** minimal constructor */
	public VersionBackupConfiguration(String id) {
		super(id);
	}
	
	/** default constructor */
	public VersionBackupConfiguration(String id, String versionId) {
		super(id);
		this.versionId = versionId;
	}
	
	@Id
	@Column(name = "versionBackupConfId")
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name="backupBeforeEmpty")
	public boolean isBackupBeforeEmpty() {
	    return backupBeforeEmpty;
    }

	public void setBackupBeforeEmpty(boolean backupBeforeEmpty) {
	    this.backupBeforeEmpty = backupBeforeEmpty;
    }

	@Column(name="srcPlanningVersionId")
	public String getSrcPlanningVersionId() {
	    return srcPlanningVersionId;
    }

	public void setSrcPlanningVersionId(String srcPlanningVersionId) {
	    this.srcPlanningVersionId = srcPlanningVersionId;
    }

	@Column(name = "backupIpam")
	public Boolean getBackupIpam() {
		return backupIpam;
	}

	public void setBackupIpam(Boolean backupIpam) {
		this.backupIpam = backupIpam;
	}

	@Column(name = "backupVlanMgmt")
	public Boolean getBackupVlanMgmt() {
		return backupVlanMgmt;
	}

	public void setBackupVlanMgmt(Boolean backupVlanMgmt) {
		this.backupVlanMgmt = backupVlanMgmt;
	}

	@Column(name = "backupVrfMgmt")
	public Boolean getBackupVrfMgmt() {
		return backupVrfMgmt;
	}

	public void setBackupVrfMgmt(Boolean backupVrfMgmt) {
		this.backupVrfMgmt = backupVrfMgmt;
	}

	@Column(name = "backupCustomView")
	public Boolean getBackupCustomView() {
		return backupCustomView;
	}

	public void setBackupCustomView(Boolean backupCustomView) {
		this.backupCustomView = backupCustomView;
	}

	@Column(name = "backupPassiveElement")
	public Boolean getBackupPassiveElement() {
		return backupPassiveElement;
	}

	public void setBackupPassiveElement(Boolean backupPassiveElement) {
		this.backupPassiveElement = backupPassiveElement;
	}

	@Column(name = "backupRdConnection")
	public Boolean getBackupRdConnection() {
		return backupRdConnection;
	}

	public void setBackupRdConnection(Boolean backupRdConnection) {
		this.backupRdConnection = backupRdConnection;
	}

	@Column(name = "backupCircuit")
	public Boolean getBackupCircuit() {
		return backupCircuit;
	}

	public void setBackupCircuit(Boolean backupCircuit) {
		this.backupCircuit = backupCircuit;
	}

	@Column(name = "ipamSrcVersion")
	public SrcBackupVersion getIpamSrcVersion() {
		return ipamSrcVersion;
	}

	public void setIpamSrcVersion(SrcBackupVersion ipamSrcVersion) {
		this.ipamSrcVersion = ipamSrcVersion;
	}

	@Column(name = "vlanMgmtSrcVersion")
	public SrcBackupVersion getVlanMgmtSrcVersion() {
		return vlanMgmtSrcVersion;
	}

	public void setVlanMgmtSrcVersion(SrcBackupVersion vlanMgmtSrcVersion) {
		this.vlanMgmtSrcVersion = vlanMgmtSrcVersion;
	}

	@Column(name = "vrfMgmtSrcVersion")
	public SrcBackupVersion getVrfMgmtSrcVersion() {
		return vrfMgmtSrcVersion;
	}

	public void setVrfMgmtSrcVersion(SrcBackupVersion vrfMgmtSrcVersion) {
		this.vrfMgmtSrcVersion = vrfMgmtSrcVersion;
	}

	@Column(name = "customViewSrcVersion")
	public SrcBackupVersion getCustomViewSrcVersion() {
		return customViewSrcVersion;
	}

	public void setCustomViewSrcVersion(SrcBackupVersion customViewSrcVersion) {
		this.customViewSrcVersion = customViewSrcVersion;
	}

	@Column(name = "passiveElementSrcVersion")
	public SrcBackupVersion getPassiveElementSrcVersion() {
		return passiveElementSrcVersion;
	}

	public void setPassiveElementSrcVersion(SrcBackupVersion passiveElementSrcVersion) {
		this.passiveElementSrcVersion = passiveElementSrcVersion;
	}

	@Column(name = "rdConnectionSrcVersion")
	public SrcBackupVersion getRdConnectionSrcVersion() {
		return rdConnectionSrcVersion;
	}

	public void setRdConnectionSrcVersion(SrcBackupVersion rdConnectionSrcVersion) {
		this.rdConnectionSrcVersion = rdConnectionSrcVersion;
	}

	@Column(name = "circuitSrcVersion")
	public SrcBackupVersion getCircuitSrcVersion() {
		return circuitSrcVersion;
	}

	public void setCircuitSrcVersion(SrcBackupVersion circuitSrcVersion) {
		this.circuitSrcVersion = circuitSrcVersion;
	}

	public void restoreDefaultValues() {
		srcPlanningVersionId = null;
		
		backupIpam = false;
		backupVlanMgmt = false;
		backupVrfMgmt = false;
		backupCustomView = false;
		backupPassiveElement = true;
		backupRdConnection = true;
		backupCircuit = false;
		
		ipamSrcVersion = SrcBackupVersion.CURRENTVERSION;
		vlanMgmtSrcVersion = SrcBackupVersion.CURRENTVERSION;
		vrfMgmtSrcVersion = SrcBackupVersion.CURRENTVERSION;
		customViewSrcVersion = SrcBackupVersion.CURRENTVERSION;
		passiveElementSrcVersion = SrcBackupVersion.CURRENTVERSION;
		rdConnectionSrcVersion = SrcBackupVersion.CURRENTVERSION;
		circuitSrcVersion = SrcBackupVersion.CURRENTVERSION;
	}
}
