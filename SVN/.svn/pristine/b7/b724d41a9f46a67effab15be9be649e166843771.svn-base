package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvRadioAntennaRepository extends UcmdbAbstractEntityRepository<InvRadioAntenna, String>{
	
	List<InvRadioAntenna> findByVersionIdAndSite(String versionId,String site);

	@Query("SELECT r from InvRadioAntenna r , NetworkElementConnection n where n.sourceElement=:nodeId and n.versionId=:versionId and n.sourceType=:nodeType and n.destinationElement= r.id")
	List<InvRadioAntenna> findByVersionIdAndConnectedNode(@Param("versionId") String versionId, @Param("nodeId") String nodeId,@Param("nodeType") String nodeType);
}
