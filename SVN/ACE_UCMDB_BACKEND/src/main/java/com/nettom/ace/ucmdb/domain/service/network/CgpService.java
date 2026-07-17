package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Cgp;
import com.nettom.ace.ucmdb.domain.repository.network.CgpRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class CgpService extends NetworkElementService<Cgp, String, CgpRepository> {
	@ToBeImplemented
	public Cgp getCgpByObjectId(String versionId, String cgpObjectId) throws UcmdbException  {
		return null;

	}
}
