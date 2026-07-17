package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ddf.Magazine.MagazineType;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;


public class CopperDistributionFrameMagazineServerCsvHandler extends ServerCsvHandler {
	
	private List<InvMdfMagazine> magazines = new ArrayList<>();
	private MdfService mdfService;
	private MdfCabinetService mdfCabinetService;
	private MdfMagazineService mdfMagazineService;
	
	public CopperDistributionFrameMagazineServerCsvHandler(Attribute[] attributes, String versionId, MdfService mdfService, MdfCabinetService mdfCabinetService
			, MdfMagazineService mdfMagazineService) {
		super(attributes, versionId);
		this.mdfService = mdfService;
		this.mdfCabinetService = mdfCabinetService;
		this.mdfMagazineService = mdfMagazineService;
	}
	
	@Override
	public void line(String[] _cols, int lineNumber) {
		super.line(_cols, lineNumber);
		
		if(valueTab == null)
			return;
		
		String magazineName = valueTab[0];
		String cabinetName = valueTab[1];
		String mdfId = valueTab[2];
		String magazineType = valueTab[3];
		String nodeInterfaceType = valueTab[4];
		String startRow = valueTab[5];
		String startColumn = valueTab[6];
		String rows = valueTab[7];
		String columns = valueTab[8];
		String impedance = valueTab[9];
		String subscriber = valueTab[10];
		
		if(magazineName == null || magazineName.trim().isEmpty())
		{
			addError("ucmdb.exception.mdfMagazine.name.missing",Category.MISSING_NAME, lineNumber);
			return;
		}
		
		if(mdfId == null || mdfId.trim().isEmpty())
		{
			addError("ucmdb.exception.mdfMagazine.mdfid.missing",Category.MISSING_DATA, lineNumber);
			return;
		}
		
		Mdf mdf = mdfService.findByObjectId(mdfId);
		if(mdf == null)
		{
			addError("ucmdb.exception.mdfMagazine.mdf.notFound",Category.MISSING_DATA, lineNumber, magazineName);
			return;
		}
		
		if(magazineType == null || magazineType.trim().isEmpty())
		{
			addError("ucmdb.exception.mdfMagazine.magazinetype.missing",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		MagazineType type = null;
		try
		{
			type = MagazineType.valueOf(magazineType);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.mdfMagazine.magazinetype.undefined",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		NodeInterfaceType interfaceType = null;
		
		if(nodeInterfaceType != null && !nodeInterfaceType.isEmpty())
		{
			try
			{
				interfaceType = NodeInterfaceType.valueOf(nodeInterfaceType);
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.mdfMagazine.interfacetype.undefined",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
				return;
			}
		}
		
		if(startRow == null || startRow.isEmpty())
		{
			addError("ucmdb.exception.mdfMagazine.startrow.missing",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		Integer startRowIndex = 0;
		try
		{
			startRowIndex = Integer.valueOf(startRow);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.mdfMagazine.startrow.wrongformat",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		if(startColumn == null || startColumn.isEmpty())
		{
			addError("ucmdb.exception.mdfMagazine.startcolumn.missing",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		Integer startColumnIndex = 0;
		try
		{
			startColumnIndex = Integer.valueOf(startColumn);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.mdfMagazine.startcolumn.wrongformat",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		if(rows == null || rows.isEmpty())
		{
			addError("ucmdb.exception.mdfMagazine.rowssize.missing",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		Integer rowSize = 0;
		try
		{
			rowSize = Integer.valueOf(rows);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.mdfMagazine.rowssize.wrongformat", Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		if(columns == null || columns.isEmpty())
		{
			addError("ucmdb.exception.mdfMagazine.columnssize.missing", Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		Integer columnSize = 0;
		try
		{
			columnSize = Integer.valueOf(columns);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.mdfMagazine.columnssize.wrongformat", Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		//if(impedance == null || impedance.isEmpty())
		//{
		//	addErrorMessage("Missing Impedance for magazine: " + magazineName + "for MDF " + mdf.getName(),  Category.MISSING_DATA);
		//	return;
		//}
		
		MdfCabinet cabinet = mdfCabinetService.findByName(cabinetName);
		if(cabinet == null)
		{
			addError("ucmdb.exception.mdfMagazine.cabinet.notfound",Category.MISSING_DATA, lineNumber, magazineName, mdf.getName());
			return;
		}
		
		InvMdfMagazine magazine = new InvMdfMagazine();
		MdfMagazine oldMagazine = mdfMagazineService.findByCabinetId(cabinet.getId())
				.stream().filter(m -> m.getName().equals(magazineName)).findFirst().orElse(null);
		
		if(oldMagazine != null)
			magazine.setId(oldMagazine.getId());
		
		magazine.setName(magazineName);
		
		magazine.setMdfCabinet(cabinet);
		
		magazine.setMagazineType(type);
		
		if(interfaceType != null)
			magazine.setPortType(interfaceType);
		
		magazine.setStartRowIndex(startRowIndex);
		magazine.setStartColumnIndex(startColumnIndex);
		magazine.setRowSize(rowSize);
		magazine.setColumnSize(columnSize);
		magazine.setImpedance(impedance);
		magazine.setSubscriber(subscriber);
		
		magazine.setNodeId(mdf.getId());
		magazines.add(magazine);
	}
	
	@Override
	public void endDocument() {
		
		magazines.stream().forEach(magazine -> {
			
			try
			{
				mdfMagazineService.saveMdfMagazine(magazine);
			}
			catch(UcmdbException e)
			{
				addError("ucmdb.exception.mdfMagazine.importerror", e.getCat(), e.getMessage());
			}
		});
			
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}

