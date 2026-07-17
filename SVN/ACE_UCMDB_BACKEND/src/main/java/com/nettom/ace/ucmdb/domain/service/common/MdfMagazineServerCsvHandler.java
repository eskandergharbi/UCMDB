package com.nettom.ace.ucmdb.domain.service.common;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.CopperDistributionFrameTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ExchangeService;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameService;
import com.nettom.ace.ucmdb.domain.service.view.InvMduService;
import com.nettom.ace.ucmdb.domain.service.view.InvMultiTechnologyAccessService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

import com.nettom.ace.ucmdb.domain.model.ddf.Magazine.MagazineType;

import java.util.ArrayList;
import java.util.List;



public class MdfMagazineServerCsvHandler extends ServerCsvHandler {
	
	private List<MdfMagazine> magazines = new ArrayList<>();
	private MdfService mdfService;
	private MdfCabinetService mdfCabinetService;
	private MdfMagazineService mdfMagazineService;
	
	public MdfMagazineServerCsvHandler(Attribute[] attributes, String versionId,MdfService mdfService,MdfCabinetService mdfCabinetService,MdfMagazineService mdfMagazineService) {
		super(attributes, versionId);
		this.mdfService=mdfService;
		this.mdfCabinetService=mdfCabinetService;
		this.mdfMagazineService=mdfMagazineService;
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
			addError("Missing MDF Magazine Name",  Category.MISSING_NAME);
			return;
		}
		
		if(mdfId == null || mdfId.trim().isEmpty())
		{
			addError("Missing MDF Id",  Category.MISSING_DATA);
			return;
		}
		
		Mdf mdf = mdfService.findByObjectId(mdfId);
		if(mdf == null)
		{
			addError("Missing MDF for magazine: " + magazineName,  Category.MISSING_DATA);
			return;
		}
		
		if(magazineType == null || magazineType.trim().isEmpty())
		{
			addError("Missing Magazine Type for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		
		MagazineType type = null;
		try
		{
			type = MagazineType.valueOf(magazineType);
		}
		catch(Exception e)
		{
			addError("Undefined Magazine Type " + magazineType + " for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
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
				addError("Unknown Interface Type " + nodeInterfaceType + " for magazine: " + magazineName + " for MDF " + mdf.getName(), 
				        Category.MISSING_DATA);
				return;
			}
		}
		
		if(startRow == null || startRow.isEmpty())
		{
			addError("Missing Start Row Index for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		
		Integer startRowIndex = 0;
		try
		{
			startRowIndex = Integer.valueOf(startRow);
		}
		catch(Exception e)
		{
			addError("Wrong format for Start Row Index for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		
		if(startColumn == null || startColumn.isEmpty())
		{
			addError("Missing Start Column Index for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		Integer startColumnIndex = 0;
		try
		{
			startColumnIndex = Integer.valueOf(startColumn);
		}
		catch(Exception e)
		{
			addError("Wrong format for Start Column Index for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		
		if(rows == null || rows.isEmpty())
		{
			addError("Missing Rows Size for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		Integer rowSize = 0;
		try
		{
			rowSize = Integer.valueOf(rows);
		}
		catch(Exception e)
		{
			addError("Wrong Format for Rows Size for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		
		if(columns == null || columns.isEmpty())
		{
			addError("Missing Columns Size for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		Integer columnSize = 0;
		try
		{
			columnSize = Integer.valueOf(columns);
		}
		catch(Exception e)
		{
			addError("Wrong Format for Columns Size for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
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
			addError("Missing cabinet " + cabinetName + " for magazine: " + magazineName + " for MDF " + mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		
		MdfMagazine magazine = new MdfMagazine();
		MdfMagazine oldMagazine = mdfMagazineService.findByName(magazineName);
		if(oldMagazine != null)
			magazine.setId(oldMagazine.getId());
		magazine.setName(magazineName);
		magazine.setCabinet(cabinet.getId());
		magazine.setMagazineType(type);
		if(interfaceType != null)
			magazine.setPortType(interfaceType);
		magazine.setStartRowIndex(startRowIndex);
		magazine.setStartColumnIndex(startColumnIndex);
		magazine.setRowSize(rowSize);
		magazine.setColumnSize(columnSize);
		magazine.setImpedance(impedance);
		magazine.setSubscriber(subscriber);
		magazines.add(magazine);
	}
	
	@Override
	public void endDocument() {
		
		magazines.stream().forEach(magazine -> {
			MdfCabinet mdfCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().loadById(magazine.getCabinet());
			
			
			try
			{
				UcmdbServiceProvider.getInstance().getMdfMagazineService().saveMdfMagazineCfg(magazine, mdfCabinet.getMdfId(), versionId);
			}
			catch(UcmdbException e)
			{
				addError(String.format("[MDF: %1s] [Cabinet: %2s] [magazine: %3s]: %4s", versionService.getMdf(versionId,mdfCabinet.getMdfId()).getName(),
						mdfCabinet.getName(), magazine.getName(), e.getMessage()),  Category.MISSING_DATA);				
			}
		});
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}


}
