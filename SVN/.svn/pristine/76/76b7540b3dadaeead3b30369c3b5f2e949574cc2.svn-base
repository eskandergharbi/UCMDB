package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNeighbordRecord;
import com.nettom.ace.ucmdb.domain.repository.view.InvNeighbordRecordRepository;
import com.nettom.ace.ucmdb.domain.service.NeighborRecordService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvNeighbordRecordService extends UcmdbGenericEntityService<InvNeighbordRecord, String, InvNeighbordRecordRepository> {
	@Autowired
	private NeighborRecordService neighborRecordService;
	
	@Transactional
	public void delete(String invNeighborRecordID) {
		NeighborRecord record = neighborRecordService.loadById(invNeighborRecordID);
		neighborRecordService.delete(record);
	}
	@Transactional
	public void saveInvNeighborRecord(InvNeighbordRecord invNeighborRecord) throws UcmdbException {
		NeighborRecord record = new NeighborRecord();
		record.setId(invNeighborRecord.getId());
		record.setLocalPortCaption(invNeighborRecord.getLocalPortCaption());
		record.setLocalPortIP(invNeighborRecord.getLocalPortIP());
		record.setNode(invNeighborRecord.getNodeId());
		record.setFarNode(invNeighborRecord.getFarNodeId());
		record.setFarPortCaption(invNeighborRecord.getFarPortCaption());
		record.setFarPortIP(invNeighborRecord.getFarPortIP());
		record.setVersionId(invNeighborRecord.getVersionId());
		record.setDescription(invNeighborRecord.getDescription());
		record.setHoldTime(invNeighborRecord.getHoldTime());
		record.setLinkCost(invNeighborRecord.getLinkCost());
		neighborRecordService.saveNeighborRecord(record, true);
	}
	
	public List<InvNeighbordRecord> findByNodeIdAndVersionId(String id, String versionId){
		return getRepository().findByNodeIdAndVersionId(id, versionId);
	}
	
	public String getKey(InvNeighbordRecord entity) {
		Router farRouter = null;
		Router router = null;

		if (entity.getFarNodeId() != null)
			farRouter = UcmdbServiceProvider.getInstance().getRouterService().loadById(entity.getFarNodeId());

		if (entity.getNodeId() != null)
			farRouter = UcmdbServiceProvider.getInstance().getRouterService().loadById(entity.getNodeId());

		if ((entity.getLocalPortIP() == null && entity.getLocalPortCaption() == null)
				|| (entity.getFarPortIP() == null && entity.getFarPortCaption() == null) || farRouter == null
				|| router == null)
			return null;

		if (router.getId().compareTo(farRouter.getId()) < 0)
			return router.getId() + "_" + entity.getLocalPortCaption() + "_" + entity.getLocalPortIP() + "_"
					+ farRouter.getId() + "_" + entity.getFarPortCaption() + "_" + entity.getFarPortIP();
		else
			return farRouter.getId() + "_" + entity.getFarPortCaption() + "_" + entity.getFarPortIP() + "_"
					+ router.getId() + "_" + entity.getLocalPortCaption() + "_" + entity.getLocalPortIP();
	}
}
