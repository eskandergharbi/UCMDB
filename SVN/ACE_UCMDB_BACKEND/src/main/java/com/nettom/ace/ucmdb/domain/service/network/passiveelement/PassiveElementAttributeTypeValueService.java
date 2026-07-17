package com.nettom.ace.ucmdb.domain.service.network.passiveelement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValuePK;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveElementAttributeTypeValuePK;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveNodeAttribute;
import com.nettom.ace.ucmdb.domain.repository.network.passiveelement.PassiveElementAttributeTypeValueRepository;
import com.nettom.ace.ucmdb.domain.service.AttributeService;
import com.nettom.ace.ucmdb.domain.service.PassiveElementService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
@Service
public class PassiveElementAttributeTypeValueService  extends UcmdbGenericEntityService<PassiveElementAttributeTypeValue, PassiveElementAttributeTypeValuePK, PassiveElementAttributeTypeValueRepository>{
	@Autowired
	private AttributeService attributeService;
	@Autowired
	private PassiveElementService passiveElementService;
	public void updatePassiveElementAttributes(List<InvPassiveNodeAttribute> invPassiveNodeAtts) {
		PassiveNode passiveNode = passiveElementService.loadById(invPassiveNodeAtts.get(0).getVertex());
		Map<String, PassiveElementAttributeTypeValue> serverAttributes =findAnyMatching(QPassiveElementAttributeTypeValue.passiveElementAttributeTypeValue.id.element.equalsIgnoreCase(passiveNode.getId())
				).stream().collect(Collectors.toMap(  value -> value.getId().getAttribute(),  // Key mapping function
						Function.identity()     ));
		Map<String, Attribute> categoryAttributes = new HashMap<String, Attribute>();
		Map<String, InvPassiveNodeAttribute> clientAttributes =invPassiveNodeAtts.stream()
				.collect(Collectors.toMap(  value -> value.getAttribute(),  // Key mapping function
						Function.identity()     ));
		//Add missing attribute if needed
		for (String attributeKey : clientAttributes.keySet())
		{
			if(!serverAttributes.keySet().contains(attributeKey)) {
				InvPassiveNodeAttribute curr=clientAttributes.get(attributeKey);
				PassiveElementAttributeTypeValue pav=new PassiveElementAttributeTypeValue();
				pav.setValue(curr.getValue());
				pav.getId().setAttribute(curr.getAttribute());
				pav.getId().setElement(curr.getVertex());
				serverAttributes.put(attributeKey, pav);
			}

		}
		List<Attribute>  attributes = attributeService.findAnyMatching(QAttribute.attribute.category.equalsIgnoreCase(passiveNode.getCategory())).stream().collect(Collectors.toList());
		for (Attribute attribute : attributes)
			categoryAttributes.put(attribute.getId(), attribute);

		// updated & remove saved PassiveElementAttributeTypeValue not related to category attributes: null attribute
		Iterator<Entry<String, PassiveElementAttributeTypeValue>> iter = serverAttributes.entrySet().iterator();
		while (iter.hasNext())
		{
			Entry<String, PassiveElementAttributeTypeValue> e = iter.next();
			PassiveElementAttributeTypeValue attributeTypeValue = e.getValue();
			if(attributeTypeValue.getId().getAttribute() != null)
			{
				if(categoryAttributes.containsKey(attributeTypeValue.getId().getAttribute()))
				{
					attributeTypeValue.getId().setAttribute(categoryAttributes.get(attributeTypeValue.getId().getAttribute()).getId());
					attributeTypeValue.getId().setElement(passiveNode.getId());
					attributeTypeValue.setValue(clientAttributes.get(attributeTypeValue.getId().getAttribute()).getValue());
					save(attributeTypeValue);
				}
				else
				{
					delete(attributeTypeValue);
					iter.remove();
				}
			}
			else
			{
				iter.remove();
			}
		}
	}
	
	public List<PassiveElementAttributeTypeValue> findPassiveElementAttributeTypeValueByElement(String passiveNodeId){
		return findAnyMatching(QPassiveElementAttributeTypeValue.passiveElementAttributeTypeValue.id.element.eq(passiveNodeId));
	}
	
	public PassiveElementAttributeTypeValue findPassiveElementAttributeTypeValueByVertex(String vertex) {
		return getRepository().findPassiveElementAttributeTypeValueByVertex(vertex);
	}
}

