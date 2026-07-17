package com.nettom.ace.ucmdb.domain.service.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.CustomNeInterfaceDetails;
import com.nettom.ace.ucmdb.domain.dto.LightIpData;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeProbeDetails;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPType;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QNodeInterfacesView;
import com.nettom.ace.ucmdb.domain.repository.view.InvHqCeRelationRepository;
import com.nettom.ace.ucmdb.domain.service.CommandInstanceService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.Tuple;

@Service
public class InvHqCeRelationService
		extends UcmdbGenericEntityService<InvHqCeRelation, String, InvHqCeRelationRepository> {

	@Autowired
	private CommandInstanceService commandInstanceService;

	public InvHqCeRelation findbyId(String id) {
		return getRepository().findById(id).orElse(null);
	}

	public InvHqCeRelation findByRequestId(String requestId) {
		return getRepository().findByRequestId(requestId).orElse(null);
	}

	public String fetchLoopBackIP(String nodeId, String versionId) {
		QIPData ipData = QIPData.iPData;
		QNodeInterfacesView nodeInterfaces = QNodeInterfacesView.nodeInterfacesView;

		List<String> ipAddresses = getJPAQueryFactory().select(ipData.ipAddress).from(nodeInterfaces).innerJoin(ipData)
				.on(nodeInterfaces.ipDataId.eq(ipData.id))
				.where(nodeInterfaces.interfaceName.eq(CustomNeInterfaceDetails.INTERFACE_NAME_LOOPBACK0)
						.and(nodeInterfaces.nodeId.eq(nodeId).and(ipData.versionId.eq(versionId))))
				.fetch();

		return ipAddresses.isEmpty() ? null : ipAddresses.get(0);
	}

	public String fetchMonitoredValue(String ceId) {
		QElementAdditionalInfo info = QElementAdditionalInfo.elementAdditionalInfo;

		List<String> monitoredValues = getJPAQueryFactory().select(info.value).distinct().from(info)
				.where(info.elementId.eq(ceId).and(info.attribute.eq("Monitored"))).fetch();

		return monitoredValues.isEmpty() ? null : monitoredValues.get(0);
	}

	public InvIPData getNeIpDetails(String neId, String versionId) throws UcmdbException {

		InvIPData result = new InvIPData();
		result.setNodeId(neId);

		QIPData ipData = QIPData.iPData;
		QNodeInterfacesView nodeInterfaces = QNodeInterfacesView.nodeInterfacesView;

		List<Tuple> ipTuples = getJPAQueryFactory().select(ipData.ipAddress, nodeInterfaces.interfaceName)
				.from(nodeInterfaces).innerJoin(ipData).on(nodeInterfaces.ipDataId.eq(ipData.id))
				.where(nodeInterfaces.nodeId.eq(neId)

						.and(ipData.versionId.eq(versionId)))
				.fetch();

		String loopbackIp = null;
		List<String> wanIps = new ArrayList<>();

		for (Tuple t : ipTuples) {
			String ip = t.get(ipData.ipAddress);
			String iface = t.get(nodeInterfaces.interfaceName);

			if (CustomNeInterfaceDetails.INTERFACE_NAME_LOOPBACK0.equals(iface)) {
				loopbackIp = ip;
			} else {
				wanIps.add(ip);
			}
		}

		if (loopbackIp != null) {
			result.setLoopbBackIP(loopbackIp);
		}

		NetworkService networkService = UcmdbServiceProvider.getInstance().getNetworkService();

		for (String ip : wanIps) {
			LightIpData lightIpData = new LightIpData();
			lightIpData.setIpAddress(ip);

			if (IPType.Public.equals(networkService.getIPType(lightIpData))) {
				result.getWanIps().add(ip);
			}
		}

		return result;
	}

	public List<CustomNeProbeDetails> getProdeDetails(String neId, String versionId) throws UcmdbException {
		if (neId == null || neId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "HqCeRelation"));
		List<CustomNeProbeDetails> result = new ArrayList<>();

		Collection<CommandInstance> instances = UcmdbServiceProvider.getInstance().getInvQosConfigurationService()
				.getCommandInstancesById(neId, "PROBE", versionId);
		if (instances != null)
			instances.forEach(instance -> result.add(_convertToCustomNeProbeDetails(instance)));
		return result;
	}

	private CustomNeProbeDetails _convertToCustomNeProbeDetails(CommandInstance instance) {

		CustomNeProbeDetails neProbeDetails = new CustomNeProbeDetails();
		Map<String, ParameterInstance> valuesByParamter = commandInstanceService
				.getGroupedParameterInstancesByParameterId(instance.getId()); // service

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
}
