package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;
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
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.history.manager.ChangeLogPreparationManager;
import com.nettom.ace.history.model.HistoryReference;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.LightFnObject;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspConnection;
import com.nettom.ace.ucmdb.domain.model.mpi.QNepMpi;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.repository.network.ElementAdditionalInfoRepository;
import com.nettom.ace.ucmdb.domain.repository.view.InvAdditionalInformationRepository;
import com.nettom.ace.ucmdb.domain.service.HistoryReferenceService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.common.ElementAdditionalHelper;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ElementAdditionalInfoService
		extends UcmdbGenericEntityService<ElementAdditionalInfo, String, ElementAdditionalInfoRepository> {
 
	@Autowired
	private ElementAdditionalDocumentService elementAdditionalDocumentService;
	@Autowired
	private ChangeLogPreparationManager crLogPrepManager;
	@Autowired
	private HistoryReferenceService historyReferenceService;

	public ElementAdditionalInfoService(ElementAdditionalInfoRepository catalogItemRepo, 
			InvAdditionalInformationRepository additionalInformationRepository,
			ElementAdditionalDocumentService elementAdditionalDocumentService) {
		super.getRepository(); 
		this.elementAdditionalDocumentService = elementAdditionalDocumentService;
	}

	public ElementAdditionalInfo findById(String id) {
		return getRepository().findById(id).orElse(null);
	}

	public ElementAdditionalInfo findByFixedRef(String attribute) {
		return super.getRepository().findByAttribute(attribute).orElse(null);
	}

	public Collection<ElementAdditionalInfo> findByElementId(String elementId) {
		return getRepository().findByElementId(elementId);
	}
	@Transactional
	public ElementAdditionalInfo saveElementAdditionalInfo(InvAdditionalInformation entity) throws UcmdbException {
	 	IElementWithAdditionalInfo element = versionService.findIElementWithAdditionalInfo(entity.toElementType(),
				entity.getElementId());
		if(element==null)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.node.notFound"));
	    validateAttribute(entity.getId(), entity.getAttribute(), entity.getElementId());
		
 		ElementAdditionalInfo serverEAI = null;
	    
	    	serverEAI=findByElementIdAndAttributeAndVersionId(entity.getElementId(), entity.getAttribute(),entity.getVersionId());
	  
	    	if(serverEAI==null) {
			serverEAI=new ElementAdditionalInfo();
			serverEAI.setId(getIdStatic());
			entity.setAdditionalInfoId(serverEAI.getId());
		}
	    if(serverEAI instanceof ElementAdditionalInfoFixed )
	    {
			ElementAdditionalInfoFixed existingAdditionalInfoFixed = (ElementAdditionalInfoFixed) serverEAI;
            if(existingAdditionalInfoFixed.getDocument()!=null)
            	elementAdditionalDocumentService.deleteById(existingAdditionalInfoFixed.getDocument());
			delete(existingAdditionalInfoFixed);
			 
			
	    }
	    serverEAI.setValue(entity.getValue());
		serverEAI.setCategory(entity.getCategory());
		serverEAI.setAttribute(entity.getAttribute());
		serverEAI.setNote(entity.getNote());
		serverEAI.setVersionId(entity.getVersionId());
		serverEAI.setElementId(entity.getElementId());
		serverEAI.setElementType(entity.toElementType());
		serverEAI.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		save(serverEAI);
	
 	    
		return serverEAI;
	}
	 public Iterable<ElementAdditionalInfo> getAdditionalInfos(IElementWithAdditionalInfo element) {
		if (element == null)
			return new ArrayList<>();
		return findByElementId(element.getElementId());
	}

	 public Collection<ElementAdditionalInfo> getElementAdditionalInfo(String versionId, String id) {
		    return findAnyMatching(
		        QElementAdditionalInfo.elementAdditionalInfo.versionId.eq(versionId)
		        .and(QElementAdditionalInfo.elementAdditionalInfo.elementId.eq(id))
		    );
		}

	public void updateAdditionalValue(Collection<ElementAdditionalInfo> additionalInfos,
			String serialNumberAttributeName, String serialNumber, String id, ElementType cabinet, String versionId) {
		// TODO Auto-generated method stub

	}

	
	public boolean isAssetIdAvailable(String elementId, String elementRef, String attribute, String value,
			ElementType elementType, StringBuffer buffer, String objectId, String parentName, String versionId) {

		try {

			// We only deal with SERIAL / RFID / TAG
			if (ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)
					|| ElementAdditionalInfoFixed.RFID_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)
					|| ElementAdditionalInfoFixed.TAG_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {

				// Successful retrieval of versionIdNumber
				Long versionIdNumber = versionService.loadById(versionId).getIdNumber();

				// Successful retrieval of historical ID
				String historicalId = null;//crLogPrepManager.getHistoryId(elementId, versionIdNumber);

				if (historicalId == null) {
					return false;
				}

				try {

					if (attribute != null && value != null && elementType != null && buffer != null && objectId != null
							&& parentName != null && versionId != null && elementId != null) {

						StringBuffer messageBuffer = new StringBuffer();

						// ---------
						// SERIAL
						// ---------
						if (ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {

							if (!isValidSerial(historicalId, elementRef, elementType, attribute, value, versionId,
									messageBuffer, parentName)) {

								buffer.append(messageBuffer.toString()).append("\n");
								return false;
							}
						}

						// ---------
						// RFID
						// ---------
						if (ElementAdditionalInfoFixed.RFID_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {

							if (!isValidRfId(historicalId, elementRef, elementType, attribute, value, versionId,
									messageBuffer)) {

								buffer.append(messageBuffer.toString()).append("\n");
								return false;
							}
						}

						// ---------
						// TAG
						// ---------
						if (ElementAdditionalInfoFixed.TAG_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {

							if (!isValidTag(historicalId, elementRef, elementType, attribute, value, versionId,
									messageBuffer)) {

								buffer.append(messageBuffer.toString()).append("\n");
								return false;
							}
						}
					}

				} catch (Exception e) {
					getLogger().error(">>> Error while checking Asset ID availability for " + elementType
							+ " , attribute :" + attribute + " , value :" + value, e);
				}
			}

			return true;
		} catch (Exception e) {
			getLogger().error(">>> Unexpected error in isAssetIdAvailable()", e);
			return false;
		}
	}

	private boolean isValidTag(String elementId, String elementRef, ElementType elementType, String attribute,
			String value, String versionId, StringBuffer messageBuffer) {

		HistoryReference historyReference = historyReferenceService.checkAndGetAliveHistoryReferenceByTag(value,
				versionId);

		if (elementRef == null)
			elementRef = "";

		if (historyReference != null && !elementId.equals(historyReference.getElementid())) {

			ElementType histElementType=ElementType.valueOf(historyReference.getElementtype());
			String existingElementRef = versionService.getElementReference(versionId, historyReference.getElementid(),
					histElementType);

			messageBuffer.append(UcmdbI18nManager.getTextParam("ucmdb.exception.asset.tag.uniqueness", elementId, value,
					existingElementRef));

			return false;
		}

		return true;
	}

	private boolean isValidSerial(String elementId, String elementRef, ElementType elementType, String attribute,
			String value, String versionId, StringBuffer messageBuffer, String parentName) {

		try {
			HistoryReference historyReference = historyReferenceService
					.checkAndGetAliveHistoryReferenceBySerialNumber(value, versionId);

			if (elementRef == null)
				elementRef = "";

			// Serial number check empty
			if (value == null || value.isEmpty()) {
				messageBuffer.append("Element " + elementRef + " serial number is empty");
				return false;
			}

			// If another item has this serial number
			if (historyReference != null && !elementId.equals(historyReference.getElementid())) {
				ElementType histElementType=ElementType.valueOf(historyReference.getElementtype());
				String existingElementRef = versionService.getElementReference(versionId,
						historyReference.getElementid(), histElementType);

				if (existingElementRef != null && !existingElementRef.trim().isEmpty()) {

					messageBuffer.append(UcmdbI18nManager.getTextParam("ucmdb.exception.asset.serialNumber.uniqueness",
							elementId, value, existingElementRef));

					return false;
				}
			}

			return true;
		} catch (Exception e) {
			messageBuffer.append("Unexpected error while validating serial number: " + e.getMessage());
			return false;
		}
	}

	private boolean isValidRfId(String elementId, String elementRef, ElementType elementType, String attribute,
			String value, String versionId, StringBuffer messageBuffer) {

		HistoryReference historyReference = historyReferenceService.checkAndGetAliveHistoryReferenceByRfId(value,
				versionId);

		if (elementRef == null)
			elementRef = "";

		if (historyReference != null && !elementId.equals(historyReference.getElementid())) {
			ElementType histElementType=ElementType.valueOf(historyReference.getElementtype());
			String existingElementRef = versionService.getElementReference(versionId, historyReference.getElementid(),
					histElementType);

			messageBuffer.append(UcmdbI18nManager.getTextParam("ucmdb.exception.asset.rfid.uniqueness", elementId,
					value, existingElementRef));

			return false;
		}

		return true;
	}

	public void deleteElementAdditionalInfo(IElementWithAdditionalInfo elementWithAdditionalInfo, String versionId) {
		try {

			Iterable<ElementAdditionalInfo> addInfos = findByElementId(elementWithAdditionalInfo.getElementId());

			if (elementWithAdditionalInfo != null && addInfos.iterator().hasNext())
				for (ElementAdditionalInfo info : addInfos)
					deleteById(info.getId());
			
		} catch (Exception e) {
			getLogger().error("error", e);
		}
	}

	public void deleteElementAdditionalInfo(IElementWithAdditionalInfo elementWithAdditionalInfo) {
		Iterable<ElementAdditionalInfo> addInfos = findByElementId(elementWithAdditionalInfo.getElementId());
		if (elementWithAdditionalInfo != null && addInfos.iterator().hasNext()) {
			for (ElementAdditionalInfo info : addInfos)
				delete(info);
		}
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
		Optional<ElementAdditionalInfo> e = getRepository().findByAttributeIgnoreCaseAndElementId(name, elementId);
		if (e.isPresent())
			return !e.get().getElementId().equals(id);
		return false;
	}
	
	private ElementAdditionalInfo findByElementIdAndAttributeAndVersionId(String elementId, String attribute,
			String versionId) {
 		return findAnyMatching(QElementAdditionalInfo.elementAdditionalInfo.attribute.eq(attribute).and(QElementAdditionalInfo.elementAdditionalInfo.elementId.eq(elementId).and(QElementAdditionalInfo.elementAdditionalInfo.versionId.eq(versionId)))).stream().findFirst().orElse(null);
	}
	
	public void updateElementAdditionalInfo(ElementAdditionalInfo elementAdditionalInfo) {
		if (elementAdditionalInfo == null || elementAdditionalInfo.getId() == null) {
			return;
		}
		ElementAdditionalInfo existing = findById(elementAdditionalInfo.getId());
		if (existing != null) {
			existing.setValue(elementAdditionalInfo.getValue());
			existing.setCategory(elementAdditionalInfo.getCategory());
			existing.setAttribute(elementAdditionalInfo.getAttribute());
			existing.setNote(elementAdditionalInfo.getNote());
			existing.setVersionId(elementAdditionalInfo.getVersionId());
			existing.setElementId(elementAdditionalInfo.getElementId());
			existing.setElementType(elementAdditionalInfo.getElementType());
			save(existing);
		}
	}
	
	public void addOrUpdateElementAdditionalInfos(List<ElementAdditionalInfo> elementAdditionalInfo , String elementType , String elementId , String versionId) throws UcmdbException {
		IElementWithAdditionalInfo element = versionService.findIElementWithAdditionalInfo(ElementType.valueOf(elementType), elementId);
		validateElement(element);
		saveAddInfo( elementAdditionalInfo, elementType,  elementId,  versionId);
	}
	private void checkDuplicateValuesOfAttribute(Collection<ElementAdditionalInfo> additionalInfos,IElementWithAdditionalInfo element) throws UcmdbException {
		Set<String> attributes = new HashSet<String>();
		for (ElementAdditionalInfo addInfo : additionalInfos)
		{
			if(attributes.contains(addInfo.getAttribute().toLowerCase()))
			{
				throw new UcmdbException("Node : " + element.toString() + " , Attribute : " + addInfo.getAttribute() + " already exists");
			}
			attributes.add(addInfo.getAttribute().toLowerCase());
		}
	}
	private PossibleNodeType deduceNodeType(Collection<ElementAdditionalInfo> additionalInfos) {
		PossibleNodeType nodeType = null;
		for(ElementAdditionalInfo elementAdditionalInfo: additionalInfos)
			if(elementAdditionalInfo.getElementType()!=null){
				nodeType = elementAdditionalInfo.getElementType().toPossibleNodeType();
				break;
			}
		return nodeType;
	}
	private Map<String, ElementCustomizedAttribute> getExistingCustomizedAttributesByType( PossibleNodeType nodeType) {
		try {
			Map<String,ElementCustomizedAttribute>existingCustomizedAttributesByAttributeName = new HashMap<>();
			Collection<ElementCustomizedAttribute> 	elementCustomizedAttributesByType = 
					UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().getElementCustomizedAttributesByElementType(nodeType);
			
			for(ElementCustomizedAttribute customizedAttribute: elementCustomizedAttributesByType)
				existingCustomizedAttributesByAttributeName.put(customizedAttribute.getName().toLowerCase(), customizedAttribute);
			return existingCustomizedAttributesByAttributeName;
		}
		finally {
			 
		}
	}
	public void saveAddInfo(Collection<ElementAdditionalInfo> additionalInfos,String elementType, String elementId, String versionId) throws UcmdbException{
		IElementWithAdditionalInfo element = versionService.findIElementWithAdditionalInfo(ElementType.valueOf(elementType), elementId);

		try{
			if(element != null)
			{
				checkDuplicateValuesOfAttribute(additionalInfos, element);

				PossibleNodeType nodeType = deduceNodeType(additionalInfos);

				Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName = getExistingCustomizedAttributesByType(nodeType);

				Set<ElementAdditionalInfoFixed> fixedAddInfo = new HashSet<>();
				Set<ElementAdditionalInfo> freeAddInfo = new HashSet<>();						
				fillAddInfoSets(additionalInfos, versionId, nodeType, existingCustomizedAttributesByAttributeName,fixedAddInfo, freeAddInfo,elementId);

				Map<String, ElementAdditionalInfo> existingElementAdditionalInfoByAttribute = getExistingElementAdditionalInfoByAttribute(element);

			UcmdbServiceProvider.getInstance().getElementAdditionalInfoFixedService().saveFixedAddInfo(elementId, versionId, element, existingCustomizedAttributesByAttributeName, fixedAddInfo,existingElementAdditionalInfoByAttribute);
				saveFreeAddInfo(versionId, freeAddInfo, existingElementAdditionalInfoByAttribute);
			}
			else
				throw new UcmdbException(UcmdbI18nManager.getText("exception.node.notFound"));
		}

		catch(Exception e){
			 throw new UcmdbException("Error while saving AdditionalInfo "+e.getMessage(),e);
		}
		finally {
		 
		}

	}
	private void fillAddInfoSets(Collection<ElementAdditionalInfo> additionalInfos, String versionId,PossibleNodeType nodeType,Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName,
			Set<ElementAdditionalInfoFixed> fixedAddInfo, Set<ElementAdditionalInfo> freeAddInfo, String elementId) throws Exception {

		
		try {
			for(ElementAdditionalInfo elementAdditionalInfo: additionalInfos){		
				boolean isFixed = existingCustomizedAttributesByAttributeName.containsKey(elementAdditionalInfo.getAttribute().toLowerCase());
				if(isFixed){//is fixed
					ElementCustomizedAttribute existingElementCustomizedAttribute = existingCustomizedAttributesByAttributeName.get(elementAdditionalInfo.getAttribute().toLowerCase());
					ElementAdditionalInfoFixed additionalInfoFixed = new ElementAdditionalInfoFixed();
					additionalInfoFixed.setElementId(elementId);
					additionalInfoFixed.setElementType(elementAdditionalInfo.getElementType());
					additionalInfoFixed.setVersionId(versionId);
					additionalInfoFixed.setFixedRef(existingElementCustomizedAttribute.getId());
					additionalInfoFixed.setAttribute(existingElementCustomizedAttribute.getName());
					additionalInfoFixed.setValue(elementAdditionalInfo.getValue());
					additionalInfoFixed.setNote(elementAdditionalInfo.getNote());
					additionalInfoFixed.setCategory(existingElementCustomizedAttribute.getDefaultCategory());
					if(additionalInfoFixed.getCategory()==null||additionalInfoFixed.getCategory().isEmpty())
						additionalInfoFixed.setCategory(elementAdditionalInfo.getCategory());
					if(elementAdditionalInfo instanceof ElementAdditionalInfoFixed)
						additionalInfoFixed.setDocument(((ElementAdditionalInfoFixed)elementAdditionalInfo).getDocument());
					additionalInfoFixed.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
					ElementAdditionalHelper.validateValue(additionalInfoFixed.getValue(), existingElementCustomizedAttribute, new HashMap<String, byte[]>());
					fixedAddInfo.add(additionalInfoFixed);
					
				}
				else{	
					ElementAdditionalInfo addInfo = new ElementAdditionalInfo();
					addInfo.setElementId(elementId);
					addInfo.setElementType(elementAdditionalInfo.getElementType());
					addInfo.setVersionId(versionId);
					addInfo.setAttribute(elementAdditionalInfo.getAttribute());
					addInfo.setValue(elementAdditionalInfo.getValue());
					addInfo.setNote(elementAdditionalInfo.getNote());
					addInfo.setCategory(elementAdditionalInfo.getCategory());
					addInfo.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
					freeAddInfo.add(addInfo);
					
					
				}
				
			}
		}
		finally {
			
		}
	}
	private Map<String, ElementAdditionalInfo> getExistingElementAdditionalInfoByAttribute(IElementWithAdditionalInfo element) {
		try {
			Map<String, ElementAdditionalInfo> existingElementAdditionalInfoByAttribute = new HashMap<>();
			List<ElementAdditionalInfo> existingAdditionalInfosForElement =(List<ElementAdditionalInfo>) findByElementId(element.getElementId());
			
			for(ElementAdditionalInfo existingElementAdditionalInfo : existingAdditionalInfosForElement){
				
				if(existingElementAdditionalInfoByAttribute.containsKey(existingElementAdditionalInfo.getAttribute().toLowerCase())){
	
					if(!(existingElementAdditionalInfo instanceof ElementAdditionalInfoFixed)){
						delete(existingElementAdditionalInfo);
	
					}
					else {
						delete(existingElementAdditionalInfoByAttribute.get(existingElementAdditionalInfo.getAttribute().toLowerCase()));
	
						existingElementAdditionalInfoByAttribute.put(existingElementAdditionalInfo.getAttribute().toLowerCase(), existingElementAdditionalInfo);
					}
				}
				
				else existingElementAdditionalInfoByAttribute.put(existingElementAdditionalInfo.getAttribute().toLowerCase(), existingElementAdditionalInfo);
			}
			return existingElementAdditionalInfoByAttribute;
		}
		finally {
		}
	}
	public Map<String, Map<String, String>> getAdditionalInfoAttributesValuesByElementId(Set<String> attributes,String versionId) {
		Map<String,Map<String,String>> result = new HashMap<>();
		if(attributes != null){
			for(String attribute : attributes){
				result.put(attribute, getAdditionalInfoAttributeValueByElementId(attribute, versionId));
			}
		}
		return result;
	}
	
	
	private void validateElement(IElementWithAdditionalInfo element) throws UcmdbException {
		if (element == null) {
			throw new UcmdbException("Element not found");
		}
	}
	
	public Map<String, String> getAdditionalInfoAttributeValueByElementId(String attributeName, String versionId) {
		Map<String,String> result = new HashMap<>();
		if(attributeName != null){
			List<ElementAdditionalInfo> infos = getElementAdditionalInfos(versionId, attributeName);
			if(infos != null)
				result = infos.stream().filter(info -> info.getValue() != null).collect(Collectors.toMap(ElementAdditionalInfo::getElementId, ElementAdditionalInfo::getValue,(key1,key2)->key2));
		}
		return result;
	}
	public void addOrUpdateElementAdditionalInfos(String versionId, String userName, String elementId, ElementType elementType, Map<String, String> additionalInfos) throws UcmdbException{
		try
		{
			
			List<ElementAdditionalInfo> infos = new ArrayList<>();
			for (String attribute : additionalInfos.keySet())
			{
				String value = additionalInfos.get(attribute);
				ElementAdditionalInfo addInfo = new ElementAdditionalInfo();
				addInfo.setElementId(elementId);
				addInfo.setElementType(elementType);
				addInfo.setAttribute(attribute);
				addInfo.setValue(value);
				addInfo.setCategory(null);
				addInfo.setVersionId(versionId);
				infos.add(addInfo);
				
			}
			addOrUpdateElementAdditionalInfos(infos, elementType.toString(), elementId, versionId);
		}
		catch(Exception e)
		{
			throw e;
		}
	}
	public List<ElementAdditionalInfo> getElementAdditionalInfos(String versionId, String attributeName) {
		if(attributeName == null)
			return new ArrayList<>();
		if(versionId == null)
			return findAnyMatching(QElementAdditionalInfo.elementAdditionalInfo.attribute.eq(attributeName));
		else
			return findAnyMatching(QElementAdditionalInfo.elementAdditionalInfo.attribute.eq(attributeName).and(QElementAdditionalInfo.elementAdditionalInfo.versionId.eq(versionId)));
		
	}
	public List<ElementAdditionalInfo> getElementAdditionalInfoByAttributeByValues(String versionId, String attributeName,Set<String>values) {
		if(versionId ==null || attributeName == null||values == null)
			return new ArrayList<>();
		return findAnyMatching(
				QElementAdditionalInfo.elementAdditionalInfo.versionId.
				eq(versionId).
				and(QElementAdditionalInfo.elementAdditionalInfo.attribute
						.eq(attributeName).and(QElementAdditionalInfo.elementAdditionalInfo.value.in(values))));		
	}
	public void updateMdfAdditionalInfos(String versionId, String mdfObjectId, String info) throws UcmdbException {
		try
		{
			LightFnObject mdf =UcmdbServiceProvider.getInstance().getVersionService().getLightFnObjectByObjectId(OspParentType.MDF, mdfObjectId, versionId);
			if(mdf != null)
			{
				List<ElementAdditionalInfo> infos = new ArrayList<>();
				ElementAdditionalInfo addInfo = new ElementAdditionalInfo();
				addInfo.setElementId(mdf.getId());
				addInfo.setElementType(ElementType.MDF);
				addInfo.setAttribute(CustomizableAttributesConstants.INFO);
				addInfo.setValue(info);
				addInfo.setCategory("MDF_ODF_ATTRIBUTES");
				addInfo.setVersionId(versionId);
				infos.add(addInfo);
				
				addOrUpdateElementAdditionalInfos(infos,ElementType.MDF.toString(),  mdf.getId(), versionId);
			}
		}
		catch(UcmdbException e)
		{
			throw e;
		}
	}
	public void updateCustomerInfo(String userName, String subscriberNo, String fullName, String address, String contractNumber, String firstContactNumber,
	        String secondContactNumber, String customerId, String customerGroup, String customerCategory, String accountNo, String postalCode, String postalArea, String serviceInfo, String billFname,
	        String billLname, String custAddress1, String custAddress3, String remark, String titleCj, String billMinit, String billTitle, String arTiltleCj, String arBillFnameCj,
	        String arBillMinitCj, String arBillTitleCj, String arBillLnameCj, String woNo, String customerContactNo1,
	        String customerContactNo2, String customerEmail,String versionId) throws UcmdbException {
		
	//	String versionId = getVersionId(versionName);
		//setUser(userName, versionId);
		
		customerContactNo1 = getRealValue(customerContactNo1);
		customerContactNo2 = getRealValue(customerContactNo2);
		customerEmail = getRealValue(customerEmail);
		
		List<TransferredMplsDetails> mplsDetails =UcmdbServiceProvider.getInstance().getMplsDetailsService().getMplsDetailsBySubNo( subscriberNo,versionId);
		if(mplsDetails != null && !mplsDetails.isEmpty())
		{
			for (TransferredMplsDetails mplsDetail : mplsDetails)
			{
				if(mplsDetail.getCeRouter() != null)
				{
					List<ElementAdditionalInfo> infos = new ArrayList<>();
					ElementAdditionalInfo addInfo = new ElementAdditionalInfo();
					addInfo.setElementId(mplsDetail.getCeRouter().getSiteId());
					addInfo.setElementType(ElementType.Site);
					addInfo.setAttribute(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NO);
					addInfo.setValue(customerContactNo1);
					addInfo.setCategory("Site Contact");
					addInfo.setVersionId(versionId);
					infos.add(addInfo);
					
					addInfo = new ElementAdditionalInfo();
					addInfo.setElementId(mplsDetail.getCeRouter().getSiteId());
					addInfo.setElementType(ElementType.Site);
					addInfo.setAttribute(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NO);
					addInfo.setValue(customerContactNo2);
					addInfo.setCategory("Site Contact");
					addInfo.setVersionId(versionId);
					infos.add(addInfo);
					
					addInfo = new ElementAdditionalInfo();
					addInfo.setElementId(mplsDetail.getCeRouter().getSiteId());
					addInfo.setElementType(ElementType.Site);
					addInfo.setAttribute(CustomizableAttributesConstants.NE_SITE_CONTACT_EMAIL);
					addInfo.setValue(customerEmail);
					addInfo.setCategory("Site Contact");
					addInfo.setVersionId(versionId);
					infos.add(addInfo);
					
					addOrUpdateElementAdditionalInfos(infos, ElementType.Site.toString(), mplsDetail.getCeRouter().getSiteId(), versionId);
				}
			}
		}
	}
	private String getRealValue(String value) {
		String res = value;
		if(value == null || "null".equalsIgnoreCase(value.trim()))
			res = "";
		
		return res;
	}
	public void saveAdditionalInfo(String user,  String id, ElementType elementType, String g3EFid, String featureType,String glat, String glong,
	        String governorate, String wilayat, String town, String jobState,String versionId) throws UcmdbException {
		Map<String, String> additionalInfos = getCommonAdditionalInfosAttributes_values(g3EFid, featureType, glat, glong, null, governorate, wilayat, town, jobState, null, null);

		saveAdditionalInfoByElement( user, id, elementType, additionalInfos,versionId);
		
	}
	
	private Map<String, String> getCommonAdditionalInfosAttributes_values(String g3EFid, String featureType, String glat, String glong, String size, String governorate, String wilayat, String town,
	        String jobState, String address, String address2) {
		Map<String, String> additionalInfos = new HashMap<>();
		additionalInfos.put("G3E_FID", g3EFid);
		additionalInfos.put("FEATURE_TYPE", featureType);
		additionalInfos.put("GLAT", glat);
		additionalInfos.put("GLONG", glong);
		
		additionalInfos.put("GOVERNORATE", governorate);
		additionalInfos.put("WILAYAT", wilayat);
		additionalInfos.put("CITY", town);
		additionalInfos.put("JOB_STATE", jobState);
		additionalInfos.put("ADDRESS", address);
		additionalInfos.put("ADDRESS_2", address2);
		return additionalInfos;
	}
public void saveAdditionalInfoByElement(String userName, String elementId, ElementType elementType, Map<String, String> additionalInfos,String versionId) throws UcmdbException {
		
		try
		{
		
			List<ElementAdditionalInfo> infos = new ArrayList<>();
			for (String attribute : additionalInfos.keySet())
			{
				String value = additionalInfos.get(attribute);
				ElementAdditionalInfo addInfo = new ElementAdditionalInfo();
				addInfo.setElementId(elementId);
				addInfo.setElementType(elementType);
				addInfo.setAttribute(attribute);
				addInfo.setValue(value);
				addInfo.setCategory(null);
				addInfo.setVersionId(versionId);
				infos.add(addInfo);
				
			}
			//			AdditionalInfoReportingElement element = new AdditionalInfoReportingElement(elementId, versionId);
			//			element.setAdditionalInfos(infos);
			//			element.setFixedAdditionalInfos(new ArrayList<>());
			//			editNetworkService.saveAllElementAdditionalInfo(element);
			addOrUpdateElementAdditionalInfos(infos, elementType.toString(), elementId, versionId);
		}
		catch(Exception e)
		{
		
			throw e;
		}
		
	}
public void saveAdditionalInfo(String user,  String id, ElementType elementType, String g3EFid, String featureType, String cabinetType, String glat, String glong, String size,
        String governorate, String wilayat, String town, String jobState,String versionId) throws Exception {
	Map<String, String> additionalInfos = getCommonAdditionalInfosAttributes_values(g3EFid, featureType, glat, glong, size, governorate, wilayat, town, jobState, null,null);
	
	additionalInfos.put("Size", size);
	if(cabinetType != null)
		additionalInfos.put("CABINET_TYPE", cabinetType);
	
	saveAdditionalInfoByElement( user, id, elementType, additionalInfos,versionId);
	
}
public void saveAdditionalInfo( String user, String id, String nodeType, String workOrderId, ElementType elementType, String g3EFid, String featureType, String cabinetType,
        String glat, String glong, String size, String governorate, String wilayat, String town, String jobState, String address, String address2,String versionId) throws Exception {
	Map<String, String> additionalInfos = getCommonAdditionalInfosAttributes_values(g3EFid, featureType, glat, glong, size, governorate, wilayat, town, jobState, address, address2);
	if("FDH".equals(nodeType))
	{
		additionalInfos.put("FDH_CABINET_TYPE", cabinetType);
		
		additionalInfos.put("FDH_SIZE", size);
		
		additionalInfos.put("ADDRESS", address);
		
		additionalInfos.put("ADDRESS_2", address2);
	}
	else if("IDF".equals(nodeType))
	{
		additionalInfos.put("CABINET_TYPE", cabinetType);
		
		additionalInfos.put("Size", size);
	}
	
		saveAdditionalInfoByElement( user, id, elementType, additionalInfos,versionId);
	
}
public String getAdditionalInfoValue(String elementId, String attribute, String userName, String versionId) {
	String result = null;

		ElementAdditionalInfo element =getAdditionalInfoByAttributeByElementId(elementId, attribute, versionId);
		if(element!=null && element.getValue()!=null) return  element.getValue();
	
	return result;
}
public ElementAdditionalInfo getAdditionalInfoByAttributeByElementId(String elementId, String attribute, String versionId) {
	return findAnyMatching(
			QElementAdditionalInfo.elementAdditionalInfo.versionId.eq(versionId).and(QElementAdditionalInfo.elementAdditionalInfo.elementId.eq(elementId)
					.and(QElementAdditionalInfo.elementAdditionalInfo.attribute.equalsIgnoreCase(attribute)))).stream().findFirst().orElse(null);		

}

public List<String> getPENodesIds(String versionId) throws UcmdbException{
	
		Set<String> values = new HashSet<>();
		values.add("PE");
		
		List<ElementAdditionalInfo> elementsAdditionalInfos = new ArrayList<>(
				getElementAdditionalInfoByAttributeByValues(versionId, "NE_Network_Position", values));
		
		List<String> nodesIds = new ArrayList<>();
		
		for (ElementAdditionalInfo elementAdditionalInfo : elementsAdditionalInfos)
			nodesIds.add(elementAdditionalInfo.getElementId());
		
		return nodesIds;
	}

	public Map<String, ElementAdditionalInfo> getElementAdditionalInfoByAttributeName(
			Collection<ElementAdditionalInfo> additionalInfos) {
		Map<String, ElementAdditionalInfo> res = new HashMap<>();
		for (ElementAdditionalInfo elementAdditionalInfo : additionalInfos) {
			res.put(elementAdditionalInfo.getAttribute(), elementAdditionalInfo);
		}
		return res;
	}

	public ElementAdditionalInfo geElementAdditionalInfoByAttributeName(
			Map<String, ElementAdditionalInfo> additionalInfosByAttri, String attirbute) {
		if (additionalInfosByAttri != null && attirbute != null && additionalInfosByAttri.containsKey(attirbute)) {
			return additionalInfosByAttri.get(attirbute);
		}
		return null;
	}

	public String geElementAdditionalInfoValueByAttributeName(Map<String, ElementAdditionalInfo> additionalInfosByAttri,
			String attirbute) {
		ElementAdditionalInfo additionalInfo = geElementAdditionalInfoByAttributeName(additionalInfosByAttri,
				attirbute);
		if (additionalInfo != null)
			return additionalInfo.getValue();
		return null;
	}
	public Map<String, String> getAdditionInformationAttributeValueMap(String elementId, boolean attUpperCase) {
		return _groupAdditonalInfos(attUpperCase, getAdditionalInfos(elementId));
	}
	
	public Iterable<ElementAdditionalInfo> getAdditionalInfos(String elementId) {
		return getRepository().findByElementId(elementId);
	}
	
	private Map<String, String> _groupAdditonalInfos(boolean attUpperCase, Iterable<ElementAdditionalInfo> infos) {
		Map<String, String> result = new HashMap<String, String>();
		for (ElementAdditionalInfo info : infos){
			String att = info.getAttribute();
			if (att != null){
				if(attUpperCase)
					att = att.toUpperCase();
				result.put(att, info.getValue());
			}
		}
		return result;
	}
	private void saveFreeAddInfo(String versionId, Set<ElementAdditionalInfo> freeAddInfo,Map<String, ElementAdditionalInfo> existingElementAdditionalInfoByAttribute) {
		try {
			for(ElementAdditionalInfo elementAdditionalInfo: freeAddInfo){
				ElementAdditionalInfo existingAddInfo = null;
	
				if(existingElementAdditionalInfoByAttribute.containsKey(elementAdditionalInfo.getAttribute().toLowerCase()))
					existingAddInfo = existingElementAdditionalInfoByAttribute.get(elementAdditionalInfo.getAttribute().toLowerCase());
	
	
				if(existingAddInfo == null)					
					elementAdditionalInfo.setId(getIdStatic());
	
				else{
	
					if(!(existingAddInfo instanceof ElementAdditionalInfoFixed)){
						ElementAdditionalInfo existingAdditionalInfo = (ElementAdditionalInfo) existingAddInfo;			
						elementAdditionalInfo.setId(existingAdditionalInfo.getId());
					}
	
					else{
						
						ElementAdditionalInfoFixed existingAdditionalInfoFixed = (ElementAdditionalInfoFixed) existingAddInfo;
						Collection<ElementAdditionalInfoFixed> infos =UcmdbServiceProvider.getInstance().getElementAdditionalInfoFixedService().findByFixedRefAndVersionId(existingAdditionalInfoFixed.getFixedRef(), versionId );
						ElementCustomizedAttribute eltCustomizedAtt = UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().loadById(existingAdditionalInfoFixed.getFixedRef());
						
						if(infos != null)
						{
							infos.remove(existingAdditionalInfoFixed);
							if(infos.isEmpty())
								 UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().delete(eltCustomizedAtt);
						}
						if( eltCustomizedAtt.getType()== ElementCustomizedAttributeType.Document && existingAdditionalInfoFixed.getDocument() != null && existingAdditionalInfoFixed.getDocument() != null)
						{
							elementAdditionalDocumentService.deleteById(existingAdditionalInfoFixed.getDocument());
						}
						delete(existingAdditionalInfoFixed);
						save(existingAdditionalInfoFixed);
						existingElementAdditionalInfoByAttribute.remove(existingAdditionalInfoFixed.getAttribute().toLowerCase());
		
						elementAdditionalInfo.setId(getIdStatic());
					}
				}
				
				//deleteById(elementAdditionalInfo.getId());
				save(elementAdditionalInfo);
				existingElementAdditionalInfoByAttribute.put(elementAdditionalInfo.getAttribute().toLowerCase(),elementAdditionalInfo);
	
			}
		}
		finally {
		
		}
	}
	public void saveAddInfo(Collection<ElementAdditionalInfo> additionalInfos,Collection<ElementCustomizedAttribute> elementCustomizedAttributesByType, String elementId, String versionId) throws UcmdbException {
		PossibleNodeType nodeType = deduceNodeType(additionalInfos);
		IElementWithAdditionalInfo element = findIElementWithAdditionalInfo(elementId, versionId,nodeType);

		try{
			if(element != null)
			{
				checkDuplicateValuesOfAttribute(additionalInfos, element);

				

				Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName = getExistingCustomizedAttributesByType(elementCustomizedAttributesByType, nodeType);

				Set<ElementAdditionalInfoFixed> fixedAddInfo = new HashSet<>();
				Set<ElementAdditionalInfo> freeAddInfo = new HashSet<>();						
				fillAddInfoSets(additionalInfos, versionId, nodeType, existingCustomizedAttributesByAttributeName,fixedAddInfo, freeAddInfo,elementId);

				Map<String, ElementAdditionalInfo> existingElementAdditionalInfoByAttribute = getExistingElementAdditionalInfoByAttribute(element);

				UcmdbServiceProvider.getInstance().getElementAdditionalInfoFixedService().saveFixedAddInfo(elementId, versionId, element, existingCustomizedAttributesByAttributeName, fixedAddInfo,existingElementAdditionalInfoByAttribute);
				saveFreeAddInfo(versionId, freeAddInfo, existingElementAdditionalInfoByAttribute);
				 	}
			else
				throw new UcmdbException(UcmdbI18nManager.getText("exception.node.notFound"));
		}

		catch(Exception e){
			 throw new UcmdbException("Error while saving AdditionalInfo "+e.getMessage(),e);
		}
		finally {
			 
		}

	}
	private Map<String, ElementCustomizedAttribute> getExistingCustomizedAttributesByType(Collection<ElementCustomizedAttribute> elementCustomizedAttributesByType, PossibleNodeType nodeType) {
	 	try {
			Map<String,ElementCustomizedAttribute>existingCustomizedAttributesByAttributeName = new HashMap<>();
			if(elementCustomizedAttributesByType==null)
				elementCustomizedAttributesByType =  UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().getElementCustomizedAttributesByElementType(nodeType);
			
			for(ElementCustomizedAttribute customizedAttribute: elementCustomizedAttributesByType)
				existingCustomizedAttributesByAttributeName.put(customizedAttribute.getName().toLowerCase(), customizedAttribute);
			return existingCustomizedAttributesByAttributeName;
		}
		finally {
			 
		}
	}
	public IElementWithAdditionalInfo findIElementWithAdditionalInfo(String elementId, String versionId , PossibleNodeType possibleNodeType) {

		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();

		if (elementId == null)
			return null;

		Object o = null;
		if (versionId != null) {
			o = versionService.findByNodeIdAndNodeTypeAndVersionId(elementId, possibleNodeType, versionId);

			if (o == null)
				o = UcmdbServiceProvider.getInstance().getTransmissionLinkService()
				.findAnyMatching(QTransmissionLink.transmissionLink.id.eq(elementId))
				.stream()
				.findFirst()
				.orElse(null); 
				if (o == null)
					o = UcmdbServiceProvider.getInstance().getOspConnectionService()
							.findAnyMatching(QOspConnection.ospConnection.versionId.eq(versionId)
									.and(QOspConnection.ospConnection.id.eq(elementId)))
							.stream().findFirst().orElse(null);
		}
		if (o == null) {
			o = UcmdbServiceProvider.getInstance().getNpsZoneService()
					.findAnyMatching(QNpsZone.npsZone.id.eq(elementId))
					.stream().findFirst().orElse(null);
		}

		if (o == null) {
				o = UcmdbServiceProvider.getInstance().getNepMpiService().findAnyMatching(QNepMpi.nepMpi.id.eq(elementId))
						.stream().findFirst().orElse(null);
		}

		if (o instanceof IElementWithAdditionalInfo)
			return (IElementWithAdditionalInfo) o;
		return null;
	}

}