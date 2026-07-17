package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.mobinets.toolbox.ua.ActionEnum;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfPort;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Component
public class FnBSWParser extends FnGenericParser{
	
	private static final Log log = LogFactory.getLog(FnBSWParser.class);
	private List<MdfPort> ports = new ArrayList<>();
		
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId){
		FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
		try {
			log.info("Begin Parsing BSWs From "+folderPath);
			

			if (null == folderPath || folderPath.isEmpty()) 
				throw new FileNotFoundException ("Missing Folder Path");


			File folder = new File(folderPath);
			if (!folder.exists()) 
				throw new FileNotFoundException ("Folder " + folder.getPath() + " not found");

			int nbOfElements = 0;
			String result ="";
			String files="";
			
			File[] fList = folder.listFiles();
			for (File file : fList) {
				if (file.isFile()) {
				    Workbook workbook = null;

					FileInputStream fileInput = new FileInputStream(file);
				        
				            if (file.getAbsolutePath().endsWith(".xls")) {
				                workbook = new HSSFWorkbook(fileInput);
				            } else if (file.getAbsolutePath().endsWith(".xlsx")) {
				                workbook = new XSSFWorkbook(fileInput);
				            } else {
				                log.error("file should be .xls or .xlsx");
				                continue;
				            }

				            // Traitement du fichier...
				            files += file.getName() + ",";
				            
				     
					Sheet sheet = workbook.getSheetAt(0);
					Iterator<Row> rowIterator = sheet.iterator();
					Row row = rowIterator.next();
					int rowIndex = 1;
					String userName="";
					
					result+=getFileTitle(file.getName());
					Boolean isAllowed = true;
					while (rowIterator.hasNext()) {
						// ignore first line
						row = rowIterator.next();
						rowIndex++;
						if(rowIndex==2){
							Cell cellB = row.getCell(1);
							if(cellB!=null)
								userName = cellB.toString().trim();

							if(userName.contains(".")){
								try
								{
								  double user = Double.parseDouble(userName);
								  userName = ((int)user) +"";
								}catch (Exception e) {
									// TODO: handle exception
								}
							}
							
							
							if(!isAllowed(userName,ActionEnum.get("IMPORT_PORTS"))){
								result+=getUserPermError(userName,"BSWs");
								isAllowed = false;
								break;
							}
							else{
								result+=getTableHeader();
								continue;
							}
						}

						if(rowIndex==3)
							continue;

						String exchangeCode = row.getCell(0)!=null?row.getCell(0).toString():null;
						String cabinet = row.getCell(1)!=null?row.getCell(1).toString():null;
						String dp = row.getCell(2)!=null?row.getCell(2).toString():null;
						String dpPort = row.getCell(3)!=null?row.getCell(3).toString():null;
						String bsw = row.getCell(4)!=null?row.getCell(4).toString():null;
						String bswIndex = row.getCell(5)!=null?row.getCell(5).toString():null;

						String identifier = "BSW: "+cabinet+"_"+ dp +", Exchange: "+exchangeCode;
						nbOfElements++;
						
						if(exchangeCode == null || exchangeCode.isEmpty()){
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Exchange code is mandatory");
							continue;
						}

						if(cabinet == null || cabinet.isEmpty()){
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Cabinet is mandatory");
							continue;
						}
						
						if(dp == null || dp.isEmpty()){
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "DP is mandatory");
							continue;
						}
						
						if(dpPort == null || dpPort.isEmpty()){
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "DP Port is mandatory");
							continue;
						}

						//String bswName = exchangeCode+"_"+code;
					

						Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(exchangeCode, versionId);
						if(exchange == null){
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "Exchange not found in NEP");
							continue;
						}
						InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
						Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(dp, versionId);
						if(mdf == null)
						{
							result+=_appendMessage(ERROR,rowIndex, identifier, NOT_IMPORTED, "DP not found in NEP");
							continue;
						}
						
						
						
						MdfCabinet cabinetDP = 	UcmdbServiceProvider.getInstance().getMdfCabinetService().findByNameAndMdfId(cabinet,mdf.getId());
						if(cabinetDP == null)
						{
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Cabinet not found in NEP");
							continue;
						}
						
						try{
							
							MdfPort oldPort = getMdfPort(cabinetDP, dpPort);
							if(oldPort == null)
							{
								result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "No Port found with "+dpPort +" on Cabinet "+cabinet+" on DP "+mdf.getName());
								continue;
							}
							
								MdfPort port = new MdfPort();
								MdfMagazine magazine = new MdfMagazine();
								magazine.setCabinet(cabinetDP.getId());
								port.setMagazine(magazine.getId());
								
								String [] index = dpPort.split("-");
								
								port.setRowIndex(Integer.parseInt(index[0]));
								port.setColumnIndex(Integer.parseInt(index[1]));
																
								port.setBsw(bsw);
								port.setBswPair(bswIndex);
								
								ports.add(port);
						
								UcmdbServiceProvider.getInstance().getMdfPortService().updateMdfMagazinePorts( ports,versionId);
							//	result+=_appendMessage(INFO, rowIndex, identifier, CREATED_SUCCESSFULLY, null);
								
								result+=_appendMessage(INFO, rowIndex, identifier, UPDATED_SUCCESSFULLY, null);
						
							
				}
						catch(Exception e){
							log.error(e.getMessage(),e);
							result+=_appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, e.getMessage());
						}
					}
					if(isAllowed)
						result+="</table><br><br>";
					fileInput.close();
				}
			}
			
			FnAutoLoadingModel.setMessage(result);
			FnAutoLoadingModel.setFolder(folderPath);
			FnAutoLoadingModel.setFiles(files);
			FnAutoLoadingModel.setOperation("BSWs Auto-loading");
			FnAutoLoadingModel.setNbOfElements(nbOfElements);
			
			FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			
			log.info("Finish Parsing BSWs !");
			
		}catch(FileNotFoundException e) {
			log.error("Error while parsing BSWs : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		catch (Exception e) {
			log.error("Error while parsing BSWs : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		return FnAutoLoadingModel;
	}
	
	private Map<String, Map<String, MdfPort>> portCache = new HashMap<>();
	
	private MdfPort getMdfPort(MdfCabinet cabinet, String dpPort) {
		Map<String, MdfPort> mdfPorts  =new HashMap<>();
		if(!portCache.containsKey(cabinet.getId()))
		{
			List<MdfMagazine> mdfMagazines = UcmdbServiceProvider.getInstance().getMdfMagazineService()
					.findAnyMatching(QMdfMagazine.mdfMagazine.cabinet.eq(cabinet.getId()));
		for(MdfMagazine mdf : mdfMagazines) {
			List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService()
			.findAnyMatching(QMdfPort.mdfPort.magazine.eq(mdf.getId()));
			mdfPorts.putAll(ports.stream()
			.collect(Collectors.toMap(MdfPort::getKey, Function.identity())));
		}
		
			portCache.put(cabinet.getId(), mdfPorts);
		}
		
		return portCache.get(cabinet.getId()).get(dpPort);
	}

}

