package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "TRAUBOARD_VW")
public class InvTrauBoard extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = -915587143697702710L;

	private Long aReqNbPcmChanBsfAlloc;
	private Long aReqNbPcmChanUsed;
	private Long aterCsReqNbpCmChanBsFalloc;
	private Long aterCsReqNbpCmChanUsed;
	private String nameWithInParent;
	private Long nb16KbPsAterCsChan100;
	private Long nb16KbPsAterCsChan95;
	private Long nb16KbPsAterCsChan98;
	private Long nbApcmChan100;
	private Long nbApcmChan95;
	private Long nbApcmChan98;
	private Long nbDropPedCalls100;
	private Long nbDropPedCalls95;
	private Long nbDropPedCalls98;
	private String trauId;
	private String trauBoardTypeId;
	private String mscId;
	private String bscPieceId;
	private String bscId;
	private Float aterCsMarginThreShold;
	private Float aMarginThreShold;
	private String elementNodeId;
 	private String bscName;
	
	@Id
	@Column(name = "TRAUBOARDID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "TRAU BOARD ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	
	@PropertyUI(displayName = "Trau Board Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@PropertyUI(displayName = "Trau Board Type", order = 2)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@PropertyUI(displayName = "Name Within Parent", order = 4)
	@Column(name = "NAMEWITHINPARENT", length = 100)
	public String getNameWithInParent() {
		return nameWithInParent;
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Status", order = 7)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	
	@Column(name = "BSC_NAME", length = 100)
	public String getBscName() {
		return bscName;
	}

	public void setBscName(String bscName) {
		this.bscName = bscName;
	}

	@Column(name = "ATERCSREQNBPCMCHANBSFALLOC", length = 100)
	public Long getAterCsReqNbpCmChanBsFalloc() {
		return aterCsReqNbpCmChanBsFalloc;
	}

	public void setAterCsReqNbpCmChanBsFalloc(Long aterCsReqNbpCmChanBsFalloc) {
		this.aterCsReqNbpCmChanBsFalloc = aterCsReqNbpCmChanBsFalloc;
	}
	
	
	public void setNameWithInParent(String nameWithInParent) {
		this.nameWithInParent = nameWithInParent;
	}
	
	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	
	public Long getaReqNbPcmChanBsfAlloc() {
		return aReqNbPcmChanBsfAlloc;
	}

	public void setaReqNbPcmChanBsfAlloc(Long aReqNbPcmChanBsfAlloc) {
		this.aReqNbPcmChanBsfAlloc = aReqNbPcmChanBsfAlloc;
	}

	public Long getaReqNbPcmChanUsed() {
		return aReqNbPcmChanUsed;
	}

	public void setaReqNbPcmChanUsed(Long aReqNbPcmChanUsed) {
		this.aReqNbPcmChanUsed = aReqNbPcmChanUsed;
	}

	

	public Long getAterCsReqNbpCmChanUsed() {
		return aterCsReqNbpCmChanUsed;
	}

	public void setAterCsReqNbpCmChanUsed(Long aterCsReqNbpCmChanUsed) {
		this.aterCsReqNbpCmChanUsed = aterCsReqNbpCmChanUsed;
	}


	public Long getNb16KbPsAterCsChan100() {
		return nb16KbPsAterCsChan100;
	}

	public void setNb16KbPsAterCsChan100(Long nb16KbPsAterCsChan100) {
		this.nb16KbPsAterCsChan100 = nb16KbPsAterCsChan100;
	}

	public Long getNb16KbPsAterCsChan95() {
		return nb16KbPsAterCsChan95;
	}

	public void setNb16KbPsAterCsChan95(Long nb16KbPsAterCsChan95) {
		this.nb16KbPsAterCsChan95 = nb16KbPsAterCsChan95;
	}

	public Long getNb16KbPsAterCsChan98() {
		return nb16KbPsAterCsChan98;
	}

	public void setNb16KbPsAterCsChan98(Long nb16KbPsAterCsChan98) {
		this.nb16KbPsAterCsChan98 = nb16KbPsAterCsChan98;
	}

	public Long getNbApcmChan100() {
		return nbApcmChan100;
	}

	public void setNbApcmChan100(Long nbApcmChan100) {
		this.nbApcmChan100 = nbApcmChan100;
	}

	public Long getNbApcmChan95() {
		return nbApcmChan95;
	}

	public void setNbApcmChan95(Long nbApcmChan95) {
		this.nbApcmChan95 = nbApcmChan95;
	}

	public Long getNbApcmChan98() {
		return nbApcmChan98;
	}

	public void setNbApcmChan98(Long nbApcmChan98) {
		this.nbApcmChan98 = nbApcmChan98;
	}

	public Long getNbDropPedCalls100() {
		return nbDropPedCalls100;
	}

	public void setNbDropPedCalls100(Long nbDropPedCalls100) {
		this.nbDropPedCalls100 = nbDropPedCalls100;
	}

	public Long getNbDropPedCalls95() {
		return nbDropPedCalls95;
	}

	public void setNbDropPedCalls95(Long nbDropPedCalls95) {
		this.nbDropPedCalls95 = nbDropPedCalls95;
	}

	public Long getNbDropPedCalls98() {
		return nbDropPedCalls98;
	}

	public void setNbDropPedCalls98(Long nbDropPedCalls98) {
		this.nbDropPedCalls98 = nbDropPedCalls98;
	}

	public String getTrauId() {
		return trauId;
	}

	public void setTrauId(String trauId) {
		this.trauId = trauId;
	}

	public String getTrauBoardTypeId() {
		return trauBoardTypeId;
	}

	public void setTrauBoardTypeId(String trauBoardTypeId) {
		this.trauBoardTypeId = trauBoardTypeId;
	}

	public String getMscId() {
		return mscId;
	}

	public void setMscId(String mscId) {
		this.mscId = mscId;
	}

	public String getBscPieceId() {
		return bscPieceId;
	}

	public void setBscPieceId(String bscPieceId) {
		this.bscPieceId = bscPieceId;
	}

	public String getBscId() {
		return bscId;
	}

	public void setBscId(String bscId) {
		this.bscId = bscId;
	}

	public Float getAterCsMarginThreShold() {
		return aterCsMarginThreShold;
	}

	public void setAterCsMarginThreShold(Float aterCsMarginThreShold) {
		this.aterCsMarginThreShold = aterCsMarginThreShold;
	}

	public Float getaMarginThreShold() {
		return aMarginThreShold;
	}

	public void setaMarginThreShold(Float aMarginThreShold) {
		this.aMarginThreShold = aMarginThreShold;
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
