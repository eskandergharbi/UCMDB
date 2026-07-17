package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.repository.view.InvAdditionalInformationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoFixedService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;

@Service
public class InvAdditionalInformationService
		extends UcmdbGenericEntityService<InvAdditionalInformation, String, InvAdditionalInformationRepository> {

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private ElementAdditionalInfoFixedService elementAdditionalInfoFixedService;

	public InvAdditionalInformationService(ElementAdditionalInfoService elementAdditionalInfoService,
			ElementAdditionalInfoFixedService elementAdditionalInfoFixedService) {
		this.elementAdditionalInfoService = elementAdditionalInfoService;
		this.elementAdditionalInfoFixedService = elementAdditionalInfoFixedService;
	}

	@Override
	@Transactional
	public InvAdditionalInformation save(InvAdditionalInformation entity) {
		if (entity.getdType() == null) {
			entity.setdType("ElementAdditionalInfoAttributeFree");
		}
		if (entity.getdType().equals("ElementAdditionalInfoFixed")
				|| (entity.getAdditionalInfoId() == null && entity.getId() != null))
			elementAdditionalInfoFixedService.saveElementAdditionalInfoFixed(entity);
		else
			try {
				elementAdditionalInfoService.saveElementAdditionalInfo(entity);
			} catch (UcmdbException e) {
				getLogger().error("Error while saving Element additional information : ", e);
			}
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvAdditionalInformation invAdditionalInformation) {
		if (invAdditionalInformation == null)
		{
			getLogger().error("Error while deleting Element additional information : Element cannot be null");
			throw new ValidationException("Error while saving Element additional information : Element cannot be null");
		}
			
		elementAdditionalInfoService.delete(invAdditionalInformation.toElementAdditionalInfo());
	}

	public InvAdditionalInformation getElementById(String id) {
		return getRepository().findByIdAndElementIdIsNotNull(id).orElse(null);
	}

	public void validateName(String id, String attribute, String elementId, boolean newCase) throws UcmdbException {
		if (attribute == null || attribute.length() < 1 || "".equals(attribute.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.validator"));

		if (attribute.length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.max.length"));

		if (nameExist(id, attribute.replaceAll("^ +| +$|( )+", "$1"), elementId, newCase))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.exist"));
	}

	public boolean nameExist(String id, String name, String elementId, boolean newCase) {
		Optional<InvAdditionalInformation> e = Optional.empty();
		e = findAnyMatching(QInvAdditionalInformation.invAdditionalInformation.attribute.eq(name)
				.and(QInvAdditionalInformation.invAdditionalInformation.elementId.eq(elementId))).stream().findFirst();
		if (e.isPresent() && e.get().getAdditionalInfoId() != null && !"".equals(e.get().getAdditionalInfoId()))
			if (id != null)
				return !e.get().getAdditionalInfoId().equals(id);

		if (newCase)
			if (e.isPresent() && e.get().getAttribute().trim().equals(name))
				return true;

		return false;
	}
}
