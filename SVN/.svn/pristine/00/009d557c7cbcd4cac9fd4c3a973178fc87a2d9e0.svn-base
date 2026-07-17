package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.nodeinterface.ElementCustomizedAttributeDto;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.Mask;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.hibernate.AntennaOnSite;
import com.nettom.ace.ucmdb.domain.model.hibernate.Feeder;
import com.nettom.ace.ucmdb.domain.model.mpls.cloud.Cloud;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.AntennaArm;
import com.nettom.ace.ucmdb.domain.model.network.AntennaSupport;
import com.nettom.ace.ucmdb.domain.model.network.Battery;
import com.nettom.ace.ucmdb.domain.model.network.Cgp;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Combiner;
import com.nettom.ace.ucmdb.domain.model.network.CoreElement;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Generator;
import com.nettom.ace.ucmdb.domain.model.network.Ggsn;
import com.nettom.ace.ucmdb.domain.model.network.Hlr;
import com.nettom.ace.ucmdb.domain.model.network.Hss;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.Ipclk;
import com.nettom.ace.ucmdb.domain.model.network.Jumper;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Mgw;
import com.nettom.ace.ucmdb.domain.model.network.Msc;
import com.nettom.ace.ucmdb.domain.model.network.Mss;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Pgw;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.model.network.RanBsNode;
import com.nettom.ace.ucmdb.domain.model.network.Repeater;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.Splitter;
import com.nettom.ace.ucmdb.domain.model.network.Tma;
import com.nettom.ace.ucmdb.domain.model.network.Tmb;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.XDSLBox;
import com.nettom.ace.ucmdb.domain.model.network.XDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Dxx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Mfs;
import com.nettom.ace.ucmdb.domain.model.network.gsm.PcuCard;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrauBoard;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trx;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCarrier;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AdditionalInfoAttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QAdditionalInfoAttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;
import com.nettom.ace.ucmdb.domain.repository.network.ElementCustomizedAttributeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.nodeInterfaces.AdditionalInfoAttributeTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ElementCustomizedAttributeService
		extends UcmdbGenericEntityService<ElementCustomizedAttribute, String, ElementCustomizedAttributeRepository> {

	@Autowired
	private AdditionalInfoAttributeTypeService additionalInfoAttributeTypeService;

	public ElementCustomizedAttributeService(ElementCustomizedAttributeRepository catalogItemRepo) {
		super.getRepository();
	}

	public Collection<ElementCustomizedAttribute> getElementCustomizedAttributesByElementType(
			PossibleNodeType possibleNodeType) {
		
		   QElementCustomizedAttribute eca = new QElementCustomizedAttribute("eca");
		   QAdditionalInfoAttributeType aat = new QAdditionalInfoAttributeType("aat");

		   return getJPAQueryFactory()
		       .select(eca)
		       .from(eca)
		       .innerJoin(aat).on(aat.attribute.eq(eca.id))
		       .where(aat.elementType.eq(possibleNodeType))
		       .fetch();
	}

	public ElementCustomizedAttribute findWithAllAssociationsById(String id) {
		Optional<ElementCustomizedAttribute> elementCustomizedAttributeOptional = super.getRepository()
				.findWithAllAssociationsById(id);
		if (!elementCustomizedAttributeOptional.isPresent()) {
			String exception = UcmdbI18nManager.getTextParam("exception.element.does.not.exist");
			throw new RuntimeException(exception);
		}
		return elementCustomizedAttributeOptional.get();
	}

	public Optional<ElementCustomizedAttribute> findElementByName(String name) {
		Optional<ElementCustomizedAttribute> elementCustomizedAttributeOptional = super.getRepository()
				.findByName(name);
		return elementCustomizedAttributeOptional;
	}

	@Override
	public ElementCustomizedAttribute save(ElementCustomizedAttribute entity) {
		ElementCustomizedAttribute elementCustomizedAttribute = null;
		try {
			if (entity.getId() != null && !entity.getId().isEmpty()) {
				Optional<ElementCustomizedAttribute> elementCustomizedAttributeOptional = super.getRepository()
						.findById(entity.getId());
				if (!elementCustomizedAttributeOptional.isPresent()) {
					String exception = UcmdbI18nManager.getTextParam("exception.element.does.not.exist");
					throw new RuntimeException(exception);
				}
				elementCustomizedAttribute = elementCustomizedAttributeOptional.get();

			}
		} catch (Exception e) {
			String error = UcmdbI18nManager.getTextParam("exception.wrong.behavior");
			throw new RuntimeException(error + ": " + e.getMessage());
		}
		return elementCustomizedAttribute;
	}

	public ElementCustomizedAttribute getElementCustomizedAttributeByName(String name) {
		for (ElementCustomizedAttribute elementCustomizedAttribute : findAnyMatching(
				QElementCustomizedAttribute.elementCustomizedAttribute.name.eq(name)))
			if (elementCustomizedAttribute.getName().equals(name))
				return elementCustomizedAttribute;
		return null;
	}

	public Map<String, ElementCustomizedAttribute> getExistingCustomizedAttributesByType(
			Collection<ElementCustomizedAttribute> elementCustomizedAttributesByType, PossibleNodeType nodeType) {
		try {
			Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName = new HashMap<>();
			if (elementCustomizedAttributesByType == null)
				elementCustomizedAttributesByType = getElementCustomizedAttributesByElementType(nodeType);

			for (ElementCustomizedAttribute customizedAttribute : elementCustomizedAttributesByType)
				existingCustomizedAttributesByAttributeName.put(customizedAttribute.getName().toLowerCase(),
						customizedAttribute);
			return existingCustomizedAttributesByAttributeName;
		} finally {
		}
	}

//	public Set<PossibleNodeType> getAvailableNodeTypes(){
//		Set<PossibleNodeType> nodeTypes = new HashSet<PossibleNodeType>();
//		if(additionalInfoAttributeTypes!=null){
//			for (AdditionalInfoAttributeType infoAttributeType : additionalInfoAttributeTypes) {
//				if(infoAttributeType.getElementType()!=null)
//					nodeTypes.add(infoAttributeType.getElementType());
//			}
//		}
//		return nodeTypes;
//	}
//	
//	public Set<PossibleNodeType> getAttachedElements() {
//		Set<PossibleNodeType> elementTypes = new HashSet<PossibleNodeType>();
//		for(AdditionalInfoAttributeType t : getAdditionalInfoAttributeTypes()) {
//			elementTypes.add(t.getElementType());
//			elementTypes.addAll(t.getElementType().getEquivalents());
//		}
//		return elementTypes;
//	}

	public void deleteElementCustomizedAttributes(List<ElementCustomizedAttribute> elementCustomizedAttributes,
			String versionId) throws UcmdbException {

		StringBuffer notDeleteElements = new StringBuffer();
		List<ElementCustomizedAttribute> successfulDeletedElementCustomizedAttributes = new ArrayList<ElementCustomizedAttribute>();

		for (ElementCustomizedAttribute deletedAttribute : elementCustomizedAttributes) {
			try {
				String id = deletedAttribute.getId();
				Optional<ElementCustomizedAttribute> attr = getRepository().findById(id);
				if (attr != null) {
					getRepository().deleteById(attr.get().getId());

					Set<ElementAdditionalInfoFixed> infos = UcmdbServiceProvider.getInstance()
							.getElementAdditionalInfoFixedService().findByFixedRefAndVersionId(id, versionId).stream()
							.collect(Collectors.toSet());

					if (infos != null) {
						for (ElementAdditionalInfoFixed info : infos)
							UcmdbServiceProvider.getInstance().getElementAdditionalInfoFixedService().delete(info);
//						{
//							Object o = NepServices.getVersionService().getIMTObject(info.getVersionId(),
//									info.getElementId(), info.getElementType());
//							if (o != null && o instanceof IElementWithAdditionalInfo)
//								NepServices.getAdditionalInfoService()
//										.removeElementAdditionalInfo(((IElementWithAdditionalInfo) o), info);
//							getAddPersister().removeAdditionalInfo(info.getId());
//							getDeletePersister().addElementAdditinonalInfo(info);
//						}	
//						getVersionRegistry().getCustomizedAttribConfigWithInfoMapSetRepository().remove(versionId, id);
					}

					successfulDeletedElementCustomizedAttributes.add(attr.get());
				}
			} catch (Exception e) {
				notDeleteElements
						.append(UcmdbI18nManager.getTextParam("exception.deleteServiceImpl.deleteAdditioanlInfo",
								deletedAttribute.getName()) + "\n");
			}
		}

//		if (notDeleteElements.length() > 0) {
//			throw new NptWarning(notDeleteElements.toString(), successfulDeletedElementCustomizedAttributes);
//		}
	}

	public void validateName(String id, String name) throws UcmdbException {
		if (name == null || name.length() < 1 || "".equals(name.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.validator"));

		if (name.length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.less.characters"));

		if (nameExist(id, name.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.exist"));
	}

	public boolean nameExist(String id, String name) {
		Optional<ElementCustomizedAttribute> e = getRepository().findByName(name);
		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}

	private void setAttachedElements(String id, Set<PossibleNodeType> selectedNodes) {

		Map<PossibleNodeType, AdditionalInfoAttributeType> oldMap = new HashMap<PossibleNodeType, AdditionalInfoAttributeType>();

		for (AdditionalInfoAttributeType type : additionalInfoAttributeTypeService.findAnyMatching())
			oldMap.put(type.getElementType(), type);

		Map<String, AdditionalInfoAttributeType> selectedMap = new HashMap<String, AdditionalInfoAttributeType>();
		Set<AdditionalInfoAttributeType> set = new HashSet<AdditionalInfoAttributeType>();

		AdditionalInfoAttributeType o = null;

		for (PossibleNodeType type : selectedNodes) {
			List<AdditionalInfoAttributeType> toDelete = additionalInfoAttributeTypeService
					.findAnyMatching(QAdditionalInfoAttributeType.additionalInfoAttributeType.elementType.eq(type)
							.and(QAdditionalInfoAttributeType.additionalInfoAttributeType.attribute.eq(id)));
			
			if(toDelete != null && !toDelete.isEmpty())
				additionalInfoAttributeTypeService.delete(toDelete.get(0));
			
			o = new AdditionalInfoAttributeType();
			o.setId(getIdStatic());
			o.setElementType(type);
			o.setAttribute(id);
			selectedMap.put(o.getId(), o);
		}

		for (AdditionalInfoAttributeType type : selectedMap.values()) {
//			if (oldMap.containsKey(type.getElementType()))
//				set.add(oldMap.get(type.getElementType()));
//			else
			set.add(type);
			additionalInfoAttributeTypeService.save(type);
		}

//		attribute.getAdditionalInfoAttributeTypes().clear();
//		attribute.setAdditionalInfoAttributeTypes(set);
	}

	public void saveElementCustomizedAttribute(ElementCustomizedAttributeDto dto) {
		ElementCustomizedAttribute entity = new ElementCustomizedAttribute();
		entity.setId(dto.getId());
		entity.setName(dto.getName());
		entity.setAutoImported(dto.isAutoImported());
		entity.setDefaultCategory(dto.getDefaultCategory());
		entity.setDefaultValue(dto.getDefaultValue());
		entity.setDocumentExtensions(dto.getDocumentExtensions());
		entity.setDefaultImportedAndExported(dto.isDefaultImportedAndExported());
		entity.setRole(dto.getRole());
		entity.setType(dto.getType());

//		if (entity.getId() != null)
//			setAttachedElements(entity.getId(), UcmdbServiceProvider.getInstance()
//					.getAdditionalInfoAttributeTypeService().getAttachedElements(entity.getId()));
		if (entity.getId() == null) {
			entity.setId(getIdStatic());
			Role role = UcmdbServiceProvider.getInstance().getRoleService().findByRoleName(entity.getRole());

			if (role != null && role.getId() != null)
				entity.setRole(role.getId());

			super.save(entity);
		}

		setAttachedElements(entity.getId(), dto.getNodeTypes());
		super.save(entity);
	}

	public List<ElementCustomizedAttribute> getCustomizedAttributeListByElementType(Class<?> clazz) {
		
		NODES node = findNodesFromClass(clazz);
		ElementAdditionalInfo.ElementType elementType = node == null ? null : node.toElementType();;
		if(elementType != null)
			return new ArrayList<ElementCustomizedAttribute>(getElementCustomizedAttributesByElementType(PossibleNodeType.valueOf(node)));
		return new ArrayList<ElementCustomizedAttribute>();
	}
	
	public static NODES findNodesFromClass(Class<?> clazz) {
		if(clazz == null)
			return null;
		
		if(clazz == Bts.class)
			return NODES.BTS;
		else if(clazz == Site.class)
			return NODES.Site;
		else if(clazz == Bsc.class)
			return NODES.BSC;
		
		else if(clazz == NodeB.class)
			return NODES.NodeB;
		else if(clazz == ENodeB.class)
			return NODES.eNodeB;
		else if(clazz == Rnc.class)
			return NODES.RNC;
		else if(clazz == TransmissionLink.class)
			return NODES.TrLink;
		else if(clazz == Adm.class)
			return NODES.ADM;
		else if(clazz == Jumper.class)
			return NODES.Jumper;
		
		else if(clazz == Wdm.class)
			return NODES.WDM;
		else if(clazz == Idu.class)
			return NODES.IDU;
		else if(clazz == AtmSwitch.class)
			return NODES.ATMSwitch;
		else if(clazz == Cloud.class)
			return NODES.Cloud;
		else if(clazz == SmartExtension.class)
			return NODES.SmartExtension;
		else if(clazz == EthernetSwitch.class)
			return NODES.EthernetSwitch;
		else if(clazz == Router.class)
			return NODES.ROUTER;
		
		else if(clazz == Msc.class)
			return NODES.MSC;
		else if(clazz == Mgw.class)
			return NODES.MGW;
		else if(clazz == Mss.class)
			return NODES.MSS;
		else if(clazz == Sgsn.class)
			return NODES.SGSN;
		else if(clazz == Hss.class)
			return NODES.HSS;
		else if(clazz == Pgw.class)
			return NODES.PGW;
		else if(clazz == Ggsn.class)
			return NODES.GGSN;
		
		else if(clazz == CircuitTraffic.class)
			return NODES.Circuit_Traffic;
		else if(clazz == SRanController.class)
			return NODES.SRanController;
		else if(clazz == Battery.class)
			return NODES.Battery;
		else if(clazz == Generator.class)
			return NODES.Generator;
		else if(clazz == MDU.class)
			return NODES.MDU;
		else if(clazz == Mdf.class)
			return NODES.MDF;
		else if(clazz == ONT.class)
			return NODES.ONT;
		
		else if(clazz == OpticalSplitter.class)
			return NODES.Optical_Splitter;
		else if(clazz == MultiTechnologyAccess.class)
			return NODES.MultiTechnologyAccess;
		else if(clazz == Mask.class)
			return NODES.MASK;
		else if(clazz == MME.class)
			return NODES.MME;
		else if(clazz == SGW.class)
			return NODES.SGW;
		else if(clazz == RanBsNode.class)
			return NODES.RAN_BS;
		
		else if(clazz == CoreElement.class)
			return NODES.COREELEMENT;
		else if(clazz == Splitter.class)
			return NODES.Splitter;
		else if(clazz == Combiner.class)
			return NODES.Combiner;
		else if(clazz == Tma.class)
			return NODES.TMA;
		else if(clazz == Tmb.class)
			return NODES.TMB;
		else if(clazz == Feeder.class)
			return NODES.Feeder;
		else if(clazz == Repeater.class)
			return NODES.Repeater;
		else if(clazz == RadioAntenna.class)
			return NODES.RadioAntenna;
		else if(clazz == AntennaSupport.class)
			return NODES.AntennaSupport;
		else if(clazz == AntennaArm.class)
			return NODES.AntennaArm;
		else if(clazz == Trx.class)
			return NODES.TRX;
		else if(clazz == ThreeGCarrier.class)
			return NODES.ThreeGCarrier;
		else if(clazz == GsmCell.class)
			return NODES.GSMCell;
		else if(clazz == ThreeGCell.class)
			return NODES.UMTSCell;
		else if(clazz == LteCell.class)
			return NODES.LTECell;
		else if(clazz == PcuCard.class)
			return NODES.PCU_CARD;
		else if(clazz == Mfs.class)
			return NODES.MFS;
		else if(clazz == GsmLocationArea.class)
			return NODES.GSM_LAC;
		else if(clazz == GsmRoutingArea.class)
			return NODES.GSM_RAC;
		else if(clazz == Trau.class)
			return NODES.TRAU;
		else if(clazz == TrauBoard.class)
			return NODES.TRAUBOARD;
		else if(clazz == Hlr.class)
			return NODES.HLR;
		else if(clazz == Ipclk.class)
			return NODES.IPCLK;
		else if(clazz == Cgp.class)
			return NODES.CGP;
		else if(clazz == Odf.class)
			return NODES.ODF;
		else if(clazz == GsmDfd.class)
			return NODES.DFD;
		else if(clazz == Dxx.class)
			return NODES.DXX;
		else if(clazz == FoCable.class)
			return NODES.FOCable;
		else if(clazz == OspPathway.class)
			return NODES.OspPathway;
		else if(clazz == CopperCable.class)
			return NODES.CopperCable;
		else if(clazz == CoaxCable.class)
			return NODES.COAX_CABLE;
		else if(clazz == AntennaOnSite.class)
			return NODES.MW_ANTENNA;
		else if(clazz == XDSLSplitter.class)
			return NODES.XDSL_SPLITTER;
		else if(clazz == XDSLBox.class)
			return NODES.XDSL_BOX;
		
		return null;
	}
	

	public Optional<ElementCustomizedAttribute> findElementCustomizedAttributeByName(String attributeName) {
		return getRepository().findByName(attributeName);
	}



	public Map<String, ElementCustomizedAttribute> getExistingCustomizedAttributesByTypes(Set<String> elementCustomizedAttributesNamesLowerCase, PossibleNodeType nodeType) throws UcmdbException {
			Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName = new HashMap<>();
			if(elementCustomizedAttributesNamesLowerCase != null && !elementCustomizedAttributesNamesLowerCase.isEmpty())
			{
				Collection<ElementCustomizedAttribute> elementCustomizedAttributesByType = getElementCustomizedAttributesByElementType(nodeType);
				
				for (ElementCustomizedAttribute customizedAttribute : elementCustomizedAttributesByType)
					if(elementCustomizedAttributesNamesLowerCase.contains(customizedAttribute.getName().toLowerCase()))
						existingCustomizedAttributesByAttributeName.put(customizedAttribute.getName().toLowerCase(), customizedAttribute);
					
			}
			return existingCustomizedAttributesByAttributeName;
		
	}

}