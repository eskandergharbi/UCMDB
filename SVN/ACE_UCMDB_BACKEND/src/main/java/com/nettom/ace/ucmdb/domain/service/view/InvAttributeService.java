package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvAttribute;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvAttribute;
import com.nettom.ace.ucmdb.domain.repository.view.InvAttributeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvAttributeService extends UcmdbGenericEntityService<InvAttribute, String, InvAttributeRepository>{
	
	public List<InvAttribute> findAttributeByName(String name){
		return findAnyMatching(QInvAttribute.invAttribute.name.eq(name));
	}
	public List<InvAttribute> findAttributeByCategory(String category){
		return findAnyMatching(QInvAttribute.invAttribute.category.eq(category));
	}

}
