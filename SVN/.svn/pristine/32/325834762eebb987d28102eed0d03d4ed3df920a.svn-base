package com.nettom.ace.ucmdb.domain.service.network;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfPort;
import com.nettom.ace.ucmdb.domain.repository.network.OdfPortRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OdfPortService extends UcmdbGenericEntityService<OdfPort, String, OdfPortRepository> {

	public List<OdfPort> findByMagazine(String magazine) {
		return findAnyMatching(QOdfPort.odfPort.magazine.eq(magazine));
	}

	public List<OdfPort> findByNodeId(String nodeId, String versionId) {
		return getJPAQueryFactory().select(QOdfPort.odfPort).from(QOdfPort.odfPort).innerJoin(QOdfMagazine.odfMagazine)
				.on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id)).innerJoin(QOdfCabinet.odfCabinet)
				.on(QOdfCabinet.odfCabinet.id.eq(QOdfMagazine.odfMagazine.cabinet)).innerJoin(QOdf.odf)
				.on(QOdf.odf.id.eq(QOdfCabinet.odfCabinet.odfId))
				.where(QOdf.odf.id.eq(nodeId).and(QOdf.odf.versionId.eq(versionId))).fetch();
	}

	public Collection<OdfPort> findFreeByNodeId(String nodeId, String versionId) {
		Collection<OspConnection> exisitingConnections = versionService.getOspConnectionByNode1OrNode2( nodeId,versionId);
		Set<String> usedPorts = Collections.emptySet();
		if(exisitingConnections != null && !exisitingConnections.isEmpty())
			usedPorts = exisitingConnections.stream().map(o -> o.getNodeId().equals(nodeId) ? o.getElement1Id() : o.getElement2Id()).collect(Collectors.toSet());
		
		return getJPAQueryFactory().select(QOdfPort.odfPort).from(QOdfPort.odfPort).innerJoin(QOdfMagazine.odfMagazine)
				.on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id)).innerJoin(QOdfCabinet.odfCabinet)
				.on(QOdfCabinet.odfCabinet.id.eq(QOdfMagazine.odfMagazine.cabinet)).innerJoin(QOdf.odf)
				.on(QOdf.odf.id.eq(QOdfCabinet.odfCabinet.odfId))
				.where(QOdf.odf.id.eq(nodeId).and(QOdf.odf.versionId.eq(versionId)).and(QOdfPort.odfPort.id.notIn(usedPorts))).fetch();
	}

	public OdfPort findByCabinetIdAndKey(String cabinetId, int row, int column) {
		return getJPAQueryFactory().selectFrom(QOdfPort.odfPort)
				.innerJoin(QOdfMagazine.odfMagazine).on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id))
				.where(QOdfMagazine.odfMagazine.cabinet.eq(cabinetId), QOdfPort.odfPort.rowIndex.eq(row), QOdfPort.odfPort.columnIndex.eq(column))
				.fetchFirst();
	}

	public OdfPort getOdfPortByKey( String nodeId, String odfPortKey,String versionId) {
		String[] parts = odfPortKey.split("-");

		Integer row =Integer.valueOf(parts[0]);
		Integer column = Integer.valueOf(parts[1]);
		return getJPAQueryFactory().select(QOdfPort.odfPort).from(QOdfPort.odfPort).innerJoin(QOdfMagazine.odfMagazine)
				.on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id)).innerJoin(QOdfCabinet.odfCabinet)
				.on(QOdfCabinet.odfCabinet.id.eq(QOdfMagazine.odfMagazine.cabinet)).innerJoin(QOdf.odf)
				.on(QOdf.odf.id.eq(QOdfCabinet.odfCabinet.odfId))
				.where(QOdf.odf.id.eq(nodeId),QOdf.odf.versionId.eq(versionId)
						,QOdfPort.odfPort.rowIndex.eq(row), QOdfPort.odfPort.columnIndex.eq(column)).fetch().stream().findFirst().orElse(null);
	
	}
	public void updateOdfMagazinePorts(Collection<OdfPort> ports, String versionId) {

		Map<OdfCabinet, List<OdfPort>> portsByMagazine = ports.stream()
			    .filter(port -> {
			        OdfMagazine magazine = UcmdbServiceProvider.getInstance()
			                .getOdfMagazineService()
			                .loadById(port.getMagazine());
			        return magazine != null && magazine.getCabinet() != null;
			    })
			    .collect(Collectors.groupingBy(port -> {
			        OdfMagazine magazine = UcmdbServiceProvider.getInstance()
			                .getOdfMagazineService()
			                .loadById(port.getMagazine());
			        return UcmdbServiceProvider.getInstance()
			                .getOdfCabinetService()
			                .loadById(magazine.getCabinet());
			    }));

		
		for (Entry<OdfCabinet, List<OdfPort>> entry : portsByMagazine.entrySet()) {
			OdfCabinet cabinet = entry.getKey();
			

			Odf odfBean = versionService.getOdf(versionId,cabinet.getOdfId());
			if (odfBean == null)
				continue;
		//	cabinet = odfBean.getOdfCabinetByName(cabinet.getName());

		    List<OdfMagazine> magazines = UcmdbServiceProvider.getInstance()
	                .getOdfMagazineService().findByCabinetId(cabinet.getId());
			Map<String, OdfPort> mdfPorts = magazines.stream()
					.flatMap(m -> {
						List<OdfPort> ports_ = findByMagazine(m.getId());
						return ports_.stream();
					})
					.collect(Collectors.toMap(OdfPort::getKey, Function.identity()));

			for (OdfPort port : entry.getValue()) {
				OdfPort oldPort = mdfPorts.get(port.getKey());
				if (oldPort == null)
					continue;
				oldPort.setColor(port.getColor());
				oldPort.setPortName(port.getPortName());
				//oldPort.setSubscriberNo(port.getSubscriberNo());
				//oldPort.setSubscriberType(port.getSubscriberType());
				//oldPort.setExchange(port.getExchange());
				oldPort.setDescription(port.getDescription());
				//oldPort.setMsanPort(port.getMsanPort());
				oldPort.setAtbName(port.getAtbName());
				oldPort.setAtbLongitude(port.getAtbLongitude());
				oldPort.setAtbLatitude(port.getAtbLatitude());
				oldPort.setAtbSize(port.getAtbSize());

				save(oldPort);
				//VersionUpdateManager.getInstance().addOdfPort(versionId, oldPort);
			}
			
			UcmdbServiceProvider.getInstance().getOdfService().updateOdfPortCount(odfBean);
		}

	}
	public void addATB(String ftpObjectId, String exchangeCode, String apCode, String portKey, String atbName, String atbSize, String atbLongitude, String atbLatitude, String versionId)
	        throws UcmdbException {
		
		Odf ftp = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(ftpObjectId, versionId);
		if(ftp == null)
			throw new UcmdbException("FTP not found");
		
		OdfPort odfport = getOdfPortByKey( ftp.getID_NPT(), portKey,versionId);
		if(odfport == null)
			throw new UcmdbException("ODF Port not found");
		
		editAtb(odfport.getId(), atbName, atbSize, atbLongitude, atbLatitude, versionId);
		
	}
	public void editAtb(String odfportId, String atbName, String atbSize, String atbLongitude, String atbLatitude, String versionId) throws UcmdbException {
		OdfPort odfport = loadById(odfportId);
		if(odfport != null)
		{
			odfport.setAtbName(atbName);
			odfport.setAtbSize(atbSize);
			odfport.setAtbLongitude(atbLongitude);
			odfport.setAtbLatitude(atbLatitude);
			updateOdfMagazinePorts(Arrays.asList(odfport), versionId);
		}
	}
}
