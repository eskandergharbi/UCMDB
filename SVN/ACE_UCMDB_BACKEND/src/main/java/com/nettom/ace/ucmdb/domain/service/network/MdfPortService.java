package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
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
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.QMdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfPort;
import com.nettom.ace.ucmdb.domain.repository.network.MdfPortRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MdfPortService extends UcmdbGenericEntityService<MdfPort, String, MdfPortRepository> {

	public List<MdfPort> findByMagazine(String magazine) {
		return findAnyMatching(QMdfPort.mdfPort.magazine.eq(magazine));
	}

	public List<MdfPort> findByNodeId(String nodeId, String versionId) {
		return getJPAQueryFactory().select(QMdfPort.mdfPort).from(QMdfPort.mdfPort).innerJoin(QMdfMagazine.mdfMagazine)
				.on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id)).innerJoin(QMdfCabinet.mdfCabinet)
				.on(QMdfCabinet.mdfCabinet.id.eq(QMdfMagazine.mdfMagazine.cabinet)).innerJoin(QMdf.mdf)
				.on(QMdf.mdf.id.eq(QMdfCabinet.mdfCabinet.mdfId))
				.where(QMdf.mdf.id.eq(nodeId).and(QMdf.mdf.versionId.eq(versionId))).fetch();
	}

	public Collection<MdfPort> findFreeByNodeId(String nodeId, String versionId) {
		Collection<OspConnection> exisitingConnections = versionService.getOspConnectionByNode1OrNode2( nodeId,versionId);
		Set<String> usedPorts = Collections.emptySet();
		if(exisitingConnections != null && !exisitingConnections.isEmpty())
			usedPorts = exisitingConnections.stream().map(o -> o.getNodeId().equals(nodeId) ? o.getElement1Id() : o.getElement2Id()).collect(Collectors.toSet());
		return getJPAQueryFactory().select(QMdfPort.mdfPort).from(QMdfPort.mdfPort).innerJoin(QMdfMagazine.mdfMagazine)
				.on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id)).innerJoin(QMdfCabinet.mdfCabinet)
				.on(QMdfCabinet.mdfCabinet.id.eq(QMdfMagazine.mdfMagazine.cabinet)).innerJoin(QMdf.mdf)
				.on(QMdf.mdf.id.eq(QMdfCabinet.mdfCabinet.mdfId))
				.where(QMdf.mdf.id.eq(nodeId).and(QMdf.mdf.versionId.eq(versionId)).and(QMdfPort.mdfPort.id.notIn(usedPorts))).fetch();
	}

	public MdfPort findByCabinetIdAndKey(String cabinetId, int row, int column) {
		return getJPAQueryFactory().selectFrom(QMdfPort.mdfPort)
				.innerJoin(QMdfMagazine.mdfMagazine).on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id))
				.where(QMdfMagazine.mdfMagazine.cabinet.eq(cabinetId), QMdfPort.mdfPort.rowIndex.eq(row), QMdfPort.mdfPort.columnIndex.eq(column))
				.fetchFirst();
	}

	public String getBswPair(String mdfPortId, String versionId) {
		MdfPort mdfPort= findAnyMatching(QMdfPort.mdfPort.id.eq(mdfPortId)).stream().findFirst().orElse(null);
		if(mdfPort!=null)
			return mdfPort.getBswPair();
		return null;
	}

	public MdfPort getMdfPortByKey( String nodeId, String mdfPortKey,String versionId) {
		String[] parts = mdfPortKey.split("-");

		Integer row =Integer.valueOf(parts[0]);
		Integer column = Integer.valueOf(parts[1]);
		 return getJPAQueryFactory().select(QMdfPort.mdfPort).from(QMdfPort.mdfPort).innerJoin(QMdfMagazine.mdfMagazine)
				.on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id)).innerJoin(QMdfCabinet.mdfCabinet)
				.on(QMdfCabinet.mdfCabinet.id.eq(QMdfMagazine.mdfMagazine.cabinet)).innerJoin(QMdf.mdf)
				.on(QMdf.mdf.id.eq(QMdfCabinet.mdfCabinet.mdfId))
				.where(QMdf.mdf.id.eq(nodeId),QMdf.mdf.versionId.eq(versionId)
						,QMdfPort.mdfPort.rowIndex.eq(row), QMdfPort.mdfPort.columnIndex.eq(column)).fetch().stream().findFirst().orElse(null);
	
	}
	public void updateMdfMagazinePorts(Collection<MdfPort> ports, String versionId) {
		Map<MdfCabinet, List<MdfPort>> portsByMagazine = ports.stream()
			    .filter(port -> port.getMagazine() != null)
			    .collect(Collectors.groupingBy(port -> {
			        MdfMagazine magazine = UcmdbServiceProvider.getInstance()
			            .getMdfMagazineService().loadById(port.getMagazine());
			        if (magazine == null || magazine.getCabinet() == null) return null;

			        return UcmdbServiceProvider.getInstance()
			            .getMdfCabinetService().loadById(magazine.getCabinet());
			    }));

		for (Entry<MdfCabinet, List<MdfPort>> entry : portsByMagazine.entrySet()) {
			MdfCabinet cabinet = entry.getKey();
			

			Mdf mdfBean = versionService.getMdf(versionId,cabinet.getMdfId());
			if (mdfBean == null)
				continue;
			//cabinet = mdfBean.getMdfCabinetByName(cabinet.getName());

			List<MdfMagazine> magazines = UcmdbServiceProvider.getInstance()
		            .getMdfMagazineService().findByCabinetId(cabinet.getId());
			List<String> magazineIds = magazines.stream()
			    .map(MdfMagazine::getId)
			    .collect(Collectors.toList());

			List<MdfPort> ports_ = findByMagazineIds(magazineIds);

			Map<String, MdfPort> mdfPorts = ports_.stream()
			    .collect(Collectors.toMap(MdfPort::getKey, Function.identity()));
			
			for (MdfPort port : entry.getValue()) {
				MdfPort oldPort = mdfPorts.get(port.getKey());
				if (oldPort == null)
					continue;
				oldPort.setColor(port.getColor());
				oldPort.setPortName(port.getPortName());
				//oldPort.setSubscriberNo(port.getSubscriberNo());
				//oldPort.setSubscriberType(port.getSubscriberType());
				//oldPort.setExchange(port.getExchange());
				oldPort.setDescription(port.getDescription());
				//oldPort.setMsanPort(port.getMsanPort());
				oldPort.setBsw(port.getBsw());
				oldPort.setBswPair(port.getBswPair());

				save(oldPort);
				
			}
			
			UcmdbServiceProvider.getInstance().getMdfService().updateMdfPortCount(mdfBean);
		}

	}

	private List<MdfPort> findByMagazineIds(List<String> magazineIds) {
		List<MdfPort> res = new ArrayList<>();
		for(String id :magazineIds )
			res.addAll(findByMagazine(id));
		return res;
	}
public List<MdfPort> getSortedPorts(Mdf mdf, String cabinetName) {
		
		List<MdfPort> ports = new ArrayList<>();
		List<MdfCabinet> mdfCabinets=UcmdbServiceProvider.getInstance().getMdfCabinetService().findByMdfId(mdf.getId());
		for (MdfCabinet mdfCabinet : mdfCabinets)
		{
			if(cabinetName != null && !cabinetName.equals(mdfCabinet.getName()))
				continue;
			List<MdfMagazine> magazines = UcmdbServiceProvider.getInstance()
		            .getMdfMagazineService().findByCabinetId(mdfCabinet.getId());
		
			ports =findByMagazineIds(magazines.parallelStream().map(MdfMagazine::getId).collect(Collectors.toList()));
			
		}
		
		ports.sort((port1, port2) -> port1.getKey().compareTo(port2.getKey()));
		
		return ports;
		
	}
public void updateDpPort(String dpCode, String cabinetCode, String exchangeCode, String portKey, String bsw,
		String versionId) throws UcmdbException {
		Mdf dp = UcmdbServiceProvider.getInstance().getMdfService().getDpByCode(dpCode, cabinetCode, exchangeCode, versionId);
	if(dp == null)
		throw new UcmdbException("Dp not found");
	CopperDistributionFrameType mdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(dp.getType());
	if(isPillarType(mdfType))
	{
		MdfPort dpPort = UcmdbServiceProvider.getInstance().getMdfPortService().getMdfPortByKey( dp.getID_NPT(), "1-" + bsw,versionId);
		if(dpPort == null)
			throw new UcmdbException("DP Port: "+portKey+" not found");
		else
		{
			dpPort.setBsw(bsw);
			dpPort.setBswPair("1");
			
			updateMdfMagazinePorts(Arrays.asList(dpPort), versionId);
		}
	}
	else
		throw new UcmdbException("DP catalogue type is not Pillar Type");
	
}
public boolean isPillarType(CopperDistributionFrameType mdfType) throws UcmdbException {
	return mdfType != null && mdfType.isAutoCreateBsw() ? true : false;
}

public void autocreateBswByMdfPortId(String mdfPortId, String versionId) throws UcmdbException  {
	MdfPort mdfPort = loadById(mdfPortId);
	if(mdfPort != null) {
		Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById( mdfPort.getId());
		UcmdbServiceProvider.getInstance().getMdfService().autoCreateBSW(mdf, mdfPort);
	}}

public void importMdfPort(List<MdfPort> mdfPorts, String versionId) throws UcmdbException{
	UcmdbServiceProvider.getInstance().getImportServiceImpl().importMdfPort(mdfPorts, versionId);
	
}


}
