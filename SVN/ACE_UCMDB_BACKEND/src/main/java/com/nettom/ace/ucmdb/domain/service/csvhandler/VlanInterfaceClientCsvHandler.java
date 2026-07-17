package com.nettom.ace.ucmdb.domain.service.csvhandler;
 
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.service.common.ClientCsvHandler;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class VlanInterfaceClientCsvHandler extends ClientCsvHandler {
	
	private boolean overrideReserved = false;
	
	public VlanInterfaceClientCsvHandler(String InterfaceType,LogicalInterfaceType logicalInterfaceType ){
		super(null);
	//	type = NptConstants.LOOPBACK;
	}
	
	@Override
	public UcmdbErrorImport executeImport(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		
	return	UcmdbServiceProvider.getInstance().getImportServiceImpl().importVlanInterface(bytes, attribute, versionId, seperator, ignoreHeader, LogicalInterfaceType.L3_VLAN, overrideReserved);
	 	
	}
	
}
