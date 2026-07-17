package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QOspf;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfCommand;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfNextHop;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfCommand;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfNextHop;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.version.OspfRoutingProtocolRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class OspfRoutingProtocolService
		extends UcmdbGenericEntityService<OspfRoutingProtocol, String, OspfRoutingProtocolRepository> {

	@Autowired
	private OspfEntriesService ospfEntriesService;
	@Autowired
	private OspfService ospfService;
	@Autowired
	private OspfNextHopService ospfNextHopService;
	@Autowired
	private OspfCommandService ospfCommandService;

	public List<OspfRoutingProtocol> findByRouterIdAndVersionId(String routerId, String versionId) {
		return getRepository().findByRouterIdAndVersionId(routerId, versionId);
	}

	public List<OspfRoutingProtocol> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}

	public OspfRoutingProtocol findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public void deleteOspfRoutingProtocol(OspfRoutingProtocol ospfRoutingPro) {
		if (ospfRoutingPro.getId() != null) {
			List<String> ospfIdsToDelete = new ArrayList<String>();
			OspfRoutingProtocol ospfRoutingProtocol = findByRouterIdAndVersionId(ospfRoutingPro.getId(),
					ospfRoutingPro.getVersionId()).get(0);

			if (ospfRoutingProtocol != null) {
				List<OspfEntries> ospfRoutingProtocolEntries = ospfEntriesService
						.findByOspfIdAndVersionId(ospfRoutingPro.getId(), ospfRoutingPro.getVersionId());
				delete(ospfRoutingPro);

				for (OspfEntries entry : ospfRoutingProtocolEntries)
					if (entry.getOspfInterfaceId() != null)
						ospfIdsToDelete.add(entry.getOspfInterfaceId());
			}

			delete(ospfRoutingProtocol);

			// delete Ospf interface protocol
			for (String ospfId : ospfIdsToDelete) {
				Ospf ospf = ospfService.loadById(ospfId);
				if (ospf != null)
					ospfService.delete(ospf);
			}
		}
	}

	public void validateProcessId(String id, int processId) throws UcmdbException {
		if (processId == 0)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.process.id.validator"));

		if (processIdExist(id, processId))
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.process.id.exist"));
	}

	public boolean processIdExist(String id, int processId) {
		Optional<OspfRoutingProtocol> e = getRepository().findByProcessId(processId);

		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}
	
	public void deleteOspfRoutingProtocol(String ospfRoutingId, String versionId) {
		if (ospfRoutingId != null) {
			List<String> ospfIdsToDelete = new ArrayList<String>();

			OspfRoutingProtocol ospfRoutingProtocol = findByIdAndVersionId(ospfRoutingId, versionId);

			if (ospfRoutingProtocol != null) {
				delete(ospfRoutingProtocol);

				for (OspfEntries entry : ospfEntriesService
						.findAnyMatching(QOspfEntries.ospfEntries.ospfId.eq(ospfRoutingId)))
					if (entry.getOspfInterfaceId() != null)
						ospfIdsToDelete.add(entry.getOspfInterfaceId());
			}
//			getVersionRegistry().getOspfRoutingProtocolRepository().remove(versionId, ospfRoutingProtocol);

			// delete Ospf interface protocol
			for (String ospfId : ospfIdsToDelete) {
				Ospf ospf = getOspfById(ospfId, versionId);
				if (ospf != null)
					ospfService.delete(ospf);
//					VersionUpdateManager.getInstance().removeOspf(versionId, ospf.getNepInterfaceId());

			}
		}
	}

	private Ospf getOspfById(String ospfId, String versionId) {
		Ospf ospf = null;

		Iterable<Ospf> listOspf = ospfService.findAnyMatching(QOspf.ospf.versionId.eq(versionId));

		if (listOspf != null && listOspf.iterator().hasNext())
			for (Ospf o : listOspf)
				if (o.getId().equals(ospfId)) {
					ospf = o;
					break;
				}

		return ospf;
	}

	private OspfRoutingProtocol saveOspfRoutingProtocol(OspfRoutingProtocol ospfRoutingProtocol,
			boolean processRoutingTable) throws UcmdbException {
		Collection<OspfRoutingProtocol> listOspf = getOspfRoutingByNodeId(ospfRoutingProtocol.getVersionId(),
				ospfRoutingProtocol.getNodeId());
		StringBuffer stringBuffer = new StringBuffer();
		List<Integer> processIds = new ArrayList<Integer>();

//		for (OspfRoutingProtocol ospfRoutingProtocol : ospfRoutingProtocols) {
		if (ospfRoutingProtocol.getProcessId() == null)
			stringBuffer.append("Process Id must be filled ");
		if (processIds.contains(ospfRoutingProtocol.getProcessId()))
			stringBuffer.append("Process Id " + ospfRoutingProtocol.getProcessId() + " already exist ");

		processIds.add(ospfRoutingProtocol.getProcessId());
//		}

		for (OspfRoutingProtocol routingProtocol : listOspf) {
			String ospfRoutingId = routingProtocol.getId();
			OspfRoutingProtocol ospfRoutingProtocol_ = findByIdAndVersionId(ospfRoutingId,
					ospfRoutingProtocol.getVersionId());

//			if (ospfRoutingProtocol_ != null) {
//				delete(ospfRoutingProtocol_);

//				getAddPersister().removeOspfInstance(ospfRoutingId);
//				getDeletePersister().addOspfRoutingProtocol(ospfRoutingProtocol);
//				NepRegistry.getVersion().getOspfRoutingProtocolRepository().remove(versionId, ospfRoutingProtocol);
//			}
		}

//		for (OspfRoutingProtocol routingProtocol : ospfRoutingProtocols) {
		if (ospfRoutingProtocol.getId() == null
				|| (ospfRoutingProtocol.getId().isEmpty() && "".equals(ospfRoutingProtocol.getId())))
			ospfRoutingProtocol.setId(getIdStatic());

		for (OspfEntries ospfEntry : ospfEntriesService
				.findAnyMatching(QOspfEntries.ospfEntries.ospfId.eq(ospfRoutingProtocol.getId())))
			ospfEntriesService.delete(ospfEntry);

		for (OspfNextHop nextHop : ospfNextHopService
				.findAnyMatching(QOspfNextHop.ospfNextHop.ospfId.eq(ospfRoutingProtocol.getId())))
			ospfNextHopService.delete(nextHop);

		for (OspfCommand command : ospfCommandService
				.findAnyMatching(QOspfCommand.ospfCommand.ospfId.eq(ospfRoutingProtocol.getId())))
			ospfCommandService.delete(command);

		super.save(ospfRoutingProtocol);

		for (OspfEntries ospfEntry : ospfRoutingProtocol.getOspfEntries()) {
			ospfEntry.setId(getIdStatic());
			ospfEntry.setVersionId(ospfRoutingProtocol.getVersionId());
			ospfEntry.setOspfId(ospfRoutingProtocol.getId());
			ospfEntriesService.save(ospfEntry);
		}

		for (OspfNextHop nextHop : ospfRoutingProtocol.getOspfNextHops()) {
			nextHop.setId(getIdStatic());
			nextHop.setVersionId(ospfRoutingProtocol.getVersionId());
			nextHop.setOspfId(ospfRoutingProtocol.getId());
			ospfNextHopService.save(nextHop);
		}

		for (OspfCommand command : ospfRoutingProtocol.getOspfCommands()) {
			command.setId(getIdStatic());
			command.setVersionId(ospfRoutingProtocol.getVersionId());
			command.setOspfId(ospfRoutingProtocol.getId());
			ospfCommandService.save(command);
		}

		if (processRoutingTable)
			processRoutingTable(RoutingProtocolType.OSPFPROTOCOL, ospfRoutingProtocol.getVersionId());

		if (stringBuffer.length() != 0)
			throw new UcmdbException(stringBuffer.toString());

		return ospfRoutingProtocol;
	}

	private void processRoutingTable(RoutingProtocolType protocolType, String versionId) throws UcmdbException {
		List<RoutingProtocolType> protocolsForReRouting = new ArrayList<RoutingProtocolType>();
		protocolsForReRouting.add(protocolType);
//		routingTableManager.updateRoutingTables(protocolsForReRouting, null, false, versionId);
	}

	public Collection<OspfRoutingProtocol> getOspfRoutingByNodeId(String versionId, String nodeId) {
		if (nodeId == null)
			return new ArrayList<>();
		BooleanExpression ospfRoutingBe = QOspfRoutingProtocol.ospfRoutingProtocol.isNotNull()
				.and(QOspfRoutingProtocol.ospfRoutingProtocol.nodeId.eq(nodeId))
				.and(QOspfRoutingProtocol.ospfRoutingProtocol.versionId.eq(versionId));
		return findAnyMatching(ospfRoutingBe);
	}

	@Override
	public OspfRoutingProtocol save(OspfRoutingProtocol entity) {
		try {
			return saveOspfRoutingProtocol(entity, true);
		} catch (UcmdbException e) {
			getLogger().error("Error saving OSPF Routing Protocol: ", e);
			return null;
		}
	}
	
	public List<Integer> getProcessIdsByNodeIdAndVersionId(String nodeId, String versionId){
		QOspfRoutingProtocol protocol = QOspfRoutingProtocol.ospfRoutingProtocol;
		return getJPAQueryFactory().select(protocol.processId).from(protocol).where(protocol.versionId.eq(versionId)
				.and(protocol.nodeId.eq(nodeId))).fetch();
	}
	
	public Boolean checkIfProcessIdExists(String nodeId, String versionId, Integer processId) {
		QOspfRoutingProtocol protocol = QOspfRoutingProtocol.ospfRoutingProtocol;
		return getRepository().exists(protocol.versionId.eq(versionId)
				.and(protocol.nodeId.eq(nodeId))
				.and(protocol.processId.eq(processId)));
	}
}