package com.nettom.ace.ucmdb.ui.common.dm.dto;

import java.util.List;

public class PageDetails {
	private List<FileInformation> fileInformations;
	private int totalPages;
	private long totalElements;


	public PageDetails() {
		super();

	}
	public PageDetails(List<FileInformation> fileInformations, int totalPages, long totalElements) {
		super();
		this.fileInformations = fileInformations;
		this.totalPages = totalPages;
		this.totalElements=totalElements;
	}

	public List<FileInformation> getFileInformations() {
		return fileInformations;
	}
	public void setFileInformations(List<FileInformation> fileInformations) {
		this.fileInformations = fileInformations;
	}
	public int getTotalPages() {
		return totalPages;
	}
	public void setTotalPages(int totalPages) {
		this.totalPages = totalPages;
	}
	public long getTotalElements() {
		return totalElements;
	}
	public void setTotalElements(long totalElements) {
		this.totalElements = totalElements;
	}
}
