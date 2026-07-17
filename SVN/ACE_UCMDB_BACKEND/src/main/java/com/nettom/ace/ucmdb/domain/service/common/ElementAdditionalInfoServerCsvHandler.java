package com.nettom.ace.ucmdb.domain.service.common;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.security.core.context.SecurityContextHolder;

import com.mobinets.toolbox.ua.User;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustConfConstraint.CustomizedProperyElement;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeShelf;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeShelf;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeCabinetService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.TransmissionLinkService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeShelfService;
import com.nettom.ace.ucmdb.domain.utils.ElementCustomizableAttributeUtils;
import com.nettom.ace.ucmdb.domain.utils.SecurityUtils;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class ElementAdditionalInfoServerCsvHandler extends ServerCsvHandler {

	protected static final Log log = LogFactory.getLog(ElementAdditionalInfoServerCsvHandler.class);

	protected String versionId;

	private LogicalInterfaceService logicalInterfaceService;
	private NodeCabinetService nodeCabinetService;
	private InvNodeShelfService invNodeShelfService;
	private TransmissionLinkService transmissionLinkService;
	private OspPathwayService ospPathwayService;
	private ElementCustomizedAttributeService elementCustomizedAttributeService;
	protected ElementAdditionalInfoService elementAdditionalInfoService;
	private NodeInterfaceService nodeInterfaceService;

	protected Map<ElementType, Map<String, List<ElementAdditionalInfo>>> map = new HashMap<ElementType, Map<String, List<ElementAdditionalInfo>>>();
	protected Map<ElementType, Map<String, String>> objectIdMapping = new HashMap<ElementType, Map<String, String>>();
	protected Map<String, IElementWithAdditionalInfo> additionalInfoMap = new HashMap<String, IElementWithAdditionalInfo>();
	protected User appUser;
	protected boolean applyPermissionFilter;

	protected Map<PossibleNodeType, Map<String, ElementCustomizedAttribute>> elementCustomizedAttributeByElementTypeMap = new HashMap<PossibleNodeType, Map<String, ElementCustomizedAttribute>>();

	public ElementAdditionalInfoServerCsvHandler(Attribute[] attribute, String versionId,
			InvNodeShelfService invNodeShelfService, NodeCabinetService nodeCabinetService,
			LogicalInterfaceService logicalInterfaceService, TransmissionLinkService transmissionLinkService,
			OspPathwayService ospPathwayService, ElementCustomizedAttributeService elementCustomizedAttributeService,
			ElementAdditionalInfoService elementAdditionalInfoService, NodeInterfaceService nodeInterfaceService) {
		super(attribute, versionId);
		this.versionId = versionId;
//		this.applyPermissionFilter = applyPermissionFilter;
		this.nodeCabinetService = nodeCabinetService;
		this.invNodeShelfService = invNodeShelfService;
		this.logicalInterfaceService = logicalInterfaceService;
		this.transmissionLinkService = transmissionLinkService;
		this.ospPathwayService = ospPathwayService;
		this.elementCustomizedAttributeService = elementCustomizedAttributeService;
		this.elementAdditionalInfoService = elementAdditionalInfoService;
		this.nodeInterfaceService = nodeInterfaceService;
	}

	@Override
	public void startDocument() {
		super.startDocument();
		fillCustomizedAttributesMap();
		getCurrentUser();
	}

	private void fillCustomizedAttributesMap() {
		try {
			for (ElementCustomizedAttribute attribute : elementCustomizedAttributeService.findAnyMatching()) {
				for (PossibleNodeType type : UcmdbServiceProvider.getInstance().getAdditionalInfoAttributeTypeService()
						.getAttachedElements(attribute.getId())) {
					Map<String, ElementCustomizedAttribute> list = elementCustomizedAttributeByElementTypeMap.get(type);
					if (list == null) {
						list = new HashMap<String, ElementCustomizedAttribute>();
						elementCustomizedAttributeByElementTypeMap.put(type, list);
					}

					list.put(attribute.getName().toLowerCase(), attribute);
				}
			}
		} finally {
		}

	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String objectId = valueTab[0];
				String objectType = valueTab[1];
				String attribute = valueTab[2];
				String value = valueTab[3];
				String category = valueTab[4];
				String note = valueTab[5];

				ElementType elementType = null;
//				try {
				elementType = ElementType.valueOf(objectType.trim());
				if (elementType == ElementType.CopperDistributionFrame)
					elementType = ElementType.MDF;
				else if (elementType == ElementType.FiberDistributionFrame)
					elementType = ElementType.Odf;
//				} catch (UcmdbException e) {
//					addError("ucmdb.exception.type.not.found", e.getCat(), _lineNumber, objectType,
//							String.valueOf(_lineNumber));
//				}

				if (elementType == null)
					return;

				if (attribute.length() == 0) {
					addError("ucmdb.exception.required.attribute" + _lineNumber, Category.UNDEFINED_TYPE,
							String.valueOf(_lineNumber));
					return;
				}

				if (value.length() == 0) {
					addError("ucmdb.exception.required.value" + _lineNumber, Category.UNDEFINED_TYPE,
							String.valueOf(_lineNumber));
					return;
				}
				if (applyPermissionFilter && attribute != null
						&& SecurityUtils.isRestrictedToEdit(attribute, appUser)) {
					addError("ucmdb.exception.require.permission", Category.UNDEFINED_TYPE, _lineNumber, attribute,
							String.valueOf(_lineNumber));
					return;
				}

				Map<String, List<ElementAdditionalInfo>> map2 = map.get(elementType);

				if (map2 == null) {
					map2 = new HashMap<String, List<ElementAdditionalInfo>>();
					map.put(elementType, map2);
				}

				ElementAdditionalInfo additionalInfo;
				try {
					additionalInfo = createElementAdditionalInfoAndValidate(attribute, elementType, value);

					additionalInfo.setAttribute(attribute.trim());
					additionalInfo.setValue(value);
					additionalInfo.setCategory(category);
					additionalInfo.setNote(note);
					additionalInfo.setElementType(elementType);
					additionalInfo.setVersionId(versionId);

					List<ElementAdditionalInfo> list = map2.get(objectId);
					if (list == null) {
						list = new ArrayList<ElementAdditionalInfo>();
						map2.put(objectId, list);
					}

					list.add(additionalInfo);
				} catch (Exception e) {
					e.printStackTrace();
				}
			} finally {
			}
		}
	}

	/**
	 * 
	 * @param attribute
	 * @param elementType
	 * @param value
	 * @return ElementAdditionalInfo if no ElementCustomizedAttribute is related to
	 *         current attribute and {@link ElementAdditionalInfoFixed} if finding
	 *         an ElementCustomizedAttribute related to current attribute
	 */
	protected ElementAdditionalInfo createElementAdditionalInfoAndValidate(String attribute, ElementType elementType,
			String value) throws Exception {
		try {
			// if attribute has a matching ElementCustomizedAttribute we should create
			// ElementAdditionalInfoFixed
			ElementCustomizedAttribute elementCustomizedAttribute = findElementCustomizedAttributeByAttribute(attribute,
					elementCustomizedAttributeByElementTypeMap.get(elementType.toPossibleNodeType()));

			if (elementCustomizedAttribute != null) {
				ElementAdditionalInfoFixed fixed = new ElementAdditionalInfoFixed();
				fixed.setFixedRef(elementCustomizedAttribute.getId());
				validateValue(value, elementCustomizedAttribute, new HashMap<String, byte[]>());
				return fixed;
			}

			return new ElementAdditionalInfo();
		} finally {
		}
	}

	/**
	 * return null not need to exception because we check if attribute is
	 * ElementCustomizedAttribute or not
	 * 
	 * @param attribute
	 * @param customizedAttributes
	 * @return
	 */
	private ElementCustomizedAttribute findElementCustomizedAttributeByAttribute(String attribute,
			Map<String, ElementCustomizedAttribute> customizedAttributes) {

		if (customizedAttributes != null && attribute != null)
			return customizedAttributes.get(attribute.toLowerCase());
		return null;
	}

	@Override
	public void endDocument() {
	    try {
	        prepareMapping();

	        InvNetworkElement nodeByExternalCode = UcmdbServiceProvider.getInstance()
	                .getInvNetworkElementService()
	                .findAnyMatching(
	                        QInvNetworkElement.invNetworkElement.objectId.eq(valueTab[0].toString())
	                                .and(QInvNetworkElement.invNetworkElement.nodeType.stringValue().eq(valueTab[1]))
	                                .and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))
	                )
	                .stream()
	                .findFirst()
	                .orElse(null);

	        Map<String, TransmissionLink> linkByExternalCode = getTrlinksByExternalCode();
	        Map<String, OspPathway> ospPathwaysByExternalCode = getOspPathwayByObjectId();
	        Map<String, CopperCable> copperCablesByExternalCode = getCopperCableByExternalCode();
	        Map<String, CoaxCable> coaxCableByExternalCode = getCoaxCableByExternalCode();
	        Map<String, FoCable> foCableByExternalCode = getFoCableByExternalCode();
	        Map<String, NpsZone> zonesByObjectId = versionService.getZones().stream()
	                .filter(o -> o.getObjectId() != null)
	                .collect(Collectors.toMap(NpsZone::getObjectId, Function.identity(), (o1, o2) -> o2));

	        for (Entry<ElementType, Map<String, List<ElementAdditionalInfo>>> e1 : map.entrySet()) {
	            ElementType elementType = e1.getKey();
	            Map<String, List<ElementAdditionalInfo>> m2 = e1.getValue();

	            for (Entry<String, List<ElementAdditionalInfo>> infos : m2.entrySet()) {
	                String nptId = null;

	                if (elementType == ElementType.TrLink) {
	                    if (linkByExternalCode.containsKey(infos.getKey()))
	                        nptId = linkByExternalCode.get(infos.getKey()).getID_NPT();
	                    else
	                        nptId = objectIdMapping.get(elementType).get(infos.getKey());
	                } else if (elementType == ElementType.OSP_PATHWAY) {
	                    if (ospPathwaysByExternalCode.containsKey(infos.getKey()))
	                        nptId = ospPathwaysByExternalCode.get(infos.getKey()).getId();
	                    else
	                        nptId = objectIdMapping.get(elementType).get(infos.getKey());
	                } else if (elementType == ElementType.CopperCable) {
	                    if (copperCablesByExternalCode.containsKey(infos.getKey()))
	                        nptId = copperCablesByExternalCode.get(infos.getKey()).getId();
	                    else
	                        nptId = objectIdMapping.get(elementType).get(infos.getKey());
	                } else if (elementType == ElementType.COAX_CABLE) {
	                    if (coaxCableByExternalCode.containsKey(infos.getKey()))
	                        nptId = coaxCableByExternalCode.get(infos.getKey()).getId();
	                    else
	                        nptId = objectIdMapping.get(elementType).get(infos.getKey());
	                } else if (elementType == ElementType.FoCable) {
	                    if (foCableByExternalCode.containsKey(infos.getKey()))
	                        nptId = foCableByExternalCode.get(infos.getKey()).getId();
	                    else
	                        nptId = objectIdMapping.get(elementType).get(infos.getKey());
	                } else if (elementType == ElementType.ZONE) {
	                    if (zonesByObjectId.containsKey(infos.getKey()))
	                        nptId = zonesByObjectId.get(infos.getKey()).getID_NPT();
	                    else
	                        nptId = objectIdMapping.get(elementType).get(infos.getKey());
	                } else {
	                    nptId = objectIdMapping.get(elementType).get(infos.getKey());

	                    if (nptId == null && nodeByExternalCode != null
	                            && nodeByExternalCode.getId().equals(infos.getKey())) {
	                        nptId = nodeByExternalCode.getId();
	                    }
	                }

	                if (nptId == null) {
	                    addError("ucmdb.exception.object.withId.not.found", Category.UNDEFINED_TYPE, infos.getKey());
	                } else {
	                    try {
	                        String elementRef = versionService.getElementReference(versionId, nptId, elementType);
	                        Map<String, ElementAdditionalInfo> newElementAdditionlInfo = new HashMap<>();

	                        if (additionalInfoMap.get(nptId) != null) {
	                            for (ElementAdditionalInfo currentElementAdditionalInfo : UcmdbServiceProvider
	                                    .getInstance()
	                                    .getElementAdditionalInfoService()
	                                    .getAdditionalInfos(additionalInfoMap.get(nptId))) {
	                                String key = currentElementAdditionalInfo.getAttribute().trim().toLowerCase();
	                                newElementAdditionlInfo.put(key, currentElementAdditionalInfo);
	                            }
	                        }

	                        Map<String, String> duplicatedAttributes = new HashMap<>();

	                        for (ElementAdditionalInfo newElementInfo : infos.getValue()) {
	                            String key = newElementInfo.getAttribute().trim().toLowerCase();
	                            if (newElementAdditionlInfo.get(key) != null) {
	                                if (duplicatedAttributes.containsKey(key)) {
	                                    addError(
	                                            UcmdbI18nManager.getTextParam(
	                                                    "exception.elementAdditionalInfo.duplicate.value",
	                                                    newElementInfo.getAttribute(),
	                                                    newElementInfo.getCategory(),
	                                                    newElementInfo.getValue(),
	                                                    newElementInfo.getElementType(),
	                                                    infos.getKey(),
	                                                    duplicatedAttributes.get(key)
	                                            ),
	                                            Category.DUPLICATE_VALUES
	                                    );
	                                    continue;
	                                }

	                                ElementAdditionalInfo oldElementInfo = newElementAdditionlInfo.get(key);
	                                oldElementInfo.setAttribute(newElementInfo.getAttribute().trim());
	                                oldElementInfo.setValue(newElementInfo.getValue());
	                                oldElementInfo.setCategory(newElementInfo.getCategory());
	                                oldElementInfo.setNote(newElementInfo.getNote());

	                                if (isAssetIdAvailable(
	                                        oldElementInfo.getElementId(),
	                                        elementRef,
	                                        oldElementInfo.getAttribute(),
	                                        oldElementInfo.getValue(),
	                                        oldElementInfo.getElementType(),
	                                        infos.getKey(),
	                                        getParentName(oldElementInfo.getElementType(), infos.getKey()),
	                                        versionId)) {
	                                    newElementAdditionlInfo.put(key, oldElementInfo);
	                                    duplicatedAttributes.put(key, oldElementInfo.getValue());
	                                }
	                            } else if (isAssetIdAvailable(
	                                    newElementInfo.getElementId(),
	                                    elementRef,
	                                    newElementInfo.getAttribute(),
	                                    newElementInfo.getValue(),
	                                    newElementInfo.getElementType(),
	                                    infos.getKey(),
	                                    getParentName(newElementInfo.getElementType(), infos.getKey()),
	                                    versionId)) {
	                                newElementAdditionlInfo.put(key, newElementInfo);
	                            }
	                        }

	                        Collection<ElementCustomizedAttribute> elementCustomizedAttributesByType = null;
	                        if (elementType != null && elementCustomizedAttributeByElementTypeMap
	                                .containsKey(elementType.toPossibleNodeType())) {
	                            elementCustomizedAttributesByType = elementCustomizedAttributeByElementTypeMap
	                                    .get(elementType.toPossibleNodeType())
	                                    .values();
	                        }

	                        for (ElementAdditionalInfo eAI : newElementAdditionlInfo.values()) {
	                            if (!(eAI instanceof ElementAdditionalInfoFixed)) {
	                                if (eAI.getElementId() == null) {
	                                    eAI.setElementId(nodeByExternalCode.getId());
	                                }
	                                elementAdditionalInfoService.saveElementAdditionalInfo(
	                                        eAI.toInvElementAdditionalInfo());
	                            }
	                        }

	                    } catch (UcmdbException e) {
	                        addError(e.getMessage(), e.getCat());
	                    }
	                }
	            }
	        }

	        if (!getErrorList().isEmpty()) {
	            ucmdbErrorImportLineService.saveAll(getErrorList());
	        }

	    } catch (Exception e) {
	        log.error("Error in endDocument", e);
	        addError("ucmdb.exception.logical-configuration.importerror",
	                Category.UNKNOWN_CATEGORY, e.getMessage());
	        ucmdbErrorImportLineService.saveAll(getErrorList());
	    }
	}


	protected String getParentName(ElementType elementType, String objectId) {
		try {
			if (elementType == null || objectId == null)
				return "";
			String idNpt = objectIdMapping.get(elementType).get(objectId);
			if (idNpt == null)
				return "";
			Object element = additionalInfoMap.get(idNpt);
			if (element == null)
				return "";
			if (element instanceof TelecomNodeBean<?>)
				return " on Site (" + ((TelecomNodeBean<?>) element).getSite() + ") ";
			if (element instanceof PassiveNode)
				return " Site (" + ((PassiveNode) element).getSite() + " ) ";
			if (element instanceof NodeCabinet) {
				NodeCabinet ent = (NodeCabinet) element;
				if (ent.getNodeId() == null)
					return "";
				InvNode telComNode = versionService.getTelecomNode(versionId,
						PossibleNodeType.valueOfType(ent.getNodeType()), ent.getNodeId());
				if (telComNode == null)
					return "";
				return " on Node " + telComNode.getName();
			}
			if (element instanceof NodeShelf) {
				NodeShelf ent = (NodeShelf) element;
				if (ent.getCabinet() == null || ent.getCabinet() == null)
					return null;
				TelecomNodeBean<?> telComNode = versionService.getTelecomNode(versionId, ent.getCabinet());
				if (telComNode == null)
					return "";
				return " on Node " + telComNode.getNptName();
			}

			if (element instanceof NodeBoard) {
				NodeBoard ent = (NodeBoard) element;
				NodeBoard boradBean = versionService.getNodeBoard(versionId, ent.getId());
				if (boradBean == null)
					return "";
				return " on Node " + boradBean.getNode().getNptName();
			}
			if (element instanceof NodeInterface) {
				NodeInterface ent = (NodeInterface) element;
				if (ent.getNodeBoardId() == null)
					return "";
				NodeBoard nodeBorad = versionService.getNodeBoard(versionId, ent.getNodeBoardId());
				if (nodeBorad != null) {
					TelecomNodeBean<?> telComNode = nodeBorad.getNode();
					return " on Node " + telComNode.getNptName();
				}
			}
			if (element instanceof LogicalInterface) {
				TelecomNodeBean<?> telComNode = versionService.getTelecomNode(versionId,
						((LogicalInterface) element).getNodeId());
				return " on Node " + telComNode.getNptName();

			}
			return "";
		} finally {
		}
	}

	@FunctionalInterface
	private interface TripleConsumer<A, B, C> {

		public void consume(A a, B b, C c);
	}

	protected void prepareMapping() {
		log.info("START ElementAdditionalInfoServerCsvHandler.prepareMapping()");
		try {
			for (Entry<ElementType, Map<String, List<ElementAdditionalInfo>>> e : map.entrySet()) {
				ElementType elementType = e.getKey();
				Map<String, String> mapping = new HashMap<String, String>();

				TripleConsumer<IElementWithAdditionalInfo, String, String> addMapping = (o, id, name) -> {

					if (e.getValue().containsKey(name)) {
						mapping.put(name, id);
						additionalInfoMap.put(id, o);
					}
				};

				switch (elementType) {
				case Site: {
					versionService.getSites(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case TrLink: {
					transmissionLinkService.findAnyMatching()
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					transmissionLinkService.findAnyMatching()
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case ADM: {
					versionService.getAdms(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}

				case BTS: {
					versionService.getBtss(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case BSC: {
					versionService.getBscs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case NodeB: {
					versionService.getNodeBs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case eNodeB: {
					versionService.getENodeBs(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MSC: {
					versionService.getMscs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}

				case RNC: {
					versionService.getRncs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case SGSN: {
					versionService.getSgsns(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case GGSN: {
					versionService.getGgsns(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}

				case IDU: {
					versionService.getIdus(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case HSS: {
					versionService.getHsss(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case SmartExtension: {
					versionService.getSmartExtensions(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Router: {
					versionService.getRouters(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case EthernetSwitch: {
					versionService.getEthernetSwitches(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case AtmSwitch: {
					versionService.getAtmSwitches(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Cloud: {
					versionService.getClouds(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Circuit_Traffic: {
					versionService.getCircuitTraffics(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Circuit: {
					versionService.getNodeCircuitMainTraffics(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getGroupName()));
					break;
				}
				case CoreElement: {
					versionService.getCoreElements(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MGW: {
					versionService.getMgws(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MSS: {
					versionService.getMsss(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case WDM: {
					versionService.getWdms(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case RadioAntenna: {
					versionService.getRadioAntennas(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case AntennaArm: {
					versionService.getAntennaArms(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case AntennaSupport: {
					versionService.getAntennaSupports(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Battery: {
					versionService.getBatteries(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Generator: {
					versionService.getGenerators(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Combiner: {
					versionService.getCombiners(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case CopperCable: {
					versionService.getCopperCables(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getName()));
					break;
				}

				case COAX_CABLE: {
					versionService.getCoaxCables(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getName()));
					break;
				}
				case Dxx: {
					versionService.getDxxs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Feeder: {
					versionService.getFeeders(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case FoCable: {
					versionService.getFoCables(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getName()));
					break;
				}
				case GsmDfd: {
					versionService.getDfds(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case HLR: {
					versionService.getHlrs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Ipclk: {
					versionService.getIpclks(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Jumper: {
					versionService.getJumpers(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MASK: {
					versionService.getMasks(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MDF: {
					versionService.getMdfs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MDU: {
					versionService.getMdus(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MFS: {
					versionService.getMfss(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MME: {
					versionService.getMmes(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case MultiTechnologyAccess: {
					versionService.getMultiTechnologyAccesses(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case ONT: {
					versionService.getOnts(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}

				case XDSL_BOX: {
					versionService.getXdslBoxs(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}

				case XDSL_SPLITTER: {
					versionService.getXdslSplitters(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Odf: {
					versionService.getOdfs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Optical_Splitter:
				case OpticalSplitter: {
					versionService.getOpticalSplitters(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case PassiveElement: {
					versionService.getPassiveElements(versionId)
							.forEach(o -> addMapping.consume(o, o.getID_NPT(), o.getName()));
					break;
				}
				case Repeater: {
					versionService.getRepeaters(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case SGW: {
					versionService.getSgws(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case SRAN_Controllor: {
					versionService.getSRanControllers(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case SRanBS: {
					versionService.getRanBsNodes(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case SpliceModule: {
					versionService.getSpliceModules(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Splitter: {
					versionService.getSplitters(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case TMA: {
					versionService.getTmas(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case TMB: {
					versionService.getTmbs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case TRX: {
					versionService.getTrxs(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Trau: {
					versionService.getTraus(versionId).forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Transceiver: {
					versionService.getNodeInterfaces(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getTrLinkId()));
					break;
				}
				case MiscTraffic: {
					versionService.getMiscTraffics(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Board: {
					versionService.getNodeBoards(versionId).forEach(
							o -> addMapping.consume((IElementWithAdditionalInfo) o, o.getId(), o.getDescription()));
					break;
				}
				case NodeInterface: {
					List<InvNode> networkElements = versionService.getAllNetworkElement(versionId).values().stream()
							.collect(Collectors.toList());
					List<NodeInterfaceBean> interfaces = new ArrayList<NodeInterfaceBean>();

					networkElements.stream().forEach(node -> {
						interfaces.addAll(nodeInterfaceService
								.getAllInterfacesMap(node.getId(), node.getNodeType(), versionId).values());
					});

					for (NodeInterfaceBean o : interfaces) {
						String objectId = o.getElementAdditionalInfoKey();
						if (e.getValue().containsKey(objectId)) {
							try {
								InvNode invNode = versionService.findByVersionIdAndNodeId(versionId, o.getId());
								persistPort(invNode, versionId);
//								o = nodeInterfaceService.getNodeInterfaceByKey(o.getNode(), o.getKey());
								addMapping.consume((IElementWithAdditionalInfo) o, o.getId(), objectId);
							} catch (Exception e1) {
								log.error("Could not persist @ " + o.getName(), e1);
							}

						}
					}
					break;
				}
				case LogicalInterface: {
					for (LogicalInterface o : logicalInterfaceService
							.findAnyMatching(QLogicalInterface.logicalInterface.versionId.eq(versionId))) {
						TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, o.getNodeId());
						if (node != null) {
							String objectId = o.getElementAditionalInfoKey(node);
							addMapping.consume(o, o.getId(), objectId);
						}
					}
					break;
				}
				case Cabinet: {
					for (NodeCabinet o : nodeCabinetService
							.findAnyMatching(QNodeCabinet.nodeCabinet.versionId.eq(versionId))) {
						if (o.getNodeId() != null) {
							TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, o.getNodeId());
							String objectId = o.getElementAdditionalInfoKey(node);
							addMapping.consume(o, o.getId(), objectId);
						}
					}
					break;
				}
				case Shelf: {
					for (InvNodeShelf o : invNodeShelfService
							.findAnyMatching(QInvNodeShelf.invNodeShelf.versionId.eq(versionId)))
//						if (o.getCabinet() != null && o.getCabinet().getNodeId() != null) {
						if (o != null && o.getId() != null) {
//							TelecomNodeBean<?> node = versionService.getTelecomNode(versionId, o.getId());
							String objectId = o.getElementAdditionalInfoKey();
							addMapping.consume((IElementWithAdditionalInfo) o, o.getId(), objectId);
						}

					break;
				}
				case GSMCell: {
					versionService.getGsmCells().forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case UMTSCell: {
					versionService.getThreegCells().forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case LTECell: {
					versionService.getLteCells().forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				case Tunnel: {
					versionService.getLogicalCircuits(versionId)
							.forEach(o -> addMapping.consume(o, o.getId(), o.getIdentifier()));
					break;
				}
				case ZONE: {
					versionService.getZones().forEach(o -> addMapping.consume(o, o.getId(), o.getObjectId()));
					break;
				}
				default:
					break;
				}

				objectIdMapping.put(elementType, mapping);
			}
		} finally {
			log.info("END ElementAdditionalInfoServerCsvHandler.prepareMapping()");
		}
	}

	protected Map<String, TransmissionLink> getTrlinksByExternalCode() {
		Map<String, TransmissionLink> map = new HashMap<>();

		for (TransmissionLink link : transmissionLinkService.findAnyMatching()) {
			if (link.getExternalCode() != null) {
				additionalInfoMap.put(link.getID_NPT(), link);
				map.put(link.getExternalCode(), link);
			}
		}
		return map;
	}

	protected Map<String, OspPathway> getOspPathwayByObjectId() {
		Map<String, OspPathway> map = new HashMap<>();
		for (OspPathway pathway : ospPathwayService.findAnyMatching(QOspPathway.ospPathway.versionId.eq(versionId))) {
			additionalInfoMap.put(pathway.getName(), pathway);
			map.put(pathway.getName(), pathway);
		}
		return map;
	}

	protected Map<String, CopperCable> getCopperCableByExternalCode() {
		Map<String, CopperCable> map = new HashMap<>();
		for (CopperCable cable : versionService.getCopperCables(versionId)) {
			additionalInfoMap.put(cable.getName(), cable);
			map.put(cable.getName(), cable);
		}
		return map;
	}

	protected Map<String, FoCable> getFoCableByExternalCode() {
		Map<String, FoCable> map = new HashMap<>();
		for (FoCable cable : versionService.getFoCables(versionId)) {
			additionalInfoMap.put(cable.getName(), cable);
			map.put(cable.getName(), cable);
		}
		return map;
	}

	protected Map<String, CoaxCable> getCoaxCableByExternalCode() {
		Map<String, CoaxCable> map = new HashMap<>();
		for (CoaxCable cable : versionService.getCoaxCables(versionId)) {
			additionalInfoMap.put(cable.getName(), cable);
			map.put(cable.getName(), cable);
		}
		return map;
	}

	private void getCurrentUser() {
		if (applyPermissionFilter) {
			try {
				appUser = SecurityUtils.getUser(SecurityContextHolder.getContext());
			} catch (Exception e) {
				log.error("Error While Loading appUser from SecurityContextHolder " + e.getMessage());
			}
		}
	}

	public static void validateValue(String value, ElementCustomizedAttribute attribute,
			Map<String, byte[]> documentsMap) throws Exception {
		validateValue(value, "", attribute, documentsMap);
	}

	public static void validateValue(String value, String currentElementObjectId, ElementCustomizedAttribute attribute,
			Map<String, byte[]> documentsMap) throws Exception {
		try {

			if (value == null)
				return;
			if (value.length() > 1000) {
				throw new Exception(UcmdbI18nManager.getTextParam("exception.additionalInfo.less255.characters",
						attribute.getName(), value));

			}

			ElementCustomizedAttributeType attributeType = attribute.getType();

			try {

				if (attributeType == ElementCustomizedAttributeType.Integer) {
					Integer num = Integer.parseInt(value);
					ElementCustomizableAttributeUtils.checkIntegerMinMax(attribute, num);
					return;
				}

				if (attributeType == ElementCustomizedAttributeType.Real) {
					Float num = Float.parseFloat(value);
					ElementCustomizableAttributeUtils.checkFloatMinMax(attribute, num);
					return;
				}

				if (attributeType == ElementCustomizedAttributeType.Boolean) {
					Boolean.parseBoolean(value);
					return;
				}

				if (attributeType == ElementCustomizedAttributeType.Date) {
					/**
					 * Sometimes value can 12-05-15 this format is unacceptable in NEp So we need to
					 * check that dates respect the "dd-MM-yyyy" format
					 */
					BeanValidation.checkDateFormat(value);
					return;
				}

			} catch (Exception exception) {
				if (exception instanceof UcmdbException)
					throw new Exception(exception.getMessage());

				else if (exception instanceof NumberFormatException) {
					switch (attributeType)

					{
					case Integer:
						throw new Exception(UcmdbI18nManager.getTextParam("exception.error.line.integerValue", value,
								attribute.getName()));
					case Real:
						throw new Exception(UcmdbI18nManager.getTextParam("exception.error.line.floatValue", value,
								attribute.getName()));
					default:
						break;
					}
				} else if (exception instanceof ParseException) {
					switch (attributeType)

					{
					case Date:
						throw new Exception("The attribute " + attribute.getName() + " value \"" + value
								+ "\" should be Date with format \"DD-MM-YYYY\" . e.g : 12-06-2014");
					default:
						break;
					}
				} else {
					switch (attributeType)

					{
					case Boolean:
						throw new Exception("The attribute " + attribute.getName() + " value \"" + value
								+ "\" should be Boolean . e.g : True or False");
					default:
						break;
					}
				}
			}

			if (attributeType == ElementCustomizedAttributeType.String) {
				List<String> items = ElementCustomizableAttributeUtils
						.getComboListValues(CustomizedProperyElement.STRING_COMBO, attribute);
				if (!items.isEmpty() && !items.contains(value))
					throw new IllegalArgumentException("The attribute " + attribute.getName() + " value \"" + value
							+ "\" should belong to combo box belonged to \" " + attribute
							+ " \" already created in the customized configuration panel template");
			}
		} finally {
		}
	}

	public boolean isAssetIdAvailable(String elementId, String elementRef, String attribute, String value,
			ElementType elementType, String objectId, String parentName, String versionId) {
		try {
			if (ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)
					|| ElementAdditionalInfoFixed.RFID_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)
					|| ElementAdditionalInfoFixed.TAG_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {
				try {

//					if (attribute != null && value != null && elementType != null && objectId != null
//							&& parentName != null && versionId != null && elementId != null) {
//						checkInitVersionCach(versionId);
//						StringBuffer messageBuffer = new StringBuffer();
//					}
				} catch (Exception e) {
					log.error(">>> Error while checking Asset ID availability for " + elementType + " , attribute :"
							+ attribute + " , value :" + value);
				}
			}
		} finally {
		}
		return true;
	}

	public void persistPort(InvNode ne, String versionId) {
//nodeInterfaceService
		if (ne != null && ne.getId() != null) {
			NodeInterfaceBean ni = versionService.getNodeInterfaceBean(versionId, ne.getId());
//				getPhyInfoService().getNodeInterfaceByKey(ne, portKey);
			if (ni != null) {
				if (ni.getId() == null)
					ni.setId(UUID.randomUUID().toString().replaceAll("-", "").toUpperCase());

				ni.getBoardBean().getBoardView().getNodeInterfaces().remove(ni.getNptView());
				ni.getBoardBean().getBoardView().getNodeInterfaces().add(ni.getNptView());
			}
//			getPhyInfoService().quickRemoveInterface(ne,ni);
//			getPhyInfoService().quickAddInterface(ne,ni);
//			
//			VersionUpdateManager.getInstance().addNodeInterfaceBean(versionId, ni);
//			
//			getAddPersister().addNodeInterface(ni.getNodeInterface());
		}
	}
}