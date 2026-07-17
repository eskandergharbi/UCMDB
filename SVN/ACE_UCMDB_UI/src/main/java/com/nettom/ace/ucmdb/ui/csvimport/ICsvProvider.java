package com.nettom.ace.ucmdb.ui.csvimport;

/**
 * Copyright (C) MobiNetS SAL
 * All Rights Reserved.
 *
 * @author ajouz
 * used with CsvWriter
 */

public interface ICsvProvider {

	public void save(CsvWriter _writer) throws Exception;
	public boolean canGenerate();
}
