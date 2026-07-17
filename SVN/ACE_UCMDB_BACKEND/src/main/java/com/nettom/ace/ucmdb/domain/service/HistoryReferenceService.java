package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.history.model.HistoryReference;
import com.nettom.ace.history.model.QHistoryReference;
import com.nettom.ace.history.repository.HistoryReferenceRepository;
@Service
public class HistoryReferenceService
		extends UcmdbGenericEntityService<HistoryReference, String, HistoryReferenceRepository> {

	public HistoryReference findElementBySerialNumber(String serialNumber, String versionId) {
		return checkAndGetAliveHistoryReferenceBySerialNumber(serialNumber, versionId);
	}

	public HistoryReference findElementByTag(String tag, String versionId) {
		return checkAndGetAliveHistoryReferenceByTag(tag, versionId);
	}

	public HistoryReference findElementByRfid(String rfid, String versionId) {
		return checkAndGetAliveHistoryReferenceByRfId(rfid, versionId);
	}

	public HistoryReference checkAndGetAliveHistoryReferenceBySerialNumber(String serialNumber, String versionId) {
		QHistoryReference qHistoryReference = QHistoryReference.historyReference;
		return findAnyMatching(qHistoryReference.versionid.eq(versionId)
				.and(qHistoryReference.serialNumber.eq(serialNumber)).and(qHistoryReference.isDecomissioned.eq(0)))
						.stream().findFirst().orElse(null);

	}

	public HistoryReference checkAndGetAliveHistoryReferenceByRfId(String rfid, String versionId) {
		QHistoryReference qHistoryReference = QHistoryReference.historyReference;
		return findAnyMatching(qHistoryReference.versionid.eq(versionId).and(qHistoryReference.rfid.eq(rfid))
				.and(qHistoryReference.isDecomissioned.eq(0))).stream().findFirst().orElse(null);

	}

	public HistoryReference checkAndGetAliveHistoryReferenceByTag(String tag, String versionId) {
		QHistoryReference qHistoryReference = QHistoryReference.historyReference;
		return findAnyMatching(qHistoryReference.versionid.eq(versionId).and(qHistoryReference.tag.eq(tag))
				.and(qHistoryReference.isDecomissioned.eq(0))).stream().findFirst().orElse(null);
	}
	
	public List<HistoryReference> findByVersionIdAndIsDecomissioned(String versionId, int isDecomissioned) {
		return findAnyMatching(QHistoryReference.historyReference.versionid.eq(versionId)
				.and(QHistoryReference.historyReference.isDecomissioned.eq(isDecomissioned)));
	}

	public void deleteByVersionIdAndIsDecomissioned(String versionId, int isDecomissioned) {
		if (findByVersionIdAndIsDecomissioned(versionId, isDecomissioned).size() > 0)
			for (HistoryReference historyReference : findByVersionIdAndIsDecomissioned(versionId, isDecomissioned))
				delete(historyReference);
	}
}
