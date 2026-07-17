package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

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
@Table(name = "THREEGCARRIER")
public class ThreeGCarrier extends Followed
		implements NptObject<ThreeGCarrier>, IElementWithAdditionalInfo, IElementWithName, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String name;
	private String codeType1;
	private String codeType2;
	private String codeType3;
	private String codeType4;
	private String codeType5;
	private String codeType6;
	private String codeType7;
	private String codeType8;
	private String codeType9;
	private String codeType10;
	private String codeType11;
	private String codeType12;
	private String codeType13;
	private String codeType14;
	private String codeType15;
	private String codeType16;
	private Boolean supportsHsdpa;
	private String cell;
	private Long uarfcnDownlink;
	private Long uarfcnUplink;

	public final static String UMTS = "umts";
	public final static String SHARED = "shared";
	public final static String HSDPA = "hsdpa";
	public final static String RESERVED = "reserved";

	/** Default Constructor */
	public ThreeGCarrier() {
		super();
	}

	/** Minimal Constructor */
	public ThreeGCarrier(String id) {
		super(id);
	}

	// Property accessors
	@Id
	@Column(name = "CarrierID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID")
	public String getObjectId() {
		return getName();
	}

	public void setObjectId(String objectID) {
	}

	@Column(name = "CodeType1")
	public String getCodeType1() {
		return codeType1;
	}

	public void setCodeType1(String codeType1) {
		this.codeType1 = codeType1;
	}

	@Column(name = "CodeType2")
	public String getCodeType2() {
		return codeType2;
	}

	public void setCodeType2(String codeType2) {
		this.codeType2 = codeType2;
	}

	@Column(name = "CodeType3")
	public String getCodeType3() {
		return codeType3;
	}

	public void setCodeType3(String codeType3) {
		this.codeType3 = codeType3;
	}

	@Column(name = "CodeType4")
	public String getCodeType4() {
		return codeType4;
	}

	public void setCodeType4(String codeType4) {
		this.codeType4 = codeType4;
	}

	@Column(name = "CodeType5")
	public String getCodeType5() {
		return codeType5;
	}

	public void setCodeType5(String codeType5) {
		this.codeType5 = codeType5;
	}

	@Column(name = "CodeType6")
	public String getCodeType6() {
		return codeType6;
	}

	public void setCodeType6(String codeType6) {
		this.codeType6 = codeType6;
	}

	@Column(name = "CodeType7")
	public String getCodeType7() {
		return codeType7;
	}

	public void setCodeType7(String codeType7) {
		this.codeType7 = codeType7;
	}

	@Column(name = "CodeType8")
	public String getCodeType8() {
		return codeType8;
	}

	public void setCodeType8(String codeType8) {
		this.codeType8 = codeType8;
	}

	@Column(name = "CodeType9")
	public String getCodeType9() {
		return codeType9;
	}

	public void setCodeType9(String codeType9) {
		this.codeType9 = codeType9;
	}

	@Column(name = "CodeType10")
	public String getCodeType10() {
		return codeType10;
	}

	public void setCodeType10(String codeType10) {
		this.codeType10 = codeType10;
	}

	@Column(name = "CodeType11")
	public String getCodeType11() {
		return codeType11;
	}

	public void setCodeType11(String codeType11) {
		this.codeType11 = codeType11;
	}

	@Column(name = "CodeType12")
	public String getCodeType12() {
		return codeType12;
	}

	public void setCodeType12(String codeType12) {
		this.codeType12 = codeType12;
	}

	@Column(name = "CodeType13")
	public String getCodeType13() {
		return codeType13;
	}

	public void setCodeType13(String codeType13) {
		this.codeType13 = codeType13;
	}

	@Column(name = "CodeType14")
	public String getCodeType14() {
		return codeType14;
	}

	public void setCodeType14(String codeType14) {
		this.codeType14 = codeType14;
	}

	@Column(name = "CodeType15")
	public String getCodeType15() {
		return codeType15;
	}

	public void setCodeType15(String codeType15) {
		this.codeType15 = codeType15;
	}

	@Column(name = "CodeType16")
	public String getCodeType16() {
		return codeType16;
	}

	public void setCodeType16(String codeType16) {
		this.codeType16 = codeType16;
	}

	@Column(name = "SupportsHsdpa")
	public Boolean isSupportsHsdpa() {
		return supportsHsdpa;
	}

	public void setSupportsHsdpa(Boolean supportsHsdpa) {
		this.supportsHsdpa = supportsHsdpa;
	}

	@Column(name = "CellID")
	@XmlIDREF
	public String getCell() {
		return cell;
	}

	public void setCell(String cell) {
		this.cell = cell;
	}

	@Column(name = "UARFCNDOWNLINK")
	public Long getUarfcnDownlink() {
		return uarfcnDownlink;
	}

	public void setUarfcnDownlink(Long uarfcnDownlink) {
		this.uarfcnDownlink = uarfcnDownlink;
	}

	@Column(name = "UARFCNUPLINK")
	public Long getUarfcnUplink() {
		return uarfcnUplink;
	}

	public void setUarfcnUplink(Long uarfcnUplink) {
		this.uarfcnUplink = uarfcnUplink;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.ThreeGCarrier;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	// ****************** Functions From Bean

	@Transient
	@XmlTransient
	public String getThreegcell() {
		return getCell();
	}

	public void setThreegcell(String threegcell) {
		setCell(threegcell);
	}

	@Transient
	public String getThreegcellName() {
		if (getThreegcell() != null)
			return getThreegcell();
		else
			return null;
	}

	@Transient
	public Boolean getSupportsHsdpa() {

		if (isSupportsHsdpa() == null)
			setSupportsHsdpa(false);

		return isSupportsHsdpa();
	}

	public void setDefaultCodeTypesForUmts() {

		setCodeType1(RESERVED);
		setCodeType2(UMTS);
		setCodeType3(UMTS);
		setCodeType4(UMTS);
		setCodeType5(UMTS);
		setCodeType6(UMTS);
		setCodeType7(UMTS);
		setCodeType8(UMTS);
		setCodeType9(UMTS);
		setCodeType10(UMTS);
		setCodeType11(UMTS);
		setCodeType12(UMTS);
		setCodeType13(UMTS);
		setCodeType14(UMTS);
		setCodeType15(UMTS);
		setCodeType16(UMTS);
	}

	public void setDefaultCodeTypesForHsdpa() {

		setCodeType1(RESERVED);
		setCodeType2(UMTS);
		setCodeType3(UMTS);
		setCodeType4(UMTS);
		setCodeType5(UMTS);
		setCodeType6(UMTS);
		setCodeType7(SHARED);
		setCodeType8(SHARED);
		setCodeType9(SHARED);
		setCodeType10(SHARED);
		setCodeType11(SHARED);
		setCodeType12(SHARED);
		setCodeType13(SHARED);
		setCodeType14(SHARED);
		setCodeType15(SHARED);
		setCodeType16(SHARED);
	}

	public Map<String, Integer> countCodeTypes(String... codeTypes) {
		Map<String/* code Type */, Integer/* number into cell */> codetypeMap = new HashMap<String, Integer>();
		if (codeTypes == null)
			return codetypeMap;

		for (String codeType : codeTypes)
			codetypeMap.put(codeType, 0);

		analyze(codetypeMap, getCodeType1());
		analyze(codetypeMap, getCodeType2());
		analyze(codetypeMap, getCodeType3());
		analyze(codetypeMap, getCodeType4());
		analyze(codetypeMap, getCodeType5());
		analyze(codetypeMap, getCodeType6());
		analyze(codetypeMap, getCodeType7());
		analyze(codetypeMap, getCodeType8());
		analyze(codetypeMap, getCodeType9());
		analyze(codetypeMap, getCodeType10());
		analyze(codetypeMap, getCodeType11());
		analyze(codetypeMap, getCodeType12());
		analyze(codetypeMap, getCodeType13());
		analyze(codetypeMap, getCodeType14());
		analyze(codetypeMap, getCodeType15());
		analyze(codetypeMap, getCodeType16());

		return codetypeMap;

	}

	private void analyze(Map<String, Integer> codetypeMap, String codeType) {
		Integer ctr = codetypeMap.get(codeType);
		if (ctr != null) {
			ctr++;
			codetypeMap.put(codeType, ctr);

		}
	}

	public int countCodeType(String codeType) {
		if (codeType == null || codeType.isEmpty())
			return 0;

		int ctr = 0;
		if (codeType.equals(getCodeType1()))
			ctr++;
		if (codeType.equals(getCodeType2()))
			ctr++;
		if (codeType.equals(getCodeType3()))
			ctr++;
		if (codeType.equals(getCodeType4()))
			ctr++;
		if (codeType.equals(getCodeType5()))
			ctr++;
		if (codeType.equals(getCodeType6()))
			ctr++;
		if (codeType.equals(getCodeType7()))
			ctr++;
		if (codeType.equals(getCodeType8()))
			ctr++;
		if (codeType.equals(getCodeType9()))
			ctr++;
		if (codeType.equals(getCodeType10()))
			ctr++;
		if (codeType.equals(getCodeType11()))
			ctr++;
		if (codeType.equals(getCodeType12()))
			ctr++;
		if (codeType.equals(getCodeType13()))
			ctr++;
		if (codeType.equals(getCodeType14()))
			ctr++;
		if (codeType.equals(getCodeType15()))
			ctr++;
		if (codeType.equals(getCodeType16()))
			ctr++;

		return ctr;

	}

	public String toString() {
		return getName();
	}

	@Override
	@Transient
	public String getID_NPT() {

		return getId();
	}

	@Override
	@Transient
	public ThreeGCarrier getNptView() {
		return this;
	}

	public boolean hasHsdpaCodes() {
		if (getCodeType1() != null && (getCodeType1().toLowerCase().equals(HSDPA) || getCodeType1().equals(SHARED))
				|| getCodeType2() != null
						&& (getCodeType2().toLowerCase().equals(HSDPA) || getCodeType2().toLowerCase().equals(SHARED))
				|| getCodeType3() != null
						&& (getCodeType3().toLowerCase().equals(HSDPA) || getCodeType3().toLowerCase().equals(SHARED))
				|| getCodeType4() != null
						&& (getCodeType4().toLowerCase().equals(HSDPA) || getCodeType4().toLowerCase().equals(SHARED))
				|| getCodeType5() != null
						&& (getCodeType5().toLowerCase().equals(HSDPA) || getCodeType5().toLowerCase().equals(SHARED))
				|| getCodeType6() != null
						&& (getCodeType6().toLowerCase().equals(HSDPA) || getCodeType6().toLowerCase().equals(SHARED))
				|| getCodeType7() != null
						&& (getCodeType7().toLowerCase().equals(HSDPA) || getCodeType7().toLowerCase().equals(SHARED))
				|| getCodeType8() != null
						&& (getCodeType8().toLowerCase().equals(HSDPA) || getCodeType8().toLowerCase().equals(SHARED))
				|| getCodeType9() != null
						&& (getCodeType9().toLowerCase().equals(HSDPA) || getCodeType9().toLowerCase().equals(SHARED))
				|| getCodeType10() != null
						&& (getCodeType10().toLowerCase().equals(HSDPA) || getCodeType10().toLowerCase().equals(SHARED))
				|| getCodeType11() != null
						&& (getCodeType11().toLowerCase().equals(HSDPA) || getCodeType11().toLowerCase().equals(SHARED))
				|| getCodeType12() != null
						&& (getCodeType12().toLowerCase().equals(HSDPA) || getCodeType12().toLowerCase().equals(SHARED))
				|| getCodeType13() != null
						&& (getCodeType13().toLowerCase().equals(HSDPA) || getCodeType13().toLowerCase().equals(SHARED))
				|| getCodeType14() != null
						&& (getCodeType14().toLowerCase().equals(HSDPA) || getCodeType14().toLowerCase().equals(SHARED))
				|| getCodeType15() != null
						&& (getCodeType15().toLowerCase().equals(HSDPA) || getCodeType15().toLowerCase().equals(SHARED))
				|| getCodeType16() != null && (getCodeType16().toLowerCase().equals(HSDPA)
						|| getCodeType16().toLowerCase().equals(SHARED))) {

			return true;
		}

		return false;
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
	public String getElementId() {
		return getID_NPT();
	}

	public void setHsdpaCodeTypesToUmts() {

		if (getCodeType1() != null && getCodeType1().toLowerCase().equals(HSDPA))
			setCodeType1(UMTS);
		if (getCodeType2() != null && getCodeType2().toLowerCase().equals(HSDPA))
			setCodeType2(UMTS);
		if (getCodeType3() != null && getCodeType3().toLowerCase().equals(HSDPA))
			setCodeType3(UMTS);
		if (getCodeType4() != null && getCodeType4().toLowerCase().equals(HSDPA))
			setCodeType4(UMTS);
		if (getCodeType5() != null && getCodeType5().toLowerCase().equals(HSDPA))
			setCodeType5(UMTS);
		if (getCodeType6() != null && getCodeType6().toLowerCase().equals(HSDPA))
			setCodeType6(UMTS);
		if (getCodeType7() != null && getCodeType7().toLowerCase().equals(HSDPA))
			setCodeType7(UMTS);
		if (getCodeType8() != null && getCodeType8().toLowerCase().equals(HSDPA))
			setCodeType8(UMTS);
		if (getCodeType9() != null && getCodeType9().toLowerCase().equals(HSDPA))
			setCodeType9(UMTS);
		if (getCodeType10() != null && getCodeType10().toLowerCase().equals(HSDPA))
			setCodeType10(UMTS);
		if (getCodeType11() != null && getCodeType11().toLowerCase().equals(HSDPA))
			setCodeType11(UMTS);
		if (getCodeType12() != null && getCodeType12().toLowerCase().equals(HSDPA))
			setCodeType12(UMTS);
		if (getCodeType13() != null && getCodeType13().toLowerCase().equals(HSDPA))
			setCodeType13(UMTS);
		if (getCodeType14() != null && getCodeType14().toLowerCase().equals(HSDPA))
			setCodeType14(UMTS);
		if (getCodeType15() != null && getCodeType15().toLowerCase().equals(HSDPA))
			setCodeType15(UMTS);
		if (getCodeType16() != null && getCodeType16().toLowerCase().equals(HSDPA))
			setCodeType16(UMTS);
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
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

}
