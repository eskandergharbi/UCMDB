package com.nettom.ace.ucmdb.domain.service.csvhandler;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.service.common.ClientCsvHandler;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class BoardClientCsvHandler extends ClientCsvHandler{
	
	public BoardClientCsvHandler() {
		super(null);
		type = NptConstants.BOARD;
	}
	
	@Override
	public UcmdbErrorImport executeImport(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		return UcmdbServiceProvider.getInstance().getImportServiceImpl().importBoard(bytes, attribute, versionId,
				seperator, ignoreHeader);
	}

}
