package com.nettom.ace.ucmdb.ui.common.dm.dto;

import java.time.LocalDateTime;
import java.util.Arrays;

import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

public class FileInformation {
	private String id;
	private String fileName;
	private String fullPath;
	private long fileSize;
	private boolean isDirectory;
	private String userId;
	private LocalDateTime fileDate;
	private String nodeName;
	private String possibleNodeType;
	private String category;
	private FileInformation parentFolder;
	private byte[] bytes;

	private String fullPathByFileName = null;

	public FileInformation() {
		super();
	}

	public FileInformation(String id) {
		this();
		this.id = id;
	}

	public FileInformation(String fileName, String fullPath, boolean isDirectory) {
		super();
		this.fileName = fileName;
		this.fullPath = fullPath;
		this.isDirectory = isDirectory;
	}

	public FileInformation(String fileName, String fullPath) {
		super();
		this.fileName = fileName;
		this.fullPath = fullPath;
		this.isDirectory = false;
	}

	public FileInformation(String id, String fileName, String fullPath, long fileSize, boolean isDirectory,
			String userId, LocalDateTime fileDate, String nodeName, String possibleNodeType, String category,
			FileInformation parentFolder, byte[] bytes, String fullPathByFileName) {
		super();
		this.id = id;
		this.fileName = fileName;
		this.fullPath = fullPath;
		this.fileSize = fileSize;
		this.isDirectory = isDirectory;
		this.userId = userId;
		this.fileDate = fileDate;
		this.nodeName = nodeName;
		this.possibleNodeType = possibleNodeType;
		this.category = category;
		this.parentFolder = parentFolder;
		this.bytes = bytes;
		this.fullPathByFileName = fullPathByFileName;
	}

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFullPath() {
		return fullPath;
	}

	public void setFullPath(String fullPath) {
		this.fullPath = fullPath;
	}
	@Transient
	public long getFileSize() {
		return fileSize;
	}

	public void setFileSize(long fileSize) {
		this.fileSize = fileSize;
	}

	public boolean isDirectory() {
		return isDirectory;
	}

	public void setDirectory(boolean isDirectory) {
		this.isDirectory = isDirectory;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public LocalDateTime getFileDate() {
		return fileDate;
	}

	public void setFileDate(LocalDateTime fileDate) {
		this.fileDate = fileDate;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public String getPossibleNodeType() {
		return possibleNodeType;
	}

	public void setPossibleNodeType(String possibleNodeType) {
		this.possibleNodeType = possibleNodeType;
	}

	@Transient
	public FileInformation getParentFolder() {
		return parentFolder;
	}

	@Transient
	public void setParentFolder(FileInformation parentFolder) {
		this.parentFolder = parentFolder;
		if (parentFolder != null && parentFolder.getFullPathByFileName() != null) {
			this.fullPathByFileName = parentFolder.getFullPathByFileName() + "/" + fileName;
		} else {
			this.fullPathByFileName = fileName;
		}
	}

	@Transient
	public byte[] getBytes() {
		return bytes;
	}

	@Transient
	@XmlTransient
	public void setBytes(byte[] bytes) {
		this.bytes = bytes;
	}

	@Override
	@Transient
	public boolean equals(Object obj) {

		if (obj == null)
			return false;

		else if (obj == this)
			return true;

		else if (obj instanceof FileInformation) {
			FileInformation npsObject = (FileInformation) obj;
			return npsObject.getFullPathByFileName().equals(getFullPathByFileName());
		} else
			return false;
	}

	@Override
	@Transient
	public int hashCode() {

		if (getId() == null)
			return 0;
		return getId().hashCode();
	}

	@Transient
	public String getFullPathByFileName() {
		if (fullPathByFileName == null)
			return fileName;
		return fullPathByFileName;
	}
	public void setFullPathByFileName(String fullPathByFileName) {
		this.fullPathByFileName = fullPathByFileName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		return "FileInformation [id=" + id + ", fileName=" + fileName + ", fullPath=" + fullPath + ", fileSize="
				+ fileSize + ", isDirectory=" + isDirectory + ", userId=" + userId + ", fileDate=" + fileDate
				+ ", nodeName=" + nodeName + ", possibleNodeType=" + possibleNodeType + ", category=" + category
				+ ", bytes=" + Arrays.toString(bytes) + ", fullPathByFileName=" + fullPathByFileName + "]";
	}

}
