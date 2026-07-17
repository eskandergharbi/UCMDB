package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalDocument;
import com.nettom.ace.ucmdb.domain.repository.network.ElementAdditionalDocumentRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;

@Service
public class ElementAdditionalDocumentService
		extends FollowedEntityService<ElementAdditionalDocument, String, ElementAdditionalDocumentRepository> {

	public ElementAdditionalDocumentService() {
		super.getRepository();
	}
}
