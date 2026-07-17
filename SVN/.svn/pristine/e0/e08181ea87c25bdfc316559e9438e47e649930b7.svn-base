package com.nettom.ace.ucmdb.domain.model.network.zone;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import org.locationtech.jts.geom.Polygon;

import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.Zone;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 * @author radhami
 */
@Entity
@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "Zone")
@Table(name = "ZONE")
@Cacheable
public class NpsZone extends Zone
		implements IElementWithAdditionalInfo, IElementWithName, Comparable<Object>, NptObjectEntry {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String zoneType;
	private String category;
	private String backGroudColor;
	private String borderColor;
	private ZoneCategory zoneCategory;
	private AreaBoundaryTypes boundaryType;
	private Double areaM; // in mï¿½
	private String objectId;
	private String parentZone;
	private Collection<ElementAdditionalInfo> additionalInfos;
	private boolean defaultZone = false;
	private String coordinateSystem;
	
	private Polygon geometry;	
//	private Double minX;
//	private Double minY;
//	private Double maxX;
//	private Double maxY;
	
	
	// Constructors
	/** Default Constructor */
	public NpsZone() {
		super();
	}

	/** Minimal Constructor */
	public NpsZone(String id) {
		super(id);
	}

	// Property accessors
	@Column(name = "ZoneTypeID")
	@XmlIDREF
	public String getZoneType() { return zoneType; }  
	public void setZoneType(String zoneType) { this.zoneType = zoneType; }

	@Id
	@Column(name = "ZONE_ID", unique = true, nullable = false, length = 32)
	public String getId() { return this.id; }  
	public void setId(String id) { this.id = id; }

	@Column(name = "GEOM_NATIVE")
	public Polygon getGeometry() { return geometry; } 
    public void setGeometry(Polygon geometry) { this.geometry = geometry; }
    
//    @Column(name = "MIN_X", columnDefinition = "BINARY_DOUBLE")
//    public Double getMinX() { return minX; }
//    public void setMinX(Double minX) { this.minX = minX; }
//    
//    @Column(name = "MIN_Y", columnDefinition = "BINARY_DOUBLE")
//    public Double getMinY() { return minY; }
//    public void setMinY(Double minY) { this.minY = minY; }
//    
//    @Column(name = "MAX_X", columnDefinition = "BINARY_DOUBLE")
//    public Double getMaxX() { return maxX; }
//    public void setMaxX(Double maxX) { this.maxX = maxX; }
//    
//    @Column(name = "MAX_Y", columnDefinition = "BINARY_DOUBLE")
//    public Double getMaxY() { return maxY; }
//    public void setMaxY(Double maxY) { this.maxY = maxY; }
    
    /**
     * JPA lifecycle hook: also recompute on update/persist.
     */
//    @PrePersist @PreUpdate
//    private void computeEnvelope() {
//        if (geometry != null) {
//            Envelope env = geometry.getEnvelopeInternal();
//            this.minX = env.getMinX();
//            this.minY = env.getMinY();
//            this.maxX = env.getMaxX();
//            this.maxY = env.getMaxY();
//        } else {
//            this.minX = this.minY = this.maxX = this.maxY = null;
//        }
//    }

    
	@Column(name = "NAME", length = 32)
	public String getName() { return name; }  
	public void setName(String zonename) { this.name = zonename; }

	
	@Column(name = "DISPLAY_NAME")
	public String getDisplayName() { return displayName; } 
	public void setDisplayName(String displayName) { this.displayName = displayName; }

	@Column(name = "AREA_ID", nullable = true)
	public String getArea() { return area; }  
	public void setArea(String area) { this.area = area; }

	@Column(name = "network_id", nullable = false)
	public String getNetworkId() {  return networkId; }  
	public void setNetworkId(String _networkId) { this.networkId = _networkId; }

	@Column(name = "CATEGORY")
	public String getCategory() { return category; }  
	public void setCategory(String category) { this.category = category; }

	@Column(name = "BACKGROUGCOLOR")
	public String getBackGroudColor() { return backGroudColor; }  
	public void setBackGroudColor(String backGroudColor) { this.backGroudColor = backGroudColor; }

	@Column(name = "BORDERCOLOR")
	public String getBorderColor() { return borderColor; } 
	public void setBorderColor(String borderColor) { this.borderColor = borderColor; }

	@Column(name = "ZONE_CATEGORY")
	@Enumerated(EnumType.STRING)
	public ZoneCategory getZoneCategory() { return zoneCategory; }  
	public void setZoneCategory(ZoneCategory zoneCategory) { this.zoneCategory = zoneCategory; }
	
	@Column(name = "OBJECT_ID")
	public String getObjectId() { return objectId; }  
	public void setObjectId(String objectId) { this.objectId = objectId; }

	@Column(name = "AREA")
	public Double getAreaM() { return areaM; }  
	public void setAreaM(Double areaM) { this.areaM = areaM; }
	
	@Column(name = "PARENT_ZONE")
	@XmlIDREF
	public String getParentZone() { return parentZone; }  
	public void setParentZone(String parentZone) { this.parentZone = parentZone; }

	@Column(name = "DEFAULTZONE")
	public boolean isDefaultZone() { return defaultZone; }  
	public void setDefaultZone(boolean defaultZone) { this.defaultZone = defaultZone; }
	
	@Column(name = "BOUNDARY_TYPE")
	@Enumerated(EnumType.STRING)
	public AreaBoundaryTypes getBoundaryType() { return boundaryType; } 
	public void setBoundaryType(AreaBoundaryTypes boundaryType) { this.boundaryType = boundaryType; }
	
	@Override
	public String toString() {
		return getName();
	}

	public static Color valueOf(String input) {

		if (input == null || input.isEmpty())
			return null;

		java.util.regex.Pattern c = Pattern.compile("rgb *\\( *([0-9]+)- *([0-9]+)- *([0-9]+) *\\)");
		java.util.regex.Matcher m = c.matcher(input);

		if (m.matches()) {
			return new Color(Integer.valueOf(m.group(1)), // r
					Integer.valueOf(m.group(2)), // g
					Integer.valueOf(m.group(3))); // b
		}

		return null;
	}

	public static String valueOf(Color color) {

		if (color == null)
			return null;

		return String.format("rgb(%d-%d-%d)", color.getRed(), color.getGreen(), color.getBlue());
	}

	@Transient
	@Deprecated
	public Collection<ElementAdditionalInfo> getAdditionalInfos() {
		if (additionalInfos == null)
			additionalInfos = new ArrayList<ElementAdditionalInfo>();
		return additionalInfos;
	}

	@Deprecated
	public void setAdditionalInfos(Collection<ElementAdditionalInfo> additionalInfos) {
		this.additionalInfos = additionalInfos;
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementId() {
		return getId();
	}

	@Override
	@Transient
	public String getElementName() {
		return name;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.Zone;
	}

	@Transient
	public String getCoordinateSystem() {
		return coordinateSystem;
	}

	public void setCoordinateSystem(String coordinateSystem) {
		this.coordinateSystem = coordinateSystem;
	}

	

	@Transient
	@XmlTransient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Transient
	public void setBackGroundColorReal(Color color) {
		setBackGroudColor(NpsZone.valueOf(color));
	}

	@Transient
	public void setBorderColorReal(Color color) {
		setBorderColor(NpsZone.valueOf(color));
	}

	@Transient
	@XmlTransient
	public Color getBackGroundColorReal() {
		return NpsZone.valueOf(getBackGroudColor());
	}

	@Transient
	@XmlTransient
	public Color getBorderColorReal() {
		return NpsZone.valueOf(getBorderColor());
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Transient
	public static Map<String, NpsZone> getZonesByNameUpper(Collection<NpsZone> zones) {
		Map<String, NpsZone> res = new HashMap<String, NpsZone>();
		if (zones != null) {
			for (NpsZone area : zones) {
				res.put(area.getName().toUpperCase(), area);
			}
		}
		return res;
	}

	@Transient
	public static Map<String, NpsZone> getZonesById(Collection<NpsZone> zones) {
		Map<String, NpsZone> res = new HashMap<String, NpsZone>();
		if (zones != null) {
			for (NpsZone zone : zones) {
				res.put(zone.getId(), zone);
			}
		}
		return res;
	}

}
