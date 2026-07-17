package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.customer.QInvCustomer;
import com.nettom.ace.ucmdb.domain.repository.view.InvCustomerRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCustomerService extends UcmdbGenericEntityService<InvCustomer, String, InvCustomerRepository> {
	
	public InvCustomer findCustomerByNeIdAndNeTypeAndVersionId(String neId, PossibleNodeType nodeType, String versionId) {
		
		return getRepository().findCustomerByNeIdAndNeTypeAndVersionId(neId, nodeType, versionId);
	}
	
	public InvCustomer findByObjectId(String objectId) {
		return findAnyMatching(QInvCustomer.invCustomer.customerId.eq(objectId)).stream().findAny().orElse(null);
				
	}
}
