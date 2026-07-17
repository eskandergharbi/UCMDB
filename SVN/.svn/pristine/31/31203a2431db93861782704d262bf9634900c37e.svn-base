package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.QNepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.QNetStatus;
import com.nettom.ace.ucmdb.domain.model.StatusAttributeSubNetStatusRelation;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.NepStatusAttributeSubNetDto;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.version.NepStatusAttributeRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class NepStatusAttributeService
		extends UcmdbGenericEntityService<NepStatusAttribute, String, NepStatusAttributeRepository> {

	/**
	 * check if nep status is already assigned to selected type
	 * 
	 * @param elementType
	 * @return
	 */
	public boolean checkNepStatusAssignement(String netStatusId, PointElementType elementType, boolean isActive) {

		if (netStatusId == null)
			return false;

		for (NepStatusAttribute attribute : findByElementTypeAndIsActiveAndNetStatusIsNotNull(elementType, isActive)) {
			if (attribute.getNepStatus() != null && attribute.getNepStatus().equals(netStatusId))
				return true;

		}

		return false;

	}

	@Transactional(readOnly = true)
	public List<NepStatusAttribute> findByElementTypeAndIsActiveAndNetStatusIsNotNull(PointElementType elementType,
			boolean isActive) {

		return getRepository().findByElementTypeAndIsActiveAndNepStatusIsNotNull(elementType, isActive);
	}
	@Transactional(readOnly = true)
	public List<NepStatusAttribute> getNepStatusAttributesByElementTypeAndNetStatus(PointElementType elementType,
String netStatusName) {
		if(elementType == null || netStatusName == null || netStatusName.isEmpty())
			return new ArrayList<>();
		NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService()
				.findAnyMatching(QNetStatus.netStatus.name.equalsIgnoreCase(netStatusName)).stream().findFirst().orElse(null);
		String netStatusid="";
	if(netStatus!=null)
	 netStatusid=netStatus.getId();
		return findAnyMatching(QNepStatusAttribute.nepStatusAttribute.elementType.eq(elementType).and(QNepStatusAttribute.nepStatusAttribute.nepStatus.eq(netStatusid)));
	
	
	}
	public List<NepStatusAttribute> findByElementType(PointElementType elementType) {
		return getRepository().findByElementType(elementType);
	}

	public boolean isNetStatusUsed(String netStatusId) {
		return getRepository().existsByNepStatus(netStatusId);
	}

	public List<NepStatusAttribute> findByNepStatus(String netStatusId) {
		return getRepository().findByNepStatus(netStatusId);
	}

	// validate that there are no duplicates for the same element type
	public void validateNepStatus(NetStatus assignedNettStatus, PointElementType type, boolean checkForDuplicates)
			throws UcmdbException {
		if (assignedNettStatus == null)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.validator"));

		// either we are creating a new nep status attribute or changing the previous
		// nep status of an attribute to check
		if (checkForDuplicates) {
			List<String> assignedNepStatusesOfElementType = findByElementType(type).stream()
					.map(NepStatusAttribute::getNepStatus).collect(Collectors.toList());

			// check if it contains the nepstatus from before ==> duplicate
			if (assignedNepStatusesOfElementType.contains(assignedNettStatus.getId()))
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.duplicate", assignedNettStatus.getName()));
		}
	}

	// save nep status attribute by a DTO
	@Transactional
	public NepStatusAttribute saveNepStatusAttributeByDTO(NepStatusAttributeSubNetDto item) throws UcmdbException {
		NepStatusAttribute nepStatusAttributeToSave = null;
		if (item == null)
			throw new NoElementFoundException("Nothing was passed to be saved");

		boolean checkForDuplicates = true, isCreating = false;
		// check if there is an existing one or creating a new one
		if (item.getNepStatusAttributeId() != null) {
			nepStatusAttributeToSave = loadById(item.getNepStatusAttributeId());
			if (nepStatusAttributeToSave == null)
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.validator"));
		} else {
			nepStatusAttributeToSave = new NepStatusAttribute(getIdStatic());
			isCreating = true;
		}

		// check if net status exists and validate
		NetStatus nepStatus = UcmdbServiceProvider.getInstance().getNetStatusService()
				.loadById(item.getNepStatus().getId());

		// check if same nep status or nah
		if (!isCreating) {
			if (nepStatusAttributeToSave.getNepStatus().equals(nepStatus.getId()))
				checkForDuplicates = false;
		}

		validateNepStatus(nepStatus, item.getSelectedType(), checkForDuplicates);

		nepStatusAttributeToSave.setNepStatus(nepStatus.getId());

		// handling subnets
		StatusAttributeSubNetStatusRelationService relationService = UcmdbServiceProvider.getInstance()
				.getStatusAttributeSubNetStatusRelationService();
		// existing relations
		List<StatusAttributeSubNetStatusRelation> existingRelations = relationService
				.findByNepStatusAttribute_Id(nepStatusAttributeToSave.getId());

		// assigned sub net status
		Set<SubNetStatus> newAssignedSubNets = item.getSubNetStatuses();

		// existing subnet IDs with that net status attribute from DB
		List<String> existingSubNetIds = existingRelations.stream()
				.map(StatusAttributeSubNetStatusRelation::getSubNetStatusId).collect(Collectors.toList());

		// subnet IDs from input set of the DTO
		Set<String> newSubNetIds = newAssignedSubNets.stream().map(SubNetStatus::getId).collect(Collectors.toSet());

		// Determine what to add/remove

		// Ids in new set but not in DB
		Set<String> toAdd = new HashSet<>(newSubNetIds);
		toAdd.removeAll(existingSubNetIds);

		// Ids in DB but not in new set
		Set<String> toRemove = new HashSet<>(existingSubNetIds);
		toRemove.removeAll(newSubNetIds);

		// save the nep status attribute after asisgning the properties
		nepStatusAttributeToSave.setElementType(item.getSelectedType());
		nepStatusAttributeToSave.setHasDate(item.getHasDate());
		nepStatusAttributeToSave.setDefaultAutoImporter(item.getDefaultAutoImporter());
		nepStatusAttributeToSave.setDefaultManual(item.getDefaultManual());
		nepStatusAttributeToSave.setIsActive(item.getIsActive());
		nepStatusAttributeToSave.setIsMandatory(item.getIsMandatory());
		nepStatusAttributeToSave.setIsFinal(item.getIsFinal());

		save(nepStatusAttributeToSave);

		// create new relations
		for (String subNetId : toAdd) {
			SubNetStatus subNetStatus = UcmdbServiceProvider.getInstance().getSubNetStatusService().loadById(subNetId);

			StatusAttributeSubNetStatusRelation newRelation = new StatusAttributeSubNetStatusRelation();
			newRelation.setNepStatusAttributeId(nepStatusAttributeToSave.getId());
			newRelation.setSubNetStatusId(subNetStatus.getId());

			relationService.save(newRelation);
		}

		// delete removed relations
		for (StatusAttributeSubNetStatusRelation relation : existingRelations) {
			if (toRemove.contains(relation.getSubNetStatusId())) {
				relationService.delete(relation);
			}
		}
		return nepStatusAttributeToSave;
	}

	private Long countFollowedChildrenByNetStatusAndType(List<NetStatus> netStatusList,
			String versionId, PointElementType type) {
		long count = 0;
		
		// temporary set just to filter names with no duplicates
		Set<String> seenNames = new HashSet<String>();
		
		// clean list with no duplicates
		List<String> netStatusNames = netStatusList.stream().map(NetStatus::getName).filter(name -> seenNames.add(name))
				.collect(Collectors.toList());
		
		// list of net status IDs
		List<String> netStatusIds = netStatusList.stream().filter(Objects::nonNull).map(NetStatus::getId)
				.collect(Collectors.toList());

			count +=  UcmdbServiceProvider.getInstance()
					.getInvNetworkElementService().countByNetStatusNames(netStatusNames, PossibleNodeType.fromInt(type.ordinal()));

			count += UcmdbServiceProvider.getInstance().getSiteService()
					.countByNetStatusesAndVersionIdAndType(netStatusIds, versionId, type);

			count += UcmdbServiceProvider.getInstance()
					.getTransmissionLinkService().countByNetStatusAndVersionId(netStatusIds, versionId);
			
		return count;
	}

	// it is preferable to be used when all of nepStatusAttributes has the same
	// element type
	@Transactional
	public List<String> deleteNepStatusAttributes(List<String> nepStatusAttributesIds, String versionId)
			throws UcmdbException {

		List<String> undeletableNepStatuses = new ArrayList<>();
		NetStatusService netStatusService = UcmdbServiceProvider.getInstance().getNetStatusService();

		List<NepStatusAttribute> nepStatusAttributesToDelete = nepStatusAttributesIds.stream()
				.map(attrId -> loadById(attrId)).collect(Collectors.toList());

		for(NepStatusAttribute nepStatusAttribute: nepStatusAttributesToDelete) {
			PointElementType type = nepStatusAttribute.getElementType();
	        NetStatus netStatus = netStatusService.loadById(nepStatusAttribute.getNepStatus());
	        
	        if (netStatus == null) {
	            undeletableNepStatuses.add(nepStatusAttribute.toString());
	            continue;
	        }

	        long count = countFollowedChildrenByNetStatusAndType(Collections.singletonList(netStatus), versionId, type);

	        if (count == 0) {
	            delete(nepStatusAttribute);
	        } else {
	            undeletableNepStatuses.add(netStatus.getName());
	        }
		}

		return undeletableNepStatuses;
	}

	@Transactional
	public Map<PointElementType, List<String>> unassignNepStatus(List<PointElementType> elementTypes, String versionId) {
		Map<PointElementType, List<String>> undeletableNetStatusesMap = new HashMap<>();
		NetStatusService netStatusService = UcmdbServiceProvider.getInstance().getNetStatusService();

		for (PointElementType elementType : elementTypes) {
			List<NepStatusAttribute> attributes = findByElementType(elementType);

			if (attributes == null || attributes.isEmpty()) {
				continue;
			}

			for (NepStatusAttribute attribute : attributes) {
				String netStatusId = attribute.getNepStatus();
				NetStatus netStatus = netStatusService.loadById(netStatusId);

				if (netStatus == null) {
					// If NetStatus doesn't exist, log as undeletable
					undeletableNetStatusesMap
						.computeIfAbsent(elementType, k -> new ArrayList<>())
						.add(attribute.toString());
					continue;
				}

				// Count how many followed children are assigned to this NetStatus and ElementType
				long count = countFollowedChildrenByNetStatusAndType(
					Collections.singletonList(netStatus),
					versionId,
					elementType
				);

				if (count == 0) {
					delete(attribute);
				} else {
					undeletableNetStatusesMap
						.computeIfAbsent(elementType, k -> new ArrayList<>())
						.add(netStatus.getName());
				}
			}
		}

		return undeletableNetStatusesMap;
	}
	public Collection<NepStatusAttribute> getNepStatusAttributesByElementType(PointElementType elementType) {
		List<NepStatusAttribute> nepStatusAttributes = new ArrayList<NepStatusAttribute>();
		
		if(elementType == null)
			return nepStatusAttributes;
		nepStatusAttributes=findAnyMatching(QNepStatusAttribute.nepStatusAttribute.elementType.eq(elementType));
		 
		
		return nepStatusAttributes;
	}
}
