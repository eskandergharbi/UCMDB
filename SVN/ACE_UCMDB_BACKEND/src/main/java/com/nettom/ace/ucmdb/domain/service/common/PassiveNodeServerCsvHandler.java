package com.nettom.ace.ucmdb.domain.service.common;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.SerializationUtils;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValuePK;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QAttribute;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.service.AttributeService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveElementAttributeTypeValueService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


public class PassiveNodeServerCsvHandler extends ServerCsvHandler{
	private Map<String, com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> attributesMap = null;
	private Map<String, PassiveElementStatus> passiveElementStatusMap = null;
	private Category category;
	private InvPassiveElement invPassiveElement;
	private static String usedDateFormat = PassiveElementAttributeTypeValue.PARAM_DATE_FORMAT;
	List<com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute> attributeList;
	
	private boolean importCsv;
	private static StringBuffer buffer;
	
	public PassiveNodeServerCsvHandler(Attribute[] attributes, String versionId, Category category) {
		super(attributes, versionId);
		this.category = category;
		invPassiveElement = UcmdbServiceProvider.getInstance().getInvPassiveElementService().findPassiveElementByCategoryNameAndCategoryId(category.getName(), category.getId());
		this.buffer = new StringBuffer();
	}
	
	@Override
	public void startDocument() {
		attributeList = UcmdbServiceProvider.getInstance().getAttributeService()
                .findAnyMatching(QAttribute.attribute.category.eq(category.getId()));
		if(attributeList != null)
			attributesMap = attributeList.stream().collect(Collectors.toMap(a -> a.getName().toLowerCase(), Function.identity(), (a1, a2) -> a1, TreeMap::new));
		else
			attributesMap = new TreeMap<>();
		
		fillPassiveElementStatusMap();
	}
	
	private void fillPassiveElementStatusMap() {

		passiveElementStatusMap = new HashMap<String, PassiveElementStatus>();
		List<PassiveElementStatus> passiveElementStatus = null;
		if (invPassiveElement != null) {
			passiveElementStatus = UcmdbServiceProvider.getInstance().getPassiveElementStatusService()
					.findAll();
			for (PassiveElementStatus status : passiveElementStatus) {
				passiveElementStatusMap.put(status.getName(), status);
			}
		}
	}
	
	public boolean isImportCsv() {
		return importCsv;
	}
	
	public void setImportCsv(boolean importCsv) {
		this.importCsv = importCsv;
	}
	private boolean isMandatoryField(String name) {
		
		com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute a = attributesMap.get(name.trim().toLowerCase());
		if(a != null)
			return a.getMandatory();
		return false;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				
				String objectId = valueTab[0];
				String parentName = valueTab[1];
				String siteId = valueTab[2];
				String status = valueTab[3];
			
				StringBuffer message = new StringBuffer();
				StringBuffer tmpMessage = new StringBuffer();
				boolean isOk = true;
				boolean deserializationOk = true;
				List<String> attributes = new ArrayList<String>();
				
				if(valueTab.length < 4)
				{
					isOk = false;
					tmpMessage.append("Missing attributes in line : ").append(_lineNumber).append("\n");
					addError(tmpMessage.toString(), NeTypes.PASSIVENODE, _lineNumber,com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE.toString());
				}
				
				for (int i = 4; i < valueTab.length; i++)
				{
	
						if(valueTab[i] == null || valueTab[i].isEmpty())
						{
							isOk = false;
							tmpMessage.append("The attribute " + super.attribute[i].getName() + " is Mandatory. The value cannot be empty in line : ").append(_lineNumber).append("\n");
							addError(tmpMessage.toString(), NeTypes.PASSIVENODE,_lineNumber, com.nettom.ace.ucmdb.domain.model.autoimporter.Category.MANDATORY_FIELD_MISSING.toString());
						}
						
						if(attributesMap != null && attributesMap.size() > 0)
						{
							for (int j = 0; j < attribute.length; j++)
							{
								com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute a = attributesMap.get(attribute[j].getName().trim().toLowerCase());
								if(a != null)
									attribute[j].setClazz(a.getAttributeType().getEquivalentJavaClass());
								
							}
						}
						Serializable value = null;
							if(super.attribute[i].getClazz() != null)	value = pack(valueTab[i], super.attribute[i].getClazz());
						if(value == null && !(valueTab[i] == null || valueTab[i].isEmpty()))
						{
							deserializationOk = false;
							tmpMessage.append("The Attribute " + super.attribute[i].getName() + " value must be of type " + super.attribute[i].getClazz().getSimpleName() + " in line : ")
							        .append(_lineNumber).append("\n");
							addError(tmpMessage.toString(), NeTypes.PASSIVENODE, _lineNumber,com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INCOMPATIBLE_ATTRIBUTE_VALUE_WITH_ATTRIBUTE_TYPE.toString());
						}
						if(isOk && deserializationOk)
						{
							attributes.add(i - 4, valueTab[i]);
						}
				}
				
				if(objectId.isEmpty())
				{
					isOk = false;
					tmpMessage.append("Passive Node ObjectId must not be empty in line : ").append(_lineNumber).append("\n");
					addError(tmpMessage.toString(), NeTypes.PASSIVENODE, _lineNumber,com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE.toString());
				}
				if(parentName.isEmpty())
				{
					isOk = false;
					tmpMessage.append("The Passive Node's Parent Name must not be empty in line : ").append(_lineNumber).append("\n");
					addError(tmpMessage.toString(), NeTypes.PASSIVENODE,_lineNumber, com.nettom.ace.ucmdb.domain.model.autoimporter.Category.MISSING_PARENT_ELEMENT.toString());
				}
				if(siteId.isEmpty())
				{
					isOk = false;
					tmpMessage.append("The Passive Node's Site Id must not be empty in line : ").append(_lineNumber).append("\n");
					addError(tmpMessage.toString(), NeTypes.PASSIVENODE,_lineNumber, com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE.toString());
				}
				PassiveCatalog catalogBean = UcmdbServiceProvider.getInstance().getPassiveCatalogService().findPassiveCatalogByName(parentName);
				if(!parentName.isEmpty() && catalogBean == null)
				{
					isOk = false;
					tmpMessage.append("The catalog " + parentName + " in line " + _lineNumber + " doese not exist.").append("\n");
					addError("Node Instance catalog " + parentName + " is missing, please verify the name", NeTypes.PASSIVENODE,
							_lineNumber,com.nettom.ace.ucmdb.domain.model.autoimporter.Category.MISSING_PARENT_ELEMENT.toString());
				}
				Site siteBean = UcmdbServiceProvider.getInstance().getSiteService().findSiteByObjectIdAndVersionId(siteId,versionId);
				if(!siteId.isEmpty() && siteBean == null)
				{
					isOk = false;
					tmpMessage.append("The site " + siteId + " in line " + _lineNumber + " doese not exist.").append("\n");
					addError("Node Instance site object id = " + siteId + " is missing, please verify the value", NeTypes.PASSIVENODE,
							_lineNumber,com.nettom.ace.ucmdb.domain.model.autoimporter.Category.INVALID_VALUE.toString());
				}
				
				if(!isOk)
				{
					message.append(tmpMessage.toString());
					//buffer.append(message.toString());
				}
			
				try {
					List<String> node = new ArrayList<String>();
					super.attribute[0].setPropertyName(objectId);
					node.add(0, objectId);
					super.attribute[1].setPropertyName(parentName);
					node.add(1, parentName);
					super.attribute[2].setPropertyName(siteId);
					node.add(2, siteId);
					// status
					super.attribute[3].setPropertyName(status);
					node.add(3, status);
					for (int i = 0; i < attributes.size(); i++)
					{
						node.add(i + 4, attributes.get(i));
						super.attribute[i + 4].setPropertyName(attributes.get(i));
					}
					lineList.add(node);
				} catch (Exception e) {
					//addError("ucmdb.exception.passive-element.importerror", com.nettom.ace.ucmdb.domain.model.autoimporter.Category.UNKNOWN_CATEGORY, _lineNumber,
							//e.getMessage());
					e.printStackTrace();
				}
			} catch (Exception e) {
				//addError("ucmdb.exception.passive-element.importerror", com.nettom.ace.ucmdb.domain.model.autoimporter.Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				e.printStackTrace();
			}
			
		}
	}
	
	@Override
	public void endDocument() {
		StringBuffer message = new StringBuffer();
 		if(lineList.size() != 0)
		{
			com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute attribute = null;
			PassiveElementAttributeTypeValue attributeValue = null;
			String siteId = null;
			List<InvPassiveElement> nodes = new ArrayList<InvPassiveElement>();
			List<InvPassiveElement> nodesToBeSave = new ArrayList<InvPassiveElement>();
			try
			{
				for (int i = 0; i < lineList.size(); i++)
				{
					List<String> link = lineList.get(i);
					
					if(link != null)
					{
						String nodeName = link.get(0);
						String parentName = link.get(1);
						String site = link.get(2); //ObjectId
						String statusName = link.get(3); // status
						Map<String/* Attribute Name*/, String/* value*/> values = new HashMap<String, String>();
						boolean isOk = true;

						if(attributeList.size() != (link.size() - 4))
						{
							message.append("The attributes number is wrong; please verify the category attributes").append("\n");
							addError("The attributes number is wrong; please verify the category attributes", com.nettom.ace.ucmdb.domain.model.autoimporter.Category.WRONG_NUMBER_PASSIVE_ATTRIBUTES, null);
							
							
							addError(
							       "The attributes number is wrong; please verify the category attributes.\n" + " Number of attributes in the category is :"
							               + attributeList.size() + " and the number of the attributes in the XML is : " + link.size(),
							        NeTypes.PASSIVENODE, link.size(),nodeName, com.nettom.ace.ucmdb.domain.model.autoimporter.Category.WRONG_NUMBER_PASSIVE_ATTRIBUTES.toString());
							continue;
						}
						for (int j = 4; j < link.size(); j++)
						{
							if(importCsv)
							{
								values.put(super.attribute[j].getName(), link.get(j));
							}
							else
							{
								values.put(super.attribute[j].getName(), super.attribute[j].getPropertyName());
							}
						}
						
						int start = link.size() - 4;
						int end = attributeList.size()
						        - (super.attribute.length - 4 /* Minus one is for the ObjectID, parentName, SiteObjectID which does not figure on the passive category attributes*/);
						//						if(end > 0) {
						//							List<com.mobinets.nps.model.network.passiveelement.Attribute> allAttributes = new ArrayList<com.mobinets.nps.model.network.passiveelement.Attribute>();
						//							allAttributes.addAll(passiveCategory.getAttributeList());
						//							allAttributes.removeAll(attributeList);
						//							Collections.sort(allAttributes, new Comparator<com.mobinets.nps.model.network.passiveelement.Attribute>() {
						//								@Override
						//								public int compare(
						//										com.mobinets.nps.model.network.passiveelement.Attribute o1,
						//										com.mobinets.nps.model.network.passiveelement.Attribute o2) {
						//									if(o1 !=null && o2 !=null) {
						//										return o1.getName().compareTo(o2.getName());
						//									}
						//									return -9000;
						//								}
						//							});
						//							for(int index = start; index < end; index++) {
						//								//get all the attribute which does not figure on the XML
						//								values.put(allAttributes.get(index).getName(), serialize(null));
						//							}
						//						}
						Category categoryBean = null;
						InvPassiveElement passiveNodeElement = null;
						
						InvPassiveElement pcb = null;
						
						categoryBean = UcmdbServiceProvider.getInstance().getCategoryService().findCategoryByNameAndType(category.getName(), CategoryType.NODE);
						if(categoryBean == null)
						{
							//don't add if the category is not found
							message.append("Node Instance " + nodeName + "is duplicated please verify the name").append("\n");
							addError("Node Instance " + nodeName + "is duplicated please verify the name", NeTypes.PASSIVENODE,0,
									com.nettom.ace.ucmdb.domain.model.autoimporter.Category.MISSING_PASSIVE_CATEGORY.toString());
							continue;
						}
						//Search inside the list before searching into the memory for already processed Catalog Beans
						for (InvPassiveElement cbf : nodes)
						{
							if(cbf.getName().equals(nodeName))
							{
								pcb = cbf;
								break;
							}
						}
						//Searching into the memory for new Catalog Beans
						if(pcb == null)
						{
							pcb = UcmdbServiceProvider.getInstance().getInvPassiveElementService().findByNameAndVersionId(nodeName, versionId);
							//Create new one if not found
							if(pcb == null)
							{
								Site siteBean = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(site, versionId);
								PassiveElementStatus nodeStatus = passiveElementStatusMap.get(statusName);
								//								pcb = new PassiveNode();
								passiveNodeElement = new InvPassiveElement();
								passiveNodeElement.setName(nodeName);
								passiveNodeElement.setPassiveElementStatus(nodeStatus.getId());
								passiveNodeElement.setCategoryId(categoryBean.getId());
								pcb = passiveNodeElement;//.setNptView(node);
								pcb.setCategoryId(categoryBean.getId());
								PassiveCatalog catalogBean = UcmdbServiceProvider.getInstance().getPassiveCatalogService()
										.findPassiveCatalogByName(parentName);
								
								if(catalogBean != null)
								{
									pcb.setVertexParent(catalogBean.getId());
									passiveNodeElement.setVertexParent(catalogBean.getId());
								}
								else
								{
									continue;
								}
								if(siteBean != null)
								{
									siteId = siteBean.getID_NPT();
									passiveNodeElement.setSiteId(siteId);
									pcb.setSiteId(siteBean.getId());
								}
								else
								{
									continue;
								}
								for (String attributeName : values.keySet())
								{
									String categoryId = category.getId();
									attribute = UcmdbServiceProvider.getInstance().getAttributeService().getAttributeByCategoryIdAndName(categoryId,attributeName);
	
									attributeValue = new PassiveElementAttributeTypeValue();
									PassiveElementAttributeTypeValuePK passiveElementAttributeTypeValue = new PassiveElementAttributeTypeValuePK();
									passiveElementAttributeTypeValue.setAttribute(attribute.getId());
									passiveElementAttributeTypeValue.setElement(passiveNodeElement.getId());
									attributeValue.setId(passiveElementAttributeTypeValue);
									
									attributeValue.setValue(serialize(pack(values.get(attributeName), attribute.getAttributeType().getEquivalentJavaClass())));
								
									pcb.getAttributes().add(attributeValue);
								}
								if(!nodes.contains(pcb))
								{
									nodes.add(pcb);
								}
								else
								{
									continue;
								}
							}
							else
							{
								//Start the edit
								Site siteBean = UcmdbServiceProvider.getInstance().getSiteService().findSiteByObjectId(versionId, site);
								PassiveElementStatus nodeStatus = passiveElementStatusMap.get(statusName);
								PassiveCatalog catalogBean = UcmdbServiceProvider.getInstance().getPassiveCatalogService().findPassiveCatalogByName(parentName);
								if(catalogBean == null)
								{
									continue;
								}
								if(siteBean == null)
								{
									continue;
								}
								pcb.setSiteId(siteBean.getId());
								pcb.setVertexParent(catalogBean.getId());
								if(nodeStatus != null)
								pcb.setPassiveElementStatus(nodeStatus.getId());
								List<PassiveElementAttributeTypeValue> passiveElementAttributeTypeValues = UcmdbServiceProvider.getInstance()
										.getPassiveElementAttributeTypeValueService().findPassiveElementAttributeTypeValueByElement(invPassiveElement.getId());
								Map<String, String> passiveNodeAttributes = new HashMap<String, String>();
								
								Map<String, PassiveElementAttributeTypeValue> elementAttributesByIds = passiveElementAttributeTypeValues
									    .stream()
									    
									    .collect(Collectors.toMap(
									        val -> val.getId().getAttribute(), 
									        Function.identity() 
									    ));

								for (PassiveElementAttributeTypeValue val : passiveElementAttributeTypeValues) {
								    if (val != null && val.getId() != null && val.getId().getAttribute() != null) {
								        String attributeName = val.getId().getAttribute();
								        passiveNodeAttributes.put(attributeName, val.getValue());
								    }
								}


								for (String attributeName : values.keySet())
								{							
									if(passiveNodeAttributes.containsKey(attributeName)){
										attribute = UcmdbServiceProvider.getInstance().getAttributeService().getAttributeByCategoryIdAndName(category.getId(),attributeName);
										attributeValue = elementAttributesByIds.get(attribute.getId());
												
									}
									else {
										attribute = UcmdbServiceProvider.getInstance().getAttributeService().getAttributeByCategoryIdAndName(category.getId(),attributeName);
										if(attribute!=null){
											attributeValue = new PassiveElementAttributeTypeValue();
											PassiveElementAttributeTypeValuePK id = new PassiveElementAttributeTypeValuePK();
											id.setAttribute(attribute.getId());
											if(passiveNodeElement != null) id.setElement(passiveNodeElement.getId());
											attributeValue.setId(id);
										}
										else{
											String warning = "Attribute "+attributeName+" is not defined for Category "+attribute;
											buffer.append(warning.toString()).append("\n");
											addError(warning.toString(), NeTypes.PASSIVENODE,0, com.nettom.ace.ucmdb.domain.model.autoimporter.Category.UNKNOWN_CATEGORY.toString());
											continue;

										}
										
									}

									String value = values.get(attribute.getName());
									attributeValue.getId().setAttribute(attribute.getId());
									attributeValue.setValue(serialize(pack(value, attribute.getAttributeType().getEquivalentJavaClass())));
									pcb.getAttributes().add(attributeValue);
								}
								
								if(!nodesToBeSave.contains(pcb))
								{
									nodesToBeSave.add(pcb);
								}
								else
								{
									continue;
								}
							}
						}
					}
				}
				nodesToBeSave.addAll(nodes);
				
				
				for (InvPassiveElement cb : nodesToBeSave)
				{
					UcmdbServiceProvider.getInstance().getInvPassiveElementService().savePassiveNode(cb,versionId);
				}
			 
					
			}
			catch(Exception e)
			{
				//addError("ucmdb.exception.passive-element.importerror", com.nettom.ace.ucmdb.domain.model.autoimporter.Category.UNKNOWN_CATEGORY, e.getMessage());
				e.printStackTrace();
			}
		}
		
		if(!getErrorList().isEmpty() && getErrorList().size() > 0)
		{
			ucmdbErrorImportLineService.saveAll(getErrorList());
		}
	}
	
	private static Serializable pack(String value, Class<?> clazz) {
		String message = "";
		try
		{
			if(clazz.equals(Integer.class))
			{
				if(value.isEmpty())
				{
					return 0;
				}
				return Integer.parseInt(value);
			}
			else if(clazz.equals(Long.class))
			{
				if(value.isEmpty())
				{
					return 0;
				}
				return Long.parseLong(value);
			}
			else if(clazz.equals(Double.class))
			{
				if(value.isEmpty())
				{
					return 0;
				}
				return Double.parseDouble(value);
			}
			else if(clazz.equals(Float.class))
			{
				if(value.isEmpty())
				{
					return 0;
				}
				return Float.parseFloat(value);
			}
			else if(clazz.equals(Boolean.class))
			{
				if(value.isEmpty())
				{
					return false;
				}
				return Boolean.parseBoolean(value);
			}
			else if(clazz.equals(String.class))
			{
				return value;
			}
			else if(clazz.equals(Date.class))
			{
				if(value.isEmpty())
				{
					return null;
				}
				SimpleDateFormat sdf = new SimpleDateFormat(usedDateFormat);
				Date date = null;
				message = " .Required date format is " + usedDateFormat;
				date = sdf.parse(value);
				return date;
			}
		}
		catch(Exception ex)
		{
			String errroMessage = "The supplied value " + value + " cannot be converted to the attribute type " + clazz.getSimpleName() + message + "\n";
			//addError(errroMessage, NeTypes.PASSIVENODE, com.nettom.ace.ucmdb.domain.model.autoimporter.Category.CONVERSION_ERROR);
			buffer.append(errroMessage);
			return null;
		}
		
		String errroMessage = "The supplied value " + value + " cannot be converted to the attribute type " + clazz.getSimpleName() + message + "\n";
		//ErrorHandler.getInstance().addImportError(errroMessage, PASSIVENODE, com.mobinets.nep.model.autoimporter.Category.CONVERSION_ERROR);
		buffer.append(errroMessage);
		return null;
		
	}
	

	
	public static String serialize(Serializable o) {
		byte[] bytes = SerializationUtils.serialize(o);
		String s = Base64.encodeBase64String(bytes);
		return s;
	}
	
}
