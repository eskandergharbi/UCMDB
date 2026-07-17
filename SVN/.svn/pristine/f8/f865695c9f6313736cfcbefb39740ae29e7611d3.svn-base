package com.nettom.ace.ucmdb.domain.model.autoimporter;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "IMPORTER_KQI")
public class AutoImportCountKQI extends NepObject implements Serializable {

	private static final long serialVersionUID = 1L;

	private String kqi;
	private String vendor;
	private String domain;
	private String category;
	private String neType;
	private Integer dumpsCount;
	private Integer xmlCount;
	private Integer nepCount;
	private String autoImporterReportId;

	public AutoImportCountKQI() {
	}

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "KQI")
	public String getKqi() {
		return kqi;
	}

	public void setKqi(String kqi) {
		this.kqi = kqi;
	}

	@Column(name = "VENDOR")
	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	@Column(name = "DOMAIN")
	public String getDomain() {
		return domain;
	}

	public void setDomain(String domain) {
		this.domain = domain;
	}

	@Column(name = "CATEGORY")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Column(name = "NE_TYPE")
	public String getNeType() {
		return neType;
	}

	public void setNeType(String neType) {
		this.neType = neType;
	}

	@Column(name = "DUMPS_COUNT")
	public Integer getDumpsCount() {
		return dumpsCount;
	}

	public void setDumpsCount(Integer dumpsCount) {
		this.dumpsCount = dumpsCount;
	}

	@Column(name = "XML_COUNT")
	public Integer getXmlCount() {
		return xmlCount;
	}

	public void setXmlCount(Integer xmlCount) {
		this.xmlCount = xmlCount;
	}

	@Column(name = "NEP_COUNT")
	public Integer getNepCount() {
		return nepCount;
	}

	public void setNepCount(Integer nepCount) {
		this.nepCount = nepCount;
	}

	@Column(name = "AUTOIMPORTERREPORTID")
	public String getAutoImporterReportId() {
		return autoImporterReportId;
	}

	public void setAutoImporterReportId(String autoImporterReportId) {
		this.autoImporterReportId = autoImporterReportId;
	}

	@Transient
	public String getKQIIdentifier() {
		return buildKQIIdentifier(kqi, vendor, domain, category, neType);
	}

	public static String buildKQIIdentifier(String kqi, String vendor, String domain, String category, String neType) {
		return kqi + "_" + vendor + "_" + domain + "_" + category + "_" + neType;
	}

	@Override
	public void computeImportableId() {
		StringBuilder generatedId = new StringBuilder();
		if (neType != null)
			generatedId.append(neType).append("_");
		if (vendor != null)
			generatedId.append(vendor).append("_");
		if (domain != null)
			generatedId.append(domain).append("_");
		if (category != null)
			generatedId.append(category).append("_");
		if (kqi != null)
			generatedId.append(kqi).append("_");
		id = generatedId.toString();
	}

	@Override
	public String toString() {
		return getKQIIdentifier();
	}
}
