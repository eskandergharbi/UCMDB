package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord.NeighboringStatus;
import com.nettom.ace.ucmdb.domain.model.neighboring.QNeighborRecord;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.repository.version.NeighborRecordRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NeighborRecordService extends UcmdbGenericEntityService<NeighborRecord, String, NeighborRecordRepository> {
	@Autowired
	private PossibleRouteService possibleRouteService;

	public List<NeighborRecord> findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId);
	}

	public List<NeighborRecord> findByFarNodeAndVersionId(String farNode, String versionId) {
		return getRepository().findByFarNodeAndVersionId(farNode, versionId);
	}

	public List<NeighborRecord> findByFarPortIpOrLocalPortIp(String ipAddress, String versionId) {
		return getJPAQueryFactory().selectFrom(QNeighborRecord.neighborRecord)
				.where(QNeighborRecord.neighborRecord.farPortIP.eq(ipAddress)
						.or(QNeighborRecord.neighborRecord.localPortIP.eq(ipAddress))
						.and(QNeighborRecord.neighborRecord.versionId.eq(versionId)))
				.fetch();
	}

	public void considerDeleteNeighborRecords(List<NeighborRecord> neighborRecordsToDelete) {
		for (NeighborRecord record : neighborRecordsToDelete) {
			// getDecomissionedItemThread().considerDecomission(AppUserUtil.getUserName(),
			// record);
			// to be done later

		}
	}

	public void considerDecomission(String username, NeighborRecord neighborRecord) {
		// To be completed later
	}

	@Transactional
	public void delete(NeighborRecord neighborRecord) {
		getRepository().delete(neighborRecord);
	}

	@Transactional
	public NeighborRecord saveNeighborRecord(NeighborRecord neighborRecord, boolean checkForPhysical)
			throws UcmdbException {
		if (neighborRecord == null)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.nothing"));

		NeighborRecord neighborRecordToSave = null;
		if (neighborRecord.getId() != null) {
			neighborRecordToSave = loadById(neighborRecord.getId());
		} else {
			neighborRecordToSave = new NeighborRecord(getIdStatic());
		}
		if (neighborRecord.getNode() == null || neighborRecord.getFarNode() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.neighboring.local.far.node.should.be.filled"));

		Router localRouter = UcmdbServiceProvider.getInstance().getRouterService().loadById(neighborRecord.getNode());
		if (localRouter == null)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.neighboring.local.router.doesnt.exist"));

		Router farRouter = UcmdbServiceProvider.getInstance().getRouterService().loadById(neighborRecord.getFarNode());
		if (farRouter == null)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.neighboring.far.router.doesnt.exist"));

		if (neighborRecord.getLocalPortIP() == null || neighborRecord.getFarPortIP() == null
				|| neighborRecord.getLocalPortIP().isEmpty() || neighborRecord.getFarPortIP().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.neighboring.local.far.portIp.should.be.filled"));

		if (neighborRecord.getLocalPortCaption() == null || neighborRecord.getFarPortCaption() == null
				|| neighborRecord.getLocalPortCaption().isEmpty() || neighborRecord.getFarPortCaption().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.neighboring.local.far.port.should.be.filled"));

		neighborRecordToSave.setNode(localRouter.getId());
		neighborRecordToSave.setLocalPortCaption(neighborRecord.getLocalPortCaption());
		neighborRecordToSave.setLocalPortIP(neighborRecord.getLocalPortIP());
		neighborRecordToSave.setFarNode(farRouter.getId());
		neighborRecordToSave.setFarPortCaption(neighborRecord.getFarPortCaption());
		neighborRecordToSave.setFarPortIP(neighborRecord.getFarPortIP());
		neighborRecordToSave.setDescription(neighborRecord.getDescription());
		neighborRecordToSave.setHoldTime(neighborRecord.getHoldTime());
		neighborRecordToSave.setLinkCost(neighborRecord.getLinkCost());

		if (neighborRecordToSave.getNeighboringStatus() == null)
			neighborRecordToSave.setNeighboringStatus(NeighboringStatus.PLANNED);

		if (checkForDuplicates(neighborRecordToSave, localRouter.getId(), farRouter.getId()))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.neighboring.record.already.existing"));

		if (checkForPhysical) {
			if (possibleRouteService.getPhysicalForNeighborRecord(neighborRecordToSave,
					neighborRecordToSave.getVersionId()) != null)
				neighborRecordToSave.setNeighboringStatus(NeighboringStatus.PLANNEDDEDUCED);
		}

		neighborRecordToSave.setVersionId(neighborRecord.getVersionId());
		return save(neighborRecordToSave);
	}

	private boolean checkForDuplicates(NeighborRecord neighborRecord, String localRouterId, String farRouterId) {
		QNeighborRecord qNeighborRecord = QNeighborRecord.neighborRecord;
		List<NeighborRecord> existing = findAnyMatching(
				qNeighborRecord.node.eq(localRouterId).and(qNeighborRecord.farNode.eq(farRouterId))
						.and(qNeighborRecord.localPortIP.eq(neighborRecord.getLocalPortIP()))
						.and(qNeighborRecord.farPortIP.eq(neighborRecord.getFarPortIP()))
						.and(qNeighborRecord.localPortCaption.eq(neighborRecord.getLocalPortCaption()))
						.and(qNeighborRecord.farPortCaption.eq(neighborRecord.getFarPortCaption())));

		for (NeighborRecord nr : existing) {
			if (neighborRecord.getId() == null || !nr.getId().equals(neighborRecord.getId())) {
				return true;
			}
		}

		return false;
	}

	public List<NeighborRecord> findByNodeIdAndVersionId(String node, String versionId) {
		return getRepository().findByNodeAndVersionId(node, versionId);
	}
}
