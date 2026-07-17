package com.nettom.ace.ucmdb.domain.model.network.threeg;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SubrackType;
import com.nettom.ace.ucmdb.domain.model.network.Instance;

@Entity
@Table(name = "RNCSUBRACK")
@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "RncSubrack")
public class RncSubrack extends Instance implements NptObject<RncSubrack> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String name;
	private String objectId;
	private String nameWithinParent;
	private Rnc rnc;

	private Float maxIubTrput;
	private Long maxNbNodeb;
	private Long maxNbCells;
	private Float maxNbErlang;
	private Boolean locked;
	private SubrackType subrackType;

	private Long nbOfLicense;

	/** Default Constructor */
	public RncSubrack() {
		super();
	}

	/** Minimal Constructor */
	public RncSubrack(String id) {
		super(id);
	}

	@Id
	@Column(name = "RncSubrackID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "RncID")
	@XmlIDREF
	public Rnc getRnc() {
		return rnc;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		if (this.name != null)
			return this.name;
		return getComputedName();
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

	@Column(name = "NameWithinParent")
	public String getNameWithinParent() {
		if (nameWithinParent != null)
			return nameWithinParent;
		return "";
	}

	public void setNameWithinParent(String nameWithinParent) {
//		setName(name);
		this.nameWithinParent = nameWithinParent;
	}

	public void setRnc(Rnc rnc) {
		this.rnc = rnc;
	}

	@Column(name = "SUBRACK_TYPE")
	public SubrackType getSubrackType() {
		return subrackType;
	}

	public void setSubrackType(SubrackType subrackType) {
		this.subrackType = subrackType;
	}

	@Column(name = "MaxIubTrput")
	public Float getMaxIubTrput() {
		return maxIubTrput;
	}

	public void setMaxIubTrput(Float maxIubTrput) {
		this.maxIubTrput = maxIubTrput;
	}

	@Column(name = "MaxNbNodeb")
	public Long getMaxNbNodeb() {
		return maxNbNodeb;
	}

	public void setMaxNbNodeb(Long maxNbNodeb) {
		this.maxNbNodeb = maxNbNodeb;
	}

	@Column(name = "MaxNbCells")
	public Long getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Long maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	@Column(name = "MaxNbErlang")
	public Float getMaxNbErlang() {
		return maxNbErlang;
	}

	public void setMaxNbErlang(Float maxNbErlang) {
		this.maxNbErlang = maxNbErlang;
	}

	@Column(name = "Locked")
	public Boolean isLocked() {

		if (locked != null)
			return locked;
		return false;

	}

	public void setLocked(Boolean locked) {
		this.locked = locked;
	}

	@Column(name = "NbOfLicense")
	public Long getNbOfLicense() {
		return nbOfLicense;
	}

	public void setNbOfLicense(Long nbOfLicense) {
		this.nbOfLicense = nbOfLicense;
	}

	// ************** Function from bean
	@Transient
	public String getComputedName() {

		if (getRnc() != null)
			return getRnc().getName() + " / " + getNameWithinParent();

		return "RNC SubRack " + getNameWithinParent();
	}

	public String toString() {
		return getName();
	}
 

	@Transient
	public long getSubrackMaxNbCells() {

		long maxnbCells = 0l;
		if (getMaxNbCells() != null)
			maxnbCells = getMaxNbCells();
		else {
			if (getSubrackType().equals(UserTypes.SubrackType.MainSubrack))
				maxnbCells = 384l;
			else if (getSubrackType().equals(UserTypes.SubrackType.ExtensionSubrack))
				maxnbCells = 960l;
		}
		return maxnbCells;

	}

	@Transient
	public long getSubrackMaxNbNodeb() {

		long maxnbNodebs = 0l;
		if (getMaxNbNodeb() != null)
			maxnbNodebs = getMaxNbNodeb();
		else {
			if (getSubrackType().equals(UserTypes.SubrackType.MainSubrack))
				maxnbNodebs = 128l;
			else if (getSubrackType().equals(UserTypes.SubrackType.ExtensionSubrack))
				maxnbNodebs = 320l;
		}
		return maxnbNodebs;

	}

	@Transient
	public float getSubrackMaxNbErlang() {

		float maxnbNodebs = 0f;
		if (getMaxNbErlang() != null)
			maxnbNodebs = getMaxNbErlang();
		else {
			if (getSubrackType().equals(UserTypes.SubrackType.MainSubrack))
				maxnbNodebs = 1000f;
			else if (getSubrackType().equals(UserTypes.SubrackType.ExtensionSubrack))
				maxnbNodebs = 3000f;
		}
		return maxnbNodebs;

	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public RncSubrack getNptView() {
		return this;
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

}
