package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.MdfPortService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;

public class CopperDistributionFramePortsServerCsvHandler  extends ServerCsvHandler{
	private List<MdfPort> ports = new ArrayList<>();
//	private IConnectionAndPortsManager portsManager;
	private MdfService mdfService;
	private MdfCabinetService mdfCabinetService;
	private MdfPortService mdfPortService;
	
	public CopperDistributionFramePortsServerCsvHandler(Attribute[] attributes, String versionId, MdfService mdfService,
				MdfCabinetService mdfCabinetService, MdfPortService mdfPortService) {
		super(attributes, versionId);
		this.mdfService = mdfService;
		this.mdfCabinetService = mdfCabinetService;
		this.mdfPortService = mdfPortService;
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
			addError("ucmdb.exception.mdfport.mdf.missing", Category.MISSING_DATA, lineNumber, portName);
//			addErrorMessage("Missing MDF Object Id  for MDF port "+portName,  Category.MISSING_DATA);
			return;
		}
//		Mdf mdf = versionService.getMdfByObjectID(versionId,mdfObjectId);
		Mdf mdf = mdfService.findByObjectIdAndVersionId(mdfObjectId, versionId);
		if(mdf == null)
		{
			addError("ucmdb.exception.mdfport.mdf.notfound", Category.MISSING_DATA, lineNumber, mdfObjectId, portName);
//			addErrorMessage("No MDF with object ID "+mdfObjectId+" for MDF port "+portName,  Category.MISSING_DATA);
			return;
		}
		
		
		if(cabinetName == null)
		{
			addError("ucmdb.exception.mdfport.cabinetname.missing", Category.MISSING_DATA, lineNumber, portName, mdf.getName());
//			addErrorMessage("Missing MDF Cabinet Name for MDF port "+portName+" on MDF "+mdf.getName(),  Category.MISSING_DATA);
			return;
		}
//		MdfCabinet cabinet = mdf.getMdfCabinetByName(cabinetName);
		MdfCabinet cabinet = mdfCabinetService.findByNameAndMdfId(cabinetName, mdf.getID_NPT());
		if(cabinet == null)
		{
			addError("ucmdb.exception.mdfport.cabinet.notfound", Category.MISSING_DATA, lineNumber, cabinetName, portName, mdf.getName());
//			addErrorMessage("No MDF cabinet found with name "+cabinetName+" MDF port "+portName+" on MDF "+mdf.getName(),  Category.MISSING_DATA);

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
//		
		int intRow = Integer.valueOf(rowIndex);
		int intColumn = Integer.valueOf(columnIndex);
		
//		MdfPort oldPort = getMdfPort(cabinet, rowIndex, columnIndex);
		MdfPort oldPort = mdfPortService.findByCabinetIdAndKey(cabinet.getId(), intRow, intColumn);
				
		if(oldPort == null)
		{
			addError("ucmdb.exception.mdfport.oldport.notfound", Category.MISSING_DATA, lineNumber, rowIndex, columnIndex, cabinetName, mdf.getName());
//			addErrorMessage("No Port found with index "+rowIndex+"-"+columnIndex +" on Cabinet "+cabinetName+" on Copper Distribution Frame "+mdf.getName(),  Category.MISSING_DATA);
			return;
		}
//		else
//		{
//			MdfPort port = new MdfPort();
			
//			MdfMagazine magazine = new MdfMagazine();
//			magazine.setCabinet(cabinet.getId());
			
//			port.setMagazine(magazine);
//			port.setRowIndex(Integer.valueOf(rowIndex));
//			port.setColumnIndex(Integer.valueOf(columnIndex));
			oldPort.setPortName(portName);
			oldPort.setColor(color);
			//port.setSubscriberNo(subscriberNo);
			//port.setSubscriberType(subscriberType);
			//port.setExchange(exchange);
			oldPort.setDescription(description);
			//port.setMsanPort(msanPort);
			oldPort.setBsw(bsw);
			oldPort.setBswPair(bswPair);
			
			
			mdfPortService.save(oldPort);
//		}
	}

//	private Map<String, Map<String, MdfPort>> portCache = new HashMap<>();
	
//	private MdfPort getMdfPort(MdfCabinet cabinet, String rowIndex, String columnIndex) {
		
//		if(!portCache.containsKey(cabinet.getId()))
//		{
//			Map<String, MdfPort> mdfPorts = cabinet.getMagazines().stream().flatMap(m -> m.getPorts().stream()).collect(Collectors.toMap(MdfPort::getKey, Function.identity()));
			
//			Map<String, MdfPort> mdfPorts = mdfMagazines.stream()
//					.flatMap(m -> {
//						return mdfPortService.findByMagazine(m.getId()).stream();
//					})
//					.collect(Collectors.toMap(MdfPort::getKey, Function.identity()));
//			
//			portCache.put(cabinet.getId(), mdfPorts);
//		}
//		
//		return portCache.get(cabinet.getId()).get(rowIndex + "-" + columnIndex);
//	}

	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
//		portsManager.updateMdfMagazinePorts(ports, versionId);
		
//		portCache.clear();
//		portCache = null;
	}
}
