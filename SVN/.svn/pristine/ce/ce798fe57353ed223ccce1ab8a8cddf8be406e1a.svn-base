package com.nettom.ace.ucmdb.domain.service.networkservice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.model.networkservice.QNetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.domain.repository.networkservice.NetworkServiceTrafficPlanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.querydsl.core.types.Predicate;

@Service
public class NetworkServiceTrafficPlanService extends UcmdbGenericEntityService<NetworkServiceTrafficPlan, String, NetworkServiceTrafficPlanRepository>{

	@Transactional
	public NetworkServiceTrafficPlan _saveNetworkServiceTrafficPlan(NetworkServiceTrafficPlan networkServiceTrafficPlan) throws UcmdbException {
		try{
			
			_validateNetworkServiceTrafficPlan(networkServiceTrafficPlan,null);	
			if(networkServiceTrafficPlan.getId()==null)
			networkServiceTrafficPlan.setId(getIdStatic());
			else
			{
				if(countAnyMatching(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.id.eq(networkServiceTrafficPlan.getId()))!=1)
				{
					throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.doesnotexist", "NetworkServiceTrafficPlan"));
					
				}
			}
			if(networkServiceTrafficPlan.getIsDeleted()==null)
				networkServiceTrafficPlan.setIsDeleted(false);
			_validateNetworkServiceTrafficPlanUniqueness(networkServiceTrafficPlan);		
			networkServiceTrafficPlan.setFollowedAttributes(AuthenticationUtils.getUserName(),LocalDateTime.now());		
			save(networkServiceTrafficPlan);
			return networkServiceTrafficPlan;
		}catch (Exception e) {
			e.printStackTrace();
			throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.saving", "NetworkServiceTrafficPlan")+ e.getMessage());
		}
	}
	
	public void _deleteNetworkServiceTrafficPlans(List<NetworkServiceTrafficPlan> networkServiceTrafficPlans) throws UcmdbException{
		try{
			if(networkServiceTrafficPlans==null || networkServiceTrafficPlans.isEmpty())
				throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "networkServiceTrafficPlans"));
			
			LocalDateTime deletionDate=LocalDateTime.now();
			String deletedBy= AuthenticationUtils.getUserName();
			List<NetworkServiceTrafficPlan> tobeDeletes = new ArrayList<NetworkServiceTrafficPlan>();
			for (NetworkServiceTrafficPlan networkServiceTrafficPlan : networkServiceTrafficPlans) {
				
				if(networkServiceTrafficPlan.getId()==null)
					throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "networkServiceTrafficPlan Id "));
				
				networkServiceTrafficPlan = loadById(networkServiceTrafficPlan.getId());
				networkServiceTrafficPlan.setIsDeleted(true);
				networkServiceTrafficPlan.setDeletionDate(deletionDate);
				networkServiceTrafficPlan.setDeletedBy(deletedBy);
				tobeDeletes.add(networkServiceTrafficPlan);
			}
			saveAll(tobeDeletes);
		}catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.deleting", "NetworkServiceTrafficPlans")+ e.getMessage());
		}
	}
	private void _validateNetworkServiceTrafficPlanUniqueness(NetworkServiceTrafficPlan networkServiceTrafficPlan)throws UcmdbException{


		NetworkServiceTrafficPlan existingaEndTrafficPlan=null; 
		Predicate aEndpredicate =null;

		// if(networkServiceTrafficPlan.getaEndNeType().equals(networkServiceTrafficPlan.getzEndNeType()) 
		//	&& networkServiceTrafficPlan.getaEndNeId().equals(networkServiceTrafficPlan.getzEndNeId()))
		//	throw new NptException(I18nManager.getText("exception.serviceprovisioning.anode.znode.different"));
		
		if(NetworkServiceTechnology.IP.equals(networkServiceTrafficPlan.getNetworkServiceTechnology())){
			if(networkServiceTrafficPlan.getaEndNeId()!=null && networkServiceTrafficPlan.getaEndPortKey()!=null){
				aEndpredicate = QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndNeId.eq(networkServiceTrafficPlan.getaEndNeId()).
						and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.isDeleted.eq(false)).
						and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndPortKey.equalsIgnoreCase(networkServiceTrafficPlan.getaEndPortKey()));
			}
		}

		if(NetworkServiceTechnology.SDH.equals(networkServiceTrafficPlan.getNetworkServiceTechnology()) || 
				NetworkServiceTechnology.SDH_HP.equals(networkServiceTrafficPlan.getNetworkServiceTechnology())){
			if(networkServiceTrafficPlan.getaEndNeId()!=null && networkServiceTrafficPlan.getaEndTribNoKey()!=null){
				if(NodeInterfaceType.E1.equals(networkServiceTrafficPlan.getaEndTribNoInterfaceType())){
					aEndpredicate = QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndNeId.eq(networkServiceTrafficPlan.getaEndNeId()).
							and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.isDeleted.eq(false)).
							and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndTribNoKey.equalsIgnoreCase(networkServiceTrafficPlan.getaEndTribNoKey()));
				}else
					if(networkServiceTrafficPlan.getaEndKlm()!=null){
						aEndpredicate = QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndNeId.eq(networkServiceTrafficPlan.getaEndNeId()).
								and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndTribNoKey.equalsIgnoreCase(networkServiceTrafficPlan.getaEndTribNoKey())).
								and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.isDeleted.eq(false)).
								and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndKlm.equalsIgnoreCase(networkServiceTrafficPlan.getaEndKlm()));
					}
			}
		}

		if(aEndpredicate!=null){
			existingaEndTrafficPlan = (NetworkServiceTrafficPlan) findAnyMatching(aEndpredicate).stream().findAny().orElse(null);
		}

		if(existingaEndTrafficPlan!=null && !existingaEndTrafficPlan.getId().equalsIgnoreCase(networkServiceTrafficPlan.getId())){
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.duplicate", "aEnd NE and IN port and Tributary"));	
		}
		
		
		NetworkServiceTrafficPlan existingzEndTrafficPlan=null; 
		Predicate zEndpredicate =null;

		if(NetworkServiceTechnology.IP.equals(networkServiceTrafficPlan.getNetworkServiceTechnology())){
			if(networkServiceTrafficPlan.getzEndNeId()!=null && networkServiceTrafficPlan.getzEndPortKey()!=null){
				zEndpredicate = QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndNeId.eq(networkServiceTrafficPlan.getzEndNeId()).
						and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.isDeleted.eq(false)).
						and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndPortKey.equalsIgnoreCase(networkServiceTrafficPlan.getzEndPortKey()));
			}
		}

		if(NetworkServiceTechnology.SDH.equals(networkServiceTrafficPlan.getNetworkServiceTechnology()) || 
				NetworkServiceTechnology.SDH_HP.equals(networkServiceTrafficPlan.getNetworkServiceTechnology())){
			if(networkServiceTrafficPlan.getzEndNeId()!=null && networkServiceTrafficPlan.getzEndTribNoKey()!=null){
				if(NodeInterfaceType.E1.equals(networkServiceTrafficPlan.getzEndTribNoInterfaceType())){
					zEndpredicate = QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndNeId.eq(networkServiceTrafficPlan.getzEndNeId()).
							and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.isDeleted.eq(false)).
							and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndTribNoKey.equalsIgnoreCase(networkServiceTrafficPlan.getzEndTribNoKey()));
				}else
					if(networkServiceTrafficPlan.getzEndKlm()!=null){
						zEndpredicate = QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndNeId.eq(networkServiceTrafficPlan.getzEndNeId()).
								and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndTribNoKey.equalsIgnoreCase(networkServiceTrafficPlan.getzEndTribNoKey())).
								and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.isDeleted.eq(false)).
								and(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndKlm.equalsIgnoreCase(networkServiceTrafficPlan.getzEndKlm()));
					}
			}
		}

		if(zEndpredicate!=null){
			existingzEndTrafficPlan = (NetworkServiceTrafficPlan) findAnyMatching(zEndpredicate).stream().findFirst().orElse(null);
		}

		if(existingzEndTrafficPlan!=null && !existingzEndTrafficPlan.getId().equalsIgnoreCase(networkServiceTrafficPlan.getId())){
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.duplicate", "zEnd NE and IN port and Tributary"));	
		}

	}
	
	
	private void _validateNetworkServiceTrafficPlan(NetworkServiceTrafficPlan networkServiceTrafficPlan,NetStatus status) throws UcmdbException {

		if(networkServiceTrafficPlan==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Network Service Traffic Plan"));

		if(networkServiceTrafficPlan.getNetworkServiceTechnology()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Technology"));
		if(status==null || !InvNetworkServiceProvisionning.CANCELED_NET_STATUS.equalsIgnoreCase(status.getName())){
			if(networkServiceTrafficPlan.getaEndNeId()==null || networkServiceTrafficPlan.getaEndNeType()==null )
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "A End Ne"));		

			if(networkServiceTrafficPlan.getzEndNeId()==null || networkServiceTrafficPlan.getzEndNeType()==null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Z End Ne"));
		}

	}
}
