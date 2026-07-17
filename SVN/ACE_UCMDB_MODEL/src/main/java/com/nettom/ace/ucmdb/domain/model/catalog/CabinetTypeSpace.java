package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;


@Entity
@Table(name = "CABINETTYPESPACE")
public class CabinetTypeSpace extends Followed  {
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	// Fields
	private String catalog;
//	private CabinetType cabinetType;
	private String cabinetTypeId;
	private Float xPercentage;
	private Float yPercentage;
	private Float widthPercentage;
	private Float heightPercentage;
	private int fromRu;
	private int toRu;
	private String caption;
	
	public CabinetTypeSpace() {
		super();
	}
	
	@Id
	@Column(name = "SPACESID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Column(name = "CATALOGID")
	public String getCatalogId() {
		return catalog;
	}

	public void setCatalogId(String catalog) {
		this.catalog = catalog;
	}	
	
	@Column(name = "CABINETTYPEID", nullable=false)
	public String getCabinetTypeId() {
		return cabinetTypeId;
	}
	
	public void setCabinetTypeId(String cabinetTypeId) {
		this.cabinetTypeId = cabinetTypeId;
	}

	@Column(name = "XPERCENTAGE")
	public Float getXPercentage() {
		return xPercentage;
	}

	public void setXPercentage(Float xPercentage) {
		this.xPercentage = xPercentage;
	}

	@Column(name = "YPERCENTAGE")
	public Float getYPercentage() {
		return yPercentage;
	}

	public void setYPercentage(Float yPercentage) {
		this.yPercentage = yPercentage;
	}

	@Column(name = "WIDTHPERCENTAGE")
	public Float getWidthPercentage() {
		return widthPercentage;
	}

	public void setWidthPercentage(Float widthPercentage) {
		this.widthPercentage = widthPercentage;
	}

	@Column(name = "HEIGHTPERCENTAGE")
	public Float getHeightPercentage() {
		return heightPercentage;
	}

	public void setHeightPercentage(Float heightPercentage) {
		this.heightPercentage = heightPercentage;
	}

	@Column(name = "FROMRU")
	public int getFromRu() {
		return fromRu;
	}

	public void setFromRu(int fromRu) {
		this.fromRu = fromRu;
	}

	@Column(name = "TORU")
	public int getToRu() {
		return toRu;
	}

	public void setToRu(int toRu) {
		this.toRu = toRu;
	}	

	@Transient
    public Integer getIndex() {
	    return getFromRu();
    }

	@Column(name = "caption")
    public String getCaption() {
	   return caption;
    }
	
	public void setCaption(String caption){
		this.caption = caption;
	}
	
	@Override
	public String toString() {
		return /*cabinetType + MAJ08112017LightObject*/" : " + caption;
	}
}
