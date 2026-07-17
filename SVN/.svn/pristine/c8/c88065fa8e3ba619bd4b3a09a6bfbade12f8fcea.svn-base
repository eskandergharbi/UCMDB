package com.nettom.ace.ucmdb.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CiscoClassMap;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CiscoPolicyMap;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiBehavior;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiClassifier;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.HuaweiPolicy;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.NEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationItem;

@Repository
public interface QosConfigurationItemRepository extends UcmdbAbstractEntityRepository<QosConfigurationItem, String>{
	
	NEConfigurationItem findByName(String nodeName);
	List<NEConfigurationItem> findByNeIdAndVersionId(String neId, String versionId);
	@Query(value = "SELECT * FROM QOS_CONFIGURATION_ITEM WHERE NE_ID = :neId AND VERSIONID = :versionId", nativeQuery = true)
	List<QosConfigurationItem> findByNeIdAndVersionIdNative(@Param("neId") String neId,
	                                                       @Param("versionId") String versionId);


	List<HuaweiClassifier> getHuaweiClassifiersByVersionIdAndNeId(String versionId, String nodeId);
	List<HuaweiBehavior> getHuaweiBehaviorsByVersionIdAndNeId(String versionId, String nodeId);
	List<HuaweiPolicy> getHuaweiPoliciesByVersionIdAndNeId(String versionId, String nodeId);
	List<CiscoClassMap> getCiscoClassMapsByVersionIdAndNeId(String versionId, String nodeId);
	List<CiscoPolicyMap> getCiscoPolicyMapsByVersionIdAndNeId(String versionId, String nodeId);
}
