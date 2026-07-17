package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;

@Entity
public class IsisInterfaceConfiguration extends IpInterfaceProtocol {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private Integer processId;
	private String circuitType;
	private PossibleIsisLevel isisLevel;
	private String authenticationMode;
	private Integer cost;
	private String timerHello;
	private String timerHoldingMultiplier;
	private String timerLdpCost;
	private String isisComment;

	public IsisInterfaceConfiguration() {
		super();
	}

	public IsisInterfaceConfiguration(String generateId) {
		super(generateId);
	}

	@Column(name = "ProcessId")
	public Integer getProcessId() {
		return processId;
	}

	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	@Column(name = "IsisLevel")
	public PossibleIsisLevel getIsisLevel() {
		return isisLevel;
	}

	public void setIsisLevel(PossibleIsisLevel isisLevel) {
		this.isisLevel = isisLevel;
	}

	@Column(name = "CircuitType")
	public String getCircuitType() {
		return circuitType;
	}

	public void setCircuitType(String circuitType) {
		this.circuitType = circuitType;
	}

	@Column(name = "AuthenticationMode")
	public String getAuthenticationMode() {
		return authenticationMode;
	}

	public void setAuthenticationMode(String authenticationMode) {
		this.authenticationMode = authenticationMode;
	}

	@Column(name = "Cost")
	public Integer getCost() {
		return cost;
	}

	public void setCost(Integer cost) {
		this.cost = cost;
	}

	@Column(name = "TimerHello")
	public String getTimerHello() {
		return timerHello;
	}

	public void setTimerHello(String timerHello) {
		this.timerHello = timerHello;
	}

	@Column(name = "TimerHoldingMultiplier")
	public String getTimerHoldingMultiplier() {
		return timerHoldingMultiplier;
	}

	public void setTimerHoldingMultiplier(String timerHoldingMultiplier) {
		this.timerHoldingMultiplier = timerHoldingMultiplier;
	}

	@Column(name = "TimerLdpCost")
	public String getTimerLdpCost() {
		return timerLdpCost;
	}

	public void setTimerLdpCost(String timerLdpCost) {
		this.timerLdpCost = timerLdpCost;
	}

	@Column(name = "IsisComment")
	public String getIsisComment() {
		return isisComment;
	}

	public void setIsisComment(String comment) {
		this.isisComment = comment;
	}

}
