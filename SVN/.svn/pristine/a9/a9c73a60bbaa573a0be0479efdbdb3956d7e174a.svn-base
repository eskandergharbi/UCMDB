package com.nettom.ace.ucmdb.domain.service.common;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypeTranceiver;
import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;
import com.nettom.ace.ucmdb.domain.model.catalog.ManufacturerDefaultLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypeTranceiver;
import com.nettom.ace.ucmdb.domain.model.catalog.QManufacturerDefaultLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.QInternalLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.QTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.hibernate.Channel;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.ParentProcess;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QTranceiver;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Tranceiver;
import com.nettom.ace.ucmdb.domain.model.npt.TrafficNodeInfo;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class TransmissionLinkServerCsvHandler extends ServerCsvHandler {
	
	private static final Log log = LogFactory.getLog(TransmissionLinkServerCsvHandler.class);
	
	
	
	private Map<String, InvNode> nodesByExternalCode = new HashMap<String,InvNode>();
	private Map<String, InvNode> nodesByObjectId = new HashMap<String,InvNode>();
	private Map<String, List<Channel>> channelsByLinkId;
	//private Map<String, MWConfigurationContainer> mwConfigurationByTrExtCode;
	//private Map<String, MWConfiguration> mwConfigurations;
	
	private boolean allowChangeMWLinkType = false;
	
	// maps to cache links by object id an external code to enhance performance
	private Map<String, TransmissionLink> linkMapByObjectId = new HashMap<>();
	private Map<String, TransmissionLink> linkMapByExternalCode = new HashMap<>();
	private Map<String, TransmissionLink> notConfiguredLinkMapByObjectId = new HashMap<>();
	// end declaration - maps to cache links by object id an external code to enhance performance
	
	private Map<String, LinkData> linesMap = new HashMap<>();
	private ParentProcess parentProcess=null;
	public TransmissionLinkServerCsvHandler(Attribute[] attribute, String versionId ) {
		super(attribute, versionId );
		this.parentProcess=ParentProcess.UNKNOWN;
		prepareNeAndLinks();
	}
	/**
	 * for mw case
	 * @param attribute
	 * @param versionId
	 * @param mwConfigurationList
	 * @param mwInternalService
	 */
	/*
	public TransmissionServerCsvHandler(Attribute[] attribute, String versionId,
	        List<MWConfiguration> mwConfigurationList, MWInternalService mwInternalService) {
		
		this(attribute, versionId,);
		
		prepareMwData(versionId, mwConfigurationList, mwInternalService);
	}*/
	
	public void prepareNeAndLinks() {
		
		nodesByExternalCode.putAll(versionService.getTelecomNodesByExternalCode(versionId));
		nodesByObjectId.putAll(versionService.getTelecomNodesByObjectId(versionId));
		
		versionService.getTrLinks(versionId).stream().filter(p ->
		{
			try {
				return UcmdbServiceProvider.getInstance().getCloudService().getCloudByObjectId(versionId, p.getObjectId())==null;
			} catch (UcmdbException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return false;
			}
		}).forEach(link -> addLink(link));
		//versionService.getNotConfiguredLinks(versionId).stream().forEach(link -> addLink(link));
	}
	
		
	/*
	protected void prepareMwData(String versionId, List<MWConfiguration> mwConfigurationList, MWInternalService mwInternalService) {
		
		try
		{
			channelsByLinkId = mwInternalService.getChannelsByNotConfiguredLink(versionId);
		}
		catch(Exception e1)
		{
			channelsByLinkId = new HashMap<String, List<Channel>>();
		}
		
		if(mwConfigurationList != null)
		{
			mwConfigurationByTrExtCode = new HashMap<String, MWConfigurationContainer>();
			List<MWConfigurationContainer> mwConfigurations = new ArrayList<MWConfigurationContainer>();
			this.mwConfigurations = new HashMap<>();
			for (MWConfiguration mwConfiguration : mwConfigurationList)
			{
				this.mwConfigurations.put(mwConfiguration.getTransmissionLink().getExternalCode(), mwConfiguration);
				
				TelecomNodeBean<?> node1Bean = nodesByExternalCode.get(mwConfiguration.getTransmissionLink().getNode1Id());
				if(node1Bean == null)
					node1Bean = nodesByObjectId.get(mwConfiguration.getTransmissionLink().getNode1Id());
				
				TelecomNodeBean<?> node2Bean = nodesByExternalCode.get(mwConfiguration.getTransmissionLink().getNode2Id());
				if(node2Bean == null)
					node2Bean = nodesByObjectId.get(mwConfiguration.getTransmissionLink().getNode2Id());
				
				if(node1Bean != null && node2Bean != null)
				{
					if(node1Bean.getManufacturer() != null && node1Bean.getManufacturer().equals(node2Bean.getManufacturer()))
					{
						mwConfiguration.setManufacturer(node1Bean.getManufacturer().toString());
						mwConfiguration.setDumpType(DumpType.valueOfDumpType(node1Bean.getCatalogType().getName()));
						mwConfigurations.add(new MWConfigurationContainer(mwConfiguration));
					}
				}
			}
			try
			{
				mwConfigurations = mwInternalService.detectMWEquipment(mwConfigurations, versionId);
				for (MWConfigurationContainer mwConfigurationContainer : mwConfigurations)
				{
					if(mwConfigurationContainer.getErrorAlarm() != null)
					{
						ErrorHandler.getInstance().addImportError(
						        "Link (" + mwConfigurationContainer.getContainedObject().getTransmissionLink().getObjectId() + "): " + mwConfigurationContainer.getErrorAlarm().getMessage(),
						        NeTypes.TRANSMISSION_LINK, new Category(mwConfigurationContainer.getErrorAlarm().getCategory()));
					}
					else if(mwConfigurationContainer.getContainedObject().getTransmissionLink() != null)
					{
						mwConfigurationByTrExtCode.put(mwConfigurationContainer.getContainedObject().getTransmissionLink().getExternalCode(), mwConfigurationContainer);
					}
				}
			}
			catch(NptException e)
			{
				log.error(e.getMessage(), e);
			}
			catch(NptWarning e)
			{
				log.error(e.getMessage(), e);
			}
		}
	}*/
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String id = valueTab[0]!=null ? valueTab[0].trim(): "";
				
				String type = valueTab[11]!=null ? valueTab[11].trim(): "";
				String linkTypeFromData = type;
				
				String siteidf = valueTab[1]!=null ? valueTab[1].trim(): "";
				String siteidt = valueTab[2]!=null ? valueTab[2].trim(): "";
				
				String nodeType1 = valueTab[3]!=null ? valueTab[3].trim(): "";
				String node1 = valueTab[4]!=null ? valueTab[4].trim(): "";
				
				String nodeType2 = valueTab[5]!=null ? valueTab[5].trim(): "";
				String node2 = valueTab[6]!=null ? valueTab[6].trim(): "";
				
				String int1 = valueTab[9]!=null ? valueTab[9].trim(): "";
				String int2 = valueTab[10]!=null ? valueTab[10].trim(): "";
				
				String linkName = valueTab[12]!=null ? valueTab[12].trim(): "";
				
				String linkDate = valueTab[13]!=null ? valueTab[13].trim(): "";
				String requester = valueTab[14]!=null ? valueTab[14].trim() : "";
				String congestionThredshold = valueTab[15]!=null ? valueTab[15].trim(): "";
				
				String maxE1Capacity = valueTab[16]!=null ? valueTab[16].trim(): "";
				String capacity = valueTab[17]!=null ? valueTab[17].trim(): "";
				
				String enabledRlag = valueTab[18]!=null ? valueTab[18].trim(): "";
				String direction = valueTab[19]!=null ? valueTab[19].trim(): "";
				String sourceIndex = valueTab[20]!=null ? valueTab[20].trim(): "";
				String status = valueTab[21] != null ? valueTab[21].trim() : "";
				
				String externalCode = attribute.length > 22 ? _cols[attribute[22].getCol()] : "";
				
				NodeInterfaceBean nodeInterface1 = null;
				NodeInterfaceBean nodeInterface2 = null;
				
				InvNode invNode1Bean = detectNe(node1);
				InvNetworkElement node1Bean =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(invNode1Bean.getId());
				if(node1Bean != null)
				{
					siteidf = node1Bean.getSiteObjectId();
					node1 = node1Bean.getObjectId();
					nodeType1 = node1Bean.getNodeType().toString();
				nodeInterface1 = detectNodeInterface(node1Bean, int1);
				}
				
				InvNode invNode2Bean = detectNe(node2);
				InvNetworkElement node2Bean =UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(invNode2Bean.getId());
				if(node2Bean != null)
				{
					siteidt = node2Bean.getSiteObjectId();
					node2 = node2Bean.getObjectId();
					nodeType2 = node2Bean.getNodeType().toString();
					//nodeInterface2 = detectNodeInterface(node2Bean, int2);
				}
				
				Site fromSite = UcmdbServiceProvider.getInstance().getSiteService()
						.findSiteByObjectIdAndVersionId(siteidf, versionId);
						
				Site toSite = UcmdbServiceProvider.getInstance().getSiteService()
						.findSiteByObjectIdAndVersionId( siteidt,versionId);
				
				if(!validateTrLinkData(id, fromSite, siteidf, toSite, siteidt, node1Bean, node1, node2Bean, node2, nodeInterface1, int1, nodeInterface2, int2))
					return;
				
				if(siteidf.equalsIgnoreCase(siteidt) && type != null && !type.isEmpty())
					if(UcmdbServiceProvider.getInstance()
							.getInternalLinkTypeService()
							.findAnyMatching(QInternalLinkType
									.internalLinkType.name.equalsIgnoreCase(type))
							 == null)
						type = null;
					
				if(nodeInterface1 != null && nodeInterface2 != null)
				{
					type = getInterfacesAndLinkType(id, externalCode, type, node1Bean, node2Bean, nodeInterface1, nodeInterface2, linkTypeFromData);
					
					if(type == null || type.isEmpty())
					{
						addError("Link: \"" + id + "\" has incompatible interfaces types (" + nodeInterface1.getInterfaceType().toString() + ","
						        + nodeInterface2.getInterfaceType().toString() + "), so can't build link !!", NeTypes.TRANSMISSION_LINK, Category.INCOMPATIBLE_INTERFACESTYPES_LINK);
						return;
					}
				}
				
				StringBuffer mesg = new StringBuffer();
				
				TransmissionLink trLink = null;
				
				if(externalCode != null && externalCode.length() > 0)
					trLink = findLinkByExternalCode(externalCode);
				if(trLink == null)
					trLink = findLinkByObjectId(id);
				else
					id = trLink.getObjectId();
				
				// if the saved link is notConfiguredLink
				if(trLink == null || trLink.getNode1Id() == null || trLink.getNode2Id() == null || trLink.getNodeInterface1Id() == null || trLink.getNodeInterface2Id() == null)
					trLink = findNotConfiguredLinkByObjectID(id);
				
				TransmissionLinkType trLinkType = UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService()
						.findAnyMatching(QTransmissionLinkType.transmissionLinkType.name.equalsIgnoreCase(type))
						.stream().findFirst().orElse(null);
				
				if(trLinkType == null && fromSite.equals(toSite))
					trLinkType = UcmdbServiceProvider.getInstance().getInternalLinkTypeService()
					.findAnyMatching(QInternalLinkType.internalLinkType.name.equalsIgnoreCase(type)).stream().findFirst().orElse(null);
				
				String errorAlarm = null;
				Category category=null;
				if(trLink == null && trLinkType != null && trLinkType.getLinkType().equals(LinkType.MW))
				{
					MatchedLink matchedLink = matchNotConfiguredLinks(fromSite.getID_NPT(), toSite.getID_NPT(), trLinkType, fromSite.getName(), toSite.getName(), id, externalCode);
					trLink = matchedLink.getTrLink();
					errorAlarm = matchedLink.getErrorAlarm();
					category=matchedLink.getCategory();
				}
				
				if(trLink != null)
				{
					id = trLink.getObjectId();
					assignedNotConfiguredLinks.put(trLink.getID_NPT(), trLink);
				}
				
				boolean isValid = true;
				
				if(findLinkByObjectId(id) == null && findNotConfiguredLinkByObjectID(id) == null)
				{
					try
					{
						UcmdbServiceProvider.getInstance().getTransmissionLinkService().testLink(id, fromSite.getId(), toSite.getId(), versionId, false);
						if(!test(id, mesg))
						{
							addError(UcmdbI18nManager.getTextParam("ucmdb.error.handler.trLink.exist", id), NeTypes.TRANSMISSION_LINK, Category.NE_AlREADY_EXIST);
							isValid = false;
						}
					}
					catch(UcmdbException e)
					{
						isValid = false;
						 String errorMessage = e.getMessage();
						if(!errorMessage.contains(id))
							errorMessage = errorMessage + UcmdbI18nManager.getTextParam("exception.transmissionLink.error", id);
						
						
							addError(errorMessage, NeTypes.TRANSMISSION_LINK, e.getCat());
					}
					
				}
				
				if(isValid)
				{
					LinkData linkData = new LinkData();
					linkData.objectId = id;
					linkData.site1 = fromSite;
					linkData.site2 = toSite;
					linkData.trLinkType = trLinkType;
					linkData.ne1 = node1Bean;
					linkData.ne2 = node2Bean;
					linkData.port1 = nodeInterface1;
					linkData.port2 = nodeInterface2;
					linkData.name = linkName;
					linkData.linkDate = detectLinkDate(linkDate);
					linkData.requester = requester;
					linkData.externalCode = externalCode;
					linkData.congestionThreshold = valueOfCongestionThreashold(congestionThredshold, id);
					linkData.capacity = valueOfLinkCapacity(capacity, id);
					linkData.maxE1Capacity = valueOfMaxE1Capacity(maxE1Capacity, id);
					linkData.enableRlag = valueOfEnableRlag(enabledRlag);
					linkData.direction = valueOfDirection(direction, id);
					linkData.sourceIndex = valueOfSourceIndex(sourceIndex);
					linkData.status = valueOfLinkStatus(status).getId();
					linkData.errorAlarm = errorAlarm;
					linkData.category=category;
					linesMap.put(unifyKey(id), linkData);
				}
			}
			catch(Exception e)
			{
				log.error(e.getMessage(), e);
			}
		}
		
	}
	
	private Integer valueOfSourceIndex(String sourceIndex) {
		
		Integer res = 1;
		
		try
		{
			res = Integer.parseInt(sourceIndex);
			if(res > 2 || res < 1)
				res = 1;
		}
		catch(Exception e)
		{
		}
		
		return res;
	}
	
	private PortFlowDirection valueOfDirection(String direction, String linkID) {
		
		if(direction != null && !direction.trim().isEmpty())
		{
			try
			{
				return PortFlowDirection.valueOf(direction.trim());
			}
			catch(Exception e)
			{
				addError("Invalid link direction " + direction + " for transmission link: " + linkID + "\n", NeTypes.TRANSMISSION_LINK, Category.MISSING_DATA);
			}
		}
		return null;
	}
	
	private boolean valueOfEnableRlag(String enabledRlag) {
		return "true".equalsIgnoreCase(enabledRlag);
	}
	
	private Long valueOfMaxE1Capacity(String maxE1Capacity, String id) {
		
		if(maxE1Capacity != null && !maxE1Capacity.isEmpty())
		{
			try
			{
				return Long.valueOf(maxE1Capacity);
			}
			catch(NumberFormatException e)
			{
				addError("capacity should be number for " + id, NeTypes.TRANSMISSION_LINK, Category.CONVERSION_ERROR);
			}
		}
		
		return null;
	}
	
	private Float valueOfLinkCapacity(String capacity, String id) {
		
		if(capacity != null && !capacity.isEmpty())
		{
			try
			{
				return Float.valueOf(capacity);
			}
			catch(NumberFormatException e)
			{
				addError("capacity should be number for " + id, NeTypes.TRANSMISSION_LINK, Category.CONVERSION_ERROR);
			}
		}
		
		return null;
	}
	
	private Float valueOfCongestionThreashold(String congestionThredshold, String id) {
		
		Object congestionThreshold = congestionThredshold == null ? "" : congestionThredshold;
		
		if(!congestionThreshold.toString().isEmpty())
		{
			try
			{
				return Float.parseFloat(congestionThreshold.toString());
			}
			catch(NumberFormatException e)
			{
				addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.congestionThreshold.isEmpty", id),Category.MISSING_DATA);
				congestionThreshold = "";
			}
			
			if(!congestionThreshold.toString().isEmpty() && Float.parseFloat(congestionThreshold.toString()) < 0)
			{
				addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.congestionThreshold.isEmpty", id),Category.MISSING_DATA);
				congestionThreshold = "";
			}
		}
		
		return null;
	}
	
	private LocalDateTime detectLinkDate(String linkDate) {
		
		try
		{
			return  TransmissionLink.LINK_DATE_FORMAT.parse(linkDate).toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();
		}
		catch(Exception e)
		{
			return null;
		}
	}
	
	private TransmissionLink findNotConfiguredLinkByObjectID(String id) {
		return notConfiguredLinkMapByObjectId.get(unifyKey(id));
	}
	
	private TransmissionLink findLinkByObjectId(String id) {
		return linkMapByObjectId.get(unifyKey(id));
	}
	
	private TransmissionLink findLinkByExternalCode(String externalCode) {
		return linkMapByExternalCode.get(unifyKey(externalCode));
	}
	
	private InvNode detectNe(String neIdentifier) {
		
		InvNode nodeBean = nodesByExternalCode.get(neIdentifier);
		if(nodeBean == null)
			nodeBean = nodesByObjectId.get(neIdentifier);
		return nodeBean;
	}
	
	private NodeInterfaceBean detectNodeInterface(InvNetworkElement ne, String interfaceId) throws UcmdbException {
		
		NodeInterfaceBean result = null;
		
		interfaceId =  UcmdbServiceProvider.getInstance().getNodeInterfaceService().getPortFromCaption(ne.getId(), ne.getNodeType(), interfaceId, versionId);
				
		int _cabinet =
		  UcmdbServiceProvider.getInstance().getNodeInterfaceService().getCabinetIndex(ne.getId(), ne.getNodeType(),interfaceId,
					 versionId); 
		int _shelf = 
				  UcmdbServiceProvider.getInstance().getNodeInterfaceService().getShelfIndex(ne.getId(), ne.getNodeType(),interfaceId,
				 versionId); 
		int _slot = 
				  UcmdbServiceProvider.getInstance().getNodeInterfaceService().getSlotIndex(ne.getId(), ne.getNodeType(),interfaceId,
				 versionId); 
		int _board = 
				  UcmdbServiceProvider.getInstance().getNodeInterfaceService().getBoardIndex(ne.getId(), ne.getNodeType(),interfaceId,
				 versionId);
		
		int _interface =
				  UcmdbServiceProvider.getInstance().getNodeInterfaceService().
				 getInterfaceIndex(ne.getId(), ne.getNodeType(),interfaceId,null,
						 versionId);
		
		String portKey = NodeInterfaceBean.getInterfaceKey(_cabinet, _shelf, _slot, _board, _interface);
		
		    result = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(ne, portKey);
		return result;
	/*	if(result != null)
		{
			try
			{
				cfgService.persistPort(portKey, ne, versionId);
				return NepServices.getPhyInfoService().getNodeInterfaceByKey(ne, portKey);
			}
			catch(Exception e)
			{
				log.error("Failed to save interface " + interfaceId + " for NE " + ne);
			}
			
		}
		
		return null;
		*/
	}
	
	private String getInterfacesAndLinkType(String trLinkId, String externalCode, String type, InvNetworkElement node1Bean,InvNetworkElement node2Bean, NodeInterfaceBean nodeInterface1,
	        NodeInterfaceBean nodeInterface2, String linkTypeFromData) {
		
		try
		{
			NodeInterfaceType firstTypeStr = nodeInterface1.getInterfaceType();
			NodeInterfaceType secondTypeStr = nodeInterface2.getInterfaceType();
			if(firstTypeStr.isTranceiver() && secondTypeStr.isTranceiver() && (type == null || type.isEmpty()))
			{
				firstTypeStr = getPossibleInterfaceType(nodeInterface1, nodeInterface2);
				
				if(firstTypeStr != null)
				{
					nodeInterface1.setInterfaceType(firstTypeStr);
					versionService.persistPort(nodeInterface1.getKey(), node1Bean, versionId);
					
					nodeInterface2.setInterfaceType(firstTypeStr);
					versionService.persistPort(nodeInterface2.getKey(), node2Bean, versionId);
				}
			}
			else if((firstTypeStr.isTranceiver() || secondTypeStr.isTranceiver()) && (!firstTypeStr.isTranceiver() || !secondTypeStr.isTranceiver()))
			{
				if(nodeInterface1.getInterfaceType().isTranceiver() && !nodeInterface2.getInterfaceType().isTranceiver())
				{
					boolean compatibleInterface = false;
					BoardType boardType = UcmdbServiceProvider.getInstance().getBoardTypeService()
							.findByBoardTypeCode(nodeInterface1.getBoardBean().getBoardTypeCode());
					List<String> transceiverIds = UcmdbServiceProvider.getInstance().getBoardTypeTranceiverService()
					.findAnyMatching(QBoardTypeTranceiver.boardTypeTranceiver.boardTypeId.
							eq(boardType.getId())).stream().map(BoardTypeTranceiver::getTranceiverId)
					.collect(Collectors.toList());
					List<Tranceiver> transceivers =  UcmdbServiceProvider.getInstance().getTranceiverService()
							.findAnyMatching(QTranceiver.tranceiver.id.in(transceiverIds));
					for (Tranceiver transceiver : transceivers)
					{
						for (NodeInterfaceType portType : transceiver.getRealTypes())
						{
							if(portType.isCompatible(secondTypeStr, UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible()))
							{
								firstTypeStr = portType;
								compatibleInterface = true;
								break;
							}
						}
						if(compatibleInterface)
							break;
					}
					if(compatibleInterface)
					{
						nodeInterface1.setInterfaceType(firstTypeStr);
						versionService.persistPort(nodeInterface1.getKey(), node1Bean, versionId);
					}
				}
				if(nodeInterface2.getInterfaceType().isTranceiver() && !nodeInterface1.getInterfaceType().isTranceiver())
				{
					boolean compatibleInterface = false;
					BoardType boardType2 = UcmdbServiceProvider.getInstance().getBoardTypeService()
							.findByBoardTypeCode(nodeInterface2.getBoardBean().getBoardTypeCode());
					List<String> transceiverId2s = UcmdbServiceProvider.getInstance().getBoardTypeTranceiverService()
					.findAnyMatching(QBoardTypeTranceiver.boardTypeTranceiver.boardTypeId.
							eq(boardType2.getId())).stream().map(BoardTypeTranceiver::getTranceiverId)
					.collect(Collectors.toList());
					List<Tranceiver> transceiver2s =  UcmdbServiceProvider.getInstance().getTranceiverService()
							.findAnyMatching(QTranceiver.tranceiver.id.in(transceiverId2s));
					
					for (Tranceiver transceiver : transceiver2s)
					{
						for (NodeInterfaceType portType : transceiver.getRealTypes())
						{
							if(portType.isCompatible(firstTypeStr, UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible()))
							{
								secondTypeStr = portType;
								compatibleInterface = true;
								break;
							}
						}
						if(compatibleInterface)
							break;
					}
					if(compatibleInterface)
					{
						nodeInterface2.setInterfaceType(secondTypeStr);
						versionService.persistPort(nodeInterface2.getKey(), node2Bean, versionId);
					}
				}
			}
			else if(firstTypeStr.isTranceiver() && secondTypeStr.isTranceiver() && type != null && !type.isEmpty())
			{
				firstTypeStr = getInterfaceTypeFromTransmissionLink(type, nodeInterface1, nodeInterface2);
				if(firstTypeStr != null)
				{
					nodeInterface1.setInterfaceType(firstTypeStr);
					versionService.persistPort(nodeInterface1.getKey(), node1Bean, versionId);
					
					nodeInterface2.setInterfaceType(firstTypeStr);
					versionService.persistPort(nodeInterface2.getKey(), node2Bean, versionId);
				}
			}
			
			if(nodeInterface1.getInterfaceType().isModem() && nodeInterface2.getInterfaceType().isModem())
			{
				type = getLinkTypeForMW(type, linkTypeFromData, externalCode, trLinkId);
			}
			
			// Deduce transmission link type from node interfaces type.
			if(type == null || type.isEmpty())
			{
				try
				{
					TransmissionLinkType linkType = versionService
							.getTrLinkType(trLinkId, node1Bean, node2Bean, nodeInterface1, nodeInterface2, firstTypeStr, secondTypeStr, versionId);
					type = linkType == null ? null : linkType.getName();
				}
				catch(UcmdbException e)
				{
					
				
						addError(e.getMessage(), NeTypes.TRANSMISSION_LINK, e.getCat());
				}
			}
		}
		catch(Exception e)
		{
			log.error(e.getMessage(), e);
		}
		
		TransmissionLinkType oType = null;
		if(type != null && !type.isEmpty())
		{
			oType = versionService.getTrType(type);
		}
		
		if(type == null || type.isEmpty() || oType == null && (nodeInterface1.getInterfaceType().isModem() && nodeInterface2.getInterfaceType().isModem()))
		{
			//Use default link type by manufacturer for MW link only
			Manufacturer manufacturerBean1 = UcmdbServiceProvider.getInstance().getManufacturerService().loadById(nodeInterface1.getNode().getType().getManufacturerId())
		;
			Manufacturer manufacturerBean2 = UcmdbServiceProvider.getInstance().getManufacturerService().loadById(nodeInterface2.getNode().getType().getManufacturerId())
					;
			if(manufacturerBean1 != null && manufacturerBean2 != null && manufacturerBean1.toString().equals(manufacturerBean2.toString()))
			{
				ManufacturerDefaultLinkType manufacturerDefaultLinkType =
						UcmdbServiceProvider.getInstance().getManufacturerDefaultLinkTypeService()
						.findAnyMatching
						(QManufacturerDefaultLinkType.manufacturerDefaultLinkType.manufacturer.eq(nodeInterface1.getNode().getType().getManufacturerId()))
						.stream().findFirst().orElse(null)
						;
						
				if(manufacturerDefaultLinkType != null && manufacturerDefaultLinkType.getTransmissionLinkType() != null)
				{
					type = UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().
							loadById(manufacturerDefaultLinkType.getTransmissionLinkType()).getName();
					addError(trLinkId + " , Transmission link type is set to Default type : " + type + "\n" +" "+ linkTypeFromData, NeTypes.TRANSMISSION_LINK,Category.MISSING_DATA);
				}
			}
		}
		return type;
	}
	
	private String getLinkTypeForMW(String type, String linkTypeFromData, String externalCode, String trLinkId) {
		/*
		String mwLinkType = null;
		
		MWConfigurationContainer mwConfiguration = null;
		
		if(mwConfigurationByTrExtCode != null && mwConfigurationByTrExtCode.containsKey(externalCode))
		{
			mwConfiguration = mwConfigurationByTrExtCode.get(externalCode);
			if(mwConfiguration.getPossibleEquipment() != null && mwConfiguration.getPossibleEquipment().size() > 0)
			{
				String possibleTypes = "";
				for (Equipment equipment : mwConfiguration.getPossibleEquipment())
				{
					possibleTypes = possibleTypes + equipment.getTransmissionLinkType().getName() + ",";
				}
				if(mwConfiguration.getPossibleEquipment().size() == 1)
				{
					if(mwConfiguration.getPossibleEquipment().get(0).getTransmissionLinkType().getName().equalsIgnoreCase(type))
					{
						type = mwConfiguration.getPossibleEquipment().get(0).getTransmissionLinkType().getName();
					}
					else
					{
						type = mwConfiguration.getPossibleEquipment().get(0).getTransmissionLinkType().getName();
						// warning that type is replaced
						if(!linkTypeFromData.isEmpty())
						{
							ErrorHandler.getInstance().addImportAddedInfo(
							        "Link Type: " + linkTypeFromData + " for transmission link: " + trLinkId + " is not in the result of MW Configuration: "
							                + mwConfiguration.getPossibleEquipment().get(0).getTransmissionLinkType().getName() + " , it is replaced by: " + type,
							        NeTypes.TRANSMISSION_LINK, "", Category.TYPE_SUCCESSFULLY_MATCHED, "");
						}
					}
				}
				else
				{
					for (Equipment equipment : mwConfiguration.getPossibleEquipment())
					{
						if(equipment.getTransmissionLinkType().getName().equalsIgnoreCase(type))
						{
							mwLinkType = equipment.getTransmissionLinkType().getName();
							ErrorHandler.getInstance().addImportAddedInfo("Link Type: " + linkTypeFromData + " is configured for transmission link: " + trLinkId
							        + ", the result of possible link type from MW Configuration are: " + possibleTypes, NeTypes.TRANSMISSION_LINK, "", Category.TYPE_SUCCESSFULLY_MATCHED, "");
							break;
						}
					}
					if(mwLinkType == null)
					{
						TransmissionLinkType linkType = catalogViewService.getTrLinkTypeByName(type);
						if((linkType != null && !linkType.getEquipment().getIsConfigured()) || (linkType == null))
						{
							mwLinkType = mwConfiguration.getPossibleEquipment().get(0).getTransmissionLinkType().getName();
							if(!linkTypeFromData.isEmpty())
							{
								ErrorHandler.getInstance()
								        .addImportAddedInfo(
								                "Link Type: " + linkTypeFromData + " is not configured for transmission link: " + trLinkId + ", it is replaced by: " + mwLinkType
								                        + ", result of possible link type from MW Configuration are: " + possibleTypes,
								                NeTypes.TRANSMISSION_LINK, "", Category.TYPE_SUCCESSFULLY_MATCHED, "");
							}
							else
							{
								ErrorHandler.getInstance().addImportAddedInfo(
								        "Link Type for transmission link: " + trLinkId + " is: " + mwLinkType + ", result of possible link type from MW Configuration are: " + possibleTypes,
								        NeTypes.TRANSMISSION_LINK, "", Category.TYPE_SUCCESSFULLY_MATCHED, "");
							}
						}
						else if(linkType != null && linkType.getEquipment().getIsConfigured())
						{
							mwLinkType = type;
							// cfg link type
							ErrorHandler.getInstance().addImportAddedInfo(
							        "Link Type: " + linkTypeFromData + " for transmission link: " + trLinkId + " is configured but it couldn't be matched in MW configuration: " + possibleTypes,
							        NeTypes.TRANSMISSION_LINK, "", Category.TYPE_SUCCESSFULLY_MATCHED, "");
						}
						
					}
				}
			}
			else
			{
				type = linkTypeFromData;
			}
		}
		else
		{
			type = linkTypeFromData;
		}
		if(mwLinkType != null && !mwLinkType.isEmpty())
		{
			type = mwLinkType;
		}
		else
		{
			type = linkTypeFromData;
		}
		if(mwConfiguration != null)
			mwConfiguration.getLink().setType(catalogViewService.getTrLinkTypeByName(type));
		return type;*/
		return null;
	}
	
	private NodeInterfaceType getInterfaceTypeFromTransmissionLink(String type, NodeInterfaceBean nodeInterface1, NodeInterfaceBean nodeInterface2) {
		
		NodeInterfaceType firstTypeStr = null;
		
		TransmissionLinkType linkType = UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService()
				.findAnyMatching(QTransmissionLinkType.transmissionLinkType.name.equalsIgnoreCase(type))
				.stream()
				.findFirst().orElse(null);
		
		if(linkType == null)
			linkType =  UcmdbServiceProvider.getInstance().getInternalLinkTypeService()
					.findAnyMatching(QInternalLinkType.internalLinkType.name.equalsIgnoreCase(type))
					.stream()
					.findFirst().orElse(null);
		
		if(linkType != null && linkType.getTransmissionMode() != null)
		{
			TransmissionMode transmissionMode = linkType.getTransmissionMode();
			LinkType transmissionType = linkType.getLinkType();
			if(transmissionType.equals(LinkType.FiberOptic) && transmissionMode.equals(TransmissionMode.ETHERNET))
				firstTypeStr = NodeInterfaceType.GETH;
			else
				firstTypeStr = NodeInterfaceType.valueOfNodeInterface(transmissionMode.toString());
			boolean compatibleInterface = false;
			BoardType boardType = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeCode(nodeInterface1.getBoardBean().getBoardTypeCode());
			List<String> transceiverIds = UcmdbServiceProvider.getInstance().getBoardTypeTranceiverService()
			.findAnyMatching(QBoardTypeTranceiver.boardTypeTranceiver.boardTypeId.eq(boardType.getId())).stream().map(BoardTypeTranceiver::getTranceiverId)
			.collect(Collectors.toList());
			List<Tranceiver> transceivers =  UcmdbServiceProvider.getInstance().getTranceiverService()
					.findAnyMatching(QTranceiver.tranceiver.id.in(transceiverIds));
			
			for (Tranceiver transceiver : transceivers)
			{
				for (NodeInterfaceType portType : transceiver.getRealTypes())
				{
					if(portType.equals(firstTypeStr))
					{
						compatibleInterface = true;
						break;
					}
				}
				if(compatibleInterface)
					break;
			}
			if(compatibleInterface)
			{
				return firstTypeStr;
			}
			
			compatibleInterface = false;
			BoardType boardType2 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeCode(nodeInterface2.getBoardBean().getBoardTypeCode());
			List<String> transceiverId2s = UcmdbServiceProvider.getInstance().getBoardTypeTranceiverService()
			.findAnyMatching(QBoardTypeTranceiver.boardTypeTranceiver.boardTypeId.eq(boardType2.getId())).stream().map(BoardTypeTranceiver::getTranceiverId)
			.collect(Collectors.toList());
			List<Tranceiver> transceiver2s =  UcmdbServiceProvider.getInstance().getTranceiverService()
					.findAnyMatching(QTranceiver.tranceiver.id.in(transceiverId2s));
			for (Tranceiver transceiver :transceiver2s)
			{
				for (NodeInterfaceType portType : transceiver.getRealTypes())
				{
					if(portType.equals(firstTypeStr))
					{
						compatibleInterface = true;
						break;
					}
				}
				if(compatibleInterface)
					break;
			}
			if(compatibleInterface)
			{
				return firstTypeStr;
			}
		}
		return null;
	}
	
private NodeInterfaceType getPossibleInterfaceType(NodeInterfaceBean nodeInterface1, NodeInterfaceBean nodeInterface2) {
		
		// Deduce interfaces type from transceivers
		List<NodeInterfaceType> firstTransceiverTypes = new ArrayList<NodeInterfaceType>();
		List<NodeInterfaceType> secondTransceiverTypes = new ArrayList<NodeInterfaceType>();
		BoardType boardType = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeCode(nodeInterface1.getBoardBean().getBoardTypeCode());
		List<String> transceiverIds = UcmdbServiceProvider.getInstance().getBoardTypeTranceiverService()
		.findAnyMatching(QBoardTypeTranceiver.boardTypeTranceiver.boardTypeId.eq(boardType.getId())).stream().map(BoardTypeTranceiver::getTranceiverId)
		.collect(Collectors.toList());
		List<Tranceiver> transceivers =  UcmdbServiceProvider.getInstance().getTranceiverService()
				.findAnyMatching(QTranceiver.tranceiver.id.in(transceiverIds));
		
		
		for (Tranceiver transceiver : transceivers)
		{
			for (NodeInterfaceType portType : transceiver.getRealTypes())
			{
				if(!firstTransceiverTypes.contains(portType))
				{
					firstTransceiverTypes.add(portType);
				}
			}
		}
		if(!nodeInterface1.getBoardBean().getBoardTypeCode().equals(nodeInterface2.getBoardBean().getBoardTypeCode()))
		{
			BoardType boardType2 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeCode(nodeInterface2.getBoardBean().getBoardTypeCode());
			List<String> transceiverId2s = UcmdbServiceProvider.getInstance().getBoardTypeTranceiverService()
			.findAnyMatching(QBoardTypeTranceiver.boardTypeTranceiver.boardTypeId.eq(boardType2.getId())).stream().map(BoardTypeTranceiver::getTranceiverId)
			.collect(Collectors.toList());
			List<Tranceiver> transceiver2s =  UcmdbServiceProvider.getInstance().getTranceiverService()
					.findAnyMatching(QTranceiver.tranceiver.id.in(transceiverId2s));
			
			for (Tranceiver transceiver :transceiver2s)
			{
				for (NodeInterfaceType portType : transceiver.getRealTypes())
				{
					if(!secondTransceiverTypes.contains(portType))
					{
						secondTransceiverTypes.add(portType);
					}
				}
			}
		}
		else
		{
			secondTransceiverTypes.addAll(firstTransceiverTypes);
		}
		if(firstTransceiverTypes.size() == 1 && secondTransceiverTypes.size() == 1)
		{
			NodeInterfaceType firstTypeStr = firstTransceiverTypes.get(0);
			if(firstTypeStr.isCompatible(secondTransceiverTypes.get(0), UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible()))
			{
				return firstTypeStr;
			}
			
		}
		else
		{
			if(firstTransceiverTypes.size() == 1 && secondTransceiverTypes.size() > 1)
			{
				NodeInterfaceType firstTypeStr = firstTransceiverTypes.get(0);
				for (NodeInterfaceType secondTransceiverType : secondTransceiverTypes)
				{
					if(firstTypeStr.isCompatible(secondTransceiverType, UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible()))
					{
						return firstTypeStr;
					}
				}
			}
			else if(secondTransceiverTypes.size() == 1 && firstTransceiverTypes.size() > 1)
			{
				NodeInterfaceType firstTypeStr = secondTransceiverTypes.get(0);
				for (NodeInterfaceType secondTransceiverType : firstTransceiverTypes)
				{
					if(firstTypeStr.isCompatible(secondTransceiverType, UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible()))
					{
						return firstTypeStr;
					}
				}
			}
		}
		return null;
		
	}
	
	
	private MatchedLink matchNotConfiguredLinks(String siteIDf, String siteIDt, TransmissionLinkType trLinkType, String aSitef, String aSitet, String id, String externalCode) {
		
		Collection<TransmissionLink> trLinks = getNotAssignedLinks(siteIDf, siteIDt);
		//ErrorAlarm errorAlarm = null;
		MatchedLink matchedLink = null;
		if(trLinks.size() == 0)
		{
			/*errorAlarm = new ErrorAlarm(Category.FAILED_MATCH_LINK_NO_LINK_TWO_SITES,
			        "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " for transmission link: " + id + ". New Link will be created");
			*/
			matchedLink = new MatchedLink(null, "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_NO_LINK_TWO_SITES);
			//addError( "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_NO_LINK_TWO_SITES);
			return matchedLink;
		}
		else
		{
			List<TransmissionLink> sameVendorTrLinks = new ArrayList<TransmissionLink>();
			for (TransmissionLink link : trLinks)
			{
				if(UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService()
						.loadById(link.getType()).getManufacturer().equals(trLinkType.getManufacturer()))
				{
					sameVendorTrLinks.add(link);
				}
			}
			if(sameVendorTrLinks.size() == 0)
			{
				if(trLinks.size() > 1)
				{
					//addError("Parallel Links betwen " + aSitef + " and " + aSitet + " with different vendor for transmission link: " + id + ". New Link will be created",Category.PARALLEL_LINKS_WITH_DIFFERENT_VENDOR);
					matchedLink = new MatchedLink(null, "Parallel Links betwen " + aSitef + " and " + aSitet + " with different vendor for transmission link: " + id,Category.PARALLEL_LINKS_WITH_DIFFERENT_VENDOR);
					return matchedLink;
				}
				//errorAlarm = new ErrorAlarm(,
				//addError( "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_SAME_VENDOR);
				matchedLink = new MatchedLink(null, "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_SAME_VENDOR);
				return matchedLink;
			}
			else if(sameVendorTrLinks.size() == 1)
			{
				//errorAlarm = new ErrorAlarm(,
					//	addError( "Trlink found matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ".",Category.LINK_MATCHING_WITH_VENDOR);
				matchedLink = new MatchedLink(sameVendorTrLinks.get(0),  "Trlink found matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ".",Category.LINK_MATCHING_WITH_VENDOR);
				return matchedLink;
			}
			else if(sameVendorTrLinks.size() > 1)
			{
				Set<TransmissionLink> matchingsLinks = new HashSet<TransmissionLink>();
				
				Integer trLinkTx = 0, trLinkRx = 0;
				
				/*MWConfiguration mwConfiguration = mwConfigurations.get(externalCode);
				
				if(mwConfiguration != null)
				{
					trLinkTx = (int) mwConfigurations.get(externalCode).getFreqChannelTx();
					trLinkRx = (int) mwConfigurations.get(externalCode).getFreqChannelRx();
				}*/
				
				Integer multiplication = trLinkTx * trLinkRx;
				Integer sum = trLinkTx + trLinkRx;
				for (TransmissionLink trLink : sameVendorTrLinks)
				{
					
					if(channelsByLinkId.get(trLink.getID_NPT()) != null)
						for (Channel channel : channelsByLinkId.get(trLink.getID_NPT()))
						{
							Integer channelTx = channel.getUpfreq() != null ? channel.getUpfreq().intValue() : 0;
							Integer channelRx = channel.getDownfreq() != null ? channel.getDownfreq().intValue() : 0;
							if(((channelTx * channelRx) == multiplication) && ((channelTx + channelRx) == sum))
							{
								matchingsLinks.add(trLink);
							}
							
						}
				}
				
				if(matchingsLinks.size() == 1)
				
				{
					//errorAlarm = new ErrorAlarm(Category.LINK_MATCHING_WITH_VENDOR,
						//	addError("Trlink found matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ".",Category.LINK_MATCHING_WITH_VENDOR);
					 matchedLink = new MatchedLink(matchingsLinks.iterator().next(), "Trlink found matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ".",Category.LINK_MATCHING_WITH_VENDOR);
					return matchedLink;
					
				}
				else if(matchingsLinks.size() > 1)
				{
					//errorAlarm = new ErrorAlarm(,
					//addError( "Parallel Links betwen " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.PARALLEL_LINKS_WITH_SAME_VENDOR);
					matchedLink = new MatchedLink(null,  "Parallel Links betwen " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.PARALLEL_LINKS_WITH_SAME_VENDOR);
					return matchedLink;
				}
				else
				{
					//errorAlarm = new ErrorAlarm(,
					//addError("Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_SAME_VENDOR);
					matchedLink = new MatchedLink(null, "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_SAME_VENDOR);
					return matchedLink;
				}
			}
			
		}
	//	addError(
		//     "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_SAME_VENDOR);
		matchedLink = new MatchedLink(null,  "Cannot find trLinks matching between the two sites: " + aSitef + " and " + aSitet + " with same vendor for transmission link: " + id + ". New Link will be created",Category.FAILED_MATCH_LINK_SAME_VENDOR);
		return matchedLink;
		
	}
	
	private Map<String, TransmissionLink> assignedNotConfiguredLinks = new HashMap<>();
	
	private Collection<TransmissionLink> getNotAssignedLinks(String siteIDf, String siteIDt) {
		
		Collection<TransmissionLink> results = new ArrayList<>();
		
		Collection<TransmissionLink> notConfiguredLinks = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getNotConfiguredTrLinks(siteIDf, siteIDt, versionId);
		
		if(notConfiguredLinks != null && !notConfiguredLinks.isEmpty())
		{
			for (TransmissionLink link : notConfiguredLinks)
				if(!assignedNotConfiguredLinks.containsKey(link.getID_NPT()))
					results.add(link);
		}
		
		return results;
	}
	
	private boolean test(String id, StringBuffer message) {
		
		if(linesMap.containsKey(unifyKey(id)))
		{
			message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.object.exist", id));
			return false;
		}
		return true;
	}
	
	public void endDocument() {
		
		final List<TransmissionLink> linkList = new ArrayList<TransmissionLink>();
		
		if(linesMap.size() != 0)
		{
			try
			{
				Map<String, TrafficNodeInfo> nodesAddresses = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getNodesAddressAndVcMapping(versionId);
				
				for (LinkData link : linesMap.values())
				{
					String linkId = "";
					TransmissionLink existingLink = findLinkByObjectId(link.objectId);
					
					if(existingLink == null)
						existingLink = findNotConfiguredLinkByObjectID(link.objectId);
					if(existingLink == null)
						existingLink = findLinkByExternalCode(link.objectId);
					
					if(existingLink == null)
					{
						try
						{
							// Save the slots boards and interfaces
							InvTransmissionLink invTrLink = new InvTransmissionLink();
							invTrLink.setObjectId(link.objectId);
							invTrLink.setFromSiteId(link.site1.getId() );
							invTrLink.setToSiteId(link.site2.getId() );
							
							// type
							invTrLink.setType(link.trLinkType != null ? link.trLinkType.getId():null );
							invTrLink.setNode1Id(link.ne1.getId());
							invTrLink.setNode2Id(link.ne2.getId());
							
					
							
							invTrLink.setNodeInterface1Id(link.port1.getNodeInterface().getId() );
							invTrLink.setNodeInterface2Id(link.port2.getNodeInterface().getId() );
							invTrLink.setRoutingMetric( -1f);
							invTrLink.setNetStatus(link.status );
							invTrLink.setExternalCode(link.externalCode );
							invTrLink.setName( link.name);
							
							
							invTrLink.setLinkDate(link.linkDate );
							invTrLink.setRequester(link.requester );
							invTrLink.setCongestionThreshold(link.congestionThreshold );
							invTrLink.setCapacity(link.capacity );
							invTrLink.setMaxE1Capacity( link.maxE1Capacity);
							invTrLink.setEnabledRlag(  link.enableRlag);
							invTrLink.setDirection(link.direction);
							invTrLink.setSourceIndex( link.sourceIndex);
							
							TransmissionLink addedObject = UcmdbServiceProvider.getInstance().getTransmissionLinkService().
									createTrLink( invTrLink,  versionId, null,  null,  true,nodesAddresses , parentProcess);
								
							addLink(addedObject);
							
							String objectName = "";
							if(addedObject != null)
							{
								linkId = addedObject.getID_NPT();
								objectName = addedObject.getNptName();
							}
							if(link.errorAlarm != null)
							{
								String errorAlarm = link.errorAlarm;
								addError(UcmdbI18nManager.getTextParam("ucmdb.error.handler.trLink.successfullyAdded", link.objectId) + errorAlarm,
								        NeTypes.TRANSMISSION_LINK,  link.category);
							}
							else
								addError(UcmdbI18nManager.getTextParam("ucmdb.error.handler.trLink.successfullyAdded", link.objectId), NeTypes.TRANSMISSION_LINK, 
								        Category.SUCCESSFULLY_ADDED);
						}
						catch(UcmdbException e)
						{
							 String errorMessage = e.getMessage();
							if(errorMessage != null && !errorMessage.contains(link.objectId))
								errorMessage = errorMessage + UcmdbI18nManager.getTextParam("exception.transmissionLink.error", link.objectId);
							
						
								addError(errorMessage, NeTypes.TRANSMISSION_LINK, e.getCat());
							
						}
					}
					else
					{
						linkId = existingLink.getLinkId();
						
						InvTransmissionLink invTrLink = new InvTransmissionLink();
						invTrLink.setId(existingLink.getId());
						invTrLink.setObjectId( existingLink.getObjectId());
						invTrLink.setFromSiteId( existingLink.getSite1Id());
						invTrLink.setToSiteId(existingLink.getSite2Id());
						
						// type
						invTrLink.setType(link.trLinkType.getId());
						 TransmissionLinkType trLinkType=UcmdbServiceProvider.getInstance().getTransmissionLinkTypeService().loadById(existingLink.getType());
						// if the transmission link type has equipment -> it's not allowed to change the type
						if(trLinkType.getEquipment() != null && !isAllowChangeMWLinkType())
							invTrLink.setType( existingLink.getType());
						
						String fromNe = link.ne1.getId();
						String toNe = link.ne2.getId();
						NodeInterfaceBean fromInterface = link.port1;
						NodeInterfaceBean toInterface = link.port2;
						
						// check if swapped site and NE
						if(existingLink.getSite1Id().equals(link.ne1.getSiteId()) && existingLink.getSite2Id().equals(link.ne1.getSiteId()))
						{
							fromNe = link.ne2.getId();
							toNe = link.ne1.getId();
							fromInterface = link.port2;
							toInterface = link.port1;
						}
						
						invTrLink.setNode1Id(fromNe);
						invTrLink.setNode2Id(toNe);
						
						// check if the link NEs have the same link sites
						//OMAN-6813: Tx link SITE not getting updated if Node SIte updated
						if(existingLink.getSite1Id() != null && !existingLink.getSite1Id().equals(link.ne1.getSiteId()))
						{
							String errorMessage = "Link " + existingLink.getObjectId() + ": Link NE " + fromNe + " has different site than link site " + existingLink.getSite1Id();
							log.error(errorMessage);
							addError(errorMessage, NeTypes.TRANSMISSION_LINK, Category.MISSING_MATCHED_SITE);
//							continue;
						}
						
						//OMAN-6813: Tx link SITE not getting updated if Node SIte updated
						if(existingLink.getSite2Id() != null && !existingLink.getSite2Id().equals(link.ne2.getSiteId()))
						{
							String errorMessage = "Link " + existingLink.getObjectId() + ": Link NE " + toNe + " has different site than link site " + existingLink.getSite2Id();
							log.error(errorMessage);
							addError(errorMessage, NeTypes.TRANSMISSION_LINK, Category.MISSING_MATCHED_SITE);
//							continue;
						}
						
						invTrLink.setNodeInterface1Id(fromInterface.getNodeInterface().getId());
						invTrLink.setNodeInterface2Id(toInterface.getNodeInterface().getId());
						invTrLink.setRoutingMetric(1F);
						invTrLink.setNetStatus(link.status != null ? link.status : getDefaultManual(PointElementType.trlink));
						invTrLink.setExternalCode(link.externalCode);
						invTrLink.setName(link.name);
						
						if(link.linkDate == null)
							link.linkDate = existingLink.getLinkDate();
						
						if(link.requester == null || link.requester.isEmpty())
							link.requester = existingLink.getRequester();
						
						invTrLink.setLinkDate(link.linkDate);
						invTrLink.setRequester(link.requester);
						invTrLink.setCongestionThreshold(link.congestionThreshold);
						invTrLink.setCapacity(link.capacity);
						invTrLink.setMaxE1Capacity(link.maxE1Capacity);
						invTrLink.setEnabledRlag(link.enableRlag);
						invTrLink.setDirection(link.direction);
						invTrLink.setSourceIndex(link.sourceIndex);
						
						if(link.trLinkType != null)
						{
							try
							{
								if(UcmdbServiceProvider.getInstance().getTransmissionLinkService()
										.saveTrLink(invTrLink, toNe, true, true, false, null, nodesAddresses, parentProcess)!=null)
										
								{
									linkList.add(existingLink);
									addLink(existingLink);
								}
								
								if(link.errorAlarm != null)
								{
									String errorAlarm = link.errorAlarm;
									 addError(UcmdbI18nManager.getTextParam("ucmdb.error.handler.trLink.successfullyAdded", link.objectId) + " "+ errorAlarm+" "+ existingLink.getObjectId()+" "+linkId,
									        NeTypes.TRANSMISSION_LINK,  link.category);
								}
								
								if(fromInterface.isDown())
								{
									 addError(
									        UcmdbI18nManager.getTextParam("ucmdb.error.handler.trLink.interfaceStatusTurnToUp", fromInterface.toString(), link.objectId),
									        NeTypes.TRANSMISSION_LINK, Category.UNKNOWN_CATEGORY);
								}
								if(toInterface.isDown())
								{
									addError(
											UcmdbI18nManager.getTextParam("ucmdb.error.handler.trLink.interfaceStatusTurnToUp", toInterface.toString(), link.objectId),
									        NeTypes.TRANSMISSION_LINK, Category.UNKNOWN_CATEGORY);
								}
							}
							catch(UcmdbException e)
							{
								 String errorMessage = e.getMessage();
								if(!errorMessage.contains(link.objectId))
									errorMessage = errorMessage + UcmdbI18nManager.getTextParam("ucmdb.exception.transmissionLink.error", link.objectId);
								addError(errorMessage, NeTypes.TRANSMISSION_LINK, Category.UNKNOWN_CATEGORY);
								 
							}
						}
					}
				}
				if(linkList.size() > 0)
				{
					// added for DWDM
					try
					{
						trafficManager.redimensionTrLinks(linkList, versionId);
					}
					catch(UcmdbException e)
					{
						addError(UcmdbI18nManager.getText("ucmdb.exception.unexpectedError.redimension"), NeTypes.TRANSMISSION_LINK, Category.UNEXPECTED_ERROR_INREDIMENSION);
					}
					
				}
			} catch (UcmdbException e) {
				addError(e.getMessage(), e.getCat());
			}
			}
			if (getErrorList().size() > 0)
				ucmdbErrorImportLineService.saveAll(getErrorList());
		}
		
		
	
	private String unifyKey(String key) {
		
		if(key != null)
			return key.toLowerCase();
		return key;
	}
	
	private void addLink(TransmissionLink link) {
		
		if(link.isConfigured())
		{
			linkMapByObjectId.put(unifyKey(link.getObjectId()), link);
			linkMapByExternalCode.put(unifyKey(link.getExternalCode()), link);
			notConfiguredLinkMapByObjectId.remove(unifyKey(link.getObjectId()));
		}
		else
			notConfiguredLinkMapByObjectId.put(unifyKey(link.getObjectId()), link);
	}
	
	private boolean validateTrLinkData(String linkId, Site fromSite, String fromSiteId, Site toSite, String toSiteId, InvNetworkElement ne1, String ne1Id, InvNetworkElement ne2,
	        String ne2Id, NodeInterfaceBean port1, String port1Name, NodeInterfaceBean port2, String port2Name) {
		
		boolean result = true;
		
		if(fromSite == null)
		{
		
			addError(UcmdbI18nManager.getTextParam("ucmdb.exception.transmissionLink.site.not.found", fromSiteId, linkId), NeTypes.TRANSMISSION_LINK,
					Category.INVALID_SITE);
			result = false;
		}
		
		if(toSite == null)
		{
		
			addError(UcmdbI18nManager.getTextParam("ucmdb.exception.transmissionLink.site.not.found", toSiteId, linkId), NeTypes.TRANSMISSION_LINK,
					Category.INVALID_SITE);
			
			result = false;
		}
		
		if(ne1 == null)
		{
			addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.node1", linkId, ne1Id), NeTypes.TRANSMISSION_LINK,
					Category.MISSING_NODE);
			
			result = false;
		}
		
		if(ne2 == null)
		{
			addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.node2", linkId, ne2Id), NeTypes.TRANSMISSION_LINK,
					Category.MISSING_NODE);
			result = false;
		}
		
		if(port1 == null)
		{
			addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.node1BoardType1Interface", ne1Id, port1Name, ne2Id, port2Name, linkId), NeTypes.TRANSMISSION_LINK,
					Category.MISSING_DATA);
			
			result = false;
		}
		
		if(port2 == null)
		{
			addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.node2BoardType2Interface", ne2Id, port2Name, ne1Id, port1Name, linkId), NeTypes.TRANSMISSION_LINK,
					Category.MISSING_DATA);
		
			result = false;
		}
		
		return result;
	}
	
	class MatchedLink implements Serializable {
		
		/** serialVersionUID */
		private static final long serialVersionUID = 1L;
		
		private TransmissionLink trLink;
		private String errorAlarm;
		private Category category;
		
		public MatchedLink(TransmissionLink trLink, String errorAlarm,Category category) {
			this.setTrLink(trLink);
			this.setErrorAlarm(errorAlarm);
			this.setCategory(category);
		}
		
		public TransmissionLink getTrLink() {
			return trLink;
		}
		
		public void setTrLink(TransmissionLink trLink) {
			this.trLink = trLink;
		}
		
		public String getErrorAlarm() {
			return errorAlarm;
		}
		
		public void setErrorAlarm(String errorAlarm) {
			this.errorAlarm = errorAlarm;
		}
		public Category getCategory() {
			return category;
		}
		
		public void setCategory(Category category) {
			this.category = category;
		}
	}
	
	private NetStatus valueOfLinkStatus(String statusStr) {
		
		if(statusStr != null && !statusStr.trim().isEmpty())
		{
			Collection<NetStatus> statusList = UcmdbServiceProvider.getInstance().getNetStatusService().findNepStatusByElementType(PointElementType.trlink);
			
			if(statusList != null && !statusList.isEmpty())
			{
				for (NetStatus netStatus : statusList)
					if(netStatus.getName().equals(statusStr.trim()))
						return netStatus;
			}
			
			// status not found
			addError("Status not defined for transmission links: " + statusStr, NeTypes.TRANSMISSION_LINK, Category.STATUS_NOT_FOUND);
		}
		
		return null;
	}
	
	public boolean isAllowChangeMWLinkType() {
		return allowChangeMWLinkType;
	}
	
	public void setAllowChangeMWLinkType(boolean allowChangeMWLinkType) {
		this.allowChangeMWLinkType = allowChangeMWLinkType;
	}
	
	private class LinkData {
		
		String objectId, name, externalCode;
		InvNetworkElement ne1, ne2;
		NodeInterfaceBean port1, port2;
		Site site1, site2;
		TransmissionLinkType trLinkType;
		LocalDateTime linkDate;
		String requester;
		Float congestionThreshold, capacity;
		Long maxE1Capacity;
		boolean enableRlag;
		PortFlowDirection direction;
		Integer sourceIndex;
		String status;
		String errorAlarm;
		Category category;
	}
	
}
