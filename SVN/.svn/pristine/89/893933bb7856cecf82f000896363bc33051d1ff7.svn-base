package com.nettom.ace.ucmdb.domain.model.network;


import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.UniqueConstraint;

import com.nettom.ace.ucmdb.domain.model.NepObject;

/**
 * Layer entity. @author radhami
 */
@Entity
@Table(name = "LAYER")
public class Layer extends NepObject implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
//	private String layerIdx;
//	private Rstack rstack;
	private BigDecimal bitdepth;
	private BigDecimal cmethod;
	private String cparams;
	private Date created;
	private String createmethod;
	private String defcolconvtab;
	private String defcoltab;
	private BigDecimal deflen;
	private String defvalue;
	private String description;
	private BigDecimal domainidx;
	private Double dxpix;
	private Double dypix;
	private BigDecimal factor;
	private String layername;
	private String lversion;
	private Double mbrxmax;
	private Double mbrxmin;
	private Double mbrymax;
	private Double mbrymin;
	private Date modified;
	private BigDecimal nxblocks;
	private BigDecimal nxpixpb;
	private BigDecimal nyblocks;
	private BigDecimal nypixpb;
	private Date parent;
	private BigDecimal pixeltypeidx;
	private String special;
	private BigDecimal unitidx;
	private Double xmin;
	private Double ymin;
	private Double rlevel;
	private LayerType layerType;

//	private Set<Rdata> rdatas = new HashSet<Rdata>(0);
//	private Set<Rasterscale> rasterscales = new HashSet<Rasterscale>(0);

	// Constructors

	/** default constructor */
	public Layer() {
	}

	/** minimal constructor */
	public Layer(String layerIdx, BigDecimal bitdepth,
			BigDecimal cmethod, Date created, Double dxpix, Double dypix,
			BigDecimal factor, String layername, String lversion,
			Date modified, BigDecimal nxblocks, BigDecimal nxpixpb,
			BigDecimal nyblocks, BigDecimal nypixpb, Double xmin, Double ymin, LayerType layerType) {
		this.id = layerIdx;
//		this.rstack = rstack;
		this.bitdepth = bitdepth;
		this.cmethod = cmethod;
		this.created = created;
		this.dxpix = dxpix;
		this.dypix = dypix;
		this.factor = factor;
		this.layername = layername;
		this.lversion = lversion;
		this.modified = modified;
		this.nxblocks = nxblocks;
		this.nxpixpb = nxpixpb;
		this.nyblocks = nyblocks;
		this.nypixpb = nypixpb;
		this.xmin = xmin;
		this.ymin = ymin;
		this.layerType = layerType;
	}

	/** full constructor */
	public Layer(String layerIdx, BigDecimal bitdepth,
			BigDecimal cmethod, String cparams, Date created,
			String createmethod, String defcolconvtab, String defcoltab,
			BigDecimal deflen, String defvalue, String description,
			BigDecimal domainidx, Double dxpix, Double dypix,
			BigDecimal factor, String layername, String lversion,
			Double mbrxmax, Double mbrxmin, Double mbrymax, Double mbrymin,
			Date modified, BigDecimal nxblocks, BigDecimal nxpixpb,
			BigDecimal nyblocks, BigDecimal nypixpb, Date parent,
			BigDecimal pixeltypeidx, String special, BigDecimal unitidx,
			Double xmin, Double ymin) {
		this.id = layerIdx;
//		this.rstack = rstack;
		this.bitdepth = bitdepth;
		this.cmethod = cmethod;
		this.cparams = cparams;
		this.created = created;
		this.createmethod = createmethod;
		this.defcolconvtab = defcolconvtab;
		this.defcoltab = defcoltab;
		this.deflen = deflen;
		this.defvalue = defvalue;
		this.description = description;
		this.domainidx = domainidx;
		this.dxpix = dxpix;
		this.dypix = dypix;
		this.factor = factor;
		this.layername = layername;
		this.lversion = lversion;
		this.mbrxmax = mbrxmax;
		this.mbrxmin = mbrxmin;
		this.mbrymax = mbrymax;
		this.mbrymin = mbrymin;
		this.modified = modified;
		this.nxblocks = nxblocks;
		this.nxpixpb = nxpixpb;
		this.nyblocks = nyblocks;
		this.nypixpb = nypixpb;
		this.parent = parent;
		this.pixeltypeidx = pixeltypeidx;
		this.special = special;
		this.unitidx = unitidx;
		this.xmin = xmin;
		this.ymin = ymin;
//		this.rdatas = rdatas;
//		this.rasterscales = rasterscales;
		this.layerType = layerType;
	}

	// Property accessors
	@Id
	@Column(name = "LAYER_IDX", unique = true, nullable = false, length = 32)
	public String getId() {
		return this.id;
	}

	public void setId(String layerIdx) {
		this.id = layerIdx;
	}

//	@JoinColumn(name = "RSNAME", nullable = false)
//	public Rstack getRstack() {
//		return this.rstack;
//	}
//
//	public void setRstack(Rstack rstack) {
//		this.rstack = rstack;
//	}

	@Column(name = "BITDEPTH", nullable = false, precision = 22, scale = 0)
	public BigDecimal getBitdepth() {
		return this.bitdepth;
	}

	public void setBitdepth(BigDecimal bitdepth) {
		this.bitdepth = bitdepth;
	}

	@Column(name = "CMETHOD", nullable = false, precision = 22, scale = 0)
	public BigDecimal getCmethod() {
		return this.cmethod;
	}

	public void setCmethod(BigDecimal cmethod) {
		this.cmethod = cmethod;
	}

	@Column(name = "CPARAMS", length = 100)
	public String getCparams() {
		return this.cparams;
	}

	public void setCparams(String cparams) {
		this.cparams = cparams;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "CREATED", nullable = false, length = 7)
	public Date getCreated() {
		return this.created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	@Column(name = "CREATEMETHOD", length = 200)
	public String getCreatemethod() {
		return this.createmethod;
	}

	public void setCreatemethod(String createmethod) {
		this.createmethod = createmethod;
	}

	@Column(name = "DEFCOLCONVTAB", length = 200)
	public String getDefcolconvtab() {
		return this.defcolconvtab;
	}

	public void setDefcolconvtab(String defcolconvtab) {
		this.defcolconvtab = defcolconvtab;
	}

	@Column(name = "DEFCOLTAB", length = 200)
	public String getDefcoltab() {
		return this.defcoltab;
	}

	public void setDefcoltab(String defcoltab) {
		this.defcoltab = defcoltab;
	}

	@Column(name = "DEFLEN", precision = 22, scale = 0)
	public BigDecimal getDeflen() {
		return this.deflen;
	}

	public void setDeflen(BigDecimal deflen) {
		this.deflen = deflen;
	}

	@Column(name = "DEFVALUE")
	public String getDefvalue() {
		return this.defvalue;
	}

	public void setDefvalue(String defvalue) {
		this.defvalue = defvalue;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "DOMAINIDX", precision = 22, scale = 0)
	public BigDecimal getDomainidx() {
		return this.domainidx;
	}

	public void setDomainidx(BigDecimal domainidx) {
		this.domainidx = domainidx;
	}

	@Column(name = "DXPIX", nullable = false, precision = 126, scale = 0)
	public Double getDxpix() {
		return this.dxpix;
	}

	public void setDxpix(Double dxpix) {
		this.dxpix = dxpix;
	}

	@Column(name = "DYPIX", nullable = false, precision = 126, scale = 0)
	public Double getDypix() {
		return this.dypix;
	}

	public void setDypix(Double dypix) {
		this.dypix = dypix;
	}

	@Column(name = "FACTOR", nullable = false, precision = 22, scale = 0)
	public BigDecimal getFactor() {
		return this.factor;
	}

	public void setFactor(BigDecimal factor) {
		this.factor = factor;
	}

	@Column(name = "LAYERNAME", nullable = false, length = 100)
	public String getLayername() {
		return this.layername;
	}

	public void setLayername(String layername) {
		this.layername = layername;
	}

	@Column(name = "LVERSION", nullable = false, length = 200)
	public String getLversion() {
		return this.lversion;
	}

	public void setLversion(String lversion) {
		this.lversion = lversion;
	}

	@Column(name = "MBRXMAX", precision = 126, scale = 0)
	public Double getMbrxmax() {
		return this.mbrxmax;
	}

	public void setMbrxmax(Double mbrxmax) {
		this.mbrxmax = mbrxmax;
	}

	@Column(name = "MBRXMIN", precision = 126, scale = 0)
	public Double getMbrxmin() {
		return this.mbrxmin;
	}

	public void setMbrxmin(Double mbrxmin) {
		this.mbrxmin = mbrxmin;
	}

	@Column(name = "MBRYMAX", precision = 126, scale = 0)
	public Double getMbrymax() {
		return this.mbrymax;
	}

	public void setMbrymax(Double mbrymax) {
		this.mbrymax = mbrymax;
	}

	@Column(name = "MBRYMIN", precision = 126, scale = 0)
	public Double getMbrymin() {
		return this.mbrymin;
	}

	public void setMbrymin(Double mbrymin) {
		this.mbrymin = mbrymin;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "MODIFIED", nullable = false, length = 7)
	public Date getModified() {
		return this.modified;
	}

	public void setModified(Date modified) {
		this.modified = modified;
	}

	@Column(name = "NXBLOCKS", nullable = false, precision = 22, scale = 0)
	public BigDecimal getNxblocks() {
		return this.nxblocks;
	}

	public void setNxblocks(BigDecimal nxblocks) {
		this.nxblocks = nxblocks;
	}

	@Column(name = "NXPIXPB", nullable = false, precision = 22, scale = 0)
	public BigDecimal getNxpixpb() {
		return this.nxpixpb;
	}

	public void setNxpixpb(BigDecimal nxpixpb) {
		this.nxpixpb = nxpixpb;
	}

	@Column(name = "NYBLOCKS", nullable = false, precision = 22, scale = 0)
	public BigDecimal getNyblocks() {
		return this.nyblocks;
	}

	public void setNyblocks(BigDecimal nyblocks) {
		this.nyblocks = nyblocks;
	}

	@Column(name = "NYPIXPB", nullable = false, precision = 22, scale = 0)
	public BigDecimal getNypixpb() {
		return this.nypixpb;
	}

	public void setNypixpb(BigDecimal nypixpb) {
		this.nypixpb = nypixpb;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "PARENT", length = 7)
	public Date getParent() {
		return this.parent;
	}

	public void setParent(Date parent) {
		this.parent = parent;
	}

	@Column(name = "PIXELTYPEIDX", precision = 22, scale = 0)
	public BigDecimal getPixeltypeidx() {
		return this.pixeltypeidx;
	}

	public void setPixeltypeidx(BigDecimal pixeltypeidx) {
		this.pixeltypeidx = pixeltypeidx;
	}

	@Column(name = "SPECIAL", length = 200)
	public String getSpecial() {
		return this.special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	@Column(name = "UNITIDX", precision = 22, scale = 0)
	public BigDecimal getUnitidx() {
		return this.unitidx;
	}

	public void setUnitidx(BigDecimal unitidx) {
		this.unitidx = unitidx;
	}

	@Column(name = "XMIN", nullable = false, precision = 126, scale = 0)
	public Double getXmin() {
		return this.xmin;
	}

	public void setXmin(Double xmin) {
		this.xmin = xmin;
	}

	@Column(name = "YMIN", nullable = false, precision = 126, scale = 0)
	public Double getYmin() {
		return this.ymin;
	}

	public void setYmin(Double ymin) {
		this.ymin = ymin;
	}

//	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "layer")
//	public Set<Rdata> getRdatas() {
//		return this.rdatas;
//	}
//
//	public void setRdatas(Set<Rdata> rdatas) {
//		this.rdatas = rdatas;
//	}
//
//	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "layer")
//	public Set<Rasterscale> getRasterscales() {
//		return this.rasterscales;
//	}
//
//	public void setRasterscales(Set<Rasterscale> rasterscales) {
//		this.rasterscales = rasterscales;
//	}

	public double resolveYmax() {
		return ymin + nyblocks.doubleValue()*nypixpb.doubleValue()*dypix;
	}

	public double resolveXmax() {
		return xmin + nxblocks.doubleValue()*nxpixpb.doubleValue()*dxpix;
	}
	
	@Column(name = "RLEVELS", precision = 22, scale = 0)
	public Double getRlevel() {
		return rlevel;
	}

	public void setRlevel(Double rlevel) {
		this.rlevel = rlevel;
	}
	
	@Column(name = "LAYERTYPE")
	@Enumerated(value = EnumType.ORDINAL)
	public LayerType getLayerType() {
		return layerType;
	}
	
	public void setLayerType(LayerType layerType) {
		this.layerType = layerType;
	}
	public enum LayerType {
		
		Elevation, Clutter, ClutterHeight, Stack,Building, Unknown;
		
		public static LayerType getLayerType(int value) {
			
			if(LayerType.Elevation.value()==value)
				return Elevation;
			else if(LayerType.Clutter.value()==value)
				return Clutter;
			else if(LayerType.ClutterHeight.value()==value)
				return ClutterHeight;
			else if(LayerType.Stack.value()==value)
				return Stack;
			else if(LayerType.Building.value()==value)
				return Building;
			return Unknown;
		}
		public String toString(){
			switch (this)
			{
				case Elevation:
					return "Elevation";
				case Clutter:
					return "Clutter";
				case ClutterHeight:
					return "ClutterHeight";
				case Stack:
					return "Stack";
				case Building:
					return "Building";
				case Unknown:
					return "Unknown";
				default:
					return "Unknown";
			}
		}
		public int value() {
			
			switch (this)
			{
				case Elevation:
					return 0;
				case Clutter:
					return 1;
				case ClutterHeight:
					return 2;
				case Stack:
					return 3;
				case Building:
					return 4;
				case Unknown:
					return -1;
				default:
					return -1;
			}
		}
	}
}