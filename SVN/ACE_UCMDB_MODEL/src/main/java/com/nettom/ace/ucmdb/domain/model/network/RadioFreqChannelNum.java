package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand.BandTechnology;

@Entity
@Table(name = "RADIOFREQCHANNELNUM")
public class RadioFreqChannelNum extends NepObject implements Comparable<RadioFreqChannelNum> {

	private static final long serialVersionUID = 1L;

	private String eutraoperatingband;
	private String duplexmode;
	private Long minDownlinkEarfcn;
	private Long maxDownlinkEarfcn;

	private Float minDownlink;// Lower Down Link
	private Float maxDownLink;// Upper Down Link

	private Float minUpLink;// Lower UpLink
	private Float maxUpLink;// Upper UpLink

	private BandTechnology bandTechnology;// Band Type 2G,3G or 4G

	private Long minUplinkEarfcn;
	private Long maxUplinkEarfcn;
	private Long frequencyBand;
	private String name;
	private RadioBandGroup group;

	// Constructors
	/** default constructor */
	public RadioFreqChannelNum() {
	}

	public RadioFreqChannelNum(String id) {
		this.id = id;
	}

	@Id
	@Column(name = "EARFCNDATAID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "EUTRAOPERATINGBAND")
	public String getEutraOperatingBand() {
		return eutraoperatingband;
	}

	public void setEutraOperatingBand(String eutraoperatingband) {
		this.eutraoperatingband = eutraoperatingband;
	}

	@Column(name = "DUPLEXMODE")
	public String getDuplexMode() {
		return duplexmode;
	}

	public void setDuplexMode(String duplexmode) {
		this.duplexmode = duplexmode;
	}

	@Column(name = "MINDOWNLINKEARFCN")
	public Long getMinDownlinkEarfcn() {
		return minDownlinkEarfcn;
	}

	public void setMinDownlinkEarfcn(Long minDownlinkEarfcn) {
		this.minDownlinkEarfcn = minDownlinkEarfcn;
	}

	@Column(name = "MAXDOWNLINKEARFCN")
	public Long getMaxDownlinkEarfcn() {
		return maxDownlinkEarfcn;
	}

	public void setMaxDownlinkEarfcn(Long maxDownlinkEarfcn) {
		this.maxDownlinkEarfcn = maxDownlinkEarfcn;
	}

	@Column(name = "MINUPLINKEARFCN")
	public Long getMinUplinkEarfcn() {
		return minUplinkEarfcn;
	}

	public void setMinUplinkEarfcn(Long minUplinkEarfcn) {
		this.minUplinkEarfcn = minUplinkEarfcn;
	}

	@Column(name = "MAXUPLINKEARFCN")
	public Long getMaxUplinkEarfcn() {
		return maxUplinkEarfcn;
	}

	public void setMaxUplinkEarfcn(Long maxUplinkEarfcn) {
		this.maxUplinkEarfcn = maxUplinkEarfcn;
	}

	@Column(name = "FREQUENCYBAND")
	public Long getFrequencyBand() {
		return frequencyBand;
	}

	public void setFrequencyBand(Long frequencyBand) {
		this.frequencyBand = frequencyBand;
	}

	@Column(name = "FREQUENCYBANDNAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "minDownlink")
	public Float getMinDownlink() {
		return minDownlink;
	}

	public void setMinDownlink(Float minDownlink) {
		this.minDownlink = minDownlink;
	}

	@Column(name = "maxDownLink")
	public Float getMaxDownLink() {
		return maxDownLink;
	}

	public void setMaxDownLink(Float maxDownLink) {
		this.maxDownLink = maxDownLink;
	}

	@Column(name = "minUpLink")
	public Float getMinUpLink() {
		return minUpLink;
	}

	public void setMinUpLink(Float minUpLink) {
		this.minUpLink = minUpLink;
	}

	@Column(name = "maxUpLink")
	public Float getMaxUpLink() {
		return maxUpLink;
	}

	public void setMaxUpLink(Float maxUpLink) {
		this.maxUpLink = maxUpLink;
	}

	@Column(name = "BANDTECHNOLOGY")
	@Enumerated(EnumType.STRING)
	public BandTechnology getBandTechnology() {
		return bandTechnology;
	}

	public void setBandTechnology(BandTechnology bandTechnology) {
		this.bandTechnology = bandTechnology;
	}

	@Override
	public String toString() {
		return name;
	}

	@Column(name = "BANDGROUP")
	@Enumerated(EnumType.STRING)
	public RadioBandGroup getGroup() {
		return group;
	}

	public void setGroup(RadioBandGroup group) {
		this.group = group;
	}

	public enum RadioBandGroup {
		GROUP_1, GROUP_2, GROUP_3;
	}

	@Override
	public int compareTo(RadioFreqChannelNum o) {
		if (o == null)
			return 1;

		if (this == o)
			return 0;

		if (this.getId() == null)
			return -1;

		if (o.getId() == null)
			return 1;

		return this.getId().compareTo(o.getId());
	}
}