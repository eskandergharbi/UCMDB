package com.nettom.ace.ucmdb.api.fnParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import com.mobinets.toolbox.ua.ActionEnum;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Component
public class FnGenericParser {
	private static final Log log = LogFactory.getLog(FnCabinetParser.class);
	protected static final String ERROR="ERROR";
	protected static final String INFO="INFO";
	protected static final String WARNING="WARNING";
	
	protected static final String CREATED_SUCCESSFULLY="Created successfully";
	protected static final String UPDATED_SUCCESSFULLY="Updated successfully";
	protected static final String NOT_IMPORTED="Not Imported";
	protected static final String NOT_SAVED="Not Saved";
	protected SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy:HH:mm:ss");
	public final static int CELL_TYPE_BLANK = 3;
	protected String _appendMessage(String type, int rowIndex, String identifier, String description, String errorMsg){
		String result="";
		if(description==null)
			description="";
		String color="color:black";
		switch(type){
		case ERROR:
			color="color:red";
			break;
		case WARNING:
			color="color:black";
			break;
		case INFO:
			color="color:green";
			break;
		}
		result+="<tr style=\""+color+"\"><td> "+type+" </td><td> "+rowIndex+" </td><td> "+identifier+" </td><td> "+description+" </td>";
		if(errorMsg!=null && !errorMsg.isEmpty())
			result+="<td> "+errorMsg+" </td></tr>";
		else
			result+="<td> </td></tr>";
		return result;
	}

	protected String _addFixedAddInfo(String versionId, String identifier,int rowIndex, String userName, String elementId,ElementType elementType,  Map<String, ElementCustomizedAttribute> customizedAttributes,String attributeName, String value, Map<String, ElementAdditionalInfo> existingAddInfos) {
		String warningMsg="";
		List<ElementAdditionalInfoFixed> fixedAdditionalInfos = new ArrayList<>();
		ElementCustomizedAttribute attr =  customizedAttributes.get(attributeName.toLowerCase());
		if(attr!=null){
			ElementAdditionalInfo addInfo = existingAddInfos.get(attributeName.toLowerCase());
			if(addInfo==null)
				addInfo = new ElementAdditionalInfo(attributeName, value, attr.getDefaultCategory(), "");
			else
				addInfo.setValue(value);
			addInfo.setElementId(elementId);
			addInfo.setElementType(elementType);
			addInfo.setVersionId(versionId);
			fixedAdditionalInfos.add(new ElementAdditionalInfoFixed(addInfo, attr.getId()));
			//AdditionalInfoReportingElement additionalInfoTransporter = new AdditionalInfoReportingElement(elementId, null, new ArrayList<>(), fixedAdditionalInfos);
			try{
				UcmdbServiceProvider.getInstance().getElementAdditionalInfoFixedService().saveElementAdditionalInfoFixed(fixedAdditionalInfos);
			}
			catch(Exception e){
				log.error(e.getMessage(),e);
				String msg = e.getMessage();
				if(msg!=null)
					msg = msg.replaceAll("Error while saving AdditionalInfo ", "");
				warningMsg+=_appendMessage(WARNING,rowIndex, identifier, "'"+attributeName+"' "+NOT_SAVED, msg);
			}
		}
		else
			warningMsg+=_appendMessage(WARNING,rowIndex, identifier, null,"Customizable Attribute '"+ attributeName+"' not found ");
		
		return warningMsg;
	}
	protected String getFileTitle(String fileName){
		return "<b>File: </b>"+fileName+"<br>";
	}
	protected String getTableHeader(){
		return "<br><table border=1><tr><td></td><td><b>Row</b></td><td><b>Element</b></td><td><b>Status</b></td><td><b>Failure Reason</b></td></tr>";
	}
	
	protected String getUserPermError(String username, String element){
		return "<span style=\"color:red\"><br> User '"+username+"' has no permission to autoload "+element+"! <br><br></span>";
	}
	public boolean isAllowed(String userName, ActionEnum action){
		if(userName==null || userName.isEmpty())
			return false;
		try{
			return UcmdbServiceProvider.getInstance().getUAServiceRestClient().isActionAllowed(userName, action);
		}catch(Exception e){
			log.error(e.getMessage(),e);
			return false;	
		}

		
	}
	public static boolean isRowEmpty(Row row) {
	    for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
	        Cell cell = row.getCell(c);
	        if (cell != null && !cell.getCellType().equals( CellType.BLANK))
	            return false;
	    }
	    return true;
	}

	public Workbook getWorkBook(File file) throws IOException {
		Workbook workbook = null;
		if(file.isFile())
		{
			
			FileInputStream fileInput = new FileInputStream(file);
			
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
				log.error("file should be .xsl or .xlsx");
			}
			
		}
		
		return workbook;
	}
	public File getFolder(String folderPath)  throws Exception {
		if (null == folderPath || folderPath.isEmpty()) 
			throw new FileNotFoundException ("Missing Folder Path");


		File folder = new File(folderPath);
		if (!folder.exists()) 
			throw new FileNotFoundException ("Folder " + folder.getPath() + " not found");
		
		return folder;
	}
	
}
