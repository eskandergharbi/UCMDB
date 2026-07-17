package com.nettom.ace.ucmdb.domain.model.network.passiveelement;


public class ActiveNeAttribute extends AttributeType {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String neType;
	
	public ActiveNeAttribute() {
		super();
	}
	
	public ActiveNeAttribute(String neType) {
		super();
		this.neType = neType;
	}
	
	public String getNeType() {
		return neType;
	}
	
	public void setNeType(String neType) {
		this.neType = neType;
	}
	
	@Override
	public String getQualifiedName() {
		return "ActiveNe";
	}
	
	@Override
	public Class<?> getEquivalentJavaClass() {
		return String.class;
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof ActiveNeAttribute)
			if(getNeType() != null && ((ActiveNeAttribute) obj).getNeType() != null)
				return getNeType().equals(((ActiveNeAttribute) obj).getNeType());
			else if( getNeType() == null && ((ActiveNeAttribute) obj).getNeType() == null)
				return true;
		
		return false;
	}
}
