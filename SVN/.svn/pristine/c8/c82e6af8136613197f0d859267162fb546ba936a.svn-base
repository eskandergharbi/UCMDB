package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvPassiveElement;
import com.nettom.ace.ucmdb.domain.repository.view.InvPassiveElementRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvPassiveElementService
extends UcmdbGenericEntityService<InvPassiveElement, String, InvPassiveElementRepository> {

	public InvPassiveElement findByNameAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByNameAndVersionId(editedelementId, selectedVersionId);
	}

	public List<InvPassiveElement> findPassiveNodeByCategoryName(String name, String versionId) {
		return getRepository().findByCategoryNameAndVersionIdAndDtype(name, versionId, "PassiveNode");
	}

	public List<InvPassiveElement> findPassiveCatalogByCategoryName(String name, String versionId) {
		return getRepository().findByCategoryNameAndVersionIdAndDtype(name, versionId, "PassiveCatalog");
	}

	public List<InvPassiveElement> findPassiveCatalogByCategory(String id) {
		return getRepository().findByCategoryIdAndDtype(id, "PassiveCatalog");
	}

	public List<InvPassiveElement> findByPassiveCatalog(String id) {
		return getRepository().findByVertexParentAndDtype(id, "PassiveNode");
	}

	public InvPassiveElement findCatalogByName(String editedelementId) {
		return getRepository().findByNameAndDtype(editedelementId, "PassiveCatalog");
	}

	public InvPassiveElement findById(String editedelementId) {
		return getRepository().findById(editedelementId).orElse(null);
	}
	
	public InvPassiveElement findPassiveElementByCategoryNameAndCategoryId(String categoryName,String categoryId) {
		return findAnyMatching(
				QInvPassiveElement.invPassiveElement.categoryName.eq(categoryName)
				.and(QInvPassiveElement.invPassiveElement.categoryId.eq(categoryId))
		)
		.stream()
		.findFirst()
		.orElse(null);
	}
	
	@Transactional
	public InvPassiveElement savePassiveCatalog(InvPassiveElement entity, String versionId) {
		try {
			UcmdbServiceProvider.getInstance().getPassiveCatalogService().savePassiveCatalog(entity, versionId);
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		return entity;
	}
	
	@Transactional
	public InvPassiveElement savePassiveNode(InvPassiveElement entity, String versionId) throws UcmdbException {

		UcmdbServiceProvider.getInstance().getPassiveElementService().savePassiveElement(entity, versionId);

		return entity;
	}
}
