package com.nettom.ace.ucmdb.domain.dto;


import java.io.Serializable;

public class FnAutoLoadingModel implements Serializable{
	

	private static final long serialVersionUID = -2786348445294215422L;
	private String operation;
	private String importDate;
	private String folder;
	private String files;
	private String message;
	private int nbOfElements;
	
    public FnAutoLoadingModel() {
	}

	public FnAutoLoadingModel(String operation, String importDate, String files, String message) {
		super();
		this.operation = operation;
		this.importDate = importDate;
		this.files = files;
		this.message = message;
	}

	public String getOperation() {
		return operation;
	}

	public void setOperation(String operation) {
		this.operation = operation;
	}

	public String getImportDate() {
		return importDate;
	}

	public void setImportDate(String importDate) {
		this.importDate = importDate;
	}

	public String getFiles() {
		return files;
	}

	public void setFiles(String files) {
		this.files = files;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getFolder() {
		return folder;
	}

	public void setFolder(String folder) {
		this.folder = folder;
	}

	public int getNbOfElements() {
		return nbOfElements;
	}

	public void setNbOfElements(int nbOfElements) {
		this.nbOfElements = nbOfElements;
	}
    
	
}

