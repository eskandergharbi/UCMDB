package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.toolbox.ua.ActionEnum;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.ddf.Magazine.MagazineType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumpering;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumperingEnums.OspJumperingSide;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumperingEnums.OspJumperingType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinetType;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfCabinetType;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Component
public class FnOspConnectionParser extends FnGenericParser  implements HasLogger {
	public static SimpleDateFormat DEFAULT_DATE_FORMAT = new SimpleDateFormat("dd-MM-yyyy");
	private final static String[] ALPHABET = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N",
			"O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z" };
	
	private Map<String, Integer> ericssonMinMap = new HashMap<>();
	private Map<String, Integer> siemensVMinMap = new HashMap<>();
	private Map<String, Integer> siemensVDashMap = new HashMap<>();
	private Map<String, Integer> huawei2MaxMap = new HashMap<>();
	private Map<String, String> huawei2CharPrefixMap = new HashMap<>();
	private Map<String, Boolean> siemensFormatMap = new HashMap<>();
	private Map<String, Integer> alphabetMap = new HashMap<>();	
	private Map<String, MdfCabinet> mdfCabinetMap = new HashMap<>();
	private Map<String, MdfMagazine> magazineMap = new HashMap<>();
	private Set<String>mdfCabinet2IncreaseColumnSizeBy1Set = new HashSet<>();
	private Set<String> mdfCabinet2IncreaseRowSizeBy1Set = new HashSet<>();
	private Set<String> portSet = new HashSet<>();
	private Map<String, MdfCabinet> siemensVCabinetMap = new HashMap<>();
	private Map<String, Mdf> loadedMdfs = new HashMap<>();
	private Map<String, MdfhPart> mdfhIdMap = new HashMap<>();
	private Map<String, String> ospSuffixMap = new HashMap<>();
	private Map<String, OspJumpering> elementOspJumperingMap = new HashMap<>();



	
	
	private  class MdfhPart {

		public String suffix;
		public String code;
		public String zz;
		public String yy;
		public String xx;
		public String neId;
	}

	
	public FnAutoLoadingModel parseFiles(String folderPath, String versionId) {
		FnAutoLoadingModel FnAutoLoadingModel = new FnAutoLoadingModel();
		alphabetMap = new HashMap<>();
		for (int i = 0; i < ALPHABET.length; i++) {
			alphabetMap.put(ALPHABET[i], i + 1);
		}
		try
		{
			getLogger().info("Begin Parsing OspConnection From " + folderPath);
			if(null == folderPath || folderPath.isEmpty())
				throw new FileNotFoundException("Missing Folder Path");
			File folder = new File(folderPath);
			if(!folder.exists())
				throw new FileNotFoundException("Folder " + folder.getPath() + " not found");
			int nbOfElements = 0;
			String result = "";
			String files = "";
			File[] fList = folder.listFiles();
			
			O : for (File file : fList)
			{
				List<Map<String,String>> content = new ArrayList<>();
				
				if(file.isFile())
				{
					FileInputStream fileInput = new FileInputStream(file);
					Workbook workbook = null;
					if(file.getAbsolutePath().endsWith(".xls"))
					{
						workbook = new HSSFWorkbook(fileInput);
					}
					else if(file.getAbsolutePath().endsWith(".xlsx"))
					{
						workbook = new XSSFWorkbook(fileInput);
					}
					else
					{
						getLogger().error("file should be .xsl or .xlsx");
						continue;
					}
					files += file.getName() + ",";
					
					Sheet sheet = workbook.getSheetAt(0);
					Iterator<Row> rowIterator = sheet.iterator();
					Row row = rowIterator.next();
					int rowIndex = 1;
					String userName = "";
					result += getFileTitle(file.getName());
					Boolean isAllowed = true;
					Map<Integer, String> map = new HashMap<>();
					
					String exchangeCode = null;
					Site site = null;
					String motherExchange = null;
					
					while (rowIterator.hasNext())
					{
						// ignore first line
						row = rowIterator.next();
						if(row.getRowNum() < 2)
							continue;
						if(row.getRowNum() == 2)
						{
							getLogger().info("Processing row 2 in file: " + file.getName());
							getLogger().info("Row 2 content: " + row.getCell(1).toString());
							Cell cellB = row.getCell(1);
							if(cellB != null)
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
							
							if(!isAllowed(userName, ActionEnum.get("IMPORT_OSP_CONNECTION")))
							{
								result += getUserPermError(userName, "exchange");
								isAllowed = false;
								break;
							}
							else
							{
								result += getTableHeader();
								continue;
							}
						}
						if(row.getRowNum() == 3)
						{
							Iterator<Cell> cellIterator = row.cellIterator();
							Cell cellA = cellIterator.next();
							if(cellA != null)
								if("Exchange".equals(cellA.getStringCellValue()))
								{
									
									Cell cellB = cellIterator.next();
									
									if(cellB != null)
									{
										exchangeCode = cellB.getStringCellValue();
										Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId(exchangeCode, versionId);
										if(exchange == null)
										{
											result += _appendMessage(ERROR, rowIndex, "OspConnection File Template", NOT_IMPORTED, "Exchange "+exchangeCode+" not found");
											continue O;

										}
										else
										{
											site = UcmdbServiceProvider.getInstance().getSiteService().loadById(exchange.getSite());
											motherExchange = exchange.getMotherExchange() != null ? exchange.getMotherExchange() : exchangeCode;
										}
									continue;
									}
								}
							continue;
						}
						
						List<Mdf> mdfs = UcmdbServiceProvider.getInstance().getMdfService().getMDFHByExchangeCode(exchangeCode,versionId);
						Map<String, Mdf> mdfByKey = new HashMap<String, Mdf>();
						for (Mdf mdf : mdfs)
						{
							String[] mdfName = mdf.getName().split("_");
							if(mdfName != null && mdfName.length >= 2)
								mdfByKey.put(mdfName[1], mdf);
							
						}
						
						if(row.getRowNum() == 4)
						{
							Iterator<Cell> cellIterator = row.cellIterator();
							
							while (cellIterator.hasNext())
							{
								Cell cell = cellIterator.next();
								map.put(cell.getColumnIndex(), cell.getStringCellValue().trim());
							}
							
							if(map.isEmpty())
							{
								result += _appendMessage(ERROR, rowIndex, "OspConnection File Template", NOT_IMPORTED, "File Does Not Match The Required Template");
								break;
							}
							
							continue;
						}
						
						String port = null;
						String subscriberType = null;
						String wire = null;
						String mdfLine = null;
						String mdfh = null;
						String mdfH2 = null;
						String mdfH3 = null;
						String mdfH4 = null;
						String vpi = null;
						String vci = null;
						String vlanId = null;
						String mduSlno = null;
						String deviceOldName = null;
						String deviceNewName = null;
						
						Iterator<Cell> cellIterator = row.cellIterator();
						
						if(isRowEmpty(row))
							break;
						
						while (cellIterator.hasNext())
						{
							Cell cell = cellIterator.next();
							switch (map.get(cell.getColumnIndex()))
							{
								case "DEV/EQN - TID":
									port = cell.getStringCellValue();
									break;
								//								case "SUB_TYPE(8)":
								//									subscriberType = cell.getStringCellValue();
								//									break;
								//								case "WIRE(2)":
								//									wire = cell.getStringCellValue();
								//									break;
								case "MDF_LINE(10)":
									mdfLine = cell.getStringCellValue();
									break;
								case "MDFH(10)":
									mdfh = cell.getStringCellValue();
									break;
								case "DEVICE_NAMED":
									deviceNewName = cell.getStringCellValue();
									break;
								default:
									break;
							}
						}
						
						String identifier = "Exchange: " + exchangeCode + ", Port: " + port;
						nbOfElements++;
						
						if(exchangeCode == null || exchangeCode.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Exchange code is mandatory");
							continue;
						}
						
						if(port == null || port.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "Port is mandatory");
							continue;
						}
						
						if(mdfh == null || mdfh.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "MDFH is mandatory");
							continue;
						}
						
						if(mdfLine == null || mdfLine.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "MDF_LINE is mandatory");
							continue;
						}
						
						if(deviceNewName == null || deviceNewName.isEmpty())
						{
							result += _appendMessage(ERROR, rowIndex, identifier, NOT_IMPORTED, "DEVICE_NAMED is mandatory");
							continue;
						}
						
						Map<String,String> line = new HashMap<>();
						
						line.put("MDFH", mdfh);
						line.put("EXC", exchangeCode);
						line.put("MDF_LINE", mdfLine);
						line.put("DEVICE_NAME", deviceNewName);
						line.put("EQN", port);
						
						content.add(line);
						
					}
					
					fillMaxMap(content, file.getName(), exchangeCode);
					for(Map<String, String> line : content)
					{
						fillNesAndPhysicalConfigurationForMDF(line.get("MDFH"), exchangeCode, motherExchange, site, result,file.getName());
					}
					postProcessingNes();
					
					fillOspConnection(content, exchangeCode, file.getName());
					
					UcmdbServiceProvider.getInstance()
					.getMdfService().
					importMdfs(new ArrayList<>(loadedMdfs.values()),versionId);
					UcmdbServiceProvider.getInstance()
					.getMdfService().importMdfPhysicalConfiguration( new ArrayList<>(mdfCabinetMap.values()), new ArrayList<>(), new ArrayList<>(),versionId);
					UcmdbServiceProvider.getInstance().getImportServiceImpl().importOspJumpering(new ArrayList<>(elementOspJumperingMap.values()), versionId);
					
					result += _appendMessage(INFO, 0, file.getName(), CREATED_SUCCESSFULLY, null);
					
					if(isAllowed)
						result += "</table><br><br>";
					fileInput.close();
				}
			}
						
			FnAutoLoadingModel.setMessage(result);
			FnAutoLoadingModel.setFolder(folderPath);
			FnAutoLoadingModel.setFiles(files);
			FnAutoLoadingModel.setOperation("OspConnection Auto-loading");
			FnAutoLoadingModel.setNbOfElements(nbOfElements);
			FnAutoLoadingModel.setImportDate(sdf.format(new Date()));
			getLogger().info("Finish Parsing OspConnection !");

		}catch(FileNotFoundException e) {
			getLogger().error("Error while parsing OspConnection : "+e.getMessage());
			FnAutoLoadingModel.setMessage(null);
		}
		catch(Exception e)
		{
			getLogger().error("Error while parsing OspConnection : " + e.getMessage(), e);
			FnAutoLoadingModel.setMessage(null);
		}
		return FnAutoLoadingModel;
	}
	
	



	private void fillMaxMap(List<Map<String, String>> content, String fileName , String excCode) {
		getLogger().info("Start fillMaxMap method ...");
		Map<String, List<Integer>> siemensVMap = new HashMap<>();
		Map<String, List<Integer>> siemensMap = new HashMap<>();
		Map<String, List<Integer>> ericssonMap = new HashMap<>();
		Map<String, List<Integer>> huawei2Map = new HashMap<>();
		Map<String, List<String>> huawei2CharMap = new HashMap<>();
			try {

				getLogger().debug("Start parsing File "+fileName);
				try {
					try {
						for (Map<String, String> map : content) {
							try {

								String id = map.get("MDFH").trim();
								
								id = id.toUpperCase();

								String zz = null;
								id = id.replaceAll("\\.", "").replaceAll("'", "");
								String id3 = id.replaceAll("-", "");
								String xx = null;
								String yy = null;


								if (id.matches(
										"(\\d{3})-(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16)-(\\d{1,3})")) {
									xx = id3.substring(0, 3);
									yy = id3.substring(3, 5);
									zz = id3.substring(5);
									String key = excCode + "_" + xx + yy;
									if (siemensVDashMap.containsKey(key)) {
										int zz1 = siemensVDashMap.get(key);
										if (getIntegerValue(zz) > zz1)
											siemensVDashMap.put(key, new Integer(zz));
									} else {
										siemensVDashMap.put(key, new Integer(zz));
									}

								}
								if (id3.matches(
										"(\\d{2})(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16)(\\d{1,3})")) {
									xx = id3.substring(0, 2);
									yy = id3.substring(2, 4);
									zz = id3.substring(4);
									String key = excCode + "_" + xx + "_" + yy;

									fillMap(key, zz, siemensVMap);

								}
								if (id3.matches(
										"(\\d{3})(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16)(\\d{1,3})")) {
									xx = id3.substring(0, 3);
									yy = id3.substring(3, 5);
									zz = id3.substring(5);
									String key = excCode + "_" + xx + "_" + yy;


									fillMap(key, zz, siemensVMap);
								}

								if (id3.matches("\\d{9}")) {
									xx = id3.substring(0, 5);
									yy = id3.substring(5, 7);
									zz = id3.substring(7);
									String key = excCode + "_" + xx;
									fillMap(key, zz, siemensMap);
								}
								if (id3.matches("\\d{8}")) {
									xx = id3.substring(0, 5);
									yy = id3.substring(5, 7);
									zz = id3.substring(7);
									String key = excCode + "_" + xx;
									fillMap(key, zz, siemensMap);
								}
								if (id3.matches("\\d{7}")) {

									xx = id3.substring(0, 5);
									yy = id3.substring(5, 6);
									zz = id3.substring(6);
									String key = excCode + "_" + xx;
									fillMap(key, zz, siemensMap);
								}
								if (id3.matches("\\d{6}")) {
									xx = id3.substring(0, 4);
									yy = id3.substring(4, 5);
									zz = id3.substring(5);
									String key = excCode + "_" + xx;
									fillMap(key, zz, siemensMap);
								}

								if (id.matches("(\\d{2})(\\d{2})(\\d{2})")) {
									xx = getStringByGroup(id, "(\\d{2})(\\d{2})(\\d{2})", 1);
									zz = getStringByGroup(id, "(\\d{2})(\\d{2})(\\d{2})", 3);
									yy = getStringByGroup(id, "(\\d{2})(\\d{2})(\\d{2})", 2);
									String key = excCode + "_" + xx + "_" + yy;
									fillMap(key, zz, ericssonMap);
								}
								if (id.matches("(\\d{2})-(\\d{2})-(\\d{1,2})")) {
									xx = getStringByGroup(id, "(\\d{2})-(\\d{2})-(\\d{1,2})", 1);
									zz = getStringByGroup(id, "(\\d{2})-(\\d{2})-(\\d{1,2})", 3);
									yy = getStringByGroup(id, "(\\d{2})-(\\d{2})-(\\d{1,2})", 2);
									String key = excCode + "_" + xx + "_" + yy;
									fillMap(key, zz, ericssonMap);
								}
								if (id.matches("(\\d{3})(\\d{2})(\\d{2})")) {
									xx = getStringByGroup(id, "(\\d{3})(\\d{2})(\\d{2})", 1);
									zz = getStringByGroup(id, "(\\d{3})(\\d{2})(\\d{2})", 3);
									yy = getStringByGroup(id, "(\\d{3})(\\d{2})(\\d{2})", 2);
									String key = excCode + "_" + xx + "_" + yy;
									fillMap(key, zz, ericssonMap);
								}
								if (id.matches("(\\d{3})-(\\d{2})-(\\d{2})")) {
									xx = getStringByGroup(id, "(\\d{3})-(\\d{2})-(\\d{2})", 1);
									zz = getStringByGroup(id, "(\\d{3})-(\\d{2})-(\\d{2})", 3);
									yy = getStringByGroup(id, "(\\d{3})-(\\d{2})-(\\d{2})", 2);
									String key = excCode + "_" + xx + "_" + yy;
									fillMap(key, zz, ericssonMap);
								}

								String id2 = id.replaceAll("-", "");
								if (id2.matches("(\\d{5,30})")) {

									int l = id2.length();

									xx = id2.substring(0, l - 1);
									yy = id2.substring(l - 1);
									String key = excCode + "_" + xx;
									fillMap(key, yy, huawei2Map);

									xx = id2.substring(0, l - 2);
									yy = id2.substring(l - 2);
									key = excCode + "_" + xx;
									fillMap(key, yy, huawei2Map);

									xx = id2.substring(0, l - 3);
									yy = id2.substring(l - 3);
									key = excCode + "_" + xx;
									fillMap(key, yy, huawei2Map);

									if (l == 5) {
										xx = id2.substring(0, 3);
										yy = id2.substring(3);
										key = excCode + "_" + xx;
									}

								} else if (id2.matches("(\\d{4})")) {
									xx = id2.substring(0, 2);
									yy = id2.substring(2);
									String key = excCode + "_" + xx;
									fillMap(key, yy, huawei2Map);

									xx = id2.substring(0, 3);
									yy = id2.substring(3);
									key = excCode + "_" + xx;
									fillMap(key, yy, huawei2Map);
								} else if (id2.matches("(\\d{2,3})")) {
									xx = id2.substring(0, 2);
									yy = id2.substring(2);

									if (yy.isEmpty())
										yy = "0";

									String key = excCode + "_" + xx;
									fillMap(key, yy, huawei2Map);
								} else if (id.matches("(.*)-(\\d+)")) {
									xx = getStringByGroup(id, "(.*)-(\\d+)", 1);
									yy = getStringByGroup(id, "(.*)-(\\d+)", 2);
									String key = excCode + "_" + xx;
									fillMap(key, yy, huawei2Map);
								} else if (id.matches("(.*\\w)(\\d+)")) {
									xx = getStringByGroup(id, "(.*\\w)(\\d+)", 1);
									yy = getStringByGroup(id, "(.*\\w)(\\d+)", 2);
									String key = excCode + "_" + xx;
									if (huawei2CharMap.containsKey(key)) {
										huawei2CharMap.get(key).add(yy);
									} else {
										List<String> list = new ArrayList<>();
										list.add(yy);
										huawei2CharMap.put(key, list);
									}
								}

							} catch (Exception e) {
								getLogger().error("Error while getting SGSNs:", e);
							}
						}
					} catch (Exception e) {
						getLogger().error("Error:", e);
					}

				} catch (Exception e) {
					e.printStackTrace();
				}
				getLogger().debug("End parsing File " + fileName);
			} catch (Exception e) {
				e.printStackTrace();
			}
		

		for (String key : ericssonMap.keySet()) {
			List<Integer> list = ericssonMap.get(key);
			Collections.sort(list);
			int max = list.get(list.size() - 1);
			if (max <= 10)
				ericssonMinMap.put(key, list.get(0));
		}

		for (String key : huawei2Map.keySet()) {
			List<Integer> list = huawei2Map.get(key);
			Collections.sort(list);
			int max = list.get(list.size() - 1);
			if (max <= 128)
				huawei2MaxMap.put(key, max);

		}

		for (String key : huawei2CharMap.keySet()) {

			List<String> list = huawei2CharMap.get(key);
			Collections.sort(list);
			for (String val : list) {
				int l = val.length();
				String yy = val;
				String prefix = "";
				if (l > 3) {
					prefix = val.substring(0, l - 3);
					yy = val.substring(l - 3);
				}

				if (getIntegerValue(yy) != null && getIntegerValue(yy) > 128) {
					prefix = val.substring(0, l - 2);
					yy = val.substring(l - 2);
				}

				prefix = key + prefix;
				String key2 = key + val;

				huawei2CharPrefixMap.put(key2, prefix);
			}

		}

		for (String key : siemensVMap.keySet()) {


			List<Integer> list = siemensVMap.get(key);
			Collections.sort(list);
			int max = list.get(list.size() - 1);
			if (max >= 11 && max <= 100)
				siemensVMinMap.put(key, list.get(0));
			else if (max >= 129 && max <= 200)
				siemensVMinMap.put(key, list.get(0));
		}

		for (String key : siemensMap.keySet()) {
			List<Integer> list = siemensMap.get(key);
			Collections.sort(list);
			int min = list.get(0);
			boolean isEvenNumber = false;
			boolean isGreaterThan8 = false;
			boolean isGreaterThan15 = false;

			if (min > 0) {
				for (int i = 0; i < list.size(); i++) {
					int j = list.get(i);
					if (j % 2 == 0) {
						isEvenNumber = true;
					}
					if (j > 8)
						isGreaterThan8 = true;
					if (j > 15)
						isGreaterThan15 = true;
				}

				if (isEvenNumber && !isGreaterThan8) {
					siemensFormatMap.put(key, false);
				}
				if (!isEvenNumber && !isGreaterThan15) {
					siemensFormatMap.put(key, true);
				}
			}
		}
		getLogger().info("End fillMaxMap method ...");
	}
	
	private void postProcessingNes( ) {
	for (String neId : mdfCabinet2IncreaseColumnSizeBy1Set) {
			MdfCabinet cab = mdfCabinetMap.get(neId);
			Mdf mdf = loadedMdfs.get(neId);
			List<MdfMagazine> magazines =UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(cab.getId());
			if ("MDFH_Huawei_2".equals(mdf.getType())) {
				cab.setColumnSize(cab.getColumnSize() + 1);
				for (MdfMagazine magazine : magazines) {
					magazine.setColumnSize(cab.getColumnSize());
					List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService().
							findByMagazine(magazine.getId());
					for (MdfPort port : ports) {
						port.setColumnIndex(port.getColumnIndex() + 1);
					}
				}
			} else if ("MDFH_Huawei_1".equals(mdf.getType())) {
				cab.setColumnSize(cab.getColumnSize() + 1);
				for (MdfMagazine magazine : magazines) {
					magazine.setColumnSize(cab.getColumnSize());
					List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService().
							findByMagazine(magazine.getId());
					for (MdfPort port : ports) {
					
						port.setColumnIndex(port.getColumnIndex() + 1);
					}
				}
			} else if ("MDFH_Alcatel".equals(mdf.getType())) {
				cab.setColumnSize(cab.getColumnSize() + 1);
				for (MdfMagazine magazine : magazines) {
					magazine.setColumnSize(cab.getColumnSize());
					List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService().
							findByMagazine(magazine.getId());
					for (MdfPort port : ports) {
					
						port.setColumnIndex(port.getColumnIndex() + 1);
					}
				}
			} else {
				cab.setColumnSize(cab.getColumnSize() + 1);
			}
		}

		for (String neId : mdfCabinet2IncreaseRowSizeBy1Set) {
			MdfCabinet cab = mdfCabinetMap.get(neId);
			cab.setRowSize(cab.getRowSize() + 1);

			Mdf mdf = loadedMdfs.get(neId);
			List<MdfMagazine> magazines_ = UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(cab.getId());
			for (MdfMagazine magazine : magazines_) {
				magazine.setStartRowIndex(magazine.getStartRowIndex() + 1);

				if ("MDFH_Ericsson".equals(mdf.getType()) || "MDFH_Siemens_V".equals(mdf.getType())) {
					List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService().
							findByMagazine(magazine.getId());
					for (MdfPort port : ports) {
					
						port.setRowIndex(port.getRowIndex() + 1);
					}
				}
			}

		}

		for (MdfCabinet cab : siemensVCabinetMap.values()) {
			List<MdfMagazine> magazines__ = UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(cab.getId());
			
			if (cab.getColumnSize() < 100)
				cab.setColumnSize(100);
			else if (cab.getColumnSize() > 128 && cab.getColumnSize() < 200)
				cab.setColumnSize(200);

			for (MdfMagazine magazine : magazines__) {
				List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService().
						findByMagazine(magazine.getId());
				for (MdfPort port : ports) {
				
					if (port.getColumnIndex() > 100) {
						cab.setColumnSize(200);
						break;
					}
				}
			}

			for (MdfMagazine magazine : magazines__) {
				magazine.setColumnSize(cab.getColumnSize());
			}
		}
	}

	private void fillMap(String key, String zz, Map<String, List<Integer>> map) {
		if (zz != null) {
			if (map.containsKey(key)) {
				List<Integer> list = map.get(key);
				list.add(new Integer(zz));
			} else {
				List<Integer> list = new ArrayList<Integer>();
				list.add(new Integer(zz));
				map.put(key, list);
			}
		}

	}
	
	private String getPortFromTid(String port) {
		String realPortKey = "";
		if(port != null)
		{
			String[] ports = port.split("/");
			if(ports != null)
			{
				
				ports[0] = ports[0].replaceAll("[^0-9]", "");
				realPortKey = "1/" + ports[0] + "/" + ports[1] + "/0/" + ports[2];
			}
		}
		return realPortKey;
	}
	
	private Mdf getMDF(String mdfLine, Map<String, Mdf> mdfByKey) {
		
		if(mdfLine != null)
		{
			
			String mdfId = mdfLine.trim().toUpperCase();
			
			
			
			String[] ports = mdfLine.split("-");
			if(ports != null)
			{
				return mdfByKey.get(ports[0]);
			}
			
		}
		return null;
	}
	
	private void fillNesAndPhysicalConfigurationForMDF(String id, String excCode, String motherExc, Site site, String result, String fileName) throws Exception{
		String manufacture = "";
		String xx = "";
		String yy = "";
		String zz = "";
		String magazineName = "";
		String portName = id;
		
		String neId = "";
		String suffix = "";
		String code = "";
		String id2 = id.replaceAll(" ", "");
		id = id.replaceAll("\\.", "").replaceAll("'", "");
		String id3 = id.replaceAll("-", "");
		String siemenskey = "";
		
		boolean isMatching = false;
		boolean isHuawei = isHuawei(excCode, motherExc);
		
		
		
		if (id2.matches("(?i)(\\d{5})(\\d{2})(\\d{2})b")) {
			xx = getStringByGroup(id2, "(?i)(\\d{5})(\\d{2})(\\d{2})b", 1);
			yy = getStringByGroup(id2, "(?i)(\\d{5})(\\d{2})(\\d{2})b", 2);
			zz = getStringByGroup(id2, "(?i)(\\d{5})(\\d{2})(\\d{2})b", 3);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens_H";
			suffix = "SH";
			isMatching = true;
		}
		if (!isMatching && id2.matches("(?i)(\\d{5})(\\d{2})(\\d{1})b")) {
			xx = getStringByGroup(id2, "(?i)(\\d{5})(\\d{2})(\\d{1})b", 1);
			yy = getStringByGroup(id2, "(?i)(\\d{5})(\\d{2})(\\d{1})b", 2);
			zz = getStringByGroup(id2, "(?i)(\\d{5})(\\d{2})(\\d{1})b", 3);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens_H";
			suffix = "SH";
			isMatching = true;
		}
		if (!isMatching && id2.matches("(?i)(\\d{5})(\\d{1})(\\d{1})b")) {
			xx = getStringByGroup(id2, "(?i)(\\d{5})(\\d{1})(\\d{1})b", 1);
			yy = getStringByGroup(id2, "(?i)(\\d{5})(\\d{1})(\\d{1})b", 2);
			zz = getStringByGroup(id2, "(?i)(\\d{5})(\\d{1})(\\d{1})b", 3);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens_H";
			suffix = "SH";
			isMatching = true;
		}
		if (!isMatching && id2.matches("(?i)(\\d{4})(\\d{1})(\\d{1})b")) {
			xx = getStringByGroup(id2, "(?i)(\\d{4})(\\d{1})(\\d{1})b", 1);
			yy = getStringByGroup(id2, "(?i)(\\d{4})(\\d{1})(\\d{1})b", 2);
			zz = getStringByGroup(id2, "(?i)(\\d{4})(\\d{1})(\\d{1})b", 3);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens_H";
			suffix = "SH";
			isMatching = true;
		}
		if (!isHuawei && !isMatching
				&& id3.matches("(\\d{2})(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16)(\\d{1,3})")) {
			xx = id3.substring(0, 2);
			yy = id3.substring(2, 4);
			zz = id3.substring(4);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens_V";
			suffix = "SV";
			siemenskey = excCode + "_" + xx + "_" + yy;
			if (siemensVMinMap.containsKey(siemenskey)) {
				isMatching = true;
			}

			String xxxyy = id3.substring(0, 5);
			String keySV = excCode + "_" + xxxyy;
			if (siemensVDashMap.containsKey(keySV)) {
				isMatching = false;
			}

		}
		if (!isHuawei && !isMatching && id.matches("(\\d{2})(\\d{2})(\\d{2})")) {
			xx = getStringByGroup(id, "(\\d{2})(\\d{2})(\\d{2})", 1);
			zz = getStringByGroup(id, "(\\d{2})(\\d{2})(\\d{2})", 3);
			yy = getStringByGroup(id, "(\\d{2})(\\d{2})(\\d{2})", 2);
			neId = excCode + "_" + xx;
			code = xx;
			manufacture = "Ericsson";
			suffix = "E";
			String key = excCode + "_" + xx + "_" + yy;
			if (ericssonMinMap.containsKey(key)) {
				isMatching = true;
			}
		}
		if (!isHuawei && !isMatching && id.matches("(\\d{2})-(\\d{2})-(\\d{1,2})")) {
			xx = getStringByGroup(id, "(\\d{2})-(\\d{2})-(\\d{1,2})", 1);
			zz = getStringByGroup(id, "(\\d{2})-(\\d{2})-(\\d{1,2})", 3);
			yy = getStringByGroup(id, "(\\d{2})-(\\d{2})-(\\d{1,2})", 2);
			neId = excCode + "_" + xx;
			code = xx;
			manufacture = "Ericsson";
			suffix = "E";
			String key = excCode + "_" + xx + "_" + yy;
			if (ericssonMinMap.containsKey(key)) {
				isMatching = true;
			}
		}
		if (!isMatching && id3.matches("(\\d{2})(\\d{2})(\\d{2})")) {

			int l = id3.length();
			xx = id3.substring(0, l - 3);
			yy = id3.substring(l - 3);

			String key = excCode + "_" + xx;
			Integer max = huawei2MaxMap.get(key);
			if (max != null) {
				isMatching = true;
			} else {
				xx = id3.substring(0, l - 2);
				yy = id3.substring(l - 2);
				key = excCode + "_" + xx;
				max = huawei2MaxMap.get(key);
				if (max != null) {
					isMatching = true;
				} else {
					xx = id3.substring(0, l - 1);
					yy = id3.substring(l - 1);
					key = excCode + "_" + xx;
					max = huawei2MaxMap.get(key);
					if (max != null) {
						isMatching = true;
					}
				}
			}

			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Huawei_2";
			suffix = "H2";
		}
		if (!isHuawei && !isMatching
				&& id3.matches("(\\d{3})(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16)(\\d{1,3})")) {
			xx = id3.substring(0, 3);
			yy = id3.substring(3, 5);
			zz = id3.substring(5);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens_V";
			suffix = "SV";
			siemenskey = excCode + "_" + xx + "_" + yy;
			if (siemensVMinMap.containsKey(siemenskey)) {
				isMatching = true;
			}
		}
		if (!isHuawei && !isMatching && id.matches("(\\d{3})(\\d{2})(\\d{2})")) {
			xx = getStringByGroup(id, "(\\d{3})(\\d{2})(\\d{2})", 1);
			zz = getStringByGroup(id, "(\\d{3})(\\d{2})(\\d{2})", 3);
			yy = getStringByGroup(id, "(\\d{3})(\\d{2})(\\d{2})", 2);
			neId = excCode + "_" + xx;
			code = xx;
			manufacture = "Ericsson";
			suffix = "E";
			String key = excCode + "_" + xx + "_" + yy;
			if (ericssonMinMap.containsKey(key)) {
				isMatching = true;
			}
		}
		if (!isHuawei && !isMatching && id.matches("(\\d{3})-(\\d{2})-(\\d{2})")) {
			xx = getStringByGroup(id, "(\\d{3})-(\\d{2})-(\\d{2})", 1);
			zz = getStringByGroup(id, "(\\d{3})-(\\d{2})-(\\d{2})", 3);
			yy = getStringByGroup(id, "(\\d{3})-(\\d{2})-(\\d{2})", 2);
			neId = excCode + "_" + xx;
			code = xx;
			manufacture = "Ericsson";
			suffix = "E";
			String key = excCode + "_" + xx + "_" + yy;
			if (ericssonMinMap.containsKey(key)) {
				isMatching = true;
			}
		}
		if (!isHuawei && !isMatching && id3.matches("\\d{9}")) {
			xx = id3.substring(0, 5);
			yy = id3.substring(5, 7);
			zz = id3.substring(7);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens";
			suffix = "S";
			siemenskey = excCode + "_" + xx;

			if (siemensFormatMap.containsKey(siemenskey)) {
				isMatching = true;
			}
		}
		if (!isHuawei && !isMatching && id3.matches("\\d{8}")) {

			xx = id3.substring(0, 5);
			yy = id3.substring(5, 7);
			zz = id3.substring(7);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens";
			suffix = "S";
			siemenskey = excCode + "_" + xx;

			if (siemensFormatMap.containsKey(siemenskey)) {
				isMatching = true;
			}
		}
		if (!isHuawei && !isMatching && id3.matches("\\d{7}")) {

			xx = id3.substring(0, 5);
			yy = id3.substring(5, 6);
			zz = id3.substring(6);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens";
			suffix = "S";
			siemenskey = excCode + "_" + xx;

			if (siemensFormatMap.containsKey(siemenskey)) {
				isMatching = true;
			}
		}
		if (!isHuawei && !isMatching && id3.matches("\\d{6}")) {

			xx = id3.substring(0, 4);
			yy = id3.substring(4, 5);
			zz = id3.substring(5);
			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Siemens";
			suffix = "S";
			siemenskey = excCode + "_" + xx;

			if (siemensFormatMap.containsKey(siemenskey)) {
				isMatching = true;
			}
		}
		if (!isMatching && id3.matches("(\\d{5,30})")) {

			int l = id3.length();
			xx = id3.substring(0, l - 3);
			yy = id3.substring(l - 3);
			String key = excCode + "_" + xx;
			Integer max = huawei2MaxMap.get(key);
			if (max != null) {
				isMatching = true;
			} else {
				xx = id3.substring(0, l - 2);
				yy = id3.substring(l - 2);
				key = excCode + "_" + xx;
				max = huawei2MaxMap.get(key);
				if (max != null) {
					isMatching = true;
				} else {
					xx = id3.substring(0, l - 1);
					yy = id3.substring(l - 1);
					key = excCode + "_" + xx;
					max = huawei2MaxMap.get(key);
					if (max != null) {
						isMatching = true;
					}
				}
			}

			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Huawei_2";
			suffix = "H2";
		}
		if (!isMatching && id3.matches("(\\d{4})")) {
			xx = id3.substring(0, 2);
			yy = id3.substring(2);
			String key = excCode + "_" + xx;
			if (huawei2MaxMap.containsKey(key)) {
				isMatching = true;
			} else {
				xx = id3.substring(0, 3);
				yy = id3.substring(3);
				key = excCode + "_" + xx;
				if (huawei2MaxMap.containsKey(key)) {
					isMatching = true;
				}
			}

			if (!isMatching) {
				xx = id3.substring(0, 2);
				yy = id3.substring(2);
				key = excCode + "_" + xx;
				isMatching = true;
			}

			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Huawei_2";
			suffix = "H2";
		}
		if (!isMatching && id3.matches("(\\d{2,3})")) {
			xx = id3.substring(0, 2);
			yy = id3.substring(2);

			if (yy.isEmpty())
				yy = "0";

			isMatching = true;

			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Huawei_2";
			suffix = "H2";
		}
		if (!isMatching && id.replaceAll("-", "").matches("(?i)(\\D)(\\d{1,2})([a|b])(\\d{1,2})")) {
			String w = id.substring(0, 1).toUpperCase();
			code = w;
			neId = excCode + "_" + w;
			xx = getStringByGroup(id.replaceAll("-", ""), "(?i)(\\D)(\\d{1,2})([a|b])(\\d{1,2})",
					2);
			yy = getStringByGroup(id.replaceAll("-", ""), "(?i)(\\D)(\\d{1,2})([a|b])(\\d{1,2})",
					3);
			zz = getStringByGroup(id.replaceAll("-", ""), "(?i)(\\D)(\\d{1,2})([a|b])(\\d{1,2})",
					4);
			manufacture = "Huawei_1";
			suffix = "H1";
			isMatching = true;
		}
		if (!isMatching && id.matches("(\\d{2})-(\\D)-(\\d{2,3})")) {
			xx = getStringByGroup(id, "(\\d{2})-(\\D)-(\\d{2,3})", 1);
			zz = getStringByGroup(id, "(\\d{2})-(\\D)-(\\d{2,3})", 3);
			yy = getStringByGroup(id, "(\\d{2})-(\\D)-(\\d{2,3})", 2);
			neId = excCode + "_" + xx;
			code = xx;
			manufacture = "Alcatel";
			suffix = "A";
			isMatching = true;
		}
		if (!isMatching && id.matches("(\\d{2})(\\D)(\\d{2,3})")) {
			xx = getStringByGroup(id, "(\\d{2})(\\D)(\\d{2,3})", 1);
			zz = getStringByGroup(id, "(\\d{2})(\\D)(\\d{2,3})", 3);
			yy = getStringByGroup(id, "(\\d{2})(\\D)(\\d{2,3})", 2);
			neId = excCode + "_" + xx;
			code = xx;
			manufacture = "Alcatel";
			suffix = "A";
			isMatching = true;
		}
		if (!isMatching && id.matches("(.*)-(\\d+)")) {
			xx = getStringByGroup(id, "(.*)-(\\d+)", 1);
			yy = getStringByGroup(id, "(.*)-(\\d+)", 2);
			String key = excCode + "_" + xx;
			if (huawei2MaxMap.containsKey(key)) {
				isMatching = true;
			}

			code = xx;
			neId = excCode + "_" + xx;
			manufacture = "Huawei_2";
			suffix = "H2";
		}

		if (!isMatching && id.matches("(.*\\w)(\\d+)")) {
			String key = excCode + "_" + id;
			if (huawei2CharPrefixMap.containsKey(key)) {
				xx = huawei2CharPrefixMap.get(key);
				yy = key.replace(xx, "");
				neId = xx;
				xx = neId.replace(excCode + "_", "");
				code = xx;
				manufacture = "Huawei_2";
				suffix = "H2";
				isMatching = true;
			}
		}

		if (!isMatching) {
			throw new Exception("MDFH [" + id + "] with exc [" + excCode + "] does not match with the expected formats");
		
		}


		// String siteId = site.getId();
		String type = "MDFH_" + manufacture;

		if ("Siemens_H".equalsIgnoreCase(manufacture)) {
			neId = neId + "_MH";
			// return;//test
		} else if ("Siemens".equalsIgnoreCase(manufacture)) {
			neId = neId + "_S_MH";
			// return;//test
		} else if ("Siemens_V".equalsIgnoreCase(manufacture)) {
			neId = neId + "_SV_MH";
			// return;//test
		} else if ("Huawei_1".equalsIgnoreCase(manufacture)) {
			neId = neId + "_MH";
			// return;//test
		} else if ("Huawei_2".equalsIgnoreCase(manufacture)) {
			neId = neId + "_H2_MH";
			// return;//test
		} else if ("Ericsson".equalsIgnoreCase(manufacture)) {
			neId = neId + "_E_MH";
			// return;//test
		} else if ("Alcatel".equalsIgnoreCase(manufacture)) {
			neId = neId + "_A_MH";
			// return;//test
		}
		
		Mdf mdf = new Mdf();
		mdf.setName(neId);
		mdf.setExternalCode(neId);
		mdf.setObjectId(neId);
		mdf.setName(neId);
		mdf.setSite(site.getId());
		
		/* CopperDistributionFrameType mdfType = UcmdbServiceProvider.getInstance()
				 .getCopperDistributionFrameTypeService()
				 .loadById(type);*/
		mdf.setType(type);
		mdf.setCode(code);
		mdf.setExchangeCode(excCode);
		
		MdfhPart mdfhPart = new MdfhPart();
		mdfhPart.neId = neId;
		mdfhPart.xx = xx;
		mdfhPart.yy = yy;
		mdfhPart.zz = zz;
		mdfhPart.code = code;
		mdfhPart.suffix = suffix;
		String mdfhKey = excCode + "_" + id + "_" + fileName;
		mdfhIdMap.put(mdfhKey, mdfhPart);
		
		
		loadedMdfs.put(neId, mdf);
		

		int rowSize = 1;
		int columnSize = 1;
		int magazineStartColumn = 1;
		int magazineStartRow = 1;
		int magazineRowSize = 1;
		int magazineColumnSize = 1;
		int columnStartingIndex = 1;

		if ("Siemens_H".equals(manufacture)) {
			Integer zzInt = getIntegerValue(zz);
			if (zzInt != null) {
				rowSize = (zzInt + 1) / 2;
			}
			columnSize = getIntegerValue(yy);
			magazineName = yy;
			if (yy.length() == 1)
				magazineName = "0" + yy;
			try {
				magazineStartColumn = new Integer(yy);
			} catch (Exception e) {
			}
			magazineRowSize = rowSize;

			columnStartingIndex = getMin(new Integer(yy), columnStartingIndex);
		}
		if ("Siemens".equals(manufacture)) {
			Integer zzInt = getIntegerValue(zz);
			rowSize = zzInt;
			if (siemensFormatMap.get(siemenskey)) {
				if (zzInt != null) {
					rowSize = (zzInt + 1) / 2;
				}
			}
			columnSize = getIntegerValue(yy);
			magazineName = yy;
			if (yy.length() == 1)
				magazineName = "0" + yy;
			try {
				magazineStartColumn = new Integer(yy);
			} catch (Exception e) {
			}
			magazineRowSize = rowSize;

			columnStartingIndex = getMin(new Integer(yy), columnStartingIndex);
		}
		if ("Siemens_V".equals(manufacture)) {
			Integer yyInt = getIntegerValue(yy);
			if (yyInt != null) {
				rowSize = yyInt;
				magazineStartRow = yyInt;
			}
			columnSize = getIntegerValue(zz);
			magazineName = yy;
			if (yy.length() == 1)
				magazineName = "0" + yy;

		} else if ("Huawei_1".equals(manufacture)) {
			Integer xInt = getIntegerValue(xx);
			if (xInt != null) {
				rowSize = (xInt + 1) * 2;
			}
			columnSize = getIntegerValue(zz);
			magazineName = xx + "-" + yy;
			if (xx.length() == 1)
				magazineName = "0" + xx + "-" + yy;
			magazineName = magazineName.toLowerCase();
			magazineColumnSize = columnSize;
			if (magazineName.toLowerCase().contains("a"))
				magazineStartRow = (getIntegerValue(xx) * 2) + 1;
			else
				magazineStartRow = (getIntegerValue(xx) * 2) + 2;
		} else if ("Huawei_2".equals(manufacture)) {
			rowSize = 1;
			Integer yInt = getIntegerValue(yy);
			if (yInt != null) {
				columnSize = yInt;
			}
			magazineName = "Horizontal";
			magazineColumnSize = columnSize;
		} else if ("Alcatel".equals(manufacture)) {

			columnSize = getIntegerValue(zz);
			magazineColumnSize = columnSize;
			magazineName = yy.toLowerCase();
			if ("37-A-001".equals(id))
				magazineName = "a";

			rowSize = alphabetMap.get(yy.toUpperCase());
			magazineStartRow = alphabetMap.get(yy.toUpperCase());
		} else if ("Ericsson".equals(manufacture)) {
			rowSize = getIntegerValue(yy);
			magazineStartRow = getIntegerValue(yy);
			columnSize = 10;
			magazineColumnSize = columnSize;
			magazineName = yy;
		}

		MdfCabinet cab = null;
		if (!mdfCabinetMap.containsKey(neId)) {
			 cab = new MdfCabinet();
			cab.setMdfId(neId);
			cab.setName("Horizontal");
			MdfCabinetType cabType=UcmdbServiceProvider
					.getInstance()
					.getMdfCabinetTypeService().findAnyMatching(QMdfCabinetType
							.mdfCabinetType
							.name.equalsIgnoreCase("Horizontal"))
					.stream().findFirst().orElse(null);
			if(cabType!=null)
			cab.setCabinetType(cabType.getId());
			cab.setExternalCode(neId);
			cab.setRowSize(rowSize);
			cab.setColumnSize(columnSize);
			cab.setColumnStartingIndex(columnStartingIndex);
			cab.setRowStartingIndex(1);
			
			mdfCabinetMap.put(neId, cab);
		} else {
			cab = mdfCabinetMap.get(neId);
		}

		rowSize = getMax(rowSize, cab.getRowSize());
		columnSize = getMax(columnSize, cab.getColumnSize());
		columnStartingIndex = getMin(columnStartingIndex, cab.getColumnStartingIndex());

		if (columnStartingIndex == 0 && ("Siemens_H".equals(manufacture) || "Siemens".equals(manufacture))) {
			mdfCabinet2IncreaseColumnSizeBy1Set.add(neId);
		}
		if ("Siemens_V".equals(manufacture)) {
			siemensVCabinetMap.put(neId, cab);
		}
		if ((("Ericsson".equals(manufacture) || "Siemens_V".equals(manufacture)) && getIntegerValue(yy) == 0)) {
			mdfCabinet2IncreaseRowSizeBy1Set.add(neId);
		}
		if (("Huawei_2".equals(manufacture) && getIntegerValue(yy) == 0)) {
			mdfCabinet2IncreaseColumnSizeBy1Set.add(neId);
		}
		if (("Huawei_1".equals(manufacture) && getIntegerValue(zz) == 0)) {
			mdfCabinet2IncreaseColumnSizeBy1Set.add(neId);
		}
		if (("Alcatel".equals(manufacture) && getIntegerValue(zz) == 0)) {
			mdfCabinet2IncreaseColumnSizeBy1Set.add(neId);
		}

		cab.setRowSize(rowSize);
		cab.setColumnSize(columnSize);
		cab.setColumnStartingIndex(columnStartingIndex);

		// magazine creation
		MdfMagazine magazine = null;
		String key = neId + "_" + magazineName;
		if (!magazineMap.containsKey(key)) {

			magazine = new MdfMagazine();
			magazine.setId(neId);
			magazine.setCabinet(cab.getId());
			magazine.setName(magazineName);
			magazine.setMagazineType(MagazineType.Horizontal);
			magazine.setImpedance("120");
			magazine.setStartRowIndex(magazineStartRow);
			magazine.setStartColumnIndex(magazineStartColumn);
			magazine.setRowSize(magazineRowSize);
			magazine.setColumnSize(magazineColumnSize);

		//	cab.getMagazines().add(magazine);
			magazineMap.put(key, magazine);
		} else
			magazine = magazineMap.get(key);

		int portColumnIndex = 0;
		int portRowIndex = 1;

		if ("Siemens_H".equals(manufacture)) {
			magazineColumnSize = 1;
			magazineRowSize = rowSize;
			portColumnIndex = getIntegerValue(yy);
			portRowIndex = (getIntegerValue(zz) + 1) / 2;
		}
		if ("Siemens".equals(manufacture)) {
			magazineColumnSize = 1;
			magazineRowSize = rowSize;
			portColumnIndex = getIntegerValue(yy);
			portRowIndex = getIntegerValue(zz);
			if (siemensFormatMap.get(siemenskey)) {
				portRowIndex = (getIntegerValue(zz) + 1) / 2;
			}
		} else if ("Siemens_V".equals(manufacture)) {
			magazineColumnSize = cab.getColumnSize();
			portColumnIndex = getIntegerValue(zz);
			if (siemensVMinMap.get(siemenskey) == 0) {
				portColumnIndex = portColumnIndex + 1;
			}
			portRowIndex = getIntegerValue(yy);
			magazineRowSize = 1;
		} else if ("Huawei_1".equals(manufacture)) {
			magazineColumnSize = columnSize;
			magazineRowSize = 1;
			portColumnIndex = getIntegerValue(zz);
			if (magazineName.toUpperCase().contains("A"))
				portRowIndex = (getIntegerValue(xx) * 2) + 1;
			else
				portRowIndex = (getIntegerValue(xx) * 2) + 2;
		} else if ("Huawei_2".equals(manufacture)) {
			magazineColumnSize = columnSize;
			magazineRowSize = 1;
			portColumnIndex = getIntegerValue(yy);
		} else if ("Alcatel".equals(manufacture)) {
			magazineColumnSize = columnSize;
			magazineRowSize = 1;
			portColumnIndex = getIntegerValue(zz);
			portRowIndex = alphabetMap.get(yy.toUpperCase());
		} else if ("Ericsson".equals(manufacture)) {
			magazineColumnSize = columnSize;
			magazineRowSize = 1;
			portColumnIndex = getIntegerValue(zz);
			String ericssonkey = excCode + "_" + xx + "_" + yy;
			if (ericssonMinMap.get(ericssonkey) == 0) {
				portColumnIndex = portColumnIndex + 1;
			}
			portRowIndex = getIntegerValue(yy);
		}
List<MdfMagazine> magazines = new ArrayList<>();
	if(cab.getId()!=null)
		magazines=UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(cab.getId());
	for (MdfMagazine _magazine : magazines) {
			_magazine.setRowSize(magazineRowSize);
			_magazine.setColumnSize(magazineColumnSize);
		}

		// port creation
		String key2 = neId + "_" + portName;
		if (!portSet.contains(key2)) {
			MdfPort port = new MdfPort();
			port.setNodeId(neId);
			port.setId(portName);
			port.setNodeType("MDFH");
			port.setPortName(portName);
			port.setExternalCode(portName);
			port.setRowIndex(portRowIndex);
			port.setColumnIndex(portColumnIndex);
			magazine.setName(magazineName);
			addPortToMagazine(magazine, port);
			portSet.add(key2);
		}
		
	}
	



	private  List<MdfPort> addPortToMagazine(MdfMagazine magazine, MdfPort port) {
		List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService().
			findByMagazine(magazine.getId());
		
		ports.add(port);
		Map<String, MdfPort> portMap = new HashMap<String, MdfPort>();
		for (MdfPort _port : ports) {
			portMap.put(_port.getPortName(), _port);
		}
		return new ArrayList<>(portMap.values());

	}
	
	private boolean isHuawei(String excCode, String motherExc) {
		if (motherExc != null && !motherExc.equals(excCode)
				&& (excCode.toUpperCase().startsWith("I") || excCode.toUpperCase().startsWith("O")))
			return true;
		return false;
	}
	
	private String  getStringByGroup(String input, String regex, int group) {
		if (input == null || regex == null)
			return null;
		Pattern p = Pattern.compile(regex);
		Matcher m = p.matcher(input);
		if (m.find()) {
			return m.group(group);
		}
		return null;
	}
	
	private Integer getIntegerValue(String value) {
		try {
			return new Integer(value.trim());
		} catch (Exception e) {
		}
		return null;
	}
	
	private int getMin(Integer value1, Integer value2) {
		if (value1 == null)
			return value2;
		if (value2 == null)
			return value1;

		if (value1 < value2)
			return value1;
		else
			return value2;
	}
	
	private int getMax(Integer rowSize, Integer rowSize2) {
		if (rowSize == null)
			return rowSize2;
		if (rowSize2 == null)
			return rowSize;

		if (rowSize > rowSize2)
			return rowSize;
		else
			return rowSize2;
	}
	
	private MdfPort getMdfPort(String mdfLine, Mdf mdf) {
		if(mdfLine != null)
		{
			String[] ports = mdfLine.split("-");
			if(ports != null && ports.length >= 3)
			{
				List<MdfCabinet> mdfCabinets = UcmdbServiceProvider
						.getInstance()
						.getMdfCabinetService().findByMdfId(mdf.getId());
				for (MdfCabinet cabinet : mdfCabinets) {
					List<MdfMagazine> magazines = UcmdbServiceProvider
							.getInstance().getMdfMagazineService().findByCabinetId(cabinet.getId());
					for (MdfMagazine magazine : magazines) {
						List<MdfPort> ports_ = UcmdbServiceProvider.getInstance().getMdfPortService().
								findByMagazine(magazine.getId());
						
						for (MdfPort port : ports_)
						{
							if(ports[1].equals("0" + port.getRowIndex()) && ports[2].equals("0" + port.getColumnIndex()))
								return port;
						}}}
			}
		}
		return null;
	}
	
	private void fillOspConnection(List<Map<String,String>> list, String excCode, String fileName) {

			try {

				getLogger().debug("Start parsing OspConnection from  " +fileName);
				try {

					for (Map<String, String> map : list) {
						try {
							 createOsp(excCode, map, fileName);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			getLogger().debug("End parsing OspConnection from  " + fileName);
		
	}
	
	private void createOsp(String excCode, Map<String, String> map, String fileName) {
		String id = map.get("MDFH").trim();
		String deviceName = map.get("DEVICE_NAME").trim();
		String mdfLine = map.get("MDF_LINE").trim();
		
		id = id.trim();
		id = id.toUpperCase();
		id = id.replaceAll("\\.", "").replaceAll("'", "");

		String neId = "";
		String suffix = "";

		String mdfhKey = excCode + "_" + id + "_" + fileName;
		if (mdfhIdMap.containsKey(mdfhKey)) {
			MdfhPart mdfhPart = mdfhIdMap.get(mdfhKey);
			neId = mdfhPart.neId;
			suffix = mdfhPart.suffix;
		} else {

			return;
		}

		if (ospSuffixMap.containsKey(neId)) {
			String suffix1 = ospSuffixMap.get(neId);
			if (!suffix1.equals(suffix))
				neId = neId + "_" + suffix;
		}
		ospSuffixMap.put(neId, suffix);
		
		parseElementOspJumperingFromLink(neId, map);

	}
	
	private void parseElementOspJumperingFromLink(String element2Id, Map<String, String> map) {
		try {
			String excCode = map.get("EXC").trim();
			String element1Id = map.get("DEVICE_NAME").trim();

			String mdfh = map.get("MDFH").trim();
			String element1Type = "MTAN";
			if (element1Id.toUpperCase().contains("MA5616") || element1Id.toUpperCase().contains("MA5818")
					|| element1Id.toUpperCase().contains("MA5811S"))
				element1Type = "MDU";
			else if (element1Id.toUpperCase().toUpperCase().contains("MA5612"))
				element1Type = "ONT";
			else if (element1Id.toUpperCase().contains("AN500620"))
				element1Type = "ONT";
			String element1key = "";
			String mdfLine = map.get("MDF_LINE").trim();
			String eqn = map.get("EQN").trim();

			if (element1Id.isEmpty()) {
				return;
			}

			element1key = getkey(eqn, element1Id);
			if (element1key == null)
			  element1key = getkey(mdfLine, element1Id);
			

			if (element1key == null) {
					//TODO ADD ERROR 
				return;
			}

			String element1Side = "Front";
			String element2Type = "CopperDistributionFrame";
			 String mdfId = element2Id.replace(excCode + "_", "");
			String element2key = mdfh;// mdfh.replace(mdfId, "");
			//if (element2key.startsWith("-"))
			// element2key = element2key.replaceFirst("-", "");
			String element2Side = "Front";
			String vlan = map.get("VLAN_ID");
			String deviceName = map.get("DEVICE_NAME");

			String netStatus = "Spare pair";
	

			NetStatus ntStatus = new NetStatus(netStatus);
			ntStatus.setName(netStatus);

			SubNetStatus subNetStatus = null;

			createElementOspJumpering(element1Id, element1Type, element1key, element1Side, element2Id, element2Type,
					element2key, element2Side, ntStatus, subNetStatus, null, null, excCode, deviceName, eqn, mdfLine, mdfh);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private String getkey(String value, String deviceName) {

		String key = null;
		if (value != null) {
			if (value.matches("(\\w+)-(\\d+)[-|\\.](\\d+)[-|\\.](\\d+)")) {
				int frame = new Integer(
						getStringByGroup(value, "(\\w+)-(\\d+)[-|\\.](\\d+)[-|\\.](\\d+)", 2));
				int slot = new Integer(
						getStringByGroup(value, "(\\w+)-(\\d+)[-|\\.](\\d+)[-|\\.](\\d+)", 3));
				int port = new Integer(
						getStringByGroup(value, "(\\w+)-(\\d+)[-|\\.](\\d+)[-|\\.](\\d+)", 4));

				if (deviceName.toUpperCase().contains("_CAS"))
					frame = 0;
				else if (deviceName.toUpperCase().contains("AN511606B"))
					frame = 1;
				else if (deviceName.toUpperCase().contains("AN500620"))
					frame = 1;

				key = "1/" + frame + "/" + slot + "/0/" + port;
			} else if (value.matches("(\\w+)(\\d{2})(\\d{2})(\\d{2})")) {
				int frame = new Integer(
						getStringByGroup(value, "(\\w+)(\\d{2})(\\d{2})(\\d{2})", 2));
				int slot = new Integer(getStringByGroup(value, "(\\w+)(\\d{2})(\\d{2})(\\d{2})", 3));
				int port = new Integer(getStringByGroup(value, "(\\w+)(\\d{2})(\\d{2})(\\d{2})", 4));

				if (deviceName.toUpperCase().contains("_CAS"))
					frame = 0;
				else if (deviceName.toUpperCase().contains("AN511606B"))
					frame = 1;
				else if (deviceName.toUpperCase().contains("AN500620"))
					frame = 1;

				key = "1/" + frame + "/" + slot + "/0/" + port;
			} else if (value.matches("(\\d+)-(\\d+)-(\\d+)")) {
				int frame = new Integer(getStringByGroup(value, "(\\d+)-(\\d+)-(\\d+)", 1));
				int slot = new Integer(getStringByGroup(value, "(\\d+)-(\\d+)-(\\d+)", 2));
				int port = new Integer(getStringByGroup(value, "(\\d+)-(\\d+)-(\\d+)", 3));

				if (deviceName.toUpperCase().contains("_CAS"))
					frame = 0;
				else if (deviceName.toUpperCase().contains("AN511606B"))
					frame = 1;
				else if (deviceName.toUpperCase().contains("AN500620"))
					frame = 1;

				key = "1/" + frame + "/" + slot + "/0/" + port;
			}
		}

		return key;
	}
	
	private OspJumpering createElementOspJumpering(String element1Id, String element1Type, String element1key,
			String element1Side, String element2Id, String element2Type, String element2key, String element2Side,
			NetStatus netStatus, SubNetStatus subNetStatus, String updateDate, String updatedBy,
			String exc, String deviceName, String eqn, String mdfLine, String mdfh) {

		try {
			
			if("MDU".equalsIgnoreCase(element1Type) || "MTAN".equalsIgnoreCase(element1Type) || "ONT".equalsIgnoreCase(element1Type) )
				element1Id = removeDashAndDot(element1Id);
			if("MDU".equalsIgnoreCase(element2Type) || "MTAN".equalsIgnoreCase(element2Type) || "ONT".equalsIgnoreCase(element2Type) )
				element2Id = removeDashAndDot(element2Id);
			
			OspJumpering elementOspJumpering = new OspJumpering(element1Id, OspJumperingType.valueOf(element1Type), element1key,
					OspJumperingSide.valueOf(element1Side), element2Id, OspJumperingType.valueOf(element2Type), element2key, OspJumperingSide.valueOf(element2Side));
			elementOspJumpering.setChangedBy(updatedBy);
			elementOspJumpering.setNetStatus(netStatus);
			elementOspJumpering.setSubNetStatus(subNetStatus);

			String key = exc + "_" + element1Id + "_" + element2Id + "_" + element1key + "_" + element2key;

			elementOspJumperingMap.put(key, elementOspJumpering);
				
			return elementOspJumpering;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	public static String getIdStatic() {
		return UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}
	private String removeDashAndDot(String value) {

		if (value.matches("\\d+.\\d+.\\d+.\\d+")){
			return value;
		}
		value = value.replace("-", "_").replace(".", "_");
		

		return value;
	}
}