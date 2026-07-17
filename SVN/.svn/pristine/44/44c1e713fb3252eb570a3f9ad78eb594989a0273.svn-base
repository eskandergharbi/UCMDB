package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvThreeGCell;
import com.nettom.ace.ucmdb.domain.repository.view.InvThreegGCellRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.CellUtil;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvThreeGCellService extends UcmdbGenericEntityService<InvThreeGCell, String, InvThreegGCellRepository> {

	public InvThreeGCell findByNodebId(String nodeBId) {
		return getRepository().findByNodebId(nodeBId).orElse(null);
	}

	@Transactional
	public void delete3GCell(InvThreeGCell invThreeGCell, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getThreeGCellService().deleteThreeGCell(invThreeGCell, versionId);
	}
	
	@Override
	@Transactional
	public InvThreeGCell save(InvThreeGCell entity) {
		try {
			UcmdbServiceProvider.getInstance().getThreeGCellService().saveThreeGCell(entity);
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		return entity;
	}

	public Object getCGI(String cellid,CellTechnology type,String versionId) {
		if(type == CellTechnology.UMTS) {
			StringBuffer cgi = new StringBuffer();
			Version version = UcmdbServiceProvider.getInstance().getVersionService().loadById(versionId);
			InvThreeGCell cell = loadById(cellid);
			cgi.append(CellUtil.getCGIFragment(version.getMcc(), 3));
			cgi.append("-");
			cgi.append(CellUtil.getCGIFragment(version.getMnc(), 2));
			cgi.append("-");
			cgi.append(CellUtil.getCGIFragment(findLocationAreaObjectIdByCellId(cellid), 5));
			cgi.append("-");
			String cid = cell.getElementNodeId() == null ? "" : cell.getElementNodeId();
			//cid = cid.replaceFirst(findLocationAreaObjectIdByCellId(cellid) + "_", "");
			cgi.append(CellUtil.getCGIFragment(cid, 5));
			
			return cgi.toString();
		}
		
		return null;
	}
	
	public Version getVersion(String cellid) {
		return null;// getRepository().findVersionByCellId(cellid);
	}

	private String findLocationAreaObjectIdByCellId(String cellid) {
		if (cellid == null)
			return null;
		return null;// getRepository().findLocationAreaObjectIdByCellId(cellid);
	}

	public InvThreeGCell findByCellNameAndNodeBId(String cellName, String nodeBId) {
		return getJPAQueryFactory().select(QInvThreeGCell.invThreeGCell).from(QInvThreeGCell.invThreeGCell)
				.where(QInvThreeGCell.invThreeGCell.cellName.eq(cellName).and(QInvThreeGCell.invThreeGCell.nodebId.eq(nodeBId)))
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
		Optional<InvThreeGCell> e = getRepository().findByCellNameIgnoreCase(name);
		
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
		Optional<InvThreeGCell> e = getRepository().findByObjectIdIgnoreCase(objectId);
		
		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}
}
