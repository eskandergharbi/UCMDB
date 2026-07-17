package com.nettom.ace.ucmdb.domain.service.network;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLteCell;
import com.nettom.ace.ucmdb.domain.repository.InvLteCellRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvLteCellService extends UcmdbGenericEntityService<InvLteCell, String, InvLteCellRepository> {
	@Transactional
	public void delete4GCell(InvLteCell invLteCell, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getLteCellService().deleteLteCell(invLteCell, versionId);
	}
	
	@Override
	@Transactional
	public InvLteCell save(InvLteCell entity){
		try {
			UcmdbServiceProvider.getInstance().getLteCellService().saveLte(entity);
		} catch (UcmdbException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		return entity;
	}
	
	public InvLteCell findByCellNameAndENodeBId(String cellName, String nodeBId) {
		return getJPAQueryFactory().select(QInvLteCell.invLteCell).from(QInvLteCell.invLteCell)
				.where(QInvLteCell.invLteCell.name.eq(cellName).and(QInvLteCell.invLteCell.enodeb.eq(nodeBId)))
				.fetchFirst();
	}
	
	public InvLteCell findByNodeBId(String nodeBId) {
		return getJPAQueryFactory().select(QInvLteCell.invLteCell).from(QInvLteCell.invLteCell)
				.where(QInvLteCell.invLteCell.elementNodeId.eq(nodeBId))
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
		Optional<InvLteCell> e = getRepository().findByNameIgnoreCase(name);
		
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
		Optional<InvLteCell> e = getRepository().findByObjectIdIgnoreCase(objectId);
		
		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}
}
