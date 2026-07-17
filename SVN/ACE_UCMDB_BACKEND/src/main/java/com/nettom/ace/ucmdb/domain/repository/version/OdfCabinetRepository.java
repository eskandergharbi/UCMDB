package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface OdfCabinetRepository extends UcmdbAbstractEntityRepository<OdfCabinet, String> {

	OdfCabinet findByName(String cabinetName);

	OdfCabinet findByNameAndOdfId(String name, String odfId);

}
