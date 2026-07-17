package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QTrauBoard;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrauBoard;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.repository.version.TrauBoardRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class TrauBoardService extends UcmdbGenericEntityService<TrauBoard, String, TrauBoardRepository> {
	
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private BscService bscService;

	@Transactional
	public void saveTrauBoard(InvTrauBoard invTrauBoard, String versionId, boolean csvImport) throws UcmdbException {
		TrauBoard trauBoardBean = null;
		if (invTrauBoard.getId() != null) {
			trauBoardBean = loadById(invTrauBoard.getId());

			if (trauBoardBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Trau Board"));
			}
		} else {
			trauBoardBean = new TrauBoard(getIdStatic());
		}

		//validateNameAndObjectId(invTrauBoard,versionId);
		trauBoardBean.setName(invTrauBoard.getName());
		trauBoardBean.setObjectId(invTrauBoard.getObjectId());
		netStatusService.setStatus(trauBoardBean, invTrauBoard.getInvNetStatus(),invTrauBoard.getProvisionedDate());
		trauBoardBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		save(trauBoardBean);
	}

	@Transactional
	public void deleteTrauBoard(InvTrauBoard invTrauBoard) throws UcmdbException{
		
		TrauBoard trauBoard = null;

		if (invTrauBoard.getId() != null) {
			trauBoard = loadById(invTrauBoard.getId());
			if (trauBoard == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Trau Board"));
			}
		}
		
		if (trauBoard != null) {
			
			if(trauBoard.getBscPiece() != null) {
				Set<String> modifiedNodes = new HashSet<String>();
				modifiedNodes.add(trauBoard.getId());
				trafficManager.redimensionNodes(modifiedNodes, trauBoard.getVersionId());
				trafficManager.deleteTrafficRow(invTrauBoard,trauBoard.getVersionId());
				trafficManager.processAfterDimension(invTrauBoard,trauBoard.getVersionId());
			}
			
			List<Bsc> bscs = getBscsByBsc(trauBoard.getBsc());
			for (Bsc bsc : bscs) {
				bscService.delete(bsc);
			}
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(trauBoard,trauBoard.getVersionId());
			delete(trauBoard);
		}else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	private List<Bsc> getBscsByBsc(String bsc) {
		return getRepository().getBscsByBsc(bsc);
	}
	public TrauBoard findTrauBoardByObjectId(String objectId) {
		return getRepository().findTrauBoardByObjectId(objectId);
	}

	public void testTrauBoard(String objectId, String nameWithinParent, Trau aTrau, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.trau-board.missing.data", nameWithinParent);
		boolean added = true;
		
		if(nameWithinParent == null || nameWithinParent.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(aTrau == null)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.trau-board.shouldhave.trau");
			cat = Category.SHOULD_HAVE_TRAU;
			added = false;
		}
		else
		{// trau!=null
			TrauBoard trauBoard = findTrauBoardByTrau(aTrau.getId());
			if(trauBoard != null)
			{
				message = UcmdbI18nManager.getText("ucmdb.exception.trau-board.same.nameOrId");
				cat = Category.SAME_DATA;
				added = false;
			}
		}
		if(nameWithinParent != null && nameWithinParent.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.trau-board.name.withinParent.less100.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.trau-board.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		String name = "";
		name = aTrau == null ? "" : aTrau.getName() + " / " + nameWithinParent;
		
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("eucmdb.xception.trau-board.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
		
		
	}

	private TrauBoard findTrauBoardByTrau(String trau) {
		return getRepository().findTrauBoardByTrau(trau);
	}

	public TrauBoard findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QTrauBoard.trauBoard.objectId.eq(elementId))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
