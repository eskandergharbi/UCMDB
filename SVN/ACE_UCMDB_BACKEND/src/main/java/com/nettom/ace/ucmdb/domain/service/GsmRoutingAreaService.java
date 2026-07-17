package com.nettom.ace.ucmdb.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmCell;
import com.nettom.ace.ucmdb.domain.repository.GsmRoutingAreaRepository;

@Service
public class GsmRoutingAreaService extends UcmdbGenericEntityService<GsmRoutingArea, String, GsmRoutingAreaRepository> {
	
	@Autowired
	private GsmCellService gsmCellService;
	
	public GsmRoutingArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public GsmRoutingArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}
	
	public GsmRoutingArea validateGsmRoutingArea(GsmRoutingArea entity, String versionId, boolean csImport) throws UcmdbException {
		if (entity != null) {
			if (!csImport) {
				GsmRoutingArea gsmRoutingAreaByObjectId = findByObjectIdAndVersionId(entity.getObjectId(), versionId);
				GsmRoutingArea gsmRoutingAreaByName = findByNameAndVersionId(entity.getName(), versionId);

				String message = "";

				if (gsmRoutingAreaByObjectId != null && !gsmRoutingAreaByObjectId.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.id.already.exist");
				
				if (gsmRoutingAreaByName != null && !gsmRoutingAreaByName.getId().equals(entity.getId()))
					message += UcmdbI18nManager.getText("exception.name.already.exist");

				if (message.length() > 0)
					throw new UcmdbException(message);
			}
		}
		return entity;
	}
	
	@Transactional
	public GsmRoutingArea saveGsmRoutingArea(GsmRoutingArea entity, String versionId) throws UcmdbException {
		GsmRoutingArea gsmRoutingArea = null;
		if (entity.getId() != null) {
			gsmRoutingArea = validateGsmRoutingArea(entity, versionId, false);

			if (gsmRoutingArea == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "Gsm Routing Area"));
		} else {
			gsmRoutingArea = validateGsmRoutingArea(entity, versionId, false);
			entity.setId(getIdStatic());
			gsmRoutingArea.setObjectId(entity.getObjectId());
			gsmRoutingArea.setName(entity.getName());
			gsmRoutingArea.setVersionId(versionId);
		}

		gsmRoutingArea.setId(entity.getId());
		gsmRoutingArea.setMaxNbPagingMessages(entity.getMaxNbPagingMessages());
		gsmRoutingArea.setSubNetStatus(entity.getSubNetStatus());
		gsmRoutingArea.setExternalCode(entity.getExternalCode());
		gsmRoutingArea.setNetStatus(entity.getNetStatus());
		gsmRoutingArea.setAllowedPagingBlockingRate(entity.getAllowedPagingBlockingRate());
		gsmRoutingArea.setPagingLoadFactor(entity.getPagingLoadFactor());
		gsmRoutingArea.setInsertBy(entity.getInsertBy());
		gsmRoutingArea.setChangedby(entity.getChangedby());
		gsmRoutingArea.setInsertdate(entity.getInsertdate());
		gsmRoutingArea.setChangedate(entity.getChangedate());
		gsmRoutingArea.setInsertdate(entity.getInsertdate());
		gsmRoutingArea.setChangedate(entity.getChangedate());
		if (entity.getVersionId() != null)
			gsmRoutingArea.setVersionId(entity.getVersionId());

		return save(gsmRoutingArea);
	}
	
	@Transactional
	public void delete(String lacId, String versionId) throws UcmdbException {
		GsmRoutingArea lac = versionService.getGsmRoutingArea(versionId, lacId);
		if (lac != null) {
			long lstGsmCell = gsmCellService.countAnyMatching(QGsmCell.gsmCell.gsmRoutingArea.eq(lacId));

			if (lstGsmCell > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.cannot.delete.2grac.gsm.cell")); 

			deleteById(lacId);
		} else
			UcmdbI18nManager.getText("exception.element.does.not.exist");
	}
	
	public GsmRoutingArea findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
}
