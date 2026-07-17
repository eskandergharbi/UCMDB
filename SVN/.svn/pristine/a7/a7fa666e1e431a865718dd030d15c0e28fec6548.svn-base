package com.nettom.ace.ucmdb.domain.service.common.parser1x3x;

import java.util.LinkedList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;
import com.nettom.ace.ucmdb.domain.service.common.ServerCsvHandler;

public abstract class ServerCsv1x3xParser extends ServerCsvHandler {
	
	private static final Log log = LogFactory.getLog(ServerCsv1x3xParser.class);
	protected List<String[]> srcCsvLines = new LinkedList<String[]>();
	private boolean enable1x3xParser = false;
	
	protected Manufacturer genericManufacturure = null;
	protected boolean isGenericTemplateUsed = false;
	protected ServerCsvHandler csvHandler;
	public ServerCsv1x3xParser(Attribute[] attributes, String versionId, 
	         boolean enable1x3xParser, boolean isTrlink) {
		super(attributes, versionId );
		
		this.enable1x3xParser = enable1x3xParser;
		
	}
	
	/** initialize the correspondent handler */
	protected abstract void initHandler();
	
	/** process the intial csv lines and return new processed lines */
	protected abstract List<String[]> processCsvLines(List<String[]> srcCsvLines);
	
	/** clean up the not used changes */
	protected abstract void cleanUp();
	
	/** Set the attributes of the CSV Handler */
	protected abstract void setAttributes();
	
	@Override
	public void startDocument() {
		super.startDocument();
		initHandler();
		csvHandler.setIgnoreHeader(false);
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
			srcCsvLines.add(valueTab);
	}
	
	@Override
	public void endDocument() {
		
		try
		{
			csvHandler.startDocument();
			
			List<String[]> processedLines = null;
			
			if(enable1x3xParser)
				processedLines = processCsvLines(srcCsvLines);
			else
				processedLines = srcCsvLines;
			
			setAttributes();
			
			int lineNumber = 0;
			for (String[] line : processedLines)
			{
				lineNumber++;
				csvHandler.line(line, lineNumber);
			}
			
			csvHandler.endDocument();
		}
		finally
		{
			try
			{
				cleanUp();
			}
			catch(Exception e)
			{
				log.error("Could not revert some changes made during failed import.", e);
			}
		}
	}

	
}
