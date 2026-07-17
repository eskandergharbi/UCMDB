package  com.nettom.ace.ucmdb.domain.model.autoimporter.report;

import java.io.Serializable;

public class AdditionalInformationEntry implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String key;
	private String value;
	private Placement placement;
    private boolean protection; 
	public AdditionalInformationEntry(String key, String value,Placement placement) {
		super();
		this.key = key;
		this.value = value;
		this.placement=placement;
		
	}

	public AdditionalInformationEntry() {
		
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
	
    public Placement getPlacement() {
		return placement;
	}

	public void setPlacement(Placement placement) {
		this.placement = placement;
	}

	public enum Placement{
    	ON_MESSAGE(0),ON_ATTRIBUTE(1),ON_MESSAGE_AND_ATTRIBUTE(2),HIDDEN(3);
    	int value;
    	private Placement(int value) {
          this.value=value;
		}
    	
    }

	public boolean isProtection() {
		return protection;
	}

	public void setProtection(boolean protection) {
		this.protection = protection;
	}
}
