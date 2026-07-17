package com.nettom.ace.ucmdb.domain.service.catalog;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.QInvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.repository.catalog.InvServiceBandwidthRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class InvServiceBandwidthService extends UcmdbGenericEntityService<InvServiceBandwidth, String, InvServiceBandwidthRepository> {
	
	public InvServiceBandwidth findByProfileName(String profileName) {
		return findAnyMatching(QInvServiceBandwidth.invServiceBandwidth.bwName.eq(profileName)).stream().findAny().orElse(null);
	}

	public boolean existsByBwNameAndNotId(String bwName, String id) {
		return getRepository().existsByBwNameAndNotId(bwName, id);
	}
	
	@Autowired
	private ServiceBandwidthService serviceBandwidthService;
	
	@Override
	@Transactional
	public InvServiceBandwidth save(InvServiceBandwidth entity) {
		ServiceBandwidth ServiceBandwidth =null;
		if (entity.getId() != null && !entity.getId().isEmpty()) {
			ServiceBandwidth =serviceBandwidthService.loadById(entity.getId());
		} else {
			ServiceBandwidth = new ServiceBandwidth();
			ServiceBandwidth.setId(getIdStatic());
		}
		
		InvServiceBandwidth existingProfileName = findByProfileName(entity.getBwName());
		
		if(existingProfileName != null && !existingProfileName.getId().equals(entity.getId())) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.duplicate","BwName"));
			e.setCat(Category.UNDEFINED_TYPE);
		}

		ServiceBandwidth.setBwName(entity.getBwName());
		ServiceBandwidth.setTechno(entity.getTechno());
		ServiceBandwidth.setCapacity(entity.getCapacity());
		ServiceBandwidth.setUnit(entity.getUnit());
		ServiceBandwidth.setDescription(entity.getDescription());
		ServiceBandwidth.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		serviceBandwidthService.validateUniqueness(ServiceBandwidth);
		serviceBandwidthService.save(ServiceBandwidth);
		return entity;
	}
	
}
