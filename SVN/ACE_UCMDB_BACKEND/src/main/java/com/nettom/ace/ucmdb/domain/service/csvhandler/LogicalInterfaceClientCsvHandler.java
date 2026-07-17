package com.nettom.ace.ucmdb.domain.service.csvhandler;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.service.common.ClientCsvHandler;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class LogicalInterfaceClientCsvHandler extends ClientCsvHandler{
	protected LogicalInterfaceType logicalInterfaceType;
	public  LogicalInterfaceClientCsvHandler(String InterfaceType,LogicalInterfaceType logicalInterfaceType) {
		super(null);
		type = InterfaceType;
		this.logicalInterfaceType=logicalInterfaceType;
	}

	@Override
	public UcmdbErrorImport executeImport(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		if( logicalInterfaceType.equals(LogicalInterfaceType.LOOPBACK) || logicalInterfaceType.equals(LogicalInterfaceType.VIRTUAL_ETHERNET)) {
		return	UcmdbServiceProvider.getInstance().getImportServiceImpl()
			.importLogicalInterface(bytes, attribute, versionId, seperator, ignoreHeader, logicalInterfaceType, false);
		}else	if( logicalInterfaceType.equals(LogicalInterfaceType.TUNNEL)){
			return UcmdbServiceProvider.getInstance().getImportServiceImpl()
					.importTunnelInterface(bytes, attribute, versionId, seperator, ignoreHeader, logicalInterfaceType, false);
		} else	if( logicalInterfaceType.equals(LogicalInterfaceType.L3_VLAN) || logicalInterfaceType.equals(LogicalInterfaceType.L2_VLAN)){
			return UcmdbServiceProvider.getInstance().getImportServiceImpl().importVlanInterface(bytes, attribute, versionId, seperator, ignoreHeader, LogicalInterfaceType.L3_VLAN, false);
		}else
					return UcmdbServiceProvider.getInstance().getImportServiceImpl()
				.importPortChannelPhamilyInterface(bytes,attribute, versionId, seperator, ignoreHeader,  logicalInterfaceType,
				         true);
	}
}

