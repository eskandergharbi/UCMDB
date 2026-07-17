package com.nettom.ace.ucmdb.domain.service.networkservice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.model.networkservice.QNetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.repository.networkservice.NetworkServiceInfoRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class NetworkServiceInfoService extends UcmdbGenericEntityService<NetworkServiceInfo, String, NetworkServiceInfoRepository>{
	
	@Transactional
	public NetworkServiceInfo _saveNetworkService(NetworkServiceInfo networkServiceInfo) throws UcmdbException {
		try{
			_validateNetworkService(networkServiceInfo);
			if(networkServiceInfo.getId()==null)
			networkServiceInfo.setId(getIdStatic());
			else
			{
				if(countAnyMatching(QNetworkServiceInfo.networkServiceInfo.id.eq(networkServiceInfo.getId()))==0){
					throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.doesnotexist", "NetworkServiceInfo"));
				}
			}
			if(networkServiceInfo.getIsDeleted()==null)
			networkServiceInfo.setIsDeleted(false);
			_validateNetworkServiceUniqueness(networkServiceInfo);
			networkServiceInfo.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
			networkServiceInfo=save(networkServiceInfo);
			return networkServiceInfo;
		}catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.saving", "NetworkServiceInfo")+ e.getMessage());
		}
	}
	
	private void _validateNetworkServiceUniqueness(NetworkServiceInfo networkServiceInfo) throws UcmdbException {
		
		List<NetworkServiceInfo> existingNetworkService= findAnyMatching(QNetworkServiceInfo.networkServiceInfo.serviceName.equalsIgnoreCase(networkServiceInfo.getServiceName()).and(QNetworkServiceInfo.networkServiceInfo.isDeleted.eq(false)));
		if(existingNetworkService.size() >0 && existingNetworkService.get(0).getId()!=null && !existingNetworkService.get(0).getId().equalsIgnoreCase(networkServiceInfo.getId()))
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.duplicate", "Service Name\n"));	
	}
	
	private void _validateNetworkService(NetworkServiceInfo networkServiceInfo) throws UcmdbException {
		if(networkServiceInfo==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Network Service"));

		if(networkServiceInfo.getTechnology()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Technology"));		

		if(networkServiceInfo.getServiceName()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Service Name"));		

		if(networkServiceInfo.getServiceTypeId()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Service Type"));		

		if(networkServiceInfo.getBandwidthId()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Bandwidth"));		
	}
	
	public void _deleteNetworkServices(List<NetworkServiceInfo> networkServiceInfos) throws UcmdbException{
		try{
			if(networkServiceInfos==null || networkServiceInfos.isEmpty())
				throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "networkServices"));
			
			LocalDateTime deletionDate=LocalDateTime.now();
			String deletedBy= AuthenticationUtils.getUserName();
			List<NetworkServiceInfo> tobeDeletes = new ArrayList<NetworkServiceInfo>();
			for (NetworkServiceInfo networkServiceInfo : networkServiceInfos) {
				
				if(networkServiceInfo.getId()==null)
					throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "networkService Id "));
				networkServiceInfo = loadById(networkServiceInfo.getId());
				networkServiceInfo.setIsDeleted(true);
				networkServiceInfo.setDeletionDate(deletionDate);
				networkServiceInfo.setDeletedBy(deletedBy);
				tobeDeletes.add(networkServiceInfo);
			}
			 saveAll(tobeDeletes);
		}catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.deleting", "NetworkServices")+ e.getMessage());
		}
	}

}
