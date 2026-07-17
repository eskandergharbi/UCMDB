package com.nettom.ace.ucmdb.domain.service.common;

import java.util.Map;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;

public class ServerCsvProInfoHandler extends ServerCsvHandler {

//	private Map<String, List<ElementAdditionalInfoFixed>> elementAdditionalInfoMap = new HashMap<String, List<ElementAdditionalInfoFixed>>();
//	
	public ServerCsvProInfoHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
	}
	
	protected boolean checkValidLine(Map<String, Object> map, int _lineNumber) {
		return false;
	}
//	
//	protected void setAdditionalInfo(String objectId,  ElementType elementType) {		
//		List<ElementAdditionalInfoFixed> elementAdditionalInfos = new ArrayList<ElementAdditionalInfoFixed>();
//		
//		for (int i = 0; i < attribute.length; i++)
//		{
//			Attribute attrib = attribute[i];
//			if(attrib.isElementAdditionalInfo())
//			{
//				String value = valueTab[i];
//				
//				try {
//					ElementAdditionalInfoFixed additionalInfoFixed = createElementAdditionalInfoFixed(attrib.getName(), value, objectId, autoImporter);
//					if(additionalInfoFixed != null)
//					{
//						additionalInfoFixed.setElementType(elementType);
//						elementAdditionalInfos.add(additionalInfoFixed);
//					}
//				}catch(Exception e) {
//				}
//				
//			}
//		}
//		
//		addElementAdditionalInfoFixedList(objectId, elementAdditionalInfos);
//	}
//	
//	private void addElementAdditionalInfoFixedList(String objectId, List<ElementAdditionalInfoFixed> elementAdditionalInfos) {
//		if(objectId != null && elementAdditionalInfos.size() > 0)
//			elementAdditionalInfoMap.put(objectId, elementAdditionalInfos);
//	}
//	
//	private ElementAdditionalInfoFixed createElementAdditionalInfoFixed(String attrib, String value, String objectId,  boolean isAutoImporter) throws Exception {
//		ElementCustomizedAttribute attribute = UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService().findElementByName(attrib).orElse(null);
//		
//		//If attribute auto import flag is not checked,value should be not updated
//		if(autoImporter && !attribute.isAutoImported())
//			throw new UcmdbException("The " + attribute.getName() + " value is not updated because \"Auto Imported\" flag is not checked ");
//		
//		validateValue(value, objectId, attribute);
//		
//		ElementAdditionalInfoFixed additionalInfoFixed = null;
//		if((value == null) || attribute.getType() != ElementCustomizedAttributeType.Document){
//			additionalInfoFixed = new ElementAdditionalInfoFixed();
//			additionalInfoFixed.setAttribute(attribute.getName());
//			additionalInfoFixed.setValue(value);
//			additionalInfoFixed.setVersionId(versionId);
//		}
//		return additionalInfoFixed;
//	}
//	
//	private void validateValue(String value, String currentElementObjectId, ElementCustomizedAttribute attribute) throws Exception {
//		try {
//			
//		if(value == null)
//			return;
//		if(value.length() > 1000){
//			throw new Exception(UcmdbI18nManager.getTextParam("exception.additionalInfo.less255.characters", attribute.getName(), value));
//			
//		}
//		
//		ElementCustomizedAttributeType attributeType = attribute.getType();
//		
//		try
//		{
//			
//			if(attributeType == ElementCustomizedAttributeType.Integer)
//			{
////				Monitor monInteger = MonitorFactory.start("ElementAdditionalHelper.validateValue.Integer");
//				Integer num = Integer.parseInt(value);
//				ElementCustomizableAttributeUtils.checkIntegerMinMax(attribute, num);
////				monInteger.stop();
//				return;
//			}
//			
//			if(attributeType == ElementCustomizedAttributeType.Real)
//			{
////				Monitor monReal = MonitorFactory.start("ElementAdditionalHelper.validateValue.Real");
//				Float num = Float.parseFloat(value);
//				ElementCustomizableAttributeUtils.checkFloatMinMax(attribute, num);
////				monReal.stop();
//				return;
//			}
//			
//			if(attributeType == ElementCustomizedAttributeType.Boolean)
//			{
//				Boolean.parseBoolean(value);
//				return;
//			}
//			
//			if(attributeType == ElementCustomizedAttributeType.Date)
//			{
//				/**
//				 * Sometimes value can 12-05-15 this format is unacceptable in NEp
//				 * So we need to check that dates respect the "dd-MM-yyyy" format
//				 */
////				Monitor monDate = MonitorFactory.start("ElementAdditionalHelper.validateValue.Date");
//				BeanValidation.checkDateFormat(value);
////				monDate.stop();
//				return;
//			}
//			
//		}
//		catch(Exception exception)
//		{
//			if(exception instanceof UcmdbException)
//				throw new Exception(exception.getMessage());
//			
//			else if(exception instanceof NumberFormatException)
//			{
//				switch (attributeType)
//				
//				{
//					case Integer:
//						throw new Exception(UcmdbI18nManager.getTextParam("exception.error.line.integerValue", value, attribute.getName()));
//					case Real:
//						throw new Exception(UcmdbI18nManager.getTextParam("exception.error.line.floatValue", value, attribute.getName()));
//					default:
//						break;
//				}
//			}
//			else if(exception instanceof ParseException)
//			{
//				switch (attributeType)
//				
//				{
//					case Date:
//						throw new Exception("The attribute " + attribute.getName() + " value \"" + value + "\" should be Date with format \"DD-MM-YYYY\" . e.g : 12-06-2014");
//					default:
//						break;
//				}
//			}
//			else
//			{
//				switch (attributeType)
//				
//				{
//					case Boolean:
//						throw new Exception("The attribute " + attribute.getName() + " value \"" + value + "\" should be Boolean . e.g : True or False");
//					default:
//						break;
//				}
//			}
//		}
//		
//		if(attributeType == ElementCustomizedAttributeType.String)
//		{
////			Monitor monString = MonitorFactory.start("ElementAdditionalHelper.validateValue.String");
//			List<String> items = ElementCustomizableAttributeUtils.getComboListValues(CustomizedProperyElement.STRING_COMBO, attribute);
////			monString.stop();
//			//Exception replaced by IllegalArgumentException to adjust associated logic in EditNetworkService
//			if(!items.isEmpty() && !items.contains(value))
//				throw new IllegalArgumentException("The attribute " + attribute.getName() + " value \"" + value + "\" should belong to combo box belonged to \" "+attribute+" \" already created in the customized configuration panel template");
//		}		
//		}finally {
////			mon.stop();
//		}
//	}
//	
//	protected void saveAdditionalInfos(String elementId, String objectId) throws Exception {
////		if(elementId == null)
////			return;
////		
////		List<ElementAdditionalInfoFixed> fixedAdditionalInfos = elementAdditionalInfoMap.get(objectId);
////		
////		for (ElementAdditionalInfoFixed e : fixedAdditionalInfos) {
////			InvAdditionalInformation invE = new InvAdditionalInformation();
////			invE.setValue(e.getValue());
////			invE.setAttribute(e.getAttribute());
////			invE.setElementId(elementId);
////			invE.setElementType(e.getElementType().toString());
////			invE.setVersionId(versionId);
////			UcmdbServiceProvider.getInstance().getElementAdditionalInfoFixedService().saveElementAdditionalInfoFixed(invE);
//		
////		}
//		
//		if(elementId == null)
//			return;
//		
//		List<ElementAdditionalInfoFixed> fixedAdditionalInfos = elementAdditionalInfoMap.get(objectId);
//		if(fixedAdditionalInfos != null && !fixedAdditionalInfos.isEmpty())
//		{
////			StringBuffer buffer = new StringBuffer();
////			AdditionalInfoReportingElement transporter = new AdditionalInfoReportingElement(elementId, versionId);
////			transporter.setFixedAdditionalInfos(validateForAsset(fixedAdditionalInfos, elementId, objectId, versionId, editNetworkService, buffer));
////			transporter.setImporter(true);
//			
////			editNetworkService.saveAllElementAdditionalInfo(transporter);
////			if(buffer.length()>0)
////				throw new NptException(buffer.toString());
//			
//		}
//		
//	}
//	
//	private List<ElementAdditionalInfoFixed> validateForAsset(List<ElementAdditionalInfoFixed> fixedAdditionalInfos, String elementId, String objectId, String versionId) {
//		List<ElementAdditionalInfoFixed> result = new ArrayList<ElementAdditionalInfoFixed>();
//		
//		for (ElementAdditionalInfoFixed elementAdditionalInfoFixed : fixedAdditionalInfos) {
//			String elementRef = NepServices.getVersionService().getElementReference(versionId,elementId, elementAdditionalInfoFixed.getElementType());
//			if(AdditionalInfoManager.getInstance().isAssetIdAvailable(elementId,elementRef,elementAdditionalInfoFixed.getAttribute(),elementAdditionalInfoFixed.getValue(),elementAdditionalInfoFixed.getElementType(), buffer, objectId,
//					objectId,versionId))
//				result.add(elementAdditionalInfoFixed);
//		}
//		
//		return result;
//	}
//	

	@ToBeImplemented
	public boolean isAssetIdAvailable(String elementId, String elementRef, String attribute, String value,
			ElementType elementType, StringBuffer buffer, String objectId, String parentName, String versionId) {
//		if (ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)
//				|| ElementAdditionalInfoFixed.RFID_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)
//				|| ElementAdditionalInfoFixed.TAG_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {
//			String id = getHistoryId(elementId, versionId);
//			if (id == null)
//				return false;
//			try {
//
//				if (attribute != null && value != null && elementType != null && buffer != null && objectId != null
//						&& parentName != null && versionId != null && elementId != null) {
//					checkInitVersionCach(versionId);
//					StringBuffer messageBuffer = new StringBuffer();
//
//					if (ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {
//						// isvalid is not the case
//						if (!isValidSerial(id, elementRef, elementType, attribute, value, versionId, messageBuffer,
//								parentName)) {
//							addError(messageBuffer.toString(), Category.UNIQUE_IDENTIFIER_DUPLICATION);
//							return false;
//						}
//						assetInfoCaches.get(versionId).addSerialNumber(value, id);
//					}
//
//					if (ElementAdditionalInfoFixed.RFID_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {
//						if (!isValidRfId(id, elementRef, elementType, attribute, value, versionId, messageBuffer)) {
//							addError(messageBuffer.toString(), Category.UNIQUE_IDENTIFIER_DUPLICATION);
//							return false;
//						}
//
//						assetInfoCaches.get(versionId).addRfId(value, id);
//					}
//
//					if (ElementAdditionalInfoFixed.TAG_ATTRIBUTE_NAME.equalsIgnoreCase(attribute)) {
//						if (!isValidTag(id, elementRef, elementType, attribute, value, versionId, messageBuffer)) {
//							addError(messageBuffer.toString(), Category.UNIQUE_IDENTIFIER_DUPLICATION);
//							return false;
//						}
//
//						assetInfoCaches.get(versionId).addTag(value, id);
//					}
//				}
//			} catch (Exception e) {
//				log.error(">>> Error while checking Asset ID availability for " + elementType + " , attribute :"
//						+ attribute + " , value :" + value);
//			}
//		}
//		}
		return true;
	}
}
