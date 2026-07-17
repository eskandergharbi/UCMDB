package com.nettom.ace.ucmdb.ui.csvimport;

import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.QUcmdbErrorImportLine;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImportLine;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class UcmdbErrorGrid extends GenericEntityCrudView<UcmdbErrorImportLine, String> {

	private static final long serialVersionUID = 1L;

	public UcmdbErrorGrid(String importId) {
		super(QUcmdbErrorImportLine.ucmdbErrorImportLine,
				UcmdbServiceProvider.getInstance().getUcmdbErrorImportLineService());

		dataProvider.setFilter(QUcmdbErrorImportLine.ucmdbErrorImportLine.importId.eq(importId));
	}
}
