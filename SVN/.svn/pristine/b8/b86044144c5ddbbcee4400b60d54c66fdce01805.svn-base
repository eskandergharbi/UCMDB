package com.nettom.ace.ucmdb.domain.model.customer.data.element;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;

@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "NepElement")
public class Element implements Serializable, Cloneable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8030303890313504630L;
	private String elementName;
	private String name;
	private String id;
	private ImporterConnector importerConnector;	

	private String status;
	private NetStatus netStatus;
	private String internalOssId;
	private String dumpFile;
	private String supplier;
	private String dumpsScript;
	public NetStatus getNetStatus() {
    	return netStatus;
    }

	public void setNetStatus(NetStatus netStatus) {
    	this.netStatus = netStatus;
    }

	public String getStatus() {
    	return status;
    }

	public void setStatus(String status) {
    	this.status = status;
    }

	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}
	
	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}


	@SuppressWarnings("rawtypes")
	private LinkedHashMap attributes = new LinkedHashMap();

	public Element(String _name) {
		elementName = _name;
	}

	public Element() {
	}

	/**
	 * 
	 * @return
	 */
	public String getName() {
		return name;
	}

	/**
	 * 
	 * @return
	 */
	public String getId() {
		return id;
	}

	/**
	 * 
	 * @return
	 */
	public String getElementName() {
		return elementName;
	}

	/**
	 * 
	 * @return
	 */
	public void setElementName(String ne) {
		elementName = ne;
	}

	/**
	 * 
	 * @param _Id
	 */
	public void setId(String _Id) {
		id = _Id;
	}

	/**
	 * 
	 * @param _name
	 */
	public void setName(String _name) {
		name = _name;
	}

	@SuppressWarnings("rawtypes")
	public LinkedHashMap getAttributes() {
		return attributes;
	}

	/**
	 * 
	 * @param listAttribute
	 */
	@SuppressWarnings("rawtypes")
	public void setAttributes(LinkedHashMap listAttribute) {
		attributes = (LinkedHashMap) listAttribute.clone();
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList getValues() {
		ArrayList v = new ArrayList<String>();
		LinkedHashMap Att = getAttributes();
		Collection names = Att.values();
		Iterator it = names.iterator();
		for (int i = 0; i < Att.size(); i++) {
			v.add(it.next());
		}
		return v;
	}

	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Element other = (Element) obj;

		if (id == null) {
			if (other.id != null)
				return false;
		} else if (elementName != null && other.elementName != null) {
			if (other.getElementName().equals("gsm-cell--pcu-card")
					|| other.getElementName().equals("bsc--gsm-sgsn")
					|| other.getElementName().equals("bts--bsc")
					|| other.getElementName().equals("bsc--gsm-msc")
					&& !other.elementName.equals("trx")) {
				String n1 = id.split("_")[0];
				String n2 = other.id.split("_")[0];
				return (!n1.equals(n2));
			}
			return id.equals(other.id);
		}

		return id.equals(other.id);
	}

	public String getInternalOssId() {
		return internalOssId;
	}

	public void setInternalOssId(String internalOssId) {
		this.internalOssId = internalOssId;
	}
	
	public void setDumpFile(String dumpFile) {
		this.dumpFile = dumpFile;
	}
	
	public String getDumpFile() {
		return dumpFile;
	}
	
	public String getSupplier() {
		return supplier;
	}
	
	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}
	
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}

	public <T extends Element> T cloneFrom(Class<T> clazz){
		try{
			Object o = this.clone();
			return clazz.cast(o);
		}
		catch(Exception e){
			throw new RuntimeException(e);
		}
	}
}
