package com.nettom.ace.ucmdb.domain.service.csvhandler;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.service.common.ClientCsvHandler;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class RanBsClientCsvHandler extends ClientCsvHandler{
	
	public RanBsClientCsvHandler() {
		super(null);
		type = NptConstants.RAN_BS;
	}
	public RanBsClientCsvHandler(String type) {
		super(null);
		this.type=type;
	}

	@Override
	public UcmdbErrorImport executeImport(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		return UcmdbServiceProvider.getInstance().getImportServiceImpl().importRanBs(bytes, attribute, versionId,
				seperator, ignoreHeader,type);
	}

}
