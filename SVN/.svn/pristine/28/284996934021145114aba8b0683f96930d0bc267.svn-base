package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import javax.transaction.Transactional;

import org.apache.commons.lang3.SerializationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.InternalLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalDocument;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.QElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Tranceiver;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.repository.network.ElementAdditionalInfoFixedRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ElementAdditionalInfoFixedService
		extends FollowedEntityService<ElementAdditionalInfoFixed, String, ElementAdditionalInfoFixedRepository> {
 
	@Autowired
	private ElementCustomizedAttributeService elementCustomizedAttributeService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private ElementAdditionalDocumentService elementAdditionalDocumentService;

	public ElementAdditionalInfoFixedService(ElementAdditionalInfoFixedRepository catalogItemRepo,
			ElementCustomizedAttributeService elementCustomizedAttributeService,
			ElementAdditionalInfoService elementAdditionalInfoService,
			ElementAdditionalDocumentService elementAdditionalDocumentService) {
		super.getRepository();
 		this.elementCustomizedAttributeService = elementCustomizedAttributeService;
		this.elementAdditionalInfoService = elementAdditionalInfoService;
		this.elementAdditionalDocumentService = elementAdditionalDocumentService;
	}

	public ElementAdditionalInfo findById(String id) {
		return super.getRepository().findById(id).orElse(null);

	}

	public Collection<ElementAdditionalInfoFixed> findByElementId(String elementId) {
		return super.getRepository().findByElementId(elementId);
	}

 	@Transactional
	public ElementAdditionalInfoFixed saveElementAdditionalInfoFixed(InvAdditionalInformation entity) {
		try {
			IElementWithAdditionalInfo element = versionService.findIElementWithAdditionalInfo(entity.toElementType(),
					entity.getElementId());
			if(element==null)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.node.notFound"));
		    validateAttribute(entity.getAdditionalInfoId(), entity.getAttribute(), entity.getElementId());
			ElementAdditionalInfo existingAddInfo = null ;
		    existingAddInfo=findByElementIdAndAttributeAndVersionId(entity.getElementId(),entity.getAttribute(),entity.getVersionId());
		    
		   
		    if(existingAddInfo==null) {
		    	existingAddInfo=new ElementAdditionalInfoFixed();
		    	existingAddInfo.setId(getIdStatic());
		    	entity.setAdditionalInfoId(existingAddInfo.getId());
			}
			 
			 try {

 					ElementCustomizedAttribute fixedRef = elementCustomizedAttributeService.getElementCustomizedAttributeByName(entity.getAttribute());
 					
				 
					ElementAdditionalInfoFixed existingAdditionalInfoFixed = null;
					if (existingAddInfo != null) {
						if (existingAddInfo instanceof ElementAdditionalInfoFixed)
							existingAdditionalInfoFixed = (ElementAdditionalInfoFixed) existingAddInfo;

						else {
							elementAdditionalInfoService.delete(existingAddInfo);
  						}
					}

					 
					existingAdditionalInfoFixed.setElementId(entity.getElementId());
					existingAdditionalInfoFixed.setVersionId(entity.getVersionId());
					//existingAdditionalInfoFixed.setFixedRef(fixedRef.toString());
					existingAdditionalInfoFixed.setFixedRef(fixedRef.getId());
					existingAdditionalInfoFixed.setAttribute(fixedRef.getName());
					existingAdditionalInfoFixed.setValue(entity.getValue());
					existingAdditionalInfoFixed.setNote(entity.getNote());
					existingAdditionalInfoFixed.setCategory(entity.getCategory());
					existingAdditionalInfoFixed.setElementType(entity.toElementType());

					ElementAdditionalDocument doc = null;

					if (fixedRef.getType() == ElementCustomizedAttributeType.Document) {
						if (entity.getDocument() != null && entity.getDocument().length > 0) {
							if (existingAdditionalInfoFixed != null)
								doc = elementAdditionalDocumentService.loadById(existingAdditionalInfoFixed.getDocument());

							if (doc == null) {
								doc = new ElementAdditionalDocument();
								doc.setId(getIdStatic());
							}

							doc.setDocumentData(entity.getDocument());

							doc.setVersionId(entity.getVersionId());

							elementAdditionalDocumentService.save(doc);
						} else {
							if (existingAdditionalInfoFixed.getDocument() != null)
								elementAdditionalDocumentService.deleteById(existingAdditionalInfoFixed.getDocument());
							existingAdditionalInfoFixed.setDocument(null);
 						}
					}

					updateElementCustomInfo(existingAdditionalInfoFixed, entity.getVersionId());
                    save(existingAdditionalInfoFixed);
 
				} finally {
 				}
 
 

		} catch (SerializationException se) {
			getLogger().error("SError : ", se);
			String error = UcmdbI18nManager.getTextParam("exception.serialization.error");
			throw new RuntimeException(error + ": " + se.getMessage(), se);

		} catch (Exception e) {
			getLogger().error("Error : ", e);
			String error = UcmdbI18nManager.getTextParam("exception.wrong.behavior");
			throw new RuntimeException(error + ": " + e.getMessage(), e);
		}
		return loadById(entity.getAdditionalInfoId());
	}

	private ElementAdditionalInfo findByElementIdAndAttributeAndVersionId(String elementId, String attribute,
			String versionId) {
 		return findAnyMatching(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.attribute.eq(attribute).and(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.elementId.eq(elementId).and(QElementAdditionalInfoFixed.elementAdditionalInfoFixed.versionId.eq(versionId)))).stream().findFirst().orElse(null);
	}

	public void validateAttribute(String id, String attribute, String elementId) throws UcmdbException {
		if (attribute == null || attribute.length() < 1 || "".equals(attribute.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.validator"));

		if (attribute.length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.max.length"));

		if (nameExist(id, attribute.replaceAll("^ +| +$|( )+", "$1"), elementId))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.exist"));
	}

	public boolean nameExist(String id, String name, String elementId) {
		Optional<ElementAdditionalInfoFixed> e = getRepository().findByAttributeIgnoreCaseAndElementId(name, elementId);
		if (e.isPresent())
			return !e.get().getId().equals(id);
		return false;
	}

 	public Iterable<ElementAdditionalInfo> getAdditionalInfos(IElementWithAdditionalInfo element) {
		if (element == null)
			return new ArrayList<>();
		return elementAdditionalInfoService.findByElementId(element.getElementId());
	}

	@Override
	@Transactional
	public void delete(ElementAdditionalInfoFixed elementAdditionalInfoFixed) {
		super.delete(elementAdditionalInfoFixed);
	}
	
	public void updateElementCustomInfo(ElementAdditionalInfoFixed infoFixed, String versionId) {
		if (infoFixed != null && infoFixed.getElementType() != null && infoFixed.getAttribute() != null
				&& infoFixed.getElementId() != null) {
			if (infoFixed.getAttribute().equalsIgnoreCase(ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME)) {
				switch (infoFixed.getElementType()) {
				case Board:
					NodeBoard boardBean = UcmdbServiceProvider.getInstance().getNodeBoardService()
							.loadById(infoFixed.getElementId());
					if (boardBean != null) {
						boardBean.setBoardSerialNumber(infoFixed.getValue());
						UcmdbServiceProvider.getInstance().getNodeBoardService().save(boardBean);
					}
					break;

				case Cabinet:
//						NodeCabinet cabinet = NepServices.getVersionService().getNodeCabinet(versionId, infoFixed.getElementId());
//						if(cabinet != null)
//						{
//							cabinet.setSerialNumber(infoFixed.getValue());
//							getAddPersister().addNodeCabinet(cabinet);
//						}
//						
//						break;

				case Shelf:
//						NodeShelf nodeShelf = NepServices.getVersionService().getNodeShelf(versionId, infoFixed.getElementId());
//						if(nodeShelf != null)
//						{
//							nodeShelf.setSerialNumber(infoFixed.getValue());
//							getAddPersister().addNodeShelf(nodeShelf);
//						}
//						break;

				case Transceiver:
//						NodeInterfaceBean nodeInterfaceBean = NepServices.getVersionService().getNodeInterfaceBean(versionId, infoFixed.getElementId());
//						if(nodeInterfaceBean != null)
//						{
//							nodeInterfaceBean.setSerial(infoFixed.getValue());
//							getAddPersister().addNodeInterface(nodeInterfaceBean.getNodeInterface());
//						}
//						break;

				default:
					break;
				}
			}
		}
	}
	
	public Collection<ElementAdditionalInfoFixed> findByFixedRefAndVersionId(String fixedRef, String versionId) {
		return super.getRepository().findByFixedRefAndVersionId(fixedRef, versionId);
	}

	public void saveElementAdditionalInfoFixed(List<ElementAdditionalInfoFixed> fixedAdditionalInfos) {
		fixedAdditionalInfos.forEach(fixed->{
			InvAdditionalInformation invFixed = convertToInvAdditionalInformation(fixed);
			saveElementAdditionalInfoFixed(invFixed);
		});
		
	}

	private InvAdditionalInformation convertToInvAdditionalInformation(ElementAdditionalInfoFixed elementAdditionalInfoFixed) {
		 if (elementAdditionalInfoFixed == null) {
		        return null;
		    }

		    InvAdditionalInformation inv = new InvAdditionalInformation();
		    inv.setId(elementAdditionalInfoFixed.getId());
		    inv.setAdditionalInfoId(elementAdditionalInfoFixed.getId());
		    inv.setAttribute(elementAdditionalInfoFixed.getAttribute());
		    inv.setCategory(elementAdditionalInfoFixed.getCategory());
		    inv.setElementId(elementAdditionalInfoFixed.getElementId());

		    if (elementAdditionalInfoFixed.getElementType() != null) {
		        inv.setElementType(elementAdditionalInfoFixed.getElementType().toString());
		    }

		    inv.setValue(elementAdditionalInfoFixed.getValue());
		    inv.setNote(elementAdditionalInfoFixed.getNote());
		    inv.setVersionId(elementAdditionalInfoFixed.getVersionId());
		    inv.setExternalCode(elementAdditionalInfoFixed.getExternalCode());
		    inv.setNetStatus(elementAdditionalInfoFixed.getNetStatus());
		    inv.setFixedRef(elementAdditionalInfoFixed.getFixedRef());
		    inv.setDocumentId(elementAdditionalInfoFixed.getDocument());

		    return inv;
	}
	public void saveFixedAddInfo(String elementId, String versionId, IElementWithAdditionalInfo element,
			Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName,
			Set<ElementAdditionalInfoFixed> fixedAddInfo,
			Map<String, ElementAdditionalInfo> existingElementAdditionalInfoByAttribute) {
		
		try {
			for(ElementAdditionalInfoFixed additionalInfoFixed: fixedAddInfo){
				
				ElementAdditionalInfo existingAddInfo = null;
				ElementCustomizedAttribute fixedRef = existingCustomizedAttributesByAttributeName.get(additionalInfoFixed.getAttribute().toLowerCase());
				if(existingElementAdditionalInfoByAttribute.containsKey(additionalInfoFixed.getAttribute().toLowerCase()))
					existingAddInfo = existingElementAdditionalInfoByAttribute.get(additionalInfoFixed.getAttribute().toLowerCase());
	
				ElementAdditionalInfoFixed existingAdditionalInfoFixed = null;
				if(existingAddInfo != null){
					if( existingAddInfo instanceof ElementAdditionalInfoFixed)
						existingAdditionalInfoFixed = (ElementAdditionalInfoFixed) existingAddInfo;
	
					else{
						elementAdditionalInfoService.delete(existingAddInfo);
						existingElementAdditionalInfoByAttribute.remove(additionalInfoFixed.getAttribute().toLowerCase());
					}
				}
				
				ElementAdditionalInfoFixed newInfo = null;
				
				if(existingAdditionalInfoFixed==null)
				{
					newInfo = additionalInfoFixed;
					newInfo.setId(getIdStatic());
				}
				else
					newInfo = existingAdditionalInfoFixed;
	
				newInfo.setElementId(elementId);
				newInfo.setVersionId(hasVersionId(element) ? versionId : null);
	
				newInfo.setFixedRef(fixedRef.getId());
				newInfo.setAttribute(fixedRef.getName());
				newInfo.setValue(additionalInfoFixed.getValue());
				newInfo.setNote(additionalInfoFixed.getNote());
				newInfo.setCategory(additionalInfoFixed.getCategory());
				newInfo.setElementType(additionalInfoFixed.getElementType());
	
				ElementAdditionalDocument doc = null;
				if(fixedRef.getType() == ElementCustomizedAttributeType.Document)
				{
					ElementAdditionalDocument elt = elementAdditionalDocumentService.loadById(  additionalInfoFixed.getDocument());
					if(additionalInfoFixed.getDocument() != null && elt.getDocumentData() != null && elt.getDocumentData().length > 0)
					{
						if(existingAdditionalInfoFixed!=null)
							doc = elementAdditionalDocumentService.loadById(  newInfo.getDocument());
						if(doc == null)
						{
							doc = elementAdditionalDocumentService.loadById(  additionalInfoFixed.getDocument());
							doc.setId(getIdStatic());
						}
						
						doc.setDocumentData(elementAdditionalDocumentService.loadById(  additionalInfoFixed.getDocument()).getDocumentData());
						doc.setVersionId(hasVersionId(element) ? versionId : null);
						doc=elementAdditionalDocumentService.save(doc);
					}
					else
					{
						/*if(newInfo.getDocument() != null)					
							doc=elementAdditionalDocumentService.save(newInfo.getDocument());
						*/
						newInfo.setValue(null);
					}
				}
				if(doc!=null)
				newInfo.setDocument(doc.getId());
	/*
				if(versionId!=null){
					if(getVersionRegistry().getCustomizedAttribConfigWithInfoMapSetRepository().get(versionId, fixedRef.getId()) == null)
						getVersionRegistry().getCustomizedAttribConfigWithInfoMapSetRepository().put(versionId, fixedRef.getId(),
								new CustomizedAttribConfigWithInfoMapSet(fixedRef.getId(), new HashSet<ElementAdditionalInfoFixed>()));
					getVersionRegistry().getCustomizedAttribConfigWithInfoMapSetRepository().get(versionId, fixedRef.getId()).add(newInfo);
	
				}
				*/
				updateElementCustomInfo(newInfo, versionId);
				save(newInfo);
				existingElementAdditionalInfoByAttribute.put(newInfo.getAttribute().toLowerCase(),newInfo);
	
			}
		}
		finally {
			
		}
	}
	private boolean hasVersionId(IElementWithAdditionalInfo element) {
		if(element != null && (element instanceof NpsZone || element instanceof INodeType || element instanceof CabinetType || element instanceof BoardType || element instanceof ShelfType
		/*	|| element instanceof NonLeasedLineLink || element instanceof HandHoleType|| element instanceof ManHoleType|| element instanceof PoleType|| element instanceof StreetCabinetType
				|| element instanceof CustomDemarcationType|| element instanceof CartRidgeType*/|| element instanceof Tranceiver/*|| element instanceof MdfType*/
				|| element instanceof SpliceModuleType|| element instanceof MaskType|| /*element instanceof LeasedLineCatalog||*/ element instanceof InternalLinkType))
			return false;
		return true;
	}
}