package com.nettom.ace.ucmdb.domain.service.network.threeg;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ServiceArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvServiceArea;
import com.nettom.ace.ucmdb.domain.repository.network.threeg.ServiceAreaRepository;
import com.nettom.ace.ucmdb.domain.service.ThreeGCellService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ServiceAreaService extends UcmdbGenericEntityService<ServiceArea, String, ServiceAreaRepository> {

	@Autowired
	private ThreeGCellService threeGCellService;

	public ServiceArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public ServiceArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}
	
	public ServiceArea findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public ServiceArea validateServiceArea(ServiceArea entity, String versionId, boolean csImport)
			throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				ServiceArea serviceArea = findByObjectIdAndVersionId(entity.getObjectId(), versionId);
				ServiceArea serviceAreaByName = findByNameAndVersionId(entity.getName(), versionId);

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
	public ServiceArea saveServiceArea(InvServiceArea entity) throws UcmdbException {
		ServiceArea serviceArea = null;
		if (entity.getId() != null) {
			serviceArea = validateServiceArea(entity.toServiceArea(), entity.getVersionId(), false);

			if (serviceArea == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found",
						"Gsm Location Area"));

			ThreeGLocationArea lac = UcmdbServiceProvider.getInstance().getThreeGLocationAreaService()
					.findByObjectIdAndVersionId(entity.getLac(), entity.getVersionId());

			String lacId = "";

			if (lac != null && lac.getId() != null)
				lacId = lac.getId();
			ServiceArea sac = editSac(entity.getId(), entity.getObjectId(), entity.getName(), lacId,
					entity.getVersionId(), entity.getNetStatus(), entity.getProvisionedDate());
		} else {
			serviceArea = validateServiceArea(entity.toServiceArea(), entity.getVersionId(), false);
			entity.setId(getIdStatic());
			serviceArea.setObjectId(entity.getObjectId());
			serviceArea.setName(entity.getName());
			serviceArea.setVersionId(entity.getVersionId());
		}

		serviceArea.setId(entity.getId());
		serviceArea.setSubNetStatus(entity.getSubNetStatus());
		serviceArea.setExternalCode(entity.getExternalCode());
		serviceArea.setNetStatus(entity.getNetStatus());
		serviceArea.setInsertBy(entity.getInsertBy());
		serviceArea.setChangedby(entity.getChangedby());
		serviceArea.setInsertdate(entity.getInsertdate());
		serviceArea.setChangedate(entity.getChangedate());
		serviceArea.setInsertBy(entity.getInsertBy());

		String id = UcmdbServiceProvider.getInstance().getThreeGLocationAreaService()
				.findByObjectIdAndVersionId(entity.getLac(), entity.getVersionId()).getId();

		entity.setLac(id);
		serviceArea.setLac(id);

		if (entity.getVersionId() != null)
			serviceArea.setVersionId(entity.getVersionId());

		save(serviceArea);

		return serviceArea;
	}

	public ServiceArea editSac(String id, String objectId, String name, String lacId, String versionId,
			String netStatus, LocalDateTime provisionedDate) throws UcmdbException {

		ServiceArea sac = versionService.getSac(versionId, id);
		if (sac != null) {
			versionService.getThreeGLocationArea(versionId, lacId);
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
			sac.setName(name);
			sac.setObjectId(objectId);

			if (alac != null)
				sac.setLac(alac.getId());
			return sac;
		} else {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
			e.setCat(Category.MISSING_OBJECT);
			throw e;
		}
	}

	@Transactional
	public void deleteSac(String sacId, String versionId) throws UcmdbException {
		ServiceArea lac = versionService.getSac(versionId, sacId);
		if (lac != null) {
			long lstGsmCell = threeGCellService.countAnyMatching(QThreeGCell.threeGCell.serviceArea.eq(sacId));

			if (lstGsmCell > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.3grac.gsm.cell"));

			deleteById(sacId);
		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}
}
