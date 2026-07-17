package com.nettom.ace.ucmdb.domain.service.common;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;


public abstract class ClientCsvHandler extends CsvHandlerIMT {

	protected StringBuffer allocatedMessage = new StringBuffer();
	protected List<List<String>> lineList = new ArrayList<List<String>>();
	protected String[] valueTab = null;
	protected String type;
	protected File file;
	protected String seperator;
	protected boolean parseEmpty;
	protected boolean showResult = true;
	protected byte[] bytes;
	protected String versionId;
	protected Map<String, byte[]> documentsMap;
	protected String documentDirectory;
	protected Set<String> fileNames;
	protected ElementType elementType;
	private float maxSize = 10;
	private Map<String /* attribute name */, String /* extensions */> attributesMap;

	public ClientCsvHandler(Attribute[] attribute) {

		super(attribute);
		this.buffer = new StringBuffer();
		this.lineList = new ArrayList<List<String>>();
		this.falseColumnAffectation = false;

		try {
			maxSize = Float.valueOf(System.getProperty("nep.max.fileSize"));
			if (maxSize == 0)
				maxSize = 10;
		} catch (Exception e) {
			maxSize = 10;
		}

	}

	public void line(String[] _cols, int _lineNumber) {

		valueTab = new String[attribute.length];

		for (int i = 0; i < attribute.length; i++) {
			Attribute attrib = attribute[i];
			try {
				valueTab[i] = _cols[attrib.getCol()];

			} catch (Exception e) {
				buffer.append(UcmdbI18nManager
						.getText("ucmdb.clientCsvHandler.missingData")
						+ _lineNumber
						+ UcmdbI18nManager
								.getText("ucmdb.clientCsvHandler.noColumnAffected")
						+ attrib.getName() + " ! \n");
				valueTab = null;
			}

		}
	}


	public abstract UcmdbErrorImport executeImport(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException; //add params

	protected boolean test(String id, String name, StringBuffer message) {
		for (int i = 0; i < lineList.size(); i++) {
			List<String> list = lineList.get(i);
			if (list != null)
				if (list.get(0) != null && list.get(1) != null)
					if (list.get(0).compareTo(id) == 0
							|| list.get(1).compareTo(name) == 0) {
						message.append("the object : ("
								+ id
								+ ", "
								+ name
								+ UcmdbI18nManager
										.getText("ucmdb.clientCsvHandler.alreadyExists"));
						return false;
					}
		}
		return true;
	}


	public File getFile() {
		return file;
	}

	public void setFile(File file) {
		this.file = file;
	}

	public String getSeperator() {
		return seperator;
	}

	public void setSeperator(String seperator) {
		this.seperator = seperator;
	}

	public boolean isParseEmpty() {
		return parseEmpty;
	}

	public void setParseEmpty(boolean parseEmpty) {
		this.parseEmpty = parseEmpty;
	}


	public String getDocumentDirectory() {
		return documentDirectory;
	}

	public void setDocumentDirectory(String documentDirectory) {
		this.documentDirectory = documentDirectory;
	}


	public void setFileNames(Set<String> fileNames) {
		this.fileNames = fileNames;
	}

	public ElementType getElementType() {
		return elementType;
	}

	public void setElementType(ElementType elementType) {
		this.elementType = elementType;
	}

	public Map<String, String> getAttributesMap() {
		return attributesMap;
	}

	public void setAttributesMap(Map<String, String> attributesMap) {
		this.attributesMap = attributesMap;
	}

}
