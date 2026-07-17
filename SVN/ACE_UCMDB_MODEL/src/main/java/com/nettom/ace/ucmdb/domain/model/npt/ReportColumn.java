package com.nettom.ace.ucmdb.domain.model.npt;

import java.io.Serializable;
import java.util.HashMap;

@SuppressWarnings("rawtypes")
public class ReportColumn implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private Object column = null;
	private Class columnType = null;
	private int index;
	
	private String key;
	private String defaultFormat;
	
	public ReportColumn(Object column) {
		super();
		this.column = column;
	}
	
	public ReportColumn(Object column, Class columnType) {
		super();
		this.column = column;
		this.columnType = columnType;
	}
	
	public ReportColumn(String key, String name) {
		this.key = key;
		this.column = name;
	}
	
	public ReportColumn(String key, String name, Class columnType) {
		this.key = key;
		this.column = name;
		this.columnType = columnType;
	}
	
	public static HashMap<String, ReportColumn> doIndexColumnsByKey(ReportColumn[] reportColumns) {
		int k = 0;
		HashMap<String, ReportColumn> columnHash = new HashMap<String, ReportColumn>();
		for(ReportColumn column : reportColumns) {
			column.setColumnIndex(k++);
			columnHash.put(column.getKey(), column);
		}
		return columnHash;
	}
	
	public String getKey() {
		if(key != null)
			return key;
		return column.toString();
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getDefaultFormat() {
		return defaultFormat;
	}

	public void setDefaultFormat(String defaultFormat) {
		this.defaultFormat = defaultFormat;
	}

	public int getIndex() {
		return index;
	}

	public void setColumnIndex(int index) {
		this.index = index;
	}

	public Object getColumn() {
		return column;
	}
	
	public void setColumn(Object column) {
		this.column = column;
	}
	
	public Class getColumnType() {
		return columnType;
	}
	
	public void setColumnType(Class columnType) {
		this.columnType = columnType;
	}
	
	@Override
	public String toString() {
		
		if(column != null)
			return column.toString();
		
		return super.toString();
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj!=null && obj instanceof ReportColumn){
			ReportColumn target =(ReportColumn) obj;
			if(key!=null)
				return key.equals(target.getKey());
			if(column!=null)
				return column.equals(target.getColumn());
		}
		return super.equals(obj);
	}
	
}