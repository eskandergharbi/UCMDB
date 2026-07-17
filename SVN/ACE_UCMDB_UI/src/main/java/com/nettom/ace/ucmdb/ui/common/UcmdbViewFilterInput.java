package com.nettom.ace.ucmdb.ui.common;

import com.querydsl.core.types.Path;

public class UcmdbViewFilterInput {

	private String columnKey, columnHeader;
	private Path<?> columnPath;

	public UcmdbViewFilterInput(String columnKey, String columnHeader, Path columnPath) {
		this.columnKey = columnKey;
		this.columnHeader = columnHeader;
		this.columnPath = columnPath;
	}

	public Path<?> getColumnPath() {
		return columnPath;
	}
}
