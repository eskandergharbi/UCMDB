package com.nettom.ace.ucmdb.domain.service.nodeInterfaces;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AdditionalInfoAttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QAdditionalInfoAttributeType;
import com.nettom.ace.ucmdb.domain.repository.nodeinterfaces.AdditionalInfoAttributeTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class AdditionalInfoAttributeTypeService
		extends UcmdbGenericEntityService<AdditionalInfoAttributeType, String, AdditionalInfoAttributeTypeRepository> {

	public Set<PossibleNodeType> getAttachedElements(String attributeId) {
		Set<PossibleNodeType> elementTypes = new HashSet<PossibleNodeType>();
		for (AdditionalInfoAttributeType t : findAnyMatching(
				QAdditionalInfoAttributeType.additionalInfoAttributeType.attribute.eq(attributeId))) {
			elementTypes.add(t.getElementType());
			elementTypes.addAll(t.getElementType().getEquivalents());
		}
		return elementTypes;
	}

	public Map<String, Map<String, String>> getAdditionalInfoAttributesValuesByElementId(Set<String> attributes,
			String versionId) {
		Map<String,Map<String,String>> result = new HashMap<>();
		if(attributes != null){
			for(String attribute : attributes){
				result.put(attribute, getAdditionalInfoAttributeValueByElementId(attribute, versionId));
			}
		}
		return result;
	}

	public Map<String, String> getAdditionalInfoAttributeValueByElementId(String attributeName, String versionId) {
		Map<String,String> result = new HashMap<>();
		if(attributeName != null){
			return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoAttributeValueByElementId(attributeName,versionId);
			}
		return result;
	}


}