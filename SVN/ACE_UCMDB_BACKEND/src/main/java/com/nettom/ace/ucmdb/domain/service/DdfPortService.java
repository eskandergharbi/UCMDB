package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.ddf.DdfPort;
import com.nettom.ace.ucmdb.domain.model.ddf.QDdfCabinet;
import com.nettom.ace.ucmdb.domain.model.ddf.QDdfMagazine;
import com.nettom.ace.ucmdb.domain.model.ddf.QDdfPort;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmDfd;
import com.nettom.ace.ucmdb.domain.repository.version.DdfPortRepository;


@Service
public class DdfPortService extends UcmdbGenericEntityService<DdfPort, String,DdfPortRepository>{
	public List<DdfPort> getByGsmDfd(String nodeId, String siteId, String versionId){
		return getJPAQueryFactory().select(QDdfPort.ddfPort)
				.from(QDdfPort.ddfPort)
				.innerJoin(QDdfMagazine.ddfMagazine).on(QDdfPort.ddfPort.magazine.eq(QDdfMagazine.ddfMagazine.id))
				.innerJoin(QDdfCabinet.ddfCabinet).on(QDdfMagazine.ddfMagazine.cabinet.eq(QDdfCabinet.ddfCabinet.id))
				.innerJoin(QGsmDfd.gsmDfd).on(QGsmDfd.gsmDfd.id.eq(QDdfCabinet.ddfCabinet.ddfId))
				.where(QGsmDfd.gsmDfd.versionId.eq(versionId)
						.and(QGsmDfd.gsmDfd.site.eq(siteId))
						.and(QDdfPort.ddfPort.nodeId.eq(nodeId))
						.and(QDdfPort.ddfPort.nodeInterface.isNotNull())
						)
				.fetch();
				
	}
	
	
	public List<DdfPort> getByCabinet(String cabinetId){
		return getJPAQueryFactory().select(QDdfPort.ddfPort)
				.from(QDdfPort.ddfPort)
				.innerJoin(QDdfMagazine.ddfMagazine).on(QDdfPort.ddfPort.magazine.eq(QDdfMagazine.ddfMagazine.id))
				.innerJoin(QDdfCabinet.ddfCabinet).on(QDdfMagazine.ddfMagazine.cabinet.eq(QDdfCabinet.ddfCabinet.id))
				.where(QDdfCabinet.ddfCabinet.id.eq(cabinetId)
						.and(QDdfPort.ddfPort.nodeId.isNotNull())
						.and(QDdfPort.ddfPort.nodeInterface.isNotNull())
						)
				.fetch();
				
	}

}
