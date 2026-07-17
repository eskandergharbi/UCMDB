package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.catalog.QIduType;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.SatelliteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.mpls.QSupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.SupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValuePK;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CCInformation;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QCCInformation;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.repository.version.IduRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.IduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SatelliteCategoryService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveElementAttributeTypeValueService;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class IduService extends NetworkElementService<Idu, String, IduRepository> {

	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;

	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;

	@Autowired
	private TrafficManager trafficManager;

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;

	@Autowired
	private NetworkElementDumpService networkElementDumpService;

	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;

	@Autowired
	private LogicalCircuitService logicalCircuitService;

	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private CCInformationService cCInformationService;
	@Autowired
	private PassiveElementService passiveElementService;

	@Autowired
	private IduTypeService iduTypeService;

	@Autowired
	private SupportedProtocolService supportedProtocolService;
	@Autowired
	private NodeBoardService nodeBoardService;
	@Autowired
	private RoutingTableRecordService routingTableRecordService;
	@Autowired
	private IsisRoutingProtocolService isisRoutingProtocolService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private StaticRoutingProtocolService staticRoutingProtocolService;
	@Autowired
	private PassiveElementAttributeTypeValueService passiveElementAttributeTypeValueService;
	@Autowired
	private AttributeService attributeService;
	@Autowired
	private SatelliteCategoryService satelliteCategoryService;

	public static final String PASSIVE_NODE_CATEGORY_SATELLITE_ODU="Satellite-ODU";
	public static final String PASSIVE_NODE_CATEGORY_SATELLITE_LNB="Satellite-LNB";
	public static final String PASSIVE_NODE_CATEGORY_SATELLITE_LICENSE="Satellite-License";
	public static final String PASSIVE_NODE_VSAT_ATTRIBUTE_NAME="VSAT-IDU";
	public static final String PASSIVE_NODE_NAME_ATTRIBUTE="Name";

	public void updateIduType(String iduId, String iduTypeId) {

		Idu idu=loadById(iduId);
		idu.setType(iduTypeId);
		save(idu);
	}

	@Transactional
	public void deleteIdu(InvIdu node) throws UcmdbException {

		Idu idu = null;
		if (node != null)
			idu = loadById(node.getId());
		if (idu != null) {
			historyDeletedItemService.considerItem(idu);
			warehouseHistoryTrackerService.considerItem(idu);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			circuitTrafficService.deleteCircuitAndCircuitDestForNode(node);

			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(idu, idu.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, idu.getVersionId());
			trafficManager.deleteLevel1Link(idu, idu.getVersionId());
			logicalCircuitService.deleteRelatedLogicalCircuits(idu.getId(),  idu.getVersionId());

			for (TelecomNodeBean<?> circuit : nodesToDeleteRoute)
			{
				if(circuit instanceof CircuitTraffic)
				{
					circuitTrafficService.deleteCircuitTraffic(circuit.getID_NPT(), true, idu.getVersionId());
				}
			}
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, idu.getVersionId());

			for (CCInformation ccInfo : cCInformationService.findAnyMatching(QCCInformation.cCInformation.nodeId.eq(idu.getId())))
			{
				cCInformationService.delete(ccInfo);
			}


			pointTemplateElementsService.deleteRelatedPointTemplateElements(idu.getId());

			logicalInterfaceService.deleteLoopbackInterfacesForNode(idu.getID_NPT(), idu.getVersionId(),idu.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(idu, idu.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(idu.getVersionId(), idu.getId());

			_checkAndDeleteVsatIduRelatedPassiveElements(idu,
					idu.getVersionId());
			delete(idu);
			siteComponentService.saveSiteComponent(idu, idu.getVersionId());

		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));



	}
	
	@Transactional
	public Idu saveIdu(InvIdu invNode, String versionId, boolean csvImport) throws UcmdbException {
		try {
		Idu iduBean = null;
		String iduOldName=null;
		if (invNode.getId() != null) {
			iduBean = loadById(invNode.getId());
			if (iduBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Idu"));
			}
		} else {
			iduBean = new Idu();
			iduBean.setId(getIdStatic());
			invNode.setId(iduBean.getId());
		}
		iduOldName=iduBean.getElementName();
		validateNameAndObjectId(invNode, versionId);

		iduBean.setName(invNode.getName());
		iduBean.setObjectId(invNode.getObjectId());
		iduBean.setVersionId(versionId);
		iduBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		netStatusService.setStatus(iduBean, invNode.getInvNetStatus(), invNode.getProvisionedDate());
		
		IduType currentType = null;
		iduBean.setType(invNode.getTypeId());
		String idType = iduBean.getType();
		if ( idType != null) currentType = UcmdbServiceProvider.getInstance().getIduTypeService().loadById(idType);
		
		IduType aIduTypeBean = null;
		if (invNode.getTypeId() != null)
			aIduTypeBean = iduTypeService.loadById(invNode.getTypeId());
		if(iduBean.getType()!=null) {
			if (currentType!=null && currentType.getName() != null) {
				if (!(currentType.getId().equals(invNode.getTypeId()))) {
					if (versionService.checkIfTransmissionLinksAreAlreadyConnected(iduBean.getId(),iduBean.getVersionId()))
						throw new ValidationException(
								UcmdbI18nManager.getTextParam("ucmdb.exception.edit.node.transmissionLinkAlreadyConnected",
										iduBean.getType(), iduBean.getName(),
										iduBean.getId()));
				}
			}
			
		}
		if((aIduTypeBean!=null) && !getNeIdSupport(aIduTypeBean.getId()) && (invNode.getNeId()!=null) && !invNode.getNeId().isEmpty()) {
			throw new ValidationException(
					UcmdbI18nManager.getText("ucmdb.exception.idu.neid.unsupported"));
		}
		iduBean.setNeId(invNode.getNeId());
		if (aIduTypeBean == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.iduType.undefined.idu",
					invNode.getType().getName(), invNode.getName()));
		}
		Boolean isTypeChanged = false;
		if(aIduTypeBean != null)
		{
			boolean newtypePwAware = getPwAware(aIduTypeBean.getId());
			if (iduBean.getEnablePW() != newtypePwAware) {

				trafficManager.getDownstramNodes(iduBean, iduBean.getVersionId());
				trafficManager.deleteTrafficForNodes(Arrays.asList(iduBean), versionId);
				iduBean.setEnablePW(newtypePwAware);
			}
			
			if(currentType == null || !currentType.getId().equals(aIduTypeBean.getId())) {
				isTypeChanged = true;
			}
			if(currentType!=null && !aIduTypeBean.getName().toUpperCase().equals(currentType.getName().toUpperCase())) {
				physicalConfigurationService.removePhysicalConfiguration(invNode, currentType, aIduTypeBean);
				iduBean.setType(aIduTypeBean.getId());
				invNode.setTypeModel(aIduTypeBean.getTypeModel());
			}
		}
		Site currentSite = versionService.getSite(versionId, iduBean.getSite());
		Site newSite = null;
		if (invNode.getSiteId() != null && !invNode.getSiteId().isEmpty())
			newSite = siteService.loadById(invNode.getSiteId());
		siteService.updateSiteBean(iduBean, currentSite, newSite);
		if (newSite != null) {
			iduBean.setSite(newSite.getId());
			iduBean.setVersionId(newSite.getVersionId());
		}
		iduBean.setSatelliteCategory(iduBean.getSatelliteCategory());
		if(invNode.getExternalCode()!=null)
			iduBean.setExternalCode(invNode.getExternalCode());
		if(invNode.getPreCfg()!=null)
			iduBean.setPreCfg(invNode.getPreCfg());
		trafficManager.editRoutePieces(iduBean); // repace the pieces manage part
		if (aIduTypeBean != null) {



			String type = aIduTypeBean.getName();

			boolean hasRoutingTable, hasStatic, hasOspf, hasIsis, hasXpic,isTunnelNode;
			if (invNode.getRoutingTableAbility() != null)
				hasRoutingTable = invNode.getRoutingTableAbility();
			else
				hasRoutingTable = iduTypeService.isSupportedProtocol(aIduTypeBean.getId(),
						SupportedProtocols.IPROUTINGTABLE);

			if (invNode.getStaticRoutingAbility() != null)
				hasStatic = invNode.getStaticRoutingAbility();

			else
				hasStatic = iduTypeService.isSupportedProtocol(aIduTypeBean.getId(),
						SupportedProtocols.STATICROUTINGPROTOCOL);

			if (invNode.getOspfRoutingAbility() != null)
				hasOspf = invNode.getOspfRoutingAbility();

			else
				hasOspf = iduTypeService.isSupportedProtocol(aIduTypeBean.getId(),
						SupportedProtocols.OSPFROUTINGPROTOCOL);

			if (invNode.getIsisRoutingAbility() != null)
				hasIsis = invNode.getIsisRoutingAbility();

			else
				hasIsis = iduTypeService.isSupportedProtocol(aIduTypeBean.getId(),
						SupportedProtocols.ISISROUTINGPROTOCOL);

			if (invNode.getXpicAbility() != null)
				hasXpic = invNode.getXpicAbility();

			else
				hasXpic = iduTypeService.isSupportedProtocol(aIduTypeBean.getId(),
						SupportedProtocols.IPROUTINGTABLE);

			if (invNode.getIsTunnelNode() != null)
				isTunnelNode = invNode.getIsTunnelNode();

			else
				isTunnelNode = iduTypeService.isSupportedProtocol(aIduTypeBean.getId(), SupportedProtocols.TUNNEL);

			for (NodeBoard boardBean : nodeBoardService.findByNodeId(iduBean.getId(),iduBean.getVersionId()).values())
			{
				if(boardBean.isXpicBoard() && !hasXpic)
				{
					new UcmdbException(UcmdbI18nManager.getTextParam("exception.xpic.ability.could.not.be.removed.xpic.configuration.exists", invNode.getName()));
				}
			}

			List<RoutingTableRecord> records = new ArrayList<RoutingTableRecord>();
			records.addAll(versionService.getValidRoutingTableRecordsByNodeId(versionId, iduBean.getID_NPT()));
			GlobalStaticRoutingProtocol globalStaticRoutingProtocol = versionService
					.getGlobalStaticRoutingProtocolByNodeId(versionId, iduBean.getID_NPT());
			Collection<OspfRoutingProtocol> ospfProtocols = versionService.getOspfRoutingByNodeId(versionId,
					iduBean.getID_NPT());
			Collection<IsisRoutingProtocol> isisProtocols = versionService.getIsisProtocolByNodeId(versionId,
					iduBean.getID_NPT());
			Collection<LogicalCircuit> circuits = versionService.getLogicalCircuitsPassingByNodeId(versionId,iduBean.getID_NPT());

			if (records != null && records.size() > 0 && !hasRoutingTable) {
				for (RoutingTableRecord record : records) {
					routingTableRecordService.delete(record);
				}

			}
			if (globalStaticRoutingProtocol != null && !hasStatic) {
				List<StaticRoutingProtocol> staticProtocols = staticRoutingProtocolService
						.findByGlobalStaticRoutingProtocolIdAndVersionId(globalStaticRoutingProtocol.getId(),
								versionId);

				for (StaticRoutingProtocol record : staticProtocols) {
					staticRoutingProtocolService.deleteStaticRoute(record.getId(), globalStaticRoutingProtocol,
							versionId);
				}
			}
			if (ospfProtocols != null && ospfProtocols.size() > 0 && !hasOspf) {
				for (OspfRoutingProtocol protocol : ospfProtocols) {
					ospfRoutingProtocolService.deleteOspfRoutingProtocol(protocol.getId(), versionId);
				}

			}
			if (isisProtocols.size() > 0 && !hasIsis) {
				for (IsisRoutingProtocol protocol : isisProtocols) {
					isisRoutingProtocolService.deleteIsIsRoutingProtocol(protocol, versionId);
				}
			}

			if (circuits != null && !circuits.isEmpty() && !isTunnelNode) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager
						.getTextParam("exception.tunnel.protocol.ability.could.not.be.removed", invNode.getName()));
				throw e;
			}
			iduBean.setRoutingTableAbility(hasRoutingTable);
			iduBean.setStaticRoutingAbility(hasStatic);
			iduBean.setOspfRoutingAbility(hasOspf);
			iduBean.setIsisRoutingAbility(hasIsis);
			iduBean.setTunnelNode(isTunnelNode);
			iduBean.setDocketNo(invNode.getDocketNo());
			iduBean.setFarEndSiteId(invNode.getFarEndSiteId());
		}
		
		_checkAndUpdateVsatIduRelatedPassiveElements(iduBean, iduOldName,currentSite,newSite,versionId);
 			save(iduBean);
 			if(isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invNode, versionId, aIduTypeBean.getTypeModel(), aIduTypeBean.getDefaultBoardType());
 			}

		return iduBean;
		}catch (Exception e) {
			e.printStackTrace();
			throw new UcmdbException(e.getMessage());
		}
	}
	private void _checkAndUpdateVsatIduRelatedPassiveElements(Idu idu,String iduOldName,Site currentSite, Site newSite, String versionId) throws UcmdbException{
		IduType iduType =(idu.getType()==null)?null: iduTypeService.findAnyMatching(QIduType.iduType.id.eq(idu.getType())).stream().findFirst().orElse(null);

		if(iduOldName!=null && idu!=null && idu.getType()!=null && IduTypeCategory.VSAT_IDU.equals(iduType.getIduTypeCategory()) && currentSite!=null && newSite!=null){
			if(!iduOldName.equalsIgnoreCase(idu.getName()) || !currentSite.getID_NPT().equals(newSite.getID_NPT()) ){
				_updateVsatIduReleatedPassiveElement(idu, iduOldName, versionId, PASSIVE_NODE_CATEGORY_SATELLITE_ODU);
				_updateVsatIduReleatedPassiveElement(idu, iduOldName, versionId, PASSIVE_NODE_CATEGORY_SATELLITE_LNB);
				_updateVsatIduReleatedPassiveElement(idu, iduOldName, versionId, PASSIVE_NODE_CATEGORY_SATELLITE_LICENSE);
			}
		}
	}
	private void _checkAndDeleteVsatIduRelatedPassiveElements(Idu idu,String versionId) throws UcmdbException{
		IduType iduType = (idu.getType()==null)?null:iduTypeService.findAnyMatching(QIduType.iduType.id.eq(idu.getType())).stream().findFirst().orElse(null);
		if(idu!=null && idu.getType()!=null && IduTypeCategory.VSAT_IDU.equals(iduType.getIduTypeCategory())){
			_deleteVsatIduReleatedPassiveElement(idu,versionId, PASSIVE_NODE_CATEGORY_SATELLITE_ODU);
			_deleteVsatIduReleatedPassiveElement(idu,versionId, PASSIVE_NODE_CATEGORY_SATELLITE_LNB);
			_deleteVsatIduReleatedPassiveElement(idu,versionId, PASSIVE_NODE_CATEGORY_SATELLITE_LICENSE);
		}
	}

	private void _deleteVsatIduReleatedPassiveElement(Idu idu,String versionId,String passiveNodeCategory) throws UcmdbException{
		try{
			List<PassiveNode> passiveNodes=null;
			passiveNodes= passiveElementService.getPassiveNodesByCategoryNameAndAttibuteValue(passiveNodeCategory, CategoryType.NODE, PASSIVE_NODE_VSAT_ATTRIBUTE_NAME, idu.getName(), versionId);
			if(passiveNodes!=null & !passiveNodes.isEmpty()){
				for (PassiveNode passiveNode : passiveNodes) {
					passiveElementService.deletePassiveNode(passiveNode,versionId);
				}
			}
		}catch (Exception e) {
			e.printStackTrace();
			throw new UcmdbException("Error while deleting vsat Idu releated passive elements \n "+e.getMessage());
		}
	}
	public boolean getNeIdSupport(String iduTypeId) {

		SupportedProtocol supportedProtocol = supportedProtocolService
				.findAnyMatching(QSupportedProtocol.supportedProtocol1.id.eq(iduTypeId)
						.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(SupportedProtocols.NEID)))
				.stream().findFirst().orElse(null);
		if (supportedProtocol != null)
			return true;
		return false;
	}
	public boolean getPwAware(String iduTypeId) {

		SupportedProtocol supportedProtocol = supportedProtocolService
				.findAnyMatching(QSupportedProtocol.supportedProtocol1.iduTypeId.eq(iduTypeId)
						.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(SupportedProtocols.PW_AWARE)))
				.stream().findFirst().orElse(null);
		if (supportedProtocol != null)
			return true;
		return false;
	}
	@Transactional
	private void _updateVsatIduReleatedPassiveElement(Idu idu,String iduOldName,String versionId,String passiveNodeCategory) throws UcmdbException{
		try{
			Attribute vsaIduAttribute =attributeService.getAttributeByCategoryAndName(passiveNodeCategory, CategoryType.NODE, PASSIVE_NODE_VSAT_ATTRIBUTE_NAME);
			Attribute nameAttribute =attributeService.getAttributeByCategoryAndName(passiveNodeCategory, CategoryType.NODE, PASSIVE_NODE_NAME_ATTRIBUTE);
			List<PassiveNode> passiveNodes=null;
			if(vsaIduAttribute!=null){
				passiveNodes= passiveElementService.getPassiveNodesByCategoryNameAndAttibuteValue(passiveNodeCategory, CategoryType.NODE, PASSIVE_NODE_VSAT_ATTRIBUTE_NAME, iduOldName, versionId);
				if(passiveNodes!=null & !passiveNodes.isEmpty()){
					String passiveElementName= getRelatedPassiveElementName(idu, passiveNodeCategory);
					for (PassiveNode passiveNode : passiveNodes) {
						passiveNode.setSite(idu.getSite());
						passiveNode.setName(passiveElementName);
						PassiveElementAttributeTypeValuePK vsatId=new PassiveElementAttributeTypeValuePK();
						vsatId.setElement(passiveNode.getId());
						vsatId.setAttribute(vsaIduAttribute.getId());
						PassiveElementAttributeTypeValue  vsaIduAttributeValue=passiveElementAttributeTypeValueService.loadById(vsatId);
						if(vsaIduAttributeValue!=null){
							vsaIduAttributeValue.setValue(SerializationUtils.serializeBase64(idu.getName()));
							passiveElementAttributeTypeValueService.save(vsaIduAttributeValue) ;
						}
						PassiveElementAttributeTypeValuePK nameAttId=new PassiveElementAttributeTypeValuePK();
						nameAttId.setElement(passiveNode.getId());
						vsatId.setAttribute(nameAttribute.getId());
						PassiveElementAttributeTypeValue  nameAttValue=passiveElementAttributeTypeValueService.loadById(vsatId);
						if(nameAttValue!=null){
							nameAttValue.setValue(SerializationUtils.serializeBase64(passiveElementName));
							passiveElementAttributeTypeValueService.save(nameAttValue) ;
						}


					}
				}
			}
		}catch (Exception e) {
			throw new UcmdbException("Failed to update related passive elements for Vsat IDU "+idu.getName()+"\n"+e.getMessage());
		}
	}
	public static String getRelatedPassiveElementName(TelecomNodeBean<?> nodeBean,String passiveElementCategory){
		String name=null;
		if(nodeBean!=null && nodeBean.getElementName()!=null){
			return nodeBean.getElementName()+"-"+passiveElementCategory;
		}
		return name;
	}

	public String getSatelliteCategory(String id){
		Idu idu = loadById(id);
		if(idu!=null) {

			SatelliteCategory satelliteCategory = satelliteCategoryService.loadById(idu.getSatelliteCategory());
			if(satelliteCategory!=null) {

				return satelliteCategory.getName();
			}}
		return null;
	}

	public String getFarEndSite(String id){
		Idu idu = loadById(id);
		if(idu!=null) {
			if(idu.getFarEndSiteId()!=null && idu.getVersionId()!=null){
				Site site= siteService.loadById(idu.getFarEndSiteId());
				if(site!=null)
					return site.getName();
			}
		}
		return null;
	}

	public String getSiteName(Idu idu) {
		Site site = null;
		if(idu != null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(idu.getSite());
		}
		return site.getName();
	}

	
	public Idu createIdu(String id, String name, String siteObjectId, String type, String externalCode, String preCfg,
			String neId, String versionId) throws UcmdbException {
		return this.createIdu(id, name, siteObjectId, type, externalCode, preCfg, neId, versionId, null, null, null);
	}

	public Idu createIdu(String id, String name, String siteObjectId, String type, String externalCode, String preCfg,
			String neId, String versionId, String farEndSiteObjectId, SatelliteCategory satelliteCategory,
			String docketNo) throws UcmdbException {
		InvIdu invIdu = new InvIdu();

		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		invIdu.setName(name);
		invIdu.setObjectId(id);
		invIdu.setVersionId(versionId);

		if (site.getNptView() != null) {
			invIdu.setSiteId(site.getNptView().getId());
			invIdu.setSiteObjectId(site.getNptView().getObjectId());
			invIdu.setSiteName(site.getNptView().getName());
			invIdu.setVersionId(site.getVersionId());
		}

		String farEndSiteId = null;
		if (farEndSiteObjectId != null && !farEndSiteObjectId.isEmpty()) {
			Site farEndSite = UcmdbServiceProvider.getInstance().getSiteService()
					.findAnyMatching(QSite.site.objectId.eq(farEndSiteObjectId).and(QSite.site.versionId.eq(versionId)))
					.stream().findFirst().orElse(null);
			if (farEndSite != null) {
				farEndSiteId = farEndSite.getID_NPT();
			}
		}

		invIdu.setFarEndSiteId(farEndSiteId);
		invIdu.setDocketNo(docketNo);

		IduType aIduTypeBean = iduTypeService.findByName(type);
		if (aIduTypeBean != null) {
			invIdu.setTypeCategory(aIduTypeBean.getTypeCategory());
			invIdu.setTypeId(aIduTypeBean.getId());
		} else {
			UcmdbException e = new UcmdbException(
					I18nManager.getTextParam("exception.iduType.undefined.idu", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
		}

		invIdu.setId(generateId());
		invIdu.setExternalCode(externalCode);
		if (preCfg != null && preCfg.length() > 20) {
			UcmdbException e = new UcmdbException(I18nManager.getText("exception.idu.preCfg.less20.characters"));
			e.setCat(Category.LESS_CHARACTTERS);
			throw e;
		}

		invIdu.setPreCfg(preCfg);
		long countPW = supportedProtocolService
				.countAnyMatching(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(SupportedProtocols.NEID));
		invIdu.setEnablePW((countPW > 0));
		if (countPW == 0 && neId != null && !neId.isEmpty()) {
			UcmdbException e = new UcmdbException(I18nManager.getText("exception.idu.neid.unsupported"));
			e.setCat(Category.UNSUPPORTED);
			throw e;
		}
		invIdu.setNeId(neId);

		return this.saveIdu(invIdu, versionId, false);

	}

	
}
