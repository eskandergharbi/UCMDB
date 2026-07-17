package com.nettom.ace.ucmdb.domain.service.common;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;

public class CopperDistributionFrameCabinetServerCsvHandler extends ServerCsvHandler {

	private MdfService mdfService;
	private MdfCabinetService mdfCabinetService;
	
	public CopperDistributionFrameCabinetServerCsvHandler(Attribute[] attributes, String versionId, MdfService mdfService, 
			MdfCabinetService mdfCabinetService) {
		super(attributes, versionId);
		this.mdfService = mdfService;
		this.mdfCabinetService = mdfCabinetService;
	}

	@Override
	public void line(String[] _cols, int lineNumber) {

		super.line(_cols, lineNumber);

		if (valueTab == null)
			return;

		String cabinetName = valueTab[0];
		String rows = valueTab[1];
		String columns = valueTab[2];
		String mdfId = valueTab[3];
		String rowStartingIndexStr = valueTab[4];
		String columnStartingIndexStr = valueTab[5];

		if (mdfId == null || mdfId.trim().isEmpty()) {
			addError("ucmdb.exception.mdfCabinetException.mdfobjectid.missing", Category.MISSING_DATA,lineNumber, cabinetName);
			return;
		}

		Mdf mdf = mdfService.findByObjectId(mdfId);

		if (mdf == null) {
			addError("ucmdb.exception.mdfCabinetException.mdf.notfound",Category.MISSING_DATA, lineNumber, mdfId, cabinetName);
			return;
		}

		if (cabinetName == null || cabinetName.trim().isEmpty()) {
			addError("ucmdb.exception.mdfCabinetException.name.missing", Category.MISSING_NAME, lineNumber);
			return;
		}

		if (rows == null || rows.trim().isEmpty()) {
			addError("ucmdb.exception.mdfCabinetException.rowsize.missing",Category.MISSING_DATA, lineNumber, cabinetName, mdf.getName());
			return;
		}

		Integer rowSize = 0;
		try {
			rowSize = Integer.valueOf(rows);
		} catch (Exception e) {
			addError("ucmdb.exception.mdfCabinetException.rowsize.wrongformat",Category.MISSING_DATA, lineNumber, cabinetName, mdf.getName());
			return;
		}

		if (columns == null || columns.trim().isEmpty()) {
			addError("ucmdb.exception.mdfCabinetException.columssize.missing",Category.MISSING_DATA,lineNumber, cabinetName, mdf.getName());
			return;
		}
		Integer columnSize = 0;
		try {
			columnSize = Integer.valueOf(columns);
		} catch (Exception e) {
			addError("ucmdb.exception.mdfCabinetException.columnssize.wrongformat",Category.MISSING_DATA,lineNumber, cabinetName, mdf.getName());
			return;
		}

		Integer rowStartingIndex = 1;
		if (rowStartingIndexStr == null || rowStartingIndexStr.trim().isEmpty())
			rowStartingIndex = 1;
		else {
			try {
				rowStartingIndex = Integer.valueOf(rowStartingIndexStr);
			} catch (Exception e) {
				addError("ucmdb.exception.mdfCabinetException.rowstarting.wrongformat",Category.MISSING_DATA,lineNumber, cabinetName, mdf.getName());
				return;
			}
		}

		Integer columnStartingIndex = 1;
		if (columnStartingIndexStr == null || columnStartingIndexStr.trim().isEmpty())
			columnStartingIndex = 1;
		else {
			try {
				columnStartingIndex = Integer.valueOf(columnStartingIndexStr);
			} catch (Exception e) {
				addError("ucmdb.exception.mdfCabinetException.columnstarting.wrongformat",Category.MISSING_DATA,lineNumber, cabinetName, mdf.getName());
				return;
			}
		}

		MdfCabinet cabinet = new MdfCabinet();
		MdfCabinet oldCabinet = mdfCabinetService.findByName(cabinetName);
		
		if (oldCabinet != null)
			cabinet.setId(oldCabinet.getId());
		cabinet.setName(cabinetName);
		cabinet.setMdfId(mdf.getID_NPT());
		cabinet.setRowSize(rowSize);
		cabinet.setColumnSize(columnSize);
		cabinet.setRowStartingIndex(rowStartingIndex);
		cabinet.setColumnStartingIndex(columnStartingIndex);
		try {
			mdfCabinetService.save(cabinet);
		} catch (Exception e) {
			addError("ucmdb.exception.mdfCabinetException.importerror",Category.UNKNOWN_CATEGORY,lineNumber, cabinetName, mdf.getName(),e.getMessage());
		}
	}

	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
