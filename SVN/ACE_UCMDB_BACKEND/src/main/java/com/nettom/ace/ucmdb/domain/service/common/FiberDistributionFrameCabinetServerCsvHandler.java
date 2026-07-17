package com.nettom.ace.ucmdb.domain.service.common;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;

public class FiberDistributionFrameCabinetServerCsvHandler extends ServerCsvHandler {
	
	private OdfService odfService;
	private OdfCabinetService odfCabinetService;
	
	public FiberDistributionFrameCabinetServerCsvHandler(Attribute[] attributes, String versionId, OdfService odfService,
				OdfCabinetService odfCabinetService) {
		super(attributes, versionId);
		this.odfService = odfService;
		this.odfCabinetService = odfCabinetService;

	}
	
	@Override
	public void line(String[] _cols, int lineNumber) {
		
		super.line(_cols, lineNumber);
		
		if(valueTab == null)
			return;
		
		String cabinetName = valueTab[0];
		String rows = valueTab[1];
		String columns = valueTab[2];
		String odfId = valueTab[3];
		String rowStartingIndexStr = valueTab[4];
		String columnStartingIndexStr = valueTab[5];
		
		if(odfId == null || odfId.trim().isEmpty())
		{
			addError("ucmdb.exception.odfcabinet.odfid.missing",Category.MISSING_DATA, lineNumber, cabinetName);
			return;
		}
		
		Odf odf = odfService.findByObjectId(odfId);
		
		if(odf == null)
		{
			addError("ucmdb.exception.odfcabinet.odfid.notfound",Category.MISSING_DATA, lineNumber,odfId, cabinetName);
			return;
		}
		
		if(cabinetName == null || cabinetName.trim().isEmpty())
		{
			addError("ucmdb.exception.odfcabinet.name.missing",Category.MISSING_NAME, lineNumber,cabinetName);
			return;
		}
		
		if(rows == null || rows.trim().isEmpty())
		{
			addError("ucmdb.exception.odfcabinet.rowssize.missing",Category.MISSING_DATA, lineNumber,cabinetName, odf.getName());
			return;
		}
		
		Integer rowSize = 0;
		try
		{
			rowSize = Integer.valueOf(rows);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfcabinet.rowssize.wrongformat",Category.MISSING_DATA, lineNumber,cabinetName, odf.getName());
			return;
		}
		
		if(columns == null || columns.trim().isEmpty())
		{
			addError("ucmdb.exception.odfcabinet.columnssize.missing",Category.MISSING_DATA, lineNumber,cabinetName, odf.getName());
			return;
		}
		Integer columnSize = 0;
		try
		{
			columnSize = Integer.valueOf(columns);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfcabinet.columnssize.wrongformat",Category.MISSING_DATA,lineNumber,cabinetName, odf.getName());
			return;
		}
		
		Integer rowStartingIndex = 1;
		if(rowStartingIndexStr == null || rowStartingIndexStr.trim().isEmpty())
			rowStartingIndex = 1;
		else
		{
			try
			{
				rowStartingIndex = Integer.valueOf(rowStartingIndexStr);
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.odfcabinet.rowstarting.wrongformat",Category.MISSING_DATA,lineNumber,cabinetName, odf.getName());
				return;
			}
		}
		
		Integer columnStartingIndex = 1;
		if(columnStartingIndexStr == null || columnStartingIndexStr.trim().isEmpty())
			columnStartingIndex = 1;
		else
		{
			try
			{
				columnStartingIndex = Integer.valueOf(columnStartingIndexStr);
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.odfcabinet.columntarting.wrongformat",Category.MISSING_DATA,lineNumber,cabinetName, odf.getName());
				return;
			}
		}
		
		InvFiberDistributionFrameCabinet cabinet = new InvFiberDistributionFrameCabinet();
		OdfCabinet oldCabinet = odfCabinetService.findByName(cabinetName);
		
		if(oldCabinet != null)
			cabinet.setId(oldCabinet.getId());
		
		cabinet.setName(cabinetName);
	
		cabinet.setOdfId(odf.getID_NPT());
		cabinet.setOdfObjectId(odf.getObjectId());
		
		cabinet.setRowSize(rowSize);
		cabinet.setColumnSize(columnSize);
		cabinet.setRowStartingIndex(rowStartingIndex);
		cabinet.setColumnStartingIndex(columnStartingIndex);
		
		try
		{
			odfCabinetService.saveOdfCabinet(cabinet);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfcabinet.importerror", Category.UNKNOWN_CATEGORY, lineNumber, e.getMessage());
		}
	}
	
	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
}
