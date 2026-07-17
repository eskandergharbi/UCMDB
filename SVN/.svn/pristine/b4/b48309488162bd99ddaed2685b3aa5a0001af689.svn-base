package com.nettom.ace.ucmdb.domain.model.autoimporter;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.autoimporter.report.ImporterReportCategory;

@XmlAccessorType(XmlAccessType.FIELD)
@Entity
@Table(name = "IMPORT_ERROR")
public class ErrorAlarm extends NepObject implements Serializable, Comparable<ErrorAlarm> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public static String NETWORK_ERROR = "Error";
	public static String NETWORK_WARN = "Warning";
	public static String TRAFFIC_ERROR = "Traffic";
	public static String INFORMATION_ADDED = "Added";
	public static String INFORMATION_MISMATCHED = "Mismatched";

	protected ImporterConnector importerConnector;

	protected Date ossExtractingDate;
	protected Date time;
	protected String manufacturer;
	protected String neType;
	protected String unsuccessful;
	protected String message;
	protected String additionalInfo;
	protected String type;
	private String elementId;
	private int occurrenceNb;
	private ModificationType modificationType;
	private String source;
	private Date extractingDate;
	private String elementName;
	private String category;
	private ImporterReportCategory importerReportCategory = ImporterReportCategory.UNKOWN;
	@Column(name = "AUTOIMPORTERREPORTID")
	private String autoImporterReportId;

	public ErrorAlarm() {

	}

	public ErrorAlarm(Category category) {
		super();
		this.category = category == null ? Category.UNKNOWN_CATEGORY.toString() : category.toString();

	}

	public ErrorAlarm(Category category, String message) {
		super();
		this.category = category == null ? Category.UNKNOWN_CATEGORY.toString() : category.toString();
		this.message = message;

	}

	public ErrorAlarm(String id, Date ossExtractingDate, Date time, String manufactorer, String neType,
			String unsuccessful, String message, String additionalInfo, Category category) {
		super();
		this.id = id;
		this.ossExtractingDate = ossExtractingDate;
		this.time = time;
		this.manufacturer = manufactorer;
		this.neType = neType;
		this.unsuccessful = unsuccessful;
		this.message = message;
		this.additionalInfo = additionalInfo;
		this.category = category == null ? Category.UNKNOWN_CATEGORY.toString() : category.toString();
	}

	public ErrorAlarm(String id, Date ossExtractingDate, Date time, String manufactorer, String neType,
			String unsuccessful, String message, String additionalInfo, String elementName) {
		super();
		this.id = id;
		this.ossExtractingDate = ossExtractingDate;
		this.time = time;
		this.manufacturer = manufactorer;
		this.neType = neType;
		this.unsuccessful = unsuccessful;
		this.message = message;
		this.additionalInfo = additionalInfo;
		this.elementName = elementName;

	}

	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}

	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}

	@Column(name = "CATEGORY")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category == null ? Category.UNKNOWN_CATEGORY.toString() : category.toString();
		;
	}

	public String getAutoImporterReportId() {
		return autoImporterReportId;
	}

	public void setAutoImporterReportId(String autoImporterReportId) {
		this.autoImporterReportId = autoImporterReportId;
	}

	@Column(name = "EXECUTION_DATE")
	// @Index(name = "index_execution_date")
	public Date getTime() {
		return time;
	}

	public void setTime(Date time) {
		this.time = time;
	}

	@Column(name = "MANUFACTURER")
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufactorer) {
		this.manufacturer = manufactorer;
	}

	@Column(name = "UNSUCCESSFUL_EVENTS")
	public String getUnsuccessful() {
		return unsuccessful;
	}

	public void setUnsuccessful(String unsuccessful) {
		this.unsuccessful = unsuccessful;
	}

	@PropertyUI(displayName = "Message", order = 4)
	@Lob
	@Column(name = "MESSAGE")
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@PropertyUI(displayName = "Additional info", order = 3)
	@Lob
	@Column(name = "ADDITIONAL_INFORMATION")
	public String getAdditionalInfo() {
		return additionalInfo;
	}

	public void setAdditionalInfo(String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}

	@Column(name = "OSS_EXTRACTING_DATE")
	public Date getOssExtractingDate() {
		return ossExtractingDate;
	}

	public void setOssExtractingDate(Date ossExtractingDate) {
		this.ossExtractingDate = ossExtractingDate;
	}

	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NE_TYPE")
	// @Index(name = "index_ne_type")
	public String getNeType() {
		return neType;
	}

	public void setNeType(String neType) {
		this.neType = neType;
	}

	@PropertyUI(displayName = "Error type", order = 2)
	@Column(name = "ERROR_TYPE")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "elementObjectId")
	public String getElementId() {
		return elementId;
	}

	public void setElementId(String elementId) {
		this.elementId = elementId;
	}

	@Column(name = "occurenceNb")
	public int getOccurrenceNb() {
		return occurrenceNb;
	}

	public void setOccurrenceNb(int occurrenceNb) {
		this.occurrenceNb = occurrenceNb;
	}

	@PropertyUI(displayName = "Modification type", order = 1)
	@Transient
	public ModificationType getModificationType() {
		return modificationType;
	}

	public void setModificationType(ModificationType modificationType) {
		this.modificationType = modificationType;
	}

	@Override
	public String toString() {
		return getMessage();
	}

	/**
	 * @return the elementName
	 */
	@PropertyUI(displayName = "Element name", order = 0)
	@Column(name = "elementName")
	public String getElementName() {
		return elementName;
	}

	/**
	 * @param elementName the elementName to set
	 */
	public void setElementName(String elementName) {
		this.elementName = elementName;
	}

	@Transient
	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	@Transient
	public Date getExtractingDate() {
		return extractingDate;
	}

	public void setExtractingDate(Date extractingDate) {
		this.extractingDate = extractingDate;
	}

	public enum ModificationType {

		UPDATED, ADDED, NO_CHANGE, UNKOWN;

		public static ModificationType getSyncStatus(String value) {

			if (ModificationType.UPDATED.toString().equalsIgnoreCase(value))
				return UPDATED;
			else if (ModificationType.ADDED.toString().equalsIgnoreCase(value))
				return ADDED;
			else if (ModificationType.NO_CHANGE.toString().equalsIgnoreCase(value))
				return NO_CHANGE;
			return UNKOWN;
		}

		public String toString() {

			switch (this) {
			case UPDATED:
				return "UPDATED";
			case ADDED:
				return "ADDED";
			case NO_CHANGE:
				return "NO_CHANGE";
			default:
				return "UNKOWN";
			}
		}
	}

	@Override
	public void computeImportableId() {
		String generatedId = "";
		if (this.neType != null)
			generatedId += neType + "_";
		if (this.source != null)
			generatedId += source + "_";
		if (this.category != null)
			generatedId += category + "_";
		if (this.elementName != null)
			generatedId += elementName + "_";
		if (this.elementId != null)
			generatedId += elementId + "_";
		if (this.message != null)
			generatedId += message + "_";
		if (this.additionalInfo != null)
			generatedId += additionalInfo + "_";
		id = generatedId;
	}

	@Override
	public int compareTo(ErrorAlarm o) {
		return getMessage().compareToIgnoreCase(o.getMessage());
	}
}
