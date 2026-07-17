package com.nettom.ace.ucmdb.domain.service.csvhandler;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.service.common.ClientCsvHandler;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class PassiveCatalogClientCsvHandler extends ClientCsvHandler{
	
	Category category;
	public PassiveCatalogClientCsvHandler(Category category) {
		super(null);
		type = NptConstants.PASSIVE_ELEMENT;
		this.category = category;
	}
	
	@Override
	public UcmdbErrorImport executeImport(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		CategoryType categoryType = category.getType();
		if(categoryType.name().equalsIgnoreCase("CATALOG")) {
			return UcmdbServiceProvider.getInstance().getImportServiceImpl().importPassiveCatalog(bytes, attribute, versionId,
					category,seperator, ignoreHeader);
		}

		return null;
	}

}
