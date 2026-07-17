package com.nettom.ace.ucmdb.domain.service.common.parser1x3x;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.dto.ElementTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.common.TransmissionLinkServerCsvHandler;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class Transmission1x3xParser extends ServerCsv1x3xParser {
	
	private static final Log log = LogFactory.getLog(Transmission1x3xParser.class);

	private InvNetworkElement telecomNodeBean1 = null;
	private InvNetworkElement telecomNodeBean2 = null;
	private InvNodeInterface nodeInterfaceBean1 = null;
	private InvNodeInterface nodeInterfaceBean2 = null;
	
	 private boolean isMassiveTranmsissionLink = false;
	private Set<String> autoConfiguredLinks = new HashSet<>();
	private Collection<ElementCustomizedAttribute> elementCustomizedAttributes;

	
	public Transmission1x3xParser(Attribute[] attributes, String versionId,
	    boolean enable1x3xParser
	       /* List<MWConfiguration> mwConfigurationList, MWInternalService mwInternalService*/) {
		super(attributes, versionId,
		        enable1x3xParser, true);
	}
	
	public Transmission1x3xParser(Attribute[] attributes, String versionId,  boolean enable1x3xParser, boolean isMassiveTranmsissionLink) {
		super(attributes, versionId, enable1x3xParser, true);
		
		this.isMassiveTranmsissionLink = isMassiveTranmsissionLink;
	}
	
	@Override
	protected void initHandler() {
		/*if(this.mwInternalService == null && this.mwConfigurationList == null)*/
			csvHandler = new TransmissionLinkServerCsvHandler(attribute, versionId );
		/*else
			csvHandler = new TransmissionServerCsvHandler(attribute, versionId
			         , mwConfigurationList, mwInternalService);*/
		try{
			elementCustomizedAttributes = UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().getElementCustomizedAttributesByElementType(PossibleNodeType.trlink);
		}
		catch(Exception e){
			log.error(e.getMessage(),e);
		}
	}
	
	@Override
	/*
	 * (non-Javadoc)
	 * @see com.mobinets.nep.npt.csv.handler.parser1x3x.ServerCsv1x3xParser#processCsvLines(java.util.List): process the trlink csv line, try to add the possible missing info: node1, node1,
	 * interface1, interface2
	 */
	protected List<String[]> processCsvLines(List<String[]> srcCsvLines) {
		
		if(srcCsvLines == null || srcCsvLines.size() == 0)
			return srcCsvLines;
		
		Set<String> existIds = new HashSet<String>();
		
		// First update site category and fill used interfaces by node
		List<String[]> newSrcCsvLines = new ArrayList<String[]>();
		//Map<String, NptObject<?>> sites = networkBuildingManager.getNptObjectMap(PossibleNodeType.Site.toString());
		int lineNumber = -1;
		for (String[] _cols : srcCsvLines)
		{
			lineNumber++;
			String id = _cols[0].trim();
			
			if(id.length() == 0 && !isMassiveTranmsissionLink)
			{
				addError("Transmission link ID not found at line : " + lineNumber, NeTypes.TRANSMISSION_LINK, Category.MISSING_TRANS_LINK);
				continue;
			}

			String siteidf = "";
			if(_cols[1] != null)
				siteidf = _cols[1];
			
			String siteidt = "";
			if(_cols[2] != null)
				siteidt = _cols[2].trim();
			Site site=UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteidf, versionId);
			/*if(site!=null)
				networkBuildingManager.updateSiteTrlinksCount(siteidt);
			else
			{*/
			if(site==null) {
				 addError(ImporterErrorTemplate.getMissingSiteMessage( siteidf,  id,  NeTypes.TRANSMISSION_LINK), NeTypes.TRANSMISSION_LINK,Category.MISSING_SITE);
				continue;
			}
			Site site1=UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteidt, versionId);
			
			/*if(site1!=null)
				networkBuildingManager.updateSiteTrlinksCount(siteidt);
			else
			{*/if(site1==null) {
				 addError(UcmdbI18nManager.getTextParam("ucmdb.exception.transmissionLink.site.not.found", siteidt, id), NeTypes.TRANSMISSION_LINK,Category.MISSING_SITE);
				continue;
			}
			
			if(isMassiveTranmsissionLink && id.length() > 0)
			{
				existIds.add(id);
			}
			
			String nodeType1 = "";
			if(_cols[3] != null)
				nodeType1 = _cols[3].trim();
			
			String node1 = "";
			if(_cols[4] != null)
				node1 = _cols[4].trim();
			InvNetworkElement nptObject1 = null;
			if(node1.length() > 0)
			{
				node1 = node1.trim();
				nptObject1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findByObjectIdAndNodeType(node1, PossibleNodeType.valueOf(nodeType1), versionId);
				if(nptObject1 == null)
				{
					addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.nodeNotFound", id, node1), NeTypes.TRANSMISSION_LINK, Category.MISSING_DATA);
					continue;
				}
			}
			
			String nodeType2 = "";
			if(_cols[5] != null)
				nodeType2 = _cols[5].trim();
			
			String node2 = "";
			if(_cols[6] != null)
				node2 = _cols[6].trim();
			
			InvNetworkElement nptObject2 = null;
			if(node2.length() > 0)
			{
				nptObject2 =  UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findByObjectIdAndNodeType(node2, PossibleNodeType.valueOf(nodeType2), versionId);
				if(nptObject2 == null)
				{
					addError(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.nodeNotFound", id, node2), NeTypes.TRANSMISSION_LINK, Category.MISSING_DATA);
					continue;
				}
			}
			
			String int1 = "";
			if(_cols[9] != null)
				int1 = _cols[9].trim();
			
			if(int1.length() > 0)
			{
				if(node1.length() > 0)
				{
				//	networkBuildingManager.mappingNodeToInterface(nptObject1.getId(), int1);
				}
			}
			String int2 = "";
			if(_cols[10] != null)
				int2 = _cols[10].trim();
			if(int2.length() > 0)
			{
				if(node2.length() > 0)
				{
					//networkBuildingManager.mappingNodeToInterface(nptObject2.getId(), int2);
				}
			}
			
			newSrcCsvLines.add(_cols);
		}
		
		//networkBuildingManager.updateSiteCategory();
		
		if(isMassiveTranmsissionLink)
		{
			for(TransmissionLink link : versionService.getTrLinks(versionId))
				existIds.add(link.getObjectId());
		}
		
		// int size = srcCsvLines.get(0).length;
		List<String[]> resSrcCsvLines = new ArrayList<String[]>();
		for (String[] _cols : newSrcCsvLines)
		{
			// size = _cols.length;
			String id = "";
			if(_cols[0] != null)
				id = _cols[0].trim();
			
			String siteidf = "";
			if(_cols[1] != null)
				siteidf = _cols[1].trim();
			
			String siteidt = "";
			if(_cols[2] != null)
				siteidt = _cols[2].trim();
			
			String nodeType1 = "";
			if(_cols[3] != null)
				nodeType1 = _cols[3].trim();
			
			String node1 = "";
			if(_cols[4] != null)
				node1 = _cols[4].trim();
			
			String nodeType2 = "";
			if(_cols[5] != null)
				nodeType2 = _cols[5].trim();
			
			String node2 = "";
			if(_cols[6] != null)
				node2 = _cols[6].trim();
			
			String int1 = "";
			if(_cols[9] != null)
				int1 = _cols[9].trim();
			
			String int2 = "";
			if(_cols[10] != null)
				int2 = _cols[10].trim();
			
			String type = "";
			if(_cols[11] != null)
				type = _cols[11].trim();
			
			if(isMassiveTranmsissionLink && id.toString().trim().isEmpty())
			{
				int counter = 0;
				id = siteidf + "-" + siteidt + (type.isEmpty() ? "" : "-" + type);
				while (true)
				{
					counter++;
					if(!existIds.contains(id))
					{
						existIds.add(id);
						break;
					}else
						id =  siteidf + "-" + siteidt + (type.isEmpty() ? "" : "-" + type) + "(" + counter + ")";
				}
			}
			
			telecomNodeBean1 = null;
			telecomNodeBean2 = null;
			if(node1.length() > 0)
			{
				telecomNodeBean1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findByObjectIdAndNodeType(node1, PossibleNodeType.valueOf(nodeType1), versionId);
			}
			if(node2.length() > 0)
			{
				telecomNodeBean2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findByObjectIdAndNodeType(node2, PossibleNodeType.valueOf(nodeType2), versionId);
			}
			
			TransmissionLinkType transmissionLinkTypeBean = null;
			if(type != null && type.length() > 0)
			{
				//transmissionLinkTypeBean = networkBuildingManager.getLinkType(type);
				if(transmissionLinkTypeBean == null)
				{
					addError("Type not found : " + type, NeTypes.TRANSMISSION_LINK, Category.UNDEFINED_TYPE);
					
					removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
					resSrcCsvLines.add(_cols);
					continue;
				}
			}
			else
			{
				if(node1 == null || node1.isEmpty() || node2 == null || node2.isEmpty() || int1 == null || int1.isEmpty() || int2 == null || int2.isEmpty())
				{
					addError("Link Type is not specified for : " + id, NeTypes.TRANSMISSION_LINK, Category.UNDEFINED_TYPE);
					
					removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
					continue;
				}
				resSrcCsvLines.add(_cols);
				continue;
			}
			
			//networkBuildingManager.setIsInternal(siteidf.equals(siteidt));
			
			nodeInterfaceBean1 = null;
			nodeInterfaceBean2 = null;
			
		//	networkBuildingManager.setNodeIdToCompare(null);
			//networkBuildingManager.setTrLinkNodeinterface1(null);
			
			TransmissionLink oLinkBean =versionService.getTrLinkByObjectId(id,versionId);
			UcmdbServiceProvider.getInstance().getTransmissionLinkService()
					.findAnyMatching(QTransmissionLink.transmissionLink.
							objectId.eq(id)).stream().findFirst().orElse(null)
					/*.and(QTransmissionLink.transmissionLink))findNptObject(PossibleNodeType.trlink.toString(), id)*/;
			if(oLinkBean != null)// Edit Link
			{
				TransmissionLink transmissionLinkBean = (TransmissionLink) oLinkBean;
				if(telecomNodeBean1 == null)
				{
					nodeInterfaceBean1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService()
							.loadById(transmissionLinkBean.getNodeInterface1Id());
				}
				else if(telecomNodeBean1 != null && (int1 != null && !int1.isEmpty()))
				{
					String site = telecomNodeBean1.getSiteObjectId();
					
				//	nodeInterfaceBean1 = networkBuildingManager.findInterfaces(id, transmissionLinkTypeBean, site, telecomNodeBean1, int1, false);
					if(nodeInterfaceBean1 == null)
					{
						removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
						continue;
					}
				}
				else if(telecomNodeBean1 != null && (int1 == null || int1.isEmpty()))
				{
					String site = telecomNodeBean1.getSiteObjectId();
					int1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService()
							.loadById(transmissionLinkBean.getNodeInterface1Id()).getPortCaption();
					
					//nodeInterfaceBean1 = networkBuildingManager.findInterfaces(id, transmissionLinkTypeBean, site, telecomNodeBean1, int1, true);
					if(nodeInterfaceBean1 == null)
					{
						removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
						continue;
					}
				}
				telecomNodeBean1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeInterfaceBean1.getNodeId());
				
				//networkBuildingManager.setNodeIdToCompare(telecomNodeBean1.getId());
				
				if(telecomNodeBean2 == null)
				{
					nodeInterfaceBean2 =  UcmdbServiceProvider.getInstance().getInvNodeInterfaceService()
							.loadById(transmissionLinkBean.getNodeInterface2Id());
				}
				else if(telecomNodeBean2 != null && (int2 != null && !int2.isEmpty()))
				{
					String site = telecomNodeBean2.getSiteObjectId();
					
					//nodeInterfaceBean2 = networkBuildingManager.findInterfaces(id, transmissionLinkTypeBean, site, telecomNodeBean2, int2, false);
					if(nodeInterfaceBean2 == null)
					{
						removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
						continue;
					}
				}
				else if(telecomNodeBean2 != null && (int2 == null || int2.isEmpty()))
				{
					String site = telecomNodeBean2.getSiteObjectId();
					int2 =UcmdbServiceProvider.getInstance().getInvNodeInterfaceService()
							.loadById(transmissionLinkBean.getNodeInterface2Id()).getPortCaption();
					
					//nodeInterfaceBean2 = networkBuildingManager.findInterfaces(id, transmissionLinkTypeBean, site, telecomNodeBean2, int2, true);
					if(nodeInterfaceBean2 == null)
					{
						removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
						continue;
					}
				}
				telecomNodeBean2 = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeInterfaceBean2.getNodeId());;
				
			}
			else
			// Add link
			{
				String site = siteidf;
				if(telecomNodeBean1 != null)
				{
					site = telecomNodeBean1.getSiteObjectId();
				}
				
				//networkBuildingManager.setNodeIdToCompare(null);
				
				//nodeInterfaceBean1 = networkBuildingManager.findInterfaces(id, transmissionLinkTypeBean, site, telecomNodeBean1, int1, false);
				if(nodeInterfaceBean1 == null)
				{
					removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
					continue;
				}
				telecomNodeBean1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeInterfaceBean1.getNodeId());
				
				site = siteidt;
				if(telecomNodeBean2 != null)
				{
					site = telecomNodeBean2.getSiteObjectId();
				}
				
				//networkBuildingManager.setNodeIdToCompare(telecomNodeBean1.getID_NPT());
				//networkBuildingManager.setTrLinkNodeinterface1(nodeInterfaceBean1);
				
				//nodeInterfaceBean2 = networkBuildingManager.findInterfaces(id, transmissionLinkTypeBean, site, telecomNodeBean2, int2, false);
				if(nodeInterfaceBean2 == null)
				{
					removeNodeInterfaceMapping(telecomNodeBean1, telecomNodeBean2, int1, int2);
					continue;
				}
				telecomNodeBean2 =  UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeInterfaceBean2.getNodeId());
			}
			
			// Mark interfaces as used to not be use in the next iterations
		//	networkBuildingManager.mappingNodeToInterface(telecomNodeBean1.getId(), nodeInterfaceBean1.getPortCaption());
		//	networkBuildingManager.mappingNodeToInterface(telecomNodeBean2.getId(), nodeInterfaceBean2.getPortCaption());
			
			String[] newCol = _cols;
			newCol[0] = id;
			newCol[3] = telecomNodeBean1.getNodeType().toString();
			InvNode invNode1=versionService.findByNodeIdAndNodeTypeAndVersionId(telecomNodeBean1.getId(),telecomNodeBean1.getNodeType(),versionId);
			newCol[4] = (invNode1!= null && invNode1.getExternalCode() != null && !invNode1.getExternalCode().isEmpty())? invNode1.getExternalCode() : telecomNodeBean1.getObjectId();
			newCol[5] = telecomNodeBean2.getNodeType().toString();
			InvNode invNode2=versionService.findByNodeIdAndNodeTypeAndVersionId(telecomNodeBean2.getId(),telecomNodeBean2.getNodeType(),versionId);
			
			newCol[6] = (invNode2!=null && invNode2.getExternalCode() != null && !invNode2.getExternalCode().isEmpty())? invNode2.getExternalCode() : telecomNodeBean2.getObjectId();
			newCol[9] = nodeInterfaceBean1.getPortCaption();
			newCol[10] = nodeInterfaceBean2.getPortCaption();
			// board1.getBoardTypeCode().getBoardTypeCode();
			
			if(!compareInterfaces(int1, telecomNodeBean1, nodeInterfaceBean1))
			{
				autoConfiguredLinks.add(id);
			}
			
			if(!compareInterfaces(int2, telecomNodeBean2, nodeInterfaceBean2))
			{
				autoConfiguredLinks.add(id);
			}
			
			resSrcCsvLines.add(newCol);
		}
		
		//buffer.append(networkBuildingManager.getBuffer());
		
		//in case when this class add new nodes we need to refill the maps in the TransmissionServerCsvHandler
		((TransmissionLinkServerCsvHandler)csvHandler).prepareNeAndLinks();
		
		return resSrcCsvLines;
	}
	
	@Override
	protected void cleanUp() {
		
		//networkBuildingManager.cleanUp();
		
		for(TransmissionLink link : versionService.getTrLinks(versionId))
		{
			if(autoConfiguredLinks.contains(link.getObjectId()))
				setLinkToAutoConfigured(link);
		}
	}
	
	@Override
	public void line(Object object, int lineNumber) {
		String[] cols =  new String[0];
		if(object instanceof ElementTransmissionLink){
			 cols = buildValues((ElementTransmissionLink)object);
		}
		line(cols, lineNumber);
	}
	
	protected String[] buildValues(ElementTransmissionLink element){
		String[] cols = new String[23];
		
		cols[0] = strValue(element.getId());
		cols[1] = strValue(element.getSite1());
		cols[2] = strValue(element.getSite2());
		cols[3] = strValue(element.getNode1Type());
		cols[4] = strValue(element.getNode1());
		cols[5] = strValue(element.getNode2Type());
		cols[6] = strValue(element.getNode2());
		cols[7] = strValue(element.getBoardType1());
		cols[8] = strValue(element.getBoardType2());
		cols[9] = strValue(element.getInterfaceIndex1());
		cols[10] = strValue(element.getInterfaceIndex2());
		cols[11] = strValue(element.getType());
		cols[12] = strValue(element.getLinkName());
		cols[13] = strValue(element.getLinkDate());
		cols[14] = strValue(element.getRequester());
		cols[15] = strValue(element.getCongestionThreshold());
		cols[16] = strValue(element.getE1Capacity());
		cols[17] = strValue(element.getTrLinkCapacity());
		cols[18] = strValue(element.getConfiguration());
		cols[19] = strValue(element.getDirection());
		cols[20] = strValue(element.getSourceIndex());
		cols[21] = strValue(element.getNetStatus());	
		cols[22] = strValue(element.getExternalCode());		
		
		if(attribute == null || attribute.length == 0){
			attribute = new Attribute[22];
			for(int i=0; i<attribute.length;i++){
				attribute[i] = new Attribute("");
				attribute[i].setCol(i);
			}
		}
		
		return cols;
	}
	
	
	private Attribute[] updateAttributes() {
		int size = 22;
		if(srcCsvLines.size() > 0)
			size = srcCsvLines.get(0).length;
		Attribute[] attribVal = new Attribute[size];
		attribVal[0] = new Attribute(NptConstants.TRANSMISSION_LINK + NptConstants.idAttribute);
		attribVal[1] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.site1"));
		attribVal[2] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.site2"));
		attribVal[3] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.node1.type"));
		attribVal[4] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.node1"));
		attribVal[5] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.node2.type"));
		attribVal[6] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.node2"));
		attribVal[7] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.board1.type"));
		attribVal[8] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.board2.type"));
		attribVal[9] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.node.interface1"));
		attribVal[10] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.node.interface2"));
		attribVal[11] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.link.type"));
		attribVal[12] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.linkName"));
		attribVal[13] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.link_date"));
		attribVal[14] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.requester"));
		attribVal[15] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.congestionThredshold"));
		attribVal[16] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.max.e1.links"));
		attribVal[17] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.capacity"));
		attribVal[18] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.enabled_rlag"));
		attribVal[19] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.link.direction"));
		attribVal[20] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.link.sourceindex"));
		attribVal[21] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.link.status"));
		
		attribVal[0].setCol(0);
		attribVal[1].setCol(1);
		attribVal[2].setCol(2);
		attribVal[3].setCol(3);
		attribVal[4].setCol(4);
		attribVal[5].setCol(5);
		attribVal[6].setCol(6);
		attribVal[7].setCol(7);
		attribVal[8].setCol(8);
		attribVal[9].setCol(9);
		attribVal[10].setCol(10);
		attribVal[11].setCol(11);
		attribVal[12].setCol(12);
		attribVal[13].setCol(13);
		attribVal[14].setCol(14);
		attribVal[15].setCol(15);
		attribVal[16].setCol(16);
		attribVal[17].setCol(17);
		attribVal[18].setCol(18);
		attribVal[19].setCol(19);
		attribVal[20].setCol(20);
		attribVal[21].setCol(21);
		
		if(size >= 23)
		{
			attribVal[22] = new Attribute(UcmdbI18nManager.getText("ucmdb.import.conf.externalCode"));
			attribVal[22].setCol(22);
		}
		
		attribute = attribVal;
		
		return attribVal;
	}
	
	@Override
	protected void setAttributes() {
		csvHandler.setAttributes(updateAttributes());
	}
	
	private void removeNodeInterfaceMapping(InvNetworkElement telecomNodeBean1, InvNetworkElement telecomNodeBean2, String int1, String int2) {
	//	networkBuildingManager.removeMappingNodeToInterface(telecomNodeBean1, int1);
		//networkBuildingManager.removeMappingNodeToInterface(telecomNodeBean2, int2);
	}
	/*protected PhyInfoService getPhyInfoService(){
		return NepServices.getPhyInfoService();
	}*/
	
	private boolean compareInterfaces(String portCaption, InvNetworkElement node, InvNodeInterface nodeInterfaceBean)
	{
		if(portCaption == null || portCaption.isEmpty())
			return false;
		int cabinet1 = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getCabinetIndex(node.getId(), node.getNodeType(), portCaption, versionId);
				
		int shelf1 = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getShelfIndex(node.getId(), node.getNodeType(), portCaption, versionId);
				 
		int slot1 = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getSlotIndex(node.getId(), node.getNodeType(), portCaption, versionId);
		int board1 = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getBoardIndex(node.getId(), node.getNodeType(), portCaption, versionId);
				 
		int interface1 = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getInterfaceIndex(node.getId(), node.getNodeType(), portCaption, null, versionId);
				
		int cabinet1nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getCabinetIndex(node.getId(), node.getNodeType(), nodeInterfaceBean.getPortCaption(), versionId);
		
		
		int shelf1nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getShelfIndex(node.getId(), node.getNodeType(), nodeInterfaceBean.getPortCaption(), versionId);
				 
		int slot1nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getSlotIndex(node.getId(), node.getNodeType(), nodeInterfaceBean.getPortCaption(), versionId);
		int board1nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getBoardIndex(node.getId(), node.getNodeType(), nodeInterfaceBean.getPortCaption(), versionId);
				 
		int interface1nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getInterfaceIndex(node.getId(), node.getNodeType(), nodeInterfaceBean.getPortCaption(), nodeInterfaceBean.getBoardTypeCode(), versionId);		
		return cabinet1 == cabinet1nodeInterfaceBean && shelf1 == shelf1nodeInterfaceBean  && slot1 == slot1nodeInterfaceBean  && board1 == board1nodeInterfaceBean  &&  interface1 == interface1nodeInterfaceBean;
	}
	
	private void setLinkToAutoConfigured(TransmissionLink configuredLink)
	{
		ElementAdditionalInfo infoConfigured = null;
		Collection<ElementAdditionalInfo> infos = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().findByElementId(configuredLink.getElementId())
				;
		for(ElementAdditionalInfo info : infos)
		{
			if(info.getAttribute().equals(NptConstants.AutoConfiguredLink))
			{
				infoConfigured = info;
				break;
			}
		}
		if(infoConfigured == null)
		{
			infoConfigured = new ElementAdditionalInfo();
			infoConfigured.setAttribute(NptConstants.AutoConfiguredLink);
			infos.add(infoConfigured);
		}
		infoConfigured.setValue("True");
		infoConfigured.setVersionId(versionId);
		
		 try {
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAddInfo(infos,elementCustomizedAttributes, configuredLink.getID_NPT(), versionId);
		 } catch(UcmdbException e) {
			 
		 }
		 
	}
}
