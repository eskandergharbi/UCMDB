package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.hazelcast.internal.json.ParseException;
import com.jamonapi.Monitor;
import com.jamonapi.MonitorFactory;
import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustConfConstraint.CustomizedProperyElement;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;
import com.nettom.ace.ucmdb.domain.model.reporting.AdditionalInfoReportingElement;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.domain.service.view.NetworkService;
import com.nettom.ace.ucmdb.domain.utils.ElementCustomizableAttributeUtils;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;


public class ElementAdditionalHelper {


	private  ElementCustomizedAttributeService elementCustomizedAttributeService;
	private  Class<?> clazz;
	private  Map<String, byte[]> documentsMap;

	private Map<String, ElementCustomizedAttribute> defAdditionalInfoDefaultAttributeMap;
	protected Map<String, List<ElementAdditionalInfoFixed>> elementAdditionalInfoMap = new HashMap<>();
	private String currentElementObjectId = "";

	public ElementAdditionalHelper(
		Class<?> clazz,
		Map<String, byte[]> documentsMap,
		ElementCustomizedAttributeService elementCustomizedAttributeService
	) {
		this.clazz = clazz;
		this.documentsMap = documentsMap;
		this.elementCustomizedAttributeService = elementCustomizedAttributeService;
		fillElementCustomizedAttributeMap();
	}
	public void fillElementCustomizedAttributeMap() {
		defAdditionalInfoDefaultAttributeMap = new HashMap<String, ElementCustomizedAttribute>();
		
		List<ElementCustomizedAttribute> defAdditionalInfoDefaultAttributes = elementCustomizedAttributeService.getCustomizedAttributeListByElementType(clazz);
		
		for (ElementCustomizedAttribute attribute : defAdditionalInfoDefaultAttributes)
			defAdditionalInfoDefaultAttributeMap.put(attribute.getName(), attribute);
		
	}
	
	public boolean isExist(String attributeName) {
		return defAdditionalInfoDefaultAttributeMap.keySet().contains(attributeName);
	}
	
	public ElementCustomizedAttribute findElementCustomizedAttribute(String attributeName) {
		return defAdditionalInfoDefaultAttributeMap.get(attributeName);
	}
	
	public void addElementAdditionalInfoFixedList(String id, List<ElementAdditionalInfoFixed> elementAdditionalInfos) {
		if(id != null && elementAdditionalInfos.size() > 0)
			elementAdditionalInfoMap.put(id, elementAdditionalInfos);
	}
	
	public List<ElementAdditionalInfoFixed> getElementAdditionalInfoFixedList(String objectId) {
		return elementAdditionalInfoMap.get(objectId);
	}
	
//	public void saveAdditionalInfos(String elementId, String objectId, String versionId, NptEditNetworkService editNetworkService) throws NptException, NptWarning {
//		
//		if(elementId == null)
//			return;
//		
//		List<ElementAdditionalInfoFixed> fixedAdditionalInfos = getElementAdditionalInfoFixedList(objectId);
//		if(fixedAdditionalInfos != null && !fixedAdditionalInfos.isEmpty())
//		{
//			StringBuffer buffer = new StringBuffer();
//			AdditionalInfoReportingElement transporter = new AdditionalInfoReportingElement(elementId, versionId);
//			transporter.setFixedAdditionalInfos(validateForAsset(fixedAdditionalInfos, elementId, objectId, versionId, editNetworkService, buffer));
//			transporter.setImporter(true);
//			
//			editNetworkService.saveAllElementAdditionalInfo(transporter);
//			if(buffer.length()>0)
//				throw new NptException(buffer.toString());
//		}
//		
//	}
//	/**
//	 * Validate Asset ID uniqueness and remove those which break the rule.
//	 * @param fixedAdditionalInfos
//	 * @param elementId
//	 * @param objectId
//	 * @param versionId
//	 * @param editNetworkService
//	 * @param buffer
//	 * @return
//	 */
//	private List<ElementAdditionalInfoFixed> validateForAsset(List<ElementAdditionalInfoFixed> fixedAdditionalInfos, String elementId, String objectId, String versionId, NptEditNetworkService editNetworkService, StringBuffer buffer) {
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

	public ElementAdditionalInfoFixed createElementAdditionalInfoFixed(Attribute attrib, Object value,boolean isAutoImporter) throws Exception {
		return createElementAdditionalInfoFixed(attrib.getName(), value, isAutoImporter);
	}
	
	public ElementAdditionalInfoFixed createElementAdditionalInfoFixed(String attrib, Object value,boolean isAutoImporter) throws Exception {
		String attributeName = BeanValidation.toString(attrib);
		if(isExist(attributeName))
		{
			String val = BeanValidation.toStringWithNull(value);
			ElementCustomizedAttribute attribute = findElementCustomizedAttribute(attributeName);
			
			//If attribute auto import flag is not checked,value should be not updated
			if(isAutoImporter && !attribute.isAutoImported())
				throw new UcmdbException("The " + attribute.getName() + " value is not updated because \"Auto Imported\" flag is not checked ");
			
			validateValue(val, currentElementObjectId, attribute,documentsMap);
			
			ElementAdditionalInfoFixed additionalInfoFixed = null;
			if((val == null) || attribute.getType() != ElementCustomizedAttributeType.Document){
				additionalInfoFixed = new ElementAdditionalInfoFixed();
				additionalInfoFixed.setAttribute(attribute.getName());
				additionalInfoFixed.setFixedRef(attribute.getId());
				additionalInfoFixed.setValue(val);
			}
			return additionalInfoFixed;
		}
		return null;
	}
	
	
	
	public static void validateValue(String value, ElementCustomizedAttribute attribute,Map<String, byte[]> documentsMap) throws Exception {
		validateValue(value, "", attribute, documentsMap);
	}
	
	public static void validateValue(String value,String currentElementObjectId, ElementCustomizedAttribute attribute,Map<String, byte[]> documentsMap) throws Exception {
		Monitor mon = MonitorFactory.start("ElementAdditionalHelper.validateValue");
		try {
			
		if(value == null)
			return;
		if(value.length() > 1000){
			throw new Exception(I18nManager.getTextParam("exception.additionalInfo.less255.characters", attribute.getName(), value));
			
		}
		
		ElementCustomizedAttributeType attributeType = attribute.getType();
		
		try
		{
			
			if(attributeType == ElementCustomizedAttributeType.Integer)
			{
				Monitor monInteger = MonitorFactory.start("ElementAdditionalHelper.validateValue.Integer");
				Integer num = Integer.parseInt(value);
				ElementCustomizableAttributeUtils.checkIntegerMinMax(attribute, num);
				monInteger.stop();
				return;
			}
			
			if(attributeType == ElementCustomizedAttributeType.Real)
			{
				Monitor monReal = MonitorFactory.start("ElementAdditionalHelper.validateValue.Real");
				Float num = Float.parseFloat(value);
				ElementCustomizableAttributeUtils.checkFloatMinMax(attribute, num);
				monReal.stop();
				return;
			}
			
			if(attributeType == ElementCustomizedAttributeType.Boolean)
			{
				Boolean.parseBoolean(value);
				return;
			}
			
			if(attributeType == ElementCustomizedAttributeType.Date)
			{
				/**
				 * Sometimes value can 12-05-15 this format is unacceptable in NEp
				 * So we need to check that dates respect the "dd-MM-yyyy" format
				 */
				Monitor monDate = MonitorFactory.start("ElementAdditionalHelper.validateValue.Date");
				BeanValidation.checkDateFormat(value);
				monDate.stop();
				return;
			}
			
		}
		catch(Exception exception)
		{
			if(exception instanceof UcmdbException)
				throw new Exception(exception.getMessage());
			
			else if(exception instanceof NumberFormatException)
			{
				switch (attributeType)
				
				{
					case Integer:
						throw new Exception(I18nManager.getTextParam("exception.error.line.integerValue", value, attribute.getName()));
					case Real:
						throw new Exception(I18nManager.getTextParam("exception.error.line.floatValue", value, attribute.getName()));
					default:
						break;
				}
			}
			else if(exception instanceof ParseException)
			{
				switch (attributeType)
				
				{
					case Date:
						throw new Exception("The attribute " + attribute.getName() + " value \"" + value + "\" should be Date with format \"DD-MM-YYYY\" . e.g : 12-06-2014");
					default:
						break;
				}
			}
			else
			{
				switch (attributeType)
				
				{
					case Boolean:
						throw new Exception("The attribute " + attribute.getName() + " value \"" + value + "\" should be Boolean . e.g : True or False");
					default:
						break;
				}
			}
		}
		
		if(attributeType == ElementCustomizedAttributeType.String)
		{
			Monitor monString = MonitorFactory.start("ElementAdditionalHelper.validateValue.String");
			List<String> items = ElementCustomizableAttributeUtils.getComboListValues(CustomizedProperyElement.STRING_COMBO, attribute);
			monString.stop();
			//Exception replaced by IllegalArgumentException to adjust associated logic in EditNetworkService
			if(!items.isEmpty() && !items.contains(value))
				throw new IllegalArgumentException("The attribute " + attribute.getName() + " value \"" + value + "\" should belong to combo box belonged to \" "+attribute+" \" already created in the customized configuration panel template");
		}		
		}finally {
			mon.stop();
		}
	}
	
	public boolean analyzeAttribute(Attribute[] attributes, String[] valueTab, String id/* objectId */) throws Exception {
		List<ElementAdditionalInfoFixed> elementAdditionalInfos = new ArrayList<ElementAdditionalInfoFixed>();
		
		boolean isAdditionalInfo = false;
		
		for (int i = 0; i < attributes.length; i++)
		{
			Attribute attribute = attributes[i];
			ElementAdditionalInfoFixed additionalInfoFixed = createElementAdditionalInfoFixed(attribute, valueTab[i],false);
			if(additionalInfoFixed != null)
			{
				elementAdditionalInfos.add(additionalInfoFixed);
				isAdditionalInfo = true;	
			}
		}
		
		addElementAdditionalInfoFixedList(id, elementAdditionalInfos);
		
		return isAdditionalInfo;
	}
	
	public Map<String, byte[]> getDocumentsMap() {
		return documentsMap;
	}

	public void setDocumentsMap(Map<String, byte[]> documentsMap) {
		this.documentsMap = documentsMap;
	}

	public void setCurrentElementObjectId(String currentElementObjectId) {
		this.currentElementObjectId = currentElementObjectId;
	}

}
