package com.nettom.ace.ucmdb.domain.model.network.fourg;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;


@Entity
@Table(name = "ENODEBBANDWIDTH")
public class ENodeBBandwidth extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5793884179217309554L;
	
	// Fields
		protected String enodeB;
		protected String bandwidth;
		protected ImporterConnector importerConnector;
		
		/** Default Constructor */
		public ENodeBBandwidth() {
			super();
		}
		
		// Property accessories
		@Id
		@Column(name = "ENODEBBANDWIDTHID", nullable = false)
		public String getId() {
			return this.id;
		}
	
		@Column(name = "ENODEBID", nullable = false)
		@XmlIDREF
		public String getEnodeB() {
			return this.enodeB;
		}
		
		public void setEnodeB(String enodeB) {
			this.enodeB = enodeB;
		}

		@Column(name = "BANDWIDTHID", nullable = false)
		@XmlIDREF
		public String getRadioChannelBandwidth() {
			return bandwidth;
		}

		public void setRadioChannelBandwidth(String bandwidth) {
			this.bandwidth = bandwidth;
		}

		@Override
		public String toString() {
			return enodeB.toString() + bandwidth.toString();
		}

		@Transient
		public ImporterConnector getImporterConnector() {
			return importerConnector;
		}
		
		public void setImporterConnector(ImporterConnector importerConnector) {
			this.importerConnector = importerConnector;
		}

}
