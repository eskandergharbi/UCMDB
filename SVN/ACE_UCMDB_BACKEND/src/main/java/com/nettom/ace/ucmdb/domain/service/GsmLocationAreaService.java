package com.nettom.ace.ucmdb.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmCell;
import com.nettom.ace.ucmdb.domain.repository.version.GsmLocationAreaRepository;

@Service
public class GsmLocationAreaService
		extends UcmdbGenericEntityService<GsmLocationArea, String, GsmLocationAreaRepository> {

	@Autowired
	private GsmCellService gsmCellService;

	public GsmLocationArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public GsmLocationArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}

	public GsmLocationArea validateGsmLocationArea(GsmLocationArea entity, String versionId, boolean csImport) throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				GsmLocationArea gsmLocationArea = findByObjectIdAndVersionId(entity.getObjectId(),
						versionId);
				GsmLocationArea gsmLocationAreaByName = findByNameAndVersionId(entity.getName(),
						versionId);

				String message = "";

				if (gsmLocationArea != null && !gsmLocationArea.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.id.already.exist");

				if (gsmLocationAreaByName != null && !gsmLocationAreaByName.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.name.already.exist");

				if (message.length() > 0)
					throw new UcmdbException(message);
			}
		}
		return entity;
	}

	@Transactional
	public GsmLocationArea saveGsmLocation(GsmLocationArea entity, String versionId) throws UcmdbException {
		GsmLocationArea gsmLocationArea = null;
		if (entity.getId() != null) {
			gsmLocationArea = validateGsmLocationArea(entity, versionId, false);

			if (gsmLocationArea == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "Gsm Location Area"));
		} else {
			gsmLocationArea = validateGsmLocationArea(entity, versionId, false);
			entity.setId(getIdStatic());
			gsmLocationArea.setObjectId(entity.getObjectId());
			gsmLocationArea.setName(entity.getName());
			gsmLocationArea.setVersionId(versionId);
		}

		gsmLocationArea.setId(entity.getId());
		gsmLocationArea.setBhTraffic(entity.getBhTraffic());
		gsmLocationArea.setBhNbSubscriber(entity.getBhNbSubscriber());
		gsmLocationArea.setMaxNbPagingMessages(entity.getMaxNbPagingMessages());
		gsmLocationArea.setSubNetStatus(entity.getSubNetStatus());
		gsmLocationArea.setExternalCode(entity.getExternalCode());
		gsmLocationArea.setNetStatus(entity.getNetStatus());
		gsmLocationArea.setAllowedPagingBlockingRate(entity.getAllowedPagingBlockingRate());
		gsmLocationArea.setPagingLoadFactor(entity.getPagingLoadFactor());
		gsmLocationArea.setInsertBy(entity.getInsertBy());
		gsmLocationArea.setChangedby(entity.getChangedby());
		gsmLocationArea.setInsertdate(entity.getInsertdate());
		gsmLocationArea.setChangedate(entity.getChangedate());
		if (entity.getVersionId() != null)
			gsmLocationArea.setVersionId(entity.getVersionId());

		return save(gsmLocationArea);
	}

	@Transactional
	public void delete(String lacId, String versionId) throws UcmdbException {
		GsmLocationArea lac = versionService.getGsmLocationArea(versionId, lacId);
		if (lac != null) {
			long lstGsmCell = gsmCellService.countAnyMatching(QGsmCell.gsmCell.gsmLocationArea.eq(lacId));

			if (lstGsmCell > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.2grac.gsm.cell"));

			deleteById(lacId);
		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}
	
	public GsmLocationArea findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
}
