package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.InstanceType;
import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.enums.ShapeType;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMappingSet;

@Entity
@Table(name = "MASKTYPE")
public class MaskType extends InstanceType implements INodeType, NptObjectEntry{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	// Fields
	private String name;
	private int height;
	private ShapeType shape;
	private UserTypes.DemarcationPointType installationType;
//	private List<MaskEdge> maskEdges=new ArrayList<MaskEdge>();
	/** Default Constructor */
	public MaskType() {
		super();
	}
	
	/** minimal constructor */
	public MaskType(String name) {
		super(name);
	}
	
	// Property accessories
	@Id
	@Column(name = "masktypeid", nullable = false)
	public String getId() {
		return this.id;
	}
	
	@Column(name = "name")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "height")
	public int getHeight() {
		return height;
	}
	
	public void setHeight(int height) {
		this.height = height;
	}
	
	@Column(name = "shape")
	@Enumerated(value = EnumType.STRING)
	public ShapeType getShapeType() {
		return shape;
	}
	
	public void setShapeType(ShapeType shape) {
		this.shape = shape;
	}
	
	@Column(name = "INSTALLATIONTYPE")
	public UserTypes.DemarcationPointType getInstallationType() {
		return installationType;
	}
	
	public void setInstallationType(UserTypes.DemarcationPointType installationType) {
		this.installationType = installationType;
	}
	
//	@OneToMany(fetch = FetchType.EAGER)
//	@JoinColumn(name = "type_id")
//	public List<MaskEdge> getMaskEdges() {
//	    return maskEdges;
//    }
//
//	public void setMaskEdges(List<MaskEdge> maskEdges) {
//	    this.maskEdges = maskEdges;
//    }
	
	

	//**************************************************

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}
	
	@Override
	@Transient
	@XmlTransient
	public String getModel() {
		return null;
	}

	@Override
	@Transient
	@XmlTransient
	public Manufacturer getManufacturer() {
		return null;
	}

	@Override
	@Transient
	@XmlTransient
	public ManufacturerValue getManufacturerValue() {
		return null;
	}

	@Override
	public void setManufacturer(Manufacturer manufacturer) {
	}

	@Override
	@Transient
	@XmlTransient
	public String getManufacturerName() {
		return null;
	}

	@Override
	@Transient
	@XmlTransient
	public BoardType getDefaultBoardType() {
		return null;
	}

	@Override
	public void setDefaultBoardType(BoardType defaultBoardType) {
	}

	@Override
	@Transient
	@XmlTransient
	public String getReleaseNb() {
		return null;
	}

	@Override
	public void setRelaseNb(String releaseNb) {
	}

	@Override
	@Transient
	@XmlTransient
	public boolean getMplsSupport() {
		return false;
	}
	
	public void setMplsSupport(){
		
	}

	

	@Override
	@Transient
	@XmlTransient
	public ProcessingBoardMappingSet getProcessingBoardsMapping() {
		return null;
	}
	
	@Override
	public void setProcessingBoardsMapping(ProcessingBoardMappingSet processingBoardsMapping) {
	}
	
	
	@Transient
	@XmlTransient
	@Override
	public String getElementName() {
		return getName();
	}

	@Transient
	@XmlTransient
	@Override
	public String getElementId() {
		return getId();
	}
	@Transient
	@XmlTransient
	@Override
	public String getID_NPT() {
		return getId();
	}	
	
	
}