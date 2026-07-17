package com.nettom.ace.ucmdb.domain.service.csvhandler;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.service.common.ClientCsvHandler;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class BDInterfaceClientCsvHandler extends ClientCsvHandler {
	
	public BDInterfaceClientCsvHandler()   {
		super(null);
		type = LogicalInterfaceType.BDI.toString();
	}
	
	
	
	@Override
	public UcmdbErrorImport  executeImport(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException   {
		return UcmdbServiceProvider.getInstance().getImportServiceImpl().importBDIInterface(bytes, attribute, versionId, seperator, ignoreHeader, LogicalInterfaceType.BDI, false);
		 
	}
	
}
