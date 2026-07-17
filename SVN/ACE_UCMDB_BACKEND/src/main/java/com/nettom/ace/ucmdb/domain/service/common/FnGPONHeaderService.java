package com.nettom.ace.ucmdb.domain.service.common;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FnGPONHeader;
import com.nettom.ace.ucmdb.domain.repository.common.FnGPONHeaderRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class FnGPONHeaderService extends UcmdbGenericEntityService< FnGPONHeader, String,  FnGPONHeaderRepository> {
	
	public FnGPONHeader saveOrUpdateFnGPONHeader(FnGPONHeader fnGPONHeader, String versionId) throws UcmdbException {
		try
		{
			return save(fnGPONHeader);
		}
		catch(Exception e)
		{
			throw new UcmdbException("Error while saving GPON HEADER  " + e.getMessage());
		}
}}
