package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.hazelcast.config.properties.ValidationException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.MagazineType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.OdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;

public class FiberDistributionFrameMagazineServerCsvHandler extends ServerCsvHandler  {

	private List<InvFiberDistributionFrameMagazine> magazines = new ArrayList<>();
	private OdfService odfservice;
	private OdfCabinetService odfCabinetService;
	private OdfMagazineService odfMagazineService;
	
	public FiberDistributionFrameMagazineServerCsvHandler(Attribute[] attributes, String versionId, OdfService odfservice, OdfCabinetService odfCabinetService
			, OdfMagazineService odfMagazineService) {
		super(attributes, versionId);
		this.odfservice = odfservice;
		this.odfCabinetService = odfCabinetService;
		this.odfMagazineService = odfMagazineService;
	}
	
	@Override
	public void line(String[] _cols, int lineNumber) {
		
		super.line(_cols, lineNumber);
		
		if(valueTab == null)
			return;
		
		String magazineName = valueTab[0];
		String cabinetName = valueTab[1];
		String odfId = valueTab[2];
		String magazineType = valueTab[3];
		String nodeInterfaceType = valueTab[4];
		String startRow = valueTab[5];
		String startColumn = valueTab[6];
		String rows = valueTab[7];
		String columns = valueTab[8];
		
		if(magazineName == null || magazineName.trim().isEmpty())
		{
			addError("ucmdb.exception.odfMagazine.name.missing",Category.MISSING_NAME ,lineNumber);
			return;
		}
		
		if(odfId == null || odfId.trim().isEmpty())
		{
			addError("ucmdb.exception.odfMagazine.odfid.missing", Category.MISSING_DATA, lineNumber);
			return;
		}
		
		Odf odf = odfservice.findByObjectId(odfId);
		
		if(odf == null)
		{
			addError("ucmdb.exception.odfMagazine.odf.notFound", Category.MISSING_DATA, lineNumber, magazineName);
			return;
		}
		
		if(magazineType == null || magazineName.trim().isEmpty())
		{
			addError("ucmdb.exception.odfMagazine.magazinetype.missing", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		
		MagazineType type = null;
		try
		{
			type = MagazineType.valueOf(magazineType);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfMagazine.magazinetype.undefined", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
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
				addError("ucmdb.exception.odfMagazine.interfacetype.undefined", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
//				        Category.MISSING_DATA);
				return;
			}
		}
		
		if(startRow == null || startRow.isEmpty())
		{
			addError("ucmdb.exception.odfMagazine.startrow.missing", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		Integer startRowIndex = 0;
		try
		{
			startRowIndex = Integer.valueOf(startRow);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfMagazine.startrow.wrongformat", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		
		if(startColumn == null || startColumn.isEmpty())
		{
			addError("ucmdb.exception.odfMagazine.startcolumn.missing", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		Integer startColumnIndex = 0;
		try
		{
			startColumnIndex = Integer.valueOf(startColumn);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfMagazine.startcolumn.wrongformat", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		
		if(rows == null || rows.isEmpty())
		{
			addError("ucmdb.exception.odfMagazine.rowssize.missing", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		Integer rowSize = 0;
		try
		{
			rowSize = Integer.valueOf(rows);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfMagazine.rowssize.wrongformat", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		
		if(columns == null || columns.isEmpty())
		{
			addError("ucmdb.exception.odfMagazine.columnssize.missing", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		Integer columnSize = 0;
		try
		{
			columnSize = Integer.valueOf(columns);
		}
		catch(Exception e)
		{
			addError("ucmdb.exception.odfMagazine.columnssize.wrongformat", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		
		OdfCabinet cabinet = odfCabinetService.findByName(cabinetName);
		if(cabinet == null)
		{
			addError("ucmdb.exception.odfMagazine.cabinet.notfound", Category.MISSING_DATA, lineNumber, magazineName, odf.getName());
			return;
		}
		InvFiberDistributionFrameMagazine magazine = new InvFiberDistributionFrameMagazine();
		
		OdfMagazine oldMagazine =  odfMagazineService.findByCabinetId(cabinet.getId())
				.stream().filter(m -> m.getName().equals(magazineName)).findFirst().orElse(null);
		
		if(oldMagazine != null)
			magazine.setId(oldMagazine.getId());
		magazine.setName(magazineName);
		magazine.setOdfCabinet(cabinet);
		magazine.setMagazineType(type);
		if(interfaceType != null)
			magazine.setPortType(interfaceType);
		magazine.setStartRowIndex(startRowIndex);
		magazine.setStartColumnIndex(startColumnIndex);
		magazine.setRowSize(rowSize);
		magazine.setColumnSize(columnSize);
		magazine.setOdfId(odf.getID_NPT());
		magazine.setOdfObjectId(odf.getObjectId());
		magazines.add(magazine);
	}
	
	@Override
	public void endDocument() {
		magazines.stream().forEach(magazine -> {
			try
			{
				odfMagazineService.saveOdfMagazine(magazine);
			}
			catch(ValidationException e)
			{
				addError("ucmdb.exception.odfMagazine.importerror", Category.MISSING_DATA, e.getMessage());
			}
		});
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
}
