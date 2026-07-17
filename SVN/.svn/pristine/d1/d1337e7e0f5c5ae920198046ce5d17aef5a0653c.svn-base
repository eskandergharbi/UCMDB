package com.nettom.ace.ucmdb.domain.model.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "TRXARFCN")
public class TrxArfcn extends Followed{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2713405697661806569L;
	
	private String trx;
	private Integer arfcn;
	
	
	/** Default Constructor */
	public TrxArfcn(){
		
	}
	
	// Property accessories
	@Id
	@Column(name = "trxArfcnId", nullable = false)
	public String getId() {
		return this.id;
	}	

	
	@Column(name = "TrxID", nullable = false)
	@XmlIDREF
	public String getTrx() {
		return trx;
	}

	public void setTrx(String trx) {
		this.trx = trx;
	}

	@Column(name = "ARFCN")
	public Integer getArfcn() {
		return arfcn;
	}

	public void setArfcn(Integer arfcn) {
		this.arfcn = arfcn;
	}
	
	public String toString() {
		return arfcn.toString();
	}

}
