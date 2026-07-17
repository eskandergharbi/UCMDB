package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.dwdm.LinePropertiesTemplateElements;
import com.nettom.ace.ucmdb.domain.repository.dwdm.LinePropertiesTemplateElementsRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class LinePropertiesTemplateElementsService extends UcmdbGenericEntityService<LinePropertiesTemplateElements, String, LinePropertiesTemplateElementsRepository>{

	List<LinePropertiesTemplateElements> findLinePropertiesTemplateElementsByElementId(String elementId){
		return getRepository().findLinePropertiesTemplateElementsByElementId(elementId);
	}
	@Transactional
	public void deleteRelatedLineTemplates(String linePropertiesTemplateElementsId) {
		
		List<LinePropertiesTemplateElements> linePropertiesTemplateElements =  findLinePropertiesTemplateElementsByElementId(linePropertiesTemplateElementsId);
		if(linePropertiesTemplateElements != null)
		{
			for (LinePropertiesTemplateElements o : linePropertiesTemplateElements)
			{
				if(o.getElementId().equals(linePropertiesTemplateElementsId))
				{
					//getDeletePersister().addLinePropertiesTemplateElements(o);
					//getNetworkRegistry().getLinePropertiesTemplateElementsRepository().delete(o);
					delete(o);
					break;
					
				}
			}
		}
		
	}

}
