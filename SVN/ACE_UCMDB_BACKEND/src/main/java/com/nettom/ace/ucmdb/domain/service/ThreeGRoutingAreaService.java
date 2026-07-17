package com.nettom.ace.ucmdb.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRegistrationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;
import com.nettom.ace.ucmdb.domain.repository.version.ThreeGRoutingAreaRepository;
import com.nettom.ace.ucmdb.domain.service.network.threeg.RegistrationAreaService;

@Service
public class ThreeGRoutingAreaService
		extends UcmdbGenericEntityService<ThreeGRoutingArea, String, ThreeGRoutingAreaRepository> {

	@Autowired
	private ThreeGCellService threeGCellService;
	@Autowired
	private RegistrationAreaService registrationAreaService;

	public ThreeGRoutingArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public ThreeGRoutingArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}

	public ThreeGRoutingArea findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public ThreeGRoutingArea validateThreeGRoutingArea(ThreeGRoutingArea entity, String versionId, boolean csImport)
			throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				ThreeGRoutingArea threeGRoutingAreaByObjectId = findByObjectIdAndVersionId(entity.getObjectId(),
						versionId);
				ThreeGRoutingArea threeGRoutingAreaByName = findByNameAndVersionId(entity.getName(), versionId);

				String message = "";

				if (threeGRoutingAreaByObjectId != null && !threeGRoutingAreaByObjectId.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.id.already.exist");

				if (threeGRoutingAreaByName != null && !threeGRoutingAreaByName.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.name.already.exist");

				if (message.length() > 0)
					throw new UcmdbException(message);
			}
		}
		return entity;
	}

	@Transactional
	public ThreeGRoutingArea saveThreeGRoutingArea(ThreeGRoutingArea entity, String versionId) throws UcmdbException {
		ThreeGRoutingArea threeGRoutingArea = null;
		if (entity.getId() != null) {
			threeGRoutingArea = validateThreeGRoutingArea(entity, versionId, false);

			if (threeGRoutingArea == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "ThreeG Routing Area"));
		} else {
			threeGRoutingArea = validateThreeGRoutingArea(entity, versionId, false);
			entity.setId(getIdStatic());
			threeGRoutingArea.setObjectId(entity.getObjectId());
			threeGRoutingArea.setName(entity.getName());
			threeGRoutingArea.setVersionId(versionId);
		}

		threeGRoutingArea.setId(entity.getId());
		threeGRoutingArea.setMaxNbPagingMessages(entity.getMaxNbPagingMessages());
		threeGRoutingArea.setSubNetStatus(entity.getSubNetStatus());
		threeGRoutingArea.setExternalCode(entity.getExternalCode());
		threeGRoutingArea.setNetStatus(entity.getNetStatus());
		threeGRoutingArea.setAllowedPagingBlockingRate(entity.getAllowedPagingBlockingRate());
		threeGRoutingArea.setPagingLoadFactor(entity.getPagingLoadFactor());
		threeGRoutingArea.setInsertBy(entity.getInsertBy());
		threeGRoutingArea.setChangedby(entity.getChangedby());
		threeGRoutingArea.setInsertdate(entity.getInsertdate());
		threeGRoutingArea.setChangedate(entity.getChangedate());
		if (entity.getVersionId() != null)
			threeGRoutingArea.setVersionId(entity.getVersionId());

		return save(threeGRoutingArea);
	}

	@Transactional
	public void delete(String lacId, String versionId) throws UcmdbException {
		ThreeGRoutingArea lac = versionService.getThreeGRoutingArea(versionId, lacId);
		if (lac != null) {
			long lstThreeGCell = threeGCellService.countAnyMatching(QThreeGCell.threeGCell.threeGRoutingArea.eq(lacId));

			if (lstThreeGCell > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.3grac.gsm.cell"));

			long lstRegistrationArea = registrationAreaService
					.countAnyMatching(QRegistrationArea.registrationArea.rac.eq(lacId));

			if (lstRegistrationArea > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.3grac.registration.area"));

			deleteById(lacId);
		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}
}
