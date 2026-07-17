package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.OdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.OdfPortService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;

public class FiberDistributionFramePortsServerCsvHandler extends ServerCsvHandler{
	private List<OdfPort> ports = new ArrayList<>();
//	private IConnectionAndPortsManager portsManager;
	private OdfService odfService;
	private OdfCabinetService odfCabinetService;
	private OdfPortService odfPortService;
	
	public FiberDistributionFramePortsServerCsvHandler(Attribute[] attributes, String versionId, OdfService odfService,
			OdfCabinetService odfCabinetService, OdfPortService odfPortService) {
		super(attributes, versionId);
		this.odfService = odfService;
		this.odfCabinetService = odfCabinetService;
		this.odfPortService = odfPortService;
	}
	
	@Override
	public void line(String[] _cols, int lineNumber) {
		super.line(_cols, lineNumber);
		
		if(valueTab == null)
			return;
		
		String portName = valueTab[0] ;
		String rowIndex = valueTab[1] ;
		String columnIndex = valueTab[2]; 
		String odfObjectId = valueTab[3];
		String color = valueTab[4];
		String description = valueTab[5];
		String cabinetName = valueTab[6];
//		String magazineName = valueTab[10];
		String atbName = valueTab[8];
		String atbLongitude = valueTab[9];
		String atbLatitude = valueTab[10];
		String atbSize = valueTab[11];
		
		if(portName == null)
			portName = "";
		if(odfObjectId == null)
		{
			addError("ucmdb.exception.odfport.odf.missing", Category.MISSING_DATA, lineNumber, portName);
			return;
		}
		
		Odf mdf = odfService.findByObjectIdAndVersionId(odfObjectId, versionId);
		if(mdf == null)
		{
			addError("ucmdb.exception.odfport.odf.notfound", Category.MISSING_DATA, lineNumber, odfObjectId, portName);
			return;
		}
		
		
		if(cabinetName == null)
		{
			addError("ucmdb.exception.odfport.cabinetname.missing", Category.MISSING_DATA, lineNumber, portName, mdf.getName());
			return;
		}
		OdfCabinet cabinet = odfCabinetService.findByNameAndOdfId(cabinetName, mdf.getID_NPT());
		
		if(cabinet == null)
		{
			addError("ucmdb.exception.odfport.cabinet.notfound", Category.MISSING_DATA, lineNumber, cabinetName, portName, mdf.getName());
			return;
		}
		
//		if(magazineName == null)
//		{
//			addErrorMessage("Missing ODF Magazine Name for ODF port "+portName+" on Cabinet "+cabinetName+" on ODF "+mdf.getName(), NeTypes.FIBER_DISTRIBUTION_FRAME, Category.MISSING_DATA);
//			return;
//		}
//		
//		OdfMagazine magazine = cabinet.getOdfMagazineByName(magazineName);
//		if(magazine  == null)
//		{
//			addErrorMessage("No ODF Magazine found with name "+magazineName+" ODF port "+portName+" on Cabinet "+cabinetName+" on ODF "+mdf.getName(), NeTypes.FIBER_DISTRIBUTION_FRAME, Category.MISSING_DATA);
//			return;
//		}
		
//		Map<String,OdfPort> portsMap = magazine.getPorts().stream().collect(Collectors.toMap(OdfPort::getKey, Function.identity()));
		
//		OdfPort oldPort = portsMap.get(rowIndex+"-"+columnIndex);
//		if(oldPort == null)
//		{
//			addErrorMessage("No ODF Port found with index "+rowIndex+"-"+columnIndex+" on ODF Magazine "+magazineName+" on Cabinet "+cabinetName+" on ODF "+mdf.getName(), NeTypes.FIBER_DISTRIBUTION_FRAME, Category.MISSING_DATA);
//			return;
//		}
//		else
//		{
		
			int intRow = Integer.valueOf(rowIndex);
			int intColumn = Integer.valueOf(columnIndex);
		
			OdfPort port = odfPortService.findByCabinetIdAndKey(cabinet.getId(), intRow, intColumn);
			
			if (port == null) {
				addError("ucmdb.exception.odfport.oldport.notfound", Category.MISSING_DATA, lineNumber, rowIndex, columnIndex, cabinetName, mdf.getName());
				return;
			}
//			OdfPort port = new OdfPort();
//			OdfMagazine magazine = new OdfMagazine();
//			magazine.setCabinet(cabinet.getId());
//			port.setMagazine(magazine.getId());
			
//			port.setRowIndex(Integer.valueOf(rowIndex));
//			port.setColumnIndex(Integer.valueOf(columnIndex));
			port.setPortName(portName);
			port.setColor(color);
			//port.setSubscriberNo(subscriberNo);
			//port.setSubscriberType(subscriberType);
			//port.setExchange(exchange);
			port.setDescription(description);
			//port.setMsanPort(msanPort);
			port.setAtbName(atbName);
			port.setAtbLongitude(atbLongitude);
			port.setAtbLatitude(atbLatitude);
			port.setAtbSize(atbSize);
//			ports.add(port);
			
			odfPortService.save(port);
//		}
	}

	
	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
}
