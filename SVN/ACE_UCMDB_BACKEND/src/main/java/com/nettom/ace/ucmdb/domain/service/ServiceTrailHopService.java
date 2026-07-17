package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.ExchangePairNotFound;
import com.nettom.ace.ucmdb.domain.exception.PrimaryPairNotFound;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.TransferredServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPort;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrailHop;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.version.ServiceTrailHopRepository;
import com.nettom.ace.ucmdb.service.model.exception.ActiveNodeNotFound;
import com.nettom.ace.ucmdb.service.model.exception.OdfNotfound;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ServiceTrailHopService
		extends UcmdbGenericEntityService<ServiceTrailHop, String, ServiceTrailHopRepository> {

	public List<ServiceTrailHop> findByOspConnectionIdAndVersionId(String ospConnectionId, String versionId) {
		return getRepository().findByOspConnectionIdAndVersionId(ospConnectionId, versionId);
	}

	public List<ServiceTrailHop> findByServiceTrailIdAndVersionId(String serviceTrailId, String versionId) {
		return findAnyMatching(QServiceTrailHop.serviceTrailHop.serviceTrailId.eq(serviceTrailId)
				.and(QServiceTrailHop.serviceTrailHop.versionId.eq(versionId)));
	}

	public void validateTrailHop(ServiceTrailHop trailHop) throws UcmdbException {
		if (trailHop.getOrder() == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "order"));
		if (trailHop.getOspConnectionId() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "ospConnection"));
		OspConnection ospConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
				.loadById(trailHop.getOspConnectionId());
		if (ospConnection == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "ospConnection"));
	}

	public List<ServiceTrailHop> getNewConnectivityToActive(String versionId, OpticalSplitter fdh, Odf ap,
			OspPort<?> freeOltFdhPort, TransferredServiceTypeConfiguration transferredServiceTypeConfiguration)
			throws UcmdbException {

		List<ServiceTrailHop> result = new ArrayList<>();

		// Loading Exchange Site
		Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().getExchangeByExchangeCode(versionId,
				ap.getExchangeCode());

		Map<String, Set<String>> acceptableModelsByNeType = null;

		try {
		//To implement
//			acceptableModelsByNeType = fiberConnectivityLoader
//					.getAcceptableModelsByNeTypeMap(transferredServiceTypeConfiguration, ServiceTechnology.Fiber);
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage(), e);
		}

		Map<String, Set<String>> boardTypesHwMapping = null;
		try {
			//To implement
//			boardTypesHwMapping = fiberConnectivityLoader.getBoardTypesHwMapping(transferredServiceTypeConfiguration,
//					ServiceTechnology.Fiber);
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage(), e);

		}
//toImplement 
		List<InvNetworkElement> activeNodes = new ArrayList<InvNetworkElement>();
//		List<InvNetworkElement> activeNodes = fiberConnectivityLoader.getAcceptableExchangeSwitches(
//				transferredServiceTypeConfiguration, acceptableModelsByNeType, versionId, exchange.getCode());

		if (activeNodes == null || activeNodes.isEmpty())
			throw new ActiveNodeNotFound("No active node is found on exchange site in NEP inventroy");
		List<Odf> odfs = UcmdbServiceProvider.getInstance().getOdfService().getOdfsByExchangeCode(versionId,
				ap.getExchangeCode());

		if (odfs == null || odfs.isEmpty())
			throw new OdfNotfound("Odf not found on exchange site");

		odfs = odfs.stream().filter(odf -> FiberDistributionCategoryType.ODF.equals(UcmdbServiceProvider.getInstance().getOdfTypeService().loadById(odf.getType()).getODFTypeCategory()))
				.collect(Collectors.toList());

		if (odfs == null || odfs.isEmpty())
			throw new OdfNotfound("Odf not found on exchange site");

		// Designate active node
		List<OspConnection> fdhPairs = UcmdbServiceProvider.getInstance().getOspConnectionService()
				.getOspConnectionByElementId(versionId, fdh.getID_NPT() + "-" + freeOltFdhPort.getPortKey());
		if ((fdhPairs == null || fdhPairs.isEmpty()))
		//	To implement 
			fdhPairs = null;
//				&& ((NodeInterfaceBean) freeOltFdhPort.getSrcPort()).getID_NPT() != null)
//			fdhPairs = NepServices.getVersionService().getOspConnectionByElementId(versionId,
//					((NodeInterfaceBean) freeOltFdhPort.getSrcPort()).getID_NPT());

		OspConnection fdhPair = fdhPairs != null && !fdhPairs.isEmpty() ? fdhPairs.get(0) : null;
		boolean activePairFound = false;

		for (InvNetworkElement activeNode : activeNodes) {

			for (Odf odf : odfs) {

				if (fdhPair != null && !fdhPair.getNodeId().equals(odf.getID_NPT())
						&& !fdhPair.getNode2Id().equals(odf.getID_NPT()))
					continue;

				List<OspConnection> activePairs = UcmdbServiceProvider.getInstance().getOspConnectionService().getUnusedOspConnectionBetweenNodes(versionId, activeNode.getId(), odf.getID_NPT());

				if (activePairs != null && !activePairs.isEmpty()) {
					activePairFound = true;

					if (freeOltFdhPort != null && fdhPair == null)
						try {
							fdhPair = UcmdbServiceProvider.getInstance().getOspConnectionService().createConnectionBetweenNodes(versionId, odf.getId(), null, fdh.getId(), freeOltFdhPort);
						} catch (UcmdbWarning e1) {
							getLogger().warn(e1.getMessage(), e1);
						}

					if (fdhPair != null) {
						ServiceTrailHop primaryHop = new ServiceTrailHop(activePairs.get(0).getId(), 0, versionId, null);
						ServiceTrailHop secondaryHop = new ServiceTrailHop(fdhPair.getId(), 1, versionId, null);
						return Arrays.asList(primaryHop, secondaryHop);
					}
				}

			}
		}

		if (activePairFound)
			throw new PrimaryPairNotFound();
		else
			throw new ExchangePairNotFound();
	}
	
	

}
