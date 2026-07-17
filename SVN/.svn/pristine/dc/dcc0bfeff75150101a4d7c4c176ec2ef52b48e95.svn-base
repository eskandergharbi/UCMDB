package com.nettom.ace.ucmdb.domain.service.network.threeg;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.RegistrationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRegistrationArea;
import com.nettom.ace.ucmdb.domain.repository.network.threeg.RegistrationAreaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RegistrationAreaService
		extends UcmdbGenericEntityService<RegistrationArea, String, RegistrationAreaRepository> {

	public RegistrationArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public RegistrationArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}
	
	public RegistrationArea findByIdAndVersionId(String name, String versionId) {
		return getRepository().findByIdAndVersionId(name, versionId).orElse(null);
	}

	public RegistrationArea validateRegistrationArea(RegistrationArea entity, String versionId, boolean csImport)
			throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				RegistrationArea serviceArea = findByObjectIdAndVersionId(entity.getObjectId(), versionId);
				RegistrationArea serviceAreaByName = findByNameAndVersionId(entity.getName(), versionId);

				String message = "";

				if (serviceArea != null && !serviceArea.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.id.already.exist");

				if (serviceAreaByName != null && !serviceAreaByName.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.name.already.exist");

				if (message.length() > 0)
					throw new UcmdbException(message);
			}
		}
		return entity;
	}

	@Transactional
	public RegistrationArea saveRegistrationArea(InvRegistrationArea entity) throws UcmdbException {
		RegistrationArea registrationArea = null;
		if (entity.getId() != null) {
			registrationArea = validateRegistrationArea(entity.toRegistrationArea(), entity.getVersionId(), false);

			if (registrationArea == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found",
						"Gsm Location Area"));

			ThreeGRoutingArea threegRoutingArea = UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService()
					.findByObjectIdAndVersionId(entity.getRac(), entity.getVersionId());

			String racId = "";

			if (threegRoutingArea != null && threegRoutingArea.getId() != null)
				racId = threegRoutingArea.getId();

			RegistrationArea rac = editSac(entity.getId(), entity.getObjectId(), entity.getName(), racId,
					entity.getVersionId(), entity.getNetStatus(), entity.getProvisionedDate());
		} else {
			registrationArea = validateRegistrationArea(entity.toRegistrationArea(), entity.getVersionId(), false);
			entity.setId(getIdStatic());
			registrationArea.setObjectId(entity.getObjectId());
			registrationArea.setName(entity.getName());
			registrationArea.setVersionId(entity.getVersionId());
		}

		registrationArea.setId(entity.getId());
		registrationArea.setSubNetStatus(entity.getSubNetStatus());
		registrationArea.setExternalCode(entity.getExternalCode());
		registrationArea.setNetStatus(entity.getNetStatus());
		registrationArea.setInsertBy(entity.getInsertBy());
		registrationArea.setChangedby(entity.getChangedby());
		registrationArea.setInsertdate(entity.getInsertdate());
		registrationArea.setChangedate(entity.getChangedate());
		registrationArea.setInsertBy(entity.getInsertBy());

		String id = UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService()
				.findByObjectIdAndVersionId(entity.getRac(), entity.getVersionId()).getId();

		entity.setRac(id);
		registrationArea.setRac(entity.getRac());

		if (entity.getVersionId() != null)
			registrationArea.setVersionId(entity.getVersionId());

		save(registrationArea);

		return registrationArea;
	}

	public RegistrationArea editSac(String id, String objectId, String name, String lacId, String versionId,
			String netStatus, LocalDateTime provisionedDate) throws UcmdbException {

		RegistrationArea rac = versionService.getUra(versionId, id);
		if (rac != null) {
			versionService.getThreeGRoutingArea(versionId, lacId);
			ThreeGLocationArea alac = versionService.getThreeGLocationArea(versionId, lacId);
			if (name != null && name.length() > 100) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.sac.name.less.characters"));
				e.setCat(Category.LESS_CHARACTTERS);
				throw e;
			}
			if (objectId != null && objectId.length() > 100) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.sac.id.less.characters"));
				e.setCat(Category.LESS_CHARACTTERS);
				throw e;
			}
			rac.setName(name);
			rac.setObjectId(objectId);

			if (alac != null)
				rac.setRac(alac.getId());
			return rac;
		} else {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
			e.setCat(Category.MISSING_OBJECT);
			throw e;
		}
	}

	@Transactional
	public void deleteUra(String sacId, String versionId) throws UcmdbException {
		RegistrationArea lac = versionService.getUra(versionId, sacId);
		if (lac != null) {
			long lstGsmCell = UcmdbServiceProvider.getInstance().getThreeGCellService()
					.countAnyMatching(QThreeGCell.threeGCell.registrationArea.eq(sacId));

			if (lstGsmCell > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.3grac.gsm.cell"));

			deleteById(sacId);
		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}
}
