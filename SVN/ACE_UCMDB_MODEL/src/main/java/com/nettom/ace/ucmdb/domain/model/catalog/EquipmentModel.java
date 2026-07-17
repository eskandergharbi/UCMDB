package com.nettom.ace.ucmdb.domain.model.catalog;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "EQUIPMENTMODEL")
public class EquipmentModel extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	// Fields
	//private NpsCatalog catalog;
	//protected String catalogId;
	protected String manufacturerName;
	protected String nodeType;
	protected Boolean isEnabled;
	protected String displayName;
	private Integer nbCabinet;
	private Integer status;
	//private Set<EquipmentModelCabinetTypeLight> equipmentModelCabinetTypes = new HashSet<EquipmentModelCabinetTypeLight>();
	//private Set<SupportedMergeBoard> supportedMergeBoards = new HashSet<SupportedMergeBoard>();
	private Integer cabinetStartingIndex;
//	private Integer viewInsOldDesign;
//	private String equipmentclasslistener;
	
	//private Boolean if1PlusXCfg = false;
	
//	private Date eosupport;
//	private Date eosale;
	//private String description;

	 Boolean autoXpicInConectiveSlot = false;

	//private String family;
	
	/** Default Constructor */
	public EquipmentModel() {
		super();
	}
	
	/** minimal constructor */
	public EquipmentModel(String modelName) {
		super(modelName);
	}
	
	// Property accessories
	@Id
	@Column(name = "ModelName", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setModelName(String modelName) {
		this.id = modelName;
	}
	
	@Column(name = "DisplayName")
	public String getDisplayName() {
		return displayName;
	}
	
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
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
	/*@Column(name = "CatalogID")
	public String getCatalogId() {
		return catalogId;
	}
	
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	
	*/
	@Column(name = "MANUFACTURERNAME")
	public String getManufacturerName() {
		return this.manufacturerName;
	}
	
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	
	@Column(name = "nodeType")
	public String getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	@Column(name = "isEnabled")
	public Boolean getIsEnabled() {
		return isEnabled;
	}
	
	public void setIsEnabled(Boolean isEnabled) {
		this.isEnabled = isEnabled;
	}
	
	/*@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "equipmentmodelid", insertable= false, updatable=false)
	@XmlIDREF
	@XmlElement(name = "EquipmentModelCabinetType")
	@XmlList
	public Set<EquipmentModelCabinetTypeLight> getEquipmentModelCabinetTypes() {
		return equipmentModelCabinetTypes;
	}
	
	public void setEquipmentModelCabinetTypes(Set<EquipmentModelCabinetTypeLight> equipmentModelCabinetTypes) {
		this.equipmentModelCabinetTypes = equipmentModelCabinetTypes;
	}
	*/
	@Column(name = "nbcabinet")
	public Integer getNbCabinet() {
		return nbCabinet;
	}
	
	public void setNbCabinet(Integer nbCabinet) {
		this.nbCabinet = nbCabinet;
	}
	
	public String toString() {
		return displayName;
	}
	
	/*@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "modelname", insertable= false, updatable=false)
	@XmlIDREF
	@XmlElement(name = "SupportedMergeBoard")
	@XmlList
	public Set<SupportedMergeBoard> getSupportedMergeBoards() {
		return supportedMergeBoards;
	}
	
	public void setSupportedMergeBoards(Set<SupportedMergeBoard> supportedMergeBoards) {
		this.supportedMergeBoards = supportedMergeBoards;
	}
	*/
	@Column(name = "status")
	public Integer getStatus() {
		return status;
	}
	
	public void setStatus(Integer status) {
		this.status = status;
	}
	
/*	@Transient
	public boolean isPredefined() {
		if(getStatus() == 0)
			return true;
		else
			return false;
	}*/

	/*@Column(name = "equipmentclasslistener")
	public String getEquipmentclasslistener() {
		return equipmentclasslistener;
	}

	public void setEquipmentclasslistener(String equipmentclasslistener) {
		this.equipmentclasslistener = equipmentclasslistener;
	}*/

	@Column(name = "cabinetStartingIndex")
	public Integer getCabinetStartingIndex() {
		if(cabinetStartingIndex == null )
			return 1;
		else
			return cabinetStartingIndex;
	}
	
	public void setCabinetStartingIndex(Integer cabinetStartingIndex) {
		this.cabinetStartingIndex = cabinetStartingIndex;
	}
		
/*	@Column(name ="viewinsolddesign")
	public Integer getViewInsOldDesign() {
		return viewInsOldDesign;
	}

	public void setViewInsOldDesign(Integer viewInsOldDesign) {
		if( viewInsOldDesign == null)
			viewInsOldDesign = new Integer(1);
		this.viewInsOldDesign = viewInsOldDesign;
	}*/
	
	/*@Transient
	public boolean isOldView() {
		if(getViewInsOldDesign() == 1)
			return true;
		else
			return false;
	}*/
	
//	@Transient
//	public void updateBoardTypeRef(BoardType boardType) {
//		
//		if(boardType == null || boardType.getId() == null || equipmentModelCabinetTypes == null || equipmentModelCabinetTypes.size() == 0)
//			return;
//		
//		for (EquipmentModelCabinetType equipmentModelCabinetType : equipmentModelCabinetTypes)
//		{
//			if(equipmentModelCabinetType.getCabinetType().getShlefts().size() == 0)
//				continue;
//			
//			for (IShelf shelf : equipmentModelCabinetType.getCabinetType().getShlefts())
//			{
//				if(shelf instanceof IShelfType)
//				{
//					IShelfType shelfType = (IShelfType) shelf;
//					
//					if(shelfType.getShelfTypeBoardTypes().size() == 0)
//						continue;
//					
//					for (IShelfTypeBoardType shelfTypeBoardType : shelfType.getShelfTypeBoardTypes())
//					{
//						if(shelfTypeBoardType.getBoardType() == null)
//							continue;
//						
//						if(boardType.equals(shelfTypeBoardType.getBoardType()))
//							shelfTypeBoardType.setBoardType(boardType);
//						
//						if(shelfTypeBoardType.getBoardType().getMotherBoardTypeBoardTypes() != null)
//						{
//							for (MotherBoardTypeBoardType motherBoardTypeBoardType : shelfTypeBoardType.getBoardType().getMotherBoardTypeBoardTypes())
//							{
//								if(boardType.equals(motherBoardTypeBoardType.getBoardType()))
//									motherBoardTypeBoardType.setBoardType(boardType);
//							}
//						}
//					}
//				}
//			}
//		}
//	}
//
//	private boolean checkPorts(Set<? extends IBoardTypePort> ports) {
//	    for (IBoardTypePort boardTypePort : ports)
//	    {
//	    	if(boardTypePort.getXPercentage() == null || boardTypePort.getYPercentage() == null)
//	    		return false;
//	    }
//	    return true;
//    }
	
	/*public Boolean getIf1PlusXCfg() {
		return if1PlusXCfg;
	}

	public void setIf1PlusXCfg(Boolean if1PlusXCfg) {
		this.if1PlusXCfg = if1PlusXCfg;
	}

	@Column(name ="EOSUPPORT")
	public Date getEosupport() {
		return eosupport;
	}
	
	public void setEosupport(Date eosupport) {
		this.eosupport = eosupport;
	}
	
	@Column(name ="EOSALE")
	public Date getEosale() {
		return eosale;
	}
	
	public void setEosale(Date eosale) {
		this.eosale = eosale;
	}
	
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
*/
	@Column(name = "AUTOXPICINCONECTIVESLOT")
	public Boolean getAutoXpicInConectiveSlot() {
		return autoXpicInConectiveSlot;
	}

	public void setAutoXpicInConectiveSlot(Boolean autoXpicInConectiveSlot) {
		this.autoXpicInConectiveSlot = autoXpicInConectiveSlot;
	}
	/*
	@Column(name = "family")
	public String getFamily() {
		return family;
	}

	public void setFamily(String family) {
		this.family = family;
	}
*/
	public LocalDateTime getInsertdate() {
		return this.insertdate;
	}

	public LocalDateTime getChangedate() {
		return this.changedate;
	}
}
