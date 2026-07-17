package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.service.GenericEntityService;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.QNepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.QNetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.network.EquipementColorPreferencesDetails;
import com.nettom.ace.ucmdb.domain.model.network.ThresholdTemplateDetails;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.repository.NetStatusRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NetStatusService extends GenericEntityService<NetStatus, String> {

	@Autowired
	private IdGeneratorService idGeneratorService;
	
	public List<NetStatus> findByNepStatusAttributeElementType(PointElementType pointElementType) {
		return getRepository().findByNepStatusAttributeElementType(pointElementType);
	}

	public void setStatus(Followed node, NetStatus netStatus, LocalDateTime provisionedDate) throws UcmdbException {
		PointElementType elementType = node.getFollowedElmentType();
		if (netStatus != null && netStatus.getId()!=null) {

			if (!UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
					.checkNepStatusAssignement(netStatus.getId(), elementType, true))
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("message.netStatus.error", netStatus, elementType));
		}
		if (netStatus == null || netStatus.getId()==null)
			return;
		node.setNetStatus(netStatus.getId());
		Collection<NepStatusAttribute> nepStatusAttributes = UcmdbServiceProvider.getInstance()
				.getNepStatusAttributeService().findByElementTypeAndIsActiveAndNetStatusIsNotNull(elementType, true);
		NepStatusAttribute nepStatusAttribute = null;

		for (NepStatusAttribute attribute : nepStatusAttributes) {
			if (attribute.getNepStatus() != null && attribute.getNepStatus().equals(netStatus.getId())) {
				nepStatusAttribute = attribute;
				break;
			}
		}

		if (nepStatusAttribute != null && nepStatusAttribute.getIsMandatory() && provisionedDate == null) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("message.netStatus.provisionedDate.mandatory", netStatus.getName()));

		}

		if (netStatus != null && provisionedDate != null && nepStatusAttributes != null
				&& nepStatusAttribute.getHasDate()) {
			node.setProvisionedDate(provisionedDate);
		} else
			node.setProvisionedDate(null);
	}

	public void updateStatusInfos(Followed serverInstance, NetStatus netStatus, SubNetStatus subNetStatus,
			boolean csvImport) throws UcmdbException {

		NetStatus dataNetStatus = null;
		if (netStatus.getId() != null) {
			dataNetStatus = loadById(netStatus.getId());
		}
		LocalDateTime provDate = null;

		// remove the attributes from the map
		// clientFieldsMap.keySet().removeAll(Arrays.asList(statusAttributes));
		NetStatus newNetStatus = null;
		SubNetStatus newSubNetStatus = null;
		if (dataNetStatus != null) {
			newNetStatus = findNetStatusByName(dataNetStatus.getName());
			if (newNetStatus == null)
				throw new UcmdbException(
						"the Status '" + dataNetStatus.getName() + "' does not exist in the Network !\n");
		} else {
			if (csvImport && netStatus != null && netStatus.getId() != null) {
				newNetStatus = findByNameAndId(netStatus.getName(), netStatus.getId());
				subNetStatus = UcmdbServiceProvider.getInstance().getSubNetStatusService()
						.loadById(serverInstance.getId());
				provDate = serverInstance.getProvisionedDate();
			}
		}
		setStatus(serverInstance, newNetStatus, provDate);
		if (subNetStatus != null && subNetStatus.getName() != null && !"".equals(subNetStatus.getName())) {
			newSubNetStatus = UcmdbServiceProvider.getInstance().getSubNetStatusService()
					.findSubNetStatusbyName(subNetStatus.getName());
			if (newSubNetStatus == null)
				throw new UcmdbException(
						"the Sub Status '" + subNetStatus.getName() + "' does not exist in the Network !\n");
		}

		checkSubNetStatusAssignement(newSubNetStatus, newNetStatus, serverInstance.getFollowedElmentType());
		if (newSubNetStatus != null)
			serverInstance.setSubNetStatus(newSubNetStatus.getId());
	}

	public NetStatus findNetStatusByName(String name) {
		return getJPAQueryFactory().selectFrom(QNetStatus.netStatus)
				.where(QNetStatus.netStatus.name.equalsIgnoreCase(name)).fetchFirst();
	}

	public NetStatus findByNameAndId(String name, String id) {
		return getRepository().findByNameAndId(name, id);
	}

	public void checkSubNetStatusAssignement(SubNetStatus subNetStatus, NetStatus netStatus,
			PointElementType elementType) throws UcmdbException {

		if (subNetStatus == null || netStatus == null)
			return;

		for (NepStatusAttribute attribute : UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
				.findByElementType(elementType)) {
			if (attribute.getIsActive() && attribute.getNepStatus().equalsIgnoreCase(netStatus.getName()))
				return;

		}

		throw new UcmdbException(UcmdbI18nManager.getTextParam("message.netStatusAttribute.assignement",
				subNetStatus.getName(), elementType));

	}

	public NetStatusRepository getRepository() {
		return (NetStatusRepository) super.getRepository();
	};

	public NetStatus findById(String id) {
		return getRepository().findById(id).orElse(null);
	}

	public NetStatus findByNepStatusAttributeElementTypeAndName(PointElementType pointElementType, String name) {
		QNetStatus netStatus = QNetStatus.netStatus;
		QNepStatusAttribute statusAtt = QNepStatusAttribute.nepStatusAttribute;

		return getJPAQueryFactory().select(netStatus).from(netStatus).innerJoin(statusAtt)
				.on(netStatus.id.eq(statusAtt.nepStatus))
				.where(statusAtt.elementType.eq(pointElementType), netStatus.name.equalsIgnoreCase(name)).fetchFirst();
	}

	public String findNetStatusNameById(String id) {
		return getJPAQueryFactory().select(QNetStatus.netStatus.name).from(QNetStatus.netStatus)
				.where(QNetStatus.netStatus.id.eq(id)).fetchFirst();
	}
public Collection<NetStatus> findNepStatusByElementType(PointElementType elementType) {
		
	QNetStatus netStatus = QNetStatus.netStatus;
	QNepStatusAttribute statusAtt = QNepStatusAttribute.nepStatusAttribute;

	return getJPAQueryFactory()
			.select(netStatus).from(netStatus).innerJoin(statusAtt)
			.on(netStatus.id.eq(statusAtt.nepStatus))
			.where(statusAtt.elementType.eq(elementType)).fetch();
					
	}
	/**
	 * Validates a NetStatus name
	 * 
	 * @param name      The name to validate
	 * @param currentId The ID of the current entity (for update) or null (for
	 *                  create)
	 * @throws UcmdbException if validation fails
	 */
	public void validateNetStatusName(String name, String currentId) throws UcmdbException {
		// Check for null or empty
		if (name == null || name.trim().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.validator"));
		}

		// Check length (< 100 characters)
		if (name.length() >= 100) {
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.max.length"));
		}

		// Check for duplicate names
		NetStatus existing = findNetStatusByName(name);
		if (existing != null && (currentId == null || !existing.getId().equals(currentId))) {
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.exist"));
		}
	}

	// function to check if net status is referenced in net status attributes or
	// equipement color pref
	public boolean isNetStatusOccupied(String netSTatusId) {
		return UcmdbServiceProvider.getInstance().getNepStatusAttributeService().isNetStatusUsed(netSTatusId)
				|| UcmdbServiceProvider.getInstance().getEquipementColorPreferencesService()
						.isNetStatusUsed(netSTatusId);
	}

	 

	// function to save the net status
	public NetStatus saveNetStatus(NetStatus netStatus) throws UcmdbException {
		NetStatus savedNetStatus = null;
		// necessary checks to avoid null
		if (netStatus != null) {
			if (netStatus.getId() != null) {
				// get the net status from database if it exists
				savedNetStatus = loadById(netStatus.getId());
				if (savedNetStatus == null) {
					throw new NoElementFoundException(
							UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
				}
			} else {
				// generate an id in case it doesn't have one
				savedNetStatus = new NetStatus(idGeneratorService.generateId());
			}
		}

		validateNetStatusName(netStatus.getName(), netStatus.getId());
		savedNetStatus.setName(netStatus.getName().trim());
		if (netStatus.getDescription() != null) {
			savedNetStatus.setDescription(netStatus.getDescription().trim());
		}

		return super.save(savedNetStatus);
	}

	public void deleteNetStatus(NetStatus item) throws UcmdbException {
		NetStatus NetStatusToDelete = loadById(item.getId());
		if (NetStatusToDelete == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
		}

		// check if net status is occupied/used
		if (isNetStatusOccupied(NetStatusToDelete.getId())) {
			throw new UcmdbException("Net Status Already Occupied");
		}
		
		deleteEquipColorPrefDetAndThresholdTempDet(NetStatusToDelete);
		
		getRepository().delete(NetStatusToDelete);
		getRepository().flush();
	}

	// function to delete equipement color preference details and threshold template
	// details according to the net status
	private void deleteEquipColorPrefDetAndThresholdTempDet(NetStatus item) {
		// delete first equipement color preference details related to the net status
		List<EquipementColorPreferencesDetails> equipColorPrefDetList = UcmdbServiceProvider.getInstance()
				.getEquipementColorPreferencesDetailsService().findEquipementColorPreferencesDetailsByNepStatus(item);
		for (EquipementColorPreferencesDetails equipColorPrefDet : equipColorPrefDetList) {
			UcmdbServiceProvider.getInstance().getEquipementColorPreferencesDetailsService().delete(equipColorPrefDet);
		}
		
		// delete second the threshold template details related to the net status
		List<ThresholdTemplateDetails> thresholdTempDetList = UcmdbServiceProvider.getInstance().getThresholdTemplateDetailsService().findThresholdTemplateDetailsByNetStatus(item);
		for(ThresholdTemplateDetails thresholdTempDet: thresholdTempDetList) {
			UcmdbServiceProvider.getInstance().getThresholdTemplateDetailsService().delete(thresholdTempDet);
		}
	}
}
