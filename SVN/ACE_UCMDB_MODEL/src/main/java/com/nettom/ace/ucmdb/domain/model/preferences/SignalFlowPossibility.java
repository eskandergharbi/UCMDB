package com.nettom.ace.ucmdb.domain.model.preferences;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SignalFlowDirection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.BoardFamily;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType;


@Entity
@Table(name = "SIGNALFLOWPOSSIBILITY")
public class SignalFlowPossibility extends NepObject implements Comparable<SignalFlowPossibility> {
	
	/**
	 * Copyright (C) MobiNetS SAL All Rights Reserved.
	 * 
	 * @author hhelweh
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * First Board Role
	 */
	
	private BoardFamily boardFamily1;
	
	/**
	 * First Port Type
	 */
	
	private PortType portType1;
	
	/**
	 * Second Board Role
	 */
	
	private BoardFamily boardFamily2;
	
	/**
	 * Second Port Type
	 */
	
	private PortType portType2;
	
	/**
	 * Direction
	 */
	
	private SignalFlowDirection direction;
	
	/**
	 * The Related Signal Flow Board in case of unique Direction
	 */
	
	private String nextSignalFlowPossibilityId;
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "porttype1")
	public PortType getPortType1() {
		return portType1;
	}
	
	public void setPortType1(PortType portType1) {
		this.portType1 = portType1;
	}
	
	@Column(name = "porttype2")
	public PortType getPortType2() {
		return portType2;
	}
	
	public void setPortType2(PortType portType2) {
		this.portType2 = portType2;
	}
	
	@Column(name = "direction")
	public SignalFlowDirection getDirection() {
		return direction;
	}
	
	public void setDirection(SignalFlowDirection direction) {
		this.direction = direction;
	}
	

	@Column(name = "nextsignalflowpossibilityid")
	public String getNextSignalFlowPossibility() {
		return nextSignalFlowPossibilityId;
	}
	
	public void setNextSignalFlowPossibility(String nextSignalFlowPossibilityId) {
		this.nextSignalFlowPossibilityId = nextSignalFlowPossibilityId;
	}
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "boardfamily1")
	@XmlIDREF
	public BoardFamily getBoardFamily1() {
		return boardFamily1;
	}
	
	public void setBoardFamily1(BoardFamily boardFamily1) {
		this.boardFamily1 = boardFamily1;
	}
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "boardfamily2")
	@XmlIDREF
	public BoardFamily getBoardFamily2() {
		return boardFamily2;
	}
	
	public void setBoardFamily2(BoardFamily boardFamily2) {
		this.boardFamily2 = boardFamily2;
	}
	
	@Override
	public String toString() {
		return this.id;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof SignalFlowPossibility)
		{
			SignalFlowPossibility signalFlowPossibility = (SignalFlowPossibility) obj;
			if((this.boardFamily1.getName().equals(signalFlowPossibility.getBoardFamily1().getName()) && this.boardFamily2.getName().equals(signalFlowPossibility.getBoardFamily2().getName())
			        && this.portType1.name().equals(signalFlowPossibility.getPortType1().name()) && this.portType2.name().equals(signalFlowPossibility.getPortType2().name()) && this.direction.name()
			        .equals(signalFlowPossibility.getDirection().name())))
				return true;
		}
		return false;
	}

	@Override
    public int compareTo(SignalFlowPossibility obj) {
		if(obj instanceof SignalFlowPossibility)
		{
			SignalFlowPossibility signalFlowPossibility = (SignalFlowPossibility) obj;
			if((this.boardFamily1.getName().equals(signalFlowPossibility.getBoardFamily1().getName()) && this.boardFamily2.getName().equals(signalFlowPossibility.getBoardFamily2().getName())
			        && this.portType1.name().equals(signalFlowPossibility.getPortType1().name()) && this.portType2.name().equals(signalFlowPossibility.getPortType2().name()) && this.direction.name()
			        .equals(signalFlowPossibility.getDirection().name())))
				return 1;
		}
		return 0;
    }
}
