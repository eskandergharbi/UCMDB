package com.nettom.ace.ucmdb.domain.model.dwdm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import org.locationtech.jts.geom.LineString;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.EntryWithName;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "OSPPATHWAY")
public class OspPathway extends Followed implements PhysicalLink ,IElementWithName, IElementWithAdditionalInfo ,EntryWithName {
	
	private static final long serialVersionUID = 1L;
	
	private String type;
	private String name;
	private LocalDateTime installDate;
	private String operator;
	private String workOrder;
	private String versionId;
	private String site1Id;
	private String site2Id;
	
 	
	private LineString geometry;	
//	private Double minX;
//	private Double minY;
//	private Double maxX;
//	private Double maxY;
	
	
	private String coordinateSystem;
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "osppathwayTypeID")
	@XmlIDREF
	public String getType() {
		return  this.type;
	}
 
	public void setType(String type) {
		this.type = type;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "INSTALLDATE")
	public LocalDateTime getInstallDate() {
		return installDate;
	}
	
	public void setInstallDate(LocalDateTime installDate) {
		this.installDate = installDate;
	}
	
	@Column(name = "OPERATOR")
	public String getOperator() {
		return operator;
	}
	
	public void setOperator(String operator) {
		this.operator = operator;
	}
	
	@Column(name = "WORKORDER")
	public String getWorkOrder() {
		return workOrder;
	}
	
	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
 
	@Transient
	@Override
 	public PossibleNodeType getNodeType() {
		return PossibleNodeType.OspPathway;
	}
	
	@Column(name = "SITE1ID")
	public String getSite1Id() {
		return site1Id;
	}
	
	public void setSite1Id(String site1Id) {
		this.site1Id = site1Id;
	}
	
	@Column(name = "SITE2ID")
	public String getSite2Id() {
		return site2Id;
	}
	
	public void setSite2Id(String site2Id) {
		this.site2Id = site2Id;
	}
	
	@Column(name = "GEOM_NATIVE")
	public LineString getGeometry() { return geometry; } 
    public void setGeometry(LineString geometry) { this.geometry = geometry; }
    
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
	
	@Transient
	@Override
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.OspPathway;
	}

	@Override
	@XmlTransient
	@Transient
	public String getElementId() {
		return getId();
	}

	@Override
	@Transient
	public String getElementName() {
		return getName();
	}

	@Transient
	//@Column(name = "coordinateSystem")
	public String getCoordinateSystem() {
		return coordinateSystem;
	}

	public void setCoordinateSystem(String coordinateSystem) {
		this.coordinateSystem = coordinateSystem;
	}
	@Transient
	@Override
	public String getEntryName() {
		return this.getName();
	}
	
	
}
