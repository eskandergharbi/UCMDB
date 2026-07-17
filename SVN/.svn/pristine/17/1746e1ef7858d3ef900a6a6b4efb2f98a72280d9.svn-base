package com.nettom.ace.ucmdb.domain.service.common;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dao.customer.NepLongIdGenerator;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.QFixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.repository.FixedLineDataServiceProfileRepository;
import com.nettom.ace.ucmdb.domain.service.IdGeneratorService;
import com.nettom.ace.ucmdb.domain.service.SubscriberService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class FixedLineDataServiceProfileService
		extends UcmdbGenericEntityService<FixedLineDataServiceProfile, String, FixedLineDataServiceProfileRepository> {

	@Autowired
	private IdGeneratorService idGeneratorService;
	@Autowired
	private SubscriberService subscriberService;
	
	public FixedLineDataServiceProfile findByObjectId(String objectId) {
		return findAnyMatching(QFixedLineDataServiceProfile.fixedLineDataServiceProfile.id.eq(objectId)).stream().findAny().orElse(null);
	}
	

	@Transactional
	public void deleteFixedLineDataServiceProfile(Set<String> ids) throws UcmdbException{

		List<Subscriber> transferredCustomerServices = new ArrayList<>();
		Set<String> dataServiceIdsToDelete = new HashSet<>();
		String error = "";
		for (String id : ids)
		{
			try
			{
				transferredCustomerServices = subscriberService.getSubscribersByServiceProfile(id);
			}
			catch(Exception e)
			{
				throw new UcmdbException(e.getMessage());
			}
			
			if(transferredCustomerServices.isEmpty())
				dataServiceIdsToDelete.add(id);
			else
			{
				FixedLineDataServiceProfile serviceProfile = loadById(id);
				error = error + " " + serviceProfile.getProfileName();
			}
		}
		
		if(dataServiceIdsToDelete.size() > 0)
			for(String idToDelete : dataServiceIdsToDelete)
				deleteById(idToDelete);
		if(error != null && !error.isEmpty())
			throw new UcmdbException("The service Profile " + error + "  cannot be deleted, already in use");
		
	}
	
	@Transactional
	@Override
	public FixedLineDataServiceProfile save(FixedLineDataServiceProfile fixedLineDataServiceProfile) {
		
		 
			FixedLineDataServiceProfile serviceProfile = null;
			if (fixedLineDataServiceProfile.getId() != null) {
				serviceProfile = loadById(fixedLineDataServiceProfile.getId());

				if (serviceProfile == null) {
					throw new NoElementFoundException(
							UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "FixedLineDataServiceProfile"));
				}
			} else {
				serviceProfile = new FixedLineDataServiceProfile();
				serviceProfile.setId(getIdStatic());
				try {
					_setGeneratedProfileId(fixedLineDataServiceProfile);
				} catch (UcmdbException e) {
					e.printStackTrace();
				}
			}
	 
		    try {
				_validateFixedLineDataServiceProfileFields(fixedLineDataServiceProfile);
			} catch (UcmdbException e1) {
				throw new RuntimeException(e1.getMessage());
			}
			 
			FixedLineDataServiceProfile existingProfileName = findByProfileName(fixedLineDataServiceProfile.getProfileName());
			
			if(existingProfileName != null && !existingProfileName.getId().equals(fixedLineDataServiceProfile.getId())) {
				UcmdbException e = new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.duplicate", fixedLineDataServiceProfile.getKey()));
				e.setCat(Category.UNDEFINED_TYPE);
			}
			
			String existingIdByName = null;
			if(existingProfileName != null)
			{
				existingIdByName = existingProfileName.getId();
			}
			FixedLineDataServiceProfile fixedLineDataServiceProfileExistingKey = getRepository().findByKey(fixedLineDataServiceProfile.getKey());
			String idKey = null;
			
			if(fixedLineDataServiceProfileExistingKey != null) {
				idKey = fixedLineDataServiceProfileExistingKey.getId();
			}
			try {
				_validateFixedLineDataServiceProfileUniqueness(fixedLineDataServiceProfile.getId(),existingIdByName,idKey);
			} catch (UcmdbException e) {
				throw new RuntimeException(e.getMessage());
			}
			serviceProfile.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
			serviceProfile.setProfileName(fixedLineDataServiceProfile.getProfileName());
			serviceProfile.setProfileType(fixedLineDataServiceProfile.getProfileType());
			
			serviceProfile.setDownstreamMinimumRate(fixedLineDataServiceProfile.getDownstreamMinimumRate());
			serviceProfile.setDownstreamMaximumRate(fixedLineDataServiceProfile.getDownstreamMaximumRate());
			serviceProfile.setUpstreamMinimumRate(fixedLineDataServiceProfile.getUpstreamMinimumRate());
			serviceProfile.setUpstreamMaximumRate(fixedLineDataServiceProfile.getUpstreamMaximumRate());
		
			serviceProfile.setCirUnlimited(fixedLineDataServiceProfile.getCirUnlimited() == null ? false : fixedLineDataServiceProfile.getCirUnlimited());
			serviceProfile.setCbsUnlimited(fixedLineDataServiceProfile.getCbsUnlimited() == null ? false : fixedLineDataServiceProfile.getCbsUnlimited());
			serviceProfile.setPirUnlimited(fixedLineDataServiceProfile.getPirUnlimited() == null ? false : fixedLineDataServiceProfile.getPirUnlimited());
			serviceProfile.setPbsUnlimited(fixedLineDataServiceProfile.getPbsUnlimited() == null ? false : fixedLineDataServiceProfile.getPbsUnlimited());
			
			serviceProfile.setIsStandard(fixedLineDataServiceProfile.getIsStandard());
			serviceProfile.setDescription(fixedLineDataServiceProfile.getDescription());
	 		serviceProfile.setNetStatus(fixedLineDataServiceProfile.getNetStatus());
			serviceProfile.setStartDate(fixedLineDataServiceProfile.getInsertdate());
			serviceProfile.setEndDate(LocalDateTime.now());
			//serviceProfile.setDisabled(false);
			super.save(serviceProfile);
			return serviceProfile;
		
	}
	
	@Transactional
	public void deactiveFixedLineDataServiceProfile(FixedLineDataServiceProfile fixedLineDataServiceProfile) throws UcmdbException{
		
		FixedLineDataServiceProfile serviceProfile = null;
		if (fixedLineDataServiceProfile.getId() != null) {
			serviceProfile = loadById(fixedLineDataServiceProfile.getId());

			if (serviceProfile == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "FixedLineDataServiceProfile"));
			}
		} 
		serviceProfile.setDisabled(true);
		save(serviceProfile);
	}
	public void _validateFixedLineDataServiceProfileUniqueness(String id, String existingProfileName, String existingKey) throws UcmdbException {
		// if(existingProfileName!=null && !fixedLineDataServiceProfile.getId().equalsIgnoreCase(existingProfileName)){
		// throw new NptException(I18nManager.getTextParam("general.exception.duplicate", fixedLineDataServiceProfile.getProfileName()));
		// }
		
		if(existingKey != null && !id.equals(existingKey))
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.duplicate",existingProfileName));
		}
	}
	private FixedLineDataServiceProfile findByProfileName(String profileName) {
		if(profileName == null) return null;
		return findAnyMatching(QFixedLineDataServiceProfile.fixedLineDataServiceProfile.profileName.eq(profileName)).stream().findAny().orElse(null);
	}
	
	private void _validateFixedLineDataServiceProfileFields(FixedLineDataServiceProfile fixedLineDataServiceProfile) throws UcmdbException {
		
		if(fixedLineDataServiceProfile == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Fixed Line Data Service Profile"));
		
		if(fixedLineDataServiceProfile.getProfileType().toString() == null)
			throw new UcmdbException(fixedLineDataServiceProfile.getProfileType() + " " + UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Profile Type"));
		
		if(fixedLineDataServiceProfile.getDownstreamMinimumRate() == null && (fixedLineDataServiceProfile.getCirUnlimited() == null || !fixedLineDataServiceProfile.getCirUnlimited()))
			throw new UcmdbException(fixedLineDataServiceProfile.getDownstreamMinimumRate() + " " + UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "DownStream Minumum Rate"));
		
		if(fixedLineDataServiceProfile.getDownstreamMaximumRate() == null && (fixedLineDataServiceProfile.getCbsUnlimited() == null || !fixedLineDataServiceProfile.getCbsUnlimited()))
			throw new UcmdbException(fixedLineDataServiceProfile.getDownstreamMaximumRate() + " " + UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "DownStream Maximum Rate"));
		
		if(fixedLineDataServiceProfile.getUpstreamMinimumRate() == null && (fixedLineDataServiceProfile.getPirUnlimited() == null || !fixedLineDataServiceProfile.getPirUnlimited()))
			throw new UcmdbException(fixedLineDataServiceProfile.getUpstreamMinimumRate() + " " + UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "UpStream Minimum Rate"));
		
		if(fixedLineDataServiceProfile.getUpstreamMaximumRate() == null && (fixedLineDataServiceProfile.getPbsUnlimited() == null || !fixedLineDataServiceProfile.getPbsUnlimited()))
			throw new UcmdbException(fixedLineDataServiceProfile.getUpstreamMaximumRate() + " " + UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "UpStream Maximum Rate"));
		
	}

	private void _setGeneratedProfileId(FixedLineDataServiceProfile fixedLineDataServiceProfile) throws UcmdbException {
		if(fixedLineDataServiceProfile != null && fixedLineDataServiceProfile.getProfileType() != null)
		{
			try
			{
				switch (fixedLineDataServiceProfile.getProfileType())
				{
					case ADSL:
						fixedLineDataServiceProfile.setProfileName(idGeneratorService.reserveId(NepLongIdGenerator.ADSL_PROFILE_ID_GENERATOR).toString());
						break;
					case VDSL:
						fixedLineDataServiceProfile.setProfileName(idGeneratorService.reserveId(NepLongIdGenerator.VDSL_PROFILE_ID_GENERATOR).toString());
						break;
					case SHDSL:
						fixedLineDataServiceProfile.setProfileName(idGeneratorService.reserveId(NepLongIdGenerator.SHDSL_PROFILE_ID_GENERATOR).toString());
						break;
					case GPON:
						fixedLineDataServiceProfile.setProfileName(idGeneratorService.reserveId(NepLongIdGenerator.GPON_PROFILE_ID_GENERATOR).toString());
						break;
					case GFAST:
						fixedLineDataServiceProfile.setProfileName(idGeneratorService.reserveId(NepLongIdGenerator.GFAST_PROFILE_ID_GENERATOR).toString());
						break;

					default:
						break;
				}
			}
			catch(Exception e)
			{	e.printStackTrace();
				throw new UcmdbException(e.getMessage());
				
			}
		}
	}
	
	public void compareUpStreamRate(Double upStreamMinimumRate, Double upStreamMaximumRate) throws UcmdbException{
		if(upStreamMinimumRate!= null && upStreamMaximumRate!=null && upStreamMinimumRate > upStreamMaximumRate) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("message.fixedline.serviceprofile.dialog.comparaison.up-stream",upStreamMinimumRate,upStreamMaximumRate));
		}
	}
	
	public void compareDownStreamRate(Double downStreamMinimumRate, Double ownStreamMaximumRate) throws UcmdbException{
		if(downStreamMinimumRate!= null && ownStreamMaximumRate!=null && downStreamMinimumRate > ownStreamMaximumRate) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("message.fixedline.serviceprofile.dialog.comparaison.down-stream",downStreamMinimumRate,ownStreamMaximumRate));
		}
	}
}
