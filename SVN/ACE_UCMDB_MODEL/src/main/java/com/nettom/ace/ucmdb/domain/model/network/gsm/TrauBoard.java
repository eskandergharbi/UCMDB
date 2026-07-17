package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.EntryBeanWithType;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.Instance;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "TRAUBOARD")
public class TrauBoard extends Instance
		implements NptObject<TrauBoard>, EntryBeanWithType, IElementWithAdditionalInfo, IElementWithName {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String trau;
	private String bscPiece;
	private String bsc;
	private String msc;

	private Long aReqNbPcmChanBSFAlloc;
	private Long aterCsReqNbPcmChanBSFAlloc;

	private String nameWithinParent;

	private Long aReqNbPcmChanUsed;
	private Long aterCsReqNbPcmChanUsed;

	private Long nb16KbpsAterCsChan100;
	private Long nb16KbpsAterCsChan95;
	private Long nb16KbpsAterCsChan98;
	private Long nbDroppedCalls100;
	private Long nbDroppedCalls95;
	private Long nbDroppedCalls98;
	private Long nbAPcmChan100;
	private Long nbAPcmChan95;
	private Long nbAPcmChan98;

	private Float aterCsMarginThreshold;
	private Float aMarginThreshold;
	private String elementNodeId;

	// Constructors

	/** default constructor */
	public TrauBoard() {

	}

	/** minimal constructor */
	public TrauBoard(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "TrauBoardID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		String result = this.name;
		if (result == null) {
			if (getNameWithinParent() != null)
				result = getNameWithinParent();
			else if (getObjectId() != null)
				result = "TRAU Board " + getObjectId();
			else
				result = "TRAU Board " + getId();
		}
		return result;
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

	@Column(name = "TrauBoardTypeID")
	public String getType() {
		return this.instanceType;
	}

	public void setType(String trauboardtype) {
		this.instanceType = trauboardtype;
	}

	@Column(name = "TrauID")
	public String getTrau() {
		return this.trau;
	}

	public void setTrau(String trau) {
		this.trau = trau;
	}

	@Column(name = "BscPieceID")
	public String getBscPiece() {
		return this.bscPiece;
	}

	public void setBscPiece(String _bscPieceBean) {
		/*
		 * if(_bscPieceBean == null) { if(this.bscPiece != null)
		 * this.bscPiece.removeTrauBoard(this); } else {
		 * _bscPieceBean.addTrauBoard(this); }
		 */
		this.bscPiece = _bscPieceBean;

	}

	@Column(name = "aReqNbPcmChanBSFAlloc")
	public Long getaReqNbPcmChanBSFAlloc() {
		return aReqNbPcmChanBSFAlloc != null ? aReqNbPcmChanBSFAlloc : 0l;
	}

	public void setaReqNbPcmChanBSFAlloc(Long aReqNbPcmChanBSFAlloc) {
		this.aReqNbPcmChanBSFAlloc = aReqNbPcmChanBSFAlloc;
	}

	@Column(name = "AterCsReqNbPcmChanBSFAlloc")
	public Long getAterCsReqNbPcmChanBSFAlloc() {
		return aterCsReqNbPcmChanBSFAlloc != null ? aterCsReqNbPcmChanBSFAlloc : 0l;
	}

	public void setAterCsReqNbPcmChanBSFAlloc(Long aterCsReqNbPcmChanBSFAlloc) {
		this.aterCsReqNbPcmChanBSFAlloc = aterCsReqNbPcmChanBSFAlloc;
	}

	@Column(name = "NameWithinParent")
	public String getNameWithinParent() {
		return nameWithinParent;
	}

	public void setNameWithinParent(String nameWithinParent) {
		this.nameWithinParent = nameWithinParent;
	}

	@Column(name = "aReqNbPcmChanUsed")
	public Long getaReqNbPcmChanUsed() {
		return aReqNbPcmChanUsed;
	}

	public void setaReqNbPcmChanUsed(Long aReqNbPcmChanUsed) {
		this.aReqNbPcmChanUsed = aReqNbPcmChanUsed;
	}

	@Column(name = "AterCsReqNbPcmChanUsed")
	public Long getAterCsReqNbPcmChanUsed() {
		return aterCsReqNbPcmChanUsed;
	}

	public void setAterCsReqNbPcmChanUsed(Long aterCsReqNbPcmChanUsed) {
		this.aterCsReqNbPcmChanUsed = aterCsReqNbPcmChanUsed;
	}

	@Column(name = "nb16KbpsAterCsChan100")
	public Long getNb16KbpsAterCsChan100() {
		return nb16KbpsAterCsChan100;
	}

	public void setNb16KbpsAterCsChan100(Long nb16KbpsAterCsChan100) {
		this.nb16KbpsAterCsChan100 = nb16KbpsAterCsChan100;
	}

	@Column(name = "nb16KbpsAterCsChan95")
	public Long getNb16KbpsAterCsChan95() {
		return nb16KbpsAterCsChan95;
	}

	public void setNb16KbpsAterCsChan95(Long nb16KbpsAterCsChan95) {
		this.nb16KbpsAterCsChan95 = nb16KbpsAterCsChan95;
	}

	@Column(name = "nb16KbpsAterCsChan98")
	public Long getNb16KbpsAterCsChan98() {
		return nb16KbpsAterCsChan98;
	}

	public void setNb16KbpsAterCsChan98(Long nb16KbpsAterCsChan98) {
		this.nb16KbpsAterCsChan98 = nb16KbpsAterCsChan98;
	}

	@Column(name = "nbDroppedCalls100")
	public Long getNbDroppedCalls100() {
		return nbDroppedCalls100;
	}

	public void setNbDroppedCalls100(Long nbDroppedCalls100) {
		this.nbDroppedCalls100 = nbDroppedCalls100;
	}

	@Column(name = "nbDroppedCalls95")
	public Long getNbDroppedCalls95() {
		return nbDroppedCalls95;
	}

	public void setNbDroppedCalls95(Long nbDroppedCalls95) {
		this.nbDroppedCalls95 = nbDroppedCalls95;
	}

	@Column(name = "nbDroppedCalls98")
	public Long getNbDroppedCalls98() {
		return nbDroppedCalls98;
	}

	public void setNbDroppedCalls98(Long nbDroppedCalls98) {
		this.nbDroppedCalls98 = nbDroppedCalls98;
	}

	@Column(name = "nbAPcmChan100")
	public Long getNbAPcmChan100() {
		return nbAPcmChan100;
	}

	public void setNbAPcmChan100(Long nbAPcmChan100) {
		this.nbAPcmChan100 = nbAPcmChan100;
	}

	@Column(name = "nbAPcmChan95")
	public Long getNbAPcmChan95() {
		return nbAPcmChan95;
	}

	public void setNbAPcmChan95(Long nbAPcmChan95) {
		this.nbAPcmChan95 = nbAPcmChan95;
	}

	@Column(name = "nbAPcmChan98")
	public Long getNbAPcmChan98() {
		return nbAPcmChan98;
	}

	public void setNbAPcmChan98(Long nbAPcmChan98) {
		this.nbAPcmChan98 = nbAPcmChan98;
	}

	@Column(name = "BscID")
	public String getBsc() {
		return bsc;
	}

	public void setBsc(String bsc) {
		this.bsc = bsc;
	}

	public boolean compare(TrauBoard trauBaord) {

		if (trauBaord == null) {
			return false;
		}
		if (id.equals(trauBaord.getId())) {
			return true;
		} else if (trauBaord.getObjectId() != null && objectId != null && objectId.equals(trauBaord.getObjectId())) {
			return true;
		} else if (trauBaord.getName() != null && name != null && name.equals(trauBaord.getName())) {
			return true;
		}
		return false;
	}

	@Column(name = "MscID")
	public String getMsc() {
		return msc;
	}

	public void setMsc(String msc) {
		this.msc = msc;
	}

	@Column(name = "AterCsMarginThreshold")
	public Float getAterCsMarginThreshold() {
		return aterCsMarginThreshold;
	}

	public void setAterCsMarginThreshold(Float aterCsMarginThreshold) {
		this.aterCsMarginThreshold = aterCsMarginThreshold;
	}

	@Column(name = "AMarginThreshold")
	public Float getaMarginThreshold() {
		return aMarginThreshold;
	}

	public void setaMarginThreshold(Float aMarginThreshold) {
		this.aMarginThreshold = aMarginThreshold;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.Trau_Board;
	}

	// ********* Functions from Bean

	/*
	 * public TrauBoard copy() { TrauBoard newInstance = new TrauBoard(getId());
	 * newInstance.setType(getType()); newInstance.setBscPiece(getBscPiece() == null
	 * ? null : getBscPiece().copy()); newInstance.setMscBean(getMscBean() == null ?
	 * null : getMscBean().copy()); newInstance.setTrau(getTrau() == null ? null :
	 * getTrau().copy()); newInstance.setBscBean(getBscBean() == null ? null :
	 * getBscBean().copy()); newInstance.setName(getName());
	 * newInstance.setExternalCode(getExternalCode());
	 * newInstance.setObjectId(getObjectId());
	 * newInstance.setNameWithinParent(getNameWithinParent());
	 * newInstance.setAterCsReqNbPcmChanBSFAlloc(getAterCsReqNbPcmChanBSFAlloc());
	 * return newInstance; }
	 */

	@Transient
	public String getMscId() {

		/*
		 * if(getMsc() != null) return getMsc().getId();
		 */

		return "";
	}

	@Transient
	public String getBscId() {

		/*
		 * if(getBsc() != null) return getBsc().getId();
		 */

		return "";
	}

	@Transient
	@XmlTransient
	public String getBscBean() {
		return getBscBean();
	}

	public void setBscBean(String bscBean) {
		setBscBean(bscBean);
		if (bscBean != null)
			setBsc(bscBean);
		else
			setBsc(null);
	}

	@Transient
	@XmlTransient
	public String getMscBean() {
		return getMscBean();
	}

	public void setMscBean(String mscBean) {
		setMscBean(mscBean);

		if (mscBean != null)
			setMsc(mscBean);
		else
			setMsc(null);

	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	public String toString() {
		return getName();
	}

	@Transient
	public long getNbDroppedCalls(Version version) {

		long nb = 0l;

		if (version.getDimQoSTarget4Traus().equals("100%") && getNbDroppedCalls100() != null)
			return getNbDroppedCalls100();

		if (version.getDimQoSTarget4Traus().equals("98%") && getNbDroppedCalls98() != null)
			return getNbDroppedCalls98();

		if (version.getDimQoSTarget4Traus().equals("95%") && getNbDroppedCalls95() != null)
			return getNbDroppedCalls95();
		return nb;
	}

	@Transient
	public long getAterCsRqNbPcmChan(Version version) {

		long nb = 0l;

		if (version.getDimQoSTarget4Traus().equals("100%") && getNb16KbpsAterCsChan100() != null)
			return (long) Math.ceil(getNb16KbpsAterCsChan100() / 4);

		if (version.getDimQoSTarget4Traus().equals("98%") && getNb16KbpsAterCsChan98() != null)
			return (long) Math.ceil(getNb16KbpsAterCsChan98() / 4);

		if (version.getDimQoSTarget4Traus().equals("95%") && getNb16KbpsAterCsChan95() != null)
			return (long) Math.ceil(getNb16KbpsAterCsChan95() / 4);

		return nb;
	}

	@Transient
	public long getNb16KbpsAterCsChanWithThreshold(Version version) {

		long nb = 0l;

		if (version.getDimQoSTarget4Traus().equals("100%") && getNb16KbpsAterCsChan100() != null) {
			if (getAterCsMarginThreshold() != null)
				nb = (long) Math.ceil(
						getNb16KbpsAterCsChan100() + getNb16KbpsAterCsChan100() * (getAterCsMarginThreshold() / 100));
			else
				nb = getNb16KbpsAterCsChan100();
		} else if (version.getDimQoSTarget4Traus().equals("98%") && getNb16KbpsAterCsChan98() != null) {
			if (getAterCsMarginThreshold() != null)
				nb = (long) Math.ceil(
						getNb16KbpsAterCsChan98() + getNb16KbpsAterCsChan98() * (getAterCsMarginThreshold() / 100));
			else
				nb = getNb16KbpsAterCsChan98();
		} else if (version.getDimQoSTarget4Traus().equals("95%") && getNb16KbpsAterCsChan95() != null) {
			if (getAterCsMarginThreshold() != null)
				nb = (long) Math.ceil(
						getNb16KbpsAterCsChan95() + getNb16KbpsAterCsChan95() * (getAterCsMarginThreshold() / 100));
			else
				nb = getNb16KbpsAterCsChan95();
		}
		return nb;
	}

	@Transient
	public long getNbAPcmChanWithThreshold(Version version) {

		long nb = 0l;

		if (version.getDimQoSTarget4Traus().equals("100%") && getNbAPcmChan100() != null) {
			if (getaMarginThreshold() != null)
				nb = (long) Math.ceil(getNbAPcmChan100() + getNbAPcmChan100() * (getaMarginThreshold() / 100));
			else
				nb = getNbAPcmChan100();
		} else if (version.getDimQoSTarget4Traus().equals("98%") && getNbAPcmChan98() != null) {
			if (getaMarginThreshold() != null)
				nb = (long) Math.ceil(getNbAPcmChan98() + getNbAPcmChan98() * (getaMarginThreshold() / 100));
			else
				nb = getNbAPcmChan98();
		} else if (version.getDimQoSTarget4Traus().equals("95%") && getNbAPcmChan95() != null) {
			if (getaMarginThreshold() != null)
				nb = (long) Math.ceil(getNbAPcmChan95() + getNbAPcmChan95() * (getaMarginThreshold() / 100));
			else
				nb = getNbAPcmChan95();
		}
		return nb;
	}

	@Transient
	public long getARqNbPcmChan(Version version) {

		long nb = 0l;

		if (version.getDimQoSTarget4Traus().equals("100%") && getNbAPcmChan100() != null)
			return getNbAPcmChan100();

		if (version.getDimQoSTarget4Traus().equals("98%") && getNbAPcmChan98() != null)
			return getNbAPcmChan98();

		if (version.getDimQoSTarget4Traus().equals("95%") && getNbAPcmChan95() != null)
			return getNbAPcmChan95();
		return nb;
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public TrauBoard getNptView() {
		return this;
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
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

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Transient
	@XmlTransient
	public String getTrauBean() {
		return getTrau();
	}

	public void setTrauBean(String trauBean) {
		setTrau(trauBean);
	}

	@Transient
	@XmlTransient
	public String getTrauBoardTypeBean() {
		return getType();
	}

	public void setTrauBoardTypeBean(String trauBoardTypeBean) {
		setType(trauBoardTypeBean);
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

}
