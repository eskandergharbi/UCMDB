package com.nettom.ace.ucmdb.domain.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveNode;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.repository.version.PassiveElementStatusRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class PassiveElementStatusService
		extends UcmdbGenericEntityService<PassiveElementStatus, String, PassiveElementStatusRepository> {

	@Autowired
	private CategoryService categoryService;

	public List<PassiveElementStatus> findPassiveElementStatusById(String id) {
		return findAnyMatching(QPassiveElementStatus.passiveElementStatus.id.eq(id));
	}

	public PassiveElementStatus findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}

	public void savePassiveElementStatus(List<PassiveElementStatus> statusToSave, String versionId)
			throws UcmdbException {
		if (statusToSave != null) {
			// status with empty name are not allowed
			for (PassiveElementStatus o : statusToSave)
				if (o.getName() == null || o.getName().trim().isEmpty())
					throw new UcmdbException("Status shall have a name");

			// duplicated name not allowed
			StringBuffer duplicateEntryError = new StringBuffer();
			Map<String, List<PassiveElementStatus>> m = statusToSave.stream()
					.collect(Collectors.groupingBy(o -> o.getName().trim().toLowerCase()));

			for (Entry<String, List<PassiveElementStatus>> e : m.entrySet())
				if (e.getValue().size() > 1)
					duplicateEntryError.append(e.getKey()).append("\n");

			if (duplicateEntryError.length() > 0)
				throw new UcmdbException(
						"Not allowed to have same name for multiple status: " + duplicateEntryError.toString());
		}

		// data preparation
		Map<String, PassiveElementStatus> newStatusMap = new HashMap<>();

		if (statusToSave != null) {
			statusToSave.forEach(status -> {
				if (status.getId() == null)
					status.setId(getIdStatic());
			});
			statusToSave.forEach(status -> newStatusMap.put(status.getId(), status));
		}

		Map<String, PassiveElementStatus> oldStatusMap = new HashMap<>();
		Iterable<PassiveElementStatus> oldStatus = findAnyMatching();

		if (oldStatus != null)
			oldStatus.forEach(status -> oldStatusMap.put(status.getId(), status));

		// passive element status saving/updating process
		for (PassiveElementStatus newStatus : newStatusMap.values()) {
			PassiveElementStatus existingStatus = oldStatusMap.get(newStatus.getId());
			if (existingStatus != null) {
				existingStatus.setName(newStatus.getName());
				existingStatus.setDescription(newStatus.getDescription());
			} else
				existingStatus = newStatus;

			super.save(existingStatus);
		}
	}

	public void deleteElementStatus(String id, String versionId) {
		PassiveElementStatus passiveElementStatus = loadById(id);

		for (com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category categoryBean : categoryService
				.findAnyMatching()) {
			PassiveElementStatus categoryStatus = null;
			if (categoryBean.getPassiveElementStatusDefaultValue() != null)
				categoryStatus = loadById(categoryBean.getPassiveElementStatusDefaultValue());
			if (categoryStatus != null && categoryStatus.equals(passiveElementStatus))
				categoryBean.getNptView().setPassiveElementStatusDefaultValue(null);
			categoryService.save(categoryBean);
		}

		for (PassiveNode passiveNodeBean : UcmdbServiceProvider.getInstance().getPassiveElementService()
				.findAnyMatching(QPassiveNode.passiveNode.versionId.eq(versionId))) {
			PassiveElementStatus nodeStatus = null;
			if (passiveNodeBean.getPassiveElementStatus() != null)
				nodeStatus = loadById(passiveNodeBean.getPassiveElementStatus());
			if (nodeStatus != null && nodeStatus.equals(passiveElementStatus))
				passiveNodeBean.getNptView().setPassiveElementStatus(null);
			UcmdbServiceProvider.getInstance().getPassiveElementService().save(passiveNodeBean);
		}

		delete(passiveElementStatus);
	}
}
