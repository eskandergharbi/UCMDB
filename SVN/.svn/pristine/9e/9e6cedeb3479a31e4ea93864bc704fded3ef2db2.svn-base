package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.QPointTemplateElements;
import com.nettom.ace.ucmdb.domain.repository.version.PointTemplateElementsRepository;

@Service
public class PointTemplateElementsService extends UcmdbGenericEntityService<PointTemplateElements, String, PointTemplateElementsRepository>{

	public List<PointTemplateElements> findByPointTemplate(String pointTemplate) {

		return getRepository().findByPointTemplate(pointTemplate);
	}

	@Transactional
	public void deleteRelatedPointTemplateElements(String elementId) {
		List<PointTemplateElements>  elements=findAnyMatching(QPointTemplateElements.pointTemplateElements.elementId.eq(elementId));
		for (PointTemplateElements pointTemplateElements : elements) {
			delete(pointTemplateElements);
		}
		
	}

}
