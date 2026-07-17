package com.nettom.ace.ucmdb.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QServiceArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.repository.version.ThreeGLocationAreaRepository;
import com.nettom.ace.ucmdb.domain.service.network.threeg.ServiceAreaService;

@Service
@Transactional(readOnly = true)
public class ThreeGLocationAreaService extends UcmdbGenericEntityService<ThreeGLocationArea, String,ThreeGLocationAreaRepository>{

	@Autowired
	private ServiceAreaService serviceAreaService;
	@Autowired
	private ThreeGCellService threeGCellService;
	
	public ThreeGLocationArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public ThreeGLocationArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}
	
	public ThreeGLocationArea findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
	
	public ThreeGLocationArea validateThreeGLocationArea(ThreeGLocationArea entity, String versionId, boolean csImport) throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				ThreeGLocationArea threeGLocationAreaByObjectId = findByObjectIdAndVersionId(entity.getObjectId(), versionId);
				ThreeGLocationArea threeGLocationAreaByName = findByNameAndVersionId(entity.getName(), versionId);

				String message = "";

				if (threeGLocationAreaByObjectId != null && !threeGLocationAreaByObjectId.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.id.already.exist");
				
				if (threeGLocationAreaByName != null && !threeGLocationAreaByName.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.name.already.exist");

				if (message.length() > 0)
					throw new UcmdbException(message);
			}
		}
		return entity;
	}
	
	@Transactional
	public ThreeGLocationArea saveThreeGLocationArea(ThreeGLocationArea entity, String versionId) throws UcmdbException {
		ThreeGLocationArea threeGLocationArea = null;
		if (entity.getId() != null) {
			threeGLocationArea = validateThreeGLocationArea(entity, versionId, false);

			if (threeGLocationArea == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "ThreeG Location Area"));
		} else {
			threeGLocationArea = validateThreeGLocationArea(entity, versionId, false);
			entity.setId(getIdStatic());
			threeGLocationArea.setObjectId(entity.getObjectId());
			threeGLocationArea.setName(entity.getName());
			threeGLocationArea.setVersionId(versionId);
		}

		threeGLocationArea.setId(entity.getId());
		threeGLocationArea.setBhTraffic(entity.getBhTraffic());
		threeGLocationArea.setBhNbSubscriber(entity.getBhNbSubscriber());
		threeGLocationArea.setMaxNbPagingMessages(entity.getMaxNbPagingMessages());
		threeGLocationArea.setSubNetStatus(entity.getSubNetStatus());
		threeGLocationArea.setExternalCode(entity.getExternalCode());
		threeGLocationArea.setNetStatus(entity.getNetStatus());
		threeGLocationArea.setAllowedPagingBlockingRate(entity.getAllowedPagingBlockingRate());
		threeGLocationArea.setPagingLoadFactor(entity.getPagingLoadFactor());
		threeGLocationArea.setInsertBy(entity.getInsertBy());
		threeGLocationArea.setChangedby(entity.getChangedby());
		threeGLocationArea.setInsertdate(entity.getInsertdate());
		threeGLocationArea.setChangedate(entity.getChangedate());
		if (entity.getVersionId() != null)
			threeGLocationArea.setVersionId(entity.getVersionId());

		return save(threeGLocationArea);
	}
	
	@Transactional
	public void delete(String lacId, String versionId) throws UcmdbException {
		ThreeGLocationArea lac = versionService.getThreeGLocationArea(versionId, lacId);
		if (lac != null) {
			long lstGsmCell = threeGCellService.countAnyMatching(QThreeGCell.threeGCell.threeGLocationArea.eq(lacId));

			if (lstGsmCell > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.3grac.gsm.cell"));

			long lstserviceArea = serviceAreaService.countAnyMatching(QServiceArea.serviceArea.lac.eq(lacId));
			
			if (lstserviceArea > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.3grac.service.area"));
			
			deleteById(lacId);
		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}
}
