package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.TrackingArea;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QLteCell;
import com.nettom.ace.ucmdb.domain.repository.network.TrackingAreaRepository;
import com.nettom.ace.ucmdb.domain.service.LteCellService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class TrackingAreaService extends UcmdbGenericEntityService<TrackingArea, String, TrackingAreaRepository> {

	@Autowired
	private LteCellService lteCellService;
	
	public TrackingArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public TrackingArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}
	
	public TrackingArea findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
	
	public TrackingArea validateTrackingArea(TrackingArea entity, String versionId, boolean csImport) throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				TrackingArea trackingAreaById = findByObjectIdAndVersionId(entity.getObjectId(),
						versionId);
				TrackingArea trackingAreaByName = findByNameAndVersionId(entity.getName(),
						versionId);

				String message = "";

				if (trackingAreaById != null && !trackingAreaById.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.id.already.exist");

				if (trackingAreaByName != null && !trackingAreaByName.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.name.already.exist");

				if (message.length() > 0)
					throw new UcmdbException(message);
			}
		}
		return entity;
	}
	
	@Transactional
	public TrackingArea saveTrackingArea(TrackingArea entity, String versionId) throws UcmdbException {
		TrackingArea trackingArea = null;
		if (entity.getId() != null) {
			trackingArea = validateTrackingArea(entity, versionId, false);

			if (trackingArea == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "Gsm Location Area"));
		} else {
			trackingArea = validateTrackingArea(entity, versionId, false);
			entity.setId(getIdStatic());
			trackingArea.setObjectId(entity.getObjectId());
			trackingArea.setName(entity.getName());
			trackingArea.setVersionId(versionId);
		}

		trackingArea.setId(entity.getId());
		trackingArea.setSubNetStatus(entity.getSubNetStatus());
		trackingArea.setExternalCode(entity.getExternalCode());
		trackingArea.setNetStatus(entity.getNetStatus());
		trackingArea.setInsertBy(entity.getInsertBy());
		trackingArea.setChangedby(entity.getChangedby());
		trackingArea.setInsertdate(entity.getInsertdate());
		trackingArea.setChangedate(entity.getChangedate());
		
		if (entity.getVersionId() != null)
			trackingArea.setVersionId(entity.getVersionId());

		return save(trackingArea);
	}

	@Transactional
	public void deleteTrackingArea(String tacId, String versionId) throws UcmdbException {
		TrackingArea lac = versionService.getTrackingArea(versionId, tacId);
		if (lac != null) {
			long lteCell = lteCellService.countAnyMatching(QLteCell.lteCell.trackingArea.eq(tacId));
			
			if(lteCell > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.tac.lte.cell"));

			deleteById(tacId);
		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}
}
