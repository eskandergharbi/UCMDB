package com.nettom.ace.ucmdb.domain.model.catalog.transmission;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.InstanceType;
import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ClosureType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleCableType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SpliceType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMappingSet;

@Entity
@Table(name = "SPLICEMODULETYPE")
public class SpliceModuleType extends InstanceType implements INodeType, NptObjectEntry{
	
	private static final long serialVersionUID = 1L;
	
	private Manufacturer manufacturer;
	private String name;
	private Float fusionSpliceLossSingleMode;
	private Float fusionSpliceLossMultiMode;
	private PossibleCableType cableType;
	private ClosureType closureType;
	private SpliceType spliceType;
	private Float patchPanelLoss;
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	
	public void setId(String id) {
		this.id = id;
	}
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "MANUFACTURERID")
	@XmlIDREF
	public Manufacturer getManufacturer() {
		return manufacturer;
	}
	
	public void setManufacturer(Manufacturer manufacturer) {
		this.manufacturer = manufacturer;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CatalogID")
//	@XmlIDREF
//	public NpsCatalog getCatalog() {
//		return this.catalog;
//	}
//	
//	public void setCatalog(NpsCatalog catalog) {
//		this.catalog = catalog;
//	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "FUSIONSPLICELOSSSINGLEMODE")
	public Float getFusionSpliceLossSingleMode() {
		return fusionSpliceLossSingleMode;
	}
	
	public void setFusionSpliceLossSingleMode(Float fusionSpliceLossSingleMode) {
		this.fusionSpliceLossSingleMode = fusionSpliceLossSingleMode;
	}
	
	@Column(name = "FUSIONSPLICELOSSMULTIMODE")
	public Float getFusionSpliceLossMultiMode() {
		return fusionSpliceLossMultiMode;
	}
	
	public void setFusionSpliceLossMultiMode(Float fusionSpliceLossMultiMode) {
		this.fusionSpliceLossMultiMode = fusionSpliceLossMultiMode;
	}
	
	@Column(name = "PATCHPANELLOSS")
	public Float getPatchPanelLoss() {
		return patchPanelLoss;
	}
	
	public void setPatchPanelLoss(Float patchPanelLoss) {
		this.patchPanelLoss = patchPanelLoss;
	}
	
	@Column(name = "cableType")
	public PossibleCableType getCableType() {
		return cableType;
	}
	
	public void setCableType(PossibleCableType cableType) {
		this.cableType = cableType;
	}
	
	@Column(name = "closureType")
	public ClosureType getClosureType() {
		return closureType;
	}
	
	public void setClosureType(ClosureType closureType) {
		this.closureType = closureType;
	}
	
	@Column(name = "spliceType")
	public SpliceType getSpliceType() {
		return spliceType;
	}
	
	public void setSpliceType(SpliceType spliceType) {
		this.spliceType = spliceType;
	}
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
	public ManufacturerValue getManufacturerValue() {
		return null;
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