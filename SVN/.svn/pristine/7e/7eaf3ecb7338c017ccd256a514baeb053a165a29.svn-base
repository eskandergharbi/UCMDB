package com.nettom.ace.ucmdb.domain.service.common;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.Attribute;
public class CsvHandlerIMT extends DefaultCsvHandler {
	private static final Log log = LogFactory.getLog(CsvHandlerIMT.class);

	protected StringBuffer buffer = new StringBuffer();
	protected Attribute[] attribute;
	public Boolean ignoreHeader = false;
	public Boolean overrideData = false;
	protected boolean falseColumnAffectation = false;
	private Object output;

	public CsvHandlerIMT(Attribute[] attribute) {
		this.attribute = attribute;
		falseColumnAffectation = false;
	}

	public void setIgnoreHeader(Boolean ignoreHeader) {
		this.ignoreHeader = ignoreHeader;
	}
	
	public void setOverrideData(Boolean overrideData) {
		this.overrideData = overrideData;
	}


	public void checkColumnForAttribute() {

		falseColumnAffectation = false;

		for (Attribute attrib : attribute)
		{
			boolean ok = true;
			try
			{
				int value = attrib.getCol();
				if(value == -1)
					ok = false;
			}
			catch(Exception e)
			{
				ok = false;
				log.error(e);
			}
			if(!ok)
			{
				falseColumnAffectation = true;
				buffer.append("Missing data: No column is affected for the parameter " + attrib.getName() + " ! \n");
			}

		}
	}

	public Object getOutput() {
	    return output;
    }
	public void setOutput(Object output) {
	    this.output = output;
    }
}

