package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.EntryWithObjectId;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "TRX")
public class Trx extends Followed
		implements NptObject<Trx>, IElementWithAdditionalInfo, IElementWithName, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String gsmcell;
	private String name;
	private String objectId;

	private String chanType1;
	private String chanType2;
	private String chanType3;
	private String chanType4;
	private String chanType5;
	private String chanType6;
	private String chanType7;
	private String chanType8;
	private Boolean halfRateSupported;
	private Boolean hopping;
	private String trxType;
	// private Long arfcn;
	private Integer maio;
	private String elementNodeId;

	public static final String FIXED_GPRS = "Fixed-GPRS";
	public static final String SHARED_GPRS = "Shared-GPRS";
	public static final String SDCCH = "SDCCH";
	public static final String BCCH = "BCCH";
	public static final String EXTENDED_BCCH = "Extended BCCH";
	public static final String TCH = "TCH";
	public static final String TCH_DYNAMIC = "TCH (Dynamic)";
	public static final String TCHFR = "TCHFR";
	public static final String TCHHR = "TCHHR";
	public static final String PDCH = "PDCH";
	public static final String NONE = "none";
	
	private transient Map<String, TrxArfcn> arfcnMap = new TreeMap<String, TrxArfcn>();
	private Collection<Integer> arfcns = new ArrayList<Integer>();

	// Constructors

	/** default constructor */
	public Trx() {
	}

	/** minimal constructor */
	public Trx(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "TrxID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "CellID")
	@XmlIDREF
	public String getGsmcell() {
		return this.gsmcell;
	}

	public void setGsmcell(String gsmcell) {
		this.gsmcell = gsmcell;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	 public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	 public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "ChanType1")
	public String getChanType1() {
		return chanType1;
	}

	 public void setChanType1(String chanType1) {
		this.chanType1 = chanType1;
	}

	@Column(name = "ChanType2")
	public String getChanType2() {
		return chanType2;
	}

	 public void setChanType2(String chanType2) {
		this.chanType2 = chanType2;
	}

	@Column(name = "ChanType3")
	public String getChanType3() {
		return chanType3;
	}

	 public void setChanType3(String chanType3) {
		this.chanType3 = chanType3;
	}

	@Column(name = "ChanType4")
	public String getChanType4() {
		return chanType4;
	}

	 public void setChanType4(String chanType4) {
		this.chanType4 = chanType4;
	}

	@Column(name = "ChanType5")
	public String getChanType5() {
		return chanType5;
	}

	 public void setChanType5(String chanType5) {
		this.chanType5 = chanType5;
	}

	@Column(name = "ChanType6")
	public String getChanType6() {
		return chanType6;
	}
 public void setChanType6(String chanType6) {
		this.chanType6 = chanType6;
	}

	@Column(name = "ChanType7")
	public String getChanType7() {
		return chanType7;
	}

	 public void setChanType7(String chanType7) {
		this.chanType7 = chanType7;
	}

	@Column(name = "ChanType8")
	public String getChanType8() {
		return chanType8;
	}
 public void setChanType8(String chanType8) {
		this.chanType8 = chanType8;
	}

	@Column(name = "HalfRateSupported")
	public Boolean isHalfRateSupported() {
		return halfRateSupported;
	}

	 public void setHalfRateSupported(Boolean halfRateSupported) {
		this.halfRateSupported = halfRateSupported;
	}

	@Column(name = "Hopping")
	public Boolean getHopping() {
		return hopping;
	}

	public void setHopping(Boolean hopping) {
		this.hopping = hopping;
	}

	@Column(name = "TrxType")
	public String getTrxType() {
		return trxType;
	}

	 public void setTrxType(String trxType) {
		this.trxType = trxType;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

//	@Column(name = "ARFCN")
//	public Long getArfcn() {
//		return arfcn;
//	}
//
//	public void setArfcn(Long arfcn) {
//		this.arfcn = arfcn;
//	}

	@Column(name = "maio")
	public Integer getMaio() {
		return maio;
	}

	 public void setMaio(Integer maio) {
		this.maio = maio;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.Trx;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

 	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	// ***************** Functions from Bean

	@Transient
	@XmlTransient
	public String getGsmCell() {
		return getGsmcell();
	}

	public void setGsmCell(String gsmCell) {
		setGsmcell(gsmCell);
	}

	@Transient
	public long getNbPDCH() {

		long nbAssignedPdch = 0;

		if (getChanType1() != null && (getChanType1().equals(FIXED_GPRS) || getChanType1().equals(SHARED_GPRS)
				|| getChanType1().equals(PDCH)))
			nbAssignedPdch++;

		if (getChanType2() != null && ((getChanType2().equals(FIXED_GPRS))
				|| (getChanType2().equals(SHARED_GPRS) || getChanType2().equals(PDCH))))
			nbAssignedPdch++;

		if (getChanType3() != null && ((getChanType3().equals(FIXED_GPRS)) || (getChanType3().equals(SHARED_GPRS))
				|| getChanType3().equals(PDCH)))
			nbAssignedPdch++;

		if (getChanType4() != null && ((getChanType4().equals(FIXED_GPRS)) || (getChanType4().equals(SHARED_GPRS))
				|| getChanType4().equals(PDCH)))
			nbAssignedPdch++;

		if (getChanType5() != null && ((getChanType5().equals(FIXED_GPRS)) || (getChanType5().equals(SHARED_GPRS))
				|| getChanType5().equals(PDCH)))
			nbAssignedPdch++;

		if (getChanType6() != null && ((getChanType6().equals(FIXED_GPRS)) || (getChanType6().equals(SHARED_GPRS))
				|| getChanType6().equals(PDCH)))
			nbAssignedPdch++;

		if (getChanType7() != null && ((getChanType7().equals(FIXED_GPRS)) || (getChanType7().equals(SHARED_GPRS))
				|| getChanType7().equals(PDCH)))
			nbAssignedPdch++;

		if (getChanType8() != null && ((getChanType8().equals(FIXED_GPRS)) || (getChanType8().equals(SHARED_GPRS))
				|| getChanType8().equals(PDCH)))
			nbAssignedPdch++;

		return nbAssignedPdch;
	}

	@Transient
	public long getNbBCCH_SDCH() {

		long nbBcchSdcch = 0;

		if (getChanType1() != null && ((getChanType1().equals(BCCH)) || (getChanType1().equals(EXTENDED_BCCH))
				|| (getChanType1().equals(SDCCH))))
			nbBcchSdcch++;
		if (getChanType2() != null && ((getChanType2().equals(BCCH)) || (getChanType2().equals(EXTENDED_BCCH))
				|| (getChanType2().equals(SDCCH))))
			nbBcchSdcch++;
		if (getChanType3() != null && ((getChanType3().equals(BCCH)) || (getChanType3().equals(EXTENDED_BCCH))
				|| (getChanType3().equals(SDCCH))))
			nbBcchSdcch++;
		if (getChanType4() != null && ((getChanType4().equals(BCCH)) || (getChanType4().equals(EXTENDED_BCCH))
				|| (getChanType4().equals(SDCCH))))
			nbBcchSdcch++;
		if (getChanType5() != null && ((getChanType5().equals(BCCH)) || (getChanType5().equals(EXTENDED_BCCH))
				|| (getChanType5().equals(SDCCH))))
			nbBcchSdcch++;
		if (getChanType6() != null && ((getChanType6().equals(BCCH)) || (getChanType6().equals(EXTENDED_BCCH))
				|| (getChanType6().equals(SDCCH))))
			nbBcchSdcch++;
		if (getChanType7() != null && ((getChanType7().equals(BCCH)) || (getChanType7().equals(EXTENDED_BCCH))
				|| (getChanType7().equals(SDCCH))))
			nbBcchSdcch++;
		if (getChanType8() != null && ((getChanType8().equals(BCCH)) || (getChanType8().equals(EXTENDED_BCCH))
				|| (getChanType8().equals(SDCCH))))
			nbBcchSdcch++;

		return nbBcchSdcch;
	}

	@Transient
	public long getNbSDCCH() {

		long nbSdcch = 0;

		if (getChanType1() != null && ((getChanType1().equals(SDCCH))))
			nbSdcch++;
		if (getChanType2() != null && ((getChanType2().equals(SDCCH))))
			nbSdcch++;
		if (getChanType3() != null && ((getChanType3().equals(SDCCH))))
			nbSdcch++;
		if (getChanType4() != null && ((getChanType4().equals(SDCCH))))
			nbSdcch++;
		if (getChanType5() != null && ((getChanType5().equals(SDCCH))))
			nbSdcch++;
		if (getChanType6() != null && ((getChanType6().equals(SDCCH))))
			nbSdcch++;
		if (getChanType7() != null && ((getChanType7().equals(SDCCH))))
			nbSdcch++;
		if (getChanType8() != null && ((getChanType8().equals(SDCCH))))
			nbSdcch++;

		return nbSdcch;
	}

	@Transient
	public long getNbTCH() {

		long nbTch = 0;

		if (getChanType1() != null && ((getChanType1().equals(TCH)) || (getChanType1().equals(TCH_DYNAMIC))
				|| (getChanType1().equals(TCHFR)) || (getChanType1().equals(TCHHR))))
			nbTch++;
		if (getChanType2() != null && ((getChanType2().equals(TCH)) || (getChanType2().equals(TCH_DYNAMIC))
				|| (getChanType2().equals(TCHFR)) || (getChanType2().equals(TCHHR))))
			nbTch++;
		if (getChanType3() != null && ((getChanType3().equals(TCH)) || (getChanType3().equals(TCH_DYNAMIC))
				|| (getChanType3().equals(TCHFR)) || (getChanType3().equals(TCHHR))))
			nbTch++;
		if (getChanType4() != null && ((getChanType4().equals(TCH)) || (getChanType4().equals(TCH_DYNAMIC))
				|| (getChanType4().equals(TCHFR)) || (getChanType4().equals(TCHHR))))
			nbTch++;
		if (getChanType5() != null && ((getChanType5().equals(TCH)) || (getChanType5().equals(TCH_DYNAMIC))
				|| (getChanType5().equals(TCHFR)) || (getChanType5().equals(TCHHR))))
			nbTch++;
		if (getChanType6() != null && ((getChanType6().equals(TCH)) || (getChanType6().equals(TCH_DYNAMIC))
				|| (getChanType6().equals(TCHFR)) || (getChanType6().equals(TCHHR))))
			nbTch++;
		if (getChanType7() != null && ((getChanType7().equals(TCH)) || (getChanType7().equals(TCH_DYNAMIC))
				|| (getChanType7().equals(TCHFR)) || (getChanType7().equals(TCHHR))))
			nbTch++;
		if (getChanType8() != null && ((getChanType8().equals(TCH)) || (getChanType8().equals(TCH_DYNAMIC))
				|| (getChanType8().equals(TCHFR)) || (getChanType8().equals(TCHHR))))
			nbTch++;

		return nbTch;
	}

	@Transient
	public long getFRTCH() {

		long nbTCHFR = 0;

		if (getChanType1() != null && (getChanType1().equals(TCHFR)))
			nbTCHFR++;
		if (getChanType2() != null && (getChanType2().equals(TCHFR)))
			nbTCHFR++;
		if (getChanType3() != null && (getChanType3().equals(TCHFR)))
			nbTCHFR++;
		if (getChanType4() != null && (getChanType4().equals(TCHFR)))
			nbTCHFR++;
		if (getChanType5() != null && (getChanType5().equals(TCHFR)))
			nbTCHFR++;
		if (getChanType6() != null && (getChanType6().equals(TCHFR)))
			nbTCHFR++;
		if (getChanType7() != null && (getChanType7().equals(TCHFR)))
			nbTCHFR++;
		if (getChanType8() != null && (getChanType8().equals(TCHFR)))
			nbTCHFR++;

		return nbTCHFR;
	}

	@Transient
	public long getTCHHR() {

		long nbTCHHR = 0;

		if (getChanType1() != null && (getChanType1().equals(TCHHR)))
			nbTCHHR++;
		if (getChanType2() != null && (getChanType2().equals(TCHHR)))
			nbTCHHR++;
		if (getChanType3() != null && (getChanType3().equals(TCHHR)))
			nbTCHHR++;
		if (getChanType4() != null && (getChanType4().equals(TCHHR)))
			nbTCHHR++;
		if (getChanType5() != null && (getChanType5().equals(TCHHR)))
			nbTCHHR++;
		if (getChanType6() != null && (getChanType6().equals(TCHHR)))
			nbTCHHR++;
		if (getChanType7() != null && (getChanType7().equals(TCHHR)))
			nbTCHHR++;
		if (getChanType8() != null && (getChanType8().equals(TCHHR)))
			nbTCHHR++;

		return nbTCHHR;
	}

	@Transient
	public long getNbBCCH() {

		long nbBcch = 0;

		if (getChanType1() != null && ((getChanType1().equals(BCCH)) || (getChanType1().equals(EXTENDED_BCCH))))
			nbBcch++;
		if (getChanType2() != null && ((getChanType2().equals(BCCH)) || (getChanType2().equals(EXTENDED_BCCH))))
			nbBcch++;
		if (getChanType3() != null && ((getChanType3().equals(BCCH)) || (getChanType3().equals(EXTENDED_BCCH))))
			nbBcch++;
		if (getChanType4() != null && ((getChanType4().equals(BCCH)) || (getChanType4().equals(EXTENDED_BCCH))))
			nbBcch++;
		if (getChanType5() != null && ((getChanType5().equals(BCCH)) || (getChanType5().equals(EXTENDED_BCCH))))
			nbBcch++;
		if (getChanType6() != null && ((getChanType6().equals(BCCH)) || (getChanType6().equals(EXTENDED_BCCH))))
			nbBcch++;
		if (getChanType7() != null && ((getChanType7().equals(BCCH)) || (getChanType7().equals(EXTENDED_BCCH))))
			nbBcch++;
		if (getChanType8() != null && ((getChanType8().equals(BCCH)) || (getChanType8().equals(EXTENDED_BCCH))))
			nbBcch++;

		return nbBcch;
	}

	@Transient
	public int getChanTypeCounter(String chanType) {

		int nbBcch = 0;

		if (chanType == null)
			return nbBcch;

		chanType = chanType.toLowerCase();

		if (ischanTypeEqual(getChanType1(), chanType))
			nbBcch++;
		if (ischanTypeEqual(getChanType2(), chanType))
			nbBcch++;
		if (ischanTypeEqual(getChanType3(), chanType))
			nbBcch++;
		if (ischanTypeEqual(getChanType4(), chanType))
			nbBcch++;
		if (ischanTypeEqual(getChanType5(), chanType))
			nbBcch++;
		if (ischanTypeEqual(getChanType6(), chanType))
			nbBcch++;
		if (ischanTypeEqual(getChanType7(), chanType))
			nbBcch++;
		if (ischanTypeEqual(getChanType8(), chanType))
			nbBcch++;

		return nbBcch;
	}

	private boolean ischanTypeEqual(String originalChanType, String chanType) {
		return originalChanType != null && originalChanType.toLowerCase().equals(chanType);
	}

	public String toString() {
		return getName();
	}

	@Transient
	public List<String> getAvailableChannelTypes() {
		List<String> chanTypes = new ArrayList<String>();
		chanTypes.add(NONE);
		chanTypes.add(BCCH);
		chanTypes.add(EXTENDED_BCCH);
		chanTypes.add(SDCCH);
		chanTypes.add(TCH);
		chanTypes.add(TCH_DYNAMIC);
		chanTypes.add(TCHFR);
		chanTypes.add(TCHHR);
		if (getTrxType() != null) {
			chanTypes.add(PDCH);
			chanTypes.add(FIXED_GPRS);
			chanTypes.add(SHARED_GPRS);
		}
		return chanTypes;
	}

	@Transient
	public void restoreDefaultChannelsConfiguration(Integer bcch) {
		if (bcch == null) {
			setChanType1(BCCH);
			setChanType2(SDCCH);
		} else {
			if (getTrxType() == null) {
				setChanType1(TCHFR);
				setChanType2(TCHFR);
			} else {
				setChanType1(FIXED_GPRS);
				setChanType2(FIXED_GPRS);
			}
		}
		if (getTrxType() == null) {
			setChanType3(TCHFR);
			setChanType4(TCHFR);
			setChanType5(TCHFR);
			setChanType6(TCHFR);
			setChanType7(TCHFR);
			setChanType8(TCHFR);

		} else {
			setChanType3(FIXED_GPRS);
			setChanType4(FIXED_GPRS);
			setChanType5(FIXED_GPRS);
			setChanType6(FIXED_GPRS);
			setChanType7(FIXED_GPRS);
			setChanType8(FIXED_GPRS);
		}
	}

	@Override
	@Transient
	public String getID_NPT() {

		return getId();
	}

	@Override
	@Transient
	public Trx getNptView() {
		return this;
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Transient
	public Boolean getHalfRateSupported() {
		if (isHalfRateSupported() != null)
			return isHalfRateSupported();
		return false;
	}

	@Override
	@Transient
	public String getElementId() {
		return getID_NPT();
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Override
	@Transient
	public String getElementName() {
		return getName();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	@Override
	public void setInsertBy(String insertBy) {
		super.setInsertBy(insertBy);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Override
	public void setChangedby(String changedby) {
		super.setChangedby(changedby);
	}
	
	@Transient
	public Map<String, TrxArfcn> getArfcnMap() {
		return arfcnMap;
	}

	public void setArfcnMap(Map<String, TrxArfcn> arfcnList) {
		this.arfcnMap = arfcnList;
	}

	@Transient
	public Collection<Integer> getArfcns() {
		return arfcns;
	}


	public void setArfcns(Collection<Integer> arfcns) {
		this.arfcns = arfcns;
	}
	

}
