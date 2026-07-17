package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Hsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord.HsrpType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrpRecord;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.HsrpRecordRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class HsrpRecordService extends UcmdbGenericEntityService<HsrpRecord, String, HsrpRecordRepository> {

	@Autowired
	private HsrpService hsrpService;
	@Autowired
	private IpAddressingService ipAddressingService;

	public List<HsrpRecord> findByVersionIdAndNepInterfaceId(String versionId, String nepInterfaceId) {
		return getRepository().findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId);
	}

	public HsrpRecord findByVersionIdAndNepInterfaceIdAndHsrpGroup(String versionId, String nepInterfaceId,
			Integer hsrpGroup) {
		List<HsrpRecord> hsrpRecords = findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId);
		if (hsrpRecords == null)
			return null;
		for (HsrpRecord hsrpRecord : hsrpRecords) {
			if (hsrpRecord.getHsrpGroup().equals(hsrpGroup))
				return hsrpRecord;
		}
		return null;
	}

	public void deleteHsrpRecord(String nepInterfaceId, Integer hsrpGroup, String versionId) throws UcmdbException {

		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("exception.ipInterfaceProtocol.nepInterfaceId.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		List<HsrpRecord> hsrpRecords = new ArrayList<HsrpRecord>();
		if (hsrpGroup == null) {
			hsrpRecords.addAll(findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId));
		} else {
			HsrpRecord hsrpRecord = findByVersionIdAndNepInterfaceIdAndHsrpGroup(versionId, nepInterfaceId, hsrpGroup);
			if (hsrpRecord == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.hsrpRecord.notFound"));
				e.setCat(Category.MISSING_DATA);
				throw e;
			}
			hsrpRecords.add(hsrpRecord);
		}

		for (HsrpRecord hsrpRecord : hsrpRecords) {
			deleteHsrpRecordFromHsrp(hsrpRecord, versionId);

			delete(hsrpRecord);
		}
	}

	private void deleteHsrpRecordFromHsrp(HsrpRecord hsrpRecord, String versionId) throws UcmdbException {
		Hsrp hsrp = hsrpService.findByVersionIdAndHsrpId(versionId, hsrpRecord.getHsrpId());
		if (hsrp == null)
			return;

		if (hsrp.getHsrpRecords() != null) {
			Collection<HsrpRecord> records = new ArrayList<HsrpRecord>(hsrp.getHsrpRecords());
			for (HsrpRecord record : records)
				if (record.getId().equals(hsrpRecord.getId()))
					hsrp.getHsrpRecords().remove(record);
		}

		if (hsrp.getHsrpRecords().size() == 0)
			ipAddressingService.deleteIpNode(hsrp.getId(), versionId);
		else {
			// VersionUpdateManager.getInstance().addHsrp(versionId, hsrp);
			// getAddPersister().addHsrp(hsrp);
			hsrpService.save(hsrp);
		}
	}

	public List<HsrpRecord> findByHsrpId(String hsrpId) {
		return findAnyMatching(QHsrpRecord.hsrpRecord.hsrpId.eq(hsrpId));
	}

	public HsrpRecord saveHsrpRecord(InvNode ne, HsrpRecord record, IPData hsrpIpData, String versionId,
			boolean isAutoImporter) throws UcmdbException {
		String nepInterfaceId = record.getNepInterfaceId();
		String parentInterfaceId = record.getParentInterfaceId();
		Long vlanId = record.getVlanId();
		Integer hsrpGroup = record.getHsrpGroup();
		Integer hsrpPriority = record.getHsrpPriority();
		HsrpType hsrpType = record.getHsrpType();

		versionService.validateIpInterfaceProtocol(nepInterfaceId, parentInterfaceId, vlanId, hsrpIpData, true,
				hsrpType, versionId);

		String errorMessage = "";
		boolean hasDefaultGroup = false, hasDefaultPrority = false;
		validateHsrpGroupAndPrority(nepInterfaceId, parentInterfaceId, hsrpGroup, hsrpPriority, versionId);

		if (hsrpGroup == null || hsrpGroup.equals(0)) {
			hsrpGroup = getValueForHsrpGroup(nepInterfaceId, versionId); // default value with consideration of the
																			// unique constraint for Group
			hasDefaultGroup = true;
		} else if (hsrpGroup != null && hsrpGroup.intValue() < 0)
			hasDefaultGroup = true;

		if (hsrpPriority == null || hsrpPriority.equals(0)) {
			hsrpPriority = 100;// default value
			hasDefaultPrority = true;
		}

		Hsrp hsrp = null;

//		if (hsrpIpData.getId() != null)
			hsrp = getHsrpByIp(versionId, hsrpIpData.getIpAddress());
		// create new Hsrp
		try {
			hsrp = hsrpService.saveHsrp(ne, hsrpIpData, versionId, isAutoImporter);
		} catch (UcmdbException e) {
			errorMessage += "\n" + e.getMessage();
		}

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);

		HsrpRecord hsrpRecord = null;

		for (HsrpRecord recordByHsrp : hsrp.getHsrpRecords()) {
			if (recordByHsrp.getNepInterfaceId().equals(nepInterfaceId)) {
				hsrpRecord = recordByHsrp;
				break;
			}
		}

		if (hsrpRecord == null)
			hsrpRecord = findByVersionIdAndNepInterfaceIdAndHsrpGroup(versionId, nepInterfaceId, hsrpGroup);

		if (hsrpRecord == null)
			hsrpRecord = new HsrpRecord(getIdStatic());
		else {
			Hsrp oldHsrp = hsrpService.findByVersionIdAndHsrpId(versionId, hsrpRecord.getHsrpId());
			String oldHsrpId = oldHsrp != null ? oldHsrp.getId() : "";

			if (!oldHsrpId.equals(hsrp.getId()))
				deleteHsrpRecordFromHsrp(hsrpRecord, versionId);
		}

		UcmdbServiceProvider.getInstance().getVlanService().saveVlanForNepObject(
				hsrpRecord.getVlanId() == null ? null : hsrpRecord.getVlanId().toString(),
				vlanId == null ? null : vlanId.toString(), hsrpRecord.getId(), versionId);
		hsrpRecord.setNepInterfaceId(nepInterfaceId);
		hsrpRecord.setParentInterfaceId(parentInterfaceId);
		hsrpRecord.setVlanId(vlanId);
		hsrpRecord.setVersionId(versionId);
		hsrpRecord.setHsrpGroup(hsrpGroup);
		hsrpRecord.setHsrpPriority(hsrpPriority);
		hsrpRecord.setHasDefaultGroup(hasDefaultGroup);
		hsrpRecord.setHasDefaultPriority(hasDefaultPrority);
		hsrpRecord.setHsrpId(hsrp.getId());
		hsrpRecord.setHsrpType(hsrpType);
		hsrpRecord.setTrack(record.getTrack());
		hsrpRecord.setReduction(record.getReduction());
		hsrpRecord.setAuthentication(record.getAuthentication());

		if (hsrpType == null)
			hsrpRecord.setHsrpType(HsrpType.VRRP);

//		VersionUpdateManager.getInstance().addHsrpRecord(versionId, hsrpRecord);
//		getAddPersister().addIpInterfaceProtocol(hsrpRecord);

		save(hsrpRecord);

		hsrp.getHsrpRecords().add(hsrpRecord);
//		VersionUpdateManager.getInstance().addHsrp(versionId, hsrp);
//		getAddPersister().addHsrp(hsrp);

		hsrpService.save(hsrp);
		return hsrpRecord;
	}

	private void validateHsrpGroupAndPrority(String nepInterfaceId, String parentInterfaceId, Integer hsrpGroup,
			Integer hsrpPriority, String versionId) throws UcmdbException {
		StringBuffer errorMessage = new StringBuffer();
		InvNode telNode = null;

//		if (!isHsrpGrpPriorityMandatory())
//			return;

		if (/* isHsrpGrpPriorityMandatory() && */(hsrpGroup != null && !hsrpGroup.equals(0))
				&& (hsrpPriority != null && !hsrpPriority.equals(0)))
			return;

		if (parentInterfaceId == null || parentInterfaceId.isEmpty()) {
			// search for NodeInterface
			NodeInterfaceBean nodeInterface = versionService.getNodeInterfaceBean(versionId, nepInterfaceId);
			if (nodeInterface == null) {
				// Search for logical interface
				LogicalInterface logicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
						.findByIdAndVersionId(nepInterfaceId, versionId);
				telNode = versionService.findByVersionIdAndNodeId(versionId, logicalInterface.getNodeId());
				errorMessage.append(UcmdbI18nManager.getTextParam("exception.hsrp.group.priority.not.found",
						logicalInterface.getInterfaceName(), telNode.getName()));
			} else {
				telNode = nodeInterface.getNode();
				errorMessage.append(UcmdbI18nManager.getTextParam("exception.hsrp.group.priority.not.found",
						nodeInterface.toString(), telNode.getName()));
			}
		} else {
			// search for subInterface
			SubInterface s = versionService.getSubInterfaceByIdAndInterfaceId(versionId, parentInterfaceId,
					nepInterfaceId);
			NodeInterfaceBean nodeInterface = versionService.getNodeInterfaceBean(versionId, parentInterfaceId);

			if (nodeInterface != null) {
				telNode = nodeInterface.getNode();
				errorMessage.append(UcmdbI18nManager.getTextParam("exception.hsrp.group.priority.not.found",
						nodeInterface.toString() + "." + s.getIndex(), telNode.getName()));
			} else {
				LogicalInterface logicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
						.findByIdAndVersionId(parentInterfaceId, versionId);
				if (logicalInterface != null) {
					telNode = versionService.findByVersionIdAndNodeId(versionId, logicalInterface.getNodeId());
					errorMessage.append(UcmdbI18nManager.getTextParam("exception.hsrp.group.priority.not.found",
							logicalInterface.toString() + "." + s.getIndex(), telNode.getName()));
				} else
					errorMessage.append(UcmdbI18nManager.getTextParam("exception.hsrp.group.priority.not.found"));
			}
		}

		UcmdbException exception = new UcmdbException(errorMessage.toString());
		exception.setCat(Category.MISSING_DATA);
		throw exception;
	}

	private Integer getValueForHsrpGroup(String nepInterfaceId, String versionId) {
		List<HsrpRecord> hsrpRecords = findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId);
		int minValue = 0;

		for (HsrpRecord hsrpRecord : hsrpRecords)
			if (hsrpRecord.getHsrpGroup().intValue() < 0 && hsrpRecord.getHsrpGroup().intValue() < minValue)
				minValue = hsrpRecord.getHsrpGroup();

		return minValue - 1;
	}

	public Hsrp getHsrpByIp(String versionId, String hsrpIp) {
		IPData ipData = null;
	
		if (hsrpIp == null)
			return null;
		for (Hsrp hsrp : hsrpService.findAnyMatching(QHsrp.hsrp.versionId.eq(versionId))) {
			if (hsrp.getHsrpIp() != null)
				ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndId(versionId,
						hsrp.getHsrpIp());
			if (ipData != null && ipData.getIpAddress() != null && ipData.getIpAddress().equals(hsrpIp))
				return hsrp;
		}
		
		return null;
	}
}
