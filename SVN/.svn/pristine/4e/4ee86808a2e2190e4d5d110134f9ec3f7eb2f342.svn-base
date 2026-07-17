package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfPort;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfPortService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


public class MdfPortsServerCsvHandler extends ServerCsvHandler {
	private MdfService mdfService;
	private List<MdfPort> ports = new ArrayList<>();
	private MdfCabinetService mdfCabinetService;
	private MdfPortService mdfPortService;
	public MdfPortsServerCsvHandler(Attribute[] attributes, String versionId,MdfService mdfService, MdfCabinetService mdfCabinetService,MdfPortService mdfPortService) {
		super(attributes, versionId);
		this.mdfService=mdfService;
		this.mdfCabinetService=mdfCabinetService;
		this.mdfPortService=mdfPortService;
	}
	
	@Override
	public void line(String[] _cols, int lineNumber) {
		super.line(_cols, lineNumber);
		
		if(valueTab == null)
			return;
		
		String portName = valueTab[0] ;
		String rowIndex = valueTab[1] ;
		String columnIndex = valueTab[2]; 
		String mdfObjectId = valueTab[3];
		String color = valueTab[4];
		//String subscriberNo = valueTab[5];
		//String subscriberType = valueTab[6];
		//String exchange = valueTab[7];
		String description = valueTab[5];
		String cabinetName = valueTab[6];
//		String magazineName = valueTab[10];
		//String msanPort = valueTab[11];
		String bsw = valueTab[7];
		String bswPair = valueTab[8];
		
		if(portName == null)
			portName = "";
		if(mdfObjectId == null)
		{
			addError("Missing MDF Object Id  for MDF port "+portName,  Category.MISSING_DATA);
			return;
		}
		Mdf mdf = mdfService.findByObjectIdAndVersionId(mdfObjectId, versionId);
		if(mdf == null)
		{
			addError("No MDF with object ID "+mdfObjectId+" for MDF port "+portName,  Category.MISSING_DATA);
			return;
		}
		
		
		if(cabinetName == null)
		{
			addError("Missing MDF Cabinet Name for MDF port "+portName+" on MDF "+mdf.getName(),  Category.MISSING_DATA);
			return;
		}
		MdfCabinet cabinet = mdfCabinetService.findByName(cabinetName);
		if(cabinet == null)
		{
			addError("No MDF cabinet found with name "+cabinetName+" MDF port "+portName+" on MDF "+mdf.getName(),  Category.MISSING_DATA);

			return;
		}
		
//		if(magazineName == null)
//		{
//			addErrorMessage("Missing MDF Magazine Name for MDF port "+portName+" on Cabinet "+cabinetName+" on MDF "+mdf.getName(),  Category.MISSING_DATA);
//			return;
//		}
		
//		MdfMagazine magazine = cabinet.getMdfMagazineByName(magazineName);
//		if(magazine  == null)
//		{
//			addErrorMessage("No MDF Magazine found with name "+magazineName+" MDF port "+portName+" on Cabinet "+cabinetName+" on MDF "+mdf.getName(),  Category.MISSING_DATA);
//			return;
//		}
//		
//		Map<String,MdfPort> portsMap = magazine.getPorts().stream().collect(Collectors.toMap(MdfPort::getKey, Function.identity()));
//		Mdf
		List<MdfMagazine> mdfMagazine = UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(cabinet.getId());
		
		MdfPort oldPort = mdfPortService.findAnyMatching(QMdfPort.mdfPort.magazine.
				in(mdfMagazine.stream().map(MdfMagazine::getId).collect(Collectors.toList()))
						.and(QMdfPort.mdfPort.rowIndex.eq(Integer.valueOf(rowIndex)))
						.and(QMdfPort.mdfPort.columnIndex.eq(Integer.valueOf(columnIndex)))).stream().findFirst().orElse(null);
				
				
		if(oldPort == null)
		{
			addError("No Port found with index "+rowIndex+"-"+columnIndex +" on Cabinet "+cabinetName+" on Copper Distribution Frame "+mdf.getName(),  Category.MISSING_DATA);
			return;
		}
//		else
//		{
			MdfPort port = new MdfPort();
			MdfMagazine magazine = new MdfMagazine();
			magazine.setCabinet(cabinet.getId());
			port.setMagazine(magazine.getId());
			port.setRowIndex(Integer.valueOf(rowIndex));
			port.setColumnIndex(Integer.valueOf(columnIndex));
			port.setPortName(portName);
			port.setColor(color);
			//port.setSubscriberNo(subscriberNo);
			//port.setSubscriberType(subscriberType);
			//port.setExchange(exchange);
			port.setDescription(description);
			//port.setMsanPort(msanPort);
			port.setBsw(bsw);
			port.setBswPair(bswPair);
			
			ports.add(port);
//		}
	}

	private Map<String, Map<String, MdfPort>> portCache = new HashMap<>();
	
	

	@Override
	public void endDocument() {
		UcmdbServiceProvider.getInstance().getMdfPortService().updateMdfMagazinePorts(ports, versionId);
		portCache.clear();
		portCache = null;
	}
	
	
}
