package com.nettom.ace.ucmdb.domain.model.networkservice;



import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;



@Entity(name = "NETWORK_SERVICE_TRAFFIC_PLAN")
public class NetworkServiceTrafficPlan extends Followed {

	private static final long serialVersionUID = -6406629703938229730L;

	private static String KEY_SEPARATOR="-";
	
	private NetworkServiceTechnology networkServiceTechnology;                      
	private Long workOrderNumber;               
	private String aEndNeId;                     
	private PossibleNodeType aEndNeType;
	private String aEndNeName;
	private String aEndPortKey;                  
	private String aEndPortCaption;
	private NeInterfaceType aEndPortKind;
	private Integer aEndPortIndex;
	private NodeInterfaceType aEndPortInterfaceType;
	private String aEndPortCustomDesc;
	private String aEndTribNoKey;               
	private String aEndTribNoCaption;
	private NeInterfaceType aEndTribNoKind;
	private Integer aEndTribNoIndex;
	private NodeInterfaceType aEndTribNoInterfaceType;
	private String aEndKlm;                   
	private String aEndUserSideDesc;            
	private String aEndAggPortKey;              
	private String aEndAggPortCaption;
	private NeInterfaceType aEndAggPortKind;
	private String aEndAggPortCustomDesc;
	private Integer aEndAggPortIndex;
	private String aEndAggKlm;               
	private String aEndMdfPort;              
	private String aEndMainMdfPortDesc;
	private String aEndVendorMdfPort;       
	private String aEndVendorMdfPortDesc;
	private String aEndOchPhotonicW;
	private String aEndOchPhotonicP;
	private String aEndOperatorOdfPort; 
	private String aEndOperatorOdfPortDesc; 
	private String aEndVendorOdfPort; 
	private String aEndVendorOdfPortDesc; 
	private String zEndNeId;   
	private String zEndNeName;
	private PossibleNodeType zEndNeType;                   
	private String zEndPortKey;                  
	private String zEndPortCaption;
	private NeInterfaceType zEndPortKind;
	private String zEndPortCustomDesc;
	private Integer zEndPortIndex;
	private NodeInterfaceType zEndPortInterfaceType;
	private String zEndTribNoKey;               
	private String zEndTribNoCaption;
	private NeInterfaceType zEndTribNoKind;
	private Integer zEndTribNoIndex;
	private NodeInterfaceType zEndTribNoInterfaceType;
	private String zEndKlm;                  
	private String zEndUserSideDesc;            
	private String zEndAggPortKey;              
	private String zEndAggPortCaption;
	private NeInterfaceType zEndAggPortKind;
	private String zEndAggPortCustomDesc;
	private Integer zEndAggPortIndex;
	private String zEndAggKlm;               
	private String zEndMdfPort;              
	private String zEndMainMdfPortDesc;
	private String zEndVendorMdfPort;       
	private String zEndVendorMdfPortDesc;
	private String networkServiceInfo;
	private Boolean isDeleted;
	private String deletedBy;
	private LocalDateTime deletionDate;
	private String versionId;
	private CircuitTransMode transmissionMode;
	private String restoredBy;
	private LocalDateTime restoreDate;

	private String zEndOchPhotonicW;
	private String zEndOchPhotonicP;
	private String zEndOperatorOdfPort; 
	private String zEndOperatorOdfPortDesc; 
	private String zEndVendorOdfPort; 
	private String zEndVendorOdfPortDesc; 
	private Integer zEndShelfIndex;
	private Integer zEndSlotIndex;
	private Integer aEndShelfIndex;
	private Integer aEndSlotIndex;
	
	public NetworkServiceTrafficPlan(){
		
	}
	
	public NetworkServiceTrafficPlan(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate) {
		this.id = id;
		this.insertBy = insertBy;
		this.insertdate = insertdate;
		this.changedby = changedby;
		this.changedate = changedate;
	}
	
	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "TECHNOLOGY")
	@Enumerated(EnumType.STRING)
	public NetworkServiceTechnology getNetworkServiceTechnology() {
		return networkServiceTechnology;
	}

	public void setNetworkServiceTechnology(NetworkServiceTechnology networkServiceTechnology) {
		this.networkServiceTechnology = networkServiceTechnology;
	}

	@Column(name = "WORK_ORDER_NUMBER")
	public Long getWorkOrderNumber() {
		return workOrderNumber;
	}

	@Transient
	public String getWorkOrderNumberKey() {
		if(networkServiceTechnology!=null && workOrderNumber!=null)
			return workOrderNumber+networkServiceTechnology.toString();
		return null;
	}

	public void setWorkOrderNumber(Long workOrderNumber) {
		this.workOrderNumber = workOrderNumber;
	}

	@Column(name = "A_END_NE_ID")
	public String getaEndNeId() {
		return aEndNeId;
	}

	public void setaEndNeId(String aEndNeId) {
		this.aEndNeId = aEndNeId;
	}

	@Column(name = "A_END_NE_NAME")
	public String getaEndNeName() {
		return aEndNeName;
	}

	public void setaEndNeName(String aEndNeName) {
		this.aEndNeName = aEndNeName;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "A_END_NE_TYPE")
	public PossibleNodeType getaEndNeType() {
		return aEndNeType;
	}

	public void setaEndNeType(PossibleNodeType aEndNeType) {
		this.aEndNeType = aEndNeType;
	}

	@Column(name = "A_END_PORT_KEY")
	public String getaEndPortKey() {
		return aEndPortKey;
	}

	public void setaEndPortKey(String aEndPortKey) {
		this.aEndPortKey = aEndPortKey;
	}

	@Column(name = "A_END_PORT_CAPTION")
	public String getaEndPortCaption() {
		return aEndPortCaption;
	}

	public void setaEndPortCaption(String aEndPortCaption) {
		this.aEndPortCaption = aEndPortCaption;
	}

	@Column(name = "A_END_TRIB_NO_KEY")
	public String getaEndTribNoKey() {
		return aEndTribNoKey;
	}

	public void setaEndTribNoKey(String aEndTribNoKey) {
		this.aEndTribNoKey = aEndTribNoKey;
	}

	@Column(name = "A_END_TRIB_NO_CAPTION")
	public String getaEndTribNoCaption() {
		return aEndTribNoCaption;
	}

	public void setaEndTribNoCaption(String aEndTribNoCaption) {
		this.aEndTribNoCaption = aEndTribNoCaption;
	}

	@Column(name = "A_END_USER_SIDE_DESC")
	public String getaEndUserSideDesc() {
		return aEndUserSideDesc;
	}

	public void setaEndUserSideDesc(String aEndUserSideDesc) {
		this.aEndUserSideDesc = aEndUserSideDesc;
	}
			
	@Column(name="A_END_OCH_PHOTONIC_P")
	public String getaEndOchPhotonicP() {
		return aEndOchPhotonicP;
	}

	public void setaEndOchPhotonicP(String aEndOchPhotonicP) {
		this.aEndOchPhotonicP = aEndOchPhotonicP;
	}
	
	@Column(name="A_END_OCH_PHOTONIC_W")
	public String getaEndOchPhotonicW() {
		return aEndOchPhotonicW;
	}

	public void setaEndOchPhotonicW(String aEndOchPhotonicW) {
		this.aEndOchPhotonicW = aEndOchPhotonicW;
	}
	
	@Column(name="A_END_OPERATOR_ODF_PORT")
	public String getaEndOperatorOdfPort() {
		return aEndOperatorOdfPort;
	}

	public void setaEndOperatorOdfPort(String aEndOperatorOdfPort) {
		this.aEndOperatorOdfPort = aEndOperatorOdfPort;
	}
	
	@Column(name="A_END_OPERATOR_ODF_DESC")
	public String getaEndOperatorOdfPortDesc() {
		return aEndOperatorOdfPortDesc;
	}

	public void setaEndOperatorOdfPortDesc(String aEndOperatorOdfPortDesc) {
		this.aEndOperatorOdfPortDesc = aEndOperatorOdfPortDesc;
	}
	
	@Column(name="A_END_VENDOR_ODF_PORT")
	public String getaEndVendorOdfPort() {
		return aEndVendorOdfPort;
	}

	public void setaEndVendorOdfPort(String aEndVendorOdfPort) {
		this.aEndVendorOdfPort = aEndVendorOdfPort;
	}
	
	@Column(name="A_END_VENDOR_ODF_DESC")
	public String getaEndVendorOdfPortDesc() {
		return aEndVendorOdfPortDesc;
	}

	public void setaEndVendorOdfPortDesc(String aEndVendorOdfPortDesc) {
		this.aEndVendorOdfPortDesc = aEndVendorOdfPortDesc;
	}

	@Column(name = "A_END_AGG_PORT_KEY")
	public String getaEndAggPortKey() {
		return aEndAggPortKey;
	}

	public void setaEndAggPortKey(String aEndAggPortKey) {
		this.aEndAggPortKey = aEndAggPortKey;
	}

	@Column(name = "A_END_AGG_PORT_CAPTION")
	public String getaEndAggPortCaption() {
		return aEndAggPortCaption;
	}

	public void setaEndAggPortCaption(String aEndAggPortCaption) {
		this.aEndAggPortCaption = aEndAggPortCaption;
	}

	@Column(name = "Z_END_NE_ID")
	public String getzEndNeId() {
		return zEndNeId;
	}

	public void setzEndNeId(String zEndNeId) {
		this.zEndNeId = zEndNeId;
	}

	@Column(name = "Z_END_NE_NAME")
	public String getzEndNeName() {
		return zEndNeName;
	}

	public void setzEndNeName(String zEndNeName) {
		this.zEndNeName = zEndNeName;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "Z_END_NE_TYPE")
	public PossibleNodeType getzEndNeType() {
		return zEndNeType;
	}

	public void setzEndNeType(PossibleNodeType zEndNeType) {
		this.zEndNeType = zEndNeType;
	}

	@Column(name = "Z_END_PORT_KEY")
	public String getzEndPortKey() {
		return zEndPortKey;
	}

	public void setzEndPortKey(String zEndPortKey) {
		this.zEndPortKey = zEndPortKey;
	}

	@Column(name = "Z_END_PORT_CAPTION")
	public String getzEndPortCaption() {
		return zEndPortCaption;
	}

	public void setzEndPortCaption(String zEndPortCaption) {
		this.zEndPortCaption = zEndPortCaption;
	}

	@Column(name = "Z_END_TRIB_NO_KEY")
	public String getzEndTribNoKey() {
		return zEndTribNoKey;
	}

	public void setzEndTribNoKey(String zEndTribNoKey) {
		this.zEndTribNoKey = zEndTribNoKey;
	}

	@Column(name = "Z_END_TRIB_NO_CAPTION")
	public String getzEndTribNoCaption() {
		return zEndTribNoCaption;
	}

	public void setzEndTribNoCaption(String zEndTribNoCaption) {
		this.zEndTribNoCaption = zEndTribNoCaption;
	}

	@Column(name = "Z_END_USER_SIDE_DESC")
	public String getzEndUserSideDesc() {
		return zEndUserSideDesc;
	}

	public void setzEndUserSideDesc(String zEndUserSideDesc) {
		this.zEndUserSideDesc = zEndUserSideDesc;
	}
	
	@Column(name="Z_END_SHELF_INDEX")
	public Integer getzEndShelfIndex() {
		return zEndShelfIndex;
	}

	public void setzEndShelfIndex(Integer zEndShelfIndex) {
		this.zEndShelfIndex = zEndShelfIndex;
	}
	
	@Column(name="A_END_SHELF_INDEX")
	public Integer getaEndShelfIndex() {
		return aEndShelfIndex;
	}

	public void setaEndShelfIndex(Integer aEndShelfIndex) {
		this.aEndShelfIndex = aEndShelfIndex;
	}
	
	@Column(name="Z_END_SLOT_INDEX")
	public Integer getzEndSlotIndex() {
		return zEndSlotIndex;
	}

	public void setzEndSlotIndex(Integer zEndSlotIndex) {
		this.zEndSlotIndex = zEndSlotIndex;
	}
	
	@Column(name="A_END_SLOT_INDEX")
	public Integer getaEndSlotIndex() {
		return aEndSlotIndex;
	}

	public void setaEndSlotIndex(Integer aEndSlotIndex) {
		this.aEndSlotIndex = aEndSlotIndex;
	}
		
	@Column(name="Z_END_OCH_PHOTONIC_P")
	public String getzEndOchPhotonicP() {
		return zEndOchPhotonicP;
	}

	public void setzEndOchPhotonicP(String zEndOchPhotonicP) {
		this.zEndOchPhotonicP = zEndOchPhotonicP;
	}
	
	@Column(name="Z_END_OCH_PHOTONIC_W")
	public String getzEndOchPhotonicW() {
		return zEndOchPhotonicW;
	}

	public void setzEndOchPhotonicW(String zEndOchPhotonicW) {
		this.zEndOchPhotonicW = zEndOchPhotonicW;
	}
	
	@Column(name="Z_END_OPERATOR_ODF_PORT")
	public String getzEndOperatorOdfPort() {
		return zEndOperatorOdfPort;
	}

	public void setzEndOperatorOdfPort(String zEndOperatorOdfPort) {
		this.zEndOperatorOdfPort = zEndOperatorOdfPort;
	}
	
	@Column(name="Z_END_OPERATOR_ODF_DESC")
	public String getzEndOperatorOdfPortDesc() {
		return zEndOperatorOdfPortDesc;
	}

	public void setzEndOperatorOdfPortDesc(String zEndOperatorOdfPortDesc) {
		this.zEndOperatorOdfPortDesc = zEndOperatorOdfPortDesc;
	}
	
	@Column(name="Z_END_VENDOR_ODF_PORT")
	public String getzEndVendorOdfPort() {
		return zEndVendorOdfPort;
	}

	public void setzEndVendorOdfPort(String zEndVendorOdfPort) {
		this.zEndVendorOdfPort = zEndVendorOdfPort;
	}
	
	@Column(name="Z_END_VENDOR_ODF_DESC")
	public String getzEndVendorOdfPortDesc() {
		return zEndVendorOdfPortDesc;
	}

	public void setzEndVendorOdfPortDesc(String zEndVendorOdfPortDesc) {
		this.zEndVendorOdfPortDesc = zEndVendorOdfPortDesc;
	}
	
	@Column(name = "Z_END_AGG_PORT_KEY")
	public String getzEndAggPortKey() {
		return zEndAggPortKey;
	}

	public void setzEndAggPortKey(String zEndAggPortKey) {
		this.zEndAggPortKey = zEndAggPortKey;
	}

	@Column(name = "Z_END_AGG_PORT_CAPTION")
	public String getzEndAggPortCaption() {
		return zEndAggPortCaption;
	}

	public void setzEndAggPortCaption(String zEndAggPortCaption) {
		this.zEndAggPortCaption = zEndAggPortCaption;
	}

	@Column(name = "NETWORK_SERVICE_INFO_ID")
	public String getNetworkServiceInfo() {
		return networkServiceInfo;
	}
	public void setNetworkServiceInfo(String networkServiceInfo) {
		this.networkServiceInfo = networkServiceInfo;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name="A_END_PORT_CUSTOM_DESC")
	public String getaEndPortCustomDesc() {
		return aEndPortCustomDesc;
	}

	public void setaEndPortCustomDesc(String aEndPortCustomDesc) {
		this.aEndPortCustomDesc = aEndPortCustomDesc;
	}

	@Column(name="A_END_AGG_PORT_CUSTOM_DESC")
	public String getaEndAggPortCustomDesc() {
		return aEndAggPortCustomDesc;
	}

	public void setaEndAggPortCustomDesc(String aEndAggPortCustomDesc) {
		this.aEndAggPortCustomDesc = aEndAggPortCustomDesc;
	}

	@Column(name="Z_END_PORT_CUSTOM_DESC")
	public String getzEndPortCustomDesc() {
		return zEndPortCustomDesc;
	}

	public void setzEndPortCustomDesc(String zEndPortCustomDesc) {
		this.zEndPortCustomDesc = zEndPortCustomDesc;
	}

	@Column(name="Z_END_AGG_PORT_CUSTOM_DESC")
	public String getzEndAggPortCustomDesc() {
		return zEndAggPortCustomDesc;
	}

	public void setzEndAggPortCustomDesc(String zEndAggPortCustomDesc) {
		this.zEndAggPortCustomDesc = zEndAggPortCustomDesc;
	}

	@Column(name="A_END_PORT_INDEX")
	public Integer getaEndPortIndex() {
		return aEndPortIndex;
	}

	public void setaEndPortIndex(Integer aEndPortIndex) {
		this.aEndPortIndex = aEndPortIndex;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name="A_END_PORT_INTERFACE_TYPE")
	public NodeInterfaceType getaEndPortInterfaceType() {
		return aEndPortInterfaceType;
	}

	public void setaEndPortInterfaceType(NodeInterfaceType aEndPortInterfaceType) {
		this.aEndPortInterfaceType = aEndPortInterfaceType;
	}

	@Column(name="A_END_AGG_PORT_INDEX")
	public Integer getaEndAggPortIndex() {
		return aEndAggPortIndex;
	}

	public void setaEndAggPortIndex(Integer aEndAggPortIndex) {
		this.aEndAggPortIndex = aEndAggPortIndex;
	}

	@Column(name="Z_END_PORT_INDEX")
	public Integer getzEndPortIndex() {
		return zEndPortIndex;
	}

	public void setzEndPortIndex(Integer zEndPortIndex) {
		this.zEndPortIndex = zEndPortIndex;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name="Z_END_PORT_INTERFACE_TYPE")
	public NodeInterfaceType getzEndPortInterfaceType() {
		return zEndPortInterfaceType;
	}

	public void setzEndPortInterfaceType(NodeInterfaceType zEndPortInterfaceType) {
		this.zEndPortInterfaceType = zEndPortInterfaceType;
	}

	@Column(name="Z_END_AGG_PORT_INDEX")
	public Integer getzEndAggPortIndex() {
		return zEndAggPortIndex;
	}

	public void setzEndAggPortIndex(Integer zEndAggPortIndex) {
		this.zEndAggPortIndex = zEndAggPortIndex;
	}

	@Column(name="IS_DELETED")
	public Boolean getIsDeleted() {
		if(isDeleted==null)
			return false;
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	
	@Column(name = "DELETED_BY")
	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}

	@Column(name = "DELETION_DATE")
	public LocalDateTime getDeletionDate() {
		return deletionDate;
	}

	public void setDeletionDate(LocalDateTime deletionDate) {
		this.deletionDate = deletionDate;
	}


	@Column(name="A_END_TRIB_NO_INDEX")
	public Integer getaEndTribNoIndex() {
		return aEndTribNoIndex;
	}

	public void setaEndTribNoIndex(Integer aEndTribNoIndex) {
		this.aEndTribNoIndex = aEndTribNoIndex;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name="A_END_TRIB_NO_INTERFACE_TYPE")
	public NodeInterfaceType getaEndTribNoInterfaceType() {
		return aEndTribNoInterfaceType;
	}

	public void setaEndTribNoInterfaceType(NodeInterfaceType aEndTribNoInterfaceType) {
		this.aEndTribNoInterfaceType = aEndTribNoInterfaceType;
	}


	@Column(name="A_END_KLM")
	public String getaEndKlm() {
		return aEndKlm;
	}



	public void setaEndKlm(String aEndKlm) {
		this.aEndKlm = aEndKlm;
	}


	@Column(name="A_END_AGG_KLM")
	public String getaEndAggKlm() {
		return aEndAggKlm;
	}



	public void setaEndAggKlm(String aEndAggKlm) {
		this.aEndAggKlm = aEndAggKlm;
	}


	@Column(name="Z_END_TRIB_NO_INDEX")
	public Integer getzEndTribNoIndex() {
		return zEndTribNoIndex;
	}



	public void setzEndTribNoIndex(Integer zEndTribNoIndex) {
		this.zEndTribNoIndex = zEndTribNoIndex;
	}

	@Enumerated(EnumType.STRING)
	@Column(name="Z_END_TRIB_NO_INTERFACE_TYPE")
	public NodeInterfaceType getzEndTribNoInterfaceType() {
		return zEndTribNoInterfaceType;
	}

	public void setzEndTribNoInterfaceType(NodeInterfaceType zEndTribNoInterfaceType) {
		this.zEndTribNoInterfaceType = zEndTribNoInterfaceType;
	}



	@Column(name="Z_END_KLM")
	public String getzEndKlm() {
		return zEndKlm;
	}



	public void setzEndKlm(String zEndKlm) {
		this.zEndKlm = zEndKlm;
	}


	@Column(name="Z_END_AGG_KLM")
	public String getzEndAggKlm() {
		return zEndAggKlm;
	}

	public void setzEndAggKlm(String zEndAggKlm) {
		this.zEndAggKlm = zEndAggKlm;
	}

	@Column(name="A_END_MDF_PORT")
	public String getaEndMdfPort() {
		return aEndMdfPort;
	}

	public void setaEndMdfPort(String aEndMdfPort) {
		this.aEndMdfPort = aEndMdfPort;
	}

	@Column(name="A_END_VENDOR_MDF_PORT")
	public String getaEndVendorMdfPort() {
		return aEndVendorMdfPort;
	}

	public void setaEndVendorMdfPort(String aEndVendorMdfPort) {
		this.aEndVendorMdfPort = aEndVendorMdfPort;
	}


	@Column(name="Z_END_MDF_PORT")
	public String getzEndMdfPort() {
		return zEndMdfPort;
	}

	public void setzEndMdfPort(String zEndMdfPort) {
		this.zEndMdfPort = zEndMdfPort;
	}

	@Column(name="Z_END_VENDOR_MDF_PORT")
	public String getzEndVendorMdfPort() {
		return zEndVendorMdfPort;
	}

	public void setzEndVendorMdfPort(String zEndVendorMdfPort) {
		this.zEndVendorMdfPort = zEndVendorMdfPort;
	}


	@Column(name = "TRANSMISSION_MODE")
	@Enumerated(EnumType.STRING)
	public CircuitTransMode getTransmissionMode() {
		return transmissionMode;
	}

	public void setTransmissionMode(CircuitTransMode transmissionMode) {
		this.transmissionMode = transmissionMode;
	}

	@Column(name = "A_END_MAIN_MDF_DESC")
	public String getaEndMainMdfPortDesc() {
		return aEndMainMdfPortDesc;
	}

	public void setaEndMainMdfPortDesc(String aEndMainMdfPortDesc) {
		this.aEndMainMdfPortDesc = aEndMainMdfPortDesc;
	}

	@Column(name = "A_END_VENDOR_MDF_DESC")
	public String getaEndVendorMdfPortDesc() {
		return aEndVendorMdfPortDesc;
	}

	public void setaEndVendorMdfPortDesc(String aEndVendorMdfPortDesc) {
		this.aEndVendorMdfPortDesc = aEndVendorMdfPortDesc;
	}

	@Column(name = "Z_END_MAIN_MDF_DESC")
	public String getzEndMainMdfPortDesc() {
		return zEndMainMdfPortDesc;
	}

	public void setzEndMainMdfPortDesc(String zEndMainMdfPortDesc) {
		this.zEndMainMdfPortDesc = zEndMainMdfPortDesc;
	}

	@Column(name = "Z_END_VENDOR_MDF_DESC")
	public String getzEndVendorMdfPortDesc() {
		return zEndVendorMdfPortDesc;
	}

	public void setzEndVendorMdfPortDesc(String zEndVendorMdfPortDesc) {
		this.zEndVendorMdfPortDesc = zEndVendorMdfPortDesc;
	}

	@Column(name = "A_END_PORT_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getaEndPortKind() {
		return aEndPortKind;
	}

	public void setaEndPortKind(NeInterfaceType aEndPortKind) {
		this.aEndPortKind = aEndPortKind;
	}
	
	@Column(name = "A_END_TRIB_NO_KIND ")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getaEndTribNoKind() {
		return aEndTribNoKind;
	}

	public void setaEndTribNoKind(NeInterfaceType aEndTribNoKind) {
		this.aEndTribNoKind = aEndTribNoKind;
	}

	@Column(name = "A_END_AGG_PORT_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getaEndAggPortKind() {
		return aEndAggPortKind;
	}

	public void setaEndAggPortKind(NeInterfaceType aEndAggPortKind) {
		this.aEndAggPortKind = aEndAggPortKind;
	}

	@Column(name = "Z_END_PORT_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getzEndPortKind() {
		return zEndPortKind;
	}

	public void setzEndPortKind(NeInterfaceType zEndPortKind) {
		this.zEndPortKind = zEndPortKind;
	}

	@Column(name = "Z_END_TRIB_NO_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getzEndTribNoKind() {
		return zEndTribNoKind;
	}

	public void setzEndTribNoKind(NeInterfaceType zEndTribNoKind) {
		this.zEndTribNoKind = zEndTribNoKind;
	}

	@Column(name = "Z_END_AGG_PORT_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getzEndAggPortKind() {
		return zEndAggPortKind;
	}

	public void setzEndAggPortKind(NeInterfaceType zEndAggPortKind) {
		this.zEndAggPortKind = zEndAggPortKind;
	}	
	
	@Column(name = "RESTORED_BY")
	public String getRestoredBy() {
		return restoredBy;
	}

	public void setRestoredBy(String restoredBy) {
		this.restoredBy = restoredBy;
	}
	
	@Column(name = "RESTORATION_DATE")
	public LocalDateTime getRestoreDate() {
		return restoreDate;
	}

	public void setRestoreDate(LocalDateTime restoreDate) {
		this.restoreDate = restoreDate;
	}
	
	@Transient
	public String getaEndKey(){	
		if(getaEndNeType()!=null && getaEndNeName()!=null){
			if(NetworkServiceTechnology.IP.equals(getNetworkServiceTechnology()) && getaEndPortKey()!=null){
				return getaEndNeType()+KEY_SEPARATOR+getaEndNeName()+KEY_SEPARATOR+getaEndPortKey();
			}

			if((NetworkServiceTechnology.SDH.equals(getNetworkServiceTechnology())||
					NetworkServiceTechnology.SDH_HP.equals(getNetworkServiceTechnology())) && getaEndTribNoKey()!=null){
				if(NodeInterfaceType.E1.equals(getaEndTribNoInterfaceType())){
					return getaEndNeType()+KEY_SEPARATOR+getaEndNeName()+KEY_SEPARATOR+getaEndTribNoKey();
				}
				if(getaEndKlm()!=null){
					return getaEndNeType()+KEY_SEPARATOR+getaEndNeName()+KEY_SEPARATOR+getaEndTribNoKey()
					+KEY_SEPARATOR+getaEndKlm();
				}
			}	
		}
		return null;
	}
	
	@Transient
	public String getzEndKey(){	
		if(getzEndNeType()!=null && getzEndNeName()!=null){
			if(NetworkServiceTechnology.IP.equals(getNetworkServiceTechnology()) && getzEndPortKey()!=null){
				return getzEndNeType()+KEY_SEPARATOR+getzEndNeName()+KEY_SEPARATOR+getzEndPortKey();
			}

			if((NetworkServiceTechnology.SDH.equals(getNetworkServiceTechnology())||
					NetworkServiceTechnology.SDH_HP.equals(getNetworkServiceTechnology())) && getzEndTribNoKey()!=null){
				if(NodeInterfaceType.E1.equals(getzEndTribNoInterfaceType())){
					return getzEndNeType()+KEY_SEPARATOR+getzEndNeName()+KEY_SEPARATOR+getzEndTribNoKey();
				}
				if(getzEndKlm()!=null){
					return getzEndNeType()+KEY_SEPARATOR+getzEndNeName()+KEY_SEPARATOR+getzEndTribNoKey()
					+KEY_SEPARATOR+getzEndKlm();
				}
			}	
		}
		return null;
	}
	
	
	@Transient
	public String getKey(){
		String key=null;
		String aEndKey=getaEndKey();
		String zEndKey=getzEndKey();
		if(aEndKey!=null)
			key=aEndKey;
		
		if(zEndKey!=null)
			key+=KEY_SEPARATOR+zEndKey;
		
		return key;
	}
	
	public static Map<String,NetworkServiceTrafficPlan> getNetworkServiceTrafficPlansByaEndKey(List<NetworkServiceTrafficPlan> serviceTrafficPlans){
		Map<String,NetworkServiceTrafficPlan> res = new HashMap<>();
		if(serviceTrafficPlans!=null && !serviceTrafficPlans.isEmpty()){
			String key=null;
			for (NetworkServiceTrafficPlan networkServiceTrafficPlan : serviceTrafficPlans) {
				key= networkServiceTrafficPlan.getaEndKey();
				if(key!=null){
					res.put(key, networkServiceTrafficPlan);
				}	
			}
		}
		return res;
	}
	
	public static Map<String,NetworkServiceTrafficPlan> getNetworkServiceTrafficPlansByzEndKey(List<NetworkServiceTrafficPlan> serviceTrafficPlans){
		Map<String,NetworkServiceTrafficPlan> res = new HashMap<>();
		if(serviceTrafficPlans!=null && !serviceTrafficPlans.isEmpty()){
			String key=null;
			for (NetworkServiceTrafficPlan networkServiceTrafficPlan : serviceTrafficPlans) {
				key= networkServiceTrafficPlan.getzEndKey();
				if(key!=null){
					res.put(key, networkServiceTrafficPlan);
				}	
			}
		}
		return res;
	}
}

