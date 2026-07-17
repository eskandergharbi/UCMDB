package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveNodeAttribute;
import com.nettom.ace.ucmdb.domain.repository.view.InvPassiveNodeAttributeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveElementAttributeTypeValueService;

@Service
public class InvPassiveNodeAttributeService extends UcmdbGenericEntityService<InvPassiveNodeAttribute, String, InvPassiveNodeAttributeRepository> {

	@Autowired
	private PassiveElementAttributeTypeValueService passiveElementAttributeTypeValueService;
	public List<InvPassiveNodeAttribute> findByPassiveNodeId(String id) {
		return getRepository().findByVertex(id);
	}

	public void updatePassiveElementAttributes(List<InvPassiveNodeAttribute> invPassiveNodeAtts) {
		passiveElementAttributeTypeValueService.updatePassiveElementAttributes(invPassiveNodeAtts);

	}

}
