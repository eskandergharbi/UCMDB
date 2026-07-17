package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.InvBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.QInvBoardType;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.LightServiceTypeEquipmentType;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.QServiceTypeHardware;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.QServiceTypeHardwareInfo;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceTypeHardware;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceTypeHardwareInfo;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.TransferredServiceTypeBoardType;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.TransferredServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.TransferredServiceTypeHardware;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.TransferredServiceTypeHardwareInfo;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.QSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.QServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.serviceaccount.InvServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.repository.common.ServiceTypeConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.SubscriberService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.common.serviceaccount.ServiceTypeHardwareInfoService;
import com.nettom.ace.ucmdb.domain.service.common.serviceaccount.ServiceTypeHardwareService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class ServiceTypeConfigurationService
		extends UcmdbGenericEntityService<ServiceTypeConfiguration, String, ServiceTypeConfigurationRepository> {

	@Autowired
	private SubscriberService subscriberService;
	@Autowired
	private ServiceTypeHardwareService serviceTypeHardwareService;
	@Autowired
	private ServiceTypeHardwareInfoService serviceTypeHardwareInfoService;
	@Autowired
	private InvBoardTypeService invBoardTypeService;

	public ServiceTypeConfiguration saveServiceTypeConfiguration(InvServiceTypeConfiguration entity)
			throws UcmdbException {
		ServiceTypeConfiguration serviceTypeConfiguration = null;
		if (entity.getId() != null) {
			serviceTypeConfiguration = getRepository().findById(entity.getId()).orElse(null);
		} else {
			serviceTypeConfiguration = new ServiceTypeConfiguration();
			serviceTypeConfiguration.setId(getIdStatic());
		}

		if (entity.getId() != null) {
			long subscriberNb = subscriberService
					.countAnyMatching(QSubscriber.subscriber.serviceTypeId.eq(entity.getId()));

			if (subscriberNb > 0)
				throw new UcmdbException(
						"Service Type cannot be updated because it is assigned to 1 or more customer services");
		}

		serviceTypeConfiguration.setServiceType(entity.getServiceType());
//		invServiceTypeConfiguration.setServiceTypes(entity.getServiceTypes());
		serviceTypeConfiguration.setServiceTechnology(entity.getServiceTechnology());
//		invServiceTypeConfiguration.setSlaCategories(entity.getSlaCategories());
		serviceTypeConfiguration.setChangedate(entity.getChangedate());
		serviceTypeConfiguration.setChangedby(entity.getChangedby());
		serviceTypeConfiguration.setInsertBy(entity.getInsertBy());
		serviceTypeConfiguration.setInsertdate(entity.getInsertdate());

		String result = "";
		if (entity.getSlaConfigurationCategries() != null && !entity.getSlaConfigurationCategries().isEmpty()) {
			for (String category : Arrays.asList(entity.getSlaConfigurationCategries().split(","))) {
//				try {
				if (UcmdbServiceProvider.getInstance().getSlaConfigurationService().findByName(category.trim()).size() > 0) {
					String id = UcmdbServiceProvider.getInstance().getSlaConfigurationService().findByName(category.trim())
							.get(0).getId();
					result += id + ",";
				}
//				}catch(Exception ex) {
//					ex.printStackTrace();
//				}
			}
		}

		if (!result.isEmpty()) {
			if (result.endsWith(","))
				result = result.substring(0, result.length() - 1);
			serviceTypeConfiguration.setSlaConfigurationIds(result);
		}
		serviceTypeConfiguration.setClassOfService(entity.getClassOfService());

		convertToTransferredServiceTypeConfiguration(serviceTypeConfiguration);

		try {
			save(serviceTypeConfiguration);
		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return serviceTypeConfiguration;
	}

	private InvServiceTypeConfiguration convertToTransferredServiceTypeConfiguration(
			ServiceTypeConfiguration serviceTypeConfiguration) throws UcmdbException {

//		List<String> slaIds = Arrays.asList(serviceTypeConfiguration.getSlaConfigurationIds().split(","));

		Map<String, List<TransferredServiceTypeHardware>> serviceTypeHardwareByServiceTypeId = new HashMap<>();

		List<ServiceTypeHardware> typeHardwares = serviceTypeHardwareService.findAnyMatching(
				QServiceTypeHardware.serviceTypeHardware.serviceTypeId.eq(serviceTypeConfiguration.getId()));

		List<ServiceTypeHardwareInfo> typeHardwareInfos = serviceTypeHardwareInfoService
				.findAnyMatching(QServiceTypeHardwareInfo.serviceTypeHardwareInfo.serviceTypeHardwareId
						/* .eq(serviceTypeConfiguration.getId()) */
						.in(typeHardwares.stream().map(ServiceTypeHardware::getId).collect(Collectors.toSet())));

		Map<String, INodeType> inodeTypesById = new HashMap<>();

//		for(Collection<INodeType> nodeTypes: getAllNodeTypes().values())
//			inodeTypesById.putAll(nodeTypes.stream().collect(Collectors.toMap(INodeType::getId, e->e)));

		Map<String, Set<String>> portTypes = new HashMap<>();

		String separator = ",";

		Map<String, InvBoardType> globalBoardIds = new HashMap<>();

		Map<String, ServiceTypeHardwareInfo> serviceTypeHwDetailsByBoardId = new HashMap<>();
		for (ServiceTypeHardwareInfo serviceTypeHardwareInfo : typeHardwareInfos) {
			List<InvBoardType> lstBoardType = invBoardTypeService.findAnyMatching(
					QInvBoardType.invBoardType.boardTypeId.eq(serviceTypeHardwareInfo.getBoardTypeId()));

			globalBoardIds.put(lstBoardType.get(0).getBoardTypeId(), lstBoardType.get(0));

			String hardwareInfoKey = serviceTypeHardwareInfo.getServiceTypeHardwareId() + separator
					+ serviceTypeHardwareInfo.getBoardTypeId() + separator + serviceTypeHardwareInfo.getCatalogId();
			if (!portTypes.containsKey(hardwareInfoKey))
				portTypes.put(hardwareInfoKey, new HashSet<>());
			portTypes.get(hardwareInfoKey).add(serviceTypeHardwareInfo.getPortType());
			serviceTypeHwDetailsByBoardId.put(hardwareInfoKey, serviceTypeHardwareInfo);
		}

		Map<String, List<TransferredServiceTypeHardwareInfo>> transferredServiceTypeHardwareInfoByServiceTypeHwId = new HashMap<>();

		for (String key : portTypes.keySet()) {
			String serviceTypeHwId = key.split(separator)[0];
			String boardTypeId = key.split(separator)[1];
			ServiceTypeHardwareInfo serviceTypeHardwareInfo = serviceTypeHwDetailsByBoardId.get(key);

			if (serviceTypeHardwareInfo == null)
				continue;

			String catalogId = serviceTypeHardwareInfo.getCatalogId();

			if (!inodeTypesById.containsKey(catalogId))
				continue;

			INodeType iNodeType = inodeTypesById.get(catalogId);
			LightServiceTypeEquipmentType lightServiceTypeEquipmentType = new LightServiceTypeEquipmentType(
					serviceTypeHardwareInfo.getNodeType(), serviceTypeHardwareInfo.getTypeCategory());

			InvBoardType boardType = globalBoardIds.get(boardTypeId);
			TransferredServiceTypeBoardType transferredServiceTypeBoardType = new TransferredServiceTypeBoardType(
					boardType.getBoardTypeId(), boardType.getBoardTypeCode());
			TransferredServiceTypeHardwareInfo transferredServiceTypeHardwareInfo = new TransferredServiceTypeHardwareInfo(
					transferredServiceTypeBoardType, lightServiceTypeEquipmentType, iNodeType, portTypes.get(key));

			if (!transferredServiceTypeHardwareInfoByServiceTypeHwId.containsKey(serviceTypeHwId))
				transferredServiceTypeHardwareInfoByServiceTypeHwId.put(serviceTypeHwId, new ArrayList<>());
			transferredServiceTypeHardwareInfoByServiceTypeHwId.get(serviceTypeHwId)
					.add(transferredServiceTypeHardwareInfo);

		}

		for (ServiceTypeHardware serviceTypeHardware : typeHardwares) {
			if (!serviceTypeHardwareByServiceTypeId.containsKey(serviceTypeHardware.getServiceTypeId()))
				serviceTypeHardwareByServiceTypeId.put(serviceTypeHardware.getServiceTypeId(), new ArrayList<>());

			TransferredServiceTypeHardware transferredServiceTypeHardware = new TransferredServiceTypeHardware(
					serviceTypeHardware.getId(), serviceTypeHardware.getInsertBy(), serviceTypeHardware.getInsertdate(),
					serviceTypeHardware.getChangedby(), serviceTypeHardware.getChangedate(),
					serviceTypeHardware.getMediumType(),
					transferredServiceTypeHardwareInfoByServiceTypeHwId.get(serviceTypeHardware.getId()),
					serviceTypeHardware.getServiceTypeId());
			serviceTypeHardwareByServiceTypeId.get(serviceTypeHardware.getServiceTypeId())
					.add(transferredServiceTypeHardware);
		}

		return new InvServiceTypeConfiguration(serviceTypeConfiguration.getId(),
				serviceTypeConfiguration.getSlaConfigurationIds(), serviceTypeConfiguration.getServiceType(),
				serviceTypeConfiguration.getServiceTechnology());

//		return new TransferredServiceTypeConfiguration(serviceTypeConfiguration.getId(), serviceTypeConfiguration.getInsertBy(), serviceTypeConfiguration.getInsertdate(), serviceTypeConfiguration.getChangedby(), serviceTypeConfiguration.getChangedate(), serviceTypeConfiguration.getServiceType(), slaConfiguration,serviceTypeConfiguration.getClassOfServices(),serviceTypeHardwareByServiceTypeId.get(serviceTypeConfiguration.getId()),
//				serviceTypeConfiguration.getServiceTechnology());
	}
	public TransferredServiceTypeConfiguration convertToTransferredServiceTypeConfiguration_(
			ServiceTypeConfiguration serviceTypeConfiguration) throws UcmdbException {

		if (serviceTypeConfiguration == null)
			return null;

		List<SlaConfiguration> allSlaConfiguration = UcmdbServiceProvider.getInstance().getSlaConfigurationService_().findAll();
		Map<String, SlaConfiguration> slaConfigurationById = allSlaConfiguration.stream()
				.collect(Collectors.toMap(SlaConfiguration::getId, e -> e));

		List<SlaConfiguration> slaConfiguration = new ArrayList<>();
		for (String slaId : serviceTypeConfiguration.getSlaIdsAsList())
			slaConfiguration.add(slaConfigurationById.get(slaId));

		Map<String, List<TransferredServiceTypeHardware>> serviceTypeHardwareByServiceTypeId = new HashMap<>();
		List<ServiceTypeHardware> typeHardwares = serviceTypeHardwareService.findAnyMatching(
				QServiceTypeHardware.serviceTypeHardware.serviceTypeId.eq(serviceTypeConfiguration.getId()));

		
		List<ServiceTypeHardwareInfo> typeHardwareInfos =serviceTypeHardwareInfoService
				.findAnyMatching(QServiceTypeHardwareInfo.serviceTypeHardwareInfo.serviceTypeHardwareId
						/* .eq(serviceTypeConfiguration.getId()) */
						.in(typeHardwares.stream().map(ServiceTypeHardware::getId).collect(Collectors.toSet()))); 

		Map<String, INodeType> inodeTypesById = new HashMap<>();

//		for(Collection<INodeType> nodeTypes: getAllNodeTypes().values())
//			inodeTypesById.putAll(nodeTypes.stream().collect(Collectors.toMap(INodeType::getId, e->e)));

		Map<String, Set<String>> portTypes = new HashMap<>();

		String separator = ",";

		Map<String, InvBoardType> globalBoardIds = new HashMap<>();

		Map<String, ServiceTypeHardwareInfo> serviceTypeHwDetailsByBoardId = new HashMap<>();
		for (ServiceTypeHardwareInfo serviceTypeHardwareInfo : typeHardwareInfos) {
			List<InvBoardType> lstBoardType = invBoardTypeService.findAnyMatching(
					QInvBoardType.invBoardType.boardTypeId.eq(serviceTypeHardwareInfo.getBoardTypeId()));

			globalBoardIds.put(lstBoardType.get(0).getBoardTypeId(), lstBoardType.get(0));

			String hardwareInfoKey = serviceTypeHardwareInfo.getServiceTypeHardwareId() + separator
					+ serviceTypeHardwareInfo.getBoardTypeId() + separator + serviceTypeHardwareInfo.getCatalogId();
			if (!portTypes.containsKey(hardwareInfoKey))
				portTypes.put(hardwareInfoKey, new HashSet<>());
			portTypes.get(hardwareInfoKey).add(serviceTypeHardwareInfo.getPortType());
			serviceTypeHwDetailsByBoardId.put(hardwareInfoKey, serviceTypeHardwareInfo);
		}

		Map<String, List<TransferredServiceTypeHardwareInfo>> transferredServiceTypeHardwareInfoByServiceTypeHwId = new HashMap<>();

		for (String key : portTypes.keySet()) {
			String serviceTypeHwId = key.split(separator)[0];
			String boardTypeId = key.split(separator)[1];
			ServiceTypeHardwareInfo serviceTypeHardwareInfo = serviceTypeHwDetailsByBoardId.get(key);

			if (serviceTypeHardwareInfo == null)
				continue;

			String catalogId = serviceTypeHardwareInfo.getCatalogId();

			if (!inodeTypesById.containsKey(catalogId))
				continue;

			INodeType iNodeType = inodeTypesById.get(catalogId);
			LightServiceTypeEquipmentType lightServiceTypeEquipmentType = new LightServiceTypeEquipmentType(
					serviceTypeHardwareInfo.getNodeType(), serviceTypeHardwareInfo.getTypeCategory());

			InvBoardType boardType = globalBoardIds.get(boardTypeId);
			TransferredServiceTypeBoardType transferredServiceTypeBoardType = new TransferredServiceTypeBoardType(
					boardType.getBoardTypeId(), boardType.getBoardTypeCode());
			TransferredServiceTypeHardwareInfo transferredServiceTypeHardwareInfo = new TransferredServiceTypeHardwareInfo(
					transferredServiceTypeBoardType, lightServiceTypeEquipmentType, iNodeType, portTypes.get(key));

			if (!transferredServiceTypeHardwareInfoByServiceTypeHwId.containsKey(serviceTypeHwId))
				transferredServiceTypeHardwareInfoByServiceTypeHwId.put(serviceTypeHwId, new ArrayList<>());
			transferredServiceTypeHardwareInfoByServiceTypeHwId.get(serviceTypeHwId)
					.add(transferredServiceTypeHardwareInfo);

		}

		for (ServiceTypeHardware serviceTypeHardware : typeHardwares) {
			if (!serviceTypeHardwareByServiceTypeId.containsKey(serviceTypeHardware.getServiceTypeId()))
				serviceTypeHardwareByServiceTypeId.put(serviceTypeHardware.getServiceTypeId(), new ArrayList<>());

			TransferredServiceTypeHardware transferredServiceTypeHardware = new TransferredServiceTypeHardware(
					serviceTypeHardware.getId(), serviceTypeHardware.getInsertBy(), serviceTypeHardware.getInsertdate(),
					serviceTypeHardware.getChangedby(), serviceTypeHardware.getChangedate(),
					serviceTypeHardware.getMediumType(),
					transferredServiceTypeHardwareInfoByServiceTypeHwId.get(serviceTypeHardware.getId()),
					serviceTypeHardware.getServiceTypeId());
			serviceTypeHardwareByServiceTypeId.get(serviceTypeHardware.getServiceTypeId())
					.add(transferredServiceTypeHardware);
		}
		return new TransferredServiceTypeConfiguration(serviceTypeConfiguration.getId(),
				serviceTypeConfiguration.getInsertBy(), serviceTypeConfiguration.getInsertdate(),
				serviceTypeConfiguration.getChangedby(), serviceTypeConfiguration.getChangedate(),
				serviceTypeConfiguration.getServiceType(), slaConfiguration,
				serviceTypeConfiguration.getClassOfServices(),
				serviceTypeHardwareByServiceTypeId.get(serviceTypeConfiguration.getId()),
				serviceTypeConfiguration.getServiceTechnology());

	}

	public List<ServiceTypeConfiguration> getServiceTypeConfigurationByServiceCategories(
			List<ServiceType> serviceCategories) throws UcmdbException {
		try {
			List<BooleanExpression> predicates = new ArrayList<>();
			BooleanExpression predicate;
			for (ServiceType serviceType : serviceCategories) {
				predicate = QServiceTypeConfiguration.serviceTypeConfiguration.classOfService
						.containsIgnoreCase(serviceType.name());
				predicates.add(predicate);
			}
			BooleanExpression predicate1 = null;
			for (BooleanExpression pred : predicates) {
				if (predicate1 == null)
					predicate1 = pred;
				else
					predicate1 = predicate1.or(pred);
			}
			return findAnyMatching(predicate1);
		} catch (Throwable e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", " ServiceTypeConfiguration ")
							+ e.getMessage());
		}
	}
	
	public List<ServiceTypeConfiguration>getServiceTypeConfigurations()throws UcmdbException{
		
		try
		{
			return getServiceTypeConfiguration();
		}
		catch(Throwable e)
		{
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.loading", " ServiceTypeConfiguration ")+ e.getMessage());
		}
	}
	
	public List<ServiceTypeConfiguration> getServiceTypeConfiguration() throws UcmdbException {
		try {
			return getRepository().findAll();
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", " ServiceTypeConfiguration ")
							+ e.getMessage());
		}
	}

	public ServiceTypeConfiguration getServiceType(String serviceTypeName) throws UcmdbException {
		if (serviceTypeName == null)

			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "serviceType"));

		try {
			return findAnyMatching(
					QServiceTypeConfiguration.serviceTypeConfiguration.serviceType.equalsIgnoreCase(serviceTypeName))
							.stream().findFirst().orElse(null);

		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", " ServiceTypeConfiguration ")
							+ e.getMessage());
		}
	}
	
}
