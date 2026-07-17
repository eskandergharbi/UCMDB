package com.nettom.ace.ucmdb.domain.service.failure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.manager.ElementFailureImpactAnalysisManager;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureInput;
import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureResult;

@Service
public class RootCauseAnalysisService {

	@Autowired
	private ElementFailureImpactAnalysisManager elementFailureManager;
	
	public ElementFailureResult startElementFailureRCA(ElementFailureInput input, String versionId) throws UcmdbException {
		return elementFailureManager.startTrLinkSiteFailureRCA(input, versionId);
	}
}
