package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinetType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MdfCabinetRepository extends UcmdbAbstractEntityRepository<MdfCabinet, String> {

	List<MdfCabinet> findByMdfId(String mdfId);

	MdfCabinetType findByCabinetType(String cabinetType);
	MdfCabinet findByName(String cabinetName);

	MdfCabinet findByNameAndMdfId(String cabinetName, String mdfId);

}
