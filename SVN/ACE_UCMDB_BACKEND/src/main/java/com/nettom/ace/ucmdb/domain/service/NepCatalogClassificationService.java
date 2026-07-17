package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.association.customitemcode.NepCatalogClassification;
import com.nettom.ace.ucmdb.domain.model.catalog.association.customitemcode.QNepCatalogClassification;
import com.nettom.ace.ucmdb.domain.repository.version.NepCatalogClassificationRepository;

@Service
public class NepCatalogClassificationService
		extends UcmdbGenericEntityService<NepCatalogClassification, String, NepCatalogClassificationRepository> {

	public NepCatalogClassification getNepCatalogClassificationByCategoryId(Integer categoryId) throws UcmdbException {
		if (categoryId == null)
			throw new UcmdbException(I18nManager.getTextParam("general.exception.missing.input", "Category Id"));

		return findAnyMatching(QNepCatalogClassification.nepCatalogClassification.categoryId.eq(categoryId)).stream()
				.findFirst().orElseThrow(() -> new UcmdbException(
						"No Catalog Classification with categoryId '" + categoryId + "' is found!"));
	}

}
