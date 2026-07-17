package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvGsmCell;
import com.nettom.ace.ucmdb.domain.repository.view.InvGsmCellRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvGsmCellService extends UcmdbGenericEntityService<InvGsmCell, String, InvGsmCellRepository> {

	public InvGsmCell findByBtsId(String nodeBId) {
		return getRepository().findByBtsId(nodeBId).orElse(null);
	}

	@Transactional
	public void deleteInvGsmCell(InvGsmCell invGsmCell, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getGsmCellService().deleteGsmCell(invGsmCell, versionId);
	}

	@Override
	@Transactional
	public InvGsmCell save(InvGsmCell entity) {
		try {
			UcmdbServiceProvider.getInstance().getGsmCellService().saveGsmCell(entity);
		} catch (UcmdbException e) {
			getLogger().error("Error while saving gsm cell",e);
		}
		return entity;
	}

	public InvGsmCell findByCellNameAndBtsId(String cellName, String btsId) {

		return getJPAQueryFactory().select(QInvGsmCell.invGsmCell).from(QInvGsmCell.invGsmCell)
				.where(QInvGsmCell.invGsmCell.cellName.eq(cellName).and(QInvGsmCell.invGsmCell.btsId.eq(btsId)))
				.fetchFirst();
	}
	
	public void validateName(String id, String name) throws UcmdbException {
		if (name == null || name.length() < 1 || "".equals(name.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.name.validator"));
		
		if (name.length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.name.max.length"));

		if (nameExist(id, name.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("exception.name.already.exist"));
	}
	
	public boolean nameExist(String id, String name) {
		Optional<InvGsmCell> e = getRepository().findByCellNameIgnoreCase(name);
		
		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}
	
	public void validateObjectId(String id, String objectId) throws UcmdbException {
		if (objectId == null || objectId.length() < 1 || "".equals(objectId.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.object.id.validator"));
		
		if (objectId.length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.object.id.max.length"));

		if (objectIdExist(id, objectId.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException(UcmdbI18nManager.getText("exception.id.already.exist"));
	}
	
	public boolean objectIdExist(String id, String objectId) {
		Optional<InvGsmCell> e = getRepository().findByObjectIdIgnoreCase(objectId);
		
		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}
}
