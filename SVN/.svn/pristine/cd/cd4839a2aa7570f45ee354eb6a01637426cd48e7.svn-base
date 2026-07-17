package com.nettom.ace.ucmdb.domain.service.common;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
public class MdfCabinetServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(CopperDistributionServerCsvHandler.class);

	private MdfCabinetService mdfCabinetService;
	private MdfService mdfService;
	
	public MdfCabinetServerCsvHandler(Attribute[] attributes, String versionId,MdfCabinetService mdfCabinetService,MdfService mdfService) {
		super(attributes, versionId);
		this.mdfCabinetService=mdfCabinetService;
		this.mdfService=mdfService;
		}
	
	@Override
	public void line(String[] _cols, int lineNumber) {
		
		super.line(_cols, lineNumber);
		
		if(valueTab == null)
			return;
	
		String cabinetName = valueTab[0];
		String rows = valueTab[1];
		String columns = valueTab[2];
		String mdfId = valueTab[3];
		String rowStartingIndexStr = valueTab[4];
		String columnStartingIndexStr = valueTab[5];
		
		if(mdfId == null || mdfId.trim().isEmpty())
		{
			addError("Missing MDF Object Id for MDF Cabinet " + cabinetName, Category.MISSING_DATA);
			return;
		}
		
		Mdf mdf =mdfService.findByObjectId(mdfId);
		
		if(mdf == null)
		{
			addError("MDF " + mdfId + " not found for MDF cabinet " + cabinetName, Category.MISSING_DATA);
			return;
		}
		
		if(cabinetName == null || cabinetName.trim().isEmpty())
		{
			addError("Missing Cabinet Name", Category.MISSING_NAME);
			return;
		}
		
		if(rows == null || rows.trim().isEmpty())
		{
			addError("Missing Cabinet Rows Size for Cabinet: " + cabinetName + "/MDF: " + mdf.getName(), Category.MISSING_DATA);
			return;
		}
		
		Integer rowSize = 0;
		try
		{
			rowSize = Integer.valueOf(rows);
		}
		catch(Exception e)
		{
			addError("Wrong Cabinet Rows Size format for Cabinet: " + cabinetName + "/MDF: " + mdf.getName(), Category.MISSING_DATA);
			return;
		}
		
		if(columns == null || columns.trim().isEmpty())
		{
			addError("Worng Cabinet Columns format Size for Cabinet: " + cabinetName + "/MDF: " + mdf.getName(), Category.MISSING_DATA);
			return;
		}
		Integer columnSize = 0;
		try
		{
			columnSize = Integer.valueOf(columns);
		}
		catch(Exception e)
		{
			addError("Wrong Cabinet Columns Size format for Cabinet: " + cabinetName + "/MDF: " + mdf.getName(), Category.MISSING_DATA);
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
				addError("Wrong Cabinet Row Starting Index format for Cabinet: " + cabinetName + "/MDF: " + mdf.getName(), Category.MISSING_DATA);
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
				addError("Wrong Cabinet Column Starting Index format for Cabinet: " + cabinetName + " for MDF: " + mdf.getName(), Category.MISSING_DATA);
				return;
			}
		}
		
		MdfCabinet cabinet = new MdfCabinet();
		MdfCabinet oldCabinet = mdfCabinetService.findByName(cabinetName);
		if(oldCabinet != null)
			cabinet.setId(oldCabinet.getId());
		cabinet.setName(cabinetName);
		cabinet.setMdfId(mdf.getID_NPT());
		cabinet.setRowSize(rowSize);
		cabinet.setColumnSize(columnSize);
		cabinet.setRowStartingIndex(rowStartingIndex);
		cabinet.setColumnStartingIndex(columnStartingIndex);
		
		try
		{
			UcmdbServiceProvider.getInstance().getMdfCabinetService().saveMdfCabinetCfg(cabinet, cabinet.getMdfId(), versionId);
		}
		catch(Exception e)
		{
			addError("Cabinet: " + cabinetName + "/MDF: " + mdf.getName() + ": " + e.getMessage(), Category.MISSING_DATA);
		}
	}
	
	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	
}
