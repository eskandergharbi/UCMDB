package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import java.util.Vector;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType;

@Entity
public class Ospf extends IpInterfaceProtocol {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	 
	private OspfType ospfType;
	private OspfMode ospfMode;
	private String ospfTextType;
	private Integer ospfkeyId;
	private String ospfKeychainName;
	private Integer ospfCost;
	private Boolean ospfIdpSync;
	private Integer timerLdpSync;
	private Integer ospfTimerHello;
	private Integer ospfTimerDead;
	
	public enum OspfMode {
		Simple, Null, MD5, HMAC_MD5, KeyChain, Cipher;
		
		public String toString() {
			switch (this)
            {
				case Simple:
					return "Simple";
				case Null:
					return "Null";
				case MD5:
					return "MD5";
				case HMAC_MD5:
					return "HMAC-MD5";
				case KeyChain:
					return "KeyChain";
				default:
					break;
			}
			return "Cipher";
		}
		
		public static Vector<OspfMode> getOspfModes()
		{
			Vector<OspfMode> protocols = new Vector<OspfMode>();
			protocols.addElement(Simple);
			protocols.addElement(Null);
			protocols.addElement(MD5);
			protocols.addElement(HMAC_MD5);
			protocols.addElement(KeyChain);
			protocols.addElement(Cipher);
			return protocols;
		}
	}
	
	public Ospf() {
		super();
	}

	public Ospf(String generateId) {
		super(generateId);
	}
	
	@Column(name = "OspfType")
	public OspfType getOspfType() {
		return ospfType;
	}

	public void setOspfType(OspfType ospfType) {
		this.ospfType = ospfType;
	}
	
	@Column(name = "OspfMode")
	@Enumerated(EnumType.STRING)
	public OspfMode getOspfMode() {
	    return ospfMode;
    }

	public void setOspfMode(OspfMode ospfMode) {
	    this.ospfMode = ospfMode;
    }

	@Column(name = "OspfTextType")
	public String getOspfTextType() {
	    return ospfTextType;
    }

	public void setOspfTextType(String ospfTextType) {
	    this.ospfTextType = ospfTextType;
    }

	@Column(name = "OspfkeyId")
	public Integer getOspfkeyId() {
	    return ospfkeyId;
    }

	public void setOspfkeyId(Integer ospfkeyId) {
	    this.ospfkeyId = ospfkeyId;
    }

	@Column(name = "OspfKeychainName")
	public String getOspfKeychainName() {
	    return ospfKeychainName;
    }

	public void setOspfKeychainName(String ospfKeychainName) {
	    this.ospfKeychainName = ospfKeychainName;
    }

	@Column(name = "OspfCost")
	public Integer getOspfCost() {
	    return ospfCost;
    }

	public void setOspfCost(Integer osfpCost) {
	    this.ospfCost = osfpCost;
    }

	@Column(name = "OspfIdpSync")
	public Boolean getOspfIdpSync() {
	    return ospfIdpSync;
    }

	public void setOspfIdpSync(Boolean ospfIdpSync) {
	    this.ospfIdpSync = ospfIdpSync;
    }

	@Column(name = "OspfTimerLdpSync")
	public Integer getOspfTimerLdpSync() {
	    return timerLdpSync;
    }

	public void setOspfTimerLdpSync(Integer timerLdpSync) {
	    this.timerLdpSync = timerLdpSync;
    }

	@Column(name = "OspfTimerHello")
	public Integer getOspfTimerHello() {
		return ospfTimerHello;
	}

	public void setOspfTimerHello(Integer ospfTimerHello) {
		this.ospfTimerHello = ospfTimerHello;
	}

	@Column(name = "OspfTimerDead")
	public Integer getOspfTimerDead() {
		return ospfTimerDead;
	}

	public void setOspfTimerDead(Integer ospfTimerDead) {
		this.ospfTimerDead = ospfTimerDead;
	}
	@Override
	protected void computeImportableId() {
		String generatedId="";
		if(nepInterfaceId!=null){
			generatedId+=nepInterfaceId+"_";
		}
		if(ospfCost!=null){
			generatedId+=ospfCost+"_";
		}
		if(ospfTextType!=null){
			generatedId+=ospfTextType+"_";
		}
		if(ospfType!=null){
			generatedId+=ospfType+"_";
		}
		setId(generatedId);
	}
 
}