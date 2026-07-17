package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.querydsl.core.BooleanBuilder;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.CustomIpDetails;
import com.nettom.ace.ucmdb.domain.dto.CustomNeInterfaceDetails;
import com.nettom.ace.ucmdb.domain.dto.IpDataDetails;
import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.dto.TransferredHqCeRelation;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetails;
import com.nettom.ace.ucmdb.domain.model.CustomNeProbeDetails;
import com.nettom.ace.ucmdb.domain.model.WOStatus;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.hq.ce.HqCeRelation;
import com.nettom.ace.ucmdb.domain.model.common.hq.ce.QHqCeRelation;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.version.HqCeRelationRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class HqCeRelationService extends UcmdbGenericEntityService<HqCeRelation, String, HqCeRelationRepository> {

	public List<HqCeRelation> findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId);
	}

	public void deleteHqCeRelations(String id, String versionId) throws UcmdbException {
		List<HqCeRelation> relations = findByIdAndVersionId(id, versionId);
		if (relations == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.input", "hqCeRelationIds"));

		try {
			relations.stream().forEach(e -> delete(e));
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.error.deleting", "hqCeRelations") + e.getMessage());
		}
	}

	public List<TransferredHqCeRelation> getHqCeRelationByHqCustomerId(String hqCustomerId, String versionId)
			throws UcmdbException {
		List<TransferredHqCeRelation> result = new ArrayList<TransferredHqCeRelation>();
		Collection<HqCeRelation> allRealtions = findAnyMatching(
				QHqCeRelation.hqCeRelation.hqCustomerId.eq(hqCustomerId));

		TransferredHqCeRelation transferredRelation;
		Map<String, List<String>> ipAdrresesByNeIds = new HashMap<String, List<String>>();

		if (allRealtions != null)
			for (HqCeRelation relation : allRealtions) {
				transferredRelation = _convertHqCeRelationToTransfferedObject(relation, ipAdrresesByNeIds);
				if (transferredRelation != null)
					result.add(transferredRelation);
			}
		return result;
	}

	private TransferredHqCeRelation _convertHqCeRelationToTransfferedObject(HqCeRelation hqCeRelation,
			Map<String, List<String>> ipAdrresesByNeIds) throws UcmdbException {
		TransferredHqCeRelation result = new TransferredHqCeRelation();
		InvNetworkElement hqNe = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.findByVersionIdAndId(hqCeRelation.getVersionId(), hqCeRelation.getHqId());
		Customer ceCustomer = UcmdbServiceProvider.getInstance().getCustomerService()
				.findByCustomerId(hqCeRelation.getCeCustomerId());
		Customer hqCustomer = UcmdbServiceProvider.getInstance().getCustomerService()
				.findByCustomerId(hqCeRelation.getHqCustomerId());

		result.setId(hqCeRelation.getId());

		if (ceCustomer != null) {
			result.setCeCustomer(
					new LightCustomer(ceCustomer.getId(), ceCustomer.getCustomerName(), ceCustomer.getCustomerId()));
		}

		if (hqCustomer != null) {
			result.setHqCustomer(
					new LightCustomer(hqCustomer.getId(), hqCustomer.getCustomerName(), hqCustomer.getCustomerId()));
		}

		if (hqNe != null) {
			Map<String, ElementAdditionalInfo> hqAdditionalInfo = UcmdbServiceProvider.getInstance()
					.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
							UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
									.getElementAdditionalInfo(hqNe.getVersionId(), hqNe.getId()));
			String hqVendor = hqNe.getManufacturer();
			result.setHqNe(CustomNeDetails.convertToCustomNeDetails(hqNe.toInvNode(), hqVendor, hqAdditionalInfo));
			CustomIpDetails ipDetails = getNeIpDetails(hqNe.getId(), hqNe.getVersionId(), ipAdrresesByNeIds);
			result.setHqLoopBackIp(ipDetails.getLoopbBackIP());
		} else {
			if (hqCeRelation.getHqName() != null) {
				result.setHqNe(new CustomNeDetails(hqCeRelation.getHqName()));
			} else
				return null;
		}

		InvNetworkElement ceNe = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.findByVersionIdAndId(hqCeRelation.getVersionId(), hqCeRelation.getCeId());

		if (ceNe != null) {
			Map<String, ElementAdditionalInfo> ceAdditionalInfo = UcmdbServiceProvider.getInstance()
					.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
							UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
									.getElementAdditionalInfo(ceNe.getVersionId(), ceNe.getId()));
			String ceVendor = ceNe.getManufacturer();
			result.setCeNe(CustomNeDetails.convertToCustomNeDetails(ceNe.toInvNode(), ceVendor, ceAdditionalInfo));

			CustomIpDetails ipDetails = getNeIpDetails(ceNe.getId(), ceNe.getVersionId(), ipAdrresesByNeIds);
			result.setCeLoopBackIp(ipDetails.getLoopbBackIP());

		} else {
			if (hqCeRelation.getCeName() != null)
				result.setCeNe(new CustomNeDetails(hqCeRelation.getCeName()));

			else
				return null;
		}

		if (hqNe != null && ceNe != null && hqCeRelation.getProbeId() != null) {
			List<CustomNeProbeDetails> probeDetails = new ArrayList<>();
			try {
				probeDetails = getNeProbeDetails(hqNe.getId(), ceNe.getNodeName(), hqCeRelation.getVersionId());
			} catch (UcmdbException e) {
				getLogger().error(e.getMessage(), e);
			}
			if (probeDetails != null) {
				Map<String, CustomNeProbeDetails> probeMap = probeDetails.stream()
						.collect(Collectors.toMap(CustomNeProbeDetails::getProbeId, proble -> proble, (a, b) -> a));
				if (probeMap.containsKey(hqCeRelation.getProbeId())) {
					CustomNeProbeDetails probe = probeMap.get(hqCeRelation.getProbeId());
					result.setCustomNeProbeDetails(probe);
				}
			}
		}

		CustomNeInterfaceDetails customNeInterfaceDetails = new CustomNeInterfaceDetails();
		customNeInterfaceDetails.setInterfaceId(hqCeRelation.getInterfaceId());
		customNeInterfaceDetails.setInterfaceKey(hqCeRelation.getInterfaceKey());
		customNeInterfaceDetails.setInterfaceName(hqCeRelation.getInterfaceName());
		customNeInterfaceDetails.setNeInterfaceType(hqCeRelation.getNeInterfaceType());
		result.setCeInterfaceDetails(customNeInterfaceDetails);

		if (hqCeRelation.getNetStatus() != null) {
			result.setStatus(
					UcmdbServiceProvider.getInstance().getNetStatusService().loadById(hqCeRelation.getNetStatus()));
		}
		result.setDescription(hqCeRelation.getDescription());
		result.setRequestId(hqCeRelation.getRequestId());
		result.setSubmitter(hqCeRelation.getInsertBy());
		result.setCreateDate(hqCeRelation.getInsertdate());
		result.setLastModifiedBy(hqCeRelation.getChangedby());
		result.setLastModifiedDate(hqCeRelation.getChangedate());
		if (hqCeRelation.getWoStatusDescription() != null)
			result.setWoStatusDescription(WOStatus.valueOf(hqCeRelation.getWoStatusDescription()));

		return result;
	}

	public CustomIpDetails getNeIpDetails(String neId, String versionId, Map<String, List<String>> ipAdrresesByNeIds)
			throws UcmdbException {
		CustomIpDetails customIpDetails = new CustomIpDetails();
		customIpDetails.setNeId(neId);

		Collection<IpDataDetails> nodeIPData = UcmdbServiceProvider.getInstance().getVersionService()
				.getIpDataDetailsByNeId(versionId, neId);

		if (ipAdrresesByNeIds != null && !ipAdrresesByNeIds.containsKey(neId)) {
			ipAdrresesByNeIds.put(neId, new ArrayList<>());
		}

		for (IpDataDetails ipDataDetails : nodeIPData) {
			if (ipDataDetails.getIpData() != null && ipDataDetails.getIpData().getIpAddress() != null) {

				if (CustomNeInterfaceDetails.INTERFACE_NAME_LOOPBACK0
						.equalsIgnoreCase(ipDataDetails.getInterfaceName()))
					customIpDetails.setLoopbBackIP(ipDataDetails.getIpData().getIpAddress());
				else if (ipAdrresesByNeIds != null) {
					ipAdrresesByNeIds.get(neId).add(ipDataDetails.getIpData().getIpAddress());
				}
			}
		}

		return customIpDetails;
	}

	public List<CustomNeProbeDetails> getNeProbeDetails(String neId, String destinationHostName, String versionId)
			throws UcmdbException {
		if (neId == null || neId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.input", "HqCeRelation"));
		List<CustomNeProbeDetails> result = new ArrayList<>();

		Collection<CommandInstance> instances = UcmdbServiceProvider.getInstance().getCommandInstanceService()
				.getCommandInstancesById(neId, "PROBE", versionId);
		if (instances != null)
			instances.forEach(instance -> result.add(_convertToCustomNeProbeDetails(instance)));
		return result;
	}

	private CustomNeProbeDetails _convertToCustomNeProbeDetails(CommandInstance instance) {

		CustomNeProbeDetails neProbeDetails = new CustomNeProbeDetails();
		Map<String, ParameterInstance> valuesByParamter = UcmdbServiceProvider.getInstance().getCommandInstanceService()
				.getGroupedParameterInstancesByParameterId(instance.getId());

		if (valuesByParamter.containsKey("PROBEID"))
			neProbeDetails.setProbeId(valuesByParamter.get("PROBEID").getParameterValue());
		if (valuesByParamter.containsKey("PROBENAME"))
			neProbeDetails.setProbeName(valuesByParamter.get("PROBENAME").getParameterValue());
		if (valuesByParamter.containsKey("PROBEOWNER"))
			neProbeDetails.setProbeOwner(valuesByParamter.get("PROBEOWNER").getParameterValue());
		if (valuesByParamter.containsKey("ROUTERPROBENAME"))
			neProbeDetails.setNeProbeName(valuesByParamter.get("ROUTERPROBENAME").getParameterValue());

		return neProbeDetails;
	}

	public HqCeRelation saveOrUpdateHqCeRelation(InvHqCeRelation invHqCeRelation) throws UcmdbException {
		try {

			HqCeRelation hqCeRelation = _convertToHqCeRelation(invHqCeRelation);
			validateHqCeRelationFields(hqCeRelation);

			boolean isNew = (hqCeRelation.getId() == null || hqCeRelation.getId().isEmpty());

			if (isNew) {
				hqCeRelation.setId(getIdStatic());
			} else if (!getRepository().existsById(hqCeRelation.getId())) {
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.doesnotexist", "HqCeRelation"));
			}

			validateHqCeRelationUniqueness(hqCeRelation);
			hqCeRelation.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
			return getRepository().save(hqCeRelation);

		} catch (UcmdbException e) {
			throw e;
		} catch (Exception e) {
			getLogger().error("Error saving HqCeRelation", e);
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.error.saving", "HqCeRelation")
					+ ": " + e.getMessage(), e);
		}
	}

	private void validateHqCeRelationFields(HqCeRelation hqCeRelation) throws UcmdbException {

		if (hqCeRelation == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.input", "HqCeRelation"));
		}
		if (hqCeRelation.getCeCustomerId() == null || hqCeRelation.getCeCustomerId().isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "CE Customer Id"));
		}
		if (hqCeRelation.getHqCustomerId() == null || hqCeRelation.getHqCustomerId().isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "HQ Customer Id"));
		}
		if (hqCeRelation.getHqId() == null || hqCeRelation.getHqId().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "HQ ID"));
		}
		if (hqCeRelation.getCeId() == null || hqCeRelation.getCeId().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "CE ID"));
		}

		if (hqCeRelation.getDescription() != null && hqCeRelation.getDescription().length() > 4000) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.error.maxsize", "Description", "4000"));
		}

		if (hqCeRelation.getRequestId() == null || hqCeRelation.getRequestId().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "Request Id"));
		}

		if (hqCeRelation.getSubmitter() == null || hqCeRelation.getSubmitter().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "Submitter"));
		}

		if (hqCeRelation.getChangedby() == null || hqCeRelation.getChangedby().isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.missing.mandatory", "Last Modified By"));
		}

	}

	private void validateHqCeRelationUniqueness(HqCeRelation clientHqCeRelation) throws UcmdbException {
	    if (clientHqCeRelation == null)
	        return;

	    QHqCeRelation q = QHqCeRelation.hqCeRelation;

	    BooleanBuilder predicate = new BooleanBuilder();

	    if (clientHqCeRelation.getId() != null) {
	        predicate.and(q.id.ne(clientHqCeRelation.getId()));
	    }

	    predicate.and(q.hqId.eq(clientHqCeRelation.getHqId()))
	             .and(q.hqType.eq(clientHqCeRelation.getHqType()))
	             .and(q.ceId.eq(clientHqCeRelation.getCeId()))
	             .and(q.ceType.eq(clientHqCeRelation.getCeType()))
	             .and(q.versionId.eq(clientHqCeRelation.getVersionId()));

	    if (clientHqCeRelation.getProbeId() != null) {
	        predicate.and(q.probeId.eq(clientHqCeRelation.getProbeId()));
	    } else {
	        predicate.and(q.probeId.isNull());
	    }

	    HqCeRelation duplicate = getJPAQueryFactory()
	            .selectFrom(q)
	            .where(predicate)
	            .fetchFirst();

	    if (duplicate != null) {
	        throw new UcmdbException(
	                UcmdbI18nManager.getTextParam(
	                        "ucmdb.exception.hq.ce.relation.duplication",
	                        clientHqCeRelation.getHqName(),
	                        clientHqCeRelation.getCeName()
	                )
	        );
	    }
	}



	private HqCeRelation _convertToHqCeRelation(InvHqCeRelation invHqCeRelation) {
		if (invHqCeRelation == null) {
			return null;
		}

		HqCeRelation hqCeRelation = new HqCeRelation();

		hqCeRelation.setId(invHqCeRelation.getId());
		hqCeRelation.setCeCustomerId(invHqCeRelation.getCeCustomerId());
		hqCeRelation.setHqCustomerId(invHqCeRelation.getHqCustomerId());
		hqCeRelation.setHqType(invHqCeRelation.getHqType());
		hqCeRelation.setHqId(invHqCeRelation.getHqNodeId());
		hqCeRelation.setHqName(invHqCeRelation.getHqName());
		hqCeRelation.setCeType(invHqCeRelation.getCeType());
		hqCeRelation.setCeId(invHqCeRelation.getCeNodeId());
		hqCeRelation.setCeName(invHqCeRelation.getCeName());
		hqCeRelation.setCeWanIp(invHqCeRelation.getCeWanIp());
		hqCeRelation.setDescription(invHqCeRelation.getDescription());
		hqCeRelation.setVersionId(invHqCeRelation.getVersionId());

		if (invHqCeRelation.getLightNodeInterface() != null) {
			hqCeRelation.setNeInterfaceType(invHqCeRelation.getNeInterfaceType());
			hqCeRelation.setInterfaceId(invHqCeRelation.getInterfaceId());
			hqCeRelation.setInterfaceKey(invHqCeRelation.getInterfaceKey());
			hqCeRelation.setInterfaceName(invHqCeRelation.getInterfaceName());
		}

		hqCeRelation.setProbeId(invHqCeRelation.getProbe_Id());

		hqCeRelation.setRequestId(invHqCeRelation.getRequestId());
		hqCeRelation.setSubmitter(invHqCeRelation.getSubmitter());

		if (invHqCeRelation.getWostatusdescription() != null) {
			hqCeRelation.setWoStatusDescription(invHqCeRelation.getWostatusdescription().toString());
		}

		hqCeRelation.setNetStatus(invHqCeRelation.getStatusName());
		hqCeRelation.setChangedby(invHqCeRelation.getChangedby());
		hqCeRelation.setChangedate(invHqCeRelation.getChangedate());
		hqCeRelation.setInsertdate(invHqCeRelation.getInsertdate());
		hqCeRelation.setInsertBy(invHqCeRelation.getInsertBy());

		return hqCeRelation;

	}

}
