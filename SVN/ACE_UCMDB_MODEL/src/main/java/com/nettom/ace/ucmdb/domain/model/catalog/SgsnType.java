package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_SGSN_TYPE_VW")
public class SgsnType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3785925406847087L;
	// Dimensioning
		private Double maxThroughput;
		private Double maxNbOfBscs;
		private Double maxNbOfRncs;
		private Double maxAttachedSubscribers;// Maximum number of attached subscribers
		private Double maxPagCapacity;// Maximum paging capacity

		// Dimensioning 2G
		private Double maxNb2gCells;
		private Double maxNbTrxs;
		private Double maxNb2gPsSubscribers;
		private Double maxNb2gThroughput;
		private Double maxNbBcchSdcch;
		private Double maxNbAssignedPdch;
		//private Double maxNbCells4each2GRA;
		//private Double maxNbTrx4eachRA;
		//private Double maxNbPsSubscribers4each2GRA;
		//private Double maxTrputKbps4each2GRA;
		//private Double maxNbBcchSdcch4eachRA;
		//private Double maxNbAssignedPdch4eachRA;

//		 Dimensioning 3G
		private Double maxNb3gCells;
		private Double maxNb3gPsSubscribers;
		private Double maxNb3gThroughput;
		//private Double maxNbCells4each3GRA;
		//private Double maxNbPsSubscribers4each3GRA;
		//private Double maxTrputKbps4each3GRA;
		
		@Id
		@Column(name = "TYPE_ID")
		@Override
		public String getId() {
			return super.getId();
		}
		
		@Column(name = "MAXATTACHEDSUBSCRIBERS")
		public Double getMaxAttachedSubscribers() {
			return maxAttachedSubscribers;
		}
		
		@Column(name = "MAXPAGCAPACITY")
		public Double getMaxPagCapacity() {
			return maxPagCapacity;
		}
		public void setMaxPagCapacity(Double maxPagCapacity) {
			this.maxPagCapacity = maxPagCapacity;
		}
		
		@Column(name = "MAXTHROUGHPUT")
		public Double getMaxThroughput() {
			return maxThroughput;
		}
		public void setMaxThroughput(Double maxThroughput) {
			this.maxThroughput = maxThroughput;
		}

		@Column(name = "MAXNBOFBSCS")
		public Double getMaxNbOfBscs() {
			return maxNbOfBscs;
		}
		public void setMaxNbOfBscs(Double maxNbOfBscs) {
			this.maxNbOfBscs = maxNbOfBscs;
		}
		
		@Column(name = "MAXNBOFRNCS")
		public Double getMaxNbOfRncs() {
			return maxNbOfRncs;
		}

		public void setMaxNbOfRncs(Double maxNbOfRncs) {
			this.maxNbOfRncs = maxNbOfRncs;
		}
		
		public void setMaxAttachedSubscribers(Double maxAttachedSubscribers) {
			this.maxAttachedSubscribers = maxAttachedSubscribers;
		}

		@Column(name = "MAXNB2GCELLS")
		public Double getMaxNb2gCells() {
			return maxNb2gCells;
		}

		public void setMaxNb2gCells(Double maxNb2gCells) {
			this.maxNb2gCells = maxNb2gCells;
		}

		@Column(name = "MAXNBTRXS")
		public Double getMaxNbTrxs() {
			return maxNbTrxs;
		}

		public void setMaxNbTrxs(Double maxNbTrxs) {
			this.maxNbTrxs = maxNbTrxs;
		}

		@Column(name = "MAXNB2GPSSUBSCRIBERS")
		public Double getMaxNb2gPsSubscribers() {
			return maxNb2gPsSubscribers;
		}

		public void setMaxNb2gPsSubscribers(Double maxNb2gPsSubscribers) {
			this.maxNb2gPsSubscribers = maxNb2gPsSubscribers;
		}

		@Column(name = "MAXNB2GTHROUGHPUT")
		public Double getMaxNb2gThroughput() {
			return maxNb2gThroughput;
		}

		public void setMaxNb2gThroughput(Double maxNb2gThroughput) {
			this.maxNb2gThroughput = maxNb2gThroughput;
		}

		@Column(name = "MAXNBBCCHSDCCH")
		public Double getMaxNbBcchSdcch() {
			return maxNbBcchSdcch;
		}

		public void setMaxNbBcchSdcch(Double maxNbBcchSdcch) {
			this.maxNbBcchSdcch = maxNbBcchSdcch;
		}

		@Column(name = "MAXNBASSIGNEDPDCH")
		public Double getMaxNbAssignedPdch() {
			return maxNbAssignedPdch;
		}

		public void setMaxNbAssignedPdch(Double maxNbAssignedPdch) {
			this.maxNbAssignedPdch = maxNbAssignedPdch;
		}

		/*
		 * @Column(name = "MAXNBCELLS4EACH2GRA") public Double getMaxNbCells4each2GRA()
		 * { return maxNbCells4each2GRA; }
		 * 
		 * public void setMaxNbCells4each2GRA(Double maxNbCells4each2GRA) {
		 * this.maxNbCells4each2GRA = maxNbCells4each2GRA; }
		 * 
		 * @Column(name = "MAXNBTRX4EACHRA") public Double getMaxNbTrx4eachRA() { return
		 * maxNbTrx4eachRA; }
		 * 
		 * public void setMaxNbTrx4eachRA(Double maxNbTrx4eachRA) { this.maxNbTrx4eachRA
		 * = maxNbTrx4eachRA; }
		 * 
		 * @Column(name = "MAXNBPSSUBSCRIBERS4EACH2GRA") public Double
		 * getMaxNbPsSubscribers4each2GRA() { return maxNbPsSubscribers4each2GRA; }
		 * 
		 * public void setMaxNbPsSubscribers4each2GRA(Double
		 * maxNbPsSubscribers4each2GRA) { this.maxNbPsSubscribers4each2GRA =
		 * maxNbPsSubscribers4each2GRA; }
		 * 
		 * @Column(name = "MAXTRPUTKBPS4EACH2GRA") public Double
		 * getMaxTrputKbps4each2GRA() { return maxTrputKbps4each2GRA; }
		 * 
		 * public void setMaxTrputKbps4each2GRA(Double maxTrputKbps4each2GRA) {
		 * this.maxTrputKbps4each2GRA = maxTrputKbps4each2GRA; }
		 * 
		 * @Column(name = "MAXNBBCCHSDCCH4EACHRA") public Double
		 * getMaxNbBcchSdcch4eachRA() { return maxNbBcchSdcch4eachRA; }
		 * 
		 * public void setMaxNbBcchSdcch4eachRA(Double maxNbBcchSdcch4eachRA) {
		 * this.maxNbBcchSdcch4eachRA = maxNbBcchSdcch4eachRA; }
		 * 
		 * @Column(name = "MAXNBASSIGNEDPDCH4EACHRA") public Double
		 * getMaxNbAssignedPdch4eachRA() { return maxNbAssignedPdch4eachRA; }
		 * 
		 * public void setMaxNbAssignedPdch4eachRA(Double maxNbAssignedPdch4eachRA) {
		 * this.maxNbAssignedPdch4eachRA = maxNbAssignedPdch4eachRA; }
		 */

		@Column(name = "MAXNB3GCELLS")
		public Double getMaxNb3gCells() {
			return maxNb3gCells;
		}

		public void setMaxNb3gCells(Double maxNb3gCells) {
			this.maxNb3gCells = maxNb3gCells;
		}

		@Column(name = "MAXNB3GPSSUBSCRIBERS")
		public Double getMaxNb3gPsSubscribers() {
			return maxNb3gPsSubscribers;
		}

		public void setMaxNb3gPsSubscribers(Double maxNb3gPsSubscribers) {
			this.maxNb3gPsSubscribers = maxNb3gPsSubscribers;
		}

		@Column(name = "MAXNB3GTHROUGHPUT")
		public Double getMaxNb3gThroughput() {
			return maxNb3gThroughput;
		}

		public void setMaxNb3gThroughput(Double maxNb3gThroughput) {
			this.maxNb3gThroughput = maxNb3gThroughput;
		}

		/*
		 * @Column(name = "MAXNBCELLS4EACH3GRA") public Double getMaxNbCells4each3GRA()
		 * { return maxNbCells4each3GRA; }
		 * 
		 * public void setMaxNbCells4each3GRA(Double maxNbCells4each3GRA) {
		 * this.maxNbCells4each3GRA = maxNbCells4each3GRA; }
		 * 
		 * @Column(name = "MAXNBPSSUBSCRIBERS4EACH3GRA") public Double
		 * getMaxNbPsSubscribers4each3GRA() { return maxNbPsSubscribers4each3GRA; }
		 * 
		 * public void setMaxNbPsSubscribers4each3GRA(Double
		 * maxNbPsSubscribers4each3GRA) { this.maxNbPsSubscribers4each3GRA =
		 * maxNbPsSubscribers4each3GRA; }
		 */

		/*
		 * @Column(name = "MAXTRPUTKBPS4EACH3GRA") public Double
		 * getMaxTrputKbps4each3GRA() { return maxTrputKbps4each3GRA; }
		 * 
		 * public void setMaxTrputKbps4each3GRA(Double maxTrputKbps4each3GRA) {
		 * this.maxTrputKbps4each3GRA = maxTrputKbps4each3GRA; }
		 */
}
