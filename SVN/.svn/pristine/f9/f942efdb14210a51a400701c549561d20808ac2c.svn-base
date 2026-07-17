package com.nettom.ace.ucmdb.domain.service;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.dao.customer.IdGeneratorDao;

@Service
public class IdGeneratorService implements HasLogger {
	@Autowired
	IdGeneratorDao idGeneratorDao;

	private Map<String, String> prefixMap = new HashMap<>();
	private Map<String, Integer> poolSizeMap = new HashMap<>();
	private Map<String, LinkedList<Long>> idCahe = new HashMap<>();

	public IdGeneratorService() {
		initPrefixMap();
	}

	private void initPrefixMap() {
		prefixMap.put("Site", "loc");
		prefixMap.put("OspConnection", "pair");
		prefixMap.put("CommandInstance", "ci");
		prefixMap.put("MdfCabinet", "mc");

		prefixMap.put("ElementAdditionalInfoFixed", "eaif");
		prefixMap.put("IPRoutingTableRecord", "irt");
		prefixMap.put("IpVrfRecord", "vrt");
		prefixMap.put("ParameterInstance", "pi");

	}

	@Transactional
	public List<Long> reserveIds(String dataType, int numIds) throws Exception {
		return idGeneratorDao.reserveIds(dataType, numIds);
	}

	@Transactional
	public Long reserveId(String dataType) throws Exception {
		List<Long> ids = idGeneratorDao.reserveIds(dataType, 1);
		if (!ids.isEmpty())
			return ids.get(0);
		throw new Exception("Invalid ID");
	}

	public void updateIdGenerator(String dataType, String queryString) throws Exception {
	}

	public void updateIdGenerator(String dataType, Long reserveId) throws Exception {
	}

	public Long getId(String dataType) throws Exception {
		return null;
	}

	synchronized public String generateId(Object o) {

		try {
			if (o != null) {
				String idPrefix = getIdPrefix(o);

				LinkedList<Long> ids = idCahe.getOrDefault(o.getClass().getSimpleName(), new LinkedList<>());
				if (ids.isEmpty()) {
					ids.addAll(reserveIds(o.getClass().getSimpleName().toUpperCase() + "_ID_GEN",
							getPreferredPoolSize(o)));
					idCahe.put(o.getClass().getSimpleName(), ids);
				}

				if (ids.size() > 0)
					return idPrefix + "_" + ids.removeFirst();
			}
		} catch (Exception e) {
			getLogger().error("An error occured while genearting internal IDs", e);
		}

		return generateId();

	}

	@Deprecated
	public String generateId() {
		// replace '-' by '' to work properly with DB
		return UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}

	private String getIdPrefix(Object o) {
		return prefixMap.getOrDefault(o.getClass().getSimpleName(), o.getClass().getSimpleName());
	}

	private int getPreferredPoolSize(Object o) {
		return poolSizeMap.getOrDefault(o.getClass().getSimpleName(), 100);
	}
}
