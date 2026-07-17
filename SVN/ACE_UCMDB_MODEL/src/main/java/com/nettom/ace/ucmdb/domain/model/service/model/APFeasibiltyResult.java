package com.nettom.ace.ucmdb.domain.model.service.model;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrail;


public class APFeasibiltyResult implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2601426732763908558L;
	
	public String apCode;
	public String fdhCode;
	public String exchangeCode;
	public String motherCode;
	
	public Double distanceToExchange;
	
	public String vendor;
	
	public boolean isActivePairAvailable;
	public String errorForActivePair;
	
	public boolean isPrimaryPairAvailable;
	public String errorForPrimaryPair;
	
	public boolean isSecondaryPairAvailable;
	public String errorForSecondaryPair;
	
	public boolean isFTPavailable;
	public boolean isATBavailable;
	
	List<LightServiceTrail> result = new ArrayList<>();
	
	public APFeasibiltyResult() {
		super();
	}

	public APFeasibiltyResult(String dpCode, String cabinetCode, String exchangeCode) {
		this.apCode = dpCode;
		this.fdhCode = cabinetCode;
		this.exchangeCode = exchangeCode;
	}

	public String getApCode() {
		return apCode;
	}

	public void setApCode(String apCode) {
		this.apCode = apCode;
	}

	public String getFdhCode() {
		return fdhCode;
	}

	public void setFdhCode(String fdhCode) {
		this.fdhCode = fdhCode;
	}

	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

	public Double getDistanceToExchange() {
		return distanceToExchange;
	}

	public void setDistanceToExchange(Double distanceToExchange) {
		this.distanceToExchange = distanceToExchange;
	}

	public boolean isActivePairAvailable() {
		return isActivePairAvailable;
	}

	public void setActivePairAvailable(boolean isActivePairAvailable) {
		this.isActivePairAvailable = isActivePairAvailable;
	}

	public String getErrorForActivePair() {
		return errorForActivePair;
	}

	public void setErrorForActivePair(String errorForActivePair) {
		this.errorForActivePair = errorForActivePair;
	}

	public boolean isPrimaryPairAvailable() {
		return isPrimaryPairAvailable;
	}

	public void setPrimaryPairAvailable(boolean isPrimaryPairAvailable) {
		this.isPrimaryPairAvailable = isPrimaryPairAvailable;
	}

	public String getErrorForPrimaryPair() {
		return errorForPrimaryPair;
	}

	public void setErrorForPrimaryPair(String errorForPrimaryPair) {
		this.errorForPrimaryPair = errorForPrimaryPair;
	}

	public boolean isSecondaryPairAvailable() {
		return isSecondaryPairAvailable;
	}

	public void setSecondaryPairAvailable(boolean isSecondaryPairAvailable) {
		this.isSecondaryPairAvailable = isSecondaryPairAvailable;
	}

	public String getErrorForSecondaryPair() {
		return errorForSecondaryPair;
	}

	public void setErrorForSecondaryPair(String errorForSecondaryPair) {
		this.errorForSecondaryPair = errorForSecondaryPair;
	}

	public boolean isFTPavailable() {
		return isFTPavailable;
	}

	public void setFTPavailable(boolean isFTPavailable) {
		this.isFTPavailable = isFTPavailable;
	}

	public boolean isATBavailable() {
		return isATBavailable;
	}

	public void setATBavailable(boolean isATBavailable) {
		this.isATBavailable = isATBavailable;
	}

	public List<LightServiceTrail> getResult() {
		return result;
	}

	public void setResult(List<LightServiceTrail> result) {
		this.result = result;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	
	public String getMotherCode() {
		return motherCode;
	}
	
	public void setMotherCode(String motherCode) {
		this.motherCode = motherCode;
	}

}
