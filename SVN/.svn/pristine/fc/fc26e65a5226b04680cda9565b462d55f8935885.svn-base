package com.nettom.ace.ucmdb.domain.service.networkservice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceRequest;
import com.nettom.ace.ucmdb.domain.repository.networkservice.NetworkServiceRequestRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class NetworkServiceRequestService extends UcmdbGenericEntityService<NetworkServiceRequest, String, NetworkServiceRequestRepository>{

	
	public void _validateNetworkServiceRequest(NetworkServiceRequest networkServiceRequest)  throws UcmdbException {
		if(networkServiceRequest==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Network Service Request"));

		if(networkServiceRequest.getRequestDate()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Request Date"));

		if(networkServiceRequest.getTechnology()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Technology"));
	}
	
	@Transactional
	public NetworkServiceRequest _saveNetworkServiceRequest(NetworkServiceRequest networkServiceRequest) throws UcmdbException {	
		try{
			_validateNetworkServiceRequest(networkServiceRequest);
			if(networkServiceRequest.getId()==null)
			networkServiceRequest.setId(getIdStatic());
			if(networkServiceRequest.getIsDeleted()==null)
			networkServiceRequest.setIsDeleted(false);
			networkServiceRequest.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
			save(networkServiceRequest);
			return networkServiceRequest;
		}catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.saving", "NetworkServiceRequest")+ e.getMessage());
		}
	}
	
	public void _deleteNetworkServiceRequests(List<NetworkServiceRequest> networkServiceRequests) throws UcmdbException{
		try{
			if(networkServiceRequests==null || networkServiceRequests.isEmpty())
				throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "networkServiceRequests"));
		
			LocalDateTime deletionDate= LocalDateTime.now();
			List<NetworkServiceRequest> tobeDeletes = new ArrayList<NetworkServiceRequest>();
			String deletedBy = AuthenticationUtils.getUserName();
			for (NetworkServiceRequest networkServiceRequest : networkServiceRequests) {
				
				if(networkServiceRequest.getId()==null)
					throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "networkServiceRequest Id "));
				networkServiceRequest = loadById(networkServiceRequest.getId());
				networkServiceRequest.setIsDeleted(true);
				networkServiceRequest.setDeletionDate(deletionDate);
				networkServiceRequest.setDeletedBy(deletedBy);
				tobeDeletes.add(networkServiceRequest);
			}
			 saveAll(tobeDeletes);
		}catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.deleting", "NetworkServiceRequests")+ e.getMessage());
		}
	}
}
